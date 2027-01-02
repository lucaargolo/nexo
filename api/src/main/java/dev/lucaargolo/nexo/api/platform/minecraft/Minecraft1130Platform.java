package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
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
public interface Minecraft1130Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Minecraft1120Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1120Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull BiomeColors biomeColors();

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

        @NotNull Feature.Identity<BlockBase> acaciaSlab();

        @NotNull Feature.Identity<BlockBase> acaciaStairs();

        @NotNull Feature.Identity<BlockBase> acaciaTrapdoor();

        @NotNull Feature.Identity<BlockBase> acaciaWood();

        @NotNull Feature.Identity<BlockBase> activatorRail();

        @NotNull Feature.Identity<BlockBase> air();

        @NotNull Feature.Identity<BlockBase> allium();

        @NotNull Feature.Identity<BlockBase> andesite();

        @NotNull Feature.Identity<BlockBase> anvil();

        @NotNull Feature.Identity<BlockBase> attachedMelonStem();

        @NotNull Feature.Identity<BlockBase> attachedPumpkinStem();

        @NotNull Feature.Identity<BlockBase> azureBluet();

        @NotNull Feature.Identity<BlockBase> barrier();

        @NotNull Feature.Identity<BlockBase> beacon();

        @NotNull Feature.Identity<BlockBase> bedrock();

        @NotNull Feature.Identity<BlockBase> beetroots();

        @NotNull Feature.Identity<BlockBase> birchButton();

        @NotNull Feature.Identity<BlockBase> birchDoor();

        @NotNull Feature.Identity<BlockBase> birchFence();

        @NotNull Feature.Identity<BlockBase> birchFenceGate();

        @NotNull Feature.Identity<BlockBase> birchLeaves();

        @NotNull Feature.Identity<BlockBase> birchLog();

        @NotNull Feature.Identity<BlockBase> birchPlanks();

        @NotNull Feature.Identity<BlockBase> birchPressurePlate();

        @NotNull Feature.Identity<BlockBase> birchSapling();

        @NotNull Feature.Identity<BlockBase> birchSlab();

        @NotNull Feature.Identity<BlockBase> birchStairs();

        @NotNull Feature.Identity<BlockBase> birchTrapdoor();

        @NotNull Feature.Identity<BlockBase> birchWood();

        @NotNull Feature.Identity<BlockBase> blackBanner();

        @NotNull Feature.Identity<BlockBase> blackBed();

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

        @NotNull Feature.Identity<BlockBase> blueBanner();

        @NotNull Feature.Identity<BlockBase> blueBed();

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

        @NotNull Feature.Identity<BlockBase> bricks();

        @NotNull Feature.Identity<BlockBase> brownBanner();

        @NotNull Feature.Identity<BlockBase> brownBed();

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

        @NotNull Feature.Identity<BlockBase> cactus();

        @NotNull Feature.Identity<BlockBase> cake();

        @NotNull Feature.Identity<BlockBase> carrots();

        @NotNull Feature.Identity<BlockBase> carvedPumpkin();

        @NotNull Feature.Identity<BlockBase> cauldron();

        @NotNull Feature.Identity<BlockBase> caveAir();

        @NotNull Feature.Identity<BlockBase> chainCommandBlock();

        @NotNull Feature.Identity<BlockBase> chest();

        @NotNull Feature.Identity<BlockBase> chippedAnvil();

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

        @NotNull Feature.Identity<BlockBase> cobblestone();

        @NotNull Feature.Identity<BlockBase> cobblestoneSlab();

        @NotNull Feature.Identity<BlockBase> cobblestoneStairs();

        @NotNull Feature.Identity<BlockBase> cobblestoneWall();

        @NotNull Feature.Identity<BlockBase> cobweb();

        @NotNull Feature.Identity<BlockBase> cocoa();

        @NotNull Feature.Identity<BlockBase> commandBlock();

        @NotNull Feature.Identity<BlockBase> comparator();

        @NotNull Feature.Identity<BlockBase> conduit();

        @NotNull Feature.Identity<BlockBase> crackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> craftingTable();

        @NotNull Feature.Identity<BlockBase> creeperHead();

        @NotNull Feature.Identity<BlockBase> creeperWallHead();

        @NotNull Feature.Identity<BlockBase> cutRedSandstone();

        @NotNull Feature.Identity<BlockBase> cutSandstone();

        @NotNull Feature.Identity<BlockBase> cyanBanner();

        @NotNull Feature.Identity<BlockBase> cyanBed();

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

        @NotNull Feature.Identity<BlockBase> darkOakSlab();

        @NotNull Feature.Identity<BlockBase> darkOakStairs();

        @NotNull Feature.Identity<BlockBase> darkOakTrapdoor();

        @NotNull Feature.Identity<BlockBase> darkOakWood();

        @NotNull Feature.Identity<BlockBase> darkPrismarine();

        @NotNull Feature.Identity<BlockBase> darkPrismarineSlab();

        @NotNull Feature.Identity<BlockBase> darkPrismarineStairs();

        @NotNull Feature.Identity<BlockBase> daylightDetector();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralFan();

        @NotNull Feature.Identity<BlockBase> deadBrainCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadBush();

        @NotNull Feature.Identity<BlockBase> deadFireCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadFireCoralFan();

        @NotNull Feature.Identity<BlockBase> deadFireCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadHornCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadHornCoralFan();

        @NotNull Feature.Identity<BlockBase> deadHornCoralWallFan();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralFan();

        @NotNull Feature.Identity<BlockBase> deadTubeCoralWallFan();

        @NotNull Feature.Identity<BlockBase> detectorRail();

        @NotNull Feature.Identity<BlockBase> diamondBlock();

        @NotNull Feature.Identity<BlockBase> diamondOre();

        @NotNull Feature.Identity<BlockBase> diorite();

        @NotNull Feature.Identity<BlockBase> dirt();

        @NotNull Feature.Identity<BlockBase> dispenser();

        @NotNull Feature.Identity<BlockBase> dragonEgg();

        @NotNull Feature.Identity<BlockBase> dragonHead();

        @NotNull Feature.Identity<BlockBase> dragonWallHead();

        @NotNull Feature.Identity<BlockBase> driedKelpBlock();

        @NotNull Feature.Identity<BlockBase> dropper();

        @NotNull Feature.Identity<BlockBase> emeraldBlock();

        @NotNull Feature.Identity<BlockBase> emeraldOre();

        @NotNull Feature.Identity<BlockBase> enchantingTable();

        @NotNull Feature.Identity<BlockBase> endGateway();

        @NotNull Feature.Identity<BlockBase> endPortal();

        @NotNull Feature.Identity<BlockBase> endPortalFrame();

        @NotNull Feature.Identity<BlockBase> endRod();

        @NotNull Feature.Identity<BlockBase> endStone();

        @NotNull Feature.Identity<BlockBase> endStoneBricks();

        @NotNull Feature.Identity<BlockBase> enderChest();

        @NotNull Feature.Identity<BlockBase> farmland();

        @NotNull Feature.Identity<BlockBase> fern();

        @NotNull Feature.Identity<BlockBase> fire();

        @NotNull Feature.Identity<BlockBase> fireCoral();

        @NotNull Feature.Identity<BlockBase> fireCoralBlock();

        @NotNull Feature.Identity<BlockBase> fireCoralFan();

        @NotNull Feature.Identity<BlockBase> fireCoralWallFan();

        @NotNull Feature.Identity<BlockBase> flowerPot();

        @NotNull Feature.Identity<BlockBase> frostedIce();

        @NotNull Feature.Identity<BlockBase> furnace();

        @NotNull Feature.Identity<BlockBase> glass();

        @NotNull Feature.Identity<BlockBase> glassPane();

        @NotNull Feature.Identity<BlockBase> glowstone();

        @NotNull Feature.Identity<BlockBase> goldBlock();

        @NotNull Feature.Identity<BlockBase> goldOre();

        @NotNull Feature.Identity<BlockBase> granite();

        @NotNull Feature.Identity<BlockBase> grass();

        @NotNull Feature.Identity<BlockBase> grassBlock();

        @NotNull Feature.Identity<BlockBase> grassPath();

        @NotNull Feature.Identity<BlockBase> gravel();

        @NotNull Feature.Identity<BlockBase> grayBanner();

        @NotNull Feature.Identity<BlockBase> grayBed();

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

        @NotNull Feature.Identity<BlockBase> hayBlock();

        @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> hopper();

        @NotNull Feature.Identity<BlockBase> hornCoral();

        @NotNull Feature.Identity<BlockBase> hornCoralBlock();

        @NotNull Feature.Identity<BlockBase> hornCoralFan();

        @NotNull Feature.Identity<BlockBase> hornCoralWallFan();

        @NotNull Feature.Identity<BlockBase> ice();

        @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedCobblestone();

        @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedStone();

        @NotNull Feature.Identity<BlockBase> infestedStoneBricks();

        @NotNull Feature.Identity<BlockBase> ironBars();

        @NotNull Feature.Identity<BlockBase> ironBlock();

        @NotNull Feature.Identity<BlockBase> ironDoor();

        @NotNull Feature.Identity<BlockBase> ironOre();

        @NotNull Feature.Identity<BlockBase> ironTrapdoor();

        @NotNull Feature.Identity<BlockBase> jackOLantern();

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

        @NotNull Feature.Identity<BlockBase> jungleSlab();

        @NotNull Feature.Identity<BlockBase> jungleStairs();

        @NotNull Feature.Identity<BlockBase> jungleTrapdoor();

        @NotNull Feature.Identity<BlockBase> jungleWood();

        @NotNull Feature.Identity<BlockBase> kelp();

        @NotNull Feature.Identity<BlockBase> kelpPlant();

        @NotNull Feature.Identity<BlockBase> ladder();

        @NotNull Feature.Identity<BlockBase> lapisBlock();

        @NotNull Feature.Identity<BlockBase> lapisOre();

        @NotNull Feature.Identity<BlockBase> largeFern();

        @NotNull Feature.Identity<BlockBase> lava();

        @NotNull Feature.Identity<BlockBase> lever();

        @NotNull Feature.Identity<BlockBase> lightBlueBanner();

        @NotNull Feature.Identity<BlockBase> lightBlueBed();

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

        @NotNull Feature.Identity<BlockBase> lilac();

        @NotNull Feature.Identity<BlockBase> lilyPad();

        @NotNull Feature.Identity<BlockBase> limeBanner();

        @NotNull Feature.Identity<BlockBase> limeBed();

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

        @NotNull Feature.Identity<BlockBase> magentaBanner();

        @NotNull Feature.Identity<BlockBase> magentaBed();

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

        @NotNull Feature.Identity<BlockBase> melon();

        @NotNull Feature.Identity<BlockBase> melonStem();

        @NotNull Feature.Identity<BlockBase> mossyCobblestone();

        @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<BlockBase> mossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> movingPiston();

        @NotNull Feature.Identity<BlockBase> mushroomStem();

        @NotNull Feature.Identity<BlockBase> mycelium();

        @NotNull Feature.Identity<BlockBase> netherBrickFence();

        @NotNull Feature.Identity<BlockBase> netherBrickSlab();

        @NotNull Feature.Identity<BlockBase> netherBrickStairs();

        @NotNull Feature.Identity<BlockBase> netherBricks();

        @NotNull Feature.Identity<BlockBase> netherPortal();

        @NotNull Feature.Identity<BlockBase> netherQuartzOre();

        @NotNull Feature.Identity<BlockBase> netherWart();

        @NotNull Feature.Identity<BlockBase> netherWartBlock();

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

        @NotNull Feature.Identity<BlockBase> oakSlab();

        @NotNull Feature.Identity<BlockBase> oakStairs();

        @NotNull Feature.Identity<BlockBase> oakTrapdoor();

        @NotNull Feature.Identity<BlockBase> oakWood();

        @NotNull Feature.Identity<BlockBase> observer();

        @NotNull Feature.Identity<BlockBase> obsidian();

        @NotNull Feature.Identity<BlockBase> orangeBanner();

        @NotNull Feature.Identity<BlockBase> orangeBed();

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

        @NotNull Feature.Identity<BlockBase> packedIce();

        @NotNull Feature.Identity<BlockBase> peony();

        @NotNull Feature.Identity<BlockBase> petrifiedOakSlab();

        @NotNull Feature.Identity<BlockBase> pinkBanner();

        @NotNull Feature.Identity<BlockBase> pinkBed();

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

        @NotNull Feature.Identity<BlockBase> polishedAndesite();

        @NotNull Feature.Identity<BlockBase> polishedDiorite();

        @NotNull Feature.Identity<BlockBase> polishedGranite();

        @NotNull Feature.Identity<BlockBase> poppy();

        @NotNull Feature.Identity<BlockBase> potatoes();

        @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<BlockBase> pottedAllium();

        @NotNull Feature.Identity<BlockBase> pottedAzureBluet();

        @NotNull Feature.Identity<BlockBase> pottedBirchSapling();

        @NotNull Feature.Identity<BlockBase> pottedBlueOrchid();

        @NotNull Feature.Identity<BlockBase> pottedBrownMushroom();

        @NotNull Feature.Identity<BlockBase> pottedCactus();

        @NotNull Feature.Identity<BlockBase> pottedDandelion();

        @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedDeadBush();

        @NotNull Feature.Identity<BlockBase> pottedFern();

        @NotNull Feature.Identity<BlockBase> pottedJungleSapling();

        @NotNull Feature.Identity<BlockBase> pottedOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedOrangeTulip();

        @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy();

        @NotNull Feature.Identity<BlockBase> pottedPinkTulip();

        @NotNull Feature.Identity<BlockBase> pottedPoppy();

        @NotNull Feature.Identity<BlockBase> pottedRedMushroom();

        @NotNull Feature.Identity<BlockBase> pottedRedTulip();

        @NotNull Feature.Identity<BlockBase> pottedSpruceSapling();

        @NotNull Feature.Identity<BlockBase> pottedWhiteTulip();

        @NotNull Feature.Identity<BlockBase> poweredRail();

        @NotNull Feature.Identity<BlockBase> prismarine();

        @NotNull Feature.Identity<BlockBase> prismarineBrickSlab();

        @NotNull Feature.Identity<BlockBase> prismarineBrickStairs();

        @NotNull Feature.Identity<BlockBase> prismarineBricks();

        @NotNull Feature.Identity<BlockBase> prismarineSlab();

        @NotNull Feature.Identity<BlockBase> prismarineStairs();

        @NotNull Feature.Identity<BlockBase> pumpkin();

        @NotNull Feature.Identity<BlockBase> pumpkinStem();

        @NotNull Feature.Identity<BlockBase> purpleBanner();

        @NotNull Feature.Identity<BlockBase> purpleBed();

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

        @NotNull Feature.Identity<BlockBase> quartzPillar();

        @NotNull Feature.Identity<BlockBase> quartzSlab();

        @NotNull Feature.Identity<BlockBase> quartzStairs();

        @NotNull Feature.Identity<BlockBase> rail();

        @NotNull Feature.Identity<BlockBase> redBanner();

        @NotNull Feature.Identity<BlockBase> redBed();

        @NotNull Feature.Identity<BlockBase> redCarpet();

        @NotNull Feature.Identity<BlockBase> redConcrete();

        @NotNull Feature.Identity<BlockBase> redConcretePowder();

        @NotNull Feature.Identity<BlockBase> redGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> redMushroom();

        @NotNull Feature.Identity<BlockBase> redMushroomBlock();

        @NotNull Feature.Identity<BlockBase> redNetherBricks();

        @NotNull Feature.Identity<BlockBase> redSand();

        @NotNull Feature.Identity<BlockBase> redSandstone();

        @NotNull Feature.Identity<BlockBase> redSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> redSandstoneStairs();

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

        @NotNull Feature.Identity<BlockBase> roseBush();

        @NotNull Feature.Identity<BlockBase> sand();

        @NotNull Feature.Identity<BlockBase> sandstone();

        @NotNull Feature.Identity<BlockBase> sandstoneSlab();

        @NotNull Feature.Identity<BlockBase> sandstoneStairs();

        @NotNull Feature.Identity<BlockBase> seaLantern();

        @NotNull Feature.Identity<BlockBase> seaPickle();

        @NotNull Feature.Identity<BlockBase> seagrass();

        @NotNull Feature.Identity<BlockBase> shulkerBox();

        @NotNull Feature.Identity<BlockBase> sign();

        @NotNull Feature.Identity<BlockBase> skeletonSkull();

        @NotNull Feature.Identity<BlockBase> skeletonWallSkull();

        @NotNull Feature.Identity<BlockBase> slimeBlock();

        @NotNull Feature.Identity<BlockBase> smoothQuartz();

        @NotNull Feature.Identity<BlockBase> smoothRedSandstone();

        @NotNull Feature.Identity<BlockBase> smoothSandstone();

        @NotNull Feature.Identity<BlockBase> smoothStone();

        @NotNull Feature.Identity<BlockBase> snow();

        @NotNull Feature.Identity<BlockBase> snowBlock();

        @NotNull Feature.Identity<BlockBase> soulSand();

        @NotNull Feature.Identity<BlockBase> spawner();

        @NotNull Feature.Identity<BlockBase> sponge();

        @NotNull Feature.Identity<BlockBase> spruceButton();

        @NotNull Feature.Identity<BlockBase> spruceDoor();

        @NotNull Feature.Identity<BlockBase> spruceFence();

        @NotNull Feature.Identity<BlockBase> spruceFenceGate();

        @NotNull Feature.Identity<BlockBase> spruceLeaves();

        @NotNull Feature.Identity<BlockBase> spruceLog();

        @NotNull Feature.Identity<BlockBase> sprucePlanks();

        @NotNull Feature.Identity<BlockBase> sprucePressurePlate();

        @NotNull Feature.Identity<BlockBase> spruceSapling();

        @NotNull Feature.Identity<BlockBase> spruceSlab();

        @NotNull Feature.Identity<BlockBase> spruceStairs();

        @NotNull Feature.Identity<BlockBase> spruceTrapdoor();

        @NotNull Feature.Identity<BlockBase> spruceWood();

        @NotNull Feature.Identity<BlockBase> stickyPiston();

        @NotNull Feature.Identity<BlockBase> stone();

        @NotNull Feature.Identity<BlockBase> stoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> stoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> stoneBricks();

        @NotNull Feature.Identity<BlockBase> stoneButton();

        @NotNull Feature.Identity<BlockBase> stonePressurePlate();

        @NotNull Feature.Identity<BlockBase> stoneSlab();

        @NotNull Feature.Identity<BlockBase> strippedAcaciaLog();

        @NotNull Feature.Identity<BlockBase> strippedAcaciaWood();

        @NotNull Feature.Identity<BlockBase> strippedBirchLog();

        @NotNull Feature.Identity<BlockBase> strippedBirchWood();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakLog();

        @NotNull Feature.Identity<BlockBase> strippedDarkOakWood();

        @NotNull Feature.Identity<BlockBase> strippedJungleLog();

        @NotNull Feature.Identity<BlockBase> strippedJungleWood();

        @NotNull Feature.Identity<BlockBase> strippedOakLog();

        @NotNull Feature.Identity<BlockBase> strippedOakWood();

        @NotNull Feature.Identity<BlockBase> strippedSpruceLog();

        @NotNull Feature.Identity<BlockBase> strippedSpruceWood();

        @NotNull Feature.Identity<BlockBase> structureBlock();

        @NotNull Feature.Identity<BlockBase> structureVoid();

        @NotNull Feature.Identity<BlockBase> sugarCane();

        @NotNull Feature.Identity<BlockBase> sunflower();

        @NotNull Feature.Identity<BlockBase> tallGrass();

        @NotNull Feature.Identity<BlockBase> tallSeagrass();

        @NotNull Feature.Identity<BlockBase> terracotta();

        @NotNull Feature.Identity<BlockBase> tnt();

        @NotNull Feature.Identity<BlockBase> torch();

        @NotNull Feature.Identity<BlockBase> trappedChest();

        @NotNull Feature.Identity<BlockBase> tripwire();

        @NotNull Feature.Identity<BlockBase> tripwireHook();

        @NotNull Feature.Identity<BlockBase> tubeCoral();

        @NotNull Feature.Identity<BlockBase> tubeCoralBlock();

        @NotNull Feature.Identity<BlockBase> tubeCoralFan();

        @NotNull Feature.Identity<BlockBase> tubeCoralWallFan();

        @NotNull Feature.Identity<BlockBase> turtleEgg();

        @NotNull Feature.Identity<BlockBase> vine();

        @NotNull Feature.Identity<BlockBase> voidAir();

        @NotNull Feature.Identity<BlockBase> wallSign();

        @NotNull Feature.Identity<BlockBase> wallTorch();

        @NotNull Feature.Identity<BlockBase> water();

        @NotNull Feature.Identity<BlockBase> wetSponge();

        @NotNull Feature.Identity<BlockBase> wheat();

        @NotNull Feature.Identity<BlockBase> whiteBanner();

        @NotNull Feature.Identity<BlockBase> whiteBed();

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

        @NotNull Feature.Identity<BlockBase> witherSkeletonSkull();

        @NotNull Feature.Identity<BlockBase> witherSkeletonWallSkull();

        @NotNull Feature.Identity<BlockBase> yellowBanner();

        @NotNull Feature.Identity<BlockBase> yellowBed();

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

        @NotNull Feature.Identity<ItemBase> acaciaSlab();

        @NotNull Feature.Identity<ItemBase> acaciaStairs();

        @NotNull Feature.Identity<ItemBase> acaciaTrapdoor();

        @NotNull Feature.Identity<ItemBase> acaciaWood();

        @NotNull Feature.Identity<ItemBase> activatorRail();

        @NotNull Feature.Identity<ItemBase> allium();

        @NotNull Feature.Identity<ItemBase> andesite();

        @NotNull Feature.Identity<ItemBase> anvil();

        @NotNull Feature.Identity<ItemBase> apple();

        @NotNull Feature.Identity<ItemBase> armorStand();

        @NotNull Feature.Identity<ItemBase> arrow();

        @NotNull Feature.Identity<ItemBase> azureBluet();

        @NotNull Feature.Identity<ItemBase> bakedPotato();

        @NotNull Feature.Identity<ItemBase> barrier();

        @NotNull Feature.Identity<ItemBase> batSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beacon();

        @NotNull Feature.Identity<ItemBase> bedrock();

        @NotNull Feature.Identity<ItemBase> beef();

        @NotNull Feature.Identity<ItemBase> beetroot();

        @NotNull Feature.Identity<ItemBase> beetrootSeeds();

        @NotNull Feature.Identity<ItemBase> beetrootSoup();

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

        @NotNull Feature.Identity<ItemBase> birchSlab();

        @NotNull Feature.Identity<ItemBase> birchStairs();

        @NotNull Feature.Identity<ItemBase> birchTrapdoor();

        @NotNull Feature.Identity<ItemBase> birchWood();

        @NotNull Feature.Identity<ItemBase> blackBanner();

        @NotNull Feature.Identity<ItemBase> blackBed();

        @NotNull Feature.Identity<ItemBase> blackCarpet();

        @NotNull Feature.Identity<ItemBase> blackConcrete();

        @NotNull Feature.Identity<ItemBase> blackConcretePowder();

        @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blackShulkerBox();

        @NotNull Feature.Identity<ItemBase> blackStainedGlass();

        @NotNull Feature.Identity<ItemBase> blackStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blackTerracotta();

        @NotNull Feature.Identity<ItemBase> blackWool();

        @NotNull Feature.Identity<ItemBase> blazePowder();

        @NotNull Feature.Identity<ItemBase> blazeRod();

        @NotNull Feature.Identity<ItemBase> blazeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> blueBanner();

        @NotNull Feature.Identity<ItemBase> blueBed();

        @NotNull Feature.Identity<ItemBase> blueCarpet();

        @NotNull Feature.Identity<ItemBase> blueConcrete();

        @NotNull Feature.Identity<ItemBase> blueConcretePowder();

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

        @NotNull Feature.Identity<ItemBase> brainCoralWallFan();

        @NotNull Feature.Identity<ItemBase> bread();

        @NotNull Feature.Identity<ItemBase> brewingStand();

        @NotNull Feature.Identity<ItemBase> brick();

        @NotNull Feature.Identity<ItemBase> brickSlab();

        @NotNull Feature.Identity<ItemBase> brickStairs();

        @NotNull Feature.Identity<ItemBase> bricks();

        @NotNull Feature.Identity<ItemBase> brownBanner();

        @NotNull Feature.Identity<ItemBase> brownBed();

        @NotNull Feature.Identity<ItemBase> brownCarpet();

        @NotNull Feature.Identity<ItemBase> brownConcrete();

        @NotNull Feature.Identity<ItemBase> brownConcretePowder();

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

        @NotNull Feature.Identity<ItemBase> bubbleCoralWallFan();

        @NotNull Feature.Identity<ItemBase> bucket();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cactusGreen();

        @NotNull Feature.Identity<ItemBase> cake();

        @NotNull Feature.Identity<ItemBase> carrot();

        @NotNull Feature.Identity<ItemBase> carrotOnAStick();

        @NotNull Feature.Identity<ItemBase> carvedPumpkin();

        @NotNull Feature.Identity<ItemBase> cauldron();

        @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> conduit();

        @NotNull Feature.Identity<ItemBase> cookedBeef();

        @NotNull Feature.Identity<ItemBase> cookedChicken();

        @NotNull Feature.Identity<ItemBase> cookedCod();

        @NotNull Feature.Identity<ItemBase> cookedMutton();

        @NotNull Feature.Identity<ItemBase> cookedPorkchop();

        @NotNull Feature.Identity<ItemBase> cookedRabbit();

        @NotNull Feature.Identity<ItemBase> cookedSalmon();

        @NotNull Feature.Identity<ItemBase> cookie();

        @NotNull Feature.Identity<ItemBase> cowSpawnEgg();

        @NotNull Feature.Identity<ItemBase> crackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> craftingTable();

        @NotNull Feature.Identity<ItemBase> creeperHead();

        @NotNull Feature.Identity<ItemBase> creeperSpawnEgg();

        @NotNull Feature.Identity<ItemBase> cutRedSandstone();

        @NotNull Feature.Identity<ItemBase> cutSandstone();

        @NotNull Feature.Identity<ItemBase> cyanBanner();

        @NotNull Feature.Identity<ItemBase> cyanBed();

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

        @NotNull Feature.Identity<ItemBase> dandelionYellow();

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

        @NotNull Feature.Identity<ItemBase> darkOakSlab();

        @NotNull Feature.Identity<ItemBase> darkOakStairs();

        @NotNull Feature.Identity<ItemBase> darkOakTrapdoor();

        @NotNull Feature.Identity<ItemBase> darkOakWood();

        @NotNull Feature.Identity<ItemBase> darkPrismarine();

        @NotNull Feature.Identity<ItemBase> darkPrismarineSlab();

        @NotNull Feature.Identity<ItemBase> darkPrismarineStairs();

        @NotNull Feature.Identity<ItemBase> daylightDetector();

        @NotNull Feature.Identity<ItemBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadBrainCoralFan();

        @NotNull Feature.Identity<ItemBase> deadBrainCoralWallFan();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoralWallFan();

        @NotNull Feature.Identity<ItemBase> deadBush();

        @NotNull Feature.Identity<ItemBase> deadFireCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadFireCoralFan();

        @NotNull Feature.Identity<ItemBase> deadFireCoralWallFan();

        @NotNull Feature.Identity<ItemBase> deadHornCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadHornCoralFan();

        @NotNull Feature.Identity<ItemBase> deadHornCoralWallFan();

        @NotNull Feature.Identity<ItemBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<ItemBase> deadTubeCoralFan();

        @NotNull Feature.Identity<ItemBase> deadTubeCoralWallFan();

        @NotNull Feature.Identity<ItemBase> debugStick();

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

        @NotNull Feature.Identity<ItemBase> dirt();

        @NotNull Feature.Identity<ItemBase> dispenser();

        @NotNull Feature.Identity<ItemBase> dolphinSpawnEgg();

        @NotNull Feature.Identity<ItemBase> donkeySpawnEgg();

        @NotNull Feature.Identity<ItemBase> dragonBreath();

        @NotNull Feature.Identity<ItemBase> dragonEgg();

        @NotNull Feature.Identity<ItemBase> dragonHead();

        @NotNull Feature.Identity<ItemBase> driedKelp();

        @NotNull Feature.Identity<ItemBase> driedKelpBlock();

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

        @NotNull Feature.Identity<ItemBase> endStoneBricks();

        @NotNull Feature.Identity<ItemBase> enderChest();

        @NotNull Feature.Identity<ItemBase> enderEye();

        @NotNull Feature.Identity<ItemBase> enderPearl();

        @NotNull Feature.Identity<ItemBase> endermanSpawnEgg();

        @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> evokerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> experienceBottle();

        @NotNull Feature.Identity<ItemBase> farmland();

        @NotNull Feature.Identity<ItemBase> feather();

        @NotNull Feature.Identity<ItemBase> fermentedSpiderEye();

        @NotNull Feature.Identity<ItemBase> fern();

        @NotNull Feature.Identity<ItemBase> filledMap();

        @NotNull Feature.Identity<ItemBase> fireCharge();

        @NotNull Feature.Identity<ItemBase> fireCoral();

        @NotNull Feature.Identity<ItemBase> fireCoralBlock();

        @NotNull Feature.Identity<ItemBase> fireCoralFan();

        @NotNull Feature.Identity<ItemBase> fireCoralWallFan();

        @NotNull Feature.Identity<ItemBase> fireworkRocket();

        @NotNull Feature.Identity<ItemBase> fireworkStar();

        @NotNull Feature.Identity<ItemBase> fishingRod();

        @NotNull Feature.Identity<ItemBase> flint();

        @NotNull Feature.Identity<ItemBase> flintAndSteel();

        @NotNull Feature.Identity<ItemBase> flowerPot();

        @NotNull Feature.Identity<ItemBase> furnace();

        @NotNull Feature.Identity<ItemBase> furnaceMinecart();

        @NotNull Feature.Identity<ItemBase> ghastSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ghastTear();

        @NotNull Feature.Identity<ItemBase> glass();

        @NotNull Feature.Identity<ItemBase> glassBottle();

        @NotNull Feature.Identity<ItemBase> glassPane();

        @NotNull Feature.Identity<ItemBase> glisteringMelonSlice();

        @NotNull Feature.Identity<ItemBase> glowstone();

        @NotNull Feature.Identity<ItemBase> glowstoneDust();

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

        @NotNull Feature.Identity<ItemBase> grass();

        @NotNull Feature.Identity<ItemBase> grassBlock();

        @NotNull Feature.Identity<ItemBase> grassPath();

        @NotNull Feature.Identity<ItemBase> gravel();

        @NotNull Feature.Identity<ItemBase> grayBanner();

        @NotNull Feature.Identity<ItemBase> grayBed();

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

        @NotNull Feature.Identity<ItemBase> greenCarpet();

        @NotNull Feature.Identity<ItemBase> greenConcrete();

        @NotNull Feature.Identity<ItemBase> greenConcretePowder();

        @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> greenShulkerBox();

        @NotNull Feature.Identity<ItemBase> greenStainedGlass();

        @NotNull Feature.Identity<ItemBase> greenStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> greenTerracotta();

        @NotNull Feature.Identity<ItemBase> greenWool();

        @NotNull Feature.Identity<ItemBase> guardianSpawnEgg();

        @NotNull Feature.Identity<ItemBase> gunpowder();

        @NotNull Feature.Identity<ItemBase> hayBlock();

        @NotNull Feature.Identity<ItemBase> heartOfTheSea();

        @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> hopper();

        @NotNull Feature.Identity<ItemBase> hopperMinecart();

        @NotNull Feature.Identity<ItemBase> hornCoral();

        @NotNull Feature.Identity<ItemBase> hornCoralBlock();

        @NotNull Feature.Identity<ItemBase> hornCoralFan();

        @NotNull Feature.Identity<ItemBase> hornCoralWallFan();

        @NotNull Feature.Identity<ItemBase> horseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> huskSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ice();

        @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedCobblestone();

        @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks();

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

        @NotNull Feature.Identity<ItemBase> jungleSlab();

        @NotNull Feature.Identity<ItemBase> jungleStairs();

        @NotNull Feature.Identity<ItemBase> jungleTrapdoor();

        @NotNull Feature.Identity<ItemBase> jungleWood();

        @NotNull Feature.Identity<ItemBase> kelp();

        @NotNull Feature.Identity<ItemBase> knowledgeBook();

        @NotNull Feature.Identity<ItemBase> ladder();

        @NotNull Feature.Identity<ItemBase> lapisBlock();

        @NotNull Feature.Identity<ItemBase> lapisLazuli();

        @NotNull Feature.Identity<ItemBase> lapisOre();

        @NotNull Feature.Identity<ItemBase> largeFern();

        @NotNull Feature.Identity<ItemBase> lavaBucket();

        @NotNull Feature.Identity<ItemBase> lead();

        @NotNull Feature.Identity<ItemBase> leather();

        @NotNull Feature.Identity<ItemBase> leatherBoots();

        @NotNull Feature.Identity<ItemBase> leatherChestplate();

        @NotNull Feature.Identity<ItemBase> leatherHelmet();

        @NotNull Feature.Identity<ItemBase> leatherLeggings();

        @NotNull Feature.Identity<ItemBase> lever();

        @NotNull Feature.Identity<ItemBase> lightBlueBanner();

        @NotNull Feature.Identity<ItemBase> lightBlueBed();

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

        @NotNull Feature.Identity<ItemBase> lilac();

        @NotNull Feature.Identity<ItemBase> lilyPad();

        @NotNull Feature.Identity<ItemBase> limeBanner();

        @NotNull Feature.Identity<ItemBase> limeBed();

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

        @NotNull Feature.Identity<ItemBase> magentaBanner();

        @NotNull Feature.Identity<ItemBase> magentaBed();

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

        @NotNull Feature.Identity<ItemBase> melon();

        @NotNull Feature.Identity<ItemBase> melonSeeds();

        @NotNull Feature.Identity<ItemBase> melonSlice();

        @NotNull Feature.Identity<ItemBase> milkBucket();

        @NotNull Feature.Identity<ItemBase> minecart();

        @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mossyCobblestone();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall();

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

        @NotNull Feature.Identity<ItemBase> netherBricks();

        @NotNull Feature.Identity<ItemBase> netherQuartzOre();

        @NotNull Feature.Identity<ItemBase> netherStar();

        @NotNull Feature.Identity<ItemBase> netherWart();

        @NotNull Feature.Identity<ItemBase> netherWartBlock();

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

        @NotNull Feature.Identity<ItemBase> oakSlab();

        @NotNull Feature.Identity<ItemBase> oakStairs();

        @NotNull Feature.Identity<ItemBase> oakTrapdoor();

        @NotNull Feature.Identity<ItemBase> oakWood();

        @NotNull Feature.Identity<ItemBase> observer();

        @NotNull Feature.Identity<ItemBase> obsidian();

        @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> orangeBanner();

        @NotNull Feature.Identity<ItemBase> orangeBed();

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

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> paper();

        @NotNull Feature.Identity<ItemBase> parrotSpawnEgg();

        @NotNull Feature.Identity<ItemBase> peony();

        @NotNull Feature.Identity<ItemBase> petrifiedOakSlab();

        @NotNull Feature.Identity<ItemBase> phantomMembrane();

        @NotNull Feature.Identity<ItemBase> phantomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pigSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pinkBanner();

        @NotNull Feature.Identity<ItemBase> pinkBed();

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

        @NotNull Feature.Identity<ItemBase> poisonousPotato();

        @NotNull Feature.Identity<ItemBase> polarBearSpawnEgg();

        @NotNull Feature.Identity<ItemBase> polishedAndesite();

        @NotNull Feature.Identity<ItemBase> polishedDiorite();

        @NotNull Feature.Identity<ItemBase> polishedGranite();

        @NotNull Feature.Identity<ItemBase> poppedChorusFruit();

        @NotNull Feature.Identity<ItemBase> poppy();

        @NotNull Feature.Identity<ItemBase> porkchop();

        @NotNull Feature.Identity<ItemBase> potato();

        @NotNull Feature.Identity<ItemBase> potion();

        @NotNull Feature.Identity<ItemBase> poweredRail();

        @NotNull Feature.Identity<ItemBase> prismarine();

        @NotNull Feature.Identity<ItemBase> prismarineBrickSlab();

        @NotNull Feature.Identity<ItemBase> prismarineBrickStairs();

        @NotNull Feature.Identity<ItemBase> prismarineBricks();

        @NotNull Feature.Identity<ItemBase> prismarineCrystals();

        @NotNull Feature.Identity<ItemBase> prismarineShard();

        @NotNull Feature.Identity<ItemBase> prismarineSlab();

        @NotNull Feature.Identity<ItemBase> prismarineStairs();

        @NotNull Feature.Identity<ItemBase> pufferfish();

        @NotNull Feature.Identity<ItemBase> pufferfishBucket();

        @NotNull Feature.Identity<ItemBase> pufferfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pumpkin();

        @NotNull Feature.Identity<ItemBase> pumpkinPie();

        @NotNull Feature.Identity<ItemBase> pumpkinSeeds();

        @NotNull Feature.Identity<ItemBase> purpleBanner();

        @NotNull Feature.Identity<ItemBase> purpleBed();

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

        @NotNull Feature.Identity<ItemBase> quartzPillar();

        @NotNull Feature.Identity<ItemBase> quartzSlab();

        @NotNull Feature.Identity<ItemBase> quartzStairs();

        @NotNull Feature.Identity<ItemBase> rabbit();

        @NotNull Feature.Identity<ItemBase> rabbitFoot();

        @NotNull Feature.Identity<ItemBase> rabbitHide();

        @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg();

        @NotNull Feature.Identity<ItemBase> rabbitStew();

        @NotNull Feature.Identity<ItemBase> rail();

        @NotNull Feature.Identity<ItemBase> redBanner();

        @NotNull Feature.Identity<ItemBase> redBed();

        @NotNull Feature.Identity<ItemBase> redCarpet();

        @NotNull Feature.Identity<ItemBase> redConcrete();

        @NotNull Feature.Identity<ItemBase> redConcretePowder();

        @NotNull Feature.Identity<ItemBase> redGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> redMushroom();

        @NotNull Feature.Identity<ItemBase> redMushroomBlock();

        @NotNull Feature.Identity<ItemBase> redNetherBricks();

        @NotNull Feature.Identity<ItemBase> redSand();

        @NotNull Feature.Identity<ItemBase> redSandstone();

        @NotNull Feature.Identity<ItemBase> redSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> redSandstoneStairs();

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

        @NotNull Feature.Identity<ItemBase> roseBush();

        @NotNull Feature.Identity<ItemBase> roseRed();

        @NotNull Feature.Identity<ItemBase> rottenFlesh();

        @NotNull Feature.Identity<ItemBase> saddle();

        @NotNull Feature.Identity<ItemBase> salmon();

        @NotNull Feature.Identity<ItemBase> salmonBucket();

        @NotNull Feature.Identity<ItemBase> salmonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sand();

        @NotNull Feature.Identity<ItemBase> sandstone();

        @NotNull Feature.Identity<ItemBase> sandstoneSlab();

        @NotNull Feature.Identity<ItemBase> sandstoneStairs();

        @NotNull Feature.Identity<ItemBase> scute();

        @NotNull Feature.Identity<ItemBase> seaLantern();

        @NotNull Feature.Identity<ItemBase> seaPickle();

        @NotNull Feature.Identity<ItemBase> seagrass();

        @NotNull Feature.Identity<ItemBase> shears();

        @NotNull Feature.Identity<ItemBase> sheepSpawnEgg();

        @NotNull Feature.Identity<ItemBase> shield();

        @NotNull Feature.Identity<ItemBase> shulkerBox();

        @NotNull Feature.Identity<ItemBase> shulkerShell();

        @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sign();

        @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonSkull();

        @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> slimeBall();

        @NotNull Feature.Identity<ItemBase> slimeBlock();

        @NotNull Feature.Identity<ItemBase> slimeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> smoothQuartz();

        @NotNull Feature.Identity<ItemBase> smoothRedSandstone();

        @NotNull Feature.Identity<ItemBase> smoothSandstone();

        @NotNull Feature.Identity<ItemBase> smoothStone();

        @NotNull Feature.Identity<ItemBase> snow();

        @NotNull Feature.Identity<ItemBase> snowBlock();

        @NotNull Feature.Identity<ItemBase> snowball();

        @NotNull Feature.Identity<ItemBase> soulSand();

        @NotNull Feature.Identity<ItemBase> spawner();

        @NotNull Feature.Identity<ItemBase> spectralArrow();

        @NotNull Feature.Identity<ItemBase> spiderEye();

        @NotNull Feature.Identity<ItemBase> spiderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> splashPotion();

        @NotNull Feature.Identity<ItemBase> sponge();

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

        @NotNull Feature.Identity<ItemBase> spruceSlab();

        @NotNull Feature.Identity<ItemBase> spruceStairs();

        @NotNull Feature.Identity<ItemBase> spruceTrapdoor();

        @NotNull Feature.Identity<ItemBase> spruceWood();

        @NotNull Feature.Identity<ItemBase> squidSpawnEgg();

        @NotNull Feature.Identity<ItemBase> stick();

        @NotNull Feature.Identity<ItemBase> stickyPiston();

        @NotNull Feature.Identity<ItemBase> stone();

        @NotNull Feature.Identity<ItemBase> stoneAxe();

        @NotNull Feature.Identity<ItemBase> stoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> stoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> stoneBricks();

        @NotNull Feature.Identity<ItemBase> stoneButton();

        @NotNull Feature.Identity<ItemBase> stoneHoe();

        @NotNull Feature.Identity<ItemBase> stonePickaxe();

        @NotNull Feature.Identity<ItemBase> stonePressurePlate();

        @NotNull Feature.Identity<ItemBase> stoneShovel();

        @NotNull Feature.Identity<ItemBase> stoneSlab();

        @NotNull Feature.Identity<ItemBase> stoneSword();

        @NotNull Feature.Identity<ItemBase> straySpawnEgg();

        @NotNull Feature.Identity<ItemBase> string();

        @NotNull Feature.Identity<ItemBase> strippedAcaciaLog();

        @NotNull Feature.Identity<ItemBase> strippedAcaciaWood();

        @NotNull Feature.Identity<ItemBase> strippedBirchLog();

        @NotNull Feature.Identity<ItemBase> strippedBirchWood();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakLog();

        @NotNull Feature.Identity<ItemBase> strippedDarkOakWood();

        @NotNull Feature.Identity<ItemBase> strippedJungleLog();

        @NotNull Feature.Identity<ItemBase> strippedJungleWood();

        @NotNull Feature.Identity<ItemBase> strippedOakLog();

        @NotNull Feature.Identity<ItemBase> strippedOakWood();

        @NotNull Feature.Identity<ItemBase> strippedSpruceLog();

        @NotNull Feature.Identity<ItemBase> strippedSpruceWood();

        @NotNull Feature.Identity<ItemBase> structureBlock();

        @NotNull Feature.Identity<ItemBase> structureVoid();

        @NotNull Feature.Identity<ItemBase> sugar();

        @NotNull Feature.Identity<ItemBase> sugarCane();

        @NotNull Feature.Identity<ItemBase> sunflower();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> tippedArrow();

        @NotNull Feature.Identity<ItemBase> tnt();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> torch();

        @NotNull Feature.Identity<ItemBase> totemOfUndying();

        @NotNull Feature.Identity<ItemBase> trappedChest();

        @NotNull Feature.Identity<ItemBase> trident();

        @NotNull Feature.Identity<ItemBase> tripwireHook();

        @NotNull Feature.Identity<ItemBase> tropicalFish();

        @NotNull Feature.Identity<ItemBase> tropicalFishBucket();

        @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> tubeCoral();

        @NotNull Feature.Identity<ItemBase> tubeCoralBlock();

        @NotNull Feature.Identity<ItemBase> tubeCoralFan();

        @NotNull Feature.Identity<ItemBase> tubeCoralWallFan();

        @NotNull Feature.Identity<ItemBase> turtleEgg();

        @NotNull Feature.Identity<ItemBase> turtleHelmet();

        @NotNull Feature.Identity<ItemBase> turtleSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vexSpawnEgg();

        @NotNull Feature.Identity<ItemBase> villagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg();

        @NotNull Feature.Identity<ItemBase> vine();

        @NotNull Feature.Identity<ItemBase> waterBucket();

        @NotNull Feature.Identity<ItemBase> wetSponge();

        @NotNull Feature.Identity<ItemBase> wheat();

        @NotNull Feature.Identity<ItemBase> wheatSeeds();

        @NotNull Feature.Identity<ItemBase> whiteBanner();

        @NotNull Feature.Identity<ItemBase> whiteBed();

        @NotNull Feature.Identity<ItemBase> whiteCarpet();

        @NotNull Feature.Identity<ItemBase> whiteConcrete();

        @NotNull Feature.Identity<ItemBase> whiteConcretePowder();

        @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteShulkerBox();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlass();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> whiteTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteTulip();

        @NotNull Feature.Identity<ItemBase> whiteWool();

        @NotNull Feature.Identity<ItemBase> witchSpawnEgg();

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

        @NotNull Feature.Identity<ItemBase> yellowCarpet();

        @NotNull Feature.Identity<ItemBase> yellowConcrete();

        @NotNull Feature.Identity<ItemBase> yellowConcretePowder();

        @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowShulkerBox();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlass();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> yellowTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowWool();

        @NotNull Feature.Identity<ItemBase> zombieHead();

        @NotNull Feature.Identity<ItemBase> zombieHorseSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombiePigmanSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieVillagerSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Fluids extends Minecraft100Platform.Fluids {

        @NotNull Feature.Identity<FluidBase> empty();

    }

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> areaEffectCloud();

        @NotNull Feature.Identity<EntityBase> areaEffectCloud_2();

        @NotNull Feature.Identity<EntityBase> armorStand();

        @NotNull Feature.Identity<EntityBase> armorstand();

        @NotNull Feature.Identity<EntityBase> arrow();

        @NotNull Feature.Identity<EntityBase> bat();

        @NotNull Feature.Identity<EntityBase> blaze();

        @NotNull Feature.Identity<EntityBase> boat();

        @NotNull Feature.Identity<EntityBase> caveSpider();

        @NotNull Feature.Identity<EntityBase> chestMinecart();

        @NotNull Feature.Identity<EntityBase> chicken();

        @NotNull Feature.Identity<EntityBase> cod();

        @NotNull Feature.Identity<EntityBase> commandblockMinecart();

        @NotNull Feature.Identity<EntityBase> cow();

        @NotNull Feature.Identity<EntityBase> creeper();

        @NotNull Feature.Identity<EntityBase> dolphin();

        @NotNull Feature.Identity<EntityBase> donkey();

        @NotNull Feature.Identity<EntityBase> dragonFireball();

        @NotNull Feature.Identity<EntityBase> drowned();

        @NotNull Feature.Identity<EntityBase> egg();

        @NotNull Feature.Identity<EntityBase> elderGuardian();

        @NotNull Feature.Identity<EntityBase> endCrystal();

        @NotNull Feature.Identity<EntityBase> enderDragon();

        @NotNull Feature.Identity<EntityBase> enderPearl();

        @NotNull Feature.Identity<EntityBase> endercrystal();

        @NotNull Feature.Identity<EntityBase> enderman();

        @NotNull Feature.Identity<EntityBase> endermite();

        @NotNull Feature.Identity<EntityBase> evocationFangs();

        @NotNull Feature.Identity<EntityBase> evoker();

        @NotNull Feature.Identity<EntityBase> evokerFangs();

        @NotNull Feature.Identity<EntityBase> experienceBottle();

        @NotNull Feature.Identity<EntityBase> experienceOrb();

        @NotNull Feature.Identity<EntityBase> eyeOfEnder();

        @NotNull Feature.Identity<EntityBase> fallingBlock();

        @NotNull Feature.Identity<EntityBase> fireball();

        @NotNull Feature.Identity<EntityBase> fireworkRocket();

        @NotNull Feature.Identity<EntityBase> fireworksRocket();

        @NotNull Feature.Identity<EntityBase> fishingBobber();

        @NotNull Feature.Identity<EntityBase> furnaceMinecart();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> guardian();

        @NotNull Feature.Identity<EntityBase> hopperMinecart();

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> husk();

        @NotNull Feature.Identity<EntityBase> illusioner();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> itemStack();

        @NotNull Feature.Identity<EntityBase> leashKnot();

        @NotNull Feature.Identity<EntityBase> lightningBolt();

        @NotNull Feature.Identity<EntityBase> llama();

        @NotNull Feature.Identity<EntityBase> llamaSpit();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> mule();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> painting();

        @NotNull Feature.Identity<EntityBase> parrot();

        @NotNull Feature.Identity<EntityBase> phantom();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> player();

        @NotNull Feature.Identity<EntityBase> polarBear();

        @NotNull Feature.Identity<EntityBase> potion();

        @NotNull Feature.Identity<EntityBase> pufferfish();

        @NotNull Feature.Identity<EntityBase> rabbit();

        @NotNull Feature.Identity<EntityBase> salmon();

        @NotNull Feature.Identity<EntityBase> sheep();

        @NotNull Feature.Identity<EntityBase> shulker();

        @NotNull Feature.Identity<EntityBase> shulkerBullet();

        @NotNull Feature.Identity<EntityBase> silverfish();

        @NotNull Feature.Identity<EntityBase> skeleton();

        @NotNull Feature.Identity<EntityBase> skeletonHorse();

        @NotNull Feature.Identity<EntityBase> slime();

        @NotNull Feature.Identity<EntityBase> smallFireball();

        @NotNull Feature.Identity<EntityBase> snowGolem();

        @NotNull Feature.Identity<EntityBase> snowball();

        @NotNull Feature.Identity<EntityBase> spawnerMinecart();

        @NotNull Feature.Identity<EntityBase> spectralArrow();

        @NotNull Feature.Identity<EntityBase> spider();

        @NotNull Feature.Identity<EntityBase> squid();

        @NotNull Feature.Identity<EntityBase> stray();

        @NotNull Feature.Identity<EntityBase> thrownEnderpearl();

        @NotNull Feature.Identity<EntityBase> thrownExpBottle();

        @NotNull Feature.Identity<EntityBase> thrownPotion();

        @NotNull Feature.Identity<EntityBase> tippedArrow();

        @NotNull Feature.Identity<EntityBase> tnt();

        @NotNull Feature.Identity<EntityBase> tntMinecart();

        @NotNull Feature.Identity<EntityBase> trident();

        @NotNull Feature.Identity<EntityBase> tropicalFish();

        @NotNull Feature.Identity<EntityBase> turtle();

        @NotNull Feature.Identity<EntityBase> vex();

        @NotNull Feature.Identity<EntityBase> villager();

        @NotNull Feature.Identity<EntityBase> vindicator();

        @NotNull Feature.Identity<EntityBase> witch();

        @NotNull Feature.Identity<EntityBase> wither();

        @NotNull Feature.Identity<EntityBase> witherSkeleton();

        @NotNull Feature.Identity<EntityBase> witherSkull();

        @NotNull Feature.Identity<EntityBase> wolf();

        @NotNull Feature.Identity<EntityBase> zombie();

        @NotNull Feature.Identity<EntityBase> zombieHorse();

        @NotNull Feature.Identity<EntityBase> zombiePigman();

        @NotNull Feature.Identity<EntityBase> zombieVillager();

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

        @NotNull Feature.Identity<SoundBase> blockBeaconActivate();

        @NotNull Feature.Identity<SoundBase> blockBeaconAmbient();

        @NotNull Feature.Identity<SoundBase> blockBeaconDeactivate();

        @NotNull Feature.Identity<SoundBase> blockBeaconPowerSelect();

        @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient();

        @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside();

        @NotNull Feature.Identity<SoundBase> blockChestClose();

        @NotNull Feature.Identity<SoundBase> blockChestLocked();

        @NotNull Feature.Identity<SoundBase> blockChestOpen();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> blockComparatorClick();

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

        @NotNull Feature.Identity<SoundBase> blockIronDoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockLadderBreak();

        @NotNull Feature.Identity<SoundBase> blockLadderFall();

        @NotNull Feature.Identity<SoundBase> blockLadderHit();

        @NotNull Feature.Identity<SoundBase> blockLadderPlace();

        @NotNull Feature.Identity<SoundBase> blockLadderStep();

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

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBass();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBell();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockChime();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHat();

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

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep();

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

        @NotNull Feature.Identity<SoundBase> entityBlazeAmbient();

        @NotNull Feature.Identity<SoundBase> entityBlazeBurn();

        @NotNull Feature.Identity<SoundBase> entityBlazeDeath();

        @NotNull Feature.Identity<SoundBase> entityBlazeHurt();

        @NotNull Feature.Identity<SoundBase> entityBlazeShoot();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand();

        @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater();

        @NotNull Feature.Identity<SoundBase> entityCatAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatDeath();

        @NotNull Feature.Identity<SoundBase> entityCatHiss();

        @NotNull Feature.Identity<SoundBase> entityCatHurt();

        @NotNull Feature.Identity<SoundBase> entityCatPurr();

        @NotNull Feature.Identity<SoundBase> entityCatPurreow();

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

        @NotNull Feature.Identity<SoundBase> entityIronGolemDeath();

        @NotNull Feature.Identity<SoundBase> entityIronGolemHurt();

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

        @NotNull Feature.Identity<SoundBase> entityMooshroomShear();

        @NotNull Feature.Identity<SoundBase> entityMuleAmbient();

        @NotNull Feature.Identity<SoundBase> entityMuleChest();

        @NotNull Feature.Identity<SoundBase> entityMuleDeath();

        @NotNull Feature.Identity<SoundBase> entityMuleHurt();

        @NotNull Feature.Identity<SoundBase> entityPaintingBreak();

        @NotNull Feature.Identity<SoundBase> entityPaintingPlace();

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

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderman();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePolarBear();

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

        @NotNull Feature.Identity<SoundBase> entityParrotImitateWolf();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombie();

        @NotNull Feature.Identity<SoundBase> entityParrotImitateZombiePigman();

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

        @NotNull Feature.Identity<SoundBase> entityVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityVillagerNo();

        @NotNull Feature.Identity<SoundBase> entityVillagerTrade();

        @NotNull Feature.Identity<SoundBase> entityVillagerYes();

        @NotNull Feature.Identity<SoundBase> entityVindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> entityVindicatorDeath();

        @NotNull Feature.Identity<SoundBase> entityVindicatorHurt();

        @NotNull Feature.Identity<SoundBase> entityWitchAmbient();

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

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> itemAxeStrip();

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

        @NotNull Feature.Identity<SoundBase> itemElytraFlying();

        @NotNull Feature.Identity<SoundBase> itemFirechargeUse();

        @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse();

        @NotNull Feature.Identity<SoundBase> itemHoeTill();

        @NotNull Feature.Identity<SoundBase> itemShieldBlock();

        @NotNull Feature.Identity<SoundBase> itemShieldBreak();

        @NotNull Feature.Identity<SoundBase> itemShovelFlatten();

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

        @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete();

        @NotNull Feature.Identity<SoundBase> uiToastIn();

        @NotNull Feature.Identity<SoundBase> uiToastOut();

        @NotNull Feature.Identity<SoundBase> weatherRain();

        @NotNull Feature.Identity<SoundBase> weatherRainAbove();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1110Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> ambientEntityEffect();

        @NotNull Feature.Identity<ParticleBase> barrier();

        @NotNull Feature.Identity<ParticleBase> bubbleColumnUp();

        @NotNull Feature.Identity<ParticleBase> bubblePop();

        @NotNull Feature.Identity<ParticleBase> currentDown();

        @NotNull Feature.Identity<ParticleBase> dolphin();

        @NotNull Feature.Identity<ParticleBase> nautilus();

        @NotNull Feature.Identity<ParticleBase> squidInk();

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

        @NotNull Feature.Identity<LootBase> blocksAcaciaSlab();

        @NotNull Feature.Identity<LootBase> blocksAcaciaStairs();

        @NotNull Feature.Identity<LootBase> blocksAcaciaTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksActivatorRail();

        @NotNull Feature.Identity<LootBase> blocksAir();

        @NotNull Feature.Identity<LootBase> blocksAllium();

        @NotNull Feature.Identity<LootBase> blocksAndesite();

        @NotNull Feature.Identity<LootBase> blocksAnvil();

        @NotNull Feature.Identity<LootBase> blocksAttachedMelonStem();

        @NotNull Feature.Identity<LootBase> blocksAttachedPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksBarrier();

        @NotNull Feature.Identity<LootBase> blocksBeacon();

        @NotNull Feature.Identity<LootBase> blocksBedrock();

        @NotNull Feature.Identity<LootBase> blocksBeetroots();

        @NotNull Feature.Identity<LootBase> blocksBirchButton();

        @NotNull Feature.Identity<LootBase> blocksBirchDoor();

        @NotNull Feature.Identity<LootBase> blocksBirchFence();

        @NotNull Feature.Identity<LootBase> blocksBirchFenceGate();

        @NotNull Feature.Identity<LootBase> blocksBirchLeaves();

        @NotNull Feature.Identity<LootBase> blocksBirchLog();

        @NotNull Feature.Identity<LootBase> blocksBirchPlanks();

        @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksBirchSlab();

        @NotNull Feature.Identity<LootBase> blocksBirchStairs();

        @NotNull Feature.Identity<LootBase> blocksBirchTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksBirchWood();

        @NotNull Feature.Identity<LootBase> blocksBlackBanner();

        @NotNull Feature.Identity<LootBase> blocksBlackBed();

        @NotNull Feature.Identity<LootBase> blocksBlackCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlackConcrete();

        @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlackShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlackTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlackWallBanner();

        @NotNull Feature.Identity<LootBase> blocksBlackWool();

        @NotNull Feature.Identity<LootBase> blocksBlueBanner();

        @NotNull Feature.Identity<LootBase> blocksBlueBed();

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

        @NotNull Feature.Identity<LootBase> blocksBlueWallBanner();

        @NotNull Feature.Identity<LootBase> blocksBlueWool();

        @NotNull Feature.Identity<LootBase> blocksBoneBlock();

        @NotNull Feature.Identity<LootBase> blocksBookshelf();

        @NotNull Feature.Identity<LootBase> blocksBrainCoral();

        @NotNull Feature.Identity<LootBase> blocksBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksBrainCoralFan();

        @NotNull Feature.Identity<LootBase> blocksBrainCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksBrewingStand();

        @NotNull Feature.Identity<LootBase> blocksBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksBricks();

        @NotNull Feature.Identity<LootBase> blocksBrownBanner();

        @NotNull Feature.Identity<LootBase> blocksBrownBed();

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

        @NotNull Feature.Identity<LootBase> blocksBrownWallBanner();

        @NotNull Feature.Identity<LootBase> blocksBrownWool();

        @NotNull Feature.Identity<LootBase> blocksBubbleColumn();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoral();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> blocksBubbleCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksCactus();

        @NotNull Feature.Identity<LootBase> blocksCake();

        @NotNull Feature.Identity<LootBase> blocksCarrots();

        @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin();

        @NotNull Feature.Identity<LootBase> blocksCauldron();

        @NotNull Feature.Identity<LootBase> blocksCaveAir();

        @NotNull Feature.Identity<LootBase> blocksChainCommandBlock();

        @NotNull Feature.Identity<LootBase> blocksChest();

        @NotNull Feature.Identity<LootBase> blocksChippedAnvil();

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

        @NotNull Feature.Identity<LootBase> blocksCobblestone();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksCobweb();

        @NotNull Feature.Identity<LootBase> blocksCocoa();

        @NotNull Feature.Identity<LootBase> blocksCommandBlock();

        @NotNull Feature.Identity<LootBase> blocksComparator();

        @NotNull Feature.Identity<LootBase> blocksConduit();

        @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCraftingTable();

        @NotNull Feature.Identity<LootBase> blocksCreeperHead();

        @NotNull Feature.Identity<LootBase> blocksCreeperWallHead();

        @NotNull Feature.Identity<LootBase> blocksCutRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksCutSandstone();

        @NotNull Feature.Identity<LootBase> blocksCyanBanner();

        @NotNull Feature.Identity<LootBase> blocksCyanBed();

        @NotNull Feature.Identity<LootBase> blocksCyanCarpet();

        @NotNull Feature.Identity<LootBase> blocksCyanConcrete();

        @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksCyanTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanWallBanner();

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

        @NotNull Feature.Identity<LootBase> blocksDarkOakSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkOakStairs();

        @NotNull Feature.Identity<LootBase> blocksDarkOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarine();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarineSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarineStairs();

        @NotNull Feature.Identity<LootBase> blocksDaylightDetector();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksDeadBush();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralFan();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksDetectorRail();

        @NotNull Feature.Identity<LootBase> blocksDiamondBlock();

        @NotNull Feature.Identity<LootBase> blocksDiamondOre();

        @NotNull Feature.Identity<LootBase> blocksDiorite();

        @NotNull Feature.Identity<LootBase> blocksDirt();

        @NotNull Feature.Identity<LootBase> blocksDispenser();

        @NotNull Feature.Identity<LootBase> blocksDragonEgg();

        @NotNull Feature.Identity<LootBase> blocksDragonHead();

        @NotNull Feature.Identity<LootBase> blocksDragonWallHead();

        @NotNull Feature.Identity<LootBase> blocksDriedKelpBlock();

        @NotNull Feature.Identity<LootBase> blocksDropper();

        @NotNull Feature.Identity<LootBase> blocksEmeraldBlock();

        @NotNull Feature.Identity<LootBase> blocksEmeraldOre();

        @NotNull Feature.Identity<LootBase> blocksEnchantingTable();

        @NotNull Feature.Identity<LootBase> blocksEndGateway();

        @NotNull Feature.Identity<LootBase> blocksEndPortal();

        @NotNull Feature.Identity<LootBase> blocksEndPortalFrame();

        @NotNull Feature.Identity<LootBase> blocksEndRod();

        @NotNull Feature.Identity<LootBase> blocksEndStone();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksEnderChest();

        @NotNull Feature.Identity<LootBase> blocksFarmland();

        @NotNull Feature.Identity<LootBase> blocksFern();

        @NotNull Feature.Identity<LootBase> blocksFire();

        @NotNull Feature.Identity<LootBase> blocksFireCoral();

        @NotNull Feature.Identity<LootBase> blocksFireCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksFireCoralFan();

        @NotNull Feature.Identity<LootBase> blocksFireCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksFlowerPot();

        @NotNull Feature.Identity<LootBase> blocksFrostedIce();

        @NotNull Feature.Identity<LootBase> blocksFurnace();

        @NotNull Feature.Identity<LootBase> blocksGlass();

        @NotNull Feature.Identity<LootBase> blocksGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGlowstone();

        @NotNull Feature.Identity<LootBase> blocksGoldBlock();

        @NotNull Feature.Identity<LootBase> blocksGoldOre();

        @NotNull Feature.Identity<LootBase> blocksGranite();

        @NotNull Feature.Identity<LootBase> blocksGrass();

        @NotNull Feature.Identity<LootBase> blocksGrassBlock();

        @NotNull Feature.Identity<LootBase> blocksGrassPath();

        @NotNull Feature.Identity<LootBase> blocksGravel();

        @NotNull Feature.Identity<LootBase> blocksGrayBanner();

        @NotNull Feature.Identity<LootBase> blocksGrayBed();

        @NotNull Feature.Identity<LootBase> blocksGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayWallBanner();

        @NotNull Feature.Identity<LootBase> blocksGrayWool();

        @NotNull Feature.Identity<LootBase> blocksGreenBanner();

        @NotNull Feature.Identity<LootBase> blocksGreenBed();

        @NotNull Feature.Identity<LootBase> blocksGreenCarpet();

        @NotNull Feature.Identity<LootBase> blocksGreenConcrete();

        @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGreenTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenWallBanner();

        @NotNull Feature.Identity<LootBase> blocksGreenWool();

        @NotNull Feature.Identity<LootBase> blocksHayBlock();

        @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksHopper();

        @NotNull Feature.Identity<LootBase> blocksHornCoral();

        @NotNull Feature.Identity<LootBase> blocksHornCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksHornCoralFan();

        @NotNull Feature.Identity<LootBase> blocksHornCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksIce();

        @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone();

        @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks();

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

        @NotNull Feature.Identity<LootBase> blocksJungleSlab();

        @NotNull Feature.Identity<LootBase> blocksJungleStairs();

        @NotNull Feature.Identity<LootBase> blocksJungleTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJungleWood();

        @NotNull Feature.Identity<LootBase> blocksKelp();

        @NotNull Feature.Identity<LootBase> blocksKelpPlant();

        @NotNull Feature.Identity<LootBase> blocksLadder();

        @NotNull Feature.Identity<LootBase> blocksLapisBlock();

        @NotNull Feature.Identity<LootBase> blocksLapisOre();

        @NotNull Feature.Identity<LootBase> blocksLargeFern();

        @NotNull Feature.Identity<LootBase> blocksLava();

        @NotNull Feature.Identity<LootBase> blocksLever();

        @NotNull Feature.Identity<LootBase> blocksLightBlueBanner();

        @NotNull Feature.Identity<LootBase> blocksLightBlueBed();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueWallBanner();

        @NotNull Feature.Identity<LootBase> blocksLightBlueWool();

        @NotNull Feature.Identity<LootBase> blocksLightGrayBanner();

        @NotNull Feature.Identity<LootBase> blocksLightGrayBed();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete();

        @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLightGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayWallBanner();

        @NotNull Feature.Identity<LootBase> blocksLightGrayWool();

        @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksLilac();

        @NotNull Feature.Identity<LootBase> blocksLilyPad();

        @NotNull Feature.Identity<LootBase> blocksLimeBanner();

        @NotNull Feature.Identity<LootBase> blocksLimeBed();

        @NotNull Feature.Identity<LootBase> blocksLimeCarpet();

        @NotNull Feature.Identity<LootBase> blocksLimeConcrete();

        @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLimeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeWallBanner();

        @NotNull Feature.Identity<LootBase> blocksLimeWool();

        @NotNull Feature.Identity<LootBase> blocksMagentaBanner();

        @NotNull Feature.Identity<LootBase> blocksMagentaBed();

        @NotNull Feature.Identity<LootBase> blocksMagentaCarpet();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcrete();

        @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaWallBanner();

        @NotNull Feature.Identity<LootBase> blocksMagentaWool();

        @NotNull Feature.Identity<LootBase> blocksMagmaBlock();

        @NotNull Feature.Identity<LootBase> blocksMelon();

        @NotNull Feature.Identity<LootBase> blocksMelonStem();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestone();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksMovingPiston();

        @NotNull Feature.Identity<LootBase> blocksMushroomStem();

        @NotNull Feature.Identity<LootBase> blocksMycelium();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickFence();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksNetherPortal();

        @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre();

        @NotNull Feature.Identity<LootBase> blocksNetherWart();

        @NotNull Feature.Identity<LootBase> blocksNetherWartBlock();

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

        @NotNull Feature.Identity<LootBase> blocksOakSlab();

        @NotNull Feature.Identity<LootBase> blocksOakStairs();

        @NotNull Feature.Identity<LootBase> blocksOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksOakWood();

        @NotNull Feature.Identity<LootBase> blocksObserver();

        @NotNull Feature.Identity<LootBase> blocksObsidian();

        @NotNull Feature.Identity<LootBase> blocksOrangeBanner();

        @NotNull Feature.Identity<LootBase> blocksOrangeBed();

        @NotNull Feature.Identity<LootBase> blocksOrangeCarpet();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcrete();

        @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksOrangeWallBanner();

        @NotNull Feature.Identity<LootBase> blocksOrangeWool();

        @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPackedIce();

        @NotNull Feature.Identity<LootBase> blocksPeony();

        @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPinkBanner();

        @NotNull Feature.Identity<LootBase> blocksPinkBed();

        @NotNull Feature.Identity<LootBase> blocksPinkCarpet();

        @NotNull Feature.Identity<LootBase> blocksPinkConcrete();

        @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPinkTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPinkWallBanner();

        @NotNull Feature.Identity<LootBase> blocksPinkWool();

        @NotNull Feature.Identity<LootBase> blocksPiston();

        @NotNull Feature.Identity<LootBase> blocksPistonHead();

        @NotNull Feature.Identity<LootBase> blocksPlayerHead();

        @NotNull Feature.Identity<LootBase> blocksPlayerWallHead();

        @NotNull Feature.Identity<LootBase> blocksPodzol();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesite();

        @NotNull Feature.Identity<LootBase> blocksPolishedDiorite();

        @NotNull Feature.Identity<LootBase> blocksPolishedGranite();

        @NotNull Feature.Identity<LootBase> blocksPoppy();

        @NotNull Feature.Identity<LootBase> blocksPotatoes();

        @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedAllium();

        @NotNull Feature.Identity<LootBase> blocksPottedAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBlueOrchid();

        @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedCactus();

        @NotNull Feature.Identity<LootBase> blocksPottedDandelion();

        @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedDeadBush();

        @NotNull Feature.Identity<LootBase> blocksPottedFern();

        @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedPoppy();

        @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedRedTulip();

        @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksPoweredRail();

        @NotNull Feature.Identity<LootBase> blocksPrismarine();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBricks();

        @NotNull Feature.Identity<LootBase> blocksPrismarineSlab();

        @NotNull Feature.Identity<LootBase> blocksPrismarineStairs();

        @NotNull Feature.Identity<LootBase> blocksPumpkin();

        @NotNull Feature.Identity<LootBase> blocksPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksPurpleBanner();

        @NotNull Feature.Identity<LootBase> blocksPurpleBed();

        @NotNull Feature.Identity<LootBase> blocksPurpleCarpet();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcrete();

        @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleWallBanner();

        @NotNull Feature.Identity<LootBase> blocksPurpleWool();

        @NotNull Feature.Identity<LootBase> blocksPurpurBlock();

        @NotNull Feature.Identity<LootBase> blocksPurpurPillar();

        @NotNull Feature.Identity<LootBase> blocksPurpurSlab();

        @NotNull Feature.Identity<LootBase> blocksPurpurStairs();

        @NotNull Feature.Identity<LootBase> blocksQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksQuartzPillar();

        @NotNull Feature.Identity<LootBase> blocksQuartzSlab();

        @NotNull Feature.Identity<LootBase> blocksQuartzStairs();

        @NotNull Feature.Identity<LootBase> blocksRail();

        @NotNull Feature.Identity<LootBase> blocksRedBanner();

        @NotNull Feature.Identity<LootBase> blocksRedBed();

        @NotNull Feature.Identity<LootBase> blocksRedCarpet();

        @NotNull Feature.Identity<LootBase> blocksRedConcrete();

        @NotNull Feature.Identity<LootBase> blocksRedConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksRedNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksRedSand();

        @NotNull Feature.Identity<LootBase> blocksRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksRedShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksRedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedTulip();

        @NotNull Feature.Identity<LootBase> blocksRedWallBanner();

        @NotNull Feature.Identity<LootBase> blocksRedWool();

        @NotNull Feature.Identity<LootBase> blocksRedstoneBlock();

        @NotNull Feature.Identity<LootBase> blocksRedstoneLamp();

        @NotNull Feature.Identity<LootBase> blocksRedstoneOre();

        @NotNull Feature.Identity<LootBase> blocksRedstoneTorch();

        @NotNull Feature.Identity<LootBase> blocksRedstoneWallTorch();

        @NotNull Feature.Identity<LootBase> blocksRedstoneWire();

        @NotNull Feature.Identity<LootBase> blocksRepeater();

        @NotNull Feature.Identity<LootBase> blocksRepeatingCommandBlock();

        @NotNull Feature.Identity<LootBase> blocksRoseBush();

        @NotNull Feature.Identity<LootBase> blocksSand();

        @NotNull Feature.Identity<LootBase> blocksSandstone();

        @NotNull Feature.Identity<LootBase> blocksSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSeaLantern();

        @NotNull Feature.Identity<LootBase> blocksSeaPickle();

        @NotNull Feature.Identity<LootBase> blocksSeagrass();

        @NotNull Feature.Identity<LootBase> blocksShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksSign();

        @NotNull Feature.Identity<LootBase> blocksSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksSkeletonWallSkull();

        @NotNull Feature.Identity<LootBase> blocksSlimeBlock();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartz();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothStone();

        @NotNull Feature.Identity<LootBase> blocksSnow();

        @NotNull Feature.Identity<LootBase> blocksSnowBlock();

        @NotNull Feature.Identity<LootBase> blocksSoulSand();

        @NotNull Feature.Identity<LootBase> blocksSpawner();

        @NotNull Feature.Identity<LootBase> blocksSponge();

        @NotNull Feature.Identity<LootBase> blocksSpruceButton();

        @NotNull Feature.Identity<LootBase> blocksSpruceDoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceFence();

        @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate();

        @NotNull Feature.Identity<LootBase> blocksSpruceLeaves();

        @NotNull Feature.Identity<LootBase> blocksSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksSprucePlanks();

        @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksSpruceSlab();

        @NotNull Feature.Identity<LootBase> blocksSpruceStairs();

        @NotNull Feature.Identity<LootBase> blocksSpruceTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStickyPiston();

        @NotNull Feature.Identity<LootBase> blocksStone();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksStoneButton();

        @NotNull Feature.Identity<LootBase> blocksStonePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksStoneSlab();

        @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedOakWood();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStructureBlock();

        @NotNull Feature.Identity<LootBase> blocksStructureVoid();

        @NotNull Feature.Identity<LootBase> blocksSugarCane();

        @NotNull Feature.Identity<LootBase> blocksSunflower();

        @NotNull Feature.Identity<LootBase> blocksTallGrass();

        @NotNull Feature.Identity<LootBase> blocksTallSeagrass();

        @NotNull Feature.Identity<LootBase> blocksTerracotta();

        @NotNull Feature.Identity<LootBase> blocksTnt();

        @NotNull Feature.Identity<LootBase> blocksTorch();

        @NotNull Feature.Identity<LootBase> blocksTrappedChest();

        @NotNull Feature.Identity<LootBase> blocksTripwire();

        @NotNull Feature.Identity<LootBase> blocksTripwireHook();

        @NotNull Feature.Identity<LootBase> blocksTubeCoral();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralFan();

        @NotNull Feature.Identity<LootBase> blocksTubeCoralWallFan();

        @NotNull Feature.Identity<LootBase> blocksTurtleEgg();

        @NotNull Feature.Identity<LootBase> blocksVine();

        @NotNull Feature.Identity<LootBase> blocksVoidAir();

        @NotNull Feature.Identity<LootBase> blocksWallSign();

        @NotNull Feature.Identity<LootBase> blocksWallTorch();

        @NotNull Feature.Identity<LootBase> blocksWater();

        @NotNull Feature.Identity<LootBase> blocksWetSponge();

        @NotNull Feature.Identity<LootBase> blocksWheat();

        @NotNull Feature.Identity<LootBase> blocksWhiteBanner();

        @NotNull Feature.Identity<LootBase> blocksWhiteBed();

        @NotNull Feature.Identity<LootBase> blocksWhiteCarpet();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcrete();

        @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksWhiteWallBanner();

        @NotNull Feature.Identity<LootBase> blocksWhiteWool();

        @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksWitherSkeletonWallSkull();

        @NotNull Feature.Identity<LootBase> blocksYellowBanner();

        @NotNull Feature.Identity<LootBase> blocksYellowBed();

        @NotNull Feature.Identity<LootBase> blocksYellowCarpet();

        @NotNull Feature.Identity<LootBase> blocksYellowConcrete();

        @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder();

        @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowShulkerBox();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksYellowTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowWallBanner();

        @NotNull Feature.Identity<LootBase> blocksYellowWool();

        @NotNull Feature.Identity<LootBase> blocksZombieHead();

        @NotNull Feature.Identity<LootBase> blocksZombieWallHead();

        @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft();

        @NotNull Feature.Identity<LootBase> chestsBuriedTreasure();

        @NotNull Feature.Identity<LootBase> chestsDesertPyramid();

        @NotNull Feature.Identity<LootBase> chestsEndCityTreasure();

        @NotNull Feature.Identity<LootBase> chestsIglooChest();

        @NotNull Feature.Identity<LootBase> chestsJungleTemple();

        @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser();

        @NotNull Feature.Identity<LootBase> chestsNetherBridge();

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

        @NotNull Feature.Identity<LootBase> chestsVillageBlacksmith();

        @NotNull Feature.Identity<LootBase> chestsWoodlandMansion();

        @NotNull Feature.Identity<LootBase> empty();

        @NotNull Feature.Identity<LootBase> entitiesBat();

        @NotNull Feature.Identity<LootBase> entitiesBlaze();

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

        @NotNull Feature.Identity<LootBase> entitiesGhast();

        @NotNull Feature.Identity<LootBase> entitiesGiant();

        @NotNull Feature.Identity<LootBase> entitiesGuardian();

        @NotNull Feature.Identity<LootBase> entitiesHorse();

        @NotNull Feature.Identity<LootBase> entitiesHusk();

        @NotNull Feature.Identity<LootBase> entitiesIronGolem();

        @NotNull Feature.Identity<LootBase> entitiesLlama();

        @NotNull Feature.Identity<LootBase> entitiesMagmaCube();

        @NotNull Feature.Identity<LootBase> entitiesMule();

        @NotNull Feature.Identity<LootBase> entitiesMushroomCow();

        @NotNull Feature.Identity<LootBase> entitiesOcelot();

        @NotNull Feature.Identity<LootBase> entitiesParrot();

        @NotNull Feature.Identity<LootBase> entitiesPhantom();

        @NotNull Feature.Identity<LootBase> entitiesPig();

        @NotNull Feature.Identity<LootBase> entitiesPolarBear();

        @NotNull Feature.Identity<LootBase> entitiesPufferfish();

        @NotNull Feature.Identity<LootBase> entitiesRabbit();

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

        @NotNull Feature.Identity<LootBase> entitiesTropicalFish();

        @NotNull Feature.Identity<LootBase> entitiesTurtle();

        @NotNull Feature.Identity<LootBase> entitiesVex();

        @NotNull Feature.Identity<LootBase> entitiesVillager();

        @NotNull Feature.Identity<LootBase> entitiesVindicator();

        @NotNull Feature.Identity<LootBase> entitiesWitch();

        @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesWolf();

        @NotNull Feature.Identity<LootBase> entitiesZombie();

        @NotNull Feature.Identity<LootBase> entitiesZombieHorse();

        @NotNull Feature.Identity<LootBase> entitiesZombiePigman();

        @NotNull Feature.Identity<LootBase> entitiesZombieVillager();

        @NotNull Feature.Identity<LootBase> gameplayFishing();

        @NotNull Feature.Identity<LootBase> gameplayFishingFish();

        @NotNull Feature.Identity<LootBase> gameplayFishingJunk();

        @NotNull Feature.Identity<LootBase> gameplayFishingTreasure();

    }

    @ApiStatus.NonExtendable
    interface Biomes {

        @NotNull Feature.Identity<BiomeBase> badlands();

        @NotNull Feature.Identity<BiomeBase> badlandsPlateau();

        @NotNull Feature.Identity<BiomeBase> beach();

        @NotNull Feature.Identity<BiomeBase> birchForest();

        @NotNull Feature.Identity<BiomeBase> birchForestHills();

        @NotNull Feature.Identity<BiomeBase> coldOcean();

        @NotNull Feature.Identity<BiomeBase> darkForest();

        @NotNull Feature.Identity<BiomeBase> darkForestHills();

        @NotNull Feature.Identity<BiomeBase> deepColdOcean();

        @NotNull Feature.Identity<BiomeBase> deepFrozenOcean();

        @NotNull Feature.Identity<BiomeBase> deepLukewarmOcean();

        @NotNull Feature.Identity<BiomeBase> deepOcean();

        @NotNull Feature.Identity<BiomeBase> deepWarmOcean();

        @NotNull Feature.Identity<BiomeBase> desert();

        @NotNull Feature.Identity<BiomeBase> desertHills();

        @NotNull Feature.Identity<BiomeBase> desertLakes();

        @NotNull Feature.Identity<BiomeBase> endBarrens();

        @NotNull Feature.Identity<BiomeBase> endHighlands();

        @NotNull Feature.Identity<BiomeBase> endMidlands();

        @NotNull Feature.Identity<BiomeBase> erodedBadlands();

        @NotNull Feature.Identity<BiomeBase> flowerForest();

        @NotNull Feature.Identity<BiomeBase> forest();

        @NotNull Feature.Identity<BiomeBase> frozenOcean();

        @NotNull Feature.Identity<BiomeBase> frozenRiver();

        @NotNull Feature.Identity<BiomeBase> giantSpruceTaiga();

        @NotNull Feature.Identity<BiomeBase> giantSpruceTaigaHills();

        @NotNull Feature.Identity<BiomeBase> giantTreeTaiga();

        @NotNull Feature.Identity<BiomeBase> giantTreeTaigaHills();

        @NotNull Feature.Identity<BiomeBase> gravellyMountains();

        @NotNull Feature.Identity<BiomeBase> iceSpikes();

        @NotNull Feature.Identity<BiomeBase> jungle();

        @NotNull Feature.Identity<BiomeBase> jungleEdge();

        @NotNull Feature.Identity<BiomeBase> jungleHills();

        @NotNull Feature.Identity<BiomeBase> lukewarmOcean();

        @NotNull Feature.Identity<BiomeBase> modifiedBadlandsPlateau();

        @NotNull Feature.Identity<BiomeBase> modifiedGravellyMountains();

        @NotNull Feature.Identity<BiomeBase> modifiedJungle();

        @NotNull Feature.Identity<BiomeBase> modifiedJungleEdge();

        @NotNull Feature.Identity<BiomeBase> modifiedWoodedBadlandsPlateau();

        @NotNull Feature.Identity<BiomeBase> mountainEdge();

        @NotNull Feature.Identity<BiomeBase> mountains();

        @NotNull Feature.Identity<BiomeBase> mushroomFieldShore();

        @NotNull Feature.Identity<BiomeBase> mushroomFields();

        @NotNull Feature.Identity<BiomeBase> nether();

        @NotNull Feature.Identity<BiomeBase> ocean();

        @NotNull Feature.Identity<BiomeBase> plains();

        @NotNull Feature.Identity<BiomeBase> river();

        @NotNull Feature.Identity<BiomeBase> savanna();

        @NotNull Feature.Identity<BiomeBase> savannaPlateau();

        @NotNull Feature.Identity<BiomeBase> shatteredSavanna();

        @NotNull Feature.Identity<BiomeBase> shatteredSavannaPlateau();

        @NotNull Feature.Identity<BiomeBase> smallEndIslands();

        @NotNull Feature.Identity<BiomeBase> snowyBeach();

        @NotNull Feature.Identity<BiomeBase> snowyMountains();

        @NotNull Feature.Identity<BiomeBase> snowyTaiga();

        @NotNull Feature.Identity<BiomeBase> snowyTaigaHills();

        @NotNull Feature.Identity<BiomeBase> snowyTaigaMountains();

        @NotNull Feature.Identity<BiomeBase> snowyTundra();

        @NotNull Feature.Identity<BiomeBase> stoneShore();

        @NotNull Feature.Identity<BiomeBase> sunflowerPlains();

        @NotNull Feature.Identity<BiomeBase> swamp();

        @NotNull Feature.Identity<BiomeBase> swampHills();

        @NotNull Feature.Identity<BiomeBase> taiga();

        @NotNull Feature.Identity<BiomeBase> taigaHills();

        @NotNull Feature.Identity<BiomeBase> taigaMountains();

        @NotNull Feature.Identity<BiomeBase> tallBirchForest();

        @NotNull Feature.Identity<BiomeBase> tallBirchHills();

        @NotNull Feature.Identity<BiomeBase> theEnd();

        @NotNull Feature.Identity<BiomeBase> theVoid();

        @NotNull Feature.Identity<BiomeBase> warmOcean();

        @NotNull Feature.Identity<BiomeBase> woodedBadlandsPlateau();

        @NotNull Feature.Identity<BiomeBase> woodedHills();

        @NotNull Feature.Identity<BiomeBase> woodedMountains();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft1110Platform.Structures {

        @NotNull Feature.Identity<StructureBase> buriedTreasure();

        @NotNull Feature.Identity<StructureBase> oceanRuinCold();

        @NotNull Feature.Identity<StructureBase> oceanRuinWarm();

        @NotNull Feature.Identity<StructureBase> shipwreck();

        @NotNull Feature.Identity<StructureBase> shipwreckBeached();

        @NotNull Feature.Identity<StructureBase> villageDesert();

        @NotNull Feature.Identity<StructureBase> villageSavanna();

        @NotNull Feature.Identity<StructureBase> villageTaiga();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1120Platform.Commands {

        @NotNull Feature.Identity<CommandBase> bossbar();

        @NotNull Feature.Identity<CommandBase> data();

        @NotNull Feature.Identity<CommandBase> datapack();

        @NotNull Feature.Identity<CommandBase> experience();

        @NotNull Feature.Identity<CommandBase> replaceitem();

        @NotNull Feature.Identity<CommandBase> tag();

        @NotNull Feature.Identity<CommandBase> team();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> anvilFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> attachedMelonStemFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> attachedPumpkinStemFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beetrootsAge();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> boneBlockAxis();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites();

        @NotNull Feature.Identity<DataBase.Constrained<?>> carrotsAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> carvedPumpkinFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cauldronLevel();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorInverted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dropperFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> dropperTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameEye();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> endRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> farmlandMoisture();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> grassBlockSnowy();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hayBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> heavyWeightedPressurePlatePower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hopperEnabled();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hopperFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> kelpAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ladderFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ladderWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> largeFernHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leverPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightWeightedPressurePlatePower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lilacHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> melonStemAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailShape();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> pumpkinStemAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockDown();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> roseBushHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> signRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> signWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowLayers();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonExtended();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stonePressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs();

        @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> vineWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wheatAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedPart();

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

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedrock();

        @Nullable Resource<Image> blockBeetrootsStage0();

        @Nullable Resource<Image> blockBeetrootsStage1();

        @Nullable Resource<Image> blockBeetrootsStage2();

        @Nullable Resource<Image> blockBeetrootsStage3();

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

        @Nullable Resource<Image> blockCarrotsStage0();

        @Nullable Resource<Image> blockCarrotsStage1();

        @Nullable Resource<Image> blockCarrotsStage2();

        @Nullable Resource<Image> blockCarrotsStage3();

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

        @Nullable Resource<Image> blockConduit();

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

        @Nullable Resource<Image> blockDeadBrainCoralBlock();

        @Nullable Resource<Image> blockDeadBrainCoralFan();

        @Nullable Resource<Image> blockDeadBubbleCoralBlock();

        @Nullable Resource<Image> blockDeadBubbleCoralFan();

        @Nullable Resource<Image> blockDeadBush();

        @Nullable Resource<Image> blockDeadFireCoralBlock();

        @Nullable Resource<Image> blockDeadFireCoralFan();

        @Nullable Resource<Image> blockDeadHornCoralBlock();

        @Nullable Resource<Image> blockDeadHornCoralFan();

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

        @Nullable Resource<Image> blockHayBlockSide();

        @Nullable Resource<Image> blockHayBlockTop();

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

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLargeFernBottom();

        @Nullable Resource<Image> blockLargeFernTop();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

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

        @Nullable Resource<Image> blockLilyPad();

        @Nullable Resource<Image> blockLimeConcrete();

        @Nullable Resource<Image> blockLimeConcretePowder();

        @Nullable Resource<Image> blockLimeGlazedTerracotta();

        @Nullable Resource<Image> blockLimeShulkerBox();

        @Nullable Resource<Image> blockLimeStainedGlass();

        @Nullable Resource<Image> blockLimeStainedGlassPaneTop();

        @Nullable Resource<Image> blockLimeTerracotta();

        @Nullable Resource<Image> blockLimeWool();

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

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSeaPickle();

        @Nullable Resource<Image> blockSeagrass();

        @Nullable Resource<Image> blockShulkerBox();

        @Nullable Resource<Image> blockSlimeBlock();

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

        @Nullable Resource<Image> blockStoneSlabSide();

        @Nullable Resource<Image> blockStoneSlabTop();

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

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoatAcacia();

        @Nullable Resource<Image> entityBoatBirch();

        @Nullable Resource<Image> entityBoatDarkOak();

        @Nullable Resource<Image> entityBoatJungle();

        @Nullable Resource<Image> entityBoatOak();

        @Nullable Resource<Image> entityBoatSpruce();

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

        @Nullable Resource<Image> entityConduitBase();

        @Nullable Resource<Image> entityConduitBreakParticle();

        @Nullable Resource<Image> entityConduitCage();

        @Nullable Resource<Image> entityConduitClosedEye();

        @Nullable Resource<Image> entityConduitOpenEye();

        @Nullable Resource<Image> entityConduitWind();

        @Nullable Resource<Image> entityConduitWindVertical();

        @Nullable Resource<Image> entityCowCow();

        @Nullable Resource<Image> entityCowMooshroom();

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

        @Nullable Resource<Image> entityExplosion();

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

        @Nullable Resource<Image> entityIllagerEvokerFangs();

        @Nullable Resource<Image> entityIllagerIllusioner();

        @Nullable Resource<Image> entityIllagerVex();

        @Nullable Resource<Image> entityIllagerVexCharging();

        @Nullable Resource<Image> entityIllagerVindicator();

        @Nullable Resource<Image> entityIronGolem();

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

        @Nullable Resource<Image> entityLlamaDecorWhite();

        @Nullable Resource<Image> entityLlamaDecorYellow();

        @Nullable Resource<Image> entityLlamaGray();

        @Nullable Resource<Image> entityLlamaSpit();

        @Nullable Resource<Image> entityLlamaWhite();

        @Nullable Resource<Image> entityMinecart();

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

        @Nullable Resource<Image> entitySign();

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

        @Nullable Resource<Image> entitySweep();

        @Nullable Resource<Image> entityTrident();

        @Nullable Resource<Image> entityTridentRiptide();

        @Nullable Resource<Image> entityTurtleBigSeaTurtle();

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

        @Nullable Resource<Image> entityZombieDrowned();

        @Nullable Resource<Image> entityZombieDrownedOuterLayer();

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

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemArmorStand();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBakedPotato();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBeef();

        @Nullable Resource<Image> itemBeetroot();

        @Nullable Resource<Image> itemBeetrootSeeds();

        @Nullable Resource<Image> itemBeetrootSoup();

        @Nullable Resource<Image> itemBirchBoat();

        @Nullable Resource<Image> itemBirchDoor();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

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

        @Nullable Resource<Image> itemBucket();

        @Nullable Resource<Image> itemCactusGreen();

        @Nullable Resource<Image> itemCake();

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

        @Nullable Resource<Image> itemCyanDye();

        @Nullable Resource<Image> itemDandelionYellow();

        @Nullable Resource<Image> itemDarkOakBoat();

        @Nullable Resource<Image> itemDarkOakDoor();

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

        @Nullable Resource<Image> itemFlowerPot();

        @Nullable Resource<Image> itemFurnaceMinecart();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlassBottle();

        @Nullable Resource<Image> itemGlisteringMelonSlice();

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

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemHeartOfTheSea();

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

        @Nullable Resource<Image> itemKelp();

        @Nullable Resource<Image> itemKnowledgeBook();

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

        @Nullable Resource<Image> itemRedstone();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRoseRed();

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

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSlimeBall();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSplashPotion();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemSpruceDoor();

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

        @Nullable Resource<Image> itemWoodenAxe();

        @Nullable Resource<Image> itemWoodenHoe();

        @Nullable Resource<Image> itemWoodenPickaxe();

        @Nullable Resource<Image> itemWoodenShovel();

        @Nullable Resource<Image> itemWoodenSword();

        @Nullable Resource<Image> itemWritableBook();

        @Nullable Resource<Image> itemWrittenBook();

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

        @Nullable Resource<Image> modelsArmorTurtleLayer1();

        @Nullable Resource<Image> paintingPaintingsKristofferZetterstrand();

        @Nullable Resource<Image> particleFootprint();

        @Nullable Resource<Image> particleParticles();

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

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaPressurePlate();

        @Nullable Resource<Model> blockAcaciaPressurePlateDown();

        @Nullable Resource<Model> blockAcaciaSapling();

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

        @Nullable Resource<Model> blockAndesite();

        @Nullable Resource<Model> blockAnvil();

        @Nullable Resource<Model> blockAttachedMelonStem();

        @Nullable Resource<Model> blockAttachedPumpkinStem();

        @Nullable Resource<Model> blockAzureBluet();

        @Nullable Resource<Model> blockBanner();

        @Nullable Resource<Model> blockBarrier();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBed();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBeetrootsStage0();

        @Nullable Resource<Model> blockBeetrootsStage1();

        @Nullable Resource<Model> blockBeetrootsStage2();

        @Nullable Resource<Model> blockBeetrootsStage3();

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

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchPressurePlate();

        @Nullable Resource<Model> blockBirchPressurePlateDown();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchSlab();

        @Nullable Resource<Model> blockBirchSlabTop();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchStairsInner();

        @Nullable Resource<Model> blockBirchStairsOuter();

        @Nullable Resource<Model> blockBirchTrapdoorBottom();

        @Nullable Resource<Model> blockBirchTrapdoorOpen();

        @Nullable Resource<Model> blockBirchTrapdoorTop();

        @Nullable Resource<Model> blockBirchWood();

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

        @Nullable Resource<Model> blockBlock();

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

        @Nullable Resource<Model> blockBricks();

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

        @Nullable Resource<Model> blockCarpet();

        @Nullable Resource<Model> blockCarrotsStage0();

        @Nullable Resource<Model> blockCarrotsStage1();

        @Nullable Resource<Model> blockCarrotsStage2();

        @Nullable Resource<Model> blockCarrotsStage3();

        @Nullable Resource<Model> blockCarvedPumpkin();

        @Nullable Resource<Model> blockCauldron();

        @Nullable Resource<Model> blockCauldronLevel1();

        @Nullable Resource<Model> blockCauldronLevel2();

        @Nullable Resource<Model> blockCauldronLevel3();

        @Nullable Resource<Model> blockChainCommandBlock();

        @Nullable Resource<Model> blockChainCommandBlockConditional();

        @Nullable Resource<Model> blockChest();

        @Nullable Resource<Model> blockChippedAnvil();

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

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneSlab();

        @Nullable Resource<Model> blockCobblestoneSlabTop();

        @Nullable Resource<Model> blockCobblestoneStairs();

        @Nullable Resource<Model> blockCobblestoneStairsInner();

        @Nullable Resource<Model> blockCobblestoneStairsOuter();

        @Nullable Resource<Model> blockCobblestoneWallInventory();

        @Nullable Resource<Model> blockCobblestoneWallPost();

        @Nullable Resource<Model> blockCobblestoneWallSide();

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

        @Nullable Resource<Model> blockConduit();

        @Nullable Resource<Model> blockCoralFan();

        @Nullable Resource<Model> blockCoralWallFan();

        @Nullable Resource<Model> blockCrackedStoneBricks();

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

        @Nullable Resource<Model> blockCutRedSandstone();

        @Nullable Resource<Model> blockCutSandstone();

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

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakPressurePlate();

        @Nullable Resource<Model> blockDarkOakPressurePlateDown();

        @Nullable Resource<Model> blockDarkOakSapling();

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

        @Nullable Resource<Model> blockDeadBrainCoralBlock();

        @Nullable Resource<Model> blockDeadBrainCoralFan();

        @Nullable Resource<Model> blockDeadBrainCoralWallFan();

        @Nullable Resource<Model> blockDeadBubbleCoralBlock();

        @Nullable Resource<Model> blockDeadBubbleCoralFan();

        @Nullable Resource<Model> blockDeadBubbleCoralWallFan();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDeadFireCoralBlock();

        @Nullable Resource<Model> blockDeadFireCoralFan();

        @Nullable Resource<Model> blockDeadFireCoralWallFan();

        @Nullable Resource<Model> blockDeadHornCoralBlock();

        @Nullable Resource<Model> blockDeadHornCoralFan();

        @Nullable Resource<Model> blockDeadHornCoralWallFan();

        @Nullable Resource<Model> blockDeadSeaPickle();

        @Nullable Resource<Model> blockDeadTubeCoralBlock();

        @Nullable Resource<Model> blockDeadTubeCoralFan();

        @Nullable Resource<Model> blockDeadTubeCoralWallFan();

        @Nullable Resource<Model> blockDetectorRail();

        @Nullable Resource<Model> blockDetectorRailOn();

        @Nullable Resource<Model> blockDetectorRailOnRaisedNe();

        @Nullable Resource<Model> blockDetectorRailOnRaisedSw();

        @Nullable Resource<Model> blockDetectorRailRaisedNe();

        @Nullable Resource<Model> blockDetectorRailRaisedSw();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDiorite();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDispenserVertical();

        @Nullable Resource<Model> blockDoorBottom();

        @Nullable Resource<Model> blockDoorBottomRh();

        @Nullable Resource<Model> blockDoorTop();

        @Nullable Resource<Model> blockDoorTopRh();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockDriedKelpBlock();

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

        @Nullable Resource<Model> blockEndStoneBricks();

        @Nullable Resource<Model> blockEnderChest();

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

        @Nullable Resource<Model> blockFlowerPotCross();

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

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassPaneNoside();

        @Nullable Resource<Model> blockGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGlassPanePost();

        @Nullable Resource<Model> blockGlassPaneSide();

        @Nullable Resource<Model> blockGlassPaneSideAlt();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGranite();

        @Nullable Resource<Model> blockGrass();

        @Nullable Resource<Model> blockGrassBlock();

        @Nullable Resource<Model> blockGrassBlockSnow();

        @Nullable Resource<Model> blockGrassPath();

        @Nullable Resource<Model> blockGravel();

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

        @Nullable Resource<Model> blockHayBlock();

        @Nullable Resource<Model> blockHeavyWeightedPressurePlate();

        @Nullable Resource<Model> blockHeavyWeightedPressurePlateDown();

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

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJunglePressurePlate();

        @Nullable Resource<Model> blockJunglePressurePlateDown();

        @Nullable Resource<Model> blockJungleSapling();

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

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLargeFernBottom();

        @Nullable Resource<Model> blockLargeFernTop();

        @Nullable Resource<Model> blockLava();

        @Nullable Resource<Model> blockLeaves();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLeverOn();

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

        @Nullable Resource<Model> blockLilacBottom();

        @Nullable Resource<Model> blockLilacTop();

        @Nullable Resource<Model> blockLilyPad();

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

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMelonStemStage0();

        @Nullable Resource<Model> blockMelonStemStage1();

        @Nullable Resource<Model> blockMelonStemStage2();

        @Nullable Resource<Model> blockMelonStemStage3();

        @Nullable Resource<Model> blockMelonStemStage4();

        @Nullable Resource<Model> blockMelonStemStage5();

        @Nullable Resource<Model> blockMelonStemStage6();

        @Nullable Resource<Model> blockMelonStemStage7();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMossyCobblestoneWallInventory();

        @Nullable Resource<Model> blockMossyCobblestoneWallPost();

        @Nullable Resource<Model> blockMossyCobblestoneWallSide();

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

        @Nullable Resource<Model> blockNetherBricks();

        @Nullable Resource<Model> blockNetherPortalEw();

        @Nullable Resource<Model> blockNetherPortalNs();

        @Nullable Resource<Model> blockNetherQuartzOre();

        @Nullable Resource<Model> blockNetherWartBlock();

        @Nullable Resource<Model> blockNetherWartStage0();

        @Nullable Resource<Model> blockNetherWartStage1();

        @Nullable Resource<Model> blockNetherWartStage2();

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

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakPressurePlate();

        @Nullable Resource<Model> blockOakPressurePlateDown();

        @Nullable Resource<Model> blockOakSapling();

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

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockOxeyeDaisy();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPeonyBottom();

        @Nullable Resource<Model> blockPeonyTop();

        @Nullable Resource<Model> blockPetrifiedOakSlab();

        @Nullable Resource<Model> blockPetrifiedOakSlabTop();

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

        @Nullable Resource<Model> blockPolishedAndesite();

        @Nullable Resource<Model> blockPolishedDiorite();

        @Nullable Resource<Model> blockPolishedGranite();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

        @Nullable Resource<Model> blockPottedAcaciaSapling();

        @Nullable Resource<Model> blockPottedAllium();

        @Nullable Resource<Model> blockPottedAzureBluet();

        @Nullable Resource<Model> blockPottedBirchSapling();

        @Nullable Resource<Model> blockPottedBlueOrchid();

        @Nullable Resource<Model> blockPottedBrownMushroom();

        @Nullable Resource<Model> blockPottedCactus();

        @Nullable Resource<Model> blockPottedDandelion();

        @Nullable Resource<Model> blockPottedDarkOakSapling();

        @Nullable Resource<Model> blockPottedDeadBush();

        @Nullable Resource<Model> blockPottedFern();

        @Nullable Resource<Model> blockPottedJungleSapling();

        @Nullable Resource<Model> blockPottedOakSapling();

        @Nullable Resource<Model> blockPottedOrangeTulip();

        @Nullable Resource<Model> blockPottedOxeyeDaisy();

        @Nullable Resource<Model> blockPottedPinkTulip();

        @Nullable Resource<Model> blockPottedPoppy();

        @Nullable Resource<Model> blockPottedRedMushroom();

        @Nullable Resource<Model> blockPottedRedTulip();

        @Nullable Resource<Model> blockPottedSpruceSapling();

        @Nullable Resource<Model> blockPottedWhiteTulip();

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

        @Nullable Resource<Model> blockPumpkin();

        @Nullable Resource<Model> blockPumpkinStemStage0();

        @Nullable Resource<Model> blockPumpkinStemStage1();

        @Nullable Resource<Model> blockPumpkinStemStage2();

        @Nullable Resource<Model> blockPumpkinStemStage3();

        @Nullable Resource<Model> blockPumpkinStemStage4();

        @Nullable Resource<Model> blockPumpkinStemStage5();

        @Nullable Resource<Model> blockPumpkinStemStage6();

        @Nullable Resource<Model> blockPumpkinStemStage7();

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

        @Nullable Resource<Model> blockPurpurSlab();

        @Nullable Resource<Model> blockPurpurSlabTop();

        @Nullable Resource<Model> blockPurpurStairs();

        @Nullable Resource<Model> blockPurpurStairsInner();

        @Nullable Resource<Model> blockPurpurStairsOuter();

        @Nullable Resource<Model> blockQuartzBlock();

        @Nullable Resource<Model> blockQuartzPillar();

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

        @Nullable Resource<Model> blockRedCarpet();

        @Nullable Resource<Model> blockRedConcrete();

        @Nullable Resource<Model> blockRedConcretePowder();

        @Nullable Resource<Model> blockRedGlazedTerracotta();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlock();

        @Nullable Resource<Model> blockRedMushroomBlockInventory();

        @Nullable Resource<Model> blockRedNetherBricks();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedSandstone();

        @Nullable Resource<Model> blockRedSandstoneSlab();

        @Nullable Resource<Model> blockRedSandstoneSlabTop();

        @Nullable Resource<Model> blockRedSandstoneStairs();

        @Nullable Resource<Model> blockRedSandstoneStairsInner();

        @Nullable Resource<Model> blockRedSandstoneStairsOuter();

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

        @Nullable Resource<Model> blockRedstoneOreOn();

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

        @Nullable Resource<Model> blockRoseBushBottom();

        @Nullable Resource<Model> blockRoseBushTop();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstone();

        @Nullable Resource<Model> blockSandstoneSlab();

        @Nullable Resource<Model> blockSandstoneSlabTop();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSandstoneStairsInner();

        @Nullable Resource<Model> blockSandstoneStairsOuter();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSeaPickle();

        @Nullable Resource<Model> blockSeagrass();

        @Nullable Resource<Model> blockShulkerBox();

        @Nullable Resource<Model> blockSign();

        @Nullable Resource<Model> blockSkull();

        @Nullable Resource<Model> blockSlab();

        @Nullable Resource<Model> blockSlabTop();

        @Nullable Resource<Model> blockSlightlyCrackedTurtleEgg();

        @Nullable Resource<Model> blockSlimeBlock();

        @Nullable Resource<Model> blockSmoothQuartz();

        @Nullable Resource<Model> blockSmoothRedSandstone();

        @Nullable Resource<Model> blockSmoothSandstone();

        @Nullable Resource<Model> blockSmoothStone();

        @Nullable Resource<Model> blockSnowBlock();

        @Nullable Resource<Model> blockSnowHeight10();

        @Nullable Resource<Model> blockSnowHeight12();

        @Nullable Resource<Model> blockSnowHeight14();

        @Nullable Resource<Model> blockSnowHeight2();

        @Nullable Resource<Model> blockSnowHeight4();

        @Nullable Resource<Model> blockSnowHeight6();

        @Nullable Resource<Model> blockSnowHeight8();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSpawner();

        @Nullable Resource<Model> blockSponge();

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

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSprucePressurePlate();

        @Nullable Resource<Model> blockSprucePressurePlateDown();

        @Nullable Resource<Model> blockSpruceSapling();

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

        @Nullable Resource<Model> blockStoneBricks();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStoneButtonInventory();

        @Nullable Resource<Model> blockStoneButtonPressed();

        @Nullable Resource<Model> blockStoneMirrored();

        @Nullable Resource<Model> blockStonePressurePlate();

        @Nullable Resource<Model> blockStonePressurePlateDown();

        @Nullable Resource<Model> blockStoneSlab();

        @Nullable Resource<Model> blockStoneSlabDouble();

        @Nullable Resource<Model> blockStoneSlabTop();

        @Nullable Resource<Model> blockStrippedAcaciaLog();

        @Nullable Resource<Model> blockStrippedAcaciaWood();

        @Nullable Resource<Model> blockStrippedBirchLog();

        @Nullable Resource<Model> blockStrippedBirchWood();

        @Nullable Resource<Model> blockStrippedDarkOakLog();

        @Nullable Resource<Model> blockStrippedDarkOakWood();

        @Nullable Resource<Model> blockStrippedJungleLog();

        @Nullable Resource<Model> blockStrippedJungleWood();

        @Nullable Resource<Model> blockStrippedOakLog();

        @Nullable Resource<Model> blockStrippedOakWood();

        @Nullable Resource<Model> blockStrippedSpruceLog();

        @Nullable Resource<Model> blockStrippedSpruceWood();

        @Nullable Resource<Model> blockStructureBlock();

        @Nullable Resource<Model> blockStructureBlockCorner();

        @Nullable Resource<Model> blockStructureBlockData();

        @Nullable Resource<Model> blockStructureBlockLoad();

        @Nullable Resource<Model> blockStructureBlockSave();

        @Nullable Resource<Model> blockStructureVoid();

        @Nullable Resource<Model> blockSugarCane();

        @Nullable Resource<Model> blockSunflowerBottom();

        @Nullable Resource<Model> blockSunflowerTop();

        @Nullable Resource<Model> blockTallGrassBottom();

        @Nullable Resource<Model> blockTallGrassTop();

        @Nullable Resource<Model> blockTallSeagrassBottom();

        @Nullable Resource<Model> blockTallSeagrassTop();

        @Nullable Resource<Model> blockTemplateFarmland();

        @Nullable Resource<Model> blockTemplateFenceGate();

        @Nullable Resource<Model> blockTemplateFenceGateOpen();

        @Nullable Resource<Model> blockTemplateFenceGateWall();

        @Nullable Resource<Model> blockTemplateFenceGateWallOpen();

        @Nullable Resource<Model> blockTemplateGlassPaneNoside();

        @Nullable Resource<Model> blockTemplateGlassPaneNosideAlt();

        @Nullable Resource<Model> blockTemplateGlassPanePost();

        @Nullable Resource<Model> blockTemplateGlassPaneSide();

        @Nullable Resource<Model> blockTemplateGlassPaneSideAlt();

        @Nullable Resource<Model> blockTemplateGlazedTerracotta();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateOrientableTrapdoorTop();

        @Nullable Resource<Model> blockTemplatePiston();

        @Nullable Resource<Model> blockTemplatePistonHead();

        @Nullable Resource<Model> blockTemplatePistonHeadShort();

        @Nullable Resource<Model> blockTemplateRailRaisedNe();

        @Nullable Resource<Model> blockTemplateRailRaisedSw();

        @Nullable Resource<Model> blockTemplateTorch();

        @Nullable Resource<Model> blockTemplateTrapdoorBottom();

        @Nullable Resource<Model> blockTemplateTrapdoorOpen();

        @Nullable Resource<Model> blockTemplateTrapdoorTop();

        @Nullable Resource<Model> blockTemplateWallPost();

        @Nullable Resource<Model> blockTemplateWallSide();

        @Nullable Resource<Model> blockTerracotta();

        @Nullable Resource<Model> blockThinBlock();

        @Nullable Resource<Model> blockThreeDeadSeaPickles();

        @Nullable Resource<Model> blockThreeSeaPickles();

        @Nullable Resource<Model> blockThreeSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockThreeTurtleEggs();

        @Nullable Resource<Model> blockThreeVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockTintedCross();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockTorchWall();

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

        @Nullable Resource<Model> blockTurtleEgg();

        @Nullable Resource<Model> blockTwoDeadSeaPickles();

        @Nullable Resource<Model> blockTwoSeaPickles();

        @Nullable Resource<Model> blockTwoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> blockTwoTurtleEggs();

        @Nullable Resource<Model> blockTwoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> blockVeryCrackedTurtleEgg();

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

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallTorch();

        @Nullable Resource<Model> blockWater();

        @Nullable Resource<Model> blockWetSponge();

        @Nullable Resource<Model> blockWheatStage0();

        @Nullable Resource<Model> blockWheatStage1();

        @Nullable Resource<Model> blockWheatStage2();

        @Nullable Resource<Model> blockWheatStage3();

        @Nullable Resource<Model> blockWheatStage4();

        @Nullable Resource<Model> blockWheatStage5();

        @Nullable Resource<Model> blockWheatStage6();

        @Nullable Resource<Model> blockWheatStage7();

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

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemAcaciaTrapdoor();

        @Nullable Resource<Model> itemAcaciaWood();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAir();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAndesite();

        @Nullable Resource<Model> itemAnvil();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemAzureBluet();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBatSpawnEgg();

        @Nullable Resource<Model> itemBeacon();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBeetroot();

        @Nullable Resource<Model> itemBeetrootSeeds();

        @Nullable Resource<Model> itemBeetrootSoup();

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

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemBirchTrapdoor();

        @Nullable Resource<Model> itemBirchWood();

        @Nullable Resource<Model> itemBlackBanner();

        @Nullable Resource<Model> itemBlackBed();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackConcrete();

        @Nullable Resource<Model> itemBlackConcretePowder();

        @Nullable Resource<Model> itemBlackGlazedTerracotta();

        @Nullable Resource<Model> itemBlackShulkerBox();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlackTerracotta();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlazeSpawnEgg();

        @Nullable Resource<Model> itemBlueBanner();

        @Nullable Resource<Model> itemBlueBed();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueConcrete();

        @Nullable Resource<Model> itemBlueConcretePowder();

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

        @Nullable Resource<Model> itemBrainCoralWallFan();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBricks();

        @Nullable Resource<Model> itemBrokenElytra();

        @Nullable Resource<Model> itemBrownBanner();

        @Nullable Resource<Model> itemBrownBed();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownConcrete();

        @Nullable Resource<Model> itemBrownConcretePowder();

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

        @Nullable Resource<Model> itemBubbleCoralWallFan();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCactusGreen();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCarvedPumpkin();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemCaveSpiderSpawnEgg();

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

        @Nullable Resource<Model> itemConduit();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCowSpawnEgg();

        @Nullable Resource<Model> itemCrackedStoneBricks();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCreeperHead();

        @Nullable Resource<Model> itemCreeperSpawnEgg();

        @Nullable Resource<Model> itemCutRedSandstone();

        @Nullable Resource<Model> itemCutSandstone();

        @Nullable Resource<Model> itemCyanBanner();

        @Nullable Resource<Model> itemCyanBed();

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

        @Nullable Resource<Model> itemDandelionYellow();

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

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemDarkOakTrapdoor();

        @Nullable Resource<Model> itemDarkOakWood();

        @Nullable Resource<Model> itemDarkPrismarine();

        @Nullable Resource<Model> itemDarkPrismarineSlab();

        @Nullable Resource<Model> itemDarkPrismarineStairs();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDeadBrainCoralBlock();

        @Nullable Resource<Model> itemDeadBrainCoralFan();

        @Nullable Resource<Model> itemDeadBrainCoralWallFan();

        @Nullable Resource<Model> itemDeadBubbleCoralBlock();

        @Nullable Resource<Model> itemDeadBubbleCoralFan();

        @Nullable Resource<Model> itemDeadBubbleCoralWallFan();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDeadFireCoralBlock();

        @Nullable Resource<Model> itemDeadFireCoralFan();

        @Nullable Resource<Model> itemDeadFireCoralWallFan();

        @Nullable Resource<Model> itemDeadHornCoralBlock();

        @Nullable Resource<Model> itemDeadHornCoralFan();

        @Nullable Resource<Model> itemDeadHornCoralWallFan();

        @Nullable Resource<Model> itemDeadTubeCoralBlock();

        @Nullable Resource<Model> itemDeadTubeCoralFan();

        @Nullable Resource<Model> itemDeadTubeCoralWallFan();

        @Nullable Resource<Model> itemDebugStick();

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

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDolphinSpawnEgg();

        @Nullable Resource<Model> itemDonkeySpawnEgg();

        @Nullable Resource<Model> itemDragonBreath();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemDragonHead();

        @Nullable Resource<Model> itemDriedKelp();

        @Nullable Resource<Model> itemDriedKelpBlock();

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

        @Nullable Resource<Model> itemEndStoneBricks();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemEndermanSpawnEgg();

        @Nullable Resource<Model> itemEndermiteSpawnEgg();

        @Nullable Resource<Model> itemEvokerSpawnEgg();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireCoral();

        @Nullable Resource<Model> itemFireCoralBlock();

        @Nullable Resource<Model> itemFireCoralFan();

        @Nullable Resource<Model> itemFireCoralWallFan();

        @Nullable Resource<Model> itemFireworkRocket();

        @Nullable Resource<Model> itemFireworkStar();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGenerated();

        @Nullable Resource<Model> itemGhastSpawnEgg();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlisteringMelonSlice();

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

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGrass();

        @Nullable Resource<Model> itemGrassBlock();

        @Nullable Resource<Model> itemGrassPath();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayBanner();

        @Nullable Resource<Model> itemGrayBed();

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

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenConcrete();

        @Nullable Resource<Model> itemGreenConcretePowder();

        @Nullable Resource<Model> itemGreenGlazedTerracotta();

        @Nullable Resource<Model> itemGreenShulkerBox();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGreenTerracotta();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGuardianSpawnEgg();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeartOfTheSea();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHornCoral();

        @Nullable Resource<Model> itemHornCoralBlock();

        @Nullable Resource<Model> itemHornCoralFan();

        @Nullable Resource<Model> itemHornCoralWallFan();

        @Nullable Resource<Model> itemHorseSpawnEgg();

        @Nullable Resource<Model> itemHuskSpawnEgg();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemInfestedChiseledStoneBricks();

        @Nullable Resource<Model> itemInfestedCobblestone();

        @Nullable Resource<Model> itemInfestedCrackedStoneBricks();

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

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemJungleTrapdoor();

        @Nullable Resource<Model> itemJungleWood();

        @Nullable Resource<Model> itemKelp();

        @Nullable Resource<Model> itemKnowledgeBook();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisLazuli();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLargeFern();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLightBlueBanner();

        @Nullable Resource<Model> itemLightBlueBed();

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

        @Nullable Resource<Model> itemLilac();

        @Nullable Resource<Model> itemLilyPad();

        @Nullable Resource<Model> itemLimeBanner();

        @Nullable Resource<Model> itemLimeBed();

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

        @Nullable Resource<Model> itemMagentaBanner();

        @Nullable Resource<Model> itemMagentaBed();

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

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMelonSlice();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMooshroomSpawnEgg();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMossyCobblestoneWall();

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

        @Nullable Resource<Model> itemNetherBricks();

        @Nullable Resource<Model> itemNetherQuartzOre();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherWartBlock();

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

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemOakTrapdoor();

        @Nullable Resource<Model> itemOakWood();

        @Nullable Resource<Model> itemObserver();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOcelotSpawnEgg();

        @Nullable Resource<Model> itemOrangeBanner();

        @Nullable Resource<Model> itemOrangeBed();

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

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemParrotSpawnEgg();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPetrifiedOakSlab();

        @Nullable Resource<Model> itemPhantomMembrane();

        @Nullable Resource<Model> itemPhantomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemPinkBanner();

        @Nullable Resource<Model> itemPinkBed();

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

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPolarBearSpawnEgg();

        @Nullable Resource<Model> itemPolishedAndesite();

        @Nullable Resource<Model> itemPolishedDiorite();

        @Nullable Resource<Model> itemPolishedGranite();

        @Nullable Resource<Model> itemPoppedChorusFruit();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPotion();

        @Nullable Resource<Model> itemPoweredRail();

        @Nullable Resource<Model> itemPrismarine();

        @Nullable Resource<Model> itemPrismarineBrickSlab();

        @Nullable Resource<Model> itemPrismarineBrickStairs();

        @Nullable Resource<Model> itemPrismarineBricks();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPrismarineSlab();

        @Nullable Resource<Model> itemPrismarineStairs();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPufferfishBucket();

        @Nullable Resource<Model> itemPufferfishSpawnEgg();

        @Nullable Resource<Model> itemPumpkin();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleBanner();

        @Nullable Resource<Model> itemPurpleBed();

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

        @Nullable Resource<Model> itemQuartzPillar();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitSpawnEgg();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRedBanner();

        @Nullable Resource<Model> itemRedBed();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedConcrete();

        @Nullable Resource<Model> itemRedConcretePowder();

        @Nullable Resource<Model> itemRedGlazedTerracotta();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedNetherBricks();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedSandstone();

        @Nullable Resource<Model> itemRedSandstoneSlab();

        @Nullable Resource<Model> itemRedSandstoneStairs();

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

        @Nullable Resource<Model> itemRoseBush();

        @Nullable Resource<Model> itemRoseRed();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSalmonBucket();

        @Nullable Resource<Model> itemSalmonSpawnEgg();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemScute();

        @Nullable Resource<Model> itemSeaLantern();

        @Nullable Resource<Model> itemSeaPickle();

        @Nullable Resource<Model> itemSeagrass();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemSheepSpawnEgg();

        @Nullable Resource<Model> itemShield();

        @Nullable Resource<Model> itemShieldBlocking();

        @Nullable Resource<Model> itemShulkerBox();

        @Nullable Resource<Model> itemShulkerShell();

        @Nullable Resource<Model> itemShulkerSpawnEgg();

        @Nullable Resource<Model> itemSign();

        @Nullable Resource<Model> itemSilverfishSpawnEgg();

        @Nullable Resource<Model> itemSkeletonHorseSpawnEgg();

        @Nullable Resource<Model> itemSkeletonSkull();

        @Nullable Resource<Model> itemSkeletonSpawnEgg();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSlimeBlock();

        @Nullable Resource<Model> itemSlimeSpawnEgg();

        @Nullable Resource<Model> itemSmoothQuartz();

        @Nullable Resource<Model> itemSmoothRedSandstone();

        @Nullable Resource<Model> itemSmoothSandstone();

        @Nullable Resource<Model> itemSmoothStone();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowBlock();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSpawner();

        @Nullable Resource<Model> itemSpectralArrow();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSpiderSpawnEgg();

        @Nullable Resource<Model> itemSplashPotion();

        @Nullable Resource<Model> itemSponge();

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

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemSpruceTrapdoor();

        @Nullable Resource<Model> itemSpruceWood();

        @Nullable Resource<Model> itemSquidSpawnEgg();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneBricks();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSlab();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStraySpawnEgg();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStrippedAcaciaLog();

        @Nullable Resource<Model> itemStrippedAcaciaWood();

        @Nullable Resource<Model> itemStrippedBirchLog();

        @Nullable Resource<Model> itemStrippedBirchWood();

        @Nullable Resource<Model> itemStrippedDarkOakLog();

        @Nullable Resource<Model> itemStrippedDarkOakWood();

        @Nullable Resource<Model> itemStrippedJungleLog();

        @Nullable Resource<Model> itemStrippedJungleWood();

        @Nullable Resource<Model> itemStrippedOakLog();

        @Nullable Resource<Model> itemStrippedOakWood();

        @Nullable Resource<Model> itemStrippedSpruceLog();

        @Nullable Resource<Model> itemStrippedSpruceWood();

        @Nullable Resource<Model> itemStructureBlock();

        @Nullable Resource<Model> itemStructureVoid();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSugarCane();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTemplateBanner();

        @Nullable Resource<Model> itemTemplateBed();

        @Nullable Resource<Model> itemTemplateShulkerBox();

        @Nullable Resource<Model> itemTemplateSkull();

        @Nullable Resource<Model> itemTemplateSpawnEgg();

        @Nullable Resource<Model> itemTerracotta();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTotemOfUndying();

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

        @Nullable Resource<Model> itemTubeCoralWallFan();

        @Nullable Resource<Model> itemTurtleEgg();

        @Nullable Resource<Model> itemTurtleHelmet();

        @Nullable Resource<Model> itemTurtleSpawnEgg();

        @Nullable Resource<Model> itemVexSpawnEgg();

        @Nullable Resource<Model> itemVillagerSpawnEgg();

        @Nullable Resource<Model> itemVindicatorSpawnEgg();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWetSponge();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteBanner();

        @Nullable Resource<Model> itemWhiteBed();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteConcrete();

        @Nullable Resource<Model> itemWhiteConcretePowder();

        @Nullable Resource<Model> itemWhiteGlazedTerracotta();

        @Nullable Resource<Model> itemWhiteShulkerBox();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteTerracotta();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWitchSpawnEgg();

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

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowConcrete();

        @Nullable Resource<Model> itemYellowConcretePowder();

        @Nullable Resource<Model> itemYellowGlazedTerracotta();

        @Nullable Resource<Model> itemYellowShulkerBox();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemYellowTerracotta();

        @Nullable Resource<Model> itemYellowWool();

        @Nullable Resource<Model> itemZombieHead();

        @Nullable Resource<Model> itemZombieHorseSpawnEgg();

        @Nullable Resource<Model> itemZombiePigmanSpawnEgg();

        @Nullable Resource<Model> itemZombieSpawnEgg();

        @Nullable Resource<Model> itemZombieVillagerSpawnEgg();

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

        @Nullable Resource<Language> enUs();

        @Nullable Resource<Language> enp();

        @Nullable Resource<Language> enws();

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

        @Nullable Resource<Language> ksh();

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

        @Nullable Resource<Language> nuk();

        @Nullable Resource<Language> ocFr();

        @Nullable Resource<Language> ojCa();

        @Nullable Resource<Language> ovd();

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

        @Nullable Resource<Language> swg();

        @Nullable Resource<Language> sxu();

        @Nullable Resource<Language> szl();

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
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag carpets();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

    }

    @ApiStatus.NonExtendable
    interface ItemTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag carpets();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

    }

    @ApiStatus.NonExtendable
    interface FluidTags {

        @NotNull Feature.Tag lava();

        @NotNull Feature.Tag water();

    }

    @ApiStatus.NonExtendable
    interface BlockShapes extends Minecraft100Platform.BlockShapes {

        @Nullable Key<Key.BlockShape> interaction();

    }

    @ApiStatus.NonExtendable
    interface BiomeColors extends Minecraft100Platform.BiomeColors {

        @Nullable Key<Key.BiomeColor> waterFog();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @Nullable Color aquaText();

        @Nullable Color blackDye();

        @Nullable Color blackFirework();

        @Nullable Color blackText();

        @Nullable Color blueDye();

        @Nullable Color blueFirework();

        @Nullable Color blueText();

        @Nullable Color brownDye();

        @Nullable Color brownFirework();

        @Nullable Color cyanDye();

        @Nullable Color cyanFirework();

        @Nullable Color darkAquaText();

        @Nullable Color darkBlueText();

        @Nullable Color darkGrayText();

        @Nullable Color darkGreenText();

        @Nullable Color darkPurpleText();

        @Nullable Color darkRedText();

        @Nullable Color goldText();

        @Nullable Color grayDye();

        @Nullable Color grayFirework();

        @Nullable Color grayText();

        @Nullable Color greenDye();

        @Nullable Color greenFirework();

        @Nullable Color greenText();

        @Nullable Color lightBlueDye();

        @Nullable Color lightBlueFirework();

        @Nullable Color lightGrayDye();

        @Nullable Color lightGrayFirework();

        @Nullable Color lightPurpleText();

        @Nullable Color limeDye();

        @Nullable Color limeFirework();

        @Nullable Color magentaDye();

        @Nullable Color magentaFirework();

        @Nullable Color orangeDye();

        @Nullable Color orangeFirework();

        @Nullable Color pinkDye();

        @Nullable Color pinkFirework();

        @Nullable Color purpleDye();

        @Nullable Color purpleFirework();

        @Nullable Color redDye();

        @Nullable Color redFirework();

        @Nullable Color redText();

        @Nullable Color whiteDye();

        @Nullable Color whiteFirework();

        @Nullable Color whiteText();

        @Nullable Color yellowDye();

        @Nullable Color yellowFirework();

        @Nullable Color yellowText();

    }

}
