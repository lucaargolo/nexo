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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1170Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1162Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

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

    @NotNull SpawnCategories spawnCategories();

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks {

        @NotNull Feature.Identity<BlockBase> acaciaButton();

        @NotNull Feature.Identity<BlockBase> acaciaDoor();

        @NotNull Feature.Identity<BlockBase> acaciaFence();

        @NotNull Feature.Identity<BlockBase> acaciaFenceGate();

        @NotNull Feature.Identity<BlockBase> acaciaLeaves();

        @NotNull Feature.Identity<BlockBase> acaciaLog();

        @NotNull Feature.Identity<BlockBase> acaciaPlanks();

        @NotNull Feature.Identity<BlockBase> acaciaPressurePlate();

        @NotNull Feature.Identity<BlockBase> acaciaSapling();

        @NotNull Feature.Identity<BlockBase> acaciaSign();

        @NotNull Feature.Identity<BlockBase> acaciaSlab();

        @NotNull Feature.Identity<BlockBase> acaciaStairs();

        @NotNull Feature.Identity<BlockBase> acaciaTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> bambooSapling();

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

        @NotNull Feature.Identity<BlockBase> birchLeaves();

        @NotNull Feature.Identity<BlockBase> birchLog();

        @NotNull Feature.Identity<BlockBase> birchPlanks();

        @NotNull Feature.Identity<BlockBase> birchPressurePlate();

        @NotNull Feature.Identity<BlockBase> birchSapling();

        @NotNull Feature.Identity<BlockBase> birchSign();

        @NotNull Feature.Identity<BlockBase> birchSlab();

        @NotNull Feature.Identity<BlockBase> birchStairs();

        @NotNull Feature.Identity<BlockBase> birchTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> cactus();

        @NotNull Feature.Identity<BlockBase> cake();

        @NotNull Feature.Identity<BlockBase> calcite();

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

        @NotNull Feature.Identity<BlockBase> chain();

        @NotNull Feature.Identity<BlockBase> chainCommandBlock();

        @NotNull Feature.Identity<BlockBase> chest();

        @NotNull Feature.Identity<BlockBase> chippedAnvil();

        @NotNull Feature.Identity<BlockBase> chiseledDeepslate();

        @NotNull Feature.Identity<BlockBase> chiseledNetherBricks();

        @NotNull Feature.Identity<BlockBase> chiseledPolishedBlackstone();

        @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<BlockBase> chiseledRedSandstone();

        @NotNull Feature.Identity<BlockBase> chiseledSandstone();

        @NotNull Feature.Identity<BlockBase> chiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> chorusFlower();

        @NotNull Feature.Identity<BlockBase> chorusPlant();

        @NotNull Feature.Identity<BlockBase> clay();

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

        @NotNull Feature.Identity<BlockBase> copperBlock();

        @NotNull Feature.Identity<BlockBase> copperOre();

        @NotNull Feature.Identity<BlockBase> cornflower();

        @NotNull Feature.Identity<BlockBase> crackedDeepslateBricks();

        @NotNull Feature.Identity<BlockBase> crackedDeepslateTiles();

        @NotNull Feature.Identity<BlockBase> crackedNetherBricks();

        @NotNull Feature.Identity<BlockBase> crackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<BlockBase> crackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> craftingTable();

        @NotNull Feature.Identity<BlockBase> creeperHead();

        @NotNull Feature.Identity<BlockBase> creeperWallHead();

        @NotNull Feature.Identity<BlockBase> crimsonButton();

        @NotNull Feature.Identity<BlockBase> crimsonDoor();

        @NotNull Feature.Identity<BlockBase> crimsonFence();

        @NotNull Feature.Identity<BlockBase> crimsonFenceGate();

        @NotNull Feature.Identity<BlockBase> crimsonFungus();

        @NotNull Feature.Identity<BlockBase> crimsonHyphae();

        @NotNull Feature.Identity<BlockBase> crimsonNylium();

        @NotNull Feature.Identity<BlockBase> crimsonPlanks();

        @NotNull Feature.Identity<BlockBase> crimsonPressurePlate();

        @NotNull Feature.Identity<BlockBase> crimsonRoots();

        @NotNull Feature.Identity<BlockBase> crimsonSign();

        @NotNull Feature.Identity<BlockBase> crimsonSlab();

        @NotNull Feature.Identity<BlockBase> crimsonStairs();

        @NotNull Feature.Identity<BlockBase> crimsonStem();

        @NotNull Feature.Identity<BlockBase> crimsonTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> darkOakLeaves();

        @NotNull Feature.Identity<BlockBase> darkOakLog();

        @NotNull Feature.Identity<BlockBase> darkOakPlanks();

        @NotNull Feature.Identity<BlockBase> darkOakPressurePlate();

        @NotNull Feature.Identity<BlockBase> darkOakSapling();

        @NotNull Feature.Identity<BlockBase> darkOakSign();

        @NotNull Feature.Identity<BlockBase> darkOakSlab();

        @NotNull Feature.Identity<BlockBase> darkOakStairs();

        @NotNull Feature.Identity<BlockBase> darkOakTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> exposedCopper();

        @NotNull Feature.Identity<BlockBase> exposedCutCopper();

        @NotNull Feature.Identity<BlockBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> exposedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> farmland();

        @NotNull Feature.Identity<BlockBase> fern();

        @NotNull Feature.Identity<BlockBase> fire();

        @NotNull Feature.Identity<BlockBase> fireCoral();

        @NotNull Feature.Identity<BlockBase> fireCoralBlock();

        @NotNull Feature.Identity<BlockBase> fireCoralFan();

        @NotNull Feature.Identity<BlockBase> fireCoralWallFan();

        @NotNull Feature.Identity<BlockBase> fletchingTable();

        @NotNull Feature.Identity<BlockBase> flowerPot();

        @NotNull Feature.Identity<BlockBase> floweringAzalea();

        @NotNull Feature.Identity<BlockBase> floweringAzaleaLeaves();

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

        @NotNull Feature.Identity<BlockBase> grass();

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

        @NotNull Feature.Identity<BlockBase> jungleLeaves();

        @NotNull Feature.Identity<BlockBase> jungleLog();

        @NotNull Feature.Identity<BlockBase> junglePlanks();

        @NotNull Feature.Identity<BlockBase> junglePressurePlate();

        @NotNull Feature.Identity<BlockBase> jungleSapling();

        @NotNull Feature.Identity<BlockBase> jungleSign();

        @NotNull Feature.Identity<BlockBase> jungleSlab();

        @NotNull Feature.Identity<BlockBase> jungleStairs();

        @NotNull Feature.Identity<BlockBase> jungleTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> oakLeaves();

        @NotNull Feature.Identity<BlockBase> oakLog();

        @NotNull Feature.Identity<BlockBase> oakPlanks();

        @NotNull Feature.Identity<BlockBase> oakPressurePlate();

        @NotNull Feature.Identity<BlockBase> oakSapling();

        @NotNull Feature.Identity<BlockBase> oakSign();

        @NotNull Feature.Identity<BlockBase> oakSlab();

        @NotNull Feature.Identity<BlockBase> oakStairs();

        @NotNull Feature.Identity<BlockBase> oakTrapdoor();

        @NotNull Feature.Identity<BlockBase> oakWallSign();

        @NotNull Feature.Identity<BlockBase> oakWood();

        @NotNull Feature.Identity<BlockBase> observer();

        @NotNull Feature.Identity<BlockBase> obsidian();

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

        @NotNull Feature.Identity<BlockBase> oxidizedCopper();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopper();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> packedIce();

        @NotNull Feature.Identity<BlockBase> peony();

        @NotNull Feature.Identity<BlockBase> petrifiedOakSlab();

        @NotNull Feature.Identity<BlockBase> pinkBanner();

        @NotNull Feature.Identity<BlockBase> pinkBed();

        @NotNull Feature.Identity<BlockBase> pinkCandle();

        @NotNull Feature.Identity<BlockBase> pinkCandleCake();

        @NotNull Feature.Identity<BlockBase> pinkCarpet();

        @NotNull Feature.Identity<BlockBase> pinkConcrete();

        @NotNull Feature.Identity<BlockBase> pinkConcretePowder();

        @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkShulkerBox();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlass();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> pinkTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkTulip();

        @NotNull Feature.Identity<BlockBase> pinkWallBanner();

        @NotNull Feature.Identity<BlockBase> pinkWool();

        @NotNull Feature.Identity<BlockBase> piston();

        @NotNull Feature.Identity<BlockBase> pistonHead();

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

        @NotNull Feature.Identity<BlockBase> pottedOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedOrangeTulip();

        @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy();

        @NotNull Feature.Identity<BlockBase> pottedPinkTulip();

        @NotNull Feature.Identity<BlockBase> pottedPoppy();

        @NotNull Feature.Identity<BlockBase> pottedRedMushroom();

        @NotNull Feature.Identity<BlockBase> pottedRedTulip();

        @NotNull Feature.Identity<BlockBase> pottedSpruceSapling();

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

        @NotNull Feature.Identity<BlockBase> repeater();

        @NotNull Feature.Identity<BlockBase> repeatingCommandBlock();

        @NotNull Feature.Identity<BlockBase> respawnAnchor();

        @NotNull Feature.Identity<BlockBase> rootedDirt();

        @NotNull Feature.Identity<BlockBase> roseBush();

        @NotNull Feature.Identity<BlockBase> sand();

        @NotNull Feature.Identity<BlockBase> sandstone();

        @NotNull Feature.Identity<BlockBase> sandstoneSlab();

        @NotNull Feature.Identity<BlockBase> sandstoneStairs();

        @NotNull Feature.Identity<BlockBase> sandstoneWall();

        @NotNull Feature.Identity<BlockBase> scaffolding();

        @NotNull Feature.Identity<BlockBase> sculkSensor();

        @NotNull Feature.Identity<BlockBase> seaLantern();

        @NotNull Feature.Identity<BlockBase> seaPickle();

        @NotNull Feature.Identity<BlockBase> seagrass();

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

        @NotNull Feature.Identity<BlockBase> spruceLeaves();

        @NotNull Feature.Identity<BlockBase> spruceLog();

        @NotNull Feature.Identity<BlockBase> sprucePlanks();

        @NotNull Feature.Identity<BlockBase> sprucePressurePlate();

        @NotNull Feature.Identity<BlockBase> spruceSapling();

        @NotNull Feature.Identity<BlockBase> spruceSign();

        @NotNull Feature.Identity<BlockBase> spruceSlab();

        @NotNull Feature.Identity<BlockBase> spruceStairs();

        @NotNull Feature.Identity<BlockBase> spruceTrapdoor();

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

        @NotNull Feature.Identity<BlockBase> strippedBirchLog();

        @NotNull Feature.Identity<BlockBase> strippedBirchWood();

        @NotNull Feature.Identity<BlockBase> strippedCrimsonHyphae();

        @NotNull Feature.Identity<BlockBase> strippedCrimsonStem();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakLog();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakWood();

        @NotNull Feature.Identity<BlockBase> strippedJungleLog();

        @NotNull Feature.Identity<BlockBase> strippedJungleWood();

        @NotNull Feature.Identity<BlockBase> strippedOakLog();

        @NotNull Feature.Identity<BlockBase> strippedOakWood();

        @NotNull Feature.Identity<BlockBase> strippedSpruceLog();

        @NotNull Feature.Identity<BlockBase> strippedSpruceWood();

        @NotNull Feature.Identity<BlockBase> strippedWarpedHyphae();

        @NotNull Feature.Identity<BlockBase> strippedWarpedStem();

        @NotNull Feature.Identity<BlockBase> structureBlock();

        @NotNull Feature.Identity<BlockBase> structureVoid();

        @NotNull Feature.Identity<BlockBase> sugarCane();

        @NotNull Feature.Identity<BlockBase> sunflower();

        @NotNull Feature.Identity<BlockBase> sweetBerryBush();

        @NotNull Feature.Identity<BlockBase> tallGrass();

        @NotNull Feature.Identity<BlockBase> tallSeagrass();

        @NotNull Feature.Identity<BlockBase> target();

        @NotNull Feature.Identity<BlockBase> terracotta();

        @NotNull Feature.Identity<BlockBase> tintedGlass();

        @NotNull Feature.Identity<BlockBase> tnt();

        @NotNull Feature.Identity<BlockBase> torch();

        @NotNull Feature.Identity<BlockBase> trappedChest();

        @NotNull Feature.Identity<BlockBase> tripwire();

        @NotNull Feature.Identity<BlockBase> tripwireHook();

        @NotNull Feature.Identity<BlockBase> tubeCoral();

        @NotNull Feature.Identity<BlockBase> tubeCoralBlock();

        @NotNull Feature.Identity<BlockBase> tubeCoralFan();

        @NotNull Feature.Identity<BlockBase> tubeCoralWallFan();

        @NotNull Feature.Identity<BlockBase> tuff();

        @NotNull Feature.Identity<BlockBase> turtleEgg();

        @NotNull Feature.Identity<BlockBase> twistingVines();

        @NotNull Feature.Identity<BlockBase> twistingVinesPlant();

        @NotNull Feature.Identity<BlockBase> vine();

        @NotNull Feature.Identity<BlockBase> voidAir();

        @NotNull Feature.Identity<BlockBase> wallTorch();

        @NotNull Feature.Identity<BlockBase> warpedButton();

        @NotNull Feature.Identity<BlockBase> warpedDoor();

        @NotNull Feature.Identity<BlockBase> warpedFence();

        @NotNull Feature.Identity<BlockBase> warpedFenceGate();

        @NotNull Feature.Identity<BlockBase> warpedFungus();

        @NotNull Feature.Identity<BlockBase> warpedHyphae();

        @NotNull Feature.Identity<BlockBase> warpedNylium();

        @NotNull Feature.Identity<BlockBase> warpedPlanks();

        @NotNull Feature.Identity<BlockBase> warpedPressurePlate();

        @NotNull Feature.Identity<BlockBase> warpedRoots();

        @NotNull Feature.Identity<BlockBase> warpedSign();

        @NotNull Feature.Identity<BlockBase> warpedSlab();

        @NotNull Feature.Identity<BlockBase> warpedStairs();

        @NotNull Feature.Identity<BlockBase> warpedStem();

        @NotNull Feature.Identity<BlockBase> warpedTrapdoor();

        @NotNull Feature.Identity<BlockBase> warpedWallSign();

        @NotNull Feature.Identity<BlockBase> warpedWartBlock();

        @NotNull Feature.Identity<BlockBase> water();

        @NotNull Feature.Identity<BlockBase> waterCauldron();

        @NotNull Feature.Identity<BlockBase> waxedCopperBlock();

        @NotNull Feature.Identity<BlockBase> waxedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedExposedCopper();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<BlockBase> weatheredCopper();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopper();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopperSlab();

        @NotNull Feature.Identity<BlockBase> weatheredCutCopperStairs();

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

        @NotNull Feature.Identity<ItemBase> acaciaDoor();

        @NotNull Feature.Identity<ItemBase> acaciaFence();

        @NotNull Feature.Identity<ItemBase> acaciaFenceGate();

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

        @NotNull Feature.Identity<ItemBase> allium();

        @NotNull Feature.Identity<ItemBase> amethystBlock();

        @NotNull Feature.Identity<ItemBase> amethystCluster();

        @NotNull Feature.Identity<ItemBase> amethystShard();

        @NotNull Feature.Identity<ItemBase> ancientDebris();

        @NotNull Feature.Identity<ItemBase> andesite();

        @NotNull Feature.Identity<ItemBase> andesiteSlab();

        @NotNull Feature.Identity<ItemBase> andesiteStairs();

        @NotNull Feature.Identity<ItemBase> andesiteWall();

        @NotNull Feature.Identity<ItemBase> anvil();

        @NotNull Feature.Identity<ItemBase> apple();

        @NotNull Feature.Identity<ItemBase> armorStand();

        @NotNull Feature.Identity<ItemBase> arrow();

        @NotNull Feature.Identity<ItemBase> axolotlBucket();

        @NotNull Feature.Identity<ItemBase> axolotlSpawnEgg();

        @NotNull Feature.Identity<ItemBase> azalea();

        @NotNull Feature.Identity<ItemBase> azaleaLeaves();

        @NotNull Feature.Identity<ItemBase> azureBluet();

        @NotNull Feature.Identity<ItemBase> bakedPotato();

        @NotNull Feature.Identity<ItemBase> bamboo();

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

        @NotNull Feature.Identity<ItemBase> birchDoor();

        @NotNull Feature.Identity<ItemBase> birchFence();

        @NotNull Feature.Identity<ItemBase> birchFenceGate();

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

        @NotNull Feature.Identity<ItemBase> bubbleCoral();

        @NotNull Feature.Identity<ItemBase> bubbleCoralBlock();

        @NotNull Feature.Identity<ItemBase> bubbleCoralFan();

        @NotNull Feature.Identity<ItemBase> bucket();

        @NotNull Feature.Identity<ItemBase> buddingAmethyst();

        @NotNull Feature.Identity<ItemBase> bundle();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cake();

        @NotNull Feature.Identity<ItemBase> calcite();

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

        @NotNull Feature.Identity<ItemBase> chest();

        @NotNull Feature.Identity<ItemBase> chestMinecart();

        @NotNull Feature.Identity<ItemBase> chicken();

        @NotNull Feature.Identity<ItemBase> chickenSpawnEgg();

        @NotNull Feature.Identity<ItemBase> chippedAnvil();

        @NotNull Feature.Identity<ItemBase> chiseledDeepslate();

        @NotNull Feature.Identity<ItemBase> chiseledNetherBricks();

        @NotNull Feature.Identity<ItemBase> chiseledPolishedBlackstone();

        @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<ItemBase> chiseledRedSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledStoneBricks();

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

        @NotNull Feature.Identity<ItemBase> copperIngot();

        @NotNull Feature.Identity<ItemBase> copperOre();

        @NotNull Feature.Identity<ItemBase> cornflower();

        @NotNull Feature.Identity<ItemBase> cowSpawnEgg();

        @NotNull Feature.Identity<ItemBase> crackedDeepslateBricks();

        @NotNull Feature.Identity<ItemBase> crackedDeepslateTiles();

        @NotNull Feature.Identity<ItemBase> crackedNetherBricks();

        @NotNull Feature.Identity<ItemBase> crackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<ItemBase> crackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> craftingTable();

        @NotNull Feature.Identity<ItemBase> creeperBannerPattern();

        @NotNull Feature.Identity<ItemBase> creeperHead();

        @NotNull Feature.Identity<ItemBase> creeperSpawnEgg();

        @NotNull Feature.Identity<ItemBase> crimsonButton();

        @NotNull Feature.Identity<ItemBase> crimsonDoor();

        @NotNull Feature.Identity<ItemBase> crimsonFence();

        @NotNull Feature.Identity<ItemBase> crimsonFenceGate();

        @NotNull Feature.Identity<ItemBase> crimsonFungus();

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

        @NotNull Feature.Identity<ItemBase> darkOakBoat();

        @NotNull Feature.Identity<ItemBase> darkOakButton();

        @NotNull Feature.Identity<ItemBase> darkOakDoor();

        @NotNull Feature.Identity<ItemBase> darkOakFence();

        @NotNull Feature.Identity<ItemBase> darkOakFenceGate();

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

        @NotNull Feature.Identity<ItemBase> enderEye();

        @NotNull Feature.Identity<ItemBase> enderPearl();

        @NotNull Feature.Identity<ItemBase> endermanSpawnEgg();

        @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> evokerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> experienceBottle();

        @NotNull Feature.Identity<ItemBase> exposedCopper();

        @NotNull Feature.Identity<ItemBase> exposedCutCopper();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs();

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

        @NotNull Feature.Identity<ItemBase> flowerBannerPattern();

        @NotNull Feature.Identity<ItemBase> flowerPot();

        @NotNull Feature.Identity<ItemBase> floweringAzalea();

        @NotNull Feature.Identity<ItemBase> floweringAzaleaLeaves();

        @NotNull Feature.Identity<ItemBase> foxSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> grass();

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

        @NotNull Feature.Identity<ItemBase> hangingRoots();

        @NotNull Feature.Identity<ItemBase> hayBlock();

        @NotNull Feature.Identity<ItemBase> heartOfTheSea();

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

        @NotNull Feature.Identity<ItemBase> jungleDoor();

        @NotNull Feature.Identity<ItemBase> jungleFence();

        @NotNull Feature.Identity<ItemBase> jungleFenceGate();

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

        @NotNull Feature.Identity<ItemBase> map();

        @NotNull Feature.Identity<ItemBase> mediumAmethystBud();

        @NotNull Feature.Identity<ItemBase> melon();

        @NotNull Feature.Identity<ItemBase> melonSeeds();

        @NotNull Feature.Identity<ItemBase> melonSlice();

        @NotNull Feature.Identity<ItemBase> milkBucket();

        @NotNull Feature.Identity<ItemBase> minecart();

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

        @NotNull Feature.Identity<ItemBase> muleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mushroomStem();

        @NotNull Feature.Identity<ItemBase> mushroomStew();

        @NotNull Feature.Identity<ItemBase> musicDisc11();

        @NotNull Feature.Identity<ItemBase> musicDisc13();

        @NotNull Feature.Identity<ItemBase> musicDiscBlocks();

        @NotNull Feature.Identity<ItemBase> musicDiscCat();

        @NotNull Feature.Identity<ItemBase> musicDiscChirp();

        @NotNull Feature.Identity<ItemBase> musicDiscFar();

        @NotNull Feature.Identity<ItemBase> musicDiscMall();

        @NotNull Feature.Identity<ItemBase> musicDiscMellohi();

        @NotNull Feature.Identity<ItemBase> musicDiscPigstep();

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

        @NotNull Feature.Identity<ItemBase> netherrack();

        @NotNull Feature.Identity<ItemBase> noteBlock();

        @NotNull Feature.Identity<ItemBase> oakBoat();

        @NotNull Feature.Identity<ItemBase> oakButton();

        @NotNull Feature.Identity<ItemBase> oakDoor();

        @NotNull Feature.Identity<ItemBase> oakFence();

        @NotNull Feature.Identity<ItemBase> oakFenceGate();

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

        @NotNull Feature.Identity<ItemBase> oxidizedCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> pandaSpawnEgg();

        @NotNull Feature.Identity<ItemBase> paper();

        @NotNull Feature.Identity<ItemBase> parrotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> peony();

        @NotNull Feature.Identity<ItemBase> petrifiedOakSlab();

        @NotNull Feature.Identity<ItemBase> phantomMembrane();

        @NotNull Feature.Identity<ItemBase> phantomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pigSpawnEgg();

        @NotNull Feature.Identity<ItemBase> piglinBannerPattern();

        @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> pinkShulkerBox();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlass();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> pinkTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkTulip();

        @NotNull Feature.Identity<ItemBase> pinkWool();

        @NotNull Feature.Identity<ItemBase> piston();

        @NotNull Feature.Identity<ItemBase> playerHead();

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

        @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> rawCopper();

        @NotNull Feature.Identity<ItemBase> rawCopperBlock();

        @NotNull Feature.Identity<ItemBase> rawGold();

        @NotNull Feature.Identity<ItemBase> rawGoldBlock();

        @NotNull Feature.Identity<ItemBase> rawIron();

        @NotNull Feature.Identity<ItemBase> rawIronBlock();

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

        @NotNull Feature.Identity<ItemBase> repeater();

        @NotNull Feature.Identity<ItemBase> repeatingCommandBlock();

        @NotNull Feature.Identity<ItemBase> respawnAnchor();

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

        @NotNull Feature.Identity<ItemBase> sculkSensor();

        @NotNull Feature.Identity<ItemBase> scute();

        @NotNull Feature.Identity<ItemBase> seaLantern();

        @NotNull Feature.Identity<ItemBase> seaPickle();

        @NotNull Feature.Identity<ItemBase> seagrass();

        @NotNull Feature.Identity<ItemBase> shears();

        @NotNull Feature.Identity<ItemBase> sheepSpawnEgg();

        @NotNull Feature.Identity<ItemBase> shield();

        @NotNull Feature.Identity<ItemBase> shroomlight();

        @NotNull Feature.Identity<ItemBase> shulkerBox();

        @NotNull Feature.Identity<ItemBase> shulkerShell();

        @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonSkull();

        @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skullBannerPattern();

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

        @NotNull Feature.Identity<ItemBase> snow();

        @NotNull Feature.Identity<ItemBase> snowBlock();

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

        @NotNull Feature.Identity<ItemBase> splashPotion();

        @NotNull Feature.Identity<ItemBase> sponge();

        @NotNull Feature.Identity<ItemBase> sporeBlossom();

        @NotNull Feature.Identity<ItemBase> spruceBoat();

        @NotNull Feature.Identity<ItemBase> spruceButton();

        @NotNull Feature.Identity<ItemBase> spruceDoor();

        @NotNull Feature.Identity<ItemBase> spruceFence();

        @NotNull Feature.Identity<ItemBase> spruceFenceGate();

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

        @NotNull Feature.Identity<ItemBase> strippedBirchLog();

        @NotNull Feature.Identity<ItemBase> strippedBirchWood();

        @NotNull Feature.Identity<ItemBase> strippedCrimsonHyphae();

        @NotNull Feature.Identity<ItemBase> strippedCrimsonStem();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakLog();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakWood();

        @NotNull Feature.Identity<ItemBase> strippedJungleLog();

        @NotNull Feature.Identity<ItemBase> strippedJungleWood();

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

        @NotNull Feature.Identity<ItemBase> suspiciousStew();

        @NotNull Feature.Identity<ItemBase> sweetBerries();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> target();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> tintedGlass();

        @NotNull Feature.Identity<ItemBase> tippedArrow();

        @NotNull Feature.Identity<ItemBase> tnt();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> torch();

        @NotNull Feature.Identity<ItemBase> totemOfUndying();

        @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg();

        @NotNull Feature.Identity<ItemBase> trappedChest();

        @NotNull Feature.Identity<ItemBase> trident();

        @NotNull Feature.Identity<ItemBase> tripwireHook();

        @NotNull Feature.Identity<ItemBase> tropicalFish();

        @NotNull Feature.Identity<ItemBase> tropicalFishBucket();

        @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> tubeCoral();

        @NotNull Feature.Identity<ItemBase> tubeCoralBlock();

        @NotNull Feature.Identity<ItemBase> tubeCoralFan();

        @NotNull Feature.Identity<ItemBase> tuff();

        @NotNull Feature.Identity<ItemBase> turtleEgg();

        @NotNull Feature.Identity<ItemBase> turtleHelmet();

        @NotNull Feature.Identity<ItemBase> turtleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> twistingVines();

        @NotNull Feature.Identity<ItemBase> vexSpawnEgg();

        @NotNull Feature.Identity<ItemBase> villagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vine();

        @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> warpedButton();

        @NotNull Feature.Identity<ItemBase> warpedDoor();

        @NotNull Feature.Identity<ItemBase> warpedFence();

        @NotNull Feature.Identity<ItemBase> warpedFenceGate();

        @NotNull Feature.Identity<ItemBase> warpedFungus();

        @NotNull Feature.Identity<ItemBase> warpedFungusOnAStick();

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

        @NotNull Feature.Identity<ItemBase> waxedCopperBlock();

        @NotNull Feature.Identity<ItemBase> waxedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedExposedCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<ItemBase> weatheredCopper();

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

        @NotNull Feature.Identity<ItemBase> witchSpawnEgg();

        @NotNull Feature.Identity<ItemBase> witherRose();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSkull();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSpawnEgg();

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
    interface Entities extends Minecraft1162Platform.Entities {

        @NotNull Feature.Identity<EntityBase> axolotl();

        @NotNull Feature.Identity<EntityBase> glowItemFrame();

        @NotNull Feature.Identity<EntityBase> glowSquid();

        @NotNull Feature.Identity<EntityBase> goat();

        @NotNull Feature.Identity<EntityBase> marker();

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

        @NotNull Feature.Identity<SoundBase> blockCopperBreak();

        @NotNull Feature.Identity<SoundBase> blockCopperFall();

        @NotNull Feature.Identity<SoundBase> blockCopperHit();

        @NotNull Feature.Identity<SoundBase> blockCopperPlace();

        @NotNull Feature.Identity<SoundBase> blockCopperStep();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockFall();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockHit();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockCoralBlockStep();

        @NotNull Feature.Identity<SoundBase> blockCropBreak();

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

        @NotNull Feature.Identity<SoundBase> blockHangingRootsBreak();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsFall();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsHit();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsPlace();

        @NotNull Feature.Identity<SoundBase> blockHangingRootsStep();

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

        @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockPling();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> blockNyliumBreak();

        @NotNull Feature.Identity<SoundBase> blockNyliumFall();

        @NotNull Feature.Identity<SoundBase> blockNyliumHit();

        @NotNull Feature.Identity<SoundBase> blockNyliumPlace();

        @NotNull Feature.Identity<SoundBase> blockNyliumStep();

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

        @NotNull Feature.Identity<SoundBase> blockSculkSensorBreak();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorClicking();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorClickingStop();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorFall();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorHit();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorPlace();

        @NotNull Feature.Identity<SoundBase> blockSculkSensorStep();

        @NotNull Feature.Identity<SoundBase> blockShroomlightBreak();

        @NotNull Feature.Identity<SoundBase> blockShroomlightFall();

        @NotNull Feature.Identity<SoundBase> blockShroomlightHit();

        @NotNull Feature.Identity<SoundBase> blockShroomlightPlace();

        @NotNull Feature.Identity<SoundBase> blockShroomlightStep();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen();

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

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPickBerries();

        @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace();

        @NotNull Feature.Identity<SoundBase> blockTripwireAttach();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOff();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOn();

        @NotNull Feature.Identity<SoundBase> blockTripwireDetach();

        @NotNull Feature.Identity<SoundBase> blockTuffBreak();

        @NotNull Feature.Identity<SoundBase> blockTuffFall();

        @NotNull Feature.Identity<SoundBase> blockTuffHit();

        @NotNull Feature.Identity<SoundBase> blockTuffPlace();

        @NotNull Feature.Identity<SoundBase> blockTuffStep();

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

        @NotNull Feature.Identity<SoundBase> eventRaidHorn();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> itemAxeScrape();

        @NotNull Feature.Identity<SoundBase> itemAxeStrip();

        @NotNull Feature.Identity<SoundBase> itemAxeWaxOff();

        @NotNull Feature.Identity<SoundBase> itemBoneMealUse();

        @NotNull Feature.Identity<SoundBase> itemBookPageTurn();

        @NotNull Feature.Identity<SoundBase> itemBookPut();

        @NotNull Feature.Identity<SoundBase> itemBottleEmpty();

        @NotNull Feature.Identity<SoundBase> itemBottleFill();

        @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> itemBucketEmpty();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyAxolotl();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyPowderSnow();

        @NotNull Feature.Identity<SoundBase> itemBucketFill();

        @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl();

        @NotNull Feature.Identity<SoundBase> itemBucketFillFish();

        @NotNull Feature.Identity<SoundBase> itemBucketFillLava();

        @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow();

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

        @NotNull Feature.Identity<SoundBase> itemHoeTill();

        @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink();

        @NotNull Feature.Identity<SoundBase> itemHoneycombWaxOn();

        @NotNull Feature.Identity<SoundBase> itemInkSacUse();

        @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock();

        @NotNull Feature.Identity<SoundBase> itemNetherWartPlant();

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

        @NotNull Feature.Identity<SoundBase> musicUnderWater();

        @NotNull Feature.Identity<SoundBase> musicDisc11();

        @NotNull Feature.Identity<SoundBase> musicDisc13();

        @NotNull Feature.Identity<SoundBase> musicDiscBlocks();

        @NotNull Feature.Identity<SoundBase> musicDiscCat();

        @NotNull Feature.Identity<SoundBase> musicDiscChirp();

        @NotNull Feature.Identity<SoundBase> musicDiscFar();

        @NotNull Feature.Identity<SoundBase> musicDiscMall();

        @NotNull Feature.Identity<SoundBase> musicDiscMellohi();

        @NotNull Feature.Identity<SoundBase> musicDiscPigstep();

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
    interface Particles extends Minecraft1160Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> dustColorTransition();

        @NotNull Feature.Identity<ParticleBase> electricSpark();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom();

        @NotNull Feature.Identity<ParticleBase> glow();

        @NotNull Feature.Identity<ParticleBase> glowSquidInk();

        @NotNull Feature.Identity<ParticleBase> light();

        @NotNull Feature.Identity<ParticleBase> scrape();

        @NotNull Feature.Identity<ParticleBase> smallFlame();

        @NotNull Feature.Identity<ParticleBase> snowflake();

        @NotNull Feature.Identity<ParticleBase> sporeBlossomAir();

        @NotNull Feature.Identity<ParticleBase> vibration();

        @NotNull Feature.Identity<ParticleBase> waxOff();

        @NotNull Feature.Identity<ParticleBase> waxOn();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Feature.Identity<LootBase> blocksAcaciaButton();

        @NotNull Feature.Identity<LootBase> blocksAcaciaDoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFence();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSapling();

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

        @NotNull Feature.Identity<LootBase> blocksBambooSapling();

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

        @NotNull Feature.Identity<LootBase> blocksBirchLeaves();

        @NotNull Feature.Identity<LootBase> blocksBirchLog();

        @NotNull Feature.Identity<LootBase> blocksBirchPlanks();

        @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksBirchSapling();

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

        @NotNull Feature.Identity<LootBase> blocksCactus();

        @NotNull Feature.Identity<LootBase> blocksCake();

        @NotNull Feature.Identity<LootBase> blocksCalcite();

        @NotNull Feature.Identity<LootBase> blocksCampfire();

        @NotNull Feature.Identity<LootBase> blocksCandle();

        @NotNull Feature.Identity<LootBase> blocksCandleCake();

        @NotNull Feature.Identity<LootBase> blocksCarrots();

        @NotNull Feature.Identity<LootBase> blocksCartographyTable();

        @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin();

        @NotNull Feature.Identity<LootBase> blocksCauldron();

        @NotNull Feature.Identity<LootBase> blocksCaveVines();

        @NotNull Feature.Identity<LootBase> blocksCaveVinesPlant();

        @NotNull Feature.Identity<LootBase> blocksChain();

        @NotNull Feature.Identity<LootBase> blocksChest();

        @NotNull Feature.Identity<LootBase> blocksChippedAnvil();

        @NotNull Feature.Identity<LootBase> blocksChiseledDeepslate();

        @NotNull Feature.Identity<LootBase> blocksChiseledNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksChiseledPolishedBlackstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksChorusFlower();

        @NotNull Feature.Identity<LootBase> blocksChorusPlant();

        @NotNull Feature.Identity<LootBase> blocksClay();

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

        @NotNull Feature.Identity<LootBase> blocksCopperBlock();

        @NotNull Feature.Identity<LootBase> blocksCopperOre();

        @NotNull Feature.Identity<LootBase> blocksCornflower();

        @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateTiles();

        @NotNull Feature.Identity<LootBase> blocksCrackedNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedPolishedBlackstoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCraftingTable();

        @NotNull Feature.Identity<LootBase> blocksCreeperHead();

        @NotNull Feature.Identity<LootBase> blocksCrimsonButton();

        @NotNull Feature.Identity<LootBase> blocksCrimsonDoor();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFence();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFenceGate();

        @NotNull Feature.Identity<LootBase> blocksCrimsonFungus();

        @NotNull Feature.Identity<LootBase> blocksCrimsonHyphae();

        @NotNull Feature.Identity<LootBase> blocksCrimsonNylium();

        @NotNull Feature.Identity<LootBase> blocksCrimsonPlanks();

        @NotNull Feature.Identity<LootBase> blocksCrimsonPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksCrimsonRoots();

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

        @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSapling();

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

        @NotNull Feature.Identity<LootBase> blocksExposedCopper();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksExposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksFarmland();

        @NotNull Feature.Identity<LootBase> blocksFern();

        @NotNull Feature.Identity<LootBase> blocksFire();

        @NotNull Feature.Identity<LootBase> blocksFireCoral();

        @NotNull Feature.Identity<LootBase> blocksFireCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksFireCoralFan();

        @NotNull Feature.Identity<LootBase> blocksFletchingTable();

        @NotNull Feature.Identity<LootBase> blocksFlowerPot();

        @NotNull Feature.Identity<LootBase> blocksFloweringAzalea();

        @NotNull Feature.Identity<LootBase> blocksFloweringAzaleaLeaves();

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

        @NotNull Feature.Identity<LootBase> blocksGrass();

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

        @NotNull Feature.Identity<LootBase> blocksIronDoor();

        @NotNull Feature.Identity<LootBase> blocksIronOre();

        @NotNull Feature.Identity<LootBase> blocksIronTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJackOLantern();

        @NotNull Feature.Identity<LootBase> blocksJukebox();

        @NotNull Feature.Identity<LootBase> blocksJungleButton();

        @NotNull Feature.Identity<LootBase> blocksJungleDoor();

        @NotNull Feature.Identity<LootBase> blocksJungleFence();

        @NotNull Feature.Identity<LootBase> blocksJungleFenceGate();

        @NotNull Feature.Identity<LootBase> blocksJungleLeaves();

        @NotNull Feature.Identity<LootBase> blocksJungleLog();

        @NotNull Feature.Identity<LootBase> blocksJunglePlanks();

        @NotNull Feature.Identity<LootBase> blocksJunglePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksJungleSapling();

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

        @NotNull Feature.Identity<LootBase> blocksOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksOakLog();

        @NotNull Feature.Identity<LootBase> blocksOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksOakSapling();

        @NotNull Feature.Identity<LootBase> blocksOakSign();

        @NotNull Feature.Identity<LootBase> blocksOakSlab();

        @NotNull Feature.Identity<LootBase> blocksOakStairs();

        @NotNull Feature.Identity<LootBase> blocksOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksOakWood();

        @NotNull Feature.Identity<LootBase> blocksObserver();

        @NotNull Feature.Identity<LootBase> blocksObsidian();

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

        @NotNull Feature.Identity<LootBase> blocksOxidizedCopper();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksPackedIce();

        @NotNull Feature.Identity<LootBase> blocksPeony();

        @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPinkBanner();

        @NotNull Feature.Identity<LootBase> blocksPinkBed();

        @NotNull Feature.Identity<LootBase> blocksPinkCandle();

        @NotNull Feature.Identity<LootBase> blocksPinkCandleCake();

        @NotNull Feature.Identity<LootBase> blocksPinkCarpet();

        @NotNull Feature.Identity<LootBase> blocksPinkConcrete();

        @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPinkTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPinkWool();

        @NotNull Feature.Identity<LootBase> blocksPiston();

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

        @NotNull Feature.Identity<LootBase> blocksPottedOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedPoppy();

        @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedRedTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling();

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

        @NotNull Feature.Identity<LootBase> blocksRepeater();

        @NotNull Feature.Identity<LootBase> blocksRespawnAnchor();

        @NotNull Feature.Identity<LootBase> blocksRootedDirt();

        @NotNull Feature.Identity<LootBase> blocksRoseBush();

        @NotNull Feature.Identity<LootBase> blocksSand();

        @NotNull Feature.Identity<LootBase> blocksSandstone();

        @NotNull Feature.Identity<LootBase> blocksSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSandstoneWall();

        @NotNull Feature.Identity<LootBase> blocksScaffolding();

        @NotNull Feature.Identity<LootBase> blocksSculkSensor();

        @NotNull Feature.Identity<LootBase> blocksSeaLantern();

        @NotNull Feature.Identity<LootBase> blocksSeaPickle();

        @NotNull Feature.Identity<LootBase> blocksSeagrass();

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

        @NotNull Feature.Identity<LootBase> blocksSpruceLeaves();

        @NotNull Feature.Identity<LootBase> blocksSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksSprucePlanks();

        @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksSpruceSapling();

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

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonHyphae();

        @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonStem();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedWarpedHyphae();

        @NotNull Feature.Identity<LootBase> blocksStrippedWarpedStem();

        @NotNull Feature.Identity<LootBase> blocksSugarCane();

        @NotNull Feature.Identity<LootBase> blocksSunflower();

        @NotNull Feature.Identity<LootBase> blocksSweetBerryBush();

        @NotNull Feature.Identity<LootBase> blocksTallGrass();

        @NotNull Feature.Identity<LootBase> blocksTallSeagrass();

        @NotNull Feature.Identity<LootBase> blocksTarget();

        @NotNull Feature.Identity<LootBase> blocksTerracotta();

        @NotNull Feature.Identity<LootBase> blocksTintedGlass();

        @NotNull Feature.Identity<LootBase> blocksTnt();

        @NotNull Feature.Identity<LootBase> blocksTorch();

        @NotNull Feature.Identity<LootBase> blocksTrappedChest();

        @NotNull Feature.Identity<LootBase> blocksTripwire();

        @NotNull Feature.Identity<LootBase> blocksTripwireHook();

        @NotNull Feature.Identity<LootBase> blocksTubeCoral();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralFan();

        @NotNull Feature.Identity<LootBase> blocksTuff();

        @NotNull Feature.Identity<LootBase> blocksTurtleEgg();

        @NotNull Feature.Identity<LootBase> blocksTwistingVines();

        @NotNull Feature.Identity<LootBase> blocksTwistingVinesPlant();

        @NotNull Feature.Identity<LootBase> blocksVine();

        @NotNull Feature.Identity<LootBase> blocksWarpedButton();

        @NotNull Feature.Identity<LootBase> blocksWarpedDoor();

        @NotNull Feature.Identity<LootBase> blocksWarpedFence();

        @NotNull Feature.Identity<LootBase> blocksWarpedFenceGate();

        @NotNull Feature.Identity<LootBase> blocksWarpedFungus();

        @NotNull Feature.Identity<LootBase> blocksWarpedHyphae();

        @NotNull Feature.Identity<LootBase> blocksWarpedNylium();

        @NotNull Feature.Identity<LootBase> blocksWarpedPlanks();

        @NotNull Feature.Identity<LootBase> blocksWarpedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksWarpedRoots();

        @NotNull Feature.Identity<LootBase> blocksWarpedSign();

        @NotNull Feature.Identity<LootBase> blocksWarpedSlab();

        @NotNull Feature.Identity<LootBase> blocksWarpedStairs();

        @NotNull Feature.Identity<LootBase> blocksWarpedStem();

        @NotNull Feature.Identity<LootBase> blocksWarpedTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksWarpedWartBlock();

        @NotNull Feature.Identity<LootBase> blocksWaterCauldron();

        @NotNull Feature.Identity<LootBase> blocksWaxedCopperBlock();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperStairs();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCopper();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopper();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperSlab();

        @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperStairs();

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

        @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft();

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

        @NotNull Feature.Identity<LootBase> entitiesArmorStand();

        @NotNull Feature.Identity<LootBase> entitiesAxolotl();

        @NotNull Feature.Identity<LootBase> entitiesBat();

        @NotNull Feature.Identity<LootBase> entitiesBee();

        @NotNull Feature.Identity<LootBase> entitiesBlaze();

        @NotNull Feature.Identity<LootBase> entitiesCat();

        @NotNull Feature.Identity<LootBase> entitiesCaveSpider();

        @NotNull Feature.Identity<LootBase> entitiesChicken();

        @NotNull Feature.Identity<LootBase> entitiesCod();

        @NotNull Feature.Identity<LootBase> entitiesCow();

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

        @NotNull Feature.Identity<LootBase> entitiesGhast();

        @NotNull Feature.Identity<LootBase> entitiesGiant();

        @NotNull Feature.Identity<LootBase> entitiesGlowSquid();

        @NotNull Feature.Identity<LootBase> entitiesGoat();

        @NotNull Feature.Identity<LootBase> entitiesGuardian();

        @NotNull Feature.Identity<LootBase> entitiesHoglin();

        @NotNull Feature.Identity<LootBase> entitiesHorse();

        @NotNull Feature.Identity<LootBase> entitiesHusk();

        @NotNull Feature.Identity<LootBase> entitiesIllusioner();

        @NotNull Feature.Identity<LootBase> entitiesIronGolem();

        @NotNull Feature.Identity<LootBase> entitiesLlama();

        @NotNull Feature.Identity<LootBase> entitiesMagmaCube();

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

        @NotNull Feature.Identity<LootBase> entitiesSnowGolem();

        @NotNull Feature.Identity<LootBase> entitiesSpider();

        @NotNull Feature.Identity<LootBase> entitiesSquid();

        @NotNull Feature.Identity<LootBase> entitiesStray();

        @NotNull Feature.Identity<LootBase> entitiesStrider();

        @NotNull Feature.Identity<LootBase> entitiesTraderLlama();

        @NotNull Feature.Identity<LootBase> entitiesTropicalFish();

        @NotNull Feature.Identity<LootBase> entitiesTurtle();

        @NotNull Feature.Identity<LootBase> entitiesVex();

        @NotNull Feature.Identity<LootBase> entitiesVillager();

        @NotNull Feature.Identity<LootBase> entitiesVindicator();

        @NotNull Feature.Identity<LootBase> entitiesWanderingTrader();

        @NotNull Feature.Identity<LootBase> entitiesWitch();

        @NotNull Feature.Identity<LootBase> entitiesWither();

        @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesWolf();

        @NotNull Feature.Identity<LootBase> entitiesZoglin();

        @NotNull Feature.Identity<LootBase> entitiesZombie();

        @NotNull Feature.Identity<LootBase> entitiesZombieHorse();

        @NotNull Feature.Identity<LootBase> entitiesZombieVillager();

        @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin();

        @NotNull Feature.Identity<LootBase> gameplayCatMorningGift();

        @NotNull Feature.Identity<LootBase> gameplayFishing();

        @NotNull Feature.Identity<LootBase> gameplayFishingFish();

        @NotNull Feature.Identity<LootBase> gameplayFishingJunk();

        @NotNull Feature.Identity<LootBase> gameplayFishingTreasure();

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageArmorerGift();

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

        @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageWeaponsmithGift();

        @NotNull Feature.Identity<LootBase> gameplayPiglinBartering();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft1160Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> dripstoneCaves();

        @NotNull Feature.Identity<BiomeBase> lushCaves();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1160Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> amethystGeode();

        @NotNull Feature.Identity<DecorationBase> caveVines();

        @NotNull Feature.Identity<DecorationBase> classicVinesCaveFeature();

        @NotNull Feature.Identity<DecorationBase> dripstoneCluster();

        @NotNull Feature.Identity<DecorationBase> glowLichen();

        @NotNull Feature.Identity<DecorationBase> largeDripstone();

        @NotNull Feature.Identity<DecorationBase> lushCavesCeilingVegetation();

        @NotNull Feature.Identity<DecorationBase> lushCavesClay();

        @NotNull Feature.Identity<DecorationBase> lushCavesVegetation();

        @NotNull Feature.Identity<DecorationBase> oreClay();

        @NotNull Feature.Identity<DecorationBase> oreCopper();

        @NotNull Feature.Identity<DecorationBase> oreTuff();

        @NotNull Feature.Identity<DecorationBase> pointedDripstone();

        @NotNull Feature.Identity<DecorationBase> rootedAzaleaTree();

        @NotNull Feature.Identity<DecorationBase> sporeBlossom();

    }

    @ApiStatus.NonExtendable
    interface Commands {

        @NotNull Feature.Identity<CommandBase> advancement();

        @NotNull Feature.Identity<CommandBase> attribute();

        @NotNull Feature.Identity<CommandBase> ban();

        @NotNull Feature.Identity<CommandBase> banIp();

        @NotNull Feature.Identity<CommandBase> banlist();

        @NotNull Feature.Identity<CommandBase> bossbar();

        @NotNull Feature.Identity<CommandBase> clear();

        @NotNull Feature.Identity<CommandBase> cloneCommand();

        @NotNull Feature.Identity<CommandBase> data();

        @NotNull Feature.Identity<CommandBase> datapack();

        @NotNull Feature.Identity<CommandBase> debug();

        @NotNull Feature.Identity<CommandBase> defaultgamemode();

        @NotNull Feature.Identity<CommandBase> deop();

        @NotNull Feature.Identity<CommandBase> difficulty();

        @NotNull Feature.Identity<CommandBase> effect();

        @NotNull Feature.Identity<CommandBase> enchant();

        @NotNull Feature.Identity<CommandBase> execute();

        @NotNull Feature.Identity<CommandBase> experience();

        @NotNull Feature.Identity<CommandBase> fill();

        @NotNull Feature.Identity<CommandBase> forceload();

        @NotNull Feature.Identity<CommandBase> function();

        @NotNull Feature.Identity<CommandBase> gamemode();

        @NotNull Feature.Identity<CommandBase> gamerule();

        @NotNull Feature.Identity<CommandBase> give();

        @NotNull Feature.Identity<CommandBase> help();

        @NotNull Feature.Identity<CommandBase> item();

        @NotNull Feature.Identity<CommandBase> kick();

        @NotNull Feature.Identity<CommandBase> kill();

        @NotNull Feature.Identity<CommandBase> list();

        @NotNull Feature.Identity<CommandBase> locate();

        @NotNull Feature.Identity<CommandBase> locatebiome();

        @NotNull Feature.Identity<CommandBase> loot();

        @NotNull Feature.Identity<CommandBase> me();

        @NotNull Feature.Identity<CommandBase> msg();

        @NotNull Feature.Identity<CommandBase> op();

        @NotNull Feature.Identity<CommandBase> pardon();

        @NotNull Feature.Identity<CommandBase> pardonIp();

        @NotNull Feature.Identity<CommandBase> particle();

        @NotNull Feature.Identity<CommandBase> perf();

        @NotNull Feature.Identity<CommandBase> playsound();

        @NotNull Feature.Identity<CommandBase> publish();

        @NotNull Feature.Identity<CommandBase> recipe();

        @NotNull Feature.Identity<CommandBase> reload();

        @NotNull Feature.Identity<CommandBase> saveAll();

        @NotNull Feature.Identity<CommandBase> saveOff();

        @NotNull Feature.Identity<CommandBase> saveOn();

        @NotNull Feature.Identity<CommandBase> say();

        @NotNull Feature.Identity<CommandBase> schedule();

        @NotNull Feature.Identity<CommandBase> scoreboard();

        @NotNull Feature.Identity<CommandBase> seed();

        @NotNull Feature.Identity<CommandBase> setblock();

        @NotNull Feature.Identity<CommandBase> setidletimeout();

        @NotNull Feature.Identity<CommandBase> setworldspawn();

        @NotNull Feature.Identity<CommandBase> spawnpoint();

        @NotNull Feature.Identity<CommandBase> spectate();

        @NotNull Feature.Identity<CommandBase> spreadplayers();

        @NotNull Feature.Identity<CommandBase> stop();

        @NotNull Feature.Identity<CommandBase> stopsound();

        @NotNull Feature.Identity<CommandBase> summon();

        @NotNull Feature.Identity<CommandBase> tag();

        @NotNull Feature.Identity<CommandBase> team();

        @NotNull Feature.Identity<CommandBase> teammsg();

        @NotNull Feature.Identity<CommandBase> teleport();

        @NotNull Feature.Identity<CommandBase> tell();

        @NotNull Feature.Identity<CommandBase> tellraw();

        @NotNull Feature.Identity<CommandBase> time();

        @NotNull Feature.Identity<CommandBase> title();

        @NotNull Feature.Identity<CommandBase> tm();

        @NotNull Feature.Identity<CommandBase> tp();

        @NotNull Feature.Identity<CommandBase> trigger();

        @NotNull Feature.Identity<CommandBase> w();

        @NotNull Feature.Identity<CommandBase> weather();

        @NotNull Feature.Identity<CommandBase> whitelist();

        @NotNull Feature.Identity<CommandBase> worldborder();

        @NotNull Feature.Identity<CommandBase> xp();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooLeaves();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> barrelFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> barrelOpen();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockConditional();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chippedAnvilFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonPressurePlatePowered();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> junglePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkGlazedTerracottaFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorSculkSensorPhase();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sprucePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSaplingStage();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs();

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch();

        @NotNull Feature.Identity<DataBase.Constrained<?>> twistingVinesAge();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedPressurePlatePowered();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> newEntity();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionColorLightmap();

        @Nullable Resource<Shader> positionColorNormal();

        @Nullable Resource<Shader> positionColorTex();

        @Nullable Resource<Shader> positionColorTexLightmap();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> positionTexColorNormal();

        @Nullable Resource<Shader> positionTexLightmapColor();

        @Nullable Resource<Shader> rendertypeArmorCutoutNoCull();

        @Nullable Resource<Shader> rendertypeArmorEntityGlint();

        @Nullable Resource<Shader> rendertypeArmorGlint();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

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

        @Nullable Resource<Shader> rendertypeEyes();

        @Nullable Resource<Shader> rendertypeGlint();

        @Nullable Resource<Shader> rendertypeGlintDirect();

        @Nullable Resource<Shader> rendertypeGlintTranslucent();

        @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeSolid();

        @Nullable Resource<Shader> rendertypeText();

        @Nullable Resource<Shader> rendertypeTextIntensity();

        @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough();

        @Nullable Resource<Shader> rendertypeTextSeeThrough();

        @Nullable Resource<Shader> rendertypeTranslucent();

        @Nullable Resource<Shader> rendertypeTranslucentMovingBlock();

        @Nullable Resource<Shader> rendertypeTranslucentNoCrumbling();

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

        @Nullable Resource<Image> blockBambooLargeLeaves();

        @Nullable Resource<Image> blockBambooSingleleaf();

        @Nullable Resource<Image> blockBambooSmallLeaves();

        @Nullable Resource<Image> blockBambooStage0();

        @Nullable Resource<Image> blockBambooStalk();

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

        @Nullable Resource<Image> blockChippedAnvilTop();

        @Nullable Resource<Image> blockChiseledDeepslate();

        @Nullable Resource<Image> blockChiseledNetherBricks();

        @Nullable Resource<Image> blockChiseledPolishedBlackstone();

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

        @Nullable Resource<Image> blockCopperOre();

        @Nullable Resource<Image> blockCornflower();

        @Nullable Resource<Image> blockCrackedDeepslateBricks();

        @Nullable Resource<Image> blockCrackedDeepslateTiles();

        @Nullable Resource<Image> blockCrackedNetherBricks();

        @Nullable Resource<Image> blockCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Image> blockCrackedStoneBricks();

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

        @Nullable Resource<Image> blockExposedCopper();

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

        @Nullable Resource<Image> blockGrass();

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

        @Nullable Resource<Image> blockMediumAmethystBud();

        @Nullable Resource<Image> blockMelonSide();

        @Nullable Resource<Image> blockMelonStem();

        @Nullable Resource<Image> blockMelonTop();

        @Nullable Resource<Image> blockMossBlock();

        @Nullable Resource<Image> blockMossyCobblestone();

        @Nullable Resource<Image> blockMossyStoneBricks();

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

        @Nullable Resource<Image> blockOxidizedCopper();

        @Nullable Resource<Image> blockOxidizedCutCopper();

        @Nullable Resource<Image> blockPackedIce();

        @Nullable Resource<Image> blockPeonyBottom();

        @Nullable Resource<Image> blockPeonyTop();

        @Nullable Resource<Image> blockPinkCandle();

        @Nullable Resource<Image> blockPinkCandleLit();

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

        @Nullable Resource<Image> blockSculkSensorBottom();

        @Nullable Resource<Image> blockSculkSensorSide();

        @Nullable Resource<Image> blockSculkSensorTendrilActive();

        @Nullable Resource<Image> blockSculkSensorTendrilInactive();

        @Nullable Resource<Image> blockSculkSensorTop();

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSeaPickle();

        @Nullable Resource<Image> blockSeagrass();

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

        @Nullable Resource<Image> blockStrippedBirchLog();

        @Nullable Resource<Image> blockStrippedBirchLogTop();

        @Nullable Resource<Image> blockStrippedCrimsonStem();

        @Nullable Resource<Image> blockStrippedCrimsonStemTop();

        @Nullable Resource<Image> blockStrippedDarkOakLog();

        @Nullable Resource<Image> blockStrippedDarkOakLogTop();

        @Nullable Resource<Image> blockStrippedJungleLog();

        @Nullable Resource<Image> blockStrippedJungleLogTop();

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

        @Nullable Resource<Image> blockTripwire();

        @Nullable Resource<Image> blockTripwireHook();

        @Nullable Resource<Image> blockTubeCoral();

        @Nullable Resource<Image> blockTubeCoralBlock();

        @Nullable Resource<Image> blockTubeCoralFan();

        @Nullable Resource<Image> blockTuff();

        @Nullable Resource<Image> blockTurtleEgg();

        @Nullable Resource<Image> blockTurtleEggSlightlyCracked();

        @Nullable Resource<Image> blockTurtleEggVeryCracked();

        @Nullable Resource<Image> blockTwistingVines();

        @Nullable Resource<Image> blockTwistingVinesPlant();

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

        @Nullable Resource<Image> blockWeatheredCopper();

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

        @Nullable Resource<Image> entityAlex();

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

        @Nullable Resource<Image> entityBannerFlower();

        @Nullable Resource<Image> entityBannerGlobe();

        @Nullable Resource<Image> entityBannerGradient();

        @Nullable Resource<Image> entityBannerGradientUp();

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

        @Nullable Resource<Image> entitySignsBirch();

        @Nullable Resource<Image> entitySignsCrimson();

        @Nullable Resource<Image> entitySignsDarkOak();

        @Nullable Resource<Image> entitySignsJungle();

        @Nullable Resource<Image> entitySignsOak();

        @Nullable Resource<Image> entitySignsSpruce();

        @Nullable Resource<Image> entitySignsWarped();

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

        @Nullable Resource<Image> entitySquidGlowSquid();

        @Nullable Resource<Image> entitySquidSquid();

        @Nullable Resource<Image> entitySteve();

        @Nullable Resource<Image> entityStriderStrider();

        @Nullable Resource<Image> entityStriderStriderCold();

        @Nullable Resource<Image> entityStriderStriderSaddle();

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

        @Nullable Resource<Image> guiContainerBundle();

        @Nullable Resource<Image> guiContainerCartographyTable();

        @Nullable Resource<Image> guiContainerCraftingTable();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItems();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabs();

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

        @Nullable Resource<Image> guiSocialInteractions();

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

        @Nullable Resource<Image> guiTitleMojangstudios();

        @Nullable Resource<Image> guiToasts();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> guiWorldSelection();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemAcaciaDoor();

        @Nullable Resource<Image> itemAcaciaSign();

        @Nullable Resource<Image> itemAmethystShard();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemArmorStand();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemAxolotlBucket();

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

        @Nullable Resource<Image> itemBlackCandle();

        @Nullable Resource<Image> itemBlackDye();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBlueCandle();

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

        @Nullable Resource<Image> itemBrownCandle();

        @Nullable Resource<Image> itemBrownDye();

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemBundle();

        @Nullable Resource<Image> itemBundleFilled();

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

        @Nullable Resource<Image> itemCopperIngot();

        @Nullable Resource<Image> itemCreeperBannerPattern();

        @Nullable Resource<Image> itemCrimsonDoor();

        @Nullable Resource<Image> itemCrimsonSign();

        @Nullable Resource<Image> itemCrossbowArrow();

        @Nullable Resource<Image> itemCrossbowFirework();

        @Nullable Resource<Image> itemCrossbowPulling0();

        @Nullable Resource<Image> itemCrossbowPulling1();

        @Nullable Resource<Image> itemCrossbowPulling2();

        @Nullable Resource<Image> itemCrossbowStandby();

        @Nullable Resource<Image> itemCyanCandle();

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

        @Nullable Resource<Image> itemGlowBerries();

        @Nullable Resource<Image> itemGlowInkSac();

        @Nullable Resource<Image> itemGlowItemFrame();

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

        @Nullable Resource<Image> itemGrayCandle();

        @Nullable Resource<Image> itemGrayDye();

        @Nullable Resource<Image> itemGreenCandle();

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

        @Nullable Resource<Image> itemMagentaCandle();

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

        @Nullable Resource<Image> itemMusicDiscPigstep();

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

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemOakDoor();

        @Nullable Resource<Image> itemOakSign();

        @Nullable Resource<Image> itemOrangeCandle();

        @Nullable Resource<Image> itemOrangeDye();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPhantomMembrane();

        @Nullable Resource<Image> itemPiglinBannerPattern();

        @Nullable Resource<Image> itemPinkCandle();

        @Nullable Resource<Image> itemPinkDye();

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

        @Nullable Resource<Image> itemRawCopper();

        @Nullable Resource<Image> itemRawGold();

        @Nullable Resource<Image> itemRawIron();

        @Nullable Resource<Image> itemRedCandle();

        @Nullable Resource<Image> itemRedDye();

        @Nullable Resource<Image> itemRedstone();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRottenFlesh();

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

        @Nullable Resource<Image> itemSoulCampfire();

        @Nullable Resource<Image> itemSoulLantern();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSplashPotion();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemSpruceDoor();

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

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemTntMinecart();

        @Nullable Resource<Image> itemTotemOfUndying();

        @Nullable Resource<Image> itemTrident();

        @Nullable Resource<Image> itemTropicalFish();

        @Nullable Resource<Image> itemTropicalFishBucket();

        @Nullable Resource<Image> itemTurtleEgg();

        @Nullable Resource<Image> itemTurtleHelmet();

        @Nullable Resource<Image> itemWarpedDoor();

        @Nullable Resource<Image> itemWarpedFungusOnAStick();

        @Nullable Resource<Image> itemWarpedSign();

        @Nullable Resource<Image> itemWaterBucket();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWheatSeeds();

        @Nullable Resource<Image> itemWhiteCandle();

        @Nullable Resource<Image> itemWhiteDye();

        @Nullable Resource<Image> itemWoodenAxe();

        @Nullable Resource<Image> itemWoodenHoe();

        @Nullable Resource<Image> itemWoodenPickaxe();

        @Nullable Resource<Image> itemWoodenShovel();

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

        @Nullable Resource<Image> itemYellowCandle();

        @Nullable Resource<Image> itemYellowDye();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapBackgroundCheckerboard();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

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

        @Nullable Resource<Image> particleVibration();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @Nullable Resource<Model> blockAcaciaButton();

        @Nullable Resource<Model> blockAcaciaButtonInventory();

        @Nullable Resource<Model> blockAcaciaButtonPressed();

        @Nullable Resource<Model> blockAcaciaDoorBottom();

        @Nullable Resource<Model> blockAcaciaDoorBottomHinge();

        @Nullable Resource<Model> blockAcaciaDoorTop();

        @Nullable Resource<Model> blockAcaciaDoorTopHinge();

        @Nullable Resource<Model> blockAcaciaFenceGate();

        @Nullable Resource<Model> blockAcaciaFenceGateOpen();

        @Nullable Resource<Model> blockAcaciaFenceGateWall();

        @Nullable Resource<Model> blockAcaciaFenceGateWallOpen();

        @Nullable Resource<Model> blockAcaciaFenceInventory();

        @Nullable Resource<Model> blockAcaciaFencePost();

        @Nullable Resource<Model> blockAcaciaFenceSide();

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

        @Nullable Resource<Model> blockBambooLargeLeaves();

        @Nullable Resource<Model> blockBambooSapling();

        @Nullable Resource<Model> blockBambooSmallLeaves();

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

        @Nullable Resource<Model> blockBirchDoorBottom();

        @Nullable Resource<Model> blockBirchDoorBottomHinge();

        @Nullable Resource<Model> blockBirchDoorTop();

        @Nullable Resource<Model> blockBirchDoorTopHinge();

        @Nullable Resource<Model> blockBirchFenceGate();

        @Nullable Resource<Model> blockBirchFenceGateOpen();

        @Nullable Resource<Model> blockBirchFenceGateWall();

        @Nullable Resource<Model> blockBirchFenceGateWallOpen();

        @Nullable Resource<Model> blockBirchFenceInventory();

        @Nullable Resource<Model> blockBirchFencePost();

        @Nullable Resource<Model> blockBirchFenceSide();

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

        @Nullable Resource<Model> blockChest();

        @Nullable Resource<Model> blockChippedAnvil();

        @Nullable Resource<Model> blockChiseledDeepslate();

        @Nullable Resource<Model> blockChiseledNetherBricks();

        @Nullable Resource<Model> blockChiseledPolishedBlackstone();

        @Nullable Resource<Model> blockChiseledQuartzBlock();

        @Nullable Resource<Model> blockChiseledRedSandstone();

        @Nullable Resource<Model> blockChiseledSandstone();

        @Nullable Resource<Model> blockChiseledStoneBricks();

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

        @Nullable Resource<Model> blockCopperOre();

        @Nullable Resource<Model> blockCoralFan();

        @Nullable Resource<Model> blockCoralWallFan();

        @Nullable Resource<Model> blockCornflower();

        @Nullable Resource<Model> blockCrackedDeepslateBricks();

        @Nullable Resource<Model> blockCrackedDeepslateTiles();

        @Nullable Resource<Model> blockCrackedNetherBricks();

        @Nullable Resource<Model> blockCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> blockCrackedStoneBricks();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCrimsonButton();

        @Nullable Resource<Model> blockCrimsonButtonInventory();

        @Nullable Resource<Model> blockCrimsonButtonPressed();

        @Nullable Resource<Model> blockCrimsonDoorBottom();

        @Nullable Resource<Model> blockCrimsonDoorBottomHinge();

        @Nullable Resource<Model> blockCrimsonDoorTop();

        @Nullable Resource<Model> blockCrimsonDoorTopHinge();

        @Nullable Resource<Model> blockCrimsonFenceGate();

        @Nullable Resource<Model> blockCrimsonFenceGateOpen();

        @Nullable Resource<Model> blockCrimsonFenceGateWall();

        @Nullable Resource<Model> blockCrimsonFenceGateWallOpen();

        @Nullable Resource<Model> blockCrimsonFenceInventory();

        @Nullable Resource<Model> blockCrimsonFencePost();

        @Nullable Resource<Model> blockCrimsonFenceSide();

        @Nullable Resource<Model> blockCrimsonFungus();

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

        @Nullable Resource<Model> blockCubeBottomTop();

        @Nullable Resource<Model> blockCubeColumn();

        @Nullable Resource<Model> blockCubeColumnHorizontal();

        @Nullable Resource<Model> blockCubeColumnMirrored();

        @Nullable Resource<Model> blockCubeDirectional();

        @Nullable Resource<Model> blockCubeMirrored();

        @Nullable Resource<Model> blockCubeMirroredAll();

        @Nullable Resource<Model> blockCubeTop();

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

        @Nullable Resource<Model> blockDarkOakDoorBottom();

        @Nullable Resource<Model> blockDarkOakDoorBottomHinge();

        @Nullable Resource<Model> blockDarkOakDoorTop();

        @Nullable Resource<Model> blockDarkOakDoorTopHinge();

        @Nullable Resource<Model> blockDarkOakFenceGate();

        @Nullable Resource<Model> blockDarkOakFenceGateOpen();

        @Nullable Resource<Model> blockDarkOakFenceGateWall();

        @Nullable Resource<Model> blockDarkOakFenceGateWallOpen();

        @Nullable Resource<Model> blockDarkOakFenceInventory();

        @Nullable Resource<Model> blockDarkOakFencePost();

        @Nullable Resource<Model> blockDarkOakFenceSide();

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

        @Nullable Resource<Model> blockDoorBottom();

        @Nullable Resource<Model> blockDoorBottomRh();

        @Nullable Resource<Model> blockDoorTop();

        @Nullable Resource<Model> blockDoorTopRh();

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

        @Nullable Resource<Model> blockExposedCopper();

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

        @Nullable Resource<Model> blockFloweringAzalea();

        @Nullable Resource<Model> blockFloweringAzaleaLeaves();

        @Nullable Resource<Model> blockFourDeadSeaPickles();

        @Nullable Resource<Model> blockFourSeaPickles();

        @Nullable Resource<Model> blockFourSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockFourTurtleEggs();

        @Nullable Resource<Model> blockFourVeryCrackedTurtleEggs();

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

        @Nullable Resource<Model> blockGrass();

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

        @Nullable Resource<Model> blockIronDoorBottom();

        @Nullable Resource<Model> blockIronDoorBottomHinge();

        @Nullable Resource<Model> blockIronDoorTop();

        @Nullable Resource<Model> blockIronDoorTopHinge();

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

        @Nullable Resource<Model> blockJungleDoorBottom();

        @Nullable Resource<Model> blockJungleDoorBottomHinge();

        @Nullable Resource<Model> blockJungleDoorTop();

        @Nullable Resource<Model> blockJungleDoorTopHinge();

        @Nullable Resource<Model> blockJungleFenceGate();

        @Nullable Resource<Model> blockJungleFenceGateOpen();

        @Nullable Resource<Model> blockJungleFenceGateWall();

        @Nullable Resource<Model> blockJungleFenceGateWallOpen();

        @Nullable Resource<Model> blockJungleFenceInventory();

        @Nullable Resource<Model> blockJungleFencePost();

        @Nullable Resource<Model> blockJungleFenceSide();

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

        @Nullable Resource<Model> blockLight();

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

        @Nullable Resource<Model> blockOakDoorBottom();

        @Nullable Resource<Model> blockOakDoorBottomHinge();

        @Nullable Resource<Model> blockOakDoorTop();

        @Nullable Resource<Model> blockOakDoorTopHinge();

        @Nullable Resource<Model> blockOakFenceGate();

        @Nullable Resource<Model> blockOakFenceGateOpen();

        @Nullable Resource<Model> blockOakFenceGateWall();

        @Nullable Resource<Model> blockOakFenceGateWallOpen();

        @Nullable Resource<Model> blockOakFenceInventory();

        @Nullable Resource<Model> blockOakFencePost();

        @Nullable Resource<Model> blockOakFenceSide();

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

        @Nullable Resource<Model> blockOxidizedCopper();

        @Nullable Resource<Model> blockOxidizedCutCopper();

        @Nullable Resource<Model> blockOxidizedCutCopperSlab();

        @Nullable Resource<Model> blockOxidizedCutCopperSlabTop();

        @Nullable Resource<Model> blockOxidizedCutCopperStairs();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsInner();

        @Nullable Resource<Model> blockOxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> blockPackedIce();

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

        @Nullable Resource<Model> blockPottedOakSapling();

        @Nullable Resource<Model> blockPottedOrangeTulip();

        @Nullable Resource<Model> blockPottedOxeyeDaisy();

        @Nullable Resource<Model> blockPottedPinkTulip();

        @Nullable Resource<Model> blockPottedPoppy();

        @Nullable Resource<Model> blockPottedRedMushroom();

        @Nullable Resource<Model> blockPottedRedTulip();

        @Nullable Resource<Model> blockPottedSpruceSapling();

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

        @Nullable Resource<Model> blockSculkSensor();

        @Nullable Resource<Model> blockSculkSensorActive();

        @Nullable Resource<Model> blockSculkSensorInactive();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSeaPickle();

        @Nullable Resource<Model> blockSeagrass();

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

        @Nullable Resource<Model> blockSpruceDoorBottom();

        @Nullable Resource<Model> blockSpruceDoorBottomHinge();

        @Nullable Resource<Model> blockSpruceDoorTop();

        @Nullable Resource<Model> blockSpruceDoorTopHinge();

        @Nullable Resource<Model> blockSpruceFenceGate();

        @Nullable Resource<Model> blockSpruceFenceGateOpen();

        @Nullable Resource<Model> blockSpruceFenceGateWall();

        @Nullable Resource<Model> blockSpruceFenceGateWallOpen();

        @Nullable Resource<Model> blockSpruceFenceInventory();

        @Nullable Resource<Model> blockSpruceFencePost();

        @Nullable Resource<Model> blockSpruceFenceSide();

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

        @Nullable Resource<Model> blockStrippedBirchLog();

        @Nullable Resource<Model> blockStrippedBirchLogHorizontal();

        @Nullable Resource<Model> blockStrippedBirchWood();

        @Nullable Resource<Model> blockStrippedCrimsonHyphae();

        @Nullable Resource<Model> blockStrippedCrimsonStem();

        @Nullable Resource<Model> blockStrippedDarkOakLog();

        @Nullable Resource<Model> blockStrippedDarkOakLogHorizontal();

        @Nullable Resource<Model> blockStrippedDarkOakWood();

        @Nullable Resource<Model> blockStrippedJungleLog();

        @Nullable Resource<Model> blockStrippedJungleLogHorizontal();

        @Nullable Resource<Model> blockStrippedJungleWood();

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

        @Nullable Resource<Model> blockTemplateChorusFlower();

        @Nullable Resource<Model> blockTemplateCommandBlock();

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

        @Nullable Resource<Model> blockTurtleEgg();

        @Nullable Resource<Model> blockTwistingVines();

        @Nullable Resource<Model> blockTwistingVinesPlant();

        @Nullable Resource<Model> blockTwoDeadSeaPickles();

        @Nullable Resource<Model> blockTwoSeaPickles();

        @Nullable Resource<Model> blockTwoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockTwoTurtleEggs();

        @Nullable Resource<Model> blockTwoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockVeryCrackedTurtleEgg();

        @Nullable Resource<Model> blockVine();

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallTorch();

        @Nullable Resource<Model> blockWarpedButton();

        @Nullable Resource<Model> blockWarpedButtonInventory();

        @Nullable Resource<Model> blockWarpedButtonPressed();

        @Nullable Resource<Model> blockWarpedDoorBottom();

        @Nullable Resource<Model> blockWarpedDoorBottomHinge();

        @Nullable Resource<Model> blockWarpedDoorTop();

        @Nullable Resource<Model> blockWarpedDoorTopHinge();

        @Nullable Resource<Model> blockWarpedFenceGate();

        @Nullable Resource<Model> blockWarpedFenceGateOpen();

        @Nullable Resource<Model> blockWarpedFenceGateWall();

        @Nullable Resource<Model> blockWarpedFenceGateWallOpen();

        @Nullable Resource<Model> blockWarpedFenceInventory();

        @Nullable Resource<Model> blockWarpedFencePost();

        @Nullable Resource<Model> blockWarpedFenceSide();

        @Nullable Resource<Model> blockWarpedFungus();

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

        @Nullable Resource<Model> blockWeatheredCopper();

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

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaFence();

        @Nullable Resource<Model> itemAcaciaFenceGate();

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

        @Nullable Resource<Model> itemAnvil();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemAxolotlBucket();

        @Nullable Resource<Model> itemAxolotlSpawnEgg();

        @Nullable Resource<Model> itemAzalea();

        @Nullable Resource<Model> itemAzaleaLeaves();

        @Nullable Resource<Model> itemAzureBluet();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBamboo();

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

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchFence();

        @Nullable Resource<Model> itemBirchFenceGate();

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

        @Nullable Resource<Model> itemBubbleCoral();

        @Nullable Resource<Model> itemBubbleCoralBlock();

        @Nullable Resource<Model> itemBubbleCoralFan();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemBuddingAmethyst();

        @Nullable Resource<Model> itemBundle();

        @Nullable Resource<Model> itemBundleFilled();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCalcite();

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

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChickenSpawnEgg();

        @Nullable Resource<Model> itemChippedAnvil();

        @Nullable Resource<Model> itemChiseledDeepslate();

        @Nullable Resource<Model> itemChiseledNetherBricks();

        @Nullable Resource<Model> itemChiseledPolishedBlackstone();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemChiseledRedSandstone();

        @Nullable Resource<Model> itemChiseledSandstone();

        @Nullable Resource<Model> itemChiseledStoneBricks();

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

        @Nullable Resource<Model> itemCopperIngot();

        @Nullable Resource<Model> itemCopperOre();

        @Nullable Resource<Model> itemCornflower();

        @Nullable Resource<Model> itemCowSpawnEgg();

        @Nullable Resource<Model> itemCrackedDeepslateBricks();

        @Nullable Resource<Model> itemCrackedDeepslateTiles();

        @Nullable Resource<Model> itemCrackedNetherBricks();

        @Nullable Resource<Model> itemCrackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> itemCrackedStoneBricks();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCreeperBannerPattern();

        @Nullable Resource<Model> itemCreeperHead();

        @Nullable Resource<Model> itemCreeperSpawnEgg();

        @Nullable Resource<Model> itemCrimsonButton();

        @Nullable Resource<Model> itemCrimsonDoor();

        @Nullable Resource<Model> itemCrimsonFence();

        @Nullable Resource<Model> itemCrimsonFenceGate();

        @Nullable Resource<Model> itemCrimsonFungus();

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

        @Nullable Resource<Model> itemDarkOakBoat();

        @Nullable Resource<Model> itemDarkOakButton();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakFence();

        @Nullable Resource<Model> itemDarkOakFenceGate();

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

        @Nullable Resource<Model> itemDioriteSlab();

        @Nullable Resource<Model> itemDioriteStairs();

        @Nullable Resource<Model> itemDioriteWall();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDirtPath();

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

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemEndermanSpawnEgg();

        @Nullable Resource<Model> itemEndermiteSpawnEgg();

        @Nullable Resource<Model> itemEvokerSpawnEgg();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemExposedCopper();

        @Nullable Resource<Model> itemExposedCutCopper();

        @Nullable Resource<Model> itemExposedCutCopperSlab();

        @Nullable Resource<Model> itemExposedCutCopperStairs();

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

        @Nullable Resource<Model> itemFlowerBannerPattern();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFloweringAzalea();

        @Nullable Resource<Model> itemFloweringAzaleaLeaves();

        @Nullable Resource<Model> itemFoxSpawnEgg();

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

        @Nullable Resource<Model> itemGoatSpawnEgg();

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

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGraniteSlab();

        @Nullable Resource<Model> itemGraniteStairs();

        @Nullable Resource<Model> itemGraniteWall();

        @Nullable Resource<Model> itemGrass();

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

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHangingRoots();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeartOfTheSea();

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

        @Nullable Resource<Model> itemJackOLantern();

        @Nullable Resource<Model> itemJigsaw();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleButton();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleFence();

        @Nullable Resource<Model> itemJungleFenceGate();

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

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherHorseArmor();

        @Nullable Resource<Model> itemLeatherLeggings();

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

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMediumAmethystBud();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMelonSlice();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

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

        @Nullable Resource<Model> itemMuleSpawnEgg();

        @Nullable Resource<Model> itemMushroomStem();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMusicDisc11();

        @Nullable Resource<Model> itemMusicDisc13();

        @Nullable Resource<Model> itemMusicDiscBlocks();

        @Nullable Resource<Model> itemMusicDiscCat();

        @Nullable Resource<Model> itemMusicDiscChirp();

        @Nullable Resource<Model> itemMusicDiscFar();

        @Nullable Resource<Model> itemMusicDiscMall();

        @Nullable Resource<Model> itemMusicDiscMellohi();

        @Nullable Resource<Model> itemMusicDiscPigstep();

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

        @Nullable Resource<Model> itemNetheriteChestplate();

        @Nullable Resource<Model> itemNetheriteHelmet();

        @Nullable Resource<Model> itemNetheriteHoe();

        @Nullable Resource<Model> itemNetheriteIngot();

        @Nullable Resource<Model> itemNetheriteLeggings();

        @Nullable Resource<Model> itemNetheritePickaxe();

        @Nullable Resource<Model> itemNetheriteScrap();

        @Nullable Resource<Model> itemNetheriteShovel();

        @Nullable Resource<Model> itemNetheriteSword();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteBlock();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakButton();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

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

        @Nullable Resource<Model> itemOxidizedCopper();

        @Nullable Resource<Model> itemOxidizedCutCopper();

        @Nullable Resource<Model> itemOxidizedCutCopperSlab();

        @Nullable Resource<Model> itemOxidizedCutCopperStairs();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPandaSpawnEgg();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemParrotSpawnEgg();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPetrifiedOakSlab();

        @Nullable Resource<Model> itemPhantomMembrane();

        @Nullable Resource<Model> itemPhantomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemPiglinBannerPattern();

        @Nullable Resource<Model> itemPiglinBruteSpawnEgg();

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

        @Nullable Resource<Model> itemPinkShulkerBox();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkTerracotta();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPlayerHead();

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

        @Nullable Resource<Model> itemRavagerSpawnEgg();

        @Nullable Resource<Model> itemRawCopper();

        @Nullable Resource<Model> itemRawCopperBlock();

        @Nullable Resource<Model> itemRawGold();

        @Nullable Resource<Model> itemRawGoldBlock();

        @Nullable Resource<Model> itemRawIron();

        @Nullable Resource<Model> itemRawIronBlock();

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

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRepeatingCommandBlock();

        @Nullable Resource<Model> itemRespawnAnchor();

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

        @Nullable Resource<Model> itemSculkSensor();

        @Nullable Resource<Model> itemScute();

        @Nullable Resource<Model> itemSeaLantern();

        @Nullable Resource<Model> itemSeaPickle();

        @Nullable Resource<Model> itemSeagrass();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemSheepSpawnEgg();

        @Nullable Resource<Model> itemShield();

        @Nullable Resource<Model> itemShieldBlocking();

        @Nullable Resource<Model> itemShroomlight();

        @Nullable Resource<Model> itemShulkerBox();

        @Nullable Resource<Model> itemShulkerShell();

        @Nullable Resource<Model> itemShulkerSpawnEgg();

        @Nullable Resource<Model> itemSilverfishSpawnEgg();

        @Nullable Resource<Model> itemSkeletonHorseSpawnEgg();

        @Nullable Resource<Model> itemSkeletonSkull();

        @Nullable Resource<Model> itemSkeletonSpawnEgg();

        @Nullable Resource<Model> itemSkullBannerPattern();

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

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowBlock();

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

        @Nullable Resource<Model> itemSplashPotion();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemSporeBlossom();

        @Nullable Resource<Model> itemSpruceBoat();

        @Nullable Resource<Model> itemSpruceButton();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceFence();

        @Nullable Resource<Model> itemSpruceFenceGate();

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

        @Nullable Resource<Model> itemStrippedBirchLog();

        @Nullable Resource<Model> itemStrippedBirchWood();

        @Nullable Resource<Model> itemStrippedCrimsonHyphae();

        @Nullable Resource<Model> itemStrippedCrimsonStem();

        @Nullable Resource<Model> itemStrippedDarkOakLog();

        @Nullable Resource<Model> itemStrippedDarkOakWood();

        @Nullable Resource<Model> itemStrippedJungleLog();

        @Nullable Resource<Model> itemStrippedJungleWood();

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

        @Nullable Resource<Model> itemSuspiciousStew();

        @Nullable Resource<Model> itemSweetBerries();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTarget();

        @Nullable Resource<Model> itemTemplateBanner();

        @Nullable Resource<Model> itemTemplateBed();

        @Nullable Resource<Model> itemTemplateShulkerBox();

        @Nullable Resource<Model> itemTemplateSkull();

        @Nullable Resource<Model> itemTemplateSpawnEgg();

        @Nullable Resource<Model> itemTerracotta();

        @Nullable Resource<Model> itemTintedGlass();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTotemOfUndying();

        @Nullable Resource<Model> itemTraderLlamaSpawnEgg();

        @Nullable Resource<Model> itemTrappedChest();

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

        @Nullable Resource<Model> itemTurtleEgg();

        @Nullable Resource<Model> itemTurtleHelmet();

        @Nullable Resource<Model> itemTurtleSpawnEgg();

        @Nullable Resource<Model> itemTwistingVines();

        @Nullable Resource<Model> itemVexSpawnEgg();

        @Nullable Resource<Model> itemVillagerSpawnEgg();

        @Nullable Resource<Model> itemVindicatorSpawnEgg();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWanderingTraderSpawnEgg();

        @Nullable Resource<Model> itemWarpedButton();

        @Nullable Resource<Model> itemWarpedDoor();

        @Nullable Resource<Model> itemWarpedFence();

        @Nullable Resource<Model> itemWarpedFenceGate();

        @Nullable Resource<Model> itemWarpedFungus();

        @Nullable Resource<Model> itemWarpedFungusOnAStick();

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

        @Nullable Resource<Model> itemWaxedCopperBlock();

        @Nullable Resource<Model> itemWaxedCutCopper();

        @Nullable Resource<Model> itemWaxedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedExposedCopper();

        @Nullable Resource<Model> itemWaxedExposedCutCopper();

        @Nullable Resource<Model> itemWaxedExposedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedExposedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedOxidizedCopper();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopper();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopperSlab();

        @Nullable Resource<Model> itemWaxedOxidizedCutCopperStairs();

        @Nullable Resource<Model> itemWaxedWeatheredCopper();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopper();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopperSlab();

        @Nullable Resource<Model> itemWaxedWeatheredCutCopperStairs();

        @Nullable Resource<Model> itemWeatheredCopper();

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

        @Nullable Resource<Model> itemWitchSpawnEgg();

        @Nullable Resource<Model> itemWitherRose();

        @Nullable Resource<Model> itemWitherSkeletonSkull();

        @Nullable Resource<Model> itemWitherSkeletonSpawnEgg();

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

        @Nullable Resource<Language> furIt();

        @Nullable Resource<Language> fyNl();

        @Nullable Resource<Language> gaIe();

        @Nullable Resource<Language> gdGb();

        @Nullable Resource<Language> glEs();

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

        @Nullable Resource<Language> tok();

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

        @Nullable Resource<Language> zlmArab();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1162Platform.BlockTags {

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag crystalSoundBlocks();

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag featuresCannotReplace();

        @NotNull Feature.Tag geodeInvalidBlocks();

        @NotNull Feature.Tag insideStepSoundBlocks();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag lavaPoolStoneReplaceables();

        @NotNull Feature.Tag lushGroundReplaceable();

        @NotNull Feature.Tag mineableAxe();

        @NotNull Feature.Tag mineableHoe();

        @NotNull Feature.Tag mineablePickaxe();

        @NotNull Feature.Tag mineableShovel();

        @NotNull Feature.Tag mossReplaceable();

        @NotNull Feature.Tag needsDiamondTool();

        @NotNull Feature.Tag needsIronTool();

        @NotNull Feature.Tag needsStoneTool();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag smallDripleafPlaceable();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag stoneOreReplaceables();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1162Platform.ItemTags {

        @NotNull Feature.Tag axolotlTemptItems();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag piglinFood();

        @NotNull Feature.Tag redstoneOres();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1160Platform.EntityTags {

        @NotNull Feature.Tag axolotlAlwaysHostiles();

        @NotNull Feature.Tag axolotlHuntTargets();

        @NotNull Feature.Tag freezeHurtsExtraTypes();

        @NotNull Feature.Tag freezeImmuneEntityTypes();

        @NotNull Feature.Tag powderSnowWalkableMobs();

    }

    @ApiStatus.NonExtendable
    interface SpawnCategories extends Minecraft1160Platform.SpawnCategories {

        @Nullable Key<Key.SpawnCategory> undergroundWaterCreature();

    }

    @ApiStatus.NonExtendable
    interface Colors extends Minecraft1160Platform.Colors {

        @Nullable Color deepslateMap();

        @Nullable Color glowLichenMap();

        @Nullable Color rawIronMap();

    }

}
