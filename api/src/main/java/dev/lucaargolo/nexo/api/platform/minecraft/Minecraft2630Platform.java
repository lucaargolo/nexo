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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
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
public interface Minecraft2630Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Minecraft2620Platform.Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Tags tags();

    @NotNull Minecraft2610Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft1205Platform.SoundsEvent event();

        @NotNull Minecraft2620Platform.SoundsItem item();

        @NotNull Minecraft2620Platform.SoundsMusic music();

        @NotNull Minecraft2620Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull Minecraft1219Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBarrels barrels();

        @NotNull LootsBlock block();

        @NotNull Minecraft1219Platform.LootsBrush brush();

        @NotNull Minecraft1219Platform.LootsCarve carve();

        @NotNull Minecraft1219Platform.LootsChargedCreeper chargedCreeper();

        @NotNull LootsChest chest();

        @NotNull Minecraft1203Platform.LootsDispenser dispenser();

        @NotNull Minecraft2620Platform.LootsEntity entity();

        @NotNull Minecraft1205Platform.LootsEquipment equipment();

        @NotNull Minecraft1219Platform.LootsGameplay gameplay();

        @NotNull Minecraft1219Platform.LootsHarvest harvest();

        @NotNull Minecraft1203Platform.LootsPot pot();

        @NotNull Minecraft1212Platform.LootsShearing shearing();

        @NotNull Minecraft1205Platform.LootsSpawner spawner();

        @NotNull LootsTill till();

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

        @NotNull Minecraft12111Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull ImagesMap map();

        @NotNull Minecraft1219Platform.ImagesMisc misc();

        @NotNull Minecraft12111Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

        @NotNull ImagesPalettes palettes();

        @NotNull ImagesParticle particle();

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

        @NotNull FluidTags fluid();

        @NotNull EntityTags entity();

        @NotNull RecipeTags recipe();

        @NotNull BiomeTags biome();

        @NotNull StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft2620Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> blackConcreteSlab();

        @NotNull Feature.Identity<BlockBase> blackConcreteStairs();

        @NotNull Feature.Identity<BlockBase> blackWoolSlab();

        @NotNull Feature.Identity<BlockBase> blackWoolStairs();

        @NotNull Feature.Identity<BlockBase> blueConcreteSlab();

        @NotNull Feature.Identity<BlockBase> blueConcreteStairs();

        @NotNull Feature.Identity<BlockBase> blueWoolSlab();

        @NotNull Feature.Identity<BlockBase> blueWoolStairs();

        @NotNull Feature.Identity<BlockBase> brownConcreteSlab();

        @NotNull Feature.Identity<BlockBase> brownConcreteStairs();

        @NotNull Feature.Identity<BlockBase> brownWoolSlab();

        @NotNull Feature.Identity<BlockBase> brownWoolStairs();

        @NotNull Feature.Identity<BlockBase> cyanConcreteSlab();

        @NotNull Feature.Identity<BlockBase> cyanConcreteStairs();

        @NotNull Feature.Identity<BlockBase> cyanWoolSlab();

        @NotNull Feature.Identity<BlockBase> cyanWoolStairs();

        @NotNull Feature.Identity<BlockBase> grayConcreteSlab();

        @NotNull Feature.Identity<BlockBase> grayConcreteStairs();

        @NotNull Feature.Identity<BlockBase> grayWoolSlab();

        @NotNull Feature.Identity<BlockBase> grayWoolStairs();

        @NotNull Feature.Identity<BlockBase> greenConcreteSlab();

        @NotNull Feature.Identity<BlockBase> greenConcreteStairs();

        @NotNull Feature.Identity<BlockBase> greenWoolSlab();

        @NotNull Feature.Identity<BlockBase> greenWoolStairs();

        @NotNull Feature.Identity<BlockBase> lightBlueConcreteSlab();

        @NotNull Feature.Identity<BlockBase> lightBlueConcreteStairs();

        @NotNull Feature.Identity<BlockBase> lightBlueWoolSlab();

        @NotNull Feature.Identity<BlockBase> lightBlueWoolStairs();

        @NotNull Feature.Identity<BlockBase> lightGrayConcreteSlab();

        @NotNull Feature.Identity<BlockBase> lightGrayConcreteStairs();

        @NotNull Feature.Identity<BlockBase> lightGrayWoolSlab();

        @NotNull Feature.Identity<BlockBase> lightGrayWoolStairs();

        @NotNull Feature.Identity<BlockBase> limeConcreteSlab();

        @NotNull Feature.Identity<BlockBase> limeConcreteStairs();

        @NotNull Feature.Identity<BlockBase> limeWoolSlab();

        @NotNull Feature.Identity<BlockBase> limeWoolStairs();

        @NotNull Feature.Identity<BlockBase> magentaConcreteSlab();

        @NotNull Feature.Identity<BlockBase> magentaConcreteStairs();

        @NotNull Feature.Identity<BlockBase> magentaWoolSlab();

        @NotNull Feature.Identity<BlockBase> magentaWoolStairs();

        @NotNull Feature.Identity<BlockBase> orangeConcreteSlab();

        @NotNull Feature.Identity<BlockBase> orangeConcreteStairs();

        @NotNull Feature.Identity<BlockBase> orangePoplarLeaves();

        @NotNull Feature.Identity<BlockBase> orangeWoolSlab();

        @NotNull Feature.Identity<BlockBase> orangeWoolStairs();

        @NotNull Feature.Identity<BlockBase> pinkConcreteSlab();

        @NotNull Feature.Identity<BlockBase> pinkConcreteStairs();

        @NotNull Feature.Identity<BlockBase> pinkWoolSlab();

        @NotNull Feature.Identity<BlockBase> pinkWoolStairs();

        @NotNull Feature.Identity<BlockBase> poplarButton();

        @NotNull Feature.Identity<BlockBase> poplarDoor();

        @NotNull Feature.Identity<BlockBase> poplarFence();

        @NotNull Feature.Identity<BlockBase> poplarFenceGate();

        @NotNull Feature.Identity<BlockBase> poplarHangingSign();

        @NotNull Feature.Identity<BlockBase> poplarLog();

        @NotNull Feature.Identity<BlockBase> poplarPlanks();

        @NotNull Feature.Identity<BlockBase> poplarPressurePlate();

        @NotNull Feature.Identity<BlockBase> poplarSapling();

        @NotNull Feature.Identity<BlockBase> poplarShelf();

        @NotNull Feature.Identity<BlockBase> poplarSign();

        @NotNull Feature.Identity<BlockBase> poplarSlab();

        @NotNull Feature.Identity<BlockBase> poplarStairs();

        @NotNull Feature.Identity<BlockBase> poplarTrapdoor();

        @NotNull Feature.Identity<BlockBase> poplarWallHangingSign();

        @NotNull Feature.Identity<BlockBase> poplarWallSign();

        @NotNull Feature.Identity<BlockBase> poplarWood();

        @NotNull Feature.Identity<BlockBase> pottedPoplarSapling();

        @NotNull Feature.Identity<BlockBase> purpleConcreteSlab();

        @NotNull Feature.Identity<BlockBase> purpleConcreteStairs();

        @NotNull Feature.Identity<BlockBase> purpleWoolSlab();

        @NotNull Feature.Identity<BlockBase> purpleWoolStairs();

        @NotNull Feature.Identity<BlockBase> redConcreteSlab();

        @NotNull Feature.Identity<BlockBase> redConcreteStairs();

        @NotNull Feature.Identity<BlockBase> redPoplarLeaves();

        @NotNull Feature.Identity<BlockBase> redShrub();

        @NotNull Feature.Identity<BlockBase> redWoolSlab();

        @NotNull Feature.Identity<BlockBase> redWoolStairs();

        @NotNull Feature.Identity<BlockBase> shelfMushroom();

        @NotNull Feature.Identity<BlockBase> strawBed();

        @NotNull Feature.Identity<BlockBase> strippedPoplarLog();

        @NotNull Feature.Identity<BlockBase> strippedPoplarWood();

        @NotNull Feature.Identity<BlockBase> whiteConcreteSlab();

        @NotNull Feature.Identity<BlockBase> whiteConcreteStairs();

        @NotNull Feature.Identity<BlockBase> whiteWoolSlab();

        @NotNull Feature.Identity<BlockBase> whiteWoolStairs();

        @NotNull Feature.Identity<BlockBase> yellowConcreteSlab();

        @NotNull Feature.Identity<BlockBase> yellowConcreteStairs();

        @NotNull Feature.Identity<BlockBase> yellowPoplarLeaves();

        @NotNull Feature.Identity<BlockBase> yellowWoolSlab();

        @NotNull Feature.Identity<BlockBase> yellowWoolStairs();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft2620Platform.Items {

        @NotNull Feature.Identity<ItemBase> abandonedCampMap();

        @NotNull Feature.Identity<ItemBase> blackConcreteSlab();

        @NotNull Feature.Identity<ItemBase> blackConcreteStairs();

        @NotNull Feature.Identity<ItemBase> blackCushion();

        @NotNull Feature.Identity<ItemBase> blackWoolSlab();

        @NotNull Feature.Identity<ItemBase> blackWoolStairs();

        @NotNull Feature.Identity<ItemBase> blueConcreteSlab();

        @NotNull Feature.Identity<ItemBase> blueConcreteStairs();

        @NotNull Feature.Identity<ItemBase> blueCushion();

        @NotNull Feature.Identity<ItemBase> blueWoolSlab();

        @NotNull Feature.Identity<ItemBase> blueWoolStairs();

        @NotNull Feature.Identity<ItemBase> brownConcreteSlab();

        @NotNull Feature.Identity<ItemBase> brownConcreteStairs();

        @NotNull Feature.Identity<ItemBase> brownCushion();

        @NotNull Feature.Identity<ItemBase> brownWoolSlab();

        @NotNull Feature.Identity<ItemBase> brownWoolStairs();

        @NotNull Feature.Identity<ItemBase> buriedAncientCityMap();

        @NotNull Feature.Identity<ItemBase> buriedMineshaftMap();

        @NotNull Feature.Identity<ItemBase> buriedTreasureMap();

        @NotNull Feature.Identity<ItemBase> buriedTrialChambersMap();

        @NotNull Feature.Identity<ItemBase> cyanConcreteSlab();

        @NotNull Feature.Identity<ItemBase> cyanConcreteStairs();

        @NotNull Feature.Identity<ItemBase> cyanCushion();

        @NotNull Feature.Identity<ItemBase> cyanWoolSlab();

        @NotNull Feature.Identity<ItemBase> cyanWoolStairs();

        @NotNull Feature.Identity<ItemBase> desertPyramidMap();

        @NotNull Feature.Identity<ItemBase> desertVillageMap();

        @NotNull Feature.Identity<ItemBase> grayConcreteSlab();

        @NotNull Feature.Identity<ItemBase> grayConcreteStairs();

        @NotNull Feature.Identity<ItemBase> grayCushion();

        @NotNull Feature.Identity<ItemBase> grayWoolSlab();

        @NotNull Feature.Identity<ItemBase> grayWoolStairs();

        @NotNull Feature.Identity<ItemBase> greenConcreteSlab();

        @NotNull Feature.Identity<ItemBase> greenConcreteStairs();

        @NotNull Feature.Identity<ItemBase> greenCushion();

        @NotNull Feature.Identity<ItemBase> greenWoolSlab();

        @NotNull Feature.Identity<ItemBase> greenWoolStairs();

        @NotNull Feature.Identity<ItemBase> junglePyramidMap();

        @NotNull Feature.Identity<ItemBase> lightBlueConcreteSlab();

        @NotNull Feature.Identity<ItemBase> lightBlueConcreteStairs();

        @NotNull Feature.Identity<ItemBase> lightBlueCushion();

        @NotNull Feature.Identity<ItemBase> lightBlueWoolSlab();

        @NotNull Feature.Identity<ItemBase> lightBlueWoolStairs();

        @NotNull Feature.Identity<ItemBase> lightGrayConcreteSlab();

        @NotNull Feature.Identity<ItemBase> lightGrayConcreteStairs();

        @NotNull Feature.Identity<ItemBase> lightGrayCushion();

        @NotNull Feature.Identity<ItemBase> lightGrayWoolSlab();

        @NotNull Feature.Identity<ItemBase> lightGrayWoolStairs();

        @NotNull Feature.Identity<ItemBase> limeConcreteSlab();

        @NotNull Feature.Identity<ItemBase> limeConcreteStairs();

        @NotNull Feature.Identity<ItemBase> limeCushion();

        @NotNull Feature.Identity<ItemBase> limeWoolSlab();

        @NotNull Feature.Identity<ItemBase> limeWoolStairs();

        @NotNull Feature.Identity<ItemBase> magentaConcreteSlab();

        @NotNull Feature.Identity<ItemBase> magentaConcreteStairs();

        @NotNull Feature.Identity<ItemBase> magentaCushion();

        @NotNull Feature.Identity<ItemBase> magentaWoolSlab();

        @NotNull Feature.Identity<ItemBase> magentaWoolStairs();

        @NotNull Feature.Identity<ItemBase> oceanMonumentMap();

        @NotNull Feature.Identity<ItemBase> orangeConcreteSlab();

        @NotNull Feature.Identity<ItemBase> orangeConcreteStairs();

        @NotNull Feature.Identity<ItemBase> orangeCushion();

        @NotNull Feature.Identity<ItemBase> orangePoplarLeaves();

        @NotNull Feature.Identity<ItemBase> orangeWoolSlab();

        @NotNull Feature.Identity<ItemBase> orangeWoolStairs();

        @NotNull Feature.Identity<ItemBase> pinkConcreteSlab();

        @NotNull Feature.Identity<ItemBase> pinkConcreteStairs();

        @NotNull Feature.Identity<ItemBase> pinkCushion();

        @NotNull Feature.Identity<ItemBase> pinkWoolSlab();

        @NotNull Feature.Identity<ItemBase> pinkWoolStairs();

        @NotNull Feature.Identity<ItemBase> plainsVillageMap();

        @NotNull Feature.Identity<ItemBase> poplarBoat();

        @NotNull Feature.Identity<ItemBase> poplarButton();

        @NotNull Feature.Identity<ItemBase> poplarChestBoat();

        @NotNull Feature.Identity<ItemBase> poplarDoor();

        @NotNull Feature.Identity<ItemBase> poplarFence();

        @NotNull Feature.Identity<ItemBase> poplarFenceGate();

        @NotNull Feature.Identity<ItemBase> poplarHangingSign();

        @NotNull Feature.Identity<ItemBase> poplarLog();

        @NotNull Feature.Identity<ItemBase> poplarPlanks();

        @NotNull Feature.Identity<ItemBase> poplarPressurePlate();

        @NotNull Feature.Identity<ItemBase> poplarSapling();

        @NotNull Feature.Identity<ItemBase> poplarShelf();

        @NotNull Feature.Identity<ItemBase> poplarSign();

        @NotNull Feature.Identity<ItemBase> poplarSlab();

        @NotNull Feature.Identity<ItemBase> poplarStairs();

        @NotNull Feature.Identity<ItemBase> poplarTrapdoor();

        @NotNull Feature.Identity<ItemBase> poplarWood();

        @NotNull Feature.Identity<ItemBase> purpleConcreteSlab();

        @NotNull Feature.Identity<ItemBase> purpleConcreteStairs();

        @NotNull Feature.Identity<ItemBase> purpleCushion();

        @NotNull Feature.Identity<ItemBase> purpleWoolSlab();

        @NotNull Feature.Identity<ItemBase> purpleWoolStairs();

        @NotNull Feature.Identity<ItemBase> redConcreteSlab();

        @NotNull Feature.Identity<ItemBase> redConcreteStairs();

        @NotNull Feature.Identity<ItemBase> redCushion();

        @NotNull Feature.Identity<ItemBase> redPoplarLeaves();

        @NotNull Feature.Identity<ItemBase> redShrub();

        @NotNull Feature.Identity<ItemBase> redWoolSlab();

        @NotNull Feature.Identity<ItemBase> redWoolStairs();

        @NotNull Feature.Identity<ItemBase> savannaVillageMap();

        @NotNull Feature.Identity<ItemBase> shelfMushroom();

        @NotNull Feature.Identity<ItemBase> snowyVillageMap();

        @NotNull Feature.Identity<ItemBase> strawBed();

        @NotNull Feature.Identity<ItemBase> strippedPoplarLog();

        @NotNull Feature.Identity<ItemBase> strippedPoplarWood();

        @NotNull Feature.Identity<ItemBase> swampHutMap();

        @NotNull Feature.Identity<ItemBase> taigaVillageMap();

        @NotNull Feature.Identity<ItemBase> warmOceanRuinsMap();

        @NotNull Feature.Identity<ItemBase> whiteConcreteSlab();

        @NotNull Feature.Identity<ItemBase> whiteConcreteStairs();

        @NotNull Feature.Identity<ItemBase> whiteCushion();

        @NotNull Feature.Identity<ItemBase> whiteWoolSlab();

        @NotNull Feature.Identity<ItemBase> whiteWoolStairs();

        @NotNull Feature.Identity<ItemBase> woodlandMansionMap();

        @NotNull Feature.Identity<ItemBase> yellowConcreteSlab();

        @NotNull Feature.Identity<ItemBase> yellowConcreteStairs();

        @NotNull Feature.Identity<ItemBase> yellowCushion();

        @NotNull Feature.Identity<ItemBase> yellowPoplarLeaves();

        @NotNull Feature.Identity<ItemBase> yellowWoolSlab();

        @NotNull Feature.Identity<ItemBase> yellowWoolStairs();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft2620Platform.Entities {

        @NotNull Feature.Identity<EntityBase> cushion();

        @NotNull Feature.Identity<EntityBase> poplarBoat();

        @NotNull Feature.Identity<EntityBase> poplarChestBoat();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft2620Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> poplarLeavesAmbient();

        @NotNull Feature.Identity<SoundBase> poplarLeavesBreak();

        @NotNull Feature.Identity<SoundBase> poplarLeavesFall();

        @NotNull Feature.Identity<SoundBase> poplarLeavesHit();

        @NotNull Feature.Identity<SoundBase> poplarLeavesPlace();

        @NotNull Feature.Identity<SoundBase> poplarLeavesStep();

        @NotNull Feature.Identity<SoundBase> redShrubBreak();

        @NotNull Feature.Identity<SoundBase> redShrubPlace();

        @NotNull Feature.Identity<SoundBase> shelfMushroomBounce();

        @NotNull Feature.Identity<SoundBase> shelfMushroomBreak();

        @NotNull Feature.Identity<SoundBase> shelfMushroomFall();

        @NotNull Feature.Identity<SoundBase> shelfMushroomPlace();

        @NotNull Feature.Identity<SoundBase> shelfMushroomStep();

        @NotNull Feature.Identity<SoundBase> strawBedBreak();

        @NotNull Feature.Identity<SoundBase> strawBedBreakLeave();

        @NotNull Feature.Identity<SoundBase> strawBedFall();

        @NotNull Feature.Identity<SoundBase> strawBedHit();

        @NotNull Feature.Identity<SoundBase> strawBedPlace();

        @NotNull Feature.Identity<SoundBase> strawBedStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft2620Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> cushionBreak();

        @NotNull Feature.Identity<SoundBase> cushionGetUp();

        @NotNull Feature.Identity<SoundBase> cushionPlace();

        @NotNull Feature.Identity<SoundBase> cushionSit();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft2620Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> redPoplarLeaves();

        @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves();

    }

    @ApiStatus.NonExtendable
    interface LootsBarrels {

        @NotNull Feature.Identity<LootBase> abandonedCampBarrel();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft2620Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> blackConcreteSlab();

        @NotNull Feature.Identity<LootBase> blackConcreteStairs();

        @NotNull Feature.Identity<LootBase> blackWoolSlab();

        @NotNull Feature.Identity<LootBase> blackWoolStairs();

        @NotNull Feature.Identity<LootBase> blueConcreteSlab();

        @NotNull Feature.Identity<LootBase> blueConcreteStairs();

        @NotNull Feature.Identity<LootBase> blueWoolSlab();

        @NotNull Feature.Identity<LootBase> blueWoolStairs();

        @NotNull Feature.Identity<LootBase> brownConcreteSlab();

        @NotNull Feature.Identity<LootBase> brownConcreteStairs();

        @NotNull Feature.Identity<LootBase> brownWoolSlab();

        @NotNull Feature.Identity<LootBase> brownWoolStairs();

        @NotNull Feature.Identity<LootBase> cyanConcreteSlab();

        @NotNull Feature.Identity<LootBase> cyanConcreteStairs();

        @NotNull Feature.Identity<LootBase> cyanWoolSlab();

        @NotNull Feature.Identity<LootBase> cyanWoolStairs();

        @NotNull Feature.Identity<LootBase> grayConcreteSlab();

        @NotNull Feature.Identity<LootBase> grayConcreteStairs();

        @NotNull Feature.Identity<LootBase> grayWoolSlab();

        @NotNull Feature.Identity<LootBase> grayWoolStairs();

        @NotNull Feature.Identity<LootBase> greenConcreteSlab();

        @NotNull Feature.Identity<LootBase> greenConcreteStairs();

        @NotNull Feature.Identity<LootBase> greenWoolSlab();

        @NotNull Feature.Identity<LootBase> greenWoolStairs();

        @NotNull Feature.Identity<LootBase> lightBlueConcreteSlab();

        @NotNull Feature.Identity<LootBase> lightBlueConcreteStairs();

        @NotNull Feature.Identity<LootBase> lightBlueWoolSlab();

        @NotNull Feature.Identity<LootBase> lightBlueWoolStairs();

        @NotNull Feature.Identity<LootBase> lightGrayConcreteSlab();

        @NotNull Feature.Identity<LootBase> lightGrayConcreteStairs();

        @NotNull Feature.Identity<LootBase> lightGrayWoolSlab();

        @NotNull Feature.Identity<LootBase> lightGrayWoolStairs();

        @NotNull Feature.Identity<LootBase> limeConcreteSlab();

        @NotNull Feature.Identity<LootBase> limeConcreteStairs();

        @NotNull Feature.Identity<LootBase> limeWoolSlab();

        @NotNull Feature.Identity<LootBase> limeWoolStairs();

        @NotNull Feature.Identity<LootBase> magentaConcreteSlab();

        @NotNull Feature.Identity<LootBase> magentaConcreteStairs();

        @NotNull Feature.Identity<LootBase> magentaWoolSlab();

        @NotNull Feature.Identity<LootBase> magentaWoolStairs();

        @NotNull Feature.Identity<LootBase> orangeConcreteSlab();

        @NotNull Feature.Identity<LootBase> orangeConcreteStairs();

        @NotNull Feature.Identity<LootBase> orangePoplarLeaves();

        @NotNull Feature.Identity<LootBase> orangeWoolSlab();

        @NotNull Feature.Identity<LootBase> orangeWoolStairs();

        @NotNull Feature.Identity<LootBase> pinkConcreteSlab();

        @NotNull Feature.Identity<LootBase> pinkConcreteStairs();

        @NotNull Feature.Identity<LootBase> pinkWoolSlab();

        @NotNull Feature.Identity<LootBase> pinkWoolStairs();

        @NotNull Feature.Identity<LootBase> poplarButton();

        @NotNull Feature.Identity<LootBase> poplarDoor();

        @NotNull Feature.Identity<LootBase> poplarFence();

        @NotNull Feature.Identity<LootBase> poplarFenceGate();

        @NotNull Feature.Identity<LootBase> poplarHangingSign();

        @NotNull Feature.Identity<LootBase> poplarLog();

        @NotNull Feature.Identity<LootBase> poplarPlanks();

        @NotNull Feature.Identity<LootBase> poplarPressurePlate();

        @NotNull Feature.Identity<LootBase> poplarSapling();

        @NotNull Feature.Identity<LootBase> poplarShelf();

        @NotNull Feature.Identity<LootBase> poplarSign();

        @NotNull Feature.Identity<LootBase> poplarSlab();

        @NotNull Feature.Identity<LootBase> poplarStairs();

        @NotNull Feature.Identity<LootBase> poplarTrapdoor();

        @NotNull Feature.Identity<LootBase> poplarWood();

        @NotNull Feature.Identity<LootBase> pottedPoplarSapling();

        @NotNull Feature.Identity<LootBase> purpleConcreteSlab();

        @NotNull Feature.Identity<LootBase> purpleConcreteStairs();

        @NotNull Feature.Identity<LootBase> purpleWoolSlab();

        @NotNull Feature.Identity<LootBase> purpleWoolStairs();

        @NotNull Feature.Identity<LootBase> redConcreteSlab();

        @NotNull Feature.Identity<LootBase> redConcreteStairs();

        @NotNull Feature.Identity<LootBase> redPoplarLeaves();

        @NotNull Feature.Identity<LootBase> redShrub();

        @NotNull Feature.Identity<LootBase> redWoolSlab();

        @NotNull Feature.Identity<LootBase> redWoolStairs();

        @NotNull Feature.Identity<LootBase> shelfMushroom();

        @NotNull Feature.Identity<LootBase> strawBed();

        @NotNull Feature.Identity<LootBase> strippedPoplarLog();

        @NotNull Feature.Identity<LootBase> strippedPoplarWood();

        @NotNull Feature.Identity<LootBase> whiteConcreteSlab();

        @NotNull Feature.Identity<LootBase> whiteConcreteStairs();

        @NotNull Feature.Identity<LootBase> whiteWoolSlab();

        @NotNull Feature.Identity<LootBase> whiteWoolStairs();

        @NotNull Feature.Identity<LootBase> yellowConcreteSlab();

        @NotNull Feature.Identity<LootBase> yellowConcreteStairs();

        @NotNull Feature.Identity<LootBase> yellowPoplarLeaves();

        @NotNull Feature.Identity<LootBase> yellowWoolSlab();

        @NotNull Feature.Identity<LootBase> yellowWoolStairs();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft1205Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> abandonedCampCommonChest();

        @NotNull Feature.Identity<LootBase> abandonedCampSecretChest();

    }

    @ApiStatus.NonExtendable
    interface LootsTill {

        @NotNull Feature.Identity<LootBase> rootedDirt();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft2620Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> dappledForest();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft2620Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> bambooInStructure();

        @NotNull Feature.Identity<DecorationBase> brownMushroomDappledForest();

        @NotNull Feature.Identity<DecorationBase> fallenPoplarTree();

        @NotNull Feature.Identity<DecorationBase> orangePoplar();

        @NotNull Feature.Identity<DecorationBase> orangePoplarLeafLitter();

        @NotNull Feature.Identity<DecorationBase> patchRedShrub();

        @NotNull Feature.Identity<DecorationBase> redPoplar();

        @NotNull Feature.Identity<DecorationBase> redPoplarLeafLitter();

        @NotNull Feature.Identity<DecorationBase> treesDappledForest();

        @NotNull Feature.Identity<DecorationBase> yellowPoplar();

        @NotNull Feature.Identity<DecorationBase> yellowPoplarLeafLitter();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft1210Platform.Structures {

        @NotNull Feature.Identity<StructureBase> abandonedCampBambooJungle();

        @NotNull Feature.Identity<StructureBase> abandonedCampBirchForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampCherryGrove();

        @NotNull Feature.Identity<StructureBase> abandonedCampDappledForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampFlowerForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampMeadow();

        @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthBirchForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthPineTaiga();

        @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthSpruceTaiga();

        @NotNull Feature.Identity<StructureBase> abandonedCampPaleGarden();

        @NotNull Feature.Identity<StructureBase> abandonedCampSavanna();

        @NotNull Feature.Identity<StructureBase> abandonedCampSnowyTaiga();

        @NotNull Feature.Identity<StructureBase> abandonedCampSparseJungle();

        @NotNull Feature.Identity<StructureBase> abandonedCampSwamp();

        @NotNull Feature.Identity<StructureBase> abandonedCampTaiga();

        @NotNull Feature.Identity<StructureBase> abandonedCampWindsweptForest();

        @NotNull Feature.Identity<StructureBase> abandonedCampWoodedBadlands();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft2620Platform.Commands {

        @NotNull Feature.Identity<CommandBase> compute();

        @NotNull Feature.Identity<CommandBase> posteffect();

    }

    @ApiStatus.NonExtendable
    interface Data {

        @NotNull Feature.Identity<DataBase<?>> additionalTradeCost();

        @NotNull Feature.Identity<DataBase<?>> attackAnimation();

        @NotNull Feature.Identity<DataBase<?>> attackRange();

        @NotNull Feature.Identity<DataBase<?>> attributeModifiers();

        @NotNull Feature.Identity<DataBase<?>> axolotlVariant();

        @NotNull Feature.Identity<DataBase<?>> bannerPatterns();

        @NotNull Feature.Identity<DataBase<?>> baseColor();

        @NotNull Feature.Identity<DataBase<?>> bees();

        @NotNull Feature.Identity<DataBase<?>> blockEntityData();

        @NotNull Feature.Identity<DataBase<?>> blockState();

        @NotNull Feature.Identity<DataBase<?>> blockTransformer();

        @NotNull Feature.Identity<DataBase<?>> blocksAttacks();

        @NotNull Feature.Identity<DataBase<?>> breakSound();

        @NotNull Feature.Identity<DataBase<?>> brewingFuel();

        @NotNull Feature.Identity<DataBase<?>> bucketEntityData();

        @NotNull Feature.Identity<DataBase<?>> bundleContents();

        @NotNull Feature.Identity<DataBase<?>> canBreak();

        @NotNull Feature.Identity<DataBase<?>> canPlaceOn();

        @NotNull Feature.Identity<DataBase<?>> catCollar();

        @NotNull Feature.Identity<DataBase<?>> catSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> catVariant();

        @NotNull Feature.Identity<DataBase<?>> chargedProjectiles();

        @NotNull Feature.Identity<DataBase<?>> chickenSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> chickenVariant();

        @NotNull Feature.Identity<DataBase<?>> compostable();

        @NotNull Feature.Identity<DataBase<?>> consumable();

        @NotNull Feature.Identity<DataBase<?>> container();

        @NotNull Feature.Identity<DataBase<?>> containerLoot();

        @NotNull Feature.Identity<DataBase<?>> cookingFuel();

        @NotNull Feature.Identity<DataBase<?>> cowSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> cowVariant();

        @NotNull Feature.Identity<DataBase<?>> creativeSlotLock();

        @NotNull Feature.Identity<DataBase<?>> cushionColor();

        @NotNull Feature.Identity<DataBase<?>> customData();

        @NotNull Feature.Identity<DataBase<?>> customModelData();

        @NotNull Feature.Identity<DataBase<?>> customName();

        @NotNull Feature.Identity<DataBase<?>> damage();

        @NotNull Feature.Identity<DataBase<?>> damageResistant();

        @NotNull Feature.Identity<DataBase<?>> damageType();

        @NotNull Feature.Identity<DataBase<?>> deathProtection();

        @NotNull Feature.Identity<DataBase<?>> debugStickState();

        @NotNull Feature.Identity<DataBase<?>> dye();

        @NotNull Feature.Identity<DataBase<?>> dyedColor();

        @NotNull Feature.Identity<DataBase<?>> enchantable();

        @NotNull Feature.Identity<DataBase<?>> enchantmentGlintOverride();

        @NotNull Feature.Identity<DataBase<?>> enchantments();

        @NotNull Feature.Identity<DataBase<?>> entityData();

        @NotNull Feature.Identity<DataBase<?>> equippable();

        @NotNull Feature.Identity<DataBase<?>> fireworkExplosion();

        @NotNull Feature.Identity<DataBase<?>> fireworks();

        @NotNull Feature.Identity<DataBase<?>> food();

        @NotNull Feature.Identity<DataBase<?>> foxVariant();

        @NotNull Feature.Identity<DataBase<?>> frogVariant();

        @NotNull Feature.Identity<DataBase<?>> glider();

        @NotNull Feature.Identity<DataBase<?>> horseVariant();

        @NotNull Feature.Identity<DataBase<?>> instrument();

        @NotNull Feature.Identity<DataBase<?>> intangibleProjectile();

        @NotNull Feature.Identity<DataBase<?>> interactAnimation();

        @NotNull Feature.Identity<DataBase<?>> itemModel();

        @NotNull Feature.Identity<DataBase<?>> itemName();

        @NotNull Feature.Identity<DataBase<?>> jukeboxPlayable();

        @NotNull Feature.Identity<DataBase<?>> kineticWeapon();

        @NotNull Feature.Identity<DataBase<?>> llamaVariant();

        @NotNull Feature.Identity<DataBase<?>> lock();

        @NotNull Feature.Identity<DataBase<?>> lodestoneTracker();

        @NotNull Feature.Identity<DataBase<?>> lore();

        @NotNull Feature.Identity<DataBase<?>> mapDecorations();

        @NotNull Feature.Identity<DataBase<?>> mapId();

        @NotNull Feature.Identity<DataBase<?>> mapPostProcessing();

        @NotNull Feature.Identity<DataBase<?>> maxDamage();

        @NotNull Feature.Identity<DataBase<?>> maxStackSize();

        @NotNull Feature.Identity<DataBase<?>> minimumAttackCharge();

        @NotNull Feature.Identity<DataBase<?>> mobVisibility();

        @NotNull Feature.Identity<DataBase<?>> mooshroomVariant();

        @NotNull Feature.Identity<DataBase<?>> noteBlockSound();

        @NotNull Feature.Identity<DataBase<?>> ominousBottleAmplifier();

        @NotNull Feature.Identity<DataBase<?>> paintingVariant();

        @NotNull Feature.Identity<DataBase<?>> parrotVariant();

        @NotNull Feature.Identity<DataBase<?>> piercingWeapon();

        @NotNull Feature.Identity<DataBase<?>> pigSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> pigVariant();

        @NotNull Feature.Identity<DataBase<?>> potDecorations();

        @NotNull Feature.Identity<DataBase<?>> potionContents();

        @NotNull Feature.Identity<DataBase<?>> potionDurationScale();

        @NotNull Feature.Identity<DataBase<?>> profile();

        @NotNull Feature.Identity<DataBase<?>> providesBannerPatterns();

        @NotNull Feature.Identity<DataBase<?>> providesPotteryPattern();

        @NotNull Feature.Identity<DataBase<?>> providesTrimMaterial();

        @NotNull Feature.Identity<DataBase<?>> rabbitVariant();

        @NotNull Feature.Identity<DataBase<?>> rarity();

        @NotNull Feature.Identity<DataBase<?>> recipes();

        @NotNull Feature.Identity<DataBase<?>> repairCost();

        @NotNull Feature.Identity<DataBase<?>> repairable();

        @NotNull Feature.Identity<DataBase<?>> salmonSize();

        @NotNull Feature.Identity<DataBase<?>> sheepColor();

        @NotNull Feature.Identity<DataBase<?>> shulkerColor();

        @NotNull Feature.Identity<DataBase<?>> signTextBack();

        @NotNull Feature.Identity<DataBase<?>> signTextFront();

        @NotNull Feature.Identity<DataBase<?>> storedEnchantments();

        @NotNull Feature.Identity<DataBase<?>> sulfurCubeContent();

        @NotNull Feature.Identity<DataBase<?>> suspiciousStewEffects();

        @NotNull Feature.Identity<DataBase<?>> tool();

        @NotNull Feature.Identity<DataBase<?>> tooltipDisplay();

        @NotNull Feature.Identity<DataBase<?>> tooltipStyle();

        @NotNull Feature.Identity<DataBase<?>> trim();

        @NotNull Feature.Identity<DataBase<?>> tropicalFishBaseColor();

        @NotNull Feature.Identity<DataBase<?>> tropicalFishPattern();

        @NotNull Feature.Identity<DataBase<?>> tropicalFishPatternColor();

        @NotNull Feature.Identity<DataBase<?>> unbreakable();

        @NotNull Feature.Identity<DataBase<?>> useCooldown();

        @NotNull Feature.Identity<DataBase<?>> useEffects();

        @NotNull Feature.Identity<DataBase<?>> useRemainder();

        @NotNull Feature.Identity<DataBase<?>> villagerVariant();

        @NotNull Feature.Identity<DataBase<?>> villagerFood();

        @NotNull Feature.Identity<DataBase<?>> waxed();

        @NotNull Feature.Identity<DataBase<?>> weapon();

        @NotNull Feature.Identity<DataBase<?>> wolfCollar();

        @NotNull Feature.Identity<DataBase<?>> wolfSoundVariant();

        @NotNull Feature.Identity<DataBase<?>> wolfVariant();

        @NotNull Feature.Identity<DataBase<?>> writableBookContent();

        @NotNull Feature.Identity<DataBase<?>> writtenBookContent();

        @NotNull Feature.Identity<DataBase<?>> zombieNautilusVariant();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft2620Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge();

        @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> blitDepth();

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> clouds();

        @Nullable Resource<Shader> debugPoint();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> integrateDepth();

        @Nullable Resource<Shader> item();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> oitComposite();

        @Nullable Resource<Shader> oitDepthBoundsCull();

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> screenquad();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

        @Nullable Resource<Shader> text();

        @Nullable Resource<Shader> worldBorder();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft2620Platform.ImagesBlock {

        @Nullable Resource<Image> destroyOitStage0();

        @Nullable Resource<Image> destroyOitStage1();

        @Nullable Resource<Image> destroyOitStage2();

        @Nullable Resource<Image> destroyOitStage3();

        @Nullable Resource<Image> destroyOitStage4();

        @Nullable Resource<Image> destroyOitStage5();

        @Nullable Resource<Image> destroyOitStage6();

        @Nullable Resource<Image> destroyOitStage7();

        @Nullable Resource<Image> destroyOitStage8();

        @Nullable Resource<Image> destroyOitStage9();

        @Nullable Resource<Image> orangePoplarLeaves();

        @Nullable Resource<Image> poplarDoorBottom();

        @Nullable Resource<Image> poplarDoorTop();

        @Nullable Resource<Image> poplarHangingSign();

        @Nullable Resource<Image> poplarLog();

        @Nullable Resource<Image> poplarLogTop();

        @Nullable Resource<Image> poplarPlanks();

        @Nullable Resource<Image> poplarSapling();

        @Nullable Resource<Image> poplarShelf();

        @Nullable Resource<Image> poplarSign();

        @Nullable Resource<Image> poplarTrapdoor();

        @Nullable Resource<Image> redPoplarLeaves();

        @Nullable Resource<Image> redShrub();

        @Nullable Resource<Image> shelfMushroomParticle();

        @Nullable Resource<Image> shelfMushroomStage0();

        @Nullable Resource<Image> shelfMushroomStage1();

        @Nullable Resource<Image> strawBed();

        @Nullable Resource<Image> strawBedParticle();

        @Nullable Resource<Image> strippedPoplarLog();

        @Nullable Resource<Image> strippedPoplarLogTop();

        @Nullable Resource<Image> yellowPoplarLeaves();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity extends Minecraft2620Platform.ImagesEntity {

        @Nullable Resource<Image> boatPoplar();

        @Nullable Resource<Image> chestBoatPoplar();

        @Nullable Resource<Image> cushionBlackCushion();

        @Nullable Resource<Image> cushionBlueCushion();

        @Nullable Resource<Image> cushionBrownCushion();

        @Nullable Resource<Image> cushionCyanCushion();

        @Nullable Resource<Image> cushionGrayCushion();

        @Nullable Resource<Image> cushionGreenCushion();

        @Nullable Resource<Image> cushionLightBlueCushion();

        @Nullable Resource<Image> cushionLightGrayCushion();

        @Nullable Resource<Image> cushionLimeCushion();

        @Nullable Resource<Image> cushionMagentaCushion();

        @Nullable Resource<Image> cushionOrangeCushion();

        @Nullable Resource<Image> cushionPinkCushion();

        @Nullable Resource<Image> cushionPurpleCushion();

        @Nullable Resource<Image> cushionRedCushion();

        @Nullable Resource<Image> cushionWhiteCushion();

        @Nullable Resource<Image> cushionYellowCushion();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft2620Platform.ImagesGui {

        @Nullable Resource<Image> hangingSignsPoplar();

        @Nullable Resource<Image> realmsFriends();

        @Nullable Resource<Image> realmsMinigames();

        @Nullable Resource<Image> realmsPrivateServer();

        @Nullable Resource<Image> signsPoplar();

        @Nullable Resource<Image> spritesWidgetRealmsButton();

        @Nullable Resource<Image> spritesWidgetRealmsButtonDisabled();

        @Nullable Resource<Image> spritesWidgetRealmsButtonHighlighted();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> abandonedCampMap();

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> acaciaChestBoat();

        @Nullable Resource<Image> acaciaDoor();

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> acaciaSign();

        @Nullable Resource<Image> allaySpawnEgg();

        @Nullable Resource<Image> amethystShard();

        @Nullable Resource<Image> anglerPotterySherd();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> archerPotterySherd();

        @Nullable Resource<Image> armadilloScute();

        @Nullable Resource<Image> armadilloSpawnEgg();

        @Nullable Resource<Image> armorStand();

        @Nullable Resource<Image> armsUpPotterySherd();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> axolotlBucket();

        @Nullable Resource<Image> axolotlSpawnEgg();

        @Nullable Resource<Image> bakedPotato();

        @Nullable Resource<Image> bamboo();

        @Nullable Resource<Image> bambooChestRaft();

        @Nullable Resource<Image> bambooDoor();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooRaft();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> batSpawnEgg();

        @Nullable Resource<Image> beeSpawnEgg();

        @Nullable Resource<Image> beef();

        @Nullable Resource<Image> beetroot();

        @Nullable Resource<Image> beetrootSeeds();

        @Nullable Resource<Image> beetrootSoup();

        @Nullable Resource<Image> bell();

        @Nullable Resource<Image> birchBoat();

        @Nullable Resource<Image> birchChestBoat();

        @Nullable Resource<Image> birchDoor();

        @Nullable Resource<Image> birchHangingSign();

        @Nullable Resource<Image> birchSign();

        @Nullable Resource<Image> blackBundle();

        @Nullable Resource<Image> blackBundleOpenBack();

        @Nullable Resource<Image> blackBundleOpenFront();

        @Nullable Resource<Image> blackCandle();

        @Nullable Resource<Image> blackCushion();

        @Nullable Resource<Image> blackDye();

        @Nullable Resource<Image> blackHarness();

        @Nullable Resource<Image> bladePotterySherd();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> blazeSpawnEgg();

        @Nullable Resource<Image> blueBundle();

        @Nullable Resource<Image> blueBundleOpenBack();

        @Nullable Resource<Image> blueBundleOpenFront();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueCushion();

        @Nullable Resource<Image> blueDye();

        @Nullable Resource<Image> blueEgg();

        @Nullable Resource<Image> blueHarness();

        @Nullable Resource<Image> boggedSpawnEgg();

        @Nullable Resource<Image> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> boneMeal();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> bordureIndentedBannerPattern();

        @Nullable Resource<Image> bow();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> breezeRod();

        @Nullable Resource<Image> breezeSpawnEgg();

        @Nullable Resource<Image> brewerPotterySherd();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brownBundle();

        @Nullable Resource<Image> brownBundleOpenBack();

        @Nullable Resource<Image> brownBundleOpenFront();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownCushion();

        @Nullable Resource<Image> brownDye();

        @Nullable Resource<Image> brownEgg();

        @Nullable Resource<Image> brownHarness();

        @Nullable Resource<Image> brush();

        @Nullable Resource<Image> bucket();

        @Nullable Resource<Image> bundle();

        @Nullable Resource<Image> bundleOpenBack();

        @Nullable Resource<Image> bundleOpenFront();

        @Nullable Resource<Image> buriedAncientCityMap();

        @Nullable Resource<Image> buriedMineshaftMap();

        @Nullable Resource<Image> buriedTreasureMap();

        @Nullable Resource<Image> buriedTrialChambersMap();

        @Nullable Resource<Image> burnPotterySherd();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> camelHuskSpawnEgg();

        @Nullable Resource<Image> camelSpawnEgg();

        @Nullable Resource<Image> campfire();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> catSpawnEgg();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> caveSpiderSpawnEgg();

        @Nullable Resource<Image> chainmailBoots();

        @Nullable Resource<Image> chainmailChestplate();

        @Nullable Resource<Image> chainmailHelmet();

        @Nullable Resource<Image> chainmailLeggings();

        @Nullable Resource<Image> charcoal();

        @Nullable Resource<Image> cherryBoat();

        @Nullable Resource<Image> cherryChestBoat();

        @Nullable Resource<Image> cherryDoor();

        @Nullable Resource<Image> cherryHangingSign();

        @Nullable Resource<Image> cherrySign();

        @Nullable Resource<Image> chestMinecart();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> chickenSpawnEgg();

        @Nullable Resource<Image> chorusFruit();

        @Nullable Resource<Image> clayBall();

        @Nullable Resource<Image> clock00();

        @Nullable Resource<Image> clock01();

        @Nullable Resource<Image> clock02();

        @Nullable Resource<Image> clock03();

        @Nullable Resource<Image> clock04();

        @Nullable Resource<Image> clock05();

        @Nullable Resource<Image> clock06();

        @Nullable Resource<Image> clock07();

        @Nullable Resource<Image> clock08();

        @Nullable Resource<Image> clock09();

        @Nullable Resource<Image> clock10();

        @Nullable Resource<Image> clock11();

        @Nullable Resource<Image> clock12();

        @Nullable Resource<Image> clock13();

        @Nullable Resource<Image> clock14();

        @Nullable Resource<Image> clock15();

        @Nullable Resource<Image> clock16();

        @Nullable Resource<Image> clock17();

        @Nullable Resource<Image> clock18();

        @Nullable Resource<Image> clock19();

        @Nullable Resource<Image> clock20();

        @Nullable Resource<Image> clock21();

        @Nullable Resource<Image> clock22();

        @Nullable Resource<Image> clock23();

        @Nullable Resource<Image> clock24();

        @Nullable Resource<Image> clock25();

        @Nullable Resource<Image> clock26();

        @Nullable Resource<Image> clock27();

        @Nullable Resource<Image> clock28();

        @Nullable Resource<Image> clock29();

        @Nullable Resource<Image> clock30();

        @Nullable Resource<Image> clock31();

        @Nullable Resource<Image> clock32();

        @Nullable Resource<Image> clock33();

        @Nullable Resource<Image> clock34();

        @Nullable Resource<Image> clock35();

        @Nullable Resource<Image> clock36();

        @Nullable Resource<Image> clock37();

        @Nullable Resource<Image> clock38();

        @Nullable Resource<Image> clock39();

        @Nullable Resource<Image> clock40();

        @Nullable Resource<Image> clock41();

        @Nullable Resource<Image> clock42();

        @Nullable Resource<Image> clock43();

        @Nullable Resource<Image> clock44();

        @Nullable Resource<Image> clock45();

        @Nullable Resource<Image> clock46();

        @Nullable Resource<Image> clock47();

        @Nullable Resource<Image> clock48();

        @Nullable Resource<Image> clock49();

        @Nullable Resource<Image> clock50();

        @Nullable Resource<Image> clock51();

        @Nullable Resource<Image> clock52();

        @Nullable Resource<Image> clock53();

        @Nullable Resource<Image> clock54();

        @Nullable Resource<Image> clock55();

        @Nullable Resource<Image> clock56();

        @Nullable Resource<Image> clock57();

        @Nullable Resource<Image> clock58();

        @Nullable Resource<Image> clock59();

        @Nullable Resource<Image> clock60();

        @Nullable Resource<Image> clock61();

        @Nullable Resource<Image> clock62();

        @Nullable Resource<Image> clock63();

        @Nullable Resource<Image> coal();

        @Nullable Resource<Image> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Image> cocoaBeans();

        @Nullable Resource<Image> cod();

        @Nullable Resource<Image> codBucket();

        @Nullable Resource<Image> codSpawnEgg();

        @Nullable Resource<Image> commandBlockMinecart();

        @Nullable Resource<Image> comparator();

        @Nullable Resource<Image> compass00();

        @Nullable Resource<Image> compass01();

        @Nullable Resource<Image> compass02();

        @Nullable Resource<Image> compass03();

        @Nullable Resource<Image> compass04();

        @Nullable Resource<Image> compass05();

        @Nullable Resource<Image> compass06();

        @Nullable Resource<Image> compass07();

        @Nullable Resource<Image> compass08();

        @Nullable Resource<Image> compass09();

        @Nullable Resource<Image> compass10();

        @Nullable Resource<Image> compass11();

        @Nullable Resource<Image> compass12();

        @Nullable Resource<Image> compass13();

        @Nullable Resource<Image> compass14();

        @Nullable Resource<Image> compass15();

        @Nullable Resource<Image> compass16();

        @Nullable Resource<Image> compass17();

        @Nullable Resource<Image> compass18();

        @Nullable Resource<Image> compass19();

        @Nullable Resource<Image> compass20();

        @Nullable Resource<Image> compass21();

        @Nullable Resource<Image> compass22();

        @Nullable Resource<Image> compass23();

        @Nullable Resource<Image> compass24();

        @Nullable Resource<Image> compass25();

        @Nullable Resource<Image> compass26();

        @Nullable Resource<Image> compass27();

        @Nullable Resource<Image> compass28();

        @Nullable Resource<Image> compass29();

        @Nullable Resource<Image> compass30();

        @Nullable Resource<Image> compass31();

        @Nullable Resource<Image> cookedBeef();

        @Nullable Resource<Image> cookedChicken();

        @Nullable Resource<Image> cookedCod();

        @Nullable Resource<Image> cookedMutton();

        @Nullable Resource<Image> cookedPorkchop();

        @Nullable Resource<Image> cookedRabbit();

        @Nullable Resource<Image> cookedSalmon();

        @Nullable Resource<Image> cookie();

        @Nullable Resource<Image> copperAxe();

        @Nullable Resource<Image> copperBoots();

        @Nullable Resource<Image> copperChain();

        @Nullable Resource<Image> copperChestplate();

        @Nullable Resource<Image> copperDoor();

        @Nullable Resource<Image> copperGolemSpawnEgg();

        @Nullable Resource<Image> copperHelmet();

        @Nullable Resource<Image> copperHoe();

        @Nullable Resource<Image> copperHorseArmor();

        @Nullable Resource<Image> copperIngot();

        @Nullable Resource<Image> copperLantern();

        @Nullable Resource<Image> copperLeggings();

        @Nullable Resource<Image> copperNautilusArmor();

        @Nullable Resource<Image> copperNugget();

        @Nullable Resource<Image> copperPickaxe();

        @Nullable Resource<Image> copperShovel();

        @Nullable Resource<Image> copperSpear();

        @Nullable Resource<Image> copperSpearInHand();

        @Nullable Resource<Image> copperSword();

        @Nullable Resource<Image> cowSpawnEgg();

        @Nullable Resource<Image> creakingSpawnEgg();

        @Nullable Resource<Image> creeperBannerPattern();

        @Nullable Resource<Image> creeperSpawnEgg();

        @Nullable Resource<Image> crimsonDoor();

        @Nullable Resource<Image> crimsonHangingSign();

        @Nullable Resource<Image> crimsonSign();

        @Nullable Resource<Image> crossbowArrow();

        @Nullable Resource<Image> crossbowFirework();

        @Nullable Resource<Image> crossbowPulling0();

        @Nullable Resource<Image> crossbowPulling1();

        @Nullable Resource<Image> crossbowPulling2();

        @Nullable Resource<Image> crossbowStandby();

        @Nullable Resource<Image> cyanBundle();

        @Nullable Resource<Image> cyanBundleOpenBack();

        @Nullable Resource<Image> cyanBundleOpenFront();

        @Nullable Resource<Image> cyanCandle();

        @Nullable Resource<Image> cyanCushion();

        @Nullable Resource<Image> cyanDye();

        @Nullable Resource<Image> cyanHarness();

        @Nullable Resource<Image> dangerPotterySherd();

        @Nullable Resource<Image> darkOakBoat();

        @Nullable Resource<Image> darkOakChestBoat();

        @Nullable Resource<Image> darkOakDoor();

        @Nullable Resource<Image> darkOakHangingSign();

        @Nullable Resource<Image> darkOakSign();

        @Nullable Resource<Image> desertPyramidMap();

        @Nullable Resource<Image> desertVillageMap();

        @Nullable Resource<Image> diamond();

        @Nullable Resource<Image> diamondAxe();

        @Nullable Resource<Image> diamondBoots();

        @Nullable Resource<Image> diamondChestplate();

        @Nullable Resource<Image> diamondHelmet();

        @Nullable Resource<Image> diamondHoe();

        @Nullable Resource<Image> diamondHorseArmor();

        @Nullable Resource<Image> diamondLeggings();

        @Nullable Resource<Image> diamondNautilusArmor();

        @Nullable Resource<Image> diamondPickaxe();

        @Nullable Resource<Image> diamondShovel();

        @Nullable Resource<Image> diamondSpear();

        @Nullable Resource<Image> diamondSpearInHand();

        @Nullable Resource<Image> diamondSword();

        @Nullable Resource<Image> discFragment5();

        @Nullable Resource<Image> dolphinSpawnEgg();

        @Nullable Resource<Image> donkeySpawnEgg();

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> driedKelp();

        @Nullable Resource<Image> drownedSpawnEgg();

        @Nullable Resource<Image> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Image> echoShard();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elderGuardianSpawnEgg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> elytraBroken();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> enchantedBook();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderDragonSpawnEgg();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> endermanSpawnEgg();

        @Nullable Resource<Image> endermiteSpawnEgg();

        @Nullable Resource<Image> evokerSpawnEgg();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> explorerPotterySherd();

        @Nullable Resource<Image> exposedCopperChain();

        @Nullable Resource<Image> exposedCopperDoor();

        @Nullable Resource<Image> exposedCopperLantern();

        @Nullable Resource<Image> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fermentedSpiderEye();

        @Nullable Resource<Image> fieldMasonedBannerPattern();

        @Nullable Resource<Image> filledMap();

        @Nullable Resource<Image> fireCharge();

        @Nullable Resource<Image> fireflyBush();

        @Nullable Resource<Image> fireworkRocket();

        @Nullable Resource<Image> fireworkStar();

        @Nullable Resource<Image> fireworkStarOverlay();

        @Nullable Resource<Image> fishingRod();

        @Nullable Resource<Image> fishingRodCast();

        @Nullable Resource<Image> flint();

        @Nullable Resource<Image> flintAndSteel();

        @Nullable Resource<Image> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Image> flowBannerPattern();

        @Nullable Resource<Image> flowPotterySherd();

        @Nullable Resource<Image> flowerBannerPattern();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> foxSpawnEgg();

        @Nullable Resource<Image> friendPotterySherd();

        @Nullable Resource<Image> frogSpawnEgg();

        @Nullable Resource<Image> furnaceMinecart();

        @Nullable Resource<Image> ghastSpawnEgg();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glassBottle();

        @Nullable Resource<Image> glisteringMelonSlice();

        @Nullable Resource<Image> globeBannerPattern();

        @Nullable Resource<Image> glowBerries();

        @Nullable Resource<Image> glowInkSac();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowSquidSpawnEgg();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goatHorn();

        @Nullable Resource<Image> goatSpawnEgg();

        @Nullable Resource<Image> goldIngot();

        @Nullable Resource<Image> goldNugget();

        @Nullable Resource<Image> goldenApple();

        @Nullable Resource<Image> goldenAxe();

        @Nullable Resource<Image> goldenBoots();

        @Nullable Resource<Image> goldenCarrot();

        @Nullable Resource<Image> goldenChestplate();

        @Nullable Resource<Image> goldenHelmet();

        @Nullable Resource<Image> goldenHoe();

        @Nullable Resource<Image> goldenHorseArmor();

        @Nullable Resource<Image> goldenLeggings();

        @Nullable Resource<Image> goldenNautilusArmor();

        @Nullable Resource<Image> goldenPickaxe();

        @Nullable Resource<Image> goldenShovel();

        @Nullable Resource<Image> goldenSpear();

        @Nullable Resource<Image> goldenSpearInHand();

        @Nullable Resource<Image> goldenSword();

        @Nullable Resource<Image> grayBundle();

        @Nullable Resource<Image> grayBundleOpenBack();

        @Nullable Resource<Image> grayBundleOpenFront();

        @Nullable Resource<Image> grayCandle();

        @Nullable Resource<Image> grayCushion();

        @Nullable Resource<Image> grayDye();

        @Nullable Resource<Image> grayHarness();

        @Nullable Resource<Image> greenBundle();

        @Nullable Resource<Image> greenBundleOpenBack();

        @Nullable Resource<Image> greenBundleOpenFront();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenCushion();

        @Nullable Resource<Image> greenDye();

        @Nullable Resource<Image> greenHarness();

        @Nullable Resource<Image> guardianSpawnEgg();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> gusterBannerPattern();

        @Nullable Resource<Image> gusterPotterySherd();

        @Nullable Resource<Image> happyGhastSpawnEgg();

        @Nullable Resource<Image> heartOfTheSea();

        @Nullable Resource<Image> heartPotterySherd();

        @Nullable Resource<Image> heartbreakPotterySherd();

        @Nullable Resource<Image> hoglinSpawnEgg();

        @Nullable Resource<Image> honeyBottle();

        @Nullable Resource<Image> honeycomb();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> hopperMinecart();

        @Nullable Resource<Image> horseSpawnEgg();

        @Nullable Resource<Image> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Image> howlPotterySherd();

        @Nullable Resource<Image> huskSpawnEgg();

        @Nullable Resource<Image> inkSac();

        @Nullable Resource<Image> ironAxe();

        @Nullable Resource<Image> ironBoots();

        @Nullable Resource<Image> ironChain();

        @Nullable Resource<Image> ironChestplate();

        @Nullable Resource<Image> ironDoor();

        @Nullable Resource<Image> ironGolemSpawnEgg();

        @Nullable Resource<Image> ironHelmet();

        @Nullable Resource<Image> ironHoe();

        @Nullable Resource<Image> ironHorseArmor();

        @Nullable Resource<Image> ironIngot();

        @Nullable Resource<Image> ironLeggings();

        @Nullable Resource<Image> ironNautilusArmor();

        @Nullable Resource<Image> ironNugget();

        @Nullable Resource<Image> ironPickaxe();

        @Nullable Resource<Image> ironShovel();

        @Nullable Resource<Image> ironSpear();

        @Nullable Resource<Image> ironSpearInHand();

        @Nullable Resource<Image> ironSword();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jungleBoat();

        @Nullable Resource<Image> jungleChestBoat();

        @Nullable Resource<Image> jungleDoor();

        @Nullable Resource<Image> jungleHangingSign();

        @Nullable Resource<Image> junglePyramidMap();

        @Nullable Resource<Image> jungleSign();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> knowledgeBook();

        @Nullable Resource<Image> lantern();

        @Nullable Resource<Image> lapisLazuli();

        @Nullable Resource<Image> lavaBucket();

        @Nullable Resource<Image> lead();

        @Nullable Resource<Image> leafLitter();

        @Nullable Resource<Image> leather();

        @Nullable Resource<Image> leatherBoots();

        @Nullable Resource<Image> leatherBootsOverlay();

        @Nullable Resource<Image> leatherChestplate();

        @Nullable Resource<Image> leatherChestplateOverlay();

        @Nullable Resource<Image> leatherHelmet();

        @Nullable Resource<Image> leatherHelmetOverlay();

        @Nullable Resource<Image> leatherHorseArmor();

        @Nullable Resource<Image> leatherHorseArmorOverlay();

        @Nullable Resource<Image> leatherLeggings();

        @Nullable Resource<Image> leatherLeggingsOverlay();

        @Nullable Resource<Image> light00();

        @Nullable Resource<Image> light01();

        @Nullable Resource<Image> light02();

        @Nullable Resource<Image> light03();

        @Nullable Resource<Image> light04();

        @Nullable Resource<Image> light05();

        @Nullable Resource<Image> light06();

        @Nullable Resource<Image> light07();

        @Nullable Resource<Image> light08();

        @Nullable Resource<Image> light09();

        @Nullable Resource<Image> light10();

        @Nullable Resource<Image> light11();

        @Nullable Resource<Image> light12();

        @Nullable Resource<Image> light13();

        @Nullable Resource<Image> light14();

        @Nullable Resource<Image> light15();

        @Nullable Resource<Image> lightBlueBundle();

        @Nullable Resource<Image> lightBlueBundleOpenBack();

        @Nullable Resource<Image> lightBlueBundleOpenFront();

        @Nullable Resource<Image> lightBlueCandle();

        @Nullable Resource<Image> lightBlueCushion();

        @Nullable Resource<Image> lightBlueDye();

        @Nullable Resource<Image> lightBlueHarness();

        @Nullable Resource<Image> lightGrayBundle();

        @Nullable Resource<Image> lightGrayBundleOpenBack();

        @Nullable Resource<Image> lightGrayBundleOpenFront();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayCushion();

        @Nullable Resource<Image> lightGrayDye();

        @Nullable Resource<Image> lightGrayHarness();

        @Nullable Resource<Image> limeBundle();

        @Nullable Resource<Image> limeBundleOpenBack();

        @Nullable Resource<Image> limeBundleOpenFront();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeCushion();

        @Nullable Resource<Image> limeDye();

        @Nullable Resource<Image> limeHarness();

        @Nullable Resource<Image> lingeringPotion();

        @Nullable Resource<Image> llamaSpawnEgg();

        @Nullable Resource<Image> mace();

        @Nullable Resource<Image> magentaBundle();

        @Nullable Resource<Image> magentaBundleOpenBack();

        @Nullable Resource<Image> magentaBundleOpenFront();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaCushion();

        @Nullable Resource<Image> magentaDye();

        @Nullable Resource<Image> magentaHarness();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> magmaCubeSpawnEgg();

        @Nullable Resource<Image> mangroveBoat();

        @Nullable Resource<Image> mangroveChestBoat();

        @Nullable Resource<Image> mangroveDoor();

        @Nullable Resource<Image> mangroveHangingSign();

        @Nullable Resource<Image> mangrovePropagule();

        @Nullable Resource<Image> mangroveSign();

        @Nullable Resource<Image> map();

        @Nullable Resource<Image> melonSeeds();

        @Nullable Resource<Image> melonSlice();

        @Nullable Resource<Image> milkBucket();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> minerPotterySherd();

        @Nullable Resource<Image> mojangBannerPattern();

        @Nullable Resource<Image> mooshroomSpawnEgg();

        @Nullable Resource<Image> mournerPotterySherd();

        @Nullable Resource<Image> muleSpawnEgg();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> musicDisc11();

        @Nullable Resource<Image> musicDisc13();

        @Nullable Resource<Image> musicDisc5();

        @Nullable Resource<Image> musicDiscBlocks();

        @Nullable Resource<Image> musicDiscBounce();

        @Nullable Resource<Image> musicDiscCat();

        @Nullable Resource<Image> musicDiscChirp();

        @Nullable Resource<Image> musicDiscCreator();

        @Nullable Resource<Image> musicDiscCreatorMusicBox();

        @Nullable Resource<Image> musicDiscFar();

        @Nullable Resource<Image> musicDiscLavaChicken();

        @Nullable Resource<Image> musicDiscMall();

        @Nullable Resource<Image> musicDiscMellohi();

        @Nullable Resource<Image> musicDiscOtherside();

        @Nullable Resource<Image> musicDiscPigstep();

        @Nullable Resource<Image> musicDiscPrecipice();

        @Nullable Resource<Image> musicDiscRelic();

        @Nullable Resource<Image> musicDiscStal();

        @Nullable Resource<Image> musicDiscStrad();

        @Nullable Resource<Image> musicDiscTears();

        @Nullable Resource<Image> musicDiscWait();

        @Nullable Resource<Image> musicDiscWard();

        @Nullable Resource<Image> mutton();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> nautilusShell();

        @Nullable Resource<Image> nautilusSpawnEgg();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherSprouts();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> netheriteAxe();

        @Nullable Resource<Image> netheriteBoots();

        @Nullable Resource<Image> netheriteChestplate();

        @Nullable Resource<Image> netheriteHelmet();

        @Nullable Resource<Image> netheriteHoe();

        @Nullable Resource<Image> netheriteHorseArmor();

        @Nullable Resource<Image> netheriteIngot();

        @Nullable Resource<Image> netheriteLeggings();

        @Nullable Resource<Image> netheriteNautilusArmor();

        @Nullable Resource<Image> netheritePickaxe();

        @Nullable Resource<Image> netheriteScrap();

        @Nullable Resource<Image> netheriteShovel();

        @Nullable Resource<Image> netheriteSpear();

        @Nullable Resource<Image> netheriteSpearInHand();

        @Nullable Resource<Image> netheriteSword();

        @Nullable Resource<Image> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Image> oakBoat();

        @Nullable Resource<Image> oakChestBoat();

        @Nullable Resource<Image> oakDoor();

        @Nullable Resource<Image> oakHangingSign();

        @Nullable Resource<Image> oakSign();

        @Nullable Resource<Image> oceanMonumentMap();

        @Nullable Resource<Image> ocelotSpawnEgg();

        @Nullable Resource<Image> ominousBottle();

        @Nullable Resource<Image> ominousTrialKey();

        @Nullable Resource<Image> orangeBundle();

        @Nullable Resource<Image> orangeBundleOpenBack();

        @Nullable Resource<Image> orangeBundleOpenFront();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeCushion();

        @Nullable Resource<Image> orangeDye();

        @Nullable Resource<Image> orangeHarness();

        @Nullable Resource<Image> oxidizedCopperChain();

        @Nullable Resource<Image> oxidizedCopperDoor();

        @Nullable Resource<Image> oxidizedCopperLantern();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paleOakBoat();

        @Nullable Resource<Image> paleOakChestBoat();

        @Nullable Resource<Image> paleOakDoor();

        @Nullable Resource<Image> paleOakHangingSign();

        @Nullable Resource<Image> paleOakSign();

        @Nullable Resource<Image> pandaSpawnEgg();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> parchedSpawnEgg();

        @Nullable Resource<Image> parrotSpawnEgg();

        @Nullable Resource<Image> phantomMembrane();

        @Nullable Resource<Image> phantomSpawnEgg();

        @Nullable Resource<Image> pigSpawnEgg();

        @Nullable Resource<Image> piglinBannerPattern();

        @Nullable Resource<Image> piglinBruteSpawnEgg();

        @Nullable Resource<Image> piglinSpawnEgg();

        @Nullable Resource<Image> pillagerSpawnEgg();

        @Nullable Resource<Image> pinkBundle();

        @Nullable Resource<Image> pinkBundleOpenBack();

        @Nullable Resource<Image> pinkBundleOpenFront();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkCushion();

        @Nullable Resource<Image> pinkDye();

        @Nullable Resource<Image> pinkHarness();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pitcherPlant();

        @Nullable Resource<Image> pitcherPod();

        @Nullable Resource<Image> plainsVillageMap();

        @Nullable Resource<Image> plentyPotterySherd();

        @Nullable Resource<Image> pointedDripstone();

        @Nullable Resource<Image> poisonousPotato();

        @Nullable Resource<Image> polarBearSpawnEgg();

        @Nullable Resource<Image> poplarBoat();

        @Nullable Resource<Image> poplarChestBoat();

        @Nullable Resource<Image> poplarDoor();

        @Nullable Resource<Image> poplarHangingSign();

        @Nullable Resource<Image> poplarSign();

        @Nullable Resource<Image> poppedChorusFruit();

        @Nullable Resource<Image> porkchop();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potion();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> powderSnowBucket();

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> prizePotterySherd();

        @Nullable Resource<Image> pufferfish();

        @Nullable Resource<Image> pufferfishBucket();

        @Nullable Resource<Image> pufferfishSpawnEgg();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> pumpkinSeeds();

        @Nullable Resource<Image> purpleBundle();

        @Nullable Resource<Image> purpleBundleOpenBack();

        @Nullable Resource<Image> purpleBundleOpenFront();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleCushion();

        @Nullable Resource<Image> purpleDye();

        @Nullable Resource<Image> purpleHarness();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbit();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitSpawnEgg();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Image> ravagerSpawnEgg();

        @Nullable Resource<Image> rawCopper();

        @Nullable Resource<Image> rawGold();

        @Nullable Resource<Image> rawIron();

        @Nullable Resource<Image> recoveryCompass00();

        @Nullable Resource<Image> recoveryCompass01();

        @Nullable Resource<Image> recoveryCompass02();

        @Nullable Resource<Image> recoveryCompass03();

        @Nullable Resource<Image> recoveryCompass04();

        @Nullable Resource<Image> recoveryCompass05();

        @Nullable Resource<Image> recoveryCompass06();

        @Nullable Resource<Image> recoveryCompass07();

        @Nullable Resource<Image> recoveryCompass08();

        @Nullable Resource<Image> recoveryCompass09();

        @Nullable Resource<Image> recoveryCompass10();

        @Nullable Resource<Image> recoveryCompass11();

        @Nullable Resource<Image> recoveryCompass12();

        @Nullable Resource<Image> recoveryCompass13();

        @Nullable Resource<Image> recoveryCompass14();

        @Nullable Resource<Image> recoveryCompass15();

        @Nullable Resource<Image> recoveryCompass16();

        @Nullable Resource<Image> recoveryCompass17();

        @Nullable Resource<Image> recoveryCompass18();

        @Nullable Resource<Image> recoveryCompass19();

        @Nullable Resource<Image> recoveryCompass20();

        @Nullable Resource<Image> recoveryCompass21();

        @Nullable Resource<Image> recoveryCompass22();

        @Nullable Resource<Image> recoveryCompass23();

        @Nullable Resource<Image> recoveryCompass24();

        @Nullable Resource<Image> recoveryCompass25();

        @Nullable Resource<Image> recoveryCompass26();

        @Nullable Resource<Image> recoveryCompass27();

        @Nullable Resource<Image> recoveryCompass28();

        @Nullable Resource<Image> recoveryCompass29();

        @Nullable Resource<Image> recoveryCompass30();

        @Nullable Resource<Image> recoveryCompass31();

        @Nullable Resource<Image> redBundle();

        @Nullable Resource<Image> redBundleOpenBack();

        @Nullable Resource<Image> redBundleOpenFront();

        @Nullable Resource<Image> redCandle();

        @Nullable Resource<Image> redCushion();

        @Nullable Resource<Image> redDye();

        @Nullable Resource<Image> redHarness();

        @Nullable Resource<Image> redstone();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> resinBrick();

        @Nullable Resource<Image> resinClump();

        @Nullable Resource<Image> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> salmon();

        @Nullable Resource<Image> salmonBucket();

        @Nullable Resource<Image> salmonSpawnEgg();

        @Nullable Resource<Image> savannaVillageMap();

        @Nullable Resource<Image> scrapePotterySherd();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Image> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Image> sheafPotterySherd();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> sheepSpawnEgg();

        @Nullable Resource<Image> shelterPotterySherd();

        @Nullable Resource<Image> shulkerShell();

        @Nullable Resource<Image> shulkerSpawnEgg();

        @Nullable Resource<Image> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Image> silverfishSpawnEgg();

        @Nullable Resource<Image> skeletonHorseSpawnEgg();

        @Nullable Resource<Image> skeletonSpawnEgg();

        @Nullable Resource<Image> skullBannerPattern();

        @Nullable Resource<Image> skullPotterySherd();

        @Nullable Resource<Image> slimeBall();

        @Nullable Resource<Image> slimeSpawnEgg();

        @Nullable Resource<Image> snifferEgg();

        @Nullable Resource<Image> snifferSpawnEgg();

        @Nullable Resource<Image> snortPotterySherd();

        @Nullable Resource<Image> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Image> snowGolemSpawnEgg();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> snowyVillageMap();

        @Nullable Resource<Image> soulCampfire();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spiderSpawnEgg();

        @Nullable Resource<Image> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Image> splashPotion();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> spruceChestBoat();

        @Nullable Resource<Image> spruceDoor();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> spruceSign();

        @Nullable Resource<Image> spyglass();

        @Nullable Resource<Image> spyglassModel();

        @Nullable Resource<Image> squidSpawnEgg();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSpear();

        @Nullable Resource<Image> stoneSpearInHand();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> straySpawnEgg();

        @Nullable Resource<Image> striderSpawnEgg();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> structureVoid();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> sugarCane();

        @Nullable Resource<Image> sulfurCubeBucket();

        @Nullable Resource<Image> sulfurCubeSpawnEgg();

        @Nullable Resource<Image> sulfurSpike();

        @Nullable Resource<Image> suspiciousStew();

        @Nullable Resource<Image> swampHutMap();

        @Nullable Resource<Image> sweetBerries();

        @Nullable Resource<Image> tadpoleBucket();

        @Nullable Resource<Image> tadpoleSpawnEgg();

        @Nullable Resource<Image> taigaVillageMap();

        @Nullable Resource<Image> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> tntMinecart();

        @Nullable Resource<Image> torchflowerSeeds();

        @Nullable Resource<Image> totemOfUndying();

        @Nullable Resource<Image> traderLlamaSpawnEgg();

        @Nullable Resource<Image> trialKey();

        @Nullable Resource<Image> trident();

        @Nullable Resource<Image> tropicalFish();

        @Nullable Resource<Image> tropicalFishBucket();

        @Nullable Resource<Image> tropicalFishSpawnEgg();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleHelmet();

        @Nullable Resource<Image> turtleScute();

        @Nullable Resource<Image> turtleSpawnEgg();

        @Nullable Resource<Image> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Image> vexSpawnEgg();

        @Nullable Resource<Image> villagerSpawnEgg();

        @Nullable Resource<Image> vindicatorSpawnEgg();

        @Nullable Resource<Image> wanderingTraderSpawnEgg();

        @Nullable Resource<Image> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wardenSpawnEgg();

        @Nullable Resource<Image> warmOceanRuinsMap();

        @Nullable Resource<Image> warpedDoor();

        @Nullable Resource<Image> warpedFungusOnAStick();

        @Nullable Resource<Image> warpedHangingSign();

        @Nullable Resource<Image> warpedSign();

        @Nullable Resource<Image> waterBucket();

        @Nullable Resource<Image> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Image> weatheredCopperChain();

        @Nullable Resource<Image> weatheredCopperDoor();

        @Nullable Resource<Image> weatheredCopperLantern();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> wheatSeeds();

        @Nullable Resource<Image> whiteBundle();

        @Nullable Resource<Image> whiteBundleOpenBack();

        @Nullable Resource<Image> whiteBundleOpenFront();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteCushion();

        @Nullable Resource<Image> whiteDye();

        @Nullable Resource<Image> whiteHarness();

        @Nullable Resource<Image> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Image> wildflowers();

        @Nullable Resource<Image> windCharge();

        @Nullable Resource<Image> witchSpawnEgg();

        @Nullable Resource<Image> witherSkeletonSpawnEgg();

        @Nullable Resource<Image> witherSpawnEgg();

        @Nullable Resource<Image> wolfArmor();

        @Nullable Resource<Image> wolfArmorOverlay();

        @Nullable Resource<Image> wolfSpawnEgg();

        @Nullable Resource<Image> woodenAxe();

        @Nullable Resource<Image> woodenHoe();

        @Nullable Resource<Image> woodenPickaxe();

        @Nullable Resource<Image> woodenShovel();

        @Nullable Resource<Image> woodenSpear();

        @Nullable Resource<Image> woodenSpearInHand();

        @Nullable Resource<Image> woodenSword();

        @Nullable Resource<Image> woodlandMansionMap();

        @Nullable Resource<Image> writableBook();

        @Nullable Resource<Image> writtenBook();

        @Nullable Resource<Image> yellowBundle();

        @Nullable Resource<Image> yellowBundleOpenBack();

        @Nullable Resource<Image> yellowBundleOpenFront();

        @Nullable Resource<Image> yellowCandle();

        @Nullable Resource<Image> yellowCushion();

        @Nullable Resource<Image> yellowDye();

        @Nullable Resource<Image> yellowHarness();

        @Nullable Resource<Image> zoglinSpawnEgg();

        @Nullable Resource<Image> zombieHorseSpawnEgg();

        @Nullable Resource<Image> zombieNautilusSpawnEgg();

        @Nullable Resource<Image> zombieSpawnEgg();

        @Nullable Resource<Image> zombieVillagerSpawnEgg();

        @Nullable Resource<Image> zombifiedPiglinSpawnEgg();

    }

    @ApiStatus.NonExtendable
    interface ImagesMap extends Minecraft1205Platform.ImagesMap {

        @Nullable Resource<Image> decorationsAbandonedCamp();

        @Nullable Resource<Image> decorationsAncientCity();

        @Nullable Resource<Image> decorationsDesertPyramid();

        @Nullable Resource<Image> decorationsMineshaft();

        @Nullable Resource<Image> decorationsWarmOceanRuins();

    }

    @ApiStatus.NonExtendable
    interface ImagesPalettes {

        @Nullable Resource<Image> trimAmethyst();

        @Nullable Resource<Image> trimCopper();

        @Nullable Resource<Image> trimCopperDarker();

        @Nullable Resource<Image> trimDiamond();

        @Nullable Resource<Image> trimDiamondDarker();

        @Nullable Resource<Image> trimEmerald();

        @Nullable Resource<Image> trimGold();

        @Nullable Resource<Image> trimGoldDarker();

        @Nullable Resource<Image> trimIron();

        @Nullable Resource<Image> trimIronDarker();

        @Nullable Resource<Image> trimLapis();

        @Nullable Resource<Image> trimNetherite();

        @Nullable Resource<Image> trimNetheriteDarker();

        @Nullable Resource<Image> trimQuartz();

        @Nullable Resource<Image> trimRedstone();

        @Nullable Resource<Image> trimResin();

        @Nullable Resource<Image> trimBase();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle extends Minecraft2620Platform.ImagesParticle {

        @Nullable Resource<Image> orangePoplar1();

        @Nullable Resource<Image> orangePoplar2();

        @Nullable Resource<Image> orangePoplar3();

        @Nullable Resource<Image> orangePoplar4();

        @Nullable Resource<Image> redPoplar1();

        @Nullable Resource<Image> redPoplar2();

        @Nullable Resource<Image> redPoplar3();

        @Nullable Resource<Image> redPoplar4();

        @Nullable Resource<Image> yellowPoplar1();

        @Nullable Resource<Image> yellowPoplar2();

        @Nullable Resource<Image> yellowPoplar3();

        @Nullable Resource<Image> yellowPoplar4();

    }

    @ApiStatus.NonExtendable
    interface ImagesTrims {

        @Nullable Resource<Image> entityHumanoidBolt();

        @Nullable Resource<Image> entityHumanoidCoast();

        @Nullable Resource<Image> entityHumanoidDune();

        @Nullable Resource<Image> entityHumanoidEye();

        @Nullable Resource<Image> entityHumanoidFlow();

        @Nullable Resource<Image> entityHumanoidHost();

        @Nullable Resource<Image> entityHumanoidRaiser();

        @Nullable Resource<Image> entityHumanoidRib();

        @Nullable Resource<Image> entityHumanoidSentry();

        @Nullable Resource<Image> entityHumanoidShaper();

        @Nullable Resource<Image> entityHumanoidSilence();

        @Nullable Resource<Image> entityHumanoidSnout();

        @Nullable Resource<Image> entityHumanoidSpire();

        @Nullable Resource<Image> entityHumanoidTide();

        @Nullable Resource<Image> entityHumanoidVex();

        @Nullable Resource<Image> entityHumanoidWard();

        @Nullable Resource<Image> entityHumanoidWayfinder();

        @Nullable Resource<Image> entityHumanoidWild();

        @Nullable Resource<Image> entityHumanoidLeggingsBolt();

        @Nullable Resource<Image> entityHumanoidLeggingsCoast();

        @Nullable Resource<Image> entityHumanoidLeggingsDune();

        @Nullable Resource<Image> entityHumanoidLeggingsEye();

        @Nullable Resource<Image> entityHumanoidLeggingsFlow();

        @Nullable Resource<Image> entityHumanoidLeggingsHost();

        @Nullable Resource<Image> entityHumanoidLeggingsRaiser();

        @Nullable Resource<Image> entityHumanoidLeggingsRib();

        @Nullable Resource<Image> entityHumanoidLeggingsSentry();

        @Nullable Resource<Image> entityHumanoidLeggingsShaper();

        @Nullable Resource<Image> entityHumanoidLeggingsSilence();

        @Nullable Resource<Image> entityHumanoidLeggingsSnout();

        @Nullable Resource<Image> entityHumanoidLeggingsSpire();

        @Nullable Resource<Image> entityHumanoidLeggingsTide();

        @Nullable Resource<Image> entityHumanoidLeggingsVex();

        @Nullable Resource<Image> entityHumanoidLeggingsWard();

        @Nullable Resource<Image> entityHumanoidLeggingsWayfinder();

        @Nullable Resource<Image> entityHumanoidLeggingsWild();

        @Nullable Resource<Image> itemsBootsTrim();

        @Nullable Resource<Image> itemsChestplateTrim();

        @Nullable Resource<Image> itemsHelmetTrim();

        @Nullable Resource<Image> itemsLeggingsTrim();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> acaciaButton();

        @Nullable Resource<Model> acaciaButtonInventory();

        @Nullable Resource<Model> acaciaButtonPressed();

        @Nullable Resource<Model> acaciaDoorBottomLeft();

        @Nullable Resource<Model> acaciaDoorBottomLeftOpen();

        @Nullable Resource<Model> acaciaDoorBottomRight();

        @Nullable Resource<Model> acaciaDoorBottomRightOpen();

        @Nullable Resource<Model> acaciaDoorTopLeft();

        @Nullable Resource<Model> acaciaDoorTopLeftOpen();

        @Nullable Resource<Model> acaciaDoorTopRight();

        @Nullable Resource<Model> acaciaDoorTopRightOpen();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaFenceGateOpen();

        @Nullable Resource<Model> acaciaFenceGateWall();

        @Nullable Resource<Model> acaciaFenceGateWallOpen();

        @Nullable Resource<Model> acaciaFenceInventory();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaFenceSide();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot0();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot1();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot2();

        @Nullable Resource<Model> acaciaHangingSignAttachedRot3();

        @Nullable Resource<Model> acaciaHangingSignRot0();

        @Nullable Resource<Model> acaciaHangingSignRot1();

        @Nullable Resource<Model> acaciaHangingSignRot2();

        @Nullable Resource<Model> acaciaHangingSignRot3();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaLogHorizontal();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaPressurePlate();

        @Nullable Resource<Model> acaciaPressurePlateDown();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaShelf();

        @Nullable Resource<Model> acaciaShelfCenter();

        @Nullable Resource<Model> acaciaShelfInventory();

        @Nullable Resource<Model> acaciaShelfLeft();

        @Nullable Resource<Model> acaciaShelfRight();

        @Nullable Resource<Model> acaciaShelfUnconnected();

        @Nullable Resource<Model> acaciaShelfUnpowered();

        @Nullable Resource<Model> acaciaSignRot0();

        @Nullable Resource<Model> acaciaSignRot1();

        @Nullable Resource<Model> acaciaSignRot2();

        @Nullable Resource<Model> acaciaSignRot3();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaSlabTop();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaStairsInner();

        @Nullable Resource<Model> acaciaStairsOuter();

        @Nullable Resource<Model> acaciaTrapdoorBottom();

        @Nullable Resource<Model> acaciaTrapdoorOpen();

        @Nullable Resource<Model> acaciaTrapdoorTop();

        @Nullable Resource<Model> acaciaWallHangingSign();

        @Nullable Resource<Model> acaciaWallSign();

        @Nullable Resource<Model> acaciaWood();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> activatorRailOn();

        @Nullable Resource<Model> activatorRailOnRaisedNe();

        @Nullable Resource<Model> activatorRailOnRaisedSw();

        @Nullable Resource<Model> activatorRailRaisedNe();

        @Nullable Resource<Model> activatorRailRaisedSw();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBlock();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> ancientDebris();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSlab();

        @Nullable Resource<Model> andesiteSlabTop();

        @Nullable Resource<Model> andesiteStairs();

        @Nullable Resource<Model> andesiteStairsInner();

        @Nullable Resource<Model> andesiteStairsOuter();

        @Nullable Resource<Model> andesiteWallInventory();

        @Nullable Resource<Model> andesiteWallPost();

        @Nullable Resource<Model> andesiteWallSide();

        @Nullable Resource<Model> andesiteWallSideTall();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> attachedMelonStem();

        @Nullable Resource<Model> attachedPumpkinStem();

        @Nullable Resource<Model> azalea();

        @Nullable Resource<Model> azaleaLeaves();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bamboo1Age0();

        @Nullable Resource<Model> bamboo1Age1();

        @Nullable Resource<Model> bamboo2Age0();

        @Nullable Resource<Model> bamboo2Age1();

        @Nullable Resource<Model> bamboo3Age0();

        @Nullable Resource<Model> bamboo3Age1();

        @Nullable Resource<Model> bamboo4Age0();

        @Nullable Resource<Model> bamboo4Age1();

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

        @Nullable Resource<Model> bambooHangingSignAttachedRot0();

        @Nullable Resource<Model> bambooHangingSignAttachedRot1();

        @Nullable Resource<Model> bambooHangingSignAttachedRot2();

        @Nullable Resource<Model> bambooHangingSignAttachedRot3();

        @Nullable Resource<Model> bambooHangingSignRot0();

        @Nullable Resource<Model> bambooHangingSignRot1();

        @Nullable Resource<Model> bambooHangingSignRot2();

        @Nullable Resource<Model> bambooHangingSignRot3();

        @Nullable Resource<Model> bambooLargeLeaves();

        @Nullable Resource<Model> bambooMosaic();

        @Nullable Resource<Model> bambooMosaicSlab();

        @Nullable Resource<Model> bambooMosaicSlabTop();

        @Nullable Resource<Model> bambooMosaicStairs();

        @Nullable Resource<Model> bambooMosaicStairsInner();

        @Nullable Resource<Model> bambooMosaicStairsOuter();

        @Nullable Resource<Model> bambooPlanks();

        @Nullable Resource<Model> bambooPressurePlate();

        @Nullable Resource<Model> bambooPressurePlateDown();

        @Nullable Resource<Model> bambooSapling();

        @Nullable Resource<Model> bambooShelf();

        @Nullable Resource<Model> bambooShelfCenter();

        @Nullable Resource<Model> bambooShelfInventory();

        @Nullable Resource<Model> bambooShelfLeft();

        @Nullable Resource<Model> bambooShelfRight();

        @Nullable Resource<Model> bambooShelfUnconnected();

        @Nullable Resource<Model> bambooShelfUnpowered();

        @Nullable Resource<Model> bambooSignRot0();

        @Nullable Resource<Model> bambooSignRot1();

        @Nullable Resource<Model> bambooSignRot2();

        @Nullable Resource<Model> bambooSignRot3();

        @Nullable Resource<Model> bambooSlab();

        @Nullable Resource<Model> bambooSlabTop();

        @Nullable Resource<Model> bambooSmallLeaves();

        @Nullable Resource<Model> bambooStairs();

        @Nullable Resource<Model> bambooStairsInner();

        @Nullable Resource<Model> bambooStairsOuter();

        @Nullable Resource<Model> bambooTrapdoorBottom();

        @Nullable Resource<Model> bambooTrapdoorOpen();

        @Nullable Resource<Model> bambooTrapdoorTop();

        @Nullable Resource<Model> bambooWallHangingSign();

        @Nullable Resource<Model> bambooWallSign();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrel();

        @Nullable Resource<Model> barrelOpen();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> basalt();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> beeNestEmpty();

        @Nullable Resource<Model> beeNestHoney();

        @Nullable Resource<Model> beehiveEmpty();

        @Nullable Resource<Model> beehiveHoney();

        @Nullable Resource<Model> beetrootsStage0();

        @Nullable Resource<Model> beetrootsStage1();

        @Nullable Resource<Model> beetrootsStage2();

        @Nullable Resource<Model> beetrootsStage3();

        @Nullable Resource<Model> bellBetweenWalls();

        @Nullable Resource<Model> bellCeiling();

        @Nullable Resource<Model> bellFloor();

        @Nullable Resource<Model> bellWall();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> bigDripleafFullTilt();

        @Nullable Resource<Model> bigDripleafPartialTilt();

        @Nullable Resource<Model> bigDripleafStem();

        @Nullable Resource<Model> birchButton();

        @Nullable Resource<Model> birchButtonInventory();

        @Nullable Resource<Model> birchButtonPressed();

        @Nullable Resource<Model> birchDoorBottomLeft();

        @Nullable Resource<Model> birchDoorBottomLeftOpen();

        @Nullable Resource<Model> birchDoorBottomRight();

        @Nullable Resource<Model> birchDoorBottomRightOpen();

        @Nullable Resource<Model> birchDoorTopLeft();

        @Nullable Resource<Model> birchDoorTopLeftOpen();

        @Nullable Resource<Model> birchDoorTopRight();

        @Nullable Resource<Model> birchDoorTopRightOpen();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceGateWall();

        @Nullable Resource<Model> birchFenceGateWallOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchFenceSide();

        @Nullable Resource<Model> birchHangingSignAttachedRot0();

        @Nullable Resource<Model> birchHangingSignAttachedRot1();

        @Nullable Resource<Model> birchHangingSignAttachedRot2();

        @Nullable Resource<Model> birchHangingSignAttachedRot3();

        @Nullable Resource<Model> birchHangingSignRot0();

        @Nullable Resource<Model> birchHangingSignRot1();

        @Nullable Resource<Model> birchHangingSignRot2();

        @Nullable Resource<Model> birchHangingSignRot3();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchLogHorizontal();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchPressurePlate();

        @Nullable Resource<Model> birchPressurePlateDown();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchShelf();

        @Nullable Resource<Model> birchShelfCenter();

        @Nullable Resource<Model> birchShelfInventory();

        @Nullable Resource<Model> birchShelfLeft();

        @Nullable Resource<Model> birchShelfRight();

        @Nullable Resource<Model> birchShelfUnconnected();

        @Nullable Resource<Model> birchShelfUnpowered();

        @Nullable Resource<Model> birchSignRot0();

        @Nullable Resource<Model> birchSignRot1();

        @Nullable Resource<Model> birchSignRot2();

        @Nullable Resource<Model> birchSignRot3();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchSlabTop();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchStairsInner();

        @Nullable Resource<Model> birchStairsOuter();

        @Nullable Resource<Model> birchTrapdoorBottom();

        @Nullable Resource<Model> birchTrapdoorOpen();

        @Nullable Resource<Model> birchTrapdoorTop();

        @Nullable Resource<Model> birchWallHangingSign();

        @Nullable Resource<Model> birchWallSign();

        @Nullable Resource<Model> birchWood();

        @Nullable Resource<Model> blackBedFoot();

        @Nullable Resource<Model> blackBedHead();

        @Nullable Resource<Model> blackCandleCake();

        @Nullable Resource<Model> blackCandleCakeLit();

        @Nullable Resource<Model> blackCandleFourCandles();

        @Nullable Resource<Model> blackCandleFourCandlesLit();

        @Nullable Resource<Model> blackCandleOneCandle();

        @Nullable Resource<Model> blackCandleOneCandleLit();

        @Nullable Resource<Model> blackCandleThreeCandles();

        @Nullable Resource<Model> blackCandleThreeCandlesLit();

        @Nullable Resource<Model> blackCandleTwoCandles();

        @Nullable Resource<Model> blackCandleTwoCandlesLit();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackConcrete();

        @Nullable Resource<Model> blackConcretePowder();

        @Nullable Resource<Model> blackConcreteSlab();

        @Nullable Resource<Model> blackConcreteSlabTop();

        @Nullable Resource<Model> blackConcreteStairs();

        @Nullable Resource<Model> blackConcreteStairsInner();

        @Nullable Resource<Model> blackConcreteStairsOuter();

        @Nullable Resource<Model> blackGlazedTerracotta();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPaneNoside();

        @Nullable Resource<Model> blackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blackStainedGlassPanePost();

        @Nullable Resource<Model> blackStainedGlassPaneSide();

        @Nullable Resource<Model> blackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blackTerracotta();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blackWoolSlab();

        @Nullable Resource<Model> blackWoolSlabTop();

        @Nullable Resource<Model> blackWoolStairs();

        @Nullable Resource<Model> blackWoolStairsInner();

        @Nullable Resource<Model> blackWoolStairsOuter();

        @Nullable Resource<Model> blackstone();

        @Nullable Resource<Model> blackstoneSlab();

        @Nullable Resource<Model> blackstoneSlabTop();

        @Nullable Resource<Model> blackstoneStairs();

        @Nullable Resource<Model> blackstoneStairsInner();

        @Nullable Resource<Model> blackstoneStairsOuter();

        @Nullable Resource<Model> blackstoneWallInventory();

        @Nullable Resource<Model> blackstoneWallPost();

        @Nullable Resource<Model> blackstoneWallSide();

        @Nullable Resource<Model> blackstoneWallSideTall();

        @Nullable Resource<Model> blastFurnace();

        @Nullable Resource<Model> blastFurnaceOn();

        @Nullable Resource<Model> block();

        @Nullable Resource<Model> blueBedFoot();

        @Nullable Resource<Model> blueBedHead();

        @Nullable Resource<Model> blueCandleCake();

        @Nullable Resource<Model> blueCandleCakeLit();

        @Nullable Resource<Model> blueCandleFourCandles();

        @Nullable Resource<Model> blueCandleFourCandlesLit();

        @Nullable Resource<Model> blueCandleOneCandle();

        @Nullable Resource<Model> blueCandleOneCandleLit();

        @Nullable Resource<Model> blueCandleThreeCandles();

        @Nullable Resource<Model> blueCandleThreeCandlesLit();

        @Nullable Resource<Model> blueCandleTwoCandles();

        @Nullable Resource<Model> blueCandleTwoCandlesLit();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueConcrete();

        @Nullable Resource<Model> blueConcretePowder();

        @Nullable Resource<Model> blueConcreteSlab();

        @Nullable Resource<Model> blueConcreteSlabTop();

        @Nullable Resource<Model> blueConcreteStairs();

        @Nullable Resource<Model> blueConcreteStairsInner();

        @Nullable Resource<Model> blueConcreteStairsOuter();

        @Nullable Resource<Model> blueGlazedTerracotta();

        @Nullable Resource<Model> blueIce();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPaneNoside();

        @Nullable Resource<Model> blueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blueStainedGlassPanePost();

        @Nullable Resource<Model> blueStainedGlassPaneSide();

        @Nullable Resource<Model> blueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blueTerracotta();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> blueWoolSlab();

        @Nullable Resource<Model> blueWoolSlabTop();

        @Nullable Resource<Model> blueWoolStairs();

        @Nullable Resource<Model> blueWoolStairsInner();

        @Nullable Resource<Model> blueWoolStairsOuter();

        @Nullable Resource<Model> boneBlock();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralBlock();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> brainCoralWallFan();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brewingStandBottle0();

        @Nullable Resource<Model> brewingStandBottle1();

        @Nullable Resource<Model> brewingStandBottle2();

        @Nullable Resource<Model> brewingStandEmpty0();

        @Nullable Resource<Model> brewingStandEmpty1();

        @Nullable Resource<Model> brewingStandEmpty2();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickSlabTop();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brickStairsInner();

        @Nullable Resource<Model> brickStairsOuter();

        @Nullable Resource<Model> brickWallInventory();

        @Nullable Resource<Model> brickWallPost();

        @Nullable Resource<Model> brickWallSide();

        @Nullable Resource<Model> brickWallSideTall();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brownBedFoot();

        @Nullable Resource<Model> brownBedHead();

        @Nullable Resource<Model> brownCandleCake();

        @Nullable Resource<Model> brownCandleCakeLit();

        @Nullable Resource<Model> brownCandleFourCandles();

        @Nullable Resource<Model> brownCandleFourCandlesLit();

        @Nullable Resource<Model> brownCandleOneCandle();

        @Nullable Resource<Model> brownCandleOneCandleLit();

        @Nullable Resource<Model> brownCandleThreeCandles();

        @Nullable Resource<Model> brownCandleThreeCandlesLit();

        @Nullable Resource<Model> brownCandleTwoCandles();

        @Nullable Resource<Model> brownCandleTwoCandlesLit();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownConcrete();

        @Nullable Resource<Model> brownConcretePowder();

        @Nullable Resource<Model> brownConcreteSlab();

        @Nullable Resource<Model> brownConcreteSlabTop();

        @Nullable Resource<Model> brownConcreteStairs();

        @Nullable Resource<Model> brownConcreteStairsInner();

        @Nullable Resource<Model> brownConcreteStairsOuter();

        @Nullable Resource<Model> brownGlazedTerracotta();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownMushroomBlockInventory();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPaneNoside();

        @Nullable Resource<Model> brownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> brownStainedGlassPanePost();

        @Nullable Resource<Model> brownStainedGlassPaneSide();

        @Nullable Resource<Model> brownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> brownTerracotta();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> brownWoolSlab();

        @Nullable Resource<Model> brownWoolSlabTop();

        @Nullable Resource<Model> brownWoolStairs();

        @Nullable Resource<Model> brownWoolStairsInner();

        @Nullable Resource<Model> brownWoolStairsOuter();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralBlock();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bubbleCoralWallFan();

        @Nullable Resource<Model> buddingAmethyst();

        @Nullable Resource<Model> bush();

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cactusFlower();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> calcite();

        @Nullable Resource<Model> calibratedSculkSensor();

        @Nullable Resource<Model> calibratedSculkSensorActive();

        @Nullable Resource<Model> calibratedSculkSensorInactive();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> campfireOff();

        @Nullable Resource<Model> candleCake();

        @Nullable Resource<Model> candleCakeLit();

        @Nullable Resource<Model> candleFourCandles();

        @Nullable Resource<Model> candleFourCandlesLit();

        @Nullable Resource<Model> candleOneCandle();

        @Nullable Resource<Model> candleOneCandleLit();

        @Nullable Resource<Model> candleThreeCandles();

        @Nullable Resource<Model> candleThreeCandlesLit();

        @Nullable Resource<Model> candleTwoCandles();

        @Nullable Resource<Model> candleTwoCandlesLit();

        @Nullable Resource<Model> carpet();

        @Nullable Resource<Model> carrotsStage0();

        @Nullable Resource<Model> carrotsStage1();

        @Nullable Resource<Model> carrotsStage2();

        @Nullable Resource<Model> carrotsStage3();

        @Nullable Resource<Model> cartographyTable();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveVines();

        @Nullable Resource<Model> caveVinesLit();

        @Nullable Resource<Model> caveVinesPlant();

        @Nullable Resource<Model> caveVinesPlantLit();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainCommandBlockConditional();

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

        @Nullable Resource<Model> cherryHangingSignAttachedRot0();

        @Nullable Resource<Model> cherryHangingSignAttachedRot1();

        @Nullable Resource<Model> cherryHangingSignAttachedRot2();

        @Nullable Resource<Model> cherryHangingSignAttachedRot3();

        @Nullable Resource<Model> cherryHangingSignRot0();

        @Nullable Resource<Model> cherryHangingSignRot1();

        @Nullable Resource<Model> cherryHangingSignRot2();

        @Nullable Resource<Model> cherryHangingSignRot3();

        @Nullable Resource<Model> cherryLeaves();

        @Nullable Resource<Model> cherryLog();

        @Nullable Resource<Model> cherryLogX();

        @Nullable Resource<Model> cherryLogY();

        @Nullable Resource<Model> cherryLogZ();

        @Nullable Resource<Model> cherryPlanks();

        @Nullable Resource<Model> cherryPressurePlate();

        @Nullable Resource<Model> cherryPressurePlateDown();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherryShelf();

        @Nullable Resource<Model> cherryShelfCenter();

        @Nullable Resource<Model> cherryShelfInventory();

        @Nullable Resource<Model> cherryShelfLeft();

        @Nullable Resource<Model> cherryShelfRight();

        @Nullable Resource<Model> cherryShelfUnconnected();

        @Nullable Resource<Model> cherryShelfUnpowered();

        @Nullable Resource<Model> cherrySignRot0();

        @Nullable Resource<Model> cherrySignRot1();

        @Nullable Resource<Model> cherrySignRot2();

        @Nullable Resource<Model> cherrySignRot3();

        @Nullable Resource<Model> cherrySlab();

        @Nullable Resource<Model> cherrySlabTop();

        @Nullable Resource<Model> cherryStairs();

        @Nullable Resource<Model> cherryStairsInner();

        @Nullable Resource<Model> cherryStairsOuter();

        @Nullable Resource<Model> cherryTrapdoorBottom();

        @Nullable Resource<Model> cherryTrapdoorOpen();

        @Nullable Resource<Model> cherryTrapdoorTop();

        @Nullable Resource<Model> cherryWallHangingSign();

        @Nullable Resource<Model> cherryWallSign();

        @Nullable Resource<Model> cherryWood();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chippedAnvil();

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

        @Nullable Resource<Model> chiseledCinnabar();

        @Nullable Resource<Model> chiseledCopper();

        @Nullable Resource<Model> chiseledDeepslate();

        @Nullable Resource<Model> chiseledNetherBricks();

        @Nullable Resource<Model> chiseledPolishedBlackstone();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledResinBricks();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> chiseledSulfur();

        @Nullable Resource<Model> chiseledTuff();

        @Nullable Resource<Model> chiseledTuffBricks();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFlowerDead();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> chorusPlantNoside();

        @Nullable Resource<Model> chorusPlantNoside1();

        @Nullable Resource<Model> chorusPlantNoside2();

        @Nullable Resource<Model> chorusPlantNoside3();

        @Nullable Resource<Model> chorusPlantSide();

        @Nullable Resource<Model> cinnabar();

        @Nullable Resource<Model> cinnabarBrickSlab();

        @Nullable Resource<Model> cinnabarBrickSlabTop();

        @Nullable Resource<Model> cinnabarBrickStairs();

        @Nullable Resource<Model> cinnabarBrickStairsInner();

        @Nullable Resource<Model> cinnabarBrickStairsOuter();

        @Nullable Resource<Model> cinnabarBrickWallInventory();

        @Nullable Resource<Model> cinnabarBrickWallPost();

        @Nullable Resource<Model> cinnabarBrickWallSide();

        @Nullable Resource<Model> cinnabarBrickWallSideTall();

        @Nullable Resource<Model> cinnabarBricks();

        @Nullable Resource<Model> cinnabarSlab();

        @Nullable Resource<Model> cinnabarSlabTop();

        @Nullable Resource<Model> cinnabarStairs();

        @Nullable Resource<Model> cinnabarStairsInner();

        @Nullable Resource<Model> cinnabarStairsOuter();

        @Nullable Resource<Model> cinnabarWallInventory();

        @Nullable Resource<Model> cinnabarWallPost();

        @Nullable Resource<Model> cinnabarWallSide();

        @Nullable Resource<Model> cinnabarWallSideTall();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobbledDeepslate();

        @Nullable Resource<Model> cobbledDeepslateSlab();

        @Nullable Resource<Model> cobbledDeepslateSlabTop();

        @Nullable Resource<Model> cobbledDeepslateStairs();

        @Nullable Resource<Model> cobbledDeepslateStairsInner();

        @Nullable Resource<Model> cobbledDeepslateStairsOuter();

        @Nullable Resource<Model> cobbledDeepslateWallInventory();

        @Nullable Resource<Model> cobbledDeepslateWallPost();

        @Nullable Resource<Model> cobbledDeepslateWallSide();

        @Nullable Resource<Model> cobbledDeepslateWallSideTall();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneSlabTop();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobblestoneStairsInner();

        @Nullable Resource<Model> cobblestoneStairsOuter();

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cobblestoneWallSide();

        @Nullable Resource<Model> cobblestoneWallSideTall();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaStage0();

        @Nullable Resource<Model> cocoaStage1();

        @Nullable Resource<Model> cocoaStage2();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockConditional();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> comparatorOn();

        @Nullable Resource<Model> comparatorOnSubtract();

        @Nullable Resource<Model> comparatorSubtract();

        @Nullable Resource<Model> composter();

        @Nullable Resource<Model> composterContents1();

        @Nullable Resource<Model> composterContents2();

        @Nullable Resource<Model> composterContents3();

        @Nullable Resource<Model> composterContents4();

        @Nullable Resource<Model> composterContents5();

        @Nullable Resource<Model> composterContents6();

        @Nullable Resource<Model> composterContents7();

        @Nullable Resource<Model> composterContentsReady();

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> copperBarsCap();

        @Nullable Resource<Model> copperBarsCapAlt();

        @Nullable Resource<Model> copperBarsPost();

        @Nullable Resource<Model> copperBarsPostEnds();

        @Nullable Resource<Model> copperBarsSide();

        @Nullable Resource<Model> copperBarsSideAlt();

        @Nullable Resource<Model> copperBlock();

        @Nullable Resource<Model> copperBulb();

        @Nullable Resource<Model> copperBulbLit();

        @Nullable Resource<Model> copperBulbLitPowered();

        @Nullable Resource<Model> copperBulbPowered();

        @Nullable Resource<Model> copperChain();

        @Nullable Resource<Model> copperChest();

        @Nullable Resource<Model> copperDoorBottomLeft();

        @Nullable Resource<Model> copperDoorBottomLeftOpen();

        @Nullable Resource<Model> copperDoorBottomRight();

        @Nullable Resource<Model> copperDoorBottomRightOpen();

        @Nullable Resource<Model> copperDoorTopLeft();

        @Nullable Resource<Model> copperDoorTopLeftOpen();

        @Nullable Resource<Model> copperDoorTopRight();

        @Nullable Resource<Model> copperDoorTopRightOpen();

        @Nullable Resource<Model> copperGolemStatue();

        @Nullable Resource<Model> copperGrate();

        @Nullable Resource<Model> copperLantern();

        @Nullable Resource<Model> copperLanternHanging();

        @Nullable Resource<Model> copperOre();

        @Nullable Resource<Model> copperTorch();

        @Nullable Resource<Model> copperTrapdoorBottom();

        @Nullable Resource<Model> copperTrapdoorOpen();

        @Nullable Resource<Model> copperTrapdoorTop();

        @Nullable Resource<Model> copperWallTorch();

        @Nullable Resource<Model> coralFan();

        @Nullable Resource<Model> coralWallFan();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> crackedDeepslateBricks();

        @Nullable Resource<Model> crackedDeepslateTiles();

        @Nullable Resource<Model> crackedNetherBricks();

        @Nullable Resource<Model> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> crafter();

        @Nullable Resource<Model> crafterCrafting();

        @Nullable Resource<Model> crafterCraftingTriggered();

        @Nullable Resource<Model> crafterTriggered();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> creakingHeart();

        @Nullable Resource<Model> creakingHeartAwake();

        @Nullable Resource<Model> creakingHeartAwakeHorizontal();

        @Nullable Resource<Model> creakingHeartDormant();

        @Nullable Resource<Model> creakingHeartDormantHorizontal();

        @Nullable Resource<Model> creakingHeartHorizontal();

        @Nullable Resource<Model> crimsonButton();

        @Nullable Resource<Model> crimsonButtonInventory();

        @Nullable Resource<Model> crimsonButtonPressed();

        @Nullable Resource<Model> crimsonDoorBottomLeft();

        @Nullable Resource<Model> crimsonDoorBottomLeftOpen();

        @Nullable Resource<Model> crimsonDoorBottomRight();

        @Nullable Resource<Model> crimsonDoorBottomRightOpen();

        @Nullable Resource<Model> crimsonDoorTopLeft();

        @Nullable Resource<Model> crimsonDoorTopLeftOpen();

        @Nullable Resource<Model> crimsonDoorTopRight();

        @Nullable Resource<Model> crimsonDoorTopRightOpen();

        @Nullable Resource<Model> crimsonFenceGate();

        @Nullable Resource<Model> crimsonFenceGateOpen();

        @Nullable Resource<Model> crimsonFenceGateWall();

        @Nullable Resource<Model> crimsonFenceGateWallOpen();

        @Nullable Resource<Model> crimsonFenceInventory();

        @Nullable Resource<Model> crimsonFencePost();

        @Nullable Resource<Model> crimsonFenceSide();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot0();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot1();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot2();

        @Nullable Resource<Model> crimsonHangingSignAttachedRot3();

        @Nullable Resource<Model> crimsonHangingSignRot0();

        @Nullable Resource<Model> crimsonHangingSignRot1();

        @Nullable Resource<Model> crimsonHangingSignRot2();

        @Nullable Resource<Model> crimsonHangingSignRot3();

        @Nullable Resource<Model> crimsonHyphae();

        @Nullable Resource<Model> crimsonNylium();

        @Nullable Resource<Model> crimsonPlanks();

        @Nullable Resource<Model> crimsonPressurePlate();

        @Nullable Resource<Model> crimsonPressurePlateDown();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonShelf();

        @Nullable Resource<Model> crimsonShelfCenter();

        @Nullable Resource<Model> crimsonShelfInventory();

        @Nullable Resource<Model> crimsonShelfLeft();

        @Nullable Resource<Model> crimsonShelfRight();

        @Nullable Resource<Model> crimsonShelfUnconnected();

        @Nullable Resource<Model> crimsonShelfUnpowered();

        @Nullable Resource<Model> crimsonSignRot0();

        @Nullable Resource<Model> crimsonSignRot1();

        @Nullable Resource<Model> crimsonSignRot2();

        @Nullable Resource<Model> crimsonSignRot3();

        @Nullable Resource<Model> crimsonSlab();

        @Nullable Resource<Model> crimsonSlabTop();

        @Nullable Resource<Model> crimsonStairs();

        @Nullable Resource<Model> crimsonStairsInner();

        @Nullable Resource<Model> crimsonStairsOuter();

        @Nullable Resource<Model> crimsonStem();

        @Nullable Resource<Model> crimsonTrapdoorBottom();

        @Nullable Resource<Model> crimsonTrapdoorOpen();

        @Nullable Resource<Model> crimsonTrapdoorTop();

        @Nullable Resource<Model> crimsonWallHangingSign();

        @Nullable Resource<Model> crimsonWallSign();

        @Nullable Resource<Model> crop();

        @Nullable Resource<Model> cross();

        @Nullable Resource<Model> crossEmissive();

        @Nullable Resource<Model> cryingObsidian();

        @Nullable Resource<Model> cube();

        @Nullable Resource<Model> cubeAll();

        @Nullable Resource<Model> cubeAllInnerFaces();

        @Nullable Resource<Model> cubeBottomTop();

        @Nullable Resource<Model> cubeBottomTopInnerFaces();

        @Nullable Resource<Model> cubeColumn();

        @Nullable Resource<Model> cubeColumnHorizontal();

        @Nullable Resource<Model> cubeColumnMirrored();

        @Nullable Resource<Model> cubeColumnUvLockedX();

        @Nullable Resource<Model> cubeColumnUvLockedY();

        @Nullable Resource<Model> cubeColumnUvLockedZ();

        @Nullable Resource<Model> cubeDirectional();

        @Nullable Resource<Model> cubeMirrored();

        @Nullable Resource<Model> cubeMirroredAll();

        @Nullable Resource<Model> cubeNorthWestMirrored();

        @Nullable Resource<Model> cubeNorthWestMirroredAll();

        @Nullable Resource<Model> cubeTop();

        @Nullable Resource<Model> customFenceInventory();

        @Nullable Resource<Model> customFencePost();

        @Nullable Resource<Model> customFenceSideEast();

        @Nullable Resource<Model> customFenceSideNorth();

        @Nullable Resource<Model> customFenceSideSouth();

        @Nullable Resource<Model> customFenceSideWest();

        @Nullable Resource<Model> cutCopper();

        @Nullable Resource<Model> cutCopperSlab();

        @Nullable Resource<Model> cutCopperSlabTop();

        @Nullable Resource<Model> cutCopperStairs();

        @Nullable Resource<Model> cutCopperStairsInner();

        @Nullable Resource<Model> cutCopperStairsOuter();

        @Nullable Resource<Model> cutRedSandstone();

        @Nullable Resource<Model> cutRedSandstoneSlab();

        @Nullable Resource<Model> cutRedSandstoneSlabTop();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> cutSandstoneSlab();

        @Nullable Resource<Model> cutSandstoneSlabTop();

        @Nullable Resource<Model> cyanBedFoot();

        @Nullable Resource<Model> cyanBedHead();

        @Nullable Resource<Model> cyanCandleCake();

        @Nullable Resource<Model> cyanCandleCakeLit();

        @Nullable Resource<Model> cyanCandleFourCandles();

        @Nullable Resource<Model> cyanCandleFourCandlesLit();

        @Nullable Resource<Model> cyanCandleOneCandle();

        @Nullable Resource<Model> cyanCandleOneCandleLit();

        @Nullable Resource<Model> cyanCandleThreeCandles();

        @Nullable Resource<Model> cyanCandleThreeCandlesLit();

        @Nullable Resource<Model> cyanCandleTwoCandles();

        @Nullable Resource<Model> cyanCandleTwoCandlesLit();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanConcrete();

        @Nullable Resource<Model> cyanConcretePowder();

        @Nullable Resource<Model> cyanConcreteSlab();

        @Nullable Resource<Model> cyanConcreteSlabTop();

        @Nullable Resource<Model> cyanConcreteStairs();

        @Nullable Resource<Model> cyanConcreteStairsInner();

        @Nullable Resource<Model> cyanConcreteStairsOuter();

        @Nullable Resource<Model> cyanGlazedTerracotta();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPaneNoside();

        @Nullable Resource<Model> cyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> cyanStainedGlassPanePost();

        @Nullable Resource<Model> cyanStainedGlassPaneSide();

        @Nullable Resource<Model> cyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> cyanTerracotta();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> cyanWoolSlab();

        @Nullable Resource<Model> cyanWoolSlabTop();

        @Nullable Resource<Model> cyanWoolStairs();

        @Nullable Resource<Model> cyanWoolStairsInner();

        @Nullable Resource<Model> cyanWoolStairsOuter();

        @Nullable Resource<Model> damagedAnvil();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakButton();

        @Nullable Resource<Model> darkOakButtonInventory();

        @Nullable Resource<Model> darkOakButtonPressed();

        @Nullable Resource<Model> darkOakDoorBottomLeft();

        @Nullable Resource<Model> darkOakDoorBottomLeftOpen();

        @Nullable Resource<Model> darkOakDoorBottomRight();

        @Nullable Resource<Model> darkOakDoorBottomRightOpen();

        @Nullable Resource<Model> darkOakDoorTopLeft();

        @Nullable Resource<Model> darkOakDoorTopLeftOpen();

        @Nullable Resource<Model> darkOakDoorTopRight();

        @Nullable Resource<Model> darkOakDoorTopRightOpen();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakFenceGateOpen();

        @Nullable Resource<Model> darkOakFenceGateWall();

        @Nullable Resource<Model> darkOakFenceGateWallOpen();

        @Nullable Resource<Model> darkOakFenceInventory();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakFenceSide();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot0();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot1();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot2();

        @Nullable Resource<Model> darkOakHangingSignAttachedRot3();

        @Nullable Resource<Model> darkOakHangingSignRot0();

        @Nullable Resource<Model> darkOakHangingSignRot1();

        @Nullable Resource<Model> darkOakHangingSignRot2();

        @Nullable Resource<Model> darkOakHangingSignRot3();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakLogHorizontal();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakPressurePlate();

        @Nullable Resource<Model> darkOakPressurePlateDown();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakShelf();

        @Nullable Resource<Model> darkOakShelfCenter();

        @Nullable Resource<Model> darkOakShelfInventory();

        @Nullable Resource<Model> darkOakShelfLeft();

        @Nullable Resource<Model> darkOakShelfRight();

        @Nullable Resource<Model> darkOakShelfUnconnected();

        @Nullable Resource<Model> darkOakShelfUnpowered();

        @Nullable Resource<Model> darkOakSignRot0();

        @Nullable Resource<Model> darkOakSignRot1();

        @Nullable Resource<Model> darkOakSignRot2();

        @Nullable Resource<Model> darkOakSignRot3();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakSlabTop();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakStairsInner();

        @Nullable Resource<Model> darkOakStairsOuter();

        @Nullable Resource<Model> darkOakTrapdoorBottom();

        @Nullable Resource<Model> darkOakTrapdoorOpen();

        @Nullable Resource<Model> darkOakTrapdoorTop();

        @Nullable Resource<Model> darkOakWallHangingSign();

        @Nullable Resource<Model> darkOakWallSign();

        @Nullable Resource<Model> darkOakWood();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> darkPrismarineSlab();

        @Nullable Resource<Model> darkPrismarineSlabTop();

        @Nullable Resource<Model> darkPrismarineStairs();

        @Nullable Resource<Model> darkPrismarineStairsInner();

        @Nullable Resource<Model> darkPrismarineStairsOuter();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> daylightDetectorInverted();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralBlock();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBrainCoralWallFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralBlock();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBubbleCoralWallFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralBlock();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadFireCoralWallFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralBlock();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadHornCoralWallFan();

        @Nullable Resource<Model> deadSeaPickle();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralBlock();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> deadTubeCoralWallFan();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> deepslate();

        @Nullable Resource<Model> deepslateBrickSlab();

        @Nullable Resource<Model> deepslateBrickSlabTop();

        @Nullable Resource<Model> deepslateBrickStairs();

        @Nullable Resource<Model> deepslateBrickStairsInner();

        @Nullable Resource<Model> deepslateBrickStairsOuter();

        @Nullable Resource<Model> deepslateBrickWallInventory();

        @Nullable Resource<Model> deepslateBrickWallPost();

        @Nullable Resource<Model> deepslateBrickWallSide();

        @Nullable Resource<Model> deepslateBrickWallSideTall();

        @Nullable Resource<Model> deepslateBricks();

        @Nullable Resource<Model> deepslateCoalOre();

        @Nullable Resource<Model> deepslateCopperOre();

        @Nullable Resource<Model> deepslateDiamondOre();

        @Nullable Resource<Model> deepslateEmeraldOre();

        @Nullable Resource<Model> deepslateGoldOre();

        @Nullable Resource<Model> deepslateIronOre();

        @Nullable Resource<Model> deepslateLapisOre();

        @Nullable Resource<Model> deepslateMirrored();

        @Nullable Resource<Model> deepslateRedstoneOre();

        @Nullable Resource<Model> deepslateTileSlab();

        @Nullable Resource<Model> deepslateTileSlabTop();

        @Nullable Resource<Model> deepslateTileStairs();

        @Nullable Resource<Model> deepslateTileStairsInner();

        @Nullable Resource<Model> deepslateTileStairsOuter();

        @Nullable Resource<Model> deepslateTileWallInventory();

        @Nullable Resource<Model> deepslateTileWallPost();

        @Nullable Resource<Model> deepslateTileWallSide();

        @Nullable Resource<Model> deepslateTileWallSideTall();

        @Nullable Resource<Model> deepslateTiles();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> detectorRailOn();

        @Nullable Resource<Model> detectorRailOnRaisedNe();

        @Nullable Resource<Model> detectorRailOnRaisedSw();

        @Nullable Resource<Model> detectorRailRaisedNe();

        @Nullable Resource<Model> detectorRailRaisedSw();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSlab();

        @Nullable Resource<Model> dioriteSlabTop();

        @Nullable Resource<Model> dioriteStairs();

        @Nullable Resource<Model> dioriteStairsInner();

        @Nullable Resource<Model> dioriteStairsOuter();

        @Nullable Resource<Model> dioriteWallInventory();

        @Nullable Resource<Model> dioriteWallPost();

        @Nullable Resource<Model> dioriteWallSide();

        @Nullable Resource<Model> dioriteWallSideTall();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dirtPath();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dispenserVertical();

        @Nullable Resource<Model> doorBottomLeft();

        @Nullable Resource<Model> doorBottomLeftOpen();

        @Nullable Resource<Model> doorBottomRight();

        @Nullable Resource<Model> doorBottomRightOpen();

        @Nullable Resource<Model> doorTopLeft();

        @Nullable Resource<Model> doorTopLeftOpen();

        @Nullable Resource<Model> doorTopRight();

        @Nullable Resource<Model> doorTopRightOpen();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> driedGhast();

        @Nullable Resource<Model> driedGhastHydration0();

        @Nullable Resource<Model> driedGhastHydration1();

        @Nullable Resource<Model> driedGhastHydration2();

        @Nullable Resource<Model> driedGhastHydration3();

        @Nullable Resource<Model> driedKelpBlock();

        @Nullable Resource<Model> dripstoneBlock();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endGateway();

        @Nullable Resource<Model> endPortal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> endStoneBrickSlab();

        @Nullable Resource<Model> endStoneBrickSlabTop();

        @Nullable Resource<Model> endStoneBrickStairs();

        @Nullable Resource<Model> endStoneBrickStairsInner();

        @Nullable Resource<Model> endStoneBrickStairsOuter();

        @Nullable Resource<Model> endStoneBrickWallInventory();

        @Nullable Resource<Model> endStoneBrickWallPost();

        @Nullable Resource<Model> endStoneBrickWallSide();

        @Nullable Resource<Model> endStoneBrickWallSideTall();

        @Nullable Resource<Model> endStoneBricks();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> exposedChiseledCopper();

        @Nullable Resource<Model> exposedCopper();

        @Nullable Resource<Model> exposedCopperBarsCap();

        @Nullable Resource<Model> exposedCopperBarsCapAlt();

        @Nullable Resource<Model> exposedCopperBarsPost();

        @Nullable Resource<Model> exposedCopperBarsPostEnds();

        @Nullable Resource<Model> exposedCopperBarsSide();

        @Nullable Resource<Model> exposedCopperBarsSideAlt();

        @Nullable Resource<Model> exposedCopperBulb();

        @Nullable Resource<Model> exposedCopperBulbLit();

        @Nullable Resource<Model> exposedCopperBulbLitPowered();

        @Nullable Resource<Model> exposedCopperBulbPowered();

        @Nullable Resource<Model> exposedCopperChain();

        @Nullable Resource<Model> exposedCopperChest();

        @Nullable Resource<Model> exposedCopperDoorBottomLeft();

        @Nullable Resource<Model> exposedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorBottomRight();

        @Nullable Resource<Model> exposedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> exposedCopperDoorTopLeft();

        @Nullable Resource<Model> exposedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> exposedCopperDoorTopRight();

        @Nullable Resource<Model> exposedCopperDoorTopRightOpen();

        @Nullable Resource<Model> exposedCopperGolemStatue();

        @Nullable Resource<Model> exposedCopperGrate();

        @Nullable Resource<Model> exposedCopperLantern();

        @Nullable Resource<Model> exposedCopperLanternHanging();

        @Nullable Resource<Model> exposedCopperTrapdoorBottom();

        @Nullable Resource<Model> exposedCopperTrapdoorOpen();

        @Nullable Resource<Model> exposedCopperTrapdoorTop();

        @Nullable Resource<Model> exposedCutCopper();

        @Nullable Resource<Model> exposedCutCopperSlab();

        @Nullable Resource<Model> exposedCutCopperSlabTop();

        @Nullable Resource<Model> exposedCutCopperStairs();

        @Nullable Resource<Model> exposedCutCopperStairsInner();

        @Nullable Resource<Model> exposedCutCopperStairsOuter();

        @Nullable Resource<Model> exposedLightningRod();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> farmlandMoist();

        @Nullable Resource<Model> fenceInventory();

        @Nullable Resource<Model> fencePost();

        @Nullable Resource<Model> fenceSide();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralBlock();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireCoralWallFan();

        @Nullable Resource<Model> fireFloor0();

        @Nullable Resource<Model> fireFloor1();

        @Nullable Resource<Model> fireSide0();

        @Nullable Resource<Model> fireSide1();

        @Nullable Resource<Model> fireSideAlt0();

        @Nullable Resource<Model> fireSideAlt1();

        @Nullable Resource<Model> fireUp0();

        @Nullable Resource<Model> fireUp1();

        @Nullable Resource<Model> fireUpAlt0();

        @Nullable Resource<Model> fireUpAlt1();

        @Nullable Resource<Model> fireflyBush();

        @Nullable Resource<Model> fletchingTable();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> flowerPotCrossEmissive();

        @Nullable Resource<Model> flowerbed1();

        @Nullable Resource<Model> flowerbed2();

        @Nullable Resource<Model> flowerbed3();

        @Nullable Resource<Model> flowerbed4();

        @Nullable Resource<Model> floweringAzalea();

        @Nullable Resource<Model> floweringAzaleaLeaves();

        @Nullable Resource<Model> fourDeadSeaPickles();

        @Nullable Resource<Model> fourSeaPickles();

        @Nullable Resource<Model> fourSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> fourTurtleEggs();

        @Nullable Resource<Model> fourVeryCrackedTurtleEggs();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> frostedIce0();

        @Nullable Resource<Model> frostedIce1();

        @Nullable Resource<Model> frostedIce2();

        @Nullable Resource<Model> frostedIce3();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceOn();

        @Nullable Resource<Model> gildedBlackstone();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassPaneNoside();

        @Nullable Resource<Model> glassPaneNosideAlt();

        @Nullable Resource<Model> glassPanePost();

        @Nullable Resource<Model> glassPaneSide();

        @Nullable Resource<Model> glassPaneSideAlt();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowItemFrameMap();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenDandelion();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSlab();

        @Nullable Resource<Model> graniteSlabTop();

        @Nullable Resource<Model> graniteStairs();

        @Nullable Resource<Model> graniteStairsInner();

        @Nullable Resource<Model> graniteStairsOuter();

        @Nullable Resource<Model> graniteWallInventory();

        @Nullable Resource<Model> graniteWallPost();

        @Nullable Resource<Model> graniteWallSide();

        @Nullable Resource<Model> graniteWallSideTall();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> grassBlockSnow();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayBedFoot();

        @Nullable Resource<Model> grayBedHead();

        @Nullable Resource<Model> grayCandleCake();

        @Nullable Resource<Model> grayCandleCakeLit();

        @Nullable Resource<Model> grayCandleFourCandles();

        @Nullable Resource<Model> grayCandleFourCandlesLit();

        @Nullable Resource<Model> grayCandleOneCandle();

        @Nullable Resource<Model> grayCandleOneCandleLit();

        @Nullable Resource<Model> grayCandleThreeCandles();

        @Nullable Resource<Model> grayCandleThreeCandlesLit();

        @Nullable Resource<Model> grayCandleTwoCandles();

        @Nullable Resource<Model> grayCandleTwoCandlesLit();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayConcrete();

        @Nullable Resource<Model> grayConcretePowder();

        @Nullable Resource<Model> grayConcreteSlab();

        @Nullable Resource<Model> grayConcreteSlabTop();

        @Nullable Resource<Model> grayConcreteStairs();

        @Nullable Resource<Model> grayConcreteStairsInner();

        @Nullable Resource<Model> grayConcreteStairsOuter();

        @Nullable Resource<Model> grayGlazedTerracotta();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPaneNoside();

        @Nullable Resource<Model> grayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> grayStainedGlassPanePost();

        @Nullable Resource<Model> grayStainedGlassPaneSide();

        @Nullable Resource<Model> grayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> grayTerracotta();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> grayWoolSlab();

        @Nullable Resource<Model> grayWoolSlabTop();

        @Nullable Resource<Model> grayWoolStairs();

        @Nullable Resource<Model> grayWoolStairsInner();

        @Nullable Resource<Model> grayWoolStairsOuter();

        @Nullable Resource<Model> greenBedFoot();

        @Nullable Resource<Model> greenBedHead();

        @Nullable Resource<Model> greenCandleCake();

        @Nullable Resource<Model> greenCandleCakeLit();

        @Nullable Resource<Model> greenCandleFourCandles();

        @Nullable Resource<Model> greenCandleFourCandlesLit();

        @Nullable Resource<Model> greenCandleOneCandle();

        @Nullable Resource<Model> greenCandleOneCandleLit();

        @Nullable Resource<Model> greenCandleThreeCandles();

        @Nullable Resource<Model> greenCandleThreeCandlesLit();

        @Nullable Resource<Model> greenCandleTwoCandles();

        @Nullable Resource<Model> greenCandleTwoCandlesLit();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenConcrete();

        @Nullable Resource<Model> greenConcretePowder();

        @Nullable Resource<Model> greenConcreteSlab();

        @Nullable Resource<Model> greenConcreteSlabTop();

        @Nullable Resource<Model> greenConcreteStairs();

        @Nullable Resource<Model> greenConcreteStairsInner();

        @Nullable Resource<Model> greenConcreteStairsOuter();

        @Nullable Resource<Model> greenGlazedTerracotta();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPaneNoside();

        @Nullable Resource<Model> greenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> greenStainedGlassPanePost();

        @Nullable Resource<Model> greenStainedGlassPaneSide();

        @Nullable Resource<Model> greenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> greenTerracotta();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> greenWoolSlab();

        @Nullable Resource<Model> greenWoolSlabTop();

        @Nullable Resource<Model> greenWoolStairs();

        @Nullable Resource<Model> greenWoolStairsInner();

        @Nullable Resource<Model> greenWoolStairsOuter();

        @Nullable Resource<Model> grindstone();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> hayBlockHorizontal();

        @Nullable Resource<Model> heavyCore();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> heavyWeightedPressurePlateDown();

        @Nullable Resource<Model> honeyBlock();

        @Nullable Resource<Model> honeycombBlock();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperSide();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralBlock();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> hornCoralWallFan();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> innerStairs();

        @Nullable Resource<Model> ironBarsCap();

        @Nullable Resource<Model> ironBarsCapAlt();

        @Nullable Resource<Model> ironBarsPost();

        @Nullable Resource<Model> ironBarsPostEnds();

        @Nullable Resource<Model> ironBarsSide();

        @Nullable Resource<Model> ironBarsSideAlt();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironChain();

        @Nullable Resource<Model> ironDoorBottomLeft();

        @Nullable Resource<Model> ironDoorBottomLeftOpen();

        @Nullable Resource<Model> ironDoorBottomRight();

        @Nullable Resource<Model> ironDoorBottomRightOpen();

        @Nullable Resource<Model> ironDoorTopLeft();

        @Nullable Resource<Model> ironDoorTopLeftOpen();

        @Nullable Resource<Model> ironDoorTopRight();

        @Nullable Resource<Model> ironDoorTopRightOpen();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironTrapdoorBottom();

        @Nullable Resource<Model> ironTrapdoorOpen();

        @Nullable Resource<Model> ironTrapdoorTop();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> itemFrameMap();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jigsaw();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleButton();

        @Nullable Resource<Model> jungleButtonInventory();

        @Nullable Resource<Model> jungleButtonPressed();

        @Nullable Resource<Model> jungleDoorBottomLeft();

        @Nullable Resource<Model> jungleDoorBottomLeftOpen();

        @Nullable Resource<Model> jungleDoorBottomRight();

        @Nullable Resource<Model> jungleDoorBottomRightOpen();

        @Nullable Resource<Model> jungleDoorTopLeft();

        @Nullable Resource<Model> jungleDoorTopLeftOpen();

        @Nullable Resource<Model> jungleDoorTopRight();

        @Nullable Resource<Model> jungleDoorTopRightOpen();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleFenceGateOpen();

        @Nullable Resource<Model> jungleFenceGateWall();

        @Nullable Resource<Model> jungleFenceGateWallOpen();

        @Nullable Resource<Model> jungleFenceInventory();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleFenceSide();

        @Nullable Resource<Model> jungleHangingSignAttachedRot0();

        @Nullable Resource<Model> jungleHangingSignAttachedRot1();

        @Nullable Resource<Model> jungleHangingSignAttachedRot2();

        @Nullable Resource<Model> jungleHangingSignAttachedRot3();

        @Nullable Resource<Model> jungleHangingSignRot0();

        @Nullable Resource<Model> jungleHangingSignRot1();

        @Nullable Resource<Model> jungleHangingSignRot2();

        @Nullable Resource<Model> jungleHangingSignRot3();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleLogHorizontal();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> junglePressurePlate();

        @Nullable Resource<Model> junglePressurePlateDown();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleShelf();

        @Nullable Resource<Model> jungleShelfCenter();

        @Nullable Resource<Model> jungleShelfInventory();

        @Nullable Resource<Model> jungleShelfLeft();

        @Nullable Resource<Model> jungleShelfRight();

        @Nullable Resource<Model> jungleShelfUnconnected();

        @Nullable Resource<Model> jungleShelfUnpowered();

        @Nullable Resource<Model> jungleSignRot0();

        @Nullable Resource<Model> jungleSignRot1();

        @Nullable Resource<Model> jungleSignRot2();

        @Nullable Resource<Model> jungleSignRot3();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleSlabTop();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleStairsInner();

        @Nullable Resource<Model> jungleStairsOuter();

        @Nullable Resource<Model> jungleTrapdoorBottom();

        @Nullable Resource<Model> jungleTrapdoorOpen();

        @Nullable Resource<Model> jungleTrapdoorTop();

        @Nullable Resource<Model> jungleWallHangingSign();

        @Nullable Resource<Model> jungleWallSign();

        @Nullable Resource<Model> jungleWood();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> kelpPlant();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lanternHanging();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFernBottom();

        @Nullable Resource<Model> largeFernTop();

        @Nullable Resource<Model> lava();

        @Nullable Resource<Model> lavaCauldron();

        @Nullable Resource<Model> leafLitter1();

        @Nullable Resource<Model> leafLitter2();

        @Nullable Resource<Model> leafLitter3();

        @Nullable Resource<Model> leafLitter4();

        @Nullable Resource<Model> leaves();

        @Nullable Resource<Model> lectern();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> leverOn();

        @Nullable Resource<Model> light00();

        @Nullable Resource<Model> light01();

        @Nullable Resource<Model> light02();

        @Nullable Resource<Model> light03();

        @Nullable Resource<Model> light04();

        @Nullable Resource<Model> light05();

        @Nullable Resource<Model> light06();

        @Nullable Resource<Model> light07();

        @Nullable Resource<Model> light08();

        @Nullable Resource<Model> light09();

        @Nullable Resource<Model> light10();

        @Nullable Resource<Model> light11();

        @Nullable Resource<Model> light12();

        @Nullable Resource<Model> light13();

        @Nullable Resource<Model> light14();

        @Nullable Resource<Model> light15();

        @Nullable Resource<Model> lightBlueBedFoot();

        @Nullable Resource<Model> lightBlueBedHead();

        @Nullable Resource<Model> lightBlueCandleCake();

        @Nullable Resource<Model> lightBlueCandleCakeLit();

        @Nullable Resource<Model> lightBlueCandleFourCandles();

        @Nullable Resource<Model> lightBlueCandleFourCandlesLit();

        @Nullable Resource<Model> lightBlueCandleOneCandle();

        @Nullable Resource<Model> lightBlueCandleOneCandleLit();

        @Nullable Resource<Model> lightBlueCandleThreeCandles();

        @Nullable Resource<Model> lightBlueCandleThreeCandlesLit();

        @Nullable Resource<Model> lightBlueCandleTwoCandles();

        @Nullable Resource<Model> lightBlueCandleTwoCandlesLit();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueConcrete();

        @Nullable Resource<Model> lightBlueConcretePowder();

        @Nullable Resource<Model> lightBlueConcreteSlab();

        @Nullable Resource<Model> lightBlueConcreteSlabTop();

        @Nullable Resource<Model> lightBlueConcreteStairs();

        @Nullable Resource<Model> lightBlueConcreteStairsInner();

        @Nullable Resource<Model> lightBlueConcreteStairsOuter();

        @Nullable Resource<Model> lightBlueGlazedTerracotta();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightBlueStainedGlassPanePost();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightBlueTerracotta();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightBlueWoolSlab();

        @Nullable Resource<Model> lightBlueWoolSlabTop();

        @Nullable Resource<Model> lightBlueWoolStairs();

        @Nullable Resource<Model> lightBlueWoolStairsInner();

        @Nullable Resource<Model> lightBlueWoolStairsOuter();

        @Nullable Resource<Model> lightGrayBedFoot();

        @Nullable Resource<Model> lightGrayBedHead();

        @Nullable Resource<Model> lightGrayCandleCake();

        @Nullable Resource<Model> lightGrayCandleCakeLit();

        @Nullable Resource<Model> lightGrayCandleFourCandles();

        @Nullable Resource<Model> lightGrayCandleFourCandlesLit();

        @Nullable Resource<Model> lightGrayCandleOneCandle();

        @Nullable Resource<Model> lightGrayCandleOneCandleLit();

        @Nullable Resource<Model> lightGrayCandleThreeCandles();

        @Nullable Resource<Model> lightGrayCandleThreeCandlesLit();

        @Nullable Resource<Model> lightGrayCandleTwoCandles();

        @Nullable Resource<Model> lightGrayCandleTwoCandlesLit();

        @Nullable Resource<Model> lightGrayCarpet();

        @Nullable Resource<Model> lightGrayConcrete();

        @Nullable Resource<Model> lightGrayConcretePowder();

        @Nullable Resource<Model> lightGrayConcreteSlab();

        @Nullable Resource<Model> lightGrayConcreteSlabTop();

        @Nullable Resource<Model> lightGrayConcreteStairs();

        @Nullable Resource<Model> lightGrayConcreteStairsInner();

        @Nullable Resource<Model> lightGrayConcreteStairsOuter();

        @Nullable Resource<Model> lightGrayGlazedTerracotta();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlass();

        @Nullable Resource<Model> lightGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> lightGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightGrayStainedGlassPanePost();

        @Nullable Resource<Model> lightGrayStainedGlassPaneSide();

        @Nullable Resource<Model> lightGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightGrayTerracotta();

        @Nullable Resource<Model> lightGrayWool();

        @Nullable Resource<Model> lightGrayWoolSlab();

        @Nullable Resource<Model> lightGrayWoolSlabTop();

        @Nullable Resource<Model> lightGrayWoolStairs();

        @Nullable Resource<Model> lightGrayWoolStairsInner();

        @Nullable Resource<Model> lightGrayWoolStairsOuter();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> lightWeightedPressurePlateDown();

        @Nullable Resource<Model> lightningRod();

        @Nullable Resource<Model> lightningRodOn();

        @Nullable Resource<Model> lilacBottom();

        @Nullable Resource<Model> lilacTop();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBedFoot();

        @Nullable Resource<Model> limeBedHead();

        @Nullable Resource<Model> limeCandleCake();

        @Nullable Resource<Model> limeCandleCakeLit();

        @Nullable Resource<Model> limeCandleFourCandles();

        @Nullable Resource<Model> limeCandleFourCandlesLit();

        @Nullable Resource<Model> limeCandleOneCandle();

        @Nullable Resource<Model> limeCandleOneCandleLit();

        @Nullable Resource<Model> limeCandleThreeCandles();

        @Nullable Resource<Model> limeCandleThreeCandlesLit();

        @Nullable Resource<Model> limeCandleTwoCandles();

        @Nullable Resource<Model> limeCandleTwoCandlesLit();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeConcrete();

        @Nullable Resource<Model> limeConcretePowder();

        @Nullable Resource<Model> limeConcreteSlab();

        @Nullable Resource<Model> limeConcreteSlabTop();

        @Nullable Resource<Model> limeConcreteStairs();

        @Nullable Resource<Model> limeConcreteStairsInner();

        @Nullable Resource<Model> limeConcreteStairsOuter();

        @Nullable Resource<Model> limeGlazedTerracotta();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPaneNoside();

        @Nullable Resource<Model> limeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> limeStainedGlassPanePost();

        @Nullable Resource<Model> limeStainedGlassPaneSide();

        @Nullable Resource<Model> limeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> limeTerracotta();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> limeWoolSlab();

        @Nullable Resource<Model> limeWoolSlabTop();

        @Nullable Resource<Model> limeWoolStairs();

        @Nullable Resource<Model> limeWoolStairsInner();

        @Nullable Resource<Model> limeWoolStairsOuter();

        @Nullable Resource<Model> lodestone();

        @Nullable Resource<Model> loom();

        @Nullable Resource<Model> magentaBedFoot();

        @Nullable Resource<Model> magentaBedHead();

        @Nullable Resource<Model> magentaCandleCake();

        @Nullable Resource<Model> magentaCandleCakeLit();

        @Nullable Resource<Model> magentaCandleFourCandles();

        @Nullable Resource<Model> magentaCandleFourCandlesLit();

        @Nullable Resource<Model> magentaCandleOneCandle();

        @Nullable Resource<Model> magentaCandleOneCandleLit();

        @Nullable Resource<Model> magentaCandleThreeCandles();

        @Nullable Resource<Model> magentaCandleThreeCandlesLit();

        @Nullable Resource<Model> magentaCandleTwoCandles();

        @Nullable Resource<Model> magentaCandleTwoCandlesLit();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaConcrete();

        @Nullable Resource<Model> magentaConcretePowder();

        @Nullable Resource<Model> magentaConcreteSlab();

        @Nullable Resource<Model> magentaConcreteSlabTop();

        @Nullable Resource<Model> magentaConcreteStairs();

        @Nullable Resource<Model> magentaConcreteStairsInner();

        @Nullable Resource<Model> magentaConcreteStairsOuter();

        @Nullable Resource<Model> magentaGlazedTerracotta();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPaneNoside();

        @Nullable Resource<Model> magentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> magentaStainedGlassPanePost();

        @Nullable Resource<Model> magentaStainedGlassPaneSide();

        @Nullable Resource<Model> magentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> magentaTerracotta();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magentaWoolSlab();

        @Nullable Resource<Model> magentaWoolSlabTop();

        @Nullable Resource<Model> magentaWoolStairs();

        @Nullable Resource<Model> magentaWoolStairsInner();

        @Nullable Resource<Model> magentaWoolStairsOuter();

        @Nullable Resource<Model> magmaBlock();

        @Nullable Resource<Model> mangroveButton();

        @Nullable Resource<Model> mangroveButtonInventory();

        @Nullable Resource<Model> mangroveButtonPressed();

        @Nullable Resource<Model> mangroveDoorBottomLeft();

        @Nullable Resource<Model> mangroveDoorBottomLeftOpen();

        @Nullable Resource<Model> mangroveDoorBottomRight();

        @Nullable Resource<Model> mangroveDoorBottomRightOpen();

        @Nullable Resource<Model> mangroveDoorTopLeft();

        @Nullable Resource<Model> mangroveDoorTopLeftOpen();

        @Nullable Resource<Model> mangroveDoorTopRight();

        @Nullable Resource<Model> mangroveDoorTopRightOpen();

        @Nullable Resource<Model> mangroveFenceGate();

        @Nullable Resource<Model> mangroveFenceGateOpen();

        @Nullable Resource<Model> mangroveFenceGateWall();

        @Nullable Resource<Model> mangroveFenceGateWallOpen();

        @Nullable Resource<Model> mangroveFenceInventory();

        @Nullable Resource<Model> mangroveFencePost();

        @Nullable Resource<Model> mangroveFenceSide();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot0();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot1();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot2();

        @Nullable Resource<Model> mangroveHangingSignAttachedRot3();

        @Nullable Resource<Model> mangroveHangingSignRot0();

        @Nullable Resource<Model> mangroveHangingSignRot1();

        @Nullable Resource<Model> mangroveHangingSignRot2();

        @Nullable Resource<Model> mangroveHangingSignRot3();

        @Nullable Resource<Model> mangroveLeaves();

        @Nullable Resource<Model> mangroveLog();

        @Nullable Resource<Model> mangroveLogHorizontal();

        @Nullable Resource<Model> mangrovePlanks();

        @Nullable Resource<Model> mangrovePressurePlate();

        @Nullable Resource<Model> mangrovePressurePlateDown();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangrovePropaguleHanging0();

        @Nullable Resource<Model> mangrovePropaguleHanging1();

        @Nullable Resource<Model> mangrovePropaguleHanging2();

        @Nullable Resource<Model> mangrovePropaguleHanging3();

        @Nullable Resource<Model> mangrovePropaguleHanging4();

        @Nullable Resource<Model> mangroveRoots();

        @Nullable Resource<Model> mangroveShelf();

        @Nullable Resource<Model> mangroveShelfCenter();

        @Nullable Resource<Model> mangroveShelfInventory();

        @Nullable Resource<Model> mangroveShelfLeft();

        @Nullable Resource<Model> mangroveShelfRight();

        @Nullable Resource<Model> mangroveShelfUnconnected();

        @Nullable Resource<Model> mangroveShelfUnpowered();

        @Nullable Resource<Model> mangroveSignRot0();

        @Nullable Resource<Model> mangroveSignRot1();

        @Nullable Resource<Model> mangroveSignRot2();

        @Nullable Resource<Model> mangroveSignRot3();

        @Nullable Resource<Model> mangroveSlab();

        @Nullable Resource<Model> mangroveSlabTop();

        @Nullable Resource<Model> mangroveStairs();

        @Nullable Resource<Model> mangroveStairsInner();

        @Nullable Resource<Model> mangroveStairsOuter();

        @Nullable Resource<Model> mangroveTrapdoorBottom();

        @Nullable Resource<Model> mangroveTrapdoorOpen();

        @Nullable Resource<Model> mangroveTrapdoorTop();

        @Nullable Resource<Model> mangroveWallHangingSign();

        @Nullable Resource<Model> mangroveWallSign();

        @Nullable Resource<Model> mangroveWood();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonStemStage0();

        @Nullable Resource<Model> melonStemStage1();

        @Nullable Resource<Model> melonStemStage2();

        @Nullable Resource<Model> melonStemStage3();

        @Nullable Resource<Model> melonStemStage4();

        @Nullable Resource<Model> melonStemStage5();

        @Nullable Resource<Model> melonStemStage6();

        @Nullable Resource<Model> melonStemStage7();

        @Nullable Resource<Model> mossBlock();

        @Nullable Resource<Model> mossCarpet();

        @Nullable Resource<Model> mossyCarpetSide();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneSlab();

        @Nullable Resource<Model> mossyCobblestoneSlabTop();

        @Nullable Resource<Model> mossyCobblestoneStairs();

        @Nullable Resource<Model> mossyCobblestoneStairsInner();

        @Nullable Resource<Model> mossyCobblestoneStairsOuter();

        @Nullable Resource<Model> mossyCobblestoneWallInventory();

        @Nullable Resource<Model> mossyCobblestoneWallPost();

        @Nullable Resource<Model> mossyCobblestoneWallSide();

        @Nullable Resource<Model> mossyCobblestoneWallSideTall();

        @Nullable Resource<Model> mossyStoneBrickSlab();

        @Nullable Resource<Model> mossyStoneBrickSlabTop();

        @Nullable Resource<Model> mossyStoneBrickStairs();

        @Nullable Resource<Model> mossyStoneBrickStairsInner();

        @Nullable Resource<Model> mossyStoneBrickStairsOuter();

        @Nullable Resource<Model> mossyStoneBrickWallInventory();

        @Nullable Resource<Model> mossyStoneBrickWallPost();

        @Nullable Resource<Model> mossyStoneBrickWallSide();

        @Nullable Resource<Model> mossyStoneBrickWallSideTall();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> movingPiston();

        @Nullable Resource<Model> mud();

        @Nullable Resource<Model> mudBrickSlab();

        @Nullable Resource<Model> mudBrickSlabTop();

        @Nullable Resource<Model> mudBrickStairs();

        @Nullable Resource<Model> mudBrickStairsInner();

        @Nullable Resource<Model> mudBrickStairsOuter();

        @Nullable Resource<Model> mudBrickWallInventory();

        @Nullable Resource<Model> mudBrickWallPost();

        @Nullable Resource<Model> mudBrickWallSide();

        @Nullable Resource<Model> mudBrickWallSideTall();

        @Nullable Resource<Model> mudBricks();

        @Nullable Resource<Model> mudBricksNorthWestMirrored();

        @Nullable Resource<Model> muddyMangroveRoots();

        @Nullable Resource<Model> mushroomBlockInside();

        @Nullable Resource<Model> mushroomStem();

        @Nullable Resource<Model> mushroomStemInventory();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrickFenceInventory();

        @Nullable Resource<Model> netherBrickFencePost();

        @Nullable Resource<Model> netherBrickFenceSide();

        @Nullable Resource<Model> netherBrickSlab();

        @Nullable Resource<Model> netherBrickSlabTop();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherBrickStairsInner();

        @Nullable Resource<Model> netherBrickStairsOuter();

        @Nullable Resource<Model> netherBrickWallInventory();

        @Nullable Resource<Model> netherBrickWallPost();

        @Nullable Resource<Model> netherBrickWallSide();

        @Nullable Resource<Model> netherBrickWallSideTall();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherGoldOre();

        @Nullable Resource<Model> netherPortalEw();

        @Nullable Resource<Model> netherPortalNs();

        @Nullable Resource<Model> netherQuartzOre();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherWartBlock();

        @Nullable Resource<Model> netherWartStage0();

        @Nullable Resource<Model> netherWartStage1();

        @Nullable Resource<Model> netherWartStage2();

        @Nullable Resource<Model> netheriteBlock();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> oakButtonInventory();

        @Nullable Resource<Model> oakButtonPressed();

        @Nullable Resource<Model> oakDoorBottomLeft();

        @Nullable Resource<Model> oakDoorBottomLeftOpen();

        @Nullable Resource<Model> oakDoorBottomRight();

        @Nullable Resource<Model> oakDoorBottomRightOpen();

        @Nullable Resource<Model> oakDoorTopLeft();

        @Nullable Resource<Model> oakDoorTopLeftOpen();

        @Nullable Resource<Model> oakDoorTopRight();

        @Nullable Resource<Model> oakDoorTopRightOpen();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakFenceGateOpen();

        @Nullable Resource<Model> oakFenceGateWall();

        @Nullable Resource<Model> oakFenceGateWallOpen();

        @Nullable Resource<Model> oakFenceInventory();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakFenceSide();

        @Nullable Resource<Model> oakHangingSignAttachedRot0();

        @Nullable Resource<Model> oakHangingSignAttachedRot1();

        @Nullable Resource<Model> oakHangingSignAttachedRot2();

        @Nullable Resource<Model> oakHangingSignAttachedRot3();

        @Nullable Resource<Model> oakHangingSignRot0();

        @Nullable Resource<Model> oakHangingSignRot1();

        @Nullable Resource<Model> oakHangingSignRot2();

        @Nullable Resource<Model> oakHangingSignRot3();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakLogHorizontal();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakPressurePlateDown();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakShelf();

        @Nullable Resource<Model> oakShelfCenter();

        @Nullable Resource<Model> oakShelfInventory();

        @Nullable Resource<Model> oakShelfLeft();

        @Nullable Resource<Model> oakShelfRight();

        @Nullable Resource<Model> oakShelfUnconnected();

        @Nullable Resource<Model> oakShelfUnpowered();

        @Nullable Resource<Model> oakSignRot0();

        @Nullable Resource<Model> oakSignRot1();

        @Nullable Resource<Model> oakSignRot2();

        @Nullable Resource<Model> oakSignRot3();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakSlabTop();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakStairsInner();

        @Nullable Resource<Model> oakStairsOuter();

        @Nullable Resource<Model> oakTrapdoorBottom();

        @Nullable Resource<Model> oakTrapdoorOpen();

        @Nullable Resource<Model> oakTrapdoorTop();

        @Nullable Resource<Model> oakWallHangingSign();

        @Nullable Resource<Model> oakWallSign();

        @Nullable Resource<Model> oakWood();

        @Nullable Resource<Model> observer();

        @Nullable Resource<Model> observerOn();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> ochreFroglight();

        @Nullable Resource<Model> ochreFroglightHorizontal();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBedFoot();

        @Nullable Resource<Model> orangeBedHead();

        @Nullable Resource<Model> orangeCandleCake();

        @Nullable Resource<Model> orangeCandleCakeLit();

        @Nullable Resource<Model> orangeCandleFourCandles();

        @Nullable Resource<Model> orangeCandleFourCandlesLit();

        @Nullable Resource<Model> orangeCandleOneCandle();

        @Nullable Resource<Model> orangeCandleOneCandleLit();

        @Nullable Resource<Model> orangeCandleThreeCandles();

        @Nullable Resource<Model> orangeCandleThreeCandlesLit();

        @Nullable Resource<Model> orangeCandleTwoCandles();

        @Nullable Resource<Model> orangeCandleTwoCandlesLit();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeConcrete();

        @Nullable Resource<Model> orangeConcretePowder();

        @Nullable Resource<Model> orangeConcreteSlab();

        @Nullable Resource<Model> orangeConcreteSlabTop();

        @Nullable Resource<Model> orangeConcreteStairs();

        @Nullable Resource<Model> orangeConcreteStairsInner();

        @Nullable Resource<Model> orangeConcreteStairsOuter();

        @Nullable Resource<Model> orangeGlazedTerracotta();

        @Nullable Resource<Model> orangePoplarLeaves();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPaneNoside();

        @Nullable Resource<Model> orangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> orangeStainedGlassPanePost();

        @Nullable Resource<Model> orangeStainedGlassPaneSide();

        @Nullable Resource<Model> orangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> orangeTerracotta();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> orangeWoolSlab();

        @Nullable Resource<Model> orangeWoolSlabTop();

        @Nullable Resource<Model> orangeWoolStairs();

        @Nullable Resource<Model> orangeWoolStairsInner();

        @Nullable Resource<Model> orangeWoolStairsOuter();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> orientableWithBottom();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedChiseledCopper();

        @Nullable Resource<Model> oxidizedCopper();

        @Nullable Resource<Model> oxidizedCopperBarsCap();

        @Nullable Resource<Model> oxidizedCopperBarsCapAlt();

        @Nullable Resource<Model> oxidizedCopperBarsPost();

        @Nullable Resource<Model> oxidizedCopperBarsPostEnds();

        @Nullable Resource<Model> oxidizedCopperBarsSide();

        @Nullable Resource<Model> oxidizedCopperBarsSideAlt();

        @Nullable Resource<Model> oxidizedCopperBulb();

        @Nullable Resource<Model> oxidizedCopperBulbLit();

        @Nullable Resource<Model> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Model> oxidizedCopperBulbPowered();

        @Nullable Resource<Model> oxidizedCopperChain();

        @Nullable Resource<Model> oxidizedCopperChest();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeft();

        @Nullable Resource<Model> oxidizedCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRight();

        @Nullable Resource<Model> oxidizedCopperDoorBottomRightOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeft();

        @Nullable Resource<Model> oxidizedCopperDoorTopLeftOpen();

        @Nullable Resource<Model> oxidizedCopperDoorTopRight();

        @Nullable Resource<Model> oxidizedCopperDoorTopRightOpen();

        @Nullable Resource<Model> oxidizedCopperGolemStatue();

        @Nullable Resource<Model> oxidizedCopperGrate();

        @Nullable Resource<Model> oxidizedCopperLantern();

        @Nullable Resource<Model> oxidizedCopperLanternHanging();

        @Nullable Resource<Model> oxidizedCopperTrapdoorBottom();

        @Nullable Resource<Model> oxidizedCopperTrapdoorOpen();

        @Nullable Resource<Model> oxidizedCopperTrapdoorTop();

        @Nullable Resource<Model> oxidizedCutCopper();

        @Nullable Resource<Model> oxidizedCutCopperSlab();

        @Nullable Resource<Model> oxidizedCutCopperSlabTop();

        @Nullable Resource<Model> oxidizedCutCopperStairs();

        @Nullable Resource<Model> oxidizedCutCopperStairsInner();

        @Nullable Resource<Model> oxidizedCutCopperStairsOuter();

        @Nullable Resource<Model> oxidizedLightningRod();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> packedMud();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleHangingMossTip();

        @Nullable Resource<Model> paleMossBlock();

        @Nullable Resource<Model> paleMossCarpet();

        @Nullable Resource<Model> paleMossCarpetSideSmall();

        @Nullable Resource<Model> paleMossCarpetSideTall();

        @Nullable Resource<Model> paleOakButton();

        @Nullable Resource<Model> paleOakButtonInventory();

        @Nullable Resource<Model> paleOakButtonPressed();

        @Nullable Resource<Model> paleOakDoorBottomLeft();

        @Nullable Resource<Model> paleOakDoorBottomLeftOpen();

        @Nullable Resource<Model> paleOakDoorBottomRight();

        @Nullable Resource<Model> paleOakDoorBottomRightOpen();

        @Nullable Resource<Model> paleOakDoorTopLeft();

        @Nullable Resource<Model> paleOakDoorTopLeftOpen();

        @Nullable Resource<Model> paleOakDoorTopRight();

        @Nullable Resource<Model> paleOakDoorTopRightOpen();

        @Nullable Resource<Model> paleOakFenceGate();

        @Nullable Resource<Model> paleOakFenceGateOpen();

        @Nullable Resource<Model> paleOakFenceGateWall();

        @Nullable Resource<Model> paleOakFenceGateWallOpen();

        @Nullable Resource<Model> paleOakFenceInventory();

        @Nullable Resource<Model> paleOakFencePost();

        @Nullable Resource<Model> paleOakFenceSide();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot0();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot1();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot2();

        @Nullable Resource<Model> paleOakHangingSignAttachedRot3();

        @Nullable Resource<Model> paleOakHangingSignRot0();

        @Nullable Resource<Model> paleOakHangingSignRot1();

        @Nullable Resource<Model> paleOakHangingSignRot2();

        @Nullable Resource<Model> paleOakHangingSignRot3();

        @Nullable Resource<Model> paleOakLeaves();

        @Nullable Resource<Model> paleOakLog();

        @Nullable Resource<Model> paleOakLogHorizontal();

        @Nullable Resource<Model> paleOakPlanks();

        @Nullable Resource<Model> paleOakPressurePlate();

        @Nullable Resource<Model> paleOakPressurePlateDown();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakShelf();

        @Nullable Resource<Model> paleOakShelfCenter();

        @Nullable Resource<Model> paleOakShelfInventory();

        @Nullable Resource<Model> paleOakShelfLeft();

        @Nullable Resource<Model> paleOakShelfRight();

        @Nullable Resource<Model> paleOakShelfUnconnected();

        @Nullable Resource<Model> paleOakShelfUnpowered();

        @Nullable Resource<Model> paleOakSignRot0();

        @Nullable Resource<Model> paleOakSignRot1();

        @Nullable Resource<Model> paleOakSignRot2();

        @Nullable Resource<Model> paleOakSignRot3();

        @Nullable Resource<Model> paleOakSlab();

        @Nullable Resource<Model> paleOakSlabTop();

        @Nullable Resource<Model> paleOakStairs();

        @Nullable Resource<Model> paleOakStairsInner();

        @Nullable Resource<Model> paleOakStairsOuter();

        @Nullable Resource<Model> paleOakTrapdoorBottom();

        @Nullable Resource<Model> paleOakTrapdoorOpen();

        @Nullable Resource<Model> paleOakTrapdoorTop();

        @Nullable Resource<Model> paleOakWallHangingSign();

        @Nullable Resource<Model> paleOakWallSign();

        @Nullable Resource<Model> paleOakWood();

        @Nullable Resource<Model> pearlescentFroglight();

        @Nullable Resource<Model> pearlescentFroglightHorizontal();

        @Nullable Resource<Model> peonyBottom();

        @Nullable Resource<Model> peonyTop();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> petrifiedOakSlabTop();

        @Nullable Resource<Model> pinkBedFoot();

        @Nullable Resource<Model> pinkBedHead();

        @Nullable Resource<Model> pinkCandleCake();

        @Nullable Resource<Model> pinkCandleCakeLit();

        @Nullable Resource<Model> pinkCandleFourCandles();

        @Nullable Resource<Model> pinkCandleFourCandlesLit();

        @Nullable Resource<Model> pinkCandleOneCandle();

        @Nullable Resource<Model> pinkCandleOneCandleLit();

        @Nullable Resource<Model> pinkCandleThreeCandles();

        @Nullable Resource<Model> pinkCandleThreeCandlesLit();

        @Nullable Resource<Model> pinkCandleTwoCandles();

        @Nullable Resource<Model> pinkCandleTwoCandlesLit();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkConcrete();

        @Nullable Resource<Model> pinkConcretePowder();

        @Nullable Resource<Model> pinkConcreteSlab();

        @Nullable Resource<Model> pinkConcreteSlabTop();

        @Nullable Resource<Model> pinkConcreteStairs();

        @Nullable Resource<Model> pinkConcreteStairsInner();

        @Nullable Resource<Model> pinkConcreteStairsOuter();

        @Nullable Resource<Model> pinkGlazedTerracotta();

        @Nullable Resource<Model> pinkPetals1();

        @Nullable Resource<Model> pinkPetals2();

        @Nullable Resource<Model> pinkPetals3();

        @Nullable Resource<Model> pinkPetals4();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPaneNoside();

        @Nullable Resource<Model> pinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> pinkStainedGlassPanePost();

        @Nullable Resource<Model> pinkStainedGlassPaneSide();

        @Nullable Resource<Model> pinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> pinkTerracotta();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> pinkWoolSlab();

        @Nullable Resource<Model> pinkWoolSlabTop();

        @Nullable Resource<Model> pinkWoolStairs();

        @Nullable Resource<Model> pinkWoolStairsInner();

        @Nullable Resource<Model> pinkWoolStairsOuter();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pistonBase();

        @Nullable Resource<Model> pistonExtended();

        @Nullable Resource<Model> pistonHead();

        @Nullable Resource<Model> pistonHeadShort();

        @Nullable Resource<Model> pistonHeadShortSticky();

        @Nullable Resource<Model> pistonHeadSticky();

        @Nullable Resource<Model> pistonInventory();

        @Nullable Resource<Model> pitcherCropBottomStage0();

        @Nullable Resource<Model> pitcherCropBottomStage1();

        @Nullable Resource<Model> pitcherCropBottomStage2();

        @Nullable Resource<Model> pitcherCropBottomStage3();

        @Nullable Resource<Model> pitcherCropBottomStage4();

        @Nullable Resource<Model> pitcherCropTopStage0();

        @Nullable Resource<Model> pitcherCropTopStage1();

        @Nullable Resource<Model> pitcherCropTopStage2();

        @Nullable Resource<Model> pitcherCropTopStage3();

        @Nullable Resource<Model> pitcherCropTopStage4();

        @Nullable Resource<Model> pitcherPlantBottom();

        @Nullable Resource<Model> pitcherPlantTop();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> pointedDripstoneDownBase();

        @Nullable Resource<Model> pointedDripstoneDownFrustum();

        @Nullable Resource<Model> pointedDripstoneDownMiddle();

        @Nullable Resource<Model> pointedDripstoneDownTip();

        @Nullable Resource<Model> pointedDripstoneDownTipMerge();

        @Nullable Resource<Model> pointedDripstoneUpBase();

        @Nullable Resource<Model> pointedDripstoneUpFrustum();

        @Nullable Resource<Model> pointedDripstoneUpMiddle();

        @Nullable Resource<Model> pointedDripstoneUpTip();

        @Nullable Resource<Model> pointedDripstoneUpTipMerge();

        @Nullable Resource<Model> polishedAndesite();

        @Nullable Resource<Model> polishedAndesiteSlab();

        @Nullable Resource<Model> polishedAndesiteSlabTop();

        @Nullable Resource<Model> polishedAndesiteStairs();

        @Nullable Resource<Model> polishedAndesiteStairsInner();

        @Nullable Resource<Model> polishedAndesiteStairsOuter();

        @Nullable Resource<Model> polishedBasalt();

        @Nullable Resource<Model> polishedBlackstone();

        @Nullable Resource<Model> polishedBlackstoneBrickSlab();

        @Nullable Resource<Model> polishedBlackstoneBrickSlabTop();

        @Nullable Resource<Model> polishedBlackstoneBrickStairs();

        @Nullable Resource<Model> polishedBlackstoneBrickStairsInner();

        @Nullable Resource<Model> polishedBlackstoneBrickStairsOuter();

        @Nullable Resource<Model> polishedBlackstoneBrickWallInventory();

        @Nullable Resource<Model> polishedBlackstoneBrickWallPost();

        @Nullable Resource<Model> polishedBlackstoneBrickWallSide();

        @Nullable Resource<Model> polishedBlackstoneBrickWallSideTall();

        @Nullable Resource<Model> polishedBlackstoneBricks();

        @Nullable Resource<Model> polishedBlackstoneButton();

        @Nullable Resource<Model> polishedBlackstoneButtonInventory();

        @Nullable Resource<Model> polishedBlackstoneButtonPressed();

        @Nullable Resource<Model> polishedBlackstonePressurePlate();

        @Nullable Resource<Model> polishedBlackstonePressurePlateDown();

        @Nullable Resource<Model> polishedBlackstoneSlab();

        @Nullable Resource<Model> polishedBlackstoneSlabTop();

        @Nullable Resource<Model> polishedBlackstoneStairs();

        @Nullable Resource<Model> polishedBlackstoneStairsInner();

        @Nullable Resource<Model> polishedBlackstoneStairsOuter();

        @Nullable Resource<Model> polishedBlackstoneWallInventory();

        @Nullable Resource<Model> polishedBlackstoneWallPost();

        @Nullable Resource<Model> polishedBlackstoneWallSide();

        @Nullable Resource<Model> polishedBlackstoneWallSideTall();

        @Nullable Resource<Model> polishedCinnabar();

        @Nullable Resource<Model> polishedCinnabarSlab();

        @Nullable Resource<Model> polishedCinnabarSlabTop();

        @Nullable Resource<Model> polishedCinnabarStairs();

        @Nullable Resource<Model> polishedCinnabarStairsInner();

        @Nullable Resource<Model> polishedCinnabarStairsOuter();

        @Nullable Resource<Model> polishedCinnabarWallInventory();

        @Nullable Resource<Model> polishedCinnabarWallPost();

        @Nullable Resource<Model> polishedCinnabarWallSide();

        @Nullable Resource<Model> polishedCinnabarWallSideTall();

        @Nullable Resource<Model> polishedDeepslate();

        @Nullable Resource<Model> polishedDeepslateSlab();

        @Nullable Resource<Model> polishedDeepslateSlabTop();

        @Nullable Resource<Model> polishedDeepslateStairs();

        @Nullable Resource<Model> polishedDeepslateStairsInner();

        @Nullable Resource<Model> polishedDeepslateStairsOuter();

        @Nullable Resource<Model> polishedDeepslateWallInventory();

        @Nullable Resource<Model> polishedDeepslateWallPost();

        @Nullable Resource<Model> polishedDeepslateWallSide();

        @Nullable Resource<Model> polishedDeepslateWallSideTall();

        @Nullable Resource<Model> polishedDiorite();

        @Nullable Resource<Model> polishedDioriteSlab();

        @Nullable Resource<Model> polishedDioriteSlabTop();

        @Nullable Resource<Model> polishedDioriteStairs();

        @Nullable Resource<Model> polishedDioriteStairsInner();

        @Nullable Resource<Model> polishedDioriteStairsOuter();

        @Nullable Resource<Model> polishedGranite();

        @Nullable Resource<Model> polishedGraniteSlab();

        @Nullable Resource<Model> polishedGraniteSlabTop();

        @Nullable Resource<Model> polishedGraniteStairs();

        @Nullable Resource<Model> polishedGraniteStairsInner();

        @Nullable Resource<Model> polishedGraniteStairsOuter();

        @Nullable Resource<Model> polishedSulfur();

        @Nullable Resource<Model> polishedSulfurSlab();

        @Nullable Resource<Model> polishedSulfurSlabTop();

        @Nullable Resource<Model> polishedSulfurStairs();

        @Nullable Resource<Model> polishedSulfurStairsInner();

        @Nullable Resource<Model> polishedSulfurStairsOuter();

        @Nullable Resource<Model> polishedSulfurWallInventory();

        @Nullable Resource<Model> polishedSulfurWallPost();

        @Nullable Resource<Model> polishedSulfurWallSide();

        @Nullable Resource<Model> polishedSulfurWallSideTall();

        @Nullable Resource<Model> polishedTuff();

        @Nullable Resource<Model> polishedTuffSlab();

        @Nullable Resource<Model> polishedTuffSlabTop();

        @Nullable Resource<Model> polishedTuffStairs();

        @Nullable Resource<Model> polishedTuffStairsInner();

        @Nullable Resource<Model> polishedTuffStairsOuter();

        @Nullable Resource<Model> polishedTuffWallInventory();

        @Nullable Resource<Model> polishedTuffWallPost();

        @Nullable Resource<Model> polishedTuffWallSide();

        @Nullable Resource<Model> polishedTuffWallSideTall();

        @Nullable Resource<Model> poplarButton();

        @Nullable Resource<Model> poplarButtonInventory();

        @Nullable Resource<Model> poplarButtonPressed();

        @Nullable Resource<Model> poplarDoorBottomLeft();

        @Nullable Resource<Model> poplarDoorBottomLeftOpen();

        @Nullable Resource<Model> poplarDoorBottomRight();

        @Nullable Resource<Model> poplarDoorBottomRightOpen();

        @Nullable Resource<Model> poplarDoorTopLeft();

        @Nullable Resource<Model> poplarDoorTopLeftOpen();

        @Nullable Resource<Model> poplarDoorTopRight();

        @Nullable Resource<Model> poplarDoorTopRightOpen();

        @Nullable Resource<Model> poplarFenceGate();

        @Nullable Resource<Model> poplarFenceGateOpen();

        @Nullable Resource<Model> poplarFenceGateWall();

        @Nullable Resource<Model> poplarFenceGateWallOpen();

        @Nullable Resource<Model> poplarFenceInventory();

        @Nullable Resource<Model> poplarFencePost();

        @Nullable Resource<Model> poplarFenceSide();

        @Nullable Resource<Model> poplarHangingSignAttachedRot0();

        @Nullable Resource<Model> poplarHangingSignAttachedRot1();

        @Nullable Resource<Model> poplarHangingSignAttachedRot2();

        @Nullable Resource<Model> poplarHangingSignAttachedRot3();

        @Nullable Resource<Model> poplarHangingSignRot0();

        @Nullable Resource<Model> poplarHangingSignRot1();

        @Nullable Resource<Model> poplarHangingSignRot2();

        @Nullable Resource<Model> poplarHangingSignRot3();

        @Nullable Resource<Model> poplarLog();

        @Nullable Resource<Model> poplarLogHorizontal();

        @Nullable Resource<Model> poplarPlanks();

        @Nullable Resource<Model> poplarPressurePlate();

        @Nullable Resource<Model> poplarPressurePlateDown();

        @Nullable Resource<Model> poplarSapling();

        @Nullable Resource<Model> poplarShelf();

        @Nullable Resource<Model> poplarShelfCenter();

        @Nullable Resource<Model> poplarShelfInventory();

        @Nullable Resource<Model> poplarShelfLeft();

        @Nullable Resource<Model> poplarShelfRight();

        @Nullable Resource<Model> poplarShelfUnconnected();

        @Nullable Resource<Model> poplarShelfUnpowered();

        @Nullable Resource<Model> poplarSignRot0();

        @Nullable Resource<Model> poplarSignRot1();

        @Nullable Resource<Model> poplarSignRot2();

        @Nullable Resource<Model> poplarSignRot3();

        @Nullable Resource<Model> poplarSlab();

        @Nullable Resource<Model> poplarSlabTop();

        @Nullable Resource<Model> poplarStairs();

        @Nullable Resource<Model> poplarStairsInner();

        @Nullable Resource<Model> poplarStairsOuter();

        @Nullable Resource<Model> poplarTrapdoorBottom();

        @Nullable Resource<Model> poplarTrapdoorOpen();

        @Nullable Resource<Model> poplarTrapdoorTop();

        @Nullable Resource<Model> poplarWallHangingSign();

        @Nullable Resource<Model> poplarWallSign();

        @Nullable Resource<Model> poplarWood();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> potentSulfur();

        @Nullable Resource<Model> pottedAcaciaSapling();

        @Nullable Resource<Model> pottedAllium();

        @Nullable Resource<Model> pottedAzaleaBush();

        @Nullable Resource<Model> pottedAzureBluet();

        @Nullable Resource<Model> pottedBamboo();

        @Nullable Resource<Model> pottedBirchSapling();

        @Nullable Resource<Model> pottedBlueOrchid();

        @Nullable Resource<Model> pottedBrownMushroom();

        @Nullable Resource<Model> pottedCactus();

        @Nullable Resource<Model> pottedCherrySapling();

        @Nullable Resource<Model> pottedClosedEyeblossom();

        @Nullable Resource<Model> pottedCornflower();

        @Nullable Resource<Model> pottedCrimsonFungus();

        @Nullable Resource<Model> pottedCrimsonRoots();

        @Nullable Resource<Model> pottedDandelion();

        @Nullable Resource<Model> pottedDarkOakSapling();

        @Nullable Resource<Model> pottedDeadBush();

        @Nullable Resource<Model> pottedFern();

        @Nullable Resource<Model> pottedFloweringAzaleaBush();

        @Nullable Resource<Model> pottedGoldenDandelion();

        @Nullable Resource<Model> pottedJungleSapling();

        @Nullable Resource<Model> pottedLilyOfTheValley();

        @Nullable Resource<Model> pottedMangrovePropagule();

        @Nullable Resource<Model> pottedOakSapling();

        @Nullable Resource<Model> pottedOpenEyeblossom();

        @Nullable Resource<Model> pottedOrangeTulip();

        @Nullable Resource<Model> pottedOxeyeDaisy();

        @Nullable Resource<Model> pottedPaleOakSapling();

        @Nullable Resource<Model> pottedPinkTulip();

        @Nullable Resource<Model> pottedPoplarSapling();

        @Nullable Resource<Model> pottedPoppy();

        @Nullable Resource<Model> pottedRedMushroom();

        @Nullable Resource<Model> pottedRedTulip();

        @Nullable Resource<Model> pottedSpruceSapling();

        @Nullable Resource<Model> pottedTorchflower();

        @Nullable Resource<Model> pottedWarpedFungus();

        @Nullable Resource<Model> pottedWarpedRoots();

        @Nullable Resource<Model> pottedWhiteTulip();

        @Nullable Resource<Model> pottedWitherRose();

        @Nullable Resource<Model> powderSnow();

        @Nullable Resource<Model> powderSnowCauldronFull();

        @Nullable Resource<Model> powderSnowCauldronLevel1();

        @Nullable Resource<Model> powderSnowCauldronLevel2();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> poweredRailOn();

        @Nullable Resource<Model> poweredRailOnRaisedNe();

        @Nullable Resource<Model> poweredRailOnRaisedSw();

        @Nullable Resource<Model> poweredRailRaisedNe();

        @Nullable Resource<Model> poweredRailRaisedSw();

        @Nullable Resource<Model> pressurePlateDown();

        @Nullable Resource<Model> pressurePlateUp();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBrickSlab();

        @Nullable Resource<Model> prismarineBrickSlabTop();

        @Nullable Resource<Model> prismarineBrickStairs();

        @Nullable Resource<Model> prismarineBrickStairsInner();

        @Nullable Resource<Model> prismarineBrickStairsOuter();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineSlab();

        @Nullable Resource<Model> prismarineSlabTop();

        @Nullable Resource<Model> prismarineStairs();

        @Nullable Resource<Model> prismarineStairsInner();

        @Nullable Resource<Model> prismarineStairsOuter();

        @Nullable Resource<Model> prismarineWallInventory();

        @Nullable Resource<Model> prismarineWallPost();

        @Nullable Resource<Model> prismarineWallSide();

        @Nullable Resource<Model> prismarineWallSideTall();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinStemStage0();

        @Nullable Resource<Model> pumpkinStemStage1();

        @Nullable Resource<Model> pumpkinStemStage2();

        @Nullable Resource<Model> pumpkinStemStage3();

        @Nullable Resource<Model> pumpkinStemStage4();

        @Nullable Resource<Model> pumpkinStemStage5();

        @Nullable Resource<Model> pumpkinStemStage6();

        @Nullable Resource<Model> pumpkinStemStage7();

        @Nullable Resource<Model> purpleBedFoot();

        @Nullable Resource<Model> purpleBedHead();

        @Nullable Resource<Model> purpleCandleCake();

        @Nullable Resource<Model> purpleCandleCakeLit();

        @Nullable Resource<Model> purpleCandleFourCandles();

        @Nullable Resource<Model> purpleCandleFourCandlesLit();

        @Nullable Resource<Model> purpleCandleOneCandle();

        @Nullable Resource<Model> purpleCandleOneCandleLit();

        @Nullable Resource<Model> purpleCandleThreeCandles();

        @Nullable Resource<Model> purpleCandleThreeCandlesLit();

        @Nullable Resource<Model> purpleCandleTwoCandles();

        @Nullable Resource<Model> purpleCandleTwoCandlesLit();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleConcrete();

        @Nullable Resource<Model> purpleConcretePowder();

        @Nullable Resource<Model> purpleConcreteSlab();

        @Nullable Resource<Model> purpleConcreteSlabTop();

        @Nullable Resource<Model> purpleConcreteStairs();

        @Nullable Resource<Model> purpleConcreteStairsInner();

        @Nullable Resource<Model> purpleConcreteStairsOuter();

        @Nullable Resource<Model> purpleGlazedTerracotta();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPaneNoside();

        @Nullable Resource<Model> purpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> purpleStainedGlassPanePost();

        @Nullable Resource<Model> purpleStainedGlassPaneSide();

        @Nullable Resource<Model> purpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> purpleTerracotta();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpleWoolSlab();

        @Nullable Resource<Model> purpleWoolSlabTop();

        @Nullable Resource<Model> purpleWoolStairs();

        @Nullable Resource<Model> purpleWoolStairsInner();

        @Nullable Resource<Model> purpleWoolStairsOuter();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurPillar();

        @Nullable Resource<Model> purpurPillarHorizontal();

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurSlabTop();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> purpurStairsInner();

        @Nullable Resource<Model> purpurStairsOuter();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzBricks();

        @Nullable Resource<Model> quartzPillar();

        @Nullable Resource<Model> quartzPillarHorizontal();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzSlabTop();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> quartzStairsInner();

        @Nullable Resource<Model> quartzStairsOuter();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> railCorner();

        @Nullable Resource<Model> railCurved();

        @Nullable Resource<Model> railFlat();

        @Nullable Resource<Model> railRaisedNe();

        @Nullable Resource<Model> railRaisedSw();

        @Nullable Resource<Model> rawCopperBlock();

        @Nullable Resource<Model> rawGoldBlock();

        @Nullable Resource<Model> rawIronBlock();

        @Nullable Resource<Model> redBedFoot();

        @Nullable Resource<Model> redBedHead();

        @Nullable Resource<Model> redCandleCake();

        @Nullable Resource<Model> redCandleCakeLit();

        @Nullable Resource<Model> redCandleFourCandles();

        @Nullable Resource<Model> redCandleFourCandlesLit();

        @Nullable Resource<Model> redCandleOneCandle();

        @Nullable Resource<Model> redCandleOneCandleLit();

        @Nullable Resource<Model> redCandleThreeCandles();

        @Nullable Resource<Model> redCandleThreeCandlesLit();

        @Nullable Resource<Model> redCandleTwoCandles();

        @Nullable Resource<Model> redCandleTwoCandlesLit();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redConcrete();

        @Nullable Resource<Model> redConcretePowder();

        @Nullable Resource<Model> redConcreteSlab();

        @Nullable Resource<Model> redConcreteSlabTop();

        @Nullable Resource<Model> redConcreteStairs();

        @Nullable Resource<Model> redConcreteStairsInner();

        @Nullable Resource<Model> redConcreteStairsOuter();

        @Nullable Resource<Model> redGlazedTerracotta();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redMushroomBlockInventory();

        @Nullable Resource<Model> redNetherBrickSlab();

        @Nullable Resource<Model> redNetherBrickSlabTop();

        @Nullable Resource<Model> redNetherBrickStairs();

        @Nullable Resource<Model> redNetherBrickStairsInner();

        @Nullable Resource<Model> redNetherBrickStairsOuter();

        @Nullable Resource<Model> redNetherBrickWallInventory();

        @Nullable Resource<Model> redNetherBrickWallPost();

        @Nullable Resource<Model> redNetherBrickWallSide();

        @Nullable Resource<Model> redNetherBrickWallSideTall();

        @Nullable Resource<Model> redNetherBricks();

        @Nullable Resource<Model> redPoplarLeaves();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneSlabTop();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redSandstoneStairsInner();

        @Nullable Resource<Model> redSandstoneStairsOuter();

        @Nullable Resource<Model> redSandstoneWallInventory();

        @Nullable Resource<Model> redSandstoneWallPost();

        @Nullable Resource<Model> redSandstoneWallSide();

        @Nullable Resource<Model> redSandstoneWallSideTall();

        @Nullable Resource<Model> redShrub();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPaneNoside();

        @Nullable Resource<Model> redStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> redStainedGlassPanePost();

        @Nullable Resource<Model> redStainedGlassPaneSide();

        @Nullable Resource<Model> redStainedGlassPaneSideAlt();

        @Nullable Resource<Model> redTerracotta();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redWoolSlab();

        @Nullable Resource<Model> redWoolSlabTop();

        @Nullable Resource<Model> redWoolStairs();

        @Nullable Resource<Model> redWoolStairsInner();

        @Nullable Resource<Model> redWoolStairsOuter();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneDustDot();

        @Nullable Resource<Model> redstoneDustSide();

        @Nullable Resource<Model> redstoneDustSide0();

        @Nullable Resource<Model> redstoneDustSide1();

        @Nullable Resource<Model> redstoneDustSideAlt();

        @Nullable Resource<Model> redstoneDustSideAlt0();

        @Nullable Resource<Model> redstoneDustSideAlt1();

        @Nullable Resource<Model> redstoneDustUp();

        @Nullable Resource<Model> redstoneLamp();

        @Nullable Resource<Model> redstoneLampOn();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> redstoneTorchOff();

        @Nullable Resource<Model> redstoneWallTorch();

        @Nullable Resource<Model> redstoneWallTorchOff();

        @Nullable Resource<Model> reinforcedDeepslate();

        @Nullable Resource<Model> repeater1tick();

        @Nullable Resource<Model> repeater1tickLocked();

        @Nullable Resource<Model> repeater1tickOn();

        @Nullable Resource<Model> repeater1tickOnLocked();

        @Nullable Resource<Model> repeater2tick();

        @Nullable Resource<Model> repeater2tickLocked();

        @Nullable Resource<Model> repeater2tickOn();

        @Nullable Resource<Model> repeater2tickOnLocked();

        @Nullable Resource<Model> repeater3tick();

        @Nullable Resource<Model> repeater3tickLocked();

        @Nullable Resource<Model> repeater3tickOn();

        @Nullable Resource<Model> repeater3tickOnLocked();

        @Nullable Resource<Model> repeater4tick();

        @Nullable Resource<Model> repeater4tickLocked();

        @Nullable Resource<Model> repeater4tickOn();

        @Nullable Resource<Model> repeater4tickOnLocked();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> repeatingCommandBlockConditional();

        @Nullable Resource<Model> resinBlock();

        @Nullable Resource<Model> resinBrickSlab();

        @Nullable Resource<Model> resinBrickSlabTop();

        @Nullable Resource<Model> resinBrickStairs();

        @Nullable Resource<Model> resinBrickStairsInner();

        @Nullable Resource<Model> resinBrickStairsOuter();

        @Nullable Resource<Model> resinBrickWallInventory();

        @Nullable Resource<Model> resinBrickWallPost();

        @Nullable Resource<Model> resinBrickWallSide();

        @Nullable Resource<Model> resinBrickWallSideTall();

        @Nullable Resource<Model> resinBricks();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> respawnAnchor0();

        @Nullable Resource<Model> respawnAnchor1();

        @Nullable Resource<Model> respawnAnchor2();

        @Nullable Resource<Model> respawnAnchor3();

        @Nullable Resource<Model> respawnAnchor4();

        @Nullable Resource<Model> rootedDirt();

        @Nullable Resource<Model> roseBushBottom();

        @Nullable Resource<Model> roseBushTop();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneSlabTop();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> sandstoneStairsInner();

        @Nullable Resource<Model> sandstoneStairsOuter();

        @Nullable Resource<Model> sandstoneWallInventory();

        @Nullable Resource<Model> sandstoneWallPost();

        @Nullable Resource<Model> sandstoneWallSide();

        @Nullable Resource<Model> sandstoneWallSideTall();

        @Nullable Resource<Model> scaffoldingStable();

        @Nullable Resource<Model> scaffoldingUnstable();

        @Nullable Resource<Model> sculk();

        @Nullable Resource<Model> sculkCatalyst();

        @Nullable Resource<Model> sculkCatalystBloom();

        @Nullable Resource<Model> sculkMirrored();

        @Nullable Resource<Model> sculkSensor();

        @Nullable Resource<Model> sculkSensorActive();

        @Nullable Resource<Model> sculkSensorInactive();

        @Nullable Resource<Model> sculkShrieker();

        @Nullable Resource<Model> sculkShriekerCanSummon();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> shelfMushroomStage0();

        @Nullable Resource<Model> shelfMushroomStage1();

        @Nullable Resource<Model> shortDryGrass();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shroomlight();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> skull();

        @Nullable Resource<Model> slab();

        @Nullable Resource<Model> slabTop();

        @Nullable Resource<Model> slightlyCrackedTurtleEgg();

        @Nullable Resource<Model> slimeBlock();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleafBottom();

        @Nullable Resource<Model> smallDripleafTop();

        @Nullable Resource<Model> smithingTable();

        @Nullable Resource<Model> smoker();

        @Nullable Resource<Model> smokerOn();

        @Nullable Resource<Model> smoothBasalt();

        @Nullable Resource<Model> smoothQuartz();

        @Nullable Resource<Model> smoothQuartzSlab();

        @Nullable Resource<Model> smoothQuartzSlabTop();

        @Nullable Resource<Model> smoothQuartzStairs();

        @Nullable Resource<Model> smoothQuartzStairsInner();

        @Nullable Resource<Model> smoothQuartzStairsOuter();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothRedSandstoneSlab();

        @Nullable Resource<Model> smoothRedSandstoneSlabTop();

        @Nullable Resource<Model> smoothRedSandstoneStairs();

        @Nullable Resource<Model> smoothRedSandstoneStairsInner();

        @Nullable Resource<Model> smoothRedSandstoneStairsOuter();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> smoothSandstoneSlab();

        @Nullable Resource<Model> smoothSandstoneSlabTop();

        @Nullable Resource<Model> smoothSandstoneStairs();

        @Nullable Resource<Model> smoothSandstoneStairsInner();

        @Nullable Resource<Model> smoothSandstoneStairsOuter();

        @Nullable Resource<Model> smoothStone();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> smoothStoneSlabDouble();

        @Nullable Resource<Model> smoothStoneSlabTop();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferEggNotCracked();

        @Nullable Resource<Model> snifferEggSlightlyCracked();

        @Nullable Resource<Model> snifferEggVeryCracked();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowHeight10();

        @Nullable Resource<Model> snowHeight12();

        @Nullable Resource<Model> snowHeight14();

        @Nullable Resource<Model> snowHeight2();

        @Nullable Resource<Model> snowHeight4();

        @Nullable Resource<Model> snowHeight6();

        @Nullable Resource<Model> snowHeight8();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulFireFloor0();

        @Nullable Resource<Model> soulFireFloor1();

        @Nullable Resource<Model> soulFireSide0();

        @Nullable Resource<Model> soulFireSide1();

        @Nullable Resource<Model> soulFireSideAlt0();

        @Nullable Resource<Model> soulFireSideAlt1();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulLanternHanging();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> soulSoil();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> soulWallTorch();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> sporeBlossom();

        @Nullable Resource<Model> spruceButton();

        @Nullable Resource<Model> spruceButtonInventory();

        @Nullable Resource<Model> spruceButtonPressed();

        @Nullable Resource<Model> spruceDoorBottomLeft();

        @Nullable Resource<Model> spruceDoorBottomLeftOpen();

        @Nullable Resource<Model> spruceDoorBottomRight();

        @Nullable Resource<Model> spruceDoorBottomRightOpen();

        @Nullable Resource<Model> spruceDoorTopLeft();

        @Nullable Resource<Model> spruceDoorTopLeftOpen();

        @Nullable Resource<Model> spruceDoorTopRight();

        @Nullable Resource<Model> spruceDoorTopRightOpen();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceFenceGateOpen();

        @Nullable Resource<Model> spruceFenceGateWall();

        @Nullable Resource<Model> spruceFenceGateWallOpen();

        @Nullable Resource<Model> spruceFenceInventory();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceFenceSide();

        @Nullable Resource<Model> spruceHangingSignAttachedRot0();

        @Nullable Resource<Model> spruceHangingSignAttachedRot1();

        @Nullable Resource<Model> spruceHangingSignAttachedRot2();

        @Nullable Resource<Model> spruceHangingSignAttachedRot3();

        @Nullable Resource<Model> spruceHangingSignRot0();

        @Nullable Resource<Model> spruceHangingSignRot1();

        @Nullable Resource<Model> spruceHangingSignRot2();

        @Nullable Resource<Model> spruceHangingSignRot3();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceLogHorizontal();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> sprucePressurePlate();

        @Nullable Resource<Model> sprucePressurePlateDown();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceShelf();

        @Nullable Resource<Model> spruceShelfCenter();

        @Nullable Resource<Model> spruceShelfInventory();

        @Nullable Resource<Model> spruceShelfLeft();

        @Nullable Resource<Model> spruceShelfRight();

        @Nullable Resource<Model> spruceShelfUnconnected();

        @Nullable Resource<Model> spruceShelfUnpowered();

        @Nullable Resource<Model> spruceSignRot0();

        @Nullable Resource<Model> spruceSignRot1();

        @Nullable Resource<Model> spruceSignRot2();

        @Nullable Resource<Model> spruceSignRot3();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceSlabTop();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceStairsInner();

        @Nullable Resource<Model> spruceStairsOuter();

        @Nullable Resource<Model> spruceTrapdoorBottom();

        @Nullable Resource<Model> spruceTrapdoorOpen();

        @Nullable Resource<Model> spruceTrapdoorTop();

        @Nullable Resource<Model> spruceWallHangingSign();

        @Nullable Resource<Model> spruceWallSign();

        @Nullable Resource<Model> spruceWood();

        @Nullable Resource<Model> stairs();

        @Nullable Resource<Model> stemFruit();

        @Nullable Resource<Model> stemGrowth0();

        @Nullable Resource<Model> stemGrowth1();

        @Nullable Resource<Model> stemGrowth2();

        @Nullable Resource<Model> stemGrowth3();

        @Nullable Resource<Model> stemGrowth4();

        @Nullable Resource<Model> stemGrowth5();

        @Nullable Resource<Model> stemGrowth6();

        @Nullable Resource<Model> stemGrowth7();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stickyPistonInventory();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickSlabTop();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBrickStairsInner();

        @Nullable Resource<Model> stoneBrickStairsOuter();

        @Nullable Resource<Model> stoneBrickWallInventory();

        @Nullable Resource<Model> stoneBrickWallPost();

        @Nullable Resource<Model> stoneBrickWallSide();

        @Nullable Resource<Model> stoneBrickWallSideTall();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneButtonInventory();

        @Nullable Resource<Model> stoneButtonPressed();

        @Nullable Resource<Model> stoneMirrored();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stonePressurePlateDown();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneSlabTop();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneStairsInner();

        @Nullable Resource<Model> stoneStairsOuter();

        @Nullable Resource<Model> stonecutter();

        @Nullable Resource<Model> strawBedFoot();

        @Nullable Resource<Model> strawBedHead();

        @Nullable Resource<Model> strippedAcaciaLog();

        @Nullable Resource<Model> strippedAcaciaLogHorizontal();

        @Nullable Resource<Model> strippedAcaciaWood();

        @Nullable Resource<Model> strippedBambooBlock();

        @Nullable Resource<Model> strippedBambooBlockX();

        @Nullable Resource<Model> strippedBambooBlockY();

        @Nullable Resource<Model> strippedBambooBlockZ();

        @Nullable Resource<Model> strippedBirchLog();

        @Nullable Resource<Model> strippedBirchLogHorizontal();

        @Nullable Resource<Model> strippedBirchWood();

        @Nullable Resource<Model> strippedCherryLog();

        @Nullable Resource<Model> strippedCherryLogX();

        @Nullable Resource<Model> strippedCherryLogY();

        @Nullable Resource<Model> strippedCherryLogZ();

        @Nullable Resource<Model> strippedCherryWood();

        @Nullable Resource<Model> strippedCrimsonHyphae();

        @Nullable Resource<Model> strippedCrimsonStem();

        @Nullable Resource<Model> strippedDarkOakLog();

        @Nullable Resource<Model> strippedDarkOakLogHorizontal();

        @Nullable Resource<Model> strippedDarkOakWood();

        @Nullable Resource<Model> strippedJungleLog();

        @Nullable Resource<Model> strippedJungleLogHorizontal();

        @Nullable Resource<Model> strippedJungleWood();

        @Nullable Resource<Model> strippedMangroveLog();

        @Nullable Resource<Model> strippedMangroveLogHorizontal();

        @Nullable Resource<Model> strippedMangroveWood();

        @Nullable Resource<Model> strippedOakLog();

        @Nullable Resource<Model> strippedOakLogHorizontal();

        @Nullable Resource<Model> strippedOakWood();

        @Nullable Resource<Model> strippedPaleOakLog();

        @Nullable Resource<Model> strippedPaleOakLogHorizontal();

        @Nullable Resource<Model> strippedPaleOakWood();

        @Nullable Resource<Model> strippedPoplarLog();

        @Nullable Resource<Model> strippedPoplarLogHorizontal();

        @Nullable Resource<Model> strippedPoplarWood();

        @Nullable Resource<Model> strippedSpruceLog();

        @Nullable Resource<Model> strippedSpruceLogHorizontal();

        @Nullable Resource<Model> strippedSpruceWood();

        @Nullable Resource<Model> strippedWarpedHyphae();

        @Nullable Resource<Model> strippedWarpedStem();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureBlockCorner();

        @Nullable Resource<Model> structureBlockData();

        @Nullable Resource<Model> structureBlockLoad();

        @Nullable Resource<Model> structureBlockSave();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sulfur();

        @Nullable Resource<Model> sulfurBrickSlab();

        @Nullable Resource<Model> sulfurBrickSlabTop();

        @Nullable Resource<Model> sulfurBrickStairs();

        @Nullable Resource<Model> sulfurBrickStairsInner();

        @Nullable Resource<Model> sulfurBrickStairsOuter();

        @Nullable Resource<Model> sulfurBrickWallInventory();

        @Nullable Resource<Model> sulfurBrickWallPost();

        @Nullable Resource<Model> sulfurBrickWallSide();

        @Nullable Resource<Model> sulfurBrickWallSideTall();

        @Nullable Resource<Model> sulfurBricks();

        @Nullable Resource<Model> sulfurSlab();

        @Nullable Resource<Model> sulfurSlabTop();

        @Nullable Resource<Model> sulfurSpikeDownBase();

        @Nullable Resource<Model> sulfurSpikeDownFrustum();

        @Nullable Resource<Model> sulfurSpikeDownMiddle();

        @Nullable Resource<Model> sulfurSpikeDownTip();

        @Nullable Resource<Model> sulfurSpikeDownTipMerge();

        @Nullable Resource<Model> sulfurSpikeUpBase();

        @Nullable Resource<Model> sulfurSpikeUpFrustum();

        @Nullable Resource<Model> sulfurSpikeUpMiddle();

        @Nullable Resource<Model> sulfurSpikeUpTip();

        @Nullable Resource<Model> sulfurSpikeUpTipMerge();

        @Nullable Resource<Model> sulfurStairs();

        @Nullable Resource<Model> sulfurStairsInner();

        @Nullable Resource<Model> sulfurStairsOuter();

        @Nullable Resource<Model> sulfurWallInventory();

        @Nullable Resource<Model> sulfurWallPost();

        @Nullable Resource<Model> sulfurWallSide();

        @Nullable Resource<Model> sulfurWallSideTall();

        @Nullable Resource<Model> sunflowerBottom();

        @Nullable Resource<Model> sunflowerTop();

        @Nullable Resource<Model> suspiciousGravel0();

        @Nullable Resource<Model> suspiciousGravel1();

        @Nullable Resource<Model> suspiciousGravel2();

        @Nullable Resource<Model> suspiciousGravel3();

        @Nullable Resource<Model> suspiciousSand0();

        @Nullable Resource<Model> suspiciousSand1();

        @Nullable Resource<Model> suspiciousSand2();

        @Nullable Resource<Model> suspiciousSand3();

        @Nullable Resource<Model> sweetBerryBushStage0();

        @Nullable Resource<Model> sweetBerryBushStage1();

        @Nullable Resource<Model> sweetBerryBushStage2();

        @Nullable Resource<Model> sweetBerryBushStage3();

        @Nullable Resource<Model> tallDryGrass();

        @Nullable Resource<Model> tallGrassBottom();

        @Nullable Resource<Model> tallGrassTop();

        @Nullable Resource<Model> tallSeagrassBottom();

        @Nullable Resource<Model> tallSeagrassTop();

        @Nullable Resource<Model> target();

        @Nullable Resource<Model> templateAnvil();

        @Nullable Resource<Model> templateAttachedHangingSignRot0();

        @Nullable Resource<Model> templateAttachedHangingSignRot1();

        @Nullable Resource<Model> templateAttachedHangingSignRot2();

        @Nullable Resource<Model> templateAttachedHangingSignRot3();

        @Nullable Resource<Model> templateAzalea();

        @Nullable Resource<Model> templateBarsCap();

        @Nullable Resource<Model> templateBarsCapAlt();

        @Nullable Resource<Model> templateBarsPost();

        @Nullable Resource<Model> templateBarsPostEnds();

        @Nullable Resource<Model> templateBarsSide();

        @Nullable Resource<Model> templateBarsSideAlt();

        @Nullable Resource<Model> templateBed();

        @Nullable Resource<Model> templateBedFoot();

        @Nullable Resource<Model> templateBedHead();

        @Nullable Resource<Model> templateCakeWithCandle();

        @Nullable Resource<Model> templateCampfire();

        @Nullable Resource<Model> templateCandle();

        @Nullable Resource<Model> templateCauldronFull();

        @Nullable Resource<Model> templateCauldronLevel1();

        @Nullable Resource<Model> templateCauldronLevel2();

        @Nullable Resource<Model> templateChain();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotBottomRight();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopLeft();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopMid();

        @Nullable Resource<Model> templateChiseledBookshelfSlotTopRight();

        @Nullable Resource<Model> templateChorusFlower();

        @Nullable Resource<Model> templateCommandBlock();

        @Nullable Resource<Model> templateCubeBottomTopIndented();

        @Nullable Resource<Model> templateCustomFenceGate();

        @Nullable Resource<Model> templateCustomFenceGateOpen();

        @Nullable Resource<Model> templateCustomFenceGateWall();

        @Nullable Resource<Model> templateCustomFenceGateWallOpen();

        @Nullable Resource<Model> templateDaylightDetector();

        @Nullable Resource<Model> templateFenceGate();

        @Nullable Resource<Model> templateFenceGateOpen();

        @Nullable Resource<Model> templateFenceGateWall();

        @Nullable Resource<Model> templateFenceGateWallOpen();

        @Nullable Resource<Model> templateFireFloor();

        @Nullable Resource<Model> templateFireSide();

        @Nullable Resource<Model> templateFireSideAlt();

        @Nullable Resource<Model> templateFireUp();

        @Nullable Resource<Model> templateFireUpAlt();

        @Nullable Resource<Model> templateFourCandles();

        @Nullable Resource<Model> templateFourTurtleEggs();

        @Nullable Resource<Model> templateGlassPaneNoside();

        @Nullable Resource<Model> templateGlassPaneNosideAlt();

        @Nullable Resource<Model> templateGlassPanePost();

        @Nullable Resource<Model> templateGlassPaneSide();

        @Nullable Resource<Model> templateGlassPaneSideAlt();

        @Nullable Resource<Model> templateGlazedTerracotta();

        @Nullable Resource<Model> templateHangingLantern();

        @Nullable Resource<Model> templateHangingSignRot0();

        @Nullable Resource<Model> templateHangingSignRot1();

        @Nullable Resource<Model> templateHangingSignRot2();

        @Nullable Resource<Model> templateHangingSignRot3();

        @Nullable Resource<Model> templateItemFrame();

        @Nullable Resource<Model> templateItemFrameMap();

        @Nullable Resource<Model> templateLantern();

        @Nullable Resource<Model> templateLeafLitter1();

        @Nullable Resource<Model> templateLeafLitter2();

        @Nullable Resource<Model> templateLeafLitter3();

        @Nullable Resource<Model> templateLeafLitter4();

        @Nullable Resource<Model> templateLightningRod();

        @Nullable Resource<Model> templateOrientableTrapdoorBottom();

        @Nullable Resource<Model> templateOrientableTrapdoorOpen();

        @Nullable Resource<Model> templateOrientableTrapdoorTop();

        @Nullable Resource<Model> templatePiston();

        @Nullable Resource<Model> templatePistonHead();

        @Nullable Resource<Model> templatePistonHeadShort();

        @Nullable Resource<Model> templatePottedAzaleaBush();

        @Nullable Resource<Model> templateRailRaisedNe();

        @Nullable Resource<Model> templateRailRaisedSw();

        @Nullable Resource<Model> templateRedstoneTorch();

        @Nullable Resource<Model> templateRedstoneTorchWall();

        @Nullable Resource<Model> templateSculkShrieker();

        @Nullable Resource<Model> templateSeagrass();

        @Nullable Resource<Model> templateShelfBody();

        @Nullable Resource<Model> templateShelfCenter();

        @Nullable Resource<Model> templateShelfInventory();

        @Nullable Resource<Model> templateShelfLeft();

        @Nullable Resource<Model> templateShelfRight();

        @Nullable Resource<Model> templateShelfUnconnected();

        @Nullable Resource<Model> templateShelfUnpowered();

        @Nullable Resource<Model> templateSignRot0();

        @Nullable Resource<Model> templateSignRot1();

        @Nullable Resource<Model> templateSignRot2();

        @Nullable Resource<Model> templateSignRot3();

        @Nullable Resource<Model> templateSingleFace();

        @Nullable Resource<Model> templateThreeCandles();

        @Nullable Resource<Model> templateThreeTurtleEggs();

        @Nullable Resource<Model> templateTorch();

        @Nullable Resource<Model> templateTorchUnlit();

        @Nullable Resource<Model> templateTorchWall();

        @Nullable Resource<Model> templateTorchWallUnlit();

        @Nullable Resource<Model> templateTrapdoorBottom();

        @Nullable Resource<Model> templateTrapdoorOpen();

        @Nullable Resource<Model> templateTrapdoorTop();

        @Nullable Resource<Model> templateTurtleEgg();

        @Nullable Resource<Model> templateTwoCandles();

        @Nullable Resource<Model> templateTwoTurtleEggs();

        @Nullable Resource<Model> templateVault();

        @Nullable Resource<Model> templateWallHangingSign();

        @Nullable Resource<Model> templateWallPost();

        @Nullable Resource<Model> templateWallSide();

        @Nullable Resource<Model> templateWallSideTall();

        @Nullable Resource<Model> templateWallSign();

        @Nullable Resource<Model> terracotta();

        @Nullable Resource<Model> testBlockAccept();

        @Nullable Resource<Model> testBlockFail();

        @Nullable Resource<Model> testBlockLog();

        @Nullable Resource<Model> testBlockStart();

        @Nullable Resource<Model> testInstanceBlock();

        @Nullable Resource<Model> thinBlock();

        @Nullable Resource<Model> threeDeadSeaPickles();

        @Nullable Resource<Model> threeSeaPickles();

        @Nullable Resource<Model> threeSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> threeTurtleEggs();

        @Nullable Resource<Model> threeVeryCrackedTurtleEggs();

        @Nullable Resource<Model> tintedCross();

        @Nullable Resource<Model> tintedFlowerPotCross();

        @Nullable Resource<Model> tintedGlass();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerCropStage0();

        @Nullable Resource<Model> torchflowerCropStage1();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialSpawner();

        @Nullable Resource<Model> trialSpawnerActive();

        @Nullable Resource<Model> trialSpawnerActiveOminous();

        @Nullable Resource<Model> trialSpawnerEjectingReward();

        @Nullable Resource<Model> trialSpawnerEjectingRewardOminous();

        @Nullable Resource<Model> trialSpawnerInactiveOminous();

        @Nullable Resource<Model> tripwireAttachedN();

        @Nullable Resource<Model> tripwireAttachedNe();

        @Nullable Resource<Model> tripwireAttachedNs();

        @Nullable Resource<Model> tripwireAttachedNse();

        @Nullable Resource<Model> tripwireAttachedNsew();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tripwireHookAttached();

        @Nullable Resource<Model> tripwireHookAttachedOn();

        @Nullable Resource<Model> tripwireHookOn();

        @Nullable Resource<Model> tripwireN();

        @Nullable Resource<Model> tripwireNe();

        @Nullable Resource<Model> tripwireNs();

        @Nullable Resource<Model> tripwireNse();

        @Nullable Resource<Model> tripwireNsew();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralBlock();

        @Nullable Resource<Model> tubeCoralFan();

        @Nullable Resource<Model> tubeCoralWallFan();

        @Nullable Resource<Model> tuff();

        @Nullable Resource<Model> tuffBrickSlab();

        @Nullable Resource<Model> tuffBrickSlabTop();

        @Nullable Resource<Model> tuffBrickStairs();

        @Nullable Resource<Model> tuffBrickStairsInner();

        @Nullable Resource<Model> tuffBrickStairsOuter();

        @Nullable Resource<Model> tuffBrickWallInventory();

        @Nullable Resource<Model> tuffBrickWallPost();

        @Nullable Resource<Model> tuffBrickWallSide();

        @Nullable Resource<Model> tuffBrickWallSideTall();

        @Nullable Resource<Model> tuffBricks();

        @Nullable Resource<Model> tuffSlab();

        @Nullable Resource<Model> tuffSlabTop();

        @Nullable Resource<Model> tuffStairs();

        @Nullable Resource<Model> tuffStairsInner();

        @Nullable Resource<Model> tuffStairsOuter();

        @Nullable Resource<Model> tuffWallInventory();

        @Nullable Resource<Model> tuffWallPost();

        @Nullable Resource<Model> tuffWallSide();

        @Nullable Resource<Model> tuffWallSideTall();

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> twistingVinesPlant();

        @Nullable Resource<Model> twoDeadSeaPickles();

        @Nullable Resource<Model> twoSeaPickles();

        @Nullable Resource<Model> twoSlightlyCrackedTurtleEggs();

        @Nullable Resource<Model> twoTurtleEggs();

        @Nullable Resource<Model> twoVeryCrackedTurtleEggs();

        @Nullable Resource<Model> vault();

        @Nullable Resource<Model> vaultActive();

        @Nullable Resource<Model> vaultActiveOminous();

        @Nullable Resource<Model> vaultEjectingReward();

        @Nullable Resource<Model> vaultEjectingRewardOminous();

        @Nullable Resource<Model> vaultOminous();

        @Nullable Resource<Model> vaultUnlocking();

        @Nullable Resource<Model> vaultUnlockingOminous();

        @Nullable Resource<Model> verdantFroglight();

        @Nullable Resource<Model> verdantFroglightHorizontal();

        @Nullable Resource<Model> veryCrackedTurtleEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wallInventory();

        @Nullable Resource<Model> wallTorch();

        @Nullable Resource<Model> warpedButton();

        @Nullable Resource<Model> warpedButtonInventory();

        @Nullable Resource<Model> warpedButtonPressed();

        @Nullable Resource<Model> warpedDoorBottomLeft();

        @Nullable Resource<Model> warpedDoorBottomLeftOpen();

        @Nullable Resource<Model> warpedDoorBottomRight();

        @Nullable Resource<Model> warpedDoorBottomRightOpen();

        @Nullable Resource<Model> warpedDoorTopLeft();

        @Nullable Resource<Model> warpedDoorTopLeftOpen();

        @Nullable Resource<Model> warpedDoorTopRight();

        @Nullable Resource<Model> warpedDoorTopRightOpen();

        @Nullable Resource<Model> warpedFenceGate();

        @Nullable Resource<Model> warpedFenceGateOpen();

        @Nullable Resource<Model> warpedFenceGateWall();

        @Nullable Resource<Model> warpedFenceGateWallOpen();

        @Nullable Resource<Model> warpedFenceInventory();

        @Nullable Resource<Model> warpedFencePost();

        @Nullable Resource<Model> warpedFenceSide();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedHangingSignAttachedRot0();

        @Nullable Resource<Model> warpedHangingSignAttachedRot1();

        @Nullable Resource<Model> warpedHangingSignAttachedRot2();

        @Nullable Resource<Model> warpedHangingSignAttachedRot3();

        @Nullable Resource<Model> warpedHangingSignRot0();

        @Nullable Resource<Model> warpedHangingSignRot1();

        @Nullable Resource<Model> warpedHangingSignRot2();

        @Nullable Resource<Model> warpedHangingSignRot3();

        @Nullable Resource<Model> warpedHyphae();

        @Nullable Resource<Model> warpedNylium();

        @Nullable Resource<Model> warpedPlanks();

        @Nullable Resource<Model> warpedPressurePlate();

        @Nullable Resource<Model> warpedPressurePlateDown();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedShelf();

        @Nullable Resource<Model> warpedShelfCenter();

        @Nullable Resource<Model> warpedShelfInventory();

        @Nullable Resource<Model> warpedShelfLeft();

        @Nullable Resource<Model> warpedShelfRight();

        @Nullable Resource<Model> warpedShelfUnconnected();

        @Nullable Resource<Model> warpedShelfUnpowered();

        @Nullable Resource<Model> warpedSignRot0();

        @Nullable Resource<Model> warpedSignRot1();

        @Nullable Resource<Model> warpedSignRot2();

        @Nullable Resource<Model> warpedSignRot3();

        @Nullable Resource<Model> warpedSlab();

        @Nullable Resource<Model> warpedSlabTop();

        @Nullable Resource<Model> warpedStairs();

        @Nullable Resource<Model> warpedStairsInner();

        @Nullable Resource<Model> warpedStairsOuter();

        @Nullable Resource<Model> warpedStem();

        @Nullable Resource<Model> warpedTrapdoorBottom();

        @Nullable Resource<Model> warpedTrapdoorOpen();

        @Nullable Resource<Model> warpedTrapdoorTop();

        @Nullable Resource<Model> warpedWallHangingSign();

        @Nullable Resource<Model> warpedWallSign();

        @Nullable Resource<Model> warpedWartBlock();

        @Nullable Resource<Model> water();

        @Nullable Resource<Model> waterCauldronFull();

        @Nullable Resource<Model> waterCauldronLevel1();

        @Nullable Resource<Model> waterCauldronLevel2();

        @Nullable Resource<Model> weatheredChiseledCopper();

        @Nullable Resource<Model> weatheredCopper();

        @Nullable Resource<Model> weatheredCopperBarsCap();

        @Nullable Resource<Model> weatheredCopperBarsCapAlt();

        @Nullable Resource<Model> weatheredCopperBarsPost();

        @Nullable Resource<Model> weatheredCopperBarsPostEnds();

        @Nullable Resource<Model> weatheredCopperBarsSide();

        @Nullable Resource<Model> weatheredCopperBarsSideAlt();

        @Nullable Resource<Model> weatheredCopperBulb();

        @Nullable Resource<Model> weatheredCopperBulbLit();

        @Nullable Resource<Model> weatheredCopperBulbLitPowered();

        @Nullable Resource<Model> weatheredCopperBulbPowered();

        @Nullable Resource<Model> weatheredCopperChain();

        @Nullable Resource<Model> weatheredCopperChest();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeft();

        @Nullable Resource<Model> weatheredCopperDoorBottomLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorBottomRight();

        @Nullable Resource<Model> weatheredCopperDoorBottomRightOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopLeft();

        @Nullable Resource<Model> weatheredCopperDoorTopLeftOpen();

        @Nullable Resource<Model> weatheredCopperDoorTopRight();

        @Nullable Resource<Model> weatheredCopperDoorTopRightOpen();

        @Nullable Resource<Model> weatheredCopperGolemStatue();

        @Nullable Resource<Model> weatheredCopperGrate();

        @Nullable Resource<Model> weatheredCopperLantern();

        @Nullable Resource<Model> weatheredCopperLanternHanging();

        @Nullable Resource<Model> weatheredCopperTrapdoorBottom();

        @Nullable Resource<Model> weatheredCopperTrapdoorOpen();

        @Nullable Resource<Model> weatheredCopperTrapdoorTop();

        @Nullable Resource<Model> weatheredCutCopper();

        @Nullable Resource<Model> weatheredCutCopperSlab();

        @Nullable Resource<Model> weatheredCutCopperSlabTop();

        @Nullable Resource<Model> weatheredCutCopperStairs();

        @Nullable Resource<Model> weatheredCutCopperStairsInner();

        @Nullable Resource<Model> weatheredCutCopperStairsOuter();

        @Nullable Resource<Model> weatheredLightningRod();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> weepingVinesPlant();

        @Nullable Resource<Model> wetSponge();

        @Nullable Resource<Model> wheatStage0();

        @Nullable Resource<Model> wheatStage1();

        @Nullable Resource<Model> wheatStage2();

        @Nullable Resource<Model> wheatStage3();

        @Nullable Resource<Model> wheatStage4();

        @Nullable Resource<Model> wheatStage5();

        @Nullable Resource<Model> wheatStage6();

        @Nullable Resource<Model> wheatStage7();

        @Nullable Resource<Model> whiteBedFoot();

        @Nullable Resource<Model> whiteBedHead();

        @Nullable Resource<Model> whiteCandleCake();

        @Nullable Resource<Model> whiteCandleCakeLit();

        @Nullable Resource<Model> whiteCandleFourCandles();

        @Nullable Resource<Model> whiteCandleFourCandlesLit();

        @Nullable Resource<Model> whiteCandleOneCandle();

        @Nullable Resource<Model> whiteCandleOneCandleLit();

        @Nullable Resource<Model> whiteCandleThreeCandles();

        @Nullable Resource<Model> whiteCandleThreeCandlesLit();

        @Nullable Resource<Model> whiteCandleTwoCandles();

        @Nullable Resource<Model> whiteCandleTwoCandlesLit();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteConcrete();

        @Nullable Resource<Model> whiteConcretePowder();

        @Nullable Resource<Model> whiteConcreteSlab();

        @Nullable Resource<Model> whiteConcreteSlabTop();

        @Nullable Resource<Model> whiteConcreteStairs();

        @Nullable Resource<Model> whiteConcreteStairsInner();

        @Nullable Resource<Model> whiteConcreteStairsOuter();

        @Nullable Resource<Model> whiteGlazedTerracotta();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPaneNoside();

        @Nullable Resource<Model> whiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> whiteStainedGlassPanePost();

        @Nullable Resource<Model> whiteStainedGlassPaneSide();

        @Nullable Resource<Model> whiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> whiteTerracotta();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> whiteWoolSlab();

        @Nullable Resource<Model> whiteWoolSlabTop();

        @Nullable Resource<Model> whiteWoolStairs();

        @Nullable Resource<Model> whiteWoolStairsInner();

        @Nullable Resource<Model> whiteWoolStairsOuter();

        @Nullable Resource<Model> wildflowers1();

        @Nullable Resource<Model> wildflowers2();

        @Nullable Resource<Model> wildflowers3();

        @Nullable Resource<Model> wildflowers4();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> yellowBedFoot();

        @Nullable Resource<Model> yellowBedHead();

        @Nullable Resource<Model> yellowCandleCake();

        @Nullable Resource<Model> yellowCandleCakeLit();

        @Nullable Resource<Model> yellowCandleFourCandles();

        @Nullable Resource<Model> yellowCandleFourCandlesLit();

        @Nullable Resource<Model> yellowCandleOneCandle();

        @Nullable Resource<Model> yellowCandleOneCandleLit();

        @Nullable Resource<Model> yellowCandleThreeCandles();

        @Nullable Resource<Model> yellowCandleThreeCandlesLit();

        @Nullable Resource<Model> yellowCandleTwoCandles();

        @Nullable Resource<Model> yellowCandleTwoCandlesLit();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowConcrete();

        @Nullable Resource<Model> yellowConcretePowder();

        @Nullable Resource<Model> yellowConcreteSlab();

        @Nullable Resource<Model> yellowConcreteSlabTop();

        @Nullable Resource<Model> yellowConcreteStairs();

        @Nullable Resource<Model> yellowConcreteStairsInner();

        @Nullable Resource<Model> yellowConcreteStairsOuter();

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowPoplarLeaves();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

        @Nullable Resource<Model> yellowWoolSlab();

        @Nullable Resource<Model> yellowWoolSlabTop();

        @Nullable Resource<Model> yellowWoolStairs();

        @Nullable Resource<Model> yellowWoolStairsInner();

        @Nullable Resource<Model> yellowWoolStairsOuter();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> abandonedCampMap();

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaChestBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaHangingSign();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSign();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> allaySpawnEgg();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> amethystBud();

        @Nullable Resource<Model> amethystCluster();

        @Nullable Resource<Model> amethystShard();

        @Nullable Resource<Model> anglerPotterySherd();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> archerPotterySherd();

        @Nullable Resource<Model> armadilloScute();

        @Nullable Resource<Model> armadilloSpawnEgg();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> armsUpPotterySherd();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> axolotlBucket();

        @Nullable Resource<Model> axolotlSpawnEgg();

        @Nullable Resource<Model> azureBluet();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> bamboo();

        @Nullable Resource<Model> bambooChestRaft();

        @Nullable Resource<Model> bambooDoor();

        @Nullable Resource<Model> bambooHangingSign();

        @Nullable Resource<Model> bambooRaft();

        @Nullable Resource<Model> bambooSign();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beeSpawnEgg();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> bell();

        @Nullable Resource<Model> bigDripleaf();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchChestBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchHangingSign();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSign();

        @Nullable Resource<Model> blackBundle();

        @Nullable Resource<Model> blackBundleOpenBack();

        @Nullable Resource<Model> blackBundleOpenFront();

        @Nullable Resource<Model> blackCandle();

        @Nullable Resource<Model> blackCushion();

        @Nullable Resource<Model> blackDye();

        @Nullable Resource<Model> blackHarness();

        @Nullable Resource<Model> blackShulkerBox();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> bladePotterySherd();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blazeSpawnEgg();

        @Nullable Resource<Model> blueBundle();

        @Nullable Resource<Model> blueBundleOpenBack();

        @Nullable Resource<Model> blueBundleOpenFront();

        @Nullable Resource<Model> blueCandle();

        @Nullable Resource<Model> blueCushion();

        @Nullable Resource<Model> blueDye();

        @Nullable Resource<Model> blueEgg();

        @Nullable Resource<Model> blueHarness();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueShulkerBox();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> boggedSpawnEgg();

        @Nullable Resource<Model> boltArmorTrimSmithingTemplate();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bordureIndentedBannerPattern();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> brainCoral();

        @Nullable Resource<Model> brainCoralFan();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> breezeRod();

        @Nullable Resource<Model> breezeSpawnEgg();

        @Nullable Resource<Model> brewerPotterySherd();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brownBundle();

        @Nullable Resource<Model> brownBundleOpenBack();

        @Nullable Resource<Model> brownBundleOpenFront();

        @Nullable Resource<Model> brownCandle();

        @Nullable Resource<Model> brownCushion();

        @Nullable Resource<Model> brownDye();

        @Nullable Resource<Model> brownEgg();

        @Nullable Resource<Model> brownHarness();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownShulkerBox();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brush();

        @Nullable Resource<Model> brushBrushing0();

        @Nullable Resource<Model> brushBrushing1();

        @Nullable Resource<Model> brushBrushing2();

        @Nullable Resource<Model> bubbleCoral();

        @Nullable Resource<Model> bubbleCoralFan();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> bundle();

        @Nullable Resource<Model> bundleOpenBack();

        @Nullable Resource<Model> bundleOpenFront();

        @Nullable Resource<Model> buriedAncientCityMap();

        @Nullable Resource<Model> buriedMineshaftMap();

        @Nullable Resource<Model> buriedTreasureMap();

        @Nullable Resource<Model> buriedTrialChambersMap();

        @Nullable Resource<Model> burnPotterySherd();

        @Nullable Resource<Model> bush();

        @Nullable Resource<Model> cactusFlower();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> camelHuskSpawnEgg();

        @Nullable Resource<Model> camelSpawnEgg();

        @Nullable Resource<Model> campfire();

        @Nullable Resource<Model> candle();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> catSpawnEgg();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> caveSpiderSpawnEgg();

        @Nullable Resource<Model> chainmailBoots();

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

        @Nullable Resource<Model> chainmailBootsResinTrim();

        @Nullable Resource<Model> chainmailChestplate();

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

        @Nullable Resource<Model> chainmailChestplateResinTrim();

        @Nullable Resource<Model> chainmailHelmet();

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

        @Nullable Resource<Model> chainmailHelmetResinTrim();

        @Nullable Resource<Model> chainmailLeggings();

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

        @Nullable Resource<Model> chainmailLeggingsResinTrim();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> cherryBoat();

        @Nullable Resource<Model> cherryChestBoat();

        @Nullable Resource<Model> cherryDoor();

        @Nullable Resource<Model> cherryHangingSign();

        @Nullable Resource<Model> cherrySapling();

        @Nullable Resource<Model> cherrySign();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chickenSpawnEgg();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock00();

        @Nullable Resource<Model> clock01();

        @Nullable Resource<Model> clock02();

        @Nullable Resource<Model> clock03();

        @Nullable Resource<Model> clock04();

        @Nullable Resource<Model> clock05();

        @Nullable Resource<Model> clock06();

        @Nullable Resource<Model> clock07();

        @Nullable Resource<Model> clock08();

        @Nullable Resource<Model> clock09();

        @Nullable Resource<Model> clock10();

        @Nullable Resource<Model> clock11();

        @Nullable Resource<Model> clock12();

        @Nullable Resource<Model> clock13();

        @Nullable Resource<Model> clock14();

        @Nullable Resource<Model> clock15();

        @Nullable Resource<Model> clock16();

        @Nullable Resource<Model> clock17();

        @Nullable Resource<Model> clock18();

        @Nullable Resource<Model> clock19();

        @Nullable Resource<Model> clock20();

        @Nullable Resource<Model> clock21();

        @Nullable Resource<Model> clock22();

        @Nullable Resource<Model> clock23();

        @Nullable Resource<Model> clock24();

        @Nullable Resource<Model> clock25();

        @Nullable Resource<Model> clock26();

        @Nullable Resource<Model> clock27();

        @Nullable Resource<Model> clock28();

        @Nullable Resource<Model> clock29();

        @Nullable Resource<Model> clock30();

        @Nullable Resource<Model> clock31();

        @Nullable Resource<Model> clock32();

        @Nullable Resource<Model> clock33();

        @Nullable Resource<Model> clock34();

        @Nullable Resource<Model> clock35();

        @Nullable Resource<Model> clock36();

        @Nullable Resource<Model> clock37();

        @Nullable Resource<Model> clock38();

        @Nullable Resource<Model> clock39();

        @Nullable Resource<Model> clock40();

        @Nullable Resource<Model> clock41();

        @Nullable Resource<Model> clock42();

        @Nullable Resource<Model> clock43();

        @Nullable Resource<Model> clock44();

        @Nullable Resource<Model> clock45();

        @Nullable Resource<Model> clock46();

        @Nullable Resource<Model> clock47();

        @Nullable Resource<Model> clock48();

        @Nullable Resource<Model> clock49();

        @Nullable Resource<Model> clock50();

        @Nullable Resource<Model> clock51();

        @Nullable Resource<Model> clock52();

        @Nullable Resource<Model> clock53();

        @Nullable Resource<Model> clock54();

        @Nullable Resource<Model> clock55();

        @Nullable Resource<Model> clock56();

        @Nullable Resource<Model> clock57();

        @Nullable Resource<Model> clock58();

        @Nullable Resource<Model> clock59();

        @Nullable Resource<Model> clock60();

        @Nullable Resource<Model> clock61();

        @Nullable Resource<Model> clock62();

        @Nullable Resource<Model> clock63();

        @Nullable Resource<Model> closedEyeblossom();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coastArmorTrimSmithingTemplate();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaBeans();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> codBucket();

        @Nullable Resource<Model> codSpawnEgg();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> compass00();

        @Nullable Resource<Model> compass01();

        @Nullable Resource<Model> compass02();

        @Nullable Resource<Model> compass03();

        @Nullable Resource<Model> compass04();

        @Nullable Resource<Model> compass05();

        @Nullable Resource<Model> compass06();

        @Nullable Resource<Model> compass07();

        @Nullable Resource<Model> compass08();

        @Nullable Resource<Model> compass09();

        @Nullable Resource<Model> compass10();

        @Nullable Resource<Model> compass11();

        @Nullable Resource<Model> compass12();

        @Nullable Resource<Model> compass13();

        @Nullable Resource<Model> compass14();

        @Nullable Resource<Model> compass15();

        @Nullable Resource<Model> compass16();

        @Nullable Resource<Model> compass17();

        @Nullable Resource<Model> compass18();

        @Nullable Resource<Model> compass19();

        @Nullable Resource<Model> compass20();

        @Nullable Resource<Model> compass21();

        @Nullable Resource<Model> compass22();

        @Nullable Resource<Model> compass23();

        @Nullable Resource<Model> compass24();

        @Nullable Resource<Model> compass25();

        @Nullable Resource<Model> compass26();

        @Nullable Resource<Model> compass27();

        @Nullable Resource<Model> compass28();

        @Nullable Resource<Model> compass29();

        @Nullable Resource<Model> compass30();

        @Nullable Resource<Model> compass31();

        @Nullable Resource<Model> conduit();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> copperAxe();

        @Nullable Resource<Model> copperBars();

        @Nullable Resource<Model> copperBoots();

        @Nullable Resource<Model> copperBootsAmethystTrim();

        @Nullable Resource<Model> copperBootsCopperTrim();

        @Nullable Resource<Model> copperBootsDiamondTrim();

        @Nullable Resource<Model> copperBootsEmeraldTrim();

        @Nullable Resource<Model> copperBootsGoldTrim();

        @Nullable Resource<Model> copperBootsIronTrim();

        @Nullable Resource<Model> copperBootsLapisTrim();

        @Nullable Resource<Model> copperBootsNetheriteTrim();

        @Nullable Resource<Model> copperBootsQuartzTrim();

        @Nullable Resource<Model> copperBootsRedstoneTrim();

        @Nullable Resource<Model> copperBootsResinTrim();

        @Nullable Resource<Model> copperChain();

        @Nullable Resource<Model> copperChest();

        @Nullable Resource<Model> copperChestplate();

        @Nullable Resource<Model> copperChestplateAmethystTrim();

        @Nullable Resource<Model> copperChestplateCopperTrim();

        @Nullable Resource<Model> copperChestplateDiamondTrim();

        @Nullable Resource<Model> copperChestplateEmeraldTrim();

        @Nullable Resource<Model> copperChestplateGoldTrim();

        @Nullable Resource<Model> copperChestplateIronTrim();

        @Nullable Resource<Model> copperChestplateLapisTrim();

        @Nullable Resource<Model> copperChestplateNetheriteTrim();

        @Nullable Resource<Model> copperChestplateQuartzTrim();

        @Nullable Resource<Model> copperChestplateRedstoneTrim();

        @Nullable Resource<Model> copperChestplateResinTrim();

        @Nullable Resource<Model> copperDoor();

        @Nullable Resource<Model> copperGolemSpawnEgg();

        @Nullable Resource<Model> copperHelmet();

        @Nullable Resource<Model> copperHelmetAmethystTrim();

        @Nullable Resource<Model> copperHelmetCopperTrim();

        @Nullable Resource<Model> copperHelmetDiamondTrim();

        @Nullable Resource<Model> copperHelmetEmeraldTrim();

        @Nullable Resource<Model> copperHelmetGoldTrim();

        @Nullable Resource<Model> copperHelmetIronTrim();

        @Nullable Resource<Model> copperHelmetLapisTrim();

        @Nullable Resource<Model> copperHelmetNetheriteTrim();

        @Nullable Resource<Model> copperHelmetQuartzTrim();

        @Nullable Resource<Model> copperHelmetRedstoneTrim();

        @Nullable Resource<Model> copperHelmetResinTrim();

        @Nullable Resource<Model> copperHoe();

        @Nullable Resource<Model> copperHorseArmor();

        @Nullable Resource<Model> copperIngot();

        @Nullable Resource<Model> copperLantern();

        @Nullable Resource<Model> copperLeggings();

        @Nullable Resource<Model> copperLeggingsAmethystTrim();

        @Nullable Resource<Model> copperLeggingsCopperTrim();

        @Nullable Resource<Model> copperLeggingsDiamondTrim();

        @Nullable Resource<Model> copperLeggingsEmeraldTrim();

        @Nullable Resource<Model> copperLeggingsGoldTrim();

        @Nullable Resource<Model> copperLeggingsIronTrim();

        @Nullable Resource<Model> copperLeggingsLapisTrim();

        @Nullable Resource<Model> copperLeggingsNetheriteTrim();

        @Nullable Resource<Model> copperLeggingsQuartzTrim();

        @Nullable Resource<Model> copperLeggingsRedstoneTrim();

        @Nullable Resource<Model> copperLeggingsResinTrim();

        @Nullable Resource<Model> copperNautilusArmor();

        @Nullable Resource<Model> copperNugget();

        @Nullable Resource<Model> copperPickaxe();

        @Nullable Resource<Model> copperShovel();

        @Nullable Resource<Model> copperSpear();

        @Nullable Resource<Model> copperSpearInHand();

        @Nullable Resource<Model> copperSword();

        @Nullable Resource<Model> copperTorch();

        @Nullable Resource<Model> cornflower();

        @Nullable Resource<Model> cowSpawnEgg();

        @Nullable Resource<Model> creakingSpawnEgg();

        @Nullable Resource<Model> creeperBannerPattern();

        @Nullable Resource<Model> creeperSpawnEgg();

        @Nullable Resource<Model> crimsonDoor();

        @Nullable Resource<Model> crimsonFungus();

        @Nullable Resource<Model> crimsonHangingSign();

        @Nullable Resource<Model> crimsonRoots();

        @Nullable Resource<Model> crimsonSign();

        @Nullable Resource<Model> crossbow();

        @Nullable Resource<Model> crossbowArrow();

        @Nullable Resource<Model> crossbowFirework();

        @Nullable Resource<Model> crossbowPulling0();

        @Nullable Resource<Model> crossbowPulling1();

        @Nullable Resource<Model> crossbowPulling2();

        @Nullable Resource<Model> cyanBundle();

        @Nullable Resource<Model> cyanBundleOpenBack();

        @Nullable Resource<Model> cyanBundleOpenFront();

        @Nullable Resource<Model> cyanCandle();

        @Nullable Resource<Model> cyanCushion();

        @Nullable Resource<Model> cyanDye();

        @Nullable Resource<Model> cyanHarness();

        @Nullable Resource<Model> cyanShulkerBox();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> dangerPotterySherd();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakChestBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakHangingSign();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSign();

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBrainCoralFan();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadBubbleCoralFan();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadFireCoralFan();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadHornCoralFan();

        @Nullable Resource<Model> deadTubeCoral();

        @Nullable Resource<Model> deadTubeCoralFan();

        @Nullable Resource<Model> debugStick();

        @Nullable Resource<Model> decoratedPot();

        @Nullable Resource<Model> desertPyramidMap();

        @Nullable Resource<Model> desertVillageMap();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondBootsAmethystTrim();

        @Nullable Resource<Model> diamondBootsCopperTrim();

        @Nullable Resource<Model> diamondBootsDiamondTrim();

        @Nullable Resource<Model> diamondBootsEmeraldTrim();

        @Nullable Resource<Model> diamondBootsGoldTrim();

        @Nullable Resource<Model> diamondBootsIronTrim();

        @Nullable Resource<Model> diamondBootsLapisTrim();

        @Nullable Resource<Model> diamondBootsNetheriteTrim();

        @Nullable Resource<Model> diamondBootsQuartzTrim();

        @Nullable Resource<Model> diamondBootsRedstoneTrim();

        @Nullable Resource<Model> diamondBootsResinTrim();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondChestplateAmethystTrim();

        @Nullable Resource<Model> diamondChestplateCopperTrim();

        @Nullable Resource<Model> diamondChestplateDiamondTrim();

        @Nullable Resource<Model> diamondChestplateEmeraldTrim();

        @Nullable Resource<Model> diamondChestplateGoldTrim();

        @Nullable Resource<Model> diamondChestplateIronTrim();

        @Nullable Resource<Model> diamondChestplateLapisTrim();

        @Nullable Resource<Model> diamondChestplateNetheriteTrim();

        @Nullable Resource<Model> diamondChestplateQuartzTrim();

        @Nullable Resource<Model> diamondChestplateRedstoneTrim();

        @Nullable Resource<Model> diamondChestplateResinTrim();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHelmetAmethystTrim();

        @Nullable Resource<Model> diamondHelmetCopperTrim();

        @Nullable Resource<Model> diamondHelmetDiamondTrim();

        @Nullable Resource<Model> diamondHelmetEmeraldTrim();

        @Nullable Resource<Model> diamondHelmetGoldTrim();

        @Nullable Resource<Model> diamondHelmetIronTrim();

        @Nullable Resource<Model> diamondHelmetLapisTrim();

        @Nullable Resource<Model> diamondHelmetNetheriteTrim();

        @Nullable Resource<Model> diamondHelmetQuartzTrim();

        @Nullable Resource<Model> diamondHelmetRedstoneTrim();

        @Nullable Resource<Model> diamondHelmetResinTrim();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondLeggingsAmethystTrim();

        @Nullable Resource<Model> diamondLeggingsCopperTrim();

        @Nullable Resource<Model> diamondLeggingsDiamondTrim();

        @Nullable Resource<Model> diamondLeggingsEmeraldTrim();

        @Nullable Resource<Model> diamondLeggingsGoldTrim();

        @Nullable Resource<Model> diamondLeggingsIronTrim();

        @Nullable Resource<Model> diamondLeggingsLapisTrim();

        @Nullable Resource<Model> diamondLeggingsNetheriteTrim();

        @Nullable Resource<Model> diamondLeggingsQuartzTrim();

        @Nullable Resource<Model> diamondLeggingsRedstoneTrim();

        @Nullable Resource<Model> diamondLeggingsResinTrim();

        @Nullable Resource<Model> diamondNautilusArmor();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSpear();

        @Nullable Resource<Model> diamondSpearInHand();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> discFragment5();

        @Nullable Resource<Model> dolphinSpawnEgg();

        @Nullable Resource<Model> donkeySpawnEgg();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonHead();

        @Nullable Resource<Model> driedKelp();

        @Nullable Resource<Model> drownedSpawnEgg();

        @Nullable Resource<Model> duneArmorTrimSmithingTemplate();

        @Nullable Resource<Model> echoShard();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elderGuardianSpawnEgg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> elytraBroken();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantedGoldenApple();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderDragonSpawnEgg();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> endermanSpawnEgg();

        @Nullable Resource<Model> endermiteSpawnEgg();

        @Nullable Resource<Model> evokerSpawnEgg();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> explorerPotterySherd();

        @Nullable Resource<Model> exposedCopperBars();

        @Nullable Resource<Model> exposedCopperChain();

        @Nullable Resource<Model> exposedCopperChest();

        @Nullable Resource<Model> exposedCopperDoor();

        @Nullable Resource<Model> exposedCopperLantern();

        @Nullable Resource<Model> eyeArmorTrimSmithingTemplate();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fieldMasonedBannerPattern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireCoral();

        @Nullable Resource<Model> fireCoralFan();

        @Nullable Resource<Model> fireflyBush();

        @Nullable Resource<Model> fireworkRocket();

        @Nullable Resource<Model> fireworkStar();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowArmorTrimSmithingTemplate();

        @Nullable Resource<Model> flowBannerPattern();

        @Nullable Resource<Model> flowPotterySherd();

        @Nullable Resource<Model> flowerBannerPattern();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> foxSpawnEgg();

        @Nullable Resource<Model> friendPotterySherd();

        @Nullable Resource<Model> frogSpawnEgg();

        @Nullable Resource<Model> frogspawn();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastSpawnEgg();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> globeBannerPattern();

        @Nullable Resource<Model> glowBerries();

        @Nullable Resource<Model> glowInkSac();

        @Nullable Resource<Model> glowItemFrame();

        @Nullable Resource<Model> glowLichen();

        @Nullable Resource<Model> glowSquidSpawnEgg();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goatHorn();

        @Nullable Resource<Model> goatSpawnEgg();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenBootsAmethystTrim();

        @Nullable Resource<Model> goldenBootsCopperTrim();

        @Nullable Resource<Model> goldenBootsDiamondTrim();

        @Nullable Resource<Model> goldenBootsEmeraldTrim();

        @Nullable Resource<Model> goldenBootsGoldTrim();

        @Nullable Resource<Model> goldenBootsIronTrim();

        @Nullable Resource<Model> goldenBootsLapisTrim();

        @Nullable Resource<Model> goldenBootsNetheriteTrim();

        @Nullable Resource<Model> goldenBootsQuartzTrim();

        @Nullable Resource<Model> goldenBootsRedstoneTrim();

        @Nullable Resource<Model> goldenBootsResinTrim();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenChestplateAmethystTrim();

        @Nullable Resource<Model> goldenChestplateCopperTrim();

        @Nullable Resource<Model> goldenChestplateDiamondTrim();

        @Nullable Resource<Model> goldenChestplateEmeraldTrim();

        @Nullable Resource<Model> goldenChestplateGoldTrim();

        @Nullable Resource<Model> goldenChestplateIronTrim();

        @Nullable Resource<Model> goldenChestplateLapisTrim();

        @Nullable Resource<Model> goldenChestplateNetheriteTrim();

        @Nullable Resource<Model> goldenChestplateQuartzTrim();

        @Nullable Resource<Model> goldenChestplateRedstoneTrim();

        @Nullable Resource<Model> goldenChestplateResinTrim();

        @Nullable Resource<Model> goldenDandelion();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHelmetAmethystTrim();

        @Nullable Resource<Model> goldenHelmetCopperTrim();

        @Nullable Resource<Model> goldenHelmetDiamondTrim();

        @Nullable Resource<Model> goldenHelmetEmeraldTrim();

        @Nullable Resource<Model> goldenHelmetGoldTrim();

        @Nullable Resource<Model> goldenHelmetIronTrim();

        @Nullable Resource<Model> goldenHelmetLapisTrim();

        @Nullable Resource<Model> goldenHelmetNetheriteTrim();

        @Nullable Resource<Model> goldenHelmetQuartzTrim();

        @Nullable Resource<Model> goldenHelmetRedstoneTrim();

        @Nullable Resource<Model> goldenHelmetResinTrim();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenLeggingsAmethystTrim();

        @Nullable Resource<Model> goldenLeggingsCopperTrim();

        @Nullable Resource<Model> goldenLeggingsDiamondTrim();

        @Nullable Resource<Model> goldenLeggingsEmeraldTrim();

        @Nullable Resource<Model> goldenLeggingsGoldTrim();

        @Nullable Resource<Model> goldenLeggingsIronTrim();

        @Nullable Resource<Model> goldenLeggingsLapisTrim();

        @Nullable Resource<Model> goldenLeggingsNetheriteTrim();

        @Nullable Resource<Model> goldenLeggingsQuartzTrim();

        @Nullable Resource<Model> goldenLeggingsRedstoneTrim();

        @Nullable Resource<Model> goldenLeggingsResinTrim();

        @Nullable Resource<Model> goldenNautilusArmor();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSpear();

        @Nullable Resource<Model> goldenSpearInHand();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> grayBundle();

        @Nullable Resource<Model> grayBundleOpenBack();

        @Nullable Resource<Model> grayBundleOpenFront();

        @Nullable Resource<Model> grayCandle();

        @Nullable Resource<Model> grayCushion();

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayHarness();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenBundle();

        @Nullable Resource<Model> greenBundleOpenBack();

        @Nullable Resource<Model> greenBundleOpenFront();

        @Nullable Resource<Model> greenCandle();

        @Nullable Resource<Model> greenCushion();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenHarness();

        @Nullable Resource<Model> greenShulkerBox();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> guardianSpawnEgg();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> gusterBannerPattern();

        @Nullable Resource<Model> gusterPotterySherd();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldMace();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hangingRoots();

        @Nullable Resource<Model> happyGhastSpawnEgg();

        @Nullable Resource<Model> heartOfTheSea();

        @Nullable Resource<Model> heartPotterySherd();

        @Nullable Resource<Model> heartbreakPotterySherd();

        @Nullable Resource<Model> hoglinSpawnEgg();

        @Nullable Resource<Model> honeyBottle();

        @Nullable Resource<Model> honeycomb();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> hornCoral();

        @Nullable Resource<Model> hornCoralFan();

        @Nullable Resource<Model> horseSpawnEgg();

        @Nullable Resource<Model> hostArmorTrimSmithingTemplate();

        @Nullable Resource<Model> howlPotterySherd();

        @Nullable Resource<Model> huskSpawnEgg();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironBootsAmethystTrim();

        @Nullable Resource<Model> ironBootsCopperTrim();

        @Nullable Resource<Model> ironBootsDiamondTrim();

        @Nullable Resource<Model> ironBootsEmeraldTrim();

        @Nullable Resource<Model> ironBootsGoldTrim();

        @Nullable Resource<Model> ironBootsIronTrim();

        @Nullable Resource<Model> ironBootsLapisTrim();

        @Nullable Resource<Model> ironBootsNetheriteTrim();

        @Nullable Resource<Model> ironBootsQuartzTrim();

        @Nullable Resource<Model> ironBootsRedstoneTrim();

        @Nullable Resource<Model> ironBootsResinTrim();

        @Nullable Resource<Model> ironChain();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironChestplateAmethystTrim();

        @Nullable Resource<Model> ironChestplateCopperTrim();

        @Nullable Resource<Model> ironChestplateDiamondTrim();

        @Nullable Resource<Model> ironChestplateEmeraldTrim();

        @Nullable Resource<Model> ironChestplateGoldTrim();

        @Nullable Resource<Model> ironChestplateIronTrim();

        @Nullable Resource<Model> ironChestplateLapisTrim();

        @Nullable Resource<Model> ironChestplateNetheriteTrim();

        @Nullable Resource<Model> ironChestplateQuartzTrim();

        @Nullable Resource<Model> ironChestplateRedstoneTrim();

        @Nullable Resource<Model> ironChestplateResinTrim();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironGolemSpawnEgg();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHelmetAmethystTrim();

        @Nullable Resource<Model> ironHelmetCopperTrim();

        @Nullable Resource<Model> ironHelmetDiamondTrim();

        @Nullable Resource<Model> ironHelmetEmeraldTrim();

        @Nullable Resource<Model> ironHelmetGoldTrim();

        @Nullable Resource<Model> ironHelmetIronTrim();

        @Nullable Resource<Model> ironHelmetLapisTrim();

        @Nullable Resource<Model> ironHelmetNetheriteTrim();

        @Nullable Resource<Model> ironHelmetQuartzTrim();

        @Nullable Resource<Model> ironHelmetRedstoneTrim();

        @Nullable Resource<Model> ironHelmetResinTrim();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironLeggingsAmethystTrim();

        @Nullable Resource<Model> ironLeggingsCopperTrim();

        @Nullable Resource<Model> ironLeggingsDiamondTrim();

        @Nullable Resource<Model> ironLeggingsEmeraldTrim();

        @Nullable Resource<Model> ironLeggingsGoldTrim();

        @Nullable Resource<Model> ironLeggingsIronTrim();

        @Nullable Resource<Model> ironLeggingsLapisTrim();

        @Nullable Resource<Model> ironLeggingsNetheriteTrim();

        @Nullable Resource<Model> ironLeggingsQuartzTrim();

        @Nullable Resource<Model> ironLeggingsRedstoneTrim();

        @Nullable Resource<Model> ironLeggingsResinTrim();

        @Nullable Resource<Model> ironNautilusArmor();

        @Nullable Resource<Model> ironNugget();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSpear();

        @Nullable Resource<Model> ironSpearInHand();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleChestBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleHangingSign();

        @Nullable Resource<Model> junglePyramidMap();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSign();

        @Nullable Resource<Model> kelp();

        @Nullable Resource<Model> knowledgeBook();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lantern();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> largeAmethystBud();

        @Nullable Resource<Model> largeFern();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leafLitter();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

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

        @Nullable Resource<Model> leatherBootsResinTrim();

        @Nullable Resource<Model> leatherChestplate();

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

        @Nullable Resource<Model> leatherChestplateResinTrim();

        @Nullable Resource<Model> leatherHelmet();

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

        @Nullable Resource<Model> leatherHelmetResinTrim();

        @Nullable Resource<Model> leatherHorseArmor();

        @Nullable Resource<Model> leatherLeggings();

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

        @Nullable Resource<Model> leatherLeggingsResinTrim();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> light00();

        @Nullable Resource<Model> light01();

        @Nullable Resource<Model> light02();

        @Nullable Resource<Model> light03();

        @Nullable Resource<Model> light04();

        @Nullable Resource<Model> light05();

        @Nullable Resource<Model> light06();

        @Nullable Resource<Model> light07();

        @Nullable Resource<Model> light08();

        @Nullable Resource<Model> light09();

        @Nullable Resource<Model> light10();

        @Nullable Resource<Model> light11();

        @Nullable Resource<Model> light12();

        @Nullable Resource<Model> light13();

        @Nullable Resource<Model> light14();

        @Nullable Resource<Model> light15();

        @Nullable Resource<Model> lightBlueBundle();

        @Nullable Resource<Model> lightBlueBundleOpenBack();

        @Nullable Resource<Model> lightBlueBundleOpenFront();

        @Nullable Resource<Model> lightBlueCandle();

        @Nullable Resource<Model> lightBlueCushion();

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueHarness();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayBundle();

        @Nullable Resource<Model> lightGrayBundleOpenBack();

        @Nullable Resource<Model> lightGrayBundleOpenFront();

        @Nullable Resource<Model> lightGrayCandle();

        @Nullable Resource<Model> lightGrayCushion();

        @Nullable Resource<Model> lightGrayDye();

        @Nullable Resource<Model> lightGrayHarness();

        @Nullable Resource<Model> lightGrayShulkerBox();

        @Nullable Resource<Model> lightGrayStainedGlassPane();

        @Nullable Resource<Model> lilac();

        @Nullable Resource<Model> lilyOfTheValley();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeBundle();

        @Nullable Resource<Model> limeBundleOpenBack();

        @Nullable Resource<Model> limeBundleOpenFront();

        @Nullable Resource<Model> limeCandle();

        @Nullable Resource<Model> limeCushion();

        @Nullable Resource<Model> limeDye();

        @Nullable Resource<Model> limeHarness();

        @Nullable Resource<Model> limeShulkerBox();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> lingeringPotion();

        @Nullable Resource<Model> llamaSpawnEgg();

        @Nullable Resource<Model> mace();

        @Nullable Resource<Model> magentaBundle();

        @Nullable Resource<Model> magentaBundleOpenBack();

        @Nullable Resource<Model> magentaBundleOpenFront();

        @Nullable Resource<Model> magentaCandle();

        @Nullable Resource<Model> magentaCushion();

        @Nullable Resource<Model> magentaDye();

        @Nullable Resource<Model> magentaHarness();

        @Nullable Resource<Model> magentaShulkerBox();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> magmaCubeSpawnEgg();

        @Nullable Resource<Model> mangroveBoat();

        @Nullable Resource<Model> mangroveChestBoat();

        @Nullable Resource<Model> mangroveDoor();

        @Nullable Resource<Model> mangroveHangingSign();

        @Nullable Resource<Model> mangrovePropagule();

        @Nullable Resource<Model> mangroveSign();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mediumAmethystBud();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> minerPotterySherd();

        @Nullable Resource<Model> mojangBannerPattern();

        @Nullable Resource<Model> mooshroomSpawnEgg();

        @Nullable Resource<Model> mournerPotterySherd();

        @Nullable Resource<Model> muleSpawnEgg();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> musicDisc11();

        @Nullable Resource<Model> musicDisc13();

        @Nullable Resource<Model> musicDisc5();

        @Nullable Resource<Model> musicDiscBlocks();

        @Nullable Resource<Model> musicDiscBounce();

        @Nullable Resource<Model> musicDiscCat();

        @Nullable Resource<Model> musicDiscChirp();

        @Nullable Resource<Model> musicDiscCreator();

        @Nullable Resource<Model> musicDiscCreatorMusicBox();

        @Nullable Resource<Model> musicDiscFar();

        @Nullable Resource<Model> musicDiscLavaChicken();

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

        @Nullable Resource<Model> musicDiscOtherside();

        @Nullable Resource<Model> musicDiscPigstep();

        @Nullable Resource<Model> musicDiscPrecipice();

        @Nullable Resource<Model> musicDiscRelic();

        @Nullable Resource<Model> musicDiscStal();

        @Nullable Resource<Model> musicDiscStrad();

        @Nullable Resource<Model> musicDiscTears();

        @Nullable Resource<Model> musicDiscWait();

        @Nullable Resource<Model> musicDiscWard();

        @Nullable Resource<Model> mutton();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> nautilusShell();

        @Nullable Resource<Model> nautilusSpawnEgg();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherSprouts();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netheriteAxe();

        @Nullable Resource<Model> netheriteBoots();

        @Nullable Resource<Model> netheriteBootsAmethystTrim();

        @Nullable Resource<Model> netheriteBootsCopperTrim();

        @Nullable Resource<Model> netheriteBootsDiamondTrim();

        @Nullable Resource<Model> netheriteBootsEmeraldTrim();

        @Nullable Resource<Model> netheriteBootsGoldTrim();

        @Nullable Resource<Model> netheriteBootsIronTrim();

        @Nullable Resource<Model> netheriteBootsLapisTrim();

        @Nullable Resource<Model> netheriteBootsNetheriteTrim();

        @Nullable Resource<Model> netheriteBootsQuartzTrim();

        @Nullable Resource<Model> netheriteBootsRedstoneTrim();

        @Nullable Resource<Model> netheriteBootsResinTrim();

        @Nullable Resource<Model> netheriteChestplate();

        @Nullable Resource<Model> netheriteChestplateAmethystTrim();

        @Nullable Resource<Model> netheriteChestplateCopperTrim();

        @Nullable Resource<Model> netheriteChestplateDiamondTrim();

        @Nullable Resource<Model> netheriteChestplateEmeraldTrim();

        @Nullable Resource<Model> netheriteChestplateGoldTrim();

        @Nullable Resource<Model> netheriteChestplateIronTrim();

        @Nullable Resource<Model> netheriteChestplateLapisTrim();

        @Nullable Resource<Model> netheriteChestplateNetheriteTrim();

        @Nullable Resource<Model> netheriteChestplateQuartzTrim();

        @Nullable Resource<Model> netheriteChestplateRedstoneTrim();

        @Nullable Resource<Model> netheriteChestplateResinTrim();

        @Nullable Resource<Model> netheriteHelmet();

        @Nullable Resource<Model> netheriteHelmetAmethystTrim();

        @Nullable Resource<Model> netheriteHelmetCopperTrim();

        @Nullable Resource<Model> netheriteHelmetDiamondTrim();

        @Nullable Resource<Model> netheriteHelmetEmeraldTrim();

        @Nullable Resource<Model> netheriteHelmetGoldTrim();

        @Nullable Resource<Model> netheriteHelmetIronTrim();

        @Nullable Resource<Model> netheriteHelmetLapisTrim();

        @Nullable Resource<Model> netheriteHelmetNetheriteTrim();

        @Nullable Resource<Model> netheriteHelmetQuartzTrim();

        @Nullable Resource<Model> netheriteHelmetRedstoneTrim();

        @Nullable Resource<Model> netheriteHelmetResinTrim();

        @Nullable Resource<Model> netheriteHoe();

        @Nullable Resource<Model> netheriteHorseArmor();

        @Nullable Resource<Model> netheriteIngot();

        @Nullable Resource<Model> netheriteLeggings();

        @Nullable Resource<Model> netheriteLeggingsAmethystTrim();

        @Nullable Resource<Model> netheriteLeggingsCopperTrim();

        @Nullable Resource<Model> netheriteLeggingsDiamondTrim();

        @Nullable Resource<Model> netheriteLeggingsEmeraldTrim();

        @Nullable Resource<Model> netheriteLeggingsGoldTrim();

        @Nullable Resource<Model> netheriteLeggingsIronTrim();

        @Nullable Resource<Model> netheriteLeggingsLapisTrim();

        @Nullable Resource<Model> netheriteLeggingsNetheriteTrim();

        @Nullable Resource<Model> netheriteLeggingsQuartzTrim();

        @Nullable Resource<Model> netheriteLeggingsRedstoneTrim();

        @Nullable Resource<Model> netheriteLeggingsResinTrim();

        @Nullable Resource<Model> netheriteNautilusArmor();

        @Nullable Resource<Model> netheritePickaxe();

        @Nullable Resource<Model> netheriteScrap();

        @Nullable Resource<Model> netheriteShovel();

        @Nullable Resource<Model> netheriteSpear();

        @Nullable Resource<Model> netheriteSpearInHand();

        @Nullable Resource<Model> netheriteSword();

        @Nullable Resource<Model> netheriteUpgradeSmithingTemplate();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakChestBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakHangingSign();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oceanMonumentMap();

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBundle();

        @Nullable Resource<Model> orangeBundleOpenBack();

        @Nullable Resource<Model> orangeBundleOpenFront();

        @Nullable Resource<Model> orangeCandle();

        @Nullable Resource<Model> orangeCushion();

        @Nullable Resource<Model> orangeDye();

        @Nullable Resource<Model> orangeHarness();

        @Nullable Resource<Model> orangeShulkerBox();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> oxidizedCopperBars();

        @Nullable Resource<Model> oxidizedCopperChain();

        @Nullable Resource<Model> oxidizedCopperChest();

        @Nullable Resource<Model> oxidizedCopperDoor();

        @Nullable Resource<Model> oxidizedCopperLantern();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paleHangingMoss();

        @Nullable Resource<Model> paleOakBoat();

        @Nullable Resource<Model> paleOakChestBoat();

        @Nullable Resource<Model> paleOakDoor();

        @Nullable Resource<Model> paleOakHangingSign();

        @Nullable Resource<Model> paleOakSapling();

        @Nullable Resource<Model> paleOakSign();

        @Nullable Resource<Model> pandaSpawnEgg();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> parchedSpawnEgg();

        @Nullable Resource<Model> parrotSpawnEgg();

        @Nullable Resource<Model> peony();

        @Nullable Resource<Model> phantomMembrane();

        @Nullable Resource<Model> phantomSpawnEgg();

        @Nullable Resource<Model> pigSpawnEgg();

        @Nullable Resource<Model> piglinBannerPattern();

        @Nullable Resource<Model> piglinBruteSpawnEgg();

        @Nullable Resource<Model> piglinSpawnEgg();

        @Nullable Resource<Model> pillagerSpawnEgg();

        @Nullable Resource<Model> pinkBundle();

        @Nullable Resource<Model> pinkBundleOpenBack();

        @Nullable Resource<Model> pinkBundleOpenFront();

        @Nullable Resource<Model> pinkCandle();

        @Nullable Resource<Model> pinkCushion();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkHarness();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> plainsVillageMap();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

        @Nullable Resource<Model> poplarBoat();

        @Nullable Resource<Model> poplarChestBoat();

        @Nullable Resource<Model> poplarDoor();

        @Nullable Resource<Model> poplarHangingSign();

        @Nullable Resource<Model> poplarSapling();

        @Nullable Resource<Model> poplarSign();

        @Nullable Resource<Model> poppedChorusFruit();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> powderSnowBucket();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> prizePotterySherd();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pufferfishBucket();

        @Nullable Resource<Model> pufferfishSpawnEgg();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleBundle();

        @Nullable Resource<Model> purpleBundleOpenBack();

        @Nullable Resource<Model> purpleBundleOpenFront();

        @Nullable Resource<Model> purpleCandle();

        @Nullable Resource<Model> purpleCushion();

        @Nullable Resource<Model> purpleDye();

        @Nullable Resource<Model> purpleHarness();

        @Nullable Resource<Model> purpleShulkerBox();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitSpawnEgg();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> raiserArmorTrimSmithingTemplate();

        @Nullable Resource<Model> ravagerSpawnEgg();

        @Nullable Resource<Model> rawCopper();

        @Nullable Resource<Model> rawGold();

        @Nullable Resource<Model> rawIron();

        @Nullable Resource<Model> recoveryCompass00();

        @Nullable Resource<Model> recoveryCompass01();

        @Nullable Resource<Model> recoveryCompass02();

        @Nullable Resource<Model> recoveryCompass03();

        @Nullable Resource<Model> recoveryCompass04();

        @Nullable Resource<Model> recoveryCompass05();

        @Nullable Resource<Model> recoveryCompass06();

        @Nullable Resource<Model> recoveryCompass07();

        @Nullable Resource<Model> recoveryCompass08();

        @Nullable Resource<Model> recoveryCompass09();

        @Nullable Resource<Model> recoveryCompass10();

        @Nullable Resource<Model> recoveryCompass11();

        @Nullable Resource<Model> recoveryCompass12();

        @Nullable Resource<Model> recoveryCompass13();

        @Nullable Resource<Model> recoveryCompass14();

        @Nullable Resource<Model> recoveryCompass15();

        @Nullable Resource<Model> recoveryCompass16();

        @Nullable Resource<Model> recoveryCompass17();

        @Nullable Resource<Model> recoveryCompass18();

        @Nullable Resource<Model> recoveryCompass19();

        @Nullable Resource<Model> recoveryCompass20();

        @Nullable Resource<Model> recoveryCompass21();

        @Nullable Resource<Model> recoveryCompass22();

        @Nullable Resource<Model> recoveryCompass23();

        @Nullable Resource<Model> recoveryCompass24();

        @Nullable Resource<Model> recoveryCompass25();

        @Nullable Resource<Model> recoveryCompass26();

        @Nullable Resource<Model> recoveryCompass27();

        @Nullable Resource<Model> recoveryCompass28();

        @Nullable Resource<Model> recoveryCompass29();

        @Nullable Resource<Model> recoveryCompass30();

        @Nullable Resource<Model> recoveryCompass31();

        @Nullable Resource<Model> redBundle();

        @Nullable Resource<Model> redBundleOpenBack();

        @Nullable Resource<Model> redBundleOpenFront();

        @Nullable Resource<Model> redCandle();

        @Nullable Resource<Model> redCushion();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redHarness();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redShrub();

        @Nullable Resource<Model> redShulkerBox();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> resinBrick();

        @Nullable Resource<Model> resinClump();

        @Nullable Resource<Model> ribArmorTrimSmithingTemplate();

        @Nullable Resource<Model> roseBush();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> salmonBucket();

        @Nullable Resource<Model> salmonSpawnEgg();

        @Nullable Resource<Model> savannaVillageMap();

        @Nullable Resource<Model> scrapePotterySherd();

        @Nullable Resource<Model> sculkVein();

        @Nullable Resource<Model> seaPickle();

        @Nullable Resource<Model> seagrass();

        @Nullable Resource<Model> sentryArmorTrimSmithingTemplate();

        @Nullable Resource<Model> shaperArmorTrimSmithingTemplate();

        @Nullable Resource<Model> sheafPotterySherd();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> sheepSpawnEgg();

        @Nullable Resource<Model> shelterPotterySherd();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> shortDryGrass();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> shulkerBox();

        @Nullable Resource<Model> shulkerShell();

        @Nullable Resource<Model> shulkerSpawnEgg();

        @Nullable Resource<Model> silenceArmorTrimSmithingTemplate();

        @Nullable Resource<Model> silverfishSpawnEgg();

        @Nullable Resource<Model> skeletonHorseSpawnEgg();

        @Nullable Resource<Model> skeletonSpawnEgg();

        @Nullable Resource<Model> skullBannerPattern();

        @Nullable Resource<Model> skullPotterySherd();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> slimeSpawnEgg();

        @Nullable Resource<Model> smallAmethystBud();

        @Nullable Resource<Model> smallDripleaf();

        @Nullable Resource<Model> snifferEgg();

        @Nullable Resource<Model> snifferSpawnEgg();

        @Nullable Resource<Model> snortPotterySherd();

        @Nullable Resource<Model> snoutArmorTrimSmithingTemplate();

        @Nullable Resource<Model> snowGolemSpawnEgg();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> snowyVillageMap();

        @Nullable Resource<Model> soulCampfire();

        @Nullable Resource<Model> soulLantern();

        @Nullable Resource<Model> soulTorch();

        @Nullable Resource<Model> spearInHand();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> spiderSpawnEgg();

        @Nullable Resource<Model> spireArmorTrimSmithingTemplate();

        @Nullable Resource<Model> splashPotion();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceChestBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceHangingSign();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSign();

        @Nullable Resource<Model> spyglass();

        @Nullable Resource<Model> spyglassInHand();

        @Nullable Resource<Model> squidSpawnEgg();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSpear();

        @Nullable Resource<Model> stoneSpearInHand();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> straySpawnEgg();

        @Nullable Resource<Model> striderSpawnEgg();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> structureVoid();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> sulfurCubeBucket();

        @Nullable Resource<Model> sulfurCubeSpawnEgg();

        @Nullable Resource<Model> sulfurSpike();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> suspiciousStew();

        @Nullable Resource<Model> swampHutMap();

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tadpoleSpawnEgg();

        @Nullable Resource<Model> taigaVillageMap();

        @Nullable Resource<Model> tallDryGrass();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> templateBanner();

        @Nullable Resource<Model> templateBundleOpenBack();

        @Nullable Resource<Model> templateBundleOpenFront();

        @Nullable Resource<Model> templateChest();

        @Nullable Resource<Model> templateCopperGolemStatue();

        @Nullable Resource<Model> templateMusicDisc();

        @Nullable Resource<Model> templateShulkerBox();

        @Nullable Resource<Model> templateSkull();

        @Nullable Resource<Model> tideArmorTrimSmithingTemplate();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> tootingGoatHorn();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchflower();

        @Nullable Resource<Model> torchflowerSeeds();

        @Nullable Resource<Model> totemOfUndying();

        @Nullable Resource<Model> traderLlamaSpawnEgg();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> trialKey();

        @Nullable Resource<Model> trident();

        @Nullable Resource<Model> tridentInHand();

        @Nullable Resource<Model> tridentThrowing();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tropicalFish();

        @Nullable Resource<Model> tropicalFishBucket();

        @Nullable Resource<Model> tropicalFishSpawnEgg();

        @Nullable Resource<Model> tubeCoral();

        @Nullable Resource<Model> tubeCoralFan();

        @Nullable Resource<Model> turtleEgg();

        @Nullable Resource<Model> turtleHelmet();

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

        @Nullable Resource<Model> turtleHelmetResinTrim();

        @Nullable Resource<Model> turtleScute();

        @Nullable Resource<Model> turtleSpawnEgg();

        @Nullable Resource<Model> twistingVines();

        @Nullable Resource<Model> vexArmorTrimSmithingTemplate();

        @Nullable Resource<Model> vexSpawnEgg();

        @Nullable Resource<Model> villagerSpawnEgg();

        @Nullable Resource<Model> vindicatorSpawnEgg();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> wanderingTraderSpawnEgg();

        @Nullable Resource<Model> wardArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wardenSpawnEgg();

        @Nullable Resource<Model> warmOceanRuinsMap();

        @Nullable Resource<Model> warpedDoor();

        @Nullable Resource<Model> warpedFungus();

        @Nullable Resource<Model> warpedFungusOnAStick();

        @Nullable Resource<Model> warpedHangingSign();

        @Nullable Resource<Model> warpedRoots();

        @Nullable Resource<Model> warpedSign();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> wayfinderArmorTrimSmithingTemplate();

        @Nullable Resource<Model> weatheredCopperBars();

        @Nullable Resource<Model> weatheredCopperChain();

        @Nullable Resource<Model> weatheredCopperChest();

        @Nullable Resource<Model> weatheredCopperDoor();

        @Nullable Resource<Model> weatheredCopperLantern();

        @Nullable Resource<Model> weepingVines();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteBundle();

        @Nullable Resource<Model> whiteBundleOpenBack();

        @Nullable Resource<Model> whiteBundleOpenFront();

        @Nullable Resource<Model> whiteCandle();

        @Nullable Resource<Model> whiteCushion();

        @Nullable Resource<Model> whiteDye();

        @Nullable Resource<Model> whiteHarness();

        @Nullable Resource<Model> whiteShulkerBox();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> wildArmorTrimSmithingTemplate();

        @Nullable Resource<Model> wildflowers();

        @Nullable Resource<Model> windCharge();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherRose();

        @Nullable Resource<Model> witherSkeletonSpawnEgg();

        @Nullable Resource<Model> witherSpawnEgg();

        @Nullable Resource<Model> wolfArmor();

        @Nullable Resource<Model> wolfArmorDyed();

        @Nullable Resource<Model> wolfSpawnEgg();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSpear();

        @Nullable Resource<Model> woodenSpearInHand();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> woodlandMansionMap();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowBundle();

        @Nullable Resource<Model> yellowBundleOpenBack();

        @Nullable Resource<Model> yellowBundleOpenFront();

        @Nullable Resource<Model> yellowCandle();

        @Nullable Resource<Model> yellowCushion();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowHarness();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> zoglinSpawnEgg();

        @Nullable Resource<Model> zombieHorseSpawnEgg();

        @Nullable Resource<Model> zombieNautilusSpawnEgg();

        @Nullable Resource<Model> zombieSpawnEgg();

        @Nullable Resource<Model> zombieVillagerSpawnEgg();

        @Nullable Resource<Model> zombifiedPiglinSpawnEgg();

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

        @NotNull Feature.Tag banners();

        @NotNull Feature.Tag bars();

        @NotNull Feature.Tag baseStoneNether();

        @NotNull Feature.Tag baseStoneOverworld();

        @NotNull Feature.Tag batsSpawnableOn();

        @NotNull Feature.Tag beaconBaseBlocks();

        @NotNull Feature.Tag beds();

        @NotNull Feature.Tag beeAttractive();

        @NotNull Feature.Tag beeGrowables();

        @NotNull Feature.Tag beehives();

        @NotNull Feature.Tag beneathBambooPodzolReplaceable();

        @NotNull Feature.Tag beneathTreePodzolReplaceable();

        @NotNull Feature.Tag birchLogs();

        @NotNull Feature.Tag blocksDolphinJump();

        @NotNull Feature.Tag blocksFluidFlow();

        @NotNull Feature.Tag blocksLavaFireSpread();

        @NotNull Feature.Tag blocksMotion();

        @NotNull Feature.Tag blocksMotionInHeightmap();

        @NotNull Feature.Tag blocksMotionInHeightmapNoLeaves();

        @NotNull Feature.Tag blocksMotionNoLeaves();

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelSandStepSoundBlocks();

        @NotNull Feature.Tag camelsSpawnableOn();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag canGlideThrough();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cannotPlaceBasaltPillarOn();

        @NotNull Feature.Tag cannotReplaceBelowTreeTrunk();

        @NotNull Feature.Tag cannotSupportKelp();

        @NotNull Feature.Tag cannotSupportSeagrass();

        @NotNull Feature.Tag cannotSupportSnowLayer();

        @NotNull Feature.Tag catDoesNotTeleportTo();

        @NotNull Feature.Tag catsCanLieOn();

        @NotNull Feature.Tag catsCanSitOn();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag causesContinuousGeyserEruptions();

        @NotNull Feature.Tag causesPeriodicGeyserEruptions();

        @NotNull Feature.Tag causesSuffocation();

        @NotNull Feature.Tag caveVines();

        @NotNull Feature.Tag ceilingHangingSigns();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag climbable();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag combinationStepSoundBlocks();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag concrete();

        @NotNull Feature.Tag concretePowders();

        @NotNull Feature.Tag concreteSlabs();

        @NotNull Feature.Tag concreteStairs();

        @NotNull Feature.Tag conduitEffectBlock();

        @NotNull Feature.Tag convertibleToMud();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag coralBlocks();

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag corals();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag crops();

        @NotNull Feature.Tag crystalSoundBlocks();

        @NotNull Feature.Tag cushionUsesCollisionShape();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag dangerousForTeleportation();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag deepslateOreReplaceables();

        @NotNull Feature.Tag defaultImmuneTo();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doesNotBlockHoppers();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dragonImmune();

        @NotNull Feature.Tag dragonTransparent();

        @NotNull Feature.Tag dripstoneReplaceableBlocks();

        @NotNull Feature.Tag edibleForSheep();

        @NotNull Feature.Tag emeraldOres();

        @NotNull Feature.Tag enablesBubbleColumnDragDown();

        @NotNull Feature.Tag enablesBubbleColumnPushUp();

        @NotNull Feature.Tag enchantmentPowerProvider();

        @NotNull Feature.Tag enchantmentPowerTransmitter();

        @NotNull Feature.Tag endermanDoesNotTeleportTo();

        @NotNull Feature.Tag endermanHoldable();

        @NotNull Feature.Tag entitiesCanTeleportTo();

        @NotNull Feature.Tag fallDamageResetting();

        @NotNull Feature.Tag featuresCannotReplace();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fire();

        @NotNull Feature.Tag flowerPots();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag forestRockCanPlaceOn();

        @NotNull Feature.Tag foxImmuneTo();

        @NotNull Feature.Tag foxesSpawnableOn();

        @NotNull Feature.Tag frogPreferJumpTo();

        @NotNull Feature.Tag frogsSpawnableOn();

        @NotNull Feature.Tag geodeInvalidBlocks();

        @NotNull Feature.Tag glazedTerracotta();

        @NotNull Feature.Tag goatsSpawnableOn();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag grassBlocks();

        @NotNull Feature.Tag growsCrops();

        @NotNull Feature.Tag guardedByPiglins();

        @NotNull Feature.Tag happyGhastAvoids();

        @NotNull Feature.Tag heightSpecificOreReplaceables();

        @NotNull Feature.Tag hoglinRepellents();

        @NotNull Feature.Tag hugeBrownMushroomCanPlaceOn();

        @NotNull Feature.Tag hugeRedMushroomCanPlaceOn();

        @NotNull Feature.Tag ice();

        @NotNull Feature.Tag iceMeltsWhenDestroyedAbove();

        @NotNull Feature.Tag iceSpikeReplaceable();

        @NotNull Feature.Tag impermeable();

        @NotNull Feature.Tag incorrectForCopperTool();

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

        @NotNull Feature.Tag lanterns();

        @NotNull Feature.Tag lapisOres();

        @NotNull Feature.Tag lavaPoolStoneCannotReplace();

        @NotNull Feature.Tag leaves();

        @NotNull Feature.Tag lightningRods();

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

        @NotNull Feature.Tag mossBlocks();

        @NotNull Feature.Tag mossReplaceable();

        @NotNull Feature.Tag mud();

        @NotNull Feature.Tag needsDiamondTool();

        @NotNull Feature.Tag needsIronTool();

        @NotNull Feature.Tag needsStoneTool();

        @NotNull Feature.Tag netherPortalFrame();

        @NotNull Feature.Tag nylium();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag ores();

        @NotNull Feature.Tag overridesMushroomLightRequirement();

        @NotNull Feature.Tag overworldNaturalLogs();

        @NotNull Feature.Tag paleOakLogs();

        @NotNull Feature.Tag parrotsSpawnableOn();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag polarBearImmuneTo();

        @NotNull Feature.Tag polarBearsSpawnableOnAlternate();

        @NotNull Feature.Tag poplarLogs();

        @NotNull Feature.Tag portals();

        @NotNull Feature.Tag pressurePlates();

        @NotNull Feature.Tag preventMobSpawningInside();

        @NotNull Feature.Tag preventsNearbyLeafDecay();

        @NotNull Feature.Tag rabbitsSpawnableOn();

        @NotNull Feature.Tag rails();

        @NotNull Feature.Tag redstoneOres();

        @NotNull Feature.Tag replaceable();

        @NotNull Feature.Tag replaceableByMushrooms();

        @NotNull Feature.Tag replaceableByTrees();

        @NotNull Feature.Tag requiredForPoplarLeafAmbience();

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkGrowthInhibitors();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shearsExtremeBreakingSpeed();

        @NotNull Feature.Tag shearsMajorBreakingSpeed();

        @NotNull Feature.Tag shearsMinorBreakingSpeed();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag shulkerDoesNotTeleportTo();

        @NotNull Feature.Tag signs();

        @NotNull Feature.Tag skulls();

        @NotNull Feature.Tag slabs();

        @NotNull Feature.Tag smallFlowers();

        @NotNull Feature.Tag smeltsToGlass();

        @NotNull Feature.Tag snapsGoatHorn();

        @NotNull Feature.Tag snifferDiggableBlock();

        @NotNull Feature.Tag snifferEggHatchBoost();

        @NotNull Feature.Tag snow();

        @NotNull Feature.Tag snowGolemImmuneTo();

        @NotNull Feature.Tag soulFireBaseBlocks();

        @NotNull Feature.Tag soulSpeedBlocks();

        @NotNull Feature.Tag speedsUpZombieVillagerCuring();

        @NotNull Feature.Tag speleothems();

        @NotNull Feature.Tag spruceLogs();

        @NotNull Feature.Tag stairs();

        @NotNull Feature.Tag standingSigns();

        @NotNull Feature.Tag stoneBricks();

        @NotNull Feature.Tag stoneButtons();

        @NotNull Feature.Tag stoneOreReplaceables();

        @NotNull Feature.Tag stonePressurePlates();

        @NotNull Feature.Tag strayImmuneTo();

        @NotNull Feature.Tag striderWarmBlocks();

        @NotNull Feature.Tag substrateOverworld();

        @NotNull Feature.Tag sulfurSpikeReplaceableBlocks();

        @NotNull Feature.Tag supportOverrideCactusFlower();

        @NotNull Feature.Tag supportOverrideSnowLayer();

        @NotNull Feature.Tag supportsAzalea();

        @NotNull Feature.Tag supportsBamboo();

        @NotNull Feature.Tag supportsBigDripleaf();

        @NotNull Feature.Tag supportsCactus();

        @NotNull Feature.Tag supportsChorusFlower();

        @NotNull Feature.Tag supportsChorusPlant();

        @NotNull Feature.Tag supportsCocoa();

        @NotNull Feature.Tag supportsCrimsonFungus();

        @NotNull Feature.Tag supportsCrimsonRoots();

        @NotNull Feature.Tag supportsCrops();

        @NotNull Feature.Tag supportsDryVegetation();

        @NotNull Feature.Tag supportsFrogspawn();

        @NotNull Feature.Tag supportsHangingMangrovePropagule();

        @NotNull Feature.Tag supportsLilyPad();

        @NotNull Feature.Tag supportsMangrovePropagule();

        @NotNull Feature.Tag supportsMelonStem();

        @NotNull Feature.Tag supportsMelonStemFruit();

        @NotNull Feature.Tag supportsNetherSprouts();

        @NotNull Feature.Tag supportsNetherWart();

        @NotNull Feature.Tag supportsPumpkinStem();

        @NotNull Feature.Tag supportsPumpkinStemFruit();

        @NotNull Feature.Tag supportsSmallDripleaf();

        @NotNull Feature.Tag supportsStemCrops();

        @NotNull Feature.Tag supportsStemFruit();

        @NotNull Feature.Tag supportsSugarCane();

        @NotNull Feature.Tag supportsSugarCaneAdjacently();

        @NotNull Feature.Tag supportsVegetation();

        @NotNull Feature.Tag supportsWarpedFungus();

        @NotNull Feature.Tag supportsWarpedRoots();

        @NotNull Feature.Tag supportsWitherRose();

        @NotNull Feature.Tag suppressesBounce();

        @NotNull Feature.Tag swordEfficient();

        @NotNull Feature.Tag swordInstantlyMines();

        @NotNull Feature.Tag terracotta();

        @NotNull Feature.Tag trailRuinsReplaceable();

        @NotNull Feature.Tag trapdoors();

        @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds();

        @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds();

        @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds();

        @NotNull Feature.Tag turnsIntoDirtPath();

        @NotNull Feature.Tag turnsIntoFarmland();

        @NotNull Feature.Tag uncarvable();

        @NotNull Feature.Tag underwaterBonemeals();

        @NotNull Feature.Tag unstableBottomCenter();

        @NotNull Feature.Tag validSpawn();

        @NotNull Feature.Tag vibrationResonators();

        @NotNull Feature.Tag villagerBabiesCanJumpOnBed();

        @NotNull Feature.Tag villagersCanSleepOnBed();

        @NotNull Feature.Tag wallCorals();

        @NotNull Feature.Tag wallHangingSigns();

        @NotNull Feature.Tag wallPostOverride();

        @NotNull Feature.Tag wallSigns();

        @NotNull Feature.Tag walls();

        @NotNull Feature.Tag warpedStems();

        @NotNull Feature.Tag wartBlocks();

        @NotNull Feature.Tag washedAwayByFluids();

        @NotNull Feature.Tag witherImmune();

        @NotNull Feature.Tag witherImmuneTo();

        @NotNull Feature.Tag witherSkeletonImmuneTo();

        @NotNull Feature.Tag witherSummonBaseBlocks();

        @NotNull Feature.Tag wolvesSpawnableOn();

        @NotNull Feature.Tag woodenButtons();

        @NotNull Feature.Tag woodenDoors();

        @NotNull Feature.Tag woodenFences();

        @NotNull Feature.Tag woodenPressurePlates();

        @NotNull Feature.Tag woodenShelves();

        @NotNull Feature.Tag woodenSlabs();

        @NotNull Feature.Tag woodenStairs();

        @NotNull Feature.Tag woodenTrapdoors();

        @NotNull Feature.Tag wool();

        @NotNull Feature.Tag woolCarpets();

        @NotNull Feature.Tag woolSlabs();

        @NotNull Feature.Tag woolStairs();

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

        @NotNull Feature.Tag brewingPotionInputs();

        @NotNull Feature.Tag bundles();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelFood();

        @NotNull Feature.Tag camelHuskFood();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag catCollarDyes();

        @NotNull Feature.Tag catFood();

        @NotNull Feature.Tag cauldronCanRemoveDye();

        @NotNull Feature.Tag chains();

        @NotNull Feature.Tag cherryLogs();

        @NotNull Feature.Tag chestArmor();

        @NotNull Feature.Tag chestBoats();

        @NotNull Feature.Tag chickenFood();

        @NotNull Feature.Tag clonableMaps();

        @NotNull Feature.Tag clusterMaxHarvestables();

        @NotNull Feature.Tag coalOres();

        @NotNull Feature.Tag coals();

        @NotNull Feature.Tag compasses();

        @NotNull Feature.Tag completesFindTreeTutorial();

        @NotNull Feature.Tag concrete();

        @NotNull Feature.Tag concretePowders();

        @NotNull Feature.Tag concreteSlabs();

        @NotNull Feature.Tag concreteStairs();

        @NotNull Feature.Tag copper();

        @NotNull Feature.Tag copperChests();

        @NotNull Feature.Tag copperGolemStatues();

        @NotNull Feature.Tag copperOres();

        @NotNull Feature.Tag copperToolMaterials();

        @NotNull Feature.Tag cowFood();

        @NotNull Feature.Tag creeperDropMusicDiscs();

        @NotNull Feature.Tag creeperIgniters();

        @NotNull Feature.Tag crimsonStems();

        @NotNull Feature.Tag cushions();

        @NotNull Feature.Tag dampensVibrations();

        @NotNull Feature.Tag darkOakLogs();

        @NotNull Feature.Tag decoratedPotIngredients();

        @NotNull Feature.Tag decoratedPotSherds();

        @NotNull Feature.Tag diamondOres();

        @NotNull Feature.Tag diamondToolMaterials();

        @NotNull Feature.Tag dirt();

        @NotNull Feature.Tag doors();

        @NotNull Feature.Tag dousesCampfires();

        @NotNull Feature.Tag drownedPreferredWeapons();

        @NotNull Feature.Tag duplicatesAllays();

        @NotNull Feature.Tag dyes();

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

        @NotNull Feature.Tag extendableMaps();

        @NotNull Feature.Tag fenceGates();

        @NotNull Feature.Tag fences();

        @NotNull Feature.Tag fishes();

        @NotNull Feature.Tag flowers();

        @NotNull Feature.Tag footArmor();

        @NotNull Feature.Tag foxFood();

        @NotNull Feature.Tag freezeImmuneWearables();

        @NotNull Feature.Tag frogFood();

        @NotNull Feature.Tag furnaceFuelBottomTakeable();

        @NotNull Feature.Tag furnaceMinecartFuel();

        @NotNull Feature.Tag gazeDisguiseEquipment();

        @NotNull Feature.Tag glazedTerracotta();

        @NotNull Feature.Tag goatFood();

        @NotNull Feature.Tag goldOres();

        @NotNull Feature.Tag goldToolMaterials();

        @NotNull Feature.Tag grassBlocks();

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

        @NotNull Feature.Tag loomDyes();

        @NotNull Feature.Tag loomPatterns();

        @NotNull Feature.Tag mangroveLogs();

        @NotNull Feature.Tag mapInvisibilityEquipment();

        @NotNull Feature.Tag meat();

        @NotNull Feature.Tag metalNuggets();

        @NotNull Feature.Tag mossBlocks();

        @NotNull Feature.Tag mud();

        @NotNull Feature.Tag mushrooms();

        @NotNull Feature.Tag nautilusBucketFood();

        @NotNull Feature.Tag nautilusFood();

        @NotNull Feature.Tag nautilusTamingItems();

        @NotNull Feature.Tag netheriteToolMaterials();

        @NotNull Feature.Tag nonFlammableWood();

        @NotNull Feature.Tag noteblockTopInstruments();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag ocelotFood();

        @NotNull Feature.Tag ores();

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

        @NotNull Feature.Tag poplarLogs();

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

        @NotNull Feature.Tag sulfurCubeArchetypeBouncy();

        @NotNull Feature.Tag sulfurCubeArchetypeExplosive();

        @NotNull Feature.Tag sulfurCubeArchetypeFastFlat();

        @NotNull Feature.Tag sulfurCubeArchetypeFastSliding();

        @NotNull Feature.Tag sulfurCubeArchetypeHighResistance();

        @NotNull Feature.Tag sulfurCubeArchetypeHot();

        @NotNull Feature.Tag sulfurCubeArchetypeLight();

        @NotNull Feature.Tag sulfurCubeArchetypeRegular();

        @NotNull Feature.Tag sulfurCubeArchetypeSlowBouncy();

        @NotNull Feature.Tag sulfurCubeArchetypeSlowFlat();

        @NotNull Feature.Tag sulfurCubeArchetypeSlowSliding();

        @NotNull Feature.Tag sulfurCubeArchetypeSticky();

        @NotNull Feature.Tag sulfurCubeFood();

        @NotNull Feature.Tag sulfurCubeSwallowable();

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

        @NotNull Feature.Tag wolfCollarDyes();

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

        @NotNull Feature.Tag woolSlabs();

        @NotNull Feature.Tag woolStairs();

        @NotNull Feature.Tag zombieHorseFood();

    }

    @ApiStatus.NonExtendable
    interface FluidTags extends Minecraft2610Platform.FluidTags {

        @NotNull Feature.Tag axolotlTriesToFind();

        @NotNull Feature.Tag dolphinTriesToFind();

        @NotNull Feature.Tag entityFloatable();

        @NotNull Feature.Tag frogTriesToFindLandNear();

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft2620Platform.EntityTags {

        @NotNull Feature.Tag cannotBeDismountedByItemUsage();

    }

    @ApiStatus.NonExtendable
    interface RecipeTags extends Minecraft1160Platform.RecipeTags {

        @NotNull Feature.Tag brewing();

    }

    @ApiStatus.NonExtendable
    interface BiomeTags extends Minecraft12111Platform.BiomeTags {

        @NotNull Feature.Tag hasStructureAbandonedCampBambooJungle();

        @NotNull Feature.Tag hasStructureAbandonedCampBirchForest();

        @NotNull Feature.Tag hasStructureAbandonedCampCherryGrove();

        @NotNull Feature.Tag hasStructureAbandonedCampDappledForest();

        @NotNull Feature.Tag hasStructureAbandonedCampFlowerForest();

        @NotNull Feature.Tag hasStructureAbandonedCampForest();

        @NotNull Feature.Tag hasStructureAbandonedCampMeadow();

        @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthBirchForest();

        @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthPineTaiga();

        @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthSpruceTaiga();

        @NotNull Feature.Tag hasStructureAbandonedCampPaleGarden();

        @NotNull Feature.Tag hasStructureAbandonedCampSavanna();

        @NotNull Feature.Tag hasStructureAbandonedCampSnowyTaiga();

        @NotNull Feature.Tag hasStructureAbandonedCampSparseJungle();

        @NotNull Feature.Tag hasStructureAbandonedCampSwamp();

        @NotNull Feature.Tag hasStructureAbandonedCampTaiga();

        @NotNull Feature.Tag hasStructureAbandonedCampWindsweptForest();

        @NotNull Feature.Tag hasStructureAbandonedCampWoodedBadlands();

    }

    @ApiStatus.NonExtendable
    interface StructureTags {

        @NotNull Feature.Tag abandonedCamp();

        @NotNull Feature.Tag catsSpawnAsBlack();

        @NotNull Feature.Tag catsSpawnIn();

        @NotNull Feature.Tag dolphinLocated();

        @NotNull Feature.Tag eyeOfEnderLocated();

        @NotNull Feature.Tag mineshaft();

        @NotNull Feature.Tag oceanRuin();

        @NotNull Feature.Tag onAbandonedCampBambooJungle();

        @NotNull Feature.Tag onAbandonedCampBirchForest();

        @NotNull Feature.Tag onAbandonedCampCherryGrove();

        @NotNull Feature.Tag onAbandonedCampDappledForest();

        @NotNull Feature.Tag onAbandonedCampFlowerForest();

        @NotNull Feature.Tag onAbandonedCampPaleGarden();

        @NotNull Feature.Tag onAbandonedCampSwamp();

        @NotNull Feature.Tag onAbandonedCampWindsweptForest();

        @NotNull Feature.Tag onAncientCityMaps();

        @NotNull Feature.Tag onBuriedTrialChambersMaps();

        @NotNull Feature.Tag onDesertPyramidMaps();

        @NotNull Feature.Tag onDesertVillageMaps();

        @NotNull Feature.Tag onJunglePyramidMaps();

        @NotNull Feature.Tag onMineshaftMaps();

        @NotNull Feature.Tag onOceanMonumentMaps();

        @NotNull Feature.Tag onOceanRuinWarmMaps();

        @NotNull Feature.Tag onPlainsVillageMaps();

        @NotNull Feature.Tag onSavannaVillageMaps();

        @NotNull Feature.Tag onSnowyVillageMaps();

        @NotNull Feature.Tag onSwampHutMaps();

        @NotNull Feature.Tag onTaigaVillageMaps();

        @NotNull Feature.Tag onTreasureMaps();

        @NotNull Feature.Tag onWoodlandMansionMaps();

        @NotNull Feature.Tag ruinedPortal();

        @NotNull Feature.Tag shipwreck();

        @NotNull Feature.Tag village();

    }

}
