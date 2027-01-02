package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft190Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Sounds sounds();

    @NotNull Particles particles();

    @NotNull Loots loots();

    @NotNull Biomes biomes();

    @NotNull Minecraft188Platform.Decorations decorations();

    @NotNull Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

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

    @NotNull BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull FluidSounds fluidSounds();

    @NotNull SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft180Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> beetroots();

        @NotNull Feature.Identity<BlockBase> chainCommandBlock();

        @NotNull Feature.Identity<BlockBase> chorusFlower();

        @NotNull Feature.Identity<BlockBase> chorusPlant();

        @NotNull Feature.Identity<BlockBase> dirtPath();

        @NotNull Feature.Identity<BlockBase> endGateway();

        @NotNull Feature.Identity<BlockBase> endRod();

        @NotNull Feature.Identity<BlockBase> endStoneBricks();

        @NotNull Feature.Identity<BlockBase> frostedIce();

        @NotNull Feature.Identity<BlockBase> purpurBlock();

        @NotNull Feature.Identity<BlockBase> purpurPillar();

        @NotNull Feature.Identity<BlockBase> purpurSlab();

        @NotNull Feature.Identity<BlockBase> purpurStairs();

        @NotNull Feature.Identity<BlockBase> repeatingCommandBlock();

        @NotNull Feature.Identity<BlockBase> structureBlock();

    }

    @ApiStatus.NonExtendable
    interface Items {

        @NotNull Feature.Identity<ItemBase> acaciaBoat();

        @NotNull Feature.Identity<ItemBase> acaciaDoor();

        @NotNull Feature.Identity<ItemBase> acaciaFence();

        @NotNull Feature.Identity<ItemBase> acaciaFenceGate();

        @NotNull Feature.Identity<ItemBase> acaciaLeaves();

        @NotNull Feature.Identity<ItemBase> acaciaLog();

        @NotNull Feature.Identity<ItemBase> acaciaPlanks();

        @NotNull Feature.Identity<ItemBase> acaciaSapling();

        @NotNull Feature.Identity<ItemBase> acaciaSlab();

        @NotNull Feature.Identity<ItemBase> acaciaStairs();

        @NotNull Feature.Identity<ItemBase> activatorRail();

        @NotNull Feature.Identity<ItemBase> allium();

        @NotNull Feature.Identity<ItemBase> andesite();

        @NotNull Feature.Identity<ItemBase> anvil();

        @NotNull Feature.Identity<ItemBase> apple();

        @NotNull Feature.Identity<ItemBase> armorStand();

        @NotNull Feature.Identity<ItemBase> arrow();

        @NotNull Feature.Identity<ItemBase> azureBluet();

        @NotNull Feature.Identity<ItemBase> bakedPotato();

        @NotNull Feature.Identity<ItemBase> barrier();

        @NotNull Feature.Identity<ItemBase> beacon();

        @NotNull Feature.Identity<ItemBase> bedrock();

        @NotNull Feature.Identity<ItemBase> beef();

        @NotNull Feature.Identity<ItemBase> beetroot();

        @NotNull Feature.Identity<ItemBase> beetrootSeeds();

        @NotNull Feature.Identity<ItemBase> beetrootSoup();

        @NotNull Feature.Identity<ItemBase> birchBoat();

        @NotNull Feature.Identity<ItemBase> birchDoor();

        @NotNull Feature.Identity<ItemBase> birchFence();

        @NotNull Feature.Identity<ItemBase> birchFenceGate();

        @NotNull Feature.Identity<ItemBase> birchLeaves();

        @NotNull Feature.Identity<ItemBase> birchLog();

        @NotNull Feature.Identity<ItemBase> birchPlanks();

        @NotNull Feature.Identity<ItemBase> birchSapling();

        @NotNull Feature.Identity<ItemBase> birchSlab();

        @NotNull Feature.Identity<ItemBase> birchStairs();

        @NotNull Feature.Identity<ItemBase> blackBanner();

        @NotNull Feature.Identity<ItemBase> blackCarpet();

        @NotNull Feature.Identity<ItemBase> blackStainedGlass();

        @NotNull Feature.Identity<ItemBase> blackStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blackTerracotta();

        @NotNull Feature.Identity<ItemBase> blackWool();

        @NotNull Feature.Identity<ItemBase> blazePowder();

        @NotNull Feature.Identity<ItemBase> blazeRod();

        @NotNull Feature.Identity<ItemBase> blueBanner();

        @NotNull Feature.Identity<ItemBase> blueCarpet();

        @NotNull Feature.Identity<ItemBase> blueOrchid();

        @NotNull Feature.Identity<ItemBase> blueStainedGlass();

        @NotNull Feature.Identity<ItemBase> blueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> blueTerracotta();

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

        @NotNull Feature.Identity<ItemBase> brownBanner();

        @NotNull Feature.Identity<ItemBase> brownCarpet();

        @NotNull Feature.Identity<ItemBase> brownMushroom();

        @NotNull Feature.Identity<ItemBase> brownMushroomBlock();

        @NotNull Feature.Identity<ItemBase> brownStainedGlass();

        @NotNull Feature.Identity<ItemBase> brownStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> brownTerracotta();

        @NotNull Feature.Identity<ItemBase> brownWool();

        @NotNull Feature.Identity<ItemBase> bucket();

        @NotNull Feature.Identity<ItemBase> cactus();

        @NotNull Feature.Identity<ItemBase> cake();

        @NotNull Feature.Identity<ItemBase> carrot();

        @NotNull Feature.Identity<ItemBase> carrotOnAStick();

        @NotNull Feature.Identity<ItemBase> carvedPumpkin();

        @NotNull Feature.Identity<ItemBase> cauldron();

        @NotNull Feature.Identity<ItemBase> chainCommandBlock();

        @NotNull Feature.Identity<ItemBase> chainmailBoots();

        @NotNull Feature.Identity<ItemBase> chainmailChestplate();

        @NotNull Feature.Identity<ItemBase> chainmailHelmet();

        @NotNull Feature.Identity<ItemBase> chainmailLeggings();

        @NotNull Feature.Identity<ItemBase> charcoal();

        @NotNull Feature.Identity<ItemBase> chest();

        @NotNull Feature.Identity<ItemBase> chestMinecart();

        @NotNull Feature.Identity<ItemBase> chicken();

        @NotNull Feature.Identity<ItemBase> chippedAnvil();

        @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock();

        @NotNull Feature.Identity<ItemBase> chiseledRedSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledSandstone();

        @NotNull Feature.Identity<ItemBase> chiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> chorusFlower();

        @NotNull Feature.Identity<ItemBase> chorusFruit();

        @NotNull Feature.Identity<ItemBase> chorusPlant();

        @NotNull Feature.Identity<ItemBase> clay();

        @NotNull Feature.Identity<ItemBase> clayBall();

        @NotNull Feature.Identity<ItemBase> clock();

        @NotNull Feature.Identity<ItemBase> coal();

        @NotNull Feature.Identity<ItemBase> coalBlock();

        @NotNull Feature.Identity<ItemBase> coalOre();

        @NotNull Feature.Identity<ItemBase> coarseDirt();

        @NotNull Feature.Identity<ItemBase> cobblestone();

        @NotNull Feature.Identity<ItemBase> cobblestoneSlab();

        @NotNull Feature.Identity<ItemBase> cobblestoneStairs();

        @NotNull Feature.Identity<ItemBase> cobblestoneWall();

        @NotNull Feature.Identity<ItemBase> cobweb();

        @NotNull Feature.Identity<ItemBase> cocoaBeans();

        @NotNull Feature.Identity<ItemBase> cod();

        @NotNull Feature.Identity<ItemBase> commandBlock();

        @NotNull Feature.Identity<ItemBase> commandBlockMinecart();

        @NotNull Feature.Identity<ItemBase> comparator();

        @NotNull Feature.Identity<ItemBase> compass();

        @NotNull Feature.Identity<ItemBase> cookedBeef();

        @NotNull Feature.Identity<ItemBase> cookedChicken();

        @NotNull Feature.Identity<ItemBase> cookedCod();

        @NotNull Feature.Identity<ItemBase> cookedMutton();

        @NotNull Feature.Identity<ItemBase> cookedPorkchop();

        @NotNull Feature.Identity<ItemBase> cookedRabbit();

        @NotNull Feature.Identity<ItemBase> cookedSalmon();

        @NotNull Feature.Identity<ItemBase> cookie();

        @NotNull Feature.Identity<ItemBase> crackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> craftingTable();

        @NotNull Feature.Identity<ItemBase> creeperHead();

        @NotNull Feature.Identity<ItemBase> cutRedSandstone();

        @NotNull Feature.Identity<ItemBase> cutSandstone();

        @NotNull Feature.Identity<ItemBase> cyanBanner();

        @NotNull Feature.Identity<ItemBase> cyanCarpet();

        @NotNull Feature.Identity<ItemBase> cyanDye();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlass();

        @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> cyanTerracotta();

        @NotNull Feature.Identity<ItemBase> cyanWool();

        @NotNull Feature.Identity<ItemBase> damagedAnvil();

        @NotNull Feature.Identity<ItemBase> dandelion();

        @NotNull Feature.Identity<ItemBase> darkOakBoat();

        @NotNull Feature.Identity<ItemBase> darkOakDoor();

        @NotNull Feature.Identity<ItemBase> darkOakFence();

        @NotNull Feature.Identity<ItemBase> darkOakFenceGate();

        @NotNull Feature.Identity<ItemBase> darkOakLeaves();

        @NotNull Feature.Identity<ItemBase> darkOakLog();

        @NotNull Feature.Identity<ItemBase> darkOakPlanks();

        @NotNull Feature.Identity<ItemBase> darkOakSapling();

        @NotNull Feature.Identity<ItemBase> darkOakSlab();

        @NotNull Feature.Identity<ItemBase> darkOakStairs();

        @NotNull Feature.Identity<ItemBase> darkPrismarine();

        @NotNull Feature.Identity<ItemBase> daylightDetector();

        @NotNull Feature.Identity<ItemBase> deadBush();

        @NotNull Feature.Identity<ItemBase> detectorRail();

        @NotNull Feature.Identity<ItemBase> diamond();

        @NotNull Feature.Identity<ItemBase> diamondAxe();

        @NotNull Feature.Identity<ItemBase> diamondBlock();

        @NotNull Feature.Identity<ItemBase> diamondBoots();

        @NotNull Feature.Identity<ItemBase> diamondChestplate();

        @NotNull Feature.Identity<ItemBase> diamondHelmet();

        @NotNull Feature.Identity<ItemBase> diamondHoe();

        @NotNull Feature.Identity<ItemBase> diamondHorseArmor();

        @NotNull Feature.Identity<ItemBase> diamondLeggings();

        @NotNull Feature.Identity<ItemBase> diamondOre();

        @NotNull Feature.Identity<ItemBase> diamondPickaxe();

        @NotNull Feature.Identity<ItemBase> diamondShovel();

        @NotNull Feature.Identity<ItemBase> diamondSword();

        @NotNull Feature.Identity<ItemBase> diorite();

        @NotNull Feature.Identity<ItemBase> dirt();

        @NotNull Feature.Identity<ItemBase> dirtPath();

        @NotNull Feature.Identity<ItemBase> dispenser();

        @NotNull Feature.Identity<ItemBase> dragonBreath();

        @NotNull Feature.Identity<ItemBase> dragonEgg();

        @NotNull Feature.Identity<ItemBase> dropper();

        @NotNull Feature.Identity<ItemBase> egg();

        @NotNull Feature.Identity<ItemBase> elytra();

        @NotNull Feature.Identity<ItemBase> emerald();

        @NotNull Feature.Identity<ItemBase> emeraldBlock();

        @NotNull Feature.Identity<ItemBase> emeraldOre();

        @NotNull Feature.Identity<ItemBase> enchantedBook();

        @NotNull Feature.Identity<ItemBase> enchantedGoldenApple();

        @NotNull Feature.Identity<ItemBase> enchantingTable();

        @NotNull Feature.Identity<ItemBase> endCrystal();

        @NotNull Feature.Identity<ItemBase> endPortalFrame();

        @NotNull Feature.Identity<ItemBase> endRod();

        @NotNull Feature.Identity<ItemBase> endStone();

        @NotNull Feature.Identity<ItemBase> endStoneBricks();

        @NotNull Feature.Identity<ItemBase> enderChest();

        @NotNull Feature.Identity<ItemBase> enderEye();

        @NotNull Feature.Identity<ItemBase> enderPearl();

        @NotNull Feature.Identity<ItemBase> experienceBottle();

        @NotNull Feature.Identity<ItemBase> farmland();

        @NotNull Feature.Identity<ItemBase> feather();

        @NotNull Feature.Identity<ItemBase> fermentedSpiderEye();

        @NotNull Feature.Identity<ItemBase> fern();

        @NotNull Feature.Identity<ItemBase> filledMap();

        @NotNull Feature.Identity<ItemBase> fireCharge();

        @NotNull Feature.Identity<ItemBase> fireworkRocket();

        @NotNull Feature.Identity<ItemBase> fireworkStar();

        @NotNull Feature.Identity<ItemBase> fishingRod();

        @NotNull Feature.Identity<ItemBase> flint();

        @NotNull Feature.Identity<ItemBase> flintAndSteel();

        @NotNull Feature.Identity<ItemBase> flowerPot();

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

        @NotNull Feature.Identity<ItemBase> goldenCarrot();

        @NotNull Feature.Identity<ItemBase> goldenChestplate();

        @NotNull Feature.Identity<ItemBase> goldenHelmet();

        @NotNull Feature.Identity<ItemBase> goldenHoe();

        @NotNull Feature.Identity<ItemBase> goldenHorseArmor();

        @NotNull Feature.Identity<ItemBase> goldenLeggings();

        @NotNull Feature.Identity<ItemBase> goldenPickaxe();

        @NotNull Feature.Identity<ItemBase> goldenShovel();

        @NotNull Feature.Identity<ItemBase> goldenSword();

        @NotNull Feature.Identity<ItemBase> granite();

        @NotNull Feature.Identity<ItemBase> grassBlock();

        @NotNull Feature.Identity<ItemBase> gravel();

        @NotNull Feature.Identity<ItemBase> grayBanner();

        @NotNull Feature.Identity<ItemBase> grayCarpet();

        @NotNull Feature.Identity<ItemBase> grayDye();

        @NotNull Feature.Identity<ItemBase> grayStainedGlass();

        @NotNull Feature.Identity<ItemBase> grayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> grayTerracotta();

        @NotNull Feature.Identity<ItemBase> grayWool();

        @NotNull Feature.Identity<ItemBase> greenBanner();

        @NotNull Feature.Identity<ItemBase> greenCarpet();

        @NotNull Feature.Identity<ItemBase> greenDye();

        @NotNull Feature.Identity<ItemBase> greenStainedGlass();

        @NotNull Feature.Identity<ItemBase> greenStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> greenTerracotta();

        @NotNull Feature.Identity<ItemBase> greenWool();

        @NotNull Feature.Identity<ItemBase> gunpowder();

        @NotNull Feature.Identity<ItemBase> hayBlock();

        @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> hopper();

        @NotNull Feature.Identity<ItemBase> hopperMinecart();

        @NotNull Feature.Identity<ItemBase> ice();

        @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedCobblestone();

        @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks();

        @NotNull Feature.Identity<ItemBase> infestedStone();

        @NotNull Feature.Identity<ItemBase> infestedStoneBricks();

        @NotNull Feature.Identity<ItemBase> inkSac();

        @NotNull Feature.Identity<ItemBase> ironAxe();

        @NotNull Feature.Identity<ItemBase> ironBars();

        @NotNull Feature.Identity<ItemBase> ironBlock();

        @NotNull Feature.Identity<ItemBase> ironBoots();

        @NotNull Feature.Identity<ItemBase> ironChestplate();

        @NotNull Feature.Identity<ItemBase> ironDoor();

        @NotNull Feature.Identity<ItemBase> ironHelmet();

        @NotNull Feature.Identity<ItemBase> ironHoe();

        @NotNull Feature.Identity<ItemBase> ironHorseArmor();

        @NotNull Feature.Identity<ItemBase> ironIngot();

        @NotNull Feature.Identity<ItemBase> ironLeggings();

        @NotNull Feature.Identity<ItemBase> ironOre();

        @NotNull Feature.Identity<ItemBase> ironPickaxe();

        @NotNull Feature.Identity<ItemBase> ironShovel();

        @NotNull Feature.Identity<ItemBase> ironSword();

        @NotNull Feature.Identity<ItemBase> ironTrapdoor();

        @NotNull Feature.Identity<ItemBase> itemFrame();

        @NotNull Feature.Identity<ItemBase> jackOLantern();

        @NotNull Feature.Identity<ItemBase> jukebox();

        @NotNull Feature.Identity<ItemBase> jungleBoat();

        @NotNull Feature.Identity<ItemBase> jungleDoor();

        @NotNull Feature.Identity<ItemBase> jungleFence();

        @NotNull Feature.Identity<ItemBase> jungleFenceGate();

        @NotNull Feature.Identity<ItemBase> jungleLeaves();

        @NotNull Feature.Identity<ItemBase> jungleLog();

        @NotNull Feature.Identity<ItemBase> junglePlanks();

        @NotNull Feature.Identity<ItemBase> jungleSapling();

        @NotNull Feature.Identity<ItemBase> jungleSlab();

        @NotNull Feature.Identity<ItemBase> jungleStairs();

        @NotNull Feature.Identity<ItemBase> ladder();

        @NotNull Feature.Identity<ItemBase> lapisBlock();

        @NotNull Feature.Identity<ItemBase> lapisLazuli();

        @NotNull Feature.Identity<ItemBase> lapisOre();

        @NotNull Feature.Identity<ItemBase> largeFern();

        @NotNull Feature.Identity<ItemBase> lavaBucket();

        @NotNull Feature.Identity<ItemBase> lead();

        @NotNull Feature.Identity<ItemBase> leather();

        @NotNull Feature.Identity<ItemBase> leatherBoots();

        @NotNull Feature.Identity<ItemBase> leatherChestplate();

        @NotNull Feature.Identity<ItemBase> leatherHelmet();

        @NotNull Feature.Identity<ItemBase> leatherLeggings();

        @NotNull Feature.Identity<ItemBase> lever();

        @NotNull Feature.Identity<ItemBase> lightBlueBanner();

        @NotNull Feature.Identity<ItemBase> lightBlueCarpet();

        @NotNull Feature.Identity<ItemBase> lightBlueDye();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightBlueTerracotta();

        @NotNull Feature.Identity<ItemBase> lightBlueWool();

        @NotNull Feature.Identity<ItemBase> lightGrayBanner();

        @NotNull Feature.Identity<ItemBase> lightGrayCarpet();

        @NotNull Feature.Identity<ItemBase> lightGrayDye();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass();

        @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> lightGrayTerracotta();

        @NotNull Feature.Identity<ItemBase> lightGrayWool();

        @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate();

        @NotNull Feature.Identity<ItemBase> lilac();

        @NotNull Feature.Identity<ItemBase> lilyPad();

        @NotNull Feature.Identity<ItemBase> limeBanner();

        @NotNull Feature.Identity<ItemBase> limeCarpet();

        @NotNull Feature.Identity<ItemBase> limeDye();

        @NotNull Feature.Identity<ItemBase> limeStainedGlass();

        @NotNull Feature.Identity<ItemBase> limeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> limeTerracotta();

        @NotNull Feature.Identity<ItemBase> limeWool();

        @NotNull Feature.Identity<ItemBase> lingeringPotion();

        @NotNull Feature.Identity<ItemBase> magentaBanner();

        @NotNull Feature.Identity<ItemBase> magentaCarpet();

        @NotNull Feature.Identity<ItemBase> magentaDye();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlass();

        @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> magentaTerracotta();

        @NotNull Feature.Identity<ItemBase> magentaWool();

        @NotNull Feature.Identity<ItemBase> magmaCream();

        @NotNull Feature.Identity<ItemBase> map();

        @NotNull Feature.Identity<ItemBase> melon();

        @NotNull Feature.Identity<ItemBase> melonSeeds();

        @NotNull Feature.Identity<ItemBase> melonSlice();

        @NotNull Feature.Identity<ItemBase> milkBucket();

        @NotNull Feature.Identity<ItemBase> minecart();

        @NotNull Feature.Identity<ItemBase> mossyCobblestone();

        @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall();

        @NotNull Feature.Identity<ItemBase> mossyStoneBricks();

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

        @NotNull Feature.Identity<ItemBase> musicDiscWait();

        @NotNull Feature.Identity<ItemBase> musicDiscWard();

        @NotNull Feature.Identity<ItemBase> mutton();

        @NotNull Feature.Identity<ItemBase> mycelium();

        @NotNull Feature.Identity<ItemBase> nameTag();

        @NotNull Feature.Identity<ItemBase> netherBrick();

        @NotNull Feature.Identity<ItemBase> netherBrickFence();

        @NotNull Feature.Identity<ItemBase> netherBrickSlab();

        @NotNull Feature.Identity<ItemBase> netherBrickStairs();

        @NotNull Feature.Identity<ItemBase> netherBricks();

        @NotNull Feature.Identity<ItemBase> netherQuartzOre();

        @NotNull Feature.Identity<ItemBase> netherStar();

        @NotNull Feature.Identity<ItemBase> netherWart();

        @NotNull Feature.Identity<ItemBase> netherrack();

        @NotNull Feature.Identity<ItemBase> noteBlock();

        @NotNull Feature.Identity<ItemBase> oakBoat();

        @NotNull Feature.Identity<ItemBase> oakButton();

        @NotNull Feature.Identity<ItemBase> oakDoor();

        @NotNull Feature.Identity<ItemBase> oakFence();

        @NotNull Feature.Identity<ItemBase> oakFenceGate();

        @NotNull Feature.Identity<ItemBase> oakLeaves();

        @NotNull Feature.Identity<ItemBase> oakLog();

        @NotNull Feature.Identity<ItemBase> oakPlanks();

        @NotNull Feature.Identity<ItemBase> oakPressurePlate();

        @NotNull Feature.Identity<ItemBase> oakSapling();

        @NotNull Feature.Identity<ItemBase> oakSign();

        @NotNull Feature.Identity<ItemBase> oakSlab();

        @NotNull Feature.Identity<ItemBase> oakStairs();

        @NotNull Feature.Identity<ItemBase> oakTrapdoor();

        @NotNull Feature.Identity<ItemBase> obsidian();

        @NotNull Feature.Identity<ItemBase> orangeBanner();

        @NotNull Feature.Identity<ItemBase> orangeCarpet();

        @NotNull Feature.Identity<ItemBase> orangeDye();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlass();

        @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> orangeTerracotta();

        @NotNull Feature.Identity<ItemBase> orangeTulip();

        @NotNull Feature.Identity<ItemBase> orangeWool();

        @NotNull Feature.Identity<ItemBase> oxeyeDaisy();

        @NotNull Feature.Identity<ItemBase> packedIce();

        @NotNull Feature.Identity<ItemBase> painting();

        @NotNull Feature.Identity<ItemBase> paper();

        @NotNull Feature.Identity<ItemBase> peony();

        @NotNull Feature.Identity<ItemBase> petrifiedOakSlab();

        @NotNull Feature.Identity<ItemBase> pinkBanner();

        @NotNull Feature.Identity<ItemBase> pinkCarpet();

        @NotNull Feature.Identity<ItemBase> pinkDye();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlass();

        @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> pinkTerracotta();

        @NotNull Feature.Identity<ItemBase> pinkTulip();

        @NotNull Feature.Identity<ItemBase> pinkWool();

        @NotNull Feature.Identity<ItemBase> piston();

        @NotNull Feature.Identity<ItemBase> playerHead();

        @NotNull Feature.Identity<ItemBase> podzol();

        @NotNull Feature.Identity<ItemBase> poisonousPotato();

        @NotNull Feature.Identity<ItemBase> polishedAndesite();

        @NotNull Feature.Identity<ItemBase> polishedDiorite();

        @NotNull Feature.Identity<ItemBase> polishedGranite();

        @NotNull Feature.Identity<ItemBase> poppedChorusFruit();

        @NotNull Feature.Identity<ItemBase> poppy();

        @NotNull Feature.Identity<ItemBase> porkchop();

        @NotNull Feature.Identity<ItemBase> potato();

        @NotNull Feature.Identity<ItemBase> potion();

        @NotNull Feature.Identity<ItemBase> poweredRail();

        @NotNull Feature.Identity<ItemBase> prismarine();

        @NotNull Feature.Identity<ItemBase> prismarineBricks();

        @NotNull Feature.Identity<ItemBase> prismarineCrystals();

        @NotNull Feature.Identity<ItemBase> prismarineShard();

        @NotNull Feature.Identity<ItemBase> pufferfish();

        @NotNull Feature.Identity<ItemBase> pumpkinPie();

        @NotNull Feature.Identity<ItemBase> pumpkinSeeds();

        @NotNull Feature.Identity<ItemBase> purpleBanner();

        @NotNull Feature.Identity<ItemBase> purpleCarpet();

        @NotNull Feature.Identity<ItemBase> purpleDye();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlass();

        @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> purpleTerracotta();

        @NotNull Feature.Identity<ItemBase> purpleWool();

        @NotNull Feature.Identity<ItemBase> purpurBlock();

        @NotNull Feature.Identity<ItemBase> purpurPillar();

        @NotNull Feature.Identity<ItemBase> purpurSlab();

        @NotNull Feature.Identity<ItemBase> purpurStairs();

        @NotNull Feature.Identity<ItemBase> quartz();

        @NotNull Feature.Identity<ItemBase> quartzBlock();

        @NotNull Feature.Identity<ItemBase> quartzPillar();

        @NotNull Feature.Identity<ItemBase> quartzSlab();

        @NotNull Feature.Identity<ItemBase> quartzStairs();

        @NotNull Feature.Identity<ItemBase> rabbit();

        @NotNull Feature.Identity<ItemBase> rabbitFoot();

        @NotNull Feature.Identity<ItemBase> rabbitHide();

        @NotNull Feature.Identity<ItemBase> rabbitStew();

        @NotNull Feature.Identity<ItemBase> rail();

        @NotNull Feature.Identity<ItemBase> redBanner();

        @NotNull Feature.Identity<ItemBase> redBed();

        @NotNull Feature.Identity<ItemBase> redCarpet();

        @NotNull Feature.Identity<ItemBase> redDye();

        @NotNull Feature.Identity<ItemBase> redMushroom();

        @NotNull Feature.Identity<ItemBase> redMushroomBlock();

        @NotNull Feature.Identity<ItemBase> redSand();

        @NotNull Feature.Identity<ItemBase> redSandstone();

        @NotNull Feature.Identity<ItemBase> redSandstoneSlab();

        @NotNull Feature.Identity<ItemBase> redSandstoneStairs();

        @NotNull Feature.Identity<ItemBase> redStainedGlass();

        @NotNull Feature.Identity<ItemBase> redStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> redTerracotta();

        @NotNull Feature.Identity<ItemBase> redTulip();

        @NotNull Feature.Identity<ItemBase> redWool();

        @NotNull Feature.Identity<ItemBase> redstone();

        @NotNull Feature.Identity<ItemBase> redstoneBlock();

        @NotNull Feature.Identity<ItemBase> redstoneLamp();

        @NotNull Feature.Identity<ItemBase> redstoneOre();

        @NotNull Feature.Identity<ItemBase> redstoneTorch();

        @NotNull Feature.Identity<ItemBase> repeater();

        @NotNull Feature.Identity<ItemBase> repeatingCommandBlock();

        @NotNull Feature.Identity<ItemBase> roseBush();

        @NotNull Feature.Identity<ItemBase> rottenFlesh();

        @NotNull Feature.Identity<ItemBase> saddle();

        @NotNull Feature.Identity<ItemBase> salmon();

        @NotNull Feature.Identity<ItemBase> sand();

        @NotNull Feature.Identity<ItemBase> sandstone();

        @NotNull Feature.Identity<ItemBase> sandstoneSlab();

        @NotNull Feature.Identity<ItemBase> sandstoneStairs();

        @NotNull Feature.Identity<ItemBase> seaLantern();

        @NotNull Feature.Identity<ItemBase> shears();

        @NotNull Feature.Identity<ItemBase> shield();

        @NotNull Feature.Identity<ItemBase> shortGrass();

        @NotNull Feature.Identity<ItemBase> skeletonSkull();

        @NotNull Feature.Identity<ItemBase> slimeBall();

        @NotNull Feature.Identity<ItemBase> slimeBlock();

        @NotNull Feature.Identity<ItemBase> smoothStoneSlab();

        @NotNull Feature.Identity<ItemBase> snow();

        @NotNull Feature.Identity<ItemBase> snowBlock();

        @NotNull Feature.Identity<ItemBase> snowball();

        @NotNull Feature.Identity<ItemBase> soulSand();

        @NotNull Feature.Identity<ItemBase> spawner();

        @NotNull Feature.Identity<ItemBase> spectralArrow();

        @NotNull Feature.Identity<ItemBase> spiderEye();

        @NotNull Feature.Identity<ItemBase> splashPotion();

        @NotNull Feature.Identity<ItemBase> sponge();

        @NotNull Feature.Identity<ItemBase> spruceBoat();

        @NotNull Feature.Identity<ItemBase> spruceDoor();

        @NotNull Feature.Identity<ItemBase> spruceFence();

        @NotNull Feature.Identity<ItemBase> spruceFenceGate();

        @NotNull Feature.Identity<ItemBase> spruceLeaves();

        @NotNull Feature.Identity<ItemBase> spruceLog();

        @NotNull Feature.Identity<ItemBase> sprucePlanks();

        @NotNull Feature.Identity<ItemBase> spruceSapling();

        @NotNull Feature.Identity<ItemBase> spruceSlab();

        @NotNull Feature.Identity<ItemBase> spruceStairs();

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

        @NotNull Feature.Identity<ItemBase> sunflower();

        @NotNull Feature.Identity<ItemBase> tallGrass();

        @NotNull Feature.Identity<ItemBase> terracotta();

        @NotNull Feature.Identity<ItemBase> tippedArrow();

        @NotNull Feature.Identity<ItemBase> tnt();

        @NotNull Feature.Identity<ItemBase> tntMinecart();

        @NotNull Feature.Identity<ItemBase> torch();

        @NotNull Feature.Identity<ItemBase> trappedChest();

        @NotNull Feature.Identity<ItemBase> tripwireHook();

        @NotNull Feature.Identity<ItemBase> tropicalFish();

        @NotNull Feature.Identity<ItemBase> vine();

        @NotNull Feature.Identity<ItemBase> waterBucket();

        @NotNull Feature.Identity<ItemBase> wetSponge();

        @NotNull Feature.Identity<ItemBase> wheat();

        @NotNull Feature.Identity<ItemBase> wheatSeeds();

        @NotNull Feature.Identity<ItemBase> whiteBanner();

        @NotNull Feature.Identity<ItemBase> whiteCarpet();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlass();

        @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> whiteTerracotta();

        @NotNull Feature.Identity<ItemBase> whiteTulip();

        @NotNull Feature.Identity<ItemBase> whiteWool();

        @NotNull Feature.Identity<ItemBase> witherSkeletonSkull();

        @NotNull Feature.Identity<ItemBase> witherSpawnEgg();

        @NotNull Feature.Identity<ItemBase> woodenAxe();

        @NotNull Feature.Identity<ItemBase> woodenHoe();

        @NotNull Feature.Identity<ItemBase> woodenPickaxe();

        @NotNull Feature.Identity<ItemBase> woodenShovel();

        @NotNull Feature.Identity<ItemBase> woodenSword();

        @NotNull Feature.Identity<ItemBase> writableBook();

        @NotNull Feature.Identity<ItemBase> writtenBook();

        @NotNull Feature.Identity<ItemBase> yellowBanner();

        @NotNull Feature.Identity<ItemBase> yellowCarpet();

        @NotNull Feature.Identity<ItemBase> yellowDye();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlass();

        @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane();

        @NotNull Feature.Identity<ItemBase> yellowTerracotta();

        @NotNull Feature.Identity<ItemBase> yellowWool();

        @NotNull Feature.Identity<ItemBase> zombieHead();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft182Platform.Entities {

        @NotNull Feature.Identity<EntityBase> dragonFireball();

        @NotNull Feature.Identity<EntityBase> experienceOrb();

        @NotNull Feature.Identity<EntityBase> shulker();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft180Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> blockAnvilBreak();

        @NotNull Feature.Identity<SoundBase> blockAnvilFall();

        @NotNull Feature.Identity<SoundBase> blockAnvilHit();

        @NotNull Feature.Identity<SoundBase> blockAnvilPlace();

        @NotNull Feature.Identity<SoundBase> blockAnvilStep();

        @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew();

        @NotNull Feature.Identity<SoundBase> blockChestClose();

        @NotNull Feature.Identity<SoundBase> blockChestLocked();

        @NotNull Feature.Identity<SoundBase> blockChestOpen();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> blockComparatorClick();

        @NotNull Feature.Identity<SoundBase> blockDispenserFail();

        @NotNull Feature.Identity<SoundBase> blockDispenserLaunch();

        @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> blockFenceGateClose();

        @NotNull Feature.Identity<SoundBase> blockFenceGateOpen();

        @NotNull Feature.Identity<SoundBase> blockFireExtinguish();

        @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> blockGlassFall();

        @NotNull Feature.Identity<SoundBase> blockGlassHit();

        @NotNull Feature.Identity<SoundBase> blockGlassPlace();

        @NotNull Feature.Identity<SoundBase> blockGlassStep();

        @NotNull Feature.Identity<SoundBase> blockGrassFall();

        @NotNull Feature.Identity<SoundBase> blockGrassHit();

        @NotNull Feature.Identity<SoundBase> blockGrassPlace();

        @NotNull Feature.Identity<SoundBase> blockGravelFall();

        @NotNull Feature.Identity<SoundBase> blockGravelHit();

        @NotNull Feature.Identity<SoundBase> blockGravelPlace();

        @NotNull Feature.Identity<SoundBase> blockIronDoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronDoorOpen();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockLadderBreak();

        @NotNull Feature.Identity<SoundBase> blockLadderFall();

        @NotNull Feature.Identity<SoundBase> blockLadderHit();

        @NotNull Feature.Identity<SoundBase> blockLadderPlace();

        @NotNull Feature.Identity<SoundBase> blockLeverClick();

        @NotNull Feature.Identity<SoundBase> blockLilyPadPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalBreak();

        @NotNull Feature.Identity<SoundBase> blockMetalFall();

        @NotNull Feature.Identity<SoundBase> blockMetalHit();

        @NotNull Feature.Identity<SoundBase> blockMetalPlace();

        @NotNull Feature.Identity<SoundBase> blockMetalStep();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout();

        @NotNull Feature.Identity<SoundBase> blockSandFall();

        @NotNull Feature.Identity<SoundBase> blockSandHit();

        @NotNull Feature.Identity<SoundBase> blockSandPlace();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep();

        @NotNull Feature.Identity<SoundBase> blockSnowFall();

        @NotNull Feature.Identity<SoundBase> blockSnowHit();

        @NotNull Feature.Identity<SoundBase> blockSnowPlace();

        @NotNull Feature.Identity<SoundBase> blockStoneFall();

        @NotNull Feature.Identity<SoundBase> blockStoneHit();

        @NotNull Feature.Identity<SoundBase> blockStonePlace();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockTripwireAttach();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOff();

        @NotNull Feature.Identity<SoundBase> blockTripwireClickOn();

        @NotNull Feature.Identity<SoundBase> blockTripwireDetach();

        @NotNull Feature.Identity<SoundBase> blockWoodFall();

        @NotNull Feature.Identity<SoundBase> blockWoodHit();

        @NotNull Feature.Identity<SoundBase> blockWoodPlace();

        @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOff();

        @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOn();

        @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> blockWoolFall();

        @NotNull Feature.Identity<SoundBase> blockWoolHit();

        @NotNull Feature.Identity<SoundBase> blockWoolPlace();

        @NotNull Feature.Identity<SoundBase> enchantThornsHit();

        @NotNull Feature.Identity<SoundBase> entityArmorStandBreak();

        @NotNull Feature.Identity<SoundBase> entityArmorStandFall();

        @NotNull Feature.Identity<SoundBase> entityArmorStandHit();

        @NotNull Feature.Identity<SoundBase> entityArmorStandPlace();

        @NotNull Feature.Identity<SoundBase> entityBlazeBurn();

        @NotNull Feature.Identity<SoundBase> entityBlazeShoot();

        @NotNull Feature.Identity<SoundBase> entityCatDeath();

        @NotNull Feature.Identity<SoundBase> entityChickenDeath();

        @NotNull Feature.Identity<SoundBase> entityCowDeath();

        @NotNull Feature.Identity<SoundBase> entityCowMilk();

        @NotNull Feature.Identity<SoundBase> entityDonkeyChest();

        @NotNull Feature.Identity<SoundBase> entityDragonFireballExplode();

        @NotNull Feature.Identity<SoundBase> entityEggThrow();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> entityElderGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonAmbient();

        @NotNull Feature.Identity<SoundBase> entityEnderDragonShoot();

        @NotNull Feature.Identity<SoundBase> entityEnderEyeLaunch();

        @NotNull Feature.Identity<SoundBase> entityEnderPearlThrow();

        @NotNull Feature.Identity<SoundBase> entityEndermiteAmbient();

        @NotNull Feature.Identity<SoundBase> entityEndermiteDeath();

        @NotNull Feature.Identity<SoundBase> entityEndermiteHurt();

        @NotNull Feature.Identity<SoundBase> entityEndermiteStep();

        @NotNull Feature.Identity<SoundBase> entityExperienceBottleThrow();

        @NotNull Feature.Identity<SoundBase> entityFireworkRocketShoot();

        @NotNull Feature.Identity<SoundBase> entityFishingBobberThrow();

        @NotNull Feature.Identity<SoundBase> entityGenericBurn();

        @NotNull Feature.Identity<SoundBase> entityGenericExtinguishFire();

        @NotNull Feature.Identity<SoundBase> entityHorseEat();

        @NotNull Feature.Identity<SoundBase> entityItemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> entityItemFrameBreak();

        @NotNull Feature.Identity<SoundBase> entityItemFramePlace();

        @NotNull Feature.Identity<SoundBase> entityItemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> entityItemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> entityLeashKnotBreak();

        @NotNull Feature.Identity<SoundBase> entityLeashKnotPlace();

        @NotNull Feature.Identity<SoundBase> entityLightningBoltImpact();

        @NotNull Feature.Identity<SoundBase> entityLingeringPotionThrow();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeath();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeathSmall();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurt();

        @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurtSmall();

        @NotNull Feature.Identity<SoundBase> entityMooshroomShear();

        @NotNull Feature.Identity<SoundBase> entityMuleAmbient();

        @NotNull Feature.Identity<SoundBase> entityMuleDeath();

        @NotNull Feature.Identity<SoundBase> entityMuleHurt();

        @NotNull Feature.Identity<SoundBase> entityPaintingBreak();

        @NotNull Feature.Identity<SoundBase> entityPaintingPlace();

        @NotNull Feature.Identity<SoundBase> entityPigHurt();

        @NotNull Feature.Identity<SoundBase> entityPigSaddle();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackCrit();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackKnockback();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackNodamage();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackStrong();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackSweep();

        @NotNull Feature.Identity<SoundBase> entityPlayerAttackWeak();

        @NotNull Feature.Identity<SoundBase> entityPlayerBreath();

        @NotNull Feature.Identity<SoundBase> entityRabbitAttack();

        @NotNull Feature.Identity<SoundBase> entitySheepDeath();

        @NotNull Feature.Identity<SoundBase> entitySheepHurt();

        @NotNull Feature.Identity<SoundBase> entityShulkerAmbient();

        @NotNull Feature.Identity<SoundBase> entityShulkerClose();

        @NotNull Feature.Identity<SoundBase> entityShulkerDeath();

        @NotNull Feature.Identity<SoundBase> entityShulkerHurt();

        @NotNull Feature.Identity<SoundBase> entityShulkerHurtClosed();

        @NotNull Feature.Identity<SoundBase> entityShulkerOpen();

        @NotNull Feature.Identity<SoundBase> entityShulkerShoot();

        @NotNull Feature.Identity<SoundBase> entityShulkerTeleport();

        @NotNull Feature.Identity<SoundBase> entityShulkerBulletHit();

        @NotNull Feature.Identity<SoundBase> entityShulkerBulletHurt();

        @NotNull Feature.Identity<SoundBase> entitySkeletonShoot();

        @NotNull Feature.Identity<SoundBase> entitySlimeDeath();

        @NotNull Feature.Identity<SoundBase> entitySlimeDeathSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeHurt();

        @NotNull Feature.Identity<SoundBase> entitySlimeHurtSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeJump();

        @NotNull Feature.Identity<SoundBase> entitySlimeJumpSmall();

        @NotNull Feature.Identity<SoundBase> entitySlimeSquish();

        @NotNull Feature.Identity<SoundBase> entitySlimeSquishSmall();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt();

        @NotNull Feature.Identity<SoundBase> entitySnowGolemShoot();

        @NotNull Feature.Identity<SoundBase> entitySnowballThrow();

        @NotNull Feature.Identity<SoundBase> entitySpiderHurt();

        @NotNull Feature.Identity<SoundBase> entitySplashPotionThrow();

        @NotNull Feature.Identity<SoundBase> entitySquidAmbient();

        @NotNull Feature.Identity<SoundBase> entitySquidDeath();

        @NotNull Feature.Identity<SoundBase> entitySquidHurt();

        @NotNull Feature.Identity<SoundBase> entityWitchAmbient();

        @NotNull Feature.Identity<SoundBase> entityWitchDeath();

        @NotNull Feature.Identity<SoundBase> entityWitchDrink();

        @NotNull Feature.Identity<SoundBase> entityWitchHurt();

        @NotNull Feature.Identity<SoundBase> entityWitchThrow();

        @NotNull Feature.Identity<SoundBase> entityWitherBreakBlock();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipChain();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipGold();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipIron();

        @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather();

        @NotNull Feature.Identity<SoundBase> itemBottleFill();

        @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> itemBucketEmpty();

        @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> itemBucketFill();

        @NotNull Feature.Identity<SoundBase> itemBucketFillLava();

        @NotNull Feature.Identity<SoundBase> itemChorusFruitTeleport();

        @NotNull Feature.Identity<SoundBase> itemElytraFlying();

        @NotNull Feature.Identity<SoundBase> itemHoeTill();

        @NotNull Feature.Identity<SoundBase> itemShieldBlock();

        @NotNull Feature.Identity<SoundBase> itemShieldBreak();

        @NotNull Feature.Identity<SoundBase> itemShovelFlatten();

        @NotNull Feature.Identity<SoundBase> weatherRain();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft180Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> damageIndicator();

        @NotNull Feature.Identity<ParticleBase> dragonBreath();

        @NotNull Feature.Identity<ParticleBase> endRod();

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Feature.Identity<LootBase> blocksAcaciaDoor();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFence();

        @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves();

        @NotNull Feature.Identity<LootBase> blocksAcaciaLog();

        @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksAcaciaSlab();

        @NotNull Feature.Identity<LootBase> blocksAcaciaStairs();

        @NotNull Feature.Identity<LootBase> blocksAcaciaWood();

        @NotNull Feature.Identity<LootBase> blocksActivatorRail();

        @NotNull Feature.Identity<LootBase> blocksAllium();

        @NotNull Feature.Identity<LootBase> blocksAndesite();

        @NotNull Feature.Identity<LootBase> blocksAnvil();

        @NotNull Feature.Identity<LootBase> blocksAzureBluet();

        @NotNull Feature.Identity<LootBase> blocksBeacon();

        @NotNull Feature.Identity<LootBase> blocksBeetroots();

        @NotNull Feature.Identity<LootBase> blocksBirchDoor();

        @NotNull Feature.Identity<LootBase> blocksBirchFence();

        @NotNull Feature.Identity<LootBase> blocksBirchFenceGate();

        @NotNull Feature.Identity<LootBase> blocksBirchLeaves();

        @NotNull Feature.Identity<LootBase> blocksBirchLog();

        @NotNull Feature.Identity<LootBase> blocksBirchPlanks();

        @NotNull Feature.Identity<LootBase> blocksBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksBirchSlab();

        @NotNull Feature.Identity<LootBase> blocksBirchStairs();

        @NotNull Feature.Identity<LootBase> blocksBirchWood();

        @NotNull Feature.Identity<LootBase> blocksBlackCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlackTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlackWool();

        @NotNull Feature.Identity<LootBase> blocksBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksBlueOrchid();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBlueWool();

        @NotNull Feature.Identity<LootBase> blocksBookshelf();

        @NotNull Feature.Identity<LootBase> blocksBrewingStand();

        @NotNull Feature.Identity<LootBase> blocksBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksBricks();

        @NotNull Feature.Identity<LootBase> blocksBrownCarpet();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksBrownMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksBrownTerracotta();

        @NotNull Feature.Identity<LootBase> blocksBrownWool();

        @NotNull Feature.Identity<LootBase> blocksCactus();

        @NotNull Feature.Identity<LootBase> blocksCake();

        @NotNull Feature.Identity<LootBase> blocksCarrots();

        @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin();

        @NotNull Feature.Identity<LootBase> blocksCauldron();

        @NotNull Feature.Identity<LootBase> blocksChest();

        @NotNull Feature.Identity<LootBase> blocksChippedAnvil();

        @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledSandstone();

        @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksChorusFlower();

        @NotNull Feature.Identity<LootBase> blocksChorusPlant();

        @NotNull Feature.Identity<LootBase> blocksClay();

        @NotNull Feature.Identity<LootBase> blocksCoalBlock();

        @NotNull Feature.Identity<LootBase> blocksCoalOre();

        @NotNull Feature.Identity<LootBase> blocksCoarseDirt();

        @NotNull Feature.Identity<LootBase> blocksCobblestone();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs();

        @NotNull Feature.Identity<LootBase> blocksCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksCobweb();

        @NotNull Feature.Identity<LootBase> blocksCocoa();

        @NotNull Feature.Identity<LootBase> blocksComparator();

        @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCraftingTable();

        @NotNull Feature.Identity<LootBase> blocksCreeperHead();

        @NotNull Feature.Identity<LootBase> blocksCutRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksCutSandstone();

        @NotNull Feature.Identity<LootBase> blocksCyanCarpet();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksCyanTerracotta();

        @NotNull Feature.Identity<LootBase> blocksCyanWool();

        @NotNull Feature.Identity<LootBase> blocksDamagedAnvil();

        @NotNull Feature.Identity<LootBase> blocksDandelion();

        @NotNull Feature.Identity<LootBase> blocksDarkOakDoor();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFence();

        @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksDarkOakLog();

        @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksDarkOakSlab();

        @NotNull Feature.Identity<LootBase> blocksDarkOakStairs();

        @NotNull Feature.Identity<LootBase> blocksDarkOakWood();

        @NotNull Feature.Identity<LootBase> blocksDarkPrismarine();

        @NotNull Feature.Identity<LootBase> blocksDaylightDetector();

        @NotNull Feature.Identity<LootBase> blocksDeadBush();

        @NotNull Feature.Identity<LootBase> blocksDetectorRail();

        @NotNull Feature.Identity<LootBase> blocksDiamondBlock();

        @NotNull Feature.Identity<LootBase> blocksDiamondOre();

        @NotNull Feature.Identity<LootBase> blocksDiorite();

        @NotNull Feature.Identity<LootBase> blocksDirt();

        @NotNull Feature.Identity<LootBase> blocksDirtPath();

        @NotNull Feature.Identity<LootBase> blocksDispenser();

        @NotNull Feature.Identity<LootBase> blocksDragonEgg();

        @NotNull Feature.Identity<LootBase> blocksDropper();

        @NotNull Feature.Identity<LootBase> blocksEmeraldBlock();

        @NotNull Feature.Identity<LootBase> blocksEmeraldOre();

        @NotNull Feature.Identity<LootBase> blocksEnchantingTable();

        @NotNull Feature.Identity<LootBase> blocksEndRod();

        @NotNull Feature.Identity<LootBase> blocksEndStone();

        @NotNull Feature.Identity<LootBase> blocksEndStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksEnderChest();

        @NotNull Feature.Identity<LootBase> blocksFarmland();

        @NotNull Feature.Identity<LootBase> blocksFern();

        @NotNull Feature.Identity<LootBase> blocksFire();

        @NotNull Feature.Identity<LootBase> blocksFlowerPot();

        @NotNull Feature.Identity<LootBase> blocksFrostedIce();

        @NotNull Feature.Identity<LootBase> blocksFurnace();

        @NotNull Feature.Identity<LootBase> blocksGlass();

        @NotNull Feature.Identity<LootBase> blocksGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGlowstone();

        @NotNull Feature.Identity<LootBase> blocksGoldBlock();

        @NotNull Feature.Identity<LootBase> blocksGoldOre();

        @NotNull Feature.Identity<LootBase> blocksGranite();

        @NotNull Feature.Identity<LootBase> blocksGrassBlock();

        @NotNull Feature.Identity<LootBase> blocksGravel();

        @NotNull Feature.Identity<LootBase> blocksGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGrayWool();

        @NotNull Feature.Identity<LootBase> blocksGreenCarpet();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksGreenTerracotta();

        @NotNull Feature.Identity<LootBase> blocksGreenWool();

        @NotNull Feature.Identity<LootBase> blocksHayBlock();

        @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksHopper();

        @NotNull Feature.Identity<LootBase> blocksIce();

        @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone();

        @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksInfestedStone();

        @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksIronBars();

        @NotNull Feature.Identity<LootBase> blocksIronBlock();

        @NotNull Feature.Identity<LootBase> blocksIronDoor();

        @NotNull Feature.Identity<LootBase> blocksIronOre();

        @NotNull Feature.Identity<LootBase> blocksIronTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksJackOLantern();

        @NotNull Feature.Identity<LootBase> blocksJukebox();

        @NotNull Feature.Identity<LootBase> blocksJungleDoor();

        @NotNull Feature.Identity<LootBase> blocksJungleFence();

        @NotNull Feature.Identity<LootBase> blocksJungleFenceGate();

        @NotNull Feature.Identity<LootBase> blocksJungleLeaves();

        @NotNull Feature.Identity<LootBase> blocksJungleLog();

        @NotNull Feature.Identity<LootBase> blocksJunglePlanks();

        @NotNull Feature.Identity<LootBase> blocksJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksJungleSlab();

        @NotNull Feature.Identity<LootBase> blocksJungleStairs();

        @NotNull Feature.Identity<LootBase> blocksJungleWood();

        @NotNull Feature.Identity<LootBase> blocksLadder();

        @NotNull Feature.Identity<LootBase> blocksLapisBlock();

        @NotNull Feature.Identity<LootBase> blocksLapisOre();

        @NotNull Feature.Identity<LootBase> blocksLargeFern();

        @NotNull Feature.Identity<LootBase> blocksLever();

        @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightBlueWool();

        @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLightGrayWool();

        @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksLilac();

        @NotNull Feature.Identity<LootBase> blocksLilyPad();

        @NotNull Feature.Identity<LootBase> blocksLimeCarpet();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksLimeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksLimeWool();

        @NotNull Feature.Identity<LootBase> blocksMagentaCarpet();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta();

        @NotNull Feature.Identity<LootBase> blocksMagentaWool();

        @NotNull Feature.Identity<LootBase> blocksMelon();

        @NotNull Feature.Identity<LootBase> blocksMelonStem();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestone();

        @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksMushroomStem();

        @NotNull Feature.Identity<LootBase> blocksMycelium();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickFence();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksNetherBricks();

        @NotNull Feature.Identity<LootBase> blocksNetherPortal();

        @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre();

        @NotNull Feature.Identity<LootBase> blocksNetherWart();

        @NotNull Feature.Identity<LootBase> blocksNetherrack();

        @NotNull Feature.Identity<LootBase> blocksNoteBlock();

        @NotNull Feature.Identity<LootBase> blocksOakButton();

        @NotNull Feature.Identity<LootBase> blocksOakDoor();

        @NotNull Feature.Identity<LootBase> blocksOakFence();

        @NotNull Feature.Identity<LootBase> blocksOakFenceGate();

        @NotNull Feature.Identity<LootBase> blocksOakLeaves();

        @NotNull Feature.Identity<LootBase> blocksOakLog();

        @NotNull Feature.Identity<LootBase> blocksOakPlanks();

        @NotNull Feature.Identity<LootBase> blocksOakPressurePlate();

        @NotNull Feature.Identity<LootBase> blocksOakSapling();

        @NotNull Feature.Identity<LootBase> blocksOakSign();

        @NotNull Feature.Identity<LootBase> blocksOakSlab();

        @NotNull Feature.Identity<LootBase> blocksOakStairs();

        @NotNull Feature.Identity<LootBase> blocksOakTrapdoor();

        @NotNull Feature.Identity<LootBase> blocksOakWood();

        @NotNull Feature.Identity<LootBase> blocksObsidian();

        @NotNull Feature.Identity<LootBase> blocksOrangeCarpet();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta();

        @NotNull Feature.Identity<LootBase> blocksOrangeTulip();

        @NotNull Feature.Identity<LootBase> blocksOrangeWool();

        @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy();

        @NotNull Feature.Identity<LootBase> blocksPackedIce();

        @NotNull Feature.Identity<LootBase> blocksPeony();

        @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab();

        @NotNull Feature.Identity<LootBase> blocksPinkCarpet();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPinkTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPinkTulip();

        @NotNull Feature.Identity<LootBase> blocksPinkWool();

        @NotNull Feature.Identity<LootBase> blocksPiston();

        @NotNull Feature.Identity<LootBase> blocksPlayerHead();

        @NotNull Feature.Identity<LootBase> blocksPodzol();

        @NotNull Feature.Identity<LootBase> blocksPolishedAndesite();

        @NotNull Feature.Identity<LootBase> blocksPolishedDiorite();

        @NotNull Feature.Identity<LootBase> blocksPolishedGranite();

        @NotNull Feature.Identity<LootBase> blocksPoppy();

        @NotNull Feature.Identity<LootBase> blocksPotatoes();

        @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedCactus();

        @NotNull Feature.Identity<LootBase> blocksPottedDandelion();

        @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedDeadBush();

        @NotNull Feature.Identity<LootBase> blocksPottedFern();

        @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedOakSapling();

        @NotNull Feature.Identity<LootBase> blocksPottedPoppy();

        @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksPoweredRail();

        @NotNull Feature.Identity<LootBase> blocksPrismarine();

        @NotNull Feature.Identity<LootBase> blocksPrismarineBricks();

        @NotNull Feature.Identity<LootBase> blocksPumpkinStem();

        @NotNull Feature.Identity<LootBase> blocksPurpleCarpet();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta();

        @NotNull Feature.Identity<LootBase> blocksPurpleWool();

        @NotNull Feature.Identity<LootBase> blocksPurpurBlock();

        @NotNull Feature.Identity<LootBase> blocksPurpurPillar();

        @NotNull Feature.Identity<LootBase> blocksPurpurSlab();

        @NotNull Feature.Identity<LootBase> blocksPurpurStairs();

        @NotNull Feature.Identity<LootBase> blocksQuartzBlock();

        @NotNull Feature.Identity<LootBase> blocksQuartzPillar();

        @NotNull Feature.Identity<LootBase> blocksQuartzSlab();

        @NotNull Feature.Identity<LootBase> blocksQuartzStairs();

        @NotNull Feature.Identity<LootBase> blocksRail();

        @NotNull Feature.Identity<LootBase> blocksRedBed();

        @NotNull Feature.Identity<LootBase> blocksRedCarpet();

        @NotNull Feature.Identity<LootBase> blocksRedMushroom();

        @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock();

        @NotNull Feature.Identity<LootBase> blocksRedSand();

        @NotNull Feature.Identity<LootBase> blocksRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksRedTerracotta();

        @NotNull Feature.Identity<LootBase> blocksRedTulip();

        @NotNull Feature.Identity<LootBase> blocksRedWool();

        @NotNull Feature.Identity<LootBase> blocksRedstoneBlock();

        @NotNull Feature.Identity<LootBase> blocksRedstoneLamp();

        @NotNull Feature.Identity<LootBase> blocksRedstoneOre();

        @NotNull Feature.Identity<LootBase> blocksRedstoneTorch();

        @NotNull Feature.Identity<LootBase> blocksRedstoneWire();

        @NotNull Feature.Identity<LootBase> blocksRepeater();

        @NotNull Feature.Identity<LootBase> blocksRoseBush();

        @NotNull Feature.Identity<LootBase> blocksSand();

        @NotNull Feature.Identity<LootBase> blocksSandstone();

        @NotNull Feature.Identity<LootBase> blocksSandstoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSeaLantern();

        @NotNull Feature.Identity<LootBase> blocksShortGrass();

        @NotNull Feature.Identity<LootBase> blocksSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksSlimeBlock();

        @NotNull Feature.Identity<LootBase> blocksSmoothQuartz();

        @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothSandstone();

        @NotNull Feature.Identity<LootBase> blocksSmoothStone();

        @NotNull Feature.Identity<LootBase> blocksSmoothStoneSlab();

        @NotNull Feature.Identity<LootBase> blocksSnow();

        @NotNull Feature.Identity<LootBase> blocksSnowBlock();

        @NotNull Feature.Identity<LootBase> blocksSoulSand();

        @NotNull Feature.Identity<LootBase> blocksSpawner();

        @NotNull Feature.Identity<LootBase> blocksSponge();

        @NotNull Feature.Identity<LootBase> blocksSpruceDoor();

        @NotNull Feature.Identity<LootBase> blocksSpruceFence();

        @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate();

        @NotNull Feature.Identity<LootBase> blocksSpruceLeaves();

        @NotNull Feature.Identity<LootBase> blocksSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksSprucePlanks();

        @NotNull Feature.Identity<LootBase> blocksSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksSpruceSlab();

        @NotNull Feature.Identity<LootBase> blocksSpruceStairs();

        @NotNull Feature.Identity<LootBase> blocksSpruceWood();

        @NotNull Feature.Identity<LootBase> blocksStickyPiston();

        @NotNull Feature.Identity<LootBase> blocksStone();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab();

        @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs();

        @NotNull Feature.Identity<LootBase> blocksStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksStoneButton();

        @NotNull Feature.Identity<LootBase> blocksStonePressurePlate();

        @NotNull Feature.Identity<LootBase> blocksSugarCane();

        @NotNull Feature.Identity<LootBase> blocksSunflower();

        @NotNull Feature.Identity<LootBase> blocksTallGrass();

        @NotNull Feature.Identity<LootBase> blocksTerracotta();

        @NotNull Feature.Identity<LootBase> blocksTnt();

        @NotNull Feature.Identity<LootBase> blocksTorch();

        @NotNull Feature.Identity<LootBase> blocksTrappedChest();

        @NotNull Feature.Identity<LootBase> blocksTripwire();

        @NotNull Feature.Identity<LootBase> blocksTripwireHook();

        @NotNull Feature.Identity<LootBase> blocksVine();

        @NotNull Feature.Identity<LootBase> blocksWaterCauldron();

        @NotNull Feature.Identity<LootBase> blocksWetSponge();

        @NotNull Feature.Identity<LootBase> blocksWheat();

        @NotNull Feature.Identity<LootBase> blocksWhiteBanner();

        @NotNull Feature.Identity<LootBase> blocksWhiteCarpet();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta();

        @NotNull Feature.Identity<LootBase> blocksWhiteTulip();

        @NotNull Feature.Identity<LootBase> blocksWhiteWool();

        @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull();

        @NotNull Feature.Identity<LootBase> blocksYellowCarpet();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass();

        @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane();

        @NotNull Feature.Identity<LootBase> blocksYellowTerracotta();

        @NotNull Feature.Identity<LootBase> blocksYellowWool();

        @NotNull Feature.Identity<LootBase> blocksZombieHead();

        @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft();

        @NotNull Feature.Identity<LootBase> chestsDesertPyramid();

        @NotNull Feature.Identity<LootBase> chestsEndCityTreasure();

        @NotNull Feature.Identity<LootBase> chestsIglooChest();

        @NotNull Feature.Identity<LootBase> chestsJungleTemple();

        @NotNull Feature.Identity<LootBase> chestsNetherBridge();

        @NotNull Feature.Identity<LootBase> chestsSimpleDungeon();

        @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCorridor();

        @NotNull Feature.Identity<LootBase> chestsStrongholdCrossing();

        @NotNull Feature.Identity<LootBase> chestsStrongholdLibrary();

        @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith();

        @NotNull Feature.Identity<LootBase> entitiesBat();

        @NotNull Feature.Identity<LootBase> entitiesBlaze();

        @NotNull Feature.Identity<LootBase> entitiesCaveSpider();

        @NotNull Feature.Identity<LootBase> entitiesChicken();

        @NotNull Feature.Identity<LootBase> entitiesCow();

        @NotNull Feature.Identity<LootBase> entitiesCreeper();

        @NotNull Feature.Identity<LootBase> entitiesElderGuardian();

        @NotNull Feature.Identity<LootBase> entitiesEnderman();

        @NotNull Feature.Identity<LootBase> entitiesEndermite();

        @NotNull Feature.Identity<LootBase> entitiesGhast();

        @NotNull Feature.Identity<LootBase> entitiesGiant();

        @NotNull Feature.Identity<LootBase> entitiesGuardian();

        @NotNull Feature.Identity<LootBase> entitiesHorse();

        @NotNull Feature.Identity<LootBase> entitiesIronGolem();

        @NotNull Feature.Identity<LootBase> entitiesMagmaCube();

        @NotNull Feature.Identity<LootBase> entitiesMooshroom();

        @NotNull Feature.Identity<LootBase> entitiesOcelot();

        @NotNull Feature.Identity<LootBase> entitiesPig();

        @NotNull Feature.Identity<LootBase> entitiesRabbit();

        @NotNull Feature.Identity<LootBase> entitiesSheep();

        @NotNull Feature.Identity<LootBase> entitiesSheepBlack();

        @NotNull Feature.Identity<LootBase> entitiesSheepBlue();

        @NotNull Feature.Identity<LootBase> entitiesSheepBrown();

        @NotNull Feature.Identity<LootBase> entitiesSheepCyan();

        @NotNull Feature.Identity<LootBase> entitiesSheepGray();

        @NotNull Feature.Identity<LootBase> entitiesSheepGreen();

        @NotNull Feature.Identity<LootBase> entitiesSheepLightBlue();

        @NotNull Feature.Identity<LootBase> entitiesSheepLightGray();

        @NotNull Feature.Identity<LootBase> entitiesSheepLime();

        @NotNull Feature.Identity<LootBase> entitiesSheepMagenta();

        @NotNull Feature.Identity<LootBase> entitiesSheepOrange();

        @NotNull Feature.Identity<LootBase> entitiesSheepPink();

        @NotNull Feature.Identity<LootBase> entitiesSheepPurple();

        @NotNull Feature.Identity<LootBase> entitiesSheepRed();

        @NotNull Feature.Identity<LootBase> entitiesSheepWhite();

        @NotNull Feature.Identity<LootBase> entitiesSheepYellow();

        @NotNull Feature.Identity<LootBase> entitiesShulker();

        @NotNull Feature.Identity<LootBase> entitiesSilverfish();

        @NotNull Feature.Identity<LootBase> entitiesSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesSkeletonHorse();

        @NotNull Feature.Identity<LootBase> entitiesSlime();

        @NotNull Feature.Identity<LootBase> entitiesSnowGolem();

        @NotNull Feature.Identity<LootBase> entitiesSpider();

        @NotNull Feature.Identity<LootBase> entitiesSquid();

        @NotNull Feature.Identity<LootBase> entitiesWitch();

        @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton();

        @NotNull Feature.Identity<LootBase> entitiesWolf();

        @NotNull Feature.Identity<LootBase> entitiesZombie();

        @NotNull Feature.Identity<LootBase> entitiesZombieHorse();

        @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin();

        @NotNull Feature.Identity<LootBase> gameplayFishing();

        @NotNull Feature.Identity<LootBase> gameplayFishingFish();

        @NotNull Feature.Identity<LootBase> gameplayFishingJunk();

        @NotNull Feature.Identity<LootBase> gameplayFishingTreasure();

    }

    @ApiStatus.NonExtendable
    interface Biomes extends Minecraft180Platform.Biomes {

        @NotNull Feature.Identity<BiomeBase> theVoid();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft180Platform.Structures {

        @NotNull Feature.Identity<StructureBase> endCity();

        @NotNull Feature.Identity<StructureBase> igloo();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft172Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericArmor();

        @NotNull Feature.Identity<DataBase<Double>> genericAttackSpeed();

        @NotNull Feature.Identity<DataBase<Double>> genericLuck();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @Nullable Resource<Image> blockAnvilBase();

        @Nullable Resource<Image> blockAnvilTopDamaged0();

        @Nullable Resource<Image> blockAnvilTopDamaged1();

        @Nullable Resource<Image> blockAnvilTopDamaged2();

        @Nullable Resource<Image> blockBeacon();

        @Nullable Resource<Image> blockBedFeetEnd();

        @Nullable Resource<Image> blockBedFeetSide();

        @Nullable Resource<Image> blockBedFeetTop();

        @Nullable Resource<Image> blockBedHeadEnd();

        @Nullable Resource<Image> blockBedHeadSide();

        @Nullable Resource<Image> blockBedHeadTop();

        @Nullable Resource<Image> blockBedrock();

        @Nullable Resource<Image> blockBeetrootsStage0();

        @Nullable Resource<Image> blockBeetrootsStage1();

        @Nullable Resource<Image> blockBeetrootsStage2();

        @Nullable Resource<Image> blockBeetrootsStage3();

        @Nullable Resource<Image> blockBookshelf();

        @Nullable Resource<Image> blockBrewingStand();

        @Nullable Resource<Image> blockBrewingStandBase();

        @Nullable Resource<Image> blockBrick();

        @Nullable Resource<Image> blockCactusBottom();

        @Nullable Resource<Image> blockCactusSide();

        @Nullable Resource<Image> blockCactusTop();

        @Nullable Resource<Image> blockCakeBottom();

        @Nullable Resource<Image> blockCakeInner();

        @Nullable Resource<Image> blockCakeSide();

        @Nullable Resource<Image> blockCakeTop();

        @Nullable Resource<Image> blockCarrotsStage0();

        @Nullable Resource<Image> blockCarrotsStage1();

        @Nullable Resource<Image> blockCarrotsStage2();

        @Nullable Resource<Image> blockCarrotsStage3();

        @Nullable Resource<Image> blockCauldronBottom();

        @Nullable Resource<Image> blockCauldronInner();

        @Nullable Resource<Image> blockCauldronSide();

        @Nullable Resource<Image> blockCauldronTop();

        @Nullable Resource<Image> blockChainCommandBlockBack();

        @Nullable Resource<Image> blockChainCommandBlockConditional();

        @Nullable Resource<Image> blockChainCommandBlockFront();

        @Nullable Resource<Image> blockChainCommandBlockSide();

        @Nullable Resource<Image> blockChorusFlower();

        @Nullable Resource<Image> blockChorusFlowerDead();

        @Nullable Resource<Image> blockChorusPlant();

        @Nullable Resource<Image> blockClay();

        @Nullable Resource<Image> blockCoalBlock();

        @Nullable Resource<Image> blockCoalOre();

        @Nullable Resource<Image> blockCoarseDirt();

        @Nullable Resource<Image> blockCobblestone();

        @Nullable Resource<Image> blockCobblestoneMossy();

        @Nullable Resource<Image> blockCocoaStage0();

        @Nullable Resource<Image> blockCocoaStage1();

        @Nullable Resource<Image> blockCocoaStage2();

        @Nullable Resource<Image> blockCommandBlockBack();

        @Nullable Resource<Image> blockCommandBlockConditional();

        @Nullable Resource<Image> blockCommandBlockFront();

        @Nullable Resource<Image> blockCommandBlockSide();

        @Nullable Resource<Image> blockComparatorOff();

        @Nullable Resource<Image> blockComparatorOn();

        @Nullable Resource<Image> blockCraftingTableFront();

        @Nullable Resource<Image> blockCraftingTableSide();

        @Nullable Resource<Image> blockCraftingTableTop();

        @Nullable Resource<Image> blockDaylightDetectorInvertedTop();

        @Nullable Resource<Image> blockDaylightDetectorSide();

        @Nullable Resource<Image> blockDaylightDetectorTop();

        @Nullable Resource<Image> blockDeadbush();

        @Nullable Resource<Image> blockDebug();

        @Nullable Resource<Image> blockDebug2();

        @Nullable Resource<Image> blockDestroyStage0();

        @Nullable Resource<Image> blockDestroyStage1();

        @Nullable Resource<Image> blockDestroyStage2();

        @Nullable Resource<Image> blockDestroyStage3();

        @Nullable Resource<Image> blockDestroyStage4();

        @Nullable Resource<Image> blockDestroyStage5();

        @Nullable Resource<Image> blockDestroyStage6();

        @Nullable Resource<Image> blockDestroyStage7();

        @Nullable Resource<Image> blockDestroyStage8();

        @Nullable Resource<Image> blockDestroyStage9();

        @Nullable Resource<Image> blockDiamondBlock();

        @Nullable Resource<Image> blockDiamondOre();

        @Nullable Resource<Image> blockDirt();

        @Nullable Resource<Image> blockDirtPodzolSide();

        @Nullable Resource<Image> blockDirtPodzolTop();

        @Nullable Resource<Image> blockDispenserFrontHorizontal();

        @Nullable Resource<Image> blockDispenserFrontVertical();

        @Nullable Resource<Image> blockDoorAcaciaLower();

        @Nullable Resource<Image> blockDoorAcaciaUpper();

        @Nullable Resource<Image> blockDoorBirchLower();

        @Nullable Resource<Image> blockDoorBirchUpper();

        @Nullable Resource<Image> blockDoorDarkOakLower();

        @Nullable Resource<Image> blockDoorDarkOakUpper();

        @Nullable Resource<Image> blockDoorIronLower();

        @Nullable Resource<Image> blockDoorIronUpper();

        @Nullable Resource<Image> blockDoorJungleLower();

        @Nullable Resource<Image> blockDoorJungleUpper();

        @Nullable Resource<Image> blockDoorSpruceLower();

        @Nullable Resource<Image> blockDoorSpruceUpper();

        @Nullable Resource<Image> blockDoorWoodLower();

        @Nullable Resource<Image> blockDoorWoodUpper();

        @Nullable Resource<Image> blockDoublePlantFernBottom();

        @Nullable Resource<Image> blockDoublePlantFernTop();

        @Nullable Resource<Image> blockDoublePlantGrassBottom();

        @Nullable Resource<Image> blockDoublePlantGrassTop();

        @Nullable Resource<Image> blockDoublePlantPaeoniaBottom();

        @Nullable Resource<Image> blockDoublePlantPaeoniaTop();

        @Nullable Resource<Image> blockDoublePlantRoseBottom();

        @Nullable Resource<Image> blockDoublePlantRoseTop();

        @Nullable Resource<Image> blockDoublePlantSunflowerBack();

        @Nullable Resource<Image> blockDoublePlantSunflowerBottom();

        @Nullable Resource<Image> blockDoublePlantSunflowerFront();

        @Nullable Resource<Image> blockDoublePlantSunflowerTop();

        @Nullable Resource<Image> blockDoublePlantSyringaBottom();

        @Nullable Resource<Image> blockDoublePlantSyringaTop();

        @Nullable Resource<Image> blockDragonEgg();

        @Nullable Resource<Image> blockDropperFrontHorizontal();

        @Nullable Resource<Image> blockDropperFrontVertical();

        @Nullable Resource<Image> blockEmeraldBlock();

        @Nullable Resource<Image> blockEmeraldOre();

        @Nullable Resource<Image> blockEnchantingTableBottom();

        @Nullable Resource<Image> blockEnchantingTableSide();

        @Nullable Resource<Image> blockEnchantingTableTop();

        @Nullable Resource<Image> blockEndBricks();

        @Nullable Resource<Image> blockEndRod();

        @Nullable Resource<Image> blockEndStone();

        @Nullable Resource<Image> blockEndframeEye();

        @Nullable Resource<Image> blockEndframeSide();

        @Nullable Resource<Image> blockEndframeTop();

        @Nullable Resource<Image> blockFarmlandDry();

        @Nullable Resource<Image> blockFarmlandWet();

        @Nullable Resource<Image> blockFern();

        @Nullable Resource<Image> blockFireLayer0();

        @Nullable Resource<Image> blockFireLayer1();

        @Nullable Resource<Image> blockFlowerAllium();

        @Nullable Resource<Image> blockFlowerBlueOrchid();

        @Nullable Resource<Image> blockFlowerDandelion();

        @Nullable Resource<Image> blockFlowerHoustonia();

        @Nullable Resource<Image> blockFlowerOxeyeDaisy();

        @Nullable Resource<Image> blockFlowerPaeonia();

        @Nullable Resource<Image> blockFlowerPot();

        @Nullable Resource<Image> blockFlowerRose();

        @Nullable Resource<Image> blockFlowerTulipOrange();

        @Nullable Resource<Image> blockFlowerTulipPink();

        @Nullable Resource<Image> blockFlowerTulipRed();

        @Nullable Resource<Image> blockFlowerTulipWhite();

        @Nullable Resource<Image> blockFrostedIce0();

        @Nullable Resource<Image> blockFrostedIce1();

        @Nullable Resource<Image> blockFrostedIce2();

        @Nullable Resource<Image> blockFrostedIce3();

        @Nullable Resource<Image> blockFurnaceFrontOff();

        @Nullable Resource<Image> blockFurnaceFrontOn();

        @Nullable Resource<Image> blockFurnaceSide();

        @Nullable Resource<Image> blockFurnaceTop();

        @Nullable Resource<Image> blockGlass();

        @Nullable Resource<Image> blockGlassBlack();

        @Nullable Resource<Image> blockGlassBlue();

        @Nullable Resource<Image> blockGlassBrown();

        @Nullable Resource<Image> blockGlassCyan();

        @Nullable Resource<Image> blockGlassGray();

        @Nullable Resource<Image> blockGlassGreen();

        @Nullable Resource<Image> blockGlassLightBlue();

        @Nullable Resource<Image> blockGlassLime();

        @Nullable Resource<Image> blockGlassMagenta();

        @Nullable Resource<Image> blockGlassOrange();

        @Nullable Resource<Image> blockGlassPaneTop();

        @Nullable Resource<Image> blockGlassPaneTopBlack();

        @Nullable Resource<Image> blockGlassPaneTopBlue();

        @Nullable Resource<Image> blockGlassPaneTopBrown();

        @Nullable Resource<Image> blockGlassPaneTopCyan();

        @Nullable Resource<Image> blockGlassPaneTopGray();

        @Nullable Resource<Image> blockGlassPaneTopGreen();

        @Nullable Resource<Image> blockGlassPaneTopLightBlue();

        @Nullable Resource<Image> blockGlassPaneTopLime();

        @Nullable Resource<Image> blockGlassPaneTopMagenta();

        @Nullable Resource<Image> blockGlassPaneTopOrange();

        @Nullable Resource<Image> blockGlassPaneTopPink();

        @Nullable Resource<Image> blockGlassPaneTopPurple();

        @Nullable Resource<Image> blockGlassPaneTopRed();

        @Nullable Resource<Image> blockGlassPaneTopSilver();

        @Nullable Resource<Image> blockGlassPaneTopWhite();

        @Nullable Resource<Image> blockGlassPaneTopYellow();

        @Nullable Resource<Image> blockGlassPink();

        @Nullable Resource<Image> blockGlassPurple();

        @Nullable Resource<Image> blockGlassRed();

        @Nullable Resource<Image> blockGlassSilver();

        @Nullable Resource<Image> blockGlassWhite();

        @Nullable Resource<Image> blockGlassYellow();

        @Nullable Resource<Image> blockGlowstone();

        @Nullable Resource<Image> blockGoldBlock();

        @Nullable Resource<Image> blockGoldOre();

        @Nullable Resource<Image> blockGrassPathSide();

        @Nullable Resource<Image> blockGrassPathTop();

        @Nullable Resource<Image> blockGrassSide();

        @Nullable Resource<Image> blockGrassSideOverlay();

        @Nullable Resource<Image> blockGrassSideSnowed();

        @Nullable Resource<Image> blockGrassTop();

        @Nullable Resource<Image> blockGravel();

        @Nullable Resource<Image> blockHardenedClay();

        @Nullable Resource<Image> blockHardenedClayStainedBlack();

        @Nullable Resource<Image> blockHardenedClayStainedBlue();

        @Nullable Resource<Image> blockHardenedClayStainedBrown();

        @Nullable Resource<Image> blockHardenedClayStainedCyan();

        @Nullable Resource<Image> blockHardenedClayStainedGray();

        @Nullable Resource<Image> blockHardenedClayStainedGreen();

        @Nullable Resource<Image> blockHardenedClayStainedLightBlue();

        @Nullable Resource<Image> blockHardenedClayStainedLime();

        @Nullable Resource<Image> blockHardenedClayStainedMagenta();

        @Nullable Resource<Image> blockHardenedClayStainedOrange();

        @Nullable Resource<Image> blockHardenedClayStainedPink();

        @Nullable Resource<Image> blockHardenedClayStainedPurple();

        @Nullable Resource<Image> blockHardenedClayStainedRed();

        @Nullable Resource<Image> blockHardenedClayStainedSilver();

        @Nullable Resource<Image> blockHardenedClayStainedWhite();

        @Nullable Resource<Image> blockHardenedClayStainedYellow();

        @Nullable Resource<Image> blockHayBlockSide();

        @Nullable Resource<Image> blockHayBlockTop();

        @Nullable Resource<Image> blockHopperInside();

        @Nullable Resource<Image> blockHopperOutside();

        @Nullable Resource<Image> blockHopperTop();

        @Nullable Resource<Image> blockIce();

        @Nullable Resource<Image> blockIcePacked();

        @Nullable Resource<Image> blockIronBars();

        @Nullable Resource<Image> blockIronBlock();

        @Nullable Resource<Image> blockIronOre();

        @Nullable Resource<Image> blockIronTrapdoor();

        @Nullable Resource<Image> blockItemframeBackground();

        @Nullable Resource<Image> blockJukeboxSide();

        @Nullable Resource<Image> blockJukeboxTop();

        @Nullable Resource<Image> blockLadder();

        @Nullable Resource<Image> blockLapisBlock();

        @Nullable Resource<Image> blockLapisOre();

        @Nullable Resource<Image> blockLavaFlow();

        @Nullable Resource<Image> blockLavaStill();

        @Nullable Resource<Image> blockLeavesAcacia();

        @Nullable Resource<Image> blockLeavesBigOak();

        @Nullable Resource<Image> blockLeavesBirch();

        @Nullable Resource<Image> blockLeavesJungle();

        @Nullable Resource<Image> blockLeavesOak();

        @Nullable Resource<Image> blockLeavesSpruce();

        @Nullable Resource<Image> blockLever();

        @Nullable Resource<Image> blockLogAcacia();

        @Nullable Resource<Image> blockLogAcaciaTop();

        @Nullable Resource<Image> blockLogBigOak();

        @Nullable Resource<Image> blockLogBigOakTop();

        @Nullable Resource<Image> blockLogBirch();

        @Nullable Resource<Image> blockLogBirchTop();

        @Nullable Resource<Image> blockLogJungle();

        @Nullable Resource<Image> blockLogJungleTop();

        @Nullable Resource<Image> blockLogOak();

        @Nullable Resource<Image> blockLogOakTop();

        @Nullable Resource<Image> blockLogSpruce();

        @Nullable Resource<Image> blockLogSpruceTop();

        @Nullable Resource<Image> blockMelonSide();

        @Nullable Resource<Image> blockMelonStemConnected();

        @Nullable Resource<Image> blockMelonStemDisconnected();

        @Nullable Resource<Image> blockMelonTop();

        @Nullable Resource<Image> blockMobSpawner();

        @Nullable Resource<Image> blockMushroomBlockInside();

        @Nullable Resource<Image> blockMushroomBlockSkinBrown();

        @Nullable Resource<Image> blockMushroomBlockSkinRed();

        @Nullable Resource<Image> blockMushroomBlockSkinStem();

        @Nullable Resource<Image> blockMushroomBrown();

        @Nullable Resource<Image> blockMushroomRed();

        @Nullable Resource<Image> blockMyceliumSide();

        @Nullable Resource<Image> blockMyceliumTop();

        @Nullable Resource<Image> blockNetherBrick();

        @Nullable Resource<Image> blockNetherWartStage0();

        @Nullable Resource<Image> blockNetherWartStage1();

        @Nullable Resource<Image> blockNetherWartStage2();

        @Nullable Resource<Image> blockNetherrack();

        @Nullable Resource<Image> blockNoteblock();

        @Nullable Resource<Image> blockObsidian();

        @Nullable Resource<Image> blockPistonBottom();

        @Nullable Resource<Image> blockPistonInner();

        @Nullable Resource<Image> blockPistonSide();

        @Nullable Resource<Image> blockPistonTopNormal();

        @Nullable Resource<Image> blockPistonTopSticky();

        @Nullable Resource<Image> blockPlanksAcacia();

        @Nullable Resource<Image> blockPlanksBigOak();

        @Nullable Resource<Image> blockPlanksBirch();

        @Nullable Resource<Image> blockPlanksJungle();

        @Nullable Resource<Image> blockPlanksOak();

        @Nullable Resource<Image> blockPlanksSpruce();

        @Nullable Resource<Image> blockPortal();

        @Nullable Resource<Image> blockPotatoesStage0();

        @Nullable Resource<Image> blockPotatoesStage1();

        @Nullable Resource<Image> blockPotatoesStage2();

        @Nullable Resource<Image> blockPotatoesStage3();

        @Nullable Resource<Image> blockPrismarineBricks();

        @Nullable Resource<Image> blockPrismarineDark();

        @Nullable Resource<Image> blockPrismarineRough();

        @Nullable Resource<Image> blockPumpkinFaceOff();

        @Nullable Resource<Image> blockPumpkinFaceOn();

        @Nullable Resource<Image> blockPumpkinSide();

        @Nullable Resource<Image> blockPumpkinStemConnected();

        @Nullable Resource<Image> blockPumpkinStemDisconnected();

        @Nullable Resource<Image> blockPumpkinTop();

        @Nullable Resource<Image> blockPurpurBlock();

        @Nullable Resource<Image> blockPurpurPillar();

        @Nullable Resource<Image> blockPurpurPillarTop();

        @Nullable Resource<Image> blockQuartzBlockBottom();

        @Nullable Resource<Image> blockQuartzBlockChiseled();

        @Nullable Resource<Image> blockQuartzBlockChiseledTop();

        @Nullable Resource<Image> blockQuartzBlockLines();

        @Nullable Resource<Image> blockQuartzBlockLinesTop();

        @Nullable Resource<Image> blockQuartzBlockSide();

        @Nullable Resource<Image> blockQuartzBlockTop();

        @Nullable Resource<Image> blockQuartzOre();

        @Nullable Resource<Image> blockRailActivator();

        @Nullable Resource<Image> blockRailActivatorPowered();

        @Nullable Resource<Image> blockRailDetector();

        @Nullable Resource<Image> blockRailDetectorPowered();

        @Nullable Resource<Image> blockRailGolden();

        @Nullable Resource<Image> blockRailGoldenPowered();

        @Nullable Resource<Image> blockRailNormal();

        @Nullable Resource<Image> blockRailNormalTurned();

        @Nullable Resource<Image> blockRedSand();

        @Nullable Resource<Image> blockRedSandstoneBottom();

        @Nullable Resource<Image> blockRedSandstoneCarved();

        @Nullable Resource<Image> blockRedSandstoneNormal();

        @Nullable Resource<Image> blockRedSandstoneSmooth();

        @Nullable Resource<Image> blockRedSandstoneTop();

        @Nullable Resource<Image> blockRedstoneBlock();

        @Nullable Resource<Image> blockRedstoneDustDot();

        @Nullable Resource<Image> blockRedstoneDustLine0();

        @Nullable Resource<Image> blockRedstoneDustLine1();

        @Nullable Resource<Image> blockRedstoneDustOverlay();

        @Nullable Resource<Image> blockRedstoneLampOff();

        @Nullable Resource<Image> blockRedstoneLampOn();

        @Nullable Resource<Image> blockRedstoneOre();

        @Nullable Resource<Image> blockRedstoneTorchOff();

        @Nullable Resource<Image> blockRedstoneTorchOn();

        @Nullable Resource<Image> blockReeds();

        @Nullable Resource<Image> blockRepeaterOff();

        @Nullable Resource<Image> blockRepeaterOn();

        @Nullable Resource<Image> blockRepeatingCommandBlockBack();

        @Nullable Resource<Image> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Image> blockRepeatingCommandBlockFront();

        @Nullable Resource<Image> blockRepeatingCommandBlockSide();

        @Nullable Resource<Image> blockSand();

        @Nullable Resource<Image> blockSandstoneBottom();

        @Nullable Resource<Image> blockSandstoneCarved();

        @Nullable Resource<Image> blockSandstoneNormal();

        @Nullable Resource<Image> blockSandstoneSmooth();

        @Nullable Resource<Image> blockSandstoneTop();

        @Nullable Resource<Image> blockSaplingAcacia();

        @Nullable Resource<Image> blockSaplingBirch();

        @Nullable Resource<Image> blockSaplingJungle();

        @Nullable Resource<Image> blockSaplingOak();

        @Nullable Resource<Image> blockSaplingRoofedOak();

        @Nullable Resource<Image> blockSaplingSpruce();

        @Nullable Resource<Image> blockSeaLantern();

        @Nullable Resource<Image> blockSlime();

        @Nullable Resource<Image> blockSnow();

        @Nullable Resource<Image> blockSoulSand();

        @Nullable Resource<Image> blockSponge();

        @Nullable Resource<Image> blockSpongeWet();

        @Nullable Resource<Image> blockStone();

        @Nullable Resource<Image> blockStoneAndesite();

        @Nullable Resource<Image> blockStoneAndesiteSmooth();

        @Nullable Resource<Image> blockStoneDiorite();

        @Nullable Resource<Image> blockStoneDioriteSmooth();

        @Nullable Resource<Image> blockStoneGranite();

        @Nullable Resource<Image> blockStoneGraniteSmooth();

        @Nullable Resource<Image> blockStoneSlabSide();

        @Nullable Resource<Image> blockStoneSlabTop();

        @Nullable Resource<Image> blockStonebrick();

        @Nullable Resource<Image> blockStonebrickCarved();

        @Nullable Resource<Image> blockStonebrickCracked();

        @Nullable Resource<Image> blockStonebrickMossy();

        @Nullable Resource<Image> blockStructureBlock();

        @Nullable Resource<Image> blockStructureBlockCorner();

        @Nullable Resource<Image> blockStructureBlockData();

        @Nullable Resource<Image> blockStructureBlockLoad();

        @Nullable Resource<Image> blockStructureBlockSave();

        @Nullable Resource<Image> blockTallgrass();

        @Nullable Resource<Image> blockTntBottom();

        @Nullable Resource<Image> blockTntSide();

        @Nullable Resource<Image> blockTntTop();

        @Nullable Resource<Image> blockTorchOn();

        @Nullable Resource<Image> blockTrapdoor();

        @Nullable Resource<Image> blockTripWire();

        @Nullable Resource<Image> blockTripWireSource();

        @Nullable Resource<Image> blockVine();

        @Nullable Resource<Image> blockWaterFlow();

        @Nullable Resource<Image> blockWaterOverlay();

        @Nullable Resource<Image> blockWaterStill();

        @Nullable Resource<Image> blockWaterlily();

        @Nullable Resource<Image> blockWeb();

        @Nullable Resource<Image> blockWheatStage0();

        @Nullable Resource<Image> blockWheatStage1();

        @Nullable Resource<Image> blockWheatStage2();

        @Nullable Resource<Image> blockWheatStage3();

        @Nullable Resource<Image> blockWheatStage4();

        @Nullable Resource<Image> blockWheatStage5();

        @Nullable Resource<Image> blockWheatStage6();

        @Nullable Resource<Image> blockWheatStage7();

        @Nullable Resource<Image> blockWoolColoredBlack();

        @Nullable Resource<Image> blockWoolColoredBlue();

        @Nullable Resource<Image> blockWoolColoredBrown();

        @Nullable Resource<Image> blockWoolColoredCyan();

        @Nullable Resource<Image> blockWoolColoredGray();

        @Nullable Resource<Image> blockWoolColoredGreen();

        @Nullable Resource<Image> blockWoolColoredLightBlue();

        @Nullable Resource<Image> blockWoolColoredLime();

        @Nullable Resource<Image> blockWoolColoredMagenta();

        @Nullable Resource<Image> blockWoolColoredOrange();

        @Nullable Resource<Image> blockWoolColoredPink();

        @Nullable Resource<Image> blockWoolColoredPurple();

        @Nullable Resource<Image> blockWoolColoredRed();

        @Nullable Resource<Image> blockWoolColoredSilver();

        @Nullable Resource<Image> blockWoolColoredWhite();

        @Nullable Resource<Image> blockWoolColoredYellow();

        @Nullable Resource<Image> colormapFoliage();

        @Nullable Resource<Image> colormapGrass();

        @Nullable Resource<Image> effectDither();

        @Nullable Resource<Image> entityAlex();

        @Nullable Resource<Image> entityArmorstandWood();

        @Nullable Resource<Image> entityArrow();

        @Nullable Resource<Image> entityBannerBase();

        @Nullable Resource<Image> entityBannerBorder();

        @Nullable Resource<Image> entityBannerBricks();

        @Nullable Resource<Image> entityBannerCircle();

        @Nullable Resource<Image> entityBannerCreeper();

        @Nullable Resource<Image> entityBannerCross();

        @Nullable Resource<Image> entityBannerCurlyBorder();

        @Nullable Resource<Image> entityBannerDiagonalLeft();

        @Nullable Resource<Image> entityBannerDiagonalRight();

        @Nullable Resource<Image> entityBannerDiagonalUpLeft();

        @Nullable Resource<Image> entityBannerDiagonalUpRight();

        @Nullable Resource<Image> entityBannerFlower();

        @Nullable Resource<Image> entityBannerGradient();

        @Nullable Resource<Image> entityBannerGradientUp();

        @Nullable Resource<Image> entityBannerHalfHorizontal();

        @Nullable Resource<Image> entityBannerHalfHorizontalBottom();

        @Nullable Resource<Image> entityBannerHalfVertical();

        @Nullable Resource<Image> entityBannerHalfVerticalRight();

        @Nullable Resource<Image> entityBannerMojang();

        @Nullable Resource<Image> entityBannerRhombus();

        @Nullable Resource<Image> entityBannerSkull();

        @Nullable Resource<Image> entityBannerSmallStripes();

        @Nullable Resource<Image> entityBannerSquareBottomLeft();

        @Nullable Resource<Image> entityBannerSquareBottomRight();

        @Nullable Resource<Image> entityBannerSquareTopLeft();

        @Nullable Resource<Image> entityBannerSquareTopRight();

        @Nullable Resource<Image> entityBannerStraightCross();

        @Nullable Resource<Image> entityBannerStripeBottom();

        @Nullable Resource<Image> entityBannerStripeCenter();

        @Nullable Resource<Image> entityBannerStripeDownleft();

        @Nullable Resource<Image> entityBannerStripeDownright();

        @Nullable Resource<Image> entityBannerStripeLeft();

        @Nullable Resource<Image> entityBannerStripeMiddle();

        @Nullable Resource<Image> entityBannerStripeRight();

        @Nullable Resource<Image> entityBannerStripeTop();

        @Nullable Resource<Image> entityBannerTriangleBottom();

        @Nullable Resource<Image> entityBannerTriangleTop();

        @Nullable Resource<Image> entityBannerTrianglesBottom();

        @Nullable Resource<Image> entityBannerTrianglesTop();

        @Nullable Resource<Image> entityBannerBase_2();

        @Nullable Resource<Image> entityBat();

        @Nullable Resource<Image> entityBeaconBeam();

        @Nullable Resource<Image> entityBlaze();

        @Nullable Resource<Image> entityBoatBoatAcacia();

        @Nullable Resource<Image> entityBoatBoatBirch();

        @Nullable Resource<Image> entityBoatBoatDarkoak();

        @Nullable Resource<Image> entityBoatBoatJungle();

        @Nullable Resource<Image> entityBoatBoatOak();

        @Nullable Resource<Image> entityBoatBoatSpruce();

        @Nullable Resource<Image> entityCatBlack();

        @Nullable Resource<Image> entityCatOcelot();

        @Nullable Resource<Image> entityCatRed();

        @Nullable Resource<Image> entityCatSiamese();

        @Nullable Resource<Image> entityChestChristmas();

        @Nullable Resource<Image> entityChestChristmasDouble();

        @Nullable Resource<Image> entityChestEnder();

        @Nullable Resource<Image> entityChestNormal();

        @Nullable Resource<Image> entityChestNormalDouble();

        @Nullable Resource<Image> entityChestTrapped();

        @Nullable Resource<Image> entityChestTrappedDouble();

        @Nullable Resource<Image> entityChicken();

        @Nullable Resource<Image> entityCowCow();

        @Nullable Resource<Image> entityCowMooshroom();

        @Nullable Resource<Image> entityCreeperCreeper();

        @Nullable Resource<Image> entityCreeperCreeperArmor();

        @Nullable Resource<Image> entityElytra();

        @Nullable Resource<Image> entityEnchantingTableBook();

        @Nullable Resource<Image> entityEndGatewayBeam();

        @Nullable Resource<Image> entityEndPortal();

        @Nullable Resource<Image> entityEndercrystalEndercrystal();

        @Nullable Resource<Image> entityEndercrystalEndercrystalBeam();

        @Nullable Resource<Image> entityEnderdragonDragon();

        @Nullable Resource<Image> entityEnderdragonDragonExploding();

        @Nullable Resource<Image> entityEnderdragonDragonEyes();

        @Nullable Resource<Image> entityEnderdragonDragonFireball();

        @Nullable Resource<Image> entityEndermanEnderman();

        @Nullable Resource<Image> entityEndermanEndermanEyes();

        @Nullable Resource<Image> entityEndermite();

        @Nullable Resource<Image> entityExperienceOrb();

        @Nullable Resource<Image> entityExplosion();

        @Nullable Resource<Image> entityGhastGhast();

        @Nullable Resource<Image> entityGhastGhastShooting();

        @Nullable Resource<Image> entityGuardian();

        @Nullable Resource<Image> entityGuardianBeam();

        @Nullable Resource<Image> entityGuardianElder();

        @Nullable Resource<Image> entityHorseArmorHorseArmorDiamond();

        @Nullable Resource<Image> entityHorseArmorHorseArmorGold();

        @Nullable Resource<Image> entityHorseArmorHorseArmorIron();

        @Nullable Resource<Image> entityHorseDonkey();

        @Nullable Resource<Image> entityHorseHorseBlack();

        @Nullable Resource<Image> entityHorseHorseBrown();

        @Nullable Resource<Image> entityHorseHorseChestnut();

        @Nullable Resource<Image> entityHorseHorseCreamy();

        @Nullable Resource<Image> entityHorseHorseDarkbrown();

        @Nullable Resource<Image> entityHorseHorseGray();

        @Nullable Resource<Image> entityHorseHorseMarkingsBlackdots();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhite();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitedots();

        @Nullable Resource<Image> entityHorseHorseMarkingsWhitefield();

        @Nullable Resource<Image> entityHorseHorseSkeleton();

        @Nullable Resource<Image> entityHorseHorseWhite();

        @Nullable Resource<Image> entityHorseHorseZombie();

        @Nullable Resource<Image> entityHorseMule();

        @Nullable Resource<Image> entityIronGolem();

        @Nullable Resource<Image> entityLeadKnot();

        @Nullable Resource<Image> entityMinecart();

        @Nullable Resource<Image> entityPigPig();

        @Nullable Resource<Image> entityPigPigSaddle();

        @Nullable Resource<Image> entityProjectilesArrow();

        @Nullable Resource<Image> entityProjectilesSpectralArrow();

        @Nullable Resource<Image> entityProjectilesTippedArrow();

        @Nullable Resource<Image> entityRabbitBlack();

        @Nullable Resource<Image> entityRabbitBrown();

        @Nullable Resource<Image> entityRabbitCaerbannog();

        @Nullable Resource<Image> entityRabbitGold();

        @Nullable Resource<Image> entityRabbitSalt();

        @Nullable Resource<Image> entityRabbitToast();

        @Nullable Resource<Image> entityRabbitWhite();

        @Nullable Resource<Image> entityRabbitWhiteSplotched();

        @Nullable Resource<Image> entitySheepSheep();

        @Nullable Resource<Image> entitySheepSheepFur();

        @Nullable Resource<Image> entityShieldBase();

        @Nullable Resource<Image> entityShieldBorder();

        @Nullable Resource<Image> entityShieldBricks();

        @Nullable Resource<Image> entityShieldCircle();

        @Nullable Resource<Image> entityShieldCreeper();

        @Nullable Resource<Image> entityShieldCross();

        @Nullable Resource<Image> entityShieldCurlyBorder();

        @Nullable Resource<Image> entityShieldDiagonalLeft();

        @Nullable Resource<Image> entityShieldDiagonalRight();

        @Nullable Resource<Image> entityShieldDiagonalUpLeft();

        @Nullable Resource<Image> entityShieldDiagonalUpRight();

        @Nullable Resource<Image> entityShieldFlower();

        @Nullable Resource<Image> entityShieldGradient();

        @Nullable Resource<Image> entityShieldGradientUp();

        @Nullable Resource<Image> entityShieldHalfHorizontal();

        @Nullable Resource<Image> entityShieldHalfHorizontalBottom();

        @Nullable Resource<Image> entityShieldHalfVertical();

        @Nullable Resource<Image> entityShieldHalfVerticalRight();

        @Nullable Resource<Image> entityShieldMojang();

        @Nullable Resource<Image> entityShieldRhombus();

        @Nullable Resource<Image> entityShieldSkull();

        @Nullable Resource<Image> entityShieldSmallStripes();

        @Nullable Resource<Image> entityShieldSquareBottomLeft();

        @Nullable Resource<Image> entityShieldSquareBottomRight();

        @Nullable Resource<Image> entityShieldSquareTopLeft();

        @Nullable Resource<Image> entityShieldSquareTopRight();

        @Nullable Resource<Image> entityShieldStraightCross();

        @Nullable Resource<Image> entityShieldStripeBottom();

        @Nullable Resource<Image> entityShieldStripeCenter();

        @Nullable Resource<Image> entityShieldStripeDownleft();

        @Nullable Resource<Image> entityShieldStripeDownright();

        @Nullable Resource<Image> entityShieldStripeLeft();

        @Nullable Resource<Image> entityShieldStripeMiddle();

        @Nullable Resource<Image> entityShieldStripeRight();

        @Nullable Resource<Image> entityShieldStripeTop();

        @Nullable Resource<Image> entityShieldTriangleBottom();

        @Nullable Resource<Image> entityShieldTriangleTop();

        @Nullable Resource<Image> entityShieldTrianglesBottom();

        @Nullable Resource<Image> entityShieldTrianglesTop();

        @Nullable Resource<Image> entityShieldBase_2();

        @Nullable Resource<Image> entityShieldBaseNopattern();

        @Nullable Resource<Image> entityShulkerEndergolem();

        @Nullable Resource<Image> entityShulkerSpark();

        @Nullable Resource<Image> entitySign();

        @Nullable Resource<Image> entitySilverfish();

        @Nullable Resource<Image> entitySkeletonSkeleton();

        @Nullable Resource<Image> entitySkeletonWitherSkeleton();

        @Nullable Resource<Image> entitySlimeMagmacube();

        @Nullable Resource<Image> entitySlimeSlime();

        @Nullable Resource<Image> entitySnowman();

        @Nullable Resource<Image> entitySpiderCaveSpider();

        @Nullable Resource<Image> entitySpiderSpider();

        @Nullable Resource<Image> entitySpiderEyes();

        @Nullable Resource<Image> entitySquid();

        @Nullable Resource<Image> entitySteve();

        @Nullable Resource<Image> entitySweep();

        @Nullable Resource<Image> entityVillagerButcher();

        @Nullable Resource<Image> entityVillagerFarmer();

        @Nullable Resource<Image> entityVillagerLibrarian();

        @Nullable Resource<Image> entityVillagerPriest();

        @Nullable Resource<Image> entityVillagerSmith();

        @Nullable Resource<Image> entityVillagerVillager();

        @Nullable Resource<Image> entityWitch();

        @Nullable Resource<Image> entityWitherWither();

        @Nullable Resource<Image> entityWitherWitherArmor();

        @Nullable Resource<Image> entityWitherWitherInvulnerable();

        @Nullable Resource<Image> entityWolfWolf();

        @Nullable Resource<Image> entityWolfWolfAngry();

        @Nullable Resource<Image> entityWolfWolfCollar();

        @Nullable Resource<Image> entityWolfWolfTame();

        @Nullable Resource<Image> entityZombieZombie();

        @Nullable Resource<Image> entityZombieZombieVillager();

        @Nullable Resource<Image> entityZombiePigman();

        @Nullable Resource<Image> entityZombieVillagerZombieButcher();

        @Nullable Resource<Image> entityZombieVillagerZombieFarmer();

        @Nullable Resource<Image> entityZombieVillagerZombieLibrarian();

        @Nullable Resource<Image> entityZombieVillagerZombiePriest();

        @Nullable Resource<Image> entityZombieVillagerZombieSmith();

        @Nullable Resource<Image> entityZombieVillagerZombieVillager();

        @Nullable Resource<Image> environmentClouds();

        @Nullable Resource<Image> environmentEndSky();

        @Nullable Resource<Image> environmentMoonPhases();

        @Nullable Resource<Image> environmentRain();

        @Nullable Resource<Image> environmentSnow();

        @Nullable Resource<Image> environmentSun();

        @Nullable Resource<Image> fontAscii();

        @Nullable Resource<Image> fontAsciiSga();

        @Nullable Resource<Image> fontUnicodePage00();

        @Nullable Resource<Image> fontUnicodePage01();

        @Nullable Resource<Image> fontUnicodePage02();

        @Nullable Resource<Image> fontUnicodePage03();

        @Nullable Resource<Image> fontUnicodePage04();

        @Nullable Resource<Image> fontUnicodePage05();

        @Nullable Resource<Image> fontUnicodePage06();

        @Nullable Resource<Image> fontUnicodePage07();

        @Nullable Resource<Image> fontUnicodePage09();

        @Nullable Resource<Image> fontUnicodePage0a();

        @Nullable Resource<Image> fontUnicodePage0b();

        @Nullable Resource<Image> fontUnicodePage0c();

        @Nullable Resource<Image> fontUnicodePage0d();

        @Nullable Resource<Image> fontUnicodePage0e();

        @Nullable Resource<Image> fontUnicodePage0f();

        @Nullable Resource<Image> fontUnicodePage10();

        @Nullable Resource<Image> fontUnicodePage11();

        @Nullable Resource<Image> fontUnicodePage12();

        @Nullable Resource<Image> fontUnicodePage13();

        @Nullable Resource<Image> fontUnicodePage14();

        @Nullable Resource<Image> fontUnicodePage15();

        @Nullable Resource<Image> fontUnicodePage16();

        @Nullable Resource<Image> fontUnicodePage17();

        @Nullable Resource<Image> fontUnicodePage18();

        @Nullable Resource<Image> fontUnicodePage19();

        @Nullable Resource<Image> fontUnicodePage1a();

        @Nullable Resource<Image> fontUnicodePage1b();

        @Nullable Resource<Image> fontUnicodePage1c();

        @Nullable Resource<Image> fontUnicodePage1d();

        @Nullable Resource<Image> fontUnicodePage1e();

        @Nullable Resource<Image> fontUnicodePage1f();

        @Nullable Resource<Image> fontUnicodePage20();

        @Nullable Resource<Image> fontUnicodePage21();

        @Nullable Resource<Image> fontUnicodePage22();

        @Nullable Resource<Image> fontUnicodePage23();

        @Nullable Resource<Image> fontUnicodePage24();

        @Nullable Resource<Image> fontUnicodePage25();

        @Nullable Resource<Image> fontUnicodePage26();

        @Nullable Resource<Image> fontUnicodePage27();

        @Nullable Resource<Image> fontUnicodePage28();

        @Nullable Resource<Image> fontUnicodePage29();

        @Nullable Resource<Image> fontUnicodePage2a();

        @Nullable Resource<Image> fontUnicodePage2b();

        @Nullable Resource<Image> fontUnicodePage2c();

        @Nullable Resource<Image> fontUnicodePage2d();

        @Nullable Resource<Image> fontUnicodePage2e();

        @Nullable Resource<Image> fontUnicodePage2f();

        @Nullable Resource<Image> fontUnicodePage30();

        @Nullable Resource<Image> fontUnicodePage31();

        @Nullable Resource<Image> fontUnicodePage32();

        @Nullable Resource<Image> fontUnicodePage33();

        @Nullable Resource<Image> fontUnicodePage34();

        @Nullable Resource<Image> fontUnicodePage35();

        @Nullable Resource<Image> fontUnicodePage36();

        @Nullable Resource<Image> fontUnicodePage37();

        @Nullable Resource<Image> fontUnicodePage38();

        @Nullable Resource<Image> fontUnicodePage39();

        @Nullable Resource<Image> fontUnicodePage3a();

        @Nullable Resource<Image> fontUnicodePage3b();

        @Nullable Resource<Image> fontUnicodePage3c();

        @Nullable Resource<Image> fontUnicodePage3d();

        @Nullable Resource<Image> fontUnicodePage3e();

        @Nullable Resource<Image> fontUnicodePage3f();

        @Nullable Resource<Image> fontUnicodePage40();

        @Nullable Resource<Image> fontUnicodePage41();

        @Nullable Resource<Image> fontUnicodePage42();

        @Nullable Resource<Image> fontUnicodePage43();

        @Nullable Resource<Image> fontUnicodePage44();

        @Nullable Resource<Image> fontUnicodePage45();

        @Nullable Resource<Image> fontUnicodePage46();

        @Nullable Resource<Image> fontUnicodePage47();

        @Nullable Resource<Image> fontUnicodePage48();

        @Nullable Resource<Image> fontUnicodePage49();

        @Nullable Resource<Image> fontUnicodePage4a();

        @Nullable Resource<Image> fontUnicodePage4b();

        @Nullable Resource<Image> fontUnicodePage4c();

        @Nullable Resource<Image> fontUnicodePage4d();

        @Nullable Resource<Image> fontUnicodePage4e();

        @Nullable Resource<Image> fontUnicodePage4f();

        @Nullable Resource<Image> fontUnicodePage50();

        @Nullable Resource<Image> fontUnicodePage51();

        @Nullable Resource<Image> fontUnicodePage52();

        @Nullable Resource<Image> fontUnicodePage53();

        @Nullable Resource<Image> fontUnicodePage54();

        @Nullable Resource<Image> fontUnicodePage55();

        @Nullable Resource<Image> fontUnicodePage56();

        @Nullable Resource<Image> fontUnicodePage57();

        @Nullable Resource<Image> fontUnicodePage58();

        @Nullable Resource<Image> fontUnicodePage59();

        @Nullable Resource<Image> fontUnicodePage5a();

        @Nullable Resource<Image> fontUnicodePage5b();

        @Nullable Resource<Image> fontUnicodePage5c();

        @Nullable Resource<Image> fontUnicodePage5d();

        @Nullable Resource<Image> fontUnicodePage5e();

        @Nullable Resource<Image> fontUnicodePage5f();

        @Nullable Resource<Image> fontUnicodePage60();

        @Nullable Resource<Image> fontUnicodePage61();

        @Nullable Resource<Image> fontUnicodePage62();

        @Nullable Resource<Image> fontUnicodePage63();

        @Nullable Resource<Image> fontUnicodePage64();

        @Nullable Resource<Image> fontUnicodePage65();

        @Nullable Resource<Image> fontUnicodePage66();

        @Nullable Resource<Image> fontUnicodePage67();

        @Nullable Resource<Image> fontUnicodePage68();

        @Nullable Resource<Image> fontUnicodePage69();

        @Nullable Resource<Image> fontUnicodePage6a();

        @Nullable Resource<Image> fontUnicodePage6b();

        @Nullable Resource<Image> fontUnicodePage6c();

        @Nullable Resource<Image> fontUnicodePage6d();

        @Nullable Resource<Image> fontUnicodePage6e();

        @Nullable Resource<Image> fontUnicodePage6f();

        @Nullable Resource<Image> fontUnicodePage70();

        @Nullable Resource<Image> fontUnicodePage71();

        @Nullable Resource<Image> fontUnicodePage72();

        @Nullable Resource<Image> fontUnicodePage73();

        @Nullable Resource<Image> fontUnicodePage74();

        @Nullable Resource<Image> fontUnicodePage75();

        @Nullable Resource<Image> fontUnicodePage76();

        @Nullable Resource<Image> fontUnicodePage77();

        @Nullable Resource<Image> fontUnicodePage78();

        @Nullable Resource<Image> fontUnicodePage79();

        @Nullable Resource<Image> fontUnicodePage7a();

        @Nullable Resource<Image> fontUnicodePage7b();

        @Nullable Resource<Image> fontUnicodePage7c();

        @Nullable Resource<Image> fontUnicodePage7d();

        @Nullable Resource<Image> fontUnicodePage7e();

        @Nullable Resource<Image> fontUnicodePage7f();

        @Nullable Resource<Image> fontUnicodePage80();

        @Nullable Resource<Image> fontUnicodePage81();

        @Nullable Resource<Image> fontUnicodePage82();

        @Nullable Resource<Image> fontUnicodePage83();

        @Nullable Resource<Image> fontUnicodePage84();

        @Nullable Resource<Image> fontUnicodePage85();

        @Nullable Resource<Image> fontUnicodePage86();

        @Nullable Resource<Image> fontUnicodePage87();

        @Nullable Resource<Image> fontUnicodePage88();

        @Nullable Resource<Image> fontUnicodePage89();

        @Nullable Resource<Image> fontUnicodePage8a();

        @Nullable Resource<Image> fontUnicodePage8b();

        @Nullable Resource<Image> fontUnicodePage8c();

        @Nullable Resource<Image> fontUnicodePage8d();

        @Nullable Resource<Image> fontUnicodePage8e();

        @Nullable Resource<Image> fontUnicodePage8f();

        @Nullable Resource<Image> fontUnicodePage90();

        @Nullable Resource<Image> fontUnicodePage91();

        @Nullable Resource<Image> fontUnicodePage92();

        @Nullable Resource<Image> fontUnicodePage93();

        @Nullable Resource<Image> fontUnicodePage94();

        @Nullable Resource<Image> fontUnicodePage95();

        @Nullable Resource<Image> fontUnicodePage96();

        @Nullable Resource<Image> fontUnicodePage97();

        @Nullable Resource<Image> fontUnicodePage98();

        @Nullable Resource<Image> fontUnicodePage99();

        @Nullable Resource<Image> fontUnicodePage9a();

        @Nullable Resource<Image> fontUnicodePage9b();

        @Nullable Resource<Image> fontUnicodePage9c();

        @Nullable Resource<Image> fontUnicodePage9d();

        @Nullable Resource<Image> fontUnicodePage9e();

        @Nullable Resource<Image> fontUnicodePage9f();

        @Nullable Resource<Image> fontUnicodePageA0();

        @Nullable Resource<Image> fontUnicodePageA1();

        @Nullable Resource<Image> fontUnicodePageA2();

        @Nullable Resource<Image> fontUnicodePageA3();

        @Nullable Resource<Image> fontUnicodePageA4();

        @Nullable Resource<Image> fontUnicodePageA5();

        @Nullable Resource<Image> fontUnicodePageA6();

        @Nullable Resource<Image> fontUnicodePageA7();

        @Nullable Resource<Image> fontUnicodePageA8();

        @Nullable Resource<Image> fontUnicodePageA9();

        @Nullable Resource<Image> fontUnicodePageAa();

        @Nullable Resource<Image> fontUnicodePageAb();

        @Nullable Resource<Image> fontUnicodePageAc();

        @Nullable Resource<Image> fontUnicodePageAd();

        @Nullable Resource<Image> fontUnicodePageAe();

        @Nullable Resource<Image> fontUnicodePageAf();

        @Nullable Resource<Image> fontUnicodePageB0();

        @Nullable Resource<Image> fontUnicodePageB1();

        @Nullable Resource<Image> fontUnicodePageB2();

        @Nullable Resource<Image> fontUnicodePageB3();

        @Nullable Resource<Image> fontUnicodePageB4();

        @Nullable Resource<Image> fontUnicodePageB5();

        @Nullable Resource<Image> fontUnicodePageB6();

        @Nullable Resource<Image> fontUnicodePageB7();

        @Nullable Resource<Image> fontUnicodePageB8();

        @Nullable Resource<Image> fontUnicodePageB9();

        @Nullable Resource<Image> fontUnicodePageBa();

        @Nullable Resource<Image> fontUnicodePageBb();

        @Nullable Resource<Image> fontUnicodePageBc();

        @Nullable Resource<Image> fontUnicodePageBd();

        @Nullable Resource<Image> fontUnicodePageBe();

        @Nullable Resource<Image> fontUnicodePageBf();

        @Nullable Resource<Image> fontUnicodePageC0();

        @Nullable Resource<Image> fontUnicodePageC1();

        @Nullable Resource<Image> fontUnicodePageC2();

        @Nullable Resource<Image> fontUnicodePageC3();

        @Nullable Resource<Image> fontUnicodePageC4();

        @Nullable Resource<Image> fontUnicodePageC5();

        @Nullable Resource<Image> fontUnicodePageC6();

        @Nullable Resource<Image> fontUnicodePageC7();

        @Nullable Resource<Image> fontUnicodePageC8();

        @Nullable Resource<Image> fontUnicodePageC9();

        @Nullable Resource<Image> fontUnicodePageCa();

        @Nullable Resource<Image> fontUnicodePageCb();

        @Nullable Resource<Image> fontUnicodePageCc();

        @Nullable Resource<Image> fontUnicodePageCd();

        @Nullable Resource<Image> fontUnicodePageCe();

        @Nullable Resource<Image> fontUnicodePageCf();

        @Nullable Resource<Image> fontUnicodePageD0();

        @Nullable Resource<Image> fontUnicodePageD1();

        @Nullable Resource<Image> fontUnicodePageD2();

        @Nullable Resource<Image> fontUnicodePageD3();

        @Nullable Resource<Image> fontUnicodePageD4();

        @Nullable Resource<Image> fontUnicodePageD5();

        @Nullable Resource<Image> fontUnicodePageD6();

        @Nullable Resource<Image> fontUnicodePageD7();

        @Nullable Resource<Image> fontUnicodePageF9();

        @Nullable Resource<Image> fontUnicodePageFa();

        @Nullable Resource<Image> fontUnicodePageFb();

        @Nullable Resource<Image> fontUnicodePageFc();

        @Nullable Resource<Image> fontUnicodePageFd();

        @Nullable Resource<Image> fontUnicodePageFe();

        @Nullable Resource<Image> fontUnicodePageFf();

        @Nullable Resource<Image> guiAchievementAchievementBackground();

        @Nullable Resource<Image> guiAchievementAchievementIcons();

        @Nullable Resource<Image> guiBars();

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiContainerAnvil();

        @Nullable Resource<Image> guiContainerBeacon();

        @Nullable Resource<Image> guiContainerBrewingStand();

        @Nullable Resource<Image> guiContainerCraftingTable();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabItems();

        @Nullable Resource<Image> guiContainerCreativeInventoryTabs();

        @Nullable Resource<Image> guiContainerDispenser();

        @Nullable Resource<Image> guiContainerEnchantingTable();

        @Nullable Resource<Image> guiContainerFurnace();

        @Nullable Resource<Image> guiContainerGeneric54();

        @Nullable Resource<Image> guiContainerHopper();

        @Nullable Resource<Image> guiContainerHorse();

        @Nullable Resource<Image> guiContainerInventory();

        @Nullable Resource<Image> guiContainerStatsIcons();

        @Nullable Resource<Image> guiContainerVillager();

        @Nullable Resource<Image> guiDemoBackground();

        @Nullable Resource<Image> guiIcons();

        @Nullable Resource<Image> guiOptionsBackground();

        @Nullable Resource<Image> guiPresetsChaos();

        @Nullable Resource<Image> guiPresetsDelight();

        @Nullable Resource<Image> guiPresetsDrought();

        @Nullable Resource<Image> guiPresetsIsles();

        @Nullable Resource<Image> guiPresetsLuck();

        @Nullable Resource<Image> guiPresetsMadness();

        @Nullable Resource<Image> guiPresetsWater();

        @Nullable Resource<Image> guiResourcePacks();

        @Nullable Resource<Image> guiServerSelection();

        @Nullable Resource<Image> guiSpectatorWidgets();

        @Nullable Resource<Image> guiStreamIndicator();

        @Nullable Resource<Image> guiTitleBackgroundPanorama0();

        @Nullable Resource<Image> guiTitleBackgroundPanorama1();

        @Nullable Resource<Image> guiTitleBackgroundPanorama2();

        @Nullable Resource<Image> guiTitleBackgroundPanorama3();

        @Nullable Resource<Image> guiTitleBackgroundPanorama4();

        @Nullable Resource<Image> guiTitleBackgroundPanorama5();

        @Nullable Resource<Image> guiTitleMinecraft();

        @Nullable Resource<Image> guiTitleMojang();

        @Nullable Resource<Image> guiWidgets();

        @Nullable Resource<Image> guiWorldSelection();

        @Nullable Resource<Image> itemAcaciaBoat();

        @Nullable Resource<Image> itemApple();

        @Nullable Resource<Image> itemAppleGolden();

        @Nullable Resource<Image> itemArrow();

        @Nullable Resource<Image> itemBannerBase();

        @Nullable Resource<Image> itemBannerOverlay();

        @Nullable Resource<Image> itemBarrier();

        @Nullable Resource<Image> itemBed();

        @Nullable Resource<Image> itemBeefCooked();

        @Nullable Resource<Image> itemBeefRaw();

        @Nullable Resource<Image> itemBeetroot();

        @Nullable Resource<Image> itemBeetrootSeeds();

        @Nullable Resource<Image> itemBeetrootSoup();

        @Nullable Resource<Image> itemBirchBoat();

        @Nullable Resource<Image> itemBlazePowder();

        @Nullable Resource<Image> itemBlazeRod();

        @Nullable Resource<Image> itemBone();

        @Nullable Resource<Image> itemBookEnchanted();

        @Nullable Resource<Image> itemBookNormal();

        @Nullable Resource<Image> itemBookWritable();

        @Nullable Resource<Image> itemBookWritten();

        @Nullable Resource<Image> itemBowPulling0();

        @Nullable Resource<Image> itemBowPulling1();

        @Nullable Resource<Image> itemBowPulling2();

        @Nullable Resource<Image> itemBowStandby();

        @Nullable Resource<Image> itemBowl();

        @Nullable Resource<Image> itemBread();

        @Nullable Resource<Image> itemBrewingStand();

        @Nullable Resource<Image> itemBrick();

        @Nullable Resource<Image> itemBrokenElytra();

        @Nullable Resource<Image> itemBucketEmpty();

        @Nullable Resource<Image> itemBucketLava();

        @Nullable Resource<Image> itemBucketMilk();

        @Nullable Resource<Image> itemBucketWater();

        @Nullable Resource<Image> itemCake();

        @Nullable Resource<Image> itemCarrot();

        @Nullable Resource<Image> itemCarrotGolden();

        @Nullable Resource<Image> itemCarrotOnAStick();

        @Nullable Resource<Image> itemCauldron();

        @Nullable Resource<Image> itemChainmailBoots();

        @Nullable Resource<Image> itemChainmailChestplate();

        @Nullable Resource<Image> itemChainmailHelmet();

        @Nullable Resource<Image> itemChainmailLeggings();

        @Nullable Resource<Image> itemCharcoal();

        @Nullable Resource<Image> itemChickenCooked();

        @Nullable Resource<Image> itemChickenRaw();

        @Nullable Resource<Image> itemChorusFruit();

        @Nullable Resource<Image> itemChorusFruitPopped();

        @Nullable Resource<Image> itemClayBall();

        @Nullable Resource<Image> itemClock00();

        @Nullable Resource<Image> itemClock01();

        @Nullable Resource<Image> itemClock02();

        @Nullable Resource<Image> itemClock03();

        @Nullable Resource<Image> itemClock04();

        @Nullable Resource<Image> itemClock05();

        @Nullable Resource<Image> itemClock06();

        @Nullable Resource<Image> itemClock07();

        @Nullable Resource<Image> itemClock08();

        @Nullable Resource<Image> itemClock09();

        @Nullable Resource<Image> itemClock10();

        @Nullable Resource<Image> itemClock11();

        @Nullable Resource<Image> itemClock12();

        @Nullable Resource<Image> itemClock13();

        @Nullable Resource<Image> itemClock14();

        @Nullable Resource<Image> itemClock15();

        @Nullable Resource<Image> itemClock16();

        @Nullable Resource<Image> itemClock17();

        @Nullable Resource<Image> itemClock18();

        @Nullable Resource<Image> itemClock19();

        @Nullable Resource<Image> itemClock20();

        @Nullable Resource<Image> itemClock21();

        @Nullable Resource<Image> itemClock22();

        @Nullable Resource<Image> itemClock23();

        @Nullable Resource<Image> itemClock24();

        @Nullable Resource<Image> itemClock25();

        @Nullable Resource<Image> itemClock26();

        @Nullable Resource<Image> itemClock27();

        @Nullable Resource<Image> itemClock28();

        @Nullable Resource<Image> itemClock29();

        @Nullable Resource<Image> itemClock30();

        @Nullable Resource<Image> itemClock31();

        @Nullable Resource<Image> itemClock32();

        @Nullable Resource<Image> itemClock33();

        @Nullable Resource<Image> itemClock34();

        @Nullable Resource<Image> itemClock35();

        @Nullable Resource<Image> itemClock36();

        @Nullable Resource<Image> itemClock37();

        @Nullable Resource<Image> itemClock38();

        @Nullable Resource<Image> itemClock39();

        @Nullable Resource<Image> itemClock40();

        @Nullable Resource<Image> itemClock41();

        @Nullable Resource<Image> itemClock42();

        @Nullable Resource<Image> itemClock43();

        @Nullable Resource<Image> itemClock44();

        @Nullable Resource<Image> itemClock45();

        @Nullable Resource<Image> itemClock46();

        @Nullable Resource<Image> itemClock47();

        @Nullable Resource<Image> itemClock48();

        @Nullable Resource<Image> itemClock49();

        @Nullable Resource<Image> itemClock50();

        @Nullable Resource<Image> itemClock51();

        @Nullable Resource<Image> itemClock52();

        @Nullable Resource<Image> itemClock53();

        @Nullable Resource<Image> itemClock54();

        @Nullable Resource<Image> itemClock55();

        @Nullable Resource<Image> itemClock56();

        @Nullable Resource<Image> itemClock57();

        @Nullable Resource<Image> itemClock58();

        @Nullable Resource<Image> itemClock59();

        @Nullable Resource<Image> itemClock60();

        @Nullable Resource<Image> itemClock61();

        @Nullable Resource<Image> itemClock62();

        @Nullable Resource<Image> itemClock63();

        @Nullable Resource<Image> itemCoal();

        @Nullable Resource<Image> itemComparator();

        @Nullable Resource<Image> itemCompass00();

        @Nullable Resource<Image> itemCompass01();

        @Nullable Resource<Image> itemCompass02();

        @Nullable Resource<Image> itemCompass03();

        @Nullable Resource<Image> itemCompass04();

        @Nullable Resource<Image> itemCompass05();

        @Nullable Resource<Image> itemCompass06();

        @Nullable Resource<Image> itemCompass07();

        @Nullable Resource<Image> itemCompass08();

        @Nullable Resource<Image> itemCompass09();

        @Nullable Resource<Image> itemCompass10();

        @Nullable Resource<Image> itemCompass11();

        @Nullable Resource<Image> itemCompass12();

        @Nullable Resource<Image> itemCompass13();

        @Nullable Resource<Image> itemCompass14();

        @Nullable Resource<Image> itemCompass15();

        @Nullable Resource<Image> itemCompass16();

        @Nullable Resource<Image> itemCompass17();

        @Nullable Resource<Image> itemCompass18();

        @Nullable Resource<Image> itemCompass19();

        @Nullable Resource<Image> itemCompass20();

        @Nullable Resource<Image> itemCompass21();

        @Nullable Resource<Image> itemCompass22();

        @Nullable Resource<Image> itemCompass23();

        @Nullable Resource<Image> itemCompass24();

        @Nullable Resource<Image> itemCompass25();

        @Nullable Resource<Image> itemCompass26();

        @Nullable Resource<Image> itemCompass27();

        @Nullable Resource<Image> itemCompass28();

        @Nullable Resource<Image> itemCompass29();

        @Nullable Resource<Image> itemCompass30();

        @Nullable Resource<Image> itemCompass31();

        @Nullable Resource<Image> itemCookie();

        @Nullable Resource<Image> itemDarkOakBoat();

        @Nullable Resource<Image> itemDiamond();

        @Nullable Resource<Image> itemDiamondAxe();

        @Nullable Resource<Image> itemDiamondBoots();

        @Nullable Resource<Image> itemDiamondChestplate();

        @Nullable Resource<Image> itemDiamondHelmet();

        @Nullable Resource<Image> itemDiamondHoe();

        @Nullable Resource<Image> itemDiamondHorseArmor();

        @Nullable Resource<Image> itemDiamondLeggings();

        @Nullable Resource<Image> itemDiamondPickaxe();

        @Nullable Resource<Image> itemDiamondShovel();

        @Nullable Resource<Image> itemDiamondSword();

        @Nullable Resource<Image> itemDoorAcacia();

        @Nullable Resource<Image> itemDoorBirch();

        @Nullable Resource<Image> itemDoorDarkOak();

        @Nullable Resource<Image> itemDoorIron();

        @Nullable Resource<Image> itemDoorJungle();

        @Nullable Resource<Image> itemDoorSpruce();

        @Nullable Resource<Image> itemDoorWood();

        @Nullable Resource<Image> itemDragonBreath();

        @Nullable Resource<Image> itemDyePowderBlack();

        @Nullable Resource<Image> itemDyePowderBlue();

        @Nullable Resource<Image> itemDyePowderBrown();

        @Nullable Resource<Image> itemDyePowderCyan();

        @Nullable Resource<Image> itemDyePowderGray();

        @Nullable Resource<Image> itemDyePowderGreen();

        @Nullable Resource<Image> itemDyePowderLightBlue();

        @Nullable Resource<Image> itemDyePowderLime();

        @Nullable Resource<Image> itemDyePowderMagenta();

        @Nullable Resource<Image> itemDyePowderOrange();

        @Nullable Resource<Image> itemDyePowderPink();

        @Nullable Resource<Image> itemDyePowderPurple();

        @Nullable Resource<Image> itemDyePowderRed();

        @Nullable Resource<Image> itemDyePowderSilver();

        @Nullable Resource<Image> itemDyePowderWhite();

        @Nullable Resource<Image> itemDyePowderYellow();

        @Nullable Resource<Image> itemEgg();

        @Nullable Resource<Image> itemElytra();

        @Nullable Resource<Image> itemEmerald();

        @Nullable Resource<Image> itemEmptyArmorSlotBoots();

        @Nullable Resource<Image> itemEmptyArmorSlotChestplate();

        @Nullable Resource<Image> itemEmptyArmorSlotHelmet();

        @Nullable Resource<Image> itemEmptyArmorSlotLeggings();

        @Nullable Resource<Image> itemEmptyArmorSlotShield();

        @Nullable Resource<Image> itemEndCrystal();

        @Nullable Resource<Image> itemEnderEye();

        @Nullable Resource<Image> itemEnderPearl();

        @Nullable Resource<Image> itemExperienceBottle();

        @Nullable Resource<Image> itemFeather();

        @Nullable Resource<Image> itemFireball();

        @Nullable Resource<Image> itemFireworks();

        @Nullable Resource<Image> itemFireworksCharge();

        @Nullable Resource<Image> itemFireworksChargeOverlay();

        @Nullable Resource<Image> itemFishClownfishRaw();

        @Nullable Resource<Image> itemFishCodCooked();

        @Nullable Resource<Image> itemFishCodRaw();

        @Nullable Resource<Image> itemFishPufferfishRaw();

        @Nullable Resource<Image> itemFishSalmonCooked();

        @Nullable Resource<Image> itemFishSalmonRaw();

        @Nullable Resource<Image> itemFishingRodCast();

        @Nullable Resource<Image> itemFishingRodUncast();

        @Nullable Resource<Image> itemFlint();

        @Nullable Resource<Image> itemFlintAndSteel();

        @Nullable Resource<Image> itemFlowerPot();

        @Nullable Resource<Image> itemGhastTear();

        @Nullable Resource<Image> itemGlowstoneDust();

        @Nullable Resource<Image> itemGoldAxe();

        @Nullable Resource<Image> itemGoldBoots();

        @Nullable Resource<Image> itemGoldChestplate();

        @Nullable Resource<Image> itemGoldHelmet();

        @Nullable Resource<Image> itemGoldHoe();

        @Nullable Resource<Image> itemGoldHorseArmor();

        @Nullable Resource<Image> itemGoldIngot();

        @Nullable Resource<Image> itemGoldLeggings();

        @Nullable Resource<Image> itemGoldNugget();

        @Nullable Resource<Image> itemGoldPickaxe();

        @Nullable Resource<Image> itemGoldShovel();

        @Nullable Resource<Image> itemGoldSword();

        @Nullable Resource<Image> itemGunpowder();

        @Nullable Resource<Image> itemHopper();

        @Nullable Resource<Image> itemIronAxe();

        @Nullable Resource<Image> itemIronBoots();

        @Nullable Resource<Image> itemIronChestplate();

        @Nullable Resource<Image> itemIronHelmet();

        @Nullable Resource<Image> itemIronHoe();

        @Nullable Resource<Image> itemIronHorseArmor();

        @Nullable Resource<Image> itemIronIngot();

        @Nullable Resource<Image> itemIronLeggings();

        @Nullable Resource<Image> itemIronPickaxe();

        @Nullable Resource<Image> itemIronShovel();

        @Nullable Resource<Image> itemIronSword();

        @Nullable Resource<Image> itemItemFrame();

        @Nullable Resource<Image> itemJungleBoat();

        @Nullable Resource<Image> itemLead();

        @Nullable Resource<Image> itemLeather();

        @Nullable Resource<Image> itemLeatherBoots();

        @Nullable Resource<Image> itemLeatherBootsOverlay();

        @Nullable Resource<Image> itemLeatherChestplate();

        @Nullable Resource<Image> itemLeatherChestplateOverlay();

        @Nullable Resource<Image> itemLeatherHelmet();

        @Nullable Resource<Image> itemLeatherHelmetOverlay();

        @Nullable Resource<Image> itemLeatherLeggings();

        @Nullable Resource<Image> itemLeatherLeggingsOverlay();

        @Nullable Resource<Image> itemMagmaCream();

        @Nullable Resource<Image> itemMapEmpty();

        @Nullable Resource<Image> itemMapFilled();

        @Nullable Resource<Image> itemMelon();

        @Nullable Resource<Image> itemMelonSpeckled();

        @Nullable Resource<Image> itemMinecartChest();

        @Nullable Resource<Image> itemMinecartCommandBlock();

        @Nullable Resource<Image> itemMinecartFurnace();

        @Nullable Resource<Image> itemMinecartHopper();

        @Nullable Resource<Image> itemMinecartNormal();

        @Nullable Resource<Image> itemMinecartTnt();

        @Nullable Resource<Image> itemMushroomStew();

        @Nullable Resource<Image> itemMuttonCooked();

        @Nullable Resource<Image> itemMuttonRaw();

        @Nullable Resource<Image> itemNameTag();

        @Nullable Resource<Image> itemNetherStar();

        @Nullable Resource<Image> itemNetherWart();

        @Nullable Resource<Image> itemNetherbrick();

        @Nullable Resource<Image> itemOakBoat();

        @Nullable Resource<Image> itemPainting();

        @Nullable Resource<Image> itemPaper();

        @Nullable Resource<Image> itemPorkchopCooked();

        @Nullable Resource<Image> itemPorkchopRaw();

        @Nullable Resource<Image> itemPotato();

        @Nullable Resource<Image> itemPotatoBaked();

        @Nullable Resource<Image> itemPotatoPoisonous();

        @Nullable Resource<Image> itemPotionBottleDrinkable();

        @Nullable Resource<Image> itemPotionBottleEmpty();

        @Nullable Resource<Image> itemPotionBottleLingering();

        @Nullable Resource<Image> itemPotionBottleSplash();

        @Nullable Resource<Image> itemPotionOverlay();

        @Nullable Resource<Image> itemPrismarineCrystals();

        @Nullable Resource<Image> itemPrismarineShard();

        @Nullable Resource<Image> itemPumpkinPie();

        @Nullable Resource<Image> itemQuartz();

        @Nullable Resource<Image> itemRabbitCooked();

        @Nullable Resource<Image> itemRabbitFoot();

        @Nullable Resource<Image> itemRabbitHide();

        @Nullable Resource<Image> itemRabbitRaw();

        @Nullable Resource<Image> itemRabbitStew();

        @Nullable Resource<Image> itemRecord11();

        @Nullable Resource<Image> itemRecord13();

        @Nullable Resource<Image> itemRecordBlocks();

        @Nullable Resource<Image> itemRecordCat();

        @Nullable Resource<Image> itemRecordChirp();

        @Nullable Resource<Image> itemRecordFar();

        @Nullable Resource<Image> itemRecordMall();

        @Nullable Resource<Image> itemRecordMellohi();

        @Nullable Resource<Image> itemRecordStal();

        @Nullable Resource<Image> itemRecordStrad();

        @Nullable Resource<Image> itemRecordWait();

        @Nullable Resource<Image> itemRecordWard();

        @Nullable Resource<Image> itemRedstoneDust();

        @Nullable Resource<Image> itemReeds();

        @Nullable Resource<Image> itemRepeater();

        @Nullable Resource<Image> itemRottenFlesh();

        @Nullable Resource<Image> itemRuby();

        @Nullable Resource<Image> itemSaddle();

        @Nullable Resource<Image> itemSeedsMelon();

        @Nullable Resource<Image> itemSeedsPumpkin();

        @Nullable Resource<Image> itemSeedsWheat();

        @Nullable Resource<Image> itemShears();

        @Nullable Resource<Image> itemSign();

        @Nullable Resource<Image> itemSlimeball();

        @Nullable Resource<Image> itemSnowball();

        @Nullable Resource<Image> itemSpawnEgg();

        @Nullable Resource<Image> itemSpawnEggOverlay();

        @Nullable Resource<Image> itemSpectralArrow();

        @Nullable Resource<Image> itemSpiderEye();

        @Nullable Resource<Image> itemSpiderEyeFermented();

        @Nullable Resource<Image> itemSpruceBoat();

        @Nullable Resource<Image> itemStick();

        @Nullable Resource<Image> itemStoneAxe();

        @Nullable Resource<Image> itemStoneHoe();

        @Nullable Resource<Image> itemStonePickaxe();

        @Nullable Resource<Image> itemStoneShovel();

        @Nullable Resource<Image> itemStoneSword();

        @Nullable Resource<Image> itemString();

        @Nullable Resource<Image> itemSugar();

        @Nullable Resource<Image> itemTippedArrowBase();

        @Nullable Resource<Image> itemTippedArrowHead();

        @Nullable Resource<Image> itemWheat();

        @Nullable Resource<Image> itemWoodAxe();

        @Nullable Resource<Image> itemWoodHoe();

        @Nullable Resource<Image> itemWoodPickaxe();

        @Nullable Resource<Image> itemWoodShovel();

        @Nullable Resource<Image> itemWoodSword();

        @Nullable Resource<Image> itemWoodenArmorstand();

        @Nullable Resource<Image> mapMapBackground();

        @Nullable Resource<Image> mapMapIcons();

        @Nullable Resource<Image> miscEnchantedItemGlint();

        @Nullable Resource<Image> miscForcefield();

        @Nullable Resource<Image> miscPumpkinblur();

        @Nullable Resource<Image> miscShadow();

        @Nullable Resource<Image> miscUnderwater();

        @Nullable Resource<Image> miscUnknownPack();

        @Nullable Resource<Image> miscUnknownServer();

        @Nullable Resource<Image> miscVignette();

        @Nullable Resource<Image> modelsArmorChainmailLayer1();

        @Nullable Resource<Image> modelsArmorChainmailLayer2();

        @Nullable Resource<Image> modelsArmorDiamondLayer1();

        @Nullable Resource<Image> modelsArmorDiamondLayer2();

        @Nullable Resource<Image> modelsArmorGoldLayer1();

        @Nullable Resource<Image> modelsArmorGoldLayer2();

        @Nullable Resource<Image> modelsArmorIronLayer1();

        @Nullable Resource<Image> modelsArmorIronLayer2();

        @Nullable Resource<Image> modelsArmorLeatherLayer1();

        @Nullable Resource<Image> modelsArmorLeatherLayer1Overlay();

        @Nullable Resource<Image> modelsArmorLeatherLayer2();

        @Nullable Resource<Image> modelsArmorLeatherLayer2Overlay();

        @Nullable Resource<Image> paintingPaintingsKristofferZetterstrand();

        @Nullable Resource<Image> particleFootprint();

        @Nullable Resource<Image> particleParticles();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @Nullable Resource<Model> blockAcaciaBark();

        @Nullable Resource<Model> blockAcaciaDoorBottom();

        @Nullable Resource<Model> blockAcaciaDoorBottomRh();

        @Nullable Resource<Model> blockAcaciaDoorTop();

        @Nullable Resource<Model> blockAcaciaDoorTopRh();

        @Nullable Resource<Model> blockAcaciaFenceGateClosed();

        @Nullable Resource<Model> blockAcaciaFenceGateOpen();

        @Nullable Resource<Model> blockAcaciaFenceInventory();

        @Nullable Resource<Model> blockAcaciaFencePost();

        @Nullable Resource<Model> blockAcaciaFenceSide();

        @Nullable Resource<Model> blockAcaciaInnerStairs();

        @Nullable Resource<Model> blockAcaciaLeaves();

        @Nullable Resource<Model> blockAcaciaLog();

        @Nullable Resource<Model> blockAcaciaOuterStairs();

        @Nullable Resource<Model> blockAcaciaPlanks();

        @Nullable Resource<Model> blockAcaciaSapling();

        @Nullable Resource<Model> blockAcaciaStairs();

        @Nullable Resource<Model> blockAcaciaWallGateClosed();

        @Nullable Resource<Model> blockAcaciaWallGateOpen();

        @Nullable Resource<Model> blockActivatorRailActiveFlat();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedNe();

        @Nullable Resource<Model> blockActivatorRailActiveRaisedSw();

        @Nullable Resource<Model> blockActivatorRailFlat();

        @Nullable Resource<Model> blockActivatorRailRaisedNe();

        @Nullable Resource<Model> blockActivatorRailRaisedSw();

        @Nullable Resource<Model> blockAllium();

        @Nullable Resource<Model> blockAndesite();

        @Nullable Resource<Model> blockAndesiteSmooth();

        @Nullable Resource<Model> blockAnvil();

        @Nullable Resource<Model> blockAnvilSlightlyDamaged();

        @Nullable Resource<Model> blockAnvilUndamaged();

        @Nullable Resource<Model> blockAnvilVeryDamaged();

        @Nullable Resource<Model> blockBeacon();

        @Nullable Resource<Model> blockBedFoot();

        @Nullable Resource<Model> blockBedHead();

        @Nullable Resource<Model> blockBedrock();

        @Nullable Resource<Model> blockBedrockMirrored();

        @Nullable Resource<Model> blockBeetrootsStage0();

        @Nullable Resource<Model> blockBeetrootsStage1();

        @Nullable Resource<Model> blockBeetrootsStage2();

        @Nullable Resource<Model> blockBeetrootsStage3();

        @Nullable Resource<Model> blockBirchBark();

        @Nullable Resource<Model> blockBirchDoorBottom();

        @Nullable Resource<Model> blockBirchDoorBottomRh();

        @Nullable Resource<Model> blockBirchDoorTop();

        @Nullable Resource<Model> blockBirchDoorTopRh();

        @Nullable Resource<Model> blockBirchFenceGateClosed();

        @Nullable Resource<Model> blockBirchFenceGateOpen();

        @Nullable Resource<Model> blockBirchFenceInventory();

        @Nullable Resource<Model> blockBirchFencePost();

        @Nullable Resource<Model> blockBirchFenceSide();

        @Nullable Resource<Model> blockBirchInnerStairs();

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchOuterStairs();

        @Nullable Resource<Model> blockBirchPlanks();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockBirchWallGateClosed();

        @Nullable Resource<Model> blockBirchWallGateOpen();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlackStainedGlassPanePost();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlackWool();

        @Nullable Resource<Model> blockBlock();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBlueWool();

        @Nullable Resource<Model> blockBookshelf();

        @Nullable Resource<Model> blockBrewingStand();

        @Nullable Resource<Model> blockBrewingStandBottle0();

        @Nullable Resource<Model> blockBrewingStandBottle1();

        @Nullable Resource<Model> blockBrewingStandBottle2();

        @Nullable Resource<Model> blockBrewingStandEmpty0();

        @Nullable Resource<Model> blockBrewingStandEmpty1();

        @Nullable Resource<Model> blockBrewingStandEmpty2();

        @Nullable Resource<Model> blockBrick();

        @Nullable Resource<Model> blockBrickInnerStairs();

        @Nullable Resource<Model> blockBrickOuterStairs();

        @Nullable Resource<Model> blockBrickStairs();

        @Nullable Resource<Model> blockBrownMushroom();

        @Nullable Resource<Model> blockBrownMushroomBlockC();

        @Nullable Resource<Model> blockBrownMushroomBlockCapAll();

        @Nullable Resource<Model> blockBrownMushroomBlockE();

        @Nullable Resource<Model> blockBrownMushroomBlockInsideAll();

        @Nullable Resource<Model> blockBrownMushroomBlockN();

        @Nullable Resource<Model> blockBrownMushroomBlockNe();

        @Nullable Resource<Model> blockBrownMushroomBlockNw();

        @Nullable Resource<Model> blockBrownMushroomBlockS();

        @Nullable Resource<Model> blockBrownMushroomBlockSe();

        @Nullable Resource<Model> blockBrownMushroomBlockStem();

        @Nullable Resource<Model> blockBrownMushroomBlockStemAll();

        @Nullable Resource<Model> blockBrownMushroomBlockSw();

        @Nullable Resource<Model> blockBrownMushroomBlockW();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNoside();

        @Nullable Resource<Model> blockBrownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockBrownStainedGlassPanePost();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSide();

        @Nullable Resource<Model> blockBrownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockBrownWool();

        @Nullable Resource<Model> blockButton();

        @Nullable Resource<Model> blockButtonInventory();

        @Nullable Resource<Model> blockButtonPressed();

        @Nullable Resource<Model> blockCactus();

        @Nullable Resource<Model> blockCakeSlice1();

        @Nullable Resource<Model> blockCakeSlice2();

        @Nullable Resource<Model> blockCakeSlice3();

        @Nullable Resource<Model> blockCakeSlice4();

        @Nullable Resource<Model> blockCakeSlice5();

        @Nullable Resource<Model> blockCakeSlice6();

        @Nullable Resource<Model> blockCakeUneaten();

        @Nullable Resource<Model> blockCarpet();

        @Nullable Resource<Model> blockCarpetBlack();

        @Nullable Resource<Model> blockCarpetBlue();

        @Nullable Resource<Model> blockCarpetBrown();

        @Nullable Resource<Model> blockCarpetCyan();

        @Nullable Resource<Model> blockCarpetGray();

        @Nullable Resource<Model> blockCarpetGreen();

        @Nullable Resource<Model> blockCarpetLightBlue();

        @Nullable Resource<Model> blockCarpetLime();

        @Nullable Resource<Model> blockCarpetMagenta();

        @Nullable Resource<Model> blockCarpetOrange();

        @Nullable Resource<Model> blockCarpetPink();

        @Nullable Resource<Model> blockCarpetPurple();

        @Nullable Resource<Model> blockCarpetRed();

        @Nullable Resource<Model> blockCarpetSilver();

        @Nullable Resource<Model> blockCarpetWhite();

        @Nullable Resource<Model> blockCarpetYellow();

        @Nullable Resource<Model> blockCarrotsStage0();

        @Nullable Resource<Model> blockCarrotsStage1();

        @Nullable Resource<Model> blockCarrotsStage2();

        @Nullable Resource<Model> blockCarrotsStage3();

        @Nullable Resource<Model> blockCauldronEmpty();

        @Nullable Resource<Model> blockCauldronLevel1();

        @Nullable Resource<Model> blockCauldronLevel2();

        @Nullable Resource<Model> blockCauldronLevel3();

        @Nullable Resource<Model> blockChainCommandBlock();

        @Nullable Resource<Model> blockChainCommandBlockConditional();

        @Nullable Resource<Model> blockChorusFlower();

        @Nullable Resource<Model> blockChorusFlowerDead();

        @Nullable Resource<Model> blockChorusPlant();

        @Nullable Resource<Model> blockChorusPlantNoside();

        @Nullable Resource<Model> blockChorusPlantNoside1();

        @Nullable Resource<Model> blockChorusPlantNoside2();

        @Nullable Resource<Model> blockChorusPlantNoside3();

        @Nullable Resource<Model> blockChorusPlantSide();

        @Nullable Resource<Model> blockClay();

        @Nullable Resource<Model> blockCoalBlock();

        @Nullable Resource<Model> blockCoalOre();

        @Nullable Resource<Model> blockCoarseDirt();

        @Nullable Resource<Model> blockCobblestone();

        @Nullable Resource<Model> blockCobblestoneWallInventory();

        @Nullable Resource<Model> blockCobblestoneWallMossyInventory();

        @Nullable Resource<Model> blockCobblestoneWallNe();

        @Nullable Resource<Model> blockCobblestoneWallNs();

        @Nullable Resource<Model> blockCobblestoneWallNsAbove();

        @Nullable Resource<Model> blockCobblestoneWallNse();

        @Nullable Resource<Model> blockCobblestoneWallNsew();

        @Nullable Resource<Model> blockCobblestoneWallPost();

        @Nullable Resource<Model> blockCobblestoneWallSide();

        @Nullable Resource<Model> blockCocoaAge0S();

        @Nullable Resource<Model> blockCocoaAge1S();

        @Nullable Resource<Model> blockCocoaAge2S();

        @Nullable Resource<Model> blockColumnSide();

        @Nullable Resource<Model> blockCommandBlock();

        @Nullable Resource<Model> blockCommandBlockConditional();

        @Nullable Resource<Model> blockComparatorLit();

        @Nullable Resource<Model> blockComparatorLitSubtract();

        @Nullable Resource<Model> blockComparatorUnlit();

        @Nullable Resource<Model> blockComparatorUnlitSubtract();

        @Nullable Resource<Model> blockCraftingTable();

        @Nullable Resource<Model> blockCrop();

        @Nullable Resource<Model> blockCross();

        @Nullable Resource<Model> blockCube();

        @Nullable Resource<Model> blockCubeAll();

        @Nullable Resource<Model> blockCubeBottomTop();

        @Nullable Resource<Model> blockCubeColumn();

        @Nullable Resource<Model> blockCubeDirectional();

        @Nullable Resource<Model> blockCubeMirrored();

        @Nullable Resource<Model> blockCubeMirroredAll();

        @Nullable Resource<Model> blockCubeTop();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNoside();

        @Nullable Resource<Model> blockCyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockCyanStainedGlassPanePost();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSide();

        @Nullable Resource<Model> blockCyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockCyanWool();

        @Nullable Resource<Model> blockDaisy();

        @Nullable Resource<Model> blockDandelion();

        @Nullable Resource<Model> blockDarkOakBark();

        @Nullable Resource<Model> blockDarkOakDoorBottom();

        @Nullable Resource<Model> blockDarkOakDoorBottomRh();

        @Nullable Resource<Model> blockDarkOakDoorTop();

        @Nullable Resource<Model> blockDarkOakDoorTopRh();

        @Nullable Resource<Model> blockDarkOakFenceGateClosed();

        @Nullable Resource<Model> blockDarkOakFenceGateOpen();

        @Nullable Resource<Model> blockDarkOakFenceInventory();

        @Nullable Resource<Model> blockDarkOakFencePost();

        @Nullable Resource<Model> blockDarkOakFenceSide();

        @Nullable Resource<Model> blockDarkOakInnerStairs();

        @Nullable Resource<Model> blockDarkOakLeaves();

        @Nullable Resource<Model> blockDarkOakLog();

        @Nullable Resource<Model> blockDarkOakOuterStairs();

        @Nullable Resource<Model> blockDarkOakPlanks();

        @Nullable Resource<Model> blockDarkOakSapling();

        @Nullable Resource<Model> blockDarkOakStairs();

        @Nullable Resource<Model> blockDarkOakWallGateClosed();

        @Nullable Resource<Model> blockDarkOakWallGateOpen();

        @Nullable Resource<Model> blockDaylightDetector();

        @Nullable Resource<Model> blockDaylightDetectorInverted();

        @Nullable Resource<Model> blockDeadBush();

        @Nullable Resource<Model> blockDetectorRailFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredFlat();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedNe();

        @Nullable Resource<Model> blockDetectorRailPoweredRaisedSw();

        @Nullable Resource<Model> blockDetectorRailRaisedNe();

        @Nullable Resource<Model> blockDetectorRailRaisedSw();

        @Nullable Resource<Model> blockDiamondBlock();

        @Nullable Resource<Model> blockDiamondOre();

        @Nullable Resource<Model> blockDiorite();

        @Nullable Resource<Model> blockDioriteSmooth();

        @Nullable Resource<Model> blockDirt();

        @Nullable Resource<Model> blockDispenser();

        @Nullable Resource<Model> blockDispenserVertical();

        @Nullable Resource<Model> blockDoorBottom();

        @Nullable Resource<Model> blockDoorBottomRh();

        @Nullable Resource<Model> blockDoorTop();

        @Nullable Resource<Model> blockDoorTopRh();

        @Nullable Resource<Model> blockDoubleFernBottom();

        @Nullable Resource<Model> blockDoubleFernTop();

        @Nullable Resource<Model> blockDoubleGrassBottom();

        @Nullable Resource<Model> blockDoubleGrassTop();

        @Nullable Resource<Model> blockDoublePaeoniaBottom();

        @Nullable Resource<Model> blockDoublePaeoniaTop();

        @Nullable Resource<Model> blockDoubleRoseBottom();

        @Nullable Resource<Model> blockDoubleRoseTop();

        @Nullable Resource<Model> blockDoubleStone();

        @Nullable Resource<Model> blockDoubleStoneTop();

        @Nullable Resource<Model> blockDoubleSunflowerBottom();

        @Nullable Resource<Model> blockDoubleSunflowerTop();

        @Nullable Resource<Model> blockDoubleSyringaBottom();

        @Nullable Resource<Model> blockDoubleSyringaTop();

        @Nullable Resource<Model> blockDragonEgg();

        @Nullable Resource<Model> blockDropper();

        @Nullable Resource<Model> blockDropperVertical();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEnchantingTableBase();

        @Nullable Resource<Model> blockEndBricks();

        @Nullable Resource<Model> blockEndPortalFrameEmpty();

        @Nullable Resource<Model> blockEndPortalFrameFilled();

        @Nullable Resource<Model> blockEndRod();

        @Nullable Resource<Model> blockEndStone();

        @Nullable Resource<Model> blockFarmland();

        @Nullable Resource<Model> blockFarmlandDry();

        @Nullable Resource<Model> blockFarmlandMoist();

        @Nullable Resource<Model> blockFenceGateClosed();

        @Nullable Resource<Model> blockFenceGateOpen();

        @Nullable Resource<Model> blockFenceInventory();

        @Nullable Resource<Model> blockFencePost();

        @Nullable Resource<Model> blockFenceSide();

        @Nullable Resource<Model> blockFern();

        @Nullable Resource<Model> blockFireFloor();

        @Nullable Resource<Model> blockFireFloor0();

        @Nullable Resource<Model> blockFireFloor1();

        @Nullable Resource<Model> blockFireSide();

        @Nullable Resource<Model> blockFireSide0();

        @Nullable Resource<Model> blockFireSide1();

        @Nullable Resource<Model> blockFireSideAlt();

        @Nullable Resource<Model> blockFireSideAlt0();

        @Nullable Resource<Model> blockFireSideAlt1();

        @Nullable Resource<Model> blockFireUp();

        @Nullable Resource<Model> blockFireUp0();

        @Nullable Resource<Model> blockFireUp1();

        @Nullable Resource<Model> blockFireUpAlt();

        @Nullable Resource<Model> blockFireUpAlt0();

        @Nullable Resource<Model> blockFireUpAlt1();

        @Nullable Resource<Model> blockFlowerPot();

        @Nullable Resource<Model> blockFlowerPotAcacia();

        @Nullable Resource<Model> blockFlowerPotAllium();

        @Nullable Resource<Model> blockFlowerPotBirch();

        @Nullable Resource<Model> blockFlowerPotCactus();

        @Nullable Resource<Model> blockFlowerPotCross();

        @Nullable Resource<Model> blockFlowerPotDaisy();

        @Nullable Resource<Model> blockFlowerPotDandelion();

        @Nullable Resource<Model> blockFlowerPotDarkOak();

        @Nullable Resource<Model> blockFlowerPotDeadBush();

        @Nullable Resource<Model> blockFlowerPotFern();

        @Nullable Resource<Model> blockFlowerPotHoustonia();

        @Nullable Resource<Model> blockFlowerPotJungle();

        @Nullable Resource<Model> blockFlowerPotMushroomBrown();

        @Nullable Resource<Model> blockFlowerPotMushroomRed();

        @Nullable Resource<Model> blockFlowerPotOak();

        @Nullable Resource<Model> blockFlowerPotOrchid();

        @Nullable Resource<Model> blockFlowerPotRose();

        @Nullable Resource<Model> blockFlowerPotSpruce();

        @Nullable Resource<Model> blockFlowerPotTulipOrange();

        @Nullable Resource<Model> blockFlowerPotTulipPink();

        @Nullable Resource<Model> blockFlowerPotTulipRed();

        @Nullable Resource<Model> blockFlowerPotTulipWhite();

        @Nullable Resource<Model> blockFrostedIce0();

        @Nullable Resource<Model> blockFrostedIce1();

        @Nullable Resource<Model> blockFrostedIce2();

        @Nullable Resource<Model> blockFrostedIce3();

        @Nullable Resource<Model> blockFurnace();

        @Nullable Resource<Model> blockGlass();

        @Nullable Resource<Model> blockGlassBlack();

        @Nullable Resource<Model> blockGlassBlue();

        @Nullable Resource<Model> blockGlassBrown();

        @Nullable Resource<Model> blockGlassCyan();

        @Nullable Resource<Model> blockGlassGray();

        @Nullable Resource<Model> blockGlassGreen();

        @Nullable Resource<Model> blockGlassLightBlue();

        @Nullable Resource<Model> blockGlassLime();

        @Nullable Resource<Model> blockGlassMagenta();

        @Nullable Resource<Model> blockGlassOrange();

        @Nullable Resource<Model> blockGlassPaneNoside();

        @Nullable Resource<Model> blockGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGlassPanePost();

        @Nullable Resource<Model> blockGlassPaneSide();

        @Nullable Resource<Model> blockGlassPaneSideAlt();

        @Nullable Resource<Model> blockGlassPink();

        @Nullable Resource<Model> blockGlassPurple();

        @Nullable Resource<Model> blockGlassRed();

        @Nullable Resource<Model> blockGlassSilver();

        @Nullable Resource<Model> blockGlassWhite();

        @Nullable Resource<Model> blockGlassYellow();

        @Nullable Resource<Model> blockGlowstone();

        @Nullable Resource<Model> blockGoldBlock();

        @Nullable Resource<Model> blockGoldOre();

        @Nullable Resource<Model> blockGoldenRailActiveFlat();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedNe();

        @Nullable Resource<Model> blockGoldenRailActiveRaisedSw();

        @Nullable Resource<Model> blockGoldenRailFlat();

        @Nullable Resource<Model> blockGoldenRailRaisedNe();

        @Nullable Resource<Model> blockGoldenRailRaisedSw();

        @Nullable Resource<Model> blockGranite();

        @Nullable Resource<Model> blockGraniteSmooth();

        @Nullable Resource<Model> blockGrass();

        @Nullable Resource<Model> blockGrassNormal();

        @Nullable Resource<Model> blockGrassPath();

        @Nullable Resource<Model> blockGrassSnowed();

        @Nullable Resource<Model> blockGravel();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGrayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGrayStainedGlassPanePost();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSide();

        @Nullable Resource<Model> blockGrayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGrayWool();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNoside();

        @Nullable Resource<Model> blockGreenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockGreenStainedGlassPanePost();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSide();

        @Nullable Resource<Model> blockGreenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockGreenWool();

        @Nullable Resource<Model> blockHalfSlab();

        @Nullable Resource<Model> blockHalfSlabAcacia();

        @Nullable Resource<Model> blockHalfSlabBirch();

        @Nullable Resource<Model> blockHalfSlabBrick();

        @Nullable Resource<Model> blockHalfSlabCobblestone();

        @Nullable Resource<Model> blockHalfSlabDarkOak();

        @Nullable Resource<Model> blockHalfSlabJungle();

        @Nullable Resource<Model> blockHalfSlabNetherBrick();

        @Nullable Resource<Model> blockHalfSlabOak();

        @Nullable Resource<Model> blockHalfSlabPurpur();

        @Nullable Resource<Model> blockHalfSlabQuartz();

        @Nullable Resource<Model> blockHalfSlabRedSandstone();

        @Nullable Resource<Model> blockHalfSlabSandstone();

        @Nullable Resource<Model> blockHalfSlabSpruce();

        @Nullable Resource<Model> blockHalfSlabStone();

        @Nullable Resource<Model> blockHalfSlabStoneBrick();

        @Nullable Resource<Model> blockHardenedClay();

        @Nullable Resource<Model> blockHardenedClayBlack();

        @Nullable Resource<Model> blockHardenedClayBlue();

        @Nullable Resource<Model> blockHardenedClayBrown();

        @Nullable Resource<Model> blockHardenedClayCyan();

        @Nullable Resource<Model> blockHardenedClayGray();

        @Nullable Resource<Model> blockHardenedClayGreen();

        @Nullable Resource<Model> blockHardenedClayLightBlue();

        @Nullable Resource<Model> blockHardenedClayLime();

        @Nullable Resource<Model> blockHardenedClayMagenta();

        @Nullable Resource<Model> blockHardenedClayOrange();

        @Nullable Resource<Model> blockHardenedClayPink();

        @Nullable Resource<Model> blockHardenedClayPurple();

        @Nullable Resource<Model> blockHardenedClayRed();

        @Nullable Resource<Model> blockHardenedClaySilver();

        @Nullable Resource<Model> blockHardenedClayWhite();

        @Nullable Resource<Model> blockHardenedClayYellow();

        @Nullable Resource<Model> blockHay();

        @Nullable Resource<Model> blockHeavyPressurePlateDown();

        @Nullable Resource<Model> blockHeavyPressurePlateUp();

        @Nullable Resource<Model> blockHopperDown();

        @Nullable Resource<Model> blockHopperSide();

        @Nullable Resource<Model> blockHoustonia();

        @Nullable Resource<Model> blockIce();

        @Nullable Resource<Model> blockInnerStairs();

        @Nullable Resource<Model> blockIronBarsCap();

        @Nullable Resource<Model> blockIronBarsCapAlt();

        @Nullable Resource<Model> blockIronBarsPost();

        @Nullable Resource<Model> blockIronBarsPostEnds();

        @Nullable Resource<Model> blockIronBarsSide();

        @Nullable Resource<Model> blockIronBarsSideAlt();

        @Nullable Resource<Model> blockIronBlock();

        @Nullable Resource<Model> blockIronDoorBottom();

        @Nullable Resource<Model> blockIronDoorBottomRh();

        @Nullable Resource<Model> blockIronDoorTop();

        @Nullable Resource<Model> blockIronDoorTopRh();

        @Nullable Resource<Model> blockIronOre();

        @Nullable Resource<Model> blockIronTrapdoorBottom();

        @Nullable Resource<Model> blockIronTrapdoorOpen();

        @Nullable Resource<Model> blockIronTrapdoorTop();

        @Nullable Resource<Model> blockItemFrame();

        @Nullable Resource<Model> blockItemFrameMap();

        @Nullable Resource<Model> blockJukebox();

        @Nullable Resource<Model> blockJungleBark();

        @Nullable Resource<Model> blockJungleDoorBottom();

        @Nullable Resource<Model> blockJungleDoorBottomRh();

        @Nullable Resource<Model> blockJungleDoorTop();

        @Nullable Resource<Model> blockJungleDoorTopRh();

        @Nullable Resource<Model> blockJungleFenceGateClosed();

        @Nullable Resource<Model> blockJungleFenceGateOpen();

        @Nullable Resource<Model> blockJungleFenceInventory();

        @Nullable Resource<Model> blockJungleFencePost();

        @Nullable Resource<Model> blockJungleFenceSide();

        @Nullable Resource<Model> blockJungleInnerStairs();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleOuterStairs();

        @Nullable Resource<Model> blockJunglePlanks();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockJungleWallGateClosed();

        @Nullable Resource<Model> blockJungleWallGateOpen();

        @Nullable Resource<Model> blockLadder();

        @Nullable Resource<Model> blockLapisBlock();

        @Nullable Resource<Model> blockLapisOre();

        @Nullable Resource<Model> blockLeaves();

        @Nullable Resource<Model> blockLever();

        @Nullable Resource<Model> blockLeverOff();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLightBlueStainedGlassPanePost();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> blockLightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLightBlueWool();

        @Nullable Resource<Model> blockLightPressurePlateDown();

        @Nullable Resource<Model> blockLightPressurePlateUp();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockLimeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockLimeStainedGlassPanePost();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSide();

        @Nullable Resource<Model> blockLimeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockLimeWool();

        @Nullable Resource<Model> blockLitFurnace();

        @Nullable Resource<Model> blockLitPumpkin();

        @Nullable Resource<Model> blockLitRedstoneLamp();

        @Nullable Resource<Model> blockLitRedstoneOre();

        @Nullable Resource<Model> blockLitRedstoneTorch();

        @Nullable Resource<Model> blockLitRedstoneTorchWall();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNoside();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockMagentaStainedGlassPanePost();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSide();

        @Nullable Resource<Model> blockMagentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockMagentaWool();

        @Nullable Resource<Model> blockMelon();

        @Nullable Resource<Model> blockMelonStemFruit();

        @Nullable Resource<Model> blockMelonStemGrowth0();

        @Nullable Resource<Model> blockMelonStemGrowth1();

        @Nullable Resource<Model> blockMelonStemGrowth2();

        @Nullable Resource<Model> blockMelonStemGrowth3();

        @Nullable Resource<Model> blockMelonStemGrowth4();

        @Nullable Resource<Model> blockMelonStemGrowth5();

        @Nullable Resource<Model> blockMelonStemGrowth6();

        @Nullable Resource<Model> blockMelonStemGrowth7();

        @Nullable Resource<Model> blockMobSpawnerCage();

        @Nullable Resource<Model> blockMossyCobblestone();

        @Nullable Resource<Model> blockMossyCobblestoneWallPost();

        @Nullable Resource<Model> blockMossyCobblestoneWallSide();

        @Nullable Resource<Model> blockMycelium();

        @Nullable Resource<Model> blockNetherBrick();

        @Nullable Resource<Model> blockNetherBrickFenceInventory();

        @Nullable Resource<Model> blockNetherBrickFencePost();

        @Nullable Resource<Model> blockNetherBrickFenceSide();

        @Nullable Resource<Model> blockNetherBrickInnerStairs();

        @Nullable Resource<Model> blockNetherBrickOuterStairs();

        @Nullable Resource<Model> blockNetherBrickStairs();

        @Nullable Resource<Model> blockNetherWartStage0();

        @Nullable Resource<Model> blockNetherWartStage1();

        @Nullable Resource<Model> blockNetherWartStage2();

        @Nullable Resource<Model> blockNetherrack();

        @Nullable Resource<Model> blockNormalRailCurved();

        @Nullable Resource<Model> blockNormalRailFlat();

        @Nullable Resource<Model> blockNormalRailRaisedNe();

        @Nullable Resource<Model> blockNormalRailRaisedSw();

        @Nullable Resource<Model> blockNormalTorch();

        @Nullable Resource<Model> blockNormalTorchWall();

        @Nullable Resource<Model> blockNoteblock();

        @Nullable Resource<Model> blockOakBark();

        @Nullable Resource<Model> blockOakFenceGateClosed();

        @Nullable Resource<Model> blockOakFenceGateOpen();

        @Nullable Resource<Model> blockOakFenceInventory();

        @Nullable Resource<Model> blockOakFencePost();

        @Nullable Resource<Model> blockOakFenceSide();

        @Nullable Resource<Model> blockOakInnerStairs();

        @Nullable Resource<Model> blockOakLeaves();

        @Nullable Resource<Model> blockOakLog();

        @Nullable Resource<Model> blockOakOuterStairs();

        @Nullable Resource<Model> blockOakPlanks();

        @Nullable Resource<Model> blockOakSapling();

        @Nullable Resource<Model> blockOakStairs();

        @Nullable Resource<Model> blockOakWallGateClosed();

        @Nullable Resource<Model> blockOakWallGateOpen();

        @Nullable Resource<Model> blockObsidian();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNoside();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockOrangeStainedGlassPanePost();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSide();

        @Nullable Resource<Model> blockOrangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockOrangeTulip();

        @Nullable Resource<Model> blockOrangeWool();

        @Nullable Resource<Model> blockOrchid();

        @Nullable Resource<Model> blockOrientable();

        @Nullable Resource<Model> blockOrientableVertical();

        @Nullable Resource<Model> blockOuterStairs();

        @Nullable Resource<Model> blockPackedIce();

        @Nullable Resource<Model> blockPaneNoside();

        @Nullable Resource<Model> blockPaneNosideAlt();

        @Nullable Resource<Model> blockPanePost();

        @Nullable Resource<Model> blockPaneSide();

        @Nullable Resource<Model> blockPaneSideAlt();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPinkStainedGlassPanePost();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSide();

        @Nullable Resource<Model> blockPinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPinkTulip();

        @Nullable Resource<Model> blockPinkWool();

        @Nullable Resource<Model> blockPiston();

        @Nullable Resource<Model> blockPistonExtended();

        @Nullable Resource<Model> blockPistonExtendedNormal();

        @Nullable Resource<Model> blockPistonHead();

        @Nullable Resource<Model> blockPistonHeadNormal();

        @Nullable Resource<Model> blockPistonHeadShort();

        @Nullable Resource<Model> blockPistonHeadShortNormal();

        @Nullable Resource<Model> blockPistonHeadShortSticky();

        @Nullable Resource<Model> blockPistonHeadSticky();

        @Nullable Resource<Model> blockPistonInventoryNormal();

        @Nullable Resource<Model> blockPistonInventorySticky();

        @Nullable Resource<Model> blockPistonNormal();

        @Nullable Resource<Model> blockPodzol();

        @Nullable Resource<Model> blockPoppy();

        @Nullable Resource<Model> blockPortalEw();

        @Nullable Resource<Model> blockPortalNs();

        @Nullable Resource<Model> blockPotatoesStage0();

        @Nullable Resource<Model> blockPotatoesStage1();

        @Nullable Resource<Model> blockPotatoesStage2();

        @Nullable Resource<Model> blockPotatoesStage3();

        @Nullable Resource<Model> blockPressurePlateDown();

        @Nullable Resource<Model> blockPressurePlateUp();

        @Nullable Resource<Model> blockPrismarineBricks();

        @Nullable Resource<Model> blockPrismarineDark();

        @Nullable Resource<Model> blockPrismarineRough();

        @Nullable Resource<Model> blockPumpkin();

        @Nullable Resource<Model> blockPumpkinStemFruit();

        @Nullable Resource<Model> blockPumpkinStemGrowth0();

        @Nullable Resource<Model> blockPumpkinStemGrowth1();

        @Nullable Resource<Model> blockPumpkinStemGrowth2();

        @Nullable Resource<Model> blockPumpkinStemGrowth3();

        @Nullable Resource<Model> blockPumpkinStemGrowth4();

        @Nullable Resource<Model> blockPumpkinStemGrowth5();

        @Nullable Resource<Model> blockPumpkinStemGrowth6();

        @Nullable Resource<Model> blockPumpkinStemGrowth7();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNoside();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockPurpleStainedGlassPanePost();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSide();

        @Nullable Resource<Model> blockPurpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockPurpleWool();

        @Nullable Resource<Model> blockPurpurBlock();

        @Nullable Resource<Model> blockPurpurInnerStairs();

        @Nullable Resource<Model> blockPurpurOuterStairs();

        @Nullable Resource<Model> blockPurpurPillarTop();

        @Nullable Resource<Model> blockPurpurStairs();

        @Nullable Resource<Model> blockQuartzChiseled();

        @Nullable Resource<Model> blockQuartzInnerStairs();

        @Nullable Resource<Model> blockQuartzLines();

        @Nullable Resource<Model> blockQuartzNormal();

        @Nullable Resource<Model> blockQuartzOre();

        @Nullable Resource<Model> blockQuartzOuterStairs();

        @Nullable Resource<Model> blockQuartzStairs();

        @Nullable Resource<Model> blockQuartzTop();

        @Nullable Resource<Model> blockRailCurved();

        @Nullable Resource<Model> blockRailFlat();

        @Nullable Resource<Model> blockRailRaisedNe();

        @Nullable Resource<Model> blockRailRaisedSw();

        @Nullable Resource<Model> blockRedMushroom();

        @Nullable Resource<Model> blockRedMushroomBlockC();

        @Nullable Resource<Model> blockRedMushroomBlockCapAll();

        @Nullable Resource<Model> blockRedMushroomBlockE();

        @Nullable Resource<Model> blockRedMushroomBlockInsideAll();

        @Nullable Resource<Model> blockRedMushroomBlockN();

        @Nullable Resource<Model> blockRedMushroomBlockNe();

        @Nullable Resource<Model> blockRedMushroomBlockNw();

        @Nullable Resource<Model> blockRedMushroomBlockS();

        @Nullable Resource<Model> blockRedMushroomBlockSe();

        @Nullable Resource<Model> blockRedMushroomBlockStem();

        @Nullable Resource<Model> blockRedMushroomBlockStemAll();

        @Nullable Resource<Model> blockRedMushroomBlockSw();

        @Nullable Resource<Model> blockRedMushroomBlockW();

        @Nullable Resource<Model> blockRedSand();

        @Nullable Resource<Model> blockRedSandstoneAll();

        @Nullable Resource<Model> blockRedSandstoneChiseled();

        @Nullable Resource<Model> blockRedSandstoneInnerStairs();

        @Nullable Resource<Model> blockRedSandstoneNormal();

        @Nullable Resource<Model> blockRedSandstoneOuterStairs();

        @Nullable Resource<Model> blockRedSandstoneSmooth();

        @Nullable Resource<Model> blockRedSandstoneStairs();

        @Nullable Resource<Model> blockRedStainedGlassPaneNoside();

        @Nullable Resource<Model> blockRedStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockRedStainedGlassPanePost();

        @Nullable Resource<Model> blockRedStainedGlassPaneSide();

        @Nullable Resource<Model> blockRedStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockRedTulip();

        @Nullable Resource<Model> blockRedWool();

        @Nullable Resource<Model> blockRedstoneBlock();

        @Nullable Resource<Model> blockRedstoneDot();

        @Nullable Resource<Model> blockRedstoneOre();

        @Nullable Resource<Model> blockRedstoneSide();

        @Nullable Resource<Model> blockRedstoneSide0();

        @Nullable Resource<Model> blockRedstoneSide1();

        @Nullable Resource<Model> blockRedstoneSideAlt();

        @Nullable Resource<Model> blockRedstoneSideAlt0();

        @Nullable Resource<Model> blockRedstoneSideAlt1();

        @Nullable Resource<Model> blockRedstoneUp();

        @Nullable Resource<Model> blockReeds();

        @Nullable Resource<Model> blockRepeater1tick();

        @Nullable Resource<Model> blockRepeater2tick();

        @Nullable Resource<Model> blockRepeater3tick();

        @Nullable Resource<Model> blockRepeater4tick();

        @Nullable Resource<Model> blockRepeaterLocked1tick();

        @Nullable Resource<Model> blockRepeaterLocked2tick();

        @Nullable Resource<Model> blockRepeaterLocked3tick();

        @Nullable Resource<Model> blockRepeaterLocked4tick();

        @Nullable Resource<Model> blockRepeaterOn1tick();

        @Nullable Resource<Model> blockRepeaterOn2tick();

        @Nullable Resource<Model> blockRepeaterOn3tick();

        @Nullable Resource<Model> blockRepeaterOn4tick();

        @Nullable Resource<Model> blockRepeaterOnLocked1tick();

        @Nullable Resource<Model> blockRepeaterOnLocked2tick();

        @Nullable Resource<Model> blockRepeaterOnLocked3tick();

        @Nullable Resource<Model> blockRepeaterOnLocked4tick();

        @Nullable Resource<Model> blockRepeatingCommandBlock();

        @Nullable Resource<Model> blockRepeatingCommandBlockConditional();

        @Nullable Resource<Model> blockSand();

        @Nullable Resource<Model> blockSandstoneAll();

        @Nullable Resource<Model> blockSandstoneChiseled();

        @Nullable Resource<Model> blockSandstoneInnerStairs();

        @Nullable Resource<Model> blockSandstoneNormal();

        @Nullable Resource<Model> blockSandstoneOuterStairs();

        @Nullable Resource<Model> blockSandstoneSmooth();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSeaLantern();

        @Nullable Resource<Model> blockSilverStainedGlassPaneNoside();

        @Nullable Resource<Model> blockSilverStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockSilverStainedGlassPanePost();

        @Nullable Resource<Model> blockSilverStainedGlassPaneSide();

        @Nullable Resource<Model> blockSilverStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockSilverWool();

        @Nullable Resource<Model> blockSlime();

        @Nullable Resource<Model> blockSnow();

        @Nullable Resource<Model> blockSnowHeight10();

        @Nullable Resource<Model> blockSnowHeight12();

        @Nullable Resource<Model> blockSnowHeight14();

        @Nullable Resource<Model> blockSnowHeight2();

        @Nullable Resource<Model> blockSnowHeight4();

        @Nullable Resource<Model> blockSnowHeight6();

        @Nullable Resource<Model> blockSnowHeight8();

        @Nullable Resource<Model> blockSoulSand();

        @Nullable Resource<Model> blockSponge();

        @Nullable Resource<Model> blockSpongeWet();

        @Nullable Resource<Model> blockSpruceBark();

        @Nullable Resource<Model> blockSpruceDoorBottom();

        @Nullable Resource<Model> blockSpruceDoorBottomRh();

        @Nullable Resource<Model> blockSpruceDoorTop();

        @Nullable Resource<Model> blockSpruceDoorTopRh();

        @Nullable Resource<Model> blockSpruceFenceGateClosed();

        @Nullable Resource<Model> blockSpruceFenceGateOpen();

        @Nullable Resource<Model> blockSpruceFenceInventory();

        @Nullable Resource<Model> blockSpruceFencePost();

        @Nullable Resource<Model> blockSpruceFenceSide();

        @Nullable Resource<Model> blockSpruceInnerStairs();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceOuterStairs();

        @Nullable Resource<Model> blockSprucePlanks();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockSpruceWallGateClosed();

        @Nullable Resource<Model> blockSpruceWallGateOpen();

        @Nullable Resource<Model> blockStairs();

        @Nullable Resource<Model> blockStemFruit();

        @Nullable Resource<Model> blockStemGrowth0();

        @Nullable Resource<Model> blockStemGrowth1();

        @Nullable Resource<Model> blockStemGrowth2();

        @Nullable Resource<Model> blockStemGrowth3();

        @Nullable Resource<Model> blockStemGrowth4();

        @Nullable Resource<Model> blockStemGrowth5();

        @Nullable Resource<Model> blockStemGrowth6();

        @Nullable Resource<Model> blockStemGrowth7();

        @Nullable Resource<Model> blockStickyPiston();

        @Nullable Resource<Model> blockStone();

        @Nullable Resource<Model> blockStoneBrickInnerStairs();

        @Nullable Resource<Model> blockStoneBrickOuterStairs();

        @Nullable Resource<Model> blockStoneBrickStairs();

        @Nullable Resource<Model> blockStoneButton();

        @Nullable Resource<Model> blockStoneButtonInventory();

        @Nullable Resource<Model> blockStoneButtonPressed();

        @Nullable Resource<Model> blockStoneInnerStairs();

        @Nullable Resource<Model> blockStoneMirrored();

        @Nullable Resource<Model> blockStoneOuterStairs();

        @Nullable Resource<Model> blockStonePressurePlateDown();

        @Nullable Resource<Model> blockStonePressurePlateUp();

        @Nullable Resource<Model> blockStoneStairs();

        @Nullable Resource<Model> blockStonebrickChiseled();

        @Nullable Resource<Model> blockStonebrickCracked();

        @Nullable Resource<Model> blockStonebrickMossy();

        @Nullable Resource<Model> blockStonebrickNormal();

        @Nullable Resource<Model> blockStructureBlock();

        @Nullable Resource<Model> blockStructureBlockCorner();

        @Nullable Resource<Model> blockStructureBlockData();

        @Nullable Resource<Model> blockStructureBlockLoad();

        @Nullable Resource<Model> blockStructureBlockSave();

        @Nullable Resource<Model> blockTallGrass();

        @Nullable Resource<Model> blockThinBlock();

        @Nullable Resource<Model> blockTintedCross();

        @Nullable Resource<Model> blockTnt();

        @Nullable Resource<Model> blockTorch();

        @Nullable Resource<Model> blockTorchWall();

        @Nullable Resource<Model> blockTrapdoorBottom();

        @Nullable Resource<Model> blockTrapdoorOpen();

        @Nullable Resource<Model> blockTrapdoorTop();

        @Nullable Resource<Model> blockTripwireAttachedN();

        @Nullable Resource<Model> blockTripwireAttachedNe();

        @Nullable Resource<Model> blockTripwireAttachedNs();

        @Nullable Resource<Model> blockTripwireAttachedNse();

        @Nullable Resource<Model> blockTripwireAttachedNsew();

        @Nullable Resource<Model> blockTripwireHook();

        @Nullable Resource<Model> blockTripwireHookAttached();

        @Nullable Resource<Model> blockTripwireHookAttachedPowered();

        @Nullable Resource<Model> blockTripwireHookPowered();

        @Nullable Resource<Model> blockTripwireN();

        @Nullable Resource<Model> blockTripwireNe();

        @Nullable Resource<Model> blockTripwireNs();

        @Nullable Resource<Model> blockTripwireNse();

        @Nullable Resource<Model> blockTripwireNsew();

        @Nullable Resource<Model> blockUnlitRedstoneLamp();

        @Nullable Resource<Model> blockUnlitRedstoneTorch();

        @Nullable Resource<Model> blockUnlitRedstoneTorchWall();

        @Nullable Resource<Model> blockUpperSlab();

        @Nullable Resource<Model> blockUpperSlabAcacia();

        @Nullable Resource<Model> blockUpperSlabBirch();

        @Nullable Resource<Model> blockUpperSlabBrick();

        @Nullable Resource<Model> blockUpperSlabCobblestone();

        @Nullable Resource<Model> blockUpperSlabDarkOak();

        @Nullable Resource<Model> blockUpperSlabJungle();

        @Nullable Resource<Model> blockUpperSlabNetherBrick();

        @Nullable Resource<Model> blockUpperSlabOak();

        @Nullable Resource<Model> blockUpperSlabPurpur();

        @Nullable Resource<Model> blockUpperSlabQuartz();

        @Nullable Resource<Model> blockUpperSlabRedSandstone();

        @Nullable Resource<Model> blockUpperSlabSandstone();

        @Nullable Resource<Model> blockUpperSlabSpruce();

        @Nullable Resource<Model> blockUpperSlabStone();

        @Nullable Resource<Model> blockUpperSlabStoneBrick();

        @Nullable Resource<Model> blockVine1();

        @Nullable Resource<Model> blockVine1u();

        @Nullable Resource<Model> blockVine2();

        @Nullable Resource<Model> blockVine2Opposite();

        @Nullable Resource<Model> blockVine2u();

        @Nullable Resource<Model> blockVine2uOpposite();

        @Nullable Resource<Model> blockVine3();

        @Nullable Resource<Model> blockVine3u();

        @Nullable Resource<Model> blockVine4();

        @Nullable Resource<Model> blockVine4u();

        @Nullable Resource<Model> blockVineU();

        @Nullable Resource<Model> blockWallGateClosed();

        @Nullable Resource<Model> blockWallGateOpen();

        @Nullable Resource<Model> blockWallInventory();

        @Nullable Resource<Model> blockWallPost();

        @Nullable Resource<Model> blockWallSide();

        @Nullable Resource<Model> blockWaterlily();

        @Nullable Resource<Model> blockWeb();

        @Nullable Resource<Model> blockWheatStage0();

        @Nullable Resource<Model> blockWheatStage1();

        @Nullable Resource<Model> blockWheatStage2();

        @Nullable Resource<Model> blockWheatStage3();

        @Nullable Resource<Model> blockWheatStage4();

        @Nullable Resource<Model> blockWheatStage5();

        @Nullable Resource<Model> blockWheatStage6();

        @Nullable Resource<Model> blockWheatStage7();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNoside();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockWhiteStainedGlassPanePost();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSide();

        @Nullable Resource<Model> blockWhiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockWhiteTulip();

        @Nullable Resource<Model> blockWhiteWool();

        @Nullable Resource<Model> blockWoodenButton();

        @Nullable Resource<Model> blockWoodenButtonInventory();

        @Nullable Resource<Model> blockWoodenButtonPressed();

        @Nullable Resource<Model> blockWoodenDoorBottom();

        @Nullable Resource<Model> blockWoodenDoorBottomRh();

        @Nullable Resource<Model> blockWoodenDoorTop();

        @Nullable Resource<Model> blockWoodenDoorTopRh();

        @Nullable Resource<Model> blockWoodenPressurePlateDown();

        @Nullable Resource<Model> blockWoodenPressurePlateUp();

        @Nullable Resource<Model> blockWoodenTrapdoorBottom();

        @Nullable Resource<Model> blockWoodenTrapdoorOpen();

        @Nullable Resource<Model> blockWoodenTrapdoorTop();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNoside();

        @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blockYellowStainedGlassPanePost();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSide();

        @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blockYellowWool();

        @Nullable Resource<Model> itemAcaciaBoat();

        @Nullable Resource<Model> itemAcaciaDoor();

        @Nullable Resource<Model> itemAcaciaFence();

        @Nullable Resource<Model> itemAcaciaFenceGate();

        @Nullable Resource<Model> itemAcaciaLeaves();

        @Nullable Resource<Model> itemAcaciaLog();

        @Nullable Resource<Model> itemAcaciaPlanks();

        @Nullable Resource<Model> itemAcaciaSapling();

        @Nullable Resource<Model> itemAcaciaSlab();

        @Nullable Resource<Model> itemAcaciaStairs();

        @Nullable Resource<Model> itemActivatorRail();

        @Nullable Resource<Model> itemAllium();

        @Nullable Resource<Model> itemAndesite();

        @Nullable Resource<Model> itemAndesiteSmooth();

        @Nullable Resource<Model> itemAnvilIntact();

        @Nullable Resource<Model> itemAnvilSlightlyDamaged();

        @Nullable Resource<Model> itemAnvilVeryDamaged();

        @Nullable Resource<Model> itemApple();

        @Nullable Resource<Model> itemArmorStand();

        @Nullable Resource<Model> itemArrow();

        @Nullable Resource<Model> itemBakedPotato();

        @Nullable Resource<Model> itemBanner();

        @Nullable Resource<Model> itemBarrier();

        @Nullable Resource<Model> itemBeacon();

        @Nullable Resource<Model> itemBed();

        @Nullable Resource<Model> itemBedrock();

        @Nullable Resource<Model> itemBeef();

        @Nullable Resource<Model> itemBeetroot();

        @Nullable Resource<Model> itemBeetrootSeeds();

        @Nullable Resource<Model> itemBeetrootSoup();

        @Nullable Resource<Model> itemBirchBoat();

        @Nullable Resource<Model> itemBirchDoor();

        @Nullable Resource<Model> itemBirchFence();

        @Nullable Resource<Model> itemBirchFenceGate();

        @Nullable Resource<Model> itemBirchLeaves();

        @Nullable Resource<Model> itemBirchLog();

        @Nullable Resource<Model> itemBirchPlanks();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemBlackCarpet();

        @Nullable Resource<Model> itemBlackStainedGlass();

        @Nullable Resource<Model> itemBlackStainedGlassPane();

        @Nullable Resource<Model> itemBlackStainedHardenedClay();

        @Nullable Resource<Model> itemBlackWool();

        @Nullable Resource<Model> itemBlazePowder();

        @Nullable Resource<Model> itemBlazeRod();

        @Nullable Resource<Model> itemBlueCarpet();

        @Nullable Resource<Model> itemBlueOrchid();

        @Nullable Resource<Model> itemBlueStainedGlass();

        @Nullable Resource<Model> itemBlueStainedGlassPane();

        @Nullable Resource<Model> itemBlueStainedHardenedClay();

        @Nullable Resource<Model> itemBlueWool();

        @Nullable Resource<Model> itemBone();

        @Nullable Resource<Model> itemBook();

        @Nullable Resource<Model> itemBookshelf();

        @Nullable Resource<Model> itemBottleDrinkable();

        @Nullable Resource<Model> itemBottleLingering();

        @Nullable Resource<Model> itemBottleSplash();

        @Nullable Resource<Model> itemBow();

        @Nullable Resource<Model> itemBowPulling0();

        @Nullable Resource<Model> itemBowPulling1();

        @Nullable Resource<Model> itemBowPulling2();

        @Nullable Resource<Model> itemBowl();

        @Nullable Resource<Model> itemBread();

        @Nullable Resource<Model> itemBrewingStand();

        @Nullable Resource<Model> itemBrick();

        @Nullable Resource<Model> itemBrickBlock();

        @Nullable Resource<Model> itemBrickSlab();

        @Nullable Resource<Model> itemBrickStairs();

        @Nullable Resource<Model> itemBrokenElytra();

        @Nullable Resource<Model> itemBrownCarpet();

        @Nullable Resource<Model> itemBrownMushroom();

        @Nullable Resource<Model> itemBrownMushroomBlock();

        @Nullable Resource<Model> itemBrownStainedGlass();

        @Nullable Resource<Model> itemBrownStainedGlassPane();

        @Nullable Resource<Model> itemBrownStainedHardenedClay();

        @Nullable Resource<Model> itemBrownWool();

        @Nullable Resource<Model> itemBucket();

        @Nullable Resource<Model> itemCactus();

        @Nullable Resource<Model> itemCake();

        @Nullable Resource<Model> itemCarrot();

        @Nullable Resource<Model> itemCarrotOnAStick();

        @Nullable Resource<Model> itemCauldron();

        @Nullable Resource<Model> itemChainCommandBlock();

        @Nullable Resource<Model> itemChainmailBoots();

        @Nullable Resource<Model> itemChainmailChestplate();

        @Nullable Resource<Model> itemChainmailHelmet();

        @Nullable Resource<Model> itemChainmailLeggings();

        @Nullable Resource<Model> itemCharcoal();

        @Nullable Resource<Model> itemChest();

        @Nullable Resource<Model> itemChestMinecart();

        @Nullable Resource<Model> itemChicken();

        @Nullable Resource<Model> itemChiseledBrickMonsterEgg();

        @Nullable Resource<Model> itemChiseledQuartzBlock();

        @Nullable Resource<Model> itemChiseledRedSandstone();

        @Nullable Resource<Model> itemChiseledSandstone();

        @Nullable Resource<Model> itemChiseledStonebrick();

        @Nullable Resource<Model> itemChorusFlower();

        @Nullable Resource<Model> itemChorusFruit();

        @Nullable Resource<Model> itemChorusFruitPopped();

        @Nullable Resource<Model> itemChorusPlant();

        @Nullable Resource<Model> itemClay();

        @Nullable Resource<Model> itemClayBall();

        @Nullable Resource<Model> itemClock();

        @Nullable Resource<Model> itemClock01();

        @Nullable Resource<Model> itemClock02();

        @Nullable Resource<Model> itemClock03();

        @Nullable Resource<Model> itemClock04();

        @Nullable Resource<Model> itemClock05();

        @Nullable Resource<Model> itemClock06();

        @Nullable Resource<Model> itemClock07();

        @Nullable Resource<Model> itemClock08();

        @Nullable Resource<Model> itemClock09();

        @Nullable Resource<Model> itemClock10();

        @Nullable Resource<Model> itemClock11();

        @Nullable Resource<Model> itemClock12();

        @Nullable Resource<Model> itemClock13();

        @Nullable Resource<Model> itemClock14();

        @Nullable Resource<Model> itemClock15();

        @Nullable Resource<Model> itemClock16();

        @Nullable Resource<Model> itemClock17();

        @Nullable Resource<Model> itemClock18();

        @Nullable Resource<Model> itemClock19();

        @Nullable Resource<Model> itemClock20();

        @Nullable Resource<Model> itemClock21();

        @Nullable Resource<Model> itemClock22();

        @Nullable Resource<Model> itemClock23();

        @Nullable Resource<Model> itemClock24();

        @Nullable Resource<Model> itemClock25();

        @Nullable Resource<Model> itemClock26();

        @Nullable Resource<Model> itemClock27();

        @Nullable Resource<Model> itemClock28();

        @Nullable Resource<Model> itemClock29();

        @Nullable Resource<Model> itemClock30();

        @Nullable Resource<Model> itemClock31();

        @Nullable Resource<Model> itemClock32();

        @Nullable Resource<Model> itemClock33();

        @Nullable Resource<Model> itemClock34();

        @Nullable Resource<Model> itemClock35();

        @Nullable Resource<Model> itemClock36();

        @Nullable Resource<Model> itemClock37();

        @Nullable Resource<Model> itemClock38();

        @Nullable Resource<Model> itemClock39();

        @Nullable Resource<Model> itemClock40();

        @Nullable Resource<Model> itemClock41();

        @Nullable Resource<Model> itemClock42();

        @Nullable Resource<Model> itemClock43();

        @Nullable Resource<Model> itemClock44();

        @Nullable Resource<Model> itemClock45();

        @Nullable Resource<Model> itemClock46();

        @Nullable Resource<Model> itemClock47();

        @Nullable Resource<Model> itemClock48();

        @Nullable Resource<Model> itemClock49();

        @Nullable Resource<Model> itemClock50();

        @Nullable Resource<Model> itemClock51();

        @Nullable Resource<Model> itemClock52();

        @Nullable Resource<Model> itemClock53();

        @Nullable Resource<Model> itemClock54();

        @Nullable Resource<Model> itemClock55();

        @Nullable Resource<Model> itemClock56();

        @Nullable Resource<Model> itemClock57();

        @Nullable Resource<Model> itemClock58();

        @Nullable Resource<Model> itemClock59();

        @Nullable Resource<Model> itemClock60();

        @Nullable Resource<Model> itemClock61();

        @Nullable Resource<Model> itemClock62();

        @Nullable Resource<Model> itemClock63();

        @Nullable Resource<Model> itemClownfish();

        @Nullable Resource<Model> itemCoal();

        @Nullable Resource<Model> itemCoalBlock();

        @Nullable Resource<Model> itemCoalOre();

        @Nullable Resource<Model> itemCoarseDirt();

        @Nullable Resource<Model> itemCobblestone();

        @Nullable Resource<Model> itemCobblestoneMonsterEgg();

        @Nullable Resource<Model> itemCobblestoneSlab();

        @Nullable Resource<Model> itemCobblestoneWall();

        @Nullable Resource<Model> itemCod();

        @Nullable Resource<Model> itemCommandBlock();

        @Nullable Resource<Model> itemCommandBlockMinecart();

        @Nullable Resource<Model> itemComparator();

        @Nullable Resource<Model> itemCompass();

        @Nullable Resource<Model> itemCompass00();

        @Nullable Resource<Model> itemCompass01();

        @Nullable Resource<Model> itemCompass02();

        @Nullable Resource<Model> itemCompass03();

        @Nullable Resource<Model> itemCompass04();

        @Nullable Resource<Model> itemCompass05();

        @Nullable Resource<Model> itemCompass06();

        @Nullable Resource<Model> itemCompass07();

        @Nullable Resource<Model> itemCompass08();

        @Nullable Resource<Model> itemCompass09();

        @Nullable Resource<Model> itemCompass10();

        @Nullable Resource<Model> itemCompass11();

        @Nullable Resource<Model> itemCompass12();

        @Nullable Resource<Model> itemCompass13();

        @Nullable Resource<Model> itemCompass14();

        @Nullable Resource<Model> itemCompass15();

        @Nullable Resource<Model> itemCompass17();

        @Nullable Resource<Model> itemCompass18();

        @Nullable Resource<Model> itemCompass19();

        @Nullable Resource<Model> itemCompass20();

        @Nullable Resource<Model> itemCompass21();

        @Nullable Resource<Model> itemCompass22();

        @Nullable Resource<Model> itemCompass23();

        @Nullable Resource<Model> itemCompass24();

        @Nullable Resource<Model> itemCompass25();

        @Nullable Resource<Model> itemCompass26();

        @Nullable Resource<Model> itemCompass27();

        @Nullable Resource<Model> itemCompass28();

        @Nullable Resource<Model> itemCompass29();

        @Nullable Resource<Model> itemCompass30();

        @Nullable Resource<Model> itemCompass31();

        @Nullable Resource<Model> itemCookedBeef();

        @Nullable Resource<Model> itemCookedChicken();

        @Nullable Resource<Model> itemCookedCod();

        @Nullable Resource<Model> itemCookedMutton();

        @Nullable Resource<Model> itemCookedPorkchop();

        @Nullable Resource<Model> itemCookedRabbit();

        @Nullable Resource<Model> itemCookedSalmon();

        @Nullable Resource<Model> itemCookie();

        @Nullable Resource<Model> itemCrackedBrickMonsterEgg();

        @Nullable Resource<Model> itemCrackedStonebrick();

        @Nullable Resource<Model> itemCraftingTable();

        @Nullable Resource<Model> itemCyanCarpet();

        @Nullable Resource<Model> itemCyanStainedGlass();

        @Nullable Resource<Model> itemCyanStainedGlassPane();

        @Nullable Resource<Model> itemCyanStainedHardenedClay();

        @Nullable Resource<Model> itemCyanWool();

        @Nullable Resource<Model> itemDandelion();

        @Nullable Resource<Model> itemDarkOakBoat();

        @Nullable Resource<Model> itemDarkOakDoor();

        @Nullable Resource<Model> itemDarkOakFence();

        @Nullable Resource<Model> itemDarkOakFenceGate();

        @Nullable Resource<Model> itemDarkOakLeaves();

        @Nullable Resource<Model> itemDarkOakLog();

        @Nullable Resource<Model> itemDarkOakPlanks();

        @Nullable Resource<Model> itemDarkOakSapling();

        @Nullable Resource<Model> itemDarkOakSlab();

        @Nullable Resource<Model> itemDarkOakStairs();

        @Nullable Resource<Model> itemDarkPrismarine();

        @Nullable Resource<Model> itemDaylightDetector();

        @Nullable Resource<Model> itemDeadBush();

        @Nullable Resource<Model> itemDetectorRail();

        @Nullable Resource<Model> itemDiamond();

        @Nullable Resource<Model> itemDiamondAxe();

        @Nullable Resource<Model> itemDiamondBlock();

        @Nullable Resource<Model> itemDiamondBoots();

        @Nullable Resource<Model> itemDiamondChestplate();

        @Nullable Resource<Model> itemDiamondHelmet();

        @Nullable Resource<Model> itemDiamondHoe();

        @Nullable Resource<Model> itemDiamondHorseArmor();

        @Nullable Resource<Model> itemDiamondLeggings();

        @Nullable Resource<Model> itemDiamondOre();

        @Nullable Resource<Model> itemDiamondPickaxe();

        @Nullable Resource<Model> itemDiamondShovel();

        @Nullable Resource<Model> itemDiamondSword();

        @Nullable Resource<Model> itemDiorite();

        @Nullable Resource<Model> itemDioriteSmooth();

        @Nullable Resource<Model> itemDirt();

        @Nullable Resource<Model> itemDispenser();

        @Nullable Resource<Model> itemDoubleFern();

        @Nullable Resource<Model> itemDoubleGrass();

        @Nullable Resource<Model> itemDoubleRose();

        @Nullable Resource<Model> itemDragonBreath();

        @Nullable Resource<Model> itemDragonEgg();

        @Nullable Resource<Model> itemDropper();

        @Nullable Resource<Model> itemDyeBlack();

        @Nullable Resource<Model> itemDyeBlue();

        @Nullable Resource<Model> itemDyeBrown();

        @Nullable Resource<Model> itemDyeCyan();

        @Nullable Resource<Model> itemDyeGray();

        @Nullable Resource<Model> itemDyeGreen();

        @Nullable Resource<Model> itemDyeLightBlue();

        @Nullable Resource<Model> itemDyeLime();

        @Nullable Resource<Model> itemDyeMagenta();

        @Nullable Resource<Model> itemDyeOrange();

        @Nullable Resource<Model> itemDyePink();

        @Nullable Resource<Model> itemDyePurple();

        @Nullable Resource<Model> itemDyeRed();

        @Nullable Resource<Model> itemDyeSilver();

        @Nullable Resource<Model> itemDyeWhite();

        @Nullable Resource<Model> itemDyeYellow();

        @Nullable Resource<Model> itemEgg();

        @Nullable Resource<Model> itemElytra();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEmeraldBlock();

        @Nullable Resource<Model> itemEmeraldOre();

        @Nullable Resource<Model> itemEnchantedBook();

        @Nullable Resource<Model> itemEnchantingTable();

        @Nullable Resource<Model> itemEndBricks();

        @Nullable Resource<Model> itemEndCrystal();

        @Nullable Resource<Model> itemEndPortalFrame();

        @Nullable Resource<Model> itemEndRod();

        @Nullable Resource<Model> itemEndStone();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemEnderEye();

        @Nullable Resource<Model> itemEnderPearl();

        @Nullable Resource<Model> itemExperienceBottle();

        @Nullable Resource<Model> itemFarmland();

        @Nullable Resource<Model> itemFeather();

        @Nullable Resource<Model> itemFermentedSpiderEye();

        @Nullable Resource<Model> itemFern();

        @Nullable Resource<Model> itemFilledMap();

        @Nullable Resource<Model> itemFireCharge();

        @Nullable Resource<Model> itemFireworkCharge();

        @Nullable Resource<Model> itemFireworks();

        @Nullable Resource<Model> itemFishingRod();

        @Nullable Resource<Model> itemFishingRodCast();

        @Nullable Resource<Model> itemFlint();

        @Nullable Resource<Model> itemFlintAndSteel();

        @Nullable Resource<Model> itemFlowerPot();

        @Nullable Resource<Model> itemFurnace();

        @Nullable Resource<Model> itemFurnaceMinecart();

        @Nullable Resource<Model> itemGenerated();

        @Nullable Resource<Model> itemGhastTear();

        @Nullable Resource<Model> itemGlass();

        @Nullable Resource<Model> itemGlassBottle();

        @Nullable Resource<Model> itemGlassPane();

        @Nullable Resource<Model> itemGlowstone();

        @Nullable Resource<Model> itemGlowstoneDust();

        @Nullable Resource<Model> itemGoldBlock();

        @Nullable Resource<Model> itemGoldIngot();

        @Nullable Resource<Model> itemGoldNugget();

        @Nullable Resource<Model> itemGoldOre();

        @Nullable Resource<Model> itemGoldenApple();

        @Nullable Resource<Model> itemGoldenAxe();

        @Nullable Resource<Model> itemGoldenBoots();

        @Nullable Resource<Model> itemGoldenCarrot();

        @Nullable Resource<Model> itemGoldenChestplate();

        @Nullable Resource<Model> itemGoldenHelmet();

        @Nullable Resource<Model> itemGoldenHoe();

        @Nullable Resource<Model> itemGoldenHorseArmor();

        @Nullable Resource<Model> itemGoldenLeggings();

        @Nullable Resource<Model> itemGoldenPickaxe();

        @Nullable Resource<Model> itemGoldenRail();

        @Nullable Resource<Model> itemGoldenShovel();

        @Nullable Resource<Model> itemGoldenSword();

        @Nullable Resource<Model> itemGranite();

        @Nullable Resource<Model> itemGraniteSmooth();

        @Nullable Resource<Model> itemGrass();

        @Nullable Resource<Model> itemGrassPath();

        @Nullable Resource<Model> itemGravel();

        @Nullable Resource<Model> itemGrayCarpet();

        @Nullable Resource<Model> itemGrayStainedGlass();

        @Nullable Resource<Model> itemGrayStainedGlassPane();

        @Nullable Resource<Model> itemGrayStainedHardenedClay();

        @Nullable Resource<Model> itemGrayWool();

        @Nullable Resource<Model> itemGreenCarpet();

        @Nullable Resource<Model> itemGreenStainedGlass();

        @Nullable Resource<Model> itemGreenStainedGlassPane();

        @Nullable Resource<Model> itemGreenStainedHardenedClay();

        @Nullable Resource<Model> itemGreenWool();

        @Nullable Resource<Model> itemGunpowder();

        @Nullable Resource<Model> itemHandheld();

        @Nullable Resource<Model> itemHandheldRod();

        @Nullable Resource<Model> itemHardenedClay();

        @Nullable Resource<Model> itemHayBlock();

        @Nullable Resource<Model> itemHeavyWeightedPressurePlate();

        @Nullable Resource<Model> itemHopper();

        @Nullable Resource<Model> itemHopperMinecart();

        @Nullable Resource<Model> itemHoustonia();

        @Nullable Resource<Model> itemIce();

        @Nullable Resource<Model> itemIronAxe();

        @Nullable Resource<Model> itemIronBars();

        @Nullable Resource<Model> itemIronBlock();

        @Nullable Resource<Model> itemIronBoots();

        @Nullable Resource<Model> itemIronChestplate();

        @Nullable Resource<Model> itemIronDoor();

        @Nullable Resource<Model> itemIronHelmet();

        @Nullable Resource<Model> itemIronHoe();

        @Nullable Resource<Model> itemIronHorseArmor();

        @Nullable Resource<Model> itemIronIngot();

        @Nullable Resource<Model> itemIronLeggings();

        @Nullable Resource<Model> itemIronOre();

        @Nullable Resource<Model> itemIronPickaxe();

        @Nullable Resource<Model> itemIronShovel();

        @Nullable Resource<Model> itemIronSword();

        @Nullable Resource<Model> itemIronTrapdoor();

        @Nullable Resource<Model> itemItemFrame();

        @Nullable Resource<Model> itemJukebox();

        @Nullable Resource<Model> itemJungleBoat();

        @Nullable Resource<Model> itemJungleDoor();

        @Nullable Resource<Model> itemJungleFence();

        @Nullable Resource<Model> itemJungleFenceGate();

        @Nullable Resource<Model> itemJungleLeaves();

        @Nullable Resource<Model> itemJungleLog();

        @Nullable Resource<Model> itemJunglePlanks();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemLadder();

        @Nullable Resource<Model> itemLapisBlock();

        @Nullable Resource<Model> itemLapisOre();

        @Nullable Resource<Model> itemLavaBucket();

        @Nullable Resource<Model> itemLead();

        @Nullable Resource<Model> itemLeather();

        @Nullable Resource<Model> itemLeatherBoots();

        @Nullable Resource<Model> itemLeatherChestplate();

        @Nullable Resource<Model> itemLeatherHelmet();

        @Nullable Resource<Model> itemLeatherLeggings();

        @Nullable Resource<Model> itemLever();

        @Nullable Resource<Model> itemLightBlueCarpet();

        @Nullable Resource<Model> itemLightBlueStainedGlass();

        @Nullable Resource<Model> itemLightBlueStainedGlassPane();

        @Nullable Resource<Model> itemLightBlueStainedHardenedClay();

        @Nullable Resource<Model> itemLightBlueWool();

        @Nullable Resource<Model> itemLightWeightedPressurePlate();

        @Nullable Resource<Model> itemLimeCarpet();

        @Nullable Resource<Model> itemLimeStainedGlass();

        @Nullable Resource<Model> itemLimeStainedGlassPane();

        @Nullable Resource<Model> itemLimeStainedHardenedClay();

        @Nullable Resource<Model> itemLimeWool();

        @Nullable Resource<Model> itemLitFurnace();

        @Nullable Resource<Model> itemLitPumpkin();

        @Nullable Resource<Model> itemMagentaCarpet();

        @Nullable Resource<Model> itemMagentaStainedGlass();

        @Nullable Resource<Model> itemMagentaStainedGlassPane();

        @Nullable Resource<Model> itemMagentaStainedHardenedClay();

        @Nullable Resource<Model> itemMagentaWool();

        @Nullable Resource<Model> itemMagmaCream();

        @Nullable Resource<Model> itemMap();

        @Nullable Resource<Model> itemMelon();

        @Nullable Resource<Model> itemMelonBlock();

        @Nullable Resource<Model> itemMelonSeeds();

        @Nullable Resource<Model> itemMilkBucket();

        @Nullable Resource<Model> itemMinecart();

        @Nullable Resource<Model> itemMobSpawner();

        @Nullable Resource<Model> itemMossyBrickMonsterEgg();

        @Nullable Resource<Model> itemMossyCobblestone();

        @Nullable Resource<Model> itemMossyCobblestoneWall();

        @Nullable Resource<Model> itemMossyStonebrick();

        @Nullable Resource<Model> itemMushroomStew();

        @Nullable Resource<Model> itemMutton();

        @Nullable Resource<Model> itemMycelium();

        @Nullable Resource<Model> itemNameTag();

        @Nullable Resource<Model> itemNetherBrick();

        @Nullable Resource<Model> itemNetherBrickFence();

        @Nullable Resource<Model> itemNetherBrickSlab();

        @Nullable Resource<Model> itemNetherBrickStairs();

        @Nullable Resource<Model> itemNetherStar();

        @Nullable Resource<Model> itemNetherWart();

        @Nullable Resource<Model> itemNetherbrick();

        @Nullable Resource<Model> itemNetherrack();

        @Nullable Resource<Model> itemNoteblock();

        @Nullable Resource<Model> itemOakBoat();

        @Nullable Resource<Model> itemOakDoor();

        @Nullable Resource<Model> itemOakFence();

        @Nullable Resource<Model> itemOakFenceGate();

        @Nullable Resource<Model> itemOakLeaves();

        @Nullable Resource<Model> itemOakLog();

        @Nullable Resource<Model> itemOakPlanks();

        @Nullable Resource<Model> itemOakSapling();

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemOakStairs();

        @Nullable Resource<Model> itemObsidian();

        @Nullable Resource<Model> itemOldWoodSlab();

        @Nullable Resource<Model> itemOrangeCarpet();

        @Nullable Resource<Model> itemOrangeStainedGlass();

        @Nullable Resource<Model> itemOrangeStainedGlassPane();

        @Nullable Resource<Model> itemOrangeStainedHardenedClay();

        @Nullable Resource<Model> itemOrangeTulip();

        @Nullable Resource<Model> itemOrangeWool();

        @Nullable Resource<Model> itemOxeyeDaisy();

        @Nullable Resource<Model> itemPackedIce();

        @Nullable Resource<Model> itemPaeonia();

        @Nullable Resource<Model> itemPainting();

        @Nullable Resource<Model> itemPaper();

        @Nullable Resource<Model> itemPinkCarpet();

        @Nullable Resource<Model> itemPinkStainedGlass();

        @Nullable Resource<Model> itemPinkStainedGlassPane();

        @Nullable Resource<Model> itemPinkStainedHardenedClay();

        @Nullable Resource<Model> itemPinkTulip();

        @Nullable Resource<Model> itemPinkWool();

        @Nullable Resource<Model> itemPiston();

        @Nullable Resource<Model> itemPodzol();

        @Nullable Resource<Model> itemPoisonousPotato();

        @Nullable Resource<Model> itemPoppy();

        @Nullable Resource<Model> itemPorkchop();

        @Nullable Resource<Model> itemPotato();

        @Nullable Resource<Model> itemPrismarine();

        @Nullable Resource<Model> itemPrismarineBricks();

        @Nullable Resource<Model> itemPrismarineCrystals();

        @Nullable Resource<Model> itemPrismarineShard();

        @Nullable Resource<Model> itemPufferfish();

        @Nullable Resource<Model> itemPumpkin();

        @Nullable Resource<Model> itemPumpkinPie();

        @Nullable Resource<Model> itemPumpkinSeeds();

        @Nullable Resource<Model> itemPurpleCarpet();

        @Nullable Resource<Model> itemPurpleStainedGlass();

        @Nullable Resource<Model> itemPurpleStainedGlassPane();

        @Nullable Resource<Model> itemPurpleStainedHardenedClay();

        @Nullable Resource<Model> itemPurpleWool();

        @Nullable Resource<Model> itemPurpurBlock();

        @Nullable Resource<Model> itemPurpurPillar();

        @Nullable Resource<Model> itemPurpurSlab();

        @Nullable Resource<Model> itemPurpurStairs();

        @Nullable Resource<Model> itemQuartz();

        @Nullable Resource<Model> itemQuartzBlock();

        @Nullable Resource<Model> itemQuartzColumn();

        @Nullable Resource<Model> itemQuartzOre();

        @Nullable Resource<Model> itemQuartzSlab();

        @Nullable Resource<Model> itemQuartzStairs();

        @Nullable Resource<Model> itemRabbit();

        @Nullable Resource<Model> itemRabbitFoot();

        @Nullable Resource<Model> itemRabbitHide();

        @Nullable Resource<Model> itemRabbitStew();

        @Nullable Resource<Model> itemRail();

        @Nullable Resource<Model> itemRecord11();

        @Nullable Resource<Model> itemRecord13();

        @Nullable Resource<Model> itemRecordBlocks();

        @Nullable Resource<Model> itemRecordCat();

        @Nullable Resource<Model> itemRecordChirp();

        @Nullable Resource<Model> itemRecordFar();

        @Nullable Resource<Model> itemRecordMall();

        @Nullable Resource<Model> itemRecordMellohi();

        @Nullable Resource<Model> itemRecordStal();

        @Nullable Resource<Model> itemRecordStrad();

        @Nullable Resource<Model> itemRecordWait();

        @Nullable Resource<Model> itemRecordWard();

        @Nullable Resource<Model> itemRedCarpet();

        @Nullable Resource<Model> itemRedMushroom();

        @Nullable Resource<Model> itemRedMushroomBlock();

        @Nullable Resource<Model> itemRedSand();

        @Nullable Resource<Model> itemRedSandstone();

        @Nullable Resource<Model> itemRedSandstoneSlab();

        @Nullable Resource<Model> itemRedSandstoneStairs();

        @Nullable Resource<Model> itemRedStainedGlass();

        @Nullable Resource<Model> itemRedStainedGlassPane();

        @Nullable Resource<Model> itemRedStainedHardenedClay();

        @Nullable Resource<Model> itemRedTulip();

        @Nullable Resource<Model> itemRedWool();

        @Nullable Resource<Model> itemRedstone();

        @Nullable Resource<Model> itemRedstoneBlock();

        @Nullable Resource<Model> itemRedstoneLamp();

        @Nullable Resource<Model> itemRedstoneOre();

        @Nullable Resource<Model> itemRedstoneTorch();

        @Nullable Resource<Model> itemReeds();

        @Nullable Resource<Model> itemRepeater();

        @Nullable Resource<Model> itemRepeatingCommandBlock();

        @Nullable Resource<Model> itemRottenFlesh();

        @Nullable Resource<Model> itemSaddle();

        @Nullable Resource<Model> itemSalmon();

        @Nullable Resource<Model> itemSand();

        @Nullable Resource<Model> itemSandstone();

        @Nullable Resource<Model> itemSandstoneSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemSeaLantern();

        @Nullable Resource<Model> itemShears();

        @Nullable Resource<Model> itemShield();

        @Nullable Resource<Model> itemShieldBlocking();

        @Nullable Resource<Model> itemSign();

        @Nullable Resource<Model> itemSilverCarpet();

        @Nullable Resource<Model> itemSilverStainedGlass();

        @Nullable Resource<Model> itemSilverStainedGlassPane();

        @Nullable Resource<Model> itemSilverStainedHardenedClay();

        @Nullable Resource<Model> itemSilverWool();

        @Nullable Resource<Model> itemSkull();

        @Nullable Resource<Model> itemSkullChar();

        @Nullable Resource<Model> itemSkullCreeper();

        @Nullable Resource<Model> itemSkullDragon();

        @Nullable Resource<Model> itemSkullSkeleton();

        @Nullable Resource<Model> itemSkullWither();

        @Nullable Resource<Model> itemSkullZombie();

        @Nullable Resource<Model> itemSlime();

        @Nullable Resource<Model> itemSlimeBall();

        @Nullable Resource<Model> itemSmoothRedSandstone();

        @Nullable Resource<Model> itemSmoothSandstone();

        @Nullable Resource<Model> itemSnow();

        @Nullable Resource<Model> itemSnowLayer();

        @Nullable Resource<Model> itemSnowball();

        @Nullable Resource<Model> itemSoulSand();

        @Nullable Resource<Model> itemSpawnEgg();

        @Nullable Resource<Model> itemSpeckledMelon();

        @Nullable Resource<Model> itemSpectralArrow();

        @Nullable Resource<Model> itemSpiderEye();

        @Nullable Resource<Model> itemSponge();

        @Nullable Resource<Model> itemSpongeWet();

        @Nullable Resource<Model> itemSpruceBoat();

        @Nullable Resource<Model> itemSpruceDoor();

        @Nullable Resource<Model> itemSpruceFence();

        @Nullable Resource<Model> itemSpruceFenceGate();

        @Nullable Resource<Model> itemSpruceLeaves();

        @Nullable Resource<Model> itemSpruceLog();

        @Nullable Resource<Model> itemSprucePlanks();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemStick();

        @Nullable Resource<Model> itemStickyPiston();

        @Nullable Resource<Model> itemStone();

        @Nullable Resource<Model> itemStoneAxe();

        @Nullable Resource<Model> itemStoneBrickMonsterEgg();

        @Nullable Resource<Model> itemStoneBrickSlab();

        @Nullable Resource<Model> itemStoneBrickStairs();

        @Nullable Resource<Model> itemStoneButton();

        @Nullable Resource<Model> itemStoneHoe();

        @Nullable Resource<Model> itemStoneMonsterEgg();

        @Nullable Resource<Model> itemStonePickaxe();

        @Nullable Resource<Model> itemStonePressurePlate();

        @Nullable Resource<Model> itemStoneShovel();

        @Nullable Resource<Model> itemStoneSlab();

        @Nullable Resource<Model> itemStoneStairs();

        @Nullable Resource<Model> itemStoneSword();

        @Nullable Resource<Model> itemStonebrick();

        @Nullable Resource<Model> itemString();

        @Nullable Resource<Model> itemStructureBlock();

        @Nullable Resource<Model> itemSugar();

        @Nullable Resource<Model> itemSunflower();

        @Nullable Resource<Model> itemSyringa();

        @Nullable Resource<Model> itemTallGrass();

        @Nullable Resource<Model> itemTippedArrow();

        @Nullable Resource<Model> itemTnt();

        @Nullable Resource<Model> itemTntMinecart();

        @Nullable Resource<Model> itemTorch();

        @Nullable Resource<Model> itemTrapdoor();

        @Nullable Resource<Model> itemTrappedChest();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemVine();

        @Nullable Resource<Model> itemWaterBucket();

        @Nullable Resource<Model> itemWaterlily();

        @Nullable Resource<Model> itemWeb();

        @Nullable Resource<Model> itemWheat();

        @Nullable Resource<Model> itemWheatSeeds();

        @Nullable Resource<Model> itemWhiteCarpet();

        @Nullable Resource<Model> itemWhiteStainedGlass();

        @Nullable Resource<Model> itemWhiteStainedGlassPane();

        @Nullable Resource<Model> itemWhiteStainedHardenedClay();

        @Nullable Resource<Model> itemWhiteTulip();

        @Nullable Resource<Model> itemWhiteWool();

        @Nullable Resource<Model> itemWoodOldSlab();

        @Nullable Resource<Model> itemWoodenAxe();

        @Nullable Resource<Model> itemWoodenButton();

        @Nullable Resource<Model> itemWoodenHoe();

        @Nullable Resource<Model> itemWoodenPickaxe();

        @Nullable Resource<Model> itemWoodenPressurePlate();

        @Nullable Resource<Model> itemWoodenShovel();

        @Nullable Resource<Model> itemWoodenSword();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

        @Nullable Resource<Model> itemYellowCarpet();

        @Nullable Resource<Model> itemYellowStainedGlass();

        @Nullable Resource<Model> itemYellowStainedGlassPane();

        @Nullable Resource<Model> itemYellowStainedHardenedClay();

        @Nullable Resource<Model> itemYellowWool();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft180Platform.Languages {

        @Nullable Resource<Language> beBy();

        @Nullable Resource<Language> brFr();

        @Nullable Resource<Language> enNz();

        @Nullable Resource<Language> enUd();

        @Nullable Resource<Language> foFo();

        @Nullable Resource<Language> fyNl();

        @Nullable Resource<Language> gdGb();

        @Nullable Resource<Language> jboEn();

        @Nullable Resource<Language> kshDe();

        @Nullable Resource<Language> liLi();

        @Nullable Resource<Language> lolUs();

        @Nullable Resource<Language> mkMk();

        @Nullable Resource<Language> soSo();

        @Nullable Resource<Language> sqAl();

        @Nullable Resource<Language> tzlTzl();

    }

    @ApiStatus.NonExtendable
    interface BlockSounds extends Minecraft142Platform.BlockSounds {

        @Nullable Key<Key.BlockSound> fall();

        @Nullable Key<Key.BlockSound> hit();

    }

    @ApiStatus.NonExtendable
    interface BlockMobilities extends Minecraft100Platform.BlockMobilities {

        @Nullable Key<Key.BlockMobility> ignore();

    }

    @ApiStatus.NonExtendable
    interface FluidSounds extends Minecraft100Platform.FluidSounds {

        @Nullable Key<Key.FluidSound> empty();

        @Nullable Key<Key.FluidSound> fill();

    }

    @ApiStatus.NonExtendable
    interface SoundChannels extends Minecraft172Platform.SoundChannels {

        @Nullable Key<Key.SoundChannel> voice();

    }

    @ApiStatus.NonExtendable
    interface ModelTransforms {

        @Nullable Key<Key.ModelTransform> firstpersonLefthand();

        @Nullable Key<Key.ModelTransform> firstpersonRighthand();

        @Nullable Key<Key.ModelTransform> fixed();

        @Nullable Key<Key.ModelTransform> ground();

        @Nullable Key<Key.ModelTransform> gui();

        @Nullable Key<Key.ModelTransform> head();

        @Nullable Key<Key.ModelTransform> none();

        @Nullable Key<Key.ModelTransform> thirdpersonLefthand();

        @Nullable Key<Key.ModelTransform> thirdpersonRighthand();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @Nullable Color adobeMap();

        @Nullable Color aquaText();

        @Nullable Color blackDye();

        @Nullable Color blackFirework();

        @Nullable Color blackMap();

        @Nullable Color blackText();

        @Nullable Color blueDye();

        @Nullable Color blueFirework();

        @Nullable Color blueMap();

        @Nullable Color blueText();

        @Nullable Color brownDye();

        @Nullable Color brownFirework();

        @Nullable Color brownMap();

        @Nullable Color clayMap();

        @Nullable Color clothMap();

        @Nullable Color cyanDye();

        @Nullable Color cyanFirework();

        @Nullable Color cyanMap();

        @Nullable Color darkAquaText();

        @Nullable Color darkBlueText();

        @Nullable Color darkGrayText();

        @Nullable Color darkGreenText();

        @Nullable Color darkPurpleText();

        @Nullable Color darkRedText();

        @Nullable Color diamondMap();

        @Nullable Color dirtMap();

        @Nullable Color emeraldMap();

        @Nullable Color foliageMap();

        @Nullable Color goldMap();

        @Nullable Color goldText();

        @Nullable Color grassMap();

        @Nullable Color grayDye();

        @Nullable Color grayFirework();

        @Nullable Color grayMap();

        @Nullable Color grayText();

        @Nullable Color greenDye();

        @Nullable Color greenFirework();

        @Nullable Color greenMap();

        @Nullable Color greenText();

        @Nullable Color iceMap();

        @Nullable Color ironMap();

        @Nullable Color lapisMap();

        @Nullable Color lightBlueDye();

        @Nullable Color lightBlueFirework();

        @Nullable Color lightBlueMap();

        @Nullable Color lightPurpleText();

        @Nullable Color limeDye();

        @Nullable Color limeFirework();

        @Nullable Color limeMap();

        @Nullable Color magentaDye();

        @Nullable Color magentaFirework();

        @Nullable Color magentaMap();

        @Nullable Color netherrackMap();

        @Nullable Color obsidianMap();

        @Nullable Color orangeDye();

        @Nullable Color orangeFirework();

        @Nullable Color pinkDye();

        @Nullable Color pinkFirework();

        @Nullable Color pinkMap();

        @Nullable Color purpleDye();

        @Nullable Color purpleFirework();

        @Nullable Color purpleMap();

        @Nullable Color quartzMap();

        @Nullable Color redDye();

        @Nullable Color redFirework();

        @Nullable Color redMap();

        @Nullable Color redText();

        @Nullable Color sandMap();

        @Nullable Color silverDye();

        @Nullable Color silverFirework();

        @Nullable Color silverMap();

        @Nullable Color snowMap();

        @Nullable Color stoneMap();

        @Nullable Color tntMap();

        @Nullable Color waterMap();

        @Nullable Color whiteDye();

        @Nullable Color whiteFirework();

        @Nullable Color whiteText();

        @Nullable Color woodMap();

        @Nullable Color yellowDye();

        @Nullable Color yellowFirework();

        @Nullable Color yellowMap();

        @Nullable Color yellowText();

    }

}
