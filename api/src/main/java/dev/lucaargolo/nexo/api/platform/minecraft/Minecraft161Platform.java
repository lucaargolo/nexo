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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft150Platform.Keys keys();

    @NotNull Minecraft146Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull Minecraft142Platform.SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull ImagesColormap colormap();

        @NotNull ImagesEntity entity();

        @NotNull ImagesEnvironment environment();

        @NotNull ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull ImagesMap map();

        @NotNull ImagesMisc misc();

        @NotNull ImagesModels models();

        @NotNull ImagesPainting painting();

        @NotNull ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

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
    interface SoundsEntity extends Minecraft146Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> donkeyAmbient();

        @NotNull Feature.Identity<SoundBase> donkeyAngry();

        @NotNull Feature.Identity<SoundBase> donkeyDeath();

        @NotNull Feature.Identity<SoundBase> donkeyHurt();

        @NotNull Feature.Identity<SoundBase> horseAmbient();

        @NotNull Feature.Identity<SoundBase> horseAngry();

        @NotNull Feature.Identity<SoundBase> horseArmor();

        @NotNull Feature.Identity<SoundBase> horseBreathe();

        @NotNull Feature.Identity<SoundBase> horseDeath();

        @NotNull Feature.Identity<SoundBase> horseGallop();

        @NotNull Feature.Identity<SoundBase> horseHurt();

        @NotNull Feature.Identity<SoundBase> horseJump();

        @NotNull Feature.Identity<SoundBase> horseLand();

        @NotNull Feature.Identity<SoundBase> horseSaddle();

        @NotNull Feature.Identity<SoundBase> horseStep();

        @NotNull Feature.Identity<SoundBase> horseStepWood();

        @NotNull Feature.Identity<SoundBase> skeletonHorseAmbient();

        @NotNull Feature.Identity<SoundBase> skeletonHorseDeath();

        @NotNull Feature.Identity<SoundBase> skeletonHorseHurt();

        @NotNull Feature.Identity<SoundBase> villagerAmbient();

        @NotNull Feature.Identity<SoundBase> villagerDeath();

        @NotNull Feature.Identity<SoundBase> villagerHurt();

        @NotNull Feature.Identity<SoundBase> villagerNo();

        @NotNull Feature.Identity<SoundBase> villagerTrade();

        @NotNull Feature.Identity<SoundBase> villagerYes();

        @NotNull Feature.Identity<SoundBase> zombieHorseAmbient();

        @NotNull Feature.Identity<SoundBase> zombieHorseDeath();

        @NotNull Feature.Identity<SoundBase> zombieHorseHurt();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft150Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> blackCarpet();

        @NotNull Feature.Identity<LootBase> blackTerracotta();

        @NotNull Feature.Identity<LootBase> blueCarpet();

        @NotNull Feature.Identity<LootBase> blueTerracotta();

        @NotNull Feature.Identity<LootBase> brownCarpet();

        @NotNull Feature.Identity<LootBase> brownTerracotta();

        @NotNull Feature.Identity<LootBase> coalBlock();

        @NotNull Feature.Identity<LootBase> cyanCarpet();

        @NotNull Feature.Identity<LootBase> cyanTerracotta();

        @NotNull Feature.Identity<LootBase> grayCarpet();

        @NotNull Feature.Identity<LootBase> grayTerracotta();

        @NotNull Feature.Identity<LootBase> greenCarpet();

        @NotNull Feature.Identity<LootBase> greenTerracotta();

        @NotNull Feature.Identity<LootBase> hayBlock();

        @NotNull Feature.Identity<LootBase> lightBlueCarpet();

        @NotNull Feature.Identity<LootBase> lightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayCarpet();

        @NotNull Feature.Identity<LootBase> lightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> limeCarpet();

        @NotNull Feature.Identity<LootBase> limeTerracotta();

        @NotNull Feature.Identity<LootBase> magentaCarpet();

        @NotNull Feature.Identity<LootBase> magentaTerracotta();

        @NotNull Feature.Identity<LootBase> orangeCarpet();

        @NotNull Feature.Identity<LootBase> orangeTerracotta();

        @NotNull Feature.Identity<LootBase> pinkCarpet();

        @NotNull Feature.Identity<LootBase> pinkTerracotta();

        @NotNull Feature.Identity<LootBase> purpleCarpet();

        @NotNull Feature.Identity<LootBase> purpleTerracotta();

        @NotNull Feature.Identity<LootBase> redCarpet();

        @NotNull Feature.Identity<LootBase> redTerracotta();

        @NotNull Feature.Identity<LootBase> terracotta();

        @NotNull Feature.Identity<LootBase> whiteCarpet();

        @NotNull Feature.Identity<LootBase> whiteTerracotta();

        @NotNull Feature.Identity<LootBase> yellowCarpet();

        @NotNull Feature.Identity<LootBase> yellowTerracotta();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft131Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> netherBridge();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft142Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> horse();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft150Platform.Commands {

        @NotNull Feature.Identity<CommandBase> playsound();

        @NotNull Feature.Identity<CommandBase> spreadplayers();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock {

        @Nullable Resource<Image> anvilBase();

        @Nullable Resource<Image> anvilTopDamaged0();

        @Nullable Resource<Image> anvilTopDamaged1();

        @Nullable Resource<Image> anvilTopDamaged2();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedFeetEnd();

        @Nullable Resource<Image> bedFeetSide();

        @Nullable Resource<Image> bedFeetTop();

        @Nullable Resource<Image> bedHeadEnd();

        @Nullable Resource<Image> bedHeadSide();

        @Nullable Resource<Image> bedHeadTop();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> bookshelf();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brewingStandBase();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> cactusBottom();

        @Nullable Resource<Image> cactusSide();

        @Nullable Resource<Image> cactusTop();

        @Nullable Resource<Image> cakeBottom();

        @Nullable Resource<Image> cakeInner();

        @Nullable Resource<Image> cakeSide();

        @Nullable Resource<Image> cakeTop();

        @Nullable Resource<Image> carrotsStage0();

        @Nullable Resource<Image> carrotsStage1();

        @Nullable Resource<Image> carrotsStage2();

        @Nullable Resource<Image> carrotsStage3();

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobblestoneMossy();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlock();

        @Nullable Resource<Image> comparatorOff();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadbush();

        @Nullable Resource<Image> destroyStage0();

        @Nullable Resource<Image> destroyStage1();

        @Nullable Resource<Image> destroyStage2();

        @Nullable Resource<Image> destroyStage3();

        @Nullable Resource<Image> destroyStage4();

        @Nullable Resource<Image> destroyStage5();

        @Nullable Resource<Image> destroyStage6();

        @Nullable Resource<Image> destroyStage7();

        @Nullable Resource<Image> destroyStage8();

        @Nullable Resource<Image> destroyStage9();

        @Nullable Resource<Image> diamondBlock();

        @Nullable Resource<Image> diamondOre();

        @Nullable Resource<Image> dirt();

        @Nullable Resource<Image> dispenserFrontHorizontal();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> doorIronLower();

        @Nullable Resource<Image> doorIronUpper();

        @Nullable Resource<Image> doorWoodLower();

        @Nullable Resource<Image> doorWoodUpper();

        @Nullable Resource<Image> dragonEgg();

        @Nullable Resource<Image> dropperFrontHorizontal();

        @Nullable Resource<Image> dropperFrontVertical();

        @Nullable Resource<Image> emeraldBlock();

        @Nullable Resource<Image> emeraldOre();

        @Nullable Resource<Image> enchantingTableBottom();

        @Nullable Resource<Image> enchantingTableSide();

        @Nullable Resource<Image> enchantingTableTop();

        @Nullable Resource<Image> endStone();

        @Nullable Resource<Image> endframeEye();

        @Nullable Resource<Image> endframeSide();

        @Nullable Resource<Image> endframeTop();

        @Nullable Resource<Image> farmlandDry();

        @Nullable Resource<Image> farmlandWet();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fireLayer0();

        @Nullable Resource<Image> fireLayer1();

        @Nullable Resource<Image> flowerDandelion();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> flowerRose();

        @Nullable Resource<Image> furnaceFrontOff();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> glass();

        @Nullable Resource<Image> glassPaneTop();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> grassSide();

        @Nullable Resource<Image> grassSideOverlay();

        @Nullable Resource<Image> grassSideSnowed();

        @Nullable Resource<Image> grassTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> hardenedClay();

        @Nullable Resource<Image> hardenedClayStainedBlack();

        @Nullable Resource<Image> hardenedClayStainedBlue();

        @Nullable Resource<Image> hardenedClayStainedBrown();

        @Nullable Resource<Image> hardenedClayStainedCyan();

        @Nullable Resource<Image> hardenedClayStainedGray();

        @Nullable Resource<Image> hardenedClayStainedGreen();

        @Nullable Resource<Image> hardenedClayStainedLightBlue();

        @Nullable Resource<Image> hardenedClayStainedLime();

        @Nullable Resource<Image> hardenedClayStainedMagenta();

        @Nullable Resource<Image> hardenedClayStainedOrange();

        @Nullable Resource<Image> hardenedClayStainedPink();

        @Nullable Resource<Image> hardenedClayStainedPurple();

        @Nullable Resource<Image> hardenedClayStainedRed();

        @Nullable Resource<Image> hardenedClayStainedSilver();

        @Nullable Resource<Image> hardenedClayStainedWhite();

        @Nullable Resource<Image> hardenedClayStainedYellow();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> itemframeBackground();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> leavesBirch();

        @Nullable Resource<Image> leavesBirchOpaque();

        @Nullable Resource<Image> leavesJungle();

        @Nullable Resource<Image> leavesJungleOpaque();

        @Nullable Resource<Image> leavesOak();

        @Nullable Resource<Image> leavesOakOpaque();

        @Nullable Resource<Image> leavesSpruce();

        @Nullable Resource<Image> leavesSpruceOpaque();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> logBirch();

        @Nullable Resource<Image> logBirchTop();

        @Nullable Resource<Image> logJungle();

        @Nullable Resource<Image> logJungleTop();

        @Nullable Resource<Image> logOak();

        @Nullable Resource<Image> logOakTop();

        @Nullable Resource<Image> logSpruce();

        @Nullable Resource<Image> logSpruceTop();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStemConnected();

        @Nullable Resource<Image> melonStemDisconnected();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mobSpawner();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomBlockSkinBrown();

        @Nullable Resource<Image> mushroomBlockSkinRed();

        @Nullable Resource<Image> mushroomBlockSkinStem();

        @Nullable Resource<Image> mushroomBrown();

        @Nullable Resource<Image> mushroomRed();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteblock();

        @Nullable Resource<Image> obsidian();

        @Nullable Resource<Image> pistonBottom();

        @Nullable Resource<Image> pistonInner();

        @Nullable Resource<Image> pistonSide();

        @Nullable Resource<Image> pistonTopNormal();

        @Nullable Resource<Image> pistonTopSticky();

        @Nullable Resource<Image> planksBirch();

        @Nullable Resource<Image> planksJungle();

        @Nullable Resource<Image> planksOak();

        @Nullable Resource<Image> planksSpruce();

        @Nullable Resource<Image> portal();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> pumpkinFaceOff();

        @Nullable Resource<Image> pumpkinFaceOn();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStemConnected();

        @Nullable Resource<Image> pumpkinStemDisconnected();

        @Nullable Resource<Image> pumpkinTop();

        @Nullable Resource<Image> quartzBlockBottom();

        @Nullable Resource<Image> quartzBlockChiseled();

        @Nullable Resource<Image> quartzBlockChiseledTop();

        @Nullable Resource<Image> quartzBlockLines();

        @Nullable Resource<Image> quartzBlockLinesTop();

        @Nullable Resource<Image> quartzBlockSide();

        @Nullable Resource<Image> quartzBlockTop();

        @Nullable Resource<Image> quartzOre();

        @Nullable Resource<Image> railActivator();

        @Nullable Resource<Image> railActivatorPowered();

        @Nullable Resource<Image> railDetector();

        @Nullable Resource<Image> railDetectorPowered();

        @Nullable Resource<Image> railGolden();

        @Nullable Resource<Image> railGoldenPowered();

        @Nullable Resource<Image> railNormal();

        @Nullable Resource<Image> railNormalTurned();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustCross();

        @Nullable Resource<Image> redstoneDustCrossOverlay();

        @Nullable Resource<Image> redstoneDustLine();

        @Nullable Resource<Image> redstoneDustLineOverlay();

        @Nullable Resource<Image> redstoneLampOff();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> redstoneTorchOn();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeaterOff();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneCarved();

        @Nullable Resource<Image> sandstoneNormal();

        @Nullable Resource<Image> sandstoneSmooth();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> saplingBirch();

        @Nullable Resource<Image> saplingJungle();

        @Nullable Resource<Image> saplingOak();

        @Nullable Resource<Image> saplingSpruce();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneSlabSide();

        @Nullable Resource<Image> stoneSlabTop();

        @Nullable Resource<Image> stonebrick();

        @Nullable Resource<Image> stonebrickCarved();

        @Nullable Resource<Image> stonebrickCracked();

        @Nullable Resource<Image> stonebrickMossy();

        @Nullable Resource<Image> tallgrass();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torchOn();

        @Nullable Resource<Image> trapdoor();

        @Nullable Resource<Image> tripWire();

        @Nullable Resource<Image> tripWireSource();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> waterlily();

        @Nullable Resource<Image> web();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> woolColoredBlack();

        @Nullable Resource<Image> woolColoredBlue();

        @Nullable Resource<Image> woolColoredBrown();

        @Nullable Resource<Image> woolColoredCyan();

        @Nullable Resource<Image> woolColoredGray();

        @Nullable Resource<Image> woolColoredGreen();

        @Nullable Resource<Image> woolColoredLightBlue();

        @Nullable Resource<Image> woolColoredLime();

        @Nullable Resource<Image> woolColoredMagenta();

        @Nullable Resource<Image> woolColoredOrange();

        @Nullable Resource<Image> woolColoredPink();

        @Nullable Resource<Image> woolColoredPurple();

        @Nullable Resource<Image> woolColoredRed();

        @Nullable Resource<Image> woolColoredSilver();

        @Nullable Resource<Image> woolColoredWhite();

        @Nullable Resource<Image> woolColoredYellow();

    }

    @ApiStatus.NonExtendable
    interface ImagesColormap {

        @Nullable Resource<Image> foliage();

        @Nullable Resource<Image> grass();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bat();

        @Nullable Resource<Image> beaconBeam();

        @Nullable Resource<Image> blaze();

        @Nullable Resource<Image> boat();

        @Nullable Resource<Image> catBlack();

        @Nullable Resource<Image> catOcelot();

        @Nullable Resource<Image> catRed();

        @Nullable Resource<Image> catSiamese();

        @Nullable Resource<Image> chestChristmas();

        @Nullable Resource<Image> chestChristmasDouble();

        @Nullable Resource<Image> chestEnder();

        @Nullable Resource<Image> chestNormal();

        @Nullable Resource<Image> chestNormalDouble();

        @Nullable Resource<Image> chestTrapped();

        @Nullable Resource<Image> chestTrappedDouble();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> cowCow();

        @Nullable Resource<Image> cowMooshroom();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> enchantingTableBook();

        @Nullable Resource<Image> endPortal();

        @Nullable Resource<Image> endercrystalEndercrystal();

        @Nullable Resource<Image> endercrystalEndercrystalBeam();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> experienceOrb();

        @Nullable Resource<Image> explosion();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> horseArmorHorseArmorDiamond();

        @Nullable Resource<Image> horseArmorHorseArmorGold();

        @Nullable Resource<Image> horseArmorHorseArmorIron();

        @Nullable Resource<Image> horseDonkey();

        @Nullable Resource<Image> horseHorseBlack();

        @Nullable Resource<Image> horseHorseBrown();

        @Nullable Resource<Image> horseHorseChestnut();

        @Nullable Resource<Image> horseHorseCreamy();

        @Nullable Resource<Image> horseHorseDarkbrown();

        @Nullable Resource<Image> horseHorseGray();

        @Nullable Resource<Image> horseHorseMarkingsBlackdots();

        @Nullable Resource<Image> horseHorseMarkingsWhite();

        @Nullable Resource<Image> horseHorseMarkingsWhitedots();

        @Nullable Resource<Image> horseHorseMarkingsWhitefield();

        @Nullable Resource<Image> horseHorseSkeleton();

        @Nullable Resource<Image> horseHorseWhite();

        @Nullable Resource<Image> horseHorseZombie();

        @Nullable Resource<Image> horseMule();

        @Nullable Resource<Image> ironGolem();

        @Nullable Resource<Image> leadKnot();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> pigPig();

        @Nullable Resource<Image> pigPigSaddle();

        @Nullable Resource<Image> sheepSheep();

        @Nullable Resource<Image> sheepSheepFur();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> silverfish();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snowman();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squid();

        @Nullable Resource<Image> steve();

        @Nullable Resource<Image> villagerButcher();

        @Nullable Resource<Image> villagerFarmer();

        @Nullable Resource<Image> villagerLibrarian();

        @Nullable Resource<Image> villagerPriest();

        @Nullable Resource<Image> villagerSmith();

        @Nullable Resource<Image> villagerVillager();

        @Nullable Resource<Image> witch();

        @Nullable Resource<Image> witherWither();

        @Nullable Resource<Image> witherWitherArmor();

        @Nullable Resource<Image> witherWitherInvulnerable();

        @Nullable Resource<Image> wolfWolf();

        @Nullable Resource<Image> wolfWolfAngry();

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfTame();

        @Nullable Resource<Image> zombieZombie();

        @Nullable Resource<Image> zombieZombieVillager();

        @Nullable Resource<Image> zombiePigman();

    }

    @ApiStatus.NonExtendable
    interface ImagesEnvironment {

        @Nullable Resource<Image> clouds();

        @Nullable Resource<Image> endSky();

        @Nullable Resource<Image> moonPhases();

        @Nullable Resource<Image> rain();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> sun();

    }

    @ApiStatus.NonExtendable
    interface ImagesFont {

        @Nullable Resource<Image> ascii();

        @Nullable Resource<Image> asciiSga();

        @Nullable Resource<Image> unicodePage00();

        @Nullable Resource<Image> unicodePage01();

        @Nullable Resource<Image> unicodePage02();

        @Nullable Resource<Image> unicodePage03();

        @Nullable Resource<Image> unicodePage04();

        @Nullable Resource<Image> unicodePage05();

        @Nullable Resource<Image> unicodePage06();

        @Nullable Resource<Image> unicodePage07();

        @Nullable Resource<Image> unicodePage09();

        @Nullable Resource<Image> unicodePage0a();

        @Nullable Resource<Image> unicodePage0b();

        @Nullable Resource<Image> unicodePage0c();

        @Nullable Resource<Image> unicodePage0d();

        @Nullable Resource<Image> unicodePage0e();

        @Nullable Resource<Image> unicodePage0f();

        @Nullable Resource<Image> unicodePage10();

        @Nullable Resource<Image> unicodePage11();

        @Nullable Resource<Image> unicodePage12();

        @Nullable Resource<Image> unicodePage13();

        @Nullable Resource<Image> unicodePage14();

        @Nullable Resource<Image> unicodePage15();

        @Nullable Resource<Image> unicodePage16();

        @Nullable Resource<Image> unicodePage17();

        @Nullable Resource<Image> unicodePage18();

        @Nullable Resource<Image> unicodePage19();

        @Nullable Resource<Image> unicodePage1a();

        @Nullable Resource<Image> unicodePage1b();

        @Nullable Resource<Image> unicodePage1c();

        @Nullable Resource<Image> unicodePage1d();

        @Nullable Resource<Image> unicodePage1e();

        @Nullable Resource<Image> unicodePage1f();

        @Nullable Resource<Image> unicodePage20();

        @Nullable Resource<Image> unicodePage21();

        @Nullable Resource<Image> unicodePage22();

        @Nullable Resource<Image> unicodePage23();

        @Nullable Resource<Image> unicodePage24();

        @Nullable Resource<Image> unicodePage25();

        @Nullable Resource<Image> unicodePage26();

        @Nullable Resource<Image> unicodePage27();

        @Nullable Resource<Image> unicodePage28();

        @Nullable Resource<Image> unicodePage29();

        @Nullable Resource<Image> unicodePage2a();

        @Nullable Resource<Image> unicodePage2b();

        @Nullable Resource<Image> unicodePage2c();

        @Nullable Resource<Image> unicodePage2d();

        @Nullable Resource<Image> unicodePage2e();

        @Nullable Resource<Image> unicodePage2f();

        @Nullable Resource<Image> unicodePage30();

        @Nullable Resource<Image> unicodePage31();

        @Nullable Resource<Image> unicodePage32();

        @Nullable Resource<Image> unicodePage33();

        @Nullable Resource<Image> unicodePage34();

        @Nullable Resource<Image> unicodePage35();

        @Nullable Resource<Image> unicodePage36();

        @Nullable Resource<Image> unicodePage37();

        @Nullable Resource<Image> unicodePage38();

        @Nullable Resource<Image> unicodePage39();

        @Nullable Resource<Image> unicodePage3a();

        @Nullable Resource<Image> unicodePage3b();

        @Nullable Resource<Image> unicodePage3c();

        @Nullable Resource<Image> unicodePage3d();

        @Nullable Resource<Image> unicodePage3e();

        @Nullable Resource<Image> unicodePage3f();

        @Nullable Resource<Image> unicodePage40();

        @Nullable Resource<Image> unicodePage41();

        @Nullable Resource<Image> unicodePage42();

        @Nullable Resource<Image> unicodePage43();

        @Nullable Resource<Image> unicodePage44();

        @Nullable Resource<Image> unicodePage45();

        @Nullable Resource<Image> unicodePage46();

        @Nullable Resource<Image> unicodePage47();

        @Nullable Resource<Image> unicodePage48();

        @Nullable Resource<Image> unicodePage49();

        @Nullable Resource<Image> unicodePage4a();

        @Nullable Resource<Image> unicodePage4b();

        @Nullable Resource<Image> unicodePage4c();

        @Nullable Resource<Image> unicodePage4d();

        @Nullable Resource<Image> unicodePage4e();

        @Nullable Resource<Image> unicodePage4f();

        @Nullable Resource<Image> unicodePage50();

        @Nullable Resource<Image> unicodePage51();

        @Nullable Resource<Image> unicodePage52();

        @Nullable Resource<Image> unicodePage53();

        @Nullable Resource<Image> unicodePage54();

        @Nullable Resource<Image> unicodePage55();

        @Nullable Resource<Image> unicodePage56();

        @Nullable Resource<Image> unicodePage57();

        @Nullable Resource<Image> unicodePage58();

        @Nullable Resource<Image> unicodePage59();

        @Nullable Resource<Image> unicodePage5a();

        @Nullable Resource<Image> unicodePage5b();

        @Nullable Resource<Image> unicodePage5c();

        @Nullable Resource<Image> unicodePage5d();

        @Nullable Resource<Image> unicodePage5e();

        @Nullable Resource<Image> unicodePage5f();

        @Nullable Resource<Image> unicodePage60();

        @Nullable Resource<Image> unicodePage61();

        @Nullable Resource<Image> unicodePage62();

        @Nullable Resource<Image> unicodePage63();

        @Nullable Resource<Image> unicodePage64();

        @Nullable Resource<Image> unicodePage65();

        @Nullable Resource<Image> unicodePage66();

        @Nullable Resource<Image> unicodePage67();

        @Nullable Resource<Image> unicodePage68();

        @Nullable Resource<Image> unicodePage69();

        @Nullable Resource<Image> unicodePage6a();

        @Nullable Resource<Image> unicodePage6b();

        @Nullable Resource<Image> unicodePage6c();

        @Nullable Resource<Image> unicodePage6d();

        @Nullable Resource<Image> unicodePage6e();

        @Nullable Resource<Image> unicodePage6f();

        @Nullable Resource<Image> unicodePage70();

        @Nullable Resource<Image> unicodePage71();

        @Nullable Resource<Image> unicodePage72();

        @Nullable Resource<Image> unicodePage73();

        @Nullable Resource<Image> unicodePage74();

        @Nullable Resource<Image> unicodePage75();

        @Nullable Resource<Image> unicodePage76();

        @Nullable Resource<Image> unicodePage77();

        @Nullable Resource<Image> unicodePage78();

        @Nullable Resource<Image> unicodePage79();

        @Nullable Resource<Image> unicodePage7a();

        @Nullable Resource<Image> unicodePage7b();

        @Nullable Resource<Image> unicodePage7c();

        @Nullable Resource<Image> unicodePage7d();

        @Nullable Resource<Image> unicodePage7e();

        @Nullable Resource<Image> unicodePage7f();

        @Nullable Resource<Image> unicodePage80();

        @Nullable Resource<Image> unicodePage81();

        @Nullable Resource<Image> unicodePage82();

        @Nullable Resource<Image> unicodePage83();

        @Nullable Resource<Image> unicodePage84();

        @Nullable Resource<Image> unicodePage85();

        @Nullable Resource<Image> unicodePage86();

        @Nullable Resource<Image> unicodePage87();

        @Nullable Resource<Image> unicodePage88();

        @Nullable Resource<Image> unicodePage89();

        @Nullable Resource<Image> unicodePage8a();

        @Nullable Resource<Image> unicodePage8b();

        @Nullable Resource<Image> unicodePage8c();

        @Nullable Resource<Image> unicodePage8d();

        @Nullable Resource<Image> unicodePage8e();

        @Nullable Resource<Image> unicodePage8f();

        @Nullable Resource<Image> unicodePage90();

        @Nullable Resource<Image> unicodePage91();

        @Nullable Resource<Image> unicodePage92();

        @Nullable Resource<Image> unicodePage93();

        @Nullable Resource<Image> unicodePage94();

        @Nullable Resource<Image> unicodePage95();

        @Nullable Resource<Image> unicodePage96();

        @Nullable Resource<Image> unicodePage97();

        @Nullable Resource<Image> unicodePage98();

        @Nullable Resource<Image> unicodePage99();

        @Nullable Resource<Image> unicodePage9a();

        @Nullable Resource<Image> unicodePage9b();

        @Nullable Resource<Image> unicodePage9c();

        @Nullable Resource<Image> unicodePage9d();

        @Nullable Resource<Image> unicodePage9e();

        @Nullable Resource<Image> unicodePage9f();

        @Nullable Resource<Image> unicodePageA0();

        @Nullable Resource<Image> unicodePageA1();

        @Nullable Resource<Image> unicodePageA2();

        @Nullable Resource<Image> unicodePageA3();

        @Nullable Resource<Image> unicodePageA4();

        @Nullable Resource<Image> unicodePageA5();

        @Nullable Resource<Image> unicodePageA6();

        @Nullable Resource<Image> unicodePageA7();

        @Nullable Resource<Image> unicodePageA8();

        @Nullable Resource<Image> unicodePageA9();

        @Nullable Resource<Image> unicodePageAa();

        @Nullable Resource<Image> unicodePageAb();

        @Nullable Resource<Image> unicodePageAc();

        @Nullable Resource<Image> unicodePageAd();

        @Nullable Resource<Image> unicodePageAe();

        @Nullable Resource<Image> unicodePageAf();

        @Nullable Resource<Image> unicodePageB0();

        @Nullable Resource<Image> unicodePageB1();

        @Nullable Resource<Image> unicodePageB2();

        @Nullable Resource<Image> unicodePageB3();

        @Nullable Resource<Image> unicodePageB4();

        @Nullable Resource<Image> unicodePageB5();

        @Nullable Resource<Image> unicodePageB6();

        @Nullable Resource<Image> unicodePageB7();

        @Nullable Resource<Image> unicodePageB8();

        @Nullable Resource<Image> unicodePageB9();

        @Nullable Resource<Image> unicodePageBa();

        @Nullable Resource<Image> unicodePageBb();

        @Nullable Resource<Image> unicodePageBc();

        @Nullable Resource<Image> unicodePageBd();

        @Nullable Resource<Image> unicodePageBe();

        @Nullable Resource<Image> unicodePageBf();

        @Nullable Resource<Image> unicodePageC0();

        @Nullable Resource<Image> unicodePageC1();

        @Nullable Resource<Image> unicodePageC2();

        @Nullable Resource<Image> unicodePageC3();

        @Nullable Resource<Image> unicodePageC4();

        @Nullable Resource<Image> unicodePageC5();

        @Nullable Resource<Image> unicodePageC6();

        @Nullable Resource<Image> unicodePageC7();

        @Nullable Resource<Image> unicodePageC8();

        @Nullable Resource<Image> unicodePageC9();

        @Nullable Resource<Image> unicodePageCa();

        @Nullable Resource<Image> unicodePageCb();

        @Nullable Resource<Image> unicodePageCc();

        @Nullable Resource<Image> unicodePageCd();

        @Nullable Resource<Image> unicodePageCe();

        @Nullable Resource<Image> unicodePageCf();

        @Nullable Resource<Image> unicodePageD0();

        @Nullable Resource<Image> unicodePageD1();

        @Nullable Resource<Image> unicodePageD2();

        @Nullable Resource<Image> unicodePageD3();

        @Nullable Resource<Image> unicodePageD4();

        @Nullable Resource<Image> unicodePageD5();

        @Nullable Resource<Image> unicodePageD6();

        @Nullable Resource<Image> unicodePageD7();

        @Nullable Resource<Image> unicodePageF9();

        @Nullable Resource<Image> unicodePageFa();

        @Nullable Resource<Image> unicodePageFb();

        @Nullable Resource<Image> unicodePageFc();

        @Nullable Resource<Image> unicodePageFd();

        @Nullable Resource<Image> unicodePageFe();

        @Nullable Resource<Image> unicodePageFf();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> achievementAchievementBackground();

        @Nullable Resource<Image> achievementAchievementIcons();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> containerAnvil();

        @Nullable Resource<Image> containerBeacon();

        @Nullable Resource<Image> containerBrewingStand();

        @Nullable Resource<Image> containerCraftingTable();

        @Nullable Resource<Image> containerCreativeInventoryTabInventory();

        @Nullable Resource<Image> containerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> containerCreativeInventoryTabItems();

        @Nullable Resource<Image> containerCreativeInventoryTabs();

        @Nullable Resource<Image> containerDispenser();

        @Nullable Resource<Image> containerEnchantingTable();

        @Nullable Resource<Image> containerFurnace();

        @Nullable Resource<Image> containerGeneric54();

        @Nullable Resource<Image> containerHopper();

        @Nullable Resource<Image> containerHorse();

        @Nullable Resource<Image> containerInventory();

        @Nullable Resource<Image> containerStatsIcons();

        @Nullable Resource<Image> containerVillager();

        @Nullable Resource<Image> demoBackground();

        @Nullable Resource<Image> icons();

        @Nullable Resource<Image> optionsBackground();

        @Nullable Resource<Image> titleBackgroundPanorama0();

        @Nullable Resource<Image> titleBackgroundPanorama1();

        @Nullable Resource<Image> titleBackgroundPanorama2();

        @Nullable Resource<Image> titleBackgroundPanorama3();

        @Nullable Resource<Image> titleBackgroundPanorama4();

        @Nullable Resource<Image> titleBackgroundPanorama5();

        @Nullable Resource<Image> titleMinecraft();

        @Nullable Resource<Image> titleMojang();

        @Nullable Resource<Image> widgets();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> appleGolden();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bed();

        @Nullable Resource<Image> beefCooked();

        @Nullable Resource<Image> beefRaw();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> boat();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> bookEnchanted();

        @Nullable Resource<Image> bookNormal();

        @Nullable Resource<Image> bookWritable();

        @Nullable Resource<Image> bookWritten();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowStandby();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> bucketEmpty();

        @Nullable Resource<Image> bucketLava();

        @Nullable Resource<Image> bucketMilk();

        @Nullable Resource<Image> bucketWater();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotGolden();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> chainmailBoots();

        @Nullable Resource<Image> chainmailChestplate();

        @Nullable Resource<Image> chainmailHelmet();

        @Nullable Resource<Image> chainmailLeggings();

        @Nullable Resource<Image> charcoal();

        @Nullable Resource<Image> chickenCooked();

        @Nullable Resource<Image> chickenRaw();

        @Nullable Resource<Image> clayBall();

        @Nullable Resource<Image> clock();

        @Nullable Resource<Image> coal();

        @Nullable Resource<Image> comparator();

        @Nullable Resource<Image> compass();

        @Nullable Resource<Image> cookie();

        @Nullable Resource<Image> diamond();

        @Nullable Resource<Image> diamondAxe();

        @Nullable Resource<Image> diamondBoots();

        @Nullable Resource<Image> diamondChestplate();

        @Nullable Resource<Image> diamondHelmet();

        @Nullable Resource<Image> diamondHoe();

        @Nullable Resource<Image> diamondHorseArmor();

        @Nullable Resource<Image> diamondLeggings();

        @Nullable Resource<Image> diamondPickaxe();

        @Nullable Resource<Image> diamondShovel();

        @Nullable Resource<Image> diamondSword();

        @Nullable Resource<Image> doorIron();

        @Nullable Resource<Image> doorWood();

        @Nullable Resource<Image> dyePowderBlack();

        @Nullable Resource<Image> dyePowderBlue();

        @Nullable Resource<Image> dyePowderBrown();

        @Nullable Resource<Image> dyePowderCyan();

        @Nullable Resource<Image> dyePowderGray();

        @Nullable Resource<Image> dyePowderGreen();

        @Nullable Resource<Image> dyePowderLightBlue();

        @Nullable Resource<Image> dyePowderLime();

        @Nullable Resource<Image> dyePowderMagenta();

        @Nullable Resource<Image> dyePowderOrange();

        @Nullable Resource<Image> dyePowderPink();

        @Nullable Resource<Image> dyePowderPurple();

        @Nullable Resource<Image> dyePowderRed();

        @Nullable Resource<Image> dyePowderSilver();

        @Nullable Resource<Image> dyePowderWhite();

        @Nullable Resource<Image> dyePowderYellow();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fireball();

        @Nullable Resource<Image> fireworks();

        @Nullable Resource<Image> fireworksCharge();

        @Nullable Resource<Image> fireworksChargeOverlay();

        @Nullable Resource<Image> fishCooked();

        @Nullable Resource<Image> fishRaw();

        @Nullable Resource<Image> fishingRodCast();

        @Nullable Resource<Image> fishingRodUncast();

        @Nullable Resource<Image> flint();

        @Nullable Resource<Image> flintAndSteel();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goldAxe();

        @Nullable Resource<Image> goldBoots();

        @Nullable Resource<Image> goldChestplate();

        @Nullable Resource<Image> goldHelmet();

        @Nullable Resource<Image> goldHoe();

        @Nullable Resource<Image> goldHorseArmor();

        @Nullable Resource<Image> goldIngot();

        @Nullable Resource<Image> goldLeggings();

        @Nullable Resource<Image> goldNugget();

        @Nullable Resource<Image> goldPickaxe();

        @Nullable Resource<Image> goldShovel();

        @Nullable Resource<Image> goldSword();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> ironAxe();

        @Nullable Resource<Image> ironBoots();

        @Nullable Resource<Image> ironChestplate();

        @Nullable Resource<Image> ironHelmet();

        @Nullable Resource<Image> ironHoe();

        @Nullable Resource<Image> ironHorseArmor();

        @Nullable Resource<Image> ironIngot();

        @Nullable Resource<Image> ironLeggings();

        @Nullable Resource<Image> ironPickaxe();

        @Nullable Resource<Image> ironShovel();

        @Nullable Resource<Image> ironSword();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> lead();

        @Nullable Resource<Image> leather();

        @Nullable Resource<Image> leatherBoots();

        @Nullable Resource<Image> leatherBootsOverlay();

        @Nullable Resource<Image> leatherChestplate();

        @Nullable Resource<Image> leatherChestplateOverlay();

        @Nullable Resource<Image> leatherHelmet();

        @Nullable Resource<Image> leatherHelmetOverlay();

        @Nullable Resource<Image> leatherLeggings();

        @Nullable Resource<Image> leatherLeggingsOverlay();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> mapEmpty();

        @Nullable Resource<Image> mapFilled();

        @Nullable Resource<Image> melon();

        @Nullable Resource<Image> melonSpeckled();

        @Nullable Resource<Image> minecartChest();

        @Nullable Resource<Image> minecartFurnace();

        @Nullable Resource<Image> minecartHopper();

        @Nullable Resource<Image> minecartNormal();

        @Nullable Resource<Image> minecartTnt();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> netherbrick();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> porkchopCooked();

        @Nullable Resource<Image> porkchopRaw();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potatoBaked();

        @Nullable Resource<Image> potatoPoisonous();

        @Nullable Resource<Image> potionBottleDrinkable();

        @Nullable Resource<Image> potionBottleEmpty();

        @Nullable Resource<Image> potionBottleSplash();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> quiver();

        @Nullable Resource<Image> record11();

        @Nullable Resource<Image> record13();

        @Nullable Resource<Image> recordBlocks();

        @Nullable Resource<Image> recordCat();

        @Nullable Resource<Image> recordChirp();

        @Nullable Resource<Image> recordFar();

        @Nullable Resource<Image> recordMall();

        @Nullable Resource<Image> recordMellohi();

        @Nullable Resource<Image> recordStal();

        @Nullable Resource<Image> recordStrad();

        @Nullable Resource<Image> recordWait();

        @Nullable Resource<Image> recordWard();

        @Nullable Resource<Image> redstoneDust();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> ruby();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> seedsMelon();

        @Nullable Resource<Image> seedsPumpkin();

        @Nullable Resource<Image> seedsWheat();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> skullCreeper();

        @Nullable Resource<Image> skullSkeleton();

        @Nullable Resource<Image> skullSteve();

        @Nullable Resource<Image> skullWither();

        @Nullable Resource<Image> skullZombie();

        @Nullable Resource<Image> slimeball();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spiderEyeFermented();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> woodAxe();

        @Nullable Resource<Image> woodHoe();

        @Nullable Resource<Image> woodPickaxe();

        @Nullable Resource<Image> woodShovel();

        @Nullable Resource<Image> woodSword();

    }

    @ApiStatus.NonExtendable
    interface ImagesMap {

        @Nullable Resource<Image> mapBackground();

        @Nullable Resource<Image> mapIcons();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc {

        @Nullable Resource<Image> enchantedItemGlint();

        @Nullable Resource<Image> pumpkinblur();

        @Nullable Resource<Image> shadow();

        @Nullable Resource<Image> underwater();

        @Nullable Resource<Image> unknownPack();

        @Nullable Resource<Image> vignette();

    }

    @ApiStatus.NonExtendable
    interface ImagesModels {

        @Nullable Resource<Image> armorChainmailLayer1();

        @Nullable Resource<Image> armorChainmailLayer2();

        @Nullable Resource<Image> armorDiamondLayer1();

        @Nullable Resource<Image> armorDiamondLayer2();

        @Nullable Resource<Image> armorGoldLayer1();

        @Nullable Resource<Image> armorGoldLayer2();

        @Nullable Resource<Image> armorIronLayer1();

        @Nullable Resource<Image> armorIronLayer2();

        @Nullable Resource<Image> armorLeatherLayer1();

        @Nullable Resource<Image> armorLeatherLayer1Overlay();

        @Nullable Resource<Image> armorLeatherLayer2();

        @Nullable Resource<Image> armorLeatherLayer2Overlay();

    }

    @ApiStatus.NonExtendable
    interface ImagesPainting {

        @Nullable Resource<Image> paintingsKristofferZetterstrand();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle {

        @Nullable Resource<Image> footprint();

        @Nullable Resource<Image> particles();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft150Platform.ModelsBlock {

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanTerracotta();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayTerracotta();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueTerracotta();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> lightGrayTerracotta();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeTerracotta();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaTerracotta();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeTerracotta();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleTerracotta();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redTerracotta();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowTerracotta();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft150Platform.ModelsItem {

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanTerracotta();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayTerracotta();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueTerracotta();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> lightGrayTerracotta();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeTerracotta();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaTerracotta();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeTerracotta();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleTerracotta();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redTerracotta();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowTerracotta();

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
