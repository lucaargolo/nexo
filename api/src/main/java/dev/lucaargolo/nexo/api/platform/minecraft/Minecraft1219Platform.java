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

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1215Platform.BiomeTags biomeTags();

    @NotNull Minecraft1215Platform.StructureTags structureTags();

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

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1170Platform.Colors colors();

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
    interface Sounds extends Minecraft1217Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> blockCopperChestClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredClose();

        @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredOpen();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueFall();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueHit();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatuePlace();

        @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueStep();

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

        @NotNull Feature.Identity<SoundBase> itemArmorEquipCopper();

        @NotNull Feature.Identity<SoundBase> weatherEndFlash();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1215Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> copperFireFlame();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Feature.Identity<LootBase> archaeologyDesertPyramid();

        @NotNull Feature.Identity<LootBase> archaeologyDesertWell();

        @NotNull Feature.Identity<LootBase> archaeologyOceanRuinCold();

        @NotNull Feature.Identity<LootBase> archaeologyOceanRuinWarm();

        @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsCommon();

        @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsRare();

        @NotNull Feature.Identity<LootBase> blocksAcaciaButton();

        @NotNull Feature.Identity<LootBase> blocksAcaciaDoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFence();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate();

        @NotNull Feature.Identity<LootBase> blocksAcaciaHangingSign();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksAcaciaShelf();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSign();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSlab();

        @NotNull Feature.Identity<LootBase> blocksAcaciaStairs();

        @NotNull Feature.Identity<LootBase> blocksAcaciaTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksActivatorRail();

        @NotNull Feature.Identity<LootBase> blocksAllium();

        @NotNull Feature.Identity<LootBase> blocksAmethystBlock();

        @NotNull Feature.Identity<LootBase> blocksAmethystCluster();

        @NotNull Feature.Identity<LootBase> blocksAncientDebris();

        @NotNull Feature.Identity<LootBase> blocksAndesite();

        @NotNull Feature.Identity<LootBase> blocksAndesiteSlab();

        @NotNull Feature.Identity<LootBase> blocksAndesiteStairs();

        @NotNull Feature.Identity<LootBase> blocksAndesiteWall();

        @NotNull Feature.Identity<LootBase> blocksAnvil();

        @NotNull Feature.Identity<LootBase> blocksAttachedMelonStem();

        @NotNull Feature.Identity<LootBase> blocksAttachedPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksAzalea();

        @NotNull Feature.Identity<LootBase> blocksAzaleaLeaves();

        @NotNull Feature.Identity<LootBase> blocksAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksBamboo();

        @NotNull Feature.Identity<LootBase> blocksBambooBlock();

        @NotNull Feature.Identity<LootBase> blocksBambooButton();

        @NotNull Feature.Identity<LootBase> blocksBambooDoor();

        @NotNull Feature.Identity<LootBase> blocksBambooFence();

        @NotNull Feature.Identity<LootBase> blocksBambooFenceGate();

        @NotNull Feature.Identity<LootBase> blocksBambooHangingSign();

        @NotNull Feature.Identity<LootBase> blocksBambooMosaic();

        @NotNull Feature.Identity<LootBase> blocksBambooMosaicSlab();

        @NotNull Feature.Identity<LootBase> blocksBambooMosaicStairs();

        @NotNull Feature.Identity<LootBase> blocksBambooPlanks();

        @NotNull Feature.Identity<LootBase> blocksBambooPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksBambooSapling();

        @NotNull Feature.Identity<LootBase> blocksBambooShelf();

        @NotNull Feature.Identity<LootBase> blocksBambooSign();

        @NotNull Feature.Identity<LootBase> blocksBambooSlab();

        @NotNull Feature.Identity<LootBase> blocksBambooStairs();

        @NotNull Feature.Identity<LootBase> blocksBambooTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksBarrel();

        @NotNull Feature.Identity<LootBase> blocksBasalt();

        @NotNull Feature.Identity<LootBase> blocksBeacon();

        @NotNull Feature.Identity<LootBase> blocksBeeNest();

        @NotNull Feature.Identity<LootBase> blocksBeehive();

        @NotNull Feature.Identity<LootBase> blocksBeetroots();

        @NotNull Feature.Identity<LootBase> blocksBell();

        @NotNull Feature.Identity<LootBase> blocksBigDripleaf();

        @NotNull Feature.Identity<LootBase> blocksBigDripleafStem();

        @NotNull Feature.Identity<LootBase> blocksBirchButton();

        @NotNull Feature.Identity<LootBase> blocksBirchDoor();

        @NotNull Feature.Identity<LootBase> blocksBirchFence();

        @NotNull Feature.Identity<LootBase> blocksBirchFenceGate();

        @NotNull Feature.Identity<LootBase> blocksBirchHangingSign();

        @NotNull Feature.Identity<LootBase> blocksBirchLeaves();

        @NotNull Feature.Identity<LootBase> blocksBirchLog();

        @NotNull Feature.Identity<LootBase> blocksBirchPlanks();

        @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksBirchShelf();

        @NotNull Feature.Identity<LootBase> blocksBirchSign();

        @NotNull Feature.Identity<LootBase> blocksBirchSlab();

        @NotNull Feature.Identity<LootBase> blocksBirchStairs();

        @NotNull Feature.Identity<LootBase> blocksBirchTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksBirchWood();

        @NotNull Feature.Identity<LootBase> blocksBlackBanner();

        @NotNull Feature.Identity<LootBase> blocksBlackBed();

        @NotNull Feature.Identity<LootBase> blocksBlackCandle();

        @NotNull Feature.Identity<LootBase> blocksBlackCandleCake();

        @NotNull Feature.Identity<LootBase> blocksBlackCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlackConcrete();

        @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlackShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlackTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlackWool();

        @NotNull Feature.Identity<LootBase> blocksBlackstone();

        @NotNull Feature.Identity<LootBase> blocksBlackstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksBlackstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksBlackstoneWall();

        @NotNull Feature.Identity<LootBase> blocksBlastFurnace();

        @NotNull Feature.Identity<LootBase> blocksBlueBanner();

        @NotNull Feature.Identity<LootBase> blocksBlueBed();

        @NotNull Feature.Identity<LootBase> blocksBlueCandle();

        @NotNull Feature.Identity<LootBase> blocksBlueCandleCake();

        @NotNull Feature.Identity<LootBase> blocksBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlueConcrete();

        @NotNull Feature.Identity<LootBase> blocksBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlueIce();

        @NotNull Feature.Identity<LootBase> blocksBlueOrchid();

        @NotNull Feature.Identity<LootBase> blocksBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlueWool();

        @NotNull Feature.Identity<LootBase> blocksBoneBlock();

        @NotNull Feature.Identity<LootBase> blocksBookshelf();

        @NotNull Feature.Identity<LootBase> blocksBrainCoral();

        @NotNull Feature.Identity<LootBase> blocksBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksBrainCoralFan();

        @NotNull Feature.Identity<LootBase> blocksBrewingStand();

        @NotNull Feature.Identity<LootBase> blocksBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksBrickWall();

        @NotNull Feature.Identity<LootBase> blocksBricks();

        @NotNull Feature.Identity<LootBase> blocksBrownBanner();

        @NotNull Feature.Identity<LootBase> blocksBrownBed();

        @NotNull Feature.Identity<LootBase> blocksBrownCandle();

        @NotNull Feature.Identity<LootBase> blocksBrownCandleCake();

        @NotNull Feature.Identity<LootBase> blocksBrownCarpet();

        @NotNull Feature.Identity<LootBase> blocksBrownConcrete();

        @NotNull Feature.Identity<LootBase> blocksBrownConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBrownGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksBrownShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBrownTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBrownWool();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoral();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> blocksBuddingAmethyst();

        @NotNull Feature.Identity<LootBase> blocksBush();

        @NotNull Feature.Identity<LootBase> blocksCactus();

        @NotNull Feature.Identity<LootBase> blocksCactusFlower();

        @NotNull Feature.Identity<LootBase> blocksCake();

        @NotNull Feature.Identity<LootBase> blocksCalcite();

        @NotNull Feature.Identity<LootBase> blocksCalibratedSculkSensor();

        @NotNull Feature.Identity<LootBase> blocksCampfire();

        @NotNull Feature.Identity<LootBase> blocksCandle();

        @NotNull Feature.Identity<LootBase> blocksCandleCake();

        @NotNull Feature.Identity<LootBase> blocksCarrots();

        @NotNull Feature.Identity<LootBase> blocksCartographyTable();

        @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin();

        @NotNull Feature.Identity<LootBase> blocksCauldron();

        @NotNull Feature.Identity<LootBase> blocksCaveVines();

        @NotNull Feature.Identity<LootBase> blocksCaveVinesPlant();

        @NotNull Feature.Identity<LootBase> blocksCherryButton();

        @NotNull Feature.Identity<LootBase> blocksCherryDoor();

        @NotNull Feature.Identity<LootBase> blocksCherryFence();

        @NotNull Feature.Identity<LootBase> blocksCherryFenceGate();

        @NotNull Feature.Identity<LootBase> blocksCherryHangingSign();

        @NotNull Feature.Identity<LootBase> blocksCherryLeaves();

        @NotNull Feature.Identity<LootBase> blocksCherryLog();

        @NotNull Feature.Identity<LootBase> blocksCherryPlanks();

        @NotNull Feature.Identity<LootBase> blocksCherryPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksCherrySapling();

        @NotNull Feature.Identity<LootBase> blocksCherryShelf();

        @NotNull Feature.Identity<LootBase> blocksCherrySign();

        @NotNull Feature.Identity<LootBase> blocksCherrySlab();

        @NotNull Feature.Identity<LootBase> blocksCherryStairs();

        @NotNull Feature.Identity<LootBase> blocksCherryTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksCherryWood();

        @NotNull Feature.Identity<LootBase> blocksChest();

        @NotNull Feature.Identity<LootBase> blocksChippedAnvil();

        @NotNull Feature.Identity<LootBase> blocksChiseledBookshelf();

        @NotNull Feature.Identity<LootBase> blocksChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksChiseledDeepslate();

        @NotNull Feature.Identity<LootBase> blocksChiseledNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksChiseledPolishedBlackstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledResinBricks();

        @NotNull Feature.Identity<LootBase> blocksChiseledSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksChiseledTuff();

        @NotNull Feature.Identity<LootBase> blocksChiseledTuffBricks();

        @NotNull Feature.Identity<LootBase> blocksChorusFlower();

        @NotNull Feature.Identity<LootBase> blocksChorusPlant();

        @NotNull Feature.Identity<LootBase> blocksClay();

        @NotNull Feature.Identity<LootBase> blocksClosedEyeblossom();

        @NotNull Feature.Identity<LootBase> blocksCoalBlock();

        @NotNull Feature.Identity<LootBase> blocksCoalOre();

        @NotNull Feature.Identity<LootBase> blocksCoarseDirt();

        @NotNull Feature.Identity<LootBase> blocksCobbledDeepslate();

        @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateSlab();

        @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateStairs();

        @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateWall();

        @NotNull Feature.Identity<LootBase> blocksCobblestone();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksCobweb();

        @NotNull Feature.Identity<LootBase> blocksCocoa();

        @NotNull Feature.Identity<LootBase> blocksComparator();

        @NotNull Feature.Identity<LootBase> blocksComposter();

        @NotNull Feature.Identity<LootBase> blocksConduit();

        @NotNull Feature.Identity<LootBase> blocksCopperBars();

        @NotNull Feature.Identity<LootBase> blocksCopperBlock();

        @NotNull Feature.Identity<LootBase> blocksCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksCopperChain();

        @NotNull Feature.Identity<LootBase> blocksCopperChest();

        @NotNull Feature.Identity<LootBase> blocksCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksCopperOre();

        @NotNull Feature.Identity<LootBase> blocksCopperTorch();

        @NotNull Feature.Identity<LootBase> blocksCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksCornflower();

        @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateTiles();

        @NotNull Feature.Identity<LootBase> blocksCrackedNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCrafter();

        @NotNull Feature.Identity<LootBase> blocksCraftingTable();

        @NotNull Feature.Identity<LootBase> blocksCreakingHeart();

        @NotNull Feature.Identity<LootBase> blocksCreeperHead();

        @NotNull Feature.Identity<LootBase> blocksCrimsonButton();

        @NotNull Feature.Identity<LootBase> blocksCrimsonDoor();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFence();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFenceGate();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFungus();

        @NotNull Feature.Identity<LootBase> blocksCrimsonHangingSign();

        @NotNull Feature.Identity<LootBase> blocksCrimsonHyphae();

        @NotNull Feature.Identity<LootBase> blocksCrimsonNylium();

        @NotNull Feature.Identity<LootBase> blocksCrimsonPlanks();

        @NotNull Feature.Identity<LootBase> blocksCrimsonPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksCrimsonRoots();

        @NotNull Feature.Identity<LootBase> blocksCrimsonShelf();

        @NotNull Feature.Identity<LootBase> blocksCrimsonSign();

        @NotNull Feature.Identity<LootBase> blocksCrimsonSlab();

        @NotNull Feature.Identity<LootBase> blocksCrimsonStairs();

        @NotNull Feature.Identity<LootBase> blocksCrimsonStem();

        @NotNull Feature.Identity<LootBase> blocksCrimsonTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksCryingObsidian();

        @NotNull Feature.Identity<LootBase> blocksCutCopper();

        @NotNull Feature.Identity<LootBase> blocksCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksCutRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksCutRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCutSandstone();

        @NotNull Feature.Identity<LootBase> blocksCutSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCyanBanner();

        @NotNull Feature.Identity<LootBase> blocksCyanBed();

        @NotNull Feature.Identity<LootBase> blocksCyanCandle();

        @NotNull Feature.Identity<LootBase> blocksCyanCandleCake();

        @NotNull Feature.Identity<LootBase> blocksCyanCarpet();

        @NotNull Feature.Identity<LootBase> blocksCyanConcrete();

        @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksCyanTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanWool();

        @NotNull Feature.Identity<LootBase> blocksDamagedAnvil();

        @NotNull Feature.Identity<LootBase> blocksDandelion();

        @NotNull Feature.Identity<LootBase> blocksDarkOakButton();

        @NotNull Feature.Identity<LootBase> blocksDarkOakDoor();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFence();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksDarkOakHangingSign();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksDarkOakShelf();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSign();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkOakStairs();

        @NotNull Feature.Identity<LootBase> blocksDarkOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarine();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarineSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarineStairs();

        @NotNull Feature.Identity<LootBase> blocksDaylightDetector();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBush();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDecoratedPot();

        @NotNull Feature.Identity<LootBase> blocksDeepslate();

        @NotNull Feature.Identity<LootBase> blocksDeepslateBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksDeepslateBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksDeepslateBrickWall();

        @NotNull Feature.Identity<LootBase> blocksDeepslateBricks();

        @NotNull Feature.Identity<LootBase> blocksDeepslateCoalOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateCopperOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateDiamondOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateEmeraldOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateGoldOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateIronOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateLapisOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateRedstoneOre();

        @NotNull Feature.Identity<LootBase> blocksDeepslateTileSlab();

        @NotNull Feature.Identity<LootBase> blocksDeepslateTileStairs();

        @NotNull Feature.Identity<LootBase> blocksDeepslateTileWall();

        @NotNull Feature.Identity<LootBase> blocksDeepslateTiles();

        @NotNull Feature.Identity<LootBase> blocksDetectorRail();

        @NotNull Feature.Identity<LootBase> blocksDiamondBlock();

        @NotNull Feature.Identity<LootBase> blocksDiamondOre();

        @NotNull Feature.Identity<LootBase> blocksDiorite();

        @NotNull Feature.Identity<LootBase> blocksDioriteSlab();

        @NotNull Feature.Identity<LootBase> blocksDioriteStairs();

        @NotNull Feature.Identity<LootBase> blocksDioriteWall();

        @NotNull Feature.Identity<LootBase> blocksDirt();

        @NotNull Feature.Identity<LootBase> blocksDirtPath();

        @NotNull Feature.Identity<LootBase> blocksDispenser();

        @NotNull Feature.Identity<LootBase> blocksDragonEgg();

        @NotNull Feature.Identity<LootBase> blocksDragonHead();

        @NotNull Feature.Identity<LootBase> blocksDriedGhast();

        @NotNull Feature.Identity<LootBase> blocksDriedKelpBlock();

        @NotNull Feature.Identity<LootBase> blocksDripstoneBlock();

        @NotNull Feature.Identity<LootBase> blocksDropper();

        @NotNull Feature.Identity<LootBase> blocksEmeraldBlock();

        @NotNull Feature.Identity<LootBase> blocksEmeraldOre();

        @NotNull Feature.Identity<LootBase> blocksEnchantingTable();

        @NotNull Feature.Identity<LootBase> blocksEndRod();

        @NotNull Feature.Identity<LootBase> blocksEndStone();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBrickWall();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksEnderChest();

        @NotNull Feature.Identity<LootBase> blocksExposedChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksExposedCopper();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperBars();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperChain();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperChest();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksExposedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksExposedLightningRod();

        @NotNull Feature.Identity<LootBase> blocksFarmland();

        @NotNull Feature.Identity<LootBase> blocksFern();

        @NotNull Feature.Identity<LootBase> blocksFire();

        @NotNull Feature.Identity<LootBase> blocksFireCoral();

        @NotNull Feature.Identity<LootBase> blocksFireCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksFireCoralFan();

        @NotNull Feature.Identity<LootBase> blocksFireflyBush();

        @NotNull Feature.Identity<LootBase> blocksFletchingTable();

        @NotNull Feature.Identity<LootBase> blocksFlowerPot();

        @NotNull Feature.Identity<LootBase> blocksFloweringAzalea();

        @NotNull Feature.Identity<LootBase> blocksFloweringAzaleaLeaves();

        @NotNull Feature.Identity<LootBase> blocksFrogspawn();

        @NotNull Feature.Identity<LootBase> blocksFrostedIce();

        @NotNull Feature.Identity<LootBase> blocksFurnace();

        @NotNull Feature.Identity<LootBase> blocksGildedBlackstone();

        @NotNull Feature.Identity<LootBase> blocksGlass();

        @NotNull Feature.Identity<LootBase> blocksGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGlowLichen();

        @NotNull Feature.Identity<LootBase> blocksGlowstone();

        @NotNull Feature.Identity<LootBase> blocksGoldBlock();

        @NotNull Feature.Identity<LootBase> blocksGoldOre();

        @NotNull Feature.Identity<LootBase> blocksGranite();

        @NotNull Feature.Identity<LootBase> blocksGraniteSlab();

        @NotNull Feature.Identity<LootBase> blocksGraniteStairs();

        @NotNull Feature.Identity<LootBase> blocksGraniteWall();

        @NotNull Feature.Identity<LootBase> blocksGrassBlock();

        @NotNull Feature.Identity<LootBase> blocksGravel();

        @NotNull Feature.Identity<LootBase> blocksGrayBanner();

        @NotNull Feature.Identity<LootBase> blocksGrayBed();

        @NotNull Feature.Identity<LootBase> blocksGrayCandle();

        @NotNull Feature.Identity<LootBase> blocksGrayCandleCake();

        @NotNull Feature.Identity<LootBase> blocksGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayWool();

        @NotNull Feature.Identity<LootBase> blocksGreenBanner();

        @NotNull Feature.Identity<LootBase> blocksGreenBed();

        @NotNull Feature.Identity<LootBase> blocksGreenCandle();

        @NotNull Feature.Identity<LootBase> blocksGreenCandleCake();

        @NotNull Feature.Identity<LootBase> blocksGreenCarpet();

        @NotNull Feature.Identity<LootBase> blocksGreenConcrete();

        @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGreenTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenWool();

        @NotNull Feature.Identity<LootBase> blocksGrindstone();

        @NotNull Feature.Identity<LootBase> blocksHangingRoots();

        @NotNull Feature.Identity<LootBase> blocksHayBlock();

        @NotNull Feature.Identity<LootBase> blocksHeavyCore();

        @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksHoneyBlock();

        @NotNull Feature.Identity<LootBase> blocksHoneycombBlock();

        @NotNull Feature.Identity<LootBase> blocksHopper();

        @NotNull Feature.Identity<LootBase> blocksHornCoral();

        @NotNull Feature.Identity<LootBase> blocksHornCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksHornCoralFan();

        @NotNull Feature.Identity<LootBase> blocksIce();

        @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone();

        @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedDeepslate();

        @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedStone();

        @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksIronBars();

        @NotNull Feature.Identity<LootBase> blocksIronBlock();

        @NotNull Feature.Identity<LootBase> blocksIronChain();

        @NotNull Feature.Identity<LootBase> blocksIronDoor();

        @NotNull Feature.Identity<LootBase> blocksIronOre();

        @NotNull Feature.Identity<LootBase> blocksIronTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJackOLantern();

        @NotNull Feature.Identity<LootBase> blocksJukebox();

        @NotNull Feature.Identity<LootBase> blocksJungleButton();

        @NotNull Feature.Identity<LootBase> blocksJungleDoor();

        @NotNull Feature.Identity<LootBase> blocksJungleFence();

        @NotNull Feature.Identity<LootBase> blocksJungleFenceGate();

        @NotNull Feature.Identity<LootBase> blocksJungleHangingSign();

        @NotNull Feature.Identity<LootBase> blocksJungleLeaves();

        @NotNull Feature.Identity<LootBase> blocksJungleLog();

        @NotNull Feature.Identity<LootBase> blocksJunglePlanks();

        @NotNull Feature.Identity<LootBase> blocksJunglePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksJungleShelf();

        @NotNull Feature.Identity<LootBase> blocksJungleSign();

        @NotNull Feature.Identity<LootBase> blocksJungleSlab();

        @NotNull Feature.Identity<LootBase> blocksJungleStairs();

        @NotNull Feature.Identity<LootBase> blocksJungleTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJungleWood();

        @NotNull Feature.Identity<LootBase> blocksKelp();

        @NotNull Feature.Identity<LootBase> blocksKelpPlant();

        @NotNull Feature.Identity<LootBase> blocksLadder();

        @NotNull Feature.Identity<LootBase> blocksLantern();

        @NotNull Feature.Identity<LootBase> blocksLapisBlock();

        @NotNull Feature.Identity<LootBase> blocksLapisOre();

        @NotNull Feature.Identity<LootBase> blocksLargeAmethystBud();

        @NotNull Feature.Identity<LootBase> blocksLargeFern();

        @NotNull Feature.Identity<LootBase> blocksLavaCauldron();

        @NotNull Feature.Identity<LootBase> blocksLeafLitter();

        @NotNull Feature.Identity<LootBase> blocksLectern();

        @NotNull Feature.Identity<LootBase> blocksLever();

        @NotNull Feature.Identity<LootBase> blocksLightBlueBanner();

        @NotNull Feature.Identity<LootBase> blocksLightBlueBed();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCandle();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCandleCake();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueWool();

        @NotNull Feature.Identity<LootBase> blocksLightGrayBanner();

        @NotNull Feature.Identity<LootBase> blocksLightGrayBed();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCandle();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCandleCake();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLightGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayWool();

        @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksLightningRod();

        @NotNull Feature.Identity<LootBase> blocksLilac();

        @NotNull Feature.Identity<LootBase> blocksLilyOfTheValley();

        @NotNull Feature.Identity<LootBase> blocksLilyPad();

        @NotNull Feature.Identity<LootBase> blocksLimeBanner();

        @NotNull Feature.Identity<LootBase> blocksLimeBed();

        @NotNull Feature.Identity<LootBase> blocksLimeCandle();

        @NotNull Feature.Identity<LootBase> blocksLimeCandleCake();

        @NotNull Feature.Identity<LootBase> blocksLimeCarpet();

        @NotNull Feature.Identity<LootBase> blocksLimeConcrete();

        @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLimeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeWool();

        @NotNull Feature.Identity<LootBase> blocksLodestone();

        @NotNull Feature.Identity<LootBase> blocksLoom();

        @NotNull Feature.Identity<LootBase> blocksMagentaBanner();

        @NotNull Feature.Identity<LootBase> blocksMagentaBed();

        @NotNull Feature.Identity<LootBase> blocksMagentaCandle();

        @NotNull Feature.Identity<LootBase> blocksMagentaCandleCake();

        @NotNull Feature.Identity<LootBase> blocksMagentaCarpet();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcrete();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaWool();

        @NotNull Feature.Identity<LootBase> blocksMagmaBlock();

        @NotNull Feature.Identity<LootBase> blocksMangroveButton();

        @NotNull Feature.Identity<LootBase> blocksMangroveDoor();

        @NotNull Feature.Identity<LootBase> blocksMangroveFence();

        @NotNull Feature.Identity<LootBase> blocksMangroveFenceGate();

        @NotNull Feature.Identity<LootBase> blocksMangroveHangingSign();

        @NotNull Feature.Identity<LootBase> blocksMangroveLeaves();

        @NotNull Feature.Identity<LootBase> blocksMangroveLog();

        @NotNull Feature.Identity<LootBase> blocksMangrovePlanks();

        @NotNull Feature.Identity<LootBase> blocksMangrovePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksMangrovePropagule();

        @NotNull Feature.Identity<LootBase> blocksMangroveRoots();

        @NotNull Feature.Identity<LootBase> blocksMangroveShelf();

        @NotNull Feature.Identity<LootBase> blocksMangroveSign();

        @NotNull Feature.Identity<LootBase> blocksMangroveSlab();

        @NotNull Feature.Identity<LootBase> blocksMangroveStairs();

        @NotNull Feature.Identity<LootBase> blocksMangroveTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksMangroveWood();

        @NotNull Feature.Identity<LootBase> blocksMediumAmethystBud();

        @NotNull Feature.Identity<LootBase> blocksMelon();

        @NotNull Feature.Identity<LootBase> blocksMelonStem();

        @NotNull Feature.Identity<LootBase> blocksMossBlock();

        @NotNull Feature.Identity<LootBase> blocksMossCarpet();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestone();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickWall();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksMud();

        @NotNull Feature.Identity<LootBase> blocksMudBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksMudBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksMudBrickWall();

        @NotNull Feature.Identity<LootBase> blocksMudBricks();

        @NotNull Feature.Identity<LootBase> blocksMuddyMangroveRoots();

        @NotNull Feature.Identity<LootBase> blocksMushroomStem();

        @NotNull Feature.Identity<LootBase> blocksMycelium();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickFence();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickWall();

        @NotNull Feature.Identity<LootBase> blocksNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksNetherGoldOre();

        @NotNull Feature.Identity<LootBase> blocksNetherPortal();

        @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre();

        @NotNull Feature.Identity<LootBase> blocksNetherSprouts();

        @NotNull Feature.Identity<LootBase> blocksNetherWart();

        @NotNull Feature.Identity<LootBase> blocksNetherWartBlock();

        @NotNull Feature.Identity<LootBase> blocksNetheriteBlock();

        @NotNull Feature.Identity<LootBase> blocksNetherrack();

        @NotNull Feature.Identity<LootBase> blocksNoteBlock();

        @NotNull Feature.Identity<LootBase> blocksOakButton();

        @NotNull Feature.Identity<LootBase> blocksOakDoor();

        @NotNull Feature.Identity<LootBase> blocksOakFence();

        @NotNull Feature.Identity<LootBase> blocksOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksOakHangingSign();

        @NotNull Feature.Identity<LootBase> blocksOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksOakLog();

        @NotNull Feature.Identity<LootBase> blocksOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksOakSapling();

        @NotNull Feature.Identity<LootBase> blocksOakShelf();

        @NotNull Feature.Identity<LootBase> blocksOakSign();

        @NotNull Feature.Identity<LootBase> blocksOakSlab();

        @NotNull Feature.Identity<LootBase> blocksOakStairs();

        @NotNull Feature.Identity<LootBase> blocksOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksOakWood();

        @NotNull Feature.Identity<LootBase> blocksObserver();

        @NotNull Feature.Identity<LootBase> blocksObsidian();

        @NotNull Feature.Identity<LootBase> blocksOchreFroglight();

        @NotNull Feature.Identity<LootBase> blocksOpenEyeblossom();

        @NotNull Feature.Identity<LootBase> blocksOrangeBanner();

        @NotNull Feature.Identity<LootBase> blocksOrangeBed();

        @NotNull Feature.Identity<LootBase> blocksOrangeCandle();

        @NotNull Feature.Identity<LootBase> blocksOrangeCandleCake();

        @NotNull Feature.Identity<LootBase> blocksOrangeCarpet();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcrete();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksOrangeWool();

        @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksOxidizedChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopper();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBars();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChain();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChest();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksOxidizedLightningRod();

        @NotNull Feature.Identity<LootBase> blocksPackedIce();

        @NotNull Feature.Identity<LootBase> blocksPackedMud();

        @NotNull Feature.Identity<LootBase> blocksPaleHangingMoss();

        @NotNull Feature.Identity<LootBase> blocksPaleMossBlock();

        @NotNull Feature.Identity<LootBase> blocksPaleMossCarpet();

        @NotNull Feature.Identity<LootBase> blocksPaleOakButton();

        @NotNull Feature.Identity<LootBase> blocksPaleOakDoor();

        @NotNull Feature.Identity<LootBase> blocksPaleOakFence();

        @NotNull Feature.Identity<LootBase> blocksPaleOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksPaleOakHangingSign();

        @NotNull Feature.Identity<LootBase> blocksPaleOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksPaleOakLog();

        @NotNull Feature.Identity<LootBase> blocksPaleOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksPaleOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksPaleOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPaleOakShelf();

        @NotNull Feature.Identity<LootBase> blocksPaleOakSign();

        @NotNull Feature.Identity<LootBase> blocksPaleOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPaleOakStairs();

        @NotNull Feature.Identity<LootBase> blocksPaleOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksPaleOakWood();

        @NotNull Feature.Identity<LootBase> blocksPearlescentFroglight();

        @NotNull Feature.Identity<LootBase> blocksPeony();

        @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPiglinHead();

        @NotNull Feature.Identity<LootBase> blocksPinkBanner();

        @NotNull Feature.Identity<LootBase> blocksPinkBed();

        @NotNull Feature.Identity<LootBase> blocksPinkCandle();

        @NotNull Feature.Identity<LootBase> blocksPinkCandleCake();

        @NotNull Feature.Identity<LootBase> blocksPinkCarpet();

        @NotNull Feature.Identity<LootBase> blocksPinkConcrete();

        @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkPetals();

        @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPinkTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPinkWool();

        @NotNull Feature.Identity<LootBase> blocksPiston();

        @NotNull Feature.Identity<LootBase> blocksPitcherCrop();

        @NotNull Feature.Identity<LootBase> blocksPitcherPlant();

        @NotNull Feature.Identity<LootBase> blocksPlayerHead();

        @NotNull Feature.Identity<LootBase> blocksPodzol();

        @NotNull Feature.Identity<LootBase> blocksPointedDripstone();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesite();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedBasalt();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstone();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickWall();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBricks();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneButton();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstonePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneWall();

        @NotNull Feature.Identity<LootBase> blocksPolishedDeepslate();

        @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateWall();

        @NotNull Feature.Identity<LootBase> blocksPolishedDiorite();

        @NotNull Feature.Identity<LootBase> blocksPolishedDioriteSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedDioriteStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedGranite();

        @NotNull Feature.Identity<LootBase> blocksPolishedGraniteSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedGraniteStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedTuff();

        @NotNull Feature.Identity<LootBase> blocksPolishedTuffSlab();

        @NotNull Feature.Identity<LootBase> blocksPolishedTuffStairs();

        @NotNull Feature.Identity<LootBase> blocksPolishedTuffWall();

        @NotNull Feature.Identity<LootBase> blocksPoppy();

        @NotNull Feature.Identity<LootBase> blocksPotatoes();

        @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedAllium();

        @NotNull Feature.Identity<LootBase> blocksPottedAzaleaBush();

        @NotNull Feature.Identity<LootBase> blocksPottedAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksPottedBamboo();

        @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBlueOrchid();

        @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedCactus();

        @NotNull Feature.Identity<LootBase> blocksPottedCherrySapling();

        @NotNull Feature.Identity<LootBase> blocksPottedClosedEyeblossom();

        @NotNull Feature.Identity<LootBase> blocksPottedCornflower();

        @NotNull Feature.Identity<LootBase> blocksPottedCrimsonFungus();

        @NotNull Feature.Identity<LootBase> blocksPottedCrimsonRoots();

        @NotNull Feature.Identity<LootBase> blocksPottedDandelion();

        @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedDeadBush();

        @NotNull Feature.Identity<LootBase> blocksPottedFern();

        @NotNull Feature.Identity<LootBase> blocksPottedFloweringAzaleaBush();

        @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedLilyOfTheValley();

        @NotNull Feature.Identity<LootBase> blocksPottedMangrovePropagule();

        @NotNull Feature.Identity<LootBase> blocksPottedOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOpenEyeblossom();

        @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPottedPaleOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedPoppy();

        @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedRedTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedTorchflower();

        @NotNull Feature.Identity<LootBase> blocksPottedWarpedFungus();

        @NotNull Feature.Identity<LootBase> blocksPottedWarpedRoots();

        @NotNull Feature.Identity<LootBase> blocksPottedWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedWitherRose();

        @NotNull Feature.Identity<LootBase> blocksPowderSnow();

        @NotNull Feature.Identity<LootBase> blocksPowderSnowCauldron();

        @NotNull Feature.Identity<LootBase> blocksPoweredRail();

        @NotNull Feature.Identity<LootBase> blocksPrismarine();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBricks();

        @NotNull Feature.Identity<LootBase> blocksPrismarineSlab();

        @NotNull Feature.Identity<LootBase> blocksPrismarineStairs();

        @NotNull Feature.Identity<LootBase> blocksPrismarineWall();

        @NotNull Feature.Identity<LootBase> blocksPumpkin();

        @NotNull Feature.Identity<LootBase> blocksPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksPurpleBanner();

        @NotNull Feature.Identity<LootBase> blocksPurpleBed();

        @NotNull Feature.Identity<LootBase> blocksPurpleCandle();

        @NotNull Feature.Identity<LootBase> blocksPurpleCandleCake();

        @NotNull Feature.Identity<LootBase> blocksPurpleCarpet();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcrete();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleWool();

        @NotNull Feature.Identity<LootBase> blocksPurpurBlock();

        @NotNull Feature.Identity<LootBase> blocksPurpurPillar();

        @NotNull Feature.Identity<LootBase> blocksPurpurSlab();

        @NotNull Feature.Identity<LootBase> blocksPurpurStairs();

        @NotNull Feature.Identity<LootBase> blocksQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksQuartzBricks();

        @NotNull Feature.Identity<LootBase> blocksQuartzPillar();

        @NotNull Feature.Identity<LootBase> blocksQuartzSlab();

        @NotNull Feature.Identity<LootBase> blocksQuartzStairs();

        @NotNull Feature.Identity<LootBase> blocksRail();

        @NotNull Feature.Identity<LootBase> blocksRawCopperBlock();

        @NotNull Feature.Identity<LootBase> blocksRawGoldBlock();

        @NotNull Feature.Identity<LootBase> blocksRawIronBlock();

        @NotNull Feature.Identity<LootBase> blocksRedBanner();

        @NotNull Feature.Identity<LootBase> blocksRedBed();

        @NotNull Feature.Identity<LootBase> blocksRedCandle();

        @NotNull Feature.Identity<LootBase> blocksRedCandleCake();

        @NotNull Feature.Identity<LootBase> blocksRedCarpet();

        @NotNull Feature.Identity<LootBase> blocksRedConcrete();

        @NotNull Feature.Identity<LootBase> blocksRedConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksRedNetherBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksRedNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksRedNetherBrickWall();

        @NotNull Feature.Identity<LootBase> blocksRedNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksRedSand();

        @NotNull Feature.Identity<LootBase> blocksRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneWall();

        @NotNull Feature.Identity<LootBase> blocksRedShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksRedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedTulip();

        @NotNull Feature.Identity<LootBase> blocksRedWool();

        @NotNull Feature.Identity<LootBase> blocksRedstoneBlock();

        @NotNull Feature.Identity<LootBase> blocksRedstoneLamp();

        @NotNull Feature.Identity<LootBase> blocksRedstoneOre();

        @NotNull Feature.Identity<LootBase> blocksRedstoneTorch();

        @NotNull Feature.Identity<LootBase> blocksRedstoneWire();

        @NotNull Feature.Identity<LootBase> blocksReinforcedDeepslate();

        @NotNull Feature.Identity<LootBase> blocksRepeater();

        @NotNull Feature.Identity<LootBase> blocksResinBlock();

        @NotNull Feature.Identity<LootBase> blocksResinBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksResinBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksResinBrickWall();

        @NotNull Feature.Identity<LootBase> blocksResinBricks();

        @NotNull Feature.Identity<LootBase> blocksResinClump();

        @NotNull Feature.Identity<LootBase> blocksRespawnAnchor();

        @NotNull Feature.Identity<LootBase> blocksRootedDirt();

        @NotNull Feature.Identity<LootBase> blocksRoseBush();

        @NotNull Feature.Identity<LootBase> blocksSand();

        @NotNull Feature.Identity<LootBase> blocksSandstone();

        @NotNull Feature.Identity<LootBase> blocksSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSandstoneWall();

        @NotNull Feature.Identity<LootBase> blocksScaffolding();

        @NotNull Feature.Identity<LootBase> blocksSculk();

        @NotNull Feature.Identity<LootBase> blocksSculkCatalyst();

        @NotNull Feature.Identity<LootBase> blocksSculkSensor();

        @NotNull Feature.Identity<LootBase> blocksSculkShrieker();

        @NotNull Feature.Identity<LootBase> blocksSculkVein();

        @NotNull Feature.Identity<LootBase> blocksSeaLantern();

        @NotNull Feature.Identity<LootBase> blocksSeaPickle();

        @NotNull Feature.Identity<LootBase> blocksSeagrass();

        @NotNull Feature.Identity<LootBase> blocksShortDryGrass();

        @NotNull Feature.Identity<LootBase> blocksShortGrass();

        @NotNull Feature.Identity<LootBase> blocksShroomlight();

        @NotNull Feature.Identity<LootBase> blocksShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksSlimeBlock();

        @NotNull Feature.Identity<LootBase> blocksSmallAmethystBud();

        @NotNull Feature.Identity<LootBase> blocksSmallDripleaf();

        @NotNull Feature.Identity<LootBase> blocksSmithingTable();

        @NotNull Feature.Identity<LootBase> blocksSmoker();

        @NotNull Feature.Identity<LootBase> blocksSmoothBasalt();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartz();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartzSlab();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartzStairs();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSmoothStone();

        @NotNull Feature.Identity<LootBase> blocksSmoothStoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSnifferEgg();

        @NotNull Feature.Identity<LootBase> blocksSnow();

        @NotNull Feature.Identity<LootBase> blocksSnowBlock();

        @NotNull Feature.Identity<LootBase> blocksSoulCampfire();

        @NotNull Feature.Identity<LootBase> blocksSoulFire();

        @NotNull Feature.Identity<LootBase> blocksSoulLantern();

        @NotNull Feature.Identity<LootBase> blocksSoulSand();

        @NotNull Feature.Identity<LootBase> blocksSoulSoil();

        @NotNull Feature.Identity<LootBase> blocksSoulTorch();

        @NotNull Feature.Identity<LootBase> blocksSpawner();

        @NotNull Feature.Identity<LootBase> blocksSponge();

        @NotNull Feature.Identity<LootBase> blocksSporeBlossom();

        @NotNull Feature.Identity<LootBase> blocksSpruceButton();

        @NotNull Feature.Identity<LootBase> blocksSpruceDoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceFence();

        @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate();

        @NotNull Feature.Identity<LootBase> blocksSpruceHangingSign();

        @NotNull Feature.Identity<LootBase> blocksSpruceLeaves();

        @NotNull Feature.Identity<LootBase> blocksSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksSprucePlanks();

        @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksSpruceShelf();

        @NotNull Feature.Identity<LootBase> blocksSpruceSign();

        @NotNull Feature.Identity<LootBase> blocksSpruceSlab();

        @NotNull Feature.Identity<LootBase> blocksSpruceStairs();

        @NotNull Feature.Identity<LootBase> blocksSpruceTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStickyPiston();

        @NotNull Feature.Identity<LootBase> blocksStone();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickWall();

        @NotNull Feature.Identity<LootBase> blocksStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksStoneButton();

        @NotNull Feature.Identity<LootBase> blocksStonePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksStoneSlab();

        @NotNull Feature.Identity<LootBase> blocksStoneStairs();

        @NotNull Feature.Identity<LootBase> blocksStonecutter();

        @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedBambooBlock();

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedCherryLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedCherryWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonHyphae();

        @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonStem();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedMangroveLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedMangroveWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedWarpedHyphae();

        @NotNull Feature.Identity<LootBase> blocksStrippedWarpedStem();

        @NotNull Feature.Identity<LootBase> blocksSugarCane();

        @NotNull Feature.Identity<LootBase> blocksSunflower();

        @NotNull Feature.Identity<LootBase> blocksSuspiciousGravel();

        @NotNull Feature.Identity<LootBase> blocksSuspiciousSand();

        @NotNull Feature.Identity<LootBase> blocksSweetBerryBush();

        @NotNull Feature.Identity<LootBase> blocksTallDryGrass();

        @NotNull Feature.Identity<LootBase> blocksTallGrass();

        @NotNull Feature.Identity<LootBase> blocksTallSeagrass();

        @NotNull Feature.Identity<LootBase> blocksTarget();

        @NotNull Feature.Identity<LootBase> blocksTerracotta();

        @NotNull Feature.Identity<LootBase> blocksTintedGlass();

        @NotNull Feature.Identity<LootBase> blocksTnt();

        @NotNull Feature.Identity<LootBase> blocksTorch();

        @NotNull Feature.Identity<LootBase> blocksTorchflower();

        @NotNull Feature.Identity<LootBase> blocksTorchflowerCrop();

        @NotNull Feature.Identity<LootBase> blocksTrappedChest();

        @NotNull Feature.Identity<LootBase> blocksTrialSpawner();

        @NotNull Feature.Identity<LootBase> blocksTripwire();

        @NotNull Feature.Identity<LootBase> blocksTripwireHook();

        @NotNull Feature.Identity<LootBase> blocksTubeCoral();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralFan();

        @NotNull Feature.Identity<LootBase> blocksTuff();

        @NotNull Feature.Identity<LootBase> blocksTuffBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksTuffBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksTuffBrickWall();

        @NotNull Feature.Identity<LootBase> blocksTuffBricks();

        @NotNull Feature.Identity<LootBase> blocksTuffSlab();

        @NotNull Feature.Identity<LootBase> blocksTuffStairs();

        @NotNull Feature.Identity<LootBase> blocksTuffWall();

        @NotNull Feature.Identity<LootBase> blocksTurtleEgg();

        @NotNull Feature.Identity<LootBase> blocksTwistingVines();

        @NotNull Feature.Identity<LootBase> blocksTwistingVinesPlant();

        @NotNull Feature.Identity<LootBase> blocksVault();

        @NotNull Feature.Identity<LootBase> blocksVerdantFroglight();

        @NotNull Feature.Identity<LootBase> blocksVine();

        @NotNull Feature.Identity<LootBase> blocksWarpedButton();

        @NotNull Feature.Identity<LootBase> blocksWarpedDoor();

        @NotNull Feature.Identity<LootBase> blocksWarpedFence();

        @NotNull Feature.Identity<LootBase> blocksWarpedFenceGate();

        @NotNull Feature.Identity<LootBase> blocksWarpedFungus();

        @NotNull Feature.Identity<LootBase> blocksWarpedHangingSign();

        @NotNull Feature.Identity<LootBase> blocksWarpedHyphae();

        @NotNull Feature.Identity<LootBase> blocksWarpedNylium();

        @NotNull Feature.Identity<LootBase> blocksWarpedPlanks();

        @NotNull Feature.Identity<LootBase> blocksWarpedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksWarpedRoots();

        @NotNull Feature.Identity<LootBase> blocksWarpedShelf();

        @NotNull Feature.Identity<LootBase> blocksWarpedSign();

        @NotNull Feature.Identity<LootBase> blocksWarpedSlab();

        @NotNull Feature.Identity<LootBase> blocksWarpedStairs();

        @NotNull Feature.Identity<LootBase> blocksWarpedStem();

        @NotNull Feature.Identity<LootBase> blocksWarpedTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWarpedWartBlock();

        @NotNull Feature.Identity<LootBase> blocksWaterCauldron();

        @NotNull Feature.Identity<LootBase> blocksWaxedChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperBars();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperBlock();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperChain();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperChest();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBars();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChain();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChest();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedLightningRod();

        @NotNull Feature.Identity<LootBase> blocksWaxedLightningRod();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBars();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChain();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChest();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedLightningRod();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBars();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChain();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChest();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredLightningRod();

        @NotNull Feature.Identity<LootBase> blocksWeatheredChiseledCopper();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopper();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBars();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBulb();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChain();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChest();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperDoor();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGolemStatue();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGrate();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperLantern();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopperTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWeatheredLightningRod();

        @NotNull Feature.Identity<LootBase> blocksWeepingVines();

        @NotNull Feature.Identity<LootBase> blocksWeepingVinesPlant();

        @NotNull Feature.Identity<LootBase> blocksWetSponge();

        @NotNull Feature.Identity<LootBase> blocksWheat();

        @NotNull Feature.Identity<LootBase> blocksWhiteBanner();

        @NotNull Feature.Identity<LootBase> blocksWhiteBed();

        @NotNull Feature.Identity<LootBase> blocksWhiteCandle();

        @NotNull Feature.Identity<LootBase> blocksWhiteCandleCake();

        @NotNull Feature.Identity<LootBase> blocksWhiteCarpet();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcrete();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksWhiteWool();

        @NotNull Feature.Identity<LootBase> blocksWildflowers();

        @NotNull Feature.Identity<LootBase> blocksWitherRose();

        @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksYellowBanner();

        @NotNull Feature.Identity<LootBase> blocksYellowBed();

        @NotNull Feature.Identity<LootBase> blocksYellowCandle();

        @NotNull Feature.Identity<LootBase> blocksYellowCandleCake();

        @NotNull Feature.Identity<LootBase> blocksYellowCarpet();

        @NotNull Feature.Identity<LootBase> blocksYellowConcrete();

        @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksYellowTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowWool();

        @NotNull Feature.Identity<LootBase> blocksZombieHead();

        @NotNull Feature.Identity<LootBase> brushArmadillo();

        @NotNull Feature.Identity<LootBase> carvePumpkin();

        @NotNull Feature.Identity<LootBase> chargedCreeperCreeper();

        @NotNull Feature.Identity<LootBase> chargedCreeperPiglin();

        @NotNull Feature.Identity<LootBase> chargedCreeperRoot();

        @NotNull Feature.Identity<LootBase> chargedCreeperSkeleton();

        @NotNull Feature.Identity<LootBase> chargedCreeperWitherSkeleton();

        @NotNull Feature.Identity<LootBase> chargedCreeperZombie();

        @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft();

        @NotNull Feature.Identity<LootBase> chestsAncientCity();

        @NotNull Feature.Identity<LootBase> chestsAncientCityIceBox();

        @NotNull Feature.Identity<LootBase> chestsBastionBridge();

        @NotNull Feature.Identity<LootBase> chestsBastionHoglinStable();

        @NotNull Feature.Identity<LootBase> chestsBastionOther();

        @NotNull Feature.Identity<LootBase> chestsBastionTreasure();

        @NotNull Feature.Identity<LootBase> chestsBuriedTreasure();

        @NotNull Feature.Identity<LootBase> chestsDesertPyramid();

        @NotNull Feature.Identity<LootBase> chestsEndCityTreasure();

        @NotNull Feature.Identity<LootBase> chestsIglooChest();

        @NotNull Feature.Identity<LootBase> chestsJungleTemple();

        @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser();

        @NotNull Feature.Identity<LootBase> chestsNetherBridge();

        @NotNull Feature.Identity<LootBase> chestsPillagerOutpost();

        @NotNull Feature.Identity<LootBase> chestsRuinedPortal();

        @NotNull Feature.Identity<LootBase> chestsShipwreckMap();

        @NotNull Feature.Identity<LootBase> chestsShipwreckSupply();

        @NotNull Feature.Identity<LootBase> chestsShipwreckTreasure();

        @NotNull Feature.Identity<LootBase> chestsSimpleDungeon();

        @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCorridor();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCrossing();

        @NotNull Feature.Identity<LootBase> chestsStrongholdLibrary();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersCorridor();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersEntrance();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersection();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersectionBarrel();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersReward();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardCommon();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminous();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousCommon();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousRare();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousUnique();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardRare();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardUnique();

        @NotNull Feature.Identity<LootBase> chestsTrialChambersSupply();

        @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinBig();

        @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinSmall();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageArmorer();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageButcher();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageCartographer();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageDesertHouse();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageFisher();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageFletcher();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageMason();

        @NotNull Feature.Identity<LootBase> chestsVillageVillagePlainsHouse();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageSavannaHouse();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageShepherd();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageSnowyHouse();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageTaigaHouse();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageTannery();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageTemple();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageToolsmith();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith();

        @NotNull Feature.Identity<LootBase> chestsWoodlandMansion();

        @NotNull Feature.Identity<LootBase> dispensersTrialChambersChamber();

        @NotNull Feature.Identity<LootBase> dispensersTrialChambersCorridor();

        @NotNull Feature.Identity<LootBase> dispensersTrialChambersWater();

        @NotNull Feature.Identity<LootBase> entitiesAllay();

        @NotNull Feature.Identity<LootBase> entitiesArmadillo();

        @NotNull Feature.Identity<LootBase> entitiesArmorStand();

        @NotNull Feature.Identity<LootBase> entitiesAxolotl();

        @NotNull Feature.Identity<LootBase> entitiesBat();

        @NotNull Feature.Identity<LootBase> entitiesBee();

        @NotNull Feature.Identity<LootBase> entitiesBlaze();

        @NotNull Feature.Identity<LootBase> entitiesBogged();

        @NotNull Feature.Identity<LootBase> entitiesBreeze();

        @NotNull Feature.Identity<LootBase> entitiesCamel();

        @NotNull Feature.Identity<LootBase> entitiesCat();

        @NotNull Feature.Identity<LootBase> entitiesCaveSpider();

        @NotNull Feature.Identity<LootBase> entitiesChicken();

        @NotNull Feature.Identity<LootBase> entitiesCod();

        @NotNull Feature.Identity<LootBase> entitiesCopperGolem();

        @NotNull Feature.Identity<LootBase> entitiesCow();

        @NotNull Feature.Identity<LootBase> entitiesCreaking();

        @NotNull Feature.Identity<LootBase> entitiesCreeper();

        @NotNull Feature.Identity<LootBase> entitiesDolphin();

        @NotNull Feature.Identity<LootBase> entitiesDonkey();

        @NotNull Feature.Identity<LootBase> entitiesDrowned();

        @NotNull Feature.Identity<LootBase> entitiesElderGuardian();

        @NotNull Feature.Identity<LootBase> entitiesEnderDragon();

        @NotNull Feature.Identity<LootBase> entitiesEnderman();

        @NotNull Feature.Identity<LootBase> entitiesEndermite();

        @NotNull Feature.Identity<LootBase> entitiesEvoker();

        @NotNull Feature.Identity<LootBase> entitiesFox();

        @NotNull Feature.Identity<LootBase> entitiesFrog();

        @NotNull Feature.Identity<LootBase> entitiesGhast();

        @NotNull Feature.Identity<LootBase> entitiesGiant();

        @NotNull Feature.Identity<LootBase> entitiesGlowSquid();

        @NotNull Feature.Identity<LootBase> entitiesGoat();

        @NotNull Feature.Identity<LootBase> entitiesGuardian();

        @NotNull Feature.Identity<LootBase> entitiesHappyGhast();

        @NotNull Feature.Identity<LootBase> entitiesHoglin();

        @NotNull Feature.Identity<LootBase> entitiesHorse();

        @NotNull Feature.Identity<LootBase> entitiesHusk();

        @NotNull Feature.Identity<LootBase> entitiesIllusioner();

        @NotNull Feature.Identity<LootBase> entitiesIronGolem();

        @NotNull Feature.Identity<LootBase> entitiesLlama();

        @NotNull Feature.Identity<LootBase> entitiesMagmaCube();

        @NotNull Feature.Identity<LootBase> entitiesMannequin();

        @NotNull Feature.Identity<LootBase> entitiesMooshroom();

        @NotNull Feature.Identity<LootBase> entitiesMule();

        @NotNull Feature.Identity<LootBase> entitiesOcelot();

        @NotNull Feature.Identity<LootBase> entitiesPanda();

        @NotNull Feature.Identity<LootBase> entitiesParrot();

        @NotNull Feature.Identity<LootBase> entitiesPhantom();

        @NotNull Feature.Identity<LootBase> entitiesPig();

        @NotNull Feature.Identity<LootBase> entitiesPiglin();

        @NotNull Feature.Identity<LootBase> entitiesPiglinBrute();

        @NotNull Feature.Identity<LootBase> entitiesPillager();

        @NotNull Feature.Identity<LootBase> entitiesPlayer();

        @NotNull Feature.Identity<LootBase> entitiesPolarBear();

        @NotNull Feature.Identity<LootBase> entitiesPufferfish();

        @NotNull Feature.Identity<LootBase> entitiesRabbit();

        @NotNull Feature.Identity<LootBase> entitiesRavager();

        @NotNull Feature.Identity<LootBase> entitiesSalmon();

        @NotNull Feature.Identity<LootBase> entitiesSheep();

        @NotNull Feature.Identity<LootBase> entitiesSheepBlack();

        @NotNull Feature.Identity<LootBase> entitiesSheepBlue();

        @NotNull Feature.Identity<LootBase> entitiesSheepBrown();

        @NotNull Feature.Identity<LootBase> entitiesSheepCyan();

        @NotNull Feature.Identity<LootBase> entitiesSheepGray();

        @NotNull Feature.Identity<LootBase> entitiesSheepGreen();

        @NotNull Feature.Identity<LootBase> entitiesSheepLightBlue();

        @NotNull Feature.Identity<LootBase> entitiesSheepLightGray();

        @NotNull Feature.Identity<LootBase> entitiesSheepLime();

        @NotNull Feature.Identity<LootBase> entitiesSheepMagenta();

        @NotNull Feature.Identity<LootBase> entitiesSheepOrange();

        @NotNull Feature.Identity<LootBase> entitiesSheepPink();

        @NotNull Feature.Identity<LootBase> entitiesSheepPurple();

        @NotNull Feature.Identity<LootBase> entitiesSheepRed();

        @NotNull Feature.Identity<LootBase> entitiesSheepWhite();

        @NotNull Feature.Identity<LootBase> entitiesSheepYellow();

        @NotNull Feature.Identity<LootBase> entitiesShulker();

        @NotNull Feature.Identity<LootBase> entitiesSilverfish();

        @NotNull Feature.Identity<LootBase> entitiesSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesSkeletonHorse();

        @NotNull Feature.Identity<LootBase> entitiesSlime();

        @NotNull Feature.Identity<LootBase> entitiesSniffer();

        @NotNull Feature.Identity<LootBase> entitiesSnowGolem();

        @NotNull Feature.Identity<LootBase> entitiesSpider();

        @NotNull Feature.Identity<LootBase> entitiesSquid();

        @NotNull Feature.Identity<LootBase> entitiesStray();

        @NotNull Feature.Identity<LootBase> entitiesStrider();

        @NotNull Feature.Identity<LootBase> entitiesTadpole();

        @NotNull Feature.Identity<LootBase> entitiesTraderLlama();

        @NotNull Feature.Identity<LootBase> entitiesTropicalFish();

        @NotNull Feature.Identity<LootBase> entitiesTurtle();

        @NotNull Feature.Identity<LootBase> entitiesVex();

        @NotNull Feature.Identity<LootBase> entitiesVillager();

        @NotNull Feature.Identity<LootBase> entitiesVindicator();

        @NotNull Feature.Identity<LootBase> entitiesWanderingTrader();

        @NotNull Feature.Identity<LootBase> entitiesWarden();

        @NotNull Feature.Identity<LootBase> entitiesWitch();

        @NotNull Feature.Identity<LootBase> entitiesWither();

        @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesWolf();

        @NotNull Feature.Identity<LootBase> entitiesZoglin();

        @NotNull Feature.Identity<LootBase> entitiesZombie();

        @NotNull Feature.Identity<LootBase> entitiesZombieHorse();

        @NotNull Feature.Identity<LootBase> entitiesZombieVillager();

        @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamber();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamberMelee();

        @NotNull Feature.Identity<LootBase> equipmentTrialChamberRanged();

        @NotNull Feature.Identity<LootBase> gameplayArmadilloShed();

        @NotNull Feature.Identity<LootBase> gameplayCatMorningGift();

        @NotNull Feature.Identity<LootBase> gameplayChickenLay();

        @NotNull Feature.Identity<LootBase> gameplayFishing();

        @NotNull Feature.Identity<LootBase> gameplayFishingFish();

        @NotNull Feature.Identity<LootBase> gameplayFishingJunk();

        @NotNull Feature.Identity<LootBase> gameplayFishingTreasure();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageArmorerGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageBabyGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageButcherGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageCartographerGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageClericGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFarmerGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFishermanGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFletcherGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLeatherworkerGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLibrarianGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageMasonGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageShepherdGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageToolsmithGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageUnemployedGift();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageWeaponsmithGift();

        @NotNull Feature.Identity<LootBase> gameplayPandaSneeze();

        @NotNull Feature.Identity<LootBase> gameplayPiglinBartering();

        @NotNull Feature.Identity<LootBase> gameplaySnifferDigging();

        @NotNull Feature.Identity<LootBase> gameplayTurtleGrow();

        @NotNull Feature.Identity<LootBase> harvestBeehive();

        @NotNull Feature.Identity<LootBase> harvestCaveVine();

        @NotNull Feature.Identity<LootBase> harvestSweetBerryBush();

        @NotNull Feature.Identity<LootBase> potsTrialChambersCorridor();

        @NotNull Feature.Identity<LootBase> shearingBogged();

        @NotNull Feature.Identity<LootBase> shearingMooshroom();

        @NotNull Feature.Identity<LootBase> shearingMooshroomBrown();

        @NotNull Feature.Identity<LootBase> shearingMooshroomRed();

        @NotNull Feature.Identity<LootBase> shearingSheep();

        @NotNull Feature.Identity<LootBase> shearingSheepBlack();

        @NotNull Feature.Identity<LootBase> shearingSheepBlue();

        @NotNull Feature.Identity<LootBase> shearingSheepBrown();

        @NotNull Feature.Identity<LootBase> shearingSheepCyan();

        @NotNull Feature.Identity<LootBase> shearingSheepGray();

        @NotNull Feature.Identity<LootBase> shearingSheepGreen();

        @NotNull Feature.Identity<LootBase> shearingSheepLightBlue();

        @NotNull Feature.Identity<LootBase> shearingSheepLightGray();

        @NotNull Feature.Identity<LootBase> shearingSheepLime();

        @NotNull Feature.Identity<LootBase> shearingSheepMagenta();

        @NotNull Feature.Identity<LootBase> shearingSheepOrange();

        @NotNull Feature.Identity<LootBase> shearingSheepPink();

        @NotNull Feature.Identity<LootBase> shearingSheepPurple();

        @NotNull Feature.Identity<LootBase> shearingSheepRed();

        @NotNull Feature.Identity<LootBase> shearingSheepWhite();

        @NotNull Feature.Identity<LootBase> shearingSheepYellow();

        @NotNull Feature.Identity<LootBase> shearingSnowGolem();

        @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberConsumables();

        @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberKey();

        @NotNull Feature.Identity<LootBase> spawnersTrialChamberConsumables();

        @NotNull Feature.Identity<LootBase> spawnersTrialChamberItemsToDropWhenOminous();

        @NotNull Feature.Identity<LootBase> spawnersTrialChamberKey();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1216Platform.Commands {

        @NotNull Feature.Identity<CommandBase> fetchprofile();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingLavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingLavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingWaterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidFlowingWaterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidLavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fluidWaterFalling();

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
    interface Images {

        @Nullable Resource<Image> blockAcaciaDoorBottom();

        @Nullable Resource<Image> blockAcaciaDoorTop();

        @Nullable Resource<Image> blockAcaciaLeaves();

        @Nullable Resource<Image> blockAcaciaLog();

        @Nullable Resource<Image> blockAcaciaLogTop();

        @Nullable Resource<Image> blockAcaciaPlanks();

        @Nullable Resource<Image> blockAcaciaSapling();

        @Nullable Resource<Image> blockAcaciaShelf();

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

        @Nullable Resource<Image> blockBambooShelf();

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

        @Nullable Resource<Image> blockBirchShelf();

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

        @Nullable Resource<Image> blockCherryLeaves();

        @Nullable Resource<Image> blockCherryLog();

        @Nullable Resource<Image> blockCherryLogTop();

        @Nullable Resource<Image> blockCherryPlanks();

        @Nullable Resource<Image> blockCherrySapling();

        @Nullable Resource<Image> blockCherryShelf();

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

        @Nullable Resource<Image> blockChiseledResinBricks();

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

        @Nullable Resource<Image> blockCrimsonNylium();

        @Nullable Resource<Image> blockCrimsonNyliumSide();

        @Nullable Resource<Image> blockCrimsonPlanks();

        @Nullable Resource<Image> blockCrimsonRoots();

        @Nullable Resource<Image> blockCrimsonRootsPot();

        @Nullable Resource<Image> blockCrimsonShelf();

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

        @Nullable Resource<Image> blockDarkOakShelf();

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

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockJungleDoorBottom();

        @Nullable Resource<Image> blockJungleDoorTop();

        @Nullable Resource<Image> blockJungleLeaves();

        @Nullable Resource<Image> blockJungleLog();

        @Nullable Resource<Image> blockJungleLogTop();

        @Nullable Resource<Image> blockJunglePlanks();

        @Nullable Resource<Image> blockJungleSapling();

        @Nullable Resource<Image> blockJungleShelf();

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

        @Nullable Resource<Image> blockMangroveShelf();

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

        @Nullable Resource<Image> blockOakShelf();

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

        @Nullable Resource<Image> blockPackedMud();

        @Nullable Resource<Image> blockPaleHangingMoss();

        @Nullable Resource<Image> blockPaleHangingMossTip();

        @Nullable Resource<Image> blockPaleMossBlock();

        @Nullable Resource<Image> blockPaleMossCarpet();

        @Nullable Resource<Image> blockPaleMossCarpetSideSmall();

        @Nullable Resource<Image> blockPaleMossCarpetSideTall();

        @Nullable Resource<Image> blockPaleOakDoorBottom();

        @Nullable Resource<Image> blockPaleOakDoorTop();

        @Nullable Resource<Image> blockPaleOakLeaves();

        @Nullable Resource<Image> blockPaleOakLog();

        @Nullable Resource<Image> blockPaleOakLogTop();

        @Nullable Resource<Image> blockPaleOakPlanks();

        @Nullable Resource<Image> blockPaleOakSapling();

        @Nullable Resource<Image> blockPaleOakShelf();

        @Nullable Resource<Image> blockPaleOakTrapdoor();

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

        @Nullable Resource<Image> blockSpruceShelf();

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

        @Nullable Resource<Image> blockStrippedPaleOakLog();

        @Nullable Resource<Image> blockStrippedPaleOakLogTop();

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

        @Nullable Resource<Image> blockWarpedNylium();

        @Nullable Resource<Image> blockWarpedNyliumSide();

        @Nullable Resource<Image> blockWarpedPlanks();

        @Nullable Resource<Image> blockWarpedRoots();

        @Nullable Resource<Image> blockWarpedRootsPot();

        @Nullable Resource<Image> blockWarpedShelf();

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

        @Nullable Resource<Image> colormapDryFoliage();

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

        @Nullable Resource<Image> entityBoatPaleOak();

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

        @Nullable Resource<Image> entityChestBoatSpruce();

        @Nullable Resource<Image> entityChickenColdChicken();

        @Nullable Resource<Image> entityChickenTemperateChicken();

        @Nullable Resource<Image> entityChickenWarmChicken();

        @Nullable Resource<Image> entityConduitBase();

        @Nullable Resource<Image> entityConduitBreakParticle();

        @Nullable Resource<Image> entityConduitCage();

        @Nullable Resource<Image> entityConduitClosedEye();

        @Nullable Resource<Image> entityConduitOpenEye();

        @Nullable Resource<Image> entityConduitWind();

        @Nullable Resource<Image> entityConduitWindVertical();

        @Nullable Resource<Image> entityCopperGolemCopperGolem();

        @Nullable Resource<Image> entityCopperGolemCopperGolemEyes();

        @Nullable Resource<Image> entityCopperGolemExposedCopperGolem();

        @Nullable Resource<Image> entityCopperGolemExposedCopperGolemEyes();

        @Nullable Resource<Image> entityCopperGolemOxidizedCopperGolem();

        @Nullable Resource<Image> entityCopperGolemOxidizedCopperGolemEyes();

        @Nullable Resource<Image> entityCopperGolemWeatheredCopperGolem();

        @Nullable Resource<Image> entityCopperGolemWeatheredCopperGolemEyes();

        @Nullable Resource<Image> entityCowBrownMooshroom();

        @Nullable Resource<Image> entityCowColdCow();

        @Nullable Resource<Image> entityCowRedMooshroom();

        @Nullable Resource<Image> entityCowTemperateCow();

        @Nullable Resource<Image> entityCowWarmCow();

        @Nullable Resource<Image> entityCreakingCreaking();

        @Nullable Resource<Image> entityCreakingCreakingEyes();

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

        @Nullable Resource<Image> entityEquipmentLlamaBodyWhite();

        @Nullable Resource<Image> entityEquipmentLlamaBodyYellow();

        @Nullable Resource<Image> entityEquipmentMuleSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentPigSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentSkeletonHorseSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentStriderSaddleSaddle();

        @Nullable Resource<Image> entityEquipmentWingsElytra();

        @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScute();

        @Nullable Resource<Image> entityEquipmentWolfBodyArmadilloScuteOverlay();

        @Nullable Resource<Image> entityEquipmentZombieHorseSaddleSaddle();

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

        @Nullable Resource<Image> entityGhastHappyGhast();

        @Nullable Resource<Image> entityGhastHappyGhastBaby();

        @Nullable Resource<Image> entityGhastHappyGhastRopes();

        @Nullable Resource<Image> entityGoatGoat();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

        @Nullable Resource<Image> entityHoglinHoglin();

        @Nullable Resource<Image> entityHoglinZoglin();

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

        @Nullable Resource<Image> entityPigColdPig();

        @Nullable Resource<Image> entityPigTemperatePig();

        @Nullable Resource<Image> entityPigWarmPig();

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

        @Nullable Resource<Image> entitySheepSheepWool();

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

        @Nullable Resource<Image> entitySignsHangingPaleOak();

        @Nullable Resource<Image> entitySignsHangingSpruce();

        @Nullable Resource<Image> entitySignsHangingWarped();

        @Nullable Resource<Image> entitySignsJungle();

        @Nullable Resource<Image> entitySignsMangrove();

        @Nullable Resource<Image> entitySignsOak();

        @Nullable Resource<Image> entitySignsPaleOak();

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

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> entityWolfWolfArmorCrackinessMedium();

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

        @Nullable Resource<Image> environmentEndFlash();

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

        @Nullable Resource<Image> guiHangingSignsPaleOak();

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

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundLarge();

        @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundSmall();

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

        @Nullable Resource<Image> guiSpritesContainerSlotPickaxe();

        @Nullable Resource<Image> guiSpritesContainerSlotPotion();

        @Nullable Resource<Image> guiSpritesContainerSlotQuartz();

        @Nullable Resource<Image> guiSpritesContainerSlotRedstoneDust();

        @Nullable Resource<Image> guiSpritesContainerSlotSaddle();

        @Nullable Resource<Image> guiSpritesContainerSlotShield();

        @Nullable Resource<Image> guiSpritesContainerSlotShovel();

        @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> guiSpritesContainerSlotSmithingTemplateNetheriteUpgrade();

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

        @Nullable Resource<Image> guiSpritesToastNowPlaying();

        @Nullable Resource<Image> guiSpritesToastRecipe();

        @Nullable Resource<Image> guiSpritesToastRecipeBook();

        @Nullable Resource<Image> guiSpritesToastRightClick();

        @Nullable Resource<Image> guiSpritesToastSocialInteractions();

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

        @Nullable Resource<Image> itemBrownDye();

        @Nullable Resource<Image> itemBrownEgg();

        @Nullable Resource<Image> itemBrownHarness();

        @Nullable Resource<Image> itemBrush();

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemBundle();

        @Nullable Resource<Image> itemBundleOpenBack();

        @Nullable Resource<Image> itemBundleOpenFront();

        @Nullable Resource<Image> itemBurnPotterySherd();

        @Nullable Resource<Image> itemCake();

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

        @Nullable Resource<Image> itemCopperNugget();

        @Nullable Resource<Image> itemCopperPickaxe();

        @Nullable Resource<Image> itemCopperShovel();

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

        @Nullable Resource<Image> itemCyanDye();

        @Nullable Resource<Image> itemCyanHarness();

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

        @Nullable Resource<Image> itemFilledMapMarkings();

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

        @Nullable Resource<Image> itemGoldenPickaxe();

        @Nullable Resource<Image> itemGoldenShovel();

        @Nullable Resource<Image> itemGoldenSword();

        @Nullable Resource<Image> itemGrayBundle();

        @Nullable Resource<Image> itemGrayBundleOpenBack();

        @Nullable Resource<Image> itemGrayBundleOpenFront();

        @Nullable Resource<Image> itemGrayCandle();

        @Nullable Resource<Image> itemGrayDye();

        @Nullable Resource<Image> itemGrayHarness();

        @Nullable Resource<Image> itemGreenBundle();

        @Nullable Resource<Image> itemGreenBundleOpenBack();

        @Nullable Resource<Image> itemGreenBundleOpenFront();

        @Nullable Resource<Image> itemGreenCandle();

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

        @Nullable Resource<Image> itemLeafLitter();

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

        @Nullable Resource<Image> itemLightBlueBundle();

        @Nullable Resource<Image> itemLightBlueBundleOpenBack();

        @Nullable Resource<Image> itemLightBlueBundleOpenFront();

        @Nullable Resource<Image> itemLightBlueCandle();

        @Nullable Resource<Image> itemLightBlueDye();

        @Nullable Resource<Image> itemLightBlueHarness();

        @Nullable Resource<Image> itemLightGrayBundle();

        @Nullable Resource<Image> itemLightGrayBundleOpenBack();

        @Nullable Resource<Image> itemLightGrayBundleOpenFront();

        @Nullable Resource<Image> itemLightGrayCandle();

        @Nullable Resource<Image> itemLightGrayDye();

        @Nullable Resource<Image> itemLightGrayHarness();

        @Nullable Resource<Image> itemLimeBundle();

        @Nullable Resource<Image> itemLimeBundleOpenBack();

        @Nullable Resource<Image> itemLimeBundleOpenFront();

        @Nullable Resource<Image> itemLimeCandle();

        @Nullable Resource<Image> itemLimeDye();

        @Nullable Resource<Image> itemLimeHarness();

        @Nullable Resource<Image> itemLingeringPotion();

        @Nullable Resource<Image> itemLlamaSpawnEgg();

        @Nullable Resource<Image> itemMace();

        @Nullable Resource<Image> itemMagentaBundle();

        @Nullable Resource<Image> itemMagentaBundleOpenBack();

        @Nullable Resource<Image> itemMagentaBundleOpenFront();

        @Nullable Resource<Image> itemMagentaCandle();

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

        @Nullable Resource<Image> itemMusicDiscCat();

        @Nullable Resource<Image> itemMusicDiscChirp();

        @Nullable Resource<Image> itemMusicDiscCreator();

        @Nullable Resource<Image> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Image> itemMusicDiscFar();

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

        @Nullable Resource<Image> itemOcelotSpawnEgg();

        @Nullable Resource<Image> itemOminousBottle();

        @Nullable Resource<Image> itemOminousTrialKey();

        @Nullable Resource<Image> itemOrangeBundle();

        @Nullable Resource<Image> itemOrangeBundleOpenBack();

        @Nullable Resource<Image> itemOrangeBundleOpenFront();

        @Nullable Resource<Image> itemOrangeCandle();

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

        @Nullable Resource<Image> itemPinkDye();

        @Nullable Resource<Image> itemPinkHarness();

        @Nullable Resource<Image> itemPinkPetals();

        @Nullable Resource<Image> itemPitcherPlant();

        @Nullable Resource<Image> itemPitcherPod();

        @Nullable Resource<Image> itemPlentyPotterySherd();

        @Nullable Resource<Image> itemPointedDripstone();

        @Nullable Resource<Image> itemPoisonousPotato();

        @Nullable Resource<Image> itemPolarBearSpawnEgg();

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

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemStraySpawnEgg();

        @Nullable Resource<Image> itemStriderSpawnEgg();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemStructureVoid();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemSugarCane();

        @Nullable Resource<Image> itemSuspiciousStew();

        @Nullable Resource<Image> itemSweetBerries();

        @Nullable Resource<Image> itemTadpoleBucket();

        @Nullable Resource<Image> itemTadpoleSpawnEgg();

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

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

        @Nullable Resource<Image> itemYellowBundle();

        @Nullable Resource<Image> itemYellowBundleOpenBack();

        @Nullable Resource<Image> itemYellowBundleOpenFront();

        @Nullable Resource<Image> itemYellowCandle();

        @Nullable Resource<Image> itemYellowDye();

        @Nullable Resource<Image> itemYellowHarness();

        @Nullable Resource<Image> itemZoglinSpawnEgg();

        @Nullable Resource<Image> itemZombieHorseSpawnEgg();

        @Nullable Resource<Image> itemZombieSpawnEgg();

        @Nullable Resource<Image> itemZombieVillagerSpawnEgg();

        @Nullable Resource<Image> itemZombifiedPiglinSpawnEgg();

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

        @Nullable Resource<Image> particleOminousSpawning();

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

        @Nullable Resource<Image> trimsColorPalettesCopperDarker();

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

        @Nullable Resource<Image> trimsColorPalettesResin();

        @Nullable Resource<Image> trimsColorPalettesTrimPalette();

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

        @Nullable Resource<Model> blockAcaciaHangingSign();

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

        @Nullable Resource<Model> blockBambooShelf();

        @Nullable Resource<Model> blockBambooShelfCenter();

        @Nullable Resource<Model> blockBambooShelfInventory();

        @Nullable Resource<Model> blockBambooShelfLeft();

        @Nullable Resource<Model> blockBambooShelfRight();

        @Nullable Resource<Model> blockBambooShelfUnconnected();

        @Nullable Resource<Model> blockBambooShelfUnpowered();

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

        @Nullable Resource<Model> blockBirchHangingSign();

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

        @Nullable Resource<Model> blockCherryShelf();

        @Nullable Resource<Model> blockCherryShelfCenter();

        @Nullable Resource<Model> blockCherryShelfInventory();

        @Nullable Resource<Model> blockCherryShelfLeft();

        @Nullable Resource<Model> blockCherryShelfRight();

        @Nullable Resource<Model> blockCherryShelfUnconnected();

        @Nullable Resource<Model> blockCherryShelfUnpowered();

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

        @Nullable Resource<Model> blockChiseledResinBricks();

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

        @Nullable Resource<Model> blockCrimsonHangingSign();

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

        @Nullable Resource<Model> blockDarkOakShelf();

        @Nullable Resource<Model> blockDarkOakShelfCenter();

        @Nullable Resource<Model> blockDarkOakShelfInventory();

        @Nullable Resource<Model> blockDarkOakShelfLeft();

        @Nullable Resource<Model> blockDarkOakShelfRight();

        @Nullable Resource<Model> blockDarkOakShelfUnconnected();

        @Nullable Resource<Model> blockDarkOakShelfUnpowered();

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

        @Nullable Resource<Model> blockJungleHangingSign();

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

        @Nullable Resource<Model> blockMangroveShelf();

        @Nullable Resource<Model> blockMangroveShelfCenter();

        @Nullable Resource<Model> blockMangroveShelfInventory();

        @Nullable Resource<Model> blockMangroveShelfLeft();

        @Nullable Resource<Model> blockMangroveShelfRight();

        @Nullable Resource<Model> blockMangroveShelfUnconnected();

        @Nullable Resource<Model> blockMangroveShelfUnpowered();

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

        @Nullable Resource<Model> blockOakHangingSign();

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

        @Nullable Resource<Model> blockOpenEyeblossom();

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

        @Nullable Resource<Model> blockPaleOakHangingSign();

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

        @Nullable Resource<Model> blockPaleOakSign();

        @Nullable Resource<Model> blockPaleOakSlab();

        @Nullable Resource<Model> blockPaleOakSlabTop();

        @Nullable Resource<Model> blockPaleOakStairs();

        @Nullable Resource<Model> blockPaleOakStairsInner();

        @Nullable Resource<Model> blockPaleOakStairsOuter();

        @Nullable Resource<Model> blockPaleOakTrapdoorBottom();

        @Nullable Resource<Model> blockPaleOakTrapdoorOpen();

        @Nullable Resource<Model> blockPaleOakTrapdoorTop();

        @Nullable Resource<Model> blockPaleOakWood();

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

        @Nullable Resource<Model> blockPottedClosedEyeblossom();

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

        @Nullable Resource<Model> blockPottedOpenEyeblossom();

        @Nullable Resource<Model> blockPottedOrangeTulip();

        @Nullable Resource<Model> blockPottedOxeyeDaisy();

        @Nullable Resource<Model> blockPottedPaleOakSapling();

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

        @Nullable Resource<Model> blockSpruceShelf();

        @Nullable Resource<Model> blockSpruceShelfCenter();

        @Nullable Resource<Model> blockSpruceShelfInventory();

        @Nullable Resource<Model> blockSpruceShelfLeft();

        @Nullable Resource<Model> blockSpruceShelfRight();

        @Nullable Resource<Model> blockSpruceShelfUnconnected();

        @Nullable Resource<Model> blockSpruceShelfUnpowered();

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

        @Nullable Resource<Model> blockStrippedPaleOakLog();

        @Nullable Resource<Model> blockStrippedPaleOakLogHorizontal();

        @Nullable Resource<Model> blockStrippedPaleOakWood();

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

        @Nullable Resource<Model> blockTallDryGrass();

        @Nullable Resource<Model> blockTallGrassBottom();

        @Nullable Resource<Model> blockTallGrassTop();

        @Nullable Resource<Model> blockTallSeagrassBottom();

        @Nullable Resource<Model> blockTallSeagrassTop();

        @Nullable Resource<Model> blockTarget();

        @Nullable Resource<Model> blockTemplateAnvil();

        @Nullable Resource<Model> blockTemplateAzalea();

        @Nullable Resource<Model> blockTemplateBarsCap();

        @Nullable Resource<Model> blockTemplateBarsCapAlt();

        @Nullable Resource<Model> blockTemplateBarsPost();

        @Nullable Resource<Model> blockTemplateBarsPostEnds();

        @Nullable Resource<Model> blockTemplateBarsSide();

        @Nullable Resource<Model> blockTemplateBarsSideAlt();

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

        @Nullable Resource<Model> blockTemplateWallPost();

        @Nullable Resource<Model> blockTemplateWallSide();

        @Nullable Resource<Model> blockTemplateWallSideTall();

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

        @Nullable Resource<Model> blockWarpedHangingSign();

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

        @Nullable Resource<Model> blockWildflowers1();

        @Nullable Resource<Model> blockWildflowers2();

        @Nullable Resource<Model> blockWildflowers3();

        @Nullable Resource<Model> blockWildflowers4();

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

        @Nullable Resource<Model> itemBlackBed();

        @Nullable Resource<Model> itemBlackBundle();

        @Nullable Resource<Model> itemBlackBundleOpenBack();

        @Nullable Resource<Model> itemBlackBundleOpenFront();

        @Nullable Resource<Model> itemBlackCandle();

        @Nullable Resource<Model> itemBlackDye();

        @Nullable Resource<Model> itemBlackHarness();

        @Nullable Resource<Model> itemBlackShulkerBox();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBladePotterySherd();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlazeSpawnEgg();

        @Nullable Resource<Model> itemBlueBed();

        @Nullable Resource<Model> itemBlueBundle();

        @Nullable Resource<Model> itemBlueBundleOpenBack();

        @Nullable Resource<Model> itemBlueBundleOpenFront();

        @Nullable Resource<Model> itemBlueCandle();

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

        @Nullable Resource<Model> itemBrownBed();

        @Nullable Resource<Model> itemBrownBundle();

        @Nullable Resource<Model> itemBrownBundleOpenBack();

        @Nullable Resource<Model> itemBrownBundleOpenFront();

        @Nullable Resource<Model> itemBrownCandle();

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

        @Nullable Resource<Model> itemBurnPotterySherd();

        @Nullable Resource<Model> itemBush();

        @Nullable Resource<Model> itemCactusFlower();

        @Nullable Resource<Model> itemCake();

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

        @Nullable Resource<Model> itemCopperNugget();

        @Nullable Resource<Model> itemCopperPickaxe();

        @Nullable Resource<Model> itemCopperShovel();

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

        @Nullable Resource<Model> itemCyanBed();

        @Nullable Resource<Model> itemCyanBundle();

        @Nullable Resource<Model> itemCyanBundleOpenBack();

        @Nullable Resource<Model> itemCyanBundleOpenFront();

        @Nullable Resource<Model> itemCyanCandle();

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

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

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

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGrayBed();

        @Nullable Resource<Model> itemGrayBundle();

        @Nullable Resource<Model> itemGrayBundleOpenBack();

        @Nullable Resource<Model> itemGrayBundleOpenFront();

        @Nullable Resource<Model> itemGrayCandle();

        @Nullable Resource<Model> itemGrayDye();

        @Nullable Resource<Model> itemGrayHarness();

        @Nullable Resource<Model> itemGrayShulkerBox();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGreenBed();

        @Nullable Resource<Model> itemGreenBundle();

        @Nullable Resource<Model> itemGreenBundleOpenBack();

        @Nullable Resource<Model> itemGreenBundleOpenFront();

        @Nullable Resource<Model> itemGreenCandle();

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

        @Nullable Resource<Model> itemIronNugget();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleChestBoat();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleHangingSign();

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

        @Nullable Resource<Model> itemLightBlueBed();

        @Nullable Resource<Model> itemLightBlueBundle();

        @Nullable Resource<Model> itemLightBlueBundleOpenBack();

        @Nullable Resource<Model> itemLightBlueBundleOpenFront();

        @Nullable Resource<Model> itemLightBlueCandle();

        @Nullable Resource<Model> itemLightBlueDye();

        @Nullable Resource<Model> itemLightBlueHarness();

        @Nullable Resource<Model> itemLightBlueShulkerBox();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightGrayBed();

        @Nullable Resource<Model> itemLightGrayBundle();

        @Nullable Resource<Model> itemLightGrayBundleOpenBack();

        @Nullable Resource<Model> itemLightGrayBundleOpenFront();

        @Nullable Resource<Model> itemLightGrayCandle();

        @Nullable Resource<Model> itemLightGrayDye();

        @Nullable Resource<Model> itemLightGrayHarness();

        @Nullable Resource<Model> itemLightGrayShulkerBox();

        @Nullable Resource<Model> itemLightGrayStainedGlassPane();

        @Nullable Resource<Model> itemLilac();

        @Nullable Resource<Model> itemLilyOfTheValley();

        @Nullable Resource<Model> itemLilyPad();

        @Nullable Resource<Model> itemLimeBed();

        @Nullable Resource<Model> itemLimeBundle();

        @Nullable Resource<Model> itemLimeBundleOpenBack();

        @Nullable Resource<Model> itemLimeBundleOpenFront();

        @Nullable Resource<Model> itemLimeCandle();

        @Nullable Resource<Model> itemLimeDye();

        @Nullable Resource<Model> itemLimeHarness();

        @Nullable Resource<Model> itemLimeShulkerBox();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLingeringPotion();

        @Nullable Resource<Model> itemLlamaSpawnEgg();

        @Nullable Resource<Model> itemMace();

        @Nullable Resource<Model> itemMagentaBed();

        @Nullable Resource<Model> itemMagentaBundle();

        @Nullable Resource<Model> itemMagentaBundleOpenBack();

        @Nullable Resource<Model> itemMagentaBundleOpenFront();

        @Nullable Resource<Model> itemMagentaCandle();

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

        @Nullable Resource<Model> itemMusicDiscCat();

        @Nullable Resource<Model> itemMusicDiscChirp();

        @Nullable Resource<Model> itemMusicDiscCreator();

        @Nullable Resource<Model> itemMusicDiscCreatorMusicBox();

        @Nullable Resource<Model> itemMusicDiscFar();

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

        @Nullable Resource<Model> itemNetheritePickaxe();

        @Nullable Resource<Model> itemNetheriteScrap();

        @Nullable Resource<Model> itemNetheriteShovel();

        @Nullable Resource<Model> itemNetheriteSword();

        @Nullable Resource<Model> itemNetheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakChestBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakHangingSign();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSign();

        @Nullable Resource<Model> itemOcelotSpawnEgg();

        @Nullable Resource<Model> itemOminousBottle();

        @Nullable Resource<Model> itemOminousTrialKey();

        @Nullable Resource<Model> itemOpenEyeblossom();

        @Nullable Resource<Model> itemOrangeBed();

        @Nullable Resource<Model> itemOrangeBundle();

        @Nullable Resource<Model> itemOrangeBundleOpenBack();

        @Nullable Resource<Model> itemOrangeBundleOpenFront();

        @Nullable Resource<Model> itemOrangeCandle();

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

        @Nullable Resource<Model> itemParrotSpawnEgg();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPhantomMembrane();

        @Nullable Resource<Model> itemPhantomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemPiglinBannerPattern();

        @Nullable Resource<Model> itemPiglinBruteSpawnEgg();

        @Nullable Resource<Model> itemPiglinSpawnEgg();

        @Nullable Resource<Model> itemPillagerSpawnEgg();

        @Nullable Resource<Model> itemPinkBed();

        @Nullable Resource<Model> itemPinkBundle();

        @Nullable Resource<Model> itemPinkBundleOpenBack();

        @Nullable Resource<Model> itemPinkBundleOpenFront();

        @Nullable Resource<Model> itemPinkCandle();

        @Nullable Resource<Model> itemPinkDye();

        @Nullable Resource<Model> itemPinkHarness();

        @Nullable Resource<Model> itemPinkPetals();

        @Nullable Resource<Model> itemPinkShulkerBox();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPitcherPlant();

        @Nullable Resource<Model> itemPitcherPod();

        @Nullable Resource<Model> itemPlentyPotterySherd();

        @Nullable Resource<Model> itemPointedDripstone();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPolarBearSpawnEgg();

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

        @Nullable Resource<Model> itemPurpleBed();

        @Nullable Resource<Model> itemPurpleBundle();

        @Nullable Resource<Model> itemPurpleBundleOpenBack();

        @Nullable Resource<Model> itemPurpleBundleOpenFront();

        @Nullable Resource<Model> itemPurpleCandle();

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

        @Nullable Resource<Model> itemRedBed();

        @Nullable Resource<Model> itemRedBundle();

        @Nullable Resource<Model> itemRedBundleOpenBack();

        @Nullable Resource<Model> itemRedBundleOpenFront();

        @Nullable Resource<Model> itemRedCandle();

        @Nullable Resource<Model> itemRedDye();

        @Nullable Resource<Model> itemRedHarness();

        @Nullable Resource<Model> itemRedMushroom();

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

        @Nullable Resource<Model> itemSoulCampfire();

        @Nullable Resource<Model> itemSoulLantern();

        @Nullable Resource<Model> itemSoulTorch();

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

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStraySpawnEgg();

        @Nullable Resource<Model> itemStriderSpawnEgg();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStructureVoid();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSugarCane();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSuspiciousStew();

        @Nullable Resource<Model> itemSweetBerries();

        @Nullable Resource<Model> itemTadpoleBucket();

        @Nullable Resource<Model> itemTadpoleSpawnEgg();

        @Nullable Resource<Model> itemTallDryGrass();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTemplateBanner();

        @Nullable Resource<Model> itemTemplateBed();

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

        @Nullable Resource<Model> itemWhiteBed();

        @Nullable Resource<Model> itemWhiteBundle();

        @Nullable Resource<Model> itemWhiteBundleOpenBack();

        @Nullable Resource<Model> itemWhiteBundleOpenFront();

        @Nullable Resource<Model> itemWhiteCandle();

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

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowBed();

        @Nullable Resource<Model> itemYellowBundle();

        @Nullable Resource<Model> itemYellowBundleOpenBack();

        @Nullable Resource<Model> itemYellowBundleOpenFront();

        @Nullable Resource<Model> itemYellowCandle();

        @Nullable Resource<Model> itemYellowDye();

        @Nullable Resource<Model> itemYellowHarness();

        @Nullable Resource<Model> itemYellowShulkerBox();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemZoglinSpawnEgg();

        @Nullable Resource<Model> itemZombieHorseSpawnEgg();

        @Nullable Resource<Model> itemZombieSpawnEgg();

        @Nullable Resource<Model> itemZombieVillagerSpawnEgg();

        @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg();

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
