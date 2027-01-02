package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1210Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1205Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1205Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1205Platform.Particles particles();

    @NotNull Minecraft1205Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1205Platform.Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft1205Platform.Properties properties();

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

    @NotNull BiomeTags biomeTags();

    @NotNull StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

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
    interface Items extends Minecraft1205Platform.Items {

        @NotNull Feature.Identity<ItemBase> musicDiscCreator();

        @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox();

        @NotNull Feature.Identity<ItemBase> musicDiscPrecipice();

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

        @NotNull Feature.Identity<SoundBase> blockCropBreak();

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

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockFall();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockHit();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockDripstoneBlockStep();

        @NotNull Feature.Identity<SoundBase> blockEnchantmentTableUse();

        @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn();

        @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> blockEnderChestClose();

        @NotNull Feature.Identity<SoundBase> blockEnderChestOpen();

        @NotNull Feature.Identity<SoundBase> blockFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockFireAmbient();

        @NotNull Feature.Identity<SoundBase> blockFireExtinguish();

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

        @NotNull Feature.Identity<SoundBase> entityGoatScreamingHornBreak();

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

        @NotNull Feature.Identity<SoundBase> entityLeashKnotBreak();

        @NotNull Feature.Identity<SoundBase> entityLeashKnotPlace();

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

        @NotNull Feature.Identity<SoundBase> entityPufferFishAmbient();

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

        @NotNull Feature.Identity<SoundBase> entityWolfHowl();

        @NotNull Feature.Identity<SoundBase> entityWolfHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfPant();

        @NotNull Feature.Identity<SoundBase> entityWolfShake();

        @NotNull Feature.Identity<SoundBase> entityWolfStep();

        @NotNull Feature.Identity<SoundBase> entityWolfWhine();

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

        @NotNull Feature.Identity<SoundBase> itemGoatHornPlay();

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

        @NotNull Feature.Identity<SoundBase> itemInkSacUse();

        @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashAir();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashGround();

        @NotNull Feature.Identity<SoundBase> itemMaceSmashGroundHeavy();

        @NotNull Feature.Identity<SoundBase> itemNetherWartPlant();

        @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose();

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

        @NotNull Feature.Identity<SoundBase> musicDiscWait();

        @NotNull Feature.Identity<SoundBase> musicDiscWard();

        @NotNull Feature.Identity<SoundBase> particleSoulEscape();

        @NotNull Feature.Identity<SoundBase> uiButtonClick();

        @NotNull Feature.Identity<SoundBase> uiCartographyTableTakeResult();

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
    interface Decorations extends Minecraft1202Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> endPlatform();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft1200Platform.Structures {

        @NotNull Feature.Identity<StructureBase> trialChambers();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft1205Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft1205Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericBurningTime();

        @NotNull Feature.Identity<DataBase<Double>> genericExplosionKnockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> genericMovementEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> genericOxygenBonus();

        @NotNull Feature.Identity<DataBase<Double>> genericWaterMovementEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> playerMiningEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> playerSneakingSpeed();

        @NotNull Feature.Identity<DataBase<Double>> playerSubmergedMiningSpeed();

        @NotNull Feature.Identity<DataBase<Double>> playerSweepingDamageRatio();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionColorLightmap();

        @Nullable Resource<Shader> positionColorTexLightmap();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeArmorCutoutNoCull();

        @Nullable Resource<Shader> rendertypeArmorEntityGlint();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeBreezeWind();

        @Nullable Resource<Shader> rendertypeClouds();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeCutout();

        @Nullable Resource<Shader> rendertypeCutoutMipped();

        @Nullable Resource<Shader> rendertypeEndGateway();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEnergySwirl();

        @Nullable Resource<Shader> rendertypeEntityAlpha();

        @Nullable Resource<Shader> rendertypeEntityCutout();

        @Nullable Resource<Shader> rendertypeEntityCutoutNoCull();

        @Nullable Resource<Shader> rendertypeEntityCutoutNoCullZOffset();

        @Nullable Resource<Shader> rendertypeEntityDecal();

        @Nullable Resource<Shader> rendertypeEntityGlint();

        @Nullable Resource<Shader> rendertypeEntityGlintDirect();

        @Nullable Resource<Shader> rendertypeEntityNoOutline();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeEntitySmoothCutout();

        @Nullable Resource<Shader> rendertypeEntitySolid();

        @Nullable Resource<Shader> rendertypeEntityTranslucent();

        @Nullable Resource<Shader> rendertypeEntityTranslucentCull();

        @Nullable Resource<Shader> rendertypeEntityTranslucentEmissive();

        @Nullable Resource<Shader> rendertypeEyes();

        @Nullable Resource<Shader> rendertypeGlint();

        @Nullable Resource<Shader> rendertypeGlintTranslucent();

        @Nullable Resource<Shader> rendertypeGui();

        @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay();

        @Nullable Resource<Shader> rendertypeGuiOverlay();

        @Nullable Resource<Shader> rendertypeGuiTextHighlight();

        @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeSolid();

        @Nullable Resource<Shader> rendertypeText();

        @Nullable Resource<Shader> rendertypeTextBackground();

        @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough();

        @Nullable Resource<Shader> rendertypeTextIntensity();

        @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough();

        @Nullable Resource<Shader> rendertypeTextSeeThrough();

        @Nullable Resource<Shader> rendertypeTranslucent();

        @Nullable Resource<Shader> rendertypeTranslucentMovingBlock();

        @Nullable Resource<Shader> rendertypeTripwire();

        @Nullable Resource<Shader> rendertypeWaterMask();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAcaciaDoorBottom();

        @Nullable Resource<Image> blockAcaciaDoorTop();

        @Nullable Resource<Image> blockAcaciaLeaves();

        @Nullable Resource<Image> blockAcaciaLog();

        @Nullable Resource<Image> blockAcaciaLogTop();

        @Nullable Resource<Image> blockAcaciaPlanks();

        @Nullable Resource<Image> blockAcaciaSapling();

        @Nullable Resource<Image> blockAcaciaTrapdoor();

        @Nullable Resource<Image> blockActivatorRail();

        @Nullable Resource<Image> blockActivatorRailOn();

        @Nullable Resource<Image> blockAllium();

        @Nullable Resource<Image> blockAmethystBlock();

        @Nullable Resource<Image> blockAmethystCluster();

        @Nullable Resource<Image> blockAncientDebrisSide();

        @Nullable Resource<Image> blockAncientDebrisTop();

        @Nullable Resource<Image> blockAndesite();

        @Nullable Resource<Image> blockAnvil();

        @Nullable Resource<Image> blockAnvilTop();

        @Nullable Resource<Image> blockAttachedMelonStem();

        @Nullable Resource<Image> blockAttachedPumpkinStem();

        @Nullable Resource<Image> blockAzaleaLeaves();

        @Nullable Resource<Image> blockAzaleaPlant();

        @Nullable Resource<Image> blockAzaleaSide();

        @Nullable Resource<Image> blockAzaleaTop();

        @Nullable Resource<Image> blockAzureBluet();

        @Nullable Resource<Image> blockBambooBlock();

        @Nullable Resource<Image> blockBambooBlockTop();

        @Nullable Resource<Image> blockBambooDoorBottom();

        @Nullable Resource<Image> blockBambooDoorTop();

        @Nullable Resource<Image> blockBambooFence();

        @Nullable Resource<Image> blockBambooFenceGate();

        @Nullable Resource<Image> blockBambooFenceGateParticle();

        @Nullable Resource<Image> blockBambooFenceParticle();

        @Nullable Resource<Image> blockBambooLargeLeaves();

        @Nullable Resource<Image> blockBambooMosaic();

        @Nullable Resource<Image> blockBambooPlanks();

        @Nullable Resource<Image> blockBambooSingleleaf();

        @Nullable Resource<Image> blockBambooSmallLeaves();

        @Nullable Resource<Image> blockBambooStage0();

        @Nullable Resource<Image> blockBambooStalk();

        @Nullable Resource<Image> blockBambooTrapdoor();

        @Nullable Resource<Image> blockBarrelBottom();

        @Nullable Resource<Image> blockBarrelSide();

        @Nullable Resource<Image> blockBarrelTop();

        @Nullable Resource<Image> blockBarrelTopOpen();

        @Nullable Resource<Image> blockBasaltSide();

        @Nullable Resource<Image> blockBasaltTop();

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedrock();

        @Nullable Resource<Image> blockBeeNestBottom();

        @Nullable Resource<Image> blockBeeNestFront();

        @Nullable Resource<Image> blockBeeNestFrontHoney();

        @Nullable Resource<Image> blockBeeNestSide();

        @Nullable Resource<Image> blockBeeNestTop();

        @Nullable Resource<Image> blockBeehiveEnd();

        @Nullable Resource<Image> blockBeehiveFront();

        @Nullable Resource<Image> blockBeehiveFrontHoney();

        @Nullable Resource<Image> blockBeehiveSide();

        @Nullable Resource<Image> blockBeetrootsStage0();

        @Nullable Resource<Image> blockBeetrootsStage1();

        @Nullable Resource<Image> blockBeetrootsStage2();

        @Nullable Resource<Image> blockBeetrootsStage3();

        @Nullable Resource<Image> blockBellBottom();

        @Nullable Resource<Image> blockBellSide();

        @Nullable Resource<Image> blockBellTop();

        @Nullable Resource<Image> blockBigDripleafSide();

        @Nullable Resource<Image> blockBigDripleafStem();

        @Nullable Resource<Image> blockBigDripleafTip();

        @Nullable Resource<Image> blockBigDripleafTop();

        @Nullable Resource<Image> blockBirchDoorBottom();

        @Nullable Resource<Image> blockBirchDoorTop();

        @Nullable Resource<Image> blockBirchLeaves();

        @Nullable Resource<Image> blockBirchLog();

        @Nullable Resource<Image> blockBirchLogTop();

        @Nullable Resource<Image> blockBirchPlanks();

        @Nullable Resource<Image> blockBirchSapling();

        @Nullable Resource<Image> blockBirchTrapdoor();

        @Nullable Resource<Image> blockBlackCandle();

        @Nullable Resource<Image> blockBlackCandleLit();

        @Nullable Resource<Image> blockBlackConcrete();

        @Nullable Resource<Image> blockBlackConcretePowder();

        @Nullable Resource<Image> blockBlackGlazedTerracotta();

        @Nullable Resource<Image> blockBlackShulkerBox();

        @Nullable Resource<Image> blockBlackStainedGlass();

        @Nullable Resource<Image> blockBlackStainedGlassPaneTop();

        @Nullable Resource<Image> blockBlackTerracotta();

        @Nullable Resource<Image> blockBlackWool();

        @Nullable Resource<Image> blockBlackstone();

        @Nullable Resource<Image> blockBlackstoneTop();

        @Nullable Resource<Image> blockBlastFurnaceFront();

        @Nullable Resource<Image> blockBlastFurnaceFrontOn();

        @Nullable Resource<Image> blockBlastFurnaceSide();

        @Nullable Resource<Image> blockBlastFurnaceTop();

        @Nullable Resource<Image> blockBlueCandle();

        @Nullable Resource<Image> blockBlueCandleLit();

        @Nullable Resource<Image> blockBlueConcrete();

        @Nullable Resource<Image> blockBlueConcretePowder();

        @Nullable Resource<Image> blockBlueGlazedTerracotta();

        @Nullable Resource<Image> blockBlueIce();

        @Nullable Resource<Image> blockBlueOrchid();

        @Nullable Resource<Image> blockBlueShulkerBox();

        @Nullable Resource<Image> blockBlueStainedGlass();

        @Nullable Resource<Image> blockBlueStainedGlassPaneTop();

        @Nullable Resource<Image> blockBlueTerracotta();

        @Nullable Resource<Image> blockBlueWool();

        @Nullable Resource<Image> blockBoneBlockSide();

        @Nullable Resource<Image> blockBoneBlockTop();

        @Nullable Resource<Image> blockBookshelf();

        @Nullable Resource<Image> blockBrainCoral();

        @Nullable Resource<Image> blockBrainCoralBlock();

        @Nullable Resource<Image> blockBrainCoralFan();

        @Nullable Resource<Image> blockBrewingStand();

        @Nullable Resource<Image> blockBrewingStandBase();

        @Nullable Resource<Image> blockBricks();

        @Nullable Resource<Image> blockBrownCandle();

        @Nullable Resource<Image> blockBrownCandleLit();

        @Nullable Resource<Image> blockBrownConcrete();

        @Nullable Resource<Image> blockBrownConcretePowder();

        @Nullable Resource<Image> blockBrownGlazedTerracotta();

        @Nullable Resource<Image> blockBrownMushroom();

        @Nullable Resource<Image> blockBrownMushroomBlock();

        @Nullable Resource<Image> blockBrownShulkerBox();

        @Nullable Resource<Image> blockBrownStainedGlass();

        @Nullable Resource<Image> blockBrownStainedGlassPaneTop();

        @Nullable Resource<Image> blockBrownTerracotta();

        @Nullable Resource<Image> blockBrownWool();

        @Nullable Resource<Image> blockBubbleCoral();

        @Nullable Resource<Image> blockBubbleCoralBlock();

        @Nullable Resource<Image> blockBubbleCoralFan();

        @Nullable Resource<Image> blockBuddingAmethyst();

        @Nullable Resource<Image> blockCactusBottom();

        @Nullable Resource<Image> blockCactusSide();

        @Nullable Resource<Image> blockCactusTop();

        @Nullable Resource<Image> blockCakeBottom();

        @Nullable Resource<Image> blockCakeInner();

        @Nullable Resource<Image> blockCakeSide();

        @Nullable Resource<Image> blockCakeTop();

        @Nullable Resource<Image> blockCalcite();

        @Nullable Resource<Image> blockCalibratedSculkSensorAmethyst();

        @Nullable Resource<Image> blockCalibratedSculkSensorInputSide();

        @Nullable Resource<Image> blockCalibratedSculkSensorTop();

        @Nullable Resource<Image> blockCampfireFire();

        @Nullable Resource<Image> blockCampfireLog();

        @Nullable Resource<Image> blockCampfireLogLit();

        @Nullable Resource<Image> blockCandle();

        @Nullable Resource<Image> blockCandleLit();

        @Nullable Resource<Image> blockCarrotsStage0();

        @Nullable Resource<Image> blockCarrotsStage1();

        @Nullable Resource<Image> blockCarrotsStage2();

        @Nullable Resource<Image> blockCarrotsStage3();

        @Nullable Resource<Image> blockCartographyTableSide1();

        @Nullable Resource<Image> blockCartographyTableSide2();

        @Nullable Resource<Image> blockCartographyTableSide3();

        @Nullable Resource<Image> blockCartographyTableTop();

        @Nullable Resource<Image> blockCarvedPumpkin();

        @Nullable Resource<Image> blockCauldronBottom();

        @Nullable Resource<Image> blockCauldronInner();

        @Nullable Resource<Image> blockCauldronSide();

        @Nullable Resource<Image> blockCauldronTop();

        @Nullable Resource<Image> blockCaveVines();

        @Nullable Resource<Image> blockCaveVinesLit();

        @Nullable Resource<Image> blockCaveVinesPlant();

        @Nullable Resource<Image> blockCaveVinesPlantLit();

        @Nullable Resource<Image> blockChain();

        @Nullable Resource<Image> blockChainCommandBlockBack();

        @Nullable Resource<Image> blockChainCommandBlockConditional();

        @Nullable Resource<Image> blockChainCommandBlockFront();

        @Nullable Resource<Image> blockChainCommandBlockSide();

        @Nullable Resource<Image> blockCherryDoorBottom();

        @Nullable Resource<Image> blockCherryDoorTop();

        @Nullable Resource<Image> blockCherryLeaves();

        @Nullable Resource<Image> blockCherryLog();

        @Nullable Resource<Image> blockCherryLogTop();

        @Nullable Resource<Image> blockCherryPlanks();

        @Nullable Resource<Image> blockCherrySapling();

        @Nullable Resource<Image> blockCherryTrapdoor();

        @Nullable Resource<Image> blockChippedAnvilTop();

        @Nullable Resource<Image> blockChiseledBookshelfEmpty();

        @Nullable Resource<Image> blockChiseledBookshelfOccupied();

        @Nullable Resource<Image> blockChiseledBookshelfSide();

        @Nullable Resource<Image> blockChiseledBookshelfTop();

        @Nullable Resource<Image> blockChiseledCopper();

        @Nullable Resource<Image> blockChiseledDeepslate();

        @Nullable Resource<Image> blockChiseledNetherBricks();

        @Nullable Resource<Image> blockChiseledPolishedBlackstone();

        @Nullable Resource<Image> blockChiseledQuartzBlock();

        @Nullable Resource<Image> blockChiseledQuartzBlockTop();

        @Nullable Resource<Image> blockChiseledRedSandstone();

        @Nullable Resource<Image> blockChiseledSandstone();

        @Nullable Resource<Image> blockChiseledStoneBricks();

        @Nullable Resource<Image> blockChiseledTuff();

        @Nullable Resource<Image> blockChiseledTuffBricks();

        @Nullable Resource<Image> blockChiseledTuffBricksTop();

        @Nullable Resource<Image> blockChiseledTuffTop();

        @Nullable Resource<Image> blockChorusFlower();

        @Nullable Resource<Image> blockChorusFlowerDead();

        @Nullable Resource<Image> blockChorusPlant();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCoarseDirt();

        @Nullable Resource<Image> blockCobbledDeepslate();

        @Nullable Resource<Image> blockCobblestone();

        @Nullable Resource<Image> blockCobweb();

        @Nullable Resource<Image> blockCocoaStage0();

        @Nullable Resource<Image> blockCocoaStage1();

        @Nullable Resource<Image> blockCocoaStage2();

        @Nullable Resource<Image> blockCommandBlockBack();

        @Nullable Resource<Image> blockCommandBlockConditional();

        @Nullable Resource<Image> blockCommandBlockFront();

        @Nullable Resource<Image> blockCommandBlockSide();

        @Nullable Resource<Image> blockComparator();

        @Nullable Resource<Image> blockComparatorOn();

        @Nullable Resource<Image> blockComposterBottom();

        @Nullable Resource<Image> blockComposterCompost();

        @Nullable Resource<Image> blockComposterReady();

        @Nullable Resource<Image> blockComposterSide();

        @Nullable Resource<Image> blockComposterTop();

        @Nullable Resource<Image> blockConduit();

        @Nullable Resource<Image> blockCopperBlock();

        @Nullable Resource<Image> blockCopperBulb();

        @Nullable Resource<Image> blockCopperBulbLit();

        @Nullable Resource<Image> blockCopperBulbLitPowered();

        @Nullable Resource<Image> blockCopperBulbPowered();

        @Nullable Resource<Image> blockCopperDoorBottom();

        @Nullable Resource<Image> blockCopperDoorTop();

        @Nullable Resource<Image> blockCopperGrate();

        @Nullable Resource<Image> blockCopperOre();

        @Nullable Resource<Image> blockCopperTrapdoor();

        @Nullable Resource<Image> blockCornflower();

        @Nullable Resource<Image> blockCrackedDeepslateBricks();

        @Nullable Resource<Image> blockCrackedDeepslateTiles();

        @Nullable Resource<Image> blockCrackedNetherBricks();

        @Nullable Resource<Image> blockCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Image> blockCrackedStoneBricks();

        @Nullable Resource<Image> blockCrafterBottom();

        @Nullable Resource<Image> blockCrafterEast();

        @Nullable Resource<Image> blockCrafterEastCrafting();

        @Nullable Resource<Image> blockCrafterEastTriggered();

        @Nullable Resource<Image> blockCrafterNorth();

        @Nullable Resource<Image> blockCrafterNorthCrafting();

        @Nullable Resource<Image> blockCrafterSouth();

        @Nullable Resource<Image> blockCrafterSouthTriggered();

        @Nullable Resource<Image> blockCrafterTop();

        @Nullable Resource<Image> blockCrafterTopCrafting();

        @Nullable Resource<Image> blockCrafterTopTriggered();

        @Nullable Resource<Image> blockCrafterWest();

        @Nullable Resource<Image> blockCrafterWestCrafting();

        @Nullable Resource<Image> blockCrafterWestTriggered();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockCrimsonDoorBottom();

        @Nullable Resource<Image> blockCrimsonDoorTop();

        @Nullable Resource<Image> blockCrimsonFungus();

        @Nullable Resource<Image> blockCrimsonNylium();

        @Nullable Resource<Image> blockCrimsonNyliumSide();

        @Nullable Resource<Image> blockCrimsonPlanks();

        @Nullable Resource<Image> blockCrimsonRoots();

        @Nullable Resource<Image> blockCrimsonRootsPot();

        @Nullable Resource<Image> blockCrimsonStem();

        @Nullable Resource<Image> blockCrimsonStemTop();

        @Nullable Resource<Image> blockCrimsonTrapdoor();

        @Nullable Resource<Image> blockCryingObsidian();

        @Nullable Resource<Image> blockCutCopper();

        @Nullable Resource<Image> blockCutRedSandstone();

        @Nullable Resource<Image> blockCutSandstone();

        @Nullable Resource<Image> blockCyanCandle();

        @Nullable Resource<Image> blockCyanCandleLit();

        @Nullable Resource<Image> blockCyanConcrete();

        @Nullable Resource<Image> blockCyanConcretePowder();

        @Nullable Resource<Image> blockCyanGlazedTerracotta();

        @Nullable Resource<Image> blockCyanShulkerBox();

        @Nullable Resource<Image> blockCyanStainedGlass();

        @Nullable Resource<Image> blockCyanStainedGlassPaneTop();

        @Nullable Resource<Image> blockCyanTerracotta();

        @Nullable Resource<Image> blockCyanWool();

        @Nullable Resource<Image> blockDamagedAnvilTop();

        @Nullable Resource<Image> blockDandelion();

        @Nullable Resource<Image> blockDarkOakDoorBottom();

        @Nullable Resource<Image> blockDarkOakDoorTop();

        @Nullable Resource<Image> blockDarkOakLeaves();

        @Nullable Resource<Image> blockDarkOakLog();

        @Nullable Resource<Image> blockDarkOakLogTop();

        @Nullable Resource<Image> blockDarkOakPlanks();

        @Nullable Resource<Image> blockDarkOakSapling();

        @Nullable Resource<Image> blockDarkOakTrapdoor();

        @Nullable Resource<Image> blockDarkPrismarine();

        @Nullable Resource<Image> blockDaylightDetectorInvertedTop();

        @Nullable Resource<Image> blockDaylightDetectorSide();

        @Nullable Resource<Image> blockDaylightDetectorTop();

        @Nullable Resource<Image> blockDeadBrainCoral();

        @Nullable Resource<Image> blockDeadBrainCoralBlock();

        @Nullable Resource<Image> blockDeadBrainCoralFan();

        @Nullable Resource<Image> blockDeadBubbleCoral();

        @Nullable Resource<Image> blockDeadBubbleCoralBlock();

        @Nullable Resource<Image> blockDeadBubbleCoralFan();

        @Nullable Resource<Image> blockDeadBush();

        @Nullable Resource<Image> blockDeadFireCoral();

        @Nullable Resource<Image> blockDeadFireCoralBlock();

        @Nullable Resource<Image> blockDeadFireCoralFan();

        @Nullable Resource<Image> blockDeadHornCoral();

        @Nullable Resource<Image> blockDeadHornCoralBlock();

        @Nullable Resource<Image> blockDeadHornCoralFan();

        @Nullable Resource<Image> blockDeadTubeCoral();

        @Nullable Resource<Image> blockDeadTubeCoralBlock();

        @Nullable Resource<Image> blockDeadTubeCoralFan();

        @Nullable Resource<Image> blockDebug();

        @Nullable Resource<Image> blockDebug2();

        @Nullable Resource<Image> blockDeepslate();

        @Nullable Resource<Image> blockDeepslateBricks();

        @Nullable Resource<Image> blockDeepslateCoalOre();

        @Nullable Resource<Image> blockDeepslateCopperOre();

        @Nullable Resource<Image> blockDeepslateDiamondOre();

        @Nullable Resource<Image> blockDeepslateEmeraldOre();

        @Nullable Resource<Image> blockDeepslateGoldOre();

        @Nullable Resource<Image> blockDeepslateIronOre();

        @Nullable Resource<Image> blockDeepslateLapisOre();

        @Nullable Resource<Image> blockDeepslateRedstoneOre();

        @Nullable Resource<Image> blockDeepslateTiles();

        @Nullable Resource<Image> blockDeepslateTop();

        @Nullable Resource<Image> blockDestroyStage0();

        @Nullable Resource<Image> blockDestroyStage1();

        @Nullable Resource<Image> blockDestroyStage2();

        @Nullable Resource<Image> blockDestroyStage3();

        @Nullable Resource<Image> blockDestroyStage4();

        @Nullable Resource<Image> blockDestroyStage5();

        @Nullable Resource<Image> blockDestroyStage6();

        @Nullable Resource<Image> blockDestroyStage7();

        @Nullable Resource<Image> blockDestroyStage8();

        @Nullable Resource<Image> blockDestroyStage9();

        @Nullable Resource<Image> blockDetectorRail();

        @Nullable Resource<Image> blockDetectorRailOn();

        @Nullable Resource<Image> blockDiamondBlock();

        @Nullable Resource<Image> blockDiamondOre();

        @Nullable Resource<Image> blockDiorite();

        @Nullable Resource<Image> blockDirt();

        @Nullable Resource<Image> blockDirtPathSide();

        @Nullable Resource<Image> blockDirtPathTop();

        @Nullable Resource<Image> blockDispenserFront();

        @Nullable Resource<Image> blockDispenserFrontVertical();

        @Nullable Resource<Image> blockDragonEgg();

        @Nullable Resource<Image> blockDriedKelpBottom();

        @Nullable Resource<Image> blockDriedKelpSide();

        @Nullable Resource<Image> blockDriedKelpTop();

        @Nullable Resource<Image> blockDripstoneBlock();

        @Nullable Resource<Image> blockDropperFront();

        @Nullable Resource<Image> blockDropperFrontVertical();

        @Nullable Resource<Image> blockEmeraldBlock();

        @Nullable Resource<Image> blockEmeraldOre();

        @Nullable Resource<Image> blockEnchantingTableBottom();

        @Nullable Resource<Image> blockEnchantingTableSide();

        @Nullable Resource<Image> blockEnchantingTableTop();

        @Nullable Resource<Image> blockEndPortalFrameEye();

        @Nullable Resource<Image> blockEndPortalFrameSide();

        @Nullable Resource<Image> blockEndPortalFrameTop();

        @Nullable Resource<Image> blockEndRod();

        @Nullable Resource<Image> blockEndStone();

        @Nullable Resource<Image> blockEndStoneBricks();

        @Nullable Resource<Image> blockExposedChiseledCopper();

        @Nullable Resource<Image> blockExposedCopper();

        @Nullable Resource<Image> blockExposedCopperBulb();

        @Nullable Resource<Image> blockExposedCopperBulbLit();

        @Nullable Resource<Image> blockExposedCopperBulbLitPowered();

        @Nullable Resource<Image> blockExposedCopperBulbPowered();

        @Nullable Resource<Image> blockExposedCopperDoorBottom();

        @Nullable Resource<Image> blockExposedCopperDoorTop();

        @Nullable Resource<Image> blockExposedCopperGrate();

        @Nullable Resource<Image> blockExposedCopperTrapdoor();

        @Nullable Resource<Image> blockExposedCutCopper();

        @Nullable Resource<Image> blockFarmland();

        @Nullable Resource<Image> blockFarmlandMoist();

        @Nullable Resource<Image> blockFern();

        @Nullable Resource<Image> blockFire0();

        @Nullable Resource<Image> blockFire1();

        @Nullable Resource<Image> blockFireCoral();

        @Nullable Resource<Image> blockFireCoralBlock();

        @Nullable Resource<Image> blockFireCoralFan();

        @Nullable Resource<Image> blockFletchingTableFront();

        @Nullable Resource<Image> blockFletchingTableSide();

        @Nullable Resource<Image> blockFletchingTableTop();

        @Nullable Resource<Image> blockFlowerPot();

        @Nullable Resource<Image> blockFloweringAzaleaLeaves();

        @Nullable Resource<Image> blockFloweringAzaleaSide();

        @Nullable Resource<Image> blockFloweringAzaleaTop();

        @Nullable Resource<Image> blockFrogspawn();

        @Nullable Resource<Image> blockFrostedIce0();

        @Nullable Resource<Image> blockFrostedIce1();

        @Nullable Resource<Image> blockFrostedIce2();

        @Nullable Resource<Image> blockFrostedIce3();

        @Nullable Resource<Image> blockFurnaceFront();

        @Nullable Resource<Image> blockFurnaceFrontOn();

        @Nullable Resource<Image> blockFurnaceSide();

        @Nullable Resource<Image> blockFurnaceTop();

        @Nullable Resource<Image> blockGildedBlackstone();

        @Nullable Resource<Image> blockGlass();

        @Nullable Resource<Image> blockGlassPaneTop();

        @Nullable Resource<Image> blockGlowItemFrame();

        @Nullable Resource<Image> blockGlowLichen();

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

        @Nullable Resource<Image> blockGranite();

        @Nullable Resource<Image> blockGrassBlockSide();

        @Nullable Resource<Image> blockGrassBlockSideOverlay();

        @Nullable Resource<Image> blockGrassBlockSnow();

        @Nullable Resource<Image> blockGrassBlockTop();

        @Nullable Resource<Image> blockGravel();

        @Nullable Resource<Image> blockGrayCandle();

        @Nullable Resource<Image> blockGrayCandleLit();

        @Nullable Resource<Image> blockGrayConcrete();

        @Nullable Resource<Image> blockGrayConcretePowder();

        @Nullable Resource<Image> blockGrayGlazedTerracotta();

        @Nullable Resource<Image> blockGrayShulkerBox();

        @Nullable Resource<Image> blockGrayStainedGlass();

        @Nullable Resource<Image> blockGrayStainedGlassPaneTop();

        @Nullable Resource<Image> blockGrayTerracotta();

        @Nullable Resource<Image> blockGrayWool();

        @Nullable Resource<Image> blockGreenCandle();

        @Nullable Resource<Image> blockGreenCandleLit();

        @Nullable Resource<Image> blockGreenConcrete();

        @Nullable Resource<Image> blockGreenConcretePowder();

        @Nullable Resource<Image> blockGreenGlazedTerracotta();

        @Nullable Resource<Image> blockGreenShulkerBox();

        @Nullable Resource<Image> blockGreenStainedGlass();

        @Nullable Resource<Image> blockGreenStainedGlassPaneTop();

        @Nullable Resource<Image> blockGreenTerracotta();

        @Nullable Resource<Image> blockGreenWool();

        @Nullable Resource<Image> blockGrindstonePivot();

        @Nullable Resource<Image> blockGrindstoneRound();

        @Nullable Resource<Image> blockGrindstoneSide();

        @Nullable Resource<Image> blockHangingRoots();

        @Nullable Resource<Image> blockHayBlockSide();

        @Nullable Resource<Image> blockHayBlockTop();

        @Nullable Resource<Image> blockHeavyCore();

        @Nullable Resource<Image> blockHoneyBlockBottom();

        @Nullable Resource<Image> blockHoneyBlockSide();

        @Nullable Resource<Image> blockHoneyBlockTop();

        @Nullable Resource<Image> blockHoneycombBlock();

        @Nullable Resource<Image> blockHopperInside();

        @Nullable Resource<Image> blockHopperOutside();

        @Nullable Resource<Image> blockHopperTop();

        @Nullable Resource<Image> blockHornCoral();

        @Nullable Resource<Image> blockHornCoralBlock();

        @Nullable Resource<Image> blockHornCoralFan();

        @Nullable Resource<Image> blockIce();

        @Nullable Resource<Image> blockIronBars();

        @Nullable Resource<Image> blockIronBlock();

        @Nullable Resource<Image> blockIronDoorBottom();

        @Nullable Resource<Image> blockIronDoorTop();

        @Nullable Resource<Image> blockIronOre();

        @Nullable Resource<Image> blockIronTrapdoor();

        @Nullable Resource<Image> blockItemFrame();

        @Nullable Resource<Image> blockJackOLantern();

        @Nullable Resource<Image> blockJigsawBottom();

        @Nullable Resource<Image> blockJigsawLock();

        @Nullable Resource<Image> blockJigsawSide();

        @Nullable Resource<Image> blockJigsawTop();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockJungleDoorBottom();

        @Nullable Resource<Image> blockJungleDoorTop();

        @Nullable Resource<Image> blockJungleLeaves();

        @Nullable Resource<Image> blockJungleLog();

        @Nullable Resource<Image> blockJungleLogTop();

        @Nullable Resource<Image> blockJunglePlanks();

        @Nullable Resource<Image> blockJungleSapling();

        @Nullable Resource<Image> blockJungleTrapdoor();

        @Nullable Resource<Image> blockKelp();

        @Nullable Resource<Image> blockKelpPlant();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLantern();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLargeAmethystBud();

        @Nullable Resource<Image> blockLargeFernBottom();

        @Nullable Resource<Image> blockLargeFernTop();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLecternBase();

        @Nullable Resource<Image> blockLecternFront();

        @Nullable Resource<Image> blockLecternSides();

        @Nullable Resource<Image> blockLecternTop();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLightBlueCandle();

        @Nullable Resource<Image> blockLightBlueCandleLit();

        @Nullable Resource<Image> blockLightBlueConcrete();

        @Nullable Resource<Image> blockLightBlueConcretePowder();

        @Nullable Resource<Image> blockLightBlueGlazedTerracotta();

        @Nullable Resource<Image> blockLightBlueShulkerBox();

        @Nullable Resource<Image> blockLightBlueStainedGlass();

        @Nullable Resource<Image> blockLightBlueStainedGlassPaneTop();

        @Nullable Resource<Image> blockLightBlueTerracotta();

        @Nullable Resource<Image> blockLightBlueWool();

        @Nullable Resource<Image> blockLightGrayCandle();

        @Nullable Resource<Image> blockLightGrayCandleLit();

        @Nullable Resource<Image> blockLightGrayConcrete();

        @Nullable Resource<Image> blockLightGrayConcretePowder();

        @Nullable Resource<Image> blockLightGrayGlazedTerracotta();

        @Nullable Resource<Image> blockLightGrayShulkerBox();

        @Nullable Resource<Image> blockLightGrayStainedGlass();

        @Nullable Resource<Image> blockLightGrayStainedGlassPaneTop();

        @Nullable Resource<Image> blockLightGrayTerracotta();

        @Nullable Resource<Image> blockLightGrayWool();

        @Nullable Resource<Image> blockLightningRod();

        @Nullable Resource<Image> blockLightningRodOn();

        @Nullable Resource<Image> blockLilacBottom();

        @Nullable Resource<Image> blockLilacTop();

        @Nullable Resource<Image> blockLilyOfTheValley();

        @Nullable Resource<Image> blockLilyPad();

        @Nullable Resource<Image> blockLimeCandle();

        @Nullable Resource<Image> blockLimeCandleLit();

        @Nullable Resource<Image> blockLimeConcrete();

        @Nullable Resource<Image> blockLimeConcretePowder();

        @Nullable Resource<Image> blockLimeGlazedTerracotta();

        @Nullable Resource<Image> blockLimeShulkerBox();

        @Nullable Resource<Image> blockLimeStainedGlass();

        @Nullable Resource<Image> blockLimeStainedGlassPaneTop();

        @Nullable Resource<Image> blockLimeTerracotta();

        @Nullable Resource<Image> blockLimeWool();

        @Nullable Resource<Image> blockLodestoneSide();

        @Nullable Resource<Image> blockLodestoneTop();

        @Nullable Resource<Image> blockLoomBottom();

        @Nullable Resource<Image> blockLoomFront();

        @Nullable Resource<Image> blockLoomSide();

        @Nullable Resource<Image> blockLoomTop();

        @Nullable Resource<Image> blockMagentaCandle();

        @Nullable Resource<Image> blockMagentaCandleLit();

        @Nullable Resource<Image> blockMagentaConcrete();

        @Nullable Resource<Image> blockMagentaConcretePowder();

        @Nullable Resource<Image> blockMagentaGlazedTerracotta();

        @Nullable Resource<Image> blockMagentaShulkerBox();

        @Nullable Resource<Image> blockMagentaStainedGlass();

        @Nullable Resource<Image> blockMagentaStainedGlassPaneTop();

        @Nullable Resource<Image> blockMagentaTerracotta();

        @Nullable Resource<Image> blockMagentaWool();

        @Nullable Resource<Image> blockMagma();

        @Nullable Resource<Image> blockMangroveDoorBottom();

        @Nullable Resource<Image> blockMangroveDoorTop();

        @Nullable Resource<Image> blockMangroveLeaves();

        @Nullable Resource<Image> blockMangroveLog();

        @Nullable Resource<Image> blockMangroveLogTop();

        @Nullable Resource<Image> blockMangrovePlanks();

        @Nullable Resource<Image> blockMangrovePropagule();

        @Nullable Resource<Image> blockMangrovePropaguleHanging();

        @Nullable Resource<Image> blockMangroveRootsSide();

        @Nullable Resource<Image> blockMangroveRootsTop();

        @Nullable Resource<Image> blockMangroveTrapdoor();

        @Nullable Resource<Image> blockMediumAmethystBud();

        @Nullable Resource<Image> blockMelonSide();

        @Nullable Resource<Image> blockMelonStem();

        @Nullable Resource<Image> blockMelonTop();

        @Nullable Resource<Image> blockMossBlock();

        @Nullable Resource<Image> blockMossyCobblestone();

        @Nullable Resource<Image> blockMossyStoneBricks();

        @Nullable Resource<Image> blockMud();

        @Nullable Resource<Image> blockMudBricks();

        @Nullable Resource<Image> blockMuddyMangroveRootsSide();

        @Nullable Resource<Image> blockMuddyMangroveRootsTop();

        @Nullable Resource<Image> blockMushroomBlockInside();

        @Nullable Resource<Image> blockMushroomStem();

        @Nullable Resource<Image> blockMyceliumSide();

        @Nullable Resource<Image> blockMyceliumTop();

        @Nullable Resource<Image> blockNetherBricks();

        @Nullable Resource<Image> blockNetherGoldOre();

        @Nullable Resource<Image> blockNetherPortal();

        @Nullable Resource<Image> blockNetherQuartzOre();

        @Nullable Resource<Image> blockNetherSprouts();

        @Nullable Resource<Image> blockNetherWartBlock();

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

        @Nullable Resource<Image> blockNetheriteBlock();

        @Nullable Resource<Image> blockNetherrack();

        @Nullable Resource<Image> blockNoteBlock();

        @Nullable Resource<Image> blockOakDoorBottom();

        @Nullable Resource<Image> blockOakDoorTop();

        @Nullable Resource<Image> blockOakLeaves();

        @Nullable Resource<Image> blockOakLog();

        @Nullable Resource<Image> blockOakLogTop();

        @Nullable Resource<Image> blockOakPlanks();

        @Nullable Resource<Image> blockOakSapling();

        @Nullable Resource<Image> blockOakTrapdoor();

        @Nullable Resource<Image> blockObserverBack();

        @Nullable Resource<Image> blockObserverBackOn();

        @Nullable Resource<Image> blockObserverFront();

        @Nullable Resource<Image> blockObserverSide();

        @Nullable Resource<Image> blockObserverTop();

        @Nullable Resource<Image> blockObsidian();

        @Nullable Resource<Image> blockOchreFroglightSide();

        @Nullable Resource<Image> blockOchreFroglightTop();

        @Nullable Resource<Image> blockOrangeCandle();

        @Nullable Resource<Image> blockOrangeCandleLit();

        @Nullable Resource<Image> blockOrangeConcrete();

        @Nullable Resource<Image> blockOrangeConcretePowder();

        @Nullable Resource<Image> blockOrangeGlazedTerracotta();

        @Nullable Resource<Image> blockOrangeShulkerBox();

        @Nullable Resource<Image> blockOrangeStainedGlass();

        @Nullable Resource<Image> blockOrangeStainedGlassPaneTop();

        @Nullable Resource<Image> blockOrangeTerracotta();

        @Nullable Resource<Image> blockOrangeTulip();

        @Nullable Resource<Image> blockOrangeWool();

        @Nullable Resource<Image> blockOxeyeDaisy();

        @Nullable Resource<Image> blockOxidizedChiseledCopper();

        @Nullable Resource<Image> blockOxidizedCopper();

        @Nullable Resource<Image> blockOxidizedCopperBulb();

        @Nullable Resource<Image> blockOxidizedCopperBulbLit();

        @Nullable Resource<Image> blockOxidizedCopperBulbLitPowered();

        @Nullable Resource<Image> blockOxidizedCopperBulbPowered();

        @Nullable Resource<Image> blockOxidizedCopperDoorBottom();

        @Nullable Resource<Image> blockOxidizedCopperDoorTop();

        @Nullable Resource<Image> blockOxidizedCopperGrate();

        @Nullable Resource<Image> blockOxidizedCopperTrapdoor();

        @Nullable Resource<Image> blockOxidizedCutCopper();

        @Nullable Resource<Image> blockPackedIce();

        @Nullable Resource<Image> blockPackedMud();

        @Nullable Resource<Image> blockPearlescentFroglightSide();

        @Nullable Resource<Image> blockPearlescentFroglightTop();

        @Nullable Resource<Image> blockPeonyBottom();

        @Nullable Resource<Image> blockPeonyTop();

        @Nullable Resource<Image> blockPinkCandle();

        @Nullable Resource<Image> blockPinkCandleLit();

        @Nullable Resource<Image> blockPinkConcrete();

        @Nullable Resource<Image> blockPinkConcretePowder();

        @Nullable Resource<Image> blockPinkGlazedTerracotta();

        @Nullable Resource<Image> blockPinkPetals();

        @Nullable Resource<Image> blockPinkPetalsStem();

        @Nullable Resource<Image> blockPinkShulkerBox();

        @Nullable Resource<Image> blockPinkStainedGlass();

        @Nullable Resource<Image> blockPinkStainedGlassPaneTop();

        @Nullable Resource<Image> blockPinkTerracotta();

        @Nullable Resource<Image> blockPinkTulip();

        @Nullable Resource<Image> blockPinkWool();

        @Nullable Resource<Image> blockPistonBottom();

        @Nullable Resource<Image> blockPistonInner();

        @Nullable Resource<Image> blockPistonSide();

        @Nullable Resource<Image> blockPistonTop();

        @Nullable Resource<Image> blockPistonTopSticky();

        @Nullable Resource<Image> blockPitcherCropBottom();

        @Nullable Resource<Image> blockPitcherCropBottomStage1();

        @Nullable Resource<Image> blockPitcherCropBottomStage2();

        @Nullable Resource<Image> blockPitcherCropBottomStage3();

        @Nullable Resource<Image> blockPitcherCropBottomStage4();

        @Nullable Resource<Image> blockPitcherCropSide();

        @Nullable Resource<Image> blockPitcherCropTop();

        @Nullable Resource<Image> blockPitcherCropTopStage3();

        @Nullable Resource<Image> blockPitcherCropTopStage4();

        @Nullable Resource<Image> blockPodzolSide();

        @Nullable Resource<Image> blockPodzolTop();

        @Nullable Resource<Image> blockPointedDripstoneDownBase();

        @Nullable Resource<Image> blockPointedDripstoneDownFrustum();

        @Nullable Resource<Image> blockPointedDripstoneDownMiddle();

        @Nullable Resource<Image> blockPointedDripstoneDownTip();

        @Nullable Resource<Image> blockPointedDripstoneDownTipMerge();

        @Nullable Resource<Image> blockPointedDripstoneUpBase();

        @Nullable Resource<Image> blockPointedDripstoneUpFrustum();

        @Nullable Resource<Image> blockPointedDripstoneUpMiddle();

        @Nullable Resource<Image> blockPointedDripstoneUpTip();

        @Nullable Resource<Image> blockPointedDripstoneUpTipMerge();

        @Nullable Resource<Image> blockPolishedAndesite();

        @Nullable Resource<Image> blockPolishedBasaltSide();

        @Nullable Resource<Image> blockPolishedBasaltTop();

        @Nullable Resource<Image> blockPolishedBlackstone();

        @Nullable Resource<Image> blockPolishedBlackstoneBricks();

        @Nullable Resource<Image> blockPolishedDeepslate();

        @Nullable Resource<Image> blockPolishedDiorite();

        @Nullable Resource<Image> blockPolishedGranite();

        @Nullable Resource<Image> blockPolishedTuff();

        @Nullable Resource<Image> blockPoppy();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPottedAzaleaBushPlant();

        @Nullable Resource<Image> blockPottedAzaleaBushSide();

        @Nullable Resource<Image> blockPottedAzaleaBushTop();

        @Nullable Resource<Image> blockPottedFloweringAzaleaBushPlant();

        @Nullable Resource<Image> blockPottedFloweringAzaleaBushSide();

        @Nullable Resource<Image> blockPottedFloweringAzaleaBushTop();

        @Nullable Resource<Image> blockPowderSnow();

        @Nullable Resource<Image> blockPoweredRail();

        @Nullable Resource<Image> blockPoweredRailOn();

        @Nullable Resource<Image> blockPrismarine();

        @Nullable Resource<Image> blockPrismarineBricks();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStem();

        @Nullable Resource<Image> blockPumpkinTop();

        @Nullable Resource<Image> blockPurpleCandle();

        @Nullable Resource<Image> blockPurpleCandleLit();

        @Nullable Resource<Image> blockPurpleConcrete();

        @Nullable Resource<Image> blockPurpleConcretePowder();

        @Nullable Resource<Image> blockPurpleGlazedTerracotta();

        @Nullable Resource<Image> blockPurpleShulkerBox();

        @Nullable Resource<Image> blockPurpleStainedGlass();

        @Nullable Resource<Image> blockPurpleStainedGlassPaneTop();

        @Nullable Resource<Image> blockPurpleTerracotta();

        @Nullable Resource<Image> blockPurpleWool();

        @Nullable Resource<Image> blockPurpurBlock();

        @Nullable Resource<Image> blockPurpurPillar();

        @Nullable Resource<Image> blockPurpurPillarTop();

        @Nullable Resource<Image> blockQuartzBlockBottom();

        @Nullable Resource<Image> blockQuartzBlockSide();

        @Nullable Resource<Image> blockQuartzBlockTop();

        @Nullable Resource<Image> blockQuartzBricks();

        @Nullable Resource<Image> blockQuartzPillar();

        @Nullable Resource<Image> blockQuartzPillarTop();

        @Nullable Resource<Image> blockRail();

        @Nullable Resource<Image> blockRailCorner();

        @Nullable Resource<Image> blockRawCopperBlock();

        @Nullable Resource<Image> blockRawGoldBlock();

        @Nullable Resource<Image> blockRawIronBlock();

        @Nullable Resource<Image> blockRedCandle();

        @Nullable Resource<Image> blockRedCandleLit();

        @Nullable Resource<Image> blockRedConcrete();

        @Nullable Resource<Image> blockRedConcretePowder();

        @Nullable Resource<Image> blockRedGlazedTerracotta();

        @Nullable Resource<Image> blockRedMushroom();

        @Nullable Resource<Image> blockRedMushroomBlock();

        @Nullable Resource<Image> blockRedNetherBricks();

        @Nullable Resource<Image> blockRedSand();

        @Nullable Resource<Image> blockRedSandstone();

        @Nullable Resource<Image> blockRedSandstoneBottom();

        @Nullable Resource<Image> blockRedSandstoneTop();

        @Nullable Resource<Image> blockRedShulkerBox();

        @Nullable Resource<Image> blockRedStainedGlass();

        @Nullable Resource<Image> blockRedStainedGlassPaneTop();

        @Nullable Resource<Image> blockRedTerracotta();

        @Nullable Resource<Image> blockRedTulip();

        @Nullable Resource<Image> blockRedWool();

        @Nullable Resource<Image> blockRedstoneBlock();

        @Nullable Resource<Image> blockRedstoneDustDot();

        @Nullable Resource<Image> blockRedstoneDustLine0();

        @Nullable Resource<Image> blockRedstoneDustLine1();

        @Nullable Resource<Image> blockRedstoneDustOverlay();

        @Nullable Resource<Image> blockRedstoneLamp();

        @Nullable Resource<Image> blockRedstoneLampOn();

        @Nullable Resource<Image> blockRedstoneOre();

        @Nullable Resource<Image> blockRedstoneTorch();

        @Nullable Resource<Image> blockRedstoneTorchOff();

        @Nullable Resource<Image> blockReinforcedDeepslateBottom();

        @Nullable Resource<Image> blockReinforcedDeepslateSide();

        @Nullable Resource<Image> blockReinforcedDeepslateTop();

        @Nullable Resource<Image> blockRepeater();

        @Nullable Resource<Image> blockRepeaterOn();

        @Nullable Resource<Image> blockRepeatingCommandBlockBack();

        @Nullable Resource<Image> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Image> blockRepeatingCommandBlockFront();

        @Nullable Resource<Image> blockRepeatingCommandBlockSide();

        @Nullable Resource<Image> blockRespawnAnchorBottom();

        @Nullable Resource<Image> blockRespawnAnchorSide0();

        @Nullable Resource<Image> blockRespawnAnchorSide1();

        @Nullable Resource<Image> blockRespawnAnchorSide2();

        @Nullable Resource<Image> blockRespawnAnchorSide3();

        @Nullable Resource<Image> blockRespawnAnchorSide4();

        @Nullable Resource<Image> blockRespawnAnchorTop();

        @Nullable Resource<Image> blockRespawnAnchorTopOff();

        @Nullable Resource<Image> blockRootedDirt();

        @Nullable Resource<Image> blockRoseBushBottom();

        @Nullable Resource<Image> blockRoseBushTop();

        @Nullable Resource<Image> blockSand();

        @Nullable Resource<Image> blockSandstone();

        @Nullable Resource<Image> blockSandstoneBottom();

        @Nullable Resource<Image> blockSandstoneTop();

        @Nullable Resource<Image> blockScaffoldingBottom();

        @Nullable Resource<Image> blockScaffoldingSide();

        @Nullable Resource<Image> blockScaffoldingTop();

        @Nullable Resource<Image> blockSculk();

        @Nullable Resource<Image> blockSculkCatalystBottom();

        @Nullable Resource<Image> blockSculkCatalystSide();

        @Nullable Resource<Image> blockSculkCatalystSideBloom();

        @Nullable Resource<Image> blockSculkCatalystTop();

        @Nullable Resource<Image> blockSculkCatalystTopBloom();

        @Nullable Resource<Image> blockSculkSensorBottom();

        @Nullable Resource<Image> blockSculkSensorSide();

        @Nullable Resource<Image> blockSculkSensorTendrilActive();

        @Nullable Resource<Image> blockSculkSensorTendrilInactive();

        @Nullable Resource<Image> blockSculkSensorTop();

        @Nullable Resource<Image> blockSculkShriekerBottom();

        @Nullable Resource<Image> blockSculkShriekerCanSummonInnerTop();

        @Nullable Resource<Image> blockSculkShriekerInnerTop();

        @Nullable Resource<Image> blockSculkShriekerSide();

        @Nullable Resource<Image> blockSculkShriekerTop();

        @Nullable Resource<Image> blockSculkVein();

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSeaPickle();

        @Nullable Resource<Image> blockSeagrass();

        @Nullable Resource<Image> blockShortGrass();

        @Nullable Resource<Image> blockShroomlight();

        @Nullable Resource<Image> blockShulkerBox();

        @Nullable Resource<Image> blockSlimeBlock();

        @Nullable Resource<Image> blockSmallAmethystBud();

        @Nullable Resource<Image> blockSmallDripleafSide();

        @Nullable Resource<Image> blockSmallDripleafStemBottom();

        @Nullable Resource<Image> blockSmallDripleafStemTop();

        @Nullable Resource<Image> blockSmallDripleafTop();

        @Nullable Resource<Image> blockSmithingTableBottom();

        @Nullable Resource<Image> blockSmithingTableFront();

        @Nullable Resource<Image> blockSmithingTableSide();

        @Nullable Resource<Image> blockSmithingTableTop();

        @Nullable Resource<Image> blockSmokerBottom();

        @Nullable Resource<Image> blockSmokerFront();

        @Nullable Resource<Image> blockSmokerFrontOn();

        @Nullable Resource<Image> blockSmokerSide();

        @Nullable Resource<Image> blockSmokerTop();

        @Nullable Resource<Image> blockSmoothBasalt();

        @Nullable Resource<Image> blockSmoothStone();

        @Nullable Resource<Image> blockSmoothStoneSlabSide();

        @Nullable Resource<Image> blockSnifferEggNotCrackedBottom();

        @Nullable Resource<Image> blockSnifferEggNotCrackedEast();

        @Nullable Resource<Image> blockSnifferEggNotCrackedNorth();

        @Nullable Resource<Image> blockSnifferEggNotCrackedSouth();

        @Nullable Resource<Image> blockSnifferEggNotCrackedTop();

        @Nullable Resource<Image> blockSnifferEggNotCrackedWest();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedBottom();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedEast();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedNorth();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedSouth();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedTop();

        @Nullable Resource<Image> blockSnifferEggSlightlyCrackedWest();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedBottom();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedEast();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedNorth();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedSouth();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedTop();

        @Nullable Resource<Image> blockSnifferEggVeryCrackedWest();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulCampfireFire();

        @Nullable Resource<Image> blockSoulCampfireLogLit();

        @Nullable Resource<Image> blockSoulFire0();

        @Nullable Resource<Image> blockSoulFire1();

        @Nullable Resource<Image> blockSoulLantern();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSoulSoil();

        @Nullable Resource<Image> blockSoulTorch();

        @Nullable Resource<Image> blockSpawner();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockSporeBlossom();

        @Nullable Resource<Image> blockSporeBlossomBase();

        @Nullable Resource<Image> blockSpruceDoorBottom();

        @Nullable Resource<Image> blockSpruceDoorTop();

        @Nullable Resource<Image> blockSpruceLeaves();

        @Nullable Resource<Image> blockSpruceLog();

        @Nullable Resource<Image> blockSpruceLogTop();

        @Nullable Resource<Image> blockSprucePlanks();

        @Nullable Resource<Image> blockSpruceSapling();

        @Nullable Resource<Image> blockSpruceTrapdoor();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneBricks();

        @Nullable Resource<Image> blockStonecutterBottom();

        @Nullable Resource<Image> blockStonecutterSaw();

        @Nullable Resource<Image> blockStonecutterSide();

        @Nullable Resource<Image> blockStonecutterTop();

        @Nullable Resource<Image> blockStrippedAcaciaLog();

        @Nullable Resource<Image> blockStrippedAcaciaLogTop();

        @Nullable Resource<Image> blockStrippedBambooBlock();

        @Nullable Resource<Image> blockStrippedBambooBlockTop();

        @Nullable Resource<Image> blockStrippedBirchLog();

        @Nullable Resource<Image> blockStrippedBirchLogTop();

        @Nullable Resource<Image> blockStrippedCherryLog();

        @Nullable Resource<Image> blockStrippedCherryLogTop();

        @Nullable Resource<Image> blockStrippedCrimsonStem();

        @Nullable Resource<Image> blockStrippedCrimsonStemTop();

        @Nullable Resource<Image> blockStrippedDarkOakLog();

        @Nullable Resource<Image> blockStrippedDarkOakLogTop();

        @Nullable Resource<Image> blockStrippedJungleLog();

        @Nullable Resource<Image> blockStrippedJungleLogTop();

        @Nullable Resource<Image> blockStrippedMangroveLog();

        @Nullable Resource<Image> blockStrippedMangroveLogTop();

        @Nullable Resource<Image> blockStrippedOakLog();

        @Nullable Resource<Image> blockStrippedOakLogTop();

        @Nullable Resource<Image> blockStrippedSpruceLog();

        @Nullable Resource<Image> blockStrippedSpruceLogTop();

        @Nullable Resource<Image> blockStrippedWarpedStem();

        @Nullable Resource<Image> blockStrippedWarpedStemTop();

        @Nullable Resource<Image> blockStructureBlock();

        @Nullable Resource<Image> blockStructureBlockCorner();

        @Nullable Resource<Image> blockStructureBlockData();

        @Nullable Resource<Image> blockStructureBlockLoad();

        @Nullable Resource<Image> blockStructureBlockSave();

        @Nullable Resource<Image> blockSugarCane();

        @Nullable Resource<Image> blockSunflowerBack();

        @Nullable Resource<Image> blockSunflowerBottom();

        @Nullable Resource<Image> blockSunflowerFront();

        @Nullable Resource<Image> blockSunflowerTop();

        @Nullable Resource<Image> blockSuspiciousGravel0();

        @Nullable Resource<Image> blockSuspiciousGravel1();

        @Nullable Resource<Image> blockSuspiciousGravel2();

        @Nullable Resource<Image> blockSuspiciousGravel3();

        @Nullable Resource<Image> blockSuspiciousSand0();

        @Nullable Resource<Image> blockSuspiciousSand1();

        @Nullable Resource<Image> blockSuspiciousSand2();

        @Nullable Resource<Image> blockSuspiciousSand3();

        @Nullable Resource<Image> blockSweetBerryBushStage0();

        @Nullable Resource<Image> blockSweetBerryBushStage1();

        @Nullable Resource<Image> blockSweetBerryBushStage2();

        @Nullable Resource<Image> blockSweetBerryBushStage3();

        @Nullable Resource<Image> blockTallGrassBottom();

        @Nullable Resource<Image> blockTallGrassTop();

        @Nullable Resource<Image> blockTallSeagrassBottom();

        @Nullable Resource<Image> blockTallSeagrassTop();

        @Nullable Resource<Image> blockTargetSide();

        @Nullable Resource<Image> blockTargetTop();

        @Nullable Resource<Image> blockTerracotta();

        @Nullable Resource<Image> blockTintedGlass();

        @Nullable Resource<Image> blockTntBottom();

        @Nullable Resource<Image> blockTntSide();

        @Nullable Resource<Image> blockTntTop();

        @Nullable Resource<Image> blockTorch();

        @Nullable Resource<Image> blockTorchflower();

        @Nullable Resource<Image> blockTorchflowerCropStage0();

        @Nullable Resource<Image> blockTorchflowerCropStage1();

        @Nullable Resource<Image> blockTrialSpawnerBottom();

        @Nullable Resource<Image> blockTrialSpawnerSideActive();

        @Nullable Resource<Image> blockTrialSpawnerSideActiveOminous();

        @Nullable Resource<Image> blockTrialSpawnerSideInactive();

        @Nullable Resource<Image> blockTrialSpawnerSideInactiveOminous();

        @Nullable Resource<Image> blockTrialSpawnerTopActive();

        @Nullable Resource<Image> blockTrialSpawnerTopActiveOminous();

        @Nullable Resource<Image> blockTrialSpawnerTopEjectingReward();

        @Nullable Resource<Image> blockTrialSpawnerTopEjectingRewardOminous();

        @Nullable Resource<Image> blockTrialSpawnerTopInactive();

        @Nullable Resource<Image> blockTrialSpawnerTopInactiveOminous();

        @Nullable Resource<Image> blockTripwire();

        @Nullable Resource<Image> blockTripwireHook();

        @Nullable Resource<Image> blockTubeCoral();

        @Nullable Resource<Image> blockTubeCoralBlock();

        @Nullable Resource<Image> blockTubeCoralFan();

        @Nullable Resource<Image> blockTuff();

        @Nullable Resource<Image> blockTuffBricks();

        @Nullable Resource<Image> blockTurtleEgg();

        @Nullable Resource<Image> blockTurtleEggSlightlyCracked();

        @Nullable Resource<Image> blockTurtleEggVeryCracked();

        @Nullable Resource<Image> blockTwistingVines();

        @Nullable Resource<Image> blockTwistingVinesPlant();

        @Nullable Resource<Image> blockVaultBottom();

        @Nullable Resource<Image> blockVaultBottomOminous();

        @Nullable Resource<Image> blockVaultFrontEjecting();

        @Nullable Resource<Image> blockVaultFrontEjectingOminous();

        @Nullable Resource<Image> blockVaultFrontOff();

        @Nullable Resource<Image> blockVaultFrontOffOminous();

        @Nullable Resource<Image> blockVaultFrontOn();

        @Nullable Resource<Image> blockVaultFrontOnOminous();

        @Nullable Resource<Image> blockVaultSideOff();

        @Nullable Resource<Image> blockVaultSideOffOminous();

        @Nullable Resource<Image> blockVaultSideOn();

        @Nullable Resource<Image> blockVaultSideOnOminous();

        @Nullable Resource<Image> blockVaultTop();

        @Nullable Resource<Image> blockVaultTopEjecting();

        @Nullable Resource<Image> blockVaultTopEjectingOminous();

        @Nullable Resource<Image> blockVaultTopOminous();

        @Nullable Resource<Image> blockVerdantFroglightSide();

        @Nullable Resource<Image> blockVerdantFroglightTop();

        @Nullable Resource<Image> blockVine();

        @Nullable Resource<Image> blockWarpedDoorBottom();

        @Nullable Resource<Image> blockWarpedDoorTop();

        @Nullable Resource<Image> blockWarpedFungus();

        @Nullable Resource<Image> blockWarpedNylium();

        @Nullable Resource<Image> blockWarpedNyliumSide();

        @Nullable Resource<Image> blockWarpedPlanks();

        @Nullable Resource<Image> blockWarpedRoots();

        @Nullable Resource<Image> blockWarpedRootsPot();

        @Nullable Resource<Image> blockWarpedStem();

        @Nullable Resource<Image> blockWarpedStemTop();

        @Nullable Resource<Image> blockWarpedTrapdoor();

        @Nullable Resource<Image> blockWarpedWartBlock();

        @Nullable Resource<Image> blockWaterFlow();

        @Nullable Resource<Image> blockWaterOverlay();

        @Nullable Resource<Image> blockWaterStill();

        @Nullable Resource<Image> blockWeatheredChiseledCopper();

        @Nullable Resource<Image> blockWeatheredCopper();

        @Nullable Resource<Image> blockWeatheredCopperBulb();

        @Nullable Resource<Image> blockWeatheredCopperBulbLit();

        @Nullable Resource<Image> blockWeatheredCopperBulbLitPowered();

        @Nullable Resource<Image> blockWeatheredCopperBulbPowered();

        @Nullable Resource<Image> blockWeatheredCopperDoorBottom();

        @Nullable Resource<Image> blockWeatheredCopperDoorTop();

        @Nullable Resource<Image> blockWeatheredCopperGrate();

        @Nullable Resource<Image> blockWeatheredCopperTrapdoor();

        @Nullable Resource<Image> blockWeatheredCutCopper();

        @Nullable Resource<Image> blockWeepingVines();

        @Nullable Resource<Image> blockWeepingVinesPlant();

        @Nullable Resource<Image> blockWetSponge();

        @Nullable Resource<Image> blockWheatStage0();

        @Nullable Resource<Image> blockWheatStage1();

        @Nullable Resource<Image> blockWheatStage2();

        @Nullable Resource<Image> blockWheatStage3();

        @Nullable Resource<Image> blockWheatStage4();

        @Nullable Resource<Image> blockWheatStage5();

        @Nullable Resource<Image> blockWheatStage6();

        @Nullable Resource<Image> blockWheatStage7();

        @Nullable Resource<Image> blockWhiteCandle();

        @Nullable Resource<Image> blockWhiteCandleLit();

        @Nullable Resource<Image> blockWhiteConcrete();

        @Nullable Resource<Image> blockWhiteConcretePowder();

        @Nullable Resource<Image> blockWhiteGlazedTerracotta();

        @Nullable Resource<Image> blockWhiteShulkerBox();

        @Nullable Resource<Image> blockWhiteStainedGlass();

        @Nullable Resource<Image> blockWhiteStainedGlassPaneTop();

        @Nullable Resource<Image> blockWhiteTerracotta();

        @Nullable Resource<Image> blockWhiteTulip();

        @Nullable Resource<Image> blockWhiteWool();

        @Nullable Resource<Image> blockWitherRose();

        @Nullable Resource<Image> blockYellowCandle();

        @Nullable Resource<Image> blockYellowCandleLit();

        @Nullable Resource<Image> blockYellowConcrete();

        @Nullable Resource<Image> blockYellowConcretePowder();

        @Nullable Resource<Image> blockYellowGlazedTerracotta();

        @Nullable Resource<Image> blockYellowShulkerBox();

        @Nullable Resource<Image> blockYellowStainedGlass();

        @Nullable Resource<Image> blockYellowStainedGlassPaneTop();

        @Nullable Resource<Image> blockYellowTerracotta();

        @Nullable Resource<Image> blockYellowWool();

        @Nullable Resource<Image> colormapFoliage();

        @Nullable Resource<Image> colormapGrass();

        @Nullable Resource<Image> effectDither();

        @Nullable Resource<Image> entityAllayAllay();

        @Nullable Resource<Image> entityArmadillo();

        @Nullable Resource<Image> entityArmorstandWood();

        @Nullable Resource<Image> entityAxolotlAxolotlBlue();

        @Nullable Resource<Image> entityAxolotlAxolotlCyan();

        @Nullable Resource<Image> entityAxolotlAxolotlGold();

        @Nullable Resource<Image> entityAxolotlAxolotlLucy();

        @Nullable Resource<Image> entityAxolotlAxolotlWild();

        @Nullable Resource<Image> entityBannerBase();

        @Nullable Resource<Image> entityBannerBorder();

        @Nullable Resource<Image> entityBannerBricks();

        @Nullable Resource<Image> entityBannerCircle();

        @Nullable Resource<Image> entityBannerCreeper();

        @Nullable Resource<Image> entityBannerCross();

        @Nullable Resource<Image> entityBannerCurlyBorder();

        @Nullable Resource<Image> entityBannerDiagonalLeft();

        @Nullable Resource<Image> entityBannerDiagonalRight();

        @Nullable Resource<Image> entityBannerDiagonalUpLeft();

        @Nullable Resource<Image> entityBannerDiagonalUpRight();

        @Nullable Resource<Image> entityBannerFlow();

        @Nullable Resource<Image> entityBannerFlower();

        @Nullable Resource<Image> entityBannerGlobe();

        @Nullable Resource<Image> entityBannerGradient();

        @Nullable Resource<Image> entityBannerGradientUp();

        @Nullable Resource<Image> entityBannerGuster();

        @Nullable Resource<Image> entityBannerHalfHorizontal();

        @Nullable Resource<Image> entityBannerHalfHorizontalBottom();

        @Nullable Resource<Image> entityBannerHalfVertical();

        @Nullable Resource<Image> entityBannerHalfVerticalRight();

        @Nullable Resource<Image> entityBannerMojang();

        @Nullable Resource<Image> entityBannerPiglin();

        @Nullable Resource<Image> entityBannerRhombus();

        @Nullable Resource<Image> entityBannerSkull();

        @Nullable Resource<Image> entityBannerSmallStripes();

        @Nullable Resource<Image> entityBannerSquareBottomLeft();

        @Nullable Resource<Image> entityBannerSquareBottomRight();

        @Nullable Resource<Image> entityBannerSquareTopLeft();

        @Nullable Resource<Image> entityBannerSquareTopRight();

        @Nullable Resource<Image> entityBannerStraightCross();

        @Nullable Resource<Image> entityBannerStripeBottom();

        @Nullable Resource<Image> entityBannerStripeCenter();

        @Nullable Resource<Image> entityBannerStripeDownleft();

        @Nullable Resource<Image> entityBannerStripeDownright();

        @Nullable Resource<Image> entityBannerStripeLeft();

        @Nullable Resource<Image> entityBannerStripeMiddle();

        @Nullable Resource<Image> entityBannerStripeRight();

        @Nullable Resource<Image> entityBannerStripeTop();

        @Nullable Resource<Image> entityBannerTriangleBottom();

        @Nullable Resource<Image> entityBannerTriangleTop();

        @Nullable Resource<Image> entityBannerTrianglesBottom();

        @Nullable Resource<Image> entityBannerTrianglesTop();

        @Nullable Resource<Image> entityBannerBase_2();

        @Nullable Resource<Image> entityBat();

        @Nullable Resource<Image> entityBeaconBeam();

        @Nullable Resource<Image> entityBearPolarbear();

        @Nullable Resource<Image> entityBedBlack();

        @Nullable Resource<Image> entityBedBlue();

        @Nullable Resource<Image> entityBedBrown();

        @Nullable Resource<Image> entityBedCyan();

        @Nullable Resource<Image> entityBedGray();

        @Nullable Resource<Image> entityBedGreen();

        @Nullable Resource<Image> entityBedLightBlue();

        @Nullable Resource<Image> entityBedLightGray();

        @Nullable Resource<Image> entityBedLime();

        @Nullable Resource<Image> entityBedMagenta();

        @Nullable Resource<Image> entityBedOrange();

        @Nullable Resource<Image> entityBedPink();

        @Nullable Resource<Image> entityBedPurple();

        @Nullable Resource<Image> entityBedRed();

        @Nullable Resource<Image> entityBedWhite();

        @Nullable Resource<Image> entityBedYellow();

        @Nullable Resource<Image> entityBeeBee();

        @Nullable Resource<Image> entityBeeBeeAngry();

        @Nullable Resource<Image> entityBeeBeeAngryNectar();

        @Nullable Resource<Image> entityBeeBeeNectar();

        @Nullable Resource<Image> entityBeeBeeStinger();

        @Nullable Resource<Image> entityBellBellBody();

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoatAcacia();

        @Nullable Resource<Image> entityBoatBamboo();

        @Nullable Resource<Image> entityBoatBirch();

        @Nullable Resource<Image> entityBoatCherry();

        @Nullable Resource<Image> entityBoatDarkOak();

        @Nullable Resource<Image> entityBoatJungle();

        @Nullable Resource<Image> entityBoatMangrove();

        @Nullable Resource<Image> entityBoatOak();

        @Nullable Resource<Image> entityBoatSpruce();

        @Nullable Resource<Image> entityBreezeBreeze();

        @Nullable Resource<Image> entityBreezeBreezeEyes();

        @Nullable Resource<Image> entityBreezeBreezeWind();

        @Nullable Resource<Image> entityCamelCamel();

        @Nullable Resource<Image> entityCatAllBlack();

        @Nullable Resource<Image> entityCatBlack();

        @Nullable Resource<Image> entityCatBritishShorthair();

        @Nullable Resource<Image> entityCatCalico();

        @Nullable Resource<Image> entityCatCatCollar();

        @Nullable Resource<Image> entityCatJellie();

        @Nullable Resource<Image> entityCatOcelot();

        @Nullable Resource<Image> entityCatPersian();

        @Nullable Resource<Image> entityCatRagdoll();

        @Nullable Resource<Image> entityCatRed();

        @Nullable Resource<Image> entityCatSiamese();

        @Nullable Resource<Image> entityCatTabby();

        @Nullable Resource<Image> entityCatWhite();

        @Nullable Resource<Image> entityChestChristmas();

        @Nullable Resource<Image> entityChestChristmasLeft();

        @Nullable Resource<Image> entityChestChristmasRight();

        @Nullable Resource<Image> entityChestEnder();

        @Nullable Resource<Image> entityChestNormal();

        @Nullable Resource<Image> entityChestNormalLeft();

        @Nullable Resource<Image> entityChestNormalRight();

        @Nullable Resource<Image> entityChestTrapped();

        @Nullable Resource<Image> entityChestTrappedLeft();

        @Nullable Resource<Image> entityChestTrappedRight();

        @Nullable Resource<Image> entityChestBoatAcacia();

        @Nullable Resource<Image> entityChestBoatBamboo();

        @Nullable Resource<Image> entityChestBoatBirch();

        @Nullable Resource<Image> entityChestBoatCherry();

        @Nullable Resource<Image> entityChestBoatDarkOak();

        @Nullable Resource<Image> entityChestBoatJungle();

        @Nullable Resource<Image> entityChestBoatMangrove();

        @Nullable Resource<Image> entityChestBoatOak();

        @Nullable Resource<Image> entityChestBoatSpruce();

        @Nullable Resource<Image> entityChicken();

        @Nullable Resource<Image> entityConduitBase();

        @Nullable Resource<Image> entityConduitBreakParticle();

        @Nullable Resource<Image> entityConduitCage();

        @Nullable Resource<Image> entityConduitClosedEye();

        @Nullable Resource<Image> entityConduitOpenEye();

        @Nullable Resource<Image> entityConduitWind();

        @Nullable Resource<Image> entityConduitWindVertical();

        @Nullable Resource<Image> entityCowBrownMooshroom();

        @Nullable Resource<Image> entityCowCow();

        @Nullable Resource<Image> entityCowRedMooshroom();

        @Nullable Resource<Image> entityCreeperCreeper();

        @Nullable Resource<Image> entityCreeperCreeperArmor();

        @Nullable Resource<Image> entityDecoratedPotAnglerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotArcherPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotArmsUpPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotBladePotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotBrewerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotBurnPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotDangerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotDecoratedPotBase();

        @Nullable Resource<Image> entityDecoratedPotDecoratedPotSide();

        @Nullable Resource<Image> entityDecoratedPotExplorerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotFlowPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotFriendPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotGusterPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotHeartPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotHeartbreakPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotHowlPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotMinerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotMournerPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotPlentyPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotPrizePotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotScrapePotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotSheafPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotShelterPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotSkullPotteryPattern();

        @Nullable Resource<Image> entityDecoratedPotSnortPotteryPattern();

        @Nullable Resource<Image> entityDolphin();

        @Nullable Resource<Image> entityElytra();

        @Nullable Resource<Image> entityEnchantingTableBook();

        @Nullable Resource<Image> entityEndCrystalEndCrystal();

        @Nullable Resource<Image> entityEndCrystalEndCrystalBeam();

        @Nullable Resource<Image> entityEndGatewayBeam();

        @Nullable Resource<Image> entityEndPortal();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEnderdragonDragonFireball();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityEndermite();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityFishCod();

        @Nullable Resource<Image> entityFishPufferfish();

        @Nullable Resource<Image> entityFishSalmon();

        @Nullable Resource<Image> entityFishTropicalA();

        @Nullable Resource<Image> entityFishTropicalAPattern1();

        @Nullable Resource<Image> entityFishTropicalAPattern2();

        @Nullable Resource<Image> entityFishTropicalAPattern3();

        @Nullable Resource<Image> entityFishTropicalAPattern4();

        @Nullable Resource<Image> entityFishTropicalAPattern5();

        @Nullable Resource<Image> entityFishTropicalAPattern6();

        @Nullable Resource<Image> entityFishTropicalB();

        @Nullable Resource<Image> entityFishTropicalBPattern1();

        @Nullable Resource<Image> entityFishTropicalBPattern2();

        @Nullable Resource<Image> entityFishTropicalBPattern3();

        @Nullable Resource<Image> entityFishTropicalBPattern4();

        @Nullable Resource<Image> entityFishTropicalBPattern5();

        @Nullable Resource<Image> entityFishTropicalBPattern6();

        @Nullable Resource<Image> entityFishingHook();

        @Nullable Resource<Image> entityFoxFox();

        @Nullable Resource<Image> entityFoxFoxSleep();

        @Nullable Resource<Image> entityFoxSnowFox();

        @Nullable Resource<Image> entityFoxSnowFoxSleep();

        @Nullable Resource<Image> entityFrogColdFrog();

        @Nullable Resource<Image> entityFrogTemperateFrog();

        @Nullable Resource<Image> entityFrogWarmFrog();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGoatGoat();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

        @Nullable Resource<Image> entityHoglinHoglin();

        @Nullable Resource<Image> entityHoglinZoglin();

        @Nullable Resource<Image> entityHorseArmorHorseArmorDiamond();

        @Nullable Resource<Image> entityHorseArmorHorseArmorGold();

        @Nullable Resource<Image> entityHorseArmorHorseArmorIron();

        @Nullable Resource<Image> entityHorseArmorHorseArmorLeather();

        @Nullable Resource<Image> entityHorseDonkey();

        @Nullable Resource<Image> entityHorseHorseBlack();

        @Nullable Resource<Image> entityHorseHorseBrown();

        @Nullable Resource<Image> entityHorseHorseChestnut();

        @Nullable Resource<Image> entityHorseHorseCreamy();

        @Nullable Resource<Image> entityHorseHorseDarkbrown();

        @Nullable Resource<Image> entityHorseHorseGray();

        @Nullable Resource<Image> entityHorseHorseMarkingsBlackdots();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhite();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitedots();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitefield();

        @Nullable Resource<Image> entityHorseHorseSkeleton();

        @Nullable Resource<Image> entityHorseHorseWhite();

        @Nullable Resource<Image> entityHorseHorseZombie();

        @Nullable Resource<Image> entityHorseMule();

        @Nullable Resource<Image> entityIllagerEvoker();

        @Nullable Resource<Image> entityIllagerEvokerFangs();

        @Nullable Resource<Image> entityIllagerIllusioner();

        @Nullable Resource<Image> entityIllagerPillager();

        @Nullable Resource<Image> entityIllagerRavager();

        @Nullable Resource<Image> entityIllagerVex();

        @Nullable Resource<Image> entityIllagerVexCharging();

        @Nullable Resource<Image> entityIllagerVindicator();

        @Nullable Resource<Image> entityIronGolemIronGolem();

        @Nullable Resource<Image> entityIronGolemIronGolemCrackinessHigh();

        @Nullable Resource<Image> entityIronGolemIronGolemCrackinessLow();

        @Nullable Resource<Image> entityIronGolemIronGolemCrackinessMedium();

        @Nullable Resource<Image> entityLeadKnot();

        @Nullable Resource<Image> entityLlamaBrown();

        @Nullable Resource<Image> entityLlamaCreamy();

        @Nullable Resource<Image> entityLlamaDecorBlack();

        @Nullable Resource<Image> entityLlamaDecorBlue();

        @Nullable Resource<Image> entityLlamaDecorBrown();

        @Nullable Resource<Image> entityLlamaDecorCyan();

        @Nullable Resource<Image> entityLlamaDecorGray();

        @Nullable Resource<Image> entityLlamaDecorGreen();

        @Nullable Resource<Image> entityLlamaDecorLightBlue();

        @Nullable Resource<Image> entityLlamaDecorLightGray();

        @Nullable Resource<Image> entityLlamaDecorLime();

        @Nullable Resource<Image> entityLlamaDecorMagenta();

        @Nullable Resource<Image> entityLlamaDecorOrange();

        @Nullable Resource<Image> entityLlamaDecorPink();

        @Nullable Resource<Image> entityLlamaDecorPurple();

        @Nullable Resource<Image> entityLlamaDecorRed();

        @Nullable Resource<Image> entityLlamaDecorTraderLlama();

        @Nullable Resource<Image> entityLlamaDecorWhite();

        @Nullable Resource<Image> entityLlamaDecorYellow();

        @Nullable Resource<Image> entityLlamaGray();

        @Nullable Resource<Image> entityLlamaSpit();

        @Nullable Resource<Image> entityLlamaWhite();

        @Nullable Resource<Image> entityMinecart();

        @Nullable Resource<Image> entityPandaAggressivePanda();

        @Nullable Resource<Image> entityPandaBrownPanda();

        @Nullable Resource<Image> entityPandaLazyPanda();

        @Nullable Resource<Image> entityPandaPanda();

        @Nullable Resource<Image> entityPandaPlayfulPanda();

        @Nullable Resource<Image> entityPandaWeakPanda();

        @Nullable Resource<Image> entityPandaWorriedPanda();

        @Nullable Resource<Image> entityParrotParrotBlue();

        @Nullable Resource<Image> entityParrotParrotGreen();

        @Nullable Resource<Image> entityParrotParrotGrey();

        @Nullable Resource<Image> entityParrotParrotRedBlue();

        @Nullable Resource<Image> entityParrotParrotYellowBlue();

        @Nullable Resource<Image> entityPhantom();

        @Nullable Resource<Image> entityPhantomEyes();

        @Nullable Resource<Image> entityPigPig();

        @Nullable Resource<Image> entityPigPigSaddle();

        @Nullable Resource<Image> entityPiglinPiglin();

        @Nullable Resource<Image> entityPiglinPiglinBrute();

        @Nullable Resource<Image> entityPiglinZombifiedPiglin();

        @Nullable Resource<Image> entityPlayerSlimAlex();

        @Nullable Resource<Image> entityPlayerSlimAri();

        @Nullable Resource<Image> entityPlayerSlimEfe();

        @Nullable Resource<Image> entityPlayerSlimKai();

        @Nullable Resource<Image> entityPlayerSlimMakena();

        @Nullable Resource<Image> entityPlayerSlimNoor();

        @Nullable Resource<Image> entityPlayerSlimSteve();

        @Nullable Resource<Image> entityPlayerSlimSunny();

        @Nullable Resource<Image> entityPlayerSlimZuri();

        @Nullable Resource<Image> entityPlayerWideAlex();

        @Nullable Resource<Image> entityPlayerWideAri();

        @Nullable Resource<Image> entityPlayerWideEfe();

        @Nullable Resource<Image> entityPlayerWideKai();

        @Nullable Resource<Image> entityPlayerWideMakena();

        @Nullable Resource<Image> entityPlayerWideNoor();

        @Nullable Resource<Image> entityPlayerWideSteve();

        @Nullable Resource<Image> entityPlayerWideSunny();

        @Nullable Resource<Image> entityPlayerWideZuri();

        @Nullable Resource<Image> entityProjectilesArrow();

        @Nullable Resource<Image> entityProjectilesSpectralArrow();

        @Nullable Resource<Image> entityProjectilesTippedArrow();

        @Nullable Resource<Image> entityProjectilesWindCharge();

        @Nullable Resource<Image> entityRabbitBlack();

        @Nullable Resource<Image> entityRabbitBrown();

        @Nullable Resource<Image> entityRabbitCaerbannog();

        @Nullable Resource<Image> entityRabbitGold();

        @Nullable Resource<Image> entityRabbitSalt();

        @Nullable Resource<Image> entityRabbitToast();

        @Nullable Resource<Image> entityRabbitWhite();

        @Nullable Resource<Image> entityRabbitWhiteSplotched();

        @Nullable Resource<Image> entitySheepSheep();

        @Nullable Resource<Image> entitySheepSheepFur();

        @Nullable Resource<Image> entityShieldBase();

        @Nullable Resource<Image> entityShieldBorder();

        @Nullable Resource<Image> entityShieldBricks();

        @Nullable Resource<Image> entityShieldCircle();

        @Nullable Resource<Image> entityShieldCreeper();

        @Nullable Resource<Image> entityShieldCross();

        @Nullable Resource<Image> entityShieldCurlyBorder();

        @Nullable Resource<Image> entityShieldDiagonalLeft();

        @Nullable Resource<Image> entityShieldDiagonalRight();

        @Nullable Resource<Image> entityShieldDiagonalUpLeft();

        @Nullable Resource<Image> entityShieldDiagonalUpRight();

        @Nullable Resource<Image> entityShieldFlow();

        @Nullable Resource<Image> entityShieldFlower();

        @Nullable Resource<Image> entityShieldGlobe();

        @Nullable Resource<Image> entityShieldGradient();

        @Nullable Resource<Image> entityShieldGradientUp();

        @Nullable Resource<Image> entityShieldGuster();

        @Nullable Resource<Image> entityShieldHalfHorizontal();

        @Nullable Resource<Image> entityShieldHalfHorizontalBottom();

        @Nullable Resource<Image> entityShieldHalfVertical();

        @Nullable Resource<Image> entityShieldHalfVerticalRight();

        @Nullable Resource<Image> entityShieldMojang();

        @Nullable Resource<Image> entityShieldPiglin();

        @Nullable Resource<Image> entityShieldRhombus();

        @Nullable Resource<Image> entityShieldSkull();

        @Nullable Resource<Image> entityShieldSmallStripes();

        @Nullable Resource<Image> entityShieldSquareBottomLeft();

        @Nullable Resource<Image> entityShieldSquareBottomRight();

        @Nullable Resource<Image> entityShieldSquareTopLeft();

        @Nullable Resource<Image> entityShieldSquareTopRight();

        @Nullable Resource<Image> entityShieldStraightCross();

        @Nullable Resource<Image> entityShieldStripeBottom();

        @Nullable Resource<Image> entityShieldStripeCenter();

        @Nullable Resource<Image> entityShieldStripeDownleft();

        @Nullable Resource<Image> entityShieldStripeDownright();

        @Nullable Resource<Image> entityShieldStripeLeft();

        @Nullable Resource<Image> entityShieldStripeMiddle();

        @Nullable Resource<Image> entityShieldStripeRight();

        @Nullable Resource<Image> entityShieldStripeTop();

        @Nullable Resource<Image> entityShieldTriangleBottom();

        @Nullable Resource<Image> entityShieldTriangleTop();

        @Nullable Resource<Image> entityShieldTrianglesBottom();

        @Nullable Resource<Image> entityShieldTrianglesTop();

        @Nullable Resource<Image> entityShieldBase_2();

        @Nullable Resource<Image> entityShieldBaseNopattern();

        @Nullable Resource<Image> entityShulkerShulker();

        @Nullable Resource<Image> entityShulkerShulkerBlack();

        @Nullable Resource<Image> entityShulkerShulkerBlue();

        @Nullable Resource<Image> entityShulkerShulkerBrown();

        @Nullable Resource<Image> entityShulkerShulkerCyan();

        @Nullable Resource<Image> entityShulkerShulkerGray();

        @Nullable Resource<Image> entityShulkerShulkerGreen();

        @Nullable Resource<Image> entityShulkerShulkerLightBlue();

        @Nullable Resource<Image> entityShulkerShulkerLightGray();

        @Nullable Resource<Image> entityShulkerShulkerLime();

        @Nullable Resource<Image> entityShulkerShulkerMagenta();

        @Nullable Resource<Image> entityShulkerShulkerOrange();

        @Nullable Resource<Image> entityShulkerShulkerPink();

        @Nullable Resource<Image> entityShulkerShulkerPurple();

        @Nullable Resource<Image> entityShulkerShulkerRed();

        @Nullable Resource<Image> entityShulkerShulkerWhite();

        @Nullable Resource<Image> entityShulkerShulkerYellow();

        @Nullable Resource<Image> entityShulkerSpark();

        @Nullable Resource<Image> entitySignsAcacia();

        @Nullable Resource<Image> entitySignsBamboo();

        @Nullable Resource<Image> entitySignsBirch();

        @Nullable Resource<Image> entitySignsCherry();

        @Nullable Resource<Image> entitySignsCrimson();

        @Nullable Resource<Image> entitySignsDarkOak();

        @Nullable Resource<Image> entitySignsHangingAcacia();

        @Nullable Resource<Image> entitySignsHangingBamboo();

        @Nullable Resource<Image> entitySignsHangingBirch();

        @Nullable Resource<Image> entitySignsHangingCherry();

        @Nullable Resource<Image> entitySignsHangingCrimson();

        @Nullable Resource<Image> entitySignsHangingDarkOak();

        @Nullable Resource<Image> entitySignsHangingJungle();

        @Nullable Resource<Image> entitySignsHangingMangrove();

        @Nullable Resource<Image> entitySignsHangingOak();

        @Nullable Resource<Image> entitySignsHangingSpruce();

        @Nullable Resource<Image> entitySignsHangingWarped();

        @Nullable Resource<Image> entitySignsJungle();

        @Nullable Resource<Image> entitySignsMangrove();

        @Nullable Resource<Image> entitySignsOak();

        @Nullable Resource<Image> entitySignsSpruce();

        @Nullable Resource<Image> entitySignsWarped();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonBogged();

        @Nullable Resource<Image> entitySkeletonBoggedOverlay();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonStray();

        @Nullable Resource<Image> entitySkeletonStrayOverlay();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnifferSniffer();

        @Nullable Resource<Image> entitySnowGolem();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquidGlowSquid();

        @Nullable Resource<Image> entitySquidSquid();

        @Nullable Resource<Image> entityStriderStrider();

        @Nullable Resource<Image> entityStriderStriderCold();

        @Nullable Resource<Image> entityStriderStriderSaddle();

        @Nullable Resource<Image> entityTadpoleTadpole();

        @Nullable Resource<Image> entityTrident();

        @Nullable Resource<Image> entityTridentRiptide();

        @Nullable Resource<Image> entityTurtleBigSeaTurtle();

        @Nullable Resource<Image> entityVillagerProfessionArmorer();

        @Nullable Resource<Image> entityVillagerProfessionButcher();

        @Nullable Resource<Image> entityVillagerProfessionCartographer();

        @Nullable Resource<Image> entityVillagerProfessionCleric();

        @Nullable Resource<Image> entityVillagerProfessionFarmer();

        @Nullable Resource<Image> entityVillagerProfessionFisherman();

        @Nullable Resource<Image> entityVillagerProfessionFletcher();

        @Nullable Resource<Image> entityVillagerProfessionLeatherworker();

        @Nullable Resource<Image> entityVillagerProfessionLibrarian();

        @Nullable Resource<Image> entityVillagerProfessionMason();

        @Nullable Resource<Image> entityVillagerProfessionNitwit();

        @Nullable Resource<Image> entityVillagerProfessionShepherd();

        @Nullable Resource<Image> entityVillagerProfessionToolsmith();

        @Nullable Resource<Image> entityVillagerProfessionWeaponsmith();

        @Nullable Resource<Image> entityVillagerProfessionLevelDiamond();

        @Nullable Resource<Image> entityVillagerProfessionLevelEmerald();

        @Nullable Resource<Image> entityVillagerProfessionLevelGold();

        @Nullable Resource<Image> entityVillagerProfessionLevelIron();

        @Nullable Resource<Image> entityVillagerProfessionLevelStone();

        @Nullable Resource<Image> entityVillagerTypeDesert();

        @Nullable Resource<Image> entityVillagerTypeJungle();

        @Nullable Resource<Image> entityVillagerTypePlains();

        @Nullable Resource<Image> entityVillagerTypeSavanna();

        @Nullable Resource<Image> entityVillagerTypeSnow();

        @Nullable Resource<Image> entityVillagerTypeSwamp();

        @Nullable Resource<Image> entityVillagerTypeTaiga();

        @Nullable Resource<Image> entityVillagerVillager();

        @Nullable Resource<Image> entityWanderingTrader();

        @Nullable Resource<Image> entityWardenWarden();

        @Nullable Resource<Image> entityWardenWardenBioluminescentLayer();

        @Nullable Resource<Image> entityWardenWardenHeart();

        @Nullable Resource<Image> entityWardenWardenPulsatingSpots1();

        @Nullable Resource<Image> entityWardenWardenPulsatingSpots2();

        @Nullable Resource<Image> entityWitch();

        @Nullable Resource<Image> entityWitherWither();

        @Nullable Resource<Image> entityWitherWitherArmor();

        @Nullable Resource<Image> entityWitherWitherInvulnerable();

        @Nullable Resource<Image> entityWolfWolf();

        @Nullable Resource<Image> entityWolfWolfAngry();

        @Nullable Resource<Image> entityWolfWolfArmor();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> entityWolfWolfArmorOverlay();

        @Nullable Resource<Image> entityWolfWolfAshen();

        @Nullable Resource<Image> entityWolfWolfAshenAngry();

        @Nullable Resource<Image> entityWolfWolfAshenTame();

        @Nullable Resource<Image> entityWolfWolfBlack();

        @Nullable Resource<Image> entityWolfWolfBlackAngry();

        @Nullable Resource<Image> entityWolfWolfBlackTame();

        @Nullable Resource<Image> entityWolfWolfChestnut();

        @Nullable Resource<Image> entityWolfWolfChestnutAngry();

        @Nullable Resource<Image> entityWolfWolfChestnutTame();

        @Nullable Resource<Image> entityWolfWolfCollar();

        @Nullable Resource<Image> entityWolfWolfRusty();

        @Nullable Resource<Image> entityWolfWolfRustyAngry();

        @Nullable Resource<Image> entityWolfWolfRustyTame();

        @Nullable Resource<Image> entityWolfWolfSnowy();

        @Nullable Resource<Image> entityWolfWolfSnowyAngry();

        @Nullable Resource<Image> entityWolfWolfSnowyTame();

        @Nullable Resource<Image> entityWolfWolfSpotted();

        @Nullable Resource<Image> entityWolfWolfSpottedAngry();

        @Nullable Resource<Image> entityWolfWolfSpottedTame();

        @Nullable Resource<Image> entityWolfWolfStriped();

        @Nullable Resource<Image> entityWolfWolfStripedAngry();

        @Nullable Resource<Image> entityWolfWolfStripedTame();

        @Nullable Resource<Image> entityWolfWolfTame();

        @Nullable Resource<Image> entityWolfWolfWoods();

        @Nullable Resource<Image> entityWolfWolfWoodsAngry();

        @Nullable Resource<Image> entityWolfWolfWoodsTame();

        @Nullable Resource<Image> entityZombieDrowned();

        @Nullable Resource<Image> entityZombieDrownedOuterLayer();

        @Nullable Resource<Image> entityZombieHusk();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieVillagerProfessionArmorer();

        @Nullable Resource<Image> entityZombieVillagerProfessionButcher();

        @Nullable Resource<Image> entityZombieVillagerProfessionCartographer();

        @Nullable Resource<Image> entityZombieVillagerProfessionCleric();

        @Nullable Resource<Image> entityZombieVillagerProfessionFarmer();

        @Nullable Resource<Image> entityZombieVillagerProfessionFisherman();

        @Nullable Resource<Image> entityZombieVillagerProfessionFletcher();

        @Nullable Resource<Image> entityZombieVillagerProfessionLeatherworker();

        @Nullable Resource<Image> entityZombieVillagerProfessionLibrarian();

        @Nullable Resource<Image> entityZombieVillagerProfessionMason();

        @Nullable Resource<Image> entityZombieVillagerProfessionNitwit();

        @Nullable Resource<Image> entityZombieVillagerProfessionShepherd();

        @Nullable Resource<Image> entityZombieVillagerProfessionToolsmith();

        @Nullable Resource<Image> entityZombieVillagerProfessionWeaponsmith();

        @Nullable Resource<Image> entityZombieVillagerProfessionLevelDiamond();

        @Nullable Resource<Image> entityZombieVillagerProfessionLevelEmerald();

        @Nullable Resource<Image> entityZombieVillagerProfessionLevelGold();

        @Nullable Resource<Image> entityZombieVillagerProfessionLevelIron();

        @Nullable Resource<Image> entityZombieVillagerProfessionLevelStone();

        @Nullable Resource<Image> entityZombieVillagerTypeDesert();

        @Nullable Resource<Image> entityZombieVillagerTypeJungle();

        @Nullable Resource<Image> entityZombieVillagerTypePlains();

        @Nullable Resource<Image> entityZombieVillagerTypeSavanna();

        @Nullable Resource<Image> entityZombieVillagerTypeSnow();

        @Nullable Resource<Image> entityZombieVillagerTypeSwamp();

        @Nullable Resource<Image> entityZombieVillagerTypeTaiga();

        @Nullable Resource<Image> entityZombieVillagerZombieVillager();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentEndSky();

        @Nullable Resource<Image> environmentMoonPhases();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

        @Nullable Resource<Image> environmentSun();

        @Nullable Resource<Image> fontAccented();

        @Nullable Resource<Image> fontAscii();

        @Nullable Resource<Image> fontAsciiSga();

        @Nullable Resource<Image> fontAsciillager();

        @Nullable Resource<Image> fontNonlatinEuropean();

        @Nullable Resource<Image> guiAdvancementsBackgroundsAdventure();

        @Nullable Resource<Image> guiAdvancementsBackgroundsEnd();

        @Nullable Resource<Image> guiAdvancementsBackgroundsHusbandry();

        @Nullable Resource<Image> guiAdvancementsBackgroundsNether();

        @Nullable Resource<Image> guiAdvancementsBackgroundsStone();

        @Nullable Resource<Image> guiAdvancementsWindow();

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiContainerAnvil();

        @Nullable Resource<Image> guiContainerBeacon();

        @Nullable Resource<Image> guiContainerBlastFurnace();

        @Nullable Resource<Image> guiContainerBrewingStand();

        @Nullable Resource<Image> guiContainerCartographyTable();

        @Nullable Resource<Image> guiContainerCrafter();

        @Nullable Resource<Image> guiContainerCraftingTable();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItems();

        @Nullable Resource<Image> guiContainerDispenser();

        @Nullable Resource<Image> guiContainerEnchantingTable();

        @Nullable Resource<Image> guiContainerFurnace();

        @Nullable Resource<Image> guiContainerGamemodeSwitcher();

        @Nullable Resource<Image> guiContainerGeneric54();

        @Nullable Resource<Image> guiContainerGrindstone();

        @Nullable Resource<Image> guiContainerHopper();

        @Nullable Resource<Image> guiContainerHorse();

        @Nullable Resource<Image> guiContainerInventory();

        @Nullable Resource<Image> guiContainerLoom();

        @Nullable Resource<Image> guiContainerShulkerBox();

        @Nullable Resource<Image> guiContainerSmithing();

        @Nullable Resource<Image> guiContainerSmoker();

        @Nullable Resource<Image> guiContainerStonecutter();

        @Nullable Resource<Image> guiContainerVillager();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiFooterSeparator();

        @Nullable Resource<Image> guiHangingSignsAcacia();

        @Nullable Resource<Image> guiHangingSignsBamboo();

        @Nullable Resource<Image> guiHangingSignsBirch();

        @Nullable Resource<Image> guiHangingSignsCherry();

        @Nullable Resource<Image> guiHangingSignsCrimson();

        @Nullable Resource<Image> guiHangingSignsDarkOak();

        @Nullable Resource<Image> guiHangingSignsJungle();

        @Nullable Resource<Image> guiHangingSignsMangrove();

        @Nullable Resource<Image> guiHangingSignsOak();

        @Nullable Resource<Image> guiHangingSignsSpruce();

        @Nullable Resource<Image> guiHangingSignsWarped();

        @Nullable Resource<Image> guiHeaderSeparator();

        @Nullable Resource<Image> guiInworldFooterSeparator();

        @Nullable Resource<Image> guiInworldHeaderSeparator();

        @Nullable Resource<Image> guiInworldMenuBackground();

        @Nullable Resource<Image> guiInworldMenuListBackground();

        @Nullable Resource<Image> guiMenuBackground();

        @Nullable Resource<Image> guiMenuListBackground();

        @Nullable Resource<Image> guiPresetsIsles();

        @Nullable Resource<Image> guiRealmsAdventure();

        @Nullable Resource<Image> guiRealmsEmptyFrame();

        @Nullable Resource<Image> guiRealmsExperience();

        @Nullable Resource<Image> guiRealmsInspiration();

        @Nullable Resource<Image> guiRealmsNewWorld();

        @Nullable Resource<Image> guiRealmsNoRealms();

        @Nullable Resource<Image> guiRealmsSnapshotRealms();

        @Nullable Resource<Image> guiRealmsSurvivalSpawn();

        @Nullable Resource<Image> guiRealmsUpload();

        @Nullable Resource<Image> guiRecipeBook();

        @Nullable Resource<Image> guiSpritesAdvancementsBoxObtained();

        @Nullable Resource<Image> guiSpritesAdvancementsBoxUnobtained();

        @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameObtained();

        @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameUnobtained();

        @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameObtained();

        @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameUnobtained();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeft();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeftSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddle();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddleSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRight();

        @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRightSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeft();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeftSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddle();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddleSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRight();

        @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRightSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottom();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottomSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddle();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddleSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTop();

        @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTopSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottom();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottomSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddle();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddleSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightTop();

        @Nullable Resource<Image> guiSpritesAdvancementsTabRightTopSelected();

        @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameObtained();

        @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameUnobtained();

        @Nullable Resource<Image> guiSpritesAdvancementsTitleBox();

        @Nullable Resource<Image> guiSpritesBossBarBlueBackground();

        @Nullable Resource<Image> guiSpritesBossBarBlueProgress();

        @Nullable Resource<Image> guiSpritesBossBarGreenBackground();

        @Nullable Resource<Image> guiSpritesBossBarGreenProgress();

        @Nullable Resource<Image> guiSpritesBossBarNotched10Background();

        @Nullable Resource<Image> guiSpritesBossBarNotched10Progress();

        @Nullable Resource<Image> guiSpritesBossBarNotched12Background();

        @Nullable Resource<Image> guiSpritesBossBarNotched12Progress();

        @Nullable Resource<Image> guiSpritesBossBarNotched20Background();

        @Nullable Resource<Image> guiSpritesBossBarNotched20Progress();

        @Nullable Resource<Image> guiSpritesBossBarNotched6Background();

        @Nullable Resource<Image> guiSpritesBossBarNotched6Progress();

        @Nullable Resource<Image> guiSpritesBossBarPinkBackground();

        @Nullable Resource<Image> guiSpritesBossBarPinkProgress();

        @Nullable Resource<Image> guiSpritesBossBarPurpleBackground();

        @Nullable Resource<Image> guiSpritesBossBarPurpleProgress();

        @Nullable Resource<Image> guiSpritesBossBarRedBackground();

        @Nullable Resource<Image> guiSpritesBossBarRedProgress();

        @Nullable Resource<Image> guiSpritesBossBarWhiteBackground();

        @Nullable Resource<Image> guiSpritesBossBarWhiteProgress();

        @Nullable Resource<Image> guiSpritesBossBarYellowBackground();

        @Nullable Resource<Image> guiSpritesBossBarYellowProgress();

        @Nullable Resource<Image> guiSpritesContainerAnvilError();

        @Nullable Resource<Image> guiSpritesContainerAnvilTextField();

        @Nullable Resource<Image> guiSpritesContainerAnvilTextFieldDisabled();

        @Nullable Resource<Image> guiSpritesContainerBeaconButton();

        @Nullable Resource<Image> guiSpritesContainerBeaconButtonDisabled();

        @Nullable Resource<Image> guiSpritesContainerBeaconButtonHighlighted();

        @Nullable Resource<Image> guiSpritesContainerBeaconButtonSelected();

        @Nullable Resource<Image> guiSpritesContainerBeaconCancel();

        @Nullable Resource<Image> guiSpritesContainerBeaconConfirm();

        @Nullable Resource<Image> guiSpritesContainerBlastFurnaceBurnProgress();

        @Nullable Resource<Image> guiSpritesContainerBlastFurnaceLitProgress();

        @Nullable Resource<Image> guiSpritesContainerBrewingStandBrewProgress();

        @Nullable Resource<Image> guiSpritesContainerBrewingStandBubbles();

        @Nullable Resource<Image> guiSpritesContainerBrewingStandFuelLength();

        @Nullable Resource<Image> guiSpritesContainerBundleBackground();

        @Nullable Resource<Image> guiSpritesContainerBundleBlockedSlot();

        @Nullable Resource<Image> guiSpritesContainerBundleSlot();

        @Nullable Resource<Image> guiSpritesContainerCartographyTableDuplicatedMap();

        @Nullable Resource<Image> guiSpritesContainerCartographyTableError();

        @Nullable Resource<Image> guiSpritesContainerCartographyTableLocked();

        @Nullable Resource<Image> guiSpritesContainerCartographyTableMap();

        @Nullable Resource<Image> guiSpritesContainerCartographyTableScaledMap();

        @Nullable Resource<Image> guiSpritesContainerCrafterDisabledSlot();

        @Nullable Resource<Image> guiSpritesContainerCrafterPoweredRedstone();

        @Nullable Resource<Image> guiSpritesContainerCrafterUnpoweredRedstone();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScroller();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScrollerDisabled();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected1();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected2();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected3();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected4();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected5();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected6();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected7();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected1();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected2();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected3();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected4();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected5();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected6();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected7();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected1();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected2();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected3();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected4();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected5();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected6();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected7();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected1();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected2();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected3();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected4();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected5();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected6();

        @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected7();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlot();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotDisabled();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotHighlighted();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1Disabled();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2Disabled();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3();

        @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3Disabled();

        @Nullable Resource<Image> guiSpritesContainerFurnaceBurnProgress();

        @Nullable Resource<Image> guiSpritesContainerFurnaceLitProgress();

        @Nullable Resource<Image> guiSpritesContainerGrindstoneError();

        @Nullable Resource<Image> guiSpritesContainerHorseArmorSlot();

        @Nullable Resource<Image> guiSpritesContainerHorseChestSlots();

        @Nullable Resource<Image> guiSpritesContainerHorseLlamaArmorSlot();

        @Nullable Resource<Image> guiSpritesContainerHorseSaddleSlot();

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundLarge();

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundSmall();

        @Nullable Resource<Image> guiSpritesContainerLoomBannerSlot();

        @Nullable Resource<Image> guiSpritesContainerLoomDyeSlot();

        @Nullable Resource<Image> guiSpritesContainerLoomError();

        @Nullable Resource<Image> guiSpritesContainerLoomPattern();

        @Nullable Resource<Image> guiSpritesContainerLoomPatternHighlighted();

        @Nullable Resource<Image> guiSpritesContainerLoomPatternSelected();

        @Nullable Resource<Image> guiSpritesContainerLoomPatternSlot();

        @Nullable Resource<Image> guiSpritesContainerLoomScroller();

        @Nullable Resource<Image> guiSpritesContainerLoomScrollerDisabled();

        @Nullable Resource<Image> guiSpritesContainerSlot();

        @Nullable Resource<Image> guiSpritesContainerSmithingError();

        @Nullable Resource<Image> guiSpritesContainerSmokerBurnProgress();

        @Nullable Resource<Image> guiSpritesContainerSmokerLitProgress();

        @Nullable Resource<Image> guiSpritesContainerStonecutterRecipe();

        @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeHighlighted();

        @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeSelected();

        @Nullable Resource<Image> guiSpritesContainerStonecutterScroller();

        @Nullable Resource<Image> guiSpritesContainerStonecutterScrollerDisabled();

        @Nullable Resource<Image> guiSpritesContainerVillagerDiscountStrikethrough();

        @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarBackground();

        @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarCurrent();

        @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarResult();

        @Nullable Resource<Image> guiSpritesContainerVillagerOutOfStock();

        @Nullable Resource<Image> guiSpritesContainerVillagerScroller();

        @Nullable Resource<Image> guiSpritesContainerVillagerScrollerDisabled();

        @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrow();

        @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrowOutOfStock();

        @Nullable Resource<Image> guiSpritesGamemodeSwitcherSelection();

        @Nullable Resource<Image> guiSpritesGamemodeSwitcherSlot();

        @Nullable Resource<Image> guiSpritesHudAir();

        @Nullable Resource<Image> guiSpritesHudAirBursting();

        @Nullable Resource<Image> guiSpritesHudArmorEmpty();

        @Nullable Resource<Image> guiSpritesHudArmorFull();

        @Nullable Resource<Image> guiSpritesHudArmorHalf();

        @Nullable Resource<Image> guiSpritesHudCrosshair();

        @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorBackground();

        @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorFull();

        @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorProgress();

        @Nullable Resource<Image> guiSpritesHudEffectBackground();

        @Nullable Resource<Image> guiSpritesHudEffectBackgroundAmbient();

        @Nullable Resource<Image> guiSpritesHudExperienceBarBackground();

        @Nullable Resource<Image> guiSpritesHudExperienceBarProgress();

        @Nullable Resource<Image> guiSpritesHudFoodEmpty();

        @Nullable Resource<Image> guiSpritesHudFoodEmptyHunger();

        @Nullable Resource<Image> guiSpritesHudFoodFull();

        @Nullable Resource<Image> guiSpritesHudFoodFullHunger();

        @Nullable Resource<Image> guiSpritesHudFoodHalf();

        @Nullable Resource<Image> guiSpritesHudFoodHalfHunger();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFull();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalf();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFull();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalf();

        @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartContainer();

        @Nullable Resource<Image> guiSpritesHudHeartContainerBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartContainerHardcore();

        @Nullable Resource<Image> guiSpritesHudHeartContainerHardcoreBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenFull();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHalf();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFull();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalf();

        @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartFull();

        @Nullable Resource<Image> guiSpritesHudHeartFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartHalf();

        @Nullable Resource<Image> guiSpritesHudHeartHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartHardcoreFull();

        @Nullable Resource<Image> guiSpritesHudHeartHardcoreFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalf();

        @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedFull();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalf();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFull();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalf();

        @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartVehicleContainer();

        @Nullable Resource<Image> guiSpritesHudHeartVehicleFull();

        @Nullable Resource<Image> guiSpritesHudHeartVehicleHalf();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredFull();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHalf();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFull();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFullBlinking();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalf();

        @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalfBlinking();

        @Nullable Resource<Image> guiSpritesHudHotbar();

        @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorBackground();

        @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorProgress();

        @Nullable Resource<Image> guiSpritesHudHotbarOffhandLeft();

        @Nullable Resource<Image> guiSpritesHudHotbarOffhandRight();

        @Nullable Resource<Image> guiSpritesHudHotbarSelection();

        @Nullable Resource<Image> guiSpritesHudJumpBarBackground();

        @Nullable Resource<Image> guiSpritesHudJumpBarCooldown();

        @Nullable Resource<Image> guiSpritesHudJumpBarProgress();

        @Nullable Resource<Image> guiSpritesIconAccessibility();

        @Nullable Resource<Image> guiSpritesIconChatModified();

        @Nullable Resource<Image> guiSpritesIconCheckmark();

        @Nullable Resource<Image> guiSpritesIconDraftReport();

        @Nullable Resource<Image> guiSpritesIconInfo();

        @Nullable Resource<Image> guiSpritesIconInvite();

        @Nullable Resource<Image> guiSpritesIconLanguage();

        @Nullable Resource<Image> guiSpritesIconLink();

        @Nullable Resource<Image> guiSpritesIconLinkHighlighted();

        @Nullable Resource<Image> guiSpritesIconNewRealm();

        @Nullable Resource<Image> guiSpritesIconNews();

        @Nullable Resource<Image> guiSpritesIconPing1();

        @Nullable Resource<Image> guiSpritesIconPing2();

        @Nullable Resource<Image> guiSpritesIconPing3();

        @Nullable Resource<Image> guiSpritesIconPing4();

        @Nullable Resource<Image> guiSpritesIconPing5();

        @Nullable Resource<Image> guiSpritesIconPingUnknown();

        @Nullable Resource<Image> guiSpritesIconSearch();

        @Nullable Resource<Image> guiSpritesIconTrialAvailable();

        @Nullable Resource<Image> guiSpritesIconUnseenNotification();

        @Nullable Resource<Image> guiSpritesIconVideoLink();

        @Nullable Resource<Image> guiSpritesIconVideoLinkHighlighted();

        @Nullable Resource<Image> guiSpritesNotification1();

        @Nullable Resource<Image> guiSpritesNotification2();

        @Nullable Resource<Image> guiSpritesNotification3();

        @Nullable Resource<Image> guiSpritesNotification4();

        @Nullable Resource<Image> guiSpritesNotification5();

        @Nullable Resource<Image> guiSpritesNotificationMore();

        @Nullable Resource<Image> guiSpritesPendingInviteAccept();

        @Nullable Resource<Image> guiSpritesPendingInviteAcceptHighlighted();

        @Nullable Resource<Image> guiSpritesPendingInviteReject();

        @Nullable Resource<Image> guiSpritesPendingInviteRejectHighlighted();

        @Nullable Resource<Image> guiSpritesPlayerListMakeOperator();

        @Nullable Resource<Image> guiSpritesPlayerListRemoveOperator();

        @Nullable Resource<Image> guiSpritesPlayerListRemovePlayer();

        @Nullable Resource<Image> guiSpritesPopupBackground();

        @Nullable Resource<Image> guiSpritesRealmStatusClosed();

        @Nullable Resource<Image> guiSpritesRealmStatusExpired();

        @Nullable Resource<Image> guiSpritesRealmStatusExpiresSoon();

        @Nullable Resource<Image> guiSpritesRealmStatusOpen();

        @Nullable Resource<Image> guiSpritesRecipeBookButton();

        @Nullable Resource<Image> guiSpritesRecipeBookButtonHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlay();

        @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabled();

        @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabled();

        @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabled();

        @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabled();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabled();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlay();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabled();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabledHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookOverlayRecipe();

        @Nullable Resource<Image> guiSpritesRecipeBookPageBackward();

        @Nullable Resource<Image> guiSpritesRecipeBookPageBackwardHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookPageForward();

        @Nullable Resource<Image> guiSpritesRecipeBookPageForwardHighlighted();

        @Nullable Resource<Image> guiSpritesRecipeBookSlotCraftable();

        @Nullable Resource<Image> guiSpritesRecipeBookSlotManyCraftable();

        @Nullable Resource<Image> guiSpritesRecipeBookSlotManyUncraftable();

        @Nullable Resource<Image> guiSpritesRecipeBookSlotUncraftable();

        @Nullable Resource<Image> guiSpritesRecipeBookTab();

        @Nullable Resource<Image> guiSpritesRecipeBookTabSelected();

        @Nullable Resource<Image> guiSpritesServerListIncompatible();

        @Nullable Resource<Image> guiSpritesServerListJoin();

        @Nullable Resource<Image> guiSpritesServerListJoinHighlighted();

        @Nullable Resource<Image> guiSpritesServerListMoveDown();

        @Nullable Resource<Image> guiSpritesServerListMoveDownHighlighted();

        @Nullable Resource<Image> guiSpritesServerListMoveUp();

        @Nullable Resource<Image> guiSpritesServerListMoveUpHighlighted();

        @Nullable Resource<Image> guiSpritesServerListPing1();

        @Nullable Resource<Image> guiSpritesServerListPing2();

        @Nullable Resource<Image> guiSpritesServerListPing3();

        @Nullable Resource<Image> guiSpritesServerListPing4();

        @Nullable Resource<Image> guiSpritesServerListPing5();

        @Nullable Resource<Image> guiSpritesServerListPinging1();

        @Nullable Resource<Image> guiSpritesServerListPinging2();

        @Nullable Resource<Image> guiSpritesServerListPinging3();

        @Nullable Resource<Image> guiSpritesServerListPinging4();

        @Nullable Resource<Image> guiSpritesServerListPinging5();

        @Nullable Resource<Image> guiSpritesServerListUnreachable();

        @Nullable Resource<Image> guiSpritesSocialInteractionsBackground();

        @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButton();

        @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButtonHighlighted();

        @Nullable Resource<Image> guiSpritesSocialInteractionsReportButton();

        @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonDisabled();

        @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonHighlighted();

        @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButton();

        @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButtonHighlighted();

        @Nullable Resource<Image> guiSpritesSpectatorClose();

        @Nullable Resource<Image> guiSpritesSpectatorScrollLeft();

        @Nullable Resource<Image> guiSpritesSpectatorScrollRight();

        @Nullable Resource<Image> guiSpritesSpectatorTeleportToPlayer();

        @Nullable Resource<Image> guiSpritesSpectatorTeleportToTeam();

        @Nullable Resource<Image> guiSpritesStatisticsBlockMined();

        @Nullable Resource<Image> guiSpritesStatisticsHeader();

        @Nullable Resource<Image> guiSpritesStatisticsItemBroken();

        @Nullable Resource<Image> guiSpritesStatisticsItemCrafted();

        @Nullable Resource<Image> guiSpritesStatisticsItemDropped();

        @Nullable Resource<Image> guiSpritesStatisticsItemPickedUp();

        @Nullable Resource<Image> guiSpritesStatisticsItemUsed();

        @Nullable Resource<Image> guiSpritesStatisticsSortDown();

        @Nullable Resource<Image> guiSpritesStatisticsSortUp();

        @Nullable Resource<Image> guiSpritesToastAdvancement();

        @Nullable Resource<Image> guiSpritesToastMouse();

        @Nullable Resource<Image> guiSpritesToastMovementKeys();

        @Nullable Resource<Image> guiSpritesToastRecipe();

        @Nullable Resource<Image> guiSpritesToastRecipeBook();

        @Nullable Resource<Image> guiSpritesToastRightClick();

        @Nullable Resource<Image> guiSpritesToastSocialInteractions();

        @Nullable Resource<Image> guiSpritesToastSystem();

        @Nullable Resource<Image> guiSpritesToastTree();

        @Nullable Resource<Image> guiSpritesToastTutorial();

        @Nullable Resource<Image> guiSpritesToastWoodenPlanks();

        @Nullable Resource<Image> guiSpritesTransferableListMoveDown();

        @Nullable Resource<Image> guiSpritesTransferableListMoveDownHighlighted();

        @Nullable Resource<Image> guiSpritesTransferableListMoveUp();

        @Nullable Resource<Image> guiSpritesTransferableListMoveUpHighlighted();

        @Nullable Resource<Image> guiSpritesTransferableListSelect();

        @Nullable Resource<Image> guiSpritesTransferableListSelectHighlighted();

        @Nullable Resource<Image> guiSpritesTransferableListUnselect();

        @Nullable Resource<Image> guiSpritesTransferableListUnselectHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetButton();

        @Nullable Resource<Image> guiSpritesWidgetButtonDisabled();

        @Nullable Resource<Image> guiSpritesWidgetButtonHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetCheckbox();

        @Nullable Resource<Image> guiSpritesWidgetCheckboxHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetCheckboxSelected();

        @Nullable Resource<Image> guiSpritesWidgetCheckboxSelectedHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetCrossButton();

        @Nullable Resource<Image> guiSpritesWidgetCrossButtonHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetLockedButton();

        @Nullable Resource<Image> guiSpritesWidgetLockedButtonDisabled();

        @Nullable Resource<Image> guiSpritesWidgetLockedButtonHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetPageBackward();

        @Nullable Resource<Image> guiSpritesWidgetPageBackwardHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetPageForward();

        @Nullable Resource<Image> guiSpritesWidgetPageForwardHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetScroller();

        @Nullable Resource<Image> guiSpritesWidgetScrollerBackground();

        @Nullable Resource<Image> guiSpritesWidgetSlider();

        @Nullable Resource<Image> guiSpritesWidgetSliderHandle();

        @Nullable Resource<Image> guiSpritesWidgetSliderHandleHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetSliderHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetSlotFrame();

        @Nullable Resource<Image> guiSpritesWidgetTab();

        @Nullable Resource<Image> guiSpritesWidgetTabHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetTabSelected();

        @Nullable Resource<Image> guiSpritesWidgetTabSelectedHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetTextField();

        @Nullable Resource<Image> guiSpritesWidgetTextFieldHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetUnlockedButton();

        @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonDisabled();

        @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonHighlighted();

        @Nullable Resource<Image> guiSpritesWorldListError();

        @Nullable Resource<Image> guiSpritesWorldListErrorHighlighted();

        @Nullable Resource<Image> guiSpritesWorldListJoin();

        @Nullable Resource<Image> guiSpritesWorldListJoinHighlighted();

        @Nullable Resource<Image> guiSpritesWorldListMarkedJoin();

        @Nullable Resource<Image> guiSpritesWorldListMarkedJoinHighlighted();

        @Nullable Resource<Image> guiSpritesWorldListWarning();

        @Nullable Resource<Image> guiSpritesWorldListWarningHighlighted();

        @Nullable Resource<Image> guiTabHeaderBackground();

        @Nullable Resource<Image> guiTitleBackgroundPanorama0();

        @Nullable Resource<Image> guiTitleBackgroundPanorama1();

        @Nullable Resource<Image> guiTitleBackgroundPanorama2();

        @Nullable Resource<Image> guiTitleBackgroundPanorama3();

        @Nullable Resource<Image> guiTitleBackgroundPanorama4();

        @Nullable Resource<Image> guiTitleBackgroundPanorama5();

        @Nullable Resource<Image> guiTitleBackgroundPanoramaOverlay();

        @Nullable Resource<Image> guiTitleEdition();

        @Nullable Resource<Image> guiTitleMinceraft();

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojangstudios();

        @Nullable Resource<Image> guiTitleRealms();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemAcaciaChestBoat();

        @Nullable Resource<Image> itemAcaciaDoor();

        @Nullable Resource<Image> itemAcaciaHangingSign();

        @Nullable Resource<Image> itemAcaciaSign();

        @Nullable Resource<Image> itemAmethystShard();

        @Nullable Resource<Image> itemAnglerPotterySherd();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemArcherPotterySherd();

        @Nullable Resource<Image> itemArmadilloScute();

        @Nullable Resource<Image> itemArmorStand();

        @Nullable Resource<Image> itemArmsUpPotterySherd();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemAxolotlBucket();

        @Nullable Resource<Image> itemBakedPotato();

        @Nullable Resource<Image> itemBamboo();

        @Nullable Resource<Image> itemBambooChestRaft();

        @Nullable Resource<Image> itemBambooDoor();

        @Nullable Resource<Image> itemBambooHangingSign();

        @Nullable Resource<Image> itemBambooRaft();

        @Nullable Resource<Image> itemBambooSign();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBeef();

        @Nullable Resource<Image> itemBeetroot();

        @Nullable Resource<Image> itemBeetrootSeeds();

        @Nullable Resource<Image> itemBeetrootSoup();

        @Nullable Resource<Image> itemBell();

        @Nullable Resource<Image> itemBirchBoat();

        @Nullable Resource<Image> itemBirchChestBoat();

        @Nullable Resource<Image> itemBirchDoor();

        @Nullable Resource<Image> itemBirchHangingSign();

        @Nullable Resource<Image> itemBirchSign();

        @Nullable Resource<Image> itemBlackCandle();

        @Nullable Resource<Image> itemBlackDye();

        @Nullable Resource<Image> itemBladePotterySherd();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBlueCandle();

        @Nullable Resource<Image> itemBlueDye();

        @Nullable Resource<Image> itemBoltArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemBone();

        @Nullable Resource<Image> itemBoneMeal();

        @Nullable Resource<Image> itemBook();

        @Nullable Resource<Image> itemBow();

        @Nullable Resource<Image> itemBowPulling0();

        @Nullable Resource<Image> itemBowPulling1();

        @Nullable Resource<Image> itemBowPulling2();

        @Nullable Resource<Image> itemBowl();

        @Nullable Resource<Image> itemBread();

        @Nullable Resource<Image> itemBreezeRod();

        @Nullable Resource<Image> itemBrewerPotterySherd();

        @Nullable Resource<Image> itemBrewingStand();

        @Nullable Resource<Image> itemBrick();

        @Nullable Resource<Image> itemBrokenElytra();

        @Nullable Resource<Image> itemBrownCandle();

        @Nullable Resource<Image> itemBrownDye();

        @Nullable Resource<Image> itemBrush();

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemBundle();

        @Nullable Resource<Image> itemBundleFilled();

        @Nullable Resource<Image> itemBurnPotterySherd();

        @Nullable Resource<Image> itemCake();

        @Nullable Resource<Image> itemCampfire();

        @Nullable Resource<Image> itemCandle();

        @Nullable Resource<Image> itemCarrot();

        @Nullable Resource<Image> itemCarrotOnAStick();

        @Nullable Resource<Image> itemCauldron();

        @Nullable Resource<Image> itemChain();

        @Nullable Resource<Image> itemChainmailBoots();

        @Nullable Resource<Image> itemChainmailChestplate();

        @Nullable Resource<Image> itemChainmailHelmet();

        @Nullable Resource<Image> itemChainmailLeggings();

        @Nullable Resource<Image> itemCharcoal();

        @Nullable Resource<Image> itemCherryBoat();

        @Nullable Resource<Image> itemCherryChestBoat();

        @Nullable Resource<Image> itemCherryDoor();

        @Nullable Resource<Image> itemCherryHangingSign();

        @Nullable Resource<Image> itemCherrySign();

        @Nullable Resource<Image> itemChestMinecart();

        @Nullable Resource<Image> itemChicken();

        @Nullable Resource<Image> itemChorusFruit();

        @Nullable Resource<Image> itemClayBall();

        @Nullable Resource<Image> itemClock00();

        @Nullable Resource<Image> itemClock01();

        @Nullable Resource<Image> itemClock02();

        @Nullable Resource<Image> itemClock03();

        @Nullable Resource<Image> itemClock04();

        @Nullable Resource<Image> itemClock05();

        @Nullable Resource<Image> itemClock06();

        @Nullable Resource<Image> itemClock07();

        @Nullable Resource<Image> itemClock08();

        @Nullable Resource<Image> itemClock09();

        @Nullable Resource<Image> itemClock10();

        @Nullable Resource<Image> itemClock11();

        @Nullable Resource<Image> itemClock12();

        @Nullable Resource<Image> itemClock13();

        @Nullable Resource<Image> itemClock14();

        @Nullable Resource<Image> itemClock15();

        @Nullable Resource<Image> itemClock16();

        @Nullable Resource<Image> itemClock17();

        @Nullable Resource<Image> itemClock18();

        @Nullable Resource<Image> itemClock19();

        @Nullable Resource<Image> itemClock20();

        @Nullable Resource<Image> itemClock21();

        @Nullable Resource<Image> itemClock22();

        @Nullable Resource<Image> itemClock23();

        @Nullable Resource<Image> itemClock24();

        @Nullable Resource<Image> itemClock25();

        @Nullable Resource<Image> itemClock26();

        @Nullable Resource<Image> itemClock27();

        @Nullable Resource<Image> itemClock28();

        @Nullable Resource<Image> itemClock29();

        @Nullable Resource<Image> itemClock30();

        @Nullable Resource<Image> itemClock31();

        @Nullable Resource<Image> itemClock32();

        @Nullable Resource<Image> itemClock33();

        @Nullable Resource<Image> itemClock34();

        @Nullable Resource<Image> itemClock35();

        @Nullable Resource<Image> itemClock36();

        @Nullable Resource<Image> itemClock37();

        @Nullable Resource<Image> itemClock38();

        @Nullable Resource<Image> itemClock39();

        @Nullable Resource<Image> itemClock40();

        @Nullable Resource<Image> itemClock41();

        @Nullable Resource<Image> itemClock42();

        @Nullable Resource<Image> itemClock43();

        @Nullable Resource<Image> itemClock44();

        @Nullable Resource<Image> itemClock45();

        @Nullable Resource<Image> itemClock46();

        @Nullable Resource<Image> itemClock47();

        @Nullable Resource<Image> itemClock48();

        @Nullable Resource<Image> itemClock49();

        @Nullable Resource<Image> itemClock50();

        @Nullable Resource<Image> itemClock51();

        @Nullable Resource<Image> itemClock52();

        @Nullable Resource<Image> itemClock53();

        @Nullable Resource<Image> itemClock54();

        @Nullable Resource<Image> itemClock55();

        @Nullable Resource<Image> itemClock56();

        @Nullable Resource<Image> itemClock57();

        @Nullable Resource<Image> itemClock58();

        @Nullable Resource<Image> itemClock59();

        @Nullable Resource<Image> itemClock60();

        @Nullable Resource<Image> itemClock61();

        @Nullable Resource<Image> itemClock62();

        @Nullable Resource<Image> itemClock63();

        @Nullable Resource<Image> itemCoal();

        @Nullable Resource<Image> itemCoastArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemCocoaBeans();

        @Nullable Resource<Image> itemCod();

        @Nullable Resource<Image> itemCodBucket();

        @Nullable Resource<Image> itemCommandBlockMinecart();

        @Nullable Resource<Image> itemComparator();

        @Nullable Resource<Image> itemCompass00();

        @Nullable Resource<Image> itemCompass01();

        @Nullable Resource<Image> itemCompass02();

        @Nullable Resource<Image> itemCompass03();

        @Nullable Resource<Image> itemCompass04();

        @Nullable Resource<Image> itemCompass05();

        @Nullable Resource<Image> itemCompass06();

        @Nullable Resource<Image> itemCompass07();

        @Nullable Resource<Image> itemCompass08();

        @Nullable Resource<Image> itemCompass09();

        @Nullable Resource<Image> itemCompass10();

        @Nullable Resource<Image> itemCompass11();

        @Nullable Resource<Image> itemCompass12();

        @Nullable Resource<Image> itemCompass13();

        @Nullable Resource<Image> itemCompass14();

        @Nullable Resource<Image> itemCompass15();

        @Nullable Resource<Image> itemCompass16();

        @Nullable Resource<Image> itemCompass17();

        @Nullable Resource<Image> itemCompass18();

        @Nullable Resource<Image> itemCompass19();

        @Nullable Resource<Image> itemCompass20();

        @Nullable Resource<Image> itemCompass21();

        @Nullable Resource<Image> itemCompass22();

        @Nullable Resource<Image> itemCompass23();

        @Nullable Resource<Image> itemCompass24();

        @Nullable Resource<Image> itemCompass25();

        @Nullable Resource<Image> itemCompass26();

        @Nullable Resource<Image> itemCompass27();

        @Nullable Resource<Image> itemCompass28();

        @Nullable Resource<Image> itemCompass29();

        @Nullable Resource<Image> itemCompass30();

        @Nullable Resource<Image> itemCompass31();

        @Nullable Resource<Image> itemCookedBeef();

        @Nullable Resource<Image> itemCookedChicken();

        @Nullable Resource<Image> itemCookedCod();

        @Nullable Resource<Image> itemCookedMutton();

        @Nullable Resource<Image> itemCookedPorkchop();

        @Nullable Resource<Image> itemCookedRabbit();

        @Nullable Resource<Image> itemCookedSalmon();

        @Nullable Resource<Image> itemCookie();

        @Nullable Resource<Image> itemCopperDoor();

        @Nullable Resource<Image> itemCopperIngot();

        @Nullable Resource<Image> itemCreeperBannerPattern();

        @Nullable Resource<Image> itemCrimsonDoor();

        @Nullable Resource<Image> itemCrimsonHangingSign();

        @Nullable Resource<Image> itemCrimsonSign();

        @Nullable Resource<Image> itemCrossbowArrow();

        @Nullable Resource<Image> itemCrossbowFirework();

        @Nullable Resource<Image> itemCrossbowPulling0();

        @Nullable Resource<Image> itemCrossbowPulling1();

        @Nullable Resource<Image> itemCrossbowPulling2();

        @Nullable Resource<Image> itemCrossbowStandby();

        @Nullable Resource<Image> itemCyanCandle();

        @Nullable Resource<Image> itemCyanDye();

        @Nullable Resource<Image> itemDangerPotterySherd();

        @Nullable Resource<Image> itemDarkOakBoat();

        @Nullable Resource<Image> itemDarkOakChestBoat();

        @Nullable Resource<Image> itemDarkOakDoor();

        @Nullable Resource<Image> itemDarkOakHangingSign();

        @Nullable Resource<Image> itemDarkOakSign();

        @Nullable Resource<Image> itemDiamond();

        @Nullable Resource<Image> itemDiamondAxe();

        @Nullable Resource<Image> itemDiamondBoots();

        @Nullable Resource<Image> itemDiamondChestplate();

        @Nullable Resource<Image> itemDiamondHelmet();

        @Nullable Resource<Image> itemDiamondHoe();

        @Nullable Resource<Image> itemDiamondHorseArmor();

        @Nullable Resource<Image> itemDiamondLeggings();

        @Nullable Resource<Image> itemDiamondPickaxe();

        @Nullable Resource<Image> itemDiamondShovel();

        @Nullable Resource<Image> itemDiamondSword();

        @Nullable Resource<Image> itemDiscFragment5();

        @Nullable Resource<Image> itemDragonBreath();

        @Nullable Resource<Image> itemDriedKelp();

        @Nullable Resource<Image> itemDuneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemEchoShard();

        @Nullable Resource<Image> itemEgg();

        @Nullable Resource<Image> itemElytra();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

        @Nullable Resource<Image> itemEmptyArmorSlotShield();

        @Nullable Resource<Image> itemEmptySlotAmethystShard();

        @Nullable Resource<Image> itemEmptySlotAxe();

        @Nullable Resource<Image> itemEmptySlotDiamond();

        @Nullable Resource<Image> itemEmptySlotEmerald();

        @Nullable Resource<Image> itemEmptySlotHoe();

        @Nullable Resource<Image> itemEmptySlotIngot();

        @Nullable Resource<Image> itemEmptySlotLapisLazuli();

        @Nullable Resource<Image> itemEmptySlotPickaxe();

        @Nullable Resource<Image> itemEmptySlotQuartz();

        @Nullable Resource<Image> itemEmptySlotRedstoneDust();

        @Nullable Resource<Image> itemEmptySlotShovel();

        @Nullable Resource<Image> itemEmptySlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> itemEmptySlotSmithingTemplateNetheriteUpgrade();

        @Nullable Resource<Image> itemEmptySlotSword();

        @Nullable Resource<Image> itemEnchantedBook();

        @Nullable Resource<Image> itemEndCrystal();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemExperienceBottle();

        @Nullable Resource<Image> itemExplorerPotterySherd();

        @Nullable Resource<Image> itemExposedCopperDoor();

        @Nullable Resource<Image> itemEyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemFeather();

        @Nullable Resource<Image> itemFermentedSpiderEye();

        @Nullable Resource<Image> itemFilledMap();

        @Nullable Resource<Image> itemFilledMapMarkings();

        @Nullable Resource<Image> itemFireCharge();

        @Nullable Resource<Image> itemFireworkRocket();

        @Nullable Resource<Image> itemFireworkStar();

        @Nullable Resource<Image> itemFireworkStarOverlay();

        @Nullable Resource<Image> itemFishingRod();

        @Nullable Resource<Image> itemFishingRodCast();

        @Nullable Resource<Image> itemFlint();

        @Nullable Resource<Image> itemFlintAndSteel();

        @Nullable Resource<Image> itemFlowArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemFlowBannerPattern();

        @Nullable Resource<Image> itemFlowPotterySherd();

        @Nullable Resource<Image> itemFlowerBannerPattern();

        @Nullable Resource<Image> itemFlowerPot();

        @Nullable Resource<Image> itemFriendPotterySherd();

        @Nullable Resource<Image> itemFurnaceMinecart();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlassBottle();

        @Nullable Resource<Image> itemGlisteringMelonSlice();

        @Nullable Resource<Image> itemGlobeBannerPattern();

        @Nullable Resource<Image> itemGlowBerries();

        @Nullable Resource<Image> itemGlowInkSac();

        @Nullable Resource<Image> itemGlowItemFrame();

        @Nullable Resource<Image> itemGlowstoneDust();

        @Nullable Resource<Image> itemGoatHorn();

        @Nullable Resource<Image> itemGoldIngot();

        @Nullable Resource<Image> itemGoldNugget();

        @Nullable Resource<Image> itemGoldenApple();

        @Nullable Resource<Image> itemGoldenAxe();

        @Nullable Resource<Image> itemGoldenBoots();

        @Nullable Resource<Image> itemGoldenCarrot();

        @Nullable Resource<Image> itemGoldenChestplate();

        @Nullable Resource<Image> itemGoldenHelmet();

        @Nullable Resource<Image> itemGoldenHoe();

        @Nullable Resource<Image> itemGoldenHorseArmor();

        @Nullable Resource<Image> itemGoldenLeggings();

        @Nullable Resource<Image> itemGoldenPickaxe();

        @Nullable Resource<Image> itemGoldenShovel();

        @Nullable Resource<Image> itemGoldenSword();

        @Nullable Resource<Image> itemGrayCandle();

        @Nullable Resource<Image> itemGrayDye();

        @Nullable Resource<Image> itemGreenCandle();

        @Nullable Resource<Image> itemGreenDye();

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemGusterBannerPattern();

        @Nullable Resource<Image> itemGusterPotterySherd();

        @Nullable Resource<Image> itemHeartOfTheSea();

        @Nullable Resource<Image> itemHeartPotterySherd();

        @Nullable Resource<Image> itemHeartbreakPotterySherd();

        @Nullable Resource<Image> itemHoneyBottle();

        @Nullable Resource<Image> itemHoneycomb();

        @Nullable Resource<Image> itemHopper();

        @Nullable Resource<Image> itemHopperMinecart();

        @Nullable Resource<Image> itemHostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemHowlPotterySherd();

        @Nullable Resource<Image> itemInkSac();

        @Nullable Resource<Image> itemIronAxe();

        @Nullable Resource<Image> itemIronBoots();

        @Nullable Resource<Image> itemIronChestplate();

        @Nullable Resource<Image> itemIronDoor();

        @Nullable Resource<Image> itemIronHelmet();

        @Nullable Resource<Image> itemIronHoe();

        @Nullable Resource<Image> itemIronHorseArmor();

        @Nullable Resource<Image> itemIronIngot();

        @Nullable Resource<Image> itemIronLeggings();

        @Nullable Resource<Image> itemIronNugget();

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

        @Nullable Resource<Image> itemJungleBoat();

        @Nullable Resource<Image> itemJungleChestBoat();

        @Nullable Resource<Image> itemJungleDoor();

        @Nullable Resource<Image> itemJungleHangingSign();

        @Nullable Resource<Image> itemJungleSign();

        @Nullable Resource<Image> itemKelp();

        @Nullable Resource<Image> itemKnowledgeBook();

        @Nullable Resource<Image> itemLantern();

        @Nullable Resource<Image> itemLapisLazuli();

        @Nullable Resource<Image> itemLavaBucket();

        @Nullable Resource<Image> itemLead();

        @Nullable Resource<Image> itemLeather();

        @Nullable Resource<Image> itemLeatherBoots();

        @Nullable Resource<Image> itemLeatherBootsOverlay();

        @Nullable Resource<Image> itemLeatherChestplate();

        @Nullable Resource<Image> itemLeatherChestplateOverlay();

        @Nullable Resource<Image> itemLeatherHelmet();

        @Nullable Resource<Image> itemLeatherHelmetOverlay();

        @Nullable Resource<Image> itemLeatherHorseArmor();

        @Nullable Resource<Image> itemLeatherLeggings();

        @Nullable Resource<Image> itemLeatherLeggingsOverlay();

        @Nullable Resource<Image> itemLight();

        @Nullable Resource<Image> itemLight00();

        @Nullable Resource<Image> itemLight01();

        @Nullable Resource<Image> itemLight02();

        @Nullable Resource<Image> itemLight03();

        @Nullable Resource<Image> itemLight04();

        @Nullable Resource<Image> itemLight05();

        @Nullable Resource<Image> itemLight06();

        @Nullable Resource<Image> itemLight07();

        @Nullable Resource<Image> itemLight08();

        @Nullable Resource<Image> itemLight09();

        @Nullable Resource<Image> itemLight10();

        @Nullable Resource<Image> itemLight11();

        @Nullable Resource<Image> itemLight12();

        @Nullable Resource<Image> itemLight13();

        @Nullable Resource<Image> itemLight14();

        @Nullable Resource<Image> itemLight15();

        @Nullable Resource<Image> itemLightBlueCandle();

        @Nullable Resource<Image> itemLightBlueDye();

        @Nullable Resource<Image> itemLightGrayCandle();

        @Nullable Resource<Image> itemLightGrayDye();

        @Nullable Resource<Image> itemLimeCandle();

        @Nullable Resource<Image> itemLimeDye();

        @Nullable Resource<Image> itemLingeringPotion();

        @Nullable Resource<Image> itemMace();

        @Nullable Resource<Image> itemMagentaCandle();

        @Nullable Resource<Image> itemMagentaDye();

        @Nullable Resource<Image> itemMagmaCream();

        @Nullable Resource<Image> itemMangroveBoat();

        @Nullable Resource<Image> itemMangroveChestBoat();

        @Nullable Resource<Image> itemMangroveDoor();

        @Nullable Resource<Image> itemMangroveHangingSign();

        @Nullable Resource<Image> itemMangrovePropagule();

        @Nullable Resource<Image> itemMangroveSign();

        @Nullable Resource<Image> itemMap();

        @Nullable Resource<Image> itemMelonSeeds();

        @Nullable Resource<Image> itemMelonSlice();

        @Nullable Resource<Image> itemMilkBucket();

        @Nullable Resource<Image> itemMinecart();

        @Nullable Resource<Image> itemMinerPotterySherd();

        @Nullable Resource<Image> itemMojangBannerPattern();

        @Nullable Resource<Image> itemMournerPotterySherd();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemMusicDisc11();

        @Nullable Resource<Image> itemMusicDisc13();

        @Nullable Resource<Image> itemMusicDisc5();

        @Nullable Resource<Image> itemMusicDiscBlocks();

        @Nullable Resource<Image> itemMusicDiscCat();

        @Nullable Resource<Image> itemMusicDiscChirp();

        @Nullable Resource<Image> itemMusicDiscCreator();

        @Nullable Resource<Image> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Image> itemMusicDiscFar();

        @Nullable Resource<Image> itemMusicDiscMall();

        @Nullable Resource<Image> itemMusicDiscMellohi();

        @Nullable Resource<Image> itemMusicDiscOtherside();

        @Nullable Resource<Image> itemMusicDiscPigstep();

        @Nullable Resource<Image> itemMusicDiscPrecipice();

        @Nullable Resource<Image> itemMusicDiscRelic();

        @Nullable Resource<Image> itemMusicDiscStal();

        @Nullable Resource<Image> itemMusicDiscStrad();

        @Nullable Resource<Image> itemMusicDiscWait();

        @Nullable Resource<Image> itemMusicDiscWard();

        @Nullable Resource<Image> itemMutton();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNautilusShell();

        @Nullable Resource<Image> itemNetherBrick();

        @Nullable Resource<Image> itemNetherSprouts();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetheriteAxe();

        @Nullable Resource<Image> itemNetheriteBoots();

        @Nullable Resource<Image> itemNetheriteChestplate();

        @Nullable Resource<Image> itemNetheriteHelmet();

        @Nullable Resource<Image> itemNetheriteHoe();

        @Nullable Resource<Image> itemNetheriteIngot();

        @Nullable Resource<Image> itemNetheriteLeggings();

        @Nullable Resource<Image> itemNetheritePickaxe();

        @Nullable Resource<Image> itemNetheriteScrap();

        @Nullable Resource<Image> itemNetheriteShovel();

        @Nullable Resource<Image> itemNetheriteSword();

        @Nullable Resource<Image> itemNetheriteUpgradeSmithingTemplate();

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemOakChestBoat();

        @Nullable Resource<Image> itemOakDoor();

        @Nullable Resource<Image> itemOakHangingSign();

        @Nullable Resource<Image> itemOakSign();

        @Nullable Resource<Image> itemOminousBottle();

        @Nullable Resource<Image> itemOminousTrialKey();

        @Nullable Resource<Image> itemOrangeCandle();

        @Nullable Resource<Image> itemOrangeDye();

        @Nullable Resource<Image> itemOxidizedCopperDoor();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPhantomMembrane();

        @Nullable Resource<Image> itemPiglinBannerPattern();

        @Nullable Resource<Image> itemPinkCandle();

        @Nullable Resource<Image> itemPinkDye();

        @Nullable Resource<Image> itemPinkPetals();

        @Nullable Resource<Image> itemPitcherPlant();

        @Nullable Resource<Image> itemPitcherPod();

        @Nullable Resource<Image> itemPlentyPotterySherd();

        @Nullable Resource<Image> itemPointedDripstone();

        @Nullable Resource<Image> itemPoisonousPotato();

        @Nullable Resource<Image> itemPoppedChorusFruit();

        @Nullable Resource<Image> itemPorkchop();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotion();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPowderSnowBucket();

        @Nullable Resource<Image> itemPrismarineCrystals();

        @Nullable Resource<Image> itemPrismarineShard();

        @Nullable Resource<Image> itemPrizePotterySherd();

        @Nullable Resource<Image> itemPufferfish();

        @Nullable Resource<Image> itemPufferfishBucket();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemPumpkinSeeds();

        @Nullable Resource<Image> itemPurpleCandle();

        @Nullable Resource<Image> itemPurpleDye();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemRabbit();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitStew();

        @Nullable Resource<Image> itemRaiserArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemRawCopper();

        @Nullable Resource<Image> itemRawGold();

        @Nullable Resource<Image> itemRawIron();

        @Nullable Resource<Image> itemRecoveryCompass00();

        @Nullable Resource<Image> itemRecoveryCompass01();

        @Nullable Resource<Image> itemRecoveryCompass02();

        @Nullable Resource<Image> itemRecoveryCompass03();

        @Nullable Resource<Image> itemRecoveryCompass04();

        @Nullable Resource<Image> itemRecoveryCompass05();

        @Nullable Resource<Image> itemRecoveryCompass06();

        @Nullable Resource<Image> itemRecoveryCompass07();

        @Nullable Resource<Image> itemRecoveryCompass08();

        @Nullable Resource<Image> itemRecoveryCompass09();

        @Nullable Resource<Image> itemRecoveryCompass10();

        @Nullable Resource<Image> itemRecoveryCompass11();

        @Nullable Resource<Image> itemRecoveryCompass12();

        @Nullable Resource<Image> itemRecoveryCompass13();

        @Nullable Resource<Image> itemRecoveryCompass14();

        @Nullable Resource<Image> itemRecoveryCompass15();

        @Nullable Resource<Image> itemRecoveryCompass16();

        @Nullable Resource<Image> itemRecoveryCompass17();

        @Nullable Resource<Image> itemRecoveryCompass18();

        @Nullable Resource<Image> itemRecoveryCompass19();

        @Nullable Resource<Image> itemRecoveryCompass20();

        @Nullable Resource<Image> itemRecoveryCompass21();

        @Nullable Resource<Image> itemRecoveryCompass22();

        @Nullable Resource<Image> itemRecoveryCompass23();

        @Nullable Resource<Image> itemRecoveryCompass24();

        @Nullable Resource<Image> itemRecoveryCompass25();

        @Nullable Resource<Image> itemRecoveryCompass26();

        @Nullable Resource<Image> itemRecoveryCompass27();

        @Nullable Resource<Image> itemRecoveryCompass28();

        @Nullable Resource<Image> itemRecoveryCompass29();

        @Nullable Resource<Image> itemRecoveryCompass30();

        @Nullable Resource<Image> itemRecoveryCompass31();

        @Nullable Resource<Image> itemRedCandle();

        @Nullable Resource<Image> itemRedDye();

        @Nullable Resource<Image> itemRedstone();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRibArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemRottenFlesh();

        @Nullable Resource<Image> itemSaddle();

        @Nullable Resource<Image> itemSalmon();

        @Nullable Resource<Image> itemSalmonBucket();

        @Nullable Resource<Image> itemScrapePotterySherd();

        @Nullable Resource<Image> itemSeaPickle();

        @Nullable Resource<Image> itemSeagrass();

        @Nullable Resource<Image> itemSentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemShaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSheafPotterySherd();

        @Nullable Resource<Image> itemShears();

        @Nullable Resource<Image> itemShelterPotterySherd();

        @Nullable Resource<Image> itemShulkerShell();

        @Nullable Resource<Image> itemSilenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSkullBannerPattern();

        @Nullable Resource<Image> itemSkullPotterySherd();

        @Nullable Resource<Image> itemSlimeBall();

        @Nullable Resource<Image> itemSnifferEgg();

        @Nullable Resource<Image> itemSnortPotterySherd();

        @Nullable Resource<Image> itemSnoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSoulCampfire();

        @Nullable Resource<Image> itemSoulLantern();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSplashPotion();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemSpruceChestBoat();

        @Nullable Resource<Image> itemSpruceDoor();

        @Nullable Resource<Image> itemSpruceHangingSign();

        @Nullable Resource<Image> itemSpruceSign();

        @Nullable Resource<Image> itemSpyglass();

        @Nullable Resource<Image> itemSpyglassModel();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemStructureVoid();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemSugarCane();

        @Nullable Resource<Image> itemSuspiciousStew();

        @Nullable Resource<Image> itemSweetBerries();

        @Nullable Resource<Image> itemTadpoleBucket();

        @Nullable Resource<Image> itemTideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemTntMinecart();

        @Nullable Resource<Image> itemTorchflowerSeeds();

        @Nullable Resource<Image> itemTotemOfUndying();

        @Nullable Resource<Image> itemTrialKey();

        @Nullable Resource<Image> itemTrident();

        @Nullable Resource<Image> itemTropicalFish();

        @Nullable Resource<Image> itemTropicalFishBucket();

        @Nullable Resource<Image> itemTurtleEgg();

        @Nullable Resource<Image> itemTurtleHelmet();

        @Nullable Resource<Image> itemTurtleScute();

        @Nullable Resource<Image> itemVexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWarpedDoor();

        @Nullable Resource<Image> itemWarpedFungusOnAStick();

        @Nullable Resource<Image> itemWarpedHangingSign();

        @Nullable Resource<Image> itemWarpedSign();

        @Nullable Resource<Image> itemWaterBucket();

        @Nullable Resource<Image> itemWayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWeatheredCopperDoor();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWheatSeeds();

        @Nullable Resource<Image> itemWhiteCandle();

        @Nullable Resource<Image> itemWhiteDye();

        @Nullable Resource<Image> itemWildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWindCharge();

        @Nullable Resource<Image> itemWolfArmor();

        @Nullable Resource<Image> itemWolfArmorOverlay();

        @Nullable Resource<Image> itemWoodenAxe();

        @Nullable Resource<Image> itemWoodenHoe();

        @Nullable Resource<Image> itemWoodenPickaxe();

        @Nullable Resource<Image> itemWoodenShovel();

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

        @Nullable Resource<Image> itemYellowCandle();

        @Nullable Resource<Image> itemYellowDye();

        @Nullable Resource<Image> mapDecorationsBlackBanner();

        @Nullable Resource<Image> mapDecorationsBlueBanner();

        @Nullable Resource<Image> mapDecorationsBlueMarker();

        @Nullable Resource<Image> mapDecorationsBrownBanner();

        @Nullable Resource<Image> mapDecorationsCyanBanner();

        @Nullable Resource<Image> mapDecorationsDesertVillage();

        @Nullable Resource<Image> mapDecorationsFrame();

        @Nullable Resource<Image> mapDecorationsGrayBanner();

        @Nullable Resource<Image> mapDecorationsGreenBanner();

        @Nullable Resource<Image> mapDecorationsJungleTemple();

        @Nullable Resource<Image> mapDecorationsLightBlueBanner();

        @Nullable Resource<Image> mapDecorationsLightGrayBanner();

        @Nullable Resource<Image> mapDecorationsLimeBanner();

        @Nullable Resource<Image> mapDecorationsMagentaBanner();

        @Nullable Resource<Image> mapDecorationsOceanMonument();

        @Nullable Resource<Image> mapDecorationsOrangeBanner();

        @Nullable Resource<Image> mapDecorationsPinkBanner();

        @Nullable Resource<Image> mapDecorationsPlainsVillage();

        @Nullable Resource<Image> mapDecorationsPlayer();

        @Nullable Resource<Image> mapDecorationsPlayerOffLimits();

        @Nullable Resource<Image> mapDecorationsPlayerOffMap();

        @Nullable Resource<Image> mapDecorationsPurpleBanner();

        @Nullable Resource<Image> mapDecorationsRedBanner();

        @Nullable Resource<Image> mapDecorationsRedMarker();

        @Nullable Resource<Image> mapDecorationsRedX();

        @Nullable Resource<Image> mapDecorationsSavannaVillage();

        @Nullable Resource<Image> mapDecorationsSnowyVillage();

        @Nullable Resource<Image> mapDecorationsSwampHut();

        @Nullable Resource<Image> mapDecorationsTaigaVillage();

        @Nullable Resource<Image> mapDecorationsTargetPoint();

        @Nullable Resource<Image> mapDecorationsTargetX();

        @Nullable Resource<Image> mapDecorationsTrialChambers();

        @Nullable Resource<Image> mapDecorationsWhiteBanner();

        @Nullable Resource<Image> mapDecorationsWoodlandMansion();

        @Nullable Resource<Image> mapDecorationsYellowBanner();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapBackgroundCheckerboard();

        @Nullable Resource<Image> miscCreditsVignette();

        @Nullable Resource<Image> miscEnchantedGlintEntity();

        @Nullable Resource<Image> miscEnchantedGlintItem();

        @Nullable Resource<Image> miscForcefield();

        @Nullable Resource<Image> miscNausea();

        @Nullable Resource<Image> miscPowderSnowOutline();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscSpyglassScope();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscUnknownServer();

        @Nullable Resource<Image> miscVignette();

        @Nullable Resource<Image> miscWhite();

        @Nullable Resource<Image> mobEffectAbsorption();

        @Nullable Resource<Image> mobEffectBadOmen();

        @Nullable Resource<Image> mobEffectBlindness();

        @Nullable Resource<Image> mobEffectConduitPower();

        @Nullable Resource<Image> mobEffectDarkness();

        @Nullable Resource<Image> mobEffectDolphinsGrace();

        @Nullable Resource<Image> mobEffectFireResistance();

        @Nullable Resource<Image> mobEffectGlowing();

        @Nullable Resource<Image> mobEffectHaste();

        @Nullable Resource<Image> mobEffectHealthBoost();

        @Nullable Resource<Image> mobEffectHeroOfTheVillage();

        @Nullable Resource<Image> mobEffectHunger();

        @Nullable Resource<Image> mobEffectInfested();

        @Nullable Resource<Image> mobEffectInstantDamage();

        @Nullable Resource<Image> mobEffectInstantHealth();

        @Nullable Resource<Image> mobEffectInvisibility();

        @Nullable Resource<Image> mobEffectJumpBoost();

        @Nullable Resource<Image> mobEffectLevitation();

        @Nullable Resource<Image> mobEffectLuck();

        @Nullable Resource<Image> mobEffectMiningFatigue();

        @Nullable Resource<Image> mobEffectNausea();

        @Nullable Resource<Image> mobEffectNightVision();

        @Nullable Resource<Image> mobEffectOozing();

        @Nullable Resource<Image> mobEffectPoison();

        @Nullable Resource<Image> mobEffectRaidOmen();

        @Nullable Resource<Image> mobEffectRegeneration();

        @Nullable Resource<Image> mobEffectResistance();

        @Nullable Resource<Image> mobEffectSaturation();

        @Nullable Resource<Image> mobEffectSlowFalling();

        @Nullable Resource<Image> mobEffectSlowness();

        @Nullable Resource<Image> mobEffectSpeed();

        @Nullable Resource<Image> mobEffectStrength();

        @Nullable Resource<Image> mobEffectTrialOmen();

        @Nullable Resource<Image> mobEffectUnluck();

        @Nullable Resource<Image> mobEffectWaterBreathing();

        @Nullable Resource<Image> mobEffectWeakness();

        @Nullable Resource<Image> mobEffectWeaving();

        @Nullable Resource<Image> mobEffectWindCharged();

        @Nullable Resource<Image> mobEffectWither();

        @Nullable Resource<Image> modelsArmorChainmailLayer1();

        @Nullable Resource<Image> modelsArmorChainmailLayer2();

        @Nullable Resource<Image> modelsArmorDiamondLayer1();

        @Nullable Resource<Image> modelsArmorDiamondLayer2();

        @Nullable Resource<Image> modelsArmorGoldLayer1();

        @Nullable Resource<Image> modelsArmorGoldLayer2();

        @Nullable Resource<Image> modelsArmorIronLayer1();

        @Nullable Resource<Image> modelsArmorIronLayer2();

        @Nullable Resource<Image> modelsArmorLeatherLayer1();

        @Nullable Resource<Image> modelsArmorLeatherLayer1Overlay();

        @Nullable Resource<Image> modelsArmorLeatherLayer2();

        @Nullable Resource<Image> modelsArmorLeatherLayer2Overlay();

        @Nullable Resource<Image> modelsArmorNetheriteLayer1();

        @Nullable Resource<Image> modelsArmorNetheriteLayer2();

        @Nullable Resource<Image> modelsArmorTurtleLayer1();

        @Nullable Resource<Image> paintingAlban();

        @Nullable Resource<Image> paintingAztec();

        @Nullable Resource<Image> paintingAztec2();

        @Nullable Resource<Image> paintingBack();

        @Nullable Resource<Image> paintingBackyard();

        @Nullable Resource<Image> paintingBaroque();

        @Nullable Resource<Image> paintingBomb();

        @Nullable Resource<Image> paintingBouquet();

        @Nullable Resource<Image> paintingBurningSkull();

        @Nullable Resource<Image> paintingBust();

        @Nullable Resource<Image> paintingCavebird();

        @Nullable Resource<Image> paintingChanging();

        @Nullable Resource<Image> paintingCotan();

        @Nullable Resource<Image> paintingCourbet();

        @Nullable Resource<Image> paintingCreebet();

        @Nullable Resource<Image> paintingDonkeyKong();

        @Nullable Resource<Image> paintingEarth();

        @Nullable Resource<Image> paintingEndboss();

        @Nullable Resource<Image> paintingFern();

        @Nullable Resource<Image> paintingFighters();

        @Nullable Resource<Image> paintingFinding();

        @Nullable Resource<Image> paintingFire();

        @Nullable Resource<Image> paintingGraham();

        @Nullable Resource<Image> paintingHumble();

        @Nullable Resource<Image> paintingKebab();

        @Nullable Resource<Image> paintingLowmist();

        @Nullable Resource<Image> paintingMatch();

        @Nullable Resource<Image> paintingMeditative();

        @Nullable Resource<Image> paintingOrb();

        @Nullable Resource<Image> paintingOwlemons();

        @Nullable Resource<Image> paintingPassage();

        @Nullable Resource<Image> paintingPigscene();

        @Nullable Resource<Image> paintingPlant();

        @Nullable Resource<Image> paintingPointer();

        @Nullable Resource<Image> paintingPond();

        @Nullable Resource<Image> paintingPool();

        @Nullable Resource<Image> paintingPrairieRide();

        @Nullable Resource<Image> paintingSea();

        @Nullable Resource<Image> paintingSkeleton();

        @Nullable Resource<Image> paintingSkullAndRoses();

        @Nullable Resource<Image> paintingStage();

        @Nullable Resource<Image> paintingSunflowers();

        @Nullable Resource<Image> paintingSunset();

        @Nullable Resource<Image> paintingTides();

        @Nullable Resource<Image> paintingUnpacked();

        @Nullable Resource<Image> paintingVoid();

        @Nullable Resource<Image> paintingWanderer();

        @Nullable Resource<Image> paintingWasteland();

        @Nullable Resource<Image> paintingWater();

        @Nullable Resource<Image> paintingWind();

        @Nullable Resource<Image> paintingWither();

        @Nullable Resource<Image> particleAngry();

        @Nullable Resource<Image> particleBigSmoke0();

        @Nullable Resource<Image> particleBigSmoke1();

        @Nullable Resource<Image> particleBigSmoke10();

        @Nullable Resource<Image> particleBigSmoke11();

        @Nullable Resource<Image> particleBigSmoke2();

        @Nullable Resource<Image> particleBigSmoke3();

        @Nullable Resource<Image> particleBigSmoke4();

        @Nullable Resource<Image> particleBigSmoke5();

        @Nullable Resource<Image> particleBigSmoke6();

        @Nullable Resource<Image> particleBigSmoke7();

        @Nullable Resource<Image> particleBigSmoke8();

        @Nullable Resource<Image> particleBigSmoke9();

        @Nullable Resource<Image> particleBubble();

        @Nullable Resource<Image> particleBubblePop0();

        @Nullable Resource<Image> particleBubblePop1();

        @Nullable Resource<Image> particleBubblePop2();

        @Nullable Resource<Image> particleBubblePop3();

        @Nullable Resource<Image> particleBubblePop4();

        @Nullable Resource<Image> particleCherry0();

        @Nullable Resource<Image> particleCherry1();

        @Nullable Resource<Image> particleCherry10();

        @Nullable Resource<Image> particleCherry11();

        @Nullable Resource<Image> particleCherry2();

        @Nullable Resource<Image> particleCherry3();

        @Nullable Resource<Image> particleCherry4();

        @Nullable Resource<Image> particleCherry5();

        @Nullable Resource<Image> particleCherry6();

        @Nullable Resource<Image> particleCherry7();

        @Nullable Resource<Image> particleCherry8();

        @Nullable Resource<Image> particleCherry9();

        @Nullable Resource<Image> particleCriticalHit();

        @Nullable Resource<Image> particleDamage();

        @Nullable Resource<Image> particleDripFall();

        @Nullable Resource<Image> particleDripHang();

        @Nullable Resource<Image> particleDripLand();

        @Nullable Resource<Image> particleEffect0();

        @Nullable Resource<Image> particleEffect1();

        @Nullable Resource<Image> particleEffect2();

        @Nullable Resource<Image> particleEffect3();

        @Nullable Resource<Image> particleEffect4();

        @Nullable Resource<Image> particleEffect5();

        @Nullable Resource<Image> particleEffect6();

        @Nullable Resource<Image> particleEffect7();

        @Nullable Resource<Image> particleEnchantedHit();

        @Nullable Resource<Image> particleExplosion0();

        @Nullable Resource<Image> particleExplosion1();

        @Nullable Resource<Image> particleExplosion10();

        @Nullable Resource<Image> particleExplosion11();

        @Nullable Resource<Image> particleExplosion12();

        @Nullable Resource<Image> particleExplosion13();

        @Nullable Resource<Image> particleExplosion14();

        @Nullable Resource<Image> particleExplosion15();

        @Nullable Resource<Image> particleExplosion2();

        @Nullable Resource<Image> particleExplosion3();

        @Nullable Resource<Image> particleExplosion4();

        @Nullable Resource<Image> particleExplosion5();

        @Nullable Resource<Image> particleExplosion6();

        @Nullable Resource<Image> particleExplosion7();

        @Nullable Resource<Image> particleExplosion8();

        @Nullable Resource<Image> particleExplosion9();

        @Nullable Resource<Image> particleFlame();

        @Nullable Resource<Image> particleFlash();

        @Nullable Resource<Image> particleGeneric0();

        @Nullable Resource<Image> particleGeneric1();

        @Nullable Resource<Image> particleGeneric2();

        @Nullable Resource<Image> particleGeneric3();

        @Nullable Resource<Image> particleGeneric4();

        @Nullable Resource<Image> particleGeneric5();

        @Nullable Resource<Image> particleGeneric6();

        @Nullable Resource<Image> particleGeneric7();

        @Nullable Resource<Image> particleGlint();

        @Nullable Resource<Image> particleGlitter0();

        @Nullable Resource<Image> particleGlitter1();

        @Nullable Resource<Image> particleGlitter2();

        @Nullable Resource<Image> particleGlitter3();

        @Nullable Resource<Image> particleGlitter4();

        @Nullable Resource<Image> particleGlitter5();

        @Nullable Resource<Image> particleGlitter6();

        @Nullable Resource<Image> particleGlitter7();

        @Nullable Resource<Image> particleGlow();

        @Nullable Resource<Image> particleGoldheart0();

        @Nullable Resource<Image> particleGoldheart1();

        @Nullable Resource<Image> particleGoldheart2();

        @Nullable Resource<Image> particleGust0();

        @Nullable Resource<Image> particleGust1();

        @Nullable Resource<Image> particleGust10();

        @Nullable Resource<Image> particleGust11();

        @Nullable Resource<Image> particleGust2();

        @Nullable Resource<Image> particleGust3();

        @Nullable Resource<Image> particleGust4();

        @Nullable Resource<Image> particleGust5();

        @Nullable Resource<Image> particleGust6();

        @Nullable Resource<Image> particleGust7();

        @Nullable Resource<Image> particleGust8();

        @Nullable Resource<Image> particleGust9();

        @Nullable Resource<Image> particleHeart();

        @Nullable Resource<Image> particleInfested();

        @Nullable Resource<Image> particleLava();

        @Nullable Resource<Image> particleNautilus();

        @Nullable Resource<Image> particleNote();

        @Nullable Resource<Image> particleOminousSpawning();

        @Nullable Resource<Image> particleRaidOmen();

        @Nullable Resource<Image> particleSculkCharge0();

        @Nullable Resource<Image> particleSculkCharge1();

        @Nullable Resource<Image> particleSculkCharge2();

        @Nullable Resource<Image> particleSculkCharge3();

        @Nullable Resource<Image> particleSculkCharge4();

        @Nullable Resource<Image> particleSculkCharge5();

        @Nullable Resource<Image> particleSculkCharge6();

        @Nullable Resource<Image> particleSculkChargePop0();

        @Nullable Resource<Image> particleSculkChargePop1();

        @Nullable Resource<Image> particleSculkChargePop2();

        @Nullable Resource<Image> particleSculkChargePop3();

        @Nullable Resource<Image> particleSculkSoul0();

        @Nullable Resource<Image> particleSculkSoul1();

        @Nullable Resource<Image> particleSculkSoul10();

        @Nullable Resource<Image> particleSculkSoul2();

        @Nullable Resource<Image> particleSculkSoul3();

        @Nullable Resource<Image> particleSculkSoul4();

        @Nullable Resource<Image> particleSculkSoul5();

        @Nullable Resource<Image> particleSculkSoul6();

        @Nullable Resource<Image> particleSculkSoul7();

        @Nullable Resource<Image> particleSculkSoul8();

        @Nullable Resource<Image> particleSculkSoul9();

        @Nullable Resource<Image> particleSgaA();

        @Nullable Resource<Image> particleSgaB();

        @Nullable Resource<Image> particleSgaC();

        @Nullable Resource<Image> particleSgaD();

        @Nullable Resource<Image> particleSgaE();

        @Nullable Resource<Image> particleSgaF();

        @Nullable Resource<Image> particleSgaG();

        @Nullable Resource<Image> particleSgaH();

        @Nullable Resource<Image> particleSgaI();

        @Nullable Resource<Image> particleSgaJ();

        @Nullable Resource<Image> particleSgaK();

        @Nullable Resource<Image> particleSgaL();

        @Nullable Resource<Image> particleSgaM();

        @Nullable Resource<Image> particleSgaN();

        @Nullable Resource<Image> particleSgaO();

        @Nullable Resource<Image> particleSgaP();

        @Nullable Resource<Image> particleSgaQ();

        @Nullable Resource<Image> particleSgaR();

        @Nullable Resource<Image> particleSgaS();

        @Nullable Resource<Image> particleSgaT();

        @Nullable Resource<Image> particleSgaU();

        @Nullable Resource<Image> particleSgaV();

        @Nullable Resource<Image> particleSgaW();

        @Nullable Resource<Image> particleSgaX();

        @Nullable Resource<Image> particleSgaY();

        @Nullable Resource<Image> particleSgaZ();

        @Nullable Resource<Image> particleShriek();

        @Nullable Resource<Image> particleSmallGust0();

        @Nullable Resource<Image> particleSmallGust1();

        @Nullable Resource<Image> particleSmallGust2();

        @Nullable Resource<Image> particleSmallGust3();

        @Nullable Resource<Image> particleSmallGust4();

        @Nullable Resource<Image> particleSmallGust5();

        @Nullable Resource<Image> particleSmallGust6();

        @Nullable Resource<Image> particleSonicBoom0();

        @Nullable Resource<Image> particleSonicBoom1();

        @Nullable Resource<Image> particleSonicBoom10();

        @Nullable Resource<Image> particleSonicBoom11();

        @Nullable Resource<Image> particleSonicBoom12();

        @Nullable Resource<Image> particleSonicBoom13();

        @Nullable Resource<Image> particleSonicBoom14();

        @Nullable Resource<Image> particleSonicBoom15();

        @Nullable Resource<Image> particleSonicBoom2();

        @Nullable Resource<Image> particleSonicBoom3();

        @Nullable Resource<Image> particleSonicBoom4();

        @Nullable Resource<Image> particleSonicBoom5();

        @Nullable Resource<Image> particleSonicBoom6();

        @Nullable Resource<Image> particleSonicBoom7();

        @Nullable Resource<Image> particleSonicBoom8();

        @Nullable Resource<Image> particleSonicBoom9();

        @Nullable Resource<Image> particleSoul0();

        @Nullable Resource<Image> particleSoul1();

        @Nullable Resource<Image> particleSoul10();

        @Nullable Resource<Image> particleSoul2();

        @Nullable Resource<Image> particleSoul3();

        @Nullable Resource<Image> particleSoul4();

        @Nullable Resource<Image> particleSoul5();

        @Nullable Resource<Image> particleSoul6();

        @Nullable Resource<Image> particleSoul7();

        @Nullable Resource<Image> particleSoul8();

        @Nullable Resource<Image> particleSoul9();

        @Nullable Resource<Image> particleSoulFireFlame();

        @Nullable Resource<Image> particleSpark0();

        @Nullable Resource<Image> particleSpark1();

        @Nullable Resource<Image> particleSpark2();

        @Nullable Resource<Image> particleSpark3();

        @Nullable Resource<Image> particleSpark4();

        @Nullable Resource<Image> particleSpark5();

        @Nullable Resource<Image> particleSpark6();

        @Nullable Resource<Image> particleSpark7();

        @Nullable Resource<Image> particleSpell0();

        @Nullable Resource<Image> particleSpell1();

        @Nullable Resource<Image> particleSpell2();

        @Nullable Resource<Image> particleSpell3();

        @Nullable Resource<Image> particleSpell4();

        @Nullable Resource<Image> particleSpell5();

        @Nullable Resource<Image> particleSpell6();

        @Nullable Resource<Image> particleSpell7();

        @Nullable Resource<Image> particleSplash0();

        @Nullable Resource<Image> particleSplash1();

        @Nullable Resource<Image> particleSplash2();

        @Nullable Resource<Image> particleSplash3();

        @Nullable Resource<Image> particleSweep0();

        @Nullable Resource<Image> particleSweep1();

        @Nullable Resource<Image> particleSweep2();

        @Nullable Resource<Image> particleSweep3();

        @Nullable Resource<Image> particleSweep4();

        @Nullable Resource<Image> particleSweep5();

        @Nullable Resource<Image> particleSweep6();

        @Nullable Resource<Image> particleSweep7();

        @Nullable Resource<Image> particleTrialOmen();

        @Nullable Resource<Image> particleTrialSpawnerDetection0();

        @Nullable Resource<Image> particleTrialSpawnerDetection1();

        @Nullable Resource<Image> particleTrialSpawnerDetection2();

        @Nullable Resource<Image> particleTrialSpawnerDetection3();

        @Nullable Resource<Image> particleTrialSpawnerDetection4();

        @Nullable Resource<Image> particleTrialSpawnerDetectionOminous0();

        @Nullable Resource<Image> particleTrialSpawnerDetectionOminous1();

        @Nullable Resource<Image> particleTrialSpawnerDetectionOminous2();

        @Nullable Resource<Image> particleTrialSpawnerDetectionOminous3();

        @Nullable Resource<Image> particleTrialSpawnerDetectionOminous4();

        @Nullable Resource<Image> particleVaultConnection();

        @Nullable Resource<Image> particleVibration();

        @Nullable Resource<Image> trimsColorPalettesAmethyst();

        @Nullable Resource<Image> trimsColorPalettesCopper();

        @Nullable Resource<Image> trimsColorPalettesDiamond();

        @Nullable Resource<Image> trimsColorPalettesDiamondDarker();

        @Nullable Resource<Image> trimsColorPalettesEmerald();

        @Nullable Resource<Image> trimsColorPalettesGold();

        @Nullable Resource<Image> trimsColorPalettesGoldDarker();

        @Nullable Resource<Image> trimsColorPalettesIron();

        @Nullable Resource<Image> trimsColorPalettesIronDarker();

        @Nullable Resource<Image> trimsColorPalettesLapis();

        @Nullable Resource<Image> trimsColorPalettesNetherite();

        @Nullable Resource<Image> trimsColorPalettesNetheriteDarker();

        @Nullable Resource<Image> trimsColorPalettesQuartz();

        @Nullable Resource<Image> trimsColorPalettesRedstone();

        @Nullable Resource<Image> trimsColorPalettesTrimPalette();

        @Nullable Resource<Image> trimsItemsBootsTrim();

        @Nullable Resource<Image> trimsItemsChestplateTrim();

        @Nullable Resource<Image> trimsItemsHelmetTrim();

        @Nullable Resource<Image> trimsItemsLeggingsTrim();

        @Nullable Resource<Image> trimsModelsArmorBolt();

        @Nullable Resource<Image> trimsModelsArmorBoltLeggings();

        @Nullable Resource<Image> trimsModelsArmorCoast();

        @Nullable Resource<Image> trimsModelsArmorCoastLeggings();

        @Nullable Resource<Image> trimsModelsArmorDune();

        @Nullable Resource<Image> trimsModelsArmorDuneLeggings();

        @Nullable Resource<Image> trimsModelsArmorEye();

        @Nullable Resource<Image> trimsModelsArmorEyeLeggings();

        @Nullable Resource<Image> trimsModelsArmorFlow();

        @Nullable Resource<Image> trimsModelsArmorFlowLeggings();

        @Nullable Resource<Image> trimsModelsArmorHost();

        @Nullable Resource<Image> trimsModelsArmorHostLeggings();

        @Nullable Resource<Image> trimsModelsArmorRaiser();

        @Nullable Resource<Image> trimsModelsArmorRaiserLeggings();

        @Nullable Resource<Image> trimsModelsArmorRib();

        @Nullable Resource<Image> trimsModelsArmorRibLeggings();

        @Nullable Resource<Image> trimsModelsArmorSentry();

        @Nullable Resource<Image> trimsModelsArmorSentryLeggings();

        @Nullable Resource<Image> trimsModelsArmorShaper();

        @Nullable Resource<Image> trimsModelsArmorShaperLeggings();

        @Nullable Resource<Image> trimsModelsArmorSilence();

        @Nullable Resource<Image> trimsModelsArmorSilenceLeggings();

        @Nullable Resource<Image> trimsModelsArmorSnout();

        @Nullable Resource<Image> trimsModelsArmorSnoutLeggings();

        @Nullable Resource<Image> trimsModelsArmorSpire();

        @Nullable Resource<Image> trimsModelsArmorSpireLeggings();

        @Nullable Resource<Image> trimsModelsArmorTide();

        @Nullable Resource<Image> trimsModelsArmorTideLeggings();

        @Nullable Resource<Image> trimsModelsArmorVex();

        @Nullable Resource<Image> trimsModelsArmorVexLeggings();

        @Nullable Resource<Image> trimsModelsArmorWard();

        @Nullable Resource<Image> trimsModelsArmorWardLeggings();

        @Nullable Resource<Image> trimsModelsArmorWayfinder();

        @Nullable Resource<Image> trimsModelsArmorWayfinderLeggings();

        @Nullable Resource<Image> trimsModelsArmorWild();

        @Nullable Resource<Image> trimsModelsArmorWildLeggings();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1205Platform.Models {

        @Nullable Resource<Model> itemMusicDiscCreator();

        @Nullable Resource<Model> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Model> itemMusicDiscPrecipice();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1205Platform.BlockTags {

        @NotNull Feature.Tag air();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag mobInteractableDoors();

    }

    @ApiStatus.NonExtendable
    interface ItemTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag armadilloFood();

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag axes();

        @NotNull Feature.Tag axolotlFood();

        @NotNull Feature.Tag bambooBlocks();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeFood();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag bookshelfBooks();

        @NotNull Feature.Tag breaksDecoratedPots();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelFood();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag catFood();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag chestArmor();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag chickenFood();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag cowFood();

        @NotNull Feature.Tag creeperDropMusicDiscs();

        @NotNull Feature.Tag creeperIgniters();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag decoratedPotIngredients();

        @NotNull Feature.Tag decoratedPotSherds();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dyeable();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag enchantableArmor();

        @NotNull Feature.Tag enchantableBow();

        @NotNull Feature.Tag enchantableChestArmor();

        @NotNull Feature.Tag enchantableCrossbow();

        @NotNull Feature.Tag enchantableDurability();

        @NotNull Feature.Tag enchantableEquippable();

        @NotNull Feature.Tag enchantableFireAspect();

        @NotNull Feature.Tag enchantableFishing();

        @NotNull Feature.Tag enchantableFootArmor();

        @NotNull Feature.Tag enchantableHeadArmor();

        @NotNull Feature.Tag enchantableLegArmor();

        @NotNull Feature.Tag enchantableMace();

        @NotNull Feature.Tag enchantableMining();

        @NotNull Feature.Tag enchantableMiningLoot();

        @NotNull Feature.Tag enchantableSharpWeapon();

        @NotNull Feature.Tag enchantableSword();

        @NotNull Feature.Tag enchantableTrident();

        @NotNull Feature.Tag enchantableVanishing();

        @NotNull Feature.Tag enchantableWeapon();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag footArmor();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag hangingSigns();

        @NotNull Feature.Tag headArmor();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag hoglinFood();

        @NotNull Feature.Tag horseFood();

        @NotNull Feature.Tag horseTemptItems();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag legArmor();

        @NotNull Feature.Tag llamaFood();

        @NotNull Feature.Tag llamaTemptItems();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag meat();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag noteblockTopInstruments();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag ocelotFood();

        @NotNull Feature.Tag pandaFood();

        @NotNull Feature.Tag parrotFood();

        @NotNull Feature.Tag parrotPoisonousFood();

        @NotNull Feature.Tag pickaxes();

        @NotNull Feature.Tag pigFood();

        @NotNull Feature.Tag piglinFood();

        @NotNull Feature.Tag piglinLoved();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rabbitFood();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sheepFood();

        @NotNull Feature.Tag shovels();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag skulls();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snifferFood();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneButtons();

        @NotNull Feature.Tag stoneCraftingMaterials();

        @NotNull Feature.Tag stoneToolMaterials();

        @NotNull Feature.Tag striderFood();

        @NotNull Feature.Tag striderTemptItems();

        @NotNull Feature.Tag swords();

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag trimMaterials();

        @NotNull Feature.Tag trimTemplates();

        @NotNull Feature.Tag trimmableArmor();

        @NotNull Feature.Tag turtleFood();

        @NotNull Feature.Tag villagerPlantableSeeds();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag wolfFood();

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
    interface EntityTags extends Minecraft1205Platform.EntityTags {

        @NotNull Feature.Tag canTurnInBoats();

        @NotNull Feature.Tag deflectsProjectiles();

        @NotNull Feature.Tag immuneToInfested();

        @NotNull Feature.Tag immuneToOozing();

        @NotNull Feature.Tag noAngerFromWindCharge();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags extends Minecraft1200Platform.BiomeTags {

        @NotNull Feature.Tag hasStructureTrialChambers();

    }

    @ApiStatus.NonExtendable
    interface StructureTags extends Minecraft1190Platform.StructureTags {

        @NotNull Feature.Tag onTrialChambersMaps();

    }

}
