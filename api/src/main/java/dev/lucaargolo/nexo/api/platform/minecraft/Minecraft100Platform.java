package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft100Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Fluids fluids();

    @NotNull ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Structures structures();

    @NotNull Worlds worlds();

    @NotNull Commands commands();

    @NotNull Data data();

    @NotNull Attributes attributes();

    @NotNull Properties properties();

    @NotNull Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Fonts fonts();

    @NotNull Languages languages();

    @NotNull Tags tags();

    @NotNull Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull SoundsEntity entity();

        @NotNull SoundsItem item();

        @NotNull SoundsUi ui();

        @NotNull SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Properties {}

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesAchievement achievement();

        @NotNull ImagesArmor armor();

        @NotNull ImagesArt art();

        @NotNull ImagesEnvironment environment();

        @NotNull ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull ImagesMisc misc();

        @NotNull ImagesMob mob();

        @NotNull ImagesTerrain terrain();

        @NotNull ImagesTitle title();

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
    interface Keys {

        @NotNull BlockShapes blockShape();

        @NotNull BlockSounds blockSound();

        @NotNull BlockColors blockColor();

        @NotNull BlockMobilities blockMobility();

        @NotNull ItemRarities itemRarity();

        @NotNull FluidSounds fluidSound();

        @NotNull SoundChannels soundChannel();

        @NotNull BiomeColors biomeColor();

        @NotNull BiomeSounds biomeSound();

        @NotNull BiomePrecipitations biomePrecipitation();

        @NotNull SpawnCategories spawnCategory();

        @NotNull RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull ModelLights modelLight();

        @NotNull LightLayers lightLayer();

        @NotNull Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull ColorsDye dye();

        @NotNull ColorsMap map();

        @NotNull ColorsText text();

    }

    @ApiStatus.NonExtendable
    interface Blocks {

        @NotNull Feature.Identity<BlockBase> air();

        @NotNull Feature.Identity<BlockBase> bedrock();

        @NotNull Feature.Identity<BlockBase> blackWool();

        @NotNull Feature.Identity<BlockBase> blueWool();

        @NotNull Feature.Identity<BlockBase> bookshelf();

        @NotNull Feature.Identity<BlockBase> brickSlab();

        @NotNull Feature.Identity<BlockBase> brickStairs();

        @NotNull Feature.Identity<BlockBase> bricks();

        @NotNull Feature.Identity<BlockBase> brownMushroom();

        @NotNull Feature.Identity<BlockBase> brownMushroomBlock();

        @NotNull Feature.Identity<BlockBase> brownWool();

        @NotNull Feature.Identity<BlockBase> cactus();

        @NotNull Feature.Identity<BlockBase> cake();

        @NotNull Feature.Identity<BlockBase> carvedPumpkin();

        @NotNull Feature.Identity<BlockBase> cauldron();

        @NotNull Feature.Identity<BlockBase> chest();

        @NotNull Feature.Identity<BlockBase> clay();

        @NotNull Feature.Identity<BlockBase> coalOre();

        @NotNull Feature.Identity<BlockBase> cobblestone();

        @NotNull Feature.Identity<BlockBase> cobblestoneSlab();

        @NotNull Feature.Identity<BlockBase> cobblestoneStairs();

        @NotNull Feature.Identity<BlockBase> cobweb();

        @NotNull Feature.Identity<BlockBase> craftingTable();

        @NotNull Feature.Identity<BlockBase> cyanWool();

        @NotNull Feature.Identity<BlockBase> dandelion();

        @NotNull Feature.Identity<BlockBase> deadBush();

        @NotNull Feature.Identity<BlockBase> detectorRail();

        @NotNull Feature.Identity<BlockBase> diamondBlock();

        @NotNull Feature.Identity<BlockBase> diamondOre();

        @NotNull Feature.Identity<BlockBase> dirt();

        @NotNull Feature.Identity<BlockBase> dispenser();

        @NotNull Feature.Identity<BlockBase> dragonEgg();

        @NotNull Feature.Identity<BlockBase> enchantingTable();

        @NotNull Feature.Identity<BlockBase> endStone();

        @NotNull Feature.Identity<BlockBase> farmland();

        @NotNull Feature.Identity<BlockBase> fern();

        @NotNull Feature.Identity<BlockBase> fire();

        @NotNull Feature.Identity<BlockBase> furnace();

        @NotNull Feature.Identity<BlockBase> glass();

        @NotNull Feature.Identity<BlockBase> glassPane();

        @NotNull Feature.Identity<BlockBase> glowstone();

        @NotNull Feature.Identity<BlockBase> goldBlock();

        @NotNull Feature.Identity<BlockBase> goldOre();

        @NotNull Feature.Identity<BlockBase> grassBlock();

        @NotNull Feature.Identity<BlockBase> gravel();

        @NotNull Feature.Identity<BlockBase> grayWool();

        @NotNull Feature.Identity<BlockBase> greenWool();

        @NotNull Feature.Identity<BlockBase> ice();

        @NotNull Feature.Identity<BlockBase> ironBars();

        @NotNull Feature.Identity<BlockBase> ironBlock();

        @NotNull Feature.Identity<BlockBase> ironDoor();

        @NotNull Feature.Identity<BlockBase> ironOre();

        @NotNull Feature.Identity<BlockBase> jackOLantern();

        @NotNull Feature.Identity<BlockBase> jukebox();

        @NotNull Feature.Identity<BlockBase> ladder();

        @NotNull Feature.Identity<BlockBase> lapisBlock();

        @NotNull Feature.Identity<BlockBase> lapisOre();

        @NotNull Feature.Identity<BlockBase> lava();

        @NotNull Feature.Identity<BlockBase> lever();

        @NotNull Feature.Identity<BlockBase> lightBlueWool();

        @NotNull Feature.Identity<BlockBase> lightGrayWool();

        @NotNull Feature.Identity<BlockBase> lilyPad();

        @NotNull Feature.Identity<BlockBase> limeWool();

        @NotNull Feature.Identity<BlockBase> magentaWool();

        @NotNull Feature.Identity<BlockBase> melon();

        @NotNull Feature.Identity<BlockBase> mossyCobblestone();

        @NotNull Feature.Identity<BlockBase> movingPiston();

        @NotNull Feature.Identity<BlockBase> mycelium();

        @NotNull Feature.Identity<BlockBase> netherBrickFence();

        @NotNull Feature.Identity<BlockBase> netherBrickStairs();

        @NotNull Feature.Identity<BlockBase> netherBricks();

        @NotNull Feature.Identity<BlockBase> netherPortal();

        @NotNull Feature.Identity<BlockBase> netherWart();

        @NotNull Feature.Identity<BlockBase> netherrack();

        @NotNull Feature.Identity<BlockBase> noteBlock();

        @NotNull Feature.Identity<BlockBase> oakDoor();

        @NotNull Feature.Identity<BlockBase> oakFence();

        @NotNull Feature.Identity<BlockBase> oakFenceGate();

        @NotNull Feature.Identity<BlockBase> oakLeaves();

        @NotNull Feature.Identity<BlockBase> oakLog();

        @NotNull Feature.Identity<BlockBase> oakPlanks();

        @NotNull Feature.Identity<BlockBase> oakPressurePlate();

        @NotNull Feature.Identity<BlockBase> oakSapling();

        @NotNull Feature.Identity<BlockBase> oakSign();

        @NotNull Feature.Identity<BlockBase> oakStairs();

        @NotNull Feature.Identity<BlockBase> oakTrapdoor();

        @NotNull Feature.Identity<BlockBase> obsidian();

        @NotNull Feature.Identity<BlockBase> orangeWool();

        @NotNull Feature.Identity<BlockBase> petrifiedOakSlab();

        @NotNull Feature.Identity<BlockBase> pinkWool();

        @NotNull Feature.Identity<BlockBase> piston();

        @NotNull Feature.Identity<BlockBase> pistonHead();

        @NotNull Feature.Identity<BlockBase> poppy();

        @NotNull Feature.Identity<BlockBase> poweredRail();

        @NotNull Feature.Identity<BlockBase> purpleWool();

        @NotNull Feature.Identity<BlockBase> rail();

        @NotNull Feature.Identity<BlockBase> redBed();

        @NotNull Feature.Identity<BlockBase> redMushroom();

        @NotNull Feature.Identity<BlockBase> redMushroomBlock();

        @NotNull Feature.Identity<BlockBase> redWool();

        @NotNull Feature.Identity<BlockBase> redstoneOre();

        @NotNull Feature.Identity<BlockBase> redstoneTorch();

        @NotNull Feature.Identity<BlockBase> redstoneWire();

        @NotNull Feature.Identity<BlockBase> sand();

        @NotNull Feature.Identity<BlockBase> sandstone();

        @NotNull Feature.Identity<BlockBase> sandstoneSlab();

        @NotNull Feature.Identity<BlockBase> shortGrass();

        @NotNull Feature.Identity<BlockBase> smoothStoneSlab();

        @NotNull Feature.Identity<BlockBase> snow();

        @NotNull Feature.Identity<BlockBase> snowBlock();

        @NotNull Feature.Identity<BlockBase> soulSand();

        @NotNull Feature.Identity<BlockBase> spawner();

        @NotNull Feature.Identity<BlockBase> sponge();

        @NotNull Feature.Identity<BlockBase> stickyPiston();

        @NotNull Feature.Identity<BlockBase> stone();

        @NotNull Feature.Identity<BlockBase> stoneBrickSlab();

        @NotNull Feature.Identity<BlockBase> stoneBrickStairs();

        @NotNull Feature.Identity<BlockBase> stoneBricks();

        @NotNull Feature.Identity<BlockBase> stoneButton();

        @NotNull Feature.Identity<BlockBase> stonePressurePlate();

        @NotNull Feature.Identity<BlockBase> sugarCane();

        @NotNull Feature.Identity<BlockBase> tnt();

        @NotNull Feature.Identity<BlockBase> torch();

        @NotNull Feature.Identity<BlockBase> vine();

        @NotNull Feature.Identity<BlockBase> water();

        @NotNull Feature.Identity<BlockBase> wheat();

        @NotNull Feature.Identity<BlockBase> whiteWool();

        @NotNull Feature.Identity<BlockBase> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface Items {

        @NotNull Feature.Identity<ItemBase> apple();

        @NotNull Feature.Identity<ItemBase> arrow();

        @NotNull Feature.Identity<ItemBase> bedrock();

        @NotNull Feature.Identity<ItemBase> beef();

        @NotNull Feature.Identity<ItemBase> blackWool();

        @NotNull Feature.Identity<ItemBase> blazePowder();

        @NotNull Feature.Identity<ItemBase> blazeRod();

        @NotNull Feature.Identity<ItemBase> blueWool();

        @NotNull Feature.Identity<ItemBase> bone();

        @NotNull Feature.Identity<ItemBase> boneMeal();

        @NotNull Feature.Identity<ItemBase> book();

        @NotNull Feature.Identity<ItemBase> bookshelf();

        @NotNull Feature.Identity<ItemBase> bow();

        @NotNull Feature.Identity<ItemBase> bowl();

        @NotNull Feature.Identity<ItemBase> bread();

        @NotNull Feature.Identity<ItemBase> brewingStand();

        @NotNull Feature.Identity<ItemBase> brick();

        @NotNull Feature.Identity<ItemBase> brickSlab();

        @NotNull Feature.Identity<ItemBase> brickStairs();

        @NotNull Feature.Identity<ItemBase> bricks();

        @NotNull Feature.Identity<ItemBase> brownMushroom();

        @NotNull Feature.Identity<ItemBase> brownMushroomBlock();

        @NotNull Feature.Identity<ItemBase> brownWool();

        @NotNull Feature.Identity<ItemBase> bucket();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cake();

        @NotNull Feature.Identity<ItemBase> carvedPumpkin();

        @NotNull Feature.Identity<ItemBase> cauldron();

        @NotNull Feature.Identity<ItemBase> chainmailBoots();

        @NotNull Feature.Identity<ItemBase> chainmailChestplate();

        @NotNull Feature.Identity<ItemBase> chainmailHelmet();

        @NotNull Feature.Identity<ItemBase> chainmailLeggings();

        @NotNull Feature.Identity<ItemBase> charcoal();

        @NotNull Feature.Identity<ItemBase> chest();

        @NotNull Feature.Identity<ItemBase> chestMinecart();

        @NotNull Feature.Identity<ItemBase> chicken();

        @NotNull Feature.Identity<ItemBase> clay();

        @NotNull Feature.Identity<ItemBase> clayBall();

        @NotNull Feature.Identity<ItemBase> clock();

        @NotNull Feature.Identity<ItemBase> coal();

        @NotNull Feature.Identity<ItemBase> coalOre();

        @NotNull Feature.Identity<ItemBase> cobblestone();

        @NotNull Feature.Identity<ItemBase> cobblestoneSlab();

        @NotNull Feature.Identity<ItemBase> cobblestoneStairs();

        @NotNull Feature.Identity<ItemBase> cobweb();

        @NotNull Feature.Identity<ItemBase> cocoaBeans();

        @NotNull Feature.Identity<ItemBase> cod();

        @NotNull Feature.Identity<ItemBase> compass();

        @NotNull Feature.Identity<ItemBase> cookedBeef();

        @NotNull Feature.Identity<ItemBase> cookedChicken();

        @NotNull Feature.Identity<ItemBase> cookedCod();

        @NotNull Feature.Identity<ItemBase> cookedPorkchop();

        @NotNull Feature.Identity<ItemBase> cookie();

        @NotNull Feature.Identity<ItemBase> craftingTable();

        @NotNull Feature.Identity<ItemBase> cyanDye();

        @NotNull Feature.Identity<ItemBase> cyanWool();

        @NotNull Feature.Identity<ItemBase> dandelion();

        @NotNull Feature.Identity<ItemBase> deadBush();

        @NotNull Feature.Identity<ItemBase> detectorRail();

        @NotNull Feature.Identity<ItemBase> diamond();

        @NotNull Feature.Identity<ItemBase> diamondAxe();

        @NotNull Feature.Identity<ItemBase> diamondBlock();

        @NotNull Feature.Identity<ItemBase> diamondBoots();

        @NotNull Feature.Identity<ItemBase> diamondChestplate();

        @NotNull Feature.Identity<ItemBase> diamondHelmet();

        @NotNull Feature.Identity<ItemBase> diamondHoe();

        @NotNull Feature.Identity<ItemBase> diamondLeggings();

        @NotNull Feature.Identity<ItemBase> diamondOre();

        @NotNull Feature.Identity<ItemBase> diamondPickaxe();

        @NotNull Feature.Identity<ItemBase> diamondShovel();

        @NotNull Feature.Identity<ItemBase> diamondSword();

        @NotNull Feature.Identity<ItemBase> dirt();

        @NotNull Feature.Identity<ItemBase> dispenser();

        @NotNull Feature.Identity<ItemBase> dragonEgg();

        @NotNull Feature.Identity<ItemBase> egg();

        @NotNull Feature.Identity<ItemBase> enchantingTable();

        @NotNull Feature.Identity<ItemBase> endStone();

        @NotNull Feature.Identity<ItemBase> enderEye();

        @NotNull Feature.Identity<ItemBase> enderPearl();

        @NotNull Feature.Identity<ItemBase> farmland();

        @NotNull Feature.Identity<ItemBase> feather();

        @NotNull Feature.Identity<ItemBase> fermentedSpiderEye();

        @NotNull Feature.Identity<ItemBase> fern();

        @NotNull Feature.Identity<ItemBase> filledMap();

        @NotNull Feature.Identity<ItemBase> fishingRod();

        @NotNull Feature.Identity<ItemBase> flint();

        @NotNull Feature.Identity<ItemBase> flintAndSteel();

        @NotNull Feature.Identity<ItemBase> furnace();

        @NotNull Feature.Identity<ItemBase> furnaceMinecart();

        @NotNull Feature.Identity<ItemBase> ghastTear();

        @NotNull Feature.Identity<ItemBase> glass();

        @NotNull Feature.Identity<ItemBase> glassBottle();

        @NotNull Feature.Identity<ItemBase> glassPane();

        @NotNull Feature.Identity<ItemBase> glisteringMelonSlice();

        @NotNull Feature.Identity<ItemBase> glowstone();

        @NotNull Feature.Identity<ItemBase> glowstoneDust();

        @NotNull Feature.Identity<ItemBase> goldBlock();

        @NotNull Feature.Identity<ItemBase> goldIngot();

        @NotNull Feature.Identity<ItemBase> goldNugget();

        @NotNull Feature.Identity<ItemBase> goldOre();

        @NotNull Feature.Identity<ItemBase> goldenApple();

        @NotNull Feature.Identity<ItemBase> goldenAxe();

        @NotNull Feature.Identity<ItemBase> goldenBoots();

        @NotNull Feature.Identity<ItemBase> goldenChestplate();

        @NotNull Feature.Identity<ItemBase> goldenHelmet();

        @NotNull Feature.Identity<ItemBase> goldenHoe();

        @NotNull Feature.Identity<ItemBase> goldenLeggings();

        @NotNull Feature.Identity<ItemBase> goldenPickaxe();

        @NotNull Feature.Identity<ItemBase> goldenShovel();

        @NotNull Feature.Identity<ItemBase> goldenSword();

        @NotNull Feature.Identity<ItemBase> grassBlock();

        @NotNull Feature.Identity<ItemBase> gravel();

        @NotNull Feature.Identity<ItemBase> grayDye();

        @NotNull Feature.Identity<ItemBase> grayWool();

        @NotNull Feature.Identity<ItemBase> greenDye();

        @NotNull Feature.Identity<ItemBase> greenWool();

        @NotNull Feature.Identity<ItemBase> gunpowder();

        @NotNull Feature.Identity<ItemBase> ice();

        @NotNull Feature.Identity<ItemBase> inkSac();

        @NotNull Feature.Identity<ItemBase> ironAxe();

        @NotNull Feature.Identity<ItemBase> ironBars();

        @NotNull Feature.Identity<ItemBase> ironBlock();

        @NotNull Feature.Identity<ItemBase> ironBoots();

        @NotNull Feature.Identity<ItemBase> ironChestplate();

        @NotNull Feature.Identity<ItemBase> ironDoor();

        @NotNull Feature.Identity<ItemBase> ironHelmet();

        @NotNull Feature.Identity<ItemBase> ironHoe();

        @NotNull Feature.Identity<ItemBase> ironIngot();

        @NotNull Feature.Identity<ItemBase> ironLeggings();

        @NotNull Feature.Identity<ItemBase> ironOre();

        @NotNull Feature.Identity<ItemBase> ironPickaxe();

        @NotNull Feature.Identity<ItemBase> ironShovel();

        @NotNull Feature.Identity<ItemBase> ironSword();

        @NotNull Feature.Identity<ItemBase> jackOLantern();

        @NotNull Feature.Identity<ItemBase> jukebox();

        @NotNull Feature.Identity<ItemBase> ladder();

        @NotNull Feature.Identity<ItemBase> lapisBlock();

        @NotNull Feature.Identity<ItemBase> lapisLazuli();

        @NotNull Feature.Identity<ItemBase> lapisOre();

        @NotNull Feature.Identity<ItemBase> lavaBucket();

        @NotNull Feature.Identity<ItemBase> leather();

        @NotNull Feature.Identity<ItemBase> leatherBoots();

        @NotNull Feature.Identity<ItemBase> leatherChestplate();

        @NotNull Feature.Identity<ItemBase> leatherHelmet();

        @NotNull Feature.Identity<ItemBase> leatherLeggings();

        @NotNull Feature.Identity<ItemBase> lever();

        @NotNull Feature.Identity<ItemBase> lightBlueDye();

        @NotNull Feature.Identity<ItemBase> lightBlueWool();

        @NotNull Feature.Identity<ItemBase> lightGrayDye();

        @NotNull Feature.Identity<ItemBase> lightGrayWool();

        @NotNull Feature.Identity<ItemBase> lilyPad();

        @NotNull Feature.Identity<ItemBase> limeDye();

        @NotNull Feature.Identity<ItemBase> limeWool();

        @NotNull Feature.Identity<ItemBase> magentaDye();

        @NotNull Feature.Identity<ItemBase> magentaWool();

        @NotNull Feature.Identity<ItemBase> magmaCream();

        @NotNull Feature.Identity<ItemBase> melon();

        @NotNull Feature.Identity<ItemBase> melonSeeds();

        @NotNull Feature.Identity<ItemBase> melonSlice();

        @NotNull Feature.Identity<ItemBase> milkBucket();

        @NotNull Feature.Identity<ItemBase> minecart();

        @NotNull Feature.Identity<ItemBase> mossyCobblestone();

        @NotNull Feature.Identity<ItemBase> mushroomStew();

        @NotNull Feature.Identity<ItemBase> musicDisc11();

        @NotNull Feature.Identity<ItemBase> musicDisc13();

        @NotNull Feature.Identity<ItemBase> musicDiscBlocks();

        @NotNull Feature.Identity<ItemBase> musicDiscCat();

        @NotNull Feature.Identity<ItemBase> musicDiscChirp();

        @NotNull Feature.Identity<ItemBase> musicDiscFar();

        @NotNull Feature.Identity<ItemBase> musicDiscMall();

        @NotNull Feature.Identity<ItemBase> musicDiscMellohi();

        @NotNull Feature.Identity<ItemBase> musicDiscStal();

        @NotNull Feature.Identity<ItemBase> musicDiscStrad();

        @NotNull Feature.Identity<ItemBase> musicDiscWard();

        @NotNull Feature.Identity<ItemBase> mycelium();

        @NotNull Feature.Identity<ItemBase> netherBrickFence();

        @NotNull Feature.Identity<ItemBase> netherBrickStairs();

        @NotNull Feature.Identity<ItemBase> netherBricks();

        @NotNull Feature.Identity<ItemBase> netherWart();

        @NotNull Feature.Identity<ItemBase> netherrack();

        @NotNull Feature.Identity<ItemBase> noteBlock();

        @NotNull Feature.Identity<ItemBase> oakBoat();

        @NotNull Feature.Identity<ItemBase> oakDoor();

        @NotNull Feature.Identity<ItemBase> oakFence();

        @NotNull Feature.Identity<ItemBase> oakFenceGate();

        @NotNull Feature.Identity<ItemBase> oakLeaves();

        @NotNull Feature.Identity<ItemBase> oakLog();

        @NotNull Feature.Identity<ItemBase> oakPlanks();

        @NotNull Feature.Identity<ItemBase> oakPressurePlate();

        @NotNull Feature.Identity<ItemBase> oakSapling();

        @NotNull Feature.Identity<ItemBase> oakSign();

        @NotNull Feature.Identity<ItemBase> oakStairs();

        @NotNull Feature.Identity<ItemBase> oakTrapdoor();

        @NotNull Feature.Identity<ItemBase> obsidian();

        @NotNull Feature.Identity<ItemBase> orangeDye();

        @NotNull Feature.Identity<ItemBase> orangeWool();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> paper();

        @NotNull Feature.Identity<ItemBase> petrifiedOakSlab();

        @NotNull Feature.Identity<ItemBase> pinkDye();

        @NotNull Feature.Identity<ItemBase> pinkWool();

        @NotNull Feature.Identity<ItemBase> piston();

        @NotNull Feature.Identity<ItemBase> poppy();

        @NotNull Feature.Identity<ItemBase> porkchop();

        @NotNull Feature.Identity<ItemBase> potion();

        @NotNull Feature.Identity<ItemBase> poweredRail();

        @NotNull Feature.Identity<ItemBase> pumpkinSeeds();

        @NotNull Feature.Identity<ItemBase> purpleDye();

        @NotNull Feature.Identity<ItemBase> purpleWool();

        @NotNull Feature.Identity<ItemBase> rail();

        @NotNull Feature.Identity<ItemBase> redBed();

        @NotNull Feature.Identity<ItemBase> redDye();

        @NotNull Feature.Identity<ItemBase> redMushroom();

        @NotNull Feature.Identity<ItemBase> redMushroomBlock();

        @NotNull Feature.Identity<ItemBase> redWool();

        @NotNull Feature.Identity<ItemBase> redstone();

        @NotNull Feature.Identity<ItemBase> redstoneOre();

        @NotNull Feature.Identity<ItemBase> redstoneTorch();

        @NotNull Feature.Identity<ItemBase> repeater();

        @NotNull Feature.Identity<ItemBase> rottenFlesh();

        @NotNull Feature.Identity<ItemBase> saddle();

        @NotNull Feature.Identity<ItemBase> sand();

        @NotNull Feature.Identity<ItemBase> sandstone();

        @NotNull Feature.Identity<ItemBase> sandstoneSlab();

        @NotNull Feature.Identity<ItemBase> shears();

        @NotNull Feature.Identity<ItemBase> shortGrass();

        @NotNull Feature.Identity<ItemBase> slimeBall();

        @NotNull Feature.Identity<ItemBase> smoothStoneSlab();

        @NotNull Feature.Identity<ItemBase> snow();

        @NotNull Feature.Identity<ItemBase> snowBlock();

        @NotNull Feature.Identity<ItemBase> snowball();

        @NotNull Feature.Identity<ItemBase> soulSand();

        @NotNull Feature.Identity<ItemBase> spawner();

        @NotNull Feature.Identity<ItemBase> spiderEye();

        @NotNull Feature.Identity<ItemBase> sponge();

        @NotNull Feature.Identity<ItemBase> stick();

        @NotNull Feature.Identity<ItemBase> stickyPiston();

        @NotNull Feature.Identity<ItemBase> stone();

        @NotNull Feature.Identity<ItemBase> stoneAxe();

        @NotNull Feature.Identity<ItemBase> stoneBrickSlab();

        @NotNull Feature.Identity<ItemBase> stoneBrickStairs();

        @NotNull Feature.Identity<ItemBase> stoneBricks();

        @NotNull Feature.Identity<ItemBase> stoneButton();

        @NotNull Feature.Identity<ItemBase> stoneHoe();

        @NotNull Feature.Identity<ItemBase> stonePickaxe();

        @NotNull Feature.Identity<ItemBase> stonePressurePlate();

        @NotNull Feature.Identity<ItemBase> stoneShovel();

        @NotNull Feature.Identity<ItemBase> stoneSword();

        @NotNull Feature.Identity<ItemBase> string();

        @NotNull Feature.Identity<ItemBase> sugar();

        @NotNull Feature.Identity<ItemBase> sugarCane();

        @NotNull Feature.Identity<ItemBase> tnt();

        @NotNull Feature.Identity<ItemBase> torch();

        @NotNull Feature.Identity<ItemBase> vine();

        @NotNull Feature.Identity<ItemBase> waterBucket();

        @NotNull Feature.Identity<ItemBase> wheat();

        @NotNull Feature.Identity<ItemBase> wheatSeeds();

        @NotNull Feature.Identity<ItemBase> whiteWool();

        @NotNull Feature.Identity<ItemBase> woodenAxe();

        @NotNull Feature.Identity<ItemBase> woodenHoe();

        @NotNull Feature.Identity<ItemBase> woodenPickaxe();

        @NotNull Feature.Identity<ItemBase> woodenShovel();

        @NotNull Feature.Identity<ItemBase> woodenSword();

        @NotNull Feature.Identity<ItemBase> yellowDye();

        @NotNull Feature.Identity<ItemBase> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface Fluids {

        @NotNull Feature.Identity<FluidBase> flowingLava();

        @NotNull Feature.Identity<FluidBase> flowingWater();

        @NotNull Feature.Identity<FluidBase> lava();

        @NotNull Feature.Identity<FluidBase> water();

    }

    @ApiStatus.NonExtendable
    interface ItemCategories {}

    @ApiStatus.NonExtendable
    interface Entities {

        @NotNull Feature.Identity<EntityBase> arrow();

        @NotNull Feature.Identity<EntityBase> blaze();

        @NotNull Feature.Identity<EntityBase> boat();

        @NotNull Feature.Identity<EntityBase> caveSpider();

        @NotNull Feature.Identity<EntityBase> chicken();

        @NotNull Feature.Identity<EntityBase> cow();

        @NotNull Feature.Identity<EntityBase> creeper();

        @NotNull Feature.Identity<EntityBase> endCrystal();

        @NotNull Feature.Identity<EntityBase> enderDragon();

        @NotNull Feature.Identity<EntityBase> enderPearl();

        @NotNull Feature.Identity<EntityBase> enderman();

        @NotNull Feature.Identity<EntityBase> experienceOrb();

        @NotNull Feature.Identity<EntityBase> eyeOfEnder();

        @NotNull Feature.Identity<EntityBase> fallingBlock();

        @NotNull Feature.Identity<EntityBase> fireball();

        @NotNull Feature.Identity<EntityBase> ghast();

        @NotNull Feature.Identity<EntityBase> giant();

        @NotNull Feature.Identity<EntityBase> item();

        @NotNull Feature.Identity<EntityBase> magmaCube();

        @NotNull Feature.Identity<EntityBase> minecart();

        @NotNull Feature.Identity<EntityBase> mooshroom();

        @NotNull Feature.Identity<EntityBase> painting();

        @NotNull Feature.Identity<EntityBase> pig();

        @NotNull Feature.Identity<EntityBase> sheep();

        @NotNull Feature.Identity<EntityBase> silverfish();

        @NotNull Feature.Identity<EntityBase> skeleton();

        @NotNull Feature.Identity<EntityBase> slime();

        @NotNull Feature.Identity<EntityBase> smallFireball();

        @NotNull Feature.Identity<EntityBase> snowGolem();

        @NotNull Feature.Identity<EntityBase> snowball();

        @NotNull Feature.Identity<EntityBase> spider();

        @NotNull Feature.Identity<EntityBase> squid();

        @NotNull Feature.Identity<EntityBase> tnt();

        @NotNull Feature.Identity<EntityBase> villager();

        @NotNull Feature.Identity<EntityBase> wolf();

        @NotNull Feature.Identity<EntityBase> zombie();

        @NotNull Feature.Identity<EntityBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface SoundsAmbient {

        @NotNull Feature.Identity<SoundBase> cave();

    }

    @ApiStatus.NonExtendable
    interface SoundsBlock {

        @NotNull Feature.Identity<SoundBase> chestClose();

        @NotNull Feature.Identity<SoundBase> chestOpen();

        @NotNull Feature.Identity<SoundBase> fireAmbient();

        @NotNull Feature.Identity<SoundBase> glassBreak();

        @NotNull Feature.Identity<SoundBase> grassStep();

        @NotNull Feature.Identity<SoundBase> gravelStep();

        @NotNull Feature.Identity<SoundBase> lavaExtinguish();

        @NotNull Feature.Identity<SoundBase> pistonContract();

        @NotNull Feature.Identity<SoundBase> pistonExtend();

        @NotNull Feature.Identity<SoundBase> portalAmbient();

        @NotNull Feature.Identity<SoundBase> portalTravel();

        @NotNull Feature.Identity<SoundBase> portalTrigger();

        @NotNull Feature.Identity<SoundBase> stoneStep();

        @NotNull Feature.Identity<SoundBase> waterAmbient();

        @NotNull Feature.Identity<SoundBase> woodStep();

        @NotNull Feature.Identity<SoundBase> woodenDoorClose();

        @NotNull Feature.Identity<SoundBase> woodenDoorOpen();

        @NotNull Feature.Identity<SoundBase> woolStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity {

        @NotNull Feature.Identity<SoundBase> arrowHit();

        @NotNull Feature.Identity<SoundBase> arrowShoot();

        @NotNull Feature.Identity<SoundBase> blazeAmbient();

        @NotNull Feature.Identity<SoundBase> blazeDeath();

        @NotNull Feature.Identity<SoundBase> blazeHurt();

        @NotNull Feature.Identity<SoundBase> chickenAmbient();

        @NotNull Feature.Identity<SoundBase> chickenEgg();

        @NotNull Feature.Identity<SoundBase> chickenHurt();

        @NotNull Feature.Identity<SoundBase> cowAmbient();

        @NotNull Feature.Identity<SoundBase> cowHurt();

        @NotNull Feature.Identity<SoundBase> creeperDeath();

        @NotNull Feature.Identity<SoundBase> creeperHurt();

        @NotNull Feature.Identity<SoundBase> creeperPrimed();

        @NotNull Feature.Identity<SoundBase> endermanAmbient();

        @NotNull Feature.Identity<SoundBase> endermanDeath();

        @NotNull Feature.Identity<SoundBase> endermanHurt();

        @NotNull Feature.Identity<SoundBase> endermanTeleport();

        @NotNull Feature.Identity<SoundBase> experienceOrbPickup();

        @NotNull Feature.Identity<SoundBase> genericBigFall();

        @NotNull Feature.Identity<SoundBase> genericDrink();

        @NotNull Feature.Identity<SoundBase> genericEat();

        @NotNull Feature.Identity<SoundBase> genericExplode();

        @NotNull Feature.Identity<SoundBase> genericHurt();

        @NotNull Feature.Identity<SoundBase> genericSmallFall();

        @NotNull Feature.Identity<SoundBase> genericSplash();

        @NotNull Feature.Identity<SoundBase> ghastAmbient();

        @NotNull Feature.Identity<SoundBase> ghastDeath();

        @NotNull Feature.Identity<SoundBase> ghastHurt();

        @NotNull Feature.Identity<SoundBase> ghastShoot();

        @NotNull Feature.Identity<SoundBase> ghastWarn();

        @NotNull Feature.Identity<SoundBase> itemBreak();

        @NotNull Feature.Identity<SoundBase> itemPickup();

        @NotNull Feature.Identity<SoundBase> lightningBoltThunder();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquish();

        @NotNull Feature.Identity<SoundBase> magmaCubeSquishSmall();

        @NotNull Feature.Identity<SoundBase> pigAmbient();

        @NotNull Feature.Identity<SoundBase> pigDeath();

        @NotNull Feature.Identity<SoundBase> playerBurp();

        @NotNull Feature.Identity<SoundBase> sheepAmbient();

        @NotNull Feature.Identity<SoundBase> silverfishAmbient();

        @NotNull Feature.Identity<SoundBase> silverfishDeath();

        @NotNull Feature.Identity<SoundBase> silverfishHurt();

        @NotNull Feature.Identity<SoundBase> silverfishStep();

        @NotNull Feature.Identity<SoundBase> skeletonAmbient();

        @NotNull Feature.Identity<SoundBase> skeletonHurt();

        @NotNull Feature.Identity<SoundBase> slimeAttack();

        @NotNull Feature.Identity<SoundBase> slimeSquish();

        @NotNull Feature.Identity<SoundBase> spiderAmbient();

        @NotNull Feature.Identity<SoundBase> spiderDeath();

        @NotNull Feature.Identity<SoundBase> wolfAmbient();

        @NotNull Feature.Identity<SoundBase> wolfDeath();

        @NotNull Feature.Identity<SoundBase> wolfGrowl();

        @NotNull Feature.Identity<SoundBase> wolfHurt();

        @NotNull Feature.Identity<SoundBase> wolfPant();

        @NotNull Feature.Identity<SoundBase> wolfShake();

        @NotNull Feature.Identity<SoundBase> wolfWhine();

        @NotNull Feature.Identity<SoundBase> zombieAmbient();

        @NotNull Feature.Identity<SoundBase> zombieDeath();

        @NotNull Feature.Identity<SoundBase> zombieHurt();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> zombifiedPiglinHurt();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem {

        @NotNull Feature.Identity<SoundBase> flintandsteelUse();

    }

    @ApiStatus.NonExtendable
    interface SoundsUi {

        @NotNull Feature.Identity<SoundBase> buttonClick();

    }

    @ApiStatus.NonExtendable
    interface SoundsWeather {

        @NotNull Feature.Identity<SoundBase> rain();

    }

    @ApiStatus.NonExtendable
    interface Particles {

        @NotNull Feature.Identity<ParticleBase> bubble();

        @NotNull Feature.Identity<ParticleBase> cloud();

        @NotNull Feature.Identity<ParticleBase> crit();

        @NotNull Feature.Identity<ParticleBase> drippingLava();

        @NotNull Feature.Identity<ParticleBase> drippingWater();

        @NotNull Feature.Identity<ParticleBase> dust();

        @NotNull Feature.Identity<ParticleBase> effect();

        @NotNull Feature.Identity<ParticleBase> enchant();

        @NotNull Feature.Identity<ParticleBase> enchantedHit();

        @NotNull Feature.Identity<ParticleBase> entityEffect();

        @NotNull Feature.Identity<ParticleBase> explosion();

        @NotNull Feature.Identity<ParticleBase> explosionEmitter();

        @NotNull Feature.Identity<ParticleBase> flame();

        @NotNull Feature.Identity<ParticleBase> heart();

        @NotNull Feature.Identity<ParticleBase> instantEffect();

        @NotNull Feature.Identity<ParticleBase> itemSlime();

        @NotNull Feature.Identity<ParticleBase> itemSnowball();

        @NotNull Feature.Identity<ParticleBase> largeSmoke();

        @NotNull Feature.Identity<ParticleBase> lava();

        @NotNull Feature.Identity<ParticleBase> mycelium();

        @NotNull Feature.Identity<ParticleBase> note();

        @NotNull Feature.Identity<ParticleBase> poof();

        @NotNull Feature.Identity<ParticleBase> portal();

        @NotNull Feature.Identity<ParticleBase> smoke();

        @NotNull Feature.Identity<ParticleBase> splash();

        @NotNull Feature.Identity<ParticleBase> underwater();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock {

        @NotNull Feature.Identity<LootBase> blackWool();

        @NotNull Feature.Identity<LootBase> blueWool();

        @NotNull Feature.Identity<LootBase> bookshelf();

        @NotNull Feature.Identity<LootBase> brickSlab();

        @NotNull Feature.Identity<LootBase> brickStairs();

        @NotNull Feature.Identity<LootBase> bricks();

        @NotNull Feature.Identity<LootBase> brownMushroom();

        @NotNull Feature.Identity<LootBase> brownMushroomBlock();

        @NotNull Feature.Identity<LootBase> brownWool();

        @NotNull Feature.Identity<LootBase> cactus();

        @NotNull Feature.Identity<LootBase> cake();

        @NotNull Feature.Identity<LootBase> carvedPumpkin();

        @NotNull Feature.Identity<LootBase> cauldron();

        @NotNull Feature.Identity<LootBase> chest();

        @NotNull Feature.Identity<LootBase> clay();

        @NotNull Feature.Identity<LootBase> coalOre();

        @NotNull Feature.Identity<LootBase> cobblestone();

        @NotNull Feature.Identity<LootBase> cobblestoneSlab();

        @NotNull Feature.Identity<LootBase> cobblestoneStairs();

        @NotNull Feature.Identity<LootBase> cobweb();

        @NotNull Feature.Identity<LootBase> craftingTable();

        @NotNull Feature.Identity<LootBase> cyanWool();

        @NotNull Feature.Identity<LootBase> dandelion();

        @NotNull Feature.Identity<LootBase> deadBush();

        @NotNull Feature.Identity<LootBase> detectorRail();

        @NotNull Feature.Identity<LootBase> diamondBlock();

        @NotNull Feature.Identity<LootBase> diamondOre();

        @NotNull Feature.Identity<LootBase> dirt();

        @NotNull Feature.Identity<LootBase> dispenser();

        @NotNull Feature.Identity<LootBase> dragonEgg();

        @NotNull Feature.Identity<LootBase> enchantingTable();

        @NotNull Feature.Identity<LootBase> endStone();

        @NotNull Feature.Identity<LootBase> farmland();

        @NotNull Feature.Identity<LootBase> fern();

        @NotNull Feature.Identity<LootBase> fire();

        @NotNull Feature.Identity<LootBase> furnace();

        @NotNull Feature.Identity<LootBase> glass();

        @NotNull Feature.Identity<LootBase> glassPane();

        @NotNull Feature.Identity<LootBase> glowstone();

        @NotNull Feature.Identity<LootBase> goldBlock();

        @NotNull Feature.Identity<LootBase> goldOre();

        @NotNull Feature.Identity<LootBase> grassBlock();

        @NotNull Feature.Identity<LootBase> gravel();

        @NotNull Feature.Identity<LootBase> grayWool();

        @NotNull Feature.Identity<LootBase> greenWool();

        @NotNull Feature.Identity<LootBase> ice();

        @NotNull Feature.Identity<LootBase> ironBars();

        @NotNull Feature.Identity<LootBase> ironBlock();

        @NotNull Feature.Identity<LootBase> ironDoor();

        @NotNull Feature.Identity<LootBase> ironOre();

        @NotNull Feature.Identity<LootBase> jackOLantern();

        @NotNull Feature.Identity<LootBase> jukebox();

        @NotNull Feature.Identity<LootBase> ladder();

        @NotNull Feature.Identity<LootBase> lapisBlock();

        @NotNull Feature.Identity<LootBase> lapisOre();

        @NotNull Feature.Identity<LootBase> lever();

        @NotNull Feature.Identity<LootBase> lightBlueWool();

        @NotNull Feature.Identity<LootBase> lightGrayWool();

        @NotNull Feature.Identity<LootBase> lilyPad();

        @NotNull Feature.Identity<LootBase> limeWool();

        @NotNull Feature.Identity<LootBase> magentaWool();

        @NotNull Feature.Identity<LootBase> melon();

        @NotNull Feature.Identity<LootBase> mossyCobblestone();

        @NotNull Feature.Identity<LootBase> mycelium();

        @NotNull Feature.Identity<LootBase> netherBrickFence();

        @NotNull Feature.Identity<LootBase> netherBrickStairs();

        @NotNull Feature.Identity<LootBase> netherBricks();

        @NotNull Feature.Identity<LootBase> netherPortal();

        @NotNull Feature.Identity<LootBase> netherWart();

        @NotNull Feature.Identity<LootBase> netherrack();

        @NotNull Feature.Identity<LootBase> noteBlock();

        @NotNull Feature.Identity<LootBase> oakDoor();

        @NotNull Feature.Identity<LootBase> oakFence();

        @NotNull Feature.Identity<LootBase> oakFenceGate();

        @NotNull Feature.Identity<LootBase> oakLeaves();

        @NotNull Feature.Identity<LootBase> oakLog();

        @NotNull Feature.Identity<LootBase> oakPlanks();

        @NotNull Feature.Identity<LootBase> oakPressurePlate();

        @NotNull Feature.Identity<LootBase> oakSapling();

        @NotNull Feature.Identity<LootBase> oakSign();

        @NotNull Feature.Identity<LootBase> oakStairs();

        @NotNull Feature.Identity<LootBase> oakTrapdoor();

        @NotNull Feature.Identity<LootBase> obsidian();

        @NotNull Feature.Identity<LootBase> orangeWool();

        @NotNull Feature.Identity<LootBase> petrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> pinkWool();

        @NotNull Feature.Identity<LootBase> piston();

        @NotNull Feature.Identity<LootBase> poppy();

        @NotNull Feature.Identity<LootBase> poweredRail();

        @NotNull Feature.Identity<LootBase> purpleWool();

        @NotNull Feature.Identity<LootBase> rail();

        @NotNull Feature.Identity<LootBase> redBed();

        @NotNull Feature.Identity<LootBase> redMushroom();

        @NotNull Feature.Identity<LootBase> redMushroomBlock();

        @NotNull Feature.Identity<LootBase> redWool();

        @NotNull Feature.Identity<LootBase> redstoneOre();

        @NotNull Feature.Identity<LootBase> redstoneTorch();

        @NotNull Feature.Identity<LootBase> redstoneWire();

        @NotNull Feature.Identity<LootBase> sand();

        @NotNull Feature.Identity<LootBase> sandstone();

        @NotNull Feature.Identity<LootBase> sandstoneSlab();

        @NotNull Feature.Identity<LootBase> shortGrass();

        @NotNull Feature.Identity<LootBase> smoothStoneSlab();

        @NotNull Feature.Identity<LootBase> snow();

        @NotNull Feature.Identity<LootBase> snowBlock();

        @NotNull Feature.Identity<LootBase> soulSand();

        @NotNull Feature.Identity<LootBase> spawner();

        @NotNull Feature.Identity<LootBase> sponge();

        @NotNull Feature.Identity<LootBase> stickyPiston();

        @NotNull Feature.Identity<LootBase> stone();

        @NotNull Feature.Identity<LootBase> stoneBrickSlab();

        @NotNull Feature.Identity<LootBase> stoneBrickStairs();

        @NotNull Feature.Identity<LootBase> stoneBricks();

        @NotNull Feature.Identity<LootBase> stoneButton();

        @NotNull Feature.Identity<LootBase> stonePressurePlate();

        @NotNull Feature.Identity<LootBase> sugarCane();

        @NotNull Feature.Identity<LootBase> tnt();

        @NotNull Feature.Identity<LootBase> torch();

        @NotNull Feature.Identity<LootBase> vine();

        @NotNull Feature.Identity<LootBase> wheat();

        @NotNull Feature.Identity<LootBase> whiteWool();

        @NotNull Feature.Identity<LootBase> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface LootsChest {

        @NotNull Feature.Identity<LootBase> abandonedMineshaft();

        @NotNull Feature.Identity<LootBase> simpleDungeon();

        @NotNull Feature.Identity<LootBase> strongholdCorridor();

        @NotNull Feature.Identity<LootBase> strongholdCrossing();

        @NotNull Feature.Identity<LootBase> strongholdLibrary();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity {

        @NotNull Feature.Identity<LootBase> blaze();

        @NotNull Feature.Identity<LootBase> caveSpider();

        @NotNull Feature.Identity<LootBase> chicken();

        @NotNull Feature.Identity<LootBase> cow();

        @NotNull Feature.Identity<LootBase> creeper();

        @NotNull Feature.Identity<LootBase> enderDragon();

        @NotNull Feature.Identity<LootBase> enderman();

        @NotNull Feature.Identity<LootBase> ghast();

        @NotNull Feature.Identity<LootBase> giant();

        @NotNull Feature.Identity<LootBase> magmaCube();

        @NotNull Feature.Identity<LootBase> mooshroom();

        @NotNull Feature.Identity<LootBase> pig();

        @NotNull Feature.Identity<LootBase> sheep();

        @NotNull Feature.Identity<LootBase> silverfish();

        @NotNull Feature.Identity<LootBase> skeleton();

        @NotNull Feature.Identity<LootBase> slime();

        @NotNull Feature.Identity<LootBase> snowGolem();

        @NotNull Feature.Identity<LootBase> spider();

        @NotNull Feature.Identity<LootBase> squid();

        @NotNull Feature.Identity<LootBase> villager();

        @NotNull Feature.Identity<LootBase> wolf();

        @NotNull Feature.Identity<LootBase> zombie();

        @NotNull Feature.Identity<LootBase> zombifiedPiglin();

    }

    @ApiStatus.NonExtendable
    interface Biomes {

        @NotNull Feature.Identity<BiomeBase> desert();

        @NotNull Feature.Identity<BiomeBase> forest();

        @NotNull Feature.Identity<BiomeBase> frozenOcean();

        @NotNull Feature.Identity<BiomeBase> frozenRiver();

        @NotNull Feature.Identity<BiomeBase> mushroomFields();

        @NotNull Feature.Identity<BiomeBase> netherWastes();

        @NotNull Feature.Identity<BiomeBase> ocean();

        @NotNull Feature.Identity<BiomeBase> plains();

        @NotNull Feature.Identity<BiomeBase> river();

        @NotNull Feature.Identity<BiomeBase> snowyPlains();

        @NotNull Feature.Identity<BiomeBase> swamp();

        @NotNull Feature.Identity<BiomeBase> taiga();

        @NotNull Feature.Identity<BiomeBase> theEnd();

        @NotNull Feature.Identity<BiomeBase> windsweptHills();

    }

    @ApiStatus.NonExtendable
    interface Decorations {

        @NotNull Feature.Identity<DecorationBase> endPlatform();

        @NotNull Feature.Identity<DecorationBase> oreCoalLower();

        @NotNull Feature.Identity<DecorationBase> oreDiamond();

        @NotNull Feature.Identity<DecorationBase> oreGold();

        @NotNull Feature.Identity<DecorationBase> oreIronMiddle();

        @NotNull Feature.Identity<DecorationBase> oreLapis();

        @NotNull Feature.Identity<DecorationBase> oreRedstoneLower();

        @NotNull Feature.Identity<DecorationBase> patchMelonSparse();

        @NotNull Feature.Identity<DecorationBase> treesBirchAndOak();

    }

    @ApiStatus.NonExtendable
    interface Structures {

        @NotNull Feature.Identity<StructureBase> fortress();

        @NotNull Feature.Identity<StructureBase> mineshaft();

        @NotNull Feature.Identity<StructureBase> stronghold();

        @NotNull Feature.Identity<StructureBase> villagePlains();

    }

    @ApiStatus.NonExtendable
    interface Worlds {

        @NotNull Feature.Identity<WorldBase> overworld();

        @NotNull Feature.Identity<WorldBase> theEnd();

        @NotNull Feature.Identity<WorldBase> theNether();

    }

    @ApiStatus.NonExtendable
    interface Commands {

        @NotNull Feature.Identity<CommandBase> ban();

        @NotNull Feature.Identity<CommandBase> banIp();

        @NotNull Feature.Identity<CommandBase> banlist();

        @NotNull Feature.Identity<CommandBase> deop();

        @NotNull Feature.Identity<CommandBase> gamemode();

        @NotNull Feature.Identity<CommandBase> give();

        @NotNull Feature.Identity<CommandBase> help();

        @NotNull Feature.Identity<CommandBase> kick();

        @NotNull Feature.Identity<CommandBase> list();

        @NotNull Feature.Identity<CommandBase> op();

        @NotNull Feature.Identity<CommandBase> pardon();

        @NotNull Feature.Identity<CommandBase> pardonIp();

        @NotNull Feature.Identity<CommandBase> saveAll();

        @NotNull Feature.Identity<CommandBase> saveOff();

        @NotNull Feature.Identity<CommandBase> saveOn();

        @NotNull Feature.Identity<CommandBase> say();

        @NotNull Feature.Identity<CommandBase> stop();

        @NotNull Feature.Identity<CommandBase> tell();

        @NotNull Feature.Identity<CommandBase> time();

        @NotNull Feature.Identity<CommandBase> tp();

        @NotNull Feature.Identity<CommandBase> whitelist();

        @NotNull Feature.Identity<CommandBase> xp();

    }

    @ApiStatus.NonExtendable
    interface Data {}

    @ApiStatus.NonExtendable
    interface Attributes {}

    @ApiStatus.NonExtendable
    interface Shaders {}

    @ApiStatus.NonExtendable
    interface ImagesAchievement {

        @Nullable Resource<Image> bg();

        @Nullable Resource<Image> icons();

    }

    @ApiStatus.NonExtendable
    interface ImagesArmor {

        @Nullable Resource<Image> chain1();

        @Nullable Resource<Image> chain2();

        @Nullable Resource<Image> cloth1();

        @Nullable Resource<Image> cloth2();

        @Nullable Resource<Image> diamond1();

        @Nullable Resource<Image> diamond2();

        @Nullable Resource<Image> gold1();

        @Nullable Resource<Image> gold2();

        @Nullable Resource<Image> iron1();

        @Nullable Resource<Image> iron2();

        @Nullable Resource<Image> power();

    }

    @ApiStatus.NonExtendable
    interface ImagesArt {

        @Nullable Resource<Image> kz();

    }

    @ApiStatus.NonExtendable
    interface ImagesEnvironment {

        @Nullable Resource<Image> clouds();

        @Nullable Resource<Image> lightNormal();

        @Nullable Resource<Image> rain();

        @Nullable Resource<Image> snow();

    }

    @ApiStatus.NonExtendable
    interface ImagesFont {

        @Nullable Resource<Image> alternate();

        @Nullable Resource<Image> standard();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui {

        @Nullable Resource<Image> alchemy();

        @Nullable Resource<Image> allitems();

        @Nullable Resource<Image> background();

        @Nullable Resource<Image> container();

        @Nullable Resource<Image> crafting();

        @Nullable Resource<Image> crashLogo();

        @Nullable Resource<Image> enchant();

        @Nullable Resource<Image> furnace();

        @Nullable Resource<Image> gui();

        @Nullable Resource<Image> icons();

        @Nullable Resource<Image> inventory();

        @Nullable Resource<Image> items();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> slot();

        @Nullable Resource<Image> trap();

        @Nullable Resource<Image> unknownPack();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> arrows();

        @Nullable Resource<Image> boat();

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> cart();

        @Nullable Resource<Image> chest();

        @Nullable Resource<Image> door();

        @Nullable Resource<Image> largechest();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> xporb();

    }

    @ApiStatus.NonExtendable
    interface ImagesMisc {

        @Nullable Resource<Image> dial();

        @Nullable Resource<Image> explosion();

        @Nullable Resource<Image> foliagecolor();

        @Nullable Resource<Image> footprint();

        @Nullable Resource<Image> glint();

        @Nullable Resource<Image> grasscolor();

        @Nullable Resource<Image> mapbg();

        @Nullable Resource<Image> mapicons();

        @Nullable Resource<Image> particlefield();

        @Nullable Resource<Image> pumpkinblur();

        @Nullable Resource<Image> shadow();

        @Nullable Resource<Image> tunnel();

        @Nullable Resource<Image> vignette();

        @Nullable Resource<Image> water();

        @Nullable Resource<Image> watercolor();

    }

    @ApiStatus.NonExtendable
    interface ImagesMob {

        @Nullable Resource<Image> cavespider();

        @Nullable Resource<Image> char_();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> cow();

        @Nullable Resource<Image> creeper();

        @Nullable Resource<Image> enderdragonBeam();

        @Nullable Resource<Image> enderdragonBody();

        @Nullable Resource<Image> enderdragonCrystal();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonEnder();

        @Nullable Resource<Image> enderdragonEnderEyes();

        @Nullable Resource<Image> enderdragonShuffle();

        @Nullable Resource<Image> enderman();

        @Nullable Resource<Image> endermanEyes();

        @Nullable Resource<Image> fire();

        @Nullable Resource<Image> ghast();

        @Nullable Resource<Image> ghastFire();

        @Nullable Resource<Image> lava();

        @Nullable Resource<Image> pig();

        @Nullable Resource<Image> pigman();

        @Nullable Resource<Image> pigzombie();

        @Nullable Resource<Image> redcow();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> sheep();

        @Nullable Resource<Image> sheepFur();

        @Nullable Resource<Image> silverfish();

        @Nullable Resource<Image> skeleton();

        @Nullable Resource<Image> slime();

        @Nullable Resource<Image> snowman();

        @Nullable Resource<Image> spider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squid();

        @Nullable Resource<Image> villager();

        @Nullable Resource<Image> villagerButcher();

        @Nullable Resource<Image> villagerFarmer();

        @Nullable Resource<Image> villagerLibrarian();

        @Nullable Resource<Image> villagerPriest();

        @Nullable Resource<Image> villagerSmith();

        @Nullable Resource<Image> villagerVillager();

        @Nullable Resource<Image> wolf();

        @Nullable Resource<Image> wolfAngry();

        @Nullable Resource<Image> wolfTame();

        @Nullable Resource<Image> zombie();

    }

    @ApiStatus.NonExtendable
    interface ImagesTerrain {

        @Nullable Resource<Image> moon();

        @Nullable Resource<Image> moonPhases();

        @Nullable Resource<Image> sun();

    }

    @ApiStatus.NonExtendable
    interface ImagesTitle {

        @Nullable Resource<Image> bgPanorama0();

        @Nullable Resource<Image> bgPanorama1();

        @Nullable Resource<Image> bgPanorama2();

        @Nullable Resource<Image> bgPanorama3();

        @Nullable Resource<Image> bgPanorama4();

        @Nullable Resource<Image> bgPanorama5();

        @Nullable Resource<Image> black();

        @Nullable Resource<Image> mclogo();

        @Nullable Resource<Image> mojang();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> air();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fire();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> lava();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightGrayWool();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> movingPiston();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrickFence();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherPortal();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakTrapdoor();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pistonHead();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> redstoneWire();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> water();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> boneMeal();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> bricks();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> carvedPumpkin();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> chainmailBoots();

        @Nullable Resource<Model> chainmailChestplate();

        @Nullable Resource<Model> chainmailHelmet();

        @Nullable Resource<Model> chainmailLeggings();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneStairs();

        @Nullable Resource<Model> cobweb();

        @Nullable Resource<Model> cocoaBeans();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> compass();

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> cyanDye();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glisteringMelonSlice();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> grassBlock();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayDye();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenDye();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> inkSac();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> jackOLantern();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisLazuli();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

        @Nullable Resource<Model> leatherChestplate();

        @Nullable Resource<Model> leatherHelmet();

        @Nullable Resource<Model> leatherLeggings();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> lightBlueDye();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightGrayDye();

        @Nullable Resource<Model> lightGrayWool();

        @Nullable Resource<Model> lilyPad();

        @Nullable Resource<Model> limeDye();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> magentaDye();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> melonSlice();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> musicDisc11();

        @Nullable Resource<Model> musicDisc13();

        @Nullable Resource<Model> musicDiscBlocks();

        @Nullable Resource<Model> musicDiscCat();

        @Nullable Resource<Model> musicDiscChirp();

        @Nullable Resource<Model> musicDiscFar();

        @Nullable Resource<Model> musicDiscMall();

        @Nullable Resource<Model> musicDiscMellohi();

        @Nullable Resource<Model> musicDiscStal();

        @Nullable Resource<Model> musicDiscStrad();

        @Nullable Resource<Model> musicDiscWard();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrickFence();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherBricks();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteBlock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakPressurePlate();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSign();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakTrapdoor();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangeDye();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> petrifiedOakSlab();

        @Nullable Resource<Model> pinkDye();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potion();

        @Nullable Resource<Model> poweredRail();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleDye();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> redBed();

        @Nullable Resource<Model> redDye();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> shortGrass();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> smoothStoneSlab();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowBlock();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawner();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneBricks();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sugarCane();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> yellowDye();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface Fonts {

        @Nullable Resource<Font> alt();

        @Nullable Resource<Font> standard();

    }

    @ApiStatus.NonExtendable
    interface Languages {

        @Nullable Resource<Language> enUs();

        @Nullable Resource<Language> statsUs();

    }

    @ApiStatus.NonExtendable
    interface BlockTags {}

    @ApiStatus.NonExtendable
    interface ItemTags {}

    @ApiStatus.NonExtendable
    interface FluidTags {}

    @ApiStatus.NonExtendable
    interface EntityTags {}

    @ApiStatus.NonExtendable
    interface RecipeTags {}

    @ApiStatus.NonExtendable
    interface BiomeTags {}

    @ApiStatus.NonExtendable
    interface StructureTags {}

    @ApiStatus.NonExtendable
    interface BlockShapes {

        @Nullable Key<Key.BlockShape> collision();

        @Nullable Key<Key.BlockShape> occlusion();

        @Nullable Key<Key.BlockShape> outline();

    }

    @ApiStatus.NonExtendable
    interface BlockSounds {

        @Nullable Key<Key.BlockSound> breakSound();

        @Nullable Key<Key.BlockSound> step();

    }

    @ApiStatus.NonExtendable
    interface BlockColors {

        @Nullable Key<Key.BlockColor> map();

    }

    @ApiStatus.NonExtendable
    interface BlockMobilities {

        @Nullable Key<Key.BlockMobility> block();

        @Nullable Key<Key.BlockMobility> destroy();

        @Nullable Key<Key.BlockMobility> normal();

    }

    @ApiStatus.NonExtendable
    interface ItemRarities {

        @Nullable Key<Key.ItemRarity> common();

        @Nullable Key<Key.ItemRarity> epic();

        @Nullable Key<Key.ItemRarity> rare();

        @Nullable Key<Key.ItemRarity> uncommon();

    }

    @ApiStatus.NonExtendable
    interface FluidSounds {

        @Nullable Key<Key.FluidSound> vaporize();

    }

    @ApiStatus.NonExtendable
    interface SoundChannels {

        @Nullable Key<Key.SoundChannel> music();

        @Nullable Key<Key.SoundChannel> sound();

    }

    @ApiStatus.NonExtendable
    interface BiomeColors {

        @Nullable Key<Key.BiomeColor> fog();

        @Nullable Key<Key.BiomeColor> foliage();

        @Nullable Key<Key.BiomeColor> grass();

        @Nullable Key<Key.BiomeColor> sky();

        @Nullable Key<Key.BiomeColor> water();

    }

    @ApiStatus.NonExtendable
    interface BiomeSounds {}

    @ApiStatus.NonExtendable
    interface BiomePrecipitations {

        @Nullable Key<Key.BiomePrecipitation> none();

        @Nullable Key<Key.BiomePrecipitation> rain();

        @Nullable Key<Key.BiomePrecipitation> snow();

    }

    @ApiStatus.NonExtendable
    interface SpawnCategories {

        @Nullable Key<Key.SpawnCategory> creature();

        @Nullable Key<Key.SpawnCategory> monster();

        @Nullable Key<Key.SpawnCategory> waterCreature();

    }

    @ApiStatus.NonExtendable
    interface RenderLayers {

        @Nullable Key<Key.RenderLayer> cutout();

        @Nullable Key<Key.RenderLayer> translucent();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms {

        @Nullable Key<Key.ModelTransform> firstperson();

        @Nullable Key<Key.ModelTransform> ground();

        @Nullable Key<Key.ModelTransform> gui();

        @Nullable Key<Key.ModelTransform> thirdperson();

    }

    @ApiStatus.NonExtendable
    interface ModelLights {

        @Nullable Key<Key.ModelLight> block();

        @Nullable Key<Key.ModelLight> gui();

    }

    @ApiStatus.NonExtendable
    interface LightLayers {

        @Nullable Key<Key.LightLayer> block();

        @Nullable Key<Key.LightLayer> sky();

    }

    @ApiStatus.NonExtendable
    interface Signals {

        @Nullable Key<Key.Signal> redstoneStrong();

        @Nullable Key<Key.Signal> redstoneWeak();

    }

    @ApiStatus.NonExtendable
    interface ColorsDye {

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color brown();

        @Nullable Color cyan();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color lightBlue();

        @Nullable Color lime();

        @Nullable Color magenta();

        @Nullable Color orange();

        @Nullable Color pink();

        @Nullable Color purple();

        @Nullable Color red();

        @Nullable Color silver();

        @Nullable Color white();

        @Nullable Color yellow();

    }

    @ApiStatus.NonExtendable
    interface ColorsMap {

        @Nullable Color clayColor();

        @Nullable Color clothColor();

        @Nullable Color dirtColor();

        @Nullable Color foliageColor();

        @Nullable Color grassColor();

        @Nullable Color iceColor();

        @Nullable Color ironColor();

        @Nullable Color sandColor();

        @Nullable Color snowColor();

        @Nullable Color stoneColor();

        @Nullable Color tntColor();

        @Nullable Color waterColor();

        @Nullable Color woodColor();

    }

    @ApiStatus.NonExtendable
    interface ColorsText {

        @Nullable Color aqua();

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color darkAqua();

        @Nullable Color darkBlue();

        @Nullable Color darkGray();

        @Nullable Color darkGreen();

        @Nullable Color darkPurple();

        @Nullable Color darkRed();

        @Nullable Color gold();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color lightPurple();

        @Nullable Color red();

        @Nullable Color white();

        @Nullable Color yellow();

    }

}
