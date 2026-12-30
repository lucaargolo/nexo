package dev.lucaargolo.nexo.api.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftItems {

    default @NotNull Feature.Identity<ItemBase> abandonedCampMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "abandoned_camp_map"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_button"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_door"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_log"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> acaciaWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> activatorRail() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "activator_rail"));
    }

    default @NotNull Feature.Identity<ItemBase> air() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "air"));
    }

    default @NotNull Feature.Identity<ItemBase> allaySpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "allay_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> allium() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "allium"));
    }

    default @NotNull Feature.Identity<ItemBase> amethystBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "amethyst_block"));
    }

    default @NotNull Feature.Identity<ItemBase> amethystCluster() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "amethyst_cluster"));
    }

    default @NotNull Feature.Identity<ItemBase> amethystShard() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "amethyst_shard"));
    }

    default @NotNull Feature.Identity<ItemBase> ancientDebris() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ancient_debris"));
    }

    default @NotNull Feature.Identity<ItemBase> andesite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "andesite"));
    }

    default @NotNull Feature.Identity<ItemBase> andesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "andesite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> andesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "andesite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> andesiteWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "andesite_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> anglerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "angler_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> anvil() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "anvil"));
    }

    default @NotNull Feature.Identity<ItemBase> apple() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "apple"));
    }

    default @NotNull Feature.Identity<ItemBase> archerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "archer_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> armadilloScute() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "armadillo_scute"));
    }

    default @NotNull Feature.Identity<ItemBase> armadilloSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "armadillo_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> armorStand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "armor_stand"));
    }

    default @NotNull Feature.Identity<ItemBase> armsUpPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "arms_up_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> arrow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "arrow"));
    }

    default @NotNull Feature.Identity<ItemBase> axolotlBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "axolotl_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> axolotlSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "axolotl_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> azalea() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "azalea"));
    }

    default @NotNull Feature.Identity<ItemBase> azaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "azalea_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> azureBluet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "azure_bluet"));
    }

    default @NotNull Feature.Identity<ItemBase> bakedPotato() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "baked_potato"));
    }

    default @NotNull Feature.Identity<ItemBase> bamboo() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_block"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_button"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooChestRaft() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_chest_raft"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_door"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooMosaic() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_mosaic"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooMosaicSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_mosaic_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooMosaicStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_mosaic_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooRaft() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_raft"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> bambooTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> barrel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "barrel"));
    }

    default @NotNull Feature.Identity<ItemBase> barrier() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "barrier"));
    }

    default @NotNull Feature.Identity<ItemBase> basalt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "basalt"));
    }

    default @NotNull Feature.Identity<ItemBase> batSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bat_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> beacon() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beacon"));
    }

    default @NotNull Feature.Identity<ItemBase> bedrock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bedrock"));
    }

    default @NotNull Feature.Identity<ItemBase> beeNest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bee_nest"));
    }

    default @NotNull Feature.Identity<ItemBase> beeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bee_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> beef() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beef"));
    }

    default @NotNull Feature.Identity<ItemBase> beehive() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beehive"));
    }

    default @NotNull Feature.Identity<ItemBase> beetroot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beetroot"));
    }

    default @NotNull Feature.Identity<ItemBase> beetrootSeeds() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beetroot_seeds"));
    }

    default @NotNull Feature.Identity<ItemBase> beetrootSoup() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "beetroot_soup"));
    }

    default @NotNull Feature.Identity<ItemBase> bell() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bell"));
    }

    default @NotNull Feature.Identity<ItemBase> bigDripleaf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "big_dripleaf"));
    }

    default @NotNull Feature.Identity<ItemBase> birchBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> birchButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_button"));
    }

    default @NotNull Feature.Identity<ItemBase> birchChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> birchDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_door"));
    }

    default @NotNull Feature.Identity<ItemBase> birchFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> birchFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> birchHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> birchLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> birchLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_log"));
    }

    default @NotNull Feature.Identity<ItemBase> birchPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> birchPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> birchSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> birchShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> birchSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> birchSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> birchStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> birchTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> birchWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> blackBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> blackBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> blackBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> blackCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> blackCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> blackConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> blackConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> blackConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> blackConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> blackCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> blackDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> blackHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> blackShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> blackStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> blackStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> blackTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> blackWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> blackWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> blackWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> blackstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blackstone"));
    }

    default @NotNull Feature.Identity<ItemBase> blackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blackstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> blackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blackstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> blackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blackstone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> bladePotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blade_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> blastFurnace() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blast_furnace"));
    }

    default @NotNull Feature.Identity<ItemBase> blazePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blaze_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> blazeRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blaze_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> blazeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blaze_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> blueBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> blueBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> blueBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> blueCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> blueCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> blueConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> blueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> blueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> blueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> blueCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> blueDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> blueEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> blueHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> blueIce() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_ice"));
    }

    default @NotNull Feature.Identity<ItemBase> blueOrchid() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_orchid"));
    }

    default @NotNull Feature.Identity<ItemBase> blueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> blueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> blueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> blueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> blueWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> blueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> blueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> boggedSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bogged_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> boltArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bolt_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> bone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bone"));
    }

    default @NotNull Feature.Identity<ItemBase> boneBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bone_block"));
    }

    default @NotNull Feature.Identity<ItemBase> boneMeal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bone_meal"));
    }

    default @NotNull Feature.Identity<ItemBase> book() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "book"));
    }

    default @NotNull Feature.Identity<ItemBase> bookshelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bookshelf"));
    }

    default @NotNull Feature.Identity<ItemBase> bordureIndentedBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bordure_indented_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> bow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bow"));
    }

    default @NotNull Feature.Identity<ItemBase> bowl() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bowl"));
    }

    default @NotNull Feature.Identity<ItemBase> brainCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brain_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> brainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brain_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> brainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brain_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> bread() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bread"));
    }

    default @NotNull Feature.Identity<ItemBase> breezeRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "breeze_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> breezeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "breeze_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> brewerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brewer_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> brewingStand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brewing_stand"));
    }

    default @NotNull Feature.Identity<ItemBase> brick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brick"));
    }

    default @NotNull Feature.Identity<ItemBase> brickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> brickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> brickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> bricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> brittleIce() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brittle_ice"));
    }

    default @NotNull Feature.Identity<ItemBase> brownBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> brownBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> brownBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> brownCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> brownCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> brownConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> brownConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> brownConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> brownConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> brownCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> brownDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> brownEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> brownHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> brownMushroom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_mushroom"));
    }

    default @NotNull Feature.Identity<ItemBase> brownMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_mushroom_block"));
    }

    default @NotNull Feature.Identity<ItemBase> brownShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> brownStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> brownStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> brownTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> brownWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> brownWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> brownWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> brush() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brush"));
    }

    default @NotNull Feature.Identity<ItemBase> bubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bubble_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> bubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bubble_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> bubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> bucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> buddingAmethyst() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "budding_amethyst"));
    }

    default @NotNull Feature.Identity<ItemBase> bundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> buriedAncientCityMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_ancient_city_map"));
    }

    default @NotNull Feature.Identity<ItemBase> buriedMineshaftMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_mineshaft_map"));
    }

    default @NotNull Feature.Identity<ItemBase> buriedTreasureMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_treasure_map"));
    }

    default @NotNull Feature.Identity<ItemBase> buriedTrialChambersMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_trial_chambers_map"));
    }

    default @NotNull Feature.Identity<ItemBase> burnPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "burn_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> bush() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bush"));
    }

    default @NotNull Feature.Identity<ItemBase> cactus() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cactus"));
    }

    default @NotNull Feature.Identity<ItemBase> cactusFlower() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cactus_flower"));
    }

    default @NotNull Feature.Identity<ItemBase> cake() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cake"));
    }

    default @NotNull Feature.Identity<ItemBase> calcite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite"));
    }

    default @NotNull Feature.Identity<ItemBase> calcitePillar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_pillar"));
    }

    default @NotNull Feature.Identity<ItemBase> calciteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> calciteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> calciteWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> calibratedSculkSensor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calibrated_sculk_sensor"));
    }

    default @NotNull Feature.Identity<ItemBase> camelHuskSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "camel_husk_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> camelSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "camel_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> campfire() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "campfire"));
    }

    default @NotNull Feature.Identity<ItemBase> candle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "candle"));
    }

    default @NotNull Feature.Identity<ItemBase> carrot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "carrot"));
    }

    default @NotNull Feature.Identity<ItemBase> carrotOnAStick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "carrot_on_astick"));
    }

    default @NotNull Feature.Identity<ItemBase> cartographyTable() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cartography_table"));
    }

    default @NotNull Feature.Identity<ItemBase> carvedPumpkin() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "carved_pumpkin"));
    }

    default @NotNull Feature.Identity<ItemBase> catSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cat_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> cauldron() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cauldron"));
    }

    default @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cave_spider_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> chainCommandBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chain_command_block"));
    }

    default @NotNull Feature.Identity<ItemBase> chainmailBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chainmail_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> chainmailChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chainmail_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> chainmailHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chainmail_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> chainmailLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chainmail_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> charcoal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "charcoal"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_button"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_door"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_log"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> cherrySapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> cherrySign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> cherrySlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> cherryWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> chest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chest"));
    }

    default @NotNull Feature.Identity<ItemBase> chestMinecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chest_minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> chicken() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chicken"));
    }

    default @NotNull Feature.Identity<ItemBase> chickenSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chicken_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> chippedAnvil() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chipped_anvil"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledBookshelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_bookshelf"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledCinnabar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_cinnabar"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_nether_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledPackedIce() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_packed_ice"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledPolishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_polished_blackstone"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_quartz_block"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_red_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledResinBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_resin_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledSoulshale() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_soulshale"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledSulfur() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_sulfur"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledTuff() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_tuff"));
    }

    default @NotNull Feature.Identity<ItemBase> chiseledTuffBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_tuff_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> chorusFlower() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chorus_flower"));
    }

    default @NotNull Feature.Identity<ItemBase> chorusFruit() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chorus_fruit"));
    }

    default @NotNull Feature.Identity<ItemBase> chorusPlant() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chorus_plant"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> clay() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "clay"));
    }

    default @NotNull Feature.Identity<ItemBase> clayBall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "clay_ball"));
    }

    default @NotNull Feature.Identity<ItemBase> clock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "clock"));
    }

    default @NotNull Feature.Identity<ItemBase> closedEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "closed_eyeblossom"));
    }

    default @NotNull Feature.Identity<ItemBase> coal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "coal"));
    }

    default @NotNull Feature.Identity<ItemBase> coalBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "coal_block"));
    }

    default @NotNull Feature.Identity<ItemBase> coalOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "coal_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> coarseDirt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "coarse_dirt"));
    }

    default @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "coast_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> cobbledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobbled_deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> cobbledDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobbled_deepslate_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cobbledDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobbled_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cobbledDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobbled_deepslate_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> cobblestone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobblestone"));
    }

    default @NotNull Feature.Identity<ItemBase> cobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobblestone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobblestone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> cobweb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cobweb"));
    }

    default @NotNull Feature.Identity<ItemBase> cocoaBeans() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cocoa_beans"));
    }

    default @NotNull Feature.Identity<ItemBase> cod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cod"));
    }

    default @NotNull Feature.Identity<ItemBase> codBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cod_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> codSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cod_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> commandBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "command_block"));
    }

    default @NotNull Feature.Identity<ItemBase> commandBlockMinecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "command_block_minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> comparator() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "comparator"));
    }

    default @NotNull Feature.Identity<ItemBase> compass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "compass"));
    }

    default @NotNull Feature.Identity<ItemBase> composter() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "composter"));
    }

    default @NotNull Feature.Identity<ItemBase> conduit() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "conduit"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedBeef() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_beef"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedChicken() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_chicken"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedCod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_cod"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedMutton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_mutton"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedPorkchop() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_porkchop"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedRabbit() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_rabbit"));
    }

    default @NotNull Feature.Identity<ItemBase> cookedSalmon() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cooked_salmon"));
    }

    default @NotNull Feature.Identity<ItemBase> cookie() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cookie"));
    }

    default @NotNull Feature.Identity<ItemBase> copperAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> copperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> copperBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_block"));
    }

    default @NotNull Feature.Identity<ItemBase> copperBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> copperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> copperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> copperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> copperChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> copperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> copperGolemSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> copperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> copperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> copperHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> copperHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> copperHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> copperIngot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_ingot"));
    }

    default @NotNull Feature.Identity<ItemBase> copperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> copperLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> copperNautilusArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nautilus_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> copperNugget() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nugget"));
    }

    default @NotNull Feature.Identity<ItemBase> copperOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> copperPickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> copperShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> copperSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> copperSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> copperTorch() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_torch"));
    }

    default @NotNull Feature.Identity<ItemBase> copperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> cornflower() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cornflower"));
    }

    default @NotNull Feature.Identity<ItemBase> cowSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cow_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> crackedDeepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cracked_deepslate_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> crackedDeepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cracked_deepslate_tiles"));
    }

    default @NotNull Feature.Identity<ItemBase> crackedNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cracked_nether_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> crackedPolishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cracked_polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> crackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> crafter() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crafter"));
    }

    default @NotNull Feature.Identity<ItemBase> craftingTable() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crafting_table"));
    }

    default @NotNull Feature.Identity<ItemBase> creakingHeart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_heart"));
    }

    default @NotNull Feature.Identity<ItemBase> creakingSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creaking_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> creeperBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creeper_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> creeperHead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creeper_head"));
    }

    default @NotNull Feature.Identity<ItemBase> creeperSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "creeper_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_button"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_door"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonFungus() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_fungus"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_hyphae"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonNylium() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_nylium"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_roots"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonStem() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_stem"));
    }

    default @NotNull Feature.Identity<ItemBase> crimsonTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> crossbow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crossbow"));
    }

    default @NotNull Feature.Identity<ItemBase> cryingObsidian() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crying_obsidian"));
    }

    default @NotNull Feature.Identity<ItemBase> cutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> cutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cutRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_red_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> cutRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cutSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> cutSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cut_sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> cyanWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> damagedAnvil() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "damaged_anvil"));
    }

    default @NotNull Feature.Identity<ItemBase> dandelion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dandelion"));
    }

    default @NotNull Feature.Identity<ItemBase> dangerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "danger_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_button"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_door"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> darkOakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> darkPrismarine() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_prismarine"));
    }

    default @NotNull Feature.Identity<ItemBase> darkPrismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_prismarine_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> darkPrismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_prismarine_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> daylightDetector() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "daylight_detector"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBrainCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_brain_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBrainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_brain_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBrainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_brain_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_bubble_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_bubble_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> deadBush() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_bush"));
    }

    default @NotNull Feature.Identity<ItemBase> deadFireCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_fire_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> deadFireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_fire_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> deadFireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_fire_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> deadHornCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_horn_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> deadHornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_horn_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> deadHornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_horn_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> deadTubeCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_tube_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> deadTubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_tube_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> deadTubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dead_tube_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> debugStick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "debug_stick"));
    }

    default @NotNull Feature.Identity<ItemBase> decoratedPot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "decorated_pot"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateCoalOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_coal_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateCopperOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_copper_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateDiamondOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_diamond_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateEmeraldOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_emerald_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateGoldOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_gold_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateIronOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_iron_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateLapisOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_lapis_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateRedstoneOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_redstone_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateTileSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_tile_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateTileStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_tile_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateTileWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_tile_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> deepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "deepslate_tiles"));
    }

    default @NotNull Feature.Identity<ItemBase> desertPyramidMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_pyramid_map"));
    }

    default @NotNull Feature.Identity<ItemBase> desertVillageMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_village_map"));
    }

    default @NotNull Feature.Identity<ItemBase> detectorRail() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "detector_rail"));
    }

    default @NotNull Feature.Identity<ItemBase> diamond() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_block"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondNautilusArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_nautilus_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondPickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> diamondSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> diorite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diorite"));
    }

    default @NotNull Feature.Identity<ItemBase> dioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diorite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> dioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diorite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> dioriteWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diorite_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> dirt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dirt"));
    }

    default @NotNull Feature.Identity<ItemBase> dirtPath() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dirt_path"));
    }

    default @NotNull Feature.Identity<ItemBase> discFragment5() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "disc_fragment5"));
    }

    default @NotNull Feature.Identity<ItemBase> dispenser() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dispenser"));
    }

    default @NotNull Feature.Identity<ItemBase> dolphinSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dolphin_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> donkeySpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "donkey_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> dragonBreath() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dragon_breath"));
    }

    default @NotNull Feature.Identity<ItemBase> dragonEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dragon_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> dragonHead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dragon_head"));
    }

    default @NotNull Feature.Identity<ItemBase> driedGhast() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dried_ghast"));
    }

    default @NotNull Feature.Identity<ItemBase> driedKelp() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dried_kelp"));
    }

    default @NotNull Feature.Identity<ItemBase> driedKelpBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dried_kelp_block"));
    }

    default @NotNull Feature.Identity<ItemBase> dripstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dripstone_block"));
    }

    default @NotNull Feature.Identity<ItemBase> dropper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dropper"));
    }

    default @NotNull Feature.Identity<ItemBase> drownedSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "drowned_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dune_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> echoShard() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "echo_shard"));
    }

    default @NotNull Feature.Identity<ItemBase> egg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "egg"));
    }

    default @NotNull Feature.Identity<ItemBase> elderGuardianSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "elder_guardian_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> elytra() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "elytra"));
    }

    default @NotNull Feature.Identity<ItemBase> emerald() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "emerald"));
    }

    default @NotNull Feature.Identity<ItemBase> emeraldBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "emerald_block"));
    }

    default @NotNull Feature.Identity<ItemBase> emeraldOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "emerald_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> enchantedBook() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "enchanted_book"));
    }

    default @NotNull Feature.Identity<ItemBase> enchantedGoldenApple() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "enchanted_golden_apple"));
    }

    default @NotNull Feature.Identity<ItemBase> enchantingTable() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "enchanting_table"));
    }

    default @NotNull Feature.Identity<ItemBase> endCrystal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_crystal"));
    }

    default @NotNull Feature.Identity<ItemBase> endPortalFrame() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_portal_frame"));
    }

    default @NotNull Feature.Identity<ItemBase> endRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> endStone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_stone"));
    }

    default @NotNull Feature.Identity<ItemBase> endStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> endStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> endStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> endStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "end_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> enderChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ender_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ender_dragon_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> enderEye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ender_eye"));
    }

    default @NotNull Feature.Identity<ItemBase> enderPearl() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ender_pearl"));
    }

    default @NotNull Feature.Identity<ItemBase> endermanSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "enderman_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "endermite_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> evokerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "evoker_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> experienceBottle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "experience_bottle"));
    }

    default @NotNull Feature.Identity<ItemBase> explorerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "explorer_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> exposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "eye_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> farmland() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "farmland"));
    }

    default @NotNull Feature.Identity<ItemBase> feather() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "feather"));
    }

    default @NotNull Feature.Identity<ItemBase> fermentedSpiderEye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fermented_spider_eye"));
    }

    default @NotNull Feature.Identity<ItemBase> fern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fern"));
    }

    default @NotNull Feature.Identity<ItemBase> fieldMasonedBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "field_masoned_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> filledMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "filled_map"));
    }

    default @NotNull Feature.Identity<ItemBase> fireCharge() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fire_charge"));
    }

    default @NotNull Feature.Identity<ItemBase> fireCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fire_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> fireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fire_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> fireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fire_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> fireflyBush() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "firefly_bush"));
    }

    default @NotNull Feature.Identity<ItemBase> fireworkRocket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "firework_rocket"));
    }

    default @NotNull Feature.Identity<ItemBase> fireworkStar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "firework_star"));
    }

    default @NotNull Feature.Identity<ItemBase> fishingRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fishing_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> fletchingTable() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fletching_table"));
    }

    default @NotNull Feature.Identity<ItemBase> flint() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flint"));
    }

    default @NotNull Feature.Identity<ItemBase> flintAndSteel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flint_and_steel"));
    }

    default @NotNull Feature.Identity<ItemBase> flowArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flow_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> flowBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flow_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> flowPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flow_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> flowerBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flower_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> flowerPot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flower_pot"));
    }

    default @NotNull Feature.Identity<ItemBase> floweringAzalea() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flowering_azalea"));
    }

    default @NotNull Feature.Identity<ItemBase> floweringAzaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "flowering_azalea_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> foxSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "fox_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> friendPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "friend_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> frogSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "frog_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> frogspawn() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "frogspawn"));
    }

    default @NotNull Feature.Identity<ItemBase> frostbiteSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "frostbite_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> furnace() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "furnace"));
    }

    default @NotNull Feature.Identity<ItemBase> furnaceMinecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "furnace_minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> ghastSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ghast_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> ghastTear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ghast_tear"));
    }

    default @NotNull Feature.Identity<ItemBase> gildedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gilded_blackstone"));
    }

    default @NotNull Feature.Identity<ItemBase> glass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glass"));
    }

    default @NotNull Feature.Identity<ItemBase> glassBottle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glass_bottle"));
    }

    default @NotNull Feature.Identity<ItemBase> glassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> glisteringMelonSlice() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glistering_melon_slice"));
    }

    default @NotNull Feature.Identity<ItemBase> globeBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "globe_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> glowBerries() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glow_berries"));
    }

    default @NotNull Feature.Identity<ItemBase> glowInkSac() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glow_ink_sac"));
    }

    default @NotNull Feature.Identity<ItemBase> glowItemFrame() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glow_item_frame"));
    }

    default @NotNull Feature.Identity<ItemBase> glowLichen() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glow_lichen"));
    }

    default @NotNull Feature.Identity<ItemBase> glowSquidSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glow_squid_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> glowstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glowstone"));
    }

    default @NotNull Feature.Identity<ItemBase> glowstoneDust() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "glowstone_dust"));
    }

    default @NotNull Feature.Identity<ItemBase> goatHorn() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "goat_horn"));
    }

    default @NotNull Feature.Identity<ItemBase> goatSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "goat_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> goldBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gold_block"));
    }

    default @NotNull Feature.Identity<ItemBase> goldIngot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gold_ingot"));
    }

    default @NotNull Feature.Identity<ItemBase> goldNugget() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gold_nugget"));
    }

    default @NotNull Feature.Identity<ItemBase> goldOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gold_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenApple() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_apple"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenCarrot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_carrot"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenDandelion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_dandelion"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenNautilusArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_nautilus_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenPickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> goldenSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> granite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "granite"));
    }

    default @NotNull Feature.Identity<ItemBase> graniteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "granite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> graniteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "granite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> graniteWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "granite_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> grassBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "grass_block"));
    }

    default @NotNull Feature.Identity<ItemBase> gravel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gravel"));
    }

    default @NotNull Feature.Identity<ItemBase> grayBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> grayBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> grayBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> grayCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> grayCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> grayConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> grayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> grayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> grayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> grayCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> grayDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> grayHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> grayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> grayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> grayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> grayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> grayWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> grayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> grayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> greenBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> greenBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> greenBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> greenCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> greenCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> greenConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> greenConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> greenConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> greenConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> greenCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> greenDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> greenHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> greenShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> greenStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> greenStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> greenTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> greenWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> greenWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> greenWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> grindstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "grindstone"));
    }

    default @NotNull Feature.Identity<ItemBase> guardianSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "guardian_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> gunpowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gunpowder"));
    }

    default @NotNull Feature.Identity<ItemBase> gusterBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "guster_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> gusterPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "guster_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> hangingRoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "hanging_roots"));
    }

    default @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "happy_ghast_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> hayBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "hay_block"));
    }

    default @NotNull Feature.Identity<ItemBase> heartOfTheSea() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "heart_of_the_sea"));
    }

    default @NotNull Feature.Identity<ItemBase> heartPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "heart_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> heartbreakPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "heartbreak_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> heavyCore() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "heavy_core"));
    }

    default @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "heavy_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> hoglinSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "hoglin_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> honeyBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "honey_block"));
    }

    default @NotNull Feature.Identity<ItemBase> honeyBottle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "honey_bottle"));
    }

    default @NotNull Feature.Identity<ItemBase> honeycomb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "honeycomb"));
    }

    default @NotNull Feature.Identity<ItemBase> honeycombBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "honeycomb_block"));
    }

    default @NotNull Feature.Identity<ItemBase> hopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "hopper"));
    }

    default @NotNull Feature.Identity<ItemBase> hopperMinecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "hopper_minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> hornCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "horn_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> hornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "horn_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> hornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "horn_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> horseSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "horse_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> hostArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "host_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> howlPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "howl_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> huskSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "husk_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> ice() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice"));
    }

    default @NotNull Feature.Identity<ItemBase> iceBall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_ball"));
    }

    default @NotNull Feature.Identity<ItemBase> iceCrystal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_crystal"));
    }

    default @NotNull Feature.Identity<ItemBase> icicle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "icicle"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedCobblestone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_cobblestone"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedStone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_stone"));
    }

    default @NotNull Feature.Identity<ItemBase> infestedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "infested_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> inkSac() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ink_sac"));
    }

    default @NotNull Feature.Identity<ItemBase> ironAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> ironBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> ironBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_block"));
    }

    default @NotNull Feature.Identity<ItemBase> ironBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> ironChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> ironChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> ironDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_door"));
    }

    default @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_golem_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> ironHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> ironHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> ironHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> ironIngot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_ingot"));
    }

    default @NotNull Feature.Identity<ItemBase> ironLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> ironNautilusArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_nautilus_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> ironNugget() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_nugget"));
    }

    default @NotNull Feature.Identity<ItemBase> ironOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> ironPickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> ironShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> ironSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> ironSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> ironTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> itemFrame() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "item_frame"));
    }

    default @NotNull Feature.Identity<ItemBase> jackOLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jack_olantern"));
    }

    default @NotNull Feature.Identity<ItemBase> jigsaw() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jigsaw"));
    }

    default @NotNull Feature.Identity<ItemBase> jukebox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jukebox"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_button"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_door"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_log"));
    }

    default @NotNull Feature.Identity<ItemBase> junglePlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> junglePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> junglePyramidMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_pyramid_map"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> jungleWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> kelp() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "kelp"));
    }

    default @NotNull Feature.Identity<ItemBase> knowledgeBook() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "knowledge_book"));
    }

    default @NotNull Feature.Identity<ItemBase> ladder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ladder"));
    }

    default @NotNull Feature.Identity<ItemBase> lantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> lapisBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lapis_block"));
    }

    default @NotNull Feature.Identity<ItemBase> lapisLazuli() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lapis_lazuli"));
    }

    default @NotNull Feature.Identity<ItemBase> lapisOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lapis_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> largeAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "large_amethyst_bud"));
    }

    default @NotNull Feature.Identity<ItemBase> largeFern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "large_fern"));
    }

    default @NotNull Feature.Identity<ItemBase> lavaBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lava_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> lead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lead"));
    }

    default @NotNull Feature.Identity<ItemBase> leafLitter() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leaf_litter"));
    }

    default @NotNull Feature.Identity<ItemBase> leather() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather"));
    }

    default @NotNull Feature.Identity<ItemBase> leatherBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> leatherChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> leatherHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> leatherHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> leatherLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leather_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> lectern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lectern"));
    }

    default @NotNull Feature.Identity<ItemBase> lever() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lever"));
    }

    default @NotNull Feature.Identity<ItemBase> light() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> lightBlueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> lightGrayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> lightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> lilac() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lilac"));
    }

    default @NotNull Feature.Identity<ItemBase> lilyOfTheValley() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lily_of_the_valley"));
    }

    default @NotNull Feature.Identity<ItemBase> lilyPad() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lily_pad"));
    }

    default @NotNull Feature.Identity<ItemBase> limeBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> limeBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> limeBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> limeCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> limeCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> limeConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> limeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> limeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> limeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> limeCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> limeDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> limeHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> limeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> limeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> limeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> limeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> limeWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> limeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> limeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> lingeringPotion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lingering_potion"));
    }

    default @NotNull Feature.Identity<ItemBase> llamaSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "llama_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> lodestone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lodestone"));
    }

    default @NotNull Feature.Identity<ItemBase> loom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "loom"));
    }

    default @NotNull Feature.Identity<ItemBase> mace() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mace"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> magentaWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> magmaBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magma_block"));
    }

    default @NotNull Feature.Identity<ItemBase> magmaCream() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magma_cream"));
    }

    default @NotNull Feature.Identity<ItemBase> magmaCubeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magma_cube_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_button"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_door"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_log"));
    }

    default @NotNull Feature.Identity<ItemBase> mangrovePlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> mangrovePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> mangrovePropagule() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_propagule"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_roots"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> mangroveWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> map() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "map"));
    }

    default @NotNull Feature.Identity<ItemBase> mediumAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "medium_amethyst_bud"));
    }

    default @NotNull Feature.Identity<ItemBase> melon() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "melon"));
    }

    default @NotNull Feature.Identity<ItemBase> melonSeeds() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "melon_seeds"));
    }

    default @NotNull Feature.Identity<ItemBase> melonSlice() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "melon_slice"));
    }

    default @NotNull Feature.Identity<ItemBase> milkBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "milk_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> minecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> minerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "miner_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> mojangBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mojang_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mooshroom_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> mossBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "moss_block"));
    }

    default @NotNull Feature.Identity<ItemBase> mossCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "moss_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyCobblestone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_cobblestone"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyCobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_cobblestone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyCobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_cobblestone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> mossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> mournerPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mourner_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> mud() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mud"));
    }

    default @NotNull Feature.Identity<ItemBase> mudBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mud_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> mudBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mud_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> mudBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mud_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> mudBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mud_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> muddyMangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "muddy_mangrove_roots"));
    }

    default @NotNull Feature.Identity<ItemBase> muleSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mule_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> mushroomStem() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mushroom_stem"));
    }

    default @NotNull Feature.Identity<ItemBase> mushroomStew() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mushroom_stew"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDisc11() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc11"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDisc13() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc13"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDisc5() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc5"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_blocks"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscBounce() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_bounce"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscCat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_cat"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscChirp() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_chirp"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscCreator() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_creator"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_creator_music_box"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscFar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_far"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscFlurry() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_flurry"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscLavaChicken() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_lava_chicken"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscMall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_mall"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscMellohi() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_mellohi"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscOtherside() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_otherside"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscPigstep() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_pigstep"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscPrecipice() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_precipice"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscRelic() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_relic"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscStal() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_stal"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscStrad() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_strad"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscTears() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_tears"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscWait() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_wait"));
    }

    default @NotNull Feature.Identity<ItemBase> musicDiscWard() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_ward"));
    }

    default @NotNull Feature.Identity<ItemBase> mutton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mutton"));
    }

    default @NotNull Feature.Identity<ItemBase> mycelium() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mycelium"));
    }

    default @NotNull Feature.Identity<ItemBase> nameTag() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "name_tag"));
    }

    default @NotNull Feature.Identity<ItemBase> nautilusShell() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nautilus_shell"));
    }

    default @NotNull Feature.Identity<ItemBase> nautilusSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nautilus_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBrick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_brick"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBrickFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_brick_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> netherBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> netherGoldOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_gold_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> netherQuartzOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_quartz_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> netherSprouts() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_sprouts"));
    }

    default @NotNull Feature.Identity<ItemBase> netherStar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_star"));
    }

    default @NotNull Feature.Identity<ItemBase> netherWart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_wart"));
    }

    default @NotNull Feature.Identity<ItemBase> netherWartBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nether_wart_block"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_block"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteBoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_boots"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteChestplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_chestplate"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_horse_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteIngot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_ingot"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteLeggings() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_leggings"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteNautilusArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_nautilus_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> netheritePickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteScrap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_scrap"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_upgrade_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> netherrack() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherrack"));
    }

    default @NotNull Feature.Identity<ItemBase> noteBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "note_block"));
    }

    default @NotNull Feature.Identity<ItemBase> oakBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> oakButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_button"));
    }

    default @NotNull Feature.Identity<ItemBase> oakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> oakDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_door"));
    }

    default @NotNull Feature.Identity<ItemBase> oakFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> oakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> oakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> oakLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> oakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> oakPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> oakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> oakSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> oakShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> oakSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> oakSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> oakStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> oakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> oakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> observer() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "observer"));
    }

    default @NotNull Feature.Identity<ItemBase> obsidian() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "obsidian"));
    }

    default @NotNull Feature.Identity<ItemBase> oceanMonumentMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ocean_monument_map"));
    }

    default @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ocelot_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> ochreFroglight() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ochre_froglight"));
    }

    default @NotNull Feature.Identity<ItemBase> ominousBottle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ominous_bottle"));
    }

    default @NotNull Feature.Identity<ItemBase> ominousTrialKey() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ominous_trial_key"));
    }

    default @NotNull Feature.Identity<ItemBase> openEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "open_eyeblossom"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> orangePoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_poplar_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeTulip() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_tulip"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> orangeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> oxeyeDaisy() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxeye_daisy"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> oxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> packedIce() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice"));
    }

    default @NotNull Feature.Identity<ItemBase> packedIceBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> packedIceBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> packedIceBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> packedIceBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> packedMud() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_mud"));
    }

    default @NotNull Feature.Identity<ItemBase> painting() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "painting"));
    }

    default @NotNull Feature.Identity<ItemBase> paleHangingMoss() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_hanging_moss"));
    }

    default @NotNull Feature.Identity<ItemBase> paleMossBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_block"));
    }

    default @NotNull Feature.Identity<ItemBase> paleMossCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_moss_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_button"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_door"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> paleOakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> pandaSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "panda_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> paper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "paper"));
    }

    default @NotNull Feature.Identity<ItemBase> parchedSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "parched_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> parrotSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "parrot_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> pearlescentFroglight() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pearlescent_froglight"));
    }

    default @NotNull Feature.Identity<ItemBase> peony() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "peony"));
    }

    default @NotNull Feature.Identity<ItemBase> petrifiedOakSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "petrified_oak_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> phantomMembrane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "phantom_membrane"));
    }

    default @NotNull Feature.Identity<ItemBase> phantomSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "phantom_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> pigSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pig_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> piglinBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "piglin_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "piglin_brute_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> piglinHead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "piglin_head"));
    }

    default @NotNull Feature.Identity<ItemBase> piglinSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "piglin_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> pillagerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pillager_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkPetals() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_petals"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkTulip() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_tulip"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> pinkWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> piston() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "piston"));
    }

    default @NotNull Feature.Identity<ItemBase> pitcherPlant() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pitcher_plant"));
    }

    default @NotNull Feature.Identity<ItemBase> pitcherPod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pitcher_pod"));
    }

    default @NotNull Feature.Identity<ItemBase> plainsVillageMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "plains_village_map"));
    }

    default @NotNull Feature.Identity<ItemBase> playerHead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "player_head"));
    }

    default @NotNull Feature.Identity<ItemBase> plentyPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "plenty_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> podzol() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "podzol"));
    }

    default @NotNull Feature.Identity<ItemBase> pointedDripstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pointed_dripstone"));
    }

    default @NotNull Feature.Identity<ItemBase> poisonousPotato() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poisonous_potato"));
    }

    default @NotNull Feature.Identity<ItemBase> polarBearSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polar_bear_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedAndesite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_andesite"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedAndesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_andesite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedAndesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_andesite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBasalt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_basalt"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_button"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedBlackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_blackstone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalcite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCalciteWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCinnabar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedCinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_deepslate_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_deepslate_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDiorite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_diorite"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_diorite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedDioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_diorite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedGranite() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_granite"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedGraniteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_granite_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedGraniteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_granite_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedSulfur() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedSulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedSulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedSulfurWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedTuff() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_tuff"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedTuffSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_tuff_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedTuffStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_tuff_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> polishedTuffWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_tuff_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_button"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_door"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_log"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> poplarWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> poppedChorusFruit() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "popped_chorus_fruit"));
    }

    default @NotNull Feature.Identity<ItemBase> poppy() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poppy"));
    }

    default @NotNull Feature.Identity<ItemBase> porkchop() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "porkchop"));
    }

    default @NotNull Feature.Identity<ItemBase> potato() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "potato"));
    }

    default @NotNull Feature.Identity<ItemBase> potentSulfur() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "potent_sulfur"));
    }

    default @NotNull Feature.Identity<ItemBase> potion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "potion"));
    }

    default @NotNull Feature.Identity<ItemBase> powderSnowBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "powder_snow_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> poweredRail() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "powered_rail"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarine() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineCrystals() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_crystals"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineShard() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_shard"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> prismarineWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prismarine_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> prizePotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "prize_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> pufferfish() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pufferfish"));
    }

    default @NotNull Feature.Identity<ItemBase> pufferfishBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pufferfish_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> pufferfishSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pufferfish_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> pumpkin() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pumpkin"));
    }

    default @NotNull Feature.Identity<ItemBase> pumpkinPie() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pumpkin_pie"));
    }

    default @NotNull Feature.Identity<ItemBase> pumpkinSeeds() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pumpkin_seeds"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> purpleWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> purpurBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purpur_block"));
    }

    default @NotNull Feature.Identity<ItemBase> purpurPillar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purpur_pillar"));
    }

    default @NotNull Feature.Identity<ItemBase> purpurSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purpur_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> purpurStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purpur_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> quartz() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz"));
    }

    default @NotNull Feature.Identity<ItemBase> quartzBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz_block"));
    }

    default @NotNull Feature.Identity<ItemBase> quartzBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> quartzPillar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz_pillar"));
    }

    default @NotNull Feature.Identity<ItemBase> quartzSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> quartzStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "quartz_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> rabbit() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rabbit"));
    }

    default @NotNull Feature.Identity<ItemBase> rabbitFoot() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rabbit_foot"));
    }

    default @NotNull Feature.Identity<ItemBase> rabbitHide() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rabbit_hide"));
    }

    default @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rabbit_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> rabbitStew() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rabbit_stew"));
    }

    default @NotNull Feature.Identity<ItemBase> rail() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rail"));
    }

    default @NotNull Feature.Identity<ItemBase> raiserArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raiser_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ravager_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> rawCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> rawCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_copper_block"));
    }

    default @NotNull Feature.Identity<ItemBase> rawGold() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_gold"));
    }

    default @NotNull Feature.Identity<ItemBase> rawGoldBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_gold_block"));
    }

    default @NotNull Feature.Identity<ItemBase> rawIron() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_iron"));
    }

    default @NotNull Feature.Identity<ItemBase> rawIronBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "raw_iron_block"));
    }

    default @NotNull Feature.Identity<ItemBase> recoveryCompass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "recovery_compass"));
    }

    default @NotNull Feature.Identity<ItemBase> redBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> redBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> redBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> redCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> redCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> redConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> redConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> redConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> redConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> redCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> redDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> redGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> redHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> redMushroom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_mushroom"));
    }

    default @NotNull Feature.Identity<ItemBase> redMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_mushroom_block"));
    }

    default @NotNull Feature.Identity<ItemBase> redNetherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_nether_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> redNetherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> redNetherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_nether_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> redNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_nether_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> redPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_poplar_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> redSand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_sand"));
    }

    default @NotNull Feature.Identity<ItemBase> redSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> redSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> redSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> redSandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_sandstone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> redShrub() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_shrub"));
    }

    default @NotNull Feature.Identity<ItemBase> redShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> redStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> redStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> redTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> redTulip() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_tulip"));
    }

    default @NotNull Feature.Identity<ItemBase> redWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> redWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> redWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> redstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "redstone"));
    }

    default @NotNull Feature.Identity<ItemBase> redstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "redstone_block"));
    }

    default @NotNull Feature.Identity<ItemBase> redstoneLamp() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "redstone_lamp"));
    }

    default @NotNull Feature.Identity<ItemBase> redstoneOre() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "redstone_ore"));
    }

    default @NotNull Feature.Identity<ItemBase> redstoneTorch() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "redstone_torch"));
    }

    default @NotNull Feature.Identity<ItemBase> reinforcedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "reinforced_deepslate"));
    }

    default @NotNull Feature.Identity<ItemBase> repeater() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "repeater"));
    }

    default @NotNull Feature.Identity<ItemBase> repeatingCommandBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "repeating_command_block"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_block"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBrick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> resinBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> resinClump() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_clump"));
    }

    default @NotNull Feature.Identity<ItemBase> respawnAnchor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "respawn_anchor"));
    }

    default @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rib_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> rootedDirt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rooted_dirt"));
    }

    default @NotNull Feature.Identity<ItemBase> roseBush() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rose_bush"));
    }

    default @NotNull Feature.Identity<ItemBase> rottenFlesh() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "rotten_flesh"));
    }

    default @NotNull Feature.Identity<ItemBase> saddle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "saddle"));
    }

    default @NotNull Feature.Identity<ItemBase> salmon() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "salmon"));
    }

    default @NotNull Feature.Identity<ItemBase> salmonBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "salmon_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> salmonSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "salmon_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> sand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sand"));
    }

    default @NotNull Feature.Identity<ItemBase> sandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> sandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> sandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sandstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> sandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sandstone_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> savannaVillageMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "savanna_village_map"));
    }

    default @NotNull Feature.Identity<ItemBase> scaffolding() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "scaffolding"));
    }

    default @NotNull Feature.Identity<ItemBase> scrapePotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "scrape_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> sculk() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sculk"));
    }

    default @NotNull Feature.Identity<ItemBase> sculkCatalyst() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sculk_catalyst"));
    }

    default @NotNull Feature.Identity<ItemBase> sculkSensor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sculk_sensor"));
    }

    default @NotNull Feature.Identity<ItemBase> sculkShrieker() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sculk_shrieker"));
    }

    default @NotNull Feature.Identity<ItemBase> sculkVein() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sculk_vein"));
    }

    default @NotNull Feature.Identity<ItemBase> seaLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sea_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> seaPickle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sea_pickle"));
    }

    default @NotNull Feature.Identity<ItemBase> seagrass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "seagrass"));
    }

    default @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sentry_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> shaperArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shaper_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> sheafPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sheaf_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> shears() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shears"));
    }

    default @NotNull Feature.Identity<ItemBase> sheepSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sheep_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> shelfMushroom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shelf_mushroom"));
    }

    default @NotNull Feature.Identity<ItemBase> shelterPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shelter_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> shield() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shield"));
    }

    default @NotNull Feature.Identity<ItemBase> shortDryGrass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "short_dry_grass"));
    }

    default @NotNull Feature.Identity<ItemBase> shortGrass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "short_grass"));
    }

    default @NotNull Feature.Identity<ItemBase> shroomlight() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shroomlight"));
    }

    default @NotNull Feature.Identity<ItemBase> shulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> shulkerShell() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shulker_shell"));
    }

    default @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shulker_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> silenceArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "silence_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "silverfish_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "skeleton_horse_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> skeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "skeleton_skull"));
    }

    default @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "skeleton_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> skullBannerPattern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "skull_banner_pattern"));
    }

    default @NotNull Feature.Identity<ItemBase> skullPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "skull_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> slimeBall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "slime_ball"));
    }

    default @NotNull Feature.Identity<ItemBase> slimeBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "slime_block"));
    }

    default @NotNull Feature.Identity<ItemBase> slimeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "slime_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> smallAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "small_amethyst_bud"));
    }

    default @NotNull Feature.Identity<ItemBase> smallDripleaf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "small_dripleaf"));
    }

    default @NotNull Feature.Identity<ItemBase> smithingTable() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smithing_table"));
    }

    default @NotNull Feature.Identity<ItemBase> smoker() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smoker"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothBasalt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_basalt"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothQuartz() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_quartz"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothQuartzSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_quartz_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothQuartzStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_quartz_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_red_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothRedSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothSandstone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_sandstone"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_sandstone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothStone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_stone"));
    }

    default @NotNull Feature.Identity<ItemBase> smoothStoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "smooth_stone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> snifferEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sniffer_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> snifferSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sniffer_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> snortPotterySherd() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snort_pottery_sherd"));
    }

    default @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snout_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> snow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow"));
    }

    default @NotNull Feature.Identity<ItemBase> snowBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_block"));
    }

    default @NotNull Feature.Identity<ItemBase> snowBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> snowBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> snowBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> snowBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_golem_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> snowball() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snowball"));
    }

    default @NotNull Feature.Identity<ItemBase> snowyVillageMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snowy_village_map"));
    }

    default @NotNull Feature.Identity<ItemBase> soulCampfire() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "soul_campfire"));
    }

    default @NotNull Feature.Identity<ItemBase> soulLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "soul_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> soulSand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "soul_sand"));
    }

    default @NotNull Feature.Identity<ItemBase> soulSoil() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "soul_soil"));
    }

    default @NotNull Feature.Identity<ItemBase> soulTorch() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "soul_torch"));
    }

    default @NotNull Feature.Identity<ItemBase> spawner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spawner"));
    }

    default @NotNull Feature.Identity<ItemBase> spectralArrow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spectral_arrow"));
    }

    default @NotNull Feature.Identity<ItemBase> spiderEye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spider_eye"));
    }

    default @NotNull Feature.Identity<ItemBase> spiderSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spider_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spire_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> splashPotion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "splash_potion"));
    }

    default @NotNull Feature.Identity<ItemBase> sponge() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sponge"));
    }

    default @NotNull Feature.Identity<ItemBase> sporeBlossom() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spore_blossom"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_button"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceChestBoat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_chest_boat"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_door"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_log"));
    }

    default @NotNull Feature.Identity<ItemBase> sprucePlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> sprucePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceSapling() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_sapling"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> spruceWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> spyglass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spyglass"));
    }

    default @NotNull Feature.Identity<ItemBase> squidSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "squid_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> stick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stick"));
    }

    default @NotNull Feature.Identity<ItemBase> stickyPiston() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sticky_piston"));
    }

    default @NotNull Feature.Identity<ItemBase> stone() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_button"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> stonePickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> stonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> stoneSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> stonecutter() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stonecutter"));
    }

    default @NotNull Feature.Identity<ItemBase> strawBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "straw_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> straySpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stray_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> striderSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "strider_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> string() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "string"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedAcaciaLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_acacia_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedAcaciaWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_acacia_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedBambooBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_bamboo_block"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedBirchLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_birch_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedBirchWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_birch_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedCherryLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_cherry_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedCherryWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_cherry_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedCrimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_crimson_hyphae"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedCrimsonStem() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_crimson_stem"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedDarkOakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_dark_oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedDarkOakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_dark_oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedJungleLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_jungle_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedJungleWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_jungle_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedMangroveLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_mangrove_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedMangroveWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_mangrove_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedOakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedOakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedPaleOakLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedPaleOakWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_pale_oak_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedPoplarLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedPoplarWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedSpruceLog() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_spruce_log"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedSpruceWood() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_spruce_wood"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedWarpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_warped_hyphae"));
    }

    default @NotNull Feature.Identity<ItemBase> strippedWarpedStem() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_warped_stem"));
    }

    default @NotNull Feature.Identity<ItemBase> structureBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "structure_block"));
    }

    default @NotNull Feature.Identity<ItemBase> structureVoid() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "structure_void"));
    }

    default @NotNull Feature.Identity<ItemBase> sugar() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sugar"));
    }

    default @NotNull Feature.Identity<ItemBase> sugarCane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sugar_cane"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfur() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurCubeBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurCubeSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurSpike() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_spike"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> sulfurWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> sunflower() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sunflower"));
    }

    default @NotNull Feature.Identity<ItemBase> suspiciousGravel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "suspicious_gravel"));
    }

    default @NotNull Feature.Identity<ItemBase> suspiciousSand() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "suspicious_sand"));
    }

    default @NotNull Feature.Identity<ItemBase> suspiciousStew() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "suspicious_stew"));
    }

    default @NotNull Feature.Identity<ItemBase> swampHutMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "swamp_hut_map"));
    }

    default @NotNull Feature.Identity<ItemBase> sweetBerries() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sweet_berries"));
    }

    default @NotNull Feature.Identity<ItemBase> tadpoleBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tadpole_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> tadpoleSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tadpole_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> taigaVillageMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "taiga_village_map"));
    }

    default @NotNull Feature.Identity<ItemBase> tallDryGrass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tall_dry_grass"));
    }

    default @NotNull Feature.Identity<ItemBase> tallGrass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tall_grass"));
    }

    default @NotNull Feature.Identity<ItemBase> target() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "target"));
    }

    default @NotNull Feature.Identity<ItemBase> terracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> testBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_block"));
    }

    default @NotNull Feature.Identity<ItemBase> testInstanceBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_instance_block"));
    }

    default @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tide_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> tintedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tinted_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> tippedArrow() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tipped_arrow"));
    }

    default @NotNull Feature.Identity<ItemBase> tnt() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tnt"));
    }

    default @NotNull Feature.Identity<ItemBase> tntMinecart() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tnt_minecart"));
    }

    default @NotNull Feature.Identity<ItemBase> torch() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "torch"));
    }

    default @NotNull Feature.Identity<ItemBase> torchflower() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "torchflower"));
    }

    default @NotNull Feature.Identity<ItemBase> torchflowerSeeds() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "torchflower_seeds"));
    }

    default @NotNull Feature.Identity<ItemBase> totemOfUndying() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "totem_of_undying"));
    }

    default @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "trader_llama_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> trappedChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "trapped_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> trialKey() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "trial_key"));
    }

    default @NotNull Feature.Identity<ItemBase> trialSpawner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "trial_spawner"));
    }

    default @NotNull Feature.Identity<ItemBase> trident() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "trident"));
    }

    default @NotNull Feature.Identity<ItemBase> tripwireHook() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tripwire_hook"));
    }

    default @NotNull Feature.Identity<ItemBase> tropicalFish() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tropical_fish"));
    }

    default @NotNull Feature.Identity<ItemBase> tropicalFishBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tropical_fish_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tropical_fish_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> tubeCoral() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tube_coral"));
    }

    default @NotNull Feature.Identity<ItemBase> tubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tube_coral_block"));
    }

    default @NotNull Feature.Identity<ItemBase> tubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tube_coral_fan"));
    }

    default @NotNull Feature.Identity<ItemBase> tuff() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_brick_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_brick_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffBrickWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_brick_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffBricks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_bricks"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> tuffWall() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tuff_wall"));
    }

    default @NotNull Feature.Identity<ItemBase> turtleEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "turtle_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> turtleHelmet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "turtle_helmet"));
    }

    default @NotNull Feature.Identity<ItemBase> turtleScute() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "turtle_scute"));
    }

    default @NotNull Feature.Identity<ItemBase> turtleSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "turtle_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> twistingVines() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "twisting_vines"));
    }

    default @NotNull Feature.Identity<ItemBase> vault() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "vault"));
    }

    default @NotNull Feature.Identity<ItemBase> verdantFroglight() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "verdant_froglight"));
    }

    default @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "vex_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> vexSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "vex_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> villagerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "villager_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "vindicator_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> vine() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "vine"));
    }

    default @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wandering_trader_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ward_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> wardenSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warden_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> warmOceanRuinsMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warm_ocean_ruins_map"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedButton() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_button"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_door"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedFence() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_fence"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedFenceGate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_fence_gate"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedFungus() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_fungus"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedFungusOnAStick() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_fungus_on_astick"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedHangingSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_hanging_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_hyphae"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedNylium() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_nylium"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedPlanks() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_planks"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_pressure_plate"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedRoots() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_roots"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedShelf() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_shelf"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedSign() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_sign"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedStem() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_stem"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> warpedWartBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_wart_block"));
    }

    default @NotNull Feature.Identity<ItemBase> waterBucket() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "water_bucket"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_block"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedExposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedOxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> waxedWeatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wayfinder_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_door"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> weatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<ItemBase> weepingVines() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weeping_vines"));
    }

    default @NotNull Feature.Identity<ItemBase> wetSponge() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wet_sponge"));
    }

    default @NotNull Feature.Identity<ItemBase> wheat() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wheat"));
    }

    default @NotNull Feature.Identity<ItemBase> wheatSeeds() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wheat_seeds"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteTulip() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_tulip"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> whiteWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wild_armor_trim_smithing_template"));
    }

    default @NotNull Feature.Identity<ItemBase> wildflowers() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wildflowers"));
    }

    default @NotNull Feature.Identity<ItemBase> windCharge() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wind_charge"));
    }

    default @NotNull Feature.Identity<ItemBase> witchSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "witch_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> witherRose() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wither_rose"));
    }

    default @NotNull Feature.Identity<ItemBase> witherSkeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wither_skeleton_skull"));
    }

    default @NotNull Feature.Identity<ItemBase> witherSkeletonSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wither_skeleton_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> witherSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wither_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> wolfArmor() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wolf_armor"));
    }

    default @NotNull Feature.Identity<ItemBase> wolfSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wolf_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenAxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_axe"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenHoe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_hoe"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenPickaxe() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_pickaxe"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenShovel() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_shovel"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenSpear() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_spear"));
    }

    default @NotNull Feature.Identity<ItemBase> woodenSword() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_sword"));
    }

    default @NotNull Feature.Identity<ItemBase> woodlandMansionMap() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "woodland_mansion_map"));
    }

    default @NotNull Feature.Identity<ItemBase> writableBook() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "writable_book"));
    }

    default @NotNull Feature.Identity<ItemBase> writtenBook() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "written_book"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowBanner() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_banner"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowBed() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_bed"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowBundle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_bundle"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowCandle() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_candle"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowCarpet() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_carpet"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowConcrete() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_powder"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowCushion() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_cushion"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowDye() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_dye"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowHarness() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_harness"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_poplar_leaves"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_shulker_box"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_stained_glass"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowTerracotta() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_terracotta"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowWool() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_slab"));
    }

    default @NotNull Feature.Identity<ItemBase> yellowWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_stairs"));
    }

    default @NotNull Feature.Identity<ItemBase> zoglinSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zoglin_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> zombieHead() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_head"));
    }

    default @NotNull Feature.Identity<ItemBase> zombieHorseSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_horse_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> zombieNautilusSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_nautilus_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> zombieSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> zombieVillagerSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_villager_spawn_egg"));
    }

    default @NotNull Feature.Identity<ItemBase> zombifiedPiglinSpawnEgg() {
        return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombified_piglin_spawn_egg"));
    }

}
