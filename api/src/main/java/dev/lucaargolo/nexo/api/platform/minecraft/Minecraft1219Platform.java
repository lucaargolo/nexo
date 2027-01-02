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
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1219Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft1215Platform.Data data();

    @NotNull Minecraft1216Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1205Platform.SoundsEvent event();

        @NotNull SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull Minecraft1217Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBlock block();

        @NotNull LootsBrush brush();

        @NotNull LootsCarve carve();

        @NotNull LootsChargedCreeper chargedCreeper();

        @NotNull Minecraft1205Platform.LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull LootsGameplay gameplay();

        @NotNull LootsHarvest harvest();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

        @NotNull Minecraft1205Platform.LootsSpawner spawner();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull PropertiesBlock block();

        @NotNull Minecraft1130Platform.PropertiesFluid fluid();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft1215Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull Minecraft1216Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull ImagesMisc misc();

        @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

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

        @NotNull Minecraft1215Platform.BiomeTags biome();

        @NotNull Minecraft1215Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull Minecraft1160Platform.BlockShapes blockShape();

        @NotNull Minecraft190Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft1120Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft190Platform.FluidSounds fluidSound();

        @NotNull Minecraft1216Platform.SoundChannels soundChannel();

        @NotNull Minecraft1215Platform.BiomeColors biomeColor();

        @NotNull Minecraft1160Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft1180Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft1160Platform.RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks {

        @NotNull Feature.Identity<BlockBase> acaciaButton();

        @NotNull Feature.Identity<BlockBase> acaciaDoor();

        @NotNull Feature.Identity<BlockBase> acaciaFence();

        @NotNull Feature.Identity<BlockBase> acaciaFenceGate();

        @NotNull Feature.Identity<BlockBase> acaciaHangingSign();

        @NotNull Feature.Identity<BlockBase> acaciaLeaves();

        @NotNull Feature.Identity<BlockBase> acaciaLog();

        @NotNull Feature.Identity<BlockBase> acaciaPlanks();

        @NotNull Feature.Identity<BlockBase> acaciaPressurePlate();

        @NotNull Feature.Identity<BlockBase> acaciaSapling();

        @NotNull Feature.Identity<BlockBase> acaciaShelf();

        @NotNull Feature.Identity<BlockBase> acaciaSign();

        @NotNull Feature.Identity<BlockBase> acaciaSlab();

        @NotNull Feature.Identity<BlockBase> acaciaStairs();

        @NotNull Feature.Identity<BlockBase> acaciaTrapdoor();

        @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign();

        @NotNull Feature.Identity<BlockBase> acaciaWallSign();

        @NotNull Feature.Identity<BlockBase> acaciaWood();

        @NotNull Feature.Identity<BlockBase> activatorRail();

        @NotNull Feature.Identity<BlockBase> air();

        @NotNull Feature.Identity<BlockBase> allium();

        @NotNull Feature.Identity<BlockBase> amethystBlock();

        @NotNull Feature.Identity<BlockBase> amethystCluster();

        @NotNull Feature.Identity<BlockBase> ancientDebris();

        @NotNull Feature.Identity<BlockBase> andesite();

        @NotNull Feature.Identity<BlockBase> andesiteSlab();

        @NotNull Feature.Identity<BlockBase> andesiteStairs();

        @NotNull Feature.Identity<BlockBase> andesiteWall();

        @NotNull Feature.Identity<BlockBase> anvil();

        @NotNull Feature.Identity<BlockBase> attachedMelonStem();

        @NotNull Feature.Identity<BlockBase> attachedPumpkinStem();

        @NotNull Feature.Identity<BlockBase> azalea();

        @NotNull Feature.Identity<BlockBase> azaleaLeaves();

        @NotNull Feature.Identity<BlockBase> azureBluet();

        @NotNull Feature.Identity<BlockBase> bamboo();

        @NotNull Feature.Identity<BlockBase> bambooBlock();

        @NotNull Feature.Identity<BlockBase> bambooButton();

        @NotNull Feature.Identity<BlockBase> bambooDoor();

        @NotNull Feature.Identity<BlockBase> bambooFence();

        @NotNull Feature.Identity<BlockBase> bambooFenceGate();

        @NotNull Feature.Identity<BlockBase> bambooHangingSign();

        @NotNull Feature.Identity<BlockBase> bambooMosaic();

        @NotNull Feature.Identity<BlockBase> bambooMosaicSlab();

        @NotNull Feature.Identity<BlockBase> bambooMosaicStairs();

        @NotNull Feature.Identity<BlockBase> bambooPlanks();

        @NotNull Feature.Identity<BlockBase> bambooPressurePlate();

        @NotNull Feature.Identity<BlockBase> bambooSapling();

        @NotNull Feature.Identity<BlockBase> bambooShelf();

        @NotNull Feature.Identity<BlockBase> bambooSign();

        @NotNull Feature.Identity<BlockBase> bambooSlab();

        @NotNull Feature.Identity<BlockBase> bambooStairs();

        @NotNull Feature.Identity<BlockBase> bambooTrapdoor();

        @NotNull Feature.Identity<BlockBase> bambooWallHangingSign();

        @NotNull Feature.Identity<BlockBase> bambooWallSign();

        @NotNull Feature.Identity<BlockBase> barrel();

        @NotNull Feature.Identity<BlockBase> barrier();

        @NotNull Feature.Identity<BlockBase> basalt();

        @NotNull Feature.Identity<BlockBase> beacon();

        @NotNull Feature.Identity<BlockBase> bedrock();

        @NotNull Feature.Identity<BlockBase> beeNest();

        @NotNull Feature.Identity<BlockBase> beehive();

        @NotNull Feature.Identity<BlockBase> beetroots();

        @NotNull Feature.Identity<BlockBase> bell();

        @NotNull Feature.Identity<BlockBase> bigDripleaf();

        @NotNull Feature.Identity<BlockBase> bigDripleafStem();

        @NotNull Feature.Identity<BlockBase> birchButton();

        @NotNull Feature.Identity<BlockBase> birchDoor();

        @NotNull Feature.Identity<BlockBase> birchFence();

        @NotNull Feature.Identity<BlockBase> birchFenceGate();

        @NotNull Feature.Identity<BlockBase> birchHangingSign();

        @NotNull Feature.Identity<BlockBase> birchLeaves();

        @NotNull Feature.Identity<BlockBase> birchLog();

        @NotNull Feature.Identity<BlockBase> birchPlanks();

        @NotNull Feature.Identity<BlockBase> birchPressurePlate();

        @NotNull Feature.Identity<BlockBase> birchSapling();

        @NotNull Feature.Identity<BlockBase> birchShelf();

        @NotNull Feature.Identity<BlockBase> birchSign();

        @NotNull Feature.Identity<BlockBase> birchSlab();

        @NotNull Feature.Identity<BlockBase> birchStairs();

        @NotNull Feature.Identity<BlockBase> birchTrapdoor();

        @NotNull Feature.Identity<BlockBase> birchWallHangingSign();

        @NotNull Feature.Identity<BlockBase> birchWallSign();

        @NotNull Feature.Identity<BlockBase> birchWood();

        @NotNull Feature.Identity<BlockBase> blackBanner();

        @NotNull Feature.Identity<BlockBase> blackBed();

        @NotNull Feature.Identity<BlockBase> blackCandle();

        @NotNull Feature.Identity<BlockBase> blackCandleCake();

        @NotNull Feature.Identity<BlockBase> blackCarpet();

        @NotNull Feature.Identity<BlockBase> blackConcrete();

        @NotNull Feature.Identity<BlockBase> blackConcretePowder();

        @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> blackShulkerBox();

        @NotNull Feature.Identity<BlockBase> blackStainedGlass();

        @NotNull Feature.Identity<BlockBase> blackStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> blackTerracotta();

        @NotNull Feature.Identity<BlockBase> blackWallBanner();

        @NotNull Feature.Identity<BlockBase> blackWool();

        @NotNull Feature.Identity<BlockBase> blackstone();

        @NotNull Feature.Identity<BlockBase> blackstoneSlab();

        @NotNull Feature.Identity<BlockBase> blackstoneStairs();

        @NotNull Feature.Identity<BlockBase> blackstoneWall();

        @NotNull Feature.Identity<BlockBase> blastFurnace();

        @NotNull Feature.Identity<BlockBase> blueBanner();

        @NotNull Feature.Identity<BlockBase> blueBed();

        @NotNull Feature.Identity<BlockBase> blueCandle();

        @NotNull Feature.Identity<BlockBase> blueCandleCake();

        @NotNull Feature.Identity<BlockBase> blueCarpet();

        @NotNull Feature.Identity<BlockBase> blueConcrete();

        @NotNull Feature.Identity<BlockBase> blueConcretePowder();

        @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> blueIce();

        @NotNull Feature.Identity<BlockBase> blueOrchid();

        @NotNull Feature.Identity<BlockBase> blueShulkerBox();

        @NotNull Feature.Identity<BlockBase> blueStainedGlass();

        @NotNull Feature.Identity<BlockBase> blueStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> blueTerracotta();

        @NotNull Feature.Identity<BlockBase> blueWallBanner();

        @NotNull Feature.Identity<BlockBase> blueWool();

        @NotNull Feature.Identity<BlockBase> boneBlock();

        @NotNull Feature.Identity<BlockBase> bookshelf();

        @NotNull Feature.Identity<BlockBase> brainCoral();

        @NotNull Feature.Identity<BlockBase> brainCoralBlock();

        @NotNull Feature.Identity<BlockBase> brainCoralFan();

        @NotNull Feature.Identity<BlockBase> brainCoralWallFan();

        @NotNull Feature.Identity<BlockBase> brewingStand();

        @NotNull Feature.Identity<BlockBase> brickSlab();

        @NotNull Feature.Identity<BlockBase> brickStairs();

        @NotNull Feature.Identity<BlockBase> brickWall();

        @NotNull Feature.Identity<BlockBase> bricks();

        @NotNull Feature.Identity<BlockBase> brownBanner();

        @NotNull Feature.Identity<BlockBase> brownBed();

        @NotNull Feature.Identity<BlockBase> brownCandle();

        @NotNull Feature.Identity<BlockBase> brownCandleCake();

        @NotNull Feature.Identity<BlockBase> brownCarpet();

        @NotNull Feature.Identity<BlockBase> brownConcrete();

        @NotNull Feature.Identity<BlockBase> brownConcretePowder();

        @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> brownMushroom();

        @NotNull Feature.Identity<BlockBase> brownMushroomBlock();

        @NotNull Feature.Identity<BlockBase> brownShulkerBox();

        @NotNull Feature.Identity<BlockBase> brownStainedGlass();

        @NotNull Feature.Identity<BlockBase> brownStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> brownTerracotta();

        @NotNull Feature.Identity<BlockBase> brownWallBanner();

        @NotNull Feature.Identity<BlockBase> brownWool();

        @NotNull Feature.Identity<BlockBase> bubbleColumn();

        @NotNull Feature.Identity<BlockBase> bubbleCoral();

        @NotNull Feature.Identity<BlockBase> bubbleCoralBlock();

        @NotNull Feature.Identity<BlockBase> bubbleCoralFan();

        @NotNull Feature.Identity<BlockBase> bubbleCoralWallFan();

        @NotNull Feature.Identity<BlockBase> buddingAmethyst();

        @NotNull Feature.Identity<BlockBase> bush();

        @NotNull Feature.Identity<BlockBase> cactus();

        @NotNull Feature.Identity<BlockBase> cactusFlower();

        @NotNull Feature.Identity<BlockBase> cake();

        @NotNull Feature.Identity<BlockBase> calcite();

        @NotNull Feature.Identity<BlockBase> calibratedSculkSensor();

        @NotNull Feature.Identity<BlockBase> campfire();

        @NotNull Feature.Identity<BlockBase> candle();

        @NotNull Feature.Identity<BlockBase> candleCake();

        @NotNull Feature.Identity<BlockBase> carrots();

        @NotNull Feature.Identity<BlockBase> cartographyTable();

        @NotNull Feature.Identity<BlockBase> carvedPumpkin();

        @NotNull Feature.Identity<BlockBase> cauldron();

        @NotNull Feature.Identity<BlockBase> caveAir();

        @NotNull Feature.Identity<BlockBase> caveVines();

        @NotNull Feature.Identity<BlockBase> caveVinesPlant();

        @NotNull Feature.Identity<BlockBase> chainCommandBlock();

        @NotNull Feature.Identity<BlockBase> cherryButton();

        @NotNull Feature.Identity<BlockBase> cherryDoor();

        @NotNull Feature.Identity<BlockBase> cherryFence();

        @NotNull Feature.Identity<BlockBase> cherryFenceGate();

        @NotNull Feature.Identity<BlockBase> cherryHangingSign();

        @NotNull Feature.Identity<BlockBase> cherryLeaves();

        @NotNull Feature.Identity<BlockBase> cherryLog();

        @NotNull Feature.Identity<BlockBase> cherryPlanks();

        @NotNull Feature.Identity<BlockBase> cherryPressurePlate();

        @NotNull Feature.Identity<BlockBase> cherrySapling();

        @NotNull Feature.Identity<BlockBase> cherryShelf();

        @NotNull Feature.Identity<BlockBase> cherrySign();

        @NotNull Feature.Identity<BlockBase> cherrySlab();

        @NotNull Feature.Identity<BlockBase> cherryStairs();

        @NotNull Feature.Identity<BlockBase> cherryTrapdoor();

        @NotNull Feature.Identity<BlockBase> cherryWallHangingSign();

        @NotNull Feature.Identity<BlockBase> cherryWallSign();

        @NotNull Feature.Identity<BlockBase> cherryWood();

        @NotNull Feature.Identity<BlockBase> chest();

        @NotNull Feature.Identity<BlockBase> chippedAnvil();

        @NotNull Feature.Identity<BlockBase> chiseledBookshelf();

        @NotNull Feature.Identity<BlockBase> chiseledCopper();

        @NotNull Feature.Identity<BlockBase> chiseledDeepslate();

        @NotNull Feature.Identity<BlockBase> chiseledNetherBricks();

        @NotNull Feature.Identity<BlockBase> chiseledPolishedBlackstone();

        @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<BlockBase> chiseledRedSandstone();

        @NotNull Feature.Identity<BlockBase> chiseledResinBricks();

        @NotNull Feature.Identity<BlockBase> chiseledSandstone();

        @NotNull Feature.Identity<BlockBase> chiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> chiseledTuff();

        @NotNull Feature.Identity<BlockBase> chiseledTuffBricks();

        @NotNull Feature.Identity<BlockBase> chorusFlower();

        @NotNull Feature.Identity<BlockBase> chorusPlant();

        @NotNull Feature.Identity<BlockBase> clay();

        @NotNull Feature.Identity<BlockBase> closedEyeblossom();

        @NotNull Feature.Identity<BlockBase> coalBlock();

        @NotNull Feature.Identity<BlockBase> coalOre();

        @NotNull Feature.Identity<BlockBase> coarseDirt();

        @NotNull Feature.Identity<BlockBase> cobbledDeepslate();

        @NotNull Feature.Identity<BlockBase> cobbledDeepslateSlab();

        @NotNull Feature.Identity<BlockBase> cobbledDeepslateStairs();

        @NotNull Feature.Identity<BlockBase> cobbledDeepslateWall();

        @NotNull Feature.Identity<BlockBase> cobblestone();

        @NotNull Feature.Identity<BlockBase> cobblestoneSlab();

        @NotNull Feature.Identity<BlockBase> cobblestoneStairs();

        @NotNull Feature.Identity<BlockBase> cobblestoneWall();

        @NotNull Feature.Identity<BlockBase> cobweb();

        @NotNull Feature.Identity<BlockBase> cocoa();

        @NotNull Feature.Identity<BlockBase> commandBlock();

        @NotNull Feature.Identity<BlockBase> comparator();

        @NotNull Feature.Identity<BlockBase> composter();

        @NotNull Feature.Identity<BlockBase> conduit();

        @NotNull Feature.Identity<BlockBase> copperBars();

        @NotNull Feature.Identity<BlockBase> copperBlock();

        @NotNull Feature.Identity<BlockBase> copperBulb();

        @NotNull Feature.Identity<BlockBase> copperChain();

        @NotNull Feature.Identity<BlockBase> copperChest();

        @NotNull Feature.Identity<BlockBase> copperDoor();

        @NotNull Feature.Identity<BlockBase> copperGolemStatue();

        @NotNull Feature.Identity<BlockBase> copperGrate();

        @NotNull Feature.Identity<BlockBase> copperLantern();

        @NotNull Feature.Identity<BlockBase> copperOre();

        @NotNull Feature.Identity<BlockBase> copperTorch();

        @NotNull Feature.Identity<BlockBase> copperTrapdoor();

        @NotNull Feature.Identity<BlockBase> copperWallTorch();

        @NotNull Feature.Identity<BlockBase> cornflower();

        @NotNull Feature.Identity<BlockBase> crackedDeepslateBricks();

        @NotNull Feature.Identity<BlockBase> crackedDeepslateTiles();

        @NotNull Feature.Identity<BlockBase> crackedNetherBricks();

        @NotNull Feature.Identity<BlockBase> crackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<BlockBase> crackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> crafter();

        @NotNull Feature.Identity<BlockBase> craftingTable();

        @NotNull Feature.Identity<BlockBase> creakingHeart();

        @NotNull Feature.Identity<BlockBase> creeperHead();

        @NotNull Feature.Identity<BlockBase> creeperWallHead();

        @NotNull Feature.Identity<BlockBase> crimsonButton();

        @NotNull Feature.Identity<BlockBase> crimsonDoor();

        @NotNull Feature.Identity<BlockBase> crimsonFence();

        @NotNull Feature.Identity<BlockBase> crimsonFenceGate();

        @NotNull Feature.Identity<BlockBase> crimsonFungus();

        @NotNull Feature.Identity<BlockBase> crimsonHangingSign();

        @NotNull Feature.Identity<BlockBase> crimsonHyphae();

        @NotNull Feature.Identity<BlockBase> crimsonNylium();

        @NotNull Feature.Identity<BlockBase> crimsonPlanks();

        @NotNull Feature.Identity<BlockBase> crimsonPressurePlate();

        @NotNull Feature.Identity<BlockBase> crimsonRoots();

        @NotNull Feature.Identity<BlockBase> crimsonShelf();

        @NotNull Feature.Identity<BlockBase> crimsonSign();

        @NotNull Feature.Identity<BlockBase> crimsonSlab();

        @NotNull Feature.Identity<BlockBase> crimsonStairs();

        @NotNull Feature.Identity<BlockBase> crimsonStem();

        @NotNull Feature.Identity<BlockBase> crimsonTrapdoor();

        @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign();

        @NotNull Feature.Identity<BlockBase> crimsonWallSign();

        @NotNull Feature.Identity<BlockBase> cryingObsidian();

        @NotNull Feature.Identity<BlockBase> cutCopper();

        @NotNull Feature.Identity<BlockBase> cutCopperSlab();

        @NotNull Feature.Identity<BlockBase> cutCopperStairs();

        @NotNull Feature.Identity<BlockBase> cutRedSandstone();

        @NotNull Feature.Identity<BlockBase> cutRedSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> cutSandstone();

        @NotNull Feature.Identity<BlockBase> cutSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> cyanBanner();

        @NotNull Feature.Identity<BlockBase> cyanBed();

        @NotNull Feature.Identity<BlockBase> cyanCandle();

        @NotNull Feature.Identity<BlockBase> cyanCandleCake();

        @NotNull Feature.Identity<BlockBase> cyanCarpet();

        @NotNull Feature.Identity<BlockBase> cyanConcrete();

        @NotNull Feature.Identity<BlockBase> cyanConcretePowder();

        @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> cyanShulkerBox();

        @NotNull Feature.Identity<BlockBase> cyanStainedGlass();

        @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> cyanTerracotta();

        @NotNull Feature.Identity<BlockBase> cyanWallBanner();

        @NotNull Feature.Identity<BlockBase> cyanWool();

        @NotNull Feature.Identity<BlockBase> damagedAnvil();

        @NotNull Feature.Identity<BlockBase> dandelion();

        @NotNull Feature.Identity<BlockBase> darkOakButton();

        @NotNull Feature.Identity<BlockBase> darkOakDoor();

        @NotNull Feature.Identity<BlockBase> darkOakFence();

        @NotNull Feature.Identity<BlockBase> darkOakFenceGate();

        @NotNull Feature.Identity<BlockBase> darkOakHangingSign();

        @NotNull Feature.Identity<BlockBase> darkOakLeaves();

        @NotNull Feature.Identity<BlockBase> darkOakLog();

        @NotNull Feature.Identity<BlockBase> darkOakPlanks();

        @NotNull Feature.Identity<BlockBase> darkOakPressurePlate();

        @NotNull Feature.Identity<BlockBase> darkOakSapling();

        @NotNull Feature.Identity<BlockBase> darkOakShelf();

        @NotNull Feature.Identity<BlockBase> darkOakSign();

        @NotNull Feature.Identity<BlockBase> darkOakSlab();

        @NotNull Feature.Identity<BlockBase> darkOakStairs();

        @NotNull Feature.Identity<BlockBase> darkOakTrapdoor();

        @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> darkOakWallSign();

        @NotNull Feature.Identity<BlockBase> darkOakWood();

        @NotNull Feature.Identity<BlockBase> darkPrismarine();

        @NotNull Feature.Identity<BlockBase> darkPrismarineSlab();

        @NotNull Feature.Identity<BlockBase> darkPrismarineStairs();

        @NotNull Feature.Identity<BlockBase> daylightDetector();

        @NotNull Feature.Identity<BlockBase> deadBrainCoral();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralFan();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoral();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadBush();

        @NotNull Feature.Identity<BlockBase> deadFireCoral();

        @NotNull Feature.Identity<BlockBase> deadFireCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadFireCoralFan();

        @NotNull Feature.Identity<BlockBase> deadFireCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadHornCoral();

        @NotNull Feature.Identity<BlockBase> deadHornCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadHornCoralFan();

        @NotNull Feature.Identity<BlockBase> deadHornCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadTubeCoral();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralFan();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralWallFan();

        @NotNull Feature.Identity<BlockBase> decoratedPot();

        @NotNull Feature.Identity<BlockBase> deepslate();

        @NotNull Feature.Identity<BlockBase> deepslateBrickSlab();

        @NotNull Feature.Identity<BlockBase> deepslateBrickStairs();

        @NotNull Feature.Identity<BlockBase> deepslateBrickWall();

        @NotNull Feature.Identity<BlockBase> deepslateBricks();

        @NotNull Feature.Identity<BlockBase> deepslateCoalOre();

        @NotNull Feature.Identity<BlockBase> deepslateCopperOre();

        @NotNull Feature.Identity<BlockBase> deepslateDiamondOre();

        @NotNull Feature.Identity<BlockBase> deepslateEmeraldOre();

        @NotNull Feature.Identity<BlockBase> deepslateGoldOre();

        @NotNull Feature.Identity<BlockBase> deepslateIronOre();

        @NotNull Feature.Identity<BlockBase> deepslateLapisOre();

        @NotNull Feature.Identity<BlockBase> deepslateRedstoneOre();

        @NotNull Feature.Identity<BlockBase> deepslateTileSlab();

        @NotNull Feature.Identity<BlockBase> deepslateTileStairs();

        @NotNull Feature.Identity<BlockBase> deepslateTileWall();

        @NotNull Feature.Identity<BlockBase> deepslateTiles();

        @NotNull Feature.Identity<BlockBase> detectorRail();

        @NotNull Feature.Identity<BlockBase> diamondBlock();

        @NotNull Feature.Identity<BlockBase> diamondOre();

        @NotNull Feature.Identity<BlockBase> diorite();

        @NotNull Feature.Identity<BlockBase> dioriteSlab();

        @NotNull Feature.Identity<BlockBase> dioriteStairs();

        @NotNull Feature.Identity<BlockBase> dioriteWall();

        @NotNull Feature.Identity<BlockBase> dirt();

        @NotNull Feature.Identity<BlockBase> dirtPath();

        @NotNull Feature.Identity<BlockBase> dispenser();

        @NotNull Feature.Identity<BlockBase> dragonEgg();

        @NotNull Feature.Identity<BlockBase> dragonHead();

        @NotNull Feature.Identity<BlockBase> dragonWallHead();

        @NotNull Feature.Identity<BlockBase> driedGhast();

        @NotNull Feature.Identity<BlockBase> driedKelpBlock();

        @NotNull Feature.Identity<BlockBase> dripstoneBlock();

        @NotNull Feature.Identity<BlockBase> dropper();

        @NotNull Feature.Identity<BlockBase> emeraldBlock();

        @NotNull Feature.Identity<BlockBase> emeraldOre();

        @NotNull Feature.Identity<BlockBase> enchantingTable();

        @NotNull Feature.Identity<BlockBase> endGateway();

        @NotNull Feature.Identity<BlockBase> endPortal();

        @NotNull Feature.Identity<BlockBase> endPortalFrame();

        @NotNull Feature.Identity<BlockBase> endRod();

        @NotNull Feature.Identity<BlockBase> endStone();

        @NotNull Feature.Identity<BlockBase> endStoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> endStoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> endStoneBrickWall();

        @NotNull Feature.Identity<BlockBase> endStoneBricks();

        @NotNull Feature.Identity<BlockBase> enderChest();

        @NotNull Feature.Identity<BlockBase> exposedChiseledCopper();

        @NotNull Feature.Identity<BlockBase> exposedCopper();

        @NotNull Feature.Identity<BlockBase> exposedCopperBars();

        @NotNull Feature.Identity<BlockBase> exposedCopperBulb();

        @NotNull Feature.Identity<BlockBase> exposedCopperChain();

        @NotNull Feature.Identity<BlockBase> exposedCopperChest();

        @NotNull Feature.Identity<BlockBase> exposedCopperDoor();

        @NotNull Feature.Identity<BlockBase> exposedCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> exposedCopperGrate();

        @NotNull Feature.Identity<BlockBase> exposedCopperLantern();

        @NotNull Feature.Identity<BlockBase> exposedCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> exposedCutCopper();

        @NotNull Feature.Identity<BlockBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> exposedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> exposedLightningRod();

        @NotNull Feature.Identity<BlockBase> farmland();

        @NotNull Feature.Identity<BlockBase> fern();

        @NotNull Feature.Identity<BlockBase> fire();

        @NotNull Feature.Identity<BlockBase> fireCoral();

        @NotNull Feature.Identity<BlockBase> fireCoralBlock();

        @NotNull Feature.Identity<BlockBase> fireCoralFan();

        @NotNull Feature.Identity<BlockBase> fireCoralWallFan();

        @NotNull Feature.Identity<BlockBase> fireflyBush();

        @NotNull Feature.Identity<BlockBase> fletchingTable();

        @NotNull Feature.Identity<BlockBase> flowerPot();

        @NotNull Feature.Identity<BlockBase> floweringAzalea();

        @NotNull Feature.Identity<BlockBase> floweringAzaleaLeaves();

        @NotNull Feature.Identity<BlockBase> frogspawn();

        @NotNull Feature.Identity<BlockBase> frostedIce();

        @NotNull Feature.Identity<BlockBase> furnace();

        @NotNull Feature.Identity<BlockBase> gildedBlackstone();

        @NotNull Feature.Identity<BlockBase> glass();

        @NotNull Feature.Identity<BlockBase> glassPane();

        @NotNull Feature.Identity<BlockBase> glowLichen();

        @NotNull Feature.Identity<BlockBase> glowstone();

        @NotNull Feature.Identity<BlockBase> goldBlock();

        @NotNull Feature.Identity<BlockBase> goldOre();

        @NotNull Feature.Identity<BlockBase> granite();

        @NotNull Feature.Identity<BlockBase> graniteSlab();

        @NotNull Feature.Identity<BlockBase> graniteStairs();

        @NotNull Feature.Identity<BlockBase> graniteWall();

        @NotNull Feature.Identity<BlockBase> grassBlock();

        @NotNull Feature.Identity<BlockBase> gravel();

        @NotNull Feature.Identity<BlockBase> grayBanner();

        @NotNull Feature.Identity<BlockBase> grayBed();

        @NotNull Feature.Identity<BlockBase> grayCandle();

        @NotNull Feature.Identity<BlockBase> grayCandleCake();

        @NotNull Feature.Identity<BlockBase> grayCarpet();

        @NotNull Feature.Identity<BlockBase> grayConcrete();

        @NotNull Feature.Identity<BlockBase> grayConcretePowder();

        @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> grayShulkerBox();

        @NotNull Feature.Identity<BlockBase> grayStainedGlass();

        @NotNull Feature.Identity<BlockBase> grayStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> grayTerracotta();

        @NotNull Feature.Identity<BlockBase> grayWallBanner();

        @NotNull Feature.Identity<BlockBase> grayWool();

        @NotNull Feature.Identity<BlockBase> greenBanner();

        @NotNull Feature.Identity<BlockBase> greenBed();

        @NotNull Feature.Identity<BlockBase> greenCandle();

        @NotNull Feature.Identity<BlockBase> greenCandleCake();

        @NotNull Feature.Identity<BlockBase> greenCarpet();

        @NotNull Feature.Identity<BlockBase> greenConcrete();

        @NotNull Feature.Identity<BlockBase> greenConcretePowder();

        @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> greenShulkerBox();

        @NotNull Feature.Identity<BlockBase> greenStainedGlass();

        @NotNull Feature.Identity<BlockBase> greenStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> greenTerracotta();

        @NotNull Feature.Identity<BlockBase> greenWallBanner();

        @NotNull Feature.Identity<BlockBase> greenWool();

        @NotNull Feature.Identity<BlockBase> grindstone();

        @NotNull Feature.Identity<BlockBase> hangingRoots();

        @NotNull Feature.Identity<BlockBase> hayBlock();

        @NotNull Feature.Identity<BlockBase> heavyCore();

        @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> honeyBlock();

        @NotNull Feature.Identity<BlockBase> honeycombBlock();

        @NotNull Feature.Identity<BlockBase> hopper();

        @NotNull Feature.Identity<BlockBase> hornCoral();

        @NotNull Feature.Identity<BlockBase> hornCoralBlock();

        @NotNull Feature.Identity<BlockBase> hornCoralFan();

        @NotNull Feature.Identity<BlockBase> hornCoralWallFan();

        @NotNull Feature.Identity<BlockBase> ice();

        @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedCobblestone();

        @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedDeepslate();

        @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedStone();

        @NotNull Feature.Identity<BlockBase> infestedStoneBricks();

        @NotNull Feature.Identity<BlockBase> ironBars();

        @NotNull Feature.Identity<BlockBase> ironBlock();

        @NotNull Feature.Identity<BlockBase> ironChain();

        @NotNull Feature.Identity<BlockBase> ironDoor();

        @NotNull Feature.Identity<BlockBase> ironOre();

        @NotNull Feature.Identity<BlockBase> ironTrapdoor();

        @NotNull Feature.Identity<BlockBase> jackOLantern();

        @NotNull Feature.Identity<BlockBase> jigsaw();

        @NotNull Feature.Identity<BlockBase> jukebox();

        @NotNull Feature.Identity<BlockBase> jungleButton();

        @NotNull Feature.Identity<BlockBase> jungleDoor();

        @NotNull Feature.Identity<BlockBase> jungleFence();

        @NotNull Feature.Identity<BlockBase> jungleFenceGate();

        @NotNull Feature.Identity<BlockBase> jungleHangingSign();

        @NotNull Feature.Identity<BlockBase> jungleLeaves();

        @NotNull Feature.Identity<BlockBase> jungleLog();

        @NotNull Feature.Identity<BlockBase> junglePlanks();

        @NotNull Feature.Identity<BlockBase> junglePressurePlate();

        @NotNull Feature.Identity<BlockBase> jungleSapling();

        @NotNull Feature.Identity<BlockBase> jungleShelf();

        @NotNull Feature.Identity<BlockBase> jungleSign();

        @NotNull Feature.Identity<BlockBase> jungleSlab();

        @NotNull Feature.Identity<BlockBase> jungleStairs();

        @NotNull Feature.Identity<BlockBase> jungleTrapdoor();

        @NotNull Feature.Identity<BlockBase> jungleWallHangingSign();

        @NotNull Feature.Identity<BlockBase> jungleWallSign();

        @NotNull Feature.Identity<BlockBase> jungleWood();

        @NotNull Feature.Identity<BlockBase> kelp();

        @NotNull Feature.Identity<BlockBase> kelpPlant();

        @NotNull Feature.Identity<BlockBase> ladder();

        @NotNull Feature.Identity<BlockBase> lantern();

        @NotNull Feature.Identity<BlockBase> lapisBlock();

        @NotNull Feature.Identity<BlockBase> lapisOre();

        @NotNull Feature.Identity<BlockBase> largeAmethystBud();

        @NotNull Feature.Identity<BlockBase> largeFern();

        @NotNull Feature.Identity<BlockBase> lava();

        @NotNull Feature.Identity<BlockBase> lavaCauldron();

        @NotNull Feature.Identity<BlockBase> leafLitter();

        @NotNull Feature.Identity<BlockBase> lectern();

        @NotNull Feature.Identity<BlockBase> lever();

        @NotNull Feature.Identity<BlockBase> light();

        @NotNull Feature.Identity<BlockBase> lightBlueBanner();

        @NotNull Feature.Identity<BlockBase> lightBlueBed();

        @NotNull Feature.Identity<BlockBase> lightBlueCandle();

        @NotNull Feature.Identity<BlockBase> lightBlueCandleCake();

        @NotNull Feature.Identity<BlockBase> lightBlueCarpet();

        @NotNull Feature.Identity<BlockBase> lightBlueConcrete();

        @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> lightBlueTerracotta();

        @NotNull Feature.Identity<BlockBase> lightBlueWallBanner();

        @NotNull Feature.Identity<BlockBase> lightBlueWool();

        @NotNull Feature.Identity<BlockBase> lightGrayBanner();

        @NotNull Feature.Identity<BlockBase> lightGrayBed();

        @NotNull Feature.Identity<BlockBase> lightGrayCandle();

        @NotNull Feature.Identity<BlockBase> lightGrayCandleCake();

        @NotNull Feature.Identity<BlockBase> lightGrayCarpet();

        @NotNull Feature.Identity<BlockBase> lightGrayConcrete();

        @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<BlockBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayShulkerBox();

        @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> lightGrayTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayWallBanner();

        @NotNull Feature.Identity<BlockBase> lightGrayWool();

        @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> lightningRod();

        @NotNull Feature.Identity<BlockBase> lilac();

        @NotNull Feature.Identity<BlockBase> lilyOfTheValley();

        @NotNull Feature.Identity<BlockBase> lilyPad();

        @NotNull Feature.Identity<BlockBase> limeBanner();

        @NotNull Feature.Identity<BlockBase> limeBed();

        @NotNull Feature.Identity<BlockBase> limeCandle();

        @NotNull Feature.Identity<BlockBase> limeCandleCake();

        @NotNull Feature.Identity<BlockBase> limeCarpet();

        @NotNull Feature.Identity<BlockBase> limeConcrete();

        @NotNull Feature.Identity<BlockBase> limeConcretePowder();

        @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> limeShulkerBox();

        @NotNull Feature.Identity<BlockBase> limeStainedGlass();

        @NotNull Feature.Identity<BlockBase> limeStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> limeTerracotta();

        @NotNull Feature.Identity<BlockBase> limeWallBanner();

        @NotNull Feature.Identity<BlockBase> limeWool();

        @NotNull Feature.Identity<BlockBase> lodestone();

        @NotNull Feature.Identity<BlockBase> loom();

        @NotNull Feature.Identity<BlockBase> magentaBanner();

        @NotNull Feature.Identity<BlockBase> magentaBed();

        @NotNull Feature.Identity<BlockBase> magentaCandle();

        @NotNull Feature.Identity<BlockBase> magentaCandleCake();

        @NotNull Feature.Identity<BlockBase> magentaCarpet();

        @NotNull Feature.Identity<BlockBase> magentaConcrete();

        @NotNull Feature.Identity<BlockBase> magentaConcretePowder();

        @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> magentaShulkerBox();

        @NotNull Feature.Identity<BlockBase> magentaStainedGlass();

        @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> magentaTerracotta();

        @NotNull Feature.Identity<BlockBase> magentaWallBanner();

        @NotNull Feature.Identity<BlockBase> magentaWool();

        @NotNull Feature.Identity<BlockBase> magmaBlock();

        @NotNull Feature.Identity<BlockBase> mangroveButton();

        @NotNull Feature.Identity<BlockBase> mangroveDoor();

        @NotNull Feature.Identity<BlockBase> mangroveFence();

        @NotNull Feature.Identity<BlockBase> mangroveFenceGate();

        @NotNull Feature.Identity<BlockBase> mangroveHangingSign();

        @NotNull Feature.Identity<BlockBase> mangroveLeaves();

        @NotNull Feature.Identity<BlockBase> mangroveLog();

        @NotNull Feature.Identity<BlockBase> mangrovePlanks();

        @NotNull Feature.Identity<BlockBase> mangrovePressurePlate();

        @NotNull Feature.Identity<BlockBase> mangrovePropagule();

        @NotNull Feature.Identity<BlockBase> mangroveRoots();

        @NotNull Feature.Identity<BlockBase> mangroveShelf();

        @NotNull Feature.Identity<BlockBase> mangroveSign();

        @NotNull Feature.Identity<BlockBase> mangroveSlab();

        @NotNull Feature.Identity<BlockBase> mangroveStairs();

        @NotNull Feature.Identity<BlockBase> mangroveTrapdoor();

        @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign();

        @NotNull Feature.Identity<BlockBase> mangroveWallSign();

        @NotNull Feature.Identity<BlockBase> mangroveWood();

        @NotNull Feature.Identity<BlockBase> mediumAmethystBud();

        @NotNull Feature.Identity<BlockBase> melon();

        @NotNull Feature.Identity<BlockBase> melonStem();

        @NotNull Feature.Identity<BlockBase> mossBlock();

        @NotNull Feature.Identity<BlockBase> mossCarpet();

        @NotNull Feature.Identity<BlockBase> mossyCobblestone();

        @NotNull Feature.Identity<BlockBase> mossyCobblestoneSlab();

        @NotNull Feature.Identity<BlockBase> mossyCobblestoneStairs();

        @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<BlockBase> mossyStoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> mossyStoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> mossyStoneBrickWall();

        @NotNull Feature.Identity<BlockBase> mossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> movingPiston();

        @NotNull Feature.Identity<BlockBase> mud();

        @NotNull Feature.Identity<BlockBase> mudBrickSlab();

        @NotNull Feature.Identity<BlockBase> mudBrickStairs();

        @NotNull Feature.Identity<BlockBase> mudBrickWall();

        @NotNull Feature.Identity<BlockBase> mudBricks();

        @NotNull Feature.Identity<BlockBase> muddyMangroveRoots();

        @NotNull Feature.Identity<BlockBase> mushroomStem();

        @NotNull Feature.Identity<BlockBase> mycelium();

        @NotNull Feature.Identity<BlockBase> netherBrickFence();

        @NotNull Feature.Identity<BlockBase> netherBrickSlab();

        @NotNull Feature.Identity<BlockBase> netherBrickStairs();

        @NotNull Feature.Identity<BlockBase> netherBrickWall();

        @NotNull Feature.Identity<BlockBase> netherBricks();

        @NotNull Feature.Identity<BlockBase> netherGoldOre();

        @NotNull Feature.Identity<BlockBase> netherPortal();

        @NotNull Feature.Identity<BlockBase> netherQuartzOre();

        @NotNull Feature.Identity<BlockBase> netherSprouts();

        @NotNull Feature.Identity<BlockBase> netherWart();

        @NotNull Feature.Identity<BlockBase> netherWartBlock();

        @NotNull Feature.Identity<BlockBase> netheriteBlock();

        @NotNull Feature.Identity<BlockBase> netherrack();

        @NotNull Feature.Identity<BlockBase> noteBlock();

        @NotNull Feature.Identity<BlockBase> oakButton();

        @NotNull Feature.Identity<BlockBase> oakDoor();

        @NotNull Feature.Identity<BlockBase> oakFence();

        @NotNull Feature.Identity<BlockBase> oakFenceGate();

        @NotNull Feature.Identity<BlockBase> oakHangingSign();

        @NotNull Feature.Identity<BlockBase> oakLeaves();

        @NotNull Feature.Identity<BlockBase> oakLog();

        @NotNull Feature.Identity<BlockBase> oakPlanks();

        @NotNull Feature.Identity<BlockBase> oakPressurePlate();

        @NotNull Feature.Identity<BlockBase> oakSapling();

        @NotNull Feature.Identity<BlockBase> oakShelf();

        @NotNull Feature.Identity<BlockBase> oakSign();

        @NotNull Feature.Identity<BlockBase> oakSlab();

        @NotNull Feature.Identity<BlockBase> oakStairs();

        @NotNull Feature.Identity<BlockBase> oakTrapdoor();

        @NotNull Feature.Identity<BlockBase> oakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> oakWallSign();

        @NotNull Feature.Identity<BlockBase> oakWood();

        @NotNull Feature.Identity<BlockBase> observer();

        @NotNull Feature.Identity<BlockBase> obsidian();

        @NotNull Feature.Identity<BlockBase> ochreFroglight();

        @NotNull Feature.Identity<BlockBase> openEyeblossom();

        @NotNull Feature.Identity<BlockBase> orangeBanner();

        @NotNull Feature.Identity<BlockBase> orangeBed();

        @NotNull Feature.Identity<BlockBase> orangeCandle();

        @NotNull Feature.Identity<BlockBase> orangeCandleCake();

        @NotNull Feature.Identity<BlockBase> orangeCarpet();

        @NotNull Feature.Identity<BlockBase> orangeConcrete();

        @NotNull Feature.Identity<BlockBase> orangeConcretePowder();

        @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> orangeShulkerBox();

        @NotNull Feature.Identity<BlockBase> orangeStainedGlass();

        @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> orangeTerracotta();

        @NotNull Feature.Identity<BlockBase> orangeTulip();

        @NotNull Feature.Identity<BlockBase> orangeWallBanner();

        @NotNull Feature.Identity<BlockBase> orangeWool();

        @NotNull Feature.Identity<BlockBase> oxeyeDaisy();

        @NotNull Feature.Identity<BlockBase> oxidizedChiseledCopper();

        @NotNull Feature.Identity<BlockBase> oxidizedCopper();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperBars();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperBulb();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperChain();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperChest();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperDoor();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperGrate();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperLantern();

        @NotNull Feature.Identity<BlockBase> oxidizedCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopper();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> oxidizedLightningRod();

        @NotNull Feature.Identity<BlockBase> packedIce();

        @NotNull Feature.Identity<BlockBase> packedMud();

        @NotNull Feature.Identity<BlockBase> paleHangingMoss();

        @NotNull Feature.Identity<BlockBase> paleMossBlock();

        @NotNull Feature.Identity<BlockBase> paleMossCarpet();

        @NotNull Feature.Identity<BlockBase> paleOakButton();

        @NotNull Feature.Identity<BlockBase> paleOakDoor();

        @NotNull Feature.Identity<BlockBase> paleOakFence();

        @NotNull Feature.Identity<BlockBase> paleOakFenceGate();

        @NotNull Feature.Identity<BlockBase> paleOakHangingSign();

        @NotNull Feature.Identity<BlockBase> paleOakLeaves();

        @NotNull Feature.Identity<BlockBase> paleOakLog();

        @NotNull Feature.Identity<BlockBase> paleOakPlanks();

        @NotNull Feature.Identity<BlockBase> paleOakPressurePlate();

        @NotNull Feature.Identity<BlockBase> paleOakSapling();

        @NotNull Feature.Identity<BlockBase> paleOakShelf();

        @NotNull Feature.Identity<BlockBase> paleOakSign();

        @NotNull Feature.Identity<BlockBase> paleOakSlab();

        @NotNull Feature.Identity<BlockBase> paleOakStairs();

        @NotNull Feature.Identity<BlockBase> paleOakTrapdoor();

        @NotNull Feature.Identity<BlockBase> paleOakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> paleOakWallSign();

        @NotNull Feature.Identity<BlockBase> paleOakWood();

        @NotNull Feature.Identity<BlockBase> pearlescentFroglight();

        @NotNull Feature.Identity<BlockBase> peony();

        @NotNull Feature.Identity<BlockBase> petrifiedOakSlab();

        @NotNull Feature.Identity<BlockBase> piglinHead();

        @NotNull Feature.Identity<BlockBase> piglinWallHead();

        @NotNull Feature.Identity<BlockBase> pinkBanner();

        @NotNull Feature.Identity<BlockBase> pinkBed();

        @NotNull Feature.Identity<BlockBase> pinkCandle();

        @NotNull Feature.Identity<BlockBase> pinkCandleCake();

        @NotNull Feature.Identity<BlockBase> pinkCarpet();

        @NotNull Feature.Identity<BlockBase> pinkConcrete();

        @NotNull Feature.Identity<BlockBase> pinkConcretePowder();

        @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkPetals();

        @NotNull Feature.Identity<BlockBase> pinkShulkerBox();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlass();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> pinkTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkTulip();

        @NotNull Feature.Identity<BlockBase> pinkWallBanner();

        @NotNull Feature.Identity<BlockBase> pinkWool();

        @NotNull Feature.Identity<BlockBase> piston();

        @NotNull Feature.Identity<BlockBase> pistonHead();

        @NotNull Feature.Identity<BlockBase> pitcherCrop();

        @NotNull Feature.Identity<BlockBase> pitcherPlant();

        @NotNull Feature.Identity<BlockBase> playerHead();

        @NotNull Feature.Identity<BlockBase> playerWallHead();

        @NotNull Feature.Identity<BlockBase> podzol();

        @NotNull Feature.Identity<BlockBase> pointedDripstone();

        @NotNull Feature.Identity<BlockBase> polishedAndesite();

        @NotNull Feature.Identity<BlockBase> polishedAndesiteSlab();

        @NotNull Feature.Identity<BlockBase> polishedAndesiteStairs();

        @NotNull Feature.Identity<BlockBase> polishedBasalt();

        @NotNull Feature.Identity<BlockBase> polishedBlackstone();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickWall();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneBricks();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneButton();

        @NotNull Feature.Identity<BlockBase> polishedBlackstonePressurePlate();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneSlab();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneStairs();

        @NotNull Feature.Identity<BlockBase> polishedBlackstoneWall();

        @NotNull Feature.Identity<BlockBase> polishedDeepslate();

        @NotNull Feature.Identity<BlockBase> polishedDeepslateSlab();

        @NotNull Feature.Identity<BlockBase> polishedDeepslateStairs();

        @NotNull Feature.Identity<BlockBase> polishedDeepslateWall();

        @NotNull Feature.Identity<BlockBase> polishedDiorite();

        @NotNull Feature.Identity<BlockBase> polishedDioriteSlab();

        @NotNull Feature.Identity<BlockBase> polishedDioriteStairs();

        @NotNull Feature.Identity<BlockBase> polishedGranite();

        @NotNull Feature.Identity<BlockBase> polishedGraniteSlab();

        @NotNull Feature.Identity<BlockBase> polishedGraniteStairs();

        @NotNull Feature.Identity<BlockBase> polishedTuff();

        @NotNull Feature.Identity<BlockBase> polishedTuffSlab();

        @NotNull Feature.Identity<BlockBase> polishedTuffStairs();

        @NotNull Feature.Identity<BlockBase> polishedTuffWall();

        @NotNull Feature.Identity<BlockBase> poppy();

        @NotNull Feature.Identity<BlockBase> potatoes();

        @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<BlockBase> pottedAllium();

        @NotNull Feature.Identity<BlockBase> pottedAzaleaBush();

        @NotNull Feature.Identity<BlockBase> pottedAzureBluet();

        @NotNull Feature.Identity<BlockBase> pottedBamboo();

        @NotNull Feature.Identity<BlockBase> pottedBirchSapling();

        @NotNull Feature.Identity<BlockBase> pottedBlueOrchid();

        @NotNull Feature.Identity<BlockBase> pottedBrownMushroom();

        @NotNull Feature.Identity<BlockBase> pottedCactus();

        @NotNull Feature.Identity<BlockBase> pottedCherrySapling();

        @NotNull Feature.Identity<BlockBase> pottedClosedEyeblossom();

        @NotNull Feature.Identity<BlockBase> pottedCornflower();

        @NotNull Feature.Identity<BlockBase> pottedCrimsonFungus();

        @NotNull Feature.Identity<BlockBase> pottedCrimsonRoots();

        @NotNull Feature.Identity<BlockBase> pottedDandelion();

        @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedDeadBush();

        @NotNull Feature.Identity<BlockBase> pottedFern();

        @NotNull Feature.Identity<BlockBase> pottedFloweringAzaleaBush();

        @NotNull Feature.Identity<BlockBase> pottedJungleSapling();

        @NotNull Feature.Identity<BlockBase> pottedLilyOfTheValley();

        @NotNull Feature.Identity<BlockBase> pottedMangrovePropagule();

        @NotNull Feature.Identity<BlockBase> pottedOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedOpenEyeblossom();

        @NotNull Feature.Identity<BlockBase> pottedOrangeTulip();

        @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy();

        @NotNull Feature.Identity<BlockBase> pottedPaleOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedPinkTulip();

        @NotNull Feature.Identity<BlockBase> pottedPoppy();

        @NotNull Feature.Identity<BlockBase> pottedRedMushroom();

        @NotNull Feature.Identity<BlockBase> pottedRedTulip();

        @NotNull Feature.Identity<BlockBase> pottedSpruceSapling();

        @NotNull Feature.Identity<BlockBase> pottedTorchflower();

        @NotNull Feature.Identity<BlockBase> pottedWarpedFungus();

        @NotNull Feature.Identity<BlockBase> pottedWarpedRoots();

        @NotNull Feature.Identity<BlockBase> pottedWhiteTulip();

        @NotNull Feature.Identity<BlockBase> pottedWitherRose();

        @NotNull Feature.Identity<BlockBase> powderSnow();

        @NotNull Feature.Identity<BlockBase> powderSnowCauldron();

        @NotNull Feature.Identity<BlockBase> poweredRail();

        @NotNull Feature.Identity<BlockBase> prismarine();

        @NotNull Feature.Identity<BlockBase> prismarineBrickSlab();

        @NotNull Feature.Identity<BlockBase> prismarineBrickStairs();

        @NotNull Feature.Identity<BlockBase> prismarineBricks();

        @NotNull Feature.Identity<BlockBase> prismarineSlab();

        @NotNull Feature.Identity<BlockBase> prismarineStairs();

        @NotNull Feature.Identity<BlockBase> prismarineWall();

        @NotNull Feature.Identity<BlockBase> pumpkin();

        @NotNull Feature.Identity<BlockBase> pumpkinStem();

        @NotNull Feature.Identity<BlockBase> purpleBanner();

        @NotNull Feature.Identity<BlockBase> purpleBed();

        @NotNull Feature.Identity<BlockBase> purpleCandle();

        @NotNull Feature.Identity<BlockBase> purpleCandleCake();

        @NotNull Feature.Identity<BlockBase> purpleCarpet();

        @NotNull Feature.Identity<BlockBase> purpleConcrete();

        @NotNull Feature.Identity<BlockBase> purpleConcretePowder();

        @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> purpleShulkerBox();

        @NotNull Feature.Identity<BlockBase> purpleStainedGlass();

        @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> purpleTerracotta();

        @NotNull Feature.Identity<BlockBase> purpleWallBanner();

        @NotNull Feature.Identity<BlockBase> purpleWool();

        @NotNull Feature.Identity<BlockBase> purpurBlock();

        @NotNull Feature.Identity<BlockBase> purpurPillar();

        @NotNull Feature.Identity<BlockBase> purpurSlab();

        @NotNull Feature.Identity<BlockBase> purpurStairs();

        @NotNull Feature.Identity<BlockBase> quartzBlock();

        @NotNull Feature.Identity<BlockBase> quartzBricks();

        @NotNull Feature.Identity<BlockBase> quartzPillar();

        @NotNull Feature.Identity<BlockBase> quartzSlab();

        @NotNull Feature.Identity<BlockBase> quartzStairs();

        @NotNull Feature.Identity<BlockBase> rail();

        @NotNull Feature.Identity<BlockBase> rawCopperBlock();

        @NotNull Feature.Identity<BlockBase> rawGoldBlock();

        @NotNull Feature.Identity<BlockBase> rawIronBlock();

        @NotNull Feature.Identity<BlockBase> redBanner();

        @NotNull Feature.Identity<BlockBase> redBed();

        @NotNull Feature.Identity<BlockBase> redCandle();

        @NotNull Feature.Identity<BlockBase> redCandleCake();

        @NotNull Feature.Identity<BlockBase> redCarpet();

        @NotNull Feature.Identity<BlockBase> redConcrete();

        @NotNull Feature.Identity<BlockBase> redConcretePowder();

        @NotNull Feature.Identity<BlockBase> redGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> redMushroom();

        @NotNull Feature.Identity<BlockBase> redMushroomBlock();

        @NotNull Feature.Identity<BlockBase> redNetherBrickSlab();

        @NotNull Feature.Identity<BlockBase> redNetherBrickStairs();

        @NotNull Feature.Identity<BlockBase> redNetherBrickWall();

        @NotNull Feature.Identity<BlockBase> redNetherBricks();

        @NotNull Feature.Identity<BlockBase> redSand();

        @NotNull Feature.Identity<BlockBase> redSandstone();

        @NotNull Feature.Identity<BlockBase> redSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> redSandstoneStairs();

        @NotNull Feature.Identity<BlockBase> redSandstoneWall();

        @NotNull Feature.Identity<BlockBase> redShulkerBox();

        @NotNull Feature.Identity<BlockBase> redStainedGlass();

        @NotNull Feature.Identity<BlockBase> redStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> redTerracotta();

        @NotNull Feature.Identity<BlockBase> redTulip();

        @NotNull Feature.Identity<BlockBase> redWallBanner();

        @NotNull Feature.Identity<BlockBase> redWool();

        @NotNull Feature.Identity<BlockBase> redstoneBlock();

        @NotNull Feature.Identity<BlockBase> redstoneLamp();

        @NotNull Feature.Identity<BlockBase> redstoneOre();

        @NotNull Feature.Identity<BlockBase> redstoneTorch();

        @NotNull Feature.Identity<BlockBase> redstoneWallTorch();

        @NotNull Feature.Identity<BlockBase> redstoneWire();

        @NotNull Feature.Identity<BlockBase> reinforcedDeepslate();

        @NotNull Feature.Identity<BlockBase> repeater();

        @NotNull Feature.Identity<BlockBase> repeatingCommandBlock();

        @NotNull Feature.Identity<BlockBase> resinBlock();

        @NotNull Feature.Identity<BlockBase> resinBrickSlab();

        @NotNull Feature.Identity<BlockBase> resinBrickStairs();

        @NotNull Feature.Identity<BlockBase> resinBrickWall();

        @NotNull Feature.Identity<BlockBase> resinBricks();

        @NotNull Feature.Identity<BlockBase> resinClump();

        @NotNull Feature.Identity<BlockBase> respawnAnchor();

        @NotNull Feature.Identity<BlockBase> rootedDirt();

        @NotNull Feature.Identity<BlockBase> roseBush();

        @NotNull Feature.Identity<BlockBase> sand();

        @NotNull Feature.Identity<BlockBase> sandstone();

        @NotNull Feature.Identity<BlockBase> sandstoneSlab();

        @NotNull Feature.Identity<BlockBase> sandstoneStairs();

        @NotNull Feature.Identity<BlockBase> sandstoneWall();

        @NotNull Feature.Identity<BlockBase> scaffolding();

        @NotNull Feature.Identity<BlockBase> sculk();

        @NotNull Feature.Identity<BlockBase> sculkCatalyst();

        @NotNull Feature.Identity<BlockBase> sculkSensor();

        @NotNull Feature.Identity<BlockBase> sculkShrieker();

        @NotNull Feature.Identity<BlockBase> sculkVein();

        @NotNull Feature.Identity<BlockBase> seaLantern();

        @NotNull Feature.Identity<BlockBase> seaPickle();

        @NotNull Feature.Identity<BlockBase> seagrass();

        @NotNull Feature.Identity<BlockBase> shortDryGrass();

        @NotNull Feature.Identity<BlockBase> shortGrass();

        @NotNull Feature.Identity<BlockBase> shroomlight();

        @NotNull Feature.Identity<BlockBase> shulkerBox();

        @NotNull Feature.Identity<BlockBase> skeletonSkull();

        @NotNull Feature.Identity<BlockBase> skeletonWallSkull();

        @NotNull Feature.Identity<BlockBase> slimeBlock();

        @NotNull Feature.Identity<BlockBase> smallAmethystBud();

        @NotNull Feature.Identity<BlockBase> smallDripleaf();

        @NotNull Feature.Identity<BlockBase> smithingTable();

        @NotNull Feature.Identity<BlockBase> smoker();

        @NotNull Feature.Identity<BlockBase> smoothBasalt();

        @NotNull Feature.Identity<BlockBase> smoothQuartz();

        @NotNull Feature.Identity<BlockBase> smoothQuartzSlab();

        @NotNull Feature.Identity<BlockBase> smoothQuartzStairs();

        @NotNull Feature.Identity<BlockBase> smoothRedSandstone();

        @NotNull Feature.Identity<BlockBase> smoothRedSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> smoothRedSandstoneStairs();

        @NotNull Feature.Identity<BlockBase> smoothSandstone();

        @NotNull Feature.Identity<BlockBase> smoothSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> smoothSandstoneStairs();

        @NotNull Feature.Identity<BlockBase> smoothStone();

        @NotNull Feature.Identity<BlockBase> smoothStoneSlab();

        @NotNull Feature.Identity<BlockBase> snifferEgg();

        @NotNull Feature.Identity<BlockBase> snow();

        @NotNull Feature.Identity<BlockBase> snowBlock();

        @NotNull Feature.Identity<BlockBase> soulCampfire();

        @NotNull Feature.Identity<BlockBase> soulFire();

        @NotNull Feature.Identity<BlockBase> soulLantern();

        @NotNull Feature.Identity<BlockBase> soulSand();

        @NotNull Feature.Identity<BlockBase> soulSoil();

        @NotNull Feature.Identity<BlockBase> soulTorch();

        @NotNull Feature.Identity<BlockBase> soulWallTorch();

        @NotNull Feature.Identity<BlockBase> spawner();

        @NotNull Feature.Identity<BlockBase> sponge();

        @NotNull Feature.Identity<BlockBase> sporeBlossom();

        @NotNull Feature.Identity<BlockBase> spruceButton();

        @NotNull Feature.Identity<BlockBase> spruceDoor();

        @NotNull Feature.Identity<BlockBase> spruceFence();

        @NotNull Feature.Identity<BlockBase> spruceFenceGate();

        @NotNull Feature.Identity<BlockBase> spruceHangingSign();

        @NotNull Feature.Identity<BlockBase> spruceLeaves();

        @NotNull Feature.Identity<BlockBase> spruceLog();

        @NotNull Feature.Identity<BlockBase> sprucePlanks();

        @NotNull Feature.Identity<BlockBase> sprucePressurePlate();

        @NotNull Feature.Identity<BlockBase> spruceSapling();

        @NotNull Feature.Identity<BlockBase> spruceShelf();

        @NotNull Feature.Identity<BlockBase> spruceSign();

        @NotNull Feature.Identity<BlockBase> spruceSlab();

        @NotNull Feature.Identity<BlockBase> spruceStairs();

        @NotNull Feature.Identity<BlockBase> spruceTrapdoor();

        @NotNull Feature.Identity<BlockBase> spruceWallHangingSign();

        @NotNull Feature.Identity<BlockBase> spruceWallSign();

        @NotNull Feature.Identity<BlockBase> spruceWood();

        @NotNull Feature.Identity<BlockBase> stickyPiston();

        @NotNull Feature.Identity<BlockBase> stone();

        @NotNull Feature.Identity<BlockBase> stoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> stoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> stoneBrickWall();

        @NotNull Feature.Identity<BlockBase> stoneBricks();

        @NotNull Feature.Identity<BlockBase> stoneButton();

        @NotNull Feature.Identity<BlockBase> stonePressurePlate();

        @NotNull Feature.Identity<BlockBase> stoneSlab();

        @NotNull Feature.Identity<BlockBase> stoneStairs();

        @NotNull Feature.Identity<BlockBase> stonecutter();

        @NotNull Feature.Identity<BlockBase> strippedAcaciaLog();

        @NotNull Feature.Identity<BlockBase> strippedAcaciaWood();

        @NotNull Feature.Identity<BlockBase> strippedBambooBlock();

        @NotNull Feature.Identity<BlockBase> strippedBirchLog();

        @NotNull Feature.Identity<BlockBase> strippedBirchWood();

        @NotNull Feature.Identity<BlockBase> strippedCherryLog();

        @NotNull Feature.Identity<BlockBase> strippedCherryWood();

        @NotNull Feature.Identity<BlockBase> strippedCrimsonHyphae();

        @NotNull Feature.Identity<BlockBase> strippedCrimsonStem();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakLog();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakWood();

        @NotNull Feature.Identity<BlockBase> strippedJungleLog();

        @NotNull Feature.Identity<BlockBase> strippedJungleWood();

        @NotNull Feature.Identity<BlockBase> strippedMangroveLog();

        @NotNull Feature.Identity<BlockBase> strippedMangroveWood();

        @NotNull Feature.Identity<BlockBase> strippedOakLog();

        @NotNull Feature.Identity<BlockBase> strippedOakWood();

        @NotNull Feature.Identity<BlockBase> strippedPaleOakLog();

        @NotNull Feature.Identity<BlockBase> strippedPaleOakWood();

        @NotNull Feature.Identity<BlockBase> strippedSpruceLog();

        @NotNull Feature.Identity<BlockBase> strippedSpruceWood();

        @NotNull Feature.Identity<BlockBase> strippedWarpedHyphae();

        @NotNull Feature.Identity<BlockBase> strippedWarpedStem();

        @NotNull Feature.Identity<BlockBase> structureBlock();

        @NotNull Feature.Identity<BlockBase> structureVoid();

        @NotNull Feature.Identity<BlockBase> sugarCane();

        @NotNull Feature.Identity<BlockBase> sunflower();

        @NotNull Feature.Identity<BlockBase> suspiciousGravel();

        @NotNull Feature.Identity<BlockBase> suspiciousSand();

        @NotNull Feature.Identity<BlockBase> sweetBerryBush();

        @NotNull Feature.Identity<BlockBase> tallDryGrass();

        @NotNull Feature.Identity<BlockBase> tallGrass();

        @NotNull Feature.Identity<BlockBase> tallSeagrass();

        @NotNull Feature.Identity<BlockBase> target();

        @NotNull Feature.Identity<BlockBase> terracotta();

        @NotNull Feature.Identity<BlockBase> testBlock();

        @NotNull Feature.Identity<BlockBase> testInstanceBlock();

        @NotNull Feature.Identity<BlockBase> tintedGlass();

        @NotNull Feature.Identity<BlockBase> tnt();

        @NotNull Feature.Identity<BlockBase> torch();

        @NotNull Feature.Identity<BlockBase> torchflower();

        @NotNull Feature.Identity<BlockBase> torchflowerCrop();

        @NotNull Feature.Identity<BlockBase> trappedChest();

        @NotNull Feature.Identity<BlockBase> trialSpawner();

        @NotNull Feature.Identity<BlockBase> tripwire();

        @NotNull Feature.Identity<BlockBase> tripwireHook();

        @NotNull Feature.Identity<BlockBase> tubeCoral();

        @NotNull Feature.Identity<BlockBase> tubeCoralBlock();

        @NotNull Feature.Identity<BlockBase> tubeCoralFan();

        @NotNull Feature.Identity<BlockBase> tubeCoralWallFan();

        @NotNull Feature.Identity<BlockBase> tuff();

        @NotNull Feature.Identity<BlockBase> tuffBrickSlab();

        @NotNull Feature.Identity<BlockBase> tuffBrickStairs();

        @NotNull Feature.Identity<BlockBase> tuffBrickWall();

        @NotNull Feature.Identity<BlockBase> tuffBricks();

        @NotNull Feature.Identity<BlockBase> tuffSlab();

        @NotNull Feature.Identity<BlockBase> tuffStairs();

        @NotNull Feature.Identity<BlockBase> tuffWall();

        @NotNull Feature.Identity<BlockBase> turtleEgg();

        @NotNull Feature.Identity<BlockBase> twistingVines();

        @NotNull Feature.Identity<BlockBase> twistingVinesPlant();

        @NotNull Feature.Identity<BlockBase> vault();

        @NotNull Feature.Identity<BlockBase> verdantFroglight();

        @NotNull Feature.Identity<BlockBase> vine();

        @NotNull Feature.Identity<BlockBase> voidAir();

        @NotNull Feature.Identity<BlockBase> wallTorch();

        @NotNull Feature.Identity<BlockBase> warpedButton();

        @NotNull Feature.Identity<BlockBase> warpedDoor();

        @NotNull Feature.Identity<BlockBase> warpedFence();

        @NotNull Feature.Identity<BlockBase> warpedFenceGate();

        @NotNull Feature.Identity<BlockBase> warpedFungus();

        @NotNull Feature.Identity<BlockBase> warpedHangingSign();

        @NotNull Feature.Identity<BlockBase> warpedHyphae();

        @NotNull Feature.Identity<BlockBase> warpedNylium();

        @NotNull Feature.Identity<BlockBase> warpedPlanks();

        @NotNull Feature.Identity<BlockBase> warpedPressurePlate();

        @NotNull Feature.Identity<BlockBase> warpedRoots();

        @NotNull Feature.Identity<BlockBase> warpedShelf();

        @NotNull Feature.Identity<BlockBase> warpedSign();

        @NotNull Feature.Identity<BlockBase> warpedSlab();

        @NotNull Feature.Identity<BlockBase> warpedStairs();

        @NotNull Feature.Identity<BlockBase> warpedStem();

        @NotNull Feature.Identity<BlockBase> warpedTrapdoor();

        @NotNull Feature.Identity<BlockBase> warpedWallHangingSign();

        @NotNull Feature.Identity<BlockBase> warpedWallSign();

        @NotNull Feature.Identity<BlockBase> warpedWartBlock();

        @NotNull Feature.Identity<BlockBase> water();

        @NotNull Feature.Identity<BlockBase> waterCauldron();

        @NotNull Feature.Identity<BlockBase> waxedChiseledCopper();

        @NotNull Feature.Identity<BlockBase> waxedCopperBars();

        @NotNull Feature.Identity<BlockBase> waxedCopperBlock();

        @NotNull Feature.Identity<BlockBase> waxedCopperBulb();

        @NotNull Feature.Identity<BlockBase> waxedCopperChain();

        @NotNull Feature.Identity<BlockBase> waxedCopperChest();

        @NotNull Feature.Identity<BlockBase> waxedCopperDoor();

        @NotNull Feature.Identity<BlockBase> waxedCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> waxedCopperGrate();

        @NotNull Feature.Identity<BlockBase> waxedCopperLantern();

        @NotNull Feature.Identity<BlockBase> waxedCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> waxedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedExposedChiseledCopper();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopper();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperBars();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperBulb();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperChain();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperChest();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperDoor();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperGrate();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperLantern();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedExposedLightningRod();

        @NotNull Feature.Identity<BlockBase> waxedLightningRod();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedChiseledCopper();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBars();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBulb();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChain();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChest();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperDoor();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGrate();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperLantern();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedLightningRod();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredChiseledCopper();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBars();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBulb();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChain();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChest();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperDoor();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGrate();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperLantern();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredLightningRod();

        @NotNull Feature.Identity<BlockBase> weatheredChiseledCopper();

        @NotNull Feature.Identity<BlockBase> weatheredCopper();

        @NotNull Feature.Identity<BlockBase> weatheredCopperBars();

        @NotNull Feature.Identity<BlockBase> weatheredCopperBulb();

        @NotNull Feature.Identity<BlockBase> weatheredCopperChain();

        @NotNull Feature.Identity<BlockBase> weatheredCopperChest();

        @NotNull Feature.Identity<BlockBase> weatheredCopperDoor();

        @NotNull Feature.Identity<BlockBase> weatheredCopperGolemStatue();

        @NotNull Feature.Identity<BlockBase> weatheredCopperGrate();

        @NotNull Feature.Identity<BlockBase> weatheredCopperLantern();

        @NotNull Feature.Identity<BlockBase> weatheredCopperTrapdoor();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopper();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> weatheredLightningRod();

        @NotNull Feature.Identity<BlockBase> weepingVines();

        @NotNull Feature.Identity<BlockBase> weepingVinesPlant();

        @NotNull Feature.Identity<BlockBase> wetSponge();

        @NotNull Feature.Identity<BlockBase> wheat();

        @NotNull Feature.Identity<BlockBase> whiteBanner();

        @NotNull Feature.Identity<BlockBase> whiteBed();

        @NotNull Feature.Identity<BlockBase> whiteCandle();

        @NotNull Feature.Identity<BlockBase> whiteCandleCake();

        @NotNull Feature.Identity<BlockBase> whiteCarpet();

        @NotNull Feature.Identity<BlockBase> whiteConcrete();

        @NotNull Feature.Identity<BlockBase> whiteConcretePowder();

        @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> whiteShulkerBox();

        @NotNull Feature.Identity<BlockBase> whiteStainedGlass();

        @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> whiteTerracotta();

        @NotNull Feature.Identity<BlockBase> whiteTulip();

        @NotNull Feature.Identity<BlockBase> whiteWallBanner();

        @NotNull Feature.Identity<BlockBase> whiteWool();

        @NotNull Feature.Identity<BlockBase> wildflowers();

        @NotNull Feature.Identity<BlockBase> witherRose();

        @NotNull Feature.Identity<BlockBase> witherSkeletonSkull();

        @NotNull Feature.Identity<BlockBase> witherSkeletonWallSkull();

        @NotNull Feature.Identity<BlockBase> yellowBanner();

        @NotNull Feature.Identity<BlockBase> yellowBed();

        @NotNull Feature.Identity<BlockBase> yellowCandle();

        @NotNull Feature.Identity<BlockBase> yellowCandleCake();

        @NotNull Feature.Identity<BlockBase> yellowCarpet();

        @NotNull Feature.Identity<BlockBase> yellowConcrete();

        @NotNull Feature.Identity<BlockBase> yellowConcretePowder();

        @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> yellowShulkerBox();

        @NotNull Feature.Identity<BlockBase> yellowStainedGlass();

        @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> yellowTerracotta();

        @NotNull Feature.Identity<BlockBase> yellowWallBanner();

        @NotNull Feature.Identity<BlockBase> yellowWool();

        @NotNull Feature.Identity<BlockBase> zombieHead();

        @NotNull Feature.Identity<BlockBase> zombieWallHead();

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

        @NotNull Feature.Identity<ItemBase> acaciaShelf();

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

        @NotNull Feature.Identity<ItemBase> bambooShelf();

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

        @NotNull Feature.Identity<ItemBase> birchShelf();

        @NotNull Feature.Identity<ItemBase> birchSign();

        @NotNull Feature.Identity<ItemBase> birchSlab();

        @NotNull Feature.Identity<ItemBase> birchStairs();

        @NotNull Feature.Identity<ItemBase> birchTrapdoor();

        @NotNull Feature.Identity<ItemBase> birchWood();

        @NotNull Feature.Identity<ItemBase> blackBanner();

        @NotNull Feature.Identity<ItemBase> blackBed();

        @NotNull Feature.Identity<ItemBase> blackBundle();

        @NotNull Feature.Identity<ItemBase> blackCandle();

        @NotNull Feature.Identity<ItemBase> blackCarpet();

        @NotNull Feature.Identity<ItemBase> blackConcrete();

        @NotNull Feature.Identity<ItemBase> blackConcretePowder();

        @NotNull Feature.Identity<ItemBase> blackDye();

        @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blackHarness();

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

        @NotNull Feature.Identity<ItemBase> blueBundle();

        @NotNull Feature.Identity<ItemBase> blueCandle();

        @NotNull Feature.Identity<ItemBase> blueCarpet();

        @NotNull Feature.Identity<ItemBase> blueConcrete();

        @NotNull Feature.Identity<ItemBase> blueConcretePowder();

        @NotNull Feature.Identity<ItemBase> blueDye();

        @NotNull Feature.Identity<ItemBase> blueEgg();

        @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blueHarness();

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

        @NotNull Feature.Identity<ItemBase> bordureIndentedBannerPattern();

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

        @NotNull Feature.Identity<ItemBase> brownBundle();

        @NotNull Feature.Identity<ItemBase> brownCandle();

        @NotNull Feature.Identity<ItemBase> brownCarpet();

        @NotNull Feature.Identity<ItemBase> brownConcrete();

        @NotNull Feature.Identity<ItemBase> brownConcretePowder();

        @NotNull Feature.Identity<ItemBase> brownDye();

        @NotNull Feature.Identity<ItemBase> brownEgg();

        @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> brownHarness();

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

        @NotNull Feature.Identity<ItemBase> bush();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cactusFlower();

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

        @NotNull Feature.Identity<ItemBase> cherryShelf();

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

        @NotNull Feature.Identity<ItemBase> chiseledResinBricks();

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

        @NotNull Feature.Identity<ItemBase> closedEyeblossom();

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

        @NotNull Feature.Identity<ItemBase> copperAxe();

        @NotNull Feature.Identity<ItemBase> copperBars();

        @NotNull Feature.Identity<ItemBase> copperBlock();

        @NotNull Feature.Identity<ItemBase> copperBoots();

        @NotNull Feature.Identity<ItemBase> copperBulb();

        @NotNull Feature.Identity<ItemBase> copperChain();

        @NotNull Feature.Identity<ItemBase> copperChest();

        @NotNull Feature.Identity<ItemBase> copperChestplate();

        @NotNull Feature.Identity<ItemBase> copperDoor();

        @NotNull Feature.Identity<ItemBase> copperGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> copperGolemStatue();

        @NotNull Feature.Identity<ItemBase> copperGrate();

        @NotNull Feature.Identity<ItemBase> copperHelmet();

        @NotNull Feature.Identity<ItemBase> copperHoe();

        @NotNull Feature.Identity<ItemBase> copperHorseArmor();

        @NotNull Feature.Identity<ItemBase> copperIngot();

        @NotNull Feature.Identity<ItemBase> copperLantern();

        @NotNull Feature.Identity<ItemBase> copperLeggings();

        @NotNull Feature.Identity<ItemBase> copperNugget();

        @NotNull Feature.Identity<ItemBase> copperOre();

        @NotNull Feature.Identity<ItemBase> copperPickaxe();

        @NotNull Feature.Identity<ItemBase> copperShovel();

        @NotNull Feature.Identity<ItemBase> copperSword();

        @NotNull Feature.Identity<ItemBase> copperTorch();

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

        @NotNull Feature.Identity<ItemBase> creakingHeart();

        @NotNull Feature.Identity<ItemBase> creakingSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> crimsonShelf();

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

        @NotNull Feature.Identity<ItemBase> cyanBundle();

        @NotNull Feature.Identity<ItemBase> cyanCandle();

        @NotNull Feature.Identity<ItemBase> cyanCarpet();

        @NotNull Feature.Identity<ItemBase> cyanConcrete();

        @NotNull Feature.Identity<ItemBase> cyanConcretePowder();

        @NotNull Feature.Identity<ItemBase> cyanDye();

        @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanHarness();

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

        @NotNull Feature.Identity<ItemBase> darkOakShelf();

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

        @NotNull Feature.Identity<ItemBase> driedGhast();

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

        @NotNull Feature.Identity<ItemBase> exposedCopperBars();

        @NotNull Feature.Identity<ItemBase> exposedCopperBulb();

        @NotNull Feature.Identity<ItemBase> exposedCopperChain();

        @NotNull Feature.Identity<ItemBase> exposedCopperChest();

        @NotNull Feature.Identity<ItemBase> exposedCopperDoor();

        @NotNull Feature.Identity<ItemBase> exposedCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> exposedCopperGrate();

        @NotNull Feature.Identity<ItemBase> exposedCopperLantern();

        @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> exposedCutCopper();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> exposedLightningRod();

        @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> farmland();

        @NotNull Feature.Identity<ItemBase> feather();

        @NotNull Feature.Identity<ItemBase> fermentedSpiderEye();

        @NotNull Feature.Identity<ItemBase> fern();

        @NotNull Feature.Identity<ItemBase> fieldMasonedBannerPattern();

        @NotNull Feature.Identity<ItemBase> filledMap();

        @NotNull Feature.Identity<ItemBase> fireCharge();

        @NotNull Feature.Identity<ItemBase> fireCoral();

        @NotNull Feature.Identity<ItemBase> fireCoralBlock();

        @NotNull Feature.Identity<ItemBase> fireCoralFan();

        @NotNull Feature.Identity<ItemBase> fireflyBush();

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

        @NotNull Feature.Identity<ItemBase> grayBundle();

        @NotNull Feature.Identity<ItemBase> grayCandle();

        @NotNull Feature.Identity<ItemBase> grayCarpet();

        @NotNull Feature.Identity<ItemBase> grayConcrete();

        @NotNull Feature.Identity<ItemBase> grayConcretePowder();

        @NotNull Feature.Identity<ItemBase> grayDye();

        @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> grayHarness();

        @NotNull Feature.Identity<ItemBase> grayShulkerBox();

        @NotNull Feature.Identity<ItemBase> grayStainedGlass();

        @NotNull Feature.Identity<ItemBase> grayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> grayTerracotta();

        @NotNull Feature.Identity<ItemBase> grayWool();

        @NotNull Feature.Identity<ItemBase> greenBanner();

        @NotNull Feature.Identity<ItemBase> greenBed();

        @NotNull Feature.Identity<ItemBase> greenBundle();

        @NotNull Feature.Identity<ItemBase> greenCandle();

        @NotNull Feature.Identity<ItemBase> greenCarpet();

        @NotNull Feature.Identity<ItemBase> greenConcrete();

        @NotNull Feature.Identity<ItemBase> greenConcretePowder();

        @NotNull Feature.Identity<ItemBase> greenDye();

        @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> greenHarness();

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

        @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> ironChain();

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

        @NotNull Feature.Identity<ItemBase> jungleShelf();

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

        @NotNull Feature.Identity<ItemBase> leafLitter();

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

        @NotNull Feature.Identity<ItemBase> lightBlueBundle();

        @NotNull Feature.Identity<ItemBase> lightBlueCandle();

        @NotNull Feature.Identity<ItemBase> lightBlueCarpet();

        @NotNull Feature.Identity<ItemBase> lightBlueConcrete();

        @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightBlueDye();

        @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightBlueHarness();

        @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightBlueTerracotta();

        @NotNull Feature.Identity<ItemBase> lightBlueWool();

        @NotNull Feature.Identity<ItemBase> lightGrayBanner();

        @NotNull Feature.Identity<ItemBase> lightGrayBed();

        @NotNull Feature.Identity<ItemBase> lightGrayBundle();

        @NotNull Feature.Identity<ItemBase> lightGrayCandle();

        @NotNull Feature.Identity<ItemBase> lightGrayCarpet();

        @NotNull Feature.Identity<ItemBase> lightGrayConcrete();

        @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightGrayDye();

        @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayHarness();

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

        @NotNull Feature.Identity<ItemBase> limeBundle();

        @NotNull Feature.Identity<ItemBase> limeCandle();

        @NotNull Feature.Identity<ItemBase> limeCarpet();

        @NotNull Feature.Identity<ItemBase> limeConcrete();

        @NotNull Feature.Identity<ItemBase> limeConcretePowder();

        @NotNull Feature.Identity<ItemBase> limeDye();

        @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> limeHarness();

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

        @NotNull Feature.Identity<ItemBase> magentaBundle();

        @NotNull Feature.Identity<ItemBase> magentaCandle();

        @NotNull Feature.Identity<ItemBase> magentaCarpet();

        @NotNull Feature.Identity<ItemBase> magentaConcrete();

        @NotNull Feature.Identity<ItemBase> magentaConcretePowder();

        @NotNull Feature.Identity<ItemBase> magentaDye();

        @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaHarness();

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

        @NotNull Feature.Identity<ItemBase> mangroveShelf();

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

        @NotNull Feature.Identity<ItemBase> musicDiscCreator();

        @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox();

        @NotNull Feature.Identity<ItemBase> musicDiscFar();

        @NotNull Feature.Identity<ItemBase> musicDiscLavaChicken();

        @NotNull Feature.Identity<ItemBase> musicDiscMall();

        @NotNull Feature.Identity<ItemBase> musicDiscMellohi();

        @NotNull Feature.Identity<ItemBase> musicDiscOtherside();

        @NotNull Feature.Identity<ItemBase> musicDiscPigstep();

        @NotNull Feature.Identity<ItemBase> musicDiscPrecipice();

        @NotNull Feature.Identity<ItemBase> musicDiscRelic();

        @NotNull Feature.Identity<ItemBase> musicDiscStal();

        @NotNull Feature.Identity<ItemBase> musicDiscStrad();

        @NotNull Feature.Identity<ItemBase> musicDiscTears();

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

        @NotNull Feature.Identity<ItemBase> oakShelf();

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

        @NotNull Feature.Identity<ItemBase> openEyeblossom();

        @NotNull Feature.Identity<ItemBase> orangeBanner();

        @NotNull Feature.Identity<ItemBase> orangeBed();

        @NotNull Feature.Identity<ItemBase> orangeBundle();

        @NotNull Feature.Identity<ItemBase> orangeCandle();

        @NotNull Feature.Identity<ItemBase> orangeCarpet();

        @NotNull Feature.Identity<ItemBase> orangeConcrete();

        @NotNull Feature.Identity<ItemBase> orangeConcretePowder();

        @NotNull Feature.Identity<ItemBase> orangeDye();

        @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeHarness();

        @NotNull Feature.Identity<ItemBase> orangeShulkerBox();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlass();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> orangeTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeTulip();

        @NotNull Feature.Identity<ItemBase> orangeWool();

        @NotNull Feature.Identity<ItemBase> oxeyeDaisy();

        @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperBars();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperChain();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperChest();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperLantern();

        @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> oxidizedLightningRod();

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> packedMud();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> paleHangingMoss();

        @NotNull Feature.Identity<ItemBase> paleMossBlock();

        @NotNull Feature.Identity<ItemBase> paleMossCarpet();

        @NotNull Feature.Identity<ItemBase> paleOakBoat();

        @NotNull Feature.Identity<ItemBase> paleOakButton();

        @NotNull Feature.Identity<ItemBase> paleOakChestBoat();

        @NotNull Feature.Identity<ItemBase> paleOakDoor();

        @NotNull Feature.Identity<ItemBase> paleOakFence();

        @NotNull Feature.Identity<ItemBase> paleOakFenceGate();

        @NotNull Feature.Identity<ItemBase> paleOakHangingSign();

        @NotNull Feature.Identity<ItemBase> paleOakLeaves();

        @NotNull Feature.Identity<ItemBase> paleOakLog();

        @NotNull Feature.Identity<ItemBase> paleOakPlanks();

        @NotNull Feature.Identity<ItemBase> paleOakPressurePlate();

        @NotNull Feature.Identity<ItemBase> paleOakSapling();

        @NotNull Feature.Identity<ItemBase> paleOakShelf();

        @NotNull Feature.Identity<ItemBase> paleOakSign();

        @NotNull Feature.Identity<ItemBase> paleOakSlab();

        @NotNull Feature.Identity<ItemBase> paleOakStairs();

        @NotNull Feature.Identity<ItemBase> paleOakTrapdoor();

        @NotNull Feature.Identity<ItemBase> paleOakWood();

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

        @NotNull Feature.Identity<ItemBase> pinkBundle();

        @NotNull Feature.Identity<ItemBase> pinkCandle();

        @NotNull Feature.Identity<ItemBase> pinkCarpet();

        @NotNull Feature.Identity<ItemBase> pinkConcrete();

        @NotNull Feature.Identity<ItemBase> pinkConcretePowder();

        @NotNull Feature.Identity<ItemBase> pinkDye();

        @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkHarness();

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

        @NotNull Feature.Identity<ItemBase> purpleBundle();

        @NotNull Feature.Identity<ItemBase> purpleCandle();

        @NotNull Feature.Identity<ItemBase> purpleCarpet();

        @NotNull Feature.Identity<ItemBase> purpleConcrete();

        @NotNull Feature.Identity<ItemBase> purpleConcretePowder();

        @NotNull Feature.Identity<ItemBase> purpleDye();

        @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleHarness();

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

        @NotNull Feature.Identity<ItemBase> redBundle();

        @NotNull Feature.Identity<ItemBase> redCandle();

        @NotNull Feature.Identity<ItemBase> redCarpet();

        @NotNull Feature.Identity<ItemBase> redConcrete();

        @NotNull Feature.Identity<ItemBase> redConcretePowder();

        @NotNull Feature.Identity<ItemBase> redDye();

        @NotNull Feature.Identity<ItemBase> redGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> redHarness();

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

        @NotNull Feature.Identity<ItemBase> resinBlock();

        @NotNull Feature.Identity<ItemBase> resinBrick();

        @NotNull Feature.Identity<ItemBase> resinBrickSlab();

        @NotNull Feature.Identity<ItemBase> resinBrickStairs();

        @NotNull Feature.Identity<ItemBase> resinBrickWall();

        @NotNull Feature.Identity<ItemBase> resinBricks();

        @NotNull Feature.Identity<ItemBase> resinClump();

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

        @NotNull Feature.Identity<ItemBase> shortDryGrass();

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

        @NotNull Feature.Identity<ItemBase> spruceShelf();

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

        @NotNull Feature.Identity<ItemBase> strippedPaleOakLog();

        @NotNull Feature.Identity<ItemBase> strippedPaleOakWood();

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

        @NotNull Feature.Identity<ItemBase> tallDryGrass();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> target();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> testBlock();

        @NotNull Feature.Identity<ItemBase> testInstanceBlock();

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

        @NotNull Feature.Identity<ItemBase> warpedShelf();

        @NotNull Feature.Identity<ItemBase> warpedSign();

        @NotNull Feature.Identity<ItemBase> warpedSlab();

        @NotNull Feature.Identity<ItemBase> warpedStairs();

        @NotNull Feature.Identity<ItemBase> warpedStem();

        @NotNull Feature.Identity<ItemBase> warpedTrapdoor();

        @NotNull Feature.Identity<ItemBase> warpedWartBlock();

        @NotNull Feature.Identity<ItemBase> waterBucket();

        @NotNull Feature.Identity<ItemBase> waxedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedCopperBars();

        @NotNull Feature.Identity<ItemBase> waxedCopperBlock();

        @NotNull Feature.Identity<ItemBase> waxedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedCopperChain();

        @NotNull Feature.Identity<ItemBase> waxedCopperChest();

        @NotNull Feature.Identity<ItemBase> waxedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> waxedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedCopperLantern();

        @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperBars();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperChain();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperChest();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperLantern();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedExposedLightningRod();

        @NotNull Feature.Identity<ItemBase> waxedLightningRod();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBars();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChain();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChest();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperLantern();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedLightningRod();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBars();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChain();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChest();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperLantern();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredLightningRod();

        @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCopperBars();

        @NotNull Feature.Identity<ItemBase> weatheredCopperBulb();

        @NotNull Feature.Identity<ItemBase> weatheredCopperChain();

        @NotNull Feature.Identity<ItemBase> weatheredCopperChest();

        @NotNull Feature.Identity<ItemBase> weatheredCopperDoor();

        @NotNull Feature.Identity<ItemBase> weatheredCopperGolemStatue();

        @NotNull Feature.Identity<ItemBase> weatheredCopperGrate();

        @NotNull Feature.Identity<ItemBase> weatheredCopperLantern();

        @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopper();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> weatheredCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> weatheredLightningRod();

        @NotNull Feature.Identity<ItemBase> weepingVines();

        @NotNull Feature.Identity<ItemBase> wetSponge();

        @NotNull Feature.Identity<ItemBase> wheat();

        @NotNull Feature.Identity<ItemBase> wheatSeeds();

        @NotNull Feature.Identity<ItemBase> whiteBanner();

        @NotNull Feature.Identity<ItemBase> whiteBed();

        @NotNull Feature.Identity<ItemBase> whiteBundle();

        @NotNull Feature.Identity<ItemBase> whiteCandle();

        @NotNull Feature.Identity<ItemBase> whiteCarpet();

        @NotNull Feature.Identity<ItemBase> whiteConcrete();

        @NotNull Feature.Identity<ItemBase> whiteConcretePowder();

        @NotNull Feature.Identity<ItemBase> whiteDye();

        @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteHarness();

        @NotNull Feature.Identity<ItemBase> whiteShulkerBox();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlass();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> whiteTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteTulip();

        @NotNull Feature.Identity<ItemBase> whiteWool();

        @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> wildflowers();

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

        @NotNull Feature.Identity<ItemBase> yellowBundle();

        @NotNull Feature.Identity<ItemBase> yellowCandle();

        @NotNull Feature.Identity<ItemBase> yellowCarpet();

        @NotNull Feature.Identity<ItemBase> yellowConcrete();

        @NotNull Feature.Identity<ItemBase> yellowConcretePowder();

        @NotNull Feature.Identity<ItemBase> yellowDye();

        @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowHarness();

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
    interface Entities extends Minecraft1216Platform.Entities {

        @NotNull Feature.Identity<EntityBase> copperGolem();

        @NotNull Feature.Identity<EntityBase> mannequin();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1216Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> copperChestClose();

        @NotNull Feature.Identity<SoundBase> copperChestOpen();

        @NotNull Feature.Identity<SoundBase> copperChestOxidizedClose();

        @NotNull Feature.Identity<SoundBase> copperChestOxidizedOpen();

        @NotNull Feature.Identity<SoundBase> copperChestWeatheredClose();

        @NotNull Feature.Identity<SoundBase> copperChestWeatheredOpen();

        @NotNull Feature.Identity<SoundBase> copperGolemStatueBreak();

        @NotNull Feature.Identity<SoundBase> copperGolemStatueFall();

        @NotNull Feature.Identity<SoundBase> copperGolemStatueHit();

        @NotNull Feature.Identity<SoundBase> copperGolemStatuePlace();

        @NotNull Feature.Identity<SoundBase> copperGolemStatueStep();

        @NotNull Feature.Identity<SoundBase> shelfActivate();

        @NotNull Feature.Identity<SoundBase> shelfBreak();

        @NotNull Feature.Identity<SoundBase> shelfDeactivate();

        @NotNull Feature.Identity<SoundBase> shelfFall();

        @NotNull Feature.Identity<SoundBase> shelfHit();

        @NotNull Feature.Identity<SoundBase> shelfMultiSwap();

        @NotNull Feature.Identity<SoundBase> shelfPlace();

        @NotNull Feature.Identity<SoundBase> shelfPlaceItem();

        @NotNull Feature.Identity<SoundBase> shelfSingleSwap();

        @NotNull Feature.Identity<SoundBase> shelfStep();

        @NotNull Feature.Identity<SoundBase> shelfTakeItem();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1216Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> copperGolemDeath();

        @NotNull Feature.Identity<SoundBase> copperGolemHurt();

        @NotNull Feature.Identity<SoundBase> copperGolemItemDrop();

        @NotNull Feature.Identity<SoundBase> copperGolemItemNoDrop();

        @NotNull Feature.Identity<SoundBase> copperGolemNoItemGet();

        @NotNull Feature.Identity<SoundBase> copperGolemNoItemNoGet();

        @NotNull Feature.Identity<SoundBase> copperGolemShear();

        @NotNull Feature.Identity<SoundBase> copperGolemSpawn();

        @NotNull Feature.Identity<SoundBase> copperGolemSpin();

        @NotNull Feature.Identity<SoundBase> copperGolemStep();

        @NotNull Feature.Identity<SoundBase> copperGolemBecomeStatue();

        @NotNull Feature.Identity<SoundBase> copperGolemOxidizedDeath();

        @NotNull Feature.Identity<SoundBase> copperGolemOxidizedHurt();

        @NotNull Feature.Identity<SoundBase> copperGolemOxidizedSpin();

        @NotNull Feature.Identity<SoundBase> copperGolemOxidizedStep();

        @NotNull Feature.Identity<SoundBase> copperGolemWeatheredDeath();

        @NotNull Feature.Identity<SoundBase> copperGolemWeatheredHurt();

        @NotNull Feature.Identity<SoundBase> copperGolemWeatheredSpin();

        @NotNull Feature.Identity<SoundBase> copperGolemWeatheredStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft1216Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipCopper();

    }

    @ApiStatus.NonExtendable
    interface SoundsWeather extends Minecraft190Platform.SoundsWeather {

        @NotNull Feature.Identity<SoundBase> endFlash();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1215Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> copperFireFlame();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock {

        @NotNull Feature.Identity<LootBase> acaciaButton();

        @NotNull Feature.Identity<LootBase> acaciaDoor();

        @NotNull Feature.Identity<LootBase> acaciaFence();

        @NotNull Feature.Identity<LootBase> acaciaFenceGate();

        @NotNull Feature.Identity<LootBase> acaciaHangingSign();

        @NotNull Feature.Identity<LootBase> acaciaLeaves();

        @NotNull Feature.Identity<LootBase> acaciaLog();

        @NotNull Feature.Identity<LootBase> acaciaPlanks();

        @NotNull Feature.Identity<LootBase> acaciaPressurePlate();

        @NotNull Feature.Identity<LootBase> acaciaSapling();

        @NotNull Feature.Identity<LootBase> acaciaShelf();

        @NotNull Feature.Identity<LootBase> acaciaSign();

        @NotNull Feature.Identity<LootBase> acaciaSlab();

        @NotNull Feature.Identity<LootBase> acaciaStairs();

        @NotNull Feature.Identity<LootBase> acaciaTrapdoor();

        @NotNull Feature.Identity<LootBase> acaciaWood();

        @NotNull Feature.Identity<LootBase> activatorRail();

        @NotNull Feature.Identity<LootBase> allium();

        @NotNull Feature.Identity<LootBase> amethystBlock();

        @NotNull Feature.Identity<LootBase> amethystCluster();

        @NotNull Feature.Identity<LootBase> ancientDebris();

        @NotNull Feature.Identity<LootBase> andesite();

        @NotNull Feature.Identity<LootBase> andesiteSlab();

        @NotNull Feature.Identity<LootBase> andesiteStairs();

        @NotNull Feature.Identity<LootBase> andesiteWall();

        @NotNull Feature.Identity<LootBase> anvil();

        @NotNull Feature.Identity<LootBase> attachedMelonStem();

        @NotNull Feature.Identity<LootBase> attachedPumpkinStem();

        @NotNull Feature.Identity<LootBase> azalea();

        @NotNull Feature.Identity<LootBase> azaleaLeaves();

        @NotNull Feature.Identity<LootBase> azureBluet();

        @NotNull Feature.Identity<LootBase> bamboo();

        @NotNull Feature.Identity<LootBase> bambooBlock();

        @NotNull Feature.Identity<LootBase> bambooButton();

        @NotNull Feature.Identity<LootBase> bambooDoor();

        @NotNull Feature.Identity<LootBase> bambooFence();

        @NotNull Feature.Identity<LootBase> bambooFenceGate();

        @NotNull Feature.Identity<LootBase> bambooHangingSign();

        @NotNull Feature.Identity<LootBase> bambooMosaic();

        @NotNull Feature.Identity<LootBase> bambooMosaicSlab();

        @NotNull Feature.Identity<LootBase> bambooMosaicStairs();

        @NotNull Feature.Identity<LootBase> bambooPlanks();

        @NotNull Feature.Identity<LootBase> bambooPressurePlate();

        @NotNull Feature.Identity<LootBase> bambooSapling();

        @NotNull Feature.Identity<LootBase> bambooShelf();

        @NotNull Feature.Identity<LootBase> bambooSign();

        @NotNull Feature.Identity<LootBase> bambooSlab();

        @NotNull Feature.Identity<LootBase> bambooStairs();

        @NotNull Feature.Identity<LootBase> bambooTrapdoor();

        @NotNull Feature.Identity<LootBase> barrel();

        @NotNull Feature.Identity<LootBase> basalt();

        @NotNull Feature.Identity<LootBase> beacon();

        @NotNull Feature.Identity<LootBase> beeNest();

        @NotNull Feature.Identity<LootBase> beehive();

        @NotNull Feature.Identity<LootBase> beetroots();

        @NotNull Feature.Identity<LootBase> bell();

        @NotNull Feature.Identity<LootBase> bigDripleaf();

        @NotNull Feature.Identity<LootBase> bigDripleafStem();

        @NotNull Feature.Identity<LootBase> birchButton();

        @NotNull Feature.Identity<LootBase> birchDoor();

        @NotNull Feature.Identity<LootBase> birchFence();

        @NotNull Feature.Identity<LootBase> birchFenceGate();

        @NotNull Feature.Identity<LootBase> birchHangingSign();

        @NotNull Feature.Identity<LootBase> birchLeaves();

        @NotNull Feature.Identity<LootBase> birchLog();

        @NotNull Feature.Identity<LootBase> birchPlanks();

        @NotNull Feature.Identity<LootBase> birchPressurePlate();

        @NotNull Feature.Identity<LootBase> birchSapling();

        @NotNull Feature.Identity<LootBase> birchShelf();

        @NotNull Feature.Identity<LootBase> birchSign();

        @NotNull Feature.Identity<LootBase> birchSlab();

        @NotNull Feature.Identity<LootBase> birchStairs();

        @NotNull Feature.Identity<LootBase> birchTrapdoor();

        @NotNull Feature.Identity<LootBase> birchWood();

        @NotNull Feature.Identity<LootBase> blackBanner();

        @NotNull Feature.Identity<LootBase> blackBed();

        @NotNull Feature.Identity<LootBase> blackCandle();

        @NotNull Feature.Identity<LootBase> blackCandleCake();

        @NotNull Feature.Identity<LootBase> blackCarpet();

        @NotNull Feature.Identity<LootBase> blackConcrete();

        @NotNull Feature.Identity<LootBase> blackConcretePowder();

        @NotNull Feature.Identity<LootBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blackShulkerBox();

        @NotNull Feature.Identity<LootBase> blackStainedGlass();

        @NotNull Feature.Identity<LootBase> blackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blackTerracotta();

        @NotNull Feature.Identity<LootBase> blackWool();

        @NotNull Feature.Identity<LootBase> blackstone();

        @NotNull Feature.Identity<LootBase> blackstoneSlab();

        @NotNull Feature.Identity<LootBase> blackstoneStairs();

        @NotNull Feature.Identity<LootBase> blackstoneWall();

        @NotNull Feature.Identity<LootBase> blastFurnace();

        @NotNull Feature.Identity<LootBase> blueBanner();

        @NotNull Feature.Identity<LootBase> blueBed();

        @NotNull Feature.Identity<LootBase> blueCandle();

        @NotNull Feature.Identity<LootBase> blueCandleCake();

        @NotNull Feature.Identity<LootBase> blueCarpet();

        @NotNull Feature.Identity<LootBase> blueConcrete();

        @NotNull Feature.Identity<LootBase> blueConcretePowder();

        @NotNull Feature.Identity<LootBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blueIce();

        @NotNull Feature.Identity<LootBase> blueOrchid();

        @NotNull Feature.Identity<LootBase> blueShulkerBox();

        @NotNull Feature.Identity<LootBase> blueStainedGlass();

        @NotNull Feature.Identity<LootBase> blueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blueTerracotta();

        @NotNull Feature.Identity<LootBase> blueWool();

        @NotNull Feature.Identity<LootBase> boneBlock();

        @NotNull Feature.Identity<LootBase> bookshelf();

        @NotNull Feature.Identity<LootBase> brainCoral();

        @NotNull Feature.Identity<LootBase> brainCoralBlock();

        @NotNull Feature.Identity<LootBase> brainCoralFan();

        @NotNull Feature.Identity<LootBase> brewingStand();

        @NotNull Feature.Identity<LootBase> brickSlab();

        @NotNull Feature.Identity<LootBase> brickStairs();

        @NotNull Feature.Identity<LootBase> brickWall();

        @NotNull Feature.Identity<LootBase> bricks();

        @NotNull Feature.Identity<LootBase> brownBanner();

        @NotNull Feature.Identity<LootBase> brownBed();

        @NotNull Feature.Identity<LootBase> brownCandle();

        @NotNull Feature.Identity<LootBase> brownCandleCake();

        @NotNull Feature.Identity<LootBase> brownCarpet();

        @NotNull Feature.Identity<LootBase> brownConcrete();

        @NotNull Feature.Identity<LootBase> brownConcretePowder();

        @NotNull Feature.Identity<LootBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> brownMushroom();

        @NotNull Feature.Identity<LootBase> brownMushroomBlock();

        @NotNull Feature.Identity<LootBase> brownShulkerBox();

        @NotNull Feature.Identity<LootBase> brownStainedGlass();

        @NotNull Feature.Identity<LootBase> brownStainedGlassPane();

        @NotNull Feature.Identity<LootBase> brownTerracotta();

        @NotNull Feature.Identity<LootBase> brownWool();

        @NotNull Feature.Identity<LootBase> bubbleCoral();

        @NotNull Feature.Identity<LootBase> bubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> bubbleCoralFan();

        @NotNull Feature.Identity<LootBase> buddingAmethyst();

        @NotNull Feature.Identity<LootBase> bush();

        @NotNull Feature.Identity<LootBase> cactus();

        @NotNull Feature.Identity<LootBase> cactusFlower();

        @NotNull Feature.Identity<LootBase> cake();

        @NotNull Feature.Identity<LootBase> calcite();

        @NotNull Feature.Identity<LootBase> calibratedSculkSensor();

        @NotNull Feature.Identity<LootBase> campfire();

        @NotNull Feature.Identity<LootBase> candle();

        @NotNull Feature.Identity<LootBase> candleCake();

        @NotNull Feature.Identity<LootBase> carrots();

        @NotNull Feature.Identity<LootBase> cartographyTable();

        @NotNull Feature.Identity<LootBase> carvedPumpkin();

        @NotNull Feature.Identity<LootBase> cauldron();

        @NotNull Feature.Identity<LootBase> caveVines();

        @NotNull Feature.Identity<LootBase> caveVinesPlant();

        @NotNull Feature.Identity<LootBase> cherryButton();

        @NotNull Feature.Identity<LootBase> cherryDoor();

        @NotNull Feature.Identity<LootBase> cherryFence();

        @NotNull Feature.Identity<LootBase> cherryFenceGate();

        @NotNull Feature.Identity<LootBase> cherryHangingSign();

        @NotNull Feature.Identity<LootBase> cherryLeaves();

        @NotNull Feature.Identity<LootBase> cherryLog();

        @NotNull Feature.Identity<LootBase> cherryPlanks();

        @NotNull Feature.Identity<LootBase> cherryPressurePlate();

        @NotNull Feature.Identity<LootBase> cherrySapling();

        @NotNull Feature.Identity<LootBase> cherryShelf();

        @NotNull Feature.Identity<LootBase> cherrySign();

        @NotNull Feature.Identity<LootBase> cherrySlab();

        @NotNull Feature.Identity<LootBase> cherryStairs();

        @NotNull Feature.Identity<LootBase> cherryTrapdoor();

        @NotNull Feature.Identity<LootBase> cherryWood();

        @NotNull Feature.Identity<LootBase> chest();

        @NotNull Feature.Identity<LootBase> chippedAnvil();

        @NotNull Feature.Identity<LootBase> chiseledBookshelf();

        @NotNull Feature.Identity<LootBase> chiseledCopper();

        @NotNull Feature.Identity<LootBase> chiseledDeepslate();

        @NotNull Feature.Identity<LootBase> chiseledNetherBricks();

        @NotNull Feature.Identity<LootBase> chiseledPolishedBlackstone();

        @NotNull Feature.Identity<LootBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> chiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> chiseledResinBricks();

        @NotNull Feature.Identity<LootBase> chiseledSandstone();

        @NotNull Feature.Identity<LootBase> chiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> chiseledTuff();

        @NotNull Feature.Identity<LootBase> chiseledTuffBricks();

        @NotNull Feature.Identity<LootBase> chorusFlower();

        @NotNull Feature.Identity<LootBase> chorusPlant();

        @NotNull Feature.Identity<LootBase> clay();

        @NotNull Feature.Identity<LootBase> closedEyeblossom();

        @NotNull Feature.Identity<LootBase> coalBlock();

        @NotNull Feature.Identity<LootBase> coalOre();

        @NotNull Feature.Identity<LootBase> coarseDirt();

        @NotNull Feature.Identity<LootBase> cobbledDeepslate();

        @NotNull Feature.Identity<LootBase> cobbledDeepslateSlab();

        @NotNull Feature.Identity<LootBase> cobbledDeepslateStairs();

        @NotNull Feature.Identity<LootBase> cobbledDeepslateWall();

        @NotNull Feature.Identity<LootBase> cobblestone();

        @NotNull Feature.Identity<LootBase> cobblestoneSlab();

        @NotNull Feature.Identity<LootBase> cobblestoneStairs();

        @NotNull Feature.Identity<LootBase> cobblestoneWall();

        @NotNull Feature.Identity<LootBase> cobweb();

        @NotNull Feature.Identity<LootBase> cocoa();

        @NotNull Feature.Identity<LootBase> comparator();

        @NotNull Feature.Identity<LootBase> composter();

        @NotNull Feature.Identity<LootBase> conduit();

        @NotNull Feature.Identity<LootBase> copperBars();

        @NotNull Feature.Identity<LootBase> copperBlock();

        @NotNull Feature.Identity<LootBase> copperBulb();

        @NotNull Feature.Identity<LootBase> copperChain();

        @NotNull Feature.Identity<LootBase> copperChest();

        @NotNull Feature.Identity<LootBase> copperDoor();

        @NotNull Feature.Identity<LootBase> copperGolemStatue();

        @NotNull Feature.Identity<LootBase> copperGrate();

        @NotNull Feature.Identity<LootBase> copperLantern();

        @NotNull Feature.Identity<LootBase> copperOre();

        @NotNull Feature.Identity<LootBase> copperTorch();

        @NotNull Feature.Identity<LootBase> copperTrapdoor();

        @NotNull Feature.Identity<LootBase> cornflower();

        @NotNull Feature.Identity<LootBase> crackedDeepslateBricks();

        @NotNull Feature.Identity<LootBase> crackedDeepslateTiles();

        @NotNull Feature.Identity<LootBase> crackedNetherBricks();

        @NotNull Feature.Identity<LootBase> crackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<LootBase> crackedStoneBricks();

        @NotNull Feature.Identity<LootBase> crafter();

        @NotNull Feature.Identity<LootBase> craftingTable();

        @NotNull Feature.Identity<LootBase> creakingHeart();

        @NotNull Feature.Identity<LootBase> creeperHead();

        @NotNull Feature.Identity<LootBase> crimsonButton();

        @NotNull Feature.Identity<LootBase> crimsonDoor();

        @NotNull Feature.Identity<LootBase> crimsonFence();

        @NotNull Feature.Identity<LootBase> crimsonFenceGate();

        @NotNull Feature.Identity<LootBase> crimsonFungus();

        @NotNull Feature.Identity<LootBase> crimsonHangingSign();

        @NotNull Feature.Identity<LootBase> crimsonHyphae();

        @NotNull Feature.Identity<LootBase> crimsonNylium();

        @NotNull Feature.Identity<LootBase> crimsonPlanks();

        @NotNull Feature.Identity<LootBase> crimsonPressurePlate();

        @NotNull Feature.Identity<LootBase> crimsonRoots();

        @NotNull Feature.Identity<LootBase> crimsonShelf();

        @NotNull Feature.Identity<LootBase> crimsonSign();

        @NotNull Feature.Identity<LootBase> crimsonSlab();

        @NotNull Feature.Identity<LootBase> crimsonStairs();

        @NotNull Feature.Identity<LootBase> crimsonStem();

        @NotNull Feature.Identity<LootBase> crimsonTrapdoor();

        @NotNull Feature.Identity<LootBase> cryingObsidian();

        @NotNull Feature.Identity<LootBase> cutCopper();

        @NotNull Feature.Identity<LootBase> cutCopperSlab();

        @NotNull Feature.Identity<LootBase> cutCopperStairs();

        @NotNull Feature.Identity<LootBase> cutRedSandstone();

        @NotNull Feature.Identity<LootBase> cutRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> cutSandstone();

        @NotNull Feature.Identity<LootBase> cutSandstoneSlab();

        @NotNull Feature.Identity<LootBase> cyanBanner();

        @NotNull Feature.Identity<LootBase> cyanBed();

        @NotNull Feature.Identity<LootBase> cyanCandle();

        @NotNull Feature.Identity<LootBase> cyanCandleCake();

        @NotNull Feature.Identity<LootBase> cyanCarpet();

        @NotNull Feature.Identity<LootBase> cyanConcrete();

        @NotNull Feature.Identity<LootBase> cyanConcretePowder();

        @NotNull Feature.Identity<LootBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> cyanShulkerBox();

        @NotNull Feature.Identity<LootBase> cyanStainedGlass();

        @NotNull Feature.Identity<LootBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> cyanTerracotta();

        @NotNull Feature.Identity<LootBase> cyanWool();

        @NotNull Feature.Identity<LootBase> damagedAnvil();

        @NotNull Feature.Identity<LootBase> dandelion();

        @NotNull Feature.Identity<LootBase> darkOakButton();

        @NotNull Feature.Identity<LootBase> darkOakDoor();

        @NotNull Feature.Identity<LootBase> darkOakFence();

        @NotNull Feature.Identity<LootBase> darkOakFenceGate();

        @NotNull Feature.Identity<LootBase> darkOakHangingSign();

        @NotNull Feature.Identity<LootBase> darkOakLeaves();

        @NotNull Feature.Identity<LootBase> darkOakLog();

        @NotNull Feature.Identity<LootBase> darkOakPlanks();

        @NotNull Feature.Identity<LootBase> darkOakPressurePlate();

        @NotNull Feature.Identity<LootBase> darkOakSapling();

        @NotNull Feature.Identity<LootBase> darkOakShelf();

        @NotNull Feature.Identity<LootBase> darkOakSign();

        @NotNull Feature.Identity<LootBase> darkOakSlab();

        @NotNull Feature.Identity<LootBase> darkOakStairs();

        @NotNull Feature.Identity<LootBase> darkOakTrapdoor();

        @NotNull Feature.Identity<LootBase> darkOakWood();

        @NotNull Feature.Identity<LootBase> darkPrismarine();

        @NotNull Feature.Identity<LootBase> darkPrismarineSlab();

        @NotNull Feature.Identity<LootBase> darkPrismarineStairs();

        @NotNull Feature.Identity<LootBase> daylightDetector();

        @NotNull Feature.Identity<LootBase> deadBrainCoral();

        @NotNull Feature.Identity<LootBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> deadBrainCoralFan();

        @NotNull Feature.Identity<LootBase> deadBubbleCoral();

        @NotNull Feature.Identity<LootBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> deadBush();

        @NotNull Feature.Identity<LootBase> deadFireCoral();

        @NotNull Feature.Identity<LootBase> deadFireCoralBlock();

        @NotNull Feature.Identity<LootBase> deadFireCoralFan();

        @NotNull Feature.Identity<LootBase> deadHornCoral();

        @NotNull Feature.Identity<LootBase> deadHornCoralBlock();

        @NotNull Feature.Identity<LootBase> deadHornCoralFan();

        @NotNull Feature.Identity<LootBase> deadTubeCoral();

        @NotNull Feature.Identity<LootBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> deadTubeCoralFan();

        @NotNull Feature.Identity<LootBase> decoratedPot();

        @NotNull Feature.Identity<LootBase> deepslate();

        @NotNull Feature.Identity<LootBase> deepslateBrickSlab();

        @NotNull Feature.Identity<LootBase> deepslateBrickStairs();

        @NotNull Feature.Identity<LootBase> deepslateBrickWall();

        @NotNull Feature.Identity<LootBase> deepslateBricks();

        @NotNull Feature.Identity<LootBase> deepslateCoalOre();

        @NotNull Feature.Identity<LootBase> deepslateCopperOre();

        @NotNull Feature.Identity<LootBase> deepslateDiamondOre();

        @NotNull Feature.Identity<LootBase> deepslateEmeraldOre();

        @NotNull Feature.Identity<LootBase> deepslateGoldOre();

        @NotNull Feature.Identity<LootBase> deepslateIronOre();

        @NotNull Feature.Identity<LootBase> deepslateLapisOre();

        @NotNull Feature.Identity<LootBase> deepslateRedstoneOre();

        @NotNull Feature.Identity<LootBase> deepslateTileSlab();

        @NotNull Feature.Identity<LootBase> deepslateTileStairs();

        @NotNull Feature.Identity<LootBase> deepslateTileWall();

        @NotNull Feature.Identity<LootBase> deepslateTiles();

        @NotNull Feature.Identity<LootBase> detectorRail();

        @NotNull Feature.Identity<LootBase> diamondBlock();

        @NotNull Feature.Identity<LootBase> diamondOre();

        @NotNull Feature.Identity<LootBase> diorite();

        @NotNull Feature.Identity<LootBase> dioriteSlab();

        @NotNull Feature.Identity<LootBase> dioriteStairs();

        @NotNull Feature.Identity<LootBase> dioriteWall();

        @NotNull Feature.Identity<LootBase> dirt();

        @NotNull Feature.Identity<LootBase> dirtPath();

        @NotNull Feature.Identity<LootBase> dispenser();

        @NotNull Feature.Identity<LootBase> dragonEgg();

        @NotNull Feature.Identity<LootBase> dragonHead();

        @NotNull Feature.Identity<LootBase> driedGhast();

        @NotNull Feature.Identity<LootBase> driedKelpBlock();

        @NotNull Feature.Identity<LootBase> dripstoneBlock();

        @NotNull Feature.Identity<LootBase> dropper();

        @NotNull Feature.Identity<LootBase> emeraldBlock();

        @NotNull Feature.Identity<LootBase> emeraldOre();

        @NotNull Feature.Identity<LootBase> enchantingTable();

        @NotNull Feature.Identity<LootBase> endRod();

        @NotNull Feature.Identity<LootBase> endStone();

        @NotNull Feature.Identity<LootBase> endStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> endStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> endStoneBrickWall();

        @NotNull Feature.Identity<LootBase> endStoneBricks();

        @NotNull Feature.Identity<LootBase> enderChest();

        @NotNull Feature.Identity<LootBase> exposedChiseledCopper();

        @NotNull Feature.Identity<LootBase> exposedCopper();

        @NotNull Feature.Identity<LootBase> exposedCopperBars();

        @NotNull Feature.Identity<LootBase> exposedCopperBulb();

        @NotNull Feature.Identity<LootBase> exposedCopperChain();

        @NotNull Feature.Identity<LootBase> exposedCopperChest();

        @NotNull Feature.Identity<LootBase> exposedCopperDoor();

        @NotNull Feature.Identity<LootBase> exposedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> exposedCopperGrate();

        @NotNull Feature.Identity<LootBase> exposedCopperLantern();

        @NotNull Feature.Identity<LootBase> exposedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> exposedCutCopper();

        @NotNull Feature.Identity<LootBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> exposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> exposedLightningRod();

        @NotNull Feature.Identity<LootBase> farmland();

        @NotNull Feature.Identity<LootBase> fern();

        @NotNull Feature.Identity<LootBase> fire();

        @NotNull Feature.Identity<LootBase> fireCoral();

        @NotNull Feature.Identity<LootBase> fireCoralBlock();

        @NotNull Feature.Identity<LootBase> fireCoralFan();

        @NotNull Feature.Identity<LootBase> fireflyBush();

        @NotNull Feature.Identity<LootBase> fletchingTable();

        @NotNull Feature.Identity<LootBase> flowerPot();

        @NotNull Feature.Identity<LootBase> floweringAzalea();

        @NotNull Feature.Identity<LootBase> floweringAzaleaLeaves();

        @NotNull Feature.Identity<LootBase> frogspawn();

        @NotNull Feature.Identity<LootBase> frostedIce();

        @NotNull Feature.Identity<LootBase> furnace();

        @NotNull Feature.Identity<LootBase> gildedBlackstone();

        @NotNull Feature.Identity<LootBase> glass();

        @NotNull Feature.Identity<LootBase> glassPane();

        @NotNull Feature.Identity<LootBase> glowLichen();

        @NotNull Feature.Identity<LootBase> glowstone();

        @NotNull Feature.Identity<LootBase> goldBlock();

        @NotNull Feature.Identity<LootBase> goldOre();

        @NotNull Feature.Identity<LootBase> granite();

        @NotNull Feature.Identity<LootBase> graniteSlab();

        @NotNull Feature.Identity<LootBase> graniteStairs();

        @NotNull Feature.Identity<LootBase> graniteWall();

        @NotNull Feature.Identity<LootBase> grassBlock();

        @NotNull Feature.Identity<LootBase> gravel();

        @NotNull Feature.Identity<LootBase> grayBanner();

        @NotNull Feature.Identity<LootBase> grayBed();

        @NotNull Feature.Identity<LootBase> grayCandle();

        @NotNull Feature.Identity<LootBase> grayCandleCake();

        @NotNull Feature.Identity<LootBase> grayCarpet();

        @NotNull Feature.Identity<LootBase> grayConcrete();

        @NotNull Feature.Identity<LootBase> grayConcretePowder();

        @NotNull Feature.Identity<LootBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> grayShulkerBox();

        @NotNull Feature.Identity<LootBase> grayStainedGlass();

        @NotNull Feature.Identity<LootBase> grayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> grayTerracotta();

        @NotNull Feature.Identity<LootBase> grayWool();

        @NotNull Feature.Identity<LootBase> greenBanner();

        @NotNull Feature.Identity<LootBase> greenBed();

        @NotNull Feature.Identity<LootBase> greenCandle();

        @NotNull Feature.Identity<LootBase> greenCandleCake();

        @NotNull Feature.Identity<LootBase> greenCarpet();

        @NotNull Feature.Identity<LootBase> greenConcrete();

        @NotNull Feature.Identity<LootBase> greenConcretePowder();

        @NotNull Feature.Identity<LootBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> greenShulkerBox();

        @NotNull Feature.Identity<LootBase> greenStainedGlass();

        @NotNull Feature.Identity<LootBase> greenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> greenTerracotta();

        @NotNull Feature.Identity<LootBase> greenWool();

        @NotNull Feature.Identity<LootBase> grindstone();

        @NotNull Feature.Identity<LootBase> hangingRoots();

        @NotNull Feature.Identity<LootBase> hayBlock();

        @NotNull Feature.Identity<LootBase> heavyCore();

        @NotNull Feature.Identity<LootBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> honeyBlock();

        @NotNull Feature.Identity<LootBase> honeycombBlock();

        @NotNull Feature.Identity<LootBase> hopper();

        @NotNull Feature.Identity<LootBase> hornCoral();

        @NotNull Feature.Identity<LootBase> hornCoralBlock();

        @NotNull Feature.Identity<LootBase> hornCoralFan();

        @NotNull Feature.Identity<LootBase> ice();

        @NotNull Feature.Identity<LootBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedCobblestone();

        @NotNull Feature.Identity<LootBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedDeepslate();

        @NotNull Feature.Identity<LootBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedStone();

        @NotNull Feature.Identity<LootBase> infestedStoneBricks();

        @NotNull Feature.Identity<LootBase> ironBars();

        @NotNull Feature.Identity<LootBase> ironBlock();

        @NotNull Feature.Identity<LootBase> ironChain();

        @NotNull Feature.Identity<LootBase> ironDoor();

        @NotNull Feature.Identity<LootBase> ironOre();

        @NotNull Feature.Identity<LootBase> ironTrapdoor();

        @NotNull Feature.Identity<LootBase> jackOLantern();

        @NotNull Feature.Identity<LootBase> jukebox();

        @NotNull Feature.Identity<LootBase> jungleButton();

        @NotNull Feature.Identity<LootBase> jungleDoor();

        @NotNull Feature.Identity<LootBase> jungleFence();

        @NotNull Feature.Identity<LootBase> jungleFenceGate();

        @NotNull Feature.Identity<LootBase> jungleHangingSign();

        @NotNull Feature.Identity<LootBase> jungleLeaves();

        @NotNull Feature.Identity<LootBase> jungleLog();

        @NotNull Feature.Identity<LootBase> junglePlanks();

        @NotNull Feature.Identity<LootBase> junglePressurePlate();

        @NotNull Feature.Identity<LootBase> jungleSapling();

        @NotNull Feature.Identity<LootBase> jungleShelf();

        @NotNull Feature.Identity<LootBase> jungleSign();

        @NotNull Feature.Identity<LootBase> jungleSlab();

        @NotNull Feature.Identity<LootBase> jungleStairs();

        @NotNull Feature.Identity<LootBase> jungleTrapdoor();

        @NotNull Feature.Identity<LootBase> jungleWood();

        @NotNull Feature.Identity<LootBase> kelp();

        @NotNull Feature.Identity<LootBase> kelpPlant();

        @NotNull Feature.Identity<LootBase> ladder();

        @NotNull Feature.Identity<LootBase> lantern();

        @NotNull Feature.Identity<LootBase> lapisBlock();

        @NotNull Feature.Identity<LootBase> lapisOre();

        @NotNull Feature.Identity<LootBase> largeAmethystBud();

        @NotNull Feature.Identity<LootBase> largeFern();

        @NotNull Feature.Identity<LootBase> lavaCauldron();

        @NotNull Feature.Identity<LootBase> leafLitter();

        @NotNull Feature.Identity<LootBase> lectern();

        @NotNull Feature.Identity<LootBase> lever();

        @NotNull Feature.Identity<LootBase> lightBlueBanner();

        @NotNull Feature.Identity<LootBase> lightBlueBed();

        @NotNull Feature.Identity<LootBase> lightBlueCandle();

        @NotNull Feature.Identity<LootBase> lightBlueCandleCake();

        @NotNull Feature.Identity<LootBase> lightBlueCarpet();

        @NotNull Feature.Identity<LootBase> lightBlueConcrete();

        @NotNull Feature.Identity<LootBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> lightBlueWool();

        @NotNull Feature.Identity<LootBase> lightGrayBanner();

        @NotNull Feature.Identity<LootBase> lightGrayBed();

        @NotNull Feature.Identity<LootBase> lightGrayCandle();

        @NotNull Feature.Identity<LootBase> lightGrayCandleCake();

        @NotNull Feature.Identity<LootBase> lightGrayCarpet();

        @NotNull Feature.Identity<LootBase> lightGrayConcrete();

        @NotNull Feature.Identity<LootBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayWool();

        @NotNull Feature.Identity<LootBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> lightningRod();

        @NotNull Feature.Identity<LootBase> lilac();

        @NotNull Feature.Identity<LootBase> lilyOfTheValley();

        @NotNull Feature.Identity<LootBase> lilyPad();

        @NotNull Feature.Identity<LootBase> limeBanner();

        @NotNull Feature.Identity<LootBase> limeBed();

        @NotNull Feature.Identity<LootBase> limeCandle();

        @NotNull Feature.Identity<LootBase> limeCandleCake();

        @NotNull Feature.Identity<LootBase> limeCarpet();

        @NotNull Feature.Identity<LootBase> limeConcrete();

        @NotNull Feature.Identity<LootBase> limeConcretePowder();

        @NotNull Feature.Identity<LootBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> limeShulkerBox();

        @NotNull Feature.Identity<LootBase> limeStainedGlass();

        @NotNull Feature.Identity<LootBase> limeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> limeTerracotta();

        @NotNull Feature.Identity<LootBase> limeWool();

        @NotNull Feature.Identity<LootBase> lodestone();

        @NotNull Feature.Identity<LootBase> loom();

        @NotNull Feature.Identity<LootBase> magentaBanner();

        @NotNull Feature.Identity<LootBase> magentaBed();

        @NotNull Feature.Identity<LootBase> magentaCandle();

        @NotNull Feature.Identity<LootBase> magentaCandleCake();

        @NotNull Feature.Identity<LootBase> magentaCarpet();

        @NotNull Feature.Identity<LootBase> magentaConcrete();

        @NotNull Feature.Identity<LootBase> magentaConcretePowder();

        @NotNull Feature.Identity<LootBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> magentaShulkerBox();

        @NotNull Feature.Identity<LootBase> magentaStainedGlass();

        @NotNull Feature.Identity<LootBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> magentaTerracotta();

        @NotNull Feature.Identity<LootBase> magentaWool();

        @NotNull Feature.Identity<LootBase> magmaBlock();

        @NotNull Feature.Identity<LootBase> mangroveButton();

        @NotNull Feature.Identity<LootBase> mangroveDoor();

        @NotNull Feature.Identity<LootBase> mangroveFence();

        @NotNull Feature.Identity<LootBase> mangroveFenceGate();

        @NotNull Feature.Identity<LootBase> mangroveHangingSign();

        @NotNull Feature.Identity<LootBase> mangroveLeaves();

        @NotNull Feature.Identity<LootBase> mangroveLog();

        @NotNull Feature.Identity<LootBase> mangrovePlanks();

        @NotNull Feature.Identity<LootBase> mangrovePressurePlate();

        @NotNull Feature.Identity<LootBase> mangrovePropagule();

        @NotNull Feature.Identity<LootBase> mangroveRoots();

        @NotNull Feature.Identity<LootBase> mangroveShelf();

        @NotNull Feature.Identity<LootBase> mangroveSign();

        @NotNull Feature.Identity<LootBase> mangroveSlab();

        @NotNull Feature.Identity<LootBase> mangroveStairs();

        @NotNull Feature.Identity<LootBase> mangroveTrapdoor();

        @NotNull Feature.Identity<LootBase> mangroveWood();

        @NotNull Feature.Identity<LootBase> mediumAmethystBud();

        @NotNull Feature.Identity<LootBase> melon();

        @NotNull Feature.Identity<LootBase> melonStem();

        @NotNull Feature.Identity<LootBase> mossBlock();

        @NotNull Feature.Identity<LootBase> mossCarpet();

        @NotNull Feature.Identity<LootBase> mossyCobblestone();

        @NotNull Feature.Identity<LootBase> mossyCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> mossyCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> mossyStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> mossyStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> mossyStoneBrickWall();

        @NotNull Feature.Identity<LootBase> mossyStoneBricks();

        @NotNull Feature.Identity<LootBase> mud();

        @NotNull Feature.Identity<LootBase> mudBrickSlab();

        @NotNull Feature.Identity<LootBase> mudBrickStairs();

        @NotNull Feature.Identity<LootBase> mudBrickWall();

        @NotNull Feature.Identity<LootBase> mudBricks();

        @NotNull Feature.Identity<LootBase> muddyMangroveRoots();

        @NotNull Feature.Identity<LootBase> mushroomStem();

        @NotNull Feature.Identity<LootBase> mycelium();

        @NotNull Feature.Identity<LootBase> netherBrickFence();

        @NotNull Feature.Identity<LootBase> netherBrickSlab();

        @NotNull Feature.Identity<LootBase> netherBrickStairs();

        @NotNull Feature.Identity<LootBase> netherBrickWall();

        @NotNull Feature.Identity<LootBase> netherBricks();

        @NotNull Feature.Identity<LootBase> netherGoldOre();

        @NotNull Feature.Identity<LootBase> netherPortal();

        @NotNull Feature.Identity<LootBase> netherQuartzOre();

        @NotNull Feature.Identity<LootBase> netherSprouts();

        @NotNull Feature.Identity<LootBase> netherWart();

        @NotNull Feature.Identity<LootBase> netherWartBlock();

        @NotNull Feature.Identity<LootBase> netheriteBlock();

        @NotNull Feature.Identity<LootBase> netherrack();

        @NotNull Feature.Identity<LootBase> noteBlock();

        @NotNull Feature.Identity<LootBase> oakButton();

        @NotNull Feature.Identity<LootBase> oakDoor();

        @NotNull Feature.Identity<LootBase> oakFence();

        @NotNull Feature.Identity<LootBase> oakFenceGate();

        @NotNull Feature.Identity<LootBase> oakHangingSign();

        @NotNull Feature.Identity<LootBase> oakLeaves();

        @NotNull Feature.Identity<LootBase> oakLog();

        @NotNull Feature.Identity<LootBase> oakPlanks();

        @NotNull Feature.Identity<LootBase> oakPressurePlate();

        @NotNull Feature.Identity<LootBase> oakSapling();

        @NotNull Feature.Identity<LootBase> oakShelf();

        @NotNull Feature.Identity<LootBase> oakSign();

        @NotNull Feature.Identity<LootBase> oakSlab();

        @NotNull Feature.Identity<LootBase> oakStairs();

        @NotNull Feature.Identity<LootBase> oakTrapdoor();

        @NotNull Feature.Identity<LootBase> oakWood();

        @NotNull Feature.Identity<LootBase> observer();

        @NotNull Feature.Identity<LootBase> obsidian();

        @NotNull Feature.Identity<LootBase> ochreFroglight();

        @NotNull Feature.Identity<LootBase> openEyeblossom();

        @NotNull Feature.Identity<LootBase> orangeBanner();

        @NotNull Feature.Identity<LootBase> orangeBed();

        @NotNull Feature.Identity<LootBase> orangeCandle();

        @NotNull Feature.Identity<LootBase> orangeCandleCake();

        @NotNull Feature.Identity<LootBase> orangeCarpet();

        @NotNull Feature.Identity<LootBase> orangeConcrete();

        @NotNull Feature.Identity<LootBase> orangeConcretePowder();

        @NotNull Feature.Identity<LootBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> orangeShulkerBox();

        @NotNull Feature.Identity<LootBase> orangeStainedGlass();

        @NotNull Feature.Identity<LootBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> orangeTerracotta();

        @NotNull Feature.Identity<LootBase> orangeTulip();

        @NotNull Feature.Identity<LootBase> orangeWool();

        @NotNull Feature.Identity<LootBase> oxeyeDaisy();

        @NotNull Feature.Identity<LootBase> oxidizedChiseledCopper();

        @NotNull Feature.Identity<LootBase> oxidizedCopper();

        @NotNull Feature.Identity<LootBase> oxidizedCopperBars();

        @NotNull Feature.Identity<LootBase> oxidizedCopperBulb();

        @NotNull Feature.Identity<LootBase> oxidizedCopperChain();

        @NotNull Feature.Identity<LootBase> oxidizedCopperChest();

        @NotNull Feature.Identity<LootBase> oxidizedCopperDoor();

        @NotNull Feature.Identity<LootBase> oxidizedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> oxidizedCopperGrate();

        @NotNull Feature.Identity<LootBase> oxidizedCopperLantern();

        @NotNull Feature.Identity<LootBase> oxidizedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> oxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> oxidizedLightningRod();

        @NotNull Feature.Identity<LootBase> packedIce();

        @NotNull Feature.Identity<LootBase> packedMud();

        @NotNull Feature.Identity<LootBase> paleHangingMoss();

        @NotNull Feature.Identity<LootBase> paleMossBlock();

        @NotNull Feature.Identity<LootBase> paleMossCarpet();

        @NotNull Feature.Identity<LootBase> paleOakButton();

        @NotNull Feature.Identity<LootBase> paleOakDoor();

        @NotNull Feature.Identity<LootBase> paleOakFence();

        @NotNull Feature.Identity<LootBase> paleOakFenceGate();

        @NotNull Feature.Identity<LootBase> paleOakHangingSign();

        @NotNull Feature.Identity<LootBase> paleOakLeaves();

        @NotNull Feature.Identity<LootBase> paleOakLog();

        @NotNull Feature.Identity<LootBase> paleOakPlanks();

        @NotNull Feature.Identity<LootBase> paleOakPressurePlate();

        @NotNull Feature.Identity<LootBase> paleOakSapling();

        @NotNull Feature.Identity<LootBase> paleOakShelf();

        @NotNull Feature.Identity<LootBase> paleOakSign();

        @NotNull Feature.Identity<LootBase> paleOakSlab();

        @NotNull Feature.Identity<LootBase> paleOakStairs();

        @NotNull Feature.Identity<LootBase> paleOakTrapdoor();

        @NotNull Feature.Identity<LootBase> paleOakWood();

        @NotNull Feature.Identity<LootBase> pearlescentFroglight();

        @NotNull Feature.Identity<LootBase> peony();

        @NotNull Feature.Identity<LootBase> petrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> piglinHead();

        @NotNull Feature.Identity<LootBase> pinkBanner();

        @NotNull Feature.Identity<LootBase> pinkBed();

        @NotNull Feature.Identity<LootBase> pinkCandle();

        @NotNull Feature.Identity<LootBase> pinkCandleCake();

        @NotNull Feature.Identity<LootBase> pinkCarpet();

        @NotNull Feature.Identity<LootBase> pinkConcrete();

        @NotNull Feature.Identity<LootBase> pinkConcretePowder();

        @NotNull Feature.Identity<LootBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> pinkPetals();

        @NotNull Feature.Identity<LootBase> pinkShulkerBox();

        @NotNull Feature.Identity<LootBase> pinkStainedGlass();

        @NotNull Feature.Identity<LootBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> pinkTerracotta();

        @NotNull Feature.Identity<LootBase> pinkTulip();

        @NotNull Feature.Identity<LootBase> pinkWool();

        @NotNull Feature.Identity<LootBase> piston();

        @NotNull Feature.Identity<LootBase> pitcherCrop();

        @NotNull Feature.Identity<LootBase> pitcherPlant();

        @NotNull Feature.Identity<LootBase> playerHead();

        @NotNull Feature.Identity<LootBase> podzol();

        @NotNull Feature.Identity<LootBase> pointedDripstone();

        @NotNull Feature.Identity<LootBase> polishedAndesite();

        @NotNull Feature.Identity<LootBase> polishedAndesiteSlab();

        @NotNull Feature.Identity<LootBase> polishedAndesiteStairs();

        @NotNull Feature.Identity<LootBase> polishedBasalt();

        @NotNull Feature.Identity<LootBase> polishedBlackstone();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickSlab();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickStairs();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneBrickWall();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneBricks();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneButton();

        @NotNull Feature.Identity<LootBase> polishedBlackstonePressurePlate();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneSlab();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneStairs();

        @NotNull Feature.Identity<LootBase> polishedBlackstoneWall();

        @NotNull Feature.Identity<LootBase> polishedDeepslate();

        @NotNull Feature.Identity<LootBase> polishedDeepslateSlab();

        @NotNull Feature.Identity<LootBase> polishedDeepslateStairs();

        @NotNull Feature.Identity<LootBase> polishedDeepslateWall();

        @NotNull Feature.Identity<LootBase> polishedDiorite();

        @NotNull Feature.Identity<LootBase> polishedDioriteSlab();

        @NotNull Feature.Identity<LootBase> polishedDioriteStairs();

        @NotNull Feature.Identity<LootBase> polishedGranite();

        @NotNull Feature.Identity<LootBase> polishedGraniteSlab();

        @NotNull Feature.Identity<LootBase> polishedGraniteStairs();

        @NotNull Feature.Identity<LootBase> polishedTuff();

        @NotNull Feature.Identity<LootBase> polishedTuffSlab();

        @NotNull Feature.Identity<LootBase> polishedTuffStairs();

        @NotNull Feature.Identity<LootBase> polishedTuffWall();

        @NotNull Feature.Identity<LootBase> poppy();

        @NotNull Feature.Identity<LootBase> potatoes();

        @NotNull Feature.Identity<LootBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> pottedAllium();

        @NotNull Feature.Identity<LootBase> pottedAzaleaBush();

        @NotNull Feature.Identity<LootBase> pottedAzureBluet();

        @NotNull Feature.Identity<LootBase> pottedBamboo();

        @NotNull Feature.Identity<LootBase> pottedBirchSapling();

        @NotNull Feature.Identity<LootBase> pottedBlueOrchid();

        @NotNull Feature.Identity<LootBase> pottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> pottedCactus();

        @NotNull Feature.Identity<LootBase> pottedCherrySapling();

        @NotNull Feature.Identity<LootBase> pottedClosedEyeblossom();

        @NotNull Feature.Identity<LootBase> pottedCornflower();

        @NotNull Feature.Identity<LootBase> pottedCrimsonFungus();

        @NotNull Feature.Identity<LootBase> pottedCrimsonRoots();

        @NotNull Feature.Identity<LootBase> pottedDandelion();

        @NotNull Feature.Identity<LootBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> pottedDeadBush();

        @NotNull Feature.Identity<LootBase> pottedFern();

        @NotNull Feature.Identity<LootBase> pottedFloweringAzaleaBush();

        @NotNull Feature.Identity<LootBase> pottedJungleSapling();

        @NotNull Feature.Identity<LootBase> pottedLilyOfTheValley();

        @NotNull Feature.Identity<LootBase> pottedMangrovePropagule();

        @NotNull Feature.Identity<LootBase> pottedOakSapling();

        @NotNull Feature.Identity<LootBase> pottedOpenEyeblossom();

        @NotNull Feature.Identity<LootBase> pottedOrangeTulip();

        @NotNull Feature.Identity<LootBase> pottedOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> pottedPaleOakSapling();

        @NotNull Feature.Identity<LootBase> pottedPinkTulip();

        @NotNull Feature.Identity<LootBase> pottedPoppy();

        @NotNull Feature.Identity<LootBase> pottedRedMushroom();

        @NotNull Feature.Identity<LootBase> pottedRedTulip();

        @NotNull Feature.Identity<LootBase> pottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> pottedTorchflower();

        @NotNull Feature.Identity<LootBase> pottedWarpedFungus();

        @NotNull Feature.Identity<LootBase> pottedWarpedRoots();

        @NotNull Feature.Identity<LootBase> pottedWhiteTulip();

        @NotNull Feature.Identity<LootBase> pottedWitherRose();

        @NotNull Feature.Identity<LootBase> powderSnow();

        @NotNull Feature.Identity<LootBase> powderSnowCauldron();

        @NotNull Feature.Identity<LootBase> poweredRail();

        @NotNull Feature.Identity<LootBase> prismarine();

        @NotNull Feature.Identity<LootBase> prismarineBrickSlab();

        @NotNull Feature.Identity<LootBase> prismarineBrickStairs();

        @NotNull Feature.Identity<LootBase> prismarineBricks();

        @NotNull Feature.Identity<LootBase> prismarineSlab();

        @NotNull Feature.Identity<LootBase> prismarineStairs();

        @NotNull Feature.Identity<LootBase> prismarineWall();

        @NotNull Feature.Identity<LootBase> pumpkin();

        @NotNull Feature.Identity<LootBase> pumpkinStem();

        @NotNull Feature.Identity<LootBase> purpleBanner();

        @NotNull Feature.Identity<LootBase> purpleBed();

        @NotNull Feature.Identity<LootBase> purpleCandle();

        @NotNull Feature.Identity<LootBase> purpleCandleCake();

        @NotNull Feature.Identity<LootBase> purpleCarpet();

        @NotNull Feature.Identity<LootBase> purpleConcrete();

        @NotNull Feature.Identity<LootBase> purpleConcretePowder();

        @NotNull Feature.Identity<LootBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> purpleShulkerBox();

        @NotNull Feature.Identity<LootBase> purpleStainedGlass();

        @NotNull Feature.Identity<LootBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> purpleTerracotta();

        @NotNull Feature.Identity<LootBase> purpleWool();

        @NotNull Feature.Identity<LootBase> purpurBlock();

        @NotNull Feature.Identity<LootBase> purpurPillar();

        @NotNull Feature.Identity<LootBase> purpurSlab();

        @NotNull Feature.Identity<LootBase> purpurStairs();

        @NotNull Feature.Identity<LootBase> quartzBlock();

        @NotNull Feature.Identity<LootBase> quartzBricks();

        @NotNull Feature.Identity<LootBase> quartzPillar();

        @NotNull Feature.Identity<LootBase> quartzSlab();

        @NotNull Feature.Identity<LootBase> quartzStairs();

        @NotNull Feature.Identity<LootBase> rail();

        @NotNull Feature.Identity<LootBase> rawCopperBlock();

        @NotNull Feature.Identity<LootBase> rawGoldBlock();

        @NotNull Feature.Identity<LootBase> rawIronBlock();

        @NotNull Feature.Identity<LootBase> redBanner();

        @NotNull Feature.Identity<LootBase> redBed();

        @NotNull Feature.Identity<LootBase> redCandle();

        @NotNull Feature.Identity<LootBase> redCandleCake();

        @NotNull Feature.Identity<LootBase> redCarpet();

        @NotNull Feature.Identity<LootBase> redConcrete();

        @NotNull Feature.Identity<LootBase> redConcretePowder();

        @NotNull Feature.Identity<LootBase> redGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> redMushroom();

        @NotNull Feature.Identity<LootBase> redMushroomBlock();

        @NotNull Feature.Identity<LootBase> redNetherBrickSlab();

        @NotNull Feature.Identity<LootBase> redNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> redNetherBrickWall();

        @NotNull Feature.Identity<LootBase> redNetherBricks();

        @NotNull Feature.Identity<LootBase> redSand();

        @NotNull Feature.Identity<LootBase> redSandstone();

        @NotNull Feature.Identity<LootBase> redSandstoneSlab();

        @NotNull Feature.Identity<LootBase> redSandstoneStairs();

        @NotNull Feature.Identity<LootBase> redSandstoneWall();

        @NotNull Feature.Identity<LootBase> redShulkerBox();

        @NotNull Feature.Identity<LootBase> redStainedGlass();

        @NotNull Feature.Identity<LootBase> redStainedGlassPane();

        @NotNull Feature.Identity<LootBase> redTerracotta();

        @NotNull Feature.Identity<LootBase> redTulip();

        @NotNull Feature.Identity<LootBase> redWool();

        @NotNull Feature.Identity<LootBase> redstoneBlock();

        @NotNull Feature.Identity<LootBase> redstoneLamp();

        @NotNull Feature.Identity<LootBase> redstoneOre();

        @NotNull Feature.Identity<LootBase> redstoneTorch();

        @NotNull Feature.Identity<LootBase> redstoneWire();

        @NotNull Feature.Identity<LootBase> reinforcedDeepslate();

        @NotNull Feature.Identity<LootBase> repeater();

        @NotNull Feature.Identity<LootBase> resinBlock();

        @NotNull Feature.Identity<LootBase> resinBrickSlab();

        @NotNull Feature.Identity<LootBase> resinBrickStairs();

        @NotNull Feature.Identity<LootBase> resinBrickWall();

        @NotNull Feature.Identity<LootBase> resinBricks();

        @NotNull Feature.Identity<LootBase> resinClump();

        @NotNull Feature.Identity<LootBase> respawnAnchor();

        @NotNull Feature.Identity<LootBase> rootedDirt();

        @NotNull Feature.Identity<LootBase> roseBush();

        @NotNull Feature.Identity<LootBase> sand();

        @NotNull Feature.Identity<LootBase> sandstone();

        @NotNull Feature.Identity<LootBase> sandstoneSlab();

        @NotNull Feature.Identity<LootBase> sandstoneStairs();

        @NotNull Feature.Identity<LootBase> sandstoneWall();

        @NotNull Feature.Identity<LootBase> scaffolding();

        @NotNull Feature.Identity<LootBase> sculk();

        @NotNull Feature.Identity<LootBase> sculkCatalyst();

        @NotNull Feature.Identity<LootBase> sculkSensor();

        @NotNull Feature.Identity<LootBase> sculkShrieker();

        @NotNull Feature.Identity<LootBase> sculkVein();

        @NotNull Feature.Identity<LootBase> seaLantern();

        @NotNull Feature.Identity<LootBase> seaPickle();

        @NotNull Feature.Identity<LootBase> seagrass();

        @NotNull Feature.Identity<LootBase> shortDryGrass();

        @NotNull Feature.Identity<LootBase> shortGrass();

        @NotNull Feature.Identity<LootBase> shroomlight();

        @NotNull Feature.Identity<LootBase> shulkerBox();

        @NotNull Feature.Identity<LootBase> skeletonSkull();

        @NotNull Feature.Identity<LootBase> slimeBlock();

        @NotNull Feature.Identity<LootBase> smallAmethystBud();

        @NotNull Feature.Identity<LootBase> smallDripleaf();

        @NotNull Feature.Identity<LootBase> smithingTable();

        @NotNull Feature.Identity<LootBase> smoker();

        @NotNull Feature.Identity<LootBase> smoothBasalt();

        @NotNull Feature.Identity<LootBase> smoothQuartz();

        @NotNull Feature.Identity<LootBase> smoothQuartzSlab();

        @NotNull Feature.Identity<LootBase> smoothQuartzStairs();

        @NotNull Feature.Identity<LootBase> smoothRedSandstone();

        @NotNull Feature.Identity<LootBase> smoothRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> smoothRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> smoothSandstone();

        @NotNull Feature.Identity<LootBase> smoothSandstoneSlab();

        @NotNull Feature.Identity<LootBase> smoothSandstoneStairs();

        @NotNull Feature.Identity<LootBase> smoothStone();

        @NotNull Feature.Identity<LootBase> smoothStoneSlab();

        @NotNull Feature.Identity<LootBase> snifferEgg();

        @NotNull Feature.Identity<LootBase> snow();

        @NotNull Feature.Identity<LootBase> snowBlock();

        @NotNull Feature.Identity<LootBase> soulCampfire();

        @NotNull Feature.Identity<LootBase> soulFire();

        @NotNull Feature.Identity<LootBase> soulLantern();

        @NotNull Feature.Identity<LootBase> soulSand();

        @NotNull Feature.Identity<LootBase> soulSoil();

        @NotNull Feature.Identity<LootBase> soulTorch();

        @NotNull Feature.Identity<LootBase> spawner();

        @NotNull Feature.Identity<LootBase> sponge();

        @NotNull Feature.Identity<LootBase> sporeBlossom();

        @NotNull Feature.Identity<LootBase> spruceButton();

        @NotNull Feature.Identity<LootBase> spruceDoor();

        @NotNull Feature.Identity<LootBase> spruceFence();

        @NotNull Feature.Identity<LootBase> spruceFenceGate();

        @NotNull Feature.Identity<LootBase> spruceHangingSign();

        @NotNull Feature.Identity<LootBase> spruceLeaves();

        @NotNull Feature.Identity<LootBase> spruceLog();

        @NotNull Feature.Identity<LootBase> sprucePlanks();

        @NotNull Feature.Identity<LootBase> sprucePressurePlate();

        @NotNull Feature.Identity<LootBase> spruceSapling();

        @NotNull Feature.Identity<LootBase> spruceShelf();

        @NotNull Feature.Identity<LootBase> spruceSign();

        @NotNull Feature.Identity<LootBase> spruceSlab();

        @NotNull Feature.Identity<LootBase> spruceStairs();

        @NotNull Feature.Identity<LootBase> spruceTrapdoor();

        @NotNull Feature.Identity<LootBase> spruceWood();

        @NotNull Feature.Identity<LootBase> stickyPiston();

        @NotNull Feature.Identity<LootBase> stone();

        @NotNull Feature.Identity<LootBase> stoneBrickSlab();

        @NotNull Feature.Identity<LootBase> stoneBrickStairs();

        @NotNull Feature.Identity<LootBase> stoneBrickWall();

        @NotNull Feature.Identity<LootBase> stoneBricks();

        @NotNull Feature.Identity<LootBase> stoneButton();

        @NotNull Feature.Identity<LootBase> stonePressurePlate();

        @NotNull Feature.Identity<LootBase> stoneSlab();

        @NotNull Feature.Identity<LootBase> stoneStairs();

        @NotNull Feature.Identity<LootBase> stonecutter();

        @NotNull Feature.Identity<LootBase> strippedAcaciaLog();

        @NotNull Feature.Identity<LootBase> strippedAcaciaWood();

        @NotNull Feature.Identity<LootBase> strippedBambooBlock();

        @NotNull Feature.Identity<LootBase> strippedBirchLog();

        @NotNull Feature.Identity<LootBase> strippedBirchWood();

        @NotNull Feature.Identity<LootBase> strippedCherryLog();

        @NotNull Feature.Identity<LootBase> strippedCherryWood();

        @NotNull Feature.Identity<LootBase> strippedCrimsonHyphae();

        @NotNull Feature.Identity<LootBase> strippedCrimsonStem();

        @NotNull Feature.Identity<LootBase> strippedDarkOakLog();

        @NotNull Feature.Identity<LootBase> strippedDarkOakWood();

        @NotNull Feature.Identity<LootBase> strippedJungleLog();

        @NotNull Feature.Identity<LootBase> strippedJungleWood();

        @NotNull Feature.Identity<LootBase> strippedMangroveLog();

        @NotNull Feature.Identity<LootBase> strippedMangroveWood();

        @NotNull Feature.Identity<LootBase> strippedOakLog();

        @NotNull Feature.Identity<LootBase> strippedOakWood();

        @NotNull Feature.Identity<LootBase> strippedPaleOakLog();

        @NotNull Feature.Identity<LootBase> strippedPaleOakWood();

        @NotNull Feature.Identity<LootBase> strippedSpruceLog();

        @NotNull Feature.Identity<LootBase> strippedSpruceWood();

        @NotNull Feature.Identity<LootBase> strippedWarpedHyphae();

        @NotNull Feature.Identity<LootBase> strippedWarpedStem();

        @NotNull Feature.Identity<LootBase> sugarCane();

        @NotNull Feature.Identity<LootBase> sunflower();

        @NotNull Feature.Identity<LootBase> suspiciousGravel();

        @NotNull Feature.Identity<LootBase> suspiciousSand();

        @NotNull Feature.Identity<LootBase> sweetBerryBush();

        @NotNull Feature.Identity<LootBase> tallDryGrass();

        @NotNull Feature.Identity<LootBase> tallGrass();

        @NotNull Feature.Identity<LootBase> tallSeagrass();

        @NotNull Feature.Identity<LootBase> target();

        @NotNull Feature.Identity<LootBase> terracotta();

        @NotNull Feature.Identity<LootBase> tintedGlass();

        @NotNull Feature.Identity<LootBase> tnt();

        @NotNull Feature.Identity<LootBase> torch();

        @NotNull Feature.Identity<LootBase> torchflower();

        @NotNull Feature.Identity<LootBase> torchflowerCrop();

        @NotNull Feature.Identity<LootBase> trappedChest();

        @NotNull Feature.Identity<LootBase> trialSpawner();

        @NotNull Feature.Identity<LootBase> tripwire();

        @NotNull Feature.Identity<LootBase> tripwireHook();

        @NotNull Feature.Identity<LootBase> tubeCoral();

        @NotNull Feature.Identity<LootBase> tubeCoralBlock();

        @NotNull Feature.Identity<LootBase> tubeCoralFan();

        @NotNull Feature.Identity<LootBase> tuff();

        @NotNull Feature.Identity<LootBase> tuffBrickSlab();

        @NotNull Feature.Identity<LootBase> tuffBrickStairs();

        @NotNull Feature.Identity<LootBase> tuffBrickWall();

        @NotNull Feature.Identity<LootBase> tuffBricks();

        @NotNull Feature.Identity<LootBase> tuffSlab();

        @NotNull Feature.Identity<LootBase> tuffStairs();

        @NotNull Feature.Identity<LootBase> tuffWall();

        @NotNull Feature.Identity<LootBase> turtleEgg();

        @NotNull Feature.Identity<LootBase> twistingVines();

        @NotNull Feature.Identity<LootBase> twistingVinesPlant();

        @NotNull Feature.Identity<LootBase> vault();

        @NotNull Feature.Identity<LootBase> verdantFroglight();

        @NotNull Feature.Identity<LootBase> vine();

        @NotNull Feature.Identity<LootBase> warpedButton();

        @NotNull Feature.Identity<LootBase> warpedDoor();

        @NotNull Feature.Identity<LootBase> warpedFence();

        @NotNull Feature.Identity<LootBase> warpedFenceGate();

        @NotNull Feature.Identity<LootBase> warpedFungus();

        @NotNull Feature.Identity<LootBase> warpedHangingSign();

        @NotNull Feature.Identity<LootBase> warpedHyphae();

        @NotNull Feature.Identity<LootBase> warpedNylium();

        @NotNull Feature.Identity<LootBase> warpedPlanks();

        @NotNull Feature.Identity<LootBase> warpedPressurePlate();

        @NotNull Feature.Identity<LootBase> warpedRoots();

        @NotNull Feature.Identity<LootBase> warpedShelf();

        @NotNull Feature.Identity<LootBase> warpedSign();

        @NotNull Feature.Identity<LootBase> warpedSlab();

        @NotNull Feature.Identity<LootBase> warpedStairs();

        @NotNull Feature.Identity<LootBase> warpedStem();

        @NotNull Feature.Identity<LootBase> warpedTrapdoor();

        @NotNull Feature.Identity<LootBase> warpedWartBlock();

        @NotNull Feature.Identity<LootBase> waterCauldron();

        @NotNull Feature.Identity<LootBase> waxedChiseledCopper();

        @NotNull Feature.Identity<LootBase> waxedCopperBars();

        @NotNull Feature.Identity<LootBase> waxedCopperBlock();

        @NotNull Feature.Identity<LootBase> waxedCopperBulb();

        @NotNull Feature.Identity<LootBase> waxedCopperChain();

        @NotNull Feature.Identity<LootBase> waxedCopperChest();

        @NotNull Feature.Identity<LootBase> waxedCopperDoor();

        @NotNull Feature.Identity<LootBase> waxedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> waxedCopperGrate();

        @NotNull Feature.Identity<LootBase> waxedCopperLantern();

        @NotNull Feature.Identity<LootBase> waxedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> waxedCutCopper();

        @NotNull Feature.Identity<LootBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> waxedExposedChiseledCopper();

        @NotNull Feature.Identity<LootBase> waxedExposedCopper();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperBars();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperBulb();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperChain();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperChest();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperDoor();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperGrate();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperLantern();

        @NotNull Feature.Identity<LootBase> waxedExposedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<LootBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> waxedExposedLightningRod();

        @NotNull Feature.Identity<LootBase> waxedLightningRod();

        @NotNull Feature.Identity<LootBase> waxedOxidizedChiseledCopper();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperBars();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperBulb();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperChain();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperChest();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperDoor();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperGrate();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperLantern();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> waxedOxidizedLightningRod();

        @NotNull Feature.Identity<LootBase> waxedWeatheredChiseledCopper();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperBars();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperBulb();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperChain();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperChest();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperDoor();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperGrate();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperLantern();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<LootBase> waxedWeatheredLightningRod();

        @NotNull Feature.Identity<LootBase> weatheredChiseledCopper();

        @NotNull Feature.Identity<LootBase> weatheredCopper();

        @NotNull Feature.Identity<LootBase> weatheredCopperBars();

        @NotNull Feature.Identity<LootBase> weatheredCopperBulb();

        @NotNull Feature.Identity<LootBase> weatheredCopperChain();

        @NotNull Feature.Identity<LootBase> weatheredCopperChest();

        @NotNull Feature.Identity<LootBase> weatheredCopperDoor();

        @NotNull Feature.Identity<LootBase> weatheredCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> weatheredCopperGrate();

        @NotNull Feature.Identity<LootBase> weatheredCopperLantern();

        @NotNull Feature.Identity<LootBase> weatheredCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> weatheredCutCopper();

        @NotNull Feature.Identity<LootBase> weatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> weatheredCutCopperStairs();

        @NotNull Feature.Identity<LootBase> weatheredLightningRod();

        @NotNull Feature.Identity<LootBase> weepingVines();

        @NotNull Feature.Identity<LootBase> weepingVinesPlant();

        @NotNull Feature.Identity<LootBase> wetSponge();

        @NotNull Feature.Identity<LootBase> wheat();

        @NotNull Feature.Identity<LootBase> whiteBanner();

        @NotNull Feature.Identity<LootBase> whiteBed();

        @NotNull Feature.Identity<LootBase> whiteCandle();

        @NotNull Feature.Identity<LootBase> whiteCandleCake();

        @NotNull Feature.Identity<LootBase> whiteCarpet();

        @NotNull Feature.Identity<LootBase> whiteConcrete();

        @NotNull Feature.Identity<LootBase> whiteConcretePowder();

        @NotNull Feature.Identity<LootBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> whiteShulkerBox();

        @NotNull Feature.Identity<LootBase> whiteStainedGlass();

        @NotNull Feature.Identity<LootBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> whiteTerracotta();

        @NotNull Feature.Identity<LootBase> whiteTulip();

        @NotNull Feature.Identity<LootBase> whiteWool();

        @NotNull Feature.Identity<LootBase> wildflowers();

        @NotNull Feature.Identity<LootBase> witherRose();

        @NotNull Feature.Identity<LootBase> witherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> yellowBanner();

        @NotNull Feature.Identity<LootBase> yellowBed();

        @NotNull Feature.Identity<LootBase> yellowCandle();

        @NotNull Feature.Identity<LootBase> yellowCandleCake();

        @NotNull Feature.Identity<LootBase> yellowCarpet();

        @NotNull Feature.Identity<LootBase> yellowConcrete();

        @NotNull Feature.Identity<LootBase> yellowConcretePowder();

        @NotNull Feature.Identity<LootBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> yellowShulkerBox();

        @NotNull Feature.Identity<LootBase> yellowStainedGlass();

        @NotNull Feature.Identity<LootBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> yellowTerracotta();

        @NotNull Feature.Identity<LootBase> yellowWool();

        @NotNull Feature.Identity<LootBase> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface LootsBrush {

        @NotNull Feature.Identity<LootBase> armadillo();

    }

    @ApiStatus.NonExtendable
    interface LootsCarve {

        @NotNull Feature.Identity<LootBase> pumpkin();

    }

    @ApiStatus.NonExtendable
    interface LootsChargedCreeper {

        @NotNull Feature.Identity<LootBase> creeper();

        @NotNull Feature.Identity<LootBase> piglin();

        @NotNull Feature.Identity<LootBase> root();

        @NotNull Feature.Identity<LootBase> skeleton();

        @NotNull Feature.Identity<LootBase> witherSkeleton();

        @NotNull Feature.Identity<LootBase> zombie();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1216Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> copperGolem();

        @NotNull Feature.Identity<LootBase> mannequin();

    }

    @ApiStatus.NonExtendable
    interface LootsGameplay extends Minecraft1212Platform.LootsGameplay {

        @NotNull Feature.Identity<LootBase> turtleGrow();

    }

    @ApiStatus.NonExtendable
    interface LootsHarvest {

        @NotNull Feature.Identity<LootBase> beehive();

        @NotNull Feature.Identity<LootBase> caveVine();

        @NotNull Feature.Identity<LootBase> sweetBerryBush();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1216Platform.Commands {

        @NotNull Feature.Identity<CommandBase> fetchprofile();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock {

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterLevel();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeClouds();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEntityAlpha();

        @Nullable Resource<Shader> rendertypeEntityDecal();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeText();

        @Nullable Resource<Shader> rendertypeTextBackground();

        @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough();

        @Nullable Resource<Shader> rendertypeTextIntensity();

        @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough();

        @Nullable Resource<Shader> rendertypeTextSeeThrough();

        @Nullable Resource<Shader> rendertypeTranslucentMovingBlock();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> rendertypeWorldBorder();

        @Nullable Resource<Shader> screenquad();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock {

        @Nullable Resource<Image> acaciaDoorBottom();

        @Nullable Resource<Image> acaciaDoorTop();

        @Nullable Resource<Image> acaciaLeaves();

        @Nullable Resource<Image> acaciaLog();

        @Nullable Resource<Image> acaciaLogTop();

        @Nullable Resource<Image> acaciaPlanks();

        @Nullable Resource<Image> acaciaSapling();

        @Nullable Resource<Image> acaciaShelf();

        @Nullable Resource<Image> acaciaTrapdoor();

        @Nullable Resource<Image> activatorRail();

        @Nullable Resource<Image> activatorRailOn();

        @Nullable Resource<Image> allium();

        @Nullable Resource<Image> amethystBlock();

        @Nullable Resource<Image> amethystCluster();

        @Nullable Resource<Image> ancientDebrisSide();

        @Nullable Resource<Image> ancientDebrisTop();

        @Nullable Resource<Image> andesite();

        @Nullable Resource<Image> anvil();

        @Nullable Resource<Image> anvilTop();

        @Nullable Resource<Image> attachedMelonStem();

        @Nullable Resource<Image> attachedPumpkinStem();

        @Nullable Resource<Image> azaleaLeaves();

        @Nullable Resource<Image> azaleaPlant();

        @Nullable Resource<Image> azaleaSide();

        @Nullable Resource<Image> azaleaTop();

        @Nullable Resource<Image> azureBluet();

        @Nullable Resource<Image> bambooBlock();

        @Nullable Resource<Image> bambooBlockTop();

        @Nullable Resource<Image> bambooDoorBottom();

        @Nullable Resource<Image> bambooDoorTop();

        @Nullable Resource<Image> bambooFence();

        @Nullable Resource<Image> bambooFenceGate();

        @Nullable Resource<Image> bambooFenceGateParticle();

        @Nullable Resource<Image> bambooFenceParticle();

        @Nullable Resource<Image> bambooLargeLeaves();

        @Nullable Resource<Image> bambooMosaic();

        @Nullable Resource<Image> bambooPlanks();

        @Nullable Resource<Image> bambooShelf();

        @Nullable Resource<Image> bambooSingleleaf();

        @Nullable Resource<Image> bambooSmallLeaves();

        @Nullable Resource<Image> bambooStage0();

        @Nullable Resource<Image> bambooStalk();

        @Nullable Resource<Image> bambooTrapdoor();

        @Nullable Resource<Image> barrelBottom();

        @Nullable Resource<Image> barrelSide();

        @Nullable Resource<Image> barrelTop();

        @Nullable Resource<Image> barrelTopOpen();

        @Nullable Resource<Image> basaltSide();

        @Nullable Resource<Image> basaltTop();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> beeNestBottom();

        @Nullable Resource<Image> beeNestFront();

        @Nullable Resource<Image> beeNestFrontHoney();

        @Nullable Resource<Image> beeNestSide();

        @Nullable Resource<Image> beeNestTop();

        @Nullable Resource<Image> beehiveEnd();

        @Nullable Resource<Image> beehiveFront();

        @Nullable Resource<Image> beehiveFrontHoney();

        @Nullable Resource<Image> beehiveSide();

        @Nullable Resource<Image> beetrootsStage0();

        @Nullable Resource<Image> beetrootsStage1();

        @Nullable Resource<Image> beetrootsStage2();

        @Nullable Resource<Image> beetrootsStage3();

        @Nullable Resource<Image> bellBottom();

        @Nullable Resource<Image> bellSide();

        @Nullable Resource<Image> bellTop();

        @Nullable Resource<Image> bigDripleafSide();

        @Nullable Resource<Image> bigDripleafStem();

        @Nullable Resource<Image> bigDripleafTip();

        @Nullable Resource<Image> bigDripleafTop();

        @Nullable Resource<Image> birchDoorBottom();

        @Nullable Resource<Image> birchDoorTop();

        @Nullable Resource<Image> birchLeaves();

        @Nullable Resource<Image> birchLog();

        @Nullable Resource<Image> birchLogTop();

        @Nullable Resource<Image> birchPlanks();

        @Nullable Resource<Image> birchSapling();

        @Nullable Resource<Image> birchShelf();

        @Nullable Resource<Image> birchTrapdoor();

        @Nullable Resource<Image> blackCandle();

        @Nullable Resource<Image> blackCandleLit();

        @Nullable Resource<Image> blackConcrete();

        @Nullable Resource<Image> blackConcretePowder();

        @Nullable Resource<Image> blackGlazedTerracotta();

        @Nullable Resource<Image> blackShulkerBox();

        @Nullable Resource<Image> blackStainedGlass();

        @Nullable Resource<Image> blackStainedGlassPaneTop();

        @Nullable Resource<Image> blackTerracotta();

        @Nullable Resource<Image> blackWool();

        @Nullable Resource<Image> blackstone();

        @Nullable Resource<Image> blackstoneTop();

        @Nullable Resource<Image> blastFurnaceFront();

        @Nullable Resource<Image> blastFurnaceFrontOn();

        @Nullable Resource<Image> blastFurnaceSide();

        @Nullable Resource<Image> blastFurnaceTop();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueCandleLit();

        @Nullable Resource<Image> blueConcrete();

        @Nullable Resource<Image> blueConcretePowder();

        @Nullable Resource<Image> blueGlazedTerracotta();

        @Nullable Resource<Image> blueIce();

        @Nullable Resource<Image> blueOrchid();

        @Nullable Resource<Image> blueShulkerBox();

        @Nullable Resource<Image> blueStainedGlass();

        @Nullable Resource<Image> blueStainedGlassPaneTop();

        @Nullable Resource<Image> blueTerracotta();

        @Nullable Resource<Image> blueWool();

        @Nullable Resource<Image> boneBlockSide();

        @Nullable Resource<Image> boneBlockTop();

        @Nullable Resource<Image> bookshelf();

        @Nullable Resource<Image> brainCoral();

        @Nullable Resource<Image> brainCoralBlock();

        @Nullable Resource<Image> brainCoralFan();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brewingStandBase();

        @Nullable Resource<Image> bricks();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownCandleLit();

        @Nullable Resource<Image> brownConcrete();

        @Nullable Resource<Image> brownConcretePowder();

        @Nullable Resource<Image> brownGlazedTerracotta();

        @Nullable Resource<Image> brownMushroom();

        @Nullable Resource<Image> brownMushroomBlock();

        @Nullable Resource<Image> brownShulkerBox();

        @Nullable Resource<Image> brownStainedGlass();

        @Nullable Resource<Image> brownStainedGlassPaneTop();

        @Nullable Resource<Image> brownTerracotta();

        @Nullable Resource<Image> brownWool();

        @Nullable Resource<Image> bubbleCoral();

        @Nullable Resource<Image> bubbleCoralBlock();

        @Nullable Resource<Image> bubbleCoralFan();

        @Nullable Resource<Image> buddingAmethyst();

        @Nullable Resource<Image> bush();

        @Nullable Resource<Image> cactusBottom();

        @Nullable Resource<Image> cactusFlower();

        @Nullable Resource<Image> cactusSide();

        @Nullable Resource<Image> cactusTop();

        @Nullable Resource<Image> cakeBottom();

        @Nullable Resource<Image> cakeInner();

        @Nullable Resource<Image> cakeSide();

        @Nullable Resource<Image> cakeTop();

        @Nullable Resource<Image> calcite();

        @Nullable Resource<Image> calibratedSculkSensorAmethyst();

        @Nullable Resource<Image> calibratedSculkSensorInputSide();

        @Nullable Resource<Image> calibratedSculkSensorTop();

        @Nullable Resource<Image> campfireFire();

        @Nullable Resource<Image> campfireLog();

        @Nullable Resource<Image> campfireLogLit();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> candleLit();

        @Nullable Resource<Image> carrotsStage0();

        @Nullable Resource<Image> carrotsStage1();

        @Nullable Resource<Image> carrotsStage2();

        @Nullable Resource<Image> carrotsStage3();

        @Nullable Resource<Image> cartographyTableSide1();

        @Nullable Resource<Image> cartographyTableSide2();

        @Nullable Resource<Image> cartographyTableSide3();

        @Nullable Resource<Image> cartographyTableTop();

        @Nullable Resource<Image> carvedPumpkin();

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> caveVines();

        @Nullable Resource<Image> caveVinesLit();

        @Nullable Resource<Image> caveVinesPlant();

        @Nullable Resource<Image> caveVinesPlantLit();

        @Nullable Resource<Image> chainCommandBlockBack();

        @Nullable Resource<Image> chainCommandBlockConditional();

        @Nullable Resource<Image> chainCommandBlockFront();

        @Nullable Resource<Image> chainCommandBlockSide();

        @Nullable Resource<Image> cherryDoorBottom();

        @Nullable Resource<Image> cherryDoorTop();

        @Nullable Resource<Image> cherryLeaves();

        @Nullable Resource<Image> cherryLog();

        @Nullable Resource<Image> cherryLogTop();

        @Nullable Resource<Image> cherryPlanks();

        @Nullable Resource<Image> cherrySapling();

        @Nullable Resource<Image> cherryShelf();

        @Nullable Resource<Image> cherryTrapdoor();

        @Nullable Resource<Image> chippedAnvilTop();

        @Nullable Resource<Image> chiseledBookshelfEmpty();

        @Nullable Resource<Image> chiseledBookshelfOccupied();

        @Nullable Resource<Image> chiseledBookshelfSide();

        @Nullable Resource<Image> chiseledBookshelfTop();

        @Nullable Resource<Image> chiseledCopper();

        @Nullable Resource<Image> chiseledDeepslate();

        @Nullable Resource<Image> chiseledNetherBricks();

        @Nullable Resource<Image> chiseledPolishedBlackstone();

        @Nullable Resource<Image> chiseledQuartzBlock();

        @Nullable Resource<Image> chiseledQuartzBlockTop();

        @Nullable Resource<Image> chiseledRedSandstone();

        @Nullable Resource<Image> chiseledResinBricks();

        @Nullable Resource<Image> chiseledSandstone();

        @Nullable Resource<Image> chiseledStoneBricks();

        @Nullable Resource<Image> chiseledTuff();

        @Nullable Resource<Image> chiseledTuffBricks();

        @Nullable Resource<Image> chiseledTuffBricksTop();

        @Nullable Resource<Image> chiseledTuffTop();

        @Nullable Resource<Image> chorusFlower();

        @Nullable Resource<Image> chorusFlowerDead();

        @Nullable Resource<Image> chorusPlant();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> closedEyeblossom();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

        @Nullable Resource<Image> cobbledDeepslate();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobweb();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlockBack();

        @Nullable Resource<Image> commandBlockConditional();

        @Nullable Resource<Image> commandBlockFront();

        @Nullable Resource<Image> commandBlockSide();

        @Nullable Resource<Image> comparator();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> composterBottom();

        @Nullable Resource<Image> composterCompost();

        @Nullable Resource<Image> composterReady();

        @Nullable Resource<Image> composterSide();

        @Nullable Resource<Image> composterTop();

        @Nullable Resource<Image> conduit();

        @Nullable Resource<Image> copperBars();

        @Nullable Resource<Image> copperBlock();

        @Nullable Resource<Image> copperBulb();

        @Nullable Resource<Image> copperBulbLit();

        @Nullable Resource<Image> copperBulbLitPowered();

        @Nullable Resource<Image> copperBulbPowered();

        @Nullable Resource<Image> copperChain();

        @Nullable Resource<Image> copperDoorBottom();

        @Nullable Resource<Image> copperDoorTop();

        @Nullable Resource<Image> copperGrate();

        @Nullable Resource<Image> copperLantern();

        @Nullable Resource<Image> copperOre();

        @Nullable Resource<Image> copperTorch();

        @Nullable Resource<Image> copperTrapdoor();

        @Nullable Resource<Image> cornflower();

        @Nullable Resource<Image> crackedDeepslateBricks();

        @Nullable Resource<Image> crackedDeepslateTiles();

        @Nullable Resource<Image> crackedNetherBricks();

        @Nullable Resource<Image> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Image> crackedStoneBricks();

        @Nullable Resource<Image> crafterBottom();

        @Nullable Resource<Image> crafterEast();

        @Nullable Resource<Image> crafterEastCrafting();

        @Nullable Resource<Image> crafterEastTriggered();

        @Nullable Resource<Image> crafterNorth();

        @Nullable Resource<Image> crafterNorthCrafting();

        @Nullable Resource<Image> crafterSouth();

        @Nullable Resource<Image> crafterSouthTriggered();

        @Nullable Resource<Image> crafterTop();

        @Nullable Resource<Image> crafterTopCrafting();

        @Nullable Resource<Image> crafterTopTriggered();

        @Nullable Resource<Image> crafterWest();

        @Nullable Resource<Image> crafterWestCrafting();

        @Nullable Resource<Image> crafterWestTriggered();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> creakingHeart();

        @Nullable Resource<Image> creakingHeartAwake();

        @Nullable Resource<Image> creakingHeartDormant();

        @Nullable Resource<Image> creakingHeartTop();

        @Nullable Resource<Image> creakingHeartTopAwake();

        @Nullable Resource<Image> creakingHeartTopDormant();

        @Nullable Resource<Image> crimsonDoorBottom();

        @Nullable Resource<Image> crimsonDoorTop();

        @Nullable Resource<Image> crimsonFungus();

        @Nullable Resource<Image> crimsonNylium();

        @Nullable Resource<Image> crimsonNyliumSide();

        @Nullable Resource<Image> crimsonPlanks();

        @Nullable Resource<Image> crimsonRoots();

        @Nullable Resource<Image> crimsonRootsPot();

        @Nullable Resource<Image> crimsonShelf();

        @Nullable Resource<Image> crimsonStem();

        @Nullable Resource<Image> crimsonStemTop();

        @Nullable Resource<Image> crimsonTrapdoor();

        @Nullable Resource<Image> cryingObsidian();

        @Nullable Resource<Image> cutCopper();

        @Nullable Resource<Image> cutRedSandstone();

        @Nullable Resource<Image> cutSandstone();

        @Nullable Resource<Image> cyanCandle();

        @Nullable Resource<Image> cyanCandleLit();

        @Nullable Resource<Image> cyanConcrete();

        @Nullable Resource<Image> cyanConcretePowder();

        @Nullable Resource<Image> cyanGlazedTerracotta();

        @Nullable Resource<Image> cyanShulkerBox();

        @Nullable Resource<Image> cyanStainedGlass();

        @Nullable Resource<Image> cyanStainedGlassPaneTop();

        @Nullable Resource<Image> cyanTerracotta();

        @Nullable Resource<Image> cyanWool();

        @Nullable Resource<Image> damagedAnvilTop();

        @Nullable Resource<Image> dandelion();

        @Nullable Resource<Image> darkOakDoorBottom();

        @Nullable Resource<Image> darkOakDoorTop();

        @Nullable Resource<Image> darkOakLeaves();

        @Nullable Resource<Image> darkOakLog();

        @Nullable Resource<Image> darkOakLogTop();

        @Nullable Resource<Image> darkOakPlanks();

        @Nullable Resource<Image> darkOakSapling();

        @Nullable Resource<Image> darkOakShelf();

        @Nullable Resource<Image> darkOakTrapdoor();

        @Nullable Resource<Image> darkPrismarine();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadBrainCoral();

        @Nullable Resource<Image> deadBrainCoralBlock();

        @Nullable Resource<Image> deadBrainCoralFan();

        @Nullable Resource<Image> deadBubbleCoral();

        @Nullable Resource<Image> deadBubbleCoralBlock();

        @Nullable Resource<Image> deadBubbleCoralFan();

        @Nullable Resource<Image> deadBush();

        @Nullable Resource<Image> deadFireCoral();

        @Nullable Resource<Image> deadFireCoralBlock();

        @Nullable Resource<Image> deadFireCoralFan();

        @Nullable Resource<Image> deadHornCoral();

        @Nullable Resource<Image> deadHornCoralBlock();

        @Nullable Resource<Image> deadHornCoralFan();

        @Nullable Resource<Image> deadTubeCoral();

        @Nullable Resource<Image> deadTubeCoralBlock();

        @Nullable Resource<Image> deadTubeCoralFan();

        @Nullable Resource<Image> debug();

        @Nullable Resource<Image> debug2();

        @Nullable Resource<Image> deepslate();

        @Nullable Resource<Image> deepslateBricks();

        @Nullable Resource<Image> deepslateCoalOre();

        @Nullable Resource<Image> deepslateCopperOre();

        @Nullable Resource<Image> deepslateDiamondOre();

        @Nullable Resource<Image> deepslateEmeraldOre();

        @Nullable Resource<Image> deepslateGoldOre();

        @Nullable Resource<Image> deepslateIronOre();

        @Nullable Resource<Image> deepslateLapisOre();

        @Nullable Resource<Image> deepslateRedstoneOre();

        @Nullable Resource<Image> deepslateTiles();

        @Nullable Resource<Image> deepslateTop();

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

        @Nullable Resource<Image> detectorRail();

        @Nullable Resource<Image> detectorRailOn();

        @Nullable Resource<Image> diamondBlock();

        @Nullable Resource<Image> diamondOre();

        @Nullable Resource<Image> diorite();

        @Nullable Resource<Image> dirt();

        @Nullable Resource<Image> dirtPathSide();

        @Nullable Resource<Image> dirtPathTop();

        @Nullable Resource<Image> dispenserFront();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> dragonEgg();

        @Nullable Resource<Image> driedGhastHydration0Bottom();

        @Nullable Resource<Image> driedGhastHydration0East();

        @Nullable Resource<Image> driedGhastHydration0North();

        @Nullable Resource<Image> driedGhastHydration0South();

        @Nullable Resource<Image> driedGhastHydration0Tentacles();

        @Nullable Resource<Image> driedGhastHydration0Top();

        @Nullable Resource<Image> driedGhastHydration0West();

        @Nullable Resource<Image> driedGhastHydration1Bottom();

        @Nullable Resource<Image> driedGhastHydration1East();

        @Nullable Resource<Image> driedGhastHydration1North();

        @Nullable Resource<Image> driedGhastHydration1South();

        @Nullable Resource<Image> driedGhastHydration1Tentacles();

        @Nullable Resource<Image> driedGhastHydration1Top();

        @Nullable Resource<Image> driedGhastHydration1West();

        @Nullable Resource<Image> driedGhastHydration2Bottom();

        @Nullable Resource<Image> driedGhastHydration2East();

        @Nullable Resource<Image> driedGhastHydration2North();

        @Nullable Resource<Image> driedGhastHydration2South();

        @Nullable Resource<Image> driedGhastHydration2Tentacles();

        @Nullable Resource<Image> driedGhastHydration2Top();

        @Nullable Resource<Image> driedGhastHydration2West();

        @Nullable Resource<Image> driedGhastHydration3Bottom();

        @Nullable Resource<Image> driedGhastHydration3East();

        @Nullable Resource<Image> driedGhastHydration3North();

        @Nullable Resource<Image> driedGhastHydration3South();

        @Nullable Resource<Image> driedGhastHydration3Tentacles();

        @Nullable Resource<Image> driedGhastHydration3Top();

        @Nullable Resource<Image> driedGhastHydration3West();

        @Nullable Resource<Image> driedKelpBottom();

        @Nullable Resource<Image> driedKelpSide();

        @Nullable Resource<Image> driedKelpTop();

        @Nullable Resource<Image> dripstoneBlock();

        @Nullable Resource<Image> dropperFront();

        @Nullable Resource<Image> dropperFrontVertical();

        @Nullable Resource<Image> emeraldBlock();

        @Nullable Resource<Image> emeraldOre();

        @Nullable Resource<Image> enchantingTableBottom();

        @Nullable Resource<Image> enchantingTableSide();

        @Nullable Resource<Image> enchantingTableTop();

        @Nullable Resource<Image> endPortalFrameEye();

        @Nullable Resource<Image> endPortalFrameSide();

        @Nullable Resource<Image> endPortalFrameTop();

        @Nullable Resource<Image> endRod();

        @Nullable Resource<Image> endStone();

        @Nullable Resource<Image> endStoneBricks();

        @Nullable Resource<Image> exposedChiseledCopper();

        @Nullable Resource<Image> exposedCopper();

        @Nullable Resource<Image> exposedCopperBars();

        @Nullable Resource<Image> exposedCopperBulb();

        @Nullable Resource<Image> exposedCopperBulbLit();

        @Nullable Resource<Image> exposedCopperBulbLitPowered();

        @Nullable Resource<Image> exposedCopperBulbPowered();

        @Nullable Resource<Image> exposedCopperChain();

        @Nullable Resource<Image> exposedCopperDoorBottom();

        @Nullable Resource<Image> exposedCopperDoorTop();

        @Nullable Resource<Image> exposedCopperGrate();

        @Nullable Resource<Image> exposedCopperLantern();

        @Nullable Resource<Image> exposedCopperTrapdoor();

        @Nullable Resource<Image> exposedCutCopper();

        @Nullable Resource<Image> exposedLightningRod();

        @Nullable Resource<Image> farmland();

        @Nullable Resource<Image> farmlandMoist();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fire0();

        @Nullable Resource<Image> fire1();

        @Nullable Resource<Image> fireCoral();

        @Nullable Resource<Image> fireCoralBlock();

        @Nullable Resource<Image> fireCoralFan();

        @Nullable Resource<Image> fireflyBush();

        @Nullable Resource<Image> fireflyBushEmissive();

        @Nullable Resource<Image> fletchingTableFront();

        @Nullable Resource<Image> fletchingTableSide();

        @Nullable Resource<Image> fletchingTableTop();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> floweringAzaleaLeaves();

        @Nullable Resource<Image> floweringAzaleaSide();

        @Nullable Resource<Image> floweringAzaleaTop();

        @Nullable Resource<Image> frogspawn();

        @Nullable Resource<Image> frostedIce0();

        @Nullable Resource<Image> frostedIce1();

        @Nullable Resource<Image> frostedIce2();

        @Nullable Resource<Image> frostedIce3();

        @Nullable Resource<Image> furnaceFront();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> gildedBlackstone();

        @Nullable Resource<Image> glass();

        @Nullable Resource<Image> glassPaneTop();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowLichen();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> granite();

        @Nullable Resource<Image> grassBlockSide();

        @Nullable Resource<Image> grassBlockSideOverlay();

        @Nullable Resource<Image> grassBlockSnow();

        @Nullable Resource<Image> grassBlockTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> grayCandle();

        @Nullable Resource<Image> grayCandleLit();

        @Nullable Resource<Image> grayConcrete();

        @Nullable Resource<Image> grayConcretePowder();

        @Nullable Resource<Image> grayGlazedTerracotta();

        @Nullable Resource<Image> grayShulkerBox();

        @Nullable Resource<Image> grayStainedGlass();

        @Nullable Resource<Image> grayStainedGlassPaneTop();

        @Nullable Resource<Image> grayTerracotta();

        @Nullable Resource<Image> grayWool();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenCandleLit();

        @Nullable Resource<Image> greenConcrete();

        @Nullable Resource<Image> greenConcretePowder();

        @Nullable Resource<Image> greenGlazedTerracotta();

        @Nullable Resource<Image> greenShulkerBox();

        @Nullable Resource<Image> greenStainedGlass();

        @Nullable Resource<Image> greenStainedGlassPaneTop();

        @Nullable Resource<Image> greenTerracotta();

        @Nullable Resource<Image> greenWool();

        @Nullable Resource<Image> grindstonePivot();

        @Nullable Resource<Image> grindstoneRound();

        @Nullable Resource<Image> grindstoneSide();

        @Nullable Resource<Image> hangingRoots();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> heavyCore();

        @Nullable Resource<Image> honeyBlockBottom();

        @Nullable Resource<Image> honeyBlockSide();

        @Nullable Resource<Image> honeyBlockTop();

        @Nullable Resource<Image> honeycombBlock();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> hornCoral();

        @Nullable Resource<Image> hornCoralBlock();

        @Nullable Resource<Image> hornCoralFan();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironChain();

        @Nullable Resource<Image> ironDoorBottom();

        @Nullable Resource<Image> ironDoorTop();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> ironTrapdoor();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jackOLantern();

        @Nullable Resource<Image> jigsawBottom();

        @Nullable Resource<Image> jigsawLock();

        @Nullable Resource<Image> jigsawSide();

        @Nullable Resource<Image> jigsawTop();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> jungleDoorBottom();

        @Nullable Resource<Image> jungleDoorTop();

        @Nullable Resource<Image> jungleLeaves();

        @Nullable Resource<Image> jungleLog();

        @Nullable Resource<Image> jungleLogTop();

        @Nullable Resource<Image> junglePlanks();

        @Nullable Resource<Image> jungleSapling();

        @Nullable Resource<Image> jungleShelf();

        @Nullable Resource<Image> jungleTrapdoor();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> kelpPlant();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lantern();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> largeAmethystBud();

        @Nullable Resource<Image> largeFernBottom();

        @Nullable Resource<Image> largeFernTop();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> leafLitter();

        @Nullable Resource<Image> lecternBase();

        @Nullable Resource<Image> lecternFront();

        @Nullable Resource<Image> lecternSides();

        @Nullable Resource<Image> lecternTop();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> lightBlueCandle();

        @Nullable Resource<Image> lightBlueCandleLit();

        @Nullable Resource<Image> lightBlueConcrete();

        @Nullable Resource<Image> lightBlueConcretePowder();

        @Nullable Resource<Image> lightBlueGlazedTerracotta();

        @Nullable Resource<Image> lightBlueShulkerBox();

        @Nullable Resource<Image> lightBlueStainedGlass();

        @Nullable Resource<Image> lightBlueStainedGlassPaneTop();

        @Nullable Resource<Image> lightBlueTerracotta();

        @Nullable Resource<Image> lightBlueWool();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayCandleLit();

        @Nullable Resource<Image> lightGrayConcrete();

        @Nullable Resource<Image> lightGrayConcretePowder();

        @Nullable Resource<Image> lightGrayGlazedTerracotta();

        @Nullable Resource<Image> lightGrayShulkerBox();

        @Nullable Resource<Image> lightGrayStainedGlass();

        @Nullable Resource<Image> lightGrayStainedGlassPaneTop();

        @Nullable Resource<Image> lightGrayTerracotta();

        @Nullable Resource<Image> lightGrayWool();

        @Nullable Resource<Image> lightningRod();

        @Nullable Resource<Image> lightningRodOn();

        @Nullable Resource<Image> lilacBottom();

        @Nullable Resource<Image> lilacTop();

        @Nullable Resource<Image> lilyOfTheValley();

        @Nullable Resource<Image> lilyPad();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeCandleLit();

        @Nullable Resource<Image> limeConcrete();

        @Nullable Resource<Image> limeConcretePowder();

        @Nullable Resource<Image> limeGlazedTerracotta();

        @Nullable Resource<Image> limeShulkerBox();

        @Nullable Resource<Image> limeStainedGlass();

        @Nullable Resource<Image> limeStainedGlassPaneTop();

        @Nullable Resource<Image> limeTerracotta();

        @Nullable Resource<Image> limeWool();

        @Nullable Resource<Image> lodestoneSide();

        @Nullable Resource<Image> lodestoneTop();

        @Nullable Resource<Image> loomBottom();

        @Nullable Resource<Image> loomFront();

        @Nullable Resource<Image> loomSide();

        @Nullable Resource<Image> loomTop();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaCandleLit();

        @Nullable Resource<Image> magentaConcrete();

        @Nullable Resource<Image> magentaConcretePowder();

        @Nullable Resource<Image> magentaGlazedTerracotta();

        @Nullable Resource<Image> magentaShulkerBox();

        @Nullable Resource<Image> magentaStainedGlass();

        @Nullable Resource<Image> magentaStainedGlassPaneTop();

        @Nullable Resource<Image> magentaTerracotta();

        @Nullable Resource<Image> magentaWool();

        @Nullable Resource<Image> magma();

        @Nullable Resource<Image> mangroveDoorBottom();

        @Nullable Resource<Image> mangroveDoorTop();

        @Nullable Resource<Image> mangroveLeaves();

        @Nullable Resource<Image> mangroveLog();

        @Nullable Resource<Image> mangroveLogTop();

        @Nullable Resource<Image> mangrovePlanks();

        @Nullable Resource<Image> mangrovePropagule();

        @Nullable Resource<Image> mangrovePropaguleHanging();

        @Nullable Resource<Image> mangroveRootsSide();

        @Nullable Resource<Image> mangroveRootsTop();

        @Nullable Resource<Image> mangroveShelf();

        @Nullable Resource<Image> mangroveTrapdoor();

        @Nullable Resource<Image> mediumAmethystBud();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStem();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mossBlock();

        @Nullable Resource<Image> mossyCobblestone();

        @Nullable Resource<Image> mossyStoneBricks();

        @Nullable Resource<Image> mud();

        @Nullable Resource<Image> mudBricks();

        @Nullable Resource<Image> muddyMangroveRootsSide();

        @Nullable Resource<Image> muddyMangroveRootsTop();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomStem();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBricks();

        @Nullable Resource<Image> netherGoldOre();

        @Nullable Resource<Image> netherPortal();

        @Nullable Resource<Image> netherQuartzOre();

        @Nullable Resource<Image> netherSprouts();

        @Nullable Resource<Image> netherWartBlock();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netheriteBlock();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteBlock();

        @Nullable Resource<Image> oakDoorBottom();

        @Nullable Resource<Image> oakDoorTop();

        @Nullable Resource<Image> oakLeaves();

        @Nullable Resource<Image> oakLog();

        @Nullable Resource<Image> oakLogTop();

        @Nullable Resource<Image> oakPlanks();

        @Nullable Resource<Image> oakSapling();

        @Nullable Resource<Image> oakShelf();

        @Nullable Resource<Image> oakTrapdoor();

        @Nullable Resource<Image> observerBack();

        @Nullable Resource<Image> observerBackOn();

        @Nullable Resource<Image> observerFront();

        @Nullable Resource<Image> observerSide();

        @Nullable Resource<Image> observerTop();

        @Nullable Resource<Image> obsidian();

        @Nullable Resource<Image> ochreFroglightSide();

        @Nullable Resource<Image> ochreFroglightTop();

        @Nullable Resource<Image> openEyeblossom();

        @Nullable Resource<Image> openEyeblossomEmissive();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeCandleLit();

        @Nullable Resource<Image> orangeConcrete();

        @Nullable Resource<Image> orangeConcretePowder();

        @Nullable Resource<Image> orangeGlazedTerracotta();

        @Nullable Resource<Image> orangeShulkerBox();

        @Nullable Resource<Image> orangeStainedGlass();

        @Nullable Resource<Image> orangeStainedGlassPaneTop();

        @Nullable Resource<Image> orangeTerracotta();

        @Nullable Resource<Image> orangeTulip();

        @Nullable Resource<Image> orangeWool();

        @Nullable Resource<Image> oxeyeDaisy();

        @Nullable Resource<Image> oxidizedChiseledCopper();

        @Nullable Resource<Image> oxidizedCopper();

        @Nullable Resource<Image> oxidizedCopperBars();

        @Nullable Resource<Image> oxidizedCopperBulb();

        @Nullable Resource<Image> oxidizedCopperBulbLit();

        @Nullable Resource<Image> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Image> oxidizedCopperBulbPowered();

        @Nullable Resource<Image> oxidizedCopperChain();

        @Nullable Resource<Image> oxidizedCopperDoorBottom();

        @Nullable Resource<Image> oxidizedCopperDoorTop();

        @Nullable Resource<Image> oxidizedCopperGrate();

        @Nullable Resource<Image> oxidizedCopperLantern();

        @Nullable Resource<Image> oxidizedCopperTrapdoor();

        @Nullable Resource<Image> oxidizedCutCopper();

        @Nullable Resource<Image> oxidizedLightningRod();

        @Nullable Resource<Image> packedIce();

        @Nullable Resource<Image> packedMud();

        @Nullable Resource<Image> paleHangingMoss();

        @Nullable Resource<Image> paleHangingMossTip();

        @Nullable Resource<Image> paleMossBlock();

        @Nullable Resource<Image> paleMossCarpet();

        @Nullable Resource<Image> paleMossCarpetSideSmall();

        @Nullable Resource<Image> paleMossCarpetSideTall();

        @Nullable Resource<Image> paleOakDoorBottom();

        @Nullable Resource<Image> paleOakDoorTop();

        @Nullable Resource<Image> paleOakLeaves();

        @Nullable Resource<Image> paleOakLog();

        @Nullable Resource<Image> paleOakLogTop();

        @Nullable Resource<Image> paleOakPlanks();

        @Nullable Resource<Image> paleOakSapling();

        @Nullable Resource<Image> paleOakShelf();

        @Nullable Resource<Image> paleOakTrapdoor();

        @Nullable Resource<Image> pearlescentFroglightSide();

        @Nullable Resource<Image> pearlescentFroglightTop();

        @Nullable Resource<Image> peonyBottom();

        @Nullable Resource<Image> peonyTop();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkCandleLit();

        @Nullable Resource<Image> pinkConcrete();

        @Nullable Resource<Image> pinkConcretePowder();

        @Nullable Resource<Image> pinkGlazedTerracotta();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pinkPetalsStem();

        @Nullable Resource<Image> pinkShulkerBox();

        @Nullable Resource<Image> pinkStainedGlass();

        @Nullable Resource<Image> pinkStainedGlassPaneTop();

        @Nullable Resource<Image> pinkTerracotta();

        @Nullable Resource<Image> pinkTulip();

        @Nullable Resource<Image> pinkWool();

        @Nullable Resource<Image> pistonBottom();

        @Nullable Resource<Image> pistonInner();

        @Nullable Resource<Image> pistonSide();

        @Nullable Resource<Image> pistonTop();

        @Nullable Resource<Image> pistonTopSticky();

        @Nullable Resource<Image> pitcherCropBottom();

        @Nullable Resource<Image> pitcherCropBottomStage1();

        @Nullable Resource<Image> pitcherCropBottomStage2();

        @Nullable Resource<Image> pitcherCropBottomStage3();

        @Nullable Resource<Image> pitcherCropBottomStage4();

        @Nullable Resource<Image> pitcherCropSide();

        @Nullable Resource<Image> pitcherCropTop();

        @Nullable Resource<Image> pitcherCropTopStage3();

        @Nullable Resource<Image> pitcherCropTopStage4();

        @Nullable Resource<Image> podzolSide();

        @Nullable Resource<Image> podzolTop();

        @Nullable Resource<Image> pointedDripstoneDownBase();

        @Nullable Resource<Image> pointedDripstoneDownFrustum();

        @Nullable Resource<Image> pointedDripstoneDownMiddle();

        @Nullable Resource<Image> pointedDripstoneDownTip();

        @Nullable Resource<Image> pointedDripstoneDownTipMerge();

        @Nullable Resource<Image> pointedDripstoneUpBase();

        @Nullable Resource<Image> pointedDripstoneUpFrustum();

        @Nullable Resource<Image> pointedDripstoneUpMiddle();

        @Nullable Resource<Image> pointedDripstoneUpTip();

        @Nullable Resource<Image> pointedDripstoneUpTipMerge();

        @Nullable Resource<Image> polishedAndesite();

        @Nullable Resource<Image> polishedBasaltSide();

        @Nullable Resource<Image> polishedBasaltTop();

        @Nullable Resource<Image> polishedBlackstone();

        @Nullable Resource<Image> polishedBlackstoneBricks();

        @Nullable Resource<Image> polishedDeepslate();

        @Nullable Resource<Image> polishedDiorite();

        @Nullable Resource<Image> polishedGranite();

        @Nullable Resource<Image> polishedTuff();

        @Nullable Resource<Image> poppy();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> pottedAzaleaBushPlant();

        @Nullable Resource<Image> pottedAzaleaBushSide();

        @Nullable Resource<Image> pottedAzaleaBushTop();

        @Nullable Resource<Image> pottedFloweringAzaleaBushPlant();

        @Nullable Resource<Image> pottedFloweringAzaleaBushSide();

        @Nullable Resource<Image> pottedFloweringAzaleaBushTop();

        @Nullable Resource<Image> powderSnow();

        @Nullable Resource<Image> poweredRail();

        @Nullable Resource<Image> poweredRailOn();

        @Nullable Resource<Image> prismarine();

        @Nullable Resource<Image> prismarineBricks();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStem();

        @Nullable Resource<Image> pumpkinTop();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleCandleLit();

        @Nullable Resource<Image> purpleConcrete();

        @Nullable Resource<Image> purpleConcretePowder();

        @Nullable Resource<Image> purpleGlazedTerracotta();

        @Nullable Resource<Image> purpleShulkerBox();

        @Nullable Resource<Image> purpleStainedGlass();

        @Nullable Resource<Image> purpleStainedGlassPaneTop();

        @Nullable Resource<Image> purpleTerracotta();

        @Nullable Resource<Image> purpleWool();

        @Nullable Resource<Image> purpurBlock();

        @Nullable Resource<Image> purpurPillar();

        @Nullable Resource<Image> purpurPillarTop();

        @Nullable Resource<Image> quartzBlockBottom();

        @Nullable Resource<Image> quartzBlockSide();

        @Nullable Resource<Image> quartzBlockTop();

        @Nullable Resource<Image> quartzBricks();

        @Nullable Resource<Image> quartzPillar();

        @Nullable Resource<Image> quartzPillarTop();

        @Nullable Resource<Image> rail();

        @Nullable Resource<Image> railCorner();

        @Nullable Resource<Image> rawCopperBlock();

        @Nullable Resource<Image> rawGoldBlock();

        @Nullable Resource<Image> rawIronBlock();

        @Nullable Resource<Image> redCandle();

        @Nullable Resource<Image> redCandleLit();

        @Nullable Resource<Image> redConcrete();

        @Nullable Resource<Image> redConcretePowder();

        @Nullable Resource<Image> redGlazedTerracotta();

        @Nullable Resource<Image> redMushroom();

        @Nullable Resource<Image> redMushroomBlock();

        @Nullable Resource<Image> redNetherBricks();

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> redSandstone();

        @Nullable Resource<Image> redSandstoneBottom();

        @Nullable Resource<Image> redSandstoneTop();

        @Nullable Resource<Image> redShulkerBox();

        @Nullable Resource<Image> redStainedGlass();

        @Nullable Resource<Image> redStainedGlassPaneTop();

        @Nullable Resource<Image> redTerracotta();

        @Nullable Resource<Image> redTulip();

        @Nullable Resource<Image> redWool();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustDot();

        @Nullable Resource<Image> redstoneDustLine0();

        @Nullable Resource<Image> redstoneDustLine1();

        @Nullable Resource<Image> redstoneDustOverlay();

        @Nullable Resource<Image> redstoneLamp();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorch();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> reinforcedDeepslateBottom();

        @Nullable Resource<Image> reinforcedDeepslateSide();

        @Nullable Resource<Image> reinforcedDeepslateTop();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> repeatingCommandBlockBack();

        @Nullable Resource<Image> repeatingCommandBlockConditional();

        @Nullable Resource<Image> repeatingCommandBlockFront();

        @Nullable Resource<Image> repeatingCommandBlockSide();

        @Nullable Resource<Image> resinBlock();

        @Nullable Resource<Image> resinBricks();

        @Nullable Resource<Image> resinClump();

        @Nullable Resource<Image> respawnAnchorBottom();

        @Nullable Resource<Image> respawnAnchorSide0();

        @Nullable Resource<Image> respawnAnchorSide1();

        @Nullable Resource<Image> respawnAnchorSide2();

        @Nullable Resource<Image> respawnAnchorSide3();

        @Nullable Resource<Image> respawnAnchorSide4();

        @Nullable Resource<Image> respawnAnchorTop();

        @Nullable Resource<Image> respawnAnchorTopOff();

        @Nullable Resource<Image> rootedDirt();

        @Nullable Resource<Image> roseBushBottom();

        @Nullable Resource<Image> roseBushTop();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstone();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> scaffoldingBottom();

        @Nullable Resource<Image> scaffoldingSide();

        @Nullable Resource<Image> scaffoldingTop();

        @Nullable Resource<Image> sculk();

        @Nullable Resource<Image> sculkCatalystBottom();

        @Nullable Resource<Image> sculkCatalystSide();

        @Nullable Resource<Image> sculkCatalystSideBloom();

        @Nullable Resource<Image> sculkCatalystTop();

        @Nullable Resource<Image> sculkCatalystTopBloom();

        @Nullable Resource<Image> sculkSensorBottom();

        @Nullable Resource<Image> sculkSensorSide();

        @Nullable Resource<Image> sculkSensorTendrilActive();

        @Nullable Resource<Image> sculkSensorTendrilInactive();

        @Nullable Resource<Image> sculkSensorTop();

        @Nullable Resource<Image> sculkShriekerBottom();

        @Nullable Resource<Image> sculkShriekerCanSummonInnerTop();

        @Nullable Resource<Image> sculkShriekerInnerTop();

        @Nullable Resource<Image> sculkShriekerSide();

        @Nullable Resource<Image> sculkShriekerTop();

        @Nullable Resource<Image> sculkVein();

        @Nullable Resource<Image> seaLantern();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> shortDryGrass();

        @Nullable Resource<Image> shortGrass();

        @Nullable Resource<Image> shroomlight();

        @Nullable Resource<Image> shulkerBox();

        @Nullable Resource<Image> slimeBlock();

        @Nullable Resource<Image> smallAmethystBud();

        @Nullable Resource<Image> smallDripleafSide();

        @Nullable Resource<Image> smallDripleafStemBottom();

        @Nullable Resource<Image> smallDripleafStemTop();

        @Nullable Resource<Image> smallDripleafTop();

        @Nullable Resource<Image> smithingTableBottom();

        @Nullable Resource<Image> smithingTableFront();

        @Nullable Resource<Image> smithingTableSide();

        @Nullable Resource<Image> smithingTableTop();

        @Nullable Resource<Image> smokerBottom();

        @Nullable Resource<Image> smokerFront();

        @Nullable Resource<Image> smokerFrontOn();

        @Nullable Resource<Image> smokerSide();

        @Nullable Resource<Image> smokerTop();

        @Nullable Resource<Image> smoothBasalt();

        @Nullable Resource<Image> smoothStone();

        @Nullable Resource<Image> smoothStoneSlabSide();

        @Nullable Resource<Image> snifferEggNotCrackedBottom();

        @Nullable Resource<Image> snifferEggNotCrackedEast();

        @Nullable Resource<Image> snifferEggNotCrackedNorth();

        @Nullable Resource<Image> snifferEggNotCrackedSouth();

        @Nullable Resource<Image> snifferEggNotCrackedTop();

        @Nullable Resource<Image> snifferEggNotCrackedWest();

        @Nullable Resource<Image> snifferEggSlightlyCrackedBottom();

        @Nullable Resource<Image> snifferEggSlightlyCrackedEast();

        @Nullable Resource<Image> snifferEggSlightlyCrackedNorth();

        @Nullable Resource<Image> snifferEggSlightlyCrackedSouth();

        @Nullable Resource<Image> snifferEggSlightlyCrackedTop();

        @Nullable Resource<Image> snifferEggSlightlyCrackedWest();

        @Nullable Resource<Image> snifferEggVeryCrackedBottom();

        @Nullable Resource<Image> snifferEggVeryCrackedEast();

        @Nullable Resource<Image> snifferEggVeryCrackedNorth();

        @Nullable Resource<Image> snifferEggVeryCrackedSouth();

        @Nullable Resource<Image> snifferEggVeryCrackedTop();

        @Nullable Resource<Image> snifferEggVeryCrackedWest();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulCampfireFire();

        @Nullable Resource<Image> soulCampfireLogLit();

        @Nullable Resource<Image> soulFire0();

        @Nullable Resource<Image> soulFire1();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> soulSoil();

        @Nullable Resource<Image> soulTorch();

        @Nullable Resource<Image> spawner();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> sporeBlossom();

        @Nullable Resource<Image> sporeBlossomBase();

        @Nullable Resource<Image> spruceDoorBottom();

        @Nullable Resource<Image> spruceDoorTop();

        @Nullable Resource<Image> spruceLeaves();

        @Nullable Resource<Image> spruceLog();

        @Nullable Resource<Image> spruceLogTop();

        @Nullable Resource<Image> sprucePlanks();

        @Nullable Resource<Image> spruceSapling();

        @Nullable Resource<Image> spruceShelf();

        @Nullable Resource<Image> spruceTrapdoor();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneBricks();

        @Nullable Resource<Image> stonecutterBottom();

        @Nullable Resource<Image> stonecutterSaw();

        @Nullable Resource<Image> stonecutterSide();

        @Nullable Resource<Image> stonecutterTop();

        @Nullable Resource<Image> strippedAcaciaLog();

        @Nullable Resource<Image> strippedAcaciaLogTop();

        @Nullable Resource<Image> strippedBambooBlock();

        @Nullable Resource<Image> strippedBambooBlockTop();

        @Nullable Resource<Image> strippedBirchLog();

        @Nullable Resource<Image> strippedBirchLogTop();

        @Nullable Resource<Image> strippedCherryLog();

        @Nullable Resource<Image> strippedCherryLogTop();

        @Nullable Resource<Image> strippedCrimsonStem();

        @Nullable Resource<Image> strippedCrimsonStemTop();

        @Nullable Resource<Image> strippedDarkOakLog();

        @Nullable Resource<Image> strippedDarkOakLogTop();

        @Nullable Resource<Image> strippedJungleLog();

        @Nullable Resource<Image> strippedJungleLogTop();

        @Nullable Resource<Image> strippedMangroveLog();

        @Nullable Resource<Image> strippedMangroveLogTop();

        @Nullable Resource<Image> strippedOakLog();

        @Nullable Resource<Image> strippedOakLogTop();

        @Nullable Resource<Image> strippedPaleOakLog();

        @Nullable Resource<Image> strippedPaleOakLogTop();

        @Nullable Resource<Image> strippedSpruceLog();

        @Nullable Resource<Image> strippedSpruceLogTop();

        @Nullable Resource<Image> strippedWarpedStem();

        @Nullable Resource<Image> strippedWarpedStemTop();

        @Nullable Resource<Image> structureBlock();

        @Nullable Resource<Image> structureBlockCorner();

        @Nullable Resource<Image> structureBlockData();

        @Nullable Resource<Image> structureBlockLoad();

        @Nullable Resource<Image> structureBlockSave();

        @Nullable Resource<Image> sugarCane();

        @Nullable Resource<Image> sunflowerBack();

        @Nullable Resource<Image> sunflowerBottom();

        @Nullable Resource<Image> sunflowerFront();

        @Nullable Resource<Image> sunflowerTop();

        @Nullable Resource<Image> suspiciousGravel0();

        @Nullable Resource<Image> suspiciousGravel1();

        @Nullable Resource<Image> suspiciousGravel2();

        @Nullable Resource<Image> suspiciousGravel3();

        @Nullable Resource<Image> suspiciousSand0();

        @Nullable Resource<Image> suspiciousSand1();

        @Nullable Resource<Image> suspiciousSand2();

        @Nullable Resource<Image> suspiciousSand3();

        @Nullable Resource<Image> sweetBerryBushStage0();

        @Nullable Resource<Image> sweetBerryBushStage1();

        @Nullable Resource<Image> sweetBerryBushStage2();

        @Nullable Resource<Image> sweetBerryBushStage3();

        @Nullable Resource<Image> tallDryGrass();

        @Nullable Resource<Image> tallGrassBottom();

        @Nullable Resource<Image> tallGrassTop();

        @Nullable Resource<Image> tallSeagrassBottom();

        @Nullable Resource<Image> tallSeagrassTop();

        @Nullable Resource<Image> targetSide();

        @Nullable Resource<Image> targetTop();

        @Nullable Resource<Image> terracotta();

        @Nullable Resource<Image> testBlockAccept();

        @Nullable Resource<Image> testBlockFail();

        @Nullable Resource<Image> testBlockLog();

        @Nullable Resource<Image> testBlockStart();

        @Nullable Resource<Image> testInstanceBlock();

        @Nullable Resource<Image> tintedGlass();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torch();

        @Nullable Resource<Image> torchflower();

        @Nullable Resource<Image> torchflowerCropStage0();

        @Nullable Resource<Image> torchflowerCropStage1();

        @Nullable Resource<Image> trialSpawnerBottom();

        @Nullable Resource<Image> trialSpawnerSideActive();

        @Nullable Resource<Image> trialSpawnerSideActiveOminous();

        @Nullable Resource<Image> trialSpawnerSideInactive();

        @Nullable Resource<Image> trialSpawnerSideInactiveOminous();

        @Nullable Resource<Image> trialSpawnerTopActive();

        @Nullable Resource<Image> trialSpawnerTopActiveOminous();

        @Nullable Resource<Image> trialSpawnerTopEjectingReward();

        @Nullable Resource<Image> trialSpawnerTopEjectingRewardOminous();

        @Nullable Resource<Image> trialSpawnerTopInactive();

        @Nullable Resource<Image> trialSpawnerTopInactiveOminous();

        @Nullable Resource<Image> tripwire();

        @Nullable Resource<Image> tripwireHook();

        @Nullable Resource<Image> tubeCoral();

        @Nullable Resource<Image> tubeCoralBlock();

        @Nullable Resource<Image> tubeCoralFan();

        @Nullable Resource<Image> tuff();

        @Nullable Resource<Image> tuffBricks();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleEggSlightlyCracked();

        @Nullable Resource<Image> turtleEggVeryCracked();

        @Nullable Resource<Image> twistingVines();

        @Nullable Resource<Image> twistingVinesPlant();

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

        @Nullable Resource<Image> verdantFroglightSide();

        @Nullable Resource<Image> verdantFroglightTop();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> warpedDoorBottom();

        @Nullable Resource<Image> warpedDoorTop();

        @Nullable Resource<Image> warpedFungus();

        @Nullable Resource<Image> warpedNylium();

        @Nullable Resource<Image> warpedNyliumSide();

        @Nullable Resource<Image> warpedPlanks();

        @Nullable Resource<Image> warpedRoots();

        @Nullable Resource<Image> warpedRootsPot();

        @Nullable Resource<Image> warpedShelf();

        @Nullable Resource<Image> warpedStem();

        @Nullable Resource<Image> warpedStemTop();

        @Nullable Resource<Image> warpedTrapdoor();

        @Nullable Resource<Image> warpedWartBlock();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterOverlay();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> weatheredChiseledCopper();

        @Nullable Resource<Image> weatheredCopper();

        @Nullable Resource<Image> weatheredCopperBars();

        @Nullable Resource<Image> weatheredCopperBulb();

        @Nullable Resource<Image> weatheredCopperBulbLit();

        @Nullable Resource<Image> weatheredCopperBulbLitPowered();

        @Nullable Resource<Image> weatheredCopperBulbPowered();

        @Nullable Resource<Image> weatheredCopperChain();

        @Nullable Resource<Image> weatheredCopperDoorBottom();

        @Nullable Resource<Image> weatheredCopperDoorTop();

        @Nullable Resource<Image> weatheredCopperGrate();

        @Nullable Resource<Image> weatheredCopperLantern();

        @Nullable Resource<Image> weatheredCopperTrapdoor();

        @Nullable Resource<Image> weatheredCutCopper();

        @Nullable Resource<Image> weatheredLightningRod();

        @Nullable Resource<Image> weepingVines();

        @Nullable Resource<Image> weepingVinesPlant();

        @Nullable Resource<Image> wetSponge();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteCandleLit();

        @Nullable Resource<Image> whiteConcrete();

        @Nullable Resource<Image> whiteConcretePowder();

        @Nullable Resource<Image> whiteGlazedTerracotta();

        @Nullable Resource<Image> whiteShulkerBox();

        @Nullable Resource<Image> whiteStainedGlass();

        @Nullable Resource<Image> whiteStainedGlassPaneTop();

        @Nullable Resource<Image> whiteTerracotta();

        @Nullable Resource<Image> whiteTulip();

        @Nullable Resource<Image> whiteWool();

        @Nullable Resource<Image> wildflowers();

        @Nullable Resource<Image> wildflowersStem();

        @Nullable Resource<Image> witherRose();

        @Nullable Resource<Image> yellowCandle();

        @Nullable Resource<Image> yellowCandleLit();

        @Nullable Resource<Image> yellowConcrete();

        @Nullable Resource<Image> yellowConcretePowder();

        @Nullable Resource<Image> yellowGlazedTerracotta();

        @Nullable Resource<Image> yellowShulkerBox();

        @Nullable Resource<Image> yellowStainedGlass();

        @Nullable Resource<Image> yellowStainedGlassPaneTop();

        @Nullable Resource<Image> yellowTerracotta();

        @Nullable Resource<Image> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1216Platform.ImagesEntity {

        @Nullable Resource<Image> chestCopper();

        @Nullable Resource<Image> chestCopperExposed();

        @Nullable Resource<Image> chestCopperExposedLeft();

        @Nullable Resource<Image> chestCopperExposedRight();

        @Nullable Resource<Image> chestCopperLeft();

        @Nullable Resource<Image> chestCopperOxidized();

        @Nullable Resource<Image> chestCopperOxidizedLeft();

        @Nullable Resource<Image> chestCopperOxidizedRight();

        @Nullable Resource<Image> chestCopperRight();

        @Nullable Resource<Image> chestCopperWeathered();

        @Nullable Resource<Image> chestCopperWeatheredLeft();

        @Nullable Resource<Image> chestCopperWeatheredRight();

        @Nullable Resource<Image> copperGolemCopperGolem();

        @Nullable Resource<Image> copperGolemCopperGolemEyes();

        @Nullable Resource<Image> copperGolemExposedCopperGolem();

        @Nullable Resource<Image> copperGolemExposedCopperGolemEyes();

        @Nullable Resource<Image> copperGolemOxidizedCopperGolem();

        @Nullable Resource<Image> copperGolemOxidizedCopperGolemEyes();

        @Nullable Resource<Image> copperGolemWeatheredCopperGolem();

        @Nullable Resource<Image> copperGolemWeatheredCopperGolemEyes();

        @Nullable Resource<Image> equipmentHorseBodyCopper();

        @Nullable Resource<Image> equipmentHumanoidCopper();

        @Nullable Resource<Image> equipmentHumanoidLeggingsCopper();

    }

    @ApiStatus.NonExtendable
    interface ImagesEnvironment extends Minecraft161Platform.ImagesEnvironment {

        @Nullable Resource<Image> endFlash();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> acaciaChestBoat();

        @Nullable Resource<Image> acaciaDoor();

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> acaciaSign();

        @Nullable Resource<Image> allaySpawnEgg();

        @Nullable Resource<Image> amethystShard();

        @Nullable Resource<Image> anglerPotterySherd();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> archerPotterySherd();

        @Nullable Resource<Image> armadilloScute();

        @Nullable Resource<Image> armadilloSpawnEgg();

        @Nullable Resource<Image> armorStand();

        @Nullable Resource<Image> armsUpPotterySherd();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> axolotlBucket();

        @Nullable Resource<Image> axolotlSpawnEgg();

        @Nullable Resource<Image> bakedPotato();

        @Nullable Resource<Image> bamboo();

        @Nullable Resource<Image> bambooChestRaft();

        @Nullable Resource<Image> bambooDoor();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooRaft();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> batSpawnEgg();

        @Nullable Resource<Image> beeSpawnEgg();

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

        @Nullable Resource<Image> blackBundle();

        @Nullable Resource<Image> blackBundleOpenBack();

        @Nullable Resource<Image> blackBundleOpenFront();

        @Nullable Resource<Image> blackCandle();

        @Nullable Resource<Image> blackDye();

        @Nullable Resource<Image> blackHarness();

        @Nullable Resource<Image> bladePotterySherd();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> blazeSpawnEgg();

        @Nullable Resource<Image> blueBundle();

        @Nullable Resource<Image> blueBundleOpenBack();

        @Nullable Resource<Image> blueBundleOpenFront();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueDye();

        @Nullable Resource<Image> blueEgg();

        @Nullable Resource<Image> blueHarness();

        @Nullable Resource<Image> boggedSpawnEgg();

        @Nullable Resource<Image> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> boneMeal();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> bordureIndentedBannerPattern();

        @Nullable Resource<Image> bow();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> breezeRod();

        @Nullable Resource<Image> breezeSpawnEgg();

        @Nullable Resource<Image> brewerPotterySherd();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brownBundle();

        @Nullable Resource<Image> brownBundleOpenBack();

        @Nullable Resource<Image> brownBundleOpenFront();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownDye();

        @Nullable Resource<Image> brownEgg();

        @Nullable Resource<Image> brownHarness();

        @Nullable Resource<Image> brush();

        @Nullable Resource<Image> bucket();

        @Nullable Resource<Image> bundle();

        @Nullable Resource<Image> bundleOpenBack();

        @Nullable Resource<Image> bundleOpenFront();

        @Nullable Resource<Image> burnPotterySherd();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> camelSpawnEgg();

        @Nullable Resource<Image> campfire();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> catSpawnEgg();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> caveSpiderSpawnEgg();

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

        @Nullable Resource<Image> chickenSpawnEgg();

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

        @Nullable Resource<Image> codSpawnEgg();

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

        @Nullable Resource<Image> copperAxe();

        @Nullable Resource<Image> copperBoots();

        @Nullable Resource<Image> copperChain();

        @Nullable Resource<Image> copperChestplate();

        @Nullable Resource<Image> copperDoor();

        @Nullable Resource<Image> copperGolemSpawnEgg();

        @Nullable Resource<Image> copperHelmet();

        @Nullable Resource<Image> copperHoe();

        @Nullable Resource<Image> copperHorseArmor();

        @Nullable Resource<Image> copperIngot();

        @Nullable Resource<Image> copperLantern();

        @Nullable Resource<Image> copperLeggings();

        @Nullable Resource<Image> copperNugget();

        @Nullable Resource<Image> copperPickaxe();

        @Nullable Resource<Image> copperShovel();

        @Nullable Resource<Image> copperSword();

        @Nullable Resource<Image> cowSpawnEgg();

        @Nullable Resource<Image> creakingSpawnEgg();

        @Nullable Resource<Image> creeperBannerPattern();

        @Nullable Resource<Image> creeperSpawnEgg();

        @Nullable Resource<Image> crimsonDoor();

        @Nullable Resource<Image> crimsonHangingSign();

        @Nullable Resource<Image> crimsonSign();

        @Nullable Resource<Image> crossbowArrow();

        @Nullable Resource<Image> crossbowFirework();

        @Nullable Resource<Image> crossbowPulling0();

        @Nullable Resource<Image> crossbowPulling1();

        @Nullable Resource<Image> crossbowPulling2();

        @Nullable Resource<Image> crossbowStandby();

        @Nullable Resource<Image> cyanBundle();

        @Nullable Resource<Image> cyanBundleOpenBack();

        @Nullable Resource<Image> cyanBundleOpenFront();

        @Nullable Resource<Image> cyanCandle();

        @Nullable Resource<Image> cyanDye();

        @Nullable Resource<Image> cyanHarness();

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

        @Nullable Resource<Image> dolphinSpawnEgg();

        @Nullable Resource<Image> donkeySpawnEgg();

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> driedKelp();

        @Nullable Resource<Image> drownedSpawnEgg();

        @Nullable Resource<Image> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> echoShard();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elderGuardianSpawnEgg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> elytraBroken();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> enchantedBook();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderDragonSpawnEgg();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> endermanSpawnEgg();

        @Nullable Resource<Image> endermiteSpawnEgg();

        @Nullable Resource<Image> evokerSpawnEgg();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> explorerPotterySherd();

        @Nullable Resource<Image> exposedCopperChain();

        @Nullable Resource<Image> exposedCopperDoor();

        @Nullable Resource<Image> exposedCopperLantern();

        @Nullable Resource<Image> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fermentedSpiderEye();

        @Nullable Resource<Image> fieldMasonedBannerPattern();

        @Nullable Resource<Image> filledMap();

        @Nullable Resource<Image> filledMapMarkings();

        @Nullable Resource<Image> fireCharge();

        @Nullable Resource<Image> fireflyBush();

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

        @Nullable Resource<Image> foxSpawnEgg();

        @Nullable Resource<Image> friendPotterySherd();

        @Nullable Resource<Image> frogSpawnEgg();

        @Nullable Resource<Image> furnaceMinecart();

        @Nullable Resource<Image> ghastSpawnEgg();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glassBottle();

        @Nullable Resource<Image> glisteringMelonSlice();

        @Nullable Resource<Image> globeBannerPattern();

        @Nullable Resource<Image> glowBerries();

        @Nullable Resource<Image> glowInkSac();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowSquidSpawnEgg();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goatHorn();

        @Nullable Resource<Image> goatSpawnEgg();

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

        @Nullable Resource<Image> grayBundle();

        @Nullable Resource<Image> grayBundleOpenBack();

        @Nullable Resource<Image> grayBundleOpenFront();

        @Nullable Resource<Image> grayCandle();

        @Nullable Resource<Image> grayDye();

        @Nullable Resource<Image> grayHarness();

        @Nullable Resource<Image> greenBundle();

        @Nullable Resource<Image> greenBundleOpenBack();

        @Nullable Resource<Image> greenBundleOpenFront();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenDye();

        @Nullable Resource<Image> greenHarness();

        @Nullable Resource<Image> guardianSpawnEgg();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> gusterBannerPattern();

        @Nullable Resource<Image> gusterPotterySherd();

        @Nullable Resource<Image> happyGhastSpawnEgg();

        @Nullable Resource<Image> heartOfTheSea();

        @Nullable Resource<Image> heartPotterySherd();

        @Nullable Resource<Image> heartbreakPotterySherd();

        @Nullable Resource<Image> hoglinSpawnEgg();

        @Nullable Resource<Image> honeyBottle();

        @Nullable Resource<Image> honeycomb();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> hopperMinecart();

        @Nullable Resource<Image> horseSpawnEgg();

        @Nullable Resource<Image> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> howlPotterySherd();

        @Nullable Resource<Image> huskSpawnEgg();

        @Nullable Resource<Image> inkSac();

        @Nullable Resource<Image> ironAxe();

        @Nullable Resource<Image> ironBoots();

        @Nullable Resource<Image> ironChain();

        @Nullable Resource<Image> ironChestplate();

        @Nullable Resource<Image> ironDoor();

        @Nullable Resource<Image> ironGolemSpawnEgg();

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

        @Nullable Resource<Image> leafLitter();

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

        @Nullable Resource<Image> lightBlueBundle();

        @Nullable Resource<Image> lightBlueBundleOpenBack();

        @Nullable Resource<Image> lightBlueBundleOpenFront();

        @Nullable Resource<Image> lightBlueCandle();

        @Nullable Resource<Image> lightBlueDye();

        @Nullable Resource<Image> lightBlueHarness();

        @Nullable Resource<Image> lightGrayBundle();

        @Nullable Resource<Image> lightGrayBundleOpenBack();

        @Nullable Resource<Image> lightGrayBundleOpenFront();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayDye();

        @Nullable Resource<Image> lightGrayHarness();

        @Nullable Resource<Image> limeBundle();

        @Nullable Resource<Image> limeBundleOpenBack();

        @Nullable Resource<Image> limeBundleOpenFront();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeDye();

        @Nullable Resource<Image> limeHarness();

        @Nullable Resource<Image> lingeringPotion();

        @Nullable Resource<Image> llamaSpawnEgg();

        @Nullable Resource<Image> mace();

        @Nullable Resource<Image> magentaBundle();

        @Nullable Resource<Image> magentaBundleOpenBack();

        @Nullable Resource<Image> magentaBundleOpenFront();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaDye();

        @Nullable Resource<Image> magentaHarness();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> magmaCubeSpawnEgg();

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

        @Nullable Resource<Image> mooshroomSpawnEgg();

        @Nullable Resource<Image> mournerPotterySherd();

        @Nullable Resource<Image> muleSpawnEgg();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> musicDisc11();

        @Nullable Resource<Image> musicDisc13();

        @Nullable Resource<Image> musicDisc5();

        @Nullable Resource<Image> musicDiscBlocks();

        @Nullable Resource<Image> musicDiscCat();

        @Nullable Resource<Image> musicDiscChirp();

        @Nullable Resource<Image> musicDiscCreator();

        @Nullable Resource<Image> musicDiscCreatorMusicBox();

        @Nullable Resource<Image> musicDiscFar();

        @Nullable Resource<Image> musicDiscLavaChicken();

        @Nullable Resource<Image> musicDiscMall();

        @Nullable Resource<Image> musicDiscMellohi();

        @Nullable Resource<Image> musicDiscOtherside();

        @Nullable Resource<Image> musicDiscPigstep();

        @Nullable Resource<Image> musicDiscPrecipice();

        @Nullable Resource<Image> musicDiscRelic();

        @Nullable Resource<Image> musicDiscStal();

        @Nullable Resource<Image> musicDiscStrad();

        @Nullable Resource<Image> musicDiscTears();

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

        @Nullable Resource<Image> ocelotSpawnEgg();

        @Nullable Resource<Image> ominousBottle();

        @Nullable Resource<Image> ominousTrialKey();

        @Nullable Resource<Image> orangeBundle();

        @Nullable Resource<Image> orangeBundleOpenBack();

        @Nullable Resource<Image> orangeBundleOpenFront();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeDye();

        @Nullable Resource<Image> orangeHarness();

        @Nullable Resource<Image> oxidizedCopperChain();

        @Nullable Resource<Image> oxidizedCopperDoor();

        @Nullable Resource<Image> oxidizedCopperLantern();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paleOakBoat();

        @Nullable Resource<Image> paleOakChestBoat();

        @Nullable Resource<Image> paleOakDoor();

        @Nullable Resource<Image> paleOakHangingSign();

        @Nullable Resource<Image> paleOakSign();

        @Nullable Resource<Image> pandaSpawnEgg();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> parrotSpawnEgg();

        @Nullable Resource<Image> phantomMembrane();

        @Nullable Resource<Image> phantomSpawnEgg();

        @Nullable Resource<Image> pigSpawnEgg();

        @Nullable Resource<Image> piglinBannerPattern();

        @Nullable Resource<Image> piglinBruteSpawnEgg();

        @Nullable Resource<Image> piglinSpawnEgg();

        @Nullable Resource<Image> pillagerSpawnEgg();

        @Nullable Resource<Image> pinkBundle();

        @Nullable Resource<Image> pinkBundleOpenBack();

        @Nullable Resource<Image> pinkBundleOpenFront();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkDye();

        @Nullable Resource<Image> pinkHarness();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pitcherPlant();

        @Nullable Resource<Image> pitcherPod();

        @Nullable Resource<Image> plentyPotterySherd();

        @Nullable Resource<Image> pointedDripstone();

        @Nullable Resource<Image> poisonousPotato();

        @Nullable Resource<Image> polarBearSpawnEgg();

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

        @Nullable Resource<Image> pufferfishSpawnEgg();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> pumpkinSeeds();

        @Nullable Resource<Image> purpleBundle();

        @Nullable Resource<Image> purpleBundleOpenBack();

        @Nullable Resource<Image> purpleBundleOpenFront();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleDye();

        @Nullable Resource<Image> purpleHarness();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbit();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitSpawnEgg();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Image> ravagerSpawnEgg();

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

        @Nullable Resource<Image> redBundle();

        @Nullable Resource<Image> redBundleOpenBack();

        @Nullable Resource<Image> redBundleOpenFront();

        @Nullable Resource<Image> redCandle();

        @Nullable Resource<Image> redDye();

        @Nullable Resource<Image> redHarness();

        @Nullable Resource<Image> redstone();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> resinBrick();

        @Nullable Resource<Image> resinClump();

        @Nullable Resource<Image> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> salmon();

        @Nullable Resource<Image> salmonBucket();

        @Nullable Resource<Image> salmonSpawnEgg();

        @Nullable Resource<Image> scrapePotterySherd();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> sheafPotterySherd();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> sheepSpawnEgg();

        @Nullable Resource<Image> shelterPotterySherd();

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> shulkerSpawnEgg();

        @Nullable Resource<Image> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> silverfishSpawnEgg();

        @Nullable Resource<Image> skeletonHorseSpawnEgg();

        @Nullable Resource<Image> skeletonSpawnEgg();

        @Nullable Resource<Image> skullBannerPattern();

        @Nullable Resource<Image> skullPotterySherd();

        @Nullable Resource<Image> slimeBall();

        @Nullable Resource<Image> slimeSpawnEgg();

        @Nullable Resource<Image> snifferEgg();

        @Nullable Resource<Image> snifferSpawnEgg();

        @Nullable Resource<Image> snortPotterySherd();

        @Nullable Resource<Image> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> snowGolemSpawnEgg();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> soulCampfire();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spiderSpawnEgg();

        @Nullable Resource<Image> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> splashPotion();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> spruceChestBoat();

        @Nullable Resource<Image> spruceDoor();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> spruceSign();

        @Nullable Resource<Image> spyglass();

        @Nullable Resource<Image> spyglassModel();

        @Nullable Resource<Image> squidSpawnEgg();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> straySpawnEgg();

        @Nullable Resource<Image> striderSpawnEgg();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> structureVoid();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> sugarCane();

        @Nullable Resource<Image> suspiciousStew();

        @Nullable Resource<Image> sweetBerries();

        @Nullable Resource<Image> tadpoleBucket();

        @Nullable Resource<Image> tadpoleSpawnEgg();

        @Nullable Resource<Image> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> tntMinecart();

        @Nullable Resource<Image> torchflowerSeeds();

        @Nullable Resource<Image> totemOfUndying();

        @Nullable Resource<Image> traderLlamaSpawnEgg();

        @Nullable Resource<Image> trialKey();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tropicalFish();

        @Nullable Resource<Image> tropicalFishBucket();

        @Nullable Resource<Image> tropicalFishSpawnEgg();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleHelmet();

        @Nullable Resource<Image> turtleScute();

        @Nullable Resource<Image> turtleSpawnEgg();

        @Nullable Resource<Image> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> vexSpawnEgg();

        @Nullable Resource<Image> villagerSpawnEgg();

        @Nullable Resource<Image> vindicatorSpawnEgg();

        @Nullable Resource<Image> wanderingTraderSpawnEgg();

        @Nullable Resource<Image> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wardenSpawnEgg();

        @Nullable Resource<Image> warpedDoor();

        @Nullable Resource<Image> warpedFungusOnAStick();

        @Nullable Resource<Image> warpedHangingSign();

        @Nullable Resource<Image> warpedSign();

        @Nullable Resource<Image> waterBucket();

        @Nullable Resource<Image> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> weatheredCopperChain();

        @Nullable Resource<Image> weatheredCopperDoor();

        @Nullable Resource<Image> weatheredCopperLantern();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> wheatSeeds();

        @Nullable Resource<Image> whiteBundle();

        @Nullable Resource<Image> whiteBundleOpenBack();

        @Nullable Resource<Image> whiteBundleOpenFront();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteDye();

        @Nullable Resource<Image> whiteHarness();

        @Nullable Resource<Image> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wildflowers();

        @Nullable Resource<Image> windCharge();

        @Nullable Resource<Image> witchSpawnEgg();

        @Nullable Resource<Image> witherSkeletonSpawnEgg();

        @Nullable Resource<Image> witherSpawnEgg();

        @Nullable Resource<Image> wolfArmor();

        @Nullable Resource<Image> wolfArmorOverlay();

        @Nullable Resource<Image> wolfSpawnEgg();

        @Nullable Resource<Image> woodenAxe();

        @Nullable Resource<Image> woodenHoe();

        @Nullable Resource<Image> woodenPickaxe();

        @Nullable Resource<Image> woodenShovel();

        @Nullable Resource<Image> woodenSword();

        @Nullable Resource<Image> writableBook();

        @Nullable Resource<Image> writtenBook();

        @Nullable Resource<Image> yellowBundle();

        @Nullable Resource<Image> yellowBundleOpenBack();

        @Nullable Resource<Image> yellowBundleOpenFront();

        @Nullable Resource<Image> yellowCandle();

        @Nullable Resource<Image> yellowDye();

        @Nullable Resource<Image> yellowHarness();

        @Nullable Resource<Image> zoglinSpawnEgg();

        @Nullable Resource<Image> zombieHorseSpawnEgg();

        @Nullable Resource<Image> zombieSpawnEgg();

        @Nullable Resource<Image> zombieVillagerSpawnEgg();

        @Nullable Resource<Image> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc {

        @Nullable Resource<Image> creditsVignette();

        @Nullable Resource<Image> enchantedGlintArmor();

        @Nullable Resource<Image> enchantedGlintItem();

        @Nullable Resource<Image> forcefield();

        @Nullable Resource<Image> nausea();

        @Nullable Resource<Image> powderSnowOutline();

        @Nullable Resource<Image> pumpkinblur();

        @Nullable Resource<Image> shadow();

        @Nullable Resource<Image> spyglassScope();

        @Nullable Resource<Image> underwater();

        @Nullable Resource<Image> unknownPack();

        @Nullable Resource<Image> unknownServer();

        @Nullable Resource<Image> vignette();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle extends Minecraft1215Platform.ImagesParticle {

        @Nullable Resource<Image> copperFireFlame();

    }

    @ApiStatus.NonExtendable
    interface ImagesTrims extends Minecraft1214Platform.ImagesTrims {

        @Nullable Resource<Image> colorPalettesCopperDarker();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaButtonInventory();

        @Nullable Resource<Model> acaciaButtonPressed();

        @Nullable Resource<Model> acaciaDoorBottomLeft();

        @Nullable Resource<Model> acaciaDoorBottomLeftOpen();

        @Nullable Resource<Model> acaciaDoorBottomRight();

        @Nullable Resource<Model> acaciaDoorBottomRightOpen();

        @Nullable Resource<Model> acaciaDoorTopLeft();

        @Nullable Resource<Model> acaciaDoorTopLeftOpen();

        @Nullable Resource<Model> acaciaDoorTopRight();

        @Nullable Resource<Model> acaciaDoorTopRightOpen();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaFenceGateOpen();

        @Nullable Resource<Model> acaciaFenceGateWall();

        @Nullable Resource<Model> acaciaFenceGateWallOpen();

        @Nullable Resource<Model> acaciaFenceInventory();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaFenceSide();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaLogHorizontal();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaPressurePlateDown();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaShelf();

        @Nullable Resource<Model> acaciaShelfCenter();

        @Nullable Resource<Model> acaciaShelfInventory();

        @Nullable Resource<Model> acaciaShelfLeft();

        @Nullable Resource<Model> acaciaShelfRight();

        @Nullable Resource<Model> acaciaShelfUnconnected();

        @Nullable Resource<Model> acaciaShelfUnpowered();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaSlabTop();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaStairsInner();

        @Nullable Resource<Model> acaciaStairsOuter();

        @Nullable Resource<Model> acaciaTrapdoorBottom();

        @Nullable Resource<Model> acaciaTrapdoorOpen();

        @Nullable Resource<Model> acaciaTrapdoorTop();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> activatorRailOn();

        @Nullable Resource<Model> activatorRailOnRaisedNe();

        @Nullable Resource<Model> activatorRailOnRaisedSw();

        @Nullable Resource<Model> activatorRailRaisedNe();

        @Nullable Resource<Model> activatorRailRaisedSw();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBlock();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> ancientDebris();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSlab();

        @Nullable Resource<Model> andesiteSlabTop();

        @Nullable Resource<Model> andesiteStairs();

        @Nullable Resource<Model> andesiteStairsInner();

        @Nullable Resource<Model> andesiteStairsOuter();

        @Nullable Resource<Model> andesiteWallInventory();

        @Nullable Resource<Model> andesiteWallPost();

        @Nullable Resource<Model> andesiteWallSide();

        @Nullable Resource<Model> andesiteWallSideTall();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> attachedMelonStem();

        @Nullable Resource<Model> attachedPumpkinStem();

        @Nullable Resource<Model> azalea();

        @Nullable Resource<Model> azaleaLeaves();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bamboo1Age0();

        @Nullable Resource<Model> bamboo1Age1();

        @Nullable Resource<Model> bamboo2Age0();

        @Nullable Resource<Model> bamboo2Age1();

        @Nullable Resource<Model> bamboo3Age0();

        @Nullable Resource<Model> bamboo3Age1();

        @Nullable Resource<Model> bamboo4Age0();

        @Nullable Resource<Model> bamboo4Age1();

        @Nullable Resource<Model> bambooBlock();

        @Nullable Resource<Model> bambooBlockX();

        @Nullable Resource<Model> bambooBlockY();

        @Nullable Resource<Model> bambooBlockZ();

        @Nullable Resource<Model> bambooButton();

        @Nullable Resource<Model> bambooButtonInventory();

        @Nullable Resource<Model> bambooButtonPressed();

        @Nullable Resource<Model> bambooDoorBottomLeft();

        @Nullable Resource<Model> bambooDoorBottomLeftOpen();

        @Nullable Resource<Model> bambooDoorBottomRight();

        @Nullable Resource<Model> bambooDoorBottomRightOpen();

        @Nullable Resource<Model> bambooDoorTopLeft();

        @Nullable Resource<Model> bambooDoorTopLeftOpen();

        @Nullable Resource<Model> bambooDoorTopRight();

        @Nullable Resource<Model> bambooDoorTopRightOpen();

        @Nullable Resource<Model> bambooFenceGate();

        @Nullable Resource<Model> bambooFenceGateOpen();

        @Nullable Resource<Model> bambooFenceGateWall();

        @Nullable Resource<Model> bambooFenceGateWallOpen();

        @Nullable Resource<Model> bambooFenceInventory();

        @Nullable Resource<Model> bambooFencePost();

        @Nullable Resource<Model> bambooFenceSideEast();

        @Nullable Resource<Model> bambooFenceSideNorth();

        @Nullable Resource<Model> bambooFenceSideSouth();

        @Nullable Resource<Model> bambooFenceSideWest();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooLargeLeaves();

        @Nullable Resource<Model> bambooMosaic();

        @Nullable Resource<Model> bambooMosaicSlab();

        @Nullable Resource<Model> bambooMosaicSlabTop();

        @Nullable Resource<Model> bambooMosaicStairs();

        @Nullable Resource<Model> bambooMosaicStairsInner();

        @Nullable Resource<Model> bambooMosaicStairsOuter();

        @Nullable Resource<Model> bambooPlanks();

        @Nullable Resource<Model> bambooPressurePlate();

        @Nullable Resource<Model> bambooPressurePlateDown();

        @Nullable Resource<Model> bambooSapling();

        @Nullable Resource<Model> bambooShelf();

        @Nullable Resource<Model> bambooShelfCenter();

        @Nullable Resource<Model> bambooShelfInventory();

        @Nullable Resource<Model> bambooShelfLeft();

        @Nullable Resource<Model> bambooShelfRight();

        @Nullable Resource<Model> bambooShelfUnconnected();

        @Nullable Resource<Model> bambooShelfUnpowered();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooSlabTop();

        @Nullable Resource<Model> bambooSmallLeaves();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooStairsInner();

        @Nullable Resource<Model> bambooStairsOuter();

        @Nullable Resource<Model> bambooTrapdoorBottom();

        @Nullable Resource<Model> bambooTrapdoorOpen();

        @Nullable Resource<Model> bambooTrapdoorTop();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrel();

        @Nullable Resource<Model> barrelOpen();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> basalt();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bed();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> beeNestEmpty();

        @Nullable Resource<Model> beeNestHoney();

        @Nullable Resource<Model> beehiveEmpty();

        @Nullable Resource<Model> beehiveHoney();

        @Nullable Resource<Model> beetrootsStage0();

        @Nullable Resource<Model> beetrootsStage1();

        @Nullable Resource<Model> beetrootsStage2();

        @Nullable Resource<Model> beetrootsStage3();

        @Nullable Resource<Model> bellBetweenWalls();

        @Nullable Resource<Model> bellCeiling();

        @Nullable Resource<Model> bellFloor();

        @Nullable Resource<Model> bellWall();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> bigDripleafFullTilt();

        @Nullable Resource<Model> bigDripleafPartialTilt();

        @Nullable Resource<Model> bigDripleafStem();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchButtonInventory();

        @Nullable Resource<Model> birchButtonPressed();

        @Nullable Resource<Model> birchDoorBottomLeft();

        @Nullable Resource<Model> birchDoorBottomLeftOpen();

        @Nullable Resource<Model> birchDoorBottomRight();

        @Nullable Resource<Model> birchDoorBottomRightOpen();

        @Nullable Resource<Model> birchDoorTopLeft();

        @Nullable Resource<Model> birchDoorTopLeftOpen();

        @Nullable Resource<Model> birchDoorTopRight();

        @Nullable Resource<Model> birchDoorTopRightOpen();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceGateWall();

        @Nullable Resource<Model> birchFenceGateWallOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchFenceSide();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchLogHorizontal();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchPressurePlateDown();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchShelf();

        @Nullable Resource<Model> birchShelfCenter();

        @Nullable Resource<Model> birchShelfInventory();

        @Nullable Resource<Model> birchShelfLeft();

        @Nullable Resource<Model> birchShelfRight();

        @Nullable Resource<Model> birchShelfUnconnected();

        @Nullable Resource<Model> birchShelfUnpowered();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchSlabTop();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchStairsInner();

        @Nullable Resource<Model> birchStairsOuter();

        @Nullable Resource<Model> birchTrapdoorBottom();

        @Nullable Resource<Model> birchTrapdoorOpen();

        @Nullable Resource<Model> birchTrapdoorTop();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackCandleCake();

        @Nullable Resource<Model> blackCandleCakeLit();

        @Nullable Resource<Model> blackCandleFourCandles();

        @Nullable Resource<Model> blackCandleFourCandlesLit();

        @Nullable Resource<Model> blackCandleOneCandle();

        @Nullable Resource<Model> blackCandleOneCandleLit();

        @Nullable Resource<Model> blackCandleThreeCandles();

        @Nullable Resource<Model> blackCandleThreeCandlesLit();

        @Nullable Resource<Model> blackCandleTwoCandles();

        @Nullable Resource<Model> blackCandleTwoCandlesLit();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPaneNoside();

        @Nullable Resource<Model> blackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blackStainedGlassPanePost();

        @Nullable Resource<Model> blackStainedGlassPaneSide();

        @Nullable Resource<Model> blackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blackstone();

        @Nullable Resource<Model> blackstoneSlab();

        @Nullable Resource<Model> blackstoneSlabTop();

        @Nullable Resource<Model> blackstoneStairs();

        @Nullable Resource<Model> blackstoneStairsInner();

        @Nullable Resource<Model> blackstoneStairsOuter();

        @Nullable Resource<Model> blackstoneWallInventory();

        @Nullable Resource<Model> blackstoneWallPost();

        @Nullable Resource<Model> blackstoneWallSide();

        @Nullable Resource<Model> blackstoneWallSideTall();

        @Nullable Resource<Model> blastFurnace();

        @Nullable Resource<Model> blastFurnaceOn();

        @Nullable Resource<Model> block();

        @Nullable Resource<Model> blueCandleCake();

        @Nullable Resource<Model> blueCandleCakeLit();

        @Nullable Resource<Model> blueCandleFourCandles();

        @Nullable Resource<Model> blueCandleFourCandlesLit();

        @Nullable Resource<Model> blueCandleOneCandle();

        @Nullable Resource<Model> blueCandleOneCandleLit();

        @Nullable Resource<Model> blueCandleThreeCandles();

        @Nullable Resource<Model> blueCandleThreeCandlesLit();

        @Nullable Resource<Model> blueCandleTwoCandles();

        @Nullable Resource<Model> blueCandleTwoCandlesLit();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> blueIce();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPaneNoside();

        @Nullable Resource<Model> blueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blueStainedGlassPanePost();

        @Nullable Resource<Model> blueStainedGlassPaneSide();

        @Nullable Resource<Model> blueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralBlock();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> brainCoralWallFan();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brewingStandBottle0();

        @Nullable Resource<Model> brewingStandBottle1();

        @Nullable Resource<Model> brewingStandBottle2();

        @Nullable Resource<Model> brewingStandEmpty0();

        @Nullable Resource<Model> brewingStandEmpty1();

        @Nullable Resource<Model> brewingStandEmpty2();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickSlabTop();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brickStairsInner();

        @Nullable Resource<Model> brickStairsOuter();

        @Nullable Resource<Model> brickWallInventory();

        @Nullable Resource<Model> brickWallPost();

        @Nullable Resource<Model> brickWallSide();

        @Nullable Resource<Model> brickWallSideTall();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brownCandleCake();

        @Nullable Resource<Model> brownCandleCakeLit();

        @Nullable Resource<Model> brownCandleFourCandles();

        @Nullable Resource<Model> brownCandleFourCandlesLit();

        @Nullable Resource<Model> brownCandleOneCandle();

        @Nullable Resource<Model> brownCandleOneCandleLit();

        @Nullable Resource<Model> brownCandleThreeCandles();

        @Nullable Resource<Model> brownCandleThreeCandlesLit();

        @Nullable Resource<Model> brownCandleTwoCandles();

        @Nullable Resource<Model> brownCandleTwoCandlesLit();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownMushroomBlockInventory();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPaneNoside();

        @Nullable Resource<Model> brownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> brownStainedGlassPanePost();

        @Nullable Resource<Model> brownStainedGlassPaneSide();

        @Nullable Resource<Model> brownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bubbleCoralWallFan();

        @Nullable Resource<Model> buddingAmethyst();

        @Nullable Resource<Model> bush();

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cactusFlower();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> calcite();

        @Nullable Resource<Model> calibratedSculkSensor();

        @Nullable Resource<Model> calibratedSculkSensorActive();

        @Nullable Resource<Model> calibratedSculkSensorInactive();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> campfireOff();

        @Nullable Resource<Model> candleCake();

        @Nullable Resource<Model> candleCakeLit();

        @Nullable Resource<Model> candleFourCandles();

        @Nullable Resource<Model> candleFourCandlesLit();

        @Nullable Resource<Model> candleOneCandle();

        @Nullable Resource<Model> candleOneCandleLit();

        @Nullable Resource<Model> candleThreeCandles();

        @Nullable Resource<Model> candleThreeCandlesLit();

        @Nullable Resource<Model> candleTwoCandles();

        @Nullable Resource<Model> candleTwoCandlesLit();

        @Nullable Resource<Model> carpet();

        @Nullable Resource<Model> carrotsStage0();

        @Nullable Resource<Model> carrotsStage1();

        @Nullable Resource<Model> carrotsStage2();

        @Nullable Resource<Model> carrotsStage3();

        @Nullable Resource<Model> cartographyTable();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveVines();

        @Nullable Resource<Model> caveVinesLit();

        @Nullable Resource<Model> caveVinesPlant();

        @Nullable Resource<Model> caveVinesPlantLit();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainCommandBlockConditional();

        @Nullable Resource<Model> cherryButton();

        @Nullable Resource<Model> cherryButtonInventory();

        @Nullable Resource<Model> cherryButtonPressed();

        @Nullable Resource<Model> cherryDoorBottomLeft();

        @Nullable Resource<Model> cherryDoorBottomLeftOpen();

        @Nullable Resource<Model> cherryDoorBottomRight();

        @Nullable Resource<Model> cherryDoorBottomRightOpen();

        @Nullable Resource<Model> cherryDoorTopLeft();

        @Nullable Resource<Model> cherryDoorTopLeftOpen();

        @Nullable Resource<Model> cherryDoorTopRight();

        @Nullable Resource<Model> cherryDoorTopRightOpen();

        @Nullable Resource<Model> cherryFenceGate();

        @Nullable Resource<Model> cherryFenceGateOpen();

        @Nullable Resource<Model> cherryFenceGateWall();

        @Nullable Resource<Model> cherryFenceGateWallOpen();

        @Nullable Resource<Model> cherryFenceInventory();

        @Nullable Resource<Model> cherryFencePost();

        @Nullable Resource<Model> cherryFenceSide();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherryLeaves();

        @Nullable Resource<Model> cherryLog();

        @Nullable Resource<Model> cherryLogX();

        @Nullable Resource<Model> cherryLogY();

        @Nullable Resource<Model> cherryLogZ();

        @Nullable Resource<Model> cherryPlanks();

        @Nullable Resource<Model> cherryPressurePlate();

        @Nullable Resource<Model> cherryPressurePlateDown();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherryShelf();

        @Nullable Resource<Model> cherryShelfCenter();

        @Nullable Resource<Model> cherryShelfInventory();

        @Nullable Resource<Model> cherryShelfLeft();

        @Nullable Resource<Model> cherryShelfRight();

        @Nullable Resource<Model> cherryShelfUnconnected();

        @Nullable Resource<Model> cherryShelfUnpowered();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> cherrySlab();

        @Nullable Resource<Model> cherrySlabTop();

        @Nullable Resource<Model> cherryStairs();

        @Nullable Resource<Model> cherryStairsInner();

        @Nullable Resource<Model> cherryStairsOuter();

        @Nullable Resource<Model> cherryTrapdoorBottom();

        @Nullable Resource<Model> cherryTrapdoorOpen();

        @Nullable Resource<Model> cherryTrapdoorTop();

        @Nullable Resource<Model> cherryWood();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledBookshelf();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomLeft();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomMid();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotBottomRight();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotTopLeft();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotTopMid();

        @Nullable Resource<Model> chiseledBookshelfEmptySlotTopRight();

        @Nullable Resource<Model> chiseledBookshelfInventory();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomLeft();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomMid();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotBottomRight();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopLeft();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopMid();

        @Nullable Resource<Model> chiseledBookshelfOccupiedSlotTopRight();

        @Nullable Resource<Model> chiseledCopper();

        @Nullable Resource<Model> chiseledDeepslate();

        @Nullable Resource<Model> chiseledNetherBricks();

        @Nullable Resource<Model> chiseledPolishedBlackstone();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledResinBricks();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chiseledTuff();

        @Nullable Resource<Model> chiseledTuffBricks();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFlowerDead();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> chorusPlantNoside();

        @Nullable Resource<Model> chorusPlantNoside1();

        @Nullable Resource<Model> chorusPlantNoside2();

        @Nullable Resource<Model> chorusPlantNoside3();

        @Nullable Resource<Model> chorusPlantSide();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobbledDeepslate();

        @Nullable Resource<Model> cobbledDeepslateSlab();

        @Nullable Resource<Model> cobbledDeepslateSlabTop();

        @Nullable Resource<Model> cobbledDeepslateStairs();

        @Nullable Resource<Model> cobbledDeepslateStairsInner();

        @Nullable Resource<Model> cobbledDeepslateStairsOuter();

        @Nullable Resource<Model> cobbledDeepslateWallInventory();

        @Nullable Resource<Model> cobbledDeepslateWallPost();

        @Nullable Resource<Model> cobbledDeepslateWallSide();

        @Nullable Resource<Model> cobbledDeepslateWallSideTall();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneSlabTop();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobblestoneStairsInner();

        @Nullable Resource<Model> cobblestoneStairsOuter();

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cobblestoneWallSide();

        @Nullable Resource<Model> cobblestoneWallSideTall();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaStage0();

        @Nullable Resource<Model> cocoaStage1();

        @Nullable Resource<Model> cocoaStage2();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockConditional();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> comparatorOn();

        @Nullable Resource<Model> comparatorOnSubtract();

        @Nullable Resource<Model> comparatorSubtract();

        @Nullable Resource<Model> composter();

        @Nullable Resource<Model> composterContents1();

        @Nullable Resource<Model> composterContents2();

        @Nullable Resource<Model> composterContents3();

        @Nullable Resource<Model> composterContents4();

        @Nullable Resource<Model> composterContents5();

        @Nullable Resource<Model> composterContents6();

        @Nullable Resource<Model> composterContents7();

        @Nullable Resource<Model> composterContentsReady();

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> copperBarsCap();

        @Nullable Resource<Model> copperBarsCapAlt();

        @Nullable Resource<Model> copperBarsPost();

        @Nullable Resource<Model> copperBarsPostEnds();

        @Nullable Resource<Model> copperBarsSide();

        @Nullable Resource<Model> copperBarsSideAlt();

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperBulbLit();

        @Nullable Resource<Model> copperBulbLitPowered();

        @Nullable Resource<Model> copperBulbPowered();

        @Nullable Resource<Model> copperChain();

        @Nullable Resource<Model> copperChest();

        @Nullable Resource<Model> copperDoorBottomLeft();

        @Nullable Resource<Model> copperDoorBottomLeftOpen();

        @Nullable Resource<Model> copperDoorBottomRight();

        @Nullable Resource<Model> copperDoorBottomRightOpen();

        @Nullable Resource<Model> copperDoorTopLeft();

        @Nullable Resource<Model> copperDoorTopLeftOpen();

        @Nullable Resource<Model> copperDoorTopRight();

        @Nullable Resource<Model> copperDoorTopRightOpen();

        @Nullable Resource<Model> copperGolemStatue();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperLantern();

        @Nullable Resource<Model> copperLanternHanging();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTorch();

        @Nullable Resource<Model> copperTrapdoorBottom();

        @Nullable Resource<Model> copperTrapdoorOpen();

        @Nullable Resource<Model> copperTrapdoorTop();

        @Nullable Resource<Model> copperWallTorch();

        @Nullable Resource<Model> coralFan();

        @Nullable Resource<Model> coralWallFan();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> crackedDeepslateBricks();

        @Nullable Resource<Model> crackedDeepslateTiles();

        @Nullable Resource<Model> crackedNetherBricks();

        @Nullable Resource<Model> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> crafter();

        @Nullable Resource<Model> crafterCrafting();

        @Nullable Resource<Model> crafterCraftingTriggered();

        @Nullable Resource<Model> crafterTriggered();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> creakingHeart();

        @Nullable Resource<Model> creakingHeartAwake();

        @Nullable Resource<Model> creakingHeartAwakeHorizontal();

        @Nullable Resource<Model> creakingHeartDormant();

        @Nullable Resource<Model> creakingHeartDormantHorizontal();

        @Nullable Resource<Model> creakingHeartHorizontal();

        @Nullable Resource<Model> crimsonButton();

        @Nullable Resource<Model> crimsonButtonInventory();

        @Nullable Resource<Model> crimsonButtonPressed();

        @Nullable Resource<Model> crimsonDoorBottomLeft();

        @Nullable Resource<Model> crimsonDoorBottomLeftOpen();

        @Nullable Resource<Model> crimsonDoorBottomRight();

        @Nullable Resource<Model> crimsonDoorBottomRightOpen();

        @Nullable Resource<Model> crimsonDoorTopLeft();

        @Nullable Resource<Model> crimsonDoorTopLeftOpen();

        @Nullable Resource<Model> crimsonDoorTopRight();

        @Nullable Resource<Model> crimsonDoorTopRightOpen();

        @Nullable Resource<Model> crimsonFenceGate();

        @Nullable Resource<Model> crimsonFenceGateOpen();

        @Nullable Resource<Model> crimsonFenceGateWall();

        @Nullable Resource<Model> crimsonFenceGateWallOpen();

        @Nullable Resource<Model> crimsonFenceInventory();

        @Nullable Resource<Model> crimsonFencePost();

        @Nullable Resource<Model> crimsonFenceSide();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonHyphae();

        @Nullable Resource<Model> crimsonNylium();

        @Nullable Resource<Model> crimsonPlanks();

        @Nullable Resource<Model> crimsonPressurePlate();

        @Nullable Resource<Model> crimsonPressurePlateDown();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonShelf();

        @Nullable Resource<Model> crimsonShelfCenter();

        @Nullable Resource<Model> crimsonShelfInventory();

        @Nullable Resource<Model> crimsonShelfLeft();

        @Nullable Resource<Model> crimsonShelfRight();

        @Nullable Resource<Model> crimsonShelfUnconnected();

        @Nullable Resource<Model> crimsonShelfUnpowered();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crimsonSlab();

        @Nullable Resource<Model> crimsonSlabTop();

        @Nullable Resource<Model> crimsonStairs();

        @Nullable Resource<Model> crimsonStairsInner();

        @Nullable Resource<Model> crimsonStairsOuter();

        @Nullable Resource<Model> crimsonStem();

        @Nullable Resource<Model> crimsonTrapdoorBottom();

        @Nullable Resource<Model> crimsonTrapdoorOpen();

        @Nullable Resource<Model> crimsonTrapdoorTop();

        @Nullable Resource<Model> crop();

        @Nullable Resource<Model> cross();

        @Nullable Resource<Model> crossEmissive();

        @Nullable Resource<Model> cryingObsidian();

        @Nullable Resource<Model> cube();

        @Nullable Resource<Model> cubeAll();

        @Nullable Resource<Model> cubeAllInnerFaces();

        @Nullable Resource<Model> cubeBottomTop();

        @Nullable Resource<Model> cubeBottomTopInnerFaces();

        @Nullable Resource<Model> cubeColumn();

        @Nullable Resource<Model> cubeColumnHorizontal();

        @Nullable Resource<Model> cubeColumnMirrored();

        @Nullable Resource<Model> cubeColumnUvLockedX();

        @Nullable Resource<Model> cubeColumnUvLockedY();

        @Nullable Resource<Model> cubeColumnUvLockedZ();

        @Nullable Resource<Model> cubeDirectional();

        @Nullable Resource<Model> cubeMirrored();

        @Nullable Resource<Model> cubeMirroredAll();

        @Nullable Resource<Model> cubeNorthWestMirrored();

        @Nullable Resource<Model> cubeNorthWestMirroredAll();

        @Nullable Resource<Model> cubeTop();

        @Nullable Resource<Model> customFenceInventory();

        @Nullable Resource<Model> customFencePost();

        @Nullable Resource<Model> customFenceSideEast();

        @Nullable Resource<Model> customFenceSideNorth();

        @Nullable Resource<Model> customFenceSideSouth();

        @Nullable Resource<Model> customFenceSideWest();

        @Nullable Resource<Model> cutCopper();

        @Nullable Resource<Model> cutCopperSlab();

        @Nullable Resource<Model> cutCopperSlabTop();

        @Nullable Resource<Model> cutCopperStairs();

        @Nullable Resource<Model> cutCopperStairsInner();

        @Nullable Resource<Model> cutCopperStairsOuter();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutRedSandstoneSlab();

        @Nullable Resource<Model> cutRedSandstoneSlabTop();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> cutSandstoneSlab();

        @Nullable Resource<Model> cutSandstoneSlabTop();

        @Nullable Resource<Model> cyanCandleCake();

        @Nullable Resource<Model> cyanCandleCakeLit();

        @Nullable Resource<Model> cyanCandleFourCandles();

        @Nullable Resource<Model> cyanCandleFourCandlesLit();

        @Nullable Resource<Model> cyanCandleOneCandle();

        @Nullable Resource<Model> cyanCandleOneCandleLit();

        @Nullable Resource<Model> cyanCandleThreeCandles();

        @Nullable Resource<Model> cyanCandleThreeCandlesLit();

        @Nullable Resource<Model> cyanCandleTwoCandles();

        @Nullable Resource<Model> cyanCandleTwoCandlesLit();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanConcrete();

        @Nullable Resource<Model> cyanConcretePowder();

        @Nullable Resource<Model> cyanGlazedTerracotta();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPaneNoside();

        @Nullable Resource<Model> cyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> cyanStainedGlassPanePost();

        @Nullable Resource<Model> cyanStainedGlassPaneSide();

        @Nullable Resource<Model> cyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> cyanTerracotta();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> damagedAnvil();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakButton();

        @Nullable Resource<Model> darkOakButtonInventory();

        @Nullable Resource<Model> darkOakButtonPressed();

        @Nullable Resource<Model> darkOakDoorBottomLeft();

        @Nullable Resource<Model> darkOakDoorBottomLeftOpen();

        @Nullable Resource<Model> darkOakDoorBottomRight();

        @Nullable Resource<Model> darkOakDoorBottomRightOpen();

        @Nullable Resource<Model> darkOakDoorTopLeft();

        @Nullable Resource<Model> darkOakDoorTopLeftOpen();

        @Nullable Resource<Model> darkOakDoorTopRight();

        @Nullable Resource<Model> darkOakDoorTopRightOpen();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakFenceGateOpen();

        @Nullable Resource<Model> darkOakFenceGateWall();

        @Nullable Resource<Model> darkOakFenceGateWallOpen();

        @Nullable Resource<Model> darkOakFenceInventory();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakFenceSide();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakLogHorizontal();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakPressurePlateDown();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakShelf();

        @Nullable Resource<Model> darkOakShelfCenter();

        @Nullable Resource<Model> darkOakShelfInventory();

        @Nullable Resource<Model> darkOakShelfLeft();

        @Nullable Resource<Model> darkOakShelfRight();

        @Nullable Resource<Model> darkOakShelfUnconnected();

        @Nullable Resource<Model> darkOakShelfUnpowered();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakSlabTop();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakStairsInner();

        @Nullable Resource<Model> darkOakStairsOuter();

        @Nullable Resource<Model> darkOakTrapdoorBottom();

        @Nullable Resource<Model> darkOakTrapdoorOpen();

        @Nullable Resource<Model> darkOakTrapdoorTop();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> darkPrismarineSlab();

        @Nullable Resource<Model> darkPrismarineSlabTop();

        @Nullable Resource<Model> darkPrismarineStairs();

        @Nullable Resource<Model> darkPrismarineStairsInner();

        @Nullable Resource<Model> darkPrismarineStairsOuter();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> daylightDetectorInverted();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBrainCoralWallFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBubbleCoralWallFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadFireCoralWallFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadHornCoralWallFan();

        @Nullable Resource<Model> deadSeaPickle();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> deadTubeCoralWallFan();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> deepslate();

        @Nullable Resource<Model> deepslateBrickSlab();

        @Nullable Resource<Model> deepslateBrickSlabTop();

        @Nullable Resource<Model> deepslateBrickStairs();

        @Nullable Resource<Model> deepslateBrickStairsInner();

        @Nullable Resource<Model> deepslateBrickStairsOuter();

        @Nullable Resource<Model> deepslateBrickWallInventory();

        @Nullable Resource<Model> deepslateBrickWallPost();

        @Nullable Resource<Model> deepslateBrickWallSide();

        @Nullable Resource<Model> deepslateBrickWallSideTall();

        @Nullable Resource<Model> deepslateBricks();

        @Nullable Resource<Model> deepslateCoalOre();

        @Nullable Resource<Model> deepslateCopperOre();

        @Nullable Resource<Model> deepslateDiamondOre();

        @Nullable Resource<Model> deepslateEmeraldOre();

        @Nullable Resource<Model> deepslateGoldOre();

        @Nullable Resource<Model> deepslateIronOre();

        @Nullable Resource<Model> deepslateLapisOre();

        @Nullable Resource<Model> deepslateMirrored();

        @Nullable Resource<Model> deepslateRedstoneOre();

        @Nullable Resource<Model> deepslateTileSlab();

        @Nullable Resource<Model> deepslateTileSlabTop();

        @Nullable Resource<Model> deepslateTileStairs();

        @Nullable Resource<Model> deepslateTileStairsInner();

        @Nullable Resource<Model> deepslateTileStairsOuter();

        @Nullable Resource<Model> deepslateTileWallInventory();

        @Nullable Resource<Model> deepslateTileWallPost();

        @Nullable Resource<Model> deepslateTileWallSide();

        @Nullable Resource<Model> deepslateTileWallSideTall();

        @Nullable Resource<Model> deepslateTiles();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> detectorRailOn();

        @Nullable Resource<Model> detectorRailOnRaisedNe();

        @Nullable Resource<Model> detectorRailOnRaisedSw();

        @Nullable Resource<Model> detectorRailRaisedNe();

        @Nullable Resource<Model> detectorRailRaisedSw();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSlab();

        @Nullable Resource<Model> dioriteSlabTop();

        @Nullable Resource<Model> dioriteStairs();

        @Nullable Resource<Model> dioriteStairsInner();

        @Nullable Resource<Model> dioriteStairsOuter();

        @Nullable Resource<Model> dioriteWallInventory();

        @Nullable Resource<Model> dioriteWallPost();

        @Nullable Resource<Model> dioriteWallSide();

        @Nullable Resource<Model> dioriteWallSideTall();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dirtPath();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dispenserVertical();

        @Nullable Resource<Model> doorBottomLeft();

        @Nullable Resource<Model> doorBottomLeftOpen();

        @Nullable Resource<Model> doorBottomRight();

        @Nullable Resource<Model> doorBottomRightOpen();

        @Nullable Resource<Model> doorTopLeft();

        @Nullable Resource<Model> doorTopLeftOpen();

        @Nullable Resource<Model> doorTopRight();

        @Nullable Resource<Model> doorTopRightOpen();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> driedGhast();

        @Nullable Resource<Model> driedGhastHydration0();

        @Nullable Resource<Model> driedGhastHydration1();

        @Nullable Resource<Model> driedGhastHydration2();

        @Nullable Resource<Model> driedGhastHydration3();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endGateway();

        @Nullable Resource<Model> endPortal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> endStoneBrickSlab();

        @Nullable Resource<Model> endStoneBrickSlabTop();

        @Nullable Resource<Model> endStoneBrickStairs();

        @Nullable Resource<Model> endStoneBrickStairsInner();

        @Nullable Resource<Model> endStoneBrickStairsOuter();

        @Nullable Resource<Model> endStoneBrickWallInventory();

        @Nullable Resource<Model> endStoneBrickWallPost();

        @Nullable Resource<Model> endStoneBrickWallSide();

        @Nullable Resource<Model> endStoneBrickWallSideTall();

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> exposedChiseledCopper();

        @Nullable Resource<Model> exposedCopper();

        @Nullable Resource<Model> exposedCopperBarsCap();

        @Nullable Resource<Model> exposedCopperBarsCapAlt();

        @Nullable Resource<Model> exposedCopperBarsPost();

        @Nullable Resource<Model> exposedCopperBarsPostEnds();

        @Nullable Resource<Model> exposedCopperBarsSide();

        @Nullable Resource<Model> exposedCopperBarsSideAlt();

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperBulbLit();

        @Nullable Resource<Model> exposedCopperBulbLitPowered();

        @Nullable Resource<Model> exposedCopperBulbPowered();

        @Nullable Resource<Model> exposedCopperChain();

        @Nullable Resource<Model> exposedCopperChest();

        @Nullable Resource<Model> exposedCopperDoorBottomLeft();

        @Nullable Resource<Model> exposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorBottomRight();

        @Nullable Resource<Model> exposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> exposedCopperDoorTopLeft();

        @Nullable Resource<Model> exposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorTopRight();

        @Nullable Resource<Model> exposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> exposedCopperGolemStatue();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperLantern();

        @Nullable Resource<Model> exposedCopperLanternHanging();

        @Nullable Resource<Model> exposedCopperTrapdoorBottom();

        @Nullable Resource<Model> exposedCopperTrapdoorOpen();

        @Nullable Resource<Model> exposedCopperTrapdoorTop();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperSlabTop();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> exposedCutCopperStairsInner();

        @Nullable Resource<Model> exposedCutCopperStairsOuter();

        @Nullable Resource<Model> exposedLightningRod();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> farmlandMoist();

        @Nullable Resource<Model> fenceInventory();

        @Nullable Resource<Model> fencePost();

        @Nullable Resource<Model> fenceSide();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralBlock();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireCoralWallFan();

        @Nullable Resource<Model> fireFloor0();

        @Nullable Resource<Model> fireFloor1();

        @Nullable Resource<Model> fireSide0();

        @Nullable Resource<Model> fireSide1();

        @Nullable Resource<Model> fireSideAlt0();

        @Nullable Resource<Model> fireSideAlt1();

        @Nullable Resource<Model> fireUp0();

        @Nullable Resource<Model> fireUp1();

        @Nullable Resource<Model> fireUpAlt0();

        @Nullable Resource<Model> fireUpAlt1();

        @Nullable Resource<Model> fireflyBush();

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> flowerPotCrossEmissive();

        @Nullable Resource<Model> flowerbed1();

        @Nullable Resource<Model> flowerbed2();

        @Nullable Resource<Model> flowerbed3();

        @Nullable Resource<Model> flowerbed4();

        @Nullable Resource<Model> floweringAzalea();

        @Nullable Resource<Model> floweringAzaleaLeaves();

        @Nullable Resource<Model> fourDeadSeaPickles();

        @Nullable Resource<Model> fourSeaPickles();

        @Nullable Resource<Model> fourSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> fourTurtleEggs();

        @Nullable Resource<Model> fourVeryCrackedTurtleEggs();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> frostedIce0();

        @Nullable Resource<Model> frostedIce1();

        @Nullable Resource<Model> frostedIce2();

        @Nullable Resource<Model> frostedIce3();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceOn();

        @Nullable Resource<Model> gildedBlackstone();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassPaneNoside();

        @Nullable Resource<Model> glassPaneNosideAlt();

        @Nullable Resource<Model> glassPanePost();

        @Nullable Resource<Model> glassPaneSide();

        @Nullable Resource<Model> glassPaneSideAlt();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowItemFrameMap();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSlab();

        @Nullable Resource<Model> graniteSlabTop();

        @Nullable Resource<Model> graniteStairs();

        @Nullable Resource<Model> graniteStairsInner();

        @Nullable Resource<Model> graniteStairsOuter();

        @Nullable Resource<Model> graniteWallInventory();

        @Nullable Resource<Model> graniteWallPost();

        @Nullable Resource<Model> graniteWallSide();

        @Nullable Resource<Model> graniteWallSideTall();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> grassBlockSnow();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayCandleCake();

        @Nullable Resource<Model> grayCandleCakeLit();

        @Nullable Resource<Model> grayCandleFourCandles();

        @Nullable Resource<Model> grayCandleFourCandlesLit();

        @Nullable Resource<Model> grayCandleOneCandle();

        @Nullable Resource<Model> grayCandleOneCandleLit();

        @Nullable Resource<Model> grayCandleThreeCandles();

        @Nullable Resource<Model> grayCandleThreeCandlesLit();

        @Nullable Resource<Model> grayCandleTwoCandles();

        @Nullable Resource<Model> grayCandleTwoCandlesLit();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayConcrete();

        @Nullable Resource<Model> grayConcretePowder();

        @Nullable Resource<Model> grayGlazedTerracotta();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPaneNoside();

        @Nullable Resource<Model> grayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> grayStainedGlassPanePost();

        @Nullable Resource<Model> grayStainedGlassPaneSide();

        @Nullable Resource<Model> grayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> grayTerracotta();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenCandleCake();

        @Nullable Resource<Model> greenCandleCakeLit();

        @Nullable Resource<Model> greenCandleFourCandles();

        @Nullable Resource<Model> greenCandleFourCandlesLit();

        @Nullable Resource<Model> greenCandleOneCandle();

        @Nullable Resource<Model> greenCandleOneCandleLit();

        @Nullable Resource<Model> greenCandleThreeCandles();

        @Nullable Resource<Model> greenCandleThreeCandlesLit();

        @Nullable Resource<Model> greenCandleTwoCandles();

        @Nullable Resource<Model> greenCandleTwoCandlesLit();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPaneNoside();

        @Nullable Resource<Model> greenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> greenStainedGlassPanePost();

        @Nullable Resource<Model> greenStainedGlassPaneSide();

        @Nullable Resource<Model> greenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> grindstone();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> hayBlockHorizontal();

        @Nullable Resource<Model> heavyCore();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> heavyWeightedPressurePlateDown();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeycombBlock();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperSide();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralBlock();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> hornCoralWallFan();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> innerStairs();

        @Nullable Resource<Model> ironBarsCap();

        @Nullable Resource<Model> ironBarsCapAlt();

        @Nullable Resource<Model> ironBarsPost();

        @Nullable Resource<Model> ironBarsPostEnds();

        @Nullable Resource<Model> ironBarsSide();

        @Nullable Resource<Model> ironBarsSideAlt();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironChain();

        @Nullable Resource<Model> ironDoorBottomLeft();

        @Nullable Resource<Model> ironDoorBottomLeftOpen();

        @Nullable Resource<Model> ironDoorBottomRight();

        @Nullable Resource<Model> ironDoorBottomRightOpen();

        @Nullable Resource<Model> ironDoorTopLeft();

        @Nullable Resource<Model> ironDoorTopLeftOpen();

        @Nullable Resource<Model> ironDoorTopRight();

        @Nullable Resource<Model> ironDoorTopRightOpen();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironTrapdoorBottom();

        @Nullable Resource<Model> ironTrapdoorOpen();

        @Nullable Resource<Model> ironTrapdoorTop();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> itemFrameMap();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jigsaw();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleButtonInventory();

        @Nullable Resource<Model> jungleButtonPressed();

        @Nullable Resource<Model> jungleDoorBottomLeft();

        @Nullable Resource<Model> jungleDoorBottomLeftOpen();

        @Nullable Resource<Model> jungleDoorBottomRight();

        @Nullable Resource<Model> jungleDoorBottomRightOpen();

        @Nullable Resource<Model> jungleDoorTopLeft();

        @Nullable Resource<Model> jungleDoorTopLeftOpen();

        @Nullable Resource<Model> jungleDoorTopRight();

        @Nullable Resource<Model> jungleDoorTopRightOpen();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleFenceGateOpen();

        @Nullable Resource<Model> jungleFenceGateWall();

        @Nullable Resource<Model> jungleFenceGateWallOpen();

        @Nullable Resource<Model> jungleFenceInventory();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleFenceSide();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleLogHorizontal();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> junglePressurePlateDown();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleShelf();

        @Nullable Resource<Model> jungleShelfCenter();

        @Nullable Resource<Model> jungleShelfInventory();

        @Nullable Resource<Model> jungleShelfLeft();

        @Nullable Resource<Model> jungleShelfRight();

        @Nullable Resource<Model> jungleShelfUnconnected();

        @Nullable Resource<Model> jungleShelfUnpowered();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleSlabTop();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleStairsInner();

        @Nullable Resource<Model> jungleStairsOuter();

        @Nullable Resource<Model> jungleTrapdoorBottom();

        @Nullable Resource<Model> jungleTrapdoorOpen();

        @Nullable Resource<Model> jungleTrapdoorTop();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> kelpPlant();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lanternHanging();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFernBottom();

        @Nullable Resource<Model> largeFernTop();

        @Nullable Resource<Model> lava();

        @Nullable Resource<Model> lavaCauldron();

        @Nullable Resource<Model> leafLitter1();

        @Nullable Resource<Model> leafLitter2();

        @Nullable Resource<Model> leafLitter3();

        @Nullable Resource<Model> leafLitter4();

        @Nullable Resource<Model> leaves();

        @Nullable Resource<Model> lectern();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> leverOn();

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

        @Nullable Resource<Model> lightBlueCandleCake();

        @Nullable Resource<Model> lightBlueCandleCakeLit();

        @Nullable Resource<Model> lightBlueCandleFourCandles();

        @Nullable Resource<Model> lightBlueCandleFourCandlesLit();

        @Nullable Resource<Model> lightBlueCandleOneCandle();

        @Nullable Resource<Model> lightBlueCandleOneCandleLit();

        @Nullable Resource<Model> lightBlueCandleThreeCandles();

        @Nullable Resource<Model> lightBlueCandleThreeCandlesLit();

        @Nullable Resource<Model> lightBlueCandleTwoCandles();

        @Nullable Resource<Model> lightBlueCandleTwoCandlesLit();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueConcrete();

        @Nullable Resource<Model> lightBlueConcretePowder();

        @Nullable Resource<Model> lightBlueGlazedTerracotta();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightBlueStainedGlassPanePost();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightBlueTerracotta();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightGrayCandleCake();

        @Nullable Resource<Model> lightGrayCandleCakeLit();

        @Nullable Resource<Model> lightGrayCandleFourCandles();

        @Nullable Resource<Model> lightGrayCandleFourCandlesLit();

        @Nullable Resource<Model> lightGrayCandleOneCandle();

        @Nullable Resource<Model> lightGrayCandleOneCandleLit();

        @Nullable Resource<Model> lightGrayCandleThreeCandles();

        @Nullable Resource<Model> lightGrayCandleThreeCandlesLit();

        @Nullable Resource<Model> lightGrayCandleTwoCandles();

        @Nullable Resource<Model> lightGrayCandleTwoCandlesLit();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> lightGrayConcrete();

        @Nullable Resource<Model> lightGrayConcretePowder();

        @Nullable Resource<Model> lightGrayGlazedTerracotta();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlass();

        @Nullable Resource<Model> lightGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> lightGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightGrayStainedGlassPanePost();

        @Nullable Resource<Model> lightGrayStainedGlassPaneSide();

        @Nullable Resource<Model> lightGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightGrayTerracotta();

        @Nullable Resource<Model> lightGrayWool();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> lightWeightedPressurePlateDown();

        @Nullable Resource<Model> lightningRod();

        @Nullable Resource<Model> lightningRodOn();

        @Nullable Resource<Model> lilacBottom();

        @Nullable Resource<Model> lilacTop();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeCandleCake();

        @Nullable Resource<Model> limeCandleCakeLit();

        @Nullable Resource<Model> limeCandleFourCandles();

        @Nullable Resource<Model> limeCandleFourCandlesLit();

        @Nullable Resource<Model> limeCandleOneCandle();

        @Nullable Resource<Model> limeCandleOneCandleLit();

        @Nullable Resource<Model> limeCandleThreeCandles();

        @Nullable Resource<Model> limeCandleThreeCandlesLit();

        @Nullable Resource<Model> limeCandleTwoCandles();

        @Nullable Resource<Model> limeCandleTwoCandlesLit();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeConcrete();

        @Nullable Resource<Model> limeConcretePowder();

        @Nullable Resource<Model> limeGlazedTerracotta();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPaneNoside();

        @Nullable Resource<Model> limeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> limeStainedGlassPanePost();

        @Nullable Resource<Model> limeStainedGlassPaneSide();

        @Nullable Resource<Model> limeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> limeTerracotta();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> lodestone();

        @Nullable Resource<Model> loom();

        @Nullable Resource<Model> magentaCandleCake();

        @Nullable Resource<Model> magentaCandleCakeLit();

        @Nullable Resource<Model> magentaCandleFourCandles();

        @Nullable Resource<Model> magentaCandleFourCandlesLit();

        @Nullable Resource<Model> magentaCandleOneCandle();

        @Nullable Resource<Model> magentaCandleOneCandleLit();

        @Nullable Resource<Model> magentaCandleThreeCandles();

        @Nullable Resource<Model> magentaCandleThreeCandlesLit();

        @Nullable Resource<Model> magentaCandleTwoCandles();

        @Nullable Resource<Model> magentaCandleTwoCandlesLit();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaConcrete();

        @Nullable Resource<Model> magentaConcretePowder();

        @Nullable Resource<Model> magentaGlazedTerracotta();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPaneNoside();

        @Nullable Resource<Model> magentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> magentaStainedGlassPanePost();

        @Nullable Resource<Model> magentaStainedGlassPaneSide();

        @Nullable Resource<Model> magentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> magentaTerracotta();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magmaBlock();

        @Nullable Resource<Model> mangroveButton();

        @Nullable Resource<Model> mangroveButtonInventory();

        @Nullable Resource<Model> mangroveButtonPressed();

        @Nullable Resource<Model> mangroveDoorBottomLeft();

        @Nullable Resource<Model> mangroveDoorBottomLeftOpen();

        @Nullable Resource<Model> mangroveDoorBottomRight();

        @Nullable Resource<Model> mangroveDoorBottomRightOpen();

        @Nullable Resource<Model> mangroveDoorTopLeft();

        @Nullable Resource<Model> mangroveDoorTopLeftOpen();

        @Nullable Resource<Model> mangroveDoorTopRight();

        @Nullable Resource<Model> mangroveDoorTopRightOpen();

        @Nullable Resource<Model> mangroveFenceGate();

        @Nullable Resource<Model> mangroveFenceGateOpen();

        @Nullable Resource<Model> mangroveFenceGateWall();

        @Nullable Resource<Model> mangroveFenceGateWallOpen();

        @Nullable Resource<Model> mangroveFenceInventory();

        @Nullable Resource<Model> mangroveFencePost();

        @Nullable Resource<Model> mangroveFenceSide();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangroveLeaves();

        @Nullable Resource<Model> mangroveLog();

        @Nullable Resource<Model> mangroveLogHorizontal();

        @Nullable Resource<Model> mangrovePlanks();

        @Nullable Resource<Model> mangrovePressurePlate();

        @Nullable Resource<Model> mangrovePressurePlateDown();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangrovePropaguleHanging0();

        @Nullable Resource<Model> mangrovePropaguleHanging1();

        @Nullable Resource<Model> mangrovePropaguleHanging2();

        @Nullable Resource<Model> mangrovePropaguleHanging3();

        @Nullable Resource<Model> mangrovePropaguleHanging4();

        @Nullable Resource<Model> mangroveRoots();

        @Nullable Resource<Model> mangroveShelf();

        @Nullable Resource<Model> mangroveShelfCenter();

        @Nullable Resource<Model> mangroveShelfInventory();

        @Nullable Resource<Model> mangroveShelfLeft();

        @Nullable Resource<Model> mangroveShelfRight();

        @Nullable Resource<Model> mangroveShelfUnconnected();

        @Nullable Resource<Model> mangroveShelfUnpowered();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> mangroveSlab();

        @Nullable Resource<Model> mangroveSlabTop();

        @Nullable Resource<Model> mangroveStairs();

        @Nullable Resource<Model> mangroveStairsInner();

        @Nullable Resource<Model> mangroveStairsOuter();

        @Nullable Resource<Model> mangroveTrapdoorBottom();

        @Nullable Resource<Model> mangroveTrapdoorOpen();

        @Nullable Resource<Model> mangroveTrapdoorTop();

        @Nullable Resource<Model> mangroveWood();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonStemStage0();

        @Nullable Resource<Model> melonStemStage1();

        @Nullable Resource<Model> melonStemStage2();

        @Nullable Resource<Model> melonStemStage3();

        @Nullable Resource<Model> melonStemStage4();

        @Nullable Resource<Model> melonStemStage5();

        @Nullable Resource<Model> melonStemStage6();

        @Nullable Resource<Model> melonStemStage7();

        @Nullable Resource<Model> mossBlock();

        @Nullable Resource<Model> mossCarpet();

        @Nullable Resource<Model> mossyCarpetSide();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneSlab();

        @Nullable Resource<Model> mossyCobblestoneSlabTop();

        @Nullable Resource<Model> mossyCobblestoneStairs();

        @Nullable Resource<Model> mossyCobblestoneStairsInner();

        @Nullable Resource<Model> mossyCobblestoneStairsOuter();

        @Nullable Resource<Model> mossyCobblestoneWallInventory();

        @Nullable Resource<Model> mossyCobblestoneWallPost();

        @Nullable Resource<Model> mossyCobblestoneWallSide();

        @Nullable Resource<Model> mossyCobblestoneWallSideTall();

        @Nullable Resource<Model> mossyStoneBrickSlab();

        @Nullable Resource<Model> mossyStoneBrickSlabTop();

        @Nullable Resource<Model> mossyStoneBrickStairs();

        @Nullable Resource<Model> mossyStoneBrickStairsInner();

        @Nullable Resource<Model> mossyStoneBrickStairsOuter();

        @Nullable Resource<Model> mossyStoneBrickWallInventory();

        @Nullable Resource<Model> mossyStoneBrickWallPost();

        @Nullable Resource<Model> mossyStoneBrickWallSide();

        @Nullable Resource<Model> mossyStoneBrickWallSideTall();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> movingPiston();

        @Nullable Resource<Model> mud();

        @Nullable Resource<Model> mudBrickSlab();

        @Nullable Resource<Model> mudBrickSlabTop();

        @Nullable Resource<Model> mudBrickStairs();

        @Nullable Resource<Model> mudBrickStairsInner();

        @Nullable Resource<Model> mudBrickStairsOuter();

        @Nullable Resource<Model> mudBrickWallInventory();

        @Nullable Resource<Model> mudBrickWallPost();

        @Nullable Resource<Model> mudBrickWallSide();

        @Nullable Resource<Model> mudBrickWallSideTall();

        @Nullable Resource<Model> mudBricks();

        @Nullable Resource<Model> mudBricksNorthWestMirrored();

        @Nullable Resource<Model> muddyMangroveRoots();

        @Nullable Resource<Model> mushroomBlockInside();

        @Nullable Resource<Model> mushroomStem();

        @Nullable Resource<Model> mushroomStemInventory();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrickFenceInventory();

        @Nullable Resource<Model> netherBrickFencePost();

        @Nullable Resource<Model> netherBrickFenceSide();

        @Nullable Resource<Model> netherBrickSlab();

        @Nullable Resource<Model> netherBrickSlabTop();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherBrickStairsInner();

        @Nullable Resource<Model> netherBrickStairsOuter();

        @Nullable Resource<Model> netherBrickWallInventory();

        @Nullable Resource<Model> netherBrickWallPost();

        @Nullable Resource<Model> netherBrickWallSide();

        @Nullable Resource<Model> netherBrickWallSideTall();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherGoldOre();

        @Nullable Resource<Model> netherPortalEw();

        @Nullable Resource<Model> netherPortalNs();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherWartStage0();

        @Nullable Resource<Model> netherWartStage1();

        @Nullable Resource<Model> netherWartStage2();

        @Nullable Resource<Model> netheriteBlock();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakButtonInventory();

        @Nullable Resource<Model> oakButtonPressed();

        @Nullable Resource<Model> oakDoorBottomLeft();

        @Nullable Resource<Model> oakDoorBottomLeftOpen();

        @Nullable Resource<Model> oakDoorBottomRight();

        @Nullable Resource<Model> oakDoorBottomRightOpen();

        @Nullable Resource<Model> oakDoorTopLeft();

        @Nullable Resource<Model> oakDoorTopLeftOpen();

        @Nullable Resource<Model> oakDoorTopRight();

        @Nullable Resource<Model> oakDoorTopRightOpen();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakFenceGateOpen();

        @Nullable Resource<Model> oakFenceGateWall();

        @Nullable Resource<Model> oakFenceGateWallOpen();

        @Nullable Resource<Model> oakFenceInventory();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakFenceSide();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakLogHorizontal();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakPressurePlateDown();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakShelf();

        @Nullable Resource<Model> oakShelfCenter();

        @Nullable Resource<Model> oakShelfInventory();

        @Nullable Resource<Model> oakShelfLeft();

        @Nullable Resource<Model> oakShelfRight();

        @Nullable Resource<Model> oakShelfUnconnected();

        @Nullable Resource<Model> oakShelfUnpowered();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakSlabTop();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakStairsInner();

        @Nullable Resource<Model> oakStairsOuter();

        @Nullable Resource<Model> oakTrapdoorBottom();

        @Nullable Resource<Model> oakTrapdoorOpen();

        @Nullable Resource<Model> oakTrapdoorTop();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> observerOn();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ochreFroglight();

        @Nullable Resource<Model> ochreFroglightHorizontal();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeCandleCake();

        @Nullable Resource<Model> orangeCandleCakeLit();

        @Nullable Resource<Model> orangeCandleFourCandles();

        @Nullable Resource<Model> orangeCandleFourCandlesLit();

        @Nullable Resource<Model> orangeCandleOneCandle();

        @Nullable Resource<Model> orangeCandleOneCandleLit();

        @Nullable Resource<Model> orangeCandleThreeCandles();

        @Nullable Resource<Model> orangeCandleThreeCandlesLit();

        @Nullable Resource<Model> orangeCandleTwoCandles();

        @Nullable Resource<Model> orangeCandleTwoCandlesLit();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeConcrete();

        @Nullable Resource<Model> orangeConcretePowder();

        @Nullable Resource<Model> orangeGlazedTerracotta();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPaneNoside();

        @Nullable Resource<Model> orangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> orangeStainedGlassPanePost();

        @Nullable Resource<Model> orangeStainedGlassPaneSide();

        @Nullable Resource<Model> orangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> orangeTerracotta();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> orientableWithBottom();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedChiseledCopper();

        @Nullable Resource<Model> oxidizedCopper();

        @Nullable Resource<Model> oxidizedCopperBarsCap();

        @Nullable Resource<Model> oxidizedCopperBarsCapAlt();

        @Nullable Resource<Model> oxidizedCopperBarsPost();

        @Nullable Resource<Model> oxidizedCopperBarsPostEnds();

        @Nullable Resource<Model> oxidizedCopperBarsSide();

        @Nullable Resource<Model> oxidizedCopperBarsSideAlt();

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperBulbLit();

        @Nullable Resource<Model> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> oxidizedCopperBulbPowered();

        @Nullable Resource<Model> oxidizedCopperChain();

        @Nullable Resource<Model> oxidizedCopperChest();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopRight();

        @Nullable Resource<Model> oxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> oxidizedCopperGolemStatue();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperLantern();

        @Nullable Resource<Model> oxidizedCopperLanternHanging();

        @Nullable Resource<Model> oxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> oxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> oxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperSlabTop();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> oxidizedCutCopperStairsInner();

        @Nullable Resource<Model> oxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> oxidizedLightningRod();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> packedMud();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleHangingMossTip();

        @Nullable Resource<Model> paleMossBlock();

        @Nullable Resource<Model> paleMossCarpet();

        @Nullable Resource<Model> paleMossCarpetSideSmall();

        @Nullable Resource<Model> paleMossCarpetSideTall();

        @Nullable Resource<Model> paleOakButton();

        @Nullable Resource<Model> paleOakButtonInventory();

        @Nullable Resource<Model> paleOakButtonPressed();

        @Nullable Resource<Model> paleOakDoorBottomLeft();

        @Nullable Resource<Model> paleOakDoorBottomLeftOpen();

        @Nullable Resource<Model> paleOakDoorBottomRight();

        @Nullable Resource<Model> paleOakDoorBottomRightOpen();

        @Nullable Resource<Model> paleOakDoorTopLeft();

        @Nullable Resource<Model> paleOakDoorTopLeftOpen();

        @Nullable Resource<Model> paleOakDoorTopRight();

        @Nullable Resource<Model> paleOakDoorTopRightOpen();

        @Nullable Resource<Model> paleOakFenceGate();

        @Nullable Resource<Model> paleOakFenceGateOpen();

        @Nullable Resource<Model> paleOakFenceGateWall();

        @Nullable Resource<Model> paleOakFenceGateWallOpen();

        @Nullable Resource<Model> paleOakFenceInventory();

        @Nullable Resource<Model> paleOakFencePost();

        @Nullable Resource<Model> paleOakFenceSide();

        @Nullable Resource<Model> paleOakHangingSign();

        @Nullable Resource<Model> paleOakLeaves();

        @Nullable Resource<Model> paleOakLog();

        @Nullable Resource<Model> paleOakLogHorizontal();

        @Nullable Resource<Model> paleOakPlanks();

        @Nullable Resource<Model> paleOakPressurePlate();

        @Nullable Resource<Model> paleOakPressurePlateDown();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakShelf();

        @Nullable Resource<Model> paleOakShelfCenter();

        @Nullable Resource<Model> paleOakShelfInventory();

        @Nullable Resource<Model> paleOakShelfLeft();

        @Nullable Resource<Model> paleOakShelfRight();

        @Nullable Resource<Model> paleOakShelfUnconnected();

        @Nullable Resource<Model> paleOakShelfUnpowered();

        @Nullable Resource<Model> paleOakSign();

        @Nullable Resource<Model> paleOakSlab();

        @Nullable Resource<Model> paleOakSlabTop();

        @Nullable Resource<Model> paleOakStairs();

        @Nullable Resource<Model> paleOakStairsInner();

        @Nullable Resource<Model> paleOakStairsOuter();

        @Nullable Resource<Model> paleOakTrapdoorBottom();

        @Nullable Resource<Model> paleOakTrapdoorOpen();

        @Nullable Resource<Model> paleOakTrapdoorTop();

        @Nullable Resource<Model> paleOakWood();

        @Nullable Resource<Model> pearlescentFroglight();

        @Nullable Resource<Model> pearlescentFroglightHorizontal();

        @Nullable Resource<Model> peonyBottom();

        @Nullable Resource<Model> peonyTop();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> petrifiedOakSlabTop();

        @Nullable Resource<Model> pinkCandleCake();

        @Nullable Resource<Model> pinkCandleCakeLit();

        @Nullable Resource<Model> pinkCandleFourCandles();

        @Nullable Resource<Model> pinkCandleFourCandlesLit();

        @Nullable Resource<Model> pinkCandleOneCandle();

        @Nullable Resource<Model> pinkCandleOneCandleLit();

        @Nullable Resource<Model> pinkCandleThreeCandles();

        @Nullable Resource<Model> pinkCandleThreeCandlesLit();

        @Nullable Resource<Model> pinkCandleTwoCandles();

        @Nullable Resource<Model> pinkCandleTwoCandlesLit();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> pinkPetals1();

        @Nullable Resource<Model> pinkPetals2();

        @Nullable Resource<Model> pinkPetals3();

        @Nullable Resource<Model> pinkPetals4();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPaneNoside();

        @Nullable Resource<Model> pinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> pinkStainedGlassPanePost();

        @Nullable Resource<Model> pinkStainedGlassPaneSide();

        @Nullable Resource<Model> pinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pistonBase();

        @Nullable Resource<Model> pistonExtended();

        @Nullable Resource<Model> pistonHead();

        @Nullable Resource<Model> pistonHeadShort();

        @Nullable Resource<Model> pistonHeadShortSticky();

        @Nullable Resource<Model> pistonHeadSticky();

        @Nullable Resource<Model> pistonInventory();

        @Nullable Resource<Model> pitcherCropBottomStage0();

        @Nullable Resource<Model> pitcherCropBottomStage1();

        @Nullable Resource<Model> pitcherCropBottomStage2();

        @Nullable Resource<Model> pitcherCropBottomStage3();

        @Nullable Resource<Model> pitcherCropBottomStage4();

        @Nullable Resource<Model> pitcherCropTopStage0();

        @Nullable Resource<Model> pitcherCropTopStage1();

        @Nullable Resource<Model> pitcherCropTopStage2();

        @Nullable Resource<Model> pitcherCropTopStage3();

        @Nullable Resource<Model> pitcherCropTopStage4();

        @Nullable Resource<Model> pitcherPlantBottom();

        @Nullable Resource<Model> pitcherPlantTop();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> pointedDripstoneDownBase();

        @Nullable Resource<Model> pointedDripstoneDownFrustum();

        @Nullable Resource<Model> pointedDripstoneDownMiddle();

        @Nullable Resource<Model> pointedDripstoneDownTip();

        @Nullable Resource<Model> pointedDripstoneDownTipMerge();

        @Nullable Resource<Model> pointedDripstoneUpBase();

        @Nullable Resource<Model> pointedDripstoneUpFrustum();

        @Nullable Resource<Model> pointedDripstoneUpMiddle();

        @Nullable Resource<Model> pointedDripstoneUpTip();

        @Nullable Resource<Model> pointedDripstoneUpTipMerge();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedAndesiteSlab();

        @Nullable Resource<Model> polishedAndesiteSlabTop();

        @Nullable Resource<Model> polishedAndesiteStairs();

        @Nullable Resource<Model> polishedAndesiteStairsInner();

        @Nullable Resource<Model> polishedAndesiteStairsOuter();

        @Nullable Resource<Model> polishedBasalt();

        @Nullable Resource<Model> polishedBlackstone();

        @Nullable Resource<Model> polishedBlackstoneBrickSlab();

        @Nullable Resource<Model> polishedBlackstoneBrickSlabTop();

        @Nullable Resource<Model> polishedBlackstoneBrickStairs();

        @Nullable Resource<Model> polishedBlackstoneBrickStairsInner();

        @Nullable Resource<Model> polishedBlackstoneBrickStairsOuter();

        @Nullable Resource<Model> polishedBlackstoneBrickWallInventory();

        @Nullable Resource<Model> polishedBlackstoneBrickWallPost();

        @Nullable Resource<Model> polishedBlackstoneBrickWallSide();

        @Nullable Resource<Model> polishedBlackstoneBrickWallSideTall();

        @Nullable Resource<Model> polishedBlackstoneBricks();

        @Nullable Resource<Model> polishedBlackstoneButton();

        @Nullable Resource<Model> polishedBlackstoneButtonInventory();

        @Nullable Resource<Model> polishedBlackstoneButtonPressed();

        @Nullable Resource<Model> polishedBlackstonePressurePlate();

        @Nullable Resource<Model> polishedBlackstonePressurePlateDown();

        @Nullable Resource<Model> polishedBlackstoneSlab();

        @Nullable Resource<Model> polishedBlackstoneSlabTop();

        @Nullable Resource<Model> polishedBlackstoneStairs();

        @Nullable Resource<Model> polishedBlackstoneStairsInner();

        @Nullable Resource<Model> polishedBlackstoneStairsOuter();

        @Nullable Resource<Model> polishedBlackstoneWallInventory();

        @Nullable Resource<Model> polishedBlackstoneWallPost();

        @Nullable Resource<Model> polishedBlackstoneWallSide();

        @Nullable Resource<Model> polishedBlackstoneWallSideTall();

        @Nullable Resource<Model> polishedDeepslate();

        @Nullable Resource<Model> polishedDeepslateSlab();

        @Nullable Resource<Model> polishedDeepslateSlabTop();

        @Nullable Resource<Model> polishedDeepslateStairs();

        @Nullable Resource<Model> polishedDeepslateStairsInner();

        @Nullable Resource<Model> polishedDeepslateStairsOuter();

        @Nullable Resource<Model> polishedDeepslateWallInventory();

        @Nullable Resource<Model> polishedDeepslateWallPost();

        @Nullable Resource<Model> polishedDeepslateWallSide();

        @Nullable Resource<Model> polishedDeepslateWallSideTall();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedDioriteSlab();

        @Nullable Resource<Model> polishedDioriteSlabTop();

        @Nullable Resource<Model> polishedDioriteStairs();

        @Nullable Resource<Model> polishedDioriteStairsInner();

        @Nullable Resource<Model> polishedDioriteStairsOuter();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> polishedGraniteSlab();

        @Nullable Resource<Model> polishedGraniteSlabTop();

        @Nullable Resource<Model> polishedGraniteStairs();

        @Nullable Resource<Model> polishedGraniteStairsInner();

        @Nullable Resource<Model> polishedGraniteStairsOuter();

        @Nullable Resource<Model> polishedTuff();

        @Nullable Resource<Model> polishedTuffSlab();

        @Nullable Resource<Model> polishedTuffSlabTop();

        @Nullable Resource<Model> polishedTuffStairs();

        @Nullable Resource<Model> polishedTuffStairsInner();

        @Nullable Resource<Model> polishedTuffStairsOuter();

        @Nullable Resource<Model> polishedTuffWallInventory();

        @Nullable Resource<Model> polishedTuffWallPost();

        @Nullable Resource<Model> polishedTuffWallSide();

        @Nullable Resource<Model> polishedTuffWallSideTall();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> pottedAcaciaSapling();

        @Nullable Resource<Model> pottedAllium();

        @Nullable Resource<Model> pottedAzaleaBush();

        @Nullable Resource<Model> pottedAzureBluet();

        @Nullable Resource<Model> pottedBamboo();

        @Nullable Resource<Model> pottedBirchSapling();

        @Nullable Resource<Model> pottedBlueOrchid();

        @Nullable Resource<Model> pottedBrownMushroom();

        @Nullable Resource<Model> pottedCactus();

        @Nullable Resource<Model> pottedCherrySapling();

        @Nullable Resource<Model> pottedClosedEyeblossom();

        @Nullable Resource<Model> pottedCornflower();

        @Nullable Resource<Model> pottedCrimsonFungus();

        @Nullable Resource<Model> pottedCrimsonRoots();

        @Nullable Resource<Model> pottedDandelion();

        @Nullable Resource<Model> pottedDarkOakSapling();

        @Nullable Resource<Model> pottedDeadBush();

        @Nullable Resource<Model> pottedFern();

        @Nullable Resource<Model> pottedFloweringAzaleaBush();

        @Nullable Resource<Model> pottedJungleSapling();

        @Nullable Resource<Model> pottedLilyOfTheValley();

        @Nullable Resource<Model> pottedMangrovePropagule();

        @Nullable Resource<Model> pottedOakSapling();

        @Nullable Resource<Model> pottedOpenEyeblossom();

        @Nullable Resource<Model> pottedOrangeTulip();

        @Nullable Resource<Model> pottedOxeyeDaisy();

        @Nullable Resource<Model> pottedPaleOakSapling();

        @Nullable Resource<Model> pottedPinkTulip();

        @Nullable Resource<Model> pottedPoppy();

        @Nullable Resource<Model> pottedRedMushroom();

        @Nullable Resource<Model> pottedRedTulip();

        @Nullable Resource<Model> pottedSpruceSapling();

        @Nullable Resource<Model> pottedTorchflower();

        @Nullable Resource<Model> pottedWarpedFungus();

        @Nullable Resource<Model> pottedWarpedRoots();

        @Nullable Resource<Model> pottedWhiteTulip();

        @Nullable Resource<Model> pottedWitherRose();

        @Nullable Resource<Model> powderSnow();

        @Nullable Resource<Model> powderSnowCauldronFull();

        @Nullable Resource<Model> powderSnowCauldronLevel1();

        @Nullable Resource<Model> powderSnowCauldronLevel2();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> poweredRailOn();

        @Nullable Resource<Model> poweredRailOnRaisedNe();

        @Nullable Resource<Model> poweredRailOnRaisedSw();

        @Nullable Resource<Model> poweredRailRaisedNe();

        @Nullable Resource<Model> poweredRailRaisedSw();

        @Nullable Resource<Model> pressurePlateDown();

        @Nullable Resource<Model> pressurePlateUp();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBrickSlab();

        @Nullable Resource<Model> prismarineBrickSlabTop();

        @Nullable Resource<Model> prismarineBrickStairs();

        @Nullable Resource<Model> prismarineBrickStairsInner();

        @Nullable Resource<Model> prismarineBrickStairsOuter();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineSlab();

        @Nullable Resource<Model> prismarineSlabTop();

        @Nullable Resource<Model> prismarineStairs();

        @Nullable Resource<Model> prismarineStairsInner();

        @Nullable Resource<Model> prismarineStairsOuter();

        @Nullable Resource<Model> prismarineWallInventory();

        @Nullable Resource<Model> prismarineWallPost();

        @Nullable Resource<Model> prismarineWallSide();

        @Nullable Resource<Model> prismarineWallSideTall();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinStemStage0();

        @Nullable Resource<Model> pumpkinStemStage1();

        @Nullable Resource<Model> pumpkinStemStage2();

        @Nullable Resource<Model> pumpkinStemStage3();

        @Nullable Resource<Model> pumpkinStemStage4();

        @Nullable Resource<Model> pumpkinStemStage5();

        @Nullable Resource<Model> pumpkinStemStage6();

        @Nullable Resource<Model> pumpkinStemStage7();

        @Nullable Resource<Model> purpleCandleCake();

        @Nullable Resource<Model> purpleCandleCakeLit();

        @Nullable Resource<Model> purpleCandleFourCandles();

        @Nullable Resource<Model> purpleCandleFourCandlesLit();

        @Nullable Resource<Model> purpleCandleOneCandle();

        @Nullable Resource<Model> purpleCandleOneCandleLit();

        @Nullable Resource<Model> purpleCandleThreeCandles();

        @Nullable Resource<Model> purpleCandleThreeCandlesLit();

        @Nullable Resource<Model> purpleCandleTwoCandles();

        @Nullable Resource<Model> purpleCandleTwoCandlesLit();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleConcrete();

        @Nullable Resource<Model> purpleConcretePowder();

        @Nullable Resource<Model> purpleGlazedTerracotta();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPaneNoside();

        @Nullable Resource<Model> purpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> purpleStainedGlassPanePost();

        @Nullable Resource<Model> purpleStainedGlassPaneSide();

        @Nullable Resource<Model> purpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> purpleTerracotta();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurPillar();

        @Nullable Resource<Model> purpurPillarHorizontal();

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurSlabTop();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> purpurStairsInner();

        @Nullable Resource<Model> purpurStairsOuter();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzBricks();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> quartzPillarHorizontal();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzSlabTop();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> quartzStairsInner();

        @Nullable Resource<Model> quartzStairsOuter();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> railCorner();

        @Nullable Resource<Model> railCurved();

        @Nullable Resource<Model> railFlat();

        @Nullable Resource<Model> railRaisedNe();

        @Nullable Resource<Model> railRaisedSw();

        @Nullable Resource<Model> rawCopperBlock();

        @Nullable Resource<Model> rawGoldBlock();

        @Nullable Resource<Model> rawIronBlock();

        @Nullable Resource<Model> redCandleCake();

        @Nullable Resource<Model> redCandleCakeLit();

        @Nullable Resource<Model> redCandleFourCandles();

        @Nullable Resource<Model> redCandleFourCandlesLit();

        @Nullable Resource<Model> redCandleOneCandle();

        @Nullable Resource<Model> redCandleOneCandleLit();

        @Nullable Resource<Model> redCandleThreeCandles();

        @Nullable Resource<Model> redCandleThreeCandlesLit();

        @Nullable Resource<Model> redCandleTwoCandles();

        @Nullable Resource<Model> redCandleTwoCandlesLit();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redMushroomBlockInventory();

        @Nullable Resource<Model> redNetherBrickSlab();

        @Nullable Resource<Model> redNetherBrickSlabTop();

        @Nullable Resource<Model> redNetherBrickStairs();

        @Nullable Resource<Model> redNetherBrickStairsInner();

        @Nullable Resource<Model> redNetherBrickStairsOuter();

        @Nullable Resource<Model> redNetherBrickWallInventory();

        @Nullable Resource<Model> redNetherBrickWallPost();

        @Nullable Resource<Model> redNetherBrickWallSide();

        @Nullable Resource<Model> redNetherBrickWallSideTall();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneSlabTop();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redSandstoneStairsInner();

        @Nullable Resource<Model> redSandstoneStairsOuter();

        @Nullable Resource<Model> redSandstoneWallInventory();

        @Nullable Resource<Model> redSandstoneWallPost();

        @Nullable Resource<Model> redSandstoneWallSide();

        @Nullable Resource<Model> redSandstoneWallSideTall();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPaneNoside();

        @Nullable Resource<Model> redStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> redStainedGlassPanePost();

        @Nullable Resource<Model> redStainedGlassPaneSide();

        @Nullable Resource<Model> redStainedGlassPaneSideAlt();

        @Nullable Resource<Model> redTerracotta();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneDustDot();

        @Nullable Resource<Model> redstoneDustSide();

        @Nullable Resource<Model> redstoneDustSide0();

        @Nullable Resource<Model> redstoneDustSide1();

        @Nullable Resource<Model> redstoneDustSideAlt();

        @Nullable Resource<Model> redstoneDustSideAlt0();

        @Nullable Resource<Model> redstoneDustSideAlt1();

        @Nullable Resource<Model> redstoneDustUp();

        @Nullable Resource<Model> redstoneLamp();

        @Nullable Resource<Model> redstoneLampOn();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> redstoneTorchOff();

        @Nullable Resource<Model> redstoneWallTorch();

        @Nullable Resource<Model> redstoneWallTorchOff();

        @Nullable Resource<Model> reinforcedDeepslate();

        @Nullable Resource<Model> repeater1tick();

        @Nullable Resource<Model> repeater1tickLocked();

        @Nullable Resource<Model> repeater1tickOn();

        @Nullable Resource<Model> repeater1tickOnLocked();

        @Nullable Resource<Model> repeater2tick();

        @Nullable Resource<Model> repeater2tickLocked();

        @Nullable Resource<Model> repeater2tickOn();

        @Nullable Resource<Model> repeater2tickOnLocked();

        @Nullable Resource<Model> repeater3tick();

        @Nullable Resource<Model> repeater3tickLocked();

        @Nullable Resource<Model> repeater3tickOn();

        @Nullable Resource<Model> repeater3tickOnLocked();

        @Nullable Resource<Model> repeater4tick();

        @Nullable Resource<Model> repeater4tickLocked();

        @Nullable Resource<Model> repeater4tickOn();

        @Nullable Resource<Model> repeater4tickOnLocked();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> repeatingCommandBlockConditional();

        @Nullable Resource<Model> resinBlock();

        @Nullable Resource<Model> resinBrickSlab();

        @Nullable Resource<Model> resinBrickSlabTop();

        @Nullable Resource<Model> resinBrickStairs();

        @Nullable Resource<Model> resinBrickStairsInner();

        @Nullable Resource<Model> resinBrickStairsOuter();

        @Nullable Resource<Model> resinBrickWallInventory();

        @Nullable Resource<Model> resinBrickWallPost();

        @Nullable Resource<Model> resinBrickWallSide();

        @Nullable Resource<Model> resinBrickWallSideTall();

        @Nullable Resource<Model> resinBricks();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> respawnAnchor0();

        @Nullable Resource<Model> respawnAnchor1();

        @Nullable Resource<Model> respawnAnchor2();

        @Nullable Resource<Model> respawnAnchor3();

        @Nullable Resource<Model> respawnAnchor4();

        @Nullable Resource<Model> rootedDirt();

        @Nullable Resource<Model> roseBushBottom();

        @Nullable Resource<Model> roseBushTop();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneSlabTop();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> sandstoneStairsInner();

        @Nullable Resource<Model> sandstoneStairsOuter();

        @Nullable Resource<Model> sandstoneWallInventory();

        @Nullable Resource<Model> sandstoneWallPost();

        @Nullable Resource<Model> sandstoneWallSide();

        @Nullable Resource<Model> sandstoneWallSideTall();

        @Nullable Resource<Model> scaffoldingStable();

        @Nullable Resource<Model> scaffoldingUnstable();

        @Nullable Resource<Model> sculk();

        @Nullable Resource<Model> sculkCatalyst();

        @Nullable Resource<Model> sculkCatalystBloom();

        @Nullable Resource<Model> sculkMirrored();

        @Nullable Resource<Model> sculkSensor();

        @Nullable Resource<Model> sculkSensorActive();

        @Nullable Resource<Model> sculkSensorInactive();

        @Nullable Resource<Model> sculkShrieker();

        @Nullable Resource<Model> sculkShriekerCanSummon();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> shortDryGrass();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shroomlight();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> skull();

        @Nullable Resource<Model> slab();

        @Nullable Resource<Model> slabTop();

        @Nullable Resource<Model> slightlyCrackedTurtleEgg();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleafBottom();

        @Nullable Resource<Model> smallDripleafTop();

        @Nullable Resource<Model> smithingTable();

        @Nullable Resource<Model> smoker();

        @Nullable Resource<Model> smokerOn();

        @Nullable Resource<Model> smoothBasalt();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothQuartzSlab();

        @Nullable Resource<Model> smoothQuartzSlabTop();

        @Nullable Resource<Model> smoothQuartzStairs();

        @Nullable Resource<Model> smoothQuartzStairsInner();

        @Nullable Resource<Model> smoothQuartzStairsOuter();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothRedSandstoneSlab();

        @Nullable Resource<Model> smoothRedSandstoneSlabTop();

        @Nullable Resource<Model> smoothRedSandstoneStairs();

        @Nullable Resource<Model> smoothRedSandstoneStairsInner();

        @Nullable Resource<Model> smoothRedSandstoneStairsOuter();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothSandstoneSlab();

        @Nullable Resource<Model> smoothSandstoneSlabTop();

        @Nullable Resource<Model> smoothSandstoneStairs();

        @Nullable Resource<Model> smoothSandstoneStairsInner();

        @Nullable Resource<Model> smoothSandstoneStairsOuter();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> smoothStoneSlabDouble();

        @Nullable Resource<Model> smoothStoneSlabTop();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferEggNotCracked();

        @Nullable Resource<Model> snifferEggSlightlyCracked();

        @Nullable Resource<Model> snifferEggVeryCracked();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowHeight10();

        @Nullable Resource<Model> snowHeight12();

        @Nullable Resource<Model> snowHeight14();

        @Nullable Resource<Model> snowHeight2();

        @Nullable Resource<Model> snowHeight4();

        @Nullable Resource<Model> snowHeight6();

        @Nullable Resource<Model> snowHeight8();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulFireFloor0();

        @Nullable Resource<Model> soulFireFloor1();

        @Nullable Resource<Model> soulFireSide0();

        @Nullable Resource<Model> soulFireSide1();

        @Nullable Resource<Model> soulFireSideAlt0();

        @Nullable Resource<Model> soulFireSideAlt1();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulLanternHanging();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> soulSoil();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> soulWallTorch();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> sporeBlossom();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceButtonInventory();

        @Nullable Resource<Model> spruceButtonPressed();

        @Nullable Resource<Model> spruceDoorBottomLeft();

        @Nullable Resource<Model> spruceDoorBottomLeftOpen();

        @Nullable Resource<Model> spruceDoorBottomRight();

        @Nullable Resource<Model> spruceDoorBottomRightOpen();

        @Nullable Resource<Model> spruceDoorTopLeft();

        @Nullable Resource<Model> spruceDoorTopLeftOpen();

        @Nullable Resource<Model> spruceDoorTopRight();

        @Nullable Resource<Model> spruceDoorTopRightOpen();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceFenceGateOpen();

        @Nullable Resource<Model> spruceFenceGateWall();

        @Nullable Resource<Model> spruceFenceGateWallOpen();

        @Nullable Resource<Model> spruceFenceInventory();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceFenceSide();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceLogHorizontal();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> sprucePressurePlateDown();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceShelf();

        @Nullable Resource<Model> spruceShelfCenter();

        @Nullable Resource<Model> spruceShelfInventory();

        @Nullable Resource<Model> spruceShelfLeft();

        @Nullable Resource<Model> spruceShelfRight();

        @Nullable Resource<Model> spruceShelfUnconnected();

        @Nullable Resource<Model> spruceShelfUnpowered();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceSlabTop();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceStairsInner();

        @Nullable Resource<Model> spruceStairsOuter();

        @Nullable Resource<Model> spruceTrapdoorBottom();

        @Nullable Resource<Model> spruceTrapdoorOpen();

        @Nullable Resource<Model> spruceTrapdoorTop();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> stairs();

        @Nullable Resource<Model> stemFruit();

        @Nullable Resource<Model> stemGrowth0();

        @Nullable Resource<Model> stemGrowth1();

        @Nullable Resource<Model> stemGrowth2();

        @Nullable Resource<Model> stemGrowth3();

        @Nullable Resource<Model> stemGrowth4();

        @Nullable Resource<Model> stemGrowth5();

        @Nullable Resource<Model> stemGrowth6();

        @Nullable Resource<Model> stemGrowth7();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stickyPistonInventory();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickSlabTop();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBrickStairsInner();

        @Nullable Resource<Model> stoneBrickStairsOuter();

        @Nullable Resource<Model> stoneBrickWallInventory();

        @Nullable Resource<Model> stoneBrickWallPost();

        @Nullable Resource<Model> stoneBrickWallSide();

        @Nullable Resource<Model> stoneBrickWallSideTall();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneButtonInventory();

        @Nullable Resource<Model> stoneButtonPressed();

        @Nullable Resource<Model> stoneMirrored();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stonePressurePlateDown();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneSlabTop();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneStairsInner();

        @Nullable Resource<Model> stoneStairsOuter();

        @Nullable Resource<Model> stonecutter();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaLogHorizontal();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> strippedBambooBlockX();

        @Nullable Resource<Model> strippedBambooBlockY();

        @Nullable Resource<Model> strippedBambooBlockZ();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchLogHorizontal();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryLogX();

        @Nullable Resource<Model> strippedCherryLogY();

        @Nullable Resource<Model> strippedCherryLogZ();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> strippedCrimsonHyphae();

        @Nullable Resource<Model> strippedCrimsonStem();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakLogHorizontal();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleLogHorizontal();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedMangroveLog();

        @Nullable Resource<Model> strippedMangroveLogHorizontal();

        @Nullable Resource<Model> strippedMangroveWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakLogHorizontal();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedPaleOakLog();

        @Nullable Resource<Model> strippedPaleOakLogHorizontal();

        @Nullable Resource<Model> strippedPaleOakWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceLogHorizontal();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> strippedWarpedHyphae();

        @Nullable Resource<Model> strippedWarpedStem();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureBlockCorner();

        @Nullable Resource<Model> structureBlockData();

        @Nullable Resource<Model> structureBlockLoad();

        @Nullable Resource<Model> structureBlockSave();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflowerBottom();

        @Nullable Resource<Model> sunflowerTop();

        @Nullable Resource<Model> suspiciousGravel0();

        @Nullable Resource<Model> suspiciousGravel1();

        @Nullable Resource<Model> suspiciousGravel2();

        @Nullable Resource<Model> suspiciousGravel3();

        @Nullable Resource<Model> suspiciousSand0();

        @Nullable Resource<Model> suspiciousSand1();

        @Nullable Resource<Model> suspiciousSand2();

        @Nullable Resource<Model> suspiciousSand3();

        @Nullable Resource<Model> sweetBerryBushStage0();

        @Nullable Resource<Model> sweetBerryBushStage1();

        @Nullable Resource<Model> sweetBerryBushStage2();

        @Nullable Resource<Model> sweetBerryBushStage3();

        @Nullable Resource<Model> tallDryGrass();

        @Nullable Resource<Model> tallGrassBottom();

        @Nullable Resource<Model> tallGrassTop();

        @Nullable Resource<Model> tallSeagrassBottom();

        @Nullable Resource<Model> tallSeagrassTop();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateAnvil();

        @Nullable Resource<Model> templateAzalea();

        @Nullable Resource<Model> templateBarsCap();

        @Nullable Resource<Model> templateBarsCapAlt();

        @Nullable Resource<Model> templateBarsPost();

        @Nullable Resource<Model> templateBarsPostEnds();

        @Nullable Resource<Model> templateBarsSide();

        @Nullable Resource<Model> templateBarsSideAlt();

        @Nullable Resource<Model> templateCakeWithCandle();

        @Nullable Resource<Model> templateCampfire();

        @Nullable Resource<Model> templateCandle();

        @Nullable Resource<Model> templateCauldronFull();

        @Nullable Resource<Model> templateCauldronLevel1();

        @Nullable Resource<Model> templateCauldronLevel2();

        @Nullable Resource<Model> templateChain();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> templateChorusFlower();

        @Nullable Resource<Model> templateCommandBlock();

        @Nullable Resource<Model> templateCustomFenceGate();

        @Nullable Resource<Model> templateCustomFenceGateOpen();

        @Nullable Resource<Model> templateCustomFenceGateWall();

        @Nullable Resource<Model> templateCustomFenceGateWallOpen();

        @Nullable Resource<Model> templateDaylightDetector();

        @Nullable Resource<Model> templateFarmland();

        @Nullable Resource<Model> templateFenceGate();

        @Nullable Resource<Model> templateFenceGateOpen();

        @Nullable Resource<Model> templateFenceGateWall();

        @Nullable Resource<Model> templateFenceGateWallOpen();

        @Nullable Resource<Model> templateFireFloor();

        @Nullable Resource<Model> templateFireSide();

        @Nullable Resource<Model> templateFireSideAlt();

        @Nullable Resource<Model> templateFireUp();

        @Nullable Resource<Model> templateFireUpAlt();

        @Nullable Resource<Model> templateFourCandles();

        @Nullable Resource<Model> templateFourTurtleEggs();

        @Nullable Resource<Model> templateGlassPaneNoside();

        @Nullable Resource<Model> templateGlassPaneNosideAlt();

        @Nullable Resource<Model> templateGlassPanePost();

        @Nullable Resource<Model> templateGlassPaneSide();

        @Nullable Resource<Model> templateGlassPaneSideAlt();

        @Nullable Resource<Model> templateGlazedTerracotta();

        @Nullable Resource<Model> templateHangingLantern();

        @Nullable Resource<Model> templateItemFrame();

        @Nullable Resource<Model> templateItemFrameMap();

        @Nullable Resource<Model> templateLantern();

        @Nullable Resource<Model> templateLeafLitter1();

        @Nullable Resource<Model> templateLeafLitter2();

        @Nullable Resource<Model> templateLeafLitter3();

        @Nullable Resource<Model> templateLeafLitter4();

        @Nullable Resource<Model> templateLightningRod();

        @Nullable Resource<Model> templateOrientableTrapdoorBottom();

        @Nullable Resource<Model> templateOrientableTrapdoorOpen();

        @Nullable Resource<Model> templateOrientableTrapdoorTop();

        @Nullable Resource<Model> templatePiston();

        @Nullable Resource<Model> templatePistonHead();

        @Nullable Resource<Model> templatePistonHeadShort();

        @Nullable Resource<Model> templatePottedAzaleaBush();

        @Nullable Resource<Model> templateRailRaisedNe();

        @Nullable Resource<Model> templateRailRaisedSw();

        @Nullable Resource<Model> templateRedstoneTorch();

        @Nullable Resource<Model> templateRedstoneTorchWall();

        @Nullable Resource<Model> templateSculkShrieker();

        @Nullable Resource<Model> templateSeagrass();

        @Nullable Resource<Model> templateShelfBody();

        @Nullable Resource<Model> templateShelfCenter();

        @Nullable Resource<Model> templateShelfInventory();

        @Nullable Resource<Model> templateShelfLeft();

        @Nullable Resource<Model> templateShelfRight();

        @Nullable Resource<Model> templateShelfUnconnected();

        @Nullable Resource<Model> templateShelfUnpowered();

        @Nullable Resource<Model> templateSingleFace();

        @Nullable Resource<Model> templateThreeCandles();

        @Nullable Resource<Model> templateThreeTurtleEggs();

        @Nullable Resource<Model> templateTorch();

        @Nullable Resource<Model> templateTorchUnlit();

        @Nullable Resource<Model> templateTorchWall();

        @Nullable Resource<Model> templateTorchWallUnlit();

        @Nullable Resource<Model> templateTrapdoorBottom();

        @Nullable Resource<Model> templateTrapdoorOpen();

        @Nullable Resource<Model> templateTrapdoorTop();

        @Nullable Resource<Model> templateTurtleEgg();

        @Nullable Resource<Model> templateTwoCandles();

        @Nullable Resource<Model> templateTwoTurtleEggs();

        @Nullable Resource<Model> templateVault();

        @Nullable Resource<Model> templateWallPost();

        @Nullable Resource<Model> templateWallSide();

        @Nullable Resource<Model> templateWallSideTall();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> testBlockAccept();

        @Nullable Resource<Model> testBlockFail();

        @Nullable Resource<Model> testBlockLog();

        @Nullable Resource<Model> testBlockStart();

        @Nullable Resource<Model> testInstanceBlock();

        @Nullable Resource<Model> thinBlock();

        @Nullable Resource<Model> threeDeadSeaPickles();

        @Nullable Resource<Model> threeSeaPickles();

        @Nullable Resource<Model> threeSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> threeTurtleEggs();

        @Nullable Resource<Model> threeVeryCrackedTurtleEggs();

        @Nullable Resource<Model> tintedCross();

        @Nullable Resource<Model> tintedFlowerPotCross();

        @Nullable Resource<Model> tintedGlass();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerCropStage0();

        @Nullable Resource<Model> torchflowerCropStage1();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialSpawner();

        @Nullable Resource<Model> trialSpawnerActive();

        @Nullable Resource<Model> trialSpawnerActiveOminous();

        @Nullable Resource<Model> trialSpawnerEjectingReward();

        @Nullable Resource<Model> trialSpawnerEjectingRewardOminous();

        @Nullable Resource<Model> trialSpawnerInactiveOminous();

        @Nullable Resource<Model> tripwireAttachedN();

        @Nullable Resource<Model> tripwireAttachedNe();

        @Nullable Resource<Model> tripwireAttachedNs();

        @Nullable Resource<Model> tripwireAttachedNse();

        @Nullable Resource<Model> tripwireAttachedNsew();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tripwireHookAttached();

        @Nullable Resource<Model> tripwireHookAttachedOn();

        @Nullable Resource<Model> tripwireHookOn();

        @Nullable Resource<Model> tripwireN();

        @Nullable Resource<Model> tripwireNe();

        @Nullable Resource<Model> tripwireNs();

        @Nullable Resource<Model> tripwireNse();

        @Nullable Resource<Model> tripwireNsew();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralBlock();

        @Nullable Resource<Model> tubeCoralFan();

        @Nullable Resource<Model> tubeCoralWallFan();

        @Nullable Resource<Model> tuff();

        @Nullable Resource<Model> tuffBrickSlab();

        @Nullable Resource<Model> tuffBrickSlabTop();

        @Nullable Resource<Model> tuffBrickStairs();

        @Nullable Resource<Model> tuffBrickStairsInner();

        @Nullable Resource<Model> tuffBrickStairsOuter();

        @Nullable Resource<Model> tuffBrickWallInventory();

        @Nullable Resource<Model> tuffBrickWallPost();

        @Nullable Resource<Model> tuffBrickWallSide();

        @Nullable Resource<Model> tuffBrickWallSideTall();

        @Nullable Resource<Model> tuffBricks();

        @Nullable Resource<Model> tuffSlab();

        @Nullable Resource<Model> tuffSlabTop();

        @Nullable Resource<Model> tuffStairs();

        @Nullable Resource<Model> tuffStairsInner();

        @Nullable Resource<Model> tuffStairsOuter();

        @Nullable Resource<Model> tuffWallInventory();

        @Nullable Resource<Model> tuffWallPost();

        @Nullable Resource<Model> tuffWallSide();

        @Nullable Resource<Model> tuffWallSideTall();

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> twistingVinesPlant();

        @Nullable Resource<Model> twoDeadSeaPickles();

        @Nullable Resource<Model> twoSeaPickles();

        @Nullable Resource<Model> twoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> twoTurtleEggs();

        @Nullable Resource<Model> twoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> vault();

        @Nullable Resource<Model> vaultActive();

        @Nullable Resource<Model> vaultActiveOminous();

        @Nullable Resource<Model> vaultEjectingReward();

        @Nullable Resource<Model> vaultEjectingRewardOminous();

        @Nullable Resource<Model> vaultOminous();

        @Nullable Resource<Model> vaultUnlocking();

        @Nullable Resource<Model> vaultUnlockingOminous();

        @Nullable Resource<Model> verdantFroglight();

        @Nullable Resource<Model> verdantFroglightHorizontal();

        @Nullable Resource<Model> veryCrackedTurtleEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wallInventory();

        @Nullable Resource<Model> wallTorch();

        @Nullable Resource<Model> warpedButton();

        @Nullable Resource<Model> warpedButtonInventory();

        @Nullable Resource<Model> warpedButtonPressed();

        @Nullable Resource<Model> warpedDoorBottomLeft();

        @Nullable Resource<Model> warpedDoorBottomLeftOpen();

        @Nullable Resource<Model> warpedDoorBottomRight();

        @Nullable Resource<Model> warpedDoorBottomRightOpen();

        @Nullable Resource<Model> warpedDoorTopLeft();

        @Nullable Resource<Model> warpedDoorTopLeftOpen();

        @Nullable Resource<Model> warpedDoorTopRight();

        @Nullable Resource<Model> warpedDoorTopRightOpen();

        @Nullable Resource<Model> warpedFenceGate();

        @Nullable Resource<Model> warpedFenceGateOpen();

        @Nullable Resource<Model> warpedFenceGateWall();

        @Nullable Resource<Model> warpedFenceGateWallOpen();

        @Nullable Resource<Model> warpedFenceInventory();

        @Nullable Resource<Model> warpedFencePost();

        @Nullable Resource<Model> warpedFenceSide();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedHyphae();

        @Nullable Resource<Model> warpedNylium();

        @Nullable Resource<Model> warpedPlanks();

        @Nullable Resource<Model> warpedPressurePlate();

        @Nullable Resource<Model> warpedPressurePlateDown();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedShelf();

        @Nullable Resource<Model> warpedShelfCenter();

        @Nullable Resource<Model> warpedShelfInventory();

        @Nullable Resource<Model> warpedShelfLeft();

        @Nullable Resource<Model> warpedShelfRight();

        @Nullable Resource<Model> warpedShelfUnconnected();

        @Nullable Resource<Model> warpedShelfUnpowered();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> warpedSlab();

        @Nullable Resource<Model> warpedSlabTop();

        @Nullable Resource<Model> warpedStairs();

        @Nullable Resource<Model> warpedStairsInner();

        @Nullable Resource<Model> warpedStairsOuter();

        @Nullable Resource<Model> warpedStem();

        @Nullable Resource<Model> warpedTrapdoorBottom();

        @Nullable Resource<Model> warpedTrapdoorOpen();

        @Nullable Resource<Model> warpedTrapdoorTop();

        @Nullable Resource<Model> warpedWartBlock();

        @Nullable Resource<Model> water();

        @Nullable Resource<Model> waterCauldronFull();

        @Nullable Resource<Model> waterCauldronLevel1();

        @Nullable Resource<Model> waterCauldronLevel2();

        @Nullable Resource<Model> weatheredChiseledCopper();

        @Nullable Resource<Model> weatheredCopper();

        @Nullable Resource<Model> weatheredCopperBarsCap();

        @Nullable Resource<Model> weatheredCopperBarsCapAlt();

        @Nullable Resource<Model> weatheredCopperBarsPost();

        @Nullable Resource<Model> weatheredCopperBarsPostEnds();

        @Nullable Resource<Model> weatheredCopperBarsSide();

        @Nullable Resource<Model> weatheredCopperBarsSideAlt();

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperBulbLit();

        @Nullable Resource<Model> weatheredCopperBulbLitPowered();

        @Nullable Resource<Model> weatheredCopperBulbPowered();

        @Nullable Resource<Model> weatheredCopperChain();

        @Nullable Resource<Model> weatheredCopperChest();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorBottomRight();

        @Nullable Resource<Model> weatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopLeft();

        @Nullable Resource<Model> weatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopRight();

        @Nullable Resource<Model> weatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> weatheredCopperGolemStatue();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperLantern();

        @Nullable Resource<Model> weatheredCopperLanternHanging();

        @Nullable Resource<Model> weatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> weatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> weatheredCopperTrapdoorTop();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperSlabTop();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weatheredCutCopperStairsInner();

        @Nullable Resource<Model> weatheredCutCopperStairsOuter();

        @Nullable Resource<Model> weatheredLightningRod();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> weepingVinesPlant();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheatStage0();

        @Nullable Resource<Model> wheatStage1();

        @Nullable Resource<Model> wheatStage2();

        @Nullable Resource<Model> wheatStage3();

        @Nullable Resource<Model> wheatStage4();

        @Nullable Resource<Model> wheatStage5();

        @Nullable Resource<Model> wheatStage6();

        @Nullable Resource<Model> wheatStage7();

        @Nullable Resource<Model> whiteCandleCake();

        @Nullable Resource<Model> whiteCandleCakeLit();

        @Nullable Resource<Model> whiteCandleFourCandles();

        @Nullable Resource<Model> whiteCandleFourCandlesLit();

        @Nullable Resource<Model> whiteCandleOneCandle();

        @Nullable Resource<Model> whiteCandleOneCandleLit();

        @Nullable Resource<Model> whiteCandleThreeCandles();

        @Nullable Resource<Model> whiteCandleThreeCandlesLit();

        @Nullable Resource<Model> whiteCandleTwoCandles();

        @Nullable Resource<Model> whiteCandleTwoCandlesLit();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPaneNoside();

        @Nullable Resource<Model> whiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> whiteStainedGlassPanePost();

        @Nullable Resource<Model> whiteStainedGlassPaneSide();

        @Nullable Resource<Model> whiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> wildflowers1();

        @Nullable Resource<Model> wildflowers2();

        @Nullable Resource<Model> wildflowers3();

        @Nullable Resource<Model> wildflowers4();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> yellowCandleCake();

        @Nullable Resource<Model> yellowCandleCakeLit();

        @Nullable Resource<Model> yellowCandleFourCandles();

        @Nullable Resource<Model> yellowCandleFourCandlesLit();

        @Nullable Resource<Model> yellowCandleOneCandle();

        @Nullable Resource<Model> yellowCandleOneCandleLit();

        @Nullable Resource<Model> yellowCandleThreeCandles();

        @Nullable Resource<Model> yellowCandleThreeCandlesLit();

        @Nullable Resource<Model> yellowCandleTwoCandles();

        @Nullable Resource<Model> yellowCandleTwoCandlesLit();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaChestBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allaySpawnEgg();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBud();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> amethystShard();

        @Nullable Resource<Model> anglerPotterySherd();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> archerPotterySherd();

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> armadilloSpawnEgg();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> armsUpPotterySherd();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> axolotlBucket();

        @Nullable Resource<Model> axolotlSpawnEgg();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> bamboo();

        @Nullable Resource<Model> bambooChestRaft();

        @Nullable Resource<Model> bambooDoor();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooRaft();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beeSpawnEgg();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> bell();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchChestBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> blackBed();

        @Nullable Resource<Model> blackBundle();

        @Nullable Resource<Model> blackBundleOpenBack();

        @Nullable Resource<Model> blackBundleOpenFront();

        @Nullable Resource<Model> blackCandle();

        @Nullable Resource<Model> blackDye();

        @Nullable Resource<Model> blackHarness();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> bladePotterySherd();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> blueBed();

        @Nullable Resource<Model> blueBundle();

        @Nullable Resource<Model> blueBundleOpenBack();

        @Nullable Resource<Model> blueBundleOpenFront();

        @Nullable Resource<Model> blueCandle();

        @Nullable Resource<Model> blueDye();

        @Nullable Resource<Model> blueEgg();

        @Nullable Resource<Model> blueHarness();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> boggedSpawnEgg();

        @Nullable Resource<Model> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bordureIndentedBannerPattern();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> breezeRod();

        @Nullable Resource<Model> breezeSpawnEgg();

        @Nullable Resource<Model> brewerPotterySherd();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brownBed();

        @Nullable Resource<Model> brownBundle();

        @Nullable Resource<Model> brownBundleOpenBack();

        @Nullable Resource<Model> brownBundleOpenFront();

        @Nullable Resource<Model> brownCandle();

        @Nullable Resource<Model> brownDye();

        @Nullable Resource<Model> brownEgg();

        @Nullable Resource<Model> brownHarness();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> bundle();

        @Nullable Resource<Model> bundleOpenBack();

        @Nullable Resource<Model> bundleOpenFront();

        @Nullable Resource<Model> burnPotterySherd();

        @Nullable Resource<Model> bush();

        @Nullable Resource<Model> cactusFlower();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> camelSpawnEgg();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> candle();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> catSpawnEgg();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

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

        @Nullable Resource<Model> chainmailBootsResinTrim();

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

        @Nullable Resource<Model> chainmailChestplateResinTrim();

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

        @Nullable Resource<Model> chainmailHelmetResinTrim();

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

        @Nullable Resource<Model> chainmailLeggingsResinTrim();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> cherryBoat();

        @Nullable Resource<Model> cherryChestBoat();

        @Nullable Resource<Model> cherryDoor();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock00();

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

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaBeans();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> codBucket();

        @Nullable Resource<Model> codSpawnEgg();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> comparator();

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

        @Nullable Resource<Model> compass16();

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

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> copperAxe();

        @Nullable Resource<Model> copperBars();

        @Nullable Resource<Model> copperBoots();

        @Nullable Resource<Model> copperBootsAmethystTrim();

        @Nullable Resource<Model> copperBootsCopperTrim();

        @Nullable Resource<Model> copperBootsDiamondTrim();

        @Nullable Resource<Model> copperBootsEmeraldTrim();

        @Nullable Resource<Model> copperBootsGoldTrim();

        @Nullable Resource<Model> copperBootsIronTrim();

        @Nullable Resource<Model> copperBootsLapisTrim();

        @Nullable Resource<Model> copperBootsNetheriteTrim();

        @Nullable Resource<Model> copperBootsQuartzTrim();

        @Nullable Resource<Model> copperBootsRedstoneTrim();

        @Nullable Resource<Model> copperBootsResinTrim();

        @Nullable Resource<Model> copperChain();

        @Nullable Resource<Model> copperChest();

        @Nullable Resource<Model> copperChestplate();

        @Nullable Resource<Model> copperChestplateAmethystTrim();

        @Nullable Resource<Model> copperChestplateCopperTrim();

        @Nullable Resource<Model> copperChestplateDiamondTrim();

        @Nullable Resource<Model> copperChestplateEmeraldTrim();

        @Nullable Resource<Model> copperChestplateGoldTrim();

        @Nullable Resource<Model> copperChestplateIronTrim();

        @Nullable Resource<Model> copperChestplateLapisTrim();

        @Nullable Resource<Model> copperChestplateNetheriteTrim();

        @Nullable Resource<Model> copperChestplateQuartzTrim();

        @Nullable Resource<Model> copperChestplateRedstoneTrim();

        @Nullable Resource<Model> copperChestplateResinTrim();

        @Nullable Resource<Model> copperDoor();

        @Nullable Resource<Model> copperGolemSpawnEgg();

        @Nullable Resource<Model> copperHelmet();

        @Nullable Resource<Model> copperHelmetAmethystTrim();

        @Nullable Resource<Model> copperHelmetCopperTrim();

        @Nullable Resource<Model> copperHelmetDiamondTrim();

        @Nullable Resource<Model> copperHelmetEmeraldTrim();

        @Nullable Resource<Model> copperHelmetGoldTrim();

        @Nullable Resource<Model> copperHelmetIronTrim();

        @Nullable Resource<Model> copperHelmetLapisTrim();

        @Nullable Resource<Model> copperHelmetNetheriteTrim();

        @Nullable Resource<Model> copperHelmetQuartzTrim();

        @Nullable Resource<Model> copperHelmetRedstoneTrim();

        @Nullable Resource<Model> copperHelmetResinTrim();

        @Nullable Resource<Model> copperHoe();

        @Nullable Resource<Model> copperHorseArmor();

        @Nullable Resource<Model> copperIngot();

        @Nullable Resource<Model> copperLantern();

        @Nullable Resource<Model> copperLeggings();

        @Nullable Resource<Model> copperLeggingsAmethystTrim();

        @Nullable Resource<Model> copperLeggingsCopperTrim();

        @Nullable Resource<Model> copperLeggingsDiamondTrim();

        @Nullable Resource<Model> copperLeggingsEmeraldTrim();

        @Nullable Resource<Model> copperLeggingsGoldTrim();

        @Nullable Resource<Model> copperLeggingsIronTrim();

        @Nullable Resource<Model> copperLeggingsLapisTrim();

        @Nullable Resource<Model> copperLeggingsNetheriteTrim();

        @Nullable Resource<Model> copperLeggingsQuartzTrim();

        @Nullable Resource<Model> copperLeggingsRedstoneTrim();

        @Nullable Resource<Model> copperLeggingsResinTrim();

        @Nullable Resource<Model> copperNugget();

        @Nullable Resource<Model> copperPickaxe();

        @Nullable Resource<Model> copperShovel();

        @Nullable Resource<Model> copperSword();

        @Nullable Resource<Model> copperTorch();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> creakingSpawnEgg();

        @Nullable Resource<Model> creeperBannerPattern();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> crimsonDoor();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crossbow();

        @Nullable Resource<Model> crossbowArrow();

        @Nullable Resource<Model> crossbowFirework();

        @Nullable Resource<Model> crossbowPulling0();

        @Nullable Resource<Model> crossbowPulling1();

        @Nullable Resource<Model> crossbowPulling2();

        @Nullable Resource<Model> cyanBed();

        @Nullable Resource<Model> cyanBundle();

        @Nullable Resource<Model> cyanBundleOpenBack();

        @Nullable Resource<Model> cyanBundleOpenFront();

        @Nullable Resource<Model> cyanCandle();

        @Nullable Resource<Model> cyanDye();

        @Nullable Resource<Model> cyanHarness();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> dangerPotterySherd();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakChestBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondBootsAmethystTrim();

        @Nullable Resource<Model> diamondBootsCopperTrim();

        @Nullable Resource<Model> diamondBootsDiamondTrim();

        @Nullable Resource<Model> diamondBootsEmeraldTrim();

        @Nullable Resource<Model> diamondBootsGoldTrim();

        @Nullable Resource<Model> diamondBootsIronTrim();

        @Nullable Resource<Model> diamondBootsLapisTrim();

        @Nullable Resource<Model> diamondBootsNetheriteTrim();

        @Nullable Resource<Model> diamondBootsQuartzTrim();

        @Nullable Resource<Model> diamondBootsRedstoneTrim();

        @Nullable Resource<Model> diamondBootsResinTrim();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondChestplateAmethystTrim();

        @Nullable Resource<Model> diamondChestplateCopperTrim();

        @Nullable Resource<Model> diamondChestplateDiamondTrim();

        @Nullable Resource<Model> diamondChestplateEmeraldTrim();

        @Nullable Resource<Model> diamondChestplateGoldTrim();

        @Nullable Resource<Model> diamondChestplateIronTrim();

        @Nullable Resource<Model> diamondChestplateLapisTrim();

        @Nullable Resource<Model> diamondChestplateNetheriteTrim();

        @Nullable Resource<Model> diamondChestplateQuartzTrim();

        @Nullable Resource<Model> diamondChestplateRedstoneTrim();

        @Nullable Resource<Model> diamondChestplateResinTrim();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHelmetAmethystTrim();

        @Nullable Resource<Model> diamondHelmetCopperTrim();

        @Nullable Resource<Model> diamondHelmetDiamondTrim();

        @Nullable Resource<Model> diamondHelmetEmeraldTrim();

        @Nullable Resource<Model> diamondHelmetGoldTrim();

        @Nullable Resource<Model> diamondHelmetIronTrim();

        @Nullable Resource<Model> diamondHelmetLapisTrim();

        @Nullable Resource<Model> diamondHelmetNetheriteTrim();

        @Nullable Resource<Model> diamondHelmetQuartzTrim();

        @Nullable Resource<Model> diamondHelmetRedstoneTrim();

        @Nullable Resource<Model> diamondHelmetResinTrim();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondLeggingsAmethystTrim();

        @Nullable Resource<Model> diamondLeggingsCopperTrim();

        @Nullable Resource<Model> diamondLeggingsDiamondTrim();

        @Nullable Resource<Model> diamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> diamondLeggingsGoldTrim();

        @Nullable Resource<Model> diamondLeggingsIronTrim();

        @Nullable Resource<Model> diamondLeggingsLapisTrim();

        @Nullable Resource<Model> diamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> diamondLeggingsQuartzTrim();

        @Nullable Resource<Model> diamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> diamondLeggingsResinTrim();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> discFragment5();

        @Nullable Resource<Model> dolphinSpawnEgg();

        @Nullable Resource<Model> donkeySpawnEgg();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> drownedSpawnEgg();

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> echoShard();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elderGuardianSpawnEgg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> elytraBroken();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantedGoldenApple();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> endermiteSpawnEgg();

        @Nullable Resource<Model> evokerSpawnEgg();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> explorerPotterySherd();

        @Nullable Resource<Model> exposedCopperBars();

        @Nullable Resource<Model> exposedCopperChain();

        @Nullable Resource<Model> exposedCopperChest();

        @Nullable Resource<Model> exposedCopperDoor();

        @Nullable Resource<Model> exposedCopperLantern();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fieldMasonedBannerPattern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireflyBush();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> flowBannerPattern();

        @Nullable Resource<Model> flowPotterySherd();

        @Nullable Resource<Model> flowerBannerPattern();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> foxSpawnEgg();

        @Nullable Resource<Model> friendPotterySherd();

        @Nullable Resource<Model> frogSpawnEgg();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> globeBannerPattern();

        @Nullable Resource<Model> glowBerries();

        @Nullable Resource<Model> glowInkSac();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowSquidSpawnEgg();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goatHorn();

        @Nullable Resource<Model> goatSpawnEgg();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenBootsAmethystTrim();

        @Nullable Resource<Model> goldenBootsCopperTrim();

        @Nullable Resource<Model> goldenBootsDiamondTrim();

        @Nullable Resource<Model> goldenBootsEmeraldTrim();

        @Nullable Resource<Model> goldenBootsGoldTrim();

        @Nullable Resource<Model> goldenBootsIronTrim();

        @Nullable Resource<Model> goldenBootsLapisTrim();

        @Nullable Resource<Model> goldenBootsNetheriteTrim();

        @Nullable Resource<Model> goldenBootsQuartzTrim();

        @Nullable Resource<Model> goldenBootsRedstoneTrim();

        @Nullable Resource<Model> goldenBootsResinTrim();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenChestplateAmethystTrim();

        @Nullable Resource<Model> goldenChestplateCopperTrim();

        @Nullable Resource<Model> goldenChestplateDiamondTrim();

        @Nullable Resource<Model> goldenChestplateEmeraldTrim();

        @Nullable Resource<Model> goldenChestplateGoldTrim();

        @Nullable Resource<Model> goldenChestplateIronTrim();

        @Nullable Resource<Model> goldenChestplateLapisTrim();

        @Nullable Resource<Model> goldenChestplateNetheriteTrim();

        @Nullable Resource<Model> goldenChestplateQuartzTrim();

        @Nullable Resource<Model> goldenChestplateRedstoneTrim();

        @Nullable Resource<Model> goldenChestplateResinTrim();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHelmetAmethystTrim();

        @Nullable Resource<Model> goldenHelmetCopperTrim();

        @Nullable Resource<Model> goldenHelmetDiamondTrim();

        @Nullable Resource<Model> goldenHelmetEmeraldTrim();

        @Nullable Resource<Model> goldenHelmetGoldTrim();

        @Nullable Resource<Model> goldenHelmetIronTrim();

        @Nullable Resource<Model> goldenHelmetLapisTrim();

        @Nullable Resource<Model> goldenHelmetNetheriteTrim();

        @Nullable Resource<Model> goldenHelmetQuartzTrim();

        @Nullable Resource<Model> goldenHelmetRedstoneTrim();

        @Nullable Resource<Model> goldenHelmetResinTrim();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenLeggingsAmethystTrim();

        @Nullable Resource<Model> goldenLeggingsCopperTrim();

        @Nullable Resource<Model> goldenLeggingsDiamondTrim();

        @Nullable Resource<Model> goldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> goldenLeggingsGoldTrim();

        @Nullable Resource<Model> goldenLeggingsIronTrim();

        @Nullable Resource<Model> goldenLeggingsLapisTrim();

        @Nullable Resource<Model> goldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> goldenLeggingsQuartzTrim();

        @Nullable Resource<Model> goldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> goldenLeggingsResinTrim();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> grayBed();

        @Nullable Resource<Model> grayBundle();

        @Nullable Resource<Model> grayBundleOpenBack();

        @Nullable Resource<Model> grayBundleOpenFront();

        @Nullable Resource<Model> grayCandle();

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayHarness();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenBed();

        @Nullable Resource<Model> greenBundle();

        @Nullable Resource<Model> greenBundleOpenBack();

        @Nullable Resource<Model> greenBundleOpenFront();

        @Nullable Resource<Model> greenCandle();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenHarness();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> guardianSpawnEgg();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> gusterBannerPattern();

        @Nullable Resource<Model> gusterPotterySherd();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldMace();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> happyGhastSpawnEgg();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heartPotterySherd();

        @Nullable Resource<Model> heartbreakPotterySherd();

        @Nullable Resource<Model> hoglinSpawnEgg();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> howlPotterySherd();

        @Nullable Resource<Model> huskSpawnEgg();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironBootsAmethystTrim();

        @Nullable Resource<Model> ironBootsCopperTrim();

        @Nullable Resource<Model> ironBootsDiamondTrim();

        @Nullable Resource<Model> ironBootsEmeraldTrim();

        @Nullable Resource<Model> ironBootsGoldTrim();

        @Nullable Resource<Model> ironBootsIronTrim();

        @Nullable Resource<Model> ironBootsLapisTrim();

        @Nullable Resource<Model> ironBootsNetheriteTrim();

        @Nullable Resource<Model> ironBootsQuartzTrim();

        @Nullable Resource<Model> ironBootsRedstoneTrim();

        @Nullable Resource<Model> ironBootsResinTrim();

        @Nullable Resource<Model> ironChain();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironChestplateAmethystTrim();

        @Nullable Resource<Model> ironChestplateCopperTrim();

        @Nullable Resource<Model> ironChestplateDiamondTrim();

        @Nullable Resource<Model> ironChestplateEmeraldTrim();

        @Nullable Resource<Model> ironChestplateGoldTrim();

        @Nullable Resource<Model> ironChestplateIronTrim();

        @Nullable Resource<Model> ironChestplateLapisTrim();

        @Nullable Resource<Model> ironChestplateNetheriteTrim();

        @Nullable Resource<Model> ironChestplateQuartzTrim();

        @Nullable Resource<Model> ironChestplateRedstoneTrim();

        @Nullable Resource<Model> ironChestplateResinTrim();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHelmetAmethystTrim();

        @Nullable Resource<Model> ironHelmetCopperTrim();

        @Nullable Resource<Model> ironHelmetDiamondTrim();

        @Nullable Resource<Model> ironHelmetEmeraldTrim();

        @Nullable Resource<Model> ironHelmetGoldTrim();

        @Nullable Resource<Model> ironHelmetIronTrim();

        @Nullable Resource<Model> ironHelmetLapisTrim();

        @Nullable Resource<Model> ironHelmetNetheriteTrim();

        @Nullable Resource<Model> ironHelmetQuartzTrim();

        @Nullable Resource<Model> ironHelmetRedstoneTrim();

        @Nullable Resource<Model> ironHelmetResinTrim();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironLeggingsAmethystTrim();

        @Nullable Resource<Model> ironLeggingsCopperTrim();

        @Nullable Resource<Model> ironLeggingsDiamondTrim();

        @Nullable Resource<Model> ironLeggingsEmeraldTrim();

        @Nullable Resource<Model> ironLeggingsGoldTrim();

        @Nullable Resource<Model> ironLeggingsIronTrim();

        @Nullable Resource<Model> ironLeggingsLapisTrim();

        @Nullable Resource<Model> ironLeggingsNetheriteTrim();

        @Nullable Resource<Model> ironLeggingsQuartzTrim();

        @Nullable Resource<Model> ironLeggingsRedstoneTrim();

        @Nullable Resource<Model> ironLeggingsResinTrim();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleChestBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leafLitter();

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

        @Nullable Resource<Model> leatherBootsResinTrim();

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

        @Nullable Resource<Model> leatherChestplateResinTrim();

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

        @Nullable Resource<Model> leatherHelmetResinTrim();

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

        @Nullable Resource<Model> leatherLeggingsResinTrim();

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

        @Nullable Resource<Model> lightBlueBed();

        @Nullable Resource<Model> lightBlueBundle();

        @Nullable Resource<Model> lightBlueBundleOpenBack();

        @Nullable Resource<Model> lightBlueBundleOpenFront();

        @Nullable Resource<Model> lightBlueCandle();

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueHarness();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayBed();

        @Nullable Resource<Model> lightGrayBundle();

        @Nullable Resource<Model> lightGrayBundleOpenBack();

        @Nullable Resource<Model> lightGrayBundleOpenFront();

        @Nullable Resource<Model> lightGrayCandle();

        @Nullable Resource<Model> lightGrayDye();

        @Nullable Resource<Model> lightGrayHarness();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBed();

        @Nullable Resource<Model> limeBundle();

        @Nullable Resource<Model> limeBundleOpenBack();

        @Nullable Resource<Model> limeBundleOpenFront();

        @Nullable Resource<Model> limeCandle();

        @Nullable Resource<Model> limeDye();

        @Nullable Resource<Model> limeHarness();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> lingeringPotion();

        @Nullable Resource<Model> llamaSpawnEgg();

        @Nullable Resource<Model> mace();

        @Nullable Resource<Model> magentaBed();

        @Nullable Resource<Model> magentaBundle();

        @Nullable Resource<Model> magentaBundleOpenBack();

        @Nullable Resource<Model> magentaBundleOpenFront();

        @Nullable Resource<Model> magentaCandle();

        @Nullable Resource<Model> magentaDye();

        @Nullable Resource<Model> magentaHarness();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> magmaCubeSpawnEgg();

        @Nullable Resource<Model> mangroveBoat();

        @Nullable Resource<Model> mangroveChestBoat();

        @Nullable Resource<Model> mangroveDoor();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> minerPotterySherd();

        @Nullable Resource<Model> mojangBannerPattern();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> mournerPotterySherd();

        @Nullable Resource<Model> muleSpawnEgg();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> musicDisc11();

        @Nullable Resource<Model> musicDisc13();

        @Nullable Resource<Model> musicDisc5();

        @Nullable Resource<Model> musicDiscBlocks();

        @Nullable Resource<Model> musicDiscCat();

        @Nullable Resource<Model> musicDiscChirp();

        @Nullable Resource<Model> musicDiscCreator();

        @Nullable Resource<Model> musicDiscCreatorMusicBox();

        @Nullable Resource<Model> musicDiscFar();

        @Nullable Resource<Model> musicDiscLavaChicken();

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

        @Nullable Resource<Model> musicDiscOtherside();

        @Nullable Resource<Model> musicDiscPigstep();

        @Nullable Resource<Model> musicDiscPrecipice();

        @Nullable Resource<Model> musicDiscRelic();

        @Nullable Resource<Model> musicDiscStal();

        @Nullable Resource<Model> musicDiscStrad();

        @Nullable Resource<Model> musicDiscTears();

        @Nullable Resource<Model> musicDiscWait();

        @Nullable Resource<Model> musicDiscWard();

        @Nullable Resource<Model> mutton();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> nautilusShell();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netheriteAxe();

        @Nullable Resource<Model> netheriteBoots();

        @Nullable Resource<Model> netheriteBootsAmethystTrim();

        @Nullable Resource<Model> netheriteBootsCopperTrim();

        @Nullable Resource<Model> netheriteBootsDiamondTrim();

        @Nullable Resource<Model> netheriteBootsEmeraldTrim();

        @Nullable Resource<Model> netheriteBootsGoldTrim();

        @Nullable Resource<Model> netheriteBootsIronTrim();

        @Nullable Resource<Model> netheriteBootsLapisTrim();

        @Nullable Resource<Model> netheriteBootsNetheriteTrim();

        @Nullable Resource<Model> netheriteBootsQuartzTrim();

        @Nullable Resource<Model> netheriteBootsRedstoneTrim();

        @Nullable Resource<Model> netheriteBootsResinTrim();

        @Nullable Resource<Model> netheriteChestplate();

        @Nullable Resource<Model> netheriteChestplateAmethystTrim();

        @Nullable Resource<Model> netheriteChestplateCopperTrim();

        @Nullable Resource<Model> netheriteChestplateDiamondTrim();

        @Nullable Resource<Model> netheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> netheriteChestplateGoldTrim();

        @Nullable Resource<Model> netheriteChestplateIronTrim();

        @Nullable Resource<Model> netheriteChestplateLapisTrim();

        @Nullable Resource<Model> netheriteChestplateNetheriteTrim();

        @Nullable Resource<Model> netheriteChestplateQuartzTrim();

        @Nullable Resource<Model> netheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> netheriteChestplateResinTrim();

        @Nullable Resource<Model> netheriteHelmet();

        @Nullable Resource<Model> netheriteHelmetAmethystTrim();

        @Nullable Resource<Model> netheriteHelmetCopperTrim();

        @Nullable Resource<Model> netheriteHelmetDiamondTrim();

        @Nullable Resource<Model> netheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> netheriteHelmetGoldTrim();

        @Nullable Resource<Model> netheriteHelmetIronTrim();

        @Nullable Resource<Model> netheriteHelmetLapisTrim();

        @Nullable Resource<Model> netheriteHelmetNetheriteTrim();

        @Nullable Resource<Model> netheriteHelmetQuartzTrim();

        @Nullable Resource<Model> netheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> netheriteHelmetResinTrim();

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

        @Nullable Resource<Model> netheriteLeggingsNetheriteTrim();

        @Nullable Resource<Model> netheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> netheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> netheriteLeggingsResinTrim();

        @Nullable Resource<Model> netheritePickaxe();

        @Nullable Resource<Model> netheriteScrap();

        @Nullable Resource<Model> netheriteShovel();

        @Nullable Resource<Model> netheriteSword();

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakChestBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBed();

        @Nullable Resource<Model> orangeBundle();

        @Nullable Resource<Model> orangeBundleOpenBack();

        @Nullable Resource<Model> orangeBundleOpenFront();

        @Nullable Resource<Model> orangeCandle();

        @Nullable Resource<Model> orangeDye();

        @Nullable Resource<Model> orangeHarness();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedCopperBars();

        @Nullable Resource<Model> oxidizedCopperChain();

        @Nullable Resource<Model> oxidizedCopperChest();

        @Nullable Resource<Model> oxidizedCopperDoor();

        @Nullable Resource<Model> oxidizedCopperLantern();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleOakBoat();

        @Nullable Resource<Model> paleOakChestBoat();

        @Nullable Resource<Model> paleOakDoor();

        @Nullable Resource<Model> paleOakHangingSign();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakSign();

        @Nullable Resource<Model> pandaSpawnEgg();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> parrotSpawnEgg();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> phantomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> piglinBannerPattern();

        @Nullable Resource<Model> piglinBruteSpawnEgg();

        @Nullable Resource<Model> piglinSpawnEgg();

        @Nullable Resource<Model> pillagerSpawnEgg();

        @Nullable Resource<Model> pinkBed();

        @Nullable Resource<Model> pinkBundle();

        @Nullable Resource<Model> pinkBundleOpenBack();

        @Nullable Resource<Model> pinkBundleOpenFront();

        @Nullable Resource<Model> pinkCandle();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkHarness();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> powderSnowBucket();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prizePotterySherd();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pufferfishSpawnEgg();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBed();

        @Nullable Resource<Model> purpleBundle();

        @Nullable Resource<Model> purpleBundleOpenBack();

        @Nullable Resource<Model> purpleBundleOpenFront();

        @Nullable Resource<Model> purpleCandle();

        @Nullable Resource<Model> purpleDye();

        @Nullable Resource<Model> purpleHarness();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitSpawnEgg();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> ravagerSpawnEgg();

        @Nullable Resource<Model> rawCopper();

        @Nullable Resource<Model> rawGold();

        @Nullable Resource<Model> rawIron();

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

        @Nullable Resource<Model> recoveryCompass16();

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

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redBundle();

        @Nullable Resource<Model> redBundleOpenBack();

        @Nullable Resource<Model> redBundleOpenFront();

        @Nullable Resource<Model> redCandle();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redHarness();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> resinBrick();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> salmonSpawnEgg();

        @Nullable Resource<Model> scrapePotterySherd();

        @Nullable Resource<Model> sculkVein();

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

        @Nullable Resource<Model> shortDryGrass();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> shulkerSpawnEgg();

        @Nullable Resource<Model> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonHorseSpawnEgg();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> skullBannerPattern();

        @Nullable Resource<Model> skullPotterySherd();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleaf();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferSpawnEgg();

        @Nullable Resource<Model> snortPotterySherd();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceChestBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spyglass();

        @Nullable Resource<Model> spyglassInHand();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> straySpawnEgg();

        @Nullable Resource<Model> striderSpawnEgg();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> suspiciousStew();

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tadpoleSpawnEgg();

        @Nullable Resource<Model> tallDryGrass();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateBundleOpenBack();

        @Nullable Resource<Model> templateBundleOpenFront();

        @Nullable Resource<Model> templateChest();

        @Nullable Resource<Model> templateCopperGolemStatue();

        @Nullable Resource<Model> templateMusicDisc();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> tootingGoatHorn();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> traderLlamaSpawnEgg();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialKey();

        @Nullable Resource<Model> trident();

        @Nullable Resource<Model> tridentInHand();

        @Nullable Resource<Model> tridentThrowing();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tropicalFish();

        @Nullable Resource<Model> tropicalFishBucket();

        @Nullable Resource<Model> tropicalFishSpawnEgg();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralFan();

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

        @Nullable Resource<Model> turtleHelmetResinTrim();

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> turtleSpawnEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> vexSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> vindicatorSpawnEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wanderingTraderSpawnEgg();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wardenSpawnEgg();

        @Nullable Resource<Model> warpedDoor();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedFungusOnAStick();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> weatheredCopperBars();

        @Nullable Resource<Model> weatheredCopperChain();

        @Nullable Resource<Model> weatheredCopperChest();

        @Nullable Resource<Model> weatheredCopperDoor();

        @Nullable Resource<Model> weatheredCopperLantern();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBed();

        @Nullable Resource<Model> whiteBundle();

        @Nullable Resource<Model> whiteBundleOpenBack();

        @Nullable Resource<Model> whiteBundleOpenFront();

        @Nullable Resource<Model> whiteCandle();

        @Nullable Resource<Model> whiteDye();

        @Nullable Resource<Model> whiteHarness();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wildflowers();

        @Nullable Resource<Model> windCharge();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> witherSkeletonSpawnEgg();

        @Nullable Resource<Model> witherSpawnEgg();

        @Nullable Resource<Model> wolfArmor();

        @Nullable Resource<Model> wolfArmorDyed();

        @Nullable Resource<Model> wolfSpawnEgg();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowBed();

        @Nullable Resource<Model> yellowBundle();

        @Nullable Resource<Model> yellowBundleOpenBack();

        @Nullable Resource<Model> yellowBundleOpenFront();

        @Nullable Resource<Model> yellowCandle();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowHarness();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> zoglinSpawnEgg();

        @Nullable Resource<Model> zombieHorseSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombieVillagerSpawnEgg();

        @Nullable Resource<Model> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1216Platform.BlockTags {

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag incorrectForCopperTool();

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lightningRods();

        @NotNull Feature.Tag woodenShelves();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1216Platform.ItemTags {

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperToolMaterials();

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lightningRods();

        @NotNull Feature.Tag repairsCopperArmor();

        @NotNull Feature.Tag shearableFromCopperGolem();

        @NotNull Feature.Tag woodenShelves();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1216Platform.EntityTags {

        @NotNull Feature.Tag acceptsIronGolemGift();

        @NotNull Feature.Tag candidateForIronGolemGift();

        @NotNull Feature.Tag cannotBePushedOntoBoats();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms extends Minecraft190Platform.ModelTransforms {

        @Nullable Key<Key.ModelTransform> onShelf();

    }

}
