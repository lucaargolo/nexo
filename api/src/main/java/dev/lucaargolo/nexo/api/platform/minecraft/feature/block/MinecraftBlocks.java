package dev.lucaargolo.nexo.api.platform.minecraft.feature.block;

import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftBlocks {

    default @NotNull Feature.Identity<BlockBase> acaciaButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_button"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_door"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_log"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> acaciaWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> activatorRail() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "activator_rail"));
    }

    default @NotNull Feature.Identity<BlockBase> air() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "air"));
    }

    default @NotNull Feature.Identity<BlockBase> allium() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "allium"));
    }

    default @NotNull Feature.Identity<BlockBase> amethystBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "amethyst_block"));
    }

    default @NotNull Feature.Identity<BlockBase> amethystCluster() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "amethyst_cluster"));
    }

    default @NotNull Feature.Identity<BlockBase> ancientDebris() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ancient_debris"));
    }

    default @NotNull Feature.Identity<BlockBase> andesite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "andesite"));
    }

    default @NotNull Feature.Identity<BlockBase> andesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "andesite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> andesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "andesite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> andesiteWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "andesite_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> anvil() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "anvil"));
    }

    default @NotNull Feature.Identity<BlockBase> attachedMelonStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "attached_melon_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> attachedPumpkinStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "attached_pumpkin_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> azalea() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "azalea"));
    }

    default @NotNull Feature.Identity<BlockBase> azaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "azalea_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> azureBluet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "azure_bluet"));
    }

    default @NotNull Feature.Identity<BlockBase> bamboo() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_block"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_button"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_door"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooMosaic() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_mosaic"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooMosaicSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_mosaic_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooMosaicStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_mosaic_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> bambooWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> barrel() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "barrel"));
    }

    default @NotNull Feature.Identity<BlockBase> barrier() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "barrier"));
    }

    default @NotNull Feature.Identity<BlockBase> basalt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "basalt"));
    }

    default @NotNull Feature.Identity<BlockBase> beacon() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "beacon"));
    }

    default @NotNull Feature.Identity<BlockBase> bedrock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bedrock"));
    }

    default @NotNull Feature.Identity<BlockBase> beeNest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bee_nest"));
    }

    default @NotNull Feature.Identity<BlockBase> beehive() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "beehive"));
    }

    default @NotNull Feature.Identity<BlockBase> beetroots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "beetroots"));
    }

    default @NotNull Feature.Identity<BlockBase> bell() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bell"));
    }

    default @NotNull Feature.Identity<BlockBase> bigDripleaf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "big_dripleaf"));
    }

    default @NotNull Feature.Identity<BlockBase> bigDripleafStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "big_dripleaf_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> birchButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_button"));
    }

    default @NotNull Feature.Identity<BlockBase> birchDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_door"));
    }

    default @NotNull Feature.Identity<BlockBase> birchFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> birchFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> birchHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> birchLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> birchLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_log"));
    }

    default @NotNull Feature.Identity<BlockBase> birchPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> birchPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> birchSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> birchShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> birchSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> birchSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> birchStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> birchTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> birchWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> birchWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> birchWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> blackBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> blackBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> blackCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> blackCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> blackCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> blackConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> blackConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> blackConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> blackConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> blackShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> blackStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> blackStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> blackTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> blackWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> blackWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> blackWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> blackWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> blackstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blackstone"));
    }

    default @NotNull Feature.Identity<BlockBase> blackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blackstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> blackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blackstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> blackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blackstone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> blastFurnace() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blast_furnace"));
    }

    default @NotNull Feature.Identity<BlockBase> blueBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> blueBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> blueCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> blueCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> blueCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> blueConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> blueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> blueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> blueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> blueIce() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_ice"));
    }

    default @NotNull Feature.Identity<BlockBase> blueOrchid() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_orchid"));
    }

    default @NotNull Feature.Identity<BlockBase> blueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> blueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> blueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> blueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> blueWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> blueWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> blueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> blueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> boneBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bone_block"));
    }

    default @NotNull Feature.Identity<BlockBase> bookshelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bookshelf"));
    }

    default @NotNull Feature.Identity<BlockBase> brainCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brain_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> brainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brain_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> brainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brain_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> brainCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brain_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> brewingStand() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brewing_stand"));
    }

    default @NotNull Feature.Identity<BlockBase> brickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> brickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> brickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> bricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> brittleIce() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brittle_ice"));
    }

    default @NotNull Feature.Identity<BlockBase> brownBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> brownBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> brownCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> brownCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> brownCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> brownConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> brownConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> brownConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> brownConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> brownMushroom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_mushroom"));
    }

    default @NotNull Feature.Identity<BlockBase> brownMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_mushroom_block"));
    }

    default @NotNull Feature.Identity<BlockBase> brownShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> brownStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> brownStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> brownTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> brownWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> brownWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> brownWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> brownWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> bubbleColumn() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bubble_column"));
    }

    default @NotNull Feature.Identity<BlockBase> bubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bubble_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> bubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bubble_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> bubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> bubbleCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bubble_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> buddingAmethyst() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "budding_amethyst"));
    }

    default @NotNull Feature.Identity<BlockBase> bush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bush"));
    }

    default @NotNull Feature.Identity<BlockBase> cactus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cactus"));
    }

    default @NotNull Feature.Identity<BlockBase> cactusFlower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cactus_flower"));
    }

    default @NotNull Feature.Identity<BlockBase> cake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cake"));
    }

    default @NotNull Feature.Identity<BlockBase> calcite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite"));
    }

    default @NotNull Feature.Identity<BlockBase> calcitePillar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_pillar"));
    }

    default @NotNull Feature.Identity<BlockBase> calciteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> calciteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> calciteWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> calibratedSculkSensor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calibrated_sculk_sensor"));
    }

    default @NotNull Feature.Identity<BlockBase> campfire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "campfire"));
    }

    default @NotNull Feature.Identity<BlockBase> candle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "candle"));
    }

    default @NotNull Feature.Identity<BlockBase> candleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> carrots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "carrots"));
    }

    default @NotNull Feature.Identity<BlockBase> cartographyTable() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cartography_table"));
    }

    default @NotNull Feature.Identity<BlockBase> carvedPumpkin() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "carved_pumpkin"));
    }

    default @NotNull Feature.Identity<BlockBase> cauldron() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cauldron"));
    }

    default @NotNull Feature.Identity<BlockBase> caveAir() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cave_air"));
    }

    default @NotNull Feature.Identity<BlockBase> caveVines() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cave_vines"));
    }

    default @NotNull Feature.Identity<BlockBase> caveVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cave_vines_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> chainCommandBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chain_command_block"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_button"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_door"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_log"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> cherrySapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> cherrySign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> cherrySlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> cherryWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> chest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chest"));
    }

    default @NotNull Feature.Identity<BlockBase> chippedAnvil() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chipped_anvil"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledBookshelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_bookshelf"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledCinnabar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_cinnabar"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_nether_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledPackedIce() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_packed_ice"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledPolishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_polished_blackstone"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_quartz_block"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_red_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledResinBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_resin_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledSoulshale() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_soulshale"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledSulfur() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_sulfur"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledTuff() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_tuff"));
    }

    default @NotNull Feature.Identity<BlockBase> chiseledTuffBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_tuff_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> chorusFlower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chorus_flower"));
    }

    default @NotNull Feature.Identity<BlockBase> chorusPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chorus_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> clay() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "clay"));
    }

    default @NotNull Feature.Identity<BlockBase> closedEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "closed_eyeblossom"));
    }

    default @NotNull Feature.Identity<BlockBase> coalBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "coal_block"));
    }

    default @NotNull Feature.Identity<BlockBase> coalOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "coal_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> coarseDirt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "coarse_dirt"));
    }

    default @NotNull Feature.Identity<BlockBase> cobbledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobbled_deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> cobbledDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobbled_deepslate_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cobbledDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobbled_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cobbledDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobbled_deepslate_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> cobblestone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobblestone"));
    }

    default @NotNull Feature.Identity<BlockBase> cobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobblestone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobblestone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> cobweb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cobweb"));
    }

    default @NotNull Feature.Identity<BlockBase> cocoa() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cocoa"));
    }

    default @NotNull Feature.Identity<BlockBase> commandBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "command_block"));
    }

    default @NotNull Feature.Identity<BlockBase> comparator() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "comparator"));
    }

    default @NotNull Feature.Identity<BlockBase> composter() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "composter"));
    }

    default @NotNull Feature.Identity<BlockBase> conduit() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "conduit"));
    }

    default @NotNull Feature.Identity<BlockBase> copperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> copperBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_block"));
    }

    default @NotNull Feature.Identity<BlockBase> copperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> copperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> copperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> copperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> copperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> copperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> copperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> copperOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> copperTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> copperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> copperWallTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_wall_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> cornflower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cornflower"));
    }

    default @NotNull Feature.Identity<BlockBase> crackedDeepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cracked_deepslate_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> crackedDeepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cracked_deepslate_tiles"));
    }

    default @NotNull Feature.Identity<BlockBase> crackedNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cracked_nether_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> crackedPolishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cracked_polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> crackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> crafter() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crafter"));
    }

    default @NotNull Feature.Identity<BlockBase> craftingTable() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crafting_table"));
    }

    default @NotNull Feature.Identity<BlockBase> creakingHeart() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "creaking_heart"));
    }

    default @NotNull Feature.Identity<BlockBase> creeperHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "creeper_head"));
    }

    default @NotNull Feature.Identity<BlockBase> creeperWallHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "creeper_wall_head"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_button"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_door"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonFungus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_fungus"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_hyphae"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonNylium() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_nylium"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> crimsonWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> cryingObsidian() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crying_obsidian"));
    }

    default @NotNull Feature.Identity<BlockBase> cutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> cutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cutRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_red_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> cutRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cutSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> cutSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cut_sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> cyanWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> damagedAnvil() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "damaged_anvil"));
    }

    default @NotNull Feature.Identity<BlockBase> dandelion() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dandelion"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_button"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_door"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> darkOakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> darkPrismarine() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_prismarine"));
    }

    default @NotNull Feature.Identity<BlockBase> darkPrismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_prismarine_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> darkPrismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_prismarine_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> daylightDetector() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "daylight_detector"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBrainCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_brain_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBrainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_brain_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBrainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_brain_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBrainCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_brain_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_bubble_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_bubble_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBubbleCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_bubble_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> deadFireCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_fire_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> deadFireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_fire_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> deadFireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_fire_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadFireCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_fire_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadHornCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_horn_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> deadHornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_horn_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> deadHornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_horn_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadHornCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_horn_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadTubeCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_tube_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> deadTubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_tube_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> deadTubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_tube_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> deadTubeCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dead_tube_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> decoratedPot() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "decorated_pot"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateCoalOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_coal_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateCopperOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_copper_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateDiamondOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_diamond_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateEmeraldOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_emerald_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateGoldOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_gold_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateIronOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_iron_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateLapisOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_lapis_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateRedstoneOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_redstone_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateTileSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_tile_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateTileStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_tile_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateTileWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_tile_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> deepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "deepslate_tiles"));
    }

    default @NotNull Feature.Identity<BlockBase> detectorRail() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "detector_rail"));
    }

    default @NotNull Feature.Identity<BlockBase> diamondBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diamond_block"));
    }

    default @NotNull Feature.Identity<BlockBase> diamondOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diamond_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> diorite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diorite"));
    }

    default @NotNull Feature.Identity<BlockBase> dioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diorite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> dioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diorite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> dioriteWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "diorite_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> dirt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dirt"));
    }

    default @NotNull Feature.Identity<BlockBase> dirtPath() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dirt_path"));
    }

    default @NotNull Feature.Identity<BlockBase> dispenser() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dispenser"));
    }

    default @NotNull Feature.Identity<BlockBase> dragonEgg() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dragon_egg"));
    }

    default @NotNull Feature.Identity<BlockBase> dragonHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dragon_head"));
    }

    default @NotNull Feature.Identity<BlockBase> dragonWallHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dragon_wall_head"));
    }

    default @NotNull Feature.Identity<BlockBase> driedGhast() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dried_ghast"));
    }

    default @NotNull Feature.Identity<BlockBase> driedKelpBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dried_kelp_block"));
    }

    default @NotNull Feature.Identity<BlockBase> dripstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dripstone_block"));
    }

    default @NotNull Feature.Identity<BlockBase> dropper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dropper"));
    }

    default @NotNull Feature.Identity<BlockBase> emeraldBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "emerald_block"));
    }

    default @NotNull Feature.Identity<BlockBase> emeraldOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "emerald_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> enchantingTable() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "enchanting_table"));
    }

    default @NotNull Feature.Identity<BlockBase> endGateway() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_gateway"));
    }

    default @NotNull Feature.Identity<BlockBase> endPortal() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_portal"));
    }

    default @NotNull Feature.Identity<BlockBase> endPortalFrame() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_portal_frame"));
    }

    default @NotNull Feature.Identity<BlockBase> endRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> endStone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_stone"));
    }

    default @NotNull Feature.Identity<BlockBase> endStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> endStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> endStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> endStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "end_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> enderChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ender_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> exposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> farmland() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "farmland"));
    }

    default @NotNull Feature.Identity<BlockBase> fern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fern"));
    }

    default @NotNull Feature.Identity<BlockBase> fire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fire"));
    }

    default @NotNull Feature.Identity<BlockBase> fireCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fire_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> fireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fire_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> fireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fire_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> fireCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fire_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> fireflyBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "firefly_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> fletchingTable() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "fletching_table"));
    }

    default @NotNull Feature.Identity<BlockBase> flowerPot() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "flower_pot"));
    }

    default @NotNull Feature.Identity<BlockBase> floweringAzalea() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "flowering_azalea"));
    }

    default @NotNull Feature.Identity<BlockBase> floweringAzaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "flowering_azalea_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> frogspawn() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "frogspawn"));
    }

    default @NotNull Feature.Identity<BlockBase> frostedIce() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "frosted_ice"));
    }

    default @NotNull Feature.Identity<BlockBase> furnace() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "furnace"));
    }

    default @NotNull Feature.Identity<BlockBase> gildedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gilded_blackstone"));
    }

    default @NotNull Feature.Identity<BlockBase> glass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "glass"));
    }

    default @NotNull Feature.Identity<BlockBase> glassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> glowLichen() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "glow_lichen"));
    }

    default @NotNull Feature.Identity<BlockBase> glowstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "glowstone"));
    }

    default @NotNull Feature.Identity<BlockBase> goldBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gold_block"));
    }

    default @NotNull Feature.Identity<BlockBase> goldOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gold_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> goldenDandelion() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "golden_dandelion"));
    }

    default @NotNull Feature.Identity<BlockBase> granite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "granite"));
    }

    default @NotNull Feature.Identity<BlockBase> graniteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "granite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> graniteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "granite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> graniteWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "granite_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> grassBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "grass_block"));
    }

    default @NotNull Feature.Identity<BlockBase> gravel() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gravel"));
    }

    default @NotNull Feature.Identity<BlockBase> grayBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> grayBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> grayCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> grayCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> grayCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> grayConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> grayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> grayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> grayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> grayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> grayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> grayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> grayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> grayWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> grayWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> grayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> grayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> greenBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> greenBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> greenCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> greenCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> greenCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> greenConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> greenConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> greenConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> greenConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> greenShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> greenStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> greenStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> greenTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> greenWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> greenWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> greenWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> greenWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> grindstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "grindstone"));
    }

    default @NotNull Feature.Identity<BlockBase> hangingRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "hanging_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> hayBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "hay_block"));
    }

    default @NotNull Feature.Identity<BlockBase> heavyCore() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "heavy_core"));
    }

    default @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "heavy_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> honeyBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "honey_block"));
    }

    default @NotNull Feature.Identity<BlockBase> honeycombBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "honeycomb_block"));
    }

    default @NotNull Feature.Identity<BlockBase> hopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "hopper"));
    }

    default @NotNull Feature.Identity<BlockBase> hornCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "horn_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> hornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "horn_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> hornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "horn_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> hornCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "horn_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> ice() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ice"));
    }

    default @NotNull Feature.Identity<BlockBase> iceCrystal() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ice_crystal"));
    }

    default @NotNull Feature.Identity<BlockBase> icicle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "icicle"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedCobblestone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_cobblestone"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedStone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_stone"));
    }

    default @NotNull Feature.Identity<BlockBase> infestedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "infested_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> ironBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> ironBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_block"));
    }

    default @NotNull Feature.Identity<BlockBase> ironChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> ironDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_door"));
    }

    default @NotNull Feature.Identity<BlockBase> ironOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> ironTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "iron_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> jackOLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jack_olantern"));
    }

    default @NotNull Feature.Identity<BlockBase> jigsaw() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jigsaw"));
    }

    default @NotNull Feature.Identity<BlockBase> jukebox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jukebox"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_button"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_door"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_log"));
    }

    default @NotNull Feature.Identity<BlockBase> junglePlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> junglePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> jungleWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> kelp() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "kelp"));
    }

    default @NotNull Feature.Identity<BlockBase> kelpPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "kelp_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> ladder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ladder"));
    }

    default @NotNull Feature.Identity<BlockBase> lantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> lapisBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lapis_block"));
    }

    default @NotNull Feature.Identity<BlockBase> lapisOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lapis_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> largeAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "large_amethyst_bud"));
    }

    default @NotNull Feature.Identity<BlockBase> largeFern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "large_fern"));
    }

    default @NotNull Feature.Identity<BlockBase> lava() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lava"));
    }

    default @NotNull Feature.Identity<BlockBase> lavaCauldron() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lava_cauldron"));
    }

    default @NotNull Feature.Identity<BlockBase> leafLitter() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "leaf_litter"));
    }

    default @NotNull Feature.Identity<BlockBase> lectern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lectern"));
    }

    default @NotNull Feature.Identity<BlockBase> lever() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lever"));
    }

    default @NotNull Feature.Identity<BlockBase> light() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> lightBlueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> lightGrayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> lightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> lilac() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lilac"));
    }

    default @NotNull Feature.Identity<BlockBase> lilyOfTheValley() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lily_of_the_valley"));
    }

    default @NotNull Feature.Identity<BlockBase> lilyPad() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lily_pad"));
    }

    default @NotNull Feature.Identity<BlockBase> limeBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> limeBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> limeCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> limeCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> limeCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> limeConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> limeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> limeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> limeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> limeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> limeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> limeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> limeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> limeWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> limeWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> limeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> limeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> lodestone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lodestone"));
    }

    default @NotNull Feature.Identity<BlockBase> loom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "loom"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> magentaWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> magmaBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magma_block"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_button"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_door"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_log"));
    }

    default @NotNull Feature.Identity<BlockBase> mangrovePlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> mangrovePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> mangrovePropagule() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_propagule"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> mangroveWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> mediumAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "medium_amethyst_bud"));
    }

    default @NotNull Feature.Identity<BlockBase> melon() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "melon"));
    }

    default @NotNull Feature.Identity<BlockBase> melonStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "melon_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> mossBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "moss_block"));
    }

    default @NotNull Feature.Identity<BlockBase> mossCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "moss_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyCobblestone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_cobblestone"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyCobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_cobblestone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyCobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_cobblestone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> mossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> movingPiston() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "moving_piston"));
    }

    default @NotNull Feature.Identity<BlockBase> mud() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mud"));
    }

    default @NotNull Feature.Identity<BlockBase> mudBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mud_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> mudBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mud_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> mudBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mud_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> mudBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mud_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> muddyMangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "muddy_mangrove_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> mushroomStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mushroom_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> mycelium() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mycelium"));
    }

    default @NotNull Feature.Identity<BlockBase> netherBrickFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_brick_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> netherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> netherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> netherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> netherBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> netherGoldOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_gold_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> netherPortal() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_portal"));
    }

    default @NotNull Feature.Identity<BlockBase> netherQuartzOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_quartz_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> netherSprouts() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_sprouts"));
    }

    default @NotNull Feature.Identity<BlockBase> netherWart() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_wart"));
    }

    default @NotNull Feature.Identity<BlockBase> netherWartBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "nether_wart_block"));
    }

    default @NotNull Feature.Identity<BlockBase> netheriteBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "netherite_block"));
    }

    default @NotNull Feature.Identity<BlockBase> netherrack() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "netherrack"));
    }

    default @NotNull Feature.Identity<BlockBase> noteBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "note_block"));
    }

    default @NotNull Feature.Identity<BlockBase> oakButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_button"));
    }

    default @NotNull Feature.Identity<BlockBase> oakDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_door"));
    }

    default @NotNull Feature.Identity<BlockBase> oakFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> oakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> oakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> oakLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> oakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> oakPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> oakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> oakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> oakShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> oakSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> oakSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> oakStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> oakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> oakWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> oakWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> oakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> observer() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "observer"));
    }

    default @NotNull Feature.Identity<BlockBase> obsidian() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "obsidian"));
    }

    default @NotNull Feature.Identity<BlockBase> ochreFroglight() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ochre_froglight"));
    }

    default @NotNull Feature.Identity<BlockBase> openEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "open_eyeblossom"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> orangePoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_poplar_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> orangeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> oxeyeDaisy() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxeye_daisy"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> oxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> packedIce() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice"));
    }

    default @NotNull Feature.Identity<BlockBase> packedIceBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> packedIceBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> packedIceBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> packedIceBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> packedMud() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_mud"));
    }

    default @NotNull Feature.Identity<BlockBase> paleHangingMoss() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_hanging_moss"));
    }

    default @NotNull Feature.Identity<BlockBase> paleMossBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_block"));
    }

    default @NotNull Feature.Identity<BlockBase> paleMossCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_moss_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_button"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_door"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> paleOakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> pearlescentFroglight() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pearlescent_froglight"));
    }

    default @NotNull Feature.Identity<BlockBase> peony() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "peony"));
    }

    default @NotNull Feature.Identity<BlockBase> petrifiedOakSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "petrified_oak_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> piglinHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "piglin_head"));
    }

    default @NotNull Feature.Identity<BlockBase> piglinWallHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "piglin_wall_head"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkPetals() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_petals"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> pinkWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> piston() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "piston"));
    }

    default @NotNull Feature.Identity<BlockBase> pistonHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "piston_head"));
    }

    default @NotNull Feature.Identity<BlockBase> pitcherCrop() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pitcher_crop"));
    }

    default @NotNull Feature.Identity<BlockBase> pitcherPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pitcher_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> playerHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "player_head"));
    }

    default @NotNull Feature.Identity<BlockBase> playerWallHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "player_wall_head"));
    }

    default @NotNull Feature.Identity<BlockBase> podzol() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "podzol"));
    }

    default @NotNull Feature.Identity<BlockBase> pointedDripstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pointed_dripstone"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedAndesite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_andesite"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedAndesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_andesite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedAndesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_andesite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBasalt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_basalt"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_button"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedBlackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_blackstone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalcite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCalciteWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCinnabar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedCinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_deepslate_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_deepslate_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDiorite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_diorite"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_diorite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedDioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_diorite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedGranite() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_granite"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedGraniteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_granite_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedGraniteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_granite_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedSulfur() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedSulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedSulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedSulfurWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedTuff() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_tuff"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedTuffSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_tuff_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedTuffStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_tuff_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> polishedTuffWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_tuff_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_button"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_door"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_log"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> poplarWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> poppy() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poppy"));
    }

    default @NotNull Feature.Identity<BlockBase> potatoes() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potatoes"));
    }

    default @NotNull Feature.Identity<BlockBase> potentSulfur() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potent_sulfur"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_acacia_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedAllium() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_allium"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedAzaleaBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_azalea_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedAzureBluet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_azure_bluet"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedBamboo() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_bamboo"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedBirchSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_birch_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedBlueOrchid() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_blue_orchid"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedBrownMushroom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_brown_mushroom"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedCactus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_cactus"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedCherrySapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_cherry_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedClosedEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_closed_eyeblossom"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedCornflower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_cornflower"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedCrimsonFungus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_crimson_fungus"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedCrimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_crimson_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedDandelion() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_dandelion"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_dark_oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedDeadBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_dead_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedFern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_fern"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedFloweringAzaleaBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_flowering_azalea_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedGoldenDandelion() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_golden_dandelion"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedJungleSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_jungle_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedLilyOfTheValley() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_lily_of_the_valley"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedMangrovePropagule() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_mangrove_propagule"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedOakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedOpenEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_open_eyeblossom"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedOrangeTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_orange_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_oxeye_daisy"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedPaleOakSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_pale_oak_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedPinkTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_pink_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedPoplarSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_poplar_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedPoppy() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_poppy"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedRedMushroom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_red_mushroom"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedRedTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_red_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedSpruceSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_spruce_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedTorchflower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_torchflower"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedWarpedFungus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_warped_fungus"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedWarpedRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_warped_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedWhiteTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_white_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> pottedWitherRose() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_wither_rose"));
    }

    default @NotNull Feature.Identity<BlockBase> powderSnow() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "powder_snow"));
    }

    default @NotNull Feature.Identity<BlockBase> powderSnowCauldron() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "powder_snow_cauldron"));
    }

    default @NotNull Feature.Identity<BlockBase> poweredRail() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "powered_rail"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarine() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> prismarineWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "prismarine_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> pumpkin() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pumpkin"));
    }

    default @NotNull Feature.Identity<BlockBase> pumpkinStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pumpkin_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> purpleWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> purpurBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purpur_block"));
    }

    default @NotNull Feature.Identity<BlockBase> purpurPillar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purpur_pillar"));
    }

    default @NotNull Feature.Identity<BlockBase> purpurSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purpur_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> purpurStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purpur_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> quartzBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "quartz_block"));
    }

    default @NotNull Feature.Identity<BlockBase> quartzBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "quartz_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> quartzPillar() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "quartz_pillar"));
    }

    default @NotNull Feature.Identity<BlockBase> quartzSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "quartz_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> quartzStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "quartz_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> rail() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "rail"));
    }

    default @NotNull Feature.Identity<BlockBase> rawCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "raw_copper_block"));
    }

    default @NotNull Feature.Identity<BlockBase> rawGoldBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "raw_gold_block"));
    }

    default @NotNull Feature.Identity<BlockBase> rawIronBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "raw_iron_block"));
    }

    default @NotNull Feature.Identity<BlockBase> redBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> redBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> redCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> redCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> redCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> redConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> redConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> redConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> redConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> redGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> redMushroom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_mushroom"));
    }

    default @NotNull Feature.Identity<BlockBase> redMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_mushroom_block"));
    }

    default @NotNull Feature.Identity<BlockBase> redNetherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_nether_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> redNetherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> redNetherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_nether_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> redNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_nether_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> redPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_poplar_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> redSand() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_sand"));
    }

    default @NotNull Feature.Identity<BlockBase> redSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> redSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> redSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> redSandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_sandstone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> redShrub() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_shrub"));
    }

    default @NotNull Feature.Identity<BlockBase> redShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> redStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> redStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> redTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> redTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> redWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> redWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> redWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> redWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_block"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneLamp() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_lamp"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneOre() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_ore"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneWallTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_wall_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> redstoneWire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "redstone_wire"));
    }

    default @NotNull Feature.Identity<BlockBase> reinforcedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "reinforced_deepslate"));
    }

    default @NotNull Feature.Identity<BlockBase> repeater() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "repeater"));
    }

    default @NotNull Feature.Identity<BlockBase> repeatingCommandBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "repeating_command_block"));
    }

    default @NotNull Feature.Identity<BlockBase> resinBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_block"));
    }

    default @NotNull Feature.Identity<BlockBase> resinBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> resinBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> resinBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> resinBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> resinClump() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_clump"));
    }

    default @NotNull Feature.Identity<BlockBase> respawnAnchor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "respawn_anchor"));
    }

    default @NotNull Feature.Identity<BlockBase> rootedDirt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "rooted_dirt"));
    }

    default @NotNull Feature.Identity<BlockBase> roseBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "rose_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> sand() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sand"));
    }

    default @NotNull Feature.Identity<BlockBase> sandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> sandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> sandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sandstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> sandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sandstone_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> scaffolding() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "scaffolding"));
    }

    default @NotNull Feature.Identity<BlockBase> sculk() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sculk"));
    }

    default @NotNull Feature.Identity<BlockBase> sculkCatalyst() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sculk_catalyst"));
    }

    default @NotNull Feature.Identity<BlockBase> sculkSensor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sculk_sensor"));
    }

    default @NotNull Feature.Identity<BlockBase> sculkShrieker() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sculk_shrieker"));
    }

    default @NotNull Feature.Identity<BlockBase> sculkVein() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sculk_vein"));
    }

    default @NotNull Feature.Identity<BlockBase> seaLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sea_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> seaPickle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sea_pickle"));
    }

    default @NotNull Feature.Identity<BlockBase> seagrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "seagrass"));
    }

    default @NotNull Feature.Identity<BlockBase> shelfMushroom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "shelf_mushroom"));
    }

    default @NotNull Feature.Identity<BlockBase> shortDryGrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "short_dry_grass"));
    }

    default @NotNull Feature.Identity<BlockBase> shortGrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "short_grass"));
    }

    default @NotNull Feature.Identity<BlockBase> shroomlight() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "shroomlight"));
    }

    default @NotNull Feature.Identity<BlockBase> shulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> skeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "skeleton_skull"));
    }

    default @NotNull Feature.Identity<BlockBase> skeletonWallSkull() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "skeleton_wall_skull"));
    }

    default @NotNull Feature.Identity<BlockBase> slimeBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "slime_block"));
    }

    default @NotNull Feature.Identity<BlockBase> smallAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "small_amethyst_bud"));
    }

    default @NotNull Feature.Identity<BlockBase> smallDripleaf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "small_dripleaf"));
    }

    default @NotNull Feature.Identity<BlockBase> smithingTable() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smithing_table"));
    }

    default @NotNull Feature.Identity<BlockBase> smoker() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smoker"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothBasalt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_basalt"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothQuartz() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_quartz"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothQuartzSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_quartz_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothQuartzStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_quartz_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_red_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothRedSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothSandstone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_sandstone"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_sandstone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothStone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_stone"));
    }

    default @NotNull Feature.Identity<BlockBase> smoothStoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "smooth_stone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> snifferEgg() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sniffer_egg"));
    }

    default @NotNull Feature.Identity<BlockBase> snow() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow"));
    }

    default @NotNull Feature.Identity<BlockBase> snowBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_block"));
    }

    default @NotNull Feature.Identity<BlockBase> snowBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> snowBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> snowBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> snowBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> soulCampfire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_campfire"));
    }

    default @NotNull Feature.Identity<BlockBase> soulFire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_fire"));
    }

    default @NotNull Feature.Identity<BlockBase> soulLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> soulSand() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_sand"));
    }

    default @NotNull Feature.Identity<BlockBase> soulSoil() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_soil"));
    }

    default @NotNull Feature.Identity<BlockBase> soulTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> soulWallTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "soul_wall_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> spawner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spawner"));
    }

    default @NotNull Feature.Identity<BlockBase> sponge() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sponge"));
    }

    default @NotNull Feature.Identity<BlockBase> sporeBlossom() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spore_blossom"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_button"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_door"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_log"));
    }

    default @NotNull Feature.Identity<BlockBase> sprucePlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> sprucePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceSapling() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_sapling"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> spruceWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> stickyPiston() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sticky_piston"));
    }

    default @NotNull Feature.Identity<BlockBase> stone() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_button"));
    }

    default @NotNull Feature.Identity<BlockBase> stonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> stoneStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stone_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> stonecutter() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stonecutter"));
    }

    default @NotNull Feature.Identity<BlockBase> strawBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "straw_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedAcaciaLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_acacia_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedAcaciaWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_acacia_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedBambooBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_bamboo_block"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedBirchLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_birch_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedBirchWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_birch_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedCherryLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_cherry_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedCherryWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_cherry_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedCrimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_crimson_hyphae"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedCrimsonStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_crimson_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedDarkOakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_dark_oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedDarkOakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_dark_oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedJungleLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_jungle_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedJungleWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_jungle_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedMangroveLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_mangrove_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedMangroveWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_mangrove_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedOakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedOakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedPaleOakLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedPaleOakWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_pale_oak_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedPoplarLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedPoplarWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedSpruceLog() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_spruce_log"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedSpruceWood() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_spruce_wood"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedWarpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_warped_hyphae"));
    }

    default @NotNull Feature.Identity<BlockBase> strippedWarpedStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_warped_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> structureBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "structure_block"));
    }

    default @NotNull Feature.Identity<BlockBase> structureVoid() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "structure_void"));
    }

    default @NotNull Feature.Identity<BlockBase> sugarCane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sugar_cane"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfur() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurSpike() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_spike"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> sulfurWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> sunflower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sunflower"));
    }

    default @NotNull Feature.Identity<BlockBase> suspiciousGravel() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "suspicious_gravel"));
    }

    default @NotNull Feature.Identity<BlockBase> suspiciousSand() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "suspicious_sand"));
    }

    default @NotNull Feature.Identity<BlockBase> sweetBerryBush() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sweet_berry_bush"));
    }

    default @NotNull Feature.Identity<BlockBase> tallDryGrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tall_dry_grass"));
    }

    default @NotNull Feature.Identity<BlockBase> tallGrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tall_grass"));
    }

    default @NotNull Feature.Identity<BlockBase> tallSeagrass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tall_seagrass"));
    }

    default @NotNull Feature.Identity<BlockBase> target() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "target"));
    }

    default @NotNull Feature.Identity<BlockBase> terracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> testBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_block"));
    }

    default @NotNull Feature.Identity<BlockBase> testInstanceBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_instance_block"));
    }

    default @NotNull Feature.Identity<BlockBase> tintedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tinted_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> tnt() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tnt"));
    }

    default @NotNull Feature.Identity<BlockBase> torch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "torch"));
    }

    default @NotNull Feature.Identity<BlockBase> torchflower() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "torchflower"));
    }

    default @NotNull Feature.Identity<BlockBase> torchflowerCrop() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "torchflower_crop"));
    }

    default @NotNull Feature.Identity<BlockBase> trappedChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "trapped_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> trialSpawner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "trial_spawner"));
    }

    default @NotNull Feature.Identity<BlockBase> tripwire() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tripwire"));
    }

    default @NotNull Feature.Identity<BlockBase> tripwireHook() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tripwire_hook"));
    }

    default @NotNull Feature.Identity<BlockBase> tubeCoral() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tube_coral"));
    }

    default @NotNull Feature.Identity<BlockBase> tubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tube_coral_block"));
    }

    default @NotNull Feature.Identity<BlockBase> tubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tube_coral_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> tubeCoralWallFan() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tube_coral_wall_fan"));
    }

    default @NotNull Feature.Identity<BlockBase> tuff() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_brick_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_brick_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffBrickWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_brick_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffBricks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_bricks"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> tuffWall() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tuff_wall"));
    }

    default @NotNull Feature.Identity<BlockBase> turtleEgg() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "turtle_egg"));
    }

    default @NotNull Feature.Identity<BlockBase> twistingVines() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "twisting_vines"));
    }

    default @NotNull Feature.Identity<BlockBase> twistingVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "twisting_vines_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> vault() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "vault"));
    }

    default @NotNull Feature.Identity<BlockBase> verdantFroglight() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "verdant_froglight"));
    }

    default @NotNull Feature.Identity<BlockBase> vine() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "vine"));
    }

    default @NotNull Feature.Identity<BlockBase> voidAir() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "void_air"));
    }

    default @NotNull Feature.Identity<BlockBase> wallTorch() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wall_torch"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedButton() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_button"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_door"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedFence() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_fence"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedFenceGate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_fence_gate"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedFungus() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_fungus"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_hyphae"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedNylium() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_nylium"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedPlanks() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_planks"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_pressure_plate"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedRoots() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_roots"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedShelf() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_shelf"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedStem() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_stem"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedWallHangingSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_wall_hanging_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedWallSign() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_wall_sign"));
    }

    default @NotNull Feature.Identity<BlockBase> warpedWartBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_wart_block"));
    }

    default @NotNull Feature.Identity<BlockBase> water() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "water"));
    }

    default @NotNull Feature.Identity<BlockBase> waterCauldron() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "water_cauldron"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_block"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedExposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedOxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> waxedWeatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_door"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> weatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<BlockBase> weepingVines() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weeping_vines"));
    }

    default @NotNull Feature.Identity<BlockBase> weepingVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weeping_vines_plant"));
    }

    default @NotNull Feature.Identity<BlockBase> wetSponge() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wet_sponge"));
    }

    default @NotNull Feature.Identity<BlockBase> wheat() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wheat"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteTulip() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_tulip"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> whiteWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> wildflowers() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wildflowers"));
    }

    default @NotNull Feature.Identity<BlockBase> witherRose() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wither_rose"));
    }

    default @NotNull Feature.Identity<BlockBase> witherSkeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wither_skeleton_skull"));
    }

    default @NotNull Feature.Identity<BlockBase> witherSkeletonWallSkull() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wither_skeleton_wall_skull"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowBed() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_bed"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowCandle() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_candle"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowCandleCake() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_candle_cake"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowCarpet() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_carpet"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowConcrete() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_powder"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_poplar_leaves"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_shulker_box"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_stained_glass"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowTerracotta() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_terracotta"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowWallBanner() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wall_banner"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowWool() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_slab"));
    }

    default @NotNull Feature.Identity<BlockBase> yellowWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_stairs"));
    }

    default @NotNull Feature.Identity<BlockBase> zombieHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "zombie_head"));
    }

    default @NotNull Feature.Identity<BlockBase> zombieWallHead() {
        return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "zombie_wall_head"));
    }

}
