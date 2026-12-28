package dev.lucaargolo.nexo.platform.minecraft.feature.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.sound.MinecraftSounds;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftSoundsImpl implements MinecraftSounds {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftSoundsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable SoundBase ambientBasaltDeltasAdditions() {
        return get("ambient.basalt_deltas.additions");
    }

    @Override
    public @Nullable SoundBase ambientBasaltDeltasLoop() {
        return get("ambient.basalt_deltas.loop");
    }

    @Override
    public @Nullable SoundBase ambientBasaltDeltasMood() {
        return get("ambient.basalt_deltas.mood");
    }

    @Override
    public @Nullable SoundBase ambientCave() {
        return get("ambient.cave");
    }

    @Override
    public @Nullable SoundBase ambientCrimsonForestAdditions() {
        return get("ambient.crimson_forest.additions");
    }

    @Override
    public @Nullable SoundBase ambientCrimsonForestLoop() {
        return get("ambient.crimson_forest.loop");
    }

    @Override
    public @Nullable SoundBase ambientCrimsonForestMood() {
        return get("ambient.crimson_forest.mood");
    }

    @Override
    public @Nullable SoundBase ambientNetherWastesAdditions() {
        return get("ambient.nether_wastes.additions");
    }

    @Override
    public @Nullable SoundBase ambientNetherWastesLoop() {
        return get("ambient.nether_wastes.loop");
    }

    @Override
    public @Nullable SoundBase ambientNetherWastesMood() {
        return get("ambient.nether_wastes.mood");
    }

    @Override
    public @Nullable SoundBase ambientSoulSandValleyAdditions() {
        return get("ambient.soul_sand_valley.additions");
    }

    @Override
    public @Nullable SoundBase ambientSoulSandValleyLoop() {
        return get("ambient.soul_sand_valley.loop");
    }

    @Override
    public @Nullable SoundBase ambientSoulSandValleyMood() {
        return get("ambient.soul_sand_valley.mood");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterEnter() {
        return get("ambient.underwater.enter");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterExit() {
        return get("ambient.underwater.exit");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterLoop() {
        return get("ambient.underwater.loop");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterLoopAdditions() {
        return get("ambient.underwater.loop.additions");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterLoopAdditionsRare() {
        return get("ambient.underwater.loop.additions.rare");
    }

    @Override
    public @Nullable SoundBase ambientUnderwaterLoopAdditionsUltraRare() {
        return get("ambient.underwater.loop.additions.ultra_rare");
    }

    @Override
    public @Nullable SoundBase ambientWarpedForestAdditions() {
        return get("ambient.warped_forest.additions");
    }

    @Override
    public @Nullable SoundBase ambientWarpedForestLoop() {
        return get("ambient.warped_forest.loop");
    }

    @Override
    public @Nullable SoundBase ambientWarpedForestMood() {
        return get("ambient.warped_forest.mood");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockBreak() {
        return get("block.amethyst_block.break");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockChime() {
        return get("block.amethyst_block.chime");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockFall() {
        return get("block.amethyst_block.fall");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockHit() {
        return get("block.amethyst_block.hit");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockPlace() {
        return get("block.amethyst_block.place");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockResonate() {
        return get("block.amethyst_block.resonate");
    }

    @Override
    public @Nullable SoundBase blockAmethystBlockStep() {
        return get("block.amethyst_block.step");
    }

    @Override
    public @Nullable SoundBase blockAmethystClusterBreak() {
        return get("block.amethyst_cluster.break");
    }

    @Override
    public @Nullable SoundBase blockAmethystClusterFall() {
        return get("block.amethyst_cluster.fall");
    }

    @Override
    public @Nullable SoundBase blockAmethystClusterHit() {
        return get("block.amethyst_cluster.hit");
    }

    @Override
    public @Nullable SoundBase blockAmethystClusterPlace() {
        return get("block.amethyst_cluster.place");
    }

    @Override
    public @Nullable SoundBase blockAmethystClusterStep() {
        return get("block.amethyst_cluster.step");
    }

    @Override
    public @Nullable SoundBase blockAncientDebrisBreak() {
        return get("block.ancient_debris.break");
    }

    @Override
    public @Nullable SoundBase blockAncientDebrisFall() {
        return get("block.ancient_debris.fall");
    }

    @Override
    public @Nullable SoundBase blockAncientDebrisHit() {
        return get("block.ancient_debris.hit");
    }

    @Override
    public @Nullable SoundBase blockAncientDebrisPlace() {
        return get("block.ancient_debris.place");
    }

    @Override
    public @Nullable SoundBase blockAncientDebrisStep() {
        return get("block.ancient_debris.step");
    }

    @Override
    public @Nullable SoundBase blockAnvilBreak() {
        return get("block.anvil.break");
    }

    @Override
    public @Nullable SoundBase blockAnvilDestroy() {
        return get("block.anvil.destroy");
    }

    @Override
    public @Nullable SoundBase blockAnvilFall() {
        return get("block.anvil.fall");
    }

    @Override
    public @Nullable SoundBase blockAnvilHit() {
        return get("block.anvil.hit");
    }

    @Override
    public @Nullable SoundBase blockAnvilLand() {
        return get("block.anvil.land");
    }

    @Override
    public @Nullable SoundBase blockAnvilPlace() {
        return get("block.anvil.place");
    }

    @Override
    public @Nullable SoundBase blockAnvilStep() {
        return get("block.anvil.step");
    }

    @Override
    public @Nullable SoundBase blockAnvilUse() {
        return get("block.anvil.use");
    }

    @Override
    public @Nullable SoundBase blockAzaleaBreak() {
        return get("block.azalea.break");
    }

    @Override
    public @Nullable SoundBase blockAzaleaFall() {
        return get("block.azalea.fall");
    }

    @Override
    public @Nullable SoundBase blockAzaleaHit() {
        return get("block.azalea.hit");
    }

    @Override
    public @Nullable SoundBase blockAzaleaPlace() {
        return get("block.azalea.place");
    }

    @Override
    public @Nullable SoundBase blockAzaleaStep() {
        return get("block.azalea.step");
    }

    @Override
    public @Nullable SoundBase blockAzaleaLeavesBreak() {
        return get("block.azalea_leaves.break");
    }

    @Override
    public @Nullable SoundBase blockAzaleaLeavesFall() {
        return get("block.azalea_leaves.fall");
    }

    @Override
    public @Nullable SoundBase blockAzaleaLeavesHit() {
        return get("block.azalea_leaves.hit");
    }

    @Override
    public @Nullable SoundBase blockAzaleaLeavesPlace() {
        return get("block.azalea_leaves.place");
    }

    @Override
    public @Nullable SoundBase blockAzaleaLeavesStep() {
        return get("block.azalea_leaves.step");
    }

    @Override
    public @Nullable SoundBase blockBambooBreak() {
        return get("block.bamboo.break");
    }

    @Override
    public @Nullable SoundBase blockBambooFall() {
        return get("block.bamboo.fall");
    }

    @Override
    public @Nullable SoundBase blockBambooHit() {
        return get("block.bamboo.hit");
    }

    @Override
    public @Nullable SoundBase blockBambooPlace() {
        return get("block.bamboo.place");
    }

    @Override
    public @Nullable SoundBase blockBambooStep() {
        return get("block.bamboo.step");
    }

    @Override
    public @Nullable SoundBase blockBambooSaplingBreak() {
        return get("block.bamboo_sapling.break");
    }

    @Override
    public @Nullable SoundBase blockBambooSaplingHit() {
        return get("block.bamboo_sapling.hit");
    }

    @Override
    public @Nullable SoundBase blockBambooSaplingPlace() {
        return get("block.bamboo_sapling.place");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodBreak() {
        return get("block.bamboo_wood.break");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodFall() {
        return get("block.bamboo_wood.fall");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHit() {
        return get("block.bamboo_wood.hit");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodPlace() {
        return get("block.bamboo_wood.place");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodStep() {
        return get("block.bamboo_wood.step");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodButtonClickOff() {
        return get("block.bamboo_wood_button.click_off");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodButtonClickOn() {
        return get("block.bamboo_wood_button.click_on");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodDoorClose() {
        return get("block.bamboo_wood_door.close");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodDoorOpen() {
        return get("block.bamboo_wood_door.open");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodFenceGateClose() {
        return get("block.bamboo_wood_fence_gate.close");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodFenceGateOpen() {
        return get("block.bamboo_wood_fence_gate.open");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHangingSignBreak() {
        return get("block.bamboo_wood_hanging_sign.break");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHangingSignFall() {
        return get("block.bamboo_wood_hanging_sign.fall");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHangingSignHit() {
        return get("block.bamboo_wood_hanging_sign.hit");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHangingSignPlace() {
        return get("block.bamboo_wood_hanging_sign.place");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodHangingSignStep() {
        return get("block.bamboo_wood_hanging_sign.step");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodPressurePlateClickOff() {
        return get("block.bamboo_wood_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodPressurePlateClickOn() {
        return get("block.bamboo_wood_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodTrapdoorClose() {
        return get("block.bamboo_wood_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockBambooWoodTrapdoorOpen() {
        return get("block.bamboo_wood_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockBarrelClose() {
        return get("block.barrel.close");
    }

    @Override
    public @Nullable SoundBase blockBarrelOpen() {
        return get("block.barrel.open");
    }

    @Override
    public @Nullable SoundBase blockBasaltBreak() {
        return get("block.basalt.break");
    }

    @Override
    public @Nullable SoundBase blockBasaltFall() {
        return get("block.basalt.fall");
    }

    @Override
    public @Nullable SoundBase blockBasaltHit() {
        return get("block.basalt.hit");
    }

    @Override
    public @Nullable SoundBase blockBasaltPlace() {
        return get("block.basalt.place");
    }

    @Override
    public @Nullable SoundBase blockBasaltStep() {
        return get("block.basalt.step");
    }

    @Override
    public @Nullable SoundBase blockBeaconActivate() {
        return get("block.beacon.activate");
    }

    @Override
    public @Nullable SoundBase blockBeaconAmbient() {
        return get("block.beacon.ambient");
    }

    @Override
    public @Nullable SoundBase blockBeaconDeactivate() {
        return get("block.beacon.deactivate");
    }

    @Override
    public @Nullable SoundBase blockBeaconPowerSelect() {
        return get("block.beacon.power_select");
    }

    @Override
    public @Nullable SoundBase blockBeehiveDrip() {
        return get("block.beehive.drip");
    }

    @Override
    public @Nullable SoundBase blockBeehiveEnter() {
        return get("block.beehive.enter");
    }

    @Override
    public @Nullable SoundBase blockBeehiveExit() {
        return get("block.beehive.exit");
    }

    @Override
    public @Nullable SoundBase blockBeehiveShear() {
        return get("block.beehive.shear");
    }

    @Override
    public @Nullable SoundBase blockBeehiveWork() {
        return get("block.beehive.work");
    }

    @Override
    public @Nullable SoundBase blockBellResonate() {
        return get("block.bell.resonate");
    }

    @Override
    public @Nullable SoundBase blockBellUse() {
        return get("block.bell.use");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafBreak() {
        return get("block.big_dripleaf.break");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafFall() {
        return get("block.big_dripleaf.fall");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafHit() {
        return get("block.big_dripleaf.hit");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafPlace() {
        return get("block.big_dripleaf.place");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafStep() {
        return get("block.big_dripleaf.step");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafTiltDown() {
        return get("block.big_dripleaf.tilt_down");
    }

    @Override
    public @Nullable SoundBase blockBigDripleafTiltUp() {
        return get("block.big_dripleaf.tilt_up");
    }

    @Override
    public @Nullable SoundBase blockBlastfurnaceFireCrackle() {
        return get("block.blastfurnace.fire_crackle");
    }

    @Override
    public @Nullable SoundBase blockBoneBlockBreak() {
        return get("block.bone_block.break");
    }

    @Override
    public @Nullable SoundBase blockBoneBlockFall() {
        return get("block.bone_block.fall");
    }

    @Override
    public @Nullable SoundBase blockBoneBlockHit() {
        return get("block.bone_block.hit");
    }

    @Override
    public @Nullable SoundBase blockBoneBlockPlace() {
        return get("block.bone_block.place");
    }

    @Override
    public @Nullable SoundBase blockBoneBlockStep() {
        return get("block.bone_block.step");
    }

    @Override
    public @Nullable SoundBase blockBrewingStandBrew() {
        return get("block.brewing_stand.brew");
    }

    @Override
    public @Nullable SoundBase blockBubbleColumnBubblePop() {
        return get("block.bubble_column.bubble_pop");
    }

    @Override
    public @Nullable SoundBase blockBubbleColumnUpwardsAmbient() {
        return get("block.bubble_column.upwards_ambient");
    }

    @Override
    public @Nullable SoundBase blockBubbleColumnUpwardsInside() {
        return get("block.bubble_column.upwards_inside");
    }

    @Override
    public @Nullable SoundBase blockBubbleColumnWhirlpoolAmbient() {
        return get("block.bubble_column.whirlpool_ambient");
    }

    @Override
    public @Nullable SoundBase blockBubbleColumnWhirlpoolInside() {
        return get("block.bubble_column.whirlpool_inside");
    }

    @Override
    public @Nullable SoundBase blockCakeAddCandle() {
        return get("block.cake.add_candle");
    }

    @Override
    public @Nullable SoundBase blockCalciteBreak() {
        return get("block.calcite.break");
    }

    @Override
    public @Nullable SoundBase blockCalciteFall() {
        return get("block.calcite.fall");
    }

    @Override
    public @Nullable SoundBase blockCalciteHit() {
        return get("block.calcite.hit");
    }

    @Override
    public @Nullable SoundBase blockCalcitePlace() {
        return get("block.calcite.place");
    }

    @Override
    public @Nullable SoundBase blockCalciteStep() {
        return get("block.calcite.step");
    }

    @Override
    public @Nullable SoundBase blockCampfireCrackle() {
        return get("block.campfire.crackle");
    }

    @Override
    public @Nullable SoundBase blockCandleAmbient() {
        return get("block.candle.ambient");
    }

    @Override
    public @Nullable SoundBase blockCandleBreak() {
        return get("block.candle.break");
    }

    @Override
    public @Nullable SoundBase blockCandleExtinguish() {
        return get("block.candle.extinguish");
    }

    @Override
    public @Nullable SoundBase blockCandleFall() {
        return get("block.candle.fall");
    }

    @Override
    public @Nullable SoundBase blockCandleHit() {
        return get("block.candle.hit");
    }

    @Override
    public @Nullable SoundBase blockCandlePlace() {
        return get("block.candle.place");
    }

    @Override
    public @Nullable SoundBase blockCandleStep() {
        return get("block.candle.step");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesBreak() {
        return get("block.cave_vines.break");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesFall() {
        return get("block.cave_vines.fall");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesHit() {
        return get("block.cave_vines.hit");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesPickBerries() {
        return get("block.cave_vines.pick_berries");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesPlace() {
        return get("block.cave_vines.place");
    }

    @Override
    public @Nullable SoundBase blockCaveVinesStep() {
        return get("block.cave_vines.step");
    }

    @Override
    public @Nullable SoundBase blockChainBreak() {
        return get("block.chain.break");
    }

    @Override
    public @Nullable SoundBase blockChainFall() {
        return get("block.chain.fall");
    }

    @Override
    public @Nullable SoundBase blockChainHit() {
        return get("block.chain.hit");
    }

    @Override
    public @Nullable SoundBase blockChainPlace() {
        return get("block.chain.place");
    }

    @Override
    public @Nullable SoundBase blockChainStep() {
        return get("block.chain.step");
    }

    @Override
    public @Nullable SoundBase blockCherryLeavesBreak() {
        return get("block.cherry_leaves.break");
    }

    @Override
    public @Nullable SoundBase blockCherryLeavesFall() {
        return get("block.cherry_leaves.fall");
    }

    @Override
    public @Nullable SoundBase blockCherryLeavesHit() {
        return get("block.cherry_leaves.hit");
    }

    @Override
    public @Nullable SoundBase blockCherryLeavesPlace() {
        return get("block.cherry_leaves.place");
    }

    @Override
    public @Nullable SoundBase blockCherryLeavesStep() {
        return get("block.cherry_leaves.step");
    }

    @Override
    public @Nullable SoundBase blockCherrySaplingBreak() {
        return get("block.cherry_sapling.break");
    }

    @Override
    public @Nullable SoundBase blockCherrySaplingFall() {
        return get("block.cherry_sapling.fall");
    }

    @Override
    public @Nullable SoundBase blockCherrySaplingHit() {
        return get("block.cherry_sapling.hit");
    }

    @Override
    public @Nullable SoundBase blockCherrySaplingPlace() {
        return get("block.cherry_sapling.place");
    }

    @Override
    public @Nullable SoundBase blockCherrySaplingStep() {
        return get("block.cherry_sapling.step");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodBreak() {
        return get("block.cherry_wood.break");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodFall() {
        return get("block.cherry_wood.fall");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHit() {
        return get("block.cherry_wood.hit");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodPlace() {
        return get("block.cherry_wood.place");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodStep() {
        return get("block.cherry_wood.step");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodButtonClickOff() {
        return get("block.cherry_wood_button.click_off");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodButtonClickOn() {
        return get("block.cherry_wood_button.click_on");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodDoorClose() {
        return get("block.cherry_wood_door.close");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodDoorOpen() {
        return get("block.cherry_wood_door.open");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodFenceGateClose() {
        return get("block.cherry_wood_fence_gate.close");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodFenceGateOpen() {
        return get("block.cherry_wood_fence_gate.open");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHangingSignBreak() {
        return get("block.cherry_wood_hanging_sign.break");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHangingSignFall() {
        return get("block.cherry_wood_hanging_sign.fall");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHangingSignHit() {
        return get("block.cherry_wood_hanging_sign.hit");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHangingSignPlace() {
        return get("block.cherry_wood_hanging_sign.place");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodHangingSignStep() {
        return get("block.cherry_wood_hanging_sign.step");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodPressurePlateClickOff() {
        return get("block.cherry_wood_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodPressurePlateClickOn() {
        return get("block.cherry_wood_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodTrapdoorClose() {
        return get("block.cherry_wood_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockCherryWoodTrapdoorOpen() {
        return get("block.cherry_wood_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockChestClose() {
        return get("block.chest.close");
    }

    @Override
    public @Nullable SoundBase blockChestLocked() {
        return get("block.chest.locked");
    }

    @Override
    public @Nullable SoundBase blockChestOpen() {
        return get("block.chest.open");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfBreak() {
        return get("block.chiseled_bookshelf.break");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfFall() {
        return get("block.chiseled_bookshelf.fall");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfHit() {
        return get("block.chiseled_bookshelf.hit");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfInsert() {
        return get("block.chiseled_bookshelf.insert");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfInsertEnchanted() {
        return get("block.chiseled_bookshelf.insert.enchanted");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfPickup() {
        return get("block.chiseled_bookshelf.pickup");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfPickupEnchanted() {
        return get("block.chiseled_bookshelf.pickup.enchanted");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfPlace() {
        return get("block.chiseled_bookshelf.place");
    }

    @Override
    public @Nullable SoundBase blockChiseledBookshelfStep() {
        return get("block.chiseled_bookshelf.step");
    }

    @Override
    public @Nullable SoundBase blockChorusFlowerDeath() {
        return get("block.chorus_flower.death");
    }

    @Override
    public @Nullable SoundBase blockChorusFlowerGrow() {
        return get("block.chorus_flower.grow");
    }

    @Override
    public @Nullable SoundBase blockCobwebBreak() {
        return get("block.cobweb.break");
    }

    @Override
    public @Nullable SoundBase blockCobwebFall() {
        return get("block.cobweb.fall");
    }

    @Override
    public @Nullable SoundBase blockCobwebHit() {
        return get("block.cobweb.hit");
    }

    @Override
    public @Nullable SoundBase blockCobwebPlace() {
        return get("block.cobweb.place");
    }

    @Override
    public @Nullable SoundBase blockCobwebStep() {
        return get("block.cobweb.step");
    }

    @Override
    public @Nullable SoundBase blockComparatorClick() {
        return get("block.comparator.click");
    }

    @Override
    public @Nullable SoundBase blockComposterEmpty() {
        return get("block.composter.empty");
    }

    @Override
    public @Nullable SoundBase blockComposterFill() {
        return get("block.composter.fill");
    }

    @Override
    public @Nullable SoundBase blockComposterFillSuccess() {
        return get("block.composter.fill_success");
    }

    @Override
    public @Nullable SoundBase blockComposterReady() {
        return get("block.composter.ready");
    }

    @Override
    public @Nullable SoundBase blockConduitActivate() {
        return get("block.conduit.activate");
    }

    @Override
    public @Nullable SoundBase blockConduitAmbient() {
        return get("block.conduit.ambient");
    }

    @Override
    public @Nullable SoundBase blockConduitAmbientShort() {
        return get("block.conduit.ambient.short");
    }

    @Override
    public @Nullable SoundBase blockConduitAttackTarget() {
        return get("block.conduit.attack.target");
    }

    @Override
    public @Nullable SoundBase blockConduitDeactivate() {
        return get("block.conduit.deactivate");
    }

    @Override
    public @Nullable SoundBase blockCopperBreak() {
        return get("block.copper.break");
    }

    @Override
    public @Nullable SoundBase blockCopperFall() {
        return get("block.copper.fall");
    }

    @Override
    public @Nullable SoundBase blockCopperHit() {
        return get("block.copper.hit");
    }

    @Override
    public @Nullable SoundBase blockCopperPlace() {
        return get("block.copper.place");
    }

    @Override
    public @Nullable SoundBase blockCopperStep() {
        return get("block.copper.step");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbBreak() {
        return get("block.copper_bulb.break");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbFall() {
        return get("block.copper_bulb.fall");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbHit() {
        return get("block.copper_bulb.hit");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbPlace() {
        return get("block.copper_bulb.place");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbStep() {
        return get("block.copper_bulb.step");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbTurnOff() {
        return get("block.copper_bulb.turn_off");
    }

    @Override
    public @Nullable SoundBase blockCopperBulbTurnOn() {
        return get("block.copper_bulb.turn_on");
    }

    @Override
    public @Nullable SoundBase blockCopperDoorClose() {
        return get("block.copper_door.close");
    }

    @Override
    public @Nullable SoundBase blockCopperDoorOpen() {
        return get("block.copper_door.open");
    }

    @Override
    public @Nullable SoundBase blockCopperGrateBreak() {
        return get("block.copper_grate.break");
    }

    @Override
    public @Nullable SoundBase blockCopperGrateFall() {
        return get("block.copper_grate.fall");
    }

    @Override
    public @Nullable SoundBase blockCopperGrateHit() {
        return get("block.copper_grate.hit");
    }

    @Override
    public @Nullable SoundBase blockCopperGratePlace() {
        return get("block.copper_grate.place");
    }

    @Override
    public @Nullable SoundBase blockCopperGrateStep() {
        return get("block.copper_grate.step");
    }

    @Override
    public @Nullable SoundBase blockCopperTrapdoorClose() {
        return get("block.copper_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockCopperTrapdoorOpen() {
        return get("block.copper_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockCoralBlockBreak() {
        return get("block.coral_block.break");
    }

    @Override
    public @Nullable SoundBase blockCoralBlockFall() {
        return get("block.coral_block.fall");
    }

    @Override
    public @Nullable SoundBase blockCoralBlockHit() {
        return get("block.coral_block.hit");
    }

    @Override
    public @Nullable SoundBase blockCoralBlockPlace() {
        return get("block.coral_block.place");
    }

    @Override
    public @Nullable SoundBase blockCoralBlockStep() {
        return get("block.coral_block.step");
    }

    @Override
    public @Nullable SoundBase blockCrafterCraft() {
        return get("block.crafter.craft");
    }

    @Override
    public @Nullable SoundBase blockCrafterFail() {
        return get("block.crafter.fail");
    }

    @Override
    public @Nullable SoundBase blockCropBreak() {
        return get("block.crop.break");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotBreak() {
        return get("block.decorated_pot.break");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotFall() {
        return get("block.decorated_pot.fall");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotHit() {
        return get("block.decorated_pot.hit");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotInsert() {
        return get("block.decorated_pot.insert");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotInsertFail() {
        return get("block.decorated_pot.insert_fail");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotPlace() {
        return get("block.decorated_pot.place");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotShatter() {
        return get("block.decorated_pot.shatter");
    }

    @Override
    public @Nullable SoundBase blockDecoratedPotStep() {
        return get("block.decorated_pot.step");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBreak() {
        return get("block.deepslate.break");
    }

    @Override
    public @Nullable SoundBase blockDeepslateFall() {
        return get("block.deepslate.fall");
    }

    @Override
    public @Nullable SoundBase blockDeepslateHit() {
        return get("block.deepslate.hit");
    }

    @Override
    public @Nullable SoundBase blockDeepslatePlace() {
        return get("block.deepslate.place");
    }

    @Override
    public @Nullable SoundBase blockDeepslateStep() {
        return get("block.deepslate.step");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBricksBreak() {
        return get("block.deepslate_bricks.break");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBricksFall() {
        return get("block.deepslate_bricks.fall");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBricksHit() {
        return get("block.deepslate_bricks.hit");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBricksPlace() {
        return get("block.deepslate_bricks.place");
    }

    @Override
    public @Nullable SoundBase blockDeepslateBricksStep() {
        return get("block.deepslate_bricks.step");
    }

    @Override
    public @Nullable SoundBase blockDeepslateTilesBreak() {
        return get("block.deepslate_tiles.break");
    }

    @Override
    public @Nullable SoundBase blockDeepslateTilesFall() {
        return get("block.deepslate_tiles.fall");
    }

    @Override
    public @Nullable SoundBase blockDeepslateTilesHit() {
        return get("block.deepslate_tiles.hit");
    }

    @Override
    public @Nullable SoundBase blockDeepslateTilesPlace() {
        return get("block.deepslate_tiles.place");
    }

    @Override
    public @Nullable SoundBase blockDeepslateTilesStep() {
        return get("block.deepslate_tiles.step");
    }

    @Override
    public @Nullable SoundBase blockDispenserDispense() {
        return get("block.dispenser.dispense");
    }

    @Override
    public @Nullable SoundBase blockDispenserFail() {
        return get("block.dispenser.fail");
    }

    @Override
    public @Nullable SoundBase blockDispenserLaunch() {
        return get("block.dispenser.launch");
    }

    @Override
    public @Nullable SoundBase blockDripstoneBlockBreak() {
        return get("block.dripstone_block.break");
    }

    @Override
    public @Nullable SoundBase blockDripstoneBlockFall() {
        return get("block.dripstone_block.fall");
    }

    @Override
    public @Nullable SoundBase blockDripstoneBlockHit() {
        return get("block.dripstone_block.hit");
    }

    @Override
    public @Nullable SoundBase blockDripstoneBlockPlace() {
        return get("block.dripstone_block.place");
    }

    @Override
    public @Nullable SoundBase blockDripstoneBlockStep() {
        return get("block.dripstone_block.step");
    }

    @Override
    public @Nullable SoundBase blockEnchantmentTableUse() {
        return get("block.enchantment_table.use");
    }

    @Override
    public @Nullable SoundBase blockEndGatewaySpawn() {
        return get("block.end_gateway.spawn");
    }

    @Override
    public @Nullable SoundBase blockEndPortalSpawn() {
        return get("block.end_portal.spawn");
    }

    @Override
    public @Nullable SoundBase blockEndPortalFrameFill() {
        return get("block.end_portal_frame.fill");
    }

    @Override
    public @Nullable SoundBase blockEnderChestClose() {
        return get("block.ender_chest.close");
    }

    @Override
    public @Nullable SoundBase blockEnderChestOpen() {
        return get("block.ender_chest.open");
    }

    @Override
    public @Nullable SoundBase blockFenceGateClose() {
        return get("block.fence_gate.close");
    }

    @Override
    public @Nullable SoundBase blockFenceGateOpen() {
        return get("block.fence_gate.open");
    }

    @Override
    public @Nullable SoundBase blockFireAmbient() {
        return get("block.fire.ambient");
    }

    @Override
    public @Nullable SoundBase blockFireExtinguish() {
        return get("block.fire.extinguish");
    }

    @Override
    public @Nullable SoundBase blockFloweringAzaleaBreak() {
        return get("block.flowering_azalea.break");
    }

    @Override
    public @Nullable SoundBase blockFloweringAzaleaFall() {
        return get("block.flowering_azalea.fall");
    }

    @Override
    public @Nullable SoundBase blockFloweringAzaleaHit() {
        return get("block.flowering_azalea.hit");
    }

    @Override
    public @Nullable SoundBase blockFloweringAzaleaPlace() {
        return get("block.flowering_azalea.place");
    }

    @Override
    public @Nullable SoundBase blockFloweringAzaleaStep() {
        return get("block.flowering_azalea.step");
    }

    @Override
    public @Nullable SoundBase blockFroglightBreak() {
        return get("block.froglight.break");
    }

    @Override
    public @Nullable SoundBase blockFroglightFall() {
        return get("block.froglight.fall");
    }

    @Override
    public @Nullable SoundBase blockFroglightHit() {
        return get("block.froglight.hit");
    }

    @Override
    public @Nullable SoundBase blockFroglightPlace() {
        return get("block.froglight.place");
    }

    @Override
    public @Nullable SoundBase blockFroglightStep() {
        return get("block.froglight.step");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnBreak() {
        return get("block.frogspawn.break");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnFall() {
        return get("block.frogspawn.fall");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnHatch() {
        return get("block.frogspawn.hatch");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnHit() {
        return get("block.frogspawn.hit");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnPlace() {
        return get("block.frogspawn.place");
    }

    @Override
    public @Nullable SoundBase blockFrogspawnStep() {
        return get("block.frogspawn.step");
    }

    @Override
    public @Nullable SoundBase blockFungusBreak() {
        return get("block.fungus.break");
    }

    @Override
    public @Nullable SoundBase blockFungusFall() {
        return get("block.fungus.fall");
    }

    @Override
    public @Nullable SoundBase blockFungusHit() {
        return get("block.fungus.hit");
    }

    @Override
    public @Nullable SoundBase blockFungusPlace() {
        return get("block.fungus.place");
    }

    @Override
    public @Nullable SoundBase blockFungusStep() {
        return get("block.fungus.step");
    }

    @Override
    public @Nullable SoundBase blockFurnaceFireCrackle() {
        return get("block.furnace.fire_crackle");
    }

    @Override
    public @Nullable SoundBase blockGildedBlackstoneBreak() {
        return get("block.gilded_blackstone.break");
    }

    @Override
    public @Nullable SoundBase blockGildedBlackstoneFall() {
        return get("block.gilded_blackstone.fall");
    }

    @Override
    public @Nullable SoundBase blockGildedBlackstoneHit() {
        return get("block.gilded_blackstone.hit");
    }

    @Override
    public @Nullable SoundBase blockGildedBlackstonePlace() {
        return get("block.gilded_blackstone.place");
    }

    @Override
    public @Nullable SoundBase blockGildedBlackstoneStep() {
        return get("block.gilded_blackstone.step");
    }

    @Override
    public @Nullable SoundBase blockGlassBreak() {
        return get("block.glass.break");
    }

    @Override
    public @Nullable SoundBase blockGlassFall() {
        return get("block.glass.fall");
    }

    @Override
    public @Nullable SoundBase blockGlassHit() {
        return get("block.glass.hit");
    }

    @Override
    public @Nullable SoundBase blockGlassPlace() {
        return get("block.glass.place");
    }

    @Override
    public @Nullable SoundBase blockGlassStep() {
        return get("block.glass.step");
    }

    @Override
    public @Nullable SoundBase blockGrassBreak() {
        return get("block.grass.break");
    }

    @Override
    public @Nullable SoundBase blockGrassFall() {
        return get("block.grass.fall");
    }

    @Override
    public @Nullable SoundBase blockGrassHit() {
        return get("block.grass.hit");
    }

    @Override
    public @Nullable SoundBase blockGrassPlace() {
        return get("block.grass.place");
    }

    @Override
    public @Nullable SoundBase blockGrassStep() {
        return get("block.grass.step");
    }

    @Override
    public @Nullable SoundBase blockGravelBreak() {
        return get("block.gravel.break");
    }

    @Override
    public @Nullable SoundBase blockGravelFall() {
        return get("block.gravel.fall");
    }

    @Override
    public @Nullable SoundBase blockGravelHit() {
        return get("block.gravel.hit");
    }

    @Override
    public @Nullable SoundBase blockGravelPlace() {
        return get("block.gravel.place");
    }

    @Override
    public @Nullable SoundBase blockGravelStep() {
        return get("block.gravel.step");
    }

    @Override
    public @Nullable SoundBase blockGrindstoneUse() {
        return get("block.grindstone.use");
    }

    @Override
    public @Nullable SoundBase blockGrowingPlantCrop() {
        return get("block.growing_plant.crop");
    }

    @Override
    public @Nullable SoundBase blockHangingRootsBreak() {
        return get("block.hanging_roots.break");
    }

    @Override
    public @Nullable SoundBase blockHangingRootsFall() {
        return get("block.hanging_roots.fall");
    }

    @Override
    public @Nullable SoundBase blockHangingRootsHit() {
        return get("block.hanging_roots.hit");
    }

    @Override
    public @Nullable SoundBase blockHangingRootsPlace() {
        return get("block.hanging_roots.place");
    }

    @Override
    public @Nullable SoundBase blockHangingRootsStep() {
        return get("block.hanging_roots.step");
    }

    @Override
    public @Nullable SoundBase blockHangingSignBreak() {
        return get("block.hanging_sign.break");
    }

    @Override
    public @Nullable SoundBase blockHangingSignFall() {
        return get("block.hanging_sign.fall");
    }

    @Override
    public @Nullable SoundBase blockHangingSignHit() {
        return get("block.hanging_sign.hit");
    }

    @Override
    public @Nullable SoundBase blockHangingSignPlace() {
        return get("block.hanging_sign.place");
    }

    @Override
    public @Nullable SoundBase blockHangingSignStep() {
        return get("block.hanging_sign.step");
    }

    @Override
    public @Nullable SoundBase blockHangingSignWaxedInteractFail() {
        return get("block.hanging_sign.waxed_interact_fail");
    }

    @Override
    public @Nullable SoundBase blockHeavyCoreBreak() {
        return get("block.heavy_core.break");
    }

    @Override
    public @Nullable SoundBase blockHeavyCoreFall() {
        return get("block.heavy_core.fall");
    }

    @Override
    public @Nullable SoundBase blockHeavyCoreHit() {
        return get("block.heavy_core.hit");
    }

    @Override
    public @Nullable SoundBase blockHeavyCorePlace() {
        return get("block.heavy_core.place");
    }

    @Override
    public @Nullable SoundBase blockHeavyCoreStep() {
        return get("block.heavy_core.step");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockBreak() {
        return get("block.honey_block.break");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockFall() {
        return get("block.honey_block.fall");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockHit() {
        return get("block.honey_block.hit");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockPlace() {
        return get("block.honey_block.place");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockSlide() {
        return get("block.honey_block.slide");
    }

    @Override
    public @Nullable SoundBase blockHoneyBlockStep() {
        return get("block.honey_block.step");
    }

    @Override
    public @Nullable SoundBase blockIronDoorClose() {
        return get("block.iron_door.close");
    }

    @Override
    public @Nullable SoundBase blockIronDoorOpen() {
        return get("block.iron_door.open");
    }

    @Override
    public @Nullable SoundBase blockIronTrapdoorClose() {
        return get("block.iron_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockIronTrapdoorOpen() {
        return get("block.iron_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockLadderBreak() {
        return get("block.ladder.break");
    }

    @Override
    public @Nullable SoundBase blockLadderFall() {
        return get("block.ladder.fall");
    }

    @Override
    public @Nullable SoundBase blockLadderHit() {
        return get("block.ladder.hit");
    }

    @Override
    public @Nullable SoundBase blockLadderPlace() {
        return get("block.ladder.place");
    }

    @Override
    public @Nullable SoundBase blockLadderStep() {
        return get("block.ladder.step");
    }

    @Override
    public @Nullable SoundBase blockLanternBreak() {
        return get("block.lantern.break");
    }

    @Override
    public @Nullable SoundBase blockLanternFall() {
        return get("block.lantern.fall");
    }

    @Override
    public @Nullable SoundBase blockLanternHit() {
        return get("block.lantern.hit");
    }

    @Override
    public @Nullable SoundBase blockLanternPlace() {
        return get("block.lantern.place");
    }

    @Override
    public @Nullable SoundBase blockLanternStep() {
        return get("block.lantern.step");
    }

    @Override
    public @Nullable SoundBase blockLargeAmethystBudBreak() {
        return get("block.large_amethyst_bud.break");
    }

    @Override
    public @Nullable SoundBase blockLargeAmethystBudPlace() {
        return get("block.large_amethyst_bud.place");
    }

    @Override
    public @Nullable SoundBase blockLavaAmbient() {
        return get("block.lava.ambient");
    }

    @Override
    public @Nullable SoundBase blockLavaExtinguish() {
        return get("block.lava.extinguish");
    }

    @Override
    public @Nullable SoundBase blockLavaPop() {
        return get("block.lava.pop");
    }

    @Override
    public @Nullable SoundBase blockLeverClick() {
        return get("block.lever.click");
    }

    @Override
    public @Nullable SoundBase blockLilyPadPlace() {
        return get("block.lily_pad.place");
    }

    @Override
    public @Nullable SoundBase blockLodestoneBreak() {
        return get("block.lodestone.break");
    }

    @Override
    public @Nullable SoundBase blockLodestoneFall() {
        return get("block.lodestone.fall");
    }

    @Override
    public @Nullable SoundBase blockLodestoneHit() {
        return get("block.lodestone.hit");
    }

    @Override
    public @Nullable SoundBase blockLodestonePlace() {
        return get("block.lodestone.place");
    }

    @Override
    public @Nullable SoundBase blockLodestoneStep() {
        return get("block.lodestone.step");
    }

    @Override
    public @Nullable SoundBase blockMangroveRootsBreak() {
        return get("block.mangrove_roots.break");
    }

    @Override
    public @Nullable SoundBase blockMangroveRootsFall() {
        return get("block.mangrove_roots.fall");
    }

    @Override
    public @Nullable SoundBase blockMangroveRootsHit() {
        return get("block.mangrove_roots.hit");
    }

    @Override
    public @Nullable SoundBase blockMangroveRootsPlace() {
        return get("block.mangrove_roots.place");
    }

    @Override
    public @Nullable SoundBase blockMangroveRootsStep() {
        return get("block.mangrove_roots.step");
    }

    @Override
    public @Nullable SoundBase blockMediumAmethystBudBreak() {
        return get("block.medium_amethyst_bud.break");
    }

    @Override
    public @Nullable SoundBase blockMediumAmethystBudPlace() {
        return get("block.medium_amethyst_bud.place");
    }

    @Override
    public @Nullable SoundBase blockMetalBreak() {
        return get("block.metal.break");
    }

    @Override
    public @Nullable SoundBase blockMetalFall() {
        return get("block.metal.fall");
    }

    @Override
    public @Nullable SoundBase blockMetalHit() {
        return get("block.metal.hit");
    }

    @Override
    public @Nullable SoundBase blockMetalPlace() {
        return get("block.metal.place");
    }

    @Override
    public @Nullable SoundBase blockMetalStep() {
        return get("block.metal.step");
    }

    @Override
    public @Nullable SoundBase blockMetalPressurePlateClickOff() {
        return get("block.metal_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockMetalPressurePlateClickOn() {
        return get("block.metal_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockMossBreak() {
        return get("block.moss.break");
    }

    @Override
    public @Nullable SoundBase blockMossFall() {
        return get("block.moss.fall");
    }

    @Override
    public @Nullable SoundBase blockMossHit() {
        return get("block.moss.hit");
    }

    @Override
    public @Nullable SoundBase blockMossPlace() {
        return get("block.moss.place");
    }

    @Override
    public @Nullable SoundBase blockMossStep() {
        return get("block.moss.step");
    }

    @Override
    public @Nullable SoundBase blockMossCarpetBreak() {
        return get("block.moss_carpet.break");
    }

    @Override
    public @Nullable SoundBase blockMossCarpetFall() {
        return get("block.moss_carpet.fall");
    }

    @Override
    public @Nullable SoundBase blockMossCarpetHit() {
        return get("block.moss_carpet.hit");
    }

    @Override
    public @Nullable SoundBase blockMossCarpetPlace() {
        return get("block.moss_carpet.place");
    }

    @Override
    public @Nullable SoundBase blockMossCarpetStep() {
        return get("block.moss_carpet.step");
    }

    @Override
    public @Nullable SoundBase blockMudBreak() {
        return get("block.mud.break");
    }

    @Override
    public @Nullable SoundBase blockMudFall() {
        return get("block.mud.fall");
    }

    @Override
    public @Nullable SoundBase blockMudHit() {
        return get("block.mud.hit");
    }

    @Override
    public @Nullable SoundBase blockMudPlace() {
        return get("block.mud.place");
    }

    @Override
    public @Nullable SoundBase blockMudStep() {
        return get("block.mud.step");
    }

    @Override
    public @Nullable SoundBase blockMudBricksBreak() {
        return get("block.mud_bricks.break");
    }

    @Override
    public @Nullable SoundBase blockMudBricksFall() {
        return get("block.mud_bricks.fall");
    }

    @Override
    public @Nullable SoundBase blockMudBricksHit() {
        return get("block.mud_bricks.hit");
    }

    @Override
    public @Nullable SoundBase blockMudBricksPlace() {
        return get("block.mud_bricks.place");
    }

    @Override
    public @Nullable SoundBase blockMudBricksStep() {
        return get("block.mud_bricks.step");
    }

    @Override
    public @Nullable SoundBase blockMuddyMangroveRootsBreak() {
        return get("block.muddy_mangrove_roots.break");
    }

    @Override
    public @Nullable SoundBase blockMuddyMangroveRootsFall() {
        return get("block.muddy_mangrove_roots.fall");
    }

    @Override
    public @Nullable SoundBase blockMuddyMangroveRootsHit() {
        return get("block.muddy_mangrove_roots.hit");
    }

    @Override
    public @Nullable SoundBase blockMuddyMangroveRootsPlace() {
        return get("block.muddy_mangrove_roots.place");
    }

    @Override
    public @Nullable SoundBase blockMuddyMangroveRootsStep() {
        return get("block.muddy_mangrove_roots.step");
    }

    @Override
    public @Nullable SoundBase blockNetherBricksBreak() {
        return get("block.nether_bricks.break");
    }

    @Override
    public @Nullable SoundBase blockNetherBricksFall() {
        return get("block.nether_bricks.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherBricksHit() {
        return get("block.nether_bricks.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherBricksPlace() {
        return get("block.nether_bricks.place");
    }

    @Override
    public @Nullable SoundBase blockNetherBricksStep() {
        return get("block.nether_bricks.step");
    }

    @Override
    public @Nullable SoundBase blockNetherGoldOreBreak() {
        return get("block.nether_gold_ore.break");
    }

    @Override
    public @Nullable SoundBase blockNetherGoldOreFall() {
        return get("block.nether_gold_ore.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherGoldOreHit() {
        return get("block.nether_gold_ore.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherGoldOrePlace() {
        return get("block.nether_gold_ore.place");
    }

    @Override
    public @Nullable SoundBase blockNetherGoldOreStep() {
        return get("block.nether_gold_ore.step");
    }

    @Override
    public @Nullable SoundBase blockNetherOreBreak() {
        return get("block.nether_ore.break");
    }

    @Override
    public @Nullable SoundBase blockNetherOreFall() {
        return get("block.nether_ore.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherOreHit() {
        return get("block.nether_ore.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherOrePlace() {
        return get("block.nether_ore.place");
    }

    @Override
    public @Nullable SoundBase blockNetherOreStep() {
        return get("block.nether_ore.step");
    }

    @Override
    public @Nullable SoundBase blockNetherSproutsBreak() {
        return get("block.nether_sprouts.break");
    }

    @Override
    public @Nullable SoundBase blockNetherSproutsFall() {
        return get("block.nether_sprouts.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherSproutsHit() {
        return get("block.nether_sprouts.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherSproutsPlace() {
        return get("block.nether_sprouts.place");
    }

    @Override
    public @Nullable SoundBase blockNetherSproutsStep() {
        return get("block.nether_sprouts.step");
    }

    @Override
    public @Nullable SoundBase blockNetherWartBreak() {
        return get("block.nether_wart.break");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodBreak() {
        return get("block.nether_wood.break");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodFall() {
        return get("block.nether_wood.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHit() {
        return get("block.nether_wood.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodPlace() {
        return get("block.nether_wood.place");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodStep() {
        return get("block.nether_wood.step");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodButtonClickOff() {
        return get("block.nether_wood_button.click_off");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodButtonClickOn() {
        return get("block.nether_wood_button.click_on");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodDoorClose() {
        return get("block.nether_wood_door.close");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodDoorOpen() {
        return get("block.nether_wood_door.open");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodFenceGateClose() {
        return get("block.nether_wood_fence_gate.close");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodFenceGateOpen() {
        return get("block.nether_wood_fence_gate.open");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHangingSignBreak() {
        return get("block.nether_wood_hanging_sign.break");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHangingSignFall() {
        return get("block.nether_wood_hanging_sign.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHangingSignHit() {
        return get("block.nether_wood_hanging_sign.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHangingSignPlace() {
        return get("block.nether_wood_hanging_sign.place");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodHangingSignStep() {
        return get("block.nether_wood_hanging_sign.step");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodPressurePlateClickOff() {
        return get("block.nether_wood_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodPressurePlateClickOn() {
        return get("block.nether_wood_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodTrapdoorClose() {
        return get("block.nether_wood_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockNetherWoodTrapdoorOpen() {
        return get("block.nether_wood_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockNetheriteBlockBreak() {
        return get("block.netherite_block.break");
    }

    @Override
    public @Nullable SoundBase blockNetheriteBlockFall() {
        return get("block.netherite_block.fall");
    }

    @Override
    public @Nullable SoundBase blockNetheriteBlockHit() {
        return get("block.netherite_block.hit");
    }

    @Override
    public @Nullable SoundBase blockNetheriteBlockPlace() {
        return get("block.netherite_block.place");
    }

    @Override
    public @Nullable SoundBase blockNetheriteBlockStep() {
        return get("block.netherite_block.step");
    }

    @Override
    public @Nullable SoundBase blockNetherrackBreak() {
        return get("block.netherrack.break");
    }

    @Override
    public @Nullable SoundBase blockNetherrackFall() {
        return get("block.netherrack.fall");
    }

    @Override
    public @Nullable SoundBase blockNetherrackHit() {
        return get("block.netherrack.hit");
    }

    @Override
    public @Nullable SoundBase blockNetherrackPlace() {
        return get("block.netherrack.place");
    }

    @Override
    public @Nullable SoundBase blockNetherrackStep() {
        return get("block.netherrack.step");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockBanjo() {
        return get("block.note_block.banjo");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockBasedrum() {
        return get("block.note_block.basedrum");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockBass() {
        return get("block.note_block.bass");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockBell() {
        return get("block.note_block.bell");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockBit() {
        return get("block.note_block.bit");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockChime() {
        return get("block.note_block.chime");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockCowBell() {
        return get("block.note_block.cow_bell");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockDidgeridoo() {
        return get("block.note_block.didgeridoo");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockFlute() {
        return get("block.note_block.flute");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockGuitar() {
        return get("block.note_block.guitar");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockHarp() {
        return get("block.note_block.harp");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockHat() {
        return get("block.note_block.hat");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitateCreeper() {
        return get("block.note_block.imitate.creeper");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitateEnderDragon() {
        return get("block.note_block.imitate.ender_dragon");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitatePiglin() {
        return get("block.note_block.imitate.piglin");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitateSkeleton() {
        return get("block.note_block.imitate.skeleton");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitateWitherSkeleton() {
        return get("block.note_block.imitate.wither_skeleton");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockImitateZombie() {
        return get("block.note_block.imitate.zombie");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockIronXylophone() {
        return get("block.note_block.iron_xylophone");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockPling() {
        return get("block.note_block.pling");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockSnare() {
        return get("block.note_block.snare");
    }

    @Override
    public @Nullable SoundBase blockNoteBlockXylophone() {
        return get("block.note_block.xylophone");
    }

    @Override
    public @Nullable SoundBase blockNyliumBreak() {
        return get("block.nylium.break");
    }

    @Override
    public @Nullable SoundBase blockNyliumFall() {
        return get("block.nylium.fall");
    }

    @Override
    public @Nullable SoundBase blockNyliumHit() {
        return get("block.nylium.hit");
    }

    @Override
    public @Nullable SoundBase blockNyliumPlace() {
        return get("block.nylium.place");
    }

    @Override
    public @Nullable SoundBase blockNyliumStep() {
        return get("block.nylium.step");
    }

    @Override
    public @Nullable SoundBase blockPackedMudBreak() {
        return get("block.packed_mud.break");
    }

    @Override
    public @Nullable SoundBase blockPackedMudFall() {
        return get("block.packed_mud.fall");
    }

    @Override
    public @Nullable SoundBase blockPackedMudHit() {
        return get("block.packed_mud.hit");
    }

    @Override
    public @Nullable SoundBase blockPackedMudPlace() {
        return get("block.packed_mud.place");
    }

    @Override
    public @Nullable SoundBase blockPackedMudStep() {
        return get("block.packed_mud.step");
    }

    @Override
    public @Nullable SoundBase blockPinkPetalsBreak() {
        return get("block.pink_petals.break");
    }

    @Override
    public @Nullable SoundBase blockPinkPetalsFall() {
        return get("block.pink_petals.fall");
    }

    @Override
    public @Nullable SoundBase blockPinkPetalsHit() {
        return get("block.pink_petals.hit");
    }

    @Override
    public @Nullable SoundBase blockPinkPetalsPlace() {
        return get("block.pink_petals.place");
    }

    @Override
    public @Nullable SoundBase blockPinkPetalsStep() {
        return get("block.pink_petals.step");
    }

    @Override
    public @Nullable SoundBase blockPistonContract() {
        return get("block.piston.contract");
    }

    @Override
    public @Nullable SoundBase blockPistonExtend() {
        return get("block.piston.extend");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneBreak() {
        return get("block.pointed_dripstone.break");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneDripLava() {
        return get("block.pointed_dripstone.drip_lava");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneDripLavaIntoCauldron() {
        return get("block.pointed_dripstone.drip_lava_into_cauldron");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneDripWater() {
        return get("block.pointed_dripstone.drip_water");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneDripWaterIntoCauldron() {
        return get("block.pointed_dripstone.drip_water_into_cauldron");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneFall() {
        return get("block.pointed_dripstone.fall");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneHit() {
        return get("block.pointed_dripstone.hit");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneLand() {
        return get("block.pointed_dripstone.land");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstonePlace() {
        return get("block.pointed_dripstone.place");
    }

    @Override
    public @Nullable SoundBase blockPointedDripstoneStep() {
        return get("block.pointed_dripstone.step");
    }

    @Override
    public @Nullable SoundBase blockPolishedDeepslateBreak() {
        return get("block.polished_deepslate.break");
    }

    @Override
    public @Nullable SoundBase blockPolishedDeepslateFall() {
        return get("block.polished_deepslate.fall");
    }

    @Override
    public @Nullable SoundBase blockPolishedDeepslateHit() {
        return get("block.polished_deepslate.hit");
    }

    @Override
    public @Nullable SoundBase blockPolishedDeepslatePlace() {
        return get("block.polished_deepslate.place");
    }

    @Override
    public @Nullable SoundBase blockPolishedDeepslateStep() {
        return get("block.polished_deepslate.step");
    }

    @Override
    public @Nullable SoundBase blockPolishedTuffBreak() {
        return get("block.polished_tuff.break");
    }

    @Override
    public @Nullable SoundBase blockPolishedTuffFall() {
        return get("block.polished_tuff.fall");
    }

    @Override
    public @Nullable SoundBase blockPolishedTuffHit() {
        return get("block.polished_tuff.hit");
    }

    @Override
    public @Nullable SoundBase blockPolishedTuffPlace() {
        return get("block.polished_tuff.place");
    }

    @Override
    public @Nullable SoundBase blockPolishedTuffStep() {
        return get("block.polished_tuff.step");
    }

    @Override
    public @Nullable SoundBase blockPortalAmbient() {
        return get("block.portal.ambient");
    }

    @Override
    public @Nullable SoundBase blockPortalTravel() {
        return get("block.portal.travel");
    }

    @Override
    public @Nullable SoundBase blockPortalTrigger() {
        return get("block.portal.trigger");
    }

    @Override
    public @Nullable SoundBase blockPowderSnowBreak() {
        return get("block.powder_snow.break");
    }

    @Override
    public @Nullable SoundBase blockPowderSnowFall() {
        return get("block.powder_snow.fall");
    }

    @Override
    public @Nullable SoundBase blockPowderSnowHit() {
        return get("block.powder_snow.hit");
    }

    @Override
    public @Nullable SoundBase blockPowderSnowPlace() {
        return get("block.powder_snow.place");
    }

    @Override
    public @Nullable SoundBase blockPowderSnowStep() {
        return get("block.powder_snow.step");
    }

    @Override
    public @Nullable SoundBase blockPumpkinCarve() {
        return get("block.pumpkin.carve");
    }

    @Override
    public @Nullable SoundBase blockRedstoneTorchBurnout() {
        return get("block.redstone_torch.burnout");
    }

    @Override
    public @Nullable SoundBase blockRespawnAnchorAmbient() {
        return get("block.respawn_anchor.ambient");
    }

    @Override
    public @Nullable SoundBase blockRespawnAnchorCharge() {
        return get("block.respawn_anchor.charge");
    }

    @Override
    public @Nullable SoundBase blockRespawnAnchorDeplete() {
        return get("block.respawn_anchor.deplete");
    }

    @Override
    public @Nullable SoundBase blockRespawnAnchorSetSpawn() {
        return get("block.respawn_anchor.set_spawn");
    }

    @Override
    public @Nullable SoundBase blockRootedDirtBreak() {
        return get("block.rooted_dirt.break");
    }

    @Override
    public @Nullable SoundBase blockRootedDirtFall() {
        return get("block.rooted_dirt.fall");
    }

    @Override
    public @Nullable SoundBase blockRootedDirtHit() {
        return get("block.rooted_dirt.hit");
    }

    @Override
    public @Nullable SoundBase blockRootedDirtPlace() {
        return get("block.rooted_dirt.place");
    }

    @Override
    public @Nullable SoundBase blockRootedDirtStep() {
        return get("block.rooted_dirt.step");
    }

    @Override
    public @Nullable SoundBase blockRootsBreak() {
        return get("block.roots.break");
    }

    @Override
    public @Nullable SoundBase blockRootsFall() {
        return get("block.roots.fall");
    }

    @Override
    public @Nullable SoundBase blockRootsHit() {
        return get("block.roots.hit");
    }

    @Override
    public @Nullable SoundBase blockRootsPlace() {
        return get("block.roots.place");
    }

    @Override
    public @Nullable SoundBase blockRootsStep() {
        return get("block.roots.step");
    }

    @Override
    public @Nullable SoundBase blockSandBreak() {
        return get("block.sand.break");
    }

    @Override
    public @Nullable SoundBase blockSandFall() {
        return get("block.sand.fall");
    }

    @Override
    public @Nullable SoundBase blockSandHit() {
        return get("block.sand.hit");
    }

    @Override
    public @Nullable SoundBase blockSandPlace() {
        return get("block.sand.place");
    }

    @Override
    public @Nullable SoundBase blockSandStep() {
        return get("block.sand.step");
    }

    @Override
    public @Nullable SoundBase blockScaffoldingBreak() {
        return get("block.scaffolding.break");
    }

    @Override
    public @Nullable SoundBase blockScaffoldingFall() {
        return get("block.scaffolding.fall");
    }

    @Override
    public @Nullable SoundBase blockScaffoldingHit() {
        return get("block.scaffolding.hit");
    }

    @Override
    public @Nullable SoundBase blockScaffoldingPlace() {
        return get("block.scaffolding.place");
    }

    @Override
    public @Nullable SoundBase blockScaffoldingStep() {
        return get("block.scaffolding.step");
    }

    @Override
    public @Nullable SoundBase blockSculkBreak() {
        return get("block.sculk.break");
    }

    @Override
    public @Nullable SoundBase blockSculkCharge() {
        return get("block.sculk.charge");
    }

    @Override
    public @Nullable SoundBase blockSculkFall() {
        return get("block.sculk.fall");
    }

    @Override
    public @Nullable SoundBase blockSculkHit() {
        return get("block.sculk.hit");
    }

    @Override
    public @Nullable SoundBase blockSculkPlace() {
        return get("block.sculk.place");
    }

    @Override
    public @Nullable SoundBase blockSculkSpread() {
        return get("block.sculk.spread");
    }

    @Override
    public @Nullable SoundBase blockSculkStep() {
        return get("block.sculk.step");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystBloom() {
        return get("block.sculk_catalyst.bloom");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystBreak() {
        return get("block.sculk_catalyst.break");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystFall() {
        return get("block.sculk_catalyst.fall");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystHit() {
        return get("block.sculk_catalyst.hit");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystPlace() {
        return get("block.sculk_catalyst.place");
    }

    @Override
    public @Nullable SoundBase blockSculkCatalystStep() {
        return get("block.sculk_catalyst.step");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorBreak() {
        return get("block.sculk_sensor.break");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorClicking() {
        return get("block.sculk_sensor.clicking");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorClickingStop() {
        return get("block.sculk_sensor.clicking_stop");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorFall() {
        return get("block.sculk_sensor.fall");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorHit() {
        return get("block.sculk_sensor.hit");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorPlace() {
        return get("block.sculk_sensor.place");
    }

    @Override
    public @Nullable SoundBase blockSculkSensorStep() {
        return get("block.sculk_sensor.step");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerBreak() {
        return get("block.sculk_shrieker.break");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerFall() {
        return get("block.sculk_shrieker.fall");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerHit() {
        return get("block.sculk_shrieker.hit");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerPlace() {
        return get("block.sculk_shrieker.place");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerShriek() {
        return get("block.sculk_shrieker.shriek");
    }

    @Override
    public @Nullable SoundBase blockSculkShriekerStep() {
        return get("block.sculk_shrieker.step");
    }

    @Override
    public @Nullable SoundBase blockSculkVeinBreak() {
        return get("block.sculk_vein.break");
    }

    @Override
    public @Nullable SoundBase blockSculkVeinFall() {
        return get("block.sculk_vein.fall");
    }

    @Override
    public @Nullable SoundBase blockSculkVeinHit() {
        return get("block.sculk_vein.hit");
    }

    @Override
    public @Nullable SoundBase blockSculkVeinPlace() {
        return get("block.sculk_vein.place");
    }

    @Override
    public @Nullable SoundBase blockSculkVeinStep() {
        return get("block.sculk_vein.step");
    }

    @Override
    public @Nullable SoundBase blockShroomlightBreak() {
        return get("block.shroomlight.break");
    }

    @Override
    public @Nullable SoundBase blockShroomlightFall() {
        return get("block.shroomlight.fall");
    }

    @Override
    public @Nullable SoundBase blockShroomlightHit() {
        return get("block.shroomlight.hit");
    }

    @Override
    public @Nullable SoundBase blockShroomlightPlace() {
        return get("block.shroomlight.place");
    }

    @Override
    public @Nullable SoundBase blockShroomlightStep() {
        return get("block.shroomlight.step");
    }

    @Override
    public @Nullable SoundBase blockShulkerBoxClose() {
        return get("block.shulker_box.close");
    }

    @Override
    public @Nullable SoundBase blockShulkerBoxOpen() {
        return get("block.shulker_box.open");
    }

    @Override
    public @Nullable SoundBase blockSignWaxedInteractFail() {
        return get("block.sign.waxed_interact_fail");
    }

    @Override
    public @Nullable SoundBase blockSlimeBlockBreak() {
        return get("block.slime_block.break");
    }

    @Override
    public @Nullable SoundBase blockSlimeBlockFall() {
        return get("block.slime_block.fall");
    }

    @Override
    public @Nullable SoundBase blockSlimeBlockHit() {
        return get("block.slime_block.hit");
    }

    @Override
    public @Nullable SoundBase blockSlimeBlockPlace() {
        return get("block.slime_block.place");
    }

    @Override
    public @Nullable SoundBase blockSlimeBlockStep() {
        return get("block.slime_block.step");
    }

    @Override
    public @Nullable SoundBase blockSmallAmethystBudBreak() {
        return get("block.small_amethyst_bud.break");
    }

    @Override
    public @Nullable SoundBase blockSmallAmethystBudPlace() {
        return get("block.small_amethyst_bud.place");
    }

    @Override
    public @Nullable SoundBase blockSmallDripleafBreak() {
        return get("block.small_dripleaf.break");
    }

    @Override
    public @Nullable SoundBase blockSmallDripleafFall() {
        return get("block.small_dripleaf.fall");
    }

    @Override
    public @Nullable SoundBase blockSmallDripleafHit() {
        return get("block.small_dripleaf.hit");
    }

    @Override
    public @Nullable SoundBase blockSmallDripleafPlace() {
        return get("block.small_dripleaf.place");
    }

    @Override
    public @Nullable SoundBase blockSmallDripleafStep() {
        return get("block.small_dripleaf.step");
    }

    @Override
    public @Nullable SoundBase blockSmithingTableUse() {
        return get("block.smithing_table.use");
    }

    @Override
    public @Nullable SoundBase blockSmokerSmoke() {
        return get("block.smoker.smoke");
    }

    @Override
    public @Nullable SoundBase blockSnifferEggCrack() {
        return get("block.sniffer_egg.crack");
    }

    @Override
    public @Nullable SoundBase blockSnifferEggHatch() {
        return get("block.sniffer_egg.hatch");
    }

    @Override
    public @Nullable SoundBase blockSnifferEggPlop() {
        return get("block.sniffer_egg.plop");
    }

    @Override
    public @Nullable SoundBase blockSnowBreak() {
        return get("block.snow.break");
    }

    @Override
    public @Nullable SoundBase blockSnowFall() {
        return get("block.snow.fall");
    }

    @Override
    public @Nullable SoundBase blockSnowHit() {
        return get("block.snow.hit");
    }

    @Override
    public @Nullable SoundBase blockSnowPlace() {
        return get("block.snow.place");
    }

    @Override
    public @Nullable SoundBase blockSnowStep() {
        return get("block.snow.step");
    }

    @Override
    public @Nullable SoundBase blockSoulSandBreak() {
        return get("block.soul_sand.break");
    }

    @Override
    public @Nullable SoundBase blockSoulSandFall() {
        return get("block.soul_sand.fall");
    }

    @Override
    public @Nullable SoundBase blockSoulSandHit() {
        return get("block.soul_sand.hit");
    }

    @Override
    public @Nullable SoundBase blockSoulSandPlace() {
        return get("block.soul_sand.place");
    }

    @Override
    public @Nullable SoundBase blockSoulSandStep() {
        return get("block.soul_sand.step");
    }

    @Override
    public @Nullable SoundBase blockSoulSoilBreak() {
        return get("block.soul_soil.break");
    }

    @Override
    public @Nullable SoundBase blockSoulSoilFall() {
        return get("block.soul_soil.fall");
    }

    @Override
    public @Nullable SoundBase blockSoulSoilHit() {
        return get("block.soul_soil.hit");
    }

    @Override
    public @Nullable SoundBase blockSoulSoilPlace() {
        return get("block.soul_soil.place");
    }

    @Override
    public @Nullable SoundBase blockSoulSoilStep() {
        return get("block.soul_soil.step");
    }

    @Override
    public @Nullable SoundBase blockSpongeAbsorb() {
        return get("block.sponge.absorb");
    }

    @Override
    public @Nullable SoundBase blockSpongeBreak() {
        return get("block.sponge.break");
    }

    @Override
    public @Nullable SoundBase blockSpongeFall() {
        return get("block.sponge.fall");
    }

    @Override
    public @Nullable SoundBase blockSpongeHit() {
        return get("block.sponge.hit");
    }

    @Override
    public @Nullable SoundBase blockSpongePlace() {
        return get("block.sponge.place");
    }

    @Override
    public @Nullable SoundBase blockSpongeStep() {
        return get("block.sponge.step");
    }

    @Override
    public @Nullable SoundBase blockSporeBlossomBreak() {
        return get("block.spore_blossom.break");
    }

    @Override
    public @Nullable SoundBase blockSporeBlossomFall() {
        return get("block.spore_blossom.fall");
    }

    @Override
    public @Nullable SoundBase blockSporeBlossomHit() {
        return get("block.spore_blossom.hit");
    }

    @Override
    public @Nullable SoundBase blockSporeBlossomPlace() {
        return get("block.spore_blossom.place");
    }

    @Override
    public @Nullable SoundBase blockSporeBlossomStep() {
        return get("block.spore_blossom.step");
    }

    @Override
    public @Nullable SoundBase blockStemBreak() {
        return get("block.stem.break");
    }

    @Override
    public @Nullable SoundBase blockStemFall() {
        return get("block.stem.fall");
    }

    @Override
    public @Nullable SoundBase blockStemHit() {
        return get("block.stem.hit");
    }

    @Override
    public @Nullable SoundBase blockStemPlace() {
        return get("block.stem.place");
    }

    @Override
    public @Nullable SoundBase blockStemStep() {
        return get("block.stem.step");
    }

    @Override
    public @Nullable SoundBase blockStoneBreak() {
        return get("block.stone.break");
    }

    @Override
    public @Nullable SoundBase blockStoneFall() {
        return get("block.stone.fall");
    }

    @Override
    public @Nullable SoundBase blockStoneHit() {
        return get("block.stone.hit");
    }

    @Override
    public @Nullable SoundBase blockStonePlace() {
        return get("block.stone.place");
    }

    @Override
    public @Nullable SoundBase blockStoneStep() {
        return get("block.stone.step");
    }

    @Override
    public @Nullable SoundBase blockStoneButtonClickOff() {
        return get("block.stone_button.click_off");
    }

    @Override
    public @Nullable SoundBase blockStoneButtonClickOn() {
        return get("block.stone_button.click_on");
    }

    @Override
    public @Nullable SoundBase blockStonePressurePlateClickOff() {
        return get("block.stone_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockStonePressurePlateClickOn() {
        return get("block.stone_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousGravelBreak() {
        return get("block.suspicious_gravel.break");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousGravelFall() {
        return get("block.suspicious_gravel.fall");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousGravelHit() {
        return get("block.suspicious_gravel.hit");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousGravelPlace() {
        return get("block.suspicious_gravel.place");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousGravelStep() {
        return get("block.suspicious_gravel.step");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousSandBreak() {
        return get("block.suspicious_sand.break");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousSandFall() {
        return get("block.suspicious_sand.fall");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousSandHit() {
        return get("block.suspicious_sand.hit");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousSandPlace() {
        return get("block.suspicious_sand.place");
    }

    @Override
    public @Nullable SoundBase blockSuspiciousSandStep() {
        return get("block.suspicious_sand.step");
    }

    @Override
    public @Nullable SoundBase blockSweetBerryBushBreak() {
        return get("block.sweet_berry_bush.break");
    }

    @Override
    public @Nullable SoundBase blockSweetBerryBushPickBerries() {
        return get("block.sweet_berry_bush.pick_berries");
    }

    @Override
    public @Nullable SoundBase blockSweetBerryBushPlace() {
        return get("block.sweet_berry_bush.place");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerAboutToSpawnItem() {
        return get("block.trial_spawner.about_to_spawn_item");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerAmbient() {
        return get("block.trial_spawner.ambient");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerAmbientOminous() {
        return get("block.trial_spawner.ambient_ominous");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerBreak() {
        return get("block.trial_spawner.break");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerCloseShutter() {
        return get("block.trial_spawner.close_shutter");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerDetectPlayer() {
        return get("block.trial_spawner.detect_player");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerEjectItem() {
        return get("block.trial_spawner.eject_item");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerFall() {
        return get("block.trial_spawner.fall");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerHit() {
        return get("block.trial_spawner.hit");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerOminousActivate() {
        return get("block.trial_spawner.ominous_activate");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerOpenShutter() {
        return get("block.trial_spawner.open_shutter");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerPlace() {
        return get("block.trial_spawner.place");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerSpawnItem() {
        return get("block.trial_spawner.spawn_item");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerSpawnItemBegin() {
        return get("block.trial_spawner.spawn_item_begin");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerSpawnMob() {
        return get("block.trial_spawner.spawn_mob");
    }

    @Override
    public @Nullable SoundBase blockTrialSpawnerStep() {
        return get("block.trial_spawner.step");
    }

    @Override
    public @Nullable SoundBase blockTripwireAttach() {
        return get("block.tripwire.attach");
    }

    @Override
    public @Nullable SoundBase blockTripwireClickOff() {
        return get("block.tripwire.click_off");
    }

    @Override
    public @Nullable SoundBase blockTripwireClickOn() {
        return get("block.tripwire.click_on");
    }

    @Override
    public @Nullable SoundBase blockTripwireDetach() {
        return get("block.tripwire.detach");
    }

    @Override
    public @Nullable SoundBase blockTuffBreak() {
        return get("block.tuff.break");
    }

    @Override
    public @Nullable SoundBase blockTuffFall() {
        return get("block.tuff.fall");
    }

    @Override
    public @Nullable SoundBase blockTuffHit() {
        return get("block.tuff.hit");
    }

    @Override
    public @Nullable SoundBase blockTuffPlace() {
        return get("block.tuff.place");
    }

    @Override
    public @Nullable SoundBase blockTuffStep() {
        return get("block.tuff.step");
    }

    @Override
    public @Nullable SoundBase blockTuffBricksBreak() {
        return get("block.tuff_bricks.break");
    }

    @Override
    public @Nullable SoundBase blockTuffBricksFall() {
        return get("block.tuff_bricks.fall");
    }

    @Override
    public @Nullable SoundBase blockTuffBricksHit() {
        return get("block.tuff_bricks.hit");
    }

    @Override
    public @Nullable SoundBase blockTuffBricksPlace() {
        return get("block.tuff_bricks.place");
    }

    @Override
    public @Nullable SoundBase blockTuffBricksStep() {
        return get("block.tuff_bricks.step");
    }

    @Override
    public @Nullable SoundBase blockVaultActivate() {
        return get("block.vault.activate");
    }

    @Override
    public @Nullable SoundBase blockVaultAmbient() {
        return get("block.vault.ambient");
    }

    @Override
    public @Nullable SoundBase blockVaultBreak() {
        return get("block.vault.break");
    }

    @Override
    public @Nullable SoundBase blockVaultCloseShutter() {
        return get("block.vault.close_shutter");
    }

    @Override
    public @Nullable SoundBase blockVaultDeactivate() {
        return get("block.vault.deactivate");
    }

    @Override
    public @Nullable SoundBase blockVaultEjectItem() {
        return get("block.vault.eject_item");
    }

    @Override
    public @Nullable SoundBase blockVaultFall() {
        return get("block.vault.fall");
    }

    @Override
    public @Nullable SoundBase blockVaultHit() {
        return get("block.vault.hit");
    }

    @Override
    public @Nullable SoundBase blockVaultInsertItem() {
        return get("block.vault.insert_item");
    }

    @Override
    public @Nullable SoundBase blockVaultInsertItemFail() {
        return get("block.vault.insert_item_fail");
    }

    @Override
    public @Nullable SoundBase blockVaultOpenShutter() {
        return get("block.vault.open_shutter");
    }

    @Override
    public @Nullable SoundBase blockVaultPlace() {
        return get("block.vault.place");
    }

    @Override
    public @Nullable SoundBase blockVaultRejectRewardedPlayer() {
        return get("block.vault.reject_rewarded_player");
    }

    @Override
    public @Nullable SoundBase blockVaultStep() {
        return get("block.vault.step");
    }

    @Override
    public @Nullable SoundBase blockVineBreak() {
        return get("block.vine.break");
    }

    @Override
    public @Nullable SoundBase blockVineFall() {
        return get("block.vine.fall");
    }

    @Override
    public @Nullable SoundBase blockVineHit() {
        return get("block.vine.hit");
    }

    @Override
    public @Nullable SoundBase blockVinePlace() {
        return get("block.vine.place");
    }

    @Override
    public @Nullable SoundBase blockVineStep() {
        return get("block.vine.step");
    }

    @Override
    public @Nullable SoundBase blockWartBlockBreak() {
        return get("block.wart_block.break");
    }

    @Override
    public @Nullable SoundBase blockWartBlockFall() {
        return get("block.wart_block.fall");
    }

    @Override
    public @Nullable SoundBase blockWartBlockHit() {
        return get("block.wart_block.hit");
    }

    @Override
    public @Nullable SoundBase blockWartBlockPlace() {
        return get("block.wart_block.place");
    }

    @Override
    public @Nullable SoundBase blockWartBlockStep() {
        return get("block.wart_block.step");
    }

    @Override
    public @Nullable SoundBase blockWaterAmbient() {
        return get("block.water.ambient");
    }

    @Override
    public @Nullable SoundBase blockWeepingVinesBreak() {
        return get("block.weeping_vines.break");
    }

    @Override
    public @Nullable SoundBase blockWeepingVinesFall() {
        return get("block.weeping_vines.fall");
    }

    @Override
    public @Nullable SoundBase blockWeepingVinesHit() {
        return get("block.weeping_vines.hit");
    }

    @Override
    public @Nullable SoundBase blockWeepingVinesPlace() {
        return get("block.weeping_vines.place");
    }

    @Override
    public @Nullable SoundBase blockWeepingVinesStep() {
        return get("block.weeping_vines.step");
    }

    @Override
    public @Nullable SoundBase blockWetGrassBreak() {
        return get("block.wet_grass.break");
    }

    @Override
    public @Nullable SoundBase blockWetGrassFall() {
        return get("block.wet_grass.fall");
    }

    @Override
    public @Nullable SoundBase blockWetGrassHit() {
        return get("block.wet_grass.hit");
    }

    @Override
    public @Nullable SoundBase blockWetGrassPlace() {
        return get("block.wet_grass.place");
    }

    @Override
    public @Nullable SoundBase blockWetGrassStep() {
        return get("block.wet_grass.step");
    }

    @Override
    public @Nullable SoundBase blockWetSpongeBreak() {
        return get("block.wet_sponge.break");
    }

    @Override
    public @Nullable SoundBase blockWetSpongeDries() {
        return get("block.wet_sponge.dries");
    }

    @Override
    public @Nullable SoundBase blockWetSpongeFall() {
        return get("block.wet_sponge.fall");
    }

    @Override
    public @Nullable SoundBase blockWetSpongeHit() {
        return get("block.wet_sponge.hit");
    }

    @Override
    public @Nullable SoundBase blockWetSpongePlace() {
        return get("block.wet_sponge.place");
    }

    @Override
    public @Nullable SoundBase blockWetSpongeStep() {
        return get("block.wet_sponge.step");
    }

    @Override
    public @Nullable SoundBase blockWoodBreak() {
        return get("block.wood.break");
    }

    @Override
    public @Nullable SoundBase blockWoodFall() {
        return get("block.wood.fall");
    }

    @Override
    public @Nullable SoundBase blockWoodHit() {
        return get("block.wood.hit");
    }

    @Override
    public @Nullable SoundBase blockWoodPlace() {
        return get("block.wood.place");
    }

    @Override
    public @Nullable SoundBase blockWoodStep() {
        return get("block.wood.step");
    }

    @Override
    public @Nullable SoundBase blockWoodenButtonClickOff() {
        return get("block.wooden_button.click_off");
    }

    @Override
    public @Nullable SoundBase blockWoodenButtonClickOn() {
        return get("block.wooden_button.click_on");
    }

    @Override
    public @Nullable SoundBase blockWoodenDoorClose() {
        return get("block.wooden_door.close");
    }

    @Override
    public @Nullable SoundBase blockWoodenDoorOpen() {
        return get("block.wooden_door.open");
    }

    @Override
    public @Nullable SoundBase blockWoodenPressurePlateClickOff() {
        return get("block.wooden_pressure_plate.click_off");
    }

    @Override
    public @Nullable SoundBase blockWoodenPressurePlateClickOn() {
        return get("block.wooden_pressure_plate.click_on");
    }

    @Override
    public @Nullable SoundBase blockWoodenTrapdoorClose() {
        return get("block.wooden_trapdoor.close");
    }

    @Override
    public @Nullable SoundBase blockWoodenTrapdoorOpen() {
        return get("block.wooden_trapdoor.open");
    }

    @Override
    public @Nullable SoundBase blockWoolBreak() {
        return get("block.wool.break");
    }

    @Override
    public @Nullable SoundBase blockWoolFall() {
        return get("block.wool.fall");
    }

    @Override
    public @Nullable SoundBase blockWoolHit() {
        return get("block.wool.hit");
    }

    @Override
    public @Nullable SoundBase blockWoolPlace() {
        return get("block.wool.place");
    }

    @Override
    public @Nullable SoundBase blockWoolStep() {
        return get("block.wool.step");
    }

    @Override
    public @Nullable SoundBase enchantThornsHit() {
        return get("enchant.thorns.hit");
    }

    @Override
    public @Nullable SoundBase entityAllayAmbientWithItem() {
        return get("entity.allay.ambient_with_item");
    }

    @Override
    public @Nullable SoundBase entityAllayAmbientWithoutItem() {
        return get("entity.allay.ambient_without_item");
    }

    @Override
    public @Nullable SoundBase entityAllayDeath() {
        return get("entity.allay.death");
    }

    @Override
    public @Nullable SoundBase entityAllayHurt() {
        return get("entity.allay.hurt");
    }

    @Override
    public @Nullable SoundBase entityAllayItemGiven() {
        return get("entity.allay.item_given");
    }

    @Override
    public @Nullable SoundBase entityAllayItemTaken() {
        return get("entity.allay.item_taken");
    }

    @Override
    public @Nullable SoundBase entityAllayItemThrown() {
        return get("entity.allay.item_thrown");
    }

    @Override
    public @Nullable SoundBase entityArmadilloAmbient() {
        return get("entity.armadillo.ambient");
    }

    @Override
    public @Nullable SoundBase entityArmadilloBrush() {
        return get("entity.armadillo.brush");
    }

    @Override
    public @Nullable SoundBase entityArmadilloDeath() {
        return get("entity.armadillo.death");
    }

    @Override
    public @Nullable SoundBase entityArmadilloEat() {
        return get("entity.armadillo.eat");
    }

    @Override
    public @Nullable SoundBase entityArmadilloHurt() {
        return get("entity.armadillo.hurt");
    }

    @Override
    public @Nullable SoundBase entityArmadilloHurtReduced() {
        return get("entity.armadillo.hurt_reduced");
    }

    @Override
    public @Nullable SoundBase entityArmadilloLand() {
        return get("entity.armadillo.land");
    }

    @Override
    public @Nullable SoundBase entityArmadilloPeek() {
        return get("entity.armadillo.peek");
    }

    @Override
    public @Nullable SoundBase entityArmadilloRoll() {
        return get("entity.armadillo.roll");
    }

    @Override
    public @Nullable SoundBase entityArmadilloScuteDrop() {
        return get("entity.armadillo.scute_drop");
    }

    @Override
    public @Nullable SoundBase entityArmadilloStep() {
        return get("entity.armadillo.step");
    }

    @Override
    public @Nullable SoundBase entityArmadilloUnrollFinish() {
        return get("entity.armadillo.unroll_finish");
    }

    @Override
    public @Nullable SoundBase entityArmadilloUnrollStart() {
        return get("entity.armadillo.unroll_start");
    }

    @Override
    public @Nullable SoundBase entityArmorStandBreak() {
        return get("entity.armor_stand.break");
    }

    @Override
    public @Nullable SoundBase entityArmorStandFall() {
        return get("entity.armor_stand.fall");
    }

    @Override
    public @Nullable SoundBase entityArmorStandHit() {
        return get("entity.armor_stand.hit");
    }

    @Override
    public @Nullable SoundBase entityArmorStandPlace() {
        return get("entity.armor_stand.place");
    }

    @Override
    public @Nullable SoundBase entityArrowHit() {
        return get("entity.arrow.hit");
    }

    @Override
    public @Nullable SoundBase entityArrowHitPlayer() {
        return get("entity.arrow.hit_player");
    }

    @Override
    public @Nullable SoundBase entityArrowShoot() {
        return get("entity.arrow.shoot");
    }

    @Override
    public @Nullable SoundBase entityAxolotlAttack() {
        return get("entity.axolotl.attack");
    }

    @Override
    public @Nullable SoundBase entityAxolotlDeath() {
        return get("entity.axolotl.death");
    }

    @Override
    public @Nullable SoundBase entityAxolotlHurt() {
        return get("entity.axolotl.hurt");
    }

    @Override
    public @Nullable SoundBase entityAxolotlIdleAir() {
        return get("entity.axolotl.idle_air");
    }

    @Override
    public @Nullable SoundBase entityAxolotlIdleWater() {
        return get("entity.axolotl.idle_water");
    }

    @Override
    public @Nullable SoundBase entityAxolotlSplash() {
        return get("entity.axolotl.splash");
    }

    @Override
    public @Nullable SoundBase entityAxolotlSwim() {
        return get("entity.axolotl.swim");
    }

    @Override
    public @Nullable SoundBase entityBatAmbient() {
        return get("entity.bat.ambient");
    }

    @Override
    public @Nullable SoundBase entityBatDeath() {
        return get("entity.bat.death");
    }

    @Override
    public @Nullable SoundBase entityBatHurt() {
        return get("entity.bat.hurt");
    }

    @Override
    public @Nullable SoundBase entityBatLoop() {
        return get("entity.bat.loop");
    }

    @Override
    public @Nullable SoundBase entityBatTakeoff() {
        return get("entity.bat.takeoff");
    }

    @Override
    public @Nullable SoundBase entityBeeDeath() {
        return get("entity.bee.death");
    }

    @Override
    public @Nullable SoundBase entityBeeHurt() {
        return get("entity.bee.hurt");
    }

    @Override
    public @Nullable SoundBase entityBeeLoop() {
        return get("entity.bee.loop");
    }

    @Override
    public @Nullable SoundBase entityBeeLoopAggressive() {
        return get("entity.bee.loop_aggressive");
    }

    @Override
    public @Nullable SoundBase entityBeePollinate() {
        return get("entity.bee.pollinate");
    }

    @Override
    public @Nullable SoundBase entityBeeSting() {
        return get("entity.bee.sting");
    }

    @Override
    public @Nullable SoundBase entityBlazeAmbient() {
        return get("entity.blaze.ambient");
    }

    @Override
    public @Nullable SoundBase entityBlazeBurn() {
        return get("entity.blaze.burn");
    }

    @Override
    public @Nullable SoundBase entityBlazeDeath() {
        return get("entity.blaze.death");
    }

    @Override
    public @Nullable SoundBase entityBlazeHurt() {
        return get("entity.blaze.hurt");
    }

    @Override
    public @Nullable SoundBase entityBlazeShoot() {
        return get("entity.blaze.shoot");
    }

    @Override
    public @Nullable SoundBase entityBoatPaddleLand() {
        return get("entity.boat.paddle_land");
    }

    @Override
    public @Nullable SoundBase entityBoatPaddleWater() {
        return get("entity.boat.paddle_water");
    }

    @Override
    public @Nullable SoundBase entityBoggedAmbient() {
        return get("entity.bogged.ambient");
    }

    @Override
    public @Nullable SoundBase entityBoggedDeath() {
        return get("entity.bogged.death");
    }

    @Override
    public @Nullable SoundBase entityBoggedHurt() {
        return get("entity.bogged.hurt");
    }

    @Override
    public @Nullable SoundBase entityBoggedShear() {
        return get("entity.bogged.shear");
    }

    @Override
    public @Nullable SoundBase entityBoggedStep() {
        return get("entity.bogged.step");
    }

    @Override
    public @Nullable SoundBase entityBreezeCharge() {
        return get("entity.breeze.charge");
    }

    @Override
    public @Nullable SoundBase entityBreezeDeath() {
        return get("entity.breeze.death");
    }

    @Override
    public @Nullable SoundBase entityBreezeDeflect() {
        return get("entity.breeze.deflect");
    }

    @Override
    public @Nullable SoundBase entityBreezeHurt() {
        return get("entity.breeze.hurt");
    }

    @Override
    public @Nullable SoundBase entityBreezeIdleAir() {
        return get("entity.breeze.idle_air");
    }

    @Override
    public @Nullable SoundBase entityBreezeIdleGround() {
        return get("entity.breeze.idle_ground");
    }

    @Override
    public @Nullable SoundBase entityBreezeInhale() {
        return get("entity.breeze.inhale");
    }

    @Override
    public @Nullable SoundBase entityBreezeJump() {
        return get("entity.breeze.jump");
    }

    @Override
    public @Nullable SoundBase entityBreezeLand() {
        return get("entity.breeze.land");
    }

    @Override
    public @Nullable SoundBase entityBreezeShoot() {
        return get("entity.breeze.shoot");
    }

    @Override
    public @Nullable SoundBase entityBreezeSlide() {
        return get("entity.breeze.slide");
    }

    @Override
    public @Nullable SoundBase entityBreezeWhirl() {
        return get("entity.breeze.whirl");
    }

    @Override
    public @Nullable SoundBase entityBreezeWindBurst() {
        return get("entity.breeze.wind_burst");
    }

    @Override
    public @Nullable SoundBase entityCamelAmbient() {
        return get("entity.camel.ambient");
    }

    @Override
    public @Nullable SoundBase entityCamelDash() {
        return get("entity.camel.dash");
    }

    @Override
    public @Nullable SoundBase entityCamelDashReady() {
        return get("entity.camel.dash_ready");
    }

    @Override
    public @Nullable SoundBase entityCamelDeath() {
        return get("entity.camel.death");
    }

    @Override
    public @Nullable SoundBase entityCamelEat() {
        return get("entity.camel.eat");
    }

    @Override
    public @Nullable SoundBase entityCamelHurt() {
        return get("entity.camel.hurt");
    }

    @Override
    public @Nullable SoundBase entityCamelSaddle() {
        return get("entity.camel.saddle");
    }

    @Override
    public @Nullable SoundBase entityCamelSit() {
        return get("entity.camel.sit");
    }

    @Override
    public @Nullable SoundBase entityCamelStand() {
        return get("entity.camel.stand");
    }

    @Override
    public @Nullable SoundBase entityCamelStep() {
        return get("entity.camel.step");
    }

    @Override
    public @Nullable SoundBase entityCamelStepSand() {
        return get("entity.camel.step_sand");
    }

    @Override
    public @Nullable SoundBase entityCatAmbient() {
        return get("entity.cat.ambient");
    }

    @Override
    public @Nullable SoundBase entityCatBegForFood() {
        return get("entity.cat.beg_for_food");
    }

    @Override
    public @Nullable SoundBase entityCatDeath() {
        return get("entity.cat.death");
    }

    @Override
    public @Nullable SoundBase entityCatEat() {
        return get("entity.cat.eat");
    }

    @Override
    public @Nullable SoundBase entityCatHiss() {
        return get("entity.cat.hiss");
    }

    @Override
    public @Nullable SoundBase entityCatHurt() {
        return get("entity.cat.hurt");
    }

    @Override
    public @Nullable SoundBase entityCatPurr() {
        return get("entity.cat.purr");
    }

    @Override
    public @Nullable SoundBase entityCatPurreow() {
        return get("entity.cat.purreow");
    }

    @Override
    public @Nullable SoundBase entityCatStrayAmbient() {
        return get("entity.cat.stray_ambient");
    }

    @Override
    public @Nullable SoundBase entityChickenAmbient() {
        return get("entity.chicken.ambient");
    }

    @Override
    public @Nullable SoundBase entityChickenDeath() {
        return get("entity.chicken.death");
    }

    @Override
    public @Nullable SoundBase entityChickenEgg() {
        return get("entity.chicken.egg");
    }

    @Override
    public @Nullable SoundBase entityChickenHurt() {
        return get("entity.chicken.hurt");
    }

    @Override
    public @Nullable SoundBase entityChickenStep() {
        return get("entity.chicken.step");
    }

    @Override
    public @Nullable SoundBase entityCodAmbient() {
        return get("entity.cod.ambient");
    }

    @Override
    public @Nullable SoundBase entityCodDeath() {
        return get("entity.cod.death");
    }

    @Override
    public @Nullable SoundBase entityCodFlop() {
        return get("entity.cod.flop");
    }

    @Override
    public @Nullable SoundBase entityCodHurt() {
        return get("entity.cod.hurt");
    }

    @Override
    public @Nullable SoundBase entityCowAmbient() {
        return get("entity.cow.ambient");
    }

    @Override
    public @Nullable SoundBase entityCowDeath() {
        return get("entity.cow.death");
    }

    @Override
    public @Nullable SoundBase entityCowHurt() {
        return get("entity.cow.hurt");
    }

    @Override
    public @Nullable SoundBase entityCowMilk() {
        return get("entity.cow.milk");
    }

    @Override
    public @Nullable SoundBase entityCowStep() {
        return get("entity.cow.step");
    }

    @Override
    public @Nullable SoundBase entityCreeperDeath() {
        return get("entity.creeper.death");
    }

    @Override
    public @Nullable SoundBase entityCreeperHurt() {
        return get("entity.creeper.hurt");
    }

    @Override
    public @Nullable SoundBase entityCreeperPrimed() {
        return get("entity.creeper.primed");
    }

    @Override
    public @Nullable SoundBase entityDolphinAmbient() {
        return get("entity.dolphin.ambient");
    }

    @Override
    public @Nullable SoundBase entityDolphinAmbientWater() {
        return get("entity.dolphin.ambient_water");
    }

    @Override
    public @Nullable SoundBase entityDolphinAttack() {
        return get("entity.dolphin.attack");
    }

    @Override
    public @Nullable SoundBase entityDolphinDeath() {
        return get("entity.dolphin.death");
    }

    @Override
    public @Nullable SoundBase entityDolphinEat() {
        return get("entity.dolphin.eat");
    }

    @Override
    public @Nullable SoundBase entityDolphinHurt() {
        return get("entity.dolphin.hurt");
    }

    @Override
    public @Nullable SoundBase entityDolphinJump() {
        return get("entity.dolphin.jump");
    }

    @Override
    public @Nullable SoundBase entityDolphinPlay() {
        return get("entity.dolphin.play");
    }

    @Override
    public @Nullable SoundBase entityDolphinSplash() {
        return get("entity.dolphin.splash");
    }

    @Override
    public @Nullable SoundBase entityDolphinSwim() {
        return get("entity.dolphin.swim");
    }

    @Override
    public @Nullable SoundBase entityDonkeyAmbient() {
        return get("entity.donkey.ambient");
    }

    @Override
    public @Nullable SoundBase entityDonkeyAngry() {
        return get("entity.donkey.angry");
    }

    @Override
    public @Nullable SoundBase entityDonkeyChest() {
        return get("entity.donkey.chest");
    }

    @Override
    public @Nullable SoundBase entityDonkeyDeath() {
        return get("entity.donkey.death");
    }

    @Override
    public @Nullable SoundBase entityDonkeyEat() {
        return get("entity.donkey.eat");
    }

    @Override
    public @Nullable SoundBase entityDonkeyHurt() {
        return get("entity.donkey.hurt");
    }

    @Override
    public @Nullable SoundBase entityDonkeyJump() {
        return get("entity.donkey.jump");
    }

    @Override
    public @Nullable SoundBase entityDragonFireballExplode() {
        return get("entity.dragon_fireball.explode");
    }

    @Override
    public @Nullable SoundBase entityDrownedAmbient() {
        return get("entity.drowned.ambient");
    }

    @Override
    public @Nullable SoundBase entityDrownedAmbientWater() {
        return get("entity.drowned.ambient_water");
    }

    @Override
    public @Nullable SoundBase entityDrownedDeath() {
        return get("entity.drowned.death");
    }

    @Override
    public @Nullable SoundBase entityDrownedDeathWater() {
        return get("entity.drowned.death_water");
    }

    @Override
    public @Nullable SoundBase entityDrownedHurt() {
        return get("entity.drowned.hurt");
    }

    @Override
    public @Nullable SoundBase entityDrownedHurtWater() {
        return get("entity.drowned.hurt_water");
    }

    @Override
    public @Nullable SoundBase entityDrownedShoot() {
        return get("entity.drowned.shoot");
    }

    @Override
    public @Nullable SoundBase entityDrownedStep() {
        return get("entity.drowned.step");
    }

    @Override
    public @Nullable SoundBase entityDrownedSwim() {
        return get("entity.drowned.swim");
    }

    @Override
    public @Nullable SoundBase entityEggThrow() {
        return get("entity.egg.throw");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianAmbient() {
        return get("entity.elder_guardian.ambient");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianAmbientLand() {
        return get("entity.elder_guardian.ambient_land");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianCurse() {
        return get("entity.elder_guardian.curse");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianDeath() {
        return get("entity.elder_guardian.death");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianDeathLand() {
        return get("entity.elder_guardian.death_land");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianFlop() {
        return get("entity.elder_guardian.flop");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianHurt() {
        return get("entity.elder_guardian.hurt");
    }

    @Override
    public @Nullable SoundBase entityElderGuardianHurtLand() {
        return get("entity.elder_guardian.hurt_land");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonAmbient() {
        return get("entity.ender_dragon.ambient");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonDeath() {
        return get("entity.ender_dragon.death");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonFlap() {
        return get("entity.ender_dragon.flap");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonGrowl() {
        return get("entity.ender_dragon.growl");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonHurt() {
        return get("entity.ender_dragon.hurt");
    }

    @Override
    public @Nullable SoundBase entityEnderDragonShoot() {
        return get("entity.ender_dragon.shoot");
    }

    @Override
    public @Nullable SoundBase entityEnderEyeDeath() {
        return get("entity.ender_eye.death");
    }

    @Override
    public @Nullable SoundBase entityEnderEyeLaunch() {
        return get("entity.ender_eye.launch");
    }

    @Override
    public @Nullable SoundBase entityEnderPearlThrow() {
        return get("entity.ender_pearl.throw");
    }

    @Override
    public @Nullable SoundBase entityEndermanAmbient() {
        return get("entity.enderman.ambient");
    }

    @Override
    public @Nullable SoundBase entityEndermanDeath() {
        return get("entity.enderman.death");
    }

    @Override
    public @Nullable SoundBase entityEndermanHurt() {
        return get("entity.enderman.hurt");
    }

    @Override
    public @Nullable SoundBase entityEndermanScream() {
        return get("entity.enderman.scream");
    }

    @Override
    public @Nullable SoundBase entityEndermanStare() {
        return get("entity.enderman.stare");
    }

    @Override
    public @Nullable SoundBase entityEndermanTeleport() {
        return get("entity.enderman.teleport");
    }

    @Override
    public @Nullable SoundBase entityEndermiteAmbient() {
        return get("entity.endermite.ambient");
    }

    @Override
    public @Nullable SoundBase entityEndermiteDeath() {
        return get("entity.endermite.death");
    }

    @Override
    public @Nullable SoundBase entityEndermiteHurt() {
        return get("entity.endermite.hurt");
    }

    @Override
    public @Nullable SoundBase entityEndermiteStep() {
        return get("entity.endermite.step");
    }

    @Override
    public @Nullable SoundBase entityEvokerAmbient() {
        return get("entity.evoker.ambient");
    }

    @Override
    public @Nullable SoundBase entityEvokerCastSpell() {
        return get("entity.evoker.cast_spell");
    }

    @Override
    public @Nullable SoundBase entityEvokerCelebrate() {
        return get("entity.evoker.celebrate");
    }

    @Override
    public @Nullable SoundBase entityEvokerDeath() {
        return get("entity.evoker.death");
    }

    @Override
    public @Nullable SoundBase entityEvokerHurt() {
        return get("entity.evoker.hurt");
    }

    @Override
    public @Nullable SoundBase entityEvokerPrepareAttack() {
        return get("entity.evoker.prepare_attack");
    }

    @Override
    public @Nullable SoundBase entityEvokerPrepareSummon() {
        return get("entity.evoker.prepare_summon");
    }

    @Override
    public @Nullable SoundBase entityEvokerPrepareWololo() {
        return get("entity.evoker.prepare_wololo");
    }

    @Override
    public @Nullable SoundBase entityEvokerFangsAttack() {
        return get("entity.evoker_fangs.attack");
    }

    @Override
    public @Nullable SoundBase entityExperienceBottleThrow() {
        return get("entity.experience_bottle.throw");
    }

    @Override
    public @Nullable SoundBase entityExperienceOrbPickup() {
        return get("entity.experience_orb.pickup");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketBlast() {
        return get("entity.firework_rocket.blast");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketBlastFar() {
        return get("entity.firework_rocket.blast_far");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketLargeBlast() {
        return get("entity.firework_rocket.large_blast");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketLargeBlastFar() {
        return get("entity.firework_rocket.large_blast_far");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketLaunch() {
        return get("entity.firework_rocket.launch");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketShoot() {
        return get("entity.firework_rocket.shoot");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketTwinkle() {
        return get("entity.firework_rocket.twinkle");
    }

    @Override
    public @Nullable SoundBase entityFireworkRocketTwinkleFar() {
        return get("entity.firework_rocket.twinkle_far");
    }

    @Override
    public @Nullable SoundBase entityFishSwim() {
        return get("entity.fish.swim");
    }

    @Override
    public @Nullable SoundBase entityFishingBobberRetrieve() {
        return get("entity.fishing_bobber.retrieve");
    }

    @Override
    public @Nullable SoundBase entityFishingBobberSplash() {
        return get("entity.fishing_bobber.splash");
    }

    @Override
    public @Nullable SoundBase entityFishingBobberThrow() {
        return get("entity.fishing_bobber.throw");
    }

    @Override
    public @Nullable SoundBase entityFoxAggro() {
        return get("entity.fox.aggro");
    }

    @Override
    public @Nullable SoundBase entityFoxAmbient() {
        return get("entity.fox.ambient");
    }

    @Override
    public @Nullable SoundBase entityFoxBite() {
        return get("entity.fox.bite");
    }

    @Override
    public @Nullable SoundBase entityFoxDeath() {
        return get("entity.fox.death");
    }

    @Override
    public @Nullable SoundBase entityFoxEat() {
        return get("entity.fox.eat");
    }

    @Override
    public @Nullable SoundBase entityFoxHurt() {
        return get("entity.fox.hurt");
    }

    @Override
    public @Nullable SoundBase entityFoxScreech() {
        return get("entity.fox.screech");
    }

    @Override
    public @Nullable SoundBase entityFoxSleep() {
        return get("entity.fox.sleep");
    }

    @Override
    public @Nullable SoundBase entityFoxSniff() {
        return get("entity.fox.sniff");
    }

    @Override
    public @Nullable SoundBase entityFoxSpit() {
        return get("entity.fox.spit");
    }

    @Override
    public @Nullable SoundBase entityFoxTeleport() {
        return get("entity.fox.teleport");
    }

    @Override
    public @Nullable SoundBase entityFrogAmbient() {
        return get("entity.frog.ambient");
    }

    @Override
    public @Nullable SoundBase entityFrogDeath() {
        return get("entity.frog.death");
    }

    @Override
    public @Nullable SoundBase entityFrogEat() {
        return get("entity.frog.eat");
    }

    @Override
    public @Nullable SoundBase entityFrogHurt() {
        return get("entity.frog.hurt");
    }

    @Override
    public @Nullable SoundBase entityFrogLaySpawn() {
        return get("entity.frog.lay_spawn");
    }

    @Override
    public @Nullable SoundBase entityFrogLongJump() {
        return get("entity.frog.long_jump");
    }

    @Override
    public @Nullable SoundBase entityFrogStep() {
        return get("entity.frog.step");
    }

    @Override
    public @Nullable SoundBase entityFrogTongue() {
        return get("entity.frog.tongue");
    }

    @Override
    public @Nullable SoundBase entityGenericBigFall() {
        return get("entity.generic.big_fall");
    }

    @Override
    public @Nullable SoundBase entityGenericBurn() {
        return get("entity.generic.burn");
    }

    @Override
    public @Nullable SoundBase entityGenericDeath() {
        return get("entity.generic.death");
    }

    @Override
    public @Nullable SoundBase entityGenericDrink() {
        return get("entity.generic.drink");
    }

    @Override
    public @Nullable SoundBase entityGenericEat() {
        return get("entity.generic.eat");
    }

    @Override
    public @Nullable SoundBase entityGenericExplode() {
        return get("entity.generic.explode");
    }

    @Override
    public @Nullable SoundBase entityGenericExtinguishFire() {
        return get("entity.generic.extinguish_fire");
    }

    @Override
    public @Nullable SoundBase entityGenericHurt() {
        return get("entity.generic.hurt");
    }

    @Override
    public @Nullable SoundBase entityGenericSmallFall() {
        return get("entity.generic.small_fall");
    }

    @Override
    public @Nullable SoundBase entityGenericSplash() {
        return get("entity.generic.splash");
    }

    @Override
    public @Nullable SoundBase entityGenericSwim() {
        return get("entity.generic.swim");
    }

    @Override
    public @Nullable SoundBase entityGhastAmbient() {
        return get("entity.ghast.ambient");
    }

    @Override
    public @Nullable SoundBase entityGhastDeath() {
        return get("entity.ghast.death");
    }

    @Override
    public @Nullable SoundBase entityGhastHurt() {
        return get("entity.ghast.hurt");
    }

    @Override
    public @Nullable SoundBase entityGhastScream() {
        return get("entity.ghast.scream");
    }

    @Override
    public @Nullable SoundBase entityGhastShoot() {
        return get("entity.ghast.shoot");
    }

    @Override
    public @Nullable SoundBase entityGhastWarn() {
        return get("entity.ghast.warn");
    }

    @Override
    public @Nullable SoundBase entityGlowItemFrameAddItem() {
        return get("entity.glow_item_frame.add_item");
    }

    @Override
    public @Nullable SoundBase entityGlowItemFrameBreak() {
        return get("entity.glow_item_frame.break");
    }

    @Override
    public @Nullable SoundBase entityGlowItemFramePlace() {
        return get("entity.glow_item_frame.place");
    }

    @Override
    public @Nullable SoundBase entityGlowItemFrameRemoveItem() {
        return get("entity.glow_item_frame.remove_item");
    }

    @Override
    public @Nullable SoundBase entityGlowItemFrameRotateItem() {
        return get("entity.glow_item_frame.rotate_item");
    }

    @Override
    public @Nullable SoundBase entityGlowSquidAmbient() {
        return get("entity.glow_squid.ambient");
    }

    @Override
    public @Nullable SoundBase entityGlowSquidDeath() {
        return get("entity.glow_squid.death");
    }

    @Override
    public @Nullable SoundBase entityGlowSquidHurt() {
        return get("entity.glow_squid.hurt");
    }

    @Override
    public @Nullable SoundBase entityGlowSquidSquirt() {
        return get("entity.glow_squid.squirt");
    }

    @Override
    public @Nullable SoundBase entityGoatAmbient() {
        return get("entity.goat.ambient");
    }

    @Override
    public @Nullable SoundBase entityGoatDeath() {
        return get("entity.goat.death");
    }

    @Override
    public @Nullable SoundBase entityGoatEat() {
        return get("entity.goat.eat");
    }

    @Override
    public @Nullable SoundBase entityGoatHornBreak() {
        return get("entity.goat.horn_break");
    }

    @Override
    public @Nullable SoundBase entityGoatHurt() {
        return get("entity.goat.hurt");
    }

    @Override
    public @Nullable SoundBase entityGoatLongJump() {
        return get("entity.goat.long_jump");
    }

    @Override
    public @Nullable SoundBase entityGoatMilk() {
        return get("entity.goat.milk");
    }

    @Override
    public @Nullable SoundBase entityGoatPrepareRam() {
        return get("entity.goat.prepare_ram");
    }

    @Override
    public @Nullable SoundBase entityGoatRamImpact() {
        return get("entity.goat.ram_impact");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingAmbient() {
        return get("entity.goat.screaming.ambient");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingDeath() {
        return get("entity.goat.screaming.death");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingEat() {
        return get("entity.goat.screaming.eat");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingHornBreak() {
        return get("entity.goat.screaming.horn_break");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingHurt() {
        return get("entity.goat.screaming.hurt");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingLongJump() {
        return get("entity.goat.screaming.long_jump");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingMilk() {
        return get("entity.goat.screaming.milk");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingPrepareRam() {
        return get("entity.goat.screaming.prepare_ram");
    }

    @Override
    public @Nullable SoundBase entityGoatScreamingRamImpact() {
        return get("entity.goat.screaming.ram_impact");
    }

    @Override
    public @Nullable SoundBase entityGoatStep() {
        return get("entity.goat.step");
    }

    @Override
    public @Nullable SoundBase entityGuardianAmbient() {
        return get("entity.guardian.ambient");
    }

    @Override
    public @Nullable SoundBase entityGuardianAmbientLand() {
        return get("entity.guardian.ambient_land");
    }

    @Override
    public @Nullable SoundBase entityGuardianAttack() {
        return get("entity.guardian.attack");
    }

    @Override
    public @Nullable SoundBase entityGuardianDeath() {
        return get("entity.guardian.death");
    }

    @Override
    public @Nullable SoundBase entityGuardianDeathLand() {
        return get("entity.guardian.death_land");
    }

    @Override
    public @Nullable SoundBase entityGuardianFlop() {
        return get("entity.guardian.flop");
    }

    @Override
    public @Nullable SoundBase entityGuardianHurt() {
        return get("entity.guardian.hurt");
    }

    @Override
    public @Nullable SoundBase entityGuardianHurtLand() {
        return get("entity.guardian.hurt_land");
    }

    @Override
    public @Nullable SoundBase entityHoglinAmbient() {
        return get("entity.hoglin.ambient");
    }

    @Override
    public @Nullable SoundBase entityHoglinAngry() {
        return get("entity.hoglin.angry");
    }

    @Override
    public @Nullable SoundBase entityHoglinAttack() {
        return get("entity.hoglin.attack");
    }

    @Override
    public @Nullable SoundBase entityHoglinConvertedToZombified() {
        return get("entity.hoglin.converted_to_zombified");
    }

    @Override
    public @Nullable SoundBase entityHoglinDeath() {
        return get("entity.hoglin.death");
    }

    @Override
    public @Nullable SoundBase entityHoglinHurt() {
        return get("entity.hoglin.hurt");
    }

    @Override
    public @Nullable SoundBase entityHoglinRetreat() {
        return get("entity.hoglin.retreat");
    }

    @Override
    public @Nullable SoundBase entityHoglinStep() {
        return get("entity.hoglin.step");
    }

    @Override
    public @Nullable SoundBase entityHorseAmbient() {
        return get("entity.horse.ambient");
    }

    @Override
    public @Nullable SoundBase entityHorseAngry() {
        return get("entity.horse.angry");
    }

    @Override
    public @Nullable SoundBase entityHorseArmor() {
        return get("entity.horse.armor");
    }

    @Override
    public @Nullable SoundBase entityHorseBreathe() {
        return get("entity.horse.breathe");
    }

    @Override
    public @Nullable SoundBase entityHorseDeath() {
        return get("entity.horse.death");
    }

    @Override
    public @Nullable SoundBase entityHorseEat() {
        return get("entity.horse.eat");
    }

    @Override
    public @Nullable SoundBase entityHorseGallop() {
        return get("entity.horse.gallop");
    }

    @Override
    public @Nullable SoundBase entityHorseHurt() {
        return get("entity.horse.hurt");
    }

    @Override
    public @Nullable SoundBase entityHorseJump() {
        return get("entity.horse.jump");
    }

    @Override
    public @Nullable SoundBase entityHorseLand() {
        return get("entity.horse.land");
    }

    @Override
    public @Nullable SoundBase entityHorseSaddle() {
        return get("entity.horse.saddle");
    }

    @Override
    public @Nullable SoundBase entityHorseStep() {
        return get("entity.horse.step");
    }

    @Override
    public @Nullable SoundBase entityHorseStepWood() {
        return get("entity.horse.step_wood");
    }

    @Override
    public @Nullable SoundBase entityHostileBigFall() {
        return get("entity.hostile.big_fall");
    }

    @Override
    public @Nullable SoundBase entityHostileDeath() {
        return get("entity.hostile.death");
    }

    @Override
    public @Nullable SoundBase entityHostileHurt() {
        return get("entity.hostile.hurt");
    }

    @Override
    public @Nullable SoundBase entityHostileSmallFall() {
        return get("entity.hostile.small_fall");
    }

    @Override
    public @Nullable SoundBase entityHostileSplash() {
        return get("entity.hostile.splash");
    }

    @Override
    public @Nullable SoundBase entityHostileSwim() {
        return get("entity.hostile.swim");
    }

    @Override
    public @Nullable SoundBase entityHuskAmbient() {
        return get("entity.husk.ambient");
    }

    @Override
    public @Nullable SoundBase entityHuskConvertedToZombie() {
        return get("entity.husk.converted_to_zombie");
    }

    @Override
    public @Nullable SoundBase entityHuskDeath() {
        return get("entity.husk.death");
    }

    @Override
    public @Nullable SoundBase entityHuskHurt() {
        return get("entity.husk.hurt");
    }

    @Override
    public @Nullable SoundBase entityHuskStep() {
        return get("entity.husk.step");
    }

    @Override
    public @Nullable SoundBase entityIllusionerAmbient() {
        return get("entity.illusioner.ambient");
    }

    @Override
    public @Nullable SoundBase entityIllusionerCastSpell() {
        return get("entity.illusioner.cast_spell");
    }

    @Override
    public @Nullable SoundBase entityIllusionerDeath() {
        return get("entity.illusioner.death");
    }

    @Override
    public @Nullable SoundBase entityIllusionerHurt() {
        return get("entity.illusioner.hurt");
    }

    @Override
    public @Nullable SoundBase entityIllusionerMirrorMove() {
        return get("entity.illusioner.mirror_move");
    }

    @Override
    public @Nullable SoundBase entityIllusionerPrepareBlindness() {
        return get("entity.illusioner.prepare_blindness");
    }

    @Override
    public @Nullable SoundBase entityIllusionerPrepareMirror() {
        return get("entity.illusioner.prepare_mirror");
    }

    @Override
    public @Nullable SoundBase entityIronGolemAttack() {
        return get("entity.iron_golem.attack");
    }

    @Override
    public @Nullable SoundBase entityIronGolemDamage() {
        return get("entity.iron_golem.damage");
    }

    @Override
    public @Nullable SoundBase entityIronGolemDeath() {
        return get("entity.iron_golem.death");
    }

    @Override
    public @Nullable SoundBase entityIronGolemHurt() {
        return get("entity.iron_golem.hurt");
    }

    @Override
    public @Nullable SoundBase entityIronGolemRepair() {
        return get("entity.iron_golem.repair");
    }

    @Override
    public @Nullable SoundBase entityIronGolemStep() {
        return get("entity.iron_golem.step");
    }

    @Override
    public @Nullable SoundBase entityItemBreak() {
        return get("entity.item.break");
    }

    @Override
    public @Nullable SoundBase entityItemPickup() {
        return get("entity.item.pickup");
    }

    @Override
    public @Nullable SoundBase entityItemFrameAddItem() {
        return get("entity.item_frame.add_item");
    }

    @Override
    public @Nullable SoundBase entityItemFrameBreak() {
        return get("entity.item_frame.break");
    }

    @Override
    public @Nullable SoundBase entityItemFramePlace() {
        return get("entity.item_frame.place");
    }

    @Override
    public @Nullable SoundBase entityItemFrameRemoveItem() {
        return get("entity.item_frame.remove_item");
    }

    @Override
    public @Nullable SoundBase entityItemFrameRotateItem() {
        return get("entity.item_frame.rotate_item");
    }

    @Override
    public @Nullable SoundBase entityLeashKnotBreak() {
        return get("entity.leash_knot.break");
    }

    @Override
    public @Nullable SoundBase entityLeashKnotPlace() {
        return get("entity.leash_knot.place");
    }

    @Override
    public @Nullable SoundBase entityLightningBoltImpact() {
        return get("entity.lightning_bolt.impact");
    }

    @Override
    public @Nullable SoundBase entityLightningBoltThunder() {
        return get("entity.lightning_bolt.thunder");
    }

    @Override
    public @Nullable SoundBase entityLingeringPotionThrow() {
        return get("entity.lingering_potion.throw");
    }

    @Override
    public @Nullable SoundBase entityLlamaAmbient() {
        return get("entity.llama.ambient");
    }

    @Override
    public @Nullable SoundBase entityLlamaAngry() {
        return get("entity.llama.angry");
    }

    @Override
    public @Nullable SoundBase entityLlamaChest() {
        return get("entity.llama.chest");
    }

    @Override
    public @Nullable SoundBase entityLlamaDeath() {
        return get("entity.llama.death");
    }

    @Override
    public @Nullable SoundBase entityLlamaEat() {
        return get("entity.llama.eat");
    }

    @Override
    public @Nullable SoundBase entityLlamaHurt() {
        return get("entity.llama.hurt");
    }

    @Override
    public @Nullable SoundBase entityLlamaSpit() {
        return get("entity.llama.spit");
    }

    @Override
    public @Nullable SoundBase entityLlamaStep() {
        return get("entity.llama.step");
    }

    @Override
    public @Nullable SoundBase entityLlamaSwag() {
        return get("entity.llama.swag");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeDeath() {
        return get("entity.magma_cube.death");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeDeathSmall() {
        return get("entity.magma_cube.death_small");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeHurt() {
        return get("entity.magma_cube.hurt");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeHurtSmall() {
        return get("entity.magma_cube.hurt_small");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeJump() {
        return get("entity.magma_cube.jump");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeSquish() {
        return get("entity.magma_cube.squish");
    }

    @Override
    public @Nullable SoundBase entityMagmaCubeSquishSmall() {
        return get("entity.magma_cube.squish_small");
    }

    @Override
    public @Nullable SoundBase entityMinecartInside() {
        return get("entity.minecart.inside");
    }

    @Override
    public @Nullable SoundBase entityMinecartInsideUnderwater() {
        return get("entity.minecart.inside.underwater");
    }

    @Override
    public @Nullable SoundBase entityMinecartRiding() {
        return get("entity.minecart.riding");
    }

    @Override
    public @Nullable SoundBase entityMooshroomConvert() {
        return get("entity.mooshroom.convert");
    }

    @Override
    public @Nullable SoundBase entityMooshroomEat() {
        return get("entity.mooshroom.eat");
    }

    @Override
    public @Nullable SoundBase entityMooshroomMilk() {
        return get("entity.mooshroom.milk");
    }

    @Override
    public @Nullable SoundBase entityMooshroomShear() {
        return get("entity.mooshroom.shear");
    }

    @Override
    public @Nullable SoundBase entityMooshroomSuspiciousMilk() {
        return get("entity.mooshroom.suspicious_milk");
    }

    @Override
    public @Nullable SoundBase entityMuleAmbient() {
        return get("entity.mule.ambient");
    }

    @Override
    public @Nullable SoundBase entityMuleAngry() {
        return get("entity.mule.angry");
    }

    @Override
    public @Nullable SoundBase entityMuleChest() {
        return get("entity.mule.chest");
    }

    @Override
    public @Nullable SoundBase entityMuleDeath() {
        return get("entity.mule.death");
    }

    @Override
    public @Nullable SoundBase entityMuleEat() {
        return get("entity.mule.eat");
    }

    @Override
    public @Nullable SoundBase entityMuleHurt() {
        return get("entity.mule.hurt");
    }

    @Override
    public @Nullable SoundBase entityMuleJump() {
        return get("entity.mule.jump");
    }

    @Override
    public @Nullable SoundBase entityOcelotAmbient() {
        return get("entity.ocelot.ambient");
    }

    @Override
    public @Nullable SoundBase entityOcelotDeath() {
        return get("entity.ocelot.death");
    }

    @Override
    public @Nullable SoundBase entityOcelotHurt() {
        return get("entity.ocelot.hurt");
    }

    @Override
    public @Nullable SoundBase entityPaintingBreak() {
        return get("entity.painting.break");
    }

    @Override
    public @Nullable SoundBase entityPaintingPlace() {
        return get("entity.painting.place");
    }

    @Override
    public @Nullable SoundBase entityPandaAggressiveAmbient() {
        return get("entity.panda.aggressive_ambient");
    }

    @Override
    public @Nullable SoundBase entityPandaAmbient() {
        return get("entity.panda.ambient");
    }

    @Override
    public @Nullable SoundBase entityPandaBite() {
        return get("entity.panda.bite");
    }

    @Override
    public @Nullable SoundBase entityPandaCantBreed() {
        return get("entity.panda.cant_breed");
    }

    @Override
    public @Nullable SoundBase entityPandaDeath() {
        return get("entity.panda.death");
    }

    @Override
    public @Nullable SoundBase entityPandaEat() {
        return get("entity.panda.eat");
    }

    @Override
    public @Nullable SoundBase entityPandaHurt() {
        return get("entity.panda.hurt");
    }

    @Override
    public @Nullable SoundBase entityPandaPreSneeze() {
        return get("entity.panda.pre_sneeze");
    }

    @Override
    public @Nullable SoundBase entityPandaSneeze() {
        return get("entity.panda.sneeze");
    }

    @Override
    public @Nullable SoundBase entityPandaStep() {
        return get("entity.panda.step");
    }

    @Override
    public @Nullable SoundBase entityPandaWorriedAmbient() {
        return get("entity.panda.worried_ambient");
    }

    @Override
    public @Nullable SoundBase entityParrotAmbient() {
        return get("entity.parrot.ambient");
    }

    @Override
    public @Nullable SoundBase entityParrotDeath() {
        return get("entity.parrot.death");
    }

    @Override
    public @Nullable SoundBase entityParrotEat() {
        return get("entity.parrot.eat");
    }

    @Override
    public @Nullable SoundBase entityParrotFly() {
        return get("entity.parrot.fly");
    }

    @Override
    public @Nullable SoundBase entityParrotHurt() {
        return get("entity.parrot.hurt");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateBlaze() {
        return get("entity.parrot.imitate.blaze");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateBogged() {
        return get("entity.parrot.imitate.bogged");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateBreeze() {
        return get("entity.parrot.imitate.breeze");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateCreeper() {
        return get("entity.parrot.imitate.creeper");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateDrowned() {
        return get("entity.parrot.imitate.drowned");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateElderGuardian() {
        return get("entity.parrot.imitate.elder_guardian");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateEnderDragon() {
        return get("entity.parrot.imitate.ender_dragon");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateEndermite() {
        return get("entity.parrot.imitate.endermite");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateEvoker() {
        return get("entity.parrot.imitate.evoker");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateGhast() {
        return get("entity.parrot.imitate.ghast");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateGuardian() {
        return get("entity.parrot.imitate.guardian");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateHoglin() {
        return get("entity.parrot.imitate.hoglin");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateHusk() {
        return get("entity.parrot.imitate.husk");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateIllusioner() {
        return get("entity.parrot.imitate.illusioner");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateMagmaCube() {
        return get("entity.parrot.imitate.magma_cube");
    }

    @Override
    public @Nullable SoundBase entityParrotImitatePhantom() {
        return get("entity.parrot.imitate.phantom");
    }

    @Override
    public @Nullable SoundBase entityParrotImitatePiglin() {
        return get("entity.parrot.imitate.piglin");
    }

    @Override
    public @Nullable SoundBase entityParrotImitatePiglinBrute() {
        return get("entity.parrot.imitate.piglin_brute");
    }

    @Override
    public @Nullable SoundBase entityParrotImitatePillager() {
        return get("entity.parrot.imitate.pillager");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateRavager() {
        return get("entity.parrot.imitate.ravager");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateShulker() {
        return get("entity.parrot.imitate.shulker");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateSilverfish() {
        return get("entity.parrot.imitate.silverfish");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateSkeleton() {
        return get("entity.parrot.imitate.skeleton");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateSlime() {
        return get("entity.parrot.imitate.slime");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateSpider() {
        return get("entity.parrot.imitate.spider");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateStray() {
        return get("entity.parrot.imitate.stray");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateVex() {
        return get("entity.parrot.imitate.vex");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateVindicator() {
        return get("entity.parrot.imitate.vindicator");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateWarden() {
        return get("entity.parrot.imitate.warden");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateWitch() {
        return get("entity.parrot.imitate.witch");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateWither() {
        return get("entity.parrot.imitate.wither");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateWitherSkeleton() {
        return get("entity.parrot.imitate.wither_skeleton");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateZoglin() {
        return get("entity.parrot.imitate.zoglin");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateZombie() {
        return get("entity.parrot.imitate.zombie");
    }

    @Override
    public @Nullable SoundBase entityParrotImitateZombieVillager() {
        return get("entity.parrot.imitate.zombie_villager");
    }

    @Override
    public @Nullable SoundBase entityParrotStep() {
        return get("entity.parrot.step");
    }

    @Override
    public @Nullable SoundBase entityPhantomAmbient() {
        return get("entity.phantom.ambient");
    }

    @Override
    public @Nullable SoundBase entityPhantomBite() {
        return get("entity.phantom.bite");
    }

    @Override
    public @Nullable SoundBase entityPhantomDeath() {
        return get("entity.phantom.death");
    }

    @Override
    public @Nullable SoundBase entityPhantomFlap() {
        return get("entity.phantom.flap");
    }

    @Override
    public @Nullable SoundBase entityPhantomHurt() {
        return get("entity.phantom.hurt");
    }

    @Override
    public @Nullable SoundBase entityPhantomSwoop() {
        return get("entity.phantom.swoop");
    }

    @Override
    public @Nullable SoundBase entityPigAmbient() {
        return get("entity.pig.ambient");
    }

    @Override
    public @Nullable SoundBase entityPigDeath() {
        return get("entity.pig.death");
    }

    @Override
    public @Nullable SoundBase entityPigHurt() {
        return get("entity.pig.hurt");
    }

    @Override
    public @Nullable SoundBase entityPigSaddle() {
        return get("entity.pig.saddle");
    }

    @Override
    public @Nullable SoundBase entityPigStep() {
        return get("entity.pig.step");
    }

    @Override
    public @Nullable SoundBase entityPiglinAdmiringItem() {
        return get("entity.piglin.admiring_item");
    }

    @Override
    public @Nullable SoundBase entityPiglinAmbient() {
        return get("entity.piglin.ambient");
    }

    @Override
    public @Nullable SoundBase entityPiglinAngry() {
        return get("entity.piglin.angry");
    }

    @Override
    public @Nullable SoundBase entityPiglinCelebrate() {
        return get("entity.piglin.celebrate");
    }

    @Override
    public @Nullable SoundBase entityPiglinConvertedToZombified() {
        return get("entity.piglin.converted_to_zombified");
    }

    @Override
    public @Nullable SoundBase entityPiglinDeath() {
        return get("entity.piglin.death");
    }

    @Override
    public @Nullable SoundBase entityPiglinHurt() {
        return get("entity.piglin.hurt");
    }

    @Override
    public @Nullable SoundBase entityPiglinJealous() {
        return get("entity.piglin.jealous");
    }

    @Override
    public @Nullable SoundBase entityPiglinRetreat() {
        return get("entity.piglin.retreat");
    }

    @Override
    public @Nullable SoundBase entityPiglinStep() {
        return get("entity.piglin.step");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteAmbient() {
        return get("entity.piglin_brute.ambient");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteAngry() {
        return get("entity.piglin_brute.angry");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteConvertedToZombified() {
        return get("entity.piglin_brute.converted_to_zombified");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteDeath() {
        return get("entity.piglin_brute.death");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteHurt() {
        return get("entity.piglin_brute.hurt");
    }

    @Override
    public @Nullable SoundBase entityPiglinBruteStep() {
        return get("entity.piglin_brute.step");
    }

    @Override
    public @Nullable SoundBase entityPillagerAmbient() {
        return get("entity.pillager.ambient");
    }

    @Override
    public @Nullable SoundBase entityPillagerCelebrate() {
        return get("entity.pillager.celebrate");
    }

    @Override
    public @Nullable SoundBase entityPillagerDeath() {
        return get("entity.pillager.death");
    }

    @Override
    public @Nullable SoundBase entityPillagerHurt() {
        return get("entity.pillager.hurt");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackCrit() {
        return get("entity.player.attack.crit");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackKnockback() {
        return get("entity.player.attack.knockback");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackNodamage() {
        return get("entity.player.attack.nodamage");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackStrong() {
        return get("entity.player.attack.strong");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackSweep() {
        return get("entity.player.attack.sweep");
    }

    @Override
    public @Nullable SoundBase entityPlayerAttackWeak() {
        return get("entity.player.attack.weak");
    }

    @Override
    public @Nullable SoundBase entityPlayerBigFall() {
        return get("entity.player.big_fall");
    }

    @Override
    public @Nullable SoundBase entityPlayerBreath() {
        return get("entity.player.breath");
    }

    @Override
    public @Nullable SoundBase entityPlayerBurp() {
        return get("entity.player.burp");
    }

    @Override
    public @Nullable SoundBase entityPlayerDeath() {
        return get("entity.player.death");
    }

    @Override
    public @Nullable SoundBase entityPlayerHurt() {
        return get("entity.player.hurt");
    }

    @Override
    public @Nullable SoundBase entityPlayerHurtDrown() {
        return get("entity.player.hurt_drown");
    }

    @Override
    public @Nullable SoundBase entityPlayerHurtFreeze() {
        return get("entity.player.hurt_freeze");
    }

    @Override
    public @Nullable SoundBase entityPlayerHurtOnFire() {
        return get("entity.player.hurt_on_fire");
    }

    @Override
    public @Nullable SoundBase entityPlayerHurtSweetBerryBush() {
        return get("entity.player.hurt_sweet_berry_bush");
    }

    @Override
    public @Nullable SoundBase entityPlayerLevelup() {
        return get("entity.player.levelup");
    }

    @Override
    public @Nullable SoundBase entityPlayerSmallFall() {
        return get("entity.player.small_fall");
    }

    @Override
    public @Nullable SoundBase entityPlayerSplash() {
        return get("entity.player.splash");
    }

    @Override
    public @Nullable SoundBase entityPlayerSplashHighSpeed() {
        return get("entity.player.splash.high_speed");
    }

    @Override
    public @Nullable SoundBase entityPlayerSwim() {
        return get("entity.player.swim");
    }

    @Override
    public @Nullable SoundBase entityPlayerTeleport() {
        return get("entity.player.teleport");
    }

    @Override
    public @Nullable SoundBase entityPolarBearAmbient() {
        return get("entity.polar_bear.ambient");
    }

    @Override
    public @Nullable SoundBase entityPolarBearAmbientBaby() {
        return get("entity.polar_bear.ambient_baby");
    }

    @Override
    public @Nullable SoundBase entityPolarBearDeath() {
        return get("entity.polar_bear.death");
    }

    @Override
    public @Nullable SoundBase entityPolarBearHurt() {
        return get("entity.polar_bear.hurt");
    }

    @Override
    public @Nullable SoundBase entityPolarBearStep() {
        return get("entity.polar_bear.step");
    }

    @Override
    public @Nullable SoundBase entityPolarBearWarning() {
        return get("entity.polar_bear.warning");
    }

    @Override
    public @Nullable SoundBase entityPufferFishAmbient() {
        return get("entity.puffer_fish.ambient");
    }

    @Override
    public @Nullable SoundBase entityPufferFishBlowOut() {
        return get("entity.puffer_fish.blow_out");
    }

    @Override
    public @Nullable SoundBase entityPufferFishBlowUp() {
        return get("entity.puffer_fish.blow_up");
    }

    @Override
    public @Nullable SoundBase entityPufferFishDeath() {
        return get("entity.puffer_fish.death");
    }

    @Override
    public @Nullable SoundBase entityPufferFishFlop() {
        return get("entity.puffer_fish.flop");
    }

    @Override
    public @Nullable SoundBase entityPufferFishHurt() {
        return get("entity.puffer_fish.hurt");
    }

    @Override
    public @Nullable SoundBase entityPufferFishSting() {
        return get("entity.puffer_fish.sting");
    }

    @Override
    public @Nullable SoundBase entityRabbitAmbient() {
        return get("entity.rabbit.ambient");
    }

    @Override
    public @Nullable SoundBase entityRabbitAttack() {
        return get("entity.rabbit.attack");
    }

    @Override
    public @Nullable SoundBase entityRabbitDeath() {
        return get("entity.rabbit.death");
    }

    @Override
    public @Nullable SoundBase entityRabbitHurt() {
        return get("entity.rabbit.hurt");
    }

    @Override
    public @Nullable SoundBase entityRabbitJump() {
        return get("entity.rabbit.jump");
    }

    @Override
    public @Nullable SoundBase entityRavagerAmbient() {
        return get("entity.ravager.ambient");
    }

    @Override
    public @Nullable SoundBase entityRavagerAttack() {
        return get("entity.ravager.attack");
    }

    @Override
    public @Nullable SoundBase entityRavagerCelebrate() {
        return get("entity.ravager.celebrate");
    }

    @Override
    public @Nullable SoundBase entityRavagerDeath() {
        return get("entity.ravager.death");
    }

    @Override
    public @Nullable SoundBase entityRavagerHurt() {
        return get("entity.ravager.hurt");
    }

    @Override
    public @Nullable SoundBase entityRavagerRoar() {
        return get("entity.ravager.roar");
    }

    @Override
    public @Nullable SoundBase entityRavagerStep() {
        return get("entity.ravager.step");
    }

    @Override
    public @Nullable SoundBase entityRavagerStunned() {
        return get("entity.ravager.stunned");
    }

    @Override
    public @Nullable SoundBase entitySalmonAmbient() {
        return get("entity.salmon.ambient");
    }

    @Override
    public @Nullable SoundBase entitySalmonDeath() {
        return get("entity.salmon.death");
    }

    @Override
    public @Nullable SoundBase entitySalmonFlop() {
        return get("entity.salmon.flop");
    }

    @Override
    public @Nullable SoundBase entitySalmonHurt() {
        return get("entity.salmon.hurt");
    }

    @Override
    public @Nullable SoundBase entitySheepAmbient() {
        return get("entity.sheep.ambient");
    }

    @Override
    public @Nullable SoundBase entitySheepDeath() {
        return get("entity.sheep.death");
    }

    @Override
    public @Nullable SoundBase entitySheepHurt() {
        return get("entity.sheep.hurt");
    }

    @Override
    public @Nullable SoundBase entitySheepShear() {
        return get("entity.sheep.shear");
    }

    @Override
    public @Nullable SoundBase entitySheepStep() {
        return get("entity.sheep.step");
    }

    @Override
    public @Nullable SoundBase entityShulkerAmbient() {
        return get("entity.shulker.ambient");
    }

    @Override
    public @Nullable SoundBase entityShulkerClose() {
        return get("entity.shulker.close");
    }

    @Override
    public @Nullable SoundBase entityShulkerDeath() {
        return get("entity.shulker.death");
    }

    @Override
    public @Nullable SoundBase entityShulkerHurt() {
        return get("entity.shulker.hurt");
    }

    @Override
    public @Nullable SoundBase entityShulkerHurtClosed() {
        return get("entity.shulker.hurt_closed");
    }

    @Override
    public @Nullable SoundBase entityShulkerOpen() {
        return get("entity.shulker.open");
    }

    @Override
    public @Nullable SoundBase entityShulkerShoot() {
        return get("entity.shulker.shoot");
    }

    @Override
    public @Nullable SoundBase entityShulkerTeleport() {
        return get("entity.shulker.teleport");
    }

    @Override
    public @Nullable SoundBase entityShulkerBulletHit() {
        return get("entity.shulker_bullet.hit");
    }

    @Override
    public @Nullable SoundBase entityShulkerBulletHurt() {
        return get("entity.shulker_bullet.hurt");
    }

    @Override
    public @Nullable SoundBase entitySilverfishAmbient() {
        return get("entity.silverfish.ambient");
    }

    @Override
    public @Nullable SoundBase entitySilverfishDeath() {
        return get("entity.silverfish.death");
    }

    @Override
    public @Nullable SoundBase entitySilverfishHurt() {
        return get("entity.silverfish.hurt");
    }

    @Override
    public @Nullable SoundBase entitySilverfishStep() {
        return get("entity.silverfish.step");
    }

    @Override
    public @Nullable SoundBase entitySkeletonAmbient() {
        return get("entity.skeleton.ambient");
    }

    @Override
    public @Nullable SoundBase entitySkeletonConvertedToStray() {
        return get("entity.skeleton.converted_to_stray");
    }

    @Override
    public @Nullable SoundBase entitySkeletonDeath() {
        return get("entity.skeleton.death");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHurt() {
        return get("entity.skeleton.hurt");
    }

    @Override
    public @Nullable SoundBase entitySkeletonShoot() {
        return get("entity.skeleton.shoot");
    }

    @Override
    public @Nullable SoundBase entitySkeletonStep() {
        return get("entity.skeleton.step");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseAmbient() {
        return get("entity.skeleton_horse.ambient");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseAmbientWater() {
        return get("entity.skeleton_horse.ambient_water");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseDeath() {
        return get("entity.skeleton_horse.death");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseGallopWater() {
        return get("entity.skeleton_horse.gallop_water");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseHurt() {
        return get("entity.skeleton_horse.hurt");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseJumpWater() {
        return get("entity.skeleton_horse.jump_water");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseStepWater() {
        return get("entity.skeleton_horse.step_water");
    }

    @Override
    public @Nullable SoundBase entitySkeletonHorseSwim() {
        return get("entity.skeleton_horse.swim");
    }

    @Override
    public @Nullable SoundBase entitySlimeAttack() {
        return get("entity.slime.attack");
    }

    @Override
    public @Nullable SoundBase entitySlimeDeath() {
        return get("entity.slime.death");
    }

    @Override
    public @Nullable SoundBase entitySlimeDeathSmall() {
        return get("entity.slime.death_small");
    }

    @Override
    public @Nullable SoundBase entitySlimeHurt() {
        return get("entity.slime.hurt");
    }

    @Override
    public @Nullable SoundBase entitySlimeHurtSmall() {
        return get("entity.slime.hurt_small");
    }

    @Override
    public @Nullable SoundBase entitySlimeJump() {
        return get("entity.slime.jump");
    }

    @Override
    public @Nullable SoundBase entitySlimeJumpSmall() {
        return get("entity.slime.jump_small");
    }

    @Override
    public @Nullable SoundBase entitySlimeSquish() {
        return get("entity.slime.squish");
    }

    @Override
    public @Nullable SoundBase entitySlimeSquishSmall() {
        return get("entity.slime.squish_small");
    }

    @Override
    public @Nullable SoundBase entitySnifferDeath() {
        return get("entity.sniffer.death");
    }

    @Override
    public @Nullable SoundBase entitySnifferDigging() {
        return get("entity.sniffer.digging");
    }

    @Override
    public @Nullable SoundBase entitySnifferDiggingStop() {
        return get("entity.sniffer.digging_stop");
    }

    @Override
    public @Nullable SoundBase entitySnifferDropSeed() {
        return get("entity.sniffer.drop_seed");
    }

    @Override
    public @Nullable SoundBase entitySnifferEat() {
        return get("entity.sniffer.eat");
    }

    @Override
    public @Nullable SoundBase entitySnifferHappy() {
        return get("entity.sniffer.happy");
    }

    @Override
    public @Nullable SoundBase entitySnifferHurt() {
        return get("entity.sniffer.hurt");
    }

    @Override
    public @Nullable SoundBase entitySnifferIdle() {
        return get("entity.sniffer.idle");
    }

    @Override
    public @Nullable SoundBase entitySnifferScenting() {
        return get("entity.sniffer.scenting");
    }

    @Override
    public @Nullable SoundBase entitySnifferSearching() {
        return get("entity.sniffer.searching");
    }

    @Override
    public @Nullable SoundBase entitySnifferSniffing() {
        return get("entity.sniffer.sniffing");
    }

    @Override
    public @Nullable SoundBase entitySnifferStep() {
        return get("entity.sniffer.step");
    }

    @Override
    public @Nullable SoundBase entitySnowGolemAmbient() {
        return get("entity.snow_golem.ambient");
    }

    @Override
    public @Nullable SoundBase entitySnowGolemDeath() {
        return get("entity.snow_golem.death");
    }

    @Override
    public @Nullable SoundBase entitySnowGolemHurt() {
        return get("entity.snow_golem.hurt");
    }

    @Override
    public @Nullable SoundBase entitySnowGolemShear() {
        return get("entity.snow_golem.shear");
    }

    @Override
    public @Nullable SoundBase entitySnowGolemShoot() {
        return get("entity.snow_golem.shoot");
    }

    @Override
    public @Nullable SoundBase entitySnowballThrow() {
        return get("entity.snowball.throw");
    }

    @Override
    public @Nullable SoundBase entitySpiderAmbient() {
        return get("entity.spider.ambient");
    }

    @Override
    public @Nullable SoundBase entitySpiderDeath() {
        return get("entity.spider.death");
    }

    @Override
    public @Nullable SoundBase entitySpiderHurt() {
        return get("entity.spider.hurt");
    }

    @Override
    public @Nullable SoundBase entitySpiderStep() {
        return get("entity.spider.step");
    }

    @Override
    public @Nullable SoundBase entitySplashPotionBreak() {
        return get("entity.splash_potion.break");
    }

    @Override
    public @Nullable SoundBase entitySplashPotionThrow() {
        return get("entity.splash_potion.throw");
    }

    @Override
    public @Nullable SoundBase entitySquidAmbient() {
        return get("entity.squid.ambient");
    }

    @Override
    public @Nullable SoundBase entitySquidDeath() {
        return get("entity.squid.death");
    }

    @Override
    public @Nullable SoundBase entitySquidHurt() {
        return get("entity.squid.hurt");
    }

    @Override
    public @Nullable SoundBase entitySquidSquirt() {
        return get("entity.squid.squirt");
    }

    @Override
    public @Nullable SoundBase entityStrayAmbient() {
        return get("entity.stray.ambient");
    }

    @Override
    public @Nullable SoundBase entityStrayDeath() {
        return get("entity.stray.death");
    }

    @Override
    public @Nullable SoundBase entityStrayHurt() {
        return get("entity.stray.hurt");
    }

    @Override
    public @Nullable SoundBase entityStrayStep() {
        return get("entity.stray.step");
    }

    @Override
    public @Nullable SoundBase entityStriderAmbient() {
        return get("entity.strider.ambient");
    }

    @Override
    public @Nullable SoundBase entityStriderDeath() {
        return get("entity.strider.death");
    }

    @Override
    public @Nullable SoundBase entityStriderEat() {
        return get("entity.strider.eat");
    }

    @Override
    public @Nullable SoundBase entityStriderHappy() {
        return get("entity.strider.happy");
    }

    @Override
    public @Nullable SoundBase entityStriderHurt() {
        return get("entity.strider.hurt");
    }

    @Override
    public @Nullable SoundBase entityStriderRetreat() {
        return get("entity.strider.retreat");
    }

    @Override
    public @Nullable SoundBase entityStriderSaddle() {
        return get("entity.strider.saddle");
    }

    @Override
    public @Nullable SoundBase entityStriderStep() {
        return get("entity.strider.step");
    }

    @Override
    public @Nullable SoundBase entityStriderStepLava() {
        return get("entity.strider.step_lava");
    }

    @Override
    public @Nullable SoundBase entityTadpoleDeath() {
        return get("entity.tadpole.death");
    }

    @Override
    public @Nullable SoundBase entityTadpoleFlop() {
        return get("entity.tadpole.flop");
    }

    @Override
    public @Nullable SoundBase entityTadpoleGrowUp() {
        return get("entity.tadpole.grow_up");
    }

    @Override
    public @Nullable SoundBase entityTadpoleHurt() {
        return get("entity.tadpole.hurt");
    }

    @Override
    public @Nullable SoundBase entityTntPrimed() {
        return get("entity.tnt.primed");
    }

    @Override
    public @Nullable SoundBase entityTropicalFishAmbient() {
        return get("entity.tropical_fish.ambient");
    }

    @Override
    public @Nullable SoundBase entityTropicalFishDeath() {
        return get("entity.tropical_fish.death");
    }

    @Override
    public @Nullable SoundBase entityTropicalFishFlop() {
        return get("entity.tropical_fish.flop");
    }

    @Override
    public @Nullable SoundBase entityTropicalFishHurt() {
        return get("entity.tropical_fish.hurt");
    }

    @Override
    public @Nullable SoundBase entityTurtleAmbientLand() {
        return get("entity.turtle.ambient_land");
    }

    @Override
    public @Nullable SoundBase entityTurtleDeath() {
        return get("entity.turtle.death");
    }

    @Override
    public @Nullable SoundBase entityTurtleDeathBaby() {
        return get("entity.turtle.death_baby");
    }

    @Override
    public @Nullable SoundBase entityTurtleEggBreak() {
        return get("entity.turtle.egg_break");
    }

    @Override
    public @Nullable SoundBase entityTurtleEggCrack() {
        return get("entity.turtle.egg_crack");
    }

    @Override
    public @Nullable SoundBase entityTurtleEggHatch() {
        return get("entity.turtle.egg_hatch");
    }

    @Override
    public @Nullable SoundBase entityTurtleHurt() {
        return get("entity.turtle.hurt");
    }

    @Override
    public @Nullable SoundBase entityTurtleHurtBaby() {
        return get("entity.turtle.hurt_baby");
    }

    @Override
    public @Nullable SoundBase entityTurtleLayEgg() {
        return get("entity.turtle.lay_egg");
    }

    @Override
    public @Nullable SoundBase entityTurtleShamble() {
        return get("entity.turtle.shamble");
    }

    @Override
    public @Nullable SoundBase entityTurtleShambleBaby() {
        return get("entity.turtle.shamble_baby");
    }

    @Override
    public @Nullable SoundBase entityTurtleSwim() {
        return get("entity.turtle.swim");
    }

    @Override
    public @Nullable SoundBase entityVexAmbient() {
        return get("entity.vex.ambient");
    }

    @Override
    public @Nullable SoundBase entityVexCharge() {
        return get("entity.vex.charge");
    }

    @Override
    public @Nullable SoundBase entityVexDeath() {
        return get("entity.vex.death");
    }

    @Override
    public @Nullable SoundBase entityVexHurt() {
        return get("entity.vex.hurt");
    }

    @Override
    public @Nullable SoundBase entityVillagerAmbient() {
        return get("entity.villager.ambient");
    }

    @Override
    public @Nullable SoundBase entityVillagerCelebrate() {
        return get("entity.villager.celebrate");
    }

    @Override
    public @Nullable SoundBase entityVillagerDeath() {
        return get("entity.villager.death");
    }

    @Override
    public @Nullable SoundBase entityVillagerHurt() {
        return get("entity.villager.hurt");
    }

    @Override
    public @Nullable SoundBase entityVillagerNo() {
        return get("entity.villager.no");
    }

    @Override
    public @Nullable SoundBase entityVillagerTrade() {
        return get("entity.villager.trade");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkArmorer() {
        return get("entity.villager.work_armorer");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkButcher() {
        return get("entity.villager.work_butcher");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkCartographer() {
        return get("entity.villager.work_cartographer");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkCleric() {
        return get("entity.villager.work_cleric");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkFarmer() {
        return get("entity.villager.work_farmer");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkFisherman() {
        return get("entity.villager.work_fisherman");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkFletcher() {
        return get("entity.villager.work_fletcher");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkLeatherworker() {
        return get("entity.villager.work_leatherworker");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkLibrarian() {
        return get("entity.villager.work_librarian");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkMason() {
        return get("entity.villager.work_mason");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkShepherd() {
        return get("entity.villager.work_shepherd");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkToolsmith() {
        return get("entity.villager.work_toolsmith");
    }

    @Override
    public @Nullable SoundBase entityVillagerWorkWeaponsmith() {
        return get("entity.villager.work_weaponsmith");
    }

    @Override
    public @Nullable SoundBase entityVillagerYes() {
        return get("entity.villager.yes");
    }

    @Override
    public @Nullable SoundBase entityVindicatorAmbient() {
        return get("entity.vindicator.ambient");
    }

    @Override
    public @Nullable SoundBase entityVindicatorCelebrate() {
        return get("entity.vindicator.celebrate");
    }

    @Override
    public @Nullable SoundBase entityVindicatorDeath() {
        return get("entity.vindicator.death");
    }

    @Override
    public @Nullable SoundBase entityVindicatorHurt() {
        return get("entity.vindicator.hurt");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderAmbient() {
        return get("entity.wandering_trader.ambient");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderDeath() {
        return get("entity.wandering_trader.death");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderDisappeared() {
        return get("entity.wandering_trader.disappeared");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderDrinkMilk() {
        return get("entity.wandering_trader.drink_milk");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderDrinkPotion() {
        return get("entity.wandering_trader.drink_potion");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderHurt() {
        return get("entity.wandering_trader.hurt");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderNo() {
        return get("entity.wandering_trader.no");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderReappeared() {
        return get("entity.wandering_trader.reappeared");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderTrade() {
        return get("entity.wandering_trader.trade");
    }

    @Override
    public @Nullable SoundBase entityWanderingTraderYes() {
        return get("entity.wandering_trader.yes");
    }

    @Override
    public @Nullable SoundBase entityWardenAgitated() {
        return get("entity.warden.agitated");
    }

    @Override
    public @Nullable SoundBase entityWardenAmbient() {
        return get("entity.warden.ambient");
    }

    @Override
    public @Nullable SoundBase entityWardenAngry() {
        return get("entity.warden.angry");
    }

    @Override
    public @Nullable SoundBase entityWardenAttackImpact() {
        return get("entity.warden.attack_impact");
    }

    @Override
    public @Nullable SoundBase entityWardenDeath() {
        return get("entity.warden.death");
    }

    @Override
    public @Nullable SoundBase entityWardenDig() {
        return get("entity.warden.dig");
    }

    @Override
    public @Nullable SoundBase entityWardenEmerge() {
        return get("entity.warden.emerge");
    }

    @Override
    public @Nullable SoundBase entityWardenHeartbeat() {
        return get("entity.warden.heartbeat");
    }

    @Override
    public @Nullable SoundBase entityWardenHurt() {
        return get("entity.warden.hurt");
    }

    @Override
    public @Nullable SoundBase entityWardenListening() {
        return get("entity.warden.listening");
    }

    @Override
    public @Nullable SoundBase entityWardenListeningAngry() {
        return get("entity.warden.listening_angry");
    }

    @Override
    public @Nullable SoundBase entityWardenNearbyClose() {
        return get("entity.warden.nearby_close");
    }

    @Override
    public @Nullable SoundBase entityWardenNearbyCloser() {
        return get("entity.warden.nearby_closer");
    }

    @Override
    public @Nullable SoundBase entityWardenNearbyClosest() {
        return get("entity.warden.nearby_closest");
    }

    @Override
    public @Nullable SoundBase entityWardenRoar() {
        return get("entity.warden.roar");
    }

    @Override
    public @Nullable SoundBase entityWardenSniff() {
        return get("entity.warden.sniff");
    }

    @Override
    public @Nullable SoundBase entityWardenSonicBoom() {
        return get("entity.warden.sonic_boom");
    }

    @Override
    public @Nullable SoundBase entityWardenSonicCharge() {
        return get("entity.warden.sonic_charge");
    }

    @Override
    public @Nullable SoundBase entityWardenStep() {
        return get("entity.warden.step");
    }

    @Override
    public @Nullable SoundBase entityWardenTendrilClicks() {
        return get("entity.warden.tendril_clicks");
    }

    @Override
    public @Nullable SoundBase entityWindChargeThrow() {
        return get("entity.wind_charge.throw");
    }

    @Override
    public @Nullable SoundBase entityWindChargeWindBurst() {
        return get("entity.wind_charge.wind_burst");
    }

    @Override
    public @Nullable SoundBase entityWitchAmbient() {
        return get("entity.witch.ambient");
    }

    @Override
    public @Nullable SoundBase entityWitchCelebrate() {
        return get("entity.witch.celebrate");
    }

    @Override
    public @Nullable SoundBase entityWitchDeath() {
        return get("entity.witch.death");
    }

    @Override
    public @Nullable SoundBase entityWitchDrink() {
        return get("entity.witch.drink");
    }

    @Override
    public @Nullable SoundBase entityWitchHurt() {
        return get("entity.witch.hurt");
    }

    @Override
    public @Nullable SoundBase entityWitchThrow() {
        return get("entity.witch.throw");
    }

    @Override
    public @Nullable SoundBase entityWitherAmbient() {
        return get("entity.wither.ambient");
    }

    @Override
    public @Nullable SoundBase entityWitherBreakBlock() {
        return get("entity.wither.break_block");
    }

    @Override
    public @Nullable SoundBase entityWitherDeath() {
        return get("entity.wither.death");
    }

    @Override
    public @Nullable SoundBase entityWitherHurt() {
        return get("entity.wither.hurt");
    }

    @Override
    public @Nullable SoundBase entityWitherShoot() {
        return get("entity.wither.shoot");
    }

    @Override
    public @Nullable SoundBase entityWitherSpawn() {
        return get("entity.wither.spawn");
    }

    @Override
    public @Nullable SoundBase entityWitherSkeletonAmbient() {
        return get("entity.wither_skeleton.ambient");
    }

    @Override
    public @Nullable SoundBase entityWitherSkeletonDeath() {
        return get("entity.wither_skeleton.death");
    }

    @Override
    public @Nullable SoundBase entityWitherSkeletonHurt() {
        return get("entity.wither_skeleton.hurt");
    }

    @Override
    public @Nullable SoundBase entityWitherSkeletonStep() {
        return get("entity.wither_skeleton.step");
    }

    @Override
    public @Nullable SoundBase entityWolfAmbient() {
        return get("entity.wolf.ambient");
    }

    @Override
    public @Nullable SoundBase entityWolfDeath() {
        return get("entity.wolf.death");
    }

    @Override
    public @Nullable SoundBase entityWolfGrowl() {
        return get("entity.wolf.growl");
    }

    @Override
    public @Nullable SoundBase entityWolfHowl() {
        return get("entity.wolf.howl");
    }

    @Override
    public @Nullable SoundBase entityWolfHurt() {
        return get("entity.wolf.hurt");
    }

    @Override
    public @Nullable SoundBase entityWolfPant() {
        return get("entity.wolf.pant");
    }

    @Override
    public @Nullable SoundBase entityWolfShake() {
        return get("entity.wolf.shake");
    }

    @Override
    public @Nullable SoundBase entityWolfStep() {
        return get("entity.wolf.step");
    }

    @Override
    public @Nullable SoundBase entityWolfWhine() {
        return get("entity.wolf.whine");
    }

    @Override
    public @Nullable SoundBase entityZoglinAmbient() {
        return get("entity.zoglin.ambient");
    }

    @Override
    public @Nullable SoundBase entityZoglinAngry() {
        return get("entity.zoglin.angry");
    }

    @Override
    public @Nullable SoundBase entityZoglinAttack() {
        return get("entity.zoglin.attack");
    }

    @Override
    public @Nullable SoundBase entityZoglinDeath() {
        return get("entity.zoglin.death");
    }

    @Override
    public @Nullable SoundBase entityZoglinHurt() {
        return get("entity.zoglin.hurt");
    }

    @Override
    public @Nullable SoundBase entityZoglinStep() {
        return get("entity.zoglin.step");
    }

    @Override
    public @Nullable SoundBase entityZombieAmbient() {
        return get("entity.zombie.ambient");
    }

    @Override
    public @Nullable SoundBase entityZombieAttackIronDoor() {
        return get("entity.zombie.attack_iron_door");
    }

    @Override
    public @Nullable SoundBase entityZombieAttackWoodenDoor() {
        return get("entity.zombie.attack_wooden_door");
    }

    @Override
    public @Nullable SoundBase entityZombieBreakWoodenDoor() {
        return get("entity.zombie.break_wooden_door");
    }

    @Override
    public @Nullable SoundBase entityZombieConvertedToDrowned() {
        return get("entity.zombie.converted_to_drowned");
    }

    @Override
    public @Nullable SoundBase entityZombieDeath() {
        return get("entity.zombie.death");
    }

    @Override
    public @Nullable SoundBase entityZombieDestroyEgg() {
        return get("entity.zombie.destroy_egg");
    }

    @Override
    public @Nullable SoundBase entityZombieHurt() {
        return get("entity.zombie.hurt");
    }

    @Override
    public @Nullable SoundBase entityZombieInfect() {
        return get("entity.zombie.infect");
    }

    @Override
    public @Nullable SoundBase entityZombieStep() {
        return get("entity.zombie.step");
    }

    @Override
    public @Nullable SoundBase entityZombieHorseAmbient() {
        return get("entity.zombie_horse.ambient");
    }

    @Override
    public @Nullable SoundBase entityZombieHorseDeath() {
        return get("entity.zombie_horse.death");
    }

    @Override
    public @Nullable SoundBase entityZombieHorseHurt() {
        return get("entity.zombie_horse.hurt");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerAmbient() {
        return get("entity.zombie_villager.ambient");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerConverted() {
        return get("entity.zombie_villager.converted");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerCure() {
        return get("entity.zombie_villager.cure");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerDeath() {
        return get("entity.zombie_villager.death");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerHurt() {
        return get("entity.zombie_villager.hurt");
    }

    @Override
    public @Nullable SoundBase entityZombieVillagerStep() {
        return get("entity.zombie_villager.step");
    }

    @Override
    public @Nullable SoundBase entityZombifiedPiglinAmbient() {
        return get("entity.zombified_piglin.ambient");
    }

    @Override
    public @Nullable SoundBase entityZombifiedPiglinAngry() {
        return get("entity.zombified_piglin.angry");
    }

    @Override
    public @Nullable SoundBase entityZombifiedPiglinDeath() {
        return get("entity.zombified_piglin.death");
    }

    @Override
    public @Nullable SoundBase entityZombifiedPiglinHurt() {
        return get("entity.zombified_piglin.hurt");
    }

    @Override
    public @Nullable SoundBase eventMobEffectBadOmen() {
        return get("event.mob_effect.bad_omen");
    }

    @Override
    public @Nullable SoundBase eventMobEffectRaidOmen() {
        return get("event.mob_effect.raid_omen");
    }

    @Override
    public @Nullable SoundBase eventMobEffectTrialOmen() {
        return get("event.mob_effect.trial_omen");
    }

    @Override
    public @Nullable SoundBase eventRaidHorn() {
        return get("event.raid.horn");
    }

    @Override
    public @Nullable SoundBase intentionallyEmpty() {
        return get("intentionally_empty");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipChain() {
        return get("item.armor.equip_chain");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipDiamond() {
        return get("item.armor.equip_diamond");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipElytra() {
        return get("item.armor.equip_elytra");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipGeneric() {
        return get("item.armor.equip_generic");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipGold() {
        return get("item.armor.equip_gold");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipIron() {
        return get("item.armor.equip_iron");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipLeather() {
        return get("item.armor.equip_leather");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipNetherite() {
        return get("item.armor.equip_netherite");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipTurtle() {
        return get("item.armor.equip_turtle");
    }

    @Override
    public @Nullable SoundBase itemArmorEquipWolf() {
        return get("item.armor.equip_wolf");
    }

    @Override
    public @Nullable SoundBase itemArmorUnequipWolf() {
        return get("item.armor.unequip_wolf");
    }

    @Override
    public @Nullable SoundBase itemAxeScrape() {
        return get("item.axe.scrape");
    }

    @Override
    public @Nullable SoundBase itemAxeStrip() {
        return get("item.axe.strip");
    }

    @Override
    public @Nullable SoundBase itemAxeWaxOff() {
        return get("item.axe.wax_off");
    }

    @Override
    public @Nullable SoundBase itemBoneMealUse() {
        return get("item.bone_meal.use");
    }

    @Override
    public @Nullable SoundBase itemBookPageTurn() {
        return get("item.book.page_turn");
    }

    @Override
    public @Nullable SoundBase itemBookPut() {
        return get("item.book.put");
    }

    @Override
    public @Nullable SoundBase itemBottleEmpty() {
        return get("item.bottle.empty");
    }

    @Override
    public @Nullable SoundBase itemBottleFill() {
        return get("item.bottle.fill");
    }

    @Override
    public @Nullable SoundBase itemBottleFillDragonbreath() {
        return get("item.bottle.fill_dragonbreath");
    }

    @Override
    public @Nullable SoundBase itemBrushBrushingGeneric() {
        return get("item.brush.brushing.generic");
    }

    @Override
    public @Nullable SoundBase itemBrushBrushingGravel() {
        return get("item.brush.brushing.gravel");
    }

    @Override
    public @Nullable SoundBase itemBrushBrushingGravelComplete() {
        return get("item.brush.brushing.gravel.complete");
    }

    @Override
    public @Nullable SoundBase itemBrushBrushingSand() {
        return get("item.brush.brushing.sand");
    }

    @Override
    public @Nullable SoundBase itemBrushBrushingSandComplete() {
        return get("item.brush.brushing.sand.complete");
    }

    @Override
    public @Nullable SoundBase itemBucketEmpty() {
        return get("item.bucket.empty");
    }

    @Override
    public @Nullable SoundBase itemBucketEmptyAxolotl() {
        return get("item.bucket.empty_axolotl");
    }

    @Override
    public @Nullable SoundBase itemBucketEmptyFish() {
        return get("item.bucket.empty_fish");
    }

    @Override
    public @Nullable SoundBase itemBucketEmptyLava() {
        return get("item.bucket.empty_lava");
    }

    @Override
    public @Nullable SoundBase itemBucketEmptyPowderSnow() {
        return get("item.bucket.empty_powder_snow");
    }

    @Override
    public @Nullable SoundBase itemBucketEmptyTadpole() {
        return get("item.bucket.empty_tadpole");
    }

    @Override
    public @Nullable SoundBase itemBucketFill() {
        return get("item.bucket.fill");
    }

    @Override
    public @Nullable SoundBase itemBucketFillAxolotl() {
        return get("item.bucket.fill_axolotl");
    }

    @Override
    public @Nullable SoundBase itemBucketFillFish() {
        return get("item.bucket.fill_fish");
    }

    @Override
    public @Nullable SoundBase itemBucketFillLava() {
        return get("item.bucket.fill_lava");
    }

    @Override
    public @Nullable SoundBase itemBucketFillPowderSnow() {
        return get("item.bucket.fill_powder_snow");
    }

    @Override
    public @Nullable SoundBase itemBucketFillTadpole() {
        return get("item.bucket.fill_tadpole");
    }

    @Override
    public @Nullable SoundBase itemBundleDropContents() {
        return get("item.bundle.drop_contents");
    }

    @Override
    public @Nullable SoundBase itemBundleInsert() {
        return get("item.bundle.insert");
    }

    @Override
    public @Nullable SoundBase itemBundleRemoveOne() {
        return get("item.bundle.remove_one");
    }

    @Override
    public @Nullable SoundBase itemChorusFruitTeleport() {
        return get("item.chorus_fruit.teleport");
    }

    @Override
    public @Nullable SoundBase itemCropPlant() {
        return get("item.crop.plant");
    }

    @Override
    public @Nullable SoundBase itemCrossbowHit() {
        return get("item.crossbow.hit");
    }

    @Override
    public @Nullable SoundBase itemCrossbowLoadingEnd() {
        return get("item.crossbow.loading_end");
    }

    @Override
    public @Nullable SoundBase itemCrossbowLoadingMiddle() {
        return get("item.crossbow.loading_middle");
    }

    @Override
    public @Nullable SoundBase itemCrossbowLoadingStart() {
        return get("item.crossbow.loading_start");
    }

    @Override
    public @Nullable SoundBase itemCrossbowQuickCharge1() {
        return get("item.crossbow.quick_charge_1");
    }

    @Override
    public @Nullable SoundBase itemCrossbowQuickCharge2() {
        return get("item.crossbow.quick_charge_2");
    }

    @Override
    public @Nullable SoundBase itemCrossbowQuickCharge3() {
        return get("item.crossbow.quick_charge_3");
    }

    @Override
    public @Nullable SoundBase itemCrossbowShoot() {
        return get("item.crossbow.shoot");
    }

    @Override
    public @Nullable SoundBase itemDyeUse() {
        return get("item.dye.use");
    }

    @Override
    public @Nullable SoundBase itemElytraFlying() {
        return get("item.elytra.flying");
    }

    @Override
    public @Nullable SoundBase itemFirechargeUse() {
        return get("item.firecharge.use");
    }

    @Override
    public @Nullable SoundBase itemFlintandsteelUse() {
        return get("item.flintandsteel.use");
    }

    @Override
    public @Nullable SoundBase itemGlowInkSacUse() {
        return get("item.glow_ink_sac.use");
    }

    @Override
    public @Nullable SoundBase itemGoatHornPlay() {
        return get("item.goat_horn.play");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound0() {
        return get("item.goat_horn.sound.0");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound1() {
        return get("item.goat_horn.sound.1");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound2() {
        return get("item.goat_horn.sound.2");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound3() {
        return get("item.goat_horn.sound.3");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound4() {
        return get("item.goat_horn.sound.4");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound5() {
        return get("item.goat_horn.sound.5");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound6() {
        return get("item.goat_horn.sound.6");
    }

    @Override
    public @Nullable SoundBase itemGoatHornSound7() {
        return get("item.goat_horn.sound.7");
    }

    @Override
    public @Nullable SoundBase itemHoeTill() {
        return get("item.hoe.till");
    }

    @Override
    public @Nullable SoundBase itemHoneyBottleDrink() {
        return get("item.honey_bottle.drink");
    }

    @Override
    public @Nullable SoundBase itemHoneycombWaxOn() {
        return get("item.honeycomb.wax_on");
    }

    @Override
    public @Nullable SoundBase itemInkSacUse() {
        return get("item.ink_sac.use");
    }

    @Override
    public @Nullable SoundBase itemLodestoneCompassLock() {
        return get("item.lodestone_compass.lock");
    }

    @Override
    public @Nullable SoundBase itemMaceSmashAir() {
        return get("item.mace.smash_air");
    }

    @Override
    public @Nullable SoundBase itemMaceSmashGround() {
        return get("item.mace.smash_ground");
    }

    @Override
    public @Nullable SoundBase itemMaceSmashGroundHeavy() {
        return get("item.mace.smash_ground_heavy");
    }

    @Override
    public @Nullable SoundBase itemNetherWartPlant() {
        return get("item.nether_wart.plant");
    }

    @Override
    public @Nullable SoundBase itemOminousBottleDispose() {
        return get("item.ominous_bottle.dispose");
    }

    @Override
    public @Nullable SoundBase itemShieldBlock() {
        return get("item.shield.block");
    }

    @Override
    public @Nullable SoundBase itemShieldBreak() {
        return get("item.shield.break");
    }

    @Override
    public @Nullable SoundBase itemShovelFlatten() {
        return get("item.shovel.flatten");
    }

    @Override
    public @Nullable SoundBase itemSpyglassStopUsing() {
        return get("item.spyglass.stop_using");
    }

    @Override
    public @Nullable SoundBase itemSpyglassUse() {
        return get("item.spyglass.use");
    }

    @Override
    public @Nullable SoundBase itemTotemUse() {
        return get("item.totem.use");
    }

    @Override
    public @Nullable SoundBase itemTridentHit() {
        return get("item.trident.hit");
    }

    @Override
    public @Nullable SoundBase itemTridentHitGround() {
        return get("item.trident.hit_ground");
    }

    @Override
    public @Nullable SoundBase itemTridentReturn() {
        return get("item.trident.return");
    }

    @Override
    public @Nullable SoundBase itemTridentRiptide1() {
        return get("item.trident.riptide_1");
    }

    @Override
    public @Nullable SoundBase itemTridentRiptide2() {
        return get("item.trident.riptide_2");
    }

    @Override
    public @Nullable SoundBase itemTridentRiptide3() {
        return get("item.trident.riptide_3");
    }

    @Override
    public @Nullable SoundBase itemTridentThrow() {
        return get("item.trident.throw");
    }

    @Override
    public @Nullable SoundBase itemTridentThunder() {
        return get("item.trident.thunder");
    }

    @Override
    public @Nullable SoundBase itemWolfArmorBreak() {
        return get("item.wolf_armor.break");
    }

    @Override
    public @Nullable SoundBase itemWolfArmorCrack() {
        return get("item.wolf_armor.crack");
    }

    @Override
    public @Nullable SoundBase itemWolfArmorDamage() {
        return get("item.wolf_armor.damage");
    }

    @Override
    public @Nullable SoundBase itemWolfArmorRepair() {
        return get("item.wolf_armor.repair");
    }

    @Override
    public @Nullable SoundBase musicCreative() {
        return get("music.creative");
    }

    @Override
    public @Nullable SoundBase musicCredits() {
        return get("music.credits");
    }

    @Override
    public @Nullable SoundBase musicDragon() {
        return get("music.dragon");
    }

    @Override
    public @Nullable SoundBase musicEnd() {
        return get("music.end");
    }

    @Override
    public @Nullable SoundBase musicGame() {
        return get("music.game");
    }

    @Override
    public @Nullable SoundBase musicMenu() {
        return get("music.menu");
    }

    @Override
    public @Nullable SoundBase musicNetherBasaltDeltas() {
        return get("music.nether.basalt_deltas");
    }

    @Override
    public @Nullable SoundBase musicNetherCrimsonForest() {
        return get("music.nether.crimson_forest");
    }

    @Override
    public @Nullable SoundBase musicNetherNetherWastes() {
        return get("music.nether.nether_wastes");
    }

    @Override
    public @Nullable SoundBase musicNetherSoulSandValley() {
        return get("music.nether.soul_sand_valley");
    }

    @Override
    public @Nullable SoundBase musicNetherWarpedForest() {
        return get("music.nether.warped_forest");
    }

    @Override
    public @Nullable SoundBase musicOverworldBadlands() {
        return get("music.overworld.badlands");
    }

    @Override
    public @Nullable SoundBase musicOverworldBambooJungle() {
        return get("music.overworld.bamboo_jungle");
    }

    @Override
    public @Nullable SoundBase musicOverworldCherryGrove() {
        return get("music.overworld.cherry_grove");
    }

    @Override
    public @Nullable SoundBase musicOverworldDeepDark() {
        return get("music.overworld.deep_dark");
    }

    @Override
    public @Nullable SoundBase musicOverworldDesert() {
        return get("music.overworld.desert");
    }

    @Override
    public @Nullable SoundBase musicOverworldDripstoneCaves() {
        return get("music.overworld.dripstone_caves");
    }

    @Override
    public @Nullable SoundBase musicOverworldFlowerForest() {
        return get("music.overworld.flower_forest");
    }

    @Override
    public @Nullable SoundBase musicOverworldForest() {
        return get("music.overworld.forest");
    }

    @Override
    public @Nullable SoundBase musicOverworldFrozenPeaks() {
        return get("music.overworld.frozen_peaks");
    }

    @Override
    public @Nullable SoundBase musicOverworldGrove() {
        return get("music.overworld.grove");
    }

    @Override
    public @Nullable SoundBase musicOverworldJaggedPeaks() {
        return get("music.overworld.jagged_peaks");
    }

    @Override
    public @Nullable SoundBase musicOverworldJungle() {
        return get("music.overworld.jungle");
    }

    @Override
    public @Nullable SoundBase musicOverworldLushCaves() {
        return get("music.overworld.lush_caves");
    }

    @Override
    public @Nullable SoundBase musicOverworldMeadow() {
        return get("music.overworld.meadow");
    }

    @Override
    public @Nullable SoundBase musicOverworldOldGrowthTaiga() {
        return get("music.overworld.old_growth_taiga");
    }

    @Override
    public @Nullable SoundBase musicOverworldSnowySlopes() {
        return get("music.overworld.snowy_slopes");
    }

    @Override
    public @Nullable SoundBase musicOverworldSparseJungle() {
        return get("music.overworld.sparse_jungle");
    }

    @Override
    public @Nullable SoundBase musicOverworldStonyPeaks() {
        return get("music.overworld.stony_peaks");
    }

    @Override
    public @Nullable SoundBase musicOverworldSwamp() {
        return get("music.overworld.swamp");
    }

    @Override
    public @Nullable SoundBase musicUnderWater() {
        return get("music.under_water");
    }

    @Override
    public @Nullable SoundBase musicDisc11() {
        return get("music_disc.11");
    }

    @Override
    public @Nullable SoundBase musicDisc13() {
        return get("music_disc.13");
    }

    @Override
    public @Nullable SoundBase musicDisc5() {
        return get("music_disc.5");
    }

    @Override
    public @Nullable SoundBase musicDiscBlocks() {
        return get("music_disc.blocks");
    }

    @Override
    public @Nullable SoundBase musicDiscCat() {
        return get("music_disc.cat");
    }

    @Override
    public @Nullable SoundBase musicDiscChirp() {
        return get("music_disc.chirp");
    }

    @Override
    public @Nullable SoundBase musicDiscCreator() {
        return get("music_disc.creator");
    }

    @Override
    public @Nullable SoundBase musicDiscCreatorMusicBox() {
        return get("music_disc.creator_music_box");
    }

    @Override
    public @Nullable SoundBase musicDiscFar() {
        return get("music_disc.far");
    }

    @Override
    public @Nullable SoundBase musicDiscMall() {
        return get("music_disc.mall");
    }

    @Override
    public @Nullable SoundBase musicDiscMellohi() {
        return get("music_disc.mellohi");
    }

    @Override
    public @Nullable SoundBase musicDiscOtherside() {
        return get("music_disc.otherside");
    }

    @Override
    public @Nullable SoundBase musicDiscPigstep() {
        return get("music_disc.pigstep");
    }

    @Override
    public @Nullable SoundBase musicDiscPrecipice() {
        return get("music_disc.precipice");
    }

    @Override
    public @Nullable SoundBase musicDiscRelic() {
        return get("music_disc.relic");
    }

    @Override
    public @Nullable SoundBase musicDiscStal() {
        return get("music_disc.stal");
    }

    @Override
    public @Nullable SoundBase musicDiscStrad() {
        return get("music_disc.strad");
    }

    @Override
    public @Nullable SoundBase musicDiscWait() {
        return get("music_disc.wait");
    }

    @Override
    public @Nullable SoundBase musicDiscWard() {
        return get("music_disc.ward");
    }

    @Override
    public @Nullable SoundBase particleSoulEscape() {
        return get("particle.soul_escape");
    }

    @Override
    public @Nullable SoundBase uiButtonClick() {
        return get("ui.button.click");
    }

    @Override
    public @Nullable SoundBase uiCartographyTableTakeResult() {
        return get("ui.cartography_table.take_result");
    }

    @Override
    public @Nullable SoundBase uiLoomSelectPattern() {
        return get("ui.loom.select_pattern");
    }

    @Override
    public @Nullable SoundBase uiLoomTakeResult() {
        return get("ui.loom.take_result");
    }

    @Override
    public @Nullable SoundBase uiStonecutterSelectRecipe() {
        return get("ui.stonecutter.select_recipe");
    }

    @Override
    public @Nullable SoundBase uiStonecutterTakeResult() {
        return get("ui.stonecutter.take_result");
    }

    @Override
    public @Nullable SoundBase uiToastChallengeComplete() {
        return get("ui.toast.challenge_complete");
    }

    @Override
    public @Nullable SoundBase uiToastIn() {
        return get("ui.toast.in");
    }

    @Override
    public @Nullable SoundBase uiToastOut() {
        return get("ui.toast.out");
    }

    @Override
    public @Nullable SoundBase weatherRain() {
        return get("weather.rain");
    }

    @Override
    public @Nullable SoundBase weatherRainAbove() {
        return get("weather.rain.above");
    }

    private @Nullable SoundBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.SOUND, Location.of("minecraft", id));
    }

}
