package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1110Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft1102Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft191Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft190Platform.Keys keys();

    @NotNull Minecraft190Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull SoundsItem item();

        @NotNull Minecraft190Platform.SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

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
    interface Blocks extends Minecraft190Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> blackShulkerBox();

        @NotNull Feature.Identity<BlockBase> blueShulkerBox();

        @NotNull Feature.Identity<BlockBase> boneBlock();

        @NotNull Feature.Identity<BlockBase> brownShulkerBox();

        @NotNull Feature.Identity<BlockBase> cyanShulkerBox();

        @NotNull Feature.Identity<BlockBase> grayShulkerBox();

        @NotNull Feature.Identity<BlockBase> greenShulkerBox();

        @NotNull Feature.Identity<BlockBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<BlockBase> limeShulkerBox();

        @NotNull Feature.Identity<BlockBase> magentaShulkerBox();

        @NotNull Feature.Identity<BlockBase> magmaBlock();

        @NotNull Feature.Identity<BlockBase> netherWartBlock();

        @NotNull Feature.Identity<BlockBase> observer();

        @NotNull Feature.Identity<BlockBase> orangeShulkerBox();

        @NotNull Feature.Identity<BlockBase> pinkShulkerBox();

        @NotNull Feature.Identity<BlockBase> redNetherBricks();

        @NotNull Feature.Identity<BlockBase> redShulkerBox();

        @NotNull Feature.Identity<BlockBase> shulkerBox();

        @NotNull Feature.Identity<BlockBase> structureVoid();

        @NotNull Feature.Identity<BlockBase> whiteShulkerBox();

        @NotNull Feature.Identity<BlockBase> yellowShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1100Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackShulkerBox();

        @NotNull Feature.Identity<ItemBase> blueShulkerBox();

        @NotNull Feature.Identity<ItemBase> brownShulkerBox();

        @NotNull Feature.Identity<ItemBase> cyanShulkerBox();

        @NotNull Feature.Identity<ItemBase> grayShulkerBox();

        @NotNull Feature.Identity<ItemBase> greenShulkerBox();

        @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<ItemBase> lightGrayShulkerBox();

        @NotNull Feature.Identity<ItemBase> limeShulkerBox();

        @NotNull Feature.Identity<ItemBase> magentaShulkerBox();

        @NotNull Feature.Identity<ItemBase> observer();

        @NotNull Feature.Identity<ItemBase> orangeShulkerBox();

        @NotNull Feature.Identity<ItemBase> pinkShulkerBox();

        @NotNull Feature.Identity<ItemBase> redShulkerBox();

        @NotNull Feature.Identity<ItemBase> shulkerBox();

        @NotNull Feature.Identity<ItemBase> shulkerShell();

        @NotNull Feature.Identity<ItemBase> totemOfUndying();

        @NotNull Feature.Identity<ItemBase> whiteShulkerBox();

        @NotNull Feature.Identity<ItemBase> yellowShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> areaEffectCloud();

        @NotNull Feature.Identity<EntityBase> armorStand();

        @NotNull Feature.Identity<EntityBase> arrow();

        @NotNull Feature.Identity<EntityBase> bat();

        @NotNull Feature.Identity<EntityBase> blaze();

        @NotNull Feature.Identity<EntityBase> boat();

        @NotNull Feature.Identity<EntityBase> caveSpider();

        @NotNull Feature.Identity<EntityBase> chestMinecart();

        @NotNull Feature.Identity<EntityBase> chicken();

        @NotNull Feature.Identity<EntityBase> commandBlockMinecart();

        @NotNull Feature.Identity<EntityBase> cow();

        @NotNull Feature.Identity<EntityBase> creeper();

        @NotNull Feature.Identity<EntityBase> donkey();

        @NotNull Feature.Identity<EntityBase> dragonFireball();

        @NotNull Feature.Identity<EntityBase> egg();

        @NotNull Feature.Identity<EntityBase> elderGuardian();

        @NotNull Feature.Identity<EntityBase> endCrystal();

        @NotNull Feature.Identity<EntityBase> enderDragon();

        @NotNull Feature.Identity<EntityBase> enderPearl();

        @NotNull Feature.Identity<EntityBase> enderman();

        @NotNull Feature.Identity<EntityBase> endermite();

        @NotNull Feature.Identity<EntityBase> evoker();

        @NotNull Feature.Identity<EntityBase> evokerFangs();

        @NotNull Feature.Identity<EntityBase> experienceBottle();

        @NotNull Feature.Identity<EntityBase> experienceOrb();

        @NotNull Feature.Identity<EntityBase> eyeOfEnder();

        @NotNull Feature.Identity<EntityBase> fallingBlock();

        @NotNull Feature.Identity<EntityBase> fireball();

        @NotNull Feature.Identity<EntityBase> fireworkRocket();

        @NotNull Feature.Identity<EntityBase> furnaceMinecart();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> guardian();

        @NotNull Feature.Identity<EntityBase> hopperMinecart();

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> husk();

        @NotNull Feature.Identity<EntityBase> ironGolem();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> leashKnot();

        @NotNull Feature.Identity<EntityBase> llama();

        @NotNull Feature.Identity<EntityBase> llamaSpit();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> mule();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> painting();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> polarBear();

        @NotNull Feature.Identity<EntityBase> potion();

        @NotNull Feature.Identity<EntityBase> rabbit();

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

        @NotNull Feature.Identity<EntityBase> tnt();

        @NotNull Feature.Identity<EntityBase> tntMinecart();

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

        @NotNull Feature.Identity<EntityBase> zombieVillager();

        @NotNull Feature.Identity<EntityBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1100Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> shulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> shulkerBoxOpen();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1100Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> elderGuardianFlop();

        @NotNull Feature.Identity<SoundBase> evokerAmbient();

        @NotNull Feature.Identity<SoundBase> evokerCastSpell();

        @NotNull Feature.Identity<SoundBase> evokerDeath();

        @NotNull Feature.Identity<SoundBase> evokerHurt();

        @NotNull Feature.Identity<SoundBase> evokerPrepareAttack();

        @NotNull Feature.Identity<SoundBase> evokerPrepareSummon();

        @NotNull Feature.Identity<SoundBase> evokerPrepareWololo();

        @NotNull Feature.Identity<SoundBase> evokerFangsAttack();

        @NotNull Feature.Identity<SoundBase> llamaAmbient();

        @NotNull Feature.Identity<SoundBase> llamaAngry();

        @NotNull Feature.Identity<SoundBase> llamaChest();

        @NotNull Feature.Identity<SoundBase> llamaDeath();

        @NotNull Feature.Identity<SoundBase> llamaEat();

        @NotNull Feature.Identity<SoundBase> llamaHurt();

        @NotNull Feature.Identity<SoundBase> llamaSpit();

        @NotNull Feature.Identity<SoundBase> llamaStep();

        @NotNull Feature.Identity<SoundBase> llamaSwag();

        @NotNull Feature.Identity<SoundBase> muleChest();

        @NotNull Feature.Identity<SoundBase> vexAmbient();

        @NotNull Feature.Identity<SoundBase> vexCharge();

        @NotNull Feature.Identity<SoundBase> vexDeath();

        @NotNull Feature.Identity<SoundBase> vexHurt();

        @NotNull Feature.Identity<SoundBase> vindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> vindicatorDeath();

        @NotNull Feature.Identity<SoundBase> vindicatorHurt();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft190Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipElytra();

        @NotNull Feature.Identity<SoundBase> bottleEmpty();

        @NotNull Feature.Identity<SoundBase> totemUse();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1100Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> spit();

        @NotNull Feature.Identity<ParticleBase> totemOfUndying();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft190Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> blackShulkerBox();

        @NotNull Feature.Identity<LootBase> blueShulkerBox();

        @NotNull Feature.Identity<LootBase> boneBlock();

        @NotNull Feature.Identity<LootBase> brownShulkerBox();

        @NotNull Feature.Identity<LootBase> cyanShulkerBox();

        @NotNull Feature.Identity<LootBase> grayShulkerBox();

        @NotNull Feature.Identity<LootBase> greenShulkerBox();

        @NotNull Feature.Identity<LootBase> lightBlueShulkerBox();

        @NotNull Feature.Identity<LootBase> limeShulkerBox();

        @NotNull Feature.Identity<LootBase> magentaShulkerBox();

        @NotNull Feature.Identity<LootBase> magmaBlock();

        @NotNull Feature.Identity<LootBase> netherWartBlock();

        @NotNull Feature.Identity<LootBase> observer();

        @NotNull Feature.Identity<LootBase> orangeShulkerBox();

        @NotNull Feature.Identity<LootBase> pinkShulkerBox();

        @NotNull Feature.Identity<LootBase> redNetherBricks();

        @NotNull Feature.Identity<LootBase> redShulkerBox();

        @NotNull Feature.Identity<LootBase> shulkerBox();

        @NotNull Feature.Identity<LootBase> whiteShulkerBox();

        @NotNull Feature.Identity<LootBase> yellowShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft191Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> woodlandMansion();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1100Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> donkey();

        @NotNull Feature.Identity<LootBase> enderDragon();

        @NotNull Feature.Identity<LootBase> evoker();

        @NotNull Feature.Identity<LootBase> husk();

        @NotNull Feature.Identity<LootBase> llama();

        @NotNull Feature.Identity<LootBase> mule();

        @NotNull Feature.Identity<LootBase> vex();

        @NotNull Feature.Identity<LootBase> villager();

        @NotNull Feature.Identity<LootBase> vindicator();

        @NotNull Feature.Identity<LootBase> zombieVillager();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft1100Platform.Structures {

        @NotNull Feature.Identity<StructureBase> mansion();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1100Platform.Commands {

        @NotNull Feature.Identity<CommandBase> locate();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1100Platform.ImagesBlock {

        @Nullable Resource<Image> observerBack();

        @Nullable Resource<Image> observerBackLit();

        @Nullable Resource<Image> observerFront();

        @Nullable Resource<Image> observerSide();

        @Nullable Resource<Image> observerTop();

        @Nullable Resource<Image> shulkerTopBlack();

        @Nullable Resource<Image> shulkerTopBlue();

        @Nullable Resource<Image> shulkerTopBrown();

        @Nullable Resource<Image> shulkerTopCyan();

        @Nullable Resource<Image> shulkerTopGray();

        @Nullable Resource<Image> shulkerTopGreen();

        @Nullable Resource<Image> shulkerTopLightBlue();

        @Nullable Resource<Image> shulkerTopLime();

        @Nullable Resource<Image> shulkerTopMagenta();

        @Nullable Resource<Image> shulkerTopOrange();

        @Nullable Resource<Image> shulkerTopPink();

        @Nullable Resource<Image> shulkerTopPurple();

        @Nullable Resource<Image> shulkerTopRed();

        @Nullable Resource<Image> shulkerTopSilver();

        @Nullable Resource<Image> shulkerTopWhite();

        @Nullable Resource<Image> shulkerTopYellow();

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

        @Nullable Resource<Image> blaze();

        @Nullable Resource<Image> boatBoatAcacia();

        @Nullable Resource<Image> boatBoatBirch();

        @Nullable Resource<Image> boatBoatDarkoak();

        @Nullable Resource<Image> boatBoatJungle();

        @Nullable Resource<Image> boatBoatOak();

        @Nullable Resource<Image> boatBoatSpruce();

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

        @Nullable Resource<Image> cowCow();

        @Nullable Resource<Image> cowMooshroom();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> enchantingTableBook();

        @Nullable Resource<Image> endGatewayBeam();

        @Nullable Resource<Image> endPortal();

        @Nullable Resource<Image> endercrystalEndercrystal();

        @Nullable Resource<Image> endercrystalEndercrystalBeam();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> enderdragonDragonFireball();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> endermite();

        @Nullable Resource<Image> experienceOrb();

        @Nullable Resource<Image> explosion();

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

        @Nullable Resource<Image> illagerFangs();

        @Nullable Resource<Image> illagerVex();

        @Nullable Resource<Image> illagerVexCharging();

        @Nullable Resource<Image> illagerVindicator();

        @Nullable Resource<Image> ironGolem();

        @Nullable Resource<Image> leadKnot();

        @Nullable Resource<Image> llamaDecorDecorBlack();

        @Nullable Resource<Image> llamaDecorDecorBlue();

        @Nullable Resource<Image> llamaDecorDecorBrown();

        @Nullable Resource<Image> llamaDecorDecorCyan();

        @Nullable Resource<Image> llamaDecorDecorGray();

        @Nullable Resource<Image> llamaDecorDecorGreen();

        @Nullable Resource<Image> llamaDecorDecorLightBlue();

        @Nullable Resource<Image> llamaDecorDecorLime();

        @Nullable Resource<Image> llamaDecorDecorMagenta();

        @Nullable Resource<Image> llamaDecorDecorOrange();

        @Nullable Resource<Image> llamaDecorDecorPink();

        @Nullable Resource<Image> llamaDecorDecorPurple();

        @Nullable Resource<Image> llamaDecorDecorRed();

        @Nullable Resource<Image> llamaDecorDecorSilver();

        @Nullable Resource<Image> llamaDecorDecorWhite();

        @Nullable Resource<Image> llamaDecorDecorYellow();

        @Nullable Resource<Image> llamaLlama();

        @Nullable Resource<Image> llamaLlamaBrown();

        @Nullable Resource<Image> llamaLlamaCreamy();

        @Nullable Resource<Image> llamaLlamaGray();

        @Nullable Resource<Image> llamaLlamaWhite();

        @Nullable Resource<Image> llamaSpit();

        @Nullable Resource<Image> minecart();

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

        @Nullable Resource<Image> shulkerShulkerBlack();

        @Nullable Resource<Image> shulkerShulkerBlue();

        @Nullable Resource<Image> shulkerShulkerBrown();

        @Nullable Resource<Image> shulkerShulkerCyan();

        @Nullable Resource<Image> shulkerShulkerGray();

        @Nullable Resource<Image> shulkerShulkerGreen();

        @Nullable Resource<Image> shulkerShulkerLightBlue();

        @Nullable Resource<Image> shulkerShulkerLime();

        @Nullable Resource<Image> shulkerShulkerMagenta();

        @Nullable Resource<Image> shulkerShulkerOrange();

        @Nullable Resource<Image> shulkerShulkerPink();

        @Nullable Resource<Image> shulkerShulkerPurple();

        @Nullable Resource<Image> shulkerShulkerRed();

        @Nullable Resource<Image> shulkerShulkerSilver();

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

        @Nullable Resource<Image> snowman();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squid();

        @Nullable Resource<Image> steve();

        @Nullable Resource<Image> sweep();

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
    interface ImagesGui extends Minecraft190Platform.ImagesGui {

        @Nullable Resource<Image> containerShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> appleGolden();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bannerOverlay();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> bed();

        @Nullable Resource<Image> beefCooked();

        @Nullable Resource<Image> beefRaw();

        @Nullable Resource<Image> beetroot();

        @Nullable Resource<Image> beetrootSeeds();

        @Nullable Resource<Image> beetrootSoup();

        @Nullable Resource<Image> birchBoat();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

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

        @Nullable Resource<Image> brokenElytra();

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

        @Nullable Resource<Image> chorusFruit();

        @Nullable Resource<Image> chorusFruitPopped();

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

        @Nullable Resource<Image> cookie();

        @Nullable Resource<Image> darkOakBoat();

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

        @Nullable Resource<Image> doorAcacia();

        @Nullable Resource<Image> doorBirch();

        @Nullable Resource<Image> doorDarkOak();

        @Nullable Resource<Image> doorIron();

        @Nullable Resource<Image> doorJungle();

        @Nullable Resource<Image> doorSpruce();

        @Nullable Resource<Image> doorWood();

        @Nullable Resource<Image> dragonBreath();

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

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> emptyArmorSlotShield();

        @Nullable Resource<Image> endCrystal();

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

        @Nullable Resource<Image> jungleBoat();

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

        @Nullable Resource<Image> mapFilledMarkings();

        @Nullable Resource<Image> melon();

        @Nullable Resource<Image> melonSpeckled();

        @Nullable Resource<Image> minecartChest();

        @Nullable Resource<Image> minecartCommandBlock();

        @Nullable Resource<Image> minecartFurnace();

        @Nullable Resource<Image> minecartHopper();

        @Nullable Resource<Image> minecartNormal();

        @Nullable Resource<Image> minecartTnt();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> muttonCooked();

        @Nullable Resource<Image> muttonRaw();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> netherbrick();

        @Nullable Resource<Image> oakBoat();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> porkchopCooked();

        @Nullable Resource<Image> porkchopRaw();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potatoBaked();

        @Nullable Resource<Image> potatoPoisonous();

        @Nullable Resource<Image> potionBottleDrinkable();

        @Nullable Resource<Image> potionBottleEmpty();

        @Nullable Resource<Image> potionBottleLingering();

        @Nullable Resource<Image> potionBottleSplash();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbitCooked();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitRaw();

        @Nullable Resource<Image> rabbitStew();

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

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> slimeball();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spiderEyeFermented();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> structureVoid();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> totem();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> woodAxe();

        @Nullable Resource<Image> woodHoe();

        @Nullable Resource<Image> woodPickaxe();

        @Nullable Resource<Image> woodShovel();

        @Nullable Resource<Image> woodSword();

        @Nullable Resource<Image> woodenArmorstand();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> acaciaBark();

        @Nullable Resource<Model> acaciaDoorBottom();

        @Nullable Resource<Model> acaciaDoorBottomRh();

        @Nullable Resource<Model> acaciaDoorTop();

        @Nullable Resource<Model> acaciaDoorTopRh();

        @Nullable Resource<Model> acaciaFenceGateClosed();

        @Nullable Resource<Model> acaciaFenceGateOpen();

        @Nullable Resource<Model> acaciaFenceInventory();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaFenceSide();

        @Nullable Resource<Model> acaciaInnerStairs();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaOuterStairs();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaWallGateClosed();

        @Nullable Resource<Model> acaciaWallGateOpen();

        @Nullable Resource<Model> activatorRailActiveFlat();

        @Nullable Resource<Model> activatorRailActiveRaisedNe();

        @Nullable Resource<Model> activatorRailActiveRaisedSw();

        @Nullable Resource<Model> activatorRailFlat();

        @Nullable Resource<Model> activatorRailRaisedNe();

        @Nullable Resource<Model> activatorRailRaisedSw();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSmooth();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> anvilSlightlyDamaged();

        @Nullable Resource<Model> anvilUndamaged();

        @Nullable Resource<Model> anvilVeryDamaged();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedFoot();

        @Nullable Resource<Model> bedHead();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> beetrootsStage0();

        @Nullable Resource<Model> beetrootsStage1();

        @Nullable Resource<Model> beetrootsStage2();

        @Nullable Resource<Model> beetrootsStage3();

        @Nullable Resource<Model> birchBark();

        @Nullable Resource<Model> birchDoorBottom();

        @Nullable Resource<Model> birchDoorBottomRh();

        @Nullable Resource<Model> birchDoorTop();

        @Nullable Resource<Model> birchDoorTopRh();

        @Nullable Resource<Model> birchFenceGateClosed();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchFenceSide();

        @Nullable Resource<Model> birchInnerStairs();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchOuterStairs();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchWallGateClosed();

        @Nullable Resource<Model> birchWallGateOpen();

        @Nullable Resource<Model> blackStainedGlassPaneNoside();

        @Nullable Resource<Model> blackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blackStainedGlassPanePost();

        @Nullable Resource<Model> blackStainedGlassPaneSide();

        @Nullable Resource<Model> blackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> block();

        @Nullable Resource<Model> blueStainedGlassPaneNoside();

        @Nullable Resource<Model> blueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blueStainedGlassPanePost();

        @Nullable Resource<Model> blueStainedGlassPaneSide();

        @Nullable Resource<Model> blueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brewingStandBottle0();

        @Nullable Resource<Model> brewingStandBottle1();

        @Nullable Resource<Model> brewingStandBottle2();

        @Nullable Resource<Model> brewingStandEmpty0();

        @Nullable Resource<Model> brewingStandEmpty1();

        @Nullable Resource<Model> brewingStandEmpty2();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickInnerStairs();

        @Nullable Resource<Model> brickOuterStairs();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlockC();

        @Nullable Resource<Model> brownMushroomBlockCapAll();

        @Nullable Resource<Model> brownMushroomBlockE();

        @Nullable Resource<Model> brownMushroomBlockInsideAll();

        @Nullable Resource<Model> brownMushroomBlockN();

        @Nullable Resource<Model> brownMushroomBlockNe();

        @Nullable Resource<Model> brownMushroomBlockNw();

        @Nullable Resource<Model> brownMushroomBlockS();

        @Nullable Resource<Model> brownMushroomBlockSe();

        @Nullable Resource<Model> brownMushroomBlockStem();

        @Nullable Resource<Model> brownMushroomBlockStemAll();

        @Nullable Resource<Model> brownMushroomBlockSw();

        @Nullable Resource<Model> brownMushroomBlockW();

        @Nullable Resource<Model> brownStainedGlassPaneNoside();

        @Nullable Resource<Model> brownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> brownStainedGlassPanePost();

        @Nullable Resource<Model> brownStainedGlassPaneSide();

        @Nullable Resource<Model> brownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> cakeUneaten();

        @Nullable Resource<Model> carpet();

        @Nullable Resource<Model> carpetBlack();

        @Nullable Resource<Model> carpetBlue();

        @Nullable Resource<Model> carpetBrown();

        @Nullable Resource<Model> carpetCyan();

        @Nullable Resource<Model> carpetGray();

        @Nullable Resource<Model> carpetGreen();

        @Nullable Resource<Model> carpetLightBlue();

        @Nullable Resource<Model> carpetLime();

        @Nullable Resource<Model> carpetMagenta();

        @Nullable Resource<Model> carpetOrange();

        @Nullable Resource<Model> carpetPink();

        @Nullable Resource<Model> carpetPurple();

        @Nullable Resource<Model> carpetRed();

        @Nullable Resource<Model> carpetSilver();

        @Nullable Resource<Model> carpetWhite();

        @Nullable Resource<Model> carpetYellow();

        @Nullable Resource<Model> carrotsStage0();

        @Nullable Resource<Model> carrotsStage1();

        @Nullable Resource<Model> carrotsStage2();

        @Nullable Resource<Model> carrotsStage3();

        @Nullable Resource<Model> cauldronEmpty();

        @Nullable Resource<Model> cauldronLevel1();

        @Nullable Resource<Model> cauldronLevel2();

        @Nullable Resource<Model> cauldronLevel3();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainCommandBlockConditional();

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

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallMossyInventory();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cobblestoneWallSide();

        @Nullable Resource<Model> cocoaAge0S();

        @Nullable Resource<Model> cocoaAge1S();

        @Nullable Resource<Model> cocoaAge2S();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockConditional();

        @Nullable Resource<Model> comparatorLit();

        @Nullable Resource<Model> comparatorLitSubtract();

        @Nullable Resource<Model> comparatorUnlit();

        @Nullable Resource<Model> comparatorUnlitSubtract();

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

        @Nullable Resource<Model> cyanStainedGlassPaneNoside();

        @Nullable Resource<Model> cyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> cyanStainedGlassPanePost();

        @Nullable Resource<Model> cyanStainedGlassPaneSide();

        @Nullable Resource<Model> cyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> daisy();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakBark();

        @Nullable Resource<Model> darkOakDoorBottom();

        @Nullable Resource<Model> darkOakDoorBottomRh();

        @Nullable Resource<Model> darkOakDoorTop();

        @Nullable Resource<Model> darkOakDoorTopRh();

        @Nullable Resource<Model> darkOakFenceGateClosed();

        @Nullable Resource<Model> darkOakFenceGateOpen();

        @Nullable Resource<Model> darkOakFenceInventory();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakFenceSide();

        @Nullable Resource<Model> darkOakInnerStairs();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakOuterStairs();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakWallGateClosed();

        @Nullable Resource<Model> darkOakWallGateOpen();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> daylightDetectorInverted();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> detectorRailFlat();

        @Nullable Resource<Model> detectorRailPoweredFlat();

        @Nullable Resource<Model> detectorRailPoweredRaisedNe();

        @Nullable Resource<Model> detectorRailPoweredRaisedSw();

        @Nullable Resource<Model> detectorRailRaisedNe();

        @Nullable Resource<Model> detectorRailRaisedSw();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSmooth();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dispenserVertical();

        @Nullable Resource<Model> doorBottom();

        @Nullable Resource<Model> doorBottomRh();

        @Nullable Resource<Model> doorTop();

        @Nullable Resource<Model> doorTopRh();

        @Nullable Resource<Model> doubleFernBottom();

        @Nullable Resource<Model> doubleFernTop();

        @Nullable Resource<Model> doubleGrassBottom();

        @Nullable Resource<Model> doubleGrassTop();

        @Nullable Resource<Model> doublePaeoniaBottom();

        @Nullable Resource<Model> doublePaeoniaTop();

        @Nullable Resource<Model> doubleRoseBottom();

        @Nullable Resource<Model> doubleRoseTop();

        @Nullable Resource<Model> doubleStone();

        @Nullable Resource<Model> doubleStoneTop();

        @Nullable Resource<Model> doubleSunflowerBottom();

        @Nullable Resource<Model> doubleSunflowerTop();

        @Nullable Resource<Model> doubleSyringaBottom();

        @Nullable Resource<Model> doubleSyringaTop();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTableBase();

        @Nullable Resource<Model> endBricks();

        @Nullable Resource<Model> endPortalFrameEmpty();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> farmlandDry();

        @Nullable Resource<Model> farmlandMoist();

        @Nullable Resource<Model> fenceGateClosed();

        @Nullable Resource<Model> fenceGateOpen();

        @Nullable Resource<Model> fenceInventory();

        @Nullable Resource<Model> fencePost();

        @Nullable Resource<Model> fenceSide();

        @Nullable Resource<Model> fern();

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

        @Nullable Resource<Model> flowerPotAcacia();

        @Nullable Resource<Model> flowerPotAllium();

        @Nullable Resource<Model> flowerPotBirch();

        @Nullable Resource<Model> flowerPotCactus();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> flowerPotDaisy();

        @Nullable Resource<Model> flowerPotDandelion();

        @Nullable Resource<Model> flowerPotDarkOak();

        @Nullable Resource<Model> flowerPotDeadBush();

        @Nullable Resource<Model> flowerPotFern();

        @Nullable Resource<Model> flowerPotHoustonia();

        @Nullable Resource<Model> flowerPotJungle();

        @Nullable Resource<Model> flowerPotMushroomBrown();

        @Nullable Resource<Model> flowerPotMushroomRed();

        @Nullable Resource<Model> flowerPotOak();

        @Nullable Resource<Model> flowerPotOrchid();

        @Nullable Resource<Model> flowerPotRose();

        @Nullable Resource<Model> flowerPotSpruce();

        @Nullable Resource<Model> flowerPotTulipOrange();

        @Nullable Resource<Model> flowerPotTulipPink();

        @Nullable Resource<Model> flowerPotTulipRed();

        @Nullable Resource<Model> flowerPotTulipWhite();

        @Nullable Resource<Model> frostedIce0();

        @Nullable Resource<Model> frostedIce1();

        @Nullable Resource<Model> frostedIce2();

        @Nullable Resource<Model> frostedIce3();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBlack();

        @Nullable Resource<Model> glassBlue();

        @Nullable Resource<Model> glassBrown();

        @Nullable Resource<Model> glassCyan();

        @Nullable Resource<Model> glassGray();

        @Nullable Resource<Model> glassGreen();

        @Nullable Resource<Model> glassLightBlue();

        @Nullable Resource<Model> glassLime();

        @Nullable Resource<Model> glassMagenta();

        @Nullable Resource<Model> glassOrange();

        @Nullable Resource<Model> glassPaneNoside();

        @Nullable Resource<Model> glassPaneNosideAlt();

        @Nullable Resource<Model> glassPanePost();

        @Nullable Resource<Model> glassPaneSide();

        @Nullable Resource<Model> glassPaneSideAlt();

        @Nullable Resource<Model> glassPink();

        @Nullable Resource<Model> glassPurple();

        @Nullable Resource<Model> glassRed();

        @Nullable Resource<Model> glassSilver();

        @Nullable Resource<Model> glassWhite();

        @Nullable Resource<Model> glassYellow();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenRailActiveFlat();

        @Nullable Resource<Model> goldenRailActiveRaisedNe();

        @Nullable Resource<Model> goldenRailActiveRaisedSw();

        @Nullable Resource<Model> goldenRailFlat();

        @Nullable Resource<Model> goldenRailRaisedNe();

        @Nullable Resource<Model> goldenRailRaisedSw();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSmooth();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassNormal();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> grassSnowed();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayStainedGlassPaneNoside();

        @Nullable Resource<Model> grayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> grayStainedGlassPanePost();

        @Nullable Resource<Model> grayStainedGlassPaneSide();

        @Nullable Resource<Model> grayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenStainedGlassPaneNoside();

        @Nullable Resource<Model> greenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> greenStainedGlassPanePost();

        @Nullable Resource<Model> greenStainedGlassPaneSide();

        @Nullable Resource<Model> greenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> halfSlab();

        @Nullable Resource<Model> halfSlabAcacia();

        @Nullable Resource<Model> halfSlabBirch();

        @Nullable Resource<Model> halfSlabBrick();

        @Nullable Resource<Model> halfSlabCobblestone();

        @Nullable Resource<Model> halfSlabDarkOak();

        @Nullable Resource<Model> halfSlabJungle();

        @Nullable Resource<Model> halfSlabNetherBrick();

        @Nullable Resource<Model> halfSlabOak();

        @Nullable Resource<Model> halfSlabPurpur();

        @Nullable Resource<Model> halfSlabQuartz();

        @Nullable Resource<Model> halfSlabRedSandstone();

        @Nullable Resource<Model> halfSlabSandstone();

        @Nullable Resource<Model> halfSlabSpruce();

        @Nullable Resource<Model> halfSlabStone();

        @Nullable Resource<Model> halfSlabStoneBrick();

        @Nullable Resource<Model> hardenedClay();

        @Nullable Resource<Model> hardenedClayBlack();

        @Nullable Resource<Model> hardenedClayBlue();

        @Nullable Resource<Model> hardenedClayBrown();

        @Nullable Resource<Model> hardenedClayCyan();

        @Nullable Resource<Model> hardenedClayGray();

        @Nullable Resource<Model> hardenedClayGreen();

        @Nullable Resource<Model> hardenedClayLightBlue();

        @Nullable Resource<Model> hardenedClayLime();

        @Nullable Resource<Model> hardenedClayMagenta();

        @Nullable Resource<Model> hardenedClayOrange();

        @Nullable Resource<Model> hardenedClayPink();

        @Nullable Resource<Model> hardenedClayPurple();

        @Nullable Resource<Model> hardenedClayRed();

        @Nullable Resource<Model> hardenedClaySilver();

        @Nullable Resource<Model> hardenedClayWhite();

        @Nullable Resource<Model> hardenedClayYellow();

        @Nullable Resource<Model> hay();

        @Nullable Resource<Model> heavyPressurePlateDown();

        @Nullable Resource<Model> heavyPressurePlateUp();

        @Nullable Resource<Model> hopperDown();

        @Nullable Resource<Model> hopperSide();

        @Nullable Resource<Model> houstonia();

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

        @Nullable Resource<Model> ironDoorBottomRh();

        @Nullable Resource<Model> ironDoorTop();

        @Nullable Resource<Model> ironDoorTopRh();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironTrapdoorBottom();

        @Nullable Resource<Model> ironTrapdoorOpen();

        @Nullable Resource<Model> ironTrapdoorTop();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> itemFrameMap();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBark();

        @Nullable Resource<Model> jungleDoorBottom();

        @Nullable Resource<Model> jungleDoorBottomRh();

        @Nullable Resource<Model> jungleDoorTop();

        @Nullable Resource<Model> jungleDoorTopRh();

        @Nullable Resource<Model> jungleFenceGateClosed();

        @Nullable Resource<Model> jungleFenceGateOpen();

        @Nullable Resource<Model> jungleFenceInventory();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleFenceSide();

        @Nullable Resource<Model> jungleInnerStairs();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleOuterStairs();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleWallGateClosed();

        @Nullable Resource<Model> jungleWallGateOpen();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> leaves();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> leverOff();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightBlueStainedGlassPanePost();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightPressurePlateDown();

        @Nullable Resource<Model> lightPressurePlateUp();

        @Nullable Resource<Model> limeStainedGlassPaneNoside();

        @Nullable Resource<Model> limeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> limeStainedGlassPanePost();

        @Nullable Resource<Model> limeStainedGlassPaneSide();

        @Nullable Resource<Model> limeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litFurnace();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> litRedstoneLamp();

        @Nullable Resource<Model> litRedstoneOre();

        @Nullable Resource<Model> litRedstoneTorch();

        @Nullable Resource<Model> litRedstoneTorchWall();

        @Nullable Resource<Model> magentaStainedGlassPaneNoside();

        @Nullable Resource<Model> magentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> magentaStainedGlassPanePost();

        @Nullable Resource<Model> magentaStainedGlassPaneSide();

        @Nullable Resource<Model> magentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magma();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonStemFruit();

        @Nullable Resource<Model> melonStemGrowth0();

        @Nullable Resource<Model> melonStemGrowth1();

        @Nullable Resource<Model> melonStemGrowth2();

        @Nullable Resource<Model> melonStemGrowth3();

        @Nullable Resource<Model> melonStemGrowth4();

        @Nullable Resource<Model> melonStemGrowth5();

        @Nullable Resource<Model> melonStemGrowth6();

        @Nullable Resource<Model> melonStemGrowth7();

        @Nullable Resource<Model> mobSpawnerCage();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWallPost();

        @Nullable Resource<Model> mossyCobblestoneWallSide();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFenceInventory();

        @Nullable Resource<Model> netherBrickFencePost();

        @Nullable Resource<Model> netherBrickFenceSide();

        @Nullable Resource<Model> netherBrickInnerStairs();

        @Nullable Resource<Model> netherBrickOuterStairs();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherWartStage0();

        @Nullable Resource<Model> netherWartStage1();

        @Nullable Resource<Model> netherWartStage2();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> normalRailCurved();

        @Nullable Resource<Model> normalRailFlat();

        @Nullable Resource<Model> normalRailRaisedNe();

        @Nullable Resource<Model> normalRailRaisedSw();

        @Nullable Resource<Model> normalTorch();

        @Nullable Resource<Model> normalTorchWall();

        @Nullable Resource<Model> noteblock();

        @Nullable Resource<Model> oakBark();

        @Nullable Resource<Model> oakFenceGateClosed();

        @Nullable Resource<Model> oakFenceGateOpen();

        @Nullable Resource<Model> oakFenceInventory();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakFenceSide();

        @Nullable Resource<Model> oakInnerStairs();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakOuterStairs();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakWallGateClosed();

        @Nullable Resource<Model> oakWallGateOpen();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> observerPowered();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangeStainedGlassPaneNoside();

        @Nullable Resource<Model> orangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> orangeStainedGlassPanePost();

        @Nullable Resource<Model> orangeStainedGlassPaneSide();

        @Nullable Resource<Model> orangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> orchid();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> paneNoside();

        @Nullable Resource<Model> paneNosideAlt();

        @Nullable Resource<Model> panePost();

        @Nullable Resource<Model> paneSide();

        @Nullable Resource<Model> paneSideAlt();

        @Nullable Resource<Model> pinkStainedGlassPaneNoside();

        @Nullable Resource<Model> pinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> pinkStainedGlassPanePost();

        @Nullable Resource<Model> pinkStainedGlassPaneSide();

        @Nullable Resource<Model> pinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pistonExtended();

        @Nullable Resource<Model> pistonExtendedNormal();

        @Nullable Resource<Model> pistonHead();

        @Nullable Resource<Model> pistonHeadNormal();

        @Nullable Resource<Model> pistonHeadShort();

        @Nullable Resource<Model> pistonHeadShortNormal();

        @Nullable Resource<Model> pistonHeadShortSticky();

        @Nullable Resource<Model> pistonHeadSticky();

        @Nullable Resource<Model> pistonInventoryNormal();

        @Nullable Resource<Model> pistonInventorySticky();

        @Nullable Resource<Model> pistonNormal();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> portalEw();

        @Nullable Resource<Model> portalNs();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> pressurePlateDown();

        @Nullable Resource<Model> pressurePlateUp();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineDark();

        @Nullable Resource<Model> prismarineRough();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinStemFruit();

        @Nullable Resource<Model> pumpkinStemGrowth0();

        @Nullable Resource<Model> pumpkinStemGrowth1();

        @Nullable Resource<Model> pumpkinStemGrowth2();

        @Nullable Resource<Model> pumpkinStemGrowth3();

        @Nullable Resource<Model> pumpkinStemGrowth4();

        @Nullable Resource<Model> pumpkinStemGrowth5();

        @Nullable Resource<Model> pumpkinStemGrowth6();

        @Nullable Resource<Model> pumpkinStemGrowth7();

        @Nullable Resource<Model> purpleStainedGlassPaneNoside();

        @Nullable Resource<Model> purpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> purpleStainedGlassPanePost();

        @Nullable Resource<Model> purpleStainedGlassPaneSide();

        @Nullable Resource<Model> purpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurInnerStairs();

        @Nullable Resource<Model> purpurOuterStairs();

        @Nullable Resource<Model> purpurPillarTop();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> quartzChiseled();

        @Nullable Resource<Model> quartzInnerStairs();

        @Nullable Resource<Model> quartzLines();

        @Nullable Resource<Model> quartzNormal();

        @Nullable Resource<Model> quartzOre();

        @Nullable Resource<Model> quartzOuterStairs();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> quartzTop();

        @Nullable Resource<Model> railCurved();

        @Nullable Resource<Model> railFlat();

        @Nullable Resource<Model> railRaisedNe();

        @Nullable Resource<Model> railRaisedSw();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlockC();

        @Nullable Resource<Model> redMushroomBlockCapAll();

        @Nullable Resource<Model> redMushroomBlockE();

        @Nullable Resource<Model> redMushroomBlockInsideAll();

        @Nullable Resource<Model> redMushroomBlockN();

        @Nullable Resource<Model> redMushroomBlockNe();

        @Nullable Resource<Model> redMushroomBlockNw();

        @Nullable Resource<Model> redMushroomBlockS();

        @Nullable Resource<Model> redMushroomBlockSe();

        @Nullable Resource<Model> redMushroomBlockStem();

        @Nullable Resource<Model> redMushroomBlockStemAll();

        @Nullable Resource<Model> redMushroomBlockSw();

        @Nullable Resource<Model> redMushroomBlockW();

        @Nullable Resource<Model> redNetherBrick();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstoneAll();

        @Nullable Resource<Model> redSandstoneChiseled();

        @Nullable Resource<Model> redSandstoneInnerStairs();

        @Nullable Resource<Model> redSandstoneNormal();

        @Nullable Resource<Model> redSandstoneOuterStairs();

        @Nullable Resource<Model> redSandstoneSmooth();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redStainedGlassPaneNoside();

        @Nullable Resource<Model> redStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> redStainedGlassPanePost();

        @Nullable Resource<Model> redStainedGlassPaneSide();

        @Nullable Resource<Model> redStainedGlassPaneSideAlt();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneDot();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneSide();

        @Nullable Resource<Model> redstoneSide0();

        @Nullable Resource<Model> redstoneSide1();

        @Nullable Resource<Model> redstoneSideAlt();

        @Nullable Resource<Model> redstoneSideAlt0();

        @Nullable Resource<Model> redstoneSideAlt1();

        @Nullable Resource<Model> redstoneUp();

        @Nullable Resource<Model> reeds();

        @Nullable Resource<Model> repeater1tick();

        @Nullable Resource<Model> repeater2tick();

        @Nullable Resource<Model> repeater3tick();

        @Nullable Resource<Model> repeater4tick();

        @Nullable Resource<Model> repeaterLocked1tick();

        @Nullable Resource<Model> repeaterLocked2tick();

        @Nullable Resource<Model> repeaterLocked3tick();

        @Nullable Resource<Model> repeaterLocked4tick();

        @Nullable Resource<Model> repeaterOn1tick();

        @Nullable Resource<Model> repeaterOn2tick();

        @Nullable Resource<Model> repeaterOn3tick();

        @Nullable Resource<Model> repeaterOn4tick();

        @Nullable Resource<Model> repeaterOnLocked1tick();

        @Nullable Resource<Model> repeaterOnLocked2tick();

        @Nullable Resource<Model> repeaterOnLocked3tick();

        @Nullable Resource<Model> repeaterOnLocked4tick();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> repeatingCommandBlockConditional();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstoneAll();

        @Nullable Resource<Model> sandstoneChiseled();

        @Nullable Resource<Model> sandstoneInnerStairs();

        @Nullable Resource<Model> sandstoneNormal();

        @Nullable Resource<Model> sandstoneOuterStairs();

        @Nullable Resource<Model> sandstoneSmooth();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> silverStainedGlassPaneNoside();

        @Nullable Resource<Model> silverStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> silverStainedGlassPanePost();

        @Nullable Resource<Model> silverStainedGlassPaneSide();

        @Nullable Resource<Model> silverStainedGlassPaneSideAlt();

        @Nullable Resource<Model> silverWool();

        @Nullable Resource<Model> slime();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowHeight10();

        @Nullable Resource<Model> snowHeight12();

        @Nullable Resource<Model> snowHeight14();

        @Nullable Resource<Model> snowHeight2();

        @Nullable Resource<Model> snowHeight4();

        @Nullable Resource<Model> snowHeight6();

        @Nullable Resource<Model> snowHeight8();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spongeWet();

        @Nullable Resource<Model> spruceBark();

        @Nullable Resource<Model> spruceDoorBottom();

        @Nullable Resource<Model> spruceDoorBottomRh();

        @Nullable Resource<Model> spruceDoorTop();

        @Nullable Resource<Model> spruceDoorTopRh();

        @Nullable Resource<Model> spruceFenceGateClosed();

        @Nullable Resource<Model> spruceFenceGateOpen();

        @Nullable Resource<Model> spruceFenceInventory();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceFenceSide();

        @Nullable Resource<Model> spruceInnerStairs();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceOuterStairs();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceWallGateClosed();

        @Nullable Resource<Model> spruceWallGateOpen();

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

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneBrickInnerStairs();

        @Nullable Resource<Model> stoneBrickOuterStairs();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneButtonInventory();

        @Nullable Resource<Model> stoneButtonPressed();

        @Nullable Resource<Model> stoneInnerStairs();

        @Nullable Resource<Model> stoneMirrored();

        @Nullable Resource<Model> stoneOuterStairs();

        @Nullable Resource<Model> stonePressurePlateDown();

        @Nullable Resource<Model> stonePressurePlateUp();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stonebrickChiseled();

        @Nullable Resource<Model> stonebrickCracked();

        @Nullable Resource<Model> stonebrickMossy();

        @Nullable Resource<Model> stonebrickNormal();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureBlockCorner();

        @Nullable Resource<Model> structureBlockData();

        @Nullable Resource<Model> structureBlockLoad();

        @Nullable Resource<Model> structureBlockSave();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> thinBlock();

        @Nullable Resource<Model> tintedCross();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchWall();

        @Nullable Resource<Model> trapdoorBottom();

        @Nullable Resource<Model> trapdoorOpen();

        @Nullable Resource<Model> trapdoorTop();

        @Nullable Resource<Model> tripwireAttachedN();

        @Nullable Resource<Model> tripwireAttachedNe();

        @Nullable Resource<Model> tripwireAttachedNs();

        @Nullable Resource<Model> tripwireAttachedNse();

        @Nullable Resource<Model> tripwireAttachedNsew();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tripwireHookAttached();

        @Nullable Resource<Model> tripwireHookAttachedPowered();

        @Nullable Resource<Model> tripwireHookPowered();

        @Nullable Resource<Model> tripwireN();

        @Nullable Resource<Model> tripwireNe();

        @Nullable Resource<Model> tripwireNs();

        @Nullable Resource<Model> tripwireNse();

        @Nullable Resource<Model> tripwireNsew();

        @Nullable Resource<Model> unlitRedstoneLamp();

        @Nullable Resource<Model> unlitRedstoneTorch();

        @Nullable Resource<Model> unlitRedstoneTorchWall();

        @Nullable Resource<Model> upperSlab();

        @Nullable Resource<Model> upperSlabAcacia();

        @Nullable Resource<Model> upperSlabBirch();

        @Nullable Resource<Model> upperSlabBrick();

        @Nullable Resource<Model> upperSlabCobblestone();

        @Nullable Resource<Model> upperSlabDarkOak();

        @Nullable Resource<Model> upperSlabJungle();

        @Nullable Resource<Model> upperSlabNetherBrick();

        @Nullable Resource<Model> upperSlabOak();

        @Nullable Resource<Model> upperSlabPurpur();

        @Nullable Resource<Model> upperSlabQuartz();

        @Nullable Resource<Model> upperSlabRedSandstone();

        @Nullable Resource<Model> upperSlabSandstone();

        @Nullable Resource<Model> upperSlabSpruce();

        @Nullable Resource<Model> upperSlabStone();

        @Nullable Resource<Model> upperSlabStoneBrick();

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

        @Nullable Resource<Model> wallGateClosed();

        @Nullable Resource<Model> wallGateOpen();

        @Nullable Resource<Model> wallInventory();

        @Nullable Resource<Model> wallPost();

        @Nullable Resource<Model> wallSide();

        @Nullable Resource<Model> waterlily();

        @Nullable Resource<Model> web();

        @Nullable Resource<Model> wheatStage0();

        @Nullable Resource<Model> wheatStage1();

        @Nullable Resource<Model> wheatStage2();

        @Nullable Resource<Model> wheatStage3();

        @Nullable Resource<Model> wheatStage4();

        @Nullable Resource<Model> wheatStage5();

        @Nullable Resource<Model> wheatStage6();

        @Nullable Resource<Model> wheatStage7();

        @Nullable Resource<Model> whiteStainedGlassPaneNoside();

        @Nullable Resource<Model> whiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> whiteStainedGlassPanePost();

        @Nullable Resource<Model> whiteStainedGlassPaneSide();

        @Nullable Resource<Model> whiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodenButton();

        @Nullable Resource<Model> woodenButtonInventory();

        @Nullable Resource<Model> woodenButtonPressed();

        @Nullable Resource<Model> woodenDoorBottom();

        @Nullable Resource<Model> woodenDoorBottomRh();

        @Nullable Resource<Model> woodenDoorTop();

        @Nullable Resource<Model> woodenDoorTopRh();

        @Nullable Resource<Model> woodenPressurePlateDown();

        @Nullable Resource<Model> woodenPressurePlateUp();

        @Nullable Resource<Model> woodenTrapdoorBottom();

        @Nullable Resource<Model> woodenTrapdoorOpen();

        @Nullable Resource<Model> woodenTrapdoorTop();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaFence();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSmooth();

        @Nullable Resource<Model> anvilIntact();

        @Nullable Resource<Model> anvilSlightlyDamaged();

        @Nullable Resource<Model> anvilVeryDamaged();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bed();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchFence();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackStainedHardenedClay();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueStainedHardenedClay();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bottleDrinkable();

        @Nullable Resource<Model> bottleLingering();

        @Nullable Resource<Model> bottleSplash();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickBlock();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brokenElytra();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brownStainedHardenedClay();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainmailBoots();

        @Nullable Resource<Model> chainmailChestplate();

        @Nullable Resource<Model> chainmailHelmet();

        @Nullable Resource<Model> chainmailLeggings();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chiseledBrickMonsterEgg();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStonebrick();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> chorusFruitPopped();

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

        @Nullable Resource<Model> clownfish();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneMonsterEgg();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneWall();

        @Nullable Resource<Model> cod();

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

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> crackedBrickMonsterEgg();

        @Nullable Resource<Model> crackedStonebrick();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> cyanStainedHardenedClay();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakFence();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> deadBush();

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

        @Nullable Resource<Model> dioriteSmooth();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> doubleFern();

        @Nullable Resource<Model> doubleGrass();

        @Nullable Resource<Model> doubleRose();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dyeBlack();

        @Nullable Resource<Model> dyeBlue();

        @Nullable Resource<Model> dyeBrown();

        @Nullable Resource<Model> dyeCyan();

        @Nullable Resource<Model> dyeGray();

        @Nullable Resource<Model> dyeGreen();

        @Nullable Resource<Model> dyeLightBlue();

        @Nullable Resource<Model> dyeLime();

        @Nullable Resource<Model> dyeMagenta();

        @Nullable Resource<Model> dyeOrange();

        @Nullable Resource<Model> dyePink();

        @Nullable Resource<Model> dyePurple();

        @Nullable Resource<Model> dyeRed();

        @Nullable Resource<Model> dyeSilver();

        @Nullable Resource<Model> dyeWhite();

        @Nullable Resource<Model> dyeYellow();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endBricks();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireworkCharge();

        @Nullable Resource<Model> fireworks();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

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

        @Nullable Resource<Model> goldenRail();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSmooth();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> grayStainedHardenedClay();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenStainedHardenedClay();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hardenedClay();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> houstonia();

        @Nullable Resource<Model> ice();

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

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> ironTrapdoor();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleFence();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

        @Nullable Resource<Model> leatherChestplate();

        @Nullable Resource<Model> leatherHelmet();

        @Nullable Resource<Model> leatherLeggings();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightBlueStainedHardenedClay();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> limeStainedHardenedClay();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magentaStainedHardenedClay();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magma();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonBlock();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> mobSpawner();

        @Nullable Resource<Model> mossyBrickMonsterEgg();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> mossyStonebrick();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> mutton();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFence();

        @Nullable Resource<Model> netherBrickSlab();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherbrick();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteblock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeStainedHardenedClay();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> paeonia();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkStainedHardenedClay();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> purpleStainedHardenedClay();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurPillar();

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzColumn();

        @Nullable Resource<Model> quartzOre();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> record11();

        @Nullable Resource<Model> record13();

        @Nullable Resource<Model> recordBlocks();

        @Nullable Resource<Model> recordCat();

        @Nullable Resource<Model> recordChirp();

        @Nullable Resource<Model> recordFar();

        @Nullable Resource<Model> recordMall();

        @Nullable Resource<Model> recordMellohi();

        @Nullable Resource<Model> recordStal();

        @Nullable Resource<Model> recordStrad();

        @Nullable Resource<Model> recordWait();

        @Nullable Resource<Model> recordWard();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redNetherBrick();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redStainedHardenedClay();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneLamp();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> reeds();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> sign();

        @Nullable Resource<Model> silverCarpet();

        @Nullable Resource<Model> silverShulkerBox();

        @Nullable Resource<Model> silverStainedGlass();

        @Nullable Resource<Model> silverStainedGlassPane();

        @Nullable Resource<Model> silverStainedHardenedClay();

        @Nullable Resource<Model> silverWool();

        @Nullable Resource<Model> skull();

        @Nullable Resource<Model> skullChar();

        @Nullable Resource<Model> skullCreeper();

        @Nullable Resource<Model> skullDragon();

        @Nullable Resource<Model> skullSkeleton();

        @Nullable Resource<Model> skullWither();

        @Nullable Resource<Model> skullZombie();

        @Nullable Resource<Model> slime();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowLayer();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawnEgg();

        @Nullable Resource<Model> speckledMelon();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spongeWet();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceFence();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickMonsterEgg();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stoneMonsterEgg();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> stonebrick();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> syringa();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> totem();

        @Nullable Resource<Model> trapdoor();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> waterlily();

        @Nullable Resource<Model> web();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteStainedHardenedClay();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenButton();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenPressurePlate();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowStainedHardenedClay();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft1100Platform.Languages {

        @Nullable Resource<Language> ioIdo();

    }

}
