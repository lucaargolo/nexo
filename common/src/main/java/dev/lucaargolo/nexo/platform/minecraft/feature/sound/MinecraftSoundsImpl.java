package dev.lucaargolo.nexo.platform.minecraft.feature.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.sound.MinecraftSounds;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftSoundsImpl implements MinecraftSounds {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftSoundsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasAdditions() {
        return get("ambient.basalt_deltas.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasLoop() {
        return get("ambient.basalt_deltas.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasMood() {
        return get("ambient.basalt_deltas.mood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientCave() {
        return get("ambient.cave");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestAdditions() {
        return get("ambient.crimson_forest.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestLoop() {
        return get("ambient.crimson_forest.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientCrimsonForestMood() {
        return get("ambient.crimson_forest.mood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientNetherWastesAdditions() {
        return get("ambient.nether_wastes.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientNetherWastesLoop() {
        return get("ambient.nether_wastes.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientNetherWastesMood() {
        return get("ambient.nether_wastes.mood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyAdditions() {
        return get("ambient.soul_sand_valley.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyLoop() {
        return get("ambient.soul_sand_valley.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyMood() {
        return get("ambient.soul_sand_valley.mood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterEnter() {
        return get("ambient.underwater.enter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterExit() {
        return get("ambient.underwater.exit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoop() {
        return get("ambient.underwater.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditions() {
        return get("ambient.underwater.loop.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsRare() {
        return get("ambient.underwater.loop.additions.rare");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsUltraRare() {
        return get("ambient.underwater.loop.additions.ultra_rare");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientWarpedForestAdditions() {
        return get("ambient.warped_forest.additions");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientWarpedForestLoop() {
        return get("ambient.warped_forest.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> ambientWarpedForestMood() {
        return get("ambient.warped_forest.mood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockBreak() {
        return get("block.amethyst_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockChime() {
        return get("block.amethyst_block.chime");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockFall() {
        return get("block.amethyst_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockHit() {
        return get("block.amethyst_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockPlace() {
        return get("block.amethyst_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockResonate() {
        return get("block.amethyst_block.resonate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystBlockStep() {
        return get("block.amethyst_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystClusterBreak() {
        return get("block.amethyst_cluster.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystClusterFall() {
        return get("block.amethyst_cluster.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystClusterHit() {
        return get("block.amethyst_cluster.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystClusterPlace() {
        return get("block.amethyst_cluster.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAmethystClusterStep() {
        return get("block.amethyst_cluster.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAncientDebrisBreak() {
        return get("block.ancient_debris.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAncientDebrisFall() {
        return get("block.ancient_debris.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAncientDebrisHit() {
        return get("block.ancient_debris.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAncientDebrisPlace() {
        return get("block.ancient_debris.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAncientDebrisStep() {
        return get("block.ancient_debris.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilBreak() {
        return get("block.anvil.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilDestroy() {
        return get("block.anvil.destroy");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilFall() {
        return get("block.anvil.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilHit() {
        return get("block.anvil.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilLand() {
        return get("block.anvil.land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilPlace() {
        return get("block.anvil.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilStep() {
        return get("block.anvil.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAnvilUse() {
        return get("block.anvil.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaBreak() {
        return get("block.azalea.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaFall() {
        return get("block.azalea.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaHit() {
        return get("block.azalea.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaPlace() {
        return get("block.azalea.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaStep() {
        return get("block.azalea.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesBreak() {
        return get("block.azalea_leaves.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesFall() {
        return get("block.azalea_leaves.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesHit() {
        return get("block.azalea_leaves.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesPlace() {
        return get("block.azalea_leaves.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesStep() {
        return get("block.azalea_leaves.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooBreak() {
        return get("block.bamboo.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooFall() {
        return get("block.bamboo.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooHit() {
        return get("block.bamboo.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooPlace() {
        return get("block.bamboo.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooStep() {
        return get("block.bamboo.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooSaplingBreak() {
        return get("block.bamboo_sapling.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooSaplingHit() {
        return get("block.bamboo_sapling.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooSaplingPlace() {
        return get("block.bamboo_sapling.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodBreak() {
        return get("block.bamboo_wood.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodFall() {
        return get("block.bamboo_wood.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHit() {
        return get("block.bamboo_wood.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodPlace() {
        return get("block.bamboo_wood.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodStep() {
        return get("block.bamboo_wood.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOff() {
        return get("block.bamboo_wood_button.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOn() {
        return get("block.bamboo_wood_button.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorClose() {
        return get("block.bamboo_wood_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorOpen() {
        return get("block.bamboo_wood_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateClose() {
        return get("block.bamboo_wood_fence_gate.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateOpen() {
        return get("block.bamboo_wood_fence_gate.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignBreak() {
        return get("block.bamboo_wood_hanging_sign.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignFall() {
        return get("block.bamboo_wood_hanging_sign.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignHit() {
        return get("block.bamboo_wood_hanging_sign.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignPlace() {
        return get("block.bamboo_wood_hanging_sign.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignStep() {
        return get("block.bamboo_wood_hanging_sign.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOff() {
        return get("block.bamboo_wood_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOn() {
        return get("block.bamboo_wood_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorClose() {
        return get("block.bamboo_wood_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorOpen() {
        return get("block.bamboo_wood_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBarrelClose() {
        return get("block.barrel.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBarrelOpen() {
        return get("block.barrel.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBasaltBreak() {
        return get("block.basalt.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBasaltFall() {
        return get("block.basalt.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBasaltHit() {
        return get("block.basalt.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBasaltPlace() {
        return get("block.basalt.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBasaltStep() {
        return get("block.basalt.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeaconActivate() {
        return get("block.beacon.activate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeaconAmbient() {
        return get("block.beacon.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeaconDeactivate() {
        return get("block.beacon.deactivate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeaconPowerSelect() {
        return get("block.beacon.power_select");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeehiveDrip() {
        return get("block.beehive.drip");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeehiveEnter() {
        return get("block.beehive.enter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeehiveExit() {
        return get("block.beehive.exit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeehiveShear() {
        return get("block.beehive.shear");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBeehiveWork() {
        return get("block.beehive.work");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBellResonate() {
        return get("block.bell.resonate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBellUse() {
        return get("block.bell.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafBreak() {
        return get("block.big_dripleaf.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafFall() {
        return get("block.big_dripleaf.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafHit() {
        return get("block.big_dripleaf.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafPlace() {
        return get("block.big_dripleaf.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafStep() {
        return get("block.big_dripleaf.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltDown() {
        return get("block.big_dripleaf.tilt_down");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltUp() {
        return get("block.big_dripleaf.tilt_up");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBlastfurnaceFireCrackle() {
        return get("block.blastfurnace.fire_crackle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBoneBlockBreak() {
        return get("block.bone_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBoneBlockFall() {
        return get("block.bone_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBoneBlockHit() {
        return get("block.bone_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBoneBlockPlace() {
        return get("block.bone_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBoneBlockStep() {
        return get("block.bone_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew() {
        return get("block.brewing_stand.brew");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop() {
        return get("block.bubble_column.bubble_pop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient() {
        return get("block.bubble_column.upwards_ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside() {
        return get("block.bubble_column.upwards_inside");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient() {
        return get("block.bubble_column.whirlpool_ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside() {
        return get("block.bubble_column.whirlpool_inside");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCakeAddCandle() {
        return get("block.cake.add_candle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCalciteBreak() {
        return get("block.calcite.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCalciteFall() {
        return get("block.calcite.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCalciteHit() {
        return get("block.calcite.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCalcitePlace() {
        return get("block.calcite.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCalciteStep() {
        return get("block.calcite.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCampfireCrackle() {
        return get("block.campfire.crackle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleAmbient() {
        return get("block.candle.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleBreak() {
        return get("block.candle.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleExtinguish() {
        return get("block.candle.extinguish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleFall() {
        return get("block.candle.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleHit() {
        return get("block.candle.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandlePlace() {
        return get("block.candle.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCandleStep() {
        return get("block.candle.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesBreak() {
        return get("block.cave_vines.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesFall() {
        return get("block.cave_vines.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesHit() {
        return get("block.cave_vines.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesPickBerries() {
        return get("block.cave_vines.pick_berries");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesPlace() {
        return get("block.cave_vines.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCaveVinesStep() {
        return get("block.cave_vines.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChainBreak() {
        return get("block.chain.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChainFall() {
        return get("block.chain.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChainHit() {
        return get("block.chain.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChainPlace() {
        return get("block.chain.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChainStep() {
        return get("block.chain.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryLeavesBreak() {
        return get("block.cherry_leaves.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryLeavesFall() {
        return get("block.cherry_leaves.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryLeavesHit() {
        return get("block.cherry_leaves.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryLeavesPlace() {
        return get("block.cherry_leaves.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryLeavesStep() {
        return get("block.cherry_leaves.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherrySaplingBreak() {
        return get("block.cherry_sapling.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherrySaplingFall() {
        return get("block.cherry_sapling.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherrySaplingHit() {
        return get("block.cherry_sapling.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherrySaplingPlace() {
        return get("block.cherry_sapling.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherrySaplingStep() {
        return get("block.cherry_sapling.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodBreak() {
        return get("block.cherry_wood.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodFall() {
        return get("block.cherry_wood.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHit() {
        return get("block.cherry_wood.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodPlace() {
        return get("block.cherry_wood.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodStep() {
        return get("block.cherry_wood.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOff() {
        return get("block.cherry_wood_button.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOn() {
        return get("block.cherry_wood_button.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorClose() {
        return get("block.cherry_wood_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorOpen() {
        return get("block.cherry_wood_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateClose() {
        return get("block.cherry_wood_fence_gate.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateOpen() {
        return get("block.cherry_wood_fence_gate.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignBreak() {
        return get("block.cherry_wood_hanging_sign.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignFall() {
        return get("block.cherry_wood_hanging_sign.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignHit() {
        return get("block.cherry_wood_hanging_sign.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignPlace() {
        return get("block.cherry_wood_hanging_sign.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignStep() {
        return get("block.cherry_wood_hanging_sign.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOff() {
        return get("block.cherry_wood_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOn() {
        return get("block.cherry_wood_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorClose() {
        return get("block.cherry_wood_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorOpen() {
        return get("block.cherry_wood_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChestClose() {
        return get("block.chest.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChestLocked() {
        return get("block.chest.locked");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChestOpen() {
        return get("block.chest.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfBreak() {
        return get("block.chiseled_bookshelf.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfFall() {
        return get("block.chiseled_bookshelf.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfHit() {
        return get("block.chiseled_bookshelf.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsert() {
        return get("block.chiseled_bookshelf.insert");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsertEnchanted() {
        return get("block.chiseled_bookshelf.insert.enchanted");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickup() {
        return get("block.chiseled_bookshelf.pickup");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickupEnchanted() {
        return get("block.chiseled_bookshelf.pickup.enchanted");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPlace() {
        return get("block.chiseled_bookshelf.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfStep() {
        return get("block.chiseled_bookshelf.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath() {
        return get("block.chorus_flower.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow() {
        return get("block.chorus_flower.grow");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCobwebBreak() {
        return get("block.cobweb.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCobwebFall() {
        return get("block.cobweb.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCobwebHit() {
        return get("block.cobweb.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCobwebPlace() {
        return get("block.cobweb.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCobwebStep() {
        return get("block.cobweb.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockComparatorClick() {
        return get("block.comparator.click");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockComposterEmpty() {
        return get("block.composter.empty");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockComposterFill() {
        return get("block.composter.fill");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockComposterFillSuccess() {
        return get("block.composter.fill_success");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockComposterReady() {
        return get("block.composter.ready");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockConduitActivate() {
        return get("block.conduit.activate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockConduitAmbient() {
        return get("block.conduit.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockConduitAmbientShort() {
        return get("block.conduit.ambient.short");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockConduitAttackTarget() {
        return get("block.conduit.attack.target");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockConduitDeactivate() {
        return get("block.conduit.deactivate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBreak() {
        return get("block.copper.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperFall() {
        return get("block.copper.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperHit() {
        return get("block.copper.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperPlace() {
        return get("block.copper.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperStep() {
        return get("block.copper.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbBreak() {
        return get("block.copper_bulb.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbFall() {
        return get("block.copper_bulb.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbHit() {
        return get("block.copper_bulb.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbPlace() {
        return get("block.copper_bulb.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbStep() {
        return get("block.copper_bulb.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOff() {
        return get("block.copper_bulb.turn_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOn() {
        return get("block.copper_bulb.turn_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperDoorClose() {
        return get("block.copper_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperDoorOpen() {
        return get("block.copper_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperGrateBreak() {
        return get("block.copper_grate.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperGrateFall() {
        return get("block.copper_grate.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperGrateHit() {
        return get("block.copper_grate.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperGratePlace() {
        return get("block.copper_grate.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperGrateStep() {
        return get("block.copper_grate.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorClose() {
        return get("block.copper_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorOpen() {
        return get("block.copper_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak() {
        return get("block.coral_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCoralBlockFall() {
        return get("block.coral_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCoralBlockHit() {
        return get("block.coral_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace() {
        return get("block.coral_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCoralBlockStep() {
        return get("block.coral_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCrafterCraft() {
        return get("block.crafter.craft");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCrafterFail() {
        return get("block.crafter.fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockCropBreak() {
        return get("block.crop.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotBreak() {
        return get("block.decorated_pot.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotFall() {
        return get("block.decorated_pot.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotHit() {
        return get("block.decorated_pot.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsert() {
        return get("block.decorated_pot.insert");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsertFail() {
        return get("block.decorated_pot.insert_fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotPlace() {
        return get("block.decorated_pot.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotShatter() {
        return get("block.decorated_pot.shatter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDecoratedPotStep() {
        return get("block.decorated_pot.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBreak() {
        return get("block.deepslate.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateFall() {
        return get("block.deepslate.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateHit() {
        return get("block.deepslate.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslatePlace() {
        return get("block.deepslate.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateStep() {
        return get("block.deepslate.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksBreak() {
        return get("block.deepslate_bricks.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksFall() {
        return get("block.deepslate_bricks.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksHit() {
        return get("block.deepslate_bricks.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksPlace() {
        return get("block.deepslate_bricks.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksStep() {
        return get("block.deepslate_bricks.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesBreak() {
        return get("block.deepslate_tiles.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesFall() {
        return get("block.deepslate_tiles.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesHit() {
        return get("block.deepslate_tiles.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesPlace() {
        return get("block.deepslate_tiles.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesStep() {
        return get("block.deepslate_tiles.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDispenserDispense() {
        return get("block.dispenser.dispense");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDispenserFail() {
        return get("block.dispenser.fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDispenserLaunch() {
        return get("block.dispenser.launch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockBreak() {
        return get("block.dripstone_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockFall() {
        return get("block.dripstone_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockHit() {
        return get("block.dripstone_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockPlace() {
        return get("block.dripstone_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockStep() {
        return get("block.dripstone_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEnchantmentTableUse() {
        return get("block.enchantment_table.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn() {
        return get("block.end_gateway.spawn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn() {
        return get("block.end_portal.spawn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill() {
        return get("block.end_portal_frame.fill");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEnderChestClose() {
        return get("block.ender_chest.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockEnderChestOpen() {
        return get("block.ender_chest.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFenceGateClose() {
        return get("block.fence_gate.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFenceGateOpen() {
        return get("block.fence_gate.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFireAmbient() {
        return get("block.fire.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFireExtinguish() {
        return get("block.fire.extinguish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaBreak() {
        return get("block.flowering_azalea.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaFall() {
        return get("block.flowering_azalea.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaHit() {
        return get("block.flowering_azalea.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaPlace() {
        return get("block.flowering_azalea.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaStep() {
        return get("block.flowering_azalea.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFroglightBreak() {
        return get("block.froglight.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFroglightFall() {
        return get("block.froglight.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFroglightHit() {
        return get("block.froglight.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFroglightPlace() {
        return get("block.froglight.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFroglightStep() {
        return get("block.froglight.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnBreak() {
        return get("block.frogspawn.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnFall() {
        return get("block.frogspawn.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnHatch() {
        return get("block.frogspawn.hatch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnHit() {
        return get("block.frogspawn.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnPlace() {
        return get("block.frogspawn.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFrogspawnStep() {
        return get("block.frogspawn.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFungusBreak() {
        return get("block.fungus.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFungusFall() {
        return get("block.fungus.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFungusHit() {
        return get("block.fungus.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFungusPlace() {
        return get("block.fungus.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFungusStep() {
        return get("block.fungus.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle() {
        return get("block.furnace.fire_crackle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneBreak() {
        return get("block.gilded_blackstone.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneFall() {
        return get("block.gilded_blackstone.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneHit() {
        return get("block.gilded_blackstone.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGildedBlackstonePlace() {
        return get("block.gilded_blackstone.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneStep() {
        return get("block.gilded_blackstone.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGlassBreak() {
        return get("block.glass.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGlassFall() {
        return get("block.glass.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGlassHit() {
        return get("block.glass.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGlassPlace() {
        return get("block.glass.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGlassStep() {
        return get("block.glass.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrassBreak() {
        return get("block.grass.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrassFall() {
        return get("block.grass.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrassHit() {
        return get("block.grass.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrassPlace() {
        return get("block.grass.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrassStep() {
        return get("block.grass.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGravelBreak() {
        return get("block.gravel.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGravelFall() {
        return get("block.gravel.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGravelHit() {
        return get("block.gravel.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGravelPlace() {
        return get("block.gravel.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGravelStep() {
        return get("block.gravel.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrindstoneUse() {
        return get("block.grindstone.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockGrowingPlantCrop() {
        return get("block.growing_plant.crop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingRootsBreak() {
        return get("block.hanging_roots.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingRootsFall() {
        return get("block.hanging_roots.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingRootsHit() {
        return get("block.hanging_roots.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingRootsPlace() {
        return get("block.hanging_roots.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingRootsStep() {
        return get("block.hanging_roots.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignBreak() {
        return get("block.hanging_sign.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignFall() {
        return get("block.hanging_sign.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignHit() {
        return get("block.hanging_sign.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignPlace() {
        return get("block.hanging_sign.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignStep() {
        return get("block.hanging_sign.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHangingSignWaxedInteractFail() {
        return get("block.hanging_sign.waxed_interact_fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHeavyCoreBreak() {
        return get("block.heavy_core.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHeavyCoreFall() {
        return get("block.heavy_core.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHeavyCoreHit() {
        return get("block.heavy_core.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHeavyCorePlace() {
        return get("block.heavy_core.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHeavyCoreStep() {
        return get("block.heavy_core.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockBreak() {
        return get("block.honey_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockFall() {
        return get("block.honey_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockHit() {
        return get("block.honey_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockPlace() {
        return get("block.honey_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockSlide() {
        return get("block.honey_block.slide");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockHoneyBlockStep() {
        return get("block.honey_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockIronDoorClose() {
        return get("block.iron_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockIronDoorOpen() {
        return get("block.iron_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose() {
        return get("block.iron_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen() {
        return get("block.iron_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLadderBreak() {
        return get("block.ladder.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLadderFall() {
        return get("block.ladder.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLadderHit() {
        return get("block.ladder.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLadderPlace() {
        return get("block.ladder.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLadderStep() {
        return get("block.ladder.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLanternBreak() {
        return get("block.lantern.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLanternFall() {
        return get("block.lantern.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLanternHit() {
        return get("block.lantern.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLanternPlace() {
        return get("block.lantern.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLanternStep() {
        return get("block.lantern.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudBreak() {
        return get("block.large_amethyst_bud.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudPlace() {
        return get("block.large_amethyst_bud.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLavaAmbient() {
        return get("block.lava.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLavaExtinguish() {
        return get("block.lava.extinguish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLavaPop() {
        return get("block.lava.pop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLeverClick() {
        return get("block.lever.click");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLilyPadPlace() {
        return get("block.lily_pad.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLodestoneBreak() {
        return get("block.lodestone.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLodestoneFall() {
        return get("block.lodestone.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLodestoneHit() {
        return get("block.lodestone.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLodestonePlace() {
        return get("block.lodestone.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockLodestoneStep() {
        return get("block.lodestone.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMangroveRootsBreak() {
        return get("block.mangrove_roots.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMangroveRootsFall() {
        return get("block.mangrove_roots.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMangroveRootsHit() {
        return get("block.mangrove_roots.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMangroveRootsPlace() {
        return get("block.mangrove_roots.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMangroveRootsStep() {
        return get("block.mangrove_roots.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudBreak() {
        return get("block.medium_amethyst_bud.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudPlace() {
        return get("block.medium_amethyst_bud.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalBreak() {
        return get("block.metal.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalFall() {
        return get("block.metal.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalHit() {
        return get("block.metal.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalPlace() {
        return get("block.metal.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalStep() {
        return get("block.metal.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff() {
        return get("block.metal_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn() {
        return get("block.metal_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossBreak() {
        return get("block.moss.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossFall() {
        return get("block.moss.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossHit() {
        return get("block.moss.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossPlace() {
        return get("block.moss.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossStep() {
        return get("block.moss.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossCarpetBreak() {
        return get("block.moss_carpet.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossCarpetFall() {
        return get("block.moss_carpet.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossCarpetHit() {
        return get("block.moss_carpet.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossCarpetPlace() {
        return get("block.moss_carpet.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMossCarpetStep() {
        return get("block.moss_carpet.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBreak() {
        return get("block.mud.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudFall() {
        return get("block.mud.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudHit() {
        return get("block.mud.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudPlace() {
        return get("block.mud.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudStep() {
        return get("block.mud.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBricksBreak() {
        return get("block.mud_bricks.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBricksFall() {
        return get("block.mud_bricks.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBricksHit() {
        return get("block.mud_bricks.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBricksPlace() {
        return get("block.mud_bricks.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMudBricksStep() {
        return get("block.mud_bricks.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsBreak() {
        return get("block.muddy_mangrove_roots.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsFall() {
        return get("block.muddy_mangrove_roots.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsHit() {
        return get("block.muddy_mangrove_roots.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsPlace() {
        return get("block.muddy_mangrove_roots.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsStep() {
        return get("block.muddy_mangrove_roots.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherBricksBreak() {
        return get("block.nether_bricks.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherBricksFall() {
        return get("block.nether_bricks.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherBricksHit() {
        return get("block.nether_bricks.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherBricksPlace() {
        return get("block.nether_bricks.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherBricksStep() {
        return get("block.nether_bricks.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreBreak() {
        return get("block.nether_gold_ore.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreFall() {
        return get("block.nether_gold_ore.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreHit() {
        return get("block.nether_gold_ore.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherGoldOrePlace() {
        return get("block.nether_gold_ore.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherGoldOreStep() {
        return get("block.nether_gold_ore.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherOreBreak() {
        return get("block.nether_ore.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherOreFall() {
        return get("block.nether_ore.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherOreHit() {
        return get("block.nether_ore.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherOrePlace() {
        return get("block.nether_ore.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherOreStep() {
        return get("block.nether_ore.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherSproutsBreak() {
        return get("block.nether_sprouts.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherSproutsFall() {
        return get("block.nether_sprouts.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherSproutsHit() {
        return get("block.nether_sprouts.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherSproutsPlace() {
        return get("block.nether_sprouts.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherSproutsStep() {
        return get("block.nether_sprouts.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWartBreak() {
        return get("block.nether_wart.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodBreak() {
        return get("block.nether_wood.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodFall() {
        return get("block.nether_wood.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHit() {
        return get("block.nether_wood.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodPlace() {
        return get("block.nether_wood.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodStep() {
        return get("block.nether_wood.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOff() {
        return get("block.nether_wood_button.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOn() {
        return get("block.nether_wood_button.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorClose() {
        return get("block.nether_wood_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorOpen() {
        return get("block.nether_wood_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateClose() {
        return get("block.nether_wood_fence_gate.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateOpen() {
        return get("block.nether_wood_fence_gate.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignBreak() {
        return get("block.nether_wood_hanging_sign.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignFall() {
        return get("block.nether_wood_hanging_sign.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignHit() {
        return get("block.nether_wood_hanging_sign.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignPlace() {
        return get("block.nether_wood_hanging_sign.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignStep() {
        return get("block.nether_wood_hanging_sign.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOff() {
        return get("block.nether_wood_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOn() {
        return get("block.nether_wood_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorClose() {
        return get("block.nether_wood_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorOpen() {
        return get("block.nether_wood_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockBreak() {
        return get("block.netherite_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockFall() {
        return get("block.netherite_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockHit() {
        return get("block.netherite_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockPlace() {
        return get("block.netherite_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetheriteBlockStep() {
        return get("block.netherite_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherrackBreak() {
        return get("block.netherrack.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherrackFall() {
        return get("block.netherrack.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherrackHit() {
        return get("block.netherrack.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherrackPlace() {
        return get("block.netherrack.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNetherrackStep() {
        return get("block.netherrack.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockBanjo() {
        return get("block.note_block.banjo");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum() {
        return get("block.note_block.basedrum");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockBass() {
        return get("block.note_block.bass");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockBell() {
        return get("block.note_block.bell");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockBit() {
        return get("block.note_block.bit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockChime() {
        return get("block.note_block.chime");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockCowBell() {
        return get("block.note_block.cow_bell");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockDidgeridoo() {
        return get("block.note_block.didgeridoo");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute() {
        return get("block.note_block.flute");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar() {
        return get("block.note_block.guitar");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp() {
        return get("block.note_block.harp");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockHat() {
        return get("block.note_block.hat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateCreeper() {
        return get("block.note_block.imitate.creeper");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateEnderDragon() {
        return get("block.note_block.imitate.ender_dragon");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitatePiglin() {
        return get("block.note_block.imitate.piglin");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateSkeleton() {
        return get("block.note_block.imitate.skeleton");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateWitherSkeleton() {
        return get("block.note_block.imitate.wither_skeleton");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateZombie() {
        return get("block.note_block.imitate.zombie");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone() {
        return get("block.note_block.iron_xylophone");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockPling() {
        return get("block.note_block.pling");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare() {
        return get("block.note_block.snare");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone() {
        return get("block.note_block.xylophone");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNyliumBreak() {
        return get("block.nylium.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNyliumFall() {
        return get("block.nylium.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNyliumHit() {
        return get("block.nylium.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNyliumPlace() {
        return get("block.nylium.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockNyliumStep() {
        return get("block.nylium.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPackedMudBreak() {
        return get("block.packed_mud.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPackedMudFall() {
        return get("block.packed_mud.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPackedMudHit() {
        return get("block.packed_mud.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPackedMudPlace() {
        return get("block.packed_mud.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPackedMudStep() {
        return get("block.packed_mud.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPinkPetalsBreak() {
        return get("block.pink_petals.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPinkPetalsFall() {
        return get("block.pink_petals.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPinkPetalsHit() {
        return get("block.pink_petals.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPinkPetalsPlace() {
        return get("block.pink_petals.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPinkPetalsStep() {
        return get("block.pink_petals.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPistonContract() {
        return get("block.piston.contract");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPistonExtend() {
        return get("block.piston.extend");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneBreak() {
        return get("block.pointed_dripstone.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLava() {
        return get("block.pointed_dripstone.drip_lava");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLavaIntoCauldron() {
        return get("block.pointed_dripstone.drip_lava_into_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWater() {
        return get("block.pointed_dripstone.drip_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWaterIntoCauldron() {
        return get("block.pointed_dripstone.drip_water_into_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneFall() {
        return get("block.pointed_dripstone.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneHit() {
        return get("block.pointed_dripstone.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneLand() {
        return get("block.pointed_dripstone.land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstonePlace() {
        return get("block.pointed_dripstone.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneStep() {
        return get("block.pointed_dripstone.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateBreak() {
        return get("block.polished_deepslate.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateFall() {
        return get("block.polished_deepslate.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateHit() {
        return get("block.polished_deepslate.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslatePlace() {
        return get("block.polished_deepslate.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateStep() {
        return get("block.polished_deepslate.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedTuffBreak() {
        return get("block.polished_tuff.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedTuffFall() {
        return get("block.polished_tuff.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedTuffHit() {
        return get("block.polished_tuff.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedTuffPlace() {
        return get("block.polished_tuff.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPolishedTuffStep() {
        return get("block.polished_tuff.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPortalAmbient() {
        return get("block.portal.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPortalTravel() {
        return get("block.portal.travel");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPortalTrigger() {
        return get("block.portal.trigger");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPowderSnowBreak() {
        return get("block.powder_snow.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPowderSnowFall() {
        return get("block.powder_snow.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPowderSnowHit() {
        return get("block.powder_snow.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPowderSnowPlace() {
        return get("block.powder_snow.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPowderSnowStep() {
        return get("block.powder_snow.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockPumpkinCarve() {
        return get("block.pumpkin.carve");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout() {
        return get("block.redstone_torch.burnout");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorAmbient() {
        return get("block.respawn_anchor.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorCharge() {
        return get("block.respawn_anchor.charge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorDeplete() {
        return get("block.respawn_anchor.deplete");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRespawnAnchorSetSpawn() {
        return get("block.respawn_anchor.set_spawn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootedDirtBreak() {
        return get("block.rooted_dirt.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootedDirtFall() {
        return get("block.rooted_dirt.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootedDirtHit() {
        return get("block.rooted_dirt.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootedDirtPlace() {
        return get("block.rooted_dirt.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootedDirtStep() {
        return get("block.rooted_dirt.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootsBreak() {
        return get("block.roots.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootsFall() {
        return get("block.roots.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootsHit() {
        return get("block.roots.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootsPlace() {
        return get("block.roots.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockRootsStep() {
        return get("block.roots.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSandBreak() {
        return get("block.sand.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSandFall() {
        return get("block.sand.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSandHit() {
        return get("block.sand.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSandPlace() {
        return get("block.sand.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSandStep() {
        return get("block.sand.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockScaffoldingBreak() {
        return get("block.scaffolding.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockScaffoldingFall() {
        return get("block.scaffolding.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockScaffoldingHit() {
        return get("block.scaffolding.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockScaffoldingPlace() {
        return get("block.scaffolding.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockScaffoldingStep() {
        return get("block.scaffolding.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkBreak() {
        return get("block.sculk.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCharge() {
        return get("block.sculk.charge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkFall() {
        return get("block.sculk.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkHit() {
        return get("block.sculk.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkPlace() {
        return get("block.sculk.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSpread() {
        return get("block.sculk.spread");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkStep() {
        return get("block.sculk.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystBloom() {
        return get("block.sculk_catalyst.bloom");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystBreak() {
        return get("block.sculk_catalyst.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystFall() {
        return get("block.sculk_catalyst.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystHit() {
        return get("block.sculk_catalyst.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystPlace() {
        return get("block.sculk_catalyst.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkCatalystStep() {
        return get("block.sculk_catalyst.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorBreak() {
        return get("block.sculk_sensor.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorClicking() {
        return get("block.sculk_sensor.clicking");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorClickingStop() {
        return get("block.sculk_sensor.clicking_stop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorFall() {
        return get("block.sculk_sensor.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorHit() {
        return get("block.sculk_sensor.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorPlace() {
        return get("block.sculk_sensor.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkSensorStep() {
        return get("block.sculk_sensor.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerBreak() {
        return get("block.sculk_shrieker.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerFall() {
        return get("block.sculk_shrieker.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerHit() {
        return get("block.sculk_shrieker.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerPlace() {
        return get("block.sculk_shrieker.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerShriek() {
        return get("block.sculk_shrieker.shriek");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkShriekerStep() {
        return get("block.sculk_shrieker.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkVeinBreak() {
        return get("block.sculk_vein.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkVeinFall() {
        return get("block.sculk_vein.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkVeinHit() {
        return get("block.sculk_vein.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkVeinPlace() {
        return get("block.sculk_vein.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSculkVeinStep() {
        return get("block.sculk_vein.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShroomlightBreak() {
        return get("block.shroomlight.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShroomlightFall() {
        return get("block.shroomlight.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShroomlightHit() {
        return get("block.shroomlight.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShroomlightPlace() {
        return get("block.shroomlight.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShroomlightStep() {
        return get("block.shroomlight.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose() {
        return get("block.shulker_box.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen() {
        return get("block.shulker_box.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSignWaxedInteractFail() {
        return get("block.sign.waxed_interact_fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak() {
        return get("block.slime_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall() {
        return get("block.slime_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit() {
        return get("block.slime_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace() {
        return get("block.slime_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep() {
        return get("block.slime_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudBreak() {
        return get("block.small_amethyst_bud.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudPlace() {
        return get("block.small_amethyst_bud.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallDripleafBreak() {
        return get("block.small_dripleaf.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallDripleafFall() {
        return get("block.small_dripleaf.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallDripleafHit() {
        return get("block.small_dripleaf.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallDripleafPlace() {
        return get("block.small_dripleaf.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmallDripleafStep() {
        return get("block.small_dripleaf.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmithingTableUse() {
        return get("block.smithing_table.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSmokerSmoke() {
        return get("block.smoker.smoke");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnifferEggCrack() {
        return get("block.sniffer_egg.crack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnifferEggHatch() {
        return get("block.sniffer_egg.hatch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnifferEggPlop() {
        return get("block.sniffer_egg.plop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnowBreak() {
        return get("block.snow.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnowFall() {
        return get("block.snow.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnowHit() {
        return get("block.snow.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnowPlace() {
        return get("block.snow.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSnowStep() {
        return get("block.snow.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSandBreak() {
        return get("block.soul_sand.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSandFall() {
        return get("block.soul_sand.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSandHit() {
        return get("block.soul_sand.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSandPlace() {
        return get("block.soul_sand.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSandStep() {
        return get("block.soul_sand.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSoilBreak() {
        return get("block.soul_soil.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSoilFall() {
        return get("block.soul_soil.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSoilHit() {
        return get("block.soul_soil.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSoilPlace() {
        return get("block.soul_soil.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSoulSoilStep() {
        return get("block.soul_soil.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongeAbsorb() {
        return get("block.sponge.absorb");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongeBreak() {
        return get("block.sponge.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongeFall() {
        return get("block.sponge.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongeHit() {
        return get("block.sponge.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongePlace() {
        return get("block.sponge.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSpongeStep() {
        return get("block.sponge.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSporeBlossomBreak() {
        return get("block.spore_blossom.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSporeBlossomFall() {
        return get("block.spore_blossom.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSporeBlossomHit() {
        return get("block.spore_blossom.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSporeBlossomPlace() {
        return get("block.spore_blossom.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSporeBlossomStep() {
        return get("block.spore_blossom.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStemBreak() {
        return get("block.stem.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStemFall() {
        return get("block.stem.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStemHit() {
        return get("block.stem.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStemPlace() {
        return get("block.stem.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStemStep() {
        return get("block.stem.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneBreak() {
        return get("block.stone.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneFall() {
        return get("block.stone.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneHit() {
        return get("block.stone.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStonePlace() {
        return get("block.stone.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneStep() {
        return get("block.stone.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff() {
        return get("block.stone_button.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn() {
        return get("block.stone_button.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff() {
        return get("block.stone_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn() {
        return get("block.stone_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelBreak() {
        return get("block.suspicious_gravel.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelFall() {
        return get("block.suspicious_gravel.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelHit() {
        return get("block.suspicious_gravel.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelPlace() {
        return get("block.suspicious_gravel.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelStep() {
        return get("block.suspicious_gravel.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandBreak() {
        return get("block.suspicious_sand.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandFall() {
        return get("block.suspicious_sand.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandHit() {
        return get("block.suspicious_sand.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandPlace() {
        return get("block.suspicious_sand.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSuspiciousSandStep() {
        return get("block.suspicious_sand.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak() {
        return get("block.sweet_berry_bush.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPickBerries() {
        return get("block.sweet_berry_bush.pick_berries");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace() {
        return get("block.sweet_berry_bush.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAboutToSpawnItem() {
        return get("block.trial_spawner.about_to_spawn_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbient() {
        return get("block.trial_spawner.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientOminous() {
        return get("block.trial_spawner.ambient_ominous");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerBreak() {
        return get("block.trial_spawner.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerCloseShutter() {
        return get("block.trial_spawner.close_shutter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerDetectPlayer() {
        return get("block.trial_spawner.detect_player");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerEjectItem() {
        return get("block.trial_spawner.eject_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerFall() {
        return get("block.trial_spawner.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerHit() {
        return get("block.trial_spawner.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOminousActivate() {
        return get("block.trial_spawner.ominous_activate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOpenShutter() {
        return get("block.trial_spawner.open_shutter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerPlace() {
        return get("block.trial_spawner.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItem() {
        return get("block.trial_spawner.spawn_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItemBegin() {
        return get("block.trial_spawner.spawn_item_begin");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnMob() {
        return get("block.trial_spawner.spawn_mob");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTrialSpawnerStep() {
        return get("block.trial_spawner.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTripwireAttach() {
        return get("block.tripwire.attach");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTripwireClickOff() {
        return get("block.tripwire.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTripwireClickOn() {
        return get("block.tripwire.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTripwireDetach() {
        return get("block.tripwire.detach");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBreak() {
        return get("block.tuff.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffFall() {
        return get("block.tuff.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffHit() {
        return get("block.tuff.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffPlace() {
        return get("block.tuff.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffStep() {
        return get("block.tuff.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBricksBreak() {
        return get("block.tuff_bricks.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBricksFall() {
        return get("block.tuff_bricks.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBricksHit() {
        return get("block.tuff_bricks.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBricksPlace() {
        return get("block.tuff_bricks.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockTuffBricksStep() {
        return get("block.tuff_bricks.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultActivate() {
        return get("block.vault.activate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultAmbient() {
        return get("block.vault.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultBreak() {
        return get("block.vault.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultCloseShutter() {
        return get("block.vault.close_shutter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultDeactivate() {
        return get("block.vault.deactivate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultEjectItem() {
        return get("block.vault.eject_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultFall() {
        return get("block.vault.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultHit() {
        return get("block.vault.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultInsertItem() {
        return get("block.vault.insert_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultInsertItemFail() {
        return get("block.vault.insert_item_fail");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultOpenShutter() {
        return get("block.vault.open_shutter");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultPlace() {
        return get("block.vault.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultRejectRewardedPlayer() {
        return get("block.vault.reject_rewarded_player");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVaultStep() {
        return get("block.vault.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVineBreak() {
        return get("block.vine.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVineFall() {
        return get("block.vine.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVineHit() {
        return get("block.vine.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVinePlace() {
        return get("block.vine.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockVineStep() {
        return get("block.vine.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWartBlockBreak() {
        return get("block.wart_block.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWartBlockFall() {
        return get("block.wart_block.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWartBlockHit() {
        return get("block.wart_block.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWartBlockPlace() {
        return get("block.wart_block.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWartBlockStep() {
        return get("block.wart_block.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWaterAmbient() {
        return get("block.water.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWeepingVinesBreak() {
        return get("block.weeping_vines.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWeepingVinesFall() {
        return get("block.weeping_vines.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWeepingVinesHit() {
        return get("block.weeping_vines.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWeepingVinesPlace() {
        return get("block.weeping_vines.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWeepingVinesStep() {
        return get("block.weeping_vines.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetGrassBreak() {
        return get("block.wet_grass.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetGrassFall() {
        return get("block.wet_grass.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetGrassHit() {
        return get("block.wet_grass.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetGrassPlace() {
        return get("block.wet_grass.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetGrassStep() {
        return get("block.wet_grass.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongeBreak() {
        return get("block.wet_sponge.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongeDries() {
        return get("block.wet_sponge.dries");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongeFall() {
        return get("block.wet_sponge.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongeHit() {
        return get("block.wet_sponge.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongePlace() {
        return get("block.wet_sponge.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWetSpongeStep() {
        return get("block.wet_sponge.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodBreak() {
        return get("block.wood.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodFall() {
        return get("block.wood.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodHit() {
        return get("block.wood.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodPlace() {
        return get("block.wood.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodStep() {
        return get("block.wood.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOff() {
        return get("block.wooden_button.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOn() {
        return get("block.wooden_button.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenDoorClose() {
        return get("block.wooden_door.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenDoorOpen() {
        return get("block.wooden_door.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOff() {
        return get("block.wooden_pressure_plate.click_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOn() {
        return get("block.wooden_pressure_plate.click_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorClose() {
        return get("block.wooden_trapdoor.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorOpen() {
        return get("block.wooden_trapdoor.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoolBreak() {
        return get("block.wool.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoolFall() {
        return get("block.wool.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoolHit() {
        return get("block.wool.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoolPlace() {
        return get("block.wool.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> blockWoolStep() {
        return get("block.wool.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> enchantThornsHit() {
        return get("enchant.thorns.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithItem() {
        return get("entity.allay.ambient_with_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithoutItem() {
        return get("entity.allay.ambient_without_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayDeath() {
        return get("entity.allay.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayHurt() {
        return get("entity.allay.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayItemGiven() {
        return get("entity.allay.item_given");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayItemTaken() {
        return get("entity.allay.item_taken");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAllayItemThrown() {
        return get("entity.allay.item_thrown");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloAmbient() {
        return get("entity.armadillo.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloBrush() {
        return get("entity.armadillo.brush");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloDeath() {
        return get("entity.armadillo.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloEat() {
        return get("entity.armadillo.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloHurt() {
        return get("entity.armadillo.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloHurtReduced() {
        return get("entity.armadillo.hurt_reduced");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloLand() {
        return get("entity.armadillo.land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloPeek() {
        return get("entity.armadillo.peek");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloRoll() {
        return get("entity.armadillo.roll");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloScuteDrop() {
        return get("entity.armadillo.scute_drop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloStep() {
        return get("entity.armadillo.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollFinish() {
        return get("entity.armadillo.unroll_finish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollStart() {
        return get("entity.armadillo.unroll_start");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmorStandBreak() {
        return get("entity.armor_stand.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmorStandFall() {
        return get("entity.armor_stand.fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmorStandHit() {
        return get("entity.armor_stand.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArmorStandPlace() {
        return get("entity.armor_stand.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArrowHit() {
        return get("entity.arrow.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArrowHitPlayer() {
        return get("entity.arrow.hit_player");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityArrowShoot() {
        return get("entity.arrow.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlAttack() {
        return get("entity.axolotl.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlDeath() {
        return get("entity.axolotl.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlHurt() {
        return get("entity.axolotl.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlIdleAir() {
        return get("entity.axolotl.idle_air");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlIdleWater() {
        return get("entity.axolotl.idle_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlSplash() {
        return get("entity.axolotl.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityAxolotlSwim() {
        return get("entity.axolotl.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBatAmbient() {
        return get("entity.bat.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBatDeath() {
        return get("entity.bat.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBatHurt() {
        return get("entity.bat.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBatLoop() {
        return get("entity.bat.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBatTakeoff() {
        return get("entity.bat.takeoff");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeeDeath() {
        return get("entity.bee.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeeHurt() {
        return get("entity.bee.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeeLoop() {
        return get("entity.bee.loop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeeLoopAggressive() {
        return get("entity.bee.loop_aggressive");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeePollinate() {
        return get("entity.bee.pollinate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBeeSting() {
        return get("entity.bee.sting");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBlazeAmbient() {
        return get("entity.blaze.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBlazeBurn() {
        return get("entity.blaze.burn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBlazeDeath() {
        return get("entity.blaze.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBlazeHurt() {
        return get("entity.blaze.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBlazeShoot() {
        return get("entity.blaze.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand() {
        return get("entity.boat.paddle_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater() {
        return get("entity.boat.paddle_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoggedAmbient() {
        return get("entity.bogged.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoggedDeath() {
        return get("entity.bogged.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoggedHurt() {
        return get("entity.bogged.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoggedShear() {
        return get("entity.bogged.shear");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBoggedStep() {
        return get("entity.bogged.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeCharge() {
        return get("entity.breeze.charge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeDeath() {
        return get("entity.breeze.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeDeflect() {
        return get("entity.breeze.deflect");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeHurt() {
        return get("entity.breeze.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeIdleAir() {
        return get("entity.breeze.idle_air");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeIdleGround() {
        return get("entity.breeze.idle_ground");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeInhale() {
        return get("entity.breeze.inhale");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeJump() {
        return get("entity.breeze.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeLand() {
        return get("entity.breeze.land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeShoot() {
        return get("entity.breeze.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeSlide() {
        return get("entity.breeze.slide");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeWhirl() {
        return get("entity.breeze.whirl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityBreezeWindBurst() {
        return get("entity.breeze.wind_burst");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelAmbient() {
        return get("entity.camel.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelDash() {
        return get("entity.camel.dash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelDashReady() {
        return get("entity.camel.dash_ready");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelDeath() {
        return get("entity.camel.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelEat() {
        return get("entity.camel.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelHurt() {
        return get("entity.camel.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelSaddle() {
        return get("entity.camel.saddle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelSit() {
        return get("entity.camel.sit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelStand() {
        return get("entity.camel.stand");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelStep() {
        return get("entity.camel.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCamelStepSand() {
        return get("entity.camel.step_sand");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatAmbient() {
        return get("entity.cat.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatBegForFood() {
        return get("entity.cat.beg_for_food");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatDeath() {
        return get("entity.cat.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatEat() {
        return get("entity.cat.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatHiss() {
        return get("entity.cat.hiss");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatHurt() {
        return get("entity.cat.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatPurr() {
        return get("entity.cat.purr");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatPurreow() {
        return get("entity.cat.purreow");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCatStrayAmbient() {
        return get("entity.cat.stray_ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityChickenAmbient() {
        return get("entity.chicken.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityChickenDeath() {
        return get("entity.chicken.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityChickenEgg() {
        return get("entity.chicken.egg");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityChickenHurt() {
        return get("entity.chicken.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityChickenStep() {
        return get("entity.chicken.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCodAmbient() {
        return get("entity.cod.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCodDeath() {
        return get("entity.cod.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCodFlop() {
        return get("entity.cod.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCodHurt() {
        return get("entity.cod.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCowAmbient() {
        return get("entity.cow.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCowDeath() {
        return get("entity.cow.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCowHurt() {
        return get("entity.cow.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCowMilk() {
        return get("entity.cow.milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCowStep() {
        return get("entity.cow.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCreeperDeath() {
        return get("entity.creeper.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCreeperHurt() {
        return get("entity.creeper.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityCreeperPrimed() {
        return get("entity.creeper.primed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinAmbient() {
        return get("entity.dolphin.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinAmbientWater() {
        return get("entity.dolphin.ambient_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinAttack() {
        return get("entity.dolphin.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinDeath() {
        return get("entity.dolphin.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinEat() {
        return get("entity.dolphin.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinHurt() {
        return get("entity.dolphin.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinJump() {
        return get("entity.dolphin.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinPlay() {
        return get("entity.dolphin.play");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinSplash() {
        return get("entity.dolphin.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDolphinSwim() {
        return get("entity.dolphin.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyAmbient() {
        return get("entity.donkey.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyAngry() {
        return get("entity.donkey.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyChest() {
        return get("entity.donkey.chest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyDeath() {
        return get("entity.donkey.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyEat() {
        return get("entity.donkey.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyHurt() {
        return get("entity.donkey.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDonkeyJump() {
        return get("entity.donkey.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDragonFireballExplode() {
        return get("entity.dragon_fireball.explode");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedAmbient() {
        return get("entity.drowned.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedAmbientWater() {
        return get("entity.drowned.ambient_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedDeath() {
        return get("entity.drowned.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedDeathWater() {
        return get("entity.drowned.death_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedHurt() {
        return get("entity.drowned.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedHurtWater() {
        return get("entity.drowned.hurt_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedShoot() {
        return get("entity.drowned.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedStep() {
        return get("entity.drowned.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityDrownedSwim() {
        return get("entity.drowned.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEggThrow() {
        return get("entity.egg.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbient() {
        return get("entity.elder_guardian.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbientLand() {
        return get("entity.elder_guardian.ambient_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianCurse() {
        return get("entity.elder_guardian.curse");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianDeath() {
        return get("entity.elder_guardian.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianDeathLand() {
        return get("entity.elder_guardian.death_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianFlop() {
        return get("entity.elder_guardian.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianHurt() {
        return get("entity.elder_guardian.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityElderGuardianHurtLand() {
        return get("entity.elder_guardian.hurt_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonAmbient() {
        return get("entity.ender_dragon.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonDeath() {
        return get("entity.ender_dragon.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonFlap() {
        return get("entity.ender_dragon.flap");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonGrowl() {
        return get("entity.ender_dragon.growl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonHurt() {
        return get("entity.ender_dragon.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderDragonShoot() {
        return get("entity.ender_dragon.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderEyeDeath() {
        return get("entity.ender_eye.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderEyeLaunch() {
        return get("entity.ender_eye.launch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEnderPearlThrow() {
        return get("entity.ender_pearl.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanAmbient() {
        return get("entity.enderman.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanDeath() {
        return get("entity.enderman.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanHurt() {
        return get("entity.enderman.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanScream() {
        return get("entity.enderman.scream");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanStare() {
        return get("entity.enderman.stare");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermanTeleport() {
        return get("entity.enderman.teleport");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermiteAmbient() {
        return get("entity.endermite.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermiteDeath() {
        return get("entity.endermite.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermiteHurt() {
        return get("entity.endermite.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEndermiteStep() {
        return get("entity.endermite.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerAmbient() {
        return get("entity.evoker.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerCastSpell() {
        return get("entity.evoker.cast_spell");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerCelebrate() {
        return get("entity.evoker.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerDeath() {
        return get("entity.evoker.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerHurt() {
        return get("entity.evoker.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareAttack() {
        return get("entity.evoker.prepare_attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareSummon() {
        return get("entity.evoker.prepare_summon");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerPrepareWololo() {
        return get("entity.evoker.prepare_wololo");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityEvokerFangsAttack() {
        return get("entity.evoker_fangs.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityExperienceBottleThrow() {
        return get("entity.experience_bottle.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityExperienceOrbPickup() {
        return get("entity.experience_orb.pickup");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlast() {
        return get("entity.firework_rocket.blast");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlastFar() {
        return get("entity.firework_rocket.blast_far");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlast() {
        return get("entity.firework_rocket.large_blast");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlastFar() {
        return get("entity.firework_rocket.large_blast_far");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketLaunch() {
        return get("entity.firework_rocket.launch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketShoot() {
        return get("entity.firework_rocket.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkle() {
        return get("entity.firework_rocket.twinkle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkleFar() {
        return get("entity.firework_rocket.twinkle_far");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFishSwim() {
        return get("entity.fish.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFishingBobberRetrieve() {
        return get("entity.fishing_bobber.retrieve");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFishingBobberSplash() {
        return get("entity.fishing_bobber.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFishingBobberThrow() {
        return get("entity.fishing_bobber.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxAggro() {
        return get("entity.fox.aggro");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxAmbient() {
        return get("entity.fox.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxBite() {
        return get("entity.fox.bite");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxDeath() {
        return get("entity.fox.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxEat() {
        return get("entity.fox.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxHurt() {
        return get("entity.fox.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxScreech() {
        return get("entity.fox.screech");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxSleep() {
        return get("entity.fox.sleep");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxSniff() {
        return get("entity.fox.sniff");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxSpit() {
        return get("entity.fox.spit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFoxTeleport() {
        return get("entity.fox.teleport");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogAmbient() {
        return get("entity.frog.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogDeath() {
        return get("entity.frog.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogEat() {
        return get("entity.frog.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogHurt() {
        return get("entity.frog.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogLaySpawn() {
        return get("entity.frog.lay_spawn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogLongJump() {
        return get("entity.frog.long_jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogStep() {
        return get("entity.frog.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityFrogTongue() {
        return get("entity.frog.tongue");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericBigFall() {
        return get("entity.generic.big_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericBurn() {
        return get("entity.generic.burn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericDeath() {
        return get("entity.generic.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericDrink() {
        return get("entity.generic.drink");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericEat() {
        return get("entity.generic.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericExplode() {
        return get("entity.generic.explode");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericExtinguishFire() {
        return get("entity.generic.extinguish_fire");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericHurt() {
        return get("entity.generic.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericSmallFall() {
        return get("entity.generic.small_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericSplash() {
        return get("entity.generic.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGenericSwim() {
        return get("entity.generic.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastAmbient() {
        return get("entity.ghast.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastDeath() {
        return get("entity.ghast.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastHurt() {
        return get("entity.ghast.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastScream() {
        return get("entity.ghast.scream");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastShoot() {
        return get("entity.ghast.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGhastWarn() {
        return get("entity.ghast.warn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameAddItem() {
        return get("entity.glow_item_frame.add_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameBreak() {
        return get("entity.glow_item_frame.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowItemFramePlace() {
        return get("entity.glow_item_frame.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRemoveItem() {
        return get("entity.glow_item_frame.remove_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRotateItem() {
        return get("entity.glow_item_frame.rotate_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowSquidAmbient() {
        return get("entity.glow_squid.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowSquidDeath() {
        return get("entity.glow_squid.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowSquidHurt() {
        return get("entity.glow_squid.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGlowSquidSquirt() {
        return get("entity.glow_squid.squirt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatAmbient() {
        return get("entity.goat.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatDeath() {
        return get("entity.goat.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatEat() {
        return get("entity.goat.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatHornBreak() {
        return get("entity.goat.horn_break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatHurt() {
        return get("entity.goat.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatLongJump() {
        return get("entity.goat.long_jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatMilk() {
        return get("entity.goat.milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatPrepareRam() {
        return get("entity.goat.prepare_ram");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatRamImpact() {
        return get("entity.goat.ram_impact");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingAmbient() {
        return get("entity.goat.screaming.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingDeath() {
        return get("entity.goat.screaming.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingEat() {
        return get("entity.goat.screaming.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingHornBreak() {
        return get("entity.goat.screaming.horn_break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingHurt() {
        return get("entity.goat.screaming.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingLongJump() {
        return get("entity.goat.screaming.long_jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingMilk() {
        return get("entity.goat.screaming.milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingPrepareRam() {
        return get("entity.goat.screaming.prepare_ram");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatScreamingRamImpact() {
        return get("entity.goat.screaming.ram_impact");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGoatStep() {
        return get("entity.goat.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianAmbient() {
        return get("entity.guardian.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand() {
        return get("entity.guardian.ambient_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianAttack() {
        return get("entity.guardian.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianDeath() {
        return get("entity.guardian.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand() {
        return get("entity.guardian.death_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianFlop() {
        return get("entity.guardian.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianHurt() {
        return get("entity.guardian.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand() {
        return get("entity.guardian.hurt_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinAmbient() {
        return get("entity.hoglin.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinAngry() {
        return get("entity.hoglin.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinAttack() {
        return get("entity.hoglin.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinConvertedToZombified() {
        return get("entity.hoglin.converted_to_zombified");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinDeath() {
        return get("entity.hoglin.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinHurt() {
        return get("entity.hoglin.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinRetreat() {
        return get("entity.hoglin.retreat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHoglinStep() {
        return get("entity.hoglin.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseAmbient() {
        return get("entity.horse.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseAngry() {
        return get("entity.horse.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseArmor() {
        return get("entity.horse.armor");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseBreathe() {
        return get("entity.horse.breathe");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseDeath() {
        return get("entity.horse.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseEat() {
        return get("entity.horse.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseGallop() {
        return get("entity.horse.gallop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseHurt() {
        return get("entity.horse.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseJump() {
        return get("entity.horse.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseLand() {
        return get("entity.horse.land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseSaddle() {
        return get("entity.horse.saddle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseStep() {
        return get("entity.horse.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHorseStepWood() {
        return get("entity.horse.step_wood");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileBigFall() {
        return get("entity.hostile.big_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileDeath() {
        return get("entity.hostile.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileHurt() {
        return get("entity.hostile.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileSmallFall() {
        return get("entity.hostile.small_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileSplash() {
        return get("entity.hostile.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHostileSwim() {
        return get("entity.hostile.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHuskAmbient() {
        return get("entity.husk.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHuskConvertedToZombie() {
        return get("entity.husk.converted_to_zombie");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHuskDeath() {
        return get("entity.husk.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHuskHurt() {
        return get("entity.husk.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityHuskStep() {
        return get("entity.husk.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerAmbient() {
        return get("entity.illusioner.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerCastSpell() {
        return get("entity.illusioner.cast_spell");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerDeath() {
        return get("entity.illusioner.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerHurt() {
        return get("entity.illusioner.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerMirrorMove() {
        return get("entity.illusioner.mirror_move");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareBlindness() {
        return get("entity.illusioner.prepare_blindness");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareMirror() {
        return get("entity.illusioner.prepare_mirror");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemAttack() {
        return get("entity.iron_golem.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemDamage() {
        return get("entity.iron_golem.damage");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemDeath() {
        return get("entity.iron_golem.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemHurt() {
        return get("entity.iron_golem.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemRepair() {
        return get("entity.iron_golem.repair");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityIronGolemStep() {
        return get("entity.iron_golem.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemBreak() {
        return get("entity.item.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemPickup() {
        return get("entity.item.pickup");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemFrameAddItem() {
        return get("entity.item_frame.add_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemFrameBreak() {
        return get("entity.item_frame.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemFramePlace() {
        return get("entity.item_frame.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemFrameRemoveItem() {
        return get("entity.item_frame.remove_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityItemFrameRotateItem() {
        return get("entity.item_frame.rotate_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLeashKnotBreak() {
        return get("entity.leash_knot.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLeashKnotPlace() {
        return get("entity.leash_knot.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLightningBoltImpact() {
        return get("entity.lightning_bolt.impact");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLightningBoltThunder() {
        return get("entity.lightning_bolt.thunder");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLingeringPotionThrow() {
        return get("entity.lingering_potion.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaAmbient() {
        return get("entity.llama.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaAngry() {
        return get("entity.llama.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaChest() {
        return get("entity.llama.chest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaDeath() {
        return get("entity.llama.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaEat() {
        return get("entity.llama.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaHurt() {
        return get("entity.llama.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaSpit() {
        return get("entity.llama.spit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaStep() {
        return get("entity.llama.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityLlamaSwag() {
        return get("entity.llama.swag");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeath() {
        return get("entity.magma_cube.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeathSmall() {
        return get("entity.magma_cube.death_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurt() {
        return get("entity.magma_cube.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurtSmall() {
        return get("entity.magma_cube.hurt_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeJump() {
        return get("entity.magma_cube.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquish() {
        return get("entity.magma_cube.squish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquishSmall() {
        return get("entity.magma_cube.squish_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMinecartInside() {
        return get("entity.minecart.inside");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMinecartInsideUnderwater() {
        return get("entity.minecart.inside.underwater");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMinecartRiding() {
        return get("entity.minecart.riding");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMooshroomConvert() {
        return get("entity.mooshroom.convert");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMooshroomEat() {
        return get("entity.mooshroom.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMooshroomMilk() {
        return get("entity.mooshroom.milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMooshroomShear() {
        return get("entity.mooshroom.shear");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMooshroomSuspiciousMilk() {
        return get("entity.mooshroom.suspicious_milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleAmbient() {
        return get("entity.mule.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleAngry() {
        return get("entity.mule.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleChest() {
        return get("entity.mule.chest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleDeath() {
        return get("entity.mule.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleEat() {
        return get("entity.mule.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleHurt() {
        return get("entity.mule.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityMuleJump() {
        return get("entity.mule.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityOcelotAmbient() {
        return get("entity.ocelot.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityOcelotDeath() {
        return get("entity.ocelot.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityOcelotHurt() {
        return get("entity.ocelot.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPaintingBreak() {
        return get("entity.painting.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPaintingPlace() {
        return get("entity.painting.place");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaAggressiveAmbient() {
        return get("entity.panda.aggressive_ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaAmbient() {
        return get("entity.panda.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaBite() {
        return get("entity.panda.bite");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaCantBreed() {
        return get("entity.panda.cant_breed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaDeath() {
        return get("entity.panda.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaEat() {
        return get("entity.panda.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaHurt() {
        return get("entity.panda.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaPreSneeze() {
        return get("entity.panda.pre_sneeze");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaSneeze() {
        return get("entity.panda.sneeze");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaStep() {
        return get("entity.panda.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPandaWorriedAmbient() {
        return get("entity.panda.worried_ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotAmbient() {
        return get("entity.parrot.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotDeath() {
        return get("entity.parrot.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotEat() {
        return get("entity.parrot.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotFly() {
        return get("entity.parrot.fly");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotHurt() {
        return get("entity.parrot.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze() {
        return get("entity.parrot.imitate.blaze");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateBogged() {
        return get("entity.parrot.imitate.bogged");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateBreeze() {
        return get("entity.parrot.imitate.breeze");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper() {
        return get("entity.parrot.imitate.creeper");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned() {
        return get("entity.parrot.imitate.drowned");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian() {
        return get("entity.parrot.imitate.elder_guardian");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon() {
        return get("entity.parrot.imitate.ender_dragon");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite() {
        return get("entity.parrot.imitate.endermite");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker() {
        return get("entity.parrot.imitate.evoker");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast() {
        return get("entity.parrot.imitate.ghast");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian() {
        return get("entity.parrot.imitate.guardian");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateHoglin() {
        return get("entity.parrot.imitate.hoglin");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk() {
        return get("entity.parrot.imitate.husk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner() {
        return get("entity.parrot.imitate.illusioner");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube() {
        return get("entity.parrot.imitate.magma_cube");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom() {
        return get("entity.parrot.imitate.phantom");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglin() {
        return get("entity.parrot.imitate.piglin");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglinBrute() {
        return get("entity.parrot.imitate.piglin_brute");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitatePillager() {
        return get("entity.parrot.imitate.pillager");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateRavager() {
        return get("entity.parrot.imitate.ravager");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateShulker() {
        return get("entity.parrot.imitate.shulker");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateSilverfish() {
        return get("entity.parrot.imitate.silverfish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateSkeleton() {
        return get("entity.parrot.imitate.skeleton");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateSlime() {
        return get("entity.parrot.imitate.slime");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateSpider() {
        return get("entity.parrot.imitate.spider");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateStray() {
        return get("entity.parrot.imitate.stray");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateVex() {
        return get("entity.parrot.imitate.vex");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateVindicator() {
        return get("entity.parrot.imitate.vindicator");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateWarden() {
        return get("entity.parrot.imitate.warden");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateWitch() {
        return get("entity.parrot.imitate.witch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateWither() {
        return get("entity.parrot.imitate.wither");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateWitherSkeleton() {
        return get("entity.parrot.imitate.wither_skeleton");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateZoglin() {
        return get("entity.parrot.imitate.zoglin");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombie() {
        return get("entity.parrot.imitate.zombie");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieVillager() {
        return get("entity.parrot.imitate.zombie_villager");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityParrotStep() {
        return get("entity.parrot.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomAmbient() {
        return get("entity.phantom.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomBite() {
        return get("entity.phantom.bite");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomDeath() {
        return get("entity.phantom.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomFlap() {
        return get("entity.phantom.flap");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomHurt() {
        return get("entity.phantom.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPhantomSwoop() {
        return get("entity.phantom.swoop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPigAmbient() {
        return get("entity.pig.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPigDeath() {
        return get("entity.pig.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPigHurt() {
        return get("entity.pig.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPigSaddle() {
        return get("entity.pig.saddle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPigStep() {
        return get("entity.pig.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinAdmiringItem() {
        return get("entity.piglin.admiring_item");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinAmbient() {
        return get("entity.piglin.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinAngry() {
        return get("entity.piglin.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinCelebrate() {
        return get("entity.piglin.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinConvertedToZombified() {
        return get("entity.piglin.converted_to_zombified");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinDeath() {
        return get("entity.piglin.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinHurt() {
        return get("entity.piglin.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinJealous() {
        return get("entity.piglin.jealous");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinRetreat() {
        return get("entity.piglin.retreat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinStep() {
        return get("entity.piglin.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteAmbient() {
        return get("entity.piglin_brute.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteAngry() {
        return get("entity.piglin_brute.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteConvertedToZombified() {
        return get("entity.piglin_brute.converted_to_zombified");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteDeath() {
        return get("entity.piglin_brute.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteHurt() {
        return get("entity.piglin_brute.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPiglinBruteStep() {
        return get("entity.piglin_brute.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPillagerAmbient() {
        return get("entity.pillager.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPillagerCelebrate() {
        return get("entity.pillager.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPillagerDeath() {
        return get("entity.pillager.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPillagerHurt() {
        return get("entity.pillager.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackCrit() {
        return get("entity.player.attack.crit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackKnockback() {
        return get("entity.player.attack.knockback");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackNodamage() {
        return get("entity.player.attack.nodamage");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackStrong() {
        return get("entity.player.attack.strong");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackSweep() {
        return get("entity.player.attack.sweep");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerAttackWeak() {
        return get("entity.player.attack.weak");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerBigFall() {
        return get("entity.player.big_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerBreath() {
        return get("entity.player.breath");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerBurp() {
        return get("entity.player.burp");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerDeath() {
        return get("entity.player.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerHurt() {
        return get("entity.player.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerHurtDrown() {
        return get("entity.player.hurt_drown");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerHurtFreeze() {
        return get("entity.player.hurt_freeze");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire() {
        return get("entity.player.hurt_on_fire");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerHurtSweetBerryBush() {
        return get("entity.player.hurt_sweet_berry_bush");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerLevelup() {
        return get("entity.player.levelup");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall() {
        return get("entity.player.small_fall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerSplash() {
        return get("entity.player.splash");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerSplashHighSpeed() {
        return get("entity.player.splash.high_speed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerSwim() {
        return get("entity.player.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPlayerTeleport() {
        return get("entity.player.teleport");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearAmbient() {
        return get("entity.polar_bear.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearAmbientBaby() {
        return get("entity.polar_bear.ambient_baby");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearDeath() {
        return get("entity.polar_bear.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearHurt() {
        return get("entity.polar_bear.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearStep() {
        return get("entity.polar_bear.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPolarBearWarning() {
        return get("entity.polar_bear.warning");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishAmbient() {
        return get("entity.puffer_fish.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishBlowOut() {
        return get("entity.puffer_fish.blow_out");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishBlowUp() {
        return get("entity.puffer_fish.blow_up");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishDeath() {
        return get("entity.puffer_fish.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishFlop() {
        return get("entity.puffer_fish.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishHurt() {
        return get("entity.puffer_fish.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityPufferFishSting() {
        return get("entity.puffer_fish.sting");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRabbitAmbient() {
        return get("entity.rabbit.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRabbitAttack() {
        return get("entity.rabbit.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRabbitDeath() {
        return get("entity.rabbit.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRabbitHurt() {
        return get("entity.rabbit.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRabbitJump() {
        return get("entity.rabbit.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerAmbient() {
        return get("entity.ravager.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerAttack() {
        return get("entity.ravager.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerCelebrate() {
        return get("entity.ravager.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerDeath() {
        return get("entity.ravager.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerHurt() {
        return get("entity.ravager.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerRoar() {
        return get("entity.ravager.roar");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerStep() {
        return get("entity.ravager.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityRavagerStunned() {
        return get("entity.ravager.stunned");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySalmonAmbient() {
        return get("entity.salmon.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySalmonDeath() {
        return get("entity.salmon.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySalmonFlop() {
        return get("entity.salmon.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySalmonHurt() {
        return get("entity.salmon.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySheepAmbient() {
        return get("entity.sheep.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySheepDeath() {
        return get("entity.sheep.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySheepHurt() {
        return get("entity.sheep.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySheepShear() {
        return get("entity.sheep.shear");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySheepStep() {
        return get("entity.sheep.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerAmbient() {
        return get("entity.shulker.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerClose() {
        return get("entity.shulker.close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerDeath() {
        return get("entity.shulker.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerHurt() {
        return get("entity.shulker.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerHurtClosed() {
        return get("entity.shulker.hurt_closed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerOpen() {
        return get("entity.shulker.open");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerShoot() {
        return get("entity.shulker.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerTeleport() {
        return get("entity.shulker.teleport");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerBulletHit() {
        return get("entity.shulker_bullet.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityShulkerBulletHurt() {
        return get("entity.shulker_bullet.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySilverfishAmbient() {
        return get("entity.silverfish.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySilverfishDeath() {
        return get("entity.silverfish.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySilverfishHurt() {
        return get("entity.silverfish.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySilverfishStep() {
        return get("entity.silverfish.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonAmbient() {
        return get("entity.skeleton.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonConvertedToStray() {
        return get("entity.skeleton.converted_to_stray");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonDeath() {
        return get("entity.skeleton.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHurt() {
        return get("entity.skeleton.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonShoot() {
        return get("entity.skeleton.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonStep() {
        return get("entity.skeleton.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbient() {
        return get("entity.skeleton_horse.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbientWater() {
        return get("entity.skeleton_horse.ambient_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseDeath() {
        return get("entity.skeleton_horse.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseGallopWater() {
        return get("entity.skeleton_horse.gallop_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseHurt() {
        return get("entity.skeleton_horse.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseJumpWater() {
        return get("entity.skeleton_horse.jump_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseStepWater() {
        return get("entity.skeleton_horse.step_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySkeletonHorseSwim() {
        return get("entity.skeleton_horse.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeAttack() {
        return get("entity.slime.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeDeath() {
        return get("entity.slime.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeDeathSmall() {
        return get("entity.slime.death_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeHurt() {
        return get("entity.slime.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeHurtSmall() {
        return get("entity.slime.hurt_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeJump() {
        return get("entity.slime.jump");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeJumpSmall() {
        return get("entity.slime.jump_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeSquish() {
        return get("entity.slime.squish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySlimeSquishSmall() {
        return get("entity.slime.squish_small");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferDeath() {
        return get("entity.sniffer.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferDigging() {
        return get("entity.sniffer.digging");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferDiggingStop() {
        return get("entity.sniffer.digging_stop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferDropSeed() {
        return get("entity.sniffer.drop_seed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferEat() {
        return get("entity.sniffer.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferHappy() {
        return get("entity.sniffer.happy");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferHurt() {
        return get("entity.sniffer.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferIdle() {
        return get("entity.sniffer.idle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferScenting() {
        return get("entity.sniffer.scenting");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferSearching() {
        return get("entity.sniffer.searching");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferSniffing() {
        return get("entity.sniffer.sniffing");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnifferStep() {
        return get("entity.sniffer.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient() {
        return get("entity.snow_golem.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath() {
        return get("entity.snow_golem.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt() {
        return get("entity.snow_golem.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowGolemShear() {
        return get("entity.snow_golem.shear");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowGolemShoot() {
        return get("entity.snow_golem.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySnowballThrow() {
        return get("entity.snowball.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySpiderAmbient() {
        return get("entity.spider.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySpiderDeath() {
        return get("entity.spider.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySpiderHurt() {
        return get("entity.spider.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySpiderStep() {
        return get("entity.spider.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySplashPotionBreak() {
        return get("entity.splash_potion.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySplashPotionThrow() {
        return get("entity.splash_potion.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySquidAmbient() {
        return get("entity.squid.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySquidDeath() {
        return get("entity.squid.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySquidHurt() {
        return get("entity.squid.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entitySquidSquirt() {
        return get("entity.squid.squirt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStrayAmbient() {
        return get("entity.stray.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStrayDeath() {
        return get("entity.stray.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStrayHurt() {
        return get("entity.stray.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStrayStep() {
        return get("entity.stray.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderAmbient() {
        return get("entity.strider.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderDeath() {
        return get("entity.strider.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderEat() {
        return get("entity.strider.eat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderHappy() {
        return get("entity.strider.happy");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderHurt() {
        return get("entity.strider.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderRetreat() {
        return get("entity.strider.retreat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderSaddle() {
        return get("entity.strider.saddle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderStep() {
        return get("entity.strider.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityStriderStepLava() {
        return get("entity.strider.step_lava");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTadpoleDeath() {
        return get("entity.tadpole.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTadpoleFlop() {
        return get("entity.tadpole.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTadpoleGrowUp() {
        return get("entity.tadpole.grow_up");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTadpoleHurt() {
        return get("entity.tadpole.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTntPrimed() {
        return get("entity.tnt.primed");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTropicalFishAmbient() {
        return get("entity.tropical_fish.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTropicalFishDeath() {
        return get("entity.tropical_fish.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTropicalFishFlop() {
        return get("entity.tropical_fish.flop");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTropicalFishHurt() {
        return get("entity.tropical_fish.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleAmbientLand() {
        return get("entity.turtle.ambient_land");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleDeath() {
        return get("entity.turtle.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleDeathBaby() {
        return get("entity.turtle.death_baby");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleEggBreak() {
        return get("entity.turtle.egg_break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleEggCrack() {
        return get("entity.turtle.egg_crack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleEggHatch() {
        return get("entity.turtle.egg_hatch");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleHurt() {
        return get("entity.turtle.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleHurtBaby() {
        return get("entity.turtle.hurt_baby");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleLayEgg() {
        return get("entity.turtle.lay_egg");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleShamble() {
        return get("entity.turtle.shamble");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleShambleBaby() {
        return get("entity.turtle.shamble_baby");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityTurtleSwim() {
        return get("entity.turtle.swim");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVexAmbient() {
        return get("entity.vex.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVexCharge() {
        return get("entity.vex.charge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVexDeath() {
        return get("entity.vex.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVexHurt() {
        return get("entity.vex.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerAmbient() {
        return get("entity.villager.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerCelebrate() {
        return get("entity.villager.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerDeath() {
        return get("entity.villager.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerHurt() {
        return get("entity.villager.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerNo() {
        return get("entity.villager.no");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerTrade() {
        return get("entity.villager.trade");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkArmorer() {
        return get("entity.villager.work_armorer");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkButcher() {
        return get("entity.villager.work_butcher");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkCartographer() {
        return get("entity.villager.work_cartographer");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkCleric() {
        return get("entity.villager.work_cleric");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFarmer() {
        return get("entity.villager.work_farmer");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFisherman() {
        return get("entity.villager.work_fisherman");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkFletcher() {
        return get("entity.villager.work_fletcher");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkLeatherworker() {
        return get("entity.villager.work_leatherworker");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkLibrarian() {
        return get("entity.villager.work_librarian");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkMason() {
        return get("entity.villager.work_mason");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkShepherd() {
        return get("entity.villager.work_shepherd");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkToolsmith() {
        return get("entity.villager.work_toolsmith");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerWorkWeaponsmith() {
        return get("entity.villager.work_weaponsmith");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVillagerYes() {
        return get("entity.villager.yes");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVindicatorAmbient() {
        return get("entity.vindicator.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVindicatorCelebrate() {
        return get("entity.vindicator.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVindicatorDeath() {
        return get("entity.vindicator.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityVindicatorHurt() {
        return get("entity.vindicator.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderAmbient() {
        return get("entity.wandering_trader.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDeath() {
        return get("entity.wandering_trader.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDisappeared() {
        return get("entity.wandering_trader.disappeared");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkMilk() {
        return get("entity.wandering_trader.drink_milk");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkPotion() {
        return get("entity.wandering_trader.drink_potion");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderHurt() {
        return get("entity.wandering_trader.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderNo() {
        return get("entity.wandering_trader.no");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderReappeared() {
        return get("entity.wandering_trader.reappeared");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderTrade() {
        return get("entity.wandering_trader.trade");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWanderingTraderYes() {
        return get("entity.wandering_trader.yes");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenAgitated() {
        return get("entity.warden.agitated");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenAmbient() {
        return get("entity.warden.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenAngry() {
        return get("entity.warden.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenAttackImpact() {
        return get("entity.warden.attack_impact");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenDeath() {
        return get("entity.warden.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenDig() {
        return get("entity.warden.dig");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenEmerge() {
        return get("entity.warden.emerge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenHeartbeat() {
        return get("entity.warden.heartbeat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenHurt() {
        return get("entity.warden.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenListening() {
        return get("entity.warden.listening");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenListeningAngry() {
        return get("entity.warden.listening_angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenNearbyClose() {
        return get("entity.warden.nearby_close");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenNearbyCloser() {
        return get("entity.warden.nearby_closer");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenNearbyClosest() {
        return get("entity.warden.nearby_closest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenRoar() {
        return get("entity.warden.roar");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenSniff() {
        return get("entity.warden.sniff");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenSonicBoom() {
        return get("entity.warden.sonic_boom");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenSonicCharge() {
        return get("entity.warden.sonic_charge");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenStep() {
        return get("entity.warden.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWardenTendrilClicks() {
        return get("entity.warden.tendril_clicks");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWindChargeThrow() {
        return get("entity.wind_charge.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWindChargeWindBurst() {
        return get("entity.wind_charge.wind_burst");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchAmbient() {
        return get("entity.witch.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchCelebrate() {
        return get("entity.witch.celebrate");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchDeath() {
        return get("entity.witch.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchDrink() {
        return get("entity.witch.drink");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchHurt() {
        return get("entity.witch.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitchThrow() {
        return get("entity.witch.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherAmbient() {
        return get("entity.wither.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherBreakBlock() {
        return get("entity.wither.break_block");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherDeath() {
        return get("entity.wither.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherHurt() {
        return get("entity.wither.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherShoot() {
        return get("entity.wither.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherSpawn() {
        return get("entity.wither.spawn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonAmbient() {
        return get("entity.wither_skeleton.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonDeath() {
        return get("entity.wither_skeleton.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonHurt() {
        return get("entity.wither_skeleton.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWitherSkeletonStep() {
        return get("entity.wither_skeleton.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfAmbient() {
        return get("entity.wolf.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfDeath() {
        return get("entity.wolf.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfGrowl() {
        return get("entity.wolf.growl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfHowl() {
        return get("entity.wolf.howl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfHurt() {
        return get("entity.wolf.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfPant() {
        return get("entity.wolf.pant");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfShake() {
        return get("entity.wolf.shake");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfStep() {
        return get("entity.wolf.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityWolfWhine() {
        return get("entity.wolf.whine");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinAmbient() {
        return get("entity.zoglin.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinAngry() {
        return get("entity.zoglin.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinAttack() {
        return get("entity.zoglin.attack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinDeath() {
        return get("entity.zoglin.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinHurt() {
        return get("entity.zoglin.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZoglinStep() {
        return get("entity.zoglin.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieAmbient() {
        return get("entity.zombie.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieAttackIronDoor() {
        return get("entity.zombie.attack_iron_door");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieAttackWoodenDoor() {
        return get("entity.zombie.attack_wooden_door");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieBreakWoodenDoor() {
        return get("entity.zombie.break_wooden_door");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieConvertedToDrowned() {
        return get("entity.zombie.converted_to_drowned");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieDeath() {
        return get("entity.zombie.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieDestroyEgg() {
        return get("entity.zombie.destroy_egg");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieHurt() {
        return get("entity.zombie.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieInfect() {
        return get("entity.zombie.infect");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieStep() {
        return get("entity.zombie.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient() {
        return get("entity.zombie_horse.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath() {
        return get("entity.zombie_horse.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt() {
        return get("entity.zombie_horse.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient() {
        return get("entity.zombie_villager.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerConverted() {
        return get("entity.zombie_villager.converted");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerCure() {
        return get("entity.zombie_villager.cure");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath() {
        return get("entity.zombie_villager.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt() {
        return get("entity.zombie_villager.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep() {
        return get("entity.zombie_villager.step");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAmbient() {
        return get("entity.zombified_piglin.ambient");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAngry() {
        return get("entity.zombified_piglin.angry");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinDeath() {
        return get("entity.zombified_piglin.death");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinHurt() {
        return get("entity.zombified_piglin.hurt");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> eventMobEffectBadOmen() {
        return get("event.mob_effect.bad_omen");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> eventMobEffectRaidOmen() {
        return get("event.mob_effect.raid_omen");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> eventMobEffectTrialOmen() {
        return get("event.mob_effect.trial_omen");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> eventRaidHorn() {
        return get("event.raid.horn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
        return get("intentionally_empty");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipChain() {
        return get("item.armor.equip_chain");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond() {
        return get("item.armor.equip_diamond");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra() {
        return get("item.armor.equip_elytra");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric() {
        return get("item.armor.equip_generic");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipGold() {
        return get("item.armor.equip_gold");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipIron() {
        return get("item.armor.equip_iron");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather() {
        return get("item.armor.equip_leather");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite() {
        return get("item.armor.equip_netherite");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle() {
        return get("item.armor.equip_turtle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorEquipWolf() {
        return get("item.armor.equip_wolf");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemArmorUnequipWolf() {
        return get("item.armor.unequip_wolf");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemAxeScrape() {
        return get("item.axe.scrape");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemAxeStrip() {
        return get("item.axe.strip");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemAxeWaxOff() {
        return get("item.axe.wax_off");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBoneMealUse() {
        return get("item.bone_meal.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBookPageTurn() {
        return get("item.book.page_turn");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBookPut() {
        return get("item.book.put");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBottleEmpty() {
        return get("item.bottle.empty");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBottleFill() {
        return get("item.bottle.fill");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath() {
        return get("item.bottle.fill_dragonbreath");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGeneric() {
        return get("item.brush.brushing.generic");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravel() {
        return get("item.brush.brushing.gravel");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravelComplete() {
        return get("item.brush.brushing.gravel.complete");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBrushBrushingSand() {
        return get("item.brush.brushing.sand");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBrushBrushingSandComplete() {
        return get("item.brush.brushing.sand.complete");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmpty() {
        return get("item.bucket.empty");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmptyAxolotl() {
        return get("item.bucket.empty_axolotl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish() {
        return get("item.bucket.empty_fish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava() {
        return get("item.bucket.empty_lava");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmptyPowderSnow() {
        return get("item.bucket.empty_powder_snow");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketEmptyTadpole() {
        return get("item.bucket.empty_tadpole");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFill() {
        return get("item.bucket.fill");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl() {
        return get("item.bucket.fill_axolotl");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFillFish() {
        return get("item.bucket.fill_fish");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFillLava() {
        return get("item.bucket.fill_lava");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow() {
        return get("item.bucket.fill_powder_snow");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBucketFillTadpole() {
        return get("item.bucket.fill_tadpole");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBundleDropContents() {
        return get("item.bundle.drop_contents");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBundleInsert() {
        return get("item.bundle.insert");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemBundleRemoveOne() {
        return get("item.bundle.remove_one");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemChorusFruitTeleport() {
        return get("item.chorus_fruit.teleport");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCropPlant() {
        return get("item.crop.plant");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowHit() {
        return get("item.crossbow.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingEnd() {
        return get("item.crossbow.loading_end");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingMiddle() {
        return get("item.crossbow.loading_middle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingStart() {
        return get("item.crossbow.loading_start");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge1() {
        return get("item.crossbow.quick_charge_1");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge2() {
        return get("item.crossbow.quick_charge_2");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge3() {
        return get("item.crossbow.quick_charge_3");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemCrossbowShoot() {
        return get("item.crossbow.shoot");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemDyeUse() {
        return get("item.dye.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemElytraFlying() {
        return get("item.elytra.flying");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemFirechargeUse() {
        return get("item.firecharge.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse() {
        return get("item.flintandsteel.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGlowInkSacUse() {
        return get("item.glow_ink_sac.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornPlay() {
        return get("item.goat_horn.play");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound0() {
        return get("item.goat_horn.sound.0");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound1() {
        return get("item.goat_horn.sound.1");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound2() {
        return get("item.goat_horn.sound.2");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound3() {
        return get("item.goat_horn.sound.3");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound4() {
        return get("item.goat_horn.sound.4");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound5() {
        return get("item.goat_horn.sound.5");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound6() {
        return get("item.goat_horn.sound.6");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemGoatHornSound7() {
        return get("item.goat_horn.sound.7");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemHoeTill() {
        return get("item.hoe.till");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink() {
        return get("item.honey_bottle.drink");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemHoneycombWaxOn() {
        return get("item.honeycomb.wax_on");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemInkSacUse() {
        return get("item.ink_sac.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock() {
        return get("item.lodestone_compass.lock");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemMaceSmashAir() {
        return get("item.mace.smash_air");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemMaceSmashGround() {
        return get("item.mace.smash_ground");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemMaceSmashGroundHeavy() {
        return get("item.mace.smash_ground_heavy");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemNetherWartPlant() {
        return get("item.nether_wart.plant");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose() {
        return get("item.ominous_bottle.dispose");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemShieldBlock() {
        return get("item.shield.block");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemShieldBreak() {
        return get("item.shield.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemShovelFlatten() {
        return get("item.shovel.flatten");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemSpyglassStopUsing() {
        return get("item.spyglass.stop_using");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemSpyglassUse() {
        return get("item.spyglass.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTotemUse() {
        return get("item.totem.use");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentHit() {
        return get("item.trident.hit");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentHitGround() {
        return get("item.trident.hit_ground");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentReturn() {
        return get("item.trident.return");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentRiptide1() {
        return get("item.trident.riptide_1");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentRiptide2() {
        return get("item.trident.riptide_2");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentRiptide3() {
        return get("item.trident.riptide_3");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentThrow() {
        return get("item.trident.throw");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemTridentThunder() {
        return get("item.trident.thunder");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemWolfArmorBreak() {
        return get("item.wolf_armor.break");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemWolfArmorCrack() {
        return get("item.wolf_armor.crack");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemWolfArmorDamage() {
        return get("item.wolf_armor.damage");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> itemWolfArmorRepair() {
        return get("item.wolf_armor.repair");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicCreative() {
        return get("music.creative");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicCredits() {
        return get("music.credits");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDragon() {
        return get("music.dragon");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicEnd() {
        return get("music.end");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicGame() {
        return get("music.game");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicMenu() {
        return get("music.menu");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicNetherBasaltDeltas() {
        return get("music.nether.basalt_deltas");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicNetherCrimsonForest() {
        return get("music.nether.crimson_forest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicNetherNetherWastes() {
        return get("music.nether.nether_wastes");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicNetherSoulSandValley() {
        return get("music.nether.soul_sand_valley");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicNetherWarpedForest() {
        return get("music.nether.warped_forest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldBadlands() {
        return get("music.overworld.badlands");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldBambooJungle() {
        return get("music.overworld.bamboo_jungle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldCherryGrove() {
        return get("music.overworld.cherry_grove");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldDeepDark() {
        return get("music.overworld.deep_dark");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldDesert() {
        return get("music.overworld.desert");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldDripstoneCaves() {
        return get("music.overworld.dripstone_caves");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldFlowerForest() {
        return get("music.overworld.flower_forest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldForest() {
        return get("music.overworld.forest");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldFrozenPeaks() {
        return get("music.overworld.frozen_peaks");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldGrove() {
        return get("music.overworld.grove");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldJaggedPeaks() {
        return get("music.overworld.jagged_peaks");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldJungle() {
        return get("music.overworld.jungle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldLushCaves() {
        return get("music.overworld.lush_caves");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldMeadow() {
        return get("music.overworld.meadow");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldOldGrowthTaiga() {
        return get("music.overworld.old_growth_taiga");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldSnowySlopes() {
        return get("music.overworld.snowy_slopes");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldSparseJungle() {
        return get("music.overworld.sparse_jungle");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldStonyPeaks() {
        return get("music.overworld.stony_peaks");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicOverworldSwamp() {
        return get("music.overworld.swamp");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicUnderWater() {
        return get("music.under_water");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDisc11() {
        return get("music_disc.11");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDisc13() {
        return get("music_disc.13");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDisc5() {
        return get("music_disc.5");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscBlocks() {
        return get("music_disc.blocks");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscCat() {
        return get("music_disc.cat");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscChirp() {
        return get("music_disc.chirp");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscCreator() {
        return get("music_disc.creator");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscCreatorMusicBox() {
        return get("music_disc.creator_music_box");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscFar() {
        return get("music_disc.far");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscMall() {
        return get("music_disc.mall");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscMellohi() {
        return get("music_disc.mellohi");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscOtherside() {
        return get("music_disc.otherside");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscPigstep() {
        return get("music_disc.pigstep");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscPrecipice() {
        return get("music_disc.precipice");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscRelic() {
        return get("music_disc.relic");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscStal() {
        return get("music_disc.stal");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscStrad() {
        return get("music_disc.strad");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscWait() {
        return get("music_disc.wait");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> musicDiscWard() {
        return get("music_disc.ward");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> particleSoulEscape() {
        return get("particle.soul_escape");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiButtonClick() {
        return get("ui.button.click");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiCartographyTableTakeResult() {
        return get("ui.cartography_table.take_result");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiLoomSelectPattern() {
        return get("ui.loom.select_pattern");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiLoomTakeResult() {
        return get("ui.loom.take_result");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiStonecutterSelectRecipe() {
        return get("ui.stonecutter.select_recipe");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiStonecutterTakeResult() {
        return get("ui.stonecutter.take_result");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete() {
        return get("ui.toast.challenge_complete");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiToastIn() {
        return get("ui.toast.in");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> uiToastOut() {
        return get("ui.toast.out");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> weatherRain() {
        return get("weather.rain");
    }

    @Override
    public @NotNull Feature.Identity<SoundBase> weatherRainAbove() {
        return get("weather.rain.above");
    }

    private @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.SOUND, Location.of("minecraft", id));
    }

}
