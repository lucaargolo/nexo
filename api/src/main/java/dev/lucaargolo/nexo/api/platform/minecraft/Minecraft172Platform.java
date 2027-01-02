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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull SoundsMusic music();

        @NotNull SoundsMusicDisc musicDisc();

        @NotNull SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft161Platform.LootsChest chest();

        @NotNull Minecraft161Platform.LootsEntity entity();

        @NotNull LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft161Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft161Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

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

        @NotNull SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft100Platform.RenderLayers renderLayer();

        @NotNull Minecraft142Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull Minecraft100Platform.ColorsDye dye();

        @NotNull Minecraft146Platform.ColorsFirework firework();

        @NotNull ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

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
    interface SoundsBlock extends Minecraft142Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> glassBreak();

        @NotNull Feature.Identity<SoundBase> ladderStep();

        @NotNull Feature.Identity<SoundBase> noteBlockBasedrum();

        @NotNull Feature.Identity<SoundBase> noteBlockBass();

        @NotNull Feature.Identity<SoundBase> noteBlockHarp();

        @NotNull Feature.Identity<SoundBase> noteBlockHat();

        @NotNull Feature.Identity<SoundBase> noteBlockPling();

        @NotNull Feature.Identity<SoundBase> noteBlockSnare();

        @NotNull Feature.Identity<SoundBase> portalTravel();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft161Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> batLoop();

        @NotNull Feature.Identity<SoundBase> catHiss();

        @NotNull Feature.Identity<SoundBase> fireworkRocketBlast();

        @NotNull Feature.Identity<SoundBase> fireworkRocketBlastFar();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlast();

        @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlastFar();

        @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkle();

        @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkleFar();

        @NotNull Feature.Identity<SoundBase> genericDeath();

        @NotNull Feature.Identity<SoundBase> ghastScream();

        @NotNull Feature.Identity<SoundBase> hostileBigFall();

        @NotNull Feature.Identity<SoundBase> hostileDeath();

        @NotNull Feature.Identity<SoundBase> hostileHurt();

        @NotNull Feature.Identity<SoundBase> hostileSmallFall();

        @NotNull Feature.Identity<SoundBase> hostileSplash();

        @NotNull Feature.Identity<SoundBase> hostileSwim();

        @NotNull Feature.Identity<SoundBase> magmaCubeJump();

        @NotNull Feature.Identity<SoundBase> playerBigFall();

        @NotNull Feature.Identity<SoundBase> playerDeath();

        @NotNull Feature.Identity<SoundBase> playerHurt();

        @NotNull Feature.Identity<SoundBase> playerSmallFall();

        @NotNull Feature.Identity<SoundBase> playerSplash();

        @NotNull Feature.Identity<SoundBase> playerSwim();

        @NotNull Feature.Identity<SoundBase> slimeAttack();

        @NotNull Feature.Identity<SoundBase> tntPrimed();

        @NotNull Feature.Identity<SoundBase> wolfHowl();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusic {

        @NotNull Feature.Identity<SoundBase> creative();

        @NotNull Feature.Identity<SoundBase> credits();

        @NotNull Feature.Identity<SoundBase> dragon();

        @NotNull Feature.Identity<SoundBase> end();

        @NotNull Feature.Identity<SoundBase> game();

        @NotNull Feature.Identity<SoundBase> menu();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> _11();

        @NotNull Feature.Identity<SoundBase> _13();

        @NotNull Feature.Identity<SoundBase> blocks();

        @NotNull Feature.Identity<SoundBase> cat();

        @NotNull Feature.Identity<SoundBase> chirp();

        @NotNull Feature.Identity<SoundBase> far();

        @NotNull Feature.Identity<SoundBase> mall();

        @NotNull Feature.Identity<SoundBase> mellohi();

        @NotNull Feature.Identity<SoundBase> stal();

        @NotNull Feature.Identity<SoundBase> strad();

        @NotNull Feature.Identity<SoundBase> wait_();

        @NotNull Feature.Identity<SoundBase> ward();

    }

    @ApiStatus.NonExtendable
    interface SoundsUi {

        @NotNull Feature.Identity<SoundBase> buttonClick();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft146Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> item();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft161Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> acaciaLeaves();

        @NotNull Feature.Identity<LootBase> acaciaLog();

        @NotNull Feature.Identity<LootBase> acaciaPlanks();

        @NotNull Feature.Identity<LootBase> acaciaSapling();

        @NotNull Feature.Identity<LootBase> acaciaSlab();

        @NotNull Feature.Identity<LootBase> acaciaStairs();

        @NotNull Feature.Identity<LootBase> acaciaWood();

        @NotNull Feature.Identity<LootBase> allium();

        @NotNull Feature.Identity<LootBase> azureBluet();

        @NotNull Feature.Identity<LootBase> birchWood();

        @NotNull Feature.Identity<LootBase> blackStainedGlass();

        @NotNull Feature.Identity<LootBase> blackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blueOrchid();

        @NotNull Feature.Identity<LootBase> blueStainedGlass();

        @NotNull Feature.Identity<LootBase> blueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> brewingStand();

        @NotNull Feature.Identity<LootBase> brownStainedGlass();

        @NotNull Feature.Identity<LootBase> brownStainedGlassPane();

        @NotNull Feature.Identity<LootBase> chippedAnvil();

        @NotNull Feature.Identity<LootBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> comparator();

        @NotNull Feature.Identity<LootBase> creeperHead();

        @NotNull Feature.Identity<LootBase> cyanStainedGlass();

        @NotNull Feature.Identity<LootBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> damagedAnvil();

        @NotNull Feature.Identity<LootBase> darkOakLeaves();

        @NotNull Feature.Identity<LootBase> darkOakLog();

        @NotNull Feature.Identity<LootBase> darkOakPlanks();

        @NotNull Feature.Identity<LootBase> darkOakSapling();

        @NotNull Feature.Identity<LootBase> darkOakSlab();

        @NotNull Feature.Identity<LootBase> darkOakStairs();

        @NotNull Feature.Identity<LootBase> darkOakWood();

        @NotNull Feature.Identity<LootBase> grayStainedGlass();

        @NotNull Feature.Identity<LootBase> grayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> greenStainedGlass();

        @NotNull Feature.Identity<LootBase> greenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> jungleWood();

        @NotNull Feature.Identity<LootBase> largeFern();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> lilac();

        @NotNull Feature.Identity<LootBase> limeStainedGlass();

        @NotNull Feature.Identity<LootBase> limeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> magentaStainedGlass();

        @NotNull Feature.Identity<LootBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> melonStem();

        @NotNull Feature.Identity<LootBase> mushroomStem();

        @NotNull Feature.Identity<LootBase> oakWood();

        @NotNull Feature.Identity<LootBase> orangeStainedGlass();

        @NotNull Feature.Identity<LootBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> orangeTulip();

        @NotNull Feature.Identity<LootBase> oxeyeDaisy();

        @NotNull Feature.Identity<LootBase> packedIce();

        @NotNull Feature.Identity<LootBase> peony();

        @NotNull Feature.Identity<LootBase> pinkStainedGlass();

        @NotNull Feature.Identity<LootBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> pinkTulip();

        @NotNull Feature.Identity<LootBase> playerHead();

        @NotNull Feature.Identity<LootBase> podzol();

        @NotNull Feature.Identity<LootBase> pottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> pottedBirchSapling();

        @NotNull Feature.Identity<LootBase> pottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> pottedCactus();

        @NotNull Feature.Identity<LootBase> pottedDandelion();

        @NotNull Feature.Identity<LootBase> pottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> pottedDeadBush();

        @NotNull Feature.Identity<LootBase> pottedFern();

        @NotNull Feature.Identity<LootBase> pottedJungleSapling();

        @NotNull Feature.Identity<LootBase> pottedOakSapling();

        @NotNull Feature.Identity<LootBase> pottedPoppy();

        @NotNull Feature.Identity<LootBase> pottedRedMushroom();

        @NotNull Feature.Identity<LootBase> pottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> pumpkinStem();

        @NotNull Feature.Identity<LootBase> purpleStainedGlass();

        @NotNull Feature.Identity<LootBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> quartzPillar();

        @NotNull Feature.Identity<LootBase> redSand();

        @NotNull Feature.Identity<LootBase> redStainedGlass();

        @NotNull Feature.Identity<LootBase> redStainedGlassPane();

        @NotNull Feature.Identity<LootBase> redTulip();

        @NotNull Feature.Identity<LootBase> repeater();

        @NotNull Feature.Identity<LootBase> roseBush();

        @NotNull Feature.Identity<LootBase> skeletonSkull();

        @NotNull Feature.Identity<LootBase> slimeBlock();

        @NotNull Feature.Identity<LootBase> smoothQuartz();

        @NotNull Feature.Identity<LootBase> smoothSandstone();

        @NotNull Feature.Identity<LootBase> smoothStone();

        @NotNull Feature.Identity<LootBase> spruceWood();

        @NotNull Feature.Identity<LootBase> sunflower();

        @NotNull Feature.Identity<LootBase> tallGrass();

        @NotNull Feature.Identity<LootBase> waterCauldron();

        @NotNull Feature.Identity<LootBase> whiteStainedGlass();

        @NotNull Feature.Identity<LootBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> whiteTulip();

        @NotNull Feature.Identity<LootBase> witherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> yellowStainedGlass();

        @NotNull Feature.Identity<LootBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface LootsGameplay {

        @NotNull Feature.Identity<LootBase> fishing();

        @NotNull Feature.Identity<LootBase> fishingFish();

        @NotNull Feature.Identity<LootBase> fishingJunk();

        @NotNull Feature.Identity<LootBase> fishingTreasure();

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
    interface ImagesBlock extends Minecraft161Platform.ImagesBlock {

        @Nullable Resource<Image> dirtPodzolSide();

        @Nullable Resource<Image> dirtPodzolTop();

        @Nullable Resource<Image> doublePlantFernBottom();

        @Nullable Resource<Image> doublePlantFernTop();

        @Nullable Resource<Image> doublePlantGrassBottom();

        @Nullable Resource<Image> doublePlantGrassTop();

        @Nullable Resource<Image> doublePlantPaeoniaBottom();

        @Nullable Resource<Image> doublePlantPaeoniaTop();

        @Nullable Resource<Image> doublePlantRoseBottom();

        @Nullable Resource<Image> doublePlantRoseTop();

        @Nullable Resource<Image> doublePlantSunflowerBack();

        @Nullable Resource<Image> doublePlantSunflowerBottom();

        @Nullable Resource<Image> doublePlantSunflowerFront();

        @Nullable Resource<Image> doublePlantSunflowerTop();

        @Nullable Resource<Image> doublePlantSyringaBottom();

        @Nullable Resource<Image> doublePlantSyringaTop();

        @Nullable Resource<Image> flowerAllium();

        @Nullable Resource<Image> flowerBlueOrchid();

        @Nullable Resource<Image> flowerHoustonia();

        @Nullable Resource<Image> flowerOxeyeDaisy();

        @Nullable Resource<Image> flowerPaeonia();

        @Nullable Resource<Image> flowerTulipOrange();

        @Nullable Resource<Image> flowerTulipPink();

        @Nullable Resource<Image> flowerTulipRed();

        @Nullable Resource<Image> flowerTulipWhite();

        @Nullable Resource<Image> glassBlack();

        @Nullable Resource<Image> glassBlue();

        @Nullable Resource<Image> glassBrown();

        @Nullable Resource<Image> glassCyan();

        @Nullable Resource<Image> glassGray();

        @Nullable Resource<Image> glassGreen();

        @Nullable Resource<Image> glassLightBlue();

        @Nullable Resource<Image> glassLime();

        @Nullable Resource<Image> glassMagenta();

        @Nullable Resource<Image> glassOrange();

        @Nullable Resource<Image> glassPaneTopBlack();

        @Nullable Resource<Image> glassPaneTopBlue();

        @Nullable Resource<Image> glassPaneTopBrown();

        @Nullable Resource<Image> glassPaneTopCyan();

        @Nullable Resource<Image> glassPaneTopGray();

        @Nullable Resource<Image> glassPaneTopGreen();

        @Nullable Resource<Image> glassPaneTopLightBlue();

        @Nullable Resource<Image> glassPaneTopLime();

        @Nullable Resource<Image> glassPaneTopMagenta();

        @Nullable Resource<Image> glassPaneTopOrange();

        @Nullable Resource<Image> glassPaneTopPink();

        @Nullable Resource<Image> glassPaneTopPurple();

        @Nullable Resource<Image> glassPaneTopRed();

        @Nullable Resource<Image> glassPaneTopSilver();

        @Nullable Resource<Image> glassPaneTopWhite();

        @Nullable Resource<Image> glassPaneTopYellow();

        @Nullable Resource<Image> glassPink();

        @Nullable Resource<Image> glassPurple();

        @Nullable Resource<Image> glassRed();

        @Nullable Resource<Image> glassSilver();

        @Nullable Resource<Image> glassWhite();

        @Nullable Resource<Image> glassYellow();

        @Nullable Resource<Image> icePacked();

        @Nullable Resource<Image> leavesAcacia();

        @Nullable Resource<Image> leavesAcaciaOpaque();

        @Nullable Resource<Image> leavesBigOak();

        @Nullable Resource<Image> leavesBigOakOpaque();

        @Nullable Resource<Image> logAcacia();

        @Nullable Resource<Image> logAcaciaTop();

        @Nullable Resource<Image> logBigOak();

        @Nullable Resource<Image> logBigOakTop();

        @Nullable Resource<Image> planksAcacia();

        @Nullable Resource<Image> planksBigOak();

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> saplingAcacia();

        @Nullable Resource<Image> saplingRoofedOak();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft161Platform.ImagesGui {

        @Nullable Resource<Image> resourcePacks();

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

        @Nullable Resource<Image> fishClownfishRaw();

        @Nullable Resource<Image> fishCodCooked();

        @Nullable Resource<Image> fishCodRaw();

        @Nullable Resource<Image> fishPufferfishRaw();

        @Nullable Resource<Image> fishSalmonCooked();

        @Nullable Resource<Image> fishSalmonRaw();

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

        @Nullable Resource<Image> minecartCommandBlock();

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
    interface ModelsBlock extends Minecraft161Platform.ModelsBlock {

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> creeperHead();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> damagedAnvil();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> infestedChiseledStoneBricks();

        @Nullable Resource<Model> infestedCrackedStoneBricks();

        @Nullable Resource<Model> infestedMossyStoneBricks();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayStainedGlass();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> melonStem();

        @Nullable Resource<Model> mushroomStem();

        @Nullable Resource<Model> oakWallSign();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> playerHead();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pottedAcaciaSapling();

        @Nullable Resource<Model> pottedBirchSapling();

        @Nullable Resource<Model> pottedBrownMushroom();

        @Nullable Resource<Model> pottedCactus();

        @Nullable Resource<Model> pottedDandelion();

        @Nullable Resource<Model> pottedDarkOakSapling();

        @Nullable Resource<Model> pottedDeadBush();

        @Nullable Resource<Model> pottedFern();

        @Nullable Resource<Model> pottedJungleSapling();

        @Nullable Resource<Model> pottedOakSapling();

        @Nullable Resource<Model> pottedPoppy();

        @Nullable Resource<Model> pottedRedMushroom();

        @Nullable Resource<Model> pottedSpruceSapling();

        @Nullable Resource<Model> pumpkinStem();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redstoneWallTorch();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> skeletonSkull();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> wallTorch();

        @Nullable Resource<Model> waterCauldron();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> witherSkeletonSkull();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft161Platform.ModelsItem {

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> damagedAnvil();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> enchantedGoldenApple();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> infestedChiseledStoneBricks();

        @Nullable Resource<Model> infestedCrackedStoneBricks();

        @Nullable Resource<Model> infestedMossyStoneBricks();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayStainedGlass();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> tropicalFish();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> witherSpawnEgg();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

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
    interface ColorsMap extends Minecraft100Platform.ColorsMap {

        @Nullable Color adobeColor();

        @Nullable Color blackColor();

        @Nullable Color blueColor();

        @Nullable Color brownColor();

        @Nullable Color cyanColor();

        @Nullable Color diamondColor();

        @Nullable Color emeraldColor();

        @Nullable Color goldColor();

        @Nullable Color grayColor();

        @Nullable Color greenColor();

        @Nullable Color lapisColor();

        @Nullable Color lightBlueColor();

        @Nullable Color limeColor();

        @Nullable Color magentaColor();

        @Nullable Color netherrackColor();

        @Nullable Color obsidianColor();

        @Nullable Color pinkColor();

        @Nullable Color purpleColor();

        @Nullable Color quartzColor();

        @Nullable Color redColor();

        @Nullable Color silverColor();

        @Nullable Color yellowColor();

    }

}
