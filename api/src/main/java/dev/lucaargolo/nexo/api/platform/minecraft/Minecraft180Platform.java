package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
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
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft180Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Minecraft172Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull Minecraft172Platform.SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull SoundsItem item();

        @NotNull Minecraft172Platform.SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft161Platform.LootsChest chest();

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

        @NotNull ImagesMisc misc();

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

        @NotNull Minecraft100Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft100Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft100Platform.FluidSounds fluidSound();

        @NotNull Minecraft172Platform.SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull Minecraft172Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft172Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> acaciaDoor();

        @NotNull Feature.Identity<BlockBase> acaciaFence();

        @NotNull Feature.Identity<BlockBase> acaciaFenceGate();

        @NotNull Feature.Identity<BlockBase> andesite();

        @NotNull Feature.Identity<BlockBase> barrier();

        @NotNull Feature.Identity<BlockBase> birchDoor();

        @NotNull Feature.Identity<BlockBase> birchFence();

        @NotNull Feature.Identity<BlockBase> birchFenceGate();

        @NotNull Feature.Identity<BlockBase> chiseledRedSandstone();

        @NotNull Feature.Identity<BlockBase> coarseDirt();

        @NotNull Feature.Identity<BlockBase> cutRedSandstone();

        @NotNull Feature.Identity<BlockBase> darkOakDoor();

        @NotNull Feature.Identity<BlockBase> darkOakFence();

        @NotNull Feature.Identity<BlockBase> darkOakFenceGate();

        @NotNull Feature.Identity<BlockBase> darkPrismarine();

        @NotNull Feature.Identity<BlockBase> diorite();

        @NotNull Feature.Identity<BlockBase> granite();

        @NotNull Feature.Identity<BlockBase> ironTrapdoor();

        @NotNull Feature.Identity<BlockBase> jungleDoor();

        @NotNull Feature.Identity<BlockBase> jungleFence();

        @NotNull Feature.Identity<BlockBase> jungleFenceGate();

        @NotNull Feature.Identity<BlockBase> polishedAndesite();

        @NotNull Feature.Identity<BlockBase> polishedDiorite();

        @NotNull Feature.Identity<BlockBase> polishedGranite();

        @NotNull Feature.Identity<BlockBase> prismarine();

        @NotNull Feature.Identity<BlockBase> prismarineBricks();

        @NotNull Feature.Identity<BlockBase> redSandstone();

        @NotNull Feature.Identity<BlockBase> redSandstoneSlab();

        @NotNull Feature.Identity<BlockBase> redSandstoneStairs();

        @NotNull Feature.Identity<BlockBase> seaLantern();

        @NotNull Feature.Identity<BlockBase> smoothRedSandstone();

        @NotNull Feature.Identity<BlockBase> spruceDoor();

        @NotNull Feature.Identity<BlockBase> spruceFence();

        @NotNull Feature.Identity<BlockBase> spruceFenceGate();

        @NotNull Feature.Identity<BlockBase> wetSponge();

        @NotNull Feature.Identity<BlockBase> whiteBanner();

        @NotNull Feature.Identity<BlockBase> whiteWallBanner();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft172Platform.Items {

        @NotNull Feature.Identity<ItemBase> acaciaDoor();

        @NotNull Feature.Identity<ItemBase> acaciaFence();

        @NotNull Feature.Identity<ItemBase> acaciaFenceGate();

        @NotNull Feature.Identity<ItemBase> andesite();

        @NotNull Feature.Identity<ItemBase> armorStand();

        @NotNull Feature.Identity<ItemBase> barrier();

        @NotNull Feature.Identity<ItemBase> birchDoor();

        @NotNull Feature.Identity<ItemBase> birchFence();

        @NotNull Feature.Identity<ItemBase> birchFenceGate();

        @NotNull Feature.Identity<ItemBase> blackBanner();

        @NotNull Feature.Identity<ItemBase> blueBanner();

        @NotNull Feature.Identity<ItemBase> brownBanner();

        @NotNull Feature.Identity<ItemBase> chiseledRedSandstone();

        @NotNull Feature.Identity<ItemBase> coarseDirt();

        @NotNull Feature.Identity<ItemBase> cookedMutton();

        @NotNull Feature.Identity<ItemBase> cookedRabbit();

        @NotNull Feature.Identity<ItemBase> cutRedSandstone();

        @NotNull Feature.Identity<ItemBase> cyanBanner();

        @NotNull Feature.Identity<ItemBase> darkOakDoor();

        @NotNull Feature.Identity<ItemBase> darkOakFence();

        @NotNull Feature.Identity<ItemBase> darkOakFenceGate();

        @NotNull Feature.Identity<ItemBase> darkPrismarine();

        @NotNull Feature.Identity<ItemBase> diorite();

        @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg();

        @NotNull Feature.Identity<ItemBase> granite();

        @NotNull Feature.Identity<ItemBase> grayBanner();

        @NotNull Feature.Identity<ItemBase> greenBanner();

        @NotNull Feature.Identity<ItemBase> guardianSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ironTrapdoor();

        @NotNull Feature.Identity<ItemBase> jungleDoor();

        @NotNull Feature.Identity<ItemBase> jungleFence();

        @NotNull Feature.Identity<ItemBase> jungleFenceGate();

        @NotNull Feature.Identity<ItemBase> lightBlueBanner();

        @NotNull Feature.Identity<ItemBase> lightGrayBanner();

        @NotNull Feature.Identity<ItemBase> limeBanner();

        @NotNull Feature.Identity<ItemBase> magentaBanner();

        @NotNull Feature.Identity<ItemBase> mutton();

        @NotNull Feature.Identity<ItemBase> orangeBanner();

        @NotNull Feature.Identity<ItemBase> pinkBanner();

        @NotNull Feature.Identity<ItemBase> polishedAndesite();

        @NotNull Feature.Identity<ItemBase> polishedDiorite();

        @NotNull Feature.Identity<ItemBase> polishedGranite();

        @NotNull Feature.Identity<ItemBase> prismarine();

        @NotNull Feature.Identity<ItemBase> prismarineBricks();

        @NotNull Feature.Identity<ItemBase> prismarineCrystals();

        @NotNull Feature.Identity<ItemBase> prismarineShard();

        @NotNull Feature.Identity<ItemBase> purpleBanner();

        @NotNull Feature.Identity<ItemBase> rabbit();

        @NotNull Feature.Identity<ItemBase> rabbitFoot();

        @NotNull Feature.Identity<ItemBase> rabbitHide();

        @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg();

        @NotNull Feature.Identity<ItemBase> rabbitStew();

        @NotNull Feature.Identity<ItemBase> redBanner();

        @NotNull Feature.Identity<ItemBase> redSandstone();

        @NotNull Feature.Identity<ItemBase> redSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> redSandstoneStairs();

        @NotNull Feature.Identity<ItemBase> seaLantern();

        @NotNull Feature.Identity<ItemBase> slimeBlock();

        @NotNull Feature.Identity<ItemBase> spruceDoor();

        @NotNull Feature.Identity<ItemBase> spruceFence();

        @NotNull Feature.Identity<ItemBase> spruceFenceGate();

        @NotNull Feature.Identity<ItemBase> wetSponge();

        @NotNull Feature.Identity<ItemBase> whiteBanner();

        @NotNull Feature.Identity<ItemBase> yellowBanner();

    }

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> armorStand();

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

        @NotNull Feature.Identity<EntityBase> endermite();

        @NotNull Feature.Identity<EntityBase> experienceBottle();

        @NotNull Feature.Identity<EntityBase> eyeOfEnder();

        @NotNull Feature.Identity<EntityBase> fallingBlock();

        @NotNull Feature.Identity<EntityBase> fireball();

        @NotNull Feature.Identity<EntityBase> fireworkRocket();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> guardian();

        @NotNull Feature.Identity<EntityBase> horse();

        @NotNull Feature.Identity<EntityBase> ironGolem();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> leashKnot();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> ocelot();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> potion();

        @NotNull Feature.Identity<EntityBase> rabbit();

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
    interface SoundsEntity extends Minecraft172Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> elderGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> elderGuardianCurse();

        @NotNull Feature.Identity<SoundBase> elderGuardianDeath();

        @NotNull Feature.Identity<SoundBase> elderGuardianHurt();

        @NotNull Feature.Identity<SoundBase> guardianAmbient();

        @NotNull Feature.Identity<SoundBase> guardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> guardianAttack();

        @NotNull Feature.Identity<SoundBase> guardianDeath();

        @NotNull Feature.Identity<SoundBase> guardianDeathLand();

        @NotNull Feature.Identity<SoundBase> guardianFlop();

        @NotNull Feature.Identity<SoundBase> guardianHurt();

        @NotNull Feature.Identity<SoundBase> guardianHurtLand();

        @NotNull Feature.Identity<SoundBase> rabbitAmbient();

        @NotNull Feature.Identity<SoundBase> rabbitDeath();

        @NotNull Feature.Identity<SoundBase> rabbitHurt();

        @NotNull Feature.Identity<SoundBase> rabbitJump();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft100Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> firechargeUse();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft172Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> blockMarker();

        @NotNull Feature.Identity<ParticleBase> elderGuardian();

        @NotNull Feature.Identity<ParticleBase> rain();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft172Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> acaciaDoor();

        @NotNull Feature.Identity<LootBase> acaciaFence();

        @NotNull Feature.Identity<LootBase> acaciaFenceGate();

        @NotNull Feature.Identity<LootBase> andesite();

        @NotNull Feature.Identity<LootBase> birchDoor();

        @NotNull Feature.Identity<LootBase> birchFence();

        @NotNull Feature.Identity<LootBase> birchFenceGate();

        @NotNull Feature.Identity<LootBase> chiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> coarseDirt();

        @NotNull Feature.Identity<LootBase> cutRedSandstone();

        @NotNull Feature.Identity<LootBase> darkOakDoor();

        @NotNull Feature.Identity<LootBase> darkOakFence();

        @NotNull Feature.Identity<LootBase> darkOakFenceGate();

        @NotNull Feature.Identity<LootBase> darkPrismarine();

        @NotNull Feature.Identity<LootBase> diorite();

        @NotNull Feature.Identity<LootBase> granite();

        @NotNull Feature.Identity<LootBase> ironTrapdoor();

        @NotNull Feature.Identity<LootBase> jungleDoor();

        @NotNull Feature.Identity<LootBase> jungleFence();

        @NotNull Feature.Identity<LootBase> jungleFenceGate();

        @NotNull Feature.Identity<LootBase> polishedAndesite();

        @NotNull Feature.Identity<LootBase> polishedDiorite();

        @NotNull Feature.Identity<LootBase> polishedGranite();

        @NotNull Feature.Identity<LootBase> prismarine();

        @NotNull Feature.Identity<LootBase> prismarineBricks();

        @NotNull Feature.Identity<LootBase> redSandstone();

        @NotNull Feature.Identity<LootBase> redSandstoneSlab();

        @NotNull Feature.Identity<LootBase> redSandstoneStairs();

        @NotNull Feature.Identity<LootBase> seaLantern();

        @NotNull Feature.Identity<LootBase> smoothRedSandstone();

        @NotNull Feature.Identity<LootBase> spruceDoor();

        @NotNull Feature.Identity<LootBase> spruceFence();

        @NotNull Feature.Identity<LootBase> spruceFenceGate();

        @NotNull Feature.Identity<LootBase> wetSponge();

        @NotNull Feature.Identity<LootBase> whiteBanner();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft161Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> armorStand();

        @NotNull Feature.Identity<LootBase> endermite();

        @NotNull Feature.Identity<LootBase> guardian();

        @NotNull Feature.Identity<LootBase> rabbit();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft172Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> erodedBadlands();

        @NotNull Feature.Identity<BiomeBase> flowerForest();

        @NotNull Feature.Identity<BiomeBase> iceSpikes();

        @NotNull Feature.Identity<BiomeBase> oldGrowthBirchForest();

        @NotNull Feature.Identity<BiomeBase> oldGrowthSpruceTaiga();

        @NotNull Feature.Identity<BiomeBase> sunflowerPlains();

        @NotNull Feature.Identity<BiomeBase> windsweptGravellyHills();

        @NotNull Feature.Identity<BiomeBase> windsweptSavanna();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft142Platform.Structures {

        @NotNull Feature.Identity<StructureBase> monument();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft172Platform.Commands {

        @NotNull Feature.Identity<CommandBase> cloneCommand();

        @NotNull Feature.Identity<CommandBase> execute();

        @NotNull Feature.Identity<CommandBase> fill();

        @NotNull Feature.Identity<CommandBase> item();

        @NotNull Feature.Identity<CommandBase> particle();

        @NotNull Feature.Identity<CommandBase> title();

        @NotNull Feature.Identity<CommandBase> trigger();

        @NotNull Feature.Identity<CommandBase> worldborder();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> antialias();

        @Nullable Resource<Shader> bits();

        @Nullable Resource<Shader> blit();

        @Nullable Resource<Shader> blobs();

        @Nullable Resource<Shader> blobs2();

        @Nullable Resource<Shader> blur();

        @Nullable Resource<Shader> bumpy();

        @Nullable Resource<Shader> colorConvolve();

        @Nullable Resource<Shader> deconverge();

        @Nullable Resource<Shader> downscale();

        @Nullable Resource<Shader> entityOutline();

        @Nullable Resource<Shader> flip();

        @Nullable Resource<Shader> fxaa();

        @Nullable Resource<Shader> invert();

        @Nullable Resource<Shader> notch();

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

        @Nullable Resource<Shader> spider();

        @Nullable Resource<Shader> wobble();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock {

        @Nullable Resource<Image> anvilBase();

        @Nullable Resource<Image> anvilTopDamaged0();

        @Nullable Resource<Image> anvilTopDamaged1();

        @Nullable Resource<Image> anvilTopDamaged2();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedFeetEnd();

        @Nullable Resource<Image> bedFeetSide();

        @Nullable Resource<Image> bedFeetTop();

        @Nullable Resource<Image> bedHeadEnd();

        @Nullable Resource<Image> bedHeadSide();

        @Nullable Resource<Image> bedHeadTop();

        @Nullable Resource<Image> bedrock();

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

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobblestoneMossy();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlock();

        @Nullable Resource<Image> comparatorOff();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadbush();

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

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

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

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteblock();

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

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> redSandstoneBottom();

        @Nullable Resource<Image> redSandstoneCarved();

        @Nullable Resource<Image> redSandstoneNormal();

        @Nullable Resource<Image> redSandstoneSmooth();

        @Nullable Resource<Image> redSandstoneTop();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustCross();

        @Nullable Resource<Image> redstoneDustCrossOverlay();

        @Nullable Resource<Image> redstoneDustLine();

        @Nullable Resource<Image> redstoneDustLineOverlay();

        @Nullable Resource<Image> redstoneLampOff();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> redstoneTorchOn();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeaterOff();

        @Nullable Resource<Image> repeaterOn();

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
    interface ImagesEntity extends Minecraft161Platform.ImagesEntity {

        @Nullable Resource<Image> alex();

        @Nullable Resource<Image> armorstandWood();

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

        @Nullable Resource<Image> endermite();

        @Nullable Resource<Image> guardian();

        @Nullable Resource<Image> guardianBeam();

        @Nullable Resource<Image> guardianElder();

        @Nullable Resource<Image> rabbitBlack();

        @Nullable Resource<Image> rabbitBrown();

        @Nullable Resource<Image> rabbitCaerbannog();

        @Nullable Resource<Image> rabbitGold();

        @Nullable Resource<Image> rabbitSalt();

        @Nullable Resource<Image> rabbitToast();

        @Nullable Resource<Image> rabbitWhite();

        @Nullable Resource<Image> rabbitWhiteSplotched();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft174Platform.ImagesGui {

        @Nullable Resource<Image> presetsChaos();

        @Nullable Resource<Image> presetsDelight();

        @Nullable Resource<Image> presetsDrought();

        @Nullable Resource<Image> presetsIsles();

        @Nullable Resource<Image> presetsLuck();

        @Nullable Resource<Image> presetsMadness();

        @Nullable Resource<Image> presetsWater();

        @Nullable Resource<Image> serverSelection();

        @Nullable Resource<Image> spectatorWidgets();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> appleGolden();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bannerBase();

        @Nullable Resource<Image> bannerOverlay();

        @Nullable Resource<Image> barrier();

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

        @Nullable Resource<Image> doorAcacia();

        @Nullable Resource<Image> doorBirch();

        @Nullable Resource<Image> doorDarkOak();

        @Nullable Resource<Image> doorIron();

        @Nullable Resource<Image> doorJungle();

        @Nullable Resource<Image> doorSpruce();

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

        @Nullable Resource<Image> muttonCooked();

        @Nullable Resource<Image> muttonRaw();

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

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> quiver();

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

        @Nullable Resource<Image> sign();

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

        @Nullable Resource<Image> woodenArmorstand();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc extends Minecraft161Platform.ImagesMisc {

        @Nullable Resource<Image> forcefield();

        @Nullable Resource<Image> unknownServer();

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

        @Nullable Resource<Model> acaciaFenceN();

        @Nullable Resource<Model> acaciaFenceNe();

        @Nullable Resource<Model> acaciaFenceNs();

        @Nullable Resource<Model> acaciaFenceNse();

        @Nullable Resource<Model> acaciaFenceNsew();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaInnerStairs();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaLogSide();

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

        @Nullable Resource<Model> barsN();

        @Nullable Resource<Model> barsNe();

        @Nullable Resource<Model> barsNs();

        @Nullable Resource<Model> barsNse();

        @Nullable Resource<Model> barsNsew();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedFoot();

        @Nullable Resource<Model> bedHead();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> birchBark();

        @Nullable Resource<Model> birchDoorBottom();

        @Nullable Resource<Model> birchDoorBottomRh();

        @Nullable Resource<Model> birchDoorTop();

        @Nullable Resource<Model> birchDoorTopRh();

        @Nullable Resource<Model> birchFenceGateClosed();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFenceN();

        @Nullable Resource<Model> birchFenceNe();

        @Nullable Resource<Model> birchFenceNs();

        @Nullable Resource<Model> birchFenceNse();

        @Nullable Resource<Model> birchFenceNsew();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchInnerStairs();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchLogSide();

        @Nullable Resource<Model> birchOuterStairs();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchWallGateClosed();

        @Nullable Resource<Model> birchWallGateOpen();

        @Nullable Resource<Model> blackPaneN();

        @Nullable Resource<Model> blackPaneNe();

        @Nullable Resource<Model> blackPaneNs();

        @Nullable Resource<Model> blackPaneNse();

        @Nullable Resource<Model> blackPaneNsew();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> bluePaneN();

        @Nullable Resource<Model> bluePaneNe();

        @Nullable Resource<Model> bluePaneNs();

        @Nullable Resource<Model> bluePaneNse();

        @Nullable Resource<Model> bluePaneNsew();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brewingStandBottles1();

        @Nullable Resource<Model> brewingStandBottles12();

        @Nullable Resource<Model> brewingStandBottles123();

        @Nullable Resource<Model> brewingStandBottles13();

        @Nullable Resource<Model> brewingStandBottles2();

        @Nullable Resource<Model> brewingStandBottles23();

        @Nullable Resource<Model> brewingStandBottles3();

        @Nullable Resource<Model> brewingStandEmpty();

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

        @Nullable Resource<Model> brownPaneN();

        @Nullable Resource<Model> brownPaneNe();

        @Nullable Resource<Model> brownPaneNs();

        @Nullable Resource<Model> brownPaneNse();

        @Nullable Resource<Model> brownPaneNsew();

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

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallMossyInventory();

        @Nullable Resource<Model> cobblestoneWallN();

        @Nullable Resource<Model> cobblestoneWallNe();

        @Nullable Resource<Model> cobblestoneWallNs();

        @Nullable Resource<Model> cobblestoneWallNsAbove();

        @Nullable Resource<Model> cobblestoneWallNse();

        @Nullable Resource<Model> cobblestoneWallNsew();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cocoaAge0S();

        @Nullable Resource<Model> cocoaAge1S();

        @Nullable Resource<Model> cocoaAge2S();

        @Nullable Resource<Model> columnSide();

        @Nullable Resource<Model> commandBlock();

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

        @Nullable Resource<Model> cubeMirrored();

        @Nullable Resource<Model> cubeMirroredAll();

        @Nullable Resource<Model> cubeTop();

        @Nullable Resource<Model> cyanPaneN();

        @Nullable Resource<Model> cyanPaneNe();

        @Nullable Resource<Model> cyanPaneNs();

        @Nullable Resource<Model> cyanPaneNse();

        @Nullable Resource<Model> cyanPaneNsew();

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

        @Nullable Resource<Model> darkOakFenceN();

        @Nullable Resource<Model> darkOakFenceNe();

        @Nullable Resource<Model> darkOakFenceNs();

        @Nullable Resource<Model> darkOakFenceNse();

        @Nullable Resource<Model> darkOakFenceNsew();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakInnerStairs();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakLogSide();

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

        @Nullable Resource<Model> endPortalFrameEmpty();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> farmlandDry();

        @Nullable Resource<Model> farmlandMoist();

        @Nullable Resource<Model> fenceGateClosed();

        @Nullable Resource<Model> fenceGateOpen();

        @Nullable Resource<Model> fenceInventory();

        @Nullable Resource<Model> fenceN();

        @Nullable Resource<Model> fenceNe();

        @Nullable Resource<Model> fenceNs();

        @Nullable Resource<Model> fenceNse();

        @Nullable Resource<Model> fenceNsew();

        @Nullable Resource<Model> fencePost();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fireFloor();

        @Nullable Resource<Model> fireFloorMain();

        @Nullable Resource<Model> fireN();

        @Nullable Resource<Model> fireNAlt();

        @Nullable Resource<Model> fireNAltFlip();

        @Nullable Resource<Model> fireNFlip();

        @Nullable Resource<Model> fireNFlipMain();

        @Nullable Resource<Model> fireNMain();

        @Nullable Resource<Model> fireNe();

        @Nullable Resource<Model> fireNeAlt();

        @Nullable Resource<Model> fireNeAltFlip();

        @Nullable Resource<Model> fireNeFlip();

        @Nullable Resource<Model> fireNeFlipMain();

        @Nullable Resource<Model> fireNeMain();

        @Nullable Resource<Model> fireNeu1();

        @Nullable Resource<Model> fireNeu1Alt();

        @Nullable Resource<Model> fireNeu1AltFlip();

        @Nullable Resource<Model> fireNeu1Flip();

        @Nullable Resource<Model> fireNeu1FlipMain();

        @Nullable Resource<Model> fireNeu1Main();

        @Nullable Resource<Model> fireNeu2();

        @Nullable Resource<Model> fireNeu2Alt();

        @Nullable Resource<Model> fireNeu2AltFlip();

        @Nullable Resource<Model> fireNeu2Flip();

        @Nullable Resource<Model> fireNeu2FlipMain();

        @Nullable Resource<Model> fireNeu2Main();

        @Nullable Resource<Model> fireNs();

        @Nullable Resource<Model> fireNsAlt();

        @Nullable Resource<Model> fireNsAltFlip();

        @Nullable Resource<Model> fireNsFlip();

        @Nullable Resource<Model> fireNsFlipMain();

        @Nullable Resource<Model> fireNsMain();

        @Nullable Resource<Model> fireNse();

        @Nullable Resource<Model> fireNseAlt();

        @Nullable Resource<Model> fireNseAltFlip();

        @Nullable Resource<Model> fireNseFlip();

        @Nullable Resource<Model> fireNseFlipMain();

        @Nullable Resource<Model> fireNseMain();

        @Nullable Resource<Model> fireNseu1();

        @Nullable Resource<Model> fireNseu1Alt();

        @Nullable Resource<Model> fireNseu1AltFlip();

        @Nullable Resource<Model> fireNseu1Flip();

        @Nullable Resource<Model> fireNseu1FlipMain();

        @Nullable Resource<Model> fireNseu1Main();

        @Nullable Resource<Model> fireNseu2();

        @Nullable Resource<Model> fireNseu2Alt();

        @Nullable Resource<Model> fireNseu2AltFlip();

        @Nullable Resource<Model> fireNseu2Flip();

        @Nullable Resource<Model> fireNseu2FlipMain();

        @Nullable Resource<Model> fireNseu2Main();

        @Nullable Resource<Model> fireNsew();

        @Nullable Resource<Model> fireNsewAlt();

        @Nullable Resource<Model> fireNsewAltFlip();

        @Nullable Resource<Model> fireNsewFlip();

        @Nullable Resource<Model> fireNsewFlipMain();

        @Nullable Resource<Model> fireNsewMain();

        @Nullable Resource<Model> fireNsewu1();

        @Nullable Resource<Model> fireNsewu1Alt();

        @Nullable Resource<Model> fireNsewu1AltFlip();

        @Nullable Resource<Model> fireNsewu1Flip();

        @Nullable Resource<Model> fireNsewu1FlipMain();

        @Nullable Resource<Model> fireNsewu1Main();

        @Nullable Resource<Model> fireNsewu2();

        @Nullable Resource<Model> fireNsewu2Alt();

        @Nullable Resource<Model> fireNsewu2AltFlip();

        @Nullable Resource<Model> fireNsewu2Flip();

        @Nullable Resource<Model> fireNsewu2FlipMain();

        @Nullable Resource<Model> fireNsewu2Main();

        @Nullable Resource<Model> fireNsu1();

        @Nullable Resource<Model> fireNsu1Alt();

        @Nullable Resource<Model> fireNsu1AltFlip();

        @Nullable Resource<Model> fireNsu1Flip();

        @Nullable Resource<Model> fireNsu1FlipMain();

        @Nullable Resource<Model> fireNsu1Main();

        @Nullable Resource<Model> fireNsu2();

        @Nullable Resource<Model> fireNsu2Alt();

        @Nullable Resource<Model> fireNsu2AltFlip();

        @Nullable Resource<Model> fireNsu2Flip();

        @Nullable Resource<Model> fireNsu2FlipMain();

        @Nullable Resource<Model> fireNsu2Main();

        @Nullable Resource<Model> fireNu1();

        @Nullable Resource<Model> fireNu1Alt();

        @Nullable Resource<Model> fireNu1AltFlip();

        @Nullable Resource<Model> fireNu1FlipMain();

        @Nullable Resource<Model> fireNu1Main();

        @Nullable Resource<Model> fireNu2();

        @Nullable Resource<Model> fireNu2Alt();

        @Nullable Resource<Model> fireNu2AltFlip();

        @Nullable Resource<Model> fireNu2Flip();

        @Nullable Resource<Model> fireNu2FlipMain();

        @Nullable Resource<Model> fireNu2Main();

        @Nullable Resource<Model> fireU1();

        @Nullable Resource<Model> fireU1Main();

        @Nullable Resource<Model> fireU2();

        @Nullable Resource<Model> fireU2Main();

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

        @Nullable Resource<Model> glassPaneN();

        @Nullable Resource<Model> glassPaneNe();

        @Nullable Resource<Model> glassPaneNs();

        @Nullable Resource<Model> glassPaneNse();

        @Nullable Resource<Model> glassPaneNsew();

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

        @Nullable Resource<Model> grassSnowed();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayPaneN();

        @Nullable Resource<Model> grayPaneNe();

        @Nullable Resource<Model> grayPaneNs();

        @Nullable Resource<Model> grayPaneNse();

        @Nullable Resource<Model> grayPaneNsew();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenPaneN();

        @Nullable Resource<Model> greenPaneNe();

        @Nullable Resource<Model> greenPaneNs();

        @Nullable Resource<Model> greenPaneNse();

        @Nullable Resource<Model> greenPaneNsew();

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

        @Nullable Resource<Model> haySide();

        @Nullable Resource<Model> heavyPressurePlateDown();

        @Nullable Resource<Model> heavyPressurePlateInventory();

        @Nullable Resource<Model> heavyPressurePlateUp();

        @Nullable Resource<Model> hopperDown();

        @Nullable Resource<Model> hopperSide();

        @Nullable Resource<Model> houstonia();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> innerStairs();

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

        @Nullable Resource<Model> jungleFenceN();

        @Nullable Resource<Model> jungleFenceNe();

        @Nullable Resource<Model> jungleFenceNs();

        @Nullable Resource<Model> jungleFenceNse();

        @Nullable Resource<Model> jungleFenceNsew();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleInnerStairs();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleLogSide();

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

        @Nullable Resource<Model> lightBluePaneN();

        @Nullable Resource<Model> lightBluePaneNe();

        @Nullable Resource<Model> lightBluePaneNs();

        @Nullable Resource<Model> lightBluePaneNse();

        @Nullable Resource<Model> lightBluePaneNsew();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightPressurePlateDown();

        @Nullable Resource<Model> lightPressurePlateInventory();

        @Nullable Resource<Model> lightPressurePlateUp();

        @Nullable Resource<Model> limePaneN();

        @Nullable Resource<Model> limePaneNe();

        @Nullable Resource<Model> limePaneNs();

        @Nullable Resource<Model> limePaneNse();

        @Nullable Resource<Model> limePaneNsew();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litFurnace();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> litRedstoneLamp();

        @Nullable Resource<Model> litRedstoneOre();

        @Nullable Resource<Model> litRedstoneTorch();

        @Nullable Resource<Model> litRedstoneTorchWall();

        @Nullable Resource<Model> magentaPaneN();

        @Nullable Resource<Model> magentaPaneNe();

        @Nullable Resource<Model> magentaPaneNs();

        @Nullable Resource<Model> magentaPaneNse();

        @Nullable Resource<Model> magentaPaneNsew();

        @Nullable Resource<Model> magentaWool();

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

        @Nullable Resource<Model> mossyWallN();

        @Nullable Resource<Model> mossyWallNe();

        @Nullable Resource<Model> mossyWallNs();

        @Nullable Resource<Model> mossyWallNsAbove();

        @Nullable Resource<Model> mossyWallNse();

        @Nullable Resource<Model> mossyWallNsew();

        @Nullable Resource<Model> mossyWallPost();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFenceInventory();

        @Nullable Resource<Model> netherBrickFenceN();

        @Nullable Resource<Model> netherBrickFenceNe();

        @Nullable Resource<Model> netherBrickFenceNs();

        @Nullable Resource<Model> netherBrickFenceNse();

        @Nullable Resource<Model> netherBrickFenceNsew();

        @Nullable Resource<Model> netherBrickFencePost();

        @Nullable Resource<Model> netherBrickInnerStairs();

        @Nullable Resource<Model> netherBrickOuterStairs();

        @Nullable Resource<Model> netherBrickStairs();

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

        @Nullable Resource<Model> oakFenceN();

        @Nullable Resource<Model> oakFenceNe();

        @Nullable Resource<Model> oakFenceNs();

        @Nullable Resource<Model> oakFenceNse();

        @Nullable Resource<Model> oakFenceNsew();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakInnerStairs();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakLogSide();

        @Nullable Resource<Model> oakOuterStairs();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakWallGateClosed();

        @Nullable Resource<Model> oakWallGateOpen();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangePaneN();

        @Nullable Resource<Model> orangePaneNe();

        @Nullable Resource<Model> orangePaneNs();

        @Nullable Resource<Model> orangePaneNse();

        @Nullable Resource<Model> orangePaneNsew();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> orchid();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> paneN();

        @Nullable Resource<Model> paneNe();

        @Nullable Resource<Model> paneNs();

        @Nullable Resource<Model> paneNse();

        @Nullable Resource<Model> paneNsew();

        @Nullable Resource<Model> pinkPaneN();

        @Nullable Resource<Model> pinkPaneNe();

        @Nullable Resource<Model> pinkPaneNs();

        @Nullable Resource<Model> pinkPaneNse();

        @Nullable Resource<Model> pinkPaneNsew();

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

        @Nullable Resource<Model> pressurePlateInventory();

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

        @Nullable Resource<Model> purplePaneN();

        @Nullable Resource<Model> purplePaneNe();

        @Nullable Resource<Model> purplePaneNs();

        @Nullable Resource<Model> purplePaneNse();

        @Nullable Resource<Model> purplePaneNsew();

        @Nullable Resource<Model> purpleWool();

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

        @Nullable Resource<Model> redPaneN();

        @Nullable Resource<Model> redPaneNe();

        @Nullable Resource<Model> redPaneNs();

        @Nullable Resource<Model> redPaneNse();

        @Nullable Resource<Model> redPaneNsew();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstoneAll();

        @Nullable Resource<Model> redSandstoneChiseled();

        @Nullable Resource<Model> redSandstoneInnerStairs();

        @Nullable Resource<Model> redSandstoneNormal();

        @Nullable Resource<Model> redSandstoneOuterStairs();

        @Nullable Resource<Model> redSandstoneSmooth();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneN();

        @Nullable Resource<Model> redstoneNe();

        @Nullable Resource<Model> redstoneNone();

        @Nullable Resource<Model> redstoneNse();

        @Nullable Resource<Model> redstoneNsew();

        @Nullable Resource<Model> redstoneNsue();

        @Nullable Resource<Model> redstoneNue();

        @Nullable Resource<Model> redstoneNuse();

        @Nullable Resource<Model> redstoneNusue();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneUeuw();

        @Nullable Resource<Model> redstoneUew();

        @Nullable Resource<Model> redstoneUne();

        @Nullable Resource<Model> redstoneUns();

        @Nullable Resource<Model> redstoneUnse();

        @Nullable Resource<Model> redstoneUnsew();

        @Nullable Resource<Model> redstoneUnsue();

        @Nullable Resource<Model> redstoneUnsuew();

        @Nullable Resource<Model> redstoneUnue();

        @Nullable Resource<Model> redstoneUnus();

        @Nullable Resource<Model> redstoneUnuse();

        @Nullable Resource<Model> redstoneUnusew();

        @Nullable Resource<Model> redstoneUnusue();

        @Nullable Resource<Model> redstoneUnusueuw();

        @Nullable Resource<Model> redstoneUnusuew();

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

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstoneAll();

        @Nullable Resource<Model> sandstoneChiseled();

        @Nullable Resource<Model> sandstoneInnerStairs();

        @Nullable Resource<Model> sandstoneNormal();

        @Nullable Resource<Model> sandstoneOuterStairs();

        @Nullable Resource<Model> sandstoneSmooth();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> silverPaneN();

        @Nullable Resource<Model> silverPaneNe();

        @Nullable Resource<Model> silverPaneNs();

        @Nullable Resource<Model> silverPaneNse();

        @Nullable Resource<Model> silverPaneNsew();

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

        @Nullable Resource<Model> spruceFenceN();

        @Nullable Resource<Model> spruceFenceNe();

        @Nullable Resource<Model> spruceFenceNs();

        @Nullable Resource<Model> spruceFenceNse();

        @Nullable Resource<Model> spruceFenceNsew();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceInnerStairs();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceLogSide();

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

        @Nullable Resource<Model> stonePressurePlateInventory();

        @Nullable Resource<Model> stonePressurePlateUp();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stonebrickChiseled();

        @Nullable Resource<Model> stonebrickCracked();

        @Nullable Resource<Model> stonebrickMossy();

        @Nullable Resource<Model> stonebrickNormal();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> tallgrass();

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

        @Nullable Resource<Model> tripwireAttachedSuspendedN();

        @Nullable Resource<Model> tripwireAttachedSuspendedNe();

        @Nullable Resource<Model> tripwireAttachedSuspendedNs();

        @Nullable Resource<Model> tripwireAttachedSuspendedNse();

        @Nullable Resource<Model> tripwireAttachedSuspendedNsew();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tripwireHookAttached();

        @Nullable Resource<Model> tripwireHookAttachedPowered();

        @Nullable Resource<Model> tripwireHookAttachedSuspended();

        @Nullable Resource<Model> tripwireHookAttachedSuspendedPowered();

        @Nullable Resource<Model> tripwireHookPowered();

        @Nullable Resource<Model> tripwireN();

        @Nullable Resource<Model> tripwireNe();

        @Nullable Resource<Model> tripwireNs();

        @Nullable Resource<Model> tripwireNse();

        @Nullable Resource<Model> tripwireNsew();

        @Nullable Resource<Model> tripwireSuspendedN();

        @Nullable Resource<Model> tripwireSuspendedNe();

        @Nullable Resource<Model> tripwireSuspendedNs();

        @Nullable Resource<Model> tripwireSuspendedNse();

        @Nullable Resource<Model> tripwireSuspendedNsew();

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

        @Nullable Resource<Model> wallN();

        @Nullable Resource<Model> wallNe();

        @Nullable Resource<Model> wallNs();

        @Nullable Resource<Model> wallNsAbove();

        @Nullable Resource<Model> wallNse();

        @Nullable Resource<Model> wallNsew();

        @Nullable Resource<Model> wallPost();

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

        @Nullable Resource<Model> whitePaneN();

        @Nullable Resource<Model> whitePaneNe();

        @Nullable Resource<Model> whitePaneNs();

        @Nullable Resource<Model> whitePaneNse();

        @Nullable Resource<Model> whitePaneNsew();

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

        @Nullable Resource<Model> woodenPressurePlateInventory();

        @Nullable Resource<Model> woodenPressurePlateUp();

        @Nullable Resource<Model> woodenTrapdoorBottom();

        @Nullable Resource<Model> woodenTrapdoorOpen();

        @Nullable Resource<Model> woodenTrapdoorTop();

        @Nullable Resource<Model> yellowPaneN();

        @Nullable Resource<Model> yellowPaneNe();

        @Nullable Resource<Model> yellowPaneNs();

        @Nullable Resource<Model> yellowPaneNse();

        @Nullable Resource<Model> yellowPaneNsew();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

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

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackStainedHardenedClay();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueStainedHardenedClay();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> boat();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bottleDrinkable();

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

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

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

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock();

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

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> cyanStainedHardenedClay();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> dandelion();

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

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endPortalFrame();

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

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> grayStainedHardenedClay();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenStainedHardenedClay();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> gunpowder();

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

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightBlueStainedHardenedClay();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> limeStainedHardenedClay();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litFurnace();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magentaStainedHardenedClay();

        @Nullable Resource<Model> magentaWool();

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

        @Nullable Resource<Model> netherbrick();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteblock();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> oldWoodSlab();

        @Nullable Resource<Model> orangeCarpet();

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

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> purpleStainedHardenedClay();

        @Nullable Resource<Model> purpleWool();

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

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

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

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> sign();

        @Nullable Resource<Model> silverCarpet();

        @Nullable Resource<Model> silverStainedGlass();

        @Nullable Resource<Model> silverStainedGlassPane();

        @Nullable Resource<Model> silverStainedHardenedClay();

        @Nullable Resource<Model> silverWool();

        @Nullable Resource<Model> skullChar();

        @Nullable Resource<Model> skullCreeper();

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

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spongeWet();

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

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> syringa();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> torch();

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

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteStainedHardenedClay();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodOldSlab();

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

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowStainedHardenedClay();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft1710Platform.Languages {

        @Nullable Resource<Language> seNo();

    }

    @ApiStatus.NonExtendable
    interface RenderLayers extends Minecraft100Platform.RenderLayers {

        @Nullable Key<Key.RenderLayer> cutoutMipped();

        @Nullable Key<Key.RenderLayer> solid();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms {

        @Nullable Key<Key.ModelTransform> firstperson();

        @Nullable Key<Key.ModelTransform> fixed();

        @Nullable Key<Key.ModelTransform> gui();

        @Nullable Key<Key.ModelTransform> thirdperson();

    }

}
