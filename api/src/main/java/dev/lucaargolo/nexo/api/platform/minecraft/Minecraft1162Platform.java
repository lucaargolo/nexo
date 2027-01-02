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

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1160Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

    @NotNull Minecraft1160Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1160Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1160Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1160Platform.Items {

        @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1160Platform.Entities {

        @NotNull Feature.Identity<EntityBase> piglinBrute();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft1160Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglinBrute();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteAmbient();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteAngry();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteConvertedToZombified();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteDeath();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteHurt();

        @NotNull Feature.Identity<SoundBase> entityPiglinBruteStep();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft1160Platform.Loots {

        @NotNull Feature.Identity<LootBase> entitiesPiglinBrute();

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
    interface Properties extends Minecraft1160Platform.Properties {

        @NotNull Feature.Identity<DataBase.Constrained<?>> chainAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft1160Platform.Images {

        @Nullable Resource<Image> entityPiglinPiglinBrute();

        @Nullable Resource<Image> miscNausea();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1160Platform.Models {

        @Nullable Resource<Model> itemPiglinBruteSpawnEgg();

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
