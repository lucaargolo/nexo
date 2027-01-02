package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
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
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft2640Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft2630Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft2630Platform.Commands commands();

    @NotNull Data data();

    @NotNull Minecraft2620Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft2610Platform.Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull SoundsEvent event();

        @NotNull Minecraft2620Platform.SoundsItem item();

        @NotNull Minecraft2620Platform.SoundsMusic music();

        @NotNull SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull Minecraft1219Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull Minecraft2630Platform.LootsBarrels barrels();

        @NotNull LootsBlock block();

        @NotNull Minecraft1219Platform.LootsBrush brush();

        @NotNull Minecraft1219Platform.LootsCarve carve();

        @NotNull Minecraft1219Platform.LootsChargedCreeper chargedCreeper();

        @NotNull Minecraft2630Platform.LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull Minecraft1219Platform.LootsGameplay gameplay();

        @NotNull Minecraft1219Platform.LootsHarvest harvest();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

        @NotNull Minecraft1205Platform.LootsSpawner spawner();

        @NotNull Minecraft2630Platform.LootsTill till();

    }

    @ApiStatus.NonExtendable
    interface Properties {

        @NotNull PropertiesBlock block();

        @NotNull PropertiesFluid fluid();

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

        @NotNull ImagesItem item();

        @NotNull Minecraft2630Platform.ImagesMap map();

        @NotNull Minecraft1219Platform.ImagesMisc misc();

        @NotNull ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

        @NotNull Minecraft2630Platform.ImagesPalettes palettes();

        @NotNull ImagesParticle particle();

        @NotNull Minecraft2630Platform.ImagesTrims trims();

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

        @NotNull Minecraft2630Platform.RecipeTags recipe();

        @NotNull BiomeTags biome();

        @NotNull Minecraft2630Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull Minecraft1130Platform.ColorsDye dye();

        @NotNull Minecraft1130Platform.ColorsFirework firework();

        @NotNull Minecraft1170Platform.ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft2630Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> brittleIce();

        @NotNull Feature.Identity<BlockBase> calcitePillar();

        @NotNull Feature.Identity<BlockBase> calciteSlab();

        @NotNull Feature.Identity<BlockBase> calciteStairs();

        @NotNull Feature.Identity<BlockBase> calciteWall();

        @NotNull Feature.Identity<BlockBase> chiseledPackedIce();

        @NotNull Feature.Identity<BlockBase> chiseledSoulshale();

        @NotNull Feature.Identity<BlockBase> iceCrystal();

        @NotNull Feature.Identity<BlockBase> icicle();

        @NotNull Feature.Identity<BlockBase> packedIceBrickSlab();

        @NotNull Feature.Identity<BlockBase> packedIceBrickStairs();

        @NotNull Feature.Identity<BlockBase> packedIceBrickWall();

        @NotNull Feature.Identity<BlockBase> packedIceBricks();

        @NotNull Feature.Identity<BlockBase> polishedCalcite();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickSlab();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickStairs();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBrickWall();

        @NotNull Feature.Identity<BlockBase> polishedCalciteBricks();

        @NotNull Feature.Identity<BlockBase> polishedCalciteSlab();

        @NotNull Feature.Identity<BlockBase> polishedCalciteStairs();

        @NotNull Feature.Identity<BlockBase> polishedCalciteWall();

        @NotNull Feature.Identity<BlockBase> snowBrickSlab();

        @NotNull Feature.Identity<BlockBase> snowBrickStairs();

        @NotNull Feature.Identity<BlockBase> snowBrickWall();

        @NotNull Feature.Identity<BlockBase> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft2630Platform.Items {

        @NotNull Feature.Identity<ItemBase> brittleIce();

        @NotNull Feature.Identity<ItemBase> calcitePillar();

        @NotNull Feature.Identity<ItemBase> calciteSlab();

        @NotNull Feature.Identity<ItemBase> calciteStairs();

        @NotNull Feature.Identity<ItemBase> calciteWall();

        @NotNull Feature.Identity<ItemBase> chiseledPackedIce();

        @NotNull Feature.Identity<ItemBase> chiseledSoulshale();

        @NotNull Feature.Identity<ItemBase> frostbiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> iceBall();

        @NotNull Feature.Identity<ItemBase> iceCrystal();

        @NotNull Feature.Identity<ItemBase> icicle();

        @NotNull Feature.Identity<ItemBase> musicDiscFlurry();

        @NotNull Feature.Identity<ItemBase> packedIceBrickSlab();

        @NotNull Feature.Identity<ItemBase> packedIceBrickStairs();

        @NotNull Feature.Identity<ItemBase> packedIceBrickWall();

        @NotNull Feature.Identity<ItemBase> packedIceBricks();

        @NotNull Feature.Identity<ItemBase> polishedCalcite();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickSlab();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickStairs();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBrickWall();

        @NotNull Feature.Identity<ItemBase> polishedCalciteBricks();

        @NotNull Feature.Identity<ItemBase> polishedCalciteSlab();

        @NotNull Feature.Identity<ItemBase> polishedCalciteStairs();

        @NotNull Feature.Identity<ItemBase> polishedCalciteWall();

        @NotNull Feature.Identity<ItemBase> snowBrickSlab();

        @NotNull Feature.Identity<ItemBase> snowBrickStairs();

        @NotNull Feature.Identity<ItemBase> snowBrickWall();

        @NotNull Feature.Identity<ItemBase> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface Fluids {

        @NotNull Feature.Identity<FluidBase> empty();

        @NotNull Feature.Identity<FluidBase> lava();

        @NotNull Feature.Identity<FluidBase> water();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft2630Platform.Entities {

        @NotNull Feature.Identity<EntityBase> frostbite();

        @NotNull Feature.Identity<EntityBase> iceBall();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft2630Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> blueIceBreak();

        @NotNull Feature.Identity<SoundBase> blueIceFall();

        @NotNull Feature.Identity<SoundBase> blueIceHit();

        @NotNull Feature.Identity<SoundBase> blueIcePlace();

        @NotNull Feature.Identity<SoundBase> blueIceStep();

        @NotNull Feature.Identity<SoundBase> brittleIceBreak();

        @NotNull Feature.Identity<SoundBase> brittleIceCrack();

        @NotNull Feature.Identity<SoundBase> brittleIceFall();

        @NotNull Feature.Identity<SoundBase> brittleIceHit();

        @NotNull Feature.Identity<SoundBase> brittleIcePlace();

        @NotNull Feature.Identity<SoundBase> brittleIceStep();

        @NotNull Feature.Identity<SoundBase> chiseledSoulshaleBreak();

        @NotNull Feature.Identity<SoundBase> chiseledSoulshaleFall();

        @NotNull Feature.Identity<SoundBase> chiseledSoulshaleHit();

        @NotNull Feature.Identity<SoundBase> chiseledSoulshalePlace();

        @NotNull Feature.Identity<SoundBase> chiseledSoulshaleStep();

        @NotNull Feature.Identity<SoundBase> frostedIceBreak();

        @NotNull Feature.Identity<SoundBase> frostedIceFall();

        @NotNull Feature.Identity<SoundBase> frostedIceHit();

        @NotNull Feature.Identity<SoundBase> frostedIcePlace();

        @NotNull Feature.Identity<SoundBase> frostedIceStep();

        @NotNull Feature.Identity<SoundBase> iceAmbient();

        @NotNull Feature.Identity<SoundBase> iceBreak();

        @NotNull Feature.Identity<SoundBase> iceFall();

        @NotNull Feature.Identity<SoundBase> iceHit();

        @NotNull Feature.Identity<SoundBase> icePlace();

        @NotNull Feature.Identity<SoundBase> iceStep();

        @NotNull Feature.Identity<SoundBase> iceCrystalAmbient();

        @NotNull Feature.Identity<SoundBase> iceCrystalBreak();

        @NotNull Feature.Identity<SoundBase> iceCrystalFall();

        @NotNull Feature.Identity<SoundBase> iceCrystalHit();

        @NotNull Feature.Identity<SoundBase> iceCrystalPlace();

        @NotNull Feature.Identity<SoundBase> iceCrystalStep();

        @NotNull Feature.Identity<SoundBase> icicleBreak();

        @NotNull Feature.Identity<SoundBase> icicleFall();

        @NotNull Feature.Identity<SoundBase> icicleHit();

        @NotNull Feature.Identity<SoundBase> icicleLand();

        @NotNull Feature.Identity<SoundBase> iciclePlace();

        @NotNull Feature.Identity<SoundBase> icicleStep();

        @NotNull Feature.Identity<SoundBase> packedIceBreak();

        @NotNull Feature.Identity<SoundBase> packedIceFall();

        @NotNull Feature.Identity<SoundBase> packedIceHit();

        @NotNull Feature.Identity<SoundBase> packedIcePlace();

        @NotNull Feature.Identity<SoundBase> packedIceStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft2630Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> chickenPickyStep();

        @NotNull Feature.Identity<SoundBase> drownedConvertedToZombie();

        @NotNull Feature.Identity<SoundBase> frostbiteAmbient();

        @NotNull Feature.Identity<SoundBase> frostbiteConvertedToZombie();

        @NotNull Feature.Identity<SoundBase> frostbiteDeath();

        @NotNull Feature.Identity<SoundBase> frostbiteHurt();

        @NotNull Feature.Identity<SoundBase> frostbiteStep();

        @NotNull Feature.Identity<SoundBase> frostbiteThrow();

        @NotNull Feature.Identity<SoundBase> iceBallBreak();

        @NotNull Feature.Identity<SoundBase> iceBallThrow();

        @NotNull Feature.Identity<SoundBase> parrotImitateFrostbite();

        @NotNull Feature.Identity<SoundBase> zombieConvertedToFrostbite();

        @NotNull Feature.Identity<SoundBase> zombieNautilusRiding();

    }

    @ApiStatus.NonExtendable
    interface SoundsEvent extends Minecraft1205Platform.SoundsEvent {

        @NotNull Feature.Identity<SoundBase> mobEffectFreezing();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc extends Minecraft2620Platform.SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> flurry();

    }

    @ApiStatus.NonExtendable
    interface Particles {

        @NotNull Feature.Identity<ParticleBase> angryVillager();

        @NotNull Feature.Identity<ParticleBase> ash();

        @NotNull Feature.Identity<ParticleBase> block();

        @NotNull Feature.Identity<ParticleBase> blockCrumble();

        @NotNull Feature.Identity<ParticleBase> blockMarker();

        @NotNull Feature.Identity<ParticleBase> bubble();

        @NotNull Feature.Identity<ParticleBase> bubbleColumnUp();

        @NotNull Feature.Identity<ParticleBase> bubblePop();

        @NotNull Feature.Identity<ParticleBase> campfireCosySmoke();

        @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke();

        @NotNull Feature.Identity<ParticleBase> cherryLeaves();

        @NotNull Feature.Identity<ParticleBase> cloud();

        @NotNull Feature.Identity<ParticleBase> composter();

        @NotNull Feature.Identity<ParticleBase> copperFireFlame();

        @NotNull Feature.Identity<ParticleBase> crimsonSpore();

        @NotNull Feature.Identity<ParticleBase> crit();

        @NotNull Feature.Identity<ParticleBase> currentDown();

        @NotNull Feature.Identity<ParticleBase> damageIndicator();

        @NotNull Feature.Identity<ParticleBase> dolphin();

        @NotNull Feature.Identity<ParticleBase> dragonBreath();

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> drippingHoney();

        @NotNull Feature.Identity<ParticleBase> drippingLava();

        @NotNull Feature.Identity<ParticleBase> drippingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> drippingWater();

        @NotNull Feature.Identity<ParticleBase> dust();

        @NotNull Feature.Identity<ParticleBase> dustColorTransition();

        @NotNull Feature.Identity<ParticleBase> dustPillar();

        @NotNull Feature.Identity<ParticleBase> dustPlume();

        @NotNull Feature.Identity<ParticleBase> effect();

        @NotNull Feature.Identity<ParticleBase> eggCrack();

        @NotNull Feature.Identity<ParticleBase> elderGuardian();

        @NotNull Feature.Identity<ParticleBase> electricSpark();

        @NotNull Feature.Identity<ParticleBase> enchant();

        @NotNull Feature.Identity<ParticleBase> enchantedHit();

        @NotNull Feature.Identity<ParticleBase> endRod();

        @NotNull Feature.Identity<ParticleBase> entityEffect();

        @NotNull Feature.Identity<ParticleBase> explosion();

        @NotNull Feature.Identity<ParticleBase> explosionEmitter();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava();

        @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater();

        @NotNull Feature.Identity<ParticleBase> fallingDust();

        @NotNull Feature.Identity<ParticleBase> fallingHoney();

        @NotNull Feature.Identity<ParticleBase> fallingLava();

        @NotNull Feature.Identity<ParticleBase> fallingNectar();

        @NotNull Feature.Identity<ParticleBase> fallingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom();

        @NotNull Feature.Identity<ParticleBase> fallingWater();

        @NotNull Feature.Identity<ParticleBase> firefly();

        @NotNull Feature.Identity<ParticleBase> firework();

        @NotNull Feature.Identity<ParticleBase> fishing();

        @NotNull Feature.Identity<ParticleBase> flame();

        @NotNull Feature.Identity<ParticleBase> flash();

        @NotNull Feature.Identity<ParticleBase> freezing();

        @NotNull Feature.Identity<ParticleBase> geyser();

        @NotNull Feature.Identity<ParticleBase> geyserBase();

        @NotNull Feature.Identity<ParticleBase> geyserPlume();

        @NotNull Feature.Identity<ParticleBase> geyserPoof();

        @NotNull Feature.Identity<ParticleBase> glow();

        @NotNull Feature.Identity<ParticleBase> glowSquidInk();

        @NotNull Feature.Identity<ParticleBase> gust();

        @NotNull Feature.Identity<ParticleBase> gustEmitterLarge();

        @NotNull Feature.Identity<ParticleBase> gustEmitterSmall();

        @NotNull Feature.Identity<ParticleBase> happyVillager();

        @NotNull Feature.Identity<ParticleBase> heart();

        @NotNull Feature.Identity<ParticleBase> infested();

        @NotNull Feature.Identity<ParticleBase> instantEffect();

        @NotNull Feature.Identity<ParticleBase> item();

        @NotNull Feature.Identity<ParticleBase> itemCobweb();

        @NotNull Feature.Identity<ParticleBase> itemSlime();

        @NotNull Feature.Identity<ParticleBase> landingHoney();

        @NotNull Feature.Identity<ParticleBase> landingLava();

        @NotNull Feature.Identity<ParticleBase> landingObsidianTear();

        @NotNull Feature.Identity<ParticleBase> largeSmoke();

        @NotNull Feature.Identity<ParticleBase> lava();

        @NotNull Feature.Identity<ParticleBase> mycelium();

        @NotNull Feature.Identity<ParticleBase> nautilus();

        @NotNull Feature.Identity<ParticleBase> note();

        @NotNull Feature.Identity<ParticleBase> noxiousGas();

        @NotNull Feature.Identity<ParticleBase> noxiousGasCloud();

        @NotNull Feature.Identity<ParticleBase> ominousSpawning();

        @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> paleOakLeaves();

        @NotNull Feature.Identity<ParticleBase> pauseMobGrowth();

        @NotNull Feature.Identity<ParticleBase> poof();

        @NotNull Feature.Identity<ParticleBase> portal();

        @NotNull Feature.Identity<ParticleBase> raidOmen();

        @NotNull Feature.Identity<ParticleBase> rain();

        @NotNull Feature.Identity<ParticleBase> redPoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> resetMobGrowth();

        @NotNull Feature.Identity<ParticleBase> reversePortal();

        @NotNull Feature.Identity<ParticleBase> scrape();

        @NotNull Feature.Identity<ParticleBase> sculkCharge();

        @NotNull Feature.Identity<ParticleBase> sculkChargePop();

        @NotNull Feature.Identity<ParticleBase> sculkSoul();

        @NotNull Feature.Identity<ParticleBase> shriek();

        @NotNull Feature.Identity<ParticleBase> smallFlame();

        @NotNull Feature.Identity<ParticleBase> smallGust();

        @NotNull Feature.Identity<ParticleBase> smoke();

        @NotNull Feature.Identity<ParticleBase> sneeze();

        @NotNull Feature.Identity<ParticleBase> snowflake();

        @NotNull Feature.Identity<ParticleBase> sonicBoom();

        @NotNull Feature.Identity<ParticleBase> soul();

        @NotNull Feature.Identity<ParticleBase> soulFireFlame();

        @NotNull Feature.Identity<ParticleBase> spit();

        @NotNull Feature.Identity<ParticleBase> splash();

        @NotNull Feature.Identity<ParticleBase> sporeBlossomAir();

        @NotNull Feature.Identity<ParticleBase> squidInk();

        @NotNull Feature.Identity<ParticleBase> sulfurBubbles();

        @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo();

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

        @NotNull Feature.Identity<ParticleBase> tintedLeaves();

        @NotNull Feature.Identity<ParticleBase> totemOfUndying();

        @NotNull Feature.Identity<ParticleBase> trail();

        @NotNull Feature.Identity<ParticleBase> trialOmen();

        @NotNull Feature.Identity<ParticleBase> trialSpawnerDetection();

        @NotNull Feature.Identity<ParticleBase> trialSpawnerDetectionOminous();

        @NotNull Feature.Identity<ParticleBase> underwater();

        @NotNull Feature.Identity<ParticleBase> vaultConnection();

        @NotNull Feature.Identity<ParticleBase> vibration();

        @NotNull Feature.Identity<ParticleBase> warpedSpore();

        @NotNull Feature.Identity<ParticleBase> waxOff();

        @NotNull Feature.Identity<ParticleBase> waxOn();

        @NotNull Feature.Identity<ParticleBase> whiteAsh();

        @NotNull Feature.Identity<ParticleBase> whiteSmoke();

        @NotNull Feature.Identity<ParticleBase> witch();

        @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft2630Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> brittleIce();

        @NotNull Feature.Identity<LootBase> calcitePillar();

        @NotNull Feature.Identity<LootBase> calciteSlab();

        @NotNull Feature.Identity<LootBase> calciteStairs();

        @NotNull Feature.Identity<LootBase> calciteWall();

        @NotNull Feature.Identity<LootBase> chiseledPackedIce();

        @NotNull Feature.Identity<LootBase> chiseledSoulshale();

        @NotNull Feature.Identity<LootBase> iceCrystal();

        @NotNull Feature.Identity<LootBase> icicle();

        @NotNull Feature.Identity<LootBase> packedIceBrickSlab();

        @NotNull Feature.Identity<LootBase> packedIceBrickStairs();

        @NotNull Feature.Identity<LootBase> packedIceBrickWall();

        @NotNull Feature.Identity<LootBase> packedIceBricks();

        @NotNull Feature.Identity<LootBase> polishedCalcite();

        @NotNull Feature.Identity<LootBase> polishedCalciteBrickSlab();

        @NotNull Feature.Identity<LootBase> polishedCalciteBrickStairs();

        @NotNull Feature.Identity<LootBase> polishedCalciteBrickWall();

        @NotNull Feature.Identity<LootBase> polishedCalciteBricks();

        @NotNull Feature.Identity<LootBase> polishedCalciteSlab();

        @NotNull Feature.Identity<LootBase> polishedCalciteStairs();

        @NotNull Feature.Identity<LootBase> polishedCalciteWall();

        @NotNull Feature.Identity<LootBase> snowBrickSlab();

        @NotNull Feature.Identity<LootBase> snowBrickStairs();

        @NotNull Feature.Identity<LootBase> snowBrickWall();

        @NotNull Feature.Identity<LootBase> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft2620Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> frostbite();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft2630Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> iceCaves();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft2630Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreCopper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamond();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondBuried();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondLarge();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondMedium();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGold();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGoldLower();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreGravel();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronMiddle();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronSmall();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreIronUpper();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreLapis();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreLapisBuried();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstone();

        @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstoneLower();

        @NotNull Feature.Identity<DecorationBase> iceCrevasse();

        @NotNull Feature.Identity<DecorationBase> iceCrystals();

        @NotNull Feature.Identity<DecorationBase> icicleCluster();

        @NotNull Feature.Identity<DecorationBase> largeIcicle();

        @NotNull Feature.Identity<DecorationBase> snowLayers();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft2630Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> dispenseBehavior();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> brittleIceAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calcitePillarAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> copperWallTorchFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreakingHeartState();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> icicleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> infestedDeepslateAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxPlaylistMode();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterSegmentAmount();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWest();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower();

        @NotNull Feature.Identity<DataBase.Constrained<?>> testBlockMode();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueCopperGolemPose();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternHanging();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFlowerAmount();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered();

    }

    @ApiStatus.NonExtendable
    interface PropertiesFluid {

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel();

        @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> blitClouds();

        @Nullable Resource<Shader> blitDepthBounds();

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> clouds();

        @Nullable Resource<Shader> debugPoint();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> integrateDepth();

        @Nullable Resource<Shader> item();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> oitComposite();

        @Nullable Resource<Shader> oitDepthBoundsCull();

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> screentriangle();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> skyOccluder();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

        @Nullable Resource<Shader> text();

        @Nullable Resource<Shader> worldBorder();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft2630Platform.ImagesBlock {

        @Nullable Resource<Image> brittleIce0();

        @Nullable Resource<Image> brittleIce1();

        @Nullable Resource<Image> brittleIce2();

        @Nullable Resource<Image> brittleIce3();

        @Nullable Resource<Image> calcitePillarSide();

        @Nullable Resource<Image> calcitePillarTop();

        @Nullable Resource<Image> chiseledPackedIce();

        @Nullable Resource<Image> chiseledSoulshale();

        @Nullable Resource<Image> iceCrystal();

        @Nullable Resource<Image> icicleBase();

        @Nullable Resource<Image> icicleFrustum();

        @Nullable Resource<Image> icicleMiddle();

        @Nullable Resource<Image> icicleSide();

        @Nullable Resource<Image> icicleTip();

        @Nullable Resource<Image> icicleTipMerge();

        @Nullable Resource<Image> icicleTop();

        @Nullable Resource<Image> jukeboxBottom();

        @Nullable Resource<Image> packedIceBricks();

        @Nullable Resource<Image> polishedCalcite();

        @Nullable Resource<Image> polishedCalciteBricks();

        @Nullable Resource<Image> polishedCalciteSlabSide();

        @Nullable Resource<Image> snowBricks();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft2630Platform.ImagesEntity {

        @Nullable Resource<Image> zombieFrostbite();

        @Nullable Resource<Image> zombieFrostbiteBaby();

        @Nullable Resource<Image> zombieFrostbiteOuterLayer();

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

        @Nullable Resource<Image> hangingSignsPoplar();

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

        @Nullable Resource<Image> realmsFriends();

        @Nullable Resource<Image> realmsInspiration();

        @Nullable Resource<Image> realmsMinigames();

        @Nullable Resource<Image> realmsNewWorld();

        @Nullable Resource<Image> realmsNoRealms();

        @Nullable Resource<Image> realmsPrivateServer();

        @Nullable Resource<Image> realmsSnapshotRealms();

        @Nullable Resource<Image> realmsSurvivalSpawn();

        @Nullable Resource<Image> realmsUpload();

        @Nullable Resource<Image> recipeBook();

        @Nullable Resource<Image> signsAcacia();

        @Nullable Resource<Image> signsBamboo();

        @Nullable Resource<Image> signsBirch();

        @Nullable Resource<Image> signsCherry();

        @Nullable Resource<Image> signsCrimson();

        @Nullable Resource<Image> signsDarkOak();

        @Nullable Resource<Image> signsJungle();

        @Nullable Resource<Image> signsMangrove();

        @Nullable Resource<Image> signsOak();

        @Nullable Resource<Image> signsPaleOak();

        @Nullable Resource<Image> signsPoplar();

        @Nullable Resource<Image> signsSpruce();

        @Nullable Resource<Image> signsWarped();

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

        @Nullable Resource<Image> spritesFriendsAccept();

        @Nullable Resource<Image> spritesFriendsAcceptHighlighted();

        @Nullable Resource<Image> spritesFriendsBackground();

        @Nullable Resource<Image> spritesFriendsBackgroundDark();

        @Nullable Resource<Image> spritesFriendsBackgroundLight();

        @Nullable Resource<Image> spritesFriendsCancel();

        @Nullable Resource<Image> spritesFriendsFriends();

        @Nullable Resource<Image> spritesFriendsIllustrations00();

        @Nullable Resource<Image> spritesFriendsListSeparatorTop();

        @Nullable Resource<Image> spritesFriendsPresenceAll();

        @Nullable Resource<Image> spritesFriendsPresenceLimited();

        @Nullable Resource<Image> spritesFriendsPresenceNone();

        @Nullable Resource<Image> spritesFriendsProfile();

        @Nullable Resource<Image> spritesFriendsProfileHighlighted();

        @Nullable Resource<Image> spritesFriendsReject();

        @Nullable Resource<Image> spritesFriendsRejectHighlighted();

        @Nullable Resource<Image> spritesFriendsSendRequest();

        @Nullable Resource<Image> spritesFriendsSortAlphabetical();

        @Nullable Resource<Image> spritesFriendsSortPresence();

        @Nullable Resource<Image> spritesFriendsTab();

        @Nullable Resource<Image> spritesFriendsTabFocused();

        @Nullable Resource<Image> spritesFriendsTabHighlighted();

        @Nullable Resource<Image> spritesFriendsTabSelected();

        @Nullable Resource<Image> spritesFriendsToastBackground();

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

        @Nullable Resource<Image> spritesPauseMenuBug();

        @Nullable Resource<Image> spritesPauseMenuFeedback();

        @Nullable Resource<Image> spritesPauseMenuOtherPlayers();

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

        @Nullable Resource<Image> spritesRecipeBookSlotHighlightBack();

        @Nullable Resource<Image> spritesRecipeBookSlotHighlightFront();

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

        @Nullable Resource<Image> spritesWidgetLoading();

        @Nullable Resource<Image> spritesWidgetLockedButton();

        @Nullable Resource<Image> spritesWidgetLockedButtonDisabled();

        @Nullable Resource<Image> spritesWidgetLockedButtonHighlighted();

        @Nullable Resource<Image> spritesWidgetPageBackward();

        @Nullable Resource<Image> spritesWidgetPageBackwardHighlighted();

        @Nullable Resource<Image> spritesWidgetPageForward();

        @Nullable Resource<Image> spritesWidgetPageForwardHighlighted();

        @Nullable Resource<Image> spritesWidgetPreedit();

        @Nullable Resource<Image> spritesWidgetRealmsButton();

        @Nullable Resource<Image> spritesWidgetRealmsButtonDisabled();

        @Nullable Resource<Image> spritesWidgetRealmsButtonHighlighted();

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
    interface ImagesItem extends Minecraft2630Platform.ImagesItem {

        @Nullable Resource<Image> frostbiteSpawnEgg();

        @Nullable Resource<Image> iceBall();

        @Nullable Resource<Image> iceCrystal();

        @Nullable Resource<Image> icicle();

        @Nullable Resource<Image> musicDiscFlurry();

    }

    @ApiStatus.NonExtendable
    interface ImagesMobEffect extends Minecraft12111Platform.ImagesMobEffect {

        @Nullable Resource<Image> freezing();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle extends Minecraft2630Platform.ImagesParticle {

        @Nullable Resource<Image> freezing0();

        @Nullable Resource<Image> freezing1();

        @Nullable Resource<Image> freezing2();

        @Nullable Resource<Image> freezing3();

        @Nullable Resource<Image> freezing4();

        @Nullable Resource<Image> freezing5();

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

        @Nullable Resource<Model> acaciaHangingSignAttachedRot0();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot1();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot2();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot3();

        @Nullable Resource<Model> acaciaHangingSignRot0();

        @Nullable Resource<Model> acaciaHangingSignRot1();

        @Nullable Resource<Model> acaciaHangingSignRot2();

        @Nullable Resource<Model> acaciaHangingSignRot3();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaLogHorizontal();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaPressurePlateDown();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaShelf();

        @Nullable Resource<Model> acaciaShelfCenter();

        @Nullable Resource<Model> acaciaShelfInventory();

        @Nullable Resource<Model> acaciaShelfLeft();

        @Nullable Resource<Model> acaciaShelfRight();

        @Nullable Resource<Model> acaciaShelfUnconnected();

        @Nullable Resource<Model> acaciaShelfUnpowered();

        @Nullable Resource<Model> acaciaSignRot0();

        @Nullable Resource<Model> acaciaSignRot1();

        @Nullable Resource<Model> acaciaSignRot2();

        @Nullable Resource<Model> acaciaSignRot3();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaSlabTop();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaStairsInner();

        @Nullable Resource<Model> acaciaStairsOuter();

        @Nullable Resource<Model> acaciaTrapdoorBottom();

        @Nullable Resource<Model> acaciaTrapdoorOpen();

        @Nullable Resource<Model> acaciaTrapdoorTop();

        @Nullable Resource<Model> acaciaWallHangingSign();

        @Nullable Resource<Model> acaciaWallSign();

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

        @Nullable Resource<Model> bambooHangingSignAttachedRot0();

        @Nullable Resource<Model> bambooHangingSignAttachedRot1();

        @Nullable Resource<Model> bambooHangingSignAttachedRot2();

        @Nullable Resource<Model> bambooHangingSignAttachedRot3();

        @Nullable Resource<Model> bambooHangingSignRot0();

        @Nullable Resource<Model> bambooHangingSignRot1();

        @Nullable Resource<Model> bambooHangingSignRot2();

        @Nullable Resource<Model> bambooHangingSignRot3();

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

        @Nullable Resource<Model> bambooShelf();

        @Nullable Resource<Model> bambooShelfCenter();

        @Nullable Resource<Model> bambooShelfInventory();

        @Nullable Resource<Model> bambooShelfLeft();

        @Nullable Resource<Model> bambooShelfRight();

        @Nullable Resource<Model> bambooShelfUnconnected();

        @Nullable Resource<Model> bambooShelfUnpowered();

        @Nullable Resource<Model> bambooSignRot0();

        @Nullable Resource<Model> bambooSignRot1();

        @Nullable Resource<Model> bambooSignRot2();

        @Nullable Resource<Model> bambooSignRot3();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooSlabTop();

        @Nullable Resource<Model> bambooSmallLeaves();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooStairsInner();

        @Nullable Resource<Model> bambooStairsOuter();

        @Nullable Resource<Model> bambooTrapdoorBottom();

        @Nullable Resource<Model> bambooTrapdoorOpen();

        @Nullable Resource<Model> bambooTrapdoorTop();

        @Nullable Resource<Model> bambooWallHangingSign();

        @Nullable Resource<Model> bambooWallSign();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrel();

        @Nullable Resource<Model> barrelOpen();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> basalt();

        @Nullable Resource<Model> beacon();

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

        @Nullable Resource<Model> birchHangingSignAttachedRot0();

        @Nullable Resource<Model> birchHangingSignAttachedRot1();

        @Nullable Resource<Model> birchHangingSignAttachedRot2();

        @Nullable Resource<Model> birchHangingSignAttachedRot3();

        @Nullable Resource<Model> birchHangingSignRot0();

        @Nullable Resource<Model> birchHangingSignRot1();

        @Nullable Resource<Model> birchHangingSignRot2();

        @Nullable Resource<Model> birchHangingSignRot3();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchLogHorizontal();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchPressurePlateDown();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchShelf();

        @Nullable Resource<Model> birchShelfCenter();

        @Nullable Resource<Model> birchShelfInventory();

        @Nullable Resource<Model> birchShelfLeft();

        @Nullable Resource<Model> birchShelfRight();

        @Nullable Resource<Model> birchShelfUnconnected();

        @Nullable Resource<Model> birchShelfUnpowered();

        @Nullable Resource<Model> birchSignRot0();

        @Nullable Resource<Model> birchSignRot1();

        @Nullable Resource<Model> birchSignRot2();

        @Nullable Resource<Model> birchSignRot3();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchSlabTop();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchStairsInner();

        @Nullable Resource<Model> birchStairsOuter();

        @Nullable Resource<Model> birchTrapdoorBottom();

        @Nullable Resource<Model> birchTrapdoorOpen();

        @Nullable Resource<Model> birchTrapdoorTop();

        @Nullable Resource<Model> birchWallHangingSign();

        @Nullable Resource<Model> birchWallSign();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackBedFoot();

        @Nullable Resource<Model> blackBedHead();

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

        @Nullable Resource<Model> blackConcreteSlab();

        @Nullable Resource<Model> blackConcreteSlabTop();

        @Nullable Resource<Model> blackConcreteStairs();

        @Nullable Resource<Model> blackConcreteStairsInner();

        @Nullable Resource<Model> blackConcreteStairsOuter();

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

        @Nullable Resource<Model> blackWoolSlab();

        @Nullable Resource<Model> blackWoolSlabTop();

        @Nullable Resource<Model> blackWoolStairs();

        @Nullable Resource<Model> blackWoolStairsInner();

        @Nullable Resource<Model> blackWoolStairsOuter();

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

        @Nullable Resource<Model> blueBedFoot();

        @Nullable Resource<Model> blueBedHead();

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

        @Nullable Resource<Model> blueConcreteSlab();

        @Nullable Resource<Model> blueConcreteSlabTop();

        @Nullable Resource<Model> blueConcreteStairs();

        @Nullable Resource<Model> blueConcreteStairsInner();

        @Nullable Resource<Model> blueConcreteStairsOuter();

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

        @Nullable Resource<Model> blueWoolSlab();

        @Nullable Resource<Model> blueWoolSlabTop();

        @Nullable Resource<Model> blueWoolStairs();

        @Nullable Resource<Model> blueWoolStairsInner();

        @Nullable Resource<Model> blueWoolStairsOuter();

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

        @Nullable Resource<Model> brittleIce0();

        @Nullable Resource<Model> brittleIce1();

        @Nullable Resource<Model> brittleIce2();

        @Nullable Resource<Model> brittleIce3();

        @Nullable Resource<Model> brownBedFoot();

        @Nullable Resource<Model> brownBedHead();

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

        @Nullable Resource<Model> brownConcreteSlab();

        @Nullable Resource<Model> brownConcreteSlabTop();

        @Nullable Resource<Model> brownConcreteStairs();

        @Nullable Resource<Model> brownConcreteStairsInner();

        @Nullable Resource<Model> brownConcreteStairsOuter();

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

        @Nullable Resource<Model> brownWoolSlab();

        @Nullable Resource<Model> brownWoolSlabTop();

        @Nullable Resource<Model> brownWoolStairs();

        @Nullable Resource<Model> brownWoolStairsInner();

        @Nullable Resource<Model> brownWoolStairsOuter();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bubbleCoralWallFan();

        @Nullable Resource<Model> buddingAmethyst();

        @Nullable Resource<Model> bush();

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cactusFlower();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> calcite();

        @Nullable Resource<Model> calcitePillar();

        @Nullable Resource<Model> calcitePillarHorizontal();

        @Nullable Resource<Model> calciteSlab();

        @Nullable Resource<Model> calciteSlabTop();

        @Nullable Resource<Model> calciteStairs();

        @Nullable Resource<Model> calciteStairsInner();

        @Nullable Resource<Model> calciteStairsOuter();

        @Nullable Resource<Model> calciteWallInventory();

        @Nullable Resource<Model> calciteWallPost();

        @Nullable Resource<Model> calciteWallSide();

        @Nullable Resource<Model> calciteWallSideTall();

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

        @Nullable Resource<Model> cherryHangingSignAttachedRot0();

        @Nullable Resource<Model> cherryHangingSignAttachedRot1();

        @Nullable Resource<Model> cherryHangingSignAttachedRot2();

        @Nullable Resource<Model> cherryHangingSignAttachedRot3();

        @Nullable Resource<Model> cherryHangingSignRot0();

        @Nullable Resource<Model> cherryHangingSignRot1();

        @Nullable Resource<Model> cherryHangingSignRot2();

        @Nullable Resource<Model> cherryHangingSignRot3();

        @Nullable Resource<Model> cherryLeaves();

        @Nullable Resource<Model> cherryLog();

        @Nullable Resource<Model> cherryLogX();

        @Nullable Resource<Model> cherryLogY();

        @Nullable Resource<Model> cherryLogZ();

        @Nullable Resource<Model> cherryPlanks();

        @Nullable Resource<Model> cherryPressurePlate();

        @Nullable Resource<Model> cherryPressurePlateDown();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherryShelf();

        @Nullable Resource<Model> cherryShelfCenter();

        @Nullable Resource<Model> cherryShelfInventory();

        @Nullable Resource<Model> cherryShelfLeft();

        @Nullable Resource<Model> cherryShelfRight();

        @Nullable Resource<Model> cherryShelfUnconnected();

        @Nullable Resource<Model> cherryShelfUnpowered();

        @Nullable Resource<Model> cherrySignRot0();

        @Nullable Resource<Model> cherrySignRot1();

        @Nullable Resource<Model> cherrySignRot2();

        @Nullable Resource<Model> cherrySignRot3();

        @Nullable Resource<Model> cherrySlab();

        @Nullable Resource<Model> cherrySlabTop();

        @Nullable Resource<Model> cherryStairs();

        @Nullable Resource<Model> cherryStairsInner();

        @Nullable Resource<Model> cherryStairsOuter();

        @Nullable Resource<Model> cherryTrapdoorBottom();

        @Nullable Resource<Model> cherryTrapdoorOpen();

        @Nullable Resource<Model> cherryTrapdoorTop();

        @Nullable Resource<Model> cherryWallHangingSign();

        @Nullable Resource<Model> cherryWallSign();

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

        @Nullable Resource<Model> chiseledCinnabar();

        @Nullable Resource<Model> chiseledCopper();

        @Nullable Resource<Model> chiseledDeepslate();

        @Nullable Resource<Model> chiseledNetherBricks();

        @Nullable Resource<Model> chiseledPackedIce();

        @Nullable Resource<Model> chiseledPolishedBlackstone();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledResinBricks();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledSoulshale();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chiseledSulfur();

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

        @Nullable Resource<Model> cinnabar();

        @Nullable Resource<Model> cinnabarBrickSlab();

        @Nullable Resource<Model> cinnabarBrickSlabTop();

        @Nullable Resource<Model> cinnabarBrickStairs();

        @Nullable Resource<Model> cinnabarBrickStairsInner();

        @Nullable Resource<Model> cinnabarBrickStairsOuter();

        @Nullable Resource<Model> cinnabarBrickWallInventory();

        @Nullable Resource<Model> cinnabarBrickWallPost();

        @Nullable Resource<Model> cinnabarBrickWallSide();

        @Nullable Resource<Model> cinnabarBrickWallSideTall();

        @Nullable Resource<Model> cinnabarBricks();

        @Nullable Resource<Model> cinnabarSlab();

        @Nullable Resource<Model> cinnabarSlabTop();

        @Nullable Resource<Model> cinnabarStairs();

        @Nullable Resource<Model> cinnabarStairsInner();

        @Nullable Resource<Model> cinnabarStairsOuter();

        @Nullable Resource<Model> cinnabarWallInventory();

        @Nullable Resource<Model> cinnabarWallPost();

        @Nullable Resource<Model> cinnabarWallSide();

        @Nullable Resource<Model> cinnabarWallSideTall();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> closedEyeblossom();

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

        @Nullable Resource<Model> copperBarsCap();

        @Nullable Resource<Model> copperBarsCapAlt();

        @Nullable Resource<Model> copperBarsPost();

        @Nullable Resource<Model> copperBarsPostEnds();

        @Nullable Resource<Model> copperBarsSide();

        @Nullable Resource<Model> copperBarsSideAlt();

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperBulbLit();

        @Nullable Resource<Model> copperBulbLitPowered();

        @Nullable Resource<Model> copperBulbPowered();

        @Nullable Resource<Model> copperChain();

        @Nullable Resource<Model> copperChest();

        @Nullable Resource<Model> copperDoorBottomLeft();

        @Nullable Resource<Model> copperDoorBottomLeftOpen();

        @Nullable Resource<Model> copperDoorBottomRight();

        @Nullable Resource<Model> copperDoorBottomRightOpen();

        @Nullable Resource<Model> copperDoorTopLeft();

        @Nullable Resource<Model> copperDoorTopLeftOpen();

        @Nullable Resource<Model> copperDoorTopRight();

        @Nullable Resource<Model> copperDoorTopRightOpen();

        @Nullable Resource<Model> copperGolemStatue();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperLantern();

        @Nullable Resource<Model> copperLanternHanging();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTorch();

        @Nullable Resource<Model> copperTrapdoorBottom();

        @Nullable Resource<Model> copperTrapdoorOpen();

        @Nullable Resource<Model> copperTrapdoorTop();

        @Nullable Resource<Model> copperWallTorch();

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

        @Nullable Resource<Model> creakingHeartAwake();

        @Nullable Resource<Model> creakingHeartAwakeHorizontal();

        @Nullable Resource<Model> creakingHeartDormant();

        @Nullable Resource<Model> creakingHeartDormantHorizontal();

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

        @Nullable Resource<Model> crimsonHangingSignAttachedRot0();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot1();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot2();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot3();

        @Nullable Resource<Model> crimsonHangingSignRot0();

        @Nullable Resource<Model> crimsonHangingSignRot1();

        @Nullable Resource<Model> crimsonHangingSignRot2();

        @Nullable Resource<Model> crimsonHangingSignRot3();

        @Nullable Resource<Model> crimsonHyphae();

        @Nullable Resource<Model> crimsonNylium();

        @Nullable Resource<Model> crimsonPlanks();

        @Nullable Resource<Model> crimsonPressurePlate();

        @Nullable Resource<Model> crimsonPressurePlateDown();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonShelf();

        @Nullable Resource<Model> crimsonShelfCenter();

        @Nullable Resource<Model> crimsonShelfInventory();

        @Nullable Resource<Model> crimsonShelfLeft();

        @Nullable Resource<Model> crimsonShelfRight();

        @Nullable Resource<Model> crimsonShelfUnconnected();

        @Nullable Resource<Model> crimsonShelfUnpowered();

        @Nullable Resource<Model> crimsonSignRot0();

        @Nullable Resource<Model> crimsonSignRot1();

        @Nullable Resource<Model> crimsonSignRot2();

        @Nullable Resource<Model> crimsonSignRot3();

        @Nullable Resource<Model> crimsonSlab();

        @Nullable Resource<Model> crimsonSlabTop();

        @Nullable Resource<Model> crimsonStairs();

        @Nullable Resource<Model> crimsonStairsInner();

        @Nullable Resource<Model> crimsonStairsOuter();

        @Nullable Resource<Model> crimsonStem();

        @Nullable Resource<Model> crimsonTrapdoorBottom();

        @Nullable Resource<Model> crimsonTrapdoorOpen();

        @Nullable Resource<Model> crimsonTrapdoorTop();

        @Nullable Resource<Model> crimsonWallHangingSign();

        @Nullable Resource<Model> crimsonWallSign();

        @Nullable Resource<Model> crop();

        @Nullable Resource<Model> cross();

        @Nullable Resource<Model> crossEmissive();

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

        @Nullable Resource<Model> cyanBedFoot();

        @Nullable Resource<Model> cyanBedHead();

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

        @Nullable Resource<Model> cyanConcreteSlab();

        @Nullable Resource<Model> cyanConcreteSlabTop();

        @Nullable Resource<Model> cyanConcreteStairs();

        @Nullable Resource<Model> cyanConcreteStairsInner();

        @Nullable Resource<Model> cyanConcreteStairsOuter();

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

        @Nullable Resource<Model> cyanWoolSlab();

        @Nullable Resource<Model> cyanWoolSlabTop();

        @Nullable Resource<Model> cyanWoolStairs();

        @Nullable Resource<Model> cyanWoolStairsInner();

        @Nullable Resource<Model> cyanWoolStairsOuter();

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

        @Nullable Resource<Model> darkOakHangingSignAttachedRot0();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot1();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot2();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot3();

        @Nullable Resource<Model> darkOakHangingSignRot0();

        @Nullable Resource<Model> darkOakHangingSignRot1();

        @Nullable Resource<Model> darkOakHangingSignRot2();

        @Nullable Resource<Model> darkOakHangingSignRot3();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakLogHorizontal();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakPressurePlateDown();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakShelf();

        @Nullable Resource<Model> darkOakShelfCenter();

        @Nullable Resource<Model> darkOakShelfInventory();

        @Nullable Resource<Model> darkOakShelfLeft();

        @Nullable Resource<Model> darkOakShelfRight();

        @Nullable Resource<Model> darkOakShelfUnconnected();

        @Nullable Resource<Model> darkOakShelfUnpowered();

        @Nullable Resource<Model> darkOakSignRot0();

        @Nullable Resource<Model> darkOakSignRot1();

        @Nullable Resource<Model> darkOakSignRot2();

        @Nullable Resource<Model> darkOakSignRot3();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakSlabTop();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakStairsInner();

        @Nullable Resource<Model> darkOakStairsOuter();

        @Nullable Resource<Model> darkOakTrapdoorBottom();

        @Nullable Resource<Model> darkOakTrapdoorOpen();

        @Nullable Resource<Model> darkOakTrapdoorTop();

        @Nullable Resource<Model> darkOakWallHangingSign();

        @Nullable Resource<Model> darkOakWallSign();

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

        @Nullable Resource<Model> driedGhast();

        @Nullable Resource<Model> driedGhastHydration0();

        @Nullable Resource<Model> driedGhastHydration1();

        @Nullable Resource<Model> driedGhastHydration2();

        @Nullable Resource<Model> driedGhastHydration3();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endGateway();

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

        @Nullable Resource<Model> exposedCopperBarsCap();

        @Nullable Resource<Model> exposedCopperBarsCapAlt();

        @Nullable Resource<Model> exposedCopperBarsPost();

        @Nullable Resource<Model> exposedCopperBarsPostEnds();

        @Nullable Resource<Model> exposedCopperBarsSide();

        @Nullable Resource<Model> exposedCopperBarsSideAlt();

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperBulbLit();

        @Nullable Resource<Model> exposedCopperBulbLitPowered();

        @Nullable Resource<Model> exposedCopperBulbPowered();

        @Nullable Resource<Model> exposedCopperChain();

        @Nullable Resource<Model> exposedCopperChest();

        @Nullable Resource<Model> exposedCopperDoorBottomLeft();

        @Nullable Resource<Model> exposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorBottomRight();

        @Nullable Resource<Model> exposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> exposedCopperDoorTopLeft();

        @Nullable Resource<Model> exposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorTopRight();

        @Nullable Resource<Model> exposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> exposedCopperGolemStatue();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperLantern();

        @Nullable Resource<Model> exposedCopperLanternHanging();

        @Nullable Resource<Model> exposedCopperTrapdoorBottom();

        @Nullable Resource<Model> exposedCopperTrapdoorOpen();

        @Nullable Resource<Model> exposedCopperTrapdoorTop();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperSlabTop();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> exposedCutCopperStairsInner();

        @Nullable Resource<Model> exposedCutCopperStairsOuter();

        @Nullable Resource<Model> exposedLightningRod();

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

        @Nullable Resource<Model> fireflyBush();

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> flowerPotCrossEmissive();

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

        @Nullable Resource<Model> goldenDandelion();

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

        @Nullable Resource<Model> grayBedFoot();

        @Nullable Resource<Model> grayBedHead();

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

        @Nullable Resource<Model> grayConcreteSlab();

        @Nullable Resource<Model> grayConcreteSlabTop();

        @Nullable Resource<Model> grayConcreteStairs();

        @Nullable Resource<Model> grayConcreteStairsInner();

        @Nullable Resource<Model> grayConcreteStairsOuter();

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

        @Nullable Resource<Model> grayWoolSlab();

        @Nullable Resource<Model> grayWoolSlabTop();

        @Nullable Resource<Model> grayWoolStairs();

        @Nullable Resource<Model> grayWoolStairsInner();

        @Nullable Resource<Model> grayWoolStairsOuter();

        @Nullable Resource<Model> greenBedFoot();

        @Nullable Resource<Model> greenBedHead();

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

        @Nullable Resource<Model> greenConcreteSlab();

        @Nullable Resource<Model> greenConcreteSlabTop();

        @Nullable Resource<Model> greenConcreteStairs();

        @Nullable Resource<Model> greenConcreteStairsInner();

        @Nullable Resource<Model> greenConcreteStairsOuter();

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

        @Nullable Resource<Model> greenWoolSlab();

        @Nullable Resource<Model> greenWoolSlabTop();

        @Nullable Resource<Model> greenWoolStairs();

        @Nullable Resource<Model> greenWoolStairsInner();

        @Nullable Resource<Model> greenWoolStairsOuter();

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

        @Nullable Resource<Model> iceCrystal();

        @Nullable Resource<Model> icicleBase();

        @Nullable Resource<Model> icicleBaseBase();

        @Nullable Resource<Model> icicleBaseFrustum();

        @Nullable Resource<Model> icicleBaseMiddle();

        @Nullable Resource<Model> icicleBaseTip();

        @Nullable Resource<Model> icicleBaseTipMerge();

        @Nullable Resource<Model> icicleFrustum();

        @Nullable Resource<Model> icicleMiddle();

        @Nullable Resource<Model> icicleTip();

        @Nullable Resource<Model> icicleTipMerge();

        @Nullable Resource<Model> innerStairs();

        @Nullable Resource<Model> ironBarsCap();

        @Nullable Resource<Model> ironBarsCapAlt();

        @Nullable Resource<Model> ironBarsPost();

        @Nullable Resource<Model> ironBarsPostEnds();

        @Nullable Resource<Model> ironBarsSide();

        @Nullable Resource<Model> ironBarsSideAlt();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironChain();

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

        @Nullable Resource<Model> jungleHangingSignAttachedRot0();

        @Nullable Resource<Model> jungleHangingSignAttachedRot1();

        @Nullable Resource<Model> jungleHangingSignAttachedRot2();

        @Nullable Resource<Model> jungleHangingSignAttachedRot3();

        @Nullable Resource<Model> jungleHangingSignRot0();

        @Nullable Resource<Model> jungleHangingSignRot1();

        @Nullable Resource<Model> jungleHangingSignRot2();

        @Nullable Resource<Model> jungleHangingSignRot3();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleLogHorizontal();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> junglePressurePlateDown();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleShelf();

        @Nullable Resource<Model> jungleShelfCenter();

        @Nullable Resource<Model> jungleShelfInventory();

        @Nullable Resource<Model> jungleShelfLeft();

        @Nullable Resource<Model> jungleShelfRight();

        @Nullable Resource<Model> jungleShelfUnconnected();

        @Nullable Resource<Model> jungleShelfUnpowered();

        @Nullable Resource<Model> jungleSignRot0();

        @Nullable Resource<Model> jungleSignRot1();

        @Nullable Resource<Model> jungleSignRot2();

        @Nullable Resource<Model> jungleSignRot3();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleSlabTop();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleStairsInner();

        @Nullable Resource<Model> jungleStairsOuter();

        @Nullable Resource<Model> jungleTrapdoorBottom();

        @Nullable Resource<Model> jungleTrapdoorOpen();

        @Nullable Resource<Model> jungleTrapdoorTop();

        @Nullable Resource<Model> jungleWallHangingSign();

        @Nullable Resource<Model> jungleWallSign();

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

        @Nullable Resource<Model> leafLitter1();

        @Nullable Resource<Model> leafLitter2();

        @Nullable Resource<Model> leafLitter3();

        @Nullable Resource<Model> leafLitter4();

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

        @Nullable Resource<Model> lightBlueBedFoot();

        @Nullable Resource<Model> lightBlueBedHead();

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

        @Nullable Resource<Model> lightBlueConcreteSlab();

        @Nullable Resource<Model> lightBlueConcreteSlabTop();

        @Nullable Resource<Model> lightBlueConcreteStairs();

        @Nullable Resource<Model> lightBlueConcreteStairsInner();

        @Nullable Resource<Model> lightBlueConcreteStairsOuter();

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

        @Nullable Resource<Model> lightBlueWoolSlab();

        @Nullable Resource<Model> lightBlueWoolSlabTop();

        @Nullable Resource<Model> lightBlueWoolStairs();

        @Nullable Resource<Model> lightBlueWoolStairsInner();

        @Nullable Resource<Model> lightBlueWoolStairsOuter();

        @Nullable Resource<Model> lightGrayBedFoot();

        @Nullable Resource<Model> lightGrayBedHead();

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

        @Nullable Resource<Model> lightGrayConcreteSlab();

        @Nullable Resource<Model> lightGrayConcreteSlabTop();

        @Nullable Resource<Model> lightGrayConcreteStairs();

        @Nullable Resource<Model> lightGrayConcreteStairsInner();

        @Nullable Resource<Model> lightGrayConcreteStairsOuter();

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

        @Nullable Resource<Model> lightGrayWoolSlab();

        @Nullable Resource<Model> lightGrayWoolSlabTop();

        @Nullable Resource<Model> lightGrayWoolStairs();

        @Nullable Resource<Model> lightGrayWoolStairsInner();

        @Nullable Resource<Model> lightGrayWoolStairsOuter();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> lightWeightedPressurePlateDown();

        @Nullable Resource<Model> lightningRod();

        @Nullable Resource<Model> lightningRodOn();

        @Nullable Resource<Model> lilacBottom();

        @Nullable Resource<Model> lilacTop();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBedFoot();

        @Nullable Resource<Model> limeBedHead();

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

        @Nullable Resource<Model> limeConcreteSlab();

        @Nullable Resource<Model> limeConcreteSlabTop();

        @Nullable Resource<Model> limeConcreteStairs();

        @Nullable Resource<Model> limeConcreteStairsInner();

        @Nullable Resource<Model> limeConcreteStairsOuter();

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

        @Nullable Resource<Model> limeWoolSlab();

        @Nullable Resource<Model> limeWoolSlabTop();

        @Nullable Resource<Model> limeWoolStairs();

        @Nullable Resource<Model> limeWoolStairsInner();

        @Nullable Resource<Model> limeWoolStairsOuter();

        @Nullable Resource<Model> lodestone();

        @Nullable Resource<Model> loom();

        @Nullable Resource<Model> magentaBedFoot();

        @Nullable Resource<Model> magentaBedHead();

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

        @Nullable Resource<Model> magentaConcreteSlab();

        @Nullable Resource<Model> magentaConcreteSlabTop();

        @Nullable Resource<Model> magentaConcreteStairs();

        @Nullable Resource<Model> magentaConcreteStairsInner();

        @Nullable Resource<Model> magentaConcreteStairsOuter();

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

        @Nullable Resource<Model> magentaWoolSlab();

        @Nullable Resource<Model> magentaWoolSlabTop();

        @Nullable Resource<Model> magentaWoolStairs();

        @Nullable Resource<Model> magentaWoolStairsInner();

        @Nullable Resource<Model> magentaWoolStairsOuter();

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

        @Nullable Resource<Model> mangroveHangingSignAttachedRot0();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot1();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot2();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot3();

        @Nullable Resource<Model> mangroveHangingSignRot0();

        @Nullable Resource<Model> mangroveHangingSignRot1();

        @Nullable Resource<Model> mangroveHangingSignRot2();

        @Nullable Resource<Model> mangroveHangingSignRot3();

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

        @Nullable Resource<Model> mangroveShelf();

        @Nullable Resource<Model> mangroveShelfCenter();

        @Nullable Resource<Model> mangroveShelfInventory();

        @Nullable Resource<Model> mangroveShelfLeft();

        @Nullable Resource<Model> mangroveShelfRight();

        @Nullable Resource<Model> mangroveShelfUnconnected();

        @Nullable Resource<Model> mangroveShelfUnpowered();

        @Nullable Resource<Model> mangroveSignRot0();

        @Nullable Resource<Model> mangroveSignRot1();

        @Nullable Resource<Model> mangroveSignRot2();

        @Nullable Resource<Model> mangroveSignRot3();

        @Nullable Resource<Model> mangroveSlab();

        @Nullable Resource<Model> mangroveSlabTop();

        @Nullable Resource<Model> mangroveStairs();

        @Nullable Resource<Model> mangroveStairsInner();

        @Nullable Resource<Model> mangroveStairsOuter();

        @Nullable Resource<Model> mangroveTrapdoorBottom();

        @Nullable Resource<Model> mangroveTrapdoorOpen();

        @Nullable Resource<Model> mangroveTrapdoorTop();

        @Nullable Resource<Model> mangroveWallHangingSign();

        @Nullable Resource<Model> mangroveWallSign();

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

        @Nullable Resource<Model> oakHangingSignAttachedRot0();

        @Nullable Resource<Model> oakHangingSignAttachedRot1();

        @Nullable Resource<Model> oakHangingSignAttachedRot2();

        @Nullable Resource<Model> oakHangingSignAttachedRot3();

        @Nullable Resource<Model> oakHangingSignRot0();

        @Nullable Resource<Model> oakHangingSignRot1();

        @Nullable Resource<Model> oakHangingSignRot2();

        @Nullable Resource<Model> oakHangingSignRot3();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakLogHorizontal();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakPressurePlateDown();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakShelf();

        @Nullable Resource<Model> oakShelfCenter();

        @Nullable Resource<Model> oakShelfInventory();

        @Nullable Resource<Model> oakShelfLeft();

        @Nullable Resource<Model> oakShelfRight();

        @Nullable Resource<Model> oakShelfUnconnected();

        @Nullable Resource<Model> oakShelfUnpowered();

        @Nullable Resource<Model> oakSignRot0();

        @Nullable Resource<Model> oakSignRot1();

        @Nullable Resource<Model> oakSignRot2();

        @Nullable Resource<Model> oakSignRot3();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakSlabTop();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakStairsInner();

        @Nullable Resource<Model> oakStairsOuter();

        @Nullable Resource<Model> oakTrapdoorBottom();

        @Nullable Resource<Model> oakTrapdoorOpen();

        @Nullable Resource<Model> oakTrapdoorTop();

        @Nullable Resource<Model> oakWallHangingSign();

        @Nullable Resource<Model> oakWallSign();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> observerOn();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ochreFroglight();

        @Nullable Resource<Model> ochreFroglightHorizontal();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBedFoot();

        @Nullable Resource<Model> orangeBedHead();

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

        @Nullable Resource<Model> orangeConcreteSlab();

        @Nullable Resource<Model> orangeConcreteSlabTop();

        @Nullable Resource<Model> orangeConcreteStairs();

        @Nullable Resource<Model> orangeConcreteStairsInner();

        @Nullable Resource<Model> orangeConcreteStairsOuter();

        @Nullable Resource<Model> orangeGlazedTerracotta();

        @Nullable Resource<Model> orangePoplarLeaves();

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

        @Nullable Resource<Model> orangeWoolSlab();

        @Nullable Resource<Model> orangeWoolSlabTop();

        @Nullable Resource<Model> orangeWoolStairs();

        @Nullable Resource<Model> orangeWoolStairsInner();

        @Nullable Resource<Model> orangeWoolStairsOuter();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> orientableWithBottom();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedChiseledCopper();

        @Nullable Resource<Model> oxidizedCopper();

        @Nullable Resource<Model> oxidizedCopperBarsCap();

        @Nullable Resource<Model> oxidizedCopperBarsCapAlt();

        @Nullable Resource<Model> oxidizedCopperBarsPost();

        @Nullable Resource<Model> oxidizedCopperBarsPostEnds();

        @Nullable Resource<Model> oxidizedCopperBarsSide();

        @Nullable Resource<Model> oxidizedCopperBarsSideAlt();

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperBulbLit();

        @Nullable Resource<Model> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> oxidizedCopperBulbPowered();

        @Nullable Resource<Model> oxidizedCopperChain();

        @Nullable Resource<Model> oxidizedCopperChest();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopRight();

        @Nullable Resource<Model> oxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> oxidizedCopperGolemStatue();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperLantern();

        @Nullable Resource<Model> oxidizedCopperLanternHanging();

        @Nullable Resource<Model> oxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> oxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> oxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperSlabTop();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> oxidizedCutCopperStairsInner();

        @Nullable Resource<Model> oxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> oxidizedLightningRod();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> packedIceBrickSlab();

        @Nullable Resource<Model> packedIceBrickSlabTop();

        @Nullable Resource<Model> packedIceBrickStairs();

        @Nullable Resource<Model> packedIceBrickStairsInner();

        @Nullable Resource<Model> packedIceBrickStairsOuter();

        @Nullable Resource<Model> packedIceBrickWallInventory();

        @Nullable Resource<Model> packedIceBrickWallPost();

        @Nullable Resource<Model> packedIceBrickWallSide();

        @Nullable Resource<Model> packedIceBrickWallSideTall();

        @Nullable Resource<Model> packedIceBricks();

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

        @Nullable Resource<Model> paleOakHangingSignAttachedRot0();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot1();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot2();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot3();

        @Nullable Resource<Model> paleOakHangingSignRot0();

        @Nullable Resource<Model> paleOakHangingSignRot1();

        @Nullable Resource<Model> paleOakHangingSignRot2();

        @Nullable Resource<Model> paleOakHangingSignRot3();

        @Nullable Resource<Model> paleOakLeaves();

        @Nullable Resource<Model> paleOakLog();

        @Nullable Resource<Model> paleOakLogHorizontal();

        @Nullable Resource<Model> paleOakPlanks();

        @Nullable Resource<Model> paleOakPressurePlate();

        @Nullable Resource<Model> paleOakPressurePlateDown();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakShelf();

        @Nullable Resource<Model> paleOakShelfCenter();

        @Nullable Resource<Model> paleOakShelfInventory();

        @Nullable Resource<Model> paleOakShelfLeft();

        @Nullable Resource<Model> paleOakShelfRight();

        @Nullable Resource<Model> paleOakShelfUnconnected();

        @Nullable Resource<Model> paleOakShelfUnpowered();

        @Nullable Resource<Model> paleOakSignRot0();

        @Nullable Resource<Model> paleOakSignRot1();

        @Nullable Resource<Model> paleOakSignRot2();

        @Nullable Resource<Model> paleOakSignRot3();

        @Nullable Resource<Model> paleOakSlab();

        @Nullable Resource<Model> paleOakSlabTop();

        @Nullable Resource<Model> paleOakStairs();

        @Nullable Resource<Model> paleOakStairsInner();

        @Nullable Resource<Model> paleOakStairsOuter();

        @Nullable Resource<Model> paleOakTrapdoorBottom();

        @Nullable Resource<Model> paleOakTrapdoorOpen();

        @Nullable Resource<Model> paleOakTrapdoorTop();

        @Nullable Resource<Model> paleOakWallHangingSign();

        @Nullable Resource<Model> paleOakWallSign();

        @Nullable Resource<Model> paleOakWood();

        @Nullable Resource<Model> pearlescentFroglight();

        @Nullable Resource<Model> pearlescentFroglightHorizontal();

        @Nullable Resource<Model> peonyBottom();

        @Nullable Resource<Model> peonyTop();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> petrifiedOakSlabTop();

        @Nullable Resource<Model> pinkBedFoot();

        @Nullable Resource<Model> pinkBedHead();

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

        @Nullable Resource<Model> pinkConcreteSlab();

        @Nullable Resource<Model> pinkConcreteSlabTop();

        @Nullable Resource<Model> pinkConcreteStairs();

        @Nullable Resource<Model> pinkConcreteStairsInner();

        @Nullable Resource<Model> pinkConcreteStairsOuter();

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

        @Nullable Resource<Model> pinkWoolSlab();

        @Nullable Resource<Model> pinkWoolSlabTop();

        @Nullable Resource<Model> pinkWoolStairs();

        @Nullable Resource<Model> pinkWoolStairsInner();

        @Nullable Resource<Model> pinkWoolStairsOuter();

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

        @Nullable Resource<Model> polishedCalcite();

        @Nullable Resource<Model> polishedCalciteBrickSlab();

        @Nullable Resource<Model> polishedCalciteBrickSlabTop();

        @Nullable Resource<Model> polishedCalciteBrickStairs();

        @Nullable Resource<Model> polishedCalciteBrickStairsInner();

        @Nullable Resource<Model> polishedCalciteBrickStairsOuter();

        @Nullable Resource<Model> polishedCalciteBrickWallInventory();

        @Nullable Resource<Model> polishedCalciteBrickWallPost();

        @Nullable Resource<Model> polishedCalciteBrickWallSide();

        @Nullable Resource<Model> polishedCalciteBrickWallSideTall();

        @Nullable Resource<Model> polishedCalciteBricks();

        @Nullable Resource<Model> polishedCalciteSlab();

        @Nullable Resource<Model> polishedCalciteSlabDouble();

        @Nullable Resource<Model> polishedCalciteSlabTop();

        @Nullable Resource<Model> polishedCalciteStairs();

        @Nullable Resource<Model> polishedCalciteStairsInner();

        @Nullable Resource<Model> polishedCalciteStairsOuter();

        @Nullable Resource<Model> polishedCalciteWallInventory();

        @Nullable Resource<Model> polishedCalciteWallPost();

        @Nullable Resource<Model> polishedCalciteWallSide();

        @Nullable Resource<Model> polishedCalciteWallSideTall();

        @Nullable Resource<Model> polishedCinnabar();

        @Nullable Resource<Model> polishedCinnabarSlab();

        @Nullable Resource<Model> polishedCinnabarSlabTop();

        @Nullable Resource<Model> polishedCinnabarStairs();

        @Nullable Resource<Model> polishedCinnabarStairsInner();

        @Nullable Resource<Model> polishedCinnabarStairsOuter();

        @Nullable Resource<Model> polishedCinnabarWallInventory();

        @Nullable Resource<Model> polishedCinnabarWallPost();

        @Nullable Resource<Model> polishedCinnabarWallSide();

        @Nullable Resource<Model> polishedCinnabarWallSideTall();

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

        @Nullable Resource<Model> polishedSulfur();

        @Nullable Resource<Model> polishedSulfurSlab();

        @Nullable Resource<Model> polishedSulfurSlabTop();

        @Nullable Resource<Model> polishedSulfurStairs();

        @Nullable Resource<Model> polishedSulfurStairsInner();

        @Nullable Resource<Model> polishedSulfurStairsOuter();

        @Nullable Resource<Model> polishedSulfurWallInventory();

        @Nullable Resource<Model> polishedSulfurWallPost();

        @Nullable Resource<Model> polishedSulfurWallSide();

        @Nullable Resource<Model> polishedSulfurWallSideTall();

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

        @Nullable Resource<Model> poplarButton();

        @Nullable Resource<Model> poplarButtonInventory();

        @Nullable Resource<Model> poplarButtonPressed();

        @Nullable Resource<Model> poplarDoorBottomLeft();

        @Nullable Resource<Model> poplarDoorBottomLeftOpen();

        @Nullable Resource<Model> poplarDoorBottomRight();

        @Nullable Resource<Model> poplarDoorBottomRightOpen();

        @Nullable Resource<Model> poplarDoorTopLeft();

        @Nullable Resource<Model> poplarDoorTopLeftOpen();

        @Nullable Resource<Model> poplarDoorTopRight();

        @Nullable Resource<Model> poplarDoorTopRightOpen();

        @Nullable Resource<Model> poplarFenceGate();

        @Nullable Resource<Model> poplarFenceGateOpen();

        @Nullable Resource<Model> poplarFenceGateWall();

        @Nullable Resource<Model> poplarFenceGateWallOpen();

        @Nullable Resource<Model> poplarFenceInventory();

        @Nullable Resource<Model> poplarFencePost();

        @Nullable Resource<Model> poplarFenceSide();

        @Nullable Resource<Model> poplarHangingSignAttachedRot0();

        @Nullable Resource<Model> poplarHangingSignAttachedRot1();

        @Nullable Resource<Model> poplarHangingSignAttachedRot2();

        @Nullable Resource<Model> poplarHangingSignAttachedRot3();

        @Nullable Resource<Model> poplarHangingSignRot0();

        @Nullable Resource<Model> poplarHangingSignRot1();

        @Nullable Resource<Model> poplarHangingSignRot2();

        @Nullable Resource<Model> poplarHangingSignRot3();

        @Nullable Resource<Model> poplarLog();

        @Nullable Resource<Model> poplarLogHorizontal();

        @Nullable Resource<Model> poplarPlanks();

        @Nullable Resource<Model> poplarPressurePlate();

        @Nullable Resource<Model> poplarPressurePlateDown();

        @Nullable Resource<Model> poplarSapling();

        @Nullable Resource<Model> poplarShelf();

        @Nullable Resource<Model> poplarShelfCenter();

        @Nullable Resource<Model> poplarShelfInventory();

        @Nullable Resource<Model> poplarShelfLeft();

        @Nullable Resource<Model> poplarShelfRight();

        @Nullable Resource<Model> poplarShelfUnconnected();

        @Nullable Resource<Model> poplarShelfUnpowered();

        @Nullable Resource<Model> poplarSignRot0();

        @Nullable Resource<Model> poplarSignRot1();

        @Nullable Resource<Model> poplarSignRot2();

        @Nullable Resource<Model> poplarSignRot3();

        @Nullable Resource<Model> poplarSlab();

        @Nullable Resource<Model> poplarSlabTop();

        @Nullable Resource<Model> poplarStairs();

        @Nullable Resource<Model> poplarStairsInner();

        @Nullable Resource<Model> poplarStairsOuter();

        @Nullable Resource<Model> poplarTrapdoorBottom();

        @Nullable Resource<Model> poplarTrapdoorOpen();

        @Nullable Resource<Model> poplarTrapdoorTop();

        @Nullable Resource<Model> poplarWallHangingSign();

        @Nullable Resource<Model> poplarWallSign();

        @Nullable Resource<Model> poplarWood();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> potentSulfur();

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

        @Nullable Resource<Model> pottedClosedEyeblossom();

        @Nullable Resource<Model> pottedCornflower();

        @Nullable Resource<Model> pottedCrimsonFungus();

        @Nullable Resource<Model> pottedCrimsonRoots();

        @Nullable Resource<Model> pottedDandelion();

        @Nullable Resource<Model> pottedDarkOakSapling();

        @Nullable Resource<Model> pottedDeadBush();

        @Nullable Resource<Model> pottedFern();

        @Nullable Resource<Model> pottedFloweringAzaleaBush();

        @Nullable Resource<Model> pottedGoldenDandelion();

        @Nullable Resource<Model> pottedJungleSapling();

        @Nullable Resource<Model> pottedLilyOfTheValley();

        @Nullable Resource<Model> pottedMangrovePropagule();

        @Nullable Resource<Model> pottedOakSapling();

        @Nullable Resource<Model> pottedOpenEyeblossom();

        @Nullable Resource<Model> pottedOrangeTulip();

        @Nullable Resource<Model> pottedOxeyeDaisy();

        @Nullable Resource<Model> pottedPaleOakSapling();

        @Nullable Resource<Model> pottedPinkTulip();

        @Nullable Resource<Model> pottedPoplarSapling();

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

        @Nullable Resource<Model> purpleBedFoot();

        @Nullable Resource<Model> purpleBedHead();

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

        @Nullable Resource<Model> purpleConcreteSlab();

        @Nullable Resource<Model> purpleConcreteSlabTop();

        @Nullable Resource<Model> purpleConcreteStairs();

        @Nullable Resource<Model> purpleConcreteStairsInner();

        @Nullable Resource<Model> purpleConcreteStairsOuter();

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

        @Nullable Resource<Model> purpleWoolSlab();

        @Nullable Resource<Model> purpleWoolSlabTop();

        @Nullable Resource<Model> purpleWoolStairs();

        @Nullable Resource<Model> purpleWoolStairsInner();

        @Nullable Resource<Model> purpleWoolStairsOuter();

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

        @Nullable Resource<Model> redBedFoot();

        @Nullable Resource<Model> redBedHead();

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

        @Nullable Resource<Model> redConcreteSlab();

        @Nullable Resource<Model> redConcreteSlabTop();

        @Nullable Resource<Model> redConcreteStairs();

        @Nullable Resource<Model> redConcreteStairsInner();

        @Nullable Resource<Model> redConcreteStairsOuter();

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

        @Nullable Resource<Model> redPoplarLeaves();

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

        @Nullable Resource<Model> redShrub();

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

        @Nullable Resource<Model> redWoolSlab();

        @Nullable Resource<Model> redWoolSlabTop();

        @Nullable Resource<Model> redWoolStairs();

        @Nullable Resource<Model> redWoolStairsInner();

        @Nullable Resource<Model> redWoolStairsOuter();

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

        @Nullable Resource<Model> shelfMushroomStage0();

        @Nullable Resource<Model> shelfMushroomStage1();

        @Nullable Resource<Model> shortDryGrass();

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

        @Nullable Resource<Model> snowBrickSlab();

        @Nullable Resource<Model> snowBrickSlabTop();

        @Nullable Resource<Model> snowBrickStairs();

        @Nullable Resource<Model> snowBrickStairsInner();

        @Nullable Resource<Model> snowBrickStairsOuter();

        @Nullable Resource<Model> snowBrickWallInventory();

        @Nullable Resource<Model> snowBrickWallPost();

        @Nullable Resource<Model> snowBrickWallSide();

        @Nullable Resource<Model> snowBrickWallSideTall();

        @Nullable Resource<Model> snowBricks();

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

        @Nullable Resource<Model> spruceHangingSignAttachedRot0();

        @Nullable Resource<Model> spruceHangingSignAttachedRot1();

        @Nullable Resource<Model> spruceHangingSignAttachedRot2();

        @Nullable Resource<Model> spruceHangingSignAttachedRot3();

        @Nullable Resource<Model> spruceHangingSignRot0();

        @Nullable Resource<Model> spruceHangingSignRot1();

        @Nullable Resource<Model> spruceHangingSignRot2();

        @Nullable Resource<Model> spruceHangingSignRot3();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceLogHorizontal();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> sprucePressurePlateDown();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceShelf();

        @Nullable Resource<Model> spruceShelfCenter();

        @Nullable Resource<Model> spruceShelfInventory();

        @Nullable Resource<Model> spruceShelfLeft();

        @Nullable Resource<Model> spruceShelfRight();

        @Nullable Resource<Model> spruceShelfUnconnected();

        @Nullable Resource<Model> spruceShelfUnpowered();

        @Nullable Resource<Model> spruceSignRot0();

        @Nullable Resource<Model> spruceSignRot1();

        @Nullable Resource<Model> spruceSignRot2();

        @Nullable Resource<Model> spruceSignRot3();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceSlabTop();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceStairsInner();

        @Nullable Resource<Model> spruceStairsOuter();

        @Nullable Resource<Model> spruceTrapdoorBottom();

        @Nullable Resource<Model> spruceTrapdoorOpen();

        @Nullable Resource<Model> spruceTrapdoorTop();

        @Nullable Resource<Model> spruceWallHangingSign();

        @Nullable Resource<Model> spruceWallSign();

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

        @Nullable Resource<Model> strawBedFoot();

        @Nullable Resource<Model> strawBedHead();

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

        @Nullable Resource<Model> strippedPoplarLog();

        @Nullable Resource<Model> strippedPoplarLogHorizontal();

        @Nullable Resource<Model> strippedPoplarWood();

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

        @Nullable Resource<Model> sulfur();

        @Nullable Resource<Model> sulfurBrickSlab();

        @Nullable Resource<Model> sulfurBrickSlabTop();

        @Nullable Resource<Model> sulfurBrickStairs();

        @Nullable Resource<Model> sulfurBrickStairsInner();

        @Nullable Resource<Model> sulfurBrickStairsOuter();

        @Nullable Resource<Model> sulfurBrickWallInventory();

        @Nullable Resource<Model> sulfurBrickWallPost();

        @Nullable Resource<Model> sulfurBrickWallSide();

        @Nullable Resource<Model> sulfurBrickWallSideTall();

        @Nullable Resource<Model> sulfurBricks();

        @Nullable Resource<Model> sulfurSlab();

        @Nullable Resource<Model> sulfurSlabTop();

        @Nullable Resource<Model> sulfurSpikeDownBase();

        @Nullable Resource<Model> sulfurSpikeDownFrustum();

        @Nullable Resource<Model> sulfurSpikeDownMiddle();

        @Nullable Resource<Model> sulfurSpikeDownTip();

        @Nullable Resource<Model> sulfurSpikeDownTipMerge();

        @Nullable Resource<Model> sulfurSpikeUpBase();

        @Nullable Resource<Model> sulfurSpikeUpFrustum();

        @Nullable Resource<Model> sulfurSpikeUpMiddle();

        @Nullable Resource<Model> sulfurSpikeUpTip();

        @Nullable Resource<Model> sulfurSpikeUpTipMerge();

        @Nullable Resource<Model> sulfurStairs();

        @Nullable Resource<Model> sulfurStairsInner();

        @Nullable Resource<Model> sulfurStairsOuter();

        @Nullable Resource<Model> sulfurWallInventory();

        @Nullable Resource<Model> sulfurWallPost();

        @Nullable Resource<Model> sulfurWallSide();

        @Nullable Resource<Model> sulfurWallSideTall();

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

        @Nullable Resource<Model> tallDryGrass();

        @Nullable Resource<Model> tallGrassBottom();

        @Nullable Resource<Model> tallGrassTop();

        @Nullable Resource<Model> tallSeagrassBottom();

        @Nullable Resource<Model> tallSeagrassTop();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateAnvil();

        @Nullable Resource<Model> templateAttachedHangingSignRot0();

        @Nullable Resource<Model> templateAttachedHangingSignRot1();

        @Nullable Resource<Model> templateAttachedHangingSignRot2();

        @Nullable Resource<Model> templateAttachedHangingSignRot3();

        @Nullable Resource<Model> templateAzalea();

        @Nullable Resource<Model> templateBarsCap();

        @Nullable Resource<Model> templateBarsCapAlt();

        @Nullable Resource<Model> templateBarsPost();

        @Nullable Resource<Model> templateBarsPostEnds();

        @Nullable Resource<Model> templateBarsSide();

        @Nullable Resource<Model> templateBarsSideAlt();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateBedFoot();

        @Nullable Resource<Model> templateBedHead();

        @Nullable Resource<Model> templateCakeWithCandle();

        @Nullable Resource<Model> templateCampfire();

        @Nullable Resource<Model> templateCandle();

        @Nullable Resource<Model> templateCauldronFull();

        @Nullable Resource<Model> templateCauldronLevel1();

        @Nullable Resource<Model> templateCauldronLevel2();

        @Nullable Resource<Model> templateChain();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> templateChorusFlower();

        @Nullable Resource<Model> templateCommandBlock();

        @Nullable Resource<Model> templateCubeBottomTopIndented();

        @Nullable Resource<Model> templateCustomFenceGate();

        @Nullable Resource<Model> templateCustomFenceGateOpen();

        @Nullable Resource<Model> templateCustomFenceGateWall();

        @Nullable Resource<Model> templateCustomFenceGateWallOpen();

        @Nullable Resource<Model> templateDaylightDetector();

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

        @Nullable Resource<Model> templateHangingSignRot0();

        @Nullable Resource<Model> templateHangingSignRot1();

        @Nullable Resource<Model> templateHangingSignRot2();

        @Nullable Resource<Model> templateHangingSignRot3();

        @Nullable Resource<Model> templateIcicle();

        @Nullable Resource<Model> templateIcicleBase();

        @Nullable Resource<Model> templateItemFrame();

        @Nullable Resource<Model> templateItemFrameMap();

        @Nullable Resource<Model> templateLantern();

        @Nullable Resource<Model> templateLeafLitter1();

        @Nullable Resource<Model> templateLeafLitter2();

        @Nullable Resource<Model> templateLeafLitter3();

        @Nullable Resource<Model> templateLeafLitter4();

        @Nullable Resource<Model> templateLightningRod();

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

        @Nullable Resource<Model> templateShelfBody();

        @Nullable Resource<Model> templateShelfCenter();

        @Nullable Resource<Model> templateShelfInventory();

        @Nullable Resource<Model> templateShelfLeft();

        @Nullable Resource<Model> templateShelfRight();

        @Nullable Resource<Model> templateShelfUnconnected();

        @Nullable Resource<Model> templateShelfUnpowered();

        @Nullable Resource<Model> templateSignRot0();

        @Nullable Resource<Model> templateSignRot1();

        @Nullable Resource<Model> templateSignRot2();

        @Nullable Resource<Model> templateSignRot3();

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

        @Nullable Resource<Model> templateWallHangingSign();

        @Nullable Resource<Model> templateWallPost();

        @Nullable Resource<Model> templateWallSide();

        @Nullable Resource<Model> templateWallSideTall();

        @Nullable Resource<Model> templateWallSign();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> testBlockAccept();

        @Nullable Resource<Model> testBlockFail();

        @Nullable Resource<Model> testBlockLog();

        @Nullable Resource<Model> testBlockStart();

        @Nullable Resource<Model> testInstanceBlock();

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

        @Nullable Resource<Model> trappedChest();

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

        @Nullable Resource<Model> warpedHangingSignAttachedRot0();

        @Nullable Resource<Model> warpedHangingSignAttachedRot1();

        @Nullable Resource<Model> warpedHangingSignAttachedRot2();

        @Nullable Resource<Model> warpedHangingSignAttachedRot3();

        @Nullable Resource<Model> warpedHangingSignRot0();

        @Nullable Resource<Model> warpedHangingSignRot1();

        @Nullable Resource<Model> warpedHangingSignRot2();

        @Nullable Resource<Model> warpedHangingSignRot3();

        @Nullable Resource<Model> warpedHyphae();

        @Nullable Resource<Model> warpedNylium();

        @Nullable Resource<Model> warpedPlanks();

        @Nullable Resource<Model> warpedPressurePlate();

        @Nullable Resource<Model> warpedPressurePlateDown();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedShelf();

        @Nullable Resource<Model> warpedShelfCenter();

        @Nullable Resource<Model> warpedShelfInventory();

        @Nullable Resource<Model> warpedShelfLeft();

        @Nullable Resource<Model> warpedShelfRight();

        @Nullable Resource<Model> warpedShelfUnconnected();

        @Nullable Resource<Model> warpedShelfUnpowered();

        @Nullable Resource<Model> warpedSignRot0();

        @Nullable Resource<Model> warpedSignRot1();

        @Nullable Resource<Model> warpedSignRot2();

        @Nullable Resource<Model> warpedSignRot3();

        @Nullable Resource<Model> warpedSlab();

        @Nullable Resource<Model> warpedSlabTop();

        @Nullable Resource<Model> warpedStairs();

        @Nullable Resource<Model> warpedStairsInner();

        @Nullable Resource<Model> warpedStairsOuter();

        @Nullable Resource<Model> warpedStem();

        @Nullable Resource<Model> warpedTrapdoorBottom();

        @Nullable Resource<Model> warpedTrapdoorOpen();

        @Nullable Resource<Model> warpedTrapdoorTop();

        @Nullable Resource<Model> warpedWallHangingSign();

        @Nullable Resource<Model> warpedWallSign();

        @Nullable Resource<Model> warpedWartBlock();

        @Nullable Resource<Model> water();

        @Nullable Resource<Model> waterCauldronFull();

        @Nullable Resource<Model> waterCauldronLevel1();

        @Nullable Resource<Model> waterCauldronLevel2();

        @Nullable Resource<Model> weatheredChiseledCopper();

        @Nullable Resource<Model> weatheredCopper();

        @Nullable Resource<Model> weatheredCopperBarsCap();

        @Nullable Resource<Model> weatheredCopperBarsCapAlt();

        @Nullable Resource<Model> weatheredCopperBarsPost();

        @Nullable Resource<Model> weatheredCopperBarsPostEnds();

        @Nullable Resource<Model> weatheredCopperBarsSide();

        @Nullable Resource<Model> weatheredCopperBarsSideAlt();

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperBulbLit();

        @Nullable Resource<Model> weatheredCopperBulbLitPowered();

        @Nullable Resource<Model> weatheredCopperBulbPowered();

        @Nullable Resource<Model> weatheredCopperChain();

        @Nullable Resource<Model> weatheredCopperChest();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorBottomRight();

        @Nullable Resource<Model> weatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopLeft();

        @Nullable Resource<Model> weatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopRight();

        @Nullable Resource<Model> weatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> weatheredCopperGolemStatue();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperLantern();

        @Nullable Resource<Model> weatheredCopperLanternHanging();

        @Nullable Resource<Model> weatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> weatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> weatheredCopperTrapdoorTop();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperSlabTop();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weatheredCutCopperStairsInner();

        @Nullable Resource<Model> weatheredCutCopperStairsOuter();

        @Nullable Resource<Model> weatheredLightningRod();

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

        @Nullable Resource<Model> whiteBedFoot();

        @Nullable Resource<Model> whiteBedHead();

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

        @Nullable Resource<Model> whiteConcreteSlab();

        @Nullable Resource<Model> whiteConcreteSlabTop();

        @Nullable Resource<Model> whiteConcreteStairs();

        @Nullable Resource<Model> whiteConcreteStairsInner();

        @Nullable Resource<Model> whiteConcreteStairsOuter();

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

        @Nullable Resource<Model> whiteWoolSlab();

        @Nullable Resource<Model> whiteWoolSlabTop();

        @Nullable Resource<Model> whiteWoolStairs();

        @Nullable Resource<Model> whiteWoolStairsInner();

        @Nullable Resource<Model> whiteWoolStairsOuter();

        @Nullable Resource<Model> wildflowers1();

        @Nullable Resource<Model> wildflowers2();

        @Nullable Resource<Model> wildflowers3();

        @Nullable Resource<Model> wildflowers4();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> yellowBedFoot();

        @Nullable Resource<Model> yellowBedHead();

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

        @Nullable Resource<Model> yellowConcreteSlab();

        @Nullable Resource<Model> yellowConcreteSlabTop();

        @Nullable Resource<Model> yellowConcreteStairs();

        @Nullable Resource<Model> yellowConcreteStairsInner();

        @Nullable Resource<Model> yellowConcreteStairsOuter();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowPoplarLeaves();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

        @Nullable Resource<Model> yellowWoolSlab();

        @Nullable Resource<Model> yellowWoolSlabTop();

        @Nullable Resource<Model> yellowWoolStairs();

        @Nullable Resource<Model> yellowWoolStairsInner();

        @Nullable Resource<Model> yellowWoolStairsOuter();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft2630Platform.ModelsItem {

        @Nullable Resource<Model> frostbiteSpawnEgg();

        @Nullable Resource<Model> iceBall();

        @Nullable Resource<Model> iceCrystal();

        @Nullable Resource<Model> icicle();

        @Nullable Resource<Model> musicDiscFlurry();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft2630Platform.BlockTags {

        @NotNull Feature.Tag faceOccludingIceBlocks();

        @NotNull Feature.Tag iceCaveOreReplaceables();

        @NotNull Feature.Tag iceCrevasseReplaceables();

        @NotNull Feature.Tag jukeboxContainers();

        @NotNull Feature.Tag largeIcicleReplaceable();

        @NotNull Feature.Tag meltsIcicleAbove();

        @NotNull Feature.Tag pathfindingAvoidInAir();

        @NotNull Feature.Tag pathfindingDamageCautious();

        @NotNull Feature.Tag pathfindingDamaging();

        @NotNull Feature.Tag pathfindingDropDown();

        @NotNull Feature.Tag pathfindingLeaves();

        @NotNull Feature.Tag pathfindingOpen();

        @NotNull Feature.Tag pathfindingPowderSnow();

        @NotNull Feature.Tag pathfindingRails();

        @NotNull Feature.Tag pathfindingSticky();

        @NotNull Feature.Tag triggersAmbientIceBlockSounds();

        @NotNull Feature.Tag triggersAmbientIceCrystalSounds();

        @NotNull Feature.Tag wallSideShapeOverride();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft2630Platform.ItemTags {

        @NotNull Feature.Tag frostbitePreferredWeapons();

        @NotNull Feature.Tag jukeboxContainers();

        @NotNull Feature.Tag knocksBackPlayersEvenWithZeroDamage();

        @NotNull Feature.Tag sheepWoolDyes();

        @NotNull Feature.Tag sulfurCubeArchetypeCold();

    }

    @ApiStatus.NonExtendable
    interface FluidTags extends Minecraft2630Platform.FluidTags {

        @NotNull Feature.Tag swimmable();

    }

    @ApiStatus.NonExtendable
    interface EntityTags {

        @NotNull Feature.Tag acceptsIronGolemGift();

        @NotNull Feature.Tag aquatic();

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag arthropod();

        @NotNull Feature.Tag axolotlAlwaysHostiles();

        @NotNull Feature.Tag axolotlHuntTargets();

        @NotNull Feature.Tag beehiveInhabitors();

        @NotNull Feature.Tag boat();

        @NotNull Feature.Tag burnInDaylight();

        @NotNull Feature.Tag canBreatheUnderWater();

        @NotNull Feature.Tag canEquipHarness();

        @NotNull Feature.Tag canEquipSaddle();

        @NotNull Feature.Tag canFloatWhileRidden();

        @NotNull Feature.Tag canTurnInBoats();

        @NotNull Feature.Tag canWearHorseArmor();

        @NotNull Feature.Tag canWearNautilusArmor();

        @NotNull Feature.Tag candidateForIronGolemGift();

        @NotNull Feature.Tag cannotBeAgeLocked();

        @NotNull Feature.Tag cannotBeDismountedByItemUsage();

        @NotNull Feature.Tag cannotBePushedOntoBoats();

        @NotNull Feature.Tag deflectsProjectiles();

        @NotNull Feature.Tag dismountsUnderwater();

        @NotNull Feature.Tag doesNotBreakBrittleIce();

        @NotNull Feature.Tag fallDamageImmune();

        @NotNull Feature.Tag followableFriendlyMobs();

        @NotNull Feature.Tag freezeHurtsExtraTypes();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag illager();

        @NotNull Feature.Tag illagerFriends();

        @NotNull Feature.Tag immuneToFreezing();

        @NotNull Feature.Tag immuneToInfested();

        @NotNull Feature.Tag immuneToOozing();

        @NotNull Feature.Tag immuneToPoison();

        @NotNull Feature.Tag immuneToRegeneration();

        @NotNull Feature.Tag immuneToWeakness();

        @NotNull Feature.Tag immuneToWither();

        @NotNull Feature.Tag impactProjectiles();

        @NotNull Feature.Tag invertedHealingAndHarm();

        @NotNull Feature.Tag nautilusHostiles();

        @NotNull Feature.Tag noAngerFromWindCharge();

        @NotNull Feature.Tag nonControllingRider();

        @NotNull Feature.Tag notAffectedByGeysers();

        @NotNull Feature.Tag notScaryForPufferfish();

        @NotNull Feature.Tag powderSnowWalkableMobs();

        @NotNull Feature.Tag raiders();

        @NotNull Feature.Tag redirectableProjectile();

        @NotNull Feature.Tag sensitiveToBaneOfArthropods();

        @NotNull Feature.Tag sensitiveToImpaling();

        @NotNull Feature.Tag sensitiveToSmite();

        @NotNull Feature.Tag skeletons();

        @NotNull Feature.Tag undead();

        @NotNull Feature.Tag witherFriends();

        @NotNull Feature.Tag zombies();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags extends Minecraft2630Platform.BiomeTags {

        @NotNull Feature.Tag generatedInBelowZeroRetrogen();

        @NotNull Feature.Tag isCave();

        @NotNull Feature.Tag spawnsColdVariantsUnderground();

    }

}
