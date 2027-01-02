package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1150Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1140Platform.Biomes biomes();

    @NotNull Minecraft1140Platform.Decorations decorations();

    @NotNull Minecraft1140Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft1140Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft1130Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1140Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1144Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1140Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> beeNest();

        @NotNull Feature.Identity<BlockBase> beehive();

        @NotNull Feature.Identity<BlockBase> honeyBlock();

        @NotNull Feature.Identity<BlockBase> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1140Platform.Items {

        @NotNull Feature.Identity<ItemBase> beeNest();

        @NotNull Feature.Identity<ItemBase> beeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beehive();

        @NotNull Feature.Identity<ItemBase> honeyBlock();

        @NotNull Feature.Identity<ItemBase> honeyBottle();

        @NotNull Feature.Identity<ItemBase> honeycomb();

        @NotNull Feature.Identity<ItemBase> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1140Platform.Entities {

        @NotNull Feature.Identity<EntityBase> bee();

    }

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Feature.Identity<SoundBase> ambientCave();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterEnter();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterExit();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoop();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditions();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsRare();

        @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsUltraRare();

        @NotNull Feature.Identity<SoundBase> blockAnvilBreak();

        @NotNull Feature.Identity<SoundBase> blockAnvilDestroy();

        @NotNull Feature.Identity<SoundBase> blockAnvilFall();

        @NotNull Feature.Identity<SoundBase> blockAnvilHit();

        @NotNull Feature.Identity<SoundBase> blockAnvilLand();

        @NotNull Feature.Identity<SoundBase> blockAnvilPlace();

        @NotNull Feature.Identity<SoundBase> blockAnvilStep();

        @NotNull Feature.Identity<SoundBase> blockAnvilUse();

        @NotNull Feature.Identity<SoundBase> blockBambooBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooFall();

        @NotNull Feature.Identity<SoundBase> blockBambooHit();

        @NotNull Feature.Identity<SoundBase> blockBambooPlace();

        @NotNull Feature.Identity<SoundBase> blockBambooStep();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingBreak();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingHit();

        @NotNull Feature.Identity<SoundBase> blockBambooSaplingPlace();

        @NotNull Feature.Identity<SoundBase> blockBarrelClose();

        @NotNull Feature.Identity<SoundBase> blockBarrelOpen();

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

        @NotNull Feature.Identity<SoundBase> blockBlastfurnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside();

        @NotNull Feature.Identity<SoundBase> blockCampfireCrackle();

        @NotNull Feature.Identity<SoundBase> blockChestClose();

        @NotNull Feature.Identity<SoundBase> blockChestLocked();

        @NotNull Feature.Identity<SoundBase> blockChestOpen();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow();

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

        @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockFall();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockHit();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockStep();

        @NotNull Feature.Identity<SoundBase> blockCropBreak();

        @NotNull Feature.Identity<SoundBase> blockDispenserDispense();

        @NotNull Feature.Identity<SoundBase> blockDispenserFail();

        @NotNull Feature.Identity<SoundBase> blockDispenserLaunch();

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

        @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle();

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

        @NotNull Feature.Identity<SoundBase> blockLavaAmbient();

        @NotNull Feature.Identity<SoundBase> blockLavaExtinguish();

        @NotNull Feature.Identity<SoundBase> blockLavaPop();

        @NotNull Feature.Identity<SoundBase> blockLeverClick();

        @NotNull Feature.Identity<SoundBase> blockLilyPadPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalBreak();

        @NotNull Feature.Identity<SoundBase> blockMetalFall();

        @NotNull Feature.Identity<SoundBase> blockMetalHit();

        @NotNull Feature.Identity<SoundBase> blockMetalPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalStep();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockNetherWartBreak();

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

        @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockPling();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> blockPistonContract();

        @NotNull Feature.Identity<SoundBase> blockPistonExtend();

        @NotNull Feature.Identity<SoundBase> blockPortalAmbient();

        @NotNull Feature.Identity<SoundBase> blockPortalTravel();

        @NotNull Feature.Identity<SoundBase> blockPortalTrigger();

        @NotNull Feature.Identity<SoundBase> blockPumpkinCarve();

        @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout();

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

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep();

        @NotNull Feature.Identity<SoundBase> blockSmokerSmoke();

        @NotNull Feature.Identity<SoundBase> blockSnowBreak();

        @NotNull Feature.Identity<SoundBase> blockSnowFall();

        @NotNull Feature.Identity<SoundBase> blockSnowHit();

        @NotNull Feature.Identity<SoundBase> blockSnowPlace();

        @NotNull Feature.Identity<SoundBase> blockSnowStep();

        @NotNull Feature.Identity<SoundBase> blockStoneBreak();

        @NotNull Feature.Identity<SoundBase> blockStoneFall();

        @NotNull Feature.Identity<SoundBase> blockStoneHit();

        @NotNull Feature.Identity<SoundBase> blockStonePlace();

        @NotNull Feature.Identity<SoundBase> blockStoneStep();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace();

        @NotNull Feature.Identity<SoundBase> blockTripwireAttach();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOff();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOn();

        @NotNull Feature.Identity<SoundBase> blockTripwireDetach();

        @NotNull Feature.Identity<SoundBase> blockWaterAmbient();

        @NotNull Feature.Identity<SoundBase> blockWetGrassBreak();

        @NotNull Feature.Identity<SoundBase> blockWetGrassFall();

        @NotNull Feature.Identity<SoundBase> blockWetGrassHit();

        @NotNull Feature.Identity<SoundBase> blockWetGrassPlace();

        @NotNull Feature.Identity<SoundBase> blockWetGrassStep();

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

        @NotNull Feature.Identity<SoundBase> entityArmorStandBreak();

        @NotNull Feature.Identity<SoundBase> entityArmorStandFall();

        @NotNull Feature.Identity<SoundBase> entityArmorStandHit();

        @NotNull Feature.Identity<SoundBase> entityArmorStandPlace();

        @NotNull Feature.Identity<SoundBase> entityArrowHit();

        @NotNull Feature.Identity<SoundBase> entityArrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> entityArrowShoot();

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

        @NotNull Feature.Identity<SoundBase> entityDonkeyHurt();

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

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianAttack();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeath();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianFlop();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurt();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand();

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

        @NotNull Feature.Identity<SoundBase> entityMinecartRiding();

        @NotNull Feature.Identity<SoundBase> entityMooshroomConvert();

        @NotNull Feature.Identity<SoundBase> entityMooshroomEat();

        @NotNull Feature.Identity<SoundBase> entityMooshroomMilk();

        @NotNull Feature.Identity<SoundBase> entityMooshroomShear();

        @NotNull Feature.Identity<SoundBase> entityMooshroomSuspiciousMilk();

        @NotNull Feature.Identity<SoundBase> entityMuleAmbient();

        @NotNull Feature.Identity<SoundBase> entityMuleChest();

        @NotNull Feature.Identity<SoundBase> entityMuleDeath();

        @NotNull Feature.Identity<SoundBase> entityMuleHurt();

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

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom();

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

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWitch();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWither();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWitherSkeleton();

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

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtSweetBerryBush();

        @NotNull Feature.Identity<SoundBase> entityPlayerLevelup();

        @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall();

        @NotNull Feature.Identity<SoundBase> entityPlayerSplash();

        @NotNull Feature.Identity<SoundBase> entityPlayerSplashHighSpeed();

        @NotNull Feature.Identity<SoundBase> entityPlayerSwim();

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

        @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt();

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

        @NotNull Feature.Identity<SoundBase> entityZombiePigmanAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombiePigmanAngry();

        @NotNull Feature.Identity<SoundBase> entityZombiePigmanDeath();

        @NotNull Feature.Identity<SoundBase> entityZombiePigmanHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep();

        @NotNull Feature.Identity<SoundBase> eventRaidHorn();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> itemAxeStrip();

        @NotNull Feature.Identity<SoundBase> itemBookPageTurn();

        @NotNull Feature.Identity<SoundBase> itemBookPut();

        @NotNull Feature.Identity<SoundBase> itemBottleEmpty();

        @NotNull Feature.Identity<SoundBase> itemBottleFill();

        @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> itemBucketEmpty();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> itemBucketFill();

        @NotNull Feature.Identity<SoundBase> itemBucketFillFish();

        @NotNull Feature.Identity<SoundBase> itemBucketFillLava();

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

        @NotNull Feature.Identity<SoundBase> itemElytraFlying();

        @NotNull Feature.Identity<SoundBase> itemFirechargeUse();

        @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse();

        @NotNull Feature.Identity<SoundBase> itemHoeTill();

        @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink();

        @NotNull Feature.Identity<SoundBase> itemNetherWartPlant();

        @NotNull Feature.Identity<SoundBase> itemShieldBlock();

        @NotNull Feature.Identity<SoundBase> itemShieldBreak();

        @NotNull Feature.Identity<SoundBase> itemShovelFlatten();

        @NotNull Feature.Identity<SoundBase> itemSweetBerriesPickFromBush();

        @NotNull Feature.Identity<SoundBase> itemTotemUse();

        @NotNull Feature.Identity<SoundBase> itemTridentHit();

        @NotNull Feature.Identity<SoundBase> itemTridentHitGround();

        @NotNull Feature.Identity<SoundBase> itemTridentReturn();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide1();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide2();

        @NotNull Feature.Identity<SoundBase> itemTridentRiptide3();

        @NotNull Feature.Identity<SoundBase> itemTridentThrow();

        @NotNull Feature.Identity<SoundBase> itemTridentThunder();

        @NotNull Feature.Identity<SoundBase> musicCreative();

        @NotNull Feature.Identity<SoundBase> musicCredits();

        @NotNull Feature.Identity<SoundBase> musicDragon();

        @NotNull Feature.Identity<SoundBase> musicEnd();

        @NotNull Feature.Identity<SoundBase> musicGame();

        @NotNull Feature.Identity<SoundBase> musicMenu();

        @NotNull Feature.Identity<SoundBase> musicNether();

        @NotNull Feature.Identity<SoundBase> musicUnderWater();

        @NotNull Feature.Identity<SoundBase> musicDisc11();

        @NotNull Feature.Identity<SoundBase> musicDisc13();

        @NotNull Feature.Identity<SoundBase> musicDiscBlocks();

        @NotNull Feature.Identity<SoundBase> musicDiscCat();

        @NotNull Feature.Identity<SoundBase> musicDiscChirp();

        @NotNull Feature.Identity<SoundBase> musicDiscFar();

        @NotNull Feature.Identity<SoundBase> musicDiscMall();

        @NotNull Feature.Identity<SoundBase> musicDiscMellohi();

        @NotNull Feature.Identity<SoundBase> musicDiscStal();

        @NotNull Feature.Identity<SoundBase> musicDiscStrad();

        @NotNull Feature.Identity<SoundBase> musicDiscWait();

        @NotNull Feature.Identity<SoundBase> musicDiscWard();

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
    interface Particles extends Minecraft1140Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> drippingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingNectar();

        @NotNull Feature.Identity<ParticleBase> landingHoney();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft1140Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksBeeNest();

        @NotNull Feature.Identity<LootBase> blocksBeehive();

        @NotNull Feature.Identity<LootBase> blocksHoneyBlock();

        @NotNull Feature.Identity<LootBase> blocksHoneycombBlock();

        @NotNull Feature.Identity<LootBase> entitiesBee();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1140Platform.Commands {

        @NotNull Feature.Identity<CommandBase> spectate();

    }

    @ApiStatus.NonExtendable
    interface Properties extends Minecraft1140Platform.Properties {

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered();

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

        @Nullable Resource<Image> blockAndesite();

        @Nullable Resource<Image> blockAnvil();

        @Nullable Resource<Image> blockAnvilTop();

        @Nullable Resource<Image> blockAttachedMelonStem();

        @Nullable Resource<Image> blockAttachedPumpkinStem();

        @Nullable Resource<Image> blockAzureBluet();

        @Nullable Resource<Image> blockBambooLargeLeaves();

        @Nullable Resource<Image> blockBambooSingleleaf();

        @Nullable Resource<Image> blockBambooSmallLeaves();

        @Nullable Resource<Image> blockBambooStage0();

        @Nullable Resource<Image> blockBambooStalk();

        @Nullable Resource<Image> blockBarrelBottom();

        @Nullable Resource<Image> blockBarrelSide();

        @Nullable Resource<Image> blockBarrelTop();

        @Nullable Resource<Image> blockBarrelTopOpen();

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

        @Nullable Resource<Image> blockBirchDoorBottom();

        @Nullable Resource<Image> blockBirchDoorTop();

        @Nullable Resource<Image> blockBirchLeaves();

        @Nullable Resource<Image> blockBirchLog();

        @Nullable Resource<Image> blockBirchLogTop();

        @Nullable Resource<Image> blockBirchPlanks();

        @Nullable Resource<Image> blockBirchSapling();

        @Nullable Resource<Image> blockBirchTrapdoor();

        @Nullable Resource<Image> blockBlackConcrete();

        @Nullable Resource<Image> blockBlackConcretePowder();

        @Nullable Resource<Image> blockBlackGlazedTerracotta();

        @Nullable Resource<Image> blockBlackShulkerBox();

        @Nullable Resource<Image> blockBlackStainedGlass();

        @Nullable Resource<Image> blockBlackStainedGlassPaneTop();

        @Nullable Resource<Image> blockBlackTerracotta();

        @Nullable Resource<Image> blockBlackWool();

        @Nullable Resource<Image> blockBlastFurnaceFront();

        @Nullable Resource<Image> blockBlastFurnaceFrontOn();

        @Nullable Resource<Image> blockBlastFurnaceSide();

        @Nullable Resource<Image> blockBlastFurnaceTop();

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

        @Nullable Resource<Image> blockCactusBottom();

        @Nullable Resource<Image> blockCactusSide();

        @Nullable Resource<Image> blockCactusTop();

        @Nullable Resource<Image> blockCakeBottom();

        @Nullable Resource<Image> blockCakeInner();

        @Nullable Resource<Image> blockCakeSide();

        @Nullable Resource<Image> blockCakeTop();

        @Nullable Resource<Image> blockCampfireFire();

        @Nullable Resource<Image> blockCampfireLog();

        @Nullable Resource<Image> blockCampfireLogLit();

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

        @Nullable Resource<Image> blockChainCommandBlockBack();

        @Nullable Resource<Image> blockChainCommandBlockConditional();

        @Nullable Resource<Image> blockChainCommandBlockFront();

        @Nullable Resource<Image> blockChainCommandBlockSide();

        @Nullable Resource<Image> blockChippedAnvilTop();

        @Nullable Resource<Image> blockChiseledQuartzBlock();

        @Nullable Resource<Image> blockChiseledQuartzBlockTop();

        @Nullable Resource<Image> blockChiseledRedSandstone();

        @Nullable Resource<Image> blockChiseledSandstone();

        @Nullable Resource<Image> blockChiseledStoneBricks();

        @Nullable Resource<Image> blockChorusFlower();

        @Nullable Resource<Image> blockChorusFlowerDead();

        @Nullable Resource<Image> blockChorusPlant();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCoarseDirt();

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

        @Nullable Resource<Image> blockCornflower();

        @Nullable Resource<Image> blockCrackedStoneBricks();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockCutRedSandstone();

        @Nullable Resource<Image> blockCutSandstone();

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

        @Nullable Resource<Image> blockDispenserFront();

        @Nullable Resource<Image> blockDispenserFrontVertical();

        @Nullable Resource<Image> blockDragonEgg();

        @Nullable Resource<Image> blockDriedKelpBottom();

        @Nullable Resource<Image> blockDriedKelpSide();

        @Nullable Resource<Image> blockDriedKelpTop();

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

        @Nullable Resource<Image> blockFrostedIce0();

        @Nullable Resource<Image> blockFrostedIce1();

        @Nullable Resource<Image> blockFrostedIce2();

        @Nullable Resource<Image> blockFrostedIce3();

        @Nullable Resource<Image> blockFurnaceFront();

        @Nullable Resource<Image> blockFurnaceFrontOn();

        @Nullable Resource<Image> blockFurnaceSide();

        @Nullable Resource<Image> blockFurnaceTop();

        @Nullable Resource<Image> blockGlass();

        @Nullable Resource<Image> blockGlassPaneTop();

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

        @Nullable Resource<Image> blockGranite();

        @Nullable Resource<Image> blockGrass();

        @Nullable Resource<Image> blockGrassBlockSide();

        @Nullable Resource<Image> blockGrassBlockSideOverlay();

        @Nullable Resource<Image> blockGrassBlockSnow();

        @Nullable Resource<Image> blockGrassBlockTop();

        @Nullable Resource<Image> blockGrassPathSide();

        @Nullable Resource<Image> blockGrassPathTop();

        @Nullable Resource<Image> blockGravel();

        @Nullable Resource<Image> blockGrayConcrete();

        @Nullable Resource<Image> blockGrayConcretePowder();

        @Nullable Resource<Image> blockGrayGlazedTerracotta();

        @Nullable Resource<Image> blockGrayShulkerBox();

        @Nullable Resource<Image> blockGrayStainedGlass();

        @Nullable Resource<Image> blockGrayStainedGlassPaneTop();

        @Nullable Resource<Image> blockGrayTerracotta();

        @Nullable Resource<Image> blockGrayWool();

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

        @Nullable Resource<Image> blockHayBlockSide();

        @Nullable Resource<Image> blockHayBlockTop();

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

        @Nullable Resource<Image> blockLargeFernBottom();

        @Nullable Resource<Image> blockLargeFernTop();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLecternBase();

        @Nullable Resource<Image> blockLecternFront();

        @Nullable Resource<Image> blockLecternSides();

        @Nullable Resource<Image> blockLecternTop();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLightBlueConcrete();

        @Nullable Resource<Image> blockLightBlueConcretePowder();

        @Nullable Resource<Image> blockLightBlueGlazedTerracotta();

        @Nullable Resource<Image> blockLightBlueShulkerBox();

        @Nullable Resource<Image> blockLightBlueStainedGlass();

        @Nullable Resource<Image> blockLightBlueStainedGlassPaneTop();

        @Nullable Resource<Image> blockLightBlueTerracotta();

        @Nullable Resource<Image> blockLightBlueWool();

        @Nullable Resource<Image> blockLightGrayConcrete();

        @Nullable Resource<Image> blockLightGrayConcretePowder();

        @Nullable Resource<Image> blockLightGrayGlazedTerracotta();

        @Nullable Resource<Image> blockLightGrayShulkerBox();

        @Nullable Resource<Image> blockLightGrayStainedGlass();

        @Nullable Resource<Image> blockLightGrayStainedGlassPaneTop();

        @Nullable Resource<Image> blockLightGrayTerracotta();

        @Nullable Resource<Image> blockLightGrayWool();

        @Nullable Resource<Image> blockLilacBottom();

        @Nullable Resource<Image> blockLilacTop();

        @Nullable Resource<Image> blockLilyOfTheValley();

        @Nullable Resource<Image> blockLilyPad();

        @Nullable Resource<Image> blockLimeConcrete();

        @Nullable Resource<Image> blockLimeConcretePowder();

        @Nullable Resource<Image> blockLimeGlazedTerracotta();

        @Nullable Resource<Image> blockLimeShulkerBox();

        @Nullable Resource<Image> blockLimeStainedGlass();

        @Nullable Resource<Image> blockLimeStainedGlassPaneTop();

        @Nullable Resource<Image> blockLimeTerracotta();

        @Nullable Resource<Image> blockLimeWool();

        @Nullable Resource<Image> blockLoomBottom();

        @Nullable Resource<Image> blockLoomFront();

        @Nullable Resource<Image> blockLoomSide();

        @Nullable Resource<Image> blockLoomTop();

        @Nullable Resource<Image> blockMagentaConcrete();

        @Nullable Resource<Image> blockMagentaConcretePowder();

        @Nullable Resource<Image> blockMagentaGlazedTerracotta();

        @Nullable Resource<Image> blockMagentaShulkerBox();

        @Nullable Resource<Image> blockMagentaStainedGlass();

        @Nullable Resource<Image> blockMagentaStainedGlassPaneTop();

        @Nullable Resource<Image> blockMagentaTerracotta();

        @Nullable Resource<Image> blockMagentaWool();

        @Nullable Resource<Image> blockMagma();

        @Nullable Resource<Image> blockMelonSide();

        @Nullable Resource<Image> blockMelonStem();

        @Nullable Resource<Image> blockMelonTop();

        @Nullable Resource<Image> blockMossyCobblestone();

        @Nullable Resource<Image> blockMossyStoneBricks();

        @Nullable Resource<Image> blockMushroomBlockInside();

        @Nullable Resource<Image> blockMushroomStem();

        @Nullable Resource<Image> blockMyceliumSide();

        @Nullable Resource<Image> blockMyceliumTop();

        @Nullable Resource<Image> blockNetherBricks();

        @Nullable Resource<Image> blockNetherPortal();

        @Nullable Resource<Image> blockNetherQuartzOre();

        @Nullable Resource<Image> blockNetherWartBlock();

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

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

        @Nullable Resource<Image> blockPackedIce();

        @Nullable Resource<Image> blockPeonyBottom();

        @Nullable Resource<Image> blockPeonyTop();

        @Nullable Resource<Image> blockPinkConcrete();

        @Nullable Resource<Image> blockPinkConcretePowder();

        @Nullable Resource<Image> blockPinkGlazedTerracotta();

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

        @Nullable Resource<Image> blockPodzolSide();

        @Nullable Resource<Image> blockPodzolTop();

        @Nullable Resource<Image> blockPolishedAndesite();

        @Nullable Resource<Image> blockPolishedDiorite();

        @Nullable Resource<Image> blockPolishedGranite();

        @Nullable Resource<Image> blockPoppy();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPoweredRail();

        @Nullable Resource<Image> blockPoweredRailOn();

        @Nullable Resource<Image> blockPrismarine();

        @Nullable Resource<Image> blockPrismarineBricks();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStem();

        @Nullable Resource<Image> blockPumpkinTop();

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

        @Nullable Resource<Image> blockQuartzPillar();

        @Nullable Resource<Image> blockQuartzPillarTop();

        @Nullable Resource<Image> blockRail();

        @Nullable Resource<Image> blockRailCorner();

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

        @Nullable Resource<Image> blockRepeater();

        @Nullable Resource<Image> blockRepeaterOn();

        @Nullable Resource<Image> blockRepeatingCommandBlockBack();

        @Nullable Resource<Image> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Image> blockRepeatingCommandBlockFront();

        @Nullable Resource<Image> blockRepeatingCommandBlockSide();

        @Nullable Resource<Image> blockRoseBushBottom();

        @Nullable Resource<Image> blockRoseBushTop();

        @Nullable Resource<Image> blockSand();

        @Nullable Resource<Image> blockSandstone();

        @Nullable Resource<Image> blockSandstoneBottom();

        @Nullable Resource<Image> blockSandstoneTop();

        @Nullable Resource<Image> blockScaffoldingBottom();

        @Nullable Resource<Image> blockScaffoldingSide();

        @Nullable Resource<Image> blockScaffoldingTop();

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSeaPickle();

        @Nullable Resource<Image> blockSeagrass();

        @Nullable Resource<Image> blockShulkerBox();

        @Nullable Resource<Image> blockSlimeBlock();

        @Nullable Resource<Image> blockSmithingTableBottom();

        @Nullable Resource<Image> blockSmithingTableFront();

        @Nullable Resource<Image> blockSmithingTableSide();

        @Nullable Resource<Image> blockSmithingTableTop();

        @Nullable Resource<Image> blockSmokerBottom();

        @Nullable Resource<Image> blockSmokerFront();

        @Nullable Resource<Image> blockSmokerFrontOn();

        @Nullable Resource<Image> blockSmokerSide();

        @Nullable Resource<Image> blockSmokerTop();

        @Nullable Resource<Image> blockSmoothStone();

        @Nullable Resource<Image> blockSmoothStoneSlabSide();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSpawner();

        @Nullable Resource<Image> blockSponge();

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

        @Nullable Resource<Image> blockStrippedBirchLog();

        @Nullable Resource<Image> blockStrippedBirchLogTop();

        @Nullable Resource<Image> blockStrippedDarkOakLog();

        @Nullable Resource<Image> blockStrippedDarkOakLogTop();

        @Nullable Resource<Image> blockStrippedJungleLog();

        @Nullable Resource<Image> blockStrippedJungleLogTop();

        @Nullable Resource<Image> blockStrippedOakLog();

        @Nullable Resource<Image> blockStrippedOakLogTop();

        @Nullable Resource<Image> blockStrippedSpruceLog();

        @Nullable Resource<Image> blockStrippedSpruceLogTop();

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

        @Nullable Resource<Image> blockSweetBerryBushStage0();

        @Nullable Resource<Image> blockSweetBerryBushStage1();

        @Nullable Resource<Image> blockSweetBerryBushStage2();

        @Nullable Resource<Image> blockSweetBerryBushStage3();

        @Nullable Resource<Image> blockTallGrassBottom();

        @Nullable Resource<Image> blockTallGrassTop();

        @Nullable Resource<Image> blockTallSeagrassBottom();

        @Nullable Resource<Image> blockTallSeagrassTop();

        @Nullable Resource<Image> blockTerracotta();

        @Nullable Resource<Image> blockTntBottom();

        @Nullable Resource<Image> blockTntSide();

        @Nullable Resource<Image> blockTntTop();

        @Nullable Resource<Image> blockTorch();

        @Nullable Resource<Image> blockTripwire();

        @Nullable Resource<Image> blockTripwireHook();

        @Nullable Resource<Image> blockTubeCoral();

        @Nullable Resource<Image> blockTubeCoralBlock();

        @Nullable Resource<Image> blockTubeCoralFan();

        @Nullable Resource<Image> blockTurtleEgg();

        @Nullable Resource<Image> blockTurtleEggSlightlyCracked();

        @Nullable Resource<Image> blockTurtleEggVeryCracked();

        @Nullable Resource<Image> blockVine();

        @Nullable Resource<Image> blockWaterFlow();

        @Nullable Resource<Image> blockWaterOverlay();

        @Nullable Resource<Image> blockWaterStill();

        @Nullable Resource<Image> blockWetSponge();

        @Nullable Resource<Image> blockWheatStage0();

        @Nullable Resource<Image> blockWheatStage1();

        @Nullable Resource<Image> blockWheatStage2();

        @Nullable Resource<Image> blockWheatStage3();

        @Nullable Resource<Image> blockWheatStage4();

        @Nullable Resource<Image> blockWheatStage5();

        @Nullable Resource<Image> blockWheatStage6();

        @Nullable Resource<Image> blockWheatStage7();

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

        @Nullable Resource<Image> entityAlex();

        @Nullable Resource<Image> entityArmorstandWood();

        @Nullable Resource<Image> entityArrow();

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

        @Nullable Resource<Image> entityBannerFlower();

        @Nullable Resource<Image> entityBannerGlobe();

        @Nullable Resource<Image> entityBannerGradient();

        @Nullable Resource<Image> entityBannerGradientUp();

        @Nullable Resource<Image> entityBannerHalfHorizontal();

        @Nullable Resource<Image> entityBannerHalfHorizontalBottom();

        @Nullable Resource<Image> entityBannerHalfVertical();

        @Nullable Resource<Image> entityBannerHalfVerticalRight();

        @Nullable Resource<Image> entityBannerMojang();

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

        @Nullable Resource<Image> entityBoatBirch();

        @Nullable Resource<Image> entityBoatDarkOak();

        @Nullable Resource<Image> entityBoatJungle();

        @Nullable Resource<Image> entityBoatOak();

        @Nullable Resource<Image> entityBoatSpruce();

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

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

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

        @Nullable Resource<Image> entityProjectilesArrow();

        @Nullable Resource<Image> entityProjectilesSpectralArrow();

        @Nullable Resource<Image> entityProjectilesTippedArrow();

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

        @Nullable Resource<Image> entityShieldFlower();

        @Nullable Resource<Image> entityShieldGlobe();

        @Nullable Resource<Image> entityShieldGradient();

        @Nullable Resource<Image> entityShieldGradientUp();

        @Nullable Resource<Image> entityShieldHalfHorizontal();

        @Nullable Resource<Image> entityShieldHalfHorizontalBottom();

        @Nullable Resource<Image> entityShieldHalfVertical();

        @Nullable Resource<Image> entityShieldHalfVerticalRight();

        @Nullable Resource<Image> entityShieldMojang();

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

        @Nullable Resource<Image> entitySignsBirch();

        @Nullable Resource<Image> entitySignsDarkOak();

        @Nullable Resource<Image> entitySignsJungle();

        @Nullable Resource<Image> entitySignsOak();

        @Nullable Resource<Image> entitySignsSpruce();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonStray();

        @Nullable Resource<Image> entitySkeletonStrayOverlay();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnowGolem();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquid();

        @Nullable Resource<Image> entitySteve();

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

        @Nullable Resource<Image> entityWitch();

        @Nullable Resource<Image> entityWitherWither();

        @Nullable Resource<Image> entityWitherWitherArmor();

        @Nullable Resource<Image> entityWitherWitherInvulnerable();

        @Nullable Resource<Image> entityWolfWolf();

        @Nullable Resource<Image> entityWolfWolfAngry();

        @Nullable Resource<Image> entityWolfWolfCollar();

        @Nullable Resource<Image> entityWolfWolfTame();

        @Nullable Resource<Image> entityZombieDrowned();

        @Nullable Resource<Image> entityZombieDrownedOuterLayer();

        @Nullable Resource<Image> entityZombieHusk();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieVillager();

        @Nullable Resource<Image> entityZombiePigman();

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

        @Nullable Resource<Image> fontNonlatinEuropean();

        @Nullable Resource<Image> fontUnicodePage00();

        @Nullable Resource<Image> fontUnicodePage01();

        @Nullable Resource<Image> fontUnicodePage02();

        @Nullable Resource<Image> fontUnicodePage03();

        @Nullable Resource<Image> fontUnicodePage04();

        @Nullable Resource<Image> fontUnicodePage05();

        @Nullable Resource<Image> fontUnicodePage06();

        @Nullable Resource<Image> fontUnicodePage07();

        @Nullable Resource<Image> fontUnicodePage09();

        @Nullable Resource<Image> fontUnicodePage0a();

        @Nullable Resource<Image> fontUnicodePage0b();

        @Nullable Resource<Image> fontUnicodePage0c();

        @Nullable Resource<Image> fontUnicodePage0d();

        @Nullable Resource<Image> fontUnicodePage0e();

        @Nullable Resource<Image> fontUnicodePage0f();

        @Nullable Resource<Image> fontUnicodePage10();

        @Nullable Resource<Image> fontUnicodePage11();

        @Nullable Resource<Image> fontUnicodePage12();

        @Nullable Resource<Image> fontUnicodePage13();

        @Nullable Resource<Image> fontUnicodePage14();

        @Nullable Resource<Image> fontUnicodePage15();

        @Nullable Resource<Image> fontUnicodePage16();

        @Nullable Resource<Image> fontUnicodePage17();

        @Nullable Resource<Image> fontUnicodePage18();

        @Nullable Resource<Image> fontUnicodePage19();

        @Nullable Resource<Image> fontUnicodePage1a();

        @Nullable Resource<Image> fontUnicodePage1b();

        @Nullable Resource<Image> fontUnicodePage1c();

        @Nullable Resource<Image> fontUnicodePage1d();

        @Nullable Resource<Image> fontUnicodePage1e();

        @Nullable Resource<Image> fontUnicodePage1f();

        @Nullable Resource<Image> fontUnicodePage20();

        @Nullable Resource<Image> fontUnicodePage21();

        @Nullable Resource<Image> fontUnicodePage22();

        @Nullable Resource<Image> fontUnicodePage23();

        @Nullable Resource<Image> fontUnicodePage24();

        @Nullable Resource<Image> fontUnicodePage25();

        @Nullable Resource<Image> fontUnicodePage26();

        @Nullable Resource<Image> fontUnicodePage27();

        @Nullable Resource<Image> fontUnicodePage28();

        @Nullable Resource<Image> fontUnicodePage29();

        @Nullable Resource<Image> fontUnicodePage2a();

        @Nullable Resource<Image> fontUnicodePage2b();

        @Nullable Resource<Image> fontUnicodePage2c();

        @Nullable Resource<Image> fontUnicodePage2d();

        @Nullable Resource<Image> fontUnicodePage2e();

        @Nullable Resource<Image> fontUnicodePage2f();

        @Nullable Resource<Image> fontUnicodePage30();

        @Nullable Resource<Image> fontUnicodePage31();

        @Nullable Resource<Image> fontUnicodePage32();

        @Nullable Resource<Image> fontUnicodePage33();

        @Nullable Resource<Image> fontUnicodePage34();

        @Nullable Resource<Image> fontUnicodePage35();

        @Nullable Resource<Image> fontUnicodePage36();

        @Nullable Resource<Image> fontUnicodePage37();

        @Nullable Resource<Image> fontUnicodePage38();

        @Nullable Resource<Image> fontUnicodePage39();

        @Nullable Resource<Image> fontUnicodePage3a();

        @Nullable Resource<Image> fontUnicodePage3b();

        @Nullable Resource<Image> fontUnicodePage3c();

        @Nullable Resource<Image> fontUnicodePage3d();

        @Nullable Resource<Image> fontUnicodePage3e();

        @Nullable Resource<Image> fontUnicodePage3f();

        @Nullable Resource<Image> fontUnicodePage40();

        @Nullable Resource<Image> fontUnicodePage41();

        @Nullable Resource<Image> fontUnicodePage42();

        @Nullable Resource<Image> fontUnicodePage43();

        @Nullable Resource<Image> fontUnicodePage44();

        @Nullable Resource<Image> fontUnicodePage45();

        @Nullable Resource<Image> fontUnicodePage46();

        @Nullable Resource<Image> fontUnicodePage47();

        @Nullable Resource<Image> fontUnicodePage48();

        @Nullable Resource<Image> fontUnicodePage49();

        @Nullable Resource<Image> fontUnicodePage4a();

        @Nullable Resource<Image> fontUnicodePage4b();

        @Nullable Resource<Image> fontUnicodePage4c();

        @Nullable Resource<Image> fontUnicodePage4d();

        @Nullable Resource<Image> fontUnicodePage4e();

        @Nullable Resource<Image> fontUnicodePage4f();

        @Nullable Resource<Image> fontUnicodePage50();

        @Nullable Resource<Image> fontUnicodePage51();

        @Nullable Resource<Image> fontUnicodePage52();

        @Nullable Resource<Image> fontUnicodePage53();

        @Nullable Resource<Image> fontUnicodePage54();

        @Nullable Resource<Image> fontUnicodePage55();

        @Nullable Resource<Image> fontUnicodePage56();

        @Nullable Resource<Image> fontUnicodePage57();

        @Nullable Resource<Image> fontUnicodePage58();

        @Nullable Resource<Image> fontUnicodePage59();

        @Nullable Resource<Image> fontUnicodePage5a();

        @Nullable Resource<Image> fontUnicodePage5b();

        @Nullable Resource<Image> fontUnicodePage5c();

        @Nullable Resource<Image> fontUnicodePage5d();

        @Nullable Resource<Image> fontUnicodePage5e();

        @Nullable Resource<Image> fontUnicodePage5f();

        @Nullable Resource<Image> fontUnicodePage60();

        @Nullable Resource<Image> fontUnicodePage61();

        @Nullable Resource<Image> fontUnicodePage62();

        @Nullable Resource<Image> fontUnicodePage63();

        @Nullable Resource<Image> fontUnicodePage64();

        @Nullable Resource<Image> fontUnicodePage65();

        @Nullable Resource<Image> fontUnicodePage66();

        @Nullable Resource<Image> fontUnicodePage67();

        @Nullable Resource<Image> fontUnicodePage68();

        @Nullable Resource<Image> fontUnicodePage69();

        @Nullable Resource<Image> fontUnicodePage6a();

        @Nullable Resource<Image> fontUnicodePage6b();

        @Nullable Resource<Image> fontUnicodePage6c();

        @Nullable Resource<Image> fontUnicodePage6d();

        @Nullable Resource<Image> fontUnicodePage6e();

        @Nullable Resource<Image> fontUnicodePage6f();

        @Nullable Resource<Image> fontUnicodePage70();

        @Nullable Resource<Image> fontUnicodePage71();

        @Nullable Resource<Image> fontUnicodePage72();

        @Nullable Resource<Image> fontUnicodePage73();

        @Nullable Resource<Image> fontUnicodePage74();

        @Nullable Resource<Image> fontUnicodePage75();

        @Nullable Resource<Image> fontUnicodePage76();

        @Nullable Resource<Image> fontUnicodePage77();

        @Nullable Resource<Image> fontUnicodePage78();

        @Nullable Resource<Image> fontUnicodePage79();

        @Nullable Resource<Image> fontUnicodePage7a();

        @Nullable Resource<Image> fontUnicodePage7b();

        @Nullable Resource<Image> fontUnicodePage7c();

        @Nullable Resource<Image> fontUnicodePage7d();

        @Nullable Resource<Image> fontUnicodePage7e();

        @Nullable Resource<Image> fontUnicodePage7f();

        @Nullable Resource<Image> fontUnicodePage80();

        @Nullable Resource<Image> fontUnicodePage81();

        @Nullable Resource<Image> fontUnicodePage82();

        @Nullable Resource<Image> fontUnicodePage83();

        @Nullable Resource<Image> fontUnicodePage84();

        @Nullable Resource<Image> fontUnicodePage85();

        @Nullable Resource<Image> fontUnicodePage86();

        @Nullable Resource<Image> fontUnicodePage87();

        @Nullable Resource<Image> fontUnicodePage88();

        @Nullable Resource<Image> fontUnicodePage89();

        @Nullable Resource<Image> fontUnicodePage8a();

        @Nullable Resource<Image> fontUnicodePage8b();

        @Nullable Resource<Image> fontUnicodePage8c();

        @Nullable Resource<Image> fontUnicodePage8d();

        @Nullable Resource<Image> fontUnicodePage8e();

        @Nullable Resource<Image> fontUnicodePage8f();

        @Nullable Resource<Image> fontUnicodePage90();

        @Nullable Resource<Image> fontUnicodePage91();

        @Nullable Resource<Image> fontUnicodePage92();

        @Nullable Resource<Image> fontUnicodePage93();

        @Nullable Resource<Image> fontUnicodePage94();

        @Nullable Resource<Image> fontUnicodePage95();

        @Nullable Resource<Image> fontUnicodePage96();

        @Nullable Resource<Image> fontUnicodePage97();

        @Nullable Resource<Image> fontUnicodePage98();

        @Nullable Resource<Image> fontUnicodePage99();

        @Nullable Resource<Image> fontUnicodePage9a();

        @Nullable Resource<Image> fontUnicodePage9b();

        @Nullable Resource<Image> fontUnicodePage9c();

        @Nullable Resource<Image> fontUnicodePage9d();

        @Nullable Resource<Image> fontUnicodePage9e();

        @Nullable Resource<Image> fontUnicodePage9f();

        @Nullable Resource<Image> fontUnicodePageA0();

        @Nullable Resource<Image> fontUnicodePageA1();

        @Nullable Resource<Image> fontUnicodePageA2();

        @Nullable Resource<Image> fontUnicodePageA3();

        @Nullable Resource<Image> fontUnicodePageA4();

        @Nullable Resource<Image> fontUnicodePageA5();

        @Nullable Resource<Image> fontUnicodePageA6();

        @Nullable Resource<Image> fontUnicodePageA7();

        @Nullable Resource<Image> fontUnicodePageA8();

        @Nullable Resource<Image> fontUnicodePageA9();

        @Nullable Resource<Image> fontUnicodePageAa();

        @Nullable Resource<Image> fontUnicodePageAb();

        @Nullable Resource<Image> fontUnicodePageAc();

        @Nullable Resource<Image> fontUnicodePageAd();

        @Nullable Resource<Image> fontUnicodePageAe();

        @Nullable Resource<Image> fontUnicodePageAf();

        @Nullable Resource<Image> fontUnicodePageB0();

        @Nullable Resource<Image> fontUnicodePageB1();

        @Nullable Resource<Image> fontUnicodePageB2();

        @Nullable Resource<Image> fontUnicodePageB3();

        @Nullable Resource<Image> fontUnicodePageB4();

        @Nullable Resource<Image> fontUnicodePageB5();

        @Nullable Resource<Image> fontUnicodePageB6();

        @Nullable Resource<Image> fontUnicodePageB7();

        @Nullable Resource<Image> fontUnicodePageB8();

        @Nullable Resource<Image> fontUnicodePageB9();

        @Nullable Resource<Image> fontUnicodePageBa();

        @Nullable Resource<Image> fontUnicodePageBb();

        @Nullable Resource<Image> fontUnicodePageBc();

        @Nullable Resource<Image> fontUnicodePageBd();

        @Nullable Resource<Image> fontUnicodePageBe();

        @Nullable Resource<Image> fontUnicodePageBf();

        @Nullable Resource<Image> fontUnicodePageC0();

        @Nullable Resource<Image> fontUnicodePageC1();

        @Nullable Resource<Image> fontUnicodePageC2();

        @Nullable Resource<Image> fontUnicodePageC3();

        @Nullable Resource<Image> fontUnicodePageC4();

        @Nullable Resource<Image> fontUnicodePageC5();

        @Nullable Resource<Image> fontUnicodePageC6();

        @Nullable Resource<Image> fontUnicodePageC7();

        @Nullable Resource<Image> fontUnicodePageC8();

        @Nullable Resource<Image> fontUnicodePageC9();

        @Nullable Resource<Image> fontUnicodePageCa();

        @Nullable Resource<Image> fontUnicodePageCb();

        @Nullable Resource<Image> fontUnicodePageCc();

        @Nullable Resource<Image> fontUnicodePageCd();

        @Nullable Resource<Image> fontUnicodePageCe();

        @Nullable Resource<Image> fontUnicodePageCf();

        @Nullable Resource<Image> fontUnicodePageD0();

        @Nullable Resource<Image> fontUnicodePageD1();

        @Nullable Resource<Image> fontUnicodePageD2();

        @Nullable Resource<Image> fontUnicodePageD3();

        @Nullable Resource<Image> fontUnicodePageD4();

        @Nullable Resource<Image> fontUnicodePageD5();

        @Nullable Resource<Image> fontUnicodePageD6();

        @Nullable Resource<Image> fontUnicodePageD7();

        @Nullable Resource<Image> fontUnicodePageF9();

        @Nullable Resource<Image> fontUnicodePageFa();

        @Nullable Resource<Image> fontUnicodePageFb();

        @Nullable Resource<Image> fontUnicodePageFc();

        @Nullable Resource<Image> fontUnicodePageFd();

        @Nullable Resource<Image> fontUnicodePageFe();

        @Nullable Resource<Image> fontUnicodePageFf();

        @Nullable Resource<Image> guiAccessibility();

        @Nullable Resource<Image> guiAdvancementsBackgroundsAdventure();

        @Nullable Resource<Image> guiAdvancementsBackgroundsEnd();

        @Nullable Resource<Image> guiAdvancementsBackgroundsHusbandry();

        @Nullable Resource<Image> guiAdvancementsBackgroundsNether();

        @Nullable Resource<Image> guiAdvancementsBackgroundsStone();

        @Nullable Resource<Image> guiAdvancementsTabs();

        @Nullable Resource<Image> guiAdvancementsWidgets();

        @Nullable Resource<Image> guiAdvancementsWindow();

        @Nullable Resource<Image> guiBars();

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiCheckbox();

        @Nullable Resource<Image> guiContainerAnvil();

        @Nullable Resource<Image> guiContainerBeacon();

        @Nullable Resource<Image> guiContainerBlastFurnace();

        @Nullable Resource<Image> guiContainerBrewingStand();

        @Nullable Resource<Image> guiContainerCartographyTable();

        @Nullable Resource<Image> guiContainerCraftingTable();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItems();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabs();

        @Nullable Resource<Image> guiContainerDispenser();

        @Nullable Resource<Image> guiContainerEnchantingTable();

        @Nullable Resource<Image> guiContainerFurnace();

        @Nullable Resource<Image> guiContainerGeneric54();

        @Nullable Resource<Image> guiContainerGrindstone();

        @Nullable Resource<Image> guiContainerHopper();

        @Nullable Resource<Image> guiContainerHorse();

        @Nullable Resource<Image> guiContainerInventory();

        @Nullable Resource<Image> guiContainerLoom();

        @Nullable Resource<Image> guiContainerShulkerBox();

        @Nullable Resource<Image> guiContainerSmoker();

        @Nullable Resource<Image> guiContainerStatsIcons();

        @Nullable Resource<Image> guiContainerStonecutter();

        @Nullable Resource<Image> guiContainerVillager2();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiOptionsBackground();

        @Nullable Resource<Image> guiPresetsIsles();

        @Nullable Resource<Image> guiRecipeBook();

        @Nullable Resource<Image> guiRecipeButton();

        @Nullable Resource<Image> guiResourcePacks();

        @Nullable Resource<Image> guiServerSelection();

        @Nullable Resource<Image> guiSpectatorWidgets();

        @Nullable Resource<Image> guiStreamIndicator();

        @Nullable Resource<Image> guiTitleBackgroundPanorama0();

        @Nullable Resource<Image> guiTitleBackgroundPanorama1();

        @Nullable Resource<Image> guiTitleBackgroundPanorama2();

        @Nullable Resource<Image> guiTitleBackgroundPanorama3();

        @Nullable Resource<Image> guiTitleBackgroundPanorama4();

        @Nullable Resource<Image> guiTitleBackgroundPanorama5();

        @Nullable Resource<Image> guiTitleBackgroundPanoramaOverlay();

        @Nullable Resource<Image> guiTitleEdition();

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojang();

        @Nullable Resource<Image> guiToasts();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> guiWorldSelection();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemAcaciaDoor();

        @Nullable Resource<Image> itemAcaciaSign();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemArmorStand();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBakedPotato();

        @Nullable Resource<Image> itemBamboo();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBeef();

        @Nullable Resource<Image> itemBeetroot();

        @Nullable Resource<Image> itemBeetrootSeeds();

        @Nullable Resource<Image> itemBeetrootSoup();

        @Nullable Resource<Image> itemBell();

        @Nullable Resource<Image> itemBirchBoat();

        @Nullable Resource<Image> itemBirchDoor();

        @Nullable Resource<Image> itemBirchSign();

        @Nullable Resource<Image> itemBlackDye();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBlueDye();

        @Nullable Resource<Image> itemBone();

        @Nullable Resource<Image> itemBoneMeal();

        @Nullable Resource<Image> itemBook();

        @Nullable Resource<Image> itemBow();

        @Nullable Resource<Image> itemBowPulling0();

        @Nullable Resource<Image> itemBowPulling1();

        @Nullable Resource<Image> itemBowPulling2();

        @Nullable Resource<Image> itemBowl();

        @Nullable Resource<Image> itemBread();

        @Nullable Resource<Image> itemBrewingStand();

        @Nullable Resource<Image> itemBrick();

        @Nullable Resource<Image> itemBrokenElytra();

        @Nullable Resource<Image> itemBrownDye();

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemCake();

        @Nullable Resource<Image> itemCampfire();

        @Nullable Resource<Image> itemCarrot();

        @Nullable Resource<Image> itemCarrotOnAStick();

        @Nullable Resource<Image> itemCauldron();

        @Nullable Resource<Image> itemChainmailBoots();

        @Nullable Resource<Image> itemChainmailChestplate();

        @Nullable Resource<Image> itemChainmailHelmet();

        @Nullable Resource<Image> itemChainmailLeggings();

        @Nullable Resource<Image> itemCharcoal();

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

        @Nullable Resource<Image> itemCreeperBannerPattern();

        @Nullable Resource<Image> itemCrossbowArrow();

        @Nullable Resource<Image> itemCrossbowFirework();

        @Nullable Resource<Image> itemCrossbowPulling0();

        @Nullable Resource<Image> itemCrossbowPulling1();

        @Nullable Resource<Image> itemCrossbowPulling2();

        @Nullable Resource<Image> itemCrossbowStandby();

        @Nullable Resource<Image> itemCyanDye();

        @Nullable Resource<Image> itemDarkOakBoat();

        @Nullable Resource<Image> itemDarkOakDoor();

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

        @Nullable Resource<Image> itemDragonBreath();

        @Nullable Resource<Image> itemDriedKelp();

        @Nullable Resource<Image> itemEgg();

        @Nullable Resource<Image> itemElytra();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

        @Nullable Resource<Image> itemEmptyArmorSlotShield();

        @Nullable Resource<Image> itemEnchantedBook();

        @Nullable Resource<Image> itemEndCrystal();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemExperienceBottle();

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

        @Nullable Resource<Image> itemFlowerBannerPattern();

        @Nullable Resource<Image> itemFlowerPot();

        @Nullable Resource<Image> itemFurnaceMinecart();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlassBottle();

        @Nullable Resource<Image> itemGlisteringMelonSlice();

        @Nullable Resource<Image> itemGlobeBannerPattern();

        @Nullable Resource<Image> itemGlowstoneDust();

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

        @Nullable Resource<Image> itemGrayDye();

        @Nullable Resource<Image> itemGreenDye();

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemHeartOfTheSea();

        @Nullable Resource<Image> itemHoneyBottle();

        @Nullable Resource<Image> itemHoneycomb();

        @Nullable Resource<Image> itemHopper();

        @Nullable Resource<Image> itemHopperMinecart();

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

        @Nullable Resource<Image> itemJungleDoor();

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

        @Nullable Resource<Image> itemLightBlueDye();

        @Nullable Resource<Image> itemLightGrayDye();

        @Nullable Resource<Image> itemLimeDye();

        @Nullable Resource<Image> itemLingeringPotion();

        @Nullable Resource<Image> itemMagentaDye();

        @Nullable Resource<Image> itemMagmaCream();

        @Nullable Resource<Image> itemMap();

        @Nullable Resource<Image> itemMelonSeeds();

        @Nullable Resource<Image> itemMelonSlice();

        @Nullable Resource<Image> itemMilkBucket();

        @Nullable Resource<Image> itemMinecart();

        @Nullable Resource<Image> itemMojangBannerPattern();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemMusicDisc11();

        @Nullable Resource<Image> itemMusicDisc13();

        @Nullable Resource<Image> itemMusicDiscBlocks();

        @Nullable Resource<Image> itemMusicDiscCat();

        @Nullable Resource<Image> itemMusicDiscChirp();

        @Nullable Resource<Image> itemMusicDiscFar();

        @Nullable Resource<Image> itemMusicDiscMall();

        @Nullable Resource<Image> itemMusicDiscMellohi();

        @Nullable Resource<Image> itemMusicDiscStal();

        @Nullable Resource<Image> itemMusicDiscStrad();

        @Nullable Resource<Image> itemMusicDiscWait();

        @Nullable Resource<Image> itemMusicDiscWard();

        @Nullable Resource<Image> itemMutton();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNautilusShell();

        @Nullable Resource<Image> itemNetherBrick();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemOakDoor();

        @Nullable Resource<Image> itemOakSign();

        @Nullable Resource<Image> itemOrangeDye();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPhantomMembrane();

        @Nullable Resource<Image> itemPinkDye();

        @Nullable Resource<Image> itemPoisonousPotato();

        @Nullable Resource<Image> itemPoppedChorusFruit();

        @Nullable Resource<Image> itemPorkchop();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotion();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPrismarineCrystals();

        @Nullable Resource<Image> itemPrismarineShard();

        @Nullable Resource<Image> itemPufferfish();

        @Nullable Resource<Image> itemPufferfishBucket();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemPumpkinSeeds();

        @Nullable Resource<Image> itemPurpleDye();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemRabbit();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitStew();

        @Nullable Resource<Image> itemRedDye();

        @Nullable Resource<Image> itemRedstone();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRottenFlesh();

        @Nullable Resource<Image> itemRuby();

        @Nullable Resource<Image> itemSaddle();

        @Nullable Resource<Image> itemSalmon();

        @Nullable Resource<Image> itemSalmonBucket();

        @Nullable Resource<Image> itemScute();

        @Nullable Resource<Image> itemSeaPickle();

        @Nullable Resource<Image> itemSeagrass();

        @Nullable Resource<Image> itemShears();

        @Nullable Resource<Image> itemShulkerShell();

        @Nullable Resource<Image> itemSkullBannerPattern();

        @Nullable Resource<Image> itemSlimeBall();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSplashPotion();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemSpruceDoor();

        @Nullable Resource<Image> itemSpruceSign();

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

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemTntMinecart();

        @Nullable Resource<Image> itemTotemOfUndying();

        @Nullable Resource<Image> itemTrident();

        @Nullable Resource<Image> itemTropicalFish();

        @Nullable Resource<Image> itemTropicalFishBucket();

        @Nullable Resource<Image> itemTurtleEgg();

        @Nullable Resource<Image> itemTurtleHelmet();

        @Nullable Resource<Image> itemWaterBucket();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWheatSeeds();

        @Nullable Resource<Image> itemWhiteDye();

        @Nullable Resource<Image> itemWoodenAxe();

        @Nullable Resource<Image> itemWoodenHoe();

        @Nullable Resource<Image> itemWoodenPickaxe();

        @Nullable Resource<Image> itemWoodenShovel();

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

        @Nullable Resource<Image> itemYellowDye();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapBackgroundCheckerboard();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscForcefield();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscUnknownServer();

        @Nullable Resource<Image> miscVignette();

        @Nullable Resource<Image> mobEffectAbsorption();

        @Nullable Resource<Image> mobEffectBadOmen();

        @Nullable Resource<Image> mobEffectBlindness();

        @Nullable Resource<Image> mobEffectConduitPower();

        @Nullable Resource<Image> mobEffectDolphinsGrace();

        @Nullable Resource<Image> mobEffectFireResistance();

        @Nullable Resource<Image> mobEffectGlowing();

        @Nullable Resource<Image> mobEffectHaste();

        @Nullable Resource<Image> mobEffectHealthBoost();

        @Nullable Resource<Image> mobEffectHeroOfTheVillage();

        @Nullable Resource<Image> mobEffectHunger();

        @Nullable Resource<Image> mobEffectInstantDamage();

        @Nullable Resource<Image> mobEffectInstantHealth();

        @Nullable Resource<Image> mobEffectInvisibility();

        @Nullable Resource<Image> mobEffectJumpBoost();

        @Nullable Resource<Image> mobEffectLevitation();

        @Nullable Resource<Image> mobEffectLuck();

        @Nullable Resource<Image> mobEffectMiningFatigue();

        @Nullable Resource<Image> mobEffectNausea();

        @Nullable Resource<Image> mobEffectNightVision();

        @Nullable Resource<Image> mobEffectPoison();

        @Nullable Resource<Image> mobEffectRegeneration();

        @Nullable Resource<Image> mobEffectResistance();

        @Nullable Resource<Image> mobEffectSaturation();

        @Nullable Resource<Image> mobEffectSlowFalling();

        @Nullable Resource<Image> mobEffectSlowness();

        @Nullable Resource<Image> mobEffectSpeed();

        @Nullable Resource<Image> mobEffectStrength();

        @Nullable Resource<Image> mobEffectUnluck();

        @Nullable Resource<Image> mobEffectWaterBreathing();

        @Nullable Resource<Image> mobEffectWeakness();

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

        @Nullable Resource<Image> modelsArmorTurtleLayer1();

        @Nullable Resource<Image> paintingAlban();

        @Nullable Resource<Image> paintingAztec();

        @Nullable Resource<Image> paintingAztec2();

        @Nullable Resource<Image> paintingBack();

        @Nullable Resource<Image> paintingBomb();

        @Nullable Resource<Image> paintingBurningSkull();

        @Nullable Resource<Image> paintingBust();

        @Nullable Resource<Image> paintingCourbet();

        @Nullable Resource<Image> paintingCreebet();

        @Nullable Resource<Image> paintingDonkeyKong();

        @Nullable Resource<Image> paintingFighters();

        @Nullable Resource<Image> paintingGraham();

        @Nullable Resource<Image> paintingKebab();

        @Nullable Resource<Image> paintingMatch();

        @Nullable Resource<Image> paintingPigscene();

        @Nullable Resource<Image> paintingPlant();

        @Nullable Resource<Image> paintingPointer();

        @Nullable Resource<Image> paintingPool();

        @Nullable Resource<Image> paintingSea();

        @Nullable Resource<Image> paintingSkeleton();

        @Nullable Resource<Image> paintingSkullAndRoses();

        @Nullable Resource<Image> paintingStage();

        @Nullable Resource<Image> paintingSunset();

        @Nullable Resource<Image> paintingVoid();

        @Nullable Resource<Image> paintingWanderer();

        @Nullable Resource<Image> paintingWasteland();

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

        @Nullable Resource<Image> particleFootprint();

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

        @Nullable Resource<Image> particleHeart();

        @Nullable Resource<Image> particleLava();

        @Nullable Resource<Image> particleNautilus();

        @Nullable Resource<Image> particleNote();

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

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1140Platform.Models {

        @Nullable Resource<Model> blockBeeNest();

        @Nullable Resource<Model> blockBeeNestHoney();

        @Nullable Resource<Model> blockBeehive();

        @Nullable Resource<Model> blockBeehiveHoney();

        @Nullable Resource<Model> blockHoneyBlock();

        @Nullable Resource<Model> blockHoneycombBlock();

        @Nullable Resource<Model> itemBeeNest();

        @Nullable Resource<Model> itemBeeSpawnEgg();

        @Nullable Resource<Model> itemBeehive();

        @Nullable Resource<Model> itemHoneyBlock();

        @Nullable Resource<Model> itemHoneyBottle();

        @Nullable Resource<Model> itemHoneycomb();

        @Nullable Resource<Model> itemHoneycombBlock();

    }

    @ApiStatus.NonExtendable
    interface Languages {

        @Nullable Resource<Language> afZa();

        @Nullable Resource<Language> arSa();

        @Nullable Resource<Language> astEs();

        @Nullable Resource<Language> azAz();

        @Nullable Resource<Language> baRu();

        @Nullable Resource<Language> bar();

        @Nullable Resource<Language> beBy();

        @Nullable Resource<Language> bgBg();

        @Nullable Resource<Language> brFr();

        @Nullable Resource<Language> brb();

        @Nullable Resource<Language> bsBa();

        @Nullable Resource<Language> caEs();

        @Nullable Resource<Language> csCz();

        @Nullable Resource<Language> cyGb();

        @Nullable Resource<Language> daDk();

        @Nullable Resource<Language> deAt();

        @Nullable Resource<Language> deCh();

        @Nullable Resource<Language> deDe();

        @Nullable Resource<Language> elGr();

        @Nullable Resource<Language> enAu();

        @Nullable Resource<Language> enCa();

        @Nullable Resource<Language> enGb();

        @Nullable Resource<Language> enNz();

        @Nullable Resource<Language> enPt();

        @Nullable Resource<Language> enUd();

        @Nullable Resource<Language> enp();

        @Nullable Resource<Language> enws();

        @Nullable Resource<Language> eoUy();

        @Nullable Resource<Language> esAr();

        @Nullable Resource<Language> esCl();

        @Nullable Resource<Language> esEc();

        @Nullable Resource<Language> esEs();

        @Nullable Resource<Language> esMx();

        @Nullable Resource<Language> esUy();

        @Nullable Resource<Language> esVe();

        @Nullable Resource<Language> esan();

        @Nullable Resource<Language> etEe();

        @Nullable Resource<Language> euEs();

        @Nullable Resource<Language> faIr();

        @Nullable Resource<Language> fiFi();

        @Nullable Resource<Language> filPh();

        @Nullable Resource<Language> foFo();

        @Nullable Resource<Language> frCa();

        @Nullable Resource<Language> frFr();

        @Nullable Resource<Language> fraDe();

        @Nullable Resource<Language> fyNl();

        @Nullable Resource<Language> gaIe();

        @Nullable Resource<Language> gdGb();

        @Nullable Resource<Language> glEs();

        @Nullable Resource<Language> gvIm();

        @Nullable Resource<Language> hawUs();

        @Nullable Resource<Language> heIl();

        @Nullable Resource<Language> hiIn();

        @Nullable Resource<Language> hrHr();

        @Nullable Resource<Language> huHu();

        @Nullable Resource<Language> hyAm();

        @Nullable Resource<Language> idId();

        @Nullable Resource<Language> igNg();

        @Nullable Resource<Language> ioEn();

        @Nullable Resource<Language> isIs();

        @Nullable Resource<Language> isv();

        @Nullable Resource<Language> itIt();

        @Nullable Resource<Language> jaJp();

        @Nullable Resource<Language> jboEn();

        @Nullable Resource<Language> kaGe();

        @Nullable Resource<Language> kkKz();

        @Nullable Resource<Language> knIn();

        @Nullable Resource<Language> koKr();

        @Nullable Resource<Language> ksh();

        @Nullable Resource<Language> kwGb();

        @Nullable Resource<Language> laLa();

        @Nullable Resource<Language> lbLu();

        @Nullable Resource<Language> liLi();

        @Nullable Resource<Language> lmo();

        @Nullable Resource<Language> lolUs();

        @Nullable Resource<Language> ltLt();

        @Nullable Resource<Language> lvLv();

        @Nullable Resource<Language> lzh();

        @Nullable Resource<Language> miNz();

        @Nullable Resource<Language> mkMk();

        @Nullable Resource<Language> mnMn();

        @Nullable Resource<Language> msMy();

        @Nullable Resource<Language> mtMt();

        @Nullable Resource<Language> ndsDe();

        @Nullable Resource<Language> nlBe();

        @Nullable Resource<Language> nlNl();

        @Nullable Resource<Language> nnNo();

        @Nullable Resource<Language> noNo();

        @Nullable Resource<Language> ocFr();

        @Nullable Resource<Language> ovd();

        @Nullable Resource<Language> plPl();

        @Nullable Resource<Language> ptBr();

        @Nullable Resource<Language> ptPt();

        @Nullable Resource<Language> qyaAa();

        @Nullable Resource<Language> roRo();

        @Nullable Resource<Language> rpr();

        @Nullable Resource<Language> ruRu();

        @Nullable Resource<Language> seNo();

        @Nullable Resource<Language> skSk();

        @Nullable Resource<Language> slSi();

        @Nullable Resource<Language> soSo();

        @Nullable Resource<Language> sqAl();

        @Nullable Resource<Language> srSp();

        @Nullable Resource<Language> svSe();

        @Nullable Resource<Language> sxu();

        @Nullable Resource<Language> szl();

        @Nullable Resource<Language> taIn();

        @Nullable Resource<Language> thTh();

        @Nullable Resource<Language> tlPh();

        @Nullable Resource<Language> tlhAa();

        @Nullable Resource<Language> trTr();

        @Nullable Resource<Language> ttRu();

        @Nullable Resource<Language> ukUa();

        @Nullable Resource<Language> valEs();

        @Nullable Resource<Language> vecIt();

        @Nullable Resource<Language> viVn();

        @Nullable Resource<Language> yiDe();

        @Nullable Resource<Language> yoNg();

        @Nullable Resource<Language> zhCn();

        @Nullable Resource<Language> zhHk();

        @Nullable Resource<Language> zhTw();

    }

    @ApiStatus.NonExtendable
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag bambooPlantableOn();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag carpets();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag portals();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag wallSigns();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag witherImmune();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1140Platform.ItemTags {

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag tallFlowers();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1140Platform.EntityTags {

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag beehiveInhabitors();

    }

}
