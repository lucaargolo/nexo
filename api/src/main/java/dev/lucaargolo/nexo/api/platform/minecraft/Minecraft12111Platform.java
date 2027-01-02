package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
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
public interface Minecraft12111Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1219Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1219Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Minecraft1216Platform.Attributes attributes();

    @NotNull Minecraft1219Platform.Properties properties();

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

        @NotNull Minecraft1219Platform.SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1205Platform.SoundsEvent event();

        @NotNull SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull Minecraft1217Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull Minecraft1219Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull Minecraft1219Platform.LootsBlock block();

        @NotNull Minecraft1219Platform.LootsBrush brush();

        @NotNull Minecraft1219Platform.LootsCarve carve();

        @NotNull Minecraft1219Platform.LootsChargedCreeper chargedCreeper();

        @NotNull Minecraft1205Platform.LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull Minecraft1219Platform.LootsGameplay gameplay();

        @NotNull Minecraft1219Platform.LootsHarvest harvest();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

        @NotNull Minecraft1205Platform.LootsSpawner spawner();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1219Platform.ImagesBlock block();

        @NotNull Minecraft1215Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1219Platform.ImagesMisc misc();

        @NotNull ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

        @NotNull Minecraft1219Platform.ImagesParticle particle();

        @NotNull Minecraft1219Platform.ImagesTrims trims();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft1219Platform.ModelsBlock block();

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

        @NotNull Minecraft1216Platform.SoundChannels soundChannel();

        @NotNull Minecraft1215Platform.BiomeColors biomeColor();

        @NotNull Minecraft1160Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft1180Platform.SpawnCategories spawnCategory();

        @NotNull RenderLayers renderLayer();

        @NotNull Minecraft1219Platform.ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1219Platform.Items {

        @NotNull Feature.Identity<ItemBase> camelHuskSpawnEgg();

        @NotNull Feature.Identity<ItemBase> copperNautilusArmor();

        @NotNull Feature.Identity<ItemBase> copperSpear();

        @NotNull Feature.Identity<ItemBase> diamondNautilusArmor();

        @NotNull Feature.Identity<ItemBase> diamondSpear();

        @NotNull Feature.Identity<ItemBase> goldenNautilusArmor();

        @NotNull Feature.Identity<ItemBase> goldenSpear();

        @NotNull Feature.Identity<ItemBase> ironNautilusArmor();

        @NotNull Feature.Identity<ItemBase> ironSpear();

        @NotNull Feature.Identity<ItemBase> nautilusSpawnEgg();

        @NotNull Feature.Identity<ItemBase> netheriteHorseArmor();

        @NotNull Feature.Identity<ItemBase> netheriteNautilusArmor();

        @NotNull Feature.Identity<ItemBase> netheriteSpear();

        @NotNull Feature.Identity<ItemBase> parchedSpawnEgg();

        @NotNull Feature.Identity<ItemBase> stoneSpear();

        @NotNull Feature.Identity<ItemBase> woodenSpear();

        @NotNull Feature.Identity<ItemBase> zombieNautilusSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1219Platform.Entities {

        @NotNull Feature.Identity<EntityBase> camelHusk();

        @NotNull Feature.Identity<EntityBase> nautilus();

        @NotNull Feature.Identity<EntityBase> parched();

        @NotNull Feature.Identity<EntityBase> zombieNautilus();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1219Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> babyNautilusAmbient();

        @NotNull Feature.Identity<SoundBase> babyNautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> babyNautilusDeath();

        @NotNull Feature.Identity<SoundBase> babyNautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> babyNautilusEat();

        @NotNull Feature.Identity<SoundBase> babyNautilusHurt();

        @NotNull Feature.Identity<SoundBase> babyNautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> babyNautilusSwim();

        @NotNull Feature.Identity<SoundBase> camelHuskAmbient();

        @NotNull Feature.Identity<SoundBase> camelHuskDash();

        @NotNull Feature.Identity<SoundBase> camelHuskDashReady();

        @NotNull Feature.Identity<SoundBase> camelHuskDeath();

        @NotNull Feature.Identity<SoundBase> camelHuskEat();

        @NotNull Feature.Identity<SoundBase> camelHuskHurt();

        @NotNull Feature.Identity<SoundBase> camelHuskSaddle();

        @NotNull Feature.Identity<SoundBase> camelHuskSit();

        @NotNull Feature.Identity<SoundBase> camelHuskStand();

        @NotNull Feature.Identity<SoundBase> camelHuskStep();

        @NotNull Feature.Identity<SoundBase> camelHuskStepSand();

        @NotNull Feature.Identity<SoundBase> nautilusAmbient();

        @NotNull Feature.Identity<SoundBase> nautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> nautilusDash();

        @NotNull Feature.Identity<SoundBase> nautilusDashLand();

        @NotNull Feature.Identity<SoundBase> nautilusDashReady();

        @NotNull Feature.Identity<SoundBase> nautilusDashReadyLand();

        @NotNull Feature.Identity<SoundBase> nautilusDeath();

        @NotNull Feature.Identity<SoundBase> nautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> nautilusEat();

        @NotNull Feature.Identity<SoundBase> nautilusHurt();

        @NotNull Feature.Identity<SoundBase> nautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> nautilusRiding();

        @NotNull Feature.Identity<SoundBase> nautilusSwim();

        @NotNull Feature.Identity<SoundBase> parchedAmbient();

        @NotNull Feature.Identity<SoundBase> parchedDeath();

        @NotNull Feature.Identity<SoundBase> parchedHurt();

        @NotNull Feature.Identity<SoundBase> parchedStep();

        @NotNull Feature.Identity<SoundBase> parrotImitateCamelHusk();

        @NotNull Feature.Identity<SoundBase> parrotImitateParched();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombieHorse();

        @NotNull Feature.Identity<SoundBase> parrotImitateZombieNautilus();

        @NotNull Feature.Identity<SoundBase> zombieHorseAngry();

        @NotNull Feature.Identity<SoundBase> zombieHorseEat();

        @NotNull Feature.Identity<SoundBase> zombieNautilusAmbient();

        @NotNull Feature.Identity<SoundBase> zombieNautilusAmbientLand();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDash();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDashLand();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDashReady();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDashReadyLand();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDeath();

        @NotNull Feature.Identity<SoundBase> zombieNautilusDeathLand();

        @NotNull Feature.Identity<SoundBase> zombieNautilusEat();

        @NotNull Feature.Identity<SoundBase> zombieNautilusHurt();

        @NotNull Feature.Identity<SoundBase> zombieNautilusHurtLand();

        @NotNull Feature.Identity<SoundBase> zombieNautilusSwim();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft1219Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipNautilus();

        @NotNull Feature.Identity<SoundBase> armorUnequipNautilus();

        @NotNull Feature.Identity<SoundBase> nautilusSaddleEquip();

        @NotNull Feature.Identity<SoundBase> nautilusSaddleUnderwaterEquip();

        @NotNull Feature.Identity<SoundBase> spearAttack();

        @NotNull Feature.Identity<SoundBase> spearHit();

        @NotNull Feature.Identity<SoundBase> spearLunge1();

        @NotNull Feature.Identity<SoundBase> spearLunge2();

        @NotNull Feature.Identity<SoundBase> spearLunge3();

        @NotNull Feature.Identity<SoundBase> spearUse();

        @NotNull Feature.Identity<SoundBase> spearWoodAttack();

        @NotNull Feature.Identity<SoundBase> spearWoodHit();

        @NotNull Feature.Identity<SoundBase> spearWoodUse();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1219Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> camelHusk();

        @NotNull Feature.Identity<LootBase> nautilus();

        @NotNull Feature.Identity<LootBase> parched();

        @NotNull Feature.Identity<LootBase> zombieNautilus();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1219Platform.Commands {

        @NotNull Feature.Identity<CommandBase> stopwatch();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft1215Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> attackRange();

        @NotNull Feature.Identity<DataBase<?>> damageType();

        @NotNull Feature.Identity<DataBase<?>> kineticWeapon();

        @NotNull Feature.Identity<DataBase<?>> minimumAttackCharge();

        @NotNull Feature.Identity<DataBase<?>> piercingWeapon();

        @NotNull Feature.Identity<DataBase<?>> swingAnimation();

        @NotNull Feature.Identity<DataBase<?>> useEffects();

        @NotNull Feature.Identity<DataBase<?>> zombieNautilusVariant();

    }

    @ApiStatus.NonExtendable
    interface Shaders extends Minecraft1219Platform.Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> debugPoint();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1219Platform.ImagesEntity {

        @Nullable Resource<Image> camelCamelHusk();

        @Nullable Resource<Image> equipmentCamelHuskSaddleSaddle();

        @Nullable Resource<Image> equipmentHorseBodyLeatherOverlay();

        @Nullable Resource<Image> equipmentHorseBodyNetherite();

        @Nullable Resource<Image> equipmentNautilusBodyCopper();

        @Nullable Resource<Image> equipmentNautilusBodyDiamond();

        @Nullable Resource<Image> equipmentNautilusBodyGold();

        @Nullable Resource<Image> equipmentNautilusBodyIron();

        @Nullable Resource<Image> equipmentNautilusBodyNetherite();

        @Nullable Resource<Image> equipmentNautilusSaddleSaddle();

        @Nullable Resource<Image> nautilusNautilus();

        @Nullable Resource<Image> nautilusNautilusBaby();

        @Nullable Resource<Image> nautilusZombieNautilus();

        @Nullable Resource<Image> nautilusZombieNautilusCoral();

        @Nullable Resource<Image> skeletonParched();

    }

    @ApiStatus.NonExtendable
    interface ImagesEnvironment {

        @Nullable Resource<Image> celestialEndFlash();

        @Nullable Resource<Image> celestialMoonFirstQuarter();

        @Nullable Resource<Image> celestialMoonFullMoon();

        @Nullable Resource<Image> celestialMoonNewMoon();

        @Nullable Resource<Image> celestialMoonThirdQuarter();

        @Nullable Resource<Image> celestialMoonWaningCrescent();

        @Nullable Resource<Image> celestialMoonWaningGibbous();

        @Nullable Resource<Image> celestialMoonWaxingCrescent();

        @Nullable Resource<Image> celestialMoonWaxingGibbous();

        @Nullable Resource<Image> celestialSun();

        @Nullable Resource<Image> clouds();

        @Nullable Resource<Image> endSky();

        @Nullable Resource<Image> rain();

        @Nullable Resource<Image> snow();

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

        @Nullable Resource<Image> spritesToastNowPlaying();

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
    interface ImagesItem extends Minecraft1219Platform.ImagesItem {

        @Nullable Resource<Image> camelHuskSpawnEgg();

        @Nullable Resource<Image> copperNautilusArmor();

        @Nullable Resource<Image> copperSpear();

        @Nullable Resource<Image> copperSpearInHand();

        @Nullable Resource<Image> diamondNautilusArmor();

        @Nullable Resource<Image> diamondSpear();

        @Nullable Resource<Image> diamondSpearInHand();

        @Nullable Resource<Image> goldenNautilusArmor();

        @Nullable Resource<Image> goldenSpear();

        @Nullable Resource<Image> goldenSpearInHand();

        @Nullable Resource<Image> ironNautilusArmor();

        @Nullable Resource<Image> ironSpear();

        @Nullable Resource<Image> ironSpearInHand();

        @Nullable Resource<Image> leatherHorseArmorOverlay();

        @Nullable Resource<Image> nautilusSpawnEgg();

        @Nullable Resource<Image> netheriteHorseArmor();

        @Nullable Resource<Image> netheriteNautilusArmor();

        @Nullable Resource<Image> netheriteSpear();

        @Nullable Resource<Image> netheriteSpearInHand();

        @Nullable Resource<Image> parchedSpawnEgg();

        @Nullable Resource<Image> stoneSpear();

        @Nullable Resource<Image> stoneSpearInHand();

        @Nullable Resource<Image> woodenSpear();

        @Nullable Resource<Image> woodenSpearInHand();

        @Nullable Resource<Image> zombieNautilusSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface ImagesMobEffect extends Minecraft1210Platform.ImagesMobEffect {

        @Nullable Resource<Image> breathOfTheNautilus();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1219Platform.ModelsItem {

        @Nullable Resource<Model> camelHuskSpawnEgg();

        @Nullable Resource<Model> copperNautilusArmor();

        @Nullable Resource<Model> copperSpear();

        @Nullable Resource<Model> copperSpearInHand();

        @Nullable Resource<Model> diamondNautilusArmor();

        @Nullable Resource<Model> diamondSpear();

        @Nullable Resource<Model> diamondSpearInHand();

        @Nullable Resource<Model> goldenNautilusArmor();

        @Nullable Resource<Model> goldenSpear();

        @Nullable Resource<Model> goldenSpearInHand();

        @Nullable Resource<Model> ironNautilusArmor();

        @Nullable Resource<Model> ironSpear();

        @Nullable Resource<Model> ironSpearInHand();

        @Nullable Resource<Model> nautilusSpawnEgg();

        @Nullable Resource<Model> netheriteHorseArmor();

        @Nullable Resource<Model> netheriteNautilusArmor();

        @Nullable Resource<Model> netheriteSpear();

        @Nullable Resource<Model> netheriteSpearInHand();

        @Nullable Resource<Model> parchedSpawnEgg();

        @Nullable Resource<Model> spearInHand();

        @Nullable Resource<Model> stoneSpear();

        @Nullable Resource<Model> stoneSpearInHand();

        @Nullable Resource<Model> woodenSpear();

        @Nullable Resource<Model> woodenSpearInHand();

        @Nullable Resource<Model> zombieNautilusSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1219Platform.BlockTags {

        @NotNull Feature.Tag canGlideThrough();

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

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeFood();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag bookCloningTarget();

        @NotNull Feature.Tag bookshelfBooks();

        @NotNull Feature.Tag breaksDecoratedPots();

        @NotNull Feature.Tag brewingFuel();

        @NotNull Feature.Tag bundles();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelFood();

        @NotNull Feature.Tag camelHuskFood();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag catFood();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag chestArmor();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag chickenFood();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag copperToolMaterials();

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

        @NotNull Feature.Tag eggs();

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

        @NotNull Feature.Tag enchantableLunge();

        @NotNull Feature.Tag enchantableMace();

        @NotNull Feature.Tag enchantableMeleeWeapon();

        @NotNull Feature.Tag enchantableMining();

        @NotNull Feature.Tag enchantableMiningLoot();

        @NotNull Feature.Tag enchantableSharpWeapon();

        @NotNull Feature.Tag enchantableSweeping();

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

        @NotNull Feature.Tag furnaceMinecartFuel();

        @NotNull Feature.Tag gazeDisguiseEquipment();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag goldToolMaterials();

        @NotNull Feature.Tag hangingSigns();

        @NotNull Feature.Tag happyGhastFood();

        @NotNull Feature.Tag happyGhastTemptItems();

        @NotNull Feature.Tag harnesses();

        @NotNull Feature.Tag headArmor();

        @NotNull Feature.Tag hoes();

        @NotNull Feature.Tag hoglinFood();

        @NotNull Feature.Tag horseFood();

        @NotNull Feature.Tag horseTemptItems();

        @NotNull Feature.Tag ignoredByPiglinBabies();

        @NotNull Feature.Tag ironOres();

        @NotNull Feature.Tag ironToolMaterials();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag legArmor();

        @NotNull Feature.Tag lightningRods();

        @NotNull Feature.Tag llamaFood();

        @NotNull Feature.Tag llamaTemptItems();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mapInvisibilityEquipment();

        @NotNull Feature.Tag meat();

        @NotNull Feature.Tag nautilusBucketFood();

        @NotNull Feature.Tag nautilusFood();

        @NotNull Feature.Tag nautilusTamingItems();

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

        @NotNull Feature.Tag repairsCopperArmor();

        @NotNull Feature.Tag repairsDiamondArmor();

        @NotNull Feature.Tag repairsGoldArmor();

        @NotNull Feature.Tag repairsIronArmor();

        @NotNull Feature.Tag repairsLeatherArmor();

        @NotNull Feature.Tag repairsNetheriteArmor();

        @NotNull Feature.Tag repairsTurtleHelmet();

        @NotNull Feature.Tag repairsWolfArmor();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag shearableFromCopperGolem();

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

        @NotNull Feature.Tag spears();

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

        @NotNull Feature.Tag woodenShelves();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenToolMaterials();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

        @NotNull Feature.Tag zombieHorseFood();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft1219Platform.EntityTags {

        @NotNull Feature.Tag burnInDaylight();

        @NotNull Feature.Tag canFloatWhileRidden();

        @NotNull Feature.Tag canWearNautilusArmor();

        @NotNull Feature.Tag nautilusHostiles();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags {

        @NotNull Feature.Tag allowsSurfaceSlimeSpawns();

        @NotNull Feature.Tag allowsTropicalFishSpawnsAtAnyHeight();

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

        @NotNull Feature.Tag hasStructureTrailRuins();

        @NotNull Feature.Tag hasStructureTrialChambers();

        @NotNull Feature.Tag hasStructureVillageDesert();

        @NotNull Feature.Tag hasStructureVillagePlains();

        @NotNull Feature.Tag hasStructureVillageSavanna();

        @NotNull Feature.Tag hasStructureVillageSnowy();

        @NotNull Feature.Tag hasStructureVillageTaiga();

        @NotNull Feature.Tag hasStructureWoodlandMansion();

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

        @NotNull Feature.Tag polarBearsSpawnOnAlternateBlocks();

        @NotNull Feature.Tag producesCoralsFromBonemeal();

        @NotNull Feature.Tag reduceWaterAmbientSpawns();

        @NotNull Feature.Tag requiredOceanMonumentSurrounding();

        @NotNull Feature.Tag spawnsColdVariantFarmAnimals();

        @NotNull Feature.Tag spawnsColdVariantFrogs();

        @NotNull Feature.Tag spawnsCoralVariantZombieNautilus();

        @NotNull Feature.Tag spawnsGoldRabbits();

        @NotNull Feature.Tag spawnsSnowFoxes();

        @NotNull Feature.Tag spawnsWarmVariantFarmAnimals();

        @NotNull Feature.Tag spawnsWarmVariantFrogs();

        @NotNull Feature.Tag spawnsWhiteRabbits();

        @NotNull Feature.Tag strongholdBiasedTo();

        @NotNull Feature.Tag waterOnMapOutlines();

        @NotNull Feature.Tag withoutWanderingTraderSpawns();

        @NotNull Feature.Tag withoutZombieSieges();

    }

    @ApiStatus.NonExtendable
    interface RenderLayers {

        @Nullable Key<Key.RenderLayer> cutout();

        @Nullable Key<Key.RenderLayer> solid();

        @Nullable Key<Key.RenderLayer> translucent();

        @Nullable Key<Key.RenderLayer> tripwire();

    }

}
