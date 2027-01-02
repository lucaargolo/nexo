package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft150Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Minecraft146Platform.Sounds sounds();

    @NotNull Minecraft146Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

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

    @NotNull Minecraft142Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft142Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Signals signals();

    @NotNull Minecraft146Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft146Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> activatorRail();

        @NotNull Feature.Identity<BlockBase> daylightDetector();

        @NotNull Feature.Identity<BlockBase> dropper();

        @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> hopper();

        @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<BlockBase> netherQuartzOre();

        @NotNull Feature.Identity<BlockBase> quartzBlock();

        @NotNull Feature.Identity<BlockBase> quartzSlab();

        @NotNull Feature.Identity<BlockBase> quartzStairs();

        @NotNull Feature.Identity<BlockBase> redstoneBlock();

        @NotNull Feature.Identity<BlockBase> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft146Platform.Items {

        @NotNull Feature.Identity<ItemBase> activatorRail();

        @NotNull Feature.Identity<ItemBase> comparator();

        @NotNull Feature.Identity<ItemBase> daylightDetector();

        @NotNull Feature.Identity<ItemBase> dropper();

        @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> hopper();

        @NotNull Feature.Identity<ItemBase> hopperMinecart();

        @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> netherBrick();

        @NotNull Feature.Identity<ItemBase> netherQuartzOre();

        @NotNull Feature.Identity<ItemBase> quartz();

        @NotNull Feature.Identity<ItemBase> quartzBlock();

        @NotNull Feature.Identity<ItemBase> quartzSlab();

        @NotNull Feature.Identity<ItemBase> quartzStairs();

        @NotNull Feature.Identity<ItemBase> redstoneBlock();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> trappedChest();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft146Platform.Entities {

        @NotNull Feature.Identity<EntityBase> chestMinecart();

        @NotNull Feature.Identity<EntityBase> furnaceMinecart();

        @NotNull Feature.Identity<EntityBase> hopperMinecart();

        @NotNull Feature.Identity<EntityBase> spawnerMinecart();

        @NotNull Feature.Identity<EntityBase> tntMinecart();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft146Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksActivatorRail();

        @NotNull Feature.Identity<LootBase> blocksDaylightDetector();

        @NotNull Feature.Identity<LootBase> blocksDropper();

        @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksHopper();

        @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre();

        @NotNull Feature.Identity<LootBase> blocksQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksQuartzSlab();

        @NotNull Feature.Identity<LootBase> blocksQuartzStairs();

        @NotNull Feature.Identity<LootBase> blocksRedstoneBlock();

        @NotNull Feature.Identity<LootBase> blocksTrappedChest();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft144Platform.Commands {

        @NotNull Feature.Identity<CommandBase> effect();

        @NotNull Feature.Identity<CommandBase> scoreboard();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> achievementBg();

        @Nullable Resource<Image> achievementIcons();

        @Nullable Resource<Image> armorChain1();

        @Nullable Resource<Image> armorChain2();

        @Nullable Resource<Image> armorCloth1();

        @Nullable Resource<Image> armorCloth1B();

        @Nullable Resource<Image> armorCloth2();

        @Nullable Resource<Image> armorCloth2B();

        @Nullable Resource<Image> armorDiamond1();

        @Nullable Resource<Image> armorDiamond2();

        @Nullable Resource<Image> armorGold1();

        @Nullable Resource<Image> armorGold2();

        @Nullable Resource<Image> armorIron1();

        @Nullable Resource<Image> armorIron2();

        @Nullable Resource<Image> armorPower();

        @Nullable Resource<Image> armorWitherarmor();

        @Nullable Resource<Image> artKz();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentLightNormal();

        @Nullable Resource<Image> environmentMoon();

        @Nullable Resource<Image> environmentMoonPhases();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

        @Nullable Resource<Image> environmentSun();

        @Nullable Resource<Image> fontAlternate();

        @Nullable Resource<Image> fontDefault();

        @Nullable Resource<Image> fontGlyph00();

        @Nullable Resource<Image> fontGlyph01();

        @Nullable Resource<Image> fontGlyph02();

        @Nullable Resource<Image> fontGlyph03();

        @Nullable Resource<Image> fontGlyph04();

        @Nullable Resource<Image> fontGlyph05();

        @Nullable Resource<Image> fontGlyph06();

        @Nullable Resource<Image> fontGlyph07();

        @Nullable Resource<Image> fontGlyph09();

        @Nullable Resource<Image> fontGlyph0a();

        @Nullable Resource<Image> fontGlyph0b();

        @Nullable Resource<Image> fontGlyph0c();

        @Nullable Resource<Image> fontGlyph0d();

        @Nullable Resource<Image> fontGlyph0e();

        @Nullable Resource<Image> fontGlyph0f();

        @Nullable Resource<Image> fontGlyph10();

        @Nullable Resource<Image> fontGlyph11();

        @Nullable Resource<Image> fontGlyph12();

        @Nullable Resource<Image> fontGlyph13();

        @Nullable Resource<Image> fontGlyph14();

        @Nullable Resource<Image> fontGlyph15();

        @Nullable Resource<Image> fontGlyph16();

        @Nullable Resource<Image> fontGlyph17();

        @Nullable Resource<Image> fontGlyph18();

        @Nullable Resource<Image> fontGlyph19();

        @Nullable Resource<Image> fontGlyph1a();

        @Nullable Resource<Image> fontGlyph1b();

        @Nullable Resource<Image> fontGlyph1c();

        @Nullable Resource<Image> fontGlyph1d();

        @Nullable Resource<Image> fontGlyph1e();

        @Nullable Resource<Image> fontGlyph1f();

        @Nullable Resource<Image> fontGlyph20();

        @Nullable Resource<Image> fontGlyph21();

        @Nullable Resource<Image> fontGlyph22();

        @Nullable Resource<Image> fontGlyph23();

        @Nullable Resource<Image> fontGlyph24();

        @Nullable Resource<Image> fontGlyph25();

        @Nullable Resource<Image> fontGlyph26();

        @Nullable Resource<Image> fontGlyph27();

        @Nullable Resource<Image> fontGlyph28();

        @Nullable Resource<Image> fontGlyph29();

        @Nullable Resource<Image> fontGlyph2a();

        @Nullable Resource<Image> fontGlyph2b();

        @Nullable Resource<Image> fontGlyph2c();

        @Nullable Resource<Image> fontGlyph2d();

        @Nullable Resource<Image> fontGlyph2e();

        @Nullable Resource<Image> fontGlyph2f();

        @Nullable Resource<Image> fontGlyph30();

        @Nullable Resource<Image> fontGlyph31();

        @Nullable Resource<Image> fontGlyph32();

        @Nullable Resource<Image> fontGlyph33();

        @Nullable Resource<Image> fontGlyph34();

        @Nullable Resource<Image> fontGlyph35();

        @Nullable Resource<Image> fontGlyph36();

        @Nullable Resource<Image> fontGlyph37();

        @Nullable Resource<Image> fontGlyph38();

        @Nullable Resource<Image> fontGlyph39();

        @Nullable Resource<Image> fontGlyph3a();

        @Nullable Resource<Image> fontGlyph3b();

        @Nullable Resource<Image> fontGlyph3c();

        @Nullable Resource<Image> fontGlyph3d();

        @Nullable Resource<Image> fontGlyph3e();

        @Nullable Resource<Image> fontGlyph3f();

        @Nullable Resource<Image> fontGlyph40();

        @Nullable Resource<Image> fontGlyph41();

        @Nullable Resource<Image> fontGlyph42();

        @Nullable Resource<Image> fontGlyph43();

        @Nullable Resource<Image> fontGlyph44();

        @Nullable Resource<Image> fontGlyph45();

        @Nullable Resource<Image> fontGlyph46();

        @Nullable Resource<Image> fontGlyph47();

        @Nullable Resource<Image> fontGlyph48();

        @Nullable Resource<Image> fontGlyph49();

        @Nullable Resource<Image> fontGlyph4a();

        @Nullable Resource<Image> fontGlyph4b();

        @Nullable Resource<Image> fontGlyph4c();

        @Nullable Resource<Image> fontGlyph4d();

        @Nullable Resource<Image> fontGlyph4e();

        @Nullable Resource<Image> fontGlyph4f();

        @Nullable Resource<Image> fontGlyph50();

        @Nullable Resource<Image> fontGlyph51();

        @Nullable Resource<Image> fontGlyph52();

        @Nullable Resource<Image> fontGlyph53();

        @Nullable Resource<Image> fontGlyph54();

        @Nullable Resource<Image> fontGlyph55();

        @Nullable Resource<Image> fontGlyph56();

        @Nullable Resource<Image> fontGlyph57();

        @Nullable Resource<Image> fontGlyph58();

        @Nullable Resource<Image> fontGlyph59();

        @Nullable Resource<Image> fontGlyph5a();

        @Nullable Resource<Image> fontGlyph5b();

        @Nullable Resource<Image> fontGlyph5c();

        @Nullable Resource<Image> fontGlyph5d();

        @Nullable Resource<Image> fontGlyph5e();

        @Nullable Resource<Image> fontGlyph5f();

        @Nullable Resource<Image> fontGlyph60();

        @Nullable Resource<Image> fontGlyph61();

        @Nullable Resource<Image> fontGlyph62();

        @Nullable Resource<Image> fontGlyph63();

        @Nullable Resource<Image> fontGlyph64();

        @Nullable Resource<Image> fontGlyph65();

        @Nullable Resource<Image> fontGlyph66();

        @Nullable Resource<Image> fontGlyph67();

        @Nullable Resource<Image> fontGlyph68();

        @Nullable Resource<Image> fontGlyph69();

        @Nullable Resource<Image> fontGlyph6a();

        @Nullable Resource<Image> fontGlyph6b();

        @Nullable Resource<Image> fontGlyph6c();

        @Nullable Resource<Image> fontGlyph6d();

        @Nullable Resource<Image> fontGlyph6e();

        @Nullable Resource<Image> fontGlyph6f();

        @Nullable Resource<Image> fontGlyph70();

        @Nullable Resource<Image> fontGlyph71();

        @Nullable Resource<Image> fontGlyph72();

        @Nullable Resource<Image> fontGlyph73();

        @Nullable Resource<Image> fontGlyph74();

        @Nullable Resource<Image> fontGlyph75();

        @Nullable Resource<Image> fontGlyph76();

        @Nullable Resource<Image> fontGlyph77();

        @Nullable Resource<Image> fontGlyph78();

        @Nullable Resource<Image> fontGlyph79();

        @Nullable Resource<Image> fontGlyph7a();

        @Nullable Resource<Image> fontGlyph7b();

        @Nullable Resource<Image> fontGlyph7c();

        @Nullable Resource<Image> fontGlyph7d();

        @Nullable Resource<Image> fontGlyph7e();

        @Nullable Resource<Image> fontGlyph7f();

        @Nullable Resource<Image> fontGlyph80();

        @Nullable Resource<Image> fontGlyph81();

        @Nullable Resource<Image> fontGlyph82();

        @Nullable Resource<Image> fontGlyph83();

        @Nullable Resource<Image> fontGlyph84();

        @Nullable Resource<Image> fontGlyph85();

        @Nullable Resource<Image> fontGlyph86();

        @Nullable Resource<Image> fontGlyph87();

        @Nullable Resource<Image> fontGlyph88();

        @Nullable Resource<Image> fontGlyph89();

        @Nullable Resource<Image> fontGlyph8a();

        @Nullable Resource<Image> fontGlyph8b();

        @Nullable Resource<Image> fontGlyph8c();

        @Nullable Resource<Image> fontGlyph8d();

        @Nullable Resource<Image> fontGlyph8e();

        @Nullable Resource<Image> fontGlyph8f();

        @Nullable Resource<Image> fontGlyph90();

        @Nullable Resource<Image> fontGlyph91();

        @Nullable Resource<Image> fontGlyph92();

        @Nullable Resource<Image> fontGlyph93();

        @Nullable Resource<Image> fontGlyph94();

        @Nullable Resource<Image> fontGlyph95();

        @Nullable Resource<Image> fontGlyph96();

        @Nullable Resource<Image> fontGlyph97();

        @Nullable Resource<Image> fontGlyph98();

        @Nullable Resource<Image> fontGlyph99();

        @Nullable Resource<Image> fontGlyph9a();

        @Nullable Resource<Image> fontGlyph9b();

        @Nullable Resource<Image> fontGlyph9c();

        @Nullable Resource<Image> fontGlyph9d();

        @Nullable Resource<Image> fontGlyph9e();

        @Nullable Resource<Image> fontGlyph9f();

        @Nullable Resource<Image> fontGlyphA0();

        @Nullable Resource<Image> fontGlyphA1();

        @Nullable Resource<Image> fontGlyphA2();

        @Nullable Resource<Image> fontGlyphA3();

        @Nullable Resource<Image> fontGlyphA4();

        @Nullable Resource<Image> fontGlyphA5();

        @Nullable Resource<Image> fontGlyphA6();

        @Nullable Resource<Image> fontGlyphA7();

        @Nullable Resource<Image> fontGlyphA8();

        @Nullable Resource<Image> fontGlyphA9();

        @Nullable Resource<Image> fontGlyphAa();

        @Nullable Resource<Image> fontGlyphAb();

        @Nullable Resource<Image> fontGlyphAc();

        @Nullable Resource<Image> fontGlyphAd();

        @Nullable Resource<Image> fontGlyphAe();

        @Nullable Resource<Image> fontGlyphAf();

        @Nullable Resource<Image> fontGlyphB0();

        @Nullable Resource<Image> fontGlyphB1();

        @Nullable Resource<Image> fontGlyphB2();

        @Nullable Resource<Image> fontGlyphB3();

        @Nullable Resource<Image> fontGlyphB4();

        @Nullable Resource<Image> fontGlyphB5();

        @Nullable Resource<Image> fontGlyphB6();

        @Nullable Resource<Image> fontGlyphB7();

        @Nullable Resource<Image> fontGlyphB8();

        @Nullable Resource<Image> fontGlyphB9();

        @Nullable Resource<Image> fontGlyphBa();

        @Nullable Resource<Image> fontGlyphBb();

        @Nullable Resource<Image> fontGlyphBc();

        @Nullable Resource<Image> fontGlyphBd();

        @Nullable Resource<Image> fontGlyphBe();

        @Nullable Resource<Image> fontGlyphBf();

        @Nullable Resource<Image> fontGlyphC0();

        @Nullable Resource<Image> fontGlyphC1();

        @Nullable Resource<Image> fontGlyphC2();

        @Nullable Resource<Image> fontGlyphC3();

        @Nullable Resource<Image> fontGlyphC4();

        @Nullable Resource<Image> fontGlyphC5();

        @Nullable Resource<Image> fontGlyphC6();

        @Nullable Resource<Image> fontGlyphC7();

        @Nullable Resource<Image> fontGlyphC8();

        @Nullable Resource<Image> fontGlyphC9();

        @Nullable Resource<Image> fontGlyphCa();

        @Nullable Resource<Image> fontGlyphCb();

        @Nullable Resource<Image> fontGlyphCc();

        @Nullable Resource<Image> fontGlyphCd();

        @Nullable Resource<Image> fontGlyphCe();

        @Nullable Resource<Image> fontGlyphCf();

        @Nullable Resource<Image> fontGlyphD0();

        @Nullable Resource<Image> fontGlyphD1();

        @Nullable Resource<Image> fontGlyphD2();

        @Nullable Resource<Image> fontGlyphD3();

        @Nullable Resource<Image> fontGlyphD4();

        @Nullable Resource<Image> fontGlyphD5();

        @Nullable Resource<Image> fontGlyphD6();

        @Nullable Resource<Image> fontGlyphD7();

        @Nullable Resource<Image> fontGlyphF9();

        @Nullable Resource<Image> fontGlyphFa();

        @Nullable Resource<Image> fontGlyphFb();

        @Nullable Resource<Image> fontGlyphFc();

        @Nullable Resource<Image> fontGlyphFd();

        @Nullable Resource<Image> fontGlyphFe();

        @Nullable Resource<Image> fontGlyphFf();

        @Nullable Resource<Image> guiAlchemy();

        @Nullable Resource<Image> guiAllitems();

        @Nullable Resource<Image> guiBackground();

        @Nullable Resource<Image> guiBeacon();

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiContainer();

        @Nullable Resource<Image> guiCrafting();

        @Nullable Resource<Image> guiCrashLogo();

        @Nullable Resource<Image> guiCreativeInvListItems();

        @Nullable Resource<Image> guiCreativeInvSearch();

        @Nullable Resource<Image> guiCreativeInvSurvivalInv();

        @Nullable Resource<Image> guiDemoBg();

        @Nullable Resource<Image> guiEnchant();

        @Nullable Resource<Image> guiFurnace();

        @Nullable Resource<Image> guiGui();

        @Nullable Resource<Image> guiHopper();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiInventory();

        @Nullable Resource<Image> guiParticles();

        @Nullable Resource<Image> guiRepair();

        @Nullable Resource<Image> guiSlot();

        @Nullable Resource<Image> guiTrading();

        @Nullable Resource<Image> guiTrap();

        @Nullable Resource<Image> guiUnknownPack();

        @Nullable Resource<Image> itemArrows();

        @Nullable Resource<Image> itemBoat();

        @Nullable Resource<Image> itemBook();

        @Nullable Resource<Image> itemCart();

        @Nullable Resource<Image> itemChest();

        @Nullable Resource<Image> itemChestsTrapLarge();

        @Nullable Resource<Image> itemChestsTrapSmall();

        @Nullable Resource<Image> itemDoor();

        @Nullable Resource<Image> itemEnderchest();

        @Nullable Resource<Image> itemLargechest();

        @Nullable Resource<Image> itemLargexmaschest();

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSkis();

        @Nullable Resource<Image> itemXmaschest();

        @Nullable Resource<Image> itemXporb();

        @Nullable Resource<Image> miscBeacon();

        @Nullable Resource<Image> miscBeam();

        @Nullable Resource<Image> miscDial();

        @Nullable Resource<Image> miscExplosion();

        @Nullable Resource<Image> miscFoliagecolor();

        @Nullable Resource<Image> miscFootprint();

        @Nullable Resource<Image> miscGlint();

        @Nullable Resource<Image> miscGrasscolor();

        @Nullable Resource<Image> miscMapbg();

        @Nullable Resource<Image> miscMapicons();

        @Nullable Resource<Image> miscParticlefield();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscTunnel();

        @Nullable Resource<Image> miscVignette();

        @Nullable Resource<Image> miscWater();

        @Nullable Resource<Image> miscWatercolor();

        @Nullable Resource<Image> mobBat();

        @Nullable Resource<Image> mobCatBlack();

        @Nullable Resource<Image> mobCatRed();

        @Nullable Resource<Image> mobCatSiamese();

        @Nullable Resource<Image> mobCavespider();

        @Nullable Resource<Image> mobChar();

        @Nullable Resource<Image> mobChicken();

        @Nullable Resource<Image> mobCow();

        @Nullable Resource<Image> mobCreeper();

        @Nullable Resource<Image> mobEnderdragonBeam();

        @Nullable Resource<Image> mobEnderdragonBody();

        @Nullable Resource<Image> mobEnderdragonCrystal();

        @Nullable Resource<Image> mobEnderdragonDragon();

        @Nullable Resource<Image> mobEnderdragonEnder();

        @Nullable Resource<Image> mobEnderdragonEnderEyes();

        @Nullable Resource<Image> mobEnderdragonShuffle();

        @Nullable Resource<Image> mobEnderman();

        @Nullable Resource<Image> mobEndermanEyes();

        @Nullable Resource<Image> mobFire();

        @Nullable Resource<Image> mobGhast();

        @Nullable Resource<Image> mobGhastFire();

        @Nullable Resource<Image> mobLava();

        @Nullable Resource<Image> mobOzelot();

        @Nullable Resource<Image> mobPig();

        @Nullable Resource<Image> mobPigman();

        @Nullable Resource<Image> mobPigzombie();

        @Nullable Resource<Image> mobRedcow();

        @Nullable Resource<Image> mobSaddle();

        @Nullable Resource<Image> mobSheep();

        @Nullable Resource<Image> mobSheepFur();

        @Nullable Resource<Image> mobSilverfish();

        @Nullable Resource<Image> mobSkeleton();

        @Nullable Resource<Image> mobSkeletonWither();

        @Nullable Resource<Image> mobSlime();

        @Nullable Resource<Image> mobSnowman();

        @Nullable Resource<Image> mobSpider();

        @Nullable Resource<Image> mobSpiderEyes();

        @Nullable Resource<Image> mobSquid();

        @Nullable Resource<Image> mobVillager();

        @Nullable Resource<Image> mobVillagerButcher();

        @Nullable Resource<Image> mobVillagerFarmer();

        @Nullable Resource<Image> mobVillagerLibrarian();

        @Nullable Resource<Image> mobVillagerPriest();

        @Nullable Resource<Image> mobVillagerSmith();

        @Nullable Resource<Image> mobVillagerVillager();

        @Nullable Resource<Image> mobVillagerWitch();

        @Nullable Resource<Image> mobVillagerGolem();

        @Nullable Resource<Image> mobWither();

        @Nullable Resource<Image> mobWitherInvul();

        @Nullable Resource<Image> mobWolf();

        @Nullable Resource<Image> mobWolfAngry();

        @Nullable Resource<Image> mobWolfCollar();

        @Nullable Resource<Image> mobWolfTame();

        @Nullable Resource<Image> mobZombie();

        @Nullable Resource<Image> mobZombieVillager();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> texturesBlocksActivatorrail();

        @Nullable Resource<Image> texturesBlocksActivatorrailPowered();

        @Nullable Resource<Image> texturesBlocksAnvilBase();

        @Nullable Resource<Image> texturesBlocksAnvilTop();

        @Nullable Resource<Image> texturesBlocksAnvilTopDamaged1();

        @Nullable Resource<Image> texturesBlocksAnvilTopDamaged2();

        @Nullable Resource<Image> texturesBlocksBeacon();

        @Nullable Resource<Image> texturesBlocksBedFeetEnd();

        @Nullable Resource<Image> texturesBlocksBedFeetSide();

        @Nullable Resource<Image> texturesBlocksBedFeetTop();

        @Nullable Resource<Image> texturesBlocksBedHeadEnd();

        @Nullable Resource<Image> texturesBlocksBedHeadSide();

        @Nullable Resource<Image> texturesBlocksBedHeadTop();

        @Nullable Resource<Image> texturesBlocksBedrock();

        @Nullable Resource<Image> texturesBlocksBlockdiamond();

        @Nullable Resource<Image> texturesBlocksBlockemerald();

        @Nullable Resource<Image> texturesBlocksBlockgold();

        @Nullable Resource<Image> texturesBlocksBlockiron();

        @Nullable Resource<Image> texturesBlocksBlocklapis();

        @Nullable Resource<Image> texturesBlocksBlockredstone();

        @Nullable Resource<Image> texturesBlocksBookshelf();

        @Nullable Resource<Image> texturesBlocksBrewingstand();

        @Nullable Resource<Image> texturesBlocksBrewingstandBase();

        @Nullable Resource<Image> texturesBlocksBrick();

        @Nullable Resource<Image> texturesBlocksCactusBottom();

        @Nullable Resource<Image> texturesBlocksCactusSide();

        @Nullable Resource<Image> texturesBlocksCactusTop();

        @Nullable Resource<Image> texturesBlocksCakeBottom();

        @Nullable Resource<Image> texturesBlocksCakeInner();

        @Nullable Resource<Image> texturesBlocksCakeSide();

        @Nullable Resource<Image> texturesBlocksCakeTop();

        @Nullable Resource<Image> texturesBlocksCarrots0();

        @Nullable Resource<Image> texturesBlocksCarrots1();

        @Nullable Resource<Image> texturesBlocksCarrots2();

        @Nullable Resource<Image> texturesBlocksCarrots3();

        @Nullable Resource<Image> texturesBlocksCauldronBottom();

        @Nullable Resource<Image> texturesBlocksCauldronInner();

        @Nullable Resource<Image> texturesBlocksCauldronSide();

        @Nullable Resource<Image> texturesBlocksCauldronTop();

        @Nullable Resource<Image> texturesBlocksClay();

        @Nullable Resource<Image> texturesBlocksCloth0();

        @Nullable Resource<Image> texturesBlocksCloth1();

        @Nullable Resource<Image> texturesBlocksCloth10();

        @Nullable Resource<Image> texturesBlocksCloth11();

        @Nullable Resource<Image> texturesBlocksCloth12();

        @Nullable Resource<Image> texturesBlocksCloth13();

        @Nullable Resource<Image> texturesBlocksCloth14();

        @Nullable Resource<Image> texturesBlocksCloth15();

        @Nullable Resource<Image> texturesBlocksCloth2();

        @Nullable Resource<Image> texturesBlocksCloth3();

        @Nullable Resource<Image> texturesBlocksCloth4();

        @Nullable Resource<Image> texturesBlocksCloth5();

        @Nullable Resource<Image> texturesBlocksCloth6();

        @Nullable Resource<Image> texturesBlocksCloth7();

        @Nullable Resource<Image> texturesBlocksCloth8();

        @Nullable Resource<Image> texturesBlocksCloth9();

        @Nullable Resource<Image> texturesBlocksCocoa0();

        @Nullable Resource<Image> texturesBlocksCocoa1();

        @Nullable Resource<Image> texturesBlocksCocoa2();

        @Nullable Resource<Image> texturesBlocksCommandblock();

        @Nullable Resource<Image> texturesBlocksComparator();

        @Nullable Resource<Image> texturesBlocksComparatorLit();

        @Nullable Resource<Image> texturesBlocksCrops0();

        @Nullable Resource<Image> texturesBlocksCrops1();

        @Nullable Resource<Image> texturesBlocksCrops2();

        @Nullable Resource<Image> texturesBlocksCrops3();

        @Nullable Resource<Image> texturesBlocksCrops4();

        @Nullable Resource<Image> texturesBlocksCrops5();

        @Nullable Resource<Image> texturesBlocksCrops6();

        @Nullable Resource<Image> texturesBlocksCrops7();

        @Nullable Resource<Image> texturesBlocksDaylightdetectorSide();

        @Nullable Resource<Image> texturesBlocksDaylightdetectorTop();

        @Nullable Resource<Image> texturesBlocksDeadbush();

        @Nullable Resource<Image> texturesBlocksDestroy0();

        @Nullable Resource<Image> texturesBlocksDestroy1();

        @Nullable Resource<Image> texturesBlocksDestroy2();

        @Nullable Resource<Image> texturesBlocksDestroy3();

        @Nullable Resource<Image> texturesBlocksDestroy4();

        @Nullable Resource<Image> texturesBlocksDestroy5();

        @Nullable Resource<Image> texturesBlocksDestroy6();

        @Nullable Resource<Image> texturesBlocksDestroy7();

        @Nullable Resource<Image> texturesBlocksDestroy8();

        @Nullable Resource<Image> texturesBlocksDestroy9();

        @Nullable Resource<Image> texturesBlocksDetectorrail();

        @Nullable Resource<Image> texturesBlocksDetectorrailOn();

        @Nullable Resource<Image> texturesBlocksDirt();

        @Nullable Resource<Image> texturesBlocksDispenserFront();

        @Nullable Resource<Image> texturesBlocksDispenserFrontVertical();

        @Nullable Resource<Image> texturesBlocksDoorironLower();

        @Nullable Resource<Image> texturesBlocksDoorironUpper();

        @Nullable Resource<Image> texturesBlocksDoorwoodLower();

        @Nullable Resource<Image> texturesBlocksDoorwoodUpper();

        @Nullable Resource<Image> texturesBlocksDragonegg();

        @Nullable Resource<Image> texturesBlocksDropperFront();

        @Nullable Resource<Image> texturesBlocksDropperFrontVertical();

        @Nullable Resource<Image> texturesBlocksEnchantmentBottom();

        @Nullable Resource<Image> texturesBlocksEnchantmentSide();

        @Nullable Resource<Image> texturesBlocksEnchantmentTop();

        @Nullable Resource<Image> texturesBlocksEndframeEye();

        @Nullable Resource<Image> texturesBlocksEndframeSide();

        @Nullable Resource<Image> texturesBlocksEndframeTop();

        @Nullable Resource<Image> texturesBlocksFarmlandDry();

        @Nullable Resource<Image> texturesBlocksFarmlandWet();

        @Nullable Resource<Image> texturesBlocksFenceiron();

        @Nullable Resource<Image> texturesBlocksFern();

        @Nullable Resource<Image> texturesBlocksFire0();

        @Nullable Resource<Image> texturesBlocksFire1();

        @Nullable Resource<Image> texturesBlocksFlower();

        @Nullable Resource<Image> texturesBlocksFlowerpot();

        @Nullable Resource<Image> texturesBlocksFurnaceFront();

        @Nullable Resource<Image> texturesBlocksFurnaceFrontLit();

        @Nullable Resource<Image> texturesBlocksFurnaceSide();

        @Nullable Resource<Image> texturesBlocksFurnaceTop();

        @Nullable Resource<Image> texturesBlocksGlass();

        @Nullable Resource<Image> texturesBlocksGoldenrail();

        @Nullable Resource<Image> texturesBlocksGoldenrailPowered();

        @Nullable Resource<Image> texturesBlocksGrassSide();

        @Nullable Resource<Image> texturesBlocksGrassSideOverlay();

        @Nullable Resource<Image> texturesBlocksGrassTop();

        @Nullable Resource<Image> texturesBlocksGravel();

        @Nullable Resource<Image> texturesBlocksHellrock();

        @Nullable Resource<Image> texturesBlocksHellsand();

        @Nullable Resource<Image> texturesBlocksHopper();

        @Nullable Resource<Image> texturesBlocksHopperInside();

        @Nullable Resource<Image> texturesBlocksHopperTop();

        @Nullable Resource<Image> texturesBlocksIce();

        @Nullable Resource<Image> texturesBlocksItemframeBack();

        @Nullable Resource<Image> texturesBlocksJukeboxTop();

        @Nullable Resource<Image> texturesBlocksLadder();

        @Nullable Resource<Image> texturesBlocksLava();

        @Nullable Resource<Image> texturesBlocksLavaFlow();

        @Nullable Resource<Image> texturesBlocksLeaves();

        @Nullable Resource<Image> texturesBlocksLeavesJungle();

        @Nullable Resource<Image> texturesBlocksLeavesJungleOpaque();

        @Nullable Resource<Image> texturesBlocksLeavesOpaque();

        @Nullable Resource<Image> texturesBlocksLeavesSpruce();

        @Nullable Resource<Image> texturesBlocksLeavesSpruceOpaque();

        @Nullable Resource<Image> texturesBlocksLever();

        @Nullable Resource<Image> texturesBlocksLightgem();

        @Nullable Resource<Image> texturesBlocksMelonSide();

        @Nullable Resource<Image> texturesBlocksMelonTop();

        @Nullable Resource<Image> texturesBlocksMobspawner();

        @Nullable Resource<Image> texturesBlocksMushroomBrown();

        @Nullable Resource<Image> texturesBlocksMushroomInside();

        @Nullable Resource<Image> texturesBlocksMushroomRed();

        @Nullable Resource<Image> texturesBlocksMushroomSkinBrown();

        @Nullable Resource<Image> texturesBlocksMushroomSkinRed();

        @Nullable Resource<Image> texturesBlocksMushroomSkinStem();

        @Nullable Resource<Image> texturesBlocksMusicblock();

        @Nullable Resource<Image> texturesBlocksMycelSide();

        @Nullable Resource<Image> texturesBlocksMycelTop();

        @Nullable Resource<Image> texturesBlocksNetherbrick();

        @Nullable Resource<Image> texturesBlocksNetherquartz();

        @Nullable Resource<Image> texturesBlocksNetherstalk0();

        @Nullable Resource<Image> texturesBlocksNetherstalk1();

        @Nullable Resource<Image> texturesBlocksNetherstalk2();

        @Nullable Resource<Image> texturesBlocksObsidian();

        @Nullable Resource<Image> texturesBlocksOrecoal();

        @Nullable Resource<Image> texturesBlocksOrediamond();

        @Nullable Resource<Image> texturesBlocksOreemerald();

        @Nullable Resource<Image> texturesBlocksOregold();

        @Nullable Resource<Image> texturesBlocksOreiron();

        @Nullable Resource<Image> texturesBlocksOrelapis();

        @Nullable Resource<Image> texturesBlocksOreredstone();

        @Nullable Resource<Image> texturesBlocksPistonBottom();

        @Nullable Resource<Image> texturesBlocksPistonInnerTop();

        @Nullable Resource<Image> texturesBlocksPistonSide();

        @Nullable Resource<Image> texturesBlocksPistonTop();

        @Nullable Resource<Image> texturesBlocksPistonTopSticky();

        @Nullable Resource<Image> texturesBlocksPortal();

        @Nullable Resource<Image> texturesBlocksPotatoes0();

        @Nullable Resource<Image> texturesBlocksPotatoes1();

        @Nullable Resource<Image> texturesBlocksPotatoes2();

        @Nullable Resource<Image> texturesBlocksPotatoes3();

        @Nullable Resource<Image> texturesBlocksPumpkinFace();

        @Nullable Resource<Image> texturesBlocksPumpkinJack();

        @Nullable Resource<Image> texturesBlocksPumpkinSide();

        @Nullable Resource<Image> texturesBlocksPumpkinTop();

        @Nullable Resource<Image> texturesBlocksQuartzblockBottom();

        @Nullable Resource<Image> texturesBlocksQuartzblockChiseled();

        @Nullable Resource<Image> texturesBlocksQuartzblockChiseledTop();

        @Nullable Resource<Image> texturesBlocksQuartzblockLines();

        @Nullable Resource<Image> texturesBlocksQuartzblockLinesTop();

        @Nullable Resource<Image> texturesBlocksQuartzblockSide();

        @Nullable Resource<Image> texturesBlocksQuartzblockTop();

        @Nullable Resource<Image> texturesBlocksRail();

        @Nullable Resource<Image> texturesBlocksRailTurn();

        @Nullable Resource<Image> texturesBlocksRedstonedustCross();

        @Nullable Resource<Image> texturesBlocksRedstonedustCrossOverlay();

        @Nullable Resource<Image> texturesBlocksRedstonedustLine();

        @Nullable Resource<Image> texturesBlocksRedstonedustLineOverlay();

        @Nullable Resource<Image> texturesBlocksRedstonelight();

        @Nullable Resource<Image> texturesBlocksRedstonelightLit();

        @Nullable Resource<Image> texturesBlocksRedtorch();

        @Nullable Resource<Image> texturesBlocksRedtorchLit();

        @Nullable Resource<Image> texturesBlocksReeds();

        @Nullable Resource<Image> texturesBlocksRepeater();

        @Nullable Resource<Image> texturesBlocksRepeaterLit();

        @Nullable Resource<Image> texturesBlocksRose();

        @Nullable Resource<Image> texturesBlocksSand();

        @Nullable Resource<Image> texturesBlocksSandstoneBottom();

        @Nullable Resource<Image> texturesBlocksSandstoneCarved();

        @Nullable Resource<Image> texturesBlocksSandstoneSide();

        @Nullable Resource<Image> texturesBlocksSandstoneSmooth();

        @Nullable Resource<Image> texturesBlocksSandstoneTop();

        @Nullable Resource<Image> texturesBlocksSapling();

        @Nullable Resource<Image> texturesBlocksSaplingBirch();

        @Nullable Resource<Image> texturesBlocksSaplingJungle();

        @Nullable Resource<Image> texturesBlocksSaplingSpruce();

        @Nullable Resource<Image> texturesBlocksSnow();

        @Nullable Resource<Image> texturesBlocksSnowSide();

        @Nullable Resource<Image> texturesBlocksSponge();

        @Nullable Resource<Image> texturesBlocksStemBent();

        @Nullable Resource<Image> texturesBlocksStemStraight();

        @Nullable Resource<Image> texturesBlocksStone();

        @Nullable Resource<Image> texturesBlocksStonebrick();

        @Nullable Resource<Image> texturesBlocksStonebricksmooth();

        @Nullable Resource<Image> texturesBlocksStonebricksmoothCarved();

        @Nullable Resource<Image> texturesBlocksStonebricksmoothCracked();

        @Nullable Resource<Image> texturesBlocksStonebricksmoothMossy();

        @Nullable Resource<Image> texturesBlocksStonemoss();

        @Nullable Resource<Image> texturesBlocksStoneslabSide();

        @Nullable Resource<Image> texturesBlocksStoneslabTop();

        @Nullable Resource<Image> texturesBlocksTallgrass();

        @Nullable Resource<Image> texturesBlocksThinglassTop();

        @Nullable Resource<Image> texturesBlocksTntBottom();

        @Nullable Resource<Image> texturesBlocksTntSide();

        @Nullable Resource<Image> texturesBlocksTntTop();

        @Nullable Resource<Image> texturesBlocksTorch();

        @Nullable Resource<Image> texturesBlocksTrapdoor();

        @Nullable Resource<Image> texturesBlocksTreeBirch();

        @Nullable Resource<Image> texturesBlocksTreeJungle();

        @Nullable Resource<Image> texturesBlocksTreeSide();

        @Nullable Resource<Image> texturesBlocksTreeSpruce();

        @Nullable Resource<Image> texturesBlocksTreeTop();

        @Nullable Resource<Image> texturesBlocksTripwire();

        @Nullable Resource<Image> texturesBlocksTripwiresource();

        @Nullable Resource<Image> texturesBlocksVine();

        @Nullable Resource<Image> texturesBlocksWater();

        @Nullable Resource<Image> texturesBlocksWaterFlow();

        @Nullable Resource<Image> texturesBlocksWaterlily();

        @Nullable Resource<Image> texturesBlocksWeb();

        @Nullable Resource<Image> texturesBlocksWhitestone();

        @Nullable Resource<Image> texturesBlocksWood();

        @Nullable Resource<Image> texturesBlocksWoodBirch();

        @Nullable Resource<Image> texturesBlocksWoodJungle();

        @Nullable Resource<Image> texturesBlocksWoodSpruce();

        @Nullable Resource<Image> texturesBlocksWorkbenchFront();

        @Nullable Resource<Image> texturesBlocksWorkbenchSide();

        @Nullable Resource<Image> texturesBlocksWorkbenchTop();

        @Nullable Resource<Image> texturesItemsApple();

        @Nullable Resource<Image> texturesItemsApplegold();

        @Nullable Resource<Image> texturesItemsArrow();

        @Nullable Resource<Image> texturesItemsBed();

        @Nullable Resource<Image> texturesItemsBeefcooked();

        @Nullable Resource<Image> texturesItemsBeefraw();

        @Nullable Resource<Image> texturesItemsBlazepowder();

        @Nullable Resource<Image> texturesItemsBlazerod();

        @Nullable Resource<Image> texturesItemsBoat();

        @Nullable Resource<Image> texturesItemsBone();

        @Nullable Resource<Image> texturesItemsBook();

        @Nullable Resource<Image> texturesItemsBootschain();

        @Nullable Resource<Image> texturesItemsBootscloth();

        @Nullable Resource<Image> texturesItemsBootsclothOverlay();

        @Nullable Resource<Image> texturesItemsBootsdiamond();

        @Nullable Resource<Image> texturesItemsBootsgold();

        @Nullable Resource<Image> texturesItemsBootsiron();

        @Nullable Resource<Image> texturesItemsBow();

        @Nullable Resource<Image> texturesItemsBowPull0();

        @Nullable Resource<Image> texturesItemsBowPull1();

        @Nullable Resource<Image> texturesItemsBowPull2();

        @Nullable Resource<Image> texturesItemsBowl();

        @Nullable Resource<Image> texturesItemsBread();

        @Nullable Resource<Image> texturesItemsBrewingstand();

        @Nullable Resource<Image> texturesItemsBrick();

        @Nullable Resource<Image> texturesItemsBucket();

        @Nullable Resource<Image> texturesItemsBucketlava();

        @Nullable Resource<Image> texturesItemsBucketwater();

        @Nullable Resource<Image> texturesItemsCake();

        @Nullable Resource<Image> texturesItemsCarrotgolden();

        @Nullable Resource<Image> texturesItemsCarrotonastick();

        @Nullable Resource<Image> texturesItemsCarrots();

        @Nullable Resource<Image> texturesItemsCauldron();

        @Nullable Resource<Image> texturesItemsChestplatechain();

        @Nullable Resource<Image> texturesItemsChestplatecloth();

        @Nullable Resource<Image> texturesItemsChestplateclothOverlay();

        @Nullable Resource<Image> texturesItemsChestplatediamond();

        @Nullable Resource<Image> texturesItemsChestplategold();

        @Nullable Resource<Image> texturesItemsChestplateiron();

        @Nullable Resource<Image> texturesItemsChickencooked();

        @Nullable Resource<Image> texturesItemsChickenraw();

        @Nullable Resource<Image> texturesItemsClay();

        @Nullable Resource<Image> texturesItemsClock();

        @Nullable Resource<Image> texturesItemsCoal();

        @Nullable Resource<Image> texturesItemsComparator();

        @Nullable Resource<Image> texturesItemsCompass();

        @Nullable Resource<Image> texturesItemsCookie();

        @Nullable Resource<Image> texturesItemsDiamond();

        @Nullable Resource<Image> texturesItemsDiode();

        @Nullable Resource<Image> texturesItemsDooriron();

        @Nullable Resource<Image> texturesItemsDoorwood();

        @Nullable Resource<Image> texturesItemsDyepowderBlack();

        @Nullable Resource<Image> texturesItemsDyepowderBlue();

        @Nullable Resource<Image> texturesItemsDyepowderBrown();

        @Nullable Resource<Image> texturesItemsDyepowderCyan();

        @Nullable Resource<Image> texturesItemsDyepowderGray();

        @Nullable Resource<Image> texturesItemsDyepowderGreen();

        @Nullable Resource<Image> texturesItemsDyepowderLightblue();

        @Nullable Resource<Image> texturesItemsDyepowderLime();

        @Nullable Resource<Image> texturesItemsDyepowderMagenta();

        @Nullable Resource<Image> texturesItemsDyepowderOrange();

        @Nullable Resource<Image> texturesItemsDyepowderPink();

        @Nullable Resource<Image> texturesItemsDyepowderPurple();

        @Nullable Resource<Image> texturesItemsDyepowderRed();

        @Nullable Resource<Image> texturesItemsDyepowderSilver();

        @Nullable Resource<Image> texturesItemsDyepowderWhite();

        @Nullable Resource<Image> texturesItemsDyepowderYellow();

        @Nullable Resource<Image> texturesItemsEgg();

        @Nullable Resource<Image> texturesItemsEmerald();

        @Nullable Resource<Image> texturesItemsEmptymap();

        @Nullable Resource<Image> texturesItemsEnchantedbook();

        @Nullable Resource<Image> texturesItemsEnderpearl();

        @Nullable Resource<Image> texturesItemsExpbottle();

        @Nullable Resource<Image> texturesItemsEyeofender();

        @Nullable Resource<Image> texturesItemsFeather();

        @Nullable Resource<Image> texturesItemsFermentedspidereye();

        @Nullable Resource<Image> texturesItemsFireball();

        @Nullable Resource<Image> texturesItemsFireworks();

        @Nullable Resource<Image> texturesItemsFireworkscharge();

        @Nullable Resource<Image> texturesItemsFireworkschargeOverlay();

        @Nullable Resource<Image> texturesItemsFishcooked();

        @Nullable Resource<Image> texturesItemsFishingrod();

        @Nullable Resource<Image> texturesItemsFishingrodEmpty();

        @Nullable Resource<Image> texturesItemsFishraw();

        @Nullable Resource<Image> texturesItemsFlint();

        @Nullable Resource<Image> texturesItemsFlintandsteel();

        @Nullable Resource<Image> texturesItemsFlowerpot();

        @Nullable Resource<Image> texturesItemsFrame();

        @Nullable Resource<Image> texturesItemsGhasttear();

        @Nullable Resource<Image> texturesItemsGlassbottle();

        @Nullable Resource<Image> texturesItemsGoldnugget();

        @Nullable Resource<Image> texturesItemsHatchetdiamond();

        @Nullable Resource<Image> texturesItemsHatchetgold();

        @Nullable Resource<Image> texturesItemsHatchetiron();

        @Nullable Resource<Image> texturesItemsHatchetstone();

        @Nullable Resource<Image> texturesItemsHatchetwood();

        @Nullable Resource<Image> texturesItemsHelmetchain();

        @Nullable Resource<Image> texturesItemsHelmetcloth();

        @Nullable Resource<Image> texturesItemsHelmetclothOverlay();

        @Nullable Resource<Image> texturesItemsHelmetdiamond();

        @Nullable Resource<Image> texturesItemsHelmetgold();

        @Nullable Resource<Image> texturesItemsHelmetiron();

        @Nullable Resource<Image> texturesItemsHoediamond();

        @Nullable Resource<Image> texturesItemsHoegold();

        @Nullable Resource<Image> texturesItemsHoeiron();

        @Nullable Resource<Image> texturesItemsHoestone();

        @Nullable Resource<Image> texturesItemsHoewood();

        @Nullable Resource<Image> texturesItemsHopper();

        @Nullable Resource<Image> texturesItemsIngotgold();

        @Nullable Resource<Image> texturesItemsIngotiron();

        @Nullable Resource<Image> texturesItemsLeather();

        @Nullable Resource<Image> texturesItemsLeggingschain();

        @Nullable Resource<Image> texturesItemsLeggingscloth();

        @Nullable Resource<Image> texturesItemsLeggingsclothOverlay();

        @Nullable Resource<Image> texturesItemsLeggingsdiamond();

        @Nullable Resource<Image> texturesItemsLeggingsgold();

        @Nullable Resource<Image> texturesItemsLeggingsiron();

        @Nullable Resource<Image> texturesItemsMagmacream();

        @Nullable Resource<Image> texturesItemsMap();

        @Nullable Resource<Image> texturesItemsMelon();

        @Nullable Resource<Image> texturesItemsMilk();

        @Nullable Resource<Image> texturesItemsMinecart();

        @Nullable Resource<Image> texturesItemsMinecartchest();

        @Nullable Resource<Image> texturesItemsMinecartfurnace();

        @Nullable Resource<Image> texturesItemsMinecarthopper();

        @Nullable Resource<Image> texturesItemsMinecarttnt();

        @Nullable Resource<Image> texturesItemsMonsterplacer();

        @Nullable Resource<Image> texturesItemsMonsterplacerOverlay();

        @Nullable Resource<Image> texturesItemsMushroomstew();

        @Nullable Resource<Image> texturesItemsNetherbrick();

        @Nullable Resource<Image> texturesItemsNetherquartz();

        @Nullable Resource<Image> texturesItemsNetherstalkseeds();

        @Nullable Resource<Image> texturesItemsNetherstar();

        @Nullable Resource<Image> texturesItemsPainting();

        @Nullable Resource<Image> texturesItemsPaper();

        @Nullable Resource<Image> texturesItemsPickaxediamond();

        @Nullable Resource<Image> texturesItemsPickaxegold();

        @Nullable Resource<Image> texturesItemsPickaxeiron();

        @Nullable Resource<Image> texturesItemsPickaxestone();

        @Nullable Resource<Image> texturesItemsPickaxewood();

        @Nullable Resource<Image> texturesItemsPorkchopcooked();

        @Nullable Resource<Image> texturesItemsPorkchopraw();

        @Nullable Resource<Image> texturesItemsPotato();

        @Nullable Resource<Image> texturesItemsPotatobaked();

        @Nullable Resource<Image> texturesItemsPotatopoisonous();

        @Nullable Resource<Image> texturesItemsPotion();

        @Nullable Resource<Image> texturesItemsPotionContents();

        @Nullable Resource<Image> texturesItemsPotionSplash();

        @Nullable Resource<Image> texturesItemsPumpkinpie();

        @Nullable Resource<Image> texturesItemsQuiver();

        @Nullable Resource<Image> texturesItemsRecord11();

        @Nullable Resource<Image> texturesItemsRecord13();

        @Nullable Resource<Image> texturesItemsRecordBlocks();

        @Nullable Resource<Image> texturesItemsRecordCat();

        @Nullable Resource<Image> texturesItemsRecordChirp();

        @Nullable Resource<Image> texturesItemsRecordFar();

        @Nullable Resource<Image> texturesItemsRecordMall();

        @Nullable Resource<Image> texturesItemsRecordMellohi();

        @Nullable Resource<Image> texturesItemsRecordStal();

        @Nullable Resource<Image> texturesItemsRecordStrad();

        @Nullable Resource<Image> texturesItemsRecordWait();

        @Nullable Resource<Image> texturesItemsRecordWard();

        @Nullable Resource<Image> texturesItemsRedstone();

        @Nullable Resource<Image> texturesItemsReeds();

        @Nullable Resource<Image> texturesItemsRottenflesh();

        @Nullable Resource<Image> texturesItemsRuby();

        @Nullable Resource<Image> texturesItemsSaddle();

        @Nullable Resource<Image> texturesItemsSeeds();

        @Nullable Resource<Image> texturesItemsSeedsMelon();

        @Nullable Resource<Image> texturesItemsSeedsPumpkin();

        @Nullable Resource<Image> texturesItemsShears();

        @Nullable Resource<Image> texturesItemsShoveldiamond();

        @Nullable Resource<Image> texturesItemsShovelgold();

        @Nullable Resource<Image> texturesItemsShoveliron();

        @Nullable Resource<Image> texturesItemsShovelstone();

        @Nullable Resource<Image> texturesItemsShovelwood();

        @Nullable Resource<Image> texturesItemsSign();

        @Nullable Resource<Image> texturesItemsSkullChar();

        @Nullable Resource<Image> texturesItemsSkullCreeper();

        @Nullable Resource<Image> texturesItemsSkullSkeleton();

        @Nullable Resource<Image> texturesItemsSkullWither();

        @Nullable Resource<Image> texturesItemsSkullZombie();

        @Nullable Resource<Image> texturesItemsSlimeball();

        @Nullable Resource<Image> texturesItemsSlotEmptyBoots();

        @Nullable Resource<Image> texturesItemsSlotEmptyChestplate();

        @Nullable Resource<Image> texturesItemsSlotEmptyHelmet();

        @Nullable Resource<Image> texturesItemsSlotEmptyLeggings();

        @Nullable Resource<Image> texturesItemsSnowball();

        @Nullable Resource<Image> texturesItemsSpeckledmelon();

        @Nullable Resource<Image> texturesItemsSpidereye();

        @Nullable Resource<Image> texturesItemsStick();

        @Nullable Resource<Image> texturesItemsString();

        @Nullable Resource<Image> texturesItemsSugar();

        @Nullable Resource<Image> texturesItemsSulphur();

        @Nullable Resource<Image> texturesItemsSworddiamond();

        @Nullable Resource<Image> texturesItemsSwordgold();

        @Nullable Resource<Image> texturesItemsSwordiron();

        @Nullable Resource<Image> texturesItemsSwordstone();

        @Nullable Resource<Image> texturesItemsSwordwood();

        @Nullable Resource<Image> texturesItemsWheat();

        @Nullable Resource<Image> texturesItemsWritingbook();

        @Nullable Resource<Image> texturesItemsWrittenbook();

        @Nullable Resource<Image> texturesItemsYellowdust();

        @Nullable Resource<Image> titleBgPanorama0();

        @Nullable Resource<Image> titleBgPanorama1();

        @Nullable Resource<Image> titleBgPanorama2();

        @Nullable Resource<Image> titleBgPanorama3();

        @Nullable Resource<Image> titleBgPanorama4();

        @Nullable Resource<Image> titleBgPanorama5();

        @Nullable Resource<Image> titleBlack();

        @Nullable Resource<Image> titleMclogo();

        @Nullable Resource<Image> titleMojang();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft146Platform.Models {

        @Nullable Resource<Model> blockActivatorRail();

        @Nullable Resource<Model> blockDaylightDetector();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockHeavyWeightedPressurePlate();

        @Nullable Resource<Model> blockHopper();

        @Nullable Resource<Model> blockLightWeightedPressurePlate();

        @Nullable Resource<Model> blockNetherQuartzOre();

        @Nullable Resource<Model> blockQuartzBlock();

        @Nullable Resource<Model> blockQuartzSlab();

        @Nullable Resource<Model> blockQuartzStairs();

        @Nullable Resource<Model> blockRedstoneBlock();

        @Nullable Resource<Model> blockTrappedChest();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemComparator();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDropper();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemLightWeightedPressurePlate();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherQuartzOre();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemQuartzBlock();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRedstoneBlock();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTrappedChest();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft131Platform.Languages {

        @Nullable Resource<Language> kwGb();

        @Nullable Resource<Language> noNo();

    }

    @ApiStatus.NonExtendable
    interface Signals extends Minecraft100Platform.Signals {

        @Nullable Key<Key.Signal> analog();

    }

}
