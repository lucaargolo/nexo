package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft142Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft131Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft131Platform.LootsChest chest();

        @NotNull LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull Minecraft100Platform.ImagesEnvironment environment();

        @NotNull Minecraft110Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft131Platform.ImagesItem item();

        @NotNull ImagesMisc misc();

        @NotNull ImagesMob mob();

        @NotNull Minecraft100Platform.ImagesTerrain terrain();

        @NotNull Minecraft100Platform.ImagesTitle title();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> terrain2();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Keys {

        @NotNull Minecraft100Platform.BlockShapes blockShape();

        @NotNull BlockSounds blockSound();

        @NotNull Minecraft100Platform.BlockColors blockColor();

        @NotNull Minecraft100Platform.BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull Minecraft100Platform.FluidSounds fluidSound();

        @NotNull Minecraft100Platform.SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull Minecraft100Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull SpawnCategories spawnCategory();

        @NotNull Minecraft100Platform.RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft100Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft131Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> anvil();

        @NotNull Feature.Identity<BlockBase> beacon();

        @NotNull Feature.Identity<BlockBase> carrots();

        @NotNull Feature.Identity<BlockBase> cobblestoneWall();

        @NotNull Feature.Identity<BlockBase> commandBlock();

        @NotNull Feature.Identity<BlockBase> flowerPot();

        @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<BlockBase> oakButton();

        @NotNull Feature.Identity<BlockBase> potatoes();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft131Platform.Items {

        @NotNull Feature.Identity<ItemBase> anvil();

        @NotNull Feature.Identity<ItemBase> bakedPotato();

        @NotNull Feature.Identity<ItemBase> batSpawnEgg();

        @NotNull Feature.Identity<ItemBase> beacon();

        @NotNull Feature.Identity<ItemBase> carrot();

        @NotNull Feature.Identity<ItemBase> carrotOnAStick();

        @NotNull Feature.Identity<ItemBase> cobblestoneWall();

        @NotNull Feature.Identity<ItemBase> commandBlock();

        @NotNull Feature.Identity<ItemBase> creeperHead();

        @NotNull Feature.Identity<ItemBase> flowerPot();

        @NotNull Feature.Identity<ItemBase> goldenCarrot();

        @NotNull Feature.Identity<ItemBase> itemFrame();

        @NotNull Feature.Identity<ItemBase> map();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<ItemBase> netherStar();

        @NotNull Feature.Identity<ItemBase> oakButton();

        @NotNull Feature.Identity<ItemBase> playerHead();

        @NotNull Feature.Identity<ItemBase> poisonousPotato();

        @NotNull Feature.Identity<ItemBase> potato();

        @NotNull Feature.Identity<ItemBase> pumpkinPie();

        @NotNull Feature.Identity<ItemBase> skeletonSkull();

        @NotNull Feature.Identity<ItemBase> witchSpawnEgg();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSkull();

        @NotNull Feature.Identity<ItemBase> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft121Platform.Entities {

        @NotNull Feature.Identity<EntityBase> bat();

        @NotNull Feature.Identity<EntityBase> itemFrame();

        @NotNull Feature.Identity<EntityBase> witch();

        @NotNull Feature.Identity<EntityBase> wither();

        @NotNull Feature.Identity<EntityBase> witherSkull();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock extends Minecraft131Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> anvilDestroy();

        @NotNull Feature.Identity<SoundBase> anvilLand();

        @NotNull Feature.Identity<SoundBase> anvilUse();

        @NotNull Feature.Identity<SoundBase> grassBreak();

        @NotNull Feature.Identity<SoundBase> gravelBreak();

        @NotNull Feature.Identity<SoundBase> sandBreak();

        @NotNull Feature.Identity<SoundBase> sandStep();

        @NotNull Feature.Identity<SoundBase> snowBreak();

        @NotNull Feature.Identity<SoundBase> snowStep();

        @NotNull Feature.Identity<SoundBase> stoneBreak();

        @NotNull Feature.Identity<SoundBase> woodBreak();

        @NotNull Feature.Identity<SoundBase> woolBreak();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity {

        @NotNull Feature.Identity<SoundBase> arrowHit();

        @NotNull Feature.Identity<SoundBase> arrowShoot();

        @NotNull Feature.Identity<SoundBase> batAmbient();

        @NotNull Feature.Identity<SoundBase> batDeath();

        @NotNull Feature.Identity<SoundBase> batHurt();

        @NotNull Feature.Identity<SoundBase> batTakeoff();

        @NotNull Feature.Identity<SoundBase> blazeAmbient();

        @NotNull Feature.Identity<SoundBase> blazeDeath();

        @NotNull Feature.Identity<SoundBase> blazeHurt();

        @NotNull Feature.Identity<SoundBase> catAmbient();

        @NotNull Feature.Identity<SoundBase> catHurt();

        @NotNull Feature.Identity<SoundBase> catPurr();

        @NotNull Feature.Identity<SoundBase> catPurreow();

        @NotNull Feature.Identity<SoundBase> chickenAmbient();

        @NotNull Feature.Identity<SoundBase> chickenEgg();

        @NotNull Feature.Identity<SoundBase> chickenHurt();

        @NotNull Feature.Identity<SoundBase> chickenStep();

        @NotNull Feature.Identity<SoundBase> cowAmbient();

        @NotNull Feature.Identity<SoundBase> cowHurt();

        @NotNull Feature.Identity<SoundBase> cowStep();

        @NotNull Feature.Identity<SoundBase> creeperDeath();

        @NotNull Feature.Identity<SoundBase> creeperHurt();

        @NotNull Feature.Identity<SoundBase> creeperPrimed();

        @NotNull Feature.Identity<SoundBase> enderDragonDeath();

        @NotNull Feature.Identity<SoundBase> enderDragonFlap();

        @NotNull Feature.Identity<SoundBase> enderDragonGrowl();

        @NotNull Feature.Identity<SoundBase> enderDragonHurt();

        @NotNull Feature.Identity<SoundBase> endermanAmbient();

        @NotNull Feature.Identity<SoundBase> endermanDeath();

        @NotNull Feature.Identity<SoundBase> endermanHurt();

        @NotNull Feature.Identity<SoundBase> endermanScream();

        @NotNull Feature.Identity<SoundBase> endermanStare();

        @NotNull Feature.Identity<SoundBase> endermanTeleport();

        @NotNull Feature.Identity<SoundBase> experienceOrbPickup();

        @NotNull Feature.Identity<SoundBase> fishingBobberSplash();

        @NotNull Feature.Identity<SoundBase> genericBigFall();

        @NotNull Feature.Identity<SoundBase> genericDrink();

        @NotNull Feature.Identity<SoundBase> genericEat();

        @NotNull Feature.Identity<SoundBase> genericExplode();

        @NotNull Feature.Identity<SoundBase> genericHurt();

        @NotNull Feature.Identity<SoundBase> genericSmallFall();

        @NotNull Feature.Identity<SoundBase> genericSplash();

        @NotNull Feature.Identity<SoundBase> genericSwim();

        @NotNull Feature.Identity<SoundBase> ghastAmbient();

        @NotNull Feature.Identity<SoundBase> ghastDeath();

        @NotNull Feature.Identity<SoundBase> ghastHurt();

        @NotNull Feature.Identity<SoundBase> ghastShoot();

        @NotNull Feature.Identity<SoundBase> ghastWarn();

        @NotNull Feature.Identity<SoundBase> ironGolemAttack();

        @NotNull Feature.Identity<SoundBase> ironGolemDeath();

        @NotNull Feature.Identity<SoundBase> ironGolemHurt();

        @NotNull Feature.Identity<SoundBase> ironGolemStep();

        @NotNull Feature.Identity<SoundBase> itemBreak();

        @NotNull Feature.Identity<SoundBase> itemPickup();

        @NotNull Feature.Identity<SoundBase> lightningBoltThunder();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquish();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquishSmall();

        @NotNull Feature.Identity<SoundBase> minecartInside();

        @NotNull Feature.Identity<SoundBase> minecartRiding();

        @NotNull Feature.Identity<SoundBase> pigAmbient();

        @NotNull Feature.Identity<SoundBase> pigDeath();

        @NotNull Feature.Identity<SoundBase> pigStep();

        @NotNull Feature.Identity<SoundBase> playerBurp();

        @NotNull Feature.Identity<SoundBase> playerLevelup();

        @NotNull Feature.Identity<SoundBase> sheepAmbient();

        @NotNull Feature.Identity<SoundBase> sheepShear();

        @NotNull Feature.Identity<SoundBase> sheepStep();

        @NotNull Feature.Identity<SoundBase> silverfishAmbient();

        @NotNull Feature.Identity<SoundBase> silverfishDeath();

        @NotNull Feature.Identity<SoundBase> silverfishHurt();

        @NotNull Feature.Identity<SoundBase> silverfishStep();

        @NotNull Feature.Identity<SoundBase> skeletonAmbient();

        @NotNull Feature.Identity<SoundBase> skeletonDeath();

        @NotNull Feature.Identity<SoundBase> skeletonHurt();

        @NotNull Feature.Identity<SoundBase> skeletonStep();

        @NotNull Feature.Identity<SoundBase> spiderAmbient();

        @NotNull Feature.Identity<SoundBase> spiderDeath();

        @NotNull Feature.Identity<SoundBase> spiderStep();

        @NotNull Feature.Identity<SoundBase> splashPotionBreak();

        @NotNull Feature.Identity<SoundBase> witherAmbient();

        @NotNull Feature.Identity<SoundBase> witherDeath();

        @NotNull Feature.Identity<SoundBase> witherHurt();

        @NotNull Feature.Identity<SoundBase> witherShoot();

        @NotNull Feature.Identity<SoundBase> witherSpawn();

        @NotNull Feature.Identity<SoundBase> wolfAmbient();

        @NotNull Feature.Identity<SoundBase> wolfDeath();

        @NotNull Feature.Identity<SoundBase> wolfGrowl();

        @NotNull Feature.Identity<SoundBase> wolfHurt();

        @NotNull Feature.Identity<SoundBase> wolfPant();

        @NotNull Feature.Identity<SoundBase> wolfShake();

        @NotNull Feature.Identity<SoundBase> wolfStep();

        @NotNull Feature.Identity<SoundBase> wolfWhine();

        @NotNull Feature.Identity<SoundBase> zombieAmbient();

        @NotNull Feature.Identity<SoundBase> zombieAttackIronDoor();

        @NotNull Feature.Identity<SoundBase> zombieAttackWoodenDoor();

        @NotNull Feature.Identity<SoundBase> zombieBreakWoodenDoor();

        @NotNull Feature.Identity<SoundBase> zombieDeath();

        @NotNull Feature.Identity<SoundBase> zombieHurt();

        @NotNull Feature.Identity<SoundBase> zombieInfect();

        @NotNull Feature.Identity<SoundBase> zombieStep();

        @NotNull Feature.Identity<SoundBase> zombieVillagerConverted();

        @NotNull Feature.Identity<SoundBase> zombieVillagerCure();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinHurt();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft100Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> angryVillager();

        @NotNull Feature.Identity<ParticleBase> happyVillager();

        @NotNull Feature.Identity<ParticleBase> witch();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft131Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> anvil();

        @NotNull Feature.Identity<LootBase> beacon();

        @NotNull Feature.Identity<LootBase> carrots();

        @NotNull Feature.Identity<LootBase> cobblestoneWall();

        @NotNull Feature.Identity<LootBase> flowerPot();

        @NotNull Feature.Identity<LootBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> oakButton();

        @NotNull Feature.Identity<LootBase> potatoes();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity extends Minecraft121Platform.LootsEntity {

        @NotNull Feature.Identity<LootBase> bat();

        @NotNull Feature.Identity<LootBase> witch();

        @NotNull Feature.Identity<LootBase> wither();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft131Platform.Structures {

        @NotNull Feature.Identity<StructureBase> swampHut();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft132Platform.Commands {

        @NotNull Feature.Identity<CommandBase> clear();

        @NotNull Feature.Identity<CommandBase> difficulty();

        @NotNull Feature.Identity<CommandBase> gamerule();

        @NotNull Feature.Identity<CommandBase> spawnpoint();

        @NotNull Feature.Identity<CommandBase> weather();

    }

    @ApiStatus.NonExtendable
    interface ImagesArmor extends Minecraft100Platform.ImagesArmor {

        @Nullable Resource<Image> cloth1B();

        @Nullable Resource<Image> cloth2B();

        @Nullable Resource<Image> witherarmor();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft131Platform.ImagesGui {

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> repair();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc extends Minecraft100Platform.ImagesMisc {

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> beam();

    }

    @ApiStatus.NonExtendable
    interface ImagesMob extends Minecraft121Platform.ImagesMob {

        @Nullable Resource<Image> bat();

        @Nullable Resource<Image> skeletonWither();

        @Nullable Resource<Image> villagerWitch();

        @Nullable Resource<Image> wither();

        @Nullable Resource<Image> witherInvul();

        @Nullable Resource<Image> wolfCollar();

        @Nullable Resource<Image> zombieVillager();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft131Platform.ModelsBlock {

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> carrots();

        @Nullable Resource<Model> cobblestoneWall();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> potatoes();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft131Platform.ModelsItem {

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> batSpawnEgg();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cobblestoneWall();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> creeperHead();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> oakButton();

        @Nullable Resource<Model> playerHead();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> skeletonSkull();

        @Nullable Resource<Model> witchSpawnEgg();

        @Nullable Resource<Model> witherSkeletonSkull();

        @Nullable Resource<Model> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface BlockSounds extends Minecraft100Platform.BlockSounds {

        @Nullable Key<Key.BlockSound> place();

    }

    @ApiStatus.NonExtendable
    interface SpawnCategories extends Minecraft100Platform.SpawnCategories {

        @Nullable Key<Key.SpawnCategory> ambient();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms extends Minecraft100Platform.ModelTransforms {

        @Nullable Key<Key.ModelTransform> fixed();

    }

}
