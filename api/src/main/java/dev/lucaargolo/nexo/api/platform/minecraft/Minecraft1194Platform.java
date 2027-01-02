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
public interface Minecraft1194Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1190Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft1190Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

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

        @NotNull Minecraft1140Platform.SoundsEvent event();

        @NotNull SoundsItem item();

        @NotNull SoundsMusic music();

        @NotNull Minecraft1190Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft1190Platform.LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1160Platform.LootsGameplay gameplay();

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

        @NotNull Minecraft1180Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1150Platform.ImagesMap map();

        @NotNull ImagesMisc misc();

        @NotNull Minecraft1190Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1170Platform.ImagesModels models();

        @NotNull Minecraft1190Platform.ImagesPainting painting();

        @NotNull Minecraft1190Platform.ImagesParticle particle();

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

        @NotNull EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull BiomeTags biome();

        @NotNull Minecraft1190Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1193Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> cherryButton();

        @NotNull Feature.Identity<BlockBase> cherryDoor();

        @NotNull Feature.Identity<BlockBase> cherryFence();

        @NotNull Feature.Identity<BlockBase> cherryFenceGate();

        @NotNull Feature.Identity<BlockBase> cherryHangingSign();

        @NotNull Feature.Identity<BlockBase> cherryLeaves();

        @NotNull Feature.Identity<BlockBase> cherryLog();

        @NotNull Feature.Identity<BlockBase> cherryPlanks();

        @NotNull Feature.Identity<BlockBase> cherryPressurePlate();

        @NotNull Feature.Identity<BlockBase> cherrySapling();

        @NotNull Feature.Identity<BlockBase> cherrySign();

        @NotNull Feature.Identity<BlockBase> cherrySlab();

        @NotNull Feature.Identity<BlockBase> cherryStairs();

        @NotNull Feature.Identity<BlockBase> cherryTrapdoor();

        @NotNull Feature.Identity<BlockBase> cherryWallHangingSign();

        @NotNull Feature.Identity<BlockBase> cherryWallSign();

        @NotNull Feature.Identity<BlockBase> cherryWood();

        @NotNull Feature.Identity<BlockBase> decoratedPot();

        @NotNull Feature.Identity<BlockBase> pinkPetals();

        @NotNull Feature.Identity<BlockBase> pottedCherrySapling();

        @NotNull Feature.Identity<BlockBase> pottedTorchflower();

        @NotNull Feature.Identity<BlockBase> strippedCherryLog();

        @NotNull Feature.Identity<BlockBase> strippedCherryWood();

        @NotNull Feature.Identity<BlockBase> suspiciousSand();

        @NotNull Feature.Identity<BlockBase> torchflower();

        @NotNull Feature.Identity<BlockBase> torchflowerCrop();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1193Platform.Items {

        @NotNull Feature.Identity<ItemBase> brush();

        @NotNull Feature.Identity<ItemBase> cherryBoat();

        @NotNull Feature.Identity<ItemBase> cherryButton();

        @NotNull Feature.Identity<ItemBase> cherryChestBoat();

        @NotNull Feature.Identity<ItemBase> cherryDoor();

        @NotNull Feature.Identity<ItemBase> cherryFence();

        @NotNull Feature.Identity<ItemBase> cherryFenceGate();

        @NotNull Feature.Identity<ItemBase> cherryHangingSign();

        @NotNull Feature.Identity<ItemBase> cherryLeaves();

        @NotNull Feature.Identity<ItemBase> cherryLog();

        @NotNull Feature.Identity<ItemBase> cherryPlanks();

        @NotNull Feature.Identity<ItemBase> cherryPressurePlate();

        @NotNull Feature.Identity<ItemBase> cherrySapling();

        @NotNull Feature.Identity<ItemBase> cherrySign();

        @NotNull Feature.Identity<ItemBase> cherrySlab();

        @NotNull Feature.Identity<ItemBase> cherryStairs();

        @NotNull Feature.Identity<ItemBase> cherryTrapdoor();

        @NotNull Feature.Identity<ItemBase> cherryWood();

        @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> decoratedPot();

        @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> pinkPetals();

        @NotNull Feature.Identity<ItemBase> potteryShardArcher();

        @NotNull Feature.Identity<ItemBase> potteryShardArmsUp();

        @NotNull Feature.Identity<ItemBase> potteryShardPrize();

        @NotNull Feature.Identity<ItemBase> potteryShardSkull();

        @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> snifferSpawnEgg();

        @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> strippedCherryLog();

        @NotNull Feature.Identity<ItemBase> strippedCherryWood();

        @NotNull Feature.Identity<ItemBase> suspiciousSand();

        @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> torchflower();

        @NotNull Feature.Identity<ItemBase> torchflowerSeeds();

        @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate();

        @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1193Platform.Entities {

        @NotNull Feature.Identity<EntityBase> blockDisplay();

        @NotNull Feature.Identity<EntityBase> interaction();

        @NotNull Feature.Identity<EntityBase> itemDisplay();

        @NotNull Feature.Identity<EntityBase> sniffer();

        @NotNull Feature.Identity<EntityBase> textDisplay();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1193Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> cherryLeavesBreak();

        @NotNull Feature.Identity<SoundBase> cherryLeavesFall();

        @NotNull Feature.Identity<SoundBase> cherryLeavesHit();

        @NotNull Feature.Identity<SoundBase> cherryLeavesPlace();

        @NotNull Feature.Identity<SoundBase> cherryLeavesStep();

        @NotNull Feature.Identity<SoundBase> cherrySaplingBreak();

        @NotNull Feature.Identity<SoundBase> cherrySaplingFall();

        @NotNull Feature.Identity<SoundBase> cherrySaplingHit();

        @NotNull Feature.Identity<SoundBase> cherrySaplingPlace();

        @NotNull Feature.Identity<SoundBase> cherrySaplingStep();

        @NotNull Feature.Identity<SoundBase> cherryWoodBreak();

        @NotNull Feature.Identity<SoundBase> cherryWoodFall();

        @NotNull Feature.Identity<SoundBase> cherryWoodHit();

        @NotNull Feature.Identity<SoundBase> cherryWoodPlace();

        @NotNull Feature.Identity<SoundBase> cherryWoodStep();

        @NotNull Feature.Identity<SoundBase> cherryWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> cherryWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> cherryWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> cherryWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> cherryWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> cherryWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> cherryWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> cherryWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> cherryWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> cherryWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> cherryWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> decoratedPotBreak();

        @NotNull Feature.Identity<SoundBase> decoratedPotFall();

        @NotNull Feature.Identity<SoundBase> decoratedPotHit();

        @NotNull Feature.Identity<SoundBase> decoratedPotPlace();

        @NotNull Feature.Identity<SoundBase> decoratedPotShatter();

        @NotNull Feature.Identity<SoundBase> decoratedPotStep();

        @NotNull Feature.Identity<SoundBase> pinkPetalsBreak();

        @NotNull Feature.Identity<SoundBase> pinkPetalsFall();

        @NotNull Feature.Identity<SoundBase> pinkPetalsHit();

        @NotNull Feature.Identity<SoundBase> pinkPetalsPlace();

        @NotNull Feature.Identity<SoundBase> pinkPetalsStep();

        @NotNull Feature.Identity<SoundBase> suspiciousSandBreak();

        @NotNull Feature.Identity<SoundBase> suspiciousSandFall();

        @NotNull Feature.Identity<SoundBase> suspiciousSandHit();

        @NotNull Feature.Identity<SoundBase> suspiciousSandPlace();

        @NotNull Feature.Identity<SoundBase> suspiciousSandStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1193Platform.SoundsEntity {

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

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft1190Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> brushBrushSandCompleted();

        @NotNull Feature.Identity<SoundBase> brushBrushing();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusic extends Minecraft1190Platform.SoundsMusic {

        @NotNull Feature.Identity<SoundBase> overworldCherryGrove();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft1190Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> drippingCherryLeaves();

        @NotNull Feature.Identity<ParticleBase> fallingCherryLeaves();

        @NotNull Feature.Identity<ParticleBase> landingCherryLeaves();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1193Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> cherryButton();

        @NotNull Feature.Identity<LootBase> cherryDoor();

        @NotNull Feature.Identity<LootBase> cherryFence();

        @NotNull Feature.Identity<LootBase> cherryFenceGate();

        @NotNull Feature.Identity<LootBase> cherryHangingSign();

        @NotNull Feature.Identity<LootBase> cherryLeaves();

        @NotNull Feature.Identity<LootBase> cherryLog();

        @NotNull Feature.Identity<LootBase> cherryPlanks();

        @NotNull Feature.Identity<LootBase> cherryPressurePlate();

        @NotNull Feature.Identity<LootBase> cherrySapling();

        @NotNull Feature.Identity<LootBase> cherrySign();

        @NotNull Feature.Identity<LootBase> cherrySlab();

        @NotNull Feature.Identity<LootBase> cherryStairs();

        @NotNull Feature.Identity<LootBase> cherryTrapdoor();

        @NotNull Feature.Identity<LootBase> cherryWood();

        @NotNull Feature.Identity<LootBase> decoratedPot();

        @NotNull Feature.Identity<LootBase> pinkPetals();

        @NotNull Feature.Identity<LootBase> pottedCherrySapling();

        @NotNull Feature.Identity<LootBase> pottedTorchflower();

        @NotNull Feature.Identity<LootBase> strippedCherryLog();

        @NotNull Feature.Identity<LootBase> strippedCherryWood();

        @NotNull Feature.Identity<LootBase> suspiciousSand();

        @NotNull Feature.Identity<LootBase> torchflower();

        @NotNull Feature.Identity<LootBase> torchflowerCrop();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1193Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> sniffer();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1190Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> cherryBees005();

        @NotNull Feature.Identity<DecorationBase> cherryChecked();

        @NotNull Feature.Identity<DecorationBase> flowerCherry();

        @NotNull Feature.Identity<DecorationBase> treesCherry();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1193Platform.Commands {

        @NotNull Feature.Identity<CommandBase> damage();

        @NotNull Feature.Identity<CommandBase> ride();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1193Platform.PropertiesBlock {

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted();

        @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge();

    }

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft1190Platform.Shaders {

        @Nullable Resource<Shader> rendertypeTextBackground();

        @Nullable Resource<Shader> rendertypeTextBackgroundSeeThrough();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1193Platform.ImagesBlock {

        @Nullable Resource<Image> cherryDoorBottom();

        @Nullable Resource<Image> cherryDoorTop();

        @Nullable Resource<Image> cherryLeaves();

        @Nullable Resource<Image> cherryLog();

        @Nullable Resource<Image> cherryLogTop();

        @Nullable Resource<Image> cherryPlanks();

        @Nullable Resource<Image> cherrySapling();

        @Nullable Resource<Image> cherryTrapdoor();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pinkPetalsStem();

        @Nullable Resource<Image> strippedCherryLog();

        @Nullable Resource<Image> strippedCherryLogTop();

        @Nullable Resource<Image> suspiciousSand0();

        @Nullable Resource<Image> suspiciousSand1();

        @Nullable Resource<Image> suspiciousSand2();

        @Nullable Resource<Image> suspiciousSand3();

        @Nullable Resource<Image> torchflower();

        @Nullable Resource<Image> torchflowerCropStage0();

        @Nullable Resource<Image> torchflowerCropStage1();

        @Nullable Resource<Image> torchflowerCropStage2();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1193Platform.ImagesEntity {

        @Nullable Resource<Image> boatCherry();

        @Nullable Resource<Image> chestBoatCherry();

        @Nullable Resource<Image> decoratedPotDecoratedPotBase();

        @Nullable Resource<Image> decoratedPotDecoratedPotSide();

        @Nullable Resource<Image> decoratedPotPotteryPatternArcher();

        @Nullable Resource<Image> decoratedPotPotteryPatternArmsUp();

        @Nullable Resource<Image> decoratedPotPotteryPatternPrize();

        @Nullable Resource<Image> decoratedPotPotteryPatternSkull();

        @Nullable Resource<Image> signsCherry();

        @Nullable Resource<Image> signsHangingCherry();

        @Nullable Resource<Image> snifferSniffer();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft1193Platform.ImagesGui {

        @Nullable Resource<Image> containerLegacySmithing();

        @Nullable Resource<Image> footerSeparator();

        @Nullable Resource<Image> hangingSignsCherry();

        @Nullable Resource<Image> headerSeparator();

        @Nullable Resource<Image> infoIcon();

        @Nullable Resource<Image> lightDirtBackground();

        @Nullable Resource<Image> slider();

        @Nullable Resource<Image> tabButton();

        @Nullable Resource<Image> unseenNotification();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1193Platform.ImagesItem {

        @Nullable Resource<Image> brush();

        @Nullable Resource<Image> cherryBoat();

        @Nullable Resource<Image> cherryChestBoat();

        @Nullable Resource<Image> cherryDoor();

        @Nullable Resource<Image> cherryHangingSign();

        @Nullable Resource<Image> cherrySign();

        @Nullable Resource<Image> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Image> duneArmorTrimSmithingTemplate();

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

        @Nullable Resource<Image> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> potteryShardArcher();

        @Nullable Resource<Image> potteryShardArmsUp();

        @Nullable Resource<Image> potteryShardPrize();

        @Nullable Resource<Image> potteryShardSkull();

        @Nullable Resource<Image> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Image> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> torchflowerSeeds();

        @Nullable Resource<Image> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wildArmorTrimSmithingTemplate();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc {

        @Nullable Resource<Image> enchantedGlintEntity();

        @Nullable Resource<Image> enchantedGlintItem();

        @Nullable Resource<Image> forcefield();

        @Nullable Resource<Image> nausea();

        @Nullable Resource<Image> powderSnowOutline();

        @Nullable Resource<Image> pumpkinblur();

        @Nullable Resource<Image> shadow();

        @Nullable Resource<Image> spyglassScope();

        @Nullable Resource<Image> underwater();

        @Nullable Resource<Image> unknownPack();

        @Nullable Resource<Image> unknownServer();

        @Nullable Resource<Image> vignette();

        @Nullable Resource<Image> white();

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

        @Nullable Resource<Image> itemsBootsTrim();

        @Nullable Resource<Image> itemsChestplateTrim();

        @Nullable Resource<Image> itemsHelmetTrim();

        @Nullable Resource<Image> itemsLeggingsTrim();

        @Nullable Resource<Image> modelsArmorCoast();

        @Nullable Resource<Image> modelsArmorCoastLeggings();

        @Nullable Resource<Image> modelsArmorDune();

        @Nullable Resource<Image> modelsArmorDuneLeggings();

        @Nullable Resource<Image> modelsArmorEye();

        @Nullable Resource<Image> modelsArmorEyeLeggings();

        @Nullable Resource<Image> modelsArmorRib();

        @Nullable Resource<Image> modelsArmorRibLeggings();

        @Nullable Resource<Image> modelsArmorSentry();

        @Nullable Resource<Image> modelsArmorSentryLeggings();

        @Nullable Resource<Image> modelsArmorSnout();

        @Nullable Resource<Image> modelsArmorSnoutLeggings();

        @Nullable Resource<Image> modelsArmorSpire();

        @Nullable Resource<Image> modelsArmorSpireLeggings();

        @Nullable Resource<Image> modelsArmorTide();

        @Nullable Resource<Image> modelsArmorTideLeggings();

        @Nullable Resource<Image> modelsArmorVex();

        @Nullable Resource<Image> modelsArmorVexLeggings();

        @Nullable Resource<Image> modelsArmorWard();

        @Nullable Resource<Image> modelsArmorWardLeggings();

        @Nullable Resource<Image> modelsArmorWild();

        @Nullable Resource<Image> modelsArmorWildLeggings();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1193Platform.ModelsBlock {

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

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> flowerbed1();

        @Nullable Resource<Model> flowerbed2();

        @Nullable Resource<Model> flowerbed3();

        @Nullable Resource<Model> flowerbed4();

        @Nullable Resource<Model> pinkPetals1();

        @Nullable Resource<Model> pinkPetals2();

        @Nullable Resource<Model> pinkPetals3();

        @Nullable Resource<Model> pinkPetals4();

        @Nullable Resource<Model> pottedCherrySapling();

        @Nullable Resource<Model> pottedTorchflower();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryLogX();

        @Nullable Resource<Model> strippedCherryLogY();

        @Nullable Resource<Model> strippedCherryLogZ();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> suspiciousSand0();

        @Nullable Resource<Model> suspiciousSand1();

        @Nullable Resource<Model> suspiciousSand2();

        @Nullable Resource<Model> suspiciousSand3();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerCropStage0();

        @Nullable Resource<Model> torchflowerCropStage1();

        @Nullable Resource<Model> torchflowerCropStage2();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1193Platform.ModelsItem {

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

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

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> decoratedPot();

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

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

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

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> potteryShardArcher();

        @Nullable Resource<Model> potteryShardArmsUp();

        @Nullable Resource<Model> potteryShardPrize();

        @Nullable Resource<Model> potteryShardSkull();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snifferSpawnEgg();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> suspiciousSand();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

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

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1193Platform.BlockTags {

        @NotNull Feature.Tag smeltsToGlass();

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft1193Platform.ItemTags {

        @NotNull Feature.Tag axes();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag pickaxes();

        @NotNull Feature.Tag shovels();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag swords();

        @NotNull Feature.Tag tools();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1190Platform.EntityTags {

        @NotNull Feature.Tag dismountsUnderwater();

        @NotNull Feature.Tag fallDamageImmune();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags {

        @NotNull Feature.Tag allowsSurfaceSlimeSpawns();

        @NotNull Feature.Tag allowsTropicalFishSpawnsAtAnyHeight();

        @NotNull Feature.Tag hasCloserWaterFog();

        @NotNull Feature.Tag hasStructureAncientCity();

        @NotNull Feature.Tag hasStructureBastionRemnant();

        @NotNull Feature.Tag hasStructureBuriedTreasure();

        @NotNull Feature.Tag hasStructureDesertPyramid();

        @NotNull Feature.Tag hasStructureEndCity();

        @NotNull Feature.Tag hasStructureIgloo();

        @NotNull Feature.Tag hasStructureJungleTemple();

        @NotNull Feature.Tag hasStructureMineshaft();

        @NotNull Feature.Tag hasStructureMineshaftMesa();

        @NotNull Feature.Tag hasStructureNetherFortress();

        @NotNull Feature.Tag hasStructureNetherFossil();

        @NotNull Feature.Tag hasStructureOceanMonument();

        @NotNull Feature.Tag hasStructureOceanRuinCold();

        @NotNull Feature.Tag hasStructureOceanRuinWarm();

        @NotNull Feature.Tag hasStructurePillagerOutpost();

        @NotNull Feature.Tag hasStructureRuinedPortalDesert();

        @NotNull Feature.Tag hasStructureRuinedPortalJungle();

        @NotNull Feature.Tag hasStructureRuinedPortalMountain();

        @NotNull Feature.Tag hasStructureRuinedPortalNether();

        @NotNull Feature.Tag hasStructureRuinedPortalOcean();

        @NotNull Feature.Tag hasStructureRuinedPortalStandard();

        @NotNull Feature.Tag hasStructureRuinedPortalSwamp();

        @NotNull Feature.Tag hasStructureShipwreck();

        @NotNull Feature.Tag hasStructureShipwreckBeached();

        @NotNull Feature.Tag hasStructureStronghold();

        @NotNull Feature.Tag hasStructureSwampHut();

        @NotNull Feature.Tag hasStructureVillageDesert();

        @NotNull Feature.Tag hasStructureVillagePlains();

        @NotNull Feature.Tag hasStructureVillageSavanna();

        @NotNull Feature.Tag hasStructureVillageSnowy();

        @NotNull Feature.Tag hasStructureVillageTaiga();

        @NotNull Feature.Tag hasStructureWoodlandMansion();

        @NotNull Feature.Tag increasedFireBurnout();

        @NotNull Feature.Tag isBadlands();

        @NotNull Feature.Tag isBeach();

        @NotNull Feature.Tag isDeepOcean();

        @NotNull Feature.Tag isEnd();

        @NotNull Feature.Tag isForest();

        @NotNull Feature.Tag isHill();

        @NotNull Feature.Tag isJungle();

        @NotNull Feature.Tag isMountain();

        @NotNull Feature.Tag isNether();

        @NotNull Feature.Tag isOcean();

        @NotNull Feature.Tag isOverworld();

        @NotNull Feature.Tag isRiver();

        @NotNull Feature.Tag isSavanna();

        @NotNull Feature.Tag isTaiga();

        @NotNull Feature.Tag mineshaftBlocking();

        @NotNull Feature.Tag moreFrequentDrownedSpawns();

        @NotNull Feature.Tag playsUnderwaterMusic();

        @NotNull Feature.Tag polarBearsSpawnOnAlternateBlocks();

        @NotNull Feature.Tag producesCoralsFromBonemeal();

        @NotNull Feature.Tag reduceWaterAmbientSpawns();

        @NotNull Feature.Tag requiredOceanMonumentSurrounding();

        @NotNull Feature.Tag snowGolemMelts();

        @NotNull Feature.Tag spawnsColdVariantFrogs();

        @NotNull Feature.Tag spawnsGoldRabbits();

        @NotNull Feature.Tag spawnsSnowFoxes();

        @NotNull Feature.Tag spawnsWarmVariantFrogs();

        @NotNull Feature.Tag spawnsWhiteRabbits();

        @NotNull Feature.Tag strongholdBiasedTo();

        @NotNull Feature.Tag waterOnMapOutlines();

        @NotNull Feature.Tag withoutPatrolSpawns();

        @NotNull Feature.Tag withoutWanderingTraderSpawns();

        @NotNull Feature.Tag withoutZombieSieges();

    }

}
