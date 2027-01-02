package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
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
public interface Minecraft161Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft146Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft142Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft142Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft146Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft150Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> blackCarpet();

        @NotNull Feature.Identity<BlockBase> blackTerracotta();

        @NotNull Feature.Identity<BlockBase> blueCarpet();

        @NotNull Feature.Identity<BlockBase> blueTerracotta();

        @NotNull Feature.Identity<BlockBase> brownCarpet();

        @NotNull Feature.Identity<BlockBase> brownTerracotta();

        @NotNull Feature.Identity<BlockBase> coalBlock();

        @NotNull Feature.Identity<BlockBase> cyanCarpet();

        @NotNull Feature.Identity<BlockBase> cyanTerracotta();

        @NotNull Feature.Identity<BlockBase> grayCarpet();

        @NotNull Feature.Identity<BlockBase> grayTerracotta();

        @NotNull Feature.Identity<BlockBase> greenCarpet();

        @NotNull Feature.Identity<BlockBase> greenTerracotta();

        @NotNull Feature.Identity<BlockBase> hayBlock();

        @NotNull Feature.Identity<BlockBase> lightBlueCarpet();

        @NotNull Feature.Identity<BlockBase> lightBlueTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayCarpet();

        @NotNull Feature.Identity<BlockBase> lightGrayTerracotta();

        @NotNull Feature.Identity<BlockBase> limeCarpet();

        @NotNull Feature.Identity<BlockBase> limeTerracotta();

        @NotNull Feature.Identity<BlockBase> magentaCarpet();

        @NotNull Feature.Identity<BlockBase> magentaTerracotta();

        @NotNull Feature.Identity<BlockBase> orangeCarpet();

        @NotNull Feature.Identity<BlockBase> orangeTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkCarpet();

        @NotNull Feature.Identity<BlockBase> pinkTerracotta();

        @NotNull Feature.Identity<BlockBase> purpleCarpet();

        @NotNull Feature.Identity<BlockBase> purpleTerracotta();

        @NotNull Feature.Identity<BlockBase> redCarpet();

        @NotNull Feature.Identity<BlockBase> redTerracotta();

        @NotNull Feature.Identity<BlockBase> terracotta();

        @NotNull Feature.Identity<BlockBase> whiteCarpet();

        @NotNull Feature.Identity<BlockBase> whiteTerracotta();

        @NotNull Feature.Identity<BlockBase> yellowCarpet();

        @NotNull Feature.Identity<BlockBase> yellowTerracotta();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft150Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackCarpet();

        @NotNull Feature.Identity<ItemBase> blackTerracotta();

        @NotNull Feature.Identity<ItemBase> blueCarpet();

        @NotNull Feature.Identity<ItemBase> blueTerracotta();

        @NotNull Feature.Identity<ItemBase> brownCarpet();

        @NotNull Feature.Identity<ItemBase> brownTerracotta();

        @NotNull Feature.Identity<ItemBase> coalBlock();

        @NotNull Feature.Identity<ItemBase> cyanCarpet();

        @NotNull Feature.Identity<ItemBase> cyanTerracotta();

        @NotNull Feature.Identity<ItemBase> diamondHorseArmor();

        @NotNull Feature.Identity<ItemBase> goldenHorseArmor();

        @NotNull Feature.Identity<ItemBase> grayCarpet();

        @NotNull Feature.Identity<ItemBase> grayTerracotta();

        @NotNull Feature.Identity<ItemBase> greenCarpet();

        @NotNull Feature.Identity<ItemBase> greenTerracotta();

        @NotNull Feature.Identity<ItemBase> hayBlock();

        @NotNull Feature.Identity<ItemBase> horseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ironHorseArmor();

        @NotNull Feature.Identity<ItemBase> lead();

        @NotNull Feature.Identity<ItemBase> lightBlueCarpet();

        @NotNull Feature.Identity<ItemBase> lightBlueTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayCarpet();

        @NotNull Feature.Identity<ItemBase> lightGrayTerracotta();

        @NotNull Feature.Identity<ItemBase> limeCarpet();

        @NotNull Feature.Identity<ItemBase> limeTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaCarpet();

        @NotNull Feature.Identity<ItemBase> magentaTerracotta();

        @NotNull Feature.Identity<ItemBase> nameTag();

        @NotNull Feature.Identity<ItemBase> orangeCarpet();

        @NotNull Feature.Identity<ItemBase> orangeTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkCarpet();

        @NotNull Feature.Identity<ItemBase> pinkTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleCarpet();

        @NotNull Feature.Identity<ItemBase> purpleTerracotta();

        @NotNull Feature.Identity<ItemBase> redCarpet();

        @NotNull Feature.Identity<ItemBase> redTerracotta();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> whiteCarpet();

        @NotNull Feature.Identity<ItemBase> whiteTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowCarpet();

        @NotNull Feature.Identity<ItemBase> yellowTerracotta();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft150Platform.Entities {

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> leashKnot();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft146Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> entityDonkeyAmbient();

        @NotNull Feature.Identity<SoundBase> entityDonkeyAngry();

        @NotNull Feature.Identity<SoundBase> entityDonkeyDeath();

        @NotNull Feature.Identity<SoundBase> entityDonkeyHurt();

        @NotNull Feature.Identity<SoundBase> entityHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityHorseAngry();

        @NotNull Feature.Identity<SoundBase> entityHorseArmor();

        @NotNull Feature.Identity<SoundBase> entityHorseBreathe();

        @NotNull Feature.Identity<SoundBase> entityHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityHorseGallop();

        @NotNull Feature.Identity<SoundBase> entityHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityHorseJump();

        @NotNull Feature.Identity<SoundBase> entityHorseLand();

        @NotNull Feature.Identity<SoundBase> entityHorseSaddle();

        @NotNull Feature.Identity<SoundBase> entityHorseStep();

        @NotNull Feature.Identity<SoundBase> entityHorseStepWood();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseDeath();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHorseHurt();

        @NotNull Feature.Identity<SoundBase> entityVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityVillagerNo();

        @NotNull Feature.Identity<SoundBase> entityVillagerTrade();

        @NotNull Feature.Identity<SoundBase> entityVillagerYes();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft150Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksBlackCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlackTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBrownCarpet();

        @NotNull Feature.Identity<LootBase> blocksBrownTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCoalBlock();

        @NotNull Feature.Identity<LootBase> blocksCyanCarpet();

        @NotNull Feature.Identity<LootBase> blocksCyanTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenCarpet();

        @NotNull Feature.Identity<LootBase> blocksGreenTerracotta();

        @NotNull Feature.Identity<LootBase> blocksHayBlock();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeCarpet();

        @NotNull Feature.Identity<LootBase> blocksLimeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaCarpet();

        @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeCarpet();

        @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkCarpet();

        @NotNull Feature.Identity<LootBase> blocksPinkTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleCarpet();

        @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedCarpet();

        @NotNull Feature.Identity<LootBase> blocksRedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteCarpet();

        @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowCarpet();

        @NotNull Feature.Identity<LootBase> blocksYellowTerracotta();

        @NotNull Feature.Identity<LootBase> chestsNetherBridge();

        @NotNull Feature.Identity<LootBase> entitiesHorse();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft150Platform.Commands {

        @NotNull Feature.Identity<CommandBase> playsound();

        @NotNull Feature.Identity<CommandBase> spreadplayers();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAnvilBase();

        @Nullable Resource<Image> blockAnvilTopDamaged0();

        @Nullable Resource<Image> blockAnvilTopDamaged1();

        @Nullable Resource<Image> blockAnvilTopDamaged2();

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedFeetEnd();

        @Nullable Resource<Image> blockBedFeetSide();

        @Nullable Resource<Image> blockBedFeetTop();

        @Nullable Resource<Image> blockBedHeadEnd();

        @Nullable Resource<Image> blockBedHeadSide();

        @Nullable Resource<Image> blockBedHeadTop();

        @Nullable Resource<Image> blockBedrock();

        @Nullable Resource<Image> blockBookshelf();

        @Nullable Resource<Image> blockBrewingStand();

        @Nullable Resource<Image> blockBrewingStandBase();

        @Nullable Resource<Image> blockBrick();

        @Nullable Resource<Image> blockCactusBottom();

        @Nullable Resource<Image> blockCactusSide();

        @Nullable Resource<Image> blockCactusTop();

        @Nullable Resource<Image> blockCakeBottom();

        @Nullable Resource<Image> blockCakeInner();

        @Nullable Resource<Image> blockCakeSide();

        @Nullable Resource<Image> blockCakeTop();

        @Nullable Resource<Image> blockCarrotsStage0();

        @Nullable Resource<Image> blockCarrotsStage1();

        @Nullable Resource<Image> blockCarrotsStage2();

        @Nullable Resource<Image> blockCarrotsStage3();

        @Nullable Resource<Image> blockCauldronBottom();

        @Nullable Resource<Image> blockCauldronInner();

        @Nullable Resource<Image> blockCauldronSide();

        @Nullable Resource<Image> blockCauldronTop();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCobblestone();

        @Nullable Resource<Image> blockCobblestoneMossy();

        @Nullable Resource<Image> blockCocoaStage0();

        @Nullable Resource<Image> blockCocoaStage1();

        @Nullable Resource<Image> blockCocoaStage2();

        @Nullable Resource<Image> blockCommandBlock();

        @Nullable Resource<Image> blockComparatorOff();

        @Nullable Resource<Image> blockComparatorOn();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockDaylightDetectorSide();

        @Nullable Resource<Image> blockDaylightDetectorTop();

        @Nullable Resource<Image> blockDeadbush();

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

        @Nullable Resource<Image> blockDiamondBlock();

        @Nullable Resource<Image> blockDiamondOre();

        @Nullable Resource<Image> blockDirt();

        @Nullable Resource<Image> blockDispenserFrontHorizontal();

        @Nullable Resource<Image> blockDispenserFrontVertical();

        @Nullable Resource<Image> blockDoorIronLower();

        @Nullable Resource<Image> blockDoorIronUpper();

        @Nullable Resource<Image> blockDoorWoodLower();

        @Nullable Resource<Image> blockDoorWoodUpper();

        @Nullable Resource<Image> blockDragonEgg();

        @Nullable Resource<Image> blockDropperFrontHorizontal();

        @Nullable Resource<Image> blockDropperFrontVertical();

        @Nullable Resource<Image> blockEmeraldBlock();

        @Nullable Resource<Image> blockEmeraldOre();

        @Nullable Resource<Image> blockEnchantingTableBottom();

        @Nullable Resource<Image> blockEnchantingTableSide();

        @Nullable Resource<Image> blockEnchantingTableTop();

        @Nullable Resource<Image> blockEndStone();

        @Nullable Resource<Image> blockEndframeEye();

        @Nullable Resource<Image> blockEndframeSide();

        @Nullable Resource<Image> blockEndframeTop();

        @Nullable Resource<Image> blockFarmlandDry();

        @Nullable Resource<Image> blockFarmlandWet();

        @Nullable Resource<Image> blockFern();

        @Nullable Resource<Image> blockFireLayer0();

        @Nullable Resource<Image> blockFireLayer1();

        @Nullable Resource<Image> blockFlowerDandelion();

        @Nullable Resource<Image> blockFlowerPot();

        @Nullable Resource<Image> blockFlowerRose();

        @Nullable Resource<Image> blockFurnaceFrontOff();

        @Nullable Resource<Image> blockFurnaceFrontOn();

        @Nullable Resource<Image> blockFurnaceSide();

        @Nullable Resource<Image> blockFurnaceTop();

        @Nullable Resource<Image> blockGlass();

        @Nullable Resource<Image> blockGlassPaneTop();

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

        @Nullable Resource<Image> blockGrassSide();

        @Nullable Resource<Image> blockGrassSideOverlay();

        @Nullable Resource<Image> blockGrassSideSnowed();

        @Nullable Resource<Image> blockGrassTop();

        @Nullable Resource<Image> blockGravel();

        @Nullable Resource<Image> blockHardenedClay();

        @Nullable Resource<Image> blockHardenedClayStainedBlack();

        @Nullable Resource<Image> blockHardenedClayStainedBlue();

        @Nullable Resource<Image> blockHardenedClayStainedBrown();

        @Nullable Resource<Image> blockHardenedClayStainedCyan();

        @Nullable Resource<Image> blockHardenedClayStainedGray();

        @Nullable Resource<Image> blockHardenedClayStainedGreen();

        @Nullable Resource<Image> blockHardenedClayStainedLightBlue();

        @Nullable Resource<Image> blockHardenedClayStainedLime();

        @Nullable Resource<Image> blockHardenedClayStainedMagenta();

        @Nullable Resource<Image> blockHardenedClayStainedOrange();

        @Nullable Resource<Image> blockHardenedClayStainedPink();

        @Nullable Resource<Image> blockHardenedClayStainedPurple();

        @Nullable Resource<Image> blockHardenedClayStainedRed();

        @Nullable Resource<Image> blockHardenedClayStainedSilver();

        @Nullable Resource<Image> blockHardenedClayStainedWhite();

        @Nullable Resource<Image> blockHardenedClayStainedYellow();

        @Nullable Resource<Image> blockHayBlockSide();

        @Nullable Resource<Image> blockHayBlockTop();

        @Nullable Resource<Image> blockHopperInside();

        @Nullable Resource<Image> blockHopperOutside();

        @Nullable Resource<Image> blockHopperTop();

        @Nullable Resource<Image> blockIce();

        @Nullable Resource<Image> blockIronBars();

        @Nullable Resource<Image> blockIronBlock();

        @Nullable Resource<Image> blockIronOre();

        @Nullable Resource<Image> blockItemframeBackground();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLeavesBirch();

        @Nullable Resource<Image> blockLeavesBirchOpaque();

        @Nullable Resource<Image> blockLeavesJungle();

        @Nullable Resource<Image> blockLeavesJungleOpaque();

        @Nullable Resource<Image> blockLeavesOak();

        @Nullable Resource<Image> blockLeavesOakOpaque();

        @Nullable Resource<Image> blockLeavesSpruce();

        @Nullable Resource<Image> blockLeavesSpruceOpaque();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLogBirch();

        @Nullable Resource<Image> blockLogBirchTop();

        @Nullable Resource<Image> blockLogJungle();

        @Nullable Resource<Image> blockLogJungleTop();

        @Nullable Resource<Image> blockLogOak();

        @Nullable Resource<Image> blockLogOakTop();

        @Nullable Resource<Image> blockLogSpruce();

        @Nullable Resource<Image> blockLogSpruceTop();

        @Nullable Resource<Image> blockMelonSide();

        @Nullable Resource<Image> blockMelonStemConnected();

        @Nullable Resource<Image> blockMelonStemDisconnected();

        @Nullable Resource<Image> blockMelonTop();

        @Nullable Resource<Image> blockMobSpawner();

        @Nullable Resource<Image> blockMushroomBlockInside();

        @Nullable Resource<Image> blockMushroomBlockSkinBrown();

        @Nullable Resource<Image> blockMushroomBlockSkinRed();

        @Nullable Resource<Image> blockMushroomBlockSkinStem();

        @Nullable Resource<Image> blockMushroomBrown();

        @Nullable Resource<Image> blockMushroomRed();

        @Nullable Resource<Image> blockMyceliumSide();

        @Nullable Resource<Image> blockMyceliumTop();

        @Nullable Resource<Image> blockNetherBrick();

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

        @Nullable Resource<Image> blockNetherrack();

        @Nullable Resource<Image> blockNoteblock();

        @Nullable Resource<Image> blockObsidian();

        @Nullable Resource<Image> blockPistonBottom();

        @Nullable Resource<Image> blockPistonInner();

        @Nullable Resource<Image> blockPistonSide();

        @Nullable Resource<Image> blockPistonTopNormal();

        @Nullable Resource<Image> blockPistonTopSticky();

        @Nullable Resource<Image> blockPlanksBirch();

        @Nullable Resource<Image> blockPlanksJungle();

        @Nullable Resource<Image> blockPlanksOak();

        @Nullable Resource<Image> blockPlanksSpruce();

        @Nullable Resource<Image> blockPortal();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPumpkinFaceOff();

        @Nullable Resource<Image> blockPumpkinFaceOn();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStemConnected();

        @Nullable Resource<Image> blockPumpkinStemDisconnected();

        @Nullable Resource<Image> blockPumpkinTop();

        @Nullable Resource<Image> blockQuartzBlockBottom();

        @Nullable Resource<Image> blockQuartzBlockChiseled();

        @Nullable Resource<Image> blockQuartzBlockChiseledTop();

        @Nullable Resource<Image> blockQuartzBlockLines();

        @Nullable Resource<Image> blockQuartzBlockLinesTop();

        @Nullable Resource<Image> blockQuartzBlockSide();

        @Nullable Resource<Image> blockQuartzBlockTop();

        @Nullable Resource<Image> blockQuartzOre();

        @Nullable Resource<Image> blockRailActivator();

        @Nullable Resource<Image> blockRailActivatorPowered();

        @Nullable Resource<Image> blockRailDetector();

        @Nullable Resource<Image> blockRailDetectorPowered();

        @Nullable Resource<Image> blockRailGolden();

        @Nullable Resource<Image> blockRailGoldenPowered();

        @Nullable Resource<Image> blockRailNormal();

        @Nullable Resource<Image> blockRailNormalTurned();

        @Nullable Resource<Image> blockRedstoneBlock();

        @Nullable Resource<Image> blockRedstoneDustCross();

        @Nullable Resource<Image> blockRedstoneDustCrossOverlay();

        @Nullable Resource<Image> blockRedstoneDustLine();

        @Nullable Resource<Image> blockRedstoneDustLineOverlay();

        @Nullable Resource<Image> blockRedstoneLampOff();

        @Nullable Resource<Image> blockRedstoneLampOn();

        @Nullable Resource<Image> blockRedstoneOre();

        @Nullable Resource<Image> blockRedstoneTorchOff();

        @Nullable Resource<Image> blockRedstoneTorchOn();

        @Nullable Resource<Image> blockReeds();

        @Nullable Resource<Image> blockRepeaterOff();

        @Nullable Resource<Image> blockRepeaterOn();

        @Nullable Resource<Image> blockSand();

        @Nullable Resource<Image> blockSandstoneBottom();

        @Nullable Resource<Image> blockSandstoneCarved();

        @Nullable Resource<Image> blockSandstoneNormal();

        @Nullable Resource<Image> blockSandstoneSmooth();

        @Nullable Resource<Image> blockSandstoneTop();

        @Nullable Resource<Image> blockSaplingBirch();

        @Nullable Resource<Image> blockSaplingJungle();

        @Nullable Resource<Image> blockSaplingOak();

        @Nullable Resource<Image> blockSaplingSpruce();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneSlabSide();

        @Nullable Resource<Image> blockStoneSlabTop();

        @Nullable Resource<Image> blockStonebrick();

        @Nullable Resource<Image> blockStonebrickCarved();

        @Nullable Resource<Image> blockStonebrickCracked();

        @Nullable Resource<Image> blockStonebrickMossy();

        @Nullable Resource<Image> blockTallgrass();

        @Nullable Resource<Image> blockTntBottom();

        @Nullable Resource<Image> blockTntSide();

        @Nullable Resource<Image> blockTntTop();

        @Nullable Resource<Image> blockTorchOn();

        @Nullable Resource<Image> blockTrapdoor();

        @Nullable Resource<Image> blockTripWire();

        @Nullable Resource<Image> blockTripWireSource();

        @Nullable Resource<Image> blockVine();

        @Nullable Resource<Image> blockWaterFlow();

        @Nullable Resource<Image> blockWaterStill();

        @Nullable Resource<Image> blockWaterlily();

        @Nullable Resource<Image> blockWeb();

        @Nullable Resource<Image> blockWheatStage0();

        @Nullable Resource<Image> blockWheatStage1();

        @Nullable Resource<Image> blockWheatStage2();

        @Nullable Resource<Image> blockWheatStage3();

        @Nullable Resource<Image> blockWheatStage4();

        @Nullable Resource<Image> blockWheatStage5();

        @Nullable Resource<Image> blockWheatStage6();

        @Nullable Resource<Image> blockWheatStage7();

        @Nullable Resource<Image> blockWoolColoredBlack();

        @Nullable Resource<Image> blockWoolColoredBlue();

        @Nullable Resource<Image> blockWoolColoredBrown();

        @Nullable Resource<Image> blockWoolColoredCyan();

        @Nullable Resource<Image> blockWoolColoredGray();

        @Nullable Resource<Image> blockWoolColoredGreen();

        @Nullable Resource<Image> blockWoolColoredLightBlue();

        @Nullable Resource<Image> blockWoolColoredLime();

        @Nullable Resource<Image> blockWoolColoredMagenta();

        @Nullable Resource<Image> blockWoolColoredOrange();

        @Nullable Resource<Image> blockWoolColoredPink();

        @Nullable Resource<Image> blockWoolColoredPurple();

        @Nullable Resource<Image> blockWoolColoredRed();

        @Nullable Resource<Image> blockWoolColoredSilver();

        @Nullable Resource<Image> blockWoolColoredWhite();

        @Nullable Resource<Image> blockWoolColoredYellow();

        @Nullable Resource<Image> colormapFoliage();

        @Nullable Resource<Image> colormapGrass();

        @Nullable Resource<Image> entityArrow();

        @Nullable Resource<Image> entityBat();

        @Nullable Resource<Image> entityBeaconBeam();

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoat();

        @Nullable Resource<Image> entityCatBlack();

        @Nullable Resource<Image> entityCatOcelot();

        @Nullable Resource<Image> entityCatRed();

        @Nullable Resource<Image> entityCatSiamese();

        @Nullable Resource<Image> entityChestChristmas();

        @Nullable Resource<Image> entityChestChristmasDouble();

        @Nullable Resource<Image> entityChestEnder();

        @Nullable Resource<Image> entityChestNormal();

        @Nullable Resource<Image> entityChestNormalDouble();

        @Nullable Resource<Image> entityChestTrapped();

        @Nullable Resource<Image> entityChestTrappedDouble();

        @Nullable Resource<Image> entityChicken();

        @Nullable Resource<Image> entityCowCow();

        @Nullable Resource<Image> entityCowMooshroom();

        @Nullable Resource<Image> entityCreeperCreeper();

        @Nullable Resource<Image> entityCreeperCreeperArmor();

        @Nullable Resource<Image> entityEnchantingTableBook();

        @Nullable Resource<Image> entityEndPortal();

        @Nullable Resource<Image> entityEndercrystalEndercrystal();

        @Nullable Resource<Image> entityEndercrystalEndercrystalBeam();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityExplosion();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityHorseArmorHorseArmorDiamond();

        @Nullable Resource<Image> entityHorseArmorHorseArmorGold();

        @Nullable Resource<Image> entityHorseArmorHorseArmorIron();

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

        @Nullable Resource<Image> entityIronGolem();

        @Nullable Resource<Image> entityLeadKnot();

        @Nullable Resource<Image> entityMinecart();

        @Nullable Resource<Image> entityPigPig();

        @Nullable Resource<Image> entityPigPigSaddle();

        @Nullable Resource<Image> entitySheepSheep();

        @Nullable Resource<Image> entitySheepSheepFur();

        @Nullable Resource<Image> entitySign();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnowman();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquid();

        @Nullable Resource<Image> entitySteve();

        @Nullable Resource<Image> entityVillagerButcher();

        @Nullable Resource<Image> entityVillagerFarmer();

        @Nullable Resource<Image> entityVillagerLibrarian();

        @Nullable Resource<Image> entityVillagerPriest();

        @Nullable Resource<Image> entityVillagerSmith();

        @Nullable Resource<Image> entityVillagerVillager();

        @Nullable Resource<Image> entityWitch();

        @Nullable Resource<Image> entityWitherWither();

        @Nullable Resource<Image> entityWitherWitherArmor();

        @Nullable Resource<Image> entityWitherWitherInvulnerable();

        @Nullable Resource<Image> entityWolfWolf();

        @Nullable Resource<Image> entityWolfWolfAngry();

        @Nullable Resource<Image> entityWolfWolfCollar();

        @Nullable Resource<Image> entityWolfWolfTame();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieVillager();

        @Nullable Resource<Image> entityZombiePigman();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentEndSky();

        @Nullable Resource<Image> environmentMoonPhases();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

        @Nullable Resource<Image> environmentSun();

        @Nullable Resource<Image> fontAscii();

        @Nullable Resource<Image> fontAsciiSga();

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

        @Nullable Resource<Image> guiAchievementAchievementBackground();

        @Nullable Resource<Image> guiAchievementAchievementIcons();

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiContainerAnvil();

        @Nullable Resource<Image> guiContainerBeacon();

        @Nullable Resource<Image> guiContainerBrewingStand();

        @Nullable Resource<Image> guiContainerCraftingTable();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItems();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabs();

        @Nullable Resource<Image> guiContainerDispenser();

        @Nullable Resource<Image> guiContainerEnchantingTable();

        @Nullable Resource<Image> guiContainerFurnace();

        @Nullable Resource<Image> guiContainerGeneric54();

        @Nullable Resource<Image> guiContainerHopper();

        @Nullable Resource<Image> guiContainerHorse();

        @Nullable Resource<Image> guiContainerInventory();

        @Nullable Resource<Image> guiContainerStatsIcons();

        @Nullable Resource<Image> guiContainerVillager();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiOptionsBackground();

        @Nullable Resource<Image> guiTitleBackgroundPanorama0();

        @Nullable Resource<Image> guiTitleBackgroundPanorama1();

        @Nullable Resource<Image> guiTitleBackgroundPanorama2();

        @Nullable Resource<Image> guiTitleBackgroundPanorama3();

        @Nullable Resource<Image> guiTitleBackgroundPanorama4();

        @Nullable Resource<Image> guiTitleBackgroundPanorama5();

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojang();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemAppleGolden();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBed();

        @Nullable Resource<Image> itemBeefCooked();

        @Nullable Resource<Image> itemBeefRaw();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBoat();

        @Nullable Resource<Image> itemBone();

        @Nullable Resource<Image> itemBookEnchanted();

        @Nullable Resource<Image> itemBookNormal();

        @Nullable Resource<Image> itemBookWritable();

        @Nullable Resource<Image> itemBookWritten();

        @Nullable Resource<Image> itemBowPulling0();

        @Nullable Resource<Image> itemBowPulling1();

        @Nullable Resource<Image> itemBowPulling2();

        @Nullable Resource<Image> itemBowStandby();

        @Nullable Resource<Image> itemBowl();

        @Nullable Resource<Image> itemBread();

        @Nullable Resource<Image> itemBrewingStand();

        @Nullable Resource<Image> itemBrick();

        @Nullable Resource<Image> itemBucketEmpty();

        @Nullable Resource<Image> itemBucketLava();

        @Nullable Resource<Image> itemBucketMilk();

        @Nullable Resource<Image> itemBucketWater();

        @Nullable Resource<Image> itemCake();

        @Nullable Resource<Image> itemCarrot();

        @Nullable Resource<Image> itemCarrotGolden();

        @Nullable Resource<Image> itemCarrotOnAStick();

        @Nullable Resource<Image> itemCauldron();

        @Nullable Resource<Image> itemChainmailBoots();

        @Nullable Resource<Image> itemChainmailChestplate();

        @Nullable Resource<Image> itemChainmailHelmet();

        @Nullable Resource<Image> itemChainmailLeggings();

        @Nullable Resource<Image> itemCharcoal();

        @Nullable Resource<Image> itemChickenCooked();

        @Nullable Resource<Image> itemChickenRaw();

        @Nullable Resource<Image> itemClayBall();

        @Nullable Resource<Image> itemClock();

        @Nullable Resource<Image> itemCoal();

        @Nullable Resource<Image> itemComparator();

        @Nullable Resource<Image> itemCompass();

        @Nullable Resource<Image> itemCookie();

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

        @Nullable Resource<Image> itemDoorIron();

        @Nullable Resource<Image> itemDoorWood();

        @Nullable Resource<Image> itemDyePowderBlack();

        @Nullable Resource<Image> itemDyePowderBlue();

        @Nullable Resource<Image> itemDyePowderBrown();

        @Nullable Resource<Image> itemDyePowderCyan();

        @Nullable Resource<Image> itemDyePowderGray();

        @Nullable Resource<Image> itemDyePowderGreen();

        @Nullable Resource<Image> itemDyePowderLightBlue();

        @Nullable Resource<Image> itemDyePowderLime();

        @Nullable Resource<Image> itemDyePowderMagenta();

        @Nullable Resource<Image> itemDyePowderOrange();

        @Nullable Resource<Image> itemDyePowderPink();

        @Nullable Resource<Image> itemDyePowderPurple();

        @Nullable Resource<Image> itemDyePowderRed();

        @Nullable Resource<Image> itemDyePowderSilver();

        @Nullable Resource<Image> itemDyePowderWhite();

        @Nullable Resource<Image> itemDyePowderYellow();

        @Nullable Resource<Image> itemEgg();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemExperienceBottle();

        @Nullable Resource<Image> itemFeather();

        @Nullable Resource<Image> itemFireball();

        @Nullable Resource<Image> itemFireworks();

        @Nullable Resource<Image> itemFireworksCharge();

        @Nullable Resource<Image> itemFireworksChargeOverlay();

        @Nullable Resource<Image> itemFishCooked();

        @Nullable Resource<Image> itemFishRaw();

        @Nullable Resource<Image> itemFishingRodCast();

        @Nullable Resource<Image> itemFishingRodUncast();

        @Nullable Resource<Image> itemFlint();

        @Nullable Resource<Image> itemFlintAndSteel();

        @Nullable Resource<Image> itemFlowerPot();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlowstoneDust();

        @Nullable Resource<Image> itemGoldAxe();

        @Nullable Resource<Image> itemGoldBoots();

        @Nullable Resource<Image> itemGoldChestplate();

        @Nullable Resource<Image> itemGoldHelmet();

        @Nullable Resource<Image> itemGoldHoe();

        @Nullable Resource<Image> itemGoldHorseArmor();

        @Nullable Resource<Image> itemGoldIngot();

        @Nullable Resource<Image> itemGoldLeggings();

        @Nullable Resource<Image> itemGoldNugget();

        @Nullable Resource<Image> itemGoldPickaxe();

        @Nullable Resource<Image> itemGoldShovel();

        @Nullable Resource<Image> itemGoldSword();

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemHopper();

        @Nullable Resource<Image> itemIronAxe();

        @Nullable Resource<Image> itemIronBoots();

        @Nullable Resource<Image> itemIronChestplate();

        @Nullable Resource<Image> itemIronHelmet();

        @Nullable Resource<Image> itemIronHoe();

        @Nullable Resource<Image> itemIronHorseArmor();

        @Nullable Resource<Image> itemIronIngot();

        @Nullable Resource<Image> itemIronLeggings();

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

        @Nullable Resource<Image> itemLead();

        @Nullable Resource<Image> itemLeather();

        @Nullable Resource<Image> itemLeatherBoots();

        @Nullable Resource<Image> itemLeatherBootsOverlay();

        @Nullable Resource<Image> itemLeatherChestplate();

        @Nullable Resource<Image> itemLeatherChestplateOverlay();

        @Nullable Resource<Image> itemLeatherHelmet();

        @Nullable Resource<Image> itemLeatherHelmetOverlay();

        @Nullable Resource<Image> itemLeatherLeggings();

        @Nullable Resource<Image> itemLeatherLeggingsOverlay();

        @Nullable Resource<Image> itemMagmaCream();

        @Nullable Resource<Image> itemMapEmpty();

        @Nullable Resource<Image> itemMapFilled();

        @Nullable Resource<Image> itemMelon();

        @Nullable Resource<Image> itemMelonSpeckled();

        @Nullable Resource<Image> itemMinecartChest();

        @Nullable Resource<Image> itemMinecartFurnace();

        @Nullable Resource<Image> itemMinecartHopper();

        @Nullable Resource<Image> itemMinecartNormal();

        @Nullable Resource<Image> itemMinecartTnt();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetherbrick();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPorkchopCooked();

        @Nullable Resource<Image> itemPorkchopRaw();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotatoBaked();

        @Nullable Resource<Image> itemPotatoPoisonous();

        @Nullable Resource<Image> itemPotionBottleDrinkable();

        @Nullable Resource<Image> itemPotionBottleEmpty();

        @Nullable Resource<Image> itemPotionBottleSplash();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemQuiver();

        @Nullable Resource<Image> itemRecord11();

        @Nullable Resource<Image> itemRecord13();

        @Nullable Resource<Image> itemRecordBlocks();

        @Nullable Resource<Image> itemRecordCat();

        @Nullable Resource<Image> itemRecordChirp();

        @Nullable Resource<Image> itemRecordFar();

        @Nullable Resource<Image> itemRecordMall();

        @Nullable Resource<Image> itemRecordMellohi();

        @Nullable Resource<Image> itemRecordStal();

        @Nullable Resource<Image> itemRecordStrad();

        @Nullable Resource<Image> itemRecordWait();

        @Nullable Resource<Image> itemRecordWard();

        @Nullable Resource<Image> itemRedstoneDust();

        @Nullable Resource<Image> itemReeds();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRottenFlesh();

        @Nullable Resource<Image> itemRuby();

        @Nullable Resource<Image> itemSaddle();

        @Nullable Resource<Image> itemSeedsMelon();

        @Nullable Resource<Image> itemSeedsPumpkin();

        @Nullable Resource<Image> itemSeedsWheat();

        @Nullable Resource<Image> itemShears();

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSkullCreeper();

        @Nullable Resource<Image> itemSkullSkeleton();

        @Nullable Resource<Image> itemSkullSteve();

        @Nullable Resource<Image> itemSkullWither();

        @Nullable Resource<Image> itemSkullZombie();

        @Nullable Resource<Image> itemSlimeball();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpiderEyeFermented();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWoodAxe();

        @Nullable Resource<Image> itemWoodHoe();

        @Nullable Resource<Image> itemWoodPickaxe();

        @Nullable Resource<Image> itemWoodShovel();

        @Nullable Resource<Image> itemWoodSword();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscVignette();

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

        @Nullable Resource<Image> paintingPaintingsKristofferZetterstrand();

        @Nullable Resource<Image> particleFootprint();

        @Nullable Resource<Image> particleParticles();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft150Platform.Models {

        @Nullable Resource<Model> blockBlackCarpet();

        @Nullable Resource<Model> blockBlackTerracotta();

        @Nullable Resource<Model> blockBlueCarpet();

        @Nullable Resource<Model> blockBlueTerracotta();

        @Nullable Resource<Model> blockBrownCarpet();

        @Nullable Resource<Model> blockBrownTerracotta();

        @Nullable Resource<Model> blockCoalBlock();

        @Nullable Resource<Model> blockCyanCarpet();

        @Nullable Resource<Model> blockCyanTerracotta();

        @Nullable Resource<Model> blockGrayCarpet();

        @Nullable Resource<Model> blockGrayTerracotta();

        @Nullable Resource<Model> blockGreenCarpet();

        @Nullable Resource<Model> blockGreenTerracotta();

        @Nullable Resource<Model> blockHayBlock();

        @Nullable Resource<Model> blockLightBlueCarpet();

        @Nullable Resource<Model> blockLightBlueTerracotta();

        @Nullable Resource<Model> blockLightGrayCarpet();

        @Nullable Resource<Model> blockLightGrayTerracotta();

        @Nullable Resource<Model> blockLimeCarpet();

        @Nullable Resource<Model> blockLimeTerracotta();

        @Nullable Resource<Model> blockMagentaCarpet();

        @Nullable Resource<Model> blockMagentaTerracotta();

        @Nullable Resource<Model> blockOrangeCarpet();

        @Nullable Resource<Model> blockOrangeTerracotta();

        @Nullable Resource<Model> blockPinkCarpet();

        @Nullable Resource<Model> blockPinkTerracotta();

        @Nullable Resource<Model> blockPurpleCarpet();

        @Nullable Resource<Model> blockPurpleTerracotta();

        @Nullable Resource<Model> blockRedCarpet();

        @Nullable Resource<Model> blockRedTerracotta();

        @Nullable Resource<Model> blockTerracotta();

        @Nullable Resource<Model> blockWhiteCarpet();

        @Nullable Resource<Model> blockWhiteTerracotta();

        @Nullable Resource<Model> blockYellowCarpet();

        @Nullable Resource<Model> blockYellowTerracotta();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackTerracotta();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueTerracotta();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownTerracotta();

        @Nullable Resource<Model> itemCoalBlock();

        @Nullable Resource<Model> itemCyanCarpet();

        @Nullable Resource<Model> itemCyanTerracotta();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGrayCarpet();

        @Nullable Resource<Model> itemGrayTerracotta();

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenTerracotta();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHorseSpawnEgg();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLightBlueCarpet();

        @Nullable Resource<Model> itemLightBlueTerracotta();

        @Nullable Resource<Model> itemLightGrayCarpet();

        @Nullable Resource<Model> itemLightGrayTerracotta();

        @Nullable Resource<Model> itemLimeCarpet();

        @Nullable Resource<Model> itemLimeTerracotta();

        @Nullable Resource<Model> itemMagentaCarpet();

        @Nullable Resource<Model> itemMagentaTerracotta();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemOrangeCarpet();

        @Nullable Resource<Model> itemOrangeTerracotta();

        @Nullable Resource<Model> itemPinkCarpet();

        @Nullable Resource<Model> itemPinkTerracotta();

        @Nullable Resource<Model> itemPurpleCarpet();

        @Nullable Resource<Model> itemPurpleTerracotta();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedTerracotta();

        @Nullable Resource<Model> itemTerracotta();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteTerracotta();

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowTerracotta();

    }

    @ApiStatus.NonExtendable
    interface Languages {

        @Nullable Resource<Language> afZa();

        @Nullable Resource<Language> arSa();

        @Nullable Resource<Language> bgBg();

        @Nullable Resource<Language> caEs();

        @Nullable Resource<Language> csCz();

        @Nullable Resource<Language> cyGb();

        @Nullable Resource<Language> daDk();

        @Nullable Resource<Language> deDe();

        @Nullable Resource<Language> elGr();

        @Nullable Resource<Language> enAu();

        @Nullable Resource<Language> enCa();

        @Nullable Resource<Language> enGb();

        @Nullable Resource<Language> enPt();

        @Nullable Resource<Language> enUs();

        @Nullable Resource<Language> eoUy();

        @Nullable Resource<Language> esAr();

        @Nullable Resource<Language> esEs();

        @Nullable Resource<Language> esMx();

        @Nullable Resource<Language> esUy();

        @Nullable Resource<Language> esVe();

        @Nullable Resource<Language> etEe();

        @Nullable Resource<Language> euEs();

        @Nullable Resource<Language> faIr();

        @Nullable Resource<Language> fiFi();

        @Nullable Resource<Language> filPh();

        @Nullable Resource<Language> frCa();

        @Nullable Resource<Language> frFr();

        @Nullable Resource<Language> gaIe();

        @Nullable Resource<Language> glEs();

        @Nullable Resource<Language> heIl();

        @Nullable Resource<Language> hiIn();

        @Nullable Resource<Language> hrHr();

        @Nullable Resource<Language> huHu();

        @Nullable Resource<Language> hyAm();

        @Nullable Resource<Language> idId();

        @Nullable Resource<Language> isIs();

        @Nullable Resource<Language> itIt();

        @Nullable Resource<Language> jaJp();

        @Nullable Resource<Language> kaGe();

        @Nullable Resource<Language> koKr();

        @Nullable Resource<Language> kwGb();

        @Nullable Resource<Language> laLa();

        @Nullable Resource<Language> lbLu();

        @Nullable Resource<Language> ltLt();

        @Nullable Resource<Language> lvLv();

        @Nullable Resource<Language> msMy();

        @Nullable Resource<Language> mtMt();

        @Nullable Resource<Language> nlNl();

        @Nullable Resource<Language> nnNo();

        @Nullable Resource<Language> noNo();

        @Nullable Resource<Language> ocFr();

        @Nullable Resource<Language> plPl();

        @Nullable Resource<Language> ptBr();

        @Nullable Resource<Language> ptPt();

        @Nullable Resource<Language> qyaAa();

        @Nullable Resource<Language> roRo();

        @Nullable Resource<Language> ruRu();

        @Nullable Resource<Language> skSk();

        @Nullable Resource<Language> slSi();

        @Nullable Resource<Language> srSp();

        @Nullable Resource<Language> svSe();

        @Nullable Resource<Language> thTh();

        @Nullable Resource<Language> tlhAa();

        @Nullable Resource<Language> trTr();

        @Nullable Resource<Language> ukUa();

        @Nullable Resource<Language> viVn();

        @Nullable Resource<Language> zhCn();

        @Nullable Resource<Language> zhTw();

    }

}
