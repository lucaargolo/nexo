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
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft2620Platform extends MinecraftPlatform.Versioned {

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

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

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

        @NotNull SoundsItem item();

        @NotNull SoundsMusic music();

        @NotNull SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull Minecraft1219Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft1200Platform.LootsArchaeology archaeology();

        @NotNull LootsBlock block();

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

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1219Platform.ImagesMisc misc();

        @NotNull Minecraft12111Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1217Platform.ImagesPainting painting();

        @NotNull ImagesParticle particle();

        @NotNull Minecraft1219Platform.ImagesTrims trims();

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

        @NotNull Minecraft2610Platform.FluidTags fluid();

        @NotNull EntityTags entity();

        @NotNull Minecraft1160Platform.RecipeTags recipe();

        @NotNull Minecraft12111Platform.BiomeTags biome();

        @NotNull Minecraft1215Platform.StructureTags structure();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft2610Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> chiseledCinnabar();

        @NotNull Feature.Identity<BlockBase> chiseledSulfur();

        @NotNull Feature.Identity<BlockBase> cinnabar();

        @NotNull Feature.Identity<BlockBase> cinnabarBrickSlab();

        @NotNull Feature.Identity<BlockBase> cinnabarBrickStairs();

        @NotNull Feature.Identity<BlockBase> cinnabarBrickWall();

        @NotNull Feature.Identity<BlockBase> cinnabarBricks();

        @NotNull Feature.Identity<BlockBase> cinnabarSlab();

        @NotNull Feature.Identity<BlockBase> cinnabarStairs();

        @NotNull Feature.Identity<BlockBase> cinnabarWall();

        @NotNull Feature.Identity<BlockBase> polishedCinnabar();

        @NotNull Feature.Identity<BlockBase> polishedCinnabarSlab();

        @NotNull Feature.Identity<BlockBase> polishedCinnabarStairs();

        @NotNull Feature.Identity<BlockBase> polishedCinnabarWall();

        @NotNull Feature.Identity<BlockBase> polishedSulfur();

        @NotNull Feature.Identity<BlockBase> polishedSulfurSlab();

        @NotNull Feature.Identity<BlockBase> polishedSulfurStairs();

        @NotNull Feature.Identity<BlockBase> polishedSulfurWall();

        @NotNull Feature.Identity<BlockBase> potentSulfur();

        @NotNull Feature.Identity<BlockBase> sulfur();

        @NotNull Feature.Identity<BlockBase> sulfurBrickSlab();

        @NotNull Feature.Identity<BlockBase> sulfurBrickStairs();

        @NotNull Feature.Identity<BlockBase> sulfurBrickWall();

        @NotNull Feature.Identity<BlockBase> sulfurBricks();

        @NotNull Feature.Identity<BlockBase> sulfurSlab();

        @NotNull Feature.Identity<BlockBase> sulfurSpike();

        @NotNull Feature.Identity<BlockBase> sulfurStairs();

        @NotNull Feature.Identity<BlockBase> sulfurWall();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft2610Platform.Items {

        @NotNull Feature.Identity<ItemBase> chiseledCinnabar();

        @NotNull Feature.Identity<ItemBase> chiseledSulfur();

        @NotNull Feature.Identity<ItemBase> cinnabar();

        @NotNull Feature.Identity<ItemBase> cinnabarBrickSlab();

        @NotNull Feature.Identity<ItemBase> cinnabarBrickStairs();

        @NotNull Feature.Identity<ItemBase> cinnabarBrickWall();

        @NotNull Feature.Identity<ItemBase> cinnabarBricks();

        @NotNull Feature.Identity<ItemBase> cinnabarSlab();

        @NotNull Feature.Identity<ItemBase> cinnabarStairs();

        @NotNull Feature.Identity<ItemBase> cinnabarWall();

        @NotNull Feature.Identity<ItemBase> musicDiscBounce();

        @NotNull Feature.Identity<ItemBase> polishedCinnabar();

        @NotNull Feature.Identity<ItemBase> polishedCinnabarSlab();

        @NotNull Feature.Identity<ItemBase> polishedCinnabarStairs();

        @NotNull Feature.Identity<ItemBase> polishedCinnabarWall();

        @NotNull Feature.Identity<ItemBase> polishedSulfur();

        @NotNull Feature.Identity<ItemBase> polishedSulfurSlab();

        @NotNull Feature.Identity<ItemBase> polishedSulfurStairs();

        @NotNull Feature.Identity<ItemBase> polishedSulfurWall();

        @NotNull Feature.Identity<ItemBase> potentSulfur();

        @NotNull Feature.Identity<ItemBase> sulfur();

        @NotNull Feature.Identity<ItemBase> sulfurBrickSlab();

        @NotNull Feature.Identity<ItemBase> sulfurBrickStairs();

        @NotNull Feature.Identity<ItemBase> sulfurBrickWall();

        @NotNull Feature.Identity<ItemBase> sulfurBricks();

        @NotNull Feature.Identity<ItemBase> sulfurCubeBucket();

        @NotNull Feature.Identity<ItemBase> sulfurCubeSpawnEgg();

        @NotNull Feature.Identity<ItemBase> sulfurSlab();

        @NotNull Feature.Identity<ItemBase> sulfurSpike();

        @NotNull Feature.Identity<ItemBase> sulfurStairs();

        @NotNull Feature.Identity<ItemBase> sulfurWall();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft12111Platform.Entities {

        @NotNull Feature.Identity<EntityBase> sulfurCube();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft2610Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> cinnabarBreak();

        @NotNull Feature.Identity<SoundBase> cinnabarFall();

        @NotNull Feature.Identity<SoundBase> cinnabarHit();

        @NotNull Feature.Identity<SoundBase> cinnabarPlace();

        @NotNull Feature.Identity<SoundBase> cinnabarStep();

        @NotNull Feature.Identity<SoundBase> potentSulfurBreak();

        @NotNull Feature.Identity<SoundBase> potentSulfurFall();

        @NotNull Feature.Identity<SoundBase> potentSulfurGeyserContinuousEruption();

        @NotNull Feature.Identity<SoundBase> potentSulfurGeyserContinuousEruptionActive();

        @NotNull Feature.Identity<SoundBase> potentSulfurGeyserEruption();

        @NotNull Feature.Identity<SoundBase> potentSulfurGeyserEruptionActive();

        @NotNull Feature.Identity<SoundBase> potentSulfurHit();

        @NotNull Feature.Identity<SoundBase> potentSulfurNoxiousGas();

        @NotNull Feature.Identity<SoundBase> potentSulfurPlace();

        @NotNull Feature.Identity<SoundBase> potentSulfurStep();

        @NotNull Feature.Identity<SoundBase> sulfurBreak();

        @NotNull Feature.Identity<SoundBase> sulfurFall();

        @NotNull Feature.Identity<SoundBase> sulfurHit();

        @NotNull Feature.Identity<SoundBase> sulfurPlace();

        @NotNull Feature.Identity<SoundBase> sulfurStep();

        @NotNull Feature.Identity<SoundBase> sulfurSpikeBreak();

        @NotNull Feature.Identity<SoundBase> sulfurSpikeFall();

        @NotNull Feature.Identity<SoundBase> sulfurSpikeHit();

        @NotNull Feature.Identity<SoundBase> sulfurSpikeLand();

        @NotNull Feature.Identity<SoundBase> sulfurSpikePlace();

        @NotNull Feature.Identity<SoundBase> sulfurSpikeStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft2610Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> smallSulfurCubeDeath();

        @NotNull Feature.Identity<SoundBase> smallSulfurCubeEat();

        @NotNull Feature.Identity<SoundBase> smallSulfurCubeHurt();

        @NotNull Feature.Identity<SoundBase> smallSulfurCubeJump();

        @NotNull Feature.Identity<SoundBase> smallSulfurCubeSquish();

        @NotNull Feature.Identity<SoundBase> sulfurCubeAbsorb();

        @NotNull Feature.Identity<SoundBase> sulfurCubeBounce();

        @NotNull Feature.Identity<SoundBase> sulfurCubeBouncyHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeBouncyPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeDeath();

        @NotNull Feature.Identity<SoundBase> sulfurCubeEject();

        @NotNull Feature.Identity<SoundBase> sulfurCubeExplosiveHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeExplosivePush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeFastFlatHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeFastFlatPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeFastSlidingHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeFastSlidingPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeHighResistanceHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeHighResistancePush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeHotHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeHotPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeHurt();

        @NotNull Feature.Identity<SoundBase> sulfurCubeJump();

        @NotNull Feature.Identity<SoundBase> sulfurCubeLightHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeLightPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeRegularHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeRegularPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowBouncyHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowBouncyPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowFlatHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowFlatPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowSlidingHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSlowSlidingPush();

        @NotNull Feature.Identity<SoundBase> sulfurCubeSquish();

        @NotNull Feature.Identity<SoundBase> sulfurCubeStickyHit();

        @NotNull Feature.Identity<SoundBase> sulfurCubeStickyPush();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft2610Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> bucketEmptySulfurCube();

        @NotNull Feature.Identity<SoundBase> bucketFillSulfurCube();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusic extends Minecraft1200Platform.SoundsMusic {

        @NotNull Feature.Identity<SoundBase> overworldSulfurCaves();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc extends Minecraft1217Platform.SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> bounce();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft2610Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> geyser();

        @NotNull Feature.Identity<ParticleBase> geyserBase();

        @NotNull Feature.Identity<ParticleBase> geyserPlume();

        @NotNull Feature.Identity<ParticleBase> geyserPoof();

        @NotNull Feature.Identity<ParticleBase> noxiousGas();

        @NotNull Feature.Identity<ParticleBase> noxiousGasCloud();

        @NotNull Feature.Identity<ParticleBase> sulfurBubbles();

        @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft2610Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> chiseledCinnabar();

        @NotNull Feature.Identity<LootBase> chiseledSulfur();

        @NotNull Feature.Identity<LootBase> cinnabar();

        @NotNull Feature.Identity<LootBase> cinnabarBrickSlab();

        @NotNull Feature.Identity<LootBase> cinnabarBrickStairs();

        @NotNull Feature.Identity<LootBase> cinnabarBrickWall();

        @NotNull Feature.Identity<LootBase> cinnabarBricks();

        @NotNull Feature.Identity<LootBase> cinnabarSlab();

        @NotNull Feature.Identity<LootBase> cinnabarStairs();

        @NotNull Feature.Identity<LootBase> cinnabarWall();

        @NotNull Feature.Identity<LootBase> polishedCinnabar();

        @NotNull Feature.Identity<LootBase> polishedCinnabarSlab();

        @NotNull Feature.Identity<LootBase> polishedCinnabarStairs();

        @NotNull Feature.Identity<LootBase> polishedCinnabarWall();

        @NotNull Feature.Identity<LootBase> polishedSulfur();

        @NotNull Feature.Identity<LootBase> polishedSulfurSlab();

        @NotNull Feature.Identity<LootBase> polishedSulfurStairs();

        @NotNull Feature.Identity<LootBase> polishedSulfurWall();

        @NotNull Feature.Identity<LootBase> potentSulfur();

        @NotNull Feature.Identity<LootBase> sulfur();

        @NotNull Feature.Identity<LootBase> sulfurBrickSlab();

        @NotNull Feature.Identity<LootBase> sulfurBrickStairs();

        @NotNull Feature.Identity<LootBase> sulfurBrickWall();

        @NotNull Feature.Identity<LootBase> sulfurBricks();

        @NotNull Feature.Identity<LootBase> sulfurSlab();

        @NotNull Feature.Identity<LootBase> sulfurSpike();

        @NotNull Feature.Identity<LootBase> sulfurStairs();

        @NotNull Feature.Identity<LootBase> sulfurWall();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft12111Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> sulfurCube();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft1214Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> sulfurCaves();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft1215Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> rootedSulfurSpring();

        @NotNull Feature.Identity<DecorationBase> sulfurPool();

        @NotNull Feature.Identity<DecorationBase> sulfurSpike();

        @NotNull Feature.Identity<DecorationBase> sulfurSpikeCluster();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft2610Platform.Commands {

        @NotNull Feature.Identity<CommandBase> unpublish();

    }

    @ApiStatus.NonExtendable
    interface Data extends Minecraft2610Platform.Data {

        @NotNull Feature.Identity<DataBase<?>> sulfurCubeContent();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft1216Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> airDragModifier();

        @NotNull Feature.Identity<DataBase<Double>> belowNameDistance();

        @NotNull Feature.Identity<DataBase<Double>> bounciness();

        @NotNull Feature.Identity<DataBase<Double>> frictionModifier();

        @NotNull Feature.Identity<DataBase<Double>> nameTagDistance();

    }

    @ApiStatus.NonExtendable
    interface PropertiesBlock extends Minecraft1219Platform.PropertiesBlock {

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged();

        @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest();

    }

    @ApiStatus.NonExtendable
    interface Shaders {

        @Nullable Resource<Shader> animateSprite();

        @Nullable Resource<Shader> animateSpriteBlit();

        @Nullable Resource<Shader> animateSpriteInterpolate();

        @Nullable Resource<Shader> blitScreen();

        @Nullable Resource<Shader> block();

        @Nullable Resource<Shader> debugPoint();

        @Nullable Resource<Shader> entity();

        @Nullable Resource<Shader> glint();

        @Nullable Resource<Shader> gui();

        @Nullable Resource<Shader> item();

        @Nullable Resource<Shader> lightmap();

        @Nullable Resource<Shader> panorama();

        @Nullable Resource<Shader> particle();

        @Nullable Resource<Shader> position();

        @Nullable Resource<Shader> positionColor();

        @Nullable Resource<Shader> positionTex();

        @Nullable Resource<Shader> positionTexColor();

        @Nullable Resource<Shader> rendertypeBeaconBeam();

        @Nullable Resource<Shader> rendertypeClouds();

        @Nullable Resource<Shader> rendertypeCrumbling();

        @Nullable Resource<Shader> rendertypeEndPortal();

        @Nullable Resource<Shader> rendertypeEntityShadow();

        @Nullable Resource<Shader> rendertypeLeash();

        @Nullable Resource<Shader> rendertypeLightning();

        @Nullable Resource<Shader> rendertypeLines();

        @Nullable Resource<Shader> rendertypeOutline();

        @Nullable Resource<Shader> rendertypeWaterMask();

        @Nullable Resource<Shader> rendertypeWorldBorder();

        @Nullable Resource<Shader> screenquad();

        @Nullable Resource<Shader> sky();

        @Nullable Resource<Shader> stars();

        @Nullable Resource<Shader> terrain();

        @Nullable Resource<Shader> text();

        @Nullable Resource<Shader> textBackground();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock {

        @Nullable Resource<Image> acaciaDoorBottom();

        @Nullable Resource<Image> acaciaDoorTop();

        @Nullable Resource<Image> acaciaHangingSign();

        @Nullable Resource<Image> acaciaLeaves();

        @Nullable Resource<Image> acaciaLog();

        @Nullable Resource<Image> acaciaLogTop();

        @Nullable Resource<Image> acaciaPlanks();

        @Nullable Resource<Image> acaciaSapling();

        @Nullable Resource<Image> acaciaShelf();

        @Nullable Resource<Image> acaciaSign();

        @Nullable Resource<Image> acaciaTrapdoor();

        @Nullable Resource<Image> activatorRail();

        @Nullable Resource<Image> activatorRailOn();

        @Nullable Resource<Image> allium();

        @Nullable Resource<Image> amethystBlock();

        @Nullable Resource<Image> amethystCluster();

        @Nullable Resource<Image> ancientDebrisSide();

        @Nullable Resource<Image> ancientDebrisTop();

        @Nullable Resource<Image> andesite();

        @Nullable Resource<Image> anvil();

        @Nullable Resource<Image> anvilTop();

        @Nullable Resource<Image> attachedMelonStem();

        @Nullable Resource<Image> attachedPumpkinStem();

        @Nullable Resource<Image> azaleaLeaves();

        @Nullable Resource<Image> azaleaPlant();

        @Nullable Resource<Image> azaleaSide();

        @Nullable Resource<Image> azaleaTop();

        @Nullable Resource<Image> azureBluet();

        @Nullable Resource<Image> bambooBlock();

        @Nullable Resource<Image> bambooBlockTop();

        @Nullable Resource<Image> bambooDoorBottom();

        @Nullable Resource<Image> bambooDoorTop();

        @Nullable Resource<Image> bambooFence();

        @Nullable Resource<Image> bambooFenceGate();

        @Nullable Resource<Image> bambooFenceGateParticle();

        @Nullable Resource<Image> bambooFenceParticle();

        @Nullable Resource<Image> bambooHangingSign();

        @Nullable Resource<Image> bambooLargeLeaves();

        @Nullable Resource<Image> bambooMosaic();

        @Nullable Resource<Image> bambooPlanks();

        @Nullable Resource<Image> bambooShelf();

        @Nullable Resource<Image> bambooSign();

        @Nullable Resource<Image> bambooSingleleaf();

        @Nullable Resource<Image> bambooSmallLeaves();

        @Nullable Resource<Image> bambooStage0();

        @Nullable Resource<Image> bambooStalk();

        @Nullable Resource<Image> bambooTrapdoor();

        @Nullable Resource<Image> barrelBottom();

        @Nullable Resource<Image> barrelSide();

        @Nullable Resource<Image> barrelTop();

        @Nullable Resource<Image> barrelTopOpen();

        @Nullable Resource<Image> basaltSide();

        @Nullable Resource<Image> basaltTop();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedDown();

        @Nullable Resource<Image> bedHeadNorth();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> beeNestBottom();

        @Nullable Resource<Image> beeNestFront();

        @Nullable Resource<Image> beeNestFrontHoney();

        @Nullable Resource<Image> beeNestSide();

        @Nullable Resource<Image> beeNestTop();

        @Nullable Resource<Image> beehiveEnd();

        @Nullable Resource<Image> beehiveFront();

        @Nullable Resource<Image> beehiveFrontHoney();

        @Nullable Resource<Image> beehiveSide();

        @Nullable Resource<Image> beetrootsStage0();

        @Nullable Resource<Image> beetrootsStage1();

        @Nullable Resource<Image> beetrootsStage2();

        @Nullable Resource<Image> beetrootsStage3();

        @Nullable Resource<Image> bellBottom();

        @Nullable Resource<Image> bellSide();

        @Nullable Resource<Image> bellTop();

        @Nullable Resource<Image> bigDripleafSide();

        @Nullable Resource<Image> bigDripleafStem();

        @Nullable Resource<Image> bigDripleafTip();

        @Nullable Resource<Image> bigDripleafTop();

        @Nullable Resource<Image> birchDoorBottom();

        @Nullable Resource<Image> birchDoorTop();

        @Nullable Resource<Image> birchHangingSign();

        @Nullable Resource<Image> birchLeaves();

        @Nullable Resource<Image> birchLog();

        @Nullable Resource<Image> birchLogTop();

        @Nullable Resource<Image> birchPlanks();

        @Nullable Resource<Image> birchSapling();

        @Nullable Resource<Image> birchShelf();

        @Nullable Resource<Image> birchSign();

        @Nullable Resource<Image> birchTrapdoor();

        @Nullable Resource<Image> blackBedFootEast();

        @Nullable Resource<Image> blackBedFootSouth();

        @Nullable Resource<Image> blackBedFootUp();

        @Nullable Resource<Image> blackBedFootWest();

        @Nullable Resource<Image> blackBedHeadEast();

        @Nullable Resource<Image> blackBedHeadUp();

        @Nullable Resource<Image> blackBedHeadWest();

        @Nullable Resource<Image> blackCandle();

        @Nullable Resource<Image> blackCandleLit();

        @Nullable Resource<Image> blackConcrete();

        @Nullable Resource<Image> blackConcretePowder();

        @Nullable Resource<Image> blackGlazedTerracotta();

        @Nullable Resource<Image> blackShulkerBox();

        @Nullable Resource<Image> blackStainedGlass();

        @Nullable Resource<Image> blackStainedGlassPaneTop();

        @Nullable Resource<Image> blackTerracotta();

        @Nullable Resource<Image> blackWool();

        @Nullable Resource<Image> blackstone();

        @Nullable Resource<Image> blackstoneTop();

        @Nullable Resource<Image> blastFurnaceFront();

        @Nullable Resource<Image> blastFurnaceFrontOn();

        @Nullable Resource<Image> blastFurnaceSide();

        @Nullable Resource<Image> blastFurnaceTop();

        @Nullable Resource<Image> blueBedFootEast();

        @Nullable Resource<Image> blueBedFootSouth();

        @Nullable Resource<Image> blueBedFootUp();

        @Nullable Resource<Image> blueBedFootWest();

        @Nullable Resource<Image> blueBedHeadEast();

        @Nullable Resource<Image> blueBedHeadUp();

        @Nullable Resource<Image> blueBedHeadWest();

        @Nullable Resource<Image> blueCandle();

        @Nullable Resource<Image> blueCandleLit();

        @Nullable Resource<Image> blueConcrete();

        @Nullable Resource<Image> blueConcretePowder();

        @Nullable Resource<Image> blueGlazedTerracotta();

        @Nullable Resource<Image> blueIce();

        @Nullable Resource<Image> blueOrchid();

        @Nullable Resource<Image> blueShulkerBox();

        @Nullable Resource<Image> blueStainedGlass();

        @Nullable Resource<Image> blueStainedGlassPaneTop();

        @Nullable Resource<Image> blueTerracotta();

        @Nullable Resource<Image> blueWool();

        @Nullable Resource<Image> boneBlockSide();

        @Nullable Resource<Image> boneBlockTop();

        @Nullable Resource<Image> bookshelf();

        @Nullable Resource<Image> brainCoral();

        @Nullable Resource<Image> brainCoralBlock();

        @Nullable Resource<Image> brainCoralFan();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brewingStandBase();

        @Nullable Resource<Image> bricks();

        @Nullable Resource<Image> brownBedFootEast();

        @Nullable Resource<Image> brownBedFootSouth();

        @Nullable Resource<Image> brownBedFootUp();

        @Nullable Resource<Image> brownBedFootWest();

        @Nullable Resource<Image> brownBedHeadEast();

        @Nullable Resource<Image> brownBedHeadUp();

        @Nullable Resource<Image> brownBedHeadWest();

        @Nullable Resource<Image> brownCandle();

        @Nullable Resource<Image> brownCandleLit();

        @Nullable Resource<Image> brownConcrete();

        @Nullable Resource<Image> brownConcretePowder();

        @Nullable Resource<Image> brownGlazedTerracotta();

        @Nullable Resource<Image> brownMushroom();

        @Nullable Resource<Image> brownMushroomBlock();

        @Nullable Resource<Image> brownShulkerBox();

        @Nullable Resource<Image> brownStainedGlass();

        @Nullable Resource<Image> brownStainedGlassPaneTop();

        @Nullable Resource<Image> brownTerracotta();

        @Nullable Resource<Image> brownWool();

        @Nullable Resource<Image> bubbleCoral();

        @Nullable Resource<Image> bubbleCoralBlock();

        @Nullable Resource<Image> bubbleCoralFan();

        @Nullable Resource<Image> buddingAmethyst();

        @Nullable Resource<Image> bush();

        @Nullable Resource<Image> cactusBottom();

        @Nullable Resource<Image> cactusFlower();

        @Nullable Resource<Image> cactusSide();

        @Nullable Resource<Image> cactusTop();

        @Nullable Resource<Image> cakeBottom();

        @Nullable Resource<Image> cakeInner();

        @Nullable Resource<Image> cakeSide();

        @Nullable Resource<Image> cakeTop();

        @Nullable Resource<Image> calcite();

        @Nullable Resource<Image> calibratedSculkSensorAmethyst();

        @Nullable Resource<Image> calibratedSculkSensorInputSide();

        @Nullable Resource<Image> calibratedSculkSensorTop();

        @Nullable Resource<Image> campfireFire();

        @Nullable Resource<Image> campfireLog();

        @Nullable Resource<Image> campfireLogLit();

        @Nullable Resource<Image> candle();

        @Nullable Resource<Image> candleLit();

        @Nullable Resource<Image> carrotsStage0();

        @Nullable Resource<Image> carrotsStage1();

        @Nullable Resource<Image> carrotsStage2();

        @Nullable Resource<Image> carrotsStage3();

        @Nullable Resource<Image> cartographyTableSide1();

        @Nullable Resource<Image> cartographyTableSide2();

        @Nullable Resource<Image> cartographyTableSide3();

        @Nullable Resource<Image> cartographyTableTop();

        @Nullable Resource<Image> carvedPumpkin();

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> caveVines();

        @Nullable Resource<Image> caveVinesLit();

        @Nullable Resource<Image> caveVinesPlant();

        @Nullable Resource<Image> caveVinesPlantLit();

        @Nullable Resource<Image> chainCommandBlockBack();

        @Nullable Resource<Image> chainCommandBlockConditional();

        @Nullable Resource<Image> chainCommandBlockFront();

        @Nullable Resource<Image> chainCommandBlockSide();

        @Nullable Resource<Image> cherryDoorBottom();

        @Nullable Resource<Image> cherryDoorTop();

        @Nullable Resource<Image> cherryHangingSign();

        @Nullable Resource<Image> cherryLeaves();

        @Nullable Resource<Image> cherryLog();

        @Nullable Resource<Image> cherryLogTop();

        @Nullable Resource<Image> cherryPlanks();

        @Nullable Resource<Image> cherrySapling();

        @Nullable Resource<Image> cherryShelf();

        @Nullable Resource<Image> cherrySign();

        @Nullable Resource<Image> cherryTrapdoor();

        @Nullable Resource<Image> chippedAnvilTop();

        @Nullable Resource<Image> chiseledBookshelfEmpty();

        @Nullable Resource<Image> chiseledBookshelfOccupied();

        @Nullable Resource<Image> chiseledBookshelfSide();

        @Nullable Resource<Image> chiseledBookshelfTop();

        @Nullable Resource<Image> chiseledCinnabar();

        @Nullable Resource<Image> chiseledCopper();

        @Nullable Resource<Image> chiseledDeepslate();

        @Nullable Resource<Image> chiseledNetherBricks();

        @Nullable Resource<Image> chiseledPolishedBlackstone();

        @Nullable Resource<Image> chiseledQuartzBlock();

        @Nullable Resource<Image> chiseledQuartzBlockTop();

        @Nullable Resource<Image> chiseledRedSandstone();

        @Nullable Resource<Image> chiseledResinBricks();

        @Nullable Resource<Image> chiseledSandstone();

        @Nullable Resource<Image> chiseledStoneBricks();

        @Nullable Resource<Image> chiseledSulfur();

        @Nullable Resource<Image> chiseledTuff();

        @Nullable Resource<Image> chiseledTuffBricks();

        @Nullable Resource<Image> chiseledTuffBricksTop();

        @Nullable Resource<Image> chiseledTuffTop();

        @Nullable Resource<Image> chorusFlower();

        @Nullable Resource<Image> chorusFlowerDead();

        @Nullable Resource<Image> chorusPlant();

        @Nullable Resource<Image> cinnabar();

        @Nullable Resource<Image> cinnabarBricks();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> closedEyeblossom();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

        @Nullable Resource<Image> cobbledDeepslate();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobweb();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlockBack();

        @Nullable Resource<Image> commandBlockConditional();

        @Nullable Resource<Image> commandBlockFront();

        @Nullable Resource<Image> commandBlockSide();

        @Nullable Resource<Image> comparator();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> composterBottom();

        @Nullable Resource<Image> composterCompost();

        @Nullable Resource<Image> composterReady();

        @Nullable Resource<Image> composterSide();

        @Nullable Resource<Image> composterTop();

        @Nullable Resource<Image> conduit();

        @Nullable Resource<Image> copperBars();

        @Nullable Resource<Image> copperBlock();

        @Nullable Resource<Image> copperBulb();

        @Nullable Resource<Image> copperBulbLit();

        @Nullable Resource<Image> copperBulbLitPowered();

        @Nullable Resource<Image> copperBulbPowered();

        @Nullable Resource<Image> copperChain();

        @Nullable Resource<Image> copperDoorBottom();

        @Nullable Resource<Image> copperDoorTop();

        @Nullable Resource<Image> copperGrate();

        @Nullable Resource<Image> copperLantern();

        @Nullable Resource<Image> copperOre();

        @Nullable Resource<Image> copperTorch();

        @Nullable Resource<Image> copperTrapdoor();

        @Nullable Resource<Image> cornflower();

        @Nullable Resource<Image> crackedDeepslateBricks();

        @Nullable Resource<Image> crackedDeepslateTiles();

        @Nullable Resource<Image> crackedNetherBricks();

        @Nullable Resource<Image> crackedPolishedBlackstoneBricks();

        @Nullable Resource<Image> crackedStoneBricks();

        @Nullable Resource<Image> crafterBottom();

        @Nullable Resource<Image> crafterEast();

        @Nullable Resource<Image> crafterEastCrafting();

        @Nullable Resource<Image> crafterEastTriggered();

        @Nullable Resource<Image> crafterNorth();

        @Nullable Resource<Image> crafterNorthCrafting();

        @Nullable Resource<Image> crafterSouth();

        @Nullable Resource<Image> crafterSouthTriggered();

        @Nullable Resource<Image> crafterTop();

        @Nullable Resource<Image> crafterTopCrafting();

        @Nullable Resource<Image> crafterTopTriggered();

        @Nullable Resource<Image> crafterWest();

        @Nullable Resource<Image> crafterWestCrafting();

        @Nullable Resource<Image> crafterWestTriggered();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> creakingHeart();

        @Nullable Resource<Image> creakingHeartAwake();

        @Nullable Resource<Image> creakingHeartDormant();

        @Nullable Resource<Image> creakingHeartTop();

        @Nullable Resource<Image> creakingHeartTopAwake();

        @Nullable Resource<Image> creakingHeartTopDormant();

        @Nullable Resource<Image> crimsonDoorBottom();

        @Nullable Resource<Image> crimsonDoorTop();

        @Nullable Resource<Image> crimsonFungus();

        @Nullable Resource<Image> crimsonHangingSign();

        @Nullable Resource<Image> crimsonNylium();

        @Nullable Resource<Image> crimsonNyliumSide();

        @Nullable Resource<Image> crimsonPlanks();

        @Nullable Resource<Image> crimsonRoots();

        @Nullable Resource<Image> crimsonRootsPot();

        @Nullable Resource<Image> crimsonShelf();

        @Nullable Resource<Image> crimsonSign();

        @Nullable Resource<Image> crimsonStem();

        @Nullable Resource<Image> crimsonStemTop();

        @Nullable Resource<Image> crimsonTrapdoor();

        @Nullable Resource<Image> cryingObsidian();

        @Nullable Resource<Image> cutCopper();

        @Nullable Resource<Image> cutRedSandstone();

        @Nullable Resource<Image> cutSandstone();

        @Nullable Resource<Image> cyanBedFootEast();

        @Nullable Resource<Image> cyanBedFootSouth();

        @Nullable Resource<Image> cyanBedFootUp();

        @Nullable Resource<Image> cyanBedFootWest();

        @Nullable Resource<Image> cyanBedHeadEast();

        @Nullable Resource<Image> cyanBedHeadUp();

        @Nullable Resource<Image> cyanBedHeadWest();

        @Nullable Resource<Image> cyanCandle();

        @Nullable Resource<Image> cyanCandleLit();

        @Nullable Resource<Image> cyanConcrete();

        @Nullable Resource<Image> cyanConcretePowder();

        @Nullable Resource<Image> cyanGlazedTerracotta();

        @Nullable Resource<Image> cyanShulkerBox();

        @Nullable Resource<Image> cyanStainedGlass();

        @Nullable Resource<Image> cyanStainedGlassPaneTop();

        @Nullable Resource<Image> cyanTerracotta();

        @Nullable Resource<Image> cyanWool();

        @Nullable Resource<Image> damagedAnvilTop();

        @Nullable Resource<Image> dandelion();

        @Nullable Resource<Image> darkOakDoorBottom();

        @Nullable Resource<Image> darkOakDoorTop();

        @Nullable Resource<Image> darkOakHangingSign();

        @Nullable Resource<Image> darkOakLeaves();

        @Nullable Resource<Image> darkOakLog();

        @Nullable Resource<Image> darkOakLogTop();

        @Nullable Resource<Image> darkOakPlanks();

        @Nullable Resource<Image> darkOakSapling();

        @Nullable Resource<Image> darkOakShelf();

        @Nullable Resource<Image> darkOakSign();

        @Nullable Resource<Image> darkOakTrapdoor();

        @Nullable Resource<Image> darkPrismarine();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadBrainCoral();

        @Nullable Resource<Image> deadBrainCoralBlock();

        @Nullable Resource<Image> deadBrainCoralFan();

        @Nullable Resource<Image> deadBubbleCoral();

        @Nullable Resource<Image> deadBubbleCoralBlock();

        @Nullable Resource<Image> deadBubbleCoralFan();

        @Nullable Resource<Image> deadBush();

        @Nullable Resource<Image> deadFireCoral();

        @Nullable Resource<Image> deadFireCoralBlock();

        @Nullable Resource<Image> deadFireCoralFan();

        @Nullable Resource<Image> deadHornCoral();

        @Nullable Resource<Image> deadHornCoralBlock();

        @Nullable Resource<Image> deadHornCoralFan();

        @Nullable Resource<Image> deadTubeCoral();

        @Nullable Resource<Image> deadTubeCoralBlock();

        @Nullable Resource<Image> deadTubeCoralFan();

        @Nullable Resource<Image> debug();

        @Nullable Resource<Image> debug2();

        @Nullable Resource<Image> deepslate();

        @Nullable Resource<Image> deepslateBricks();

        @Nullable Resource<Image> deepslateCoalOre();

        @Nullable Resource<Image> deepslateCopperOre();

        @Nullable Resource<Image> deepslateDiamondOre();

        @Nullable Resource<Image> deepslateEmeraldOre();

        @Nullable Resource<Image> deepslateGoldOre();

        @Nullable Resource<Image> deepslateIronOre();

        @Nullable Resource<Image> deepslateLapisOre();

        @Nullable Resource<Image> deepslateRedstoneOre();

        @Nullable Resource<Image> deepslateTiles();

        @Nullable Resource<Image> deepslateTop();

        @Nullable Resource<Image> destroyStage0();

        @Nullable Resource<Image> destroyStage1();

        @Nullable Resource<Image> destroyStage2();

        @Nullable Resource<Image> destroyStage3();

        @Nullable Resource<Image> destroyStage4();

        @Nullable Resource<Image> destroyStage5();

        @Nullable Resource<Image> destroyStage6();

        @Nullable Resource<Image> destroyStage7();

        @Nullable Resource<Image> destroyStage8();

        @Nullable Resource<Image> destroyStage9();

        @Nullable Resource<Image> detectorRail();

        @Nullable Resource<Image> detectorRailOn();

        @Nullable Resource<Image> diamondBlock();

        @Nullable Resource<Image> diamondOre();

        @Nullable Resource<Image> diorite();

        @Nullable Resource<Image> dirt();

        @Nullable Resource<Image> dirtPathSide();

        @Nullable Resource<Image> dirtPathTop();

        @Nullable Resource<Image> dispenserFront();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> dragonEgg();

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

        @Nullable Resource<Image> driedKelpBottom();

        @Nullable Resource<Image> driedKelpSide();

        @Nullable Resource<Image> driedKelpTop();

        @Nullable Resource<Image> dripstoneBlock();

        @Nullable Resource<Image> dropperFront();

        @Nullable Resource<Image> dropperFrontVertical();

        @Nullable Resource<Image> emeraldBlock();

        @Nullable Resource<Image> emeraldOre();

        @Nullable Resource<Image> enchantingTableBottom();

        @Nullable Resource<Image> enchantingTableSide();

        @Nullable Resource<Image> enchantingTableTop();

        @Nullable Resource<Image> endPortalFrameEye();

        @Nullable Resource<Image> endPortalFrameSide();

        @Nullable Resource<Image> endPortalFrameTop();

        @Nullable Resource<Image> endRod();

        @Nullable Resource<Image> endStone();

        @Nullable Resource<Image> endStoneBricks();

        @Nullable Resource<Image> exposedChiseledCopper();

        @Nullable Resource<Image> exposedCopper();

        @Nullable Resource<Image> exposedCopperBars();

        @Nullable Resource<Image> exposedCopperBulb();

        @Nullable Resource<Image> exposedCopperBulbLit();

        @Nullable Resource<Image> exposedCopperBulbLitPowered();

        @Nullable Resource<Image> exposedCopperBulbPowered();

        @Nullable Resource<Image> exposedCopperChain();

        @Nullable Resource<Image> exposedCopperDoorBottom();

        @Nullable Resource<Image> exposedCopperDoorTop();

        @Nullable Resource<Image> exposedCopperGrate();

        @Nullable Resource<Image> exposedCopperLantern();

        @Nullable Resource<Image> exposedCopperTrapdoor();

        @Nullable Resource<Image> exposedCutCopper();

        @Nullable Resource<Image> exposedLightningRod();

        @Nullable Resource<Image> farmland();

        @Nullable Resource<Image> farmlandMoist();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fire0();

        @Nullable Resource<Image> fire1();

        @Nullable Resource<Image> fireCoral();

        @Nullable Resource<Image> fireCoralBlock();

        @Nullable Resource<Image> fireCoralFan();

        @Nullable Resource<Image> fireflyBush();

        @Nullable Resource<Image> fireflyBushEmissive();

        @Nullable Resource<Image> fletchingTableFront();

        @Nullable Resource<Image> fletchingTableSide();

        @Nullable Resource<Image> fletchingTableTop();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> floweringAzaleaLeaves();

        @Nullable Resource<Image> floweringAzaleaSide();

        @Nullable Resource<Image> floweringAzaleaTop();

        @Nullable Resource<Image> frogspawn();

        @Nullable Resource<Image> frostedIce0();

        @Nullable Resource<Image> frostedIce1();

        @Nullable Resource<Image> frostedIce2();

        @Nullable Resource<Image> frostedIce3();

        @Nullable Resource<Image> furnaceFront();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> gildedBlackstone();

        @Nullable Resource<Image> glass();

        @Nullable Resource<Image> glassPaneTop();

        @Nullable Resource<Image> glowItemFrame();

        @Nullable Resource<Image> glowLichen();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> goldenDandelion();

        @Nullable Resource<Image> granite();

        @Nullable Resource<Image> grassBlockSide();

        @Nullable Resource<Image> grassBlockSideOverlay();

        @Nullable Resource<Image> grassBlockSnow();

        @Nullable Resource<Image> grassBlockTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> grayBedFootEast();

        @Nullable Resource<Image> grayBedFootSouth();

        @Nullable Resource<Image> grayBedFootUp();

        @Nullable Resource<Image> grayBedFootWest();

        @Nullable Resource<Image> grayBedHeadEast();

        @Nullable Resource<Image> grayBedHeadUp();

        @Nullable Resource<Image> grayBedHeadWest();

        @Nullable Resource<Image> grayCandle();

        @Nullable Resource<Image> grayCandleLit();

        @Nullable Resource<Image> grayConcrete();

        @Nullable Resource<Image> grayConcretePowder();

        @Nullable Resource<Image> grayGlazedTerracotta();

        @Nullable Resource<Image> grayShulkerBox();

        @Nullable Resource<Image> grayStainedGlass();

        @Nullable Resource<Image> grayStainedGlassPaneTop();

        @Nullable Resource<Image> grayTerracotta();

        @Nullable Resource<Image> grayWool();

        @Nullable Resource<Image> greenBedFootEast();

        @Nullable Resource<Image> greenBedFootSouth();

        @Nullable Resource<Image> greenBedFootUp();

        @Nullable Resource<Image> greenBedFootWest();

        @Nullable Resource<Image> greenBedHeadEast();

        @Nullable Resource<Image> greenBedHeadUp();

        @Nullable Resource<Image> greenBedHeadWest();

        @Nullable Resource<Image> greenCandle();

        @Nullable Resource<Image> greenCandleLit();

        @Nullable Resource<Image> greenConcrete();

        @Nullable Resource<Image> greenConcretePowder();

        @Nullable Resource<Image> greenGlazedTerracotta();

        @Nullable Resource<Image> greenShulkerBox();

        @Nullable Resource<Image> greenStainedGlass();

        @Nullable Resource<Image> greenStainedGlassPaneTop();

        @Nullable Resource<Image> greenTerracotta();

        @Nullable Resource<Image> greenWool();

        @Nullable Resource<Image> grindstonePivot();

        @Nullable Resource<Image> grindstoneRound();

        @Nullable Resource<Image> grindstoneSide();

        @Nullable Resource<Image> hangingRoots();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> heavyCore();

        @Nullable Resource<Image> honeyBlockBottom();

        @Nullable Resource<Image> honeyBlockSide();

        @Nullable Resource<Image> honeyBlockTop();

        @Nullable Resource<Image> honeycombBlock();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> hornCoral();

        @Nullable Resource<Image> hornCoralBlock();

        @Nullable Resource<Image> hornCoralFan();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironChain();

        @Nullable Resource<Image> ironDoorBottom();

        @Nullable Resource<Image> ironDoorTop();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> ironTrapdoor();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jackOLantern();

        @Nullable Resource<Image> jigsawBottom();

        @Nullable Resource<Image> jigsawLock();

        @Nullable Resource<Image> jigsawSide();

        @Nullable Resource<Image> jigsawTop();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> jungleDoorBottom();

        @Nullable Resource<Image> jungleDoorTop();

        @Nullable Resource<Image> jungleHangingSign();

        @Nullable Resource<Image> jungleLeaves();

        @Nullable Resource<Image> jungleLog();

        @Nullable Resource<Image> jungleLogTop();

        @Nullable Resource<Image> junglePlanks();

        @Nullable Resource<Image> jungleSapling();

        @Nullable Resource<Image> jungleShelf();

        @Nullable Resource<Image> jungleSign();

        @Nullable Resource<Image> jungleTrapdoor();

        @Nullable Resource<Image> kelp();

        @Nullable Resource<Image> kelpPlant();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lantern();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> largeAmethystBud();

        @Nullable Resource<Image> largeFernBottom();

        @Nullable Resource<Image> largeFernTop();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> leafLitter();

        @Nullable Resource<Image> lecternBase();

        @Nullable Resource<Image> lecternFront();

        @Nullable Resource<Image> lecternSides();

        @Nullable Resource<Image> lecternTop();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> lightBlueBedFootEast();

        @Nullable Resource<Image> lightBlueBedFootSouth();

        @Nullable Resource<Image> lightBlueBedFootUp();

        @Nullable Resource<Image> lightBlueBedFootWest();

        @Nullable Resource<Image> lightBlueBedHeadEast();

        @Nullable Resource<Image> lightBlueBedHeadUp();

        @Nullable Resource<Image> lightBlueBedHeadWest();

        @Nullable Resource<Image> lightBlueCandle();

        @Nullable Resource<Image> lightBlueCandleLit();

        @Nullable Resource<Image> lightBlueConcrete();

        @Nullable Resource<Image> lightBlueConcretePowder();

        @Nullable Resource<Image> lightBlueGlazedTerracotta();

        @Nullable Resource<Image> lightBlueShulkerBox();

        @Nullable Resource<Image> lightBlueStainedGlass();

        @Nullable Resource<Image> lightBlueStainedGlassPaneTop();

        @Nullable Resource<Image> lightBlueTerracotta();

        @Nullable Resource<Image> lightBlueWool();

        @Nullable Resource<Image> lightGrayBedFootEast();

        @Nullable Resource<Image> lightGrayBedFootSouth();

        @Nullable Resource<Image> lightGrayBedFootUp();

        @Nullable Resource<Image> lightGrayBedFootWest();

        @Nullable Resource<Image> lightGrayBedHeadEast();

        @Nullable Resource<Image> lightGrayBedHeadUp();

        @Nullable Resource<Image> lightGrayBedHeadWest();

        @Nullable Resource<Image> lightGrayCandle();

        @Nullable Resource<Image> lightGrayCandleLit();

        @Nullable Resource<Image> lightGrayConcrete();

        @Nullable Resource<Image> lightGrayConcretePowder();

        @Nullable Resource<Image> lightGrayGlazedTerracotta();

        @Nullable Resource<Image> lightGrayShulkerBox();

        @Nullable Resource<Image> lightGrayStainedGlass();

        @Nullable Resource<Image> lightGrayStainedGlassPaneTop();

        @Nullable Resource<Image> lightGrayTerracotta();

        @Nullable Resource<Image> lightGrayWool();

        @Nullable Resource<Image> lightningRod();

        @Nullable Resource<Image> lightningRodOn();

        @Nullable Resource<Image> lilacBottom();

        @Nullable Resource<Image> lilacTop();

        @Nullable Resource<Image> lilyOfTheValley();

        @Nullable Resource<Image> lilyPad();

        @Nullable Resource<Image> limeBedFootEast();

        @Nullable Resource<Image> limeBedFootSouth();

        @Nullable Resource<Image> limeBedFootUp();

        @Nullable Resource<Image> limeBedFootWest();

        @Nullable Resource<Image> limeBedHeadEast();

        @Nullable Resource<Image> limeBedHeadUp();

        @Nullable Resource<Image> limeBedHeadWest();

        @Nullable Resource<Image> limeCandle();

        @Nullable Resource<Image> limeCandleLit();

        @Nullable Resource<Image> limeConcrete();

        @Nullable Resource<Image> limeConcretePowder();

        @Nullable Resource<Image> limeGlazedTerracotta();

        @Nullable Resource<Image> limeShulkerBox();

        @Nullable Resource<Image> limeStainedGlass();

        @Nullable Resource<Image> limeStainedGlassPaneTop();

        @Nullable Resource<Image> limeTerracotta();

        @Nullable Resource<Image> limeWool();

        @Nullable Resource<Image> lodestoneSide();

        @Nullable Resource<Image> lodestoneTop();

        @Nullable Resource<Image> loomBottom();

        @Nullable Resource<Image> loomFront();

        @Nullable Resource<Image> loomSide();

        @Nullable Resource<Image> loomTop();

        @Nullable Resource<Image> magentaBedFootEast();

        @Nullable Resource<Image> magentaBedFootSouth();

        @Nullable Resource<Image> magentaBedFootUp();

        @Nullable Resource<Image> magentaBedFootWest();

        @Nullable Resource<Image> magentaBedHeadEast();

        @Nullable Resource<Image> magentaBedHeadUp();

        @Nullable Resource<Image> magentaBedHeadWest();

        @Nullable Resource<Image> magentaCandle();

        @Nullable Resource<Image> magentaCandleLit();

        @Nullable Resource<Image> magentaConcrete();

        @Nullable Resource<Image> magentaConcretePowder();

        @Nullable Resource<Image> magentaGlazedTerracotta();

        @Nullable Resource<Image> magentaShulkerBox();

        @Nullable Resource<Image> magentaStainedGlass();

        @Nullable Resource<Image> magentaStainedGlassPaneTop();

        @Nullable Resource<Image> magentaTerracotta();

        @Nullable Resource<Image> magentaWool();

        @Nullable Resource<Image> magma();

        @Nullable Resource<Image> mangroveDoorBottom();

        @Nullable Resource<Image> mangroveDoorTop();

        @Nullable Resource<Image> mangroveHangingSign();

        @Nullable Resource<Image> mangroveLeaves();

        @Nullable Resource<Image> mangroveLog();

        @Nullable Resource<Image> mangroveLogTop();

        @Nullable Resource<Image> mangrovePlanks();

        @Nullable Resource<Image> mangrovePropagule();

        @Nullable Resource<Image> mangrovePropaguleHanging();

        @Nullable Resource<Image> mangroveRootsSide();

        @Nullable Resource<Image> mangroveRootsTop();

        @Nullable Resource<Image> mangroveShelf();

        @Nullable Resource<Image> mangroveSign();

        @Nullable Resource<Image> mangroveTrapdoor();

        @Nullable Resource<Image> mediumAmethystBud();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStem();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mossBlock();

        @Nullable Resource<Image> mossyCobblestone();

        @Nullable Resource<Image> mossyStoneBricks();

        @Nullable Resource<Image> mud();

        @Nullable Resource<Image> mudBricks();

        @Nullable Resource<Image> muddyMangroveRootsSide();

        @Nullable Resource<Image> muddyMangroveRootsTop();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomStem();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBricks();

        @Nullable Resource<Image> netherGoldOre();

        @Nullable Resource<Image> netherPortal();

        @Nullable Resource<Image> netherQuartzOre();

        @Nullable Resource<Image> netherSprouts();

        @Nullable Resource<Image> netherWartBlock();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netheriteBlock();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteBlock();

        @Nullable Resource<Image> oakDoorBottom();

        @Nullable Resource<Image> oakDoorTop();

        @Nullable Resource<Image> oakHangingSign();

        @Nullable Resource<Image> oakLeaves();

        @Nullable Resource<Image> oakLog();

        @Nullable Resource<Image> oakLogTop();

        @Nullable Resource<Image> oakPlanks();

        @Nullable Resource<Image> oakSapling();

        @Nullable Resource<Image> oakShelf();

        @Nullable Resource<Image> oakSign();

        @Nullable Resource<Image> oakTrapdoor();

        @Nullable Resource<Image> observerBack();

        @Nullable Resource<Image> observerBackOn();

        @Nullable Resource<Image> observerFront();

        @Nullable Resource<Image> observerSide();

        @Nullable Resource<Image> observerTop();

        @Nullable Resource<Image> obsidian();

        @Nullable Resource<Image> ochreFroglightSide();

        @Nullable Resource<Image> ochreFroglightTop();

        @Nullable Resource<Image> openEyeblossom();

        @Nullable Resource<Image> openEyeblossomEmissive();

        @Nullable Resource<Image> orangeBedFootEast();

        @Nullable Resource<Image> orangeBedFootSouth();

        @Nullable Resource<Image> orangeBedFootUp();

        @Nullable Resource<Image> orangeBedFootWest();

        @Nullable Resource<Image> orangeBedHeadEast();

        @Nullable Resource<Image> orangeBedHeadUp();

        @Nullable Resource<Image> orangeBedHeadWest();

        @Nullable Resource<Image> orangeCandle();

        @Nullable Resource<Image> orangeCandleLit();

        @Nullable Resource<Image> orangeConcrete();

        @Nullable Resource<Image> orangeConcretePowder();

        @Nullable Resource<Image> orangeGlazedTerracotta();

        @Nullable Resource<Image> orangeShulkerBox();

        @Nullable Resource<Image> orangeStainedGlass();

        @Nullable Resource<Image> orangeStainedGlassPaneTop();

        @Nullable Resource<Image> orangeTerracotta();

        @Nullable Resource<Image> orangeTulip();

        @Nullable Resource<Image> orangeWool();

        @Nullable Resource<Image> oxeyeDaisy();

        @Nullable Resource<Image> oxidizedChiseledCopper();

        @Nullable Resource<Image> oxidizedCopper();

        @Nullable Resource<Image> oxidizedCopperBars();

        @Nullable Resource<Image> oxidizedCopperBulb();

        @Nullable Resource<Image> oxidizedCopperBulbLit();

        @Nullable Resource<Image> oxidizedCopperBulbLitPowered();

        @Nullable Resource<Image> oxidizedCopperBulbPowered();

        @Nullable Resource<Image> oxidizedCopperChain();

        @Nullable Resource<Image> oxidizedCopperDoorBottom();

        @Nullable Resource<Image> oxidizedCopperDoorTop();

        @Nullable Resource<Image> oxidizedCopperGrate();

        @Nullable Resource<Image> oxidizedCopperLantern();

        @Nullable Resource<Image> oxidizedCopperTrapdoor();

        @Nullable Resource<Image> oxidizedCutCopper();

        @Nullable Resource<Image> oxidizedLightningRod();

        @Nullable Resource<Image> packedIce();

        @Nullable Resource<Image> packedMud();

        @Nullable Resource<Image> paleHangingMoss();

        @Nullable Resource<Image> paleHangingMossTip();

        @Nullable Resource<Image> paleMossBlock();

        @Nullable Resource<Image> paleMossCarpet();

        @Nullable Resource<Image> paleMossCarpetSideSmall();

        @Nullable Resource<Image> paleMossCarpetSideTall();

        @Nullable Resource<Image> paleOakDoorBottom();

        @Nullable Resource<Image> paleOakDoorTop();

        @Nullable Resource<Image> paleOakHangingSign();

        @Nullable Resource<Image> paleOakLeaves();

        @Nullable Resource<Image> paleOakLog();

        @Nullable Resource<Image> paleOakLogTop();

        @Nullable Resource<Image> paleOakPlanks();

        @Nullable Resource<Image> paleOakSapling();

        @Nullable Resource<Image> paleOakShelf();

        @Nullable Resource<Image> paleOakSign();

        @Nullable Resource<Image> paleOakTrapdoor();

        @Nullable Resource<Image> pearlescentFroglightSide();

        @Nullable Resource<Image> pearlescentFroglightTop();

        @Nullable Resource<Image> peonyBottom();

        @Nullable Resource<Image> peonyTop();

        @Nullable Resource<Image> pinkBedFootEast();

        @Nullable Resource<Image> pinkBedFootSouth();

        @Nullable Resource<Image> pinkBedFootUp();

        @Nullable Resource<Image> pinkBedFootWest();

        @Nullable Resource<Image> pinkBedHeadEast();

        @Nullable Resource<Image> pinkBedHeadUp();

        @Nullable Resource<Image> pinkBedHeadWest();

        @Nullable Resource<Image> pinkCandle();

        @Nullable Resource<Image> pinkCandleLit();

        @Nullable Resource<Image> pinkConcrete();

        @Nullable Resource<Image> pinkConcretePowder();

        @Nullable Resource<Image> pinkGlazedTerracotta();

        @Nullable Resource<Image> pinkPetals();

        @Nullable Resource<Image> pinkPetalsStem();

        @Nullable Resource<Image> pinkShulkerBox();

        @Nullable Resource<Image> pinkStainedGlass();

        @Nullable Resource<Image> pinkStainedGlassPaneTop();

        @Nullable Resource<Image> pinkTerracotta();

        @Nullable Resource<Image> pinkTulip();

        @Nullable Resource<Image> pinkWool();

        @Nullable Resource<Image> pistonBottom();

        @Nullable Resource<Image> pistonInner();

        @Nullable Resource<Image> pistonSide();

        @Nullable Resource<Image> pistonTop();

        @Nullable Resource<Image> pistonTopSticky();

        @Nullable Resource<Image> pitcherCropBottom();

        @Nullable Resource<Image> pitcherCropBottomStage1();

        @Nullable Resource<Image> pitcherCropBottomStage2();

        @Nullable Resource<Image> pitcherCropBottomStage3();

        @Nullable Resource<Image> pitcherCropBottomStage4();

        @Nullable Resource<Image> pitcherCropSide();

        @Nullable Resource<Image> pitcherCropTop();

        @Nullable Resource<Image> pitcherCropTopStage3();

        @Nullable Resource<Image> pitcherCropTopStage4();

        @Nullable Resource<Image> podzolSide();

        @Nullable Resource<Image> podzolTop();

        @Nullable Resource<Image> pointedDripstoneDownBase();

        @Nullable Resource<Image> pointedDripstoneDownFrustum();

        @Nullable Resource<Image> pointedDripstoneDownMiddle();

        @Nullable Resource<Image> pointedDripstoneDownTip();

        @Nullable Resource<Image> pointedDripstoneDownTipMerge();

        @Nullable Resource<Image> pointedDripstoneUpBase();

        @Nullable Resource<Image> pointedDripstoneUpFrustum();

        @Nullable Resource<Image> pointedDripstoneUpMiddle();

        @Nullable Resource<Image> pointedDripstoneUpTip();

        @Nullable Resource<Image> pointedDripstoneUpTipMerge();

        @Nullable Resource<Image> polishedAndesite();

        @Nullable Resource<Image> polishedBasaltSide();

        @Nullable Resource<Image> polishedBasaltTop();

        @Nullable Resource<Image> polishedBlackstone();

        @Nullable Resource<Image> polishedBlackstoneBricks();

        @Nullable Resource<Image> polishedCinnabar();

        @Nullable Resource<Image> polishedDeepslate();

        @Nullable Resource<Image> polishedDiorite();

        @Nullable Resource<Image> polishedGranite();

        @Nullable Resource<Image> polishedSulfur();

        @Nullable Resource<Image> polishedTuff();

        @Nullable Resource<Image> poppy();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> potentSulfur();

        @Nullable Resource<Image> pottedAzaleaBushPlant();

        @Nullable Resource<Image> pottedAzaleaBushSide();

        @Nullable Resource<Image> pottedAzaleaBushTop();

        @Nullable Resource<Image> pottedFloweringAzaleaBushPlant();

        @Nullable Resource<Image> pottedFloweringAzaleaBushSide();

        @Nullable Resource<Image> pottedFloweringAzaleaBushTop();

        @Nullable Resource<Image> powderSnow();

        @Nullable Resource<Image> poweredRail();

        @Nullable Resource<Image> poweredRailOn();

        @Nullable Resource<Image> prismarine();

        @Nullable Resource<Image> prismarineBricks();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStem();

        @Nullable Resource<Image> pumpkinTop();

        @Nullable Resource<Image> purpleBedFootEast();

        @Nullable Resource<Image> purpleBedFootSouth();

        @Nullable Resource<Image> purpleBedFootUp();

        @Nullable Resource<Image> purpleBedFootWest();

        @Nullable Resource<Image> purpleBedHeadEast();

        @Nullable Resource<Image> purpleBedHeadUp();

        @Nullable Resource<Image> purpleBedHeadWest();

        @Nullable Resource<Image> purpleCandle();

        @Nullable Resource<Image> purpleCandleLit();

        @Nullable Resource<Image> purpleConcrete();

        @Nullable Resource<Image> purpleConcretePowder();

        @Nullable Resource<Image> purpleGlazedTerracotta();

        @Nullable Resource<Image> purpleShulkerBox();

        @Nullable Resource<Image> purpleStainedGlass();

        @Nullable Resource<Image> purpleStainedGlassPaneTop();

        @Nullable Resource<Image> purpleTerracotta();

        @Nullable Resource<Image> purpleWool();

        @Nullable Resource<Image> purpurBlock();

        @Nullable Resource<Image> purpurPillarSide();

        @Nullable Resource<Image> purpurPillarTop();

        @Nullable Resource<Image> quartzBlockBottom();

        @Nullable Resource<Image> quartzBlockSide();

        @Nullable Resource<Image> quartzBlockTop();

        @Nullable Resource<Image> quartzBricks();

        @Nullable Resource<Image> quartzPillarSide();

        @Nullable Resource<Image> quartzPillarTop();

        @Nullable Resource<Image> rail();

        @Nullable Resource<Image> railCorner();

        @Nullable Resource<Image> rawCopperBlock();

        @Nullable Resource<Image> rawGoldBlock();

        @Nullable Resource<Image> rawIronBlock();

        @Nullable Resource<Image> redBedFootEast();

        @Nullable Resource<Image> redBedFootSouth();

        @Nullable Resource<Image> redBedFootUp();

        @Nullable Resource<Image> redBedFootWest();

        @Nullable Resource<Image> redBedHeadEast();

        @Nullable Resource<Image> redBedHeadUp();

        @Nullable Resource<Image> redBedHeadWest();

        @Nullable Resource<Image> redCandle();

        @Nullable Resource<Image> redCandleLit();

        @Nullable Resource<Image> redConcrete();

        @Nullable Resource<Image> redConcretePowder();

        @Nullable Resource<Image> redGlazedTerracotta();

        @Nullable Resource<Image> redMushroom();

        @Nullable Resource<Image> redMushroomBlock();

        @Nullable Resource<Image> redNetherBricks();

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> redSandstone();

        @Nullable Resource<Image> redSandstoneBottom();

        @Nullable Resource<Image> redSandstoneTop();

        @Nullable Resource<Image> redShulkerBox();

        @Nullable Resource<Image> redStainedGlass();

        @Nullable Resource<Image> redStainedGlassPaneTop();

        @Nullable Resource<Image> redTerracotta();

        @Nullable Resource<Image> redTulip();

        @Nullable Resource<Image> redWool();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustDot();

        @Nullable Resource<Image> redstoneDustLine0();

        @Nullable Resource<Image> redstoneDustLine1();

        @Nullable Resource<Image> redstoneDustOverlay();

        @Nullable Resource<Image> redstoneLamp();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorch();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> reinforcedDeepslateBottom();

        @Nullable Resource<Image> reinforcedDeepslateSide();

        @Nullable Resource<Image> reinforcedDeepslateTop();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> repeatingCommandBlockBack();

        @Nullable Resource<Image> repeatingCommandBlockConditional();

        @Nullable Resource<Image> repeatingCommandBlockFront();

        @Nullable Resource<Image> repeatingCommandBlockSide();

        @Nullable Resource<Image> resinBlock();

        @Nullable Resource<Image> resinBricks();

        @Nullable Resource<Image> resinClump();

        @Nullable Resource<Image> respawnAnchorBottom();

        @Nullable Resource<Image> respawnAnchorSide0();

        @Nullable Resource<Image> respawnAnchorSide1();

        @Nullable Resource<Image> respawnAnchorSide2();

        @Nullable Resource<Image> respawnAnchorSide3();

        @Nullable Resource<Image> respawnAnchorSide4();

        @Nullable Resource<Image> respawnAnchorTop();

        @Nullable Resource<Image> respawnAnchorTopOff();

        @Nullable Resource<Image> rootedDirt();

        @Nullable Resource<Image> roseBushBottom();

        @Nullable Resource<Image> roseBushTop();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstone();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> scaffoldingBottom();

        @Nullable Resource<Image> scaffoldingSide();

        @Nullable Resource<Image> scaffoldingTop();

        @Nullable Resource<Image> sculk();

        @Nullable Resource<Image> sculkCatalystBottom();

        @Nullable Resource<Image> sculkCatalystSide();

        @Nullable Resource<Image> sculkCatalystSideBloom();

        @Nullable Resource<Image> sculkCatalystTop();

        @Nullable Resource<Image> sculkCatalystTopBloom();

        @Nullable Resource<Image> sculkSensorBottom();

        @Nullable Resource<Image> sculkSensorSide();

        @Nullable Resource<Image> sculkSensorTendrilActive();

        @Nullable Resource<Image> sculkSensorTendrilInactive();

        @Nullable Resource<Image> sculkSensorTop();

        @Nullable Resource<Image> sculkShriekerBottom();

        @Nullable Resource<Image> sculkShriekerCanSummonInnerTop();

        @Nullable Resource<Image> sculkShriekerInnerTop();

        @Nullable Resource<Image> sculkShriekerSide();

        @Nullable Resource<Image> sculkShriekerTop();

        @Nullable Resource<Image> sculkVein();

        @Nullable Resource<Image> seaLantern();

        @Nullable Resource<Image> seaPickle();

        @Nullable Resource<Image> seagrass();

        @Nullable Resource<Image> shortDryGrass();

        @Nullable Resource<Image> shortGrass();

        @Nullable Resource<Image> shroomlight();

        @Nullable Resource<Image> shulkerBox();

        @Nullable Resource<Image> slimeBlock();

        @Nullable Resource<Image> smallAmethystBud();

        @Nullable Resource<Image> smallDripleafSide();

        @Nullable Resource<Image> smallDripleafStemBottom();

        @Nullable Resource<Image> smallDripleafStemTop();

        @Nullable Resource<Image> smallDripleafTop();

        @Nullable Resource<Image> smithingTableBottom();

        @Nullable Resource<Image> smithingTableFront();

        @Nullable Resource<Image> smithingTableSide();

        @Nullable Resource<Image> smithingTableTop();

        @Nullable Resource<Image> smokerBottom();

        @Nullable Resource<Image> smokerFront();

        @Nullable Resource<Image> smokerFrontOn();

        @Nullable Resource<Image> smokerSide();

        @Nullable Resource<Image> smokerTop();

        @Nullable Resource<Image> smoothBasalt();

        @Nullable Resource<Image> smoothStone();

        @Nullable Resource<Image> smoothStoneSlabSide();

        @Nullable Resource<Image> snifferEggNotCrackedBottom();

        @Nullable Resource<Image> snifferEggNotCrackedEast();

        @Nullable Resource<Image> snifferEggNotCrackedNorth();

        @Nullable Resource<Image> snifferEggNotCrackedSouth();

        @Nullable Resource<Image> snifferEggNotCrackedTop();

        @Nullable Resource<Image> snifferEggNotCrackedWest();

        @Nullable Resource<Image> snifferEggSlightlyCrackedBottom();

        @Nullable Resource<Image> snifferEggSlightlyCrackedEast();

        @Nullable Resource<Image> snifferEggSlightlyCrackedNorth();

        @Nullable Resource<Image> snifferEggSlightlyCrackedSouth();

        @Nullable Resource<Image> snifferEggSlightlyCrackedTop();

        @Nullable Resource<Image> snifferEggSlightlyCrackedWest();

        @Nullable Resource<Image> snifferEggVeryCrackedBottom();

        @Nullable Resource<Image> snifferEggVeryCrackedEast();

        @Nullable Resource<Image> snifferEggVeryCrackedNorth();

        @Nullable Resource<Image> snifferEggVeryCrackedSouth();

        @Nullable Resource<Image> snifferEggVeryCrackedTop();

        @Nullable Resource<Image> snifferEggVeryCrackedWest();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulCampfireFire();

        @Nullable Resource<Image> soulCampfireLogLit();

        @Nullable Resource<Image> soulFire0();

        @Nullable Resource<Image> soulFire1();

        @Nullable Resource<Image> soulLantern();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> soulSoil();

        @Nullable Resource<Image> soulTorch();

        @Nullable Resource<Image> spawner();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> sporeBlossom();

        @Nullable Resource<Image> sporeBlossomBase();

        @Nullable Resource<Image> spruceDoorBottom();

        @Nullable Resource<Image> spruceDoorTop();

        @Nullable Resource<Image> spruceHangingSign();

        @Nullable Resource<Image> spruceLeaves();

        @Nullable Resource<Image> spruceLog();

        @Nullable Resource<Image> spruceLogTop();

        @Nullable Resource<Image> sprucePlanks();

        @Nullable Resource<Image> spruceSapling();

        @Nullable Resource<Image> spruceShelf();

        @Nullable Resource<Image> spruceSign();

        @Nullable Resource<Image> spruceTrapdoor();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneBricks();

        @Nullable Resource<Image> stonecutterBottom();

        @Nullable Resource<Image> stonecutterSaw();

        @Nullable Resource<Image> stonecutterSide();

        @Nullable Resource<Image> stonecutterTop();

        @Nullable Resource<Image> strippedAcaciaLog();

        @Nullable Resource<Image> strippedAcaciaLogTop();

        @Nullable Resource<Image> strippedBambooBlock();

        @Nullable Resource<Image> strippedBambooBlockTop();

        @Nullable Resource<Image> strippedBirchLog();

        @Nullable Resource<Image> strippedBirchLogTop();

        @Nullable Resource<Image> strippedCherryLog();

        @Nullable Resource<Image> strippedCherryLogTop();

        @Nullable Resource<Image> strippedCrimsonStem();

        @Nullable Resource<Image> strippedCrimsonStemTop();

        @Nullable Resource<Image> strippedDarkOakLog();

        @Nullable Resource<Image> strippedDarkOakLogTop();

        @Nullable Resource<Image> strippedJungleLog();

        @Nullable Resource<Image> strippedJungleLogTop();

        @Nullable Resource<Image> strippedMangroveLog();

        @Nullable Resource<Image> strippedMangroveLogTop();

        @Nullable Resource<Image> strippedOakLog();

        @Nullable Resource<Image> strippedOakLogTop();

        @Nullable Resource<Image> strippedPaleOakLog();

        @Nullable Resource<Image> strippedPaleOakLogTop();

        @Nullable Resource<Image> strippedSpruceLog();

        @Nullable Resource<Image> strippedSpruceLogTop();

        @Nullable Resource<Image> strippedWarpedStem();

        @Nullable Resource<Image> strippedWarpedStemTop();

        @Nullable Resource<Image> structureBlock();

        @Nullable Resource<Image> structureBlockCorner();

        @Nullable Resource<Image> structureBlockData();

        @Nullable Resource<Image> structureBlockLoad();

        @Nullable Resource<Image> structureBlockSave();

        @Nullable Resource<Image> sugarCane();

        @Nullable Resource<Image> sulfur();

        @Nullable Resource<Image> sulfurBricks();

        @Nullable Resource<Image> sulfurSpikeDownBase();

        @Nullable Resource<Image> sulfurSpikeDownFrustum();

        @Nullable Resource<Image> sulfurSpikeDownMiddle();

        @Nullable Resource<Image> sulfurSpikeDownTip();

        @Nullable Resource<Image> sulfurSpikeDownTipMerge();

        @Nullable Resource<Image> sulfurSpikeUpBase();

        @Nullable Resource<Image> sulfurSpikeUpFrustum();

        @Nullable Resource<Image> sulfurSpikeUpMiddle();

        @Nullable Resource<Image> sulfurSpikeUpTip();

        @Nullable Resource<Image> sulfurSpikeUpTipMerge();

        @Nullable Resource<Image> sunflowerBack();

        @Nullable Resource<Image> sunflowerBottom();

        @Nullable Resource<Image> sunflowerFront();

        @Nullable Resource<Image> sunflowerTop();

        @Nullable Resource<Image> suspiciousGravel0();

        @Nullable Resource<Image> suspiciousGravel1();

        @Nullable Resource<Image> suspiciousGravel2();

        @Nullable Resource<Image> suspiciousGravel3();

        @Nullable Resource<Image> suspiciousSand0();

        @Nullable Resource<Image> suspiciousSand1();

        @Nullable Resource<Image> suspiciousSand2();

        @Nullable Resource<Image> suspiciousSand3();

        @Nullable Resource<Image> sweetBerryBushStage0();

        @Nullable Resource<Image> sweetBerryBushStage1();

        @Nullable Resource<Image> sweetBerryBushStage2();

        @Nullable Resource<Image> sweetBerryBushStage3();

        @Nullable Resource<Image> tallDryGrass();

        @Nullable Resource<Image> tallGrassBottom();

        @Nullable Resource<Image> tallGrassTop();

        @Nullable Resource<Image> tallSeagrassBottom();

        @Nullable Resource<Image> tallSeagrassTop();

        @Nullable Resource<Image> targetSide();

        @Nullable Resource<Image> targetTop();

        @Nullable Resource<Image> terracotta();

        @Nullable Resource<Image> testBlockAccept();

        @Nullable Resource<Image> testBlockFail();

        @Nullable Resource<Image> testBlockLog();

        @Nullable Resource<Image> testBlockStart();

        @Nullable Resource<Image> testInstanceBlock();

        @Nullable Resource<Image> tintedGlass();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torch();

        @Nullable Resource<Image> torchflower();

        @Nullable Resource<Image> torchflowerCropStage0();

        @Nullable Resource<Image> torchflowerCropStage1();

        @Nullable Resource<Image> trialSpawnerBottom();

        @Nullable Resource<Image> trialSpawnerSideActive();

        @Nullable Resource<Image> trialSpawnerSideActiveOminous();

        @Nullable Resource<Image> trialSpawnerSideInactive();

        @Nullable Resource<Image> trialSpawnerSideInactiveOminous();

        @Nullable Resource<Image> trialSpawnerTopActive();

        @Nullable Resource<Image> trialSpawnerTopActiveOminous();

        @Nullable Resource<Image> trialSpawnerTopEjectingReward();

        @Nullable Resource<Image> trialSpawnerTopEjectingRewardOminous();

        @Nullable Resource<Image> trialSpawnerTopInactive();

        @Nullable Resource<Image> trialSpawnerTopInactiveOminous();

        @Nullable Resource<Image> tripwire();

        @Nullable Resource<Image> tripwireHook();

        @Nullable Resource<Image> tubeCoral();

        @Nullable Resource<Image> tubeCoralBlock();

        @Nullable Resource<Image> tubeCoralFan();

        @Nullable Resource<Image> tuff();

        @Nullable Resource<Image> tuffBricks();

        @Nullable Resource<Image> turtleEgg();

        @Nullable Resource<Image> turtleEggSlightlyCracked();

        @Nullable Resource<Image> turtleEggVeryCracked();

        @Nullable Resource<Image> twistingVines();

        @Nullable Resource<Image> twistingVinesPlant();

        @Nullable Resource<Image> vaultBottom();

        @Nullable Resource<Image> vaultBottomOminous();

        @Nullable Resource<Image> vaultFrontEjecting();

        @Nullable Resource<Image> vaultFrontEjectingOminous();

        @Nullable Resource<Image> vaultFrontOff();

        @Nullable Resource<Image> vaultFrontOffOminous();

        @Nullable Resource<Image> vaultFrontOn();

        @Nullable Resource<Image> vaultFrontOnOminous();

        @Nullable Resource<Image> vaultSideOff();

        @Nullable Resource<Image> vaultSideOffOminous();

        @Nullable Resource<Image> vaultSideOn();

        @Nullable Resource<Image> vaultSideOnOminous();

        @Nullable Resource<Image> vaultTop();

        @Nullable Resource<Image> vaultTopEjecting();

        @Nullable Resource<Image> vaultTopEjectingOminous();

        @Nullable Resource<Image> vaultTopOminous();

        @Nullable Resource<Image> verdantFroglightSide();

        @Nullable Resource<Image> verdantFroglightTop();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> warpedDoorBottom();

        @Nullable Resource<Image> warpedDoorTop();

        @Nullable Resource<Image> warpedFungus();

        @Nullable Resource<Image> warpedHangingSign();

        @Nullable Resource<Image> warpedNylium();

        @Nullable Resource<Image> warpedNyliumSide();

        @Nullable Resource<Image> warpedPlanks();

        @Nullable Resource<Image> warpedRoots();

        @Nullable Resource<Image> warpedRootsPot();

        @Nullable Resource<Image> warpedShelf();

        @Nullable Resource<Image> warpedSign();

        @Nullable Resource<Image> warpedStem();

        @Nullable Resource<Image> warpedStemTop();

        @Nullable Resource<Image> warpedTrapdoor();

        @Nullable Resource<Image> warpedWartBlock();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterOverlay();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> weatheredChiseledCopper();

        @Nullable Resource<Image> weatheredCopper();

        @Nullable Resource<Image> weatheredCopperBars();

        @Nullable Resource<Image> weatheredCopperBulb();

        @Nullable Resource<Image> weatheredCopperBulbLit();

        @Nullable Resource<Image> weatheredCopperBulbLitPowered();

        @Nullable Resource<Image> weatheredCopperBulbPowered();

        @Nullable Resource<Image> weatheredCopperChain();

        @Nullable Resource<Image> weatheredCopperDoorBottom();

        @Nullable Resource<Image> weatheredCopperDoorTop();

        @Nullable Resource<Image> weatheredCopperGrate();

        @Nullable Resource<Image> weatheredCopperLantern();

        @Nullable Resource<Image> weatheredCopperTrapdoor();

        @Nullable Resource<Image> weatheredCutCopper();

        @Nullable Resource<Image> weatheredLightningRod();

        @Nullable Resource<Image> weepingVines();

        @Nullable Resource<Image> weepingVinesPlant();

        @Nullable Resource<Image> wetSponge();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> whiteBedFootEast();

        @Nullable Resource<Image> whiteBedFootSouth();

        @Nullable Resource<Image> whiteBedFootUp();

        @Nullable Resource<Image> whiteBedFootWest();

        @Nullable Resource<Image> whiteBedHeadEast();

        @Nullable Resource<Image> whiteBedHeadUp();

        @Nullable Resource<Image> whiteBedHeadWest();

        @Nullable Resource<Image> whiteCandle();

        @Nullable Resource<Image> whiteCandleLit();

        @Nullable Resource<Image> whiteConcrete();

        @Nullable Resource<Image> whiteConcretePowder();

        @Nullable Resource<Image> whiteGlazedTerracotta();

        @Nullable Resource<Image> whiteShulkerBox();

        @Nullable Resource<Image> whiteStainedGlass();

        @Nullable Resource<Image> whiteStainedGlassPaneTop();

        @Nullable Resource<Image> whiteTerracotta();

        @Nullable Resource<Image> whiteTulip();

        @Nullable Resource<Image> whiteWool();

        @Nullable Resource<Image> wildflowers();

        @Nullable Resource<Image> wildflowersStem();

        @Nullable Resource<Image> witherRose();

        @Nullable Resource<Image> yellowBedFootEast();

        @Nullable Resource<Image> yellowBedFootSouth();

        @Nullable Resource<Image> yellowBedFootUp();

        @Nullable Resource<Image> yellowBedFootWest();

        @Nullable Resource<Image> yellowBedHeadEast();

        @Nullable Resource<Image> yellowBedHeadUp();

        @Nullable Resource<Image> yellowBedHeadWest();

        @Nullable Resource<Image> yellowCandle();

        @Nullable Resource<Image> yellowCandleLit();

        @Nullable Resource<Image> yellowConcrete();

        @Nullable Resource<Image> yellowConcretePowder();

        @Nullable Resource<Image> yellowGlazedTerracotta();

        @Nullable Resource<Image> yellowShulkerBox();

        @Nullable Resource<Image> yellowStainedGlass();

        @Nullable Resource<Image> yellowStainedGlassPaneTop();

        @Nullable Resource<Image> yellowTerracotta();

        @Nullable Resource<Image> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> allayAllay();

        @Nullable Resource<Image> armadilloArmadillo();

        @Nullable Resource<Image> armadilloArmadilloBaby();

        @Nullable Resource<Image> armorstandArmorstand();

        @Nullable Resource<Image> axolotlAxolotlBlue();

        @Nullable Resource<Image> axolotlAxolotlBlueBaby();

        @Nullable Resource<Image> axolotlAxolotlCyan();

        @Nullable Resource<Image> axolotlAxolotlCyanBaby();

        @Nullable Resource<Image> axolotlAxolotlGold();

        @Nullable Resource<Image> axolotlAxolotlGoldBaby();

        @Nullable Resource<Image> axolotlAxolotlLucy();

        @Nullable Resource<Image> axolotlAxolotlLucyBaby();

        @Nullable Resource<Image> axolotlAxolotlWild();

        @Nullable Resource<Image> axolotlAxolotlWildBaby();

        @Nullable Resource<Image> bannerBannerBase();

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

        @Nullable Resource<Image> bannerFlow();

        @Nullable Resource<Image> bannerFlower();

        @Nullable Resource<Image> bannerGlobe();

        @Nullable Resource<Image> bannerGradient();

        @Nullable Resource<Image> bannerGradientUp();

        @Nullable Resource<Image> bannerGuster();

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

        @Nullable Resource<Image> batBat();

        @Nullable Resource<Image> beaconBeaconBeam();

        @Nullable Resource<Image> bearPolarbear();

        @Nullable Resource<Image> bearPolarbearBaby();

        @Nullable Resource<Image> beeBee();

        @Nullable Resource<Image> beeBeeAngry();

        @Nullable Resource<Image> beeBeeAngryBaby();

        @Nullable Resource<Image> beeBeeAngryNectar();

        @Nullable Resource<Image> beeBeeAngryNectarBaby();

        @Nullable Resource<Image> beeBeeBaby();

        @Nullable Resource<Image> beeBeeNectar();

        @Nullable Resource<Image> beeBeeNectarBaby();

        @Nullable Resource<Image> beeBeeStinger();

        @Nullable Resource<Image> bellBellBody();

        @Nullable Resource<Image> blazeBlaze();

        @Nullable Resource<Image> boatAcacia();

        @Nullable Resource<Image> boatBamboo();

        @Nullable Resource<Image> boatBirch();

        @Nullable Resource<Image> boatCherry();

        @Nullable Resource<Image> boatDarkOak();

        @Nullable Resource<Image> boatJungle();

        @Nullable Resource<Image> boatMangrove();

        @Nullable Resource<Image> boatOak();

        @Nullable Resource<Image> boatPaleOak();

        @Nullable Resource<Image> boatSpruce();

        @Nullable Resource<Image> breezeBreeze();

        @Nullable Resource<Image> breezeBreezeEyes();

        @Nullable Resource<Image> breezeBreezeWind();

        @Nullable Resource<Image> camelCamel();

        @Nullable Resource<Image> camelCamelBaby();

        @Nullable Resource<Image> camelCamelHusk();

        @Nullable Resource<Image> catCatAllBlack();

        @Nullable Resource<Image> catCatAllBlackBaby();

        @Nullable Resource<Image> catCatBlack();

        @Nullable Resource<Image> catCatBlackBaby();

        @Nullable Resource<Image> catCatBritishShorthair();

        @Nullable Resource<Image> catCatBritishShorthairBaby();

        @Nullable Resource<Image> catCatCalico();

        @Nullable Resource<Image> catCatCalicoBaby();

        @Nullable Resource<Image> catCatCollar();

        @Nullable Resource<Image> catCatCollarBaby();

        @Nullable Resource<Image> catCatJellie();

        @Nullable Resource<Image> catCatJellieBaby();

        @Nullable Resource<Image> catCatPersian();

        @Nullable Resource<Image> catCatPersianBaby();

        @Nullable Resource<Image> catCatRagdoll();

        @Nullable Resource<Image> catCatRagdollBaby();

        @Nullable Resource<Image> catCatRed();

        @Nullable Resource<Image> catCatRedBaby();

        @Nullable Resource<Image> catCatSiamese();

        @Nullable Resource<Image> catCatSiameseBaby();

        @Nullable Resource<Image> catCatTabby();

        @Nullable Resource<Image> catCatTabbyBaby();

        @Nullable Resource<Image> catCatWhite();

        @Nullable Resource<Image> catCatWhiteBaby();

        @Nullable Resource<Image> catOcelot();

        @Nullable Resource<Image> catOcelotBaby();

        @Nullable Resource<Image> chestChristmas();

        @Nullable Resource<Image> chestChristmasLeft();

        @Nullable Resource<Image> chestChristmasRight();

        @Nullable Resource<Image> chestCopper();

        @Nullable Resource<Image> chestCopperExposed();

        @Nullable Resource<Image> chestCopperExposedLeft();

        @Nullable Resource<Image> chestCopperExposedRight();

        @Nullable Resource<Image> chestCopperLeft();

        @Nullable Resource<Image> chestCopperOxidized();

        @Nullable Resource<Image> chestCopperOxidizedLeft();

        @Nullable Resource<Image> chestCopperOxidizedRight();

        @Nullable Resource<Image> chestCopperRight();

        @Nullable Resource<Image> chestCopperWeathered();

        @Nullable Resource<Image> chestCopperWeatheredLeft();

        @Nullable Resource<Image> chestCopperWeatheredRight();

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

        @Nullable Resource<Image> chestBoatCherry();

        @Nullable Resource<Image> chestBoatDarkOak();

        @Nullable Resource<Image> chestBoatJungle();

        @Nullable Resource<Image> chestBoatMangrove();

        @Nullable Resource<Image> chestBoatOak();

        @Nullable Resource<Image> chestBoatPaleOak();

        @Nullable Resource<Image> chestBoatSpruce();

        @Nullable Resource<Image> chickenChickenCold();

        @Nullable Resource<Image> chickenChickenColdBaby();

        @Nullable Resource<Image> chickenChickenTemperate();

        @Nullable Resource<Image> chickenChickenTemperateBaby();

        @Nullable Resource<Image> chickenChickenWarm();

        @Nullable Resource<Image> chickenChickenWarmBaby();

        @Nullable Resource<Image> conduitBase();

        @Nullable Resource<Image> conduitBreakParticle();

        @Nullable Resource<Image> conduitCage();

        @Nullable Resource<Image> conduitClosedEye();

        @Nullable Resource<Image> conduitOpenEye();

        @Nullable Resource<Image> conduitWind();

        @Nullable Resource<Image> conduitWindVertical();

        @Nullable Resource<Image> copperGolemCopperGolem();

        @Nullable Resource<Image> copperGolemCopperGolemExposed();

        @Nullable Resource<Image> copperGolemCopperGolemEyes();

        @Nullable Resource<Image> copperGolemCopperGolemEyesExposed();

        @Nullable Resource<Image> copperGolemCopperGolemEyesOxidized();

        @Nullable Resource<Image> copperGolemCopperGolemEyesWeathered();

        @Nullable Resource<Image> copperGolemCopperGolemOxidized();

        @Nullable Resource<Image> copperGolemCopperGolemWeathered();

        @Nullable Resource<Image> cowCowCold();

        @Nullable Resource<Image> cowCowColdBaby();

        @Nullable Resource<Image> cowCowTemperate();

        @Nullable Resource<Image> cowCowTemperateBaby();

        @Nullable Resource<Image> cowCowWarm();

        @Nullable Resource<Image> cowCowWarmBaby();

        @Nullable Resource<Image> cowMooshroomBrown();

        @Nullable Resource<Image> cowMooshroomBrownBaby();

        @Nullable Resource<Image> cowMooshroomRed();

        @Nullable Resource<Image> cowMooshroomRedBaby();

        @Nullable Resource<Image> creakingCreaking();

        @Nullable Resource<Image> creakingCreakingEyes();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> decoratedPotAnglerPotteryPattern();

        @Nullable Resource<Image> decoratedPotArcherPotteryPattern();

        @Nullable Resource<Image> decoratedPotArmsUpPotteryPattern();

        @Nullable Resource<Image> decoratedPotBladePotteryPattern();

        @Nullable Resource<Image> decoratedPotBrewerPotteryPattern();

        @Nullable Resource<Image> decoratedPotBurnPotteryPattern();

        @Nullable Resource<Image> decoratedPotDangerPotteryPattern();

        @Nullable Resource<Image> decoratedPotDecoratedPotBase();

        @Nullable Resource<Image> decoratedPotDecoratedPotSide();

        @Nullable Resource<Image> decoratedPotExplorerPotteryPattern();

        @Nullable Resource<Image> decoratedPotFlowPotteryPattern();

        @Nullable Resource<Image> decoratedPotFriendPotteryPattern();

        @Nullable Resource<Image> decoratedPotGusterPotteryPattern();

        @Nullable Resource<Image> decoratedPotHeartPotteryPattern();

        @Nullable Resource<Image> decoratedPotHeartbreakPotteryPattern();

        @Nullable Resource<Image> decoratedPotHowlPotteryPattern();

        @Nullable Resource<Image> decoratedPotMinerPotteryPattern();

        @Nullable Resource<Image> decoratedPotMournerPotteryPattern();

        @Nullable Resource<Image> decoratedPotPlentyPotteryPattern();

        @Nullable Resource<Image> decoratedPotPrizePotteryPattern();

        @Nullable Resource<Image> decoratedPotScrapePotteryPattern();

        @Nullable Resource<Image> decoratedPotSheafPotteryPattern();

        @Nullable Resource<Image> decoratedPotShelterPotteryPattern();

        @Nullable Resource<Image> decoratedPotSkullPotteryPattern();

        @Nullable Resource<Image> decoratedPotSnortPotteryPattern();

        @Nullable Resource<Image> dolphinDolphin();

        @Nullable Resource<Image> dolphinDolphinBaby();

        @Nullable Resource<Image> enchantmentEnchantingTableBook();

        @Nullable Resource<Image> endCrystalEndCrystal();

        @Nullable Resource<Image> endCrystalEndCrystalBeam();

        @Nullable Resource<Image> endPortalEndGatewayBeam();

        @Nullable Resource<Image> endPortalEndPortal();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> enderdragonDragonFireball();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> endermiteEndermite();

        @Nullable Resource<Image> equipmentCamelHuskSaddleSaddle();

        @Nullable Resource<Image> equipmentCamelSaddleSaddle();

        @Nullable Resource<Image> equipmentDonkeySaddleSaddle();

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

        @Nullable Resource<Image> equipmentHorseBodyCopper();

        @Nullable Resource<Image> equipmentHorseBodyDiamond();

        @Nullable Resource<Image> equipmentHorseBodyGold();

        @Nullable Resource<Image> equipmentHorseBodyIron();

        @Nullable Resource<Image> equipmentHorseBodyLeather();

        @Nullable Resource<Image> equipmentHorseBodyLeatherOverlay();

        @Nullable Resource<Image> equipmentHorseBodyNetherite();

        @Nullable Resource<Image> equipmentHorseSaddleSaddle();

        @Nullable Resource<Image> equipmentHumanoidChainmail();

        @Nullable Resource<Image> equipmentHumanoidCopper();

        @Nullable Resource<Image> equipmentHumanoidDiamond();

        @Nullable Resource<Image> equipmentHumanoidGold();

        @Nullable Resource<Image> equipmentHumanoidIron();

        @Nullable Resource<Image> equipmentHumanoidLeather();

        @Nullable Resource<Image> equipmentHumanoidLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidNetherite();

        @Nullable Resource<Image> equipmentHumanoidTurtleScute();

        @Nullable Resource<Image> equipmentHumanoidBabyChainmail();

        @Nullable Resource<Image> equipmentHumanoidBabyCopper();

        @Nullable Resource<Image> equipmentHumanoidBabyDiamond();

        @Nullable Resource<Image> equipmentHumanoidBabyGold();

        @Nullable Resource<Image> equipmentHumanoidBabyIron();

        @Nullable Resource<Image> equipmentHumanoidBabyLeather();

        @Nullable Resource<Image> equipmentHumanoidBabyLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidBabyNetherite();

        @Nullable Resource<Image> equipmentHumanoidBabyTurtleScute();

        @Nullable Resource<Image> equipmentHumanoidLeggingsChainmail();

        @Nullable Resource<Image> equipmentHumanoidLeggingsCopper();

        @Nullable Resource<Image> equipmentHumanoidLeggingsDiamond();

        @Nullable Resource<Image> equipmentHumanoidLeggingsGold();

        @Nullable Resource<Image> equipmentHumanoidLeggingsIron();

        @Nullable Resource<Image> equipmentHumanoidLeggingsLeather();

        @Nullable Resource<Image> equipmentHumanoidLeggingsLeatherOverlay();

        @Nullable Resource<Image> equipmentHumanoidLeggingsNetherite();

        @Nullable Resource<Image> equipmentLlamaBodyBlack();

        @Nullable Resource<Image> equipmentLlamaBodyBlue();

        @Nullable Resource<Image> equipmentLlamaBodyBrown();

        @Nullable Resource<Image> equipmentLlamaBodyCyan();

        @Nullable Resource<Image> equipmentLlamaBodyGray();

        @Nullable Resource<Image> equipmentLlamaBodyGreen();

        @Nullable Resource<Image> equipmentLlamaBodyLightBlue();

        @Nullable Resource<Image> equipmentLlamaBodyLightGray();

        @Nullable Resource<Image> equipmentLlamaBodyLime();

        @Nullable Resource<Image> equipmentLlamaBodyMagenta();

        @Nullable Resource<Image> equipmentLlamaBodyOrange();

        @Nullable Resource<Image> equipmentLlamaBodyPink();

        @Nullable Resource<Image> equipmentLlamaBodyPurple();

        @Nullable Resource<Image> equipmentLlamaBodyRed();

        @Nullable Resource<Image> equipmentLlamaBodyTraderLlama();

        @Nullable Resource<Image> equipmentLlamaBodyTraderLlamaBaby();

        @Nullable Resource<Image> equipmentLlamaBodyWhite();

        @Nullable Resource<Image> equipmentLlamaBodyYellow();

        @Nullable Resource<Image> equipmentMuleSaddleSaddle();

        @Nullable Resource<Image> equipmentNautilusBodyCopper();

        @Nullable Resource<Image> equipmentNautilusBodyDiamond();

        @Nullable Resource<Image> equipmentNautilusBodyGold();

        @Nullable Resource<Image> equipmentNautilusBodyIron();

        @Nullable Resource<Image> equipmentNautilusBodyNetherite();

        @Nullable Resource<Image> equipmentNautilusSaddleSaddle();

        @Nullable Resource<Image> equipmentPigSaddleSaddle();

        @Nullable Resource<Image> equipmentSkeletonHorseSaddleSaddle();

        @Nullable Resource<Image> equipmentStriderSaddleSaddle();

        @Nullable Resource<Image> equipmentWingsElytra();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScute();

        @Nullable Resource<Image> equipmentWolfBodyArmadilloScuteOverlay();

        @Nullable Resource<Image> equipmentZombieHorseSaddleSaddle();

        @Nullable Resource<Image> experienceExperienceOrb();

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

        @Nullable Resource<Image> fishingFishingHook();

        @Nullable Resource<Image> foxFox();

        @Nullable Resource<Image> foxFoxBaby();

        @Nullable Resource<Image> foxFoxSleep();

        @Nullable Resource<Image> foxFoxSleepBaby();

        @Nullable Resource<Image> foxFoxSnow();

        @Nullable Resource<Image> foxFoxSnowBaby();

        @Nullable Resource<Image> foxFoxSnowSleep();

        @Nullable Resource<Image> foxFoxSnowSleepBaby();

        @Nullable Resource<Image> frogFrogCold();

        @Nullable Resource<Image> frogFrogTemperate();

        @Nullable Resource<Image> frogFrogWarm();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> ghastHappyGhast();

        @Nullable Resource<Image> ghastHappyGhastBaby();

        @Nullable Resource<Image> ghastHappyGhastRopes();

        @Nullable Resource<Image> goatGoat();

        @Nullable Resource<Image> goatGoatBaby();

        @Nullable Resource<Image> guardianGuardian();

        @Nullable Resource<Image> guardianGuardianBeam();

        @Nullable Resource<Image> guardianGuardianElder();

        @Nullable Resource<Image> hoglinHoglin();

        @Nullable Resource<Image> hoglinHoglinBaby();

        @Nullable Resource<Image> hoglinZoglin();

        @Nullable Resource<Image> hoglinZoglinBaby();

        @Nullable Resource<Image> horseDonkey();

        @Nullable Resource<Image> horseDonkeyBaby();

        @Nullable Resource<Image> horseHorseBlack();

        @Nullable Resource<Image> horseHorseBlackBaby();

        @Nullable Resource<Image> horseHorseBrown();

        @Nullable Resource<Image> horseHorseBrownBaby();

        @Nullable Resource<Image> horseHorseChestnut();

        @Nullable Resource<Image> horseHorseChestnutBaby();

        @Nullable Resource<Image> horseHorseCreamy();

        @Nullable Resource<Image> horseHorseCreamyBaby();

        @Nullable Resource<Image> horseHorseDarkbrown();

        @Nullable Resource<Image> horseHorseDarkbrownBaby();

        @Nullable Resource<Image> horseHorseGray();

        @Nullable Resource<Image> horseHorseGrayBaby();

        @Nullable Resource<Image> horseHorseMarkingsBlackdots();

        @Nullable Resource<Image> horseHorseMarkingsBlackdotsBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhite();

        @Nullable Resource<Image> horseHorseMarkingsWhiteBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhitedots();

        @Nullable Resource<Image> horseHorseMarkingsWhitedotsBaby();

        @Nullable Resource<Image> horseHorseMarkingsWhitefield();

        @Nullable Resource<Image> horseHorseMarkingsWhitefieldBaby();

        @Nullable Resource<Image> horseHorseSkeleton();

        @Nullable Resource<Image> horseHorseSkeletonBaby();

        @Nullable Resource<Image> horseHorseWhite();

        @Nullable Resource<Image> horseHorseWhiteBaby();

        @Nullable Resource<Image> horseHorseZombie();

        @Nullable Resource<Image> horseHorseZombieBaby();

        @Nullable Resource<Image> horseMule();

        @Nullable Resource<Image> horseMuleBaby();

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

        @Nullable Resource<Image> leadKnotLeadKnot();

        @Nullable Resource<Image> llamaLlamaBrown();

        @Nullable Resource<Image> llamaLlamaBrownBaby();

        @Nullable Resource<Image> llamaLlamaCreamy();

        @Nullable Resource<Image> llamaLlamaCreamyBaby();

        @Nullable Resource<Image> llamaLlamaGray();

        @Nullable Resource<Image> llamaLlamaGrayBaby();

        @Nullable Resource<Image> llamaLlamaSpit();

        @Nullable Resource<Image> llamaLlamaWhite();

        @Nullable Resource<Image> llamaLlamaWhiteBaby();

        @Nullable Resource<Image> minecartMinecart();

        @Nullable Resource<Image> nautilusNautilus();

        @Nullable Resource<Image> nautilusNautilusBaby();

        @Nullable Resource<Image> nautilusZombieNautilus();

        @Nullable Resource<Image> nautilusZombieNautilusCoral();

        @Nullable Resource<Image> pandaAggressivePandaBaby();

        @Nullable Resource<Image> pandaBrownPandaBaby();

        @Nullable Resource<Image> pandaLazyPandaBaby();

        @Nullable Resource<Image> pandaPanda();

        @Nullable Resource<Image> pandaPandaAggressive();

        @Nullable Resource<Image> pandaPandaBaby();

        @Nullable Resource<Image> pandaPandaBrown();

        @Nullable Resource<Image> pandaPandaLazy();

        @Nullable Resource<Image> pandaPandaPlayful();

        @Nullable Resource<Image> pandaPandaWeak();

        @Nullable Resource<Image> pandaPandaWorried();

        @Nullable Resource<Image> pandaPlayfulPandaBaby();

        @Nullable Resource<Image> pandaWeakPandaBaby();

        @Nullable Resource<Image> pandaWorriedPandaBaby();

        @Nullable Resource<Image> parrotParrotBlue();

        @Nullable Resource<Image> parrotParrotGreen();

        @Nullable Resource<Image> parrotParrotGrey();

        @Nullable Resource<Image> parrotParrotRedBlue();

        @Nullable Resource<Image> parrotParrotYellowBlue();

        @Nullable Resource<Image> phantomPhantom();

        @Nullable Resource<Image> phantomPhantomEyes();

        @Nullable Resource<Image> pigPigCold();

        @Nullable Resource<Image> pigPigColdBaby();

        @Nullable Resource<Image> pigPigTemperate();

        @Nullable Resource<Image> pigPigTemperateBaby();

        @Nullable Resource<Image> pigPigWarm();

        @Nullable Resource<Image> pigPigWarmBaby();

        @Nullable Resource<Image> piglinPiglin();

        @Nullable Resource<Image> piglinPiglinBaby();

        @Nullable Resource<Image> piglinPiglinBrute();

        @Nullable Resource<Image> piglinZombifiedPiglin();

        @Nullable Resource<Image> piglinZombifiedPiglinBaby();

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

        @Nullable Resource<Image> projectilesArrowSpectral();

        @Nullable Resource<Image> projectilesArrowTipped();

        @Nullable Resource<Image> projectilesWindCharge();

        @Nullable Resource<Image> rabbitRabbitBlack();

        @Nullable Resource<Image> rabbitRabbitBlackBaby();

        @Nullable Resource<Image> rabbitRabbitBrown();

        @Nullable Resource<Image> rabbitRabbitBrownBaby();

        @Nullable Resource<Image> rabbitRabbitCaerbannog();

        @Nullable Resource<Image> rabbitRabbitCaerbannogBaby();

        @Nullable Resource<Image> rabbitRabbitGold();

        @Nullable Resource<Image> rabbitRabbitGoldBaby();

        @Nullable Resource<Image> rabbitRabbitSalt();

        @Nullable Resource<Image> rabbitRabbitSaltBaby();

        @Nullable Resource<Image> rabbitRabbitToast();

        @Nullable Resource<Image> rabbitRabbitToastBaby();

        @Nullable Resource<Image> rabbitRabbitWhite();

        @Nullable Resource<Image> rabbitRabbitWhiteBaby();

        @Nullable Resource<Image> rabbitRabbitWhiteSplotched();

        @Nullable Resource<Image> rabbitRabbitWhiteSplotchedBaby();

        @Nullable Resource<Image> sheepSheep();

        @Nullable Resource<Image> sheepSheepBaby();

        @Nullable Resource<Image> sheepSheepWool();

        @Nullable Resource<Image> sheepSheepWoolBaby();

        @Nullable Resource<Image> sheepSheepWoolUndercoat();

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

        @Nullable Resource<Image> shieldFlow();

        @Nullable Resource<Image> shieldFlower();

        @Nullable Resource<Image> shieldGlobe();

        @Nullable Resource<Image> shieldGradient();

        @Nullable Resource<Image> shieldGradientUp();

        @Nullable Resource<Image> shieldGuster();

        @Nullable Resource<Image> shieldHalfHorizontal();

        @Nullable Resource<Image> shieldHalfHorizontalBottom();

        @Nullable Resource<Image> shieldHalfVertical();

        @Nullable Resource<Image> shieldHalfVerticalRight();

        @Nullable Resource<Image> shieldMojang();

        @Nullable Resource<Image> shieldPiglin();

        @Nullable Resource<Image> shieldRhombus();

        @Nullable Resource<Image> shieldShieldBase();

        @Nullable Resource<Image> shieldShieldBaseNopattern();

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

        @Nullable Resource<Image> silverfishSilverfish();

        @Nullable Resource<Image> skeletonBogged();

        @Nullable Resource<Image> skeletonBoggedOverlay();

        @Nullable Resource<Image> skeletonParched();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonStray();

        @Nullable Resource<Image> skeletonStrayOverlay();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snifferSniffer();

        @Nullable Resource<Image> snifferSnifflet();

        @Nullable Resource<Image> snowGolemSnowGolem();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderSpiderEyes();

        @Nullable Resource<Image> squidGlowSquid();

        @Nullable Resource<Image> squidGlowSquidBaby();

        @Nullable Resource<Image> squidSquid();

        @Nullable Resource<Image> squidSquidBaby();

        @Nullable Resource<Image> striderStrider();

        @Nullable Resource<Image> striderStriderBaby();

        @Nullable Resource<Image> striderStriderCold();

        @Nullable Resource<Image> striderStriderColdBaby();

        @Nullable Resource<Image> sulfurCubeSulfurCubeInner();

        @Nullable Resource<Image> sulfurCubeSulfurCubeInnerSmall();

        @Nullable Resource<Image> sulfurCubeSulfurCubeOuter();

        @Nullable Resource<Image> sulfurCubeSulfurCubeOuterSmall();

        @Nullable Resource<Image> tadpoleTadpole();

        @Nullable Resource<Image> tridentTrident();

        @Nullable Resource<Image> tridentTridentRiptide();

        @Nullable Resource<Image> turtleTurtle();

        @Nullable Resource<Image> turtleTurtleBaby();

        @Nullable Resource<Image> villagerBabyDesert();

        @Nullable Resource<Image> villagerBabyJungle();

        @Nullable Resource<Image> villagerBabyPlains();

        @Nullable Resource<Image> villagerBabySavanna();

        @Nullable Resource<Image> villagerBabySnow();

        @Nullable Resource<Image> villagerBabySwamp();

        @Nullable Resource<Image> villagerBabyTaiga();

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

        @Nullable Resource<Image> villagerVillagerBaby();

        @Nullable Resource<Image> wanderingTraderWanderingTrader();

        @Nullable Resource<Image> wardenWarden();

        @Nullable Resource<Image> wardenWardenBioluminescentLayer();

        @Nullable Resource<Image> wardenWardenHeart();

        @Nullable Resource<Image> wardenWardenPulsatingSpots1();

        @Nullable Resource<Image> wardenWardenPulsatingSpots2();

        @Nullable Resource<Image> witchWitch();

        @Nullable Resource<Image> witherWither();

        @Nullable Resource<Image> witherWitherArmor();

        @Nullable Resource<Image> witherWitherInvulnerable();

        @Nullable Resource<Image> wolfWolf();

        @Nullable Resource<Image> wolfWolfAngry();

        @Nullable Resource<Image> wolfWolfAngryBaby();

        @Nullable Resource<Image> wolfWolfArmorCrackinessHigh();

        @Nullable Resource<Image> wolfWolfArmorCrackinessLow();

        @Nullable Resource<Image> wolfWolfArmorCrackinessMedium();

        @Nullable Resource<Image> wolfWolfAshen();

        @Nullable Resource<Image> wolfWolfAshenAngry();

        @Nullable Resource<Image> wolfWolfAshenAngryBaby();

        @Nullable Resource<Image> wolfWolfAshenBaby();

        @Nullable Resource<Image> wolfWolfAshenTame();

        @Nullable Resource<Image> wolfWolfAshenTameBaby();

        @Nullable Resource<Image> wolfWolfBaby();

        @Nullable Resource<Image> wolfWolfBlack();

        @Nullable Resource<Image> wolfWolfBlackAngry();

        @Nullable Resource<Image> wolfWolfBlackAngryBaby();

        @Nullable Resource<Image> wolfWolfBlackBaby();

        @Nullable Resource<Image> wolfWolfBlackTame();

        @Nullable Resource<Image> wolfWolfBlackTameBaby();

        @Nullable Resource<Image> wolfWolfChestnut();

        @Nullable Resource<Image> wolfWolfChestnutAngry();

        @Nullable Resource<Image> wolfWolfChestnutAngryBaby();

        @Nullable Resource<Image> wolfWolfChestnutBaby();

        @Nullable Resource<Image> wolfWolfChestnutTame();

        @Nullable Resource<Image> wolfWolfChestnutTameBaby();

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfCollarBaby();

        @Nullable Resource<Image> wolfWolfRusty();

        @Nullable Resource<Image> wolfWolfRustyAngry();

        @Nullable Resource<Image> wolfWolfRustyAngryBaby();

        @Nullable Resource<Image> wolfWolfRustyBaby();

        @Nullable Resource<Image> wolfWolfRustyTame();

        @Nullable Resource<Image> wolfWolfRustyTameBaby();

        @Nullable Resource<Image> wolfWolfSnowy();

        @Nullable Resource<Image> wolfWolfSnowyAngry();

        @Nullable Resource<Image> wolfWolfSnowyAngryBaby();

        @Nullable Resource<Image> wolfWolfSnowyBaby();

        @Nullable Resource<Image> wolfWolfSnowyTame();

        @Nullable Resource<Image> wolfWolfSnowyTameBaby();

        @Nullable Resource<Image> wolfWolfSpotted();

        @Nullable Resource<Image> wolfWolfSpottedAngry();

        @Nullable Resource<Image> wolfWolfSpottedAngryBaby();

        @Nullable Resource<Image> wolfWolfSpottedBaby();

        @Nullable Resource<Image> wolfWolfSpottedTame();

        @Nullable Resource<Image> wolfWolfSpottedTameBaby();

        @Nullable Resource<Image> wolfWolfStriped();

        @Nullable Resource<Image> wolfWolfStripedAngry();

        @Nullable Resource<Image> wolfWolfStripedAngryBaby();

        @Nullable Resource<Image> wolfWolfStripedBaby();

        @Nullable Resource<Image> wolfWolfStripedTame();

        @Nullable Resource<Image> wolfWolfStripedTameBaby();

        @Nullable Resource<Image> wolfWolfTame();

        @Nullable Resource<Image> wolfWolfTameBaby();

        @Nullable Resource<Image> wolfWolfWoods();

        @Nullable Resource<Image> wolfWolfWoodsAngry();

        @Nullable Resource<Image> wolfWolfWoodsAngryBaby();

        @Nullable Resource<Image> wolfWolfWoodsBaby();

        @Nullable Resource<Image> wolfWolfWoodsTame();

        @Nullable Resource<Image> wolfWolfWoodsTameBaby();

        @Nullable Resource<Image> zombieDrowned();

        @Nullable Resource<Image> zombieDrownedBaby();

        @Nullable Resource<Image> zombieDrownedOuterLayer();

        @Nullable Resource<Image> zombieDrownedOuterLayerBaby();

        @Nullable Resource<Image> zombieHusk();

        @Nullable Resource<Image> zombieHuskBaby();

        @Nullable Resource<Image> zombieZombie();

        @Nullable Resource<Image> zombieZombieBaby();

        @Nullable Resource<Image> zombieVillagerBabyDesert();

        @Nullable Resource<Image> zombieVillagerBabyJungle();

        @Nullable Resource<Image> zombieVillagerBabyPlains();

        @Nullable Resource<Image> zombieVillagerBabySavanna();

        @Nullable Resource<Image> zombieVillagerBabySnow();

        @Nullable Resource<Image> zombieVillagerBabySwamp();

        @Nullable Resource<Image> zombieVillagerBabyTaiga();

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

        @Nullable Resource<Image> zombieVillagerZombieVillagerBaby();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft2610Platform.ImagesGui {

        @Nullable Resource<Image> signsAcacia();

        @Nullable Resource<Image> signsBamboo();

        @Nullable Resource<Image> signsBirch();

        @Nullable Resource<Image> signsCherry();

        @Nullable Resource<Image> signsCrimson();

        @Nullable Resource<Image> signsDarkOak();

        @Nullable Resource<Image> signsJungle();

        @Nullable Resource<Image> signsMangrove();

        @Nullable Resource<Image> signsOak();

        @Nullable Resource<Image> signsPaleOak();

        @Nullable Resource<Image> signsSpruce();

        @Nullable Resource<Image> signsWarped();

        @Nullable Resource<Image> spritesFriendsAccept();

        @Nullable Resource<Image> spritesFriendsAcceptHighlighted();

        @Nullable Resource<Image> spritesFriendsBackground();

        @Nullable Resource<Image> spritesFriendsBackgroundDark();

        @Nullable Resource<Image> spritesFriendsButton();

        @Nullable Resource<Image> spritesFriendsButtonDisabled();

        @Nullable Resource<Image> spritesFriendsButtonHighlighted();

        @Nullable Resource<Image> spritesFriendsCancel();

        @Nullable Resource<Image> spritesFriendsFriends();

        @Nullable Resource<Image> spritesFriendsIllustrations00();

        @Nullable Resource<Image> spritesFriendsListSeparatorTop();

        @Nullable Resource<Image> spritesFriendsLoading();

        @Nullable Resource<Image> spritesFriendsReject();

        @Nullable Resource<Image> spritesFriendsRejectHighlighted();

        @Nullable Resource<Image> spritesFriendsRemove();

        @Nullable Resource<Image> spritesFriendsSendRequest();

        @Nullable Resource<Image> spritesFriendsToastBackground();

        @Nullable Resource<Image> spritesPauseMenuBug();

        @Nullable Resource<Image> spritesPauseMenuPlayerReporting();

        @Nullable Resource<Image> spritesPauseMenuSocialInteractions();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft12111Platform.ImagesItem {

        @Nullable Resource<Image> musicDiscBounce();

        @Nullable Resource<Image> sulfurCubeBucket();

        @Nullable Resource<Image> sulfurCubeSpawnEgg();

        @Nullable Resource<Image> sulfurSpike();

    }

    @ApiStatus.NonExtendable
    interface ImagesParticle extends Minecraft1219Platform.ImagesParticle {

        @Nullable Resource<Image> bubbleWhite();

        @Nullable Resource<Image> geyserBase01();

        @Nullable Resource<Image> geyserBase02();

        @Nullable Resource<Image> geyserBase03();

        @Nullable Resource<Image> geyserBase04();

        @Nullable Resource<Image> geyserBase05();

        @Nullable Resource<Image> geyserBase06();

        @Nullable Resource<Image> geyserBase07();

        @Nullable Resource<Image> geyserBase08();

        @Nullable Resource<Image> geyserPlume01();

        @Nullable Resource<Image> geyserPlume02();

        @Nullable Resource<Image> geyserPlume03();

        @Nullable Resource<Image> geyserPlume04();

        @Nullable Resource<Image> geyserPlume05();

        @Nullable Resource<Image> geyserPlume06();

        @Nullable Resource<Image> geyserPlume07();

        @Nullable Resource<Image> geyserPlume08();

        @Nullable Resource<Image> geyserPoof01();

        @Nullable Resource<Image> geyserPoof02();

        @Nullable Resource<Image> geyserPoof03();

        @Nullable Resource<Image> geyserPoof04();

        @Nullable Resource<Image> geyserPoof05();

        @Nullable Resource<Image> geyserPoof06();

        @Nullable Resource<Image> geyserPoof07();

        @Nullable Resource<Image> geyserPoof08();

        @Nullable Resource<Image> noxiousGas01();

        @Nullable Resource<Image> noxiousGas02();

        @Nullable Resource<Image> noxiousGas03();

        @Nullable Resource<Image> noxiousGas04();

        @Nullable Resource<Image> noxiousGas05();

        @Nullable Resource<Image> noxiousGas06();

        @Nullable Resource<Image> noxiousGas07();

        @Nullable Resource<Image> noxiousGas08();

        @Nullable Resource<Image> sulfurCubeGoo();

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

        @Nullable Resource<Model> orangeGlazedTerracotta();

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

        @Nullable Resource<Model> templateCustomFenceGate();

        @Nullable Resource<Model> templateCustomFenceGateOpen();

        @Nullable Resource<Model> templateCustomFenceGateWall();

        @Nullable Resource<Model> templateCustomFenceGateWallOpen();

        @Nullable Resource<Model> templateDaylightDetector();

        @Nullable Resource<Model> templateFarmland();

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

        @Nullable Resource<Model> yellowGlazedTerracotta();

        @Nullable Resource<Model> yellowShulkerBox();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowTerracotta();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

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

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayHarness();

        @Nullable Resource<Model> grayShulkerBox();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> greenBundle();

        @Nullable Resource<Model> greenBundleOpenBack();

        @Nullable Resource<Model> greenBundleOpenFront();

        @Nullable Resource<Model> greenCandle();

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

        @Nullable Resource<Model> light();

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

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueHarness();

        @Nullable Resource<Model> lightBlueShulkerBox();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightGrayBundle();

        @Nullable Resource<Model> lightGrayBundleOpenBack();

        @Nullable Resource<Model> lightGrayBundleOpenFront();

        @Nullable Resource<Model> lightGrayCandle();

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

        @Nullable Resource<Model> ocelotSpawnEgg();

        @Nullable Resource<Model> ominousBottle();

        @Nullable Resource<Model> ominousTrialKey();

        @Nullable Resource<Model> openEyeblossom();

        @Nullable Resource<Model> orangeBundle();

        @Nullable Resource<Model> orangeBundleOpenBack();

        @Nullable Resource<Model> orangeBundleOpenFront();

        @Nullable Resource<Model> orangeCandle();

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

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkHarness();

        @Nullable Resource<Model> pinkPetals();

        @Nullable Resource<Model> pinkShulkerBox();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pitcherPlant();

        @Nullable Resource<Model> pitcherPod();

        @Nullable Resource<Model> plentyPotterySherd();

        @Nullable Resource<Model> pointedDripstone();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> polarBearSpawnEgg();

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

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redHarness();

        @Nullable Resource<Model> redMushroom();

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

        @Nullable Resource<Model> sweetBerries();

        @Nullable Resource<Model> tadpoleBucket();

        @Nullable Resource<Model> tadpoleSpawnEgg();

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

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowBundle();

        @Nullable Resource<Model> yellowBundleOpenBack();

        @Nullable Resource<Model> yellowBundleOpenFront();

        @Nullable Resource<Model> yellowCandle();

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

        @NotNull Feature.Tag blocksWindChargeExplosions();

        @NotNull Feature.Tag buttons();

        @NotNull Feature.Tag camelSandStepSoundBlocks();

        @NotNull Feature.Tag camelsSpawnableOn();

        @NotNull Feature.Tag campfires();

        @NotNull Feature.Tag canGlideThrough();

        @NotNull Feature.Tag candleCakes();

        @NotNull Feature.Tag candles();

        @NotNull Feature.Tag cannotReplaceBelowTreeTrunk();

        @NotNull Feature.Tag cannotSupportKelp();

        @NotNull Feature.Tag cannotSupportSeagrass();

        @NotNull Feature.Tag cannotSupportSnowLayer();

        @NotNull Feature.Tag cauldrons();

        @NotNull Feature.Tag causesContinuousGeyserEruptions();

        @NotNull Feature.Tag causesPeriodicGeyserEruptions();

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

        @NotNull Feature.Tag convertableToMud();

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

        @NotNull Feature.Tag dampensVibrations();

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

        @NotNull Feature.Tag endermanHoldable();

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

        @NotNull Feature.Tag hoglinRepellents();

        @NotNull Feature.Tag hugeBrownMushroomCanPlaceOn();

        @NotNull Feature.Tag hugeRedMushroomCanPlaceOn();

        @NotNull Feature.Tag ice();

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

        @NotNull Feature.Tag netherCarverReplaceables();

        @NotNull Feature.Tag nylium();

        @NotNull Feature.Tag oakLogs();

        @NotNull Feature.Tag occludesVibrationSignals();

        @NotNull Feature.Tag overridesMushroomLightRequirement();

        @NotNull Feature.Tag overworldCarverReplaceables();

        @NotNull Feature.Tag overworldNaturalLogs();

        @NotNull Feature.Tag paleOakLogs();

        @NotNull Feature.Tag parrotsSpawnableOn();

        @NotNull Feature.Tag piglinRepellents();

        @NotNull Feature.Tag planks();

        @NotNull Feature.Tag polarBearImmuneTo();

        @NotNull Feature.Tag polarBearsSpawnableOnAlternate();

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

        @NotNull Feature.Tag sand();

        @NotNull Feature.Tag saplings();

        @NotNull Feature.Tag sculkReplaceable();

        @NotNull Feature.Tag sculkReplaceableWorldGen();

        @NotNull Feature.Tag shearsExtremeBreakingSpeed();

        @NotNull Feature.Tag shearsMajorBreakingSpeed();

        @NotNull Feature.Tag shearsMinorBreakingSpeed();

        @NotNull Feature.Tag shulkerBoxes();

        @NotNull Feature.Tag signs();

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

    }

    @ApiStatus.NonExtendable
    interface ItemTags extends Minecraft2610Platform.ItemTags {

        @NotNull Feature.Tag concrete();

        @NotNull Feature.Tag concretePowders();

        @NotNull Feature.Tag glazedTerracotta();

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

    }

    @ApiStatus.NonExtendable
    interface EntityTags extends Minecraft2610Platform.EntityTags {

        @NotNull Feature.Tag notAffectedByGeysers();

    }

}
