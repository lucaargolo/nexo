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

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1200Platform.BiomeTags biomeTags();

    @NotNull Minecraft1190Platform.StructureTags structureTags();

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

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientCharged();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerBreak();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerChargeActivate();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerCloseShutter();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerDetectPlayer();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerEjectItem();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerFall();

        @NotNull Feature.Identity<SoundBase> blockTrialSpawnerHit();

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

        @NotNull Feature.Identity<SoundBase> musicDiscFar();

        @NotNull Feature.Identity<SoundBase> musicDiscMall();

        @NotNull Feature.Identity<SoundBase> musicDiscMellohi();

        @NotNull Feature.Identity<SoundBase> musicDiscOtherside();

        @NotNull Feature.Identity<SoundBase> musicDiscPigstep();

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
    interface Loots extends Minecraft1203Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksHeavyCore();

        @NotNull Feature.Identity<LootBase> blocksVault();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardCommon();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminous();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousCommon();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousRare();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousUnique();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardRare();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardUnique();

        @NotNull Feature.Identity<LootBase> entitiesArmadillo();

        @NotNull Feature.Identity<LootBase> entitiesBogged();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamber();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamberMelee();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamberRanged();

        @NotNull Feature.Identity<LootBase> gameplayPandaSneeze();

        @NotNull Feature.Identity<LootBase> shearingBogged();

        @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberConsumables();

        @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberKey();

        @NotNull Feature.Identity<LootBase> spawnersTrialChamberItemsToDropWhenOminous();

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
    interface Properties extends Minecraft1203Platform.Properties {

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

        @Nullable Resource<Image> itemMusicDiscFar();

        @Nullable Resource<Image> itemMusicDiscMall();

        @Nullable Resource<Image> itemMusicDiscMellohi();

        @Nullable Resource<Image> itemMusicDiscOtherside();

        @Nullable Resource<Image> itemMusicDiscPigstep();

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

        @Nullable Resource<Image> mobEffectBadOmen121();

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

        @Nullable Resource<Image> paintingBomb();

        @Nullable Resource<Image> paintingBurningSkull();

        @Nullable Resource<Image> paintingBust();

        @Nullable Resource<Image> paintingCourbet();

        @Nullable Resource<Image> paintingCreebet();

        @Nullable Resource<Image> paintingDonkeyKong();

        @Nullable Resource<Image> paintingEarth();

        @Nullable Resource<Image> paintingFighters();

        @Nullable Resource<Image> paintingFire();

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

        @Nullable Resource<Model> blockAcaciaHangingSign();

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaLogHorizontal();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaPressurePlate();

        @Nullable Resource<Model> blockAcaciaPressurePlateDown();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaSign();

        @Nullable Resource<Model> blockAcaciaSlab();

        @Nullable Resource<Model> blockAcaciaSlabTop();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaStairsInner();

        @Nullable Resource<Model> blockAcaciaStairsOuter();

        @Nullable Resource<Model> blockAcaciaTrapdoorBottom();

        @Nullable Resource<Model> blockAcaciaTrapdoorOpen();

        @Nullable Resource<Model> blockAcaciaTrapdoorTop();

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

        @Nullable Resource<Model> blockBambooHangingSign();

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

        @Nullable Resource<Model> blockBambooSign();

        @Nullable Resource<Model> blockBambooSlab();

        @Nullable Resource<Model> blockBambooSlabTop();

        @Nullable Resource<Model> blockBambooSmallLeaves();

        @Nullable Resource<Model> blockBambooStairs();

        @Nullable Resource<Model> blockBambooStairsInner();

        @Nullable Resource<Model> blockBambooStairsOuter();

        @Nullable Resource<Model> blockBambooTrapdoorBottom();

        @Nullable Resource<Model> blockBambooTrapdoorOpen();

        @Nullable Resource<Model> blockBambooTrapdoorTop();

        @Nullable Resource<Model> blockBanner();

        @Nullable Resource<Model> blockBarrel();

        @Nullable Resource<Model> blockBarrelOpen();

        @Nullable Resource<Model> blockBarrier();

        @Nullable Resource<Model> blockBasalt();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBed();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBeeNest();

        @Nullable Resource<Model> blockBeeNestHoney();

        @Nullable Resource<Model> blockBeehive();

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

        @Nullable Resource<Model> blockBirchHangingSign();

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchLogHorizontal();

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchPressurePlate();

        @Nullable Resource<Model> blockBirchPressurePlateDown();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchSign();

        @Nullable Resource<Model> blockBirchSlab();

        @Nullable Resource<Model> blockBirchSlabTop();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchStairsInner();

        @Nullable Resource<Model> blockBirchStairsOuter();

        @Nullable Resource<Model> blockBirchTrapdoorBottom();

        @Nullable Resource<Model> blockBirchTrapdoorOpen();

        @Nullable Resource<Model> blockBirchTrapdoorTop();

        @Nullable Resource<Model> blockBirchWood();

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

        @Nullable Resource<Model> blockBubbleCoral();

        @Nullable Resource<Model> blockBubbleCoralBlock();

        @Nullable Resource<Model> blockBubbleCoralFan();

        @Nullable Resource<Model> blockBubbleCoralWallFan();

        @Nullable Resource<Model> blockBuddingAmethyst();

        @Nullable Resource<Model> blockButton();

        @Nullable Resource<Model> blockButtonInventory();

        @Nullable Resource<Model> blockButtonPressed();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCake();

        @Nullable Resource<Model> blockCakeSlice1();

        @Nullable Resource<Model> blockCakeSlice2();

        @Nullable Resource<Model> blockCakeSlice3();

        @Nullable Resource<Model> blockCakeSlice4();

        @Nullable Resource<Model> blockCakeSlice5();

        @Nullable Resource<Model> blockCakeSlice6();

        @Nullable Resource<Model> blockCalcite();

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

        @Nullable Resource<Model> blockChain();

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

        @Nullable Resource<Model> blockCherryHangingSign();

        @Nullable Resource<Model> blockCherryLeaves();

        @Nullable Resource<Model> blockCherryLog();

        @Nullable Resource<Model> blockCherryLogX();

        @Nullable Resource<Model> blockCherryLogY();

        @Nullable Resource<Model> blockCherryLogZ();

        @Nullable Resource<Model> blockCherryPlanks();

        @Nullable Resource<Model> blockCherryPressurePlate();

        @Nullable Resource<Model> blockCherryPressurePlateDown();

        @Nullable Resource<Model> blockCherrySapling();

        @Nullable Resource<Model> blockCherrySign();

        @Nullable Resource<Model> blockCherrySlab();

        @Nullable Resource<Model> blockCherrySlabTop();

        @Nullable Resource<Model> blockCherryStairs();

        @Nullable Resource<Model> blockCherryStairsInner();

        @Nullable Resource<Model> blockCherryStairsOuter();

        @Nullable Resource<Model> blockCherryTrapdoorBottom();

        @Nullable Resource<Model> blockCherryTrapdoorOpen();

        @Nullable Resource<Model> blockCherryTrapdoorTop();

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

        @Nullable Resource<Model> blockChiseledCopper();

        @Nullable Resource<Model> blockChiseledDeepslate();

        @Nullable Resource<Model> blockChiseledNetherBricks();

        @Nullable Resource<Model> blockChiseledPolishedBlackstone();

        @Nullable Resource<Model> blockChiseledQuartzBlock();

        @Nullable Resource<Model> blockChiseledRedSandstone();

        @Nullable Resource<Model> blockChiseledSandstone();

        @Nullable Resource<Model> blockChiseledStoneBricks();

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

        @Nullable Resource<Model> blockClay();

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

        @Nullable Resource<Model> blockCopperBlock();

        @Nullable Resource<Model> blockCopperBulb();

        @Nullable Resource<Model> blockCopperBulbLit();

        @Nullable Resource<Model> blockCopperBulbLitPowered();

        @Nullable Resource<Model> blockCopperBulbPowered();

        @Nullable Resource<Model> blockCopperDoorBottomLeft();

        @Nullable Resource<Model> blockCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockCopperDoorBottomRight();

        @Nullable Resource<Model> blockCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockCopperDoorTopLeft();

        @Nullable Resource<Model> blockCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockCopperDoorTopRight();

        @Nullable Resource<Model> blockCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockCopperGrate();

        @Nullable Resource<Model> blockCopperOre();

        @Nullable Resource<Model> blockCopperTrapdoorBottom();

        @Nullable Resource<Model> blockCopperTrapdoorOpen();

        @Nullable Resource<Model> blockCopperTrapdoorTop();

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

        @Nullable Resource<Model> blockCrimsonHangingSign();

        @Nullable Resource<Model> blockCrimsonHyphae();

        @Nullable Resource<Model> blockCrimsonNylium();

        @Nullable Resource<Model> blockCrimsonPlanks();

        @Nullable Resource<Model> blockCrimsonPressurePlate();

        @Nullable Resource<Model> blockCrimsonPressurePlateDown();

        @Nullable Resource<Model> blockCrimsonRoots();

        @Nullable Resource<Model> blockCrimsonSign();

        @Nullable Resource<Model> blockCrimsonSlab();

        @Nullable Resource<Model> blockCrimsonSlabTop();

        @Nullable Resource<Model> blockCrimsonStairs();

        @Nullable Resource<Model> blockCrimsonStairsInner();

        @Nullable Resource<Model> blockCrimsonStairsOuter();

        @Nullable Resource<Model> blockCrimsonStem();

        @Nullable Resource<Model> blockCrimsonTrapdoorBottom();

        @Nullable Resource<Model> blockCrimsonTrapdoorOpen();

        @Nullable Resource<Model> blockCrimsonTrapdoorTop();

        @Nullable Resource<Model> blockCrop();

        @Nullable Resource<Model> blockCross();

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

        @Nullable Resource<Model> blockCubeTop();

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

        @Nullable Resource<Model> blockDarkOakHangingSign();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakLogHorizontal();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakPressurePlate();

        @Nullable Resource<Model> blockDarkOakPressurePlateDown();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakSign();

        @Nullable Resource<Model> blockDarkOakSlab();

        @Nullable Resource<Model> blockDarkOakSlabTop();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakStairsInner();

        @Nullable Resource<Model> blockDarkOakStairsOuter();

        @Nullable Resource<Model> blockDarkOakTrapdoorBottom();

        @Nullable Resource<Model> blockDarkOakTrapdoorOpen();

        @Nullable Resource<Model> blockDarkOakTrapdoorTop();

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

        @Nullable Resource<Model> blockDriedKelpBlock();

        @Nullable Resource<Model> blockDripstoneBlock();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockDropperVertical();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEnchantingTable();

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

        @Nullable Resource<Model> blockExposedCopperBulb();

        @Nullable Resource<Model> blockExposedCopperBulbLit();

        @Nullable Resource<Model> blockExposedCopperBulbLitPowered();

        @Nullable Resource<Model> blockExposedCopperBulbPowered();

        @Nullable Resource<Model> blockExposedCopperDoorBottomLeft();

        @Nullable Resource<Model> blockExposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockExposedCopperDoorBottomRight();

        @Nullable Resource<Model> blockExposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockExposedCopperDoorTopLeft();

        @Nullable Resource<Model> blockExposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockExposedCopperDoorTopRight();

        @Nullable Resource<Model> blockExposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockExposedCopperGrate();

        @Nullable Resource<Model> blockExposedCopperTrapdoorBottom();

        @Nullable Resource<Model> blockExposedCopperTrapdoorOpen();

        @Nullable Resource<Model> blockExposedCopperTrapdoorTop();

        @Nullable Resource<Model> blockExposedCutCopper();

        @Nullable Resource<Model> blockExposedCutCopperSlab();

        @Nullable Resource<Model> blockExposedCutCopperSlabTop();

        @Nullable Resource<Model> blockExposedCutCopperStairs();

        @Nullable Resource<Model> blockExposedCutCopperStairsInner();

        @Nullable Resource<Model> blockExposedCutCopperStairsOuter();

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

        @Nullable Resource<Model> blockFletchingTable();

        @Nullable Resource<Model> blockFlowerPot();

        @Nullable Resource<Model> blockFlowerPotCross();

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

        @Nullable Resource<Model> blockInnerStairs();

        @Nullable Resource<Model> blockIronBarsCap();

        @Nullable Resource<Model> blockIronBarsCapAlt();

        @Nullable Resource<Model> blockIronBarsPost();

        @Nullable Resource<Model> blockIronBarsPostEnds();

        @Nullable Resource<Model> blockIronBarsSide();

        @Nullable Resource<Model> blockIronBarsSideAlt();

        @Nullable Resource<Model> blockIronBlock();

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

        @Nullable Resource<Model> blockJungleHangingSign();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleLogHorizontal();

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJunglePressurePlate();

        @Nullable Resource<Model> blockJunglePressurePlateDown();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleSign();

        @Nullable Resource<Model> blockJungleSlab();

        @Nullable Resource<Model> blockJungleSlabTop();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockJungleStairsInner();

        @Nullable Resource<Model> blockJungleStairsOuter();

        @Nullable Resource<Model> blockJungleTrapdoorBottom();

        @Nullable Resource<Model> blockJungleTrapdoorOpen();

        @Nullable Resource<Model> blockJungleTrapdoorTop();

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

        @Nullable Resource<Model> blockLightWeightedPressurePlate();

        @Nullable Resource<Model> blockLightWeightedPressurePlateDown();

        @Nullable Resource<Model> blockLightningRod();

        @Nullable Resource<Model> blockLightningRodOn();

        @Nullable Resource<Model> blockLilacBottom();

        @Nullable Resource<Model> blockLilacTop();

        @Nullable Resource<Model> blockLilyOfTheValley();

        @Nullable Resource<Model> blockLilyPad();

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

        @Nullable Resource<Model> blockLodestone();

        @Nullable Resource<Model> blockLoom();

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

        @Nullable Resource<Model> blockMangroveHangingSign();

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

        @Nullable Resource<Model> blockMangroveSign();

        @Nullable Resource<Model> blockMangroveSlab();

        @Nullable Resource<Model> blockMangroveSlabTop();

        @Nullable Resource<Model> blockMangroveStairs();

        @Nullable Resource<Model> blockMangroveStairsInner();

        @Nullable Resource<Model> blockMangroveStairsOuter();

        @Nullable Resource<Model> blockMangroveTrapdoorBottom();

        @Nullable Resource<Model> blockMangroveTrapdoorOpen();

        @Nullable Resource<Model> blockMangroveTrapdoorTop();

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

        @Nullable Resource<Model> blockOakHangingSign();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakLogHorizontal();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakPressurePlate();

        @Nullable Resource<Model> blockOakPressurePlateDown();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakSign();

        @Nullable Resource<Model> blockOakSlab();

        @Nullable Resource<Model> blockOakSlabTop();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakStairsInner();

        @Nullable Resource<Model> blockOakStairsOuter();

        @Nullable Resource<Model> blockOakTrapdoorBottom();

        @Nullable Resource<Model> blockOakTrapdoorOpen();

        @Nullable Resource<Model> blockOakTrapdoorTop();

        @Nullable Resource<Model> blockOakWood();

        @Nullable Resource<Model> blockObserver();

        @Nullable Resource<Model> blockObserverOn();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOchreFroglight();

        @Nullable Resource<Model> blockOchreFroglightHorizontal();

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

        @Nullable Resource<Model> blockOrangeGlazedTerracotta();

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

        @Nullable Resource<Model> blockOrientable();

        @Nullable Resource<Model> blockOrientableVertical();

        @Nullable Resource<Model> blockOrientableWithBottom();

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockOxeyeDaisy();

        @Nullable Resource<Model> blockOxidizedChiseledCopper();

        @Nullable Resource<Model> blockOxidizedCopper();

        @Nullable Resource<Model> blockOxidizedCopperBulb();

        @Nullable Resource<Model> blockOxidizedCopperBulbLit();

        @Nullable Resource<Model> blockOxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> blockOxidizedCopperBulbPowered();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> blockOxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopRight();

        @Nullable Resource<Model> blockOxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockOxidizedCopperGrate();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> blockOxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> blockOxidizedCutCopper();

        @Nullable Resource<Model> blockOxidizedCutCopperSlab();

        @Nullable Resource<Model> blockOxidizedCutCopperSlabTop();

        @Nullable Resource<Model> blockOxidizedCutCopperStairs();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsInner();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPackedMud();

        @Nullable Resource<Model> blockPearlescentFroglight();

        @Nullable Resource<Model> blockPearlescentFroglightHorizontal();

        @Nullable Resource<Model> blockPeonyBottom();

        @Nullable Resource<Model> blockPeonyTop();

        @Nullable Resource<Model> blockPetrifiedOakSlab();

        @Nullable Resource<Model> blockPetrifiedOakSlabTop();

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

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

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

        @Nullable Resource<Model> blockPottedCornflower();

        @Nullable Resource<Model> blockPottedCrimsonFungus();

        @Nullable Resource<Model> blockPottedCrimsonRoots();

        @Nullable Resource<Model> blockPottedDandelion();

        @Nullable Resource<Model> blockPottedDarkOakSapling();

        @Nullable Resource<Model> blockPottedDeadBush();

        @Nullable Resource<Model> blockPottedFern();

        @Nullable Resource<Model> blockPottedFloweringAzaleaBush();

        @Nullable Resource<Model> blockPottedJungleSapling();

        @Nullable Resource<Model> blockPottedLilyOfTheValley();

        @Nullable Resource<Model> blockPottedMangrovePropagule();

        @Nullable Resource<Model> blockPottedOakSapling();

        @Nullable Resource<Model> blockPottedOrangeTulip();

        @Nullable Resource<Model> blockPottedOxeyeDaisy();

        @Nullable Resource<Model> blockPottedPinkTulip();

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

        @Nullable Resource<Model> blockSpruceHangingSign();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceLogHorizontal();

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSprucePressurePlate();

        @Nullable Resource<Model> blockSprucePressurePlateDown();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceSign();

        @Nullable Resource<Model> blockSpruceSlab();

        @Nullable Resource<Model> blockSpruceSlabTop();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockSpruceStairsInner();

        @Nullable Resource<Model> blockSpruceStairsOuter();

        @Nullable Resource<Model> blockSpruceTrapdoorBottom();

        @Nullable Resource<Model> blockSpruceTrapdoorOpen();

        @Nullable Resource<Model> blockSpruceTrapdoorTop();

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

        @Nullable Resource<Model> blockTallGrassBottom();

        @Nullable Resource<Model> blockTallGrassTop();

        @Nullable Resource<Model> blockTallSeagrassBottom();

        @Nullable Resource<Model> blockTallSeagrassTop();

        @Nullable Resource<Model> blockTarget();

        @Nullable Resource<Model> blockTemplateAnvil();

        @Nullable Resource<Model> blockTemplateAzalea();

        @Nullable Resource<Model> blockTemplateCakeWithCandle();

        @Nullable Resource<Model> blockTemplateCampfire();

        @Nullable Resource<Model> blockTemplateCandle();

        @Nullable Resource<Model> blockTemplateCauldronFull();

        @Nullable Resource<Model> blockTemplateCauldronLevel1();

        @Nullable Resource<Model> blockTemplateCauldronLevel2();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> blockTemplateChorusFlower();

        @Nullable Resource<Model> blockTemplateCommandBlock();

        @Nullable Resource<Model> blockTemplateCustomFenceGate();

        @Nullable Resource<Model> blockTemplateCustomFenceGateOpen();

        @Nullable Resource<Model> blockTemplateCustomFenceGateWall();

        @Nullable Resource<Model> blockTemplateCustomFenceGateWallOpen();

        @Nullable Resource<Model> blockTemplateDaylightDetector();

        @Nullable Resource<Model> blockTemplateFarmland();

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

        @Nullable Resource<Model> blockTemplateItemFrame();

        @Nullable Resource<Model> blockTemplateItemFrameMap();

        @Nullable Resource<Model> blockTemplateLantern();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorTop();

        @Nullable Resource<Model> blockTemplatePiston();

        @Nullable Resource<Model> blockTemplatePistonHead();

        @Nullable Resource<Model> blockTemplatePistonHeadShort();

        @Nullable Resource<Model> blockTemplatePottedAzaleaBush();

        @Nullable Resource<Model> blockTemplateRailRaisedNe();

        @Nullable Resource<Model> blockTemplateRailRaisedSw();

        @Nullable Resource<Model> blockTemplateSculkShrieker();

        @Nullable Resource<Model> blockTemplateSeagrass();

        @Nullable Resource<Model> blockTemplateSingleFace();

        @Nullable Resource<Model> blockTemplateThreeCandles();

        @Nullable Resource<Model> blockTemplateThreeTurtleEggs();

        @Nullable Resource<Model> blockTemplateTorch();

        @Nullable Resource<Model> blockTemplateTorchWall();

        @Nullable Resource<Model> blockTemplateTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateTrapdoorTop();

        @Nullable Resource<Model> blockTemplateTurtleEgg();

        @Nullable Resource<Model> blockTemplateTwoCandles();

        @Nullable Resource<Model> blockTemplateTwoTurtleEggs();

        @Nullable Resource<Model> blockTemplateVault();

        @Nullable Resource<Model> blockTemplateWallPost();

        @Nullable Resource<Model> blockTemplateWallSide();

        @Nullable Resource<Model> blockTemplateWallSideTall();

        @Nullable Resource<Model> blockTerracotta();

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

        @Nullable Resource<Model> blockWarpedHangingSign();

        @Nullable Resource<Model> blockWarpedHyphae();

        @Nullable Resource<Model> blockWarpedNylium();

        @Nullable Resource<Model> blockWarpedPlanks();

        @Nullable Resource<Model> blockWarpedPressurePlate();

        @Nullable Resource<Model> blockWarpedPressurePlateDown();

        @Nullable Resource<Model> blockWarpedRoots();

        @Nullable Resource<Model> blockWarpedSign();

        @Nullable Resource<Model> blockWarpedSlab();

        @Nullable Resource<Model> blockWarpedSlabTop();

        @Nullable Resource<Model> blockWarpedStairs();

        @Nullable Resource<Model> blockWarpedStairsInner();

        @Nullable Resource<Model> blockWarpedStairsOuter();

        @Nullable Resource<Model> blockWarpedStem();

        @Nullable Resource<Model> blockWarpedTrapdoorBottom();

        @Nullable Resource<Model> blockWarpedTrapdoorOpen();

        @Nullable Resource<Model> blockWarpedTrapdoorTop();

        @Nullable Resource<Model> blockWarpedWartBlock();

        @Nullable Resource<Model> blockWater();

        @Nullable Resource<Model> blockWaterCauldronFull();

        @Nullable Resource<Model> blockWaterCauldronLevel1();

        @Nullable Resource<Model> blockWaterCauldronLevel2();

        @Nullable Resource<Model> blockWeatheredChiseledCopper();

        @Nullable Resource<Model> blockWeatheredCopper();

        @Nullable Resource<Model> blockWeatheredCopperBulb();

        @Nullable Resource<Model> blockWeatheredCopperBulbLit();

        @Nullable Resource<Model> blockWeatheredCopperBulbLitPowered();

        @Nullable Resource<Model> blockWeatheredCopperBulbPowered();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomRight();

        @Nullable Resource<Model> blockWeatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopLeft();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopRight();

        @Nullable Resource<Model> blockWeatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> blockWeatheredCopperGrate();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> blockWeatheredCopperTrapdoorTop();

        @Nullable Resource<Model> blockWeatheredCutCopper();

        @Nullable Resource<Model> blockWeatheredCutCopperSlab();

        @Nullable Resource<Model> blockWeatheredCutCopperSlabTop();

        @Nullable Resource<Model> blockWeatheredCutCopperStairs();

        @Nullable Resource<Model> blockWeatheredCutCopperStairsInner();

        @Nullable Resource<Model> blockWeatheredCutCopperStairsOuter();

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

        @Nullable Resource<Model> blockWitherRose();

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

        @Nullable Resource<Model> blockYellowGlazedTerracotta();

        @Nullable Resource<Model> blockYellowShulkerBox();

        @Nullable Resource<Model> blockYellowStainedGlass();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNoside();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockYellowStainedGlassPanePost();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSide();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockYellowTerracotta();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> itemAcaciaBoat();

        @Nullable Resource<Model> itemAcaciaButton();

        @Nullable Resource<Model> itemAcaciaChestBoat();

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaFence();

        @Nullable Resource<Model> itemAcaciaFenceGate();

        @Nullable Resource<Model> itemAcaciaHangingSign();

        @Nullable Resource<Model> itemAcaciaLeaves();

        @Nullable Resource<Model> itemAcaciaLog();

        @Nullable Resource<Model> itemAcaciaPlanks();

        @Nullable Resource<Model> itemAcaciaPressurePlate();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSign();

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemAcaciaTrapdoor();

        @Nullable Resource<Model> itemAcaciaWood();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAir();

        @Nullable Resource<Model> itemAllaySpawnEgg();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAmethystBlock();

        @Nullable Resource<Model> itemAmethystBud();

        @Nullable Resource<Model> itemAmethystCluster();

        @Nullable Resource<Model> itemAmethystShard();

        @Nullable Resource<Model> itemAncientDebris();

        @Nullable Resource<Model> itemAndesite();

        @Nullable Resource<Model> itemAndesiteSlab();

        @Nullable Resource<Model> itemAndesiteStairs();

        @Nullable Resource<Model> itemAndesiteWall();

        @Nullable Resource<Model> itemAnglerPotterySherd();

        @Nullable Resource<Model> itemAnvil();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArcherPotterySherd();

        @Nullable Resource<Model> itemArmadilloScute();

        @Nullable Resource<Model> itemArmadilloSpawnEgg();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArmsUpPotterySherd();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemAxolotlBucket();

        @Nullable Resource<Model> itemAxolotlSpawnEgg();

        @Nullable Resource<Model> itemAzalea();

        @Nullable Resource<Model> itemAzaleaLeaves();

        @Nullable Resource<Model> itemAzureBluet();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBamboo();

        @Nullable Resource<Model> itemBambooBlock();

        @Nullable Resource<Model> itemBambooButton();

        @Nullable Resource<Model> itemBambooChestRaft();

        @Nullable Resource<Model> itemBambooDoor();

        @Nullable Resource<Model> itemBambooFence();

        @Nullable Resource<Model> itemBambooFenceGate();

        @Nullable Resource<Model> itemBambooHangingSign();

        @Nullable Resource<Model> itemBambooMosaic();

        @Nullable Resource<Model> itemBambooMosaicSlab();

        @Nullable Resource<Model> itemBambooMosaicStairs();

        @Nullable Resource<Model> itemBambooPlanks();

        @Nullable Resource<Model> itemBambooPressurePlate();

        @Nullable Resource<Model> itemBambooRaft();

        @Nullable Resource<Model> itemBambooSign();

        @Nullable Resource<Model> itemBambooSlab();

        @Nullable Resource<Model> itemBambooStairs();

        @Nullable Resource<Model> itemBambooTrapdoor();

        @Nullable Resource<Model> itemBarrel();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBasalt();

        @Nullable Resource<Model> itemBatSpawnEgg();

        @Nullable Resource<Model> itemBeacon();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeeNest();

        @Nullable Resource<Model> itemBeeSpawnEgg();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBeehive();

        @Nullable Resource<Model> itemBeetroot();

        @Nullable Resource<Model> itemBeetrootSeeds();

        @Nullable Resource<Model> itemBeetrootSoup();

        @Nullable Resource<Model> itemBell();

        @Nullable Resource<Model> itemBigDripleaf();

        @Nullable Resource<Model> itemBirchBoat();

        @Nullable Resource<Model> itemBirchButton();

        @Nullable Resource<Model> itemBirchChestBoat();

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchFence();

        @Nullable Resource<Model> itemBirchFenceGate();

        @Nullable Resource<Model> itemBirchHangingSign();

        @Nullable Resource<Model> itemBirchLeaves();

        @Nullable Resource<Model> itemBirchLog();

        @Nullable Resource<Model> itemBirchPlanks();

        @Nullable Resource<Model> itemBirchPressurePlate();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSign();

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemBirchTrapdoor();

        @Nullable Resource<Model> itemBirchWood();

        @Nullable Resource<Model> itemBlackBanner();

        @Nullable Resource<Model> itemBlackBed();

        @Nullable Resource<Model> itemBlackCandle();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackConcrete();

        @Nullable Resource<Model> itemBlackConcretePowder();

        @Nullable Resource<Model> itemBlackDye();

        @Nullable Resource<Model> itemBlackGlazedTerracotta();

        @Nullable Resource<Model> itemBlackShulkerBox();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlackTerracotta();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlackstone();

        @Nullable Resource<Model> itemBlackstoneSlab();

        @Nullable Resource<Model> itemBlackstoneStairs();

        @Nullable Resource<Model> itemBlackstoneWall();

        @Nullable Resource<Model> itemBladePotterySherd();

        @Nullable Resource<Model> itemBlastFurnace();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlazeSpawnEgg();

        @Nullable Resource<Model> itemBlueBanner();

        @Nullable Resource<Model> itemBlueBed();

        @Nullable Resource<Model> itemBlueCandle();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueConcrete();

        @Nullable Resource<Model> itemBlueConcretePowder();

        @Nullable Resource<Model> itemBlueDye();

        @Nullable Resource<Model> itemBlueGlazedTerracotta();

        @Nullable Resource<Model> itemBlueIce();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueShulkerBox();

        @Nullable Resource<Model> itemBlueStainedGlass();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBlueTerracotta();

        @Nullable Resource<Model> itemBlueWool();

        @Nullable Resource<Model> itemBoggedSpawnEgg();

        @Nullable Resource<Model> itemBoltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBoneBlock();

        @Nullable Resource<Model> itemBoneMeal();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBookshelf();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowPulling0();

        @Nullable Resource<Model> itemBowPulling1();

        @Nullable Resource<Model> itemBowPulling2();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBrainCoral();

        @Nullable Resource<Model> itemBrainCoralBlock();

        @Nullable Resource<Model> itemBrainCoralFan();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBreezeRod();

        @Nullable Resource<Model> itemBreezeSpawnEgg();

        @Nullable Resource<Model> itemBrewerPotterySherd();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBrickWall();

        @Nullable Resource<Model> itemBricks();

        @Nullable Resource<Model> itemBrokenElytra();

        @Nullable Resource<Model> itemBrownBanner();

        @Nullable Resource<Model> itemBrownBed();

        @Nullable Resource<Model> itemBrownCandle();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownConcrete();

        @Nullable Resource<Model> itemBrownConcretePowder();

        @Nullable Resource<Model> itemBrownDye();

        @Nullable Resource<Model> itemBrownGlazedTerracotta();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownMushroomBlock();

        @Nullable Resource<Model> itemBrownShulkerBox();

        @Nullable Resource<Model> itemBrownStainedGlass();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemBrownTerracotta();

        @Nullable Resource<Model> itemBrownWool();

        @Nullable Resource<Model> itemBrush();

        @Nullable Resource<Model> itemBrushBrushing0();

        @Nullable Resource<Model> itemBrushBrushing1();

        @Nullable Resource<Model> itemBrushBrushing2();

        @Nullable Resource<Model> itemBubbleCoral();

        @Nullable Resource<Model> itemBubbleCoralBlock();

        @Nullable Resource<Model> itemBubbleCoralFan();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemBuddingAmethyst();

        @Nullable Resource<Model> itemBundle();

        @Nullable Resource<Model> itemBundleFilled();

        @Nullable Resource<Model> itemBurnPotterySherd();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCalcite();

        @Nullable Resource<Model> itemCalibratedSculkSensor();

        @Nullable Resource<Model> itemCamelSpawnEgg();

        @Nullable Resource<Model> itemCampfire();

        @Nullable Resource<Model> itemCandle();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCartographyTable();

        @Nullable Resource<Model> itemCarvedPumpkin();

        @Nullable Resource<Model> itemCatSpawnEgg();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemCaveSpiderSpawnEgg();

        @Nullable Resource<Model> itemChain();

        @Nullable Resource<Model> itemChainCommandBlock();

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

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemCherryBoat();

        @Nullable Resource<Model> itemCherryButton();

        @Nullable Resource<Model> itemCherryChestBoat();

        @Nullable Resource<Model> itemCherryDoor();

        @Nullable Resource<Model> itemCherryFence();

        @Nullable Resource<Model> itemCherryFenceGate();

        @Nullable Resource<Model> itemCherryHangingSign();

        @Nullable Resource<Model> itemCherryLeaves();

        @Nullable Resource<Model> itemCherryLog();

        @Nullable Resource<Model> itemCherryPlanks();

        @Nullable Resource<Model> itemCherryPressurePlate();

        @Nullable Resource<Model> itemCherrySapling();

        @Nullable Resource<Model> itemCherrySign();

        @Nullable Resource<Model> itemCherrySlab();

        @Nullable Resource<Model> itemCherryStairs();

        @Nullable Resource<Model> itemCherryTrapdoor();

        @Nullable Resource<Model> itemCherryWood();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChickenSpawnEgg();

        @Nullable Resource<Model> itemChippedAnvil();

        @Nullable Resource<Model> itemChiseledBookshelf();

        @Nullable Resource<Model> itemChiseledCopper();

        @Nullable Resource<Model> itemChiseledDeepslate();

        @Nullable Resource<Model> itemChiseledNetherBricks();

        @Nullable Resource<Model> itemChiseledPolishedBlackstone();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemChiseledRedSandstone();

        @Nullable Resource<Model> itemChiseledSandstone();

        @Nullable Resource<Model> itemChiseledStoneBricks();

        @Nullable Resource<Model> itemChiseledTuff();

        @Nullable Resource<Model> itemChiseledTuffBricks();

        @Nullable Resource<Model> itemChorusFlower();

        @Nullable Resource<Model> itemChorusFruit();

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

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoalBlock();

        @Nullable Resource<Model> itemCoalOre();

        @Nullable Resource<Model> itemCoarseDirt();

        @Nullable Resource<Model> itemCoastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemCobbledDeepslate();

        @Nullable Resource<Model> itemCobbledDeepslateSlab();

        @Nullable Resource<Model> itemCobbledDeepslateStairs();

        @Nullable Resource<Model> itemCobbledDeepslateWall();

        @Nullable Resource<Model> itemCobblestone();

        @Nullable Resource<Model> itemCobblestoneSlab();

        @Nullable Resource<Model> itemCobblestoneStairs();

        @Nullable Resource<Model> itemCobblestoneWall();

        @Nullable Resource<Model> itemCobweb();

        @Nullable Resource<Model> itemCocoaBeans();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCodBucket();

        @Nullable Resource<Model> itemCodSpawnEgg();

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

        @Nullable Resource<Model> itemComposter();

        @Nullable Resource<Model> itemConduit();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCopperBlock();

        @Nullable Resource<Model> itemCopperBulb();

        @Nullable Resource<Model> itemCopperDoor();

        @Nullable Resource<Model> itemCopperGrate();

        @Nullable Resource<Model> itemCopperIngot();

        @Nullable Resource<Model> itemCopperOre();

        @Nullable Resource<Model> itemCopperTrapdoor();

        @Nullable Resource<Model> itemCornflower();

        @Nullable Resource<Model> itemCowSpawnEgg();

        @Nullable Resource<Model> itemCrackedDeepslateBricks();

        @Nullable Resource<Model> itemCrackedDeepslateTiles();

        @Nullable Resource<Model> itemCrackedNetherBricks();

        @Nullable Resource<Model> itemCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> itemCrackedStoneBricks();

        @Nullable Resource<Model> itemCrafter();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCreeperBannerPattern();

        @Nullable Resource<Model> itemCreeperHead();

        @Nullable Resource<Model> itemCreeperSpawnEgg();

        @Nullable Resource<Model> itemCrimsonButton();

        @Nullable Resource<Model> itemCrimsonDoor();

        @Nullable Resource<Model> itemCrimsonFence();

        @Nullable Resource<Model> itemCrimsonFenceGate();

        @Nullable Resource<Model> itemCrimsonFungus();

        @Nullable Resource<Model> itemCrimsonHangingSign();

        @Nullable Resource<Model> itemCrimsonHyphae();

        @Nullable Resource<Model> itemCrimsonNylium();

        @Nullable Resource<Model> itemCrimsonPlanks();

        @Nullable Resource<Model> itemCrimsonPressurePlate();

        @Nullable Resource<Model> itemCrimsonRoots();

        @Nullable Resource<Model> itemCrimsonSign();

        @Nullable Resource<Model> itemCrimsonSlab();

        @Nullable Resource<Model> itemCrimsonStairs();

        @Nullable Resource<Model> itemCrimsonStem();

        @Nullable Resource<Model> itemCrimsonTrapdoor();

        @Nullable Resource<Model> itemCrossbow();

        @Nullable Resource<Model> itemCrossbowArrow();

        @Nullable Resource<Model> itemCrossbowFirework();

        @Nullable Resource<Model> itemCrossbowPulling0();

        @Nullable Resource<Model> itemCrossbowPulling1();

        @Nullable Resource<Model> itemCrossbowPulling2();

        @Nullable Resource<Model> itemCryingObsidian();

        @Nullable Resource<Model> itemCutCopper();

        @Nullable Resource<Model> itemCutCopperSlab();

        @Nullable Resource<Model> itemCutCopperStairs();

        @Nullable Resource<Model> itemCutRedSandstone();

        @Nullable Resource<Model> itemCutRedSandstoneSlab();

        @Nullable Resource<Model> itemCutSandstone();

        @Nullable Resource<Model> itemCutSandstoneSlab();

        @Nullable Resource<Model> itemCyanBanner();

        @Nullable Resource<Model> itemCyanBed();

        @Nullable Resource<Model> itemCyanCandle();

        @Nullable Resource<Model> itemCyanCarpet();

        @Nullable Resource<Model> itemCyanConcrete();

        @Nullable Resource<Model> itemCyanConcretePowder();

        @Nullable Resource<Model> itemCyanDye();

        @Nullable Resource<Model> itemCyanGlazedTerracotta();

        @Nullable Resource<Model> itemCyanShulkerBox();

        @Nullable Resource<Model> itemCyanStainedGlass();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemCyanTerracotta();

        @Nullable Resource<Model> itemCyanWool();

        @Nullable Resource<Model> itemDamagedAnvil();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDangerPotterySherd();

        @Nullable Resource<Model> itemDarkOakBoat();

        @Nullable Resource<Model> itemDarkOakButton();

        @Nullable Resource<Model> itemDarkOakChestBoat();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakFence();

        @Nullable Resource<Model> itemDarkOakFenceGate();

        @Nullable Resource<Model> itemDarkOakHangingSign();

        @Nullable Resource<Model> itemDarkOakLeaves();

        @Nullable Resource<Model> itemDarkOakLog();

        @Nullable Resource<Model> itemDarkOakPlanks();

        @Nullable Resource<Model> itemDarkOakPressurePlate();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSign();

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemDarkOakTrapdoor();

        @Nullable Resource<Model> itemDarkOakWood();

        @Nullable Resource<Model> itemDarkPrismarine();

        @Nullable Resource<Model> itemDarkPrismarineSlab();

        @Nullable Resource<Model> itemDarkPrismarineStairs();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDeadBrainCoral();

        @Nullable Resource<Model> itemDeadBrainCoralBlock();

        @Nullable Resource<Model> itemDeadBrainCoralFan();

        @Nullable Resource<Model> itemDeadBubbleCoral();

        @Nullable Resource<Model> itemDeadBubbleCoralBlock();

        @Nullable Resource<Model> itemDeadBubbleCoralFan();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDeadFireCoral();

        @Nullable Resource<Model> itemDeadFireCoralBlock();

        @Nullable Resource<Model> itemDeadFireCoralFan();

        @Nullable Resource<Model> itemDeadHornCoral();

        @Nullable Resource<Model> itemDeadHornCoralBlock();

        @Nullable Resource<Model> itemDeadHornCoralFan();

        @Nullable Resource<Model> itemDeadTubeCoral();

        @Nullable Resource<Model> itemDeadTubeCoralBlock();

        @Nullable Resource<Model> itemDeadTubeCoralFan();

        @Nullable Resource<Model> itemDebugStick();

        @Nullable Resource<Model> itemDecoratedPot();

        @Nullable Resource<Model> itemDeepslate();

        @Nullable Resource<Model> itemDeepslateBrickSlab();

        @Nullable Resource<Model> itemDeepslateBrickStairs();

        @Nullable Resource<Model> itemDeepslateBrickWall();

        @Nullable Resource<Model> itemDeepslateBricks();

        @Nullable Resource<Model> itemDeepslateCoalOre();

        @Nullable Resource<Model> itemDeepslateCopperOre();

        @Nullable Resource<Model> itemDeepslateDiamondOre();

        @Nullable Resource<Model> itemDeepslateEmeraldOre();

        @Nullable Resource<Model> itemDeepslateGoldOre();

        @Nullable Resource<Model> itemDeepslateIronOre();

        @Nullable Resource<Model> itemDeepslateLapisOre();

        @Nullable Resource<Model> itemDeepslateRedstoneOre();

        @Nullable Resource<Model> itemDeepslateTileSlab();

        @Nullable Resource<Model> itemDeepslateTileStairs();

        @Nullable Resource<Model> itemDeepslateTileWall();

        @Nullable Resource<Model> itemDeepslateTiles();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBlock();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondBootsAmethystTrim();

        @Nullable Resource<Model> itemDiamondBootsCopperTrim();

        @Nullable Resource<Model> itemDiamondBootsDiamondDarkerTrim();

        @Nullable Resource<Model> itemDiamondBootsEmeraldTrim();

        @Nullable Resource<Model> itemDiamondBootsGoldTrim();

        @Nullable Resource<Model> itemDiamondBootsIronTrim();

        @Nullable Resource<Model> itemDiamondBootsLapisTrim();

        @Nullable Resource<Model> itemDiamondBootsNetheriteTrim();

        @Nullable Resource<Model> itemDiamondBootsQuartzTrim();

        @Nullable Resource<Model> itemDiamondBootsRedstoneTrim();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondChestplateAmethystTrim();

        @Nullable Resource<Model> itemDiamondChestplateCopperTrim();

        @Nullable Resource<Model> itemDiamondChestplateDiamondDarkerTrim();

        @Nullable Resource<Model> itemDiamondChestplateEmeraldTrim();

        @Nullable Resource<Model> itemDiamondChestplateGoldTrim();

        @Nullable Resource<Model> itemDiamondChestplateIronTrim();

        @Nullable Resource<Model> itemDiamondChestplateLapisTrim();

        @Nullable Resource<Model> itemDiamondChestplateNetheriteTrim();

        @Nullable Resource<Model> itemDiamondChestplateQuartzTrim();

        @Nullable Resource<Model> itemDiamondChestplateRedstoneTrim();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHelmetAmethystTrim();

        @Nullable Resource<Model> itemDiamondHelmetCopperTrim();

        @Nullable Resource<Model> itemDiamondHelmetDiamondDarkerTrim();

        @Nullable Resource<Model> itemDiamondHelmetEmeraldTrim();

        @Nullable Resource<Model> itemDiamondHelmetGoldTrim();

        @Nullable Resource<Model> itemDiamondHelmetIronTrim();

        @Nullable Resource<Model> itemDiamondHelmetLapisTrim();

        @Nullable Resource<Model> itemDiamondHelmetNetheriteTrim();

        @Nullable Resource<Model> itemDiamondHelmetQuartzTrim();

        @Nullable Resource<Model> itemDiamondHelmetRedstoneTrim();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondLeggingsAmethystTrim();

        @Nullable Resource<Model> itemDiamondLeggingsCopperTrim();

        @Nullable Resource<Model> itemDiamondLeggingsDiamondDarkerTrim();

        @Nullable Resource<Model> itemDiamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemDiamondLeggingsGoldTrim();

        @Nullable Resource<Model> itemDiamondLeggingsIronTrim();

        @Nullable Resource<Model> itemDiamondLeggingsLapisTrim();

        @Nullable Resource<Model> itemDiamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemDiamondLeggingsQuartzTrim();

        @Nullable Resource<Model> itemDiamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemDiamondOre();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDiorite();

        @Nullable Resource<Model> itemDioriteSlab();

        @Nullable Resource<Model> itemDioriteStairs();

        @Nullable Resource<Model> itemDioriteWall();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDirtPath();

        @Nullable Resource<Model> itemDiscFragment5();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDolphinSpawnEgg();

        @Nullable Resource<Model> itemDonkeySpawnEgg();

        @Nullable Resource<Model> itemDragonBreath();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemDragonHead();

        @Nullable Resource<Model> itemDriedKelp();

        @Nullable Resource<Model> itemDriedKelpBlock();

        @Nullable Resource<Model> itemDripstoneBlock();

        @Nullable Resource<Model> itemDropper();

        @Nullable Resource<Model> itemDrownedSpawnEgg();

        @Nullable Resource<Model> itemDuneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemEchoShard();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemElderGuardianSpawnEgg();

        @Nullable Resource<Model> itemElytra();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEmeraldBlock();

        @Nullable Resource<Model> itemEmeraldOre();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemEnchantedGoldenApple();

        @Nullable Resource<Model> itemEnchantingTable();

        @Nullable Resource<Model> itemEndCrystal();

        @Nullable Resource<Model> itemEndPortalFrame();

        @Nullable Resource<Model> itemEndRod();

        @Nullable Resource<Model> itemEndStone();

        @Nullable Resource<Model> itemEndStoneBrickSlab();

        @Nullable Resource<Model> itemEndStoneBrickStairs();

        @Nullable Resource<Model> itemEndStoneBrickWall();

        @Nullable Resource<Model> itemEndStoneBricks();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderDragonSpawnEgg();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemEndermanSpawnEgg();

        @Nullable Resource<Model> itemEndermiteSpawnEgg();

        @Nullable Resource<Model> itemEvokerSpawnEgg();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemExplorerPotterySherd();

        @Nullable Resource<Model> itemExposedChiseledCopper();

        @Nullable Resource<Model> itemExposedCopper();

        @Nullable Resource<Model> itemExposedCopperBulb();

        @Nullable Resource<Model> itemExposedCopperDoor();

        @Nullable Resource<Model> itemExposedCopperGrate();

        @Nullable Resource<Model> itemExposedCopperTrapdoor();

        @Nullable Resource<Model> itemExposedCutCopper();

        @Nullable Resource<Model> itemExposedCutCopperSlab();

        @Nullable Resource<Model> itemExposedCutCopperStairs();

        @Nullable Resource<Model> itemEyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireCoral();

        @Nullable Resource<Model> itemFireCoralBlock();

        @Nullable Resource<Model> itemFireCoralFan();

        @Nullable Resource<Model> itemFireworkRocket();

        @Nullable Resource<Model> itemFireworkStar();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFletchingTable();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemFlowBannerPattern();

        @Nullable Resource<Model> itemFlowPotterySherd();

        @Nullable Resource<Model> itemFlowerBannerPattern();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFloweringAzalea();

        @Nullable Resource<Model> itemFloweringAzaleaLeaves();

        @Nullable Resource<Model> itemFoxSpawnEgg();

        @Nullable Resource<Model> itemFriendPotterySherd();

        @Nullable Resource<Model> itemFrogSpawnEgg();

        @Nullable Resource<Model> itemFrogspawn();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGenerated();

        @Nullable Resource<Model> itemGhastSpawnEgg();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGildedBlackstone();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlisteringMelonSlice();

        @Nullable Resource<Model> itemGlobeBannerPattern();

        @Nullable Resource<Model> itemGlowBerries();

        @Nullable Resource<Model> itemGlowInkSac();

        @Nullable Resource<Model> itemGlowItemFrame();

        @Nullable Resource<Model> itemGlowLichen();

        @Nullable Resource<Model> itemGlowSquidSpawnEgg();

        @Nullable Resource<Model> itemGlowstone();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoatHorn();

        @Nullable Resource<Model> itemGoatSpawnEgg();

        @Nullable Resource<Model> itemGoldBlock();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldOre();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenBootsAmethystTrim();

        @Nullable Resource<Model> itemGoldenBootsCopperTrim();

        @Nullable Resource<Model> itemGoldenBootsDiamondTrim();

        @Nullable Resource<Model> itemGoldenBootsEmeraldTrim();

        @Nullable Resource<Model> itemGoldenBootsGoldDarkerTrim();

        @Nullable Resource<Model> itemGoldenBootsIronTrim();

        @Nullable Resource<Model> itemGoldenBootsLapisTrim();

        @Nullable Resource<Model> itemGoldenBootsNetheriteTrim();

        @Nullable Resource<Model> itemGoldenBootsQuartzTrim();

        @Nullable Resource<Model> itemGoldenBootsRedstoneTrim();

        @Nullable Resource<Model> itemGoldenCarrot();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenChestplateAmethystTrim();

        @Nullable Resource<Model> itemGoldenChestplateCopperTrim();

        @Nullable Resource<Model> itemGoldenChestplateDiamondTrim();

        @Nullable Resource<Model> itemGoldenChestplateEmeraldTrim();

        @Nullable Resource<Model> itemGoldenChestplateGoldDarkerTrim();

        @Nullable Resource<Model> itemGoldenChestplateIronTrim();

        @Nullable Resource<Model> itemGoldenChestplateLapisTrim();

        @Nullable Resource<Model> itemGoldenChestplateNetheriteTrim();

        @Nullable Resource<Model> itemGoldenChestplateQuartzTrim();

        @Nullable Resource<Model> itemGoldenChestplateRedstoneTrim();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHelmetAmethystTrim();

        @Nullable Resource<Model> itemGoldenHelmetCopperTrim();

        @Nullable Resource<Model> itemGoldenHelmetDiamondTrim();

        @Nullable Resource<Model> itemGoldenHelmetEmeraldTrim();

        @Nullable Resource<Model> itemGoldenHelmetGoldDarkerTrim();

        @Nullable Resource<Model> itemGoldenHelmetIronTrim();

        @Nullable Resource<Model> itemGoldenHelmetLapisTrim();

        @Nullable Resource<Model> itemGoldenHelmetNetheriteTrim();

        @Nullable Resource<Model> itemGoldenHelmetQuartzTrim();

        @Nullable Resource<Model> itemGoldenHelmetRedstoneTrim();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenLeggingsAmethystTrim();

        @Nullable Resource<Model> itemGoldenLeggingsCopperTrim();

        @Nullable Resource<Model> itemGoldenLeggingsDiamondTrim();

        @Nullable Resource<Model> itemGoldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemGoldenLeggingsGoldDarkerTrim();

        @Nullable Resource<Model> itemGoldenLeggingsIronTrim();

        @Nullable Resource<Model> itemGoldenLeggingsLapisTrim();

        @Nullable Resource<Model> itemGoldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemGoldenLeggingsQuartzTrim();

        @Nullable Resource<Model> itemGoldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGraniteSlab();

        @Nullable Resource<Model> itemGraniteStairs();

        @Nullable Resource<Model> itemGraniteWall();

        @Nullable Resource<Model> itemGrassBlock();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayBanner();

        @Nullable Resource<Model> itemGrayBed();

        @Nullable Resource<Model> itemGrayCandle();

        @Nullable Resource<Model> itemGrayCarpet();

        @Nullable Resource<Model> itemGrayConcrete();

        @Nullable Resource<Model> itemGrayConcretePowder();

        @Nullable Resource<Model> itemGrayDye();

        @Nullable Resource<Model> itemGrayGlazedTerracotta();

        @Nullable Resource<Model> itemGrayShulkerBox();

        @Nullable Resource<Model> itemGrayStainedGlass();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGrayTerracotta();

        @Nullable Resource<Model> itemGrayWool();

        @Nullable Resource<Model> itemGreenBanner();

        @Nullable Resource<Model> itemGreenBed();

        @Nullable Resource<Model> itemGreenCandle();

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenConcrete();

        @Nullable Resource<Model> itemGreenConcretePowder();

        @Nullable Resource<Model> itemGreenDye();

        @Nullable Resource<Model> itemGreenGlazedTerracotta();

        @Nullable Resource<Model> itemGreenShulkerBox();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGreenTerracotta();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGrindstone();

        @Nullable Resource<Model> itemGuardianSpawnEgg();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemGusterBannerPattern();

        @Nullable Resource<Model> itemGusterPotterySherd();

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldMace();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHangingRoots();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeartOfTheSea();

        @Nullable Resource<Model> itemHeartPotterySherd();

        @Nullable Resource<Model> itemHeartbreakPotterySherd();

        @Nullable Resource<Model> itemHeavyCore();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHoglinSpawnEgg();

        @Nullable Resource<Model> itemHoneyBlock();

        @Nullable Resource<Model> itemHoneyBottle();

        @Nullable Resource<Model> itemHoneycomb();

        @Nullable Resource<Model> itemHoneycombBlock();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHornCoral();

        @Nullable Resource<Model> itemHornCoralBlock();

        @Nullable Resource<Model> itemHornCoralFan();

        @Nullable Resource<Model> itemHorseSpawnEgg();

        @Nullable Resource<Model> itemHostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemHowlPotterySherd();

        @Nullable Resource<Model> itemHuskSpawnEgg();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemInfestedChiseledStoneBricks();

        @Nullable Resource<Model> itemInfestedCobblestone();

        @Nullable Resource<Model> itemInfestedCrackedStoneBricks();

        @Nullable Resource<Model> itemInfestedDeepslate();

        @Nullable Resource<Model> itemInfestedMossyStoneBricks();

        @Nullable Resource<Model> itemInfestedStone();

        @Nullable Resource<Model> itemInfestedStoneBricks();

        @Nullable Resource<Model> itemInkSac();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBlock();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronBootsAmethystTrim();

        @Nullable Resource<Model> itemIronBootsCopperTrim();

        @Nullable Resource<Model> itemIronBootsDiamondTrim();

        @Nullable Resource<Model> itemIronBootsEmeraldTrim();

        @Nullable Resource<Model> itemIronBootsGoldTrim();

        @Nullable Resource<Model> itemIronBootsIronDarkerTrim();

        @Nullable Resource<Model> itemIronBootsLapisTrim();

        @Nullable Resource<Model> itemIronBootsNetheriteTrim();

        @Nullable Resource<Model> itemIronBootsQuartzTrim();

        @Nullable Resource<Model> itemIronBootsRedstoneTrim();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronChestplateAmethystTrim();

        @Nullable Resource<Model> itemIronChestplateCopperTrim();

        @Nullable Resource<Model> itemIronChestplateDiamondTrim();

        @Nullable Resource<Model> itemIronChestplateEmeraldTrim();

        @Nullable Resource<Model> itemIronChestplateGoldTrim();

        @Nullable Resource<Model> itemIronChestplateIronDarkerTrim();

        @Nullable Resource<Model> itemIronChestplateLapisTrim();

        @Nullable Resource<Model> itemIronChestplateNetheriteTrim();

        @Nullable Resource<Model> itemIronChestplateQuartzTrim();

        @Nullable Resource<Model> itemIronChestplateRedstoneTrim();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronGolemSpawnEgg();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHelmetAmethystTrim();

        @Nullable Resource<Model> itemIronHelmetCopperTrim();

        @Nullable Resource<Model> itemIronHelmetDiamondTrim();

        @Nullable Resource<Model> itemIronHelmetEmeraldTrim();

        @Nullable Resource<Model> itemIronHelmetGoldTrim();

        @Nullable Resource<Model> itemIronHelmetIronDarkerTrim();

        @Nullable Resource<Model> itemIronHelmetLapisTrim();

        @Nullable Resource<Model> itemIronHelmetNetheriteTrim();

        @Nullable Resource<Model> itemIronHelmetQuartzTrim();

        @Nullable Resource<Model> itemIronHelmetRedstoneTrim();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronLeggingsAmethystTrim();

        @Nullable Resource<Model> itemIronLeggingsCopperTrim();

        @Nullable Resource<Model> itemIronLeggingsDiamondTrim();

        @Nullable Resource<Model> itemIronLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemIronLeggingsGoldTrim();

        @Nullable Resource<Model> itemIronLeggingsIronDarkerTrim();

        @Nullable Resource<Model> itemIronLeggingsLapisTrim();

        @Nullable Resource<Model> itemIronLeggingsNetheriteTrim();

        @Nullable Resource<Model> itemIronLeggingsQuartzTrim();

        @Nullable Resource<Model> itemIronLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemIronNugget();

        @Nullable Resource<Model> itemIronOre();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemIronTrapdoor();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJackOLantern();

        @Nullable Resource<Model> itemJigsaw();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleButton();

        @Nullable Resource<Model> itemJungleChestBoat();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleFence();

        @Nullable Resource<Model> itemJungleFenceGate();

        @Nullable Resource<Model> itemJungleHangingSign();

        @Nullable Resource<Model> itemJungleLeaves();

        @Nullable Resource<Model> itemJungleLog();

        @Nullable Resource<Model> itemJunglePlanks();

        @Nullable Resource<Model> itemJunglePressurePlate();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSign();

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemJungleTrapdoor();

        @Nullable Resource<Model> itemJungleWood();

        @Nullable Resource<Model> itemKelp();

        @Nullable Resource<Model> itemKnowledgeBook();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLantern();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisLazuli();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLargeAmethystBud();

        @Nullable Resource<Model> itemLargeFern();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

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

        @Nullable Resource<Model> itemLectern();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLight();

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

        @Nullable Resource<Model> itemLightBlueBanner();

        @Nullable Resource<Model> itemLightBlueBed();

        @Nullable Resource<Model> itemLightBlueCandle();

        @Nullable Resource<Model> itemLightBlueCarpet();

        @Nullable Resource<Model> itemLightBlueConcrete();

        @Nullable Resource<Model> itemLightBlueConcretePowder();

        @Nullable Resource<Model> itemLightBlueDye();

        @Nullable Resource<Model> itemLightBlueGlazedTerracotta();

        @Nullable Resource<Model> itemLightBlueShulkerBox();

        @Nullable Resource<Model> itemLightBlueStainedGlass();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightBlueTerracotta();

        @Nullable Resource<Model> itemLightBlueWool();

        @Nullable Resource<Model> itemLightGrayBanner();

        @Nullable Resource<Model> itemLightGrayBed();

        @Nullable Resource<Model> itemLightGrayCandle();

        @Nullable Resource<Model> itemLightGrayCarpet();

        @Nullable Resource<Model> itemLightGrayConcrete();

        @Nullable Resource<Model> itemLightGrayConcretePowder();

        @Nullable Resource<Model> itemLightGrayDye();

        @Nullable Resource<Model> itemLightGrayGlazedTerracotta();

        @Nullable Resource<Model> itemLightGrayShulkerBox();

        @Nullable Resource<Model> itemLightGrayStainedGlass();

        @Nullable Resource<Model> itemLightGrayStainedGlassPane();

        @Nullable Resource<Model> itemLightGrayTerracotta();

        @Nullable Resource<Model> itemLightGrayWool();

        @Nullable Resource<Model> itemLightWeightedPressurePlate();

        @Nullable Resource<Model> itemLightningRod();

        @Nullable Resource<Model> itemLilac();

        @Nullable Resource<Model> itemLilyOfTheValley();

        @Nullable Resource<Model> itemLilyPad();

        @Nullable Resource<Model> itemLimeBanner();

        @Nullable Resource<Model> itemLimeBed();

        @Nullable Resource<Model> itemLimeCandle();

        @Nullable Resource<Model> itemLimeCarpet();

        @Nullable Resource<Model> itemLimeConcrete();

        @Nullable Resource<Model> itemLimeConcretePowder();

        @Nullable Resource<Model> itemLimeDye();

        @Nullable Resource<Model> itemLimeGlazedTerracotta();

        @Nullable Resource<Model> itemLimeShulkerBox();

        @Nullable Resource<Model> itemLimeStainedGlass();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLimeTerracotta();

        @Nullable Resource<Model> itemLimeWool();

        @Nullable Resource<Model> itemLingeringPotion();

        @Nullable Resource<Model> itemLlamaSpawnEgg();

        @Nullable Resource<Model> itemLodestone();

        @Nullable Resource<Model> itemLoom();

        @Nullable Resource<Model> itemMace();

        @Nullable Resource<Model> itemMagentaBanner();

        @Nullable Resource<Model> itemMagentaBed();

        @Nullable Resource<Model> itemMagentaCandle();

        @Nullable Resource<Model> itemMagentaCarpet();

        @Nullable Resource<Model> itemMagentaConcrete();

        @Nullable Resource<Model> itemMagentaConcretePowder();

        @Nullable Resource<Model> itemMagentaDye();

        @Nullable Resource<Model> itemMagentaGlazedTerracotta();

        @Nullable Resource<Model> itemMagentaShulkerBox();

        @Nullable Resource<Model> itemMagentaStainedGlass();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemMagentaTerracotta();

        @Nullable Resource<Model> itemMagentaWool();

        @Nullable Resource<Model> itemMagmaBlock();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMagmaCubeSpawnEgg();

        @Nullable Resource<Model> itemMangroveBoat();

        @Nullable Resource<Model> itemMangroveButton();

        @Nullable Resource<Model> itemMangroveChestBoat();

        @Nullable Resource<Model> itemMangroveDoor();

        @Nullable Resource<Model> itemMangroveFence();

        @Nullable Resource<Model> itemMangroveFenceGate();

        @Nullable Resource<Model> itemMangroveHangingSign();

        @Nullable Resource<Model> itemMangroveLeaves();

        @Nullable Resource<Model> itemMangroveLog();

        @Nullable Resource<Model> itemMangrovePlanks();

        @Nullable Resource<Model> itemMangrovePressurePlate();

        @Nullable Resource<Model> itemMangrovePropagule();

        @Nullable Resource<Model> itemMangroveRoots();

        @Nullable Resource<Model> itemMangroveSign();

        @Nullable Resource<Model> itemMangroveSlab();

        @Nullable Resource<Model> itemMangroveStairs();

        @Nullable Resource<Model> itemMangroveTrapdoor();

        @Nullable Resource<Model> itemMangroveWood();

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMediumAmethystBud();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMelonSlice();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMinerPotterySherd();

        @Nullable Resource<Model> itemMojangBannerPattern();

        @Nullable Resource<Model> itemMooshroomSpawnEgg();

        @Nullable Resource<Model> itemMossBlock();

        @Nullable Resource<Model> itemMossCarpet();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMossyCobblestoneSlab();

        @Nullable Resource<Model> itemMossyCobblestoneStairs();

        @Nullable Resource<Model> itemMossyCobblestoneWall();

        @Nullable Resource<Model> itemMossyStoneBrickSlab();

        @Nullable Resource<Model> itemMossyStoneBrickStairs();

        @Nullable Resource<Model> itemMossyStoneBrickWall();

        @Nullable Resource<Model> itemMossyStoneBricks();

        @Nullable Resource<Model> itemMournerPotterySherd();

        @Nullable Resource<Model> itemMud();

        @Nullable Resource<Model> itemMudBrickSlab();

        @Nullable Resource<Model> itemMudBrickStairs();

        @Nullable Resource<Model> itemMudBrickWall();

        @Nullable Resource<Model> itemMudBricks();

        @Nullable Resource<Model> itemMuddyMangroveRoots();

        @Nullable Resource<Model> itemMuleSpawnEgg();

        @Nullable Resource<Model> itemMushroomStem();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMusicDisc11();

        @Nullable Resource<Model> itemMusicDisc13();

        @Nullable Resource<Model> itemMusicDisc5();

        @Nullable Resource<Model> itemMusicDiscBlocks();

        @Nullable Resource<Model> itemMusicDiscCat();

        @Nullable Resource<Model> itemMusicDiscChirp();

        @Nullable Resource<Model> itemMusicDiscFar();

        @Nullable Resource<Model> itemMusicDiscMall();

        @Nullable Resource<Model> itemMusicDiscMellohi();

        @Nullable Resource<Model> itemMusicDiscOtherside();

        @Nullable Resource<Model> itemMusicDiscPigstep();

        @Nullable Resource<Model> itemMusicDiscRelic();

        @Nullable Resource<Model> itemMusicDiscStal();

        @Nullable Resource<Model> itemMusicDiscStrad();

        @Nullable Resource<Model> itemMusicDiscWait();

        @Nullable Resource<Model> itemMusicDiscWard();

        @Nullable Resource<Model> itemMutton();

        @Nullable Resource<Model> itemMycelium();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemNautilusShell();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherBrickFence();

        @Nullable Resource<Model> itemNetherBrickSlab();

        @Nullable Resource<Model> itemNetherBrickStairs();

        @Nullable Resource<Model> itemNetherBrickWall();

        @Nullable Resource<Model> itemNetherBricks();

        @Nullable Resource<Model> itemNetherGoldOre();

        @Nullable Resource<Model> itemNetherQuartzOre();

        @Nullable Resource<Model> itemNetherSprouts();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherWartBlock();

        @Nullable Resource<Model> itemNetheriteAxe();

        @Nullable Resource<Model> itemNetheriteBlock();

        @Nullable Resource<Model> itemNetheriteBoots();

        @Nullable Resource<Model> itemNetheriteBootsAmethystTrim();

        @Nullable Resource<Model> itemNetheriteBootsCopperTrim();

        @Nullable Resource<Model> itemNetheriteBootsDiamondTrim();

        @Nullable Resource<Model> itemNetheriteBootsEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteBootsGoldTrim();

        @Nullable Resource<Model> itemNetheriteBootsIronTrim();

        @Nullable Resource<Model> itemNetheriteBootsLapisTrim();

        @Nullable Resource<Model> itemNetheriteBootsNetheriteDarkerTrim();

        @Nullable Resource<Model> itemNetheriteBootsQuartzTrim();

        @Nullable Resource<Model> itemNetheriteBootsRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteChestplate();

        @Nullable Resource<Model> itemNetheriteChestplateAmethystTrim();

        @Nullable Resource<Model> itemNetheriteChestplateCopperTrim();

        @Nullable Resource<Model> itemNetheriteChestplateDiamondTrim();

        @Nullable Resource<Model> itemNetheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteChestplateGoldTrim();

        @Nullable Resource<Model> itemNetheriteChestplateIronTrim();

        @Nullable Resource<Model> itemNetheriteChestplateLapisTrim();

        @Nullable Resource<Model> itemNetheriteChestplateNetheriteDarkerTrim();

        @Nullable Resource<Model> itemNetheriteChestplateQuartzTrim();

        @Nullable Resource<Model> itemNetheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteHelmet();

        @Nullable Resource<Model> itemNetheriteHelmetAmethystTrim();

        @Nullable Resource<Model> itemNetheriteHelmetCopperTrim();

        @Nullable Resource<Model> itemNetheriteHelmetDiamondTrim();

        @Nullable Resource<Model> itemNetheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteHelmetGoldTrim();

        @Nullable Resource<Model> itemNetheriteHelmetIronTrim();

        @Nullable Resource<Model> itemNetheriteHelmetLapisTrim();

        @Nullable Resource<Model> itemNetheriteHelmetNetheriteDarkerTrim();

        @Nullable Resource<Model> itemNetheriteHelmetQuartzTrim();

        @Nullable Resource<Model> itemNetheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> itemNetheriteHoe();

        @Nullable Resource<Model> itemNetheriteIngot();

        @Nullable Resource<Model> itemNetheriteLeggings();

        @Nullable Resource<Model> itemNetheriteLeggingsAmethystTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsCopperTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsDiamondTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsEmeraldTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsGoldTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsIronTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsLapisTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsNetheriteDarkerTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> itemNetheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> itemNetheritePickaxe();

        @Nullable Resource<Model> itemNetheriteScrap();

        @Nullable Resource<Model> itemNetheriteShovel();

        @Nullable Resource<Model> itemNetheriteSword();

        @Nullable Resource<Model> itemNetheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteBlock();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakButton();

        @Nullable Resource<Model> itemOakChestBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

        @Nullable Resource<Model> itemOakHangingSign();

        @Nullable Resource<Model> itemOakLeaves();

        @Nullable Resource<Model> itemOakLog();

        @Nullable Resource<Model> itemOakPlanks();

        @Nullable Resource<Model> itemOakPressurePlate();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSign();

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemOakTrapdoor();

        @Nullable Resource<Model> itemOakWood();

        @Nullable Resource<Model> itemObserver();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOcelotSpawnEgg();

        @Nullable Resource<Model> itemOchreFroglight();

        @Nullable Resource<Model> itemOminousBottle();

        @Nullable Resource<Model> itemOminousTrialKey();

        @Nullable Resource<Model> itemOrangeBanner();

        @Nullable Resource<Model> itemOrangeBed();

        @Nullable Resource<Model> itemOrangeCandle();

        @Nullable Resource<Model> itemOrangeCarpet();

        @Nullable Resource<Model> itemOrangeConcrete();

        @Nullable Resource<Model> itemOrangeConcretePowder();

        @Nullable Resource<Model> itemOrangeDye();

        @Nullable Resource<Model> itemOrangeGlazedTerracotta();

        @Nullable Resource<Model> itemOrangeShulkerBox();

        @Nullable Resource<Model> itemOrangeStainedGlass();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeTerracotta();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOrangeWool();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemOxidizedChiseledCopper();

        @Nullable Resource<Model> itemOxidizedCopper();

        @Nullable Resource<Model> itemOxidizedCopperBulb();

        @Nullable Resource<Model> itemOxidizedCopperDoor();

        @Nullable Resource<Model> itemOxidizedCopperGrate();

        @Nullable Resource<Model> itemOxidizedCopperTrapdoor();

        @Nullable Resource<Model> itemOxidizedCutCopper();

        @Nullable Resource<Model> itemOxidizedCutCopperSlab();

        @Nullable Resource<Model> itemOxidizedCutCopperStairs();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPackedMud();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPandaSpawnEgg();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemParrotSpawnEgg();

        @Nullable Resource<Model> itemPearlescentFroglight();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPetrifiedOakSlab();

        @Nullable Resource<Model> itemPhantomMembrane();

        @Nullable Resource<Model> itemPhantomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemPiglinBannerPattern();

        @Nullable Resource<Model> itemPiglinBruteSpawnEgg();

        @Nullable Resource<Model> itemPiglinHead();

        @Nullable Resource<Model> itemPiglinSpawnEgg();

        @Nullable Resource<Model> itemPillagerSpawnEgg();

        @Nullable Resource<Model> itemPinkBanner();

        @Nullable Resource<Model> itemPinkBed();

        @Nullable Resource<Model> itemPinkCandle();

        @Nullable Resource<Model> itemPinkCarpet();

        @Nullable Resource<Model> itemPinkConcrete();

        @Nullable Resource<Model> itemPinkConcretePowder();

        @Nullable Resource<Model> itemPinkDye();

        @Nullable Resource<Model> itemPinkGlazedTerracotta();

        @Nullable Resource<Model> itemPinkPetals();

        @Nullable Resource<Model> itemPinkShulkerBox();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkTerracotta();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPitcherPlant();

        @Nullable Resource<Model> itemPitcherPod();

        @Nullable Resource<Model> itemPlayerHead();

        @Nullable Resource<Model> itemPlentyPotterySherd();

        @Nullable Resource<Model> itemPodzol();

        @Nullable Resource<Model> itemPointedDripstone();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPolarBearSpawnEgg();

        @Nullable Resource<Model> itemPolishedAndesite();

        @Nullable Resource<Model> itemPolishedAndesiteSlab();

        @Nullable Resource<Model> itemPolishedAndesiteStairs();

        @Nullable Resource<Model> itemPolishedBasalt();

        @Nullable Resource<Model> itemPolishedBlackstone();

        @Nullable Resource<Model> itemPolishedBlackstoneBrickSlab();

        @Nullable Resource<Model> itemPolishedBlackstoneBrickStairs();

        @Nullable Resource<Model> itemPolishedBlackstoneBrickWall();

        @Nullable Resource<Model> itemPolishedBlackstoneBricks();

        @Nullable Resource<Model> itemPolishedBlackstoneButton();

        @Nullable Resource<Model> itemPolishedBlackstonePressurePlate();

        @Nullable Resource<Model> itemPolishedBlackstoneSlab();

        @Nullable Resource<Model> itemPolishedBlackstoneStairs();

        @Nullable Resource<Model> itemPolishedBlackstoneWall();

        @Nullable Resource<Model> itemPolishedDeepslate();

        @Nullable Resource<Model> itemPolishedDeepslateSlab();

        @Nullable Resource<Model> itemPolishedDeepslateStairs();

        @Nullable Resource<Model> itemPolishedDeepslateWall();

        @Nullable Resource<Model> itemPolishedDiorite();

        @Nullable Resource<Model> itemPolishedDioriteSlab();

        @Nullable Resource<Model> itemPolishedDioriteStairs();

        @Nullable Resource<Model> itemPolishedGranite();

        @Nullable Resource<Model> itemPolishedGraniteSlab();

        @Nullable Resource<Model> itemPolishedGraniteStairs();

        @Nullable Resource<Model> itemPolishedTuff();

        @Nullable Resource<Model> itemPolishedTuffSlab();

        @Nullable Resource<Model> itemPolishedTuffStairs();

        @Nullable Resource<Model> itemPolishedTuffWall();

        @Nullable Resource<Model> itemPoppedChorusFruit();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPotion();

        @Nullable Resource<Model> itemPowderSnowBucket();

        @Nullable Resource<Model> itemPoweredRail();

        @Nullable Resource<Model> itemPrismarine();

        @Nullable Resource<Model> itemPrismarineBrickSlab();

        @Nullable Resource<Model> itemPrismarineBrickStairs();

        @Nullable Resource<Model> itemPrismarineBricks();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPrismarineSlab();

        @Nullable Resource<Model> itemPrismarineStairs();

        @Nullable Resource<Model> itemPrismarineWall();

        @Nullable Resource<Model> itemPrizePotterySherd();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPufferfishBucket();

        @Nullable Resource<Model> itemPufferfishSpawnEgg();

        @Nullable Resource<Model> itemPumpkin();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleBanner();

        @Nullable Resource<Model> itemPurpleBed();

        @Nullable Resource<Model> itemPurpleCandle();

        @Nullable Resource<Model> itemPurpleCarpet();

        @Nullable Resource<Model> itemPurpleConcrete();

        @Nullable Resource<Model> itemPurpleConcretePowder();

        @Nullable Resource<Model> itemPurpleDye();

        @Nullable Resource<Model> itemPurpleGlazedTerracotta();

        @Nullable Resource<Model> itemPurpleShulkerBox();

        @Nullable Resource<Model> itemPurpleStainedGlass();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemPurpleTerracotta();

        @Nullable Resource<Model> itemPurpleWool();

        @Nullable Resource<Model> itemPurpurBlock();

        @Nullable Resource<Model> itemPurpurPillar();

        @Nullable Resource<Model> itemPurpurSlab();

        @Nullable Resource<Model> itemPurpurStairs();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemQuartzBlock();

        @Nullable Resource<Model> itemQuartzBricks();

        @Nullable Resource<Model> itemQuartzPillar();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitSpawnEgg();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRaiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemRavagerSpawnEgg();

        @Nullable Resource<Model> itemRawCopper();

        @Nullable Resource<Model> itemRawCopperBlock();

        @Nullable Resource<Model> itemRawGold();

        @Nullable Resource<Model> itemRawGoldBlock();

        @Nullable Resource<Model> itemRawIron();

        @Nullable Resource<Model> itemRawIronBlock();

        @Nullable Resource<Model> itemRecoveryCompass();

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

        @Nullable Resource<Model> itemRedBanner();

        @Nullable Resource<Model> itemRedBed();

        @Nullable Resource<Model> itemRedCandle();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedConcrete();

        @Nullable Resource<Model> itemRedConcretePowder();

        @Nullable Resource<Model> itemRedDye();

        @Nullable Resource<Model> itemRedGlazedTerracotta();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedNetherBrickSlab();

        @Nullable Resource<Model> itemRedNetherBrickStairs();

        @Nullable Resource<Model> itemRedNetherBrickWall();

        @Nullable Resource<Model> itemRedNetherBricks();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedSandstone();

        @Nullable Resource<Model> itemRedSandstoneSlab();

        @Nullable Resource<Model> itemRedSandstoneStairs();

        @Nullable Resource<Model> itemRedSandstoneWall();

        @Nullable Resource<Model> itemRedShulkerBox();

        @Nullable Resource<Model> itemRedStainedGlass();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedTerracotta();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRedWool();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneBlock();

        @Nullable Resource<Model> itemRedstoneLamp();

        @Nullable Resource<Model> itemRedstoneOre();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemReinforcedDeepslate();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRepeatingCommandBlock();

        @Nullable Resource<Model> itemRespawnAnchor();

        @Nullable Resource<Model> itemRibArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemRootedDirt();

        @Nullable Resource<Model> itemRoseBush();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSalmonBucket();

        @Nullable Resource<Model> itemSalmonSpawnEgg();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemSandstoneWall();

        @Nullable Resource<Model> itemScaffolding();

        @Nullable Resource<Model> itemScrapePotterySherd();

        @Nullable Resource<Model> itemSculk();

        @Nullable Resource<Model> itemSculkCatalyst();

        @Nullable Resource<Model> itemSculkSensor();

        @Nullable Resource<Model> itemSculkShrieker();

        @Nullable Resource<Model> itemSculkVein();

        @Nullable Resource<Model> itemSeaLantern();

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

        @Nullable Resource<Model> itemShortGrass();

        @Nullable Resource<Model> itemShroomlight();

        @Nullable Resource<Model> itemShulkerBox();

        @Nullable Resource<Model> itemShulkerShell();

        @Nullable Resource<Model> itemShulkerSpawnEgg();

        @Nullable Resource<Model> itemSilenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSilverfishSpawnEgg();

        @Nullable Resource<Model> itemSkeletonHorseSpawnEgg();

        @Nullable Resource<Model> itemSkeletonSkull();

        @Nullable Resource<Model> itemSkeletonSpawnEgg();

        @Nullable Resource<Model> itemSkullBannerPattern();

        @Nullable Resource<Model> itemSkullPotterySherd();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSlimeBlock();

        @Nullable Resource<Model> itemSlimeSpawnEgg();

        @Nullable Resource<Model> itemSmallAmethystBud();

        @Nullable Resource<Model> itemSmallDripleaf();

        @Nullable Resource<Model> itemSmithingTable();

        @Nullable Resource<Model> itemSmoker();

        @Nullable Resource<Model> itemSmoothBasalt();

        @Nullable Resource<Model> itemSmoothQuartz();

        @Nullable Resource<Model> itemSmoothQuartzSlab();

        @Nullable Resource<Model> itemSmoothQuartzStairs();

        @Nullable Resource<Model> itemSmoothRedSandstone();

        @Nullable Resource<Model> itemSmoothRedSandstoneSlab();

        @Nullable Resource<Model> itemSmoothRedSandstoneStairs();

        @Nullable Resource<Model> itemSmoothSandstone();

        @Nullable Resource<Model> itemSmoothSandstoneSlab();

        @Nullable Resource<Model> itemSmoothSandstoneStairs();

        @Nullable Resource<Model> itemSmoothStone();

        @Nullable Resource<Model> itemSmoothStoneSlab();

        @Nullable Resource<Model> itemSnifferEgg();

        @Nullable Resource<Model> itemSnifferSpawnEgg();

        @Nullable Resource<Model> itemSnortPotterySherd();

        @Nullable Resource<Model> itemSnoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowBlock();

        @Nullable Resource<Model> itemSnowGolemSpawnEgg();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulCampfire();

        @Nullable Resource<Model> itemSoulLantern();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSoulSoil();

        @Nullable Resource<Model> itemSoulTorch();

        @Nullable Resource<Model> itemSpawner();

        @Nullable Resource<Model> itemSpectralArrow();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSpiderSpawnEgg();

        @Nullable Resource<Model> itemSpireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemSplashPotion();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemSporeBlossom();

        @Nullable Resource<Model> itemSpruceBoat();

        @Nullable Resource<Model> itemSpruceButton();

        @Nullable Resource<Model> itemSpruceChestBoat();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceFence();

        @Nullable Resource<Model> itemSpruceFenceGate();

        @Nullable Resource<Model> itemSpruceHangingSign();

        @Nullable Resource<Model> itemSpruceLeaves();

        @Nullable Resource<Model> itemSpruceLog();

        @Nullable Resource<Model> itemSprucePlanks();

        @Nullable Resource<Model> itemSprucePressurePlate();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSign();

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemSpruceTrapdoor();

        @Nullable Resource<Model> itemSpruceWood();

        @Nullable Resource<Model> itemSpyglass();

        @Nullable Resource<Model> itemSpyglassInHand();

        @Nullable Resource<Model> itemSquidSpawnEgg();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneBrickWall();

        @Nullable Resource<Model> itemStoneBricks();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSlab();

        @Nullable Resource<Model> itemStoneStairs();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStonecutter();

        @Nullable Resource<Model> itemStraySpawnEgg();

        @Nullable Resource<Model> itemStriderSpawnEgg();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStrippedAcaciaLog();

        @Nullable Resource<Model> itemStrippedAcaciaWood();

        @Nullable Resource<Model> itemStrippedBambooBlock();

        @Nullable Resource<Model> itemStrippedBirchLog();

        @Nullable Resource<Model> itemStrippedBirchWood();

        @Nullable Resource<Model> itemStrippedCherryLog();

        @Nullable Resource<Model> itemStrippedCherryWood();

        @Nullable Resource<Model> itemStrippedCrimsonHyphae();

        @Nullable Resource<Model> itemStrippedCrimsonStem();

        @Nullable Resource<Model> itemStrippedDarkOakLog();

        @Nullable Resource<Model> itemStrippedDarkOakWood();

        @Nullable Resource<Model> itemStrippedJungleLog();

        @Nullable Resource<Model> itemStrippedJungleWood();

        @Nullable Resource<Model> itemStrippedMangroveLog();

        @Nullable Resource<Model> itemStrippedMangroveWood();

        @Nullable Resource<Model> itemStrippedOakLog();

        @Nullable Resource<Model> itemStrippedOakWood();

        @Nullable Resource<Model> itemStrippedSpruceLog();

        @Nullable Resource<Model> itemStrippedSpruceWood();

        @Nullable Resource<Model> itemStrippedWarpedHyphae();

        @Nullable Resource<Model> itemStrippedWarpedStem();

        @Nullable Resource<Model> itemStructureBlock();

        @Nullable Resource<Model> itemStructureVoid();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSugarCane();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSuspiciousGravel();

        @Nullable Resource<Model> itemSuspiciousSand();

        @Nullable Resource<Model> itemSuspiciousStew();

        @Nullable Resource<Model> itemSweetBerries();

        @Nullable Resource<Model> itemTadpoleBucket();

        @Nullable Resource<Model> itemTadpoleSpawnEgg();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTarget();

        @Nullable Resource<Model> itemTemplateBanner();

        @Nullable Resource<Model> itemTemplateBed();

        @Nullable Resource<Model> itemTemplateMusicDisc();

        @Nullable Resource<Model> itemTemplateShulkerBox();

        @Nullable Resource<Model> itemTemplateSkull();

        @Nullable Resource<Model> itemTemplateSpawnEgg();

        @Nullable Resource<Model> itemTerracotta();

        @Nullable Resource<Model> itemTideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemTintedGlass();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTootingGoatHorn();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTorchflower();

        @Nullable Resource<Model> itemTorchflowerSeeds();

        @Nullable Resource<Model> itemTotemOfUndying();

        @Nullable Resource<Model> itemTraderLlamaSpawnEgg();

        @Nullable Resource<Model> itemTrappedChest();

        @Nullable Resource<Model> itemTrialKey();

        @Nullable Resource<Model> itemTrialSpawner();

        @Nullable Resource<Model> itemTrident();

        @Nullable Resource<Model> itemTridentInHand();

        @Nullable Resource<Model> itemTridentThrowing();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemTropicalFish();

        @Nullable Resource<Model> itemTropicalFishBucket();

        @Nullable Resource<Model> itemTropicalFishSpawnEgg();

        @Nullable Resource<Model> itemTubeCoral();

        @Nullable Resource<Model> itemTubeCoralBlock();

        @Nullable Resource<Model> itemTubeCoralFan();

        @Nullable Resource<Model> itemTuff();

        @Nullable Resource<Model> itemTuffBrickSlab();

        @Nullable Resource<Model> itemTuffBrickStairs();

        @Nullable Resource<Model> itemTuffBrickWall();

        @Nullable Resource<Model> itemTuffBricks();

        @Nullable Resource<Model> itemTuffSlab();

        @Nullable Resource<Model> itemTuffStairs();

        @Nullable Resource<Model> itemTuffWall();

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

        @Nullable Resource<Model> itemTurtleScute();

        @Nullable Resource<Model> itemTurtleSpawnEgg();

        @Nullable Resource<Model> itemTwistingVines();

        @Nullable Resource<Model> itemVault();

        @Nullable Resource<Model> itemVerdantFroglight();

        @Nullable Resource<Model> itemVexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemVexSpawnEgg();

        @Nullable Resource<Model> itemVillagerSpawnEgg();

        @Nullable Resource<Model> itemVindicatorSpawnEgg();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWanderingTraderSpawnEgg();

        @Nullable Resource<Model> itemWardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWardenSpawnEgg();

        @Nullable Resource<Model> itemWarpedButton();

        @Nullable Resource<Model> itemWarpedDoor();

        @Nullable Resource<Model> itemWarpedFence();

        @Nullable Resource<Model> itemWarpedFenceGate();

        @Nullable Resource<Model> itemWarpedFungus();

        @Nullable Resource<Model> itemWarpedFungusOnAStick();

        @Nullable Resource<Model> itemWarpedHangingSign();

        @Nullable Resource<Model> itemWarpedHyphae();

        @Nullable Resource<Model> itemWarpedNylium();

        @Nullable Resource<Model> itemWarpedPlanks();

        @Nullable Resource<Model> itemWarpedPressurePlate();

        @Nullable Resource<Model> itemWarpedRoots();

        @Nullable Resource<Model> itemWarpedSign();

        @Nullable Resource<Model> itemWarpedSlab();

        @Nullable Resource<Model> itemWarpedStairs();

        @Nullable Resource<Model> itemWarpedStem();

        @Nullable Resource<Model> itemWarpedTrapdoor();

        @Nullable Resource<Model> itemWarpedWartBlock();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWaxedChiseledCopper();

        @Nullable Resource<Model> itemWaxedCopperBlock();

        @Nullable Resource<Model> itemWaxedCopperBulb();

        @Nullable Resource<Model> itemWaxedCopperDoor();

        @Nullable Resource<Model> itemWaxedCopperGrate();

        @Nullable Resource<Model> itemWaxedCopperTrapdoor();

        @Nullable Resource<Model> itemWaxedCutCopper();

        @Nullable Resource<Model> itemWaxedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedExposedChiseledCopper();

        @Nullable Resource<Model> itemWaxedExposedCopper();

        @Nullable Resource<Model> itemWaxedExposedCopperBulb();

        @Nullable Resource<Model> itemWaxedExposedCopperDoor();

        @Nullable Resource<Model> itemWaxedExposedCopperGrate();

        @Nullable Resource<Model> itemWaxedExposedCopperTrapdoor();

        @Nullable Resource<Model> itemWaxedExposedCutCopper();

        @Nullable Resource<Model> itemWaxedExposedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedExposedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedOxidizedChiseledCopper();

        @Nullable Resource<Model> itemWaxedOxidizedCopper();

        @Nullable Resource<Model> itemWaxedOxidizedCopperBulb();

        @Nullable Resource<Model> itemWaxedOxidizedCopperDoor();

        @Nullable Resource<Model> itemWaxedOxidizedCopperGrate();

        @Nullable Resource<Model> itemWaxedOxidizedCopperTrapdoor();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopper();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedWeatheredChiseledCopper();

        @Nullable Resource<Model> itemWaxedWeatheredCopper();

        @Nullable Resource<Model> itemWaxedWeatheredCopperBulb();

        @Nullable Resource<Model> itemWaxedWeatheredCopperDoor();

        @Nullable Resource<Model> itemWaxedWeatheredCopperGrate();

        @Nullable Resource<Model> itemWaxedWeatheredCopperTrapdoor();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopper();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopperSlab();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopperStairs();

        @Nullable Resource<Model> itemWayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWeatheredChiseledCopper();

        @Nullable Resource<Model> itemWeatheredCopper();

        @Nullable Resource<Model> itemWeatheredCopperBulb();

        @Nullable Resource<Model> itemWeatheredCopperDoor();

        @Nullable Resource<Model> itemWeatheredCopperGrate();

        @Nullable Resource<Model> itemWeatheredCopperTrapdoor();

        @Nullable Resource<Model> itemWeatheredCutCopper();

        @Nullable Resource<Model> itemWeatheredCutCopperSlab();

        @Nullable Resource<Model> itemWeatheredCutCopperStairs();

        @Nullable Resource<Model> itemWeepingVines();

        @Nullable Resource<Model> itemWetSponge();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteBanner();

        @Nullable Resource<Model> itemWhiteBed();

        @Nullable Resource<Model> itemWhiteCandle();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteConcrete();

        @Nullable Resource<Model> itemWhiteConcretePowder();

        @Nullable Resource<Model> itemWhiteDye();

        @Nullable Resource<Model> itemWhiteGlazedTerracotta();

        @Nullable Resource<Model> itemWhiteShulkerBox();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteTerracotta();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> itemWindCharge();

        @Nullable Resource<Model> itemWitchSpawnEgg();

        @Nullable Resource<Model> itemWitherRose();

        @Nullable Resource<Model> itemWitherSkeletonSkull();

        @Nullable Resource<Model> itemWitherSkeletonSpawnEgg();

        @Nullable Resource<Model> itemWitherSpawnEgg();

        @Nullable Resource<Model> itemWolfArmor();

        @Nullable Resource<Model> itemWolfSpawnEgg();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowBanner();

        @Nullable Resource<Model> itemYellowBed();

        @Nullable Resource<Model> itemYellowCandle();

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowConcrete();

        @Nullable Resource<Model> itemYellowConcretePowder();

        @Nullable Resource<Model> itemYellowDye();

        @Nullable Resource<Model> itemYellowGlazedTerracotta();

        @Nullable Resource<Model> itemYellowShulkerBox();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemYellowTerracotta();

        @Nullable Resource<Model> itemYellowWool();

        @Nullable Resource<Model> itemZoglinSpawnEgg();

        @Nullable Resource<Model> itemZombieHead();

        @Nullable Resource<Model> itemZombieHorseSpawnEgg();

        @Nullable Resource<Model> itemZombieSpawnEgg();

        @Nullable Resource<Model> itemZombieVillagerSpawnEgg();

        @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg();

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
