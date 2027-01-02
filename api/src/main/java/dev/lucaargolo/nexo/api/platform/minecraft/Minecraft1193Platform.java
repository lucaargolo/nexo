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
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1193Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1190Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1190Platform.Biomes biomes();

    @NotNull Minecraft1190Platform.Decorations decorations();

    @NotNull Minecraft1190Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft1190Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Languages languages();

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

        @NotNull Minecraft1190Platform.SoundsItem item();

        @NotNull Minecraft1190Platform.SoundsMusic music();

        @NotNull Minecraft1190Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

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

        @NotNull Minecraft1170Platform.ImagesMisc misc();

        @NotNull Minecraft1190Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1170Platform.ImagesModels models();

        @NotNull Minecraft1190Platform.ImagesPainting painting();

        @NotNull Minecraft1190Platform.ImagesParticle particle();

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

        @NotNull Minecraft1190Platform.EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft1190Platform.BiomeTags biome();

        @NotNull Minecraft1190Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1190Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> acaciaHangingSign();

        @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign();

        @NotNull Feature.Identity<BlockBase> bambooBlock();

        @NotNull Feature.Identity<BlockBase> bambooButton();

        @NotNull Feature.Identity<BlockBase> bambooDoor();

        @NotNull Feature.Identity<BlockBase> bambooFence();

        @NotNull Feature.Identity<BlockBase> bambooFenceGate();

        @NotNull Feature.Identity<BlockBase> bambooHangingSign();

        @NotNull Feature.Identity<BlockBase> bambooMosaic();

        @NotNull Feature.Identity<BlockBase> bambooMosaicSlab();

        @NotNull Feature.Identity<BlockBase> bambooMosaicStairs();

        @NotNull Feature.Identity<BlockBase> bambooPlanks();

        @NotNull Feature.Identity<BlockBase> bambooPressurePlate();

        @NotNull Feature.Identity<BlockBase> bambooSign();

        @NotNull Feature.Identity<BlockBase> bambooSlab();

        @NotNull Feature.Identity<BlockBase> bambooStairs();

        @NotNull Feature.Identity<BlockBase> bambooTrapdoor();

        @NotNull Feature.Identity<BlockBase> bambooWallHangingSign();

        @NotNull Feature.Identity<BlockBase> bambooWallSign();

        @NotNull Feature.Identity<BlockBase> birchHangingSign();

        @NotNull Feature.Identity<BlockBase> birchWallHangingSign();

        @NotNull Feature.Identity<BlockBase> chiseledBookshelf();

        @NotNull Feature.Identity<BlockBase> crimsonHangingSign();

        @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign();

        @NotNull Feature.Identity<BlockBase> darkOakHangingSign();

        @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> jungleHangingSign();

        @NotNull Feature.Identity<BlockBase> jungleWallHangingSign();

        @NotNull Feature.Identity<BlockBase> mangroveHangingSign();

        @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign();

        @NotNull Feature.Identity<BlockBase> oakHangingSign();

        @NotNull Feature.Identity<BlockBase> oakWallHangingSign();

        @NotNull Feature.Identity<BlockBase> piglinHead();

        @NotNull Feature.Identity<BlockBase> piglinWallHead();

        @NotNull Feature.Identity<BlockBase> spruceHangingSign();

        @NotNull Feature.Identity<BlockBase> spruceWallHangingSign();

        @NotNull Feature.Identity<BlockBase> strippedBambooBlock();

        @NotNull Feature.Identity<BlockBase> warpedHangingSign();

        @NotNull Feature.Identity<BlockBase> warpedWallHangingSign();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1190Platform.Items {

        @NotNull Feature.Identity<ItemBase> acaciaHangingSign();

        @NotNull Feature.Identity<ItemBase> bambooBlock();

        @NotNull Feature.Identity<ItemBase> bambooButton();

        @NotNull Feature.Identity<ItemBase> bambooChestRaft();

        @NotNull Feature.Identity<ItemBase> bambooDoor();

        @NotNull Feature.Identity<ItemBase> bambooFence();

        @NotNull Feature.Identity<ItemBase> bambooFenceGate();

        @NotNull Feature.Identity<ItemBase> bambooHangingSign();

        @NotNull Feature.Identity<ItemBase> bambooMosaic();

        @NotNull Feature.Identity<ItemBase> bambooMosaicSlab();

        @NotNull Feature.Identity<ItemBase> bambooMosaicStairs();

        @NotNull Feature.Identity<ItemBase> bambooPlanks();

        @NotNull Feature.Identity<ItemBase> bambooPressurePlate();

        @NotNull Feature.Identity<ItemBase> bambooRaft();

        @NotNull Feature.Identity<ItemBase> bambooSign();

        @NotNull Feature.Identity<ItemBase> bambooSlab();

        @NotNull Feature.Identity<ItemBase> bambooStairs();

        @NotNull Feature.Identity<ItemBase> bambooTrapdoor();

        @NotNull Feature.Identity<ItemBase> birchHangingSign();

        @NotNull Feature.Identity<ItemBase> camelSpawnEgg();

        @NotNull Feature.Identity<ItemBase> chiseledBookshelf();

        @NotNull Feature.Identity<ItemBase> crimsonHangingSign();

        @NotNull Feature.Identity<ItemBase> darkOakHangingSign();

        @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> jungleHangingSign();

        @NotNull Feature.Identity<ItemBase> mangroveHangingSign();

        @NotNull Feature.Identity<ItemBase> oakHangingSign();

        @NotNull Feature.Identity<ItemBase> piglinHead();

        @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg();

        @NotNull Feature.Identity<ItemBase> spruceHangingSign();

        @NotNull Feature.Identity<ItemBase> strippedBambooBlock();

        @NotNull Feature.Identity<ItemBase> warpedHangingSign();

        @NotNull Feature.Identity<ItemBase> witherSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface ItemCategories extends Minecraft1120Platform.ItemCategories {

        @NotNull Feature.Identity<ItemCategoryBase> coloredBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> functionalBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> opBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> spawnEggs();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1190Platform.Entities {

        @NotNull Feature.Identity<EntityBase> camel();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft1190Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> bambooWoodBreak();

        @NotNull Feature.Identity<SoundBase> bambooWoodFall();

        @NotNull Feature.Identity<SoundBase> bambooWoodHit();

        @NotNull Feature.Identity<SoundBase> bambooWoodPlace();

        @NotNull Feature.Identity<SoundBase> bambooWoodStep();

        @NotNull Feature.Identity<SoundBase> bambooWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> bambooWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> bambooWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> bambooWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> bambooWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> bambooWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> bambooWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> bambooWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> bambooWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> bambooWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> bambooWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfBreak();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfFall();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfHit();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsert();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsertEnchanted();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickup();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickupEnchanted();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPlace();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfStep();

        @NotNull Feature.Identity<SoundBase> hangingSignBreak();

        @NotNull Feature.Identity<SoundBase> hangingSignFall();

        @NotNull Feature.Identity<SoundBase> hangingSignHit();

        @NotNull Feature.Identity<SoundBase> hangingSignPlace();

        @NotNull Feature.Identity<SoundBase> hangingSignStep();

        @NotNull Feature.Identity<SoundBase> netherWoodBreak();

        @NotNull Feature.Identity<SoundBase> netherWoodFall();

        @NotNull Feature.Identity<SoundBase> netherWoodHit();

        @NotNull Feature.Identity<SoundBase> netherWoodPlace();

        @NotNull Feature.Identity<SoundBase> netherWoodStep();

        @NotNull Feature.Identity<SoundBase> netherWoodButtonClickOff();

        @NotNull Feature.Identity<SoundBase> netherWoodButtonClickOn();

        @NotNull Feature.Identity<SoundBase> netherWoodDoorClose();

        @NotNull Feature.Identity<SoundBase> netherWoodDoorOpen();

        @NotNull Feature.Identity<SoundBase> netherWoodFenceGateClose();

        @NotNull Feature.Identity<SoundBase> netherWoodFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> netherWoodHangingSignBreak();

        @NotNull Feature.Identity<SoundBase> netherWoodHangingSignFall();

        @NotNull Feature.Identity<SoundBase> netherWoodHangingSignHit();

        @NotNull Feature.Identity<SoundBase> netherWoodHangingSignPlace();

        @NotNull Feature.Identity<SoundBase> netherWoodHangingSignStep();

        @NotNull Feature.Identity<SoundBase> netherWoodPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> netherWoodPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> netherWoodTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> netherWoodTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateCreeper();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> noteBlockImitatePiglin();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateZombie();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1190Platform.SoundsEntity {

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

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1190Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> acaciaHangingSign();

        @NotNull Feature.Identity<LootBase> bambooBlock();

        @NotNull Feature.Identity<LootBase> bambooButton();

        @NotNull Feature.Identity<LootBase> bambooDoor();

        @NotNull Feature.Identity<LootBase> bambooFence();

        @NotNull Feature.Identity<LootBase> bambooFenceGate();

        @NotNull Feature.Identity<LootBase> bambooHangingSign();

        @NotNull Feature.Identity<LootBase> bambooMosaic();

        @NotNull Feature.Identity<LootBase> bambooMosaicSlab();

        @NotNull Feature.Identity<LootBase> bambooMosaicStairs();

        @NotNull Feature.Identity<LootBase> bambooPlanks();

        @NotNull Feature.Identity<LootBase> bambooPressurePlate();

        @NotNull Feature.Identity<LootBase> bambooSign();

        @NotNull Feature.Identity<LootBase> bambooSlab();

        @NotNull Feature.Identity<LootBase> bambooStairs();

        @NotNull Feature.Identity<LootBase> bambooTrapdoor();

        @NotNull Feature.Identity<LootBase> birchHangingSign();

        @NotNull Feature.Identity<LootBase> chiseledBookshelf();

        @NotNull Feature.Identity<LootBase> crimsonHangingSign();

        @NotNull Feature.Identity<LootBase> darkOakHangingSign();

        @NotNull Feature.Identity<LootBase> jungleHangingSign();

        @NotNull Feature.Identity<LootBase> mangroveHangingSign();

        @NotNull Feature.Identity<LootBase> oakHangingSign();

        @NotNull Feature.Identity<LootBase> piglinHead();

        @NotNull Feature.Identity<LootBase> spruceHangingSign();

        @NotNull Feature.Identity<LootBase> strippedBambooBlock();

        @NotNull Feature.Identity<LootBase> warpedHangingSign();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1190Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> camel();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1190Platform.Commands {

        @NotNull Feature.Identity<CommandBase> fillbiome();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1190Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged();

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

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1190Platform.ImagesBlock {

        @Nullable Resource<Image> bambooBlock();

        @Nullable Resource<Image> bambooBlockTop();

        @Nullable Resource<Image> bambooDoorBottom();

        @Nullable Resource<Image> bambooDoorTop();

        @Nullable Resource<Image> bambooFence();

        @Nullable Resource<Image> bambooFenceGate();

        @Nullable Resource<Image> bambooFenceGateParticle();

        @Nullable Resource<Image> bambooFenceParticle();

        @Nullable Resource<Image> bambooMosaic();

        @Nullable Resource<Image> bambooPlanks();

        @Nullable Resource<Image> bambooTrapdoor();

        @Nullable Resource<Image> chiseledBookshelfEmpty();

        @Nullable Resource<Image> chiseledBookshelfOccupied();

        @Nullable Resource<Image> chiseledBookshelfSide();

        @Nullable Resource<Image> chiseledBookshelfTop();

        @Nullable Resource<Image> strippedBambooBlock();

        @Nullable Resource<Image> strippedBambooBlockTop();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> allayAllay();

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

        @Nullable Resource<Image> bannerFlower();

        @Nullable Resource<Image> bannerGlobe();

        @Nullable Resource<Image> bannerGradient();

        @Nullable Resource<Image> bannerGradientUp();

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

        @Nullable Resource<Image> boatDarkOak();

        @Nullable Resource<Image> boatJungle();

        @Nullable Resource<Image> boatMangrove();

        @Nullable Resource<Image> boatOak();

        @Nullable Resource<Image> boatSpruce();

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

        @Nullable Resource<Image> chestBoatDarkOak();

        @Nullable Resource<Image> chestBoatJungle();

        @Nullable Resource<Image> chestBoatMangrove();

        @Nullable Resource<Image> chestBoatOak();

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

        @Nullable Resource<Image> signsCrimson();

        @Nullable Resource<Image> signsDarkOak();

        @Nullable Resource<Image> signsHangingAcacia();

        @Nullable Resource<Image> signsHangingBamboo();

        @Nullable Resource<Image> signsHangingBirch();

        @Nullable Resource<Image> signsHangingCrimson();

        @Nullable Resource<Image> signsHangingDarkOak();

        @Nullable Resource<Image> signsHangingJungle();

        @Nullable Resource<Image> signsHangingMangrove();

        @Nullable Resource<Image> signsHangingOak();

        @Nullable Resource<Image> signsHangingSpruce();

        @Nullable Resource<Image> signsHangingWarped();

        @Nullable Resource<Image> signsJungle();

        @Nullable Resource<Image> signsMangrove();

        @Nullable Resource<Image> signsOak();

        @Nullable Resource<Image> signsSpruce();

        @Nullable Resource<Image> signsWarped();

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

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfTame();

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
    interface ImagesGui extends Minecraft1191Platform.ImagesGui {

        @Nullable Resource<Image> checkmark();

        @Nullable Resource<Image> hangingSignsAcacia();

        @Nullable Resource<Image> hangingSignsBamboo();

        @Nullable Resource<Image> hangingSignsBirch();

        @Nullable Resource<Image> hangingSignsCrimson();

        @Nullable Resource<Image> hangingSignsDarkOak();

        @Nullable Resource<Image> hangingSignsJungle();

        @Nullable Resource<Image> hangingSignsMangrove();

        @Nullable Resource<Image> hangingSignsOak();

        @Nullable Resource<Image> hangingSignsSpruce();

        @Nullable Resource<Image> hangingSignsWarped();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1190Platform.ImagesItem {

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> bambooChestRaft();

        @Nullable Resource<Image> bambooDoor();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooRaft();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> birchHangingSign();

        @Nullable Resource<Image> crimsonHangingSign();

        @Nullable Resource<Image> darkOakHangingSign();

        @Nullable Resource<Image> jungleHangingSign();

        @Nullable Resource<Image> mangroveHangingSign();

        @Nullable Resource<Image> oakHangingSign();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> warpedHangingSign();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1190Platform.ModelsBlock {

        @Nullable Resource<Model> acaciaHangingSign();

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

        @Nullable Resource<Model> bambooMosaic();

        @Nullable Resource<Model> bambooMosaicSlab();

        @Nullable Resource<Model> bambooMosaicSlabTop();

        @Nullable Resource<Model> bambooMosaicStairs();

        @Nullable Resource<Model> bambooMosaicStairsInner();

        @Nullable Resource<Model> bambooMosaicStairsOuter();

        @Nullable Resource<Model> bambooPlanks();

        @Nullable Resource<Model> bambooPressurePlate();

        @Nullable Resource<Model> bambooPressurePlateDown();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooSlabTop();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooStairsInner();

        @Nullable Resource<Model> bambooStairsOuter();

        @Nullable Resource<Model> bambooTrapdoorBottom();

        @Nullable Resource<Model> bambooTrapdoorOpen();

        @Nullable Resource<Model> bambooTrapdoorTop();

        @Nullable Resource<Model> birchHangingSign();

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

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> cubeColumnUvLockedX();

        @Nullable Resource<Model> cubeColumnUvLockedY();

        @Nullable Resource<Model> cubeColumnUvLockedZ();

        @Nullable Resource<Model> customFenceInventory();

        @Nullable Resource<Model> customFencePost();

        @Nullable Resource<Model> customFenceSideEast();

        @Nullable Resource<Model> customFenceSideNorth();

        @Nullable Resource<Model> customFenceSideSouth();

        @Nullable Resource<Model> customFenceSideWest();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> strippedBambooBlockX();

        @Nullable Resource<Model> strippedBambooBlockY();

        @Nullable Resource<Model> strippedBambooBlockZ();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> templateCustomFenceGate();

        @Nullable Resource<Model> templateCustomFenceGateOpen();

        @Nullable Resource<Model> templateCustomFenceGateWall();

        @Nullable Resource<Model> templateCustomFenceGateWallOpen();

        @Nullable Resource<Model> warpedHangingSign();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1190Platform.ModelsItem {

        @Nullable Resource<Model> acaciaHangingSign();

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

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> camelSpawnEgg();

        @Nullable Resource<Model> chiseledBookshelf();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> piglinHead();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> witherSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft1180Platform.Languages {

        @Nullable Resource<Language> beLatn();

        @Nullable Resource<Language> cbkZam();

        @Nullable Resource<Language> cvCu();

        @Nullable Resource<Language> frCh();

        @Nullable Resource<Language> goFr();

        @Nullable Resource<Language> gotDe();

        @Nullable Resource<Language> halUa();

        @Nullable Resource<Language> hnNo();

        @Nullable Resource<Language> jvId();

        @Nullable Resource<Language> kyKg();

        @Nullable Resource<Language> loLa();

        @Nullable Resource<Language> nah();

        @Nullable Resource<Language> pls();

        @Nullable Resource<Language> qcbEs();

        @Nullable Resource<Language> qid();

        @Nullable Resource<Language> sahSah();

        @Nullable Resource<Language> srCs();

        @Nullable Resource<Language> tzoMx();

        @Nullable Resource<Language> uzUz();

        @Nullable Resource<Language> vpVl();

        @Nullable Resource<Language> vro();

    }

    @ApiStatus.NonExtendable
    interface BlockTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag allSigns();

        @NotNull Feature.Tag ancientCityReplaceable();

        @NotNull Feature.Tag animalsSpawnableOn();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag axolotlsSpawnableOn();

        @NotNull Feature.Tag azaleaGrowsOn();

        @NotNull Feature.Tag azaleaRootReplaceable();

        @NotNull Feature.Tag bambooPlantableOn();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag beaconBaseBlocks();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag bigDripleafPlaceable();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag climbable();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag completesFindTreeTutorial();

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

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag emeraldOres();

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

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mangroveLogsCanGrowThrough();

        @NotNull Feature.Tag mangroveRootsCanGrowThrough();

        @NotNull Feature.Tag mineableAxe();

        @NotNull Feature.Tag mineableHoe();

        @NotNull Feature.Tag mineablePickaxe();

        @NotNull Feature.Tag mineableShovel();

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

        @NotNull Feature.Tag replaceablePlants();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallDripleafPlaceable();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag snapsGoatHorn();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag snowLayerCanSurviveOn();

        @NotNull Feature.Tag snowLayerCannotSurviveOn();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag soulSpeedBlocks();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneOreReplaceables();

        @NotNull Feature.Tag stonePressurePlates();

        @NotNull Feature.Tag striderWarmBlocks();

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag unstableBottomCenter();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag wallCorals();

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

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag axolotlTemptItems();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag creeperDropMusicDiscs();

        @NotNull Feature.Tag creeperIgniters();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag musicDiscs();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag piglinFood();

        @NotNull Feature.Tag piglinLoved();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneCraftingMaterials();

        @NotNull Feature.Tag stoneToolMaterials();

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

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

}
