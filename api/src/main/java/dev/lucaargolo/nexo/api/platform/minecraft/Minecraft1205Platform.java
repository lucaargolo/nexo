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
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1205Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Minecraft1202Platform.Decorations decorations();

    @NotNull Minecraft1200Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull SoundsEvent event();

        @NotNull SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull Minecraft1200Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull LootsEntity entity();

        @NotNull LootsEquipment equipment();

        @NotNull LootsGameplay gameplay();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull LootsShearing shearing();

        @NotNull LootsSpawner spawner();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull PropertiesBlock block();

        @NotNull Minecraft1130Platform.PropertiesFluid fluid();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull ImagesMap map();

        @NotNull ImagesMisc misc();

        @NotNull ImagesMobEffect mobEffect();

        @NotNull Minecraft1170Platform.ImagesModels models();

        @NotNull Minecraft1190Platform.ImagesPainting painting();

        @NotNull ImagesParticle particle();

        @NotNull ImagesTrims trims();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Tags {

        @NotNull BlockTags block();

        @NotNull ItemTags item();

        @NotNull Minecraft1130Platform.FluidTags fluid();

        @NotNull EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft1200Platform.BiomeTags biome();

        @NotNull Minecraft1190Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1203Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> heavyCore();

        @NotNull Feature.Identity<BlockBase> vault();

    }

    @ApiStatus.NonExtendable
    interface Items {

        @NotNull Feature.Identity<ItemBase> acaciaBoat();

        @NotNull Feature.Identity<ItemBase> acaciaButton();

        @NotNull Feature.Identity<ItemBase> acaciaChestBoat();

        @NotNull Feature.Identity<ItemBase> acaciaDoor();

        @NotNull Feature.Identity<ItemBase> acaciaFence();

        @NotNull Feature.Identity<ItemBase> acaciaFenceGate();

        @NotNull Feature.Identity<ItemBase> acaciaHangingSign();

        @NotNull Feature.Identity<ItemBase> acaciaLeaves();

        @NotNull Feature.Identity<ItemBase> acaciaLog();

        @NotNull Feature.Identity<ItemBase> acaciaPlanks();

        @NotNull Feature.Identity<ItemBase> acaciaPressurePlate();

        @NotNull Feature.Identity<ItemBase> acaciaSapling();

        @NotNull Feature.Identity<ItemBase> acaciaSign();

        @NotNull Feature.Identity<ItemBase> acaciaSlab();

        @NotNull Feature.Identity<ItemBase> acaciaStairs();

        @NotNull Feature.Identity<ItemBase> acaciaTrapdoor();

        @NotNull Feature.Identity<ItemBase> acaciaWood();

        @NotNull Feature.Identity<ItemBase> activatorRail();

        @NotNull Feature.Identity<ItemBase> air();

        @NotNull Feature.Identity<ItemBase> allaySpawnEgg();

        @NotNull Feature.Identity<ItemBase> allium();

        @NotNull Feature.Identity<ItemBase> amethystBlock();

        @NotNull Feature.Identity<ItemBase> amethystCluster();

        @NotNull Feature.Identity<ItemBase> amethystShard();

        @NotNull Feature.Identity<ItemBase> ancientDebris();

        @NotNull Feature.Identity<ItemBase> andesite();

        @NotNull Feature.Identity<ItemBase> andesiteSlab();

        @NotNull Feature.Identity<ItemBase> andesiteStairs();

        @NotNull Feature.Identity<ItemBase> andesiteWall();

        @NotNull Feature.Identity<ItemBase> anglerPotterySherd();

        @NotNull Feature.Identity<ItemBase> anvil();

        @NotNull Feature.Identity<ItemBase> apple();

        @NotNull Feature.Identity<ItemBase> archerPotterySherd();

        @NotNull Feature.Identity<ItemBase> armadilloScute();

        @NotNull Feature.Identity<ItemBase> armadilloSpawnEgg();

        @NotNull Feature.Identity<ItemBase> armorStand();

        @NotNull Feature.Identity<ItemBase> armsUpPotterySherd();

        @NotNull Feature.Identity<ItemBase> arrow();

        @NotNull Feature.Identity<ItemBase> axolotlBucket();

        @NotNull Feature.Identity<ItemBase> axolotlSpawnEgg();

        @NotNull Feature.Identity<ItemBase> azalea();

        @NotNull Feature.Identity<ItemBase> azaleaLeaves();

        @NotNull Feature.Identity<ItemBase> azureBluet();

        @NotNull Feature.Identity<ItemBase> bakedPotato();

        @NotNull Feature.Identity<ItemBase> bamboo();

        @NotNull Feature.Identity<ItemBase> bambooBlock();

        @NotNull Feature.Identity<ItemBase> bambooButton();

        @NotNull Feature.Identity<ItemBase> bambooChestRaft();

        @NotNull Feature.Identity<ItemBase> bambooDoor();

        @NotNull Feature.Identity<ItemBase> bambooFence();

        @NotNull Feature.Identity<ItemBase> bambooFenceGate();

        @NotNull Feature.Identity<ItemBase> bambooHangingSign();

        @NotNull Feature.Identity<ItemBase> bambooMosaic();

        @NotNull Feature.Identity<ItemBase> bambooMosaicSlab();

        @NotNull Feature.Identity<ItemBase> bambooMosaicStairs();

        @NotNull Feature.Identity<ItemBase> bambooPlanks();

        @NotNull Feature.Identity<ItemBase> bambooPressurePlate();

        @NotNull Feature.Identity<ItemBase> bambooRaft();

        @NotNull Feature.Identity<ItemBase> bambooSign();

        @NotNull Feature.Identity<ItemBase> bambooSlab();

        @NotNull Feature.Identity<ItemBase> bambooStairs();

        @NotNull Feature.Identity<ItemBase> bambooTrapdoor();

        @NotNull Feature.Identity<ItemBase> barrel();

        @NotNull Feature.Identity<ItemBase> barrier();

        @NotNull Feature.Identity<ItemBase> basalt();

        @NotNull Feature.Identity<ItemBase> batSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beacon();

        @NotNull Feature.Identity<ItemBase> bedrock();

        @NotNull Feature.Identity<ItemBase> beeNest();

        @NotNull Feature.Identity<ItemBase> beeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beef();

        @NotNull Feature.Identity<ItemBase> beehive();

        @NotNull Feature.Identity<ItemBase> beetroot();

        @NotNull Feature.Identity<ItemBase> beetrootSeeds();

        @NotNull Feature.Identity<ItemBase> beetrootSoup();

        @NotNull Feature.Identity<ItemBase> bell();

        @NotNull Feature.Identity<ItemBase> bigDripleaf();

        @NotNull Feature.Identity<ItemBase> birchBoat();

        @NotNull Feature.Identity<ItemBase> birchButton();

        @NotNull Feature.Identity<ItemBase> birchChestBoat();

        @NotNull Feature.Identity<ItemBase> birchDoor();

        @NotNull Feature.Identity<ItemBase> birchFence();

        @NotNull Feature.Identity<ItemBase> birchFenceGate();

        @NotNull Feature.Identity<ItemBase> birchHangingSign();

        @NotNull Feature.Identity<ItemBase> birchLeaves();

        @NotNull Feature.Identity<ItemBase> birchLog();

        @NotNull Feature.Identity<ItemBase> birchPlanks();

        @NotNull Feature.Identity<ItemBase> birchPressurePlate();

        @NotNull Feature.Identity<ItemBase> birchSapling();

        @NotNull Feature.Identity<ItemBase> birchSign();

        @NotNull Feature.Identity<ItemBase> birchSlab();

        @NotNull Feature.Identity<ItemBase> birchStairs();

        @NotNull Feature.Identity<ItemBase> birchTrapdoor();

        @NotNull Feature.Identity<ItemBase> birchWood();

        @NotNull Feature.Identity<ItemBase> blackBanner();

        @NotNull Feature.Identity<ItemBase> blackBed();

        @NotNull Feature.Identity<ItemBase> blackCandle();

        @NotNull Feature.Identity<ItemBase> blackCarpet();

        @NotNull Feature.Identity<ItemBase> blackConcrete();

        @NotNull Feature.Identity<ItemBase> blackConcretePowder();

        @NotNull Feature.Identity<ItemBase> blackDye();

        @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blackShulkerBox();

        @NotNull Feature.Identity<ItemBase> blackStainedGlass();

        @NotNull Feature.Identity<ItemBase> blackStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blackTerracotta();

        @NotNull Feature.Identity<ItemBase> blackWool();

        @NotNull Feature.Identity<ItemBase> blackstone();

        @NotNull Feature.Identity<ItemBase> blackstoneSlab();

        @NotNull Feature.Identity<ItemBase> blackstoneStairs();

        @NotNull Feature.Identity<ItemBase> blackstoneWall();

        @NotNull Feature.Identity<ItemBase> bladePotterySherd();

        @NotNull Feature.Identity<ItemBase> blastFurnace();

        @NotNull Feature.Identity<ItemBase> blazePowder();

        @NotNull Feature.Identity<ItemBase> blazeRod();

        @NotNull Feature.Identity<ItemBase> blazeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> blueBanner();

        @NotNull Feature.Identity<ItemBase> blueBed();

        @NotNull Feature.Identity<ItemBase> blueCandle();

        @NotNull Feature.Identity<ItemBase> blueCarpet();

        @NotNull Feature.Identity<ItemBase> blueConcrete();

        @NotNull Feature.Identity<ItemBase> blueConcretePowder();

        @NotNull Feature.Identity<ItemBase> blueDye();

        @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blueIce();

        @NotNull Feature.Identity<ItemBase> blueOrchid();

        @NotNull Feature.Identity<ItemBase> blueShulkerBox();

        @NotNull Feature.Identity<ItemBase> blueStainedGlass();

        @NotNull Feature.Identity<ItemBase> blueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blueTerracotta();

        @NotNull Feature.Identity<ItemBase> blueWool();

        @NotNull Feature.Identity<ItemBase> boggedSpawnEgg();

        @NotNull Feature.Identity<ItemBase> boltArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> bone();

        @NotNull Feature.Identity<ItemBase> boneBlock();

        @NotNull Feature.Identity<ItemBase> boneMeal();

        @NotNull Feature.Identity<ItemBase> book();

        @NotNull Feature.Identity<ItemBase> bookshelf();

        @NotNull Feature.Identity<ItemBase> bow();

        @NotNull Feature.Identity<ItemBase> bowl();

        @NotNull Feature.Identity<ItemBase> brainCoral();

        @NotNull Feature.Identity<ItemBase> brainCoralBlock();

        @NotNull Feature.Identity<ItemBase> brainCoralFan();

        @NotNull Feature.Identity<ItemBase> bread();

        @NotNull Feature.Identity<ItemBase> breezeRod();

        @NotNull Feature.Identity<ItemBase> breezeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> brewerPotterySherd();

        @NotNull Feature.Identity<ItemBase> brewingStand();

        @NotNull Feature.Identity<ItemBase> brick();

        @NotNull Feature.Identity<ItemBase> brickSlab();

        @NotNull Feature.Identity<ItemBase> brickStairs();

        @NotNull Feature.Identity<ItemBase> brickWall();

        @NotNull Feature.Identity<ItemBase> bricks();

        @NotNull Feature.Identity<ItemBase> brownBanner();

        @NotNull Feature.Identity<ItemBase> brownBed();

        @NotNull Feature.Identity<ItemBase> brownCandle();

        @NotNull Feature.Identity<ItemBase> brownCarpet();

        @NotNull Feature.Identity<ItemBase> brownConcrete();

        @NotNull Feature.Identity<ItemBase> brownConcretePowder();

        @NotNull Feature.Identity<ItemBase> brownDye();

        @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> brownMushroom();

        @NotNull Feature.Identity<ItemBase> brownMushroomBlock();

        @NotNull Feature.Identity<ItemBase> brownShulkerBox();

        @NotNull Feature.Identity<ItemBase> brownStainedGlass();

        @NotNull Feature.Identity<ItemBase> brownStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> brownTerracotta();

        @NotNull Feature.Identity<ItemBase> brownWool();

        @NotNull Feature.Identity<ItemBase> brush();

        @NotNull Feature.Identity<ItemBase> bubbleCoral();

        @NotNull Feature.Identity<ItemBase> bubbleCoralBlock();

        @NotNull Feature.Identity<ItemBase> bubbleCoralFan();

        @NotNull Feature.Identity<ItemBase> bucket();

        @NotNull Feature.Identity<ItemBase> buddingAmethyst();

        @NotNull Feature.Identity<ItemBase> bundle();

        @NotNull Feature.Identity<ItemBase> burnPotterySherd();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cake();

        @NotNull Feature.Identity<ItemBase> calcite();

        @NotNull Feature.Identity<ItemBase> calibratedSculkSensor();

        @NotNull Feature.Identity<ItemBase> camelSpawnEgg();

        @NotNull Feature.Identity<ItemBase> campfire();

        @NotNull Feature.Identity<ItemBase> candle();

        @NotNull Feature.Identity<ItemBase> carrot();

        @NotNull Feature.Identity<ItemBase> carrotOnAStick();

        @NotNull Feature.Identity<ItemBase> cartographyTable();

        @NotNull Feature.Identity<ItemBase> carvedPumpkin();

        @NotNull Feature.Identity<ItemBase> catSpawnEgg();

        @NotNull Feature.Identity<ItemBase> cauldron();

        @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> chain();

        @NotNull Feature.Identity<ItemBase> chainCommandBlock();

        @NotNull Feature.Identity<ItemBase> chainmailBoots();

        @NotNull Feature.Identity<ItemBase> chainmailChestplate();

        @NotNull Feature.Identity<ItemBase> chainmailHelmet();

        @NotNull Feature.Identity<ItemBase> chainmailLeggings();

        @NotNull Feature.Identity<ItemBase> charcoal();

        @NotNull Feature.Identity<ItemBase> cherryBoat();

        @NotNull Feature.Identity<ItemBase> cherryButton();

        @NotNull Feature.Identity<ItemBase> cherryChestBoat();

        @NotNull Feature.Identity<ItemBase> cherryDoor();

        @NotNull Feature.Identity<ItemBase> cherryFence();

        @NotNull Feature.Identity<ItemBase> cherryFenceGate();

        @NotNull Feature.Identity<ItemBase> cherryHangingSign();

        @NotNull Feature.Identity<ItemBase> cherryLeaves();

        @NotNull Feature.Identity<ItemBase> cherryLog();

        @NotNull Feature.Identity<ItemBase> cherryPlanks();

        @NotNull Feature.Identity<ItemBase> cherryPressurePlate();

        @NotNull Feature.Identity<ItemBase> cherrySapling();

        @NotNull Feature.Identity<ItemBase> cherrySign();

        @NotNull Feature.Identity<ItemBase> cherrySlab();

        @NotNull Feature.Identity<ItemBase> cherryStairs();

        @NotNull Feature.Identity<ItemBase> cherryTrapdoor();

        @NotNull Feature.Identity<ItemBase> cherryWood();

        @NotNull Feature.Identity<ItemBase> chest();

        @NotNull Feature.Identity<ItemBase> chestMinecart();

        @NotNull Feature.Identity<ItemBase> chicken();

        @NotNull Feature.Identity<ItemBase> chickenSpawnEgg();

        @NotNull Feature.Identity<ItemBase> chippedAnvil();

        @NotNull Feature.Identity<ItemBase> chiseledBookshelf();

        @NotNull Feature.Identity<ItemBase> chiseledCopper();

        @NotNull Feature.Identity<ItemBase> chiseledDeepslate();

        @NotNull Feature.Identity<ItemBase> chiseledNetherBricks();

        @NotNull Feature.Identity<ItemBase> chiseledPolishedBlackstone();

        @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<ItemBase> chiseledRedSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> chiseledTuff();

        @NotNull Feature.Identity<ItemBase> chiseledTuffBricks();

        @NotNull Feature.Identity<ItemBase> chorusFlower();

        @NotNull Feature.Identity<ItemBase> chorusFruit();

        @NotNull Feature.Identity<ItemBase> chorusPlant();

        @NotNull Feature.Identity<ItemBase> clay();

        @NotNull Feature.Identity<ItemBase> clayBall();

        @NotNull Feature.Identity<ItemBase> clock();

        @NotNull Feature.Identity<ItemBase> coal();

        @NotNull Feature.Identity<ItemBase> coalBlock();

        @NotNull Feature.Identity<ItemBase> coalOre();

        @NotNull Feature.Identity<ItemBase> coarseDirt();

        @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> cobbledDeepslate();

        @NotNull Feature.Identity<ItemBase> cobbledDeepslateSlab();

        @NotNull Feature.Identity<ItemBase> cobbledDeepslateStairs();

        @NotNull Feature.Identity<ItemBase> cobbledDeepslateWall();

        @NotNull Feature.Identity<ItemBase> cobblestone();

        @NotNull Feature.Identity<ItemBase> cobblestoneSlab();

        @NotNull Feature.Identity<ItemBase> cobblestoneStairs();

        @NotNull Feature.Identity<ItemBase> cobblestoneWall();

        @NotNull Feature.Identity<ItemBase> cobweb();

        @NotNull Feature.Identity<ItemBase> cocoaBeans();

        @NotNull Feature.Identity<ItemBase> cod();

        @NotNull Feature.Identity<ItemBase> codBucket();

        @NotNull Feature.Identity<ItemBase> codSpawnEgg();

        @NotNull Feature.Identity<ItemBase> commandBlock();

        @NotNull Feature.Identity<ItemBase> commandBlockMinecart();

        @NotNull Feature.Identity<ItemBase> comparator();

        @NotNull Feature.Identity<ItemBase> compass();

        @NotNull Feature.Identity<ItemBase> composter();

        @NotNull Feature.Identity<ItemBase> conduit();

        @NotNull Feature.Identity<ItemBase> cookedBeef();

        @NotNull Feature.Identity<ItemBase> cookedChicken();

        @NotNull Feature.Identity<ItemBase> cookedCod();

        @NotNull Feature.Identity<ItemBase> cookedMutton();

        @NotNull Feature.Identity<ItemBase> cookedPorkchop();

        @NotNull Feature.Identity<ItemBase> cookedRabbit();

        @NotNull Feature.Identity<ItemBase> cookedSalmon();

        @NotNull Feature.Identity<ItemBase> cookie();

        @NotNull Feature.Identity<ItemBase> copperBlock();

        @NotNull Feature.Identity<ItemBase> copperBulb();

        @NotNull Feature.Identity<ItemBase> copperDoor();

        @NotNull Feature.Identity<ItemBase> copperGrate();

        @NotNull Feature.Identity<ItemBase> copperIngot();

        @NotNull Feature.Identity<ItemBase> copperOre();

        @NotNull Feature.Identity<ItemBase> copperTrapdoor();

        @NotNull Feature.Identity<ItemBase> cornflower();

        @NotNull Feature.Identity<ItemBase> cowSpawnEgg();

        @NotNull Feature.Identity<ItemBase> crackedDeepslateBricks();

        @NotNull Feature.Identity<ItemBase> crackedDeepslateTiles();

        @NotNull Feature.Identity<ItemBase> crackedNetherBricks();

        @NotNull Feature.Identity<ItemBase> crackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<ItemBase> crackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> crafter();

        @NotNull Feature.Identity<ItemBase> craftingTable();

        @NotNull Feature.Identity<ItemBase> creeperBannerPattern();

        @NotNull Feature.Identity<ItemBase> creeperHead();

        @NotNull Feature.Identity<ItemBase> creeperSpawnEgg();

        @NotNull Feature.Identity<ItemBase> crimsonButton();

        @NotNull Feature.Identity<ItemBase> crimsonDoor();

        @NotNull Feature.Identity<ItemBase> crimsonFence();

        @NotNull Feature.Identity<ItemBase> crimsonFenceGate();

        @NotNull Feature.Identity<ItemBase> crimsonFungus();

        @NotNull Feature.Identity<ItemBase> crimsonHangingSign();

        @NotNull Feature.Identity<ItemBase> crimsonHyphae();

        @NotNull Feature.Identity<ItemBase> crimsonNylium();

        @NotNull Feature.Identity<ItemBase> crimsonPlanks();

        @NotNull Feature.Identity<ItemBase> crimsonPressurePlate();

        @NotNull Feature.Identity<ItemBase> crimsonRoots();

        @NotNull Feature.Identity<ItemBase> crimsonSign();

        @NotNull Feature.Identity<ItemBase> crimsonSlab();

        @NotNull Feature.Identity<ItemBase> crimsonStairs();

        @NotNull Feature.Identity<ItemBase> crimsonStem();

        @NotNull Feature.Identity<ItemBase> crimsonTrapdoor();

        @NotNull Feature.Identity<ItemBase> crossbow();

        @NotNull Feature.Identity<ItemBase> cryingObsidian();

        @NotNull Feature.Identity<ItemBase> cutCopper();

        @NotNull Feature.Identity<ItemBase> cutCopperSlab();

        @NotNull Feature.Identity<ItemBase> cutCopperStairs();

        @NotNull Feature.Identity<ItemBase> cutRedSandstone();

        @NotNull Feature.Identity<ItemBase> cutRedSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> cutSandstone();

        @NotNull Feature.Identity<ItemBase> cutSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> cyanBanner();

        @NotNull Feature.Identity<ItemBase> cyanBed();

        @NotNull Feature.Identity<ItemBase> cyanCandle();

        @NotNull Feature.Identity<ItemBase> cyanCarpet();

        @NotNull Feature.Identity<ItemBase> cyanConcrete();

        @NotNull Feature.Identity<ItemBase> cyanConcretePowder();

        @NotNull Feature.Identity<ItemBase> cyanDye();

        @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanShulkerBox();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlass();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> cyanTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanWool();

        @NotNull Feature.Identity<ItemBase> damagedAnvil();

        @NotNull Feature.Identity<ItemBase> dandelion();

        @NotNull Feature.Identity<ItemBase> dangerPotterySherd();

        @NotNull Feature.Identity<ItemBase> darkOakBoat();

        @NotNull Feature.Identity<ItemBase> darkOakButton();

        @NotNull Feature.Identity<ItemBase> darkOakChestBoat();

        @NotNull Feature.Identity<ItemBase> darkOakDoor();

        @NotNull Feature.Identity<ItemBase> darkOakFence();

        @NotNull Feature.Identity<ItemBase> darkOakFenceGate();

        @NotNull Feature.Identity<ItemBase> darkOakHangingSign();

        @NotNull Feature.Identity<ItemBase> darkOakLeaves();

        @NotNull Feature.Identity<ItemBase> darkOakLog();

        @NotNull Feature.Identity<ItemBase> darkOakPlanks();

        @NotNull Feature.Identity<ItemBase> darkOakPressurePlate();

        @NotNull Feature.Identity<ItemBase> darkOakSapling();

        @NotNull Feature.Identity<ItemBase> darkOakSign();

        @NotNull Feature.Identity<ItemBase> darkOakSlab();

        @NotNull Feature.Identity<ItemBase> darkOakStairs();

        @NotNull Feature.Identity<ItemBase> darkOakTrapdoor();

        @NotNull Feature.Identity<ItemBase> darkOakWood();

        @NotNull Feature.Identity<ItemBase> darkPrismarine();

        @NotNull Feature.Identity<ItemBase> darkPrismarineSlab();

        @NotNull Feature.Identity<ItemBase> darkPrismarineStairs();

        @NotNull Feature.Identity<ItemBase> daylightDetector();

        @NotNull Feature.Identity<ItemBase> deadBrainCoral();

        @NotNull Feature.Identity<ItemBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadBrainCoralFan();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoral();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<ItemBase> deadBush();

        @NotNull Feature.Identity<ItemBase> deadFireCoral();

        @NotNull Feature.Identity<ItemBase> deadFireCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadFireCoralFan();

        @NotNull Feature.Identity<ItemBase> deadHornCoral();

        @NotNull Feature.Identity<ItemBase> deadHornCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadHornCoralFan();

        @NotNull Feature.Identity<ItemBase> deadTubeCoral();

        @NotNull Feature.Identity<ItemBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadTubeCoralFan();

        @NotNull Feature.Identity<ItemBase> debugStick();

        @NotNull Feature.Identity<ItemBase> decoratedPot();

        @NotNull Feature.Identity<ItemBase> deepslate();

        @NotNull Feature.Identity<ItemBase> deepslateBrickSlab();

        @NotNull Feature.Identity<ItemBase> deepslateBrickStairs();

        @NotNull Feature.Identity<ItemBase> deepslateBrickWall();

        @NotNull Feature.Identity<ItemBase> deepslateBricks();

        @NotNull Feature.Identity<ItemBase> deepslateCoalOre();

        @NotNull Feature.Identity<ItemBase> deepslateCopperOre();

        @NotNull Feature.Identity<ItemBase> deepslateDiamondOre();

        @NotNull Feature.Identity<ItemBase> deepslateEmeraldOre();

        @NotNull Feature.Identity<ItemBase> deepslateGoldOre();

        @NotNull Feature.Identity<ItemBase> deepslateIronOre();

        @NotNull Feature.Identity<ItemBase> deepslateLapisOre();

        @NotNull Feature.Identity<ItemBase> deepslateRedstoneOre();

        @NotNull Feature.Identity<ItemBase> deepslateTileSlab();

        @NotNull Feature.Identity<ItemBase> deepslateTileStairs();

        @NotNull Feature.Identity<ItemBase> deepslateTileWall();

        @NotNull Feature.Identity<ItemBase> deepslateTiles();

        @NotNull Feature.Identity<ItemBase> detectorRail();

        @NotNull Feature.Identity<ItemBase> diamond();

        @NotNull Feature.Identity<ItemBase> diamondAxe();

        @NotNull Feature.Identity<ItemBase> diamondBlock();

        @NotNull Feature.Identity<ItemBase> diamondBoots();

        @NotNull Feature.Identity<ItemBase> diamondChestplate();

        @NotNull Feature.Identity<ItemBase> diamondHelmet();

        @NotNull Feature.Identity<ItemBase> diamondHoe();

        @NotNull Feature.Identity<ItemBase> diamondHorseArmor();

        @NotNull Feature.Identity<ItemBase> diamondLeggings();

        @NotNull Feature.Identity<ItemBase> diamondOre();

        @NotNull Feature.Identity<ItemBase> diamondPickaxe();

        @NotNull Feature.Identity<ItemBase> diamondShovel();

        @NotNull Feature.Identity<ItemBase> diamondSword();

        @NotNull Feature.Identity<ItemBase> diorite();

        @NotNull Feature.Identity<ItemBase> dioriteSlab();

        @NotNull Feature.Identity<ItemBase> dioriteStairs();

        @NotNull Feature.Identity<ItemBase> dioriteWall();

        @NotNull Feature.Identity<ItemBase> dirt();

        @NotNull Feature.Identity<ItemBase> dirtPath();

        @NotNull Feature.Identity<ItemBase> discFragment5();

        @NotNull Feature.Identity<ItemBase> dispenser();

        @NotNull Feature.Identity<ItemBase> dolphinSpawnEgg();

        @NotNull Feature.Identity<ItemBase> donkeySpawnEgg();

        @NotNull Feature.Identity<ItemBase> dragonBreath();

        @NotNull Feature.Identity<ItemBase> dragonEgg();

        @NotNull Feature.Identity<ItemBase> dragonHead();

        @NotNull Feature.Identity<ItemBase> driedKelp();

        @NotNull Feature.Identity<ItemBase> driedKelpBlock();

        @NotNull Feature.Identity<ItemBase> dripstoneBlock();

        @NotNull Feature.Identity<ItemBase> dropper();

        @NotNull Feature.Identity<ItemBase> drownedSpawnEgg();

        @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> echoShard();

        @NotNull Feature.Identity<ItemBase> egg();

        @NotNull Feature.Identity<ItemBase> elderGuardianSpawnEgg();

        @NotNull Feature.Identity<ItemBase> elytra();

        @NotNull Feature.Identity<ItemBase> emerald();

        @NotNull Feature.Identity<ItemBase> emeraldBlock();

        @NotNull Feature.Identity<ItemBase> emeraldOre();

        @NotNull Feature.Identity<ItemBase> enchantedBook();

        @NotNull Feature.Identity<ItemBase> enchantedGoldenApple();

        @NotNull Feature.Identity<ItemBase> enchantingTable();

        @NotNull Feature.Identity<ItemBase> endCrystal();

        @NotNull Feature.Identity<ItemBase> endPortalFrame();

        @NotNull Feature.Identity<ItemBase> endRod();

        @NotNull Feature.Identity<ItemBase> endStone();

        @NotNull Feature.Identity<ItemBase> endStoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> endStoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> endStoneBrickWall();

        @NotNull Feature.Identity<ItemBase> endStoneBricks();

        @NotNull Feature.Identity<ItemBase> enderChest();

        @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> enderEye();

        @NotNull Feature.Identity<ItemBase> enderPearl();

        @NotNull Feature.Identity<ItemBase> endermanSpawnEgg();

        @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> evokerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> experienceBottle();

        @NotNull Feature.Identity<ItemBase> explorerPotterySherd();

        @NotNull Feature.Identity<ItemBase> exposedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> exposedCopper();

        @NotNull Feature.Identity<ItemBase> exposedCopperBulb();

        @NotNull Feature.Identity<ItemBase> exposedCopperDoor();

        @NotNull Feature.Identity<ItemBase> exposedCopperGrate();

        @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> exposedCutCopper();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> farmland();

        @NotNull Feature.Identity<ItemBase> feather();

        @NotNull Feature.Identity<ItemBase> fermentedSpiderEye();

        @NotNull Feature.Identity<ItemBase> fern();

        @NotNull Feature.Identity<ItemBase> filledMap();

        @NotNull Feature.Identity<ItemBase> fireCharge();

        @NotNull Feature.Identity<ItemBase> fireCoral();

        @NotNull Feature.Identity<ItemBase> fireCoralBlock();

        @NotNull Feature.Identity<ItemBase> fireCoralFan();

        @NotNull Feature.Identity<ItemBase> fireworkRocket();

        @NotNull Feature.Identity<ItemBase> fireworkStar();

        @NotNull Feature.Identity<ItemBase> fishingRod();

        @NotNull Feature.Identity<ItemBase> fletchingTable();

        @NotNull Feature.Identity<ItemBase> flint();

        @NotNull Feature.Identity<ItemBase> flintAndSteel();

        @NotNull Feature.Identity<ItemBase> flowArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> flowBannerPattern();

        @NotNull Feature.Identity<ItemBase> flowPotterySherd();

        @NotNull Feature.Identity<ItemBase> flowerBannerPattern();

        @NotNull Feature.Identity<ItemBase> flowerPot();

        @NotNull Feature.Identity<ItemBase> floweringAzalea();

        @NotNull Feature.Identity<ItemBase> floweringAzaleaLeaves();

        @NotNull Feature.Identity<ItemBase> foxSpawnEgg();

        @NotNull Feature.Identity<ItemBase> friendPotterySherd();

        @NotNull Feature.Identity<ItemBase> frogSpawnEgg();

        @NotNull Feature.Identity<ItemBase> frogspawn();

        @NotNull Feature.Identity<ItemBase> furnace();

        @NotNull Feature.Identity<ItemBase> furnaceMinecart();

        @NotNull Feature.Identity<ItemBase> ghastSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ghastTear();

        @NotNull Feature.Identity<ItemBase> gildedBlackstone();

        @NotNull Feature.Identity<ItemBase> glass();

        @NotNull Feature.Identity<ItemBase> glassBottle();

        @NotNull Feature.Identity<ItemBase> glassPane();

        @NotNull Feature.Identity<ItemBase> glisteringMelonSlice();

        @NotNull Feature.Identity<ItemBase> globeBannerPattern();

        @NotNull Feature.Identity<ItemBase> glowBerries();

        @NotNull Feature.Identity<ItemBase> glowInkSac();

        @NotNull Feature.Identity<ItemBase> glowItemFrame();

        @NotNull Feature.Identity<ItemBase> glowLichen();

        @NotNull Feature.Identity<ItemBase> glowSquidSpawnEgg();

        @NotNull Feature.Identity<ItemBase> glowstone();

        @NotNull Feature.Identity<ItemBase> glowstoneDust();

        @NotNull Feature.Identity<ItemBase> goatHorn();

        @NotNull Feature.Identity<ItemBase> goatSpawnEgg();

        @NotNull Feature.Identity<ItemBase> goldBlock();

        @NotNull Feature.Identity<ItemBase> goldIngot();

        @NotNull Feature.Identity<ItemBase> goldNugget();

        @NotNull Feature.Identity<ItemBase> goldOre();

        @NotNull Feature.Identity<ItemBase> goldenApple();

        @NotNull Feature.Identity<ItemBase> goldenAxe();

        @NotNull Feature.Identity<ItemBase> goldenBoots();

        @NotNull Feature.Identity<ItemBase> goldenCarrot();

        @NotNull Feature.Identity<ItemBase> goldenChestplate();

        @NotNull Feature.Identity<ItemBase> goldenHelmet();

        @NotNull Feature.Identity<ItemBase> goldenHoe();

        @NotNull Feature.Identity<ItemBase> goldenHorseArmor();

        @NotNull Feature.Identity<ItemBase> goldenLeggings();

        @NotNull Feature.Identity<ItemBase> goldenPickaxe();

        @NotNull Feature.Identity<ItemBase> goldenShovel();

        @NotNull Feature.Identity<ItemBase> goldenSword();

        @NotNull Feature.Identity<ItemBase> granite();

        @NotNull Feature.Identity<ItemBase> graniteSlab();

        @NotNull Feature.Identity<ItemBase> graniteStairs();

        @NotNull Feature.Identity<ItemBase> graniteWall();

        @NotNull Feature.Identity<ItemBase> grassBlock();

        @NotNull Feature.Identity<ItemBase> gravel();

        @NotNull Feature.Identity<ItemBase> grayBanner();

        @NotNull Feature.Identity<ItemBase> grayBed();

        @NotNull Feature.Identity<ItemBase> grayCandle();

        @NotNull Feature.Identity<ItemBase> grayCarpet();

        @NotNull Feature.Identity<ItemBase> grayConcrete();

        @NotNull Feature.Identity<ItemBase> grayConcretePowder();

        @NotNull Feature.Identity<ItemBase> grayDye();

        @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> grayShulkerBox();

        @NotNull Feature.Identity<ItemBase> grayStainedGlass();

        @NotNull Feature.Identity<ItemBase> grayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> grayTerracotta();

        @NotNull Feature.Identity<ItemBase> grayWool();

        @NotNull Feature.Identity<ItemBase> greenBanner();

        @NotNull Feature.Identity<ItemBase> greenBed();

        @NotNull Feature.Identity<ItemBase> greenCandle();

        @NotNull Feature.Identity<ItemBase> greenCarpet();

        @NotNull Feature.Identity<ItemBase> greenConcrete();

        @NotNull Feature.Identity<ItemBase> greenConcretePowder();

        @NotNull Feature.Identity<ItemBase> greenDye();

        @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> greenShulkerBox();

        @NotNull Feature.Identity<ItemBase> greenStainedGlass();

        @NotNull Feature.Identity<ItemBase> greenStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> greenTerracotta();

        @NotNull Feature.Identity<ItemBase> greenWool();

        @NotNull Feature.Identity<ItemBase> grindstone();

        @NotNull Feature.Identity<ItemBase> guardianSpawnEgg();

        @NotNull Feature.Identity<ItemBase> gunpowder();

        @NotNull Feature.Identity<ItemBase> gusterBannerPattern();

        @NotNull Feature.Identity<ItemBase> gusterPotterySherd();

        @NotNull Feature.Identity<ItemBase> hangingRoots();

        @NotNull Feature.Identity<ItemBase> hayBlock();

        @NotNull Feature.Identity<ItemBase> heartOfTheSea();

        @NotNull Feature.Identity<ItemBase> heartPotterySherd();

        @NotNull Feature.Identity<ItemBase> heartbreakPotterySherd();

        @NotNull Feature.Identity<ItemBase> heavyCore();

        @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> hoglinSpawnEgg();

        @NotNull Feature.Identity<ItemBase> honeyBlock();

        @NotNull Feature.Identity<ItemBase> honeyBottle();

        @NotNull Feature.Identity<ItemBase> honeycomb();

        @NotNull Feature.Identity<ItemBase> honeycombBlock();

        @NotNull Feature.Identity<ItemBase> hopper();

        @NotNull Feature.Identity<ItemBase> hopperMinecart();

        @NotNull Feature.Identity<ItemBase> hornCoral();

        @NotNull Feature.Identity<ItemBase> hornCoralBlock();

        @NotNull Feature.Identity<ItemBase> hornCoralFan();

        @NotNull Feature.Identity<ItemBase> horseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> hostArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> howlPotterySherd();

        @NotNull Feature.Identity<ItemBase> huskSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ice();

        @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedCobblestone();

        @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedDeepslate();

        @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedStone();

        @NotNull Feature.Identity<ItemBase> infestedStoneBricks();

        @NotNull Feature.Identity<ItemBase> inkSac();

        @NotNull Feature.Identity<ItemBase> ironAxe();

        @NotNull Feature.Identity<ItemBase> ironBars();

        @NotNull Feature.Identity<ItemBase> ironBlock();

        @NotNull Feature.Identity<ItemBase> ironBoots();

        @NotNull Feature.Identity<ItemBase> ironChestplate();

        @NotNull Feature.Identity<ItemBase> ironDoor();

        @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ironHelmet();

        @NotNull Feature.Identity<ItemBase> ironHoe();

        @NotNull Feature.Identity<ItemBase> ironHorseArmor();

        @NotNull Feature.Identity<ItemBase> ironIngot();

        @NotNull Feature.Identity<ItemBase> ironLeggings();

        @NotNull Feature.Identity<ItemBase> ironNugget();

        @NotNull Feature.Identity<ItemBase> ironOre();

        @NotNull Feature.Identity<ItemBase> ironPickaxe();

        @NotNull Feature.Identity<ItemBase> ironShovel();

        @NotNull Feature.Identity<ItemBase> ironSword();

        @NotNull Feature.Identity<ItemBase> ironTrapdoor();

        @NotNull Feature.Identity<ItemBase> itemFrame();

        @NotNull Feature.Identity<ItemBase> jackOLantern();

        @NotNull Feature.Identity<ItemBase> jigsaw();

        @NotNull Feature.Identity<ItemBase> jukebox();

        @NotNull Feature.Identity<ItemBase> jungleBoat();

        @NotNull Feature.Identity<ItemBase> jungleButton();

        @NotNull Feature.Identity<ItemBase> jungleChestBoat();

        @NotNull Feature.Identity<ItemBase> jungleDoor();

        @NotNull Feature.Identity<ItemBase> jungleFence();

        @NotNull Feature.Identity<ItemBase> jungleFenceGate();

        @NotNull Feature.Identity<ItemBase> jungleHangingSign();

        @NotNull Feature.Identity<ItemBase> jungleLeaves();

        @NotNull Feature.Identity<ItemBase> jungleLog();

        @NotNull Feature.Identity<ItemBase> junglePlanks();

        @NotNull Feature.Identity<ItemBase> junglePressurePlate();

        @NotNull Feature.Identity<ItemBase> jungleSapling();

        @NotNull Feature.Identity<ItemBase> jungleSign();

        @NotNull Feature.Identity<ItemBase> jungleSlab();

        @NotNull Feature.Identity<ItemBase> jungleStairs();

        @NotNull Feature.Identity<ItemBase> jungleTrapdoor();

        @NotNull Feature.Identity<ItemBase> jungleWood();

        @NotNull Feature.Identity<ItemBase> kelp();

        @NotNull Feature.Identity<ItemBase> knowledgeBook();

        @NotNull Feature.Identity<ItemBase> ladder();

        @NotNull Feature.Identity<ItemBase> lantern();

        @NotNull Feature.Identity<ItemBase> lapisBlock();

        @NotNull Feature.Identity<ItemBase> lapisLazuli();

        @NotNull Feature.Identity<ItemBase> lapisOre();

        @NotNull Feature.Identity<ItemBase> largeAmethystBud();

        @NotNull Feature.Identity<ItemBase> largeFern();

        @NotNull Feature.Identity<ItemBase> lavaBucket();

        @NotNull Feature.Identity<ItemBase> lead();

        @NotNull Feature.Identity<ItemBase> leather();

        @NotNull Feature.Identity<ItemBase> leatherBoots();

        @NotNull Feature.Identity<ItemBase> leatherChestplate();

        @NotNull Feature.Identity<ItemBase> leatherHelmet();

        @NotNull Feature.Identity<ItemBase> leatherHorseArmor();

        @NotNull Feature.Identity<ItemBase> leatherLeggings();

        @NotNull Feature.Identity<ItemBase> lectern();

        @NotNull Feature.Identity<ItemBase> lever();

        @NotNull Feature.Identity<ItemBase> light();

        @NotNull Feature.Identity<ItemBase> lightBlueBanner();

        @NotNull Feature.Identity<ItemBase> lightBlueBed();

        @NotNull Feature.Identity<ItemBase> lightBlueCandle();

        @NotNull Feature.Identity<ItemBase> lightBlueCarpet();

        @NotNull Feature.Identity<ItemBase> lightBlueConcrete();

        @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightBlueDye();

        @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightBlueTerracotta();

        @NotNull Feature.Identity<ItemBase> lightBlueWool();

        @NotNull Feature.Identity<ItemBase> lightGrayBanner();

        @NotNull Feature.Identity<ItemBase> lightGrayBed();

        @NotNull Feature.Identity<ItemBase> lightGrayCandle();

        @NotNull Feature.Identity<ItemBase> lightGrayCarpet();

        @NotNull Feature.Identity<ItemBase> lightGrayConcrete();

        @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightGrayDye();

        @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayShulkerBox();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightGrayTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayWool();

        @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> lightningRod();

        @NotNull Feature.Identity<ItemBase> lilac();

        @NotNull Feature.Identity<ItemBase> lilyOfTheValley();

        @NotNull Feature.Identity<ItemBase> lilyPad();

        @NotNull Feature.Identity<ItemBase> limeBanner();

        @NotNull Feature.Identity<ItemBase> limeBed();

        @NotNull Feature.Identity<ItemBase> limeCandle();

        @NotNull Feature.Identity<ItemBase> limeCarpet();

        @NotNull Feature.Identity<ItemBase> limeConcrete();

        @NotNull Feature.Identity<ItemBase> limeConcretePowder();

        @NotNull Feature.Identity<ItemBase> limeDye();

        @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> limeShulkerBox();

        @NotNull Feature.Identity<ItemBase> limeStainedGlass();

        @NotNull Feature.Identity<ItemBase> limeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> limeTerracotta();

        @NotNull Feature.Identity<ItemBase> limeWool();

        @NotNull Feature.Identity<ItemBase> lingeringPotion();

        @NotNull Feature.Identity<ItemBase> llamaSpawnEgg();

        @NotNull Feature.Identity<ItemBase> lodestone();

        @NotNull Feature.Identity<ItemBase> loom();

        @NotNull Feature.Identity<ItemBase> mace();

        @NotNull Feature.Identity<ItemBase> magentaBanner();

        @NotNull Feature.Identity<ItemBase> magentaBed();

        @NotNull Feature.Identity<ItemBase> magentaCandle();

        @NotNull Feature.Identity<ItemBase> magentaCarpet();

        @NotNull Feature.Identity<ItemBase> magentaConcrete();

        @NotNull Feature.Identity<ItemBase> magentaConcretePowder();

        @NotNull Feature.Identity<ItemBase> magentaDye();

        @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaShulkerBox();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlass();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> magentaTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaWool();

        @NotNull Feature.Identity<ItemBase> magmaBlock();

        @NotNull Feature.Identity<ItemBase> magmaCream();

        @NotNull Feature.Identity<ItemBase> magmaCubeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mangroveBoat();

        @NotNull Feature.Identity<ItemBase> mangroveButton();

        @NotNull Feature.Identity<ItemBase> mangroveChestBoat();

        @NotNull Feature.Identity<ItemBase> mangroveDoor();

        @NotNull Feature.Identity<ItemBase> mangroveFence();

        @NotNull Feature.Identity<ItemBase> mangroveFenceGate();

        @NotNull Feature.Identity<ItemBase> mangroveHangingSign();

        @NotNull Feature.Identity<ItemBase> mangroveLeaves();

        @NotNull Feature.Identity<ItemBase> mangroveLog();

        @NotNull Feature.Identity<ItemBase> mangrovePlanks();

        @NotNull Feature.Identity<ItemBase> mangrovePressurePlate();

        @NotNull Feature.Identity<ItemBase> mangrovePropagule();

        @NotNull Feature.Identity<ItemBase> mangroveRoots();

        @NotNull Feature.Identity<ItemBase> mangroveSign();

        @NotNull Feature.Identity<ItemBase> mangroveSlab();

        @NotNull Feature.Identity<ItemBase> mangroveStairs();

        @NotNull Feature.Identity<ItemBase> mangroveTrapdoor();

        @NotNull Feature.Identity<ItemBase> mangroveWood();

        @NotNull Feature.Identity<ItemBase> map();

        @NotNull Feature.Identity<ItemBase> mediumAmethystBud();

        @NotNull Feature.Identity<ItemBase> melon();

        @NotNull Feature.Identity<ItemBase> melonSeeds();

        @NotNull Feature.Identity<ItemBase> melonSlice();

        @NotNull Feature.Identity<ItemBase> milkBucket();

        @NotNull Feature.Identity<ItemBase> minecart();

        @NotNull Feature.Identity<ItemBase> minerPotterySherd();

        @NotNull Feature.Identity<ItemBase> mojangBannerPattern();

        @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mossBlock();

        @NotNull Feature.Identity<ItemBase> mossCarpet();

        @NotNull Feature.Identity<ItemBase> mossyCobblestone();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneSlab();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneStairs();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<ItemBase> mossyStoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> mossyStoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> mossyStoneBrickWall();

        @NotNull Feature.Identity<ItemBase> mossyStoneBricks();

        @NotNull Feature.Identity<ItemBase> mournerPotterySherd();

        @NotNull Feature.Identity<ItemBase> mud();

        @NotNull Feature.Identity<ItemBase> mudBrickSlab();

        @NotNull Feature.Identity<ItemBase> mudBrickStairs();

        @NotNull Feature.Identity<ItemBase> mudBrickWall();

        @NotNull Feature.Identity<ItemBase> mudBricks();

        @NotNull Feature.Identity<ItemBase> muddyMangroveRoots();

        @NotNull Feature.Identity<ItemBase> muleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mushroomStem();

        @NotNull Feature.Identity<ItemBase> mushroomStew();

        @NotNull Feature.Identity<ItemBase> musicDisc11();

        @NotNull Feature.Identity<ItemBase> musicDisc13();

        @NotNull Feature.Identity<ItemBase> musicDisc5();

        @NotNull Feature.Identity<ItemBase> musicDiscBlocks();

        @NotNull Feature.Identity<ItemBase> musicDiscCat();

        @NotNull Feature.Identity<ItemBase> musicDiscChirp();

        @NotNull Feature.Identity<ItemBase> musicDiscFar();

        @NotNull Feature.Identity<ItemBase> musicDiscMall();

        @NotNull Feature.Identity<ItemBase> musicDiscMellohi();

        @NotNull Feature.Identity<ItemBase> musicDiscOtherside();

        @NotNull Feature.Identity<ItemBase> musicDiscPigstep();

        @NotNull Feature.Identity<ItemBase> musicDiscRelic();

        @NotNull Feature.Identity<ItemBase> musicDiscStal();

        @NotNull Feature.Identity<ItemBase> musicDiscStrad();

        @NotNull Feature.Identity<ItemBase> musicDiscWait();

        @NotNull Feature.Identity<ItemBase> musicDiscWard();

        @NotNull Feature.Identity<ItemBase> mutton();

        @NotNull Feature.Identity<ItemBase> mycelium();

        @NotNull Feature.Identity<ItemBase> nameTag();

        @NotNull Feature.Identity<ItemBase> nautilusShell();

        @NotNull Feature.Identity<ItemBase> netherBrick();

        @NotNull Feature.Identity<ItemBase> netherBrickFence();

        @NotNull Feature.Identity<ItemBase> netherBrickSlab();

        @NotNull Feature.Identity<ItemBase> netherBrickStairs();

        @NotNull Feature.Identity<ItemBase> netherBrickWall();

        @NotNull Feature.Identity<ItemBase> netherBricks();

        @NotNull Feature.Identity<ItemBase> netherGoldOre();

        @NotNull Feature.Identity<ItemBase> netherQuartzOre();

        @NotNull Feature.Identity<ItemBase> netherSprouts();

        @NotNull Feature.Identity<ItemBase> netherStar();

        @NotNull Feature.Identity<ItemBase> netherWart();

        @NotNull Feature.Identity<ItemBase> netherWartBlock();

        @NotNull Feature.Identity<ItemBase> netheriteAxe();

        @NotNull Feature.Identity<ItemBase> netheriteBlock();

        @NotNull Feature.Identity<ItemBase> netheriteBoots();

        @NotNull Feature.Identity<ItemBase> netheriteChestplate();

        @NotNull Feature.Identity<ItemBase> netheriteHelmet();

        @NotNull Feature.Identity<ItemBase> netheriteHoe();

        @NotNull Feature.Identity<ItemBase> netheriteIngot();

        @NotNull Feature.Identity<ItemBase> netheriteLeggings();

        @NotNull Feature.Identity<ItemBase> netheritePickaxe();

        @NotNull Feature.Identity<ItemBase> netheriteScrap();

        @NotNull Feature.Identity<ItemBase> netheriteShovel();

        @NotNull Feature.Identity<ItemBase> netheriteSword();

        @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> netherrack();

        @NotNull Feature.Identity<ItemBase> noteBlock();

        @NotNull Feature.Identity<ItemBase> oakBoat();

        @NotNull Feature.Identity<ItemBase> oakButton();

        @NotNull Feature.Identity<ItemBase> oakChestBoat();

        @NotNull Feature.Identity<ItemBase> oakDoor();

        @NotNull Feature.Identity<ItemBase> oakFence();

        @NotNull Feature.Identity<ItemBase> oakFenceGate();

        @NotNull Feature.Identity<ItemBase> oakHangingSign();

        @NotNull Feature.Identity<ItemBase> oakLeaves();

        @NotNull Feature.Identity<ItemBase> oakLog();

        @NotNull Feature.Identity<ItemBase> oakPlanks();

        @NotNull Feature.Identity<ItemBase> oakPressurePlate();

        @NotNull Feature.Identity<ItemBase> oakSapling();

        @NotNull Feature.Identity<ItemBase> oakSign();

        @NotNull Feature.Identity<ItemBase> oakSlab();

        @NotNull Feature.Identity<ItemBase> oakStairs();

        @NotNull Feature.Identity<ItemBase> oakTrapdoor();

        @NotNull Feature.Identity<ItemBase> oakWood();

        @NotNull Feature.Identity<ItemBase> observer();

        @NotNull Feature.Identity<ItemBase> obsidian();

        @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ochreFroglight();

        @NotNull Feature.Identity<ItemBase> ominousBottle();

        @NotNull Feature.Identity<ItemBase> ominousTrialKey();

        @NotNull Feature.Identity<ItemBase> orangeBanner();

        @NotNull Feature.Identity<ItemBase> orangeBed();

        @NotNull Feature.Identity<ItemBase> orangeCandle();

        @NotNull Feature.Identity<ItemBase> orangeCarpet();

        @NotNull Feature.Identity<ItemBase> orangeConcrete();

        @NotNull Feature.Identity<ItemBase> orangeConcretePowder();

        @NotNull Feature.Identity<ItemBase> orangeDye();

        @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeShulkerBox();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlass();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> orangeTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeTulip();

        @NotNull Feature.Identity<ItemBase> orangeWool();

        @NotNull Feature.Identity<ItemBase> oxeyeDaisy();

        @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> packedMud();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> pandaSpawnEgg();

        @NotNull Feature.Identity<ItemBase> paper();

        @NotNull Feature.Identity<ItemBase> parrotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pearlescentFroglight();

        @NotNull Feature.Identity<ItemBase> peony();

        @NotNull Feature.Identity<ItemBase> petrifiedOakSlab();

        @NotNull Feature.Identity<ItemBase> phantomMembrane();

        @NotNull Feature.Identity<ItemBase> phantomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pigSpawnEgg();

        @NotNull Feature.Identity<ItemBase> piglinBannerPattern();

        @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> piglinHead();

        @NotNull Feature.Identity<ItemBase> piglinSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pillagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pinkBanner();

        @NotNull Feature.Identity<ItemBase> pinkBed();

        @NotNull Feature.Identity<ItemBase> pinkCandle();

        @NotNull Feature.Identity<ItemBase> pinkCarpet();

        @NotNull Feature.Identity<ItemBase> pinkConcrete();

        @NotNull Feature.Identity<ItemBase> pinkConcretePowder();

        @NotNull Feature.Identity<ItemBase> pinkDye();

        @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkPetals();

        @NotNull Feature.Identity<ItemBase> pinkShulkerBox();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlass();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> pinkTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkTulip();

        @NotNull Feature.Identity<ItemBase> pinkWool();

        @NotNull Feature.Identity<ItemBase> piston();

        @NotNull Feature.Identity<ItemBase> pitcherPlant();

        @NotNull Feature.Identity<ItemBase> pitcherPod();

        @NotNull Feature.Identity<ItemBase> playerHead();

        @NotNull Feature.Identity<ItemBase> plentyPotterySherd();

        @NotNull Feature.Identity<ItemBase> podzol();

        @NotNull Feature.Identity<ItemBase> pointedDripstone();

        @NotNull Feature.Identity<ItemBase> poisonousPotato();

        @NotNull Feature.Identity<ItemBase> polarBearSpawnEgg();

        @NotNull Feature.Identity<ItemBase> polishedAndesite();

        @NotNull Feature.Identity<ItemBase> polishedAndesiteSlab();

        @NotNull Feature.Identity<ItemBase> polishedAndesiteStairs();

        @NotNull Feature.Identity<ItemBase> polishedBasalt();

        @NotNull Feature.Identity<ItemBase> polishedBlackstone();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickWall();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneBricks();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneButton();

        @NotNull Feature.Identity<ItemBase> polishedBlackstonePressurePlate();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneSlab();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneStairs();

        @NotNull Feature.Identity<ItemBase> polishedBlackstoneWall();

        @NotNull Feature.Identity<ItemBase> polishedDeepslate();

        @NotNull Feature.Identity<ItemBase> polishedDeepslateSlab();

        @NotNull Feature.Identity<ItemBase> polishedDeepslateStairs();

        @NotNull Feature.Identity<ItemBase> polishedDeepslateWall();

        @NotNull Feature.Identity<ItemBase> polishedDiorite();

        @NotNull Feature.Identity<ItemBase> polishedDioriteSlab();

        @NotNull Feature.Identity<ItemBase> polishedDioriteStairs();

        @NotNull Feature.Identity<ItemBase> polishedGranite();

        @NotNull Feature.Identity<ItemBase> polishedGraniteSlab();

        @NotNull Feature.Identity<ItemBase> polishedGraniteStairs();

        @NotNull Feature.Identity<ItemBase> polishedTuff();

        @NotNull Feature.Identity<ItemBase> polishedTuffSlab();

        @NotNull Feature.Identity<ItemBase> polishedTuffStairs();

        @NotNull Feature.Identity<ItemBase> polishedTuffWall();

        @NotNull Feature.Identity<ItemBase> poppedChorusFruit();

        @NotNull Feature.Identity<ItemBase> poppy();

        @NotNull Feature.Identity<ItemBase> porkchop();

        @NotNull Feature.Identity<ItemBase> potato();

        @NotNull Feature.Identity<ItemBase> potion();

        @NotNull Feature.Identity<ItemBase> powderSnowBucket();

        @NotNull Feature.Identity<ItemBase> poweredRail();

        @NotNull Feature.Identity<ItemBase> prismarine();

        @NotNull Feature.Identity<ItemBase> prismarineBrickSlab();

        @NotNull Feature.Identity<ItemBase> prismarineBrickStairs();

        @NotNull Feature.Identity<ItemBase> prismarineBricks();

        @NotNull Feature.Identity<ItemBase> prismarineCrystals();

        @NotNull Feature.Identity<ItemBase> prismarineShard();

        @NotNull Feature.Identity<ItemBase> prismarineSlab();

        @NotNull Feature.Identity<ItemBase> prismarineStairs();

        @NotNull Feature.Identity<ItemBase> prismarineWall();

        @NotNull Feature.Identity<ItemBase> prizePotterySherd();

        @NotNull Feature.Identity<ItemBase> pufferfish();

        @NotNull Feature.Identity<ItemBase> pufferfishBucket();

        @NotNull Feature.Identity<ItemBase> pufferfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pumpkin();

        @NotNull Feature.Identity<ItemBase> pumpkinPie();

        @NotNull Feature.Identity<ItemBase> pumpkinSeeds();

        @NotNull Feature.Identity<ItemBase> purpleBanner();

        @NotNull Feature.Identity<ItemBase> purpleBed();

        @NotNull Feature.Identity<ItemBase> purpleCandle();

        @NotNull Feature.Identity<ItemBase> purpleCarpet();

        @NotNull Feature.Identity<ItemBase> purpleConcrete();

        @NotNull Feature.Identity<ItemBase> purpleConcretePowder();

        @NotNull Feature.Identity<ItemBase> purpleDye();

        @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleShulkerBox();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlass();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> purpleTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleWool();

        @NotNull Feature.Identity<ItemBase> purpurBlock();

        @NotNull Feature.Identity<ItemBase> purpurPillar();

        @NotNull Feature.Identity<ItemBase> purpurSlab();

        @NotNull Feature.Identity<ItemBase> purpurStairs();

        @NotNull Feature.Identity<ItemBase> quartz();

        @NotNull Feature.Identity<ItemBase> quartzBlock();

        @NotNull Feature.Identity<ItemBase> quartzBricks();

        @NotNull Feature.Identity<ItemBase> quartzPillar();

        @NotNull Feature.Identity<ItemBase> quartzSlab();

        @NotNull Feature.Identity<ItemBase> quartzStairs();

        @NotNull Feature.Identity<ItemBase> rabbit();

        @NotNull Feature.Identity<ItemBase> rabbitFoot();

        @NotNull Feature.Identity<ItemBase> rabbitHide();

        @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg();

        @NotNull Feature.Identity<ItemBase> rabbitStew();

        @NotNull Feature.Identity<ItemBase> rail();

        @NotNull Feature.Identity<ItemBase> raiserArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> rawCopper();

        @NotNull Feature.Identity<ItemBase> rawCopperBlock();

        @NotNull Feature.Identity<ItemBase> rawGold();

        @NotNull Feature.Identity<ItemBase> rawGoldBlock();

        @NotNull Feature.Identity<ItemBase> rawIron();

        @NotNull Feature.Identity<ItemBase> rawIronBlock();

        @NotNull Feature.Identity<ItemBase> recoveryCompass();

        @NotNull Feature.Identity<ItemBase> redBanner();

        @NotNull Feature.Identity<ItemBase> redBed();

        @NotNull Feature.Identity<ItemBase> redCandle();

        @NotNull Feature.Identity<ItemBase> redCarpet();

        @NotNull Feature.Identity<ItemBase> redConcrete();

        @NotNull Feature.Identity<ItemBase> redConcretePowder();

        @NotNull Feature.Identity<ItemBase> redDye();

        @NotNull Feature.Identity<ItemBase> redGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> redMushroom();

        @NotNull Feature.Identity<ItemBase> redMushroomBlock();

        @NotNull Feature.Identity<ItemBase> redNetherBrickSlab();

        @NotNull Feature.Identity<ItemBase> redNetherBrickStairs();

        @NotNull Feature.Identity<ItemBase> redNetherBrickWall();

        @NotNull Feature.Identity<ItemBase> redNetherBricks();

        @NotNull Feature.Identity<ItemBase> redSand();

        @NotNull Feature.Identity<ItemBase> redSandstone();

        @NotNull Feature.Identity<ItemBase> redSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> redSandstoneStairs();

        @NotNull Feature.Identity<ItemBase> redSandstoneWall();

        @NotNull Feature.Identity<ItemBase> redShulkerBox();

        @NotNull Feature.Identity<ItemBase> redStainedGlass();

        @NotNull Feature.Identity<ItemBase> redStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> redTerracotta();

        @NotNull Feature.Identity<ItemBase> redTulip();

        @NotNull Feature.Identity<ItemBase> redWool();

        @NotNull Feature.Identity<ItemBase> redstone();

        @NotNull Feature.Identity<ItemBase> redstoneBlock();

        @NotNull Feature.Identity<ItemBase> redstoneLamp();

        @NotNull Feature.Identity<ItemBase> redstoneOre();

        @NotNull Feature.Identity<ItemBase> redstoneTorch();

        @NotNull Feature.Identity<ItemBase> reinforcedDeepslate();

        @NotNull Feature.Identity<ItemBase> repeater();

        @NotNull Feature.Identity<ItemBase> repeatingCommandBlock();

        @NotNull Feature.Identity<ItemBase> respawnAnchor();

        @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> rootedDirt();

        @NotNull Feature.Identity<ItemBase> roseBush();

        @NotNull Feature.Identity<ItemBase> rottenFlesh();

        @NotNull Feature.Identity<ItemBase> saddle();

        @NotNull Feature.Identity<ItemBase> salmon();

        @NotNull Feature.Identity<ItemBase> salmonBucket();

        @NotNull Feature.Identity<ItemBase> salmonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sand();

        @NotNull Feature.Identity<ItemBase> sandstone();

        @NotNull Feature.Identity<ItemBase> sandstoneSlab();

        @NotNull Feature.Identity<ItemBase> sandstoneStairs();

        @NotNull Feature.Identity<ItemBase> sandstoneWall();

        @NotNull Feature.Identity<ItemBase> scaffolding();

        @NotNull Feature.Identity<ItemBase> scrapePotterySherd();

        @NotNull Feature.Identity<ItemBase> sculk();

        @NotNull Feature.Identity<ItemBase> sculkCatalyst();

        @NotNull Feature.Identity<ItemBase> sculkSensor();

        @NotNull Feature.Identity<ItemBase> sculkShrieker();

        @NotNull Feature.Identity<ItemBase> sculkVein();

        @NotNull Feature.Identity<ItemBase> seaLantern();

        @NotNull Feature.Identity<ItemBase> seaPickle();

        @NotNull Feature.Identity<ItemBase> seagrass();

        @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> shaperArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> sheafPotterySherd();

        @NotNull Feature.Identity<ItemBase> shears();

        @NotNull Feature.Identity<ItemBase> sheepSpawnEgg();

        @NotNull Feature.Identity<ItemBase> shelterPotterySherd();

        @NotNull Feature.Identity<ItemBase> shield();

        @NotNull Feature.Identity<ItemBase> shortGrass();

        @NotNull Feature.Identity<ItemBase> shroomlight();

        @NotNull Feature.Identity<ItemBase> shulkerBox();

        @NotNull Feature.Identity<ItemBase> shulkerShell();

        @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> silenceArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonSkull();

        @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skullBannerPattern();

        @NotNull Feature.Identity<ItemBase> skullPotterySherd();

        @NotNull Feature.Identity<ItemBase> slimeBall();

        @NotNull Feature.Identity<ItemBase> slimeBlock();

        @NotNull Feature.Identity<ItemBase> slimeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> smallAmethystBud();

        @NotNull Feature.Identity<ItemBase> smallDripleaf();

        @NotNull Feature.Identity<ItemBase> smithingTable();

        @NotNull Feature.Identity<ItemBase> smoker();

        @NotNull Feature.Identity<ItemBase> smoothBasalt();

        @NotNull Feature.Identity<ItemBase> smoothQuartz();

        @NotNull Feature.Identity<ItemBase> smoothQuartzSlab();

        @NotNull Feature.Identity<ItemBase> smoothQuartzStairs();

        @NotNull Feature.Identity<ItemBase> smoothRedSandstone();

        @NotNull Feature.Identity<ItemBase> smoothRedSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> smoothRedSandstoneStairs();

        @NotNull Feature.Identity<ItemBase> smoothSandstone();

        @NotNull Feature.Identity<ItemBase> smoothSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> smoothSandstoneStairs();

        @NotNull Feature.Identity<ItemBase> smoothStone();

        @NotNull Feature.Identity<ItemBase> smoothStoneSlab();

        @NotNull Feature.Identity<ItemBase> snifferEgg();

        @NotNull Feature.Identity<ItemBase> snifferSpawnEgg();

        @NotNull Feature.Identity<ItemBase> snortPotterySherd();

        @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> snow();

        @NotNull Feature.Identity<ItemBase> snowBlock();

        @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> snowball();

        @NotNull Feature.Identity<ItemBase> soulCampfire();

        @NotNull Feature.Identity<ItemBase> soulLantern();

        @NotNull Feature.Identity<ItemBase> soulSand();

        @NotNull Feature.Identity<ItemBase> soulSoil();

        @NotNull Feature.Identity<ItemBase> soulTorch();

        @NotNull Feature.Identity<ItemBase> spawner();

        @NotNull Feature.Identity<ItemBase> spectralArrow();

        @NotNull Feature.Identity<ItemBase> spiderEye();

        @NotNull Feature.Identity<ItemBase> spiderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> splashPotion();

        @NotNull Feature.Identity<ItemBase> sponge();

        @NotNull Feature.Identity<ItemBase> sporeBlossom();

        @NotNull Feature.Identity<ItemBase> spruceBoat();

        @NotNull Feature.Identity<ItemBase> spruceButton();

        @NotNull Feature.Identity<ItemBase> spruceChestBoat();

        @NotNull Feature.Identity<ItemBase> spruceDoor();

        @NotNull Feature.Identity<ItemBase> spruceFence();

        @NotNull Feature.Identity<ItemBase> spruceFenceGate();

        @NotNull Feature.Identity<ItemBase> spruceHangingSign();

        @NotNull Feature.Identity<ItemBase> spruceLeaves();

        @NotNull Feature.Identity<ItemBase> spruceLog();

        @NotNull Feature.Identity<ItemBase> sprucePlanks();

        @NotNull Feature.Identity<ItemBase> sprucePressurePlate();

        @NotNull Feature.Identity<ItemBase> spruceSapling();

        @NotNull Feature.Identity<ItemBase> spruceSign();

        @NotNull Feature.Identity<ItemBase> spruceSlab();

        @NotNull Feature.Identity<ItemBase> spruceStairs();

        @NotNull Feature.Identity<ItemBase> spruceTrapdoor();

        @NotNull Feature.Identity<ItemBase> spruceWood();

        @NotNull Feature.Identity<ItemBase> spyglass();

        @NotNull Feature.Identity<ItemBase> squidSpawnEgg();

        @NotNull Feature.Identity<ItemBase> stick();

        @NotNull Feature.Identity<ItemBase> stickyPiston();

        @NotNull Feature.Identity<ItemBase> stone();

        @NotNull Feature.Identity<ItemBase> stoneAxe();

        @NotNull Feature.Identity<ItemBase> stoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> stoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> stoneBrickWall();

        @NotNull Feature.Identity<ItemBase> stoneBricks();

        @NotNull Feature.Identity<ItemBase> stoneButton();

        @NotNull Feature.Identity<ItemBase> stoneHoe();

        @NotNull Feature.Identity<ItemBase> stonePickaxe();

        @NotNull Feature.Identity<ItemBase> stonePressurePlate();

        @NotNull Feature.Identity<ItemBase> stoneShovel();

        @NotNull Feature.Identity<ItemBase> stoneSlab();

        @NotNull Feature.Identity<ItemBase> stoneStairs();

        @NotNull Feature.Identity<ItemBase> stoneSword();

        @NotNull Feature.Identity<ItemBase> stonecutter();

        @NotNull Feature.Identity<ItemBase> straySpawnEgg();

        @NotNull Feature.Identity<ItemBase> striderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> string();

        @NotNull Feature.Identity<ItemBase> strippedAcaciaLog();

        @NotNull Feature.Identity<ItemBase> strippedAcaciaWood();

        @NotNull Feature.Identity<ItemBase> strippedBambooBlock();

        @NotNull Feature.Identity<ItemBase> strippedBirchLog();

        @NotNull Feature.Identity<ItemBase> strippedBirchWood();

        @NotNull Feature.Identity<ItemBase> strippedCherryLog();

        @NotNull Feature.Identity<ItemBase> strippedCherryWood();

        @NotNull Feature.Identity<ItemBase> strippedCrimsonHyphae();

        @NotNull Feature.Identity<ItemBase> strippedCrimsonStem();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakLog();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakWood();

        @NotNull Feature.Identity<ItemBase> strippedJungleLog();

        @NotNull Feature.Identity<ItemBase> strippedJungleWood();

        @NotNull Feature.Identity<ItemBase> strippedMangroveLog();

        @NotNull Feature.Identity<ItemBase> strippedMangroveWood();

        @NotNull Feature.Identity<ItemBase> strippedOakLog();

        @NotNull Feature.Identity<ItemBase> strippedOakWood();

        @NotNull Feature.Identity<ItemBase> strippedSpruceLog();

        @NotNull Feature.Identity<ItemBase> strippedSpruceWood();

        @NotNull Feature.Identity<ItemBase> strippedWarpedHyphae();

        @NotNull Feature.Identity<ItemBase> strippedWarpedStem();

        @NotNull Feature.Identity<ItemBase> structureBlock();

        @NotNull Feature.Identity<ItemBase> structureVoid();

        @NotNull Feature.Identity<ItemBase> sugar();

        @NotNull Feature.Identity<ItemBase> sugarCane();

        @NotNull Feature.Identity<ItemBase> sunflower();

        @NotNull Feature.Identity<ItemBase> suspiciousGravel();

        @NotNull Feature.Identity<ItemBase> suspiciousSand();

        @NotNull Feature.Identity<ItemBase> suspiciousStew();

        @NotNull Feature.Identity<ItemBase> sweetBerries();

        @NotNull Feature.Identity<ItemBase> tadpoleBucket();

        @NotNull Feature.Identity<ItemBase> tadpoleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> target();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> tintedGlass();

        @NotNull Feature.Identity<ItemBase> tippedArrow();

        @NotNull Feature.Identity<ItemBase> tnt();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> torch();

        @NotNull Feature.Identity<ItemBase> torchflower();

        @NotNull Feature.Identity<ItemBase> torchflowerSeeds();

        @NotNull Feature.Identity<ItemBase> totemOfUndying();

        @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg();

        @NotNull Feature.Identity<ItemBase> trappedChest();

        @NotNull Feature.Identity<ItemBase> trialKey();

        @NotNull Feature.Identity<ItemBase> trialSpawner();

        @NotNull Feature.Identity<ItemBase> trident();

        @NotNull Feature.Identity<ItemBase> tripwireHook();

        @NotNull Feature.Identity<ItemBase> tropicalFish();

        @NotNull Feature.Identity<ItemBase> tropicalFishBucket();

        @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> tubeCoral();

        @NotNull Feature.Identity<ItemBase> tubeCoralBlock();

        @NotNull Feature.Identity<ItemBase> tubeCoralFan();

        @NotNull Feature.Identity<ItemBase> tuff();

        @NotNull Feature.Identity<ItemBase> tuffBrickSlab();

        @NotNull Feature.Identity<ItemBase> tuffBrickStairs();

        @NotNull Feature.Identity<ItemBase> tuffBrickWall();

        @NotNull Feature.Identity<ItemBase> tuffBricks();

        @NotNull Feature.Identity<ItemBase> tuffSlab();

        @NotNull Feature.Identity<ItemBase> tuffStairs();

        @NotNull Feature.Identity<ItemBase> tuffWall();

        @NotNull Feature.Identity<ItemBase> turtleEgg();

        @NotNull Feature.Identity<ItemBase> turtleHelmet();

        @NotNull Feature.Identity<ItemBase> turtleScute();

        @NotNull Feature.Identity<ItemBase> turtleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> twistingVines();

        @NotNull Feature.Identity<ItemBase> vault();

        @NotNull Feature.Identity<ItemBase> verdantFroglight();

        @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> vexSpawnEgg();

        @NotNull Feature.Identity<ItemBase> villagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vine();

        @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> wardenSpawnEgg();

        @NotNull Feature.Identity<ItemBase> warpedButton();

        @NotNull Feature.Identity<ItemBase> warpedDoor();

        @NotNull Feature.Identity<ItemBase> warpedFence();

        @NotNull Feature.Identity<ItemBase> warpedFenceGate();

        @NotNull Feature.Identity<ItemBase> warpedFungus();

        @NotNull Feature.Identity<ItemBase> warpedFungusOnAStick();

        @NotNull Feature.Identity<ItemBase> warpedHangingSign();

        @NotNull Feature.Identity<ItemBase> warpedHyphae();

        @NotNull Feature.Identity<ItemBase> warpedNylium();

        @NotNull Feature.Identity<ItemBase> warpedPlanks();

        @NotNull Feature.Identity<ItemBase> warpedPressurePlate();

        @NotNull Feature.Identity<ItemBase> warpedRoots();

        @NotNull Feature.Identity<ItemBase> warpedSign();

        @NotNull Feature.Identity<ItemBase> warpedSlab();

        @NotNull Feature.Identity<ItemBase> warpedStairs();

        @NotNull Feature.Identity<ItemBase> warpedStem();

        @NotNull Feature.Identity<ItemBase> warpedTrapdoor();

        @NotNull Feature.Identity<ItemBase> warpedWartBlock();

        @NotNull Feature.Identity<ItemBase> waterBucket();

        @NotNull Feature.Identity<ItemBase> waxedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedCopperBlock();

        @NotNull Feature.Identity<ItemBase> waxedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCopperBulb();

        @NotNull Feature.Identity<ItemBase> weatheredCopperDoor();

        @NotNull Feature.Identity<ItemBase> weatheredCopperGrate();

        @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> weepingVines();

        @NotNull Feature.Identity<ItemBase> wetSponge();

        @NotNull Feature.Identity<ItemBase> wheat();

        @NotNull Feature.Identity<ItemBase> wheatSeeds();

        @NotNull Feature.Identity<ItemBase> whiteBanner();

        @NotNull Feature.Identity<ItemBase> whiteBed();

        @NotNull Feature.Identity<ItemBase> whiteCandle();

        @NotNull Feature.Identity<ItemBase> whiteCarpet();

        @NotNull Feature.Identity<ItemBase> whiteConcrete();

        @NotNull Feature.Identity<ItemBase> whiteConcretePowder();

        @NotNull Feature.Identity<ItemBase> whiteDye();

        @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteShulkerBox();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlass();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> whiteTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteTulip();

        @NotNull Feature.Identity<ItemBase> whiteWool();

        @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> windCharge();

        @NotNull Feature.Identity<ItemBase> witchSpawnEgg();

        @NotNull Feature.Identity<ItemBase> witherRose();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSkull();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> witherSpawnEgg();

        @NotNull Feature.Identity<ItemBase> wolfArmor();

        @NotNull Feature.Identity<ItemBase> wolfSpawnEgg();

        @NotNull Feature.Identity<ItemBase> woodenAxe();

        @NotNull Feature.Identity<ItemBase> woodenHoe();

        @NotNull Feature.Identity<ItemBase> woodenPickaxe();

        @NotNull Feature.Identity<ItemBase> woodenShovel();

        @NotNull Feature.Identity<ItemBase> woodenSword();

        @NotNull Feature.Identity<ItemBase> writableBook();

        @NotNull Feature.Identity<ItemBase> writtenBook();

        @NotNull Feature.Identity<ItemBase> yellowBanner();

        @NotNull Feature.Identity<ItemBase> yellowBed();

        @NotNull Feature.Identity<ItemBase> yellowCandle();

        @NotNull Feature.Identity<ItemBase> yellowCarpet();

        @NotNull Feature.Identity<ItemBase> yellowConcrete();

        @NotNull Feature.Identity<ItemBase> yellowConcretePowder();

        @NotNull Feature.Identity<ItemBase> yellowDye();

        @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowShulkerBox();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlass();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> yellowTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowWool();

        @NotNull Feature.Identity<ItemBase> zoglinSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieHead();

        @NotNull Feature.Identity<ItemBase> zombieHorseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieVillagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1203Platform.Entities {

        @NotNull Feature.Identity<EntityBase> armadillo();

        @NotNull Feature.Identity<EntityBase> bogged();

        @NotNull Feature.Identity<EntityBase> breezeWindCharge();

        @NotNull Feature.Identity<EntityBase> ominousItemSpawner();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1203Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> cobwebBreak();

        @NotNull Feature.Identity<SoundBase> cobwebFall();

        @NotNull Feature.Identity<SoundBase> cobwebHit();

        @NotNull Feature.Identity<SoundBase> cobwebPlace();

        @NotNull Feature.Identity<SoundBase> cobwebStep();

        @NotNull Feature.Identity<SoundBase> heavyCoreBreak();

        @NotNull Feature.Identity<SoundBase> heavyCoreFall();

        @NotNull Feature.Identity<SoundBase> heavyCoreHit();

        @NotNull Feature.Identity<SoundBase> heavyCorePlace();

        @NotNull Feature.Identity<SoundBase> heavyCoreStep();

        @NotNull Feature.Identity<SoundBase> trialSpawnerAboutToSpawnItem();

        @NotNull Feature.Identity<SoundBase> trialSpawnerAmbientCharged();

        @NotNull Feature.Identity<SoundBase> trialSpawnerChargeActivate();

        @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItem();

        @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItemBegin();

        @NotNull Feature.Identity<SoundBase> vaultActivate();

        @NotNull Feature.Identity<SoundBase> vaultAmbient();

        @NotNull Feature.Identity<SoundBase> vaultBreak();

        @NotNull Feature.Identity<SoundBase> vaultCloseShutter();

        @NotNull Feature.Identity<SoundBase> vaultDeactivate();

        @NotNull Feature.Identity<SoundBase> vaultEjectItem();

        @NotNull Feature.Identity<SoundBase> vaultFall();

        @NotNull Feature.Identity<SoundBase> vaultHit();

        @NotNull Feature.Identity<SoundBase> vaultInsertItem();

        @NotNull Feature.Identity<SoundBase> vaultInsertItemFail();

        @NotNull Feature.Identity<SoundBase> vaultOpenShutter();

        @NotNull Feature.Identity<SoundBase> vaultPlace();

        @NotNull Feature.Identity<SoundBase> vaultStep();

        @NotNull Feature.Identity<SoundBase> wetSpongeDries();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity {

        @NotNull Feature.Identity<SoundBase> allayAmbientWithItem();

        @NotNull Feature.Identity<SoundBase> allayAmbientWithoutItem();

        @NotNull Feature.Identity<SoundBase> allayDeath();

        @NotNull Feature.Identity<SoundBase> allayHurt();

        @NotNull Feature.Identity<SoundBase> allayItemGiven();

        @NotNull Feature.Identity<SoundBase> allayItemTaken();

        @NotNull Feature.Identity<SoundBase> allayItemThrown();

        @NotNull Feature.Identity<SoundBase> armadilloAmbient();

        @NotNull Feature.Identity<SoundBase> armadilloBrush();

        @NotNull Feature.Identity<SoundBase> armadilloDeath();

        @NotNull Feature.Identity<SoundBase> armadilloEat();

        @NotNull Feature.Identity<SoundBase> armadilloHurt();

        @NotNull Feature.Identity<SoundBase> armadilloHurtReduced();

        @NotNull Feature.Identity<SoundBase> armadilloLand();

        @NotNull Feature.Identity<SoundBase> armadilloPeek();

        @NotNull Feature.Identity<SoundBase> armadilloRoll();

        @NotNull Feature.Identity<SoundBase> armadilloScuteDrop();

        @NotNull Feature.Identity<SoundBase> armadilloStep();

        @NotNull Feature.Identity<SoundBase> armadilloUnrollFinish();

        @NotNull Feature.Identity<SoundBase> armadilloUnrollStart();

        @NotNull Feature.Identity<SoundBase> armorStandBreak();

        @NotNull Feature.Identity<SoundBase> armorStandFall();

        @NotNull Feature.Identity<SoundBase> armorStandHit();

        @NotNull Feature.Identity<SoundBase> armorStandPlace();

        @NotNull Feature.Identity<SoundBase> arrowHit();

        @NotNull Feature.Identity<SoundBase> arrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> arrowShoot();

        @NotNull Feature.Identity<SoundBase> axolotlAttack();

        @NotNull Feature.Identity<SoundBase> axolotlDeath();

        @NotNull Feature.Identity<SoundBase> axolotlHurt();

        @NotNull Feature.Identity<SoundBase> axolotlIdleAir();

        @NotNull Feature.Identity<SoundBase> axolotlIdleWater();

        @NotNull Feature.Identity<SoundBase> axolotlSplash();

        @NotNull Feature.Identity<SoundBase> axolotlSwim();

        @NotNull Feature.Identity<SoundBase> batAmbient();

        @NotNull Feature.Identity<SoundBase> batDeath();

        @NotNull Feature.Identity<SoundBase> batHurt();

        @NotNull Feature.Identity<SoundBase> batLoop();

        @NotNull Feature.Identity<SoundBase> batTakeoff();

        @NotNull Feature.Identity<SoundBase> beeDeath();

        @NotNull Feature.Identity<SoundBase> beeHurt();

        @NotNull Feature.Identity<SoundBase> beeLoop();

        @NotNull Feature.Identity<SoundBase> beeLoopAggressive();

        @NotNull Feature.Identity<SoundBase> beePollinate();

        @NotNull Feature.Identity<SoundBase> beeSting();

        @NotNull Feature.Identity<SoundBase> blazeAmbient();

        @NotNull Feature.Identity<SoundBase> blazeBurn();

        @NotNull Feature.Identity<SoundBase> blazeDeath();

        @NotNull Feature.Identity<SoundBase> blazeHurt();

        @NotNull Feature.Identity<SoundBase> blazeShoot();

        @NotNull Feature.Identity<SoundBase> boatPaddleLand();

        @NotNull Feature.Identity<SoundBase> boatPaddleWater();

        @NotNull Feature.Identity<SoundBase> boggedAmbient();

        @NotNull Feature.Identity<SoundBase> boggedDeath();

        @NotNull Feature.Identity<SoundBase> boggedHurt();

        @NotNull Feature.Identity<SoundBase> boggedShear();

        @NotNull Feature.Identity<SoundBase> boggedStep();

        @NotNull Feature.Identity<SoundBase> breezeCharge();

        @NotNull Feature.Identity<SoundBase> breezeDeath();

        @NotNull Feature.Identity<SoundBase> breezeDeflect();

        @NotNull Feature.Identity<SoundBase> breezeHurt();

        @NotNull Feature.Identity<SoundBase> breezeIdleAir();

        @NotNull Feature.Identity<SoundBase> breezeIdleGround();

        @NotNull Feature.Identity<SoundBase> breezeInhale();

        @NotNull Feature.Identity<SoundBase> breezeJump();

        @NotNull Feature.Identity<SoundBase> breezeLand();

        @NotNull Feature.Identity<SoundBase> breezeShoot();

        @NotNull Feature.Identity<SoundBase> breezeSlide();

        @NotNull Feature.Identity<SoundBase> breezeWhirl();

        @NotNull Feature.Identity<SoundBase> breezeWindBurst();

        @NotNull Feature.Identity<SoundBase> camelAmbient();

        @NotNull Feature.Identity<SoundBase> camelDash();

        @NotNull Feature.Identity<SoundBase> camelDashReady();

        @NotNull Feature.Identity<SoundBase> camelDeath();

        @NotNull Feature.Identity<SoundBase> camelEat();

        @NotNull Feature.Identity<SoundBase> camelHurt();

        @NotNull Feature.Identity<SoundBase> camelSaddle();

        @NotNull Feature.Identity<SoundBase> camelSit();

        @NotNull Feature.Identity<SoundBase> camelStand();

        @NotNull Feature.Identity<SoundBase> camelStep();

        @NotNull Feature.Identity<SoundBase> camelStepSand();

        @NotNull Feature.Identity<SoundBase> catAmbient();

        @NotNull Feature.Identity<SoundBase> catBegForFood();

        @NotNull Feature.Identity<SoundBase> catDeath();

        @NotNull Feature.Identity<SoundBase> catEat();

        @NotNull Feature.Identity<SoundBase> catHiss();

        @NotNull Feature.Identity<SoundBase> catHurt();

        @NotNull Feature.Identity<SoundBase> catPurr();

        @NotNull Feature.Identity<SoundBase> catPurreow();

        @NotNull Feature.Identity<SoundBase> catStrayAmbient();

        @NotNull Feature.Identity<SoundBase> chickenAmbient();

        @NotNull Feature.Identity<SoundBase> chickenDeath();

        @NotNull Feature.Identity<SoundBase> chickenEgg();

        @NotNull Feature.Identity<SoundBase> chickenHurt();

        @NotNull Feature.Identity<SoundBase> chickenStep();

        @NotNull Feature.Identity<SoundBase> codAmbient();

        @NotNull Feature.Identity<SoundBase> codDeath();

        @NotNull Feature.Identity<SoundBase> codFlop();

        @NotNull Feature.Identity<SoundBase> codHurt();

        @NotNull Feature.Identity<SoundBase> cowAmbient();

        @NotNull Feature.Identity<SoundBase> cowDeath();

        @NotNull Feature.Identity<SoundBase> cowHurt();

        @NotNull Feature.Identity<SoundBase> cowMilk();

        @NotNull Feature.Identity<SoundBase> cowStep();

        @NotNull Feature.Identity<SoundBase> creeperDeath();

        @NotNull Feature.Identity<SoundBase> creeperHurt();

        @NotNull Feature.Identity<SoundBase> creeperPrimed();

        @NotNull Feature.Identity<SoundBase> dolphinAmbient();

        @NotNull Feature.Identity<SoundBase> dolphinAmbientWater();

        @NotNull Feature.Identity<SoundBase> dolphinAttack();

        @NotNull Feature.Identity<SoundBase> dolphinDeath();

        @NotNull Feature.Identity<SoundBase> dolphinEat();

        @NotNull Feature.Identity<SoundBase> dolphinHurt();

        @NotNull Feature.Identity<SoundBase> dolphinJump();

        @NotNull Feature.Identity<SoundBase> dolphinPlay();

        @NotNull Feature.Identity<SoundBase> dolphinSplash();

        @NotNull Feature.Identity<SoundBase> dolphinSwim();

        @NotNull Feature.Identity<SoundBase> donkeyAmbient();

        @NotNull Feature.Identity<SoundBase> donkeyAngry();

        @NotNull Feature.Identity<SoundBase> donkeyChest();

        @NotNull Feature.Identity<SoundBase> donkeyDeath();

        @NotNull Feature.Identity<SoundBase> donkeyEat();

        @NotNull Feature.Identity<SoundBase> donkeyHurt();

        @NotNull Feature.Identity<SoundBase> donkeyJump();

        @NotNull Feature.Identity<SoundBase> dragonFireballExplode();

        @NotNull Feature.Identity<SoundBase> drownedAmbient();

        @NotNull Feature.Identity<SoundBase> drownedAmbientWater();

        @NotNull Feature.Identity<SoundBase> drownedDeath();

        @NotNull Feature.Identity<SoundBase> drownedDeathWater();

        @NotNull Feature.Identity<SoundBase> drownedHurt();

        @NotNull Feature.Identity<SoundBase> drownedHurtWater();

        @NotNull Feature.Identity<SoundBase> drownedShoot();

        @NotNull Feature.Identity<SoundBase> drownedStep();

        @NotNull Feature.Identity<SoundBase> drownedSwim();

        @NotNull Feature.Identity<SoundBase> eggThrow();

        @NotNull Feature.Identity<SoundBase> elderGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> elderGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> elderGuardianCurse();

        @NotNull Feature.Identity<SoundBase> elderGuardianDeath();

        @NotNull Feature.Identity<SoundBase> elderGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> elderGuardianFlop();

        @NotNull Feature.Identity<SoundBase> elderGuardianHurt();

        @NotNull Feature.Identity<SoundBase> elderGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> enderDragonAmbient();

        @NotNull Feature.Identity<SoundBase> enderDragonDeath();

        @NotNull Feature.Identity<SoundBase> enderDragonFlap();

        @NotNull Feature.Identity<SoundBase> enderDragonGrowl();

        @NotNull Feature.Identity<SoundBase> enderDragonHurt();

        @NotNull Feature.Identity<SoundBase> enderDragonShoot();

        @NotNull Feature.Identity<SoundBase> enderEyeDeath();

        @NotNull Feature.Identity<SoundBase> enderEyeLaunch();

        @NotNull Feature.Identity<SoundBase> enderPearlThrow();

        @NotNull Feature.Identity<SoundBase> endermanAmbient();

        @NotNull Feature.Identity<SoundBase> endermanDeath();

        @NotNull Feature.Identity<SoundBase> endermanHurt();

        @NotNull Feature.Identity<SoundBase> endermanScream();

        @NotNull Feature.Identity<SoundBase> endermanStare();

        @NotNull Feature.Identity<SoundBase> endermanTeleport();

        @NotNull Feature.Identity<SoundBase> endermiteAmbient();

        @NotNull Feature.Identity<SoundBase> endermiteDeath();

        @NotNull Feature.Identity<SoundBase> endermiteHurt();

        @NotNull Feature.Identity<SoundBase> endermiteStep();

        @NotNull Feature.Identity<SoundBase> evokerAmbient();

        @NotNull Feature.Identity<SoundBase> evokerCastSpell();

        @NotNull Feature.Identity<SoundBase> evokerCelebrate();

        @NotNull Feature.Identity<SoundBase> evokerDeath();

        @NotNull Feature.Identity<SoundBase> evokerHurt();

        @NotNull Feature.Identity<SoundBase> evokerPrepareAttack();

        @NotNull Feature.Identity<SoundBase> evokerPrepareSummon();

        @NotNull Feature.Identity<SoundBase> evokerPrepareWololo();

        @NotNull Feature.Identity<SoundBase> evokerFangsAttack();

        @NotNull Feature.Identity<SoundBase> experienceBottleThrow();

        @NotNull Feature.Identity<SoundBase> experienceOrbPickup();

        @NotNull Feature.Identity<SoundBase> fireworkRocketBlast();

        @NotNull Feature.Identity<SoundBase> fireworkRocketBlastFar();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlast();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlastFar();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLaunch();

        @NotNull Feature.Identity<SoundBase> fireworkRocketShoot();

        @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkle();

        @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkleFar();

        @NotNull Feature.Identity<SoundBase> fishSwim();

        @NotNull Feature.Identity<SoundBase> fishingBobberRetrieve();

        @NotNull Feature.Identity<SoundBase> fishingBobberSplash();

        @NotNull Feature.Identity<SoundBase> fishingBobberThrow();

        @NotNull Feature.Identity<SoundBase> foxAggro();

        @NotNull Feature.Identity<SoundBase> foxAmbient();

        @NotNull Feature.Identity<SoundBase> foxBite();

        @NotNull Feature.Identity<SoundBase> foxDeath();

        @NotNull Feature.Identity<SoundBase> foxEat();

        @NotNull Feature.Identity<SoundBase> foxHurt();

        @NotNull Feature.Identity<SoundBase> foxScreech();

        @NotNull Feature.Identity<SoundBase> foxSleep();

        @NotNull Feature.Identity<SoundBase> foxSniff();

        @NotNull Feature.Identity<SoundBase> foxSpit();

        @NotNull Feature.Identity<SoundBase> foxTeleport();

        @NotNull Feature.Identity<SoundBase> frogAmbient();

        @NotNull Feature.Identity<SoundBase> frogDeath();

        @NotNull Feature.Identity<SoundBase> frogEat();

        @NotNull Feature.Identity<SoundBase> frogHurt();

        @NotNull Feature.Identity<SoundBase> frogLaySpawn();

        @NotNull Feature.Identity<SoundBase> frogLongJump();

        @NotNull Feature.Identity<SoundBase> frogStep();

        @NotNull Feature.Identity<SoundBase> frogTongue();

        @NotNull Feature.Identity<SoundBase> genericBigFall();

        @NotNull Feature.Identity<SoundBase> genericBurn();

        @NotNull Feature.Identity<SoundBase> genericDeath();

        @NotNull Feature.Identity<SoundBase> genericDrink();

        @NotNull Feature.Identity<SoundBase> genericEat();

        @NotNull Feature.Identity<SoundBase> genericExplode();

        @NotNull Feature.Identity<SoundBase> genericExtinguishFire();

        @NotNull Feature.Identity<SoundBase> genericHurt();

        @NotNull Feature.Identity<SoundBase> genericSmallFall();

        @NotNull Feature.Identity<SoundBase> genericSplash();

        @NotNull Feature.Identity<SoundBase> genericSwim();

        @NotNull Feature.Identity<SoundBase> ghastAmbient();

        @NotNull Feature.Identity<SoundBase> ghastDeath();

        @NotNull Feature.Identity<SoundBase> ghastHurt();

        @NotNull Feature.Identity<SoundBase> ghastScream();

        @NotNull Feature.Identity<SoundBase> ghastShoot();

        @NotNull Feature.Identity<SoundBase> ghastWarn();

        @NotNull Feature.Identity<SoundBase> glowItemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> glowItemFrameBreak();

        @NotNull Feature.Identity<SoundBase> glowItemFramePlace();

        @NotNull Feature.Identity<SoundBase> glowItemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> glowItemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> glowSquidAmbient();

        @NotNull Feature.Identity<SoundBase> glowSquidDeath();

        @NotNull Feature.Identity<SoundBase> glowSquidHurt();

        @NotNull Feature.Identity<SoundBase> glowSquidSquirt();

        @NotNull Feature.Identity<SoundBase> goatAmbient();

        @NotNull Feature.Identity<SoundBase> goatDeath();

        @NotNull Feature.Identity<SoundBase> goatEat();

        @NotNull Feature.Identity<SoundBase> goatHornBreak();

        @NotNull Feature.Identity<SoundBase> goatHurt();

        @NotNull Feature.Identity<SoundBase> goatLongJump();

        @NotNull Feature.Identity<SoundBase> goatMilk();

        @NotNull Feature.Identity<SoundBase> goatPrepareRam();

        @NotNull Feature.Identity<SoundBase> goatRamImpact();

        @NotNull Feature.Identity<SoundBase> goatScreamingAmbient();

        @NotNull Feature.Identity<SoundBase> goatScreamingDeath();

        @NotNull Feature.Identity<SoundBase> goatScreamingEat();

        @NotNull Feature.Identity<SoundBase> goatScreamingHornBreak();

        @NotNull Feature.Identity<SoundBase> goatScreamingHurt();

        @NotNull Feature.Identity<SoundBase> goatScreamingLongJump();

        @NotNull Feature.Identity<SoundBase> goatScreamingMilk();

        @NotNull Feature.Identity<SoundBase> goatScreamingPrepareRam();

        @NotNull Feature.Identity<SoundBase> goatScreamingRamImpact();

        @NotNull Feature.Identity<SoundBase> goatStep();

        @NotNull Feature.Identity<SoundBase> guardianAmbient();

        @NotNull Feature.Identity<SoundBase> guardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> guardianAttack();

        @NotNull Feature.Identity<SoundBase> guardianDeath();

        @NotNull Feature.Identity<SoundBase> guardianDeathLand();

        @NotNull Feature.Identity<SoundBase> guardianFlop();

        @NotNull Feature.Identity<SoundBase> guardianHurt();

        @NotNull Feature.Identity<SoundBase> guardianHurtLand();

        @NotNull Feature.Identity<SoundBase> hoglinAmbient();

        @NotNull Feature.Identity<SoundBase> hoglinAngry();

        @NotNull Feature.Identity<SoundBase> hoglinAttack();

        @NotNull Feature.Identity<SoundBase> hoglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> hoglinDeath();

        @NotNull Feature.Identity<SoundBase> hoglinHurt();

        @NotNull Feature.Identity<SoundBase> hoglinRetreat();

        @NotNull Feature.Identity<SoundBase> hoglinStep();

        @NotNull Feature.Identity<SoundBase> horseAmbient();

        @NotNull Feature.Identity<SoundBase> horseAngry();

        @NotNull Feature.Identity<SoundBase> horseArmor();

        @NotNull Feature.Identity<SoundBase> horseBreathe();

        @NotNull Feature.Identity<SoundBase> horseDeath();

        @NotNull Feature.Identity<SoundBase> horseEat();

        @NotNull Feature.Identity<SoundBase> horseGallop();

        @NotNull Feature.Identity<SoundBase> horseHurt();

        @NotNull Feature.Identity<SoundBase> horseJump();

        @NotNull Feature.Identity<SoundBase> horseLand();

        @NotNull Feature.Identity<SoundBase> horseSaddle();

        @NotNull Feature.Identity<SoundBase> horseStep();

        @NotNull Feature.Identity<SoundBase> horseStepWood();

        @NotNull Feature.Identity<SoundBase> hostileBigFall();

        @NotNull Feature.Identity<SoundBase> hostileDeath();

        @NotNull Feature.Identity<SoundBase> hostileHurt();

        @NotNull Feature.Identity<SoundBase> hostileSmallFall();

        @NotNull Feature.Identity<SoundBase> hostileSplash();

        @NotNull Feature.Identity<SoundBase> hostileSwim();

        @NotNull Feature.Identity<SoundBase> huskAmbient();

        @NotNull Feature.Identity<SoundBase> huskConvertedToZombie();

        @NotNull Feature.Identity<SoundBase> huskDeath();

        @NotNull Feature.Identity<SoundBase> huskHurt();

        @NotNull Feature.Identity<SoundBase> huskStep();

        @NotNull Feature.Identity<SoundBase> illusionerAmbient();

        @NotNull Feature.Identity<SoundBase> illusionerCastSpell();

        @NotNull Feature.Identity<SoundBase> illusionerDeath();

        @NotNull Feature.Identity<SoundBase> illusionerHurt();

        @NotNull Feature.Identity<SoundBase> illusionerMirrorMove();

        @NotNull Feature.Identity<SoundBase> illusionerPrepareBlindness();

        @NotNull Feature.Identity<SoundBase> illusionerPrepareMirror();

        @NotNull Feature.Identity<SoundBase> ironGolemAttack();

        @NotNull Feature.Identity<SoundBase> ironGolemDamage();

        @NotNull Feature.Identity<SoundBase> ironGolemDeath();

        @NotNull Feature.Identity<SoundBase> ironGolemHurt();

        @NotNull Feature.Identity<SoundBase> ironGolemRepair();

        @NotNull Feature.Identity<SoundBase> ironGolemStep();

        @NotNull Feature.Identity<SoundBase> itemBreak();

        @NotNull Feature.Identity<SoundBase> itemPickup();

        @NotNull Feature.Identity<SoundBase> itemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> itemFrameBreak();

        @NotNull Feature.Identity<SoundBase> itemFramePlace();

        @NotNull Feature.Identity<SoundBase> itemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> itemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> leashKnotBreak();

        @NotNull Feature.Identity<SoundBase> leashKnotPlace();

        @NotNull Feature.Identity<SoundBase> lightningBoltImpact();

        @NotNull Feature.Identity<SoundBase> lightningBoltThunder();

        @NotNull Feature.Identity<SoundBase> lingeringPotionThrow();

        @NotNull Feature.Identity<SoundBase> llamaAmbient();

        @NotNull Feature.Identity<SoundBase> llamaAngry();

        @NotNull Feature.Identity<SoundBase> llamaChest();

        @NotNull Feature.Identity<SoundBase> llamaDeath();

        @NotNull Feature.Identity<SoundBase> llamaEat();

        @NotNull Feature.Identity<SoundBase> llamaHurt();

        @NotNull Feature.Identity<SoundBase> llamaSpit();

        @NotNull Feature.Identity<SoundBase> llamaStep();

        @NotNull Feature.Identity<SoundBase> llamaSwag();

        @NotNull Feature.Identity<SoundBase> magmaCubeDeath();

        @NotNull Feature.Identity<SoundBase> magmaCubeDeathSmall();

        @NotNull Feature.Identity<SoundBase> magmaCubeHurt();

        @NotNull Feature.Identity<SoundBase> magmaCubeHurtSmall();

        @NotNull Feature.Identity<SoundBase> magmaCubeJump();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquish();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquishSmall();

        @NotNull Feature.Identity<SoundBase> minecartInside();

        @NotNull Feature.Identity<SoundBase> minecartInsideUnderwater();

        @NotNull Feature.Identity<SoundBase> minecartRiding();

        @NotNull Feature.Identity<SoundBase> mooshroomConvert();

        @NotNull Feature.Identity<SoundBase> mooshroomEat();

        @NotNull Feature.Identity<SoundBase> mooshroomMilk();

        @NotNull Feature.Identity<SoundBase> mooshroomShear();

        @NotNull Feature.Identity<SoundBase> mooshroomSuspiciousMilk();

        @NotNull Feature.Identity<SoundBase> muleAmbient();

        @NotNull Feature.Identity<SoundBase> muleAngry();

        @NotNull Feature.Identity<SoundBase> muleChest();

        @NotNull Feature.Identity<SoundBase> muleDeath();

        @NotNull Feature.Identity<SoundBase> muleEat();

        @NotNull Feature.Identity<SoundBase> muleHurt();

        @NotNull Feature.Identity<SoundBase> muleJump();

        @NotNull Feature.Identity<SoundBase> ocelotAmbient();

        @NotNull Feature.Identity<SoundBase> ocelotDeath();

        @NotNull Feature.Identity<SoundBase> ocelotHurt();

        @NotNull Feature.Identity<SoundBase> paintingBreak();

        @NotNull Feature.Identity<SoundBase> paintingPlace();

        @NotNull Feature.Identity<SoundBase> pandaAggressiveAmbient();

        @NotNull Feature.Identity<SoundBase> pandaAmbient();

        @NotNull Feature.Identity<SoundBase> pandaBite();

        @NotNull Feature.Identity<SoundBase> pandaCantBreed();

        @NotNull Feature.Identity<SoundBase> pandaDeath();

        @NotNull Feature.Identity<SoundBase> pandaEat();

        @NotNull Feature.Identity<SoundBase> pandaHurt();

        @NotNull Feature.Identity<SoundBase> pandaPreSneeze();

        @NotNull Feature.Identity<SoundBase> pandaSneeze();

        @NotNull Feature.Identity<SoundBase> pandaStep();

        @NotNull Feature.Identity<SoundBase> pandaWorriedAmbient();

        @NotNull Feature.Identity<SoundBase> parrotAmbient();

        @NotNull Feature.Identity<SoundBase> parrotDeath();

        @NotNull Feature.Identity<SoundBase> parrotEat();

        @NotNull Feature.Identity<SoundBase> parrotFly();

        @NotNull Feature.Identity<SoundBase> parrotHurt();

        @NotNull Feature.Identity<SoundBase> parrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> parrotImitateBogged();

        @NotNull Feature.Identity<SoundBase> parrotImitateBreeze();

        @NotNull Feature.Identity<SoundBase> parrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> parrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> parrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> parrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> parrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> parrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> parrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateHoglin();

        @NotNull Feature.Identity<SoundBase> parrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> parrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> parrotImitatePiglin();

        @NotNull Feature.Identity<SoundBase> parrotImitatePiglinBrute();

        @NotNull Feature.Identity<SoundBase> parrotImitatePillager();

        @NotNull Feature.Identity<SoundBase> parrotImitateRavager();

        @NotNull Feature.Identity<SoundBase> parrotImitateShulker();

        @NotNull Feature.Identity<SoundBase> parrotImitateSilverfish();

        @NotNull Feature.Identity<SoundBase> parrotImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> parrotImitateSlime();

        @NotNull Feature.Identity<SoundBase> parrotImitateSpider();

        @NotNull Feature.Identity<SoundBase> parrotImitateStray();

        @NotNull Feature.Identity<SoundBase> parrotImitateVex();

        @NotNull Feature.Identity<SoundBase> parrotImitateVindicator();

        @NotNull Feature.Identity<SoundBase> parrotImitateWarden();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitch();

        @NotNull Feature.Identity<SoundBase> parrotImitateWither();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> parrotImitateZoglin();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombie();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombieVillager();

        @NotNull Feature.Identity<SoundBase> parrotStep();

        @NotNull Feature.Identity<SoundBase> phantomAmbient();

        @NotNull Feature.Identity<SoundBase> phantomBite();

        @NotNull Feature.Identity<SoundBase> phantomDeath();

        @NotNull Feature.Identity<SoundBase> phantomFlap();

        @NotNull Feature.Identity<SoundBase> phantomHurt();

        @NotNull Feature.Identity<SoundBase> phantomSwoop();

        @NotNull Feature.Identity<SoundBase> pigAmbient();

        @NotNull Feature.Identity<SoundBase> pigDeath();

        @NotNull Feature.Identity<SoundBase> pigHurt();

        @NotNull Feature.Identity<SoundBase> pigSaddle();

        @NotNull Feature.Identity<SoundBase> pigStep();

        @NotNull Feature.Identity<SoundBase> piglinAdmiringItem();

        @NotNull Feature.Identity<SoundBase> piglinAmbient();

        @NotNull Feature.Identity<SoundBase> piglinAngry();

        @NotNull Feature.Identity<SoundBase> piglinCelebrate();

        @NotNull Feature.Identity<SoundBase> piglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> piglinDeath();

        @NotNull Feature.Identity<SoundBase> piglinHurt();

        @NotNull Feature.Identity<SoundBase> piglinJealous();

        @NotNull Feature.Identity<SoundBase> piglinRetreat();

        @NotNull Feature.Identity<SoundBase> piglinStep();

        @NotNull Feature.Identity<SoundBase> piglinBruteAmbient();

        @NotNull Feature.Identity<SoundBase> piglinBruteAngry();

        @NotNull Feature.Identity<SoundBase> piglinBruteConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> piglinBruteDeath();

        @NotNull Feature.Identity<SoundBase> piglinBruteHurt();

        @NotNull Feature.Identity<SoundBase> piglinBruteStep();

        @NotNull Feature.Identity<SoundBase> pillagerAmbient();

        @NotNull Feature.Identity<SoundBase> pillagerCelebrate();

        @NotNull Feature.Identity<SoundBase> pillagerDeath();

        @NotNull Feature.Identity<SoundBase> pillagerHurt();

        @NotNull Feature.Identity<SoundBase> playerAttackCrit();

        @NotNull Feature.Identity<SoundBase> playerAttackKnockback();

        @NotNull Feature.Identity<SoundBase> playerAttackNodamage();

        @NotNull Feature.Identity<SoundBase> playerAttackStrong();

        @NotNull Feature.Identity<SoundBase> playerAttackSweep();

        @NotNull Feature.Identity<SoundBase> playerAttackWeak();

        @NotNull Feature.Identity<SoundBase> playerBigFall();

        @NotNull Feature.Identity<SoundBase> playerBreath();

        @NotNull Feature.Identity<SoundBase> playerBurp();

        @NotNull Feature.Identity<SoundBase> playerDeath();

        @NotNull Feature.Identity<SoundBase> playerHurt();

        @NotNull Feature.Identity<SoundBase> playerHurtDrown();

        @NotNull Feature.Identity<SoundBase> playerHurtFreeze();

        @NotNull Feature.Identity<SoundBase> playerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> playerHurtSweetBerryBush();

        @NotNull Feature.Identity<SoundBase> playerLevelup();

        @NotNull Feature.Identity<SoundBase> playerSmallFall();

        @NotNull Feature.Identity<SoundBase> playerSplash();

        @NotNull Feature.Identity<SoundBase> playerSplashHighSpeed();

        @NotNull Feature.Identity<SoundBase> playerSwim();

        @NotNull Feature.Identity<SoundBase> playerTeleport();

        @NotNull Feature.Identity<SoundBase> polarBearAmbient();

        @NotNull Feature.Identity<SoundBase> polarBearAmbientBaby();

        @NotNull Feature.Identity<SoundBase> polarBearDeath();

        @NotNull Feature.Identity<SoundBase> polarBearHurt();

        @NotNull Feature.Identity<SoundBase> polarBearStep();

        @NotNull Feature.Identity<SoundBase> polarBearWarning();

        @NotNull Feature.Identity<SoundBase> pufferFishAmbient();

        @NotNull Feature.Identity<SoundBase> pufferFishBlowOut();

        @NotNull Feature.Identity<SoundBase> pufferFishBlowUp();

        @NotNull Feature.Identity<SoundBase> pufferFishDeath();

        @NotNull Feature.Identity<SoundBase> pufferFishFlop();

        @NotNull Feature.Identity<SoundBase> pufferFishHurt();

        @NotNull Feature.Identity<SoundBase> pufferFishSting();

        @NotNull Feature.Identity<SoundBase> rabbitAmbient();

        @NotNull Feature.Identity<SoundBase> rabbitAttack();

        @NotNull Feature.Identity<SoundBase> rabbitDeath();

        @NotNull Feature.Identity<SoundBase> rabbitHurt();

        @NotNull Feature.Identity<SoundBase> rabbitJump();

        @NotNull Feature.Identity<SoundBase> ravagerAmbient();

        @NotNull Feature.Identity<SoundBase> ravagerAttack();

        @NotNull Feature.Identity<SoundBase> ravagerCelebrate();

        @NotNull Feature.Identity<SoundBase> ravagerDeath();

        @NotNull Feature.Identity<SoundBase> ravagerHurt();

        @NotNull Feature.Identity<SoundBase> ravagerRoar();

        @NotNull Feature.Identity<SoundBase> ravagerStep();

        @NotNull Feature.Identity<SoundBase> ravagerStunned();

        @NotNull Feature.Identity<SoundBase> salmonAmbient();

        @NotNull Feature.Identity<SoundBase> salmonDeath();

        @NotNull Feature.Identity<SoundBase> salmonFlop();

        @NotNull Feature.Identity<SoundBase> salmonHurt();

        @NotNull Feature.Identity<SoundBase> sheepAmbient();

        @NotNull Feature.Identity<SoundBase> sheepDeath();

        @NotNull Feature.Identity<SoundBase> sheepHurt();

        @NotNull Feature.Identity<SoundBase> sheepShear();

        @NotNull Feature.Identity<SoundBase> sheepStep();

        @NotNull Feature.Identity<SoundBase> shulkerAmbient();

        @NotNull Feature.Identity<SoundBase> shulkerClose();

        @NotNull Feature.Identity<SoundBase> shulkerDeath();

        @NotNull Feature.Identity<SoundBase> shulkerHurt();

        @NotNull Feature.Identity<SoundBase> shulkerHurtClosed();

        @NotNull Feature.Identity<SoundBase> shulkerOpen();

        @NotNull Feature.Identity<SoundBase> shulkerShoot();

        @NotNull Feature.Identity<SoundBase> shulkerTeleport();

        @NotNull Feature.Identity<SoundBase> shulkerBulletHit();

        @NotNull Feature.Identity<SoundBase> shulkerBulletHurt();

        @NotNull Feature.Identity<SoundBase> silverfishAmbient();

        @NotNull Feature.Identity<SoundBase> silverfishDeath();

        @NotNull Feature.Identity<SoundBase> silverfishHurt();

        @NotNull Feature.Identity<SoundBase> silverfishStep();

        @NotNull Feature.Identity<SoundBase> skeletonAmbient();

        @NotNull Feature.Identity<SoundBase> skeletonConvertedToStray();

        @NotNull Feature.Identity<SoundBase> skeletonDeath();

        @NotNull Feature.Identity<SoundBase> skeletonHurt();

        @NotNull Feature.Identity<SoundBase> skeletonShoot();

        @NotNull Feature.Identity<SoundBase> skeletonStep();

        @NotNull Feature.Identity<SoundBase> skeletonHorseAmbient();

        @NotNull Feature.Identity<SoundBase> skeletonHorseAmbientWater();

        @NotNull Feature.Identity<SoundBase> skeletonHorseDeath();

        @NotNull Feature.Identity<SoundBase> skeletonHorseGallopWater();

        @NotNull Feature.Identity<SoundBase> skeletonHorseHurt();

        @NotNull Feature.Identity<SoundBase> skeletonHorseJumpWater();

        @NotNull Feature.Identity<SoundBase> skeletonHorseStepWater();

        @NotNull Feature.Identity<SoundBase> skeletonHorseSwim();

        @NotNull Feature.Identity<SoundBase> slimeAttack();

        @NotNull Feature.Identity<SoundBase> slimeDeath();

        @NotNull Feature.Identity<SoundBase> slimeDeathSmall();

        @NotNull Feature.Identity<SoundBase> slimeHurt();

        @NotNull Feature.Identity<SoundBase> slimeHurtSmall();

        @NotNull Feature.Identity<SoundBase> slimeJump();

        @NotNull Feature.Identity<SoundBase> slimeJumpSmall();

        @NotNull Feature.Identity<SoundBase> slimeSquish();

        @NotNull Feature.Identity<SoundBase> slimeSquishSmall();

        @NotNull Feature.Identity<SoundBase> snifferDeath();

        @NotNull Feature.Identity<SoundBase> snifferDigging();

        @NotNull Feature.Identity<SoundBase> snifferDiggingStop();

        @NotNull Feature.Identity<SoundBase> snifferDropSeed();

        @NotNull Feature.Identity<SoundBase> snifferEat();

        @NotNull Feature.Identity<SoundBase> snifferHappy();

        @NotNull Feature.Identity<SoundBase> snifferHurt();

        @NotNull Feature.Identity<SoundBase> snifferIdle();

        @NotNull Feature.Identity<SoundBase> snifferScenting();

        @NotNull Feature.Identity<SoundBase> snifferSearching();

        @NotNull Feature.Identity<SoundBase> snifferSniffing();

        @NotNull Feature.Identity<SoundBase> snifferStep();

        @NotNull Feature.Identity<SoundBase> snowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> snowGolemDeath();

        @NotNull Feature.Identity<SoundBase> snowGolemHurt();

        @NotNull Feature.Identity<SoundBase> snowGolemShear();

        @NotNull Feature.Identity<SoundBase> snowGolemShoot();

        @NotNull Feature.Identity<SoundBase> snowballThrow();

        @NotNull Feature.Identity<SoundBase> spiderAmbient();

        @NotNull Feature.Identity<SoundBase> spiderDeath();

        @NotNull Feature.Identity<SoundBase> spiderHurt();

        @NotNull Feature.Identity<SoundBase> spiderStep();

        @NotNull Feature.Identity<SoundBase> splashPotionBreak();

        @NotNull Feature.Identity<SoundBase> splashPotionThrow();

        @NotNull Feature.Identity<SoundBase> squidAmbient();

        @NotNull Feature.Identity<SoundBase> squidDeath();

        @NotNull Feature.Identity<SoundBase> squidHurt();

        @NotNull Feature.Identity<SoundBase> squidSquirt();

        @NotNull Feature.Identity<SoundBase> strayAmbient();

        @NotNull Feature.Identity<SoundBase> strayDeath();

        @NotNull Feature.Identity<SoundBase> strayHurt();

        @NotNull Feature.Identity<SoundBase> strayStep();

        @NotNull Feature.Identity<SoundBase> striderAmbient();

        @NotNull Feature.Identity<SoundBase> striderDeath();

        @NotNull Feature.Identity<SoundBase> striderEat();

        @NotNull Feature.Identity<SoundBase> striderHappy();

        @NotNull Feature.Identity<SoundBase> striderHurt();

        @NotNull Feature.Identity<SoundBase> striderRetreat();

        @NotNull Feature.Identity<SoundBase> striderSaddle();

        @NotNull Feature.Identity<SoundBase> striderStep();

        @NotNull Feature.Identity<SoundBase> striderStepLava();

        @NotNull Feature.Identity<SoundBase> tadpoleDeath();

        @NotNull Feature.Identity<SoundBase> tadpoleFlop();

        @NotNull Feature.Identity<SoundBase> tadpoleGrowUp();

        @NotNull Feature.Identity<SoundBase> tadpoleHurt();

        @NotNull Feature.Identity<SoundBase> tntPrimed();

        @NotNull Feature.Identity<SoundBase> tropicalFishAmbient();

        @NotNull Feature.Identity<SoundBase> tropicalFishDeath();

        @NotNull Feature.Identity<SoundBase> tropicalFishFlop();

        @NotNull Feature.Identity<SoundBase> tropicalFishHurt();

        @NotNull Feature.Identity<SoundBase> turtleAmbientLand();

        @NotNull Feature.Identity<SoundBase> turtleDeath();

        @NotNull Feature.Identity<SoundBase> turtleDeathBaby();

        @NotNull Feature.Identity<SoundBase> turtleEggBreak();

        @NotNull Feature.Identity<SoundBase> turtleEggCrack();

        @NotNull Feature.Identity<SoundBase> turtleEggHatch();

        @NotNull Feature.Identity<SoundBase> turtleHurt();

        @NotNull Feature.Identity<SoundBase> turtleHurtBaby();

        @NotNull Feature.Identity<SoundBase> turtleLayEgg();

        @NotNull Feature.Identity<SoundBase> turtleShamble();

        @NotNull Feature.Identity<SoundBase> turtleShambleBaby();

        @NotNull Feature.Identity<SoundBase> turtleSwim();

        @NotNull Feature.Identity<SoundBase> vexAmbient();

        @NotNull Feature.Identity<SoundBase> vexCharge();

        @NotNull Feature.Identity<SoundBase> vexDeath();

        @NotNull Feature.Identity<SoundBase> vexHurt();

        @NotNull Feature.Identity<SoundBase> villagerAmbient();

        @NotNull Feature.Identity<SoundBase> villagerCelebrate();

        @NotNull Feature.Identity<SoundBase> villagerDeath();

        @NotNull Feature.Identity<SoundBase> villagerHurt();

        @NotNull Feature.Identity<SoundBase> villagerNo();

        @NotNull Feature.Identity<SoundBase> villagerTrade();

        @NotNull Feature.Identity<SoundBase> villagerWorkArmorer();

        @NotNull Feature.Identity<SoundBase> villagerWorkButcher();

        @NotNull Feature.Identity<SoundBase> villagerWorkCartographer();

        @NotNull Feature.Identity<SoundBase> villagerWorkCleric();

        @NotNull Feature.Identity<SoundBase> villagerWorkFarmer();

        @NotNull Feature.Identity<SoundBase> villagerWorkFisherman();

        @NotNull Feature.Identity<SoundBase> villagerWorkFletcher();

        @NotNull Feature.Identity<SoundBase> villagerWorkLeatherworker();

        @NotNull Feature.Identity<SoundBase> villagerWorkLibrarian();

        @NotNull Feature.Identity<SoundBase> villagerWorkMason();

        @NotNull Feature.Identity<SoundBase> villagerWorkShepherd();

        @NotNull Feature.Identity<SoundBase> villagerWorkToolsmith();

        @NotNull Feature.Identity<SoundBase> villagerWorkWeaponsmith();

        @NotNull Feature.Identity<SoundBase> villagerYes();

        @NotNull Feature.Identity<SoundBase> vindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> vindicatorCelebrate();

        @NotNull Feature.Identity<SoundBase> vindicatorDeath();

        @NotNull Feature.Identity<SoundBase> vindicatorHurt();

        @NotNull Feature.Identity<SoundBase> wanderingTraderAmbient();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDeath();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDisappeared();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkMilk();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkPotion();

        @NotNull Feature.Identity<SoundBase> wanderingTraderHurt();

        @NotNull Feature.Identity<SoundBase> wanderingTraderNo();

        @NotNull Feature.Identity<SoundBase> wanderingTraderReappeared();

        @NotNull Feature.Identity<SoundBase> wanderingTraderTrade();

        @NotNull Feature.Identity<SoundBase> wanderingTraderYes();

        @NotNull Feature.Identity<SoundBase> wardenAgitated();

        @NotNull Feature.Identity<SoundBase> wardenAmbient();

        @NotNull Feature.Identity<SoundBase> wardenAngry();

        @NotNull Feature.Identity<SoundBase> wardenAttackImpact();

        @NotNull Feature.Identity<SoundBase> wardenDeath();

        @NotNull Feature.Identity<SoundBase> wardenDig();

        @NotNull Feature.Identity<SoundBase> wardenEmerge();

        @NotNull Feature.Identity<SoundBase> wardenHeartbeat();

        @NotNull Feature.Identity<SoundBase> wardenHurt();

        @NotNull Feature.Identity<SoundBase> wardenListening();

        @NotNull Feature.Identity<SoundBase> wardenListeningAngry();

        @NotNull Feature.Identity<SoundBase> wardenNearbyClose();

        @NotNull Feature.Identity<SoundBase> wardenNearbyCloser();

        @NotNull Feature.Identity<SoundBase> wardenNearbyClosest();

        @NotNull Feature.Identity<SoundBase> wardenRoar();

        @NotNull Feature.Identity<SoundBase> wardenSniff();

        @NotNull Feature.Identity<SoundBase> wardenSonicBoom();

        @NotNull Feature.Identity<SoundBase> wardenSonicCharge();

        @NotNull Feature.Identity<SoundBase> wardenStep();

        @NotNull Feature.Identity<SoundBase> wardenTendrilClicks();

        @NotNull Feature.Identity<SoundBase> windChargeThrow();

        @NotNull Feature.Identity<SoundBase> windChargeWindBurst();

        @NotNull Feature.Identity<SoundBase> witchAmbient();

        @NotNull Feature.Identity<SoundBase> witchCelebrate();

        @NotNull Feature.Identity<SoundBase> witchDeath();

        @NotNull Feature.Identity<SoundBase> witchDrink();

        @NotNull Feature.Identity<SoundBase> witchHurt();

        @NotNull Feature.Identity<SoundBase> witchThrow();

        @NotNull Feature.Identity<SoundBase> witherAmbient();

        @NotNull Feature.Identity<SoundBase> witherBreakBlock();

        @NotNull Feature.Identity<SoundBase> witherDeath();

        @NotNull Feature.Identity<SoundBase> witherHurt();

        @NotNull Feature.Identity<SoundBase> witherShoot();

        @NotNull Feature.Identity<SoundBase> witherSpawn();

        @NotNull Feature.Identity<SoundBase> witherSkeletonAmbient();

        @NotNull Feature.Identity<SoundBase> witherSkeletonDeath();

        @NotNull Feature.Identity<SoundBase> witherSkeletonHurt();

        @NotNull Feature.Identity<SoundBase> witherSkeletonStep();

        @NotNull Feature.Identity<SoundBase> wolfAmbient();

        @NotNull Feature.Identity<SoundBase> wolfDeath();

        @NotNull Feature.Identity<SoundBase> wolfGrowl();

        @NotNull Feature.Identity<SoundBase> wolfHowl();

        @NotNull Feature.Identity<SoundBase> wolfHurt();

        @NotNull Feature.Identity<SoundBase> wolfPant();

        @NotNull Feature.Identity<SoundBase> wolfShake();

        @NotNull Feature.Identity<SoundBase> wolfStep();

        @NotNull Feature.Identity<SoundBase> wolfWhine();

        @NotNull Feature.Identity<SoundBase> zoglinAmbient();

        @NotNull Feature.Identity<SoundBase> zoglinAngry();

        @NotNull Feature.Identity<SoundBase> zoglinAttack();

        @NotNull Feature.Identity<SoundBase> zoglinDeath();

        @NotNull Feature.Identity<SoundBase> zoglinHurt();

        @NotNull Feature.Identity<SoundBase> zoglinStep();

        @NotNull Feature.Identity<SoundBase> zombieAmbient();

        @NotNull Feature.Identity<SoundBase> zombieAttackIronDoor();

        @NotNull Feature.Identity<SoundBase> zombieAttackWoodenDoor();

        @NotNull Feature.Identity<SoundBase> zombieBreakWoodenDoor();

        @NotNull Feature.Identity<SoundBase> zombieConvertedToDrowned();

        @NotNull Feature.Identity<SoundBase> zombieDeath();

        @NotNull Feature.Identity<SoundBase> zombieDestroyEgg();

        @NotNull Feature.Identity<SoundBase> zombieHurt();

        @NotNull Feature.Identity<SoundBase> zombieInfect();

        @NotNull Feature.Identity<SoundBase> zombieStep();

        @NotNull Feature.Identity<SoundBase> zombieHorseAmbient();

        @NotNull Feature.Identity<SoundBase> zombieHorseDeath();

        @NotNull Feature.Identity<SoundBase> zombieHorseHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> zombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> zombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> zombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> zombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerStep();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinHurt();

    }

    @ApiStatus.NonExtendable
    interface SoundsEvent extends Minecraft1140Platform.SoundsEvent {

        @NotNull Feature.Identity<SoundBase> mobEffectBadOmen();

        @NotNull Feature.Identity<SoundBase> mobEffectRaidOmen();

        @NotNull Feature.Identity<SoundBase> mobEffectTrialOmen();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft1200Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipWolf();

        @NotNull Feature.Identity<SoundBase> armorUnequipWolf();

        @NotNull Feature.Identity<SoundBase> maceSmashAir();

        @NotNull Feature.Identity<SoundBase> maceSmashGround();

        @NotNull Feature.Identity<SoundBase> maceSmashGroundHeavy();

        @NotNull Feature.Identity<SoundBase> ominousBottleDispose();

        @NotNull Feature.Identity<SoundBase> wolfArmorBreak();

        @NotNull Feature.Identity<SoundBase> wolfArmorCrack();

        @NotNull Feature.Identity<SoundBase> wolfArmorDamage();

        @NotNull Feature.Identity<SoundBase> wolfArmorRepair();

    }

    @ApiStatus.NonExtendable
    interface Particles {

        @NotNull Feature.Identity<ParticleBase> angryVillager();

        @NotNull Feature.Identity<ParticleBase> ash();

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> blockMarker();

        @NotNull Feature.Identity<ParticleBase> bubble();

        @NotNull Feature.Identity<ParticleBase> bubbleColumnUp();

        @NotNull Feature.Identity<ParticleBase> bubblePop();

        @NotNull Feature.Identity<ParticleBase> campfireCosySmoke();

        @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke();

        @NotNull Feature.Identity<ParticleBase> cherryLeaves();

        @NotNull Feature.Identity<ParticleBase> cloud();

        @NotNull Feature.Identity<ParticleBase> composter();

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

        @NotNull Feature.Identity<ParticleBase> firework();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> flame();

        @NotNull Feature.Identity<ParticleBase> flash();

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

        @NotNull Feature.Identity<ParticleBase> itemSnowball();

        @NotNull Feature.Identity<ParticleBase> landingHoney();

        @NotNull Feature.Identity<ParticleBase> landingLava();

        @NotNull Feature.Identity<ParticleBase> landingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> largeSmoke();

        @NotNull Feature.Identity<ParticleBase> lava();

        @NotNull Feature.Identity<ParticleBase> mycelium();

        @NotNull Feature.Identity<ParticleBase> nautilus();

        @NotNull Feature.Identity<ParticleBase> note();

        @NotNull Feature.Identity<ParticleBase> ominousSpawning();

        @NotNull Feature.Identity<ParticleBase> poof();

        @NotNull Feature.Identity<ParticleBase> portal();

        @NotNull Feature.Identity<ParticleBase> raidOmen();

        @NotNull Feature.Identity<ParticleBase> rain();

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

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

        @NotNull Feature.Identity<ParticleBase> totemOfUndying();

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

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1203Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> heavyCore();

        @NotNull Feature.Identity<LootBase> vault();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft1203Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> trialChambersRewardCommon();

        @NotNull Feature.Identity<LootBase> trialChambersRewardOminous();

        @NotNull Feature.Identity<LootBase> trialChambersRewardOminousCommon();

        @NotNull Feature.Identity<LootBase> trialChambersRewardOminousRare();

        @NotNull Feature.Identity<LootBase> trialChambersRewardOminousUnique();

        @NotNull Feature.Identity<LootBase> trialChambersRewardRare();

        @NotNull Feature.Identity<LootBase> trialChambersRewardUnique();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1203Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> armadillo();

        @NotNull Feature.Identity<LootBase> bogged();

    }

    @ApiStatus.NonExtendable
    interface LootsEquipment {

        @NotNull Feature.Identity<LootBase> trialChamber();

        @NotNull Feature.Identity<LootBase> trialChamberMelee();

        @NotNull Feature.Identity<LootBase> trialChamberRanged();

    }

    @ApiStatus.NonExtendable
    interface LootsGameplay extends Minecraft1200Platform.LootsGameplay {

        @NotNull Feature.Identity<LootBase> pandaSneeze();

    }

    @ApiStatus.NonExtendable
    interface LootsShearing {

        @NotNull Feature.Identity<LootBase> bogged();

    }

    @ApiStatus.NonExtendable
    interface LootsSpawner extends Minecraft1203Platform.LootsSpawner {

        @NotNull Feature.Identity<LootBase> ominousTrialChamberConsumables();

        @NotNull Feature.Identity<LootBase> ominousTrialChamberKey();

        @NotNull Feature.Identity<LootBase> trialChamberItemsToDropWhenOminous();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1203Platform.Commands {

        @NotNull Feature.Identity<CommandBase> transfer();

    }

    @ApiStatus.NonExtendable
    interface Data {

        @NotNull Feature.Identity<DataBase<?>> attributeModifiers();

        @NotNull Feature.Identity<DataBase<?>> bannerPatterns();

        @NotNull Feature.Identity<DataBase<?>> baseColor();

        @NotNull Feature.Identity<DataBase<?>> bees();

        @NotNull Feature.Identity<DataBase<?>> blockEntityData();

        @NotNull Feature.Identity<DataBase<?>> blockState();

        @NotNull Feature.Identity<DataBase<?>> bucketEntityData();

        @NotNull Feature.Identity<DataBase<?>> bundleContents();

        @NotNull Feature.Identity<DataBase<?>> canBreak();

        @NotNull Feature.Identity<DataBase<?>> canPlaceOn();

        @NotNull Feature.Identity<DataBase<?>> chargedProjectiles();

        @NotNull Feature.Identity<DataBase<?>> container();

        @NotNull Feature.Identity<DataBase<?>> containerLoot();

        @NotNull Feature.Identity<DataBase<?>> creativeSlotLock();

        @NotNull Feature.Identity<DataBase<?>> customData();

        @NotNull Feature.Identity<DataBase<?>> customModelData();

        @NotNull Feature.Identity<DataBase<?>> customName();

        @NotNull Feature.Identity<DataBase<?>> damage();

        @NotNull Feature.Identity<DataBase<?>> debugStickState();

        @NotNull Feature.Identity<DataBase<?>> dyedColor();

        @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride();

        @NotNull Feature.Identity<DataBase<?>> enchantments();

        @NotNull Feature.Identity<DataBase<?>> entityData();

        @NotNull Feature.Identity<DataBase<?>> fireResistant();

        @NotNull Feature.Identity<DataBase<?>> fireworkExplosion();

        @NotNull Feature.Identity<DataBase<?>> fireworks();

        @NotNull Feature.Identity<DataBase<?>> food();

        @NotNull Feature.Identity<DataBase<?>> hideAdditionalTooltip();

        @NotNull Feature.Identity<DataBase<?>> hideTooltip();

        @NotNull Feature.Identity<DataBase<?>> instrument();

        @NotNull Feature.Identity<DataBase<?>> intangibleProjectile();

        @NotNull Feature.Identity<DataBase<?>> itemName();

        @NotNull Feature.Identity<DataBase<?>> lock();

        @NotNull Feature.Identity<DataBase<?>> lodestoneTracker();

        @NotNull Feature.Identity<DataBase<?>> lore();

        @NotNull Feature.Identity<DataBase<?>> mapColor();

        @NotNull Feature.Identity<DataBase<?>> mapDecorations();

        @NotNull Feature.Identity<DataBase<?>> mapId();

        @NotNull Feature.Identity<DataBase<?>> mapPostProcessing();

        @NotNull Feature.Identity<DataBase<?>> maxDamage();

        @NotNull Feature.Identity<DataBase<?>> maxStackSize();

        @NotNull Feature.Identity<DataBase<?>> noteBlockSound();

        @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier();

        @NotNull Feature.Identity<DataBase<?>> potDecorations();

        @NotNull Feature.Identity<DataBase<?>> potionContents();

        @NotNull Feature.Identity<DataBase<?>> profile();

        @NotNull Feature.Identity<DataBase<?>> rarity();

        @NotNull Feature.Identity<DataBase<?>> recipes();

        @NotNull Feature.Identity<DataBase<?>> repairCost();

        @NotNull Feature.Identity<DataBase<?>> storedEnchantments();

        @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects();

        @NotNull Feature.Identity<DataBase<?>> tool();

        @NotNull Feature.Identity<DataBase<?>> trim();

        @NotNull Feature.Identity<DataBase<?>> unbreakable();

        @NotNull Feature.Identity<DataBase<?>> writableBookContent();

        @NotNull Feature.Identity<DataBase<?>> writtenBookContent();

    }

    @ApiStatus.NonExtendable
    interface Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericArmor();

        @NotNull Feature.Identity<DataBase<Double>> genericArmorToughness();

        @NotNull Feature.Identity<DataBase<Double>> genericAttackDamage();

        @NotNull Feature.Identity<DataBase<Double>> genericAttackKnockback();

        @NotNull Feature.Identity<DataBase<Double>> genericAttackSpeed();

        @NotNull Feature.Identity<DataBase<Double>> genericFallDamageMultiplier();

        @NotNull Feature.Identity<DataBase<Double>> genericFlyingSpeed();

        @NotNull Feature.Identity<DataBase<Double>> genericFollowRange();

        @NotNull Feature.Identity<DataBase<Double>> genericGravity();

        @NotNull Feature.Identity<DataBase<Double>> genericJumpStrength();

        @NotNull Feature.Identity<DataBase<Double>> genericKnockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> genericLuck();

        @NotNull Feature.Identity<DataBase<Double>> genericMaxAbsorption();

        @NotNull Feature.Identity<DataBase<Double>> genericMaxHealth();

        @NotNull Feature.Identity<DataBase<Double>> genericMovementSpeed();

        @NotNull Feature.Identity<DataBase<Double>> genericSafeFallDistance();

        @NotNull Feature.Identity<DataBase<Double>> genericScale();

        @NotNull Feature.Identity<DataBase<Double>> genericStepHeight();

        @NotNull Feature.Identity<DataBase<Double>> playerBlockBreakSpeed();

        @NotNull Feature.Identity<DataBase<Double>> playerBlockInteractionRange();

        @NotNull Feature.Identity<DataBase<Double>> playerEntityInteractionRange();

        @NotNull Feature.Identity<DataBase<Double>> zombieSpawnReinforcements();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1203Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> heavyCoreWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerOminous();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultOminous();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vaultVaultState();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionColorLightmap();

        @Nullable Resource<Shader> positionColorTex();

        @Nullable Resource<Shader> positionColorTexLightmap();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeArmorCutoutNoCull();

        @Nullable Resource<Shader> rendertypeArmorEntityGlint();

        @Nullable Resource<Shader> rendertypeArmorGlint();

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

        @Nullable Resource<Shader> rendertypeGlintDirect();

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
    interface ImagesBlock extends Minecraft1203Platform.ImagesBlock {

        @Nullable Resource<Image> heavyCore();

        @Nullable Resource<Image> trialSpawnerSideActiveOminous();

        @Nullable Resource<Image> trialSpawnerSideInactiveOminous();

        @Nullable Resource<Image> trialSpawnerTopActiveOminous();

        @Nullable Resource<Image> trialSpawnerTopEjectingRewardOminous();

        @Nullable Resource<Image> trialSpawnerTopInactiveOminous();

        @Nullable Resource<Image> vaultBottom();

        @Nullable Resource<Image> vaultBottomOminous();

        @Nullable Resource<Image> vaultFrontEjecting();

        @Nullable Resource<Image> vaultFrontEjectingOminous();

        @Nullable Resource<Image> vaultFrontOff();

        @Nullable Resource<Image> vaultFrontOffOminous();

        @Nullable Resource<Image> vaultFrontOn();

        @Nullable Resource<Image> vaultFrontOnOminous();

        @Nullable Resource<Image> vaultSideOff();

        @Nullable Resource<Image> vaultSideOffOminous();

        @Nullable Resource<Image> vaultSideOn();

        @Nullable Resource<Image> vaultSideOnOminous();

        @Nullable Resource<Image> vaultTop();

        @Nullable Resource<Image> vaultTopEjecting();

        @Nullable Resource<Image> vaultTopEjectingOminous();

        @Nullable Resource<Image> vaultTopOminous();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1203Platform.ImagesEntity {

        @Nullable Resource<Image> armadillo();

        @Nullable Resource<Image> bannerFlow();

        @Nullable Resource<Image> bannerGuster();

        @Nullable Resource<Image> breezeBreezeEyes();

        @Nullable Resource<Image> decoratedPotFlowPotteryPattern();

        @Nullable Resource<Image> decoratedPotGusterPotteryPattern();

        @Nullable Resource<Image> decoratedPotScrapePotteryPattern();

        @Nullable Resource<Image> shieldFlow();

        @Nullable Resource<Image> shieldGuster();

        @Nullable Resource<Image> skeletonBogged();

        @Nullable Resource<Image> skeletonBoggedOverlay();

        @Nullable Resource<Image> wolfWolfArmor();

        @Nullable Resource<Image> wolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> wolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> wolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> wolfWolfArmorOverlay();

        @Nullable Resource<Image> wolfWolfAshen();

        @Nullable Resource<Image> wolfWolfAshenAngry();

        @Nullable Resource<Image> wolfWolfAshenTame();

        @Nullable Resource<Image> wolfWolfBlack();

        @Nullable Resource<Image> wolfWolfBlackAngry();

        @Nullable Resource<Image> wolfWolfBlackTame();

        @Nullable Resource<Image> wolfWolfChestnut();

        @Nullable Resource<Image> wolfWolfChestnutAngry();

        @Nullable Resource<Image> wolfWolfChestnutTame();

        @Nullable Resource<Image> wolfWolfRusty();

        @Nullable Resource<Image> wolfWolfRustyAngry();

        @Nullable Resource<Image> wolfWolfRustyTame();

        @Nullable Resource<Image> wolfWolfSnowy();

        @Nullable Resource<Image> wolfWolfSnowyAngry();

        @Nullable Resource<Image> wolfWolfSnowyTame();

        @Nullable Resource<Image> wolfWolfSpotted();

        @Nullable Resource<Image> wolfWolfSpottedAngry();

        @Nullable Resource<Image> wolfWolfSpottedTame();

        @Nullable Resource<Image> wolfWolfStriped();

        @Nullable Resource<Image> wolfWolfStripedAngry();

        @Nullable Resource<Image> wolfWolfStripedTame();

        @Nullable Resource<Image> wolfWolfWoods();

        @Nullable Resource<Image> wolfWolfWoodsAngry();

        @Nullable Resource<Image> wolfWolfWoodsTame();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> advancementsBackgroundsAdventure();

        @Nullable Resource<Image> advancementsBackgroundsEnd();

        @Nullable Resource<Image> advancementsBackgroundsHusbandry();

        @Nullable Resource<Image> advancementsBackgroundsNether();

        @Nullable Resource<Image> advancementsBackgroundsStone();

        @Nullable Resource<Image> advancementsWindow();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> containerAnvil();

        @Nullable Resource<Image> containerBeacon();

        @Nullable Resource<Image> containerBlastFurnace();

        @Nullable Resource<Image> containerBrewingStand();

        @Nullable Resource<Image> containerCartographyTable();

        @Nullable Resource<Image> containerCrafter();

        @Nullable Resource<Image> containerCraftingTable();

        @Nullable Resource<Image> containerCreativeInventoryTabInventory();

        @Nullable Resource<Image> containerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> containerCreativeInventoryTabItems();

        @Nullable Resource<Image> containerDispenser();

        @Nullable Resource<Image> containerEnchantingTable();

        @Nullable Resource<Image> containerFurnace();

        @Nullable Resource<Image> containerGamemodeSwitcher();

        @Nullable Resource<Image> containerGeneric54();

        @Nullable Resource<Image> containerGrindstone();

        @Nullable Resource<Image> containerHopper();

        @Nullable Resource<Image> containerHorse();

        @Nullable Resource<Image> containerInventory();

        @Nullable Resource<Image> containerLoom();

        @Nullable Resource<Image> containerShulkerBox();

        @Nullable Resource<Image> containerSmithing();

        @Nullable Resource<Image> containerSmoker();

        @Nullable Resource<Image> containerStonecutter();

        @Nullable Resource<Image> containerVillager();

        @Nullable Resource<Image> demoBackground();

        @Nullable Resource<Image> footerSeparator();

        @Nullable Resource<Image> hangingSignsAcacia();

        @Nullable Resource<Image> hangingSignsBamboo();

        @Nullable Resource<Image> hangingSignsBirch();

        @Nullable Resource<Image> hangingSignsCherry();

        @Nullable Resource<Image> hangingSignsCrimson();

        @Nullable Resource<Image> hangingSignsDarkOak();

        @Nullable Resource<Image> hangingSignsJungle();

        @Nullable Resource<Image> hangingSignsMangrove();

        @Nullable Resource<Image> hangingSignsOak();

        @Nullable Resource<Image> hangingSignsSpruce();

        @Nullable Resource<Image> hangingSignsWarped();

        @Nullable Resource<Image> headerSeparator();

        @Nullable Resource<Image> inworldFooterSeparator();

        @Nullable Resource<Image> inworldHeaderSeparator();

        @Nullable Resource<Image> inworldMenuBackground();

        @Nullable Resource<Image> inworldMenuListBackground();

        @Nullable Resource<Image> menuBackground();

        @Nullable Resource<Image> menuListBackground();

        @Nullable Resource<Image> presetsIsles();

        @Nullable Resource<Image> realmsAdventure();

        @Nullable Resource<Image> realmsEmptyFrame();

        @Nullable Resource<Image> realmsExperience();

        @Nullable Resource<Image> realmsInspiration();

        @Nullable Resource<Image> realmsNewWorld();

        @Nullable Resource<Image> realmsNoRealms();

        @Nullable Resource<Image> realmsSnapshotRealms();

        @Nullable Resource<Image> realmsSurvivalSpawn();

        @Nullable Resource<Image> realmsUpload();

        @Nullable Resource<Image> recipeBook();

        @Nullable Resource<Image> spritesAdvancementsBoxObtained();

        @Nullable Resource<Image> spritesAdvancementsBoxUnobtained();

        @Nullable Resource<Image> spritesAdvancementsChallengeFrameObtained();

        @Nullable Resource<Image> spritesAdvancementsChallengeFrameUnobtained();

        @Nullable Resource<Image> spritesAdvancementsGoalFrameObtained();

        @Nullable Resource<Image> spritesAdvancementsGoalFrameUnobtained();

        @Nullable Resource<Image> spritesAdvancementsTabAboveLeft();

        @Nullable Resource<Image> spritesAdvancementsTabAboveLeftSelected();

        @Nullable Resource<Image> spritesAdvancementsTabAboveMiddle();

        @Nullable Resource<Image> spritesAdvancementsTabAboveMiddleSelected();

        @Nullable Resource<Image> spritesAdvancementsTabAboveRight();

        @Nullable Resource<Image> spritesAdvancementsTabAboveRightSelected();

        @Nullable Resource<Image> spritesAdvancementsTabBelowLeft();

        @Nullable Resource<Image> spritesAdvancementsTabBelowLeftSelected();

        @Nullable Resource<Image> spritesAdvancementsTabBelowMiddle();

        @Nullable Resource<Image> spritesAdvancementsTabBelowMiddleSelected();

        @Nullable Resource<Image> spritesAdvancementsTabBelowRight();

        @Nullable Resource<Image> spritesAdvancementsTabBelowRightSelected();

        @Nullable Resource<Image> spritesAdvancementsTabLeftBottom();

        @Nullable Resource<Image> spritesAdvancementsTabLeftBottomSelected();

        @Nullable Resource<Image> spritesAdvancementsTabLeftMiddle();

        @Nullable Resource<Image> spritesAdvancementsTabLeftMiddleSelected();

        @Nullable Resource<Image> spritesAdvancementsTabLeftTop();

        @Nullable Resource<Image> spritesAdvancementsTabLeftTopSelected();

        @Nullable Resource<Image> spritesAdvancementsTabRightBottom();

        @Nullable Resource<Image> spritesAdvancementsTabRightBottomSelected();

        @Nullable Resource<Image> spritesAdvancementsTabRightMiddle();

        @Nullable Resource<Image> spritesAdvancementsTabRightMiddleSelected();

        @Nullable Resource<Image> spritesAdvancementsTabRightTop();

        @Nullable Resource<Image> spritesAdvancementsTabRightTopSelected();

        @Nullable Resource<Image> spritesAdvancementsTaskFrameObtained();

        @Nullable Resource<Image> spritesAdvancementsTaskFrameUnobtained();

        @Nullable Resource<Image> spritesAdvancementsTitleBox();

        @Nullable Resource<Image> spritesBossBarBlueBackground();

        @Nullable Resource<Image> spritesBossBarBlueProgress();

        @Nullable Resource<Image> spritesBossBarGreenBackground();

        @Nullable Resource<Image> spritesBossBarGreenProgress();

        @Nullable Resource<Image> spritesBossBarNotched10Background();

        @Nullable Resource<Image> spritesBossBarNotched10Progress();

        @Nullable Resource<Image> spritesBossBarNotched12Background();

        @Nullable Resource<Image> spritesBossBarNotched12Progress();

        @Nullable Resource<Image> spritesBossBarNotched20Background();

        @Nullable Resource<Image> spritesBossBarNotched20Progress();

        @Nullable Resource<Image> spritesBossBarNotched6Background();

        @Nullable Resource<Image> spritesBossBarNotched6Progress();

        @Nullable Resource<Image> spritesBossBarPinkBackground();

        @Nullable Resource<Image> spritesBossBarPinkProgress();

        @Nullable Resource<Image> spritesBossBarPurpleBackground();

        @Nullable Resource<Image> spritesBossBarPurpleProgress();

        @Nullable Resource<Image> spritesBossBarRedBackground();

        @Nullable Resource<Image> spritesBossBarRedProgress();

        @Nullable Resource<Image> spritesBossBarWhiteBackground();

        @Nullable Resource<Image> spritesBossBarWhiteProgress();

        @Nullable Resource<Image> spritesBossBarYellowBackground();

        @Nullable Resource<Image> spritesBossBarYellowProgress();

        @Nullable Resource<Image> spritesContainerAnvilError();

        @Nullable Resource<Image> spritesContainerAnvilTextField();

        @Nullable Resource<Image> spritesContainerAnvilTextFieldDisabled();

        @Nullable Resource<Image> spritesContainerBeaconButton();

        @Nullable Resource<Image> spritesContainerBeaconButtonDisabled();

        @Nullable Resource<Image> spritesContainerBeaconButtonHighlighted();

        @Nullable Resource<Image> spritesContainerBeaconButtonSelected();

        @Nullable Resource<Image> spritesContainerBeaconCancel();

        @Nullable Resource<Image> spritesContainerBeaconConfirm();

        @Nullable Resource<Image> spritesContainerBlastFurnaceBurnProgress();

        @Nullable Resource<Image> spritesContainerBlastFurnaceLitProgress();

        @Nullable Resource<Image> spritesContainerBrewingStandBrewProgress();

        @Nullable Resource<Image> spritesContainerBrewingStandBubbles();

        @Nullable Resource<Image> spritesContainerBrewingStandFuelLength();

        @Nullable Resource<Image> spritesContainerBundleBackground();

        @Nullable Resource<Image> spritesContainerBundleBlockedSlot();

        @Nullable Resource<Image> spritesContainerBundleSlot();

        @Nullable Resource<Image> spritesContainerCartographyTableDuplicatedMap();

        @Nullable Resource<Image> spritesContainerCartographyTableError();

        @Nullable Resource<Image> spritesContainerCartographyTableLocked();

        @Nullable Resource<Image> spritesContainerCartographyTableMap();

        @Nullable Resource<Image> spritesContainerCartographyTableScaledMap();

        @Nullable Resource<Image> spritesContainerCrafterDisabledSlot();

        @Nullable Resource<Image> spritesContainerCrafterPoweredRedstone();

        @Nullable Resource<Image> spritesContainerCrafterUnpoweredRedstone();

        @Nullable Resource<Image> spritesContainerCreativeInventoryScroller();

        @Nullable Resource<Image> spritesContainerCreativeInventoryScrollerDisabled();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected1();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected2();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected3();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected4();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected5();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected6();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected7();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected1();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected2();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected3();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected4();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected5();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected6();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected7();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected1();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected2();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected3();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected4();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected5();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected6();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected7();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected1();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected2();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected3();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected4();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected5();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected6();

        @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected7();

        @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlot();

        @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlotDisabled();

        @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlotHighlighted();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel1();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel1Disabled();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel2();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel2Disabled();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel3();

        @Nullable Resource<Image> spritesContainerEnchantingTableLevel3Disabled();

        @Nullable Resource<Image> spritesContainerFurnaceBurnProgress();

        @Nullable Resource<Image> spritesContainerFurnaceLitProgress();

        @Nullable Resource<Image> spritesContainerGrindstoneError();

        @Nullable Resource<Image> spritesContainerHorseArmorSlot();

        @Nullable Resource<Image> spritesContainerHorseChestSlots();

        @Nullable Resource<Image> spritesContainerHorseLlamaArmorSlot();

        @Nullable Resource<Image> spritesContainerHorseSaddleSlot();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundLarge();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundSmall();

        @Nullable Resource<Image> spritesContainerLoomBannerSlot();

        @Nullable Resource<Image> spritesContainerLoomDyeSlot();

        @Nullable Resource<Image> spritesContainerLoomError();

        @Nullable Resource<Image> spritesContainerLoomPattern();

        @Nullable Resource<Image> spritesContainerLoomPatternHighlighted();

        @Nullable Resource<Image> spritesContainerLoomPatternSelected();

        @Nullable Resource<Image> spritesContainerLoomPatternSlot();

        @Nullable Resource<Image> spritesContainerLoomScroller();

        @Nullable Resource<Image> spritesContainerLoomScrollerDisabled();

        @Nullable Resource<Image> spritesContainerSlot();

        @Nullable Resource<Image> spritesContainerSmithingError();

        @Nullable Resource<Image> spritesContainerSmokerBurnProgress();

        @Nullable Resource<Image> spritesContainerSmokerLitProgress();

        @Nullable Resource<Image> spritesContainerStonecutterRecipe();

        @Nullable Resource<Image> spritesContainerStonecutterRecipeHighlighted();

        @Nullable Resource<Image> spritesContainerStonecutterRecipeSelected();

        @Nullable Resource<Image> spritesContainerStonecutterScroller();

        @Nullable Resource<Image> spritesContainerStonecutterScrollerDisabled();

        @Nullable Resource<Image> spritesContainerVillagerDiscountStrikethrough();

        @Nullable Resource<Image> spritesContainerVillagerExperienceBarBackground();

        @Nullable Resource<Image> spritesContainerVillagerExperienceBarCurrent();

        @Nullable Resource<Image> spritesContainerVillagerExperienceBarResult();

        @Nullable Resource<Image> spritesContainerVillagerOutOfStock();

        @Nullable Resource<Image> spritesContainerVillagerScroller();

        @Nullable Resource<Image> spritesContainerVillagerScrollerDisabled();

        @Nullable Resource<Image> spritesContainerVillagerTradeArrow();

        @Nullable Resource<Image> spritesContainerVillagerTradeArrowOutOfStock();

        @Nullable Resource<Image> spritesGamemodeSwitcherSelection();

        @Nullable Resource<Image> spritesGamemodeSwitcherSlot();

        @Nullable Resource<Image> spritesHudAir();

        @Nullable Resource<Image> spritesHudAirBursting();

        @Nullable Resource<Image> spritesHudArmorEmpty();

        @Nullable Resource<Image> spritesHudArmorFull();

        @Nullable Resource<Image> spritesHudArmorHalf();

        @Nullable Resource<Image> spritesHudCrosshair();

        @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorBackground();

        @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorFull();

        @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorProgress();

        @Nullable Resource<Image> spritesHudEffectBackground();

        @Nullable Resource<Image> spritesHudEffectBackgroundAmbient();

        @Nullable Resource<Image> spritesHudExperienceBarBackground();

        @Nullable Resource<Image> spritesHudExperienceBarProgress();

        @Nullable Resource<Image> spritesHudFoodEmpty();

        @Nullable Resource<Image> spritesHudFoodEmptyHunger();

        @Nullable Resource<Image> spritesHudFoodFull();

        @Nullable Resource<Image> spritesHudFoodFullHunger();

        @Nullable Resource<Image> spritesHudFoodHalf();

        @Nullable Resource<Image> spritesHudFoodHalfHunger();

        @Nullable Resource<Image> spritesHudHeartAbsorbingFull();

        @Nullable Resource<Image> spritesHudHeartAbsorbingFullBlinking();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHalf();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreFull();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreFullBlinking();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreHalf();

        @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartContainer();

        @Nullable Resource<Image> spritesHudHeartContainerBlinking();

        @Nullable Resource<Image> spritesHudHeartContainerHardcore();

        @Nullable Resource<Image> spritesHudHeartContainerHardcoreBlinking();

        @Nullable Resource<Image> spritesHudHeartFrozenFull();

        @Nullable Resource<Image> spritesHudHeartFrozenFullBlinking();

        @Nullable Resource<Image> spritesHudHeartFrozenHalf();

        @Nullable Resource<Image> spritesHudHeartFrozenHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartFrozenHardcoreFull();

        @Nullable Resource<Image> spritesHudHeartFrozenHardcoreFullBlinking();

        @Nullable Resource<Image> spritesHudHeartFrozenHardcoreHalf();

        @Nullable Resource<Image> spritesHudHeartFrozenHardcoreHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartFull();

        @Nullable Resource<Image> spritesHudHeartFullBlinking();

        @Nullable Resource<Image> spritesHudHeartHalf();

        @Nullable Resource<Image> spritesHudHeartHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartHardcoreFull();

        @Nullable Resource<Image> spritesHudHeartHardcoreFullBlinking();

        @Nullable Resource<Image> spritesHudHeartHardcoreHalf();

        @Nullable Resource<Image> spritesHudHeartHardcoreHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartPoisonedFull();

        @Nullable Resource<Image> spritesHudHeartPoisonedFullBlinking();

        @Nullable Resource<Image> spritesHudHeartPoisonedHalf();

        @Nullable Resource<Image> spritesHudHeartPoisonedHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreFull();

        @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreFullBlinking();

        @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreHalf();

        @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartVehicleContainer();

        @Nullable Resource<Image> spritesHudHeartVehicleFull();

        @Nullable Resource<Image> spritesHudHeartVehicleHalf();

        @Nullable Resource<Image> spritesHudHeartWitheredFull();

        @Nullable Resource<Image> spritesHudHeartWitheredFullBlinking();

        @Nullable Resource<Image> spritesHudHeartWitheredHalf();

        @Nullable Resource<Image> spritesHudHeartWitheredHalfBlinking();

        @Nullable Resource<Image> spritesHudHeartWitheredHardcoreFull();

        @Nullable Resource<Image> spritesHudHeartWitheredHardcoreFullBlinking();

        @Nullable Resource<Image> spritesHudHeartWitheredHardcoreHalf();

        @Nullable Resource<Image> spritesHudHeartWitheredHardcoreHalfBlinking();

        @Nullable Resource<Image> spritesHudHotbar();

        @Nullable Resource<Image> spritesHudHotbarAttackIndicatorBackground();

        @Nullable Resource<Image> spritesHudHotbarAttackIndicatorProgress();

        @Nullable Resource<Image> spritesHudHotbarOffhandLeft();

        @Nullable Resource<Image> spritesHudHotbarOffhandRight();

        @Nullable Resource<Image> spritesHudHotbarSelection();

        @Nullable Resource<Image> spritesHudJumpBarBackground();

        @Nullable Resource<Image> spritesHudJumpBarCooldown();

        @Nullable Resource<Image> spritesHudJumpBarProgress();

        @Nullable Resource<Image> spritesIconAccessibility();

        @Nullable Resource<Image> spritesIconChatModified();

        @Nullable Resource<Image> spritesIconCheckmark();

        @Nullable Resource<Image> spritesIconDraftReport();

        @Nullable Resource<Image> spritesIconInfo();

        @Nullable Resource<Image> spritesIconInvite();

        @Nullable Resource<Image> spritesIconLanguage();

        @Nullable Resource<Image> spritesIconLink();

        @Nullable Resource<Image> spritesIconLinkHighlighted();

        @Nullable Resource<Image> spritesIconNewRealm();

        @Nullable Resource<Image> spritesIconNews();

        @Nullable Resource<Image> spritesIconPing1();

        @Nullable Resource<Image> spritesIconPing2();

        @Nullable Resource<Image> spritesIconPing3();

        @Nullable Resource<Image> spritesIconPing4();

        @Nullable Resource<Image> spritesIconPing5();

        @Nullable Resource<Image> spritesIconPingUnknown();

        @Nullable Resource<Image> spritesIconSearch();

        @Nullable Resource<Image> spritesIconTrialAvailable();

        @Nullable Resource<Image> spritesIconUnseenNotification();

        @Nullable Resource<Image> spritesIconVideoLink();

        @Nullable Resource<Image> spritesIconVideoLinkHighlighted();

        @Nullable Resource<Image> spritesNotification1();

        @Nullable Resource<Image> spritesNotification2();

        @Nullable Resource<Image> spritesNotification3();

        @Nullable Resource<Image> spritesNotification4();

        @Nullable Resource<Image> spritesNotification5();

        @Nullable Resource<Image> spritesNotificationMore();

        @Nullable Resource<Image> spritesPendingInviteAccept();

        @Nullable Resource<Image> spritesPendingInviteAcceptHighlighted();

        @Nullable Resource<Image> spritesPendingInviteReject();

        @Nullable Resource<Image> spritesPendingInviteRejectHighlighted();

        @Nullable Resource<Image> spritesPlayerListMakeOperator();

        @Nullable Resource<Image> spritesPlayerListRemoveOperator();

        @Nullable Resource<Image> spritesPlayerListRemovePlayer();

        @Nullable Resource<Image> spritesPopupBackground();

        @Nullable Resource<Image> spritesRealmStatusClosed();

        @Nullable Resource<Image> spritesRealmStatusExpired();

        @Nullable Resource<Image> spritesRealmStatusExpiresSoon();

        @Nullable Resource<Image> spritesRealmStatusOpen();

        @Nullable Resource<Image> spritesRecipeBookButton();

        @Nullable Resource<Image> spritesRecipeBookButtonHighlighted();

        @Nullable Resource<Image> spritesRecipeBookCraftingOverlay();

        @Nullable Resource<Image> spritesRecipeBookCraftingOverlayDisabled();

        @Nullable Resource<Image> spritesRecipeBookCraftingOverlayDisabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookCraftingOverlayHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFilterDisabled();

        @Nullable Resource<Image> spritesRecipeBookFilterDisabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFilterEnabled();

        @Nullable Resource<Image> spritesRecipeBookFilterEnabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFurnaceFilterDisabled();

        @Nullable Resource<Image> spritesRecipeBookFurnaceFilterDisabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFurnaceFilterEnabled();

        @Nullable Resource<Image> spritesRecipeBookFurnaceFilterEnabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFurnaceOverlay();

        @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayDisabled();

        @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayDisabledHighlighted();

        @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayHighlighted();

        @Nullable Resource<Image> spritesRecipeBookOverlayRecipe();

        @Nullable Resource<Image> spritesRecipeBookPageBackward();

        @Nullable Resource<Image> spritesRecipeBookPageBackwardHighlighted();

        @Nullable Resource<Image> spritesRecipeBookPageForward();

        @Nullable Resource<Image> spritesRecipeBookPageForwardHighlighted();

        @Nullable Resource<Image> spritesRecipeBookSlotCraftable();

        @Nullable Resource<Image> spritesRecipeBookSlotManyCraftable();

        @Nullable Resource<Image> spritesRecipeBookSlotManyUncraftable();

        @Nullable Resource<Image> spritesRecipeBookSlotUncraftable();

        @Nullable Resource<Image> spritesRecipeBookTab();

        @Nullable Resource<Image> spritesRecipeBookTabSelected();

        @Nullable Resource<Image> spritesServerListIncompatible();

        @Nullable Resource<Image> spritesServerListJoin();

        @Nullable Resource<Image> spritesServerListJoinHighlighted();

        @Nullable Resource<Image> spritesServerListMoveDown();

        @Nullable Resource<Image> spritesServerListMoveDownHighlighted();

        @Nullable Resource<Image> spritesServerListMoveUp();

        @Nullable Resource<Image> spritesServerListMoveUpHighlighted();

        @Nullable Resource<Image> spritesServerListPing1();

        @Nullable Resource<Image> spritesServerListPing2();

        @Nullable Resource<Image> spritesServerListPing3();

        @Nullable Resource<Image> spritesServerListPing4();

        @Nullable Resource<Image> spritesServerListPing5();

        @Nullable Resource<Image> spritesServerListPinging1();

        @Nullable Resource<Image> spritesServerListPinging2();

        @Nullable Resource<Image> spritesServerListPinging3();

        @Nullable Resource<Image> spritesServerListPinging4();

        @Nullable Resource<Image> spritesServerListPinging5();

        @Nullable Resource<Image> spritesServerListUnreachable();

        @Nullable Resource<Image> spritesSocialInteractionsBackground();

        @Nullable Resource<Image> spritesSocialInteractionsMuteButton();

        @Nullable Resource<Image> spritesSocialInteractionsMuteButtonHighlighted();

        @Nullable Resource<Image> spritesSocialInteractionsReportButton();

        @Nullable Resource<Image> spritesSocialInteractionsReportButtonDisabled();

        @Nullable Resource<Image> spritesSocialInteractionsReportButtonHighlighted();

        @Nullable Resource<Image> spritesSocialInteractionsUnmuteButton();

        @Nullable Resource<Image> spritesSocialInteractionsUnmuteButtonHighlighted();

        @Nullable Resource<Image> spritesSpectatorClose();

        @Nullable Resource<Image> spritesSpectatorScrollLeft();

        @Nullable Resource<Image> spritesSpectatorScrollRight();

        @Nullable Resource<Image> spritesSpectatorTeleportToPlayer();

        @Nullable Resource<Image> spritesSpectatorTeleportToTeam();

        @Nullable Resource<Image> spritesStatisticsBlockMined();

        @Nullable Resource<Image> spritesStatisticsHeader();

        @Nullable Resource<Image> spritesStatisticsItemBroken();

        @Nullable Resource<Image> spritesStatisticsItemCrafted();

        @Nullable Resource<Image> spritesStatisticsItemDropped();

        @Nullable Resource<Image> spritesStatisticsItemPickedUp();

        @Nullable Resource<Image> spritesStatisticsItemUsed();

        @Nullable Resource<Image> spritesStatisticsSortDown();

        @Nullable Resource<Image> spritesStatisticsSortUp();

        @Nullable Resource<Image> spritesToastAdvancement();

        @Nullable Resource<Image> spritesToastMouse();

        @Nullable Resource<Image> spritesToastMovementKeys();

        @Nullable Resource<Image> spritesToastRecipe();

        @Nullable Resource<Image> spritesToastRecipeBook();

        @Nullable Resource<Image> spritesToastRightClick();

        @Nullable Resource<Image> spritesToastSocialInteractions();

        @Nullable Resource<Image> spritesToastSystem();

        @Nullable Resource<Image> spritesToastTree();

        @Nullable Resource<Image> spritesToastTutorial();

        @Nullable Resource<Image> spritesToastWoodenPlanks();

        @Nullable Resource<Image> spritesTransferableListMoveDown();

        @Nullable Resource<Image> spritesTransferableListMoveDownHighlighted();

        @Nullable Resource<Image> spritesTransferableListMoveUp();

        @Nullable Resource<Image> spritesTransferableListMoveUpHighlighted();

        @Nullable Resource<Image> spritesTransferableListSelect();

        @Nullable Resource<Image> spritesTransferableListSelectHighlighted();

        @Nullable Resource<Image> spritesTransferableListUnselect();

        @Nullable Resource<Image> spritesTransferableListUnselectHighlighted();

        @Nullable Resource<Image> spritesWidgetButton();

        @Nullable Resource<Image> spritesWidgetButtonDisabled();

        @Nullable Resource<Image> spritesWidgetButtonHighlighted();

        @Nullable Resource<Image> spritesWidgetCheckbox();

        @Nullable Resource<Image> spritesWidgetCheckboxHighlighted();

        @Nullable Resource<Image> spritesWidgetCheckboxSelected();

        @Nullable Resource<Image> spritesWidgetCheckboxSelectedHighlighted();

        @Nullable Resource<Image> spritesWidgetCrossButton();

        @Nullable Resource<Image> spritesWidgetCrossButtonHighlighted();

        @Nullable Resource<Image> spritesWidgetLockedButton();

        @Nullable Resource<Image> spritesWidgetLockedButtonDisabled();

        @Nullable Resource<Image> spritesWidgetLockedButtonHighlighted();

        @Nullable Resource<Image> spritesWidgetPageBackward();

        @Nullable Resource<Image> spritesWidgetPageBackwardHighlighted();

        @Nullable Resource<Image> spritesWidgetPageForward();

        @Nullable Resource<Image> spritesWidgetPageForwardHighlighted();

        @Nullable Resource<Image> spritesWidgetScroller();

        @Nullable Resource<Image> spritesWidgetScrollerBackground();

        @Nullable Resource<Image> spritesWidgetSlider();

        @Nullable Resource<Image> spritesWidgetSliderHandle();

        @Nullable Resource<Image> spritesWidgetSliderHandleHighlighted();

        @Nullable Resource<Image> spritesWidgetSliderHighlighted();

        @Nullable Resource<Image> spritesWidgetSlotFrame();

        @Nullable Resource<Image> spritesWidgetTab();

        @Nullable Resource<Image> spritesWidgetTabHighlighted();

        @Nullable Resource<Image> spritesWidgetTabSelected();

        @Nullable Resource<Image> spritesWidgetTabSelectedHighlighted();

        @Nullable Resource<Image> spritesWidgetTextField();

        @Nullable Resource<Image> spritesWidgetTextFieldHighlighted();

        @Nullable Resource<Image> spritesWidgetUnlockedButton();

        @Nullable Resource<Image> spritesWidgetUnlockedButtonDisabled();

        @Nullable Resource<Image> spritesWidgetUnlockedButtonHighlighted();

        @Nullable Resource<Image> spritesWorldListError();

        @Nullable Resource<Image> spritesWorldListErrorHighlighted();

        @Nullable Resource<Image> spritesWorldListJoin();

        @Nullable Resource<Image> spritesWorldListJoinHighlighted();

        @Nullable Resource<Image> spritesWorldListMarkedJoin();

        @Nullable Resource<Image> spritesWorldListMarkedJoinHighlighted();

        @Nullable Resource<Image> spritesWorldListWarning();

        @Nullable Resource<Image> spritesWorldListWarningHighlighted();

        @Nullable Resource<Image> tabHeaderBackground();

        @Nullable Resource<Image> titleBackgroundPanorama0();

        @Nullable Resource<Image> titleBackgroundPanorama1();

        @Nullable Resource<Image> titleBackgroundPanorama2();

        @Nullable Resource<Image> titleBackgroundPanorama3();

        @Nullable Resource<Image> titleBackgroundPanorama4();

        @Nullable Resource<Image> titleBackgroundPanorama5();

        @Nullable Resource<Image> titleBackgroundPanoramaOverlay();

        @Nullable Resource<Image> titleEdition();

        @Nullable Resource<Image> titleMinceraft();

        @Nullable Resource<Image> titleMinecraft();

        @Nullable Resource<Image> titleMojangstudios();

        @Nullable Resource<Image> titleRealms();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> acaciaChestBoat();

        @Nullable Resource<Image> acaciaDoor();

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> acaciaSign();

        @Nullable Resource<Image> amethystShard();

        @Nullable Resource<Image> anglerPotterySherd();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> archerPotterySherd();

        @Nullable Resource<Image> armadilloScute();

        @Nullable Resource<Image> armorStand();

        @Nullable Resource<Image> armsUpPotterySherd();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> axolotlBucket();

        @Nullable Resource<Image> bakedPotato();

        @Nullable Resource<Image> bamboo();

        @Nullable Resource<Image> bambooChestRaft();

        @Nullable Resource<Image> bambooDoor();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooRaft();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> beef();

        @Nullable Resource<Image> beetroot();

        @Nullable Resource<Image> beetrootSeeds();

        @Nullable Resource<Image> beetrootSoup();

        @Nullable Resource<Image> bell();

        @Nullable Resource<Image> birchBoat();

        @Nullable Resource<Image> birchChestBoat();

        @Nullable Resource<Image> birchDoor();

        @Nullable Resource<Image> birchHangingSign();

        @Nullable Resource<Image> birchSign();

        @Nullable Resource<Image> blackCandle();

        @Nullable Resource<Image> blackDye();

        @Nullable Resource<Image> bladePotterySherd();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueDye();

        @Nullable Resource<Image> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> boneMeal();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> bow();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> breezeRod();

        @Nullable Resource<Image> brewerPotterySherd();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brokenElytra();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownDye();

        @Nullable Resource<Image> brush();

        @Nullable Resource<Image> bucket();

        @Nullable Resource<Image> bundle();

        @Nullable Resource<Image> bundleFilled();

        @Nullable Resource<Image> burnPotterySherd();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> campfire();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> chain();

        @Nullable Resource<Image> chainmailBoots();

        @Nullable Resource<Image> chainmailChestplate();

        @Nullable Resource<Image> chainmailHelmet();

        @Nullable Resource<Image> chainmailLeggings();

        @Nullable Resource<Image> charcoal();

        @Nullable Resource<Image> cherryBoat();

        @Nullable Resource<Image> cherryChestBoat();

        @Nullable Resource<Image> cherryDoor();

        @Nullable Resource<Image> cherryHangingSign();

        @Nullable Resource<Image> cherrySign();

        @Nullable Resource<Image> chestMinecart();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> chorusFruit();

        @Nullable Resource<Image> clayBall();

        @Nullable Resource<Image> clock00();

        @Nullable Resource<Image> clock01();

        @Nullable Resource<Image> clock02();

        @Nullable Resource<Image> clock03();

        @Nullable Resource<Image> clock04();

        @Nullable Resource<Image> clock05();

        @Nullable Resource<Image> clock06();

        @Nullable Resource<Image> clock07();

        @Nullable Resource<Image> clock08();

        @Nullable Resource<Image> clock09();

        @Nullable Resource<Image> clock10();

        @Nullable Resource<Image> clock11();

        @Nullable Resource<Image> clock12();

        @Nullable Resource<Image> clock13();

        @Nullable Resource<Image> clock14();

        @Nullable Resource<Image> clock15();

        @Nullable Resource<Image> clock16();

        @Nullable Resource<Image> clock17();

        @Nullable Resource<Image> clock18();

        @Nullable Resource<Image> clock19();

        @Nullable Resource<Image> clock20();

        @Nullable Resource<Image> clock21();

        @Nullable Resource<Image> clock22();

        @Nullable Resource<Image> clock23();

        @Nullable Resource<Image> clock24();

        @Nullable Resource<Image> clock25();

        @Nullable Resource<Image> clock26();

        @Nullable Resource<Image> clock27();

        @Nullable Resource<Image> clock28();

        @Nullable Resource<Image> clock29();

        @Nullable Resource<Image> clock30();

        @Nullable Resource<Image> clock31();

        @Nullable Resource<Image> clock32();

        @Nullable Resource<Image> clock33();

        @Nullable Resource<Image> clock34();

        @Nullable Resource<Image> clock35();

        @Nullable Resource<Image> clock36();

        @Nullable Resource<Image> clock37();

        @Nullable Resource<Image> clock38();

        @Nullable Resource<Image> clock39();

        @Nullable Resource<Image> clock40();

        @Nullable Resource<Image> clock41();

        @Nullable Resource<Image> clock42();

        @Nullable Resource<Image> clock43();

        @Nullable Resource<Image> clock44();

        @Nullable Resource<Image> clock45();

        @Nullable Resource<Image> clock46();

        @Nullable Resource<Image> clock47();

        @Nullable Resource<Image> clock48();

        @Nullable Resource<Image> clock49();

        @Nullable Resource<Image> clock50();

        @Nullable Resource<Image> clock51();

        @Nullable Resource<Image> clock52();

        @Nullable Resource<Image> clock53();

        @Nullable Resource<Image> clock54();

        @Nullable Resource<Image> clock55();

        @Nullable Resource<Image> clock56();

        @Nullable Resource<Image> clock57();

        @Nullable Resource<Image> clock58();

        @Nullable Resource<Image> clock59();

        @Nullable Resource<Image> clock60();

        @Nullable Resource<Image> clock61();

        @Nullable Resource<Image> clock62();

        @Nullable Resource<Image> clock63();

        @Nullable Resource<Image> coal();

        @Nullable Resource<Image> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Image> cocoaBeans();

        @Nullable Resource<Image> cod();

        @Nullable Resource<Image> codBucket();

        @Nullable Resource<Image> commandBlockMinecart();

        @Nullable Resource<Image> comparator();

        @Nullable Resource<Image> compass00();

        @Nullable Resource<Image> compass01();

        @Nullable Resource<Image> compass02();

        @Nullable Resource<Image> compass03();

        @Nullable Resource<Image> compass04();

        @Nullable Resource<Image> compass05();

        @Nullable Resource<Image> compass06();

        @Nullable Resource<Image> compass07();

        @Nullable Resource<Image> compass08();

        @Nullable Resource<Image> compass09();

        @Nullable Resource<Image> compass10();

        @Nullable Resource<Image> compass11();

        @Nullable Resource<Image> compass12();

        @Nullable Resource<Image> compass13();

        @Nullable Resource<Image> compass14();

        @Nullable Resource<Image> compass15();

        @Nullable Resource<Image> compass16();

        @Nullable Resource<Image> compass17();

        @Nullable Resource<Image> compass18();

        @Nullable Resource<Image> compass19();

        @Nullable Resource<Image> compass20();

        @Nullable Resource<Image> compass21();

        @Nullable Resource<Image> compass22();

        @Nullable Resource<Image> compass23();

        @Nullable Resource<Image> compass24();

        @Nullable Resource<Image> compass25();

        @Nullable Resource<Image> compass26();

        @Nullable Resource<Image> compass27();

        @Nullable Resource<Image> compass28();

        @Nullable Resource<Image> compass29();

        @Nullable Resource<Image> compass30();

        @Nullable Resource<Image> compass31();

        @Nullable Resource<Image> cookedBeef();

        @Nullable Resource<Image> cookedChicken();

        @Nullable Resource<Image> cookedCod();

        @Nullable Resource<Image> cookedMutton();

        @Nullable Resource<Image> cookedPorkchop();

        @Nullable Resource<Image> cookedRabbit();

        @Nullable Resource<Image> cookedSalmon();

        @Nullable Resource<Image> cookie();

        @Nullable Resource<Image> copperDoor();

        @Nullable Resource<Image> copperIngot();

        @Nullable Resource<Image> creeperBannerPattern();

        @Nullable Resource<Image> crimsonDoor();

        @Nullable Resource<Image> crimsonHangingSign();

        @Nullable Resource<Image> crimsonSign();

        @Nullable Resource<Image> crossbowArrow();

        @Nullable Resource<Image> crossbowFirework();

        @Nullable Resource<Image> crossbowPulling0();

        @Nullable Resource<Image> crossbowPulling1();

        @Nullable Resource<Image> crossbowPulling2();

        @Nullable Resource<Image> crossbowStandby();

        @Nullable Resource<Image> cyanCandle();

        @Nullable Resource<Image> cyanDye();

        @Nullable Resource<Image> dangerPotterySherd();

        @Nullable Resource<Image> darkOakBoat();

        @Nullable Resource<Image> darkOakChestBoat();

        @Nullable Resource<Image> darkOakDoor();

        @Nullable Resource<Image> darkOakHangingSign();

        @Nullable Resource<Image> darkOakSign();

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

        @Nullable Resource<Image> discFragment5();

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> driedKelp();

        @Nullable Resource<Image> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> echoShard();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> emptyArmorSlotShield();

        @Nullable Resource<Image> emptySlotAmethystShard();

        @Nullable Resource<Image> emptySlotAxe();

        @Nullable Resource<Image> emptySlotDiamond();

        @Nullable Resource<Image> emptySlotEmerald();

        @Nullable Resource<Image> emptySlotHoe();

        @Nullable Resource<Image> emptySlotIngot();

        @Nullable Resource<Image> emptySlotLapisLazuli();

        @Nullable Resource<Image> emptySlotPickaxe();

        @Nullable Resource<Image> emptySlotQuartz();

        @Nullable Resource<Image> emptySlotRedstoneDust();

        @Nullable Resource<Image> emptySlotShovel();

        @Nullable Resource<Image> emptySlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> emptySlotSmithingTemplateNetheriteUpgrade();

        @Nullable Resource<Image> emptySlotSword();

        @Nullable Resource<Image> enchantedBook();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> explorerPotterySherd();

        @Nullable Resource<Image> exposedCopperDoor();

        @Nullable Resource<Image> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fermentedSpiderEye();

        @Nullable Resource<Image> filledMap();

        @Nullable Resource<Image> filledMapMarkings();

        @Nullable Resource<Image> fireCharge();

        @Nullable Resource<Image> fireworkRocket();

        @Nullable Resource<Image> fireworkStar();

        @Nullable Resource<Image> fireworkStarOverlay();

        @Nullable Resource<Image> fishingRod();

        @Nullable Resource<Image> fishingRodCast();

        @Nullable Resource<Image> flint();

        @Nullable Resource<Image> flintAndSteel();

        @Nullable Resource<Image> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Image> flowBannerPattern();

        @Nullable Resource<Image> flowPotterySherd();

        @Nullable Resource<Image> flowerBannerPattern();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> friendPotterySherd();

        @Nullable Resource<Image> furnaceMinecart();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glassBottle();

        @Nullable Resource<Image> glisteringMelonSlice();

        @Nullable Resource<Image> globeBannerPattern();

        @Nullable Resource<Image> glowBerries();

        @Nullable Resource<Image> glowInkSac();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goatHorn();

        @Nullable Resource<Image> goldIngot();

        @Nullable Resource<Image> goldNugget();

        @Nullable Resource<Image> goldenApple();

        @Nullable Resource<Image> goldenAxe();

        @Nullable Resource<Image> goldenBoots();

        @Nullable Resource<Image> goldenCarrot();

        @Nullable Resource<Image> goldenChestplate();

        @Nullable Resource<Image> goldenHelmet();

        @Nullable Resource<Image> goldenHoe();

        @Nullable Resource<Image> goldenHorseArmor();

        @Nullable Resource<Image> goldenLeggings();

        @Nullable Resource<Image> goldenPickaxe();

        @Nullable Resource<Image> goldenShovel();

        @Nullable Resource<Image> goldenSword();

        @Nullable Resource<Image> grayCandle();

        @Nullable Resource<Image> grayDye();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenDye();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> gusterBannerPattern();

        @Nullable Resource<Image> gusterPotterySherd();

        @Nullable Resource<Image> heartOfTheSea();

        @Nullable Resource<Image> heartPotterySherd();

        @Nullable Resource<Image> heartbreakPotterySherd();

        @Nullable Resource<Image> honeyBottle();

        @Nullable Resource<Image> honeycomb();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> hopperMinecart();

        @Nullable Resource<Image> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> howlPotterySherd();

        @Nullable Resource<Image> inkSac();

        @Nullable Resource<Image> ironAxe();

        @Nullable Resource<Image> ironBoots();

        @Nullable Resource<Image> ironChestplate();

        @Nullable Resource<Image> ironDoor();

        @Nullable Resource<Image> ironHelmet();

        @Nullable Resource<Image> ironHoe();

        @Nullable Resource<Image> ironHorseArmor();

        @Nullable Resource<Image> ironIngot();

        @Nullable Resource<Image> ironLeggings();

        @Nullable Resource<Image> ironNugget();

        @Nullable Resource<Image> ironPickaxe();

        @Nullable Resource<Image> ironShovel();

        @Nullable Resource<Image> ironSword();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jungleBoat();

        @Nullable Resource<Image> jungleChestBoat();

        @Nullable Resource<Image> jungleDoor();

        @Nullable Resource<Image> jungleHangingSign();

        @Nullable Resource<Image> jungleSign();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> knowledgeBook();

        @Nullable Resource<Image> lantern();

        @Nullable Resource<Image> lapisLazuli();

        @Nullable Resource<Image> lavaBucket();

        @Nullable Resource<Image> lead();

        @Nullable Resource<Image> leather();

        @Nullable Resource<Image> leatherBoots();

        @Nullable Resource<Image> leatherBootsOverlay();

        @Nullable Resource<Image> leatherChestplate();

        @Nullable Resource<Image> leatherChestplateOverlay();

        @Nullable Resource<Image> leatherHelmet();

        @Nullable Resource<Image> leatherHelmetOverlay();

        @Nullable Resource<Image> leatherHorseArmor();

        @Nullable Resource<Image> leatherLeggings();

        @Nullable Resource<Image> leatherLeggingsOverlay();

        @Nullable Resource<Image> light();

        @Nullable Resource<Image> light00();

        @Nullable Resource<Image> light01();

        @Nullable Resource<Image> light02();

        @Nullable Resource<Image> light03();

        @Nullable Resource<Image> light04();

        @Nullable Resource<Image> light05();

        @Nullable Resource<Image> light06();

        @Nullable Resource<Image> light07();

        @Nullable Resource<Image> light08();

        @Nullable Resource<Image> light09();

        @Nullable Resource<Image> light10();

        @Nullable Resource<Image> light11();

        @Nullable Resource<Image> light12();

        @Nullable Resource<Image> light13();

        @Nullable Resource<Image> light14();

        @Nullable Resource<Image> light15();

        @Nullable Resource<Image> lightBlueCandle();

        @Nullable Resource<Image> lightBlueDye();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayDye();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeDye();

        @Nullable Resource<Image> lingeringPotion();

        @Nullable Resource<Image> mace();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaDye();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> mangroveBoat();

        @Nullable Resource<Image> mangroveChestBoat();

        @Nullable Resource<Image> mangroveDoor();

        @Nullable Resource<Image> mangroveHangingSign();

        @Nullable Resource<Image> mangrovePropagule();

        @Nullable Resource<Image> mangroveSign();

        @Nullable Resource<Image> map();

        @Nullable Resource<Image> melonSeeds();

        @Nullable Resource<Image> melonSlice();

        @Nullable Resource<Image> milkBucket();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> minerPotterySherd();

        @Nullable Resource<Image> mojangBannerPattern();

        @Nullable Resource<Image> mournerPotterySherd();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> musicDisc11();

        @Nullable Resource<Image> musicDisc13();

        @Nullable Resource<Image> musicDisc5();

        @Nullable Resource<Image> musicDiscBlocks();

        @Nullable Resource<Image> musicDiscCat();

        @Nullable Resource<Image> musicDiscChirp();

        @Nullable Resource<Image> musicDiscFar();

        @Nullable Resource<Image> musicDiscMall();

        @Nullable Resource<Image> musicDiscMellohi();

        @Nullable Resource<Image> musicDiscOtherside();

        @Nullable Resource<Image> musicDiscPigstep();

        @Nullable Resource<Image> musicDiscRelic();

        @Nullable Resource<Image> musicDiscStal();

        @Nullable Resource<Image> musicDiscStrad();

        @Nullable Resource<Image> musicDiscWait();

        @Nullable Resource<Image> musicDiscWard();

        @Nullable Resource<Image> mutton();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> nautilusShell();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherSprouts();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> netheriteAxe();

        @Nullable Resource<Image> netheriteBoots();

        @Nullable Resource<Image> netheriteChestplate();

        @Nullable Resource<Image> netheriteHelmet();

        @Nullable Resource<Image> netheriteHoe();

        @Nullable Resource<Image> netheriteIngot();

        @Nullable Resource<Image> netheriteLeggings();

        @Nullable Resource<Image> netheritePickaxe();

        @Nullable Resource<Image> netheriteScrap();

        @Nullable Resource<Image> netheriteShovel();

        @Nullable Resource<Image> netheriteSword();

        @Nullable Resource<Image> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Image> oakBoat();

        @Nullable Resource<Image> oakChestBoat();

        @Nullable Resource<Image> oakDoor();

        @Nullable Resource<Image> oakHangingSign();

        @Nullable Resource<Image> oakSign();

        @Nullable Resource<Image> ominousBottle();

        @Nullable Resource<Image> ominousTrialKey();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeDye();

        @Nullable Resource<Image> oxidizedCopperDoor();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> phantomMembrane();

        @Nullable Resource<Image> piglinBannerPattern();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkDye();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pitcherPlant();

        @Nullable Resource<Image> pitcherPod();

        @Nullable Resource<Image> plentyPotterySherd();

        @Nullable Resource<Image> pointedDripstone();

        @Nullable Resource<Image> poisonousPotato();

        @Nullable Resource<Image> poppedChorusFruit();

        @Nullable Resource<Image> porkchop();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potion();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> powderSnowBucket();

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> prizePotterySherd();

        @Nullable Resource<Image> pufferfish();

        @Nullable Resource<Image> pufferfishBucket();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> pumpkinSeeds();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleDye();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbit();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Image> rawCopper();

        @Nullable Resource<Image> rawGold();

        @Nullable Resource<Image> rawIron();

        @Nullable Resource<Image> recoveryCompass00();

        @Nullable Resource<Image> recoveryCompass01();

        @Nullable Resource<Image> recoveryCompass02();

        @Nullable Resource<Image> recoveryCompass03();

        @Nullable Resource<Image> recoveryCompass04();

        @Nullable Resource<Image> recoveryCompass05();

        @Nullable Resource<Image> recoveryCompass06();

        @Nullable Resource<Image> recoveryCompass07();

        @Nullable Resource<Image> recoveryCompass08();

        @Nullable Resource<Image> recoveryCompass09();

        @Nullable Resource<Image> recoveryCompass10();

        @Nullable Resource<Image> recoveryCompass11();

        @Nullable Resource<Image> recoveryCompass12();

        @Nullable Resource<Image> recoveryCompass13();

        @Nullable Resource<Image> recoveryCompass14();

        @Nullable Resource<Image> recoveryCompass15();

        @Nullable Resource<Image> recoveryCompass16();

        @Nullable Resource<Image> recoveryCompass17();

        @Nullable Resource<Image> recoveryCompass18();

        @Nullable Resource<Image> recoveryCompass19();

        @Nullable Resource<Image> recoveryCompass20();

        @Nullable Resource<Image> recoveryCompass21();

        @Nullable Resource<Image> recoveryCompass22();

        @Nullable Resource<Image> recoveryCompass23();

        @Nullable Resource<Image> recoveryCompass24();

        @Nullable Resource<Image> recoveryCompass25();

        @Nullable Resource<Image> recoveryCompass26();

        @Nullable Resource<Image> recoveryCompass27();

        @Nullable Resource<Image> recoveryCompass28();

        @Nullable Resource<Image> recoveryCompass29();

        @Nullable Resource<Image> recoveryCompass30();

        @Nullable Resource<Image> recoveryCompass31();

        @Nullable Resource<Image> redCandle();

        @Nullable Resource<Image> redDye();

        @Nullable Resource<Image> redstone();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> salmon();

        @Nullable Resource<Image> salmonBucket();

        @Nullable Resource<Image> scrapePotterySherd();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> sheafPotterySherd();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> shelterPotterySherd();

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> skullBannerPattern();

        @Nullable Resource<Image> skullPotterySherd();

        @Nullable Resource<Image> slimeBall();

        @Nullable Resource<Image> snifferEgg();

        @Nullable Resource<Image> snortPotterySherd();

        @Nullable Resource<Image> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> soulCampfire();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> splashPotion();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> spruceChestBoat();

        @Nullable Resource<Image> spruceDoor();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> spruceSign();

        @Nullable Resource<Image> spyglass();

        @Nullable Resource<Image> spyglassModel();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> structureVoid();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> sugarCane();

        @Nullable Resource<Image> suspiciousStew();

        @Nullable Resource<Image> sweetBerries();

        @Nullable Resource<Image> tadpoleBucket();

        @Nullable Resource<Image> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> tntMinecart();

        @Nullable Resource<Image> torchflowerSeeds();

        @Nullable Resource<Image> totemOfUndying();

        @Nullable Resource<Image> trialKey();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tropicalFish();

        @Nullable Resource<Image> tropicalFishBucket();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleHelmet();

        @Nullable Resource<Image> turtleScute();

        @Nullable Resource<Image> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> warpedDoor();

        @Nullable Resource<Image> warpedFungusOnAStick();

        @Nullable Resource<Image> warpedHangingSign();

        @Nullable Resource<Image> warpedSign();

        @Nullable Resource<Image> waterBucket();

        @Nullable Resource<Image> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> weatheredCopperDoor();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> wheatSeeds();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteDye();

        @Nullable Resource<Image> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> windCharge();

        @Nullable Resource<Image> wolfArmor();

        @Nullable Resource<Image> wolfArmorOverlay();

        @Nullable Resource<Image> woodenAxe();

        @Nullable Resource<Image> woodenHoe();

        @Nullable Resource<Image> woodenPickaxe();

        @Nullable Resource<Image> woodenShovel();

        @Nullable Resource<Image> woodenSword();

        @Nullable Resource<Image> writableBook();

        @Nullable Resource<Image> writtenBook();

        @Nullable Resource<Image> yellowCandle();

        @Nullable Resource<Image> yellowDye();

    }

    @ApiStatus.NonExtendable
    interface ImagesMap {

        @Nullable Resource<Image> decorationsBlackBanner();

        @Nullable Resource<Image> decorationsBlueBanner();

        @Nullable Resource<Image> decorationsBlueMarker();

        @Nullable Resource<Image> decorationsBrownBanner();

        @Nullable Resource<Image> decorationsCyanBanner();

        @Nullable Resource<Image> decorationsDesertVillage();

        @Nullable Resource<Image> decorationsFrame();

        @Nullable Resource<Image> decorationsGrayBanner();

        @Nullable Resource<Image> decorationsGreenBanner();

        @Nullable Resource<Image> decorationsJungleTemple();

        @Nullable Resource<Image> decorationsLightBlueBanner();

        @Nullable Resource<Image> decorationsLightGrayBanner();

        @Nullable Resource<Image> decorationsLimeBanner();

        @Nullable Resource<Image> decorationsMagentaBanner();

        @Nullable Resource<Image> decorationsOceanMonument();

        @Nullable Resource<Image> decorationsOrangeBanner();

        @Nullable Resource<Image> decorationsPinkBanner();

        @Nullable Resource<Image> decorationsPlainsVillage();

        @Nullable Resource<Image> decorationsPlayer();

        @Nullable Resource<Image> decorationsPlayerOffLimits();

        @Nullable Resource<Image> decorationsPlayerOffMap();

        @Nullable Resource<Image> decorationsPurpleBanner();

        @Nullable Resource<Image> decorationsRedBanner();

        @Nullable Resource<Image> decorationsRedMarker();

        @Nullable Resource<Image> decorationsRedX();

        @Nullable Resource<Image> decorationsSavannaVillage();

        @Nullable Resource<Image> decorationsSnowyVillage();

        @Nullable Resource<Image> decorationsSwampHut();

        @Nullable Resource<Image> decorationsTaigaVillage();

        @Nullable Resource<Image> decorationsTargetPoint();

        @Nullable Resource<Image> decorationsTargetX();

        @Nullable Resource<Image> decorationsTrialChambers();

        @Nullable Resource<Image> decorationsWhiteBanner();

        @Nullable Resource<Image> decorationsWoodlandMansion();

        @Nullable Resource<Image> decorationsYellowBanner();

        @Nullable Resource<Image> mapBackground();

        @Nullable Resource<Image> mapBackgroundCheckerboard();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc extends Minecraft1194Platform.ImagesMisc {

        @Nullable Resource<Image> creditsVignette();

    }

    @ApiStatus.NonExtendable
    interface ImagesMobEffect extends Minecraft1190Platform.ImagesMobEffect {

        @Nullable Resource<Image> badOmen121();

        @Nullable Resource<Image> infested();

        @Nullable Resource<Image> oozing();

        @Nullable Resource<Image> raidOmen();

        @Nullable Resource<Image> trialOmen();

        @Nullable Resource<Image> weaving();

        @Nullable Resource<Image> windCharged();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle extends Minecraft1203Platform.ImagesParticle {

        @Nullable Resource<Image> infested();

        @Nullable Resource<Image> ominousSpawning();

        @Nullable Resource<Image> raidOmen();

        @Nullable Resource<Image> smallGust0();

        @Nullable Resource<Image> smallGust1();

        @Nullable Resource<Image> smallGust2();

        @Nullable Resource<Image> smallGust3();

        @Nullable Resource<Image> smallGust4();

        @Nullable Resource<Image> smallGust5();

        @Nullable Resource<Image> smallGust6();

        @Nullable Resource<Image> trialOmen();

        @Nullable Resource<Image> trialSpawnerDetectionOminous0();

        @Nullable Resource<Image> trialSpawnerDetectionOminous1();

        @Nullable Resource<Image> trialSpawnerDetectionOminous2();

        @Nullable Resource<Image> trialSpawnerDetectionOminous3();

        @Nullable Resource<Image> trialSpawnerDetectionOminous4();

        @Nullable Resource<Image> vaultConnection();

    }

    @ApiStatus.NonExtendable
    interface ImagesTrims extends Minecraft1200Platform.ImagesTrims {

        @Nullable Resource<Image> modelsArmorBolt();

        @Nullable Resource<Image> modelsArmorBoltLeggings();

        @Nullable Resource<Image> modelsArmorFlow();

        @Nullable Resource<Image> modelsArmorFlowLeggings();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1203Platform.ModelsBlock {

        @Nullable Resource<Model> heavyCore();

        @Nullable Resource<Model> templateVault();

        @Nullable Resource<Model> trialSpawnerActiveOminous();

        @Nullable Resource<Model> trialSpawnerEjectingRewardOminous();

        @Nullable Resource<Model> trialSpawnerInactiveOminous();

        @Nullable Resource<Model> vault();

        @Nullable Resource<Model> vaultActive();

        @Nullable Resource<Model> vaultActiveOminous();

        @Nullable Resource<Model> vaultEjectingReward();

        @Nullable Resource<Model> vaultEjectingRewardOminous();

        @Nullable Resource<Model> vaultOminous();

        @Nullable Resource<Model> vaultUnlocking();

        @Nullable Resource<Model> vaultUnlockingOminous();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaChestBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaFence();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaTrapdoor();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allaySpawnEgg();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBlock();

        @Nullable Resource<Model> amethystBud();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> amethystShard();

        @Nullable Resource<Model> ancientDebris();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSlab();

        @Nullable Resource<Model> andesiteStairs();

        @Nullable Resource<Model> andesiteWall();

        @Nullable Resource<Model> anglerPotterySherd();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> archerPotterySherd();

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> armadilloSpawnEgg();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> armsUpPotterySherd();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> axolotlBucket();

        @Nullable Resource<Model> axolotlSpawnEgg();

        @Nullable Resource<Model> azalea();

        @Nullable Resource<Model> azaleaLeaves();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> bamboo();

        @Nullable Resource<Model> bambooBlock();

        @Nullable Resource<Model> bambooButton();

        @Nullable Resource<Model> bambooChestRaft();

        @Nullable Resource<Model> bambooDoor();

        @Nullable Resource<Model> bambooFence();

        @Nullable Resource<Model> bambooFenceGate();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooMosaic();

        @Nullable Resource<Model> bambooMosaicSlab();

        @Nullable Resource<Model> bambooMosaicStairs();

        @Nullable Resource<Model> bambooPlanks();

        @Nullable Resource<Model> bambooPressurePlate();

        @Nullable Resource<Model> bambooRaft();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooTrapdoor();

        @Nullable Resource<Model> barrel();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> basalt();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beeNest();

        @Nullable Resource<Model> beeSpawnEgg();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beehive();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> bell();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchChestBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchFence();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchTrapdoor();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackBanner();

        @Nullable Resource<Model> blackBed();

        @Nullable Resource<Model> blackCandle();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackDye();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blackstone();

        @Nullable Resource<Model> blackstoneSlab();

        @Nullable Resource<Model> blackstoneStairs();

        @Nullable Resource<Model> blackstoneWall();

        @Nullable Resource<Model> bladePotterySherd();

        @Nullable Resource<Model> blastFurnace();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> blueBanner();

        @Nullable Resource<Model> blueBed();

        @Nullable Resource<Model> blueCandle();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueDye();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> blueIce();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> boggedSpawnEgg();

        @Nullable Resource<Model> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralBlock();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> breezeRod();

        @Nullable Resource<Model> breezeSpawnEgg();

        @Nullable Resource<Model> brewerPotterySherd();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brickWall();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brokenElytra();

        @Nullable Resource<Model> brownBanner();

        @Nullable Resource<Model> brownBed();

        @Nullable Resource<Model> brownCandle();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownDye();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> buddingAmethyst();

        @Nullable Resource<Model> bundle();

        @Nullable Resource<Model> bundleFilled();

        @Nullable Resource<Model> burnPotterySherd();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> calcite();

        @Nullable Resource<Model> calibratedSculkSensor();

        @Nullable Resource<Model> camelSpawnEgg();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> candle();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cartographyTable();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> catSpawnEgg();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

        @Nullable Resource<Model> chain();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainmailBoots();

        @Nullable Resource<Model> chainmailBootsAmethystTrim();

        @Nullable Resource<Model> chainmailBootsCopperTrim();

        @Nullable Resource<Model> chainmailBootsDiamondTrim();

        @Nullable Resource<Model> chainmailBootsEmeraldTrim();

        @Nullable Resource<Model> chainmailBootsGoldTrim();

        @Nullable Resource<Model> chainmailBootsIronTrim();

        @Nullable Resource<Model> chainmailBootsLapisTrim();

        @Nullable Resource<Model> chainmailBootsNetheriteTrim();

        @Nullable Resource<Model> chainmailBootsQuartzTrim();

        @Nullable Resource<Model> chainmailBootsRedstoneTrim();

        @Nullable Resource<Model> chainmailChestplate();

        @Nullable Resource<Model> chainmailChestplateAmethystTrim();

        @Nullable Resource<Model> chainmailChestplateCopperTrim();

        @Nullable Resource<Model> chainmailChestplateDiamondTrim();

        @Nullable Resource<Model> chainmailChestplateEmeraldTrim();

        @Nullable Resource<Model> chainmailChestplateGoldTrim();

        @Nullable Resource<Model> chainmailChestplateIronTrim();

        @Nullable Resource<Model> chainmailChestplateLapisTrim();

        @Nullable Resource<Model> chainmailChestplateNetheriteTrim();

        @Nullable Resource<Model> chainmailChestplateQuartzTrim();

        @Nullable Resource<Model> chainmailChestplateRedstoneTrim();

        @Nullable Resource<Model> chainmailHelmet();

        @Nullable Resource<Model> chainmailHelmetAmethystTrim();

        @Nullable Resource<Model> chainmailHelmetCopperTrim();

        @Nullable Resource<Model> chainmailHelmetDiamondTrim();

        @Nullable Resource<Model> chainmailHelmetEmeraldTrim();

        @Nullable Resource<Model> chainmailHelmetGoldTrim();

        @Nullable Resource<Model> chainmailHelmetIronTrim();

        @Nullable Resource<Model> chainmailHelmetLapisTrim();

        @Nullable Resource<Model> chainmailHelmetNetheriteTrim();

        @Nullable Resource<Model> chainmailHelmetQuartzTrim();

        @Nullable Resource<Model> chainmailHelmetRedstoneTrim();

        @Nullable Resource<Model> chainmailLeggings();

        @Nullable Resource<Model> chainmailLeggingsAmethystTrim();

        @Nullable Resource<Model> chainmailLeggingsCopperTrim();

        @Nullable Resource<Model> chainmailLeggingsDiamondTrim();

        @Nullable Resource<Model> chainmailLeggingsEmeraldTrim();

        @Nullable Resource<Model> chainmailLeggingsGoldTrim();

        @Nullable Resource<Model> chainmailLeggingsIronTrim();

        @Nullable Resource<Model> chainmailLeggingsLapisTrim();

        @Nullable Resource<Model> chainmailLeggingsNetheriteTrim();

        @Nullable Resource<Model> chainmailLeggingsQuartzTrim();

        @Nullable Resource<Model> chainmailLeggingsRedstoneTrim();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> cherryBoat();

        @Nullable Resource<Model> cherryButton();

        @Nullable Resource<Model> cherryChestBoat();

        @Nullable Resource<Model> cherryDoor();

        @Nullable Resource<Model> cherryFence();

        @Nullable Resource<Model> cherryFenceGate();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherryLeaves();

        @Nullable Resource<Model> cherryLog();

        @Nullable Resource<Model> cherryPlanks();

        @Nullable Resource<Model> cherryPressurePlate();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> cherrySlab();

        @Nullable Resource<Model> cherryStairs();

        @Nullable Resource<Model> cherryTrapdoor();

        @Nullable Resource<Model> cherryWood();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledBookshelf();

        @Nullable Resource<Model> chiseledCopper();

        @Nullable Resource<Model> chiseledDeepslate();

        @Nullable Resource<Model> chiseledNetherBricks();

        @Nullable Resource<Model> chiseledPolishedBlackstone();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chiseledTuff();

        @Nullable Resource<Model> chiseledTuffBricks();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock();

        @Nullable Resource<Model> clock01();

        @Nullable Resource<Model> clock02();

        @Nullable Resource<Model> clock03();

        @Nullable Resource<Model> clock04();

        @Nullable Resource<Model> clock05();

        @Nullable Resource<Model> clock06();

        @Nullable Resource<Model> clock07();

        @Nullable Resource<Model> clock08();

        @Nullable Resource<Model> clock09();

        @Nullable Resource<Model> clock10();

        @Nullable Resource<Model> clock11();

        @Nullable Resource<Model> clock12();

        @Nullable Resource<Model> clock13();

        @Nullable Resource<Model> clock14();

        @Nullable Resource<Model> clock15();

        @Nullable Resource<Model> clock16();

        @Nullable Resource<Model> clock17();

        @Nullable Resource<Model> clock18();

        @Nullable Resource<Model> clock19();

        @Nullable Resource<Model> clock20();

        @Nullable Resource<Model> clock21();

        @Nullable Resource<Model> clock22();

        @Nullable Resource<Model> clock23();

        @Nullable Resource<Model> clock24();

        @Nullable Resource<Model> clock25();

        @Nullable Resource<Model> clock26();

        @Nullable Resource<Model> clock27();

        @Nullable Resource<Model> clock28();

        @Nullable Resource<Model> clock29();

        @Nullable Resource<Model> clock30();

        @Nullable Resource<Model> clock31();

        @Nullable Resource<Model> clock32();

        @Nullable Resource<Model> clock33();

        @Nullable Resource<Model> clock34();

        @Nullable Resource<Model> clock35();

        @Nullable Resource<Model> clock36();

        @Nullable Resource<Model> clock37();

        @Nullable Resource<Model> clock38();

        @Nullable Resource<Model> clock39();

        @Nullable Resource<Model> clock40();

        @Nullable Resource<Model> clock41();

        @Nullable Resource<Model> clock42();

        @Nullable Resource<Model> clock43();

        @Nullable Resource<Model> clock44();

        @Nullable Resource<Model> clock45();

        @Nullable Resource<Model> clock46();

        @Nullable Resource<Model> clock47();

        @Nullable Resource<Model> clock48();

        @Nullable Resource<Model> clock49();

        @Nullable Resource<Model> clock50();

        @Nullable Resource<Model> clock51();

        @Nullable Resource<Model> clock52();

        @Nullable Resource<Model> clock53();

        @Nullable Resource<Model> clock54();

        @Nullable Resource<Model> clock55();

        @Nullable Resource<Model> clock56();

        @Nullable Resource<Model> clock57();

        @Nullable Resource<Model> clock58();

        @Nullable Resource<Model> clock59();

        @Nullable Resource<Model> clock60();

        @Nullable Resource<Model> clock61();

        @Nullable Resource<Model> clock62();

        @Nullable Resource<Model> clock63();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> cobbledDeepslate();

        @Nullable Resource<Model> cobbledDeepslateSlab();

        @Nullable Resource<Model> cobbledDeepslateStairs();

        @Nullable Resource<Model> cobbledDeepslateWall();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobblestoneWall();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaBeans();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> codBucket();

        @Nullable Resource<Model> codSpawnEgg();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> compass();

        @Nullable Resource<Model> compass00();

        @Nullable Resource<Model> compass01();

        @Nullable Resource<Model> compass02();

        @Nullable Resource<Model> compass03();

        @Nullable Resource<Model> compass04();

        @Nullable Resource<Model> compass05();

        @Nullable Resource<Model> compass06();

        @Nullable Resource<Model> compass07();

        @Nullable Resource<Model> compass08();

        @Nullable Resource<Model> compass09();

        @Nullable Resource<Model> compass10();

        @Nullable Resource<Model> compass11();

        @Nullable Resource<Model> compass12();

        @Nullable Resource<Model> compass13();

        @Nullable Resource<Model> compass14();

        @Nullable Resource<Model> compass15();

        @Nullable Resource<Model> compass17();

        @Nullable Resource<Model> compass18();

        @Nullable Resource<Model> compass19();

        @Nullable Resource<Model> compass20();

        @Nullable Resource<Model> compass21();

        @Nullable Resource<Model> compass22();

        @Nullable Resource<Model> compass23();

        @Nullable Resource<Model> compass24();

        @Nullable Resource<Model> compass25();

        @Nullable Resource<Model> compass26();

        @Nullable Resource<Model> compass27();

        @Nullable Resource<Model> compass28();

        @Nullable Resource<Model> compass29();

        @Nullable Resource<Model> compass30();

        @Nullable Resource<Model> compass31();

        @Nullable Resource<Model> composter();

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperDoor();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperIngot();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTrapdoor();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> crackedDeepslateBricks();

        @Nullable Resource<Model> crackedDeepslateTiles();

        @Nullable Resource<Model> crackedNetherBricks();

        @Nullable Resource<Model> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> crafter();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> creeperBannerPattern();

        @Nullable Resource<Model> creeperHead();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> crimsonButton();

        @Nullable Resource<Model> crimsonDoor();

        @Nullable Resource<Model> crimsonFence();

        @Nullable Resource<Model> crimsonFenceGate();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonHyphae();

        @Nullable Resource<Model> crimsonNylium();

        @Nullable Resource<Model> crimsonPlanks();

        @Nullable Resource<Model> crimsonPressurePlate();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crimsonSlab();

        @Nullable Resource<Model> crimsonStairs();

        @Nullable Resource<Model> crimsonStem();

        @Nullable Resource<Model> crimsonTrapdoor();

        @Nullable Resource<Model> crossbow();

        @Nullable Resource<Model> crossbowArrow();

        @Nullable Resource<Model> crossbowFirework();

        @Nullable Resource<Model> crossbowPulling0();

        @Nullable Resource<Model> crossbowPulling1();

        @Nullable Resource<Model> crossbowPulling2();

        @Nullable Resource<Model> cryingObsidian();

        @Nullable Resource<Model> cutCopper();

        @Nullable Resource<Model> cutCopperSlab();

        @Nullable Resource<Model> cutCopperStairs();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutRedSandstoneSlab();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> cutSandstoneSlab();

        @Nullable Resource<Model> cyanBanner();

        @Nullable Resource<Model> cyanBed();

        @Nullable Resource<Model> cyanCandle();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanConcrete();

        @Nullable Resource<Model> cyanConcretePowder();

        @Nullable Resource<Model> cyanDye();

        @Nullable Resource<Model> cyanGlazedTerracotta();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> cyanTerracotta();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> damagedAnvil();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> dangerPotterySherd();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakButton();

        @Nullable Resource<Model> darkOakChestBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakFence();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakTrapdoor();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> darkPrismarineSlab();

        @Nullable Resource<Model> darkPrismarineStairs();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> deepslate();

        @Nullable Resource<Model> deepslateBrickSlab();

        @Nullable Resource<Model> deepslateBrickStairs();

        @Nullable Resource<Model> deepslateBrickWall();

        @Nullable Resource<Model> deepslateBricks();

        @Nullable Resource<Model> deepslateCoalOre();

        @Nullable Resource<Model> deepslateCopperOre();

        @Nullable Resource<Model> deepslateDiamondOre();

        @Nullable Resource<Model> deepslateEmeraldOre();

        @Nullable Resource<Model> deepslateGoldOre();

        @Nullable Resource<Model> deepslateIronOre();

        @Nullable Resource<Model> deepslateLapisOre();

        @Nullable Resource<Model> deepslateRedstoneOre();

        @Nullable Resource<Model> deepslateTileSlab();

        @Nullable Resource<Model> deepslateTileStairs();

        @Nullable Resource<Model> deepslateTileWall();

        @Nullable Resource<Model> deepslateTiles();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondBootsAmethystTrim();

        @Nullable Resource<Model> diamondBootsCopperTrim();

        @Nullable Resource<Model> diamondBootsDiamondDarkerTrim();

        @Nullable Resource<Model> diamondBootsEmeraldTrim();

        @Nullable Resource<Model> diamondBootsGoldTrim();

        @Nullable Resource<Model> diamondBootsIronTrim();

        @Nullable Resource<Model> diamondBootsLapisTrim();

        @Nullable Resource<Model> diamondBootsNetheriteTrim();

        @Nullable Resource<Model> diamondBootsQuartzTrim();

        @Nullable Resource<Model> diamondBootsRedstoneTrim();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondChestplateAmethystTrim();

        @Nullable Resource<Model> diamondChestplateCopperTrim();

        @Nullable Resource<Model> diamondChestplateDiamondDarkerTrim();

        @Nullable Resource<Model> diamondChestplateEmeraldTrim();

        @Nullable Resource<Model> diamondChestplateGoldTrim();

        @Nullable Resource<Model> diamondChestplateIronTrim();

        @Nullable Resource<Model> diamondChestplateLapisTrim();

        @Nullable Resource<Model> diamondChestplateNetheriteTrim();

        @Nullable Resource<Model> diamondChestplateQuartzTrim();

        @Nullable Resource<Model> diamondChestplateRedstoneTrim();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHelmetAmethystTrim();

        @Nullable Resource<Model> diamondHelmetCopperTrim();

        @Nullable Resource<Model> diamondHelmetDiamondDarkerTrim();

        @Nullable Resource<Model> diamondHelmetEmeraldTrim();

        @Nullable Resource<Model> diamondHelmetGoldTrim();

        @Nullable Resource<Model> diamondHelmetIronTrim();

        @Nullable Resource<Model> diamondHelmetLapisTrim();

        @Nullable Resource<Model> diamondHelmetNetheriteTrim();

        @Nullable Resource<Model> diamondHelmetQuartzTrim();

        @Nullable Resource<Model> diamondHelmetRedstoneTrim();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondLeggingsAmethystTrim();

        @Nullable Resource<Model> diamondLeggingsCopperTrim();

        @Nullable Resource<Model> diamondLeggingsDiamondDarkerTrim();

        @Nullable Resource<Model> diamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> diamondLeggingsGoldTrim();

        @Nullable Resource<Model> diamondLeggingsIronTrim();

        @Nullable Resource<Model> diamondLeggingsLapisTrim();

        @Nullable Resource<Model> diamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> diamondLeggingsQuartzTrim();

        @Nullable Resource<Model> diamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSlab();

        @Nullable Resource<Model> dioriteStairs();

        @Nullable Resource<Model> dioriteWall();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dirtPath();

        @Nullable Resource<Model> discFragment5();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dolphinSpawnEgg();

        @Nullable Resource<Model> donkeySpawnEgg();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> drownedSpawnEgg();

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> echoShard();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elderGuardianSpawnEgg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantedGoldenApple();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> endStoneBrickSlab();

        @Nullable Resource<Model> endStoneBrickStairs();

        @Nullable Resource<Model> endStoneBrickWall();

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> endermiteSpawnEgg();

        @Nullable Resource<Model> evokerSpawnEgg();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> explorerPotterySherd();

        @Nullable Resource<Model> exposedChiseledCopper();

        @Nullable Resource<Model> exposedCopper();

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperDoor();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperTrapdoor();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralBlock();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> flowBannerPattern();

        @Nullable Resource<Model> flowPotterySherd();

        @Nullable Resource<Model> flowerBannerPattern();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> floweringAzalea();

        @Nullable Resource<Model> floweringAzaleaLeaves();

        @Nullable Resource<Model> foxSpawnEgg();

        @Nullable Resource<Model> friendPotterySherd();

        @Nullable Resource<Model> frogSpawnEgg();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> gildedBlackstone();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> globeBannerPattern();

        @Nullable Resource<Model> glowBerries();

        @Nullable Resource<Model> glowInkSac();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowSquidSpawnEgg();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goatHorn();

        @Nullable Resource<Model> goatSpawnEgg();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenBootsAmethystTrim();

        @Nullable Resource<Model> goldenBootsCopperTrim();

        @Nullable Resource<Model> goldenBootsDiamondTrim();

        @Nullable Resource<Model> goldenBootsEmeraldTrim();

        @Nullable Resource<Model> goldenBootsGoldDarkerTrim();

        @Nullable Resource<Model> goldenBootsIronTrim();

        @Nullable Resource<Model> goldenBootsLapisTrim();

        @Nullable Resource<Model> goldenBootsNetheriteTrim();

        @Nullable Resource<Model> goldenBootsQuartzTrim();

        @Nullable Resource<Model> goldenBootsRedstoneTrim();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenChestplateAmethystTrim();

        @Nullable Resource<Model> goldenChestplateCopperTrim();

        @Nullable Resource<Model> goldenChestplateDiamondTrim();

        @Nullable Resource<Model> goldenChestplateEmeraldTrim();

        @Nullable Resource<Model> goldenChestplateGoldDarkerTrim();

        @Nullable Resource<Model> goldenChestplateIronTrim();

        @Nullable Resource<Model> goldenChestplateLapisTrim();

        @Nullable Resource<Model> goldenChestplateNetheriteTrim();

        @Nullable Resource<Model> goldenChestplateQuartzTrim();

        @Nullable Resource<Model> goldenChestplateRedstoneTrim();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHelmetAmethystTrim();

        @Nullable Resource<Model> goldenHelmetCopperTrim();

        @Nullable Resource<Model> goldenHelmetDiamondTrim();

        @Nullable Resource<Model> goldenHelmetEmeraldTrim();

        @Nullable Resource<Model> goldenHelmetGoldDarkerTrim();

        @Nullable Resource<Model> goldenHelmetIronTrim();

        @Nullable Resource<Model> goldenHelmetLapisTrim();

        @Nullable Resource<Model> goldenHelmetNetheriteTrim();

        @Nullable Resource<Model> goldenHelmetQuartzTrim();

        @Nullable Resource<Model> goldenHelmetRedstoneTrim();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenLeggingsAmethystTrim();

        @Nullable Resource<Model> goldenLeggingsCopperTrim();

        @Nullable Resource<Model> goldenLeggingsDiamondTrim();

        @Nullable Resource<Model> goldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> goldenLeggingsGoldDarkerTrim();

        @Nullable Resource<Model> goldenLeggingsIronTrim();

        @Nullable Resource<Model> goldenLeggingsLapisTrim();

        @Nullable Resource<Model> goldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> goldenLeggingsQuartzTrim();

        @Nullable Resource<Model> goldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSlab();

        @Nullable Resource<Model> graniteStairs();

        @Nullable Resource<Model> graniteWall();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayBanner();

        @Nullable Resource<Model> grayBed();

        @Nullable Resource<Model> grayCandle();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayConcrete();

        @Nullable Resource<Model> grayConcretePowder();

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayGlazedTerracotta();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> grayTerracotta();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenBanner();

        @Nullable Resource<Model> greenBed();

        @Nullable Resource<Model> greenCandle();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> grindstone();

        @Nullable Resource<Model> guardianSpawnEgg();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> gusterBannerPattern();

        @Nullable Resource<Model> gusterPotterySherd();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldMace();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heartPotterySherd();

        @Nullable Resource<Model> heartbreakPotterySherd();

        @Nullable Resource<Model> heavyCore();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hoglinSpawnEgg();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> honeycombBlock();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralBlock();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> howlPotterySherd();

        @Nullable Resource<Model> huskSpawnEgg();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> infestedChiseledStoneBricks();

        @Nullable Resource<Model> infestedCobblestone();

        @Nullable Resource<Model> infestedCrackedStoneBricks();

        @Nullable Resource<Model> infestedDeepslate();

        @Nullable Resource<Model> infestedMossyStoneBricks();

        @Nullable Resource<Model> infestedStone();

        @Nullable Resource<Model> infestedStoneBricks();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironBootsAmethystTrim();

        @Nullable Resource<Model> ironBootsCopperTrim();

        @Nullable Resource<Model> ironBootsDiamondTrim();

        @Nullable Resource<Model> ironBootsEmeraldTrim();

        @Nullable Resource<Model> ironBootsGoldTrim();

        @Nullable Resource<Model> ironBootsIronDarkerTrim();

        @Nullable Resource<Model> ironBootsLapisTrim();

        @Nullable Resource<Model> ironBootsNetheriteTrim();

        @Nullable Resource<Model> ironBootsQuartzTrim();

        @Nullable Resource<Model> ironBootsRedstoneTrim();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironChestplateAmethystTrim();

        @Nullable Resource<Model> ironChestplateCopperTrim();

        @Nullable Resource<Model> ironChestplateDiamondTrim();

        @Nullable Resource<Model> ironChestplateEmeraldTrim();

        @Nullable Resource<Model> ironChestplateGoldTrim();

        @Nullable Resource<Model> ironChestplateIronDarkerTrim();

        @Nullable Resource<Model> ironChestplateLapisTrim();

        @Nullable Resource<Model> ironChestplateNetheriteTrim();

        @Nullable Resource<Model> ironChestplateQuartzTrim();

        @Nullable Resource<Model> ironChestplateRedstoneTrim();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHelmetAmethystTrim();

        @Nullable Resource<Model> ironHelmetCopperTrim();

        @Nullable Resource<Model> ironHelmetDiamondTrim();

        @Nullable Resource<Model> ironHelmetEmeraldTrim();

        @Nullable Resource<Model> ironHelmetGoldTrim();

        @Nullable Resource<Model> ironHelmetIronDarkerTrim();

        @Nullable Resource<Model> ironHelmetLapisTrim();

        @Nullable Resource<Model> ironHelmetNetheriteTrim();

        @Nullable Resource<Model> ironHelmetQuartzTrim();

        @Nullable Resource<Model> ironHelmetRedstoneTrim();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironLeggingsAmethystTrim();

        @Nullable Resource<Model> ironLeggingsCopperTrim();

        @Nullable Resource<Model> ironLeggingsDiamondTrim();

        @Nullable Resource<Model> ironLeggingsEmeraldTrim();

        @Nullable Resource<Model> ironLeggingsGoldTrim();

        @Nullable Resource<Model> ironLeggingsIronDarkerTrim();

        @Nullable Resource<Model> ironLeggingsLapisTrim();

        @Nullable Resource<Model> ironLeggingsNetheriteTrim();

        @Nullable Resource<Model> ironLeggingsQuartzTrim();

        @Nullable Resource<Model> ironLeggingsRedstoneTrim();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> ironTrapdoor();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jigsaw();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleChestBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleFence();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleTrapdoor();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

        @Nullable Resource<Model> leatherBootsAmethystTrim();

        @Nullable Resource<Model> leatherBootsCopperTrim();

        @Nullable Resource<Model> leatherBootsDiamondTrim();

        @Nullable Resource<Model> leatherBootsEmeraldTrim();

        @Nullable Resource<Model> leatherBootsGoldTrim();

        @Nullable Resource<Model> leatherBootsIronTrim();

        @Nullable Resource<Model> leatherBootsLapisTrim();

        @Nullable Resource<Model> leatherBootsNetheriteTrim();

        @Nullable Resource<Model> leatherBootsQuartzTrim();

        @Nullable Resource<Model> leatherBootsRedstoneTrim();

        @Nullable Resource<Model> leatherChestplate();

        @Nullable Resource<Model> leatherChestplateAmethystTrim();

        @Nullable Resource<Model> leatherChestplateCopperTrim();

        @Nullable Resource<Model> leatherChestplateDiamondTrim();

        @Nullable Resource<Model> leatherChestplateEmeraldTrim();

        @Nullable Resource<Model> leatherChestplateGoldTrim();

        @Nullable Resource<Model> leatherChestplateIronTrim();

        @Nullable Resource<Model> leatherChestplateLapisTrim();

        @Nullable Resource<Model> leatherChestplateNetheriteTrim();

        @Nullable Resource<Model> leatherChestplateQuartzTrim();

        @Nullable Resource<Model> leatherChestplateRedstoneTrim();

        @Nullable Resource<Model> leatherHelmet();

        @Nullable Resource<Model> leatherHelmetAmethystTrim();

        @Nullable Resource<Model> leatherHelmetCopperTrim();

        @Nullable Resource<Model> leatherHelmetDiamondTrim();

        @Nullable Resource<Model> leatherHelmetEmeraldTrim();

        @Nullable Resource<Model> leatherHelmetGoldTrim();

        @Nullable Resource<Model> leatherHelmetIronTrim();

        @Nullable Resource<Model> leatherHelmetLapisTrim();

        @Nullable Resource<Model> leatherHelmetNetheriteTrim();

        @Nullable Resource<Model> leatherHelmetQuartzTrim();

        @Nullable Resource<Model> leatherHelmetRedstoneTrim();

        @Nullable Resource<Model> leatherHorseArmor();

        @Nullable Resource<Model> leatherLeggings();

        @Nullable Resource<Model> leatherLeggingsAmethystTrim();

        @Nullable Resource<Model> leatherLeggingsCopperTrim();

        @Nullable Resource<Model> leatherLeggingsDiamondTrim();

        @Nullable Resource<Model> leatherLeggingsEmeraldTrim();

        @Nullable Resource<Model> leatherLeggingsGoldTrim();

        @Nullable Resource<Model> leatherLeggingsIronTrim();

        @Nullable Resource<Model> leatherLeggingsLapisTrim();

        @Nullable Resource<Model> leatherLeggingsNetheriteTrim();

        @Nullable Resource<Model> leatherLeggingsQuartzTrim();

        @Nullable Resource<Model> leatherLeggingsRedstoneTrim();

        @Nullable Resource<Model> lectern();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> light();

        @Nullable Resource<Model> light00();

        @Nullable Resource<Model> light01();

        @Nullable Resource<Model> light02();

        @Nullable Resource<Model> light03();

        @Nullable Resource<Model> light04();

        @Nullable Resource<Model> light05();

        @Nullable Resource<Model> light06();

        @Nullable Resource<Model> light07();

        @Nullable Resource<Model> light08();

        @Nullable Resource<Model> light09();

        @Nullable Resource<Model> light10();

        @Nullable Resource<Model> light11();

        @Nullable Resource<Model> light12();

        @Nullable Resource<Model> light13();

        @Nullable Resource<Model> light14();

        @Nullable Resource<Model> light15();

        @Nullable Resource<Model> lightBlueBanner();

        @Nullable Resource<Model> lightBlueBed();

        @Nullable Resource<Model> lightBlueCandle();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueConcrete();

        @Nullable Resource<Model> lightBlueConcretePowder();

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueGlazedTerracotta();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightBlueTerracotta();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightGrayBanner();

        @Nullable Resource<Model> lightGrayBed();

        @Nullable Resource<Model> lightGrayCandle();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> lightGrayConcrete();

        @Nullable Resource<Model> lightGrayConcretePowder();

        @Nullable Resource<Model> lightGrayDye();

        @Nullable Resource<Model> lightGrayGlazedTerracotta();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlass();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lightGrayTerracotta();

        @Nullable Resource<Model> lightGrayWool();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> lightningRod();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBanner();

        @Nullable Resource<Model> limeBed();

        @Nullable Resource<Model> limeCandle();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeConcrete();

        @Nullable Resource<Model> limeConcretePowder();

        @Nullable Resource<Model> limeDye();

        @Nullable Resource<Model> limeGlazedTerracotta();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> limeTerracotta();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> lingeringPotion();

        @Nullable Resource<Model> llamaSpawnEgg();

        @Nullable Resource<Model> lodestone();

        @Nullable Resource<Model> loom();

        @Nullable Resource<Model> mace();

        @Nullable Resource<Model> magentaBanner();

        @Nullable Resource<Model> magentaBed();

        @Nullable Resource<Model> magentaCandle();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaConcrete();

        @Nullable Resource<Model> magentaConcretePowder();

        @Nullable Resource<Model> magentaDye();

        @Nullable Resource<Model> magentaGlazedTerracotta();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magentaTerracotta();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magmaBlock();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> magmaCubeSpawnEgg();

        @Nullable Resource<Model> mangroveBoat();

        @Nullable Resource<Model> mangroveButton();

        @Nullable Resource<Model> mangroveChestBoat();

        @Nullable Resource<Model> mangroveDoor();

        @Nullable Resource<Model> mangroveFence();

        @Nullable Resource<Model> mangroveFenceGate();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangroveLeaves();

        @Nullable Resource<Model> mangroveLog();

        @Nullable Resource<Model> mangrovePlanks();

        @Nullable Resource<Model> mangrovePressurePlate();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangroveRoots();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> mangroveSlab();

        @Nullable Resource<Model> mangroveStairs();

        @Nullable Resource<Model> mangroveTrapdoor();

        @Nullable Resource<Model> mangroveWood();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> minerPotterySherd();

        @Nullable Resource<Model> mojangBannerPattern();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> mossBlock();

        @Nullable Resource<Model> mossCarpet();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneSlab();

        @Nullable Resource<Model> mossyCobblestoneStairs();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> mossyStoneBrickSlab();

        @Nullable Resource<Model> mossyStoneBrickStairs();

        @Nullable Resource<Model> mossyStoneBrickWall();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> mournerPotterySherd();

        @Nullable Resource<Model> mud();

        @Nullable Resource<Model> mudBrickSlab();

        @Nullable Resource<Model> mudBrickStairs();

        @Nullable Resource<Model> mudBrickWall();

        @Nullable Resource<Model> mudBricks();

        @Nullable Resource<Model> muddyMangroveRoots();

        @Nullable Resource<Model> muleSpawnEgg();

        @Nullable Resource<Model> mushroomStem();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> musicDisc11();

        @Nullable Resource<Model> musicDisc13();

        @Nullable Resource<Model> musicDisc5();

        @Nullable Resource<Model> musicDiscBlocks();

        @Nullable Resource<Model> musicDiscCat();

        @Nullable Resource<Model> musicDiscChirp();

        @Nullable Resource<Model> musicDiscFar();

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

        @Nullable Resource<Model> musicDiscOtherside();

        @Nullable Resource<Model> musicDiscPigstep();

        @Nullable Resource<Model> musicDiscRelic();

        @Nullable Resource<Model> musicDiscStal();

        @Nullable Resource<Model> musicDiscStrad();

        @Nullable Resource<Model> musicDiscWait();

        @Nullable Resource<Model> musicDiscWard();

        @Nullable Resource<Model> mutton();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> nautilusShell();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFence();

        @Nullable Resource<Model> netherBrickSlab();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherBrickWall();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherGoldOre();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netheriteAxe();

        @Nullable Resource<Model> netheriteBlock();

        @Nullable Resource<Model> netheriteBoots();

        @Nullable Resource<Model> netheriteBootsAmethystTrim();

        @Nullable Resource<Model> netheriteBootsCopperTrim();

        @Nullable Resource<Model> netheriteBootsDiamondTrim();

        @Nullable Resource<Model> netheriteBootsEmeraldTrim();

        @Nullable Resource<Model> netheriteBootsGoldTrim();

        @Nullable Resource<Model> netheriteBootsIronTrim();

        @Nullable Resource<Model> netheriteBootsLapisTrim();

        @Nullable Resource<Model> netheriteBootsNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteBootsQuartzTrim();

        @Nullable Resource<Model> netheriteBootsRedstoneTrim();

        @Nullable Resource<Model> netheriteChestplate();

        @Nullable Resource<Model> netheriteChestplateAmethystTrim();

        @Nullable Resource<Model> netheriteChestplateCopperTrim();

        @Nullable Resource<Model> netheriteChestplateDiamondTrim();

        @Nullable Resource<Model> netheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> netheriteChestplateGoldTrim();

        @Nullable Resource<Model> netheriteChestplateIronTrim();

        @Nullable Resource<Model> netheriteChestplateLapisTrim();

        @Nullable Resource<Model> netheriteChestplateNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteChestplateQuartzTrim();

        @Nullable Resource<Model> netheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> netheriteHelmet();

        @Nullable Resource<Model> netheriteHelmetAmethystTrim();

        @Nullable Resource<Model> netheriteHelmetCopperTrim();

        @Nullable Resource<Model> netheriteHelmetDiamondTrim();

        @Nullable Resource<Model> netheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> netheriteHelmetGoldTrim();

        @Nullable Resource<Model> netheriteHelmetIronTrim();

        @Nullable Resource<Model> netheriteHelmetLapisTrim();

        @Nullable Resource<Model> netheriteHelmetNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteHelmetQuartzTrim();

        @Nullable Resource<Model> netheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> netheriteHoe();

        @Nullable Resource<Model> netheriteIngot();

        @Nullable Resource<Model> netheriteLeggings();

        @Nullable Resource<Model> netheriteLeggingsAmethystTrim();

        @Nullable Resource<Model> netheriteLeggingsCopperTrim();

        @Nullable Resource<Model> netheriteLeggingsDiamondTrim();

        @Nullable Resource<Model> netheriteLeggingsEmeraldTrim();

        @Nullable Resource<Model> netheriteLeggingsGoldTrim();

        @Nullable Resource<Model> netheriteLeggingsIronTrim();

        @Nullable Resource<Model> netheriteLeggingsLapisTrim();

        @Nullable Resource<Model> netheriteLeggingsNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> netheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> netheritePickaxe();

        @Nullable Resource<Model> netheriteScrap();

        @Nullable Resource<Model> netheriteShovel();

        @Nullable Resource<Model> netheriteSword();

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakChestBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakTrapdoor();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> ochreFroglight();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> orangeBanner();

        @Nullable Resource<Model> orangeBed();

        @Nullable Resource<Model> orangeCandle();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeConcrete();

        @Nullable Resource<Model> orangeConcretePowder();

        @Nullable Resource<Model> orangeDye();

        @Nullable Resource<Model> orangeGlazedTerracotta();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTerracotta();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedChiseledCopper();

        @Nullable Resource<Model> oxidizedCopper();

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperDoor();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperTrapdoor();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> packedMud();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> pandaSpawnEgg();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> parrotSpawnEgg();

        @Nullable Resource<Model> pearlescentFroglight();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> phantomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> piglinBannerPattern();

        @Nullable Resource<Model> piglinBruteSpawnEgg();

        @Nullable Resource<Model> piglinHead();

        @Nullable Resource<Model> piglinSpawnEgg();

        @Nullable Resource<Model> pillagerSpawnEgg();

        @Nullable Resource<Model> pinkBanner();

        @Nullable Resource<Model> pinkBed();

        @Nullable Resource<Model> pinkCandle();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> playerHead();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedAndesiteSlab();

        @Nullable Resource<Model> polishedAndesiteStairs();

        @Nullable Resource<Model> polishedBasalt();

        @Nullable Resource<Model> polishedBlackstone();

        @Nullable Resource<Model> polishedBlackstoneBrickSlab();

        @Nullable Resource<Model> polishedBlackstoneBrickStairs();

        @Nullable Resource<Model> polishedBlackstoneBrickWall();

        @Nullable Resource<Model> polishedBlackstoneBricks();

        @Nullable Resource<Model> polishedBlackstoneButton();

        @Nullable Resource<Model> polishedBlackstonePressurePlate();

        @Nullable Resource<Model> polishedBlackstoneSlab();

        @Nullable Resource<Model> polishedBlackstoneStairs();

        @Nullable Resource<Model> polishedBlackstoneWall();

        @Nullable Resource<Model> polishedDeepslate();

        @Nullable Resource<Model> polishedDeepslateSlab();

        @Nullable Resource<Model> polishedDeepslateStairs();

        @Nullable Resource<Model> polishedDeepslateWall();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedDioriteSlab();

        @Nullable Resource<Model> polishedDioriteStairs();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> polishedGraniteSlab();

        @Nullable Resource<Model> polishedGraniteStairs();

        @Nullable Resource<Model> polishedTuff();

        @Nullable Resource<Model> polishedTuffSlab();

        @Nullable Resource<Model> polishedTuffStairs();

        @Nullable Resource<Model> polishedTuffWall();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> powderSnowBucket();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBrickSlab();

        @Nullable Resource<Model> prismarineBrickStairs();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prismarineSlab();

        @Nullable Resource<Model> prismarineStairs();

        @Nullable Resource<Model> prismarineWall();

        @Nullable Resource<Model> prizePotterySherd();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pufferfishSpawnEgg();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBanner();

        @Nullable Resource<Model> purpleBed();

        @Nullable Resource<Model> purpleCandle();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleConcrete();

        @Nullable Resource<Model> purpleConcretePowder();

        @Nullable Resource<Model> purpleDye();

        @Nullable Resource<Model> purpleGlazedTerracotta();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> purpleTerracotta();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurPillar();

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzBricks();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitSpawnEgg();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> ravagerSpawnEgg();

        @Nullable Resource<Model> rawCopper();

        @Nullable Resource<Model> rawCopperBlock();

        @Nullable Resource<Model> rawGold();

        @Nullable Resource<Model> rawGoldBlock();

        @Nullable Resource<Model> rawIron();

        @Nullable Resource<Model> rawIronBlock();

        @Nullable Resource<Model> recoveryCompass();

        @Nullable Resource<Model> recoveryCompass00();

        @Nullable Resource<Model> recoveryCompass01();

        @Nullable Resource<Model> recoveryCompass02();

        @Nullable Resource<Model> recoveryCompass03();

        @Nullable Resource<Model> recoveryCompass04();

        @Nullable Resource<Model> recoveryCompass05();

        @Nullable Resource<Model> recoveryCompass06();

        @Nullable Resource<Model> recoveryCompass07();

        @Nullable Resource<Model> recoveryCompass08();

        @Nullable Resource<Model> recoveryCompass09();

        @Nullable Resource<Model> recoveryCompass10();

        @Nullable Resource<Model> recoveryCompass11();

        @Nullable Resource<Model> recoveryCompass12();

        @Nullable Resource<Model> recoveryCompass13();

        @Nullable Resource<Model> recoveryCompass14();

        @Nullable Resource<Model> recoveryCompass15();

        @Nullable Resource<Model> recoveryCompass17();

        @Nullable Resource<Model> recoveryCompass18();

        @Nullable Resource<Model> recoveryCompass19();

        @Nullable Resource<Model> recoveryCompass20();

        @Nullable Resource<Model> recoveryCompass21();

        @Nullable Resource<Model> recoveryCompass22();

        @Nullable Resource<Model> recoveryCompass23();

        @Nullable Resource<Model> recoveryCompass24();

        @Nullable Resource<Model> recoveryCompass25();

        @Nullable Resource<Model> recoveryCompass26();

        @Nullable Resource<Model> recoveryCompass27();

        @Nullable Resource<Model> recoveryCompass28();

        @Nullable Resource<Model> recoveryCompass29();

        @Nullable Resource<Model> recoveryCompass30();

        @Nullable Resource<Model> recoveryCompass31();

        @Nullable Resource<Model> redBanner();

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redCandle();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redNetherBrickSlab();

        @Nullable Resource<Model> redNetherBrickStairs();

        @Nullable Resource<Model> redNetherBrickWall();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redSandstoneWall();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTerracotta();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneLamp();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> reinforcedDeepslate();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> respawnAnchor();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> rootedDirt();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> salmonSpawnEgg();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> sandstoneWall();

        @Nullable Resource<Model> scaffolding();

        @Nullable Resource<Model> scrapePotterySherd();

        @Nullable Resource<Model> sculk();

        @Nullable Resource<Model> sculkCatalyst();

        @Nullable Resource<Model> sculkSensor();

        @Nullable Resource<Model> sculkShrieker();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Model> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Model> sheafPotterySherd();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> sheepSpawnEgg();

        @Nullable Resource<Model> shelterPotterySherd();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shroomlight();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> shulkerSpawnEgg();

        @Nullable Resource<Model> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonHorseSpawnEgg();

        @Nullable Resource<Model> skeletonSkull();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> skullBannerPattern();

        @Nullable Resource<Model> skullPotterySherd();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleaf();

        @Nullable Resource<Model> smithingTable();

        @Nullable Resource<Model> smoker();

        @Nullable Resource<Model> smoothBasalt();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothQuartzSlab();

        @Nullable Resource<Model> smoothQuartzStairs();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothRedSandstoneSlab();

        @Nullable Resource<Model> smoothRedSandstoneStairs();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothSandstoneSlab();

        @Nullable Resource<Model> smoothSandstoneStairs();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferSpawnEgg();

        @Nullable Resource<Model> snortPotterySherd();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> soulSoil();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> sporeBlossom();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceChestBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceFence();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceTrapdoor();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> spyglass();

        @Nullable Resource<Model> spyglassInHand();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBrickWall();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> stonecutter();

        @Nullable Resource<Model> straySpawnEgg();

        @Nullable Resource<Model> striderSpawnEgg();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> strippedCrimsonHyphae();

        @Nullable Resource<Model> strippedCrimsonStem();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedMangroveLog();

        @Nullable Resource<Model> strippedMangroveWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> strippedWarpedHyphae();

        @Nullable Resource<Model> strippedWarpedStem();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> suspiciousGravel();

        @Nullable Resource<Model> suspiciousSand();

        @Nullable Resource<Model> suspiciousStew();

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tadpoleSpawnEgg();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateMusicDisc();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> templateSpawnEgg();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> tintedGlass();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> tootingGoatHorn();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> traderLlamaSpawnEgg();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialKey();

        @Nullable Resource<Model> trialSpawner();

        @Nullable Resource<Model> trident();

        @Nullable Resource<Model> tridentInHand();

        @Nullable Resource<Model> tridentThrowing();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tropicalFish();

        @Nullable Resource<Model> tropicalFishBucket();

        @Nullable Resource<Model> tropicalFishSpawnEgg();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralBlock();

        @Nullable Resource<Model> tubeCoralFan();

        @Nullable Resource<Model> tuff();

        @Nullable Resource<Model> tuffBrickSlab();

        @Nullable Resource<Model> tuffBrickStairs();

        @Nullable Resource<Model> tuffBrickWall();

        @Nullable Resource<Model> tuffBricks();

        @Nullable Resource<Model> tuffSlab();

        @Nullable Resource<Model> tuffStairs();

        @Nullable Resource<Model> tuffWall();

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> turtleHelmet();

        @Nullable Resource<Model> turtleHelmetAmethystTrim();

        @Nullable Resource<Model> turtleHelmetCopperTrim();

        @Nullable Resource<Model> turtleHelmetDiamondTrim();

        @Nullable Resource<Model> turtleHelmetEmeraldTrim();

        @Nullable Resource<Model> turtleHelmetGoldTrim();

        @Nullable Resource<Model> turtleHelmetIronTrim();

        @Nullable Resource<Model> turtleHelmetLapisTrim();

        @Nullable Resource<Model> turtleHelmetNetheriteTrim();

        @Nullable Resource<Model> turtleHelmetQuartzTrim();

        @Nullable Resource<Model> turtleHelmetRedstoneTrim();

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> turtleSpawnEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> vault();

        @Nullable Resource<Model> verdantFroglight();

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> vexSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> vindicatorSpawnEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wanderingTraderSpawnEgg();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wardenSpawnEgg();

        @Nullable Resource<Model> warpedButton();

        @Nullable Resource<Model> warpedDoor();

        @Nullable Resource<Model> warpedFence();

        @Nullable Resource<Model> warpedFenceGate();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedFungusOnAStick();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedHyphae();

        @Nullable Resource<Model> warpedNylium();

        @Nullable Resource<Model> warpedPlanks();

        @Nullable Resource<Model> warpedPressurePlate();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> warpedSlab();

        @Nullable Resource<Model> warpedStairs();

        @Nullable Resource<Model> warpedStem();

        @Nullable Resource<Model> warpedTrapdoor();

        @Nullable Resource<Model> warpedWartBlock();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> waxedChiseledCopper();

        @Nullable Resource<Model> waxedCopperBlock();

        @Nullable Resource<Model> waxedCopperBulb();

        @Nullable Resource<Model> waxedCopperDoor();

        @Nullable Resource<Model> waxedCopperGrate();

        @Nullable Resource<Model> waxedCopperTrapdoor();

        @Nullable Resource<Model> waxedCutCopper();

        @Nullable Resource<Model> waxedCutCopperSlab();

        @Nullable Resource<Model> waxedCutCopperStairs();

        @Nullable Resource<Model> waxedExposedChiseledCopper();

        @Nullable Resource<Model> waxedExposedCopper();

        @Nullable Resource<Model> waxedExposedCopperBulb();

        @Nullable Resource<Model> waxedExposedCopperDoor();

        @Nullable Resource<Model> waxedExposedCopperGrate();

        @Nullable Resource<Model> waxedExposedCopperTrapdoor();

        @Nullable Resource<Model> waxedExposedCutCopper();

        @Nullable Resource<Model> waxedExposedCutCopperSlab();

        @Nullable Resource<Model> waxedExposedCutCopperStairs();

        @Nullable Resource<Model> waxedOxidizedChiseledCopper();

        @Nullable Resource<Model> waxedOxidizedCopper();

        @Nullable Resource<Model> waxedOxidizedCopperBulb();

        @Nullable Resource<Model> waxedOxidizedCopperDoor();

        @Nullable Resource<Model> waxedOxidizedCopperGrate();

        @Nullable Resource<Model> waxedOxidizedCopperTrapdoor();

        @Nullable Resource<Model> waxedOxidizedCutCopper();

        @Nullable Resource<Model> waxedOxidizedCutCopperSlab();

        @Nullable Resource<Model> waxedOxidizedCutCopperStairs();

        @Nullable Resource<Model> waxedWeatheredChiseledCopper();

        @Nullable Resource<Model> waxedWeatheredCopper();

        @Nullable Resource<Model> waxedWeatheredCopperBulb();

        @Nullable Resource<Model> waxedWeatheredCopperDoor();

        @Nullable Resource<Model> waxedWeatheredCopperGrate();

        @Nullable Resource<Model> waxedWeatheredCopperTrapdoor();

        @Nullable Resource<Model> waxedWeatheredCutCopper();

        @Nullable Resource<Model> waxedWeatheredCutCopperSlab();

        @Nullable Resource<Model> waxedWeatheredCutCopperStairs();

        @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> weatheredChiseledCopper();

        @Nullable Resource<Model> weatheredCopper();

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperDoor();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperTrapdoor();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBanner();

        @Nullable Resource<Model> whiteBed();

        @Nullable Resource<Model> whiteCandle();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteDye();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> windCharge();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> witherSkeletonSkull();

        @Nullable Resource<Model> witherSkeletonSpawnEgg();

        @Nullable Resource<Model> witherSpawnEgg();

        @Nullable Resource<Model> wolfArmor();

        @Nullable Resource<Model> wolfSpawnEgg();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowBanner();

        @Nullable Resource<Model> yellowBed();

        @Nullable Resource<Model> yellowCandle();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

        @Nullable Resource<Model> zoglinSpawnEgg();

        @Nullable Resource<Model> zombieHead();

        @Nullable Resource<Model> zombieHorseSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombieVillagerSpawnEgg();

        @Nullable Resource<Model> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1202Platform.BlockTags {

        @NotNull Feature.Tag armadilloSpawnableOn();

        @NotNull Feature.Tag badlandsTerracotta();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag incorrectForDiamondTool();

        @NotNull Feature.Tag incorrectForGoldTool();

        @NotNull Feature.Tag incorrectForIronTool();

        @NotNull Feature.Tag incorrectForNetheriteTool();

        @NotNull Feature.Tag incorrectForStoneTool();

        @NotNull Feature.Tag incorrectForWoodenTool();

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

        @NotNull Feature.Tag musicDiscs();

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
    interface EntityTags extends Minecraft1203Platform.EntityTags {

        @NotNull Feature.Tag aquatic();

        @NotNull Feature.Tag arthropod();

        @NotNull Feature.Tag ignoresPoisonAndRegen();

        @NotNull Feature.Tag illager();

        @NotNull Feature.Tag illagerFriends();

        @NotNull Feature.Tag invertedHealingAndHarm();

        @NotNull Feature.Tag notScaryForPufferfish();

        @NotNull Feature.Tag redirectableProjectile();

        @NotNull Feature.Tag sensitiveToBaneOfArthropods();

        @NotNull Feature.Tag sensitiveToImpaling();

        @NotNull Feature.Tag sensitiveToSmite();

        @NotNull Feature.Tag witherFriends();

    }

}
