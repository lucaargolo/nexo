package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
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
public interface Minecraft1120Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1110Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1110Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1110Platform.SoundsItem item();

        @NotNull Minecraft190Platform.SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft1110Platform.LootsChest chest();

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
    interface Keys {

        @NotNull Minecraft100Platform.BlockShapes blockShape();

        @NotNull Minecraft190Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft190Platform.FluidSounds fluidSound();

        @NotNull Minecraft190Platform.SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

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

        @NotNull Minecraft100Platform.ColorsDye dye();

        @NotNull Minecraft146Platform.ColorsFirework firework();

        @NotNull ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1110Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> blackConcrete();

        @NotNull Feature.Identity<BlockBase> blackConcretePowder();

        @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> blueConcrete();

        @NotNull Feature.Identity<BlockBase> blueConcretePowder();

        @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> brownConcrete();

        @NotNull Feature.Identity<BlockBase> brownConcretePowder();

        @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> cyanConcrete();

        @NotNull Feature.Identity<BlockBase> cyanConcretePowder();

        @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> grayConcrete();

        @NotNull Feature.Identity<BlockBase> grayConcretePowder();

        @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> greenConcrete();

        @NotNull Feature.Identity<BlockBase> greenConcretePowder();

        @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightBlueConcrete();

        @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayConcrete();

        @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<BlockBase> limeConcrete();

        @NotNull Feature.Identity<BlockBase> limeConcretePowder();

        @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> magentaConcrete();

        @NotNull Feature.Identity<BlockBase> magentaConcretePowder();

        @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> orangeConcrete();

        @NotNull Feature.Identity<BlockBase> orangeConcretePowder();

        @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> pinkConcrete();

        @NotNull Feature.Identity<BlockBase> pinkConcretePowder();

        @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> purpleConcrete();

        @NotNull Feature.Identity<BlockBase> purpleConcretePowder();

        @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> redConcrete();

        @NotNull Feature.Identity<BlockBase> redConcretePowder();

        @NotNull Feature.Identity<BlockBase> redGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> whiteConcrete();

        @NotNull Feature.Identity<BlockBase> whiteConcretePowder();

        @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> yellowConcrete();

        @NotNull Feature.Identity<BlockBase> yellowConcretePowder();

        @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1110Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackBed();

        @NotNull Feature.Identity<ItemBase> blackConcrete();

        @NotNull Feature.Identity<ItemBase> blackConcretePowder();

        @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> blueBed();

        @NotNull Feature.Identity<ItemBase> blueConcrete();

        @NotNull Feature.Identity<ItemBase> blueConcretePowder();

        @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> brownBed();

        @NotNull Feature.Identity<ItemBase> brownConcrete();

        @NotNull Feature.Identity<ItemBase> brownConcretePowder();

        @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanBed();

        @NotNull Feature.Identity<ItemBase> cyanConcrete();

        @NotNull Feature.Identity<ItemBase> cyanConcretePowder();

        @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> grayBed();

        @NotNull Feature.Identity<ItemBase> grayConcrete();

        @NotNull Feature.Identity<ItemBase> grayConcretePowder();

        @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> greenBed();

        @NotNull Feature.Identity<ItemBase> greenConcrete();

        @NotNull Feature.Identity<ItemBase> greenConcretePowder();

        @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> ironNugget();

        @NotNull Feature.Identity<ItemBase> knowledgeBook();

        @NotNull Feature.Identity<ItemBase> lightBlueBed();

        @NotNull Feature.Identity<ItemBase> lightBlueConcrete();

        @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayBed();

        @NotNull Feature.Identity<ItemBase> lightGrayConcrete();

        @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> limeBed();

        @NotNull Feature.Identity<ItemBase> limeConcrete();

        @NotNull Feature.Identity<ItemBase> limeConcretePowder();

        @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaBed();

        @NotNull Feature.Identity<ItemBase> magentaConcrete();

        @NotNull Feature.Identity<ItemBase> magentaConcretePowder();

        @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeBed();

        @NotNull Feature.Identity<ItemBase> orangeConcrete();

        @NotNull Feature.Identity<ItemBase> orangeConcretePowder();

        @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkBed();

        @NotNull Feature.Identity<ItemBase> pinkConcrete();

        @NotNull Feature.Identity<ItemBase> pinkConcretePowder();

        @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleBed();

        @NotNull Feature.Identity<ItemBase> purpleConcrete();

        @NotNull Feature.Identity<ItemBase> purpleConcretePowder();

        @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> redConcrete();

        @NotNull Feature.Identity<ItemBase> redConcretePowder();

        @NotNull Feature.Identity<ItemBase> redGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteBed();

        @NotNull Feature.Identity<ItemBase> whiteConcrete();

        @NotNull Feature.Identity<ItemBase> whiteConcretePowder();

        @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowBed();

        @NotNull Feature.Identity<ItemBase> yellowConcrete();

        @NotNull Feature.Identity<ItemBase> yellowConcretePowder();

        @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta();

    }

    @ApiStatus.NonExtendable
    interface ItemCategories extends Minecraft131Platform.ItemCategories {

        @NotNull Feature.Identity<ItemCategoryBase> hotbar();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1110Platform.Entities {

        @NotNull Feature.Identity<EntityBase> illusioner();

        @NotNull Feature.Identity<EntityBase> parrot();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1110Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> endPortalSpawn();

        @NotNull Feature.Identity<SoundBase> endPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> noteBlockBell();

        @NotNull Feature.Identity<SoundBase> noteBlockChime();

        @NotNull Feature.Identity<SoundBase> noteBlockFlute();

        @NotNull Feature.Identity<SoundBase> noteBlockGuitar();

        @NotNull Feature.Identity<SoundBase> noteBlockXylophone();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1110Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> boatPaddleLand();

        @NotNull Feature.Identity<SoundBase> boatPaddleWater();

        @NotNull Feature.Identity<SoundBase> enderEyeDeath();

        @NotNull Feature.Identity<SoundBase> fishingBobberRetrieve();

        @NotNull Feature.Identity<SoundBase> illusionerAmbient();

        @NotNull Feature.Identity<SoundBase> illusionerCastSpell();

        @NotNull Feature.Identity<SoundBase> illusionerDeath();

        @NotNull Feature.Identity<SoundBase> illusionerHurt();

        @NotNull Feature.Identity<SoundBase> illusionerMirrorMove();

        @NotNull Feature.Identity<SoundBase> illusionerPrepareBlindness();

        @NotNull Feature.Identity<SoundBase> illusionerPrepareMirror();

        @NotNull Feature.Identity<SoundBase> parrotAmbient();

        @NotNull Feature.Identity<SoundBase> parrotDeath();

        @NotNull Feature.Identity<SoundBase> parrotEat();

        @NotNull Feature.Identity<SoundBase> parrotFly();

        @NotNull Feature.Identity<SoundBase> parrotHurt();

        @NotNull Feature.Identity<SoundBase> parrotImitateBlaze();

        @NotNull Feature.Identity<SoundBase> parrotImitateCreeper();

        @NotNull Feature.Identity<SoundBase> parrotImitateElderGuardian();

        @NotNull Feature.Identity<SoundBase> parrotImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> parrotImitateEndermite();

        @NotNull Feature.Identity<SoundBase> parrotImitateEvoker();

        @NotNull Feature.Identity<SoundBase> parrotImitateGhast();

        @NotNull Feature.Identity<SoundBase> parrotImitateHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateIllusioner();

        @NotNull Feature.Identity<SoundBase> parrotImitateMagmaCube();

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

        @NotNull Feature.Identity<SoundBase> playerHurtDrown();

        @NotNull Feature.Identity<SoundBase> playerHurtOnFire();

    }

    @ApiStatus.NonExtendable
    interface SoundsUi extends Minecraft100Platform.SoundsUi {

        @NotNull Feature.Identity<SoundBase> toastChallengeComplete();

        @NotNull Feature.Identity<SoundBase> toastIn();

        @NotNull Feature.Identity<SoundBase> toastOut();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1110Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> blackConcrete();

        @NotNull Feature.Identity<LootBase> blackConcretePowder();

        @NotNull Feature.Identity<LootBase> blackGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> blueConcrete();

        @NotNull Feature.Identity<LootBase> blueConcretePowder();

        @NotNull Feature.Identity<LootBase> blueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> brownConcrete();

        @NotNull Feature.Identity<LootBase> brownConcretePowder();

        @NotNull Feature.Identity<LootBase> brownGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> cyanConcrete();

        @NotNull Feature.Identity<LootBase> cyanConcretePowder();

        @NotNull Feature.Identity<LootBase> cyanGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> grayConcrete();

        @NotNull Feature.Identity<LootBase> grayConcretePowder();

        @NotNull Feature.Identity<LootBase> grayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> greenConcrete();

        @NotNull Feature.Identity<LootBase> greenConcretePowder();

        @NotNull Feature.Identity<LootBase> greenGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightBlueConcrete();

        @NotNull Feature.Identity<LootBase> lightBlueConcretePowder();

        @NotNull Feature.Identity<LootBase> lightBlueGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayConcrete();

        @NotNull Feature.Identity<LootBase> lightGrayConcretePowder();

        @NotNull Feature.Identity<LootBase> limeConcrete();

        @NotNull Feature.Identity<LootBase> limeConcretePowder();

        @NotNull Feature.Identity<LootBase> limeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> magentaConcrete();

        @NotNull Feature.Identity<LootBase> magentaConcretePowder();

        @NotNull Feature.Identity<LootBase> magentaGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> orangeConcrete();

        @NotNull Feature.Identity<LootBase> orangeConcretePowder();

        @NotNull Feature.Identity<LootBase> orangeGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> pinkConcrete();

        @NotNull Feature.Identity<LootBase> pinkConcretePowder();

        @NotNull Feature.Identity<LootBase> pinkGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> purpleConcrete();

        @NotNull Feature.Identity<LootBase> purpleConcretePowder();

        @NotNull Feature.Identity<LootBase> purpleGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> redConcrete();

        @NotNull Feature.Identity<LootBase> redConcretePowder();

        @NotNull Feature.Identity<LootBase> redGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> whiteConcrete();

        @NotNull Feature.Identity<LootBase> whiteConcretePowder();

        @NotNull Feature.Identity<LootBase> whiteGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> yellowConcrete();

        @NotNull Feature.Identity<LootBase> yellowConcretePowder();

        @NotNull Feature.Identity<LootBase> yellowGlazedTerracotta();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1110Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> parrot();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1102Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> endGatewayReturn();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1110Platform.Commands {

        @NotNull Feature.Identity<CommandBase> advancement();

        @NotNull Feature.Identity<CommandBase> function();

        @NotNull Feature.Identity<CommandBase> recipe();

        @NotNull Feature.Identity<CommandBase> reload();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft191Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericFlyingSpeed();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock {

        @Nullable Resource<Image> anvilBase();

        @Nullable Resource<Image> anvilTopDamaged0();

        @Nullable Resource<Image> anvilTopDamaged1();

        @Nullable Resource<Image> anvilTopDamaged2();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> beetrootsStage0();

        @Nullable Resource<Image> beetrootsStage1();

        @Nullable Resource<Image> beetrootsStage2();

        @Nullable Resource<Image> beetrootsStage3();

        @Nullable Resource<Image> boneBlockSide();

        @Nullable Resource<Image> boneBlockTop();

        @Nullable Resource<Image> bookshelf();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brewingStandBase();

        @Nullable Resource<Image> brick();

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

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> chainCommandBlockBack();

        @Nullable Resource<Image> chainCommandBlockConditional();

        @Nullable Resource<Image> chainCommandBlockFront();

        @Nullable Resource<Image> chainCommandBlockSide();

        @Nullable Resource<Image> chorusFlower();

        @Nullable Resource<Image> chorusFlowerDead();

        @Nullable Resource<Image> chorusPlant();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobblestoneMossy();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlockBack();

        @Nullable Resource<Image> commandBlockConditional();

        @Nullable Resource<Image> commandBlockFront();

        @Nullable Resource<Image> commandBlockSide();

        @Nullable Resource<Image> comparatorOff();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> concreteBlack();

        @Nullable Resource<Image> concreteBlue();

        @Nullable Resource<Image> concreteBrown();

        @Nullable Resource<Image> concreteCyan();

        @Nullable Resource<Image> concreteGray();

        @Nullable Resource<Image> concreteGreen();

        @Nullable Resource<Image> concreteLightBlue();

        @Nullable Resource<Image> concreteLime();

        @Nullable Resource<Image> concreteMagenta();

        @Nullable Resource<Image> concreteOrange();

        @Nullable Resource<Image> concretePink();

        @Nullable Resource<Image> concretePowderBlack();

        @Nullable Resource<Image> concretePowderBlue();

        @Nullable Resource<Image> concretePowderBrown();

        @Nullable Resource<Image> concretePowderCyan();

        @Nullable Resource<Image> concretePowderGray();

        @Nullable Resource<Image> concretePowderGreen();

        @Nullable Resource<Image> concretePowderLightBlue();

        @Nullable Resource<Image> concretePowderLime();

        @Nullable Resource<Image> concretePowderMagenta();

        @Nullable Resource<Image> concretePowderOrange();

        @Nullable Resource<Image> concretePowderPink();

        @Nullable Resource<Image> concretePowderPurple();

        @Nullable Resource<Image> concretePowderRed();

        @Nullable Resource<Image> concretePowderSilver();

        @Nullable Resource<Image> concretePowderWhite();

        @Nullable Resource<Image> concretePowderYellow();

        @Nullable Resource<Image> concretePurple();

        @Nullable Resource<Image> concreteRed();

        @Nullable Resource<Image> concreteSilver();

        @Nullable Resource<Image> concreteWhite();

        @Nullable Resource<Image> concreteYellow();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadbush();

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

        @Nullable Resource<Image> diamondBlock();

        @Nullable Resource<Image> diamondOre();

        @Nullable Resource<Image> dirt();

        @Nullable Resource<Image> dirtPodzolSide();

        @Nullable Resource<Image> dirtPodzolTop();

        @Nullable Resource<Image> dispenserFrontHorizontal();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> doorAcaciaLower();

        @Nullable Resource<Image> doorAcaciaUpper();

        @Nullable Resource<Image> doorBirchLower();

        @Nullable Resource<Image> doorBirchUpper();

        @Nullable Resource<Image> doorDarkOakLower();

        @Nullable Resource<Image> doorDarkOakUpper();

        @Nullable Resource<Image> doorIronLower();

        @Nullable Resource<Image> doorIronUpper();

        @Nullable Resource<Image> doorJungleLower();

        @Nullable Resource<Image> doorJungleUpper();

        @Nullable Resource<Image> doorSpruceLower();

        @Nullable Resource<Image> doorSpruceUpper();

        @Nullable Resource<Image> doorWoodLower();

        @Nullable Resource<Image> doorWoodUpper();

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

        @Nullable Resource<Image> dragonEgg();

        @Nullable Resource<Image> dropperFrontHorizontal();

        @Nullable Resource<Image> dropperFrontVertical();

        @Nullable Resource<Image> emeraldBlock();

        @Nullable Resource<Image> emeraldOre();

        @Nullable Resource<Image> enchantingTableBottom();

        @Nullable Resource<Image> enchantingTableSide();

        @Nullable Resource<Image> enchantingTableTop();

        @Nullable Resource<Image> endBricks();

        @Nullable Resource<Image> endRod();

        @Nullable Resource<Image> endStone();

        @Nullable Resource<Image> endframeEye();

        @Nullable Resource<Image> endframeSide();

        @Nullable Resource<Image> endframeTop();

        @Nullable Resource<Image> farmlandDry();

        @Nullable Resource<Image> farmlandWet();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fireLayer0();

        @Nullable Resource<Image> fireLayer1();

        @Nullable Resource<Image> flowerAllium();

        @Nullable Resource<Image> flowerBlueOrchid();

        @Nullable Resource<Image> flowerDandelion();

        @Nullable Resource<Image> flowerHoustonia();

        @Nullable Resource<Image> flowerOxeyeDaisy();

        @Nullable Resource<Image> flowerPaeonia();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> flowerRose();

        @Nullable Resource<Image> flowerTulipOrange();

        @Nullable Resource<Image> flowerTulipPink();

        @Nullable Resource<Image> flowerTulipRed();

        @Nullable Resource<Image> flowerTulipWhite();

        @Nullable Resource<Image> frostedIce0();

        @Nullable Resource<Image> frostedIce1();

        @Nullable Resource<Image> frostedIce2();

        @Nullable Resource<Image> frostedIce3();

        @Nullable Resource<Image> furnaceFrontOff();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> glass();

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

        @Nullable Resource<Image> glassPaneTop();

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

        @Nullable Resource<Image> glazedTerracottaBlack();

        @Nullable Resource<Image> glazedTerracottaBlue();

        @Nullable Resource<Image> glazedTerracottaBrown();

        @Nullable Resource<Image> glazedTerracottaCyan();

        @Nullable Resource<Image> glazedTerracottaGray();

        @Nullable Resource<Image> glazedTerracottaGreen();

        @Nullable Resource<Image> glazedTerracottaLightBlue();

        @Nullable Resource<Image> glazedTerracottaLime();

        @Nullable Resource<Image> glazedTerracottaMagenta();

        @Nullable Resource<Image> glazedTerracottaOrange();

        @Nullable Resource<Image> glazedTerracottaPink();

        @Nullable Resource<Image> glazedTerracottaPurple();

        @Nullable Resource<Image> glazedTerracottaRed();

        @Nullable Resource<Image> glazedTerracottaSilver();

        @Nullable Resource<Image> glazedTerracottaWhite();

        @Nullable Resource<Image> glazedTerracottaYellow();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> grassPathSide();

        @Nullable Resource<Image> grassPathTop();

        @Nullable Resource<Image> grassSide();

        @Nullable Resource<Image> grassSideOverlay();

        @Nullable Resource<Image> grassSideSnowed();

        @Nullable Resource<Image> grassTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> hardenedClay();

        @Nullable Resource<Image> hardenedClayStainedBlack();

        @Nullable Resource<Image> hardenedClayStainedBlue();

        @Nullable Resource<Image> hardenedClayStainedBrown();

        @Nullable Resource<Image> hardenedClayStainedCyan();

        @Nullable Resource<Image> hardenedClayStainedGray();

        @Nullable Resource<Image> hardenedClayStainedGreen();

        @Nullable Resource<Image> hardenedClayStainedLightBlue();

        @Nullable Resource<Image> hardenedClayStainedLime();

        @Nullable Resource<Image> hardenedClayStainedMagenta();

        @Nullable Resource<Image> hardenedClayStainedOrange();

        @Nullable Resource<Image> hardenedClayStainedPink();

        @Nullable Resource<Image> hardenedClayStainedPurple();

        @Nullable Resource<Image> hardenedClayStainedRed();

        @Nullable Resource<Image> hardenedClayStainedSilver();

        @Nullable Resource<Image> hardenedClayStainedWhite();

        @Nullable Resource<Image> hardenedClayStainedYellow();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> icePacked();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> ironTrapdoor();

        @Nullable Resource<Image> itemframeBackground();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> leavesAcacia();

        @Nullable Resource<Image> leavesBigOak();

        @Nullable Resource<Image> leavesBirch();

        @Nullable Resource<Image> leavesJungle();

        @Nullable Resource<Image> leavesOak();

        @Nullable Resource<Image> leavesSpruce();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> logAcacia();

        @Nullable Resource<Image> logAcaciaTop();

        @Nullable Resource<Image> logBigOak();

        @Nullable Resource<Image> logBigOakTop();

        @Nullable Resource<Image> logBirch();

        @Nullable Resource<Image> logBirchTop();

        @Nullable Resource<Image> logJungle();

        @Nullable Resource<Image> logJungleTop();

        @Nullable Resource<Image> logOak();

        @Nullable Resource<Image> logOakTop();

        @Nullable Resource<Image> logSpruce();

        @Nullable Resource<Image> logSpruceTop();

        @Nullable Resource<Image> magma();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStemConnected();

        @Nullable Resource<Image> melonStemDisconnected();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mobSpawner();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomBlockSkinBrown();

        @Nullable Resource<Image> mushroomBlockSkinRed();

        @Nullable Resource<Image> mushroomBlockSkinStem();

        @Nullable Resource<Image> mushroomBrown();

        @Nullable Resource<Image> mushroomRed();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherWartBlock();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteblock();

        @Nullable Resource<Image> observerBack();

        @Nullable Resource<Image> observerBackLit();

        @Nullable Resource<Image> observerFront();

        @Nullable Resource<Image> observerSide();

        @Nullable Resource<Image> observerTop();

        @Nullable Resource<Image> obsidian();

        @Nullable Resource<Image> pistonBottom();

        @Nullable Resource<Image> pistonInner();

        @Nullable Resource<Image> pistonSide();

        @Nullable Resource<Image> pistonTopNormal();

        @Nullable Resource<Image> pistonTopSticky();

        @Nullable Resource<Image> planksAcacia();

        @Nullable Resource<Image> planksBigOak();

        @Nullable Resource<Image> planksBirch();

        @Nullable Resource<Image> planksJungle();

        @Nullable Resource<Image> planksOak();

        @Nullable Resource<Image> planksSpruce();

        @Nullable Resource<Image> portal();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> prismarineBricks();

        @Nullable Resource<Image> prismarineDark();

        @Nullable Resource<Image> prismarineRough();

        @Nullable Resource<Image> pumpkinFaceOff();

        @Nullable Resource<Image> pumpkinFaceOn();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStemConnected();

        @Nullable Resource<Image> pumpkinStemDisconnected();

        @Nullable Resource<Image> pumpkinTop();

        @Nullable Resource<Image> purpurBlock();

        @Nullable Resource<Image> purpurPillar();

        @Nullable Resource<Image> purpurPillarTop();

        @Nullable Resource<Image> quartzBlockBottom();

        @Nullable Resource<Image> quartzBlockChiseled();

        @Nullable Resource<Image> quartzBlockChiseledTop();

        @Nullable Resource<Image> quartzBlockLines();

        @Nullable Resource<Image> quartzBlockLinesTop();

        @Nullable Resource<Image> quartzBlockSide();

        @Nullable Resource<Image> quartzBlockTop();

        @Nullable Resource<Image> quartzOre();

        @Nullable Resource<Image> railActivator();

        @Nullable Resource<Image> railActivatorPowered();

        @Nullable Resource<Image> railDetector();

        @Nullable Resource<Image> railDetectorPowered();

        @Nullable Resource<Image> railGolden();

        @Nullable Resource<Image> railGoldenPowered();

        @Nullable Resource<Image> railNormal();

        @Nullable Resource<Image> railNormalTurned();

        @Nullable Resource<Image> redNetherBrick();

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> redSandstoneBottom();

        @Nullable Resource<Image> redSandstoneCarved();

        @Nullable Resource<Image> redSandstoneNormal();

        @Nullable Resource<Image> redSandstoneSmooth();

        @Nullable Resource<Image> redSandstoneTop();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustDot();

        @Nullable Resource<Image> redstoneDustLine0();

        @Nullable Resource<Image> redstoneDustLine1();

        @Nullable Resource<Image> redstoneDustOverlay();

        @Nullable Resource<Image> redstoneLampOff();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> redstoneTorchOn();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeaterOff();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> repeatingCommandBlockBack();

        @Nullable Resource<Image> repeatingCommandBlockConditional();

        @Nullable Resource<Image> repeatingCommandBlockFront();

        @Nullable Resource<Image> repeatingCommandBlockSide();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneCarved();

        @Nullable Resource<Image> sandstoneNormal();

        @Nullable Resource<Image> sandstoneSmooth();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> saplingAcacia();

        @Nullable Resource<Image> saplingBirch();

        @Nullable Resource<Image> saplingJungle();

        @Nullable Resource<Image> saplingOak();

        @Nullable Resource<Image> saplingRoofedOak();

        @Nullable Resource<Image> saplingSpruce();

        @Nullable Resource<Image> seaLantern();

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

        @Nullable Resource<Image> slime();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> spongeWet();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneAndesite();

        @Nullable Resource<Image> stoneAndesiteSmooth();

        @Nullable Resource<Image> stoneDiorite();

        @Nullable Resource<Image> stoneDioriteSmooth();

        @Nullable Resource<Image> stoneGranite();

        @Nullable Resource<Image> stoneGraniteSmooth();

        @Nullable Resource<Image> stoneSlabSide();

        @Nullable Resource<Image> stoneSlabTop();

        @Nullable Resource<Image> stonebrick();

        @Nullable Resource<Image> stonebrickCarved();

        @Nullable Resource<Image> stonebrickCracked();

        @Nullable Resource<Image> stonebrickMossy();

        @Nullable Resource<Image> structureBlock();

        @Nullable Resource<Image> structureBlockCorner();

        @Nullable Resource<Image> structureBlockData();

        @Nullable Resource<Image> structureBlockLoad();

        @Nullable Resource<Image> structureBlockSave();

        @Nullable Resource<Image> tallgrass();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torchOn();

        @Nullable Resource<Image> trapdoor();

        @Nullable Resource<Image> tripWire();

        @Nullable Resource<Image> tripWireSource();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterOverlay();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> waterlily();

        @Nullable Resource<Image> web();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> woolColoredBlack();

        @Nullable Resource<Image> woolColoredBlue();

        @Nullable Resource<Image> woolColoredBrown();

        @Nullable Resource<Image> woolColoredCyan();

        @Nullable Resource<Image> woolColoredGray();

        @Nullable Resource<Image> woolColoredGreen();

        @Nullable Resource<Image> woolColoredLightBlue();

        @Nullable Resource<Image> woolColoredLime();

        @Nullable Resource<Image> woolColoredMagenta();

        @Nullable Resource<Image> woolColoredOrange();

        @Nullable Resource<Image> woolColoredPink();

        @Nullable Resource<Image> woolColoredPurple();

        @Nullable Resource<Image> woolColoredRed();

        @Nullable Resource<Image> woolColoredSilver();

        @Nullable Resource<Image> woolColoredWhite();

        @Nullable Resource<Image> woolColoredYellow();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1110Platform.ImagesEntity {

        @Nullable Resource<Image> bedBlack();

        @Nullable Resource<Image> bedBlue();

        @Nullable Resource<Image> bedBrown();

        @Nullable Resource<Image> bedCyan();

        @Nullable Resource<Image> bedGray();

        @Nullable Resource<Image> bedGreen();

        @Nullable Resource<Image> bedLightBlue();

        @Nullable Resource<Image> bedLime();

        @Nullable Resource<Image> bedMagenta();

        @Nullable Resource<Image> bedOrange();

        @Nullable Resource<Image> bedPink();

        @Nullable Resource<Image> bedPurple();

        @Nullable Resource<Image> bedRed();

        @Nullable Resource<Image> bedSilver();

        @Nullable Resource<Image> bedWhite();

        @Nullable Resource<Image> bedYellow();

        @Nullable Resource<Image> illagerIllusionist();

        @Nullable Resource<Image> parrotParrotBlue();

        @Nullable Resource<Image> parrotParrotGreen();

        @Nullable Resource<Image> parrotParrotGrey();

        @Nullable Resource<Image> parrotParrotRedBlue();

        @Nullable Resource<Image> parrotParrotYellowBlue();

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

        @Nullable Resource<Image> containerRecipeBackground();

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

        @Nullable Resource<Image> titleMinecraft();

        @Nullable Resource<Image> titleMojang();

        @Nullable Resource<Image> toasts();

        @Nullable Resource<Image> widgets();

        @Nullable Resource<Image> worldSelection();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> appleGolden();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bannerOverlay();

        @Nullable Resource<Image> barrier();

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

        @Nullable Resource<Image> ironNugget();

        @Nullable Resource<Image> ironPickaxe();

        @Nullable Resource<Image> ironShovel();

        @Nullable Resource<Image> ironSword();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jungleBoat();

        @Nullable Resource<Image> knowledgeBook();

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

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackStainedGlassPaneNoside();

        @Nullable Resource<Model> blackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blackStainedGlassPanePost();

        @Nullable Resource<Model> blackStainedGlassPaneSide();

        @Nullable Resource<Model> blackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> block();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueGlazedTerracotta();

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

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownGlazedTerracotta();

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

        @Nullable Resource<Model> cyanConcrete();

        @Nullable Resource<Model> cyanConcretePowder();

        @Nullable Resource<Model> cyanGlazedTerracotta();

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

        @Nullable Resource<Model> glazedTerracotta();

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

        @Nullable Resource<Model> grayConcrete();

        @Nullable Resource<Model> grayConcretePowder();

        @Nullable Resource<Model> grayGlazedTerracotta();

        @Nullable Resource<Model> grayStainedGlassPaneNoside();

        @Nullable Resource<Model> grayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> grayStainedGlassPanePost();

        @Nullable Resource<Model> grayStainedGlassPaneSide();

        @Nullable Resource<Model> grayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenGlazedTerracotta();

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

        @Nullable Resource<Model> lightBlueConcrete();

        @Nullable Resource<Model> lightBlueConcretePowder();

        @Nullable Resource<Model> lightBlueGlazedTerracotta();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightBlueStainedGlassPanePost();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightPressurePlateDown();

        @Nullable Resource<Model> lightPressurePlateUp();

        @Nullable Resource<Model> limeConcrete();

        @Nullable Resource<Model> limeConcretePowder();

        @Nullable Resource<Model> limeGlazedTerracotta();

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

        @Nullable Resource<Model> magentaConcrete();

        @Nullable Resource<Model> magentaConcretePowder();

        @Nullable Resource<Model> magentaGlazedTerracotta();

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

        @Nullable Resource<Model> orangeConcrete();

        @Nullable Resource<Model> orangeConcretePowder();

        @Nullable Resource<Model> orangeGlazedTerracotta();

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

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkGlazedTerracotta();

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

        @Nullable Resource<Model> purpleConcrete();

        @Nullable Resource<Model> purpleConcretePowder();

        @Nullable Resource<Model> purpleGlazedTerracotta();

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

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redGlazedTerracotta();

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

        @Nullable Resource<Model> silverConcrete();

        @Nullable Resource<Model> silverConcretePowder();

        @Nullable Resource<Model> silverGlazedTerracotta();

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

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteGlazedTerracotta();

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

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1111Platform.ModelsItem {

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> cyanConcrete();

        @Nullable Resource<Model> cyanConcretePowder();

        @Nullable Resource<Model> cyanGlazedTerracotta();

        @Nullable Resource<Model> grayConcrete();

        @Nullable Resource<Model> grayConcretePowder();

        @Nullable Resource<Model> grayGlazedTerracotta();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> lightBlueConcrete();

        @Nullable Resource<Model> lightBlueConcretePowder();

        @Nullable Resource<Model> lightBlueGlazedTerracotta();

        @Nullable Resource<Model> limeConcrete();

        @Nullable Resource<Model> limeConcretePowder();

        @Nullable Resource<Model> limeGlazedTerracotta();

        @Nullable Resource<Model> magentaConcrete();

        @Nullable Resource<Model> magentaConcretePowder();

        @Nullable Resource<Model> magentaGlazedTerracotta();

        @Nullable Resource<Model> orangeConcrete();

        @Nullable Resource<Model> orangeConcretePowder();

        @Nullable Resource<Model> orangeGlazedTerracotta();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> purpleConcrete();

        @Nullable Resource<Model> purpleConcretePowder();

        @Nullable Resource<Model> purpleGlazedTerracotta();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> silverConcrete();

        @Nullable Resource<Model> silverConcretePowder();

        @Nullable Resource<Model> silverGlazedTerracotta();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowGlazedTerracotta();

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

        @Nullable Resource<Language> bsBa();

        @Nullable Resource<Language> caEs();

        @Nullable Resource<Language> csCz();

        @Nullable Resource<Language> cyGb();

        @Nullable Resource<Language> daDk();

        @Nullable Resource<Language> deAlg();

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

        @Nullable Resource<Language> enWs();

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

        @Nullable Resource<Language> kshDe();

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

        @Nullable Resource<Language> ocFr();

        @Nullable Resource<Language> ojCa();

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
    interface BlockMobilities extends Minecraft190Platform.BlockMobilities {

        @Nullable Key<Key.BlockMobility> pushOnly();

    }

    @ApiStatus.NonExtendable
    interface ColorsMap extends Minecraft190Platform.ColorsMap {

        @Nullable Color blackStainedHardenedClay();

        @Nullable Color blueStainedHardenedClay();

        @Nullable Color brownStainedHardenedClay();

        @Nullable Color cyanStainedHardenedClay();

        @Nullable Color grayStainedHardenedClay();

        @Nullable Color greenStainedHardenedClay();

        @Nullable Color lightBlueStainedHardenedClay();

        @Nullable Color limeStainedHardenedClay();

        @Nullable Color magentaStainedHardenedClay();

        @Nullable Color orangeStainedHardenedClay();

        @Nullable Color pinkStainedHardenedClay();

        @Nullable Color purpleStainedHardenedClay();

        @Nullable Color redStainedHardenedClay();

        @Nullable Color silverStainedHardenedClay();

        @Nullable Color whiteStainedHardenedClay();

        @Nullable Color yellowStainedHardenedClay();

    }

}
