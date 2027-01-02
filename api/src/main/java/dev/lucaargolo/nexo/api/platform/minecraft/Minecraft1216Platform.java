package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1216Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1215Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft1215Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1215Platform.BiomeTags biomeTags();

    @NotNull Minecraft1215Platform.StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull SoundChannels soundChannels();

    @NotNull Minecraft1215Platform.BiomeColors biomeColors();

    @NotNull Minecraft1160Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1180Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1215Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> driedGhast();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1215Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackHarness();

        @NotNull Feature.Identity<ItemBase> blueHarness();

        @NotNull Feature.Identity<ItemBase> brownHarness();

        @NotNull Feature.Identity<ItemBase> cyanHarness();

        @NotNull Feature.Identity<ItemBase> driedGhast();

        @NotNull Feature.Identity<ItemBase> grayHarness();

        @NotNull Feature.Identity<ItemBase> greenHarness();

        @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg();

        @NotNull Feature.Identity<ItemBase> lightBlueHarness();

        @NotNull Feature.Identity<ItemBase> lightGrayHarness();

        @NotNull Feature.Identity<ItemBase> limeHarness();

        @NotNull Feature.Identity<ItemBase> magentaHarness();

        @NotNull Feature.Identity<ItemBase> musicDiscTears();

        @NotNull Feature.Identity<ItemBase> orangeHarness();

        @NotNull Feature.Identity<ItemBase> pinkHarness();

        @NotNull Feature.Identity<ItemBase> purpleHarness();

        @NotNull Feature.Identity<ItemBase> redHarness();

        @NotNull Feature.Identity<ItemBase> whiteHarness();

        @NotNull Feature.Identity<ItemBase> yellowHarness();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1215Platform.Entities {

        @NotNull Feature.Identity<EntityBase> happyGhast();

    }

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasAdditions();

        @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasLoop();

        @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasMood();

        @NotNull Feature.Identity<SoundBase> ambientCave();

        @NotNull Feature.Identity<SoundBase> ambientCrimsonForestAdditions();

        @NotNull Feature.Identity<SoundBase> ambientCrimsonForestLoop();

        @NotNull Feature.Identity<SoundBase> ambientCrimsonForestMood();

        @NotNull Feature.Identity<SoundBase> ambientNetherWastesAdditions();

        @NotNull Feature.Identity<SoundBase> ambientNetherWastesLoop();

        @NotNull Feature.Identity<SoundBase> ambientNetherWastesMood();

        @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyAdditions();

        @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyLoop();

        @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyMood();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterEnter();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterExit();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoop();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditions();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsRare();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsUltraRare();

        @NotNull Feature.Identity<SoundBase> ambientWarpedForestAdditions();

        @NotNull Feature.Identity<SoundBase> ambientWarpedForestLoop();

        @NotNull Feature.Identity<SoundBase> ambientWarpedForestMood();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockChime();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockFall();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockHit();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockResonate();

        @NotNull Feature.Identity<SoundBase> blockAmethystBlockStep();

        @NotNull Feature.Identity<SoundBase> blockAmethystClusterBreak();

        @NotNull Feature.Identity<SoundBase> blockAmethystClusterFall();

        @NotNull Feature.Identity<SoundBase> blockAmethystClusterHit();

        @NotNull Feature.Identity<SoundBase> blockAmethystClusterPlace();

        @NotNull Feature.Identity<SoundBase> blockAmethystClusterStep();

        @NotNull Feature.Identity<SoundBase> blockAncientDebrisBreak();

        @NotNull Feature.Identity<SoundBase> blockAncientDebrisFall();

        @NotNull Feature.Identity<SoundBase> blockAncientDebrisHit();

        @NotNull Feature.Identity<SoundBase> blockAncientDebrisPlace();

        @NotNull Feature.Identity<SoundBase> blockAncientDebrisStep();

        @NotNull Feature.Identity<SoundBase> blockAnvilBreak();

        @NotNull Feature.Identity<SoundBase> blockAnvilDestroy();

        @NotNull Feature.Identity<SoundBase> blockAnvilFall();

        @NotNull Feature.Identity<SoundBase> blockAnvilHit();

        @NotNull Feature.Identity<SoundBase> blockAnvilLand();

        @NotNull Feature.Identity<SoundBase> blockAnvilPlace();

        @NotNull Feature.Identity<SoundBase> blockAnvilStep();

        @NotNull Feature.Identity<SoundBase> blockAnvilUse();

        @NotNull Feature.Identity<SoundBase> blockAzaleaBreak();

        @NotNull Feature.Identity<SoundBase> blockAzaleaFall();

        @NotNull Feature.Identity<SoundBase> blockAzaleaHit();

        @NotNull Feature.Identity<SoundBase> blockAzaleaPlace();

        @NotNull Feature.Identity<SoundBase> blockAzaleaStep();

        @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesBreak();

        @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesFall();

        @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesHit();

        @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesPlace();

        @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesStep();

        @NotNull Feature.Identity<SoundBase> blockBambooBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooFall();

        @NotNull Feature.Identity<SoundBase> blockBambooHit();

        @NotNull Feature.Identity<SoundBase> blockBambooPlace();

        @NotNull Feature.Identity<SoundBase> blockBambooStep();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingHit();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingPlace();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodFall();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHit();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodPlace();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodStep();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockBarrelClose();

        @NotNull Feature.Identity<SoundBase> blockBarrelOpen();

        @NotNull Feature.Identity<SoundBase> blockBasaltBreak();

        @NotNull Feature.Identity<SoundBase> blockBasaltFall();

        @NotNull Feature.Identity<SoundBase> blockBasaltHit();

        @NotNull Feature.Identity<SoundBase> blockBasaltPlace();

        @NotNull Feature.Identity<SoundBase> blockBasaltStep();

        @NotNull Feature.Identity<SoundBase> blockBeaconActivate();

        @NotNull Feature.Identity<SoundBase> blockBeaconAmbient();

        @NotNull Feature.Identity<SoundBase> blockBeaconDeactivate();

        @NotNull Feature.Identity<SoundBase> blockBeaconPowerSelect();

        @NotNull Feature.Identity<SoundBase> blockBeehiveDrip();

        @NotNull Feature.Identity<SoundBase> blockBeehiveEnter();

        @NotNull Feature.Identity<SoundBase> blockBeehiveExit();

        @NotNull Feature.Identity<SoundBase> blockBeehiveShear();

        @NotNull Feature.Identity<SoundBase> blockBeehiveWork();

        @NotNull Feature.Identity<SoundBase> blockBellResonate();

        @NotNull Feature.Identity<SoundBase> blockBellUse();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafBreak();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafFall();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafHit();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafPlace();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafStep();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltDown();

        @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltUp();

        @NotNull Feature.Identity<SoundBase> blockBlastfurnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockFall();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockHit();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockStep();

        @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside();

        @NotNull Feature.Identity<SoundBase> blockCactusFlowerBreak();

        @NotNull Feature.Identity<SoundBase> blockCactusFlowerPlace();

        @NotNull Feature.Identity<SoundBase> blockCakeAddCandle();

        @NotNull Feature.Identity<SoundBase> blockCalciteBreak();

        @NotNull Feature.Identity<SoundBase> blockCalciteFall();

        @NotNull Feature.Identity<SoundBase> blockCalciteHit();

        @NotNull Feature.Identity<SoundBase> blockCalcitePlace();

        @NotNull Feature.Identity<SoundBase> blockCalciteStep();

        @NotNull Feature.Identity<SoundBase> blockCampfireCrackle();

        @NotNull Feature.Identity<SoundBase> blockCandleAmbient();

        @NotNull Feature.Identity<SoundBase> blockCandleBreak();

        @NotNull Feature.Identity<SoundBase> blockCandleExtinguish();

        @NotNull Feature.Identity<SoundBase> blockCandleFall();

        @NotNull Feature.Identity<SoundBase> blockCandleHit();

        @NotNull Feature.Identity<SoundBase> blockCandlePlace();

        @NotNull Feature.Identity<SoundBase> blockCandleStep();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesBreak();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesFall();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesHit();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesPickBerries();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesPlace();

        @NotNull Feature.Identity<SoundBase> blockCaveVinesStep();

        @NotNull Feature.Identity<SoundBase> blockChainBreak();

        @NotNull Feature.Identity<SoundBase> blockChainFall();

        @NotNull Feature.Identity<SoundBase> blockChainHit();

        @NotNull Feature.Identity<SoundBase> blockChainPlace();

        @NotNull Feature.Identity<SoundBase> blockChainStep();

        @NotNull Feature.Identity<SoundBase> blockCherryLeavesBreak();

        @NotNull Feature.Identity<SoundBase> blockCherryLeavesFall();

        @NotNull Feature.Identity<SoundBase> blockCherryLeavesHit();

        @NotNull Feature.Identity<SoundBase> blockCherryLeavesPlace();

        @NotNull Feature.Identity<SoundBase> blockCherryLeavesStep();

        @NotNull Feature.Identity<SoundBase> blockCherrySaplingBreak();

        @NotNull Feature.Identity<SoundBase> blockCherrySaplingFall();

        @NotNull Feature.Identity<SoundBase> blockCherrySaplingHit();

        @NotNull Feature.Identity<SoundBase> blockCherrySaplingPlace();

        @NotNull Feature.Identity<SoundBase> blockCherrySaplingStep();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodBreak();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodFall();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHit();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodPlace();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodStep();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockChestClose();

        @NotNull Feature.Identity<SoundBase> blockChestLocked();

        @NotNull Feature.Identity<SoundBase> blockChestOpen();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfBreak();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfFall();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfHit();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsert();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsertEnchanted();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickup();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickupEnchanted();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPlace();

        @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfStep();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> blockCobwebBreak();

        @NotNull Feature.Identity<SoundBase> blockCobwebFall();

        @NotNull Feature.Identity<SoundBase> blockCobwebHit();

        @NotNull Feature.Identity<SoundBase> blockCobwebPlace();

        @NotNull Feature.Identity<SoundBase> blockCobwebStep();

        @NotNull Feature.Identity<SoundBase> blockComparatorClick();

        @NotNull Feature.Identity<SoundBase> blockComposterEmpty();

        @NotNull Feature.Identity<SoundBase> blockComposterFill();

        @NotNull Feature.Identity<SoundBase> blockComposterFillSuccess();

        @NotNull Feature.Identity<SoundBase> blockComposterReady();

        @NotNull Feature.Identity<SoundBase> blockConduitActivate();

        @NotNull Feature.Identity<SoundBase> blockConduitAmbient();

        @NotNull Feature.Identity<SoundBase> blockConduitAmbientShort();

        @NotNull Feature.Identity<SoundBase> blockConduitAttackTarget();

        @NotNull Feature.Identity<SoundBase> blockConduitDeactivate();

        @NotNull Feature.Identity<SoundBase> blockCopperBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperFall();

        @NotNull Feature.Identity<SoundBase> blockCopperHit();

        @NotNull Feature.Identity<SoundBase> blockCopperPlace();

        @NotNull Feature.Identity<SoundBase> blockCopperStep();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbFall();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbHit();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbPlace();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbStep();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOff();

        @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOn();

        @NotNull Feature.Identity<SoundBase> blockCopperDoorClose();

        @NotNull Feature.Identity<SoundBase> blockCopperDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperGrateBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperGrateFall();

        @NotNull Feature.Identity<SoundBase> blockCopperGrateHit();

        @NotNull Feature.Identity<SoundBase> blockCopperGratePlace();

        @NotNull Feature.Identity<SoundBase> blockCopperGrateStep();

        @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockFall();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockHit();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockStep();

        @NotNull Feature.Identity<SoundBase> blockCrafterCraft();

        @NotNull Feature.Identity<SoundBase> blockCrafterFail();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartBreak();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartFall();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartHit();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartHurt();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartIdle();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartPlace();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartSpawn();

        @NotNull Feature.Identity<SoundBase> blockCreakingHeartStep();

        @NotNull Feature.Identity<SoundBase> blockCropBreak();

        @NotNull Feature.Identity<SoundBase> blockDeadbushIdle();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotBreak();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotFall();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotHit();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsert();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsertFail();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotPlace();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotShatter();

        @NotNull Feature.Identity<SoundBase> blockDecoratedPotStep();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBreak();

        @NotNull Feature.Identity<SoundBase> blockDeepslateFall();

        @NotNull Feature.Identity<SoundBase> blockDeepslateHit();

        @NotNull Feature.Identity<SoundBase> blockDeepslatePlace();

        @NotNull Feature.Identity<SoundBase> blockDeepslateStep();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBricksBreak();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBricksFall();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBricksHit();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBricksPlace();

        @NotNull Feature.Identity<SoundBase> blockDeepslateBricksStep();

        @NotNull Feature.Identity<SoundBase> blockDeepslateTilesBreak();

        @NotNull Feature.Identity<SoundBase> blockDeepslateTilesFall();

        @NotNull Feature.Identity<SoundBase> blockDeepslateTilesHit();

        @NotNull Feature.Identity<SoundBase> blockDeepslateTilesPlace();

        @NotNull Feature.Identity<SoundBase> blockDeepslateTilesStep();

        @NotNull Feature.Identity<SoundBase> blockDispenserDispense();

        @NotNull Feature.Identity<SoundBase> blockDispenserFail();

        @NotNull Feature.Identity<SoundBase> blockDispenserLaunch();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbient();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbientWater();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastBreak();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastFall();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastPlace();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastPlaceInWater();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastStep();

        @NotNull Feature.Identity<SoundBase> blockDriedGhastTransition();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockFall();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockHit();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockStep();

        @NotNull Feature.Identity<SoundBase> blockDryGrassAmbient();

        @NotNull Feature.Identity<SoundBase> blockEnchantmentTableUse();

        @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn();

        @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> blockEnderChestClose();

        @NotNull Feature.Identity<SoundBase> blockEnderChestOpen();

        @NotNull Feature.Identity<SoundBase> blockEyeblossomClose();

        @NotNull Feature.Identity<SoundBase> blockEyeblossomCloseLong();

        @NotNull Feature.Identity<SoundBase> blockEyeblossomIdle();

        @NotNull Feature.Identity<SoundBase> blockEyeblossomOpen();

        @NotNull Feature.Identity<SoundBase> blockEyeblossomOpenLong();

        @NotNull Feature.Identity<SoundBase> blockFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockFireAmbient();

        @NotNull Feature.Identity<SoundBase> blockFireExtinguish();

        @NotNull Feature.Identity<SoundBase> blockFireflyBushIdle();

        @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaBreak();

        @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaFall();

        @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaHit();

        @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaPlace();

        @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaStep();

        @NotNull Feature.Identity<SoundBase> blockFroglightBreak();

        @NotNull Feature.Identity<SoundBase> blockFroglightFall();

        @NotNull Feature.Identity<SoundBase> blockFroglightHit();

        @NotNull Feature.Identity<SoundBase> blockFroglightPlace();

        @NotNull Feature.Identity<SoundBase> blockFroglightStep();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnBreak();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnFall();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnHatch();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnHit();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnPlace();

        @NotNull Feature.Identity<SoundBase> blockFrogspawnStep();

        @NotNull Feature.Identity<SoundBase> blockFungusBreak();

        @NotNull Feature.Identity<SoundBase> blockFungusFall();

        @NotNull Feature.Identity<SoundBase> blockFungusHit();

        @NotNull Feature.Identity<SoundBase> blockFungusPlace();

        @NotNull Feature.Identity<SoundBase> blockFungusStep();

        @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneBreak();

        @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneFall();

        @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneHit();

        @NotNull Feature.Identity<SoundBase> blockGildedBlackstonePlace();

        @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneStep();

        @NotNull Feature.Identity<SoundBase> blockGlassBreak();

        @NotNull Feature.Identity<SoundBase> blockGlassFall();

        @NotNull Feature.Identity<SoundBase> blockGlassHit();

        @NotNull Feature.Identity<SoundBase> blockGlassPlace();

        @NotNull Feature.Identity<SoundBase> blockGlassStep();

        @NotNull Feature.Identity<SoundBase> blockGrassBreak();

        @NotNull Feature.Identity<SoundBase> blockGrassFall();

        @NotNull Feature.Identity<SoundBase> blockGrassHit();

        @NotNull Feature.Identity<SoundBase> blockGrassPlace();

        @NotNull Feature.Identity<SoundBase> blockGrassStep();

        @NotNull Feature.Identity<SoundBase> blockGravelBreak();

        @NotNull Feature.Identity<SoundBase> blockGravelFall();

        @NotNull Feature.Identity<SoundBase> blockGravelHit();

        @NotNull Feature.Identity<SoundBase> blockGravelPlace();

        @NotNull Feature.Identity<SoundBase> blockGravelStep();

        @NotNull Feature.Identity<SoundBase> blockGrindstoneUse();

        @NotNull Feature.Identity<SoundBase> blockGrowingPlantCrop();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsBreak();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsFall();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsHit();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsPlace();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsStep();

        @NotNull Feature.Identity<SoundBase> blockHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> blockHangingSignFall();

        @NotNull Feature.Identity<SoundBase> blockHangingSignHit();

        @NotNull Feature.Identity<SoundBase> blockHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> blockHangingSignStep();

        @NotNull Feature.Identity<SoundBase> blockHangingSignWaxedInteractFail();

        @NotNull Feature.Identity<SoundBase> blockHeavyCoreBreak();

        @NotNull Feature.Identity<SoundBase> blockHeavyCoreFall();

        @NotNull Feature.Identity<SoundBase> blockHeavyCoreHit();

        @NotNull Feature.Identity<SoundBase> blockHeavyCorePlace();

        @NotNull Feature.Identity<SoundBase> blockHeavyCoreStep();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockFall();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockHit();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockSlide();

        @NotNull Feature.Identity<SoundBase> blockHoneyBlockStep();

        @NotNull Feature.Identity<SoundBase> blockIronBreak();

        @NotNull Feature.Identity<SoundBase> blockIronFall();

        @NotNull Feature.Identity<SoundBase> blockIronHit();

        @NotNull Feature.Identity<SoundBase> blockIronPlace();

        @NotNull Feature.Identity<SoundBase> blockIronStep();

        @NotNull Feature.Identity<SoundBase> blockIronDoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockLadderBreak();

        @NotNull Feature.Identity<SoundBase> blockLadderFall();

        @NotNull Feature.Identity<SoundBase> blockLadderHit();

        @NotNull Feature.Identity<SoundBase> blockLadderPlace();

        @NotNull Feature.Identity<SoundBase> blockLadderStep();

        @NotNull Feature.Identity<SoundBase> blockLanternBreak();

        @NotNull Feature.Identity<SoundBase> blockLanternFall();

        @NotNull Feature.Identity<SoundBase> blockLanternHit();

        @NotNull Feature.Identity<SoundBase> blockLanternPlace();

        @NotNull Feature.Identity<SoundBase> blockLanternStep();

        @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> blockLavaAmbient();

        @NotNull Feature.Identity<SoundBase> blockLavaExtinguish();

        @NotNull Feature.Identity<SoundBase> blockLavaPop();

        @NotNull Feature.Identity<SoundBase> blockLeafLitterBreak();

        @NotNull Feature.Identity<SoundBase> blockLeafLitterFall();

        @NotNull Feature.Identity<SoundBase> blockLeafLitterHit();

        @NotNull Feature.Identity<SoundBase> blockLeafLitterPlace();

        @NotNull Feature.Identity<SoundBase> blockLeafLitterStep();

        @NotNull Feature.Identity<SoundBase> blockLeverClick();

        @NotNull Feature.Identity<SoundBase> blockLilyPadPlace();

        @NotNull Feature.Identity<SoundBase> blockLodestoneBreak();

        @NotNull Feature.Identity<SoundBase> blockLodestoneFall();

        @NotNull Feature.Identity<SoundBase> blockLodestoneHit();

        @NotNull Feature.Identity<SoundBase> blockLodestonePlace();

        @NotNull Feature.Identity<SoundBase> blockLodestoneStep();

        @NotNull Feature.Identity<SoundBase> blockMangroveRootsBreak();

        @NotNull Feature.Identity<SoundBase> blockMangroveRootsFall();

        @NotNull Feature.Identity<SoundBase> blockMangroveRootsHit();

        @NotNull Feature.Identity<SoundBase> blockMangroveRootsPlace();

        @NotNull Feature.Identity<SoundBase> blockMangroveRootsStep();

        @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalBreak();

        @NotNull Feature.Identity<SoundBase> blockMetalFall();

        @NotNull Feature.Identity<SoundBase> blockMetalHit();

        @NotNull Feature.Identity<SoundBase> blockMetalPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalStep();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockMossBreak();

        @NotNull Feature.Identity<SoundBase> blockMossFall();

        @NotNull Feature.Identity<SoundBase> blockMossHit();

        @NotNull Feature.Identity<SoundBase> blockMossPlace();

        @NotNull Feature.Identity<SoundBase> blockMossStep();

        @NotNull Feature.Identity<SoundBase> blockMossCarpetBreak();

        @NotNull Feature.Identity<SoundBase> blockMossCarpetFall();

        @NotNull Feature.Identity<SoundBase> blockMossCarpetHit();

        @NotNull Feature.Identity<SoundBase> blockMossCarpetPlace();

        @NotNull Feature.Identity<SoundBase> blockMossCarpetStep();

        @NotNull Feature.Identity<SoundBase> blockMudBreak();

        @NotNull Feature.Identity<SoundBase> blockMudFall();

        @NotNull Feature.Identity<SoundBase> blockMudHit();

        @NotNull Feature.Identity<SoundBase> blockMudPlace();

        @NotNull Feature.Identity<SoundBase> blockMudStep();

        @NotNull Feature.Identity<SoundBase> blockMudBricksBreak();

        @NotNull Feature.Identity<SoundBase> blockMudBricksFall();

        @NotNull Feature.Identity<SoundBase> blockMudBricksHit();

        @NotNull Feature.Identity<SoundBase> blockMudBricksPlace();

        @NotNull Feature.Identity<SoundBase> blockMudBricksStep();

        @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsBreak();

        @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsFall();

        @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsHit();

        @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsPlace();

        @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsStep();

        @NotNull Feature.Identity<SoundBase> blockNetherBricksBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherBricksFall();

        @NotNull Feature.Identity<SoundBase> blockNetherBricksHit();

        @NotNull Feature.Identity<SoundBase> blockNetherBricksPlace();

        @NotNull Feature.Identity<SoundBase> blockNetherBricksStep();

        @NotNull Feature.Identity<SoundBase> blockNetherGoldOreBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherGoldOreFall();

        @NotNull Feature.Identity<SoundBase> blockNetherGoldOreHit();

        @NotNull Feature.Identity<SoundBase> blockNetherGoldOrePlace();

        @NotNull Feature.Identity<SoundBase> blockNetherGoldOreStep();

        @NotNull Feature.Identity<SoundBase> blockNetherOreBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherOreFall();

        @NotNull Feature.Identity<SoundBase> blockNetherOreHit();

        @NotNull Feature.Identity<SoundBase> blockNetherOrePlace();

        @NotNull Feature.Identity<SoundBase> blockNetherOreStep();

        @NotNull Feature.Identity<SoundBase> blockNetherSproutsBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherSproutsFall();

        @NotNull Feature.Identity<SoundBase> blockNetherSproutsHit();

        @NotNull Feature.Identity<SoundBase> blockNetherSproutsPlace();

        @NotNull Feature.Identity<SoundBase> blockNetherSproutsStep();

        @NotNull Feature.Identity<SoundBase> blockNetherWartBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodFall();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHit();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodPlace();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodStep();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockNetheriteBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockNetheriteBlockFall();

        @NotNull Feature.Identity<SoundBase> blockNetheriteBlockHit();

        @NotNull Feature.Identity<SoundBase> blockNetheriteBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockNetheriteBlockStep();

        @NotNull Feature.Identity<SoundBase> blockNetherrackBreak();

        @NotNull Feature.Identity<SoundBase> blockNetherrackFall();

        @NotNull Feature.Identity<SoundBase> blockNetherrackHit();

        @NotNull Feature.Identity<SoundBase> blockNetherrackPlace();

        @NotNull Feature.Identity<SoundBase> blockNetherrackStep();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBanjo();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBass();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBell();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBit();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockChime();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockCowBell();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockDidgeridoo();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHat();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateCreeper();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitatePiglin();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateZombie();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockPling();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> blockNyliumBreak();

        @NotNull Feature.Identity<SoundBase> blockNyliumFall();

        @NotNull Feature.Identity<SoundBase> blockNyliumHit();

        @NotNull Feature.Identity<SoundBase> blockNyliumPlace();

        @NotNull Feature.Identity<SoundBase> blockNyliumStep();

        @NotNull Feature.Identity<SoundBase> blockPackedMudBreak();

        @NotNull Feature.Identity<SoundBase> blockPackedMudFall();

        @NotNull Feature.Identity<SoundBase> blockPackedMudHit();

        @NotNull Feature.Identity<SoundBase> blockPackedMudPlace();

        @NotNull Feature.Identity<SoundBase> blockPackedMudStep();

        @NotNull Feature.Identity<SoundBase> blockPaleHangingMossIdle();

        @NotNull Feature.Identity<SoundBase> blockPinkPetalsBreak();

        @NotNull Feature.Identity<SoundBase> blockPinkPetalsFall();

        @NotNull Feature.Identity<SoundBase> blockPinkPetalsHit();

        @NotNull Feature.Identity<SoundBase> blockPinkPetalsPlace();

        @NotNull Feature.Identity<SoundBase> blockPinkPetalsStep();

        @NotNull Feature.Identity<SoundBase> blockPistonContract();

        @NotNull Feature.Identity<SoundBase> blockPistonExtend();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneBreak();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLava();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLavaIntoCauldron();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWater();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWaterIntoCauldron();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneFall();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneHit();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneLand();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstonePlace();

        @NotNull Feature.Identity<SoundBase> blockPointedDripstoneStep();

        @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateBreak();

        @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateFall();

        @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateHit();

        @NotNull Feature.Identity<SoundBase> blockPolishedDeepslatePlace();

        @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateStep();

        @NotNull Feature.Identity<SoundBase> blockPolishedTuffBreak();

        @NotNull Feature.Identity<SoundBase> blockPolishedTuffFall();

        @NotNull Feature.Identity<SoundBase> blockPolishedTuffHit();

        @NotNull Feature.Identity<SoundBase> blockPolishedTuffPlace();

        @NotNull Feature.Identity<SoundBase> blockPolishedTuffStep();

        @NotNull Feature.Identity<SoundBase> blockPortalAmbient();

        @NotNull Feature.Identity<SoundBase> blockPortalTravel();

        @NotNull Feature.Identity<SoundBase> blockPortalTrigger();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowBreak();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowFall();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowHit();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowPlace();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowStep();

        @NotNull Feature.Identity<SoundBase> blockPumpkinCarve();

        @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout();

        @NotNull Feature.Identity<SoundBase> blockResinBreak();

        @NotNull Feature.Identity<SoundBase> blockResinFall();

        @NotNull Feature.Identity<SoundBase> blockResinPlace();

        @NotNull Feature.Identity<SoundBase> blockResinStep();

        @NotNull Feature.Identity<SoundBase> blockResinBricksBreak();

        @NotNull Feature.Identity<SoundBase> blockResinBricksFall();

        @NotNull Feature.Identity<SoundBase> blockResinBricksHit();

        @NotNull Feature.Identity<SoundBase> blockResinBricksPlace();

        @NotNull Feature.Identity<SoundBase> blockResinBricksStep();

        @NotNull Feature.Identity<SoundBase> blockRespawnAnchorAmbient();

        @NotNull Feature.Identity<SoundBase> blockRespawnAnchorCharge();

        @NotNull Feature.Identity<SoundBase> blockRespawnAnchorDeplete();

        @NotNull Feature.Identity<SoundBase> blockRespawnAnchorSetSpawn();

        @NotNull Feature.Identity<SoundBase> blockRootedDirtBreak();

        @NotNull Feature.Identity<SoundBase> blockRootedDirtFall();

        @NotNull Feature.Identity<SoundBase> blockRootedDirtHit();

        @NotNull Feature.Identity<SoundBase> blockRootedDirtPlace();

        @NotNull Feature.Identity<SoundBase> blockRootedDirtStep();

        @NotNull Feature.Identity<SoundBase> blockRootsBreak();

        @NotNull Feature.Identity<SoundBase> blockRootsFall();

        @NotNull Feature.Identity<SoundBase> blockRootsHit();

        @NotNull Feature.Identity<SoundBase> blockRootsPlace();

        @NotNull Feature.Identity<SoundBase> blockRootsStep();

        @NotNull Feature.Identity<SoundBase> blockSandBreak();

        @NotNull Feature.Identity<SoundBase> blockSandFall();

        @NotNull Feature.Identity<SoundBase> blockSandHit();

        @NotNull Feature.Identity<SoundBase> blockSandIdle();

        @NotNull Feature.Identity<SoundBase> blockSandPlace();

        @NotNull Feature.Identity<SoundBase> blockSandStep();

        @NotNull Feature.Identity<SoundBase> blockScaffoldingBreak();

        @NotNull Feature.Identity<SoundBase> blockScaffoldingFall();

        @NotNull Feature.Identity<SoundBase> blockScaffoldingHit();

        @NotNull Feature.Identity<SoundBase> blockScaffoldingPlace();

        @NotNull Feature.Identity<SoundBase> blockScaffoldingStep();

        @NotNull Feature.Identity<SoundBase> blockSculkBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkCharge();

        @NotNull Feature.Identity<SoundBase> blockSculkFall();

        @NotNull Feature.Identity<SoundBase> blockSculkHit();

        @NotNull Feature.Identity<SoundBase> blockSculkPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkSpread();

        @NotNull Feature.Identity<SoundBase> blockSculkStep();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystBloom();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystFall();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystHit();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkCatalystStep();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorClicking();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorClickingStop();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorFall();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorHit();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorStep();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerFall();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerHit();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerShriek();

        @NotNull Feature.Identity<SoundBase> blockSculkShriekerStep();

        @NotNull Feature.Identity<SoundBase> blockSculkVeinBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkVeinFall();

        @NotNull Feature.Identity<SoundBase> blockSculkVeinHit();

        @NotNull Feature.Identity<SoundBase> blockSculkVeinPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkVeinStep();

        @NotNull Feature.Identity<SoundBase> blockShroomlightBreak();

        @NotNull Feature.Identity<SoundBase> blockShroomlightFall();

        @NotNull Feature.Identity<SoundBase> blockShroomlightHit();

        @NotNull Feature.Identity<SoundBase> blockShroomlightPlace();

        @NotNull Feature.Identity<SoundBase> blockShroomlightStep();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen();

        @NotNull Feature.Identity<SoundBase> blockSignWaxedInteractFail();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep();

        @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> blockSmallDripleafBreak();

        @NotNull Feature.Identity<SoundBase> blockSmallDripleafFall();

        @NotNull Feature.Identity<SoundBase> blockSmallDripleafHit();

        @NotNull Feature.Identity<SoundBase> blockSmallDripleafPlace();

        @NotNull Feature.Identity<SoundBase> blockSmallDripleafStep();

        @NotNull Feature.Identity<SoundBase> blockSmithingTableUse();

        @NotNull Feature.Identity<SoundBase> blockSmokerSmoke();

        @NotNull Feature.Identity<SoundBase> blockSnifferEggCrack();

        @NotNull Feature.Identity<SoundBase> blockSnifferEggHatch();

        @NotNull Feature.Identity<SoundBase> blockSnifferEggPlop();

        @NotNull Feature.Identity<SoundBase> blockSnowBreak();

        @NotNull Feature.Identity<SoundBase> blockSnowFall();

        @NotNull Feature.Identity<SoundBase> blockSnowHit();

        @NotNull Feature.Identity<SoundBase> blockSnowPlace();

        @NotNull Feature.Identity<SoundBase> blockSnowStep();

        @NotNull Feature.Identity<SoundBase> blockSoulSandBreak();

        @NotNull Feature.Identity<SoundBase> blockSoulSandFall();

        @NotNull Feature.Identity<SoundBase> blockSoulSandHit();

        @NotNull Feature.Identity<SoundBase> blockSoulSandPlace();

        @NotNull Feature.Identity<SoundBase> blockSoulSandStep();

        @NotNull Feature.Identity<SoundBase> blockSoulSoilBreak();

        @NotNull Feature.Identity<SoundBase> blockSoulSoilFall();

        @NotNull Feature.Identity<SoundBase> blockSoulSoilHit();

        @NotNull Feature.Identity<SoundBase> blockSoulSoilPlace();

        @NotNull Feature.Identity<SoundBase> blockSoulSoilStep();

        @NotNull Feature.Identity<SoundBase> blockSpawnerBreak();

        @NotNull Feature.Identity<SoundBase> blockSpawnerFall();

        @NotNull Feature.Identity<SoundBase> blockSpawnerHit();

        @NotNull Feature.Identity<SoundBase> blockSpawnerPlace();

        @NotNull Feature.Identity<SoundBase> blockSpawnerStep();

        @NotNull Feature.Identity<SoundBase> blockSpongeAbsorb();

        @NotNull Feature.Identity<SoundBase> blockSpongeBreak();

        @NotNull Feature.Identity<SoundBase> blockSpongeFall();

        @NotNull Feature.Identity<SoundBase> blockSpongeHit();

        @NotNull Feature.Identity<SoundBase> blockSpongePlace();

        @NotNull Feature.Identity<SoundBase> blockSpongeStep();

        @NotNull Feature.Identity<SoundBase> blockSporeBlossomBreak();

        @NotNull Feature.Identity<SoundBase> blockSporeBlossomFall();

        @NotNull Feature.Identity<SoundBase> blockSporeBlossomHit();

        @NotNull Feature.Identity<SoundBase> blockSporeBlossomPlace();

        @NotNull Feature.Identity<SoundBase> blockSporeBlossomStep();

        @NotNull Feature.Identity<SoundBase> blockStemBreak();

        @NotNull Feature.Identity<SoundBase> blockStemFall();

        @NotNull Feature.Identity<SoundBase> blockStemHit();

        @NotNull Feature.Identity<SoundBase> blockStemPlace();

        @NotNull Feature.Identity<SoundBase> blockStemStep();

        @NotNull Feature.Identity<SoundBase> blockStoneBreak();

        @NotNull Feature.Identity<SoundBase> blockStoneFall();

        @NotNull Feature.Identity<SoundBase> blockStoneHit();

        @NotNull Feature.Identity<SoundBase> blockStonePlace();

        @NotNull Feature.Identity<SoundBase> blockStoneStep();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelBreak();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelFall();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelHit();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelPlace();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelStep();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousSandBreak();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousSandFall();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousSandHit();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousSandPlace();

        @NotNull Feature.Identity<SoundBase> blockSuspiciousSandStep();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPickBerries();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAboutToSpawnItem();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbient();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientOminous();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerBreak();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerCloseShutter();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerDetectPlayer();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerEjectItem();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerFall();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerHit();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOminousActivate();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOpenShutter();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerPlace();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItem();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItemBegin();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnMob();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerStep();

        @NotNull Feature.Identity<SoundBase> blockTripwireAttach();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOff();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOn();

        @NotNull Feature.Identity<SoundBase> blockTripwireDetach();

        @NotNull Feature.Identity<SoundBase> blockTuffBreak();

        @NotNull Feature.Identity<SoundBase> blockTuffFall();

        @NotNull Feature.Identity<SoundBase> blockTuffHit();

        @NotNull Feature.Identity<SoundBase> blockTuffPlace();

        @NotNull Feature.Identity<SoundBase> blockTuffStep();

        @NotNull Feature.Identity<SoundBase> blockTuffBricksBreak();

        @NotNull Feature.Identity<SoundBase> blockTuffBricksFall();

        @NotNull Feature.Identity<SoundBase> blockTuffBricksHit();

        @NotNull Feature.Identity<SoundBase> blockTuffBricksPlace();

        @NotNull Feature.Identity<SoundBase> blockTuffBricksStep();

        @NotNull Feature.Identity<SoundBase> blockVaultActivate();

        @NotNull Feature.Identity<SoundBase> blockVaultAmbient();

        @NotNull Feature.Identity<SoundBase> blockVaultBreak();

        @NotNull Feature.Identity<SoundBase> blockVaultCloseShutter();

        @NotNull Feature.Identity<SoundBase> blockVaultDeactivate();

        @NotNull Feature.Identity<SoundBase> blockVaultEjectItem();

        @NotNull Feature.Identity<SoundBase> blockVaultFall();

        @NotNull Feature.Identity<SoundBase> blockVaultHit();

        @NotNull Feature.Identity<SoundBase> blockVaultInsertItem();

        @NotNull Feature.Identity<SoundBase> blockVaultInsertItemFail();

        @NotNull Feature.Identity<SoundBase> blockVaultOpenShutter();

        @NotNull Feature.Identity<SoundBase> blockVaultPlace();

        @NotNull Feature.Identity<SoundBase> blockVaultRejectRewardedPlayer();

        @NotNull Feature.Identity<SoundBase> blockVaultStep();

        @NotNull Feature.Identity<SoundBase> blockVineBreak();

        @NotNull Feature.Identity<SoundBase> blockVineFall();

        @NotNull Feature.Identity<SoundBase> blockVineHit();

        @NotNull Feature.Identity<SoundBase> blockVinePlace();

        @NotNull Feature.Identity<SoundBase> blockVineStep();

        @NotNull Feature.Identity<SoundBase> blockWartBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockWartBlockFall();

        @NotNull Feature.Identity<SoundBase> blockWartBlockHit();

        @NotNull Feature.Identity<SoundBase> blockWartBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockWartBlockStep();

        @NotNull Feature.Identity<SoundBase> blockWaterAmbient();

        @NotNull Feature.Identity<SoundBase> blockWeepingVinesBreak();

        @NotNull Feature.Identity<SoundBase> blockWeepingVinesFall();

        @NotNull Feature.Identity<SoundBase> blockWeepingVinesHit();

        @NotNull Feature.Identity<SoundBase> blockWeepingVinesPlace();

        @NotNull Feature.Identity<SoundBase> blockWeepingVinesStep();

        @NotNull Feature.Identity<SoundBase> blockWetGrassBreak();

        @NotNull Feature.Identity<SoundBase> blockWetGrassFall();

        @NotNull Feature.Identity<SoundBase> blockWetGrassHit();

        @NotNull Feature.Identity<SoundBase> blockWetGrassPlace();

        @NotNull Feature.Identity<SoundBase> blockWetGrassStep();

        @NotNull Feature.Identity<SoundBase> blockWetSpongeBreak();

        @NotNull Feature.Identity<SoundBase> blockWetSpongeDries();

        @NotNull Feature.Identity<SoundBase> blockWetSpongeFall();

        @NotNull Feature.Identity<SoundBase> blockWetSpongeHit();

        @NotNull Feature.Identity<SoundBase> blockWetSpongePlace();

        @NotNull Feature.Identity<SoundBase> blockWetSpongeStep();

        @NotNull Feature.Identity<SoundBase> blockWoodBreak();

        @NotNull Feature.Identity<SoundBase> blockWoodFall();

        @NotNull Feature.Identity<SoundBase> blockWoodHit();

        @NotNull Feature.Identity<SoundBase> blockWoodPlace();

        @NotNull Feature.Identity<SoundBase> blockWoodStep();

        @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockWoodenDoorClose();

        @NotNull Feature.Identity<SoundBase> blockWoodenDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockWoolBreak();

        @NotNull Feature.Identity<SoundBase> blockWoolFall();

        @NotNull Feature.Identity<SoundBase> blockWoolHit();

        @NotNull Feature.Identity<SoundBase> blockWoolPlace();

        @NotNull Feature.Identity<SoundBase> blockWoolStep();

        @NotNull Feature.Identity<SoundBase> enchantThornsHit();

        @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithItem();

        @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithoutItem();

        @NotNull Feature.Identity<SoundBase> entityAllayDeath();

        @NotNull Feature.Identity<SoundBase> entityAllayHurt();

        @NotNull Feature.Identity<SoundBase> entityAllayItemGiven();

        @NotNull Feature.Identity<SoundBase> entityAllayItemTaken();

        @NotNull Feature.Identity<SoundBase> entityAllayItemThrown();

        @NotNull Feature.Identity<SoundBase> entityArmadilloAmbient();

        @NotNull Feature.Identity<SoundBase> entityArmadilloBrush();

        @NotNull Feature.Identity<SoundBase> entityArmadilloDeath();

        @NotNull Feature.Identity<SoundBase> entityArmadilloEat();

        @NotNull Feature.Identity<SoundBase> entityArmadilloHurt();

        @NotNull Feature.Identity<SoundBase> entityArmadilloHurtReduced();

        @NotNull Feature.Identity<SoundBase> entityArmadilloLand();

        @NotNull Feature.Identity<SoundBase> entityArmadilloPeek();

        @NotNull Feature.Identity<SoundBase> entityArmadilloRoll();

        @NotNull Feature.Identity<SoundBase> entityArmadilloScuteDrop();

        @NotNull Feature.Identity<SoundBase> entityArmadilloStep();

        @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollFinish();

        @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollStart();

        @NotNull Feature.Identity<SoundBase> entityArmorStandBreak();

        @NotNull Feature.Identity<SoundBase> entityArmorStandFall();

        @NotNull Feature.Identity<SoundBase> entityArmorStandHit();

        @NotNull Feature.Identity<SoundBase> entityArmorStandPlace();

        @NotNull Feature.Identity<SoundBase> entityArrowHit();

        @NotNull Feature.Identity<SoundBase> entityArrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> entityArrowShoot();

        @NotNull Feature.Identity<SoundBase> entityAxolotlAttack();

        @NotNull Feature.Identity<SoundBase> entityAxolotlDeath();

        @NotNull Feature.Identity<SoundBase> entityAxolotlHurt();

        @NotNull Feature.Identity<SoundBase> entityAxolotlIdleAir();

        @NotNull Feature.Identity<SoundBase> entityAxolotlIdleWater();

        @NotNull Feature.Identity<SoundBase> entityAxolotlSplash();

        @NotNull Feature.Identity<SoundBase> entityAxolotlSwim();

        @NotNull Feature.Identity<SoundBase> entityBatAmbient();

        @NotNull Feature.Identity<SoundBase> entityBatDeath();

        @NotNull Feature.Identity<SoundBase> entityBatHurt();

        @NotNull Feature.Identity<SoundBase> entityBatLoop();

        @NotNull Feature.Identity<SoundBase> entityBatTakeoff();

        @NotNull Feature.Identity<SoundBase> entityBeeDeath();

        @NotNull Feature.Identity<SoundBase> entityBeeHurt();

        @NotNull Feature.Identity<SoundBase> entityBeeLoop();

        @NotNull Feature.Identity<SoundBase> entityBeeLoopAggressive();

        @NotNull Feature.Identity<SoundBase> entityBeePollinate();

        @NotNull Feature.Identity<SoundBase> entityBeeSting();

        @NotNull Feature.Identity<SoundBase> entityBlazeAmbient();

        @NotNull Feature.Identity<SoundBase> entityBlazeBurn();

        @NotNull Feature.Identity<SoundBase> entityBlazeDeath();

        @NotNull Feature.Identity<SoundBase> entityBlazeHurt();

        @NotNull Feature.Identity<SoundBase> entityBlazeShoot();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater();

        @NotNull Feature.Identity<SoundBase> entityBoggedAmbient();

        @NotNull Feature.Identity<SoundBase> entityBoggedDeath();

        @NotNull Feature.Identity<SoundBase> entityBoggedHurt();

        @NotNull Feature.Identity<SoundBase> entityBoggedShear();

        @NotNull Feature.Identity<SoundBase> entityBoggedStep();

        @NotNull Feature.Identity<SoundBase> entityBreezeCharge();

        @NotNull Feature.Identity<SoundBase> entityBreezeDeath();

        @NotNull Feature.Identity<SoundBase> entityBreezeDeflect();

        @NotNull Feature.Identity<SoundBase> entityBreezeHurt();

        @NotNull Feature.Identity<SoundBase> entityBreezeIdleAir();

        @NotNull Feature.Identity<SoundBase> entityBreezeIdleGround();

        @NotNull Feature.Identity<SoundBase> entityBreezeInhale();

        @NotNull Feature.Identity<SoundBase> entityBreezeJump();

        @NotNull Feature.Identity<SoundBase> entityBreezeLand();

        @NotNull Feature.Identity<SoundBase> entityBreezeShoot();

        @NotNull Feature.Identity<SoundBase> entityBreezeSlide();

        @NotNull Feature.Identity<SoundBase> entityBreezeWhirl();

        @NotNull Feature.Identity<SoundBase> entityBreezeWindBurst();

        @NotNull Feature.Identity<SoundBase> entityCamelAmbient();

        @NotNull Feature.Identity<SoundBase> entityCamelDash();

        @NotNull Feature.Identity<SoundBase> entityCamelDashReady();

        @NotNull Feature.Identity<SoundBase> entityCamelDeath();

        @NotNull Feature.Identity<SoundBase> entityCamelEat();

        @NotNull Feature.Identity<SoundBase> entityCamelHurt();

        @NotNull Feature.Identity<SoundBase> entityCamelSaddle();

        @NotNull Feature.Identity<SoundBase> entityCamelSit();

        @NotNull Feature.Identity<SoundBase> entityCamelStand();

        @NotNull Feature.Identity<SoundBase> entityCamelStep();

        @NotNull Feature.Identity<SoundBase> entityCamelStepSand();

        @NotNull Feature.Identity<SoundBase> entityCatAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatBegForFood();

        @NotNull Feature.Identity<SoundBase> entityCatDeath();

        @NotNull Feature.Identity<SoundBase> entityCatEat();

        @NotNull Feature.Identity<SoundBase> entityCatHiss();

        @NotNull Feature.Identity<SoundBase> entityCatHurt();

        @NotNull Feature.Identity<SoundBase> entityCatPurr();

        @NotNull Feature.Identity<SoundBase> entityCatPurreow();

        @NotNull Feature.Identity<SoundBase> entityCatStrayAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenDeath();

        @NotNull Feature.Identity<SoundBase> entityChickenEgg();

        @NotNull Feature.Identity<SoundBase> entityChickenHurt();

        @NotNull Feature.Identity<SoundBase> entityChickenStep();

        @NotNull Feature.Identity<SoundBase> entityCodAmbient();

        @NotNull Feature.Identity<SoundBase> entityCodDeath();

        @NotNull Feature.Identity<SoundBase> entityCodFlop();

        @NotNull Feature.Identity<SoundBase> entityCodHurt();

        @NotNull Feature.Identity<SoundBase> entityCowAmbient();

        @NotNull Feature.Identity<SoundBase> entityCowDeath();

        @NotNull Feature.Identity<SoundBase> entityCowHurt();

        @NotNull Feature.Identity<SoundBase> entityCowMilk();

        @NotNull Feature.Identity<SoundBase> entityCowStep();

        @NotNull Feature.Identity<SoundBase> entityCreakingActivate();

        @NotNull Feature.Identity<SoundBase> entityCreakingAmbient();

        @NotNull Feature.Identity<SoundBase> entityCreakingAttack();

        @NotNull Feature.Identity<SoundBase> entityCreakingDeactivate();

        @NotNull Feature.Identity<SoundBase> entityCreakingDeath();

        @NotNull Feature.Identity<SoundBase> entityCreakingFreeze();

        @NotNull Feature.Identity<SoundBase> entityCreakingSpawn();

        @NotNull Feature.Identity<SoundBase> entityCreakingStep();

        @NotNull Feature.Identity<SoundBase> entityCreakingSway();

        @NotNull Feature.Identity<SoundBase> entityCreakingTwitch();

        @NotNull Feature.Identity<SoundBase> entityCreakingUnfreeze();

        @NotNull Feature.Identity<SoundBase> entityCreeperDeath();

        @NotNull Feature.Identity<SoundBase> entityCreeperHurt();

        @NotNull Feature.Identity<SoundBase> entityCreeperPrimed();

        @NotNull Feature.Identity<SoundBase> entityDolphinAmbient();

        @NotNull Feature.Identity<SoundBase> entityDolphinAmbientWater();

        @NotNull Feature.Identity<SoundBase> entityDolphinAttack();

        @NotNull Feature.Identity<SoundBase> entityDolphinDeath();

        @NotNull Feature.Identity<SoundBase> entityDolphinEat();

        @NotNull Feature.Identity<SoundBase> entityDolphinHurt();

        @NotNull Feature.Identity<SoundBase> entityDolphinJump();

        @NotNull Feature.Identity<SoundBase> entityDolphinPlay();

        @NotNull Feature.Identity<SoundBase> entityDolphinSplash();

        @NotNull Feature.Identity<SoundBase> entityDolphinSwim();

        @NotNull Feature.Identity<SoundBase> entityDonkeyAmbient();

        @NotNull Feature.Identity<SoundBase> entityDonkeyAngry();

        @NotNull Feature.Identity<SoundBase> entityDonkeyChest();

        @NotNull Feature.Identity<SoundBase> entityDonkeyDeath();

        @NotNull Feature.Identity<SoundBase> entityDonkeyEat();

        @NotNull Feature.Identity<SoundBase> entityDonkeyHurt();

        @NotNull Feature.Identity<SoundBase> entityDonkeyJump();

        @NotNull Feature.Identity<SoundBase> entityDragonFireballExplode();

        @NotNull Feature.Identity<SoundBase> entityDrownedAmbient();

        @NotNull Feature.Identity<SoundBase> entityDrownedAmbientWater();

        @NotNull Feature.Identity<SoundBase> entityDrownedDeath();

        @NotNull Feature.Identity<SoundBase> entityDrownedDeathWater();

        @NotNull Feature.Identity<SoundBase> entityDrownedHurt();

        @NotNull Feature.Identity<SoundBase> entityDrownedHurtWater();

        @NotNull Feature.Identity<SoundBase> entityDrownedShoot();

        @NotNull Feature.Identity<SoundBase> entityDrownedStep();

        @NotNull Feature.Identity<SoundBase> entityDrownedSwim();

        @NotNull Feature.Identity<SoundBase> entityEggThrow();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianCurse();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianDeath();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianFlop();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianHurt();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonAmbient();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonDeath();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonFlap();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonGrowl();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonHurt();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonShoot();

        @NotNull Feature.Identity<SoundBase> entityEnderEyeDeath();

        @NotNull Feature.Identity<SoundBase> entityEnderEyeLaunch();

        @NotNull Feature.Identity<SoundBase> entityEnderPearlThrow();

        @NotNull Feature.Identity<SoundBase> entityEndermanAmbient();

        @NotNull Feature.Identity<SoundBase> entityEndermanDeath();

        @NotNull Feature.Identity<SoundBase> entityEndermanHurt();

        @NotNull Feature.Identity<SoundBase> entityEndermanScream();

        @NotNull Feature.Identity<SoundBase> entityEndermanStare();

        @NotNull Feature.Identity<SoundBase> entityEndermanTeleport();

        @NotNull Feature.Identity<SoundBase> entityEndermiteAmbient();

        @NotNull Feature.Identity<SoundBase> entityEndermiteDeath();

        @NotNull Feature.Identity<SoundBase> entityEndermiteHurt();

        @NotNull Feature.Identity<SoundBase> entityEndermiteStep();

        @NotNull Feature.Identity<SoundBase> entityEvokerAmbient();

        @NotNull Feature.Identity<SoundBase> entityEvokerCastSpell();

        @NotNull Feature.Identity<SoundBase> entityEvokerCelebrate();

        @NotNull Feature.Identity<SoundBase> entityEvokerDeath();

        @NotNull Feature.Identity<SoundBase> entityEvokerHurt();

        @NotNull Feature.Identity<SoundBase> entityEvokerPrepareAttack();

        @NotNull Feature.Identity<SoundBase> entityEvokerPrepareSummon();

        @NotNull Feature.Identity<SoundBase> entityEvokerPrepareWololo();

        @NotNull Feature.Identity<SoundBase> entityEvokerFangsAttack();

        @NotNull Feature.Identity<SoundBase> entityExperienceBottleThrow();

        @NotNull Feature.Identity<SoundBase> entityExperienceOrbPickup();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlast();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlastFar();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlast();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlastFar();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLaunch();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketShoot();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkle();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkleFar();

        @NotNull Feature.Identity<SoundBase> entityFishSwim();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberRetrieve();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberSplash();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberThrow();

        @NotNull Feature.Identity<SoundBase> entityFoxAggro();

        @NotNull Feature.Identity<SoundBase> entityFoxAmbient();

        @NotNull Feature.Identity<SoundBase> entityFoxBite();

        @NotNull Feature.Identity<SoundBase> entityFoxDeath();

        @NotNull Feature.Identity<SoundBase> entityFoxEat();

        @NotNull Feature.Identity<SoundBase> entityFoxHurt();

        @NotNull Feature.Identity<SoundBase> entityFoxScreech();

        @NotNull Feature.Identity<SoundBase> entityFoxSleep();

        @NotNull Feature.Identity<SoundBase> entityFoxSniff();

        @NotNull Feature.Identity<SoundBase> entityFoxSpit();

        @NotNull Feature.Identity<SoundBase> entityFoxTeleport();

        @NotNull Feature.Identity<SoundBase> entityFrogAmbient();

        @NotNull Feature.Identity<SoundBase> entityFrogDeath();

        @NotNull Feature.Identity<SoundBase> entityFrogEat();

        @NotNull Feature.Identity<SoundBase> entityFrogHurt();

        @NotNull Feature.Identity<SoundBase> entityFrogLaySpawn();

        @NotNull Feature.Identity<SoundBase> entityFrogLongJump();

        @NotNull Feature.Identity<SoundBase> entityFrogStep();

        @NotNull Feature.Identity<SoundBase> entityFrogTongue();

        @NotNull Feature.Identity<SoundBase> entityGenericBigFall();

        @NotNull Feature.Identity<SoundBase> entityGenericBurn();

        @NotNull Feature.Identity<SoundBase> entityGenericDeath();

        @NotNull Feature.Identity<SoundBase> entityGenericDrink();

        @NotNull Feature.Identity<SoundBase> entityGenericEat();

        @NotNull Feature.Identity<SoundBase> entityGenericExplode();

        @NotNull Feature.Identity<SoundBase> entityGenericExtinguishFire();

        @NotNull Feature.Identity<SoundBase> entityGenericHurt();

        @NotNull Feature.Identity<SoundBase> entityGenericSmallFall();

        @NotNull Feature.Identity<SoundBase> entityGenericSplash();

        @NotNull Feature.Identity<SoundBase> entityGenericSwim();

        @NotNull Feature.Identity<SoundBase> entityGhastAmbient();

        @NotNull Feature.Identity<SoundBase> entityGhastDeath();

        @NotNull Feature.Identity<SoundBase> entityGhastHurt();

        @NotNull Feature.Identity<SoundBase> entityGhastScream();

        @NotNull Feature.Identity<SoundBase> entityGhastShoot();

        @NotNull Feature.Identity<SoundBase> entityGhastWarn();

        @NotNull Feature.Identity<SoundBase> entityGhastlingAmbient();

        @NotNull Feature.Identity<SoundBase> entityGhastlingDeath();

        @NotNull Feature.Identity<SoundBase> entityGhastlingHurt();

        @NotNull Feature.Identity<SoundBase> entityGhastlingSpawn();

        @NotNull Feature.Identity<SoundBase> entityGlowItemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> entityGlowItemFrameBreak();

        @NotNull Feature.Identity<SoundBase> entityGlowItemFramePlace();

        @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> entityGlowSquidAmbient();

        @NotNull Feature.Identity<SoundBase> entityGlowSquidDeath();

        @NotNull Feature.Identity<SoundBase> entityGlowSquidHurt();

        @NotNull Feature.Identity<SoundBase> entityGlowSquidSquirt();

        @NotNull Feature.Identity<SoundBase> entityGoatAmbient();

        @NotNull Feature.Identity<SoundBase> entityGoatDeath();

        @NotNull Feature.Identity<SoundBase> entityGoatEat();

        @NotNull Feature.Identity<SoundBase> entityGoatHornBreak();

        @NotNull Feature.Identity<SoundBase> entityGoatHurt();

        @NotNull Feature.Identity<SoundBase> entityGoatLongJump();

        @NotNull Feature.Identity<SoundBase> entityGoatMilk();

        @NotNull Feature.Identity<SoundBase> entityGoatPrepareRam();

        @NotNull Feature.Identity<SoundBase> entityGoatRamImpact();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingAmbient();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingDeath();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingEat();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingHurt();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingLongJump();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingMilk();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingPrepareRam();

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingRamImpact();

        @NotNull Feature.Identity<SoundBase> entityGoatStep();

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianAttack();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeath();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianFlop();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurt();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastAmbient();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastDeath();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastEquip();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesDown();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesUp();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastHurt();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastRiding();

        @NotNull Feature.Identity<SoundBase> entityHappyGhastUnequip();

        @NotNull Feature.Identity<SoundBase> entityHoglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityHoglinAngry();

        @NotNull Feature.Identity<SoundBase> entityHoglinAttack();

        @NotNull Feature.Identity<SoundBase> entityHoglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> entityHoglinDeath();

        @NotNull Feature.Identity<SoundBase> entityHoglinHurt();

        @NotNull Feature.Identity<SoundBase> entityHoglinRetreat();

        @NotNull Feature.Identity<SoundBase> entityHoglinStep();

        @NotNull Feature.Identity<SoundBase> entityHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityHorseAngry();

        @NotNull Feature.Identity<SoundBase> entityHorseArmor();

        @NotNull Feature.Identity<SoundBase> entityHorseBreathe();

        @NotNull Feature.Identity<SoundBase> entityHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityHorseEat();

        @NotNull Feature.Identity<SoundBase> entityHorseGallop();

        @NotNull Feature.Identity<SoundBase> entityHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityHorseJump();

        @NotNull Feature.Identity<SoundBase> entityHorseLand();

        @NotNull Feature.Identity<SoundBase> entityHorseSaddle();

        @NotNull Feature.Identity<SoundBase> entityHorseStep();

        @NotNull Feature.Identity<SoundBase> entityHorseStepWood();

        @NotNull Feature.Identity<SoundBase> entityHostileBigFall();

        @NotNull Feature.Identity<SoundBase> entityHostileDeath();

        @NotNull Feature.Identity<SoundBase> entityHostileHurt();

        @NotNull Feature.Identity<SoundBase> entityHostileSmallFall();

        @NotNull Feature.Identity<SoundBase> entityHostileSplash();

        @NotNull Feature.Identity<SoundBase> entityHostileSwim();

        @NotNull Feature.Identity<SoundBase> entityHuskAmbient();

        @NotNull Feature.Identity<SoundBase> entityHuskConvertedToZombie();

        @NotNull Feature.Identity<SoundBase> entityHuskDeath();

        @NotNull Feature.Identity<SoundBase> entityHuskHurt();

        @NotNull Feature.Identity<SoundBase> entityHuskStep();

        @NotNull Feature.Identity<SoundBase> entityIllusionerAmbient();

        @NotNull Feature.Identity<SoundBase> entityIllusionerCastSpell();

        @NotNull Feature.Identity<SoundBase> entityIllusionerDeath();

        @NotNull Feature.Identity<SoundBase> entityIllusionerHurt();

        @NotNull Feature.Identity<SoundBase> entityIllusionerMirrorMove();

        @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareBlindness();

        @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareMirror();

        @NotNull Feature.Identity<SoundBase> entityIronGolemAttack();

        @NotNull Feature.Identity<SoundBase> entityIronGolemDamage();

        @NotNull Feature.Identity<SoundBase> entityIronGolemDeath();

        @NotNull Feature.Identity<SoundBase> entityIronGolemHurt();

        @NotNull Feature.Identity<SoundBase> entityIronGolemRepair();

        @NotNull Feature.Identity<SoundBase> entityIronGolemStep();

        @NotNull Feature.Identity<SoundBase> entityItemBreak();

        @NotNull Feature.Identity<SoundBase> entityItemPickup();

        @NotNull Feature.Identity<SoundBase> entityItemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> entityItemFrameBreak();

        @NotNull Feature.Identity<SoundBase> entityItemFramePlace();

        @NotNull Feature.Identity<SoundBase> entityItemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> entityItemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> entityLightningBoltImpact();

        @NotNull Feature.Identity<SoundBase> entityLightningBoltThunder();

        @NotNull Feature.Identity<SoundBase> entityLingeringPotionThrow();

        @NotNull Feature.Identity<SoundBase> entityLlamaAmbient();

        @NotNull Feature.Identity<SoundBase> entityLlamaAngry();

        @NotNull Feature.Identity<SoundBase> entityLlamaChest();

        @NotNull Feature.Identity<SoundBase> entityLlamaDeath();

        @NotNull Feature.Identity<SoundBase> entityLlamaEat();

        @NotNull Feature.Identity<SoundBase> entityLlamaHurt();

        @NotNull Feature.Identity<SoundBase> entityLlamaSpit();

        @NotNull Feature.Identity<SoundBase> entityLlamaStep();

        @NotNull Feature.Identity<SoundBase> entityLlamaSwag();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeath();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeathSmall();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurt();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurtSmall();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeJump();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquish();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquishSmall();

        @NotNull Feature.Identity<SoundBase> entityMinecartInside();

        @NotNull Feature.Identity<SoundBase> entityMinecartInsideUnderwater();

        @NotNull Feature.Identity<SoundBase> entityMinecartRiding();

        @NotNull Feature.Identity<SoundBase> entityMooshroomConvert();

        @NotNull Feature.Identity<SoundBase> entityMooshroomEat();

        @NotNull Feature.Identity<SoundBase> entityMooshroomMilk();

        @NotNull Feature.Identity<SoundBase> entityMooshroomShear();

        @NotNull Feature.Identity<SoundBase> entityMooshroomSuspiciousMilk();

        @NotNull Feature.Identity<SoundBase> entityMuleAmbient();

        @NotNull Feature.Identity<SoundBase> entityMuleAngry();

        @NotNull Feature.Identity<SoundBase> entityMuleChest();

        @NotNull Feature.Identity<SoundBase> entityMuleDeath();

        @NotNull Feature.Identity<SoundBase> entityMuleEat();

        @NotNull Feature.Identity<SoundBase> entityMuleHurt();

        @NotNull Feature.Identity<SoundBase> entityMuleJump();

        @NotNull Feature.Identity<SoundBase> entityOcelotAmbient();

        @NotNull Feature.Identity<SoundBase> entityOcelotDeath();

        @NotNull Feature.Identity<SoundBase> entityOcelotHurt();

        @NotNull Feature.Identity<SoundBase> entityPaintingBreak();

        @NotNull Feature.Identity<SoundBase> entityPaintingPlace();

        @NotNull Feature.Identity<SoundBase> entityPandaAggressiveAmbient();

        @NotNull Feature.Identity<SoundBase> entityPandaAmbient();

        @NotNull Feature.Identity<SoundBase> entityPandaBite();

        @NotNull Feature.Identity<SoundBase> entityPandaCantBreed();

        @NotNull Feature.Identity<SoundBase> entityPandaDeath();

        @NotNull Feature.Identity<SoundBase> entityPandaEat();

        @NotNull Feature.Identity<SoundBase> entityPandaHurt();

        @NotNull Feature.Identity<SoundBase> entityPandaPreSneeze();

        @NotNull Feature.Identity<SoundBase> entityPandaSneeze();

        @NotNull Feature.Identity<SoundBase> entityPandaStep();

        @NotNull Feature.Identity<SoundBase> entityPandaWorriedAmbient();

        @NotNull Feature.Identity<SoundBase> entityParrotAmbient();

        @NotNull Feature.Identity<SoundBase> entityParrotDeath();

        @NotNull Feature.Identity<SoundBase> entityParrotEat();

        @NotNull Feature.Identity<SoundBase> entityParrotFly();

        @NotNull Feature.Identity<SoundBase> entityParrotHurt();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBogged();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBreeze();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreaking();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHoglin();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglin();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglinBrute();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePillager();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateRavager();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateShulker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateSilverfish();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateSlime();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateSpider();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateStray();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateVex();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateVindicator();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWarden();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWitch();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWither();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZoglin();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombie();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieVillager();

        @NotNull Feature.Identity<SoundBase> entityParrotStep();

        @NotNull Feature.Identity<SoundBase> entityPhantomAmbient();

        @NotNull Feature.Identity<SoundBase> entityPhantomBite();

        @NotNull Feature.Identity<SoundBase> entityPhantomDeath();

        @NotNull Feature.Identity<SoundBase> entityPhantomFlap();

        @NotNull Feature.Identity<SoundBase> entityPhantomHurt();

        @NotNull Feature.Identity<SoundBase> entityPhantomSwoop();

        @NotNull Feature.Identity<SoundBase> entityPigAmbient();

        @NotNull Feature.Identity<SoundBase> entityPigDeath();

        @NotNull Feature.Identity<SoundBase> entityPigHurt();

        @NotNull Feature.Identity<SoundBase> entityPigSaddle();

        @NotNull Feature.Identity<SoundBase> entityPigStep();

        @NotNull Feature.Identity<SoundBase> entityPiglinAdmiringItem();

        @NotNull Feature.Identity<SoundBase> entityPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityPiglinAngry();

        @NotNull Feature.Identity<SoundBase> entityPiglinCelebrate();

        @NotNull Feature.Identity<SoundBase> entityPiglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> entityPiglinDeath();

        @NotNull Feature.Identity<SoundBase> entityPiglinHurt();

        @NotNull Feature.Identity<SoundBase> entityPiglinJealous();

        @NotNull Feature.Identity<SoundBase> entityPiglinRetreat();

        @NotNull Feature.Identity<SoundBase> entityPiglinStep();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteAmbient();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteAngry();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteDeath();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteHurt();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteStep();

        @NotNull Feature.Identity<SoundBase> entityPillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityPillagerCelebrate();

        @NotNull Feature.Identity<SoundBase> entityPillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityPillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackCrit();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackKnockback();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackNodamage();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackStrong();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackSweep();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackWeak();

        @NotNull Feature.Identity<SoundBase> entityPlayerBigFall();

        @NotNull Feature.Identity<SoundBase> entityPlayerBreath();

        @NotNull Feature.Identity<SoundBase> entityPlayerBurp();

        @NotNull Feature.Identity<SoundBase> entityPlayerDeath();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurt();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtDrown();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtFreeze();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtSweetBerryBush();

        @NotNull Feature.Identity<SoundBase> entityPlayerLevelup();

        @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall();

        @NotNull Feature.Identity<SoundBase> entityPlayerSplash();

        @NotNull Feature.Identity<SoundBase> entityPlayerSplashHighSpeed();

        @NotNull Feature.Identity<SoundBase> entityPlayerSwim();

        @NotNull Feature.Identity<SoundBase> entityPlayerTeleport();

        @NotNull Feature.Identity<SoundBase> entityPolarBearAmbient();

        @NotNull Feature.Identity<SoundBase> entityPolarBearAmbientBaby();

        @NotNull Feature.Identity<SoundBase> entityPolarBearDeath();

        @NotNull Feature.Identity<SoundBase> entityPolarBearHurt();

        @NotNull Feature.Identity<SoundBase> entityPolarBearStep();

        @NotNull Feature.Identity<SoundBase> entityPolarBearWarning();

        @NotNull Feature.Identity<SoundBase> entityPufferFishBlowOut();

        @NotNull Feature.Identity<SoundBase> entityPufferFishBlowUp();

        @NotNull Feature.Identity<SoundBase> entityPufferFishDeath();

        @NotNull Feature.Identity<SoundBase> entityPufferFishFlop();

        @NotNull Feature.Identity<SoundBase> entityPufferFishHurt();

        @NotNull Feature.Identity<SoundBase> entityPufferFishSting();

        @NotNull Feature.Identity<SoundBase> entityRabbitAmbient();

        @NotNull Feature.Identity<SoundBase> entityRabbitAttack();

        @NotNull Feature.Identity<SoundBase> entityRabbitDeath();

        @NotNull Feature.Identity<SoundBase> entityRabbitHurt();

        @NotNull Feature.Identity<SoundBase> entityRabbitJump();

        @NotNull Feature.Identity<SoundBase> entityRavagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityRavagerAttack();

        @NotNull Feature.Identity<SoundBase> entityRavagerCelebrate();

        @NotNull Feature.Identity<SoundBase> entityRavagerDeath();

        @NotNull Feature.Identity<SoundBase> entityRavagerHurt();

        @NotNull Feature.Identity<SoundBase> entityRavagerRoar();

        @NotNull Feature.Identity<SoundBase> entityRavagerStep();

        @NotNull Feature.Identity<SoundBase> entityRavagerStunned();

        @NotNull Feature.Identity<SoundBase> entitySalmonAmbient();

        @NotNull Feature.Identity<SoundBase> entitySalmonDeath();

        @NotNull Feature.Identity<SoundBase> entitySalmonFlop();

        @NotNull Feature.Identity<SoundBase> entitySalmonHurt();

        @NotNull Feature.Identity<SoundBase> entitySheepAmbient();

        @NotNull Feature.Identity<SoundBase> entitySheepDeath();

        @NotNull Feature.Identity<SoundBase> entitySheepHurt();

        @NotNull Feature.Identity<SoundBase> entitySheepShear();

        @NotNull Feature.Identity<SoundBase> entitySheepStep();

        @NotNull Feature.Identity<SoundBase> entityShulkerAmbient();

        @NotNull Feature.Identity<SoundBase> entityShulkerClose();

        @NotNull Feature.Identity<SoundBase> entityShulkerDeath();

        @NotNull Feature.Identity<SoundBase> entityShulkerHurt();

        @NotNull Feature.Identity<SoundBase> entityShulkerHurtClosed();

        @NotNull Feature.Identity<SoundBase> entityShulkerOpen();

        @NotNull Feature.Identity<SoundBase> entityShulkerShoot();

        @NotNull Feature.Identity<SoundBase> entityShulkerTeleport();

        @NotNull Feature.Identity<SoundBase> entityShulkerBulletHit();

        @NotNull Feature.Identity<SoundBase> entityShulkerBulletHurt();

        @NotNull Feature.Identity<SoundBase> entitySilverfishAmbient();

        @NotNull Feature.Identity<SoundBase> entitySilverfishDeath();

        @NotNull Feature.Identity<SoundBase> entitySilverfishHurt();

        @NotNull Feature.Identity<SoundBase> entitySilverfishStep();

        @NotNull Feature.Identity<SoundBase> entitySkeletonAmbient();

        @NotNull Feature.Identity<SoundBase> entitySkeletonConvertedToStray();

        @NotNull Feature.Identity<SoundBase> entitySkeletonDeath();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHurt();

        @NotNull Feature.Identity<SoundBase> entitySkeletonShoot();

        @NotNull Feature.Identity<SoundBase> entitySkeletonStep();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbientWater();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseDeath();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseGallopWater();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseHurt();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseJumpWater();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseStepWater();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseSwim();

        @NotNull Feature.Identity<SoundBase> entitySlimeAttack();

        @NotNull Feature.Identity<SoundBase> entitySlimeDeath();

        @NotNull Feature.Identity<SoundBase> entitySlimeDeathSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeHurt();

        @NotNull Feature.Identity<SoundBase> entitySlimeHurtSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeJump();

        @NotNull Feature.Identity<SoundBase> entitySlimeJumpSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeSquish();

        @NotNull Feature.Identity<SoundBase> entitySlimeSquishSmall();

        @NotNull Feature.Identity<SoundBase> entitySnifferDeath();

        @NotNull Feature.Identity<SoundBase> entitySnifferDigging();

        @NotNull Feature.Identity<SoundBase> entitySnifferDiggingStop();

        @NotNull Feature.Identity<SoundBase> entitySnifferDropSeed();

        @NotNull Feature.Identity<SoundBase> entitySnifferEat();

        @NotNull Feature.Identity<SoundBase> entitySnifferHappy();

        @NotNull Feature.Identity<SoundBase> entitySnifferHurt();

        @NotNull Feature.Identity<SoundBase> entitySnifferIdle();

        @NotNull Feature.Identity<SoundBase> entitySnifferScenting();

        @NotNull Feature.Identity<SoundBase> entitySnifferSearching();

        @NotNull Feature.Identity<SoundBase> entitySnifferSniffing();

        @NotNull Feature.Identity<SoundBase> entitySnifferStep();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemShear();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemShoot();

        @NotNull Feature.Identity<SoundBase> entitySnowballThrow();

        @NotNull Feature.Identity<SoundBase> entitySpiderAmbient();

        @NotNull Feature.Identity<SoundBase> entitySpiderDeath();

        @NotNull Feature.Identity<SoundBase> entitySpiderHurt();

        @NotNull Feature.Identity<SoundBase> entitySpiderStep();

        @NotNull Feature.Identity<SoundBase> entitySplashPotionBreak();

        @NotNull Feature.Identity<SoundBase> entitySplashPotionThrow();

        @NotNull Feature.Identity<SoundBase> entitySquidAmbient();

        @NotNull Feature.Identity<SoundBase> entitySquidDeath();

        @NotNull Feature.Identity<SoundBase> entitySquidHurt();

        @NotNull Feature.Identity<SoundBase> entitySquidSquirt();

        @NotNull Feature.Identity<SoundBase> entityStrayAmbient();

        @NotNull Feature.Identity<SoundBase> entityStrayDeath();

        @NotNull Feature.Identity<SoundBase> entityStrayHurt();

        @NotNull Feature.Identity<SoundBase> entityStrayStep();

        @NotNull Feature.Identity<SoundBase> entityStriderAmbient();

        @NotNull Feature.Identity<SoundBase> entityStriderDeath();

        @NotNull Feature.Identity<SoundBase> entityStriderEat();

        @NotNull Feature.Identity<SoundBase> entityStriderHappy();

        @NotNull Feature.Identity<SoundBase> entityStriderHurt();

        @NotNull Feature.Identity<SoundBase> entityStriderRetreat();

        @NotNull Feature.Identity<SoundBase> entityStriderSaddle();

        @NotNull Feature.Identity<SoundBase> entityStriderStep();

        @NotNull Feature.Identity<SoundBase> entityStriderStepLava();

        @NotNull Feature.Identity<SoundBase> entityTadpoleDeath();

        @NotNull Feature.Identity<SoundBase> entityTadpoleFlop();

        @NotNull Feature.Identity<SoundBase> entityTadpoleGrowUp();

        @NotNull Feature.Identity<SoundBase> entityTadpoleHurt();

        @NotNull Feature.Identity<SoundBase> entityTntPrimed();

        @NotNull Feature.Identity<SoundBase> entityTropicalFishAmbient();

        @NotNull Feature.Identity<SoundBase> entityTropicalFishDeath();

        @NotNull Feature.Identity<SoundBase> entityTropicalFishFlop();

        @NotNull Feature.Identity<SoundBase> entityTropicalFishHurt();

        @NotNull Feature.Identity<SoundBase> entityTurtleAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityTurtleDeath();

        @NotNull Feature.Identity<SoundBase> entityTurtleDeathBaby();

        @NotNull Feature.Identity<SoundBase> entityTurtleEggBreak();

        @NotNull Feature.Identity<SoundBase> entityTurtleEggCrack();

        @NotNull Feature.Identity<SoundBase> entityTurtleEggHatch();

        @NotNull Feature.Identity<SoundBase> entityTurtleHurt();

        @NotNull Feature.Identity<SoundBase> entityTurtleHurtBaby();

        @NotNull Feature.Identity<SoundBase> entityTurtleLayEgg();

        @NotNull Feature.Identity<SoundBase> entityTurtleShamble();

        @NotNull Feature.Identity<SoundBase> entityTurtleShambleBaby();

        @NotNull Feature.Identity<SoundBase> entityTurtleSwim();

        @NotNull Feature.Identity<SoundBase> entityVexAmbient();

        @NotNull Feature.Identity<SoundBase> entityVexCharge();

        @NotNull Feature.Identity<SoundBase> entityVexDeath();

        @NotNull Feature.Identity<SoundBase> entityVexHurt();

        @NotNull Feature.Identity<SoundBase> entityVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityVillagerCelebrate();

        @NotNull Feature.Identity<SoundBase> entityVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityVillagerNo();

        @NotNull Feature.Identity<SoundBase> entityVillagerTrade();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkArmorer();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkButcher();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkCartographer();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkCleric();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkFarmer();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkFisherman();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkFletcher();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkLeatherworker();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkLibrarian();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkMason();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkShepherd();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkToolsmith();

        @NotNull Feature.Identity<SoundBase> entityVillagerWorkWeaponsmith();

        @NotNull Feature.Identity<SoundBase> entityVillagerYes();

        @NotNull Feature.Identity<SoundBase> entityVindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> entityVindicatorCelebrate();

        @NotNull Feature.Identity<SoundBase> entityVindicatorDeath();

        @NotNull Feature.Identity<SoundBase> entityVindicatorHurt();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderAmbient();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderDeath();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderDisappeared();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkMilk();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkPotion();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderHurt();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderNo();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderReappeared();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderTrade();

        @NotNull Feature.Identity<SoundBase> entityWanderingTraderYes();

        @NotNull Feature.Identity<SoundBase> entityWardenAgitated();

        @NotNull Feature.Identity<SoundBase> entityWardenAmbient();

        @NotNull Feature.Identity<SoundBase> entityWardenAngry();

        @NotNull Feature.Identity<SoundBase> entityWardenAttackImpact();

        @NotNull Feature.Identity<SoundBase> entityWardenDeath();

        @NotNull Feature.Identity<SoundBase> entityWardenDig();

        @NotNull Feature.Identity<SoundBase> entityWardenEmerge();

        @NotNull Feature.Identity<SoundBase> entityWardenHeartbeat();

        @NotNull Feature.Identity<SoundBase> entityWardenHurt();

        @NotNull Feature.Identity<SoundBase> entityWardenListening();

        @NotNull Feature.Identity<SoundBase> entityWardenListeningAngry();

        @NotNull Feature.Identity<SoundBase> entityWardenNearbyClose();

        @NotNull Feature.Identity<SoundBase> entityWardenNearbyCloser();

        @NotNull Feature.Identity<SoundBase> entityWardenNearbyClosest();

        @NotNull Feature.Identity<SoundBase> entityWardenRoar();

        @NotNull Feature.Identity<SoundBase> entityWardenSniff();

        @NotNull Feature.Identity<SoundBase> entityWardenSonicBoom();

        @NotNull Feature.Identity<SoundBase> entityWardenSonicCharge();

        @NotNull Feature.Identity<SoundBase> entityWardenStep();

        @NotNull Feature.Identity<SoundBase> entityWardenTendrilClicks();

        @NotNull Feature.Identity<SoundBase> entityWindChargeThrow();

        @NotNull Feature.Identity<SoundBase> entityWindChargeWindBurst();

        @NotNull Feature.Identity<SoundBase> entityWitchAmbient();

        @NotNull Feature.Identity<SoundBase> entityWitchCelebrate();

        @NotNull Feature.Identity<SoundBase> entityWitchDeath();

        @NotNull Feature.Identity<SoundBase> entityWitchDrink();

        @NotNull Feature.Identity<SoundBase> entityWitchHurt();

        @NotNull Feature.Identity<SoundBase> entityWitchThrow();

        @NotNull Feature.Identity<SoundBase> entityWitherAmbient();

        @NotNull Feature.Identity<SoundBase> entityWitherBreakBlock();

        @NotNull Feature.Identity<SoundBase> entityWitherDeath();

        @NotNull Feature.Identity<SoundBase> entityWitherHurt();

        @NotNull Feature.Identity<SoundBase> entityWitherShoot();

        @NotNull Feature.Identity<SoundBase> entityWitherSpawn();

        @NotNull Feature.Identity<SoundBase> entityWitherSkeletonAmbient();

        @NotNull Feature.Identity<SoundBase> entityWitherSkeletonDeath();

        @NotNull Feature.Identity<SoundBase> entityWitherSkeletonHurt();

        @NotNull Feature.Identity<SoundBase> entityWitherSkeletonStep();

        @NotNull Feature.Identity<SoundBase> entityWolfAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfPant();

        @NotNull Feature.Identity<SoundBase> entityWolfShake();

        @NotNull Feature.Identity<SoundBase> entityWolfStep();

        @NotNull Feature.Identity<SoundBase> entityWolfWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryPant();

        @NotNull Feature.Identity<SoundBase> entityWolfAngryWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfBigAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfBigDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfBigGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfBigHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfBigPant();

        @NotNull Feature.Identity<SoundBase> entityWolfBigWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfCuteAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfCuteDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfCuteGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfCuteHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfCutePant();

        @NotNull Feature.Identity<SoundBase> entityWolfCuteWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyPant();

        @NotNull Feature.Identity<SoundBase> entityWolfGrumpyWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinPant();

        @NotNull Feature.Identity<SoundBase> entityWolfPuglinWhine();

        @NotNull Feature.Identity<SoundBase> entityWolfSadAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfSadDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfSadGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfSadHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfSadPant();

        @NotNull Feature.Identity<SoundBase> entityWolfSadWhine();

        @NotNull Feature.Identity<SoundBase> entityZoglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityZoglinAngry();

        @NotNull Feature.Identity<SoundBase> entityZoglinAttack();

        @NotNull Feature.Identity<SoundBase> entityZoglinDeath();

        @NotNull Feature.Identity<SoundBase> entityZoglinHurt();

        @NotNull Feature.Identity<SoundBase> entityZoglinStep();

        @NotNull Feature.Identity<SoundBase> entityZombieAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieAttackIronDoor();

        @NotNull Feature.Identity<SoundBase> entityZombieAttackWoodenDoor();

        @NotNull Feature.Identity<SoundBase> entityZombieBreakWoodenDoor();

        @NotNull Feature.Identity<SoundBase> entityZombieConvertedToDrowned();

        @NotNull Feature.Identity<SoundBase> entityZombieDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieDestroyEgg();

        @NotNull Feature.Identity<SoundBase> entityZombieHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieInfect();

        @NotNull Feature.Identity<SoundBase> entityZombieStep();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinHurt();

        @NotNull Feature.Identity<SoundBase> eventMobEffectBadOmen();

        @NotNull Feature.Identity<SoundBase> eventMobEffectRaidOmen();

        @NotNull Feature.Identity<SoundBase> eventMobEffectTrialOmen();

        @NotNull Feature.Identity<SoundBase> eventRaidHorn();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipWolf();

        @NotNull Feature.Identity<SoundBase> itemArmorUnequipWolf();

        @NotNull Feature.Identity<SoundBase> itemAxeScrape();

        @NotNull Feature.Identity<SoundBase> itemAxeStrip();

        @NotNull Feature.Identity<SoundBase> itemAxeWaxOff();

        @NotNull Feature.Identity<SoundBase> itemBoneMealUse();

        @NotNull Feature.Identity<SoundBase> itemBookPageTurn();

        @NotNull Feature.Identity<SoundBase> itemBookPut();

        @NotNull Feature.Identity<SoundBase> itemBottleEmpty();

        @NotNull Feature.Identity<SoundBase> itemBottleFill();

        @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> itemBrushBrushingGeneric();

        @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravel();

        @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravelComplete();

        @NotNull Feature.Identity<SoundBase> itemBrushBrushingSand();

        @NotNull Feature.Identity<SoundBase> itemBrushBrushingSandComplete();

        @NotNull Feature.Identity<SoundBase> itemBucketEmpty();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyAxolotl();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyPowderSnow();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyTadpole();

        @NotNull Feature.Identity<SoundBase> itemBucketFill();

        @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl();

        @NotNull Feature.Identity<SoundBase> itemBucketFillFish();

        @NotNull Feature.Identity<SoundBase> itemBucketFillLava();

        @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow();

        @NotNull Feature.Identity<SoundBase> itemBucketFillTadpole();

        @NotNull Feature.Identity<SoundBase> itemBundleDropContents();

        @NotNull Feature.Identity<SoundBase> itemBundleInsert();

        @NotNull Feature.Identity<SoundBase> itemBundleInsertFail();

        @NotNull Feature.Identity<SoundBase> itemBundleRemoveOne();

        @NotNull Feature.Identity<SoundBase> itemChorusFruitTeleport();

        @NotNull Feature.Identity<SoundBase> itemCropPlant();

        @NotNull Feature.Identity<SoundBase> itemCrossbowHit();

        @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingEnd();

        @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingMiddle();

        @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingStart();

        @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge1();

        @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge2();

        @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge3();

        @NotNull Feature.Identity<SoundBase> itemCrossbowShoot();

        @NotNull Feature.Identity<SoundBase> itemDyeUse();

        @NotNull Feature.Identity<SoundBase> itemElytraFlying();

        @NotNull Feature.Identity<SoundBase> itemFirechargeUse();

        @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse();

        @NotNull Feature.Identity<SoundBase> itemGlowInkSacUse();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound0();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound1();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound2();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound3();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound4();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound5();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound6();

        @NotNull Feature.Identity<SoundBase> itemGoatHornSound7();

        @NotNull Feature.Identity<SoundBase> itemHoeTill();

        @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink();

        @NotNull Feature.Identity<SoundBase> itemHoneycombWaxOn();

        @NotNull Feature.Identity<SoundBase> itemHorseArmorUnequip();

        @NotNull Feature.Identity<SoundBase> itemInkSacUse();

        @NotNull Feature.Identity<SoundBase> itemLeadBreak();

        @NotNull Feature.Identity<SoundBase> itemLeadTied();

        @NotNull Feature.Identity<SoundBase> itemLeadUntied();

        @NotNull Feature.Identity<SoundBase> itemLlamaCarpetUnequip();

        @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashAir();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashGround();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashGroundHeavy();

        @NotNull Feature.Identity<SoundBase> itemNetherWartPlant();

        @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose();

        @NotNull Feature.Identity<SoundBase> itemSaddleUnequip();

        @NotNull Feature.Identity<SoundBase> itemShearsSnip();

        @NotNull Feature.Identity<SoundBase> itemShieldBlock();

        @NotNull Feature.Identity<SoundBase> itemShieldBreak();

        @NotNull Feature.Identity<SoundBase> itemShovelFlatten();

        @NotNull Feature.Identity<SoundBase> itemSpyglassStopUsing();

        @NotNull Feature.Identity<SoundBase> itemSpyglassUse();

        @NotNull Feature.Identity<SoundBase> itemTotemUse();

        @NotNull Feature.Identity<SoundBase> itemTridentHit();

        @NotNull Feature.Identity<SoundBase> itemTridentHitGround();

        @NotNull Feature.Identity<SoundBase> itemTridentReturn();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide1();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide2();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide3();

        @NotNull Feature.Identity<SoundBase> itemTridentThrow();

        @NotNull Feature.Identity<SoundBase> itemTridentThunder();

        @NotNull Feature.Identity<SoundBase> itemWolfArmorBreak();

        @NotNull Feature.Identity<SoundBase> itemWolfArmorCrack();

        @NotNull Feature.Identity<SoundBase> itemWolfArmorDamage();

        @NotNull Feature.Identity<SoundBase> itemWolfArmorRepair();

        @NotNull Feature.Identity<SoundBase> musicCreative();

        @NotNull Feature.Identity<SoundBase> musicCredits();

        @NotNull Feature.Identity<SoundBase> musicDragon();

        @NotNull Feature.Identity<SoundBase> musicEnd();

        @NotNull Feature.Identity<SoundBase> musicGame();

        @NotNull Feature.Identity<SoundBase> musicMenu();

        @NotNull Feature.Identity<SoundBase> musicNetherBasaltDeltas();

        @NotNull Feature.Identity<SoundBase> musicNetherCrimsonForest();

        @NotNull Feature.Identity<SoundBase> musicNetherNetherWastes();

        @NotNull Feature.Identity<SoundBase> musicNetherSoulSandValley();

        @NotNull Feature.Identity<SoundBase> musicNetherWarpedForest();

        @NotNull Feature.Identity<SoundBase> musicOverworldBadlands();

        @NotNull Feature.Identity<SoundBase> musicOverworldBambooJungle();

        @NotNull Feature.Identity<SoundBase> musicOverworldCherryGrove();

        @NotNull Feature.Identity<SoundBase> musicOverworldDeepDark();

        @NotNull Feature.Identity<SoundBase> musicOverworldDesert();

        @NotNull Feature.Identity<SoundBase> musicOverworldDripstoneCaves();

        @NotNull Feature.Identity<SoundBase> musicOverworldFlowerForest();

        @NotNull Feature.Identity<SoundBase> musicOverworldForest();

        @NotNull Feature.Identity<SoundBase> musicOverworldFrozenPeaks();

        @NotNull Feature.Identity<SoundBase> musicOverworldGrove();

        @NotNull Feature.Identity<SoundBase> musicOverworldJaggedPeaks();

        @NotNull Feature.Identity<SoundBase> musicOverworldJungle();

        @NotNull Feature.Identity<SoundBase> musicOverworldLushCaves();

        @NotNull Feature.Identity<SoundBase> musicOverworldMeadow();

        @NotNull Feature.Identity<SoundBase> musicOverworldOldGrowthTaiga();

        @NotNull Feature.Identity<SoundBase> musicOverworldSnowySlopes();

        @NotNull Feature.Identity<SoundBase> musicOverworldSparseJungle();

        @NotNull Feature.Identity<SoundBase> musicOverworldStonyPeaks();

        @NotNull Feature.Identity<SoundBase> musicOverworldSwamp();

        @NotNull Feature.Identity<SoundBase> musicUnderWater();

        @NotNull Feature.Identity<SoundBase> musicDisc11();

        @NotNull Feature.Identity<SoundBase> musicDisc13();

        @NotNull Feature.Identity<SoundBase> musicDisc5();

        @NotNull Feature.Identity<SoundBase> musicDiscBlocks();

        @NotNull Feature.Identity<SoundBase> musicDiscCat();

        @NotNull Feature.Identity<SoundBase> musicDiscChirp();

        @NotNull Feature.Identity<SoundBase> musicDiscCreator();

        @NotNull Feature.Identity<SoundBase> musicDiscCreatorMusicBox();

        @NotNull Feature.Identity<SoundBase> musicDiscFar();

        @NotNull Feature.Identity<SoundBase> musicDiscMall();

        @NotNull Feature.Identity<SoundBase> musicDiscMellohi();

        @NotNull Feature.Identity<SoundBase> musicDiscOtherside();

        @NotNull Feature.Identity<SoundBase> musicDiscPigstep();

        @NotNull Feature.Identity<SoundBase> musicDiscPrecipice();

        @NotNull Feature.Identity<SoundBase> musicDiscRelic();

        @NotNull Feature.Identity<SoundBase> musicDiscStal();

        @NotNull Feature.Identity<SoundBase> musicDiscStrad();

        @NotNull Feature.Identity<SoundBase> musicDiscTears();

        @NotNull Feature.Identity<SoundBase> musicDiscWait();

        @NotNull Feature.Identity<SoundBase> musicDiscWard();

        @NotNull Feature.Identity<SoundBase> particleSoulEscape();

        @NotNull Feature.Identity<SoundBase> uiButtonClick();

        @NotNull Feature.Identity<SoundBase> uiCartographyTableTakeResult();

        @NotNull Feature.Identity<SoundBase> uiHudBubblePop();

        @NotNull Feature.Identity<SoundBase> uiLoomSelectPattern();

        @NotNull Feature.Identity<SoundBase> uiLoomTakeResult();

        @NotNull Feature.Identity<SoundBase> uiStonecutterSelectRecipe();

        @NotNull Feature.Identity<SoundBase> uiStonecutterTakeResult();

        @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete();

        @NotNull Feature.Identity<SoundBase> uiToastIn();

        @NotNull Feature.Identity<SoundBase> uiToastOut();

        @NotNull Feature.Identity<SoundBase> weatherRain();

        @NotNull Feature.Identity<SoundBase> weatherRainAbove();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft1215Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksDriedGhast();

        @NotNull Feature.Identity<LootBase> entitiesHappyGhast();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1215Platform.Commands {

        @NotNull Feature.Identity<CommandBase> dialog();

        @NotNull Feature.Identity<CommandBase> version();

        @NotNull Feature.Identity<CommandBase> waypoint();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft1212Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> cameraDistance();

        @NotNull Feature.Identity<DataBase<Double>> waypointReceiveRange();

        @NotNull Feature.Identity<DataBase<Double>> waypointTransmitRange();

    }

    @ApiStatus.NonExtendable
    interface Properties extends Minecraft1215Platform.Properties {

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft1215Platform.Shaders {

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft1215Platform.Images {

        @Nullable Resource<Image> blockDriedGhastHydration0Bottom();

        @Nullable Resource<Image> blockDriedGhastHydration0East();

        @Nullable Resource<Image> blockDriedGhastHydration0North();

        @Nullable Resource<Image> blockDriedGhastHydration0South();

        @Nullable Resource<Image> blockDriedGhastHydration0Tentacles();

        @Nullable Resource<Image> blockDriedGhastHydration0Top();

        @Nullable Resource<Image> blockDriedGhastHydration0West();

        @Nullable Resource<Image> blockDriedGhastHydration1Bottom();

        @Nullable Resource<Image> blockDriedGhastHydration1East();

        @Nullable Resource<Image> blockDriedGhastHydration1North();

        @Nullable Resource<Image> blockDriedGhastHydration1South();

        @Nullable Resource<Image> blockDriedGhastHydration1Tentacles();

        @Nullable Resource<Image> blockDriedGhastHydration1Top();

        @Nullable Resource<Image> blockDriedGhastHydration1West();

        @Nullable Resource<Image> blockDriedGhastHydration2Bottom();

        @Nullable Resource<Image> blockDriedGhastHydration2East();

        @Nullable Resource<Image> blockDriedGhastHydration2North();

        @Nullable Resource<Image> blockDriedGhastHydration2South();

        @Nullable Resource<Image> blockDriedGhastHydration2Tentacles();

        @Nullable Resource<Image> blockDriedGhastHydration2Top();

        @Nullable Resource<Image> blockDriedGhastHydration2West();

        @Nullable Resource<Image> blockDriedGhastHydration3Bottom();

        @Nullable Resource<Image> blockDriedGhastHydration3East();

        @Nullable Resource<Image> blockDriedGhastHydration3North();

        @Nullable Resource<Image> blockDriedGhastHydration3South();

        @Nullable Resource<Image> blockDriedGhastHydration3Tentacles();

        @Nullable Resource<Image> blockDriedGhastHydration3Top();

        @Nullable Resource<Image> blockDriedGhastHydration3West();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyBlackHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyBlueHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyBrownHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyCyanHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyGrayHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyGreenHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyLightBlueHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyLightGrayHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyLimeHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyMagentaHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyOrangeHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyPinkHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyPurpleHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyRedHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyWhiteHarness();

        @Nullable Resource<Image> entityEquipmentHappyGhastBodyYellowHarness();

        @Nullable Resource<Image> entityGhastHappyGhast();

        @Nullable Resource<Image> entityGhastHappyGhastBaby();

        @Nullable Resource<Image> entityGhastHappyGhastRopes();

        @Nullable Resource<Image> guiSpritesDialogWarningButton();

        @Nullable Resource<Image> guiSpritesDialogWarningButtonDisabled();

        @Nullable Resource<Image> guiSpritesDialogWarningButtonHighlighted();

        @Nullable Resource<Image> guiSpritesHudLocatorBarArrowDown();

        @Nullable Resource<Image> guiSpritesHudLocatorBarArrowUp();

        @Nullable Resource<Image> guiSpritesHudLocatorBarBackground();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotBowtie();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault0();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault1();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault2();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault3();

        @Nullable Resource<Image> guiSpritesIconMusicNotes();

        @Nullable Resource<Image> guiSpritesToastNowPlaying();

        @Nullable Resource<Image> itemBlackHarness();

        @Nullable Resource<Image> itemBlueHarness();

        @Nullable Resource<Image> itemBrownHarness();

        @Nullable Resource<Image> itemCyanHarness();

        @Nullable Resource<Image> itemGrayHarness();

        @Nullable Resource<Image> itemGreenHarness();

        @Nullable Resource<Image> itemHappyGhastSpawnEgg();

        @Nullable Resource<Image> itemLightBlueHarness();

        @Nullable Resource<Image> itemLightGrayHarness();

        @Nullable Resource<Image> itemLimeHarness();

        @Nullable Resource<Image> itemMagentaHarness();

        @Nullable Resource<Image> itemMusicDiscTears();

        @Nullable Resource<Image> itemOrangeHarness();

        @Nullable Resource<Image> itemPinkHarness();

        @Nullable Resource<Image> itemPurpleHarness();

        @Nullable Resource<Image> itemRedHarness();

        @Nullable Resource<Image> itemWhiteHarness();

        @Nullable Resource<Image> itemYellowHarness();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1215Platform.Models {

        @Nullable Resource<Model> blockDriedGhast();

        @Nullable Resource<Model> blockDriedGhastHydration0();

        @Nullable Resource<Model> blockDriedGhastHydration1();

        @Nullable Resource<Model> blockDriedGhastHydration2();

        @Nullable Resource<Model> blockDriedGhastHydration3();

        @Nullable Resource<Model> itemBlackHarness();

        @Nullable Resource<Model> itemBlueHarness();

        @Nullable Resource<Model> itemBrownHarness();

        @Nullable Resource<Model> itemCyanHarness();

        @Nullable Resource<Model> itemGrayHarness();

        @Nullable Resource<Model> itemGreenHarness();

        @Nullable Resource<Model> itemHappyGhastSpawnEgg();

        @Nullable Resource<Model> itemLightBlueHarness();

        @Nullable Resource<Model> itemLightGrayHarness();

        @Nullable Resource<Model> itemLimeHarness();

        @Nullable Resource<Model> itemMagentaHarness();

        @Nullable Resource<Model> itemMusicDiscTears();

        @Nullable Resource<Model> itemOrangeHarness();

        @Nullable Resource<Model> itemPinkHarness();

        @Nullable Resource<Model> itemPurpleHarness();

        @Nullable Resource<Model> itemRedHarness();

        @Nullable Resource<Model> itemWhiteHarness();

        @Nullable Resource<Model> itemYellowHarness();

    }

    @ApiStatus.NonExtendable
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag air();

        @NotNull Feature.Tag allHangingSigns();

        @NotNull Feature.Tag allSigns();

        @NotNull Feature.Tag ancientCityReplaceable();

        @NotNull Feature.Tag animalsSpawnableOn();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag armadilloSpawnableOn();

        @NotNull Feature.Tag axolotlsSpawnableOn();

        @NotNull Feature.Tag azaleaGrowsOn();

        @NotNull Feature.Tag azaleaRootReplaceable();

        @NotNull Feature.Tag badlandsTerracotta();

        @NotNull Feature.Tag bambooBlocks();

        @NotNull Feature.Tag bambooPlantableOn();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag batsSpawnableOn();

        @NotNull Feature.Tag beaconBaseBlocks();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeAttractive();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag bigDripleafPlaceable();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelSandStepSoundBlocks();

        @NotNull Feature.Tag camelsSpawnableOn();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag ceilingHangingSigns();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag climbable();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag combinationStepSoundBlocks();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag concretePowder();

        @NotNull Feature.Tag convertableToMud();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag crystalSoundBlocks();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag dryVegetationMayPlaceOn();

        @NotNull Feature.Tag edibleForSheep();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag enchantmentPowerProvider();

        @NotNull Feature.Tag enchantmentPowerTransmitter();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag fallDamageResetting();

        @NotNull Feature.Tag featuresCannotReplace();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fire();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag foxesSpawnableOn();

        @NotNull Feature.Tag frogPreferJumpTo();

        @NotNull Feature.Tag frogsSpawnableOn();

        @NotNull Feature.Tag geodeInvalidBlocks();

        @NotNull Feature.Tag goatsSpawnableOn();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag guardedByPiglins();

        @NotNull Feature.Tag happyGhastAvoids();

        @NotNull Feature.Tag hoglinRepellents();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag incorrectForDiamondTool();

        @NotNull Feature.Tag incorrectForGoldTool();

        @NotNull Feature.Tag incorrectForIronTool();

        @NotNull Feature.Tag incorrectForNetheriteTool();

        @NotNull Feature.Tag incorrectForStoneTool();

        @NotNull Feature.Tag incorrectForWoodenTool();

        @NotNull Feature.Tag infiniburnEnd();

        @NotNull Feature.Tag infiniburnNether();

        @NotNull Feature.Tag infiniburnOverworld();

        @NotNull Feature.Tag insideStepSoundBlocks();

        @NotNull Feature.Tag invalidSpawnInside();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag lavaPoolStoneCannotReplace();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag lushGroundReplaceable();

        @NotNull Feature.Tag maintainsFarmland();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mangroveLogsCanGrowThrough();

        @NotNull Feature.Tag mangroveRootsCanGrowThrough();

        @NotNull Feature.Tag mineableAxe();

        @NotNull Feature.Tag mineableHoe();

        @NotNull Feature.Tag mineablePickaxe();

        @NotNull Feature.Tag mineableShovel();

        @NotNull Feature.Tag mobInteractableDoors();

        @NotNull Feature.Tag mooshroomsSpawnableOn();

        @NotNull Feature.Tag mossReplaceable();

        @NotNull Feature.Tag mushroomGrowBlock();

        @NotNull Feature.Tag needsDiamondTool();

        @NotNull Feature.Tag needsIronTool();

        @NotNull Feature.Tag needsStoneTool();

        @NotNull Feature.Tag netherCarverReplaceables();

        @NotNull Feature.Tag nylium();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag overworldCarverReplaceables();

        @NotNull Feature.Tag overworldNaturalLogs();

        @NotNull Feature.Tag paleOakLogs();

        @NotNull Feature.Tag parrotsSpawnableOn();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag polarBearsSpawnableOnAlternate();

        @NotNull Feature.Tag portals();

        @NotNull Feature.Tag pressurePlates();

        @NotNull Feature.Tag preventMobSpawningInside();

        @NotNull Feature.Tag rabbitsSpawnableOn();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag replaceable();

        @NotNull Feature.Tag replaceableByMushrooms();

        @NotNull Feature.Tag replaceableByTrees();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallDripleafPlaceable();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snapsGoatHorn();

        @NotNull Feature.Tag snifferDiggableBlock();

        @NotNull Feature.Tag snifferEggHatchBoost();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag snowLayerCanSurviveOn();

        @NotNull Feature.Tag snowLayerCannotSurviveOn();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag soulSpeedBlocks();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneButtons();

        @NotNull Feature.Tag stoneOreReplaceables();

        @NotNull Feature.Tag stonePressurePlates();

        @NotNull Feature.Tag striderWarmBlocks();

        @NotNull Feature.Tag swordEfficient();

        @NotNull Feature.Tag swordInstantlyMines();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trailRuinsReplaceable();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds();

        @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds();

        @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag unstableBottomCenter();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag vibrationResonators();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag wallHangingSigns();

        @NotNull Feature.Tag wallPostOverride();

        @NotNull Feature.Tag wallSigns();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag witherImmune();

        @NotNull Feature.Tag witherSummonBaseBlocks();

        @NotNull Feature.Tag wolvesSpawnableOn();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1215Platform.ItemTags {

        @NotNull Feature.Tag happyGhastFood();

        @NotNull Feature.Tag happyGhastTemptItems();

        @NotNull Feature.Tag harnesses();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1215Platform.EntityTags {

        @NotNull Feature.Tag canEquipHarness();

        @NotNull Feature.Tag followableFriendlyMobs();

    }

    @ApiStatus.NonExtendable
    interface SoundChannels extends Minecraft190Platform.SoundChannels {

        @Nullable Key<Key.SoundChannel> ui();

    }

}
