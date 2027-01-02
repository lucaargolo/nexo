package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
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
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1214Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1212Platform.Commands commands();

    @NotNull Minecraft1212Platform.Data data();

    @NotNull Minecraft1212Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft1212Platform.Shaders shaders();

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

        @NotNull Minecraft1212Platform.SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull Minecraft1210Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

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

        @NotNull Minecraft1212Platform.LootsGameplay gameplay();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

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

        @NotNull Minecraft1212Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1205Platform.ImagesMisc misc();

        @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1210Platform.ImagesPainting painting();

        @NotNull ImagesParticle particle();

        @NotNull ImagesTrims trims();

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

        @NotNull Minecraft1212Platform.EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft1210Platform.BiomeTags biome();

        @NotNull Minecraft1210Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1212Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> chiseledResinBricks();

        @NotNull Feature.Identity<BlockBase> closedEyeblossom();

        @NotNull Feature.Identity<BlockBase> openEyeblossom();

        @NotNull Feature.Identity<BlockBase> pottedClosedEyeblossom();

        @NotNull Feature.Identity<BlockBase> pottedOpenEyeblossom();

        @NotNull Feature.Identity<BlockBase> resinBlock();

        @NotNull Feature.Identity<BlockBase> resinBrickSlab();

        @NotNull Feature.Identity<BlockBase> resinBrickStairs();

        @NotNull Feature.Identity<BlockBase> resinBrickWall();

        @NotNull Feature.Identity<BlockBase> resinBricks();

        @NotNull Feature.Identity<BlockBase> resinClump();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1212Platform.Items {

        @NotNull Feature.Identity<ItemBase> chiseledResinBricks();

        @NotNull Feature.Identity<ItemBase> closedEyeblossom();

        @NotNull Feature.Identity<ItemBase> openEyeblossom();

        @NotNull Feature.Identity<ItemBase> resinBlock();

        @NotNull Feature.Identity<ItemBase> resinBrick();

        @NotNull Feature.Identity<ItemBase> resinBrickSlab();

        @NotNull Feature.Identity<ItemBase> resinBrickStairs();

        @NotNull Feature.Identity<ItemBase> resinBrickWall();

        @NotNull Feature.Identity<ItemBase> resinBricks();

        @NotNull Feature.Identity<ItemBase> resinClump();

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
    interface SoundsBlock extends Minecraft1212Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> eyeblossomClose();

        @NotNull Feature.Identity<SoundBase> eyeblossomCloseLong();

        @NotNull Feature.Identity<SoundBase> eyeblossomIdle();

        @NotNull Feature.Identity<SoundBase> eyeblossomOpen();

        @NotNull Feature.Identity<SoundBase> eyeblossomOpenLong();

        @NotNull Feature.Identity<SoundBase> resinBreak();

        @NotNull Feature.Identity<SoundBase> resinFall();

        @NotNull Feature.Identity<SoundBase> resinPlace();

        @NotNull Feature.Identity<SoundBase> resinStep();

        @NotNull Feature.Identity<SoundBase> resinBricksBreak();

        @NotNull Feature.Identity<SoundBase> resinBricksFall();

        @NotNull Feature.Identity<SoundBase> resinBricksHit();

        @NotNull Feature.Identity<SoundBase> resinBricksPlace();

        @NotNull Feature.Identity<SoundBase> resinBricksStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1212Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> creakingTwitch();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1212Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> paleOakLeaves();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1212Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> chiseledResinBricks();

        @NotNull Feature.Identity<LootBase> closedEyeblossom();

        @NotNull Feature.Identity<LootBase> openEyeblossom();

        @NotNull Feature.Identity<LootBase> pottedClosedEyeblossom();

        @NotNull Feature.Identity<LootBase> pottedOpenEyeblossom();

        @NotNull Feature.Identity<LootBase> resinBlock();

        @NotNull Feature.Identity<LootBase> resinBrickSlab();

        @NotNull Feature.Identity<LootBase> resinBrickStairs();

        @NotNull Feature.Identity<LootBase> resinBrickWall();

        @NotNull Feature.Identity<LootBase> resinBricks();

        @NotNull Feature.Identity<LootBase> resinClump();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity {

        @NotNull Feature.Identity<LootBase> allay();

        @NotNull Feature.Identity<LootBase> armadillo();

        @NotNull Feature.Identity<LootBase> armorStand();

        @NotNull Feature.Identity<LootBase> axolotl();

        @NotNull Feature.Identity<LootBase> bat();

        @NotNull Feature.Identity<LootBase> bee();

        @NotNull Feature.Identity<LootBase> blaze();

        @NotNull Feature.Identity<LootBase> bogged();

        @NotNull Feature.Identity<LootBase> breeze();

        @NotNull Feature.Identity<LootBase> camel();

        @NotNull Feature.Identity<LootBase> cat();

        @NotNull Feature.Identity<LootBase> caveSpider();

        @NotNull Feature.Identity<LootBase> chicken();

        @NotNull Feature.Identity<LootBase> cod();

        @NotNull Feature.Identity<LootBase> cow();

        @NotNull Feature.Identity<LootBase> creaking();

        @NotNull Feature.Identity<LootBase> creeper();

        @NotNull Feature.Identity<LootBase> dolphin();

        @NotNull Feature.Identity<LootBase> donkey();

        @NotNull Feature.Identity<LootBase> drowned();

        @NotNull Feature.Identity<LootBase> elderGuardian();

        @NotNull Feature.Identity<LootBase> enderDragon();

        @NotNull Feature.Identity<LootBase> enderman();

        @NotNull Feature.Identity<LootBase> endermite();

        @NotNull Feature.Identity<LootBase> evoker();

        @NotNull Feature.Identity<LootBase> fox();

        @NotNull Feature.Identity<LootBase> frog();

        @NotNull Feature.Identity<LootBase> ghast();

        @NotNull Feature.Identity<LootBase> giant();

        @NotNull Feature.Identity<LootBase> glowSquid();

        @NotNull Feature.Identity<LootBase> goat();

        @NotNull Feature.Identity<LootBase> guardian();

        @NotNull Feature.Identity<LootBase> hoglin();

        @NotNull Feature.Identity<LootBase> horse();

        @NotNull Feature.Identity<LootBase> husk();

        @NotNull Feature.Identity<LootBase> illusioner();

        @NotNull Feature.Identity<LootBase> ironGolem();

        @NotNull Feature.Identity<LootBase> llama();

        @NotNull Feature.Identity<LootBase> magmaCube();

        @NotNull Feature.Identity<LootBase> mooshroom();

        @NotNull Feature.Identity<LootBase> mule();

        @NotNull Feature.Identity<LootBase> ocelot();

        @NotNull Feature.Identity<LootBase> panda();

        @NotNull Feature.Identity<LootBase> parrot();

        @NotNull Feature.Identity<LootBase> phantom();

        @NotNull Feature.Identity<LootBase> pig();

        @NotNull Feature.Identity<LootBase> piglin();

        @NotNull Feature.Identity<LootBase> piglinBrute();

        @NotNull Feature.Identity<LootBase> pillager();

        @NotNull Feature.Identity<LootBase> player();

        @NotNull Feature.Identity<LootBase> polarBear();

        @NotNull Feature.Identity<LootBase> pufferfish();

        @NotNull Feature.Identity<LootBase> rabbit();

        @NotNull Feature.Identity<LootBase> ravager();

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

        @NotNull Feature.Identity<LootBase> sniffer();

        @NotNull Feature.Identity<LootBase> snowGolem();

        @NotNull Feature.Identity<LootBase> spider();

        @NotNull Feature.Identity<LootBase> squid();

        @NotNull Feature.Identity<LootBase> stray();

        @NotNull Feature.Identity<LootBase> strider();

        @NotNull Feature.Identity<LootBase> tadpole();

        @NotNull Feature.Identity<LootBase> traderLlama();

        @NotNull Feature.Identity<LootBase> tropicalFish();

        @NotNull Feature.Identity<LootBase> turtle();

        @NotNull Feature.Identity<LootBase> vex();

        @NotNull Feature.Identity<LootBase> villager();

        @NotNull Feature.Identity<LootBase> vindicator();

        @NotNull Feature.Identity<LootBase> wanderingTrader();

        @NotNull Feature.Identity<LootBase> warden();

        @NotNull Feature.Identity<LootBase> witch();

        @NotNull Feature.Identity<LootBase> wither();

        @NotNull Feature.Identity<LootBase> witherSkeleton();

        @NotNull Feature.Identity<LootBase> wolf();

        @NotNull Feature.Identity<LootBase> zoglin();

        @NotNull Feature.Identity<LootBase> zombie();

        @NotNull Feature.Identity<LootBase> zombieHorse();

        @NotNull Feature.Identity<LootBase> zombieVillager();

        @NotNull Feature.Identity<LootBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft1200Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> paleGarden();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1212Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> flowerPaleGarden();

        @NotNull Feature.Identity<DecorationBase> paleGardenFlowers();

        @NotNull Feature.Identity<DecorationBase> paleMossPatch();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartActive();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged();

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
    interface ImagesBlock extends Minecraft1212Platform.ImagesBlock {

        @Nullable Resource<Image> chiseledResinBricks();

        @Nullable Resource<Image> closedEyeblossom();

        @Nullable Resource<Image> openEyeblossom();

        @Nullable Resource<Image> openEyeblossomEmissive();

        @Nullable Resource<Image> resinBlock();

        @Nullable Resource<Image> resinBricks();

        @Nullable Resource<Image> resinClump();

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

        @Nullable Resource<Image> spritesContainerHorseChestSlots();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundLarge();

        @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundSmall();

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

        @Nullable Resource<Image> spritesContainerSlotPickaxe();

        @Nullable Resource<Image> spritesContainerSlotPotion();

        @Nullable Resource<Image> spritesContainerSlotQuartz();

        @Nullable Resource<Image> spritesContainerSlotRedstoneDust();

        @Nullable Resource<Image> spritesContainerSlotSaddle();

        @Nullable Resource<Image> spritesContainerSlotShield();

        @Nullable Resource<Image> spritesContainerSlotShovel();

        @Nullable Resource<Image> spritesContainerSlotSmithingTemplateArmorTrim();

        @Nullable Resource<Image> spritesContainerSlotSmithingTemplateNetheriteUpgrade();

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

        @Nullable Resource<Image> elytraBroken();

        @Nullable Resource<Image> emerald();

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

        @Nullable Resource<Image> resinBrick();

        @Nullable Resource<Image> resinClump();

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
    interface ImagesParticle extends Minecraft1205Platform.ImagesParticle {

        @Nullable Resource<Image> paleOak0();

        @Nullable Resource<Image> paleOak1();

        @Nullable Resource<Image> paleOak10();

        @Nullable Resource<Image> paleOak11();

        @Nullable Resource<Image> paleOak2();

        @Nullable Resource<Image> paleOak3();

        @Nullable Resource<Image> paleOak4();

        @Nullable Resource<Image> paleOak5();

        @Nullable Resource<Image> paleOak6();

        @Nullable Resource<Image> paleOak7();

        @Nullable Resource<Image> paleOak8();

        @Nullable Resource<Image> paleOak9();

    }

    @ApiStatus.NonExtendable
    interface ImagesTrims extends Minecraft1212Platform.ImagesTrims {

        @Nullable Resource<Image> colorPalettesResin();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1212Platform.ModelsBlock {

        @Nullable Resource<Model> chiseledResinBricks();

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> crossEmissive();

        @Nullable Resource<Model> endGateway();

        @Nullable Resource<Model> flowerPotCrossEmissive();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> pottedClosedEyeblossom();

        @Nullable Resource<Model> pottedOpenEyeblossom();

        @Nullable Resource<Model> resinBlock();

        @Nullable Resource<Model> resinBrickSlab();

        @Nullable Resource<Model> resinBrickSlabTop();

        @Nullable Resource<Model> resinBrickStairs();

        @Nullable Resource<Model> resinBrickStairsInner();

        @Nullable Resource<Model> resinBrickStairsOuter();

        @Nullable Resource<Model> resinBrickWallInventory();

        @Nullable Resource<Model> resinBrickWallPost();

        @Nullable Resource<Model> resinBrickWallSide();

        @Nullable Resource<Model> resinBrickWallSideTall();

        @Nullable Resource<Model> resinBricks();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaChestBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBud();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> amethystShard();

        @Nullable Resource<Model> anglerPotterySherd();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> archerPotterySherd();

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> armsUpPotterySherd();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> axolotlBucket();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> bamboo();

        @Nullable Resource<Model> bambooChestRaft();

        @Nullable Resource<Model> bambooDoor();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooRaft();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> bell();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchChestBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> blackBed();

        @Nullable Resource<Model> blackBundle();

        @Nullable Resource<Model> blackBundleOpenBack();

        @Nullable Resource<Model> blackBundleOpenFront();

        @Nullable Resource<Model> blackCandle();

        @Nullable Resource<Model> blackDye();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> bladePotterySherd();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blueBed();

        @Nullable Resource<Model> blueBundle();

        @Nullable Resource<Model> blueBundleOpenBack();

        @Nullable Resource<Model> blueBundleOpenFront();

        @Nullable Resource<Model> blueCandle();

        @Nullable Resource<Model> blueDye();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bordureIndentedBannerPattern();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> breezeRod();

        @Nullable Resource<Model> brewerPotterySherd();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brownBed();

        @Nullable Resource<Model> brownBundle();

        @Nullable Resource<Model> brownBundleOpenBack();

        @Nullable Resource<Model> brownBundleOpenFront();

        @Nullable Resource<Model> brownCandle();

        @Nullable Resource<Model> brownDye();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> bundle();

        @Nullable Resource<Model> bundleOpenBack();

        @Nullable Resource<Model> bundleOpenFront();

        @Nullable Resource<Model> burnPotterySherd();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> candle();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> chain();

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

        @Nullable Resource<Model> chainmailBootsResinTrim();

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

        @Nullable Resource<Model> chainmailChestplateResinTrim();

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

        @Nullable Resource<Model> chainmailHelmetResinTrim();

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

        @Nullable Resource<Model> chainmailLeggingsResinTrim();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> cherryBoat();

        @Nullable Resource<Model> cherryChestBoat();

        @Nullable Resource<Model> cherryDoor();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock00();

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

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaBeans();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> codBucket();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> comparator();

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

        @Nullable Resource<Model> compass16();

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

        @Nullable Resource<Model> copperDoor();

        @Nullable Resource<Model> copperIngot();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> creeperBannerPattern();

        @Nullable Resource<Model> crimsonDoor();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crossbow();

        @Nullable Resource<Model> crossbowArrow();

        @Nullable Resource<Model> crossbowFirework();

        @Nullable Resource<Model> crossbowPulling0();

        @Nullable Resource<Model> crossbowPulling1();

        @Nullable Resource<Model> crossbowPulling2();

        @Nullable Resource<Model> cyanBed();

        @Nullable Resource<Model> cyanBundle();

        @Nullable Resource<Model> cyanBundleOpenBack();

        @Nullable Resource<Model> cyanBundleOpenFront();

        @Nullable Resource<Model> cyanCandle();

        @Nullable Resource<Model> cyanDye();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> dangerPotterySherd();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakChestBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondBootsAmethystTrim();

        @Nullable Resource<Model> diamondBootsCopperTrim();

        @Nullable Resource<Model> diamondBootsDiamondTrim();

        @Nullable Resource<Model> diamondBootsEmeraldTrim();

        @Nullable Resource<Model> diamondBootsGoldTrim();

        @Nullable Resource<Model> diamondBootsIronTrim();

        @Nullable Resource<Model> diamondBootsLapisTrim();

        @Nullable Resource<Model> diamondBootsNetheriteTrim();

        @Nullable Resource<Model> diamondBootsQuartzTrim();

        @Nullable Resource<Model> diamondBootsRedstoneTrim();

        @Nullable Resource<Model> diamondBootsResinTrim();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondChestplateAmethystTrim();

        @Nullable Resource<Model> diamondChestplateCopperTrim();

        @Nullable Resource<Model> diamondChestplateDiamondTrim();

        @Nullable Resource<Model> diamondChestplateEmeraldTrim();

        @Nullable Resource<Model> diamondChestplateGoldTrim();

        @Nullable Resource<Model> diamondChestplateIronTrim();

        @Nullable Resource<Model> diamondChestplateLapisTrim();

        @Nullable Resource<Model> diamondChestplateNetheriteTrim();

        @Nullable Resource<Model> diamondChestplateQuartzTrim();

        @Nullable Resource<Model> diamondChestplateRedstoneTrim();

        @Nullable Resource<Model> diamondChestplateResinTrim();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHelmetAmethystTrim();

        @Nullable Resource<Model> diamondHelmetCopperTrim();

        @Nullable Resource<Model> diamondHelmetDiamondTrim();

        @Nullable Resource<Model> diamondHelmetEmeraldTrim();

        @Nullable Resource<Model> diamondHelmetGoldTrim();

        @Nullable Resource<Model> diamondHelmetIronTrim();

        @Nullable Resource<Model> diamondHelmetLapisTrim();

        @Nullable Resource<Model> diamondHelmetNetheriteTrim();

        @Nullable Resource<Model> diamondHelmetQuartzTrim();

        @Nullable Resource<Model> diamondHelmetRedstoneTrim();

        @Nullable Resource<Model> diamondHelmetResinTrim();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondLeggingsAmethystTrim();

        @Nullable Resource<Model> diamondLeggingsCopperTrim();

        @Nullable Resource<Model> diamondLeggingsDiamondTrim();

        @Nullable Resource<Model> diamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> diamondLeggingsGoldTrim();

        @Nullable Resource<Model> diamondLeggingsIronTrim();

        @Nullable Resource<Model> diamondLeggingsLapisTrim();

        @Nullable Resource<Model> diamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> diamondLeggingsQuartzTrim();

        @Nullable Resource<Model> diamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> diamondLeggingsResinTrim();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> discFragment5();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> echoShard();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> elytraBroken();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantedGoldenApple();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> explorerPotterySherd();

        @Nullable Resource<Model> exposedCopperDoor();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fieldMasonedBannerPattern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> flowBannerPattern();

        @Nullable Resource<Model> flowPotterySherd();

        @Nullable Resource<Model> flowerBannerPattern();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> friendPotterySherd();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> globeBannerPattern();

        @Nullable Resource<Model> glowBerries();

        @Nullable Resource<Model> glowInkSac();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goatHorn();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenBootsAmethystTrim();

        @Nullable Resource<Model> goldenBootsCopperTrim();

        @Nullable Resource<Model> goldenBootsDiamondTrim();

        @Nullable Resource<Model> goldenBootsEmeraldTrim();

        @Nullable Resource<Model> goldenBootsGoldTrim();

        @Nullable Resource<Model> goldenBootsIronTrim();

        @Nullable Resource<Model> goldenBootsLapisTrim();

        @Nullable Resource<Model> goldenBootsNetheriteTrim();

        @Nullable Resource<Model> goldenBootsQuartzTrim();

        @Nullable Resource<Model> goldenBootsRedstoneTrim();

        @Nullable Resource<Model> goldenBootsResinTrim();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenChestplateAmethystTrim();

        @Nullable Resource<Model> goldenChestplateCopperTrim();

        @Nullable Resource<Model> goldenChestplateDiamondTrim();

        @Nullable Resource<Model> goldenChestplateEmeraldTrim();

        @Nullable Resource<Model> goldenChestplateGoldTrim();

        @Nullable Resource<Model> goldenChestplateIronTrim();

        @Nullable Resource<Model> goldenChestplateLapisTrim();

        @Nullable Resource<Model> goldenChestplateNetheriteTrim();

        @Nullable Resource<Model> goldenChestplateQuartzTrim();

        @Nullable Resource<Model> goldenChestplateRedstoneTrim();

        @Nullable Resource<Model> goldenChestplateResinTrim();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHelmetAmethystTrim();

        @Nullable Resource<Model> goldenHelmetCopperTrim();

        @Nullable Resource<Model> goldenHelmetDiamondTrim();

        @Nullable Resource<Model> goldenHelmetEmeraldTrim();

        @Nullable Resource<Model> goldenHelmetGoldTrim();

        @Nullable Resource<Model> goldenHelmetIronTrim();

        @Nullable Resource<Model> goldenHelmetLapisTrim();

        @Nullable Resource<Model> goldenHelmetNetheriteTrim();

        @Nullable Resource<Model> goldenHelmetQuartzTrim();

        @Nullable Resource<Model> goldenHelmetRedstoneTrim();

        @Nullable Resource<Model> goldenHelmetResinTrim();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenLeggingsAmethystTrim();

        @Nullable Resource<Model> goldenLeggingsCopperTrim();

        @Nullable Resource<Model> goldenLeggingsDiamondTrim();

        @Nullable Resource<Model> goldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> goldenLeggingsGoldTrim();

        @Nullable Resource<Model> goldenLeggingsIronTrim();

        @Nullable Resource<Model> goldenLeggingsLapisTrim();

        @Nullable Resource<Model> goldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> goldenLeggingsQuartzTrim();

        @Nullable Resource<Model> goldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> goldenLeggingsResinTrim();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> grayBed();

        @Nullable Resource<Model> grayBundle();

        @Nullable Resource<Model> grayBundleOpenBack();

        @Nullable Resource<Model> grayBundleOpenFront();

        @Nullable Resource<Model> grayCandle();

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenBed();

        @Nullable Resource<Model> greenBundle();

        @Nullable Resource<Model> greenBundleOpenBack();

        @Nullable Resource<Model> greenBundleOpenFront();

        @Nullable Resource<Model> greenCandle();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> gusterBannerPattern();

        @Nullable Resource<Model> gusterPotterySherd();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldMace();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heartPotterySherd();

        @Nullable Resource<Model> heartbreakPotterySherd();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> howlPotterySherd();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironBootsAmethystTrim();

        @Nullable Resource<Model> ironBootsCopperTrim();

        @Nullable Resource<Model> ironBootsDiamondTrim();

        @Nullable Resource<Model> ironBootsEmeraldTrim();

        @Nullable Resource<Model> ironBootsGoldTrim();

        @Nullable Resource<Model> ironBootsIronTrim();

        @Nullable Resource<Model> ironBootsLapisTrim();

        @Nullable Resource<Model> ironBootsNetheriteTrim();

        @Nullable Resource<Model> ironBootsQuartzTrim();

        @Nullable Resource<Model> ironBootsRedstoneTrim();

        @Nullable Resource<Model> ironBootsResinTrim();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironChestplateAmethystTrim();

        @Nullable Resource<Model> ironChestplateCopperTrim();

        @Nullable Resource<Model> ironChestplateDiamondTrim();

        @Nullable Resource<Model> ironChestplateEmeraldTrim();

        @Nullable Resource<Model> ironChestplateGoldTrim();

        @Nullable Resource<Model> ironChestplateIronTrim();

        @Nullable Resource<Model> ironChestplateLapisTrim();

        @Nullable Resource<Model> ironChestplateNetheriteTrim();

        @Nullable Resource<Model> ironChestplateQuartzTrim();

        @Nullable Resource<Model> ironChestplateRedstoneTrim();

        @Nullable Resource<Model> ironChestplateResinTrim();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHelmetAmethystTrim();

        @Nullable Resource<Model> ironHelmetCopperTrim();

        @Nullable Resource<Model> ironHelmetDiamondTrim();

        @Nullable Resource<Model> ironHelmetEmeraldTrim();

        @Nullable Resource<Model> ironHelmetGoldTrim();

        @Nullable Resource<Model> ironHelmetIronTrim();

        @Nullable Resource<Model> ironHelmetLapisTrim();

        @Nullable Resource<Model> ironHelmetNetheriteTrim();

        @Nullable Resource<Model> ironHelmetQuartzTrim();

        @Nullable Resource<Model> ironHelmetRedstoneTrim();

        @Nullable Resource<Model> ironHelmetResinTrim();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironLeggingsAmethystTrim();

        @Nullable Resource<Model> ironLeggingsCopperTrim();

        @Nullable Resource<Model> ironLeggingsDiamondTrim();

        @Nullable Resource<Model> ironLeggingsEmeraldTrim();

        @Nullable Resource<Model> ironLeggingsGoldTrim();

        @Nullable Resource<Model> ironLeggingsIronTrim();

        @Nullable Resource<Model> ironLeggingsLapisTrim();

        @Nullable Resource<Model> ironLeggingsNetheriteTrim();

        @Nullable Resource<Model> ironLeggingsQuartzTrim();

        @Nullable Resource<Model> ironLeggingsRedstoneTrim();

        @Nullable Resource<Model> ironLeggingsResinTrim();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleChestBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lapisLazuli();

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

        @Nullable Resource<Model> leatherBootsResinTrim();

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

        @Nullable Resource<Model> leatherChestplateResinTrim();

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

        @Nullable Resource<Model> leatherHelmetResinTrim();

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

        @Nullable Resource<Model> leatherLeggingsResinTrim();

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

        @Nullable Resource<Model> lightBlueBed();

        @Nullable Resource<Model> lightBlueBundle();

        @Nullable Resource<Model> lightBlueBundleOpenBack();

        @Nullable Resource<Model> lightBlueBundleOpenFront();

        @Nullable Resource<Model> lightBlueCandle();

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayBed();

        @Nullable Resource<Model> lightGrayBundle();

        @Nullable Resource<Model> lightGrayBundleOpenBack();

        @Nullable Resource<Model> lightGrayBundleOpenFront();

        @Nullable Resource<Model> lightGrayCandle();

        @Nullable Resource<Model> lightGrayDye();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBed();

        @Nullable Resource<Model> limeBundle();

        @Nullable Resource<Model> limeBundleOpenBack();

        @Nullable Resource<Model> limeBundleOpenFront();

        @Nullable Resource<Model> limeCandle();

        @Nullable Resource<Model> limeDye();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> lingeringPotion();

        @Nullable Resource<Model> mace();

        @Nullable Resource<Model> magentaBed();

        @Nullable Resource<Model> magentaBundle();

        @Nullable Resource<Model> magentaBundleOpenBack();

        @Nullable Resource<Model> magentaBundleOpenFront();

        @Nullable Resource<Model> magentaCandle();

        @Nullable Resource<Model> magentaDye();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> mangroveBoat();

        @Nullable Resource<Model> mangroveChestBoat();

        @Nullable Resource<Model> mangroveDoor();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> minerPotterySherd();

        @Nullable Resource<Model> mojangBannerPattern();

        @Nullable Resource<Model> mournerPotterySherd();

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

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> nautilusShell();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netheriteAxe();

        @Nullable Resource<Model> netheriteBoots();

        @Nullable Resource<Model> netheriteBootsAmethystTrim();

        @Nullable Resource<Model> netheriteBootsCopperTrim();

        @Nullable Resource<Model> netheriteBootsDiamondTrim();

        @Nullable Resource<Model> netheriteBootsEmeraldTrim();

        @Nullable Resource<Model> netheriteBootsGoldTrim();

        @Nullable Resource<Model> netheriteBootsIronTrim();

        @Nullable Resource<Model> netheriteBootsLapisTrim();

        @Nullable Resource<Model> netheriteBootsNetheriteTrim();

        @Nullable Resource<Model> netheriteBootsQuartzTrim();

        @Nullable Resource<Model> netheriteBootsRedstoneTrim();

        @Nullable Resource<Model> netheriteBootsResinTrim();

        @Nullable Resource<Model> netheriteChestplate();

        @Nullable Resource<Model> netheriteChestplateAmethystTrim();

        @Nullable Resource<Model> netheriteChestplateCopperTrim();

        @Nullable Resource<Model> netheriteChestplateDiamondTrim();

        @Nullable Resource<Model> netheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> netheriteChestplateGoldTrim();

        @Nullable Resource<Model> netheriteChestplateIronTrim();

        @Nullable Resource<Model> netheriteChestplateLapisTrim();

        @Nullable Resource<Model> netheriteChestplateNetheriteTrim();

        @Nullable Resource<Model> netheriteChestplateQuartzTrim();

        @Nullable Resource<Model> netheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> netheriteChestplateResinTrim();

        @Nullable Resource<Model> netheriteHelmet();

        @Nullable Resource<Model> netheriteHelmetAmethystTrim();

        @Nullable Resource<Model> netheriteHelmetCopperTrim();

        @Nullable Resource<Model> netheriteHelmetDiamondTrim();

        @Nullable Resource<Model> netheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> netheriteHelmetGoldTrim();

        @Nullable Resource<Model> netheriteHelmetIronTrim();

        @Nullable Resource<Model> netheriteHelmetLapisTrim();

        @Nullable Resource<Model> netheriteHelmetNetheriteTrim();

        @Nullable Resource<Model> netheriteHelmetQuartzTrim();

        @Nullable Resource<Model> netheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> netheriteHelmetResinTrim();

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

        @Nullable Resource<Model> netheriteLeggingsNetheriteTrim();

        @Nullable Resource<Model> netheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> netheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> netheriteLeggingsResinTrim();

        @Nullable Resource<Model> netheritePickaxe();

        @Nullable Resource<Model> netheriteScrap();

        @Nullable Resource<Model> netheriteShovel();

        @Nullable Resource<Model> netheriteSword();

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakChestBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBed();

        @Nullable Resource<Model> orangeBundle();

        @Nullable Resource<Model> orangeBundleOpenBack();

        @Nullable Resource<Model> orangeBundleOpenFront();

        @Nullable Resource<Model> orangeCandle();

        @Nullable Resource<Model> orangeDye();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedCopperDoor();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleOakBoat();

        @Nullable Resource<Model> paleOakChestBoat();

        @Nullable Resource<Model> paleOakDoor();

        @Nullable Resource<Model> paleOakHangingSign();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakSign();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> piglinBannerPattern();

        @Nullable Resource<Model> pinkBed();

        @Nullable Resource<Model> pinkBundle();

        @Nullable Resource<Model> pinkBundleOpenBack();

        @Nullable Resource<Model> pinkBundleOpenFront();

        @Nullable Resource<Model> pinkCandle();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> powderSnowBucket();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prizePotterySherd();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBed();

        @Nullable Resource<Model> purpleBundle();

        @Nullable Resource<Model> purpleBundleOpenBack();

        @Nullable Resource<Model> purpleBundleOpenFront();

        @Nullable Resource<Model> purpleCandle();

        @Nullable Resource<Model> purpleDye();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> rawCopper();

        @Nullable Resource<Model> rawGold();

        @Nullable Resource<Model> rawIron();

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

        @Nullable Resource<Model> recoveryCompass16();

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

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redBundle();

        @Nullable Resource<Model> redBundleOpenBack();

        @Nullable Resource<Model> redBundleOpenFront();

        @Nullable Resource<Model> redCandle();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> resinBrick();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> scrapePotterySherd();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Model> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Model> sheafPotterySherd();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> shelterPotterySherd();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> skullBannerPattern();

        @Nullable Resource<Model> skullPotterySherd();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleaf();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snortPotterySherd();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceChestBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spyglass();

        @Nullable Resource<Model> spyglassInHand();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> suspiciousStew();

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateBundleOpenBack();

        @Nullable Resource<Model> templateBundleOpenFront();

        @Nullable Resource<Model> templateChest();

        @Nullable Resource<Model> templateMusicDisc();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> templateSpawnEgg();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> tootingGoatHorn();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialKey();

        @Nullable Resource<Model> trident();

        @Nullable Resource<Model> tridentInHand();

        @Nullable Resource<Model> tridentThrowing();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tropicalFish();

        @Nullable Resource<Model> tropicalFishBucket();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralFan();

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

        @Nullable Resource<Model> turtleHelmetResinTrim();

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> warpedDoor();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedFungusOnAStick();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> weatheredCopperDoor();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBed();

        @Nullable Resource<Model> whiteBundle();

        @Nullable Resource<Model> whiteBundleOpenBack();

        @Nullable Resource<Model> whiteBundleOpenFront();

        @Nullable Resource<Model> whiteCandle();

        @Nullable Resource<Model> whiteDye();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> windCharge();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> wolfArmor();

        @Nullable Resource<Model> wolfArmorDyed();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowBed();

        @Nullable Resource<Model> yellowBundle();

        @Nullable Resource<Model> yellowBundleOpenBack();

        @Nullable Resource<Model> yellowBundleOpenFront();

        @Nullable Resource<Model> yellowCandle();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlassPane();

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

        @NotNull Feature.Tag bambooPlantableOn();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag batsSpawnableOn();

        @NotNull Feature.Tag beaconBaseBlocks();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeAttractive();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag bigDripleafPlaceable();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelSandStepSoundBlocks();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag ceilingHangingSigns();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag climbable();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag combinationStepSoundBlocks();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag concretePowder();

        @NotNull Feature.Tag convertableToMud();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag crystalSoundBlocks();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag deadBushMayPlaceOn();

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag emeraldOres();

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

        @NotNull Feature.Tag foxesSpawnableOn();

        @NotNull Feature.Tag frogPreferJumpTo();

        @NotNull Feature.Tag frogsSpawnableOn();

        @NotNull Feature.Tag geodeInvalidBlocks();

        @NotNull Feature.Tag goatsSpawnableOn();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag guardedByPiglins();

        @NotNull Feature.Tag hoglinRepellents();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag impermeable();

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

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag lavaPoolStoneCannotReplace();

        @NotNull Feature.Tag leaves();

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

        @NotNull Feature.Tag mossReplaceable();

        @NotNull Feature.Tag mushroomGrowBlock();

        @NotNull Feature.Tag needsDiamondTool();

        @NotNull Feature.Tag needsIronTool();

        @NotNull Feature.Tag needsStoneTool();

        @NotNull Feature.Tag netherCarverReplaceables();

        @NotNull Feature.Tag nylium();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag occludesVibrationSignals();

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

        @NotNull Feature.Tag rabbitsSpawnableOn();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag replaceable();

        @NotNull Feature.Tag replaceableByTrees();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallDripleafPlaceable();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snapsGoatHorn();

        @NotNull Feature.Tag snifferDiggableBlock();

        @NotNull Feature.Tag snifferEggHatchBoost();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag snowLayerCanSurviveOn();

        @NotNull Feature.Tag snowLayerCannotSurviveOn();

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

        @NotNull Feature.Tag swordEfficient();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trailRuinsReplaceable();

        @NotNull Feature.Tag trapdoors();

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

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeFood();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag bookshelfBooks();

        @NotNull Feature.Tag breaksDecoratedPots();

        @NotNull Feature.Tag brewingFuel();

        @NotNull Feature.Tag bundles();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelFood();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag catFood();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag chestArmor();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag chickenFood();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag copperOres();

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

        @NotNull Feature.Tag dyeable();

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

        @NotNull Feature.Tag enchantableMace();

        @NotNull Feature.Tag enchantableMining();

        @NotNull Feature.Tag enchantableMiningLoot();

        @NotNull Feature.Tag enchantableSharpWeapon();

        @NotNull Feature.Tag enchantableSword();

        @NotNull Feature.Tag enchantableTrident();

        @NotNull Feature.Tag enchantableVanishing();

        @NotNull Feature.Tag enchantableWeapon();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag footArmor();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag furnaceMinecartFuel();

        @NotNull Feature.Tag gazeDisguiseEquipment();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag goldToolMaterials();

        @NotNull Feature.Tag hangingSigns();

        @NotNull Feature.Tag headArmor();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag hoglinFood();

        @NotNull Feature.Tag horseFood();

        @NotNull Feature.Tag horseTemptItems();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag ironToolMaterials();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag legArmor();

        @NotNull Feature.Tag llamaFood();

        @NotNull Feature.Tag llamaTemptItems();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mapInvisibilityEquipment();

        @NotNull Feature.Tag meat();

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

        @NotNull Feature.Tag repairsDiamondArmor();

        @NotNull Feature.Tag repairsGoldArmor();

        @NotNull Feature.Tag repairsIronArmor();

        @NotNull Feature.Tag repairsLeatherArmor();

        @NotNull Feature.Tag repairsNetheriteArmor();

        @NotNull Feature.Tag repairsTurtleHelmet();

        @NotNull Feature.Tag repairsWolfArmor();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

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

        @NotNull Feature.Tag wolfFood();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenToolMaterials();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

    }

}
