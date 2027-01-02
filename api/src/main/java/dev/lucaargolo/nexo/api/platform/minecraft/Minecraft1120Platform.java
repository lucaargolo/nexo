package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1120Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1110Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1110Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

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

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1110Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> blackConcrete();

        @NotNull Feature.Identity<BlockBase> blackConcretePowder();

        @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> blueConcrete();

        @NotNull Feature.Identity<BlockBase> blueConcretePowder();

        @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> brownConcrete();

        @NotNull Feature.Identity<BlockBase> brownConcretePowder();

        @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> cyanConcrete();

        @NotNull Feature.Identity<BlockBase> cyanConcretePowder();

        @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> grayConcrete();

        @NotNull Feature.Identity<BlockBase> grayConcretePowder();

        @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> greenConcrete();

        @NotNull Feature.Identity<BlockBase> greenConcretePowder();

        @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightBlueConcrete();

        @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayConcrete();

        @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<BlockBase> limeConcrete();

        @NotNull Feature.Identity<BlockBase> limeConcretePowder();

        @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> magentaConcrete();

        @NotNull Feature.Identity<BlockBase> magentaConcretePowder();

        @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> orangeConcrete();

        @NotNull Feature.Identity<BlockBase> orangeConcretePowder();

        @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkConcrete();

        @NotNull Feature.Identity<BlockBase> pinkConcretePowder();

        @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> purpleConcrete();

        @NotNull Feature.Identity<BlockBase> purpleConcretePowder();

        @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> redConcrete();

        @NotNull Feature.Identity<BlockBase> redConcretePowder();

        @NotNull Feature.Identity<BlockBase> redGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> whiteConcrete();

        @NotNull Feature.Identity<BlockBase> whiteConcretePowder();

        @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> yellowConcrete();

        @NotNull Feature.Identity<BlockBase> yellowConcretePowder();

        @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1110Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackBed();

        @NotNull Feature.Identity<ItemBase> blackConcrete();

        @NotNull Feature.Identity<ItemBase> blackConcretePowder();

        @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blueBed();

        @NotNull Feature.Identity<ItemBase> blueConcrete();

        @NotNull Feature.Identity<ItemBase> blueConcretePowder();

        @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> brownBed();

        @NotNull Feature.Identity<ItemBase> brownConcrete();

        @NotNull Feature.Identity<ItemBase> brownConcretePowder();

        @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanBed();

        @NotNull Feature.Identity<ItemBase> cyanConcrete();

        @NotNull Feature.Identity<ItemBase> cyanConcretePowder();

        @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> grayBed();

        @NotNull Feature.Identity<ItemBase> grayConcrete();

        @NotNull Feature.Identity<ItemBase> grayConcretePowder();

        @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> greenBed();

        @NotNull Feature.Identity<ItemBase> greenConcrete();

        @NotNull Feature.Identity<ItemBase> greenConcretePowder();

        @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> ironNugget();

        @NotNull Feature.Identity<ItemBase> knowledgeBook();

        @NotNull Feature.Identity<ItemBase> lightBlueBed();

        @NotNull Feature.Identity<ItemBase> lightBlueConcrete();

        @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayBed();

        @NotNull Feature.Identity<ItemBase> lightGrayConcrete();

        @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> limeBed();

        @NotNull Feature.Identity<ItemBase> limeConcrete();

        @NotNull Feature.Identity<ItemBase> limeConcretePowder();

        @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaBed();

        @NotNull Feature.Identity<ItemBase> magentaConcrete();

        @NotNull Feature.Identity<ItemBase> magentaConcretePowder();

        @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeBed();

        @NotNull Feature.Identity<ItemBase> orangeConcrete();

        @NotNull Feature.Identity<ItemBase> orangeConcretePowder();

        @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkBed();

        @NotNull Feature.Identity<ItemBase> pinkConcrete();

        @NotNull Feature.Identity<ItemBase> pinkConcretePowder();

        @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleBed();

        @NotNull Feature.Identity<ItemBase> purpleConcrete();

        @NotNull Feature.Identity<ItemBase> purpleConcretePowder();

        @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> redConcrete();

        @NotNull Feature.Identity<ItemBase> redConcretePowder();

        @NotNull Feature.Identity<ItemBase> redGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteBed();

        @NotNull Feature.Identity<ItemBase> whiteConcrete();

        @NotNull Feature.Identity<ItemBase> whiteConcretePowder();

        @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowBed();

        @NotNull Feature.Identity<ItemBase> yellowConcrete();

        @NotNull Feature.Identity<ItemBase> yellowConcretePowder();

        @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta();

    }

    @ApiStatus.NonExtendable
    interface ItemCategories extends Minecraft131Platform.ItemCategories {

        @NotNull Feature.Identity<ItemCategoryBase> hotbar();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1110Platform.Entities {

        @NotNull Feature.Identity<EntityBase> illusioner();

        @NotNull Feature.Identity<EntityBase> parrot();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft1110Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn();

        @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBell();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockChime();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater();

        @NotNull Feature.Identity<SoundBase> entityEnderEyeDeath();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberRetrieve();

        @NotNull Feature.Identity<SoundBase> entityIllusionerAmbient();

        @NotNull Feature.Identity<SoundBase> entityIllusionerCastSpell();

        @NotNull Feature.Identity<SoundBase> entityIllusionerDeath();

        @NotNull Feature.Identity<SoundBase> entityIllusionerHurt();

        @NotNull Feature.Identity<SoundBase> entityIllusionerMirrorMove();

        @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareBlindness();

        @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareMirror();

        @NotNull Feature.Identity<SoundBase> entityParrotAmbient();

        @NotNull Feature.Identity<SoundBase> entityParrotDeath();

        @NotNull Feature.Identity<SoundBase> entityParrotEat();

        @NotNull Feature.Identity<SoundBase> entityParrotFly();

        @NotNull Feature.Identity<SoundBase> entityParrotHurt();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube();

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

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtDrown();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete();

        @NotNull Feature.Identity<SoundBase> uiToastIn();

        @NotNull Feature.Identity<SoundBase> uiToastOut();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft1110Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksBlackConcrete();

        @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlueConcrete();

        @NotNull Feature.Identity<LootBase> blocksBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBrownConcrete();

        @NotNull Feature.Identity<LootBase> blocksBrownConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBrownGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanConcrete();

        @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenConcrete();

        @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLimeConcrete();

        @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcrete();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcrete();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkConcrete();

        @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcrete();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedConcrete();

        @NotNull Feature.Identity<LootBase> blocksRedConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcrete();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowConcrete();

        @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> entitiesParrot();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1102Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> endGatewayReturn();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1110Platform.Commands {

        @NotNull Feature.Identity<CommandBase> advancement();

        @NotNull Feature.Identity<CommandBase> function();

        @NotNull Feature.Identity<CommandBase> recipe();

        @NotNull Feature.Identity<CommandBase> reload();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft191Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericFlyingSpeed();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAnvilBase();

        @Nullable Resource<Image> blockAnvilTopDamaged0();

        @Nullable Resource<Image> blockAnvilTopDamaged1();

        @Nullable Resource<Image> blockAnvilTopDamaged2();

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedrock();

        @Nullable Resource<Image> blockBeetrootsStage0();

        @Nullable Resource<Image> blockBeetrootsStage1();

        @Nullable Resource<Image> blockBeetrootsStage2();

        @Nullable Resource<Image> blockBeetrootsStage3();

        @Nullable Resource<Image> blockBoneBlockSide();

        @Nullable Resource<Image> blockBoneBlockTop();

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

        @Nullable Resource<Image> blockChainCommandBlockBack();

        @Nullable Resource<Image> blockChainCommandBlockConditional();

        @Nullable Resource<Image> blockChainCommandBlockFront();

        @Nullable Resource<Image> blockChainCommandBlockSide();

        @Nullable Resource<Image> blockChorusFlower();

        @Nullable Resource<Image> blockChorusFlowerDead();

        @Nullable Resource<Image> blockChorusPlant();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCoarseDirt();

        @Nullable Resource<Image> blockCobblestone();

        @Nullable Resource<Image> blockCobblestoneMossy();

        @Nullable Resource<Image> blockCocoaStage0();

        @Nullable Resource<Image> blockCocoaStage1();

        @Nullable Resource<Image> blockCocoaStage2();

        @Nullable Resource<Image> blockCommandBlockBack();

        @Nullable Resource<Image> blockCommandBlockConditional();

        @Nullable Resource<Image> blockCommandBlockFront();

        @Nullable Resource<Image> blockCommandBlockSide();

        @Nullable Resource<Image> blockComparatorOff();

        @Nullable Resource<Image> blockComparatorOn();

        @Nullable Resource<Image> blockConcreteBlack();

        @Nullable Resource<Image> blockConcreteBlue();

        @Nullable Resource<Image> blockConcreteBrown();

        @Nullable Resource<Image> blockConcreteCyan();

        @Nullable Resource<Image> blockConcreteGray();

        @Nullable Resource<Image> blockConcreteGreen();

        @Nullable Resource<Image> blockConcreteLightBlue();

        @Nullable Resource<Image> blockConcreteLime();

        @Nullable Resource<Image> blockConcreteMagenta();

        @Nullable Resource<Image> blockConcreteOrange();

        @Nullable Resource<Image> blockConcretePink();

        @Nullable Resource<Image> blockConcretePowderBlack();

        @Nullable Resource<Image> blockConcretePowderBlue();

        @Nullable Resource<Image> blockConcretePowderBrown();

        @Nullable Resource<Image> blockConcretePowderCyan();

        @Nullable Resource<Image> blockConcretePowderGray();

        @Nullable Resource<Image> blockConcretePowderGreen();

        @Nullable Resource<Image> blockConcretePowderLightBlue();

        @Nullable Resource<Image> blockConcretePowderLime();

        @Nullable Resource<Image> blockConcretePowderMagenta();

        @Nullable Resource<Image> blockConcretePowderOrange();

        @Nullable Resource<Image> blockConcretePowderPink();

        @Nullable Resource<Image> blockConcretePowderPurple();

        @Nullable Resource<Image> blockConcretePowderRed();

        @Nullable Resource<Image> blockConcretePowderSilver();

        @Nullable Resource<Image> blockConcretePowderWhite();

        @Nullable Resource<Image> blockConcretePowderYellow();

        @Nullable Resource<Image> blockConcretePurple();

        @Nullable Resource<Image> blockConcreteRed();

        @Nullable Resource<Image> blockConcreteSilver();

        @Nullable Resource<Image> blockConcreteWhite();

        @Nullable Resource<Image> blockConcreteYellow();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockDaylightDetectorInvertedTop();

        @Nullable Resource<Image> blockDaylightDetectorSide();

        @Nullable Resource<Image> blockDaylightDetectorTop();

        @Nullable Resource<Image> blockDeadbush();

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

        @Nullable Resource<Image> blockDiamondBlock();

        @Nullable Resource<Image> blockDiamondOre();

        @Nullable Resource<Image> blockDirt();

        @Nullable Resource<Image> blockDirtPodzolSide();

        @Nullable Resource<Image> blockDirtPodzolTop();

        @Nullable Resource<Image> blockDispenserFrontHorizontal();

        @Nullable Resource<Image> blockDispenserFrontVertical();

        @Nullable Resource<Image> blockDoorAcaciaLower();

        @Nullable Resource<Image> blockDoorAcaciaUpper();

        @Nullable Resource<Image> blockDoorBirchLower();

        @Nullable Resource<Image> blockDoorBirchUpper();

        @Nullable Resource<Image> blockDoorDarkOakLower();

        @Nullable Resource<Image> blockDoorDarkOakUpper();

        @Nullable Resource<Image> blockDoorIronLower();

        @Nullable Resource<Image> blockDoorIronUpper();

        @Nullable Resource<Image> blockDoorJungleLower();

        @Nullable Resource<Image> blockDoorJungleUpper();

        @Nullable Resource<Image> blockDoorSpruceLower();

        @Nullable Resource<Image> blockDoorSpruceUpper();

        @Nullable Resource<Image> blockDoorWoodLower();

        @Nullable Resource<Image> blockDoorWoodUpper();

        @Nullable Resource<Image> blockDoublePlantFernBottom();

        @Nullable Resource<Image> blockDoublePlantFernTop();

        @Nullable Resource<Image> blockDoublePlantGrassBottom();

        @Nullable Resource<Image> blockDoublePlantGrassTop();

        @Nullable Resource<Image> blockDoublePlantPaeoniaBottom();

        @Nullable Resource<Image> blockDoublePlantPaeoniaTop();

        @Nullable Resource<Image> blockDoublePlantRoseBottom();

        @Nullable Resource<Image> blockDoublePlantRoseTop();

        @Nullable Resource<Image> blockDoublePlantSunflowerBack();

        @Nullable Resource<Image> blockDoublePlantSunflowerBottom();

        @Nullable Resource<Image> blockDoublePlantSunflowerFront();

        @Nullable Resource<Image> blockDoublePlantSunflowerTop();

        @Nullable Resource<Image> blockDoublePlantSyringaBottom();

        @Nullable Resource<Image> blockDoublePlantSyringaTop();

        @Nullable Resource<Image> blockDragonEgg();

        @Nullable Resource<Image> blockDropperFrontHorizontal();

        @Nullable Resource<Image> blockDropperFrontVertical();

        @Nullable Resource<Image> blockEmeraldBlock();

        @Nullable Resource<Image> blockEmeraldOre();

        @Nullable Resource<Image> blockEnchantingTableBottom();

        @Nullable Resource<Image> blockEnchantingTableSide();

        @Nullable Resource<Image> blockEnchantingTableTop();

        @Nullable Resource<Image> blockEndBricks();

        @Nullable Resource<Image> blockEndRod();

        @Nullable Resource<Image> blockEndStone();

        @Nullable Resource<Image> blockEndframeEye();

        @Nullable Resource<Image> blockEndframeSide();

        @Nullable Resource<Image> blockEndframeTop();

        @Nullable Resource<Image> blockFarmlandDry();

        @Nullable Resource<Image> blockFarmlandWet();

        @Nullable Resource<Image> blockFern();

        @Nullable Resource<Image> blockFireLayer0();

        @Nullable Resource<Image> blockFireLayer1();

        @Nullable Resource<Image> blockFlowerAllium();

        @Nullable Resource<Image> blockFlowerBlueOrchid();

        @Nullable Resource<Image> blockFlowerDandelion();

        @Nullable Resource<Image> blockFlowerHoustonia();

        @Nullable Resource<Image> blockFlowerOxeyeDaisy();

        @Nullable Resource<Image> blockFlowerPaeonia();

        @Nullable Resource<Image> blockFlowerPot();

        @Nullable Resource<Image> blockFlowerRose();

        @Nullable Resource<Image> blockFlowerTulipOrange();

        @Nullable Resource<Image> blockFlowerTulipPink();

        @Nullable Resource<Image> blockFlowerTulipRed();

        @Nullable Resource<Image> blockFlowerTulipWhite();

        @Nullable Resource<Image> blockFrostedIce0();

        @Nullable Resource<Image> blockFrostedIce1();

        @Nullable Resource<Image> blockFrostedIce2();

        @Nullable Resource<Image> blockFrostedIce3();

        @Nullable Resource<Image> blockFurnaceFrontOff();

        @Nullable Resource<Image> blockFurnaceFrontOn();

        @Nullable Resource<Image> blockFurnaceSide();

        @Nullable Resource<Image> blockFurnaceTop();

        @Nullable Resource<Image> blockGlass();

        @Nullable Resource<Image> blockGlassBlack();

        @Nullable Resource<Image> blockGlassBlue();

        @Nullable Resource<Image> blockGlassBrown();

        @Nullable Resource<Image> blockGlassCyan();

        @Nullable Resource<Image> blockGlassGray();

        @Nullable Resource<Image> blockGlassGreen();

        @Nullable Resource<Image> blockGlassLightBlue();

        @Nullable Resource<Image> blockGlassLime();

        @Nullable Resource<Image> blockGlassMagenta();

        @Nullable Resource<Image> blockGlassOrange();

        @Nullable Resource<Image> blockGlassPaneTop();

        @Nullable Resource<Image> blockGlassPaneTopBlack();

        @Nullable Resource<Image> blockGlassPaneTopBlue();

        @Nullable Resource<Image> blockGlassPaneTopBrown();

        @Nullable Resource<Image> blockGlassPaneTopCyan();

        @Nullable Resource<Image> blockGlassPaneTopGray();

        @Nullable Resource<Image> blockGlassPaneTopGreen();

        @Nullable Resource<Image> blockGlassPaneTopLightBlue();

        @Nullable Resource<Image> blockGlassPaneTopLime();

        @Nullable Resource<Image> blockGlassPaneTopMagenta();

        @Nullable Resource<Image> blockGlassPaneTopOrange();

        @Nullable Resource<Image> blockGlassPaneTopPink();

        @Nullable Resource<Image> blockGlassPaneTopPurple();

        @Nullable Resource<Image> blockGlassPaneTopRed();

        @Nullable Resource<Image> blockGlassPaneTopSilver();

        @Nullable Resource<Image> blockGlassPaneTopWhite();

        @Nullable Resource<Image> blockGlassPaneTopYellow();

        @Nullable Resource<Image> blockGlassPink();

        @Nullable Resource<Image> blockGlassPurple();

        @Nullable Resource<Image> blockGlassRed();

        @Nullable Resource<Image> blockGlassSilver();

        @Nullable Resource<Image> blockGlassWhite();

        @Nullable Resource<Image> blockGlassYellow();

        @Nullable Resource<Image> blockGlazedTerracottaBlack();

        @Nullable Resource<Image> blockGlazedTerracottaBlue();

        @Nullable Resource<Image> blockGlazedTerracottaBrown();

        @Nullable Resource<Image> blockGlazedTerracottaCyan();

        @Nullable Resource<Image> blockGlazedTerracottaGray();

        @Nullable Resource<Image> blockGlazedTerracottaGreen();

        @Nullable Resource<Image> blockGlazedTerracottaLightBlue();

        @Nullable Resource<Image> blockGlazedTerracottaLime();

        @Nullable Resource<Image> blockGlazedTerracottaMagenta();

        @Nullable Resource<Image> blockGlazedTerracottaOrange();

        @Nullable Resource<Image> blockGlazedTerracottaPink();

        @Nullable Resource<Image> blockGlazedTerracottaPurple();

        @Nullable Resource<Image> blockGlazedTerracottaRed();

        @Nullable Resource<Image> blockGlazedTerracottaSilver();

        @Nullable Resource<Image> blockGlazedTerracottaWhite();

        @Nullable Resource<Image> blockGlazedTerracottaYellow();

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

        @Nullable Resource<Image> blockGrassPathSide();

        @Nullable Resource<Image> blockGrassPathTop();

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

        @Nullable Resource<Image> blockIcePacked();

        @Nullable Resource<Image> blockIronBars();

        @Nullable Resource<Image> blockIronBlock();

        @Nullable Resource<Image> blockIronOre();

        @Nullable Resource<Image> blockIronTrapdoor();

        @Nullable Resource<Image> blockItemframeBackground();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLeavesAcacia();

        @Nullable Resource<Image> blockLeavesBigOak();

        @Nullable Resource<Image> blockLeavesBirch();

        @Nullable Resource<Image> blockLeavesJungle();

        @Nullable Resource<Image> blockLeavesOak();

        @Nullable Resource<Image> blockLeavesSpruce();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLogAcacia();

        @Nullable Resource<Image> blockLogAcaciaTop();

        @Nullable Resource<Image> blockLogBigOak();

        @Nullable Resource<Image> blockLogBigOakTop();

        @Nullable Resource<Image> blockLogBirch();

        @Nullable Resource<Image> blockLogBirchTop();

        @Nullable Resource<Image> blockLogJungle();

        @Nullable Resource<Image> blockLogJungleTop();

        @Nullable Resource<Image> blockLogOak();

        @Nullable Resource<Image> blockLogOakTop();

        @Nullable Resource<Image> blockLogSpruce();

        @Nullable Resource<Image> blockLogSpruceTop();

        @Nullable Resource<Image> blockMagma();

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

        @Nullable Resource<Image> blockNetherWartBlock();

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

        @Nullable Resource<Image> blockNetherrack();

        @Nullable Resource<Image> blockNoteblock();

        @Nullable Resource<Image> blockObserverBack();

        @Nullable Resource<Image> blockObserverBackLit();

        @Nullable Resource<Image> blockObserverFront();

        @Nullable Resource<Image> blockObserverSide();

        @Nullable Resource<Image> blockObserverTop();

        @Nullable Resource<Image> blockObsidian();

        @Nullable Resource<Image> blockPistonBottom();

        @Nullable Resource<Image> blockPistonInner();

        @Nullable Resource<Image> blockPistonSide();

        @Nullable Resource<Image> blockPistonTopNormal();

        @Nullable Resource<Image> blockPistonTopSticky();

        @Nullable Resource<Image> blockPlanksAcacia();

        @Nullable Resource<Image> blockPlanksBigOak();

        @Nullable Resource<Image> blockPlanksBirch();

        @Nullable Resource<Image> blockPlanksJungle();

        @Nullable Resource<Image> blockPlanksOak();

        @Nullable Resource<Image> blockPlanksSpruce();

        @Nullable Resource<Image> blockPortal();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPrismarineBricks();

        @Nullable Resource<Image> blockPrismarineDark();

        @Nullable Resource<Image> blockPrismarineRough();

        @Nullable Resource<Image> blockPumpkinFaceOff();

        @Nullable Resource<Image> blockPumpkinFaceOn();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStemConnected();

        @Nullable Resource<Image> blockPumpkinStemDisconnected();

        @Nullable Resource<Image> blockPumpkinTop();

        @Nullable Resource<Image> blockPurpurBlock();

        @Nullable Resource<Image> blockPurpurPillar();

        @Nullable Resource<Image> blockPurpurPillarTop();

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

        @Nullable Resource<Image> blockRedNetherBrick();

        @Nullable Resource<Image> blockRedSand();

        @Nullable Resource<Image> blockRedSandstoneBottom();

        @Nullable Resource<Image> blockRedSandstoneCarved();

        @Nullable Resource<Image> blockRedSandstoneNormal();

        @Nullable Resource<Image> blockRedSandstoneSmooth();

        @Nullable Resource<Image> blockRedSandstoneTop();

        @Nullable Resource<Image> blockRedstoneBlock();

        @Nullable Resource<Image> blockRedstoneDustDot();

        @Nullable Resource<Image> blockRedstoneDustLine0();

        @Nullable Resource<Image> blockRedstoneDustLine1();

        @Nullable Resource<Image> blockRedstoneDustOverlay();

        @Nullable Resource<Image> blockRedstoneLampOff();

        @Nullable Resource<Image> blockRedstoneLampOn();

        @Nullable Resource<Image> blockRedstoneOre();

        @Nullable Resource<Image> blockRedstoneTorchOff();

        @Nullable Resource<Image> blockRedstoneTorchOn();

        @Nullable Resource<Image> blockReeds();

        @Nullable Resource<Image> blockRepeaterOff();

        @Nullable Resource<Image> blockRepeaterOn();

        @Nullable Resource<Image> blockRepeatingCommandBlockBack();

        @Nullable Resource<Image> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Image> blockRepeatingCommandBlockFront();

        @Nullable Resource<Image> blockRepeatingCommandBlockSide();

        @Nullable Resource<Image> blockSand();

        @Nullable Resource<Image> blockSandstoneBottom();

        @Nullable Resource<Image> blockSandstoneCarved();

        @Nullable Resource<Image> blockSandstoneNormal();

        @Nullable Resource<Image> blockSandstoneSmooth();

        @Nullable Resource<Image> blockSandstoneTop();

        @Nullable Resource<Image> blockSaplingAcacia();

        @Nullable Resource<Image> blockSaplingBirch();

        @Nullable Resource<Image> blockSaplingJungle();

        @Nullable Resource<Image> blockSaplingOak();

        @Nullable Resource<Image> blockSaplingRoofedOak();

        @Nullable Resource<Image> blockSaplingSpruce();

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockShulkerTopBlack();

        @Nullable Resource<Image> blockShulkerTopBlue();

        @Nullable Resource<Image> blockShulkerTopBrown();

        @Nullable Resource<Image> blockShulkerTopCyan();

        @Nullable Resource<Image> blockShulkerTopGray();

        @Nullable Resource<Image> blockShulkerTopGreen();

        @Nullable Resource<Image> blockShulkerTopLightBlue();

        @Nullable Resource<Image> blockShulkerTopLime();

        @Nullable Resource<Image> blockShulkerTopMagenta();

        @Nullable Resource<Image> blockShulkerTopOrange();

        @Nullable Resource<Image> blockShulkerTopPink();

        @Nullable Resource<Image> blockShulkerTopPurple();

        @Nullable Resource<Image> blockShulkerTopRed();

        @Nullable Resource<Image> blockShulkerTopSilver();

        @Nullable Resource<Image> blockShulkerTopWhite();

        @Nullable Resource<Image> blockShulkerTopYellow();

        @Nullable Resource<Image> blockSlime();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockSpongeWet();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneAndesite();

        @Nullable Resource<Image> blockStoneAndesiteSmooth();

        @Nullable Resource<Image> blockStoneDiorite();

        @Nullable Resource<Image> blockStoneDioriteSmooth();

        @Nullable Resource<Image> blockStoneGranite();

        @Nullable Resource<Image> blockStoneGraniteSmooth();

        @Nullable Resource<Image> blockStoneSlabSide();

        @Nullable Resource<Image> blockStoneSlabTop();

        @Nullable Resource<Image> blockStonebrick();

        @Nullable Resource<Image> blockStonebrickCarved();

        @Nullable Resource<Image> blockStonebrickCracked();

        @Nullable Resource<Image> blockStonebrickMossy();

        @Nullable Resource<Image> blockStructureBlock();

        @Nullable Resource<Image> blockStructureBlockCorner();

        @Nullable Resource<Image> blockStructureBlockData();

        @Nullable Resource<Image> blockStructureBlockLoad();

        @Nullable Resource<Image> blockStructureBlockSave();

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

        @Nullable Resource<Image> blockWaterOverlay();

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

        @Nullable Resource<Image> entityBedLime();

        @Nullable Resource<Image> entityBedMagenta();

        @Nullable Resource<Image> entityBedOrange();

        @Nullable Resource<Image> entityBedPink();

        @Nullable Resource<Image> entityBedPurple();

        @Nullable Resource<Image> entityBedRed();

        @Nullable Resource<Image> entityBedSilver();

        @Nullable Resource<Image> entityBedWhite();

        @Nullable Resource<Image> entityBedYellow();

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoatBoatAcacia();

        @Nullable Resource<Image> entityBoatBoatBirch();

        @Nullable Resource<Image> entityBoatBoatDarkoak();

        @Nullable Resource<Image> entityBoatBoatJungle();

        @Nullable Resource<Image> entityBoatBoatOak();

        @Nullable Resource<Image> entityBoatBoatSpruce();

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

        @Nullable Resource<Image> entityElytra();

        @Nullable Resource<Image> entityEnchantingTableBook();

        @Nullable Resource<Image> entityEndGatewayBeam();

        @Nullable Resource<Image> entityEndPortal();

        @Nullable Resource<Image> entityEndercrystalEndercrystal();

        @Nullable Resource<Image> entityEndercrystalEndercrystalBeam();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEnderdragonDragonFireball();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityEndermite();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityExplosion();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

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

        @Nullable Resource<Image> entityIllagerEvoker();

        @Nullable Resource<Image> entityIllagerFangs();

        @Nullable Resource<Image> entityIllagerIllusionist();

        @Nullable Resource<Image> entityIllagerVex();

        @Nullable Resource<Image> entityIllagerVexCharging();

        @Nullable Resource<Image> entityIllagerVindicator();

        @Nullable Resource<Image> entityIronGolem();

        @Nullable Resource<Image> entityLeadKnot();

        @Nullable Resource<Image> entityLlamaDecorDecorBlack();

        @Nullable Resource<Image> entityLlamaDecorDecorBlue();

        @Nullable Resource<Image> entityLlamaDecorDecorBrown();

        @Nullable Resource<Image> entityLlamaDecorDecorCyan();

        @Nullable Resource<Image> entityLlamaDecorDecorGray();

        @Nullable Resource<Image> entityLlamaDecorDecorGreen();

        @Nullable Resource<Image> entityLlamaDecorDecorLightBlue();

        @Nullable Resource<Image> entityLlamaDecorDecorLime();

        @Nullable Resource<Image> entityLlamaDecorDecorMagenta();

        @Nullable Resource<Image> entityLlamaDecorDecorOrange();

        @Nullable Resource<Image> entityLlamaDecorDecorPink();

        @Nullable Resource<Image> entityLlamaDecorDecorPurple();

        @Nullable Resource<Image> entityLlamaDecorDecorRed();

        @Nullable Resource<Image> entityLlamaDecorDecorSilver();

        @Nullable Resource<Image> entityLlamaDecorDecorWhite();

        @Nullable Resource<Image> entityLlamaDecorDecorYellow();

        @Nullable Resource<Image> entityLlamaLlama();

        @Nullable Resource<Image> entityLlamaLlamaBrown();

        @Nullable Resource<Image> entityLlamaLlamaCreamy();

        @Nullable Resource<Image> entityLlamaLlamaGray();

        @Nullable Resource<Image> entityLlamaLlamaWhite();

        @Nullable Resource<Image> entityLlamaSpit();

        @Nullable Resource<Image> entityMinecart();

        @Nullable Resource<Image> entityParrotParrotBlue();

        @Nullable Resource<Image> entityParrotParrotGreen();

        @Nullable Resource<Image> entityParrotParrotGrey();

        @Nullable Resource<Image> entityParrotParrotRedBlue();

        @Nullable Resource<Image> entityParrotParrotYellowBlue();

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

        @Nullable Resource<Image> entityShulkerShulkerBlack();

        @Nullable Resource<Image> entityShulkerShulkerBlue();

        @Nullable Resource<Image> entityShulkerShulkerBrown();

        @Nullable Resource<Image> entityShulkerShulkerCyan();

        @Nullable Resource<Image> entityShulkerShulkerGray();

        @Nullable Resource<Image> entityShulkerShulkerGreen();

        @Nullable Resource<Image> entityShulkerShulkerLightBlue();

        @Nullable Resource<Image> entityShulkerShulkerLime();

        @Nullable Resource<Image> entityShulkerShulkerMagenta();

        @Nullable Resource<Image> entityShulkerShulkerOrange();

        @Nullable Resource<Image> entityShulkerShulkerPink();

        @Nullable Resource<Image> entityShulkerShulkerPurple();

        @Nullable Resource<Image> entityShulkerShulkerRed();

        @Nullable Resource<Image> entityShulkerShulkerSilver();

        @Nullable Resource<Image> entityShulkerShulkerWhite();

        @Nullable Resource<Image> entityShulkerShulkerYellow();

        @Nullable Resource<Image> entityShulkerSpark();

        @Nullable Resource<Image> entitySign();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonStray();

        @Nullable Resource<Image> entitySkeletonStrayOverlay();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnowman();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquid();

        @Nullable Resource<Image> entitySteve();

        @Nullable Resource<Image> entitySweep();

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

        @Nullable Resource<Image> entityZombieHusk();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieVillager();

        @Nullable Resource<Image> entityZombiePigman();

        @Nullable Resource<Image> entityZombieVillagerZombieButcher();

        @Nullable Resource<Image> entityZombieVillagerZombieFarmer();

        @Nullable Resource<Image> entityZombieVillagerZombieLibrarian();

        @Nullable Resource<Image> entityZombieVillagerZombiePriest();

        @Nullable Resource<Image> entityZombieVillagerZombieSmith();

        @Nullable Resource<Image> entityZombieVillagerZombieVillager();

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

        @Nullable Resource<Image> guiContainerRecipeBackground();

        @Nullable Resource<Image> guiContainerShulkerBox();

        @Nullable Resource<Image> guiContainerStatsIcons();

        @Nullable Resource<Image> guiContainerVillager();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiOptionsBackground();

        @Nullable Resource<Image> guiPresetsChaos();

        @Nullable Resource<Image> guiPresetsDelight();

        @Nullable Resource<Image> guiPresetsDrought();

        @Nullable Resource<Image> guiPresetsIsles();

        @Nullable Resource<Image> guiPresetsLuck();

        @Nullable Resource<Image> guiPresetsMadness();

        @Nullable Resource<Image> guiPresetsWater();

        @Nullable Resource<Image> guiRecipeBook();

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

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojang();

        @Nullable Resource<Image> guiToasts();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> guiWorldSelection();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemAppleGolden();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBannerOverlay();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBeefCooked();

        @Nullable Resource<Image> itemBeefRaw();

        @Nullable Resource<Image> itemBeetroot();

        @Nullable Resource<Image> itemBeetrootSeeds();

        @Nullable Resource<Image> itemBeetrootSoup();

        @Nullable Resource<Image> itemBirchBoat();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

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

        @Nullable Resource<Image> itemBrokenElytra();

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

        @Nullable Resource<Image> itemChorusFruit();

        @Nullable Resource<Image> itemChorusFruitPopped();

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

        @Nullable Resource<Image> itemCookie();

        @Nullable Resource<Image> itemDarkOakBoat();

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

        @Nullable Resource<Image> itemDoorAcacia();

        @Nullable Resource<Image> itemDoorBirch();

        @Nullable Resource<Image> itemDoorDarkOak();

        @Nullable Resource<Image> itemDoorIron();

        @Nullable Resource<Image> itemDoorJungle();

        @Nullable Resource<Image> itemDoorSpruce();

        @Nullable Resource<Image> itemDoorWood();

        @Nullable Resource<Image> itemDragonBreath();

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

        @Nullable Resource<Image> itemElytra();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

        @Nullable Resource<Image> itemEmptyArmorSlotShield();

        @Nullable Resource<Image> itemEndCrystal();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemExperienceBottle();

        @Nullable Resource<Image> itemFeather();

        @Nullable Resource<Image> itemFireball();

        @Nullable Resource<Image> itemFireworks();

        @Nullable Resource<Image> itemFireworksCharge();

        @Nullable Resource<Image> itemFireworksChargeOverlay();

        @Nullable Resource<Image> itemFishClownfishRaw();

        @Nullable Resource<Image> itemFishCodCooked();

        @Nullable Resource<Image> itemFishCodRaw();

        @Nullable Resource<Image> itemFishPufferfishRaw();

        @Nullable Resource<Image> itemFishSalmonCooked();

        @Nullable Resource<Image> itemFishSalmonRaw();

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

        @Nullable Resource<Image> itemIronNugget();

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

        @Nullable Resource<Image> itemJungleBoat();

        @Nullable Resource<Image> itemKnowledgeBook();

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

        @Nullable Resource<Image> itemMapFilledMarkings();

        @Nullable Resource<Image> itemMelon();

        @Nullable Resource<Image> itemMelonSpeckled();

        @Nullable Resource<Image> itemMinecartChest();

        @Nullable Resource<Image> itemMinecartCommandBlock();

        @Nullable Resource<Image> itemMinecartFurnace();

        @Nullable Resource<Image> itemMinecartHopper();

        @Nullable Resource<Image> itemMinecartNormal();

        @Nullable Resource<Image> itemMinecartTnt();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemMuttonCooked();

        @Nullable Resource<Image> itemMuttonRaw();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetherbrick();

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPorkchopCooked();

        @Nullable Resource<Image> itemPorkchopRaw();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotatoBaked();

        @Nullable Resource<Image> itemPotatoPoisonous();

        @Nullable Resource<Image> itemPotionBottleDrinkable();

        @Nullable Resource<Image> itemPotionBottleEmpty();

        @Nullable Resource<Image> itemPotionBottleLingering();

        @Nullable Resource<Image> itemPotionBottleSplash();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPrismarineCrystals();

        @Nullable Resource<Image> itemPrismarineShard();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemRabbitCooked();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitRaw();

        @Nullable Resource<Image> itemRabbitStew();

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

        @Nullable Resource<Image> itemShulkerShell();

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSlimeball();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpiderEyeFermented();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemStructureVoid();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemTotem();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWoodAxe();

        @Nullable Resource<Image> itemWoodHoe();

        @Nullable Resource<Image> itemWoodPickaxe();

        @Nullable Resource<Image> itemWoodShovel();

        @Nullable Resource<Image> itemWoodSword();

        @Nullable Resource<Image> itemWoodenArmorstand();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscForcefield();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscUnknownServer();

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
    interface Models {

        @Nullable Resource<Model> blockAcaciaBark();

        @Nullable Resource<Model> blockAcaciaDoorBottom();

        @Nullable Resource<Model> blockAcaciaDoorBottomRh();

        @Nullable Resource<Model> blockAcaciaDoorTop();

        @Nullable Resource<Model> blockAcaciaDoorTopRh();

        @Nullable Resource<Model> blockAcaciaFenceGateClosed();

        @Nullable Resource<Model> blockAcaciaFenceGateOpen();

        @Nullable Resource<Model> blockAcaciaFenceInventory();

        @Nullable Resource<Model> blockAcaciaFencePost();

        @Nullable Resource<Model> blockAcaciaFenceSide();

        @Nullable Resource<Model> blockAcaciaInnerStairs();

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaOuterStairs();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaWallGateClosed();

        @Nullable Resource<Model> blockAcaciaWallGateOpen();

        @Nullable Resource<Model> blockActivatorRailActiveFlat();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedNe();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedSw();

        @Nullable Resource<Model> blockActivatorRailFlat();

        @Nullable Resource<Model> blockActivatorRailRaisedNe();

        @Nullable Resource<Model> blockActivatorRailRaisedSw();

        @Nullable Resource<Model> blockAllium();

        @Nullable Resource<Model> blockAndesite();

        @Nullable Resource<Model> blockAndesiteSmooth();

        @Nullable Resource<Model> blockAnvil();

        @Nullable Resource<Model> blockAnvilSlightlyDamaged();

        @Nullable Resource<Model> blockAnvilUndamaged();

        @Nullable Resource<Model> blockAnvilVeryDamaged();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBeetrootsStage0();

        @Nullable Resource<Model> blockBeetrootsStage1();

        @Nullable Resource<Model> blockBeetrootsStage2();

        @Nullable Resource<Model> blockBeetrootsStage3();

        @Nullable Resource<Model> blockBirchBark();

        @Nullable Resource<Model> blockBirchDoorBottom();

        @Nullable Resource<Model> blockBirchDoorBottomRh();

        @Nullable Resource<Model> blockBirchDoorTop();

        @Nullable Resource<Model> blockBirchDoorTopRh();

        @Nullable Resource<Model> blockBirchFenceGateClosed();

        @Nullable Resource<Model> blockBirchFenceGateOpen();

        @Nullable Resource<Model> blockBirchFenceInventory();

        @Nullable Resource<Model> blockBirchFencePost();

        @Nullable Resource<Model> blockBirchFenceSide();

        @Nullable Resource<Model> blockBirchInnerStairs();

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchOuterStairs();

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchWallGateClosed();

        @Nullable Resource<Model> blockBirchWallGateOpen();

        @Nullable Resource<Model> blockBlackConcrete();

        @Nullable Resource<Model> blockBlackConcretePowder();

        @Nullable Resource<Model> blockBlackGlazedTerracotta();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlackStainedGlassPanePost();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlackWool();

        @Nullable Resource<Model> blockBlock();

        @Nullable Resource<Model> blockBlueConcrete();

        @Nullable Resource<Model> blockBlueConcretePowder();

        @Nullable Resource<Model> blockBlueGlazedTerracotta();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlueWool();

        @Nullable Resource<Model> blockBoneBlock();

        @Nullable Resource<Model> blockBookshelf();

        @Nullable Resource<Model> blockBrewingStand();

        @Nullable Resource<Model> blockBrewingStandBottle0();

        @Nullable Resource<Model> blockBrewingStandBottle1();

        @Nullable Resource<Model> blockBrewingStandBottle2();

        @Nullable Resource<Model> blockBrewingStandEmpty0();

        @Nullable Resource<Model> blockBrewingStandEmpty1();

        @Nullable Resource<Model> blockBrewingStandEmpty2();

        @Nullable Resource<Model> blockBrick();

        @Nullable Resource<Model> blockBrickInnerStairs();

        @Nullable Resource<Model> blockBrickOuterStairs();

        @Nullable Resource<Model> blockBrickStairs();

        @Nullable Resource<Model> blockBrownConcrete();

        @Nullable Resource<Model> blockBrownConcretePowder();

        @Nullable Resource<Model> blockBrownGlazedTerracotta();

        @Nullable Resource<Model> blockBrownMushroom();

        @Nullable Resource<Model> blockBrownMushroomBlockC();

        @Nullable Resource<Model> blockBrownMushroomBlockCapAll();

        @Nullable Resource<Model> blockBrownMushroomBlockE();

        @Nullable Resource<Model> blockBrownMushroomBlockInsideAll();

        @Nullable Resource<Model> blockBrownMushroomBlockN();

        @Nullable Resource<Model> blockBrownMushroomBlockNe();

        @Nullable Resource<Model> blockBrownMushroomBlockNw();

        @Nullable Resource<Model> blockBrownMushroomBlockS();

        @Nullable Resource<Model> blockBrownMushroomBlockSe();

        @Nullable Resource<Model> blockBrownMushroomBlockStem();

        @Nullable Resource<Model> blockBrownMushroomBlockStemAll();

        @Nullable Resource<Model> blockBrownMushroomBlockSw();

        @Nullable Resource<Model> blockBrownMushroomBlockW();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBrownStainedGlassPanePost();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSide();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBrownWool();

        @Nullable Resource<Model> blockButton();

        @Nullable Resource<Model> blockButtonInventory();

        @Nullable Resource<Model> blockButtonPressed();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCakeSlice1();

        @Nullable Resource<Model> blockCakeSlice2();

        @Nullable Resource<Model> blockCakeSlice3();

        @Nullable Resource<Model> blockCakeSlice4();

        @Nullable Resource<Model> blockCakeSlice5();

        @Nullable Resource<Model> blockCakeSlice6();

        @Nullable Resource<Model> blockCakeUneaten();

        @Nullable Resource<Model> blockCarpet();

        @Nullable Resource<Model> blockCarpetBlack();

        @Nullable Resource<Model> blockCarpetBlue();

        @Nullable Resource<Model> blockCarpetBrown();

        @Nullable Resource<Model> blockCarpetCyan();

        @Nullable Resource<Model> blockCarpetGray();

        @Nullable Resource<Model> blockCarpetGreen();

        @Nullable Resource<Model> blockCarpetLightBlue();

        @Nullable Resource<Model> blockCarpetLime();

        @Nullable Resource<Model> blockCarpetMagenta();

        @Nullable Resource<Model> blockCarpetOrange();

        @Nullable Resource<Model> blockCarpetPink();

        @Nullable Resource<Model> blockCarpetPurple();

        @Nullable Resource<Model> blockCarpetRed();

        @Nullable Resource<Model> blockCarpetSilver();

        @Nullable Resource<Model> blockCarpetWhite();

        @Nullable Resource<Model> blockCarpetYellow();

        @Nullable Resource<Model> blockCarrotsStage0();

        @Nullable Resource<Model> blockCarrotsStage1();

        @Nullable Resource<Model> blockCarrotsStage2();

        @Nullable Resource<Model> blockCarrotsStage3();

        @Nullable Resource<Model> blockCauldronEmpty();

        @Nullable Resource<Model> blockCauldronLevel1();

        @Nullable Resource<Model> blockCauldronLevel2();

        @Nullable Resource<Model> blockCauldronLevel3();

        @Nullable Resource<Model> blockChainCommandBlock();

        @Nullable Resource<Model> blockChainCommandBlockConditional();

        @Nullable Resource<Model> blockChorusFlower();

        @Nullable Resource<Model> blockChorusFlowerDead();

        @Nullable Resource<Model> blockChorusPlant();

        @Nullable Resource<Model> blockChorusPlantNoside();

        @Nullable Resource<Model> blockChorusPlantNoside1();

        @Nullable Resource<Model> blockChorusPlantNoside2();

        @Nullable Resource<Model> blockChorusPlantNoside3();

        @Nullable Resource<Model> blockChorusPlantSide();

        @Nullable Resource<Model> blockClay();

        @Nullable Resource<Model> blockCoalBlock();

        @Nullable Resource<Model> blockCoalOre();

        @Nullable Resource<Model> blockCoarseDirt();

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneWallInventory();

        @Nullable Resource<Model> blockCobblestoneWallMossyInventory();

        @Nullable Resource<Model> blockCobblestoneWallPost();

        @Nullable Resource<Model> blockCobblestoneWallSide();

        @Nullable Resource<Model> blockCocoaAge0S();

        @Nullable Resource<Model> blockCocoaAge1S();

        @Nullable Resource<Model> blockCocoaAge2S();

        @Nullable Resource<Model> blockCommandBlock();

        @Nullable Resource<Model> blockCommandBlockConditional();

        @Nullable Resource<Model> blockComparatorLit();

        @Nullable Resource<Model> blockComparatorLitSubtract();

        @Nullable Resource<Model> blockComparatorUnlit();

        @Nullable Resource<Model> blockComparatorUnlitSubtract();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCrop();

        @Nullable Resource<Model> blockCross();

        @Nullable Resource<Model> blockCube();

        @Nullable Resource<Model> blockCubeAll();

        @Nullable Resource<Model> blockCubeBottomTop();

        @Nullable Resource<Model> blockCubeColumn();

        @Nullable Resource<Model> blockCubeDirectional();

        @Nullable Resource<Model> blockCubeMirrored();

        @Nullable Resource<Model> blockCubeMirroredAll();

        @Nullable Resource<Model> blockCubeTop();

        @Nullable Resource<Model> blockCyanConcrete();

        @Nullable Resource<Model> blockCyanConcretePowder();

        @Nullable Resource<Model> blockCyanGlazedTerracotta();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNoside();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockCyanStainedGlassPanePost();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSide();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockCyanWool();

        @Nullable Resource<Model> blockDaisy();

        @Nullable Resource<Model> blockDandelion();

        @Nullable Resource<Model> blockDarkOakBark();

        @Nullable Resource<Model> blockDarkOakDoorBottom();

        @Nullable Resource<Model> blockDarkOakDoorBottomRh();

        @Nullable Resource<Model> blockDarkOakDoorTop();

        @Nullable Resource<Model> blockDarkOakDoorTopRh();

        @Nullable Resource<Model> blockDarkOakFenceGateClosed();

        @Nullable Resource<Model> blockDarkOakFenceGateOpen();

        @Nullable Resource<Model> blockDarkOakFenceInventory();

        @Nullable Resource<Model> blockDarkOakFencePost();

        @Nullable Resource<Model> blockDarkOakFenceSide();

        @Nullable Resource<Model> blockDarkOakInnerStairs();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakOuterStairs();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakWallGateClosed();

        @Nullable Resource<Model> blockDarkOakWallGateOpen();

        @Nullable Resource<Model> blockDaylightDetector();

        @Nullable Resource<Model> blockDaylightDetectorInverted();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDetectorRailFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedNe();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedSw();

        @Nullable Resource<Model> blockDetectorRailRaisedNe();

        @Nullable Resource<Model> blockDetectorRailRaisedSw();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDiorite();

        @Nullable Resource<Model> blockDioriteSmooth();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDispenserVertical();

        @Nullable Resource<Model> blockDoorBottom();

        @Nullable Resource<Model> blockDoorBottomRh();

        @Nullable Resource<Model> blockDoorTop();

        @Nullable Resource<Model> blockDoorTopRh();

        @Nullable Resource<Model> blockDoubleFernBottom();

        @Nullable Resource<Model> blockDoubleFernTop();

        @Nullable Resource<Model> blockDoubleGrassBottom();

        @Nullable Resource<Model> blockDoubleGrassTop();

        @Nullable Resource<Model> blockDoublePaeoniaBottom();

        @Nullable Resource<Model> blockDoublePaeoniaTop();

        @Nullable Resource<Model> blockDoubleRoseBottom();

        @Nullable Resource<Model> blockDoubleRoseTop();

        @Nullable Resource<Model> blockDoubleStone();

        @Nullable Resource<Model> blockDoubleStoneTop();

        @Nullable Resource<Model> blockDoubleSunflowerBottom();

        @Nullable Resource<Model> blockDoubleSunflowerTop();

        @Nullable Resource<Model> blockDoubleSyringaBottom();

        @Nullable Resource<Model> blockDoubleSyringaTop();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockDropperVertical();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEnchantingTableBase();

        @Nullable Resource<Model> blockEndBricks();

        @Nullable Resource<Model> blockEndPortalFrameEmpty();

        @Nullable Resource<Model> blockEndPortalFrameFilled();

        @Nullable Resource<Model> blockEndRod();

        @Nullable Resource<Model> blockEndStone();

        @Nullable Resource<Model> blockFarmland();

        @Nullable Resource<Model> blockFarmlandDry();

        @Nullable Resource<Model> blockFarmlandMoist();

        @Nullable Resource<Model> blockFenceGateClosed();

        @Nullable Resource<Model> blockFenceGateOpen();

        @Nullable Resource<Model> blockFenceInventory();

        @Nullable Resource<Model> blockFencePost();

        @Nullable Resource<Model> blockFenceSide();

        @Nullable Resource<Model> blockFern();

        @Nullable Resource<Model> blockFireFloor();

        @Nullable Resource<Model> blockFireFloor0();

        @Nullable Resource<Model> blockFireFloor1();

        @Nullable Resource<Model> blockFireSide();

        @Nullable Resource<Model> blockFireSide0();

        @Nullable Resource<Model> blockFireSide1();

        @Nullable Resource<Model> blockFireSideAlt();

        @Nullable Resource<Model> blockFireSideAlt0();

        @Nullable Resource<Model> blockFireSideAlt1();

        @Nullable Resource<Model> blockFireUp();

        @Nullable Resource<Model> blockFireUp0();

        @Nullable Resource<Model> blockFireUp1();

        @Nullable Resource<Model> blockFireUpAlt();

        @Nullable Resource<Model> blockFireUpAlt0();

        @Nullable Resource<Model> blockFireUpAlt1();

        @Nullable Resource<Model> blockFlowerPot();

        @Nullable Resource<Model> blockFlowerPotAcacia();

        @Nullable Resource<Model> blockFlowerPotAllium();

        @Nullable Resource<Model> blockFlowerPotBirch();

        @Nullable Resource<Model> blockFlowerPotCactus();

        @Nullable Resource<Model> blockFlowerPotCross();

        @Nullable Resource<Model> blockFlowerPotDaisy();

        @Nullable Resource<Model> blockFlowerPotDandelion();

        @Nullable Resource<Model> blockFlowerPotDarkOak();

        @Nullable Resource<Model> blockFlowerPotDeadBush();

        @Nullable Resource<Model> blockFlowerPotFern();

        @Nullable Resource<Model> blockFlowerPotHoustonia();

        @Nullable Resource<Model> blockFlowerPotJungle();

        @Nullable Resource<Model> blockFlowerPotMushroomBrown();

        @Nullable Resource<Model> blockFlowerPotMushroomRed();

        @Nullable Resource<Model> blockFlowerPotOak();

        @Nullable Resource<Model> blockFlowerPotOrchid();

        @Nullable Resource<Model> blockFlowerPotRose();

        @Nullable Resource<Model> blockFlowerPotSpruce();

        @Nullable Resource<Model> blockFlowerPotTulipOrange();

        @Nullable Resource<Model> blockFlowerPotTulipPink();

        @Nullable Resource<Model> blockFlowerPotTulipRed();

        @Nullable Resource<Model> blockFlowerPotTulipWhite();

        @Nullable Resource<Model> blockFrostedIce0();

        @Nullable Resource<Model> blockFrostedIce1();

        @Nullable Resource<Model> blockFrostedIce2();

        @Nullable Resource<Model> blockFrostedIce3();

        @Nullable Resource<Model> blockFurnace();

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassBlack();

        @Nullable Resource<Model> blockGlassBlue();

        @Nullable Resource<Model> blockGlassBrown();

        @Nullable Resource<Model> blockGlassCyan();

        @Nullable Resource<Model> blockGlassGray();

        @Nullable Resource<Model> blockGlassGreen();

        @Nullable Resource<Model> blockGlassLightBlue();

        @Nullable Resource<Model> blockGlassLime();

        @Nullable Resource<Model> blockGlassMagenta();

        @Nullable Resource<Model> blockGlassOrange();

        @Nullable Resource<Model> blockGlassPaneNoside();

        @Nullable Resource<Model> blockGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGlassPanePost();

        @Nullable Resource<Model> blockGlassPaneSide();

        @Nullable Resource<Model> blockGlassPaneSideAlt();

        @Nullable Resource<Model> blockGlassPink();

        @Nullable Resource<Model> blockGlassPurple();

        @Nullable Resource<Model> blockGlassRed();

        @Nullable Resource<Model> blockGlassSilver();

        @Nullable Resource<Model> blockGlassWhite();

        @Nullable Resource<Model> blockGlassYellow();

        @Nullable Resource<Model> blockGlazedTerracotta();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGoldenRailActiveFlat();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedNe();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedSw();

        @Nullable Resource<Model> blockGoldenRailFlat();

        @Nullable Resource<Model> blockGoldenRailRaisedNe();

        @Nullable Resource<Model> blockGoldenRailRaisedSw();

        @Nullable Resource<Model> blockGranite();

        @Nullable Resource<Model> blockGraniteSmooth();

        @Nullable Resource<Model> blockGrass();

        @Nullable Resource<Model> blockGrassNormal();

        @Nullable Resource<Model> blockGrassPath();

        @Nullable Resource<Model> blockGrassSnowed();

        @Nullable Resource<Model> blockGravel();

        @Nullable Resource<Model> blockGrayConcrete();

        @Nullable Resource<Model> blockGrayConcretePowder();

        @Nullable Resource<Model> blockGrayGlazedTerracotta();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGrayStainedGlassPanePost();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSide();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGrayWool();

        @Nullable Resource<Model> blockGreenConcrete();

        @Nullable Resource<Model> blockGreenConcretePowder();

        @Nullable Resource<Model> blockGreenGlazedTerracotta();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGreenStainedGlassPanePost();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSide();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGreenWool();

        @Nullable Resource<Model> blockHalfSlab();

        @Nullable Resource<Model> blockHalfSlabAcacia();

        @Nullable Resource<Model> blockHalfSlabBirch();

        @Nullable Resource<Model> blockHalfSlabBrick();

        @Nullable Resource<Model> blockHalfSlabCobblestone();

        @Nullable Resource<Model> blockHalfSlabDarkOak();

        @Nullable Resource<Model> blockHalfSlabJungle();

        @Nullable Resource<Model> blockHalfSlabNetherBrick();

        @Nullable Resource<Model> blockHalfSlabOak();

        @Nullable Resource<Model> blockHalfSlabPurpur();

        @Nullable Resource<Model> blockHalfSlabQuartz();

        @Nullable Resource<Model> blockHalfSlabRedSandstone();

        @Nullable Resource<Model> blockHalfSlabSandstone();

        @Nullable Resource<Model> blockHalfSlabSpruce();

        @Nullable Resource<Model> blockHalfSlabStone();

        @Nullable Resource<Model> blockHalfSlabStoneBrick();

        @Nullable Resource<Model> blockHardenedClay();

        @Nullable Resource<Model> blockHardenedClayBlack();

        @Nullable Resource<Model> blockHardenedClayBlue();

        @Nullable Resource<Model> blockHardenedClayBrown();

        @Nullable Resource<Model> blockHardenedClayCyan();

        @Nullable Resource<Model> blockHardenedClayGray();

        @Nullable Resource<Model> blockHardenedClayGreen();

        @Nullable Resource<Model> blockHardenedClayLightBlue();

        @Nullable Resource<Model> blockHardenedClayLime();

        @Nullable Resource<Model> blockHardenedClayMagenta();

        @Nullable Resource<Model> blockHardenedClayOrange();

        @Nullable Resource<Model> blockHardenedClayPink();

        @Nullable Resource<Model> blockHardenedClayPurple();

        @Nullable Resource<Model> blockHardenedClayRed();

        @Nullable Resource<Model> blockHardenedClaySilver();

        @Nullable Resource<Model> blockHardenedClayWhite();

        @Nullable Resource<Model> blockHardenedClayYellow();

        @Nullable Resource<Model> blockHay();

        @Nullable Resource<Model> blockHeavyPressurePlateDown();

        @Nullable Resource<Model> blockHeavyPressurePlateUp();

        @Nullable Resource<Model> blockHopperDown();

        @Nullable Resource<Model> blockHopperSide();

        @Nullable Resource<Model> blockHoustonia();

        @Nullable Resource<Model> blockIce();

        @Nullable Resource<Model> blockInnerStairs();

        @Nullable Resource<Model> blockIronBarsCap();

        @Nullable Resource<Model> blockIronBarsCapAlt();

        @Nullable Resource<Model> blockIronBarsPost();

        @Nullable Resource<Model> blockIronBarsPostEnds();

        @Nullable Resource<Model> blockIronBarsSide();

        @Nullable Resource<Model> blockIronBarsSideAlt();

        @Nullable Resource<Model> blockIronBlock();

        @Nullable Resource<Model> blockIronDoorBottom();

        @Nullable Resource<Model> blockIronDoorBottomRh();

        @Nullable Resource<Model> blockIronDoorTop();

        @Nullable Resource<Model> blockIronDoorTopRh();

        @Nullable Resource<Model> blockIronOre();

        @Nullable Resource<Model> blockIronTrapdoorBottom();

        @Nullable Resource<Model> blockIronTrapdoorOpen();

        @Nullable Resource<Model> blockIronTrapdoorTop();

        @Nullable Resource<Model> blockItemFrame();

        @Nullable Resource<Model> blockItemFrameMap();

        @Nullable Resource<Model> blockJukebox();

        @Nullable Resource<Model> blockJungleBark();

        @Nullable Resource<Model> blockJungleDoorBottom();

        @Nullable Resource<Model> blockJungleDoorBottomRh();

        @Nullable Resource<Model> blockJungleDoorTop();

        @Nullable Resource<Model> blockJungleDoorTopRh();

        @Nullable Resource<Model> blockJungleFenceGateClosed();

        @Nullable Resource<Model> blockJungleFenceGateOpen();

        @Nullable Resource<Model> blockJungleFenceInventory();

        @Nullable Resource<Model> blockJungleFencePost();

        @Nullable Resource<Model> blockJungleFenceSide();

        @Nullable Resource<Model> blockJungleInnerStairs();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleOuterStairs();

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockJungleWallGateClosed();

        @Nullable Resource<Model> blockJungleWallGateOpen();

        @Nullable Resource<Model> blockLadder();

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLeaves();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLeverOff();

        @Nullable Resource<Model> blockLightBlueConcrete();

        @Nullable Resource<Model> blockLightBlueConcretePowder();

        @Nullable Resource<Model> blockLightBlueGlazedTerracotta();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLightBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLightBlueWool();

        @Nullable Resource<Model> blockLightPressurePlateDown();

        @Nullable Resource<Model> blockLightPressurePlateUp();

        @Nullable Resource<Model> blockLimeConcrete();

        @Nullable Resource<Model> blockLimeConcretePowder();

        @Nullable Resource<Model> blockLimeGlazedTerracotta();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLimeStainedGlassPanePost();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSide();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLimeWool();

        @Nullable Resource<Model> blockLitFurnace();

        @Nullable Resource<Model> blockLitPumpkin();

        @Nullable Resource<Model> blockLitRedstoneLamp();

        @Nullable Resource<Model> blockLitRedstoneOre();

        @Nullable Resource<Model> blockLitRedstoneTorch();

        @Nullable Resource<Model> blockLitRedstoneTorchWall();

        @Nullable Resource<Model> blockMagentaConcrete();

        @Nullable Resource<Model> blockMagentaConcretePowder();

        @Nullable Resource<Model> blockMagentaGlazedTerracotta();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNoside();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockMagentaStainedGlassPanePost();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSide();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockMagentaWool();

        @Nullable Resource<Model> blockMagma();

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMelonStemFruit();

        @Nullable Resource<Model> blockMelonStemGrowth0();

        @Nullable Resource<Model> blockMelonStemGrowth1();

        @Nullable Resource<Model> blockMelonStemGrowth2();

        @Nullable Resource<Model> blockMelonStemGrowth3();

        @Nullable Resource<Model> blockMelonStemGrowth4();

        @Nullable Resource<Model> blockMelonStemGrowth5();

        @Nullable Resource<Model> blockMelonStemGrowth6();

        @Nullable Resource<Model> blockMelonStemGrowth7();

        @Nullable Resource<Model> blockMobSpawnerCage();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMossyCobblestoneWallPost();

        @Nullable Resource<Model> blockMossyCobblestoneWallSide();

        @Nullable Resource<Model> blockMycelium();

        @Nullable Resource<Model> blockNetherBrick();

        @Nullable Resource<Model> blockNetherBrickFenceInventory();

        @Nullable Resource<Model> blockNetherBrickFencePost();

        @Nullable Resource<Model> blockNetherBrickFenceSide();

        @Nullable Resource<Model> blockNetherBrickInnerStairs();

        @Nullable Resource<Model> blockNetherBrickOuterStairs();

        @Nullable Resource<Model> blockNetherBrickStairs();

        @Nullable Resource<Model> blockNetherWartBlock();

        @Nullable Resource<Model> blockNetherWartStage0();

        @Nullable Resource<Model> blockNetherWartStage1();

        @Nullable Resource<Model> blockNetherWartStage2();

        @Nullable Resource<Model> blockNetherrack();

        @Nullable Resource<Model> blockNormalRailCurved();

        @Nullable Resource<Model> blockNormalRailFlat();

        @Nullable Resource<Model> blockNormalRailRaisedNe();

        @Nullable Resource<Model> blockNormalRailRaisedSw();

        @Nullable Resource<Model> blockNormalTorch();

        @Nullable Resource<Model> blockNormalTorchWall();

        @Nullable Resource<Model> blockNoteblock();

        @Nullable Resource<Model> blockOakBark();

        @Nullable Resource<Model> blockOakFenceGateClosed();

        @Nullable Resource<Model> blockOakFenceGateOpen();

        @Nullable Resource<Model> blockOakFenceInventory();

        @Nullable Resource<Model> blockOakFencePost();

        @Nullable Resource<Model> blockOakFenceSide();

        @Nullable Resource<Model> blockOakInnerStairs();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakOuterStairs();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakWallGateClosed();

        @Nullable Resource<Model> blockOakWallGateOpen();

        @Nullable Resource<Model> blockObserver();

        @Nullable Resource<Model> blockObserverPowered();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOrangeConcrete();

        @Nullable Resource<Model> blockOrangeConcretePowder();

        @Nullable Resource<Model> blockOrangeGlazedTerracotta();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockOrangeStainedGlassPanePost();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSide();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockOrangeTulip();

        @Nullable Resource<Model> blockOrangeWool();

        @Nullable Resource<Model> blockOrchid();

        @Nullable Resource<Model> blockOrientable();

        @Nullable Resource<Model> blockOrientableVertical();

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPaneNoside();

        @Nullable Resource<Model> blockPaneNosideAlt();

        @Nullable Resource<Model> blockPanePost();

        @Nullable Resource<Model> blockPaneSide();

        @Nullable Resource<Model> blockPaneSideAlt();

        @Nullable Resource<Model> blockPinkConcrete();

        @Nullable Resource<Model> blockPinkConcretePowder();

        @Nullable Resource<Model> blockPinkGlazedTerracotta();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPinkStainedGlassPanePost();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSide();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPinkTulip();

        @Nullable Resource<Model> blockPinkWool();

        @Nullable Resource<Model> blockPiston();

        @Nullable Resource<Model> blockPistonExtended();

        @Nullable Resource<Model> blockPistonExtendedNormal();

        @Nullable Resource<Model> blockPistonHead();

        @Nullable Resource<Model> blockPistonHeadNormal();

        @Nullable Resource<Model> blockPistonHeadShort();

        @Nullable Resource<Model> blockPistonHeadShortNormal();

        @Nullable Resource<Model> blockPistonHeadShortSticky();

        @Nullable Resource<Model> blockPistonHeadSticky();

        @Nullable Resource<Model> blockPistonInventoryNormal();

        @Nullable Resource<Model> blockPistonInventorySticky();

        @Nullable Resource<Model> blockPistonNormal();

        @Nullable Resource<Model> blockPodzol();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPortalEw();

        @Nullable Resource<Model> blockPortalNs();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

        @Nullable Resource<Model> blockPressurePlateDown();

        @Nullable Resource<Model> blockPressurePlateUp();

        @Nullable Resource<Model> blockPrismarineBricks();

        @Nullable Resource<Model> blockPrismarineDark();

        @Nullable Resource<Model> blockPrismarineRough();

        @Nullable Resource<Model> blockPumpkin();

        @Nullable Resource<Model> blockPumpkinStemFruit();

        @Nullable Resource<Model> blockPumpkinStemGrowth0();

        @Nullable Resource<Model> blockPumpkinStemGrowth1();

        @Nullable Resource<Model> blockPumpkinStemGrowth2();

        @Nullable Resource<Model> blockPumpkinStemGrowth3();

        @Nullable Resource<Model> blockPumpkinStemGrowth4();

        @Nullable Resource<Model> blockPumpkinStemGrowth5();

        @Nullable Resource<Model> blockPumpkinStemGrowth6();

        @Nullable Resource<Model> blockPumpkinStemGrowth7();

        @Nullable Resource<Model> blockPurpleConcrete();

        @Nullable Resource<Model> blockPurpleConcretePowder();

        @Nullable Resource<Model> blockPurpleGlazedTerracotta();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPurpleStainedGlassPanePost();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSide();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPurpleWool();

        @Nullable Resource<Model> blockPurpurBlock();

        @Nullable Resource<Model> blockPurpurInnerStairs();

        @Nullable Resource<Model> blockPurpurOuterStairs();

        @Nullable Resource<Model> blockPurpurPillarTop();

        @Nullable Resource<Model> blockPurpurStairs();

        @Nullable Resource<Model> blockQuartzChiseled();

        @Nullable Resource<Model> blockQuartzInnerStairs();

        @Nullable Resource<Model> blockQuartzLines();

        @Nullable Resource<Model> blockQuartzNormal();

        @Nullable Resource<Model> blockQuartzOre();

        @Nullable Resource<Model> blockQuartzOuterStairs();

        @Nullable Resource<Model> blockQuartzStairs();

        @Nullable Resource<Model> blockQuartzTop();

        @Nullable Resource<Model> blockRailCurved();

        @Nullable Resource<Model> blockRailFlat();

        @Nullable Resource<Model> blockRailRaisedNe();

        @Nullable Resource<Model> blockRailRaisedSw();

        @Nullable Resource<Model> blockRedConcrete();

        @Nullable Resource<Model> blockRedConcretePowder();

        @Nullable Resource<Model> blockRedGlazedTerracotta();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlockC();

        @Nullable Resource<Model> blockRedMushroomBlockCapAll();

        @Nullable Resource<Model> blockRedMushroomBlockE();

        @Nullable Resource<Model> blockRedMushroomBlockInsideAll();

        @Nullable Resource<Model> blockRedMushroomBlockN();

        @Nullable Resource<Model> blockRedMushroomBlockNe();

        @Nullable Resource<Model> blockRedMushroomBlockNw();

        @Nullable Resource<Model> blockRedMushroomBlockS();

        @Nullable Resource<Model> blockRedMushroomBlockSe();

        @Nullable Resource<Model> blockRedMushroomBlockStem();

        @Nullable Resource<Model> blockRedMushroomBlockStemAll();

        @Nullable Resource<Model> blockRedMushroomBlockSw();

        @Nullable Resource<Model> blockRedMushroomBlockW();

        @Nullable Resource<Model> blockRedNetherBrick();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedSandstoneAll();

        @Nullable Resource<Model> blockRedSandstoneChiseled();

        @Nullable Resource<Model> blockRedSandstoneInnerStairs();

        @Nullable Resource<Model> blockRedSandstoneNormal();

        @Nullable Resource<Model> blockRedSandstoneOuterStairs();

        @Nullable Resource<Model> blockRedSandstoneSmooth();

        @Nullable Resource<Model> blockRedSandstoneStairs();

        @Nullable Resource<Model> blockRedStainedGlassPaneNoside();

        @Nullable Resource<Model> blockRedStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockRedStainedGlassPanePost();

        @Nullable Resource<Model> blockRedStainedGlassPaneSide();

        @Nullable Resource<Model> blockRedStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockRedTulip();

        @Nullable Resource<Model> blockRedWool();

        @Nullable Resource<Model> blockRedstoneBlock();

        @Nullable Resource<Model> blockRedstoneDot();

        @Nullable Resource<Model> blockRedstoneOre();

        @Nullable Resource<Model> blockRedstoneSide();

        @Nullable Resource<Model> blockRedstoneSide0();

        @Nullable Resource<Model> blockRedstoneSide1();

        @Nullable Resource<Model> blockRedstoneSideAlt();

        @Nullable Resource<Model> blockRedstoneSideAlt0();

        @Nullable Resource<Model> blockRedstoneSideAlt1();

        @Nullable Resource<Model> blockRedstoneUp();

        @Nullable Resource<Model> blockReeds();

        @Nullable Resource<Model> blockRepeater1tick();

        @Nullable Resource<Model> blockRepeater2tick();

        @Nullable Resource<Model> blockRepeater3tick();

        @Nullable Resource<Model> blockRepeater4tick();

        @Nullable Resource<Model> blockRepeaterLocked1tick();

        @Nullable Resource<Model> blockRepeaterLocked2tick();

        @Nullable Resource<Model> blockRepeaterLocked3tick();

        @Nullable Resource<Model> blockRepeaterLocked4tick();

        @Nullable Resource<Model> blockRepeaterOn1tick();

        @Nullable Resource<Model> blockRepeaterOn2tick();

        @Nullable Resource<Model> blockRepeaterOn3tick();

        @Nullable Resource<Model> blockRepeaterOn4tick();

        @Nullable Resource<Model> blockRepeaterOnLocked1tick();

        @Nullable Resource<Model> blockRepeaterOnLocked2tick();

        @Nullable Resource<Model> blockRepeaterOnLocked3tick();

        @Nullable Resource<Model> blockRepeaterOnLocked4tick();

        @Nullable Resource<Model> blockRepeatingCommandBlock();

        @Nullable Resource<Model> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstoneAll();

        @Nullable Resource<Model> blockSandstoneChiseled();

        @Nullable Resource<Model> blockSandstoneInnerStairs();

        @Nullable Resource<Model> blockSandstoneNormal();

        @Nullable Resource<Model> blockSandstoneOuterStairs();

        @Nullable Resource<Model> blockSandstoneSmooth();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSilverConcrete();

        @Nullable Resource<Model> blockSilverConcretePowder();

        @Nullable Resource<Model> blockSilverGlazedTerracotta();

        @Nullable Resource<Model> blockSilverStainedGlassPaneNoside();

        @Nullable Resource<Model> blockSilverStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockSilverStainedGlassPanePost();

        @Nullable Resource<Model> blockSilverStainedGlassPaneSide();

        @Nullable Resource<Model> blockSilverStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockSilverWool();

        @Nullable Resource<Model> blockSlime();

        @Nullable Resource<Model> blockSnow();

        @Nullable Resource<Model> blockSnowHeight10();

        @Nullable Resource<Model> blockSnowHeight12();

        @Nullable Resource<Model> blockSnowHeight14();

        @Nullable Resource<Model> blockSnowHeight2();

        @Nullable Resource<Model> blockSnowHeight4();

        @Nullable Resource<Model> blockSnowHeight6();

        @Nullable Resource<Model> blockSnowHeight8();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSponge();

        @Nullable Resource<Model> blockSpongeWet();

        @Nullable Resource<Model> blockSpruceBark();

        @Nullable Resource<Model> blockSpruceDoorBottom();

        @Nullable Resource<Model> blockSpruceDoorBottomRh();

        @Nullable Resource<Model> blockSpruceDoorTop();

        @Nullable Resource<Model> blockSpruceDoorTopRh();

        @Nullable Resource<Model> blockSpruceFenceGateClosed();

        @Nullable Resource<Model> blockSpruceFenceGateOpen();

        @Nullable Resource<Model> blockSpruceFenceInventory();

        @Nullable Resource<Model> blockSpruceFencePost();

        @Nullable Resource<Model> blockSpruceFenceSide();

        @Nullable Resource<Model> blockSpruceInnerStairs();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceOuterStairs();

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockSpruceWallGateClosed();

        @Nullable Resource<Model> blockSpruceWallGateOpen();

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

        @Nullable Resource<Model> blockStone();

        @Nullable Resource<Model> blockStoneBrickInnerStairs();

        @Nullable Resource<Model> blockStoneBrickOuterStairs();

        @Nullable Resource<Model> blockStoneBrickStairs();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStoneButtonInventory();

        @Nullable Resource<Model> blockStoneButtonPressed();

        @Nullable Resource<Model> blockStoneInnerStairs();

        @Nullable Resource<Model> blockStoneMirrored();

        @Nullable Resource<Model> blockStoneOuterStairs();

        @Nullable Resource<Model> blockStonePressurePlateDown();

        @Nullable Resource<Model> blockStonePressurePlateUp();

        @Nullable Resource<Model> blockStoneStairs();

        @Nullable Resource<Model> blockStonebrickChiseled();

        @Nullable Resource<Model> blockStonebrickCracked();

        @Nullable Resource<Model> blockStonebrickMossy();

        @Nullable Resource<Model> blockStonebrickNormal();

        @Nullable Resource<Model> blockStructureBlock();

        @Nullable Resource<Model> blockStructureBlockCorner();

        @Nullable Resource<Model> blockStructureBlockData();

        @Nullable Resource<Model> blockStructureBlockLoad();

        @Nullable Resource<Model> blockStructureBlockSave();

        @Nullable Resource<Model> blockTallGrass();

        @Nullable Resource<Model> blockThinBlock();

        @Nullable Resource<Model> blockTintedCross();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockTorchWall();

        @Nullable Resource<Model> blockTrapdoorBottom();

        @Nullable Resource<Model> blockTrapdoorOpen();

        @Nullable Resource<Model> blockTrapdoorTop();

        @Nullable Resource<Model> blockTripwireAttachedN();

        @Nullable Resource<Model> blockTripwireAttachedNe();

        @Nullable Resource<Model> blockTripwireAttachedNs();

        @Nullable Resource<Model> blockTripwireAttachedNse();

        @Nullable Resource<Model> blockTripwireAttachedNsew();

        @Nullable Resource<Model> blockTripwireHook();

        @Nullable Resource<Model> blockTripwireHookAttached();

        @Nullable Resource<Model> blockTripwireHookAttachedPowered();

        @Nullable Resource<Model> blockTripwireHookPowered();

        @Nullable Resource<Model> blockTripwireN();

        @Nullable Resource<Model> blockTripwireNe();

        @Nullable Resource<Model> blockTripwireNs();

        @Nullable Resource<Model> blockTripwireNse();

        @Nullable Resource<Model> blockTripwireNsew();

        @Nullable Resource<Model> blockUnlitRedstoneLamp();

        @Nullable Resource<Model> blockUnlitRedstoneTorch();

        @Nullable Resource<Model> blockUnlitRedstoneTorchWall();

        @Nullable Resource<Model> blockUpperSlab();

        @Nullable Resource<Model> blockUpperSlabAcacia();

        @Nullable Resource<Model> blockUpperSlabBirch();

        @Nullable Resource<Model> blockUpperSlabBrick();

        @Nullable Resource<Model> blockUpperSlabCobblestone();

        @Nullable Resource<Model> blockUpperSlabDarkOak();

        @Nullable Resource<Model> blockUpperSlabJungle();

        @Nullable Resource<Model> blockUpperSlabNetherBrick();

        @Nullable Resource<Model> blockUpperSlabOak();

        @Nullable Resource<Model> blockUpperSlabPurpur();

        @Nullable Resource<Model> blockUpperSlabQuartz();

        @Nullable Resource<Model> blockUpperSlabRedSandstone();

        @Nullable Resource<Model> blockUpperSlabSandstone();

        @Nullable Resource<Model> blockUpperSlabSpruce();

        @Nullable Resource<Model> blockUpperSlabStone();

        @Nullable Resource<Model> blockUpperSlabStoneBrick();

        @Nullable Resource<Model> blockVine1();

        @Nullable Resource<Model> blockVine1u();

        @Nullable Resource<Model> blockVine2();

        @Nullable Resource<Model> blockVine2Opposite();

        @Nullable Resource<Model> blockVine2u();

        @Nullable Resource<Model> blockVine2uOpposite();

        @Nullable Resource<Model> blockVine3();

        @Nullable Resource<Model> blockVine3u();

        @Nullable Resource<Model> blockVine4();

        @Nullable Resource<Model> blockVine4u();

        @Nullable Resource<Model> blockVineU();

        @Nullable Resource<Model> blockWallGateClosed();

        @Nullable Resource<Model> blockWallGateOpen();

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallPost();

        @Nullable Resource<Model> blockWallSide();

        @Nullable Resource<Model> blockWaterlily();

        @Nullable Resource<Model> blockWeb();

        @Nullable Resource<Model> blockWheatStage0();

        @Nullable Resource<Model> blockWheatStage1();

        @Nullable Resource<Model> blockWheatStage2();

        @Nullable Resource<Model> blockWheatStage3();

        @Nullable Resource<Model> blockWheatStage4();

        @Nullable Resource<Model> blockWheatStage5();

        @Nullable Resource<Model> blockWheatStage6();

        @Nullable Resource<Model> blockWheatStage7();

        @Nullable Resource<Model> blockWhiteConcrete();

        @Nullable Resource<Model> blockWhiteConcretePowder();

        @Nullable Resource<Model> blockWhiteGlazedTerracotta();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNoside();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockWhiteStainedGlassPanePost();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSide();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockWhiteTulip();

        @Nullable Resource<Model> blockWhiteWool();

        @Nullable Resource<Model> blockWoodenButton();

        @Nullable Resource<Model> blockWoodenButtonInventory();

        @Nullable Resource<Model> blockWoodenButtonPressed();

        @Nullable Resource<Model> blockWoodenDoorBottom();

        @Nullable Resource<Model> blockWoodenDoorBottomRh();

        @Nullable Resource<Model> blockWoodenDoorTop();

        @Nullable Resource<Model> blockWoodenDoorTopRh();

        @Nullable Resource<Model> blockWoodenPressurePlateDown();

        @Nullable Resource<Model> blockWoodenPressurePlateUp();

        @Nullable Resource<Model> blockWoodenTrapdoorBottom();

        @Nullable Resource<Model> blockWoodenTrapdoorOpen();

        @Nullable Resource<Model> blockWoodenTrapdoorTop();

        @Nullable Resource<Model> blockYellowConcrete();

        @Nullable Resource<Model> blockYellowConcretePowder();

        @Nullable Resource<Model> blockYellowGlazedTerracotta();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNoside();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockYellowStainedGlassPanePost();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSide();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> itemAcaciaBoat();

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaFence();

        @Nullable Resource<Model> itemAcaciaFenceGate();

        @Nullable Resource<Model> itemAcaciaLeaves();

        @Nullable Resource<Model> itemAcaciaLog();

        @Nullable Resource<Model> itemAcaciaPlanks();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAndesite();

        @Nullable Resource<Model> itemAndesiteSmooth();

        @Nullable Resource<Model> itemAnvilIntact();

        @Nullable Resource<Model> itemAnvilSlightlyDamaged();

        @Nullable Resource<Model> itemAnvilVeryDamaged();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBanner();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBeacon();

        @Nullable Resource<Model> itemBed();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBeetroot();

        @Nullable Resource<Model> itemBeetrootSeeds();

        @Nullable Resource<Model> itemBeetrootSoup();

        @Nullable Resource<Model> itemBirchBoat();

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchFence();

        @Nullable Resource<Model> itemBirchFenceGate();

        @Nullable Resource<Model> itemBirchLeaves();

        @Nullable Resource<Model> itemBirchLog();

        @Nullable Resource<Model> itemBirchPlanks();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackConcrete();

        @Nullable Resource<Model> itemBlackConcretePowder();

        @Nullable Resource<Model> itemBlackGlazedTerracotta();

        @Nullable Resource<Model> itemBlackShulkerBox();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlackStainedHardenedClay();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueConcrete();

        @Nullable Resource<Model> itemBlueConcretePowder();

        @Nullable Resource<Model> itemBlueGlazedTerracotta();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueShulkerBox();

        @Nullable Resource<Model> itemBlueStainedGlass();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBlueStainedHardenedClay();

        @Nullable Resource<Model> itemBlueWool();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBoneBlock();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBookshelf();

        @Nullable Resource<Model> itemBottleDrinkable();

        @Nullable Resource<Model> itemBottleLingering();

        @Nullable Resource<Model> itemBottleSplash();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowPulling0();

        @Nullable Resource<Model> itemBowPulling1();

        @Nullable Resource<Model> itemBowPulling2();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickBlock();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBrokenElytra();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownConcrete();

        @Nullable Resource<Model> itemBrownConcretePowder();

        @Nullable Resource<Model> itemBrownGlazedTerracotta();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownMushroomBlock();

        @Nullable Resource<Model> itemBrownShulkerBox();

        @Nullable Resource<Model> itemBrownStainedGlass();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemBrownStainedHardenedClay();

        @Nullable Resource<Model> itemBrownWool();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemChainCommandBlock();

        @Nullable Resource<Model> itemChainmailBoots();

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChiseledBrickMonsterEgg();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemChiseledRedSandstone();

        @Nullable Resource<Model> itemChiseledSandstone();

        @Nullable Resource<Model> itemChiseledStonebrick();

        @Nullable Resource<Model> itemChorusFlower();

        @Nullable Resource<Model> itemChorusFruit();

        @Nullable Resource<Model> itemChorusFruitPopped();

        @Nullable Resource<Model> itemChorusPlant();

        @Nullable Resource<Model> itemClay();

        @Nullable Resource<Model> itemClayBall();

        @Nullable Resource<Model> itemClock();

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

        @Nullable Resource<Model> itemClownfish();

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoalBlock();

        @Nullable Resource<Model> itemCoalOre();

        @Nullable Resource<Model> itemCoarseDirt();

        @Nullable Resource<Model> itemCobblestone();

        @Nullable Resource<Model> itemCobblestoneMonsterEgg();

        @Nullable Resource<Model> itemCobblestoneSlab();

        @Nullable Resource<Model> itemCobblestoneWall();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCommandBlock();

        @Nullable Resource<Model> itemCommandBlockMinecart();

        @Nullable Resource<Model> itemComparator();

        @Nullable Resource<Model> itemCompass();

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

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCrackedBrickMonsterEgg();

        @Nullable Resource<Model> itemCrackedStonebrick();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCyanCarpet();

        @Nullable Resource<Model> itemCyanConcrete();

        @Nullable Resource<Model> itemCyanConcretePowder();

        @Nullable Resource<Model> itemCyanGlazedTerracotta();

        @Nullable Resource<Model> itemCyanShulkerBox();

        @Nullable Resource<Model> itemCyanStainedGlass();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemCyanStainedHardenedClay();

        @Nullable Resource<Model> itemCyanWool();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDarkOakBoat();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakFence();

        @Nullable Resource<Model> itemDarkOakFenceGate();

        @Nullable Resource<Model> itemDarkOakLeaves();

        @Nullable Resource<Model> itemDarkOakLog();

        @Nullable Resource<Model> itemDarkOakPlanks();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemDarkPrismarine();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBlock();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondOre();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDiorite();

        @Nullable Resource<Model> itemDioriteSmooth();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDoubleFern();

        @Nullable Resource<Model> itemDoubleGrass();

        @Nullable Resource<Model> itemDoubleRose();

        @Nullable Resource<Model> itemDragonBreath();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemDropper();

        @Nullable Resource<Model> itemDyeBlack();

        @Nullable Resource<Model> itemDyeBlue();

        @Nullable Resource<Model> itemDyeBrown();

        @Nullable Resource<Model> itemDyeCyan();

        @Nullable Resource<Model> itemDyeGray();

        @Nullable Resource<Model> itemDyeGreen();

        @Nullable Resource<Model> itemDyeLightBlue();

        @Nullable Resource<Model> itemDyeLime();

        @Nullable Resource<Model> itemDyeMagenta();

        @Nullable Resource<Model> itemDyeOrange();

        @Nullable Resource<Model> itemDyePink();

        @Nullable Resource<Model> itemDyePurple();

        @Nullable Resource<Model> itemDyeRed();

        @Nullable Resource<Model> itemDyeSilver();

        @Nullable Resource<Model> itemDyeWhite();

        @Nullable Resource<Model> itemDyeYellow();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemElytra();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEmeraldBlock();

        @Nullable Resource<Model> itemEmeraldOre();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemEnchantingTable();

        @Nullable Resource<Model> itemEndBricks();

        @Nullable Resource<Model> itemEndCrystal();

        @Nullable Resource<Model> itemEndPortalFrame();

        @Nullable Resource<Model> itemEndRod();

        @Nullable Resource<Model> itemEndStone();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireworkCharge();

        @Nullable Resource<Model> itemFireworks();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGenerated();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlowstone();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoldBlock();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldOre();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenCarrot();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenRail();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGraniteSmooth();

        @Nullable Resource<Model> itemGrass();

        @Nullable Resource<Model> itemGrassPath();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayCarpet();

        @Nullable Resource<Model> itemGrayConcrete();

        @Nullable Resource<Model> itemGrayConcretePowder();

        @Nullable Resource<Model> itemGrayGlazedTerracotta();

        @Nullable Resource<Model> itemGrayShulkerBox();

        @Nullable Resource<Model> itemGrayStainedGlass();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGrayStainedHardenedClay();

        @Nullable Resource<Model> itemGrayWool();

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenConcrete();

        @Nullable Resource<Model> itemGreenConcretePowder();

        @Nullable Resource<Model> itemGreenGlazedTerracotta();

        @Nullable Resource<Model> itemGreenShulkerBox();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGreenStainedHardenedClay();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHardenedClay();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHoustonia();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBlock();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronNugget();

        @Nullable Resource<Model> itemIronOre();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemIronTrapdoor();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleFence();

        @Nullable Resource<Model> itemJungleFenceGate();

        @Nullable Resource<Model> itemJungleLeaves();

        @Nullable Resource<Model> itemJungleLog();

        @Nullable Resource<Model> itemJunglePlanks();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemKnowledgeBook();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLightBlueCarpet();

        @Nullable Resource<Model> itemLightBlueConcrete();

        @Nullable Resource<Model> itemLightBlueConcretePowder();

        @Nullable Resource<Model> itemLightBlueGlazedTerracotta();

        @Nullable Resource<Model> itemLightBlueShulkerBox();

        @Nullable Resource<Model> itemLightBlueStainedGlass();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightBlueStainedHardenedClay();

        @Nullable Resource<Model> itemLightBlueWool();

        @Nullable Resource<Model> itemLightWeightedPressurePlate();

        @Nullable Resource<Model> itemLimeCarpet();

        @Nullable Resource<Model> itemLimeConcrete();

        @Nullable Resource<Model> itemLimeConcretePowder();

        @Nullable Resource<Model> itemLimeGlazedTerracotta();

        @Nullable Resource<Model> itemLimeShulkerBox();

        @Nullable Resource<Model> itemLimeStainedGlass();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLimeStainedHardenedClay();

        @Nullable Resource<Model> itemLimeWool();

        @Nullable Resource<Model> itemLitPumpkin();

        @Nullable Resource<Model> itemMagentaCarpet();

        @Nullable Resource<Model> itemMagentaConcrete();

        @Nullable Resource<Model> itemMagentaConcretePowder();

        @Nullable Resource<Model> itemMagentaGlazedTerracotta();

        @Nullable Resource<Model> itemMagentaShulkerBox();

        @Nullable Resource<Model> itemMagentaStainedGlass();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemMagentaStainedHardenedClay();

        @Nullable Resource<Model> itemMagentaWool();

        @Nullable Resource<Model> itemMagma();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonBlock();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMobSpawner();

        @Nullable Resource<Model> itemMossyBrickMonsterEgg();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMossyCobblestoneWall();

        @Nullable Resource<Model> itemMossyStonebrick();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMutton();

        @Nullable Resource<Model> itemMycelium();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherBrickFence();

        @Nullable Resource<Model> itemNetherBrickSlab();

        @Nullable Resource<Model> itemNetherBrickStairs();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherWartBlock();

        @Nullable Resource<Model> itemNetherbrick();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteblock();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

        @Nullable Resource<Model> itemOakLeaves();

        @Nullable Resource<Model> itemOakLog();

        @Nullable Resource<Model> itemOakPlanks();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemObserver();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOrangeCarpet();

        @Nullable Resource<Model> itemOrangeConcrete();

        @Nullable Resource<Model> itemOrangeConcretePowder();

        @Nullable Resource<Model> itemOrangeGlazedTerracotta();

        @Nullable Resource<Model> itemOrangeShulkerBox();

        @Nullable Resource<Model> itemOrangeStainedGlass();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeStainedHardenedClay();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOrangeWool();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPaeonia();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemPinkCarpet();

        @Nullable Resource<Model> itemPinkConcrete();

        @Nullable Resource<Model> itemPinkConcretePowder();

        @Nullable Resource<Model> itemPinkGlazedTerracotta();

        @Nullable Resource<Model> itemPinkShulkerBox();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkStainedHardenedClay();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPodzol();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPrismarine();

        @Nullable Resource<Model> itemPrismarineBricks();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPumpkin();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleCarpet();

        @Nullable Resource<Model> itemPurpleConcrete();

        @Nullable Resource<Model> itemPurpleConcretePowder();

        @Nullable Resource<Model> itemPurpleGlazedTerracotta();

        @Nullable Resource<Model> itemPurpleShulkerBox();

        @Nullable Resource<Model> itemPurpleStainedGlass();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemPurpleStainedHardenedClay();

        @Nullable Resource<Model> itemPurpleWool();

        @Nullable Resource<Model> itemPurpurBlock();

        @Nullable Resource<Model> itemPurpurPillar();

        @Nullable Resource<Model> itemPurpurSlab();

        @Nullable Resource<Model> itemPurpurStairs();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemQuartzBlock();

        @Nullable Resource<Model> itemQuartzColumn();

        @Nullable Resource<Model> itemQuartzOre();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRecord11();

        @Nullable Resource<Model> itemRecord13();

        @Nullable Resource<Model> itemRecordBlocks();

        @Nullable Resource<Model> itemRecordCat();

        @Nullable Resource<Model> itemRecordChirp();

        @Nullable Resource<Model> itemRecordFar();

        @Nullable Resource<Model> itemRecordMall();

        @Nullable Resource<Model> itemRecordMellohi();

        @Nullable Resource<Model> itemRecordStal();

        @Nullable Resource<Model> itemRecordStrad();

        @Nullable Resource<Model> itemRecordWait();

        @Nullable Resource<Model> itemRecordWard();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedConcrete();

        @Nullable Resource<Model> itemRedConcretePowder();

        @Nullable Resource<Model> itemRedGlazedTerracotta();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedNetherBrick();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedSandstone();

        @Nullable Resource<Model> itemRedSandstoneSlab();

        @Nullable Resource<Model> itemRedSandstoneStairs();

        @Nullable Resource<Model> itemRedShulkerBox();

        @Nullable Resource<Model> itemRedStainedGlass();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedStainedHardenedClay();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRedWool();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneBlock();

        @Nullable Resource<Model> itemRedstoneLamp();

        @Nullable Resource<Model> itemRedstoneOre();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemReeds();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRepeatingCommandBlock();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemSeaLantern();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemShield();

        @Nullable Resource<Model> itemShieldBlocking();

        @Nullable Resource<Model> itemShulkerBox();

        @Nullable Resource<Model> itemShulkerShell();

        @Nullable Resource<Model> itemSign();

        @Nullable Resource<Model> itemSilverCarpet();

        @Nullable Resource<Model> itemSilverConcrete();

        @Nullable Resource<Model> itemSilverConcretePowder();

        @Nullable Resource<Model> itemSilverGlazedTerracotta();

        @Nullable Resource<Model> itemSilverShulkerBox();

        @Nullable Resource<Model> itemSilverStainedGlass();

        @Nullable Resource<Model> itemSilverStainedGlassPane();

        @Nullable Resource<Model> itemSilverStainedHardenedClay();

        @Nullable Resource<Model> itemSilverWool();

        @Nullable Resource<Model> itemSkull();

        @Nullable Resource<Model> itemSkullChar();

        @Nullable Resource<Model> itemSkullCreeper();

        @Nullable Resource<Model> itemSkullDragon();

        @Nullable Resource<Model> itemSkullSkeleton();

        @Nullable Resource<Model> itemSkullWither();

        @Nullable Resource<Model> itemSkullZombie();

        @Nullable Resource<Model> itemSlime();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSmoothRedSandstone();

        @Nullable Resource<Model> itemSmoothSandstone();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowLayer();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSpawnEgg();

        @Nullable Resource<Model> itemSpeckledMelon();

        @Nullable Resource<Model> itemSpectralArrow();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemSpongeWet();

        @Nullable Resource<Model> itemSpruceBoat();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceFence();

        @Nullable Resource<Model> itemSpruceFenceGate();

        @Nullable Resource<Model> itemSpruceLeaves();

        @Nullable Resource<Model> itemSpruceLog();

        @Nullable Resource<Model> itemSprucePlanks();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickMonsterEgg();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStoneMonsterEgg();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSlab();

        @Nullable Resource<Model> itemStoneStairs();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStonebrick();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStructureBlock();

        @Nullable Resource<Model> itemStructureVoid();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSyringa();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTotem();

        @Nullable Resource<Model> itemTrapdoor();

        @Nullable Resource<Model> itemTrappedChest();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWaterlily();

        @Nullable Resource<Model> itemWeb();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteConcrete();

        @Nullable Resource<Model> itemWhiteConcretePowder();

        @Nullable Resource<Model> itemWhiteGlazedTerracotta();

        @Nullable Resource<Model> itemWhiteShulkerBox();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteStainedHardenedClay();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenButton();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenPressurePlate();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowConcrete();

        @Nullable Resource<Model> itemYellowConcretePowder();

        @Nullable Resource<Model> itemYellowGlazedTerracotta();

        @Nullable Resource<Model> itemYellowShulkerBox();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemYellowStainedHardenedClay();

        @Nullable Resource<Model> itemYellowWool();

    }

    @ApiStatus.NonExtendable
    interface Languages {

        @Nullable Resource<Language> afZa();

        @Nullable Resource<Language> arSa();

        @Nullable Resource<Language> astEs();

        @Nullable Resource<Language> azAz();

        @Nullable Resource<Language> beBy();

        @Nullable Resource<Language> bgBg();

        @Nullable Resource<Language> brFr();

        @Nullable Resource<Language> bsBa();

        @Nullable Resource<Language> caEs();

        @Nullable Resource<Language> csCz();

        @Nullable Resource<Language> cyGb();

        @Nullable Resource<Language> daDk();

        @Nullable Resource<Language> deAlg();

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

        @Nullable Resource<Language> enUs();

        @Nullable Resource<Language> enWs();

        @Nullable Resource<Language> eoUy();

        @Nullable Resource<Language> esAr();

        @Nullable Resource<Language> esCl();

        @Nullable Resource<Language> esEs();

        @Nullable Resource<Language> esMx();

        @Nullable Resource<Language> esUy();

        @Nullable Resource<Language> esVe();

        @Nullable Resource<Language> etEe();

        @Nullable Resource<Language> euEs();

        @Nullable Resource<Language> faIr();

        @Nullable Resource<Language> fiFi();

        @Nullable Resource<Language> filPh();

        @Nullable Resource<Language> foFo();

        @Nullable Resource<Language> frCa();

        @Nullable Resource<Language> frFr();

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

        @Nullable Resource<Language> itIt();

        @Nullable Resource<Language> jaJp();

        @Nullable Resource<Language> jboEn();

        @Nullable Resource<Language> kaGe();

        @Nullable Resource<Language> kabKab();

        @Nullable Resource<Language> knIn();

        @Nullable Resource<Language> koKr();

        @Nullable Resource<Language> kshDe();

        @Nullable Resource<Language> kwGb();

        @Nullable Resource<Language> laLa();

        @Nullable Resource<Language> lbLu();

        @Nullable Resource<Language> liLi();

        @Nullable Resource<Language> lolUs();

        @Nullable Resource<Language> ltLt();

        @Nullable Resource<Language> lvLv();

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

        @Nullable Resource<Language> ojCa();

        @Nullable Resource<Language> plPl();

        @Nullable Resource<Language> ptBr();

        @Nullable Resource<Language> ptPt();

        @Nullable Resource<Language> qyaAa();

        @Nullable Resource<Language> roRo();

        @Nullable Resource<Language> ruRu();

        @Nullable Resource<Language> seNo();

        @Nullable Resource<Language> skSk();

        @Nullable Resource<Language> slSi();

        @Nullable Resource<Language> soSo();

        @Nullable Resource<Language> sqAl();

        @Nullable Resource<Language> srSp();

        @Nullable Resource<Language> svSe();

        @Nullable Resource<Language> taIn();

        @Nullable Resource<Language> thTh();

        @Nullable Resource<Language> tlhAa();

        @Nullable Resource<Language> trTr();

        @Nullable Resource<Language> tzlTzl();

        @Nullable Resource<Language> ukUa();

        @Nullable Resource<Language> valEs();

        @Nullable Resource<Language> vecIt();

        @Nullable Resource<Language> viVn();

        @Nullable Resource<Language> yoNg();

        @Nullable Resource<Language> zhCn();

        @Nullable Resource<Language> zhTw();

    }

    @ApiStatus.NonExtendable
    interface BlockMobilities extends Minecraft190Platform.BlockMobilities {

        @Nullable Key<Key.BlockMobility> pushOnly();

    }

    @ApiStatus.NonExtendable
    interface Colors extends Minecraft190Platform.Colors {

        @Nullable Color blackStainedHardenedClayMap();

        @Nullable Color blueStainedHardenedClayMap();

        @Nullable Color brownStainedHardenedClayMap();

        @Nullable Color cyanStainedHardenedClayMap();

        @Nullable Color grayStainedHardenedClayMap();

        @Nullable Color greenStainedHardenedClayMap();

        @Nullable Color lightBlueStainedHardenedClayMap();

        @Nullable Color limeStainedHardenedClayMap();

        @Nullable Color magentaStainedHardenedClayMap();

        @Nullable Color orangeStainedHardenedClayMap();

        @Nullable Color pinkStainedHardenedClayMap();

        @Nullable Color purpleStainedHardenedClayMap();

        @Nullable Color redStainedHardenedClayMap();

        @Nullable Color silverStainedHardenedClayMap();

        @Nullable Color whiteStainedHardenedClayMap();

        @Nullable Color yellowStainedHardenedClayMap();

    }

}
