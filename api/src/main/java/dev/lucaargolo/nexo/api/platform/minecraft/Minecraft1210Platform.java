package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1210Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1205Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1205Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1205Platform.Particles particles();

    @NotNull Minecraft1205Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1205Platform.Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft1205Platform.Properties properties();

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

        @NotNull Minecraft1205Platform.SoundsEntity entity();

        @NotNull Minecraft1205Platform.SoundsEvent event();

        @NotNull Minecraft1205Platform.SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1205Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1205Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull Minecraft1205Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1205Platform.ImagesMisc misc();

        @NotNull ImagesMobEffect mobEffect();

        @NotNull Minecraft1170Platform.ImagesModels models();

        @NotNull ImagesPainting painting();

        @NotNull Minecraft1205Platform.ImagesParticle particle();

        @NotNull Minecraft1205Platform.ImagesTrims trims();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft1205Platform.ModelsBlock block();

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

        @NotNull StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1205Platform.Items {

        @NotNull Feature.Identity<ItemBase> musicDiscCreator();

        @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox();

        @NotNull Feature.Identity<ItemBase> musicDiscPrecipice();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock {

        @NotNull Feature.Identity<SoundBase> amethystBlockBreak();

        @NotNull Feature.Identity<SoundBase> amethystBlockChime();

        @NotNull Feature.Identity<SoundBase> amethystBlockFall();

        @NotNull Feature.Identity<SoundBase> amethystBlockHit();

        @NotNull Feature.Identity<SoundBase> amethystBlockPlace();

        @NotNull Feature.Identity<SoundBase> amethystBlockResonate();

        @NotNull Feature.Identity<SoundBase> amethystBlockStep();

        @NotNull Feature.Identity<SoundBase> amethystClusterBreak();

        @NotNull Feature.Identity<SoundBase> amethystClusterFall();

        @NotNull Feature.Identity<SoundBase> amethystClusterHit();

        @NotNull Feature.Identity<SoundBase> amethystClusterPlace();

        @NotNull Feature.Identity<SoundBase> amethystClusterStep();

        @NotNull Feature.Identity<SoundBase> ancientDebrisBreak();

        @NotNull Feature.Identity<SoundBase> ancientDebrisFall();

        @NotNull Feature.Identity<SoundBase> ancientDebrisHit();

        @NotNull Feature.Identity<SoundBase> ancientDebrisPlace();

        @NotNull Feature.Identity<SoundBase> ancientDebrisStep();

        @NotNull Feature.Identity<SoundBase> anvilBreak();

        @NotNull Feature.Identity<SoundBase> anvilDestroy();

        @NotNull Feature.Identity<SoundBase> anvilFall();

        @NotNull Feature.Identity<SoundBase> anvilHit();

        @NotNull Feature.Identity<SoundBase> anvilLand();

        @NotNull Feature.Identity<SoundBase> anvilPlace();

        @NotNull Feature.Identity<SoundBase> anvilStep();

        @NotNull Feature.Identity<SoundBase> anvilUse();

        @NotNull Feature.Identity<SoundBase> azaleaBreak();

        @NotNull Feature.Identity<SoundBase> azaleaFall();

        @NotNull Feature.Identity<SoundBase> azaleaHit();

        @NotNull Feature.Identity<SoundBase> azaleaPlace();

        @NotNull Feature.Identity<SoundBase> azaleaStep();

        @NotNull Feature.Identity<SoundBase> azaleaLeavesBreak();

        @NotNull Feature.Identity<SoundBase> azaleaLeavesFall();

        @NotNull Feature.Identity<SoundBase> azaleaLeavesHit();

        @NotNull Feature.Identity<SoundBase> azaleaLeavesPlace();

        @NotNull Feature.Identity<SoundBase> azaleaLeavesStep();

        @NotNull Feature.Identity<SoundBase> bambooBreak();

        @NotNull Feature.Identity<SoundBase> bambooFall();

        @NotNull Feature.Identity<SoundBase> bambooHit();

        @NotNull Feature.Identity<SoundBase> bambooPlace();

        @NotNull Feature.Identity<SoundBase> bambooStep();

        @NotNull Feature.Identity<SoundBase> bambooSaplingBreak();

        @NotNull Feature.Identity<SoundBase> bambooSaplingHit();

        @NotNull Feature.Identity<SoundBase> bambooSaplingPlace();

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

        @NotNull Feature.Identity<SoundBase> barrelClose();

        @NotNull Feature.Identity<SoundBase> barrelOpen();

        @NotNull Feature.Identity<SoundBase> basaltBreak();

        @NotNull Feature.Identity<SoundBase> basaltFall();

        @NotNull Feature.Identity<SoundBase> basaltHit();

        @NotNull Feature.Identity<SoundBase> basaltPlace();

        @NotNull Feature.Identity<SoundBase> basaltStep();

        @NotNull Feature.Identity<SoundBase> beaconActivate();

        @NotNull Feature.Identity<SoundBase> beaconAmbient();

        @NotNull Feature.Identity<SoundBase> beaconDeactivate();

        @NotNull Feature.Identity<SoundBase> beaconPowerSelect();

        @NotNull Feature.Identity<SoundBase> beehiveDrip();

        @NotNull Feature.Identity<SoundBase> beehiveEnter();

        @NotNull Feature.Identity<SoundBase> beehiveExit();

        @NotNull Feature.Identity<SoundBase> beehiveShear();

        @NotNull Feature.Identity<SoundBase> beehiveWork();

        @NotNull Feature.Identity<SoundBase> bellResonate();

        @NotNull Feature.Identity<SoundBase> bellUse();

        @NotNull Feature.Identity<SoundBase> bigDripleafBreak();

        @NotNull Feature.Identity<SoundBase> bigDripleafFall();

        @NotNull Feature.Identity<SoundBase> bigDripleafHit();

        @NotNull Feature.Identity<SoundBase> bigDripleafPlace();

        @NotNull Feature.Identity<SoundBase> bigDripleafStep();

        @NotNull Feature.Identity<SoundBase> bigDripleafTiltDown();

        @NotNull Feature.Identity<SoundBase> bigDripleafTiltUp();

        @NotNull Feature.Identity<SoundBase> blastfurnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> boneBlockBreak();

        @NotNull Feature.Identity<SoundBase> boneBlockFall();

        @NotNull Feature.Identity<SoundBase> boneBlockHit();

        @NotNull Feature.Identity<SoundBase> boneBlockPlace();

        @NotNull Feature.Identity<SoundBase> boneBlockStep();

        @NotNull Feature.Identity<SoundBase> brewingStandBrew();

        @NotNull Feature.Identity<SoundBase> bubbleColumnBubblePop();

        @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsAmbient();

        @NotNull Feature.Identity<SoundBase> bubbleColumnUpwardsInside();

        @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolAmbient();

        @NotNull Feature.Identity<SoundBase> bubbleColumnWhirlpoolInside();

        @NotNull Feature.Identity<SoundBase> cakeAddCandle();

        @NotNull Feature.Identity<SoundBase> calciteBreak();

        @NotNull Feature.Identity<SoundBase> calciteFall();

        @NotNull Feature.Identity<SoundBase> calciteHit();

        @NotNull Feature.Identity<SoundBase> calcitePlace();

        @NotNull Feature.Identity<SoundBase> calciteStep();

        @NotNull Feature.Identity<SoundBase> campfireCrackle();

        @NotNull Feature.Identity<SoundBase> candleAmbient();

        @NotNull Feature.Identity<SoundBase> candleBreak();

        @NotNull Feature.Identity<SoundBase> candleExtinguish();

        @NotNull Feature.Identity<SoundBase> candleFall();

        @NotNull Feature.Identity<SoundBase> candleHit();

        @NotNull Feature.Identity<SoundBase> candlePlace();

        @NotNull Feature.Identity<SoundBase> candleStep();

        @NotNull Feature.Identity<SoundBase> caveVinesBreak();

        @NotNull Feature.Identity<SoundBase> caveVinesFall();

        @NotNull Feature.Identity<SoundBase> caveVinesHit();

        @NotNull Feature.Identity<SoundBase> caveVinesPickBerries();

        @NotNull Feature.Identity<SoundBase> caveVinesPlace();

        @NotNull Feature.Identity<SoundBase> caveVinesStep();

        @NotNull Feature.Identity<SoundBase> chainBreak();

        @NotNull Feature.Identity<SoundBase> chainFall();

        @NotNull Feature.Identity<SoundBase> chainHit();

        @NotNull Feature.Identity<SoundBase> chainPlace();

        @NotNull Feature.Identity<SoundBase> chainStep();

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

        @NotNull Feature.Identity<SoundBase> chestClose();

        @NotNull Feature.Identity<SoundBase> chestLocked();

        @NotNull Feature.Identity<SoundBase> chestOpen();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfBreak();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfFall();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfHit();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsert();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfInsertEnchanted();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickup();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPickupEnchanted();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfPlace();

        @NotNull Feature.Identity<SoundBase> chiseledBookshelfStep();

        @NotNull Feature.Identity<SoundBase> chorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> chorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> cobwebBreak();

        @NotNull Feature.Identity<SoundBase> cobwebFall();

        @NotNull Feature.Identity<SoundBase> cobwebHit();

        @NotNull Feature.Identity<SoundBase> cobwebPlace();

        @NotNull Feature.Identity<SoundBase> cobwebStep();

        @NotNull Feature.Identity<SoundBase> comparatorClick();

        @NotNull Feature.Identity<SoundBase> composterEmpty();

        @NotNull Feature.Identity<SoundBase> composterFill();

        @NotNull Feature.Identity<SoundBase> composterFillSuccess();

        @NotNull Feature.Identity<SoundBase> composterReady();

        @NotNull Feature.Identity<SoundBase> conduitActivate();

        @NotNull Feature.Identity<SoundBase> conduitAmbient();

        @NotNull Feature.Identity<SoundBase> conduitAmbientShort();

        @NotNull Feature.Identity<SoundBase> conduitAttackTarget();

        @NotNull Feature.Identity<SoundBase> conduitDeactivate();

        @NotNull Feature.Identity<SoundBase> copperBreak();

        @NotNull Feature.Identity<SoundBase> copperFall();

        @NotNull Feature.Identity<SoundBase> copperHit();

        @NotNull Feature.Identity<SoundBase> copperPlace();

        @NotNull Feature.Identity<SoundBase> copperStep();

        @NotNull Feature.Identity<SoundBase> copperBulbBreak();

        @NotNull Feature.Identity<SoundBase> copperBulbFall();

        @NotNull Feature.Identity<SoundBase> copperBulbHit();

        @NotNull Feature.Identity<SoundBase> copperBulbPlace();

        @NotNull Feature.Identity<SoundBase> copperBulbStep();

        @NotNull Feature.Identity<SoundBase> copperBulbTurnOff();

        @NotNull Feature.Identity<SoundBase> copperBulbTurnOn();

        @NotNull Feature.Identity<SoundBase> copperDoorClose();

        @NotNull Feature.Identity<SoundBase> copperDoorOpen();

        @NotNull Feature.Identity<SoundBase> copperGrateBreak();

        @NotNull Feature.Identity<SoundBase> copperGrateFall();

        @NotNull Feature.Identity<SoundBase> copperGrateHit();

        @NotNull Feature.Identity<SoundBase> copperGratePlace();

        @NotNull Feature.Identity<SoundBase> copperGrateStep();

        @NotNull Feature.Identity<SoundBase> copperTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> copperTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> coralBlockBreak();

        @NotNull Feature.Identity<SoundBase> coralBlockFall();

        @NotNull Feature.Identity<SoundBase> coralBlockHit();

        @NotNull Feature.Identity<SoundBase> coralBlockPlace();

        @NotNull Feature.Identity<SoundBase> coralBlockStep();

        @NotNull Feature.Identity<SoundBase> crafterCraft();

        @NotNull Feature.Identity<SoundBase> crafterFail();

        @NotNull Feature.Identity<SoundBase> cropBreak();

        @NotNull Feature.Identity<SoundBase> decoratedPotBreak();

        @NotNull Feature.Identity<SoundBase> decoratedPotFall();

        @NotNull Feature.Identity<SoundBase> decoratedPotHit();

        @NotNull Feature.Identity<SoundBase> decoratedPotInsert();

        @NotNull Feature.Identity<SoundBase> decoratedPotInsertFail();

        @NotNull Feature.Identity<SoundBase> decoratedPotPlace();

        @NotNull Feature.Identity<SoundBase> decoratedPotShatter();

        @NotNull Feature.Identity<SoundBase> decoratedPotStep();

        @NotNull Feature.Identity<SoundBase> deepslateBreak();

        @NotNull Feature.Identity<SoundBase> deepslateFall();

        @NotNull Feature.Identity<SoundBase> deepslateHit();

        @NotNull Feature.Identity<SoundBase> deepslatePlace();

        @NotNull Feature.Identity<SoundBase> deepslateStep();

        @NotNull Feature.Identity<SoundBase> deepslateBricksBreak();

        @NotNull Feature.Identity<SoundBase> deepslateBricksFall();

        @NotNull Feature.Identity<SoundBase> deepslateBricksHit();

        @NotNull Feature.Identity<SoundBase> deepslateBricksPlace();

        @NotNull Feature.Identity<SoundBase> deepslateBricksStep();

        @NotNull Feature.Identity<SoundBase> deepslateTilesBreak();

        @NotNull Feature.Identity<SoundBase> deepslateTilesFall();

        @NotNull Feature.Identity<SoundBase> deepslateTilesHit();

        @NotNull Feature.Identity<SoundBase> deepslateTilesPlace();

        @NotNull Feature.Identity<SoundBase> deepslateTilesStep();

        @NotNull Feature.Identity<SoundBase> dispenserDispense();

        @NotNull Feature.Identity<SoundBase> dispenserFail();

        @NotNull Feature.Identity<SoundBase> dispenserLaunch();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockFall();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockHit();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockStep();

        @NotNull Feature.Identity<SoundBase> enchantmentTableUse();

        @NotNull Feature.Identity<SoundBase> endGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> endPortalSpawn();

        @NotNull Feature.Identity<SoundBase> endPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> enderChestClose();

        @NotNull Feature.Identity<SoundBase> enderChestOpen();

        @NotNull Feature.Identity<SoundBase> fenceGateClose();

        @NotNull Feature.Identity<SoundBase> fenceGateOpen();

        @NotNull Feature.Identity<SoundBase> fireAmbient();

        @NotNull Feature.Identity<SoundBase> fireExtinguish();

        @NotNull Feature.Identity<SoundBase> floweringAzaleaBreak();

        @NotNull Feature.Identity<SoundBase> floweringAzaleaFall();

        @NotNull Feature.Identity<SoundBase> floweringAzaleaHit();

        @NotNull Feature.Identity<SoundBase> floweringAzaleaPlace();

        @NotNull Feature.Identity<SoundBase> floweringAzaleaStep();

        @NotNull Feature.Identity<SoundBase> froglightBreak();

        @NotNull Feature.Identity<SoundBase> froglightFall();

        @NotNull Feature.Identity<SoundBase> froglightHit();

        @NotNull Feature.Identity<SoundBase> froglightPlace();

        @NotNull Feature.Identity<SoundBase> froglightStep();

        @NotNull Feature.Identity<SoundBase> frogspawnBreak();

        @NotNull Feature.Identity<SoundBase> frogspawnFall();

        @NotNull Feature.Identity<SoundBase> frogspawnHatch();

        @NotNull Feature.Identity<SoundBase> frogspawnHit();

        @NotNull Feature.Identity<SoundBase> frogspawnPlace();

        @NotNull Feature.Identity<SoundBase> frogspawnStep();

        @NotNull Feature.Identity<SoundBase> fungusBreak();

        @NotNull Feature.Identity<SoundBase> fungusFall();

        @NotNull Feature.Identity<SoundBase> fungusHit();

        @NotNull Feature.Identity<SoundBase> fungusPlace();

        @NotNull Feature.Identity<SoundBase> fungusStep();

        @NotNull Feature.Identity<SoundBase> furnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> gildedBlackstoneBreak();

        @NotNull Feature.Identity<SoundBase> gildedBlackstoneFall();

        @NotNull Feature.Identity<SoundBase> gildedBlackstoneHit();

        @NotNull Feature.Identity<SoundBase> gildedBlackstonePlace();

        @NotNull Feature.Identity<SoundBase> gildedBlackstoneStep();

        @NotNull Feature.Identity<SoundBase> glassBreak();

        @NotNull Feature.Identity<SoundBase> glassFall();

        @NotNull Feature.Identity<SoundBase> glassHit();

        @NotNull Feature.Identity<SoundBase> glassPlace();

        @NotNull Feature.Identity<SoundBase> glassStep();

        @NotNull Feature.Identity<SoundBase> grassBreak();

        @NotNull Feature.Identity<SoundBase> grassFall();

        @NotNull Feature.Identity<SoundBase> grassHit();

        @NotNull Feature.Identity<SoundBase> grassPlace();

        @NotNull Feature.Identity<SoundBase> grassStep();

        @NotNull Feature.Identity<SoundBase> gravelBreak();

        @NotNull Feature.Identity<SoundBase> gravelFall();

        @NotNull Feature.Identity<SoundBase> gravelHit();

        @NotNull Feature.Identity<SoundBase> gravelPlace();

        @NotNull Feature.Identity<SoundBase> gravelStep();

        @NotNull Feature.Identity<SoundBase> grindstoneUse();

        @NotNull Feature.Identity<SoundBase> growingPlantCrop();

        @NotNull Feature.Identity<SoundBase> hangingRootsBreak();

        @NotNull Feature.Identity<SoundBase> hangingRootsFall();

        @NotNull Feature.Identity<SoundBase> hangingRootsHit();

        @NotNull Feature.Identity<SoundBase> hangingRootsPlace();

        @NotNull Feature.Identity<SoundBase> hangingRootsStep();

        @NotNull Feature.Identity<SoundBase> hangingSignBreak();

        @NotNull Feature.Identity<SoundBase> hangingSignFall();

        @NotNull Feature.Identity<SoundBase> hangingSignHit();

        @NotNull Feature.Identity<SoundBase> hangingSignPlace();

        @NotNull Feature.Identity<SoundBase> hangingSignStep();

        @NotNull Feature.Identity<SoundBase> hangingSignWaxedInteractFail();

        @NotNull Feature.Identity<SoundBase> heavyCoreBreak();

        @NotNull Feature.Identity<SoundBase> heavyCoreFall();

        @NotNull Feature.Identity<SoundBase> heavyCoreHit();

        @NotNull Feature.Identity<SoundBase> heavyCorePlace();

        @NotNull Feature.Identity<SoundBase> heavyCoreStep();

        @NotNull Feature.Identity<SoundBase> honeyBlockBreak();

        @NotNull Feature.Identity<SoundBase> honeyBlockFall();

        @NotNull Feature.Identity<SoundBase> honeyBlockHit();

        @NotNull Feature.Identity<SoundBase> honeyBlockPlace();

        @NotNull Feature.Identity<SoundBase> honeyBlockSlide();

        @NotNull Feature.Identity<SoundBase> honeyBlockStep();

        @NotNull Feature.Identity<SoundBase> ironDoorClose();

        @NotNull Feature.Identity<SoundBase> ironDoorOpen();

        @NotNull Feature.Identity<SoundBase> ironTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> ironTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> ladderBreak();

        @NotNull Feature.Identity<SoundBase> ladderFall();

        @NotNull Feature.Identity<SoundBase> ladderHit();

        @NotNull Feature.Identity<SoundBase> ladderPlace();

        @NotNull Feature.Identity<SoundBase> ladderStep();

        @NotNull Feature.Identity<SoundBase> lanternBreak();

        @NotNull Feature.Identity<SoundBase> lanternFall();

        @NotNull Feature.Identity<SoundBase> lanternHit();

        @NotNull Feature.Identity<SoundBase> lanternPlace();

        @NotNull Feature.Identity<SoundBase> lanternStep();

        @NotNull Feature.Identity<SoundBase> largeAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> largeAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> lavaAmbient();

        @NotNull Feature.Identity<SoundBase> lavaExtinguish();

        @NotNull Feature.Identity<SoundBase> lavaPop();

        @NotNull Feature.Identity<SoundBase> leverClick();

        @NotNull Feature.Identity<SoundBase> lilyPadPlace();

        @NotNull Feature.Identity<SoundBase> lodestoneBreak();

        @NotNull Feature.Identity<SoundBase> lodestoneFall();

        @NotNull Feature.Identity<SoundBase> lodestoneHit();

        @NotNull Feature.Identity<SoundBase> lodestonePlace();

        @NotNull Feature.Identity<SoundBase> lodestoneStep();

        @NotNull Feature.Identity<SoundBase> mangroveRootsBreak();

        @NotNull Feature.Identity<SoundBase> mangroveRootsFall();

        @NotNull Feature.Identity<SoundBase> mangroveRootsHit();

        @NotNull Feature.Identity<SoundBase> mangroveRootsPlace();

        @NotNull Feature.Identity<SoundBase> mangroveRootsStep();

        @NotNull Feature.Identity<SoundBase> mediumAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> mediumAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> metalBreak();

        @NotNull Feature.Identity<SoundBase> metalFall();

        @NotNull Feature.Identity<SoundBase> metalHit();

        @NotNull Feature.Identity<SoundBase> metalPlace();

        @NotNull Feature.Identity<SoundBase> metalStep();

        @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> mossBreak();

        @NotNull Feature.Identity<SoundBase> mossFall();

        @NotNull Feature.Identity<SoundBase> mossHit();

        @NotNull Feature.Identity<SoundBase> mossPlace();

        @NotNull Feature.Identity<SoundBase> mossStep();

        @NotNull Feature.Identity<SoundBase> mossCarpetBreak();

        @NotNull Feature.Identity<SoundBase> mossCarpetFall();

        @NotNull Feature.Identity<SoundBase> mossCarpetHit();

        @NotNull Feature.Identity<SoundBase> mossCarpetPlace();

        @NotNull Feature.Identity<SoundBase> mossCarpetStep();

        @NotNull Feature.Identity<SoundBase> mudBreak();

        @NotNull Feature.Identity<SoundBase> mudFall();

        @NotNull Feature.Identity<SoundBase> mudHit();

        @NotNull Feature.Identity<SoundBase> mudPlace();

        @NotNull Feature.Identity<SoundBase> mudStep();

        @NotNull Feature.Identity<SoundBase> mudBricksBreak();

        @NotNull Feature.Identity<SoundBase> mudBricksFall();

        @NotNull Feature.Identity<SoundBase> mudBricksHit();

        @NotNull Feature.Identity<SoundBase> mudBricksPlace();

        @NotNull Feature.Identity<SoundBase> mudBricksStep();

        @NotNull Feature.Identity<SoundBase> muddyMangroveRootsBreak();

        @NotNull Feature.Identity<SoundBase> muddyMangroveRootsFall();

        @NotNull Feature.Identity<SoundBase> muddyMangroveRootsHit();

        @NotNull Feature.Identity<SoundBase> muddyMangroveRootsPlace();

        @NotNull Feature.Identity<SoundBase> muddyMangroveRootsStep();

        @NotNull Feature.Identity<SoundBase> netherBricksBreak();

        @NotNull Feature.Identity<SoundBase> netherBricksFall();

        @NotNull Feature.Identity<SoundBase> netherBricksHit();

        @NotNull Feature.Identity<SoundBase> netherBricksPlace();

        @NotNull Feature.Identity<SoundBase> netherBricksStep();

        @NotNull Feature.Identity<SoundBase> netherGoldOreBreak();

        @NotNull Feature.Identity<SoundBase> netherGoldOreFall();

        @NotNull Feature.Identity<SoundBase> netherGoldOreHit();

        @NotNull Feature.Identity<SoundBase> netherGoldOrePlace();

        @NotNull Feature.Identity<SoundBase> netherGoldOreStep();

        @NotNull Feature.Identity<SoundBase> netherOreBreak();

        @NotNull Feature.Identity<SoundBase> netherOreFall();

        @NotNull Feature.Identity<SoundBase> netherOreHit();

        @NotNull Feature.Identity<SoundBase> netherOrePlace();

        @NotNull Feature.Identity<SoundBase> netherOreStep();

        @NotNull Feature.Identity<SoundBase> netherSproutsBreak();

        @NotNull Feature.Identity<SoundBase> netherSproutsFall();

        @NotNull Feature.Identity<SoundBase> netherSproutsHit();

        @NotNull Feature.Identity<SoundBase> netherSproutsPlace();

        @NotNull Feature.Identity<SoundBase> netherSproutsStep();

        @NotNull Feature.Identity<SoundBase> netherWartBreak();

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

        @NotNull Feature.Identity<SoundBase> netheriteBlockBreak();

        @NotNull Feature.Identity<SoundBase> netheriteBlockFall();

        @NotNull Feature.Identity<SoundBase> netheriteBlockHit();

        @NotNull Feature.Identity<SoundBase> netheriteBlockPlace();

        @NotNull Feature.Identity<SoundBase> netheriteBlockStep();

        @NotNull Feature.Identity<SoundBase> netherrackBreak();

        @NotNull Feature.Identity<SoundBase> netherrackFall();

        @NotNull Feature.Identity<SoundBase> netherrackHit();

        @NotNull Feature.Identity<SoundBase> netherrackPlace();

        @NotNull Feature.Identity<SoundBase> netherrackStep();

        @NotNull Feature.Identity<SoundBase> noteBlockBanjo();

        @NotNull Feature.Identity<SoundBase> noteBlockBasedrum();

        @NotNull Feature.Identity<SoundBase> noteBlockBass();

        @NotNull Feature.Identity<SoundBase> noteBlockBell();

        @NotNull Feature.Identity<SoundBase> noteBlockBit();

        @NotNull Feature.Identity<SoundBase> noteBlockChime();

        @NotNull Feature.Identity<SoundBase> noteBlockCowBell();

        @NotNull Feature.Identity<SoundBase> noteBlockDidgeridoo();

        @NotNull Feature.Identity<SoundBase> noteBlockFlute();

        @NotNull Feature.Identity<SoundBase> noteBlockGuitar();

        @NotNull Feature.Identity<SoundBase> noteBlockHarp();

        @NotNull Feature.Identity<SoundBase> noteBlockHat();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateCreeper();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateEnderDragon();

        @NotNull Feature.Identity<SoundBase> noteBlockImitatePiglin();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateSkeleton();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateWitherSkeleton();

        @NotNull Feature.Identity<SoundBase> noteBlockImitateZombie();

        @NotNull Feature.Identity<SoundBase> noteBlockIronXylophone();

        @NotNull Feature.Identity<SoundBase> noteBlockPling();

        @NotNull Feature.Identity<SoundBase> noteBlockSnare();

        @NotNull Feature.Identity<SoundBase> noteBlockXylophone();

        @NotNull Feature.Identity<SoundBase> nyliumBreak();

        @NotNull Feature.Identity<SoundBase> nyliumFall();

        @NotNull Feature.Identity<SoundBase> nyliumHit();

        @NotNull Feature.Identity<SoundBase> nyliumPlace();

        @NotNull Feature.Identity<SoundBase> nyliumStep();

        @NotNull Feature.Identity<SoundBase> packedMudBreak();

        @NotNull Feature.Identity<SoundBase> packedMudFall();

        @NotNull Feature.Identity<SoundBase> packedMudHit();

        @NotNull Feature.Identity<SoundBase> packedMudPlace();

        @NotNull Feature.Identity<SoundBase> packedMudStep();

        @NotNull Feature.Identity<SoundBase> pinkPetalsBreak();

        @NotNull Feature.Identity<SoundBase> pinkPetalsFall();

        @NotNull Feature.Identity<SoundBase> pinkPetalsHit();

        @NotNull Feature.Identity<SoundBase> pinkPetalsPlace();

        @NotNull Feature.Identity<SoundBase> pinkPetalsStep();

        @NotNull Feature.Identity<SoundBase> pistonContract();

        @NotNull Feature.Identity<SoundBase> pistonExtend();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneBreak();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneDripLava();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneDripLavaIntoCauldron();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneDripWater();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneDripWaterIntoCauldron();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneFall();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneHit();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneLand();

        @NotNull Feature.Identity<SoundBase> pointedDripstonePlace();

        @NotNull Feature.Identity<SoundBase> pointedDripstoneStep();

        @NotNull Feature.Identity<SoundBase> polishedDeepslateBreak();

        @NotNull Feature.Identity<SoundBase> polishedDeepslateFall();

        @NotNull Feature.Identity<SoundBase> polishedDeepslateHit();

        @NotNull Feature.Identity<SoundBase> polishedDeepslatePlace();

        @NotNull Feature.Identity<SoundBase> polishedDeepslateStep();

        @NotNull Feature.Identity<SoundBase> polishedTuffBreak();

        @NotNull Feature.Identity<SoundBase> polishedTuffFall();

        @NotNull Feature.Identity<SoundBase> polishedTuffHit();

        @NotNull Feature.Identity<SoundBase> polishedTuffPlace();

        @NotNull Feature.Identity<SoundBase> polishedTuffStep();

        @NotNull Feature.Identity<SoundBase> portalAmbient();

        @NotNull Feature.Identity<SoundBase> portalTravel();

        @NotNull Feature.Identity<SoundBase> portalTrigger();

        @NotNull Feature.Identity<SoundBase> powderSnowBreak();

        @NotNull Feature.Identity<SoundBase> powderSnowFall();

        @NotNull Feature.Identity<SoundBase> powderSnowHit();

        @NotNull Feature.Identity<SoundBase> powderSnowPlace();

        @NotNull Feature.Identity<SoundBase> powderSnowStep();

        @NotNull Feature.Identity<SoundBase> pumpkinCarve();

        @NotNull Feature.Identity<SoundBase> redstoneTorchBurnout();

        @NotNull Feature.Identity<SoundBase> respawnAnchorAmbient();

        @NotNull Feature.Identity<SoundBase> respawnAnchorCharge();

        @NotNull Feature.Identity<SoundBase> respawnAnchorDeplete();

        @NotNull Feature.Identity<SoundBase> respawnAnchorSetSpawn();

        @NotNull Feature.Identity<SoundBase> rootedDirtBreak();

        @NotNull Feature.Identity<SoundBase> rootedDirtFall();

        @NotNull Feature.Identity<SoundBase> rootedDirtHit();

        @NotNull Feature.Identity<SoundBase> rootedDirtPlace();

        @NotNull Feature.Identity<SoundBase> rootedDirtStep();

        @NotNull Feature.Identity<SoundBase> rootsBreak();

        @NotNull Feature.Identity<SoundBase> rootsFall();

        @NotNull Feature.Identity<SoundBase> rootsHit();

        @NotNull Feature.Identity<SoundBase> rootsPlace();

        @NotNull Feature.Identity<SoundBase> rootsStep();

        @NotNull Feature.Identity<SoundBase> sandBreak();

        @NotNull Feature.Identity<SoundBase> sandFall();

        @NotNull Feature.Identity<SoundBase> sandHit();

        @NotNull Feature.Identity<SoundBase> sandPlace();

        @NotNull Feature.Identity<SoundBase> sandStep();

        @NotNull Feature.Identity<SoundBase> scaffoldingBreak();

        @NotNull Feature.Identity<SoundBase> scaffoldingFall();

        @NotNull Feature.Identity<SoundBase> scaffoldingHit();

        @NotNull Feature.Identity<SoundBase> scaffoldingPlace();

        @NotNull Feature.Identity<SoundBase> scaffoldingStep();

        @NotNull Feature.Identity<SoundBase> sculkBreak();

        @NotNull Feature.Identity<SoundBase> sculkCharge();

        @NotNull Feature.Identity<SoundBase> sculkFall();

        @NotNull Feature.Identity<SoundBase> sculkHit();

        @NotNull Feature.Identity<SoundBase> sculkPlace();

        @NotNull Feature.Identity<SoundBase> sculkSpread();

        @NotNull Feature.Identity<SoundBase> sculkStep();

        @NotNull Feature.Identity<SoundBase> sculkCatalystBloom();

        @NotNull Feature.Identity<SoundBase> sculkCatalystBreak();

        @NotNull Feature.Identity<SoundBase> sculkCatalystFall();

        @NotNull Feature.Identity<SoundBase> sculkCatalystHit();

        @NotNull Feature.Identity<SoundBase> sculkCatalystPlace();

        @NotNull Feature.Identity<SoundBase> sculkCatalystStep();

        @NotNull Feature.Identity<SoundBase> sculkSensorBreak();

        @NotNull Feature.Identity<SoundBase> sculkSensorClicking();

        @NotNull Feature.Identity<SoundBase> sculkSensorClickingStop();

        @NotNull Feature.Identity<SoundBase> sculkSensorFall();

        @NotNull Feature.Identity<SoundBase> sculkSensorHit();

        @NotNull Feature.Identity<SoundBase> sculkSensorPlace();

        @NotNull Feature.Identity<SoundBase> sculkSensorStep();

        @NotNull Feature.Identity<SoundBase> sculkShriekerBreak();

        @NotNull Feature.Identity<SoundBase> sculkShriekerFall();

        @NotNull Feature.Identity<SoundBase> sculkShriekerHit();

        @NotNull Feature.Identity<SoundBase> sculkShriekerPlace();

        @NotNull Feature.Identity<SoundBase> sculkShriekerShriek();

        @NotNull Feature.Identity<SoundBase> sculkShriekerStep();

        @NotNull Feature.Identity<SoundBase> sculkVeinBreak();

        @NotNull Feature.Identity<SoundBase> sculkVeinFall();

        @NotNull Feature.Identity<SoundBase> sculkVeinHit();

        @NotNull Feature.Identity<SoundBase> sculkVeinPlace();

        @NotNull Feature.Identity<SoundBase> sculkVeinStep();

        @NotNull Feature.Identity<SoundBase> shroomlightBreak();

        @NotNull Feature.Identity<SoundBase> shroomlightFall();

        @NotNull Feature.Identity<SoundBase> shroomlightHit();

        @NotNull Feature.Identity<SoundBase> shroomlightPlace();

        @NotNull Feature.Identity<SoundBase> shroomlightStep();

        @NotNull Feature.Identity<SoundBase> shulkerBoxClose();

        @NotNull Feature.Identity<SoundBase> shulkerBoxOpen();

        @NotNull Feature.Identity<SoundBase> signWaxedInteractFail();

        @NotNull Feature.Identity<SoundBase> slimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> slimeBlockFall();

        @NotNull Feature.Identity<SoundBase> slimeBlockHit();

        @NotNull Feature.Identity<SoundBase> slimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> slimeBlockStep();

        @NotNull Feature.Identity<SoundBase> smallAmethystBudBreak();

        @NotNull Feature.Identity<SoundBase> smallAmethystBudPlace();

        @NotNull Feature.Identity<SoundBase> smallDripleafBreak();

        @NotNull Feature.Identity<SoundBase> smallDripleafFall();

        @NotNull Feature.Identity<SoundBase> smallDripleafHit();

        @NotNull Feature.Identity<SoundBase> smallDripleafPlace();

        @NotNull Feature.Identity<SoundBase> smallDripleafStep();

        @NotNull Feature.Identity<SoundBase> smithingTableUse();

        @NotNull Feature.Identity<SoundBase> smokerSmoke();

        @NotNull Feature.Identity<SoundBase> snifferEggCrack();

        @NotNull Feature.Identity<SoundBase> snifferEggHatch();

        @NotNull Feature.Identity<SoundBase> snifferEggPlop();

        @NotNull Feature.Identity<SoundBase> snowBreak();

        @NotNull Feature.Identity<SoundBase> snowFall();

        @NotNull Feature.Identity<SoundBase> snowHit();

        @NotNull Feature.Identity<SoundBase> snowPlace();

        @NotNull Feature.Identity<SoundBase> snowStep();

        @NotNull Feature.Identity<SoundBase> soulSandBreak();

        @NotNull Feature.Identity<SoundBase> soulSandFall();

        @NotNull Feature.Identity<SoundBase> soulSandHit();

        @NotNull Feature.Identity<SoundBase> soulSandPlace();

        @NotNull Feature.Identity<SoundBase> soulSandStep();

        @NotNull Feature.Identity<SoundBase> soulSoilBreak();

        @NotNull Feature.Identity<SoundBase> soulSoilFall();

        @NotNull Feature.Identity<SoundBase> soulSoilHit();

        @NotNull Feature.Identity<SoundBase> soulSoilPlace();

        @NotNull Feature.Identity<SoundBase> soulSoilStep();

        @NotNull Feature.Identity<SoundBase> spongeAbsorb();

        @NotNull Feature.Identity<SoundBase> spongeBreak();

        @NotNull Feature.Identity<SoundBase> spongeFall();

        @NotNull Feature.Identity<SoundBase> spongeHit();

        @NotNull Feature.Identity<SoundBase> spongePlace();

        @NotNull Feature.Identity<SoundBase> spongeStep();

        @NotNull Feature.Identity<SoundBase> sporeBlossomBreak();

        @NotNull Feature.Identity<SoundBase> sporeBlossomFall();

        @NotNull Feature.Identity<SoundBase> sporeBlossomHit();

        @NotNull Feature.Identity<SoundBase> sporeBlossomPlace();

        @NotNull Feature.Identity<SoundBase> sporeBlossomStep();

        @NotNull Feature.Identity<SoundBase> stemBreak();

        @NotNull Feature.Identity<SoundBase> stemFall();

        @NotNull Feature.Identity<SoundBase> stemHit();

        @NotNull Feature.Identity<SoundBase> stemPlace();

        @NotNull Feature.Identity<SoundBase> stemStep();

        @NotNull Feature.Identity<SoundBase> stoneBreak();

        @NotNull Feature.Identity<SoundBase> stoneFall();

        @NotNull Feature.Identity<SoundBase> stoneHit();

        @NotNull Feature.Identity<SoundBase> stonePlace();

        @NotNull Feature.Identity<SoundBase> stoneStep();

        @NotNull Feature.Identity<SoundBase> stoneButtonClickOff();

        @NotNull Feature.Identity<SoundBase> stoneButtonClickOn();

        @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> suspiciousGravelBreak();

        @NotNull Feature.Identity<SoundBase> suspiciousGravelFall();

        @NotNull Feature.Identity<SoundBase> suspiciousGravelHit();

        @NotNull Feature.Identity<SoundBase> suspiciousGravelPlace();

        @NotNull Feature.Identity<SoundBase> suspiciousGravelStep();

        @NotNull Feature.Identity<SoundBase> suspiciousSandBreak();

        @NotNull Feature.Identity<SoundBase> suspiciousSandFall();

        @NotNull Feature.Identity<SoundBase> suspiciousSandHit();

        @NotNull Feature.Identity<SoundBase> suspiciousSandPlace();

        @NotNull Feature.Identity<SoundBase> suspiciousSandStep();

        @NotNull Feature.Identity<SoundBase> sweetBerryBushBreak();

        @NotNull Feature.Identity<SoundBase> sweetBerryBushPickBerries();

        @NotNull Feature.Identity<SoundBase> sweetBerryBushPlace();

        @NotNull Feature.Identity<SoundBase> trialSpawnerAboutToSpawnItem();

        @NotNull Feature.Identity<SoundBase> trialSpawnerAmbient();

        @NotNull Feature.Identity<SoundBase> trialSpawnerAmbientOminous();

        @NotNull Feature.Identity<SoundBase> trialSpawnerBreak();

        @NotNull Feature.Identity<SoundBase> trialSpawnerCloseShutter();

        @NotNull Feature.Identity<SoundBase> trialSpawnerDetectPlayer();

        @NotNull Feature.Identity<SoundBase> trialSpawnerEjectItem();

        @NotNull Feature.Identity<SoundBase> trialSpawnerFall();

        @NotNull Feature.Identity<SoundBase> trialSpawnerHit();

        @NotNull Feature.Identity<SoundBase> trialSpawnerOminousActivate();

        @NotNull Feature.Identity<SoundBase> trialSpawnerOpenShutter();

        @NotNull Feature.Identity<SoundBase> trialSpawnerPlace();

        @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItem();

        @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnItemBegin();

        @NotNull Feature.Identity<SoundBase> trialSpawnerSpawnMob();

        @NotNull Feature.Identity<SoundBase> trialSpawnerStep();

        @NotNull Feature.Identity<SoundBase> tripwireAttach();

        @NotNull Feature.Identity<SoundBase> tripwireClickOff();

        @NotNull Feature.Identity<SoundBase> tripwireClickOn();

        @NotNull Feature.Identity<SoundBase> tripwireDetach();

        @NotNull Feature.Identity<SoundBase> tuffBreak();

        @NotNull Feature.Identity<SoundBase> tuffFall();

        @NotNull Feature.Identity<SoundBase> tuffHit();

        @NotNull Feature.Identity<SoundBase> tuffPlace();

        @NotNull Feature.Identity<SoundBase> tuffStep();

        @NotNull Feature.Identity<SoundBase> tuffBricksBreak();

        @NotNull Feature.Identity<SoundBase> tuffBricksFall();

        @NotNull Feature.Identity<SoundBase> tuffBricksHit();

        @NotNull Feature.Identity<SoundBase> tuffBricksPlace();

        @NotNull Feature.Identity<SoundBase> tuffBricksStep();

        @NotNull Feature.Identity<SoundBase> vaultActivate();

        @NotNull Feature.Identity<SoundBase> vaultAmbient();

        @NotNull Feature.Identity<SoundBase> vaultBreak();

        @NotNull Feature.Identity<SoundBase> vaultCloseShutter();

        @NotNull Feature.Identity<SoundBase> vaultDeactivate();

        @NotNull Feature.Identity<SoundBase> vaultEjectItem();

        @NotNull Feature.Identity<SoundBase> vaultFall();

        @NotNull Feature.Identity<SoundBase> vaultHit();

        @NotNull Feature.Identity<SoundBase> vaultInsertItem();

        @NotNull Feature.Identity<SoundBase> vaultInsertItemFail();

        @NotNull Feature.Identity<SoundBase> vaultOpenShutter();

        @NotNull Feature.Identity<SoundBase> vaultPlace();

        @NotNull Feature.Identity<SoundBase> vaultRejectRewardedPlayer();

        @NotNull Feature.Identity<SoundBase> vaultStep();

        @NotNull Feature.Identity<SoundBase> vineBreak();

        @NotNull Feature.Identity<SoundBase> vineFall();

        @NotNull Feature.Identity<SoundBase> vineHit();

        @NotNull Feature.Identity<SoundBase> vinePlace();

        @NotNull Feature.Identity<SoundBase> vineStep();

        @NotNull Feature.Identity<SoundBase> wartBlockBreak();

        @NotNull Feature.Identity<SoundBase> wartBlockFall();

        @NotNull Feature.Identity<SoundBase> wartBlockHit();

        @NotNull Feature.Identity<SoundBase> wartBlockPlace();

        @NotNull Feature.Identity<SoundBase> wartBlockStep();

        @NotNull Feature.Identity<SoundBase> waterAmbient();

        @NotNull Feature.Identity<SoundBase> weepingVinesBreak();

        @NotNull Feature.Identity<SoundBase> weepingVinesFall();

        @NotNull Feature.Identity<SoundBase> weepingVinesHit();

        @NotNull Feature.Identity<SoundBase> weepingVinesPlace();

        @NotNull Feature.Identity<SoundBase> weepingVinesStep();

        @NotNull Feature.Identity<SoundBase> wetGrassBreak();

        @NotNull Feature.Identity<SoundBase> wetGrassFall();

        @NotNull Feature.Identity<SoundBase> wetGrassHit();

        @NotNull Feature.Identity<SoundBase> wetGrassPlace();

        @NotNull Feature.Identity<SoundBase> wetGrassStep();

        @NotNull Feature.Identity<SoundBase> wetSpongeBreak();

        @NotNull Feature.Identity<SoundBase> wetSpongeDries();

        @NotNull Feature.Identity<SoundBase> wetSpongeFall();

        @NotNull Feature.Identity<SoundBase> wetSpongeHit();

        @NotNull Feature.Identity<SoundBase> wetSpongePlace();

        @NotNull Feature.Identity<SoundBase> wetSpongeStep();

        @NotNull Feature.Identity<SoundBase> woodBreak();

        @NotNull Feature.Identity<SoundBase> woodFall();

        @NotNull Feature.Identity<SoundBase> woodHit();

        @NotNull Feature.Identity<SoundBase> woodPlace();

        @NotNull Feature.Identity<SoundBase> woodStep();

        @NotNull Feature.Identity<SoundBase> woodenButtonClickOff();

        @NotNull Feature.Identity<SoundBase> woodenButtonClickOn();

        @NotNull Feature.Identity<SoundBase> woodenDoorClose();

        @NotNull Feature.Identity<SoundBase> woodenDoorOpen();

        @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> woodenTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> woodenTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> woolBreak();

        @NotNull Feature.Identity<SoundBase> woolFall();

        @NotNull Feature.Identity<SoundBase> woolHit();

        @NotNull Feature.Identity<SoundBase> woolPlace();

        @NotNull Feature.Identity<SoundBase> woolStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc extends Minecraft1200Platform.SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> creator();

        @NotNull Feature.Identity<SoundBase> creatorMusicBox();

        @NotNull Feature.Identity<SoundBase> precipice();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1202Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> endPlatform();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft1200Platform.Structures {

        @NotNull Feature.Identity<StructureBase> trialChambers();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft1205Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft1205Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericBurningTime();

        @NotNull Feature.Identity<DataBase<Double>> genericExplosionKnockbackResistance();

        @NotNull Feature.Identity<DataBase<Double>> genericMovementEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> genericOxygenBonus();

        @NotNull Feature.Identity<DataBase<Double>> genericWaterMovementEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> playerMiningEfficiency();

        @NotNull Feature.Identity<DataBase<Double>> playerSneakingSpeed();

        @NotNull Feature.Identity<DataBase<Double>> playerSubmergedMiningSpeed();

        @NotNull Feature.Identity<DataBase<Double>> playerSweepingDamageRatio();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionColorLightmap();

        @Nullable Resource<Shader> positionColorTexLightmap();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeArmorCutoutNoCull();

        @Nullable Resource<Shader> rendertypeArmorEntityGlint();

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

        @Nullable Resource<Shader> rendertypeEntityGlintDirect();

        @Nullable Resource<Shader> rendertypeEntityNoOutline();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeEntitySmoothCutout();

        @Nullable Resource<Shader> rendertypeEntitySolid();

        @Nullable Resource<Shader> rendertypeEntityTranslucent();

        @Nullable Resource<Shader> rendertypeEntityTranslucentCull();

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

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1205Platform.ImagesItem {

        @Nullable Resource<Image> musicDiscCreator();

        @Nullable Resource<Image> musicDiscCreatorMusicBox();

        @Nullable Resource<Image> musicDiscPrecipice();

    }

    @ApiStatus.NonExtendable
    interface ImagesMobEffect {

        @Nullable Resource<Image> absorption();

        @Nullable Resource<Image> badOmen();

        @Nullable Resource<Image> blindness();

        @Nullable Resource<Image> conduitPower();

        @Nullable Resource<Image> darkness();

        @Nullable Resource<Image> dolphinsGrace();

        @Nullable Resource<Image> fireResistance();

        @Nullable Resource<Image> glowing();

        @Nullable Resource<Image> haste();

        @Nullable Resource<Image> healthBoost();

        @Nullable Resource<Image> heroOfTheVillage();

        @Nullable Resource<Image> hunger();

        @Nullable Resource<Image> infested();

        @Nullable Resource<Image> instantDamage();

        @Nullable Resource<Image> instantHealth();

        @Nullable Resource<Image> invisibility();

        @Nullable Resource<Image> jumpBoost();

        @Nullable Resource<Image> levitation();

        @Nullable Resource<Image> luck();

        @Nullable Resource<Image> miningFatigue();

        @Nullable Resource<Image> nausea();

        @Nullable Resource<Image> nightVision();

        @Nullable Resource<Image> oozing();

        @Nullable Resource<Image> poison();

        @Nullable Resource<Image> raidOmen();

        @Nullable Resource<Image> regeneration();

        @Nullable Resource<Image> resistance();

        @Nullable Resource<Image> saturation();

        @Nullable Resource<Image> slowFalling();

        @Nullable Resource<Image> slowness();

        @Nullable Resource<Image> speed();

        @Nullable Resource<Image> strength();

        @Nullable Resource<Image> trialOmen();

        @Nullable Resource<Image> unluck();

        @Nullable Resource<Image> waterBreathing();

        @Nullable Resource<Image> weakness();

        @Nullable Resource<Image> weaving();

        @Nullable Resource<Image> windCharged();

        @Nullable Resource<Image> wither();

    }

    @ApiStatus.NonExtendable
    interface ImagesPainting extends Minecraft1190Platform.ImagesPainting {

        @Nullable Resource<Image> backyard();

        @Nullable Resource<Image> baroque();

        @Nullable Resource<Image> bouquet();

        @Nullable Resource<Image> cavebird();

        @Nullable Resource<Image> changing();

        @Nullable Resource<Image> cotan();

        @Nullable Resource<Image> endboss();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> finding();

        @Nullable Resource<Image> humble();

        @Nullable Resource<Image> lowmist();

        @Nullable Resource<Image> meditative();

        @Nullable Resource<Image> orb();

        @Nullable Resource<Image> owlemons();

        @Nullable Resource<Image> passage();

        @Nullable Resource<Image> pond();

        @Nullable Resource<Image> prairieRide();

        @Nullable Resource<Image> sunflowers();

        @Nullable Resource<Image> tides();

        @Nullable Resource<Image> unpacked();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1205Platform.ModelsItem {

        @Nullable Resource<Model> musicDiscCreator();

        @Nullable Resource<Model> musicDiscCreatorMusicBox();

        @Nullable Resource<Model> musicDiscPrecipice();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1205Platform.BlockTags {

        @NotNull Feature.Tag air();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag mobInteractableDoors();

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

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doors();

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

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag footArmor();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag hangingSigns();

        @NotNull Feature.Tag headArmor();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag hoglinFood();

        @NotNull Feature.Tag horseFood();

        @NotNull Feature.Tag horseTemptItems();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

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

        @NotNull Feature.Tag meat();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag noteblockTopInstruments();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag ocelotFood();

        @NotNull Feature.Tag pandaFood();

        @NotNull Feature.Tag parrotFood();

        @NotNull Feature.Tag parrotPoisonousFood();

        @NotNull Feature.Tag pickaxes();

        @NotNull Feature.Tag pigFood();

        @NotNull Feature.Tag piglinFood();

        @NotNull Feature.Tag piglinLoved();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rabbitFood();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sheepFood();

        @NotNull Feature.Tag shovels();

        @NotNull Feature.Tag signs();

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

        @NotNull Feature.Tag tallFlowers();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag trimMaterials();

        @NotNull Feature.Tag trimTemplates();

        @NotNull Feature.Tag trimmableArmor();

        @NotNull Feature.Tag turtleFood();

        @NotNull Feature.Tag villagerPlantableSeeds();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag wolfFood();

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
    interface EntityTags extends Minecraft1205Platform.EntityTags {

        @NotNull Feature.Tag canTurnInBoats();

        @NotNull Feature.Tag deflectsProjectiles();

        @NotNull Feature.Tag immuneToInfested();

        @NotNull Feature.Tag immuneToOozing();

        @NotNull Feature.Tag noAngerFromWindCharge();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags extends Minecraft1200Platform.BiomeTags {

        @NotNull Feature.Tag hasStructureTrialChambers();

    }

    @ApiStatus.NonExtendable
    interface StructureTags extends Minecraft1190Platform.StructureTags {

        @NotNull Feature.Tag onTrialChambersMaps();

    }

}
