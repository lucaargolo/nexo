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

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft100Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft172Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull RenderLayers renderLayers();

    @NotNull ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft172Platform.Colors colors();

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
    interface Sounds extends Minecraft172Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianCurse();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianDeath();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianHurt();

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbient();

        @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianAttack();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeath();

        @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> entityGuardianFlop();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurt();

        @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> entityRabbitAmbient();

        @NotNull Feature.Identity<SoundBase> entityRabbitDeath();

        @NotNull Feature.Identity<SoundBase> entityRabbitHurt();

        @NotNull Feature.Identity<SoundBase> entityRabbitJump();

        @NotNull Feature.Identity<SoundBase> itemFirechargeUse();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft172Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> elderGuardian();

        @NotNull Feature.Identity<ParticleBase> rain();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft172Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksAcaciaDoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFence();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate();

        @NotNull Feature.Identity<LootBase> blocksAndesite();

        @NotNull Feature.Identity<LootBase> blocksBirchDoor();

        @NotNull Feature.Identity<LootBase> blocksBirchFence();

        @NotNull Feature.Identity<LootBase> blocksBirchFenceGate();

        @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksCoarseDirt();

        @NotNull Feature.Identity<LootBase> blocksCutRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksDarkOakDoor();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFence();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarine();

        @NotNull Feature.Identity<LootBase> blocksDiorite();

        @NotNull Feature.Identity<LootBase> blocksGranite();

        @NotNull Feature.Identity<LootBase> blocksIronTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJungleDoor();

        @NotNull Feature.Identity<LootBase> blocksJungleFence();

        @NotNull Feature.Identity<LootBase> blocksJungleFenceGate();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesite();

        @NotNull Feature.Identity<LootBase> blocksPolishedDiorite();

        @NotNull Feature.Identity<LootBase> blocksPolishedGranite();

        @NotNull Feature.Identity<LootBase> blocksPrismarine();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBricks();

        @NotNull Feature.Identity<LootBase> blocksRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSeaLantern();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksSpruceDoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceFence();

        @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate();

        @NotNull Feature.Identity<LootBase> blocksWetSponge();

        @NotNull Feature.Identity<LootBase> blocksWhiteBanner();

        @NotNull Feature.Identity<LootBase> entitiesArmorStand();

        @NotNull Feature.Identity<LootBase> entitiesEndermite();

        @NotNull Feature.Identity<LootBase> entitiesGuardian();

        @NotNull Feature.Identity<LootBase> entitiesRabbit();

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

        @Nullable Resource<Image> blockCoarseDirt();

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

        @Nullable Resource<Image> blockDaylightDetectorInvertedTop();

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

        @Nullable Resource<Image> blockDoorAcaciaLower();

        @Nullable Resource<Image> blockDoorAcaciaUpper();

        @Nullable Resource<Image> blockDoorBirchLower();

        @Nullable Resource<Image> blockDoorBirchUpper();

        @Nullable Resource<Image> blockDoorDarkOakLower();

        @Nullable Resource<Image> blockDoorDarkOakUpper();

        @Nullable Resource<Image> blockDoorIronLower();

        @Nullable Resource<Image> blockDoorIronUpper();

        @Nullable Resource<Image> blockDoorJungleLower();

        @Nullable Resource<Image> blockDoorJungleUpper();

        @Nullable Resource<Image> blockDoorSpruceLower();

        @Nullable Resource<Image> blockDoorSpruceUpper();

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

        @Nullable Resource<Image> blockIronTrapdoor();

        @Nullable Resource<Image> blockItemframeBackground();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLeavesAcacia();

        @Nullable Resource<Image> blockLeavesBigOak();

        @Nullable Resource<Image> blockLeavesBirch();

        @Nullable Resource<Image> blockLeavesJungle();

        @Nullable Resource<Image> blockLeavesOak();

        @Nullable Resource<Image> blockLeavesSpruce();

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

        @Nullable Resource<Image> blockPrismarineBricks();

        @Nullable Resource<Image> blockPrismarineDark();

        @Nullable Resource<Image> blockPrismarineRough();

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

        @Nullable Resource<Image> blockRedSandstoneBottom();

        @Nullable Resource<Image> blockRedSandstoneCarved();

        @Nullable Resource<Image> blockRedSandstoneNormal();

        @Nullable Resource<Image> blockRedSandstoneSmooth();

        @Nullable Resource<Image> blockRedSandstoneTop();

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

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSlime();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockSpongeWet();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneAndesite();

        @Nullable Resource<Image> blockStoneAndesiteSmooth();

        @Nullable Resource<Image> blockStoneDiorite();

        @Nullable Resource<Image> blockStoneDioriteSmooth();

        @Nullable Resource<Image> blockStoneGranite();

        @Nullable Resource<Image> blockStoneGraniteSmooth();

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

        @Nullable Resource<Image> effectDither();

        @Nullable Resource<Image> entityAlex();

        @Nullable Resource<Image> entityArmorstandWood();

        @Nullable Resource<Image> entityArrow();

        @Nullable Resource<Image> entityBannerBase();

        @Nullable Resource<Image> entityBannerBorder();

        @Nullable Resource<Image> entityBannerBricks();

        @Nullable Resource<Image> entityBannerCircle();

        @Nullable Resource<Image> entityBannerCreeper();

        @Nullable Resource<Image> entityBannerCross();

        @Nullable Resource<Image> entityBannerCurlyBorder();

        @Nullable Resource<Image> entityBannerDiagonalLeft();

        @Nullable Resource<Image> entityBannerDiagonalRight();

        @Nullable Resource<Image> entityBannerDiagonalUpLeft();

        @Nullable Resource<Image> entityBannerDiagonalUpRight();

        @Nullable Resource<Image> entityBannerFlower();

        @Nullable Resource<Image> entityBannerGradient();

        @Nullable Resource<Image> entityBannerGradientUp();

        @Nullable Resource<Image> entityBannerHalfHorizontal();

        @Nullable Resource<Image> entityBannerHalfHorizontalBottom();

        @Nullable Resource<Image> entityBannerHalfVertical();

        @Nullable Resource<Image> entityBannerHalfVerticalRight();

        @Nullable Resource<Image> entityBannerMojang();

        @Nullable Resource<Image> entityBannerRhombus();

        @Nullable Resource<Image> entityBannerSkull();

        @Nullable Resource<Image> entityBannerSmallStripes();

        @Nullable Resource<Image> entityBannerSquareBottomLeft();

        @Nullable Resource<Image> entityBannerSquareBottomRight();

        @Nullable Resource<Image> entityBannerSquareTopLeft();

        @Nullable Resource<Image> entityBannerSquareTopRight();

        @Nullable Resource<Image> entityBannerStraightCross();

        @Nullable Resource<Image> entityBannerStripeBottom();

        @Nullable Resource<Image> entityBannerStripeCenter();

        @Nullable Resource<Image> entityBannerStripeDownleft();

        @Nullable Resource<Image> entityBannerStripeDownright();

        @Nullable Resource<Image> entityBannerStripeLeft();

        @Nullable Resource<Image> entityBannerStripeMiddle();

        @Nullable Resource<Image> entityBannerStripeRight();

        @Nullable Resource<Image> entityBannerStripeTop();

        @Nullable Resource<Image> entityBannerTriangleBottom();

        @Nullable Resource<Image> entityBannerTriangleTop();

        @Nullable Resource<Image> entityBannerTrianglesBottom();

        @Nullable Resource<Image> entityBannerTrianglesTop();

        @Nullable Resource<Image> entityBannerBase_2();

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

        @Nullable Resource<Image> entityEndermite();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityExplosion();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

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

        @Nullable Resource<Image> entityRabbitBlack();

        @Nullable Resource<Image> entityRabbitBrown();

        @Nullable Resource<Image> entityRabbitCaerbannog();

        @Nullable Resource<Image> entityRabbitGold();

        @Nullable Resource<Image> entityRabbitSalt();

        @Nullable Resource<Image> entityRabbitToast();

        @Nullable Resource<Image> entityRabbitWhite();

        @Nullable Resource<Image> entityRabbitWhiteSplotched();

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

        @Nullable Resource<Image> guiPresetsChaos();

        @Nullable Resource<Image> guiPresetsDelight();

        @Nullable Resource<Image> guiPresetsDrought();

        @Nullable Resource<Image> guiPresetsIsles();

        @Nullable Resource<Image> guiPresetsLuck();

        @Nullable Resource<Image> guiPresetsMadness();

        @Nullable Resource<Image> guiPresetsWater();

        @Nullable Resource<Image> guiResourcePacks();

        @Nullable Resource<Image> guiServerSelection();

        @Nullable Resource<Image> guiSpectatorWidgets();

        @Nullable Resource<Image> guiStreamIndicator();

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

        @Nullable Resource<Image> itemBannerBase();

        @Nullable Resource<Image> itemBannerOverlay();

        @Nullable Resource<Image> itemBarrier();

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

        @Nullable Resource<Image> itemDoorAcacia();

        @Nullable Resource<Image> itemDoorBirch();

        @Nullable Resource<Image> itemDoorDarkOak();

        @Nullable Resource<Image> itemDoorIron();

        @Nullable Resource<Image> itemDoorJungle();

        @Nullable Resource<Image> itemDoorSpruce();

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

        @Nullable Resource<Image> itemMuttonCooked();

        @Nullable Resource<Image> itemMuttonRaw();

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

        @Nullable Resource<Image> itemPrismarineCrystals();

        @Nullable Resource<Image> itemPrismarineShard();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemQuiver();

        @Nullable Resource<Image> itemRabbitCooked();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitRaw();

        @Nullable Resource<Image> itemRabbitStew();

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

        @Nullable Resource<Image> itemWoodenArmorstand();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscForcefield();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscUnknownServer();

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
    interface Models {

        @Nullable Resource<Model> blockAcaciaBark();

        @Nullable Resource<Model> blockAcaciaDoorBottom();

        @Nullable Resource<Model> blockAcaciaDoorBottomRh();

        @Nullable Resource<Model> blockAcaciaDoorTop();

        @Nullable Resource<Model> blockAcaciaDoorTopRh();

        @Nullable Resource<Model> blockAcaciaFenceGateClosed();

        @Nullable Resource<Model> blockAcaciaFenceGateOpen();

        @Nullable Resource<Model> blockAcaciaFenceInventory();

        @Nullable Resource<Model> blockAcaciaFenceN();

        @Nullable Resource<Model> blockAcaciaFenceNe();

        @Nullable Resource<Model> blockAcaciaFenceNs();

        @Nullable Resource<Model> blockAcaciaFenceNse();

        @Nullable Resource<Model> blockAcaciaFenceNsew();

        @Nullable Resource<Model> blockAcaciaFencePost();

        @Nullable Resource<Model> blockAcaciaInnerStairs();

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaLogSide();

        @Nullable Resource<Model> blockAcaciaOuterStairs();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaWallGateClosed();

        @Nullable Resource<Model> blockAcaciaWallGateOpen();

        @Nullable Resource<Model> blockActivatorRailActiveFlat();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedNe();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedSw();

        @Nullable Resource<Model> blockActivatorRailFlat();

        @Nullable Resource<Model> blockActivatorRailRaisedNe();

        @Nullable Resource<Model> blockActivatorRailRaisedSw();

        @Nullable Resource<Model> blockAllium();

        @Nullable Resource<Model> blockAndesite();

        @Nullable Resource<Model> blockAndesiteSmooth();

        @Nullable Resource<Model> blockAnvil();

        @Nullable Resource<Model> blockAnvilSlightlyDamaged();

        @Nullable Resource<Model> blockAnvilUndamaged();

        @Nullable Resource<Model> blockAnvilVeryDamaged();

        @Nullable Resource<Model> blockBarsN();

        @Nullable Resource<Model> blockBarsNe();

        @Nullable Resource<Model> blockBarsNs();

        @Nullable Resource<Model> blockBarsNse();

        @Nullable Resource<Model> blockBarsNsew();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBedFoot();

        @Nullable Resource<Model> blockBedHead();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBirchBark();

        @Nullable Resource<Model> blockBirchDoorBottom();

        @Nullable Resource<Model> blockBirchDoorBottomRh();

        @Nullable Resource<Model> blockBirchDoorTop();

        @Nullable Resource<Model> blockBirchDoorTopRh();

        @Nullable Resource<Model> blockBirchFenceGateClosed();

        @Nullable Resource<Model> blockBirchFenceGateOpen();

        @Nullable Resource<Model> blockBirchFenceInventory();

        @Nullable Resource<Model> blockBirchFenceN();

        @Nullable Resource<Model> blockBirchFenceNe();

        @Nullable Resource<Model> blockBirchFenceNs();

        @Nullable Resource<Model> blockBirchFenceNse();

        @Nullable Resource<Model> blockBirchFenceNsew();

        @Nullable Resource<Model> blockBirchFencePost();

        @Nullable Resource<Model> blockBirchInnerStairs();

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchLogSide();

        @Nullable Resource<Model> blockBirchOuterStairs();

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchWallGateClosed();

        @Nullable Resource<Model> blockBirchWallGateOpen();

        @Nullable Resource<Model> blockBlackPaneN();

        @Nullable Resource<Model> blockBlackPaneNe();

        @Nullable Resource<Model> blockBlackPaneNs();

        @Nullable Resource<Model> blockBlackPaneNse();

        @Nullable Resource<Model> blockBlackPaneNsew();

        @Nullable Resource<Model> blockBlackWool();

        @Nullable Resource<Model> blockBluePaneN();

        @Nullable Resource<Model> blockBluePaneNe();

        @Nullable Resource<Model> blockBluePaneNs();

        @Nullable Resource<Model> blockBluePaneNse();

        @Nullable Resource<Model> blockBluePaneNsew();

        @Nullable Resource<Model> blockBlueWool();

        @Nullable Resource<Model> blockBookshelf();

        @Nullable Resource<Model> blockBrewingStandBottles1();

        @Nullable Resource<Model> blockBrewingStandBottles12();

        @Nullable Resource<Model> blockBrewingStandBottles123();

        @Nullable Resource<Model> blockBrewingStandBottles13();

        @Nullable Resource<Model> blockBrewingStandBottles2();

        @Nullable Resource<Model> blockBrewingStandBottles23();

        @Nullable Resource<Model> blockBrewingStandBottles3();

        @Nullable Resource<Model> blockBrewingStandEmpty();

        @Nullable Resource<Model> blockBrick();

        @Nullable Resource<Model> blockBrickInnerStairs();

        @Nullable Resource<Model> blockBrickOuterStairs();

        @Nullable Resource<Model> blockBrickStairs();

        @Nullable Resource<Model> blockBrownMushroom();

        @Nullable Resource<Model> blockBrownMushroomBlockC();

        @Nullable Resource<Model> blockBrownMushroomBlockCapAll();

        @Nullable Resource<Model> blockBrownMushroomBlockE();

        @Nullable Resource<Model> blockBrownMushroomBlockInsideAll();

        @Nullable Resource<Model> blockBrownMushroomBlockN();

        @Nullable Resource<Model> blockBrownMushroomBlockNe();

        @Nullable Resource<Model> blockBrownMushroomBlockNw();

        @Nullable Resource<Model> blockBrownMushroomBlockS();

        @Nullable Resource<Model> blockBrownMushroomBlockSe();

        @Nullable Resource<Model> blockBrownMushroomBlockStem();

        @Nullable Resource<Model> blockBrownMushroomBlockStemAll();

        @Nullable Resource<Model> blockBrownMushroomBlockSw();

        @Nullable Resource<Model> blockBrownMushroomBlockW();

        @Nullable Resource<Model> blockBrownPaneN();

        @Nullable Resource<Model> blockBrownPaneNe();

        @Nullable Resource<Model> blockBrownPaneNs();

        @Nullable Resource<Model> blockBrownPaneNse();

        @Nullable Resource<Model> blockBrownPaneNsew();

        @Nullable Resource<Model> blockBrownWool();

        @Nullable Resource<Model> blockButton();

        @Nullable Resource<Model> blockButtonInventory();

        @Nullable Resource<Model> blockButtonPressed();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCakeSlice1();

        @Nullable Resource<Model> blockCakeSlice2();

        @Nullable Resource<Model> blockCakeSlice3();

        @Nullable Resource<Model> blockCakeSlice4();

        @Nullable Resource<Model> blockCakeSlice5();

        @Nullable Resource<Model> blockCakeSlice6();

        @Nullable Resource<Model> blockCakeUneaten();

        @Nullable Resource<Model> blockCarpet();

        @Nullable Resource<Model> blockCarpetBlack();

        @Nullable Resource<Model> blockCarpetBlue();

        @Nullable Resource<Model> blockCarpetBrown();

        @Nullable Resource<Model> blockCarpetCyan();

        @Nullable Resource<Model> blockCarpetGray();

        @Nullable Resource<Model> blockCarpetGreen();

        @Nullable Resource<Model> blockCarpetLightBlue();

        @Nullable Resource<Model> blockCarpetLime();

        @Nullable Resource<Model> blockCarpetMagenta();

        @Nullable Resource<Model> blockCarpetOrange();

        @Nullable Resource<Model> blockCarpetPink();

        @Nullable Resource<Model> blockCarpetPurple();

        @Nullable Resource<Model> blockCarpetRed();

        @Nullable Resource<Model> blockCarpetSilver();

        @Nullable Resource<Model> blockCarpetWhite();

        @Nullable Resource<Model> blockCarpetYellow();

        @Nullable Resource<Model> blockCarrotsStage0();

        @Nullable Resource<Model> blockCarrotsStage1();

        @Nullable Resource<Model> blockCarrotsStage2();

        @Nullable Resource<Model> blockCarrotsStage3();

        @Nullable Resource<Model> blockCauldronEmpty();

        @Nullable Resource<Model> blockCauldronLevel1();

        @Nullable Resource<Model> blockCauldronLevel2();

        @Nullable Resource<Model> blockCauldronLevel3();

        @Nullable Resource<Model> blockClay();

        @Nullable Resource<Model> blockCoalBlock();

        @Nullable Resource<Model> blockCoalOre();

        @Nullable Resource<Model> blockCoarseDirt();

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneWallInventory();

        @Nullable Resource<Model> blockCobblestoneWallMossyInventory();

        @Nullable Resource<Model> blockCobblestoneWallN();

        @Nullable Resource<Model> blockCobblestoneWallNe();

        @Nullable Resource<Model> blockCobblestoneWallNs();

        @Nullable Resource<Model> blockCobblestoneWallNsAbove();

        @Nullable Resource<Model> blockCobblestoneWallNse();

        @Nullable Resource<Model> blockCobblestoneWallNsew();

        @Nullable Resource<Model> blockCobblestoneWallPost();

        @Nullable Resource<Model> blockCocoaAge0S();

        @Nullable Resource<Model> blockCocoaAge1S();

        @Nullable Resource<Model> blockCocoaAge2S();

        @Nullable Resource<Model> blockColumnSide();

        @Nullable Resource<Model> blockCommandBlock();

        @Nullable Resource<Model> blockComparatorLit();

        @Nullable Resource<Model> blockComparatorLitSubtract();

        @Nullable Resource<Model> blockComparatorUnlit();

        @Nullable Resource<Model> blockComparatorUnlitSubtract();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCrop();

        @Nullable Resource<Model> blockCross();

        @Nullable Resource<Model> blockCube();

        @Nullable Resource<Model> blockCubeAll();

        @Nullable Resource<Model> blockCubeBottomTop();

        @Nullable Resource<Model> blockCubeColumn();

        @Nullable Resource<Model> blockCubeMirrored();

        @Nullable Resource<Model> blockCubeMirroredAll();

        @Nullable Resource<Model> blockCubeTop();

        @Nullable Resource<Model> blockCyanPaneN();

        @Nullable Resource<Model> blockCyanPaneNe();

        @Nullable Resource<Model> blockCyanPaneNs();

        @Nullable Resource<Model> blockCyanPaneNse();

        @Nullable Resource<Model> blockCyanPaneNsew();

        @Nullable Resource<Model> blockCyanWool();

        @Nullable Resource<Model> blockDaisy();

        @Nullable Resource<Model> blockDandelion();

        @Nullable Resource<Model> blockDarkOakBark();

        @Nullable Resource<Model> blockDarkOakDoorBottom();

        @Nullable Resource<Model> blockDarkOakDoorBottomRh();

        @Nullable Resource<Model> blockDarkOakDoorTop();

        @Nullable Resource<Model> blockDarkOakDoorTopRh();

        @Nullable Resource<Model> blockDarkOakFenceGateClosed();

        @Nullable Resource<Model> blockDarkOakFenceGateOpen();

        @Nullable Resource<Model> blockDarkOakFenceInventory();

        @Nullable Resource<Model> blockDarkOakFenceN();

        @Nullable Resource<Model> blockDarkOakFenceNe();

        @Nullable Resource<Model> blockDarkOakFenceNs();

        @Nullable Resource<Model> blockDarkOakFenceNse();

        @Nullable Resource<Model> blockDarkOakFenceNsew();

        @Nullable Resource<Model> blockDarkOakFencePost();

        @Nullable Resource<Model> blockDarkOakInnerStairs();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakLogSide();

        @Nullable Resource<Model> blockDarkOakOuterStairs();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakWallGateClosed();

        @Nullable Resource<Model> blockDarkOakWallGateOpen();

        @Nullable Resource<Model> blockDaylightDetector();

        @Nullable Resource<Model> blockDaylightDetectorInverted();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDetectorRailFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedNe();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedSw();

        @Nullable Resource<Model> blockDetectorRailRaisedNe();

        @Nullable Resource<Model> blockDetectorRailRaisedSw();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDiorite();

        @Nullable Resource<Model> blockDioriteSmooth();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDispenserVertical();

        @Nullable Resource<Model> blockDoorBottom();

        @Nullable Resource<Model> blockDoorBottomRh();

        @Nullable Resource<Model> blockDoorTop();

        @Nullable Resource<Model> blockDoorTopRh();

        @Nullable Resource<Model> blockDoubleFernBottom();

        @Nullable Resource<Model> blockDoubleFernTop();

        @Nullable Resource<Model> blockDoubleGrassBottom();

        @Nullable Resource<Model> blockDoubleGrassTop();

        @Nullable Resource<Model> blockDoublePaeoniaBottom();

        @Nullable Resource<Model> blockDoublePaeoniaTop();

        @Nullable Resource<Model> blockDoubleRoseBottom();

        @Nullable Resource<Model> blockDoubleRoseTop();

        @Nullable Resource<Model> blockDoubleStone();

        @Nullable Resource<Model> blockDoubleStoneTop();

        @Nullable Resource<Model> blockDoubleSunflowerBottom();

        @Nullable Resource<Model> blockDoubleSunflowerTop();

        @Nullable Resource<Model> blockDoubleSyringaBottom();

        @Nullable Resource<Model> blockDoubleSyringaTop();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockDropperVertical();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEnchantingTableBase();

        @Nullable Resource<Model> blockEndPortalFrameEmpty();

        @Nullable Resource<Model> blockEndPortalFrameFilled();

        @Nullable Resource<Model> blockEndStone();

        @Nullable Resource<Model> blockFarmland();

        @Nullable Resource<Model> blockFarmlandDry();

        @Nullable Resource<Model> blockFarmlandMoist();

        @Nullable Resource<Model> blockFenceGateClosed();

        @Nullable Resource<Model> blockFenceGateOpen();

        @Nullable Resource<Model> blockFenceInventory();

        @Nullable Resource<Model> blockFenceN();

        @Nullable Resource<Model> blockFenceNe();

        @Nullable Resource<Model> blockFenceNs();

        @Nullable Resource<Model> blockFenceNse();

        @Nullable Resource<Model> blockFenceNsew();

        @Nullable Resource<Model> blockFencePost();

        @Nullable Resource<Model> blockFern();

        @Nullable Resource<Model> blockFireFloor();

        @Nullable Resource<Model> blockFireFloorMain();

        @Nullable Resource<Model> blockFireN();

        @Nullable Resource<Model> blockFireNAlt();

        @Nullable Resource<Model> blockFireNAltFlip();

        @Nullable Resource<Model> blockFireNFlip();

        @Nullable Resource<Model> blockFireNFlipMain();

        @Nullable Resource<Model> blockFireNMain();

        @Nullable Resource<Model> blockFireNe();

        @Nullable Resource<Model> blockFireNeAlt();

        @Nullable Resource<Model> blockFireNeAltFlip();

        @Nullable Resource<Model> blockFireNeFlip();

        @Nullable Resource<Model> blockFireNeFlipMain();

        @Nullable Resource<Model> blockFireNeMain();

        @Nullable Resource<Model> blockFireNeu1();

        @Nullable Resource<Model> blockFireNeu1Alt();

        @Nullable Resource<Model> blockFireNeu1AltFlip();

        @Nullable Resource<Model> blockFireNeu1Flip();

        @Nullable Resource<Model> blockFireNeu1FlipMain();

        @Nullable Resource<Model> blockFireNeu1Main();

        @Nullable Resource<Model> blockFireNeu2();

        @Nullable Resource<Model> blockFireNeu2Alt();

        @Nullable Resource<Model> blockFireNeu2AltFlip();

        @Nullable Resource<Model> blockFireNeu2Flip();

        @Nullable Resource<Model> blockFireNeu2FlipMain();

        @Nullable Resource<Model> blockFireNeu2Main();

        @Nullable Resource<Model> blockFireNs();

        @Nullable Resource<Model> blockFireNsAlt();

        @Nullable Resource<Model> blockFireNsAltFlip();

        @Nullable Resource<Model> blockFireNsFlip();

        @Nullable Resource<Model> blockFireNsFlipMain();

        @Nullable Resource<Model> blockFireNsMain();

        @Nullable Resource<Model> blockFireNse();

        @Nullable Resource<Model> blockFireNseAlt();

        @Nullable Resource<Model> blockFireNseAltFlip();

        @Nullable Resource<Model> blockFireNseFlip();

        @Nullable Resource<Model> blockFireNseFlipMain();

        @Nullable Resource<Model> blockFireNseMain();

        @Nullable Resource<Model> blockFireNseu1();

        @Nullable Resource<Model> blockFireNseu1Alt();

        @Nullable Resource<Model> blockFireNseu1AltFlip();

        @Nullable Resource<Model> blockFireNseu1Flip();

        @Nullable Resource<Model> blockFireNseu1FlipMain();

        @Nullable Resource<Model> blockFireNseu1Main();

        @Nullable Resource<Model> blockFireNseu2();

        @Nullable Resource<Model> blockFireNseu2Alt();

        @Nullable Resource<Model> blockFireNseu2AltFlip();

        @Nullable Resource<Model> blockFireNseu2Flip();

        @Nullable Resource<Model> blockFireNseu2FlipMain();

        @Nullable Resource<Model> blockFireNseu2Main();

        @Nullable Resource<Model> blockFireNsew();

        @Nullable Resource<Model> blockFireNsewAlt();

        @Nullable Resource<Model> blockFireNsewAltFlip();

        @Nullable Resource<Model> blockFireNsewFlip();

        @Nullable Resource<Model> blockFireNsewFlipMain();

        @Nullable Resource<Model> blockFireNsewMain();

        @Nullable Resource<Model> blockFireNsewu1();

        @Nullable Resource<Model> blockFireNsewu1Alt();

        @Nullable Resource<Model> blockFireNsewu1AltFlip();

        @Nullable Resource<Model> blockFireNsewu1Flip();

        @Nullable Resource<Model> blockFireNsewu1FlipMain();

        @Nullable Resource<Model> blockFireNsewu1Main();

        @Nullable Resource<Model> blockFireNsewu2();

        @Nullable Resource<Model> blockFireNsewu2Alt();

        @Nullable Resource<Model> blockFireNsewu2AltFlip();

        @Nullable Resource<Model> blockFireNsewu2Flip();

        @Nullable Resource<Model> blockFireNsewu2FlipMain();

        @Nullable Resource<Model> blockFireNsewu2Main();

        @Nullable Resource<Model> blockFireNsu1();

        @Nullable Resource<Model> blockFireNsu1Alt();

        @Nullable Resource<Model> blockFireNsu1AltFlip();

        @Nullable Resource<Model> blockFireNsu1Flip();

        @Nullable Resource<Model> blockFireNsu1FlipMain();

        @Nullable Resource<Model> blockFireNsu1Main();

        @Nullable Resource<Model> blockFireNsu2();

        @Nullable Resource<Model> blockFireNsu2Alt();

        @Nullable Resource<Model> blockFireNsu2AltFlip();

        @Nullable Resource<Model> blockFireNsu2Flip();

        @Nullable Resource<Model> blockFireNsu2FlipMain();

        @Nullable Resource<Model> blockFireNsu2Main();

        @Nullable Resource<Model> blockFireNu1();

        @Nullable Resource<Model> blockFireNu1Alt();

        @Nullable Resource<Model> blockFireNu1AltFlip();

        @Nullable Resource<Model> blockFireNu1FlipMain();

        @Nullable Resource<Model> blockFireNu1Main();

        @Nullable Resource<Model> blockFireNu2();

        @Nullable Resource<Model> blockFireNu2Alt();

        @Nullable Resource<Model> blockFireNu2AltFlip();

        @Nullable Resource<Model> blockFireNu2Flip();

        @Nullable Resource<Model> blockFireNu2FlipMain();

        @Nullable Resource<Model> blockFireNu2Main();

        @Nullable Resource<Model> blockFireU1();

        @Nullable Resource<Model> blockFireU1Main();

        @Nullable Resource<Model> blockFireU2();

        @Nullable Resource<Model> blockFireU2Main();

        @Nullable Resource<Model> blockFlowerPot();

        @Nullable Resource<Model> blockFlowerPotAcacia();

        @Nullable Resource<Model> blockFlowerPotAllium();

        @Nullable Resource<Model> blockFlowerPotBirch();

        @Nullable Resource<Model> blockFlowerPotCactus();

        @Nullable Resource<Model> blockFlowerPotCross();

        @Nullable Resource<Model> blockFlowerPotDaisy();

        @Nullable Resource<Model> blockFlowerPotDandelion();

        @Nullable Resource<Model> blockFlowerPotDarkOak();

        @Nullable Resource<Model> blockFlowerPotDeadBush();

        @Nullable Resource<Model> blockFlowerPotFern();

        @Nullable Resource<Model> blockFlowerPotHoustonia();

        @Nullable Resource<Model> blockFlowerPotJungle();

        @Nullable Resource<Model> blockFlowerPotMushroomBrown();

        @Nullable Resource<Model> blockFlowerPotMushroomRed();

        @Nullable Resource<Model> blockFlowerPotOak();

        @Nullable Resource<Model> blockFlowerPotOrchid();

        @Nullable Resource<Model> blockFlowerPotRose();

        @Nullable Resource<Model> blockFlowerPotSpruce();

        @Nullable Resource<Model> blockFlowerPotTulipOrange();

        @Nullable Resource<Model> blockFlowerPotTulipPink();

        @Nullable Resource<Model> blockFlowerPotTulipRed();

        @Nullable Resource<Model> blockFlowerPotTulipWhite();

        @Nullable Resource<Model> blockFurnace();

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassBlack();

        @Nullable Resource<Model> blockGlassBlue();

        @Nullable Resource<Model> blockGlassBrown();

        @Nullable Resource<Model> blockGlassCyan();

        @Nullable Resource<Model> blockGlassGray();

        @Nullable Resource<Model> blockGlassGreen();

        @Nullable Resource<Model> blockGlassLightBlue();

        @Nullable Resource<Model> blockGlassLime();

        @Nullable Resource<Model> blockGlassMagenta();

        @Nullable Resource<Model> blockGlassOrange();

        @Nullable Resource<Model> blockGlassPaneN();

        @Nullable Resource<Model> blockGlassPaneNe();

        @Nullable Resource<Model> blockGlassPaneNs();

        @Nullable Resource<Model> blockGlassPaneNse();

        @Nullable Resource<Model> blockGlassPaneNsew();

        @Nullable Resource<Model> blockGlassPink();

        @Nullable Resource<Model> blockGlassPurple();

        @Nullable Resource<Model> blockGlassRed();

        @Nullable Resource<Model> blockGlassSilver();

        @Nullable Resource<Model> blockGlassWhite();

        @Nullable Resource<Model> blockGlassYellow();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGoldenRailActiveFlat();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedNe();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedSw();

        @Nullable Resource<Model> blockGoldenRailFlat();

        @Nullable Resource<Model> blockGoldenRailRaisedNe();

        @Nullable Resource<Model> blockGoldenRailRaisedSw();

        @Nullable Resource<Model> blockGranite();

        @Nullable Resource<Model> blockGraniteSmooth();

        @Nullable Resource<Model> blockGrass();

        @Nullable Resource<Model> blockGrassNormal();

        @Nullable Resource<Model> blockGrassSnowed();

        @Nullable Resource<Model> blockGravel();

        @Nullable Resource<Model> blockGrayPaneN();

        @Nullable Resource<Model> blockGrayPaneNe();

        @Nullable Resource<Model> blockGrayPaneNs();

        @Nullable Resource<Model> blockGrayPaneNse();

        @Nullable Resource<Model> blockGrayPaneNsew();

        @Nullable Resource<Model> blockGrayWool();

        @Nullable Resource<Model> blockGreenPaneN();

        @Nullable Resource<Model> blockGreenPaneNe();

        @Nullable Resource<Model> blockGreenPaneNs();

        @Nullable Resource<Model> blockGreenPaneNse();

        @Nullable Resource<Model> blockGreenPaneNsew();

        @Nullable Resource<Model> blockGreenWool();

        @Nullable Resource<Model> blockHalfSlab();

        @Nullable Resource<Model> blockHalfSlabAcacia();

        @Nullable Resource<Model> blockHalfSlabBirch();

        @Nullable Resource<Model> blockHalfSlabBrick();

        @Nullable Resource<Model> blockHalfSlabCobblestone();

        @Nullable Resource<Model> blockHalfSlabDarkOak();

        @Nullable Resource<Model> blockHalfSlabJungle();

        @Nullable Resource<Model> blockHalfSlabNetherBrick();

        @Nullable Resource<Model> blockHalfSlabOak();

        @Nullable Resource<Model> blockHalfSlabQuartz();

        @Nullable Resource<Model> blockHalfSlabRedSandstone();

        @Nullable Resource<Model> blockHalfSlabSandstone();

        @Nullable Resource<Model> blockHalfSlabSpruce();

        @Nullable Resource<Model> blockHalfSlabStone();

        @Nullable Resource<Model> blockHalfSlabStoneBrick();

        @Nullable Resource<Model> blockHardenedClay();

        @Nullable Resource<Model> blockHardenedClayBlack();

        @Nullable Resource<Model> blockHardenedClayBlue();

        @Nullable Resource<Model> blockHardenedClayBrown();

        @Nullable Resource<Model> blockHardenedClayCyan();

        @Nullable Resource<Model> blockHardenedClayGray();

        @Nullable Resource<Model> blockHardenedClayGreen();

        @Nullable Resource<Model> blockHardenedClayLightBlue();

        @Nullable Resource<Model> blockHardenedClayLime();

        @Nullable Resource<Model> blockHardenedClayMagenta();

        @Nullable Resource<Model> blockHardenedClayOrange();

        @Nullable Resource<Model> blockHardenedClayPink();

        @Nullable Resource<Model> blockHardenedClayPurple();

        @Nullable Resource<Model> blockHardenedClayRed();

        @Nullable Resource<Model> blockHardenedClaySilver();

        @Nullable Resource<Model> blockHardenedClayWhite();

        @Nullable Resource<Model> blockHardenedClayYellow();

        @Nullable Resource<Model> blockHay();

        @Nullable Resource<Model> blockHaySide();

        @Nullable Resource<Model> blockHeavyPressurePlateDown();

        @Nullable Resource<Model> blockHeavyPressurePlateInventory();

        @Nullable Resource<Model> blockHeavyPressurePlateUp();

        @Nullable Resource<Model> blockHopperDown();

        @Nullable Resource<Model> blockHopperSide();

        @Nullable Resource<Model> blockHoustonia();

        @Nullable Resource<Model> blockIce();

        @Nullable Resource<Model> blockInnerStairs();

        @Nullable Resource<Model> blockIronBlock();

        @Nullable Resource<Model> blockIronDoorBottom();

        @Nullable Resource<Model> blockIronDoorBottomRh();

        @Nullable Resource<Model> blockIronDoorTop();

        @Nullable Resource<Model> blockIronDoorTopRh();

        @Nullable Resource<Model> blockIronOre();

        @Nullable Resource<Model> blockIronTrapdoorBottom();

        @Nullable Resource<Model> blockIronTrapdoorOpen();

        @Nullable Resource<Model> blockIronTrapdoorTop();

        @Nullable Resource<Model> blockItemFrame();

        @Nullable Resource<Model> blockItemFrameMap();

        @Nullable Resource<Model> blockJukebox();

        @Nullable Resource<Model> blockJungleBark();

        @Nullable Resource<Model> blockJungleDoorBottom();

        @Nullable Resource<Model> blockJungleDoorBottomRh();

        @Nullable Resource<Model> blockJungleDoorTop();

        @Nullable Resource<Model> blockJungleDoorTopRh();

        @Nullable Resource<Model> blockJungleFenceGateClosed();

        @Nullable Resource<Model> blockJungleFenceGateOpen();

        @Nullable Resource<Model> blockJungleFenceInventory();

        @Nullable Resource<Model> blockJungleFenceN();

        @Nullable Resource<Model> blockJungleFenceNe();

        @Nullable Resource<Model> blockJungleFenceNs();

        @Nullable Resource<Model> blockJungleFenceNse();

        @Nullable Resource<Model> blockJungleFenceNsew();

        @Nullable Resource<Model> blockJungleFencePost();

        @Nullable Resource<Model> blockJungleInnerStairs();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleLogSide();

        @Nullable Resource<Model> blockJungleOuterStairs();

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockJungleWallGateClosed();

        @Nullable Resource<Model> blockJungleWallGateOpen();

        @Nullable Resource<Model> blockLadder();

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLeaves();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLeverOff();

        @Nullable Resource<Model> blockLightBluePaneN();

        @Nullable Resource<Model> blockLightBluePaneNe();

        @Nullable Resource<Model> blockLightBluePaneNs();

        @Nullable Resource<Model> blockLightBluePaneNse();

        @Nullable Resource<Model> blockLightBluePaneNsew();

        @Nullable Resource<Model> blockLightBlueWool();

        @Nullable Resource<Model> blockLightPressurePlateDown();

        @Nullable Resource<Model> blockLightPressurePlateInventory();

        @Nullable Resource<Model> blockLightPressurePlateUp();

        @Nullable Resource<Model> blockLimePaneN();

        @Nullable Resource<Model> blockLimePaneNe();

        @Nullable Resource<Model> blockLimePaneNs();

        @Nullable Resource<Model> blockLimePaneNse();

        @Nullable Resource<Model> blockLimePaneNsew();

        @Nullable Resource<Model> blockLimeWool();

        @Nullable Resource<Model> blockLitFurnace();

        @Nullable Resource<Model> blockLitPumpkin();

        @Nullable Resource<Model> blockLitRedstoneLamp();

        @Nullable Resource<Model> blockLitRedstoneOre();

        @Nullable Resource<Model> blockLitRedstoneTorch();

        @Nullable Resource<Model> blockLitRedstoneTorchWall();

        @Nullable Resource<Model> blockMagentaPaneN();

        @Nullable Resource<Model> blockMagentaPaneNe();

        @Nullable Resource<Model> blockMagentaPaneNs();

        @Nullable Resource<Model> blockMagentaPaneNse();

        @Nullable Resource<Model> blockMagentaPaneNsew();

        @Nullable Resource<Model> blockMagentaWool();

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMelonStemFruit();

        @Nullable Resource<Model> blockMelonStemGrowth0();

        @Nullable Resource<Model> blockMelonStemGrowth1();

        @Nullable Resource<Model> blockMelonStemGrowth2();

        @Nullable Resource<Model> blockMelonStemGrowth3();

        @Nullable Resource<Model> blockMelonStemGrowth4();

        @Nullable Resource<Model> blockMelonStemGrowth5();

        @Nullable Resource<Model> blockMelonStemGrowth6();

        @Nullable Resource<Model> blockMelonStemGrowth7();

        @Nullable Resource<Model> blockMobSpawnerCage();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMossyWallN();

        @Nullable Resource<Model> blockMossyWallNe();

        @Nullable Resource<Model> blockMossyWallNs();

        @Nullable Resource<Model> blockMossyWallNsAbove();

        @Nullable Resource<Model> blockMossyWallNse();

        @Nullable Resource<Model> blockMossyWallNsew();

        @Nullable Resource<Model> blockMossyWallPost();

        @Nullable Resource<Model> blockMycelium();

        @Nullable Resource<Model> blockNetherBrick();

        @Nullable Resource<Model> blockNetherBrickFenceInventory();

        @Nullable Resource<Model> blockNetherBrickFenceN();

        @Nullable Resource<Model> blockNetherBrickFenceNe();

        @Nullable Resource<Model> blockNetherBrickFenceNs();

        @Nullable Resource<Model> blockNetherBrickFenceNse();

        @Nullable Resource<Model> blockNetherBrickFenceNsew();

        @Nullable Resource<Model> blockNetherBrickFencePost();

        @Nullable Resource<Model> blockNetherBrickInnerStairs();

        @Nullable Resource<Model> blockNetherBrickOuterStairs();

        @Nullable Resource<Model> blockNetherBrickStairs();

        @Nullable Resource<Model> blockNetherWartStage0();

        @Nullable Resource<Model> blockNetherWartStage1();

        @Nullable Resource<Model> blockNetherWartStage2();

        @Nullable Resource<Model> blockNetherrack();

        @Nullable Resource<Model> blockNormalRailCurved();

        @Nullable Resource<Model> blockNormalRailFlat();

        @Nullable Resource<Model> blockNormalRailRaisedNe();

        @Nullable Resource<Model> blockNormalRailRaisedSw();

        @Nullable Resource<Model> blockNormalTorch();

        @Nullable Resource<Model> blockNormalTorchWall();

        @Nullable Resource<Model> blockNoteblock();

        @Nullable Resource<Model> blockOakBark();

        @Nullable Resource<Model> blockOakFenceGateClosed();

        @Nullable Resource<Model> blockOakFenceGateOpen();

        @Nullable Resource<Model> blockOakFenceInventory();

        @Nullable Resource<Model> blockOakFenceN();

        @Nullable Resource<Model> blockOakFenceNe();

        @Nullable Resource<Model> blockOakFenceNs();

        @Nullable Resource<Model> blockOakFenceNse();

        @Nullable Resource<Model> blockOakFenceNsew();

        @Nullable Resource<Model> blockOakFencePost();

        @Nullable Resource<Model> blockOakInnerStairs();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakLogSide();

        @Nullable Resource<Model> blockOakOuterStairs();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakWallGateClosed();

        @Nullable Resource<Model> blockOakWallGateOpen();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOrangePaneN();

        @Nullable Resource<Model> blockOrangePaneNe();

        @Nullable Resource<Model> blockOrangePaneNs();

        @Nullable Resource<Model> blockOrangePaneNse();

        @Nullable Resource<Model> blockOrangePaneNsew();

        @Nullable Resource<Model> blockOrangeTulip();

        @Nullable Resource<Model> blockOrangeWool();

        @Nullable Resource<Model> blockOrchid();

        @Nullable Resource<Model> blockOrientable();

        @Nullable Resource<Model> blockOrientableVertical();

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPaneN();

        @Nullable Resource<Model> blockPaneNe();

        @Nullable Resource<Model> blockPaneNs();

        @Nullable Resource<Model> blockPaneNse();

        @Nullable Resource<Model> blockPaneNsew();

        @Nullable Resource<Model> blockPinkPaneN();

        @Nullable Resource<Model> blockPinkPaneNe();

        @Nullable Resource<Model> blockPinkPaneNs();

        @Nullable Resource<Model> blockPinkPaneNse();

        @Nullable Resource<Model> blockPinkPaneNsew();

        @Nullable Resource<Model> blockPinkTulip();

        @Nullable Resource<Model> blockPinkWool();

        @Nullable Resource<Model> blockPiston();

        @Nullable Resource<Model> blockPistonExtended();

        @Nullable Resource<Model> blockPistonExtendedNormal();

        @Nullable Resource<Model> blockPistonHead();

        @Nullable Resource<Model> blockPistonHeadNormal();

        @Nullable Resource<Model> blockPistonHeadShort();

        @Nullable Resource<Model> blockPistonHeadShortNormal();

        @Nullable Resource<Model> blockPistonHeadShortSticky();

        @Nullable Resource<Model> blockPistonHeadSticky();

        @Nullable Resource<Model> blockPistonInventoryNormal();

        @Nullable Resource<Model> blockPistonInventorySticky();

        @Nullable Resource<Model> blockPistonNormal();

        @Nullable Resource<Model> blockPodzol();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPortalEw();

        @Nullable Resource<Model> blockPortalNs();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

        @Nullable Resource<Model> blockPressurePlateDown();

        @Nullable Resource<Model> blockPressurePlateInventory();

        @Nullable Resource<Model> blockPressurePlateUp();

        @Nullable Resource<Model> blockPrismarineBricks();

        @Nullable Resource<Model> blockPrismarineDark();

        @Nullable Resource<Model> blockPrismarineRough();

        @Nullable Resource<Model> blockPumpkin();

        @Nullable Resource<Model> blockPumpkinStemFruit();

        @Nullable Resource<Model> blockPumpkinStemGrowth0();

        @Nullable Resource<Model> blockPumpkinStemGrowth1();

        @Nullable Resource<Model> blockPumpkinStemGrowth2();

        @Nullable Resource<Model> blockPumpkinStemGrowth3();

        @Nullable Resource<Model> blockPumpkinStemGrowth4();

        @Nullable Resource<Model> blockPumpkinStemGrowth5();

        @Nullable Resource<Model> blockPumpkinStemGrowth6();

        @Nullable Resource<Model> blockPumpkinStemGrowth7();

        @Nullable Resource<Model> blockPurplePaneN();

        @Nullable Resource<Model> blockPurplePaneNe();

        @Nullable Resource<Model> blockPurplePaneNs();

        @Nullable Resource<Model> blockPurplePaneNse();

        @Nullable Resource<Model> blockPurplePaneNsew();

        @Nullable Resource<Model> blockPurpleWool();

        @Nullable Resource<Model> blockQuartzChiseled();

        @Nullable Resource<Model> blockQuartzInnerStairs();

        @Nullable Resource<Model> blockQuartzLines();

        @Nullable Resource<Model> blockQuartzNormal();

        @Nullable Resource<Model> blockQuartzOre();

        @Nullable Resource<Model> blockQuartzOuterStairs();

        @Nullable Resource<Model> blockQuartzStairs();

        @Nullable Resource<Model> blockQuartzTop();

        @Nullable Resource<Model> blockRailCurved();

        @Nullable Resource<Model> blockRailFlat();

        @Nullable Resource<Model> blockRailRaisedNe();

        @Nullable Resource<Model> blockRailRaisedSw();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlockC();

        @Nullable Resource<Model> blockRedMushroomBlockCapAll();

        @Nullable Resource<Model> blockRedMushroomBlockE();

        @Nullable Resource<Model> blockRedMushroomBlockInsideAll();

        @Nullable Resource<Model> blockRedMushroomBlockN();

        @Nullable Resource<Model> blockRedMushroomBlockNe();

        @Nullable Resource<Model> blockRedMushroomBlockNw();

        @Nullable Resource<Model> blockRedMushroomBlockS();

        @Nullable Resource<Model> blockRedMushroomBlockSe();

        @Nullable Resource<Model> blockRedMushroomBlockStem();

        @Nullable Resource<Model> blockRedMushroomBlockStemAll();

        @Nullable Resource<Model> blockRedMushroomBlockSw();

        @Nullable Resource<Model> blockRedMushroomBlockW();

        @Nullable Resource<Model> blockRedPaneN();

        @Nullable Resource<Model> blockRedPaneNe();

        @Nullable Resource<Model> blockRedPaneNs();

        @Nullable Resource<Model> blockRedPaneNse();

        @Nullable Resource<Model> blockRedPaneNsew();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedSandstoneAll();

        @Nullable Resource<Model> blockRedSandstoneChiseled();

        @Nullable Resource<Model> blockRedSandstoneInnerStairs();

        @Nullable Resource<Model> blockRedSandstoneNormal();

        @Nullable Resource<Model> blockRedSandstoneOuterStairs();

        @Nullable Resource<Model> blockRedSandstoneSmooth();

        @Nullable Resource<Model> blockRedSandstoneStairs();

        @Nullable Resource<Model> blockRedTulip();

        @Nullable Resource<Model> blockRedWool();

        @Nullable Resource<Model> blockRedstoneBlock();

        @Nullable Resource<Model> blockRedstoneN();

        @Nullable Resource<Model> blockRedstoneNe();

        @Nullable Resource<Model> blockRedstoneNone();

        @Nullable Resource<Model> blockRedstoneNse();

        @Nullable Resource<Model> blockRedstoneNsew();

        @Nullable Resource<Model> blockRedstoneNsue();

        @Nullable Resource<Model> blockRedstoneNue();

        @Nullable Resource<Model> blockRedstoneNuse();

        @Nullable Resource<Model> blockRedstoneNusue();

        @Nullable Resource<Model> blockRedstoneOre();

        @Nullable Resource<Model> blockRedstoneUeuw();

        @Nullable Resource<Model> blockRedstoneUew();

        @Nullable Resource<Model> blockRedstoneUne();

        @Nullable Resource<Model> blockRedstoneUns();

        @Nullable Resource<Model> blockRedstoneUnse();

        @Nullable Resource<Model> blockRedstoneUnsew();

        @Nullable Resource<Model> blockRedstoneUnsue();

        @Nullable Resource<Model> blockRedstoneUnsuew();

        @Nullable Resource<Model> blockRedstoneUnue();

        @Nullable Resource<Model> blockRedstoneUnus();

        @Nullable Resource<Model> blockRedstoneUnuse();

        @Nullable Resource<Model> blockRedstoneUnusew();

        @Nullable Resource<Model> blockRedstoneUnusue();

        @Nullable Resource<Model> blockRedstoneUnusueuw();

        @Nullable Resource<Model> blockRedstoneUnusuew();

        @Nullable Resource<Model> blockReeds();

        @Nullable Resource<Model> blockRepeater1tick();

        @Nullable Resource<Model> blockRepeater2tick();

        @Nullable Resource<Model> blockRepeater3tick();

        @Nullable Resource<Model> blockRepeater4tick();

        @Nullable Resource<Model> blockRepeaterLocked1tick();

        @Nullable Resource<Model> blockRepeaterLocked2tick();

        @Nullable Resource<Model> blockRepeaterLocked3tick();

        @Nullable Resource<Model> blockRepeaterLocked4tick();

        @Nullable Resource<Model> blockRepeaterOn1tick();

        @Nullable Resource<Model> blockRepeaterOn2tick();

        @Nullable Resource<Model> blockRepeaterOn3tick();

        @Nullable Resource<Model> blockRepeaterOn4tick();

        @Nullable Resource<Model> blockRepeaterOnLocked1tick();

        @Nullable Resource<Model> blockRepeaterOnLocked2tick();

        @Nullable Resource<Model> blockRepeaterOnLocked3tick();

        @Nullable Resource<Model> blockRepeaterOnLocked4tick();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstoneAll();

        @Nullable Resource<Model> blockSandstoneChiseled();

        @Nullable Resource<Model> blockSandstoneInnerStairs();

        @Nullable Resource<Model> blockSandstoneNormal();

        @Nullable Resource<Model> blockSandstoneOuterStairs();

        @Nullable Resource<Model> blockSandstoneSmooth();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSilverPaneN();

        @Nullable Resource<Model> blockSilverPaneNe();

        @Nullable Resource<Model> blockSilverPaneNs();

        @Nullable Resource<Model> blockSilverPaneNse();

        @Nullable Resource<Model> blockSilverPaneNsew();

        @Nullable Resource<Model> blockSilverWool();

        @Nullable Resource<Model> blockSlime();

        @Nullable Resource<Model> blockSnow();

        @Nullable Resource<Model> blockSnowHeight10();

        @Nullable Resource<Model> blockSnowHeight12();

        @Nullable Resource<Model> blockSnowHeight14();

        @Nullable Resource<Model> blockSnowHeight2();

        @Nullable Resource<Model> blockSnowHeight4();

        @Nullable Resource<Model> blockSnowHeight6();

        @Nullable Resource<Model> blockSnowHeight8();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSponge();

        @Nullable Resource<Model> blockSpongeWet();

        @Nullable Resource<Model> blockSpruceBark();

        @Nullable Resource<Model> blockSpruceDoorBottom();

        @Nullable Resource<Model> blockSpruceDoorBottomRh();

        @Nullable Resource<Model> blockSpruceDoorTop();

        @Nullable Resource<Model> blockSpruceDoorTopRh();

        @Nullable Resource<Model> blockSpruceFenceGateClosed();

        @Nullable Resource<Model> blockSpruceFenceGateOpen();

        @Nullable Resource<Model> blockSpruceFenceInventory();

        @Nullable Resource<Model> blockSpruceFenceN();

        @Nullable Resource<Model> blockSpruceFenceNe();

        @Nullable Resource<Model> blockSpruceFenceNs();

        @Nullable Resource<Model> blockSpruceFenceNse();

        @Nullable Resource<Model> blockSpruceFenceNsew();

        @Nullable Resource<Model> blockSpruceFencePost();

        @Nullable Resource<Model> blockSpruceInnerStairs();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceLogSide();

        @Nullable Resource<Model> blockSpruceOuterStairs();

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockSpruceWallGateClosed();

        @Nullable Resource<Model> blockSpruceWallGateOpen();

        @Nullable Resource<Model> blockStairs();

        @Nullable Resource<Model> blockStemFruit();

        @Nullable Resource<Model> blockStemGrowth0();

        @Nullable Resource<Model> blockStemGrowth1();

        @Nullable Resource<Model> blockStemGrowth2();

        @Nullable Resource<Model> blockStemGrowth3();

        @Nullable Resource<Model> blockStemGrowth4();

        @Nullable Resource<Model> blockStemGrowth5();

        @Nullable Resource<Model> blockStemGrowth6();

        @Nullable Resource<Model> blockStemGrowth7();

        @Nullable Resource<Model> blockStickyPiston();

        @Nullable Resource<Model> blockStone();

        @Nullable Resource<Model> blockStoneBrickInnerStairs();

        @Nullable Resource<Model> blockStoneBrickOuterStairs();

        @Nullable Resource<Model> blockStoneBrickStairs();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStoneButtonInventory();

        @Nullable Resource<Model> blockStoneButtonPressed();

        @Nullable Resource<Model> blockStoneInnerStairs();

        @Nullable Resource<Model> blockStoneMirrored();

        @Nullable Resource<Model> blockStoneOuterStairs();

        @Nullable Resource<Model> blockStonePressurePlateDown();

        @Nullable Resource<Model> blockStonePressurePlateInventory();

        @Nullable Resource<Model> blockStonePressurePlateUp();

        @Nullable Resource<Model> blockStoneStairs();

        @Nullable Resource<Model> blockStonebrickChiseled();

        @Nullable Resource<Model> blockStonebrickCracked();

        @Nullable Resource<Model> blockStonebrickMossy();

        @Nullable Resource<Model> blockStonebrickNormal();

        @Nullable Resource<Model> blockTallGrass();

        @Nullable Resource<Model> blockTallgrass();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockTorchWall();

        @Nullable Resource<Model> blockTrapdoorBottom();

        @Nullable Resource<Model> blockTrapdoorOpen();

        @Nullable Resource<Model> blockTrapdoorTop();

        @Nullable Resource<Model> blockTripwireAttachedN();

        @Nullable Resource<Model> blockTripwireAttachedNe();

        @Nullable Resource<Model> blockTripwireAttachedNs();

        @Nullable Resource<Model> blockTripwireAttachedNse();

        @Nullable Resource<Model> blockTripwireAttachedNsew();

        @Nullable Resource<Model> blockTripwireAttachedSuspendedN();

        @Nullable Resource<Model> blockTripwireAttachedSuspendedNe();

        @Nullable Resource<Model> blockTripwireAttachedSuspendedNs();

        @Nullable Resource<Model> blockTripwireAttachedSuspendedNse();

        @Nullable Resource<Model> blockTripwireAttachedSuspendedNsew();

        @Nullable Resource<Model> blockTripwireHook();

        @Nullable Resource<Model> blockTripwireHookAttached();

        @Nullable Resource<Model> blockTripwireHookAttachedPowered();

        @Nullable Resource<Model> blockTripwireHookAttachedSuspended();

        @Nullable Resource<Model> blockTripwireHookAttachedSuspendedPowered();

        @Nullable Resource<Model> blockTripwireHookPowered();

        @Nullable Resource<Model> blockTripwireN();

        @Nullable Resource<Model> blockTripwireNe();

        @Nullable Resource<Model> blockTripwireNs();

        @Nullable Resource<Model> blockTripwireNse();

        @Nullable Resource<Model> blockTripwireNsew();

        @Nullable Resource<Model> blockTripwireSuspendedN();

        @Nullable Resource<Model> blockTripwireSuspendedNe();

        @Nullable Resource<Model> blockTripwireSuspendedNs();

        @Nullable Resource<Model> blockTripwireSuspendedNse();

        @Nullable Resource<Model> blockTripwireSuspendedNsew();

        @Nullable Resource<Model> blockUnlitRedstoneLamp();

        @Nullable Resource<Model> blockUnlitRedstoneTorch();

        @Nullable Resource<Model> blockUnlitRedstoneTorchWall();

        @Nullable Resource<Model> blockUpperSlab();

        @Nullable Resource<Model> blockUpperSlabAcacia();

        @Nullable Resource<Model> blockUpperSlabBirch();

        @Nullable Resource<Model> blockUpperSlabBrick();

        @Nullable Resource<Model> blockUpperSlabCobblestone();

        @Nullable Resource<Model> blockUpperSlabDarkOak();

        @Nullable Resource<Model> blockUpperSlabJungle();

        @Nullable Resource<Model> blockUpperSlabNetherBrick();

        @Nullable Resource<Model> blockUpperSlabOak();

        @Nullable Resource<Model> blockUpperSlabQuartz();

        @Nullable Resource<Model> blockUpperSlabRedSandstone();

        @Nullable Resource<Model> blockUpperSlabSandstone();

        @Nullable Resource<Model> blockUpperSlabSpruce();

        @Nullable Resource<Model> blockUpperSlabStone();

        @Nullable Resource<Model> blockUpperSlabStoneBrick();

        @Nullable Resource<Model> blockVine1();

        @Nullable Resource<Model> blockVine1u();

        @Nullable Resource<Model> blockVine2();

        @Nullable Resource<Model> blockVine2Opposite();

        @Nullable Resource<Model> blockVine2u();

        @Nullable Resource<Model> blockVine2uOpposite();

        @Nullable Resource<Model> blockVine3();

        @Nullable Resource<Model> blockVine3u();

        @Nullable Resource<Model> blockVine4();

        @Nullable Resource<Model> blockVine4u();

        @Nullable Resource<Model> blockVineU();

        @Nullable Resource<Model> blockWallGateClosed();

        @Nullable Resource<Model> blockWallGateOpen();

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallN();

        @Nullable Resource<Model> blockWallNe();

        @Nullable Resource<Model> blockWallNs();

        @Nullable Resource<Model> blockWallNsAbove();

        @Nullable Resource<Model> blockWallNse();

        @Nullable Resource<Model> blockWallNsew();

        @Nullable Resource<Model> blockWallPost();

        @Nullable Resource<Model> blockWaterlily();

        @Nullable Resource<Model> blockWeb();

        @Nullable Resource<Model> blockWheatStage0();

        @Nullable Resource<Model> blockWheatStage1();

        @Nullable Resource<Model> blockWheatStage2();

        @Nullable Resource<Model> blockWheatStage3();

        @Nullable Resource<Model> blockWheatStage4();

        @Nullable Resource<Model> blockWheatStage5();

        @Nullable Resource<Model> blockWheatStage6();

        @Nullable Resource<Model> blockWheatStage7();

        @Nullable Resource<Model> blockWhitePaneN();

        @Nullable Resource<Model> blockWhitePaneNe();

        @Nullable Resource<Model> blockWhitePaneNs();

        @Nullable Resource<Model> blockWhitePaneNse();

        @Nullable Resource<Model> blockWhitePaneNsew();

        @Nullable Resource<Model> blockWhiteTulip();

        @Nullable Resource<Model> blockWhiteWool();

        @Nullable Resource<Model> blockWoodenButton();

        @Nullable Resource<Model> blockWoodenButtonInventory();

        @Nullable Resource<Model> blockWoodenButtonPressed();

        @Nullable Resource<Model> blockWoodenDoorBottom();

        @Nullable Resource<Model> blockWoodenDoorBottomRh();

        @Nullable Resource<Model> blockWoodenDoorTop();

        @Nullable Resource<Model> blockWoodenDoorTopRh();

        @Nullable Resource<Model> blockWoodenPressurePlateDown();

        @Nullable Resource<Model> blockWoodenPressurePlateInventory();

        @Nullable Resource<Model> blockWoodenPressurePlateUp();

        @Nullable Resource<Model> blockWoodenTrapdoorBottom();

        @Nullable Resource<Model> blockWoodenTrapdoorOpen();

        @Nullable Resource<Model> blockWoodenTrapdoorTop();

        @Nullable Resource<Model> blockYellowPaneN();

        @Nullable Resource<Model> blockYellowPaneNe();

        @Nullable Resource<Model> blockYellowPaneNs();

        @Nullable Resource<Model> blockYellowPaneNse();

        @Nullable Resource<Model> blockYellowPaneNsew();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaFence();

        @Nullable Resource<Model> itemAcaciaFenceGate();

        @Nullable Resource<Model> itemAcaciaLeaves();

        @Nullable Resource<Model> itemAcaciaLog();

        @Nullable Resource<Model> itemAcaciaPlanks();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAndesite();

        @Nullable Resource<Model> itemAndesiteSmooth();

        @Nullable Resource<Model> itemAnvilIntact();

        @Nullable Resource<Model> itemAnvilSlightlyDamaged();

        @Nullable Resource<Model> itemAnvilVeryDamaged();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBanner();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBeacon();

        @Nullable Resource<Model> itemBed();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchFence();

        @Nullable Resource<Model> itemBirchFenceGate();

        @Nullable Resource<Model> itemBirchLeaves();

        @Nullable Resource<Model> itemBirchLog();

        @Nullable Resource<Model> itemBirchPlanks();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlackStainedHardenedClay();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueStainedGlass();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBlueStainedHardenedClay();

        @Nullable Resource<Model> itemBlueWool();

        @Nullable Resource<Model> itemBoat();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBookshelf();

        @Nullable Resource<Model> itemBottleDrinkable();

        @Nullable Resource<Model> itemBottleSplash();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowPulling0();

        @Nullable Resource<Model> itemBowPulling1();

        @Nullable Resource<Model> itemBowPulling2();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickBlock();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownMushroomBlock();

        @Nullable Resource<Model> itemBrownStainedGlass();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemBrownStainedHardenedClay();

        @Nullable Resource<Model> itemBrownWool();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemChainmailBoots();

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChiseledBrickMonsterEgg();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemChiseledRedSandstone();

        @Nullable Resource<Model> itemChiseledSandstone();

        @Nullable Resource<Model> itemChiseledStonebrick();

        @Nullable Resource<Model> itemClay();

        @Nullable Resource<Model> itemClayBall();

        @Nullable Resource<Model> itemClock();

        @Nullable Resource<Model> itemClownfish();

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoalBlock();

        @Nullable Resource<Model> itemCoalOre();

        @Nullable Resource<Model> itemCoarseDirt();

        @Nullable Resource<Model> itemCobblestone();

        @Nullable Resource<Model> itemCobblestoneMonsterEgg();

        @Nullable Resource<Model> itemCobblestoneSlab();

        @Nullable Resource<Model> itemCobblestoneWall();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCommandBlock();

        @Nullable Resource<Model> itemCommandBlockMinecart();

        @Nullable Resource<Model> itemComparator();

        @Nullable Resource<Model> itemCompass();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCrackedBrickMonsterEgg();

        @Nullable Resource<Model> itemCrackedStonebrick();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCyanCarpet();

        @Nullable Resource<Model> itemCyanStainedGlass();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemCyanStainedHardenedClay();

        @Nullable Resource<Model> itemCyanWool();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakFence();

        @Nullable Resource<Model> itemDarkOakFenceGate();

        @Nullable Resource<Model> itemDarkOakLeaves();

        @Nullable Resource<Model> itemDarkOakLog();

        @Nullable Resource<Model> itemDarkOakPlanks();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemDarkPrismarine();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBlock();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondOre();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDiorite();

        @Nullable Resource<Model> itemDioriteSmooth();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDoubleFern();

        @Nullable Resource<Model> itemDoubleGrass();

        @Nullable Resource<Model> itemDoubleRose();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemDropper();

        @Nullable Resource<Model> itemDyeBlack();

        @Nullable Resource<Model> itemDyeBlue();

        @Nullable Resource<Model> itemDyeBrown();

        @Nullable Resource<Model> itemDyeCyan();

        @Nullable Resource<Model> itemDyeGray();

        @Nullable Resource<Model> itemDyeGreen();

        @Nullable Resource<Model> itemDyeLightBlue();

        @Nullable Resource<Model> itemDyeLime();

        @Nullable Resource<Model> itemDyeMagenta();

        @Nullable Resource<Model> itemDyeOrange();

        @Nullable Resource<Model> itemDyePink();

        @Nullable Resource<Model> itemDyePurple();

        @Nullable Resource<Model> itemDyeRed();

        @Nullable Resource<Model> itemDyeSilver();

        @Nullable Resource<Model> itemDyeWhite();

        @Nullable Resource<Model> itemDyeYellow();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEmeraldBlock();

        @Nullable Resource<Model> itemEmeraldOre();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemEnchantingTable();

        @Nullable Resource<Model> itemEndPortalFrame();

        @Nullable Resource<Model> itemEndStone();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireworkCharge();

        @Nullable Resource<Model> itemFireworks();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlowstone();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoldBlock();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldOre();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenCarrot();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenRail();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGraniteSmooth();

        @Nullable Resource<Model> itemGrass();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayCarpet();

        @Nullable Resource<Model> itemGrayStainedGlass();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGrayStainedHardenedClay();

        @Nullable Resource<Model> itemGrayWool();

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGreenStainedHardenedClay();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemHardenedClay();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHoustonia();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBlock();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronOre();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemIronTrapdoor();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleFence();

        @Nullable Resource<Model> itemJungleFenceGate();

        @Nullable Resource<Model> itemJungleLeaves();

        @Nullable Resource<Model> itemJungleLog();

        @Nullable Resource<Model> itemJunglePlanks();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLightBlueCarpet();

        @Nullable Resource<Model> itemLightBlueStainedGlass();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightBlueStainedHardenedClay();

        @Nullable Resource<Model> itemLightBlueWool();

        @Nullable Resource<Model> itemLightWeightedPressurePlate();

        @Nullable Resource<Model> itemLimeCarpet();

        @Nullable Resource<Model> itemLimeStainedGlass();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLimeStainedHardenedClay();

        @Nullable Resource<Model> itemLimeWool();

        @Nullable Resource<Model> itemLitFurnace();

        @Nullable Resource<Model> itemLitPumpkin();

        @Nullable Resource<Model> itemMagentaCarpet();

        @Nullable Resource<Model> itemMagentaStainedGlass();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemMagentaStainedHardenedClay();

        @Nullable Resource<Model> itemMagentaWool();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonBlock();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMobSpawner();

        @Nullable Resource<Model> itemMossyBrickMonsterEgg();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMossyCobblestoneWall();

        @Nullable Resource<Model> itemMossyStonebrick();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMutton();

        @Nullable Resource<Model> itemMycelium();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherBrickFence();

        @Nullable Resource<Model> itemNetherBrickSlab();

        @Nullable Resource<Model> itemNetherBrickStairs();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherbrick();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteblock();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

        @Nullable Resource<Model> itemOakLeaves();

        @Nullable Resource<Model> itemOakLog();

        @Nullable Resource<Model> itemOakPlanks();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOldWoodSlab();

        @Nullable Resource<Model> itemOrangeCarpet();

        @Nullable Resource<Model> itemOrangeStainedGlass();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeStainedHardenedClay();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOrangeWool();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPaeonia();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemPinkCarpet();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkStainedHardenedClay();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPodzol();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPrismarine();

        @Nullable Resource<Model> itemPrismarineBricks();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPumpkin();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleCarpet();

        @Nullable Resource<Model> itemPurpleStainedGlass();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemPurpleStainedHardenedClay();

        @Nullable Resource<Model> itemPurpleWool();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemQuartzBlock();

        @Nullable Resource<Model> itemQuartzColumn();

        @Nullable Resource<Model> itemQuartzOre();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRecord11();

        @Nullable Resource<Model> itemRecord13();

        @Nullable Resource<Model> itemRecordBlocks();

        @Nullable Resource<Model> itemRecordCat();

        @Nullable Resource<Model> itemRecordChirp();

        @Nullable Resource<Model> itemRecordFar();

        @Nullable Resource<Model> itemRecordMall();

        @Nullable Resource<Model> itemRecordMellohi();

        @Nullable Resource<Model> itemRecordStal();

        @Nullable Resource<Model> itemRecordStrad();

        @Nullable Resource<Model> itemRecordWait();

        @Nullable Resource<Model> itemRecordWard();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedSandstone();

        @Nullable Resource<Model> itemRedSandstoneSlab();

        @Nullable Resource<Model> itemRedSandstoneStairs();

        @Nullable Resource<Model> itemRedStainedGlass();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedStainedHardenedClay();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRedWool();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneBlock();

        @Nullable Resource<Model> itemRedstoneLamp();

        @Nullable Resource<Model> itemRedstoneOre();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemReeds();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemSeaLantern();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemSign();

        @Nullable Resource<Model> itemSilverCarpet();

        @Nullable Resource<Model> itemSilverStainedGlass();

        @Nullable Resource<Model> itemSilverStainedGlassPane();

        @Nullable Resource<Model> itemSilverStainedHardenedClay();

        @Nullable Resource<Model> itemSilverWool();

        @Nullable Resource<Model> itemSkullChar();

        @Nullable Resource<Model> itemSkullCreeper();

        @Nullable Resource<Model> itemSkullSkeleton();

        @Nullable Resource<Model> itemSkullWither();

        @Nullable Resource<Model> itemSkullZombie();

        @Nullable Resource<Model> itemSlime();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSmoothRedSandstone();

        @Nullable Resource<Model> itemSmoothSandstone();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowLayer();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSpawnEgg();

        @Nullable Resource<Model> itemSpeckledMelon();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemSpongeWet();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceFence();

        @Nullable Resource<Model> itemSpruceFenceGate();

        @Nullable Resource<Model> itemSpruceLeaves();

        @Nullable Resource<Model> itemSpruceLog();

        @Nullable Resource<Model> itemSprucePlanks();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickMonsterEgg();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStoneMonsterEgg();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSlab();

        @Nullable Resource<Model> itemStoneStairs();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStonebrick();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSyringa();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTrapdoor();

        @Nullable Resource<Model> itemTrappedChest();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWaterlily();

        @Nullable Resource<Model> itemWeb();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteStainedHardenedClay();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWoodOldSlab();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenButton();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenPressurePlate();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemYellowStainedHardenedClay();

        @Nullable Resource<Model> itemYellowWool();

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
