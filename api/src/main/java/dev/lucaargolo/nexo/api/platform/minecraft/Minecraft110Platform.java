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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft100Platform.Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft100Platform.LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull Minecraft100Platform.LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull Minecraft100Platform.ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull Minecraft100Platform.ImagesEnvironment environment();

        @NotNull ImagesFont font();

        @NotNull Minecraft100Platform.ImagesGui gui();

        @NotNull Minecraft100Platform.ImagesItem item();

        @NotNull Minecraft100Platform.ImagesMisc misc();

        @NotNull Minecraft100Platform.ImagesMob mob();

        @NotNull Minecraft100Platform.ImagesTerrain terrain();

        @NotNull Minecraft100Platform.ImagesTitle title();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> terrain2();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft100Platform.ModelsBlock block();

        @NotNull ModelsItem item();

    }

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
    interface LootsChest extends Minecraft100Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> villageVillageWeaponsmith();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft100Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> beach();

    }

    @ApiStatus.NonExtendable
    interface ImagesFont extends Minecraft100Platform.ImagesFont {

        @Nullable Resource<Image> glyph00();

        @Nullable Resource<Image> glyph01();

        @Nullable Resource<Image> glyph02();

        @Nullable Resource<Image> glyph03();

        @Nullable Resource<Image> glyph04();

        @Nullable Resource<Image> glyph05();

        @Nullable Resource<Image> glyph06();

        @Nullable Resource<Image> glyph07();

        @Nullable Resource<Image> glyph09();

        @Nullable Resource<Image> glyph0a();

        @Nullable Resource<Image> glyph0b();

        @Nullable Resource<Image> glyph0c();

        @Nullable Resource<Image> glyph0d();

        @Nullable Resource<Image> glyph0e();

        @Nullable Resource<Image> glyph0f();

        @Nullable Resource<Image> glyph10();

        @Nullable Resource<Image> glyph11();

        @Nullable Resource<Image> glyph12();

        @Nullable Resource<Image> glyph13();

        @Nullable Resource<Image> glyph14();

        @Nullable Resource<Image> glyph15();

        @Nullable Resource<Image> glyph16();

        @Nullable Resource<Image> glyph17();

        @Nullable Resource<Image> glyph18();

        @Nullable Resource<Image> glyph19();

        @Nullable Resource<Image> glyph1a();

        @Nullable Resource<Image> glyph1b();

        @Nullable Resource<Image> glyph1c();

        @Nullable Resource<Image> glyph1d();

        @Nullable Resource<Image> glyph1e();

        @Nullable Resource<Image> glyph1f();

        @Nullable Resource<Image> glyph20();

        @Nullable Resource<Image> glyph21();

        @Nullable Resource<Image> glyph22();

        @Nullable Resource<Image> glyph23();

        @Nullable Resource<Image> glyph24();

        @Nullable Resource<Image> glyph25();

        @Nullable Resource<Image> glyph26();

        @Nullable Resource<Image> glyph27();

        @Nullable Resource<Image> glyph28();

        @Nullable Resource<Image> glyph29();

        @Nullable Resource<Image> glyph2a();

        @Nullable Resource<Image> glyph2b();

        @Nullable Resource<Image> glyph2c();

        @Nullable Resource<Image> glyph2d();

        @Nullable Resource<Image> glyph2e();

        @Nullable Resource<Image> glyph2f();

        @Nullable Resource<Image> glyph30();

        @Nullable Resource<Image> glyph31();

        @Nullable Resource<Image> glyph32();

        @Nullable Resource<Image> glyph33();

        @Nullable Resource<Image> glyph34();

        @Nullable Resource<Image> glyph35();

        @Nullable Resource<Image> glyph36();

        @Nullable Resource<Image> glyph37();

        @Nullable Resource<Image> glyph38();

        @Nullable Resource<Image> glyph39();

        @Nullable Resource<Image> glyph3a();

        @Nullable Resource<Image> glyph3b();

        @Nullable Resource<Image> glyph3c();

        @Nullable Resource<Image> glyph3d();

        @Nullable Resource<Image> glyph3e();

        @Nullable Resource<Image> glyph3f();

        @Nullable Resource<Image> glyph40();

        @Nullable Resource<Image> glyph41();

        @Nullable Resource<Image> glyph42();

        @Nullable Resource<Image> glyph43();

        @Nullable Resource<Image> glyph44();

        @Nullable Resource<Image> glyph45();

        @Nullable Resource<Image> glyph46();

        @Nullable Resource<Image> glyph47();

        @Nullable Resource<Image> glyph48();

        @Nullable Resource<Image> glyph49();

        @Nullable Resource<Image> glyph4a();

        @Nullable Resource<Image> glyph4b();

        @Nullable Resource<Image> glyph4c();

        @Nullable Resource<Image> glyph4d();

        @Nullable Resource<Image> glyph4e();

        @Nullable Resource<Image> glyph4f();

        @Nullable Resource<Image> glyph50();

        @Nullable Resource<Image> glyph51();

        @Nullable Resource<Image> glyph52();

        @Nullable Resource<Image> glyph53();

        @Nullable Resource<Image> glyph54();

        @Nullable Resource<Image> glyph55();

        @Nullable Resource<Image> glyph56();

        @Nullable Resource<Image> glyph57();

        @Nullable Resource<Image> glyph58();

        @Nullable Resource<Image> glyph59();

        @Nullable Resource<Image> glyph5a();

        @Nullable Resource<Image> glyph5b();

        @Nullable Resource<Image> glyph5c();

        @Nullable Resource<Image> glyph5d();

        @Nullable Resource<Image> glyph5e();

        @Nullable Resource<Image> glyph5f();

        @Nullable Resource<Image> glyph60();

        @Nullable Resource<Image> glyph61();

        @Nullable Resource<Image> glyph62();

        @Nullable Resource<Image> glyph63();

        @Nullable Resource<Image> glyph64();

        @Nullable Resource<Image> glyph65();

        @Nullable Resource<Image> glyph66();

        @Nullable Resource<Image> glyph67();

        @Nullable Resource<Image> glyph68();

        @Nullable Resource<Image> glyph69();

        @Nullable Resource<Image> glyph6a();

        @Nullable Resource<Image> glyph6b();

        @Nullable Resource<Image> glyph6c();

        @Nullable Resource<Image> glyph6d();

        @Nullable Resource<Image> glyph6e();

        @Nullable Resource<Image> glyph6f();

        @Nullable Resource<Image> glyph70();

        @Nullable Resource<Image> glyph71();

        @Nullable Resource<Image> glyph72();

        @Nullable Resource<Image> glyph73();

        @Nullable Resource<Image> glyph74();

        @Nullable Resource<Image> glyph75();

        @Nullable Resource<Image> glyph76();

        @Nullable Resource<Image> glyph77();

        @Nullable Resource<Image> glyph78();

        @Nullable Resource<Image> glyph79();

        @Nullable Resource<Image> glyph7a();

        @Nullable Resource<Image> glyph7b();

        @Nullable Resource<Image> glyph7c();

        @Nullable Resource<Image> glyph7d();

        @Nullable Resource<Image> glyph7e();

        @Nullable Resource<Image> glyph7f();

        @Nullable Resource<Image> glyph80();

        @Nullable Resource<Image> glyph81();

        @Nullable Resource<Image> glyph82();

        @Nullable Resource<Image> glyph83();

        @Nullable Resource<Image> glyph84();

        @Nullable Resource<Image> glyph85();

        @Nullable Resource<Image> glyph86();

        @Nullable Resource<Image> glyph87();

        @Nullable Resource<Image> glyph88();

        @Nullable Resource<Image> glyph89();

        @Nullable Resource<Image> glyph8a();

        @Nullable Resource<Image> glyph8b();

        @Nullable Resource<Image> glyph8c();

        @Nullable Resource<Image> glyph8d();

        @Nullable Resource<Image> glyph8e();

        @Nullable Resource<Image> glyph8f();

        @Nullable Resource<Image> glyph90();

        @Nullable Resource<Image> glyph91();

        @Nullable Resource<Image> glyph92();

        @Nullable Resource<Image> glyph93();

        @Nullable Resource<Image> glyph94();

        @Nullable Resource<Image> glyph95();

        @Nullable Resource<Image> glyph96();

        @Nullable Resource<Image> glyph97();

        @Nullable Resource<Image> glyph98();

        @Nullable Resource<Image> glyph99();

        @Nullable Resource<Image> glyph9a();

        @Nullable Resource<Image> glyph9b();

        @Nullable Resource<Image> glyph9c();

        @Nullable Resource<Image> glyph9d();

        @Nullable Resource<Image> glyph9e();

        @Nullable Resource<Image> glyph9f();

        @Nullable Resource<Image> glyphA0();

        @Nullable Resource<Image> glyphA1();

        @Nullable Resource<Image> glyphA2();

        @Nullable Resource<Image> glyphA3();

        @Nullable Resource<Image> glyphA4();

        @Nullable Resource<Image> glyphA5();

        @Nullable Resource<Image> glyphA6();

        @Nullable Resource<Image> glyphA7();

        @Nullable Resource<Image> glyphA8();

        @Nullable Resource<Image> glyphA9();

        @Nullable Resource<Image> glyphAa();

        @Nullable Resource<Image> glyphAb();

        @Nullable Resource<Image> glyphAc();

        @Nullable Resource<Image> glyphAd();

        @Nullable Resource<Image> glyphAe();

        @Nullable Resource<Image> glyphAf();

        @Nullable Resource<Image> glyphB0();

        @Nullable Resource<Image> glyphB1();

        @Nullable Resource<Image> glyphB2();

        @Nullable Resource<Image> glyphB3();

        @Nullable Resource<Image> glyphB4();

        @Nullable Resource<Image> glyphB5();

        @Nullable Resource<Image> glyphB6();

        @Nullable Resource<Image> glyphB7();

        @Nullable Resource<Image> glyphB8();

        @Nullable Resource<Image> glyphB9();

        @Nullable Resource<Image> glyphBa();

        @Nullable Resource<Image> glyphBb();

        @Nullable Resource<Image> glyphBc();

        @Nullable Resource<Image> glyphBd();

        @Nullable Resource<Image> glyphBe();

        @Nullable Resource<Image> glyphBf();

        @Nullable Resource<Image> glyphC0();

        @Nullable Resource<Image> glyphC1();

        @Nullable Resource<Image> glyphC2();

        @Nullable Resource<Image> glyphC3();

        @Nullable Resource<Image> glyphC4();

        @Nullable Resource<Image> glyphC5();

        @Nullable Resource<Image> glyphC6();

        @Nullable Resource<Image> glyphC7();

        @Nullable Resource<Image> glyphC8();

        @Nullable Resource<Image> glyphC9();

        @Nullable Resource<Image> glyphCa();

        @Nullable Resource<Image> glyphCb();

        @Nullable Resource<Image> glyphCc();

        @Nullable Resource<Image> glyphCd();

        @Nullable Resource<Image> glyphCe();

        @Nullable Resource<Image> glyphCf();

        @Nullable Resource<Image> glyphD0();

        @Nullable Resource<Image> glyphD1();

        @Nullable Resource<Image> glyphD2();

        @Nullable Resource<Image> glyphD3();

        @Nullable Resource<Image> glyphD4();

        @Nullable Resource<Image> glyphD5();

        @Nullable Resource<Image> glyphD6();

        @Nullable Resource<Image> glyphD7();

        @Nullable Resource<Image> glyphF9();

        @Nullable Resource<Image> glyphFa();

        @Nullable Resource<Image> glyphFb();

        @Nullable Resource<Image> glyphFc();

        @Nullable Resource<Image> glyphFd();

        @Nullable Resource<Image> glyphFe();

        @Nullable Resource<Image> glyphFf();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft100Platform.ModelsItem {

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> magmaCubeSpawnEgg();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> sheepSpawnEgg();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> wolfSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombifiedPiglinSpawnEgg();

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
