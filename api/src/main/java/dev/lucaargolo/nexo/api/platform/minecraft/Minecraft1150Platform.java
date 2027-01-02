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
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1150Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1140Platform.Biomes biomes();

    @NotNull Minecraft1140Platform.Decorations decorations();

    @NotNull Minecraft1140Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft1140Platform.Keys keys();

    @NotNull Minecraft1144Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1130Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1140Platform.SoundsEvent event();

        @NotNull SoundsItem item();

        @NotNull Minecraft1130Platform.SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft1140Platform.LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1140Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull PropertiesBlock block();

        @NotNull Minecraft1130Platform.PropertiesFluid fluid();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1130Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1130Platform.ImagesModels models();

        @NotNull Minecraft1140Platform.ImagesPainting painting();

        @NotNull Minecraft1140Platform.ImagesParticle particle();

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

        @NotNull Minecraft1140Platform.RecipeTags recipe();

        @NotNull Minecraft100Platform.BiomeTags biome();

        @NotNull Minecraft100Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1140Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> beeNest();

        @NotNull Feature.Identity<BlockBase> beehive();

        @NotNull Feature.Identity<BlockBase> honeyBlock();

        @NotNull Feature.Identity<BlockBase> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1140Platform.Items {

        @NotNull Feature.Identity<ItemBase> beeNest();

        @NotNull Feature.Identity<ItemBase> beeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beehive();

        @NotNull Feature.Identity<ItemBase> honeyBlock();

        @NotNull Feature.Identity<ItemBase> honeyBottle();

        @NotNull Feature.Identity<ItemBase> honeycomb();

        @NotNull Feature.Identity<ItemBase> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1140Platform.Entities {

        @NotNull Feature.Identity<EntityBase> bee();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1140Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> beehiveDrip();

        @NotNull Feature.Identity<SoundBase> beehiveEnter();

        @NotNull Feature.Identity<SoundBase> beehiveExit();

        @NotNull Feature.Identity<SoundBase> beehiveShear();

        @NotNull Feature.Identity<SoundBase> beehiveWork();

        @NotNull Feature.Identity<SoundBase> honeyBlockBreak();

        @NotNull Feature.Identity<SoundBase> honeyBlockFall();

        @NotNull Feature.Identity<SoundBase> honeyBlockHit();

        @NotNull Feature.Identity<SoundBase> honeyBlockPlace();

        @NotNull Feature.Identity<SoundBase> honeyBlockSlide();

        @NotNull Feature.Identity<SoundBase> honeyBlockStep();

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

        @NotNull Feature.Identity<SoundBase> beeDeath();

        @NotNull Feature.Identity<SoundBase> beeHurt();

        @NotNull Feature.Identity<SoundBase> beeLoop();

        @NotNull Feature.Identity<SoundBase> beeLoopAggressive();

        @NotNull Feature.Identity<SoundBase> beePollinate();

        @NotNull Feature.Identity<SoundBase> beeSting();

        @NotNull Feature.Identity<SoundBase> blazeAmbient();

        @NotNull Feature.Identity<SoundBase> blazeBurn();

        @NotNull Feature.Identity<SoundBase> blazeDeath();

        @NotNull Feature.Identity<SoundBase> blazeHurt();

        @NotNull Feature.Identity<SoundBase> blazeShoot();

        @NotNull Feature.Identity<SoundBase> boatPaddleLand();

        @NotNull Feature.Identity<SoundBase> boatPaddleWater();

        @NotNull Feature.Identity<SoundBase> catAmbient();

        @NotNull Feature.Identity<SoundBase> catBegForFood();

        @NotNull Feature.Identity<SoundBase> catDeath();

        @NotNull Feature.Identity<SoundBase> catEat();

        @NotNull Feature.Identity<SoundBase> catHiss();

        @NotNull Feature.Identity<SoundBase> catHurt();

        @NotNull Feature.Identity<SoundBase> catPurr();

        @NotNull Feature.Identity<SoundBase> catPurreow();

        @NotNull Feature.Identity<SoundBase> catStrayAmbient();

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

        @NotNull Feature.Identity<SoundBase> evokerCelebrate();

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

        @NotNull Feature.Identity<SoundBase> foxAggro();

        @NotNull Feature.Identity<SoundBase> foxAmbient();

        @NotNull Feature.Identity<SoundBase> foxBite();

        @NotNull Feature.Identity<SoundBase> foxDeath();

        @NotNull Feature.Identity<SoundBase> foxEat();

        @NotNull Feature.Identity<SoundBase> foxHurt();

        @NotNull Feature.Identity<SoundBase> foxScreech();

        @NotNull Feature.Identity<SoundBase> foxSleep();

        @NotNull Feature.Identity<SoundBase> foxSniff();

        @NotNull Feature.Identity<SoundBase> foxSpit();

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

        @NotNull Feature.Identity<SoundBase> ironGolemDamage();

        @NotNull Feature.Identity<SoundBase> ironGolemDeath();

        @NotNull Feature.Identity<SoundBase> ironGolemHurt();

        @NotNull Feature.Identity<SoundBase> ironGolemRepair();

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

        @NotNull Feature.Identity<SoundBase> mooshroomConvert();

        @NotNull Feature.Identity<SoundBase> mooshroomEat();

        @NotNull Feature.Identity<SoundBase> mooshroomMilk();

        @NotNull Feature.Identity<SoundBase> mooshroomShear();

        @NotNull Feature.Identity<SoundBase> mooshroomSuspiciousMilk();

        @NotNull Feature.Identity<SoundBase> muleAmbient();

        @NotNull Feature.Identity<SoundBase> muleChest();

        @NotNull Feature.Identity<SoundBase> muleDeath();

        @NotNull Feature.Identity<SoundBase> muleHurt();

        @NotNull Feature.Identity<SoundBase> ocelotAmbient();

        @NotNull Feature.Identity<SoundBase> ocelotDeath();

        @NotNull Feature.Identity<SoundBase> ocelotHurt();

        @NotNull Feature.Identity<SoundBase> paintingBreak();

        @NotNull Feature.Identity<SoundBase> paintingPlace();

        @NotNull Feature.Identity<SoundBase> pandaAggressiveAmbient();

        @NotNull Feature.Identity<SoundBase> pandaAmbient();

        @NotNull Feature.Identity<SoundBase> pandaBite();

        @NotNull Feature.Identity<SoundBase> pandaCantBreed();

        @NotNull Feature.Identity<SoundBase> pandaDeath();

        @NotNull Feature.Identity<SoundBase> pandaEat();

        @NotNull Feature.Identity<SoundBase> pandaHurt();

        @NotNull Feature.Identity<SoundBase> pandaPreSneeze();

        @NotNull Feature.Identity<SoundBase> pandaSneeze();

        @NotNull Feature.Identity<SoundBase> pandaStep();

        @NotNull Feature.Identity<SoundBase> pandaWorriedAmbient();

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

        @NotNull Feature.Identity<SoundBase> parrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> parrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> parrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> parrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> parrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> parrotImitatePillager();

        @NotNull Feature.Identity<SoundBase> parrotImitateRavager();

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

        @NotNull Feature.Identity<SoundBase> parrotImitateZombie();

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

        @NotNull Feature.Identity<SoundBase> pillagerAmbient();

        @NotNull Feature.Identity<SoundBase> pillagerCelebrate();

        @NotNull Feature.Identity<SoundBase> pillagerDeath();

        @NotNull Feature.Identity<SoundBase> pillagerHurt();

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

        @NotNull Feature.Identity<SoundBase> playerHurtSweetBerryBush();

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

        @NotNull Feature.Identity<SoundBase> ravagerAmbient();

        @NotNull Feature.Identity<SoundBase> ravagerAttack();

        @NotNull Feature.Identity<SoundBase> ravagerCelebrate();

        @NotNull Feature.Identity<SoundBase> ravagerDeath();

        @NotNull Feature.Identity<SoundBase> ravagerHurt();

        @NotNull Feature.Identity<SoundBase> ravagerRoar();

        @NotNull Feature.Identity<SoundBase> ravagerStep();

        @NotNull Feature.Identity<SoundBase> ravagerStunned();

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

        @NotNull Feature.Identity<SoundBase> villagerCelebrate();

        @NotNull Feature.Identity<SoundBase> villagerDeath();

        @NotNull Feature.Identity<SoundBase> villagerHurt();

        @NotNull Feature.Identity<SoundBase> villagerNo();

        @NotNull Feature.Identity<SoundBase> villagerTrade();

        @NotNull Feature.Identity<SoundBase> villagerWorkArmorer();

        @NotNull Feature.Identity<SoundBase> villagerWorkButcher();

        @NotNull Feature.Identity<SoundBase> villagerWorkCartographer();

        @NotNull Feature.Identity<SoundBase> villagerWorkCleric();

        @NotNull Feature.Identity<SoundBase> villagerWorkFarmer();

        @NotNull Feature.Identity<SoundBase> villagerWorkFisherman();

        @NotNull Feature.Identity<SoundBase> villagerWorkFletcher();

        @NotNull Feature.Identity<SoundBase> villagerWorkLeatherworker();

        @NotNull Feature.Identity<SoundBase> villagerWorkLibrarian();

        @NotNull Feature.Identity<SoundBase> villagerWorkMason();

        @NotNull Feature.Identity<SoundBase> villagerWorkShepherd();

        @NotNull Feature.Identity<SoundBase> villagerWorkToolsmith();

        @NotNull Feature.Identity<SoundBase> villagerWorkWeaponsmith();

        @NotNull Feature.Identity<SoundBase> villagerYes();

        @NotNull Feature.Identity<SoundBase> vindicatorAmbient();

        @NotNull Feature.Identity<SoundBase> vindicatorCelebrate();

        @NotNull Feature.Identity<SoundBase> vindicatorDeath();

        @NotNull Feature.Identity<SoundBase> vindicatorHurt();

        @NotNull Feature.Identity<SoundBase> wanderingTraderAmbient();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDeath();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDisappeared();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkMilk();

        @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkPotion();

        @NotNull Feature.Identity<SoundBase> wanderingTraderHurt();

        @NotNull Feature.Identity<SoundBase> wanderingTraderNo();

        @NotNull Feature.Identity<SoundBase> wanderingTraderReappeared();

        @NotNull Feature.Identity<SoundBase> wanderingTraderTrade();

        @NotNull Feature.Identity<SoundBase> wanderingTraderYes();

        @NotNull Feature.Identity<SoundBase> witchAmbient();

        @NotNull Feature.Identity<SoundBase> witchCelebrate();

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
    interface SoundsItem extends Minecraft1140Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> honeyBottleDrink();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1140Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> drippingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingNectar();

        @NotNull Feature.Identity<ParticleBase> landingHoney();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1140Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> beeNest();

        @NotNull Feature.Identity<LootBase> beehive();

        @NotNull Feature.Identity<LootBase> honeyBlock();

        @NotNull Feature.Identity<LootBase> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1140Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> bee();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1140Platform.Commands {

        @NotNull Feature.Identity<CommandBase> spectate();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1140Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1140Platform.ImagesBlock {

        @Nullable Resource<Image> beeNestBottom();

        @Nullable Resource<Image> beeNestFront();

        @Nullable Resource<Image> beeNestFrontHoney();

        @Nullable Resource<Image> beeNestSide();

        @Nullable Resource<Image> beeNestTop();

        @Nullable Resource<Image> beehiveEnd();

        @Nullable Resource<Image> beehiveFront();

        @Nullable Resource<Image> beehiveFrontHoney();

        @Nullable Resource<Image> beehiveSide();

        @Nullable Resource<Image> honeyBlockBottom();

        @Nullable Resource<Image> honeyBlockSide();

        @Nullable Resource<Image> honeyBlockTop();

        @Nullable Resource<Image> honeycombBlock();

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

        @Nullable Resource<Image> bannerGlobe();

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

        @Nullable Resource<Image> beeBee();

        @Nullable Resource<Image> beeBeeAngry();

        @Nullable Resource<Image> beeBeeAngryNectar();

        @Nullable Resource<Image> beeBeeNectar();

        @Nullable Resource<Image> beeBeeStinger();

        @Nullable Resource<Image> bellBellBody();

        @Nullable Resource<Image> blaze();

        @Nullable Resource<Image> boatAcacia();

        @Nullable Resource<Image> boatBirch();

        @Nullable Resource<Image> boatDarkOak();

        @Nullable Resource<Image> boatJungle();

        @Nullable Resource<Image> boatOak();

        @Nullable Resource<Image> boatSpruce();

        @Nullable Resource<Image> catAllBlack();

        @Nullable Resource<Image> catBlack();

        @Nullable Resource<Image> catBritishShorthair();

        @Nullable Resource<Image> catCalico();

        @Nullable Resource<Image> catCatCollar();

        @Nullable Resource<Image> catJellie();

        @Nullable Resource<Image> catOcelot();

        @Nullable Resource<Image> catPersian();

        @Nullable Resource<Image> catRagdoll();

        @Nullable Resource<Image> catRed();

        @Nullable Resource<Image> catSiamese();

        @Nullable Resource<Image> catTabby();

        @Nullable Resource<Image> catWhite();

        @Nullable Resource<Image> chestChristmas();

        @Nullable Resource<Image> chestChristmasLeft();

        @Nullable Resource<Image> chestChristmasRight();

        @Nullable Resource<Image> chestEnder();

        @Nullable Resource<Image> chestNormal();

        @Nullable Resource<Image> chestNormalLeft();

        @Nullable Resource<Image> chestNormalRight();

        @Nullable Resource<Image> chestTrapped();

        @Nullable Resource<Image> chestTrappedLeft();

        @Nullable Resource<Image> chestTrappedRight();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> conduitBase();

        @Nullable Resource<Image> conduitBreakParticle();

        @Nullable Resource<Image> conduitCage();

        @Nullable Resource<Image> conduitClosedEye();

        @Nullable Resource<Image> conduitOpenEye();

        @Nullable Resource<Image> conduitWind();

        @Nullable Resource<Image> conduitWindVertical();

        @Nullable Resource<Image> cowBrownMooshroom();

        @Nullable Resource<Image> cowCow();

        @Nullable Resource<Image> cowRedMooshroom();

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

        @Nullable Resource<Image> fishingHook();

        @Nullable Resource<Image> foxFox();

        @Nullable Resource<Image> foxFoxSleep();

        @Nullable Resource<Image> foxSnowFox();

        @Nullable Resource<Image> foxSnowFoxSleep();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> guardian();

        @Nullable Resource<Image> guardianBeam();

        @Nullable Resource<Image> guardianElder();

        @Nullable Resource<Image> horseArmorHorseArmorDiamond();

        @Nullable Resource<Image> horseArmorHorseArmorGold();

        @Nullable Resource<Image> horseArmorHorseArmorIron();

        @Nullable Resource<Image> horseArmorHorseArmorLeather();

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

        @Nullable Resource<Image> illagerPillager();

        @Nullable Resource<Image> illagerRavager();

        @Nullable Resource<Image> illagerVex();

        @Nullable Resource<Image> illagerVexCharging();

        @Nullable Resource<Image> illagerVindicator();

        @Nullable Resource<Image> ironGolemIronGolem();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessHigh();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessLow();

        @Nullable Resource<Image> ironGolemIronGolemCrackinessMedium();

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

        @Nullable Resource<Image> llamaDecorTraderLlama();

        @Nullable Resource<Image> llamaDecorWhite();

        @Nullable Resource<Image> llamaDecorYellow();

        @Nullable Resource<Image> llamaGray();

        @Nullable Resource<Image> llamaSpit();

        @Nullable Resource<Image> llamaWhite();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> pandaAggressivePanda();

        @Nullable Resource<Image> pandaBrownPanda();

        @Nullable Resource<Image> pandaLazyPanda();

        @Nullable Resource<Image> pandaPanda();

        @Nullable Resource<Image> pandaPlayfulPanda();

        @Nullable Resource<Image> pandaWeakPanda();

        @Nullable Resource<Image> pandaWorriedPanda();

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

        @Nullable Resource<Image> shieldGlobe();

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

        @Nullable Resource<Image> signsAcacia();

        @Nullable Resource<Image> signsBirch();

        @Nullable Resource<Image> signsDarkOak();

        @Nullable Resource<Image> signsJungle();

        @Nullable Resource<Image> signsOak();

        @Nullable Resource<Image> signsSpruce();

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

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tridentRiptide();

        @Nullable Resource<Image> turtleBigSeaTurtle();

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

        @Nullable Resource<Image> wanderingTrader();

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

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> accessibility();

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

        @Nullable Resource<Image> checkbox();

        @Nullable Resource<Image> containerAnvil();

        @Nullable Resource<Image> containerBeacon();

        @Nullable Resource<Image> containerBlastFurnace();

        @Nullable Resource<Image> containerBrewingStand();

        @Nullable Resource<Image> containerCartographyTable();

        @Nullable Resource<Image> containerCraftingTable();

        @Nullable Resource<Image> containerCreativeInventoryTabInventory();

        @Nullable Resource<Image> containerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> containerCreativeInventoryTabItems();

        @Nullable Resource<Image> containerCreativeInventoryTabs();

        @Nullable Resource<Image> containerDispenser();

        @Nullable Resource<Image> containerEnchantingTable();

        @Nullable Resource<Image> containerFurnace();

        @Nullable Resource<Image> containerGeneric54();

        @Nullable Resource<Image> containerGrindstone();

        @Nullable Resource<Image> containerHopper();

        @Nullable Resource<Image> containerHorse();

        @Nullable Resource<Image> containerInventory();

        @Nullable Resource<Image> containerLoom();

        @Nullable Resource<Image> containerShulkerBox();

        @Nullable Resource<Image> containerSmoker();

        @Nullable Resource<Image> containerStatsIcons();

        @Nullable Resource<Image> containerStonecutter();

        @Nullable Resource<Image> containerVillager2();

        @Nullable Resource<Image> demoBackground();

        @Nullable Resource<Image> icons();

        @Nullable Resource<Image> optionsBackground();

        @Nullable Resource<Image> presetsIsles();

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
    interface ImagesItem extends Minecraft1140Platform.ImagesItem {

        @Nullable Resource<Image> honeyBottle();

        @Nullable Resource<Image> honeycomb();

    }

    @ApiStatus.NonExtendable
    interface ImagesMap extends Minecraft161Platform.ImagesMap {

        @Nullable Resource<Image> mapBackgroundCheckerboard();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1140Platform.ModelsBlock {

        @Nullable Resource<Model> beeNest();

        @Nullable Resource<Model> beeNestHoney();

        @Nullable Resource<Model> beehive();

        @Nullable Resource<Model> beehiveHoney();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeycombBlock();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1140Platform.ModelsItem {

        @Nullable Resource<Model> beeNest();

        @Nullable Resource<Model> beeSpawnEgg();

        @Nullable Resource<Model> beehive();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> honeycombBlock();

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

    }

    @ApiStatus.NonExtendable
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag bambooPlantableOn();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag carpets();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag portals();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag wallSigns();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag witherImmune();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1140Platform.ItemTags {

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag tallFlowers();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1140Platform.EntityTags {

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag beehiveInhabitors();

    }

}
