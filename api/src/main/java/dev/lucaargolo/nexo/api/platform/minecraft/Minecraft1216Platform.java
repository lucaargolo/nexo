package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1216Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1215Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft1215Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Keys keys();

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

        @NotNull SoundsMusicDisc musicDisc();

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

        @NotNull Minecraft1215Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1215Platform.ImagesMisc misc();

        @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1210Platform.ImagesPainting painting();

        @NotNull Minecraft1215Platform.ImagesParticle particle();

        @NotNull Minecraft1214Platform.ImagesTrims trims();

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

        @NotNull Minecraft1215Platform.BiomeTags biome();

        @NotNull Minecraft1215Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull Minecraft1160Platform.BlockShapes blockShape();

        @NotNull Minecraft190Platform.BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft1120Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft190Platform.FluidSounds fluidSound();

        @NotNull SoundChannels soundChannel();

        @NotNull Minecraft1215Platform.BiomeColors biomeColor();

        @NotNull Minecraft1160Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft1180Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft1160Platform.RenderLayers renderLayer();

        @NotNull Minecraft190Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1215Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> driedGhast();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1215Platform.Items {

        @NotNull Feature.Identity<ItemBase> blackHarness();

        @NotNull Feature.Identity<ItemBase> blueHarness();

        @NotNull Feature.Identity<ItemBase> brownHarness();

        @NotNull Feature.Identity<ItemBase> cyanHarness();

        @NotNull Feature.Identity<ItemBase> driedGhast();

        @NotNull Feature.Identity<ItemBase> grayHarness();

        @NotNull Feature.Identity<ItemBase> greenHarness();

        @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg();

        @NotNull Feature.Identity<ItemBase> lightBlueHarness();

        @NotNull Feature.Identity<ItemBase> lightGrayHarness();

        @NotNull Feature.Identity<ItemBase> limeHarness();

        @NotNull Feature.Identity<ItemBase> magentaHarness();

        @NotNull Feature.Identity<ItemBase> musicDiscTears();

        @NotNull Feature.Identity<ItemBase> orangeHarness();

        @NotNull Feature.Identity<ItemBase> pinkHarness();

        @NotNull Feature.Identity<ItemBase> purpleHarness();

        @NotNull Feature.Identity<ItemBase> redHarness();

        @NotNull Feature.Identity<ItemBase> whiteHarness();

        @NotNull Feature.Identity<ItemBase> yellowHarness();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1215Platform.Entities {

        @NotNull Feature.Identity<EntityBase> happyGhast();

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

        @NotNull Feature.Identity<SoundBase> cactusFlowerBreak();

        @NotNull Feature.Identity<SoundBase> cactusFlowerPlace();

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

        @NotNull Feature.Identity<SoundBase> creakingHeartBreak();

        @NotNull Feature.Identity<SoundBase> creakingHeartFall();

        @NotNull Feature.Identity<SoundBase> creakingHeartHit();

        @NotNull Feature.Identity<SoundBase> creakingHeartHurt();

        @NotNull Feature.Identity<SoundBase> creakingHeartIdle();

        @NotNull Feature.Identity<SoundBase> creakingHeartPlace();

        @NotNull Feature.Identity<SoundBase> creakingHeartSpawn();

        @NotNull Feature.Identity<SoundBase> creakingHeartStep();

        @NotNull Feature.Identity<SoundBase> cropBreak();

        @NotNull Feature.Identity<SoundBase> deadbushIdle();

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

        @NotNull Feature.Identity<SoundBase> driedGhastAmbient();

        @NotNull Feature.Identity<SoundBase> driedGhastAmbientWater();

        @NotNull Feature.Identity<SoundBase> driedGhastBreak();

        @NotNull Feature.Identity<SoundBase> driedGhastFall();

        @NotNull Feature.Identity<SoundBase> driedGhastPlace();

        @NotNull Feature.Identity<SoundBase> driedGhastPlaceInWater();

        @NotNull Feature.Identity<SoundBase> driedGhastStep();

        @NotNull Feature.Identity<SoundBase> driedGhastTransition();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockBreak();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockFall();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockHit();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockPlace();

        @NotNull Feature.Identity<SoundBase> dripstoneBlockStep();

        @NotNull Feature.Identity<SoundBase> dryGrassAmbient();

        @NotNull Feature.Identity<SoundBase> enchantmentTableUse();

        @NotNull Feature.Identity<SoundBase> endGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> endPortalSpawn();

        @NotNull Feature.Identity<SoundBase> endPortalFrameFill();

        @NotNull Feature.Identity<SoundBase> enderChestClose();

        @NotNull Feature.Identity<SoundBase> enderChestOpen();

        @NotNull Feature.Identity<SoundBase> eyeblossomClose();

        @NotNull Feature.Identity<SoundBase> eyeblossomCloseLong();

        @NotNull Feature.Identity<SoundBase> eyeblossomIdle();

        @NotNull Feature.Identity<SoundBase> eyeblossomOpen();

        @NotNull Feature.Identity<SoundBase> eyeblossomOpenLong();

        @NotNull Feature.Identity<SoundBase> fenceGateClose();

        @NotNull Feature.Identity<SoundBase> fenceGateOpen();

        @NotNull Feature.Identity<SoundBase> fireAmbient();

        @NotNull Feature.Identity<SoundBase> fireExtinguish();

        @NotNull Feature.Identity<SoundBase> fireflyBushIdle();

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

        @NotNull Feature.Identity<SoundBase> ironBreak();

        @NotNull Feature.Identity<SoundBase> ironFall();

        @NotNull Feature.Identity<SoundBase> ironHit();

        @NotNull Feature.Identity<SoundBase> ironPlace();

        @NotNull Feature.Identity<SoundBase> ironStep();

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

        @NotNull Feature.Identity<SoundBase> leafLitterBreak();

        @NotNull Feature.Identity<SoundBase> leafLitterFall();

        @NotNull Feature.Identity<SoundBase> leafLitterHit();

        @NotNull Feature.Identity<SoundBase> leafLitterPlace();

        @NotNull Feature.Identity<SoundBase> leafLitterStep();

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

        @NotNull Feature.Identity<SoundBase> paleHangingMossIdle();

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

        @NotNull Feature.Identity<SoundBase> resinBreak();

        @NotNull Feature.Identity<SoundBase> resinFall();

        @NotNull Feature.Identity<SoundBase> resinPlace();

        @NotNull Feature.Identity<SoundBase> resinStep();

        @NotNull Feature.Identity<SoundBase> resinBricksBreak();

        @NotNull Feature.Identity<SoundBase> resinBricksFall();

        @NotNull Feature.Identity<SoundBase> resinBricksHit();

        @NotNull Feature.Identity<SoundBase> resinBricksPlace();

        @NotNull Feature.Identity<SoundBase> resinBricksStep();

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

        @NotNull Feature.Identity<SoundBase> sandIdle();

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

        @NotNull Feature.Identity<SoundBase> spawnerBreak();

        @NotNull Feature.Identity<SoundBase> spawnerFall();

        @NotNull Feature.Identity<SoundBase> spawnerHit();

        @NotNull Feature.Identity<SoundBase> spawnerPlace();

        @NotNull Feature.Identity<SoundBase> spawnerStep();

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

        @NotNull Feature.Identity<SoundBase> creakingTwitch();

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

        @NotNull Feature.Identity<SoundBase> ghastlingAmbient();

        @NotNull Feature.Identity<SoundBase> ghastlingDeath();

        @NotNull Feature.Identity<SoundBase> ghastlingHurt();

        @NotNull Feature.Identity<SoundBase> ghastlingSpawn();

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

        @NotNull Feature.Identity<SoundBase> happyGhastAmbient();

        @NotNull Feature.Identity<SoundBase> happyGhastDeath();

        @NotNull Feature.Identity<SoundBase> happyGhastEquip();

        @NotNull Feature.Identity<SoundBase> happyGhastHarnessGogglesDown();

        @NotNull Feature.Identity<SoundBase> happyGhastHarnessGogglesUp();

        @NotNull Feature.Identity<SoundBase> happyGhastHurt();

        @NotNull Feature.Identity<SoundBase> happyGhastRiding();

        @NotNull Feature.Identity<SoundBase> happyGhastUnequip();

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

        @NotNull Feature.Identity<SoundBase> wolfHurt();

        @NotNull Feature.Identity<SoundBase> wolfPant();

        @NotNull Feature.Identity<SoundBase> wolfShake();

        @NotNull Feature.Identity<SoundBase> wolfStep();

        @NotNull Feature.Identity<SoundBase> wolfWhine();

        @NotNull Feature.Identity<SoundBase> wolfAngryAmbient();

        @NotNull Feature.Identity<SoundBase> wolfAngryDeath();

        @NotNull Feature.Identity<SoundBase> wolfAngryGrowl();

        @NotNull Feature.Identity<SoundBase> wolfAngryHurt();

        @NotNull Feature.Identity<SoundBase> wolfAngryPant();

        @NotNull Feature.Identity<SoundBase> wolfAngryWhine();

        @NotNull Feature.Identity<SoundBase> wolfBigAmbient();

        @NotNull Feature.Identity<SoundBase> wolfBigDeath();

        @NotNull Feature.Identity<SoundBase> wolfBigGrowl();

        @NotNull Feature.Identity<SoundBase> wolfBigHurt();

        @NotNull Feature.Identity<SoundBase> wolfBigPant();

        @NotNull Feature.Identity<SoundBase> wolfBigWhine();

        @NotNull Feature.Identity<SoundBase> wolfCuteAmbient();

        @NotNull Feature.Identity<SoundBase> wolfCuteDeath();

        @NotNull Feature.Identity<SoundBase> wolfCuteGrowl();

        @NotNull Feature.Identity<SoundBase> wolfCuteHurt();

        @NotNull Feature.Identity<SoundBase> wolfCutePant();

        @NotNull Feature.Identity<SoundBase> wolfCuteWhine();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyAmbient();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyDeath();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyGrowl();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyHurt();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyPant();

        @NotNull Feature.Identity<SoundBase> wolfGrumpyWhine();

        @NotNull Feature.Identity<SoundBase> wolfPuglinAmbient();

        @NotNull Feature.Identity<SoundBase> wolfPuglinDeath();

        @NotNull Feature.Identity<SoundBase> wolfPuglinGrowl();

        @NotNull Feature.Identity<SoundBase> wolfPuglinHurt();

        @NotNull Feature.Identity<SoundBase> wolfPuglinPant();

        @NotNull Feature.Identity<SoundBase> wolfPuglinWhine();

        @NotNull Feature.Identity<SoundBase> wolfSadAmbient();

        @NotNull Feature.Identity<SoundBase> wolfSadDeath();

        @NotNull Feature.Identity<SoundBase> wolfSadGrowl();

        @NotNull Feature.Identity<SoundBase> wolfSadHurt();

        @NotNull Feature.Identity<SoundBase> wolfSadPant();

        @NotNull Feature.Identity<SoundBase> wolfSadWhine();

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
    interface SoundsItem extends Minecraft1212Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> horseArmorUnequip();

        @NotNull Feature.Identity<SoundBase> leadBreak();

        @NotNull Feature.Identity<SoundBase> leadTied();

        @NotNull Feature.Identity<SoundBase> leadUntied();

        @NotNull Feature.Identity<SoundBase> llamaCarpetUnequip();

        @NotNull Feature.Identity<SoundBase> saddleUnequip();

        @NotNull Feature.Identity<SoundBase> shearsSnip();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc extends Minecraft1210Platform.SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> tears();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1215Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> driedGhast();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1214Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> happyGhast();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1215Platform.Commands {

        @NotNull Feature.Identity<CommandBase> dialog();

        @NotNull Feature.Identity<CommandBase> version();

        @NotNull Feature.Identity<CommandBase> waypoint();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft1212Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> cameraDistance();

        @NotNull Feature.Identity<DataBase<Double>> waypointReceiveRange();

        @NotNull Feature.Identity<DataBase<Double>> waypointTransmitRange();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1215Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration();

        @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft1215Platform.Shaders {

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1215Platform.ImagesBlock {

        @Nullable Resource<Image> driedGhastHydration0Bottom();

        @Nullable Resource<Image> driedGhastHydration0East();

        @Nullable Resource<Image> driedGhastHydration0North();

        @Nullable Resource<Image> driedGhastHydration0South();

        @Nullable Resource<Image> driedGhastHydration0Tentacles();

        @Nullable Resource<Image> driedGhastHydration0Top();

        @Nullable Resource<Image> driedGhastHydration0West();

        @Nullable Resource<Image> driedGhastHydration1Bottom();

        @Nullable Resource<Image> driedGhastHydration1East();

        @Nullable Resource<Image> driedGhastHydration1North();

        @Nullable Resource<Image> driedGhastHydration1South();

        @Nullable Resource<Image> driedGhastHydration1Tentacles();

        @Nullable Resource<Image> driedGhastHydration1Top();

        @Nullable Resource<Image> driedGhastHydration1West();

        @Nullable Resource<Image> driedGhastHydration2Bottom();

        @Nullable Resource<Image> driedGhastHydration2East();

        @Nullable Resource<Image> driedGhastHydration2North();

        @Nullable Resource<Image> driedGhastHydration2South();

        @Nullable Resource<Image> driedGhastHydration2Tentacles();

        @Nullable Resource<Image> driedGhastHydration2Top();

        @Nullable Resource<Image> driedGhastHydration2West();

        @Nullable Resource<Image> driedGhastHydration3Bottom();

        @Nullable Resource<Image> driedGhastHydration3East();

        @Nullable Resource<Image> driedGhastHydration3North();

        @Nullable Resource<Image> driedGhastHydration3South();

        @Nullable Resource<Image> driedGhastHydration3Tentacles();

        @Nullable Resource<Image> driedGhastHydration3Top();

        @Nullable Resource<Image> driedGhastHydration3West();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1215Platform.ImagesEntity {

        @Nullable Resource<Image> equipmentHappyGhastBodyBlackHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyBlueHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyBrownHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyCyanHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyGrayHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyGreenHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLightBlueHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLightGrayHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyLimeHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyMagentaHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyOrangeHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyPinkHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyPurpleHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyRedHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyWhiteHarness();

        @Nullable Resource<Image> equipmentHappyGhastBodyYellowHarness();

        @Nullable Resource<Image> ghastHappyGhast();

        @Nullable Resource<Image> ghastHappyGhastBaby();

        @Nullable Resource<Image> ghastHappyGhastRopes();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft1214Platform.ImagesGui {

        @Nullable Resource<Image> spritesDialogWarningButton();

        @Nullable Resource<Image> spritesDialogWarningButtonDisabled();

        @Nullable Resource<Image> spritesDialogWarningButtonHighlighted();

        @Nullable Resource<Image> spritesHudLocatorBarArrowDown();

        @Nullable Resource<Image> spritesHudLocatorBarArrowUp();

        @Nullable Resource<Image> spritesHudLocatorBarBackground();

        @Nullable Resource<Image> spritesHudLocatorBarDotBowtie();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault0();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault1();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault2();

        @Nullable Resource<Image> spritesHudLocatorBarDotDefault3();

        @Nullable Resource<Image> spritesIconMusicNotes();

        @Nullable Resource<Image> spritesToastNowPlaying();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1215Platform.ImagesItem {

        @Nullable Resource<Image> blackHarness();

        @Nullable Resource<Image> blueHarness();

        @Nullable Resource<Image> brownHarness();

        @Nullable Resource<Image> cyanHarness();

        @Nullable Resource<Image> grayHarness();

        @Nullable Resource<Image> greenHarness();

        @Nullable Resource<Image> happyGhastSpawnEgg();

        @Nullable Resource<Image> lightBlueHarness();

        @Nullable Resource<Image> lightGrayHarness();

        @Nullable Resource<Image> limeHarness();

        @Nullable Resource<Image> magentaHarness();

        @Nullable Resource<Image> musicDiscTears();

        @Nullable Resource<Image> orangeHarness();

        @Nullable Resource<Image> pinkHarness();

        @Nullable Resource<Image> purpleHarness();

        @Nullable Resource<Image> redHarness();

        @Nullable Resource<Image> whiteHarness();

        @Nullable Resource<Image> yellowHarness();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1215Platform.ModelsBlock {

        @Nullable Resource<Model> driedGhast();

        @Nullable Resource<Model> driedGhastHydration0();

        @Nullable Resource<Model> driedGhastHydration1();

        @Nullable Resource<Model> driedGhastHydration2();

        @Nullable Resource<Model> driedGhastHydration3();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1215Platform.ModelsItem {

        @Nullable Resource<Model> blackHarness();

        @Nullable Resource<Model> blueHarness();

        @Nullable Resource<Model> brownHarness();

        @Nullable Resource<Model> cyanHarness();

        @Nullable Resource<Model> grayHarness();

        @Nullable Resource<Model> greenHarness();

        @Nullable Resource<Model> happyGhastSpawnEgg();

        @Nullable Resource<Model> lightBlueHarness();

        @Nullable Resource<Model> lightGrayHarness();

        @Nullable Resource<Model> limeHarness();

        @Nullable Resource<Model> magentaHarness();

        @Nullable Resource<Model> musicDiscTears();

        @Nullable Resource<Model> orangeHarness();

        @Nullable Resource<Model> pinkHarness();

        @Nullable Resource<Model> purpleHarness();

        @Nullable Resource<Model> redHarness();

        @Nullable Resource<Model> whiteHarness();

        @Nullable Resource<Model> yellowHarness();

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

        @NotNull Feature.Tag camelsSpawnableOn();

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

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag dryVegetationMayPlaceOn();

        @NotNull Feature.Tag edibleForSheep();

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

        @NotNull Feature.Tag happyGhastAvoids();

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

        @NotNull Feature.Tag replaceableByMushrooms();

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

        @NotNull Feature.Tag swordInstantlyMines();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trailRuinsReplaceable();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds();

        @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds();

        @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds();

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
    interface ItemTags extends Minecraft1215Platform.ItemTags {

        @NotNull Feature.Tag happyGhastFood();

        @NotNull Feature.Tag happyGhastTemptItems();

        @NotNull Feature.Tag harnesses();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1215Platform.EntityTags {

        @NotNull Feature.Tag canEquipHarness();

        @NotNull Feature.Tag followableFriendlyMobs();

    }

    @ApiStatus.NonExtendable
    interface SoundChannels extends Minecraft190Platform.SoundChannels {

        @Nullable Key<Key.SoundChannel> ui();

    }

}
