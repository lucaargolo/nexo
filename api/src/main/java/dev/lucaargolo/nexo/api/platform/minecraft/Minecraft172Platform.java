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
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft172Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft161Platform.Languages languages();

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft142Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft142Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft161Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> acaciaLeaves();

        @NotNull Feature.Identity<BlockBase> acaciaLog();

        @NotNull Feature.Identity<BlockBase> acaciaPlanks();

        @NotNull Feature.Identity<BlockBase> acaciaSapling();

        @NotNull Feature.Identity<BlockBase> acaciaSlab();

        @NotNull Feature.Identity<BlockBase> acaciaStairs();

        @NotNull Feature.Identity<BlockBase> acaciaWood();

        @NotNull Feature.Identity<BlockBase> allium();

        @NotNull Feature.Identity<BlockBase> azureBluet();

        @NotNull Feature.Identity<BlockBase> birchWood();

        @NotNull Feature.Identity<BlockBase> blackStainedGlass();

        @NotNull Feature.Identity<BlockBase> blackStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> blueOrchid();

        @NotNull Feature.Identity<BlockBase> blueStainedGlass();

        @NotNull Feature.Identity<BlockBase> blueStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> brewingStand();

        @NotNull Feature.Identity<BlockBase> brownStainedGlass();

        @NotNull Feature.Identity<BlockBase> brownStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> chippedAnvil();

        @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<BlockBase> comparator();

        @NotNull Feature.Identity<BlockBase> creeperHead();

        @NotNull Feature.Identity<BlockBase> cyanStainedGlass();

        @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> damagedAnvil();

        @NotNull Feature.Identity<BlockBase> darkOakLeaves();

        @NotNull Feature.Identity<BlockBase> darkOakLog();

        @NotNull Feature.Identity<BlockBase> darkOakPlanks();

        @NotNull Feature.Identity<BlockBase> darkOakSapling();

        @NotNull Feature.Identity<BlockBase> darkOakSlab();

        @NotNull Feature.Identity<BlockBase> darkOakStairs();

        @NotNull Feature.Identity<BlockBase> darkOakWood();

        @NotNull Feature.Identity<BlockBase> endPortalFrame();

        @NotNull Feature.Identity<BlockBase> grayStainedGlass();

        @NotNull Feature.Identity<BlockBase> grayStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> greenStainedGlass();

        @NotNull Feature.Identity<BlockBase> greenStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> jungleWood();

        @NotNull Feature.Identity<BlockBase> largeFern();

        @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> lilac();

        @NotNull Feature.Identity<BlockBase> limeStainedGlass();

        @NotNull Feature.Identity<BlockBase> limeStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> magentaStainedGlass();

        @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> melonStem();

        @NotNull Feature.Identity<BlockBase> mushroomStem();

        @NotNull Feature.Identity<BlockBase> oakWallSign();

        @NotNull Feature.Identity<BlockBase> oakWood();

        @NotNull Feature.Identity<BlockBase> orangeStainedGlass();

        @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> orangeTulip();

        @NotNull Feature.Identity<BlockBase> oxeyeDaisy();

        @NotNull Feature.Identity<BlockBase> packedIce();

        @NotNull Feature.Identity<BlockBase> peony();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlass();

        @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> pinkTulip();

        @NotNull Feature.Identity<BlockBase> playerHead();

        @NotNull Feature.Identity<BlockBase> podzol();

        @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<BlockBase> pottedBirchSapling();

        @NotNull Feature.Identity<BlockBase> pottedBrownMushroom();

        @NotNull Feature.Identity<BlockBase> pottedCactus();

        @NotNull Feature.Identity<BlockBase> pottedDandelion();

        @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedDeadBush();

        @NotNull Feature.Identity<BlockBase> pottedFern();

        @NotNull Feature.Identity<BlockBase> pottedJungleSapling();

        @NotNull Feature.Identity<BlockBase> pottedOakSapling();

        @NotNull Feature.Identity<BlockBase> pottedPoppy();

        @NotNull Feature.Identity<BlockBase> pottedRedMushroom();

        @NotNull Feature.Identity<BlockBase> pottedSpruceSapling();

        @NotNull Feature.Identity<BlockBase> pumpkinStem();

        @NotNull Feature.Identity<BlockBase> purpleStainedGlass();

        @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> quartzPillar();

        @NotNull Feature.Identity<BlockBase> redSand();

        @NotNull Feature.Identity<BlockBase> redStainedGlass();

        @NotNull Feature.Identity<BlockBase> redStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> redTulip();

        @NotNull Feature.Identity<BlockBase> redstoneWallTorch();

        @NotNull Feature.Identity<BlockBase> repeater();

        @NotNull Feature.Identity<BlockBase> roseBush();

        @NotNull Feature.Identity<BlockBase> skeletonSkull();

        @NotNull Feature.Identity<BlockBase> slimeBlock();

        @NotNull Feature.Identity<BlockBase> smoothQuartz();

        @NotNull Feature.Identity<BlockBase> smoothSandstone();

        @NotNull Feature.Identity<BlockBase> smoothStone();

        @NotNull Feature.Identity<BlockBase> spruceWood();

        @NotNull Feature.Identity<BlockBase> sunflower();

        @NotNull Feature.Identity<BlockBase> tallGrass();

        @NotNull Feature.Identity<BlockBase> wallTorch();

        @NotNull Feature.Identity<BlockBase> waterCauldron();

        @NotNull Feature.Identity<BlockBase> whiteStainedGlass();

        @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> whiteTulip();

        @NotNull Feature.Identity<BlockBase> witherSkeletonSkull();

        @NotNull Feature.Identity<BlockBase> yellowStainedGlass();

        @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<BlockBase> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft161Platform.Items {

        @NotNull Feature.Identity<ItemBase> acaciaLeaves();

        @NotNull Feature.Identity<ItemBase> acaciaLog();

        @NotNull Feature.Identity<ItemBase> acaciaPlanks();

        @NotNull Feature.Identity<ItemBase> acaciaSapling();

        @NotNull Feature.Identity<ItemBase> acaciaSlab();

        @NotNull Feature.Identity<ItemBase> acaciaStairs();

        @NotNull Feature.Identity<ItemBase> allium();

        @NotNull Feature.Identity<ItemBase> azureBluet();

        @NotNull Feature.Identity<ItemBase> blackStainedGlass();

        @NotNull Feature.Identity<ItemBase> blackStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blueOrchid();

        @NotNull Feature.Identity<ItemBase> blueStainedGlass();

        @NotNull Feature.Identity<ItemBase> blueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> brownStainedGlass();

        @NotNull Feature.Identity<ItemBase> brownStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> chippedAnvil();

        @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<ItemBase> commandBlockMinecart();

        @NotNull Feature.Identity<ItemBase> cookedSalmon();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlass();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> damagedAnvil();

        @NotNull Feature.Identity<ItemBase> darkOakLeaves();

        @NotNull Feature.Identity<ItemBase> darkOakLog();

        @NotNull Feature.Identity<ItemBase> darkOakPlanks();

        @NotNull Feature.Identity<ItemBase> darkOakSapling();

        @NotNull Feature.Identity<ItemBase> darkOakSlab();

        @NotNull Feature.Identity<ItemBase> darkOakStairs();

        @NotNull Feature.Identity<ItemBase> enchantedGoldenApple();

        @NotNull Feature.Identity<ItemBase> endPortalFrame();

        @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> grayStainedGlass();

        @NotNull Feature.Identity<ItemBase> grayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> greenStainedGlass();

        @NotNull Feature.Identity<ItemBase> greenStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> largeFern();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lilac();

        @NotNull Feature.Identity<ItemBase> limeStainedGlass();

        @NotNull Feature.Identity<ItemBase> limeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlass();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlass();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> orangeTulip();

        @NotNull Feature.Identity<ItemBase> oxeyeDaisy();

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> peony();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlass();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> pinkTulip();

        @NotNull Feature.Identity<ItemBase> podzol();

        @NotNull Feature.Identity<ItemBase> pufferfish();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlass();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> quartzPillar();

        @NotNull Feature.Identity<ItemBase> redSand();

        @NotNull Feature.Identity<ItemBase> redStainedGlass();

        @NotNull Feature.Identity<ItemBase> redStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> redTulip();

        @NotNull Feature.Identity<ItemBase> roseBush();

        @NotNull Feature.Identity<ItemBase> salmon();

        @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sunflower();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> tropicalFish();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlass();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> whiteTulip();

        @NotNull Feature.Identity<ItemBase> witherSpawnEgg();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlass();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane();

    }

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> arrow();

        @NotNull Feature.Identity<EntityBase> bat();

        @NotNull Feature.Identity<EntityBase> blaze();

        @NotNull Feature.Identity<EntityBase> boat();

        @NotNull Feature.Identity<EntityBase> caveSpider();

        @NotNull Feature.Identity<EntityBase> chicken();

        @NotNull Feature.Identity<EntityBase> cow();

        @NotNull Feature.Identity<EntityBase> creeper();

        @NotNull Feature.Identity<EntityBase> endCrystal();

        @NotNull Feature.Identity<EntityBase> enderDragon();

        @NotNull Feature.Identity<EntityBase> enderPearl();

        @NotNull Feature.Identity<EntityBase> enderman();

        @NotNull Feature.Identity<EntityBase> experienceBottle();

        @NotNull Feature.Identity<EntityBase> eyeOfEnder();

        @NotNull Feature.Identity<EntityBase> fallingBlock();

        @NotNull Feature.Identity<EntityBase> fireball();

        @NotNull Feature.Identity<EntityBase> fishingBobber();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> ironGolem();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> potion();

        @NotNull Feature.Identity<EntityBase> sheep();

        @NotNull Feature.Identity<EntityBase> silverfish();

        @NotNull Feature.Identity<EntityBase> skeleton();

        @NotNull Feature.Identity<EntityBase> slime();

        @NotNull Feature.Identity<EntityBase> smallFireball();

        @NotNull Feature.Identity<EntityBase> snowGolem();

        @NotNull Feature.Identity<EntityBase> snowball();

        @NotNull Feature.Identity<EntityBase> spider();

        @NotNull Feature.Identity<EntityBase> squid();

        @NotNull Feature.Identity<EntityBase> tnt();

        @NotNull Feature.Identity<EntityBase> villager();

        @NotNull Feature.Identity<EntityBase> witch();

        @NotNull Feature.Identity<EntityBase> wither();

        @NotNull Feature.Identity<EntityBase> witherSkull();

        @NotNull Feature.Identity<EntityBase> wolf();

        @NotNull Feature.Identity<EntityBase> zombie();

        @NotNull Feature.Identity<EntityBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft161Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> blockGlassBreak();

        @NotNull Feature.Identity<SoundBase> blockLadderStep();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockBass();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockHat();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockPling();

        @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare();

        @NotNull Feature.Identity<SoundBase> blockPortalTravel();

        @NotNull Feature.Identity<SoundBase> entityBatLoop();

        @NotNull Feature.Identity<SoundBase> entityCatHiss();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlast();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlastFar();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlast();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlastFar();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkle();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkleFar();

        @NotNull Feature.Identity<SoundBase> entityGenericDeath();

        @NotNull Feature.Identity<SoundBase> entityGhastScream();

        @NotNull Feature.Identity<SoundBase> entityHostileBigFall();

        @NotNull Feature.Identity<SoundBase> entityHostileDeath();

        @NotNull Feature.Identity<SoundBase> entityHostileHurt();

        @NotNull Feature.Identity<SoundBase> entityHostileSmallFall();

        @NotNull Feature.Identity<SoundBase> entityHostileSplash();

        @NotNull Feature.Identity<SoundBase> entityHostileSwim();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeJump();

        @NotNull Feature.Identity<SoundBase> entityPlayerBigFall();

        @NotNull Feature.Identity<SoundBase> entityPlayerDeath();

        @NotNull Feature.Identity<SoundBase> entityPlayerHurt();

        @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall();

        @NotNull Feature.Identity<SoundBase> entityPlayerSplash();

        @NotNull Feature.Identity<SoundBase> entityPlayerSwim();

        @NotNull Feature.Identity<SoundBase> entitySlimeAttack();

        @NotNull Feature.Identity<SoundBase> entityTntPrimed();

        @NotNull Feature.Identity<SoundBase> entityWolfHowl();

        @NotNull Feature.Identity<SoundBase> musicCreative();

        @NotNull Feature.Identity<SoundBase> musicCredits();

        @NotNull Feature.Identity<SoundBase> musicDragon();

        @NotNull Feature.Identity<SoundBase> musicEnd();

        @NotNull Feature.Identity<SoundBase> musicGame();

        @NotNull Feature.Identity<SoundBase> musicMenu();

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

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft146Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> item();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft161Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSlab();

        @NotNull Feature.Identity<LootBase> blocksAcaciaStairs();

        @NotNull Feature.Identity<LootBase> blocksAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksAllium();

        @NotNull Feature.Identity<LootBase> blocksAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksBirchWood();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlueOrchid();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBrewingStand();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksChippedAnvil();

        @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksComparator();

        @NotNull Feature.Identity<LootBase> blocksCreeperHead();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksDamagedAnvil();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkOakStairs();

        @NotNull Feature.Identity<LootBase> blocksDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksJungleWood();

        @NotNull Feature.Identity<LootBase> blocksLargeFern();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLilac();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksMelonStem();

        @NotNull Feature.Identity<LootBase> blocksMushroomStem();

        @NotNull Feature.Identity<LootBase> blocksOakWood();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPackedIce();

        @NotNull Feature.Identity<LootBase> blocksPeony();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPlayerHead();

        @NotNull Feature.Identity<LootBase> blocksPodzol();

        @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedCactus();

        @NotNull Feature.Identity<LootBase> blocksPottedDandelion();

        @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedDeadBush();

        @NotNull Feature.Identity<LootBase> blocksPottedFern();

        @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedPoppy();

        @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksQuartzPillar();

        @NotNull Feature.Identity<LootBase> blocksRedSand();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksRedTulip();

        @NotNull Feature.Identity<LootBase> blocksRepeater();

        @NotNull Feature.Identity<LootBase> blocksRoseBush();

        @NotNull Feature.Identity<LootBase> blocksSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksSlimeBlock();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartz();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothStone();

        @NotNull Feature.Identity<LootBase> blocksSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksSunflower();

        @NotNull Feature.Identity<LootBase> blocksTallGrass();

        @NotNull Feature.Identity<LootBase> blocksWaterCauldron();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksZombieHead();

        @NotNull Feature.Identity<LootBase> gameplayFishing();

        @NotNull Feature.Identity<LootBase> gameplayFishingFish();

        @NotNull Feature.Identity<LootBase> gameplayFishingJunk();

        @NotNull Feature.Identity<LootBase> gameplayFishingTreasure();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft121Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> badlands();

        @NotNull Feature.Identity<BiomeBase> birchForest();

        @NotNull Feature.Identity<BiomeBase> darkForest();

        @NotNull Feature.Identity<BiomeBase> deepOcean();

        @NotNull Feature.Identity<BiomeBase> oldGrowthPineTaiga();

        @NotNull Feature.Identity<BiomeBase> savanna();

        @NotNull Feature.Identity<BiomeBase> savannaPlateau();

        @NotNull Feature.Identity<BiomeBase> snowyBeach();

        @NotNull Feature.Identity<BiomeBase> snowyTaiga();

        @NotNull Feature.Identity<BiomeBase> sparseJungle();

        @NotNull Feature.Identity<BiomeBase> stonyShore();

        @NotNull Feature.Identity<BiomeBase> windsweptForest();

        @NotNull Feature.Identity<BiomeBase> woodedBadlands();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft100Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> birchTall();

        @NotNull Feature.Identity<DecorationBase> brownMushroomNether();

        @NotNull Feature.Identity<DecorationBase> brownMushroomNormal();

        @NotNull Feature.Identity<DecorationBase> brownMushroomOldGrowth();

        @NotNull Feature.Identity<DecorationBase> brownMushroomSwamp();

        @NotNull Feature.Identity<DecorationBase> brownMushroomTaiga();

        @NotNull Feature.Identity<DecorationBase> darkForestVegetation();

        @NotNull Feature.Identity<DecorationBase> desertWell();

        @NotNull Feature.Identity<DecorationBase> diskClay();

        @NotNull Feature.Identity<DecorationBase> diskGravel();

        @NotNull Feature.Identity<DecorationBase> diskSand();

        @NotNull Feature.Identity<DecorationBase> endSpike();

        @NotNull Feature.Identity<DecorationBase> flowerDefault();

        @NotNull Feature.Identity<DecorationBase> flowerFlowerForest();

        @NotNull Feature.Identity<DecorationBase> flowerForestFlowers();

        @NotNull Feature.Identity<DecorationBase> flowerPlains();

        @NotNull Feature.Identity<DecorationBase> flowerSwamp();

        @NotNull Feature.Identity<DecorationBase> flowerWarm();

        @NotNull Feature.Identity<DecorationBase> forestFlowers();

        @NotNull Feature.Identity<DecorationBase> forestRock();

        @NotNull Feature.Identity<DecorationBase> glowstone();

        @NotNull Feature.Identity<DecorationBase> glowstoneExtra();

        @NotNull Feature.Identity<DecorationBase> icePatch();

        @NotNull Feature.Identity<DecorationBase> iceSpike();

        @NotNull Feature.Identity<DecorationBase> lakeLavaSurface();

        @NotNull Feature.Identity<DecorationBase> lakeLavaUnderground();

        @NotNull Feature.Identity<DecorationBase> monsterRoom();

        @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation();

        @NotNull Feature.Identity<DecorationBase> oreDirt();

        @NotNull Feature.Identity<DecorationBase> oreEmerald();

        @NotNull Feature.Identity<DecorationBase> oreGravel();

        @NotNull Feature.Identity<DecorationBase> oreInfested();

        @NotNull Feature.Identity<DecorationBase> oreQuartzNether();

        @NotNull Feature.Identity<DecorationBase> patchCactusDecorated();

        @NotNull Feature.Identity<DecorationBase> patchCactusDesert();

        @NotNull Feature.Identity<DecorationBase> patchDeadBush();

        @NotNull Feature.Identity<DecorationBase> patchDeadBush2();

        @NotNull Feature.Identity<DecorationBase> patchDeadBushBadlands();

        @NotNull Feature.Identity<DecorationBase> patchFire();

        @NotNull Feature.Identity<DecorationBase> patchGrassBadlands();

        @NotNull Feature.Identity<DecorationBase> patchGrassForest();

        @NotNull Feature.Identity<DecorationBase> patchGrassJungle();

        @NotNull Feature.Identity<DecorationBase> patchGrassNormal();

        @NotNull Feature.Identity<DecorationBase> patchGrassPlain();

        @NotNull Feature.Identity<DecorationBase> patchGrassSavanna();

        @NotNull Feature.Identity<DecorationBase> patchGrassTaiga();

        @NotNull Feature.Identity<DecorationBase> patchGrassTaiga2();

        @NotNull Feature.Identity<DecorationBase> patchLargeFern();

        @NotNull Feature.Identity<DecorationBase> patchMelon();

        @NotNull Feature.Identity<DecorationBase> patchPumpkin();

        @NotNull Feature.Identity<DecorationBase> patchSugarCane();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneBadlands();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneDesert();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneSwamp();

        @NotNull Feature.Identity<DecorationBase> patchSunflower();

        @NotNull Feature.Identity<DecorationBase> patchTallGrass();

        @NotNull Feature.Identity<DecorationBase> patchTallGrass2();

        @NotNull Feature.Identity<DecorationBase> patchWaterlily();

        @NotNull Feature.Identity<DecorationBase> redMushroomNether();

        @NotNull Feature.Identity<DecorationBase> redMushroomNormal();

        @NotNull Feature.Identity<DecorationBase> redMushroomOldGrowth();

        @NotNull Feature.Identity<DecorationBase> redMushroomSwamp();

        @NotNull Feature.Identity<DecorationBase> redMushroomTaiga();

        @NotNull Feature.Identity<DecorationBase> springClosed();

        @NotNull Feature.Identity<DecorationBase> springLava();

        @NotNull Feature.Identity<DecorationBase> springOpen();

        @NotNull Feature.Identity<DecorationBase> springWater();

        @NotNull Feature.Identity<DecorationBase> treesBadlands();

        @NotNull Feature.Identity<DecorationBase> treesBirch();

        @NotNull Feature.Identity<DecorationBase> treesFlowerForest();

        @NotNull Feature.Identity<DecorationBase> treesJungle();

        @NotNull Feature.Identity<DecorationBase> treesOldGrowthPineTaiga();

        @NotNull Feature.Identity<DecorationBase> treesOldGrowthSpruceTaiga();

        @NotNull Feature.Identity<DecorationBase> treesPlains();

        @NotNull Feature.Identity<DecorationBase> treesSavanna();

        @NotNull Feature.Identity<DecorationBase> treesSnowy();

        @NotNull Feature.Identity<DecorationBase> treesSparseJungle();

        @NotNull Feature.Identity<DecorationBase> treesSwamp();

        @NotNull Feature.Identity<DecorationBase> treesTaiga();

        @NotNull Feature.Identity<DecorationBase> vines();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft164Platform.Commands {

        @NotNull Feature.Identity<CommandBase> setblock();

        @NotNull Feature.Identity<CommandBase> setworldspawn();

        @NotNull Feature.Identity<CommandBase> summon();

        @NotNull Feature.Identity<CommandBase> tellraw();

    }

    @ApiStatus.NonExtendable
    interface Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericAttackDamage();

        @NotNull Feature.Identity<DataBase<Double>> genericFollowRange();

        @NotNull Feature.Identity<DataBase<Double>> genericKnockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> genericMaxHealth();

        @NotNull Feature.Identity<DataBase<Double>> genericMovementSpeed();

        @NotNull Feature.Identity<DataBase<Double>> horseJumpStrength();

        @NotNull Feature.Identity<DataBase<Double>> zombieSpawnReinforcements();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> antialias();

        @Nullable Resource<Shader> bits();

        @Nullable Resource<Shader> blit();

        @Nullable Resource<Shader> blobs();

        @Nullable Resource<Shader> blobs2();

        @Nullable Resource<Shader> bloom();

        @Nullable Resource<Shader> blur();

        @Nullable Resource<Shader> bumpy();

        @Nullable Resource<Shader> colorConvolve();

        @Nullable Resource<Shader> deconverge();

        @Nullable Resource<Shader> downscale();

        @Nullable Resource<Shader> flip();

        @Nullable Resource<Shader> fxaa();

        @Nullable Resource<Shader> invert();

        @Nullable Resource<Shader> ntscDecode();

        @Nullable Resource<Shader> ntscEncode();

        @Nullable Resource<Shader> outline();

        @Nullable Resource<Shader> outlineCombine();

        @Nullable Resource<Shader> outlineSoft();

        @Nullable Resource<Shader> outlineWatercolor();

        @Nullable Resource<Shader> overlay();

        @Nullable Resource<Shader> phosphor();

        @Nullable Resource<Shader> scanPincushion();

        @Nullable Resource<Shader> sobel();

        @Nullable Resource<Shader> wobble();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAnvilBase();

        @Nullable Resource<Image> blockAnvilTopDamaged0();

        @Nullable Resource<Image> blockAnvilTopDamaged1();

        @Nullable Resource<Image> blockAnvilTopDamaged2();

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedFeetEnd();

        @Nullable Resource<Image> blockBedFeetSide();

        @Nullable Resource<Image> blockBedFeetTop();

        @Nullable Resource<Image> blockBedHeadEnd();

        @Nullable Resource<Image> blockBedHeadSide();

        @Nullable Resource<Image> blockBedHeadTop();

        @Nullable Resource<Image> blockBedrock();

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

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCobblestone();

        @Nullable Resource<Image> blockCobblestoneMossy();

        @Nullable Resource<Image> blockCocoaStage0();

        @Nullable Resource<Image> blockCocoaStage1();

        @Nullable Resource<Image> blockCocoaStage2();

        @Nullable Resource<Image> blockCommandBlock();

        @Nullable Resource<Image> blockComparatorOff();

        @Nullable Resource<Image> blockComparatorOn();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockDaylightDetectorSide();

        @Nullable Resource<Image> blockDaylightDetectorTop();

        @Nullable Resource<Image> blockDeadbush();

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

        @Nullable Resource<Image> blockDoorIronLower();

        @Nullable Resource<Image> blockDoorIronUpper();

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

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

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

        @Nullable Resource<Image> blockItemframeBackground();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLeavesAcacia();

        @Nullable Resource<Image> blockLeavesAcaciaOpaque();

        @Nullable Resource<Image> blockLeavesBigOak();

        @Nullable Resource<Image> blockLeavesBigOakOpaque();

        @Nullable Resource<Image> blockLeavesBirch();

        @Nullable Resource<Image> blockLeavesBirchOpaque();

        @Nullable Resource<Image> blockLeavesJungle();

        @Nullable Resource<Image> blockLeavesJungleOpaque();

        @Nullable Resource<Image> blockLeavesOak();

        @Nullable Resource<Image> blockLeavesOakOpaque();

        @Nullable Resource<Image> blockLeavesSpruce();

        @Nullable Resource<Image> blockLeavesSpruceOpaque();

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

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

        @Nullable Resource<Image> blockNetherrack();

        @Nullable Resource<Image> blockNoteblock();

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

        @Nullable Resource<Image> blockPumpkinFaceOff();

        @Nullable Resource<Image> blockPumpkinFaceOn();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStemConnected();

        @Nullable Resource<Image> blockPumpkinStemDisconnected();

        @Nullable Resource<Image> blockPumpkinTop();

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

        @Nullable Resource<Image> blockRedSand();

        @Nullable Resource<Image> blockRedstoneBlock();

        @Nullable Resource<Image> blockRedstoneDustCross();

        @Nullable Resource<Image> blockRedstoneDustCrossOverlay();

        @Nullable Resource<Image> blockRedstoneDustLine();

        @Nullable Resource<Image> blockRedstoneDustLineOverlay();

        @Nullable Resource<Image> blockRedstoneLampOff();

        @Nullable Resource<Image> blockRedstoneLampOn();

        @Nullable Resource<Image> blockRedstoneOre();

        @Nullable Resource<Image> blockRedstoneTorchOff();

        @Nullable Resource<Image> blockRedstoneTorchOn();

        @Nullable Resource<Image> blockReeds();

        @Nullable Resource<Image> blockRepeaterOff();

        @Nullable Resource<Image> blockRepeaterOn();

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

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneSlabSide();

        @Nullable Resource<Image> blockStoneSlabTop();

        @Nullable Resource<Image> blockStonebrick();

        @Nullable Resource<Image> blockStonebrickCarved();

        @Nullable Resource<Image> blockStonebrickCracked();

        @Nullable Resource<Image> blockStonebrickMossy();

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

        @Nullable Resource<Image> entityArrow();

        @Nullable Resource<Image> entityBat();

        @Nullable Resource<Image> entityBeaconBeam();

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoat();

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

        @Nullable Resource<Image> entityEnchantingTableBook();

        @Nullable Resource<Image> entityEndPortal();

        @Nullable Resource<Image> entityEndercrystalEndercrystal();

        @Nullable Resource<Image> entityEndercrystalEndercrystalBeam();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityExplosion();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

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

        @Nullable Resource<Image> entityIronGolem();

        @Nullable Resource<Image> entityLeadKnot();

        @Nullable Resource<Image> entityMinecart();

        @Nullable Resource<Image> entityPigPig();

        @Nullable Resource<Image> entityPigPigSaddle();

        @Nullable Resource<Image> entitySheepSheep();

        @Nullable Resource<Image> entitySheepSheepFur();

        @Nullable Resource<Image> entitySign();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnowman();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquid();

        @Nullable Resource<Image> entitySteve();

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

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieVillager();

        @Nullable Resource<Image> entityZombiePigman();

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

        @Nullable Resource<Image> guiAchievementAchievementBackground();

        @Nullable Resource<Image> guiAchievementAchievementIcons();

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

        @Nullable Resource<Image> guiContainerStatsIcons();

        @Nullable Resource<Image> guiContainerVillager();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiOptionsBackground();

        @Nullable Resource<Image> guiResourcePacks();

        @Nullable Resource<Image> guiTitleBackgroundPanorama0();

        @Nullable Resource<Image> guiTitleBackgroundPanorama1();

        @Nullable Resource<Image> guiTitleBackgroundPanorama2();

        @Nullable Resource<Image> guiTitleBackgroundPanorama3();

        @Nullable Resource<Image> guiTitleBackgroundPanorama4();

        @Nullable Resource<Image> guiTitleBackgroundPanorama5();

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojang();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemAppleGolden();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBed();

        @Nullable Resource<Image> itemBeefCooked();

        @Nullable Resource<Image> itemBeefRaw();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBoat();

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

        @Nullable Resource<Image> itemClayBall();

        @Nullable Resource<Image> itemClock();

        @Nullable Resource<Image> itemCoal();

        @Nullable Resource<Image> itemComparator();

        @Nullable Resource<Image> itemCompass();

        @Nullable Resource<Image> itemCookie();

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

        @Nullable Resource<Image> itemDoorIron();

        @Nullable Resource<Image> itemDoorWood();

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

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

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

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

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

        @Nullable Resource<Image> itemMelon();

        @Nullable Resource<Image> itemMelonSpeckled();

        @Nullable Resource<Image> itemMinecartChest();

        @Nullable Resource<Image> itemMinecartCommandBlock();

        @Nullable Resource<Image> itemMinecartFurnace();

        @Nullable Resource<Image> itemMinecartHopper();

        @Nullable Resource<Image> itemMinecartNormal();

        @Nullable Resource<Image> itemMinecartTnt();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetherbrick();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPorkchopCooked();

        @Nullable Resource<Image> itemPorkchopRaw();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotatoBaked();

        @Nullable Resource<Image> itemPotatoPoisonous();

        @Nullable Resource<Image> itemPotionBottleDrinkable();

        @Nullable Resource<Image> itemPotionBottleEmpty();

        @Nullable Resource<Image> itemPotionBottleSplash();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemQuiver();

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

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSkullCreeper();

        @Nullable Resource<Image> itemSkullSkeleton();

        @Nullable Resource<Image> itemSkullSteve();

        @Nullable Resource<Image> itemSkullWither();

        @Nullable Resource<Image> itemSkullZombie();

        @Nullable Resource<Image> itemSlimeball();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpiderEyeFermented();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWoodAxe();

        @Nullable Resource<Image> itemWoodHoe();

        @Nullable Resource<Image> itemWoodPickaxe();

        @Nullable Resource<Image> itemWoodShovel();

        @Nullable Resource<Image> itemWoodSword();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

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
    interface Models extends Minecraft161Platform.Models {

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaSlab();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaWood();

        @Nullable Resource<Model> blockAllium();

        @Nullable Resource<Model> blockAzureBluet();

        @Nullable Resource<Model> blockBirchWood();

        @Nullable Resource<Model> blockBlackStainedGlass();

        @Nullable Resource<Model> blockBlackStainedGlassPane();

        @Nullable Resource<Model> blockBlueOrchid();

        @Nullable Resource<Model> blockBlueStainedGlass();

        @Nullable Resource<Model> blockBlueStainedGlassPane();

        @Nullable Resource<Model> blockBrewingStand();

        @Nullable Resource<Model> blockBrownStainedGlass();

        @Nullable Resource<Model> blockBrownStainedGlassPane();

        @Nullable Resource<Model> blockChippedAnvil();

        @Nullable Resource<Model> blockChiseledQuartzBlock();

        @Nullable Resource<Model> blockComparator();

        @Nullable Resource<Model> blockCreeperHead();

        @Nullable Resource<Model> blockCyanStainedGlass();

        @Nullable Resource<Model> blockCyanStainedGlassPane();

        @Nullable Resource<Model> blockDamagedAnvil();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakSlab();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakWood();

        @Nullable Resource<Model> blockEndPortalFrame();

        @Nullable Resource<Model> blockGrayStainedGlass();

        @Nullable Resource<Model> blockGrayStainedGlassPane();

        @Nullable Resource<Model> blockGreenStainedGlass();

        @Nullable Resource<Model> blockGreenStainedGlassPane();

        @Nullable Resource<Model> blockInfestedChiseledStoneBricks();

        @Nullable Resource<Model> blockInfestedCrackedStoneBricks();

        @Nullable Resource<Model> blockInfestedMossyStoneBricks();

        @Nullable Resource<Model> blockJungleWood();

        @Nullable Resource<Model> blockLargeFern();

        @Nullable Resource<Model> blockLightBlueStainedGlass();

        @Nullable Resource<Model> blockLightBlueStainedGlassPane();

        @Nullable Resource<Model> blockLightGrayStainedGlass();

        @Nullable Resource<Model> blockLightGrayStainedGlassPane();

        @Nullable Resource<Model> blockLilac();

        @Nullable Resource<Model> blockLimeStainedGlass();

        @Nullable Resource<Model> blockLimeStainedGlassPane();

        @Nullable Resource<Model> blockMagentaStainedGlass();

        @Nullable Resource<Model> blockMagentaStainedGlassPane();

        @Nullable Resource<Model> blockMelonStem();

        @Nullable Resource<Model> blockMushroomStem();

        @Nullable Resource<Model> blockOakWallSign();

        @Nullable Resource<Model> blockOakWood();

        @Nullable Resource<Model> blockOrangeStainedGlass();

        @Nullable Resource<Model> blockOrangeStainedGlassPane();

        @Nullable Resource<Model> blockOrangeTulip();

        @Nullable Resource<Model> blockOxeyeDaisy();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPeony();

        @Nullable Resource<Model> blockPinkStainedGlass();

        @Nullable Resource<Model> blockPinkStainedGlassPane();

        @Nullable Resource<Model> blockPinkTulip();

        @Nullable Resource<Model> blockPlayerHead();

        @Nullable Resource<Model> blockPodzol();

        @Nullable Resource<Model> blockPottedAcaciaSapling();

        @Nullable Resource<Model> blockPottedBirchSapling();

        @Nullable Resource<Model> blockPottedBrownMushroom();

        @Nullable Resource<Model> blockPottedCactus();

        @Nullable Resource<Model> blockPottedDandelion();

        @Nullable Resource<Model> blockPottedDarkOakSapling();

        @Nullable Resource<Model> blockPottedDeadBush();

        @Nullable Resource<Model> blockPottedFern();

        @Nullable Resource<Model> blockPottedJungleSapling();

        @Nullable Resource<Model> blockPottedOakSapling();

        @Nullable Resource<Model> blockPottedPoppy();

        @Nullable Resource<Model> blockPottedRedMushroom();

        @Nullable Resource<Model> blockPottedSpruceSapling();

        @Nullable Resource<Model> blockPumpkinStem();

        @Nullable Resource<Model> blockPurpleStainedGlass();

        @Nullable Resource<Model> blockPurpleStainedGlassPane();

        @Nullable Resource<Model> blockQuartzPillar();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedStainedGlass();

        @Nullable Resource<Model> blockRedStainedGlassPane();

        @Nullable Resource<Model> blockRedTulip();

        @Nullable Resource<Model> blockRedstoneWallTorch();

        @Nullable Resource<Model> blockRepeater();

        @Nullable Resource<Model> blockRoseBush();

        @Nullable Resource<Model> blockSkeletonSkull();

        @Nullable Resource<Model> blockSlimeBlock();

        @Nullable Resource<Model> blockSmoothQuartz();

        @Nullable Resource<Model> blockSmoothSandstone();

        @Nullable Resource<Model> blockSmoothStone();

        @Nullable Resource<Model> blockSpruceWood();

        @Nullable Resource<Model> blockSunflower();

        @Nullable Resource<Model> blockTallGrass();

        @Nullable Resource<Model> blockWallTorch();

        @Nullable Resource<Model> blockWaterCauldron();

        @Nullable Resource<Model> blockWhiteStainedGlass();

        @Nullable Resource<Model> blockWhiteStainedGlassPane();

        @Nullable Resource<Model> blockWhiteTulip();

        @Nullable Resource<Model> blockWitherSkeletonSkull();

        @Nullable Resource<Model> blockYellowStainedGlass();

        @Nullable Resource<Model> blockYellowStainedGlassPane();

        @Nullable Resource<Model> blockZombieHead();

        @Nullable Resource<Model> itemAcaciaLeaves();

        @Nullable Resource<Model> itemAcaciaLog();

        @Nullable Resource<Model> itemAcaciaPlanks();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAzureBluet();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueStainedGlass();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBrownStainedGlass();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemChippedAnvil();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemCommandBlockMinecart();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCyanStainedGlass();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemDamagedAnvil();

        @Nullable Resource<Model> itemDarkOakLeaves();

        @Nullable Resource<Model> itemDarkOakLog();

        @Nullable Resource<Model> itemDarkOakPlanks();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemEnchantedGoldenApple();

        @Nullable Resource<Model> itemEndPortalFrame();

        @Nullable Resource<Model> itemEnderDragonSpawnEgg();

        @Nullable Resource<Model> itemGrayStainedGlass();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemInfestedChiseledStoneBricks();

        @Nullable Resource<Model> itemInfestedCrackedStoneBricks();

        @Nullable Resource<Model> itemInfestedMossyStoneBricks();

        @Nullable Resource<Model> itemIronGolemSpawnEgg();

        @Nullable Resource<Model> itemLargeFern();

        @Nullable Resource<Model> itemLightBlueStainedGlass();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightGrayStainedGlass();

        @Nullable Resource<Model> itemLightGrayStainedGlassPane();

        @Nullable Resource<Model> itemLilac();

        @Nullable Resource<Model> itemLimeStainedGlass();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemMagentaStainedGlass();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemOrangeStainedGlass();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPeony();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPodzol();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPurpleStainedGlass();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemQuartzPillar();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedStainedGlass();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRoseBush();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSnowGolemSpawnEgg();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTropicalFish();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWitherSpawnEgg();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

    }

    @ApiStatus.NonExtendable
    interface SoundChannels {

        @Nullable Key<Key.SoundChannel> ambient();

        @Nullable Key<Key.SoundChannel> blocks();

        @Nullable Key<Key.SoundChannel> hostile();

        @Nullable Key<Key.SoundChannel> master();

        @Nullable Key<Key.SoundChannel> music();

        @Nullable Key<Key.SoundChannel> neutral();

        @Nullable Key<Key.SoundChannel> players();

        @Nullable Key<Key.SoundChannel> records();

        @Nullable Key<Key.SoundChannel> weather();

    }

    @ApiStatus.NonExtendable
    interface BiomeSounds {

        @Nullable Key<Key.BiomeSound> music();

    }

    @ApiStatus.NonExtendable
    interface Colors extends Minecraft146Platform.Colors {

        @Nullable Color adobeColorMap();

        @Nullable Color blackColorMap();

        @Nullable Color blueColorMap();

        @Nullable Color brownColorMap();

        @Nullable Color cyanColorMap();

        @Nullable Color diamondColorMap();

        @Nullable Color emeraldColorMap();

        @Nullable Color goldColorMap();

        @Nullable Color grayColorMap();

        @Nullable Color greenColorMap();

        @Nullable Color lapisColorMap();

        @Nullable Color lightBlueColorMap();

        @Nullable Color limeColorMap();

        @Nullable Color magentaColorMap();

        @Nullable Color netherrackColorMap();

        @Nullable Color obsidianColorMap();

        @Nullable Color pinkColorMap();

        @Nullable Color purpleColorMap();

        @Nullable Color quartzColorMap();

        @Nullable Color redColorMap();

        @Nullable Color silverColorMap();

        @Nullable Color yellowColorMap();

    }

}
