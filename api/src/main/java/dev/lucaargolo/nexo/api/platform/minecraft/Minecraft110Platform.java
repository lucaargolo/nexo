package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft110Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft100Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft100Platform.ItemCategories itemCategories();

    @NotNull Minecraft100Platform.Entities entities();

    @NotNull Minecraft100Platform.Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft100Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft100Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Fonts fonts();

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

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft100Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft100Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft100Platform.Signals signals();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Items extends Minecraft100Platform.Items {

        @NotNull Feature.Identity<ItemBase> blazeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> chickenSpawnEgg();

        @NotNull Feature.Identity<ItemBase> cowSpawnEgg();

        @NotNull Feature.Identity<ItemBase> creeperSpawnEgg();

        @NotNull Feature.Identity<ItemBase> endermanSpawnEgg();

        @NotNull Feature.Identity<ItemBase> ghastSpawnEgg();

        @NotNull Feature.Identity<ItemBase> magmaCubeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg();

        @NotNull Feature.Identity<ItemBase> pigSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sheepSpawnEgg();

        @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg();

        @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg();

        @NotNull Feature.Identity<ItemBase> slimeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> spiderSpawnEgg();

        @NotNull Feature.Identity<ItemBase> squidSpawnEgg();

        @NotNull Feature.Identity<ItemBase> villagerSpawnEgg();

        @NotNull Feature.Identity<ItemBase> wolfSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombieSpawnEgg();

        @NotNull Feature.Identity<ItemBase> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft100Platform.Loots {

        @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft100Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> beach();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft100Platform.Images {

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

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft100Platform.Models {

        @Nullable Resource<Model> itemBlazeSpawnEgg();

        @Nullable Resource<Model> itemCaveSpiderSpawnEgg();

        @Nullable Resource<Model> itemChickenSpawnEgg();

        @Nullable Resource<Model> itemCowSpawnEgg();

        @Nullable Resource<Model> itemCreeperSpawnEgg();

        @Nullable Resource<Model> itemEndermanSpawnEgg();

        @Nullable Resource<Model> itemGhastSpawnEgg();

        @Nullable Resource<Model> itemMagmaCubeSpawnEgg();

        @Nullable Resource<Model> itemMooshroomSpawnEgg();

        @Nullable Resource<Model> itemPigSpawnEgg();

        @Nullable Resource<Model> itemSheepSpawnEgg();

        @Nullable Resource<Model> itemSilverfishSpawnEgg();

        @Nullable Resource<Model> itemSkeletonSpawnEgg();

        @Nullable Resource<Model> itemSlimeSpawnEgg();

        @Nullable Resource<Model> itemSpiderSpawnEgg();

        @Nullable Resource<Model> itemSquidSpawnEgg();

        @Nullable Resource<Model> itemVillagerSpawnEgg();

        @Nullable Resource<Model> itemWolfSpawnEgg();

        @Nullable Resource<Model> itemZombieSpawnEgg();

        @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Fonts extends Minecraft100Platform.Fonts {

        @Nullable Resource<Font> uniform();

    }

    @ApiStatus.NonExtendable
    interface Languages {

        @Nullable Resource<Language> afZa();

        @Nullable Resource<Language> arSa();

        @Nullable Resource<Language> bgBg();

        @Nullable Resource<Language> caEs();

        @Nullable Resource<Language> csCz();

        @Nullable Resource<Language> cyGb();

        @Nullable Resource<Language> daDk();

        @Nullable Resource<Language> deDe();

        @Nullable Resource<Language> elGr();

        @Nullable Resource<Language> enCa();

        @Nullable Resource<Language> enGb();

        @Nullable Resource<Language> enPt();

        @Nullable Resource<Language> enUs();

        @Nullable Resource<Language> esAr();

        @Nullable Resource<Language> esEs();

        @Nullable Resource<Language> esMx();

        @Nullable Resource<Language> esUy();

        @Nullable Resource<Language> esVe();

        @Nullable Resource<Language> etEe();

        @Nullable Resource<Language> euEs();

        @Nullable Resource<Language> fiFi();

        @Nullable Resource<Language> frCa();

        @Nullable Resource<Language> frFr();

        @Nullable Resource<Language> glEs();

        @Nullable Resource<Language> heIl();

        @Nullable Resource<Language> hrHr();

        @Nullable Resource<Language> huHu();

        @Nullable Resource<Language> isIs();

        @Nullable Resource<Language> itIt();

        @Nullable Resource<Language> jaJp();

        @Nullable Resource<Language> kaGe();

        @Nullable Resource<Language> koKr();

        @Nullable Resource<Language> kyKg();

        @Nullable Resource<Language> ltLt();

        @Nullable Resource<Language> lvLv();

        @Nullable Resource<Language> miNz();

        @Nullable Resource<Language> nbNo();

        @Nullable Resource<Language> nlNl();

        @Nullable Resource<Language> nnNo();

        @Nullable Resource<Language> plPl();

        @Nullable Resource<Language> ptBr();

        @Nullable Resource<Language> ptPt();

        @Nullable Resource<Language> qyaAa();

        @Nullable Resource<Language> roRo();

        @Nullable Resource<Language> ruRu();

        @Nullable Resource<Language> skSk();

        @Nullable Resource<Language> slSi();

        @Nullable Resource<Language> srSp();

        @Nullable Resource<Language> svSe();

        @Nullable Resource<Language> thTh();

        @Nullable Resource<Language> tlhAa();

        @Nullable Resource<Language> trTr();

        @Nullable Resource<Language> ukUa();

        @Nullable Resource<Language> viVn();

        @Nullable Resource<Language> zhCn();

        @Nullable Resource<Language> zhTw();

    }

}
