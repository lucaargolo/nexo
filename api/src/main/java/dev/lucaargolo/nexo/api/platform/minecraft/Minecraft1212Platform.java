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
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1212Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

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

        @NotNull Minecraft1210Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBlock block();

        @NotNull Minecraft1205Platform.LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull LootsGameplay gameplay();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull LootsShearing shearing();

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

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1205Platform.ImagesMisc misc();

        @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1210Platform.ImagesPainting painting();

        @NotNull Minecraft1205Platform.ImagesParticle particle();

        @NotNull ImagesTrims trims();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsEquipment equipment();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Tags {

        @NotNull BlockTags block();

        @NotNull ItemTags item();

        @NotNull Minecraft1130Platform.FluidTags fluid();

        @NotNull EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft1210Platform.BiomeTags biome();

        @NotNull Minecraft1210Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1205Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> creakingHeart();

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

        @NotNull Feature.Identity<BlockBase> paleOakSign();

        @NotNull Feature.Identity<BlockBase> paleOakSlab();

        @NotNull Feature.Identity<BlockBase> paleOakStairs();

        @NotNull Feature.Identity<BlockBase> paleOakTrapdoor();

        @NotNull Feature.Identity<BlockBase> paleOakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> paleOakWallSign();

        @NotNull Feature.Identity<BlockBase> paleOakWood();

        @NotNull Feature.Identity<BlockBase> pottedPaleOakSapling();

        @NotNull Feature.Identity<BlockBase> strippedPaleOakLog();

        @NotNull Feature.Identity<BlockBase> strippedPaleOakWood();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1210Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackBundle();

        @NotNull Feature.Identity<ItemBase> blueBundle();

        @NotNull Feature.Identity<ItemBase> bordureIndentedBannerPattern();

        @NotNull Feature.Identity<ItemBase> brownBundle();

        @NotNull Feature.Identity<ItemBase> creakingHeart();

        @NotNull Feature.Identity<ItemBase> creakingSpawnEgg();

        @NotNull Feature.Identity<ItemBase> cyanBundle();

        @NotNull Feature.Identity<ItemBase> fieldMasonedBannerPattern();

        @NotNull Feature.Identity<ItemBase> grayBundle();

        @NotNull Feature.Identity<ItemBase> greenBundle();

        @NotNull Feature.Identity<ItemBase> lightBlueBundle();

        @NotNull Feature.Identity<ItemBase> lightGrayBundle();

        @NotNull Feature.Identity<ItemBase> limeBundle();

        @NotNull Feature.Identity<ItemBase> magentaBundle();

        @NotNull Feature.Identity<ItemBase> orangeBundle();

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

        @NotNull Feature.Identity<ItemBase> paleOakSign();

        @NotNull Feature.Identity<ItemBase> paleOakSlab();

        @NotNull Feature.Identity<ItemBase> paleOakStairs();

        @NotNull Feature.Identity<ItemBase> paleOakTrapdoor();

        @NotNull Feature.Identity<ItemBase> paleOakWood();

        @NotNull Feature.Identity<ItemBase> pinkBundle();

        @NotNull Feature.Identity<ItemBase> purpleBundle();

        @NotNull Feature.Identity<ItemBase> redBundle();

        @NotNull Feature.Identity<ItemBase> strippedPaleOakLog();

        @NotNull Feature.Identity<ItemBase> strippedPaleOakWood();

        @NotNull Feature.Identity<ItemBase> whiteBundle();

        @NotNull Feature.Identity<ItemBase> yellowBundle();

    }

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> acaciaBoat();

        @NotNull Feature.Identity<EntityBase> acaciaChestBoat();

        @NotNull Feature.Identity<EntityBase> allay();

        @NotNull Feature.Identity<EntityBase> areaEffectCloud();

        @NotNull Feature.Identity<EntityBase> armadillo();

        @NotNull Feature.Identity<EntityBase> armorStand();

        @NotNull Feature.Identity<EntityBase> arrow();

        @NotNull Feature.Identity<EntityBase> axolotl();

        @NotNull Feature.Identity<EntityBase> bambooChestRaft();

        @NotNull Feature.Identity<EntityBase> bambooRaft();

        @NotNull Feature.Identity<EntityBase> bat();

        @NotNull Feature.Identity<EntityBase> bee();

        @NotNull Feature.Identity<EntityBase> birchBoat();

        @NotNull Feature.Identity<EntityBase> birchChestBoat();

        @NotNull Feature.Identity<EntityBase> blaze();

        @NotNull Feature.Identity<EntityBase> blockDisplay();

        @NotNull Feature.Identity<EntityBase> bogged();

        @NotNull Feature.Identity<EntityBase> breeze();

        @NotNull Feature.Identity<EntityBase> breezeWindCharge();

        @NotNull Feature.Identity<EntityBase> camel();

        @NotNull Feature.Identity<EntityBase> cat();

        @NotNull Feature.Identity<EntityBase> caveSpider();

        @NotNull Feature.Identity<EntityBase> cherryBoat();

        @NotNull Feature.Identity<EntityBase> cherryChestBoat();

        @NotNull Feature.Identity<EntityBase> chestMinecart();

        @NotNull Feature.Identity<EntityBase> chicken();

        @NotNull Feature.Identity<EntityBase> cod();

        @NotNull Feature.Identity<EntityBase> commandBlockMinecart();

        @NotNull Feature.Identity<EntityBase> cow();

        @NotNull Feature.Identity<EntityBase> creaking();

        @NotNull Feature.Identity<EntityBase> creakingTransient();

        @NotNull Feature.Identity<EntityBase> creeper();

        @NotNull Feature.Identity<EntityBase> darkOakBoat();

        @NotNull Feature.Identity<EntityBase> darkOakChestBoat();

        @NotNull Feature.Identity<EntityBase> dolphin();

        @NotNull Feature.Identity<EntityBase> donkey();

        @NotNull Feature.Identity<EntityBase> dragonFireball();

        @NotNull Feature.Identity<EntityBase> drowned();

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

        @NotNull Feature.Identity<EntityBase> fishingBobber();

        @NotNull Feature.Identity<EntityBase> fox();

        @NotNull Feature.Identity<EntityBase> frog();

        @NotNull Feature.Identity<EntityBase> furnaceMinecart();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> glowItemFrame();

        @NotNull Feature.Identity<EntityBase> glowSquid();

        @NotNull Feature.Identity<EntityBase> goat();

        @NotNull Feature.Identity<EntityBase> guardian();

        @NotNull Feature.Identity<EntityBase> hoglin();

        @NotNull Feature.Identity<EntityBase> hopperMinecart();

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> husk();

        @NotNull Feature.Identity<EntityBase> illusioner();

        @NotNull Feature.Identity<EntityBase> interaction();

        @NotNull Feature.Identity<EntityBase> ironGolem();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> itemDisplay();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> jungleBoat();

        @NotNull Feature.Identity<EntityBase> jungleChestBoat();

        @NotNull Feature.Identity<EntityBase> leashKnot();

        @NotNull Feature.Identity<EntityBase> lightningBolt();

        @NotNull Feature.Identity<EntityBase> llama();

        @NotNull Feature.Identity<EntityBase> llamaSpit();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> mangroveBoat();

        @NotNull Feature.Identity<EntityBase> mangroveChestBoat();

        @NotNull Feature.Identity<EntityBase> marker();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> mule();

        @NotNull Feature.Identity<EntityBase> oakBoat();

        @NotNull Feature.Identity<EntityBase> oakChestBoat();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> ominousItemSpawner();

        @NotNull Feature.Identity<EntityBase> painting();

        @NotNull Feature.Identity<EntityBase> paleOakBoat();

        @NotNull Feature.Identity<EntityBase> paleOakChestBoat();

        @NotNull Feature.Identity<EntityBase> panda();

        @NotNull Feature.Identity<EntityBase> parrot();

        @NotNull Feature.Identity<EntityBase> phantom();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> piglin();

        @NotNull Feature.Identity<EntityBase> piglinBrute();

        @NotNull Feature.Identity<EntityBase> pillager();

        @NotNull Feature.Identity<EntityBase> player();

        @NotNull Feature.Identity<EntityBase> polarBear();

        @NotNull Feature.Identity<EntityBase> potion();

        @NotNull Feature.Identity<EntityBase> pufferfish();

        @NotNull Feature.Identity<EntityBase> rabbit();

        @NotNull Feature.Identity<EntityBase> ravager();

        @NotNull Feature.Identity<EntityBase> salmon();

        @NotNull Feature.Identity<EntityBase> sheep();

        @NotNull Feature.Identity<EntityBase> shulker();

        @NotNull Feature.Identity<EntityBase> shulkerBullet();

        @NotNull Feature.Identity<EntityBase> silverfish();

        @NotNull Feature.Identity<EntityBase> skeleton();

        @NotNull Feature.Identity<EntityBase> skeletonHorse();

        @NotNull Feature.Identity<EntityBase> slime();

        @NotNull Feature.Identity<EntityBase> smallFireball();

        @NotNull Feature.Identity<EntityBase> sniffer();

        @NotNull Feature.Identity<EntityBase> snowGolem();

        @NotNull Feature.Identity<EntityBase> snowball();

        @NotNull Feature.Identity<EntityBase> spawnerMinecart();

        @NotNull Feature.Identity<EntityBase> spectralArrow();

        @NotNull Feature.Identity<EntityBase> spider();

        @NotNull Feature.Identity<EntityBase> spruceBoat();

        @NotNull Feature.Identity<EntityBase> spruceChestBoat();

        @NotNull Feature.Identity<EntityBase> squid();

        @NotNull Feature.Identity<EntityBase> stray();

        @NotNull Feature.Identity<EntityBase> strider();

        @NotNull Feature.Identity<EntityBase> tadpole();

        @NotNull Feature.Identity<EntityBase> textDisplay();

        @NotNull Feature.Identity<EntityBase> tnt();

        @NotNull Feature.Identity<EntityBase> tntMinecart();

        @NotNull Feature.Identity<EntityBase> traderLlama();

        @NotNull Feature.Identity<EntityBase> trident();

        @NotNull Feature.Identity<EntityBase> tropicalFish();

        @NotNull Feature.Identity<EntityBase> turtle();

        @NotNull Feature.Identity<EntityBase> vex();

        @NotNull Feature.Identity<EntityBase> villager();

        @NotNull Feature.Identity<EntityBase> vindicator();

        @NotNull Feature.Identity<EntityBase> wanderingTrader();

        @NotNull Feature.Identity<EntityBase> warden();

        @NotNull Feature.Identity<EntityBase> windCharge();

        @NotNull Feature.Identity<EntityBase> witch();

        @NotNull Feature.Identity<EntityBase> wither();

        @NotNull Feature.Identity<EntityBase> witherSkeleton();

        @NotNull Feature.Identity<EntityBase> witherSkull();

        @NotNull Feature.Identity<EntityBase> wolf();

        @NotNull Feature.Identity<EntityBase> zoglin();

        @NotNull Feature.Identity<EntityBase> zombie();

        @NotNull Feature.Identity<EntityBase> zombieHorse();

        @NotNull Feature.Identity<EntityBase> zombieVillager();

        @NotNull Feature.Identity<EntityBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1210Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> creakingHeartBreak();

        @NotNull Feature.Identity<SoundBase> creakingHeartFall();

        @NotNull Feature.Identity<SoundBase> creakingHeartHit();

        @NotNull Feature.Identity<SoundBase> creakingHeartHurt();

        @NotNull Feature.Identity<SoundBase> creakingHeartIdle();

        @NotNull Feature.Identity<SoundBase> creakingHeartPlace();

        @NotNull Feature.Identity<SoundBase> creakingHeartSpawn();

        @NotNull Feature.Identity<SoundBase> creakingHeartStep();

        @NotNull Feature.Identity<SoundBase> paleHangingMossIdle();

        @NotNull Feature.Identity<SoundBase> spawnerBreak();

        @NotNull Feature.Identity<SoundBase> spawnerFall();

        @NotNull Feature.Identity<SoundBase> spawnerHit();

        @NotNull Feature.Identity<SoundBase> spawnerPlace();

        @NotNull Feature.Identity<SoundBase> spawnerStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity {

        @NotNull Feature.Identity<SoundBase> allayAmbientWithItem();

        @NotNull Feature.Identity<SoundBase> allayAmbientWithoutItem();

        @NotNull Feature.Identity<SoundBase> allayDeath();

        @NotNull Feature.Identity<SoundBase> allayHurt();

        @NotNull Feature.Identity<SoundBase> allayItemGiven();

        @NotNull Feature.Identity<SoundBase> allayItemTaken();

        @NotNull Feature.Identity<SoundBase> allayItemThrown();

        @NotNull Feature.Identity<SoundBase> armadilloAmbient();

        @NotNull Feature.Identity<SoundBase> armadilloBrush();

        @NotNull Feature.Identity<SoundBase> armadilloDeath();

        @NotNull Feature.Identity<SoundBase> armadilloEat();

        @NotNull Feature.Identity<SoundBase> armadilloHurt();

        @NotNull Feature.Identity<SoundBase> armadilloHurtReduced();

        @NotNull Feature.Identity<SoundBase> armadilloLand();

        @NotNull Feature.Identity<SoundBase> armadilloPeek();

        @NotNull Feature.Identity<SoundBase> armadilloRoll();

        @NotNull Feature.Identity<SoundBase> armadilloScuteDrop();

        @NotNull Feature.Identity<SoundBase> armadilloStep();

        @NotNull Feature.Identity<SoundBase> armadilloUnrollFinish();

        @NotNull Feature.Identity<SoundBase> armadilloUnrollStart();

        @NotNull Feature.Identity<SoundBase> armorStandBreak();

        @NotNull Feature.Identity<SoundBase> armorStandFall();

        @NotNull Feature.Identity<SoundBase> armorStandHit();

        @NotNull Feature.Identity<SoundBase> armorStandPlace();

        @NotNull Feature.Identity<SoundBase> arrowHit();

        @NotNull Feature.Identity<SoundBase> arrowHitPlayer();

        @NotNull Feature.Identity<SoundBase> arrowShoot();

        @NotNull Feature.Identity<SoundBase> axolotlAttack();

        @NotNull Feature.Identity<SoundBase> axolotlDeath();

        @NotNull Feature.Identity<SoundBase> axolotlHurt();

        @NotNull Feature.Identity<SoundBase> axolotlIdleAir();

        @NotNull Feature.Identity<SoundBase> axolotlIdleWater();

        @NotNull Feature.Identity<SoundBase> axolotlSplash();

        @NotNull Feature.Identity<SoundBase> axolotlSwim();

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

        @NotNull Feature.Identity<SoundBase> boggedAmbient();

        @NotNull Feature.Identity<SoundBase> boggedDeath();

        @NotNull Feature.Identity<SoundBase> boggedHurt();

        @NotNull Feature.Identity<SoundBase> boggedShear();

        @NotNull Feature.Identity<SoundBase> boggedStep();

        @NotNull Feature.Identity<SoundBase> breezeCharge();

        @NotNull Feature.Identity<SoundBase> breezeDeath();

        @NotNull Feature.Identity<SoundBase> breezeDeflect();

        @NotNull Feature.Identity<SoundBase> breezeHurt();

        @NotNull Feature.Identity<SoundBase> breezeIdleAir();

        @NotNull Feature.Identity<SoundBase> breezeIdleGround();

        @NotNull Feature.Identity<SoundBase> breezeInhale();

        @NotNull Feature.Identity<SoundBase> breezeJump();

        @NotNull Feature.Identity<SoundBase> breezeLand();

        @NotNull Feature.Identity<SoundBase> breezeShoot();

        @NotNull Feature.Identity<SoundBase> breezeSlide();

        @NotNull Feature.Identity<SoundBase> breezeWhirl();

        @NotNull Feature.Identity<SoundBase> breezeWindBurst();

        @NotNull Feature.Identity<SoundBase> camelAmbient();

        @NotNull Feature.Identity<SoundBase> camelDash();

        @NotNull Feature.Identity<SoundBase> camelDashReady();

        @NotNull Feature.Identity<SoundBase> camelDeath();

        @NotNull Feature.Identity<SoundBase> camelEat();

        @NotNull Feature.Identity<SoundBase> camelHurt();

        @NotNull Feature.Identity<SoundBase> camelSaddle();

        @NotNull Feature.Identity<SoundBase> camelSit();

        @NotNull Feature.Identity<SoundBase> camelStand();

        @NotNull Feature.Identity<SoundBase> camelStep();

        @NotNull Feature.Identity<SoundBase> camelStepSand();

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

        @NotNull Feature.Identity<SoundBase> creakingActivate();

        @NotNull Feature.Identity<SoundBase> creakingAmbient();

        @NotNull Feature.Identity<SoundBase> creakingAttack();

        @NotNull Feature.Identity<SoundBase> creakingDeactivate();

        @NotNull Feature.Identity<SoundBase> creakingDeath();

        @NotNull Feature.Identity<SoundBase> creakingFreeze();

        @NotNull Feature.Identity<SoundBase> creakingSpawn();

        @NotNull Feature.Identity<SoundBase> creakingStep();

        @NotNull Feature.Identity<SoundBase> creakingSway();

        @NotNull Feature.Identity<SoundBase> creakingUnfreeze();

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

        @NotNull Feature.Identity<SoundBase> donkeyEat();

        @NotNull Feature.Identity<SoundBase> donkeyHurt();

        @NotNull Feature.Identity<SoundBase> donkeyJump();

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

        @NotNull Feature.Identity<SoundBase> foxTeleport();

        @NotNull Feature.Identity<SoundBase> frogAmbient();

        @NotNull Feature.Identity<SoundBase> frogDeath();

        @NotNull Feature.Identity<SoundBase> frogEat();

        @NotNull Feature.Identity<SoundBase> frogHurt();

        @NotNull Feature.Identity<SoundBase> frogLaySpawn();

        @NotNull Feature.Identity<SoundBase> frogLongJump();

        @NotNull Feature.Identity<SoundBase> frogStep();

        @NotNull Feature.Identity<SoundBase> frogTongue();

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

        @NotNull Feature.Identity<SoundBase> glowItemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> glowItemFrameBreak();

        @NotNull Feature.Identity<SoundBase> glowItemFramePlace();

        @NotNull Feature.Identity<SoundBase> glowItemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> glowItemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> glowSquidAmbient();

        @NotNull Feature.Identity<SoundBase> glowSquidDeath();

        @NotNull Feature.Identity<SoundBase> glowSquidHurt();

        @NotNull Feature.Identity<SoundBase> glowSquidSquirt();

        @NotNull Feature.Identity<SoundBase> goatAmbient();

        @NotNull Feature.Identity<SoundBase> goatDeath();

        @NotNull Feature.Identity<SoundBase> goatEat();

        @NotNull Feature.Identity<SoundBase> goatHornBreak();

        @NotNull Feature.Identity<SoundBase> goatHurt();

        @NotNull Feature.Identity<SoundBase> goatLongJump();

        @NotNull Feature.Identity<SoundBase> goatMilk();

        @NotNull Feature.Identity<SoundBase> goatPrepareRam();

        @NotNull Feature.Identity<SoundBase> goatRamImpact();

        @NotNull Feature.Identity<SoundBase> goatScreamingAmbient();

        @NotNull Feature.Identity<SoundBase> goatScreamingDeath();

        @NotNull Feature.Identity<SoundBase> goatScreamingEat();

        @NotNull Feature.Identity<SoundBase> goatScreamingHurt();

        @NotNull Feature.Identity<SoundBase> goatScreamingLongJump();

        @NotNull Feature.Identity<SoundBase> goatScreamingMilk();

        @NotNull Feature.Identity<SoundBase> goatScreamingPrepareRam();

        @NotNull Feature.Identity<SoundBase> goatScreamingRamImpact();

        @NotNull Feature.Identity<SoundBase> goatStep();

        @NotNull Feature.Identity<SoundBase> guardianAmbient();

        @NotNull Feature.Identity<SoundBase> guardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> guardianAttack();

        @NotNull Feature.Identity<SoundBase> guardianDeath();

        @NotNull Feature.Identity<SoundBase> guardianDeathLand();

        @NotNull Feature.Identity<SoundBase> guardianFlop();

        @NotNull Feature.Identity<SoundBase> guardianHurt();

        @NotNull Feature.Identity<SoundBase> guardianHurtLand();

        @NotNull Feature.Identity<SoundBase> hoglinAmbient();

        @NotNull Feature.Identity<SoundBase> hoglinAngry();

        @NotNull Feature.Identity<SoundBase> hoglinAttack();

        @NotNull Feature.Identity<SoundBase> hoglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> hoglinDeath();

        @NotNull Feature.Identity<SoundBase> hoglinHurt();

        @NotNull Feature.Identity<SoundBase> hoglinRetreat();

        @NotNull Feature.Identity<SoundBase> hoglinStep();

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

        @NotNull Feature.Identity<SoundBase> minecartInsideUnderwater();

        @NotNull Feature.Identity<SoundBase> minecartRiding();

        @NotNull Feature.Identity<SoundBase> mooshroomConvert();

        @NotNull Feature.Identity<SoundBase> mooshroomEat();

        @NotNull Feature.Identity<SoundBase> mooshroomMilk();

        @NotNull Feature.Identity<SoundBase> mooshroomShear();

        @NotNull Feature.Identity<SoundBase> mooshroomSuspiciousMilk();

        @NotNull Feature.Identity<SoundBase> muleAmbient();

        @NotNull Feature.Identity<SoundBase> muleAngry();

        @NotNull Feature.Identity<SoundBase> muleChest();

        @NotNull Feature.Identity<SoundBase> muleDeath();

        @NotNull Feature.Identity<SoundBase> muleEat();

        @NotNull Feature.Identity<SoundBase> muleHurt();

        @NotNull Feature.Identity<SoundBase> muleJump();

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

        @NotNull Feature.Identity<SoundBase> parrotImitateBogged();

        @NotNull Feature.Identity<SoundBase> parrotImitateBreeze();

        @NotNull Feature.Identity<SoundBase> parrotImitateCreaking();

        @NotNull Feature.Identity<SoundBase> parrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> parrotImitateDrowned();

        @NotNull Feature.Identity<SoundBase> parrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> parrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> parrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> parrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> parrotImitateGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateHoglin();

        @NotNull Feature.Identity<SoundBase> parrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube();

        @NotNull Feature.Identity<SoundBase> parrotImitatePhantom();

        @NotNull Feature.Identity<SoundBase> parrotImitatePiglin();

        @NotNull Feature.Identity<SoundBase> parrotImitatePiglinBrute();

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

        @NotNull Feature.Identity<SoundBase> parrotImitateWarden();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitch();

        @NotNull Feature.Identity<SoundBase> parrotImitateWither();

        @NotNull Feature.Identity<SoundBase> parrotImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> parrotImitateZoglin();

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

        @NotNull Feature.Identity<SoundBase> piglinAdmiringItem();

        @NotNull Feature.Identity<SoundBase> piglinAmbient();

        @NotNull Feature.Identity<SoundBase> piglinAngry();

        @NotNull Feature.Identity<SoundBase> piglinCelebrate();

        @NotNull Feature.Identity<SoundBase> piglinConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> piglinDeath();

        @NotNull Feature.Identity<SoundBase> piglinHurt();

        @NotNull Feature.Identity<SoundBase> piglinJealous();

        @NotNull Feature.Identity<SoundBase> piglinRetreat();

        @NotNull Feature.Identity<SoundBase> piglinStep();

        @NotNull Feature.Identity<SoundBase> piglinBruteAmbient();

        @NotNull Feature.Identity<SoundBase> piglinBruteAngry();

        @NotNull Feature.Identity<SoundBase> piglinBruteConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> piglinBruteDeath();

        @NotNull Feature.Identity<SoundBase> piglinBruteHurt();

        @NotNull Feature.Identity<SoundBase> piglinBruteStep();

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

        @NotNull Feature.Identity<SoundBase> playerHurtFreeze();

        @NotNull Feature.Identity<SoundBase> playerHurtOnFire();

        @NotNull Feature.Identity<SoundBase> playerHurtSweetBerryBush();

        @NotNull Feature.Identity<SoundBase> playerLevelup();

        @NotNull Feature.Identity<SoundBase> playerSmallFall();

        @NotNull Feature.Identity<SoundBase> playerSplash();

        @NotNull Feature.Identity<SoundBase> playerSplashHighSpeed();

        @NotNull Feature.Identity<SoundBase> playerSwim();

        @NotNull Feature.Identity<SoundBase> playerTeleport();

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

        @NotNull Feature.Identity<SoundBase> skeletonConvertedToStray();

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

        @NotNull Feature.Identity<SoundBase> snifferDeath();

        @NotNull Feature.Identity<SoundBase> snifferDigging();

        @NotNull Feature.Identity<SoundBase> snifferDiggingStop();

        @NotNull Feature.Identity<SoundBase> snifferDropSeed();

        @NotNull Feature.Identity<SoundBase> snifferEat();

        @NotNull Feature.Identity<SoundBase> snifferHappy();

        @NotNull Feature.Identity<SoundBase> snifferHurt();

        @NotNull Feature.Identity<SoundBase> snifferIdle();

        @NotNull Feature.Identity<SoundBase> snifferScenting();

        @NotNull Feature.Identity<SoundBase> snifferSearching();

        @NotNull Feature.Identity<SoundBase> snifferSniffing();

        @NotNull Feature.Identity<SoundBase> snifferStep();

        @NotNull Feature.Identity<SoundBase> snowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> snowGolemDeath();

        @NotNull Feature.Identity<SoundBase> snowGolemHurt();

        @NotNull Feature.Identity<SoundBase> snowGolemShear();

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

        @NotNull Feature.Identity<SoundBase> striderAmbient();

        @NotNull Feature.Identity<SoundBase> striderDeath();

        @NotNull Feature.Identity<SoundBase> striderEat();

        @NotNull Feature.Identity<SoundBase> striderHappy();

        @NotNull Feature.Identity<SoundBase> striderHurt();

        @NotNull Feature.Identity<SoundBase> striderRetreat();

        @NotNull Feature.Identity<SoundBase> striderSaddle();

        @NotNull Feature.Identity<SoundBase> striderStep();

        @NotNull Feature.Identity<SoundBase> striderStepLava();

        @NotNull Feature.Identity<SoundBase> tadpoleDeath();

        @NotNull Feature.Identity<SoundBase> tadpoleFlop();

        @NotNull Feature.Identity<SoundBase> tadpoleGrowUp();

        @NotNull Feature.Identity<SoundBase> tadpoleHurt();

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

        @NotNull Feature.Identity<SoundBase> wardenAgitated();

        @NotNull Feature.Identity<SoundBase> wardenAmbient();

        @NotNull Feature.Identity<SoundBase> wardenAngry();

        @NotNull Feature.Identity<SoundBase> wardenAttackImpact();

        @NotNull Feature.Identity<SoundBase> wardenDeath();

        @NotNull Feature.Identity<SoundBase> wardenDig();

        @NotNull Feature.Identity<SoundBase> wardenEmerge();

        @NotNull Feature.Identity<SoundBase> wardenHeartbeat();

        @NotNull Feature.Identity<SoundBase> wardenHurt();

        @NotNull Feature.Identity<SoundBase> wardenListening();

        @NotNull Feature.Identity<SoundBase> wardenListeningAngry();

        @NotNull Feature.Identity<SoundBase> wardenNearbyClose();

        @NotNull Feature.Identity<SoundBase> wardenNearbyCloser();

        @NotNull Feature.Identity<SoundBase> wardenNearbyClosest();

        @NotNull Feature.Identity<SoundBase> wardenRoar();

        @NotNull Feature.Identity<SoundBase> wardenSniff();

        @NotNull Feature.Identity<SoundBase> wardenSonicBoom();

        @NotNull Feature.Identity<SoundBase> wardenSonicCharge();

        @NotNull Feature.Identity<SoundBase> wardenStep();

        @NotNull Feature.Identity<SoundBase> wardenTendrilClicks();

        @NotNull Feature.Identity<SoundBase> windChargeThrow();

        @NotNull Feature.Identity<SoundBase> windChargeWindBurst();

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

        @NotNull Feature.Identity<SoundBase> zoglinAmbient();

        @NotNull Feature.Identity<SoundBase> zoglinAngry();

        @NotNull Feature.Identity<SoundBase> zoglinAttack();

        @NotNull Feature.Identity<SoundBase> zoglinDeath();

        @NotNull Feature.Identity<SoundBase> zoglinHurt();

        @NotNull Feature.Identity<SoundBase> zoglinStep();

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

        @NotNull Feature.Identity<SoundBase> zombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> zombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> zombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> zombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> zombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerStep();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinHurt();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipChain();

        @NotNull Feature.Identity<SoundBase> armorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> armorEquipElytra();

        @NotNull Feature.Identity<SoundBase> armorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> armorEquipGold();

        @NotNull Feature.Identity<SoundBase> armorEquipIron();

        @NotNull Feature.Identity<SoundBase> armorEquipLeather();

        @NotNull Feature.Identity<SoundBase> armorEquipNetherite();

        @NotNull Feature.Identity<SoundBase> armorEquipTurtle();

        @NotNull Feature.Identity<SoundBase> armorEquipWolf();

        @NotNull Feature.Identity<SoundBase> armorUnequipWolf();

        @NotNull Feature.Identity<SoundBase> axeScrape();

        @NotNull Feature.Identity<SoundBase> axeStrip();

        @NotNull Feature.Identity<SoundBase> axeWaxOff();

        @NotNull Feature.Identity<SoundBase> boneMealUse();

        @NotNull Feature.Identity<SoundBase> bookPageTurn();

        @NotNull Feature.Identity<SoundBase> bookPut();

        @NotNull Feature.Identity<SoundBase> bottleEmpty();

        @NotNull Feature.Identity<SoundBase> bottleFill();

        @NotNull Feature.Identity<SoundBase> bottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> brushBrushingGeneric();

        @NotNull Feature.Identity<SoundBase> brushBrushingGravel();

        @NotNull Feature.Identity<SoundBase> brushBrushingGravelComplete();

        @NotNull Feature.Identity<SoundBase> brushBrushingSand();

        @NotNull Feature.Identity<SoundBase> brushBrushingSandComplete();

        @NotNull Feature.Identity<SoundBase> bucketEmpty();

        @NotNull Feature.Identity<SoundBase> bucketEmptyAxolotl();

        @NotNull Feature.Identity<SoundBase> bucketEmptyFish();

        @NotNull Feature.Identity<SoundBase> bucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> bucketEmptyPowderSnow();

        @NotNull Feature.Identity<SoundBase> bucketEmptyTadpole();

        @NotNull Feature.Identity<SoundBase> bucketFill();

        @NotNull Feature.Identity<SoundBase> bucketFillAxolotl();

        @NotNull Feature.Identity<SoundBase> bucketFillFish();

        @NotNull Feature.Identity<SoundBase> bucketFillLava();

        @NotNull Feature.Identity<SoundBase> bucketFillPowderSnow();

        @NotNull Feature.Identity<SoundBase> bucketFillTadpole();

        @NotNull Feature.Identity<SoundBase> bundleDropContents();

        @NotNull Feature.Identity<SoundBase> bundleInsert();

        @NotNull Feature.Identity<SoundBase> bundleInsertFail();

        @NotNull Feature.Identity<SoundBase> bundleRemoveOne();

        @NotNull Feature.Identity<SoundBase> chorusFruitTeleport();

        @NotNull Feature.Identity<SoundBase> cropPlant();

        @NotNull Feature.Identity<SoundBase> crossbowHit();

        @NotNull Feature.Identity<SoundBase> crossbowLoadingEnd();

        @NotNull Feature.Identity<SoundBase> crossbowLoadingMiddle();

        @NotNull Feature.Identity<SoundBase> crossbowLoadingStart();

        @NotNull Feature.Identity<SoundBase> crossbowQuickCharge1();

        @NotNull Feature.Identity<SoundBase> crossbowQuickCharge2();

        @NotNull Feature.Identity<SoundBase> crossbowQuickCharge3();

        @NotNull Feature.Identity<SoundBase> crossbowShoot();

        @NotNull Feature.Identity<SoundBase> dyeUse();

        @NotNull Feature.Identity<SoundBase> elytraFlying();

        @NotNull Feature.Identity<SoundBase> firechargeUse();

        @NotNull Feature.Identity<SoundBase> flintandsteelUse();

        @NotNull Feature.Identity<SoundBase> glowInkSacUse();

        @NotNull Feature.Identity<SoundBase> goatHornSound0();

        @NotNull Feature.Identity<SoundBase> goatHornSound1();

        @NotNull Feature.Identity<SoundBase> goatHornSound2();

        @NotNull Feature.Identity<SoundBase> goatHornSound3();

        @NotNull Feature.Identity<SoundBase> goatHornSound4();

        @NotNull Feature.Identity<SoundBase> goatHornSound5();

        @NotNull Feature.Identity<SoundBase> goatHornSound6();

        @NotNull Feature.Identity<SoundBase> goatHornSound7();

        @NotNull Feature.Identity<SoundBase> hoeTill();

        @NotNull Feature.Identity<SoundBase> honeyBottleDrink();

        @NotNull Feature.Identity<SoundBase> honeycombWaxOn();

        @NotNull Feature.Identity<SoundBase> inkSacUse();

        @NotNull Feature.Identity<SoundBase> lodestoneCompassLock();

        @NotNull Feature.Identity<SoundBase> maceSmashAir();

        @NotNull Feature.Identity<SoundBase> maceSmashGround();

        @NotNull Feature.Identity<SoundBase> maceSmashGroundHeavy();

        @NotNull Feature.Identity<SoundBase> netherWartPlant();

        @NotNull Feature.Identity<SoundBase> ominousBottleDispose();

        @NotNull Feature.Identity<SoundBase> shieldBlock();

        @NotNull Feature.Identity<SoundBase> shieldBreak();

        @NotNull Feature.Identity<SoundBase> shovelFlatten();

        @NotNull Feature.Identity<SoundBase> spyglassStopUsing();

        @NotNull Feature.Identity<SoundBase> spyglassUse();

        @NotNull Feature.Identity<SoundBase> totemUse();

        @NotNull Feature.Identity<SoundBase> tridentHit();

        @NotNull Feature.Identity<SoundBase> tridentHitGround();

        @NotNull Feature.Identity<SoundBase> tridentReturn();

        @NotNull Feature.Identity<SoundBase> tridentRiptide1();

        @NotNull Feature.Identity<SoundBase> tridentRiptide2();

        @NotNull Feature.Identity<SoundBase> tridentRiptide3();

        @NotNull Feature.Identity<SoundBase> tridentThrow();

        @NotNull Feature.Identity<SoundBase> tridentThunder();

        @NotNull Feature.Identity<SoundBase> wolfArmorBreak();

        @NotNull Feature.Identity<SoundBase> wolfArmorCrack();

        @NotNull Feature.Identity<SoundBase> wolfArmorDamage();

        @NotNull Feature.Identity<SoundBase> wolfArmorRepair();

    }

    @ApiStatus.NonExtendable
    interface SoundsUi extends Minecraft1140Platform.SoundsUi {

        @NotNull Feature.Identity<SoundBase> hudBubblePop();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1205Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> blockCrumble();

        @NotNull Feature.Identity<ParticleBase> trail();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1205Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> creakingHeart();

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

        @NotNull Feature.Identity<LootBase> paleOakSign();

        @NotNull Feature.Identity<LootBase> paleOakSlab();

        @NotNull Feature.Identity<LootBase> paleOakStairs();

        @NotNull Feature.Identity<LootBase> paleOakTrapdoor();

        @NotNull Feature.Identity<LootBase> paleOakWood();

        @NotNull Feature.Identity<LootBase> pottedPaleOakSapling();

        @NotNull Feature.Identity<LootBase> strippedPaleOakLog();

        @NotNull Feature.Identity<LootBase> strippedPaleOakWood();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1205Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> creaking();

        @NotNull Feature.Identity<LootBase> creakingTransient();

    }

    @ApiStatus.NonExtendable
    interface LootsGameplay extends Minecraft1205Platform.LootsGameplay {

        @NotNull Feature.Identity<LootBase> armadilloShed();

        @NotNull Feature.Identity<LootBase> chickenLay();

        @NotNull Feature.Identity<LootBase> heroOfTheVillageBabyGift();

        @NotNull Feature.Identity<LootBase> heroOfTheVillageUnemployedGift();

    }

    @ApiStatus.NonExtendable
    interface LootsShearing extends Minecraft1205Platform.LootsShearing {

        @NotNull Feature.Identity<LootBase> mooshroom();

        @NotNull Feature.Identity<LootBase> mooshroomBrown();

        @NotNull Feature.Identity<LootBase> mooshroomRed();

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

        @NotNull Feature.Identity<LootBase> snowGolem();

    }

    @ApiStatus.NonExtendable
    interface Decorations {

        @NotNull Feature.Identity<DecorationBase> acacia();

        @NotNull Feature.Identity<DecorationBase> acaciaChecked();

        @NotNull Feature.Identity<DecorationBase> amethystGeode();

        @NotNull Feature.Identity<DecorationBase> bamboo();

        @NotNull Feature.Identity<DecorationBase> bambooLight();

        @NotNull Feature.Identity<DecorationBase> bambooVegetation();

        @NotNull Feature.Identity<DecorationBase> basaltBlobs();

        @NotNull Feature.Identity<DecorationBase> basaltPillar();

        @NotNull Feature.Identity<DecorationBase> birchBees0002();

        @NotNull Feature.Identity<DecorationBase> birchBees002();

        @NotNull Feature.Identity<DecorationBase> birchChecked();

        @NotNull Feature.Identity<DecorationBase> birchTall();

        @NotNull Feature.Identity<DecorationBase> blackstoneBlobs();

        @NotNull Feature.Identity<DecorationBase> blueIce();

        @NotNull Feature.Identity<DecorationBase> brownMushroomNether();

        @NotNull Feature.Identity<DecorationBase> brownMushroomNormal();

        @NotNull Feature.Identity<DecorationBase> brownMushroomOldGrowth();

        @NotNull Feature.Identity<DecorationBase> brownMushroomSwamp();

        @NotNull Feature.Identity<DecorationBase> brownMushroomTaiga();

        @NotNull Feature.Identity<DecorationBase> caveVines();

        @NotNull Feature.Identity<DecorationBase> cherryBees005();

        @NotNull Feature.Identity<DecorationBase> cherryChecked();

        @NotNull Feature.Identity<DecorationBase> chorusPlant();

        @NotNull Feature.Identity<DecorationBase> classicVinesCaveFeature();

        @NotNull Feature.Identity<DecorationBase> crimsonForestVegetation();

        @NotNull Feature.Identity<DecorationBase> crimsonFungi();

        @NotNull Feature.Identity<DecorationBase> darkForestVegetation();

        @NotNull Feature.Identity<DecorationBase> darkOakChecked();

        @NotNull Feature.Identity<DecorationBase> delta();

        @NotNull Feature.Identity<DecorationBase> desertWell();

        @NotNull Feature.Identity<DecorationBase> diskClay();

        @NotNull Feature.Identity<DecorationBase> diskGrass();

        @NotNull Feature.Identity<DecorationBase> diskGravel();

        @NotNull Feature.Identity<DecorationBase> diskSand();

        @NotNull Feature.Identity<DecorationBase> dripstoneCluster();

        @NotNull Feature.Identity<DecorationBase> endGatewayReturn();

        @NotNull Feature.Identity<DecorationBase> endIslandDecorated();

        @NotNull Feature.Identity<DecorationBase> endPlatform();

        @NotNull Feature.Identity<DecorationBase> endSpike();

        @NotNull Feature.Identity<DecorationBase> fancyOakBees();

        @NotNull Feature.Identity<DecorationBase> fancyOakBees0002();

        @NotNull Feature.Identity<DecorationBase> fancyOakBees002();

        @NotNull Feature.Identity<DecorationBase> fancyOakChecked();

        @NotNull Feature.Identity<DecorationBase> flowerCherry();

        @NotNull Feature.Identity<DecorationBase> flowerDefault();

        @NotNull Feature.Identity<DecorationBase> flowerFlowerForest();

        @NotNull Feature.Identity<DecorationBase> flowerForestFlowers();

        @NotNull Feature.Identity<DecorationBase> flowerMeadow();

        @NotNull Feature.Identity<DecorationBase> flowerPlain();

        @NotNull Feature.Identity<DecorationBase> flowerPlains();

        @NotNull Feature.Identity<DecorationBase> flowerSwamp();

        @NotNull Feature.Identity<DecorationBase> flowerWarm();

        @NotNull Feature.Identity<DecorationBase> forestFlowers();

        @NotNull Feature.Identity<DecorationBase> forestRock();

        @NotNull Feature.Identity<DecorationBase> fossilLower();

        @NotNull Feature.Identity<DecorationBase> fossilUpper();

        @NotNull Feature.Identity<DecorationBase> freezeTopLayer();

        @NotNull Feature.Identity<DecorationBase> glowLichen();

        @NotNull Feature.Identity<DecorationBase> glowstone();

        @NotNull Feature.Identity<DecorationBase> glowstoneExtra();

        @NotNull Feature.Identity<DecorationBase> grassBonemeal();

        @NotNull Feature.Identity<DecorationBase> icePatch();

        @NotNull Feature.Identity<DecorationBase> iceSpike();

        @NotNull Feature.Identity<DecorationBase> icebergBlue();

        @NotNull Feature.Identity<DecorationBase> icebergPacked();

        @NotNull Feature.Identity<DecorationBase> jungleBush();

        @NotNull Feature.Identity<DecorationBase> jungleTree();

        @NotNull Feature.Identity<DecorationBase> kelpCold();

        @NotNull Feature.Identity<DecorationBase> kelpWarm();

        @NotNull Feature.Identity<DecorationBase> lakeLavaSurface();

        @NotNull Feature.Identity<DecorationBase> lakeLavaUnderground();

        @NotNull Feature.Identity<DecorationBase> largeBasaltColumns();

        @NotNull Feature.Identity<DecorationBase> largeDripstone();

        @NotNull Feature.Identity<DecorationBase> lushCavesCeilingVegetation();

        @NotNull Feature.Identity<DecorationBase> lushCavesClay();

        @NotNull Feature.Identity<DecorationBase> lushCavesVegetation();

        @NotNull Feature.Identity<DecorationBase> mangroveChecked();

        @NotNull Feature.Identity<DecorationBase> megaJungleTreeChecked();

        @NotNull Feature.Identity<DecorationBase> megaPineChecked();

        @NotNull Feature.Identity<DecorationBase> megaSpruceChecked();

        @NotNull Feature.Identity<DecorationBase> monsterRoom();

        @NotNull Feature.Identity<DecorationBase> monsterRoomDeep();

        @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation();

        @NotNull Feature.Identity<DecorationBase> netherSprouts();

        @NotNull Feature.Identity<DecorationBase> oak();

        @NotNull Feature.Identity<DecorationBase> oakBees0002();

        @NotNull Feature.Identity<DecorationBase> oakBees002();

        @NotNull Feature.Identity<DecorationBase> oakChecked();

        @NotNull Feature.Identity<DecorationBase> oreAncientDebrisLarge();

        @NotNull Feature.Identity<DecorationBase> oreAndesiteLower();

        @NotNull Feature.Identity<DecorationBase> oreAndesiteUpper();

        @NotNull Feature.Identity<DecorationBase> oreBlackstone();

        @NotNull Feature.Identity<DecorationBase> oreClay();

        @NotNull Feature.Identity<DecorationBase> oreCoalLower();

        @NotNull Feature.Identity<DecorationBase> oreCoalUpper();

        @NotNull Feature.Identity<DecorationBase> oreCopper();

        @NotNull Feature.Identity<DecorationBase> oreCopperLarge();

        @NotNull Feature.Identity<DecorationBase> oreDebrisSmall();

        @NotNull Feature.Identity<DecorationBase> oreDiamond();

        @NotNull Feature.Identity<DecorationBase> oreDiamondBuried();

        @NotNull Feature.Identity<DecorationBase> oreDiamondLarge();

        @NotNull Feature.Identity<DecorationBase> oreDiamondMedium();

        @NotNull Feature.Identity<DecorationBase> oreDioriteLower();

        @NotNull Feature.Identity<DecorationBase> oreDioriteUpper();

        @NotNull Feature.Identity<DecorationBase> oreDirt();

        @NotNull Feature.Identity<DecorationBase> oreEmerald();

        @NotNull Feature.Identity<DecorationBase> oreGold();

        @NotNull Feature.Identity<DecorationBase> oreGoldDeltas();

        @NotNull Feature.Identity<DecorationBase> oreGoldExtra();

        @NotNull Feature.Identity<DecorationBase> oreGoldLower();

        @NotNull Feature.Identity<DecorationBase> oreGoldNether();

        @NotNull Feature.Identity<DecorationBase> oreGraniteLower();

        @NotNull Feature.Identity<DecorationBase> oreGraniteUpper();

        @NotNull Feature.Identity<DecorationBase> oreGravel();

        @NotNull Feature.Identity<DecorationBase> oreGravelNether();

        @NotNull Feature.Identity<DecorationBase> oreInfested();

        @NotNull Feature.Identity<DecorationBase> oreIronMiddle();

        @NotNull Feature.Identity<DecorationBase> oreIronSmall();

        @NotNull Feature.Identity<DecorationBase> oreIronUpper();

        @NotNull Feature.Identity<DecorationBase> oreLapis();

        @NotNull Feature.Identity<DecorationBase> oreLapisBuried();

        @NotNull Feature.Identity<DecorationBase> oreMagma();

        @NotNull Feature.Identity<DecorationBase> oreQuartzDeltas();

        @NotNull Feature.Identity<DecorationBase> oreQuartzNether();

        @NotNull Feature.Identity<DecorationBase> oreRedstone();

        @NotNull Feature.Identity<DecorationBase> oreRedstoneLower();

        @NotNull Feature.Identity<DecorationBase> oreSoulSand();

        @NotNull Feature.Identity<DecorationBase> oreTuff();

        @NotNull Feature.Identity<DecorationBase> paleGardenVegetation();

        @NotNull Feature.Identity<DecorationBase> paleOakChecked();

        @NotNull Feature.Identity<DecorationBase> paleOakCreakingChecked();

        @NotNull Feature.Identity<DecorationBase> patchBerryBush();

        @NotNull Feature.Identity<DecorationBase> patchBerryCommon();

        @NotNull Feature.Identity<DecorationBase> patchBerryRare();

        @NotNull Feature.Identity<DecorationBase> patchCactus();

        @NotNull Feature.Identity<DecorationBase> patchCactusDecorated();

        @NotNull Feature.Identity<DecorationBase> patchCactusDesert();

        @NotNull Feature.Identity<DecorationBase> patchCrimsonRoots();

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

        @NotNull Feature.Identity<DecorationBase> patchMelonSparse();

        @NotNull Feature.Identity<DecorationBase> patchPumpkin();

        @NotNull Feature.Identity<DecorationBase> patchSoulFire();

        @NotNull Feature.Identity<DecorationBase> patchSugarCane();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneBadlands();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneDesert();

        @NotNull Feature.Identity<DecorationBase> patchSugarCaneSwamp();

        @NotNull Feature.Identity<DecorationBase> patchSunflower();

        @NotNull Feature.Identity<DecorationBase> patchTaigaGrass();

        @NotNull Feature.Identity<DecorationBase> patchTallGrass();

        @NotNull Feature.Identity<DecorationBase> patchTallGrass2();

        @NotNull Feature.Identity<DecorationBase> patchWaterlily();

        @NotNull Feature.Identity<DecorationBase> pileHay();

        @NotNull Feature.Identity<DecorationBase> pileIce();

        @NotNull Feature.Identity<DecorationBase> pileMelon();

        @NotNull Feature.Identity<DecorationBase> pilePumpkin();

        @NotNull Feature.Identity<DecorationBase> pileSnow();

        @NotNull Feature.Identity<DecorationBase> pine();

        @NotNull Feature.Identity<DecorationBase> pineChecked();

        @NotNull Feature.Identity<DecorationBase> pineOnSnow();

        @NotNull Feature.Identity<DecorationBase> pointedDripstone();

        @NotNull Feature.Identity<DecorationBase> redMushroomNether();

        @NotNull Feature.Identity<DecorationBase> redMushroomNormal();

        @NotNull Feature.Identity<DecorationBase> redMushroomOldGrowth();

        @NotNull Feature.Identity<DecorationBase> redMushroomSwamp();

        @NotNull Feature.Identity<DecorationBase> redMushroomTaiga();

        @NotNull Feature.Identity<DecorationBase> rootedAzaleaTree();

        @NotNull Feature.Identity<DecorationBase> sculkPatchAncientCity();

        @NotNull Feature.Identity<DecorationBase> sculkPatchDeepDark();

        @NotNull Feature.Identity<DecorationBase> sculkVein();

        @NotNull Feature.Identity<DecorationBase> seaPickle();

        @NotNull Feature.Identity<DecorationBase> seagrassCold();

        @NotNull Feature.Identity<DecorationBase> seagrassDeep();

        @NotNull Feature.Identity<DecorationBase> seagrassDeepCold();

        @NotNull Feature.Identity<DecorationBase> seagrassDeepWarm();

        @NotNull Feature.Identity<DecorationBase> seagrassNormal();

        @NotNull Feature.Identity<DecorationBase> seagrassRiver();

        @NotNull Feature.Identity<DecorationBase> seagrassSwamp();

        @NotNull Feature.Identity<DecorationBase> seagrassWarm();

        @NotNull Feature.Identity<DecorationBase> smallBasaltColumns();

        @NotNull Feature.Identity<DecorationBase> sporeBlossom();

        @NotNull Feature.Identity<DecorationBase> springClosed();

        @NotNull Feature.Identity<DecorationBase> springClosedDouble();

        @NotNull Feature.Identity<DecorationBase> springDelta();

        @NotNull Feature.Identity<DecorationBase> springLava();

        @NotNull Feature.Identity<DecorationBase> springLavaFrozen();

        @NotNull Feature.Identity<DecorationBase> springOpen();

        @NotNull Feature.Identity<DecorationBase> springWater();

        @NotNull Feature.Identity<DecorationBase> spruce();

        @NotNull Feature.Identity<DecorationBase> spruceChecked();

        @NotNull Feature.Identity<DecorationBase> spruceOnSnow();

        @NotNull Feature.Identity<DecorationBase> superBirchBees();

        @NotNull Feature.Identity<DecorationBase> superBirchBees0002();

        @NotNull Feature.Identity<DecorationBase> tallMangroveChecked();

        @NotNull Feature.Identity<DecorationBase> treesBadlands();

        @NotNull Feature.Identity<DecorationBase> treesBirch();

        @NotNull Feature.Identity<DecorationBase> treesBirchAndOak();

        @NotNull Feature.Identity<DecorationBase> treesCherry();

        @NotNull Feature.Identity<DecorationBase> treesFlowerForest();

        @NotNull Feature.Identity<DecorationBase> treesGrove();

        @NotNull Feature.Identity<DecorationBase> treesJungle();

        @NotNull Feature.Identity<DecorationBase> treesMangrove();

        @NotNull Feature.Identity<DecorationBase> treesMeadow();

        @NotNull Feature.Identity<DecorationBase> treesOldGrowthPineTaiga();

        @NotNull Feature.Identity<DecorationBase> treesOldGrowthSpruceTaiga();

        @NotNull Feature.Identity<DecorationBase> treesPlains();

        @NotNull Feature.Identity<DecorationBase> treesSavanna();

        @NotNull Feature.Identity<DecorationBase> treesSnowy();

        @NotNull Feature.Identity<DecorationBase> treesSparseJungle();

        @NotNull Feature.Identity<DecorationBase> treesSwamp();

        @NotNull Feature.Identity<DecorationBase> treesTaiga();

        @NotNull Feature.Identity<DecorationBase> treesWater();

        @NotNull Feature.Identity<DecorationBase> treesWindsweptForest();

        @NotNull Feature.Identity<DecorationBase> treesWindsweptHills();

        @NotNull Feature.Identity<DecorationBase> treesWindsweptSavanna();

        @NotNull Feature.Identity<DecorationBase> twistingVines();

        @NotNull Feature.Identity<DecorationBase> underwaterMagma();

        @NotNull Feature.Identity<DecorationBase> vines();

        @NotNull Feature.Identity<DecorationBase> voidStartPlatform();

        @NotNull Feature.Identity<DecorationBase> warmOceanVegetation();

        @NotNull Feature.Identity<DecorationBase> warpedForestVegetation();

        @NotNull Feature.Identity<DecorationBase> warpedFungi();

        @NotNull Feature.Identity<DecorationBase> weepingVines();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1205Platform.Commands {

        @NotNull Feature.Identity<CommandBase> rotate();

    }

    @ApiStatus.NonExtendable
    interface Data {

        @NotNull Feature.Identity<DataBase<?>> attributeModifiers();

        @NotNull Feature.Identity<DataBase<?>> bannerPatterns();

        @NotNull Feature.Identity<DataBase<?>> baseColor();

        @NotNull Feature.Identity<DataBase<?>> bees();

        @NotNull Feature.Identity<DataBase<?>> blockEntityData();

        @NotNull Feature.Identity<DataBase<?>> blockState();

        @NotNull Feature.Identity<DataBase<?>> bucketEntityData();

        @NotNull Feature.Identity<DataBase<?>> bundleContents();

        @NotNull Feature.Identity<DataBase<?>> canBreak();

        @NotNull Feature.Identity<DataBase<?>> canPlaceOn();

        @NotNull Feature.Identity<DataBase<?>> chargedProjectiles();

        @NotNull Feature.Identity<DataBase<?>> consumable();

        @NotNull Feature.Identity<DataBase<?>> container();

        @NotNull Feature.Identity<DataBase<?>> containerLoot();

        @NotNull Feature.Identity<DataBase<?>> creativeSlotLock();

        @NotNull Feature.Identity<DataBase<?>> customData();

        @NotNull Feature.Identity<DataBase<?>> customModelData();

        @NotNull Feature.Identity<DataBase<?>> customName();

        @NotNull Feature.Identity<DataBase<?>> damage();

        @NotNull Feature.Identity<DataBase<?>> damageResistant();

        @NotNull Feature.Identity<DataBase<?>> deathProtection();

        @NotNull Feature.Identity<DataBase<?>> debugStickState();

        @NotNull Feature.Identity<DataBase<?>> dyedColor();

        @NotNull Feature.Identity<DataBase<?>> enchantable();

        @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride();

        @NotNull Feature.Identity<DataBase<?>> enchantments();

        @NotNull Feature.Identity<DataBase<?>> entityData();

        @NotNull Feature.Identity<DataBase<?>> equippable();

        @NotNull Feature.Identity<DataBase<?>> fireworkExplosion();

        @NotNull Feature.Identity<DataBase<?>> fireworks();

        @NotNull Feature.Identity<DataBase<?>> food();

        @NotNull Feature.Identity<DataBase<?>> glider();

        @NotNull Feature.Identity<DataBase<?>> hideAdditionalTooltip();

        @NotNull Feature.Identity<DataBase<?>> hideTooltip();

        @NotNull Feature.Identity<DataBase<?>> instrument();

        @NotNull Feature.Identity<DataBase<?>> intangibleProjectile();

        @NotNull Feature.Identity<DataBase<?>> itemModel();

        @NotNull Feature.Identity<DataBase<?>> itemName();

        @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable();

        @NotNull Feature.Identity<DataBase<?>> lock();

        @NotNull Feature.Identity<DataBase<?>> lodestoneTracker();

        @NotNull Feature.Identity<DataBase<?>> lore();

        @NotNull Feature.Identity<DataBase<?>> mapColor();

        @NotNull Feature.Identity<DataBase<?>> mapDecorations();

        @NotNull Feature.Identity<DataBase<?>> mapId();

        @NotNull Feature.Identity<DataBase<?>> mapPostProcessing();

        @NotNull Feature.Identity<DataBase<?>> maxDamage();

        @NotNull Feature.Identity<DataBase<?>> maxStackSize();

        @NotNull Feature.Identity<DataBase<?>> noteBlockSound();

        @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier();

        @NotNull Feature.Identity<DataBase<?>> potDecorations();

        @NotNull Feature.Identity<DataBase<?>> potionContents();

        @NotNull Feature.Identity<DataBase<?>> profile();

        @NotNull Feature.Identity<DataBase<?>> rarity();

        @NotNull Feature.Identity<DataBase<?>> recipes();

        @NotNull Feature.Identity<DataBase<?>> repairCost();

        @NotNull Feature.Identity<DataBase<?>> repairable();

        @NotNull Feature.Identity<DataBase<?>> storedEnchantments();

        @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects();

        @NotNull Feature.Identity<DataBase<?>> tool();

        @NotNull Feature.Identity<DataBase<?>> tooltipStyle();

        @NotNull Feature.Identity<DataBase<?>> trim();

        @NotNull Feature.Identity<DataBase<?>> unbreakable();

        @NotNull Feature.Identity<DataBase<?>> useCooldown();

        @NotNull Feature.Identity<DataBase<?>> useRemainder();

        @NotNull Feature.Identity<DataBase<?>> writableBookContent();

        @NotNull Feature.Identity<DataBase<?>> writtenBookContent();

    }

    @ApiStatus.NonExtendable
    interface Attributes {

        @NotNull Feature.Identity<DataBase<Double>> armor();

        @NotNull Feature.Identity<DataBase<Double>> armorToughness();

        @NotNull Feature.Identity<DataBase<Double>> attackDamage();

        @NotNull Feature.Identity<DataBase<Double>> attackKnockback();

        @NotNull Feature.Identity<DataBase<Double>> attackSpeed();

        @NotNull Feature.Identity<DataBase<Double>> blockBreakSpeed();

        @NotNull Feature.Identity<DataBase<Double>> blockInteractionRange();

        @NotNull Feature.Identity<DataBase<Double>> burningTime();

        @NotNull Feature.Identity<DataBase<Double>> entityInteractionRange();

        @NotNull Feature.Identity<DataBase<Double>> explosionKnockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> fallDamageMultiplier();

        @NotNull Feature.Identity<DataBase<Double>> flyingSpeed();

        @NotNull Feature.Identity<DataBase<Double>> followRange();

        @NotNull Feature.Identity<DataBase<Double>> gravity();

        @NotNull Feature.Identity<DataBase<Double>> jumpStrength();

        @NotNull Feature.Identity<DataBase<Double>> knockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> luck();

        @NotNull Feature.Identity<DataBase<Double>> maxAbsorption();

        @NotNull Feature.Identity<DataBase<Double>> maxHealth();

        @NotNull Feature.Identity<DataBase<Double>> miningEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> movementEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> movementSpeed();

        @NotNull Feature.Identity<DataBase<Double>> oxygenBonus();

        @NotNull Feature.Identity<DataBase<Double>> safeFallDistance();

        @NotNull Feature.Identity<DataBase<Double>> scale();

        @NotNull Feature.Identity<DataBase<Double>> sneakingSpeed();

        @NotNull Feature.Identity<DataBase<Double>> spawnReinforcements();

        @NotNull Feature.Identity<DataBase<Double>> stepHeight();

        @NotNull Feature.Identity<DataBase<Double>> submergedMiningSpeed();

        @NotNull Feature.Identity<DataBase<Double>> sweepingDamageRatio();

        @NotNull Feature.Identity<DataBase<Double>> temptRange();

        @NotNull Feature.Identity<DataBase<Double>> waterMovementEfficiency();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1205Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreaking();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakWoodAxis();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionColorLightmap();

        @Nullable Resource<Shader> positionColorTexLightmap();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeArmorCutoutNoCull();

        @Nullable Resource<Shader> rendertypeArmorEntityGlint();

        @Nullable Resource<Shader> rendertypeArmorTranslucent();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeBreezeWind();

        @Nullable Resource<Shader> rendertypeClouds();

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

        @Nullable Resource<Shader> rendertypeEntityNoOutline();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeEntitySmoothCutout();

        @Nullable Resource<Shader> rendertypeEntitySolid();

        @Nullable Resource<Shader> rendertypeEntityTranslucent();

        @Nullable Resource<Shader> rendertypeEntityTranslucentEmissive();

        @Nullable Resource<Shader> rendertypeEyes();

        @Nullable Resource<Shader> rendertypeGlint();

        @Nullable Resource<Shader> rendertypeGlintTranslucent();

        @Nullable Resource<Shader> rendertypeGui();

        @Nullable Resource<Shader> rendertypeGuiGhostRecipeOverlay();

        @Nullable Resource<Shader> rendertypeGuiOverlay();

        @Nullable Resource<Shader> rendertypeGuiTextHighlight();

        @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeSolid();

        @Nullable Resource<Shader> rendertypeText();

        @Nullable Resource<Shader> rendertypeTextBackground();

        @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough();

        @Nullable Resource<Shader> rendertypeTextIntensity();

        @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough();

        @Nullable Resource<Shader> rendertypeTextSeeThrough();

        @Nullable Resource<Shader> rendertypeTranslucent();

        @Nullable Resource<Shader> rendertypeTranslucentMovingBlock();

        @Nullable Resource<Shader> rendertypeTripwire();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> terrain();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1205Platform.ImagesBlock {

        @Nullable Resource<Image> creakingHeart();

        @Nullable Resource<Image> creakingHeartActive();

        @Nullable Resource<Image> creakingHeartTop();

        @Nullable Resource<Image> creakingHeartTopActive();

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

        @Nullable Resource<Image> paleOakTrapdoor();

        @Nullable Resource<Image> strippedPaleOakLog();

        @Nullable Resource<Image> strippedPaleOakLogTop();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> allayAllay();

        @Nullable Resource<Image> armadillo();

        @Nullable Resource<Image> armorstandWood();

        @Nullable Resource<Image> axolotlAxolotlBlue();

        @Nullable Resource<Image> axolotlAxolotlCyan();

        @Nullable Resource<Image> axolotlAxolotlGold();

        @Nullable Resource<Image> axolotlAxolotlLucy();

        @Nullable Resource<Image> axolotlAxolotlWild();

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

        @Nullable Resource<Image> dolphin();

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

        @Nullable Resource<Image> equipmentHorseBodyDiamond();

        @Nullable Resource<Image> equipmentHorseBodyGold();

        @Nullable Resource<Image> equipmentHorseBodyIron();

        @Nullable Resource<Image> equipmentHorseBodyLeather();

        @Nullable Resource<Image> equipmentHumanoidChainmail();

        @Nullable Resource<Image> equipmentHumanoidDiamond();

        @Nullable Resource<Image> equipmentHumanoidGold();

        @Nullable Resource<Image> equipmentHumanoidIron();

        @Nullable Resource<Image> equipmentHumanoidLeather();

        @Nullable Resource<Image> equipmentHumanoidLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidNetherite();

        @Nullable Resource<Image> equipmentHumanoidTurtleScute();

        @Nullable Resource<Image> equipmentHumanoidLeggingsChainmail();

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

        @Nullable Resource<Image> equipmentLlamaBodyWhite();

        @Nullable Resource<Image> equipmentLlamaBodyYellow();

        @Nullable Resource<Image> equipmentWingsElytra();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScute();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScuteOverlay();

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

        @Nullable Resource<Image> frogColdFrog();

        @Nullable Resource<Image> frogTemperateFrog();

        @Nullable Resource<Image> frogWarmFrog();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> goatGoat();

        @Nullable Resource<Image> guardian();

        @Nullable Resource<Image> guardianBeam();

        @Nullable Resource<Image> guardianElder();

        @Nullable Resource<Image> hoglinHoglin();

        @Nullable Resource<Image> hoglinZoglin();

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

        @Nullable Resource<Image> piglinPiglin();

        @Nullable Resource<Image> piglinPiglinBrute();

        @Nullable Resource<Image> piglinZombifiedPiglin();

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

        @Nullable Resource<Image> projectilesSpectralArrow();

        @Nullable Resource<Image> projectilesTippedArrow();

        @Nullable Resource<Image> projectilesWindCharge();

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

        @Nullable Resource<Image> silverfish();

        @Nullable Resource<Image> skeletonBogged();

        @Nullable Resource<Image> skeletonBoggedOverlay();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonStray();

        @Nullable Resource<Image> skeletonStrayOverlay();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snifferSniffer();

        @Nullable Resource<Image> snowGolem();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squidGlowSquid();

        @Nullable Resource<Image> squidSquid();

        @Nullable Resource<Image> striderStrider();

        @Nullable Resource<Image> striderStriderCold();

        @Nullable Resource<Image> striderStriderSaddle();

        @Nullable Resource<Image> tadpoleTadpole();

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

        @Nullable Resource<Image> wardenWarden();

        @Nullable Resource<Image> wardenWardenBioluminescentLayer();

        @Nullable Resource<Image> wardenWardenHeart();

        @Nullable Resource<Image> wardenWardenPulsatingSpots1();

        @Nullable Resource<Image> wardenWardenPulsatingSpots2();

        @Nullable Resource<Image> witch();

        @Nullable Resource<Image> witherWither();

        @Nullable Resource<Image> witherWitherArmor();

        @Nullable Resource<Image> witherWitherInvulnerable();

        @Nullable Resource<Image> wolfWolf();

        @Nullable Resource<Image> wolfWolfAngry();

        @Nullable Resource<Image> wolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> wolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> wolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> wolfWolfAshen();

        @Nullable Resource<Image> wolfWolfAshenAngry();

        @Nullable Resource<Image> wolfWolfAshenTame();

        @Nullable Resource<Image> wolfWolfBlack();

        @Nullable Resource<Image> wolfWolfBlackAngry();

        @Nullable Resource<Image> wolfWolfBlackTame();

        @Nullable Resource<Image> wolfWolfChestnut();

        @Nullable Resource<Image> wolfWolfChestnutAngry();

        @Nullable Resource<Image> wolfWolfChestnutTame();

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfRusty();

        @Nullable Resource<Image> wolfWolfRustyAngry();

        @Nullable Resource<Image> wolfWolfRustyTame();

        @Nullable Resource<Image> wolfWolfSnowy();

        @Nullable Resource<Image> wolfWolfSnowyAngry();

        @Nullable Resource<Image> wolfWolfSnowyTame();

        @Nullable Resource<Image> wolfWolfSpotted();

        @Nullable Resource<Image> wolfWolfSpottedAngry();

        @Nullable Resource<Image> wolfWolfSpottedTame();

        @Nullable Resource<Image> wolfWolfStriped();

        @Nullable Resource<Image> wolfWolfStripedAngry();

        @Nullable Resource<Image> wolfWolfStripedTame();

        @Nullable Resource<Image> wolfWolfTame();

        @Nullable Resource<Image> wolfWolfWoods();

        @Nullable Resource<Image> wolfWolfWoodsAngry();

        @Nullable Resource<Image> wolfWolfWoodsTame();

        @Nullable Resource<Image> zombieDrowned();

        @Nullable Resource<Image> zombieDrownedOuterLayer();

        @Nullable Resource<Image> zombieHusk();

        @Nullable Resource<Image> zombieZombie();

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

        @Nullable Resource<Image> containerShulkerBox();

        @Nullable Resource<Image> containerSmithing();

        @Nullable Resource<Image> containerSmoker();

        @Nullable Resource<Image> containerStonecutter();

        @Nullable Resource<Image> containerVillager();

        @Nullable Resource<Image> demoBackground();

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

        @Nullable Resource<Image> spritesContainerHorseArmorSlot();

        @Nullable Resource<Image> spritesContainerHorseChestSlots();

        @Nullable Resource<Image> spritesContainerHorseLlamaArmorSlot();

        @Nullable Resource<Image> spritesContainerHorseSaddleSlot();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundLarge();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundSmall();

        @Nullable Resource<Image> spritesContainerLoomBannerSlot();

        @Nullable Resource<Image> spritesContainerLoomDyeSlot();

        @Nullable Resource<Image> spritesContainerLoomError();

        @Nullable Resource<Image> spritesContainerLoomPattern();

        @Nullable Resource<Image> spritesContainerLoomPatternHighlighted();

        @Nullable Resource<Image> spritesContainerLoomPatternSelected();

        @Nullable Resource<Image> spritesContainerLoomPatternSlot();

        @Nullable Resource<Image> spritesContainerLoomScroller();

        @Nullable Resource<Image> spritesContainerLoomScrollerDisabled();

        @Nullable Resource<Image> spritesContainerSlot();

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

        @Nullable Resource<Image> spritesIconAccessibility();

        @Nullable Resource<Image> spritesIconChatModified();

        @Nullable Resource<Image> spritesIconCheckmark();

        @Nullable Resource<Image> spritesIconDraftReport();

        @Nullable Resource<Image> spritesIconInfo();

        @Nullable Resource<Image> spritesIconInvite();

        @Nullable Resource<Image> spritesIconLanguage();

        @Nullable Resource<Image> spritesIconLink();

        @Nullable Resource<Image> spritesIconLinkHighlighted();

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
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> acaciaChestBoat();

        @Nullable Resource<Image> acaciaDoor();

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> acaciaSign();

        @Nullable Resource<Image> amethystShard();

        @Nullable Resource<Image> anglerPotterySherd();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> archerPotterySherd();

        @Nullable Resource<Image> armadilloScute();

        @Nullable Resource<Image> armorStand();

        @Nullable Resource<Image> armsUpPotterySherd();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> axolotlBucket();

        @Nullable Resource<Image> bakedPotato();

        @Nullable Resource<Image> bamboo();

        @Nullable Resource<Image> bambooChestRaft();

        @Nullable Resource<Image> bambooDoor();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooRaft();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> barrier();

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

        @Nullable Resource<Image> bladePotterySherd();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> blueBundle();

        @Nullable Resource<Image> blueBundleOpenBack();

        @Nullable Resource<Image> blueBundleOpenFront();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueDye();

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

        @Nullable Resource<Image> brewerPotterySherd();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brokenElytra();

        @Nullable Resource<Image> brownBundle();

        @Nullable Resource<Image> brownBundleOpenBack();

        @Nullable Resource<Image> brownBundleOpenFront();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownDye();

        @Nullable Resource<Image> brush();

        @Nullable Resource<Image> bucket();

        @Nullable Resource<Image> bundle();

        @Nullable Resource<Image> bundleOpenBack();

        @Nullable Resource<Image> bundleOpenFront();

        @Nullable Resource<Image> burnPotterySherd();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> campfire();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> chain();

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

        @Nullable Resource<Image> copperDoor();

        @Nullable Resource<Image> copperIngot();

        @Nullable Resource<Image> creeperBannerPattern();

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

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> driedKelp();

        @Nullable Resource<Image> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> echoShard();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> emptyArmorSlotShield();

        @Nullable Resource<Image> emptySlotAmethystShard();

        @Nullable Resource<Image> emptySlotAxe();

        @Nullable Resource<Image> emptySlotDiamond();

        @Nullable Resource<Image> emptySlotEmerald();

        @Nullable Resource<Image> emptySlotHoe();

        @Nullable Resource<Image> emptySlotIngot();

        @Nullable Resource<Image> emptySlotLapisLazuli();

        @Nullable Resource<Image> emptySlotPickaxe();

        @Nullable Resource<Image> emptySlotQuartz();

        @Nullable Resource<Image> emptySlotRedstoneDust();

        @Nullable Resource<Image> emptySlotShovel();

        @Nullable Resource<Image> emptySlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> emptySlotSmithingTemplateNetheriteUpgrade();

        @Nullable Resource<Image> emptySlotSword();

        @Nullable Resource<Image> enchantedBook();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> explorerPotterySherd();

        @Nullable Resource<Image> exposedCopperDoor();

        @Nullable Resource<Image> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fermentedSpiderEye();

        @Nullable Resource<Image> fieldMasonedBannerPattern();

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

        @Nullable Resource<Image> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Image> flowBannerPattern();

        @Nullable Resource<Image> flowPotterySherd();

        @Nullable Resource<Image> flowerBannerPattern();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> friendPotterySherd();

        @Nullable Resource<Image> furnaceMinecart();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glassBottle();

        @Nullable Resource<Image> glisteringMelonSlice();

        @Nullable Resource<Image> globeBannerPattern();

        @Nullable Resource<Image> glowBerries();

        @Nullable Resource<Image> glowInkSac();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goatHorn();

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

        @Nullable Resource<Image> greenBundle();

        @Nullable Resource<Image> greenBundleOpenBack();

        @Nullable Resource<Image> greenBundleOpenFront();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenDye();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> gusterBannerPattern();

        @Nullable Resource<Image> gusterPotterySherd();

        @Nullable Resource<Image> heartOfTheSea();

        @Nullable Resource<Image> heartPotterySherd();

        @Nullable Resource<Image> heartbreakPotterySherd();

        @Nullable Resource<Image> honeyBottle();

        @Nullable Resource<Image> honeycomb();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> hopperMinecart();

        @Nullable Resource<Image> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> howlPotterySherd();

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

        @Nullable Resource<Image> lightGrayBundle();

        @Nullable Resource<Image> lightGrayBundleOpenBack();

        @Nullable Resource<Image> lightGrayBundleOpenFront();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayDye();

        @Nullable Resource<Image> limeBundle();

        @Nullable Resource<Image> limeBundleOpenBack();

        @Nullable Resource<Image> limeBundleOpenFront();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeDye();

        @Nullable Resource<Image> lingeringPotion();

        @Nullable Resource<Image> mace();

        @Nullable Resource<Image> magentaBundle();

        @Nullable Resource<Image> magentaBundleOpenBack();

        @Nullable Resource<Image> magentaBundleOpenFront();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaDye();

        @Nullable Resource<Image> magmaCream();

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

        @Nullable Resource<Image> mournerPotterySherd();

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

        @Nullable Resource<Image> musicDiscMall();

        @Nullable Resource<Image> musicDiscMellohi();

        @Nullable Resource<Image> musicDiscOtherside();

        @Nullable Resource<Image> musicDiscPigstep();

        @Nullable Resource<Image> musicDiscPrecipice();

        @Nullable Resource<Image> musicDiscRelic();

        @Nullable Resource<Image> musicDiscStal();

        @Nullable Resource<Image> musicDiscStrad();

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

        @Nullable Resource<Image> ominousBottle();

        @Nullable Resource<Image> ominousTrialKey();

        @Nullable Resource<Image> orangeBundle();

        @Nullable Resource<Image> orangeBundleOpenBack();

        @Nullable Resource<Image> orangeBundleOpenFront();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeDye();

        @Nullable Resource<Image> oxidizedCopperDoor();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paleOakBoat();

        @Nullable Resource<Image> paleOakChestBoat();

        @Nullable Resource<Image> paleOakDoor();

        @Nullable Resource<Image> paleOakHangingSign();

        @Nullable Resource<Image> paleOakSign();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> phantomMembrane();

        @Nullable Resource<Image> piglinBannerPattern();

        @Nullable Resource<Image> pinkBundle();

        @Nullable Resource<Image> pinkBundleOpenBack();

        @Nullable Resource<Image> pinkBundleOpenFront();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkDye();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pitcherPlant();

        @Nullable Resource<Image> pitcherPod();

        @Nullable Resource<Image> plentyPotterySherd();

        @Nullable Resource<Image> pointedDripstone();

        @Nullable Resource<Image> poisonousPotato();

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

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> pumpkinSeeds();

        @Nullable Resource<Image> purpleBundle();

        @Nullable Resource<Image> purpleBundleOpenBack();

        @Nullable Resource<Image> purpleBundleOpenFront();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleDye();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbit();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> raiserArmorTrimSmithingTemplate();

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

        @Nullable Resource<Image> redstone();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> salmon();

        @Nullable Resource<Image> salmonBucket();

        @Nullable Resource<Image> scrapePotterySherd();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> sheafPotterySherd();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> shelterPotterySherd();

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> skullBannerPattern();

        @Nullable Resource<Image> skullPotterySherd();

        @Nullable Resource<Image> slimeBall();

        @Nullable Resource<Image> snifferEgg();

        @Nullable Resource<Image> snortPotterySherd();

        @Nullable Resource<Image> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> soulCampfire();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> splashPotion();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> spruceChestBoat();

        @Nullable Resource<Image> spruceDoor();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> spruceSign();

        @Nullable Resource<Image> spyglass();

        @Nullable Resource<Image> spyglassModel();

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

        @Nullable Resource<Image> suspiciousStew();

        @Nullable Resource<Image> sweetBerries();

        @Nullable Resource<Image> tadpoleBucket();

        @Nullable Resource<Image> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> tntMinecart();

        @Nullable Resource<Image> torchflowerSeeds();

        @Nullable Resource<Image> totemOfUndying();

        @Nullable Resource<Image> trialKey();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tropicalFish();

        @Nullable Resource<Image> tropicalFishBucket();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleHelmet();

        @Nullable Resource<Image> turtleScute();

        @Nullable Resource<Image> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> warpedDoor();

        @Nullable Resource<Image> warpedFungusOnAStick();

        @Nullable Resource<Image> warpedHangingSign();

        @Nullable Resource<Image> warpedSign();

        @Nullable Resource<Image> waterBucket();

        @Nullable Resource<Image> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> weatheredCopperDoor();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> wheatSeeds();

        @Nullable Resource<Image> whiteBundle();

        @Nullable Resource<Image> whiteBundleOpenBack();

        @Nullable Resource<Image> whiteBundleOpenFront();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteDye();

        @Nullable Resource<Image> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> windCharge();

        @Nullable Resource<Image> wolfArmor();

        @Nullable Resource<Image> wolfArmorOverlay();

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

    }

    @ApiStatus.NonExtendable
    interface ImagesTrims {

        @Nullable Resource<Image> colorPalettesAmethyst();

        @Nullable Resource<Image> colorPalettesCopper();

        @Nullable Resource<Image> colorPalettesDiamond();

        @Nullable Resource<Image> colorPalettesDiamondDarker();

        @Nullable Resource<Image> colorPalettesEmerald();

        @Nullable Resource<Image> colorPalettesGold();

        @Nullable Resource<Image> colorPalettesGoldDarker();

        @Nullable Resource<Image> colorPalettesIron();

        @Nullable Resource<Image> colorPalettesIronDarker();

        @Nullable Resource<Image> colorPalettesLapis();

        @Nullable Resource<Image> colorPalettesNetherite();

        @Nullable Resource<Image> colorPalettesNetheriteDarker();

        @Nullable Resource<Image> colorPalettesQuartz();

        @Nullable Resource<Image> colorPalettesRedstone();

        @Nullable Resource<Image> colorPalettesTrimPalette();

        @Nullable Resource<Image> entityHumanoidBolt();

        @Nullable Resource<Image> entityHumanoidCoast();

        @Nullable Resource<Image> entityHumanoidDune();

        @Nullable Resource<Image> entityHumanoidEye();

        @Nullable Resource<Image> entityHumanoidFlow();

        @Nullable Resource<Image> entityHumanoidHost();

        @Nullable Resource<Image> entityHumanoidRaiser();

        @Nullable Resource<Image> entityHumanoidRib();

        @Nullable Resource<Image> entityHumanoidSentry();

        @Nullable Resource<Image> entityHumanoidShaper();

        @Nullable Resource<Image> entityHumanoidSilence();

        @Nullable Resource<Image> entityHumanoidSnout();

        @Nullable Resource<Image> entityHumanoidSpire();

        @Nullable Resource<Image> entityHumanoidTide();

        @Nullable Resource<Image> entityHumanoidVex();

        @Nullable Resource<Image> entityHumanoidWard();

        @Nullable Resource<Image> entityHumanoidWayfinder();

        @Nullable Resource<Image> entityHumanoidWild();

        @Nullable Resource<Image> entityHumanoidLeggingsBolt();

        @Nullable Resource<Image> entityHumanoidLeggingsCoast();

        @Nullable Resource<Image> entityHumanoidLeggingsDune();

        @Nullable Resource<Image> entityHumanoidLeggingsEye();

        @Nullable Resource<Image> entityHumanoidLeggingsFlow();

        @Nullable Resource<Image> entityHumanoidLeggingsHost();

        @Nullable Resource<Image> entityHumanoidLeggingsRaiser();

        @Nullable Resource<Image> entityHumanoidLeggingsRib();

        @Nullable Resource<Image> entityHumanoidLeggingsSentry();

        @Nullable Resource<Image> entityHumanoidLeggingsShaper();

        @Nullable Resource<Image> entityHumanoidLeggingsSilence();

        @Nullable Resource<Image> entityHumanoidLeggingsSnout();

        @Nullable Resource<Image> entityHumanoidLeggingsSpire();

        @Nullable Resource<Image> entityHumanoidLeggingsTide();

        @Nullable Resource<Image> entityHumanoidLeggingsVex();

        @Nullable Resource<Image> entityHumanoidLeggingsWard();

        @Nullable Resource<Image> entityHumanoidLeggingsWayfinder();

        @Nullable Resource<Image> entityHumanoidLeggingsWild();

        @Nullable Resource<Image> itemsBootsTrim();

        @Nullable Resource<Image> itemsChestplateTrim();

        @Nullable Resource<Image> itemsHelmetTrim();

        @Nullable Resource<Image> itemsLeggingsTrim();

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

        @Nullable Resource<Model> chain();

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

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperBulbLit();

        @Nullable Resource<Model> copperBulbLitPowered();

        @Nullable Resource<Model> copperBulbPowered();

        @Nullable Resource<Model> copperDoorBottomLeft();

        @Nullable Resource<Model> copperDoorBottomLeftOpen();

        @Nullable Resource<Model> copperDoorBottomRight();

        @Nullable Resource<Model> copperDoorBottomRightOpen();

        @Nullable Resource<Model> copperDoorTopLeft();

        @Nullable Resource<Model> copperDoorTopLeftOpen();

        @Nullable Resource<Model> copperDoorTopRight();

        @Nullable Resource<Model> copperDoorTopRightOpen();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTrapdoorBottom();

        @Nullable Resource<Model> copperTrapdoorOpen();

        @Nullable Resource<Model> copperTrapdoorTop();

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

        @Nullable Resource<Model> creakingHeartActive();

        @Nullable Resource<Model> creakingHeartActiveHorizontal();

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

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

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

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperBulbLit();

        @Nullable Resource<Model> exposedCopperBulbLitPowered();

        @Nullable Resource<Model> exposedCopperBulbPowered();

        @Nullable Resource<Model> exposedCopperDoorBottomLeft();

        @Nullable Resource<Model> exposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorBottomRight();

        @Nullable Resource<Model> exposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> exposedCopperDoorTopLeft();

        @Nullable Resource<Model> exposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorTopRight();

        @Nullable Resource<Model> exposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperTrapdoorBottom();

        @Nullable Resource<Model> exposedCopperTrapdoorOpen();

        @Nullable Resource<Model> exposedCopperTrapdoorTop();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperSlabTop();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> exposedCutCopperStairsInner();

        @Nullable Resource<Model> exposedCutCopperStairsOuter();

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

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotCross();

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

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperBulbLit();

        @Nullable Resource<Model> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> oxidizedCopperBulbPowered();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopRight();

        @Nullable Resource<Model> oxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> oxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> oxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperSlabTop();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> oxidizedCutCopperStairsInner();

        @Nullable Resource<Model> oxidizedCutCopperStairsOuter();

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

        @Nullable Resource<Model> tallGrassBottom();

        @Nullable Resource<Model> tallGrassTop();

        @Nullable Resource<Model> tallSeagrassBottom();

        @Nullable Resource<Model> tallSeagrassTop();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateAnvil();

        @Nullable Resource<Model> templateAzalea();

        @Nullable Resource<Model> templateCakeWithCandle();

        @Nullable Resource<Model> templateCampfire();

        @Nullable Resource<Model> templateCandle();

        @Nullable Resource<Model> templateCauldronFull();

        @Nullable Resource<Model> templateCauldronLevel1();

        @Nullable Resource<Model> templateCauldronLevel2();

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

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperBulbLit();

        @Nullable Resource<Model> weatheredCopperBulbLitPowered();

        @Nullable Resource<Model> weatheredCopperBulbPowered();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorBottomRight();

        @Nullable Resource<Model> weatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopLeft();

        @Nullable Resource<Model> weatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopRight();

        @Nullable Resource<Model> weatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> weatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> weatheredCopperTrapdoorTop();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperSlabTop();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weatheredCutCopperStairsInner();

        @Nullable Resource<Model> weatheredCutCopperStairsOuter();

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
    interface ModelsEquipment {

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> chainmail();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> gold();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> iron();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> netherite();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> traderLlama();

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> yellowCarpet();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaChestBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaFence();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaTrapdoor();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allaySpawnEgg();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBlock();

        @Nullable Resource<Model> amethystBud();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> amethystShard();

        @Nullable Resource<Model> ancientDebris();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSlab();

        @Nullable Resource<Model> andesiteStairs();

        @Nullable Resource<Model> andesiteWall();

        @Nullable Resource<Model> anglerPotterySherd();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> archerPotterySherd();

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> armadilloSpawnEgg();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> armsUpPotterySherd();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> axolotlBucket();

        @Nullable Resource<Model> axolotlSpawnEgg();

        @Nullable Resource<Model> azalea();

        @Nullable Resource<Model> azaleaLeaves();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> bamboo();

        @Nullable Resource<Model> bambooBlock();

        @Nullable Resource<Model> bambooButton();

        @Nullable Resource<Model> bambooChestRaft();

        @Nullable Resource<Model> bambooDoor();

        @Nullable Resource<Model> bambooFence();

        @Nullable Resource<Model> bambooFenceGate();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooMosaic();

        @Nullable Resource<Model> bambooMosaicSlab();

        @Nullable Resource<Model> bambooMosaicStairs();

        @Nullable Resource<Model> bambooPlanks();

        @Nullable Resource<Model> bambooPressurePlate();

        @Nullable Resource<Model> bambooRaft();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooTrapdoor();

        @Nullable Resource<Model> barrel();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> basalt();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beeNest();

        @Nullable Resource<Model> beeNestEmpty();

        @Nullable Resource<Model> beeNestHoney();

        @Nullable Resource<Model> beeSpawnEgg();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beehive();

        @Nullable Resource<Model> beehiveEmpty();

        @Nullable Resource<Model> beehiveHoney();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> bell();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchChestBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchFence();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchTrapdoor();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackBanner();

        @Nullable Resource<Model> blackBed();

        @Nullable Resource<Model> blackBundle();

        @Nullable Resource<Model> blackBundleOpenBack();

        @Nullable Resource<Model> blackBundleOpenFront();

        @Nullable Resource<Model> blackCandle();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackDye();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blackstone();

        @Nullable Resource<Model> blackstoneSlab();

        @Nullable Resource<Model> blackstoneStairs();

        @Nullable Resource<Model> blackstoneWall();

        @Nullable Resource<Model> bladePotterySherd();

        @Nullable Resource<Model> blastFurnace();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> blueBanner();

        @Nullable Resource<Model> blueBed();

        @Nullable Resource<Model> blueBundle();

        @Nullable Resource<Model> blueBundleOpenBack();

        @Nullable Resource<Model> blueBundleOpenFront();

        @Nullable Resource<Model> blueCandle();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueDye();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> blueIce();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> boggedSpawnEgg();

        @Nullable Resource<Model> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bordureIndentedBannerPattern();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralBlock();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> breezeRod();

        @Nullable Resource<Model> breezeSpawnEgg();

        @Nullable Resource<Model> brewerPotterySherd();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brickWall();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brokenElytra();

        @Nullable Resource<Model> brownBanner();

        @Nullable Resource<Model> brownBed();

        @Nullable Resource<Model> brownBundle();

        @Nullable Resource<Model> brownBundleOpenBack();

        @Nullable Resource<Model> brownBundleOpenFront();

        @Nullable Resource<Model> brownCandle();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownDye();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> buddingAmethyst();

        @Nullable Resource<Model> bundle();

        @Nullable Resource<Model> bundleOpenBack();

        @Nullable Resource<Model> bundleOpenFront();

        @Nullable Resource<Model> burnPotterySherd();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> calcite();

        @Nullable Resource<Model> calibratedSculkSensor();

        @Nullable Resource<Model> camelSpawnEgg();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> candle();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cartographyTable();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> catSpawnEgg();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

        @Nullable Resource<Model> chain();

        @Nullable Resource<Model> chainCommandBlock();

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

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> cherryBoat();

        @Nullable Resource<Model> cherryButton();

        @Nullable Resource<Model> cherryChestBoat();

        @Nullable Resource<Model> cherryDoor();

        @Nullable Resource<Model> cherryFence();

        @Nullable Resource<Model> cherryFenceGate();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherryLeaves();

        @Nullable Resource<Model> cherryLog();

        @Nullable Resource<Model> cherryPlanks();

        @Nullable Resource<Model> cherryPressurePlate();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> cherrySlab();

        @Nullable Resource<Model> cherryStairs();

        @Nullable Resource<Model> cherryTrapdoor();

        @Nullable Resource<Model> cherryWood();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> chippedAnvil();

        @Nullable Resource<Model> chiseledBookshelf();

        @Nullable Resource<Model> chiseledCopper();

        @Nullable Resource<Model> chiseledDeepslate();

        @Nullable Resource<Model> chiseledNetherBricks();

        @Nullable Resource<Model> chiseledPolishedBlackstone();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chiseledTuff();

        @Nullable Resource<Model> chiseledTuffBricks();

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

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> cobbledDeepslate();

        @Nullable Resource<Model> cobbledDeepslateSlab();

        @Nullable Resource<Model> cobbledDeepslateStairs();

        @Nullable Resource<Model> cobbledDeepslateWall();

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

        @Nullable Resource<Model> composter();

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperDoor();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperIngot();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTrapdoor();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> crackedDeepslateBricks();

        @Nullable Resource<Model> crackedDeepslateTiles();

        @Nullable Resource<Model> crackedNetherBricks();

        @Nullable Resource<Model> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> crafter();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> creakingHeart();

        @Nullable Resource<Model> creakingSpawnEgg();

        @Nullable Resource<Model> creeperBannerPattern();

        @Nullable Resource<Model> creeperHead();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> crimsonButton();

        @Nullable Resource<Model> crimsonDoor();

        @Nullable Resource<Model> crimsonFence();

        @Nullable Resource<Model> crimsonFenceGate();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonHyphae();

        @Nullable Resource<Model> crimsonNylium();

        @Nullable Resource<Model> crimsonPlanks();

        @Nullable Resource<Model> crimsonPressurePlate();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crimsonSlab();

        @Nullable Resource<Model> crimsonStairs();

        @Nullable Resource<Model> crimsonStem();

        @Nullable Resource<Model> crimsonTrapdoor();

        @Nullable Resource<Model> crossbow();

        @Nullable Resource<Model> crossbowArrow();

        @Nullable Resource<Model> crossbowFirework();

        @Nullable Resource<Model> crossbowPulling0();

        @Nullable Resource<Model> crossbowPulling1();

        @Nullable Resource<Model> crossbowPulling2();

        @Nullable Resource<Model> cryingObsidian();

        @Nullable Resource<Model> cutCopper();

        @Nullable Resource<Model> cutCopperSlab();

        @Nullable Resource<Model> cutCopperStairs();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutRedSandstoneSlab();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> cutSandstoneSlab();

        @Nullable Resource<Model> cyanBanner();

        @Nullable Resource<Model> cyanBed();

        @Nullable Resource<Model> cyanBundle();

        @Nullable Resource<Model> cyanBundleOpenBack();

        @Nullable Resource<Model> cyanBundleOpenFront();

        @Nullable Resource<Model> cyanCandle();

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

        @Nullable Resource<Model> dangerPotterySherd();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakButton();

        @Nullable Resource<Model> darkOakChestBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakFence();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakTrapdoor();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> darkPrismarineSlab();

        @Nullable Resource<Model> darkPrismarineStairs();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> deepslate();

        @Nullable Resource<Model> deepslateBrickSlab();

        @Nullable Resource<Model> deepslateBrickStairs();

        @Nullable Resource<Model> deepslateBrickWall();

        @Nullable Resource<Model> deepslateBricks();

        @Nullable Resource<Model> deepslateCoalOre();

        @Nullable Resource<Model> deepslateCopperOre();

        @Nullable Resource<Model> deepslateDiamondOre();

        @Nullable Resource<Model> deepslateEmeraldOre();

        @Nullable Resource<Model> deepslateGoldOre();

        @Nullable Resource<Model> deepslateIronOre();

        @Nullable Resource<Model> deepslateLapisOre();

        @Nullable Resource<Model> deepslateRedstoneOre();

        @Nullable Resource<Model> deepslateTileSlab();

        @Nullable Resource<Model> deepslateTileStairs();

        @Nullable Resource<Model> deepslateTileWall();

        @Nullable Resource<Model> deepslateTiles();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondBootsAmethystTrim();

        @Nullable Resource<Model> diamondBootsCopperTrim();

        @Nullable Resource<Model> diamondBootsDiamondDarkerTrim();

        @Nullable Resource<Model> diamondBootsEmeraldTrim();

        @Nullable Resource<Model> diamondBootsGoldTrim();

        @Nullable Resource<Model> diamondBootsIronTrim();

        @Nullable Resource<Model> diamondBootsLapisTrim();

        @Nullable Resource<Model> diamondBootsNetheriteTrim();

        @Nullable Resource<Model> diamondBootsQuartzTrim();

        @Nullable Resource<Model> diamondBootsRedstoneTrim();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondChestplateAmethystTrim();

        @Nullable Resource<Model> diamondChestplateCopperTrim();

        @Nullable Resource<Model> diamondChestplateDiamondDarkerTrim();

        @Nullable Resource<Model> diamondChestplateEmeraldTrim();

        @Nullable Resource<Model> diamondChestplateGoldTrim();

        @Nullable Resource<Model> diamondChestplateIronTrim();

        @Nullable Resource<Model> diamondChestplateLapisTrim();

        @Nullable Resource<Model> diamondChestplateNetheriteTrim();

        @Nullable Resource<Model> diamondChestplateQuartzTrim();

        @Nullable Resource<Model> diamondChestplateRedstoneTrim();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHelmetAmethystTrim();

        @Nullable Resource<Model> diamondHelmetCopperTrim();

        @Nullable Resource<Model> diamondHelmetDiamondDarkerTrim();

        @Nullable Resource<Model> diamondHelmetEmeraldTrim();

        @Nullable Resource<Model> diamondHelmetGoldTrim();

        @Nullable Resource<Model> diamondHelmetIronTrim();

        @Nullable Resource<Model> diamondHelmetLapisTrim();

        @Nullable Resource<Model> diamondHelmetNetheriteTrim();

        @Nullable Resource<Model> diamondHelmetQuartzTrim();

        @Nullable Resource<Model> diamondHelmetRedstoneTrim();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondLeggingsAmethystTrim();

        @Nullable Resource<Model> diamondLeggingsCopperTrim();

        @Nullable Resource<Model> diamondLeggingsDiamondDarkerTrim();

        @Nullable Resource<Model> diamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> diamondLeggingsGoldTrim();

        @Nullable Resource<Model> diamondLeggingsIronTrim();

        @Nullable Resource<Model> diamondLeggingsLapisTrim();

        @Nullable Resource<Model> diamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> diamondLeggingsQuartzTrim();

        @Nullable Resource<Model> diamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSlab();

        @Nullable Resource<Model> dioriteStairs();

        @Nullable Resource<Model> dioriteWall();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dirtPath();

        @Nullable Resource<Model> discFragment5();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dolphinSpawnEgg();

        @Nullable Resource<Model> donkeySpawnEgg();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> drownedSpawnEgg();

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> echoShard();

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

        @Nullable Resource<Model> endStoneBrickSlab();

        @Nullable Resource<Model> endStoneBrickStairs();

        @Nullable Resource<Model> endStoneBrickWall();

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> endermiteSpawnEgg();

        @Nullable Resource<Model> evokerSpawnEgg();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> explorerPotterySherd();

        @Nullable Resource<Model> exposedChiseledCopper();

        @Nullable Resource<Model> exposedCopper();

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperDoor();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperTrapdoor();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fieldMasonedBannerPattern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralBlock();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> flowBannerPattern();

        @Nullable Resource<Model> flowPotterySherd();

        @Nullable Resource<Model> flowerBannerPattern();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> floweringAzalea();

        @Nullable Resource<Model> floweringAzaleaLeaves();

        @Nullable Resource<Model> foxSpawnEgg();

        @Nullable Resource<Model> friendPotterySherd();

        @Nullable Resource<Model> frogSpawnEgg();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> gildedBlackstone();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> globeBannerPattern();

        @Nullable Resource<Model> glowBerries();

        @Nullable Resource<Model> glowInkSac();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowSquidSpawnEgg();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goatHorn();

        @Nullable Resource<Model> goatSpawnEgg();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenBootsAmethystTrim();

        @Nullable Resource<Model> goldenBootsCopperTrim();

        @Nullable Resource<Model> goldenBootsDiamondTrim();

        @Nullable Resource<Model> goldenBootsEmeraldTrim();

        @Nullable Resource<Model> goldenBootsGoldDarkerTrim();

        @Nullable Resource<Model> goldenBootsIronTrim();

        @Nullable Resource<Model> goldenBootsLapisTrim();

        @Nullable Resource<Model> goldenBootsNetheriteTrim();

        @Nullable Resource<Model> goldenBootsQuartzTrim();

        @Nullable Resource<Model> goldenBootsRedstoneTrim();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenChestplateAmethystTrim();

        @Nullable Resource<Model> goldenChestplateCopperTrim();

        @Nullable Resource<Model> goldenChestplateDiamondTrim();

        @Nullable Resource<Model> goldenChestplateEmeraldTrim();

        @Nullable Resource<Model> goldenChestplateGoldDarkerTrim();

        @Nullable Resource<Model> goldenChestplateIronTrim();

        @Nullable Resource<Model> goldenChestplateLapisTrim();

        @Nullable Resource<Model> goldenChestplateNetheriteTrim();

        @Nullable Resource<Model> goldenChestplateQuartzTrim();

        @Nullable Resource<Model> goldenChestplateRedstoneTrim();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHelmetAmethystTrim();

        @Nullable Resource<Model> goldenHelmetCopperTrim();

        @Nullable Resource<Model> goldenHelmetDiamondTrim();

        @Nullable Resource<Model> goldenHelmetEmeraldTrim();

        @Nullable Resource<Model> goldenHelmetGoldDarkerTrim();

        @Nullable Resource<Model> goldenHelmetIronTrim();

        @Nullable Resource<Model> goldenHelmetLapisTrim();

        @Nullable Resource<Model> goldenHelmetNetheriteTrim();

        @Nullable Resource<Model> goldenHelmetQuartzTrim();

        @Nullable Resource<Model> goldenHelmetRedstoneTrim();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenLeggingsAmethystTrim();

        @Nullable Resource<Model> goldenLeggingsCopperTrim();

        @Nullable Resource<Model> goldenLeggingsDiamondTrim();

        @Nullable Resource<Model> goldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> goldenLeggingsGoldDarkerTrim();

        @Nullable Resource<Model> goldenLeggingsIronTrim();

        @Nullable Resource<Model> goldenLeggingsLapisTrim();

        @Nullable Resource<Model> goldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> goldenLeggingsQuartzTrim();

        @Nullable Resource<Model> goldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSlab();

        @Nullable Resource<Model> graniteStairs();

        @Nullable Resource<Model> graniteWall();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayBanner();

        @Nullable Resource<Model> grayBed();

        @Nullable Resource<Model> grayBundle();

        @Nullable Resource<Model> grayBundleOpenBack();

        @Nullable Resource<Model> grayBundleOpenFront();

        @Nullable Resource<Model> grayCandle();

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

        @Nullable Resource<Model> greenBundle();

        @Nullable Resource<Model> greenBundleOpenBack();

        @Nullable Resource<Model> greenBundleOpenFront();

        @Nullable Resource<Model> greenCandle();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> grindstone();

        @Nullable Resource<Model> guardianSpawnEgg();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> gusterBannerPattern();

        @Nullable Resource<Model> gusterPotterySherd();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldMace();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heartPotterySherd();

        @Nullable Resource<Model> heartbreakPotterySherd();

        @Nullable Resource<Model> heavyCore();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hoglinSpawnEgg();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> honeycombBlock();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralBlock();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> howlPotterySherd();

        @Nullable Resource<Model> huskSpawnEgg();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> infestedChiseledStoneBricks();

        @Nullable Resource<Model> infestedCobblestone();

        @Nullable Resource<Model> infestedCrackedStoneBricks();

        @Nullable Resource<Model> infestedDeepslate();

        @Nullable Resource<Model> infestedMossyStoneBricks();

        @Nullable Resource<Model> infestedStone();

        @Nullable Resource<Model> infestedStoneBricks();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironBootsAmethystTrim();

        @Nullable Resource<Model> ironBootsCopperTrim();

        @Nullable Resource<Model> ironBootsDiamondTrim();

        @Nullable Resource<Model> ironBootsEmeraldTrim();

        @Nullable Resource<Model> ironBootsGoldTrim();

        @Nullable Resource<Model> ironBootsIronDarkerTrim();

        @Nullable Resource<Model> ironBootsLapisTrim();

        @Nullable Resource<Model> ironBootsNetheriteTrim();

        @Nullable Resource<Model> ironBootsQuartzTrim();

        @Nullable Resource<Model> ironBootsRedstoneTrim();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironChestplateAmethystTrim();

        @Nullable Resource<Model> ironChestplateCopperTrim();

        @Nullable Resource<Model> ironChestplateDiamondTrim();

        @Nullable Resource<Model> ironChestplateEmeraldTrim();

        @Nullable Resource<Model> ironChestplateGoldTrim();

        @Nullable Resource<Model> ironChestplateIronDarkerTrim();

        @Nullable Resource<Model> ironChestplateLapisTrim();

        @Nullable Resource<Model> ironChestplateNetheriteTrim();

        @Nullable Resource<Model> ironChestplateQuartzTrim();

        @Nullable Resource<Model> ironChestplateRedstoneTrim();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHelmetAmethystTrim();

        @Nullable Resource<Model> ironHelmetCopperTrim();

        @Nullable Resource<Model> ironHelmetDiamondTrim();

        @Nullable Resource<Model> ironHelmetEmeraldTrim();

        @Nullable Resource<Model> ironHelmetGoldTrim();

        @Nullable Resource<Model> ironHelmetIronDarkerTrim();

        @Nullable Resource<Model> ironHelmetLapisTrim();

        @Nullable Resource<Model> ironHelmetNetheriteTrim();

        @Nullable Resource<Model> ironHelmetQuartzTrim();

        @Nullable Resource<Model> ironHelmetRedstoneTrim();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironLeggingsAmethystTrim();

        @Nullable Resource<Model> ironLeggingsCopperTrim();

        @Nullable Resource<Model> ironLeggingsDiamondTrim();

        @Nullable Resource<Model> ironLeggingsEmeraldTrim();

        @Nullable Resource<Model> ironLeggingsGoldTrim();

        @Nullable Resource<Model> ironLeggingsIronDarkerTrim();

        @Nullable Resource<Model> ironLeggingsLapisTrim();

        @Nullable Resource<Model> ironLeggingsNetheriteTrim();

        @Nullable Resource<Model> ironLeggingsQuartzTrim();

        @Nullable Resource<Model> ironLeggingsRedstoneTrim();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> ironTrapdoor();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jigsaw();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleChestBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleFence();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleTrapdoor();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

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

        @Nullable Resource<Model> lectern();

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

        @Nullable Resource<Model> lightBlueBanner();

        @Nullable Resource<Model> lightBlueBed();

        @Nullable Resource<Model> lightBlueBundle();

        @Nullable Resource<Model> lightBlueBundleOpenBack();

        @Nullable Resource<Model> lightBlueBundleOpenFront();

        @Nullable Resource<Model> lightBlueCandle();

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

        @Nullable Resource<Model> lightGrayBundle();

        @Nullable Resource<Model> lightGrayBundleOpenBack();

        @Nullable Resource<Model> lightGrayBundleOpenFront();

        @Nullable Resource<Model> lightGrayCandle();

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

        @Nullable Resource<Model> lightningRod();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBanner();

        @Nullable Resource<Model> limeBed();

        @Nullable Resource<Model> limeBundle();

        @Nullable Resource<Model> limeBundleOpenBack();

        @Nullable Resource<Model> limeBundleOpenFront();

        @Nullable Resource<Model> limeCandle();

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

        @Nullable Resource<Model> lodestone();

        @Nullable Resource<Model> loom();

        @Nullable Resource<Model> mace();

        @Nullable Resource<Model> magentaBanner();

        @Nullable Resource<Model> magentaBed();

        @Nullable Resource<Model> magentaBundle();

        @Nullable Resource<Model> magentaBundleOpenBack();

        @Nullable Resource<Model> magentaBundleOpenFront();

        @Nullable Resource<Model> magentaCandle();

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

        @Nullable Resource<Model> mangroveBoat();

        @Nullable Resource<Model> mangroveButton();

        @Nullable Resource<Model> mangroveChestBoat();

        @Nullable Resource<Model> mangroveDoor();

        @Nullable Resource<Model> mangroveFence();

        @Nullable Resource<Model> mangroveFenceGate();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangroveLeaves();

        @Nullable Resource<Model> mangroveLog();

        @Nullable Resource<Model> mangrovePlanks();

        @Nullable Resource<Model> mangrovePressurePlate();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangroveRoots();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> mangroveSlab();

        @Nullable Resource<Model> mangroveStairs();

        @Nullable Resource<Model> mangroveTrapdoor();

        @Nullable Resource<Model> mangroveWood();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> minerPotterySherd();

        @Nullable Resource<Model> mojangBannerPattern();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> mossBlock();

        @Nullable Resource<Model> mossCarpet();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneSlab();

        @Nullable Resource<Model> mossyCobblestoneStairs();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> mossyStoneBrickSlab();

        @Nullable Resource<Model> mossyStoneBrickStairs();

        @Nullable Resource<Model> mossyStoneBrickWall();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> mournerPotterySherd();

        @Nullable Resource<Model> mud();

        @Nullable Resource<Model> mudBrickSlab();

        @Nullable Resource<Model> mudBrickStairs();

        @Nullable Resource<Model> mudBrickWall();

        @Nullable Resource<Model> mudBricks();

        @Nullable Resource<Model> muddyMangroveRoots();

        @Nullable Resource<Model> muleSpawnEgg();

        @Nullable Resource<Model> mushroomStem();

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

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

        @Nullable Resource<Model> musicDiscOtherside();

        @Nullable Resource<Model> musicDiscPigstep();

        @Nullable Resource<Model> musicDiscPrecipice();

        @Nullable Resource<Model> musicDiscRelic();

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

        @Nullable Resource<Model> netherBrickWall();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherGoldOre();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netheriteAxe();

        @Nullable Resource<Model> netheriteBlock();

        @Nullable Resource<Model> netheriteBoots();

        @Nullable Resource<Model> netheriteBootsAmethystTrim();

        @Nullable Resource<Model> netheriteBootsCopperTrim();

        @Nullable Resource<Model> netheriteBootsDiamondTrim();

        @Nullable Resource<Model> netheriteBootsEmeraldTrim();

        @Nullable Resource<Model> netheriteBootsGoldTrim();

        @Nullable Resource<Model> netheriteBootsIronTrim();

        @Nullable Resource<Model> netheriteBootsLapisTrim();

        @Nullable Resource<Model> netheriteBootsNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteBootsQuartzTrim();

        @Nullable Resource<Model> netheriteBootsRedstoneTrim();

        @Nullable Resource<Model> netheriteChestplate();

        @Nullable Resource<Model> netheriteChestplateAmethystTrim();

        @Nullable Resource<Model> netheriteChestplateCopperTrim();

        @Nullable Resource<Model> netheriteChestplateDiamondTrim();

        @Nullable Resource<Model> netheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> netheriteChestplateGoldTrim();

        @Nullable Resource<Model> netheriteChestplateIronTrim();

        @Nullable Resource<Model> netheriteChestplateLapisTrim();

        @Nullable Resource<Model> netheriteChestplateNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteChestplateQuartzTrim();

        @Nullable Resource<Model> netheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> netheriteHelmet();

        @Nullable Resource<Model> netheriteHelmetAmethystTrim();

        @Nullable Resource<Model> netheriteHelmetCopperTrim();

        @Nullable Resource<Model> netheriteHelmetDiamondTrim();

        @Nullable Resource<Model> netheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> netheriteHelmetGoldTrim();

        @Nullable Resource<Model> netheriteHelmetIronTrim();

        @Nullable Resource<Model> netheriteHelmetLapisTrim();

        @Nullable Resource<Model> netheriteHelmetNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteHelmetQuartzTrim();

        @Nullable Resource<Model> netheriteHelmetRedstoneTrim();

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

        @Nullable Resource<Model> netheriteLeggingsNetheriteDarkerTrim();

        @Nullable Resource<Model> netheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> netheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> netheritePickaxe();

        @Nullable Resource<Model> netheriteScrap();

        @Nullable Resource<Model> netheriteShovel();

        @Nullable Resource<Model> netheriteSword();

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakChestBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakTrapdoor();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> ochreFroglight();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> orangeBanner();

        @Nullable Resource<Model> orangeBed();

        @Nullable Resource<Model> orangeBundle();

        @Nullable Resource<Model> orangeBundleOpenBack();

        @Nullable Resource<Model> orangeBundleOpenFront();

        @Nullable Resource<Model> orangeCandle();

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

        @Nullable Resource<Model> oxidizedChiseledCopper();

        @Nullable Resource<Model> oxidizedCopper();

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperDoor();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperTrapdoor();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> packedMud();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleMossBlock();

        @Nullable Resource<Model> paleMossCarpet();

        @Nullable Resource<Model> paleOakBoat();

        @Nullable Resource<Model> paleOakButton();

        @Nullable Resource<Model> paleOakChestBoat();

        @Nullable Resource<Model> paleOakDoor();

        @Nullable Resource<Model> paleOakFence();

        @Nullable Resource<Model> paleOakFenceGate();

        @Nullable Resource<Model> paleOakHangingSign();

        @Nullable Resource<Model> paleOakLeaves();

        @Nullable Resource<Model> paleOakLog();

        @Nullable Resource<Model> paleOakPlanks();

        @Nullable Resource<Model> paleOakPressurePlate();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakSign();

        @Nullable Resource<Model> paleOakSlab();

        @Nullable Resource<Model> paleOakStairs();

        @Nullable Resource<Model> paleOakTrapdoor();

        @Nullable Resource<Model> paleOakWood();

        @Nullable Resource<Model> pandaSpawnEgg();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> parrotSpawnEgg();

        @Nullable Resource<Model> pearlescentFroglight();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> phantomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> piglinBannerPattern();

        @Nullable Resource<Model> piglinBruteSpawnEgg();

        @Nullable Resource<Model> piglinHead();

        @Nullable Resource<Model> piglinSpawnEgg();

        @Nullable Resource<Model> pillagerSpawnEgg();

        @Nullable Resource<Model> pinkBanner();

        @Nullable Resource<Model> pinkBed();

        @Nullable Resource<Model> pinkBundle();

        @Nullable Resource<Model> pinkBundleOpenBack();

        @Nullable Resource<Model> pinkBundleOpenFront();

        @Nullable Resource<Model> pinkCandle();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> playerHead();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedAndesiteSlab();

        @Nullable Resource<Model> polishedAndesiteStairs();

        @Nullable Resource<Model> polishedBasalt();

        @Nullable Resource<Model> polishedBlackstone();

        @Nullable Resource<Model> polishedBlackstoneBrickSlab();

        @Nullable Resource<Model> polishedBlackstoneBrickStairs();

        @Nullable Resource<Model> polishedBlackstoneBrickWall();

        @Nullable Resource<Model> polishedBlackstoneBricks();

        @Nullable Resource<Model> polishedBlackstoneButton();

        @Nullable Resource<Model> polishedBlackstonePressurePlate();

        @Nullable Resource<Model> polishedBlackstoneSlab();

        @Nullable Resource<Model> polishedBlackstoneStairs();

        @Nullable Resource<Model> polishedBlackstoneWall();

        @Nullable Resource<Model> polishedDeepslate();

        @Nullable Resource<Model> polishedDeepslateSlab();

        @Nullable Resource<Model> polishedDeepslateStairs();

        @Nullable Resource<Model> polishedDeepslateWall();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedDioriteSlab();

        @Nullable Resource<Model> polishedDioriteStairs();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> polishedGraniteSlab();

        @Nullable Resource<Model> polishedGraniteStairs();

        @Nullable Resource<Model> polishedTuff();

        @Nullable Resource<Model> polishedTuffSlab();

        @Nullable Resource<Model> polishedTuffStairs();

        @Nullable Resource<Model> polishedTuffWall();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> powderSnowBucket();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBrickSlab();

        @Nullable Resource<Model> prismarineBrickStairs();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prismarineSlab();

        @Nullable Resource<Model> prismarineStairs();

        @Nullable Resource<Model> prismarineWall();

        @Nullable Resource<Model> prizePotterySherd();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pufferfishSpawnEgg();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBanner();

        @Nullable Resource<Model> purpleBed();

        @Nullable Resource<Model> purpleBundle();

        @Nullable Resource<Model> purpleBundleOpenBack();

        @Nullable Resource<Model> purpleBundleOpenFront();

        @Nullable Resource<Model> purpleCandle();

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

        @Nullable Resource<Model> quartzBricks();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitSpawnEgg();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> ravagerSpawnEgg();

        @Nullable Resource<Model> rawCopper();

        @Nullable Resource<Model> rawCopperBlock();

        @Nullable Resource<Model> rawGold();

        @Nullable Resource<Model> rawGoldBlock();

        @Nullable Resource<Model> rawIron();

        @Nullable Resource<Model> rawIronBlock();

        @Nullable Resource<Model> recoveryCompass();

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

        @Nullable Resource<Model> redBanner();

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redBundle();

        @Nullable Resource<Model> redBundleOpenBack();

        @Nullable Resource<Model> redBundleOpenFront();

        @Nullable Resource<Model> redCandle();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redNetherBrickSlab();

        @Nullable Resource<Model> redNetherBrickStairs();

        @Nullable Resource<Model> redNetherBrickWall();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redSandstoneWall();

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

        @Nullable Resource<Model> reinforcedDeepslate();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> respawnAnchor();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> rootedDirt();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> salmonSpawnEgg();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> sandstoneWall();

        @Nullable Resource<Model> scaffolding();

        @Nullable Resource<Model> scrapePotterySherd();

        @Nullable Resource<Model> sculk();

        @Nullable Resource<Model> sculkCatalyst();

        @Nullable Resource<Model> sculkSensor();

        @Nullable Resource<Model> sculkShrieker();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaLantern();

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

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shroomlight();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> shulkerSpawnEgg();

        @Nullable Resource<Model> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonHorseSpawnEgg();

        @Nullable Resource<Model> skeletonSkull();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> skullBannerPattern();

        @Nullable Resource<Model> skullPotterySherd();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleaf();

        @Nullable Resource<Model> smithingTable();

        @Nullable Resource<Model> smoker();

        @Nullable Resource<Model> smoothBasalt();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothQuartzSlab();

        @Nullable Resource<Model> smoothQuartzStairs();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothRedSandstoneSlab();

        @Nullable Resource<Model> smoothRedSandstoneStairs();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothSandstoneSlab();

        @Nullable Resource<Model> smoothSandstoneStairs();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferSpawnEgg();

        @Nullable Resource<Model> snortPotterySherd();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> soulSoil();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> sporeBlossom();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceChestBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceFence();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceTrapdoor();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> spyglass();

        @Nullable Resource<Model> spyglassInHand();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBrickWall();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> stonecutter();

        @Nullable Resource<Model> straySpawnEgg();

        @Nullable Resource<Model> striderSpawnEgg();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> strippedCrimsonHyphae();

        @Nullable Resource<Model> strippedCrimsonStem();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedMangroveLog();

        @Nullable Resource<Model> strippedMangroveWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedPaleOakLog();

        @Nullable Resource<Model> strippedPaleOakWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> strippedWarpedHyphae();

        @Nullable Resource<Model> strippedWarpedStem();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> suspiciousGravel();

        @Nullable Resource<Model> suspiciousSand();

        @Nullable Resource<Model> suspiciousStew();

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tadpoleSpawnEgg();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateMusicDisc();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> templateSpawnEgg();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> tintedGlass();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> tootingGoatHorn();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> traderLlamaSpawnEgg();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialKey();

        @Nullable Resource<Model> trialSpawner();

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

        @Nullable Resource<Model> tuff();

        @Nullable Resource<Model> tuffBrickSlab();

        @Nullable Resource<Model> tuffBrickStairs();

        @Nullable Resource<Model> tuffBrickWall();

        @Nullable Resource<Model> tuffBricks();

        @Nullable Resource<Model> tuffSlab();

        @Nullable Resource<Model> tuffStairs();

        @Nullable Resource<Model> tuffWall();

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

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> turtleSpawnEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> vault();

        @Nullable Resource<Model> verdantFroglight();

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> vexSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> vindicatorSpawnEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wanderingTraderSpawnEgg();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wardenSpawnEgg();

        @Nullable Resource<Model> warpedButton();

        @Nullable Resource<Model> warpedDoor();

        @Nullable Resource<Model> warpedFence();

        @Nullable Resource<Model> warpedFenceGate();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedFungusOnAStick();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedHyphae();

        @Nullable Resource<Model> warpedNylium();

        @Nullable Resource<Model> warpedPlanks();

        @Nullable Resource<Model> warpedPressurePlate();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> warpedSlab();

        @Nullable Resource<Model> warpedStairs();

        @Nullable Resource<Model> warpedStem();

        @Nullable Resource<Model> warpedTrapdoor();

        @Nullable Resource<Model> warpedWartBlock();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> waxedChiseledCopper();

        @Nullable Resource<Model> waxedCopperBlock();

        @Nullable Resource<Model> waxedCopperBulb();

        @Nullable Resource<Model> waxedCopperDoor();

        @Nullable Resource<Model> waxedCopperGrate();

        @Nullable Resource<Model> waxedCopperTrapdoor();

        @Nullable Resource<Model> waxedCutCopper();

        @Nullable Resource<Model> waxedCutCopperSlab();

        @Nullable Resource<Model> waxedCutCopperStairs();

        @Nullable Resource<Model> waxedExposedChiseledCopper();

        @Nullable Resource<Model> waxedExposedCopper();

        @Nullable Resource<Model> waxedExposedCopperBulb();

        @Nullable Resource<Model> waxedExposedCopperDoor();

        @Nullable Resource<Model> waxedExposedCopperGrate();

        @Nullable Resource<Model> waxedExposedCopperTrapdoor();

        @Nullable Resource<Model> waxedExposedCutCopper();

        @Nullable Resource<Model> waxedExposedCutCopperSlab();

        @Nullable Resource<Model> waxedExposedCutCopperStairs();

        @Nullable Resource<Model> waxedOxidizedChiseledCopper();

        @Nullable Resource<Model> waxedOxidizedCopper();

        @Nullable Resource<Model> waxedOxidizedCopperBulb();

        @Nullable Resource<Model> waxedOxidizedCopperDoor();

        @Nullable Resource<Model> waxedOxidizedCopperGrate();

        @Nullable Resource<Model> waxedOxidizedCopperTrapdoor();

        @Nullable Resource<Model> waxedOxidizedCutCopper();

        @Nullable Resource<Model> waxedOxidizedCutCopperSlab();

        @Nullable Resource<Model> waxedOxidizedCutCopperStairs();

        @Nullable Resource<Model> waxedWeatheredChiseledCopper();

        @Nullable Resource<Model> waxedWeatheredCopper();

        @Nullable Resource<Model> waxedWeatheredCopperBulb();

        @Nullable Resource<Model> waxedWeatheredCopperDoor();

        @Nullable Resource<Model> waxedWeatheredCopperGrate();

        @Nullable Resource<Model> waxedWeatheredCopperTrapdoor();

        @Nullable Resource<Model> waxedWeatheredCutCopper();

        @Nullable Resource<Model> waxedWeatheredCutCopperSlab();

        @Nullable Resource<Model> waxedWeatheredCutCopperStairs();

        @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> weatheredChiseledCopper();

        @Nullable Resource<Model> weatheredCopper();

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperDoor();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperTrapdoor();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBanner();

        @Nullable Resource<Model> whiteBed();

        @Nullable Resource<Model> whiteBundle();

        @Nullable Resource<Model> whiteBundleOpenBack();

        @Nullable Resource<Model> whiteBundleOpenFront();

        @Nullable Resource<Model> whiteCandle();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteDye();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> windCharge();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> witherSkeletonSkull();

        @Nullable Resource<Model> witherSkeletonSpawnEgg();

        @Nullable Resource<Model> witherSpawnEgg();

        @Nullable Resource<Model> wolfArmor();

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

        @Nullable Resource<Model> yellowBundle();

        @Nullable Resource<Model> yellowBundleOpenBack();

        @Nullable Resource<Model> yellowBundleOpenFront();

        @Nullable Resource<Model> yellowCandle();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

        @Nullable Resource<Model> zoglinSpawnEgg();

        @Nullable Resource<Model> zombieHead();

        @Nullable Resource<Model> zombieHorseSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombieVillagerSpawnEgg();

        @Nullable Resource<Model> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1210Platform.BlockTags {

        @NotNull Feature.Tag batsSpawnableOn();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1210Platform.ItemTags {

        @NotNull Feature.Tag brewingFuel();

        @NotNull Feature.Tag bundles();

        @NotNull Feature.Tag diamondToolMaterials();

        @NotNull Feature.Tag duplicatesAllays();

        @NotNull Feature.Tag furnaceMinecartFuel();

        @NotNull Feature.Tag gazeDisguiseEquipment();

        @NotNull Feature.Tag goldToolMaterials();

        @NotNull Feature.Tag ironToolMaterials();

        @NotNull Feature.Tag mapInvisibilityEquipment();

        @NotNull Feature.Tag netheriteToolMaterials();

        @NotNull Feature.Tag pandaEatsFromGround();

        @NotNull Feature.Tag piglinSafeArmor();

        @NotNull Feature.Tag repairsChainArmor();

        @NotNull Feature.Tag repairsDiamondArmor();

        @NotNull Feature.Tag repairsGoldArmor();

        @NotNull Feature.Tag repairsIronArmor();

        @NotNull Feature.Tag repairsLeatherArmor();

        @NotNull Feature.Tag repairsNetheriteArmor();

        @NotNull Feature.Tag repairsTurtleHelmet();

        @NotNull Feature.Tag repairsWolfArmor();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag villagerPicksUp();

        @NotNull Feature.Tag woodenToolMaterials();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1210Platform.EntityTags {

        @NotNull Feature.Tag boat();

    }

}
