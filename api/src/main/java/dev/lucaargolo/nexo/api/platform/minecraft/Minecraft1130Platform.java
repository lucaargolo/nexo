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

    @NotNull Tags tags();

    @NotNull Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull SoundsItem item();

        @NotNull SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1120Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

        @NotNull Feature.Identity<LootBase> empty();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull PropertiesBlock block();

        @NotNull PropertiesFluid fluid();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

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

        @NotNull FluidTags fluid();

        @NotNull Minecraft100Platform.EntityTags entity();

        @NotNull Minecraft100Platform.RecipeTags recipe();

        @NotNull Minecraft100Platform.BiomeTags biome();

        @NotNull Minecraft100Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull BlockShapes blockShape();

        @NotNull Minecraft190Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft1120Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft190Platform.FluidSounds fluidSound();

        @NotNull Minecraft190Platform.SoundChannels soundChannel();

        @NotNull BiomeColors biomeColor();

        @NotNull Minecraft172Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft180Platform.RenderLayers renderLayer();

        @NotNull Minecraft190Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull ColorsDye dye();

        @NotNull ColorsFirework firework();

        @NotNull ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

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
    interface SoundsAmbient extends Minecraft100Platform.SoundsAmbient {

        @NotNull Feature.Identity<SoundBase> underwaterEnter();

        @NotNull Feature.Identity<SoundBase> underwaterExit();

        @NotNull Feature.Identity<SoundBase> underwaterLoop();

        @NotNull Feature.Identity<SoundBase> underwaterLoopAdditions();

        @NotNull Feature.Identity<SoundBase> underwaterLoopAdditionsRare();

        @NotNull Feature.Identity<SoundBase> underwaterLoopAdditionsUltraRare();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1120Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> beaconActivate();

        @NotNull Feature.Identity<SoundBase> beaconAmbient();

        @NotNull Feature.Identity<SoundBase> beaconDeactivate();

        @NotNull Feature.Identity<SoundBase> beaconPowerSelect();

        @NotNull Feature.Identity<SoundBase> bubbleColumnBubblePop();

        @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsAmbient();

        @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsInside();

        @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolAmbient();

        @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolInside();

        @NotNull Feature.Identity<SoundBase> conduitActivate();

        @NotNull Feature.Identity<SoundBase> conduitAmbient();

        @NotNull Feature.Identity<SoundBase> conduitAmbientShort();

        @NotNull Feature.Identity<SoundBase> conduitAttackTarget();

        @NotNull Feature.Identity<SoundBase> conduitDeactivate();

        @NotNull Feature.Identity<SoundBase> coralBlockBreak();

        @NotNull Feature.Identity<SoundBase> coralBlockFall();

        @NotNull Feature.Identity<SoundBase> coralBlockHit();

        @NotNull Feature.Identity<SoundBase> coralBlockPlace();

        @NotNull Feature.Identity<SoundBase> coralBlockStep();

        @NotNull Feature.Identity<SoundBase> pumpkinCarve();

        @NotNull Feature.Identity<SoundBase> wetGrassBreak();

        @NotNull Feature.Identity<SoundBase> wetGrassFall();

        @NotNull Feature.Identity<SoundBase> wetGrassHit();

        @NotNull Feature.Identity<SoundBase> wetGrassPlace();

        @NotNull Feature.Identity<SoundBase> wetGrassStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity {

        @NotNull Feature.Identity<SoundBase> armorStandBreak();

        @NotNull Feature.Identity<SoundBase> armorStandFall();

        @NotNull Feature.Identity<SoundBase> armorStandHit();

        @NotNull Feature.Identity<SoundBase> armorStandPlace();

        @NotNull Feature.Identity<SoundBase> arrowHit();

        @NotNull Feature.Identity<SoundBase> arrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> arrowShoot();

        @NotNull Feature.Identity<SoundBase> batAmbient();

        @NotNull Feature.Identity<SoundBase> batDeath();

        @NotNull Feature.Identity<SoundBase> batHurt();

        @NotNull Feature.Identity<SoundBase> batLoop();

        @NotNull Feature.Identity<SoundBase> batTakeoff();

        @NotNull Feature.Identity<SoundBase> blazeAmbient();

        @NotNull Feature.Identity<SoundBase> blazeBurn();

        @NotNull Feature.Identity<SoundBase> blazeDeath();

        @NotNull Feature.Identity<SoundBase> blazeHurt();

        @NotNull Feature.Identity<SoundBase> blazeShoot();

        @NotNull Feature.Identity<SoundBase> boatPaddleLand();

        @NotNull Feature.Identity<SoundBase> boatPaddleWater();

        @NotNull Feature.Identity<SoundBase> catAmbient();

        @NotNull Feature.Identity<SoundBase> catDeath();

        @NotNull Feature.Identity<SoundBase> catHiss();

        @NotNull Feature.Identity<SoundBase> catHurt();

        @NotNull Feature.Identity<SoundBase> catPurr();

        @NotNull Feature.Identity<SoundBase> catPurreow();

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

        @NotNull Feature.Identity<SoundBase> donkeyHurt();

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

        @NotNull Feature.Identity<SoundBase> guardianAmbient();

        @NotNull Feature.Identity<SoundBase> guardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> guardianAttack();

        @NotNull Feature.Identity<SoundBase> guardianDeath();

        @NotNull Feature.Identity<SoundBase> guardianDeathLand();

        @NotNull Feature.Identity<SoundBase> guardianFlop();

        @NotNull Feature.Identity<SoundBase> guardianHurt();

        @NotNull Feature.Identity<SoundBase> guardianHurtLand();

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

        @NotNull Feature.Identity<SoundBase> ironGolemDeath();

        @NotNull Feature.Identity<SoundBase> ironGolemHurt();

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

        @NotNull Feature.Identity<SoundBase> minecartRiding();

        @NotNull Feature.Identity<SoundBase> mooshroomShear();

        @NotNull Feature.Identity<SoundBase> muleAmbient();

        @NotNull Feature.Identity<SoundBase> muleChest();

        @NotNull Feature.Identity<SoundBase> muleDeath();

        @NotNull Feature.Identity<SoundBase> muleHurt();

        @NotNull Feature.Identity<SoundBase> paintingBreak();

        @NotNull Feature.Identity<SoundBase> paintingPlace();

        @NotNull Feature.Identity<SoundBase> parrotAmbient();

        @NotNull Feature.Identity<SoundBase> parrotDeath();

        @NotNull Feature.Identity<SoundBase> parrotEat();

        @NotNull Feature.Identity<SoundBase> parrotFly();

        @NotNull Feature.Identity<SoundBase> parrotHurt();

        @NotNull Feature.Identity<SoundBase> parrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> parrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> parrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> parrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> parrotImitateEnderman();

        @NotNull Feature.Identity<SoundBase> parrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> parrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> parrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> parrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> parrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> parrotImitatePolarBear();

        @NotNull Feature.Identity<SoundBase> parrotImitateShulker();

        @NotNull Feature.Identity<SoundBase> parrotImitateSilverfish();

        @NotNull Feature.Identity<SoundBase> parrotImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> parrotImitateSlime();

        @NotNull Feature.Identity<SoundBase> parrotImitateSpider();

        @NotNull Feature.Identity<SoundBase> parrotImitateStray();

        @NotNull Feature.Identity<SoundBase> parrotImitateVex();

        @NotNull Feature.Identity<SoundBase> parrotImitateVindicator();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitch();

        @NotNull Feature.Identity<SoundBase> parrotImitateWither();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> parrotImitateWolf();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombie();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombiePigman();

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

        @NotNull Feature.Identity<SoundBase> playerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> playerLevelup();

        @NotNull Feature.Identity<SoundBase> playerSmallFall();

        @NotNull Feature.Identity<SoundBase> playerSplash();

        @NotNull Feature.Identity<SoundBase> playerSplashHighSpeed();

        @NotNull Feature.Identity<SoundBase> playerSwim();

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

        @NotNull Feature.Identity<SoundBase> snowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> snowGolemDeath();

        @NotNull Feature.Identity<SoundBase> snowGolemHurt();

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

        @NotNull Feature.Identity<SoundBase> villagerDeath();

        @NotNull Feature.Identity<SoundBase> villagerHurt();

        @NotNull Feature.Identity<SoundBase> villagerNo();

        @NotNull Feature.Identity<SoundBase> villagerTrade();

        @NotNull Feature.Identity<SoundBase> villagerYes();

        @NotNull Feature.Identity<SoundBase> vindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> vindicatorDeath();

        @NotNull Feature.Identity<SoundBase> vindicatorHurt();

        @NotNull Feature.Identity<SoundBase> witchAmbient();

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

        @NotNull Feature.Identity<SoundBase> zombiePigmanAmbient();

        @NotNull Feature.Identity<SoundBase> zombiePigmanAngry();

        @NotNull Feature.Identity<SoundBase> zombiePigmanDeath();

        @NotNull Feature.Identity<SoundBase> zombiePigmanHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> zombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> zombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> zombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> zombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft1110Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> axeStrip();

        @NotNull Feature.Identity<SoundBase> bucketEmptyFish();

        @NotNull Feature.Identity<SoundBase> bucketFillFish();

        @NotNull Feature.Identity<SoundBase> tridentHit();

        @NotNull Feature.Identity<SoundBase> tridentHitGround();

        @NotNull Feature.Identity<SoundBase> tridentReturn();

        @NotNull Feature.Identity<SoundBase> tridentRiptide1();

        @NotNull Feature.Identity<SoundBase> tridentRiptide2();

        @NotNull Feature.Identity<SoundBase> tridentRiptide3();

        @NotNull Feature.Identity<SoundBase> tridentThrow();

        @NotNull Feature.Identity<SoundBase> tridentThunder();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusic {

        @NotNull Feature.Identity<SoundBase> creative();

        @NotNull Feature.Identity<SoundBase> credits();

        @NotNull Feature.Identity<SoundBase> dragon();

        @NotNull Feature.Identity<SoundBase> end();

        @NotNull Feature.Identity<SoundBase> game();

        @NotNull Feature.Identity<SoundBase> menu();

        @NotNull Feature.Identity<SoundBase> nether();

        @NotNull Feature.Identity<SoundBase> underWater();

    }

    @ApiStatus.NonExtendable
    interface Particles {

        @NotNull Feature.Identity<ParticleBase> ambientEntityEffect();

        @NotNull Feature.Identity<ParticleBase> angryVillager();

        @NotNull Feature.Identity<ParticleBase> barrier();

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> bubble();

        @NotNull Feature.Identity<ParticleBase> bubbleColumnUp();

        @NotNull Feature.Identity<ParticleBase> bubblePop();

        @NotNull Feature.Identity<ParticleBase> cloud();

        @NotNull Feature.Identity<ParticleBase> crit();

        @NotNull Feature.Identity<ParticleBase> currentDown();

        @NotNull Feature.Identity<ParticleBase> damageIndicator();

        @NotNull Feature.Identity<ParticleBase> dolphin();

        @NotNull Feature.Identity<ParticleBase> dragonBreath();

        @NotNull Feature.Identity<ParticleBase> drippingLava();

        @NotNull Feature.Identity<ParticleBase> drippingWater();

        @NotNull Feature.Identity<ParticleBase> dust();

        @NotNull Feature.Identity<ParticleBase> effect();

        @NotNull Feature.Identity<ParticleBase> elderGuardian();

        @NotNull Feature.Identity<ParticleBase> enchant();

        @NotNull Feature.Identity<ParticleBase> enchantedHit();

        @NotNull Feature.Identity<ParticleBase> endRod();

        @NotNull Feature.Identity<ParticleBase> entityEffect();

        @NotNull Feature.Identity<ParticleBase> explosion();

        @NotNull Feature.Identity<ParticleBase> explosionEmitter();

        @NotNull Feature.Identity<ParticleBase> fallingDust();

        @NotNull Feature.Identity<ParticleBase> firework();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> flame();

        @NotNull Feature.Identity<ParticleBase> happyVillager();

        @NotNull Feature.Identity<ParticleBase> heart();

        @NotNull Feature.Identity<ParticleBase> instantEffect();

        @NotNull Feature.Identity<ParticleBase> item();

        @NotNull Feature.Identity<ParticleBase> itemSlime();

        @NotNull Feature.Identity<ParticleBase> itemSnowball();

        @NotNull Feature.Identity<ParticleBase> largeSmoke();

        @NotNull Feature.Identity<ParticleBase> lava();

        @NotNull Feature.Identity<ParticleBase> mycelium();

        @NotNull Feature.Identity<ParticleBase> nautilus();

        @NotNull Feature.Identity<ParticleBase> note();

        @NotNull Feature.Identity<ParticleBase> poof();

        @NotNull Feature.Identity<ParticleBase> portal();

        @NotNull Feature.Identity<ParticleBase> rain();

        @NotNull Feature.Identity<ParticleBase> smoke();

        @NotNull Feature.Identity<ParticleBase> spit();

        @NotNull Feature.Identity<ParticleBase> splash();

        @NotNull Feature.Identity<ParticleBase> squidInk();

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

        @NotNull Feature.Identity<ParticleBase> totemOfUndying();

        @NotNull Feature.Identity<ParticleBase> underwater();

        @NotNull Feature.Identity<ParticleBase> witch();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock {

        @NotNull Feature.Identity<LootBase> acaciaButton();

        @NotNull Feature.Identity<LootBase> acaciaDoor();

        @NotNull Feature.Identity<LootBase> acaciaFence();

        @NotNull Feature.Identity<LootBase> acaciaFenceGate();

        @NotNull Feature.Identity<LootBase> acaciaLeaves();

        @NotNull Feature.Identity<LootBase> acaciaLog();

        @NotNull Feature.Identity<LootBase> acaciaPlanks();

        @NotNull Feature.Identity<LootBase> acaciaPressurePlate();

        @NotNull Feature.Identity<LootBase> acaciaSapling();

        @NotNull Feature.Identity<LootBase> acaciaSlab();

        @NotNull Feature.Identity<LootBase> acaciaStairs();

        @NotNull Feature.Identity<LootBase> acaciaTrapdoor();

        @NotNull Feature.Identity<LootBase> acaciaWood();

        @NotNull Feature.Identity<LootBase> activatorRail();

        @NotNull Feature.Identity<LootBase> air();

        @NotNull Feature.Identity<LootBase> allium();

        @NotNull Feature.Identity<LootBase> andesite();

        @NotNull Feature.Identity<LootBase> anvil();

        @NotNull Feature.Identity<LootBase> attachedMelonStem();

        @NotNull Feature.Identity<LootBase> attachedPumpkinStem();

        @NotNull Feature.Identity<LootBase> azureBluet();

        @NotNull Feature.Identity<LootBase> barrier();

        @NotNull Feature.Identity<LootBase> beacon();

        @NotNull Feature.Identity<LootBase> bedrock();

        @NotNull Feature.Identity<LootBase> beetroots();

        @NotNull Feature.Identity<LootBase> birchButton();

        @NotNull Feature.Identity<LootBase> birchDoor();

        @NotNull Feature.Identity<LootBase> birchFence();

        @NotNull Feature.Identity<LootBase> birchFenceGate();

        @NotNull Feature.Identity<LootBase> birchLeaves();

        @NotNull Feature.Identity<LootBase> birchLog();

        @NotNull Feature.Identity<LootBase> birchPlanks();

        @NotNull Feature.Identity<LootBase> birchPressurePlate();

        @NotNull Feature.Identity<LootBase> birchSapling();

        @NotNull Feature.Identity<LootBase> birchSlab();

        @NotNull Feature.Identity<LootBase> birchStairs();

        @NotNull Feature.Identity<LootBase> birchTrapdoor();

        @NotNull Feature.Identity<LootBase> birchWood();

        @NotNull Feature.Identity<LootBase> blackBanner();

        @NotNull Feature.Identity<LootBase> blackBed();

        @NotNull Feature.Identity<LootBase> blackCarpet();

        @NotNull Feature.Identity<LootBase> blackConcrete();

        @NotNull Feature.Identity<LootBase> blackConcretePowder();

        @NotNull Feature.Identity<LootBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blackShulkerBox();

        @NotNull Feature.Identity<LootBase> blackStainedGlass();

        @NotNull Feature.Identity<LootBase> blackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blackTerracotta();

        @NotNull Feature.Identity<LootBase> blackWallBanner();

        @NotNull Feature.Identity<LootBase> blackWool();

        @NotNull Feature.Identity<LootBase> blueBanner();

        @NotNull Feature.Identity<LootBase> blueBed();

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

        @NotNull Feature.Identity<LootBase> blueWallBanner();

        @NotNull Feature.Identity<LootBase> blueWool();

        @NotNull Feature.Identity<LootBase> boneBlock();

        @NotNull Feature.Identity<LootBase> bookshelf();

        @NotNull Feature.Identity<LootBase> brainCoral();

        @NotNull Feature.Identity<LootBase> brainCoralBlock();

        @NotNull Feature.Identity<LootBase> brainCoralFan();

        @NotNull Feature.Identity<LootBase> brainCoralWallFan();

        @NotNull Feature.Identity<LootBase> brewingStand();

        @NotNull Feature.Identity<LootBase> brickSlab();

        @NotNull Feature.Identity<LootBase> brickStairs();

        @NotNull Feature.Identity<LootBase> bricks();

        @NotNull Feature.Identity<LootBase> brownBanner();

        @NotNull Feature.Identity<LootBase> brownBed();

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

        @NotNull Feature.Identity<LootBase> brownWallBanner();

        @NotNull Feature.Identity<LootBase> brownWool();

        @NotNull Feature.Identity<LootBase> bubbleColumn();

        @NotNull Feature.Identity<LootBase> bubbleCoral();

        @NotNull Feature.Identity<LootBase> bubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> bubbleCoralFan();

        @NotNull Feature.Identity<LootBase> bubbleCoralWallFan();

        @NotNull Feature.Identity<LootBase> cactus();

        @NotNull Feature.Identity<LootBase> cake();

        @NotNull Feature.Identity<LootBase> carrots();

        @NotNull Feature.Identity<LootBase> carvedPumpkin();

        @NotNull Feature.Identity<LootBase> cauldron();

        @NotNull Feature.Identity<LootBase> caveAir();

        @NotNull Feature.Identity<LootBase> chainCommandBlock();

        @NotNull Feature.Identity<LootBase> chest();

        @NotNull Feature.Identity<LootBase> chippedAnvil();

        @NotNull Feature.Identity<LootBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> chiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> chiseledSandstone();

        @NotNull Feature.Identity<LootBase> chiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> chorusFlower();

        @NotNull Feature.Identity<LootBase> chorusPlant();

        @NotNull Feature.Identity<LootBase> clay();

        @NotNull Feature.Identity<LootBase> coalBlock();

        @NotNull Feature.Identity<LootBase> coalOre();

        @NotNull Feature.Identity<LootBase> coarseDirt();

        @NotNull Feature.Identity<LootBase> cobblestone();

        @NotNull Feature.Identity<LootBase> cobblestoneSlab();

        @NotNull Feature.Identity<LootBase> cobblestoneStairs();

        @NotNull Feature.Identity<LootBase> cobblestoneWall();

        @NotNull Feature.Identity<LootBase> cobweb();

        @NotNull Feature.Identity<LootBase> cocoa();

        @NotNull Feature.Identity<LootBase> commandBlock();

        @NotNull Feature.Identity<LootBase> comparator();

        @NotNull Feature.Identity<LootBase> conduit();

        @NotNull Feature.Identity<LootBase> crackedStoneBricks();

        @NotNull Feature.Identity<LootBase> craftingTable();

        @NotNull Feature.Identity<LootBase> creeperHead();

        @NotNull Feature.Identity<LootBase> creeperWallHead();

        @NotNull Feature.Identity<LootBase> cutRedSandstone();

        @NotNull Feature.Identity<LootBase> cutSandstone();

        @NotNull Feature.Identity<LootBase> cyanBanner();

        @NotNull Feature.Identity<LootBase> cyanBed();

        @NotNull Feature.Identity<LootBase> cyanCarpet();

        @NotNull Feature.Identity<LootBase> cyanConcrete();

        @NotNull Feature.Identity<LootBase> cyanConcretePowder();

        @NotNull Feature.Identity<LootBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> cyanShulkerBox();

        @NotNull Feature.Identity<LootBase> cyanStainedGlass();

        @NotNull Feature.Identity<LootBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> cyanTerracotta();

        @NotNull Feature.Identity<LootBase> cyanWallBanner();

        @NotNull Feature.Identity<LootBase> cyanWool();

        @NotNull Feature.Identity<LootBase> damagedAnvil();

        @NotNull Feature.Identity<LootBase> dandelion();

        @NotNull Feature.Identity<LootBase> darkOakButton();

        @NotNull Feature.Identity<LootBase> darkOakDoor();

        @NotNull Feature.Identity<LootBase> darkOakFence();

        @NotNull Feature.Identity<LootBase> darkOakFenceGate();

        @NotNull Feature.Identity<LootBase> darkOakLeaves();

        @NotNull Feature.Identity<LootBase> darkOakLog();

        @NotNull Feature.Identity<LootBase> darkOakPlanks();

        @NotNull Feature.Identity<LootBase> darkOakPressurePlate();

        @NotNull Feature.Identity<LootBase> darkOakSapling();

        @NotNull Feature.Identity<LootBase> darkOakSlab();

        @NotNull Feature.Identity<LootBase> darkOakStairs();

        @NotNull Feature.Identity<LootBase> darkOakTrapdoor();

        @NotNull Feature.Identity<LootBase> darkOakWood();

        @NotNull Feature.Identity<LootBase> darkPrismarine();

        @NotNull Feature.Identity<LootBase> darkPrismarineSlab();

        @NotNull Feature.Identity<LootBase> darkPrismarineStairs();

        @NotNull Feature.Identity<LootBase> daylightDetector();

        @NotNull Feature.Identity<LootBase> deadBrainCoralBlock();

        @NotNull Feature.Identity<LootBase> deadBrainCoralFan();

        @NotNull Feature.Identity<LootBase> deadBrainCoralWallFan();

        @NotNull Feature.Identity<LootBase> deadBubbleCoralBlock();

        @NotNull Feature.Identity<LootBase> deadBubbleCoralFan();

        @NotNull Feature.Identity<LootBase> deadBubbleCoralWallFan();

        @NotNull Feature.Identity<LootBase> deadBush();

        @NotNull Feature.Identity<LootBase> deadFireCoralBlock();

        @NotNull Feature.Identity<LootBase> deadFireCoralFan();

        @NotNull Feature.Identity<LootBase> deadFireCoralWallFan();

        @NotNull Feature.Identity<LootBase> deadHornCoralBlock();

        @NotNull Feature.Identity<LootBase> deadHornCoralFan();

        @NotNull Feature.Identity<LootBase> deadHornCoralWallFan();

        @NotNull Feature.Identity<LootBase> deadTubeCoralBlock();

        @NotNull Feature.Identity<LootBase> deadTubeCoralFan();

        @NotNull Feature.Identity<LootBase> deadTubeCoralWallFan();

        @NotNull Feature.Identity<LootBase> detectorRail();

        @NotNull Feature.Identity<LootBase> diamondBlock();

        @NotNull Feature.Identity<LootBase> diamondOre();

        @NotNull Feature.Identity<LootBase> diorite();

        @NotNull Feature.Identity<LootBase> dirt();

        @NotNull Feature.Identity<LootBase> dispenser();

        @NotNull Feature.Identity<LootBase> dragonEgg();

        @NotNull Feature.Identity<LootBase> dragonHead();

        @NotNull Feature.Identity<LootBase> dragonWallHead();

        @NotNull Feature.Identity<LootBase> driedKelpBlock();

        @NotNull Feature.Identity<LootBase> dropper();

        @NotNull Feature.Identity<LootBase> emeraldBlock();

        @NotNull Feature.Identity<LootBase> emeraldOre();

        @NotNull Feature.Identity<LootBase> enchantingTable();

        @NotNull Feature.Identity<LootBase> endGateway();

        @NotNull Feature.Identity<LootBase> endPortal();

        @NotNull Feature.Identity<LootBase> endPortalFrame();

        @NotNull Feature.Identity<LootBase> endRod();

        @NotNull Feature.Identity<LootBase> endStone();

        @NotNull Feature.Identity<LootBase> endStoneBricks();

        @NotNull Feature.Identity<LootBase> enderChest();

        @NotNull Feature.Identity<LootBase> farmland();

        @NotNull Feature.Identity<LootBase> fern();

        @NotNull Feature.Identity<LootBase> fire();

        @NotNull Feature.Identity<LootBase> fireCoral();

        @NotNull Feature.Identity<LootBase> fireCoralBlock();

        @NotNull Feature.Identity<LootBase> fireCoralFan();

        @NotNull Feature.Identity<LootBase> fireCoralWallFan();

        @NotNull Feature.Identity<LootBase> flowerPot();

        @NotNull Feature.Identity<LootBase> frostedIce();

        @NotNull Feature.Identity<LootBase> furnace();

        @NotNull Feature.Identity<LootBase> glass();

        @NotNull Feature.Identity<LootBase> glassPane();

        @NotNull Feature.Identity<LootBase> glowstone();

        @NotNull Feature.Identity<LootBase> goldBlock();

        @NotNull Feature.Identity<LootBase> goldOre();

        @NotNull Feature.Identity<LootBase> granite();

        @NotNull Feature.Identity<LootBase> grass();

        @NotNull Feature.Identity<LootBase> grassBlock();

        @NotNull Feature.Identity<LootBase> grassPath();

        @NotNull Feature.Identity<LootBase> gravel();

        @NotNull Feature.Identity<LootBase> grayBanner();

        @NotNull Feature.Identity<LootBase> grayBed();

        @NotNull Feature.Identity<LootBase> grayCarpet();

        @NotNull Feature.Identity<LootBase> grayConcrete();

        @NotNull Feature.Identity<LootBase> grayConcretePowder();

        @NotNull Feature.Identity<LootBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> grayShulkerBox();

        @NotNull Feature.Identity<LootBase> grayStainedGlass();

        @NotNull Feature.Identity<LootBase> grayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> grayTerracotta();

        @NotNull Feature.Identity<LootBase> grayWallBanner();

        @NotNull Feature.Identity<LootBase> grayWool();

        @NotNull Feature.Identity<LootBase> greenBanner();

        @NotNull Feature.Identity<LootBase> greenBed();

        @NotNull Feature.Identity<LootBase> greenCarpet();

        @NotNull Feature.Identity<LootBase> greenConcrete();

        @NotNull Feature.Identity<LootBase> greenConcretePowder();

        @NotNull Feature.Identity<LootBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> greenShulkerBox();

        @NotNull Feature.Identity<LootBase> greenStainedGlass();

        @NotNull Feature.Identity<LootBase> greenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> greenTerracotta();

        @NotNull Feature.Identity<LootBase> greenWallBanner();

        @NotNull Feature.Identity<LootBase> greenWool();

        @NotNull Feature.Identity<LootBase> hayBlock();

        @NotNull Feature.Identity<LootBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> hopper();

        @NotNull Feature.Identity<LootBase> hornCoral();

        @NotNull Feature.Identity<LootBase> hornCoralBlock();

        @NotNull Feature.Identity<LootBase> hornCoralFan();

        @NotNull Feature.Identity<LootBase> hornCoralWallFan();

        @NotNull Feature.Identity<LootBase> ice();

        @NotNull Feature.Identity<LootBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedCobblestone();

        @NotNull Feature.Identity<LootBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedStone();

        @NotNull Feature.Identity<LootBase> infestedStoneBricks();

        @NotNull Feature.Identity<LootBase> ironBars();

        @NotNull Feature.Identity<LootBase> ironBlock();

        @NotNull Feature.Identity<LootBase> ironDoor();

        @NotNull Feature.Identity<LootBase> ironOre();

        @NotNull Feature.Identity<LootBase> ironTrapdoor();

        @NotNull Feature.Identity<LootBase> jackOLantern();

        @NotNull Feature.Identity<LootBase> jukebox();

        @NotNull Feature.Identity<LootBase> jungleButton();

        @NotNull Feature.Identity<LootBase> jungleDoor();

        @NotNull Feature.Identity<LootBase> jungleFence();

        @NotNull Feature.Identity<LootBase> jungleFenceGate();

        @NotNull Feature.Identity<LootBase> jungleLeaves();

        @NotNull Feature.Identity<LootBase> jungleLog();

        @NotNull Feature.Identity<LootBase> junglePlanks();

        @NotNull Feature.Identity<LootBase> junglePressurePlate();

        @NotNull Feature.Identity<LootBase> jungleSapling();

        @NotNull Feature.Identity<LootBase> jungleSlab();

        @NotNull Feature.Identity<LootBase> jungleStairs();

        @NotNull Feature.Identity<LootBase> jungleTrapdoor();

        @NotNull Feature.Identity<LootBase> jungleWood();

        @NotNull Feature.Identity<LootBase> kelp();

        @NotNull Feature.Identity<LootBase> kelpPlant();

        @NotNull Feature.Identity<LootBase> ladder();

        @NotNull Feature.Identity<LootBase> lapisBlock();

        @NotNull Feature.Identity<LootBase> lapisOre();

        @NotNull Feature.Identity<LootBase> largeFern();

        @NotNull Feature.Identity<LootBase> lava();

        @NotNull Feature.Identity<LootBase> lever();

        @NotNull Feature.Identity<LootBase> lightBlueBanner();

        @NotNull Feature.Identity<LootBase> lightBlueBed();

        @NotNull Feature.Identity<LootBase> lightBlueCarpet();

        @NotNull Feature.Identity<LootBase> lightBlueConcrete();

        @NotNull Feature.Identity<LootBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> lightBlueWallBanner();

        @NotNull Feature.Identity<LootBase> lightBlueWool();

        @NotNull Feature.Identity<LootBase> lightGrayBanner();

        @NotNull Feature.Identity<LootBase> lightGrayBed();

        @NotNull Feature.Identity<LootBase> lightGrayCarpet();

        @NotNull Feature.Identity<LootBase> lightGrayConcrete();

        @NotNull Feature.Identity<LootBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayShulkerBox();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayWallBanner();

        @NotNull Feature.Identity<LootBase> lightGrayWool();

        @NotNull Feature.Identity<LootBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> lilac();

        @NotNull Feature.Identity<LootBase> lilyPad();

        @NotNull Feature.Identity<LootBase> limeBanner();

        @NotNull Feature.Identity<LootBase> limeBed();

        @NotNull Feature.Identity<LootBase> limeCarpet();

        @NotNull Feature.Identity<LootBase> limeConcrete();

        @NotNull Feature.Identity<LootBase> limeConcretePowder();

        @NotNull Feature.Identity<LootBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> limeShulkerBox();

        @NotNull Feature.Identity<LootBase> limeStainedGlass();

        @NotNull Feature.Identity<LootBase> limeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> limeTerracotta();

        @NotNull Feature.Identity<LootBase> limeWallBanner();

        @NotNull Feature.Identity<LootBase> limeWool();

        @NotNull Feature.Identity<LootBase> magentaBanner();

        @NotNull Feature.Identity<LootBase> magentaBed();

        @NotNull Feature.Identity<LootBase> magentaCarpet();

        @NotNull Feature.Identity<LootBase> magentaConcrete();

        @NotNull Feature.Identity<LootBase> magentaConcretePowder();

        @NotNull Feature.Identity<LootBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> magentaShulkerBox();

        @NotNull Feature.Identity<LootBase> magentaStainedGlass();

        @NotNull Feature.Identity<LootBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> magentaTerracotta();

        @NotNull Feature.Identity<LootBase> magentaWallBanner();

        @NotNull Feature.Identity<LootBase> magentaWool();

        @NotNull Feature.Identity<LootBase> magmaBlock();

        @NotNull Feature.Identity<LootBase> melon();

        @NotNull Feature.Identity<LootBase> melonStem();

        @NotNull Feature.Identity<LootBase> mossyCobblestone();

        @NotNull Feature.Identity<LootBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> mossyStoneBricks();

        @NotNull Feature.Identity<LootBase> movingPiston();

        @NotNull Feature.Identity<LootBase> mushroomStem();

        @NotNull Feature.Identity<LootBase> mycelium();

        @NotNull Feature.Identity<LootBase> netherBrickFence();

        @NotNull Feature.Identity<LootBase> netherBrickSlab();

        @NotNull Feature.Identity<LootBase> netherBrickStairs();

        @NotNull Feature.Identity<LootBase> netherBricks();

        @NotNull Feature.Identity<LootBase> netherPortal();

        @NotNull Feature.Identity<LootBase> netherQuartzOre();

        @NotNull Feature.Identity<LootBase> netherWart();

        @NotNull Feature.Identity<LootBase> netherWartBlock();

        @NotNull Feature.Identity<LootBase> netherrack();

        @NotNull Feature.Identity<LootBase> noteBlock();

        @NotNull Feature.Identity<LootBase> oakButton();

        @NotNull Feature.Identity<LootBase> oakDoor();

        @NotNull Feature.Identity<LootBase> oakFence();

        @NotNull Feature.Identity<LootBase> oakFenceGate();

        @NotNull Feature.Identity<LootBase> oakLeaves();

        @NotNull Feature.Identity<LootBase> oakLog();

        @NotNull Feature.Identity<LootBase> oakPlanks();

        @NotNull Feature.Identity<LootBase> oakPressurePlate();

        @NotNull Feature.Identity<LootBase> oakSapling();

        @NotNull Feature.Identity<LootBase> oakSlab();

        @NotNull Feature.Identity<LootBase> oakStairs();

        @NotNull Feature.Identity<LootBase> oakTrapdoor();

        @NotNull Feature.Identity<LootBase> oakWood();

        @NotNull Feature.Identity<LootBase> observer();

        @NotNull Feature.Identity<LootBase> obsidian();

        @NotNull Feature.Identity<LootBase> orangeBanner();

        @NotNull Feature.Identity<LootBase> orangeBed();

        @NotNull Feature.Identity<LootBase> orangeCarpet();

        @NotNull Feature.Identity<LootBase> orangeConcrete();

        @NotNull Feature.Identity<LootBase> orangeConcretePowder();

        @NotNull Feature.Identity<LootBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> orangeShulkerBox();

        @NotNull Feature.Identity<LootBase> orangeStainedGlass();

        @NotNull Feature.Identity<LootBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> orangeTerracotta();

        @NotNull Feature.Identity<LootBase> orangeTulip();

        @NotNull Feature.Identity<LootBase> orangeWallBanner();

        @NotNull Feature.Identity<LootBase> orangeWool();

        @NotNull Feature.Identity<LootBase> oxeyeDaisy();

        @NotNull Feature.Identity<LootBase> packedIce();

        @NotNull Feature.Identity<LootBase> peony();

        @NotNull Feature.Identity<LootBase> petrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> pinkBanner();

        @NotNull Feature.Identity<LootBase> pinkBed();

        @NotNull Feature.Identity<LootBase> pinkCarpet();

        @NotNull Feature.Identity<LootBase> pinkConcrete();

        @NotNull Feature.Identity<LootBase> pinkConcretePowder();

        @NotNull Feature.Identity<LootBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> pinkShulkerBox();

        @NotNull Feature.Identity<LootBase> pinkStainedGlass();

        @NotNull Feature.Identity<LootBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> pinkTerracotta();

        @NotNull Feature.Identity<LootBase> pinkTulip();

        @NotNull Feature.Identity<LootBase> pinkWallBanner();

        @NotNull Feature.Identity<LootBase> pinkWool();

        @NotNull Feature.Identity<LootBase> piston();

        @NotNull Feature.Identity<LootBase> pistonHead();

        @NotNull Feature.Identity<LootBase> playerHead();

        @NotNull Feature.Identity<LootBase> playerWallHead();

        @NotNull Feature.Identity<LootBase> podzol();

        @NotNull Feature.Identity<LootBase> polishedAndesite();

        @NotNull Feature.Identity<LootBase> polishedDiorite();

        @NotNull Feature.Identity<LootBase> polishedGranite();

        @NotNull Feature.Identity<LootBase> poppy();

        @NotNull Feature.Identity<LootBase> potatoes();

        @NotNull Feature.Identity<LootBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> pottedAllium();

        @NotNull Feature.Identity<LootBase> pottedAzureBluet();

        @NotNull Feature.Identity<LootBase> pottedBirchSapling();

        @NotNull Feature.Identity<LootBase> pottedBlueOrchid();

        @NotNull Feature.Identity<LootBase> pottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> pottedCactus();

        @NotNull Feature.Identity<LootBase> pottedDandelion();

        @NotNull Feature.Identity<LootBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> pottedDeadBush();

        @NotNull Feature.Identity<LootBase> pottedFern();

        @NotNull Feature.Identity<LootBase> pottedJungleSapling();

        @NotNull Feature.Identity<LootBase> pottedOakSapling();

        @NotNull Feature.Identity<LootBase> pottedOrangeTulip();

        @NotNull Feature.Identity<LootBase> pottedOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> pottedPinkTulip();

        @NotNull Feature.Identity<LootBase> pottedPoppy();

        @NotNull Feature.Identity<LootBase> pottedRedMushroom();

        @NotNull Feature.Identity<LootBase> pottedRedTulip();

        @NotNull Feature.Identity<LootBase> pottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> pottedWhiteTulip();

        @NotNull Feature.Identity<LootBase> poweredRail();

        @NotNull Feature.Identity<LootBase> prismarine();

        @NotNull Feature.Identity<LootBase> prismarineBrickSlab();

        @NotNull Feature.Identity<LootBase> prismarineBrickStairs();

        @NotNull Feature.Identity<LootBase> prismarineBricks();

        @NotNull Feature.Identity<LootBase> prismarineSlab();

        @NotNull Feature.Identity<LootBase> prismarineStairs();

        @NotNull Feature.Identity<LootBase> pumpkin();

        @NotNull Feature.Identity<LootBase> pumpkinStem();

        @NotNull Feature.Identity<LootBase> purpleBanner();

        @NotNull Feature.Identity<LootBase> purpleBed();

        @NotNull Feature.Identity<LootBase> purpleCarpet();

        @NotNull Feature.Identity<LootBase> purpleConcrete();

        @NotNull Feature.Identity<LootBase> purpleConcretePowder();

        @NotNull Feature.Identity<LootBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> purpleShulkerBox();

        @NotNull Feature.Identity<LootBase> purpleStainedGlass();

        @NotNull Feature.Identity<LootBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> purpleTerracotta();

        @NotNull Feature.Identity<LootBase> purpleWallBanner();

        @NotNull Feature.Identity<LootBase> purpleWool();

        @NotNull Feature.Identity<LootBase> purpurBlock();

        @NotNull Feature.Identity<LootBase> purpurPillar();

        @NotNull Feature.Identity<LootBase> purpurSlab();

        @NotNull Feature.Identity<LootBase> purpurStairs();

        @NotNull Feature.Identity<LootBase> quartzBlock();

        @NotNull Feature.Identity<LootBase> quartzPillar();

        @NotNull Feature.Identity<LootBase> quartzSlab();

        @NotNull Feature.Identity<LootBase> quartzStairs();

        @NotNull Feature.Identity<LootBase> rail();

        @NotNull Feature.Identity<LootBase> redBanner();

        @NotNull Feature.Identity<LootBase> redBed();

        @NotNull Feature.Identity<LootBase> redCarpet();

        @NotNull Feature.Identity<LootBase> redConcrete();

        @NotNull Feature.Identity<LootBase> redConcretePowder();

        @NotNull Feature.Identity<LootBase> redGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> redMushroom();

        @NotNull Feature.Identity<LootBase> redMushroomBlock();

        @NotNull Feature.Identity<LootBase> redNetherBricks();

        @NotNull Feature.Identity<LootBase> redSand();

        @NotNull Feature.Identity<LootBase> redSandstone();

        @NotNull Feature.Identity<LootBase> redSandstoneSlab();

        @NotNull Feature.Identity<LootBase> redSandstoneStairs();

        @NotNull Feature.Identity<LootBase> redShulkerBox();

        @NotNull Feature.Identity<LootBase> redStainedGlass();

        @NotNull Feature.Identity<LootBase> redStainedGlassPane();

        @NotNull Feature.Identity<LootBase> redTerracotta();

        @NotNull Feature.Identity<LootBase> redTulip();

        @NotNull Feature.Identity<LootBase> redWallBanner();

        @NotNull Feature.Identity<LootBase> redWool();

        @NotNull Feature.Identity<LootBase> redstoneBlock();

        @NotNull Feature.Identity<LootBase> redstoneLamp();

        @NotNull Feature.Identity<LootBase> redstoneOre();

        @NotNull Feature.Identity<LootBase> redstoneTorch();

        @NotNull Feature.Identity<LootBase> redstoneWallTorch();

        @NotNull Feature.Identity<LootBase> redstoneWire();

        @NotNull Feature.Identity<LootBase> repeater();

        @NotNull Feature.Identity<LootBase> repeatingCommandBlock();

        @NotNull Feature.Identity<LootBase> roseBush();

        @NotNull Feature.Identity<LootBase> sand();

        @NotNull Feature.Identity<LootBase> sandstone();

        @NotNull Feature.Identity<LootBase> sandstoneSlab();

        @NotNull Feature.Identity<LootBase> sandstoneStairs();

        @NotNull Feature.Identity<LootBase> seaLantern();

        @NotNull Feature.Identity<LootBase> seaPickle();

        @NotNull Feature.Identity<LootBase> seagrass();

        @NotNull Feature.Identity<LootBase> shulkerBox();

        @NotNull Feature.Identity<LootBase> sign();

        @NotNull Feature.Identity<LootBase> skeletonSkull();

        @NotNull Feature.Identity<LootBase> skeletonWallSkull();

        @NotNull Feature.Identity<LootBase> slimeBlock();

        @NotNull Feature.Identity<LootBase> smoothQuartz();

        @NotNull Feature.Identity<LootBase> smoothRedSandstone();

        @NotNull Feature.Identity<LootBase> smoothSandstone();

        @NotNull Feature.Identity<LootBase> smoothStone();

        @NotNull Feature.Identity<LootBase> snow();

        @NotNull Feature.Identity<LootBase> snowBlock();

        @NotNull Feature.Identity<LootBase> soulSand();

        @NotNull Feature.Identity<LootBase> spawner();

        @NotNull Feature.Identity<LootBase> sponge();

        @NotNull Feature.Identity<LootBase> spruceButton();

        @NotNull Feature.Identity<LootBase> spruceDoor();

        @NotNull Feature.Identity<LootBase> spruceFence();

        @NotNull Feature.Identity<LootBase> spruceFenceGate();

        @NotNull Feature.Identity<LootBase> spruceLeaves();

        @NotNull Feature.Identity<LootBase> spruceLog();

        @NotNull Feature.Identity<LootBase> sprucePlanks();

        @NotNull Feature.Identity<LootBase> sprucePressurePlate();

        @NotNull Feature.Identity<LootBase> spruceSapling();

        @NotNull Feature.Identity<LootBase> spruceSlab();

        @NotNull Feature.Identity<LootBase> spruceStairs();

        @NotNull Feature.Identity<LootBase> spruceTrapdoor();

        @NotNull Feature.Identity<LootBase> spruceWood();

        @NotNull Feature.Identity<LootBase> stickyPiston();

        @NotNull Feature.Identity<LootBase> stone();

        @NotNull Feature.Identity<LootBase> stoneBrickSlab();

        @NotNull Feature.Identity<LootBase> stoneBrickStairs();

        @NotNull Feature.Identity<LootBase> stoneBricks();

        @NotNull Feature.Identity<LootBase> stoneButton();

        @NotNull Feature.Identity<LootBase> stonePressurePlate();

        @NotNull Feature.Identity<LootBase> stoneSlab();

        @NotNull Feature.Identity<LootBase> strippedAcaciaLog();

        @NotNull Feature.Identity<LootBase> strippedAcaciaWood();

        @NotNull Feature.Identity<LootBase> strippedBirchLog();

        @NotNull Feature.Identity<LootBase> strippedBirchWood();

        @NotNull Feature.Identity<LootBase> strippedDarkOakLog();

        @NotNull Feature.Identity<LootBase> strippedDarkOakWood();

        @NotNull Feature.Identity<LootBase> strippedJungleLog();

        @NotNull Feature.Identity<LootBase> strippedJungleWood();

        @NotNull Feature.Identity<LootBase> strippedOakLog();

        @NotNull Feature.Identity<LootBase> strippedOakWood();

        @NotNull Feature.Identity<LootBase> strippedSpruceLog();

        @NotNull Feature.Identity<LootBase> strippedSpruceWood();

        @NotNull Feature.Identity<LootBase> structureBlock();

        @NotNull Feature.Identity<LootBase> structureVoid();

        @NotNull Feature.Identity<LootBase> sugarCane();

        @NotNull Feature.Identity<LootBase> sunflower();

        @NotNull Feature.Identity<LootBase> tallGrass();

        @NotNull Feature.Identity<LootBase> tallSeagrass();

        @NotNull Feature.Identity<LootBase> terracotta();

        @NotNull Feature.Identity<LootBase> tnt();

        @NotNull Feature.Identity<LootBase> torch();

        @NotNull Feature.Identity<LootBase> trappedChest();

        @NotNull Feature.Identity<LootBase> tripwire();

        @NotNull Feature.Identity<LootBase> tripwireHook();

        @NotNull Feature.Identity<LootBase> tubeCoral();

        @NotNull Feature.Identity<LootBase> tubeCoralBlock();

        @NotNull Feature.Identity<LootBase> tubeCoralFan();

        @NotNull Feature.Identity<LootBase> tubeCoralWallFan();

        @NotNull Feature.Identity<LootBase> turtleEgg();

        @NotNull Feature.Identity<LootBase> vine();

        @NotNull Feature.Identity<LootBase> voidAir();

        @NotNull Feature.Identity<LootBase> wallSign();

        @NotNull Feature.Identity<LootBase> wallTorch();

        @NotNull Feature.Identity<LootBase> water();

        @NotNull Feature.Identity<LootBase> wetSponge();

        @NotNull Feature.Identity<LootBase> wheat();

        @NotNull Feature.Identity<LootBase> whiteBanner();

        @NotNull Feature.Identity<LootBase> whiteBed();

        @NotNull Feature.Identity<LootBase> whiteCarpet();

        @NotNull Feature.Identity<LootBase> whiteConcrete();

        @NotNull Feature.Identity<LootBase> whiteConcretePowder();

        @NotNull Feature.Identity<LootBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> whiteShulkerBox();

        @NotNull Feature.Identity<LootBase> whiteStainedGlass();

        @NotNull Feature.Identity<LootBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> whiteTerracotta();

        @NotNull Feature.Identity<LootBase> whiteTulip();

        @NotNull Feature.Identity<LootBase> whiteWallBanner();

        @NotNull Feature.Identity<LootBase> whiteWool();

        @NotNull Feature.Identity<LootBase> witherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> witherSkeletonWallSkull();

        @NotNull Feature.Identity<LootBase> yellowBanner();

        @NotNull Feature.Identity<LootBase> yellowBed();

        @NotNull Feature.Identity<LootBase> yellowCarpet();

        @NotNull Feature.Identity<LootBase> yellowConcrete();

        @NotNull Feature.Identity<LootBase> yellowConcretePowder();

        @NotNull Feature.Identity<LootBase> yellowGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> yellowShulkerBox();

        @NotNull Feature.Identity<LootBase> yellowStainedGlass();

        @NotNull Feature.Identity<LootBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> yellowTerracotta();

        @NotNull Feature.Identity<LootBase> yellowWallBanner();

        @NotNull Feature.Identity<LootBase> yellowWool();

        @NotNull Feature.Identity<LootBase> zombieHead();

        @NotNull Feature.Identity<LootBase> zombieWallHead();

    }

    @ApiStatus.NonExtendable
    interface LootsChest {

        @NotNull Feature.Identity<LootBase> abandonedMineshaft();

        @NotNull Feature.Identity<LootBase> buriedTreasure();

        @NotNull Feature.Identity<LootBase> desertPyramid();

        @NotNull Feature.Identity<LootBase> endCityTreasure();

        @NotNull Feature.Identity<LootBase> iglooChest();

        @NotNull Feature.Identity<LootBase> jungleTemple();

        @NotNull Feature.Identity<LootBase> jungleTempleDispenser();

        @NotNull Feature.Identity<LootBase> netherBridge();

        @NotNull Feature.Identity<LootBase> shipwreckMap();

        @NotNull Feature.Identity<LootBase> shipwreckSupply();

        @NotNull Feature.Identity<LootBase> shipwreckTreasure();

        @NotNull Feature.Identity<LootBase> simpleDungeon();

        @NotNull Feature.Identity<LootBase> spawnBonusChest();

        @NotNull Feature.Identity<LootBase> strongholdCorridor();

        @NotNull Feature.Identity<LootBase> strongholdCrossing();

        @NotNull Feature.Identity<LootBase> strongholdLibrary();

        @NotNull Feature.Identity<LootBase> underwaterRuinBig();

        @NotNull Feature.Identity<LootBase> underwaterRuinSmall();

        @NotNull Feature.Identity<LootBase> villageBlacksmith();

        @NotNull Feature.Identity<LootBase> woodlandMansion();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity {

        @NotNull Feature.Identity<LootBase> bat();

        @NotNull Feature.Identity<LootBase> blaze();

        @NotNull Feature.Identity<LootBase> caveSpider();

        @NotNull Feature.Identity<LootBase> chicken();

        @NotNull Feature.Identity<LootBase> cod();

        @NotNull Feature.Identity<LootBase> cow();

        @NotNull Feature.Identity<LootBase> creeper();

        @NotNull Feature.Identity<LootBase> dolphin();

        @NotNull Feature.Identity<LootBase> donkey();

        @NotNull Feature.Identity<LootBase> drowned();

        @NotNull Feature.Identity<LootBase> elderGuardian();

        @NotNull Feature.Identity<LootBase> enderDragon();

        @NotNull Feature.Identity<LootBase> enderman();

        @NotNull Feature.Identity<LootBase> endermite();

        @NotNull Feature.Identity<LootBase> evoker();

        @NotNull Feature.Identity<LootBase> ghast();

        @NotNull Feature.Identity<LootBase> giant();

        @NotNull Feature.Identity<LootBase> guardian();

        @NotNull Feature.Identity<LootBase> horse();

        @NotNull Feature.Identity<LootBase> husk();

        @NotNull Feature.Identity<LootBase> ironGolem();

        @NotNull Feature.Identity<LootBase> llama();

        @NotNull Feature.Identity<LootBase> magmaCube();

        @NotNull Feature.Identity<LootBase> mule();

        @NotNull Feature.Identity<LootBase> mushroomCow();

        @NotNull Feature.Identity<LootBase> ocelot();

        @NotNull Feature.Identity<LootBase> parrot();

        @NotNull Feature.Identity<LootBase> phantom();

        @NotNull Feature.Identity<LootBase> pig();

        @NotNull Feature.Identity<LootBase> polarBear();

        @NotNull Feature.Identity<LootBase> pufferfish();

        @NotNull Feature.Identity<LootBase> rabbit();

        @NotNull Feature.Identity<LootBase> salmon();

        @NotNull Feature.Identity<LootBase> sheep();

        @NotNull Feature.Identity<LootBase> sheepBlack();

        @NotNull Feature.Identity<LootBase> sheepBlue();

        @NotNull Feature.Identity<LootBase> sheepBrown();

        @NotNull Feature.Identity<LootBase> sheepCyan();

        @NotNull Feature.Identity<LootBase> sheepGray();

        @NotNull Feature.Identity<LootBase> sheepGreen();

        @NotNull Feature.Identity<LootBase> sheepLightBlue();

        @NotNull Feature.Identity<LootBase> sheepLightGray();

        @NotNull Feature.Identity<LootBase> sheepLime();

        @NotNull Feature.Identity<LootBase> sheepMagenta();

        @NotNull Feature.Identity<LootBase> sheepOrange();

        @NotNull Feature.Identity<LootBase> sheepPink();

        @NotNull Feature.Identity<LootBase> sheepPurple();

        @NotNull Feature.Identity<LootBase> sheepRed();

        @NotNull Feature.Identity<LootBase> sheepWhite();

        @NotNull Feature.Identity<LootBase> sheepYellow();

        @NotNull Feature.Identity<LootBase> shulker();

        @NotNull Feature.Identity<LootBase> silverfish();

        @NotNull Feature.Identity<LootBase> skeleton();

        @NotNull Feature.Identity<LootBase> skeletonHorse();

        @NotNull Feature.Identity<LootBase> slime();

        @NotNull Feature.Identity<LootBase> snowGolem();

        @NotNull Feature.Identity<LootBase> spider();

        @NotNull Feature.Identity<LootBase> squid();

        @NotNull Feature.Identity<LootBase> stray();

        @NotNull Feature.Identity<LootBase> tropicalFish();

        @NotNull Feature.Identity<LootBase> turtle();

        @NotNull Feature.Identity<LootBase> vex();

        @NotNull Feature.Identity<LootBase> villager();

        @NotNull Feature.Identity<LootBase> vindicator();

        @NotNull Feature.Identity<LootBase> witch();

        @NotNull Feature.Identity<LootBase> witherSkeleton();

        @NotNull Feature.Identity<LootBase> wolf();

        @NotNull Feature.Identity<LootBase> zombie();

        @NotNull Feature.Identity<LootBase> zombieHorse();

        @NotNull Feature.Identity<LootBase> zombiePigman();

        @NotNull Feature.Identity<LootBase> zombieVillager();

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
    interface Commands {

        @NotNull Feature.Identity<CommandBase> advancement();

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

        @NotNull Feature.Identity<CommandBase> function();

        @NotNull Feature.Identity<CommandBase> gamemode();

        @NotNull Feature.Identity<CommandBase> gamerule();

        @NotNull Feature.Identity<CommandBase> give();

        @NotNull Feature.Identity<CommandBase> help();

        @NotNull Feature.Identity<CommandBase> kick();

        @NotNull Feature.Identity<CommandBase> kill();

        @NotNull Feature.Identity<CommandBase> list();

        @NotNull Feature.Identity<CommandBase> locate();

        @NotNull Feature.Identity<CommandBase> me();

        @NotNull Feature.Identity<CommandBase> msg();

        @NotNull Feature.Identity<CommandBase> op();

        @NotNull Feature.Identity<CommandBase> pardon();

        @NotNull Feature.Identity<CommandBase> pardonIp();

        @NotNull Feature.Identity<CommandBase> particle();

        @NotNull Feature.Identity<CommandBase> playsound();

        @NotNull Feature.Identity<CommandBase> publish();

        @NotNull Feature.Identity<CommandBase> recipe();

        @NotNull Feature.Identity<CommandBase> reload();

        @NotNull Feature.Identity<CommandBase> replaceitem();

        @NotNull Feature.Identity<CommandBase> saveAll();

        @NotNull Feature.Identity<CommandBase> saveOff();

        @NotNull Feature.Identity<CommandBase> saveOn();

        @NotNull Feature.Identity<CommandBase> say();

        @NotNull Feature.Identity<CommandBase> scoreboard();

        @NotNull Feature.Identity<CommandBase> seed();

        @NotNull Feature.Identity<CommandBase> setblock();

        @NotNull Feature.Identity<CommandBase> setidletimeout();

        @NotNull Feature.Identity<CommandBase> setworldspawn();

        @NotNull Feature.Identity<CommandBase> spawnpoint();

        @NotNull Feature.Identity<CommandBase> spreadplayers();

        @NotNull Feature.Identity<CommandBase> stop();

        @NotNull Feature.Identity<CommandBase> stopsound();

        @NotNull Feature.Identity<CommandBase> summon();

        @NotNull Feature.Identity<CommandBase> tag();

        @NotNull Feature.Identity<CommandBase> team();

        @NotNull Feature.Identity<CommandBase> teleport();

        @NotNull Feature.Identity<CommandBase> tell();

        @NotNull Feature.Identity<CommandBase> tellraw();

        @NotNull Feature.Identity<CommandBase> time();

        @NotNull Feature.Identity<CommandBase> title();

        @NotNull Feature.Identity<CommandBase> tp();

        @NotNull Feature.Identity<CommandBase> trigger();

        @NotNull Feature.Identity<CommandBase> w();

        @NotNull Feature.Identity<CommandBase> weather();

        @NotNull Feature.Identity<CommandBase> whitelist();

        @NotNull Feature.Identity<CommandBase> worldborder();

        @NotNull Feature.Identity<CommandBase> xp();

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
    interface PropertiesFluid {

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling();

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

        @Nullable Resource<Image> acaciaTrapdoor();

        @Nullable Resource<Image> activatorRail();

        @Nullable Resource<Image> activatorRailOn();

        @Nullable Resource<Image> allium();

        @Nullable Resource<Image> andesite();

        @Nullable Resource<Image> anvil();

        @Nullable Resource<Image> anvilTop();

        @Nullable Resource<Image> attachedMelonStem();

        @Nullable Resource<Image> attachedPumpkinStem();

        @Nullable Resource<Image> azureBluet();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> beetrootsStage0();

        @Nullable Resource<Image> beetrootsStage1();

        @Nullable Resource<Image> beetrootsStage2();

        @Nullable Resource<Image> beetrootsStage3();

        @Nullable Resource<Image> birchDoorBottom();

        @Nullable Resource<Image> birchDoorTop();

        @Nullable Resource<Image> birchLeaves();

        @Nullable Resource<Image> birchLog();

        @Nullable Resource<Image> birchLogTop();

        @Nullable Resource<Image> birchPlanks();

        @Nullable Resource<Image> birchSapling();

        @Nullable Resource<Image> birchTrapdoor();

        @Nullable Resource<Image> blackConcrete();

        @Nullable Resource<Image> blackConcretePowder();

        @Nullable Resource<Image> blackGlazedTerracotta();

        @Nullable Resource<Image> blackShulkerBox();

        @Nullable Resource<Image> blackStainedGlass();

        @Nullable Resource<Image> blackStainedGlassPaneTop();

        @Nullable Resource<Image> blackTerracotta();

        @Nullable Resource<Image> blackWool();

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

        @Nullable Resource<Image> carvedPumpkin();

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> chainCommandBlockBack();

        @Nullable Resource<Image> chainCommandBlockConditional();

        @Nullable Resource<Image> chainCommandBlockFront();

        @Nullable Resource<Image> chainCommandBlockSide();

        @Nullable Resource<Image> chippedAnvilTop();

        @Nullable Resource<Image> chiseledQuartzBlock();

        @Nullable Resource<Image> chiseledQuartzBlockTop();

        @Nullable Resource<Image> chiseledRedSandstone();

        @Nullable Resource<Image> chiseledSandstone();

        @Nullable Resource<Image> chiseledStoneBricks();

        @Nullable Resource<Image> chorusFlower();

        @Nullable Resource<Image> chorusFlowerDead();

        @Nullable Resource<Image> chorusPlant();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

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

        @Nullable Resource<Image> conduit();

        @Nullable Resource<Image> crackedStoneBricks();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> cutRedSandstone();

        @Nullable Resource<Image> cutSandstone();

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

        @Nullable Resource<Image> darkOakTrapdoor();

        @Nullable Resource<Image> darkPrismarine();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadBrainCoralBlock();

        @Nullable Resource<Image> deadBrainCoralFan();

        @Nullable Resource<Image> deadBubbleCoralBlock();

        @Nullable Resource<Image> deadBubbleCoralFan();

        @Nullable Resource<Image> deadBush();

        @Nullable Resource<Image> deadFireCoralBlock();

        @Nullable Resource<Image> deadFireCoralFan();

        @Nullable Resource<Image> deadHornCoralBlock();

        @Nullable Resource<Image> deadHornCoralFan();

        @Nullable Resource<Image> deadTubeCoralBlock();

        @Nullable Resource<Image> deadTubeCoralFan();

        @Nullable Resource<Image> debug();

        @Nullable Resource<Image> debug2();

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

        @Nullable Resource<Image> dispenserFront();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> dragonEgg();

        @Nullable Resource<Image> driedKelpBottom();

        @Nullable Resource<Image> driedKelpSide();

        @Nullable Resource<Image> driedKelpTop();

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

        @Nullable Resource<Image> farmland();

        @Nullable Resource<Image> farmlandMoist();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fire0();

        @Nullable Resource<Image> fire1();

        @Nullable Resource<Image> fireCoral();

        @Nullable Resource<Image> fireCoralBlock();

        @Nullable Resource<Image> fireCoralFan();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> frostedIce0();

        @Nullable Resource<Image> frostedIce1();

        @Nullable Resource<Image> frostedIce2();

        @Nullable Resource<Image> frostedIce3();

        @Nullable Resource<Image> furnaceFront();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> glass();

        @Nullable Resource<Image> glassPaneTop();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> granite();

        @Nullable Resource<Image> grass();

        @Nullable Resource<Image> grassBlockSide();

        @Nullable Resource<Image> grassBlockSideOverlay();

        @Nullable Resource<Image> grassBlockSnow();

        @Nullable Resource<Image> grassBlockTop();

        @Nullable Resource<Image> grassPathSide();

        @Nullable Resource<Image> grassPathTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> grayConcrete();

        @Nullable Resource<Image> grayConcretePowder();

        @Nullable Resource<Image> grayGlazedTerracotta();

        @Nullable Resource<Image> grayShulkerBox();

        @Nullable Resource<Image> grayStainedGlass();

        @Nullable Resource<Image> grayStainedGlassPaneTop();

        @Nullable Resource<Image> grayTerracotta();

        @Nullable Resource<Image> grayWool();

        @Nullable Resource<Image> greenConcrete();

        @Nullable Resource<Image> greenConcretePowder();

        @Nullable Resource<Image> greenGlazedTerracotta();

        @Nullable Resource<Image> greenShulkerBox();

        @Nullable Resource<Image> greenStainedGlass();

        @Nullable Resource<Image> greenStainedGlassPaneTop();

        @Nullable Resource<Image> greenTerracotta();

        @Nullable Resource<Image> greenWool();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> hornCoral();

        @Nullable Resource<Image> hornCoralBlock();

        @Nullable Resource<Image> hornCoralFan();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironDoorBottom();

        @Nullable Resource<Image> ironDoorTop();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> ironTrapdoor();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jackOLantern();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> jungleDoorBottom();

        @Nullable Resource<Image> jungleDoorTop();

        @Nullable Resource<Image> jungleLeaves();

        @Nullable Resource<Image> jungleLog();

        @Nullable Resource<Image> jungleLogTop();

        @Nullable Resource<Image> junglePlanks();

        @Nullable Resource<Image> jungleSapling();

        @Nullable Resource<Image> jungleTrapdoor();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> kelpPlant();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> largeFernBottom();

        @Nullable Resource<Image> largeFernTop();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> lightBlueConcrete();

        @Nullable Resource<Image> lightBlueConcretePowder();

        @Nullable Resource<Image> lightBlueGlazedTerracotta();

        @Nullable Resource<Image> lightBlueShulkerBox();

        @Nullable Resource<Image> lightBlueStainedGlass();

        @Nullable Resource<Image> lightBlueStainedGlassPaneTop();

        @Nullable Resource<Image> lightBlueTerracotta();

        @Nullable Resource<Image> lightBlueWool();

        @Nullable Resource<Image> lightGrayConcrete();

        @Nullable Resource<Image> lightGrayConcretePowder();

        @Nullable Resource<Image> lightGrayGlazedTerracotta();

        @Nullable Resource<Image> lightGrayShulkerBox();

        @Nullable Resource<Image> lightGrayStainedGlass();

        @Nullable Resource<Image> lightGrayStainedGlassPaneTop();

        @Nullable Resource<Image> lightGrayTerracotta();

        @Nullable Resource<Image> lightGrayWool();

        @Nullable Resource<Image> lilacBottom();

        @Nullable Resource<Image> lilacTop();

        @Nullable Resource<Image> lilyPad();

        @Nullable Resource<Image> limeConcrete();

        @Nullable Resource<Image> limeConcretePowder();

        @Nullable Resource<Image> limeGlazedTerracotta();

        @Nullable Resource<Image> limeShulkerBox();

        @Nullable Resource<Image> limeStainedGlass();

        @Nullable Resource<Image> limeStainedGlassPaneTop();

        @Nullable Resource<Image> limeTerracotta();

        @Nullable Resource<Image> limeWool();

        @Nullable Resource<Image> magentaConcrete();

        @Nullable Resource<Image> magentaConcretePowder();

        @Nullable Resource<Image> magentaGlazedTerracotta();

        @Nullable Resource<Image> magentaShulkerBox();

        @Nullable Resource<Image> magentaStainedGlass();

        @Nullable Resource<Image> magentaStainedGlassPaneTop();

        @Nullable Resource<Image> magentaTerracotta();

        @Nullable Resource<Image> magentaWool();

        @Nullable Resource<Image> magma();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStem();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mossyCobblestone();

        @Nullable Resource<Image> mossyStoneBricks();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomStem();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBricks();

        @Nullable Resource<Image> netherPortal();

        @Nullable Resource<Image> netherQuartzOre();

        @Nullable Resource<Image> netherWartBlock();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteBlock();

        @Nullable Resource<Image> oakDoorBottom();

        @Nullable Resource<Image> oakDoorTop();

        @Nullable Resource<Image> oakLeaves();

        @Nullable Resource<Image> oakLog();

        @Nullable Resource<Image> oakLogTop();

        @Nullable Resource<Image> oakPlanks();

        @Nullable Resource<Image> oakSapling();

        @Nullable Resource<Image> oakTrapdoor();

        @Nullable Resource<Image> observerBack();

        @Nullable Resource<Image> observerBackOn();

        @Nullable Resource<Image> observerFront();

        @Nullable Resource<Image> observerSide();

        @Nullable Resource<Image> observerTop();

        @Nullable Resource<Image> obsidian();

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

        @Nullable Resource<Image> packedIce();

        @Nullable Resource<Image> peonyBottom();

        @Nullable Resource<Image> peonyTop();

        @Nullable Resource<Image> pinkConcrete();

        @Nullable Resource<Image> pinkConcretePowder();

        @Nullable Resource<Image> pinkGlazedTerracotta();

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

        @Nullable Resource<Image> podzolSide();

        @Nullable Resource<Image> podzolTop();

        @Nullable Resource<Image> polishedAndesite();

        @Nullable Resource<Image> polishedDiorite();

        @Nullable Resource<Image> polishedGranite();

        @Nullable Resource<Image> poppy();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> poweredRail();

        @Nullable Resource<Image> poweredRailOn();

        @Nullable Resource<Image> prismarine();

        @Nullable Resource<Image> prismarineBricks();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStem();

        @Nullable Resource<Image> pumpkinTop();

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

        @Nullable Resource<Image> quartzPillar();

        @Nullable Resource<Image> quartzPillarTop();

        @Nullable Resource<Image> rail();

        @Nullable Resource<Image> railCorner();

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

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> repeatingCommandBlockBack();

        @Nullable Resource<Image> repeatingCommandBlockConditional();

        @Nullable Resource<Image> repeatingCommandBlockFront();

        @Nullable Resource<Image> repeatingCommandBlockSide();

        @Nullable Resource<Image> roseBushBottom();

        @Nullable Resource<Image> roseBushTop();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstone();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> seaLantern();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> shulkerBox();

        @Nullable Resource<Image> slimeBlock();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> spawner();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> spruceDoorBottom();

        @Nullable Resource<Image> spruceDoorTop();

        @Nullable Resource<Image> spruceLeaves();

        @Nullable Resource<Image> spruceLog();

        @Nullable Resource<Image> spruceLogTop();

        @Nullable Resource<Image> sprucePlanks();

        @Nullable Resource<Image> spruceSapling();

        @Nullable Resource<Image> spruceTrapdoor();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneBricks();

        @Nullable Resource<Image> stoneSlabSide();

        @Nullable Resource<Image> stoneSlabTop();

        @Nullable Resource<Image> strippedAcaciaLog();

        @Nullable Resource<Image> strippedAcaciaLogTop();

        @Nullable Resource<Image> strippedBirchLog();

        @Nullable Resource<Image> strippedBirchLogTop();

        @Nullable Resource<Image> strippedDarkOakLog();

        @Nullable Resource<Image> strippedDarkOakLogTop();

        @Nullable Resource<Image> strippedJungleLog();

        @Nullable Resource<Image> strippedJungleLogTop();

        @Nullable Resource<Image> strippedOakLog();

        @Nullable Resource<Image> strippedOakLogTop();

        @Nullable Resource<Image> strippedSpruceLog();

        @Nullable Resource<Image> strippedSpruceLogTop();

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

        @Nullable Resource<Image> tallGrassBottom();

        @Nullable Resource<Image> tallGrassTop();

        @Nullable Resource<Image> tallSeagrassBottom();

        @Nullable Resource<Image> tallSeagrassTop();

        @Nullable Resource<Image> terracotta();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torch();

        @Nullable Resource<Image> tripwire();

        @Nullable Resource<Image> tripwireHook();

        @Nullable Resource<Image> tubeCoral();

        @Nullable Resource<Image> tubeCoralBlock();

        @Nullable Resource<Image> tubeCoralFan();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleEggSlightlyCracked();

        @Nullable Resource<Image> turtleEggVeryCracked();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterOverlay();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> wetSponge();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> whiteConcrete();

        @Nullable Resource<Image> whiteConcretePowder();

        @Nullable Resource<Image> whiteGlazedTerracotta();

        @Nullable Resource<Image> whiteShulkerBox();

        @Nullable Resource<Image> whiteStainedGlass();

        @Nullable Resource<Image> whiteStainedGlassPaneTop();

        @Nullable Resource<Image> whiteTerracotta();

        @Nullable Resource<Image> whiteTulip();

        @Nullable Resource<Image> whiteWool();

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
    interface ImagesEntity {

        @Nullable Resource<Image> alex();

        @Nullable Resource<Image> armorstandWood();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bannerBase();

        @Nullable Resource<Image> bannerBorder();

        @Nullable Resource<Image> bannerBricks();

        @Nullable Resource<Image> bannerCircle();

        @Nullable Resource<Image> bannerCreeper();

        @Nullable Resource<Image> bannerCross();

        @Nullable Resource<Image> bannerCurlyBorder();

        @Nullable Resource<Image> bannerDiagonalLeft();

        @Nullable Resource<Image> bannerDiagonalRight();

        @Nullable Resource<Image> bannerDiagonalUpLeft();

        @Nullable Resource<Image> bannerDiagonalUpRight();

        @Nullable Resource<Image> bannerFlower();

        @Nullable Resource<Image> bannerGradient();

        @Nullable Resource<Image> bannerGradientUp();

        @Nullable Resource<Image> bannerHalfHorizontal();

        @Nullable Resource<Image> bannerHalfHorizontalBottom();

        @Nullable Resource<Image> bannerHalfVertical();

        @Nullable Resource<Image> bannerHalfVerticalRight();

        @Nullable Resource<Image> bannerMojang();

        @Nullable Resource<Image> bannerRhombus();

        @Nullable Resource<Image> bannerSkull();

        @Nullable Resource<Image> bannerSmallStripes();

        @Nullable Resource<Image> bannerSquareBottomLeft();

        @Nullable Resource<Image> bannerSquareBottomRight();

        @Nullable Resource<Image> bannerSquareTopLeft();

        @Nullable Resource<Image> bannerSquareTopRight();

        @Nullable Resource<Image> bannerStraightCross();

        @Nullable Resource<Image> bannerStripeBottom();

        @Nullable Resource<Image> bannerStripeCenter();

        @Nullable Resource<Image> bannerStripeDownleft();

        @Nullable Resource<Image> bannerStripeDownright();

        @Nullable Resource<Image> bannerStripeLeft();

        @Nullable Resource<Image> bannerStripeMiddle();

        @Nullable Resource<Image> bannerStripeRight();

        @Nullable Resource<Image> bannerStripeTop();

        @Nullable Resource<Image> bannerTriangleBottom();

        @Nullable Resource<Image> bannerTriangleTop();

        @Nullable Resource<Image> bannerTrianglesBottom();

        @Nullable Resource<Image> bannerTrianglesTop();

        @Nullable Resource<Image> bannerBase2();

        @Nullable Resource<Image> bat();

        @Nullable Resource<Image> beaconBeam();

        @Nullable Resource<Image> bearPolarbear();

        @Nullable Resource<Image> bedBlack();

        @Nullable Resource<Image> bedBlue();

        @Nullable Resource<Image> bedBrown();

        @Nullable Resource<Image> bedCyan();

        @Nullable Resource<Image> bedGray();

        @Nullable Resource<Image> bedGreen();

        @Nullable Resource<Image> bedLightBlue();

        @Nullable Resource<Image> bedLightGray();

        @Nullable Resource<Image> bedLime();

        @Nullable Resource<Image> bedMagenta();

        @Nullable Resource<Image> bedOrange();

        @Nullable Resource<Image> bedPink();

        @Nullable Resource<Image> bedPurple();

        @Nullable Resource<Image> bedRed();

        @Nullable Resource<Image> bedWhite();

        @Nullable Resource<Image> bedYellow();

        @Nullable Resource<Image> blaze();

        @Nullable Resource<Image> boatAcacia();

        @Nullable Resource<Image> boatBirch();

        @Nullable Resource<Image> boatDarkOak();

        @Nullable Resource<Image> boatJungle();

        @Nullable Resource<Image> boatOak();

        @Nullable Resource<Image> boatSpruce();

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

        @Nullable Resource<Image> conduitBase();

        @Nullable Resource<Image> conduitBreakParticle();

        @Nullable Resource<Image> conduitCage();

        @Nullable Resource<Image> conduitClosedEye();

        @Nullable Resource<Image> conduitOpenEye();

        @Nullable Resource<Image> conduitWind();

        @Nullable Resource<Image> conduitWindVertical();

        @Nullable Resource<Image> cowCow();

        @Nullable Resource<Image> cowMooshroom();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> dolphin();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> enchantingTableBook();

        @Nullable Resource<Image> endCrystalEndCrystal();

        @Nullable Resource<Image> endCrystalEndCrystalBeam();

        @Nullable Resource<Image> endGatewayBeam();

        @Nullable Resource<Image> endPortal();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> enderdragonDragonFireball();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> endermite();

        @Nullable Resource<Image> experienceOrb();

        @Nullable Resource<Image> explosion();

        @Nullable Resource<Image> fishCod();

        @Nullable Resource<Image> fishPufferfish();

        @Nullable Resource<Image> fishSalmon();

        @Nullable Resource<Image> fishTropicalA();

        @Nullable Resource<Image> fishTropicalAPattern1();

        @Nullable Resource<Image> fishTropicalAPattern2();

        @Nullable Resource<Image> fishTropicalAPattern3();

        @Nullable Resource<Image> fishTropicalAPattern4();

        @Nullable Resource<Image> fishTropicalAPattern5();

        @Nullable Resource<Image> fishTropicalAPattern6();

        @Nullable Resource<Image> fishTropicalB();

        @Nullable Resource<Image> fishTropicalBPattern1();

        @Nullable Resource<Image> fishTropicalBPattern2();

        @Nullable Resource<Image> fishTropicalBPattern3();

        @Nullable Resource<Image> fishTropicalBPattern4();

        @Nullable Resource<Image> fishTropicalBPattern5();

        @Nullable Resource<Image> fishTropicalBPattern6();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> guardian();

        @Nullable Resource<Image> guardianBeam();

        @Nullable Resource<Image> guardianElder();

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

        @Nullable Resource<Image> illagerEvoker();

        @Nullable Resource<Image> illagerEvokerFangs();

        @Nullable Resource<Image> illagerIllusioner();

        @Nullable Resource<Image> illagerVex();

        @Nullable Resource<Image> illagerVexCharging();

        @Nullable Resource<Image> illagerVindicator();

        @Nullable Resource<Image> ironGolem();

        @Nullable Resource<Image> leadKnot();

        @Nullable Resource<Image> llamaBrown();

        @Nullable Resource<Image> llamaCreamy();

        @Nullable Resource<Image> llamaDecorBlack();

        @Nullable Resource<Image> llamaDecorBlue();

        @Nullable Resource<Image> llamaDecorBrown();

        @Nullable Resource<Image> llamaDecorCyan();

        @Nullable Resource<Image> llamaDecorGray();

        @Nullable Resource<Image> llamaDecorGreen();

        @Nullable Resource<Image> llamaDecorLightBlue();

        @Nullable Resource<Image> llamaDecorLightGray();

        @Nullable Resource<Image> llamaDecorLime();

        @Nullable Resource<Image> llamaDecorMagenta();

        @Nullable Resource<Image> llamaDecorOrange();

        @Nullable Resource<Image> llamaDecorPink();

        @Nullable Resource<Image> llamaDecorPurple();

        @Nullable Resource<Image> llamaDecorRed();

        @Nullable Resource<Image> llamaDecorWhite();

        @Nullable Resource<Image> llamaDecorYellow();

        @Nullable Resource<Image> llamaGray();

        @Nullable Resource<Image> llamaSpit();

        @Nullable Resource<Image> llamaWhite();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> parrotParrotBlue();

        @Nullable Resource<Image> parrotParrotGreen();

        @Nullable Resource<Image> parrotParrotGrey();

        @Nullable Resource<Image> parrotParrotRedBlue();

        @Nullable Resource<Image> parrotParrotYellowBlue();

        @Nullable Resource<Image> phantom();

        @Nullable Resource<Image> phantomEyes();

        @Nullable Resource<Image> pigPig();

        @Nullable Resource<Image> pigPigSaddle();

        @Nullable Resource<Image> projectilesArrow();

        @Nullable Resource<Image> projectilesSpectralArrow();

        @Nullable Resource<Image> projectilesTippedArrow();

        @Nullable Resource<Image> rabbitBlack();

        @Nullable Resource<Image> rabbitBrown();

        @Nullable Resource<Image> rabbitCaerbannog();

        @Nullable Resource<Image> rabbitGold();

        @Nullable Resource<Image> rabbitSalt();

        @Nullable Resource<Image> rabbitToast();

        @Nullable Resource<Image> rabbitWhite();

        @Nullable Resource<Image> rabbitWhiteSplotched();

        @Nullable Resource<Image> sheepSheep();

        @Nullable Resource<Image> sheepSheepFur();

        @Nullable Resource<Image> shieldBase();

        @Nullable Resource<Image> shieldBorder();

        @Nullable Resource<Image> shieldBricks();

        @Nullable Resource<Image> shieldCircle();

        @Nullable Resource<Image> shieldCreeper();

        @Nullable Resource<Image> shieldCross();

        @Nullable Resource<Image> shieldCurlyBorder();

        @Nullable Resource<Image> shieldDiagonalLeft();

        @Nullable Resource<Image> shieldDiagonalRight();

        @Nullable Resource<Image> shieldDiagonalUpLeft();

        @Nullable Resource<Image> shieldDiagonalUpRight();

        @Nullable Resource<Image> shieldFlower();

        @Nullable Resource<Image> shieldGradient();

        @Nullable Resource<Image> shieldGradientUp();

        @Nullable Resource<Image> shieldHalfHorizontal();

        @Nullable Resource<Image> shieldHalfHorizontalBottom();

        @Nullable Resource<Image> shieldHalfVertical();

        @Nullable Resource<Image> shieldHalfVerticalRight();

        @Nullable Resource<Image> shieldMojang();

        @Nullable Resource<Image> shieldRhombus();

        @Nullable Resource<Image> shieldSkull();

        @Nullable Resource<Image> shieldSmallStripes();

        @Nullable Resource<Image> shieldSquareBottomLeft();

        @Nullable Resource<Image> shieldSquareBottomRight();

        @Nullable Resource<Image> shieldSquareTopLeft();

        @Nullable Resource<Image> shieldSquareTopRight();

        @Nullable Resource<Image> shieldStraightCross();

        @Nullable Resource<Image> shieldStripeBottom();

        @Nullable Resource<Image> shieldStripeCenter();

        @Nullable Resource<Image> shieldStripeDownleft();

        @Nullable Resource<Image> shieldStripeDownright();

        @Nullable Resource<Image> shieldStripeLeft();

        @Nullable Resource<Image> shieldStripeMiddle();

        @Nullable Resource<Image> shieldStripeRight();

        @Nullable Resource<Image> shieldStripeTop();

        @Nullable Resource<Image> shieldTriangleBottom();

        @Nullable Resource<Image> shieldTriangleTop();

        @Nullable Resource<Image> shieldTrianglesBottom();

        @Nullable Resource<Image> shieldTrianglesTop();

        @Nullable Resource<Image> shieldBase2();

        @Nullable Resource<Image> shieldBaseNopattern();

        @Nullable Resource<Image> shulkerShulker();

        @Nullable Resource<Image> shulkerShulkerBlack();

        @Nullable Resource<Image> shulkerShulkerBlue();

        @Nullable Resource<Image> shulkerShulkerBrown();

        @Nullable Resource<Image> shulkerShulkerCyan();

        @Nullable Resource<Image> shulkerShulkerGray();

        @Nullable Resource<Image> shulkerShulkerGreen();

        @Nullable Resource<Image> shulkerShulkerLightBlue();

        @Nullable Resource<Image> shulkerShulkerLightGray();

        @Nullable Resource<Image> shulkerShulkerLime();

        @Nullable Resource<Image> shulkerShulkerMagenta();

        @Nullable Resource<Image> shulkerShulkerOrange();

        @Nullable Resource<Image> shulkerShulkerPink();

        @Nullable Resource<Image> shulkerShulkerPurple();

        @Nullable Resource<Image> shulkerShulkerRed();

        @Nullable Resource<Image> shulkerShulkerWhite();

        @Nullable Resource<Image> shulkerShulkerYellow();

        @Nullable Resource<Image> shulkerSpark();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> silverfish();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonStray();

        @Nullable Resource<Image> skeletonStrayOverlay();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snowGolem();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squid();

        @Nullable Resource<Image> steve();

        @Nullable Resource<Image> sweep();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tridentRiptide();

        @Nullable Resource<Image> turtleBigSeaTurtle();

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

        @Nullable Resource<Image> zombieDrowned();

        @Nullable Resource<Image> zombieDrownedOuterLayer();

        @Nullable Resource<Image> zombieHusk();

        @Nullable Resource<Image> zombieZombie();

        @Nullable Resource<Image> zombieZombieVillager();

        @Nullable Resource<Image> zombiePigman();

        @Nullable Resource<Image> zombieVillagerZombieButcher();

        @Nullable Resource<Image> zombieVillagerZombieFarmer();

        @Nullable Resource<Image> zombieVillagerZombieLibrarian();

        @Nullable Resource<Image> zombieVillagerZombiePriest();

        @Nullable Resource<Image> zombieVillagerZombieSmith();

        @Nullable Resource<Image> zombieVillagerZombieVillager();

    }

    @ApiStatus.NonExtendable
    interface ImagesFont extends Minecraft161Platform.ImagesFont {

        @Nullable Resource<Image> accented();

        @Nullable Resource<Image> nonlatinEuropean();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> advancementsBackgroundsAdventure();

        @Nullable Resource<Image> advancementsBackgroundsEnd();

        @Nullable Resource<Image> advancementsBackgroundsHusbandry();

        @Nullable Resource<Image> advancementsBackgroundsNether();

        @Nullable Resource<Image> advancementsBackgroundsStone();

        @Nullable Resource<Image> advancementsTabs();

        @Nullable Resource<Image> advancementsWidgets();

        @Nullable Resource<Image> advancementsWindow();

        @Nullable Resource<Image> bars();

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

        @Nullable Resource<Image> containerShulkerBox();

        @Nullable Resource<Image> containerStatsIcons();

        @Nullable Resource<Image> containerVillager();

        @Nullable Resource<Image> demoBackground();

        @Nullable Resource<Image> icons();

        @Nullable Resource<Image> optionsBackground();

        @Nullable Resource<Image> presetsChaos();

        @Nullable Resource<Image> presetsDelight();

        @Nullable Resource<Image> presetsDrought();

        @Nullable Resource<Image> presetsIsles();

        @Nullable Resource<Image> presetsLuck();

        @Nullable Resource<Image> presetsMadness();

        @Nullable Resource<Image> presetsWater();

        @Nullable Resource<Image> recipeBook();

        @Nullable Resource<Image> recipeButton();

        @Nullable Resource<Image> resourcePacks();

        @Nullable Resource<Image> serverSelection();

        @Nullable Resource<Image> spectatorWidgets();

        @Nullable Resource<Image> streamIndicator();

        @Nullable Resource<Image> titleBackgroundPanorama0();

        @Nullable Resource<Image> titleBackgroundPanorama1();

        @Nullable Resource<Image> titleBackgroundPanorama2();

        @Nullable Resource<Image> titleBackgroundPanorama3();

        @Nullable Resource<Image> titleBackgroundPanorama4();

        @Nullable Resource<Image> titleBackgroundPanorama5();

        @Nullable Resource<Image> titleBackgroundPanoramaOverlay();

        @Nullable Resource<Image> titleEdition();

        @Nullable Resource<Image> titleMinecraft();

        @Nullable Resource<Image> titleMojang();

        @Nullable Resource<Image> toasts();

        @Nullable Resource<Image> widgets();

        @Nullable Resource<Image> worldSelection();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> acaciaDoor();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> armorStand();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bakedPotato();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> beef();

        @Nullable Resource<Image> beetroot();

        @Nullable Resource<Image> beetrootSeeds();

        @Nullable Resource<Image> beetrootSoup();

        @Nullable Resource<Image> birchBoat();

        @Nullable Resource<Image> birchDoor();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> boneMeal();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> bow();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brokenElytra();

        @Nullable Resource<Image> bucket();

        @Nullable Resource<Image> cactusGreen();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> chainmailBoots();

        @Nullable Resource<Image> chainmailChestplate();

        @Nullable Resource<Image> chainmailHelmet();

        @Nullable Resource<Image> chainmailLeggings();

        @Nullable Resource<Image> charcoal();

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

        @Nullable Resource<Image> cyanDye();

        @Nullable Resource<Image> dandelionYellow();

        @Nullable Resource<Image> darkOakBoat();

        @Nullable Resource<Image> darkOakDoor();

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

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> driedKelp();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> emptyArmorSlotShield();

        @Nullable Resource<Image> enchantedBook();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> experienceBottle();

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

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> furnaceMinecart();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glassBottle();

        @Nullable Resource<Image> glisteringMelonSlice();

        @Nullable Resource<Image> glowstoneDust();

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

        @Nullable Resource<Image> grayDye();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> heartOfTheSea();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> hopperMinecart();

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

        @Nullable Resource<Image> jungleDoor();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> knowledgeBook();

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

        @Nullable Resource<Image> leatherLeggings();

        @Nullable Resource<Image> leatherLeggingsOverlay();

        @Nullable Resource<Image> lightBlueDye();

        @Nullable Resource<Image> lightGrayDye();

        @Nullable Resource<Image> limeDye();

        @Nullable Resource<Image> lingeringPotion();

        @Nullable Resource<Image> magentaDye();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> map();

        @Nullable Resource<Image> melonSeeds();

        @Nullable Resource<Image> melonSlice();

        @Nullable Resource<Image> milkBucket();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> musicDisc11();

        @Nullable Resource<Image> musicDisc13();

        @Nullable Resource<Image> musicDiscBlocks();

        @Nullable Resource<Image> musicDiscCat();

        @Nullable Resource<Image> musicDiscChirp();

        @Nullable Resource<Image> musicDiscFar();

        @Nullable Resource<Image> musicDiscMall();

        @Nullable Resource<Image> musicDiscMellohi();

        @Nullable Resource<Image> musicDiscStal();

        @Nullable Resource<Image> musicDiscStrad();

        @Nullable Resource<Image> musicDiscWait();

        @Nullable Resource<Image> musicDiscWard();

        @Nullable Resource<Image> mutton();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> nautilusShell();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> oakBoat();

        @Nullable Resource<Image> oakDoor();

        @Nullable Resource<Image> orangeDye();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> phantomMembrane();

        @Nullable Resource<Image> pinkDye();

        @Nullable Resource<Image> poisonousPotato();

        @Nullable Resource<Image> poppedChorusFruit();

        @Nullable Resource<Image> porkchop();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potion();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> pufferfish();

        @Nullable Resource<Image> pufferfishBucket();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> pumpkinSeeds();

        @Nullable Resource<Image> purpleDye();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbit();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> redstone();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> roseRed();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> ruby();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> salmon();

        @Nullable Resource<Image> salmonBucket();

        @Nullable Resource<Image> scute();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> slimeBall();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> splashPotion();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> spruceDoor();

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

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> tntMinecart();

        @Nullable Resource<Image> totemOfUndying();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tropicalFish();

        @Nullable Resource<Image> tropicalFishBucket();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleHelmet();

        @Nullable Resource<Image> waterBucket();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> wheatSeeds();

        @Nullable Resource<Image> woodenAxe();

        @Nullable Resource<Image> woodenHoe();

        @Nullable Resource<Image> woodenPickaxe();

        @Nullable Resource<Image> woodenShovel();

        @Nullable Resource<Image> woodenSword();

        @Nullable Resource<Image> writableBook();

        @Nullable Resource<Image> writtenBook();

    }

    @ApiStatus.NonExtendable
    interface ImagesModels extends Minecraft161Platform.ImagesModels {

        @Nullable Resource<Image> armorTurtleLayer1();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaButtonInventory();

        @Nullable Resource<Model> acaciaButtonPressed();

        @Nullable Resource<Model> acaciaDoorBottom();

        @Nullable Resource<Model> acaciaDoorBottomHinge();

        @Nullable Resource<Model> acaciaDoorTop();

        @Nullable Resource<Model> acaciaDoorTopHinge();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaFenceGateOpen();

        @Nullable Resource<Model> acaciaFenceGateWall();

        @Nullable Resource<Model> acaciaFenceGateWallOpen();

        @Nullable Resource<Model> acaciaFenceInventory();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaFenceSide();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaPressurePlateDown();

        @Nullable Resource<Model> acaciaSapling();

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

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> attachedMelonStem();

        @Nullable Resource<Model> attachedPumpkinStem();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bed();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> beetrootsStage0();

        @Nullable Resource<Model> beetrootsStage1();

        @Nullable Resource<Model> beetrootsStage2();

        @Nullable Resource<Model> beetrootsStage3();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchButtonInventory();

        @Nullable Resource<Model> birchButtonPressed();

        @Nullable Resource<Model> birchDoorBottom();

        @Nullable Resource<Model> birchDoorBottomHinge();

        @Nullable Resource<Model> birchDoorTop();

        @Nullable Resource<Model> birchDoorTopHinge();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceGateWall();

        @Nullable Resource<Model> birchFenceGateWallOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchFenceSide();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchPressurePlateDown();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchSlabTop();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchStairsInner();

        @Nullable Resource<Model> birchStairsOuter();

        @Nullable Resource<Model> birchTrapdoorBottom();

        @Nullable Resource<Model> birchTrapdoorOpen();

        @Nullable Resource<Model> birchTrapdoorTop();

        @Nullable Resource<Model> birchWood();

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

        @Nullable Resource<Model> block();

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

        @Nullable Resource<Model> bricks();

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

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> carpet();

        @Nullable Resource<Model> carrotsStage0();

        @Nullable Resource<Model> carrotsStage1();

        @Nullable Resource<Model> carrotsStage2();

        @Nullable Resource<Model> carrotsStage3();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> cauldronLevel1();

        @Nullable Resource<Model> cauldronLevel2();

        @Nullable Resource<Model> cauldronLevel3();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainCommandBlockConditional();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFlowerDead();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> chorusPlantNoside();

        @Nullable Resource<Model> chorusPlantNoside1();

        @Nullable Resource<Model> chorusPlantNoside2();

        @Nullable Resource<Model> chorusPlantNoside3();

        @Nullable Resource<Model> chorusPlantSide();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneSlabTop();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobblestoneStairsInner();

        @Nullable Resource<Model> cobblestoneStairsOuter();

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cobblestoneWallSide();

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

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> coralFan();

        @Nullable Resource<Model> coralWallFan();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> crop();

        @Nullable Resource<Model> cross();

        @Nullable Resource<Model> cube();

        @Nullable Resource<Model> cubeAll();

        @Nullable Resource<Model> cubeBottomTop();

        @Nullable Resource<Model> cubeColumn();

        @Nullable Resource<Model> cubeDirectional();

        @Nullable Resource<Model> cubeMirrored();

        @Nullable Resource<Model> cubeMirroredAll();

        @Nullable Resource<Model> cubeTop();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutSandstone();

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

        @Nullable Resource<Model> darkOakDoorBottom();

        @Nullable Resource<Model> darkOakDoorBottomHinge();

        @Nullable Resource<Model> darkOakDoorTop();

        @Nullable Resource<Model> darkOakDoorTopHinge();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakFenceGateOpen();

        @Nullable Resource<Model> darkOakFenceGateWall();

        @Nullable Resource<Model> darkOakFenceGateWallOpen();

        @Nullable Resource<Model> darkOakFenceInventory();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakFenceSide();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakPressurePlateDown();

        @Nullable Resource<Model> darkOakSapling();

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

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBrainCoralWallFan();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBubbleCoralWallFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadFireCoralWallFan();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadHornCoralWallFan();

        @Nullable Resource<Model> deadSeaPickle();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> deadTubeCoralWallFan();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> detectorRailOn();

        @Nullable Resource<Model> detectorRailOnRaisedNe();

        @Nullable Resource<Model> detectorRailOnRaisedSw();

        @Nullable Resource<Model> detectorRailRaisedNe();

        @Nullable Resource<Model> detectorRailRaisedSw();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dispenserVertical();

        @Nullable Resource<Model> doorBottom();

        @Nullable Resource<Model> doorBottomRh();

        @Nullable Resource<Model> doorTop();

        @Nullable Resource<Model> doorTopRh();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endPortal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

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

        @Nullable Resource<Model> fireFloor();

        @Nullable Resource<Model> fireFloor0();

        @Nullable Resource<Model> fireFloor1();

        @Nullable Resource<Model> fireSide();

        @Nullable Resource<Model> fireSide0();

        @Nullable Resource<Model> fireSide1();

        @Nullable Resource<Model> fireSideAlt();

        @Nullable Resource<Model> fireSideAlt0();

        @Nullable Resource<Model> fireSideAlt1();

        @Nullable Resource<Model> fireUp();

        @Nullable Resource<Model> fireUp0();

        @Nullable Resource<Model> fireUp1();

        @Nullable Resource<Model> fireUpAlt();

        @Nullable Resource<Model> fireUpAlt0();

        @Nullable Resource<Model> fireUpAlt1();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> fourDeadSeaPickles();

        @Nullable Resource<Model> fourSeaPickles();

        @Nullable Resource<Model> fourSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> fourTurtleEggs();

        @Nullable Resource<Model> fourVeryCrackedTurtleEggs();

        @Nullable Resource<Model> frostedIce0();

        @Nullable Resource<Model> frostedIce1();

        @Nullable Resource<Model> frostedIce2();

        @Nullable Resource<Model> frostedIce3();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceOn();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassPaneNoside();

        @Nullable Resource<Model> glassPaneNosideAlt();

        @Nullable Resource<Model> glassPanePost();

        @Nullable Resource<Model> glassPaneSide();

        @Nullable Resource<Model> glassPaneSideAlt();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> grassBlockSnow();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> gravel();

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

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> heavyWeightedPressurePlateDown();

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

        @Nullable Resource<Model> ironDoorBottom();

        @Nullable Resource<Model> ironDoorBottomHinge();

        @Nullable Resource<Model> ironDoorTop();

        @Nullable Resource<Model> ironDoorTopHinge();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironTrapdoorBottom();

        @Nullable Resource<Model> ironTrapdoorOpen();

        @Nullable Resource<Model> ironTrapdoorTop();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> itemFrameMap();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleButtonInventory();

        @Nullable Resource<Model> jungleButtonPressed();

        @Nullable Resource<Model> jungleDoorBottom();

        @Nullable Resource<Model> jungleDoorBottomHinge();

        @Nullable Resource<Model> jungleDoorTop();

        @Nullable Resource<Model> jungleDoorTopHinge();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleFenceGateOpen();

        @Nullable Resource<Model> jungleFenceGateWall();

        @Nullable Resource<Model> jungleFenceGateWallOpen();

        @Nullable Resource<Model> jungleFenceInventory();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleFenceSide();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> junglePressurePlateDown();

        @Nullable Resource<Model> jungleSapling();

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

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeFernBottom();

        @Nullable Resource<Model> largeFernTop();

        @Nullable Resource<Model> lava();

        @Nullable Resource<Model> leaves();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> leverOn();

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

        @Nullable Resource<Model> lilacBottom();

        @Nullable Resource<Model> lilacTop();

        @Nullable Resource<Model> lilyPad();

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

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonStemStage0();

        @Nullable Resource<Model> melonStemStage1();

        @Nullable Resource<Model> melonStemStage2();

        @Nullable Resource<Model> melonStemStage3();

        @Nullable Resource<Model> melonStemStage4();

        @Nullable Resource<Model> melonStemStage5();

        @Nullable Resource<Model> melonStemStage6();

        @Nullable Resource<Model> melonStemStage7();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWallInventory();

        @Nullable Resource<Model> mossyCobblestoneWallPost();

        @Nullable Resource<Model> mossyCobblestoneWallSide();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> movingPiston();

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

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherPortalEw();

        @Nullable Resource<Model> netherPortalNs();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherWartStage0();

        @Nullable Resource<Model> netherWartStage1();

        @Nullable Resource<Model> netherWartStage2();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakButtonInventory();

        @Nullable Resource<Model> oakButtonPressed();

        @Nullable Resource<Model> oakDoorBottom();

        @Nullable Resource<Model> oakDoorBottomHinge();

        @Nullable Resource<Model> oakDoorTop();

        @Nullable Resource<Model> oakDoorTopHinge();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakFenceGateOpen();

        @Nullable Resource<Model> oakFenceGateWall();

        @Nullable Resource<Model> oakFenceGateWallOpen();

        @Nullable Resource<Model> oakFenceInventory();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakFenceSide();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakPressurePlateDown();

        @Nullable Resource<Model> oakSapling();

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

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> peonyBottom();

        @Nullable Resource<Model> peonyTop();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> petrifiedOakSlabTop();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkGlazedTerracotta();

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

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> pottedAcaciaSapling();

        @Nullable Resource<Model> pottedAllium();

        @Nullable Resource<Model> pottedAzureBluet();

        @Nullable Resource<Model> pottedBirchSapling();

        @Nullable Resource<Model> pottedBlueOrchid();

        @Nullable Resource<Model> pottedBrownMushroom();

        @Nullable Resource<Model> pottedCactus();

        @Nullable Resource<Model> pottedDandelion();

        @Nullable Resource<Model> pottedDarkOakSapling();

        @Nullable Resource<Model> pottedDeadBush();

        @Nullable Resource<Model> pottedFern();

        @Nullable Resource<Model> pottedJungleSapling();

        @Nullable Resource<Model> pottedOakSapling();

        @Nullable Resource<Model> pottedOrangeTulip();

        @Nullable Resource<Model> pottedOxeyeDaisy();

        @Nullable Resource<Model> pottedPinkTulip();

        @Nullable Resource<Model> pottedPoppy();

        @Nullable Resource<Model> pottedRedMushroom();

        @Nullable Resource<Model> pottedRedTulip();

        @Nullable Resource<Model> pottedSpruceSapling();

        @Nullable Resource<Model> pottedWhiteTulip();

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

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinStemStage0();

        @Nullable Resource<Model> pumpkinStemStage1();

        @Nullable Resource<Model> pumpkinStemStage2();

        @Nullable Resource<Model> pumpkinStemStage3();

        @Nullable Resource<Model> pumpkinStemStage4();

        @Nullable Resource<Model> pumpkinStemStage5();

        @Nullable Resource<Model> pumpkinStemStage6();

        @Nullable Resource<Model> pumpkinStemStage7();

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

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurSlabTop();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> purpurStairsInner();

        @Nullable Resource<Model> purpurStairsOuter();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzPillar();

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

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redMushroomBlockInventory();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneSlabTop();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redSandstoneStairsInner();

        @Nullable Resource<Model> redSandstoneStairsOuter();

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

        @Nullable Resource<Model> redstoneOreOn();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> redstoneTorchOff();

        @Nullable Resource<Model> redstoneWallTorch();

        @Nullable Resource<Model> redstoneWallTorchOff();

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

        @Nullable Resource<Model> roseBushBottom();

        @Nullable Resource<Model> roseBushTop();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneSlabTop();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> sandstoneStairsInner();

        @Nullable Resource<Model> sandstoneStairsOuter();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> sign();

        @Nullable Resource<Model> skull();

        @Nullable Resource<Model> slab();

        @Nullable Resource<Model> slabTop();

        @Nullable Resource<Model> slightlyCrackedTurtleEgg();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowHeight10();

        @Nullable Resource<Model> snowHeight12();

        @Nullable Resource<Model> snowHeight14();

        @Nullable Resource<Model> snowHeight2();

        @Nullable Resource<Model> snowHeight4();

        @Nullable Resource<Model> snowHeight6();

        @Nullable Resource<Model> snowHeight8();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceButtonInventory();

        @Nullable Resource<Model> spruceButtonPressed();

        @Nullable Resource<Model> spruceDoorBottom();

        @Nullable Resource<Model> spruceDoorBottomHinge();

        @Nullable Resource<Model> spruceDoorTop();

        @Nullable Resource<Model> spruceDoorTopHinge();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceFenceGateOpen();

        @Nullable Resource<Model> spruceFenceGateWall();

        @Nullable Resource<Model> spruceFenceGateWallOpen();

        @Nullable Resource<Model> spruceFenceInventory();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceFenceSide();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> sprucePressurePlateDown();

        @Nullable Resource<Model> spruceSapling();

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

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneButtonInventory();

        @Nullable Resource<Model> stoneButtonPressed();

        @Nullable Resource<Model> stoneMirrored();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stonePressurePlateDown();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneSlabDouble();

        @Nullable Resource<Model> stoneSlabTop();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureBlockCorner();

        @Nullable Resource<Model> structureBlockData();

        @Nullable Resource<Model> structureBlockLoad();

        @Nullable Resource<Model> structureBlockSave();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflowerBottom();

        @Nullable Resource<Model> sunflowerTop();

        @Nullable Resource<Model> tallGrassBottom();

        @Nullable Resource<Model> tallGrassTop();

        @Nullable Resource<Model> tallSeagrassBottom();

        @Nullable Resource<Model> tallSeagrassTop();

        @Nullable Resource<Model> templateFarmland();

        @Nullable Resource<Model> templateFenceGate();

        @Nullable Resource<Model> templateFenceGateOpen();

        @Nullable Resource<Model> templateFenceGateWall();

        @Nullable Resource<Model> templateFenceGateWallOpen();

        @Nullable Resource<Model> templateGlassPaneNoside();

        @Nullable Resource<Model> templateGlassPaneNosideAlt();

        @Nullable Resource<Model> templateGlassPanePost();

        @Nullable Resource<Model> templateGlassPaneSide();

        @Nullable Resource<Model> templateGlassPaneSideAlt();

        @Nullable Resource<Model> templateGlazedTerracotta();

        @Nullable Resource<Model> templateOrientableTrapdoorBottom();

        @Nullable Resource<Model> templateOrientableTrapdoorOpen();

        @Nullable Resource<Model> templateOrientableTrapdoorTop();

        @Nullable Resource<Model> templatePiston();

        @Nullable Resource<Model> templatePistonHead();

        @Nullable Resource<Model> templatePistonHeadShort();

        @Nullable Resource<Model> templateRailRaisedNe();

        @Nullable Resource<Model> templateRailRaisedSw();

        @Nullable Resource<Model> templateTorch();

        @Nullable Resource<Model> templateTrapdoorBottom();

        @Nullable Resource<Model> templateTrapdoorOpen();

        @Nullable Resource<Model> templateTrapdoorTop();

        @Nullable Resource<Model> templateWallPost();

        @Nullable Resource<Model> templateWallSide();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> thinBlock();

        @Nullable Resource<Model> threeDeadSeaPickles();

        @Nullable Resource<Model> threeSeaPickles();

        @Nullable Resource<Model> threeSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> threeTurtleEggs();

        @Nullable Resource<Model> threeVeryCrackedTurtleEggs();

        @Nullable Resource<Model> tintedCross();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchWall();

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

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> twoDeadSeaPickles();

        @Nullable Resource<Model> twoSeaPickles();

        @Nullable Resource<Model> twoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> twoTurtleEggs();

        @Nullable Resource<Model> twoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> veryCrackedTurtleEgg();

        @Nullable Resource<Model> vine1();

        @Nullable Resource<Model> vine1u();

        @Nullable Resource<Model> vine2();

        @Nullable Resource<Model> vine2Opposite();

        @Nullable Resource<Model> vine2u();

        @Nullable Resource<Model> vine2uOpposite();

        @Nullable Resource<Model> vine3();

        @Nullable Resource<Model> vine3u();

        @Nullable Resource<Model> vine4();

        @Nullable Resource<Model> vine4u();

        @Nullable Resource<Model> vineU();

        @Nullable Resource<Model> wallInventory();

        @Nullable Resource<Model> wallTorch();

        @Nullable Resource<Model> water();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheatStage0();

        @Nullable Resource<Model> wheatStage1();

        @Nullable Resource<Model> wheatStage2();

        @Nullable Resource<Model> wheatStage3();

        @Nullable Resource<Model> wheatStage4();

        @Nullable Resource<Model> wheatStage5();

        @Nullable Resource<Model> wheatStage6();

        @Nullable Resource<Model> wheatStage7();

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

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaFence();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaTrapdoor();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchFence();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchTrapdoor();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackBanner();

        @Nullable Resource<Model> blackBed();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> blueBanner();

        @Nullable Resource<Model> blueBed();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> blueIce();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> blueWool();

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

        @Nullable Resource<Model> brainCoralWallFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brokenElytra();

        @Nullable Resource<Model> brownBanner();

        @Nullable Resource<Model> brownBed();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bubbleCoralWallFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cactusGreen();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainmailBoots();

        @Nullable Resource<Model> chainmailChestplate();

        @Nullable Resource<Model> chainmailHelmet();

        @Nullable Resource<Model> chainmailLeggings();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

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

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> creeperHead();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> cyanBanner();

        @Nullable Resource<Model> cyanBed();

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

        @Nullable Resource<Model> dandelionYellow();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakButton();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakFence();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakTrapdoor();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> darkPrismarineSlab();

        @Nullable Resource<Model> darkPrismarineStairs();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBrainCoralWallFan();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBubbleCoralWallFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadFireCoralWallFan();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadHornCoralWallFan();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> deadTubeCoralWallFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dolphinSpawnEgg();

        @Nullable Resource<Model> donkeySpawnEgg();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> drownedSpawnEgg();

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

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> endermiteSpawnEgg();

        @Nullable Resource<Model> evokerSpawnEgg();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralBlock();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireCoralWallFan();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayBanner();

        @Nullable Resource<Model> grayBed();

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

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> guardianSpawnEgg();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralBlock();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> hornCoralWallFan();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> huskSpawnEgg();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> infestedChiseledStoneBricks();

        @Nullable Resource<Model> infestedCobblestone();

        @Nullable Resource<Model> infestedCrackedStoneBricks();

        @Nullable Resource<Model> infestedMossyStoneBricks();

        @Nullable Resource<Model> infestedStone();

        @Nullable Resource<Model> infestedStoneBricks();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> ironTrapdoor();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleFence();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleTrapdoor();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

        @Nullable Resource<Model> leatherChestplate();

        @Nullable Resource<Model> leatherHelmet();

        @Nullable Resource<Model> leatherLeggings();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> lightBlueBanner();

        @Nullable Resource<Model> lightBlueBed();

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

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBanner();

        @Nullable Resource<Model> limeBed();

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

        @Nullable Resource<Model> magentaBanner();

        @Nullable Resource<Model> magentaBed();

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

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> muleSpawnEgg();

        @Nullable Resource<Model> mushroomStem();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> musicDisc11();

        @Nullable Resource<Model> musicDisc13();

        @Nullable Resource<Model> musicDiscBlocks();

        @Nullable Resource<Model> musicDiscCat();

        @Nullable Resource<Model> musicDiscChirp();

        @Nullable Resource<Model> musicDiscFar();

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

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

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakTrapdoor();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> orangeBanner();

        @Nullable Resource<Model> orangeBed();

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

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> parrotSpawnEgg();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> phantomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> pinkBanner();

        @Nullable Resource<Model> pinkBed();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> playerHead();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBrickSlab();

        @Nullable Resource<Model> prismarineBrickStairs();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prismarineSlab();

        @Nullable Resource<Model> prismarineStairs();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pufferfishSpawnEgg();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBanner();

        @Nullable Resource<Model> purpleBed();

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

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitSpawnEgg();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> redBanner();

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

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

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> roseRed();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> salmonSpawnEgg();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> scute();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> sheepSpawnEgg();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> shulkerSpawnEgg();

        @Nullable Resource<Model> sign();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonHorseSpawnEgg();

        @Nullable Resource<Model> skeletonSkull();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceFence();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceTrapdoor();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> straySpawnEgg();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> templateSpawnEgg();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> trappedChest();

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

        @Nullable Resource<Model> tubeCoralWallFan();

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> turtleHelmet();

        @Nullable Resource<Model> turtleSpawnEgg();

        @Nullable Resource<Model> vexSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> vindicatorSpawnEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBanner();

        @Nullable Resource<Model> whiteBed();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherSkeletonSkull();

        @Nullable Resource<Model> witherSkeletonSpawnEgg();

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

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

        @Nullable Resource<Model> zombieHead();

        @Nullable Resource<Model> zombieHorseSpawnEgg();

        @Nullable Resource<Model> zombiePigmanSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombieVillagerSpawnEgg();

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
    interface ColorsDye {

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color brown();

        @Nullable Color cyan();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color lightBlue();

        @Nullable Color lightGray();

        @Nullable Color lime();

        @Nullable Color magenta();

        @Nullable Color orange();

        @Nullable Color pink();

        @Nullable Color purple();

        @Nullable Color red();

        @Nullable Color white();

        @Nullable Color yellow();

    }

    @ApiStatus.NonExtendable
    interface ColorsFirework {

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color brown();

        @Nullable Color cyan();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color lightBlue();

        @Nullable Color lightGray();

        @Nullable Color lime();

        @Nullable Color magenta();

        @Nullable Color orange();

        @Nullable Color pink();

        @Nullable Color purple();

        @Nullable Color red();

        @Nullable Color white();

        @Nullable Color yellow();

    }

    @ApiStatus.NonExtendable
    interface ColorsMap {

        @Nullable Color adobe();

        @Nullable Color black();

        @Nullable Color blackTerracotta();

        @Nullable Color blue();

        @Nullable Color blueTerracotta();

        @Nullable Color brown();

        @Nullable Color brownTerracotta();

        @Nullable Color clay();

        @Nullable Color cyan();

        @Nullable Color cyanTerracotta();

        @Nullable Color diamond();

        @Nullable Color dirt();

        @Nullable Color emerald();

        @Nullable Color foliage();

        @Nullable Color gold();

        @Nullable Color grass();

        @Nullable Color gray();

        @Nullable Color grayTerracotta();

        @Nullable Color green();

        @Nullable Color greenTerracotta();

        @Nullable Color ice();

        @Nullable Color iron();

        @Nullable Color lapis();

        @Nullable Color lightBlue();

        @Nullable Color lightBlueTerracotta();

        @Nullable Color lightGray();

        @Nullable Color lightGrayTerracotta();

        @Nullable Color lime();

        @Nullable Color limeTerracotta();

        @Nullable Color magenta();

        @Nullable Color magentaTerracotta();

        @Nullable Color netherrack();

        @Nullable Color obsidian();

        @Nullable Color orangeTerracotta();

        @Nullable Color pink();

        @Nullable Color pinkTerracotta();

        @Nullable Color purple();

        @Nullable Color purpleTerracotta();

        @Nullable Color quartz();

        @Nullable Color red();

        @Nullable Color redTerracotta();

        @Nullable Color sand();

        @Nullable Color snow();

        @Nullable Color stone();

        @Nullable Color tnt();

        @Nullable Color water();

        @Nullable Color whiteTerracotta();

        @Nullable Color wood();

        @Nullable Color wool();

        @Nullable Color yellow();

        @Nullable Color yellowTerracotta();

    }

}
