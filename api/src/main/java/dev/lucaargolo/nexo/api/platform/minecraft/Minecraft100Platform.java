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

    @NotNull BlockTags blockTags();

    @NotNull ItemTags itemTags();

    @NotNull FluidTags fluidTags();

    @NotNull EntityTags entityTags();

    @NotNull RecipeTags recipeTags();

    @NotNull BiomeTags biomeTags();

    @NotNull StructureTags structureTags();

    @NotNull BlockShapes blockShapes();

    @NotNull BlockSounds blockSounds();

    @NotNull BlockColors blockColors();

    @NotNull BlockMobilities blockMobilities();

    @NotNull ItemRarities itemRarities();

    @NotNull FluidSounds fluidSounds();

    @NotNull SoundChannels soundChannels();

    @NotNull BiomeColors biomeColors();

    @NotNull BiomeSounds biomeSounds();

    @NotNull BiomePrecipitations biomePrecipitations();

    @NotNull SpawnCategories spawnCategories();

    @NotNull RenderLayers renderLayers();

    @NotNull ModelTransforms modelTransforms();

    @NotNull ModelLights modelLights();

    @NotNull LightLayers lightLayers();

    @NotNull Signals signals();

    @NotNull Colors colors();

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
    interface Sounds {

        @NotNull Feature.Identity<SoundBase> ambientCave();

        @NotNull Feature.Identity<SoundBase> blockDispenserDispense();

        @NotNull Feature.Identity<SoundBase> blockEnderChestClose();

        @NotNull Feature.Identity<SoundBase> blockEnderChestOpen();

        @NotNull Feature.Identity<SoundBase> blockFireAmbient();

        @NotNull Feature.Identity<SoundBase> blockGrassStep();

        @NotNull Feature.Identity<SoundBase> blockGravelStep();

        @NotNull Feature.Identity<SoundBase> blockLavaExtinguish();

        @NotNull Feature.Identity<SoundBase> blockPistonContract();

        @NotNull Feature.Identity<SoundBase> blockPistonExtend();

        @NotNull Feature.Identity<SoundBase> blockPortalAmbient();

        @NotNull Feature.Identity<SoundBase> blockPortalTravel();

        @NotNull Feature.Identity<SoundBase> blockPortalTrigger();

        @NotNull Feature.Identity<SoundBase> blockStoneStep();

        @NotNull Feature.Identity<SoundBase> blockWaterAmbient();

        @NotNull Feature.Identity<SoundBase> blockWoodStep();

        @NotNull Feature.Identity<SoundBase> blockWoodenDoorClose();

        @NotNull Feature.Identity<SoundBase> blockWoodenDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockWoolStep();

        @NotNull Feature.Identity<SoundBase> entityArrowHit();

        @NotNull Feature.Identity<SoundBase> entityArrowShoot();

        @NotNull Feature.Identity<SoundBase> entityBlazeAmbient();

        @NotNull Feature.Identity<SoundBase> entityBlazeDeath();

        @NotNull Feature.Identity<SoundBase> entityBlazeHurt();

        @NotNull Feature.Identity<SoundBase> entityChickenAmbient();

        @NotNull Feature.Identity<SoundBase> entityChickenEgg();

        @NotNull Feature.Identity<SoundBase> entityChickenHurt();

        @NotNull Feature.Identity<SoundBase> entityCowAmbient();

        @NotNull Feature.Identity<SoundBase> entityCowHurt();

        @NotNull Feature.Identity<SoundBase> entityCreeperDeath();

        @NotNull Feature.Identity<SoundBase> entityCreeperHurt();

        @NotNull Feature.Identity<SoundBase> entityCreeperPrimed();

        @NotNull Feature.Identity<SoundBase> entityEndermanAmbient();

        @NotNull Feature.Identity<SoundBase> entityEndermanDeath();

        @NotNull Feature.Identity<SoundBase> entityEndermanHurt();

        @NotNull Feature.Identity<SoundBase> entityEndermanTeleport();

        @NotNull Feature.Identity<SoundBase> entityExperienceOrbPickup();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberSplash();

        @NotNull Feature.Identity<SoundBase> entityGenericBigFall();

        @NotNull Feature.Identity<SoundBase> entityGenericDrink();

        @NotNull Feature.Identity<SoundBase> entityGenericEat();

        @NotNull Feature.Identity<SoundBase> entityGenericExplode();

        @NotNull Feature.Identity<SoundBase> entityGenericHurt();

        @NotNull Feature.Identity<SoundBase> entityGenericSmallFall();

        @NotNull Feature.Identity<SoundBase> entityGhastAmbient();

        @NotNull Feature.Identity<SoundBase> entityGhastDeath();

        @NotNull Feature.Identity<SoundBase> entityGhastHurt();

        @NotNull Feature.Identity<SoundBase> entityGhastShoot();

        @NotNull Feature.Identity<SoundBase> entityGhastWarn();

        @NotNull Feature.Identity<SoundBase> entityItemBreak();

        @NotNull Feature.Identity<SoundBase> entityItemPickup();

        @NotNull Feature.Identity<SoundBase> entityLightningBoltThunder();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquish();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquishSmall();

        @NotNull Feature.Identity<SoundBase> entityPigAmbient();

        @NotNull Feature.Identity<SoundBase> entityPigDeath();

        @NotNull Feature.Identity<SoundBase> entityPlayerBurp();

        @NotNull Feature.Identity<SoundBase> entitySheepAmbient();

        @NotNull Feature.Identity<SoundBase> entitySilverfishAmbient();

        @NotNull Feature.Identity<SoundBase> entitySilverfishDeath();

        @NotNull Feature.Identity<SoundBase> entitySilverfishHurt();

        @NotNull Feature.Identity<SoundBase> entitySilverfishStep();

        @NotNull Feature.Identity<SoundBase> entitySkeletonAmbient();

        @NotNull Feature.Identity<SoundBase> entitySkeletonHurt();

        @NotNull Feature.Identity<SoundBase> entitySlimeAttack();

        @NotNull Feature.Identity<SoundBase> entitySlimeSquish();

        @NotNull Feature.Identity<SoundBase> entitySpiderAmbient();

        @NotNull Feature.Identity<SoundBase> entitySpiderDeath();

        @NotNull Feature.Identity<SoundBase> entitySplashPotionBreak();

        @NotNull Feature.Identity<SoundBase> entityWolfAmbient();

        @NotNull Feature.Identity<SoundBase> entityWolfDeath();

        @NotNull Feature.Identity<SoundBase> entityWolfGrowl();

        @NotNull Feature.Identity<SoundBase> entityWolfHurt();

        @NotNull Feature.Identity<SoundBase> entityWolfPant();

        @NotNull Feature.Identity<SoundBase> entityWolfShake();

        @NotNull Feature.Identity<SoundBase> entityWolfWhine();

        @NotNull Feature.Identity<SoundBase> entityZombieAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieHurt();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAngry();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinDeath();

        @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinHurt();

        @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse();

        @NotNull Feature.Identity<SoundBase> weatherRainAbove();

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
    interface Loots {

        @NotNull Feature.Identity<LootBase> blocksBlackWool();

        @NotNull Feature.Identity<LootBase> blocksBlueWool();

        @NotNull Feature.Identity<LootBase> blocksBookshelf();

        @NotNull Feature.Identity<LootBase> blocksBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksBricks();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksBrownWool();

        @NotNull Feature.Identity<LootBase> blocksCactus();

        @NotNull Feature.Identity<LootBase> blocksCake();

        @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin();

        @NotNull Feature.Identity<LootBase> blocksCauldron();

        @NotNull Feature.Identity<LootBase> blocksChest();

        @NotNull Feature.Identity<LootBase> blocksClay();

        @NotNull Feature.Identity<LootBase> blocksCoalOre();

        @NotNull Feature.Identity<LootBase> blocksCobblestone();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> blocksCobweb();

        @NotNull Feature.Identity<LootBase> blocksCraftingTable();

        @NotNull Feature.Identity<LootBase> blocksCyanWool();

        @NotNull Feature.Identity<LootBase> blocksDandelion();

        @NotNull Feature.Identity<LootBase> blocksDeadBush();

        @NotNull Feature.Identity<LootBase> blocksDetectorRail();

        @NotNull Feature.Identity<LootBase> blocksDiamondBlock();

        @NotNull Feature.Identity<LootBase> blocksDiamondOre();

        @NotNull Feature.Identity<LootBase> blocksDirt();

        @NotNull Feature.Identity<LootBase> blocksDispenser();

        @NotNull Feature.Identity<LootBase> blocksDragonEgg();

        @NotNull Feature.Identity<LootBase> blocksEnchantingTable();

        @NotNull Feature.Identity<LootBase> blocksEndStone();

        @NotNull Feature.Identity<LootBase> blocksFarmland();

        @NotNull Feature.Identity<LootBase> blocksFern();

        @NotNull Feature.Identity<LootBase> blocksFire();

        @NotNull Feature.Identity<LootBase> blocksFurnace();

        @NotNull Feature.Identity<LootBase> blocksGlass();

        @NotNull Feature.Identity<LootBase> blocksGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGlowstone();

        @NotNull Feature.Identity<LootBase> blocksGoldBlock();

        @NotNull Feature.Identity<LootBase> blocksGoldOre();

        @NotNull Feature.Identity<LootBase> blocksGrassBlock();

        @NotNull Feature.Identity<LootBase> blocksGravel();

        @NotNull Feature.Identity<LootBase> blocksGrayWool();

        @NotNull Feature.Identity<LootBase> blocksGreenWool();

        @NotNull Feature.Identity<LootBase> blocksIce();

        @NotNull Feature.Identity<LootBase> blocksIronBars();

        @NotNull Feature.Identity<LootBase> blocksIronBlock();

        @NotNull Feature.Identity<LootBase> blocksIronDoor();

        @NotNull Feature.Identity<LootBase> blocksIronOre();

        @NotNull Feature.Identity<LootBase> blocksJackOLantern();

        @NotNull Feature.Identity<LootBase> blocksJukebox();

        @NotNull Feature.Identity<LootBase> blocksLadder();

        @NotNull Feature.Identity<LootBase> blocksLapisBlock();

        @NotNull Feature.Identity<LootBase> blocksLapisOre();

        @NotNull Feature.Identity<LootBase> blocksLever();

        @NotNull Feature.Identity<LootBase> blocksLightBlueWool();

        @NotNull Feature.Identity<LootBase> blocksLightGrayWool();

        @NotNull Feature.Identity<LootBase> blocksLilyPad();

        @NotNull Feature.Identity<LootBase> blocksLimeWool();

        @NotNull Feature.Identity<LootBase> blocksMagentaWool();

        @NotNull Feature.Identity<LootBase> blocksMelon();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestone();

        @NotNull Feature.Identity<LootBase> blocksMycelium();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickFence();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksNetherPortal();

        @NotNull Feature.Identity<LootBase> blocksNetherWart();

        @NotNull Feature.Identity<LootBase> blocksNetherrack();

        @NotNull Feature.Identity<LootBase> blocksNoteBlock();

        @NotNull Feature.Identity<LootBase> blocksOakDoor();

        @NotNull Feature.Identity<LootBase> blocksOakFence();

        @NotNull Feature.Identity<LootBase> blocksOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksOakLog();

        @NotNull Feature.Identity<LootBase> blocksOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksOakSapling();

        @NotNull Feature.Identity<LootBase> blocksOakSign();

        @NotNull Feature.Identity<LootBase> blocksOakStairs();

        @NotNull Feature.Identity<LootBase> blocksOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksObsidian();

        @NotNull Feature.Identity<LootBase> blocksOrangeWool();

        @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPinkWool();

        @NotNull Feature.Identity<LootBase> blocksPiston();

        @NotNull Feature.Identity<LootBase> blocksPoppy();

        @NotNull Feature.Identity<LootBase> blocksPoweredRail();

        @NotNull Feature.Identity<LootBase> blocksPurpleWool();

        @NotNull Feature.Identity<LootBase> blocksRail();

        @NotNull Feature.Identity<LootBase> blocksRedBed();

        @NotNull Feature.Identity<LootBase> blocksRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksRedWool();

        @NotNull Feature.Identity<LootBase> blocksRedstoneOre();

        @NotNull Feature.Identity<LootBase> blocksRedstoneTorch();

        @NotNull Feature.Identity<LootBase> blocksRedstoneWire();

        @NotNull Feature.Identity<LootBase> blocksSand();

        @NotNull Feature.Identity<LootBase> blocksSandstone();

        @NotNull Feature.Identity<LootBase> blocksSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksShortGrass();

        @NotNull Feature.Identity<LootBase> blocksSmoothStoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSnow();

        @NotNull Feature.Identity<LootBase> blocksSnowBlock();

        @NotNull Feature.Identity<LootBase> blocksSoulSand();

        @NotNull Feature.Identity<LootBase> blocksSpawner();

        @NotNull Feature.Identity<LootBase> blocksSponge();

        @NotNull Feature.Identity<LootBase> blocksStickyPiston();

        @NotNull Feature.Identity<LootBase> blocksStone();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksStoneButton();

        @NotNull Feature.Identity<LootBase> blocksStonePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksSugarCane();

        @NotNull Feature.Identity<LootBase> blocksTnt();

        @NotNull Feature.Identity<LootBase> blocksTorch();

        @NotNull Feature.Identity<LootBase> blocksVine();

        @NotNull Feature.Identity<LootBase> blocksWheat();

        @NotNull Feature.Identity<LootBase> blocksWhiteWool();

        @NotNull Feature.Identity<LootBase> blocksYellowWool();

        @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft();

        @NotNull Feature.Identity<LootBase> chestsSimpleDungeon();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCorridor();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCrossing();

        @NotNull Feature.Identity<LootBase> chestsStrongholdLibrary();

        @NotNull Feature.Identity<LootBase> entitiesBlaze();

        @NotNull Feature.Identity<LootBase> entitiesCaveSpider();

        @NotNull Feature.Identity<LootBase> entitiesChicken();

        @NotNull Feature.Identity<LootBase> entitiesCow();

        @NotNull Feature.Identity<LootBase> entitiesCreeper();

        @NotNull Feature.Identity<LootBase> entitiesEnderDragon();

        @NotNull Feature.Identity<LootBase> entitiesEnderman();

        @NotNull Feature.Identity<LootBase> entitiesGhast();

        @NotNull Feature.Identity<LootBase> entitiesGiant();

        @NotNull Feature.Identity<LootBase> entitiesMagmaCube();

        @NotNull Feature.Identity<LootBase> entitiesMooshroom();

        @NotNull Feature.Identity<LootBase> entitiesPig();

        @NotNull Feature.Identity<LootBase> entitiesSheep();

        @NotNull Feature.Identity<LootBase> entitiesSilverfish();

        @NotNull Feature.Identity<LootBase> entitiesSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesSlime();

        @NotNull Feature.Identity<LootBase> entitiesSnowGolem();

        @NotNull Feature.Identity<LootBase> entitiesSpider();

        @NotNull Feature.Identity<LootBase> entitiesSquid();

        @NotNull Feature.Identity<LootBase> entitiesVillager();

        @NotNull Feature.Identity<LootBase> entitiesWolf();

        @NotNull Feature.Identity<LootBase> entitiesZombie();

        @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin();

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
    interface Properties {}

    @ApiStatus.NonExtendable
    interface Shaders {}

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> achievementBg();

        @Nullable Resource<Image> achievementIcons();

        @Nullable Resource<Image> armorChain1();

        @Nullable Resource<Image> armorChain2();

        @Nullable Resource<Image> armorCloth1();

        @Nullable Resource<Image> armorCloth2();

        @Nullable Resource<Image> armorDiamond1();

        @Nullable Resource<Image> armorDiamond2();

        @Nullable Resource<Image> armorGold1();

        @Nullable Resource<Image> armorGold2();

        @Nullable Resource<Image> armorIron1();

        @Nullable Resource<Image> armorIron2();

        @Nullable Resource<Image> armorPower();

        @Nullable Resource<Image> artKz();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentLightNormal();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

        @Nullable Resource<Image> fontAlternate();

        @Nullable Resource<Image> fontDefault();

        @Nullable Resource<Image> guiAlchemy();

        @Nullable Resource<Image> guiAllitems();

        @Nullable Resource<Image> guiBackground();

        @Nullable Resource<Image> guiContainer();

        @Nullable Resource<Image> guiCrafting();

        @Nullable Resource<Image> guiCrashLogo();

        @Nullable Resource<Image> guiEnchant();

        @Nullable Resource<Image> guiFurnace();

        @Nullable Resource<Image> guiGui();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiInventory();

        @Nullable Resource<Image> guiItems();

        @Nullable Resource<Image> guiParticles();

        @Nullable Resource<Image> guiSlot();

        @Nullable Resource<Image> guiTrap();

        @Nullable Resource<Image> guiUnknownPack();

        @Nullable Resource<Image> itemArrows();

        @Nullable Resource<Image> itemBoat();

        @Nullable Resource<Image> itemBook();

        @Nullable Resource<Image> itemCart();

        @Nullable Resource<Image> itemChest();

        @Nullable Resource<Image> itemDoor();

        @Nullable Resource<Image> itemLargechest();

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemXporb();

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

        @Nullable Resource<Image> mobPig();

        @Nullable Resource<Image> mobPigman();

        @Nullable Resource<Image> mobPigzombie();

        @Nullable Resource<Image> mobRedcow();

        @Nullable Resource<Image> mobSaddle();

        @Nullable Resource<Image> mobSheep();

        @Nullable Resource<Image> mobSheepFur();

        @Nullable Resource<Image> mobSilverfish();

        @Nullable Resource<Image> mobSkeleton();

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

        @Nullable Resource<Image> mobWolf();

        @Nullable Resource<Image> mobWolfAngry();

        @Nullable Resource<Image> mobWolfTame();

        @Nullable Resource<Image> mobZombie();

        @Nullable Resource<Image> pack();

        @Nullable Resource<Image> particles();

        @Nullable Resource<Image> terrain();

        @Nullable Resource<Image> terrainMoon();

        @Nullable Resource<Image> terrainMoonPhases();

        @Nullable Resource<Image> terrainSun();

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
    interface Models {

        @Nullable Resource<Model> blockAir();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBlackWool();

        @Nullable Resource<Model> blockBlueWool();

        @Nullable Resource<Model> blockBookshelf();

        @Nullable Resource<Model> blockBrickSlab();

        @Nullable Resource<Model> blockBrickStairs();

        @Nullable Resource<Model> blockBricks();

        @Nullable Resource<Model> blockBrownMushroom();

        @Nullable Resource<Model> blockBrownMushroomBlock();

        @Nullable Resource<Model> blockBrownWool();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCake();

        @Nullable Resource<Model> blockCarvedPumpkin();

        @Nullable Resource<Model> blockCauldron();

        @Nullable Resource<Model> blockChest();

        @Nullable Resource<Model> blockClay();

        @Nullable Resource<Model> blockCoalOre();

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneSlab();

        @Nullable Resource<Model> blockCobblestoneStairs();

        @Nullable Resource<Model> blockCobweb();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCyanWool();

        @Nullable Resource<Model> blockDandelion();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDetectorRail();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockEnchantingTable();

        @Nullable Resource<Model> blockEndStone();

        @Nullable Resource<Model> blockFarmland();

        @Nullable Resource<Model> blockFern();

        @Nullable Resource<Model> blockFire();

        @Nullable Resource<Model> blockFurnace();

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassPane();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGrassBlock();

        @Nullable Resource<Model> blockGravel();

        @Nullable Resource<Model> blockGrayWool();

        @Nullable Resource<Model> blockGreenWool();

        @Nullable Resource<Model> blockIce();

        @Nullable Resource<Model> blockIronBars();

        @Nullable Resource<Model> blockIronBlock();

        @Nullable Resource<Model> blockIronDoor();

        @Nullable Resource<Model> blockIronOre();

        @Nullable Resource<Model> blockJackOLantern();

        @Nullable Resource<Model> blockJukebox();

        @Nullable Resource<Model> blockLadder();

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLava();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLightBlueWool();

        @Nullable Resource<Model> blockLightGrayWool();

        @Nullable Resource<Model> blockLilyPad();

        @Nullable Resource<Model> blockLimeWool();

        @Nullable Resource<Model> blockMagentaWool();

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMovingPiston();

        @Nullable Resource<Model> blockMycelium();

        @Nullable Resource<Model> blockNetherBrickFence();

        @Nullable Resource<Model> blockNetherBrickStairs();

        @Nullable Resource<Model> blockNetherBricks();

        @Nullable Resource<Model> blockNetherPortal();

        @Nullable Resource<Model> blockNetherWart();

        @Nullable Resource<Model> blockNetherrack();

        @Nullable Resource<Model> blockNoteBlock();

        @Nullable Resource<Model> blockOakDoor();

        @Nullable Resource<Model> blockOakFence();

        @Nullable Resource<Model> blockOakFenceGate();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakPressurePlate();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakSign();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakTrapdoor();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOrangeWool();

        @Nullable Resource<Model> blockPetrifiedOakSlab();

        @Nullable Resource<Model> blockPinkWool();

        @Nullable Resource<Model> blockPiston();

        @Nullable Resource<Model> blockPistonHead();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPoweredRail();

        @Nullable Resource<Model> blockPurpleWool();

        @Nullable Resource<Model> blockRail();

        @Nullable Resource<Model> blockRedBed();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlock();

        @Nullable Resource<Model> blockRedWool();

        @Nullable Resource<Model> blockRedstoneOre();

        @Nullable Resource<Model> blockRedstoneTorch();

        @Nullable Resource<Model> blockRedstoneWire();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstone();

        @Nullable Resource<Model> blockSandstoneSlab();

        @Nullable Resource<Model> blockShortGrass();

        @Nullable Resource<Model> blockSmoothStoneSlab();

        @Nullable Resource<Model> blockSnow();

        @Nullable Resource<Model> blockSnowBlock();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSpawner();

        @Nullable Resource<Model> blockSponge();

        @Nullable Resource<Model> blockStickyPiston();

        @Nullable Resource<Model> blockStone();

        @Nullable Resource<Model> blockStoneBrickSlab();

        @Nullable Resource<Model> blockStoneBrickStairs();

        @Nullable Resource<Model> blockStoneBricks();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStonePressurePlate();

        @Nullable Resource<Model> blockSugarCane();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockVine();

        @Nullable Resource<Model> blockWater();

        @Nullable Resource<Model> blockWheat();

        @Nullable Resource<Model> blockWhiteWool();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlueWool();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBoneMeal();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBookshelf();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBricks();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownMushroomBlock();

        @Nullable Resource<Model> itemBrownWool();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCarvedPumpkin();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemChainmailBoots();

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemClay();

        @Nullable Resource<Model> itemClayBall();

        @Nullable Resource<Model> itemClock();

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoalOre();

        @Nullable Resource<Model> itemCobblestone();

        @Nullable Resource<Model> itemCobblestoneSlab();

        @Nullable Resource<Model> itemCobblestoneStairs();

        @Nullable Resource<Model> itemCobweb();

        @Nullable Resource<Model> itemCocoaBeans();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCompass();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCyanDye();

        @Nullable Resource<Model> itemCyanWool();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBlock();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondOre();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemEnchantingTable();

        @Nullable Resource<Model> itemEndStone();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlisteringMelonSlice();

        @Nullable Resource<Model> itemGlowstone();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoldBlock();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldOre();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGrassBlock();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayDye();

        @Nullable Resource<Model> itemGrayWool();

        @Nullable Resource<Model> itemGreenDye();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemInkSac();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBlock();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronOre();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemJackOLantern();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisLazuli();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLightBlueDye();

        @Nullable Resource<Model> itemLightBlueWool();

        @Nullable Resource<Model> itemLightGrayDye();

        @Nullable Resource<Model> itemLightGrayWool();

        @Nullable Resource<Model> itemLilyPad();

        @Nullable Resource<Model> itemLimeDye();

        @Nullable Resource<Model> itemLimeWool();

        @Nullable Resource<Model> itemMagentaDye();

        @Nullable Resource<Model> itemMagentaWool();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMelonSlice();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMusicDisc11();

        @Nullable Resource<Model> itemMusicDisc13();

        @Nullable Resource<Model> itemMusicDiscBlocks();

        @Nullable Resource<Model> itemMusicDiscCat();

        @Nullable Resource<Model> itemMusicDiscChirp();

        @Nullable Resource<Model> itemMusicDiscFar();

        @Nullable Resource<Model> itemMusicDiscMall();

        @Nullable Resource<Model> itemMusicDiscMellohi();

        @Nullable Resource<Model> itemMusicDiscStal();

        @Nullable Resource<Model> itemMusicDiscStrad();

        @Nullable Resource<Model> itemMusicDiscWard();

        @Nullable Resource<Model> itemMycelium();

        @Nullable Resource<Model> itemNetherBrickFence();

        @Nullable Resource<Model> itemNetherBrickStairs();

        @Nullable Resource<Model> itemNetherBricks();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteBlock();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

        @Nullable Resource<Model> itemOakLeaves();

        @Nullable Resource<Model> itemOakLog();

        @Nullable Resource<Model> itemOakPlanks();

        @Nullable Resource<Model> itemOakPressurePlate();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSign();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemOakTrapdoor();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOrangeDye();

        @Nullable Resource<Model> itemOrangeWool();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemPetrifiedOakSlab();

        @Nullable Resource<Model> itemPinkDye();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotion();

        @Nullable Resource<Model> itemPoweredRail();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleDye();

        @Nullable Resource<Model> itemPurpleWool();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRedBed();

        @Nullable Resource<Model> itemRedDye();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedWool();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneOre();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemShortGrass();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSmoothStoneSlab();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowBlock();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSpawner();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneBricks();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSugarCane();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemYellowDye();

        @Nullable Resource<Model> itemYellowWool();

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
    interface Colors {

        @Nullable Color aquaText();

        @Nullable Color blackDye();

        @Nullable Color blackText();

        @Nullable Color blueDye();

        @Nullable Color blueText();

        @Nullable Color brownDye();

        @Nullable Color clayColorMap();

        @Nullable Color clothColorMap();

        @Nullable Color cyanDye();

        @Nullable Color darkAquaText();

        @Nullable Color darkBlueText();

        @Nullable Color darkGrayText();

        @Nullable Color darkGreenText();

        @Nullable Color darkPurpleText();

        @Nullable Color darkRedText();

        @Nullable Color dirtColorMap();

        @Nullable Color foliageColorMap();

        @Nullable Color goldText();

        @Nullable Color grassColorMap();

        @Nullable Color grayDye();

        @Nullable Color grayText();

        @Nullable Color greenDye();

        @Nullable Color greenText();

        @Nullable Color iceColorMap();

        @Nullable Color ironColorMap();

        @Nullable Color lightBlueDye();

        @Nullable Color lightPurpleText();

        @Nullable Color limeDye();

        @Nullable Color magentaDye();

        @Nullable Color orangeDye();

        @Nullable Color pinkDye();

        @Nullable Color purpleDye();

        @Nullable Color redDye();

        @Nullable Color redText();

        @Nullable Color sandColorMap();

        @Nullable Color silverDye();

        @Nullable Color snowColorMap();

        @Nullable Color stoneColorMap();

        @Nullable Color tntColorMap();

        @Nullable Color waterColorMap();

        @Nullable Color whiteDye();

        @Nullable Color whiteText();

        @Nullable Color woodColorMap();

        @Nullable Color yellowDye();

        @Nullable Color yellowText();

    }

}
