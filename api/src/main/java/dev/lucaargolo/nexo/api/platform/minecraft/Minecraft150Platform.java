package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft150Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Minecraft146Platform.Sounds sounds();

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

    @NotNull Keys keys();

    @NotNull Minecraft146Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft131Platform.LootsChest chest();

        @NotNull Minecraft142Platform.LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull Minecraft142Platform.ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull ImagesEnvironment environment();

        @NotNull Minecraft110Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft142Platform.ImagesMisc misc();

        @NotNull Minecraft142Platform.ImagesMob mob();

        @NotNull ImagesTextures textures();

        @NotNull Minecraft100Platform.ImagesTitle title();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull Minecraft100Platform.BlockShapes blockShape();

        @NotNull Minecraft142Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft100Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft100Platform.FluidSounds fluidSound();

        @NotNull Minecraft100Platform.SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull Minecraft100Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft100Platform.RenderLayers renderLayer();

        @NotNull Minecraft142Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft146Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> activatorRail();

        @NotNull Feature.Identity<BlockBase> daylightDetector();

        @NotNull Feature.Identity<BlockBase> dropper();

        @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> hopper();

        @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> netherQuartzOre();

        @NotNull Feature.Identity<BlockBase> quartzBlock();

        @NotNull Feature.Identity<BlockBase> quartzSlab();

        @NotNull Feature.Identity<BlockBase> quartzStairs();

        @NotNull Feature.Identity<BlockBase> redstoneBlock();

        @NotNull Feature.Identity<BlockBase> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft146Platform.Items {

        @NotNull Feature.Identity<ItemBase> activatorRail();

        @NotNull Feature.Identity<ItemBase> comparator();

        @NotNull Feature.Identity<ItemBase> daylightDetector();

        @NotNull Feature.Identity<ItemBase> dropper();

        @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> hopper();

        @NotNull Feature.Identity<ItemBase> hopperMinecart();

        @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> netherBrick();

        @NotNull Feature.Identity<ItemBase> netherQuartzOre();

        @NotNull Feature.Identity<ItemBase> quartz();

        @NotNull Feature.Identity<ItemBase> quartzBlock();

        @NotNull Feature.Identity<ItemBase> quartzSlab();

        @NotNull Feature.Identity<ItemBase> quartzStairs();

        @NotNull Feature.Identity<ItemBase> redstoneBlock();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft146Platform.Entities {

        @NotNull Feature.Identity<EntityBase> chestMinecart();

        @NotNull Feature.Identity<EntityBase> furnaceMinecart();

        @NotNull Feature.Identity<EntityBase> hopperMinecart();

        @NotNull Feature.Identity<EntityBase> spawnerMinecart();

        @NotNull Feature.Identity<EntityBase> tntMinecart();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft146Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> activatorRail();

        @NotNull Feature.Identity<LootBase> daylightDetector();

        @NotNull Feature.Identity<LootBase> dropper();

        @NotNull Feature.Identity<LootBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> hopper();

        @NotNull Feature.Identity<LootBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> netherQuartzOre();

        @NotNull Feature.Identity<LootBase> quartzBlock();

        @NotNull Feature.Identity<LootBase> quartzSlab();

        @NotNull Feature.Identity<LootBase> quartzStairs();

        @NotNull Feature.Identity<LootBase> redstoneBlock();

        @NotNull Feature.Identity<LootBase> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft144Platform.Commands {

        @NotNull Feature.Identity<CommandBase> effect();

        @NotNull Feature.Identity<CommandBase> scoreboard();

    }

    @ApiStatus.NonExtendable
    interface ImagesEnvironment extends Minecraft100Platform.ImagesEnvironment {

        @Nullable Resource<Image> moon();

        @Nullable Resource<Image> moonPhases();

        @Nullable Resource<Image> sun();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> alchemy();

        @Nullable Resource<Image> allitems();

        @Nullable Resource<Image> background();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> container();

        @Nullable Resource<Image> crafting();

        @Nullable Resource<Image> crashLogo();

        @Nullable Resource<Image> creativeInvListItems();

        @Nullable Resource<Image> creativeInvSearch();

        @Nullable Resource<Image> creativeInvSurvivalInv();

        @Nullable Resource<Image> demoBg();

        @Nullable Resource<Image> enchant();

        @Nullable Resource<Image> furnace();

        @Nullable Resource<Image> gui();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> icons();

        @Nullable Resource<Image> inventory();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> repair();

        @Nullable Resource<Image> slot();

        @Nullable Resource<Image> trading();

        @Nullable Resource<Image> trap();

        @Nullable Resource<Image> unknownPack();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft146Platform.ImagesItem {

        @Nullable Resource<Image> chestsTrapLarge();

        @Nullable Resource<Image> chestsTrapSmall();

    }

    @ApiStatus.NonExtendable
    interface ImagesTextures {

        @Nullable Resource<Image> blocksActivatorrail();

        @Nullable Resource<Image> blocksActivatorrailPowered();

        @Nullable Resource<Image> blocksAnvilBase();

        @Nullable Resource<Image> blocksAnvilTop();

        @Nullable Resource<Image> blocksAnvilTopDamaged1();

        @Nullable Resource<Image> blocksAnvilTopDamaged2();

        @Nullable Resource<Image> blocksBeacon();

        @Nullable Resource<Image> blocksBedFeetEnd();

        @Nullable Resource<Image> blocksBedFeetSide();

        @Nullable Resource<Image> blocksBedFeetTop();

        @Nullable Resource<Image> blocksBedHeadEnd();

        @Nullable Resource<Image> blocksBedHeadSide();

        @Nullable Resource<Image> blocksBedHeadTop();

        @Nullable Resource<Image> blocksBedrock();

        @Nullable Resource<Image> blocksBlockdiamond();

        @Nullable Resource<Image> blocksBlockemerald();

        @Nullable Resource<Image> blocksBlockgold();

        @Nullable Resource<Image> blocksBlockiron();

        @Nullable Resource<Image> blocksBlocklapis();

        @Nullable Resource<Image> blocksBlockredstone();

        @Nullable Resource<Image> blocksBookshelf();

        @Nullable Resource<Image> blocksBrewingstand();

        @Nullable Resource<Image> blocksBrewingstandBase();

        @Nullable Resource<Image> blocksBrick();

        @Nullable Resource<Image> blocksCactusBottom();

        @Nullable Resource<Image> blocksCactusSide();

        @Nullable Resource<Image> blocksCactusTop();

        @Nullable Resource<Image> blocksCakeBottom();

        @Nullable Resource<Image> blocksCakeInner();

        @Nullable Resource<Image> blocksCakeSide();

        @Nullable Resource<Image> blocksCakeTop();

        @Nullable Resource<Image> blocksCarrots0();

        @Nullable Resource<Image> blocksCarrots1();

        @Nullable Resource<Image> blocksCarrots2();

        @Nullable Resource<Image> blocksCarrots3();

        @Nullable Resource<Image> blocksCauldronBottom();

        @Nullable Resource<Image> blocksCauldronInner();

        @Nullable Resource<Image> blocksCauldronSide();

        @Nullable Resource<Image> blocksCauldronTop();

        @Nullable Resource<Image> blocksClay();

        @Nullable Resource<Image> blocksCloth0();

        @Nullable Resource<Image> blocksCloth1();

        @Nullable Resource<Image> blocksCloth10();

        @Nullable Resource<Image> blocksCloth11();

        @Nullable Resource<Image> blocksCloth12();

        @Nullable Resource<Image> blocksCloth13();

        @Nullable Resource<Image> blocksCloth14();

        @Nullable Resource<Image> blocksCloth15();

        @Nullable Resource<Image> blocksCloth2();

        @Nullable Resource<Image> blocksCloth3();

        @Nullable Resource<Image> blocksCloth4();

        @Nullable Resource<Image> blocksCloth5();

        @Nullable Resource<Image> blocksCloth6();

        @Nullable Resource<Image> blocksCloth7();

        @Nullable Resource<Image> blocksCloth8();

        @Nullable Resource<Image> blocksCloth9();

        @Nullable Resource<Image> blocksCocoa0();

        @Nullable Resource<Image> blocksCocoa1();

        @Nullable Resource<Image> blocksCocoa2();

        @Nullable Resource<Image> blocksCommandblock();

        @Nullable Resource<Image> blocksComparator();

        @Nullable Resource<Image> blocksComparatorLit();

        @Nullable Resource<Image> blocksCrops0();

        @Nullable Resource<Image> blocksCrops1();

        @Nullable Resource<Image> blocksCrops2();

        @Nullable Resource<Image> blocksCrops3();

        @Nullable Resource<Image> blocksCrops4();

        @Nullable Resource<Image> blocksCrops5();

        @Nullable Resource<Image> blocksCrops6();

        @Nullable Resource<Image> blocksCrops7();

        @Nullable Resource<Image> blocksDaylightdetectorSide();

        @Nullable Resource<Image> blocksDaylightdetectorTop();

        @Nullable Resource<Image> blocksDeadbush();

        @Nullable Resource<Image> blocksDestroy0();

        @Nullable Resource<Image> blocksDestroy1();

        @Nullable Resource<Image> blocksDestroy2();

        @Nullable Resource<Image> blocksDestroy3();

        @Nullable Resource<Image> blocksDestroy4();

        @Nullable Resource<Image> blocksDestroy5();

        @Nullable Resource<Image> blocksDestroy6();

        @Nullable Resource<Image> blocksDestroy7();

        @Nullable Resource<Image> blocksDestroy8();

        @Nullable Resource<Image> blocksDestroy9();

        @Nullable Resource<Image> blocksDetectorrail();

        @Nullable Resource<Image> blocksDetectorrailOn();

        @Nullable Resource<Image> blocksDirt();

        @Nullable Resource<Image> blocksDispenserFront();

        @Nullable Resource<Image> blocksDispenserFrontVertical();

        @Nullable Resource<Image> blocksDoorironLower();

        @Nullable Resource<Image> blocksDoorironUpper();

        @Nullable Resource<Image> blocksDoorwoodLower();

        @Nullable Resource<Image> blocksDoorwoodUpper();

        @Nullable Resource<Image> blocksDragonegg();

        @Nullable Resource<Image> blocksDropperFront();

        @Nullable Resource<Image> blocksDropperFrontVertical();

        @Nullable Resource<Image> blocksEnchantmentBottom();

        @Nullable Resource<Image> blocksEnchantmentSide();

        @Nullable Resource<Image> blocksEnchantmentTop();

        @Nullable Resource<Image> blocksEndframeEye();

        @Nullable Resource<Image> blocksEndframeSide();

        @Nullable Resource<Image> blocksEndframeTop();

        @Nullable Resource<Image> blocksFarmlandDry();

        @Nullable Resource<Image> blocksFarmlandWet();

        @Nullable Resource<Image> blocksFenceiron();

        @Nullable Resource<Image> blocksFern();

        @Nullable Resource<Image> blocksFire0();

        @Nullable Resource<Image> blocksFire1();

        @Nullable Resource<Image> blocksFlower();

        @Nullable Resource<Image> blocksFlowerpot();

        @Nullable Resource<Image> blocksFurnaceFront();

        @Nullable Resource<Image> blocksFurnaceFrontLit();

        @Nullable Resource<Image> blocksFurnaceSide();

        @Nullable Resource<Image> blocksFurnaceTop();

        @Nullable Resource<Image> blocksGlass();

        @Nullable Resource<Image> blocksGoldenrail();

        @Nullable Resource<Image> blocksGoldenrailPowered();

        @Nullable Resource<Image> blocksGrassSide();

        @Nullable Resource<Image> blocksGrassSideOverlay();

        @Nullable Resource<Image> blocksGrassTop();

        @Nullable Resource<Image> blocksGravel();

        @Nullable Resource<Image> blocksHellrock();

        @Nullable Resource<Image> blocksHellsand();

        @Nullable Resource<Image> blocksHopper();

        @Nullable Resource<Image> blocksHopperInside();

        @Nullable Resource<Image> blocksHopperTop();

        @Nullable Resource<Image> blocksIce();

        @Nullable Resource<Image> blocksItemframeBack();

        @Nullable Resource<Image> blocksJukeboxTop();

        @Nullable Resource<Image> blocksLadder();

        @Nullable Resource<Image> blocksLava();

        @Nullable Resource<Image> blocksLavaFlow();

        @Nullable Resource<Image> blocksLeaves();

        @Nullable Resource<Image> blocksLeavesJungle();

        @Nullable Resource<Image> blocksLeavesJungleOpaque();

        @Nullable Resource<Image> blocksLeavesOpaque();

        @Nullable Resource<Image> blocksLeavesSpruce();

        @Nullable Resource<Image> blocksLeavesSpruceOpaque();

        @Nullable Resource<Image> blocksLever();

        @Nullable Resource<Image> blocksLightgem();

        @Nullable Resource<Image> blocksMelonSide();

        @Nullable Resource<Image> blocksMelonTop();

        @Nullable Resource<Image> blocksMobspawner();

        @Nullable Resource<Image> blocksMushroomBrown();

        @Nullable Resource<Image> blocksMushroomInside();

        @Nullable Resource<Image> blocksMushroomRed();

        @Nullable Resource<Image> blocksMushroomSkinBrown();

        @Nullable Resource<Image> blocksMushroomSkinRed();

        @Nullable Resource<Image> blocksMushroomSkinStem();

        @Nullable Resource<Image> blocksMusicblock();

        @Nullable Resource<Image> blocksMycelSide();

        @Nullable Resource<Image> blocksMycelTop();

        @Nullable Resource<Image> blocksNetherbrick();

        @Nullable Resource<Image> blocksNetherquartz();

        @Nullable Resource<Image> blocksNetherstalk0();

        @Nullable Resource<Image> blocksNetherstalk1();

        @Nullable Resource<Image> blocksNetherstalk2();

        @Nullable Resource<Image> blocksObsidian();

        @Nullable Resource<Image> blocksOrecoal();

        @Nullable Resource<Image> blocksOrediamond();

        @Nullable Resource<Image> blocksOreemerald();

        @Nullable Resource<Image> blocksOregold();

        @Nullable Resource<Image> blocksOreiron();

        @Nullable Resource<Image> blocksOrelapis();

        @Nullable Resource<Image> blocksOreredstone();

        @Nullable Resource<Image> blocksPistonBottom();

        @Nullable Resource<Image> blocksPistonInnerTop();

        @Nullable Resource<Image> blocksPistonSide();

        @Nullable Resource<Image> blocksPistonTop();

        @Nullable Resource<Image> blocksPistonTopSticky();

        @Nullable Resource<Image> blocksPortal();

        @Nullable Resource<Image> blocksPotatoes0();

        @Nullable Resource<Image> blocksPotatoes1();

        @Nullable Resource<Image> blocksPotatoes2();

        @Nullable Resource<Image> blocksPotatoes3();

        @Nullable Resource<Image> blocksPumpkinFace();

        @Nullable Resource<Image> blocksPumpkinJack();

        @Nullable Resource<Image> blocksPumpkinSide();

        @Nullable Resource<Image> blocksPumpkinTop();

        @Nullable Resource<Image> blocksQuartzblockBottom();

        @Nullable Resource<Image> blocksQuartzblockChiseled();

        @Nullable Resource<Image> blocksQuartzblockChiseledTop();

        @Nullable Resource<Image> blocksQuartzblockLines();

        @Nullable Resource<Image> blocksQuartzblockLinesTop();

        @Nullable Resource<Image> blocksQuartzblockSide();

        @Nullable Resource<Image> blocksQuartzblockTop();

        @Nullable Resource<Image> blocksRail();

        @Nullable Resource<Image> blocksRailTurn();

        @Nullable Resource<Image> blocksRedstonedustCross();

        @Nullable Resource<Image> blocksRedstonedustCrossOverlay();

        @Nullable Resource<Image> blocksRedstonedustLine();

        @Nullable Resource<Image> blocksRedstonedustLineOverlay();

        @Nullable Resource<Image> blocksRedstonelight();

        @Nullable Resource<Image> blocksRedstonelightLit();

        @Nullable Resource<Image> blocksRedtorch();

        @Nullable Resource<Image> blocksRedtorchLit();

        @Nullable Resource<Image> blocksReeds();

        @Nullable Resource<Image> blocksRepeater();

        @Nullable Resource<Image> blocksRepeaterLit();

        @Nullable Resource<Image> blocksRose();

        @Nullable Resource<Image> blocksSand();

        @Nullable Resource<Image> blocksSandstoneBottom();

        @Nullable Resource<Image> blocksSandstoneCarved();

        @Nullable Resource<Image> blocksSandstoneSide();

        @Nullable Resource<Image> blocksSandstoneSmooth();

        @Nullable Resource<Image> blocksSandstoneTop();

        @Nullable Resource<Image> blocksSapling();

        @Nullable Resource<Image> blocksSaplingBirch();

        @Nullable Resource<Image> blocksSaplingJungle();

        @Nullable Resource<Image> blocksSaplingSpruce();

        @Nullable Resource<Image> blocksSnow();

        @Nullable Resource<Image> blocksSnowSide();

        @Nullable Resource<Image> blocksSponge();

        @Nullable Resource<Image> blocksStemBent();

        @Nullable Resource<Image> blocksStemStraight();

        @Nullable Resource<Image> blocksStone();

        @Nullable Resource<Image> blocksStonebrick();

        @Nullable Resource<Image> blocksStonebricksmooth();

        @Nullable Resource<Image> blocksStonebricksmoothCarved();

        @Nullable Resource<Image> blocksStonebricksmoothCracked();

        @Nullable Resource<Image> blocksStonebricksmoothMossy();

        @Nullable Resource<Image> blocksStonemoss();

        @Nullable Resource<Image> blocksStoneslabSide();

        @Nullable Resource<Image> blocksStoneslabTop();

        @Nullable Resource<Image> blocksTallgrass();

        @Nullable Resource<Image> blocksThinglassTop();

        @Nullable Resource<Image> blocksTntBottom();

        @Nullable Resource<Image> blocksTntSide();

        @Nullable Resource<Image> blocksTntTop();

        @Nullable Resource<Image> blocksTorch();

        @Nullable Resource<Image> blocksTrapdoor();

        @Nullable Resource<Image> blocksTreeBirch();

        @Nullable Resource<Image> blocksTreeJungle();

        @Nullable Resource<Image> blocksTreeSide();

        @Nullable Resource<Image> blocksTreeSpruce();

        @Nullable Resource<Image> blocksTreeTop();

        @Nullable Resource<Image> blocksTripwire();

        @Nullable Resource<Image> blocksTripwiresource();

        @Nullable Resource<Image> blocksVine();

        @Nullable Resource<Image> blocksWater();

        @Nullable Resource<Image> blocksWaterFlow();

        @Nullable Resource<Image> blocksWaterlily();

        @Nullable Resource<Image> blocksWeb();

        @Nullable Resource<Image> blocksWhitestone();

        @Nullable Resource<Image> blocksWood();

        @Nullable Resource<Image> blocksWoodBirch();

        @Nullable Resource<Image> blocksWoodJungle();

        @Nullable Resource<Image> blocksWoodSpruce();

        @Nullable Resource<Image> blocksWorkbenchFront();

        @Nullable Resource<Image> blocksWorkbenchSide();

        @Nullable Resource<Image> blocksWorkbenchTop();

        @Nullable Resource<Image> itemsApple();

        @Nullable Resource<Image> itemsApplegold();

        @Nullable Resource<Image> itemsArrow();

        @Nullable Resource<Image> itemsBed();

        @Nullable Resource<Image> itemsBeefcooked();

        @Nullable Resource<Image> itemsBeefraw();

        @Nullable Resource<Image> itemsBlazepowder();

        @Nullable Resource<Image> itemsBlazerod();

        @Nullable Resource<Image> itemsBoat();

        @Nullable Resource<Image> itemsBone();

        @Nullable Resource<Image> itemsBook();

        @Nullable Resource<Image> itemsBootschain();

        @Nullable Resource<Image> itemsBootscloth();

        @Nullable Resource<Image> itemsBootsclothOverlay();

        @Nullable Resource<Image> itemsBootsdiamond();

        @Nullable Resource<Image> itemsBootsgold();

        @Nullable Resource<Image> itemsBootsiron();

        @Nullable Resource<Image> itemsBow();

        @Nullable Resource<Image> itemsBowPull0();

        @Nullable Resource<Image> itemsBowPull1();

        @Nullable Resource<Image> itemsBowPull2();

        @Nullable Resource<Image> itemsBowl();

        @Nullable Resource<Image> itemsBread();

        @Nullable Resource<Image> itemsBrewingstand();

        @Nullable Resource<Image> itemsBrick();

        @Nullable Resource<Image> itemsBucket();

        @Nullable Resource<Image> itemsBucketlava();

        @Nullable Resource<Image> itemsBucketwater();

        @Nullable Resource<Image> itemsCake();

        @Nullable Resource<Image> itemsCarrotgolden();

        @Nullable Resource<Image> itemsCarrotonastick();

        @Nullable Resource<Image> itemsCarrots();

        @Nullable Resource<Image> itemsCauldron();

        @Nullable Resource<Image> itemsChestplatechain();

        @Nullable Resource<Image> itemsChestplatecloth();

        @Nullable Resource<Image> itemsChestplateclothOverlay();

        @Nullable Resource<Image> itemsChestplatediamond();

        @Nullable Resource<Image> itemsChestplategold();

        @Nullable Resource<Image> itemsChestplateiron();

        @Nullable Resource<Image> itemsChickencooked();

        @Nullable Resource<Image> itemsChickenraw();

        @Nullable Resource<Image> itemsClay();

        @Nullable Resource<Image> itemsClock();

        @Nullable Resource<Image> itemsCoal();

        @Nullable Resource<Image> itemsComparator();

        @Nullable Resource<Image> itemsCompass();

        @Nullable Resource<Image> itemsCookie();

        @Nullable Resource<Image> itemsDiamond();

        @Nullable Resource<Image> itemsDiode();

        @Nullable Resource<Image> itemsDooriron();

        @Nullable Resource<Image> itemsDoorwood();

        @Nullable Resource<Image> itemsDyepowderBlack();

        @Nullable Resource<Image> itemsDyepowderBlue();

        @Nullable Resource<Image> itemsDyepowderBrown();

        @Nullable Resource<Image> itemsDyepowderCyan();

        @Nullable Resource<Image> itemsDyepowderGray();

        @Nullable Resource<Image> itemsDyepowderGreen();

        @Nullable Resource<Image> itemsDyepowderLightblue();

        @Nullable Resource<Image> itemsDyepowderLime();

        @Nullable Resource<Image> itemsDyepowderMagenta();

        @Nullable Resource<Image> itemsDyepowderOrange();

        @Nullable Resource<Image> itemsDyepowderPink();

        @Nullable Resource<Image> itemsDyepowderPurple();

        @Nullable Resource<Image> itemsDyepowderRed();

        @Nullable Resource<Image> itemsDyepowderSilver();

        @Nullable Resource<Image> itemsDyepowderWhite();

        @Nullable Resource<Image> itemsDyepowderYellow();

        @Nullable Resource<Image> itemsEgg();

        @Nullable Resource<Image> itemsEmerald();

        @Nullable Resource<Image> itemsEmptymap();

        @Nullable Resource<Image> itemsEnchantedbook();

        @Nullable Resource<Image> itemsEnderpearl();

        @Nullable Resource<Image> itemsExpbottle();

        @Nullable Resource<Image> itemsEyeofender();

        @Nullable Resource<Image> itemsFeather();

        @Nullable Resource<Image> itemsFermentedspidereye();

        @Nullable Resource<Image> itemsFireball();

        @Nullable Resource<Image> itemsFireworks();

        @Nullable Resource<Image> itemsFireworkscharge();

        @Nullable Resource<Image> itemsFireworkschargeOverlay();

        @Nullable Resource<Image> itemsFishcooked();

        @Nullable Resource<Image> itemsFishingrod();

        @Nullable Resource<Image> itemsFishingrodEmpty();

        @Nullable Resource<Image> itemsFishraw();

        @Nullable Resource<Image> itemsFlint();

        @Nullable Resource<Image> itemsFlintandsteel();

        @Nullable Resource<Image> itemsFlowerpot();

        @Nullable Resource<Image> itemsFrame();

        @Nullable Resource<Image> itemsGhasttear();

        @Nullable Resource<Image> itemsGlassbottle();

        @Nullable Resource<Image> itemsGoldnugget();

        @Nullable Resource<Image> itemsHatchetdiamond();

        @Nullable Resource<Image> itemsHatchetgold();

        @Nullable Resource<Image> itemsHatchetiron();

        @Nullable Resource<Image> itemsHatchetstone();

        @Nullable Resource<Image> itemsHatchetwood();

        @Nullable Resource<Image> itemsHelmetchain();

        @Nullable Resource<Image> itemsHelmetcloth();

        @Nullable Resource<Image> itemsHelmetclothOverlay();

        @Nullable Resource<Image> itemsHelmetdiamond();

        @Nullable Resource<Image> itemsHelmetgold();

        @Nullable Resource<Image> itemsHelmetiron();

        @Nullable Resource<Image> itemsHoediamond();

        @Nullable Resource<Image> itemsHoegold();

        @Nullable Resource<Image> itemsHoeiron();

        @Nullable Resource<Image> itemsHoestone();

        @Nullable Resource<Image> itemsHoewood();

        @Nullable Resource<Image> itemsHopper();

        @Nullable Resource<Image> itemsIngotgold();

        @Nullable Resource<Image> itemsIngotiron();

        @Nullable Resource<Image> itemsLeather();

        @Nullable Resource<Image> itemsLeggingschain();

        @Nullable Resource<Image> itemsLeggingscloth();

        @Nullable Resource<Image> itemsLeggingsclothOverlay();

        @Nullable Resource<Image> itemsLeggingsdiamond();

        @Nullable Resource<Image> itemsLeggingsgold();

        @Nullable Resource<Image> itemsLeggingsiron();

        @Nullable Resource<Image> itemsMagmacream();

        @Nullable Resource<Image> itemsMap();

        @Nullable Resource<Image> itemsMelon();

        @Nullable Resource<Image> itemsMilk();

        @Nullable Resource<Image> itemsMinecart();

        @Nullable Resource<Image> itemsMinecartchest();

        @Nullable Resource<Image> itemsMinecartfurnace();

        @Nullable Resource<Image> itemsMinecarthopper();

        @Nullable Resource<Image> itemsMinecarttnt();

        @Nullable Resource<Image> itemsMonsterplacer();

        @Nullable Resource<Image> itemsMonsterplacerOverlay();

        @Nullable Resource<Image> itemsMushroomstew();

        @Nullable Resource<Image> itemsNetherbrick();

        @Nullable Resource<Image> itemsNetherquartz();

        @Nullable Resource<Image> itemsNetherstalkseeds();

        @Nullable Resource<Image> itemsNetherstar();

        @Nullable Resource<Image> itemsPainting();

        @Nullable Resource<Image> itemsPaper();

        @Nullable Resource<Image> itemsPickaxediamond();

        @Nullable Resource<Image> itemsPickaxegold();

        @Nullable Resource<Image> itemsPickaxeiron();

        @Nullable Resource<Image> itemsPickaxestone();

        @Nullable Resource<Image> itemsPickaxewood();

        @Nullable Resource<Image> itemsPorkchopcooked();

        @Nullable Resource<Image> itemsPorkchopraw();

        @Nullable Resource<Image> itemsPotato();

        @Nullable Resource<Image> itemsPotatobaked();

        @Nullable Resource<Image> itemsPotatopoisonous();

        @Nullable Resource<Image> itemsPotion();

        @Nullable Resource<Image> itemsPotionContents();

        @Nullable Resource<Image> itemsPotionSplash();

        @Nullable Resource<Image> itemsPumpkinpie();

        @Nullable Resource<Image> itemsQuiver();

        @Nullable Resource<Image> itemsRecord11();

        @Nullable Resource<Image> itemsRecord13();

        @Nullable Resource<Image> itemsRecordBlocks();

        @Nullable Resource<Image> itemsRecordCat();

        @Nullable Resource<Image> itemsRecordChirp();

        @Nullable Resource<Image> itemsRecordFar();

        @Nullable Resource<Image> itemsRecordMall();

        @Nullable Resource<Image> itemsRecordMellohi();

        @Nullable Resource<Image> itemsRecordStal();

        @Nullable Resource<Image> itemsRecordStrad();

        @Nullable Resource<Image> itemsRecordWait();

        @Nullable Resource<Image> itemsRecordWard();

        @Nullable Resource<Image> itemsRedstone();

        @Nullable Resource<Image> itemsReeds();

        @Nullable Resource<Image> itemsRottenflesh();

        @Nullable Resource<Image> itemsRuby();

        @Nullable Resource<Image> itemsSaddle();

        @Nullable Resource<Image> itemsSeeds();

        @Nullable Resource<Image> itemsSeedsMelon();

        @Nullable Resource<Image> itemsSeedsPumpkin();

        @Nullable Resource<Image> itemsShears();

        @Nullable Resource<Image> itemsShoveldiamond();

        @Nullable Resource<Image> itemsShovelgold();

        @Nullable Resource<Image> itemsShoveliron();

        @Nullable Resource<Image> itemsShovelstone();

        @Nullable Resource<Image> itemsShovelwood();

        @Nullable Resource<Image> itemsSign();

        @Nullable Resource<Image> itemsSkullChar();

        @Nullable Resource<Image> itemsSkullCreeper();

        @Nullable Resource<Image> itemsSkullSkeleton();

        @Nullable Resource<Image> itemsSkullWither();

        @Nullable Resource<Image> itemsSkullZombie();

        @Nullable Resource<Image> itemsSlimeball();

        @Nullable Resource<Image> itemsSlotEmptyBoots();

        @Nullable Resource<Image> itemsSlotEmptyChestplate();

        @Nullable Resource<Image> itemsSlotEmptyHelmet();

        @Nullable Resource<Image> itemsSlotEmptyLeggings();

        @Nullable Resource<Image> itemsSnowball();

        @Nullable Resource<Image> itemsSpeckledmelon();

        @Nullable Resource<Image> itemsSpidereye();

        @Nullable Resource<Image> itemsStick();

        @Nullable Resource<Image> itemsString();

        @Nullable Resource<Image> itemsSugar();

        @Nullable Resource<Image> itemsSulphur();

        @Nullable Resource<Image> itemsSworddiamond();

        @Nullable Resource<Image> itemsSwordgold();

        @Nullable Resource<Image> itemsSwordiron();

        @Nullable Resource<Image> itemsSwordstone();

        @Nullable Resource<Image> itemsSwordwood();

        @Nullable Resource<Image> itemsWheat();

        @Nullable Resource<Image> itemsWritingbook();

        @Nullable Resource<Image> itemsWrittenbook();

        @Nullable Resource<Image> itemsYellowdust();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft146Platform.ModelsBlock {

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft146Platform.ModelsItem {

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft131Platform.Languages {

        @Nullable Resource<Language> kwGb();

        @Nullable Resource<Language> noNo();

    }

    @ApiStatus.NonExtendable
    interface Signals extends Minecraft100Platform.Signals {

        @Nullable Key<Key.Signal> analog();

    }

}
