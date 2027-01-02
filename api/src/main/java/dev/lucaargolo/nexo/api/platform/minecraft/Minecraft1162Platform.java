package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1162Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1160Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1160Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1160Platform.Biomes biomes();

    @NotNull Minecraft1160Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1160Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Minecraft1160Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1160Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft1160Platform.Keys keys();

    @NotNull Minecraft1160Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull Minecraft1160Platform.SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1140Platform.SoundsEvent event();

        @NotNull Minecraft1160Platform.SoundsItem item();

        @NotNull Minecraft1160Platform.SoundsMusic music();

        @NotNull Minecraft1160Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1140Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1160Platform.LootsBlock block();

        @NotNull Minecraft1160Platform.LootsChest chest();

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

        @NotNull Minecraft1160Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1130Platform.ImagesFont font();

        @NotNull Minecraft1160Platform.ImagesGui gui();

        @NotNull Minecraft1160Platform.ImagesItem item();

        @NotNull Minecraft1150Platform.ImagesMap map();

        @NotNull ImagesMisc misc();

        @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1160Platform.ImagesModels models();

        @NotNull Minecraft1140Platform.ImagesPainting painting();

        @NotNull Minecraft1160Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft1160Platform.ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Tags {

        @NotNull BlockTags block();

        @NotNull ItemTags item();

        @NotNull Minecraft1130Platform.FluidTags fluid();

        @NotNull Minecraft1160Platform.EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft100Platform.BiomeTags biome();

        @NotNull Minecraft100Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1160Platform.Items {

        @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1160Platform.Entities {

        @NotNull Feature.Identity<EntityBase> piglinBrute();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft1160Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> parrotImitatePiglinBrute();

        @NotNull Feature.Identity<SoundBase> piglinBruteAmbient();

        @NotNull Feature.Identity<SoundBase> piglinBruteAngry();

        @NotNull Feature.Identity<SoundBase> piglinBruteConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> piglinBruteDeath();

        @NotNull Feature.Identity<SoundBase> piglinBruteHurt();

        @NotNull Feature.Identity<SoundBase> piglinBruteStep();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft1160Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> piglinBrute();

    }

    @ApiStatus.NonExtendable
    interface Structures {

        @NotNull Feature.Identity<StructureBase> bastionRemnant();

        @NotNull Feature.Identity<StructureBase> buriedTreasure();

        @NotNull Feature.Identity<StructureBase> desertPyramid();

        @NotNull Feature.Identity<StructureBase> endCity();

        @NotNull Feature.Identity<StructureBase> fortress();

        @NotNull Feature.Identity<StructureBase> igloo();

        @NotNull Feature.Identity<StructureBase> junglePyramid();

        @NotNull Feature.Identity<StructureBase> mansion();

        @NotNull Feature.Identity<StructureBase> mineshaft();

        @NotNull Feature.Identity<StructureBase> mineshaftMesa();

        @NotNull Feature.Identity<StructureBase> monument();

        @NotNull Feature.Identity<StructureBase> netherFossil();

        @NotNull Feature.Identity<StructureBase> oceanRuinCold();

        @NotNull Feature.Identity<StructureBase> oceanRuinWarm();

        @NotNull Feature.Identity<StructureBase> pillagerOutpost();

        @NotNull Feature.Identity<StructureBase> ruinedPortal();

        @NotNull Feature.Identity<StructureBase> ruinedPortalDesert();

        @NotNull Feature.Identity<StructureBase> ruinedPortalJungle();

        @NotNull Feature.Identity<StructureBase> ruinedPortalMountain();

        @NotNull Feature.Identity<StructureBase> ruinedPortalNether();

        @NotNull Feature.Identity<StructureBase> ruinedPortalOcean();

        @NotNull Feature.Identity<StructureBase> ruinedPortalSwamp();

        @NotNull Feature.Identity<StructureBase> shipwreck();

        @NotNull Feature.Identity<StructureBase> shipwreckBeached();

        @NotNull Feature.Identity<StructureBase> stronghold();

        @NotNull Feature.Identity<StructureBase> swampHut();

        @NotNull Feature.Identity<StructureBase> villageDesert();

        @NotNull Feature.Identity<StructureBase> villagePlains();

        @NotNull Feature.Identity<StructureBase> villageSavanna();

        @NotNull Feature.Identity<StructureBase> villageSnowy();

        @NotNull Feature.Identity<StructureBase> villageTaiga();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1160Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft1160Platform.ImagesEntity {

        @Nullable Resource<Image> piglinPiglinBrute();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc extends Minecraft180Platform.ImagesMisc {

        @Nullable Resource<Image> nausea();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1160Platform.ModelsItem {

        @Nullable Resource<Model> piglinBruteSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1160Platform.BlockTags {

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag mushroomGrowBlock();

    }

    @ApiStatus.NonExtendable
    interface ItemTags {

        @NotNull Feature.Tag acaciaLogs();

        @NotNull Feature.Tag anvil();

        @NotNull Feature.Tag arrows();

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag beaconPaymentItems();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag boats();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag carpets();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag creeperDropMusicDiscs();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag jungleLogs();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lecternBooks();

        @NotNull Feature.Tag logs();

        @NotNull Feature.Tag logsThatBurn();

        @NotNull Feature.Tag musicDiscs();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag piglinLoved();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag rails();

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

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

    }

}
