package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft2640Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft2630Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft2630Platform.Commands commands();

    @NotNull Data data();

    @NotNull Minecraft2620Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft2630Platform.RecipeTags recipeTags();

    @NotNull BiomeTags biomeTags();

    @NotNull Minecraft2630Platform.StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft1216Platform.SoundChannels soundChannels();

    @NotNull Minecraft1215Platform.BiomeColors biomeColors();

    @NotNull Minecraft1160Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1180Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft2610Platform.RenderLayers renderLayers();

    @NotNull Minecraft1219Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft2630Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> brittleIce();

        @NotNull Feature.Identity<BlockBase> calcitePillar();

        @NotNull Feature.Identity<BlockBase> calciteSlab();

        @NotNull Feature.Identity<BlockBase> calciteStairs();

        @NotNull Feature.Identity<BlockBase> calciteWall();

        @NotNull Feature.Identity<BlockBase> chiseledPackedIce();

        @NotNull Feature.Identity<BlockBase> chiseledSoulshale();

        @NotNull Feature.Identity<BlockBase> iceCrystal();

        @NotNull Feature.Identity<BlockBase> icicle();

        @NotNull Feature.Identity<BlockBase> packedIceBrickSlab();

        @NotNull Feature.Identity<BlockBase> packedIceBrickStairs();

        @NotNull Feature.Identity<BlockBase> packedIceBrickWall();

        @NotNull Feature.Identity<BlockBase> packedIceBricks();

        @NotNull Feature.Identity<BlockBase> polishedCalcite();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickSlab();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickStairs();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickWall();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBricks();

        @NotNull Feature.Identity<BlockBase> polishedCalciteSlab();

        @NotNull Feature.Identity<BlockBase> polishedCalciteStairs();

        @NotNull Feature.Identity<BlockBase> polishedCalciteWall();

        @NotNull Feature.Identity<BlockBase> snowBrickSlab();

        @NotNull Feature.Identity<BlockBase> snowBrickStairs();

        @NotNull Feature.Identity<BlockBase> snowBrickWall();

        @NotNull Feature.Identity<BlockBase> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft2630Platform.Items {

        @NotNull Feature.Identity<ItemBase> brittleIce();

        @NotNull Feature.Identity<ItemBase> calcitePillar();

        @NotNull Feature.Identity<ItemBase> calciteSlab();

        @NotNull Feature.Identity<ItemBase> calciteStairs();

        @NotNull Feature.Identity<ItemBase> calciteWall();

        @NotNull Feature.Identity<ItemBase> chiseledPackedIce();

        @NotNull Feature.Identity<ItemBase> chiseledSoulshale();

        @NotNull Feature.Identity<ItemBase> frostbiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> iceBall();

        @NotNull Feature.Identity<ItemBase> iceCrystal();

        @NotNull Feature.Identity<ItemBase> icicle();

        @NotNull Feature.Identity<ItemBase> musicDiscFlurry();

        @NotNull Feature.Identity<ItemBase> packedIceBrickSlab();

        @NotNull Feature.Identity<ItemBase> packedIceBrickStairs();

        @NotNull Feature.Identity<ItemBase> packedIceBrickWall();

        @NotNull Feature.Identity<ItemBase> packedIceBricks();

        @NotNull Feature.Identity<ItemBase> polishedCalcite();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickSlab();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickStairs();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickWall();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBricks();

        @NotNull Feature.Identity<ItemBase> polishedCalciteSlab();

        @NotNull Feature.Identity<ItemBase> polishedCalciteStairs();

        @NotNull Feature.Identity<ItemBase> polishedCalciteWall();

        @NotNull Feature.Identity<ItemBase> snowBrickSlab();

        @NotNull Feature.Identity<ItemBase> snowBrickStairs();

        @NotNull Feature.Identity<ItemBase> snowBrickWall();

        @NotNull Feature.Identity<ItemBase> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface Fluids {

        @NotNull Feature.Identity<FluidBase> empty();

        @NotNull Feature.Identity<FluidBase> lava();

        @NotNull Feature.Identity<FluidBase> water();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft2630Platform.Entities {

        @NotNull Feature.Identity<EntityBase> frostbite();

        @NotNull Feature.Identity<EntityBase> iceBall();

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

        @NotNull Feature.Identity<SoundBase> blockBlueIceBreak();

        @NotNull Feature.Identity<SoundBase> blockBlueIceFall();

        @NotNull Feature.Identity<SoundBase> blockBlueIceHit();

        @NotNull Feature.Identity<SoundBase> blockBlueIcePlace();

        @NotNull Feature.Identity<SoundBase> blockBlueIceStep();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockFall();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockHit();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockBoneBlockStep();

        @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew();

        @NotNull Feature.Identity<SoundBase> blockBrittleIceBreak();

        @NotNull Feature.Identity<SoundBase> blockBrittleIceCrack();

        @NotNull Feature.Identity<SoundBase> blockBrittleIceFall();

        @NotNull Feature.Identity<SoundBase> blockBrittleIceHit();

        @NotNull Feature.Identity<SoundBase> blockBrittleIcePlace();

        @NotNull Feature.Identity<SoundBase> blockBrittleIceStep();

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

        @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleBreak();

        @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleFall();

        @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleHit();

        @NotNull Feature.Identity<SoundBase> blockChiseledSoulshalePlace();

        @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleStep();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> blockCinnabarBreak();

        @NotNull Feature.Identity<SoundBase> blockCinnabarFall();

        @NotNull Feature.Identity<SoundBase> blockCinnabarHit();

        @NotNull Feature.Identity<SoundBase> blockCinnabarPlace();

        @NotNull Feature.Identity<SoundBase> blockCinnabarStep();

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

        @NotNull Feature.Identity<SoundBase> blockCopperChestClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperDoorClose();

        @NotNull Feature.Identity<SoundBase> blockCopperDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueFall();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueHit();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatuePlace();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueStep();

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

        @NotNull Feature.Identity<SoundBase> blockFrostedIceBreak();

        @NotNull Feature.Identity<SoundBase> blockFrostedIceFall();

        @NotNull Feature.Identity<SoundBase> blockFrostedIceHit();

        @NotNull Feature.Identity<SoundBase> blockFrostedIcePlace();

        @NotNull Feature.Identity<SoundBase> blockFrostedIceStep();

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

        @NotNull Feature.Identity<SoundBase> blockIceAmbient();

        @NotNull Feature.Identity<SoundBase> blockIceBreak();

        @NotNull Feature.Identity<SoundBase> blockIceFall();

        @NotNull Feature.Identity<SoundBase> blockIceHit();

        @NotNull Feature.Identity<SoundBase> blockIcePlace();

        @NotNull Feature.Identity<SoundBase> blockIceStep();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalAmbient();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalBreak();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalFall();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalHit();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalPlace();

        @NotNull Feature.Identity<SoundBase> blockIceCrystalStep();

        @NotNull Feature.Identity<SoundBase> blockIcicleBreak();

        @NotNull Feature.Identity<SoundBase> blockIcicleFall();

        @NotNull Feature.Identity<SoundBase> blockIcicleHit();

        @NotNull Feature.Identity<SoundBase> blockIcicleLand();

        @NotNull Feature.Identity<SoundBase> blockIciclePlace();

        @NotNull Feature.Identity<SoundBase> blockIcicleStep();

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

        @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpet();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetExposed();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetOxidized();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetWeathered();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> blockNyliumBreak();

        @NotNull Feature.Identity<SoundBase> blockNyliumFall();

        @NotNull Feature.Identity<SoundBase> blockNyliumHit();

        @NotNull Feature.Identity<SoundBase> blockNyliumPlace();

        @NotNull Feature.Identity<SoundBase> blockNyliumStep();

        @NotNull Feature.Identity<SoundBase> blockPackedIceBreak();

        @NotNull Feature.Identity<SoundBase> blockPackedIceFall();

        @NotNull Feature.Identity<SoundBase> blockPackedIceHit();

        @NotNull Feature.Identity<SoundBase> blockPackedIcePlace();

        @NotNull Feature.Identity<SoundBase> blockPackedIceStep();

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

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesAmbient();

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesBreak();

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesFall();

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesHit();

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesPlace();

        @NotNull Feature.Identity<SoundBase> blockPoplarLeavesStep();

        @NotNull Feature.Identity<SoundBase> blockPortalAmbient();

        @NotNull Feature.Identity<SoundBase> blockPortalTravel();

        @NotNull Feature.Identity<SoundBase> blockPortalTrigger();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurBreak();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurFall();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruption();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruptionActive();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruption();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruptionActive();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurHit();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurNoxiousGas();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurPlace();

        @NotNull Feature.Identity<SoundBase> blockPotentSulfurStep();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowBreak();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowFall();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowHit();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowPlace();

        @NotNull Feature.Identity<SoundBase> blockPowderSnowStep();

        @NotNull Feature.Identity<SoundBase> blockPumpkinCarve();

        @NotNull Feature.Identity<SoundBase> blockRedShrubBreak();

        @NotNull Feature.Identity<SoundBase> blockRedShrubPlace();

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

        @NotNull Feature.Identity<SoundBase> blockShelfActivate();

        @NotNull Feature.Identity<SoundBase> blockShelfBreak();

        @NotNull Feature.Identity<SoundBase> blockShelfDeactivate();

        @NotNull Feature.Identity<SoundBase> blockShelfFall();

        @NotNull Feature.Identity<SoundBase> blockShelfHit();

        @NotNull Feature.Identity<SoundBase> blockShelfMultiSwap();

        @NotNull Feature.Identity<SoundBase> blockShelfPlace();

        @NotNull Feature.Identity<SoundBase> blockShelfPlaceItem();

        @NotNull Feature.Identity<SoundBase> blockShelfSingleSwap();

        @NotNull Feature.Identity<SoundBase> blockShelfStep();

        @NotNull Feature.Identity<SoundBase> blockShelfTakeItem();

        @NotNull Feature.Identity<SoundBase> blockShelfMushroomBounce();

        @NotNull Feature.Identity<SoundBase> blockShelfMushroomBreak();

        @NotNull Feature.Identity<SoundBase> blockShelfMushroomFall();

        @NotNull Feature.Identity<SoundBase> blockShelfMushroomPlace();

        @NotNull Feature.Identity<SoundBase> blockShelfMushroomStep();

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

        @NotNull Feature.Identity<SoundBase> blockStrawBedBreak();

        @NotNull Feature.Identity<SoundBase> blockStrawBedBreakLeave();

        @NotNull Feature.Identity<SoundBase> blockStrawBedFall();

        @NotNull Feature.Identity<SoundBase> blockStrawBedHit();

        @NotNull Feature.Identity<SoundBase> blockStrawBedPlace();

        @NotNull Feature.Identity<SoundBase> blockStrawBedStep();

        @NotNull Feature.Identity<SoundBase> blockSulfurBreak();

        @NotNull Feature.Identity<SoundBase> blockSulfurFall();

        @NotNull Feature.Identity<SoundBase> blockSulfurHit();

        @NotNull Feature.Identity<SoundBase> blockSulfurPlace();

        @NotNull Feature.Identity<SoundBase> blockSulfurStep();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikeBreak();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikeFall();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikeHit();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikeLand();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikePlace();

        @NotNull Feature.Identity<SoundBase> blockSulfurSpikeStep();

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

        @NotNull Feature.Identity<SoundBase> entityBabyCatAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyCatBegForFood();

        @NotNull Feature.Identity<SoundBase> entityBabyCatDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyCatEat();

        @NotNull Feature.Identity<SoundBase> entityBabyCatHiss();

        @NotNull Feature.Identity<SoundBase> entityBabyCatHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyCatPurr();

        @NotNull Feature.Identity<SoundBase> entityBabyCatPurreow();

        @NotNull Feature.Identity<SoundBase> entityBabyCatStrayAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyChickenAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyChickenDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyChickenHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyChickenStep();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseAngry();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseBreathe();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseEat();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseLand();

        @NotNull Feature.Identity<SoundBase> entityBabyHorseStep();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusEat();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> entityBabyNautilusSwim();

        @NotNull Feature.Identity<SoundBase> entityBabyPigAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyPigDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyPigEat();

        @NotNull Feature.Identity<SoundBase> entityBabyPigHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyPigStep();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfAmbient();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfDeath();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfGrowl();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfHurt();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfPant();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfStep();

        @NotNull Feature.Identity<SoundBase> entityBabyWolfWhine();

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

        @NotNull Feature.Identity<SoundBase> entityCamelHuskAmbient();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskDash();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskDashReady();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskDeath();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskEat();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskHurt();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskSaddle();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskSit();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskStand();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskStep();

        @NotNull Feature.Identity<SoundBase> entityCamelHuskStepSand();

        @NotNull Feature.Identity<SoundBase> entityCatAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatBegForFood();

        @NotNull Feature.Identity<SoundBase> entityCatDeath();

        @NotNull Feature.Identity<SoundBase> entityCatEat();

        @NotNull Feature.Identity<SoundBase> entityCatHiss();

        @NotNull Feature.Identity<SoundBase> entityCatHurt();

        @NotNull Feature.Identity<SoundBase> entityCatPurr();

        @NotNull Feature.Identity<SoundBase> entityCatPurreow();

        @NotNull Feature.Identity<SoundBase> entityCatStrayAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalBegForFood();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalDeath();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalEat();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalHiss();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalHurt();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalPurr();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalPurreow();

        @NotNull Feature.Identity<SoundBase> entityCatRoyalStrayAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenDeath();

        @NotNull Feature.Identity<SoundBase> entityChickenEgg();

        @NotNull Feature.Identity<SoundBase> entityChickenHurt();

        @NotNull Feature.Identity<SoundBase> entityChickenStep();

        @NotNull Feature.Identity<SoundBase> entityChickenPickyAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenPickyDeath();

        @NotNull Feature.Identity<SoundBase> entityChickenPickyHurt();

        @NotNull Feature.Identity<SoundBase> entityChickenPickyStep();

        @NotNull Feature.Identity<SoundBase> entityCodAmbient();

        @NotNull Feature.Identity<SoundBase> entityCodDeath();

        @NotNull Feature.Identity<SoundBase> entityCodFlop();

        @NotNull Feature.Identity<SoundBase> entityCodHurt();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemDeath();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemHurt();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemItemDrop();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemItemNoDrop();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemGet();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemNoGet();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemShear();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemSpawn();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemSpin();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemStep();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemBecomeStatue();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedDeath();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedHurt();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedSpin();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedStep();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredDeath();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredHurt();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredSpin();

        @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredStep();

        @NotNull Feature.Identity<SoundBase> entityCowAmbient();

        @NotNull Feature.Identity<SoundBase> entityCowDeath();

        @NotNull Feature.Identity<SoundBase> entityCowHurt();

        @NotNull Feature.Identity<SoundBase> entityCowMilk();

        @NotNull Feature.Identity<SoundBase> entityCowStep();

        @NotNull Feature.Identity<SoundBase> entityCowMoodyAmbient();

        @NotNull Feature.Identity<SoundBase> entityCowMoodyDeath();

        @NotNull Feature.Identity<SoundBase> entityCowMoodyHurt();

        @NotNull Feature.Identity<SoundBase> entityCowMoodyStep();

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

        @NotNull Feature.Identity<SoundBase> entityCushionBreak();

        @NotNull Feature.Identity<SoundBase> entityCushionGetUp();

        @NotNull Feature.Identity<SoundBase> entityCushionPlace();

        @NotNull Feature.Identity<SoundBase> entityCushionSit();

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

        @NotNull Feature.Identity<SoundBase> entityDrownedConvertedToZombie();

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

        @NotNull Feature.Identity<SoundBase> entityFrostbiteAmbient();

        @NotNull Feature.Identity<SoundBase> entityFrostbiteConvertedToZombie();

        @NotNull Feature.Identity<SoundBase> entityFrostbiteDeath();

        @NotNull Feature.Identity<SoundBase> entityFrostbiteHurt();

        @NotNull Feature.Identity<SoundBase> entityFrostbiteStep();

        @NotNull Feature.Identity<SoundBase> entityFrostbiteThrow();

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

        @NotNull Feature.Identity<SoundBase> entityIceBallBreak();

        @NotNull Feature.Identity<SoundBase> entityIceBallThrow();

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

        @NotNull Feature.Identity<SoundBase> entityNautilusAmbient();

        @NotNull Feature.Identity<SoundBase> entityNautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityNautilusDash();

        @NotNull Feature.Identity<SoundBase> entityNautilusDashLand();

        @NotNull Feature.Identity<SoundBase> entityNautilusDashReady();

        @NotNull Feature.Identity<SoundBase> entityNautilusDashReadyLand();

        @NotNull Feature.Identity<SoundBase> entityNautilusDeath();

        @NotNull Feature.Identity<SoundBase> entityNautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> entityNautilusEat();

        @NotNull Feature.Identity<SoundBase> entityNautilusHurt();

        @NotNull Feature.Identity<SoundBase> entityNautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> entityNautilusRiding();

        @NotNull Feature.Identity<SoundBase> entityNautilusSwim();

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

        @NotNull Feature.Identity<SoundBase> entityParchedAmbient();

        @NotNull Feature.Identity<SoundBase> entityParchedDeath();

        @NotNull Feature.Identity<SoundBase> entityParchedHurt();

        @NotNull Feature.Identity<SoundBase> entityParchedStep();

        @NotNull Feature.Identity<SoundBase> entityParrotAmbient();

        @NotNull Feature.Identity<SoundBase> entityParrotDeath();

        @NotNull Feature.Identity<SoundBase> entityParrotEat();

        @NotNull Feature.Identity<SoundBase> entityParrotFly();

        @NotNull Feature.Identity<SoundBase> entityParrotHurt();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBogged();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBreeze();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCamelHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreaking();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateFrostbite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHoglin();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateParched();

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

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieHorse();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieNautilus();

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

        @NotNull Feature.Identity<SoundBase> entityPigEat();

        @NotNull Feature.Identity<SoundBase> entityPigHurt();

        @NotNull Feature.Identity<SoundBase> entityPigSaddle();

        @NotNull Feature.Identity<SoundBase> entityPigStep();

        @NotNull Feature.Identity<SoundBase> entityPigBigAmbient();

        @NotNull Feature.Identity<SoundBase> entityPigBigDeath();

        @NotNull Feature.Identity<SoundBase> entityPigBigEat();

        @NotNull Feature.Identity<SoundBase> entityPigBigHurt();

        @NotNull Feature.Identity<SoundBase> entityPigMiniAmbient();

        @NotNull Feature.Identity<SoundBase> entityPigMiniDeath();

        @NotNull Feature.Identity<SoundBase> entityPigMiniEat();

        @NotNull Feature.Identity<SoundBase> entityPigMiniHurt();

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

        @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeDeath();

        @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeEat();

        @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeHurt();

        @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeJump();

        @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeSquish();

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

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeAbsorb();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeBounce();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeDeath();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeEject();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosiveHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosivePush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistanceHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistancePush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeHurt();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeJump();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingPush();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeSquish();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyHit();

        @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyPush();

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

        @NotNull Feature.Identity<SoundBase> entityZombieConvertedToFrostbite();

        @NotNull Feature.Identity<SoundBase> entityZombieDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieDestroyEgg();

        @NotNull Feature.Identity<SoundBase> entityZombieHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieInfect();

        @NotNull Feature.Identity<SoundBase> entityZombieStep();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseAngry();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseEat();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDash();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashLand();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReady();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReadyLand();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusEat();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusRiding();

        @NotNull Feature.Identity<SoundBase> entityZombieNautilusSwim();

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

        @NotNull Feature.Identity<SoundBase> eventMobEffectFreezing();

        @NotNull Feature.Identity<SoundBase> eventMobEffectRaidOmen();

        @NotNull Feature.Identity<SoundBase> eventMobEffectTrialOmen();

        @NotNull Feature.Identity<SoundBase> eventRaidHorn();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipCopper();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipNautilus();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipWolf();

        @NotNull Feature.Identity<SoundBase> itemArmorUnequipNautilus();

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

        @NotNull Feature.Identity<SoundBase> itemBucketEmptySulfurCube();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyTadpole();

        @NotNull Feature.Identity<SoundBase> itemBucketFill();

        @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl();

        @NotNull Feature.Identity<SoundBase> itemBucketFillFish();

        @NotNull Feature.Identity<SoundBase> itemBucketFillLava();

        @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow();

        @NotNull Feature.Identity<SoundBase> itemBucketFillSulfurCube();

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

        @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUnuse();

        @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUse();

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

        @NotNull Feature.Identity<SoundBase> itemNautilusSaddleEquip();

        @NotNull Feature.Identity<SoundBase> itemNautilusSaddleUnderwaterEquip();

        @NotNull Feature.Identity<SoundBase> itemNetherWartPlant();

        @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose();

        @NotNull Feature.Identity<SoundBase> itemSaddleUnequip();

        @NotNull Feature.Identity<SoundBase> itemShearsSnip();

        @NotNull Feature.Identity<SoundBase> itemShieldBlock();

        @NotNull Feature.Identity<SoundBase> itemShieldBreak();

        @NotNull Feature.Identity<SoundBase> itemShovelFlatten();

        @NotNull Feature.Identity<SoundBase> itemSpearAttack();

        @NotNull Feature.Identity<SoundBase> itemSpearHit();

        @NotNull Feature.Identity<SoundBase> itemSpearLunge1();

        @NotNull Feature.Identity<SoundBase> itemSpearLunge2();

        @NotNull Feature.Identity<SoundBase> itemSpearLunge3();

        @NotNull Feature.Identity<SoundBase> itemSpearUse();

        @NotNull Feature.Identity<SoundBase> itemSpearWoodAttack();

        @NotNull Feature.Identity<SoundBase> itemSpearWoodHit();

        @NotNull Feature.Identity<SoundBase> itemSpearWoodUse();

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

        @NotNull Feature.Identity<SoundBase> musicOverworldSulfurCaves();

        @NotNull Feature.Identity<SoundBase> musicOverworldSwamp();

        @NotNull Feature.Identity<SoundBase> musicUnderWater();

        @NotNull Feature.Identity<SoundBase> musicDisc11();

        @NotNull Feature.Identity<SoundBase> musicDisc13();

        @NotNull Feature.Identity<SoundBase> musicDisc5();

        @NotNull Feature.Identity<SoundBase> musicDiscBlocks();

        @NotNull Feature.Identity<SoundBase> musicDiscBounce();

        @NotNull Feature.Identity<SoundBase> musicDiscCat();

        @NotNull Feature.Identity<SoundBase> musicDiscChirp();

        @NotNull Feature.Identity<SoundBase> musicDiscCreator();

        @NotNull Feature.Identity<SoundBase> musicDiscCreatorMusicBox();

        @NotNull Feature.Identity<SoundBase> musicDiscFar();

        @NotNull Feature.Identity<SoundBase> musicDiscFlurry();

        @NotNull Feature.Identity<SoundBase> musicDiscLavaChicken();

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

        @NotNull Feature.Identity<SoundBase> weatherEndFlash();

        @NotNull Feature.Identity<SoundBase> weatherRain();

        @NotNull Feature.Identity<SoundBase> weatherRainAbove();

    }

    @ApiStatus.NonExtendable
    interface Particles {

        @NotNull Feature.Identity<ParticleBase> angryVillager();

        @NotNull Feature.Identity<ParticleBase> ash();

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> blockCrumble();

        @NotNull Feature.Identity<ParticleBase> blockMarker();

        @NotNull Feature.Identity<ParticleBase> bubble();

        @NotNull Feature.Identity<ParticleBase> bubbleColumnUp();

        @NotNull Feature.Identity<ParticleBase> bubblePop();

        @NotNull Feature.Identity<ParticleBase> campfireCosySmoke();

        @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke();

        @NotNull Feature.Identity<ParticleBase> cherryLeaves();

        @NotNull Feature.Identity<ParticleBase> cloud();

        @NotNull Feature.Identity<ParticleBase> composter();

        @NotNull Feature.Identity<ParticleBase> copperFireFlame();

        @NotNull Feature.Identity<ParticleBase> crimsonSpore();

        @NotNull Feature.Identity<ParticleBase> crit();

        @NotNull Feature.Identity<ParticleBase> currentDown();

        @NotNull Feature.Identity<ParticleBase> damageIndicator();

        @NotNull Feature.Identity<ParticleBase> dolphin();

        @NotNull Feature.Identity<ParticleBase> dragonBreath();

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> drippingHoney();

        @NotNull Feature.Identity<ParticleBase> drippingLava();

        @NotNull Feature.Identity<ParticleBase> drippingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> drippingWater();

        @NotNull Feature.Identity<ParticleBase> dust();

        @NotNull Feature.Identity<ParticleBase> dustColorTransition();

        @NotNull Feature.Identity<ParticleBase> dustPillar();

        @NotNull Feature.Identity<ParticleBase> dustPlume();

        @NotNull Feature.Identity<ParticleBase> effect();

        @NotNull Feature.Identity<ParticleBase> eggCrack();

        @NotNull Feature.Identity<ParticleBase> elderGuardian();

        @NotNull Feature.Identity<ParticleBase> electricSpark();

        @NotNull Feature.Identity<ParticleBase> enchant();

        @NotNull Feature.Identity<ParticleBase> enchantedHit();

        @NotNull Feature.Identity<ParticleBase> endRod();

        @NotNull Feature.Identity<ParticleBase> entityEffect();

        @NotNull Feature.Identity<ParticleBase> explosion();

        @NotNull Feature.Identity<ParticleBase> explosionEmitter();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> fallingDust();

        @NotNull Feature.Identity<ParticleBase> fallingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingLava();

        @NotNull Feature.Identity<ParticleBase> fallingNectar();

        @NotNull Feature.Identity<ParticleBase> fallingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom();

        @NotNull Feature.Identity<ParticleBase> fallingWater();

        @NotNull Feature.Identity<ParticleBase> firefly();

        @NotNull Feature.Identity<ParticleBase> firework();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> flame();

        @NotNull Feature.Identity<ParticleBase> flash();

        @NotNull Feature.Identity<ParticleBase> freezing();

        @NotNull Feature.Identity<ParticleBase> geyser();

        @NotNull Feature.Identity<ParticleBase> geyserBase();

        @NotNull Feature.Identity<ParticleBase> geyserPlume();

        @NotNull Feature.Identity<ParticleBase> geyserPoof();

        @NotNull Feature.Identity<ParticleBase> glow();

        @NotNull Feature.Identity<ParticleBase> glowSquidInk();

        @NotNull Feature.Identity<ParticleBase> gust();

        @NotNull Feature.Identity<ParticleBase> gustEmitterLarge();

        @NotNull Feature.Identity<ParticleBase> gustEmitterSmall();

        @NotNull Feature.Identity<ParticleBase> happyVillager();

        @NotNull Feature.Identity<ParticleBase> heart();

        @NotNull Feature.Identity<ParticleBase> infested();

        @NotNull Feature.Identity<ParticleBase> instantEffect();

        @NotNull Feature.Identity<ParticleBase> item();

        @NotNull Feature.Identity<ParticleBase> itemCobweb();

        @NotNull Feature.Identity<ParticleBase> itemSlime();

        @NotNull Feature.Identity<ParticleBase> landingHoney();

        @NotNull Feature.Identity<ParticleBase> landingLava();

        @NotNull Feature.Identity<ParticleBase> landingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> largeSmoke();

        @NotNull Feature.Identity<ParticleBase> lava();

        @NotNull Feature.Identity<ParticleBase> mycelium();

        @NotNull Feature.Identity<ParticleBase> nautilus();

        @NotNull Feature.Identity<ParticleBase> note();

        @NotNull Feature.Identity<ParticleBase> noxiousGas();

        @NotNull Feature.Identity<ParticleBase> noxiousGasCloud();

        @NotNull Feature.Identity<ParticleBase> ominousSpawning();

        @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> paleOakLeaves();

        @NotNull Feature.Identity<ParticleBase> pauseMobGrowth();

        @NotNull Feature.Identity<ParticleBase> poof();

        @NotNull Feature.Identity<ParticleBase> portal();

        @NotNull Feature.Identity<ParticleBase> raidOmen();

        @NotNull Feature.Identity<ParticleBase> rain();

        @NotNull Feature.Identity<ParticleBase> redPoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> resetMobGrowth();

        @NotNull Feature.Identity<ParticleBase> reversePortal();

        @NotNull Feature.Identity<ParticleBase> scrape();

        @NotNull Feature.Identity<ParticleBase> sculkCharge();

        @NotNull Feature.Identity<ParticleBase> sculkChargePop();

        @NotNull Feature.Identity<ParticleBase> sculkSoul();

        @NotNull Feature.Identity<ParticleBase> shriek();

        @NotNull Feature.Identity<ParticleBase> smallFlame();

        @NotNull Feature.Identity<ParticleBase> smallGust();

        @NotNull Feature.Identity<ParticleBase> smoke();

        @NotNull Feature.Identity<ParticleBase> sneeze();

        @NotNull Feature.Identity<ParticleBase> snowflake();

        @NotNull Feature.Identity<ParticleBase> sonicBoom();

        @NotNull Feature.Identity<ParticleBase> soul();

        @NotNull Feature.Identity<ParticleBase> soulFireFlame();

        @NotNull Feature.Identity<ParticleBase> spit();

        @NotNull Feature.Identity<ParticleBase> splash();

        @NotNull Feature.Identity<ParticleBase> sporeBlossomAir();

        @NotNull Feature.Identity<ParticleBase> squidInk();

        @NotNull Feature.Identity<ParticleBase> sulfurBubbles();

        @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo();

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

        @NotNull Feature.Identity<ParticleBase> tintedLeaves();

        @NotNull Feature.Identity<ParticleBase> totemOfUndying();

        @NotNull Feature.Identity<ParticleBase> trail();

        @NotNull Feature.Identity<ParticleBase> trialOmen();

        @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection();

        @NotNull Feature.Identity<ParticleBase> trialSpawnerDetectionOminous();

        @NotNull Feature.Identity<ParticleBase> underwater();

        @NotNull Feature.Identity<ParticleBase> vaultConnection();

        @NotNull Feature.Identity<ParticleBase> vibration();

        @NotNull Feature.Identity<ParticleBase> warpedSpore();

        @NotNull Feature.Identity<ParticleBase> waxOff();

        @NotNull Feature.Identity<ParticleBase> waxOn();

        @NotNull Feature.Identity<ParticleBase> whiteAsh();

        @NotNull Feature.Identity<ParticleBase> whiteSmoke();

        @NotNull Feature.Identity<ParticleBase> witch();

        @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft2630Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksBrittleIce();

        @NotNull Feature.Identity<LootBase> blocksCalcitePillar();

        @NotNull Feature.Identity<LootBase> blocksCalciteSlab();

        @NotNull Feature.Identity<LootBase> blocksCalciteStairs();

        @NotNull Feature.Identity<LootBase> blocksCalciteWall();

        @NotNull Feature.Identity<LootBase> blocksChiseledPackedIce();

        @NotNull Feature.Identity<LootBase> blocksChiseledSoulshale();

        @NotNull Feature.Identity<LootBase> blocksIceCrystal();

        @NotNull Feature.Identity<LootBase> blocksIcicle();

        @NotNull Feature.Identity<LootBase> blocksPackedIceBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksPackedIceBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksPackedIceBrickWall();

        @NotNull Feature.Identity<LootBase> blocksPackedIceBricks();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalcite();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickWall();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBricks();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedCalciteWall();

        @NotNull Feature.Identity<LootBase> blocksSnowBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksSnowBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksSnowBrickWall();

        @NotNull Feature.Identity<LootBase> blocksSnowBricks();

        @NotNull Feature.Identity<LootBase> entitiesFrostbite();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft2630Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> iceCaves();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft2630Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCopper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamond();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondBuried();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondLarge();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondMedium();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGold();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGoldLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGravel();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronMiddle();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronSmall();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreLapis();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreLapisBuried();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstone();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstoneLower();

        @NotNull Feature.Identity<DecorationBase> iceCrevasse();

        @NotNull Feature.Identity<DecorationBase> iceCrystals();

        @NotNull Feature.Identity<DecorationBase> icicleCluster();

        @NotNull Feature.Identity<DecorationBase> largeIcicle();

        @NotNull Feature.Identity<DecorationBase> snowLayers();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft2630Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> dispenseBehavior();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> anvilFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> attachedMelonStemFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> attachedPumpkinStemFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooLeaves();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> barrelFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> barrelOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> barrierWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> basaltAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beetrootsAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bellAttachment();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bellFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafTilt();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> boneBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle0();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle1();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle2();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brittleIceAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calcitePillarAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorSculkSensorPhase();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> campfireFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> campfireLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> campfireSignalFire();

        @NotNull Feature.Identity<DataBase.Constrained<?>> campfireWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> candleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> candleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> candleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> candleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> carrotsAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> carvedPumpkinFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesBerries();

        @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesPlantBerries();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockConditional();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chippedAnvilFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusFlowerAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockConditional();

        @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> composterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> conduitWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperWallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreakingHeartState();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartNatural();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> damagedAnvilFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorInverted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotCracked();

        @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateRedstoneOreLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dropperFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dropperTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameEye();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> farmlandMoisture();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> frostedIceAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grassBlockSnowy();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hangingRootsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hayBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> heavyCoreWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> heavyWeightedPressurePlatePower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hopperEnabled();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hopperFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> infestedDeepslateAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jackOLanternFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawOrientation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxHasRecord();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxPlaylistMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> junglePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> kelpAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ladderFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ladderWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> largeFernHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterSegmentAmount();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lecternFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lecternHasBook();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lecternPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightWeightedPressurePlatePower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lilacHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveRootsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> melonStemAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> muddyMangroveRootsAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> myceliumSnowy();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherPortalAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> netherWartAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockInstrument();

        @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockNote();

        @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ochreFroglightAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleHangingMossTip();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetBottom();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pearlescentFroglightAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pistonExtended();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pistonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadShort();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherPlantHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> podzolSnowy();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBasaltAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstonePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState();

        @NotNull Feature.Identity<DataBase.Constrained<?>> powderSnowCauldronLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pumpkinStemAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurPillarAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzPillarAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> railShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> railWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneLampLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneOreLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneTorchLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWirePower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterDelay();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterLocked();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockConditional();

        @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> respawnAnchorCharges();

        @NotNull Feature.Identity<DataBase.Constrained<?>> roseBushHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingBottom();

        @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkCatalystBloom();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorSculkSensorPhase();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerCanSummon();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerShrieking();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smokerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smokerLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snifferEggHatch();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowLayers();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireSignalFire();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulWallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sprucePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonExtended();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stonePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stonecutterFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> testBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable();

        @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerOminous();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerTrialSpawnerState();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireDisarmed();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwirePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs();

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch();

        @NotNull Feature.Identity<DataBase.Constrained<?>> twistingVinesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultOminous();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultVaultState();

        @NotNull Feature.Identity<DataBase.Constrained<?>> verdantFroglightAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weepingVinesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wheatAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFlowerAmount();

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> blitClouds();

        @Nullable Resource<Shader> blitDepthBounds();

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> clouds();

        @Nullable Resource<Shader> debugPoint();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> integrateDepth();

        @Nullable Resource<Shader> item();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> oitComposite();

        @Nullable Resource<Shader> oitDepthBoundsCull();

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> screentriangle();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> skyOccluder();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

        @Nullable Resource<Shader> text();

        @Nullable Resource<Shader> worldBorder();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAcaciaDoorBottom();

        @Nullable Resource<Image> blockAcaciaDoorTop();

        @Nullable Resource<Image> blockAcaciaHangingSign();

        @Nullable Resource<Image> blockAcaciaLeaves();

        @Nullable Resource<Image> blockAcaciaLog();

        @Nullable Resource<Image> blockAcaciaLogTop();

        @Nullable Resource<Image> blockAcaciaPlanks();

        @Nullable Resource<Image> blockAcaciaSapling();

        @Nullable Resource<Image> blockAcaciaShelf();

        @Nullable Resource<Image> blockAcaciaSign();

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

        @Nullable Resource<Image> blockBambooHangingSign();

        @Nullable Resource<Image> blockBambooLargeLeaves();

        @Nullable Resource<Image> blockBambooMosaic();

        @Nullable Resource<Image> blockBambooPlanks();

        @Nullable Resource<Image> blockBambooShelf();

        @Nullable Resource<Image> blockBambooSign();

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

        @Nullable Resource<Image> blockBedDown();

        @Nullable Resource<Image> blockBedHeadNorth();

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

        @Nullable Resource<Image> blockBirchHangingSign();

        @Nullable Resource<Image> blockBirchLeaves();

        @Nullable Resource<Image> blockBirchLog();

        @Nullable Resource<Image> blockBirchLogTop();

        @Nullable Resource<Image> blockBirchPlanks();

        @Nullable Resource<Image> blockBirchSapling();

        @Nullable Resource<Image> blockBirchShelf();

        @Nullable Resource<Image> blockBirchSign();

        @Nullable Resource<Image> blockBirchTrapdoor();

        @Nullable Resource<Image> blockBlackBedFootEast();

        @Nullable Resource<Image> blockBlackBedFootSouth();

        @Nullable Resource<Image> blockBlackBedFootUp();

        @Nullable Resource<Image> blockBlackBedFootWest();

        @Nullable Resource<Image> blockBlackBedHeadEast();

        @Nullable Resource<Image> blockBlackBedHeadUp();

        @Nullable Resource<Image> blockBlackBedHeadWest();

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

        @Nullable Resource<Image> blockBlueBedFootEast();

        @Nullable Resource<Image> blockBlueBedFootSouth();

        @Nullable Resource<Image> blockBlueBedFootUp();

        @Nullable Resource<Image> blockBlueBedFootWest();

        @Nullable Resource<Image> blockBlueBedHeadEast();

        @Nullable Resource<Image> blockBlueBedHeadUp();

        @Nullable Resource<Image> blockBlueBedHeadWest();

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

        @Nullable Resource<Image> blockBrittleIce0();

        @Nullable Resource<Image> blockBrittleIce1();

        @Nullable Resource<Image> blockBrittleIce2();

        @Nullable Resource<Image> blockBrittleIce3();

        @Nullable Resource<Image> blockBrownBedFootEast();

        @Nullable Resource<Image> blockBrownBedFootSouth();

        @Nullable Resource<Image> blockBrownBedFootUp();

        @Nullable Resource<Image> blockBrownBedFootWest();

        @Nullable Resource<Image> blockBrownBedHeadEast();

        @Nullable Resource<Image> blockBrownBedHeadUp();

        @Nullable Resource<Image> blockBrownBedHeadWest();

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

        @Nullable Resource<Image> blockBush();

        @Nullable Resource<Image> blockCactusBottom();

        @Nullable Resource<Image> blockCactusFlower();

        @Nullable Resource<Image> blockCactusSide();

        @Nullable Resource<Image> blockCactusTop();

        @Nullable Resource<Image> blockCakeBottom();

        @Nullable Resource<Image> blockCakeInner();

        @Nullable Resource<Image> blockCakeSide();

        @Nullable Resource<Image> blockCakeTop();

        @Nullable Resource<Image> blockCalcite();

        @Nullable Resource<Image> blockCalcitePillarSide();

        @Nullable Resource<Image> blockCalcitePillarTop();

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

        @Nullable Resource<Image> blockChainCommandBlockBack();

        @Nullable Resource<Image> blockChainCommandBlockConditional();

        @Nullable Resource<Image> blockChainCommandBlockFront();

        @Nullable Resource<Image> blockChainCommandBlockSide();

        @Nullable Resource<Image> blockCherryDoorBottom();

        @Nullable Resource<Image> blockCherryDoorTop();

        @Nullable Resource<Image> blockCherryHangingSign();

        @Nullable Resource<Image> blockCherryLeaves();

        @Nullable Resource<Image> blockCherryLog();

        @Nullable Resource<Image> blockCherryLogTop();

        @Nullable Resource<Image> blockCherryPlanks();

        @Nullable Resource<Image> blockCherrySapling();

        @Nullable Resource<Image> blockCherryShelf();

        @Nullable Resource<Image> blockCherrySign();

        @Nullable Resource<Image> blockCherryTrapdoor();

        @Nullable Resource<Image> blockChippedAnvilTop();

        @Nullable Resource<Image> blockChiseledBookshelfEmpty();

        @Nullable Resource<Image> blockChiseledBookshelfOccupied();

        @Nullable Resource<Image> blockChiseledBookshelfSide();

        @Nullable Resource<Image> blockChiseledBookshelfTop();

        @Nullable Resource<Image> blockChiseledCinnabar();

        @Nullable Resource<Image> blockChiseledCopper();

        @Nullable Resource<Image> blockChiseledDeepslate();

        @Nullable Resource<Image> blockChiseledNetherBricks();

        @Nullable Resource<Image> blockChiseledPackedIce();

        @Nullable Resource<Image> blockChiseledPolishedBlackstone();

        @Nullable Resource<Image> blockChiseledQuartzBlock();

        @Nullable Resource<Image> blockChiseledQuartzBlockTop();

        @Nullable Resource<Image> blockChiseledRedSandstone();

        @Nullable Resource<Image> blockChiseledResinBricks();

        @Nullable Resource<Image> blockChiseledSandstone();

        @Nullable Resource<Image> blockChiseledSoulshale();

        @Nullable Resource<Image> blockChiseledStoneBricks();

        @Nullable Resource<Image> blockChiseledSulfur();

        @Nullable Resource<Image> blockChiseledTuff();

        @Nullable Resource<Image> blockChiseledTuffBricks();

        @Nullable Resource<Image> blockChiseledTuffBricksTop();

        @Nullable Resource<Image> blockChiseledTuffTop();

        @Nullable Resource<Image> blockChorusFlower();

        @Nullable Resource<Image> blockChorusFlowerDead();

        @Nullable Resource<Image> blockChorusPlant();

        @Nullable Resource<Image> blockCinnabar();

        @Nullable Resource<Image> blockCinnabarBricks();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockClosedEyeblossom();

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

        @Nullable Resource<Image> blockCopperBars();

        @Nullable Resource<Image> blockCopperBlock();

        @Nullable Resource<Image> blockCopperBulb();

        @Nullable Resource<Image> blockCopperBulbLit();

        @Nullable Resource<Image> blockCopperBulbLitPowered();

        @Nullable Resource<Image> blockCopperBulbPowered();

        @Nullable Resource<Image> blockCopperChain();

        @Nullable Resource<Image> blockCopperDoorBottom();

        @Nullable Resource<Image> blockCopperDoorTop();

        @Nullable Resource<Image> blockCopperGrate();

        @Nullable Resource<Image> blockCopperLantern();

        @Nullable Resource<Image> blockCopperOre();

        @Nullable Resource<Image> blockCopperTorch();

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

        @Nullable Resource<Image> blockCreakingHeart();

        @Nullable Resource<Image> blockCreakingHeartAwake();

        @Nullable Resource<Image> blockCreakingHeartDormant();

        @Nullable Resource<Image> blockCreakingHeartTop();

        @Nullable Resource<Image> blockCreakingHeartTopAwake();

        @Nullable Resource<Image> blockCreakingHeartTopDormant();

        @Nullable Resource<Image> blockCrimsonDoorBottom();

        @Nullable Resource<Image> blockCrimsonDoorTop();

        @Nullable Resource<Image> blockCrimsonFungus();

        @Nullable Resource<Image> blockCrimsonHangingSign();

        @Nullable Resource<Image> blockCrimsonNylium();

        @Nullable Resource<Image> blockCrimsonNyliumSide();

        @Nullable Resource<Image> blockCrimsonPlanks();

        @Nullable Resource<Image> blockCrimsonRoots();

        @Nullable Resource<Image> blockCrimsonRootsPot();

        @Nullable Resource<Image> blockCrimsonShelf();

        @Nullable Resource<Image> blockCrimsonSign();

        @Nullable Resource<Image> blockCrimsonStem();

        @Nullable Resource<Image> blockCrimsonStemTop();

        @Nullable Resource<Image> blockCrimsonTrapdoor();

        @Nullable Resource<Image> blockCryingObsidian();

        @Nullable Resource<Image> blockCutCopper();

        @Nullable Resource<Image> blockCutRedSandstone();

        @Nullable Resource<Image> blockCutSandstone();

        @Nullable Resource<Image> blockCyanBedFootEast();

        @Nullable Resource<Image> blockCyanBedFootSouth();

        @Nullable Resource<Image> blockCyanBedFootUp();

        @Nullable Resource<Image> blockCyanBedFootWest();

        @Nullable Resource<Image> blockCyanBedHeadEast();

        @Nullable Resource<Image> blockCyanBedHeadUp();

        @Nullable Resource<Image> blockCyanBedHeadWest();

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

        @Nullable Resource<Image> blockDarkOakHangingSign();

        @Nullable Resource<Image> blockDarkOakLeaves();

        @Nullable Resource<Image> blockDarkOakLog();

        @Nullable Resource<Image> blockDarkOakLogTop();

        @Nullable Resource<Image> blockDarkOakPlanks();

        @Nullable Resource<Image> blockDarkOakSapling();

        @Nullable Resource<Image> blockDarkOakShelf();

        @Nullable Resource<Image> blockDarkOakSign();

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

        @Nullable Resource<Image> blockDestroyOitStage0();

        @Nullable Resource<Image> blockDestroyOitStage1();

        @Nullable Resource<Image> blockDestroyOitStage2();

        @Nullable Resource<Image> blockDestroyOitStage3();

        @Nullable Resource<Image> blockDestroyOitStage4();

        @Nullable Resource<Image> blockDestroyOitStage5();

        @Nullable Resource<Image> blockDestroyOitStage6();

        @Nullable Resource<Image> blockDestroyOitStage7();

        @Nullable Resource<Image> blockDestroyOitStage8();

        @Nullable Resource<Image> blockDestroyOitStage9();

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

        @Nullable Resource<Image> blockExposedCopperBars();

        @Nullable Resource<Image> blockExposedCopperBulb();

        @Nullable Resource<Image> blockExposedCopperBulbLit();

        @Nullable Resource<Image> blockExposedCopperBulbLitPowered();

        @Nullable Resource<Image> blockExposedCopperBulbPowered();

        @Nullable Resource<Image> blockExposedCopperChain();

        @Nullable Resource<Image> blockExposedCopperDoorBottom();

        @Nullable Resource<Image> blockExposedCopperDoorTop();

        @Nullable Resource<Image> blockExposedCopperGrate();

        @Nullable Resource<Image> blockExposedCopperLantern();

        @Nullable Resource<Image> blockExposedCopperTrapdoor();

        @Nullable Resource<Image> blockExposedCutCopper();

        @Nullable Resource<Image> blockExposedLightningRod();

        @Nullable Resource<Image> blockFarmland();

        @Nullable Resource<Image> blockFarmlandMoist();

        @Nullable Resource<Image> blockFern();

        @Nullable Resource<Image> blockFire0();

        @Nullable Resource<Image> blockFire1();

        @Nullable Resource<Image> blockFireCoral();

        @Nullable Resource<Image> blockFireCoralBlock();

        @Nullable Resource<Image> blockFireCoralFan();

        @Nullable Resource<Image> blockFireflyBush();

        @Nullable Resource<Image> blockFireflyBushEmissive();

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

        @Nullable Resource<Image> blockGoldenDandelion();

        @Nullable Resource<Image> blockGranite();

        @Nullable Resource<Image> blockGrassBlockSide();

        @Nullable Resource<Image> blockGrassBlockSideOverlay();

        @Nullable Resource<Image> blockGrassBlockSnow();

        @Nullable Resource<Image> blockGrassBlockTop();

        @Nullable Resource<Image> blockGravel();

        @Nullable Resource<Image> blockGrayBedFootEast();

        @Nullable Resource<Image> blockGrayBedFootSouth();

        @Nullable Resource<Image> blockGrayBedFootUp();

        @Nullable Resource<Image> blockGrayBedFootWest();

        @Nullable Resource<Image> blockGrayBedHeadEast();

        @Nullable Resource<Image> blockGrayBedHeadUp();

        @Nullable Resource<Image> blockGrayBedHeadWest();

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

        @Nullable Resource<Image> blockGreenBedFootEast();

        @Nullable Resource<Image> blockGreenBedFootSouth();

        @Nullable Resource<Image> blockGreenBedFootUp();

        @Nullable Resource<Image> blockGreenBedFootWest();

        @Nullable Resource<Image> blockGreenBedHeadEast();

        @Nullable Resource<Image> blockGreenBedHeadUp();

        @Nullable Resource<Image> blockGreenBedHeadWest();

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

        @Nullable Resource<Image> blockIceCrystal();

        @Nullable Resource<Image> blockIcicleBase();

        @Nullable Resource<Image> blockIcicleFrustum();

        @Nullable Resource<Image> blockIcicleMiddle();

        @Nullable Resource<Image> blockIcicleSide();

        @Nullable Resource<Image> blockIcicleTip();

        @Nullable Resource<Image> blockIcicleTipMerge();

        @Nullable Resource<Image> blockIcicleTop();

        @Nullable Resource<Image> blockIronBars();

        @Nullable Resource<Image> blockIronBlock();

        @Nullable Resource<Image> blockIronChain();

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

        @Nullable Resource<Image> blockJukeboxBottom();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockJungleDoorBottom();

        @Nullable Resource<Image> blockJungleDoorTop();

        @Nullable Resource<Image> blockJungleHangingSign();

        @Nullable Resource<Image> blockJungleLeaves();

        @Nullable Resource<Image> blockJungleLog();

        @Nullable Resource<Image> blockJungleLogTop();

        @Nullable Resource<Image> blockJunglePlanks();

        @Nullable Resource<Image> blockJungleSapling();

        @Nullable Resource<Image> blockJungleShelf();

        @Nullable Resource<Image> blockJungleSign();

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

        @Nullable Resource<Image> blockLeafLitter();

        @Nullable Resource<Image> blockLecternBase();

        @Nullable Resource<Image> blockLecternFront();

        @Nullable Resource<Image> blockLecternSides();

        @Nullable Resource<Image> blockLecternTop();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLightBlueBedFootEast();

        @Nullable Resource<Image> blockLightBlueBedFootSouth();

        @Nullable Resource<Image> blockLightBlueBedFootUp();

        @Nullable Resource<Image> blockLightBlueBedFootWest();

        @Nullable Resource<Image> blockLightBlueBedHeadEast();

        @Nullable Resource<Image> blockLightBlueBedHeadUp();

        @Nullable Resource<Image> blockLightBlueBedHeadWest();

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

        @Nullable Resource<Image> blockLightGrayBedFootEast();

        @Nullable Resource<Image> blockLightGrayBedFootSouth();

        @Nullable Resource<Image> blockLightGrayBedFootUp();

        @Nullable Resource<Image> blockLightGrayBedFootWest();

        @Nullable Resource<Image> blockLightGrayBedHeadEast();

        @Nullable Resource<Image> blockLightGrayBedHeadUp();

        @Nullable Resource<Image> blockLightGrayBedHeadWest();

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

        @Nullable Resource<Image> blockLimeBedFootEast();

        @Nullable Resource<Image> blockLimeBedFootSouth();

        @Nullable Resource<Image> blockLimeBedFootUp();

        @Nullable Resource<Image> blockLimeBedFootWest();

        @Nullable Resource<Image> blockLimeBedHeadEast();

        @Nullable Resource<Image> blockLimeBedHeadUp();

        @Nullable Resource<Image> blockLimeBedHeadWest();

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

        @Nullable Resource<Image> blockMagentaBedFootEast();

        @Nullable Resource<Image> blockMagentaBedFootSouth();

        @Nullable Resource<Image> blockMagentaBedFootUp();

        @Nullable Resource<Image> blockMagentaBedFootWest();

        @Nullable Resource<Image> blockMagentaBedHeadEast();

        @Nullable Resource<Image> blockMagentaBedHeadUp();

        @Nullable Resource<Image> blockMagentaBedHeadWest();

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

        @Nullable Resource<Image> blockMangroveHangingSign();

        @Nullable Resource<Image> blockMangroveLeaves();

        @Nullable Resource<Image> blockMangroveLog();

        @Nullable Resource<Image> blockMangroveLogTop();

        @Nullable Resource<Image> blockMangrovePlanks();

        @Nullable Resource<Image> blockMangrovePropagule();

        @Nullable Resource<Image> blockMangrovePropaguleHanging();

        @Nullable Resource<Image> blockMangroveRootsSide();

        @Nullable Resource<Image> blockMangroveRootsTop();

        @Nullable Resource<Image> blockMangroveShelf();

        @Nullable Resource<Image> blockMangroveSign();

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

        @Nullable Resource<Image> blockOakHangingSign();

        @Nullable Resource<Image> blockOakLeaves();

        @Nullable Resource<Image> blockOakLog();

        @Nullable Resource<Image> blockOakLogTop();

        @Nullable Resource<Image> blockOakPlanks();

        @Nullable Resource<Image> blockOakSapling();

        @Nullable Resource<Image> blockOakShelf();

        @Nullable Resource<Image> blockOakSign();

        @Nullable Resource<Image> blockOakTrapdoor();

        @Nullable Resource<Image> blockObserverBack();

        @Nullable Resource<Image> blockObserverBackOn();

        @Nullable Resource<Image> blockObserverFront();

        @Nullable Resource<Image> blockObserverSide();

        @Nullable Resource<Image> blockObserverTop();

        @Nullable Resource<Image> blockObsidian();

        @Nullable Resource<Image> blockOchreFroglightSide();

        @Nullable Resource<Image> blockOchreFroglightTop();

        @Nullable Resource<Image> blockOpenEyeblossom();

        @Nullable Resource<Image> blockOpenEyeblossomEmissive();

        @Nullable Resource<Image> blockOrangeBedFootEast();

        @Nullable Resource<Image> blockOrangeBedFootSouth();

        @Nullable Resource<Image> blockOrangeBedFootUp();

        @Nullable Resource<Image> blockOrangeBedFootWest();

        @Nullable Resource<Image> blockOrangeBedHeadEast();

        @Nullable Resource<Image> blockOrangeBedHeadUp();

        @Nullable Resource<Image> blockOrangeBedHeadWest();

        @Nullable Resource<Image> blockOrangeCandle();

        @Nullable Resource<Image> blockOrangeCandleLit();

        @Nullable Resource<Image> blockOrangeConcrete();

        @Nullable Resource<Image> blockOrangeConcretePowder();

        @Nullable Resource<Image> blockOrangeGlazedTerracotta();

        @Nullable Resource<Image> blockOrangePoplarLeaves();

        @Nullable Resource<Image> blockOrangeShulkerBox();

        @Nullable Resource<Image> blockOrangeStainedGlass();

        @Nullable Resource<Image> blockOrangeStainedGlassPaneTop();

        @Nullable Resource<Image> blockOrangeTerracotta();

        @Nullable Resource<Image> blockOrangeTulip();

        @Nullable Resource<Image> blockOrangeWool();

        @Nullable Resource<Image> blockOxeyeDaisy();

        @Nullable Resource<Image> blockOxidizedChiseledCopper();

        @Nullable Resource<Image> blockOxidizedCopper();

        @Nullable Resource<Image> blockOxidizedCopperBars();

        @Nullable Resource<Image> blockOxidizedCopperBulb();

        @Nullable Resource<Image> blockOxidizedCopperBulbLit();

        @Nullable Resource<Image> blockOxidizedCopperBulbLitPowered();

        @Nullable Resource<Image> blockOxidizedCopperBulbPowered();

        @Nullable Resource<Image> blockOxidizedCopperChain();

        @Nullable Resource<Image> blockOxidizedCopperDoorBottom();

        @Nullable Resource<Image> blockOxidizedCopperDoorTop();

        @Nullable Resource<Image> blockOxidizedCopperGrate();

        @Nullable Resource<Image> blockOxidizedCopperLantern();

        @Nullable Resource<Image> blockOxidizedCopperTrapdoor();

        @Nullable Resource<Image> blockOxidizedCutCopper();

        @Nullable Resource<Image> blockOxidizedLightningRod();

        @Nullable Resource<Image> blockPackedIce();

        @Nullable Resource<Image> blockPackedIceBricks();

        @Nullable Resource<Image> blockPackedMud();

        @Nullable Resource<Image> blockPaleHangingMoss();

        @Nullable Resource<Image> blockPaleHangingMossTip();

        @Nullable Resource<Image> blockPaleMossBlock();

        @Nullable Resource<Image> blockPaleMossCarpet();

        @Nullable Resource<Image> blockPaleMossCarpetSideSmall();

        @Nullable Resource<Image> blockPaleMossCarpetSideTall();

        @Nullable Resource<Image> blockPaleOakDoorBottom();

        @Nullable Resource<Image> blockPaleOakDoorTop();

        @Nullable Resource<Image> blockPaleOakHangingSign();

        @Nullable Resource<Image> blockPaleOakLeaves();

        @Nullable Resource<Image> blockPaleOakLog();

        @Nullable Resource<Image> blockPaleOakLogTop();

        @Nullable Resource<Image> blockPaleOakPlanks();

        @Nullable Resource<Image> blockPaleOakSapling();

        @Nullable Resource<Image> blockPaleOakShelf();

        @Nullable Resource<Image> blockPaleOakSign();

        @Nullable Resource<Image> blockPaleOakTrapdoor();

        @Nullable Resource<Image> blockPearlescentFroglightSide();

        @Nullable Resource<Image> blockPearlescentFroglightTop();

        @Nullable Resource<Image> blockPeonyBottom();

        @Nullable Resource<Image> blockPeonyTop();

        @Nullable Resource<Image> blockPinkBedFootEast();

        @Nullable Resource<Image> blockPinkBedFootSouth();

        @Nullable Resource<Image> blockPinkBedFootUp();

        @Nullable Resource<Image> blockPinkBedFootWest();

        @Nullable Resource<Image> blockPinkBedHeadEast();

        @Nullable Resource<Image> blockPinkBedHeadUp();

        @Nullable Resource<Image> blockPinkBedHeadWest();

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

        @Nullable Resource<Image> blockPolishedCalcite();

        @Nullable Resource<Image> blockPolishedCalciteBricks();

        @Nullable Resource<Image> blockPolishedCalciteSlabSide();

        @Nullable Resource<Image> blockPolishedCinnabar();

        @Nullable Resource<Image> blockPolishedDeepslate();

        @Nullable Resource<Image> blockPolishedDiorite();

        @Nullable Resource<Image> blockPolishedGranite();

        @Nullable Resource<Image> blockPolishedSulfur();

        @Nullable Resource<Image> blockPolishedTuff();

        @Nullable Resource<Image> blockPoplarDoorBottom();

        @Nullable Resource<Image> blockPoplarDoorTop();

        @Nullable Resource<Image> blockPoplarHangingSign();

        @Nullable Resource<Image> blockPoplarLog();

        @Nullable Resource<Image> blockPoplarLogTop();

        @Nullable Resource<Image> blockPoplarPlanks();

        @Nullable Resource<Image> blockPoplarSapling();

        @Nullable Resource<Image> blockPoplarShelf();

        @Nullable Resource<Image> blockPoplarSign();

        @Nullable Resource<Image> blockPoplarTrapdoor();

        @Nullable Resource<Image> blockPoppy();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPotentSulfur();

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

        @Nullable Resource<Image> blockPurpleBedFootEast();

        @Nullable Resource<Image> blockPurpleBedFootSouth();

        @Nullable Resource<Image> blockPurpleBedFootUp();

        @Nullable Resource<Image> blockPurpleBedFootWest();

        @Nullable Resource<Image> blockPurpleBedHeadEast();

        @Nullable Resource<Image> blockPurpleBedHeadUp();

        @Nullable Resource<Image> blockPurpleBedHeadWest();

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

        @Nullable Resource<Image> blockPurpurPillarSide();

        @Nullable Resource<Image> blockPurpurPillarTop();

        @Nullable Resource<Image> blockQuartzBlockBottom();

        @Nullable Resource<Image> blockQuartzBlockSide();

        @Nullable Resource<Image> blockQuartzBlockTop();

        @Nullable Resource<Image> blockQuartzBricks();

        @Nullable Resource<Image> blockQuartzPillarSide();

        @Nullable Resource<Image> blockQuartzPillarTop();

        @Nullable Resource<Image> blockRail();

        @Nullable Resource<Image> blockRailCorner();

        @Nullable Resource<Image> blockRawCopperBlock();

        @Nullable Resource<Image> blockRawGoldBlock();

        @Nullable Resource<Image> blockRawIronBlock();

        @Nullable Resource<Image> blockRedBedFootEast();

        @Nullable Resource<Image> blockRedBedFootSouth();

        @Nullable Resource<Image> blockRedBedFootUp();

        @Nullable Resource<Image> blockRedBedFootWest();

        @Nullable Resource<Image> blockRedBedHeadEast();

        @Nullable Resource<Image> blockRedBedHeadUp();

        @Nullable Resource<Image> blockRedBedHeadWest();

        @Nullable Resource<Image> blockRedCandle();

        @Nullable Resource<Image> blockRedCandleLit();

        @Nullable Resource<Image> blockRedConcrete();

        @Nullable Resource<Image> blockRedConcretePowder();

        @Nullable Resource<Image> blockRedGlazedTerracotta();

        @Nullable Resource<Image> blockRedMushroom();

        @Nullable Resource<Image> blockRedMushroomBlock();

        @Nullable Resource<Image> blockRedNetherBricks();

        @Nullable Resource<Image> blockRedPoplarLeaves();

        @Nullable Resource<Image> blockRedSand();

        @Nullable Resource<Image> blockRedSandstone();

        @Nullable Resource<Image> blockRedSandstoneBottom();

        @Nullable Resource<Image> blockRedSandstoneTop();

        @Nullable Resource<Image> blockRedShrub();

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

        @Nullable Resource<Image> blockResinBlock();

        @Nullable Resource<Image> blockResinBricks();

        @Nullable Resource<Image> blockResinClump();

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

        @Nullable Resource<Image> blockShelfMushroomParticle();

        @Nullable Resource<Image> blockShelfMushroomStage0();

        @Nullable Resource<Image> blockShelfMushroomStage1();

        @Nullable Resource<Image> blockShortDryGrass();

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

        @Nullable Resource<Image> blockSnowBricks();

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

        @Nullable Resource<Image> blockSpruceHangingSign();

        @Nullable Resource<Image> blockSpruceLeaves();

        @Nullable Resource<Image> blockSpruceLog();

        @Nullable Resource<Image> blockSpruceLogTop();

        @Nullable Resource<Image> blockSprucePlanks();

        @Nullable Resource<Image> blockSpruceSapling();

        @Nullable Resource<Image> blockSpruceShelf();

        @Nullable Resource<Image> blockSpruceSign();

        @Nullable Resource<Image> blockSpruceTrapdoor();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneBricks();

        @Nullable Resource<Image> blockStonecutterBottom();

        @Nullable Resource<Image> blockStonecutterSaw();

        @Nullable Resource<Image> blockStonecutterSide();

        @Nullable Resource<Image> blockStonecutterTop();

        @Nullable Resource<Image> blockStrawBed();

        @Nullable Resource<Image> blockStrawBedParticle();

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

        @Nullable Resource<Image> blockStrippedPaleOakLog();

        @Nullable Resource<Image> blockStrippedPaleOakLogTop();

        @Nullable Resource<Image> blockStrippedPoplarLog();

        @Nullable Resource<Image> blockStrippedPoplarLogTop();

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

        @Nullable Resource<Image> blockSulfur();

        @Nullable Resource<Image> blockSulfurBricks();

        @Nullable Resource<Image> blockSulfurSpikeDownBase();

        @Nullable Resource<Image> blockSulfurSpikeDownFrustum();

        @Nullable Resource<Image> blockSulfurSpikeDownMiddle();

        @Nullable Resource<Image> blockSulfurSpikeDownTip();

        @Nullable Resource<Image> blockSulfurSpikeDownTipMerge();

        @Nullable Resource<Image> blockSulfurSpikeUpBase();

        @Nullable Resource<Image> blockSulfurSpikeUpFrustum();

        @Nullable Resource<Image> blockSulfurSpikeUpMiddle();

        @Nullable Resource<Image> blockSulfurSpikeUpTip();

        @Nullable Resource<Image> blockSulfurSpikeUpTipMerge();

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

        @Nullable Resource<Image> blockTallDryGrass();

        @Nullable Resource<Image> blockTallGrassBottom();

        @Nullable Resource<Image> blockTallGrassTop();

        @Nullable Resource<Image> blockTallSeagrassBottom();

        @Nullable Resource<Image> blockTallSeagrassTop();

        @Nullable Resource<Image> blockTargetSide();

        @Nullable Resource<Image> blockTargetTop();

        @Nullable Resource<Image> blockTerracotta();

        @Nullable Resource<Image> blockTestBlockAccept();

        @Nullable Resource<Image> blockTestBlockFail();

        @Nullable Resource<Image> blockTestBlockLog();

        @Nullable Resource<Image> blockTestBlockStart();

        @Nullable Resource<Image> blockTestInstanceBlock();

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

        @Nullable Resource<Image> blockWarpedHangingSign();

        @Nullable Resource<Image> blockWarpedNylium();

        @Nullable Resource<Image> blockWarpedNyliumSide();

        @Nullable Resource<Image> blockWarpedPlanks();

        @Nullable Resource<Image> blockWarpedRoots();

        @Nullable Resource<Image> blockWarpedRootsPot();

        @Nullable Resource<Image> blockWarpedShelf();

        @Nullable Resource<Image> blockWarpedSign();

        @Nullable Resource<Image> blockWarpedStem();

        @Nullable Resource<Image> blockWarpedStemTop();

        @Nullable Resource<Image> blockWarpedTrapdoor();

        @Nullable Resource<Image> blockWarpedWartBlock();

        @Nullable Resource<Image> blockWaterFlow();

        @Nullable Resource<Image> blockWaterOverlay();

        @Nullable Resource<Image> blockWaterStill();

        @Nullable Resource<Image> blockWeatheredChiseledCopper();

        @Nullable Resource<Image> blockWeatheredCopper();

        @Nullable Resource<Image> blockWeatheredCopperBars();

        @Nullable Resource<Image> blockWeatheredCopperBulb();

        @Nullable Resource<Image> blockWeatheredCopperBulbLit();

        @Nullable Resource<Image> blockWeatheredCopperBulbLitPowered();

        @Nullable Resource<Image> blockWeatheredCopperBulbPowered();

        @Nullable Resource<Image> blockWeatheredCopperChain();

        @Nullable Resource<Image> blockWeatheredCopperDoorBottom();

        @Nullable Resource<Image> blockWeatheredCopperDoorTop();

        @Nullable Resource<Image> blockWeatheredCopperGrate();

        @Nullable Resource<Image> blockWeatheredCopperLantern();

        @Nullable Resource<Image> blockWeatheredCopperTrapdoor();

        @Nullable Resource<Image> blockWeatheredCutCopper();

        @Nullable Resource<Image> blockWeatheredLightningRod();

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

        @Nullable Resource<Image> blockWhiteBedFootEast();

        @Nullable Resource<Image> blockWhiteBedFootSouth();

        @Nullable Resource<Image> blockWhiteBedFootUp();

        @Nullable Resource<Image> blockWhiteBedFootWest();

        @Nullable Resource<Image> blockWhiteBedHeadEast();

        @Nullable Resource<Image> blockWhiteBedHeadUp();

        @Nullable Resource<Image> blockWhiteBedHeadWest();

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

        @Nullable Resource<Image> blockWildflowers();

        @Nullable Resource<Image> blockWildflowersStem();

        @Nullable Resource<Image> blockWitherRose();

        @Nullable Resource<Image> blockYellowBedFootEast();

        @Nullable Resource<Image> blockYellowBedFootSouth();

        @Nullable Resource<Image> blockYellowBedFootUp();

        @Nullable Resource<Image> blockYellowBedFootWest();

        @Nullable Resource<Image> blockYellowBedHeadEast();

        @Nullable Resource<Image> blockYellowBedHeadUp();

        @Nullable Resource<Image> blockYellowBedHeadWest();

        @Nullable Resource<Image> blockYellowCandle();

        @Nullable Resource<Image> blockYellowCandleLit();

        @Nullable Resource<Image> blockYellowConcrete();

        @Nullable Resource<Image> blockYellowConcretePowder();

        @Nullable Resource<Image> blockYellowGlazedTerracotta();

        @Nullable Resource<Image> blockYellowPoplarLeaves();

        @Nullable Resource<Image> blockYellowShulkerBox();

        @Nullable Resource<Image> blockYellowStainedGlass();

        @Nullable Resource<Image> blockYellowStainedGlassPaneTop();

        @Nullable Resource<Image> blockYellowTerracotta();

        @Nullable Resource<Image> blockYellowWool();

        @Nullable Resource<Image> colormapDryFoliage();

        @Nullable Resource<Image> colormapFoliage();

        @Nullable Resource<Image> colormapGrass();

        @Nullable Resource<Image> effectDither();

        @Nullable Resource<Image> entityAllayAllay();

        @Nullable Resource<Image> entityArmadilloArmadillo();

        @Nullable Resource<Image> entityArmadilloArmadilloBaby();

        @Nullable Resource<Image> entityArmorstandArmorstand();

        @Nullable Resource<Image> entityAxolotlAxolotlBlue();

        @Nullable Resource<Image> entityAxolotlAxolotlBlueBaby();

        @Nullable Resource<Image> entityAxolotlAxolotlCyan();

        @Nullable Resource<Image> entityAxolotlAxolotlCyanBaby();

        @Nullable Resource<Image> entityAxolotlAxolotlGold();

        @Nullable Resource<Image> entityAxolotlAxolotlGoldBaby();

        @Nullable Resource<Image> entityAxolotlAxolotlLucy();

        @Nullable Resource<Image> entityAxolotlAxolotlLucyBaby();

        @Nullable Resource<Image> entityAxolotlAxolotlWild();

        @Nullable Resource<Image> entityAxolotlAxolotlWildBaby();

        @Nullable Resource<Image> entityBannerBannerBase();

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

        @Nullable Resource<Image> entityBatBat();

        @Nullable Resource<Image> entityBeaconBeaconBeam();

        @Nullable Resource<Image> entityBearPolarbear();

        @Nullable Resource<Image> entityBearPolarbearBaby();

        @Nullable Resource<Image> entityBeeBee();

        @Nullable Resource<Image> entityBeeBeeAngry();

        @Nullable Resource<Image> entityBeeBeeAngryBaby();

        @Nullable Resource<Image> entityBeeBeeAngryNectar();

        @Nullable Resource<Image> entityBeeBeeAngryNectarBaby();

        @Nullable Resource<Image> entityBeeBeeBaby();

        @Nullable Resource<Image> entityBeeBeeNectar();

        @Nullable Resource<Image> entityBeeBeeNectarBaby();

        @Nullable Resource<Image> entityBeeBeeStinger();

        @Nullable Resource<Image> entityBellBellBody();

        @Nullable Resource<Image> entityBlazeBlaze();

        @Nullable Resource<Image> entityBoatAcacia();

        @Nullable Resource<Image> entityBoatBamboo();

        @Nullable Resource<Image> entityBoatBirch();

        @Nullable Resource<Image> entityBoatCherry();

        @Nullable Resource<Image> entityBoatDarkOak();

        @Nullable Resource<Image> entityBoatJungle();

        @Nullable Resource<Image> entityBoatMangrove();

        @Nullable Resource<Image> entityBoatOak();

        @Nullable Resource<Image> entityBoatPaleOak();

        @Nullable Resource<Image> entityBoatPoplar();

        @Nullable Resource<Image> entityBoatSpruce();

        @Nullable Resource<Image> entityBreezeBreeze();

        @Nullable Resource<Image> entityBreezeBreezeEyes();

        @Nullable Resource<Image> entityBreezeBreezeWind();

        @Nullable Resource<Image> entityCamelCamel();

        @Nullable Resource<Image> entityCamelCamelBaby();

        @Nullable Resource<Image> entityCamelCamelHusk();

        @Nullable Resource<Image> entityCatCatAllBlack();

        @Nullable Resource<Image> entityCatCatAllBlackBaby();

        @Nullable Resource<Image> entityCatCatBlack();

        @Nullable Resource<Image> entityCatCatBlackBaby();

        @Nullable Resource<Image> entityCatCatBritishShorthair();

        @Nullable Resource<Image> entityCatCatBritishShorthairBaby();

        @Nullable Resource<Image> entityCatCatCalico();

        @Nullable Resource<Image> entityCatCatCalicoBaby();

        @Nullable Resource<Image> entityCatCatCollar();

        @Nullable Resource<Image> entityCatCatCollarBaby();

        @Nullable Resource<Image> entityCatCatJellie();

        @Nullable Resource<Image> entityCatCatJellieBaby();

        @Nullable Resource<Image> entityCatCatPersian();

        @Nullable Resource<Image> entityCatCatPersianBaby();

        @Nullable Resource<Image> entityCatCatRagdoll();

        @Nullable Resource<Image> entityCatCatRagdollBaby();

        @Nullable Resource<Image> entityCatCatRed();

        @Nullable Resource<Image> entityCatCatRedBaby();

        @Nullable Resource<Image> entityCatCatSiamese();

        @Nullable Resource<Image> entityCatCatSiameseBaby();

        @Nullable Resource<Image> entityCatCatTabby();

        @Nullable Resource<Image> entityCatCatTabbyBaby();

        @Nullable Resource<Image> entityCatCatWhite();

        @Nullable Resource<Image> entityCatCatWhiteBaby();

        @Nullable Resource<Image> entityCatOcelot();

        @Nullable Resource<Image> entityCatOcelotBaby();

        @Nullable Resource<Image> entityChestChristmas();

        @Nullable Resource<Image> entityChestChristmasLeft();

        @Nullable Resource<Image> entityChestChristmasRight();

        @Nullable Resource<Image> entityChestCopper();

        @Nullable Resource<Image> entityChestCopperExposed();

        @Nullable Resource<Image> entityChestCopperExposedLeft();

        @Nullable Resource<Image> entityChestCopperExposedRight();

        @Nullable Resource<Image> entityChestCopperLeft();

        @Nullable Resource<Image> entityChestCopperOxidized();

        @Nullable Resource<Image> entityChestCopperOxidizedLeft();

        @Nullable Resource<Image> entityChestCopperOxidizedRight();

        @Nullable Resource<Image> entityChestCopperRight();

        @Nullable Resource<Image> entityChestCopperWeathered();

        @Nullable Resource<Image> entityChestCopperWeatheredLeft();

        @Nullable Resource<Image> entityChestCopperWeatheredRight();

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

        @Nullable Resource<Image> entityChestBoatPaleOak();

        @Nullable Resource<Image> entityChestBoatPoplar();

        @Nullable Resource<Image> entityChestBoatSpruce();

        @Nullable Resource<Image> entityChickenChickenCold();

        @Nullable Resource<Image> entityChickenChickenColdBaby();

        @Nullable Resource<Image> entityChickenChickenTemperate();

        @Nullable Resource<Image> entityChickenChickenTemperateBaby();

        @Nullable Resource<Image> entityChickenChickenWarm();

        @Nullable Resource<Image> entityChickenChickenWarmBaby();

        @Nullable Resource<Image> entityConduitBase();

        @Nullable Resource<Image> entityConduitBreakParticle();

        @Nullable Resource<Image> entityConduitCage();

        @Nullable Resource<Image> entityConduitClosedEye();

        @Nullable Resource<Image> entityConduitOpenEye();

        @Nullable Resource<Image> entityConduitWind();

        @Nullable Resource<Image> entityConduitWindVertical();

        @Nullable Resource<Image> entityCopperGolemCopperGolem();

        @Nullable Resource<Image> entityCopperGolemCopperGolemExposed();

        @Nullable Resource<Image> entityCopperGolemCopperGolemEyes();

        @Nullable Resource<Image> entityCopperGolemCopperGolemEyesExposed();

        @Nullable Resource<Image> entityCopperGolemCopperGolemEyesOxidized();

        @Nullable Resource<Image> entityCopperGolemCopperGolemEyesWeathered();

        @Nullable Resource<Image> entityCopperGolemCopperGolemOxidized();

        @Nullable Resource<Image> entityCopperGolemCopperGolemWeathered();

        @Nullable Resource<Image> entityCowCowCold();

        @Nullable Resource<Image> entityCowCowColdBaby();

        @Nullable Resource<Image> entityCowCowTemperate();

        @Nullable Resource<Image> entityCowCowTemperateBaby();

        @Nullable Resource<Image> entityCowCowWarm();

        @Nullable Resource<Image> entityCowCowWarmBaby();

        @Nullable Resource<Image> entityCowMooshroomBrown();

        @Nullable Resource<Image> entityCowMooshroomBrownBaby();

        @Nullable Resource<Image> entityCowMooshroomRed();

        @Nullable Resource<Image> entityCowMooshroomRedBaby();

        @Nullable Resource<Image> entityCreakingCreaking();

        @Nullable Resource<Image> entityCreakingCreakingEyes();

        @Nullable Resource<Image> entityCreeperCreeper();

        @Nullable Resource<Image> entityCreeperCreeperArmor();

        @Nullable Resource<Image> entityCushionBlackCushion();

        @Nullable Resource<Image> entityCushionBlueCushion();

        @Nullable Resource<Image> entityCushionBrownCushion();

        @Nullable Resource<Image> entityCushionCyanCushion();

        @Nullable Resource<Image> entityCushionGrayCushion();

        @Nullable Resource<Image> entityCushionGreenCushion();

        @Nullable Resource<Image> entityCushionLightBlueCushion();

        @Nullable Resource<Image> entityCushionLightGrayCushion();

        @Nullable Resource<Image> entityCushionLimeCushion();

        @Nullable Resource<Image> entityCushionMagentaCushion();

        @Nullable Resource<Image> entityCushionOrangeCushion();

        @Nullable Resource<Image> entityCushionPinkCushion();

        @Nullable Resource<Image> entityCushionPurpleCushion();

        @Nullable Resource<Image> entityCushionRedCushion();

        @Nullable Resource<Image> entityCushionWhiteCushion();

        @Nullable Resource<Image> entityCushionYellowCushion();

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

        @Nullable Resource<Image> entityDolphinDolphin();

        @Nullable Resource<Image> entityDolphinDolphinBaby();

        @Nullable Resource<Image> entityEnchantmentEnchantingTableBook();

        @Nullable Resource<Image> entityEndCrystalEndCrystal();

        @Nullable Resource<Image> entityEndCrystalEndCrystalBeam();

        @Nullable Resource<Image> entityEndPortalEndGatewayBeam();

        @Nullable Resource<Image> entityEndPortalEndPortal();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEnderdragonDragonFireball();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityEndermiteEndermite();

        @Nullable Resource<Image> entityEquipmentCamelHuskSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentCamelSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentDonkeySaddleSaddle();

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

        @Nullable Resource<Image> entityEquipmentHorseBodyCopper();

        @Nullable Resource<Image> entityEquipmentHorseBodyDiamond();

        @Nullable Resource<Image> entityEquipmentHorseBodyGold();

        @Nullable Resource<Image> entityEquipmentHorseBodyIron();

        @Nullable Resource<Image> entityEquipmentHorseBodyLeather();

        @Nullable Resource<Image> entityEquipmentHorseBodyLeatherOverlay();

        @Nullable Resource<Image> entityEquipmentHorseBodyNetherite();

        @Nullable Resource<Image> entityEquipmentHorseSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentHumanoidChainmail();

        @Nullable Resource<Image> entityEquipmentHumanoidCopper();

        @Nullable Resource<Image> entityEquipmentHumanoidDiamond();

        @Nullable Resource<Image> entityEquipmentHumanoidGold();

        @Nullable Resource<Image> entityEquipmentHumanoidIron();

        @Nullable Resource<Image> entityEquipmentHumanoidLeather();

        @Nullable Resource<Image> entityEquipmentHumanoidLeatherOverlay();

        @Nullable Resource<Image> entityEquipmentHumanoidNetherite();

        @Nullable Resource<Image> entityEquipmentHumanoidTurtleScute();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyChainmail();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyCopper();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyDiamond();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyGold();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyIron();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyLeather();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyLeatherOverlay();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyNetherite();

        @Nullable Resource<Image> entityEquipmentHumanoidBabyTurtleScute();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsChainmail();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsCopper();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsDiamond();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsGold();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsIron();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsLeather();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsLeatherOverlay();

        @Nullable Resource<Image> entityEquipmentHumanoidLeggingsNetherite();

        @Nullable Resource<Image> entityEquipmentLlamaBodyBlack();

        @Nullable Resource<Image> entityEquipmentLlamaBodyBlue();

        @Nullable Resource<Image> entityEquipmentLlamaBodyBrown();

        @Nullable Resource<Image> entityEquipmentLlamaBodyCyan();

        @Nullable Resource<Image> entityEquipmentLlamaBodyGray();

        @Nullable Resource<Image> entityEquipmentLlamaBodyGreen();

        @Nullable Resource<Image> entityEquipmentLlamaBodyLightBlue();

        @Nullable Resource<Image> entityEquipmentLlamaBodyLightGray();

        @Nullable Resource<Image> entityEquipmentLlamaBodyLime();

        @Nullable Resource<Image> entityEquipmentLlamaBodyMagenta();

        @Nullable Resource<Image> entityEquipmentLlamaBodyOrange();

        @Nullable Resource<Image> entityEquipmentLlamaBodyPink();

        @Nullable Resource<Image> entityEquipmentLlamaBodyPurple();

        @Nullable Resource<Image> entityEquipmentLlamaBodyRed();

        @Nullable Resource<Image> entityEquipmentLlamaBodyTraderLlama();

        @Nullable Resource<Image> entityEquipmentLlamaBodyTraderLlamaBaby();

        @Nullable Resource<Image> entityEquipmentLlamaBodyWhite();

        @Nullable Resource<Image> entityEquipmentLlamaBodyYellow();

        @Nullable Resource<Image> entityEquipmentMuleSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentNautilusBodyCopper();

        @Nullable Resource<Image> entityEquipmentNautilusBodyDiamond();

        @Nullable Resource<Image> entityEquipmentNautilusBodyGold();

        @Nullable Resource<Image> entityEquipmentNautilusBodyIron();

        @Nullable Resource<Image> entityEquipmentNautilusBodyNetherite();

        @Nullable Resource<Image> entityEquipmentNautilusSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentPigSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentSkeletonHorseSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentStriderSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentWingsElytra();

        @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScute();

        @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScuteOverlay();

        @Nullable Resource<Image> entityEquipmentZombieHorseSaddleSaddle();

        @Nullable Resource<Image> entityExperienceExperienceOrb();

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

        @Nullable Resource<Image> entityFishingFishingHook();

        @Nullable Resource<Image> entityFoxFox();

        @Nullable Resource<Image> entityFoxFoxBaby();

        @Nullable Resource<Image> entityFoxFoxSleep();

        @Nullable Resource<Image> entityFoxFoxSleepBaby();

        @Nullable Resource<Image> entityFoxFoxSnow();

        @Nullable Resource<Image> entityFoxFoxSnowBaby();

        @Nullable Resource<Image> entityFoxFoxSnowSleep();

        @Nullable Resource<Image> entityFoxFoxSnowSleepBaby();

        @Nullable Resource<Image> entityFrogFrogCold();

        @Nullable Resource<Image> entityFrogFrogTemperate();

        @Nullable Resource<Image> entityFrogFrogWarm();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGhastHappyGhast();

        @Nullable Resource<Image> entityGhastHappyGhastBaby();

        @Nullable Resource<Image> entityGhastHappyGhastRopes();

        @Nullable Resource<Image> entityGoatGoat();

        @Nullable Resource<Image> entityGoatGoatBaby();

        @Nullable Resource<Image> entityGuardianGuardian();

        @Nullable Resource<Image> entityGuardianGuardianBeam();

        @Nullable Resource<Image> entityGuardianGuardianElder();

        @Nullable Resource<Image> entityHoglinHoglin();

        @Nullable Resource<Image> entityHoglinHoglinBaby();

        @Nullable Resource<Image> entityHoglinZoglin();

        @Nullable Resource<Image> entityHoglinZoglinBaby();

        @Nullable Resource<Image> entityHorseDonkey();

        @Nullable Resource<Image> entityHorseDonkeyBaby();

        @Nullable Resource<Image> entityHorseHorseBlack();

        @Nullable Resource<Image> entityHorseHorseBlackBaby();

        @Nullable Resource<Image> entityHorseHorseBrown();

        @Nullable Resource<Image> entityHorseHorseBrownBaby();

        @Nullable Resource<Image> entityHorseHorseChestnut();

        @Nullable Resource<Image> entityHorseHorseChestnutBaby();

        @Nullable Resource<Image> entityHorseHorseCreamy();

        @Nullable Resource<Image> entityHorseHorseCreamyBaby();

        @Nullable Resource<Image> entityHorseHorseDarkbrown();

        @Nullable Resource<Image> entityHorseHorseDarkbrownBaby();

        @Nullable Resource<Image> entityHorseHorseGray();

        @Nullable Resource<Image> entityHorseHorseGrayBaby();

        @Nullable Resource<Image> entityHorseHorseMarkingsBlackdots();

        @Nullable Resource<Image> entityHorseHorseMarkingsBlackdotsBaby();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhite();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhiteBaby();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitedots();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitedotsBaby();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitefield();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitefieldBaby();

        @Nullable Resource<Image> entityHorseHorseSkeleton();

        @Nullable Resource<Image> entityHorseHorseSkeletonBaby();

        @Nullable Resource<Image> entityHorseHorseWhite();

        @Nullable Resource<Image> entityHorseHorseWhiteBaby();

        @Nullable Resource<Image> entityHorseHorseZombie();

        @Nullable Resource<Image> entityHorseHorseZombieBaby();

        @Nullable Resource<Image> entityHorseMule();

        @Nullable Resource<Image> entityHorseMuleBaby();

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

        @Nullable Resource<Image> entityLeadKnotLeadKnot();

        @Nullable Resource<Image> entityLlamaLlamaBrown();

        @Nullable Resource<Image> entityLlamaLlamaBrownBaby();

        @Nullable Resource<Image> entityLlamaLlamaCreamy();

        @Nullable Resource<Image> entityLlamaLlamaCreamyBaby();

        @Nullable Resource<Image> entityLlamaLlamaGray();

        @Nullable Resource<Image> entityLlamaLlamaGrayBaby();

        @Nullable Resource<Image> entityLlamaLlamaSpit();

        @Nullable Resource<Image> entityLlamaLlamaWhite();

        @Nullable Resource<Image> entityLlamaLlamaWhiteBaby();

        @Nullable Resource<Image> entityMinecartMinecart();

        @Nullable Resource<Image> entityNautilusNautilus();

        @Nullable Resource<Image> entityNautilusNautilusBaby();

        @Nullable Resource<Image> entityNautilusZombieNautilus();

        @Nullable Resource<Image> entityNautilusZombieNautilusCoral();

        @Nullable Resource<Image> entityPandaAggressivePandaBaby();

        @Nullable Resource<Image> entityPandaBrownPandaBaby();

        @Nullable Resource<Image> entityPandaLazyPandaBaby();

        @Nullable Resource<Image> entityPandaPanda();

        @Nullable Resource<Image> entityPandaPandaAggressive();

        @Nullable Resource<Image> entityPandaPandaBaby();

        @Nullable Resource<Image> entityPandaPandaBrown();

        @Nullable Resource<Image> entityPandaPandaLazy();

        @Nullable Resource<Image> entityPandaPandaPlayful();

        @Nullable Resource<Image> entityPandaPandaWeak();

        @Nullable Resource<Image> entityPandaPandaWorried();

        @Nullable Resource<Image> entityPandaPlayfulPandaBaby();

        @Nullable Resource<Image> entityPandaWeakPandaBaby();

        @Nullable Resource<Image> entityPandaWorriedPandaBaby();

        @Nullable Resource<Image> entityParrotParrotBlue();

        @Nullable Resource<Image> entityParrotParrotGreen();

        @Nullable Resource<Image> entityParrotParrotGrey();

        @Nullable Resource<Image> entityParrotParrotRedBlue();

        @Nullable Resource<Image> entityParrotParrotYellowBlue();

        @Nullable Resource<Image> entityPhantomPhantom();

        @Nullable Resource<Image> entityPhantomPhantomEyes();

        @Nullable Resource<Image> entityPigPigCold();

        @Nullable Resource<Image> entityPigPigColdBaby();

        @Nullable Resource<Image> entityPigPigTemperate();

        @Nullable Resource<Image> entityPigPigTemperateBaby();

        @Nullable Resource<Image> entityPigPigWarm();

        @Nullable Resource<Image> entityPigPigWarmBaby();

        @Nullable Resource<Image> entityPiglinPiglin();

        @Nullable Resource<Image> entityPiglinPiglinBaby();

        @Nullable Resource<Image> entityPiglinPiglinBrute();

        @Nullable Resource<Image> entityPiglinZombifiedPiglin();

        @Nullable Resource<Image> entityPiglinZombifiedPiglinBaby();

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

        @Nullable Resource<Image> entityProjectilesArrowSpectral();

        @Nullable Resource<Image> entityProjectilesArrowTipped();

        @Nullable Resource<Image> entityProjectilesWindCharge();

        @Nullable Resource<Image> entityRabbitRabbitBlack();

        @Nullable Resource<Image> entityRabbitRabbitBlackBaby();

        @Nullable Resource<Image> entityRabbitRabbitBrown();

        @Nullable Resource<Image> entityRabbitRabbitBrownBaby();

        @Nullable Resource<Image> entityRabbitRabbitCaerbannog();

        @Nullable Resource<Image> entityRabbitRabbitCaerbannogBaby();

        @Nullable Resource<Image> entityRabbitRabbitGold();

        @Nullable Resource<Image> entityRabbitRabbitGoldBaby();

        @Nullable Resource<Image> entityRabbitRabbitSalt();

        @Nullable Resource<Image> entityRabbitRabbitSaltBaby();

        @Nullable Resource<Image> entityRabbitRabbitToast();

        @Nullable Resource<Image> entityRabbitRabbitToastBaby();

        @Nullable Resource<Image> entityRabbitRabbitWhite();

        @Nullable Resource<Image> entityRabbitRabbitWhiteBaby();

        @Nullable Resource<Image> entityRabbitRabbitWhiteSplotched();

        @Nullable Resource<Image> entityRabbitRabbitWhiteSplotchedBaby();

        @Nullable Resource<Image> entitySheepSheep();

        @Nullable Resource<Image> entitySheepSheepBaby();

        @Nullable Resource<Image> entitySheepSheepWool();

        @Nullable Resource<Image> entitySheepSheepWoolBaby();

        @Nullable Resource<Image> entitySheepSheepWoolUndercoat();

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

        @Nullable Resource<Image> entityShieldShieldBase();

        @Nullable Resource<Image> entityShieldShieldBaseNopattern();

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

        @Nullable Resource<Image> entitySilverfishSilverfish();

        @Nullable Resource<Image> entitySkeletonBogged();

        @Nullable Resource<Image> entitySkeletonBoggedOverlay();

        @Nullable Resource<Image> entitySkeletonParched();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonStray();

        @Nullable Resource<Image> entitySkeletonStrayOverlay();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnifferSniffer();

        @Nullable Resource<Image> entitySnifferSnifflet();

        @Nullable Resource<Image> entitySnowGolemSnowGolem();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderSpiderEyes();

        @Nullable Resource<Image> entitySquidGlowSquid();

        @Nullable Resource<Image> entitySquidGlowSquidBaby();

        @Nullable Resource<Image> entitySquidSquid();

        @Nullable Resource<Image> entitySquidSquidBaby();

        @Nullable Resource<Image> entityStriderStrider();

        @Nullable Resource<Image> entityStriderStriderBaby();

        @Nullable Resource<Image> entityStriderStriderCold();

        @Nullable Resource<Image> entityStriderStriderColdBaby();

        @Nullable Resource<Image> entitySulfurCubeSulfurCubeInner();

        @Nullable Resource<Image> entitySulfurCubeSulfurCubeInnerSmall();

        @Nullable Resource<Image> entitySulfurCubeSulfurCubeOuter();

        @Nullable Resource<Image> entitySulfurCubeSulfurCubeOuterSmall();

        @Nullable Resource<Image> entityTadpoleTadpole();

        @Nullable Resource<Image> entityTridentTrident();

        @Nullable Resource<Image> entityTridentTridentRiptide();

        @Nullable Resource<Image> entityTurtleTurtle();

        @Nullable Resource<Image> entityTurtleTurtleBaby();

        @Nullable Resource<Image> entityVillagerBabyDesert();

        @Nullable Resource<Image> entityVillagerBabyJungle();

        @Nullable Resource<Image> entityVillagerBabyPlains();

        @Nullable Resource<Image> entityVillagerBabySavanna();

        @Nullable Resource<Image> entityVillagerBabySnow();

        @Nullable Resource<Image> entityVillagerBabySwamp();

        @Nullable Resource<Image> entityVillagerBabyTaiga();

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

        @Nullable Resource<Image> entityVillagerVillagerBaby();

        @Nullable Resource<Image> entityWanderingTraderWanderingTrader();

        @Nullable Resource<Image> entityWardenWarden();

        @Nullable Resource<Image> entityWardenWardenBioluminescentLayer();

        @Nullable Resource<Image> entityWardenWardenHeart();

        @Nullable Resource<Image> entityWardenWardenPulsatingSpots1();

        @Nullable Resource<Image> entityWardenWardenPulsatingSpots2();

        @Nullable Resource<Image> entityWitchWitch();

        @Nullable Resource<Image> entityWitherWither();

        @Nullable Resource<Image> entityWitherWitherArmor();

        @Nullable Resource<Image> entityWitherWitherInvulnerable();

        @Nullable Resource<Image> entityWolfWolf();

        @Nullable Resource<Image> entityWolfWolfAngry();

        @Nullable Resource<Image> entityWolfWolfAngryBaby();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> entityWolfWolfAshen();

        @Nullable Resource<Image> entityWolfWolfAshenAngry();

        @Nullable Resource<Image> entityWolfWolfAshenAngryBaby();

        @Nullable Resource<Image> entityWolfWolfAshenBaby();

        @Nullable Resource<Image> entityWolfWolfAshenTame();

        @Nullable Resource<Image> entityWolfWolfAshenTameBaby();

        @Nullable Resource<Image> entityWolfWolfBaby();

        @Nullable Resource<Image> entityWolfWolfBlack();

        @Nullable Resource<Image> entityWolfWolfBlackAngry();

        @Nullable Resource<Image> entityWolfWolfBlackAngryBaby();

        @Nullable Resource<Image> entityWolfWolfBlackBaby();

        @Nullable Resource<Image> entityWolfWolfBlackTame();

        @Nullable Resource<Image> entityWolfWolfBlackTameBaby();

        @Nullable Resource<Image> entityWolfWolfChestnut();

        @Nullable Resource<Image> entityWolfWolfChestnutAngry();

        @Nullable Resource<Image> entityWolfWolfChestnutAngryBaby();

        @Nullable Resource<Image> entityWolfWolfChestnutBaby();

        @Nullable Resource<Image> entityWolfWolfChestnutTame();

        @Nullable Resource<Image> entityWolfWolfChestnutTameBaby();

        @Nullable Resource<Image> entityWolfWolfCollar();

        @Nullable Resource<Image> entityWolfWolfCollarBaby();

        @Nullable Resource<Image> entityWolfWolfRusty();

        @Nullable Resource<Image> entityWolfWolfRustyAngry();

        @Nullable Resource<Image> entityWolfWolfRustyAngryBaby();

        @Nullable Resource<Image> entityWolfWolfRustyBaby();

        @Nullable Resource<Image> entityWolfWolfRustyTame();

        @Nullable Resource<Image> entityWolfWolfRustyTameBaby();

        @Nullable Resource<Image> entityWolfWolfSnowy();

        @Nullable Resource<Image> entityWolfWolfSnowyAngry();

        @Nullable Resource<Image> entityWolfWolfSnowyAngryBaby();

        @Nullable Resource<Image> entityWolfWolfSnowyBaby();

        @Nullable Resource<Image> entityWolfWolfSnowyTame();

        @Nullable Resource<Image> entityWolfWolfSnowyTameBaby();

        @Nullable Resource<Image> entityWolfWolfSpotted();

        @Nullable Resource<Image> entityWolfWolfSpottedAngry();

        @Nullable Resource<Image> entityWolfWolfSpottedAngryBaby();

        @Nullable Resource<Image> entityWolfWolfSpottedBaby();

        @Nullable Resource<Image> entityWolfWolfSpottedTame();

        @Nullable Resource<Image> entityWolfWolfSpottedTameBaby();

        @Nullable Resource<Image> entityWolfWolfStriped();

        @Nullable Resource<Image> entityWolfWolfStripedAngry();

        @Nullable Resource<Image> entityWolfWolfStripedAngryBaby();

        @Nullable Resource<Image> entityWolfWolfStripedBaby();

        @Nullable Resource<Image> entityWolfWolfStripedTame();

        @Nullable Resource<Image> entityWolfWolfStripedTameBaby();

        @Nullable Resource<Image> entityWolfWolfTame();

        @Nullable Resource<Image> entityWolfWolfTameBaby();

        @Nullable Resource<Image> entityWolfWolfWoods();

        @Nullable Resource<Image> entityWolfWolfWoodsAngry();

        @Nullable Resource<Image> entityWolfWolfWoodsAngryBaby();

        @Nullable Resource<Image> entityWolfWolfWoodsBaby();

        @Nullable Resource<Image> entityWolfWolfWoodsTame();

        @Nullable Resource<Image> entityWolfWolfWoodsTameBaby();

        @Nullable Resource<Image> entityZombieDrowned();

        @Nullable Resource<Image> entityZombieDrownedBaby();

        @Nullable Resource<Image> entityZombieDrownedOuterLayer();

        @Nullable Resource<Image> entityZombieDrownedOuterLayerBaby();

        @Nullable Resource<Image> entityZombieFrostbite();

        @Nullable Resource<Image> entityZombieFrostbiteBaby();

        @Nullable Resource<Image> entityZombieFrostbiteOuterLayer();

        @Nullable Resource<Image> entityZombieHusk();

        @Nullable Resource<Image> entityZombieHuskBaby();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieBaby();

        @Nullable Resource<Image> entityZombieVillagerBabyDesert();

        @Nullable Resource<Image> entityZombieVillagerBabyJungle();

        @Nullable Resource<Image> entityZombieVillagerBabyPlains();

        @Nullable Resource<Image> entityZombieVillagerBabySavanna();

        @Nullable Resource<Image> entityZombieVillagerBabySnow();

        @Nullable Resource<Image> entityZombieVillagerBabySwamp();

        @Nullable Resource<Image> entityZombieVillagerBabyTaiga();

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

        @Nullable Resource<Image> entityZombieVillagerZombieVillagerBaby();

        @Nullable Resource<Image> environmentCelestialEndFlash();

        @Nullable Resource<Image> environmentCelestialMoonFirstQuarter();

        @Nullable Resource<Image> environmentCelestialMoonFullMoon();

        @Nullable Resource<Image> environmentCelestialMoonNewMoon();

        @Nullable Resource<Image> environmentCelestialMoonThirdQuarter();

        @Nullable Resource<Image> environmentCelestialMoonWaningCrescent();

        @Nullable Resource<Image> environmentCelestialMoonWaningGibbous();

        @Nullable Resource<Image> environmentCelestialMoonWaxingCrescent();

        @Nullable Resource<Image> environmentCelestialMoonWaxingGibbous();

        @Nullable Resource<Image> environmentCelestialSun();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentEndSky();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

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

        @Nullable Resource<Image> guiContainerNautilus();

        @Nullable Resource<Image> guiContainerShulkerBox();

        @Nullable Resource<Image> guiContainerSmithing();

        @Nullable Resource<Image> guiContainerSmoker();

        @Nullable Resource<Image> guiContainerStonecutter();

        @Nullable Resource<Image> guiContainerVillager();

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

        @Nullable Resource<Image> guiHangingSignsPaleOak();

        @Nullable Resource<Image> guiHangingSignsPoplar();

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

        @Nullable Resource<Image> guiRealmsFriends();

        @Nullable Resource<Image> guiRealmsInspiration();

        @Nullable Resource<Image> guiRealmsMinigames();

        @Nullable Resource<Image> guiRealmsNewWorld();

        @Nullable Resource<Image> guiRealmsNoRealms();

        @Nullable Resource<Image> guiRealmsPrivateServer();

        @Nullable Resource<Image> guiRealmsSnapshotRealms();

        @Nullable Resource<Image> guiRealmsSurvivalSpawn();

        @Nullable Resource<Image> guiRealmsUpload();

        @Nullable Resource<Image> guiRecipeBook();

        @Nullable Resource<Image> guiSignsAcacia();

        @Nullable Resource<Image> guiSignsBamboo();

        @Nullable Resource<Image> guiSignsBirch();

        @Nullable Resource<Image> guiSignsCherry();

        @Nullable Resource<Image> guiSignsCrimson();

        @Nullable Resource<Image> guiSignsDarkOak();

        @Nullable Resource<Image> guiSignsJungle();

        @Nullable Resource<Image> guiSignsMangrove();

        @Nullable Resource<Image> guiSignsOak();

        @Nullable Resource<Image> guiSignsPaleOak();

        @Nullable Resource<Image> guiSignsPoplar();

        @Nullable Resource<Image> guiSignsSpruce();

        @Nullable Resource<Image> guiSignsWarped();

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

        @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarBorder();

        @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarFill();

        @Nullable Resource<Image> guiSpritesContainerBundleBundleProgressbarFull();

        @Nullable Resource<Image> guiSpritesContainerBundleSlotBackground();

        @Nullable Resource<Image> guiSpritesContainerBundleSlotHighlightBack();

        @Nullable Resource<Image> guiSpritesContainerBundleSlotHighlightFront();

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

        @Nullable Resource<Image> guiSpritesContainerHorseChestSlots();

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackground();

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundAmbient();

        @Nullable Resource<Image> guiSpritesContainerLoomError();

        @Nullable Resource<Image> guiSpritesContainerLoomPattern();

        @Nullable Resource<Image> guiSpritesContainerLoomPatternHighlighted();

        @Nullable Resource<Image> guiSpritesContainerLoomPatternSelected();

        @Nullable Resource<Image> guiSpritesContainerLoomScroller();

        @Nullable Resource<Image> guiSpritesContainerLoomScrollerDisabled();

        @Nullable Resource<Image> guiSpritesContainerSlot();

        @Nullable Resource<Image> guiSpritesContainerSlotAmethystShard();

        @Nullable Resource<Image> guiSpritesContainerSlotAxe();

        @Nullable Resource<Image> guiSpritesContainerSlotBanner();

        @Nullable Resource<Image> guiSpritesContainerSlotBannerPattern();

        @Nullable Resource<Image> guiSpritesContainerSlotBoots();

        @Nullable Resource<Image> guiSpritesContainerSlotBrewingFuel();

        @Nullable Resource<Image> guiSpritesContainerSlotChestplate();

        @Nullable Resource<Image> guiSpritesContainerSlotDiamond();

        @Nullable Resource<Image> guiSpritesContainerSlotDye();

        @Nullable Resource<Image> guiSpritesContainerSlotEmerald();

        @Nullable Resource<Image> guiSpritesContainerSlotHelmet();

        @Nullable Resource<Image> guiSpritesContainerSlotHoe();

        @Nullable Resource<Image> guiSpritesContainerSlotHorseArmor();

        @Nullable Resource<Image> guiSpritesContainerSlotIngot();

        @Nullable Resource<Image> guiSpritesContainerSlotLapisLazuli();

        @Nullable Resource<Image> guiSpritesContainerSlotLeggings();

        @Nullable Resource<Image> guiSpritesContainerSlotLlamaArmor();

        @Nullable Resource<Image> guiSpritesContainerSlotNautilusArmor();

        @Nullable Resource<Image> guiSpritesContainerSlotNautilusArmorInventory();

        @Nullable Resource<Image> guiSpritesContainerSlotPickaxe();

        @Nullable Resource<Image> guiSpritesContainerSlotPotion();

        @Nullable Resource<Image> guiSpritesContainerSlotQuartz();

        @Nullable Resource<Image> guiSpritesContainerSlotRedstoneDust();

        @Nullable Resource<Image> guiSpritesContainerSlotSaddle();

        @Nullable Resource<Image> guiSpritesContainerSlotShield();

        @Nullable Resource<Image> guiSpritesContainerSlotShovel();

        @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateNetheriteUpgrade();

        @Nullable Resource<Image> guiSpritesContainerSlotSpear();

        @Nullable Resource<Image> guiSpritesContainerSlotSword();

        @Nullable Resource<Image> guiSpritesContainerSlotHighlightBack();

        @Nullable Resource<Image> guiSpritesContainerSlotHighlightFront();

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

        @Nullable Resource<Image> guiSpritesDialogWarningButton();

        @Nullable Resource<Image> guiSpritesDialogWarningButtonDisabled();

        @Nullable Resource<Image> guiSpritesDialogWarningButtonHighlighted();

        @Nullable Resource<Image> guiSpritesFriendsAccept();

        @Nullable Resource<Image> guiSpritesFriendsAcceptHighlighted();

        @Nullable Resource<Image> guiSpritesFriendsBackground();

        @Nullable Resource<Image> guiSpritesFriendsBackgroundDark();

        @Nullable Resource<Image> guiSpritesFriendsBackgroundLight();

        @Nullable Resource<Image> guiSpritesFriendsCancel();

        @Nullable Resource<Image> guiSpritesFriendsFriends();

        @Nullable Resource<Image> guiSpritesFriendsIllustrations00();

        @Nullable Resource<Image> guiSpritesFriendsListSeparatorTop();

        @Nullable Resource<Image> guiSpritesFriendsPresenceAll();

        @Nullable Resource<Image> guiSpritesFriendsPresenceLimited();

        @Nullable Resource<Image> guiSpritesFriendsPresenceNone();

        @Nullable Resource<Image> guiSpritesFriendsProfile();

        @Nullable Resource<Image> guiSpritesFriendsProfileHighlighted();

        @Nullable Resource<Image> guiSpritesFriendsReject();

        @Nullable Resource<Image> guiSpritesFriendsRejectHighlighted();

        @Nullable Resource<Image> guiSpritesFriendsSendRequest();

        @Nullable Resource<Image> guiSpritesFriendsSortAlphabetical();

        @Nullable Resource<Image> guiSpritesFriendsSortPresence();

        @Nullable Resource<Image> guiSpritesFriendsTab();

        @Nullable Resource<Image> guiSpritesFriendsTabFocused();

        @Nullable Resource<Image> guiSpritesFriendsTabHighlighted();

        @Nullable Resource<Image> guiSpritesFriendsTabSelected();

        @Nullable Resource<Image> guiSpritesFriendsToastBackground();

        @Nullable Resource<Image> guiSpritesGamemodeSwitcherSelection();

        @Nullable Resource<Image> guiSpritesGamemodeSwitcherSlot();

        @Nullable Resource<Image> guiSpritesHudAir();

        @Nullable Resource<Image> guiSpritesHudAirBursting();

        @Nullable Resource<Image> guiSpritesHudAirEmpty();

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

        @Nullable Resource<Image> guiSpritesHudLocatorBarArrowDown();

        @Nullable Resource<Image> guiSpritesHudLocatorBarArrowUp();

        @Nullable Resource<Image> guiSpritesHudLocatorBarBackground();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotBowtie();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault0();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault1();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault2();

        @Nullable Resource<Image> guiSpritesHudLocatorBarDotDefault3();

        @Nullable Resource<Image> guiSpritesIconAccessibility();

        @Nullable Resource<Image> guiSpritesIconChatModified();

        @Nullable Resource<Image> guiSpritesIconCheckmark();

        @Nullable Resource<Image> guiSpritesIconDraftReport();

        @Nullable Resource<Image> guiSpritesIconInfo();

        @Nullable Resource<Image> guiSpritesIconInvite();

        @Nullable Resource<Image> guiSpritesIconLanguage();

        @Nullable Resource<Image> guiSpritesIconLink();

        @Nullable Resource<Image> guiSpritesIconLinkHighlighted();

        @Nullable Resource<Image> guiSpritesIconMusicNotes();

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

        @Nullable Resource<Image> guiSpritesPauseMenuBug();

        @Nullable Resource<Image> guiSpritesPauseMenuFeedback();

        @Nullable Resource<Image> guiSpritesPauseMenuOtherPlayers();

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

        @Nullable Resource<Image> guiSpritesRecipeBookSlotHighlightBack();

        @Nullable Resource<Image> guiSpritesRecipeBookSlotHighlightFront();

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

        @Nullable Resource<Image> guiSpritesToastNowPlaying();

        @Nullable Resource<Image> guiSpritesToastRecipe();

        @Nullable Resource<Image> guiSpritesToastRecipeBook();

        @Nullable Resource<Image> guiSpritesToastRightClick();

        @Nullable Resource<Image> guiSpritesToastSystem();

        @Nullable Resource<Image> guiSpritesToastTree();

        @Nullable Resource<Image> guiSpritesToastTutorial();

        @Nullable Resource<Image> guiSpritesToastWoodenPlanks();

        @Nullable Resource<Image> guiSpritesTooltipBackground();

        @Nullable Resource<Image> guiSpritesTooltipFrame();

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

        @Nullable Resource<Image> guiSpritesWidgetLoading();

        @Nullable Resource<Image> guiSpritesWidgetLockedButton();

        @Nullable Resource<Image> guiSpritesWidgetLockedButtonDisabled();

        @Nullable Resource<Image> guiSpritesWidgetLockedButtonHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetPageBackward();

        @Nullable Resource<Image> guiSpritesWidgetPageBackwardHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetPageForward();

        @Nullable Resource<Image> guiSpritesWidgetPageForwardHighlighted();

        @Nullable Resource<Image> guiSpritesWidgetPreedit();

        @Nullable Resource<Image> guiSpritesWidgetRealmsButton();

        @Nullable Resource<Image> guiSpritesWidgetRealmsButtonDisabled();

        @Nullable Resource<Image> guiSpritesWidgetRealmsButtonHighlighted();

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

        @Nullable Resource<Image> itemAbandonedCampMap();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemAcaciaChestBoat();

        @Nullable Resource<Image> itemAcaciaDoor();

        @Nullable Resource<Image> itemAcaciaHangingSign();

        @Nullable Resource<Image> itemAcaciaSign();

        @Nullable Resource<Image> itemAllaySpawnEgg();

        @Nullable Resource<Image> itemAmethystShard();

        @Nullable Resource<Image> itemAnglerPotterySherd();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemArcherPotterySherd();

        @Nullable Resource<Image> itemArmadilloScute();

        @Nullable Resource<Image> itemArmadilloSpawnEgg();

        @Nullable Resource<Image> itemArmorStand();

        @Nullable Resource<Image> itemArmsUpPotterySherd();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemAxolotlBucket();

        @Nullable Resource<Image> itemAxolotlSpawnEgg();

        @Nullable Resource<Image> itemBakedPotato();

        @Nullable Resource<Image> itemBamboo();

        @Nullable Resource<Image> itemBambooChestRaft();

        @Nullable Resource<Image> itemBambooDoor();

        @Nullable Resource<Image> itemBambooHangingSign();

        @Nullable Resource<Image> itemBambooRaft();

        @Nullable Resource<Image> itemBambooSign();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBatSpawnEgg();

        @Nullable Resource<Image> itemBeeSpawnEgg();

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

        @Nullable Resource<Image> itemBlackBundle();

        @Nullable Resource<Image> itemBlackBundleOpenBack();

        @Nullable Resource<Image> itemBlackBundleOpenFront();

        @Nullable Resource<Image> itemBlackCandle();

        @Nullable Resource<Image> itemBlackCushion();

        @Nullable Resource<Image> itemBlackDye();

        @Nullable Resource<Image> itemBlackHarness();

        @Nullable Resource<Image> itemBladePotterySherd();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBlazeSpawnEgg();

        @Nullable Resource<Image> itemBlueBundle();

        @Nullable Resource<Image> itemBlueBundleOpenBack();

        @Nullable Resource<Image> itemBlueBundleOpenFront();

        @Nullable Resource<Image> itemBlueCandle();

        @Nullable Resource<Image> itemBlueCushion();

        @Nullable Resource<Image> itemBlueDye();

        @Nullable Resource<Image> itemBlueEgg();

        @Nullable Resource<Image> itemBlueHarness();

        @Nullable Resource<Image> itemBoggedSpawnEgg();

        @Nullable Resource<Image> itemBoltArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemBone();

        @Nullable Resource<Image> itemBoneMeal();

        @Nullable Resource<Image> itemBook();

        @Nullable Resource<Image> itemBordureIndentedBannerPattern();

        @Nullable Resource<Image> itemBow();

        @Nullable Resource<Image> itemBowPulling0();

        @Nullable Resource<Image> itemBowPulling1();

        @Nullable Resource<Image> itemBowPulling2();

        @Nullable Resource<Image> itemBowl();

        @Nullable Resource<Image> itemBread();

        @Nullable Resource<Image> itemBreezeRod();

        @Nullable Resource<Image> itemBreezeSpawnEgg();

        @Nullable Resource<Image> itemBrewerPotterySherd();

        @Nullable Resource<Image> itemBrewingStand();

        @Nullable Resource<Image> itemBrick();

        @Nullable Resource<Image> itemBrownBundle();

        @Nullable Resource<Image> itemBrownBundleOpenBack();

        @Nullable Resource<Image> itemBrownBundleOpenFront();

        @Nullable Resource<Image> itemBrownCandle();

        @Nullable Resource<Image> itemBrownCushion();

        @Nullable Resource<Image> itemBrownDye();

        @Nullable Resource<Image> itemBrownEgg();

        @Nullable Resource<Image> itemBrownHarness();

        @Nullable Resource<Image> itemBrush();

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemBundle();

        @Nullable Resource<Image> itemBundleOpenBack();

        @Nullable Resource<Image> itemBundleOpenFront();

        @Nullable Resource<Image> itemBuriedAncientCityMap();

        @Nullable Resource<Image> itemBuriedMineshaftMap();

        @Nullable Resource<Image> itemBuriedTreasureMap();

        @Nullable Resource<Image> itemBuriedTrialChambersMap();

        @Nullable Resource<Image> itemBurnPotterySherd();

        @Nullable Resource<Image> itemCake();

        @Nullable Resource<Image> itemCamelHuskSpawnEgg();

        @Nullable Resource<Image> itemCamelSpawnEgg();

        @Nullable Resource<Image> itemCampfire();

        @Nullable Resource<Image> itemCandle();

        @Nullable Resource<Image> itemCarrot();

        @Nullable Resource<Image> itemCarrotOnAStick();

        @Nullable Resource<Image> itemCatSpawnEgg();

        @Nullable Resource<Image> itemCauldron();

        @Nullable Resource<Image> itemCaveSpiderSpawnEgg();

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

        @Nullable Resource<Image> itemChickenSpawnEgg();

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

        @Nullable Resource<Image> itemCodSpawnEgg();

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

        @Nullable Resource<Image> itemCopperAxe();

        @Nullable Resource<Image> itemCopperBoots();

        @Nullable Resource<Image> itemCopperChain();

        @Nullable Resource<Image> itemCopperChestplate();

        @Nullable Resource<Image> itemCopperDoor();

        @Nullable Resource<Image> itemCopperGolemSpawnEgg();

        @Nullable Resource<Image> itemCopperHelmet();

        @Nullable Resource<Image> itemCopperHoe();

        @Nullable Resource<Image> itemCopperHorseArmor();

        @Nullable Resource<Image> itemCopperIngot();

        @Nullable Resource<Image> itemCopperLantern();

        @Nullable Resource<Image> itemCopperLeggings();

        @Nullable Resource<Image> itemCopperNautilusArmor();

        @Nullable Resource<Image> itemCopperNugget();

        @Nullable Resource<Image> itemCopperPickaxe();

        @Nullable Resource<Image> itemCopperShovel();

        @Nullable Resource<Image> itemCopperSpear();

        @Nullable Resource<Image> itemCopperSpearInHand();

        @Nullable Resource<Image> itemCopperSword();

        @Nullable Resource<Image> itemCowSpawnEgg();

        @Nullable Resource<Image> itemCreakingSpawnEgg();

        @Nullable Resource<Image> itemCreeperBannerPattern();

        @Nullable Resource<Image> itemCreeperSpawnEgg();

        @Nullable Resource<Image> itemCrimsonDoor();

        @Nullable Resource<Image> itemCrimsonHangingSign();

        @Nullable Resource<Image> itemCrimsonSign();

        @Nullable Resource<Image> itemCrossbowArrow();

        @Nullable Resource<Image> itemCrossbowFirework();

        @Nullable Resource<Image> itemCrossbowPulling0();

        @Nullable Resource<Image> itemCrossbowPulling1();

        @Nullable Resource<Image> itemCrossbowPulling2();

        @Nullable Resource<Image> itemCrossbowStandby();

        @Nullable Resource<Image> itemCyanBundle();

        @Nullable Resource<Image> itemCyanBundleOpenBack();

        @Nullable Resource<Image> itemCyanBundleOpenFront();

        @Nullable Resource<Image> itemCyanCandle();

        @Nullable Resource<Image> itemCyanCushion();

        @Nullable Resource<Image> itemCyanDye();

        @Nullable Resource<Image> itemCyanHarness();

        @Nullable Resource<Image> itemDangerPotterySherd();

        @Nullable Resource<Image> itemDarkOakBoat();

        @Nullable Resource<Image> itemDarkOakChestBoat();

        @Nullable Resource<Image> itemDarkOakDoor();

        @Nullable Resource<Image> itemDarkOakHangingSign();

        @Nullable Resource<Image> itemDarkOakSign();

        @Nullable Resource<Image> itemDesertPyramidMap();

        @Nullable Resource<Image> itemDesertVillageMap();

        @Nullable Resource<Image> itemDiamond();

        @Nullable Resource<Image> itemDiamondAxe();

        @Nullable Resource<Image> itemDiamondBoots();

        @Nullable Resource<Image> itemDiamondChestplate();

        @Nullable Resource<Image> itemDiamondHelmet();

        @Nullable Resource<Image> itemDiamondHoe();

        @Nullable Resource<Image> itemDiamondHorseArmor();

        @Nullable Resource<Image> itemDiamondLeggings();

        @Nullable Resource<Image> itemDiamondNautilusArmor();

        @Nullable Resource<Image> itemDiamondPickaxe();

        @Nullable Resource<Image> itemDiamondShovel();

        @Nullable Resource<Image> itemDiamondSpear();

        @Nullable Resource<Image> itemDiamondSpearInHand();

        @Nullable Resource<Image> itemDiamondSword();

        @Nullable Resource<Image> itemDiscFragment5();

        @Nullable Resource<Image> itemDolphinSpawnEgg();

        @Nullable Resource<Image> itemDonkeySpawnEgg();

        @Nullable Resource<Image> itemDragonBreath();

        @Nullable Resource<Image> itemDriedKelp();

        @Nullable Resource<Image> itemDrownedSpawnEgg();

        @Nullable Resource<Image> itemDuneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemEchoShard();

        @Nullable Resource<Image> itemEgg();

        @Nullable Resource<Image> itemElderGuardianSpawnEgg();

        @Nullable Resource<Image> itemElytra();

        @Nullable Resource<Image> itemElytraBroken();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEnchantedBook();

        @Nullable Resource<Image> itemEndCrystal();

        @Nullable Resource<Image> itemEnderDragonSpawnEgg();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemEndermanSpawnEgg();

        @Nullable Resource<Image> itemEndermiteSpawnEgg();

        @Nullable Resource<Image> itemEvokerSpawnEgg();

        @Nullable Resource<Image> itemExperienceBottle();

        @Nullable Resource<Image> itemExplorerPotterySherd();

        @Nullable Resource<Image> itemExposedCopperChain();

        @Nullable Resource<Image> itemExposedCopperDoor();

        @Nullable Resource<Image> itemExposedCopperLantern();

        @Nullable Resource<Image> itemEyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemFeather();

        @Nullable Resource<Image> itemFermentedSpiderEye();

        @Nullable Resource<Image> itemFieldMasonedBannerPattern();

        @Nullable Resource<Image> itemFilledMap();

        @Nullable Resource<Image> itemFireCharge();

        @Nullable Resource<Image> itemFireflyBush();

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

        @Nullable Resource<Image> itemFoxSpawnEgg();

        @Nullable Resource<Image> itemFriendPotterySherd();

        @Nullable Resource<Image> itemFrogSpawnEgg();

        @Nullable Resource<Image> itemFrostbiteSpawnEgg();

        @Nullable Resource<Image> itemFurnaceMinecart();

        @Nullable Resource<Image> itemGhastSpawnEgg();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlassBottle();

        @Nullable Resource<Image> itemGlisteringMelonSlice();

        @Nullable Resource<Image> itemGlobeBannerPattern();

        @Nullable Resource<Image> itemGlowBerries();

        @Nullable Resource<Image> itemGlowInkSac();

        @Nullable Resource<Image> itemGlowItemFrame();

        @Nullable Resource<Image> itemGlowSquidSpawnEgg();

        @Nullable Resource<Image> itemGlowstoneDust();

        @Nullable Resource<Image> itemGoatHorn();

        @Nullable Resource<Image> itemGoatSpawnEgg();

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

        @Nullable Resource<Image> itemGoldenNautilusArmor();

        @Nullable Resource<Image> itemGoldenPickaxe();

        @Nullable Resource<Image> itemGoldenShovel();

        @Nullable Resource<Image> itemGoldenSpear();

        @Nullable Resource<Image> itemGoldenSpearInHand();

        @Nullable Resource<Image> itemGoldenSword();

        @Nullable Resource<Image> itemGrayBundle();

        @Nullable Resource<Image> itemGrayBundleOpenBack();

        @Nullable Resource<Image> itemGrayBundleOpenFront();

        @Nullable Resource<Image> itemGrayCandle();

        @Nullable Resource<Image> itemGrayCushion();

        @Nullable Resource<Image> itemGrayDye();

        @Nullable Resource<Image> itemGrayHarness();

        @Nullable Resource<Image> itemGreenBundle();

        @Nullable Resource<Image> itemGreenBundleOpenBack();

        @Nullable Resource<Image> itemGreenBundleOpenFront();

        @Nullable Resource<Image> itemGreenCandle();

        @Nullable Resource<Image> itemGreenCushion();

        @Nullable Resource<Image> itemGreenDye();

        @Nullable Resource<Image> itemGreenHarness();

        @Nullable Resource<Image> itemGuardianSpawnEgg();

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemGusterBannerPattern();

        @Nullable Resource<Image> itemGusterPotterySherd();

        @Nullable Resource<Image> itemHappyGhastSpawnEgg();

        @Nullable Resource<Image> itemHeartOfTheSea();

        @Nullable Resource<Image> itemHeartPotterySherd();

        @Nullable Resource<Image> itemHeartbreakPotterySherd();

        @Nullable Resource<Image> itemHoglinSpawnEgg();

        @Nullable Resource<Image> itemHoneyBottle();

        @Nullable Resource<Image> itemHoneycomb();

        @Nullable Resource<Image> itemHopper();

        @Nullable Resource<Image> itemHopperMinecart();

        @Nullable Resource<Image> itemHorseSpawnEgg();

        @Nullable Resource<Image> itemHostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemHowlPotterySherd();

        @Nullable Resource<Image> itemHuskSpawnEgg();

        @Nullable Resource<Image> itemIceBall();

        @Nullable Resource<Image> itemIceCrystal();

        @Nullable Resource<Image> itemIcicle();

        @Nullable Resource<Image> itemInkSac();

        @Nullable Resource<Image> itemIronAxe();

        @Nullable Resource<Image> itemIronBoots();

        @Nullable Resource<Image> itemIronChain();

        @Nullable Resource<Image> itemIronChestplate();

        @Nullable Resource<Image> itemIronDoor();

        @Nullable Resource<Image> itemIronGolemSpawnEgg();

        @Nullable Resource<Image> itemIronHelmet();

        @Nullable Resource<Image> itemIronHoe();

        @Nullable Resource<Image> itemIronHorseArmor();

        @Nullable Resource<Image> itemIronIngot();

        @Nullable Resource<Image> itemIronLeggings();

        @Nullable Resource<Image> itemIronNautilusArmor();

        @Nullable Resource<Image> itemIronNugget();

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSpear();

        @Nullable Resource<Image> itemIronSpearInHand();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

        @Nullable Resource<Image> itemJungleBoat();

        @Nullable Resource<Image> itemJungleChestBoat();

        @Nullable Resource<Image> itemJungleDoor();

        @Nullable Resource<Image> itemJungleHangingSign();

        @Nullable Resource<Image> itemJunglePyramidMap();

        @Nullable Resource<Image> itemJungleSign();

        @Nullable Resource<Image> itemKelp();

        @Nullable Resource<Image> itemKnowledgeBook();

        @Nullable Resource<Image> itemLantern();

        @Nullable Resource<Image> itemLapisLazuli();

        @Nullable Resource<Image> itemLavaBucket();

        @Nullable Resource<Image> itemLead();

        @Nullable Resource<Image> itemLeafLitter();

        @Nullable Resource<Image> itemLeather();

        @Nullable Resource<Image> itemLeatherBoots();

        @Nullable Resource<Image> itemLeatherBootsOverlay();

        @Nullable Resource<Image> itemLeatherChestplate();

        @Nullable Resource<Image> itemLeatherChestplateOverlay();

        @Nullable Resource<Image> itemLeatherHelmet();

        @Nullable Resource<Image> itemLeatherHelmetOverlay();

        @Nullable Resource<Image> itemLeatherHorseArmor();

        @Nullable Resource<Image> itemLeatherHorseArmorOverlay();

        @Nullable Resource<Image> itemLeatherLeggings();

        @Nullable Resource<Image> itemLeatherLeggingsOverlay();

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

        @Nullable Resource<Image> itemLightBlueBundle();

        @Nullable Resource<Image> itemLightBlueBundleOpenBack();

        @Nullable Resource<Image> itemLightBlueBundleOpenFront();

        @Nullable Resource<Image> itemLightBlueCandle();

        @Nullable Resource<Image> itemLightBlueCushion();

        @Nullable Resource<Image> itemLightBlueDye();

        @Nullable Resource<Image> itemLightBlueHarness();

        @Nullable Resource<Image> itemLightGrayBundle();

        @Nullable Resource<Image> itemLightGrayBundleOpenBack();

        @Nullable Resource<Image> itemLightGrayBundleOpenFront();

        @Nullable Resource<Image> itemLightGrayCandle();

        @Nullable Resource<Image> itemLightGrayCushion();

        @Nullable Resource<Image> itemLightGrayDye();

        @Nullable Resource<Image> itemLightGrayHarness();

        @Nullable Resource<Image> itemLimeBundle();

        @Nullable Resource<Image> itemLimeBundleOpenBack();

        @Nullable Resource<Image> itemLimeBundleOpenFront();

        @Nullable Resource<Image> itemLimeCandle();

        @Nullable Resource<Image> itemLimeCushion();

        @Nullable Resource<Image> itemLimeDye();

        @Nullable Resource<Image> itemLimeHarness();

        @Nullable Resource<Image> itemLingeringPotion();

        @Nullable Resource<Image> itemLlamaSpawnEgg();

        @Nullable Resource<Image> itemMace();

        @Nullable Resource<Image> itemMagentaBundle();

        @Nullable Resource<Image> itemMagentaBundleOpenBack();

        @Nullable Resource<Image> itemMagentaBundleOpenFront();

        @Nullable Resource<Image> itemMagentaCandle();

        @Nullable Resource<Image> itemMagentaCushion();

        @Nullable Resource<Image> itemMagentaDye();

        @Nullable Resource<Image> itemMagentaHarness();

        @Nullable Resource<Image> itemMagmaCream();

        @Nullable Resource<Image> itemMagmaCubeSpawnEgg();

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

        @Nullable Resource<Image> itemMooshroomSpawnEgg();

        @Nullable Resource<Image> itemMournerPotterySherd();

        @Nullable Resource<Image> itemMuleSpawnEgg();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemMusicDisc11();

        @Nullable Resource<Image> itemMusicDisc13();

        @Nullable Resource<Image> itemMusicDisc5();

        @Nullable Resource<Image> itemMusicDiscBlocks();

        @Nullable Resource<Image> itemMusicDiscBounce();

        @Nullable Resource<Image> itemMusicDiscCat();

        @Nullable Resource<Image> itemMusicDiscChirp();

        @Nullable Resource<Image> itemMusicDiscCreator();

        @Nullable Resource<Image> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Image> itemMusicDiscFar();

        @Nullable Resource<Image> itemMusicDiscFlurry();

        @Nullable Resource<Image> itemMusicDiscLavaChicken();

        @Nullable Resource<Image> itemMusicDiscMall();

        @Nullable Resource<Image> itemMusicDiscMellohi();

        @Nullable Resource<Image> itemMusicDiscOtherside();

        @Nullable Resource<Image> itemMusicDiscPigstep();

        @Nullable Resource<Image> itemMusicDiscPrecipice();

        @Nullable Resource<Image> itemMusicDiscRelic();

        @Nullable Resource<Image> itemMusicDiscStal();

        @Nullable Resource<Image> itemMusicDiscStrad();

        @Nullable Resource<Image> itemMusicDiscTears();

        @Nullable Resource<Image> itemMusicDiscWait();

        @Nullable Resource<Image> itemMusicDiscWard();

        @Nullable Resource<Image> itemMutton();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNautilusShell();

        @Nullable Resource<Image> itemNautilusSpawnEgg();

        @Nullable Resource<Image> itemNetherBrick();

        @Nullable Resource<Image> itemNetherSprouts();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetheriteAxe();

        @Nullable Resource<Image> itemNetheriteBoots();

        @Nullable Resource<Image> itemNetheriteChestplate();

        @Nullable Resource<Image> itemNetheriteHelmet();

        @Nullable Resource<Image> itemNetheriteHoe();

        @Nullable Resource<Image> itemNetheriteHorseArmor();

        @Nullable Resource<Image> itemNetheriteIngot();

        @Nullable Resource<Image> itemNetheriteLeggings();

        @Nullable Resource<Image> itemNetheriteNautilusArmor();

        @Nullable Resource<Image> itemNetheritePickaxe();

        @Nullable Resource<Image> itemNetheriteScrap();

        @Nullable Resource<Image> itemNetheriteShovel();

        @Nullable Resource<Image> itemNetheriteSpear();

        @Nullable Resource<Image> itemNetheriteSpearInHand();

        @Nullable Resource<Image> itemNetheriteSword();

        @Nullable Resource<Image> itemNetheriteUpgradeSmithingTemplate();

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemOakChestBoat();

        @Nullable Resource<Image> itemOakDoor();

        @Nullable Resource<Image> itemOakHangingSign();

        @Nullable Resource<Image> itemOakSign();

        @Nullable Resource<Image> itemOceanMonumentMap();

        @Nullable Resource<Image> itemOcelotSpawnEgg();

        @Nullable Resource<Image> itemOminousBottle();

        @Nullable Resource<Image> itemOminousTrialKey();

        @Nullable Resource<Image> itemOrangeBundle();

        @Nullable Resource<Image> itemOrangeBundleOpenBack();

        @Nullable Resource<Image> itemOrangeBundleOpenFront();

        @Nullable Resource<Image> itemOrangeCandle();

        @Nullable Resource<Image> itemOrangeCushion();

        @Nullable Resource<Image> itemOrangeDye();

        @Nullable Resource<Image> itemOrangeHarness();

        @Nullable Resource<Image> itemOxidizedCopperChain();

        @Nullable Resource<Image> itemOxidizedCopperDoor();

        @Nullable Resource<Image> itemOxidizedCopperLantern();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaleOakBoat();

        @Nullable Resource<Image> itemPaleOakChestBoat();

        @Nullable Resource<Image> itemPaleOakDoor();

        @Nullable Resource<Image> itemPaleOakHangingSign();

        @Nullable Resource<Image> itemPaleOakSign();

        @Nullable Resource<Image> itemPandaSpawnEgg();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemParchedSpawnEgg();

        @Nullable Resource<Image> itemParrotSpawnEgg();

        @Nullable Resource<Image> itemPhantomMembrane();

        @Nullable Resource<Image> itemPhantomSpawnEgg();

        @Nullable Resource<Image> itemPigSpawnEgg();

        @Nullable Resource<Image> itemPiglinBannerPattern();

        @Nullable Resource<Image> itemPiglinBruteSpawnEgg();

        @Nullable Resource<Image> itemPiglinSpawnEgg();

        @Nullable Resource<Image> itemPillagerSpawnEgg();

        @Nullable Resource<Image> itemPinkBundle();

        @Nullable Resource<Image> itemPinkBundleOpenBack();

        @Nullable Resource<Image> itemPinkBundleOpenFront();

        @Nullable Resource<Image> itemPinkCandle();

        @Nullable Resource<Image> itemPinkCushion();

        @Nullable Resource<Image> itemPinkDye();

        @Nullable Resource<Image> itemPinkHarness();

        @Nullable Resource<Image> itemPinkPetals();

        @Nullable Resource<Image> itemPitcherPlant();

        @Nullable Resource<Image> itemPitcherPod();

        @Nullable Resource<Image> itemPlainsVillageMap();

        @Nullable Resource<Image> itemPlentyPotterySherd();

        @Nullable Resource<Image> itemPointedDripstone();

        @Nullable Resource<Image> itemPoisonousPotato();

        @Nullable Resource<Image> itemPolarBearSpawnEgg();

        @Nullable Resource<Image> itemPoplarBoat();

        @Nullable Resource<Image> itemPoplarChestBoat();

        @Nullable Resource<Image> itemPoplarDoor();

        @Nullable Resource<Image> itemPoplarHangingSign();

        @Nullable Resource<Image> itemPoplarSign();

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

        @Nullable Resource<Image> itemPufferfishSpawnEgg();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemPumpkinSeeds();

        @Nullable Resource<Image> itemPurpleBundle();

        @Nullable Resource<Image> itemPurpleBundleOpenBack();

        @Nullable Resource<Image> itemPurpleBundleOpenFront();

        @Nullable Resource<Image> itemPurpleCandle();

        @Nullable Resource<Image> itemPurpleCushion();

        @Nullable Resource<Image> itemPurpleDye();

        @Nullable Resource<Image> itemPurpleHarness();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemRabbit();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitSpawnEgg();

        @Nullable Resource<Image> itemRabbitStew();

        @Nullable Resource<Image> itemRaiserArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemRavagerSpawnEgg();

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

        @Nullable Resource<Image> itemRedBundle();

        @Nullable Resource<Image> itemRedBundleOpenBack();

        @Nullable Resource<Image> itemRedBundleOpenFront();

        @Nullable Resource<Image> itemRedCandle();

        @Nullable Resource<Image> itemRedCushion();

        @Nullable Resource<Image> itemRedDye();

        @Nullable Resource<Image> itemRedHarness();

        @Nullable Resource<Image> itemRedstone();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemResinBrick();

        @Nullable Resource<Image> itemResinClump();

        @Nullable Resource<Image> itemRibArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemRottenFlesh();

        @Nullable Resource<Image> itemSaddle();

        @Nullable Resource<Image> itemSalmon();

        @Nullable Resource<Image> itemSalmonBucket();

        @Nullable Resource<Image> itemSalmonSpawnEgg();

        @Nullable Resource<Image> itemSavannaVillageMap();

        @Nullable Resource<Image> itemScrapePotterySherd();

        @Nullable Resource<Image> itemSeaPickle();

        @Nullable Resource<Image> itemSeagrass();

        @Nullable Resource<Image> itemSentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemShaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSheafPotterySherd();

        @Nullable Resource<Image> itemShears();

        @Nullable Resource<Image> itemSheepSpawnEgg();

        @Nullable Resource<Image> itemShelterPotterySherd();

        @Nullable Resource<Image> itemShulkerShell();

        @Nullable Resource<Image> itemShulkerSpawnEgg();

        @Nullable Resource<Image> itemSilenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSilverfishSpawnEgg();

        @Nullable Resource<Image> itemSkeletonHorseSpawnEgg();

        @Nullable Resource<Image> itemSkeletonSpawnEgg();

        @Nullable Resource<Image> itemSkullBannerPattern();

        @Nullable Resource<Image> itemSkullPotterySherd();

        @Nullable Resource<Image> itemSlimeBall();

        @Nullable Resource<Image> itemSlimeSpawnEgg();

        @Nullable Resource<Image> itemSnifferEgg();

        @Nullable Resource<Image> itemSnifferSpawnEgg();

        @Nullable Resource<Image> itemSnortPotterySherd();

        @Nullable Resource<Image> itemSnoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSnowGolemSpawnEgg();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSnowyVillageMap();

        @Nullable Resource<Image> itemSoulCampfire();

        @Nullable Resource<Image> itemSoulLantern();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpiderSpawnEgg();

        @Nullable Resource<Image> itemSpireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemSplashPotion();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemSpruceChestBoat();

        @Nullable Resource<Image> itemSpruceDoor();

        @Nullable Resource<Image> itemSpruceHangingSign();

        @Nullable Resource<Image> itemSpruceSign();

        @Nullable Resource<Image> itemSpyglass();

        @Nullable Resource<Image> itemSpyglassModel();

        @Nullable Resource<Image> itemSquidSpawnEgg();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSpear();

        @Nullable Resource<Image> itemStoneSpearInHand();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemStraySpawnEgg();

        @Nullable Resource<Image> itemStriderSpawnEgg();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemStructureVoid();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemSugarCane();

        @Nullable Resource<Image> itemSulfurCubeBucket();

        @Nullable Resource<Image> itemSulfurCubeSpawnEgg();

        @Nullable Resource<Image> itemSulfurSpike();

        @Nullable Resource<Image> itemSuspiciousStew();

        @Nullable Resource<Image> itemSwampHutMap();

        @Nullable Resource<Image> itemSweetBerries();

        @Nullable Resource<Image> itemTadpoleBucket();

        @Nullable Resource<Image> itemTadpoleSpawnEgg();

        @Nullable Resource<Image> itemTaigaVillageMap();

        @Nullable Resource<Image> itemTideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemTntMinecart();

        @Nullable Resource<Image> itemTorchflowerSeeds();

        @Nullable Resource<Image> itemTotemOfUndying();

        @Nullable Resource<Image> itemTraderLlamaSpawnEgg();

        @Nullable Resource<Image> itemTrialKey();

        @Nullable Resource<Image> itemTrident();

        @Nullable Resource<Image> itemTropicalFish();

        @Nullable Resource<Image> itemTropicalFishBucket();

        @Nullable Resource<Image> itemTropicalFishSpawnEgg();

        @Nullable Resource<Image> itemTurtleEgg();

        @Nullable Resource<Image> itemTurtleHelmet();

        @Nullable Resource<Image> itemTurtleScute();

        @Nullable Resource<Image> itemTurtleSpawnEgg();

        @Nullable Resource<Image> itemVexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemVexSpawnEgg();

        @Nullable Resource<Image> itemVillagerSpawnEgg();

        @Nullable Resource<Image> itemVindicatorSpawnEgg();

        @Nullable Resource<Image> itemWanderingTraderSpawnEgg();

        @Nullable Resource<Image> itemWardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWardenSpawnEgg();

        @Nullable Resource<Image> itemWarmOceanRuinsMap();

        @Nullable Resource<Image> itemWarpedDoor();

        @Nullable Resource<Image> itemWarpedFungusOnAStick();

        @Nullable Resource<Image> itemWarpedHangingSign();

        @Nullable Resource<Image> itemWarpedSign();

        @Nullable Resource<Image> itemWaterBucket();

        @Nullable Resource<Image> itemWayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWeatheredCopperChain();

        @Nullable Resource<Image> itemWeatheredCopperDoor();

        @Nullable Resource<Image> itemWeatheredCopperLantern();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWheatSeeds();

        @Nullable Resource<Image> itemWhiteBundle();

        @Nullable Resource<Image> itemWhiteBundleOpenBack();

        @Nullable Resource<Image> itemWhiteBundleOpenFront();

        @Nullable Resource<Image> itemWhiteCandle();

        @Nullable Resource<Image> itemWhiteCushion();

        @Nullable Resource<Image> itemWhiteDye();

        @Nullable Resource<Image> itemWhiteHarness();

        @Nullable Resource<Image> itemWildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> itemWildflowers();

        @Nullable Resource<Image> itemWindCharge();

        @Nullable Resource<Image> itemWitchSpawnEgg();

        @Nullable Resource<Image> itemWitherSkeletonSpawnEgg();

        @Nullable Resource<Image> itemWitherSpawnEgg();

        @Nullable Resource<Image> itemWolfArmor();

        @Nullable Resource<Image> itemWolfArmorOverlay();

        @Nullable Resource<Image> itemWolfSpawnEgg();

        @Nullable Resource<Image> itemWoodenAxe();

        @Nullable Resource<Image> itemWoodenHoe();

        @Nullable Resource<Image> itemWoodenPickaxe();

        @Nullable Resource<Image> itemWoodenShovel();

        @Nullable Resource<Image> itemWoodenSpear();

        @Nullable Resource<Image> itemWoodenSpearInHand();

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWoodlandMansionMap();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

        @Nullable Resource<Image> itemYellowBundle();

        @Nullable Resource<Image> itemYellowBundleOpenBack();

        @Nullable Resource<Image> itemYellowBundleOpenFront();

        @Nullable Resource<Image> itemYellowCandle();

        @Nullable Resource<Image> itemYellowCushion();

        @Nullable Resource<Image> itemYellowDye();

        @Nullable Resource<Image> itemYellowHarness();

        @Nullable Resource<Image> itemZoglinSpawnEgg();

        @Nullable Resource<Image> itemZombieHorseSpawnEgg();

        @Nullable Resource<Image> itemZombieNautilusSpawnEgg();

        @Nullable Resource<Image> itemZombieSpawnEgg();

        @Nullable Resource<Image> itemZombieVillagerSpawnEgg();

        @Nullable Resource<Image> itemZombifiedPiglinSpawnEgg();

        @Nullable Resource<Image> mapDecorationsAbandonedCamp();

        @Nullable Resource<Image> mapDecorationsAncientCity();

        @Nullable Resource<Image> mapDecorationsBlackBanner();

        @Nullable Resource<Image> mapDecorationsBlueBanner();

        @Nullable Resource<Image> mapDecorationsBlueMarker();

        @Nullable Resource<Image> mapDecorationsBrownBanner();

        @Nullable Resource<Image> mapDecorationsCyanBanner();

        @Nullable Resource<Image> mapDecorationsDesertPyramid();

        @Nullable Resource<Image> mapDecorationsDesertVillage();

        @Nullable Resource<Image> mapDecorationsFrame();

        @Nullable Resource<Image> mapDecorationsGrayBanner();

        @Nullable Resource<Image> mapDecorationsGreenBanner();

        @Nullable Resource<Image> mapDecorationsJungleTemple();

        @Nullable Resource<Image> mapDecorationsLightBlueBanner();

        @Nullable Resource<Image> mapDecorationsLightGrayBanner();

        @Nullable Resource<Image> mapDecorationsLimeBanner();

        @Nullable Resource<Image> mapDecorationsMagentaBanner();

        @Nullable Resource<Image> mapDecorationsMineshaft();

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

        @Nullable Resource<Image> mapDecorationsWarmOceanRuins();

        @Nullable Resource<Image> mapDecorationsWhiteBanner();

        @Nullable Resource<Image> mapDecorationsWoodlandMansion();

        @Nullable Resource<Image> mapDecorationsYellowBanner();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapBackgroundCheckerboard();

        @Nullable Resource<Image> miscCreditsVignette();

        @Nullable Resource<Image> miscEnchantedGlintArmor();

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

        @Nullable Resource<Image> mobEffectAbsorption();

        @Nullable Resource<Image> mobEffectBadOmen();

        @Nullable Resource<Image> mobEffectBlindness();

        @Nullable Resource<Image> mobEffectBreathOfTheNautilus();

        @Nullable Resource<Image> mobEffectConduitPower();

        @Nullable Resource<Image> mobEffectDarkness();

        @Nullable Resource<Image> mobEffectDolphinsGrace();

        @Nullable Resource<Image> mobEffectFireResistance();

        @Nullable Resource<Image> mobEffectFreezing();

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

        @Nullable Resource<Image> paintingDennis();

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

        @Nullable Resource<Image> palettesTrimAmethyst();

        @Nullable Resource<Image> palettesTrimCopper();

        @Nullable Resource<Image> palettesTrimCopperDarker();

        @Nullable Resource<Image> palettesTrimDiamond();

        @Nullable Resource<Image> palettesTrimDiamondDarker();

        @Nullable Resource<Image> palettesTrimEmerald();

        @Nullable Resource<Image> palettesTrimGold();

        @Nullable Resource<Image> palettesTrimGoldDarker();

        @Nullable Resource<Image> palettesTrimIron();

        @Nullable Resource<Image> palettesTrimIronDarker();

        @Nullable Resource<Image> palettesTrimLapis();

        @Nullable Resource<Image> palettesTrimNetherite();

        @Nullable Resource<Image> palettesTrimNetheriteDarker();

        @Nullable Resource<Image> palettesTrimQuartz();

        @Nullable Resource<Image> palettesTrimRedstone();

        @Nullable Resource<Image> palettesTrimResin();

        @Nullable Resource<Image> palettesTrimBase();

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

        @Nullable Resource<Image> particleBubbleWhite();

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

        @Nullable Resource<Image> particleCopperFireFlame();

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

        @Nullable Resource<Image> particleFirefly();

        @Nullable Resource<Image> particleFlame();

        @Nullable Resource<Image> particleFlash();

        @Nullable Resource<Image> particleFreezing0();

        @Nullable Resource<Image> particleFreezing1();

        @Nullable Resource<Image> particleFreezing2();

        @Nullable Resource<Image> particleFreezing3();

        @Nullable Resource<Image> particleFreezing4();

        @Nullable Resource<Image> particleFreezing5();

        @Nullable Resource<Image> particleGeneric0();

        @Nullable Resource<Image> particleGeneric1();

        @Nullable Resource<Image> particleGeneric2();

        @Nullable Resource<Image> particleGeneric3();

        @Nullable Resource<Image> particleGeneric4();

        @Nullable Resource<Image> particleGeneric5();

        @Nullable Resource<Image> particleGeneric6();

        @Nullable Resource<Image> particleGeneric7();

        @Nullable Resource<Image> particleGeyserBase01();

        @Nullable Resource<Image> particleGeyserBase02();

        @Nullable Resource<Image> particleGeyserBase03();

        @Nullable Resource<Image> particleGeyserBase04();

        @Nullable Resource<Image> particleGeyserBase05();

        @Nullable Resource<Image> particleGeyserBase06();

        @Nullable Resource<Image> particleGeyserBase07();

        @Nullable Resource<Image> particleGeyserBase08();

        @Nullable Resource<Image> particleGeyserPlume01();

        @Nullable Resource<Image> particleGeyserPlume02();

        @Nullable Resource<Image> particleGeyserPlume03();

        @Nullable Resource<Image> particleGeyserPlume04();

        @Nullable Resource<Image> particleGeyserPlume05();

        @Nullable Resource<Image> particleGeyserPlume06();

        @Nullable Resource<Image> particleGeyserPlume07();

        @Nullable Resource<Image> particleGeyserPlume08();

        @Nullable Resource<Image> particleGeyserPoof01();

        @Nullable Resource<Image> particleGeyserPoof02();

        @Nullable Resource<Image> particleGeyserPoof03();

        @Nullable Resource<Image> particleGeyserPoof04();

        @Nullable Resource<Image> particleGeyserPoof05();

        @Nullable Resource<Image> particleGeyserPoof06();

        @Nullable Resource<Image> particleGeyserPoof07();

        @Nullable Resource<Image> particleGeyserPoof08();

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

        @Nullable Resource<Image> particleLeaf0();

        @Nullable Resource<Image> particleLeaf1();

        @Nullable Resource<Image> particleLeaf10();

        @Nullable Resource<Image> particleLeaf11();

        @Nullable Resource<Image> particleLeaf2();

        @Nullable Resource<Image> particleLeaf3();

        @Nullable Resource<Image> particleLeaf4();

        @Nullable Resource<Image> particleLeaf5();

        @Nullable Resource<Image> particleLeaf6();

        @Nullable Resource<Image> particleLeaf7();

        @Nullable Resource<Image> particleLeaf8();

        @Nullable Resource<Image> particleLeaf9();

        @Nullable Resource<Image> particleNautilus();

        @Nullable Resource<Image> particleNote();

        @Nullable Resource<Image> particleNoxiousGas01();

        @Nullable Resource<Image> particleNoxiousGas02();

        @Nullable Resource<Image> particleNoxiousGas03();

        @Nullable Resource<Image> particleNoxiousGas04();

        @Nullable Resource<Image> particleNoxiousGas05();

        @Nullable Resource<Image> particleNoxiousGas06();

        @Nullable Resource<Image> particleNoxiousGas07();

        @Nullable Resource<Image> particleNoxiousGas08();

        @Nullable Resource<Image> particleOminousSpawning();

        @Nullable Resource<Image> particleOrangePoplar1();

        @Nullable Resource<Image> particleOrangePoplar2();

        @Nullable Resource<Image> particleOrangePoplar3();

        @Nullable Resource<Image> particleOrangePoplar4();

        @Nullable Resource<Image> particlePaleOak0();

        @Nullable Resource<Image> particlePaleOak1();

        @Nullable Resource<Image> particlePaleOak10();

        @Nullable Resource<Image> particlePaleOak11();

        @Nullable Resource<Image> particlePaleOak2();

        @Nullable Resource<Image> particlePaleOak3();

        @Nullable Resource<Image> particlePaleOak4();

        @Nullable Resource<Image> particlePaleOak5();

        @Nullable Resource<Image> particlePaleOak6();

        @Nullable Resource<Image> particlePaleOak7();

        @Nullable Resource<Image> particlePaleOak8();

        @Nullable Resource<Image> particlePaleOak9();

        @Nullable Resource<Image> particleRaidOmen();

        @Nullable Resource<Image> particleRedPoplar1();

        @Nullable Resource<Image> particleRedPoplar2();

        @Nullable Resource<Image> particleRedPoplar3();

        @Nullable Resource<Image> particleRedPoplar4();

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

        @Nullable Resource<Image> particleSulfurCubeGoo();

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

        @Nullable Resource<Image> particleYellowPoplar1();

        @Nullable Resource<Image> particleYellowPoplar2();

        @Nullable Resource<Image> particleYellowPoplar3();

        @Nullable Resource<Image> particleYellowPoplar4();

        @Nullable Resource<Image> trimsEntityHumanoidBolt();

        @Nullable Resource<Image> trimsEntityHumanoidCoast();

        @Nullable Resource<Image> trimsEntityHumanoidDune();

        @Nullable Resource<Image> trimsEntityHumanoidEye();

        @Nullable Resource<Image> trimsEntityHumanoidFlow();

        @Nullable Resource<Image> trimsEntityHumanoidHost();

        @Nullable Resource<Image> trimsEntityHumanoidRaiser();

        @Nullable Resource<Image> trimsEntityHumanoidRib();

        @Nullable Resource<Image> trimsEntityHumanoidSentry();

        @Nullable Resource<Image> trimsEntityHumanoidShaper();

        @Nullable Resource<Image> trimsEntityHumanoidSilence();

        @Nullable Resource<Image> trimsEntityHumanoidSnout();

        @Nullable Resource<Image> trimsEntityHumanoidSpire();

        @Nullable Resource<Image> trimsEntityHumanoidTide();

        @Nullable Resource<Image> trimsEntityHumanoidVex();

        @Nullable Resource<Image> trimsEntityHumanoidWard();

        @Nullable Resource<Image> trimsEntityHumanoidWayfinder();

        @Nullable Resource<Image> trimsEntityHumanoidWild();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsBolt();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsCoast();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsDune();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsEye();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsFlow();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsHost();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsRaiser();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsRib();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsSentry();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsShaper();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsSilence();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsSnout();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsSpire();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsTide();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsVex();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsWard();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsWayfinder();

        @Nullable Resource<Image> trimsEntityHumanoidLeggingsWild();

        @Nullable Resource<Image> trimsItemsBootsTrim();

        @Nullable Resource<Image> trimsItemsChestplateTrim();

        @Nullable Resource<Image> trimsItemsHelmetTrim();

        @Nullable Resource<Image> trimsItemsLeggingsTrim();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @Nullable Resource<Model> blockAcaciaButton();

        @Nullable Resource<Model> blockAcaciaButtonInventory();

        @Nullable Resource<Model> blockAcaciaButtonPressed();

        @Nullable Resource<Model> blockAcaciaDoorBottomLeft();

        @Nullable Resource<Model> blockAcaciaDoorBottomLeftOpen();

        @Nullable Resource<Model> blockAcaciaDoorBottomRight();

        @Nullable Resource<Model> blockAcaciaDoorBottomRightOpen();

        @Nullable Resource<Model> blockAcaciaDoorTopLeft();

        @Nullable Resource<Model> blockAcaciaDoorTopLeftOpen();

        @Nullable Resource<Model> blockAcaciaDoorTopRight();

        @Nullable Resource<Model> blockAcaciaDoorTopRightOpen();

        @Nullable Resource<Model> blockAcaciaFenceGate();

        @Nullable Resource<Model> blockAcaciaFenceGateOpen();

        @Nullable Resource<Model> blockAcaciaFenceGateWall();

        @Nullable Resource<Model> blockAcaciaFenceGateWallOpen();

        @Nullable Resource<Model> blockAcaciaFenceInventory();

        @Nullable Resource<Model> blockAcaciaFencePost();

        @Nullable Resource<Model> blockAcaciaFenceSide();

        @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot0();

        @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot1();

        @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot2();

        @Nullable Resource<Model> blockAcaciaHangingSignAttachedRot3();

        @Nullable Resource<Model> blockAcaciaHangingSignRot0();

        @Nullable Resource<Model> blockAcaciaHangingSignRot1();

        @Nullable Resource<Model> blockAcaciaHangingSignRot2();

        @Nullable Resource<Model> blockAcaciaHangingSignRot3();

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaLogHorizontal();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaPressurePlate();

        @Nullable Resource<Model> blockAcaciaPressurePlateDown();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaShelf();

        @Nullable Resource<Model> blockAcaciaShelfCenter();

        @Nullable Resource<Model> blockAcaciaShelfInventory();

        @Nullable Resource<Model> blockAcaciaShelfLeft();

        @Nullable Resource<Model> blockAcaciaShelfRight();

        @Nullable Resource<Model> blockAcaciaShelfUnconnected();

        @Nullable Resource<Model> blockAcaciaShelfUnpowered();

        @Nullable Resource<Model> blockAcaciaSignRot0();

        @Nullable Resource<Model> blockAcaciaSignRot1();

        @Nullable Resource<Model> blockAcaciaSignRot2();

        @Nullable Resource<Model> blockAcaciaSignRot3();

        @Nullable Resource<Model> blockAcaciaSlab();

        @Nullable Resource<Model> blockAcaciaSlabTop();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaStairsInner();

        @Nullable Resource<Model> blockAcaciaStairsOuter();

        @Nullable Resource<Model> blockAcaciaTrapdoorBottom();

        @Nullable Resource<Model> blockAcaciaTrapdoorOpen();

        @Nullable Resource<Model> blockAcaciaTrapdoorTop();

        @Nullable Resource<Model> blockAcaciaWallHangingSign();

        @Nullable Resource<Model> blockAcaciaWallSign();

        @Nullable Resource<Model> blockAcaciaWood();

        @Nullable Resource<Model> blockActivatorRail();

        @Nullable Resource<Model> blockActivatorRailOn();

        @Nullable Resource<Model> blockActivatorRailOnRaisedNe();

        @Nullable Resource<Model> blockActivatorRailOnRaisedSw();

        @Nullable Resource<Model> blockActivatorRailRaisedNe();

        @Nullable Resource<Model> blockActivatorRailRaisedSw();

        @Nullable Resource<Model> blockAir();

        @Nullable Resource<Model> blockAllium();

        @Nullable Resource<Model> blockAmethystBlock();

        @Nullable Resource<Model> blockAmethystCluster();

        @Nullable Resource<Model> blockAncientDebris();

        @Nullable Resource<Model> blockAndesite();

        @Nullable Resource<Model> blockAndesiteSlab();

        @Nullable Resource<Model> blockAndesiteSlabTop();

        @Nullable Resource<Model> blockAndesiteStairs();

        @Nullable Resource<Model> blockAndesiteStairsInner();

        @Nullable Resource<Model> blockAndesiteStairsOuter();

        @Nullable Resource<Model> blockAndesiteWallInventory();

        @Nullable Resource<Model> blockAndesiteWallPost();

        @Nullable Resource<Model> blockAndesiteWallSide();

        @Nullable Resource<Model> blockAndesiteWallSideTall();

        @Nullable Resource<Model> blockAnvil();

        @Nullable Resource<Model> blockAttachedMelonStem();

        @Nullable Resource<Model> blockAttachedPumpkinStem();

        @Nullable Resource<Model> blockAzalea();

        @Nullable Resource<Model> blockAzaleaLeaves();

        @Nullable Resource<Model> blockAzureBluet();

        @Nullable Resource<Model> blockBamboo1Age0();

        @Nullable Resource<Model> blockBamboo1Age1();

        @Nullable Resource<Model> blockBamboo2Age0();

        @Nullable Resource<Model> blockBamboo2Age1();

        @Nullable Resource<Model> blockBamboo3Age0();

        @Nullable Resource<Model> blockBamboo3Age1();

        @Nullable Resource<Model> blockBamboo4Age0();

        @Nullable Resource<Model> blockBamboo4Age1();

        @Nullable Resource<Model> blockBambooBlock();

        @Nullable Resource<Model> blockBambooBlockX();

        @Nullable Resource<Model> blockBambooBlockY();

        @Nullable Resource<Model> blockBambooBlockZ();

        @Nullable Resource<Model> blockBambooButton();

        @Nullable Resource<Model> blockBambooButtonInventory();

        @Nullable Resource<Model> blockBambooButtonPressed();

        @Nullable Resource<Model> blockBambooDoorBottomLeft();

        @Nullable Resource<Model> blockBambooDoorBottomLeftOpen();

        @Nullable Resource<Model> blockBambooDoorBottomRight();

        @Nullable Resource<Model> blockBambooDoorBottomRightOpen();

        @Nullable Resource<Model> blockBambooDoorTopLeft();

        @Nullable Resource<Model> blockBambooDoorTopLeftOpen();

        @Nullable Resource<Model> blockBambooDoorTopRight();

        @Nullable Resource<Model> blockBambooDoorTopRightOpen();

        @Nullable Resource<Model> blockBambooFenceGate();

        @Nullable Resource<Model> blockBambooFenceGateOpen();

        @Nullable Resource<Model> blockBambooFenceGateWall();

        @Nullable Resource<Model> blockBambooFenceGateWallOpen();

        @Nullable Resource<Model> blockBambooFenceInventory();

        @Nullable Resource<Model> blockBambooFencePost();

        @Nullable Resource<Model> blockBambooFenceSideEast();

        @Nullable Resource<Model> blockBambooFenceSideNorth();

        @Nullable Resource<Model> blockBambooFenceSideSouth();

        @Nullable Resource<Model> blockBambooFenceSideWest();

        @Nullable Resource<Model> blockBambooHangingSignAttachedRot0();

        @Nullable Resource<Model> blockBambooHangingSignAttachedRot1();

        @Nullable Resource<Model> blockBambooHangingSignAttachedRot2();

        @Nullable Resource<Model> blockBambooHangingSignAttachedRot3();

        @Nullable Resource<Model> blockBambooHangingSignRot0();

        @Nullable Resource<Model> blockBambooHangingSignRot1();

        @Nullable Resource<Model> blockBambooHangingSignRot2();

        @Nullable Resource<Model> blockBambooHangingSignRot3();

        @Nullable Resource<Model> blockBambooLargeLeaves();

        @Nullable Resource<Model> blockBambooMosaic();

        @Nullable Resource<Model> blockBambooMosaicSlab();

        @Nullable Resource<Model> blockBambooMosaicSlabTop();

        @Nullable Resource<Model> blockBambooMosaicStairs();

        @Nullable Resource<Model> blockBambooMosaicStairsInner();

        @Nullable Resource<Model> blockBambooMosaicStairsOuter();

        @Nullable Resource<Model> blockBambooPlanks();

        @Nullable Resource<Model> blockBambooPressurePlate();

        @Nullable Resource<Model> blockBambooPressurePlateDown();

        @Nullable Resource<Model> blockBambooSapling();

        @Nullable Resource<Model> blockBambooShelf();

        @Nullable Resource<Model> blockBambooShelfCenter();

        @Nullable Resource<Model> blockBambooShelfInventory();

        @Nullable Resource<Model> blockBambooShelfLeft();

        @Nullable Resource<Model> blockBambooShelfRight();

        @Nullable Resource<Model> blockBambooShelfUnconnected();

        @Nullable Resource<Model> blockBambooShelfUnpowered();

        @Nullable Resource<Model> blockBambooSignRot0();

        @Nullable Resource<Model> blockBambooSignRot1();

        @Nullable Resource<Model> blockBambooSignRot2();

        @Nullable Resource<Model> blockBambooSignRot3();

        @Nullable Resource<Model> blockBambooSlab();

        @Nullable Resource<Model> blockBambooSlabTop();

        @Nullable Resource<Model> blockBambooSmallLeaves();

        @Nullable Resource<Model> blockBambooStairs();

        @Nullable Resource<Model> blockBambooStairsInner();

        @Nullable Resource<Model> blockBambooStairsOuter();

        @Nullable Resource<Model> blockBambooTrapdoorBottom();

        @Nullable Resource<Model> blockBambooTrapdoorOpen();

        @Nullable Resource<Model> blockBambooTrapdoorTop();

        @Nullable Resource<Model> blockBambooWallHangingSign();

        @Nullable Resource<Model> blockBambooWallSign();

        @Nullable Resource<Model> blockBanner();

        @Nullable Resource<Model> blockBarrel();

        @Nullable Resource<Model> blockBarrelOpen();

        @Nullable Resource<Model> blockBarrier();

        @Nullable Resource<Model> blockBasalt();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBeeNestEmpty();

        @Nullable Resource<Model> blockBeeNestHoney();

        @Nullable Resource<Model> blockBeehiveEmpty();

        @Nullable Resource<Model> blockBeehiveHoney();

        @Nullable Resource<Model> blockBeetrootsStage0();

        @Nullable Resource<Model> blockBeetrootsStage1();

        @Nullable Resource<Model> blockBeetrootsStage2();

        @Nullable Resource<Model> blockBeetrootsStage3();

        @Nullable Resource<Model> blockBellBetweenWalls();

        @Nullable Resource<Model> blockBellCeiling();

        @Nullable Resource<Model> blockBellFloor();

        @Nullable Resource<Model> blockBellWall();

        @Nullable Resource<Model> blockBigDripleaf();

        @Nullable Resource<Model> blockBigDripleafFullTilt();

        @Nullable Resource<Model> blockBigDripleafPartialTilt();

        @Nullable Resource<Model> blockBigDripleafStem();

        @Nullable Resource<Model> blockBirchButton();

        @Nullable Resource<Model> blockBirchButtonInventory();

        @Nullable Resource<Model> blockBirchButtonPressed();

        @Nullable Resource<Model> blockBirchDoorBottomLeft();

        @Nullable Resource<Model> blockBirchDoorBottomLeftOpen();

        @Nullable Resource<Model> blockBirchDoorBottomRight();

        @Nullable Resource<Model> blockBirchDoorBottomRightOpen();

        @Nullable Resource<Model> blockBirchDoorTopLeft();

        @Nullable Resource<Model> blockBirchDoorTopLeftOpen();

        @Nullable Resource<Model> blockBirchDoorTopRight();

        @Nullable Resource<Model> blockBirchDoorTopRightOpen();

        @Nullable Resource<Model> blockBirchFenceGate();

        @Nullable Resource<Model> blockBirchFenceGateOpen();

        @Nullable Resource<Model> blockBirchFenceGateWall();

        @Nullable Resource<Model> blockBirchFenceGateWallOpen();

        @Nullable Resource<Model> blockBirchFenceInventory();

        @Nullable Resource<Model> blockBirchFencePost();

        @Nullable Resource<Model> blockBirchFenceSide();

        @Nullable Resource<Model> blockBirchHangingSignAttachedRot0();

        @Nullable Resource<Model> blockBirchHangingSignAttachedRot1();

        @Nullable Resource<Model> blockBirchHangingSignAttachedRot2();

        @Nullable Resource<Model> blockBirchHangingSignAttachedRot3();

        @Nullable Resource<Model> blockBirchHangingSignRot0();

        @Nullable Resource<Model> blockBirchHangingSignRot1();

        @Nullable Resource<Model> blockBirchHangingSignRot2();

        @Nullable Resource<Model> blockBirchHangingSignRot3();

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchLogHorizontal();

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchPressurePlate();

        @Nullable Resource<Model> blockBirchPressurePlateDown();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchShelf();

        @Nullable Resource<Model> blockBirchShelfCenter();

        @Nullable Resource<Model> blockBirchShelfInventory();

        @Nullable Resource<Model> blockBirchShelfLeft();

        @Nullable Resource<Model> blockBirchShelfRight();

        @Nullable Resource<Model> blockBirchShelfUnconnected();

        @Nullable Resource<Model> blockBirchShelfUnpowered();

        @Nullable Resource<Model> blockBirchSignRot0();

        @Nullable Resource<Model> blockBirchSignRot1();

        @Nullable Resource<Model> blockBirchSignRot2();

        @Nullable Resource<Model> blockBirchSignRot3();

        @Nullable Resource<Model> blockBirchSlab();

        @Nullable Resource<Model> blockBirchSlabTop();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchStairsInner();

        @Nullable Resource<Model> blockBirchStairsOuter();

        @Nullable Resource<Model> blockBirchTrapdoorBottom();

        @Nullable Resource<Model> blockBirchTrapdoorOpen();

        @Nullable Resource<Model> blockBirchTrapdoorTop();

        @Nullable Resource<Model> blockBirchWallHangingSign();

        @Nullable Resource<Model> blockBirchWallSign();

        @Nullable Resource<Model> blockBirchWood();

        @Nullable Resource<Model> blockBlackBedFoot();

        @Nullable Resource<Model> blockBlackBedHead();

        @Nullable Resource<Model> blockBlackCandleCake();

        @Nullable Resource<Model> blockBlackCandleCakeLit();

        @Nullable Resource<Model> blockBlackCandleFourCandles();

        @Nullable Resource<Model> blockBlackCandleFourCandlesLit();

        @Nullable Resource<Model> blockBlackCandleOneCandle();

        @Nullable Resource<Model> blockBlackCandleOneCandleLit();

        @Nullable Resource<Model> blockBlackCandleThreeCandles();

        @Nullable Resource<Model> blockBlackCandleThreeCandlesLit();

        @Nullable Resource<Model> blockBlackCandleTwoCandles();

        @Nullable Resource<Model> blockBlackCandleTwoCandlesLit();

        @Nullable Resource<Model> blockBlackCarpet();

        @Nullable Resource<Model> blockBlackConcrete();

        @Nullable Resource<Model> blockBlackConcretePowder();

        @Nullable Resource<Model> blockBlackConcreteSlab();

        @Nullable Resource<Model> blockBlackConcreteSlabTop();

        @Nullable Resource<Model> blockBlackConcreteStairs();

        @Nullable Resource<Model> blockBlackConcreteStairsInner();

        @Nullable Resource<Model> blockBlackConcreteStairsOuter();

        @Nullable Resource<Model> blockBlackGlazedTerracotta();

        @Nullable Resource<Model> blockBlackShulkerBox();

        @Nullable Resource<Model> blockBlackStainedGlass();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlackStainedGlassPanePost();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlackTerracotta();

        @Nullable Resource<Model> blockBlackWool();

        @Nullable Resource<Model> blockBlackWoolSlab();

        @Nullable Resource<Model> blockBlackWoolSlabTop();

        @Nullable Resource<Model> blockBlackWoolStairs();

        @Nullable Resource<Model> blockBlackWoolStairsInner();

        @Nullable Resource<Model> blockBlackWoolStairsOuter();

        @Nullable Resource<Model> blockBlackstone();

        @Nullable Resource<Model> blockBlackstoneSlab();

        @Nullable Resource<Model> blockBlackstoneSlabTop();

        @Nullable Resource<Model> blockBlackstoneStairs();

        @Nullable Resource<Model> blockBlackstoneStairsInner();

        @Nullable Resource<Model> blockBlackstoneStairsOuter();

        @Nullable Resource<Model> blockBlackstoneWallInventory();

        @Nullable Resource<Model> blockBlackstoneWallPost();

        @Nullable Resource<Model> blockBlackstoneWallSide();

        @Nullable Resource<Model> blockBlackstoneWallSideTall();

        @Nullable Resource<Model> blockBlastFurnace();

        @Nullable Resource<Model> blockBlastFurnaceOn();

        @Nullable Resource<Model> blockBlock();

        @Nullable Resource<Model> blockBlueBedFoot();

        @Nullable Resource<Model> blockBlueBedHead();

        @Nullable Resource<Model> blockBlueCandleCake();

        @Nullable Resource<Model> blockBlueCandleCakeLit();

        @Nullable Resource<Model> blockBlueCandleFourCandles();

        @Nullable Resource<Model> blockBlueCandleFourCandlesLit();

        @Nullable Resource<Model> blockBlueCandleOneCandle();

        @Nullable Resource<Model> blockBlueCandleOneCandleLit();

        @Nullable Resource<Model> blockBlueCandleThreeCandles();

        @Nullable Resource<Model> blockBlueCandleThreeCandlesLit();

        @Nullable Resource<Model> blockBlueCandleTwoCandles();

        @Nullable Resource<Model> blockBlueCandleTwoCandlesLit();

        @Nullable Resource<Model> blockBlueCarpet();

        @Nullable Resource<Model> blockBlueConcrete();

        @Nullable Resource<Model> blockBlueConcretePowder();

        @Nullable Resource<Model> blockBlueConcreteSlab();

        @Nullable Resource<Model> blockBlueConcreteSlabTop();

        @Nullable Resource<Model> blockBlueConcreteStairs();

        @Nullable Resource<Model> blockBlueConcreteStairsInner();

        @Nullable Resource<Model> blockBlueConcreteStairsOuter();

        @Nullable Resource<Model> blockBlueGlazedTerracotta();

        @Nullable Resource<Model> blockBlueIce();

        @Nullable Resource<Model> blockBlueOrchid();

        @Nullable Resource<Model> blockBlueShulkerBox();

        @Nullable Resource<Model> blockBlueStainedGlass();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlueTerracotta();

        @Nullable Resource<Model> blockBlueWool();

        @Nullable Resource<Model> blockBlueWoolSlab();

        @Nullable Resource<Model> blockBlueWoolSlabTop();

        @Nullable Resource<Model> blockBlueWoolStairs();

        @Nullable Resource<Model> blockBlueWoolStairsInner();

        @Nullable Resource<Model> blockBlueWoolStairsOuter();

        @Nullable Resource<Model> blockBoneBlock();

        @Nullable Resource<Model> blockBookshelf();

        @Nullable Resource<Model> blockBrainCoral();

        @Nullable Resource<Model> blockBrainCoralBlock();

        @Nullable Resource<Model> blockBrainCoralFan();

        @Nullable Resource<Model> blockBrainCoralWallFan();

        @Nullable Resource<Model> blockBrewingStand();

        @Nullable Resource<Model> blockBrewingStandBottle0();

        @Nullable Resource<Model> blockBrewingStandBottle1();

        @Nullable Resource<Model> blockBrewingStandBottle2();

        @Nullable Resource<Model> blockBrewingStandEmpty0();

        @Nullable Resource<Model> blockBrewingStandEmpty1();

        @Nullable Resource<Model> blockBrewingStandEmpty2();

        @Nullable Resource<Model> blockBrickSlab();

        @Nullable Resource<Model> blockBrickSlabTop();

        @Nullable Resource<Model> blockBrickStairs();

        @Nullable Resource<Model> blockBrickStairsInner();

        @Nullable Resource<Model> blockBrickStairsOuter();

        @Nullable Resource<Model> blockBrickWallInventory();

        @Nullable Resource<Model> blockBrickWallPost();

        @Nullable Resource<Model> blockBrickWallSide();

        @Nullable Resource<Model> blockBrickWallSideTall();

        @Nullable Resource<Model> blockBricks();

        @Nullable Resource<Model> blockBrittleIce0();

        @Nullable Resource<Model> blockBrittleIce1();

        @Nullable Resource<Model> blockBrittleIce2();

        @Nullable Resource<Model> blockBrittleIce3();

        @Nullable Resource<Model> blockBrownBedFoot();

        @Nullable Resource<Model> blockBrownBedHead();

        @Nullable Resource<Model> blockBrownCandleCake();

        @Nullable Resource<Model> blockBrownCandleCakeLit();

        @Nullable Resource<Model> blockBrownCandleFourCandles();

        @Nullable Resource<Model> blockBrownCandleFourCandlesLit();

        @Nullable Resource<Model> blockBrownCandleOneCandle();

        @Nullable Resource<Model> blockBrownCandleOneCandleLit();

        @Nullable Resource<Model> blockBrownCandleThreeCandles();

        @Nullable Resource<Model> blockBrownCandleThreeCandlesLit();

        @Nullable Resource<Model> blockBrownCandleTwoCandles();

        @Nullable Resource<Model> blockBrownCandleTwoCandlesLit();

        @Nullable Resource<Model> blockBrownCarpet();

        @Nullable Resource<Model> blockBrownConcrete();

        @Nullable Resource<Model> blockBrownConcretePowder();

        @Nullable Resource<Model> blockBrownConcreteSlab();

        @Nullable Resource<Model> blockBrownConcreteSlabTop();

        @Nullable Resource<Model> blockBrownConcreteStairs();

        @Nullable Resource<Model> blockBrownConcreteStairsInner();

        @Nullable Resource<Model> blockBrownConcreteStairsOuter();

        @Nullable Resource<Model> blockBrownGlazedTerracotta();

        @Nullable Resource<Model> blockBrownMushroom();

        @Nullable Resource<Model> blockBrownMushroomBlock();

        @Nullable Resource<Model> blockBrownMushroomBlockInventory();

        @Nullable Resource<Model> blockBrownShulkerBox();

        @Nullable Resource<Model> blockBrownStainedGlass();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBrownStainedGlassPanePost();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSide();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBrownTerracotta();

        @Nullable Resource<Model> blockBrownWool();

        @Nullable Resource<Model> blockBrownWoolSlab();

        @Nullable Resource<Model> blockBrownWoolSlabTop();

        @Nullable Resource<Model> blockBrownWoolStairs();

        @Nullable Resource<Model> blockBrownWoolStairsInner();

        @Nullable Resource<Model> blockBrownWoolStairsOuter();

        @Nullable Resource<Model> blockBubbleCoral();

        @Nullable Resource<Model> blockBubbleCoralBlock();

        @Nullable Resource<Model> blockBubbleCoralFan();

        @Nullable Resource<Model> blockBubbleCoralWallFan();

        @Nullable Resource<Model> blockBuddingAmethyst();

        @Nullable Resource<Model> blockBush();

        @Nullable Resource<Model> blockButton();

        @Nullable Resource<Model> blockButtonInventory();

        @Nullable Resource<Model> blockButtonPressed();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCactusFlower();

        @Nullable Resource<Model> blockCake();

        @Nullable Resource<Model> blockCakeSlice1();

        @Nullable Resource<Model> blockCakeSlice2();

        @Nullable Resource<Model> blockCakeSlice3();

        @Nullable Resource<Model> blockCakeSlice4();

        @Nullable Resource<Model> blockCakeSlice5();

        @Nullable Resource<Model> blockCakeSlice6();

        @Nullable Resource<Model> blockCalcite();

        @Nullable Resource<Model> blockCalcitePillar();

        @Nullable Resource<Model> blockCalcitePillarHorizontal();

        @Nullable Resource<Model> blockCalciteSlab();

        @Nullable Resource<Model> blockCalciteSlabTop();

        @Nullable Resource<Model> blockCalciteStairs();

        @Nullable Resource<Model> blockCalciteStairsInner();

        @Nullable Resource<Model> blockCalciteStairsOuter();

        @Nullable Resource<Model> blockCalciteWallInventory();

        @Nullable Resource<Model> blockCalciteWallPost();

        @Nullable Resource<Model> blockCalciteWallSide();

        @Nullable Resource<Model> blockCalciteWallSideTall();

        @Nullable Resource<Model> blockCalibratedSculkSensor();

        @Nullable Resource<Model> blockCalibratedSculkSensorActive();

        @Nullable Resource<Model> blockCalibratedSculkSensorInactive();

        @Nullable Resource<Model> blockCampfire();

        @Nullable Resource<Model> blockCampfireOff();

        @Nullable Resource<Model> blockCandleCake();

        @Nullable Resource<Model> blockCandleCakeLit();

        @Nullable Resource<Model> blockCandleFourCandles();

        @Nullable Resource<Model> blockCandleFourCandlesLit();

        @Nullable Resource<Model> blockCandleOneCandle();

        @Nullable Resource<Model> blockCandleOneCandleLit();

        @Nullable Resource<Model> blockCandleThreeCandles();

        @Nullable Resource<Model> blockCandleThreeCandlesLit();

        @Nullable Resource<Model> blockCandleTwoCandles();

        @Nullable Resource<Model> blockCandleTwoCandlesLit();

        @Nullable Resource<Model> blockCarpet();

        @Nullable Resource<Model> blockCarrotsStage0();

        @Nullable Resource<Model> blockCarrotsStage1();

        @Nullable Resource<Model> blockCarrotsStage2();

        @Nullable Resource<Model> blockCarrotsStage3();

        @Nullable Resource<Model> blockCartographyTable();

        @Nullable Resource<Model> blockCarvedPumpkin();

        @Nullable Resource<Model> blockCauldron();

        @Nullable Resource<Model> blockCaveVines();

        @Nullable Resource<Model> blockCaveVinesLit();

        @Nullable Resource<Model> blockCaveVinesPlant();

        @Nullable Resource<Model> blockCaveVinesPlantLit();

        @Nullable Resource<Model> blockChainCommandBlock();

        @Nullable Resource<Model> blockChainCommandBlockConditional();

        @Nullable Resource<Model> blockCherryButton();

        @Nullable Resource<Model> blockCherryButtonInventory();

        @Nullable Resource<Model> blockCherryButtonPressed();

        @Nullable Resource<Model> blockCherryDoorBottomLeft();

        @Nullable Resource<Model> blockCherryDoorBottomLeftOpen();

        @Nullable Resource<Model> blockCherryDoorBottomRight();

        @Nullable Resource<Model> blockCherryDoorBottomRightOpen();

        @Nullable Resource<Model> blockCherryDoorTopLeft();

        @Nullable Resource<Model> blockCherryDoorTopLeftOpen();

        @Nullable Resource<Model> blockCherryDoorTopRight();

        @Nullable Resource<Model> blockCherryDoorTopRightOpen();

        @Nullable Resource<Model> blockCherryFenceGate();

        @Nullable Resource<Model> blockCherryFenceGateOpen();

        @Nullable Resource<Model> blockCherryFenceGateWall();

        @Nullable Resource<Model> blockCherryFenceGateWallOpen();

        @Nullable Resource<Model> blockCherryFenceInventory();

        @Nullable Resource<Model> blockCherryFencePost();

        @Nullable Resource<Model> blockCherryFenceSide();

        @Nullable Resource<Model> blockCherryHangingSignAttachedRot0();

        @Nullable Resource<Model> blockCherryHangingSignAttachedRot1();

        @Nullable Resource<Model> blockCherryHangingSignAttachedRot2();

        @Nullable Resource<Model> blockCherryHangingSignAttachedRot3();

        @Nullable Resource<Model> blockCherryHangingSignRot0();

        @Nullable Resource<Model> blockCherryHangingSignRot1();

        @Nullable Resource<Model> blockCherryHangingSignRot2();

        @Nullable Resource<Model> blockCherryHangingSignRot3();

        @Nullable Resource<Model> blockCherryLeaves();

        @Nullable Resource<Model> blockCherryLog();

        @Nullable Resource<Model> blockCherryLogX();

        @Nullable Resource<Model> blockCherryLogY();

        @Nullable Resource<Model> blockCherryLogZ();

        @Nullable Resource<Model> blockCherryPlanks();

        @Nullable Resource<Model> blockCherryPressurePlate();

        @Nullable Resource<Model> blockCherryPressurePlateDown();

        @Nullable Resource<Model> blockCherrySapling();

        @Nullable Resource<Model> blockCherryShelf();

        @Nullable Resource<Model> blockCherryShelfCenter();

        @Nullable Resource<Model> blockCherryShelfInventory();

        @Nullable Resource<Model> blockCherryShelfLeft();

        @Nullable Resource<Model> blockCherryShelfRight();

        @Nullable Resource<Model> blockCherryShelfUnconnected();

        @Nullable Resource<Model> blockCherryShelfUnpowered();

        @Nullable Resource<Model> blockCherrySignRot0();

        @Nullable Resource<Model> blockCherrySignRot1();

        @Nullable Resource<Model> blockCherrySignRot2();

        @Nullable Resource<Model> blockCherrySignRot3();

        @Nullable Resource<Model> blockCherrySlab();

        @Nullable Resource<Model> blockCherrySlabTop();

        @Nullable Resource<Model> blockCherryStairs();

        @Nullable Resource<Model> blockCherryStairsInner();

        @Nullable Resource<Model> blockCherryStairsOuter();

        @Nullable Resource<Model> blockCherryTrapdoorBottom();

        @Nullable Resource<Model> blockCherryTrapdoorOpen();

        @Nullable Resource<Model> blockCherryTrapdoorTop();

        @Nullable Resource<Model> blockCherryWallHangingSign();

        @Nullable Resource<Model> blockCherryWallSign();

        @Nullable Resource<Model> blockCherryWood();

        @Nullable Resource<Model> blockChest();

        @Nullable Resource<Model> blockChippedAnvil();

        @Nullable Resource<Model> blockChiseledBookshelf();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomLeft();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomMid();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomRight();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopLeft();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopMid();

        @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopRight();

        @Nullable Resource<Model> blockChiseledBookshelfInventory();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomLeft();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomMid();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomRight();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopLeft();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopMid();

        @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopRight();

        @Nullable Resource<Model> blockChiseledCinnabar();

        @Nullable Resource<Model> blockChiseledCopper();

        @Nullable Resource<Model> blockChiseledDeepslate();

        @Nullable Resource<Model> blockChiseledNetherBricks();

        @Nullable Resource<Model> blockChiseledPackedIce();

        @Nullable Resource<Model> blockChiseledPolishedBlackstone();

        @Nullable Resource<Model> blockChiseledQuartzBlock();

        @Nullable Resource<Model> blockChiseledRedSandstone();

        @Nullable Resource<Model> blockChiseledResinBricks();

        @Nullable Resource<Model> blockChiseledSandstone();

        @Nullable Resource<Model> blockChiseledSoulshale();

        @Nullable Resource<Model> blockChiseledStoneBricks();

        @Nullable Resource<Model> blockChiseledSulfur();

        @Nullable Resource<Model> blockChiseledTuff();

        @Nullable Resource<Model> blockChiseledTuffBricks();

        @Nullable Resource<Model> blockChorusFlower();

        @Nullable Resource<Model> blockChorusFlowerDead();

        @Nullable Resource<Model> blockChorusPlant();

        @Nullable Resource<Model> blockChorusPlantNoside();

        @Nullable Resource<Model> blockChorusPlantNoside1();

        @Nullable Resource<Model> blockChorusPlantNoside2();

        @Nullable Resource<Model> blockChorusPlantNoside3();

        @Nullable Resource<Model> blockChorusPlantSide();

        @Nullable Resource<Model> blockCinnabar();

        @Nullable Resource<Model> blockCinnabarBrickSlab();

        @Nullable Resource<Model> blockCinnabarBrickSlabTop();

        @Nullable Resource<Model> blockCinnabarBrickStairs();

        @Nullable Resource<Model> blockCinnabarBrickStairsInner();

        @Nullable Resource<Model> blockCinnabarBrickStairsOuter();

        @Nullable Resource<Model> blockCinnabarBrickWallInventory();

        @Nullable Resource<Model> blockCinnabarBrickWallPost();

        @Nullable Resource<Model> blockCinnabarBrickWallSide();

        @Nullable Resource<Model> blockCinnabarBrickWallSideTall();

        @Nullable Resource<Model> blockCinnabarBricks();

        @Nullable Resource<Model> blockCinnabarSlab();

        @Nullable Resource<Model> blockCinnabarSlabTop();

        @Nullable Resource<Model> blockCinnabarStairs();

        @Nullable Resource<Model> blockCinnabarStairsInner();

        @Nullable Resource<Model> blockCinnabarStairsOuter();

        @Nullable Resource<Model> blockCinnabarWallInventory();

        @Nullable Resource<Model> blockCinnabarWallPost();

        @Nullable Resource<Model> blockCinnabarWallSide();

        @Nullable Resource<Model> blockCinnabarWallSideTall();

        @Nullable Resource<Model> blockClay();

        @Nullable Resource<Model> blockClosedEyeblossom();

        @Nullable Resource<Model> blockCoalBlock();

        @Nullable Resource<Model> blockCoalOre();

        @Nullable Resource<Model> blockCoarseDirt();

        @Nullable Resource<Model> blockCobbledDeepslate();

        @Nullable Resource<Model> blockCobbledDeepslateSlab();

        @Nullable Resource<Model> blockCobbledDeepslateSlabTop();

        @Nullable Resource<Model> blockCobbledDeepslateStairs();

        @Nullable Resource<Model> blockCobbledDeepslateStairsInner();

        @Nullable Resource<Model> blockCobbledDeepslateStairsOuter();

        @Nullable Resource<Model> blockCobbledDeepslateWallInventory();

        @Nullable Resource<Model> blockCobbledDeepslateWallPost();

        @Nullable Resource<Model> blockCobbledDeepslateWallSide();

        @Nullable Resource<Model> blockCobbledDeepslateWallSideTall();

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneSlab();

        @Nullable Resource<Model> blockCobblestoneSlabTop();

        @Nullable Resource<Model> blockCobblestoneStairs();

        @Nullable Resource<Model> blockCobblestoneStairsInner();

        @Nullable Resource<Model> blockCobblestoneStairsOuter();

        @Nullable Resource<Model> blockCobblestoneWallInventory();

        @Nullable Resource<Model> blockCobblestoneWallPost();

        @Nullable Resource<Model> blockCobblestoneWallSide();

        @Nullable Resource<Model> blockCobblestoneWallSideTall();

        @Nullable Resource<Model> blockCobweb();

        @Nullable Resource<Model> blockCocoaStage0();

        @Nullable Resource<Model> blockCocoaStage1();

        @Nullable Resource<Model> blockCocoaStage2();

        @Nullable Resource<Model> blockCommandBlock();

        @Nullable Resource<Model> blockCommandBlockConditional();

        @Nullable Resource<Model> blockComparator();

        @Nullable Resource<Model> blockComparatorOn();

        @Nullable Resource<Model> blockComparatorOnSubtract();

        @Nullable Resource<Model> blockComparatorSubtract();

        @Nullable Resource<Model> blockComposter();

        @Nullable Resource<Model> blockComposterContents1();

        @Nullable Resource<Model> blockComposterContents2();

        @Nullable Resource<Model> blockComposterContents3();

        @Nullable Resource<Model> blockComposterContents4();

        @Nullable Resource<Model> blockComposterContents5();

        @Nullable Resource<Model> blockComposterContents6();

        @Nullable Resource<Model> blockComposterContents7();

        @Nullable Resource<Model> blockComposterContentsReady();

        @Nullable Resource<Model> blockConduit();

        @Nullable Resource<Model> blockCopperBarsCap();

        @Nullable Resource<Model> blockCopperBarsCapAlt();

        @Nullable Resource<Model> blockCopperBarsPost();

        @Nullable Resource<Model> blockCopperBarsPostEnds();

        @Nullable Resource<Model> blockCopperBarsSide();

        @Nullable Resource<Model> blockCopperBarsSideAlt();

        @Nullable Resource<Model> blockCopperBlock();

        @Nullable Resource<Model> blockCopperBulb();

        @Nullable Resource<Model> blockCopperBulbLit();

        @Nullable Resource<Model> blockCopperBulbLitPowered();

        @Nullable Resource<Model> blockCopperBulbPowered();

        @Nullable Resource<Model> blockCopperChain();

        @Nullable Resource<Model> blockCopperChest();

        @Nullable Resource<Model> blockCopperDoorBottomLeft();

        @Nullable Resource<Model> blockCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockCopperDoorBottomRight();

        @Nullable Resource<Model> blockCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockCopperDoorTopLeft();

        @Nullable Resource<Model> blockCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockCopperDoorTopRight();

        @Nullable Resource<Model> blockCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockCopperGolemStatue();

        @Nullable Resource<Model> blockCopperGrate();

        @Nullable Resource<Model> blockCopperLantern();

        @Nullable Resource<Model> blockCopperLanternHanging();

        @Nullable Resource<Model> blockCopperOre();

        @Nullable Resource<Model> blockCopperTorch();

        @Nullable Resource<Model> blockCopperTrapdoorBottom();

        @Nullable Resource<Model> blockCopperTrapdoorOpen();

        @Nullable Resource<Model> blockCopperTrapdoorTop();

        @Nullable Resource<Model> blockCopperWallTorch();

        @Nullable Resource<Model> blockCoralFan();

        @Nullable Resource<Model> blockCoralWallFan();

        @Nullable Resource<Model> blockCornflower();

        @Nullable Resource<Model> blockCrackedDeepslateBricks();

        @Nullable Resource<Model> blockCrackedDeepslateTiles();

        @Nullable Resource<Model> blockCrackedNetherBricks();

        @Nullable Resource<Model> blockCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> blockCrackedStoneBricks();

        @Nullable Resource<Model> blockCrafter();

        @Nullable Resource<Model> blockCrafterCrafting();

        @Nullable Resource<Model> blockCrafterCraftingTriggered();

        @Nullable Resource<Model> blockCrafterTriggered();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCreakingHeart();

        @Nullable Resource<Model> blockCreakingHeartAwake();

        @Nullable Resource<Model> blockCreakingHeartAwakeHorizontal();

        @Nullable Resource<Model> blockCreakingHeartDormant();

        @Nullable Resource<Model> blockCreakingHeartDormantHorizontal();

        @Nullable Resource<Model> blockCreakingHeartHorizontal();

        @Nullable Resource<Model> blockCrimsonButton();

        @Nullable Resource<Model> blockCrimsonButtonInventory();

        @Nullable Resource<Model> blockCrimsonButtonPressed();

        @Nullable Resource<Model> blockCrimsonDoorBottomLeft();

        @Nullable Resource<Model> blockCrimsonDoorBottomLeftOpen();

        @Nullable Resource<Model> blockCrimsonDoorBottomRight();

        @Nullable Resource<Model> blockCrimsonDoorBottomRightOpen();

        @Nullable Resource<Model> blockCrimsonDoorTopLeft();

        @Nullable Resource<Model> blockCrimsonDoorTopLeftOpen();

        @Nullable Resource<Model> blockCrimsonDoorTopRight();

        @Nullable Resource<Model> blockCrimsonDoorTopRightOpen();

        @Nullable Resource<Model> blockCrimsonFenceGate();

        @Nullable Resource<Model> blockCrimsonFenceGateOpen();

        @Nullable Resource<Model> blockCrimsonFenceGateWall();

        @Nullable Resource<Model> blockCrimsonFenceGateWallOpen();

        @Nullable Resource<Model> blockCrimsonFenceInventory();

        @Nullable Resource<Model> blockCrimsonFencePost();

        @Nullable Resource<Model> blockCrimsonFenceSide();

        @Nullable Resource<Model> blockCrimsonFungus();

        @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot0();

        @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot1();

        @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot2();

        @Nullable Resource<Model> blockCrimsonHangingSignAttachedRot3();

        @Nullable Resource<Model> blockCrimsonHangingSignRot0();

        @Nullable Resource<Model> blockCrimsonHangingSignRot1();

        @Nullable Resource<Model> blockCrimsonHangingSignRot2();

        @Nullable Resource<Model> blockCrimsonHangingSignRot3();

        @Nullable Resource<Model> blockCrimsonHyphae();

        @Nullable Resource<Model> blockCrimsonNylium();

        @Nullable Resource<Model> blockCrimsonPlanks();

        @Nullable Resource<Model> blockCrimsonPressurePlate();

        @Nullable Resource<Model> blockCrimsonPressurePlateDown();

        @Nullable Resource<Model> blockCrimsonRoots();

        @Nullable Resource<Model> blockCrimsonShelf();

        @Nullable Resource<Model> blockCrimsonShelfCenter();

        @Nullable Resource<Model> blockCrimsonShelfInventory();

        @Nullable Resource<Model> blockCrimsonShelfLeft();

        @Nullable Resource<Model> blockCrimsonShelfRight();

        @Nullable Resource<Model> blockCrimsonShelfUnconnected();

        @Nullable Resource<Model> blockCrimsonShelfUnpowered();

        @Nullable Resource<Model> blockCrimsonSignRot0();

        @Nullable Resource<Model> blockCrimsonSignRot1();

        @Nullable Resource<Model> blockCrimsonSignRot2();

        @Nullable Resource<Model> blockCrimsonSignRot3();

        @Nullable Resource<Model> blockCrimsonSlab();

        @Nullable Resource<Model> blockCrimsonSlabTop();

        @Nullable Resource<Model> blockCrimsonStairs();

        @Nullable Resource<Model> blockCrimsonStairsInner();

        @Nullable Resource<Model> blockCrimsonStairsOuter();

        @Nullable Resource<Model> blockCrimsonStem();

        @Nullable Resource<Model> blockCrimsonTrapdoorBottom();

        @Nullable Resource<Model> blockCrimsonTrapdoorOpen();

        @Nullable Resource<Model> blockCrimsonTrapdoorTop();

        @Nullable Resource<Model> blockCrimsonWallHangingSign();

        @Nullable Resource<Model> blockCrimsonWallSign();

        @Nullable Resource<Model> blockCrop();

        @Nullable Resource<Model> blockCross();

        @Nullable Resource<Model> blockCrossEmissive();

        @Nullable Resource<Model> blockCryingObsidian();

        @Nullable Resource<Model> blockCube();

        @Nullable Resource<Model> blockCubeAll();

        @Nullable Resource<Model> blockCubeAllInnerFaces();

        @Nullable Resource<Model> blockCubeBottomTop();

        @Nullable Resource<Model> blockCubeBottomTopInnerFaces();

        @Nullable Resource<Model> blockCubeColumn();

        @Nullable Resource<Model> blockCubeColumnHorizontal();

        @Nullable Resource<Model> blockCubeColumnMirrored();

        @Nullable Resource<Model> blockCubeColumnUvLockedX();

        @Nullable Resource<Model> blockCubeColumnUvLockedY();

        @Nullable Resource<Model> blockCubeColumnUvLockedZ();

        @Nullable Resource<Model> blockCubeDirectional();

        @Nullable Resource<Model> blockCubeMirrored();

        @Nullable Resource<Model> blockCubeMirroredAll();

        @Nullable Resource<Model> blockCubeNorthWestMirrored();

        @Nullable Resource<Model> blockCubeNorthWestMirroredAll();

        @Nullable Resource<Model> blockCustomFenceInventory();

        @Nullable Resource<Model> blockCustomFencePost();

        @Nullable Resource<Model> blockCustomFenceSideEast();

        @Nullable Resource<Model> blockCustomFenceSideNorth();

        @Nullable Resource<Model> blockCustomFenceSideSouth();

        @Nullable Resource<Model> blockCustomFenceSideWest();

        @Nullable Resource<Model> blockCutCopper();

        @Nullable Resource<Model> blockCutCopperSlab();

        @Nullable Resource<Model> blockCutCopperSlabTop();

        @Nullable Resource<Model> blockCutCopperStairs();

        @Nullable Resource<Model> blockCutCopperStairsInner();

        @Nullable Resource<Model> blockCutCopperStairsOuter();

        @Nullable Resource<Model> blockCutRedSandstone();

        @Nullable Resource<Model> blockCutRedSandstoneSlab();

        @Nullable Resource<Model> blockCutRedSandstoneSlabTop();

        @Nullable Resource<Model> blockCutSandstone();

        @Nullable Resource<Model> blockCutSandstoneSlab();

        @Nullable Resource<Model> blockCutSandstoneSlabTop();

        @Nullable Resource<Model> blockCyanBedFoot();

        @Nullable Resource<Model> blockCyanBedHead();

        @Nullable Resource<Model> blockCyanCandleCake();

        @Nullable Resource<Model> blockCyanCandleCakeLit();

        @Nullable Resource<Model> blockCyanCandleFourCandles();

        @Nullable Resource<Model> blockCyanCandleFourCandlesLit();

        @Nullable Resource<Model> blockCyanCandleOneCandle();

        @Nullable Resource<Model> blockCyanCandleOneCandleLit();

        @Nullable Resource<Model> blockCyanCandleThreeCandles();

        @Nullable Resource<Model> blockCyanCandleThreeCandlesLit();

        @Nullable Resource<Model> blockCyanCandleTwoCandles();

        @Nullable Resource<Model> blockCyanCandleTwoCandlesLit();

        @Nullable Resource<Model> blockCyanCarpet();

        @Nullable Resource<Model> blockCyanConcrete();

        @Nullable Resource<Model> blockCyanConcretePowder();

        @Nullable Resource<Model> blockCyanConcreteSlab();

        @Nullable Resource<Model> blockCyanConcreteSlabTop();

        @Nullable Resource<Model> blockCyanConcreteStairs();

        @Nullable Resource<Model> blockCyanConcreteStairsInner();

        @Nullable Resource<Model> blockCyanConcreteStairsOuter();

        @Nullable Resource<Model> blockCyanGlazedTerracotta();

        @Nullable Resource<Model> blockCyanShulkerBox();

        @Nullable Resource<Model> blockCyanStainedGlass();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNoside();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockCyanStainedGlassPanePost();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSide();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockCyanTerracotta();

        @Nullable Resource<Model> blockCyanWool();

        @Nullable Resource<Model> blockCyanWoolSlab();

        @Nullable Resource<Model> blockCyanWoolSlabTop();

        @Nullable Resource<Model> blockCyanWoolStairs();

        @Nullable Resource<Model> blockCyanWoolStairsInner();

        @Nullable Resource<Model> blockCyanWoolStairsOuter();

        @Nullable Resource<Model> blockDamagedAnvil();

        @Nullable Resource<Model> blockDandelion();

        @Nullable Resource<Model> blockDarkOakButton();

        @Nullable Resource<Model> blockDarkOakButtonInventory();

        @Nullable Resource<Model> blockDarkOakButtonPressed();

        @Nullable Resource<Model> blockDarkOakDoorBottomLeft();

        @Nullable Resource<Model> blockDarkOakDoorBottomLeftOpen();

        @Nullable Resource<Model> blockDarkOakDoorBottomRight();

        @Nullable Resource<Model> blockDarkOakDoorBottomRightOpen();

        @Nullable Resource<Model> blockDarkOakDoorTopLeft();

        @Nullable Resource<Model> blockDarkOakDoorTopLeftOpen();

        @Nullable Resource<Model> blockDarkOakDoorTopRight();

        @Nullable Resource<Model> blockDarkOakDoorTopRightOpen();

        @Nullable Resource<Model> blockDarkOakFenceGate();

        @Nullable Resource<Model> blockDarkOakFenceGateOpen();

        @Nullable Resource<Model> blockDarkOakFenceGateWall();

        @Nullable Resource<Model> blockDarkOakFenceGateWallOpen();

        @Nullable Resource<Model> blockDarkOakFenceInventory();

        @Nullable Resource<Model> blockDarkOakFencePost();

        @Nullable Resource<Model> blockDarkOakFenceSide();

        @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot0();

        @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot1();

        @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot2();

        @Nullable Resource<Model> blockDarkOakHangingSignAttachedRot3();

        @Nullable Resource<Model> blockDarkOakHangingSignRot0();

        @Nullable Resource<Model> blockDarkOakHangingSignRot1();

        @Nullable Resource<Model> blockDarkOakHangingSignRot2();

        @Nullable Resource<Model> blockDarkOakHangingSignRot3();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakLogHorizontal();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakPressurePlate();

        @Nullable Resource<Model> blockDarkOakPressurePlateDown();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakShelf();

        @Nullable Resource<Model> blockDarkOakShelfCenter();

        @Nullable Resource<Model> blockDarkOakShelfInventory();

        @Nullable Resource<Model> blockDarkOakShelfLeft();

        @Nullable Resource<Model> blockDarkOakShelfRight();

        @Nullable Resource<Model> blockDarkOakShelfUnconnected();

        @Nullable Resource<Model> blockDarkOakShelfUnpowered();

        @Nullable Resource<Model> blockDarkOakSignRot0();

        @Nullable Resource<Model> blockDarkOakSignRot1();

        @Nullable Resource<Model> blockDarkOakSignRot2();

        @Nullable Resource<Model> blockDarkOakSignRot3();

        @Nullable Resource<Model> blockDarkOakSlab();

        @Nullable Resource<Model> blockDarkOakSlabTop();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakStairsInner();

        @Nullable Resource<Model> blockDarkOakStairsOuter();

        @Nullable Resource<Model> blockDarkOakTrapdoorBottom();

        @Nullable Resource<Model> blockDarkOakTrapdoorOpen();

        @Nullable Resource<Model> blockDarkOakTrapdoorTop();

        @Nullable Resource<Model> blockDarkOakWallHangingSign();

        @Nullable Resource<Model> blockDarkOakWallSign();

        @Nullable Resource<Model> blockDarkOakWood();

        @Nullable Resource<Model> blockDarkPrismarine();

        @Nullable Resource<Model> blockDarkPrismarineSlab();

        @Nullable Resource<Model> blockDarkPrismarineSlabTop();

        @Nullable Resource<Model> blockDarkPrismarineStairs();

        @Nullable Resource<Model> blockDarkPrismarineStairsInner();

        @Nullable Resource<Model> blockDarkPrismarineStairsOuter();

        @Nullable Resource<Model> blockDaylightDetector();

        @Nullable Resource<Model> blockDaylightDetectorInverted();

        @Nullable Resource<Model> blockDeadBrainCoral();

        @Nullable Resource<Model> blockDeadBrainCoralBlock();

        @Nullable Resource<Model> blockDeadBrainCoralFan();

        @Nullable Resource<Model> blockDeadBrainCoralWallFan();

        @Nullable Resource<Model> blockDeadBubbleCoral();

        @Nullable Resource<Model> blockDeadBubbleCoralBlock();

        @Nullable Resource<Model> blockDeadBubbleCoralFan();

        @Nullable Resource<Model> blockDeadBubbleCoralWallFan();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDeadFireCoral();

        @Nullable Resource<Model> blockDeadFireCoralBlock();

        @Nullable Resource<Model> blockDeadFireCoralFan();

        @Nullable Resource<Model> blockDeadFireCoralWallFan();

        @Nullable Resource<Model> blockDeadHornCoral();

        @Nullable Resource<Model> blockDeadHornCoralBlock();

        @Nullable Resource<Model> blockDeadHornCoralFan();

        @Nullable Resource<Model> blockDeadHornCoralWallFan();

        @Nullable Resource<Model> blockDeadSeaPickle();

        @Nullable Resource<Model> blockDeadTubeCoral();

        @Nullable Resource<Model> blockDeadTubeCoralBlock();

        @Nullable Resource<Model> blockDeadTubeCoralFan();

        @Nullable Resource<Model> blockDeadTubeCoralWallFan();

        @Nullable Resource<Model> blockDecoratedPot();

        @Nullable Resource<Model> blockDeepslate();

        @Nullable Resource<Model> blockDeepslateBrickSlab();

        @Nullable Resource<Model> blockDeepslateBrickSlabTop();

        @Nullable Resource<Model> blockDeepslateBrickStairs();

        @Nullable Resource<Model> blockDeepslateBrickStairsInner();

        @Nullable Resource<Model> blockDeepslateBrickStairsOuter();

        @Nullable Resource<Model> blockDeepslateBrickWallInventory();

        @Nullable Resource<Model> blockDeepslateBrickWallPost();

        @Nullable Resource<Model> blockDeepslateBrickWallSide();

        @Nullable Resource<Model> blockDeepslateBrickWallSideTall();

        @Nullable Resource<Model> blockDeepslateBricks();

        @Nullable Resource<Model> blockDeepslateCoalOre();

        @Nullable Resource<Model> blockDeepslateCopperOre();

        @Nullable Resource<Model> blockDeepslateDiamondOre();

        @Nullable Resource<Model> blockDeepslateEmeraldOre();

        @Nullable Resource<Model> blockDeepslateGoldOre();

        @Nullable Resource<Model> blockDeepslateIronOre();

        @Nullable Resource<Model> blockDeepslateLapisOre();

        @Nullable Resource<Model> blockDeepslateMirrored();

        @Nullable Resource<Model> blockDeepslateRedstoneOre();

        @Nullable Resource<Model> blockDeepslateTileSlab();

        @Nullable Resource<Model> blockDeepslateTileSlabTop();

        @Nullable Resource<Model> blockDeepslateTileStairs();

        @Nullable Resource<Model> blockDeepslateTileStairsInner();

        @Nullable Resource<Model> blockDeepslateTileStairsOuter();

        @Nullable Resource<Model> blockDeepslateTileWallInventory();

        @Nullable Resource<Model> blockDeepslateTileWallPost();

        @Nullable Resource<Model> blockDeepslateTileWallSide();

        @Nullable Resource<Model> blockDeepslateTileWallSideTall();

        @Nullable Resource<Model> blockDeepslateTiles();

        @Nullable Resource<Model> blockDetectorRail();

        @Nullable Resource<Model> blockDetectorRailOn();

        @Nullable Resource<Model> blockDetectorRailOnRaisedNe();

        @Nullable Resource<Model> blockDetectorRailOnRaisedSw();

        @Nullable Resource<Model> blockDetectorRailRaisedNe();

        @Nullable Resource<Model> blockDetectorRailRaisedSw();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDiorite();

        @Nullable Resource<Model> blockDioriteSlab();

        @Nullable Resource<Model> blockDioriteSlabTop();

        @Nullable Resource<Model> blockDioriteStairs();

        @Nullable Resource<Model> blockDioriteStairsInner();

        @Nullable Resource<Model> blockDioriteStairsOuter();

        @Nullable Resource<Model> blockDioriteWallInventory();

        @Nullable Resource<Model> blockDioriteWallPost();

        @Nullable Resource<Model> blockDioriteWallSide();

        @Nullable Resource<Model> blockDioriteWallSideTall();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDirtPath();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDispenserVertical();

        @Nullable Resource<Model> blockDoorBottomLeft();

        @Nullable Resource<Model> blockDoorBottomLeftOpen();

        @Nullable Resource<Model> blockDoorBottomRight();

        @Nullable Resource<Model> blockDoorBottomRightOpen();

        @Nullable Resource<Model> blockDoorTopLeft();

        @Nullable Resource<Model> blockDoorTopLeftOpen();

        @Nullable Resource<Model> blockDoorTopRight();

        @Nullable Resource<Model> blockDoorTopRightOpen();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockDriedGhast();

        @Nullable Resource<Model> blockDriedGhastHydration0();

        @Nullable Resource<Model> blockDriedGhastHydration1();

        @Nullable Resource<Model> blockDriedGhastHydration2();

        @Nullable Resource<Model> blockDriedGhastHydration3();

        @Nullable Resource<Model> blockDriedKelpBlock();

        @Nullable Resource<Model> blockDripstoneBlock();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockDropperVertical();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEnchantingTable();

        @Nullable Resource<Model> blockEndGateway();

        @Nullable Resource<Model> blockEndPortal();

        @Nullable Resource<Model> blockEndPortalFrame();

        @Nullable Resource<Model> blockEndPortalFrameFilled();

        @Nullable Resource<Model> blockEndRod();

        @Nullable Resource<Model> blockEndStone();

        @Nullable Resource<Model> blockEndStoneBrickSlab();

        @Nullable Resource<Model> blockEndStoneBrickSlabTop();

        @Nullable Resource<Model> blockEndStoneBrickStairs();

        @Nullable Resource<Model> blockEndStoneBrickStairsInner();

        @Nullable Resource<Model> blockEndStoneBrickStairsOuter();

        @Nullable Resource<Model> blockEndStoneBrickWallInventory();

        @Nullable Resource<Model> blockEndStoneBrickWallPost();

        @Nullable Resource<Model> blockEndStoneBrickWallSide();

        @Nullable Resource<Model> blockEndStoneBrickWallSideTall();

        @Nullable Resource<Model> blockEndStoneBricks();

        @Nullable Resource<Model> blockEnderChest();

        @Nullable Resource<Model> blockExposedChiseledCopper();

        @Nullable Resource<Model> blockExposedCopper();

        @Nullable Resource<Model> blockExposedCopperBarsCap();

        @Nullable Resource<Model> blockExposedCopperBarsCapAlt();

        @Nullable Resource<Model> blockExposedCopperBarsPost();

        @Nullable Resource<Model> blockExposedCopperBarsPostEnds();

        @Nullable Resource<Model> blockExposedCopperBarsSide();

        @Nullable Resource<Model> blockExposedCopperBarsSideAlt();

        @Nullable Resource<Model> blockExposedCopperBulb();

        @Nullable Resource<Model> blockExposedCopperBulbLit();

        @Nullable Resource<Model> blockExposedCopperBulbLitPowered();

        @Nullable Resource<Model> blockExposedCopperBulbPowered();

        @Nullable Resource<Model> blockExposedCopperChain();

        @Nullable Resource<Model> blockExposedCopperChest();

        @Nullable Resource<Model> blockExposedCopperDoorBottomLeft();

        @Nullable Resource<Model> blockExposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockExposedCopperDoorBottomRight();

        @Nullable Resource<Model> blockExposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockExposedCopperDoorTopLeft();

        @Nullable Resource<Model> blockExposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockExposedCopperDoorTopRight();

        @Nullable Resource<Model> blockExposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockExposedCopperGolemStatue();

        @Nullable Resource<Model> blockExposedCopperGrate();

        @Nullable Resource<Model> blockExposedCopperLantern();

        @Nullable Resource<Model> blockExposedCopperLanternHanging();

        @Nullable Resource<Model> blockExposedCopperTrapdoorBottom();

        @Nullable Resource<Model> blockExposedCopperTrapdoorOpen();

        @Nullable Resource<Model> blockExposedCopperTrapdoorTop();

        @Nullable Resource<Model> blockExposedCutCopper();

        @Nullable Resource<Model> blockExposedCutCopperSlab();

        @Nullable Resource<Model> blockExposedCutCopperSlabTop();

        @Nullable Resource<Model> blockExposedCutCopperStairs();

        @Nullable Resource<Model> blockExposedCutCopperStairsInner();

        @Nullable Resource<Model> blockExposedCutCopperStairsOuter();

        @Nullable Resource<Model> blockExposedLightningRod();

        @Nullable Resource<Model> blockFarmland();

        @Nullable Resource<Model> blockFarmlandMoist();

        @Nullable Resource<Model> blockFenceInventory();

        @Nullable Resource<Model> blockFencePost();

        @Nullable Resource<Model> blockFenceSide();

        @Nullable Resource<Model> blockFern();

        @Nullable Resource<Model> blockFireCoral();

        @Nullable Resource<Model> blockFireCoralBlock();

        @Nullable Resource<Model> blockFireCoralFan();

        @Nullable Resource<Model> blockFireCoralWallFan();

        @Nullable Resource<Model> blockFireFloor0();

        @Nullable Resource<Model> blockFireFloor1();

        @Nullable Resource<Model> blockFireSide0();

        @Nullable Resource<Model> blockFireSide1();

        @Nullable Resource<Model> blockFireSideAlt0();

        @Nullable Resource<Model> blockFireSideAlt1();

        @Nullable Resource<Model> blockFireUp0();

        @Nullable Resource<Model> blockFireUp1();

        @Nullable Resource<Model> blockFireUpAlt0();

        @Nullable Resource<Model> blockFireUpAlt1();

        @Nullable Resource<Model> blockFireflyBush();

        @Nullable Resource<Model> blockFletchingTable();

        @Nullable Resource<Model> blockFlowerPot();

        @Nullable Resource<Model> blockFlowerPotCross();

        @Nullable Resource<Model> blockFlowerPotCrossEmissive();

        @Nullable Resource<Model> blockFlowerbed1();

        @Nullable Resource<Model> blockFlowerbed2();

        @Nullable Resource<Model> blockFlowerbed3();

        @Nullable Resource<Model> blockFlowerbed4();

        @Nullable Resource<Model> blockFloweringAzalea();

        @Nullable Resource<Model> blockFloweringAzaleaLeaves();

        @Nullable Resource<Model> blockFourDeadSeaPickles();

        @Nullable Resource<Model> blockFourSeaPickles();

        @Nullable Resource<Model> blockFourSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockFourTurtleEggs();

        @Nullable Resource<Model> blockFourVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockFrogspawn();

        @Nullable Resource<Model> blockFrostedIce0();

        @Nullable Resource<Model> blockFrostedIce1();

        @Nullable Resource<Model> blockFrostedIce2();

        @Nullable Resource<Model> blockFrostedIce3();

        @Nullable Resource<Model> blockFurnace();

        @Nullable Resource<Model> blockFurnaceOn();

        @Nullable Resource<Model> blockGildedBlackstone();

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassPaneNoside();

        @Nullable Resource<Model> blockGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGlassPanePost();

        @Nullable Resource<Model> blockGlassPaneSide();

        @Nullable Resource<Model> blockGlassPaneSideAlt();

        @Nullable Resource<Model> blockGlowItemFrame();

        @Nullable Resource<Model> blockGlowItemFrameMap();

        @Nullable Resource<Model> blockGlowLichen();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGoldenDandelion();

        @Nullable Resource<Model> blockGranite();

        @Nullable Resource<Model> blockGraniteSlab();

        @Nullable Resource<Model> blockGraniteSlabTop();

        @Nullable Resource<Model> blockGraniteStairs();

        @Nullable Resource<Model> blockGraniteStairsInner();

        @Nullable Resource<Model> blockGraniteStairsOuter();

        @Nullable Resource<Model> blockGraniteWallInventory();

        @Nullable Resource<Model> blockGraniteWallPost();

        @Nullable Resource<Model> blockGraniteWallSide();

        @Nullable Resource<Model> blockGraniteWallSideTall();

        @Nullable Resource<Model> blockGrassBlock();

        @Nullable Resource<Model> blockGrassBlockSnow();

        @Nullable Resource<Model> blockGravel();

        @Nullable Resource<Model> blockGrayBedFoot();

        @Nullable Resource<Model> blockGrayBedHead();

        @Nullable Resource<Model> blockGrayCandleCake();

        @Nullable Resource<Model> blockGrayCandleCakeLit();

        @Nullable Resource<Model> blockGrayCandleFourCandles();

        @Nullable Resource<Model> blockGrayCandleFourCandlesLit();

        @Nullable Resource<Model> blockGrayCandleOneCandle();

        @Nullable Resource<Model> blockGrayCandleOneCandleLit();

        @Nullable Resource<Model> blockGrayCandleThreeCandles();

        @Nullable Resource<Model> blockGrayCandleThreeCandlesLit();

        @Nullable Resource<Model> blockGrayCandleTwoCandles();

        @Nullable Resource<Model> blockGrayCandleTwoCandlesLit();

        @Nullable Resource<Model> blockGrayCarpet();

        @Nullable Resource<Model> blockGrayConcrete();

        @Nullable Resource<Model> blockGrayConcretePowder();

        @Nullable Resource<Model> blockGrayConcreteSlab();

        @Nullable Resource<Model> blockGrayConcreteSlabTop();

        @Nullable Resource<Model> blockGrayConcreteStairs();

        @Nullable Resource<Model> blockGrayConcreteStairsInner();

        @Nullable Resource<Model> blockGrayConcreteStairsOuter();

        @Nullable Resource<Model> blockGrayGlazedTerracotta();

        @Nullable Resource<Model> blockGrayShulkerBox();

        @Nullable Resource<Model> blockGrayStainedGlass();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGrayStainedGlassPanePost();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSide();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGrayTerracotta();

        @Nullable Resource<Model> blockGrayWool();

        @Nullable Resource<Model> blockGrayWoolSlab();

        @Nullable Resource<Model> blockGrayWoolSlabTop();

        @Nullable Resource<Model> blockGrayWoolStairs();

        @Nullable Resource<Model> blockGrayWoolStairsInner();

        @Nullable Resource<Model> blockGrayWoolStairsOuter();

        @Nullable Resource<Model> blockGreenBedFoot();

        @Nullable Resource<Model> blockGreenBedHead();

        @Nullable Resource<Model> blockGreenCandleCake();

        @Nullable Resource<Model> blockGreenCandleCakeLit();

        @Nullable Resource<Model> blockGreenCandleFourCandles();

        @Nullable Resource<Model> blockGreenCandleFourCandlesLit();

        @Nullable Resource<Model> blockGreenCandleOneCandle();

        @Nullable Resource<Model> blockGreenCandleOneCandleLit();

        @Nullable Resource<Model> blockGreenCandleThreeCandles();

        @Nullable Resource<Model> blockGreenCandleThreeCandlesLit();

        @Nullable Resource<Model> blockGreenCandleTwoCandles();

        @Nullable Resource<Model> blockGreenCandleTwoCandlesLit();

        @Nullable Resource<Model> blockGreenCarpet();

        @Nullable Resource<Model> blockGreenConcrete();

        @Nullable Resource<Model> blockGreenConcretePowder();

        @Nullable Resource<Model> blockGreenConcreteSlab();

        @Nullable Resource<Model> blockGreenConcreteSlabTop();

        @Nullable Resource<Model> blockGreenConcreteStairs();

        @Nullable Resource<Model> blockGreenConcreteStairsInner();

        @Nullable Resource<Model> blockGreenConcreteStairsOuter();

        @Nullable Resource<Model> blockGreenGlazedTerracotta();

        @Nullable Resource<Model> blockGreenShulkerBox();

        @Nullable Resource<Model> blockGreenStainedGlass();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGreenStainedGlassPanePost();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSide();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGreenTerracotta();

        @Nullable Resource<Model> blockGreenWool();

        @Nullable Resource<Model> blockGreenWoolSlab();

        @Nullable Resource<Model> blockGreenWoolSlabTop();

        @Nullable Resource<Model> blockGreenWoolStairs();

        @Nullable Resource<Model> blockGreenWoolStairsInner();

        @Nullable Resource<Model> blockGreenWoolStairsOuter();

        @Nullable Resource<Model> blockGrindstone();

        @Nullable Resource<Model> blockHangingRoots();

        @Nullable Resource<Model> blockHayBlock();

        @Nullable Resource<Model> blockHayBlockHorizontal();

        @Nullable Resource<Model> blockHeavyCore();

        @Nullable Resource<Model> blockHeavyWeightedPressurePlate();

        @Nullable Resource<Model> blockHeavyWeightedPressurePlateDown();

        @Nullable Resource<Model> blockHoneyBlock();

        @Nullable Resource<Model> blockHoneycombBlock();

        @Nullable Resource<Model> blockHopper();

        @Nullable Resource<Model> blockHopperSide();

        @Nullable Resource<Model> blockHornCoral();

        @Nullable Resource<Model> blockHornCoralBlock();

        @Nullable Resource<Model> blockHornCoralFan();

        @Nullable Resource<Model> blockHornCoralWallFan();

        @Nullable Resource<Model> blockIce();

        @Nullable Resource<Model> blockIceCrystal();

        @Nullable Resource<Model> blockIcicleBase();

        @Nullable Resource<Model> blockIcicleBaseBase();

        @Nullable Resource<Model> blockIcicleBaseFrustum();

        @Nullable Resource<Model> blockIcicleBaseMiddle();

        @Nullable Resource<Model> blockIcicleBaseTip();

        @Nullable Resource<Model> blockIcicleBaseTipMerge();

        @Nullable Resource<Model> blockIcicleFrustum();

        @Nullable Resource<Model> blockIcicleMiddle();

        @Nullable Resource<Model> blockIcicleTip();

        @Nullable Resource<Model> blockIcicleTipMerge();

        @Nullable Resource<Model> blockInnerStairs();

        @Nullable Resource<Model> blockIronBarsCap();

        @Nullable Resource<Model> blockIronBarsCapAlt();

        @Nullable Resource<Model> blockIronBarsPost();

        @Nullable Resource<Model> blockIronBarsPostEnds();

        @Nullable Resource<Model> blockIronBarsSide();

        @Nullable Resource<Model> blockIronBarsSideAlt();

        @Nullable Resource<Model> blockIronBlock();

        @Nullable Resource<Model> blockIronChain();

        @Nullable Resource<Model> blockIronDoorBottomLeft();

        @Nullable Resource<Model> blockIronDoorBottomLeftOpen();

        @Nullable Resource<Model> blockIronDoorBottomRight();

        @Nullable Resource<Model> blockIronDoorBottomRightOpen();

        @Nullable Resource<Model> blockIronDoorTopLeft();

        @Nullable Resource<Model> blockIronDoorTopLeftOpen();

        @Nullable Resource<Model> blockIronDoorTopRight();

        @Nullable Resource<Model> blockIronDoorTopRightOpen();

        @Nullable Resource<Model> blockIronOre();

        @Nullable Resource<Model> blockIronTrapdoorBottom();

        @Nullable Resource<Model> blockIronTrapdoorOpen();

        @Nullable Resource<Model> blockIronTrapdoorTop();

        @Nullable Resource<Model> blockItemFrame();

        @Nullable Resource<Model> blockItemFrameMap();

        @Nullable Resource<Model> blockJackOLantern();

        @Nullable Resource<Model> blockJigsaw();

        @Nullable Resource<Model> blockJukebox();

        @Nullable Resource<Model> blockJungleButton();

        @Nullable Resource<Model> blockJungleButtonInventory();

        @Nullable Resource<Model> blockJungleButtonPressed();

        @Nullable Resource<Model> blockJungleDoorBottomLeft();

        @Nullable Resource<Model> blockJungleDoorBottomLeftOpen();

        @Nullable Resource<Model> blockJungleDoorBottomRight();

        @Nullable Resource<Model> blockJungleDoorBottomRightOpen();

        @Nullable Resource<Model> blockJungleDoorTopLeft();

        @Nullable Resource<Model> blockJungleDoorTopLeftOpen();

        @Nullable Resource<Model> blockJungleDoorTopRight();

        @Nullable Resource<Model> blockJungleDoorTopRightOpen();

        @Nullable Resource<Model> blockJungleFenceGate();

        @Nullable Resource<Model> blockJungleFenceGateOpen();

        @Nullable Resource<Model> blockJungleFenceGateWall();

        @Nullable Resource<Model> blockJungleFenceGateWallOpen();

        @Nullable Resource<Model> blockJungleFenceInventory();

        @Nullable Resource<Model> blockJungleFencePost();

        @Nullable Resource<Model> blockJungleFenceSide();

        @Nullable Resource<Model> blockJungleHangingSignAttachedRot0();

        @Nullable Resource<Model> blockJungleHangingSignAttachedRot1();

        @Nullable Resource<Model> blockJungleHangingSignAttachedRot2();

        @Nullable Resource<Model> blockJungleHangingSignAttachedRot3();

        @Nullable Resource<Model> blockJungleHangingSignRot0();

        @Nullable Resource<Model> blockJungleHangingSignRot1();

        @Nullable Resource<Model> blockJungleHangingSignRot2();

        @Nullable Resource<Model> blockJungleHangingSignRot3();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleLogHorizontal();

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJunglePressurePlate();

        @Nullable Resource<Model> blockJunglePressurePlateDown();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleShelf();

        @Nullable Resource<Model> blockJungleShelfCenter();

        @Nullable Resource<Model> blockJungleShelfInventory();

        @Nullable Resource<Model> blockJungleShelfLeft();

        @Nullable Resource<Model> blockJungleShelfRight();

        @Nullable Resource<Model> blockJungleShelfUnconnected();

        @Nullable Resource<Model> blockJungleShelfUnpowered();

        @Nullable Resource<Model> blockJungleSignRot0();

        @Nullable Resource<Model> blockJungleSignRot1();

        @Nullable Resource<Model> blockJungleSignRot2();

        @Nullable Resource<Model> blockJungleSignRot3();

        @Nullable Resource<Model> blockJungleSlab();

        @Nullable Resource<Model> blockJungleSlabTop();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockJungleStairsInner();

        @Nullable Resource<Model> blockJungleStairsOuter();

        @Nullable Resource<Model> blockJungleTrapdoorBottom();

        @Nullable Resource<Model> blockJungleTrapdoorOpen();

        @Nullable Resource<Model> blockJungleTrapdoorTop();

        @Nullable Resource<Model> blockJungleWallHangingSign();

        @Nullable Resource<Model> blockJungleWallSign();

        @Nullable Resource<Model> blockJungleWood();

        @Nullable Resource<Model> blockKelp();

        @Nullable Resource<Model> blockKelpPlant();

        @Nullable Resource<Model> blockLadder();

        @Nullable Resource<Model> blockLantern();

        @Nullable Resource<Model> blockLanternHanging();

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLargeAmethystBud();

        @Nullable Resource<Model> blockLargeFernBottom();

        @Nullable Resource<Model> blockLargeFernTop();

        @Nullable Resource<Model> blockLava();

        @Nullable Resource<Model> blockLavaCauldron();

        @Nullable Resource<Model> blockLeafLitter1();

        @Nullable Resource<Model> blockLeafLitter2();

        @Nullable Resource<Model> blockLeafLitter3();

        @Nullable Resource<Model> blockLeafLitter4();

        @Nullable Resource<Model> blockLeaves();

        @Nullable Resource<Model> blockLectern();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLeverOn();

        @Nullable Resource<Model> blockLight00();

        @Nullable Resource<Model> blockLight01();

        @Nullable Resource<Model> blockLight02();

        @Nullable Resource<Model> blockLight03();

        @Nullable Resource<Model> blockLight04();

        @Nullable Resource<Model> blockLight05();

        @Nullable Resource<Model> blockLight06();

        @Nullable Resource<Model> blockLight07();

        @Nullable Resource<Model> blockLight08();

        @Nullable Resource<Model> blockLight09();

        @Nullable Resource<Model> blockLight10();

        @Nullable Resource<Model> blockLight11();

        @Nullable Resource<Model> blockLight12();

        @Nullable Resource<Model> blockLight13();

        @Nullable Resource<Model> blockLight14();

        @Nullable Resource<Model> blockLight15();

        @Nullable Resource<Model> blockLightBlueBedFoot();

        @Nullable Resource<Model> blockLightBlueBedHead();

        @Nullable Resource<Model> blockLightBlueCandleCake();

        @Nullable Resource<Model> blockLightBlueCandleCakeLit();

        @Nullable Resource<Model> blockLightBlueCandleFourCandles();

        @Nullable Resource<Model> blockLightBlueCandleFourCandlesLit();

        @Nullable Resource<Model> blockLightBlueCandleOneCandle();

        @Nullable Resource<Model> blockLightBlueCandleOneCandleLit();

        @Nullable Resource<Model> blockLightBlueCandleThreeCandles();

        @Nullable Resource<Model> blockLightBlueCandleThreeCandlesLit();

        @Nullable Resource<Model> blockLightBlueCandleTwoCandles();

        @Nullable Resource<Model> blockLightBlueCandleTwoCandlesLit();

        @Nullable Resource<Model> blockLightBlueCarpet();

        @Nullable Resource<Model> blockLightBlueConcrete();

        @Nullable Resource<Model> blockLightBlueConcretePowder();

        @Nullable Resource<Model> blockLightBlueConcreteSlab();

        @Nullable Resource<Model> blockLightBlueConcreteSlabTop();

        @Nullable Resource<Model> blockLightBlueConcreteStairs();

        @Nullable Resource<Model> blockLightBlueConcreteStairsInner();

        @Nullable Resource<Model> blockLightBlueConcreteStairsOuter();

        @Nullable Resource<Model> blockLightBlueGlazedTerracotta();

        @Nullable Resource<Model> blockLightBlueShulkerBox();

        @Nullable Resource<Model> blockLightBlueStainedGlass();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLightBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLightBlueTerracotta();

        @Nullable Resource<Model> blockLightBlueWool();

        @Nullable Resource<Model> blockLightBlueWoolSlab();

        @Nullable Resource<Model> blockLightBlueWoolSlabTop();

        @Nullable Resource<Model> blockLightBlueWoolStairs();

        @Nullable Resource<Model> blockLightBlueWoolStairsInner();

        @Nullable Resource<Model> blockLightBlueWoolStairsOuter();

        @Nullable Resource<Model> blockLightGrayBedFoot();

        @Nullable Resource<Model> blockLightGrayBedHead();

        @Nullable Resource<Model> blockLightGrayCandleCake();

        @Nullable Resource<Model> blockLightGrayCandleCakeLit();

        @Nullable Resource<Model> blockLightGrayCandleFourCandles();

        @Nullable Resource<Model> blockLightGrayCandleFourCandlesLit();

        @Nullable Resource<Model> blockLightGrayCandleOneCandle();

        @Nullable Resource<Model> blockLightGrayCandleOneCandleLit();

        @Nullable Resource<Model> blockLightGrayCandleThreeCandles();

        @Nullable Resource<Model> blockLightGrayCandleThreeCandlesLit();

        @Nullable Resource<Model> blockLightGrayCandleTwoCandles();

        @Nullable Resource<Model> blockLightGrayCandleTwoCandlesLit();

        @Nullable Resource<Model> blockLightGrayCarpet();

        @Nullable Resource<Model> blockLightGrayConcrete();

        @Nullable Resource<Model> blockLightGrayConcretePowder();

        @Nullable Resource<Model> blockLightGrayConcreteSlab();

        @Nullable Resource<Model> blockLightGrayConcreteSlabTop();

        @Nullable Resource<Model> blockLightGrayConcreteStairs();

        @Nullable Resource<Model> blockLightGrayConcreteStairsInner();

        @Nullable Resource<Model> blockLightGrayConcreteStairsOuter();

        @Nullable Resource<Model> blockLightGrayGlazedTerracotta();

        @Nullable Resource<Model> blockLightGrayShulkerBox();

        @Nullable Resource<Model> blockLightGrayStainedGlass();

        @Nullable Resource<Model> blockLightGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLightGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLightGrayStainedGlassPanePost();

        @Nullable Resource<Model> blockLightGrayStainedGlassPaneSide();

        @Nullable Resource<Model> blockLightGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLightGrayTerracotta();

        @Nullable Resource<Model> blockLightGrayWool();

        @Nullable Resource<Model> blockLightGrayWoolSlab();

        @Nullable Resource<Model> blockLightGrayWoolSlabTop();

        @Nullable Resource<Model> blockLightGrayWoolStairs();

        @Nullable Resource<Model> blockLightGrayWoolStairsInner();

        @Nullable Resource<Model> blockLightGrayWoolStairsOuter();

        @Nullable Resource<Model> blockLightWeightedPressurePlate();

        @Nullable Resource<Model> blockLightWeightedPressurePlateDown();

        @Nullable Resource<Model> blockLightningRod();

        @Nullable Resource<Model> blockLightningRodOn();

        @Nullable Resource<Model> blockLilacBottom();

        @Nullable Resource<Model> blockLilacTop();

        @Nullable Resource<Model> blockLilyOfTheValley();

        @Nullable Resource<Model> blockLilyPad();

        @Nullable Resource<Model> blockLimeBedFoot();

        @Nullable Resource<Model> blockLimeBedHead();

        @Nullable Resource<Model> blockLimeCandleCake();

        @Nullable Resource<Model> blockLimeCandleCakeLit();

        @Nullable Resource<Model> blockLimeCandleFourCandles();

        @Nullable Resource<Model> blockLimeCandleFourCandlesLit();

        @Nullable Resource<Model> blockLimeCandleOneCandle();

        @Nullable Resource<Model> blockLimeCandleOneCandleLit();

        @Nullable Resource<Model> blockLimeCandleThreeCandles();

        @Nullable Resource<Model> blockLimeCandleThreeCandlesLit();

        @Nullable Resource<Model> blockLimeCandleTwoCandles();

        @Nullable Resource<Model> blockLimeCandleTwoCandlesLit();

        @Nullable Resource<Model> blockLimeCarpet();

        @Nullable Resource<Model> blockLimeConcrete();

        @Nullable Resource<Model> blockLimeConcretePowder();

        @Nullable Resource<Model> blockLimeConcreteSlab();

        @Nullable Resource<Model> blockLimeConcreteSlabTop();

        @Nullable Resource<Model> blockLimeConcreteStairs();

        @Nullable Resource<Model> blockLimeConcreteStairsInner();

        @Nullable Resource<Model> blockLimeConcreteStairsOuter();

        @Nullable Resource<Model> blockLimeGlazedTerracotta();

        @Nullable Resource<Model> blockLimeShulkerBox();

        @Nullable Resource<Model> blockLimeStainedGlass();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLimeStainedGlassPanePost();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSide();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLimeTerracotta();

        @Nullable Resource<Model> blockLimeWool();

        @Nullable Resource<Model> blockLimeWoolSlab();

        @Nullable Resource<Model> blockLimeWoolSlabTop();

        @Nullable Resource<Model> blockLimeWoolStairs();

        @Nullable Resource<Model> blockLimeWoolStairsInner();

        @Nullable Resource<Model> blockLimeWoolStairsOuter();

        @Nullable Resource<Model> blockLodestone();

        @Nullable Resource<Model> blockLoom();

        @Nullable Resource<Model> blockMagentaBedFoot();

        @Nullable Resource<Model> blockMagentaBedHead();

        @Nullable Resource<Model> blockMagentaCandleCake();

        @Nullable Resource<Model> blockMagentaCandleCakeLit();

        @Nullable Resource<Model> blockMagentaCandleFourCandles();

        @Nullable Resource<Model> blockMagentaCandleFourCandlesLit();

        @Nullable Resource<Model> blockMagentaCandleOneCandle();

        @Nullable Resource<Model> blockMagentaCandleOneCandleLit();

        @Nullable Resource<Model> blockMagentaCandleThreeCandles();

        @Nullable Resource<Model> blockMagentaCandleThreeCandlesLit();

        @Nullable Resource<Model> blockMagentaCandleTwoCandles();

        @Nullable Resource<Model> blockMagentaCandleTwoCandlesLit();

        @Nullable Resource<Model> blockMagentaCarpet();

        @Nullable Resource<Model> blockMagentaConcrete();

        @Nullable Resource<Model> blockMagentaConcretePowder();

        @Nullable Resource<Model> blockMagentaConcreteSlab();

        @Nullable Resource<Model> blockMagentaConcreteSlabTop();

        @Nullable Resource<Model> blockMagentaConcreteStairs();

        @Nullable Resource<Model> blockMagentaConcreteStairsInner();

        @Nullable Resource<Model> blockMagentaConcreteStairsOuter();

        @Nullable Resource<Model> blockMagentaGlazedTerracotta();

        @Nullable Resource<Model> blockMagentaShulkerBox();

        @Nullable Resource<Model> blockMagentaStainedGlass();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNoside();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockMagentaStainedGlassPanePost();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSide();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockMagentaTerracotta();

        @Nullable Resource<Model> blockMagentaWool();

        @Nullable Resource<Model> blockMagentaWoolSlab();

        @Nullable Resource<Model> blockMagentaWoolSlabTop();

        @Nullable Resource<Model> blockMagentaWoolStairs();

        @Nullable Resource<Model> blockMagentaWoolStairsInner();

        @Nullable Resource<Model> blockMagentaWoolStairsOuter();

        @Nullable Resource<Model> blockMagmaBlock();

        @Nullable Resource<Model> blockMangroveButton();

        @Nullable Resource<Model> blockMangroveButtonInventory();

        @Nullable Resource<Model> blockMangroveButtonPressed();

        @Nullable Resource<Model> blockMangroveDoorBottomLeft();

        @Nullable Resource<Model> blockMangroveDoorBottomLeftOpen();

        @Nullable Resource<Model> blockMangroveDoorBottomRight();

        @Nullable Resource<Model> blockMangroveDoorBottomRightOpen();

        @Nullable Resource<Model> blockMangroveDoorTopLeft();

        @Nullable Resource<Model> blockMangroveDoorTopLeftOpen();

        @Nullable Resource<Model> blockMangroveDoorTopRight();

        @Nullable Resource<Model> blockMangroveDoorTopRightOpen();

        @Nullable Resource<Model> blockMangroveFenceGate();

        @Nullable Resource<Model> blockMangroveFenceGateOpen();

        @Nullable Resource<Model> blockMangroveFenceGateWall();

        @Nullable Resource<Model> blockMangroveFenceGateWallOpen();

        @Nullable Resource<Model> blockMangroveFenceInventory();

        @Nullable Resource<Model> blockMangroveFencePost();

        @Nullable Resource<Model> blockMangroveFenceSide();

        @Nullable Resource<Model> blockMangroveHangingSignAttachedRot0();

        @Nullable Resource<Model> blockMangroveHangingSignAttachedRot1();

        @Nullable Resource<Model> blockMangroveHangingSignAttachedRot2();

        @Nullable Resource<Model> blockMangroveHangingSignAttachedRot3();

        @Nullable Resource<Model> blockMangroveHangingSignRot0();

        @Nullable Resource<Model> blockMangroveHangingSignRot1();

        @Nullable Resource<Model> blockMangroveHangingSignRot2();

        @Nullable Resource<Model> blockMangroveHangingSignRot3();

        @Nullable Resource<Model> blockMangroveLeaves();

        @Nullable Resource<Model> blockMangroveLog();

        @Nullable Resource<Model> blockMangroveLogHorizontal();

        @Nullable Resource<Model> blockMangrovePlanks();

        @Nullable Resource<Model> blockMangrovePressurePlate();

        @Nullable Resource<Model> blockMangrovePressurePlateDown();

        @Nullable Resource<Model> blockMangrovePropagule();

        @Nullable Resource<Model> blockMangrovePropaguleHanging0();

        @Nullable Resource<Model> blockMangrovePropaguleHanging1();

        @Nullable Resource<Model> blockMangrovePropaguleHanging2();

        @Nullable Resource<Model> blockMangrovePropaguleHanging3();

        @Nullable Resource<Model> blockMangrovePropaguleHanging4();

        @Nullable Resource<Model> blockMangroveRoots();

        @Nullable Resource<Model> blockMangroveShelf();

        @Nullable Resource<Model> blockMangroveShelfCenter();

        @Nullable Resource<Model> blockMangroveShelfInventory();

        @Nullable Resource<Model> blockMangroveShelfLeft();

        @Nullable Resource<Model> blockMangroveShelfRight();

        @Nullable Resource<Model> blockMangroveShelfUnconnected();

        @Nullable Resource<Model> blockMangroveShelfUnpowered();

        @Nullable Resource<Model> blockMangroveSignRot0();

        @Nullable Resource<Model> blockMangroveSignRot1();

        @Nullable Resource<Model> blockMangroveSignRot2();

        @Nullable Resource<Model> blockMangroveSignRot3();

        @Nullable Resource<Model> blockMangroveSlab();

        @Nullable Resource<Model> blockMangroveSlabTop();

        @Nullable Resource<Model> blockMangroveStairs();

        @Nullable Resource<Model> blockMangroveStairsInner();

        @Nullable Resource<Model> blockMangroveStairsOuter();

        @Nullable Resource<Model> blockMangroveTrapdoorBottom();

        @Nullable Resource<Model> blockMangroveTrapdoorOpen();

        @Nullable Resource<Model> blockMangroveTrapdoorTop();

        @Nullable Resource<Model> blockMangroveWallHangingSign();

        @Nullable Resource<Model> blockMangroveWallSign();

        @Nullable Resource<Model> blockMangroveWood();

        @Nullable Resource<Model> blockMediumAmethystBud();

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMelonStemStage0();

        @Nullable Resource<Model> blockMelonStemStage1();

        @Nullable Resource<Model> blockMelonStemStage2();

        @Nullable Resource<Model> blockMelonStemStage3();

        @Nullable Resource<Model> blockMelonStemStage4();

        @Nullable Resource<Model> blockMelonStemStage5();

        @Nullable Resource<Model> blockMelonStemStage6();

        @Nullable Resource<Model> blockMelonStemStage7();

        @Nullable Resource<Model> blockMossBlock();

        @Nullable Resource<Model> blockMossCarpet();

        @Nullable Resource<Model> blockMossyCarpetSide();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMossyCobblestoneSlab();

        @Nullable Resource<Model> blockMossyCobblestoneSlabTop();

        @Nullable Resource<Model> blockMossyCobblestoneStairs();

        @Nullable Resource<Model> blockMossyCobblestoneStairsInner();

        @Nullable Resource<Model> blockMossyCobblestoneStairsOuter();

        @Nullable Resource<Model> blockMossyCobblestoneWallInventory();

        @Nullable Resource<Model> blockMossyCobblestoneWallPost();

        @Nullable Resource<Model> blockMossyCobblestoneWallSide();

        @Nullable Resource<Model> blockMossyCobblestoneWallSideTall();

        @Nullable Resource<Model> blockMossyStoneBrickSlab();

        @Nullable Resource<Model> blockMossyStoneBrickSlabTop();

        @Nullable Resource<Model> blockMossyStoneBrickStairs();

        @Nullable Resource<Model> blockMossyStoneBrickStairsInner();

        @Nullable Resource<Model> blockMossyStoneBrickStairsOuter();

        @Nullable Resource<Model> blockMossyStoneBrickWallInventory();

        @Nullable Resource<Model> blockMossyStoneBrickWallPost();

        @Nullable Resource<Model> blockMossyStoneBrickWallSide();

        @Nullable Resource<Model> blockMossyStoneBrickWallSideTall();

        @Nullable Resource<Model> blockMossyStoneBricks();

        @Nullable Resource<Model> blockMovingPiston();

        @Nullable Resource<Model> blockMud();

        @Nullable Resource<Model> blockMudBrickSlab();

        @Nullable Resource<Model> blockMudBrickSlabTop();

        @Nullable Resource<Model> blockMudBrickStairs();

        @Nullable Resource<Model> blockMudBrickStairsInner();

        @Nullable Resource<Model> blockMudBrickStairsOuter();

        @Nullable Resource<Model> blockMudBrickWallInventory();

        @Nullable Resource<Model> blockMudBrickWallPost();

        @Nullable Resource<Model> blockMudBrickWallSide();

        @Nullable Resource<Model> blockMudBrickWallSideTall();

        @Nullable Resource<Model> blockMudBricks();

        @Nullable Resource<Model> blockMudBricksNorthWestMirrored();

        @Nullable Resource<Model> blockMuddyMangroveRoots();

        @Nullable Resource<Model> blockMushroomBlockInside();

        @Nullable Resource<Model> blockMushroomStem();

        @Nullable Resource<Model> blockMushroomStemInventory();

        @Nullable Resource<Model> blockMycelium();

        @Nullable Resource<Model> blockNetherBrickFenceInventory();

        @Nullable Resource<Model> blockNetherBrickFencePost();

        @Nullable Resource<Model> blockNetherBrickFenceSide();

        @Nullable Resource<Model> blockNetherBrickSlab();

        @Nullable Resource<Model> blockNetherBrickSlabTop();

        @Nullable Resource<Model> blockNetherBrickStairs();

        @Nullable Resource<Model> blockNetherBrickStairsInner();

        @Nullable Resource<Model> blockNetherBrickStairsOuter();

        @Nullable Resource<Model> blockNetherBrickWallInventory();

        @Nullable Resource<Model> blockNetherBrickWallPost();

        @Nullable Resource<Model> blockNetherBrickWallSide();

        @Nullable Resource<Model> blockNetherBrickWallSideTall();

        @Nullable Resource<Model> blockNetherBricks();

        @Nullable Resource<Model> blockNetherGoldOre();

        @Nullable Resource<Model> blockNetherPortalEw();

        @Nullable Resource<Model> blockNetherPortalNs();

        @Nullable Resource<Model> blockNetherQuartzOre();

        @Nullable Resource<Model> blockNetherSprouts();

        @Nullable Resource<Model> blockNetherWartBlock();

        @Nullable Resource<Model> blockNetherWartStage0();

        @Nullable Resource<Model> blockNetherWartStage1();

        @Nullable Resource<Model> blockNetherWartStage2();

        @Nullable Resource<Model> blockNetheriteBlock();

        @Nullable Resource<Model> blockNetherrack();

        @Nullable Resource<Model> blockNoteBlock();

        @Nullable Resource<Model> blockOakButton();

        @Nullable Resource<Model> blockOakButtonInventory();

        @Nullable Resource<Model> blockOakButtonPressed();

        @Nullable Resource<Model> blockOakDoorBottomLeft();

        @Nullable Resource<Model> blockOakDoorBottomLeftOpen();

        @Nullable Resource<Model> blockOakDoorBottomRight();

        @Nullable Resource<Model> blockOakDoorBottomRightOpen();

        @Nullable Resource<Model> blockOakDoorTopLeft();

        @Nullable Resource<Model> blockOakDoorTopLeftOpen();

        @Nullable Resource<Model> blockOakDoorTopRight();

        @Nullable Resource<Model> blockOakDoorTopRightOpen();

        @Nullable Resource<Model> blockOakFenceGate();

        @Nullable Resource<Model> blockOakFenceGateOpen();

        @Nullable Resource<Model> blockOakFenceGateWall();

        @Nullable Resource<Model> blockOakFenceGateWallOpen();

        @Nullable Resource<Model> blockOakFenceInventory();

        @Nullable Resource<Model> blockOakFencePost();

        @Nullable Resource<Model> blockOakFenceSide();

        @Nullable Resource<Model> blockOakHangingSignAttachedRot0();

        @Nullable Resource<Model> blockOakHangingSignAttachedRot1();

        @Nullable Resource<Model> blockOakHangingSignAttachedRot2();

        @Nullable Resource<Model> blockOakHangingSignAttachedRot3();

        @Nullable Resource<Model> blockOakHangingSignRot0();

        @Nullable Resource<Model> blockOakHangingSignRot1();

        @Nullable Resource<Model> blockOakHangingSignRot2();

        @Nullable Resource<Model> blockOakHangingSignRot3();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakLogHorizontal();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakPressurePlate();

        @Nullable Resource<Model> blockOakPressurePlateDown();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakShelf();

        @Nullable Resource<Model> blockOakShelfCenter();

        @Nullable Resource<Model> blockOakShelfInventory();

        @Nullable Resource<Model> blockOakShelfLeft();

        @Nullable Resource<Model> blockOakShelfRight();

        @Nullable Resource<Model> blockOakShelfUnconnected();

        @Nullable Resource<Model> blockOakShelfUnpowered();

        @Nullable Resource<Model> blockOakSignRot0();

        @Nullable Resource<Model> blockOakSignRot1();

        @Nullable Resource<Model> blockOakSignRot2();

        @Nullable Resource<Model> blockOakSignRot3();

        @Nullable Resource<Model> blockOakSlab();

        @Nullable Resource<Model> blockOakSlabTop();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakStairsInner();

        @Nullable Resource<Model> blockOakStairsOuter();

        @Nullable Resource<Model> blockOakTrapdoorBottom();

        @Nullable Resource<Model> blockOakTrapdoorOpen();

        @Nullable Resource<Model> blockOakTrapdoorTop();

        @Nullable Resource<Model> blockOakWallHangingSign();

        @Nullable Resource<Model> blockOakWallSign();

        @Nullable Resource<Model> blockOakWood();

        @Nullable Resource<Model> blockObserver();

        @Nullable Resource<Model> blockObserverOn();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOchreFroglight();

        @Nullable Resource<Model> blockOchreFroglightHorizontal();

        @Nullable Resource<Model> blockOpenEyeblossom();

        @Nullable Resource<Model> blockOrangeBedFoot();

        @Nullable Resource<Model> blockOrangeBedHead();

        @Nullable Resource<Model> blockOrangeCandleCake();

        @Nullable Resource<Model> blockOrangeCandleCakeLit();

        @Nullable Resource<Model> blockOrangeCandleFourCandles();

        @Nullable Resource<Model> blockOrangeCandleFourCandlesLit();

        @Nullable Resource<Model> blockOrangeCandleOneCandle();

        @Nullable Resource<Model> blockOrangeCandleOneCandleLit();

        @Nullable Resource<Model> blockOrangeCandleThreeCandles();

        @Nullable Resource<Model> blockOrangeCandleThreeCandlesLit();

        @Nullable Resource<Model> blockOrangeCandleTwoCandles();

        @Nullable Resource<Model> blockOrangeCandleTwoCandlesLit();

        @Nullable Resource<Model> blockOrangeCarpet();

        @Nullable Resource<Model> blockOrangeConcrete();

        @Nullable Resource<Model> blockOrangeConcretePowder();

        @Nullable Resource<Model> blockOrangeConcreteSlab();

        @Nullable Resource<Model> blockOrangeConcreteSlabTop();

        @Nullable Resource<Model> blockOrangeConcreteStairs();

        @Nullable Resource<Model> blockOrangeConcreteStairsInner();

        @Nullable Resource<Model> blockOrangeConcreteStairsOuter();

        @Nullable Resource<Model> blockOrangeGlazedTerracotta();

        @Nullable Resource<Model> blockOrangePoplarLeaves();

        @Nullable Resource<Model> blockOrangeShulkerBox();

        @Nullable Resource<Model> blockOrangeStainedGlass();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockOrangeStainedGlassPanePost();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSide();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockOrangeTerracotta();

        @Nullable Resource<Model> blockOrangeTulip();

        @Nullable Resource<Model> blockOrangeWool();

        @Nullable Resource<Model> blockOrangeWoolSlab();

        @Nullable Resource<Model> blockOrangeWoolSlabTop();

        @Nullable Resource<Model> blockOrangeWoolStairs();

        @Nullable Resource<Model> blockOrangeWoolStairsInner();

        @Nullable Resource<Model> blockOrangeWoolStairsOuter();

        @Nullable Resource<Model> blockOrientable();

        @Nullable Resource<Model> blockOrientableVertical();

        @Nullable Resource<Model> blockOrientableWithBottom();

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockOxeyeDaisy();

        @Nullable Resource<Model> blockOxidizedChiseledCopper();

        @Nullable Resource<Model> blockOxidizedCopper();

        @Nullable Resource<Model> blockOxidizedCopperBarsCap();

        @Nullable Resource<Model> blockOxidizedCopperBarsCapAlt();

        @Nullable Resource<Model> blockOxidizedCopperBarsPost();

        @Nullable Resource<Model> blockOxidizedCopperBarsPostEnds();

        @Nullable Resource<Model> blockOxidizedCopperBarsSide();

        @Nullable Resource<Model> blockOxidizedCopperBarsSideAlt();

        @Nullable Resource<Model> blockOxidizedCopperBulb();

        @Nullable Resource<Model> blockOxidizedCopperBulbLit();

        @Nullable Resource<Model> blockOxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> blockOxidizedCopperBulbPowered();

        @Nullable Resource<Model> blockOxidizedCopperChain();

        @Nullable Resource<Model> blockOxidizedCopperChest();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopRight();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockOxidizedCopperGolemStatue();

        @Nullable Resource<Model> blockOxidizedCopperGrate();

        @Nullable Resource<Model> blockOxidizedCopperLantern();

        @Nullable Resource<Model> blockOxidizedCopperLanternHanging();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> blockOxidizedCutCopper();

        @Nullable Resource<Model> blockOxidizedCutCopperSlab();

        @Nullable Resource<Model> blockOxidizedCutCopperSlabTop();

        @Nullable Resource<Model> blockOxidizedCutCopperStairs();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsInner();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> blockOxidizedLightningRod();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPackedIceBrickSlab();

        @Nullable Resource<Model> blockPackedIceBrickSlabTop();

        @Nullable Resource<Model> blockPackedIceBrickStairs();

        @Nullable Resource<Model> blockPackedIceBrickStairsInner();

        @Nullable Resource<Model> blockPackedIceBrickStairsOuter();

        @Nullable Resource<Model> blockPackedIceBrickWallInventory();

        @Nullable Resource<Model> blockPackedIceBrickWallPost();

        @Nullable Resource<Model> blockPackedIceBrickWallSide();

        @Nullable Resource<Model> blockPackedIceBrickWallSideTall();

        @Nullable Resource<Model> blockPackedIceBricks();

        @Nullable Resource<Model> blockPackedMud();

        @Nullable Resource<Model> blockPaleHangingMoss();

        @Nullable Resource<Model> blockPaleHangingMossTip();

        @Nullable Resource<Model> blockPaleMossBlock();

        @Nullable Resource<Model> blockPaleMossCarpet();

        @Nullable Resource<Model> blockPaleMossCarpetSideSmall();

        @Nullable Resource<Model> blockPaleMossCarpetSideTall();

        @Nullable Resource<Model> blockPaleOakButton();

        @Nullable Resource<Model> blockPaleOakButtonInventory();

        @Nullable Resource<Model> blockPaleOakButtonPressed();

        @Nullable Resource<Model> blockPaleOakDoorBottomLeft();

        @Nullable Resource<Model> blockPaleOakDoorBottomLeftOpen();

        @Nullable Resource<Model> blockPaleOakDoorBottomRight();

        @Nullable Resource<Model> blockPaleOakDoorBottomRightOpen();

        @Nullable Resource<Model> blockPaleOakDoorTopLeft();

        @Nullable Resource<Model> blockPaleOakDoorTopLeftOpen();

        @Nullable Resource<Model> blockPaleOakDoorTopRight();

        @Nullable Resource<Model> blockPaleOakDoorTopRightOpen();

        @Nullable Resource<Model> blockPaleOakFenceGate();

        @Nullable Resource<Model> blockPaleOakFenceGateOpen();

        @Nullable Resource<Model> blockPaleOakFenceGateWall();

        @Nullable Resource<Model> blockPaleOakFenceGateWallOpen();

        @Nullable Resource<Model> blockPaleOakFenceInventory();

        @Nullable Resource<Model> blockPaleOakFencePost();

        @Nullable Resource<Model> blockPaleOakFenceSide();

        @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot0();

        @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot1();

        @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot2();

        @Nullable Resource<Model> blockPaleOakHangingSignAttachedRot3();

        @Nullable Resource<Model> blockPaleOakHangingSignRot0();

        @Nullable Resource<Model> blockPaleOakHangingSignRot1();

        @Nullable Resource<Model> blockPaleOakHangingSignRot2();

        @Nullable Resource<Model> blockPaleOakHangingSignRot3();

        @Nullable Resource<Model> blockPaleOakLeaves();

        @Nullable Resource<Model> blockPaleOakLog();

        @Nullable Resource<Model> blockPaleOakLogHorizontal();

        @Nullable Resource<Model> blockPaleOakPlanks();

        @Nullable Resource<Model> blockPaleOakPressurePlate();

        @Nullable Resource<Model> blockPaleOakPressurePlateDown();

        @Nullable Resource<Model> blockPaleOakSapling();

        @Nullable Resource<Model> blockPaleOakShelf();

        @Nullable Resource<Model> blockPaleOakShelfCenter();

        @Nullable Resource<Model> blockPaleOakShelfInventory();

        @Nullable Resource<Model> blockPaleOakShelfLeft();

        @Nullable Resource<Model> blockPaleOakShelfRight();

        @Nullable Resource<Model> blockPaleOakShelfUnconnected();

        @Nullable Resource<Model> blockPaleOakShelfUnpowered();

        @Nullable Resource<Model> blockPaleOakSignRot0();

        @Nullable Resource<Model> blockPaleOakSignRot1();

        @Nullable Resource<Model> blockPaleOakSignRot2();

        @Nullable Resource<Model> blockPaleOakSignRot3();

        @Nullable Resource<Model> blockPaleOakSlab();

        @Nullable Resource<Model> blockPaleOakSlabTop();

        @Nullable Resource<Model> blockPaleOakStairs();

        @Nullable Resource<Model> blockPaleOakStairsInner();

        @Nullable Resource<Model> blockPaleOakStairsOuter();

        @Nullable Resource<Model> blockPaleOakTrapdoorBottom();

        @Nullable Resource<Model> blockPaleOakTrapdoorOpen();

        @Nullable Resource<Model> blockPaleOakTrapdoorTop();

        @Nullable Resource<Model> blockPaleOakWallHangingSign();

        @Nullable Resource<Model> blockPaleOakWallSign();

        @Nullable Resource<Model> blockPaleOakWood();

        @Nullable Resource<Model> blockPearlescentFroglight();

        @Nullable Resource<Model> blockPearlescentFroglightHorizontal();

        @Nullable Resource<Model> blockPeonyBottom();

        @Nullable Resource<Model> blockPeonyTop();

        @Nullable Resource<Model> blockPetrifiedOakSlab();

        @Nullable Resource<Model> blockPetrifiedOakSlabTop();

        @Nullable Resource<Model> blockPinkBedFoot();

        @Nullable Resource<Model> blockPinkBedHead();

        @Nullable Resource<Model> blockPinkCandleCake();

        @Nullable Resource<Model> blockPinkCandleCakeLit();

        @Nullable Resource<Model> blockPinkCandleFourCandles();

        @Nullable Resource<Model> blockPinkCandleFourCandlesLit();

        @Nullable Resource<Model> blockPinkCandleOneCandle();

        @Nullable Resource<Model> blockPinkCandleOneCandleLit();

        @Nullable Resource<Model> blockPinkCandleThreeCandles();

        @Nullable Resource<Model> blockPinkCandleThreeCandlesLit();

        @Nullable Resource<Model> blockPinkCandleTwoCandles();

        @Nullable Resource<Model> blockPinkCandleTwoCandlesLit();

        @Nullable Resource<Model> blockPinkCarpet();

        @Nullable Resource<Model> blockPinkConcrete();

        @Nullable Resource<Model> blockPinkConcretePowder();

        @Nullable Resource<Model> blockPinkConcreteSlab();

        @Nullable Resource<Model> blockPinkConcreteSlabTop();

        @Nullable Resource<Model> blockPinkConcreteStairs();

        @Nullable Resource<Model> blockPinkConcreteStairsInner();

        @Nullable Resource<Model> blockPinkConcreteStairsOuter();

        @Nullable Resource<Model> blockPinkGlazedTerracotta();

        @Nullable Resource<Model> blockPinkPetals1();

        @Nullable Resource<Model> blockPinkPetals2();

        @Nullable Resource<Model> blockPinkPetals3();

        @Nullable Resource<Model> blockPinkPetals4();

        @Nullable Resource<Model> blockPinkShulkerBox();

        @Nullable Resource<Model> blockPinkStainedGlass();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPinkStainedGlassPanePost();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSide();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPinkTerracotta();

        @Nullable Resource<Model> blockPinkTulip();

        @Nullable Resource<Model> blockPinkWool();

        @Nullable Resource<Model> blockPinkWoolSlab();

        @Nullable Resource<Model> blockPinkWoolSlabTop();

        @Nullable Resource<Model> blockPinkWoolStairs();

        @Nullable Resource<Model> blockPinkWoolStairsInner();

        @Nullable Resource<Model> blockPinkWoolStairsOuter();

        @Nullable Resource<Model> blockPiston();

        @Nullable Resource<Model> blockPistonBase();

        @Nullable Resource<Model> blockPistonExtended();

        @Nullable Resource<Model> blockPistonHead();

        @Nullable Resource<Model> blockPistonHeadShort();

        @Nullable Resource<Model> blockPistonHeadShortSticky();

        @Nullable Resource<Model> blockPistonHeadSticky();

        @Nullable Resource<Model> blockPistonInventory();

        @Nullable Resource<Model> blockPitcherCropBottomStage0();

        @Nullable Resource<Model> blockPitcherCropBottomStage1();

        @Nullable Resource<Model> blockPitcherCropBottomStage2();

        @Nullable Resource<Model> blockPitcherCropBottomStage3();

        @Nullable Resource<Model> blockPitcherCropBottomStage4();

        @Nullable Resource<Model> blockPitcherCropTopStage0();

        @Nullable Resource<Model> blockPitcherCropTopStage1();

        @Nullable Resource<Model> blockPitcherCropTopStage2();

        @Nullable Resource<Model> blockPitcherCropTopStage3();

        @Nullable Resource<Model> blockPitcherCropTopStage4();

        @Nullable Resource<Model> blockPitcherPlantBottom();

        @Nullable Resource<Model> blockPitcherPlantTop();

        @Nullable Resource<Model> blockPodzol();

        @Nullable Resource<Model> blockPointedDripstone();

        @Nullable Resource<Model> blockPointedDripstoneDownBase();

        @Nullable Resource<Model> blockPointedDripstoneDownFrustum();

        @Nullable Resource<Model> blockPointedDripstoneDownMiddle();

        @Nullable Resource<Model> blockPointedDripstoneDownTip();

        @Nullable Resource<Model> blockPointedDripstoneDownTipMerge();

        @Nullable Resource<Model> blockPointedDripstoneUpBase();

        @Nullable Resource<Model> blockPointedDripstoneUpFrustum();

        @Nullable Resource<Model> blockPointedDripstoneUpMiddle();

        @Nullable Resource<Model> blockPointedDripstoneUpTip();

        @Nullable Resource<Model> blockPointedDripstoneUpTipMerge();

        @Nullable Resource<Model> blockPolishedAndesite();

        @Nullable Resource<Model> blockPolishedAndesiteSlab();

        @Nullable Resource<Model> blockPolishedAndesiteSlabTop();

        @Nullable Resource<Model> blockPolishedAndesiteStairs();

        @Nullable Resource<Model> blockPolishedAndesiteStairsInner();

        @Nullable Resource<Model> blockPolishedAndesiteStairsOuter();

        @Nullable Resource<Model> blockPolishedBasalt();

        @Nullable Resource<Model> blockPolishedBlackstone();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickSlab();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickSlabTop();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickStairs();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsInner();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsOuter();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickWallInventory();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickWallPost();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSide();

        @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSideTall();

        @Nullable Resource<Model> blockPolishedBlackstoneBricks();

        @Nullable Resource<Model> blockPolishedBlackstoneButton();

        @Nullable Resource<Model> blockPolishedBlackstoneButtonInventory();

        @Nullable Resource<Model> blockPolishedBlackstoneButtonPressed();

        @Nullable Resource<Model> blockPolishedBlackstonePressurePlate();

        @Nullable Resource<Model> blockPolishedBlackstonePressurePlateDown();

        @Nullable Resource<Model> blockPolishedBlackstoneSlab();

        @Nullable Resource<Model> blockPolishedBlackstoneSlabTop();

        @Nullable Resource<Model> blockPolishedBlackstoneStairs();

        @Nullable Resource<Model> blockPolishedBlackstoneStairsInner();

        @Nullable Resource<Model> blockPolishedBlackstoneStairsOuter();

        @Nullable Resource<Model> blockPolishedBlackstoneWallInventory();

        @Nullable Resource<Model> blockPolishedBlackstoneWallPost();

        @Nullable Resource<Model> blockPolishedBlackstoneWallSide();

        @Nullable Resource<Model> blockPolishedBlackstoneWallSideTall();

        @Nullable Resource<Model> blockPolishedCalcite();

        @Nullable Resource<Model> blockPolishedCalciteBrickSlab();

        @Nullable Resource<Model> blockPolishedCalciteBrickSlabTop();

        @Nullable Resource<Model> blockPolishedCalciteBrickStairs();

        @Nullable Resource<Model> blockPolishedCalciteBrickStairsInner();

        @Nullable Resource<Model> blockPolishedCalciteBrickStairsOuter();

        @Nullable Resource<Model> blockPolishedCalciteBrickWallInventory();

        @Nullable Resource<Model> blockPolishedCalciteBrickWallPost();

        @Nullable Resource<Model> blockPolishedCalciteBrickWallSide();

        @Nullable Resource<Model> blockPolishedCalciteBrickWallSideTall();

        @Nullable Resource<Model> blockPolishedCalciteBricks();

        @Nullable Resource<Model> blockPolishedCalciteSlab();

        @Nullable Resource<Model> blockPolishedCalciteSlabDouble();

        @Nullable Resource<Model> blockPolishedCalciteSlabTop();

        @Nullable Resource<Model> blockPolishedCalciteStairs();

        @Nullable Resource<Model> blockPolishedCalciteStairsInner();

        @Nullable Resource<Model> blockPolishedCalciteStairsOuter();

        @Nullable Resource<Model> blockPolishedCalciteWallInventory();

        @Nullable Resource<Model> blockPolishedCalciteWallPost();

        @Nullable Resource<Model> blockPolishedCalciteWallSide();

        @Nullable Resource<Model> blockPolishedCalciteWallSideTall();

        @Nullable Resource<Model> blockPolishedCinnabar();

        @Nullable Resource<Model> blockPolishedCinnabarSlab();

        @Nullable Resource<Model> blockPolishedCinnabarSlabTop();

        @Nullable Resource<Model> blockPolishedCinnabarStairs();

        @Nullable Resource<Model> blockPolishedCinnabarStairsInner();

        @Nullable Resource<Model> blockPolishedCinnabarStairsOuter();

        @Nullable Resource<Model> blockPolishedCinnabarWallInventory();

        @Nullable Resource<Model> blockPolishedCinnabarWallPost();

        @Nullable Resource<Model> blockPolishedCinnabarWallSide();

        @Nullable Resource<Model> blockPolishedCinnabarWallSideTall();

        @Nullable Resource<Model> blockPolishedDeepslate();

        @Nullable Resource<Model> blockPolishedDeepslateSlab();

        @Nullable Resource<Model> blockPolishedDeepslateSlabTop();

        @Nullable Resource<Model> blockPolishedDeepslateStairs();

        @Nullable Resource<Model> blockPolishedDeepslateStairsInner();

        @Nullable Resource<Model> blockPolishedDeepslateStairsOuter();

        @Nullable Resource<Model> blockPolishedDeepslateWallInventory();

        @Nullable Resource<Model> blockPolishedDeepslateWallPost();

        @Nullable Resource<Model> blockPolishedDeepslateWallSide();

        @Nullable Resource<Model> blockPolishedDeepslateWallSideTall();

        @Nullable Resource<Model> blockPolishedDiorite();

        @Nullable Resource<Model> blockPolishedDioriteSlab();

        @Nullable Resource<Model> blockPolishedDioriteSlabTop();

        @Nullable Resource<Model> blockPolishedDioriteStairs();

        @Nullable Resource<Model> blockPolishedDioriteStairsInner();

        @Nullable Resource<Model> blockPolishedDioriteStairsOuter();

        @Nullable Resource<Model> blockPolishedGranite();

        @Nullable Resource<Model> blockPolishedGraniteSlab();

        @Nullable Resource<Model> blockPolishedGraniteSlabTop();

        @Nullable Resource<Model> blockPolishedGraniteStairs();

        @Nullable Resource<Model> blockPolishedGraniteStairsInner();

        @Nullable Resource<Model> blockPolishedGraniteStairsOuter();

        @Nullable Resource<Model> blockPolishedSulfur();

        @Nullable Resource<Model> blockPolishedSulfurSlab();

        @Nullable Resource<Model> blockPolishedSulfurSlabTop();

        @Nullable Resource<Model> blockPolishedSulfurStairs();

        @Nullable Resource<Model> blockPolishedSulfurStairsInner();

        @Nullable Resource<Model> blockPolishedSulfurStairsOuter();

        @Nullable Resource<Model> blockPolishedSulfurWallInventory();

        @Nullable Resource<Model> blockPolishedSulfurWallPost();

        @Nullable Resource<Model> blockPolishedSulfurWallSide();

        @Nullable Resource<Model> blockPolishedSulfurWallSideTall();

        @Nullable Resource<Model> blockPolishedTuff();

        @Nullable Resource<Model> blockPolishedTuffSlab();

        @Nullable Resource<Model> blockPolishedTuffSlabTop();

        @Nullable Resource<Model> blockPolishedTuffStairs();

        @Nullable Resource<Model> blockPolishedTuffStairsInner();

        @Nullable Resource<Model> blockPolishedTuffStairsOuter();

        @Nullable Resource<Model> blockPolishedTuffWallInventory();

        @Nullable Resource<Model> blockPolishedTuffWallPost();

        @Nullable Resource<Model> blockPolishedTuffWallSide();

        @Nullable Resource<Model> blockPolishedTuffWallSideTall();

        @Nullable Resource<Model> blockPoplarButton();

        @Nullable Resource<Model> blockPoplarButtonInventory();

        @Nullable Resource<Model> blockPoplarButtonPressed();

        @Nullable Resource<Model> blockPoplarDoorBottomLeft();

        @Nullable Resource<Model> blockPoplarDoorBottomLeftOpen();

        @Nullable Resource<Model> blockPoplarDoorBottomRight();

        @Nullable Resource<Model> blockPoplarDoorBottomRightOpen();

        @Nullable Resource<Model> blockPoplarDoorTopLeft();

        @Nullable Resource<Model> blockPoplarDoorTopLeftOpen();

        @Nullable Resource<Model> blockPoplarDoorTopRight();

        @Nullable Resource<Model> blockPoplarDoorTopRightOpen();

        @Nullable Resource<Model> blockPoplarFenceGate();

        @Nullable Resource<Model> blockPoplarFenceGateOpen();

        @Nullable Resource<Model> blockPoplarFenceGateWall();

        @Nullable Resource<Model> blockPoplarFenceGateWallOpen();

        @Nullable Resource<Model> blockPoplarFenceInventory();

        @Nullable Resource<Model> blockPoplarFencePost();

        @Nullable Resource<Model> blockPoplarFenceSide();

        @Nullable Resource<Model> blockPoplarHangingSignAttachedRot0();

        @Nullable Resource<Model> blockPoplarHangingSignAttachedRot1();

        @Nullable Resource<Model> blockPoplarHangingSignAttachedRot2();

        @Nullable Resource<Model> blockPoplarHangingSignAttachedRot3();

        @Nullable Resource<Model> blockPoplarHangingSignRot0();

        @Nullable Resource<Model> blockPoplarHangingSignRot1();

        @Nullable Resource<Model> blockPoplarHangingSignRot2();

        @Nullable Resource<Model> blockPoplarHangingSignRot3();

        @Nullable Resource<Model> blockPoplarLog();

        @Nullable Resource<Model> blockPoplarLogHorizontal();

        @Nullable Resource<Model> blockPoplarPlanks();

        @Nullable Resource<Model> blockPoplarPressurePlate();

        @Nullable Resource<Model> blockPoplarPressurePlateDown();

        @Nullable Resource<Model> blockPoplarSapling();

        @Nullable Resource<Model> blockPoplarShelf();

        @Nullable Resource<Model> blockPoplarShelfCenter();

        @Nullable Resource<Model> blockPoplarShelfInventory();

        @Nullable Resource<Model> blockPoplarShelfLeft();

        @Nullable Resource<Model> blockPoplarShelfRight();

        @Nullable Resource<Model> blockPoplarShelfUnconnected();

        @Nullable Resource<Model> blockPoplarShelfUnpowered();

        @Nullable Resource<Model> blockPoplarSignRot0();

        @Nullable Resource<Model> blockPoplarSignRot1();

        @Nullable Resource<Model> blockPoplarSignRot2();

        @Nullable Resource<Model> blockPoplarSignRot3();

        @Nullable Resource<Model> blockPoplarSlab();

        @Nullable Resource<Model> blockPoplarSlabTop();

        @Nullable Resource<Model> blockPoplarStairs();

        @Nullable Resource<Model> blockPoplarStairsInner();

        @Nullable Resource<Model> blockPoplarStairsOuter();

        @Nullable Resource<Model> blockPoplarTrapdoorBottom();

        @Nullable Resource<Model> blockPoplarTrapdoorOpen();

        @Nullable Resource<Model> blockPoplarTrapdoorTop();

        @Nullable Resource<Model> blockPoplarWallHangingSign();

        @Nullable Resource<Model> blockPoplarWallSign();

        @Nullable Resource<Model> blockPoplarWood();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

        @Nullable Resource<Model> blockPotentSulfur();

        @Nullable Resource<Model> blockPottedAcaciaSapling();

        @Nullable Resource<Model> blockPottedAllium();

        @Nullable Resource<Model> blockPottedAzaleaBush();

        @Nullable Resource<Model> blockPottedAzureBluet();

        @Nullable Resource<Model> blockPottedBamboo();

        @Nullable Resource<Model> blockPottedBirchSapling();

        @Nullable Resource<Model> blockPottedBlueOrchid();

        @Nullable Resource<Model> blockPottedBrownMushroom();

        @Nullable Resource<Model> blockPottedCactus();

        @Nullable Resource<Model> blockPottedCherrySapling();

        @Nullable Resource<Model> blockPottedClosedEyeblossom();

        @Nullable Resource<Model> blockPottedCornflower();

        @Nullable Resource<Model> blockPottedCrimsonFungus();

        @Nullable Resource<Model> blockPottedCrimsonRoots();

        @Nullable Resource<Model> blockPottedDandelion();

        @Nullable Resource<Model> blockPottedDarkOakSapling();

        @Nullable Resource<Model> blockPottedDeadBush();

        @Nullable Resource<Model> blockPottedFern();

        @Nullable Resource<Model> blockPottedFloweringAzaleaBush();

        @Nullable Resource<Model> blockPottedGoldenDandelion();

        @Nullable Resource<Model> blockPottedJungleSapling();

        @Nullable Resource<Model> blockPottedLilyOfTheValley();

        @Nullable Resource<Model> blockPottedMangrovePropagule();

        @Nullable Resource<Model> blockPottedOakSapling();

        @Nullable Resource<Model> blockPottedOpenEyeblossom();

        @Nullable Resource<Model> blockPottedOrangeTulip();

        @Nullable Resource<Model> blockPottedOxeyeDaisy();

        @Nullable Resource<Model> blockPottedPaleOakSapling();

        @Nullable Resource<Model> blockPottedPinkTulip();

        @Nullable Resource<Model> blockPottedPoplarSapling();

        @Nullable Resource<Model> blockPottedPoppy();

        @Nullable Resource<Model> blockPottedRedMushroom();

        @Nullable Resource<Model> blockPottedRedTulip();

        @Nullable Resource<Model> blockPottedSpruceSapling();

        @Nullable Resource<Model> blockPottedTorchflower();

        @Nullable Resource<Model> blockPottedWarpedFungus();

        @Nullable Resource<Model> blockPottedWarpedRoots();

        @Nullable Resource<Model> blockPottedWhiteTulip();

        @Nullable Resource<Model> blockPottedWitherRose();

        @Nullable Resource<Model> blockPowderSnow();

        @Nullable Resource<Model> blockPowderSnowCauldronFull();

        @Nullable Resource<Model> blockPowderSnowCauldronLevel1();

        @Nullable Resource<Model> blockPowderSnowCauldronLevel2();

        @Nullable Resource<Model> blockPoweredRail();

        @Nullable Resource<Model> blockPoweredRailOn();

        @Nullable Resource<Model> blockPoweredRailOnRaisedNe();

        @Nullable Resource<Model> blockPoweredRailOnRaisedSw();

        @Nullable Resource<Model> blockPoweredRailRaisedNe();

        @Nullable Resource<Model> blockPoweredRailRaisedSw();

        @Nullable Resource<Model> blockPressurePlateDown();

        @Nullable Resource<Model> blockPressurePlateUp();

        @Nullable Resource<Model> blockPrismarine();

        @Nullable Resource<Model> blockPrismarineBrickSlab();

        @Nullable Resource<Model> blockPrismarineBrickSlabTop();

        @Nullable Resource<Model> blockPrismarineBrickStairs();

        @Nullable Resource<Model> blockPrismarineBrickStairsInner();

        @Nullable Resource<Model> blockPrismarineBrickStairsOuter();

        @Nullable Resource<Model> blockPrismarineBricks();

        @Nullable Resource<Model> blockPrismarineSlab();

        @Nullable Resource<Model> blockPrismarineSlabTop();

        @Nullable Resource<Model> blockPrismarineStairs();

        @Nullable Resource<Model> blockPrismarineStairsInner();

        @Nullable Resource<Model> blockPrismarineStairsOuter();

        @Nullable Resource<Model> blockPrismarineWallInventory();

        @Nullable Resource<Model> blockPrismarineWallPost();

        @Nullable Resource<Model> blockPrismarineWallSide();

        @Nullable Resource<Model> blockPrismarineWallSideTall();

        @Nullable Resource<Model> blockPumpkin();

        @Nullable Resource<Model> blockPumpkinStemStage0();

        @Nullable Resource<Model> blockPumpkinStemStage1();

        @Nullable Resource<Model> blockPumpkinStemStage2();

        @Nullable Resource<Model> blockPumpkinStemStage3();

        @Nullable Resource<Model> blockPumpkinStemStage4();

        @Nullable Resource<Model> blockPumpkinStemStage5();

        @Nullable Resource<Model> blockPumpkinStemStage6();

        @Nullable Resource<Model> blockPumpkinStemStage7();

        @Nullable Resource<Model> blockPurpleBedFoot();

        @Nullable Resource<Model> blockPurpleBedHead();

        @Nullable Resource<Model> blockPurpleCandleCake();

        @Nullable Resource<Model> blockPurpleCandleCakeLit();

        @Nullable Resource<Model> blockPurpleCandleFourCandles();

        @Nullable Resource<Model> blockPurpleCandleFourCandlesLit();

        @Nullable Resource<Model> blockPurpleCandleOneCandle();

        @Nullable Resource<Model> blockPurpleCandleOneCandleLit();

        @Nullable Resource<Model> blockPurpleCandleThreeCandles();

        @Nullable Resource<Model> blockPurpleCandleThreeCandlesLit();

        @Nullable Resource<Model> blockPurpleCandleTwoCandles();

        @Nullable Resource<Model> blockPurpleCandleTwoCandlesLit();

        @Nullable Resource<Model> blockPurpleCarpet();

        @Nullable Resource<Model> blockPurpleConcrete();

        @Nullable Resource<Model> blockPurpleConcretePowder();

        @Nullable Resource<Model> blockPurpleConcreteSlab();

        @Nullable Resource<Model> blockPurpleConcreteSlabTop();

        @Nullable Resource<Model> blockPurpleConcreteStairs();

        @Nullable Resource<Model> blockPurpleConcreteStairsInner();

        @Nullable Resource<Model> blockPurpleConcreteStairsOuter();

        @Nullable Resource<Model> blockPurpleGlazedTerracotta();

        @Nullable Resource<Model> blockPurpleShulkerBox();

        @Nullable Resource<Model> blockPurpleStainedGlass();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPurpleStainedGlassPanePost();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSide();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPurpleTerracotta();

        @Nullable Resource<Model> blockPurpleWool();

        @Nullable Resource<Model> blockPurpleWoolSlab();

        @Nullable Resource<Model> blockPurpleWoolSlabTop();

        @Nullable Resource<Model> blockPurpleWoolStairs();

        @Nullable Resource<Model> blockPurpleWoolStairsInner();

        @Nullable Resource<Model> blockPurpleWoolStairsOuter();

        @Nullable Resource<Model> blockPurpurBlock();

        @Nullable Resource<Model> blockPurpurPillar();

        @Nullable Resource<Model> blockPurpurPillarHorizontal();

        @Nullable Resource<Model> blockPurpurSlab();

        @Nullable Resource<Model> blockPurpurSlabTop();

        @Nullable Resource<Model> blockPurpurStairs();

        @Nullable Resource<Model> blockPurpurStairsInner();

        @Nullable Resource<Model> blockPurpurStairsOuter();

        @Nullable Resource<Model> blockQuartzBlock();

        @Nullable Resource<Model> blockQuartzBricks();

        @Nullable Resource<Model> blockQuartzPillar();

        @Nullable Resource<Model> blockQuartzPillarHorizontal();

        @Nullable Resource<Model> blockQuartzSlab();

        @Nullable Resource<Model> blockQuartzSlabTop();

        @Nullable Resource<Model> blockQuartzStairs();

        @Nullable Resource<Model> blockQuartzStairsInner();

        @Nullable Resource<Model> blockQuartzStairsOuter();

        @Nullable Resource<Model> blockRail();

        @Nullable Resource<Model> blockRailCorner();

        @Nullable Resource<Model> blockRailCurved();

        @Nullable Resource<Model> blockRailFlat();

        @Nullable Resource<Model> blockRailRaisedNe();

        @Nullable Resource<Model> blockRailRaisedSw();

        @Nullable Resource<Model> blockRawCopperBlock();

        @Nullable Resource<Model> blockRawGoldBlock();

        @Nullable Resource<Model> blockRawIronBlock();

        @Nullable Resource<Model> blockRedBedFoot();

        @Nullable Resource<Model> blockRedBedHead();

        @Nullable Resource<Model> blockRedCandleCake();

        @Nullable Resource<Model> blockRedCandleCakeLit();

        @Nullable Resource<Model> blockRedCandleFourCandles();

        @Nullable Resource<Model> blockRedCandleFourCandlesLit();

        @Nullable Resource<Model> blockRedCandleOneCandle();

        @Nullable Resource<Model> blockRedCandleOneCandleLit();

        @Nullable Resource<Model> blockRedCandleThreeCandles();

        @Nullable Resource<Model> blockRedCandleThreeCandlesLit();

        @Nullable Resource<Model> blockRedCandleTwoCandles();

        @Nullable Resource<Model> blockRedCandleTwoCandlesLit();

        @Nullable Resource<Model> blockRedCarpet();

        @Nullable Resource<Model> blockRedConcrete();

        @Nullable Resource<Model> blockRedConcretePowder();

        @Nullable Resource<Model> blockRedConcreteSlab();

        @Nullable Resource<Model> blockRedConcreteSlabTop();

        @Nullable Resource<Model> blockRedConcreteStairs();

        @Nullable Resource<Model> blockRedConcreteStairsInner();

        @Nullable Resource<Model> blockRedConcreteStairsOuter();

        @Nullable Resource<Model> blockRedGlazedTerracotta();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlock();

        @Nullable Resource<Model> blockRedMushroomBlockInventory();

        @Nullable Resource<Model> blockRedNetherBrickSlab();

        @Nullable Resource<Model> blockRedNetherBrickSlabTop();

        @Nullable Resource<Model> blockRedNetherBrickStairs();

        @Nullable Resource<Model> blockRedNetherBrickStairsInner();

        @Nullable Resource<Model> blockRedNetherBrickStairsOuter();

        @Nullable Resource<Model> blockRedNetherBrickWallInventory();

        @Nullable Resource<Model> blockRedNetherBrickWallPost();

        @Nullable Resource<Model> blockRedNetherBrickWallSide();

        @Nullable Resource<Model> blockRedNetherBrickWallSideTall();

        @Nullable Resource<Model> blockRedNetherBricks();

        @Nullable Resource<Model> blockRedPoplarLeaves();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedSandstone();

        @Nullable Resource<Model> blockRedSandstoneSlab();

        @Nullable Resource<Model> blockRedSandstoneSlabTop();

        @Nullable Resource<Model> blockRedSandstoneStairs();

        @Nullable Resource<Model> blockRedSandstoneStairsInner();

        @Nullable Resource<Model> blockRedSandstoneStairsOuter();

        @Nullable Resource<Model> blockRedSandstoneWallInventory();

        @Nullable Resource<Model> blockRedSandstoneWallPost();

        @Nullable Resource<Model> blockRedSandstoneWallSide();

        @Nullable Resource<Model> blockRedSandstoneWallSideTall();

        @Nullable Resource<Model> blockRedShrub();

        @Nullable Resource<Model> blockRedShulkerBox();

        @Nullable Resource<Model> blockRedStainedGlass();

        @Nullable Resource<Model> blockRedStainedGlassPaneNoside();

        @Nullable Resource<Model> blockRedStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockRedStainedGlassPanePost();

        @Nullable Resource<Model> blockRedStainedGlassPaneSide();

        @Nullable Resource<Model> blockRedStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockRedTerracotta();

        @Nullable Resource<Model> blockRedTulip();

        @Nullable Resource<Model> blockRedWool();

        @Nullable Resource<Model> blockRedWoolSlab();

        @Nullable Resource<Model> blockRedWoolSlabTop();

        @Nullable Resource<Model> blockRedWoolStairs();

        @Nullable Resource<Model> blockRedWoolStairsInner();

        @Nullable Resource<Model> blockRedWoolStairsOuter();

        @Nullable Resource<Model> blockRedstoneBlock();

        @Nullable Resource<Model> blockRedstoneDustDot();

        @Nullable Resource<Model> blockRedstoneDustSide();

        @Nullable Resource<Model> blockRedstoneDustSide0();

        @Nullable Resource<Model> blockRedstoneDustSide1();

        @Nullable Resource<Model> blockRedstoneDustSideAlt();

        @Nullable Resource<Model> blockRedstoneDustSideAlt0();

        @Nullable Resource<Model> blockRedstoneDustSideAlt1();

        @Nullable Resource<Model> blockRedstoneDustUp();

        @Nullable Resource<Model> blockRedstoneLamp();

        @Nullable Resource<Model> blockRedstoneLampOn();

        @Nullable Resource<Model> blockRedstoneOre();

        @Nullable Resource<Model> blockRedstoneTorch();

        @Nullable Resource<Model> blockRedstoneTorchOff();

        @Nullable Resource<Model> blockRedstoneWallTorch();

        @Nullable Resource<Model> blockRedstoneWallTorchOff();

        @Nullable Resource<Model> blockReinforcedDeepslate();

        @Nullable Resource<Model> blockRepeater1tick();

        @Nullable Resource<Model> blockRepeater1tickLocked();

        @Nullable Resource<Model> blockRepeater1tickOn();

        @Nullable Resource<Model> blockRepeater1tickOnLocked();

        @Nullable Resource<Model> blockRepeater2tick();

        @Nullable Resource<Model> blockRepeater2tickLocked();

        @Nullable Resource<Model> blockRepeater2tickOn();

        @Nullable Resource<Model> blockRepeater2tickOnLocked();

        @Nullable Resource<Model> blockRepeater3tick();

        @Nullable Resource<Model> blockRepeater3tickLocked();

        @Nullable Resource<Model> blockRepeater3tickOn();

        @Nullable Resource<Model> blockRepeater3tickOnLocked();

        @Nullable Resource<Model> blockRepeater4tick();

        @Nullable Resource<Model> blockRepeater4tickLocked();

        @Nullable Resource<Model> blockRepeater4tickOn();

        @Nullable Resource<Model> blockRepeater4tickOnLocked();

        @Nullable Resource<Model> blockRepeatingCommandBlock();

        @Nullable Resource<Model> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Model> blockResinBlock();

        @Nullable Resource<Model> blockResinBrickSlab();

        @Nullable Resource<Model> blockResinBrickSlabTop();

        @Nullable Resource<Model> blockResinBrickStairs();

        @Nullable Resource<Model> blockResinBrickStairsInner();

        @Nullable Resource<Model> blockResinBrickStairsOuter();

        @Nullable Resource<Model> blockResinBrickWallInventory();

        @Nullable Resource<Model> blockResinBrickWallPost();

        @Nullable Resource<Model> blockResinBrickWallSide();

        @Nullable Resource<Model> blockResinBrickWallSideTall();

        @Nullable Resource<Model> blockResinBricks();

        @Nullable Resource<Model> blockResinClump();

        @Nullable Resource<Model> blockRespawnAnchor0();

        @Nullable Resource<Model> blockRespawnAnchor1();

        @Nullable Resource<Model> blockRespawnAnchor2();

        @Nullable Resource<Model> blockRespawnAnchor3();

        @Nullable Resource<Model> blockRespawnAnchor4();

        @Nullable Resource<Model> blockRootedDirt();

        @Nullable Resource<Model> blockRoseBushBottom();

        @Nullable Resource<Model> blockRoseBushTop();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstone();

        @Nullable Resource<Model> blockSandstoneSlab();

        @Nullable Resource<Model> blockSandstoneSlabTop();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSandstoneStairsInner();

        @Nullable Resource<Model> blockSandstoneStairsOuter();

        @Nullable Resource<Model> blockSandstoneWallInventory();

        @Nullable Resource<Model> blockSandstoneWallPost();

        @Nullable Resource<Model> blockSandstoneWallSide();

        @Nullable Resource<Model> blockSandstoneWallSideTall();

        @Nullable Resource<Model> blockScaffoldingStable();

        @Nullable Resource<Model> blockScaffoldingUnstable();

        @Nullable Resource<Model> blockSculk();

        @Nullable Resource<Model> blockSculkCatalyst();

        @Nullable Resource<Model> blockSculkCatalystBloom();

        @Nullable Resource<Model> blockSculkMirrored();

        @Nullable Resource<Model> blockSculkSensor();

        @Nullable Resource<Model> blockSculkSensorActive();

        @Nullable Resource<Model> blockSculkSensorInactive();

        @Nullable Resource<Model> blockSculkShrieker();

        @Nullable Resource<Model> blockSculkShriekerCanSummon();

        @Nullable Resource<Model> blockSculkVein();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSeaPickle();

        @Nullable Resource<Model> blockSeagrass();

        @Nullable Resource<Model> blockShelfMushroomStage0();

        @Nullable Resource<Model> blockShelfMushroomStage1();

        @Nullable Resource<Model> blockShortDryGrass();

        @Nullable Resource<Model> blockShortGrass();

        @Nullable Resource<Model> blockShroomlight();

        @Nullable Resource<Model> blockShulkerBox();

        @Nullable Resource<Model> blockSkull();

        @Nullable Resource<Model> blockSlab();

        @Nullable Resource<Model> blockSlabTop();

        @Nullable Resource<Model> blockSlightlyCrackedTurtleEgg();

        @Nullable Resource<Model> blockSlimeBlock();

        @Nullable Resource<Model> blockSmallAmethystBud();

        @Nullable Resource<Model> blockSmallDripleafBottom();

        @Nullable Resource<Model> blockSmallDripleafTop();

        @Nullable Resource<Model> blockSmithingTable();

        @Nullable Resource<Model> blockSmoker();

        @Nullable Resource<Model> blockSmokerOn();

        @Nullable Resource<Model> blockSmoothBasalt();

        @Nullable Resource<Model> blockSmoothQuartz();

        @Nullable Resource<Model> blockSmoothQuartzSlab();

        @Nullable Resource<Model> blockSmoothQuartzSlabTop();

        @Nullable Resource<Model> blockSmoothQuartzStairs();

        @Nullable Resource<Model> blockSmoothQuartzStairsInner();

        @Nullable Resource<Model> blockSmoothQuartzStairsOuter();

        @Nullable Resource<Model> blockSmoothRedSandstone();

        @Nullable Resource<Model> blockSmoothRedSandstoneSlab();

        @Nullable Resource<Model> blockSmoothRedSandstoneSlabTop();

        @Nullable Resource<Model> blockSmoothRedSandstoneStairs();

        @Nullable Resource<Model> blockSmoothRedSandstoneStairsInner();

        @Nullable Resource<Model> blockSmoothRedSandstoneStairsOuter();

        @Nullable Resource<Model> blockSmoothSandstone();

        @Nullable Resource<Model> blockSmoothSandstoneSlab();

        @Nullable Resource<Model> blockSmoothSandstoneSlabTop();

        @Nullable Resource<Model> blockSmoothSandstoneStairs();

        @Nullable Resource<Model> blockSmoothSandstoneStairsInner();

        @Nullable Resource<Model> blockSmoothSandstoneStairsOuter();

        @Nullable Resource<Model> blockSmoothStone();

        @Nullable Resource<Model> blockSmoothStoneSlab();

        @Nullable Resource<Model> blockSmoothStoneSlabDouble();

        @Nullable Resource<Model> blockSmoothStoneSlabTop();

        @Nullable Resource<Model> blockSnifferEgg();

        @Nullable Resource<Model> blockSnifferEggNotCracked();

        @Nullable Resource<Model> blockSnifferEggSlightlyCracked();

        @Nullable Resource<Model> blockSnifferEggVeryCracked();

        @Nullable Resource<Model> blockSnowBlock();

        @Nullable Resource<Model> blockSnowBrickSlab();

        @Nullable Resource<Model> blockSnowBrickSlabTop();

        @Nullable Resource<Model> blockSnowBrickStairs();

        @Nullable Resource<Model> blockSnowBrickStairsInner();

        @Nullable Resource<Model> blockSnowBrickStairsOuter();

        @Nullable Resource<Model> blockSnowBrickWallInventory();

        @Nullable Resource<Model> blockSnowBrickWallPost();

        @Nullable Resource<Model> blockSnowBrickWallSide();

        @Nullable Resource<Model> blockSnowBrickWallSideTall();

        @Nullable Resource<Model> blockSnowBricks();

        @Nullable Resource<Model> blockSnowHeight10();

        @Nullable Resource<Model> blockSnowHeight12();

        @Nullable Resource<Model> blockSnowHeight14();

        @Nullable Resource<Model> blockSnowHeight2();

        @Nullable Resource<Model> blockSnowHeight4();

        @Nullable Resource<Model> blockSnowHeight6();

        @Nullable Resource<Model> blockSnowHeight8();

        @Nullable Resource<Model> blockSoulCampfire();

        @Nullable Resource<Model> blockSoulFireFloor0();

        @Nullable Resource<Model> blockSoulFireFloor1();

        @Nullable Resource<Model> blockSoulFireSide0();

        @Nullable Resource<Model> blockSoulFireSide1();

        @Nullable Resource<Model> blockSoulFireSideAlt0();

        @Nullable Resource<Model> blockSoulFireSideAlt1();

        @Nullable Resource<Model> blockSoulLantern();

        @Nullable Resource<Model> blockSoulLanternHanging();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSoulSoil();

        @Nullable Resource<Model> blockSoulTorch();

        @Nullable Resource<Model> blockSoulWallTorch();

        @Nullable Resource<Model> blockSpawner();

        @Nullable Resource<Model> blockSponge();

        @Nullable Resource<Model> blockSporeBlossom();

        @Nullable Resource<Model> blockSpruceButton();

        @Nullable Resource<Model> blockSpruceButtonInventory();

        @Nullable Resource<Model> blockSpruceButtonPressed();

        @Nullable Resource<Model> blockSpruceDoorBottomLeft();

        @Nullable Resource<Model> blockSpruceDoorBottomLeftOpen();

        @Nullable Resource<Model> blockSpruceDoorBottomRight();

        @Nullable Resource<Model> blockSpruceDoorBottomRightOpen();

        @Nullable Resource<Model> blockSpruceDoorTopLeft();

        @Nullable Resource<Model> blockSpruceDoorTopLeftOpen();

        @Nullable Resource<Model> blockSpruceDoorTopRight();

        @Nullable Resource<Model> blockSpruceDoorTopRightOpen();

        @Nullable Resource<Model> blockSpruceFenceGate();

        @Nullable Resource<Model> blockSpruceFenceGateOpen();

        @Nullable Resource<Model> blockSpruceFenceGateWall();

        @Nullable Resource<Model> blockSpruceFenceGateWallOpen();

        @Nullable Resource<Model> blockSpruceFenceInventory();

        @Nullable Resource<Model> blockSpruceFencePost();

        @Nullable Resource<Model> blockSpruceFenceSide();

        @Nullable Resource<Model> blockSpruceHangingSignAttachedRot0();

        @Nullable Resource<Model> blockSpruceHangingSignAttachedRot1();

        @Nullable Resource<Model> blockSpruceHangingSignAttachedRot2();

        @Nullable Resource<Model> blockSpruceHangingSignAttachedRot3();

        @Nullable Resource<Model> blockSpruceHangingSignRot0();

        @Nullable Resource<Model> blockSpruceHangingSignRot1();

        @Nullable Resource<Model> blockSpruceHangingSignRot2();

        @Nullable Resource<Model> blockSpruceHangingSignRot3();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceLogHorizontal();

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSprucePressurePlate();

        @Nullable Resource<Model> blockSprucePressurePlateDown();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceShelf();

        @Nullable Resource<Model> blockSpruceShelfCenter();

        @Nullable Resource<Model> blockSpruceShelfInventory();

        @Nullable Resource<Model> blockSpruceShelfLeft();

        @Nullable Resource<Model> blockSpruceShelfRight();

        @Nullable Resource<Model> blockSpruceShelfUnconnected();

        @Nullable Resource<Model> blockSpruceShelfUnpowered();

        @Nullable Resource<Model> blockSpruceSignRot0();

        @Nullable Resource<Model> blockSpruceSignRot1();

        @Nullable Resource<Model> blockSpruceSignRot2();

        @Nullable Resource<Model> blockSpruceSignRot3();

        @Nullable Resource<Model> blockSpruceSlab();

        @Nullable Resource<Model> blockSpruceSlabTop();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockSpruceStairsInner();

        @Nullable Resource<Model> blockSpruceStairsOuter();

        @Nullable Resource<Model> blockSpruceTrapdoorBottom();

        @Nullable Resource<Model> blockSpruceTrapdoorOpen();

        @Nullable Resource<Model> blockSpruceTrapdoorTop();

        @Nullable Resource<Model> blockSpruceWallHangingSign();

        @Nullable Resource<Model> blockSpruceWallSign();

        @Nullable Resource<Model> blockSpruceWood();

        @Nullable Resource<Model> blockStairs();

        @Nullable Resource<Model> blockStemFruit();

        @Nullable Resource<Model> blockStemGrowth0();

        @Nullable Resource<Model> blockStemGrowth1();

        @Nullable Resource<Model> blockStemGrowth2();

        @Nullable Resource<Model> blockStemGrowth3();

        @Nullable Resource<Model> blockStemGrowth4();

        @Nullable Resource<Model> blockStemGrowth5();

        @Nullable Resource<Model> blockStemGrowth6();

        @Nullable Resource<Model> blockStemGrowth7();

        @Nullable Resource<Model> blockStickyPiston();

        @Nullable Resource<Model> blockStickyPistonInventory();

        @Nullable Resource<Model> blockStone();

        @Nullable Resource<Model> blockStoneBrickSlab();

        @Nullable Resource<Model> blockStoneBrickSlabTop();

        @Nullable Resource<Model> blockStoneBrickStairs();

        @Nullable Resource<Model> blockStoneBrickStairsInner();

        @Nullable Resource<Model> blockStoneBrickStairsOuter();

        @Nullable Resource<Model> blockStoneBrickWallInventory();

        @Nullable Resource<Model> blockStoneBrickWallPost();

        @Nullable Resource<Model> blockStoneBrickWallSide();

        @Nullable Resource<Model> blockStoneBrickWallSideTall();

        @Nullable Resource<Model> blockStoneBricks();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStoneButtonInventory();

        @Nullable Resource<Model> blockStoneButtonPressed();

        @Nullable Resource<Model> blockStoneMirrored();

        @Nullable Resource<Model> blockStonePressurePlate();

        @Nullable Resource<Model> blockStonePressurePlateDown();

        @Nullable Resource<Model> blockStoneSlab();

        @Nullable Resource<Model> blockStoneSlabTop();

        @Nullable Resource<Model> blockStoneStairs();

        @Nullable Resource<Model> blockStoneStairsInner();

        @Nullable Resource<Model> blockStoneStairsOuter();

        @Nullable Resource<Model> blockStonecutter();

        @Nullable Resource<Model> blockStrawBedFoot();

        @Nullable Resource<Model> blockStrawBedHead();

        @Nullable Resource<Model> blockStrippedAcaciaLog();

        @Nullable Resource<Model> blockStrippedAcaciaLogHorizontal();

        @Nullable Resource<Model> blockStrippedAcaciaWood();

        @Nullable Resource<Model> blockStrippedBambooBlock();

        @Nullable Resource<Model> blockStrippedBambooBlockX();

        @Nullable Resource<Model> blockStrippedBambooBlockY();

        @Nullable Resource<Model> blockStrippedBambooBlockZ();

        @Nullable Resource<Model> blockStrippedBirchLog();

        @Nullable Resource<Model> blockStrippedBirchLogHorizontal();

        @Nullable Resource<Model> blockStrippedBirchWood();

        @Nullable Resource<Model> blockStrippedCherryLog();

        @Nullable Resource<Model> blockStrippedCherryLogX();

        @Nullable Resource<Model> blockStrippedCherryLogY();

        @Nullable Resource<Model> blockStrippedCherryLogZ();

        @Nullable Resource<Model> blockStrippedCherryWood();

        @Nullable Resource<Model> blockStrippedCrimsonHyphae();

        @Nullable Resource<Model> blockStrippedCrimsonStem();

        @Nullable Resource<Model> blockStrippedDarkOakLog();

        @Nullable Resource<Model> blockStrippedDarkOakLogHorizontal();

        @Nullable Resource<Model> blockStrippedDarkOakWood();

        @Nullable Resource<Model> blockStrippedJungleLog();

        @Nullable Resource<Model> blockStrippedJungleLogHorizontal();

        @Nullable Resource<Model> blockStrippedJungleWood();

        @Nullable Resource<Model> blockStrippedMangroveLog();

        @Nullable Resource<Model> blockStrippedMangroveLogHorizontal();

        @Nullable Resource<Model> blockStrippedMangroveWood();

        @Nullable Resource<Model> blockStrippedOakLog();

        @Nullable Resource<Model> blockStrippedOakLogHorizontal();

        @Nullable Resource<Model> blockStrippedOakWood();

        @Nullable Resource<Model> blockStrippedPaleOakLog();

        @Nullable Resource<Model> blockStrippedPaleOakLogHorizontal();

        @Nullable Resource<Model> blockStrippedPaleOakWood();

        @Nullable Resource<Model> blockStrippedPoplarLog();

        @Nullable Resource<Model> blockStrippedPoplarLogHorizontal();

        @Nullable Resource<Model> blockStrippedPoplarWood();

        @Nullable Resource<Model> blockStrippedSpruceLog();

        @Nullable Resource<Model> blockStrippedSpruceLogHorizontal();

        @Nullable Resource<Model> blockStrippedSpruceWood();

        @Nullable Resource<Model> blockStrippedWarpedHyphae();

        @Nullable Resource<Model> blockStrippedWarpedStem();

        @Nullable Resource<Model> blockStructureBlock();

        @Nullable Resource<Model> blockStructureBlockCorner();

        @Nullable Resource<Model> blockStructureBlockData();

        @Nullable Resource<Model> blockStructureBlockLoad();

        @Nullable Resource<Model> blockStructureBlockSave();

        @Nullable Resource<Model> blockStructureVoid();

        @Nullable Resource<Model> blockSugarCane();

        @Nullable Resource<Model> blockSulfur();

        @Nullable Resource<Model> blockSulfurBrickSlab();

        @Nullable Resource<Model> blockSulfurBrickSlabTop();

        @Nullable Resource<Model> blockSulfurBrickStairs();

        @Nullable Resource<Model> blockSulfurBrickStairsInner();

        @Nullable Resource<Model> blockSulfurBrickStairsOuter();

        @Nullable Resource<Model> blockSulfurBrickWallInventory();

        @Nullable Resource<Model> blockSulfurBrickWallPost();

        @Nullable Resource<Model> blockSulfurBrickWallSide();

        @Nullable Resource<Model> blockSulfurBrickWallSideTall();

        @Nullable Resource<Model> blockSulfurBricks();

        @Nullable Resource<Model> blockSulfurSlab();

        @Nullable Resource<Model> blockSulfurSlabTop();

        @Nullable Resource<Model> blockSulfurSpikeDownBase();

        @Nullable Resource<Model> blockSulfurSpikeDownFrustum();

        @Nullable Resource<Model> blockSulfurSpikeDownMiddle();

        @Nullable Resource<Model> blockSulfurSpikeDownTip();

        @Nullable Resource<Model> blockSulfurSpikeDownTipMerge();

        @Nullable Resource<Model> blockSulfurSpikeUpBase();

        @Nullable Resource<Model> blockSulfurSpikeUpFrustum();

        @Nullable Resource<Model> blockSulfurSpikeUpMiddle();

        @Nullable Resource<Model> blockSulfurSpikeUpTip();

        @Nullable Resource<Model> blockSulfurSpikeUpTipMerge();

        @Nullable Resource<Model> blockSulfurStairs();

        @Nullable Resource<Model> blockSulfurStairsInner();

        @Nullable Resource<Model> blockSulfurStairsOuter();

        @Nullable Resource<Model> blockSulfurWallInventory();

        @Nullable Resource<Model> blockSulfurWallPost();

        @Nullable Resource<Model> blockSulfurWallSide();

        @Nullable Resource<Model> blockSulfurWallSideTall();

        @Nullable Resource<Model> blockSunflowerBottom();

        @Nullable Resource<Model> blockSunflowerTop();

        @Nullable Resource<Model> blockSuspiciousGravel0();

        @Nullable Resource<Model> blockSuspiciousGravel1();

        @Nullable Resource<Model> blockSuspiciousGravel2();

        @Nullable Resource<Model> blockSuspiciousGravel3();

        @Nullable Resource<Model> blockSuspiciousSand0();

        @Nullable Resource<Model> blockSuspiciousSand1();

        @Nullable Resource<Model> blockSuspiciousSand2();

        @Nullable Resource<Model> blockSuspiciousSand3();

        @Nullable Resource<Model> blockSweetBerryBushStage0();

        @Nullable Resource<Model> blockSweetBerryBushStage1();

        @Nullable Resource<Model> blockSweetBerryBushStage2();

        @Nullable Resource<Model> blockSweetBerryBushStage3();

        @Nullable Resource<Model> blockTallDryGrass();

        @Nullable Resource<Model> blockTallGrassBottom();

        @Nullable Resource<Model> blockTallGrassTop();

        @Nullable Resource<Model> blockTallSeagrassBottom();

        @Nullable Resource<Model> blockTallSeagrassTop();

        @Nullable Resource<Model> blockTarget();

        @Nullable Resource<Model> blockTemplateAnvil();

        @Nullable Resource<Model> blockTemplateAttachedHangingSignRot0();

        @Nullable Resource<Model> blockTemplateAttachedHangingSignRot1();

        @Nullable Resource<Model> blockTemplateAttachedHangingSignRot2();

        @Nullable Resource<Model> blockTemplateAttachedHangingSignRot3();

        @Nullable Resource<Model> blockTemplateAzalea();

        @Nullable Resource<Model> blockTemplateBarsCap();

        @Nullable Resource<Model> blockTemplateBarsCapAlt();

        @Nullable Resource<Model> blockTemplateBarsPost();

        @Nullable Resource<Model> blockTemplateBarsPostEnds();

        @Nullable Resource<Model> blockTemplateBarsSide();

        @Nullable Resource<Model> blockTemplateBarsSideAlt();

        @Nullable Resource<Model> blockTemplateBed();

        @Nullable Resource<Model> blockTemplateBedFoot();

        @Nullable Resource<Model> blockTemplateBedHead();

        @Nullable Resource<Model> blockTemplateCakeWithCandle();

        @Nullable Resource<Model> blockTemplateCampfire();

        @Nullable Resource<Model> blockTemplateCandle();

        @Nullable Resource<Model> blockTemplateCauldronFull();

        @Nullable Resource<Model> blockTemplateCauldronLevel1();

        @Nullable Resource<Model> blockTemplateCauldronLevel2();

        @Nullable Resource<Model> blockTemplateChain();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> blockTemplateChorusFlower();

        @Nullable Resource<Model> blockTemplateCommandBlock();

        @Nullable Resource<Model> blockTemplateCubeBottomTopIndented();

        @Nullable Resource<Model> blockTemplateCustomFenceGate();

        @Nullable Resource<Model> blockTemplateCustomFenceGateOpen();

        @Nullable Resource<Model> blockTemplateCustomFenceGateWall();

        @Nullable Resource<Model> blockTemplateCustomFenceGateWallOpen();

        @Nullable Resource<Model> blockTemplateDaylightDetector();

        @Nullable Resource<Model> blockTemplateFenceGate();

        @Nullable Resource<Model> blockTemplateFenceGateOpen();

        @Nullable Resource<Model> blockTemplateFenceGateWall();

        @Nullable Resource<Model> blockTemplateFenceGateWallOpen();

        @Nullable Resource<Model> blockTemplateFireFloor();

        @Nullable Resource<Model> blockTemplateFireSide();

        @Nullable Resource<Model> blockTemplateFireSideAlt();

        @Nullable Resource<Model> blockTemplateFireUp();

        @Nullable Resource<Model> blockTemplateFireUpAlt();

        @Nullable Resource<Model> blockTemplateFourCandles();

        @Nullable Resource<Model> blockTemplateFourTurtleEggs();

        @Nullable Resource<Model> blockTemplateGlassPaneNoside();

        @Nullable Resource<Model> blockTemplateGlassPaneNosideAlt();

        @Nullable Resource<Model> blockTemplateGlassPanePost();

        @Nullable Resource<Model> blockTemplateGlassPaneSide();

        @Nullable Resource<Model> blockTemplateGlassPaneSideAlt();

        @Nullable Resource<Model> blockTemplateGlazedTerracotta();

        @Nullable Resource<Model> blockTemplateHangingLantern();

        @Nullable Resource<Model> blockTemplateHangingSignRot0();

        @Nullable Resource<Model> blockTemplateHangingSignRot1();

        @Nullable Resource<Model> blockTemplateHangingSignRot2();

        @Nullable Resource<Model> blockTemplateHangingSignRot3();

        @Nullable Resource<Model> blockTemplateIcicle();

        @Nullable Resource<Model> blockTemplateIcicleBase();

        @Nullable Resource<Model> blockTemplateItemFrame();

        @Nullable Resource<Model> blockTemplateItemFrameMap();

        @Nullable Resource<Model> blockTemplateLantern();

        @Nullable Resource<Model> blockTemplateLeafLitter1();

        @Nullable Resource<Model> blockTemplateLeafLitter2();

        @Nullable Resource<Model> blockTemplateLeafLitter3();

        @Nullable Resource<Model> blockTemplateLeafLitter4();

        @Nullable Resource<Model> blockTemplateLightningRod();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorTop();

        @Nullable Resource<Model> blockTemplatePiston();

        @Nullable Resource<Model> blockTemplatePistonHead();

        @Nullable Resource<Model> blockTemplatePistonHeadShort();

        @Nullable Resource<Model> blockTemplatePottedAzaleaBush();

        @Nullable Resource<Model> blockTemplateRailRaisedNe();

        @Nullable Resource<Model> blockTemplateRailRaisedSw();

        @Nullable Resource<Model> blockTemplateRedstoneTorch();

        @Nullable Resource<Model> blockTemplateRedstoneTorchWall();

        @Nullable Resource<Model> blockTemplateSculkShrieker();

        @Nullable Resource<Model> blockTemplateSeagrass();

        @Nullable Resource<Model> blockTemplateShelfBody();

        @Nullable Resource<Model> blockTemplateShelfCenter();

        @Nullable Resource<Model> blockTemplateShelfInventory();

        @Nullable Resource<Model> blockTemplateShelfLeft();

        @Nullable Resource<Model> blockTemplateShelfRight();

        @Nullable Resource<Model> blockTemplateShelfUnconnected();

        @Nullable Resource<Model> blockTemplateShelfUnpowered();

        @Nullable Resource<Model> blockTemplateSignRot0();

        @Nullable Resource<Model> blockTemplateSignRot1();

        @Nullable Resource<Model> blockTemplateSignRot2();

        @Nullable Resource<Model> blockTemplateSignRot3();

        @Nullable Resource<Model> blockTemplateSingleFace();

        @Nullable Resource<Model> blockTemplateThreeCandles();

        @Nullable Resource<Model> blockTemplateThreeTurtleEggs();

        @Nullable Resource<Model> blockTemplateTorch();

        @Nullable Resource<Model> blockTemplateTorchUnlit();

        @Nullable Resource<Model> blockTemplateTorchWall();

        @Nullable Resource<Model> blockTemplateTorchWallUnlit();

        @Nullable Resource<Model> blockTemplateTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateTrapdoorTop();

        @Nullable Resource<Model> blockTemplateTurtleEgg();

        @Nullable Resource<Model> blockTemplateTwoCandles();

        @Nullable Resource<Model> blockTemplateTwoTurtleEggs();

        @Nullable Resource<Model> blockTemplateVault();

        @Nullable Resource<Model> blockTemplateWallHangingSign();

        @Nullable Resource<Model> blockTemplateWallPost();

        @Nullable Resource<Model> blockTemplateWallSide();

        @Nullable Resource<Model> blockTemplateWallSideTall();

        @Nullable Resource<Model> blockTemplateWallSign();

        @Nullable Resource<Model> blockTerracotta();

        @Nullable Resource<Model> blockTestBlockAccept();

        @Nullable Resource<Model> blockTestBlockFail();

        @Nullable Resource<Model> blockTestBlockLog();

        @Nullable Resource<Model> blockTestBlockStart();

        @Nullable Resource<Model> blockTestInstanceBlock();

        @Nullable Resource<Model> blockThinBlock();

        @Nullable Resource<Model> blockThreeDeadSeaPickles();

        @Nullable Resource<Model> blockThreeSeaPickles();

        @Nullable Resource<Model> blockThreeSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockThreeTurtleEggs();

        @Nullable Resource<Model> blockThreeVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockTintedCross();

        @Nullable Resource<Model> blockTintedFlowerPotCross();

        @Nullable Resource<Model> blockTintedGlass();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockTorchflower();

        @Nullable Resource<Model> blockTorchflowerCropStage0();

        @Nullable Resource<Model> blockTorchflowerCropStage1();

        @Nullable Resource<Model> blockTrappedChest();

        @Nullable Resource<Model> blockTrialSpawner();

        @Nullable Resource<Model> blockTrialSpawnerActive();

        @Nullable Resource<Model> blockTrialSpawnerActiveOminous();

        @Nullable Resource<Model> blockTrialSpawnerEjectingReward();

        @Nullable Resource<Model> blockTrialSpawnerEjectingRewardOminous();

        @Nullable Resource<Model> blockTrialSpawnerInactiveOminous();

        @Nullable Resource<Model> blockTripwireAttachedN();

        @Nullable Resource<Model> blockTripwireAttachedNe();

        @Nullable Resource<Model> blockTripwireAttachedNs();

        @Nullable Resource<Model> blockTripwireAttachedNse();

        @Nullable Resource<Model> blockTripwireAttachedNsew();

        @Nullable Resource<Model> blockTripwireHook();

        @Nullable Resource<Model> blockTripwireHookAttached();

        @Nullable Resource<Model> blockTripwireHookAttachedOn();

        @Nullable Resource<Model> blockTripwireHookOn();

        @Nullable Resource<Model> blockTripwireN();

        @Nullable Resource<Model> blockTripwireNe();

        @Nullable Resource<Model> blockTripwireNs();

        @Nullable Resource<Model> blockTripwireNse();

        @Nullable Resource<Model> blockTripwireNsew();

        @Nullable Resource<Model> blockTubeCoral();

        @Nullable Resource<Model> blockTubeCoralBlock();

        @Nullable Resource<Model> blockTubeCoralFan();

        @Nullable Resource<Model> blockTubeCoralWallFan();

        @Nullable Resource<Model> blockTuff();

        @Nullable Resource<Model> blockTuffBrickSlab();

        @Nullable Resource<Model> blockTuffBrickSlabTop();

        @Nullable Resource<Model> blockTuffBrickStairs();

        @Nullable Resource<Model> blockTuffBrickStairsInner();

        @Nullable Resource<Model> blockTuffBrickStairsOuter();

        @Nullable Resource<Model> blockTuffBrickWallInventory();

        @Nullable Resource<Model> blockTuffBrickWallPost();

        @Nullable Resource<Model> blockTuffBrickWallSide();

        @Nullable Resource<Model> blockTuffBrickWallSideTall();

        @Nullable Resource<Model> blockTuffBricks();

        @Nullable Resource<Model> blockTuffSlab();

        @Nullable Resource<Model> blockTuffSlabTop();

        @Nullable Resource<Model> blockTuffStairs();

        @Nullable Resource<Model> blockTuffStairsInner();

        @Nullable Resource<Model> blockTuffStairsOuter();

        @Nullable Resource<Model> blockTuffWallInventory();

        @Nullable Resource<Model> blockTuffWallPost();

        @Nullable Resource<Model> blockTuffWallSide();

        @Nullable Resource<Model> blockTuffWallSideTall();

        @Nullable Resource<Model> blockTurtleEgg();

        @Nullable Resource<Model> blockTwistingVines();

        @Nullable Resource<Model> blockTwistingVinesPlant();

        @Nullable Resource<Model> blockTwoDeadSeaPickles();

        @Nullable Resource<Model> blockTwoSeaPickles();

        @Nullable Resource<Model> blockTwoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockTwoTurtleEggs();

        @Nullable Resource<Model> blockTwoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockVault();

        @Nullable Resource<Model> blockVaultActive();

        @Nullable Resource<Model> blockVaultActiveOminous();

        @Nullable Resource<Model> blockVaultEjectingReward();

        @Nullable Resource<Model> blockVaultEjectingRewardOminous();

        @Nullable Resource<Model> blockVaultOminous();

        @Nullable Resource<Model> blockVaultUnlocking();

        @Nullable Resource<Model> blockVaultUnlockingOminous();

        @Nullable Resource<Model> blockVerdantFroglight();

        @Nullable Resource<Model> blockVerdantFroglightHorizontal();

        @Nullable Resource<Model> blockVeryCrackedTurtleEgg();

        @Nullable Resource<Model> blockVine();

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallTorch();

        @Nullable Resource<Model> blockWarpedButton();

        @Nullable Resource<Model> blockWarpedButtonInventory();

        @Nullable Resource<Model> blockWarpedButtonPressed();

        @Nullable Resource<Model> blockWarpedDoorBottomLeft();

        @Nullable Resource<Model> blockWarpedDoorBottomLeftOpen();

        @Nullable Resource<Model> blockWarpedDoorBottomRight();

        @Nullable Resource<Model> blockWarpedDoorBottomRightOpen();

        @Nullable Resource<Model> blockWarpedDoorTopLeft();

        @Nullable Resource<Model> blockWarpedDoorTopLeftOpen();

        @Nullable Resource<Model> blockWarpedDoorTopRight();

        @Nullable Resource<Model> blockWarpedDoorTopRightOpen();

        @Nullable Resource<Model> blockWarpedFenceGate();

        @Nullable Resource<Model> blockWarpedFenceGateOpen();

        @Nullable Resource<Model> blockWarpedFenceGateWall();

        @Nullable Resource<Model> blockWarpedFenceGateWallOpen();

        @Nullable Resource<Model> blockWarpedFenceInventory();

        @Nullable Resource<Model> blockWarpedFencePost();

        @Nullable Resource<Model> blockWarpedFenceSide();

        @Nullable Resource<Model> blockWarpedFungus();

        @Nullable Resource<Model> blockWarpedHangingSignAttachedRot0();

        @Nullable Resource<Model> blockWarpedHangingSignAttachedRot1();

        @Nullable Resource<Model> blockWarpedHangingSignAttachedRot2();

        @Nullable Resource<Model> blockWarpedHangingSignAttachedRot3();

        @Nullable Resource<Model> blockWarpedHangingSignRot0();

        @Nullable Resource<Model> blockWarpedHangingSignRot1();

        @Nullable Resource<Model> blockWarpedHangingSignRot2();

        @Nullable Resource<Model> blockWarpedHangingSignRot3();

        @Nullable Resource<Model> blockWarpedHyphae();

        @Nullable Resource<Model> blockWarpedNylium();

        @Nullable Resource<Model> blockWarpedPlanks();

        @Nullable Resource<Model> blockWarpedPressurePlate();

        @Nullable Resource<Model> blockWarpedPressurePlateDown();

        @Nullable Resource<Model> blockWarpedRoots();

        @Nullable Resource<Model> blockWarpedShelf();

        @Nullable Resource<Model> blockWarpedShelfCenter();

        @Nullable Resource<Model> blockWarpedShelfInventory();

        @Nullable Resource<Model> blockWarpedShelfLeft();

        @Nullable Resource<Model> blockWarpedShelfRight();

        @Nullable Resource<Model> blockWarpedShelfUnconnected();

        @Nullable Resource<Model> blockWarpedShelfUnpowered();

        @Nullable Resource<Model> blockWarpedSignRot0();

        @Nullable Resource<Model> blockWarpedSignRot1();

        @Nullable Resource<Model> blockWarpedSignRot2();

        @Nullable Resource<Model> blockWarpedSignRot3();

        @Nullable Resource<Model> blockWarpedSlab();

        @Nullable Resource<Model> blockWarpedSlabTop();

        @Nullable Resource<Model> blockWarpedStairs();

        @Nullable Resource<Model> blockWarpedStairsInner();

        @Nullable Resource<Model> blockWarpedStairsOuter();

        @Nullable Resource<Model> blockWarpedStem();

        @Nullable Resource<Model> blockWarpedTrapdoorBottom();

        @Nullable Resource<Model> blockWarpedTrapdoorOpen();

        @Nullable Resource<Model> blockWarpedTrapdoorTop();

        @Nullable Resource<Model> blockWarpedWallHangingSign();

        @Nullable Resource<Model> blockWarpedWallSign();

        @Nullable Resource<Model> blockWarpedWartBlock();

        @Nullable Resource<Model> blockWater();

        @Nullable Resource<Model> blockWaterCauldronFull();

        @Nullable Resource<Model> blockWaterCauldronLevel1();

        @Nullable Resource<Model> blockWaterCauldronLevel2();

        @Nullable Resource<Model> blockWeatheredChiseledCopper();

        @Nullable Resource<Model> blockWeatheredCopper();

        @Nullable Resource<Model> blockWeatheredCopperBarsCap();

        @Nullable Resource<Model> blockWeatheredCopperBarsCapAlt();

        @Nullable Resource<Model> blockWeatheredCopperBarsPost();

        @Nullable Resource<Model> blockWeatheredCopperBarsPostEnds();

        @Nullable Resource<Model> blockWeatheredCopperBarsSide();

        @Nullable Resource<Model> blockWeatheredCopperBarsSideAlt();

        @Nullable Resource<Model> blockWeatheredCopperBulb();

        @Nullable Resource<Model> blockWeatheredCopperBulbLit();

        @Nullable Resource<Model> blockWeatheredCopperBulbLitPowered();

        @Nullable Resource<Model> blockWeatheredCopperBulbPowered();

        @Nullable Resource<Model> blockWeatheredCopperChain();

        @Nullable Resource<Model> blockWeatheredCopperChest();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomRight();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopLeft();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopRight();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockWeatheredCopperGolemStatue();

        @Nullable Resource<Model> blockWeatheredCopperGrate();

        @Nullable Resource<Model> blockWeatheredCopperLantern();

        @Nullable Resource<Model> blockWeatheredCopperLanternHanging();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorTop();

        @Nullable Resource<Model> blockWeatheredCutCopper();

        @Nullable Resource<Model> blockWeatheredCutCopperSlab();

        @Nullable Resource<Model> blockWeatheredCutCopperSlabTop();

        @Nullable Resource<Model> blockWeatheredCutCopperStairs();

        @Nullable Resource<Model> blockWeatheredCutCopperStairsInner();

        @Nullable Resource<Model> blockWeatheredCutCopperStairsOuter();

        @Nullable Resource<Model> blockWeatheredLightningRod();

        @Nullable Resource<Model> blockWeepingVines();

        @Nullable Resource<Model> blockWeepingVinesPlant();

        @Nullable Resource<Model> blockWetSponge();

        @Nullable Resource<Model> blockWheatStage0();

        @Nullable Resource<Model> blockWheatStage1();

        @Nullable Resource<Model> blockWheatStage2();

        @Nullable Resource<Model> blockWheatStage3();

        @Nullable Resource<Model> blockWheatStage4();

        @Nullable Resource<Model> blockWheatStage5();

        @Nullable Resource<Model> blockWheatStage6();

        @Nullable Resource<Model> blockWheatStage7();

        @Nullable Resource<Model> blockWhiteBedFoot();

        @Nullable Resource<Model> blockWhiteBedHead();

        @Nullable Resource<Model> blockWhiteCandleCake();

        @Nullable Resource<Model> blockWhiteCandleCakeLit();

        @Nullable Resource<Model> blockWhiteCandleFourCandles();

        @Nullable Resource<Model> blockWhiteCandleFourCandlesLit();

        @Nullable Resource<Model> blockWhiteCandleOneCandle();

        @Nullable Resource<Model> blockWhiteCandleOneCandleLit();

        @Nullable Resource<Model> blockWhiteCandleThreeCandles();

        @Nullable Resource<Model> blockWhiteCandleThreeCandlesLit();

        @Nullable Resource<Model> blockWhiteCandleTwoCandles();

        @Nullable Resource<Model> blockWhiteCandleTwoCandlesLit();

        @Nullable Resource<Model> blockWhiteCarpet();

        @Nullable Resource<Model> blockWhiteConcrete();

        @Nullable Resource<Model> blockWhiteConcretePowder();

        @Nullable Resource<Model> blockWhiteConcreteSlab();

        @Nullable Resource<Model> blockWhiteConcreteSlabTop();

        @Nullable Resource<Model> blockWhiteConcreteStairs();

        @Nullable Resource<Model> blockWhiteConcreteStairsInner();

        @Nullable Resource<Model> blockWhiteConcreteStairsOuter();

        @Nullable Resource<Model> blockWhiteGlazedTerracotta();

        @Nullable Resource<Model> blockWhiteShulkerBox();

        @Nullable Resource<Model> blockWhiteStainedGlass();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNoside();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockWhiteStainedGlassPanePost();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSide();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockWhiteTerracotta();

        @Nullable Resource<Model> blockWhiteTulip();

        @Nullable Resource<Model> blockWhiteWool();

        @Nullable Resource<Model> blockWhiteWoolSlab();

        @Nullable Resource<Model> blockWhiteWoolSlabTop();

        @Nullable Resource<Model> blockWhiteWoolStairs();

        @Nullable Resource<Model> blockWhiteWoolStairsInner();

        @Nullable Resource<Model> blockWhiteWoolStairsOuter();

        @Nullable Resource<Model> blockWildflowers1();

        @Nullable Resource<Model> blockWildflowers2();

        @Nullable Resource<Model> blockWildflowers3();

        @Nullable Resource<Model> blockWildflowers4();

        @Nullable Resource<Model> blockWitherRose();

        @Nullable Resource<Model> blockYellowBedFoot();

        @Nullable Resource<Model> blockYellowBedHead();

        @Nullable Resource<Model> blockYellowCandleCake();

        @Nullable Resource<Model> blockYellowCandleCakeLit();

        @Nullable Resource<Model> blockYellowCandleFourCandles();

        @Nullable Resource<Model> blockYellowCandleFourCandlesLit();

        @Nullable Resource<Model> blockYellowCandleOneCandle();

        @Nullable Resource<Model> blockYellowCandleOneCandleLit();

        @Nullable Resource<Model> blockYellowCandleThreeCandles();

        @Nullable Resource<Model> blockYellowCandleThreeCandlesLit();

        @Nullable Resource<Model> blockYellowCandleTwoCandles();

        @Nullable Resource<Model> blockYellowCandleTwoCandlesLit();

        @Nullable Resource<Model> blockYellowCarpet();

        @Nullable Resource<Model> blockYellowConcrete();

        @Nullable Resource<Model> blockYellowConcretePowder();

        @Nullable Resource<Model> blockYellowConcreteSlab();

        @Nullable Resource<Model> blockYellowConcreteSlabTop();

        @Nullable Resource<Model> blockYellowConcreteStairs();

        @Nullable Resource<Model> blockYellowConcreteStairsInner();

        @Nullable Resource<Model> blockYellowConcreteStairsOuter();

        @Nullable Resource<Model> blockYellowGlazedTerracotta();

        @Nullable Resource<Model> blockYellowPoplarLeaves();

        @Nullable Resource<Model> blockYellowShulkerBox();

        @Nullable Resource<Model> blockYellowStainedGlass();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNoside();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockYellowStainedGlassPanePost();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSide();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockYellowTerracotta();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> blockYellowWoolSlab();

        @Nullable Resource<Model> blockYellowWoolSlabTop();

        @Nullable Resource<Model> blockYellowWoolStairs();

        @Nullable Resource<Model> blockYellowWoolStairsInner();

        @Nullable Resource<Model> blockYellowWoolStairsOuter();

        @Nullable Resource<Model> itemAbandonedCampMap();

        @Nullable Resource<Model> itemAcaciaBoat();

        @Nullable Resource<Model> itemAcaciaChestBoat();

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaHangingSign();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSign();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAir();

        @Nullable Resource<Model> itemAllaySpawnEgg();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAmethystBud();

        @Nullable Resource<Model> itemAmethystCluster();

        @Nullable Resource<Model> itemAmethystShard();

        @Nullable Resource<Model> itemAnglerPotterySherd();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArcherPotterySherd();

        @Nullable Resource<Model> itemArmadilloScute();

        @Nullable Resource<Model> itemArmadilloSpawnEgg();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArmsUpPotterySherd();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemAxolotlBucket();

        @Nullable Resource<Model> itemAxolotlSpawnEgg();

        @Nullable Resource<Model> itemAzureBluet();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBamboo();

        @Nullable Resource<Model> itemBambooChestRaft();

        @Nullable Resource<Model> itemBambooDoor();

        @Nullable Resource<Model> itemBambooHangingSign();

        @Nullable Resource<Model> itemBambooRaft();

        @Nullable Resource<Model> itemBambooSign();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBatSpawnEgg();

        @Nullable Resource<Model> itemBeeSpawnEgg();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBeetroot();

        @Nullable Resource<Model> itemBeetrootSeeds();

        @Nullable Resource<Model> itemBeetrootSoup();

        @Nullable Resource<Model> itemBell();

        @Nullable Resource<Model> itemBigDripleaf();

        @Nullable Resource<Model> itemBirchBoat();

        @Nullable Resource<Model> itemBirchChestBoat();

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchHangingSign();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSign();

        @Nullable Resource<Model> itemBlackBundle();

        @Nullable Resource<Model> itemBlackBundleOpenBack();

        @Nullable Resource<Model> itemBlackBundleOpenFront();

        @Nullable Resource<Model> itemBlackCandle();

        @Nullable Resource<Model> itemBlackCushion();

        @Nullable Resource<Model> itemBlackDye();

        @Nullable Resource<Model> itemBlackHarness();

        @Nullable Resource<Model> itemBlackShulkerBox();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBladePotterySherd();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlazeSpawnEgg();

        @Nullable Resource<Model> itemBlueBundle();

        @Nullable Resource<Model> itemBlueBundleOpenBack();

        @Nullable Resource<Model> itemBlueBundleOpenFront();

        @Nullable Resource<Model> itemBlueCandle();

        @Nullable Resource<Model> itemBlueCushion();

        @Nullable Resource<Model> itemBlueDye();

        @Nullable Resource<Model> itemBlueEgg();

        @Nullable Resource<Model> itemBlueHarness();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueShulkerBox();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBoggedSpawnEgg();

        @Nullable Resource<Model> itemBoltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBoneMeal();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBordureIndentedBannerPattern();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowPulling0();

        @Nullable Resource<Model> itemBowPulling1();

        @Nullable Resource<Model> itemBowPulling2();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBrainCoral();

        @Nullable Resource<Model> itemBrainCoralFan();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBreezeRod();

        @Nullable Resource<Model> itemBreezeSpawnEgg();

        @Nullable Resource<Model> itemBrewerPotterySherd();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrownBundle();

        @Nullable Resource<Model> itemBrownBundleOpenBack();

        @Nullable Resource<Model> itemBrownBundleOpenFront();

        @Nullable Resource<Model> itemBrownCandle();

        @Nullable Resource<Model> itemBrownCushion();

        @Nullable Resource<Model> itemBrownDye();

        @Nullable Resource<Model> itemBrownEgg();

        @Nullable Resource<Model> itemBrownHarness();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownShulkerBox();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemBrush();

        @Nullable Resource<Model> itemBrushBrushing0();

        @Nullable Resource<Model> itemBrushBrushing1();

        @Nullable Resource<Model> itemBrushBrushing2();

        @Nullable Resource<Model> itemBubbleCoral();

        @Nullable Resource<Model> itemBubbleCoralFan();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemBundle();

        @Nullable Resource<Model> itemBundleOpenBack();

        @Nullable Resource<Model> itemBundleOpenFront();

        @Nullable Resource<Model> itemBuriedAncientCityMap();

        @Nullable Resource<Model> itemBuriedMineshaftMap();

        @Nullable Resource<Model> itemBuriedTreasureMap();

        @Nullable Resource<Model> itemBuriedTrialChambersMap();

        @Nullable Resource<Model> itemBurnPotterySherd();

        @Nullable Resource<Model> itemBush();

        @Nullable Resource<Model> itemCactusFlower();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCamelHuskSpawnEgg();

        @Nullable Resource<Model> itemCamelSpawnEgg();

        @Nullable Resource<Model> itemCampfire();

        @Nullable Resource<Model> itemCandle();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCatSpawnEgg();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemCaveSpiderSpawnEgg();

        @Nullable Resource<Model> itemChainmailBoots();

        @Nullable Resource<Model> itemChainmailBootsAmethystTrim();

        @Nullable Resource<Model> itemChainmailBootsCopperTrim();

        @Nullable Resource<Model> itemChainmailBootsDiamondTrim();

        @Nullable Resource<Model> itemChainmailBootsEmeraldTrim();

        @Nullable Resource<Model> itemChainmailBootsGoldTrim();

        @Nullable Resource<Model> itemChainmailBootsIronTrim();

        @Nullable Resource<Model> itemChainmailBootsLapisTrim();

        @Nullable Resource<Model> itemChainmailBootsNetheriteTrim();

        @Nullable Resource<Model> itemChainmailBootsQuartzTrim();

        @Nullable Resource<Model> itemChainmailBootsRedstoneTrim();

        @Nullable Resource<Model> itemChainmailBootsResinTrim();

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailChestplateAmethystTrim();

        @Nullable Resource<Model> itemChainmailChestplateCopperTrim();

        @Nullable Resource<Model> itemChainmailChestplateDiamondTrim();

        @Nullable Resource<Model> itemChainmailChestplateEmeraldTrim();

        @Nullable Resource<Model> itemChainmailChestplateGoldTrim();

        @Nullable Resource<Model> itemChainmailChestplateIronTrim();

        @Nullable Resource<Model> itemChainmailChestplateLapisTrim();

        @Nullable Resource<Model> itemChainmailChestplateNetheriteTrim();

        @Nullable Resource<Model> itemChainmailChestplateQuartzTrim();

        @Nullable Resource<Model> itemChainmailChestplateRedstoneTrim();

        @Nullable Resource<Model> itemChainmailChestplateResinTrim();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailHelmetAmethystTrim();

        @Nullable Resource<Model> itemChainmailHelmetCopperTrim();

        @Nullable Resource<Model> itemChainmailHelmetDiamondTrim();

        @Nullable Resource<Model> itemChainmailHelmetEmeraldTrim();

        @Nullable Resource<Model> itemChainmailHelmetGoldTrim();

        @Nullable Resource<Model> itemChainmailHelmetIronTrim();

        @Nullable Resource<Model> itemChainmailHelmetLapisTrim();

        @Nullable Resource<Model> itemChainmailHelmetNetheriteTrim();

        @Nullable Resource<Model> itemChainmailHelmetQuartzTrim();

        @Nullable Resource<Model> itemChainmailHelmetRedstoneTrim();

        @Nullable Resource<Model> itemChainmailHelmetResinTrim();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemChainmailLeggingsAmethystTrim();

        @Nullable Resource<Model> itemChainmailLeggingsCopperTrim();

        @Nullable Resource<Model> itemChainmailLeggingsDiamondTrim();

        @Nullable Resource<Model> itemChainmailLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemChainmailLeggingsGoldTrim();

        @Nullable Resource<Model> itemChainmailLeggingsIronTrim();

        @Nullable Resource<Model> itemChainmailLeggingsLapisTrim();

        @Nullable Resource<Model> itemChainmailLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemChainmailLeggingsQuartzTrim();

        @Nullable Resource<Model> itemChainmailLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemChainmailLeggingsResinTrim();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemCherryBoat();

        @Nullable Resource<Model> itemCherryChestBoat();

        @Nullable Resource<Model> itemCherryDoor();

        @Nullable Resource<Model> itemCherryHangingSign();

        @Nullable Resource<Model> itemCherrySapling();

        @Nullable Resource<Model> itemCherrySign();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChickenSpawnEgg();

        @Nullable Resource<Model> itemChorusFruit();

        @Nullable Resource<Model> itemClayBall();

        @Nullable Resource<Model> itemClock00();

        @Nullable Resource<Model> itemClock01();

        @Nullable Resource<Model> itemClock02();

        @Nullable Resource<Model> itemClock03();

        @Nullable Resource<Model> itemClock04();

        @Nullable Resource<Model> itemClock05();

        @Nullable Resource<Model> itemClock06();

        @Nullable Resource<Model> itemClock07();

        @Nullable Resource<Model> itemClock08();

        @Nullable Resource<Model> itemClock09();

        @Nullable Resource<Model> itemClock10();

        @Nullable Resource<Model> itemClock11();

        @Nullable Resource<Model> itemClock12();

        @Nullable Resource<Model> itemClock13();

        @Nullable Resource<Model> itemClock14();

        @Nullable Resource<Model> itemClock15();

        @Nullable Resource<Model> itemClock16();

        @Nullable Resource<Model> itemClock17();

        @Nullable Resource<Model> itemClock18();

        @Nullable Resource<Model> itemClock19();

        @Nullable Resource<Model> itemClock20();

        @Nullable Resource<Model> itemClock21();

        @Nullable Resource<Model> itemClock22();

        @Nullable Resource<Model> itemClock23();

        @Nullable Resource<Model> itemClock24();

        @Nullable Resource<Model> itemClock25();

        @Nullable Resource<Model> itemClock26();

        @Nullable Resource<Model> itemClock27();

        @Nullable Resource<Model> itemClock28();

        @Nullable Resource<Model> itemClock29();

        @Nullable Resource<Model> itemClock30();

        @Nullable Resource<Model> itemClock31();

        @Nullable Resource<Model> itemClock32();

        @Nullable Resource<Model> itemClock33();

        @Nullable Resource<Model> itemClock34();

        @Nullable Resource<Model> itemClock35();

        @Nullable Resource<Model> itemClock36();

        @Nullable Resource<Model> itemClock37();

        @Nullable Resource<Model> itemClock38();

        @Nullable Resource<Model> itemClock39();

        @Nullable Resource<Model> itemClock40();

        @Nullable Resource<Model> itemClock41();

        @Nullable Resource<Model> itemClock42();

        @Nullable Resource<Model> itemClock43();

        @Nullable Resource<Model> itemClock44();

        @Nullable Resource<Model> itemClock45();

        @Nullable Resource<Model> itemClock46();

        @Nullable Resource<Model> itemClock47();

        @Nullable Resource<Model> itemClock48();

        @Nullable Resource<Model> itemClock49();

        @Nullable Resource<Model> itemClock50();

        @Nullable Resource<Model> itemClock51();

        @Nullable Resource<Model> itemClock52();

        @Nullable Resource<Model> itemClock53();

        @Nullable Resource<Model> itemClock54();

        @Nullable Resource<Model> itemClock55();

        @Nullable Resource<Model> itemClock56();

        @Nullable Resource<Model> itemClock57();

        @Nullable Resource<Model> itemClock58();

        @Nullable Resource<Model> itemClock59();

        @Nullable Resource<Model> itemClock60();

        @Nullable Resource<Model> itemClock61();

        @Nullable Resource<Model> itemClock62();

        @Nullable Resource<Model> itemClock63();

        @Nullable Resource<Model> itemClosedEyeblossom();

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemCobweb();

        @Nullable Resource<Model> itemCocoaBeans();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCodBucket();

        @Nullable Resource<Model> itemCodSpawnEgg();

        @Nullable Resource<Model> itemCommandBlockMinecart();

        @Nullable Resource<Model> itemComparator();

        @Nullable Resource<Model> itemCompass00();

        @Nullable Resource<Model> itemCompass01();

        @Nullable Resource<Model> itemCompass02();

        @Nullable Resource<Model> itemCompass03();

        @Nullable Resource<Model> itemCompass04();

        @Nullable Resource<Model> itemCompass05();

        @Nullable Resource<Model> itemCompass06();

        @Nullable Resource<Model> itemCompass07();

        @Nullable Resource<Model> itemCompass08();

        @Nullable Resource<Model> itemCompass09();

        @Nullable Resource<Model> itemCompass10();

        @Nullable Resource<Model> itemCompass11();

        @Nullable Resource<Model> itemCompass12();

        @Nullable Resource<Model> itemCompass13();

        @Nullable Resource<Model> itemCompass14();

        @Nullable Resource<Model> itemCompass15();

        @Nullable Resource<Model> itemCompass16();

        @Nullable Resource<Model> itemCompass17();

        @Nullable Resource<Model> itemCompass18();

        @Nullable Resource<Model> itemCompass19();

        @Nullable Resource<Model> itemCompass20();

        @Nullable Resource<Model> itemCompass21();

        @Nullable Resource<Model> itemCompass22();

        @Nullable Resource<Model> itemCompass23();

        @Nullable Resource<Model> itemCompass24();

        @Nullable Resource<Model> itemCompass25();

        @Nullable Resource<Model> itemCompass26();

        @Nullable Resource<Model> itemCompass27();

        @Nullable Resource<Model> itemCompass28();

        @Nullable Resource<Model> itemCompass29();

        @Nullable Resource<Model> itemCompass30();

        @Nullable Resource<Model> itemCompass31();

        @Nullable Resource<Model> itemConduit();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCopperAxe();

        @Nullable Resource<Model> itemCopperBars();

        @Nullable Resource<Model> itemCopperBoots();

        @Nullable Resource<Model> itemCopperBootsAmethystTrim();

        @Nullable Resource<Model> itemCopperBootsCopperTrim();

        @Nullable Resource<Model> itemCopperBootsDiamondTrim();

        @Nullable Resource<Model> itemCopperBootsEmeraldTrim();

        @Nullable Resource<Model> itemCopperBootsGoldTrim();

        @Nullable Resource<Model> itemCopperBootsIronTrim();

        @Nullable Resource<Model> itemCopperBootsLapisTrim();

        @Nullable Resource<Model> itemCopperBootsNetheriteTrim();

        @Nullable Resource<Model> itemCopperBootsQuartzTrim();

        @Nullable Resource<Model> itemCopperBootsRedstoneTrim();

        @Nullable Resource<Model> itemCopperBootsResinTrim();

        @Nullable Resource<Model> itemCopperChain();

        @Nullable Resource<Model> itemCopperChest();

        @Nullable Resource<Model> itemCopperChestplate();

        @Nullable Resource<Model> itemCopperChestplateAmethystTrim();

        @Nullable Resource<Model> itemCopperChestplateCopperTrim();

        @Nullable Resource<Model> itemCopperChestplateDiamondTrim();

        @Nullable Resource<Model> itemCopperChestplateEmeraldTrim();

        @Nullable Resource<Model> itemCopperChestplateGoldTrim();

        @Nullable Resource<Model> itemCopperChestplateIronTrim();

        @Nullable Resource<Model> itemCopperChestplateLapisTrim();

        @Nullable Resource<Model> itemCopperChestplateNetheriteTrim();

        @Nullable Resource<Model> itemCopperChestplateQuartzTrim();

        @Nullable Resource<Model> itemCopperChestplateRedstoneTrim();

        @Nullable Resource<Model> itemCopperChestplateResinTrim();

        @Nullable Resource<Model> itemCopperDoor();

        @Nullable Resource<Model> itemCopperGolemSpawnEgg();

        @Nullable Resource<Model> itemCopperHelmet();

        @Nullable Resource<Model> itemCopperHelmetAmethystTrim();

        @Nullable Resource<Model> itemCopperHelmetCopperTrim();

        @Nullable Resource<Model> itemCopperHelmetDiamondTrim();

        @Nullable Resource<Model> itemCopperHelmetEmeraldTrim();

        @Nullable Resource<Model> itemCopperHelmetGoldTrim();

        @Nullable Resource<Model> itemCopperHelmetIronTrim();

        @Nullable Resource<Model> itemCopperHelmetLapisTrim();

        @Nullable Resource<Model> itemCopperHelmetNetheriteTrim();

        @Nullable Resource<Model> itemCopperHelmetQuartzTrim();

        @Nullable Resource<Model> itemCopperHelmetRedstoneTrim();

        @Nullable Resource<Model> itemCopperHelmetResinTrim();

        @Nullable Resource<Model> itemCopperHoe();

        @Nullable Resource<Model> itemCopperHorseArmor();

        @Nullable Resource<Model> itemCopperIngot();

        @Nullable Resource<Model> itemCopperLantern();

        @Nullable Resource<Model> itemCopperLeggings();

        @Nullable Resource<Model> itemCopperLeggingsAmethystTrim();

        @Nullable Resource<Model> itemCopperLeggingsCopperTrim();

        @Nullable Resource<Model> itemCopperLeggingsDiamondTrim();

        @Nullable Resource<Model> itemCopperLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemCopperLeggingsGoldTrim();

        @Nullable Resource<Model> itemCopperLeggingsIronTrim();

        @Nullable Resource<Model> itemCopperLeggingsLapisTrim();

        @Nullable Resource<Model> itemCopperLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemCopperLeggingsQuartzTrim();

        @Nullable Resource<Model> itemCopperLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemCopperLeggingsResinTrim();

        @Nullable Resource<Model> itemCopperNautilusArmor();

        @Nullable Resource<Model> itemCopperNugget();

        @Nullable Resource<Model> itemCopperPickaxe();

        @Nullable Resource<Model> itemCopperShovel();

        @Nullable Resource<Model> itemCopperSpear();

        @Nullable Resource<Model> itemCopperSpearInHand();

        @Nullable Resource<Model> itemCopperSword();

        @Nullable Resource<Model> itemCopperTorch();

        @Nullable Resource<Model> itemCornflower();

        @Nullable Resource<Model> itemCowSpawnEgg();

        @Nullable Resource<Model> itemCreakingSpawnEgg();

        @Nullable Resource<Model> itemCreeperBannerPattern();

        @Nullable Resource<Model> itemCreeperSpawnEgg();

        @Nullable Resource<Model> itemCrimsonDoor();

        @Nullable Resource<Model> itemCrimsonFungus();

        @Nullable Resource<Model> itemCrimsonHangingSign();

        @Nullable Resource<Model> itemCrimsonRoots();

        @Nullable Resource<Model> itemCrimsonSign();

        @Nullable Resource<Model> itemCrossbow();

        @Nullable Resource<Model> itemCrossbowArrow();

        @Nullable Resource<Model> itemCrossbowFirework();

        @Nullable Resource<Model> itemCrossbowPulling0();

        @Nullable Resource<Model> itemCrossbowPulling1();

        @Nullable Resource<Model> itemCrossbowPulling2();

        @Nullable Resource<Model> itemCyanBundle();

        @Nullable Resource<Model> itemCyanBundleOpenBack();

        @Nullable Resource<Model> itemCyanBundleOpenFront();

        @Nullable Resource<Model> itemCyanCandle();

        @Nullable Resource<Model> itemCyanCushion();

        @Nullable Resource<Model> itemCyanDye();

        @Nullable Resource<Model> itemCyanHarness();

        @Nullable Resource<Model> itemCyanShulkerBox();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDangerPotterySherd();

        @Nullable Resource<Model> itemDarkOakBoat();

        @Nullable Resource<Model> itemDarkOakChestBoat();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakHangingSign();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSign();

        @Nullable Resource<Model> itemDeadBrainCoral();

        @Nullable Resource<Model> itemDeadBrainCoralFan();

        @Nullable Resource<Model> itemDeadBubbleCoral();

        @Nullable Resource<Model> itemDeadBubbleCoralFan();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDeadFireCoral();

        @Nullable Resource<Model> itemDeadFireCoralFan();

        @Nullable Resource<Model> itemDeadHornCoral();

        @Nullable Resource<Model> itemDeadHornCoralFan();

        @Nullable Resource<Model> itemDeadTubeCoral();

        @Nullable Resource<Model> itemDeadTubeCoralFan();

        @Nullable Resource<Model> itemDebugStick();

        @Nullable Resource<Model> itemDecoratedPot();

        @Nullable Resource<Model> itemDesertPyramidMap();

        @Nullable Resource<Model> itemDesertVillageMap();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondBootsAmethystTrim();

        @Nullable Resource<Model> itemDiamondBootsCopperTrim();

        @Nullable Resource<Model> itemDiamondBootsDiamondTrim();

        @Nullable Resource<Model> itemDiamondBootsEmeraldTrim();

        @Nullable Resource<Model> itemDiamondBootsGoldTrim();

        @Nullable Resource<Model> itemDiamondBootsIronTrim();

        @Nullable Resource<Model> itemDiamondBootsLapisTrim();

        @Nullable Resource<Model> itemDiamondBootsNetheriteTrim();

        @Nullable Resource<Model> itemDiamondBootsQuartzTrim();

        @Nullable Resource<Model> itemDiamondBootsRedstoneTrim();

        @Nullable Resource<Model> itemDiamondBootsResinTrim();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondChestplateAmethystTrim();

        @Nullable Resource<Model> itemDiamondChestplateCopperTrim();

        @Nullable Resource<Model> itemDiamondChestplateDiamondTrim();

        @Nullable Resource<Model> itemDiamondChestplateEmeraldTrim();

        @Nullable Resource<Model> itemDiamondChestplateGoldTrim();

        @Nullable Resource<Model> itemDiamondChestplateIronTrim();

        @Nullable Resource<Model> itemDiamondChestplateLapisTrim();

        @Nullable Resource<Model> itemDiamondChestplateNetheriteTrim();

        @Nullable Resource<Model> itemDiamondChestplateQuartzTrim();

        @Nullable Resource<Model> itemDiamondChestplateRedstoneTrim();

        @Nullable Resource<Model> itemDiamondChestplateResinTrim();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHelmetAmethystTrim();

        @Nullable Resource<Model> itemDiamondHelmetCopperTrim();

        @Nullable Resource<Model> itemDiamondHelmetDiamondTrim();

        @Nullable Resource<Model> itemDiamondHelmetEmeraldTrim();

        @Nullable Resource<Model> itemDiamondHelmetGoldTrim();

        @Nullable Resource<Model> itemDiamondHelmetIronTrim();

        @Nullable Resource<Model> itemDiamondHelmetLapisTrim();

        @Nullable Resource<Model> itemDiamondHelmetNetheriteTrim();

        @Nullable Resource<Model> itemDiamondHelmetQuartzTrim();

        @Nullable Resource<Model> itemDiamondHelmetRedstoneTrim();

        @Nullable Resource<Model> itemDiamondHelmetResinTrim();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondLeggingsAmethystTrim();

        @Nullable Resource<Model> itemDiamondLeggingsCopperTrim();

        @Nullable Resource<Model> itemDiamondLeggingsDiamondTrim();

        @Nullable Resource<Model> itemDiamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemDiamondLeggingsGoldTrim();

        @Nullable Resource<Model> itemDiamondLeggingsIronTrim();

        @Nullable Resource<Model> itemDiamondLeggingsLapisTrim();

        @Nullable Resource<Model> itemDiamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemDiamondLeggingsQuartzTrim();

        @Nullable Resource<Model> itemDiamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemDiamondLeggingsResinTrim();

        @Nullable Resource<Model> itemDiamondNautilusArmor();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSpear();

        @Nullable Resource<Model> itemDiamondSpearInHand();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDiscFragment5();

        @Nullable Resource<Model> itemDolphinSpawnEgg();

        @Nullable Resource<Model> itemDonkeySpawnEgg();

        @Nullable Resource<Model> itemDragonBreath();

        @Nullable Resource<Model> itemDragonHead();

        @Nullable Resource<Model> itemDriedKelp();

        @Nullable Resource<Model> itemDrownedSpawnEgg();

        @Nullable Resource<Model> itemDuneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemEchoShard();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemElderGuardianSpawnEgg();

        @Nullable Resource<Model> itemElytra();

        @Nullable Resource<Model> itemElytraBroken();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemEnchantedGoldenApple();

        @Nullable Resource<Model> itemEndCrystal();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderDragonSpawnEgg();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemEndermanSpawnEgg();

        @Nullable Resource<Model> itemEndermiteSpawnEgg();

        @Nullable Resource<Model> itemEvokerSpawnEgg();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemExplorerPotterySherd();

        @Nullable Resource<Model> itemExposedCopperBars();

        @Nullable Resource<Model> itemExposedCopperChain();

        @Nullable Resource<Model> itemExposedCopperChest();

        @Nullable Resource<Model> itemExposedCopperDoor();

        @Nullable Resource<Model> itemExposedCopperLantern();

        @Nullable Resource<Model> itemEyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFieldMasonedBannerPattern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireCoral();

        @Nullable Resource<Model> itemFireCoralFan();

        @Nullable Resource<Model> itemFireflyBush();

        @Nullable Resource<Model> itemFireworkRocket();

        @Nullable Resource<Model> itemFireworkStar();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemFlowBannerPattern();

        @Nullable Resource<Model> itemFlowPotterySherd();

        @Nullable Resource<Model> itemFlowerBannerPattern();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFoxSpawnEgg();

        @Nullable Resource<Model> itemFriendPotterySherd();

        @Nullable Resource<Model> itemFrogSpawnEgg();

        @Nullable Resource<Model> itemFrogspawn();

        @Nullable Resource<Model> itemFrostbiteSpawnEgg();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGenerated();

        @Nullable Resource<Model> itemGhastSpawnEgg();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlisteringMelonSlice();

        @Nullable Resource<Model> itemGlobeBannerPattern();

        @Nullable Resource<Model> itemGlowBerries();

        @Nullable Resource<Model> itemGlowInkSac();

        @Nullable Resource<Model> itemGlowItemFrame();

        @Nullable Resource<Model> itemGlowLichen();

        @Nullable Resource<Model> itemGlowSquidSpawnEgg();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoatHorn();

        @Nullable Resource<Model> itemGoatSpawnEgg();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenBootsAmethystTrim();

        @Nullable Resource<Model> itemGoldenBootsCopperTrim();

        @Nullable Resource<Model> itemGoldenBootsDiamondTrim();

        @Nullable Resource<Model> itemGoldenBootsEmeraldTrim();

        @Nullable Resource<Model> itemGoldenBootsGoldTrim();

        @Nullable Resource<Model> itemGoldenBootsIronTrim();

        @Nullable Resource<Model> itemGoldenBootsLapisTrim();

        @Nullable Resource<Model> itemGoldenBootsNetheriteTrim();

        @Nullable Resource<Model> itemGoldenBootsQuartzTrim();

        @Nullable Resource<Model> itemGoldenBootsRedstoneTrim();

        @Nullable Resource<Model> itemGoldenBootsResinTrim();

        @Nullable Resource<Model> itemGoldenCarrot();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenChestplateAmethystTrim();

        @Nullable Resource<Model> itemGoldenChestplateCopperTrim();

        @Nullable Resource<Model> itemGoldenChestplateDiamondTrim();

        @Nullable Resource<Model> itemGoldenChestplateEmeraldTrim();

        @Nullable Resource<Model> itemGoldenChestplateGoldTrim();

        @Nullable Resource<Model> itemGoldenChestplateIronTrim();

        @Nullable Resource<Model> itemGoldenChestplateLapisTrim();

        @Nullable Resource<Model> itemGoldenChestplateNetheriteTrim();

        @Nullable Resource<Model> itemGoldenChestplateQuartzTrim();

        @Nullable Resource<Model> itemGoldenChestplateRedstoneTrim();

        @Nullable Resource<Model> itemGoldenChestplateResinTrim();

        @Nullable Resource<Model> itemGoldenDandelion();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHelmetAmethystTrim();

        @Nullable Resource<Model> itemGoldenHelmetCopperTrim();

        @Nullable Resource<Model> itemGoldenHelmetDiamondTrim();

        @Nullable Resource<Model> itemGoldenHelmetEmeraldTrim();

        @Nullable Resource<Model> itemGoldenHelmetGoldTrim();

        @Nullable Resource<Model> itemGoldenHelmetIronTrim();

        @Nullable Resource<Model> itemGoldenHelmetLapisTrim();

        @Nullable Resource<Model> itemGoldenHelmetNetheriteTrim();

        @Nullable Resource<Model> itemGoldenHelmetQuartzTrim();

        @Nullable Resource<Model> itemGoldenHelmetRedstoneTrim();

        @Nullable Resource<Model> itemGoldenHelmetResinTrim();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenLeggingsAmethystTrim();

        @Nullable Resource<Model> itemGoldenLeggingsCopperTrim();

        @Nullable Resource<Model> itemGoldenLeggingsDiamondTrim();

        @Nullable Resource<Model> itemGoldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemGoldenLeggingsGoldTrim();

        @Nullable Resource<Model> itemGoldenLeggingsIronTrim();

        @Nullable Resource<Model> itemGoldenLeggingsLapisTrim();

        @Nullable Resource<Model> itemGoldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemGoldenLeggingsQuartzTrim();

        @Nullable Resource<Model> itemGoldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemGoldenLeggingsResinTrim();

        @Nullable Resource<Model> itemGoldenNautilusArmor();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSpear();

        @Nullable Resource<Model> itemGoldenSpearInHand();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGrayBundle();

        @Nullable Resource<Model> itemGrayBundleOpenBack();

        @Nullable Resource<Model> itemGrayBundleOpenFront();

        @Nullable Resource<Model> itemGrayCandle();

        @Nullable Resource<Model> itemGrayCushion();

        @Nullable Resource<Model> itemGrayDye();

        @Nullable Resource<Model> itemGrayHarness();

        @Nullable Resource<Model> itemGrayShulkerBox();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGreenBundle();

        @Nullable Resource<Model> itemGreenBundleOpenBack();

        @Nullable Resource<Model> itemGreenBundleOpenFront();

        @Nullable Resource<Model> itemGreenCandle();

        @Nullable Resource<Model> itemGreenCushion();

        @Nullable Resource<Model> itemGreenDye();

        @Nullable Resource<Model> itemGreenHarness();

        @Nullable Resource<Model> itemGreenShulkerBox();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGuardianSpawnEgg();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemGusterBannerPattern();

        @Nullable Resource<Model> itemGusterPotterySherd();

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldMace();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHangingRoots();

        @Nullable Resource<Model> itemHappyGhastSpawnEgg();

        @Nullable Resource<Model> itemHeartOfTheSea();

        @Nullable Resource<Model> itemHeartPotterySherd();

        @Nullable Resource<Model> itemHeartbreakPotterySherd();

        @Nullable Resource<Model> itemHoglinSpawnEgg();

        @Nullable Resource<Model> itemHoneyBottle();

        @Nullable Resource<Model> itemHoneycomb();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHornCoral();

        @Nullable Resource<Model> itemHornCoralFan();

        @Nullable Resource<Model> itemHorseSpawnEgg();

        @Nullable Resource<Model> itemHostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemHowlPotterySherd();

        @Nullable Resource<Model> itemHuskSpawnEgg();

        @Nullable Resource<Model> itemIceBall();

        @Nullable Resource<Model> itemIceCrystal();

        @Nullable Resource<Model> itemIcicle();

        @Nullable Resource<Model> itemInkSac();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronBootsAmethystTrim();

        @Nullable Resource<Model> itemIronBootsCopperTrim();

        @Nullable Resource<Model> itemIronBootsDiamondTrim();

        @Nullable Resource<Model> itemIronBootsEmeraldTrim();

        @Nullable Resource<Model> itemIronBootsGoldTrim();

        @Nullable Resource<Model> itemIronBootsIronTrim();

        @Nullable Resource<Model> itemIronBootsLapisTrim();

        @Nullable Resource<Model> itemIronBootsNetheriteTrim();

        @Nullable Resource<Model> itemIronBootsQuartzTrim();

        @Nullable Resource<Model> itemIronBootsRedstoneTrim();

        @Nullable Resource<Model> itemIronBootsResinTrim();

        @Nullable Resource<Model> itemIronChain();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronChestplateAmethystTrim();

        @Nullable Resource<Model> itemIronChestplateCopperTrim();

        @Nullable Resource<Model> itemIronChestplateDiamondTrim();

        @Nullable Resource<Model> itemIronChestplateEmeraldTrim();

        @Nullable Resource<Model> itemIronChestplateGoldTrim();

        @Nullable Resource<Model> itemIronChestplateIronTrim();

        @Nullable Resource<Model> itemIronChestplateLapisTrim();

        @Nullable Resource<Model> itemIronChestplateNetheriteTrim();

        @Nullable Resource<Model> itemIronChestplateQuartzTrim();

        @Nullable Resource<Model> itemIronChestplateRedstoneTrim();

        @Nullable Resource<Model> itemIronChestplateResinTrim();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronGolemSpawnEgg();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHelmetAmethystTrim();

        @Nullable Resource<Model> itemIronHelmetCopperTrim();

        @Nullable Resource<Model> itemIronHelmetDiamondTrim();

        @Nullable Resource<Model> itemIronHelmetEmeraldTrim();

        @Nullable Resource<Model> itemIronHelmetGoldTrim();

        @Nullable Resource<Model> itemIronHelmetIronTrim();

        @Nullable Resource<Model> itemIronHelmetLapisTrim();

        @Nullable Resource<Model> itemIronHelmetNetheriteTrim();

        @Nullable Resource<Model> itemIronHelmetQuartzTrim();

        @Nullable Resource<Model> itemIronHelmetRedstoneTrim();

        @Nullable Resource<Model> itemIronHelmetResinTrim();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronLeggingsAmethystTrim();

        @Nullable Resource<Model> itemIronLeggingsCopperTrim();

        @Nullable Resource<Model> itemIronLeggingsDiamondTrim();

        @Nullable Resource<Model> itemIronLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemIronLeggingsGoldTrim();

        @Nullable Resource<Model> itemIronLeggingsIronTrim();

        @Nullable Resource<Model> itemIronLeggingsLapisTrim();

        @Nullable Resource<Model> itemIronLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemIronLeggingsQuartzTrim();

        @Nullable Resource<Model> itemIronLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemIronLeggingsResinTrim();

        @Nullable Resource<Model> itemIronNautilusArmor();

        @Nullable Resource<Model> itemIronNugget();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSpear();

        @Nullable Resource<Model> itemIronSpearInHand();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleChestBoat();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleHangingSign();

        @Nullable Resource<Model> itemJunglePyramidMap();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSign();

        @Nullable Resource<Model> itemKelp();

        @Nullable Resource<Model> itemKnowledgeBook();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLantern();

        @Nullable Resource<Model> itemLapisLazuli();

        @Nullable Resource<Model> itemLargeAmethystBud();

        @Nullable Resource<Model> itemLargeFern();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLeafLitter();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherBootsAmethystTrim();

        @Nullable Resource<Model> itemLeatherBootsCopperTrim();

        @Nullable Resource<Model> itemLeatherBootsDiamondTrim();

        @Nullable Resource<Model> itemLeatherBootsEmeraldTrim();

        @Nullable Resource<Model> itemLeatherBootsGoldTrim();

        @Nullable Resource<Model> itemLeatherBootsIronTrim();

        @Nullable Resource<Model> itemLeatherBootsLapisTrim();

        @Nullable Resource<Model> itemLeatherBootsNetheriteTrim();

        @Nullable Resource<Model> itemLeatherBootsQuartzTrim();

        @Nullable Resource<Model> itemLeatherBootsRedstoneTrim();

        @Nullable Resource<Model> itemLeatherBootsResinTrim();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherChestplateAmethystTrim();

        @Nullable Resource<Model> itemLeatherChestplateCopperTrim();

        @Nullable Resource<Model> itemLeatherChestplateDiamondTrim();

        @Nullable Resource<Model> itemLeatherChestplateEmeraldTrim();

        @Nullable Resource<Model> itemLeatherChestplateGoldTrim();

        @Nullable Resource<Model> itemLeatherChestplateIronTrim();

        @Nullable Resource<Model> itemLeatherChestplateLapisTrim();

        @Nullable Resource<Model> itemLeatherChestplateNetheriteTrim();

        @Nullable Resource<Model> itemLeatherChestplateQuartzTrim();

        @Nullable Resource<Model> itemLeatherChestplateRedstoneTrim();

        @Nullable Resource<Model> itemLeatherChestplateResinTrim();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherHelmetAmethystTrim();

        @Nullable Resource<Model> itemLeatherHelmetCopperTrim();

        @Nullable Resource<Model> itemLeatherHelmetDiamondTrim();

        @Nullable Resource<Model> itemLeatherHelmetEmeraldTrim();

        @Nullable Resource<Model> itemLeatherHelmetGoldTrim();

        @Nullable Resource<Model> itemLeatherHelmetIronTrim();

        @Nullable Resource<Model> itemLeatherHelmetLapisTrim();

        @Nullable Resource<Model> itemLeatherHelmetNetheriteTrim();

        @Nullable Resource<Model> itemLeatherHelmetQuartzTrim();

        @Nullable Resource<Model> itemLeatherHelmetRedstoneTrim();

        @Nullable Resource<Model> itemLeatherHelmetResinTrim();

        @Nullable Resource<Model> itemLeatherHorseArmor();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLeatherLeggingsAmethystTrim();

        @Nullable Resource<Model> itemLeatherLeggingsCopperTrim();

        @Nullable Resource<Model> itemLeatherLeggingsDiamondTrim();

        @Nullable Resource<Model> itemLeatherLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemLeatherLeggingsGoldTrim();

        @Nullable Resource<Model> itemLeatherLeggingsIronTrim();

        @Nullable Resource<Model> itemLeatherLeggingsLapisTrim();

        @Nullable Resource<Model> itemLeatherLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemLeatherLeggingsQuartzTrim();

        @Nullable Resource<Model> itemLeatherLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemLeatherLeggingsResinTrim();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLight00();

        @Nullable Resource<Model> itemLight01();

        @Nullable Resource<Model> itemLight02();

        @Nullable Resource<Model> itemLight03();

        @Nullable Resource<Model> itemLight04();

        @Nullable Resource<Model> itemLight05();

        @Nullable Resource<Model> itemLight06();

        @Nullable Resource<Model> itemLight07();

        @Nullable Resource<Model> itemLight08();

        @Nullable Resource<Model> itemLight09();

        @Nullable Resource<Model> itemLight10();

        @Nullable Resource<Model> itemLight11();

        @Nullable Resource<Model> itemLight12();

        @Nullable Resource<Model> itemLight13();

        @Nullable Resource<Model> itemLight14();

        @Nullable Resource<Model> itemLight15();

        @Nullable Resource<Model> itemLightBlueBundle();

        @Nullable Resource<Model> itemLightBlueBundleOpenBack();

        @Nullable Resource<Model> itemLightBlueBundleOpenFront();

        @Nullable Resource<Model> itemLightBlueCandle();

        @Nullable Resource<Model> itemLightBlueCushion();

        @Nullable Resource<Model> itemLightBlueDye();

        @Nullable Resource<Model> itemLightBlueHarness();

        @Nullable Resource<Model> itemLightBlueShulkerBox();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightGrayBundle();

        @Nullable Resource<Model> itemLightGrayBundleOpenBack();

        @Nullable Resource<Model> itemLightGrayBundleOpenFront();

        @Nullable Resource<Model> itemLightGrayCandle();

        @Nullable Resource<Model> itemLightGrayCushion();

        @Nullable Resource<Model> itemLightGrayDye();

        @Nullable Resource<Model> itemLightGrayHarness();

        @Nullable Resource<Model> itemLightGrayShulkerBox();

        @Nullable Resource<Model> itemLightGrayStainedGlassPane();

        @Nullable Resource<Model> itemLilac();

        @Nullable Resource<Model> itemLilyOfTheValley();

        @Nullable Resource<Model> itemLilyPad();

        @Nullable Resource<Model> itemLimeBundle();

        @Nullable Resource<Model> itemLimeBundleOpenBack();

        @Nullable Resource<Model> itemLimeBundleOpenFront();

        @Nullable Resource<Model> itemLimeCandle();

        @Nullable Resource<Model> itemLimeCushion();

        @Nullable Resource<Model> itemLimeDye();

        @Nullable Resource<Model> itemLimeHarness();

        @Nullable Resource<Model> itemLimeShulkerBox();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLingeringPotion();

        @Nullable Resource<Model> itemLlamaSpawnEgg();

        @Nullable Resource<Model> itemMace();

        @Nullable Resource<Model> itemMagentaBundle();

        @Nullable Resource<Model> itemMagentaBundleOpenBack();

        @Nullable Resource<Model> itemMagentaBundleOpenFront();

        @Nullable Resource<Model> itemMagentaCandle();

        @Nullable Resource<Model> itemMagentaCushion();

        @Nullable Resource<Model> itemMagentaDye();

        @Nullable Resource<Model> itemMagentaHarness();

        @Nullable Resource<Model> itemMagentaShulkerBox();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMagmaCubeSpawnEgg();

        @Nullable Resource<Model> itemMangroveBoat();

        @Nullable Resource<Model> itemMangroveChestBoat();

        @Nullable Resource<Model> itemMangroveDoor();

        @Nullable Resource<Model> itemMangroveHangingSign();

        @Nullable Resource<Model> itemMangrovePropagule();

        @Nullable Resource<Model> itemMangroveSign();

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMediumAmethystBud();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMelonSlice();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMinerPotterySherd();

        @Nullable Resource<Model> itemMojangBannerPattern();

        @Nullable Resource<Model> itemMooshroomSpawnEgg();

        @Nullable Resource<Model> itemMournerPotterySherd();

        @Nullable Resource<Model> itemMuleSpawnEgg();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMusicDisc11();

        @Nullable Resource<Model> itemMusicDisc13();

        @Nullable Resource<Model> itemMusicDisc5();

        @Nullable Resource<Model> itemMusicDiscBlocks();

        @Nullable Resource<Model> itemMusicDiscBounce();

        @Nullable Resource<Model> itemMusicDiscCat();

        @Nullable Resource<Model> itemMusicDiscChirp();

        @Nullable Resource<Model> itemMusicDiscCreator();

        @Nullable Resource<Model> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Model> itemMusicDiscFar();

        @Nullable Resource<Model> itemMusicDiscFlurry();

        @Nullable Resource<Model> itemMusicDiscLavaChicken();

        @Nullable Resource<Model> itemMusicDiscMall();

        @Nullable Resource<Model> itemMusicDiscMellohi();

        @Nullable Resource<Model> itemMusicDiscOtherside();

        @Nullable Resource<Model> itemMusicDiscPigstep();

        @Nullable Resource<Model> itemMusicDiscPrecipice();

        @Nullable Resource<Model> itemMusicDiscRelic();

        @Nullable Resource<Model> itemMusicDiscStal();

        @Nullable Resource<Model> itemMusicDiscStrad();

        @Nullable Resource<Model> itemMusicDiscTears();

        @Nullable Resource<Model> itemMusicDiscWait();

        @Nullable Resource<Model> itemMusicDiscWard();

        @Nullable Resource<Model> itemMutton();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemNautilusShell();

        @Nullable Resource<Model> itemNautilusSpawnEgg();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherSprouts();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetheriteAxe();

        @Nullable Resource<Model> itemNetheriteBoots();

        @Nullable Resource<Model> itemNetheriteBootsAmethystTrim();

        @Nullable Resource<Model> itemNetheriteBootsCopperTrim();

        @Nullable Resource<Model> itemNetheriteBootsDiamondTrim();

        @Nullable Resource<Model> itemNetheriteBootsEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteBootsGoldTrim();

        @Nullable Resource<Model> itemNetheriteBootsIronTrim();

        @Nullable Resource<Model> itemNetheriteBootsLapisTrim();

        @Nullable Resource<Model> itemNetheriteBootsNetheriteTrim();

        @Nullable Resource<Model> itemNetheriteBootsQuartzTrim();

        @Nullable Resource<Model> itemNetheriteBootsRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteBootsResinTrim();

        @Nullable Resource<Model> itemNetheriteChestplate();

        @Nullable Resource<Model> itemNetheriteChestplateAmethystTrim();

        @Nullable Resource<Model> itemNetheriteChestplateCopperTrim();

        @Nullable Resource<Model> itemNetheriteChestplateDiamondTrim();

        @Nullable Resource<Model> itemNetheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteChestplateGoldTrim();

        @Nullable Resource<Model> itemNetheriteChestplateIronTrim();

        @Nullable Resource<Model> itemNetheriteChestplateLapisTrim();

        @Nullable Resource<Model> itemNetheriteChestplateNetheriteTrim();

        @Nullable Resource<Model> itemNetheriteChestplateQuartzTrim();

        @Nullable Resource<Model> itemNetheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteChestplateResinTrim();

        @Nullable Resource<Model> itemNetheriteHelmet();

        @Nullable Resource<Model> itemNetheriteHelmetAmethystTrim();

        @Nullable Resource<Model> itemNetheriteHelmetCopperTrim();

        @Nullable Resource<Model> itemNetheriteHelmetDiamondTrim();

        @Nullable Resource<Model> itemNetheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteHelmetGoldTrim();

        @Nullable Resource<Model> itemNetheriteHelmetIronTrim();

        @Nullable Resource<Model> itemNetheriteHelmetLapisTrim();

        @Nullable Resource<Model> itemNetheriteHelmetNetheriteTrim();

        @Nullable Resource<Model> itemNetheriteHelmetQuartzTrim();

        @Nullable Resource<Model> itemNetheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteHelmetResinTrim();

        @Nullable Resource<Model> itemNetheriteHoe();

        @Nullable Resource<Model> itemNetheriteHorseArmor();

        @Nullable Resource<Model> itemNetheriteIngot();

        @Nullable Resource<Model> itemNetheriteLeggings();

        @Nullable Resource<Model> itemNetheriteLeggingsAmethystTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsCopperTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsDiamondTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsGoldTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsIronTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsLapisTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsResinTrim();

        @Nullable Resource<Model> itemNetheriteNautilusArmor();

        @Nullable Resource<Model> itemNetheritePickaxe();

        @Nullable Resource<Model> itemNetheriteScrap();

        @Nullable Resource<Model> itemNetheriteShovel();

        @Nullable Resource<Model> itemNetheriteSpear();

        @Nullable Resource<Model> itemNetheriteSpearInHand();

        @Nullable Resource<Model> itemNetheriteSword();

        @Nullable Resource<Model> itemNetheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakChestBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakHangingSign();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSign();

        @Nullable Resource<Model> itemOceanMonumentMap();

        @Nullable Resource<Model> itemOcelotSpawnEgg();

        @Nullable Resource<Model> itemOminousBottle();

        @Nullable Resource<Model> itemOminousTrialKey();

        @Nullable Resource<Model> itemOpenEyeblossom();

        @Nullable Resource<Model> itemOrangeBundle();

        @Nullable Resource<Model> itemOrangeBundleOpenBack();

        @Nullable Resource<Model> itemOrangeBundleOpenFront();

        @Nullable Resource<Model> itemOrangeCandle();

        @Nullable Resource<Model> itemOrangeCushion();

        @Nullable Resource<Model> itemOrangeDye();

        @Nullable Resource<Model> itemOrangeHarness();

        @Nullable Resource<Model> itemOrangeShulkerBox();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemOxidizedCopperBars();

        @Nullable Resource<Model> itemOxidizedCopperChain();

        @Nullable Resource<Model> itemOxidizedCopperChest();

        @Nullable Resource<Model> itemOxidizedCopperDoor();

        @Nullable Resource<Model> itemOxidizedCopperLantern();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaleHangingMoss();

        @Nullable Resource<Model> itemPaleOakBoat();

        @Nullable Resource<Model> itemPaleOakChestBoat();

        @Nullable Resource<Model> itemPaleOakDoor();

        @Nullable Resource<Model> itemPaleOakHangingSign();

        @Nullable Resource<Model> itemPaleOakSapling();

        @Nullable Resource<Model> itemPaleOakSign();

        @Nullable Resource<Model> itemPandaSpawnEgg();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemParchedSpawnEgg();

        @Nullable Resource<Model> itemParrotSpawnEgg();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPhantomMembrane();

        @Nullable Resource<Model> itemPhantomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemPiglinBannerPattern();

        @Nullable Resource<Model> itemPiglinBruteSpawnEgg();

        @Nullable Resource<Model> itemPiglinSpawnEgg();

        @Nullable Resource<Model> itemPillagerSpawnEgg();

        @Nullable Resource<Model> itemPinkBundle();

        @Nullable Resource<Model> itemPinkBundleOpenBack();

        @Nullable Resource<Model> itemPinkBundleOpenFront();

        @Nullable Resource<Model> itemPinkCandle();

        @Nullable Resource<Model> itemPinkCushion();

        @Nullable Resource<Model> itemPinkDye();

        @Nullable Resource<Model> itemPinkHarness();

        @Nullable Resource<Model> itemPinkPetals();

        @Nullable Resource<Model> itemPinkShulkerBox();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPitcherPlant();

        @Nullable Resource<Model> itemPitcherPod();

        @Nullable Resource<Model> itemPlainsVillageMap();

        @Nullable Resource<Model> itemPlentyPotterySherd();

        @Nullable Resource<Model> itemPointedDripstone();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPolarBearSpawnEgg();

        @Nullable Resource<Model> itemPoplarBoat();

        @Nullable Resource<Model> itemPoplarChestBoat();

        @Nullable Resource<Model> itemPoplarDoor();

        @Nullable Resource<Model> itemPoplarHangingSign();

        @Nullable Resource<Model> itemPoplarSapling();

        @Nullable Resource<Model> itemPoplarSign();

        @Nullable Resource<Model> itemPoppedChorusFruit();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPotion();

        @Nullable Resource<Model> itemPowderSnowBucket();

        @Nullable Resource<Model> itemPoweredRail();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPrizePotterySherd();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPufferfishBucket();

        @Nullable Resource<Model> itemPufferfishSpawnEgg();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleBundle();

        @Nullable Resource<Model> itemPurpleBundleOpenBack();

        @Nullable Resource<Model> itemPurpleBundleOpenFront();

        @Nullable Resource<Model> itemPurpleCandle();

        @Nullable Resource<Model> itemPurpleCushion();

        @Nullable Resource<Model> itemPurpleDye();

        @Nullable Resource<Model> itemPurpleHarness();

        @Nullable Resource<Model> itemPurpleShulkerBox();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitSpawnEgg();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRaiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemRavagerSpawnEgg();

        @Nullable Resource<Model> itemRawCopper();

        @Nullable Resource<Model> itemRawGold();

        @Nullable Resource<Model> itemRawIron();

        @Nullable Resource<Model> itemRecoveryCompass00();

        @Nullable Resource<Model> itemRecoveryCompass01();

        @Nullable Resource<Model> itemRecoveryCompass02();

        @Nullable Resource<Model> itemRecoveryCompass03();

        @Nullable Resource<Model> itemRecoveryCompass04();

        @Nullable Resource<Model> itemRecoveryCompass05();

        @Nullable Resource<Model> itemRecoveryCompass06();

        @Nullable Resource<Model> itemRecoveryCompass07();

        @Nullable Resource<Model> itemRecoveryCompass08();

        @Nullable Resource<Model> itemRecoveryCompass09();

        @Nullable Resource<Model> itemRecoveryCompass10();

        @Nullable Resource<Model> itemRecoveryCompass11();

        @Nullable Resource<Model> itemRecoveryCompass12();

        @Nullable Resource<Model> itemRecoveryCompass13();

        @Nullable Resource<Model> itemRecoveryCompass14();

        @Nullable Resource<Model> itemRecoveryCompass15();

        @Nullable Resource<Model> itemRecoveryCompass16();

        @Nullable Resource<Model> itemRecoveryCompass17();

        @Nullable Resource<Model> itemRecoveryCompass18();

        @Nullable Resource<Model> itemRecoveryCompass19();

        @Nullable Resource<Model> itemRecoveryCompass20();

        @Nullable Resource<Model> itemRecoveryCompass21();

        @Nullable Resource<Model> itemRecoveryCompass22();

        @Nullable Resource<Model> itemRecoveryCompass23();

        @Nullable Resource<Model> itemRecoveryCompass24();

        @Nullable Resource<Model> itemRecoveryCompass25();

        @Nullable Resource<Model> itemRecoveryCompass26();

        @Nullable Resource<Model> itemRecoveryCompass27();

        @Nullable Resource<Model> itemRecoveryCompass28();

        @Nullable Resource<Model> itemRecoveryCompass29();

        @Nullable Resource<Model> itemRecoveryCompass30();

        @Nullable Resource<Model> itemRecoveryCompass31();

        @Nullable Resource<Model> itemRedBundle();

        @Nullable Resource<Model> itemRedBundleOpenBack();

        @Nullable Resource<Model> itemRedBundleOpenFront();

        @Nullable Resource<Model> itemRedCandle();

        @Nullable Resource<Model> itemRedCushion();

        @Nullable Resource<Model> itemRedDye();

        @Nullable Resource<Model> itemRedHarness();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedShrub();

        @Nullable Resource<Model> itemRedShulkerBox();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemResinBrick();

        @Nullable Resource<Model> itemResinClump();

        @Nullable Resource<Model> itemRibArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemRoseBush();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSalmonBucket();

        @Nullable Resource<Model> itemSalmonSpawnEgg();

        @Nullable Resource<Model> itemSavannaVillageMap();

        @Nullable Resource<Model> itemScrapePotterySherd();

        @Nullable Resource<Model> itemSculkVein();

        @Nullable Resource<Model> itemSeaPickle();

        @Nullable Resource<Model> itemSeagrass();

        @Nullable Resource<Model> itemSentryArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemShaperArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSheafPotterySherd();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemSheepSpawnEgg();

        @Nullable Resource<Model> itemShelterPotterySherd();

        @Nullable Resource<Model> itemShield();

        @Nullable Resource<Model> itemShieldBlocking();

        @Nullable Resource<Model> itemShortDryGrass();

        @Nullable Resource<Model> itemShortGrass();

        @Nullable Resource<Model> itemShulkerBox();

        @Nullable Resource<Model> itemShulkerShell();

        @Nullable Resource<Model> itemShulkerSpawnEgg();

        @Nullable Resource<Model> itemSilenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSilverfishSpawnEgg();

        @Nullable Resource<Model> itemSkeletonHorseSpawnEgg();

        @Nullable Resource<Model> itemSkeletonSpawnEgg();

        @Nullable Resource<Model> itemSkullBannerPattern();

        @Nullable Resource<Model> itemSkullPotterySherd();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSlimeSpawnEgg();

        @Nullable Resource<Model> itemSmallAmethystBud();

        @Nullable Resource<Model> itemSmallDripleaf();

        @Nullable Resource<Model> itemSnifferEgg();

        @Nullable Resource<Model> itemSnifferSpawnEgg();

        @Nullable Resource<Model> itemSnortPotterySherd();

        @Nullable Resource<Model> itemSnoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSnowGolemSpawnEgg();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSnowyVillageMap();

        @Nullable Resource<Model> itemSoulCampfire();

        @Nullable Resource<Model> itemSoulLantern();

        @Nullable Resource<Model> itemSoulTorch();

        @Nullable Resource<Model> itemSpearInHand();

        @Nullable Resource<Model> itemSpectralArrow();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSpiderSpawnEgg();

        @Nullable Resource<Model> itemSpireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSplashPotion();

        @Nullable Resource<Model> itemSpruceBoat();

        @Nullable Resource<Model> itemSpruceChestBoat();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceHangingSign();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSign();

        @Nullable Resource<Model> itemSpyglass();

        @Nullable Resource<Model> itemSpyglassInHand();

        @Nullable Resource<Model> itemSquidSpawnEgg();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSpear();

        @Nullable Resource<Model> itemStoneSpearInHand();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStraySpawnEgg();

        @Nullable Resource<Model> itemStriderSpawnEgg();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStructureVoid();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSugarCane();

        @Nullable Resource<Model> itemSulfurCubeBucket();

        @Nullable Resource<Model> itemSulfurCubeSpawnEgg();

        @Nullable Resource<Model> itemSulfurSpike();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSuspiciousStew();

        @Nullable Resource<Model> itemSwampHutMap();

        @Nullable Resource<Model> itemSweetBerries();

        @Nullable Resource<Model> itemTadpoleBucket();

        @Nullable Resource<Model> itemTadpoleSpawnEgg();

        @Nullable Resource<Model> itemTaigaVillageMap();

        @Nullable Resource<Model> itemTallDryGrass();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTemplateBanner();

        @Nullable Resource<Model> itemTemplateBundleOpenBack();

        @Nullable Resource<Model> itemTemplateBundleOpenFront();

        @Nullable Resource<Model> itemTemplateChest();

        @Nullable Resource<Model> itemTemplateCopperGolemStatue();

        @Nullable Resource<Model> itemTemplateMusicDisc();

        @Nullable Resource<Model> itemTemplateShulkerBox();

        @Nullable Resource<Model> itemTemplateSkull();

        @Nullable Resource<Model> itemTideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTootingGoatHorn();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTorchflower();

        @Nullable Resource<Model> itemTorchflowerSeeds();

        @Nullable Resource<Model> itemTotemOfUndying();

        @Nullable Resource<Model> itemTraderLlamaSpawnEgg();

        @Nullable Resource<Model> itemTrappedChest();

        @Nullable Resource<Model> itemTrialKey();

        @Nullable Resource<Model> itemTrident();

        @Nullable Resource<Model> itemTridentInHand();

        @Nullable Resource<Model> itemTridentThrowing();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemTropicalFish();

        @Nullable Resource<Model> itemTropicalFishBucket();

        @Nullable Resource<Model> itemTropicalFishSpawnEgg();

        @Nullable Resource<Model> itemTubeCoral();

        @Nullable Resource<Model> itemTubeCoralFan();

        @Nullable Resource<Model> itemTurtleEgg();

        @Nullable Resource<Model> itemTurtleHelmet();

        @Nullable Resource<Model> itemTurtleHelmetAmethystTrim();

        @Nullable Resource<Model> itemTurtleHelmetCopperTrim();

        @Nullable Resource<Model> itemTurtleHelmetDiamondTrim();

        @Nullable Resource<Model> itemTurtleHelmetEmeraldTrim();

        @Nullable Resource<Model> itemTurtleHelmetGoldTrim();

        @Nullable Resource<Model> itemTurtleHelmetIronTrim();

        @Nullable Resource<Model> itemTurtleHelmetLapisTrim();

        @Nullable Resource<Model> itemTurtleHelmetNetheriteTrim();

        @Nullable Resource<Model> itemTurtleHelmetQuartzTrim();

        @Nullable Resource<Model> itemTurtleHelmetRedstoneTrim();

        @Nullable Resource<Model> itemTurtleHelmetResinTrim();

        @Nullable Resource<Model> itemTurtleScute();

        @Nullable Resource<Model> itemTurtleSpawnEgg();

        @Nullable Resource<Model> itemTwistingVines();

        @Nullable Resource<Model> itemVexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemVexSpawnEgg();

        @Nullable Resource<Model> itemVillagerSpawnEgg();

        @Nullable Resource<Model> itemVindicatorSpawnEgg();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWanderingTraderSpawnEgg();

        @Nullable Resource<Model> itemWardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWardenSpawnEgg();

        @Nullable Resource<Model> itemWarmOceanRuinsMap();

        @Nullable Resource<Model> itemWarpedDoor();

        @Nullable Resource<Model> itemWarpedFungus();

        @Nullable Resource<Model> itemWarpedFungusOnAStick();

        @Nullable Resource<Model> itemWarpedHangingSign();

        @Nullable Resource<Model> itemWarpedRoots();

        @Nullable Resource<Model> itemWarpedSign();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWeatheredCopperBars();

        @Nullable Resource<Model> itemWeatheredCopperChain();

        @Nullable Resource<Model> itemWeatheredCopperChest();

        @Nullable Resource<Model> itemWeatheredCopperDoor();

        @Nullable Resource<Model> itemWeatheredCopperLantern();

        @Nullable Resource<Model> itemWeepingVines();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteBundle();

        @Nullable Resource<Model> itemWhiteBundleOpenBack();

        @Nullable Resource<Model> itemWhiteBundleOpenFront();

        @Nullable Resource<Model> itemWhiteCandle();

        @Nullable Resource<Model> itemWhiteCushion();

        @Nullable Resource<Model> itemWhiteDye();

        @Nullable Resource<Model> itemWhiteHarness();

        @Nullable Resource<Model> itemWhiteShulkerBox();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWildflowers();

        @Nullable Resource<Model> itemWindCharge();

        @Nullable Resource<Model> itemWitchSpawnEgg();

        @Nullable Resource<Model> itemWitherRose();

        @Nullable Resource<Model> itemWitherSkeletonSpawnEgg();

        @Nullable Resource<Model> itemWitherSpawnEgg();

        @Nullable Resource<Model> itemWolfArmor();

        @Nullable Resource<Model> itemWolfArmorDyed();

        @Nullable Resource<Model> itemWolfSpawnEgg();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSpear();

        @Nullable Resource<Model> itemWoodenSpearInHand();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWoodlandMansionMap();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowBundle();

        @Nullable Resource<Model> itemYellowBundleOpenBack();

        @Nullable Resource<Model> itemYellowBundleOpenFront();

        @Nullable Resource<Model> itemYellowCandle();

        @Nullable Resource<Model> itemYellowCushion();

        @Nullable Resource<Model> itemYellowDye();

        @Nullable Resource<Model> itemYellowHarness();

        @Nullable Resource<Model> itemYellowShulkerBox();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemZoglinSpawnEgg();

        @Nullable Resource<Model> itemZombieHorseSpawnEgg();

        @Nullable Resource<Model> itemZombieNautilusSpawnEgg();

        @Nullable Resource<Model> itemZombieSpawnEgg();

        @Nullable Resource<Model> itemZombieVillagerSpawnEgg();

        @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft2630Platform.BlockTags {

        @NotNull Feature.Tag faceOccludingIceBlocks();

        @NotNull Feature.Tag iceCaveOreReplaceables();

        @NotNull Feature.Tag iceCrevasseReplaceables();

        @NotNull Feature.Tag jukeboxContainers();

        @NotNull Feature.Tag largeIcicleReplaceable();

        @NotNull Feature.Tag meltsIcicleAbove();

        @NotNull Feature.Tag pathfindingAvoidInAir();

        @NotNull Feature.Tag pathfindingDamageCautious();

        @NotNull Feature.Tag pathfindingDamaging();

        @NotNull Feature.Tag pathfindingDropDown();

        @NotNull Feature.Tag pathfindingLeaves();

        @NotNull Feature.Tag pathfindingOpen();

        @NotNull Feature.Tag pathfindingPowderSnow();

        @NotNull Feature.Tag pathfindingRails();

        @NotNull Feature.Tag pathfindingSticky();

        @NotNull Feature.Tag triggersAmbientIceBlockSounds();

        @NotNull Feature.Tag triggersAmbientIceCrystalSounds();

        @NotNull Feature.Tag wallSideShapeOverride();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft2630Platform.ItemTags {

        @NotNull Feature.Tag frostbitePreferredWeapons();

        @NotNull Feature.Tag jukeboxContainers();

        @NotNull Feature.Tag knocksBackPlayersEvenWithZeroDamage();

        @NotNull Feature.Tag sheepWoolDyes();

        @NotNull Feature.Tag sulfurCubeArchetypeCold();

    }

    @ApiStatus.NonExtendable
    interface FluidTags extends Minecraft2630Platform.FluidTags {

        @NotNull Feature.Tag swimmable();

    }

    @ApiStatus.NonExtendable
    interface EntityTags {

        @NotNull Feature.Tag acceptsIronGolemGift();

        @NotNull Feature.Tag aquatic();

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag arthropod();

        @NotNull Feature.Tag axolotlAlwaysHostiles();

        @NotNull Feature.Tag axolotlHuntTargets();

        @NotNull Feature.Tag beehiveInhabitors();

        @NotNull Feature.Tag boat();

        @NotNull Feature.Tag burnInDaylight();

        @NotNull Feature.Tag canBreatheUnderWater();

        @NotNull Feature.Tag canEquipHarness();

        @NotNull Feature.Tag canEquipSaddle();

        @NotNull Feature.Tag canFloatWhileRidden();

        @NotNull Feature.Tag canTurnInBoats();

        @NotNull Feature.Tag canWearHorseArmor();

        @NotNull Feature.Tag canWearNautilusArmor();

        @NotNull Feature.Tag candidateForIronGolemGift();

        @NotNull Feature.Tag cannotBeAgeLocked();

        @NotNull Feature.Tag cannotBeDismountedByItemUsage();

        @NotNull Feature.Tag cannotBePushedOntoBoats();

        @NotNull Feature.Tag deflectsProjectiles();

        @NotNull Feature.Tag dismountsUnderwater();

        @NotNull Feature.Tag doesNotBreakBrittleIce();

        @NotNull Feature.Tag fallDamageImmune();

        @NotNull Feature.Tag followableFriendlyMobs();

        @NotNull Feature.Tag freezeHurtsExtraTypes();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag illager();

        @NotNull Feature.Tag illagerFriends();

        @NotNull Feature.Tag immuneToFreezing();

        @NotNull Feature.Tag immuneToInfested();

        @NotNull Feature.Tag immuneToOozing();

        @NotNull Feature.Tag immuneToPoison();

        @NotNull Feature.Tag immuneToRegeneration();

        @NotNull Feature.Tag immuneToWeakness();

        @NotNull Feature.Tag immuneToWither();

        @NotNull Feature.Tag impactProjectiles();

        @NotNull Feature.Tag invertedHealingAndHarm();

        @NotNull Feature.Tag nautilusHostiles();

        @NotNull Feature.Tag noAngerFromWindCharge();

        @NotNull Feature.Tag nonControllingRider();

        @NotNull Feature.Tag notAffectedByGeysers();

        @NotNull Feature.Tag notScaryForPufferfish();

        @NotNull Feature.Tag powderSnowWalkableMobs();

        @NotNull Feature.Tag raiders();

        @NotNull Feature.Tag redirectableProjectile();

        @NotNull Feature.Tag sensitiveToBaneOfArthropods();

        @NotNull Feature.Tag sensitiveToImpaling();

        @NotNull Feature.Tag sensitiveToSmite();

        @NotNull Feature.Tag skeletons();

        @NotNull Feature.Tag undead();

        @NotNull Feature.Tag witherFriends();

        @NotNull Feature.Tag zombies();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags extends Minecraft2630Platform.BiomeTags {

        @NotNull Feature.Tag generatedInBelowZeroRetrogen();

        @NotNull Feature.Tag isCave();

        @NotNull Feature.Tag spawnsColdVariantsUnderground();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @Nullable Color aquaText();

        @Nullable Color blackDye();

        @Nullable Color blackFirework();

        @Nullable Color blackText();

        @Nullable Color blueDye();

        @Nullable Color blueFirework();

        @Nullable Color blueText();

        @Nullable Color brownDye();

        @Nullable Color brownFirework();

        @Nullable Color clayMap();

        @Nullable Color colorBlackMap();

        @Nullable Color colorBlueMap();

        @Nullable Color colorBrownMap();

        @Nullable Color colorCyanMap();

        @Nullable Color colorGrayMap();

        @Nullable Color colorGreenMap();

        @Nullable Color colorLightBlueMap();

        @Nullable Color colorLightGrayMap();

        @Nullable Color colorLightGreenMap();

        @Nullable Color colorMagentaMap();

        @Nullable Color colorOrangeMap();

        @Nullable Color colorPinkMap();

        @Nullable Color colorPurpleMap();

        @Nullable Color colorRedMap();

        @Nullable Color colorYellowMap();

        @Nullable Color crimsonHyphaeMap();

        @Nullable Color crimsonNyliumMap();

        @Nullable Color crimsonStemMap();

        @Nullable Color cyanDye();

        @Nullable Color cyanFirework();

        @Nullable Color darkAquaText();

        @Nullable Color darkBlueText();

        @Nullable Color darkGrayText();

        @Nullable Color darkGreenText();

        @Nullable Color darkPurpleText();

        @Nullable Color darkRedText();

        @Nullable Color deepslateMap();

        @Nullable Color diamondMap();

        @Nullable Color dirtMap();

        @Nullable Color emeraldMap();

        @Nullable Color fireMap();

        @Nullable Color glowLichenMap();

        @Nullable Color goldMap();

        @Nullable Color goldText();

        @Nullable Color grassMap();

        @Nullable Color grayDye();

        @Nullable Color grayFirework();

        @Nullable Color grayText();

        @Nullable Color greenDye();

        @Nullable Color greenFirework();

        @Nullable Color greenText();

        @Nullable Color iceMap();

        @Nullable Color lapisMap();

        @Nullable Color lightBlueDye();

        @Nullable Color lightBlueFirework();

        @Nullable Color lightGrayDye();

        @Nullable Color lightGrayFirework();

        @Nullable Color lightPurpleText();

        @Nullable Color limeDye();

        @Nullable Color limeFirework();

        @Nullable Color magentaDye();

        @Nullable Color magentaFirework();

        @Nullable Color metalMap();

        @Nullable Color netherMap();

        @Nullable Color orangeDye();

        @Nullable Color orangeFirework();

        @Nullable Color pinkDye();

        @Nullable Color pinkFirework();

        @Nullable Color plantMap();

        @Nullable Color podzolMap();

        @Nullable Color purpleDye();

        @Nullable Color purpleFirework();

        @Nullable Color quartzMap();

        @Nullable Color rawIronMap();

        @Nullable Color redDye();

        @Nullable Color redFirework();

        @Nullable Color redText();

        @Nullable Color sandMap();

        @Nullable Color snowMap();

        @Nullable Color stoneMap();

        @Nullable Color terracottaBlackMap();

        @Nullable Color terracottaBlueMap();

        @Nullable Color terracottaBrownMap();

        @Nullable Color terracottaCyanMap();

        @Nullable Color terracottaGrayMap();

        @Nullable Color terracottaGreenMap();

        @Nullable Color terracottaLightBlueMap();

        @Nullable Color terracottaLightGrayMap();

        @Nullable Color terracottaLightGreenMap();

        @Nullable Color terracottaMagentaMap();

        @Nullable Color terracottaOrangeMap();

        @Nullable Color terracottaPinkMap();

        @Nullable Color terracottaPurpleMap();

        @Nullable Color terracottaRedMap();

        @Nullable Color terracottaWhiteMap();

        @Nullable Color terracottaYellowMap();

        @Nullable Color warpedHyphaeMap();

        @Nullable Color warpedNyliumMap();

        @Nullable Color warpedStemMap();

        @Nullable Color warpedWartBlockMap();

        @Nullable Color waterMap();

        @Nullable Color whiteDye();

        @Nullable Color whiteFirework();

        @Nullable Color whiteText();

        @Nullable Color woodMap();

        @Nullable Color woolMap();

        @Nullable Color yellowDye();

        @Nullable Color yellowFirework();

        @Nullable Color yellowText();

    }

}
