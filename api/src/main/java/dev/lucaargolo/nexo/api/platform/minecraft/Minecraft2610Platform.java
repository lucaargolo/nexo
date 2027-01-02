package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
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
public interface Minecraft2610Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft12111Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Minecraft1216Platform.Attributes attributes();

    @NotNull Minecraft1219Platform.Properties properties();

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

        @NotNull Minecraft1219Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBlock block();

        @NotNull Minecraft1219Platform.LootsBrush brush();

        @NotNull Minecraft1219Platform.LootsCarve carve();

        @NotNull Minecraft1219Platform.LootsChargedCreeper chargedCreeper();

        @NotNull Minecraft1205Platform.LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull Minecraft12111Platform.LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull Minecraft1219Platform.LootsGameplay gameplay();

        @NotNull Minecraft1219Platform.LootsHarvest harvest();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

        @NotNull Minecraft1205Platform.LootsSpawner spawner();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft1215Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft12111Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft12111Platform.ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1219Platform.ImagesMisc misc();

        @NotNull Minecraft12111Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

        @NotNull Minecraft1219Platform.ImagesParticle particle();

        @NotNull Minecraft1219Platform.ImagesTrims trims();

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

        @NotNull EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft12111Platform.BiomeTags biome();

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

        @NotNull RenderLayers renderLayer();

        @NotNull Minecraft1219Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1219Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> goldenDandelion();

        @NotNull Feature.Identity<BlockBase> pottedGoldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft12111Platform.Items {

        @NotNull Feature.Identity<ItemBase> goldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1219Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> noteBlockTrumpet();

        @NotNull Feature.Identity<SoundBase> noteBlockTrumpetExposed();

        @NotNull Feature.Identity<SoundBase> noteBlockTrumpetOxidized();

        @NotNull Feature.Identity<SoundBase> noteBlockTrumpetWeathered();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft12111Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> babyCatAmbient();

        @NotNull Feature.Identity<SoundBase> babyCatBegForFood();

        @NotNull Feature.Identity<SoundBase> babyCatDeath();

        @NotNull Feature.Identity<SoundBase> babyCatEat();

        @NotNull Feature.Identity<SoundBase> babyCatHiss();

        @NotNull Feature.Identity<SoundBase> babyCatHurt();

        @NotNull Feature.Identity<SoundBase> babyCatPurr();

        @NotNull Feature.Identity<SoundBase> babyCatPurreow();

        @NotNull Feature.Identity<SoundBase> babyCatStrayAmbient();

        @NotNull Feature.Identity<SoundBase> babyChickenAmbient();

        @NotNull Feature.Identity<SoundBase> babyChickenDeath();

        @NotNull Feature.Identity<SoundBase> babyChickenHurt();

        @NotNull Feature.Identity<SoundBase> babyChickenStep();

        @NotNull Feature.Identity<SoundBase> babyHorseAmbient();

        @NotNull Feature.Identity<SoundBase> babyHorseAngry();

        @NotNull Feature.Identity<SoundBase> babyHorseBreathe();

        @NotNull Feature.Identity<SoundBase> babyHorseDeath();

        @NotNull Feature.Identity<SoundBase> babyHorseEat();

        @NotNull Feature.Identity<SoundBase> babyHorseHurt();

        @NotNull Feature.Identity<SoundBase> babyHorseLand();

        @NotNull Feature.Identity<SoundBase> babyHorseStep();

        @NotNull Feature.Identity<SoundBase> babyPigAmbient();

        @NotNull Feature.Identity<SoundBase> babyPigDeath();

        @NotNull Feature.Identity<SoundBase> babyPigEat();

        @NotNull Feature.Identity<SoundBase> babyPigHurt();

        @NotNull Feature.Identity<SoundBase> babyPigStep();

        @NotNull Feature.Identity<SoundBase> babyWolfAmbient();

        @NotNull Feature.Identity<SoundBase> babyWolfDeath();

        @NotNull Feature.Identity<SoundBase> babyWolfGrowl();

        @NotNull Feature.Identity<SoundBase> babyWolfHurt();

        @NotNull Feature.Identity<SoundBase> babyWolfPant();

        @NotNull Feature.Identity<SoundBase> babyWolfStep();

        @NotNull Feature.Identity<SoundBase> babyWolfWhine();

        @NotNull Feature.Identity<SoundBase> catRoyalAmbient();

        @NotNull Feature.Identity<SoundBase> catRoyalBegForFood();

        @NotNull Feature.Identity<SoundBase> catRoyalDeath();

        @NotNull Feature.Identity<SoundBase> catRoyalEat();

        @NotNull Feature.Identity<SoundBase> catRoyalHiss();

        @NotNull Feature.Identity<SoundBase> catRoyalHurt();

        @NotNull Feature.Identity<SoundBase> catRoyalPurr();

        @NotNull Feature.Identity<SoundBase> catRoyalPurreow();

        @NotNull Feature.Identity<SoundBase> catRoyalStrayAmbient();

        @NotNull Feature.Identity<SoundBase> chickenPickyAmbient();

        @NotNull Feature.Identity<SoundBase> chickenPickyDeath();

        @NotNull Feature.Identity<SoundBase> chickenPickyHurt();

        @NotNull Feature.Identity<SoundBase> cowMoodyAmbient();

        @NotNull Feature.Identity<SoundBase> cowMoodyDeath();

        @NotNull Feature.Identity<SoundBase> cowMoodyHurt();

        @NotNull Feature.Identity<SoundBase> cowMoodyStep();

        @NotNull Feature.Identity<SoundBase> pigEat();

        @NotNull Feature.Identity<SoundBase> pigBigAmbient();

        @NotNull Feature.Identity<SoundBase> pigBigDeath();

        @NotNull Feature.Identity<SoundBase> pigBigEat();

        @NotNull Feature.Identity<SoundBase> pigBigHurt();

        @NotNull Feature.Identity<SoundBase> pigMiniAmbient();

        @NotNull Feature.Identity<SoundBase> pigMiniDeath();

        @NotNull Feature.Identity<SoundBase> pigMiniEat();

        @NotNull Feature.Identity<SoundBase> pigMiniHurt();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft12111Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> goldenDandelionUnuse();

        @NotNull Feature.Identity<SoundBase> goldenDandelionUse();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1219Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> pauseMobGrowth();

        @NotNull Feature.Identity<ParticleBase> resetMobGrowth();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1219Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> goldenDandelion();

        @NotNull Feature.Identity<LootBase> pottedGoldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft12111Platform.Commands {

        @NotNull Feature.Identity<CommandBase> swing();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft12111Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> additionalTradeCost();

        @NotNull Feature.Identity<DataBase<?>> catSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> chickenSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> cowSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> dye();

        @NotNull Feature.Identity<DataBase<?>> pigSoundVariant();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> debugPoint();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> item();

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

        @Nullable Resource<Shader> rendertypeEntityShadow();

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

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> rendertypeWorldBorder();

        @Nullable Resource<Shader> screenquad();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1219Platform.ImagesBlock {

        @Nullable Resource<Image> goldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> allayAllay();

        @Nullable Resource<Image> armadilloArmadillo();

        @Nullable Resource<Image> armadilloArmadilloBaby();

        @Nullable Resource<Image> armorstandArmorstand();

        @Nullable Resource<Image> axolotlAxolotlBlue();

        @Nullable Resource<Image> axolotlAxolotlBlueBaby();

        @Nullable Resource<Image> axolotlAxolotlCyan();

        @Nullable Resource<Image> axolotlAxolotlCyanBaby();

        @Nullable Resource<Image> axolotlAxolotlGold();

        @Nullable Resource<Image> axolotlAxolotlGoldBaby();

        @Nullable Resource<Image> axolotlAxolotlLucy();

        @Nullable Resource<Image> axolotlAxolotlLucyBaby();

        @Nullable Resource<Image> axolotlAxolotlWild();

        @Nullable Resource<Image> axolotlAxolotlWildBaby();

        @Nullable Resource<Image> bannerBannerBase();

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

        @Nullable Resource<Image> bannerFlow();

        @Nullable Resource<Image> bannerFlower();

        @Nullable Resource<Image> bannerGlobe();

        @Nullable Resource<Image> bannerGradient();

        @Nullable Resource<Image> bannerGradientUp();

        @Nullable Resource<Image> bannerGuster();

        @Nullable Resource<Image> bannerHalfHorizontal();

        @Nullable Resource<Image> bannerHalfHorizontalBottom();

        @Nullable Resource<Image> bannerHalfVertical();

        @Nullable Resource<Image> bannerHalfVerticalRight();

        @Nullable Resource<Image> bannerMojang();

        @Nullable Resource<Image> bannerPiglin();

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

        @Nullable Resource<Image> batBat();

        @Nullable Resource<Image> beaconBeaconBeam();

        @Nullable Resource<Image> bearPolarbear();

        @Nullable Resource<Image> bearPolarbearBaby();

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

        @Nullable Resource<Image> beeBee();

        @Nullable Resource<Image> beeBeeAngry();

        @Nullable Resource<Image> beeBeeAngryBaby();

        @Nullable Resource<Image> beeBeeAngryNectar();

        @Nullable Resource<Image> beeBeeAngryNectarBaby();

        @Nullable Resource<Image> beeBeeBaby();

        @Nullable Resource<Image> beeBeeNectar();

        @Nullable Resource<Image> beeBeeNectarBaby();

        @Nullable Resource<Image> beeBeeStinger();

        @Nullable Resource<Image> bellBellBody();

        @Nullable Resource<Image> blazeBlaze();

        @Nullable Resource<Image> boatAcacia();

        @Nullable Resource<Image> boatBamboo();

        @Nullable Resource<Image> boatBirch();

        @Nullable Resource<Image> boatCherry();

        @Nullable Resource<Image> boatDarkOak();

        @Nullable Resource<Image> boatJungle();

        @Nullable Resource<Image> boatMangrove();

        @Nullable Resource<Image> boatOak();

        @Nullable Resource<Image> boatPaleOak();

        @Nullable Resource<Image> boatSpruce();

        @Nullable Resource<Image> breezeBreeze();

        @Nullable Resource<Image> breezeBreezeEyes();

        @Nullable Resource<Image> breezeBreezeWind();

        @Nullable Resource<Image> camelCamel();

        @Nullable Resource<Image> camelCamelBaby();

        @Nullable Resource<Image> camelCamelHusk();

        @Nullable Resource<Image> catCatAllBlack();

        @Nullable Resource<Image> catCatAllBlackBaby();

        @Nullable Resource<Image> catCatBlack();

        @Nullable Resource<Image> catCatBlackBaby();

        @Nullable Resource<Image> catCatBritishShorthair();

        @Nullable Resource<Image> catCatBritishShorthairBaby();

        @Nullable Resource<Image> catCatCalico();

        @Nullable Resource<Image> catCatCalicoBaby();

        @Nullable Resource<Image> catCatCollar();

        @Nullable Resource<Image> catCatCollarBaby();

        @Nullable Resource<Image> catCatJellie();

        @Nullable Resource<Image> catCatJellieBaby();

        @Nullable Resource<Image> catCatPersian();

        @Nullable Resource<Image> catCatPersianBaby();

        @Nullable Resource<Image> catCatRagdoll();

        @Nullable Resource<Image> catCatRagdollBaby();

        @Nullable Resource<Image> catCatRed();

        @Nullable Resource<Image> catCatRedBaby();

        @Nullable Resource<Image> catCatSiamese();

        @Nullable Resource<Image> catCatSiameseBaby();

        @Nullable Resource<Image> catCatTabby();

        @Nullable Resource<Image> catCatTabbyBaby();

        @Nullable Resource<Image> catCatWhite();

        @Nullable Resource<Image> catCatWhiteBaby();

        @Nullable Resource<Image> catOcelot();

        @Nullable Resource<Image> catOcelotBaby();

        @Nullable Resource<Image> chestChristmas();

        @Nullable Resource<Image> chestChristmasLeft();

        @Nullable Resource<Image> chestChristmasRight();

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

        @Nullable Resource<Image> chestEnder();

        @Nullable Resource<Image> chestNormal();

        @Nullable Resource<Image> chestNormalLeft();

        @Nullable Resource<Image> chestNormalRight();

        @Nullable Resource<Image> chestTrapped();

        @Nullable Resource<Image> chestTrappedLeft();

        @Nullable Resource<Image> chestTrappedRight();

        @Nullable Resource<Image> chestBoatAcacia();

        @Nullable Resource<Image> chestBoatBamboo();

        @Nullable Resource<Image> chestBoatBirch();

        @Nullable Resource<Image> chestBoatCherry();

        @Nullable Resource<Image> chestBoatDarkOak();

        @Nullable Resource<Image> chestBoatJungle();

        @Nullable Resource<Image> chestBoatMangrove();

        @Nullable Resource<Image> chestBoatOak();

        @Nullable Resource<Image> chestBoatPaleOak();

        @Nullable Resource<Image> chestBoatSpruce();

        @Nullable Resource<Image> chickenChickenCold();

        @Nullable Resource<Image> chickenChickenColdBaby();

        @Nullable Resource<Image> chickenChickenTemperate();

        @Nullable Resource<Image> chickenChickenTemperateBaby();

        @Nullable Resource<Image> chickenChickenWarm();

        @Nullable Resource<Image> chickenChickenWarmBaby();

        @Nullable Resource<Image> conduitBase();

        @Nullable Resource<Image> conduitBreakParticle();

        @Nullable Resource<Image> conduitCage();

        @Nullable Resource<Image> conduitClosedEye();

        @Nullable Resource<Image> conduitOpenEye();

        @Nullable Resource<Image> conduitWind();

        @Nullable Resource<Image> conduitWindVertical();

        @Nullable Resource<Image> copperGolemCopperGolem();

        @Nullable Resource<Image> copperGolemCopperGolemExposed();

        @Nullable Resource<Image> copperGolemCopperGolemEyes();

        @Nullable Resource<Image> copperGolemCopperGolemEyesExposed();

        @Nullable Resource<Image> copperGolemCopperGolemEyesOxidized();

        @Nullable Resource<Image> copperGolemCopperGolemEyesWeathered();

        @Nullable Resource<Image> copperGolemCopperGolemOxidized();

        @Nullable Resource<Image> copperGolemCopperGolemWeathered();

        @Nullable Resource<Image> cowCowCold();

        @Nullable Resource<Image> cowCowColdBaby();

        @Nullable Resource<Image> cowCowTemperate();

        @Nullable Resource<Image> cowCowTemperateBaby();

        @Nullable Resource<Image> cowCowWarm();

        @Nullable Resource<Image> cowCowWarmBaby();

        @Nullable Resource<Image> cowMooshroomBrown();

        @Nullable Resource<Image> cowMooshroomBrownBaby();

        @Nullable Resource<Image> cowMooshroomRed();

        @Nullable Resource<Image> cowMooshroomRedBaby();

        @Nullable Resource<Image> creakingCreaking();

        @Nullable Resource<Image> creakingCreakingEyes();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> decoratedPotAnglerPotteryPattern();

        @Nullable Resource<Image> decoratedPotArcherPotteryPattern();

        @Nullable Resource<Image> decoratedPotArmsUpPotteryPattern();

        @Nullable Resource<Image> decoratedPotBladePotteryPattern();

        @Nullable Resource<Image> decoratedPotBrewerPotteryPattern();

        @Nullable Resource<Image> decoratedPotBurnPotteryPattern();

        @Nullable Resource<Image> decoratedPotDangerPotteryPattern();

        @Nullable Resource<Image> decoratedPotDecoratedPotBase();

        @Nullable Resource<Image> decoratedPotDecoratedPotSide();

        @Nullable Resource<Image> decoratedPotExplorerPotteryPattern();

        @Nullable Resource<Image> decoratedPotFlowPotteryPattern();

        @Nullable Resource<Image> decoratedPotFriendPotteryPattern();

        @Nullable Resource<Image> decoratedPotGusterPotteryPattern();

        @Nullable Resource<Image> decoratedPotHeartPotteryPattern();

        @Nullable Resource<Image> decoratedPotHeartbreakPotteryPattern();

        @Nullable Resource<Image> decoratedPotHowlPotteryPattern();

        @Nullable Resource<Image> decoratedPotMinerPotteryPattern();

        @Nullable Resource<Image> decoratedPotMournerPotteryPattern();

        @Nullable Resource<Image> decoratedPotPlentyPotteryPattern();

        @Nullable Resource<Image> decoratedPotPrizePotteryPattern();

        @Nullable Resource<Image> decoratedPotScrapePotteryPattern();

        @Nullable Resource<Image> decoratedPotSheafPotteryPattern();

        @Nullable Resource<Image> decoratedPotShelterPotteryPattern();

        @Nullable Resource<Image> decoratedPotSkullPotteryPattern();

        @Nullable Resource<Image> decoratedPotSnortPotteryPattern();

        @Nullable Resource<Image> dolphinDolphin();

        @Nullable Resource<Image> dolphinDolphinBaby();

        @Nullable Resource<Image> enchantmentEnchantingTableBook();

        @Nullable Resource<Image> endCrystalEndCrystal();

        @Nullable Resource<Image> endCrystalEndCrystalBeam();

        @Nullable Resource<Image> endPortalEndGatewayBeam();

        @Nullable Resource<Image> endPortalEndPortal();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> enderdragonDragonFireball();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> endermiteEndermite();

        @Nullable Resource<Image> equipmentCamelHuskSaddleSaddle();

        @Nullable Resource<Image> equipmentCamelSaddleSaddle();

        @Nullable Resource<Image> equipmentDonkeySaddleSaddle();

        @Nullable Resource<Image> equipmentHappyGhastBodyBlackHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyBlueHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyBrownHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyCyanHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyGrayHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyGreenHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLightBlueHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLightGrayHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLimeHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyMagentaHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyOrangeHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyPinkHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyPurpleHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyRedHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyWhiteHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyYellowHarness();

        @Nullable Resource<Image> equipmentHorseBodyCopper();

        @Nullable Resource<Image> equipmentHorseBodyDiamond();

        @Nullable Resource<Image> equipmentHorseBodyGold();

        @Nullable Resource<Image> equipmentHorseBodyIron();

        @Nullable Resource<Image> equipmentHorseBodyLeather();

        @Nullable Resource<Image> equipmentHorseBodyLeatherOverlay();

        @Nullable Resource<Image> equipmentHorseBodyNetherite();

        @Nullable Resource<Image> equipmentHorseSaddleSaddle();

        @Nullable Resource<Image> equipmentHumanoidChainmail();

        @Nullable Resource<Image> equipmentHumanoidCopper();

        @Nullable Resource<Image> equipmentHumanoidDiamond();

        @Nullable Resource<Image> equipmentHumanoidGold();

        @Nullable Resource<Image> equipmentHumanoidIron();

        @Nullable Resource<Image> equipmentHumanoidLeather();

        @Nullable Resource<Image> equipmentHumanoidLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidNetherite();

        @Nullable Resource<Image> equipmentHumanoidTurtleScute();

        @Nullable Resource<Image> equipmentHumanoidBabyChainmail();

        @Nullable Resource<Image> equipmentHumanoidBabyCopper();

        @Nullable Resource<Image> equipmentHumanoidBabyDiamond();

        @Nullable Resource<Image> equipmentHumanoidBabyGold();

        @Nullable Resource<Image> equipmentHumanoidBabyIron();

        @Nullable Resource<Image> equipmentHumanoidBabyLeather();

        @Nullable Resource<Image> equipmentHumanoidBabyLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidBabyNetherite();

        @Nullable Resource<Image> equipmentHumanoidBabyTurtleScute();

        @Nullable Resource<Image> equipmentHumanoidLeggingsChainmail();

        @Nullable Resource<Image> equipmentHumanoidLeggingsCopper();

        @Nullable Resource<Image> equipmentHumanoidLeggingsDiamond();

        @Nullable Resource<Image> equipmentHumanoidLeggingsGold();

        @Nullable Resource<Image> equipmentHumanoidLeggingsIron();

        @Nullable Resource<Image> equipmentHumanoidLeggingsLeather();

        @Nullable Resource<Image> equipmentHumanoidLeggingsLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidLeggingsNetherite();

        @Nullable Resource<Image> equipmentLlamaBodyBlack();

        @Nullable Resource<Image> equipmentLlamaBodyBlue();

        @Nullable Resource<Image> equipmentLlamaBodyBrown();

        @Nullable Resource<Image> equipmentLlamaBodyCyan();

        @Nullable Resource<Image> equipmentLlamaBodyGray();

        @Nullable Resource<Image> equipmentLlamaBodyGreen();

        @Nullable Resource<Image> equipmentLlamaBodyLightBlue();

        @Nullable Resource<Image> equipmentLlamaBodyLightGray();

        @Nullable Resource<Image> equipmentLlamaBodyLime();

        @Nullable Resource<Image> equipmentLlamaBodyMagenta();

        @Nullable Resource<Image> equipmentLlamaBodyOrange();

        @Nullable Resource<Image> equipmentLlamaBodyPink();

        @Nullable Resource<Image> equipmentLlamaBodyPurple();

        @Nullable Resource<Image> equipmentLlamaBodyRed();

        @Nullable Resource<Image> equipmentLlamaBodyTraderLlama();

        @Nullable Resource<Image> equipmentLlamaBodyTraderLlamaBaby();

        @Nullable Resource<Image> equipmentLlamaBodyWhite();

        @Nullable Resource<Image> equipmentLlamaBodyYellow();

        @Nullable Resource<Image> equipmentMuleSaddleSaddle();

        @Nullable Resource<Image> equipmentNautilusBodyCopper();

        @Nullable Resource<Image> equipmentNautilusBodyDiamond();

        @Nullable Resource<Image> equipmentNautilusBodyGold();

        @Nullable Resource<Image> equipmentNautilusBodyIron();

        @Nullable Resource<Image> equipmentNautilusBodyNetherite();

        @Nullable Resource<Image> equipmentNautilusSaddleSaddle();

        @Nullable Resource<Image> equipmentPigSaddleSaddle();

        @Nullable Resource<Image> equipmentSkeletonHorseSaddleSaddle();

        @Nullable Resource<Image> equipmentStriderSaddleSaddle();

        @Nullable Resource<Image> equipmentWingsElytra();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScute();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScuteOverlay();

        @Nullable Resource<Image> equipmentZombieHorseSaddleSaddle();

        @Nullable Resource<Image> experienceExperienceOrb();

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

        @Nullable Resource<Image> fishingFishingHook();

        @Nullable Resource<Image> foxFox();

        @Nullable Resource<Image> foxFoxBaby();

        @Nullable Resource<Image> foxFoxSleep();

        @Nullable Resource<Image> foxFoxSleepBaby();

        @Nullable Resource<Image> foxFoxSnow();

        @Nullable Resource<Image> foxFoxSnowBaby();

        @Nullable Resource<Image> foxFoxSnowSleep();

        @Nullable Resource<Image> foxFoxSnowSleepBaby();

        @Nullable Resource<Image> frogFrogCold();

        @Nullable Resource<Image> frogFrogTemperate();

        @Nullable Resource<Image> frogFrogWarm();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> ghastHappyGhast();

        @Nullable Resource<Image> ghastHappyGhastBaby();

        @Nullable Resource<Image> ghastHappyGhastRopes();

        @Nullable Resource<Image> goatGoat();

        @Nullable Resource<Image> goatGoatBaby();

        @Nullable Resource<Image> guardianGuardian();

        @Nullable Resource<Image> guardianGuardianBeam();

        @Nullable Resource<Image> guardianGuardianElder();

        @Nullable Resource<Image> hoglinHoglin();

        @Nullable Resource<Image> hoglinHoglinBaby();

        @Nullable Resource<Image> hoglinZoglin();

        @Nullable Resource<Image> hoglinZoglinBaby();

        @Nullable Resource<Image> horseDonkey();

        @Nullable Resource<Image> horseDonkeyBaby();

        @Nullable Resource<Image> horseHorseBlack();

        @Nullable Resource<Image> horseHorseBlackBaby();

        @Nullable Resource<Image> horseHorseBrown();

        @Nullable Resource<Image> horseHorseBrownBaby();

        @Nullable Resource<Image> horseHorseChestnut();

        @Nullable Resource<Image> horseHorseChestnutBaby();

        @Nullable Resource<Image> horseHorseCreamy();

        @Nullable Resource<Image> horseHorseCreamyBaby();

        @Nullable Resource<Image> horseHorseDarkbrown();

        @Nullable Resource<Image> horseHorseDarkbrownBaby();

        @Nullable Resource<Image> horseHorseGray();

        @Nullable Resource<Image> horseHorseGrayBaby();

        @Nullable Resource<Image> horseHorseMarkingsBlackdots();

        @Nullable Resource<Image> horseHorseMarkingsBlackdotsBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhite();

        @Nullable Resource<Image> horseHorseMarkingsWhiteBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhitedots();

        @Nullable Resource<Image> horseHorseMarkingsWhitedotsBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhitefield();

        @Nullable Resource<Image> horseHorseMarkingsWhitefieldBaby();

        @Nullable Resource<Image> horseHorseSkeleton();

        @Nullable Resource<Image> horseHorseSkeletonBaby();

        @Nullable Resource<Image> horseHorseWhite();

        @Nullable Resource<Image> horseHorseWhiteBaby();

        @Nullable Resource<Image> horseHorseZombie();

        @Nullable Resource<Image> horseHorseZombieBaby();

        @Nullable Resource<Image> horseMule();

        @Nullable Resource<Image> horseMuleBaby();

        @Nullable Resource<Image> illagerEvoker();

        @Nullable Resource<Image> illagerEvokerFangs();

        @Nullable Resource<Image> illagerIllusioner();

        @Nullable Resource<Image> illagerPillager();

        @Nullable Resource<Image> illagerRavager();

        @Nullable Resource<Image> illagerVex();

        @Nullable Resource<Image> illagerVexCharging();

        @Nullable Resource<Image> illagerVindicator();

        @Nullable Resource<Image> ironGolemIronGolem();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessHigh();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessLow();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessMedium();

        @Nullable Resource<Image> leadKnotLeadKnot();

        @Nullable Resource<Image> llamaLlamaBrown();

        @Nullable Resource<Image> llamaLlamaBrownBaby();

        @Nullable Resource<Image> llamaLlamaCreamy();

        @Nullable Resource<Image> llamaLlamaCreamyBaby();

        @Nullable Resource<Image> llamaLlamaGray();

        @Nullable Resource<Image> llamaLlamaGrayBaby();

        @Nullable Resource<Image> llamaLlamaSpit();

        @Nullable Resource<Image> llamaLlamaWhite();

        @Nullable Resource<Image> llamaLlamaWhiteBaby();

        @Nullable Resource<Image> minecartMinecart();

        @Nullable Resource<Image> nautilusNautilus();

        @Nullable Resource<Image> nautilusNautilusBaby();

        @Nullable Resource<Image> nautilusZombieNautilus();

        @Nullable Resource<Image> nautilusZombieNautilusCoral();

        @Nullable Resource<Image> pandaAggressivePandaBaby();

        @Nullable Resource<Image> pandaBrownPandaBaby();

        @Nullable Resource<Image> pandaLazyPandaBaby();

        @Nullable Resource<Image> pandaPanda();

        @Nullable Resource<Image> pandaPandaAggressive();

        @Nullable Resource<Image> pandaPandaBaby();

        @Nullable Resource<Image> pandaPandaBrown();

        @Nullable Resource<Image> pandaPandaLazy();

        @Nullable Resource<Image> pandaPandaPlayful();

        @Nullable Resource<Image> pandaPandaWeak();

        @Nullable Resource<Image> pandaPandaWorried();

        @Nullable Resource<Image> pandaPlayfulPandaBaby();

        @Nullable Resource<Image> pandaWeakPandaBaby();

        @Nullable Resource<Image> pandaWorriedPandaBaby();

        @Nullable Resource<Image> parrotParrotBlue();

        @Nullable Resource<Image> parrotParrotGreen();

        @Nullable Resource<Image> parrotParrotGrey();

        @Nullable Resource<Image> parrotParrotRedBlue();

        @Nullable Resource<Image> parrotParrotYellowBlue();

        @Nullable Resource<Image> phantomPhantom();

        @Nullable Resource<Image> phantomPhantomEyes();

        @Nullable Resource<Image> pigPigCold();

        @Nullable Resource<Image> pigPigColdBaby();

        @Nullable Resource<Image> pigPigTemperate();

        @Nullable Resource<Image> pigPigTemperateBaby();

        @Nullable Resource<Image> pigPigWarm();

        @Nullable Resource<Image> pigPigWarmBaby();

        @Nullable Resource<Image> piglinPiglin();

        @Nullable Resource<Image> piglinPiglinBaby();

        @Nullable Resource<Image> piglinPiglinBrute();

        @Nullable Resource<Image> piglinZombifiedPiglin();

        @Nullable Resource<Image> piglinZombifiedPiglinBaby();

        @Nullable Resource<Image> playerSlimAlex();

        @Nullable Resource<Image> playerSlimAri();

        @Nullable Resource<Image> playerSlimEfe();

        @Nullable Resource<Image> playerSlimKai();

        @Nullable Resource<Image> playerSlimMakena();

        @Nullable Resource<Image> playerSlimNoor();

        @Nullable Resource<Image> playerSlimSteve();

        @Nullable Resource<Image> playerSlimSunny();

        @Nullable Resource<Image> playerSlimZuri();

        @Nullable Resource<Image> playerWideAlex();

        @Nullable Resource<Image> playerWideAri();

        @Nullable Resource<Image> playerWideEfe();

        @Nullable Resource<Image> playerWideKai();

        @Nullable Resource<Image> playerWideMakena();

        @Nullable Resource<Image> playerWideNoor();

        @Nullable Resource<Image> playerWideSteve();

        @Nullable Resource<Image> playerWideSunny();

        @Nullable Resource<Image> playerWideZuri();

        @Nullable Resource<Image> projectilesArrow();

        @Nullable Resource<Image> projectilesArrowSpectral();

        @Nullable Resource<Image> projectilesArrowTipped();

        @Nullable Resource<Image> projectilesWindCharge();

        @Nullable Resource<Image> rabbitRabbitBlack();

        @Nullable Resource<Image> rabbitRabbitBlackBaby();

        @Nullable Resource<Image> rabbitRabbitBrown();

        @Nullable Resource<Image> rabbitRabbitBrownBaby();

        @Nullable Resource<Image> rabbitRabbitCaerbannog();

        @Nullable Resource<Image> rabbitRabbitCaerbannogBaby();

        @Nullable Resource<Image> rabbitRabbitGold();

        @Nullable Resource<Image> rabbitRabbitGoldBaby();

        @Nullable Resource<Image> rabbitRabbitSalt();

        @Nullable Resource<Image> rabbitRabbitSaltBaby();

        @Nullable Resource<Image> rabbitRabbitToast();

        @Nullable Resource<Image> rabbitRabbitToastBaby();

        @Nullable Resource<Image> rabbitRabbitWhite();

        @Nullable Resource<Image> rabbitRabbitWhiteBaby();

        @Nullable Resource<Image> rabbitRabbitWhiteSplotched();

        @Nullable Resource<Image> rabbitRabbitWhiteSplotchedBaby();

        @Nullable Resource<Image> sheepSheep();

        @Nullable Resource<Image> sheepSheepBaby();

        @Nullable Resource<Image> sheepSheepWool();

        @Nullable Resource<Image> sheepSheepWoolBaby();

        @Nullable Resource<Image> sheepSheepWoolUndercoat();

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

        @Nullable Resource<Image> shieldFlow();

        @Nullable Resource<Image> shieldFlower();

        @Nullable Resource<Image> shieldGlobe();

        @Nullable Resource<Image> shieldGradient();

        @Nullable Resource<Image> shieldGradientUp();

        @Nullable Resource<Image> shieldGuster();

        @Nullable Resource<Image> shieldHalfHorizontal();

        @Nullable Resource<Image> shieldHalfHorizontalBottom();

        @Nullable Resource<Image> shieldHalfVertical();

        @Nullable Resource<Image> shieldHalfVerticalRight();

        @Nullable Resource<Image> shieldMojang();

        @Nullable Resource<Image> shieldPiglin();

        @Nullable Resource<Image> shieldRhombus();

        @Nullable Resource<Image> shieldShieldBase();

        @Nullable Resource<Image> shieldShieldBaseNopattern();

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

        @Nullable Resource<Image> signsAcacia();

        @Nullable Resource<Image> signsBamboo();

        @Nullable Resource<Image> signsBirch();

        @Nullable Resource<Image> signsCherry();

        @Nullable Resource<Image> signsCrimson();

        @Nullable Resource<Image> signsDarkOak();

        @Nullable Resource<Image> signsHangingAcacia();

        @Nullable Resource<Image> signsHangingBamboo();

        @Nullable Resource<Image> signsHangingBirch();

        @Nullable Resource<Image> signsHangingCherry();

        @Nullable Resource<Image> signsHangingCrimson();

        @Nullable Resource<Image> signsHangingDarkOak();

        @Nullable Resource<Image> signsHangingJungle();

        @Nullable Resource<Image> signsHangingMangrove();

        @Nullable Resource<Image> signsHangingOak();

        @Nullable Resource<Image> signsHangingPaleOak();

        @Nullable Resource<Image> signsHangingSpruce();

        @Nullable Resource<Image> signsHangingWarped();

        @Nullable Resource<Image> signsJungle();

        @Nullable Resource<Image> signsMangrove();

        @Nullable Resource<Image> signsOak();

        @Nullable Resource<Image> signsPaleOak();

        @Nullable Resource<Image> signsSpruce();

        @Nullable Resource<Image> signsWarped();

        @Nullable Resource<Image> silverfishSilverfish();

        @Nullable Resource<Image> skeletonBogged();

        @Nullable Resource<Image> skeletonBoggedOverlay();

        @Nullable Resource<Image> skeletonParched();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonStray();

        @Nullable Resource<Image> skeletonStrayOverlay();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snifferSniffer();

        @Nullable Resource<Image> snifferSnifflet();

        @Nullable Resource<Image> snowGolemSnowGolem();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderSpiderEyes();

        @Nullable Resource<Image> squidGlowSquid();

        @Nullable Resource<Image> squidGlowSquidBaby();

        @Nullable Resource<Image> squidSquid();

        @Nullable Resource<Image> squidSquidBaby();

        @Nullable Resource<Image> striderStrider();

        @Nullable Resource<Image> striderStriderBaby();

        @Nullable Resource<Image> striderStriderCold();

        @Nullable Resource<Image> striderStriderColdBaby();

        @Nullable Resource<Image> tadpoleTadpole();

        @Nullable Resource<Image> tridentTrident();

        @Nullable Resource<Image> tridentTridentRiptide();

        @Nullable Resource<Image> turtleTurtle();

        @Nullable Resource<Image> turtleTurtleBaby();

        @Nullable Resource<Image> villagerBabyDesert();

        @Nullable Resource<Image> villagerBabyJungle();

        @Nullable Resource<Image> villagerBabyPlains();

        @Nullable Resource<Image> villagerBabySavanna();

        @Nullable Resource<Image> villagerBabySnow();

        @Nullable Resource<Image> villagerBabySwamp();

        @Nullable Resource<Image> villagerBabyTaiga();

        @Nullable Resource<Image> villagerProfessionArmorer();

        @Nullable Resource<Image> villagerProfessionButcher();

        @Nullable Resource<Image> villagerProfessionCartographer();

        @Nullable Resource<Image> villagerProfessionCleric();

        @Nullable Resource<Image> villagerProfessionFarmer();

        @Nullable Resource<Image> villagerProfessionFisherman();

        @Nullable Resource<Image> villagerProfessionFletcher();

        @Nullable Resource<Image> villagerProfessionLeatherworker();

        @Nullable Resource<Image> villagerProfessionLibrarian();

        @Nullable Resource<Image> villagerProfessionMason();

        @Nullable Resource<Image> villagerProfessionNitwit();

        @Nullable Resource<Image> villagerProfessionShepherd();

        @Nullable Resource<Image> villagerProfessionToolsmith();

        @Nullable Resource<Image> villagerProfessionWeaponsmith();

        @Nullable Resource<Image> villagerProfessionLevelDiamond();

        @Nullable Resource<Image> villagerProfessionLevelEmerald();

        @Nullable Resource<Image> villagerProfessionLevelGold();

        @Nullable Resource<Image> villagerProfessionLevelIron();

        @Nullable Resource<Image> villagerProfessionLevelStone();

        @Nullable Resource<Image> villagerTypeDesert();

        @Nullable Resource<Image> villagerTypeJungle();

        @Nullable Resource<Image> villagerTypePlains();

        @Nullable Resource<Image> villagerTypeSavanna();

        @Nullable Resource<Image> villagerTypeSnow();

        @Nullable Resource<Image> villagerTypeSwamp();

        @Nullable Resource<Image> villagerTypeTaiga();

        @Nullable Resource<Image> villagerVillager();

        @Nullable Resource<Image> villagerVillagerBaby();

        @Nullable Resource<Image> wanderingTraderWanderingTrader();

        @Nullable Resource<Image> wardenWarden();

        @Nullable Resource<Image> wardenWardenBioluminescentLayer();

        @Nullable Resource<Image> wardenWardenHeart();

        @Nullable Resource<Image> wardenWardenPulsatingSpots1();

        @Nullable Resource<Image> wardenWardenPulsatingSpots2();

        @Nullable Resource<Image> witchWitch();

        @Nullable Resource<Image> witherWither();

        @Nullable Resource<Image> witherWitherArmor();

        @Nullable Resource<Image> witherWitherInvulnerable();

        @Nullable Resource<Image> wolfWolf();

        @Nullable Resource<Image> wolfWolfAngry();

        @Nullable Resource<Image> wolfWolfAngryBaby();

        @Nullable Resource<Image> wolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> wolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> wolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> wolfWolfAshen();

        @Nullable Resource<Image> wolfWolfAshenAngry();

        @Nullable Resource<Image> wolfWolfAshenAngryBaby();

        @Nullable Resource<Image> wolfWolfAshenBaby();

        @Nullable Resource<Image> wolfWolfAshenTame();

        @Nullable Resource<Image> wolfWolfAshenTameBaby();

        @Nullable Resource<Image> wolfWolfBaby();

        @Nullable Resource<Image> wolfWolfBlack();

        @Nullable Resource<Image> wolfWolfBlackAngry();

        @Nullable Resource<Image> wolfWolfBlackAngryBaby();

        @Nullable Resource<Image> wolfWolfBlackBaby();

        @Nullable Resource<Image> wolfWolfBlackTame();

        @Nullable Resource<Image> wolfWolfBlackTameBaby();

        @Nullable Resource<Image> wolfWolfChestnut();

        @Nullable Resource<Image> wolfWolfChestnutAngry();

        @Nullable Resource<Image> wolfWolfChestnutAngryBaby();

        @Nullable Resource<Image> wolfWolfChestnutBaby();

        @Nullable Resource<Image> wolfWolfChestnutTame();

        @Nullable Resource<Image> wolfWolfChestnutTameBaby();

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfCollarBaby();

        @Nullable Resource<Image> wolfWolfRusty();

        @Nullable Resource<Image> wolfWolfRustyAngry();

        @Nullable Resource<Image> wolfWolfRustyAngryBaby();

        @Nullable Resource<Image> wolfWolfRustyBaby();

        @Nullable Resource<Image> wolfWolfRustyTame();

        @Nullable Resource<Image> wolfWolfRustyTameBaby();

        @Nullable Resource<Image> wolfWolfSnowy();

        @Nullable Resource<Image> wolfWolfSnowyAngry();

        @Nullable Resource<Image> wolfWolfSnowyAngryBaby();

        @Nullable Resource<Image> wolfWolfSnowyBaby();

        @Nullable Resource<Image> wolfWolfSnowyTame();

        @Nullable Resource<Image> wolfWolfSnowyTameBaby();

        @Nullable Resource<Image> wolfWolfSpotted();

        @Nullable Resource<Image> wolfWolfSpottedAngry();

        @Nullable Resource<Image> wolfWolfSpottedAngryBaby();

        @Nullable Resource<Image> wolfWolfSpottedBaby();

        @Nullable Resource<Image> wolfWolfSpottedTame();

        @Nullable Resource<Image> wolfWolfSpottedTameBaby();

        @Nullable Resource<Image> wolfWolfStriped();

        @Nullable Resource<Image> wolfWolfStripedAngry();

        @Nullable Resource<Image> wolfWolfStripedAngryBaby();

        @Nullable Resource<Image> wolfWolfStripedBaby();

        @Nullable Resource<Image> wolfWolfStripedTame();

        @Nullable Resource<Image> wolfWolfStripedTameBaby();

        @Nullable Resource<Image> wolfWolfTame();

        @Nullable Resource<Image> wolfWolfTameBaby();

        @Nullable Resource<Image> wolfWolfWoods();

        @Nullable Resource<Image> wolfWolfWoodsAngry();

        @Nullable Resource<Image> wolfWolfWoodsAngryBaby();

        @Nullable Resource<Image> wolfWolfWoodsBaby();

        @Nullable Resource<Image> wolfWolfWoodsTame();

        @Nullable Resource<Image> wolfWolfWoodsTameBaby();

        @Nullable Resource<Image> zombieDrowned();

        @Nullable Resource<Image> zombieDrownedBaby();

        @Nullable Resource<Image> zombieDrownedOuterLayer();

        @Nullable Resource<Image> zombieDrownedOuterLayerBaby();

        @Nullable Resource<Image> zombieHusk();

        @Nullable Resource<Image> zombieHuskBaby();

        @Nullable Resource<Image> zombieZombie();

        @Nullable Resource<Image> zombieZombieBaby();

        @Nullable Resource<Image> zombieVillagerBabyDesert();

        @Nullable Resource<Image> zombieVillagerBabyJungle();

        @Nullable Resource<Image> zombieVillagerBabyPlains();

        @Nullable Resource<Image> zombieVillagerBabySavanna();

        @Nullable Resource<Image> zombieVillagerBabySnow();

        @Nullable Resource<Image> zombieVillagerBabySwamp();

        @Nullable Resource<Image> zombieVillagerBabyTaiga();

        @Nullable Resource<Image> zombieVillagerProfessionArmorer();

        @Nullable Resource<Image> zombieVillagerProfessionButcher();

        @Nullable Resource<Image> zombieVillagerProfessionCartographer();

        @Nullable Resource<Image> zombieVillagerProfessionCleric();

        @Nullable Resource<Image> zombieVillagerProfessionFarmer();

        @Nullable Resource<Image> zombieVillagerProfessionFisherman();

        @Nullable Resource<Image> zombieVillagerProfessionFletcher();

        @Nullable Resource<Image> zombieVillagerProfessionLeatherworker();

        @Nullable Resource<Image> zombieVillagerProfessionLibrarian();

        @Nullable Resource<Image> zombieVillagerProfessionMason();

        @Nullable Resource<Image> zombieVillagerProfessionNitwit();

        @Nullable Resource<Image> zombieVillagerProfessionShepherd();

        @Nullable Resource<Image> zombieVillagerProfessionToolsmith();

        @Nullable Resource<Image> zombieVillagerProfessionWeaponsmith();

        @Nullable Resource<Image> zombieVillagerProfessionLevelDiamond();

        @Nullable Resource<Image> zombieVillagerProfessionLevelEmerald();

        @Nullable Resource<Image> zombieVillagerProfessionLevelGold();

        @Nullable Resource<Image> zombieVillagerProfessionLevelIron();

        @Nullable Resource<Image> zombieVillagerProfessionLevelStone();

        @Nullable Resource<Image> zombieVillagerTypeDesert();

        @Nullable Resource<Image> zombieVillagerTypeJungle();

        @Nullable Resource<Image> zombieVillagerTypePlains();

        @Nullable Resource<Image> zombieVillagerTypeSavanna();

        @Nullable Resource<Image> zombieVillagerTypeSnow();

        @Nullable Resource<Image> zombieVillagerTypeSwamp();

        @Nullable Resource<Image> zombieVillagerTypeTaiga();

        @Nullable Resource<Image> zombieVillagerZombieVillager();

        @Nullable Resource<Image> zombieVillagerZombieVillagerBaby();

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

        @Nullable Resource<Image> containerNautilus();

        @Nullable Resource<Image> containerShulkerBox();

        @Nullable Resource<Image> containerSmithing();

        @Nullable Resource<Image> containerSmoker();

        @Nullable Resource<Image> containerStonecutter();

        @Nullable Resource<Image> containerVillager();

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

        @Nullable Resource<Image> hangingSignsPaleOak();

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

        @Nullable Resource<Image> spritesContainerBundleBundleProgressbarBorder();

        @Nullable Resource<Image> spritesContainerBundleBundleProgressbarFill();

        @Nullable Resource<Image> spritesContainerBundleBundleProgressbarFull();

        @Nullable Resource<Image> spritesContainerBundleSlotBackground();

        @Nullable Resource<Image> spritesContainerBundleSlotHighlightBack();

        @Nullable Resource<Image> spritesContainerBundleSlotHighlightFront();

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

        @Nullable Resource<Image> spritesContainerHorseChestSlots();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackground();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundAmbient();

        @Nullable Resource<Image> spritesContainerLoomError();

        @Nullable Resource<Image> spritesContainerLoomPattern();

        @Nullable Resource<Image> spritesContainerLoomPatternHighlighted();

        @Nullable Resource<Image> spritesContainerLoomPatternSelected();

        @Nullable Resource<Image> spritesContainerLoomScroller();

        @Nullable Resource<Image> spritesContainerLoomScrollerDisabled();

        @Nullable Resource<Image> spritesContainerSlot();

        @Nullable Resource<Image> spritesContainerSlotAmethystShard();

        @Nullable Resource<Image> spritesContainerSlotAxe();

        @Nullable Resource<Image> spritesContainerSlotBanner();

        @Nullable Resource<Image> spritesContainerSlotBannerPattern();

        @Nullable Resource<Image> spritesContainerSlotBoots();

        @Nullable Resource<Image> spritesContainerSlotBrewingFuel();

        @Nullable Resource<Image> spritesContainerSlotChestplate();

        @Nullable Resource<Image> spritesContainerSlotDiamond();

        @Nullable Resource<Image> spritesContainerSlotDye();

        @Nullable Resource<Image> spritesContainerSlotEmerald();

        @Nullable Resource<Image> spritesContainerSlotHelmet();

        @Nullable Resource<Image> spritesContainerSlotHoe();

        @Nullable Resource<Image> spritesContainerSlotHorseArmor();

        @Nullable Resource<Image> spritesContainerSlotIngot();

        @Nullable Resource<Image> spritesContainerSlotLapisLazuli();

        @Nullable Resource<Image> spritesContainerSlotLeggings();

        @Nullable Resource<Image> spritesContainerSlotLlamaArmor();

        @Nullable Resource<Image> spritesContainerSlotNautilusArmor();

        @Nullable Resource<Image> spritesContainerSlotNautilusArmorInventory();

        @Nullable Resource<Image> spritesContainerSlotPickaxe();

        @Nullable Resource<Image> spritesContainerSlotPotion();

        @Nullable Resource<Image> spritesContainerSlotQuartz();

        @Nullable Resource<Image> spritesContainerSlotRedstoneDust();

        @Nullable Resource<Image> spritesContainerSlotSaddle();

        @Nullable Resource<Image> spritesContainerSlotShield();

        @Nullable Resource<Image> spritesContainerSlotShovel();

        @Nullable Resource<Image> spritesContainerSlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> spritesContainerSlotSmithingTemplateNetheriteUpgrade();

        @Nullable Resource<Image> spritesContainerSlotSpear();

        @Nullable Resource<Image> spritesContainerSlotSword();

        @Nullable Resource<Image> spritesContainerSlotHighlightBack();

        @Nullable Resource<Image> spritesContainerSlotHighlightFront();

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

        @Nullable Resource<Image> spritesDialogWarningButton();

        @Nullable Resource<Image> spritesDialogWarningButtonDisabled();

        @Nullable Resource<Image> spritesDialogWarningButtonHighlighted();

        @Nullable Resource<Image> spritesGamemodeSwitcherSelection();

        @Nullable Resource<Image> spritesGamemodeSwitcherSlot();

        @Nullable Resource<Image> spritesHudAir();

        @Nullable Resource<Image> spritesHudAirBursting();

        @Nullable Resource<Image> spritesHudAirEmpty();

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

        @Nullable Resource<Image> spritesHudLocatorBarArrowDown();

        @Nullable Resource<Image> spritesHudLocatorBarArrowUp();

        @Nullable Resource<Image> spritesHudLocatorBarBackground();

        @Nullable Resource<Image> spritesHudLocatorBarDotBowtie();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault0();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault1();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault2();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault3();

        @Nullable Resource<Image> spritesIconAccessibility();

        @Nullable Resource<Image> spritesIconChatModified();

        @Nullable Resource<Image> spritesIconCheckmark();

        @Nullable Resource<Image> spritesIconDraftReport();

        @Nullable Resource<Image> spritesIconInfo();

        @Nullable Resource<Image> spritesIconInvite();

        @Nullable Resource<Image> spritesIconLanguage();

        @Nullable Resource<Image> spritesIconLink();

        @Nullable Resource<Image> spritesIconLinkHighlighted();

        @Nullable Resource<Image> spritesIconMusicNotes();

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

        @Nullable Resource<Image> spritesToastNowPlaying();

        @Nullable Resource<Image> spritesToastRecipe();

        @Nullable Resource<Image> spritesToastRecipeBook();

        @Nullable Resource<Image> spritesToastRightClick();

        @Nullable Resource<Image> spritesToastSocialInteractions();

        @Nullable Resource<Image> spritesToastSystem();

        @Nullable Resource<Image> spritesToastTree();

        @Nullable Resource<Image> spritesToastTutorial();

        @Nullable Resource<Image> spritesToastWoodenPlanks();

        @Nullable Resource<Image> spritesTooltipBackground();

        @Nullable Resource<Image> spritesTooltipFrame();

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

        @Nullable Resource<Image> spritesWidgetPreedit();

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
    interface ModelsBlock extends Minecraft1219Platform.ModelsBlock {

        @Nullable Resource<Model> goldenDandelion();

        @Nullable Resource<Model> pottedGoldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft12111Platform.ModelsItem {

        @Nullable Resource<Model> goldenDandelion();

    }

    @ApiStatus.NonExtendable
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag air();

        @NotNull Feature.Tag allHangingSigns();

        @NotNull Feature.Tag allSigns();

        @NotNull Feature.Tag ancientCityReplaceable();

        @NotNull Feature.Tag animalsSpawnableOn();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag armadilloSpawnableOn();

        @NotNull Feature.Tag axolotlsSpawnableOn();

        @NotNull Feature.Tag azaleaGrowsOn();

        @NotNull Feature.Tag azaleaRootReplaceable();

        @NotNull Feature.Tag badlandsTerracotta();

        @NotNull Feature.Tag bambooBlocks();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag batsSpawnableOn();

        @NotNull Feature.Tag beaconBaseBlocks();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeAttractive();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag beneathBambooPodzolReplaceable();

        @NotNull Feature.Tag beneathTreePodzolReplaceable();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelSandStepSoundBlocks();

        @NotNull Feature.Tag camelsSpawnableOn();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag canGlideThrough();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cannotReplaceBelowTreeTrunk();

        @NotNull Feature.Tag cannotSupportKelp();

        @NotNull Feature.Tag cannotSupportSeagrass();

        @NotNull Feature.Tag cannotSupportSnowLayer();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag ceilingHangingSigns();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag climbable();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag combinationStepSoundBlocks();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag concretePowder();

        @NotNull Feature.Tag convertableToMud();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag crystalSoundBlocks();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag edibleForSheep();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag enablesBubbleColumnDragDown();

        @NotNull Feature.Tag enablesBubbleColumnPushUp();

        @NotNull Feature.Tag enchantmentPowerProvider();

        @NotNull Feature.Tag enchantmentPowerTransmitter();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag fallDamageResetting();

        @NotNull Feature.Tag featuresCannotReplace();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fire();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag forestRockCanPlaceOn();

        @NotNull Feature.Tag foxesSpawnableOn();

        @NotNull Feature.Tag frogPreferJumpTo();

        @NotNull Feature.Tag frogsSpawnableOn();

        @NotNull Feature.Tag geodeInvalidBlocks();

        @NotNull Feature.Tag goatsSpawnableOn();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag grassBlocks();

        @NotNull Feature.Tag growsCrops();

        @NotNull Feature.Tag guardedByPiglins();

        @NotNull Feature.Tag happyGhastAvoids();

        @NotNull Feature.Tag hoglinRepellents();

        @NotNull Feature.Tag hugeBrownMushroomCanPlaceOn();

        @NotNull Feature.Tag hugeRedMushroomCanPlaceOn();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag iceSpikeReplaceable();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag incorrectForCopperTool();

        @NotNull Feature.Tag incorrectForDiamondTool();

        @NotNull Feature.Tag incorrectForGoldTool();

        @NotNull Feature.Tag incorrectForIronTool();

        @NotNull Feature.Tag incorrectForNetheriteTool();

        @NotNull Feature.Tag incorrectForStoneTool();

        @NotNull Feature.Tag incorrectForWoodenTool();

        @NotNull Feature.Tag infiniburnEnd();

        @NotNull Feature.Tag infiniburnNether();

        @NotNull Feature.Tag infiniburnOverworld();

        @NotNull Feature.Tag insideStepSoundBlocks();

        @NotNull Feature.Tag invalidSpawnInside();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag lavaPoolStoneCannotReplace();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lightningRods();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag lushGroundReplaceable();

        @NotNull Feature.Tag maintainsFarmland();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mangroveLogsCanGrowThrough();

        @NotNull Feature.Tag mangroveRootsCanGrowThrough();

        @NotNull Feature.Tag mineableAxe();

        @NotNull Feature.Tag mineableHoe();

        @NotNull Feature.Tag mineablePickaxe();

        @NotNull Feature.Tag mineableShovel();

        @NotNull Feature.Tag mobInteractableDoors();

        @NotNull Feature.Tag mooshroomsSpawnableOn();

        @NotNull Feature.Tag mossBlocks();

        @NotNull Feature.Tag mossReplaceable();

        @NotNull Feature.Tag mud();

        @NotNull Feature.Tag needsDiamondTool();

        @NotNull Feature.Tag needsIronTool();

        @NotNull Feature.Tag needsStoneTool();

        @NotNull Feature.Tag netherCarverReplaceables();

        @NotNull Feature.Tag nylium();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag overridesMushroomLightRequirement();

        @NotNull Feature.Tag overworldCarverReplaceables();

        @NotNull Feature.Tag overworldNaturalLogs();

        @NotNull Feature.Tag paleOakLogs();

        @NotNull Feature.Tag parrotsSpawnableOn();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag polarBearsSpawnableOnAlternate();

        @NotNull Feature.Tag portals();

        @NotNull Feature.Tag pressurePlates();

        @NotNull Feature.Tag preventMobSpawningInside();

        @NotNull Feature.Tag preventsNearbyLeafDecay();

        @NotNull Feature.Tag rabbitsSpawnableOn();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag replaceable();

        @NotNull Feature.Tag replaceableByMushrooms();

        @NotNull Feature.Tag replaceableByTrees();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snapsGoatHorn();

        @NotNull Feature.Tag snifferDiggableBlock();

        @NotNull Feature.Tag snifferEggHatchBoost();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag soulSpeedBlocks();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneButtons();

        @NotNull Feature.Tag stoneOreReplaceables();

        @NotNull Feature.Tag stonePressurePlates();

        @NotNull Feature.Tag striderWarmBlocks();

        @NotNull Feature.Tag substrateOverworld();

        @NotNull Feature.Tag supportOverrideCactusFlower();

        @NotNull Feature.Tag supportOverrideSnowLayer();

        @NotNull Feature.Tag supportsAzalea();

        @NotNull Feature.Tag supportsBamboo();

        @NotNull Feature.Tag supportsBigDripleaf();

        @NotNull Feature.Tag supportsCactus();

        @NotNull Feature.Tag supportsChorusFlower();

        @NotNull Feature.Tag supportsChorusPlant();

        @NotNull Feature.Tag supportsCocoa();

        @NotNull Feature.Tag supportsCrimsonFungus();

        @NotNull Feature.Tag supportsCrimsonRoots();

        @NotNull Feature.Tag supportsCrops();

        @NotNull Feature.Tag supportsDryVegetation();

        @NotNull Feature.Tag supportsFrogspawn();

        @NotNull Feature.Tag supportsHangingMangrovePropagule();

        @NotNull Feature.Tag supportsLilyPad();

        @NotNull Feature.Tag supportsMangrovePropagule();

        @NotNull Feature.Tag supportsMelonStem();

        @NotNull Feature.Tag supportsMelonStemFruit();

        @NotNull Feature.Tag supportsNetherSprouts();

        @NotNull Feature.Tag supportsNetherWart();

        @NotNull Feature.Tag supportsPumpkinStem();

        @NotNull Feature.Tag supportsPumpkinStemFruit();

        @NotNull Feature.Tag supportsSmallDripleaf();

        @NotNull Feature.Tag supportsStemCrops();

        @NotNull Feature.Tag supportsStemFruit();

        @NotNull Feature.Tag supportsSugarCane();

        @NotNull Feature.Tag supportsSugarCaneAdjacently();

        @NotNull Feature.Tag supportsVegetation();

        @NotNull Feature.Tag supportsWarpedFungus();

        @NotNull Feature.Tag supportsWarpedRoots();

        @NotNull Feature.Tag supportsWitherRose();

        @NotNull Feature.Tag swordEfficient();

        @NotNull Feature.Tag swordInstantlyMines();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trailRuinsReplaceable();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds();

        @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds();

        @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag unstableBottomCenter();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag vibrationResonators();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag wallHangingSigns();

        @NotNull Feature.Tag wallPostOverride();

        @NotNull Feature.Tag wallSigns();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag witherImmune();

        @NotNull Feature.Tag witherSummonBaseBlocks();

        @NotNull Feature.Tag wolvesSpawnableOn();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenShelves();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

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

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeFood();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag bookCloningTarget();

        @NotNull Feature.Tag bookshelfBooks();

        @NotNull Feature.Tag breaksDecoratedPots();

        @NotNull Feature.Tag brewingFuel();

        @NotNull Feature.Tag bundles();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelFood();

        @NotNull Feature.Tag camelHuskFood();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag catCollarDyes();

        @NotNull Feature.Tag catFood();

        @NotNull Feature.Tag cauldronCanRemoveDye();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag chestArmor();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag chickenFood();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag copperToolMaterials();

        @NotNull Feature.Tag cowFood();

        @NotNull Feature.Tag creeperDropMusicDiscs();

        @NotNull Feature.Tag creeperIgniters();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag decoratedPotIngredients();

        @NotNull Feature.Tag decoratedPotSherds();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag diamondToolMaterials();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag drownedPreferredWeapons();

        @NotNull Feature.Tag duplicatesAllays();

        @NotNull Feature.Tag dyes();

        @NotNull Feature.Tag eggs();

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

        @NotNull Feature.Tag enchantableLunge();

        @NotNull Feature.Tag enchantableMace();

        @NotNull Feature.Tag enchantableMeleeWeapon();

        @NotNull Feature.Tag enchantableMining();

        @NotNull Feature.Tag enchantableMiningLoot();

        @NotNull Feature.Tag enchantableSharpWeapon();

        @NotNull Feature.Tag enchantableSweeping();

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

        @NotNull Feature.Tag furnaceMinecartFuel();

        @NotNull Feature.Tag gazeDisguiseEquipment();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag goldToolMaterials();

        @NotNull Feature.Tag grassBlocks();

        @NotNull Feature.Tag hangingSigns();

        @NotNull Feature.Tag happyGhastFood();

        @NotNull Feature.Tag happyGhastTemptItems();

        @NotNull Feature.Tag harnesses();

        @NotNull Feature.Tag headArmor();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag hoglinFood();

        @NotNull Feature.Tag horseFood();

        @NotNull Feature.Tag horseTemptItems();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag ironToolMaterials();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag legArmor();

        @NotNull Feature.Tag lightningRods();

        @NotNull Feature.Tag llamaFood();

        @NotNull Feature.Tag llamaTemptItems();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag loomDyes();

        @NotNull Feature.Tag loomPatterns();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mapInvisibilityEquipment();

        @NotNull Feature.Tag meat();

        @NotNull Feature.Tag metalNuggets();

        @NotNull Feature.Tag mossBlocks();

        @NotNull Feature.Tag mud();

        @NotNull Feature.Tag nautilusBucketFood();

        @NotNull Feature.Tag nautilusFood();

        @NotNull Feature.Tag nautilusTamingItems();

        @NotNull Feature.Tag netheriteToolMaterials();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag noteblockTopInstruments();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag ocelotFood();

        @NotNull Feature.Tag paleOakLogs();

        @NotNull Feature.Tag pandaEatsFromGround();

        @NotNull Feature.Tag pandaFood();

        @NotNull Feature.Tag parrotFood();

        @NotNull Feature.Tag parrotPoisonousFood();

        @NotNull Feature.Tag pickaxes();

        @NotNull Feature.Tag pigFood();

        @NotNull Feature.Tag piglinFood();

        @NotNull Feature.Tag piglinLoved();

        @NotNull Feature.Tag piglinPreferredWeapons();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag piglinSafeArmor();

        @NotNull Feature.Tag pillagerPreferredWeapons();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rabbitFood();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag repairsChainArmor();

        @NotNull Feature.Tag repairsCopperArmor();

        @NotNull Feature.Tag repairsDiamondArmor();

        @NotNull Feature.Tag repairsGoldArmor();

        @NotNull Feature.Tag repairsIronArmor();

        @NotNull Feature.Tag repairsLeatherArmor();

        @NotNull Feature.Tag repairsNetheriteArmor();

        @NotNull Feature.Tag repairsTurtleHelmet();

        @NotNull Feature.Tag repairsWolfArmor();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag shearableFromCopperGolem();

        @NotNull Feature.Tag sheepFood();

        @NotNull Feature.Tag shovels();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag skeletonPreferredWeapons();

        @NotNull Feature.Tag skulls();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snifferFood();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag spears();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneButtons();

        @NotNull Feature.Tag stoneCraftingMaterials();

        @NotNull Feature.Tag stoneToolMaterials();

        @NotNull Feature.Tag striderFood();

        @NotNull Feature.Tag striderTemptItems();

        @NotNull Feature.Tag swords();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag trimMaterials();

        @NotNull Feature.Tag trimmableArmor();

        @NotNull Feature.Tag turtleFood();

        @NotNull Feature.Tag villagerPicksUp();

        @NotNull Feature.Tag villagerPlantableSeeds();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag witherSkeletonDislikedWeapons();

        @NotNull Feature.Tag wolfCollarDyes();

        @NotNull Feature.Tag wolfFood();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenShelves();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenToolMaterials();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

        @NotNull Feature.Tag zombieHorseFood();

    }

    @ApiStatus.NonExtendable
    interface FluidTags extends Minecraft1130Platform.FluidTags {

        @NotNull Feature.Tag bubbleColumnCanOccupy();

        @NotNull Feature.Tag supportsFrogspawn();

        @NotNull Feature.Tag supportsLilyPad();

        @NotNull Feature.Tag supportsSugarCaneAdjacently();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft12111Platform.EntityTags {

        @NotNull Feature.Tag cannotBeAgeLocked();

    }

    @ApiStatus.NonExtendable
    interface RenderLayers {

        @Nullable Key<Key.RenderLayer> cutout();

        @Nullable Key<Key.RenderLayer> solid();

        @Nullable Key<Key.RenderLayer> translucent();

    }

}
