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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull SoundsEnchant enchant();

        @NotNull SoundsEntity entity();

        @NotNull SoundsItem item();

        @NotNull SoundsMusic music();

        @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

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

        @NotNull BlockMobilities blockMobility();

        @NotNull Minecraft100Platform.ItemRarities itemRarity();

        @NotNull FluidSounds fluidSound();

        @NotNull SoundChannels soundChannel();

        @NotNull Minecraft100Platform.BiomeColors biomeColor();

        @NotNull Minecraft172Platform.BiomeSounds biomeSound();

        @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation();

        @NotNull Minecraft142Platform.SpawnCategories spawnCategory();

        @NotNull Minecraft180Platform.RenderLayers renderLayer();

        @NotNull ModelTransforms modelTransform();

        @NotNull Minecraft100Platform.ModelLights modelLight();

        @NotNull Minecraft100Platform.LightLayers lightLayer();

        @NotNull Minecraft150Platform.Signals signal();

    }

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull Minecraft100Platform.ColorsDye dye();

        @NotNull Minecraft146Platform.ColorsFirework firework();

        @NotNull ColorsMap map();

        @NotNull Minecraft100Platform.ColorsText text();

    }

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
    interface SoundsBlock extends Minecraft172Platform.SoundsBlock {

        @NotNull Feature.Identity<SoundBase> anvilBreak();

        @NotNull Feature.Identity<SoundBase> anvilFall();

        @NotNull Feature.Identity<SoundBase> anvilHit();

        @NotNull Feature.Identity<SoundBase> anvilPlace();

        @NotNull Feature.Identity<SoundBase> anvilStep();

        @NotNull Feature.Identity<SoundBase> brewingStandBrew();

        @NotNull Feature.Identity<SoundBase> chestLocked();

        @NotNull Feature.Identity<SoundBase> chorusFlowerDeath();

        @NotNull Feature.Identity<SoundBase> chorusFlowerGrow();

        @NotNull Feature.Identity<SoundBase> comparatorClick();

        @NotNull Feature.Identity<SoundBase> dispenserDispense();

        @NotNull Feature.Identity<SoundBase> dispenserFail();

        @NotNull Feature.Identity<SoundBase> dispenserLaunch();

        @NotNull Feature.Identity<SoundBase> endGatewaySpawn();

        @NotNull Feature.Identity<SoundBase> enderChestClose();

        @NotNull Feature.Identity<SoundBase> enderChestOpen();

        @NotNull Feature.Identity<SoundBase> fenceGateClose();

        @NotNull Feature.Identity<SoundBase> fenceGateOpen();

        @NotNull Feature.Identity<SoundBase> fireExtinguish();

        @NotNull Feature.Identity<SoundBase> furnaceFireCrackle();

        @NotNull Feature.Identity<SoundBase> glassFall();

        @NotNull Feature.Identity<SoundBase> glassHit();

        @NotNull Feature.Identity<SoundBase> glassPlace();

        @NotNull Feature.Identity<SoundBase> glassStep();

        @NotNull Feature.Identity<SoundBase> grassFall();

        @NotNull Feature.Identity<SoundBase> grassHit();

        @NotNull Feature.Identity<SoundBase> grassPlace();

        @NotNull Feature.Identity<SoundBase> gravelFall();

        @NotNull Feature.Identity<SoundBase> gravelHit();

        @NotNull Feature.Identity<SoundBase> gravelPlace();

        @NotNull Feature.Identity<SoundBase> ironDoorClose();

        @NotNull Feature.Identity<SoundBase> ironDoorOpen();

        @NotNull Feature.Identity<SoundBase> ironTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> ironTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> ladderBreak();

        @NotNull Feature.Identity<SoundBase> ladderFall();

        @NotNull Feature.Identity<SoundBase> ladderHit();

        @NotNull Feature.Identity<SoundBase> ladderPlace();

        @NotNull Feature.Identity<SoundBase> leverClick();

        @NotNull Feature.Identity<SoundBase> lilyPadPlace();

        @NotNull Feature.Identity<SoundBase> metalBreak();

        @NotNull Feature.Identity<SoundBase> metalFall();

        @NotNull Feature.Identity<SoundBase> metalHit();

        @NotNull Feature.Identity<SoundBase> metalPlace();

        @NotNull Feature.Identity<SoundBase> metalStep();

        @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> metalPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> redstoneTorchBurnout();

        @NotNull Feature.Identity<SoundBase> sandFall();

        @NotNull Feature.Identity<SoundBase> sandHit();

        @NotNull Feature.Identity<SoundBase> sandPlace();

        @NotNull Feature.Identity<SoundBase> slimeBlockBreak();

        @NotNull Feature.Identity<SoundBase> slimeBlockFall();

        @NotNull Feature.Identity<SoundBase> slimeBlockHit();

        @NotNull Feature.Identity<SoundBase> slimeBlockPlace();

        @NotNull Feature.Identity<SoundBase> slimeBlockStep();

        @NotNull Feature.Identity<SoundBase> snowFall();

        @NotNull Feature.Identity<SoundBase> snowHit();

        @NotNull Feature.Identity<SoundBase> snowPlace();

        @NotNull Feature.Identity<SoundBase> stoneFall();

        @NotNull Feature.Identity<SoundBase> stoneHit();

        @NotNull Feature.Identity<SoundBase> stonePlace();

        @NotNull Feature.Identity<SoundBase> stoneButtonClickOff();

        @NotNull Feature.Identity<SoundBase> stoneButtonClickOn();

        @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> stonePressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> tripwireAttach();

        @NotNull Feature.Identity<SoundBase> tripwireClickOff();

        @NotNull Feature.Identity<SoundBase> tripwireClickOn();

        @NotNull Feature.Identity<SoundBase> tripwireDetach();

        @NotNull Feature.Identity<SoundBase> woodFall();

        @NotNull Feature.Identity<SoundBase> woodHit();

        @NotNull Feature.Identity<SoundBase> woodPlace();

        @NotNull Feature.Identity<SoundBase> woodenButtonClickOff();

        @NotNull Feature.Identity<SoundBase> woodenButtonClickOn();

        @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOff();

        @NotNull Feature.Identity<SoundBase> woodenPressurePlateClickOn();

        @NotNull Feature.Identity<SoundBase> woodenTrapdoorClose();

        @NotNull Feature.Identity<SoundBase> woodenTrapdoorOpen();

        @NotNull Feature.Identity<SoundBase> woolFall();

        @NotNull Feature.Identity<SoundBase> woolHit();

        @NotNull Feature.Identity<SoundBase> woolPlace();

    }

    @ApiStatus.NonExtendable
    interface SoundsEnchant {

        @NotNull Feature.Identity<SoundBase> thornsHit();

    }

    @ApiStatus.NonExtendable
    interface SoundsEntity extends Minecraft180Platform.SoundsEntity {

        @NotNull Feature.Identity<SoundBase> armorStandBreak();

        @NotNull Feature.Identity<SoundBase> armorStandFall();

        @NotNull Feature.Identity<SoundBase> armorStandHit();

        @NotNull Feature.Identity<SoundBase> armorStandPlace();

        @NotNull Feature.Identity<SoundBase> blazeBurn();

        @NotNull Feature.Identity<SoundBase> blazeShoot();

        @NotNull Feature.Identity<SoundBase> catDeath();

        @NotNull Feature.Identity<SoundBase> chickenDeath();

        @NotNull Feature.Identity<SoundBase> cowDeath();

        @NotNull Feature.Identity<SoundBase> cowMilk();

        @NotNull Feature.Identity<SoundBase> donkeyChest();

        @NotNull Feature.Identity<SoundBase> dragonFireballExplode();

        @NotNull Feature.Identity<SoundBase> eggThrow();

        @NotNull Feature.Identity<SoundBase> elderGuardianAmbientLand();

        @NotNull Feature.Identity<SoundBase> elderGuardianDeathLand();

        @NotNull Feature.Identity<SoundBase> elderGuardianHurtLand();

        @NotNull Feature.Identity<SoundBase> enderDragonAmbient();

        @NotNull Feature.Identity<SoundBase> enderDragonShoot();

        @NotNull Feature.Identity<SoundBase> enderEyeLaunch();

        @NotNull Feature.Identity<SoundBase> enderPearlThrow();

        @NotNull Feature.Identity<SoundBase> endermiteAmbient();

        @NotNull Feature.Identity<SoundBase> endermiteDeath();

        @NotNull Feature.Identity<SoundBase> endermiteHurt();

        @NotNull Feature.Identity<SoundBase> endermiteStep();

        @NotNull Feature.Identity<SoundBase> experienceBottleThrow();

        @NotNull Feature.Identity<SoundBase> fireworkRocketShoot();

        @NotNull Feature.Identity<SoundBase> fishingBobberSplash();

        @NotNull Feature.Identity<SoundBase> fishingBobberThrow();

        @NotNull Feature.Identity<SoundBase> genericBurn();

        @NotNull Feature.Identity<SoundBase> genericExtinguishFire();

        @NotNull Feature.Identity<SoundBase> horseEat();

        @NotNull Feature.Identity<SoundBase> itemFrameAddItem();

        @NotNull Feature.Identity<SoundBase> itemFrameBreak();

        @NotNull Feature.Identity<SoundBase> itemFramePlace();

        @NotNull Feature.Identity<SoundBase> itemFrameRemoveItem();

        @NotNull Feature.Identity<SoundBase> itemFrameRotateItem();

        @NotNull Feature.Identity<SoundBase> leashKnotBreak();

        @NotNull Feature.Identity<SoundBase> leashKnotPlace();

        @NotNull Feature.Identity<SoundBase> lightningBoltImpact();

        @NotNull Feature.Identity<SoundBase> lingeringPotionThrow();

        @NotNull Feature.Identity<SoundBase> magmaCubeDeath();

        @NotNull Feature.Identity<SoundBase> magmaCubeDeathSmall();

        @NotNull Feature.Identity<SoundBase> magmaCubeHurt();

        @NotNull Feature.Identity<SoundBase> magmaCubeHurtSmall();

        @NotNull Feature.Identity<SoundBase> mooshroomShear();

        @NotNull Feature.Identity<SoundBase> muleAmbient();

        @NotNull Feature.Identity<SoundBase> muleDeath();

        @NotNull Feature.Identity<SoundBase> muleHurt();

        @NotNull Feature.Identity<SoundBase> paintingBreak();

        @NotNull Feature.Identity<SoundBase> paintingPlace();

        @NotNull Feature.Identity<SoundBase> pigHurt();

        @NotNull Feature.Identity<SoundBase> pigSaddle();

        @NotNull Feature.Identity<SoundBase> playerAttackCrit();

        @NotNull Feature.Identity<SoundBase> playerAttackKnockback();

        @NotNull Feature.Identity<SoundBase> playerAttackNodamage();

        @NotNull Feature.Identity<SoundBase> playerAttackStrong();

        @NotNull Feature.Identity<SoundBase> playerAttackSweep();

        @NotNull Feature.Identity<SoundBase> playerAttackWeak();

        @NotNull Feature.Identity<SoundBase> playerBreath();

        @NotNull Feature.Identity<SoundBase> rabbitAttack();

        @NotNull Feature.Identity<SoundBase> sheepDeath();

        @NotNull Feature.Identity<SoundBase> sheepHurt();

        @NotNull Feature.Identity<SoundBase> shulkerAmbient();

        @NotNull Feature.Identity<SoundBase> shulkerClose();

        @NotNull Feature.Identity<SoundBase> shulkerDeath();

        @NotNull Feature.Identity<SoundBase> shulkerHurt();

        @NotNull Feature.Identity<SoundBase> shulkerHurtClosed();

        @NotNull Feature.Identity<SoundBase> shulkerOpen();

        @NotNull Feature.Identity<SoundBase> shulkerShoot();

        @NotNull Feature.Identity<SoundBase> shulkerTeleport();

        @NotNull Feature.Identity<SoundBase> shulkerBulletHit();

        @NotNull Feature.Identity<SoundBase> shulkerBulletHurt();

        @NotNull Feature.Identity<SoundBase> skeletonShoot();

        @NotNull Feature.Identity<SoundBase> slimeDeath();

        @NotNull Feature.Identity<SoundBase> slimeDeathSmall();

        @NotNull Feature.Identity<SoundBase> slimeHurt();

        @NotNull Feature.Identity<SoundBase> slimeHurtSmall();

        @NotNull Feature.Identity<SoundBase> slimeJump();

        @NotNull Feature.Identity<SoundBase> slimeJumpSmall();

        @NotNull Feature.Identity<SoundBase> slimeSquish();

        @NotNull Feature.Identity<SoundBase> slimeSquishSmall();

        @NotNull Feature.Identity<SoundBase> snowGolemAmbient();

        @NotNull Feature.Identity<SoundBase> snowGolemDeath();

        @NotNull Feature.Identity<SoundBase> snowGolemHurt();

        @NotNull Feature.Identity<SoundBase> snowGolemShoot();

        @NotNull Feature.Identity<SoundBase> snowballThrow();

        @NotNull Feature.Identity<SoundBase> spiderHurt();

        @NotNull Feature.Identity<SoundBase> splashPotionThrow();

        @NotNull Feature.Identity<SoundBase> squidAmbient();

        @NotNull Feature.Identity<SoundBase> squidDeath();

        @NotNull Feature.Identity<SoundBase> squidHurt();

        @NotNull Feature.Identity<SoundBase> witchAmbient();

        @NotNull Feature.Identity<SoundBase> witchDeath();

        @NotNull Feature.Identity<SoundBase> witchDrink();

        @NotNull Feature.Identity<SoundBase> witchHurt();

        @NotNull Feature.Identity<SoundBase> witchThrow();

        @NotNull Feature.Identity<SoundBase> witherBreakBlock();

        @NotNull Feature.Identity<SoundBase> zombieVillagerAmbient();

        @NotNull Feature.Identity<SoundBase> zombieVillagerDeath();

        @NotNull Feature.Identity<SoundBase> zombieVillagerHurt();

        @NotNull Feature.Identity<SoundBase> zombieVillagerStep();

    }

    @ApiStatus.NonExtendable
    interface SoundsItem extends Minecraft180Platform.SoundsItem {

        @NotNull Feature.Identity<SoundBase> armorEquipChain();

        @NotNull Feature.Identity<SoundBase> armorEquipDiamond();

        @NotNull Feature.Identity<SoundBase> armorEquipGeneric();

        @NotNull Feature.Identity<SoundBase> armorEquipGold();

        @NotNull Feature.Identity<SoundBase> armorEquipIron();

        @NotNull Feature.Identity<SoundBase> armorEquipLeather();

        @NotNull Feature.Identity<SoundBase> bottleFill();

        @NotNull Feature.Identity<SoundBase> bottleFillDragonbreath();

        @NotNull Feature.Identity<SoundBase> bucketEmpty();

        @NotNull Feature.Identity<SoundBase> bucketEmptyLava();

        @NotNull Feature.Identity<SoundBase> bucketFill();

        @NotNull Feature.Identity<SoundBase> bucketFillLava();

        @NotNull Feature.Identity<SoundBase> chorusFruitTeleport();

        @NotNull Feature.Identity<SoundBase> elytraFlying();

        @NotNull Feature.Identity<SoundBase> hoeTill();

        @NotNull Feature.Identity<SoundBase> shieldBlock();

        @NotNull Feature.Identity<SoundBase> shieldBreak();

        @NotNull Feature.Identity<SoundBase> shovelFlatten();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusic extends Minecraft172Platform.SoundsMusic {

        @NotNull Feature.Identity<SoundBase> netherNetherWastes();

    }

    @ApiStatus.NonExtendable
    interface SoundsWeather extends Minecraft100Platform.SoundsWeather {

        @NotNull Feature.Identity<SoundBase> rainAbove();

    }

    @ApiStatus.NonExtendable
    interface Particles extends Minecraft180Platform.Particles {

        @NotNull Feature.Identity<ParticleBase> damageIndicator();

        @NotNull Feature.Identity<ParticleBase> dragonBreath();

        @NotNull Feature.Identity<ParticleBase> endRod();

        @NotNull Feature.Identity<ParticleBase> sweepAttack();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft180Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> beetroots();

        @NotNull Feature.Identity<LootBase> chorusFlower();

        @NotNull Feature.Identity<LootBase> chorusPlant();

        @NotNull Feature.Identity<LootBase> dirtPath();

        @NotNull Feature.Identity<LootBase> endRod();

        @NotNull Feature.Identity<LootBase> endStoneBricks();

        @NotNull Feature.Identity<LootBase> frostedIce();

        @NotNull Feature.Identity<LootBase> purpurBlock();

        @NotNull Feature.Identity<LootBase> purpurPillar();

        @NotNull Feature.Identity<LootBase> purpurSlab();

        @NotNull Feature.Identity<LootBase> purpurStairs();

    }

    @ApiStatus.NonExtendable
    interface LootsChest {

        @NotNull Feature.Identity<LootBase> abandonedMineshaft();

        @NotNull Feature.Identity<LootBase> desertPyramid();

        @NotNull Feature.Identity<LootBase> endCityTreasure();

        @NotNull Feature.Identity<LootBase> iglooChest();

        @NotNull Feature.Identity<LootBase> jungleTemple();

        @NotNull Feature.Identity<LootBase> netherBridge();

        @NotNull Feature.Identity<LootBase> simpleDungeon();

        @NotNull Feature.Identity<LootBase> spawnBonusChest();

        @NotNull Feature.Identity<LootBase> strongholdCorridor();

        @NotNull Feature.Identity<LootBase> strongholdCrossing();

        @NotNull Feature.Identity<LootBase> strongholdLibrary();

        @NotNull Feature.Identity<LootBase> villageVillageWeaponsmith();

    }

    @ApiStatus.NonExtendable
    interface LootsEntity {

        @NotNull Feature.Identity<LootBase> bat();

        @NotNull Feature.Identity<LootBase> blaze();

        @NotNull Feature.Identity<LootBase> caveSpider();

        @NotNull Feature.Identity<LootBase> chicken();

        @NotNull Feature.Identity<LootBase> cow();

        @NotNull Feature.Identity<LootBase> creeper();

        @NotNull Feature.Identity<LootBase> elderGuardian();

        @NotNull Feature.Identity<LootBase> enderman();

        @NotNull Feature.Identity<LootBase> endermite();

        @NotNull Feature.Identity<LootBase> ghast();

        @NotNull Feature.Identity<LootBase> giant();

        @NotNull Feature.Identity<LootBase> guardian();

        @NotNull Feature.Identity<LootBase> horse();

        @NotNull Feature.Identity<LootBase> ironGolem();

        @NotNull Feature.Identity<LootBase> magmaCube();

        @NotNull Feature.Identity<LootBase> mooshroom();

        @NotNull Feature.Identity<LootBase> ocelot();

        @NotNull Feature.Identity<LootBase> pig();

        @NotNull Feature.Identity<LootBase> rabbit();

        @NotNull Feature.Identity<LootBase> sheep();

        @NotNull Feature.Identity<LootBase> sheepBlack();

        @NotNull Feature.Identity<LootBase> sheepBlue();

        @NotNull Feature.Identity<LootBase> sheepBrown();

        @NotNull Feature.Identity<LootBase> sheepCyan();

        @NotNull Feature.Identity<LootBase> sheepGray();

        @NotNull Feature.Identity<LootBase> sheepGreen();

        @NotNull Feature.Identity<LootBase> sheepLightBlue();

        @NotNull Feature.Identity<LootBase> sheepLightGray();

        @NotNull Feature.Identity<LootBase> sheepLime();

        @NotNull Feature.Identity<LootBase> sheepMagenta();

        @NotNull Feature.Identity<LootBase> sheepOrange();

        @NotNull Feature.Identity<LootBase> sheepPink();

        @NotNull Feature.Identity<LootBase> sheepPurple();

        @NotNull Feature.Identity<LootBase> sheepRed();

        @NotNull Feature.Identity<LootBase> sheepWhite();

        @NotNull Feature.Identity<LootBase> sheepYellow();

        @NotNull Feature.Identity<LootBase> shulker();

        @NotNull Feature.Identity<LootBase> silverfish();

        @NotNull Feature.Identity<LootBase> skeleton();

        @NotNull Feature.Identity<LootBase> skeletonHorse();

        @NotNull Feature.Identity<LootBase> slime();

        @NotNull Feature.Identity<LootBase> snowGolem();

        @NotNull Feature.Identity<LootBase> spider();

        @NotNull Feature.Identity<LootBase> squid();

        @NotNull Feature.Identity<LootBase> witch();

        @NotNull Feature.Identity<LootBase> witherSkeleton();

        @NotNull Feature.Identity<LootBase> wolf();

        @NotNull Feature.Identity<LootBase> zombie();

        @NotNull Feature.Identity<LootBase> zombieHorse();

        @NotNull Feature.Identity<LootBase> zombifiedPiglin();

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
    interface ImagesBlock {

        @Nullable Resource<Image> anvilBase();

        @Nullable Resource<Image> anvilTopDamaged0();

        @Nullable Resource<Image> anvilTopDamaged1();

        @Nullable Resource<Image> anvilTopDamaged2();

        @Nullable Resource<Image> beacon();

        @Nullable Resource<Image> bedFeetEnd();

        @Nullable Resource<Image> bedFeetSide();

        @Nullable Resource<Image> bedFeetTop();

        @Nullable Resource<Image> bedHeadEnd();

        @Nullable Resource<Image> bedHeadSide();

        @Nullable Resource<Image> bedHeadTop();

        @Nullable Resource<Image> bedrock();

        @Nullable Resource<Image> beetrootsStage0();

        @Nullable Resource<Image> beetrootsStage1();

        @Nullable Resource<Image> beetrootsStage2();

        @Nullable Resource<Image> beetrootsStage3();

        @Nullable Resource<Image> bookshelf();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brewingStandBase();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> cactusBottom();

        @Nullable Resource<Image> cactusSide();

        @Nullable Resource<Image> cactusTop();

        @Nullable Resource<Image> cakeBottom();

        @Nullable Resource<Image> cakeInner();

        @Nullable Resource<Image> cakeSide();

        @Nullable Resource<Image> cakeTop();

        @Nullable Resource<Image> carrotsStage0();

        @Nullable Resource<Image> carrotsStage1();

        @Nullable Resource<Image> carrotsStage2();

        @Nullable Resource<Image> carrotsStage3();

        @Nullable Resource<Image> cauldronBottom();

        @Nullable Resource<Image> cauldronInner();

        @Nullable Resource<Image> cauldronSide();

        @Nullable Resource<Image> cauldronTop();

        @Nullable Resource<Image> chainCommandBlockBack();

        @Nullable Resource<Image> chainCommandBlockConditional();

        @Nullable Resource<Image> chainCommandBlockFront();

        @Nullable Resource<Image> chainCommandBlockSide();

        @Nullable Resource<Image> chorusFlower();

        @Nullable Resource<Image> chorusFlowerDead();

        @Nullable Resource<Image> chorusPlant();

        @Nullable Resource<Image> clay();

        @Nullable Resource<Image> coalBlock();

        @Nullable Resource<Image> coalOre();

        @Nullable Resource<Image> coarseDirt();

        @Nullable Resource<Image> cobblestone();

        @Nullable Resource<Image> cobblestoneMossy();

        @Nullable Resource<Image> cocoaStage0();

        @Nullable Resource<Image> cocoaStage1();

        @Nullable Resource<Image> cocoaStage2();

        @Nullable Resource<Image> commandBlockBack();

        @Nullable Resource<Image> commandBlockConditional();

        @Nullable Resource<Image> commandBlockFront();

        @Nullable Resource<Image> commandBlockSide();

        @Nullable Resource<Image> comparatorOff();

        @Nullable Resource<Image> comparatorOn();

        @Nullable Resource<Image> craftingTableFront();

        @Nullable Resource<Image> craftingTableSide();

        @Nullable Resource<Image> craftingTableTop();

        @Nullable Resource<Image> daylightDetectorInvertedTop();

        @Nullable Resource<Image> daylightDetectorSide();

        @Nullable Resource<Image> daylightDetectorTop();

        @Nullable Resource<Image> deadbush();

        @Nullable Resource<Image> debug();

        @Nullable Resource<Image> debug2();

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

        @Nullable Resource<Image> diamondBlock();

        @Nullable Resource<Image> diamondOre();

        @Nullable Resource<Image> dirt();

        @Nullable Resource<Image> dirtPodzolSide();

        @Nullable Resource<Image> dirtPodzolTop();

        @Nullable Resource<Image> dispenserFrontHorizontal();

        @Nullable Resource<Image> dispenserFrontVertical();

        @Nullable Resource<Image> doorAcaciaLower();

        @Nullable Resource<Image> doorAcaciaUpper();

        @Nullable Resource<Image> doorBirchLower();

        @Nullable Resource<Image> doorBirchUpper();

        @Nullable Resource<Image> doorDarkOakLower();

        @Nullable Resource<Image> doorDarkOakUpper();

        @Nullable Resource<Image> doorIronLower();

        @Nullable Resource<Image> doorIronUpper();

        @Nullable Resource<Image> doorJungleLower();

        @Nullable Resource<Image> doorJungleUpper();

        @Nullable Resource<Image> doorSpruceLower();

        @Nullable Resource<Image> doorSpruceUpper();

        @Nullable Resource<Image> doorWoodLower();

        @Nullable Resource<Image> doorWoodUpper();

        @Nullable Resource<Image> doublePlantFernBottom();

        @Nullable Resource<Image> doublePlantFernTop();

        @Nullable Resource<Image> doublePlantGrassBottom();

        @Nullable Resource<Image> doublePlantGrassTop();

        @Nullable Resource<Image> doublePlantPaeoniaBottom();

        @Nullable Resource<Image> doublePlantPaeoniaTop();

        @Nullable Resource<Image> doublePlantRoseBottom();

        @Nullable Resource<Image> doublePlantRoseTop();

        @Nullable Resource<Image> doublePlantSunflowerBack();

        @Nullable Resource<Image> doublePlantSunflowerBottom();

        @Nullable Resource<Image> doublePlantSunflowerFront();

        @Nullable Resource<Image> doublePlantSunflowerTop();

        @Nullable Resource<Image> doublePlantSyringaBottom();

        @Nullable Resource<Image> doublePlantSyringaTop();

        @Nullable Resource<Image> dragonEgg();

        @Nullable Resource<Image> dropperFrontHorizontal();

        @Nullable Resource<Image> dropperFrontVertical();

        @Nullable Resource<Image> emeraldBlock();

        @Nullable Resource<Image> emeraldOre();

        @Nullable Resource<Image> enchantingTableBottom();

        @Nullable Resource<Image> enchantingTableSide();

        @Nullable Resource<Image> enchantingTableTop();

        @Nullable Resource<Image> endBricks();

        @Nullable Resource<Image> endRod();

        @Nullable Resource<Image> endStone();

        @Nullable Resource<Image> endframeEye();

        @Nullable Resource<Image> endframeSide();

        @Nullable Resource<Image> endframeTop();

        @Nullable Resource<Image> farmlandDry();

        @Nullable Resource<Image> farmlandWet();

        @Nullable Resource<Image> fern();

        @Nullable Resource<Image> fireLayer0();

        @Nullable Resource<Image> fireLayer1();

        @Nullable Resource<Image> flowerAllium();

        @Nullable Resource<Image> flowerBlueOrchid();

        @Nullable Resource<Image> flowerDandelion();

        @Nullable Resource<Image> flowerHoustonia();

        @Nullable Resource<Image> flowerOxeyeDaisy();

        @Nullable Resource<Image> flowerPaeonia();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> flowerRose();

        @Nullable Resource<Image> flowerTulipOrange();

        @Nullable Resource<Image> flowerTulipPink();

        @Nullable Resource<Image> flowerTulipRed();

        @Nullable Resource<Image> flowerTulipWhite();

        @Nullable Resource<Image> frostedIce0();

        @Nullable Resource<Image> frostedIce1();

        @Nullable Resource<Image> frostedIce2();

        @Nullable Resource<Image> frostedIce3();

        @Nullable Resource<Image> furnaceFrontOff();

        @Nullable Resource<Image> furnaceFrontOn();

        @Nullable Resource<Image> furnaceSide();

        @Nullable Resource<Image> furnaceTop();

        @Nullable Resource<Image> glass();

        @Nullable Resource<Image> glassBlack();

        @Nullable Resource<Image> glassBlue();

        @Nullable Resource<Image> glassBrown();

        @Nullable Resource<Image> glassCyan();

        @Nullable Resource<Image> glassGray();

        @Nullable Resource<Image> glassGreen();

        @Nullable Resource<Image> glassLightBlue();

        @Nullable Resource<Image> glassLime();

        @Nullable Resource<Image> glassMagenta();

        @Nullable Resource<Image> glassOrange();

        @Nullable Resource<Image> glassPaneTop();

        @Nullable Resource<Image> glassPaneTopBlack();

        @Nullable Resource<Image> glassPaneTopBlue();

        @Nullable Resource<Image> glassPaneTopBrown();

        @Nullable Resource<Image> glassPaneTopCyan();

        @Nullable Resource<Image> glassPaneTopGray();

        @Nullable Resource<Image> glassPaneTopGreen();

        @Nullable Resource<Image> glassPaneTopLightBlue();

        @Nullable Resource<Image> glassPaneTopLime();

        @Nullable Resource<Image> glassPaneTopMagenta();

        @Nullable Resource<Image> glassPaneTopOrange();

        @Nullable Resource<Image> glassPaneTopPink();

        @Nullable Resource<Image> glassPaneTopPurple();

        @Nullable Resource<Image> glassPaneTopRed();

        @Nullable Resource<Image> glassPaneTopSilver();

        @Nullable Resource<Image> glassPaneTopWhite();

        @Nullable Resource<Image> glassPaneTopYellow();

        @Nullable Resource<Image> glassPink();

        @Nullable Resource<Image> glassPurple();

        @Nullable Resource<Image> glassRed();

        @Nullable Resource<Image> glassSilver();

        @Nullable Resource<Image> glassWhite();

        @Nullable Resource<Image> glassYellow();

        @Nullable Resource<Image> glowstone();

        @Nullable Resource<Image> goldBlock();

        @Nullable Resource<Image> goldOre();

        @Nullable Resource<Image> grassPathSide();

        @Nullable Resource<Image> grassPathTop();

        @Nullable Resource<Image> grassSide();

        @Nullable Resource<Image> grassSideOverlay();

        @Nullable Resource<Image> grassSideSnowed();

        @Nullable Resource<Image> grassTop();

        @Nullable Resource<Image> gravel();

        @Nullable Resource<Image> hardenedClay();

        @Nullable Resource<Image> hardenedClayStainedBlack();

        @Nullable Resource<Image> hardenedClayStainedBlue();

        @Nullable Resource<Image> hardenedClayStainedBrown();

        @Nullable Resource<Image> hardenedClayStainedCyan();

        @Nullable Resource<Image> hardenedClayStainedGray();

        @Nullable Resource<Image> hardenedClayStainedGreen();

        @Nullable Resource<Image> hardenedClayStainedLightBlue();

        @Nullable Resource<Image> hardenedClayStainedLime();

        @Nullable Resource<Image> hardenedClayStainedMagenta();

        @Nullable Resource<Image> hardenedClayStainedOrange();

        @Nullable Resource<Image> hardenedClayStainedPink();

        @Nullable Resource<Image> hardenedClayStainedPurple();

        @Nullable Resource<Image> hardenedClayStainedRed();

        @Nullable Resource<Image> hardenedClayStainedSilver();

        @Nullable Resource<Image> hardenedClayStainedWhite();

        @Nullable Resource<Image> hardenedClayStainedYellow();

        @Nullable Resource<Image> hayBlockSide();

        @Nullable Resource<Image> hayBlockTop();

        @Nullable Resource<Image> hopperInside();

        @Nullable Resource<Image> hopperOutside();

        @Nullable Resource<Image> hopperTop();

        @Nullable Resource<Image> ice();

        @Nullable Resource<Image> icePacked();

        @Nullable Resource<Image> ironBars();

        @Nullable Resource<Image> ironBlock();

        @Nullable Resource<Image> ironOre();

        @Nullable Resource<Image> ironTrapdoor();

        @Nullable Resource<Image> itemframeBackground();

        @Nullable Resource<Image> jukeboxSide();

        @Nullable Resource<Image> jukeboxTop();

        @Nullable Resource<Image> ladder();

        @Nullable Resource<Image> lapisBlock();

        @Nullable Resource<Image> lapisOre();

        @Nullable Resource<Image> lavaFlow();

        @Nullable Resource<Image> lavaStill();

        @Nullable Resource<Image> leavesAcacia();

        @Nullable Resource<Image> leavesBigOak();

        @Nullable Resource<Image> leavesBirch();

        @Nullable Resource<Image> leavesJungle();

        @Nullable Resource<Image> leavesOak();

        @Nullable Resource<Image> leavesSpruce();

        @Nullable Resource<Image> lever();

        @Nullable Resource<Image> logAcacia();

        @Nullable Resource<Image> logAcaciaTop();

        @Nullable Resource<Image> logBigOak();

        @Nullable Resource<Image> logBigOakTop();

        @Nullable Resource<Image> logBirch();

        @Nullable Resource<Image> logBirchTop();

        @Nullable Resource<Image> logJungle();

        @Nullable Resource<Image> logJungleTop();

        @Nullable Resource<Image> logOak();

        @Nullable Resource<Image> logOakTop();

        @Nullable Resource<Image> logSpruce();

        @Nullable Resource<Image> logSpruceTop();

        @Nullable Resource<Image> melonSide();

        @Nullable Resource<Image> melonStemConnected();

        @Nullable Resource<Image> melonStemDisconnected();

        @Nullable Resource<Image> melonTop();

        @Nullable Resource<Image> mobSpawner();

        @Nullable Resource<Image> mushroomBlockInside();

        @Nullable Resource<Image> mushroomBlockSkinBrown();

        @Nullable Resource<Image> mushroomBlockSkinRed();

        @Nullable Resource<Image> mushroomBlockSkinStem();

        @Nullable Resource<Image> mushroomBrown();

        @Nullable Resource<Image> mushroomRed();

        @Nullable Resource<Image> myceliumSide();

        @Nullable Resource<Image> myceliumTop();

        @Nullable Resource<Image> netherBrick();

        @Nullable Resource<Image> netherWartStage0();

        @Nullable Resource<Image> netherWartStage1();

        @Nullable Resource<Image> netherWartStage2();

        @Nullable Resource<Image> netherrack();

        @Nullable Resource<Image> noteblock();

        @Nullable Resource<Image> obsidian();

        @Nullable Resource<Image> pistonBottom();

        @Nullable Resource<Image> pistonInner();

        @Nullable Resource<Image> pistonSide();

        @Nullable Resource<Image> pistonTopNormal();

        @Nullable Resource<Image> pistonTopSticky();

        @Nullable Resource<Image> planksAcacia();

        @Nullable Resource<Image> planksBigOak();

        @Nullable Resource<Image> planksBirch();

        @Nullable Resource<Image> planksJungle();

        @Nullable Resource<Image> planksOak();

        @Nullable Resource<Image> planksSpruce();

        @Nullable Resource<Image> portal();

        @Nullable Resource<Image> potatoesStage0();

        @Nullable Resource<Image> potatoesStage1();

        @Nullable Resource<Image> potatoesStage2();

        @Nullable Resource<Image> potatoesStage3();

        @Nullable Resource<Image> prismarineBricks();

        @Nullable Resource<Image> prismarineDark();

        @Nullable Resource<Image> prismarineRough();

        @Nullable Resource<Image> pumpkinFaceOff();

        @Nullable Resource<Image> pumpkinFaceOn();

        @Nullable Resource<Image> pumpkinSide();

        @Nullable Resource<Image> pumpkinStemConnected();

        @Nullable Resource<Image> pumpkinStemDisconnected();

        @Nullable Resource<Image> pumpkinTop();

        @Nullable Resource<Image> purpurBlock();

        @Nullable Resource<Image> purpurPillar();

        @Nullable Resource<Image> purpurPillarTop();

        @Nullable Resource<Image> quartzBlockBottom();

        @Nullable Resource<Image> quartzBlockChiseled();

        @Nullable Resource<Image> quartzBlockChiseledTop();

        @Nullable Resource<Image> quartzBlockLines();

        @Nullable Resource<Image> quartzBlockLinesTop();

        @Nullable Resource<Image> quartzBlockSide();

        @Nullable Resource<Image> quartzBlockTop();

        @Nullable Resource<Image> quartzOre();

        @Nullable Resource<Image> railActivator();

        @Nullable Resource<Image> railActivatorPowered();

        @Nullable Resource<Image> railDetector();

        @Nullable Resource<Image> railDetectorPowered();

        @Nullable Resource<Image> railGolden();

        @Nullable Resource<Image> railGoldenPowered();

        @Nullable Resource<Image> railNormal();

        @Nullable Resource<Image> railNormalTurned();

        @Nullable Resource<Image> redSand();

        @Nullable Resource<Image> redSandstoneBottom();

        @Nullable Resource<Image> redSandstoneCarved();

        @Nullable Resource<Image> redSandstoneNormal();

        @Nullable Resource<Image> redSandstoneSmooth();

        @Nullable Resource<Image> redSandstoneTop();

        @Nullable Resource<Image> redstoneBlock();

        @Nullable Resource<Image> redstoneDustDot();

        @Nullable Resource<Image> redstoneDustLine0();

        @Nullable Resource<Image> redstoneDustLine1();

        @Nullable Resource<Image> redstoneDustOverlay();

        @Nullable Resource<Image> redstoneLampOff();

        @Nullable Resource<Image> redstoneLampOn();

        @Nullable Resource<Image> redstoneOre();

        @Nullable Resource<Image> redstoneTorchOff();

        @Nullable Resource<Image> redstoneTorchOn();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeaterOff();

        @Nullable Resource<Image> repeaterOn();

        @Nullable Resource<Image> repeatingCommandBlockBack();

        @Nullable Resource<Image> repeatingCommandBlockConditional();

        @Nullable Resource<Image> repeatingCommandBlockFront();

        @Nullable Resource<Image> repeatingCommandBlockSide();

        @Nullable Resource<Image> sand();

        @Nullable Resource<Image> sandstoneBottom();

        @Nullable Resource<Image> sandstoneCarved();

        @Nullable Resource<Image> sandstoneNormal();

        @Nullable Resource<Image> sandstoneSmooth();

        @Nullable Resource<Image> sandstoneTop();

        @Nullable Resource<Image> saplingAcacia();

        @Nullable Resource<Image> saplingBirch();

        @Nullable Resource<Image> saplingJungle();

        @Nullable Resource<Image> saplingOak();

        @Nullable Resource<Image> saplingRoofedOak();

        @Nullable Resource<Image> saplingSpruce();

        @Nullable Resource<Image> seaLantern();

        @Nullable Resource<Image> slime();

        @Nullable Resource<Image> snow();

        @Nullable Resource<Image> soulSand();

        @Nullable Resource<Image> sponge();

        @Nullable Resource<Image> spongeWet();

        @Nullable Resource<Image> stone();

        @Nullable Resource<Image> stoneAndesite();

        @Nullable Resource<Image> stoneAndesiteSmooth();

        @Nullable Resource<Image> stoneDiorite();

        @Nullable Resource<Image> stoneDioriteSmooth();

        @Nullable Resource<Image> stoneGranite();

        @Nullable Resource<Image> stoneGraniteSmooth();

        @Nullable Resource<Image> stoneSlabSide();

        @Nullable Resource<Image> stoneSlabTop();

        @Nullable Resource<Image> stonebrick();

        @Nullable Resource<Image> stonebrickCarved();

        @Nullable Resource<Image> stonebrickCracked();

        @Nullable Resource<Image> stonebrickMossy();

        @Nullable Resource<Image> structureBlock();

        @Nullable Resource<Image> structureBlockCorner();

        @Nullable Resource<Image> structureBlockData();

        @Nullable Resource<Image> structureBlockLoad();

        @Nullable Resource<Image> structureBlockSave();

        @Nullable Resource<Image> tallgrass();

        @Nullable Resource<Image> tntBottom();

        @Nullable Resource<Image> tntSide();

        @Nullable Resource<Image> tntTop();

        @Nullable Resource<Image> torchOn();

        @Nullable Resource<Image> trapdoor();

        @Nullable Resource<Image> tripWire();

        @Nullable Resource<Image> tripWireSource();

        @Nullable Resource<Image> vine();

        @Nullable Resource<Image> waterFlow();

        @Nullable Resource<Image> waterOverlay();

        @Nullable Resource<Image> waterStill();

        @Nullable Resource<Image> waterlily();

        @Nullable Resource<Image> web();

        @Nullable Resource<Image> wheatStage0();

        @Nullable Resource<Image> wheatStage1();

        @Nullable Resource<Image> wheatStage2();

        @Nullable Resource<Image> wheatStage3();

        @Nullable Resource<Image> wheatStage4();

        @Nullable Resource<Image> wheatStage5();

        @Nullable Resource<Image> wheatStage6();

        @Nullable Resource<Image> wheatStage7();

        @Nullable Resource<Image> woolColoredBlack();

        @Nullable Resource<Image> woolColoredBlue();

        @Nullable Resource<Image> woolColoredBrown();

        @Nullable Resource<Image> woolColoredCyan();

        @Nullable Resource<Image> woolColoredGray();

        @Nullable Resource<Image> woolColoredGreen();

        @Nullable Resource<Image> woolColoredLightBlue();

        @Nullable Resource<Image> woolColoredLime();

        @Nullable Resource<Image> woolColoredMagenta();

        @Nullable Resource<Image> woolColoredOrange();

        @Nullable Resource<Image> woolColoredPink();

        @Nullable Resource<Image> woolColoredPurple();

        @Nullable Resource<Image> woolColoredRed();

        @Nullable Resource<Image> woolColoredSilver();

        @Nullable Resource<Image> woolColoredWhite();

        @Nullable Resource<Image> woolColoredYellow();

    }

    @ApiStatus.NonExtendable
    interface ImagesEntity {

        @Nullable Resource<Image> alex();

        @Nullable Resource<Image> armorstandWood();

        @Nullable Resource<Image> arrow();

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

        @Nullable Resource<Image> bannerFlower();

        @Nullable Resource<Image> bannerGradient();

        @Nullable Resource<Image> bannerGradientUp();

        @Nullable Resource<Image> bannerHalfHorizontal();

        @Nullable Resource<Image> bannerHalfHorizontalBottom();

        @Nullable Resource<Image> bannerHalfVertical();

        @Nullable Resource<Image> bannerHalfVerticalRight();

        @Nullable Resource<Image> bannerMojang();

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

        @Nullable Resource<Image> bannerBase2();

        @Nullable Resource<Image> bat();

        @Nullable Resource<Image> beaconBeam();

        @Nullable Resource<Image> blaze();

        @Nullable Resource<Image> boatBoatAcacia();

        @Nullable Resource<Image> boatBoatBirch();

        @Nullable Resource<Image> boatBoatDarkoak();

        @Nullable Resource<Image> boatBoatJungle();

        @Nullable Resource<Image> boatBoatOak();

        @Nullable Resource<Image> boatBoatSpruce();

        @Nullable Resource<Image> catBlack();

        @Nullable Resource<Image> catOcelot();

        @Nullable Resource<Image> catRed();

        @Nullable Resource<Image> catSiamese();

        @Nullable Resource<Image> chestChristmas();

        @Nullable Resource<Image> chestChristmasDouble();

        @Nullable Resource<Image> chestEnder();

        @Nullable Resource<Image> chestNormal();

        @Nullable Resource<Image> chestNormalDouble();

        @Nullable Resource<Image> chestTrapped();

        @Nullable Resource<Image> chestTrappedDouble();

        @Nullable Resource<Image> chicken();

        @Nullable Resource<Image> cowCow();

        @Nullable Resource<Image> cowMooshroom();

        @Nullable Resource<Image> creeperCreeper();

        @Nullable Resource<Image> creeperCreeperArmor();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> enchantingTableBook();

        @Nullable Resource<Image> endGatewayBeam();

        @Nullable Resource<Image> endPortal();

        @Nullable Resource<Image> endercrystalEndercrystal();

        @Nullable Resource<Image> endercrystalEndercrystalBeam();

        @Nullable Resource<Image> enderdragonDragon();

        @Nullable Resource<Image> enderdragonDragonExploding();

        @Nullable Resource<Image> enderdragonDragonEyes();

        @Nullable Resource<Image> enderdragonDragonFireball();

        @Nullable Resource<Image> endermanEnderman();

        @Nullable Resource<Image> endermanEndermanEyes();

        @Nullable Resource<Image> endermite();

        @Nullable Resource<Image> experienceOrb();

        @Nullable Resource<Image> explosion();

        @Nullable Resource<Image> ghastGhast();

        @Nullable Resource<Image> ghastGhastShooting();

        @Nullable Resource<Image> guardian();

        @Nullable Resource<Image> guardianBeam();

        @Nullable Resource<Image> guardianElder();

        @Nullable Resource<Image> horseArmorHorseArmorDiamond();

        @Nullable Resource<Image> horseArmorHorseArmorGold();

        @Nullable Resource<Image> horseArmorHorseArmorIron();

        @Nullable Resource<Image> horseDonkey();

        @Nullable Resource<Image> horseHorseBlack();

        @Nullable Resource<Image> horseHorseBrown();

        @Nullable Resource<Image> horseHorseChestnut();

        @Nullable Resource<Image> horseHorseCreamy();

        @Nullable Resource<Image> horseHorseDarkbrown();

        @Nullable Resource<Image> horseHorseGray();

        @Nullable Resource<Image> horseHorseMarkingsBlackdots();

        @Nullable Resource<Image> horseHorseMarkingsWhite();

        @Nullable Resource<Image> horseHorseMarkingsWhitedots();

        @Nullable Resource<Image> horseHorseMarkingsWhitefield();

        @Nullable Resource<Image> horseHorseSkeleton();

        @Nullable Resource<Image> horseHorseWhite();

        @Nullable Resource<Image> horseHorseZombie();

        @Nullable Resource<Image> horseMule();

        @Nullable Resource<Image> ironGolem();

        @Nullable Resource<Image> leadKnot();

        @Nullable Resource<Image> minecart();

        @Nullable Resource<Image> pigPig();

        @Nullable Resource<Image> pigPigSaddle();

        @Nullable Resource<Image> projectilesArrow();

        @Nullable Resource<Image> projectilesSpectralArrow();

        @Nullable Resource<Image> projectilesTippedArrow();

        @Nullable Resource<Image> rabbitBlack();

        @Nullable Resource<Image> rabbitBrown();

        @Nullable Resource<Image> rabbitCaerbannog();

        @Nullable Resource<Image> rabbitGold();

        @Nullable Resource<Image> rabbitSalt();

        @Nullable Resource<Image> rabbitToast();

        @Nullable Resource<Image> rabbitWhite();

        @Nullable Resource<Image> rabbitWhiteSplotched();

        @Nullable Resource<Image> sheepSheep();

        @Nullable Resource<Image> sheepSheepFur();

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

        @Nullable Resource<Image> shieldFlower();

        @Nullable Resource<Image> shieldGradient();

        @Nullable Resource<Image> shieldGradientUp();

        @Nullable Resource<Image> shieldHalfHorizontal();

        @Nullable Resource<Image> shieldHalfHorizontalBottom();

        @Nullable Resource<Image> shieldHalfVertical();

        @Nullable Resource<Image> shieldHalfVerticalRight();

        @Nullable Resource<Image> shieldMojang();

        @Nullable Resource<Image> shieldRhombus();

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

        @Nullable Resource<Image> shieldBase2();

        @Nullable Resource<Image> shieldBaseNopattern();

        @Nullable Resource<Image> shulkerEndergolem();

        @Nullable Resource<Image> shulkerSpark();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> silverfish();

        @Nullable Resource<Image> skeletonSkeleton();

        @Nullable Resource<Image> skeletonWitherSkeleton();

        @Nullable Resource<Image> slimeMagmacube();

        @Nullable Resource<Image> slimeSlime();

        @Nullable Resource<Image> snowman();

        @Nullable Resource<Image> spiderCaveSpider();

        @Nullable Resource<Image> spiderSpider();

        @Nullable Resource<Image> spiderEyes();

        @Nullable Resource<Image> squid();

        @Nullable Resource<Image> steve();

        @Nullable Resource<Image> sweep();

        @Nullable Resource<Image> villagerButcher();

        @Nullable Resource<Image> villagerFarmer();

        @Nullable Resource<Image> villagerLibrarian();

        @Nullable Resource<Image> villagerPriest();

        @Nullable Resource<Image> villagerSmith();

        @Nullable Resource<Image> villagerVillager();

        @Nullable Resource<Image> witch();

        @Nullable Resource<Image> witherWither();

        @Nullable Resource<Image> witherWitherArmor();

        @Nullable Resource<Image> witherWitherInvulnerable();

        @Nullable Resource<Image> wolfWolf();

        @Nullable Resource<Image> wolfWolfAngry();

        @Nullable Resource<Image> wolfWolfCollar();

        @Nullable Resource<Image> wolfWolfTame();

        @Nullable Resource<Image> zombieZombie();

        @Nullable Resource<Image> zombieZombieVillager();

        @Nullable Resource<Image> zombiePigman();

        @Nullable Resource<Image> zombieVillagerZombieButcher();

        @Nullable Resource<Image> zombieVillagerZombieFarmer();

        @Nullable Resource<Image> zombieVillagerZombieLibrarian();

        @Nullable Resource<Image> zombieVillagerZombiePriest();

        @Nullable Resource<Image> zombieVillagerZombieSmith();

        @Nullable Resource<Image> zombieVillagerZombieVillager();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft180Platform.ImagesGui {

        @Nullable Resource<Image> bars();

        @Nullable Resource<Image> worldSelection();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem {

        @Nullable Resource<Image> acaciaBoat();

        @Nullable Resource<Image> apple();

        @Nullable Resource<Image> appleGolden();

        @Nullable Resource<Image> arrow();

        @Nullable Resource<Image> bannerBase();

        @Nullable Resource<Image> bannerOverlay();

        @Nullable Resource<Image> barrier();

        @Nullable Resource<Image> bed();

        @Nullable Resource<Image> beefCooked();

        @Nullable Resource<Image> beefRaw();

        @Nullable Resource<Image> beetroot();

        @Nullable Resource<Image> beetrootSeeds();

        @Nullable Resource<Image> beetrootSoup();

        @Nullable Resource<Image> birchBoat();

        @Nullable Resource<Image> blazePowder();

        @Nullable Resource<Image> blazeRod();

        @Nullable Resource<Image> bone();

        @Nullable Resource<Image> bookEnchanted();

        @Nullable Resource<Image> bookNormal();

        @Nullable Resource<Image> bookWritable();

        @Nullable Resource<Image> bookWritten();

        @Nullable Resource<Image> bowPulling0();

        @Nullable Resource<Image> bowPulling1();

        @Nullable Resource<Image> bowPulling2();

        @Nullable Resource<Image> bowStandby();

        @Nullable Resource<Image> bowl();

        @Nullable Resource<Image> bread();

        @Nullable Resource<Image> brewingStand();

        @Nullable Resource<Image> brick();

        @Nullable Resource<Image> brokenElytra();

        @Nullable Resource<Image> bucketEmpty();

        @Nullable Resource<Image> bucketLava();

        @Nullable Resource<Image> bucketMilk();

        @Nullable Resource<Image> bucketWater();

        @Nullable Resource<Image> cake();

        @Nullable Resource<Image> carrot();

        @Nullable Resource<Image> carrotGolden();

        @Nullable Resource<Image> carrotOnAStick();

        @Nullable Resource<Image> cauldron();

        @Nullable Resource<Image> chainmailBoots();

        @Nullable Resource<Image> chainmailChestplate();

        @Nullable Resource<Image> chainmailHelmet();

        @Nullable Resource<Image> chainmailLeggings();

        @Nullable Resource<Image> charcoal();

        @Nullable Resource<Image> chickenCooked();

        @Nullable Resource<Image> chickenRaw();

        @Nullable Resource<Image> chorusFruit();

        @Nullable Resource<Image> chorusFruitPopped();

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

        @Nullable Resource<Image> cookie();

        @Nullable Resource<Image> darkOakBoat();

        @Nullable Resource<Image> diamond();

        @Nullable Resource<Image> diamondAxe();

        @Nullable Resource<Image> diamondBoots();

        @Nullable Resource<Image> diamondChestplate();

        @Nullable Resource<Image> diamondHelmet();

        @Nullable Resource<Image> diamondHoe();

        @Nullable Resource<Image> diamondHorseArmor();

        @Nullable Resource<Image> diamondLeggings();

        @Nullable Resource<Image> diamondPickaxe();

        @Nullable Resource<Image> diamondShovel();

        @Nullable Resource<Image> diamondSword();

        @Nullable Resource<Image> doorAcacia();

        @Nullable Resource<Image> doorBirch();

        @Nullable Resource<Image> doorDarkOak();

        @Nullable Resource<Image> doorIron();

        @Nullable Resource<Image> doorJungle();

        @Nullable Resource<Image> doorSpruce();

        @Nullable Resource<Image> doorWood();

        @Nullable Resource<Image> dragonBreath();

        @Nullable Resource<Image> dyePowderBlack();

        @Nullable Resource<Image> dyePowderBlue();

        @Nullable Resource<Image> dyePowderBrown();

        @Nullable Resource<Image> dyePowderCyan();

        @Nullable Resource<Image> dyePowderGray();

        @Nullable Resource<Image> dyePowderGreen();

        @Nullable Resource<Image> dyePowderLightBlue();

        @Nullable Resource<Image> dyePowderLime();

        @Nullable Resource<Image> dyePowderMagenta();

        @Nullable Resource<Image> dyePowderOrange();

        @Nullable Resource<Image> dyePowderPink();

        @Nullable Resource<Image> dyePowderPurple();

        @Nullable Resource<Image> dyePowderRed();

        @Nullable Resource<Image> dyePowderSilver();

        @Nullable Resource<Image> dyePowderWhite();

        @Nullable Resource<Image> dyePowderYellow();

        @Nullable Resource<Image> egg();

        @Nullable Resource<Image> elytra();

        @Nullable Resource<Image> emerald();

        @Nullable Resource<Image> emptyArmorSlotBoots();

        @Nullable Resource<Image> emptyArmorSlotChestplate();

        @Nullable Resource<Image> emptyArmorSlotHelmet();

        @Nullable Resource<Image> emptyArmorSlotLeggings();

        @Nullable Resource<Image> emptyArmorSlotShield();

        @Nullable Resource<Image> endCrystal();

        @Nullable Resource<Image> enderEye();

        @Nullable Resource<Image> enderPearl();

        @Nullable Resource<Image> experienceBottle();

        @Nullable Resource<Image> feather();

        @Nullable Resource<Image> fireball();

        @Nullable Resource<Image> fireworks();

        @Nullable Resource<Image> fireworksCharge();

        @Nullable Resource<Image> fireworksChargeOverlay();

        @Nullable Resource<Image> fishClownfishRaw();

        @Nullable Resource<Image> fishCodCooked();

        @Nullable Resource<Image> fishCodRaw();

        @Nullable Resource<Image> fishPufferfishRaw();

        @Nullable Resource<Image> fishSalmonCooked();

        @Nullable Resource<Image> fishSalmonRaw();

        @Nullable Resource<Image> fishingRodCast();

        @Nullable Resource<Image> fishingRodUncast();

        @Nullable Resource<Image> flint();

        @Nullable Resource<Image> flintAndSteel();

        @Nullable Resource<Image> flowerPot();

        @Nullable Resource<Image> ghastTear();

        @Nullable Resource<Image> glowstoneDust();

        @Nullable Resource<Image> goldAxe();

        @Nullable Resource<Image> goldBoots();

        @Nullable Resource<Image> goldChestplate();

        @Nullable Resource<Image> goldHelmet();

        @Nullable Resource<Image> goldHoe();

        @Nullable Resource<Image> goldHorseArmor();

        @Nullable Resource<Image> goldIngot();

        @Nullable Resource<Image> goldLeggings();

        @Nullable Resource<Image> goldNugget();

        @Nullable Resource<Image> goldPickaxe();

        @Nullable Resource<Image> goldShovel();

        @Nullable Resource<Image> goldSword();

        @Nullable Resource<Image> gunpowder();

        @Nullable Resource<Image> hopper();

        @Nullable Resource<Image> ironAxe();

        @Nullable Resource<Image> ironBoots();

        @Nullable Resource<Image> ironChestplate();

        @Nullable Resource<Image> ironHelmet();

        @Nullable Resource<Image> ironHoe();

        @Nullable Resource<Image> ironHorseArmor();

        @Nullable Resource<Image> ironIngot();

        @Nullable Resource<Image> ironLeggings();

        @Nullable Resource<Image> ironPickaxe();

        @Nullable Resource<Image> ironShovel();

        @Nullable Resource<Image> ironSword();

        @Nullable Resource<Image> itemFrame();

        @Nullable Resource<Image> jungleBoat();

        @Nullable Resource<Image> lead();

        @Nullable Resource<Image> leather();

        @Nullable Resource<Image> leatherBoots();

        @Nullable Resource<Image> leatherBootsOverlay();

        @Nullable Resource<Image> leatherChestplate();

        @Nullable Resource<Image> leatherChestplateOverlay();

        @Nullable Resource<Image> leatherHelmet();

        @Nullable Resource<Image> leatherHelmetOverlay();

        @Nullable Resource<Image> leatherLeggings();

        @Nullable Resource<Image> leatherLeggingsOverlay();

        @Nullable Resource<Image> magmaCream();

        @Nullable Resource<Image> mapEmpty();

        @Nullable Resource<Image> mapFilled();

        @Nullable Resource<Image> melon();

        @Nullable Resource<Image> melonSpeckled();

        @Nullable Resource<Image> minecartChest();

        @Nullable Resource<Image> minecartCommandBlock();

        @Nullable Resource<Image> minecartFurnace();

        @Nullable Resource<Image> minecartHopper();

        @Nullable Resource<Image> minecartNormal();

        @Nullable Resource<Image> minecartTnt();

        @Nullable Resource<Image> mushroomStew();

        @Nullable Resource<Image> muttonCooked();

        @Nullable Resource<Image> muttonRaw();

        @Nullable Resource<Image> nameTag();

        @Nullable Resource<Image> netherStar();

        @Nullable Resource<Image> netherWart();

        @Nullable Resource<Image> netherbrick();

        @Nullable Resource<Image> oakBoat();

        @Nullable Resource<Image> painting();

        @Nullable Resource<Image> paper();

        @Nullable Resource<Image> porkchopCooked();

        @Nullable Resource<Image> porkchopRaw();

        @Nullable Resource<Image> potato();

        @Nullable Resource<Image> potatoBaked();

        @Nullable Resource<Image> potatoPoisonous();

        @Nullable Resource<Image> potionBottleDrinkable();

        @Nullable Resource<Image> potionBottleEmpty();

        @Nullable Resource<Image> potionBottleLingering();

        @Nullable Resource<Image> potionBottleSplash();

        @Nullable Resource<Image> potionOverlay();

        @Nullable Resource<Image> prismarineCrystals();

        @Nullable Resource<Image> prismarineShard();

        @Nullable Resource<Image> pumpkinPie();

        @Nullable Resource<Image> quartz();

        @Nullable Resource<Image> rabbitCooked();

        @Nullable Resource<Image> rabbitFoot();

        @Nullable Resource<Image> rabbitHide();

        @Nullable Resource<Image> rabbitRaw();

        @Nullable Resource<Image> rabbitStew();

        @Nullable Resource<Image> record11();

        @Nullable Resource<Image> record13();

        @Nullable Resource<Image> recordBlocks();

        @Nullable Resource<Image> recordCat();

        @Nullable Resource<Image> recordChirp();

        @Nullable Resource<Image> recordFar();

        @Nullable Resource<Image> recordMall();

        @Nullable Resource<Image> recordMellohi();

        @Nullable Resource<Image> recordStal();

        @Nullable Resource<Image> recordStrad();

        @Nullable Resource<Image> recordWait();

        @Nullable Resource<Image> recordWard();

        @Nullable Resource<Image> redstoneDust();

        @Nullable Resource<Image> reeds();

        @Nullable Resource<Image> repeater();

        @Nullable Resource<Image> rottenFlesh();

        @Nullable Resource<Image> ruby();

        @Nullable Resource<Image> saddle();

        @Nullable Resource<Image> seedsMelon();

        @Nullable Resource<Image> seedsPumpkin();

        @Nullable Resource<Image> seedsWheat();

        @Nullable Resource<Image> shears();

        @Nullable Resource<Image> sign();

        @Nullable Resource<Image> slimeball();

        @Nullable Resource<Image> snowball();

        @Nullable Resource<Image> spawnEgg();

        @Nullable Resource<Image> spawnEggOverlay();

        @Nullable Resource<Image> spectralArrow();

        @Nullable Resource<Image> spiderEye();

        @Nullable Resource<Image> spiderEyeFermented();

        @Nullable Resource<Image> spruceBoat();

        @Nullable Resource<Image> stick();

        @Nullable Resource<Image> stoneAxe();

        @Nullable Resource<Image> stoneHoe();

        @Nullable Resource<Image> stonePickaxe();

        @Nullable Resource<Image> stoneShovel();

        @Nullable Resource<Image> stoneSword();

        @Nullable Resource<Image> string();

        @Nullable Resource<Image> sugar();

        @Nullable Resource<Image> tippedArrowBase();

        @Nullable Resource<Image> tippedArrowHead();

        @Nullable Resource<Image> wheat();

        @Nullable Resource<Image> woodAxe();

        @Nullable Resource<Image> woodHoe();

        @Nullable Resource<Image> woodPickaxe();

        @Nullable Resource<Image> woodShovel();

        @Nullable Resource<Image> woodSword();

        @Nullable Resource<Image> woodenArmorstand();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock {

        @Nullable Resource<Model> acaciaBark();

        @Nullable Resource<Model> acaciaDoorBottom();

        @Nullable Resource<Model> acaciaDoorBottomRh();

        @Nullable Resource<Model> acaciaDoorTop();

        @Nullable Resource<Model> acaciaDoorTopRh();

        @Nullable Resource<Model> acaciaFenceGateClosed();

        @Nullable Resource<Model> acaciaFenceGateOpen();

        @Nullable Resource<Model> acaciaFenceInventory();

        @Nullable Resource<Model> acaciaFencePost();

        @Nullable Resource<Model> acaciaFenceSide();

        @Nullable Resource<Model> acaciaInnerStairs();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaOuterStairs();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> acaciaWallGateClosed();

        @Nullable Resource<Model> acaciaWallGateOpen();

        @Nullable Resource<Model> activatorRailActiveFlat();

        @Nullable Resource<Model> activatorRailActiveRaisedNe();

        @Nullable Resource<Model> activatorRailActiveRaisedSw();

        @Nullable Resource<Model> activatorRailFlat();

        @Nullable Resource<Model> activatorRailRaisedNe();

        @Nullable Resource<Model> activatorRailRaisedSw();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSmooth();

        @Nullable Resource<Model> anvil();

        @Nullable Resource<Model> anvilSlightlyDamaged();

        @Nullable Resource<Model> anvilUndamaged();

        @Nullable Resource<Model> anvilVeryDamaged();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bedFoot();

        @Nullable Resource<Model> bedHead();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> bedrockMirrored();

        @Nullable Resource<Model> beetrootsStage0();

        @Nullable Resource<Model> beetrootsStage1();

        @Nullable Resource<Model> beetrootsStage2();

        @Nullable Resource<Model> beetrootsStage3();

        @Nullable Resource<Model> birchBark();

        @Nullable Resource<Model> birchDoorBottom();

        @Nullable Resource<Model> birchDoorBottomRh();

        @Nullable Resource<Model> birchDoorTop();

        @Nullable Resource<Model> birchDoorTopRh();

        @Nullable Resource<Model> birchFenceGateClosed();

        @Nullable Resource<Model> birchFenceGateOpen();

        @Nullable Resource<Model> birchFenceInventory();

        @Nullable Resource<Model> birchFencePost();

        @Nullable Resource<Model> birchFenceSide();

        @Nullable Resource<Model> birchInnerStairs();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchOuterStairs();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> birchWallGateClosed();

        @Nullable Resource<Model> birchWallGateOpen();

        @Nullable Resource<Model> blackStainedGlassPaneNoside();

        @Nullable Resource<Model> blackStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blackStainedGlassPanePost();

        @Nullable Resource<Model> blackStainedGlassPaneSide();

        @Nullable Resource<Model> blackStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> block();

        @Nullable Resource<Model> blueStainedGlassPaneNoside();

        @Nullable Resource<Model> blueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> blueStainedGlassPanePost();

        @Nullable Resource<Model> blueStainedGlassPaneSide();

        @Nullable Resource<Model> blueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brewingStandBottle0();

        @Nullable Resource<Model> brewingStandBottle1();

        @Nullable Resource<Model> brewingStandBottle2();

        @Nullable Resource<Model> brewingStandEmpty0();

        @Nullable Resource<Model> brewingStandEmpty1();

        @Nullable Resource<Model> brewingStandEmpty2();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickInnerStairs();

        @Nullable Resource<Model> brickOuterStairs();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlockC();

        @Nullable Resource<Model> brownMushroomBlockCapAll();

        @Nullable Resource<Model> brownMushroomBlockE();

        @Nullable Resource<Model> brownMushroomBlockInsideAll();

        @Nullable Resource<Model> brownMushroomBlockN();

        @Nullable Resource<Model> brownMushroomBlockNe();

        @Nullable Resource<Model> brownMushroomBlockNw();

        @Nullable Resource<Model> brownMushroomBlockS();

        @Nullable Resource<Model> brownMushroomBlockSe();

        @Nullable Resource<Model> brownMushroomBlockStem();

        @Nullable Resource<Model> brownMushroomBlockStemAll();

        @Nullable Resource<Model> brownMushroomBlockSw();

        @Nullable Resource<Model> brownMushroomBlockW();

        @Nullable Resource<Model> brownStainedGlassPaneNoside();

        @Nullable Resource<Model> brownStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> brownStainedGlassPanePost();

        @Nullable Resource<Model> brownStainedGlassPaneSide();

        @Nullable Resource<Model> brownStainedGlassPaneSideAlt();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> button();

        @Nullable Resource<Model> buttonInventory();

        @Nullable Resource<Model> buttonPressed();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cakeSlice1();

        @Nullable Resource<Model> cakeSlice2();

        @Nullable Resource<Model> cakeSlice3();

        @Nullable Resource<Model> cakeSlice4();

        @Nullable Resource<Model> cakeSlice5();

        @Nullable Resource<Model> cakeSlice6();

        @Nullable Resource<Model> cakeUneaten();

        @Nullable Resource<Model> carpet();

        @Nullable Resource<Model> carpetBlack();

        @Nullable Resource<Model> carpetBlue();

        @Nullable Resource<Model> carpetBrown();

        @Nullable Resource<Model> carpetCyan();

        @Nullable Resource<Model> carpetGray();

        @Nullable Resource<Model> carpetGreen();

        @Nullable Resource<Model> carpetLightBlue();

        @Nullable Resource<Model> carpetLime();

        @Nullable Resource<Model> carpetMagenta();

        @Nullable Resource<Model> carpetOrange();

        @Nullable Resource<Model> carpetPink();

        @Nullable Resource<Model> carpetPurple();

        @Nullable Resource<Model> carpetRed();

        @Nullable Resource<Model> carpetSilver();

        @Nullable Resource<Model> carpetWhite();

        @Nullable Resource<Model> carpetYellow();

        @Nullable Resource<Model> carrotsStage0();

        @Nullable Resource<Model> carrotsStage1();

        @Nullable Resource<Model> carrotsStage2();

        @Nullable Resource<Model> carrotsStage3();

        @Nullable Resource<Model> cauldronEmpty();

        @Nullable Resource<Model> cauldronLevel1();

        @Nullable Resource<Model> cauldronLevel2();

        @Nullable Resource<Model> cauldronLevel3();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainCommandBlockConditional();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFlowerDead();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> chorusPlantNoside();

        @Nullable Resource<Model> chorusPlantNoside1();

        @Nullable Resource<Model> chorusPlantNoside2();

        @Nullable Resource<Model> chorusPlantNoside3();

        @Nullable Resource<Model> chorusPlantSide();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneWallInventory();

        @Nullable Resource<Model> cobblestoneWallMossyInventory();

        @Nullable Resource<Model> cobblestoneWallNe();

        @Nullable Resource<Model> cobblestoneWallNs();

        @Nullable Resource<Model> cobblestoneWallNsAbove();

        @Nullable Resource<Model> cobblestoneWallNse();

        @Nullable Resource<Model> cobblestoneWallNsew();

        @Nullable Resource<Model> cobblestoneWallPost();

        @Nullable Resource<Model> cobblestoneWallSide();

        @Nullable Resource<Model> cocoaAge0S();

        @Nullable Resource<Model> cocoaAge1S();

        @Nullable Resource<Model> cocoaAge2S();

        @Nullable Resource<Model> columnSide();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockConditional();

        @Nullable Resource<Model> comparatorLit();

        @Nullable Resource<Model> comparatorLitSubtract();

        @Nullable Resource<Model> comparatorUnlit();

        @Nullable Resource<Model> comparatorUnlitSubtract();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> crop();

        @Nullable Resource<Model> cross();

        @Nullable Resource<Model> cube();

        @Nullable Resource<Model> cubeAll();

        @Nullable Resource<Model> cubeBottomTop();

        @Nullable Resource<Model> cubeColumn();

        @Nullable Resource<Model> cubeDirectional();

        @Nullable Resource<Model> cubeMirrored();

        @Nullable Resource<Model> cubeMirroredAll();

        @Nullable Resource<Model> cubeTop();

        @Nullable Resource<Model> cyanStainedGlassPaneNoside();

        @Nullable Resource<Model> cyanStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> cyanStainedGlassPanePost();

        @Nullable Resource<Model> cyanStainedGlassPaneSide();

        @Nullable Resource<Model> cyanStainedGlassPaneSideAlt();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> daisy();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakBark();

        @Nullable Resource<Model> darkOakDoorBottom();

        @Nullable Resource<Model> darkOakDoorBottomRh();

        @Nullable Resource<Model> darkOakDoorTop();

        @Nullable Resource<Model> darkOakDoorTopRh();

        @Nullable Resource<Model> darkOakFenceGateClosed();

        @Nullable Resource<Model> darkOakFenceGateOpen();

        @Nullable Resource<Model> darkOakFenceInventory();

        @Nullable Resource<Model> darkOakFencePost();

        @Nullable Resource<Model> darkOakFenceSide();

        @Nullable Resource<Model> darkOakInnerStairs();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakOuterStairs();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkOakWallGateClosed();

        @Nullable Resource<Model> darkOakWallGateOpen();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> daylightDetectorInverted();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> detectorRailFlat();

        @Nullable Resource<Model> detectorRailPoweredFlat();

        @Nullable Resource<Model> detectorRailPoweredRaisedNe();

        @Nullable Resource<Model> detectorRailPoweredRaisedSw();

        @Nullable Resource<Model> detectorRailRaisedNe();

        @Nullable Resource<Model> detectorRailRaisedSw();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSmooth();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> dispenserVertical();

        @Nullable Resource<Model> doorBottom();

        @Nullable Resource<Model> doorBottomRh();

        @Nullable Resource<Model> doorTop();

        @Nullable Resource<Model> doorTopRh();

        @Nullable Resource<Model> doubleFernBottom();

        @Nullable Resource<Model> doubleFernTop();

        @Nullable Resource<Model> doubleGrassBottom();

        @Nullable Resource<Model> doubleGrassTop();

        @Nullable Resource<Model> doublePaeoniaBottom();

        @Nullable Resource<Model> doublePaeoniaTop();

        @Nullable Resource<Model> doubleRoseBottom();

        @Nullable Resource<Model> doubleRoseTop();

        @Nullable Resource<Model> doubleStone();

        @Nullable Resource<Model> doubleStoneTop();

        @Nullable Resource<Model> doubleSunflowerBottom();

        @Nullable Resource<Model> doubleSunflowerTop();

        @Nullable Resource<Model> doubleSyringaBottom();

        @Nullable Resource<Model> doubleSyringaTop();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dropperVertical();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantingTableBase();

        @Nullable Resource<Model> endBricks();

        @Nullable Resource<Model> endPortalFrameEmpty();

        @Nullable Resource<Model> endPortalFrameFilled();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> farmlandDry();

        @Nullable Resource<Model> farmlandMoist();

        @Nullable Resource<Model> fenceGateClosed();

        @Nullable Resource<Model> fenceGateOpen();

        @Nullable Resource<Model> fenceInventory();

        @Nullable Resource<Model> fencePost();

        @Nullable Resource<Model> fenceSide();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> fireFloor();

        @Nullable Resource<Model> fireFloor0();

        @Nullable Resource<Model> fireFloor1();

        @Nullable Resource<Model> fireSide();

        @Nullable Resource<Model> fireSide0();

        @Nullable Resource<Model> fireSide1();

        @Nullable Resource<Model> fireSideAlt();

        @Nullable Resource<Model> fireSideAlt0();

        @Nullable Resource<Model> fireSideAlt1();

        @Nullable Resource<Model> fireUp();

        @Nullable Resource<Model> fireUp0();

        @Nullable Resource<Model> fireUp1();

        @Nullable Resource<Model> fireUpAlt();

        @Nullable Resource<Model> fireUpAlt0();

        @Nullable Resource<Model> fireUpAlt1();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> flowerPotAcacia();

        @Nullable Resource<Model> flowerPotAllium();

        @Nullable Resource<Model> flowerPotBirch();

        @Nullable Resource<Model> flowerPotCactus();

        @Nullable Resource<Model> flowerPotCross();

        @Nullable Resource<Model> flowerPotDaisy();

        @Nullable Resource<Model> flowerPotDandelion();

        @Nullable Resource<Model> flowerPotDarkOak();

        @Nullable Resource<Model> flowerPotDeadBush();

        @Nullable Resource<Model> flowerPotFern();

        @Nullable Resource<Model> flowerPotHoustonia();

        @Nullable Resource<Model> flowerPotJungle();

        @Nullable Resource<Model> flowerPotMushroomBrown();

        @Nullable Resource<Model> flowerPotMushroomRed();

        @Nullable Resource<Model> flowerPotOak();

        @Nullable Resource<Model> flowerPotOrchid();

        @Nullable Resource<Model> flowerPotRose();

        @Nullable Resource<Model> flowerPotSpruce();

        @Nullable Resource<Model> flowerPotTulipOrange();

        @Nullable Resource<Model> flowerPotTulipPink();

        @Nullable Resource<Model> flowerPotTulipRed();

        @Nullable Resource<Model> flowerPotTulipWhite();

        @Nullable Resource<Model> frostedIce0();

        @Nullable Resource<Model> frostedIce1();

        @Nullable Resource<Model> frostedIce2();

        @Nullable Resource<Model> frostedIce3();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBlack();

        @Nullable Resource<Model> glassBlue();

        @Nullable Resource<Model> glassBrown();

        @Nullable Resource<Model> glassCyan();

        @Nullable Resource<Model> glassGray();

        @Nullable Resource<Model> glassGreen();

        @Nullable Resource<Model> glassLightBlue();

        @Nullable Resource<Model> glassLime();

        @Nullable Resource<Model> glassMagenta();

        @Nullable Resource<Model> glassOrange();

        @Nullable Resource<Model> glassPaneNoside();

        @Nullable Resource<Model> glassPaneNosideAlt();

        @Nullable Resource<Model> glassPanePost();

        @Nullable Resource<Model> glassPaneSide();

        @Nullable Resource<Model> glassPaneSideAlt();

        @Nullable Resource<Model> glassPink();

        @Nullable Resource<Model> glassPurple();

        @Nullable Resource<Model> glassRed();

        @Nullable Resource<Model> glassSilver();

        @Nullable Resource<Model> glassWhite();

        @Nullable Resource<Model> glassYellow();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenRailActiveFlat();

        @Nullable Resource<Model> goldenRailActiveRaisedNe();

        @Nullable Resource<Model> goldenRailActiveRaisedSw();

        @Nullable Resource<Model> goldenRailFlat();

        @Nullable Resource<Model> goldenRailRaisedNe();

        @Nullable Resource<Model> goldenRailRaisedSw();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSmooth();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassNormal();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> grassSnowed();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayStainedGlassPaneNoside();

        @Nullable Resource<Model> grayStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> grayStainedGlassPanePost();

        @Nullable Resource<Model> grayStainedGlassPaneSide();

        @Nullable Resource<Model> grayStainedGlassPaneSideAlt();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenStainedGlassPaneNoside();

        @Nullable Resource<Model> greenStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> greenStainedGlassPanePost();

        @Nullable Resource<Model> greenStainedGlassPaneSide();

        @Nullable Resource<Model> greenStainedGlassPaneSideAlt();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> halfSlab();

        @Nullable Resource<Model> halfSlabAcacia();

        @Nullable Resource<Model> halfSlabBirch();

        @Nullable Resource<Model> halfSlabBrick();

        @Nullable Resource<Model> halfSlabCobblestone();

        @Nullable Resource<Model> halfSlabDarkOak();

        @Nullable Resource<Model> halfSlabJungle();

        @Nullable Resource<Model> halfSlabNetherBrick();

        @Nullable Resource<Model> halfSlabOak();

        @Nullable Resource<Model> halfSlabPurpur();

        @Nullable Resource<Model> halfSlabQuartz();

        @Nullable Resource<Model> halfSlabRedSandstone();

        @Nullable Resource<Model> halfSlabSandstone();

        @Nullable Resource<Model> halfSlabSpruce();

        @Nullable Resource<Model> halfSlabStone();

        @Nullable Resource<Model> halfSlabStoneBrick();

        @Nullable Resource<Model> hardenedClay();

        @Nullable Resource<Model> hardenedClayBlack();

        @Nullable Resource<Model> hardenedClayBlue();

        @Nullable Resource<Model> hardenedClayBrown();

        @Nullable Resource<Model> hardenedClayCyan();

        @Nullable Resource<Model> hardenedClayGray();

        @Nullable Resource<Model> hardenedClayGreen();

        @Nullable Resource<Model> hardenedClayLightBlue();

        @Nullable Resource<Model> hardenedClayLime();

        @Nullable Resource<Model> hardenedClayMagenta();

        @Nullable Resource<Model> hardenedClayOrange();

        @Nullable Resource<Model> hardenedClayPink();

        @Nullable Resource<Model> hardenedClayPurple();

        @Nullable Resource<Model> hardenedClayRed();

        @Nullable Resource<Model> hardenedClaySilver();

        @Nullable Resource<Model> hardenedClayWhite();

        @Nullable Resource<Model> hardenedClayYellow();

        @Nullable Resource<Model> hay();

        @Nullable Resource<Model> heavyPressurePlateDown();

        @Nullable Resource<Model> heavyPressurePlateUp();

        @Nullable Resource<Model> hopperDown();

        @Nullable Resource<Model> hopperSide();

        @Nullable Resource<Model> houstonia();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> innerStairs();

        @Nullable Resource<Model> ironBarsCap();

        @Nullable Resource<Model> ironBarsCapAlt();

        @Nullable Resource<Model> ironBarsPost();

        @Nullable Resource<Model> ironBarsPostEnds();

        @Nullable Resource<Model> ironBarsSide();

        @Nullable Resource<Model> ironBarsSideAlt();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironDoorBottom();

        @Nullable Resource<Model> ironDoorBottomRh();

        @Nullable Resource<Model> ironDoorTop();

        @Nullable Resource<Model> ironDoorTopRh();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironTrapdoorBottom();

        @Nullable Resource<Model> ironTrapdoorOpen();

        @Nullable Resource<Model> ironTrapdoorTop();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> itemFrameMap();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBark();

        @Nullable Resource<Model> jungleDoorBottom();

        @Nullable Resource<Model> jungleDoorBottomRh();

        @Nullable Resource<Model> jungleDoorTop();

        @Nullable Resource<Model> jungleDoorTopRh();

        @Nullable Resource<Model> jungleFenceGateClosed();

        @Nullable Resource<Model> jungleFenceGateOpen();

        @Nullable Resource<Model> jungleFenceInventory();

        @Nullable Resource<Model> jungleFencePost();

        @Nullable Resource<Model> jungleFenceSide();

        @Nullable Resource<Model> jungleInnerStairs();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleOuterStairs();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> jungleWallGateClosed();

        @Nullable Resource<Model> jungleWallGateOpen();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> leaves();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> leverOff();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNoside();

        @Nullable Resource<Model> lightBlueStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> lightBlueStainedGlassPanePost();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSide();

        @Nullable Resource<Model> lightBlueStainedGlassPaneSideAlt();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightPressurePlateDown();

        @Nullable Resource<Model> lightPressurePlateUp();

        @Nullable Resource<Model> limeStainedGlassPaneNoside();

        @Nullable Resource<Model> limeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> limeStainedGlassPanePost();

        @Nullable Resource<Model> limeStainedGlassPaneSide();

        @Nullable Resource<Model> limeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litFurnace();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> litRedstoneLamp();

        @Nullable Resource<Model> litRedstoneOre();

        @Nullable Resource<Model> litRedstoneTorch();

        @Nullable Resource<Model> litRedstoneTorchWall();

        @Nullable Resource<Model> magentaStainedGlassPaneNoside();

        @Nullable Resource<Model> magentaStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> magentaStainedGlassPanePost();

        @Nullable Resource<Model> magentaStainedGlassPaneSide();

        @Nullable Resource<Model> magentaStainedGlassPaneSideAlt();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonStemFruit();

        @Nullable Resource<Model> melonStemGrowth0();

        @Nullable Resource<Model> melonStemGrowth1();

        @Nullable Resource<Model> melonStemGrowth2();

        @Nullable Resource<Model> melonStemGrowth3();

        @Nullable Resource<Model> melonStemGrowth4();

        @Nullable Resource<Model> melonStemGrowth5();

        @Nullable Resource<Model> melonStemGrowth6();

        @Nullable Resource<Model> melonStemGrowth7();

        @Nullable Resource<Model> mobSpawnerCage();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWallPost();

        @Nullable Resource<Model> mossyCobblestoneWallSide();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFenceInventory();

        @Nullable Resource<Model> netherBrickFencePost();

        @Nullable Resource<Model> netherBrickFenceSide();

        @Nullable Resource<Model> netherBrickInnerStairs();

        @Nullable Resource<Model> netherBrickOuterStairs();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherWartStage0();

        @Nullable Resource<Model> netherWartStage1();

        @Nullable Resource<Model> netherWartStage2();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> normalRailCurved();

        @Nullable Resource<Model> normalRailFlat();

        @Nullable Resource<Model> normalRailRaisedNe();

        @Nullable Resource<Model> normalRailRaisedSw();

        @Nullable Resource<Model> normalTorch();

        @Nullable Resource<Model> normalTorchWall();

        @Nullable Resource<Model> noteblock();

        @Nullable Resource<Model> oakBark();

        @Nullable Resource<Model> oakFenceGateClosed();

        @Nullable Resource<Model> oakFenceGateOpen();

        @Nullable Resource<Model> oakFenceInventory();

        @Nullable Resource<Model> oakFencePost();

        @Nullable Resource<Model> oakFenceSide();

        @Nullable Resource<Model> oakInnerStairs();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakOuterStairs();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> oakWallGateClosed();

        @Nullable Resource<Model> oakWallGateOpen();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> orangeStainedGlassPaneNoside();

        @Nullable Resource<Model> orangeStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> orangeStainedGlassPanePost();

        @Nullable Resource<Model> orangeStainedGlassPaneSide();

        @Nullable Resource<Model> orangeStainedGlassPaneSideAlt();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> orchid();

        @Nullable Resource<Model> orientable();

        @Nullable Resource<Model> orientableVertical();

        @Nullable Resource<Model> outerStairs();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> paneNoside();

        @Nullable Resource<Model> paneNosideAlt();

        @Nullable Resource<Model> panePost();

        @Nullable Resource<Model> paneSide();

        @Nullable Resource<Model> paneSideAlt();

        @Nullable Resource<Model> pinkStainedGlassPaneNoside();

        @Nullable Resource<Model> pinkStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> pinkStainedGlassPanePost();

        @Nullable Resource<Model> pinkStainedGlassPaneSide();

        @Nullable Resource<Model> pinkStainedGlassPaneSideAlt();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> pistonExtended();

        @Nullable Resource<Model> pistonExtendedNormal();

        @Nullable Resource<Model> pistonHead();

        @Nullable Resource<Model> pistonHeadNormal();

        @Nullable Resource<Model> pistonHeadShort();

        @Nullable Resource<Model> pistonHeadShortNormal();

        @Nullable Resource<Model> pistonHeadShortSticky();

        @Nullable Resource<Model> pistonHeadSticky();

        @Nullable Resource<Model> pistonInventoryNormal();

        @Nullable Resource<Model> pistonInventorySticky();

        @Nullable Resource<Model> pistonNormal();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> portalEw();

        @Nullable Resource<Model> portalNs();

        @Nullable Resource<Model> potatoesStage0();

        @Nullable Resource<Model> potatoesStage1();

        @Nullable Resource<Model> potatoesStage2();

        @Nullable Resource<Model> potatoesStage3();

        @Nullable Resource<Model> pressurePlateDown();

        @Nullable Resource<Model> pressurePlateUp();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineDark();

        @Nullable Resource<Model> prismarineRough();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinStemFruit();

        @Nullable Resource<Model> pumpkinStemGrowth0();

        @Nullable Resource<Model> pumpkinStemGrowth1();

        @Nullable Resource<Model> pumpkinStemGrowth2();

        @Nullable Resource<Model> pumpkinStemGrowth3();

        @Nullable Resource<Model> pumpkinStemGrowth4();

        @Nullable Resource<Model> pumpkinStemGrowth5();

        @Nullable Resource<Model> pumpkinStemGrowth6();

        @Nullable Resource<Model> pumpkinStemGrowth7();

        @Nullable Resource<Model> purpleStainedGlassPaneNoside();

        @Nullable Resource<Model> purpleStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> purpleStainedGlassPanePost();

        @Nullable Resource<Model> purpleStainedGlassPaneSide();

        @Nullable Resource<Model> purpleStainedGlassPaneSideAlt();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurInnerStairs();

        @Nullable Resource<Model> purpurOuterStairs();

        @Nullable Resource<Model> purpurPillarTop();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> quartzChiseled();

        @Nullable Resource<Model> quartzInnerStairs();

        @Nullable Resource<Model> quartzLines();

        @Nullable Resource<Model> quartzNormal();

        @Nullable Resource<Model> quartzOre();

        @Nullable Resource<Model> quartzOuterStairs();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> quartzTop();

        @Nullable Resource<Model> railCurved();

        @Nullable Resource<Model> railFlat();

        @Nullable Resource<Model> railRaisedNe();

        @Nullable Resource<Model> railRaisedSw();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlockC();

        @Nullable Resource<Model> redMushroomBlockCapAll();

        @Nullable Resource<Model> redMushroomBlockE();

        @Nullable Resource<Model> redMushroomBlockInsideAll();

        @Nullable Resource<Model> redMushroomBlockN();

        @Nullable Resource<Model> redMushroomBlockNe();

        @Nullable Resource<Model> redMushroomBlockNw();

        @Nullable Resource<Model> redMushroomBlockS();

        @Nullable Resource<Model> redMushroomBlockSe();

        @Nullable Resource<Model> redMushroomBlockStem();

        @Nullable Resource<Model> redMushroomBlockStemAll();

        @Nullable Resource<Model> redMushroomBlockSw();

        @Nullable Resource<Model> redMushroomBlockW();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstoneAll();

        @Nullable Resource<Model> redSandstoneChiseled();

        @Nullable Resource<Model> redSandstoneInnerStairs();

        @Nullable Resource<Model> redSandstoneNormal();

        @Nullable Resource<Model> redSandstoneOuterStairs();

        @Nullable Resource<Model> redSandstoneSmooth();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redStainedGlassPaneNoside();

        @Nullable Resource<Model> redStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> redStainedGlassPanePost();

        @Nullable Resource<Model> redStainedGlassPaneSide();

        @Nullable Resource<Model> redStainedGlassPaneSideAlt();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneDot();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneSide();

        @Nullable Resource<Model> redstoneSide0();

        @Nullable Resource<Model> redstoneSide1();

        @Nullable Resource<Model> redstoneSideAlt();

        @Nullable Resource<Model> redstoneSideAlt0();

        @Nullable Resource<Model> redstoneSideAlt1();

        @Nullable Resource<Model> redstoneUp();

        @Nullable Resource<Model> reeds();

        @Nullable Resource<Model> repeater1tick();

        @Nullable Resource<Model> repeater2tick();

        @Nullable Resource<Model> repeater3tick();

        @Nullable Resource<Model> repeater4tick();

        @Nullable Resource<Model> repeaterLocked1tick();

        @Nullable Resource<Model> repeaterLocked2tick();

        @Nullable Resource<Model> repeaterLocked3tick();

        @Nullable Resource<Model> repeaterLocked4tick();

        @Nullable Resource<Model> repeaterOn1tick();

        @Nullable Resource<Model> repeaterOn2tick();

        @Nullable Resource<Model> repeaterOn3tick();

        @Nullable Resource<Model> repeaterOn4tick();

        @Nullable Resource<Model> repeaterOnLocked1tick();

        @Nullable Resource<Model> repeaterOnLocked2tick();

        @Nullable Resource<Model> repeaterOnLocked3tick();

        @Nullable Resource<Model> repeaterOnLocked4tick();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> repeatingCommandBlockConditional();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstoneAll();

        @Nullable Resource<Model> sandstoneChiseled();

        @Nullable Resource<Model> sandstoneInnerStairs();

        @Nullable Resource<Model> sandstoneNormal();

        @Nullable Resource<Model> sandstoneOuterStairs();

        @Nullable Resource<Model> sandstoneSmooth();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> silverStainedGlassPaneNoside();

        @Nullable Resource<Model> silverStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> silverStainedGlassPanePost();

        @Nullable Resource<Model> silverStainedGlassPaneSide();

        @Nullable Resource<Model> silverStainedGlassPaneSideAlt();

        @Nullable Resource<Model> silverWool();

        @Nullable Resource<Model> slime();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowHeight10();

        @Nullable Resource<Model> snowHeight12();

        @Nullable Resource<Model> snowHeight14();

        @Nullable Resource<Model> snowHeight2();

        @Nullable Resource<Model> snowHeight4();

        @Nullable Resource<Model> snowHeight6();

        @Nullable Resource<Model> snowHeight8();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spongeWet();

        @Nullable Resource<Model> spruceBark();

        @Nullable Resource<Model> spruceDoorBottom();

        @Nullable Resource<Model> spruceDoorBottomRh();

        @Nullable Resource<Model> spruceDoorTop();

        @Nullable Resource<Model> spruceDoorTopRh();

        @Nullable Resource<Model> spruceFenceGateClosed();

        @Nullable Resource<Model> spruceFenceGateOpen();

        @Nullable Resource<Model> spruceFenceInventory();

        @Nullable Resource<Model> spruceFencePost();

        @Nullable Resource<Model> spruceFenceSide();

        @Nullable Resource<Model> spruceInnerStairs();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceOuterStairs();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> spruceWallGateClosed();

        @Nullable Resource<Model> spruceWallGateOpen();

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

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneBrickInnerStairs();

        @Nullable Resource<Model> stoneBrickOuterStairs();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneButtonInventory();

        @Nullable Resource<Model> stoneButtonPressed();

        @Nullable Resource<Model> stoneInnerStairs();

        @Nullable Resource<Model> stoneMirrored();

        @Nullable Resource<Model> stoneOuterStairs();

        @Nullable Resource<Model> stonePressurePlateDown();

        @Nullable Resource<Model> stonePressurePlateUp();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stonebrickChiseled();

        @Nullable Resource<Model> stonebrickCracked();

        @Nullable Resource<Model> stonebrickMossy();

        @Nullable Resource<Model> stonebrickNormal();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> structureBlockCorner();

        @Nullable Resource<Model> structureBlockData();

        @Nullable Resource<Model> structureBlockLoad();

        @Nullable Resource<Model> structureBlockSave();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> thinBlock();

        @Nullable Resource<Model> tintedCross();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> torchWall();

        @Nullable Resource<Model> trapdoorBottom();

        @Nullable Resource<Model> trapdoorOpen();

        @Nullable Resource<Model> trapdoorTop();

        @Nullable Resource<Model> tripwireAttachedN();

        @Nullable Resource<Model> tripwireAttachedNe();

        @Nullable Resource<Model> tripwireAttachedNs();

        @Nullable Resource<Model> tripwireAttachedNse();

        @Nullable Resource<Model> tripwireAttachedNsew();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> tripwireHookAttached();

        @Nullable Resource<Model> tripwireHookAttachedPowered();

        @Nullable Resource<Model> tripwireHookPowered();

        @Nullable Resource<Model> tripwireN();

        @Nullable Resource<Model> tripwireNe();

        @Nullable Resource<Model> tripwireNs();

        @Nullable Resource<Model> tripwireNse();

        @Nullable Resource<Model> tripwireNsew();

        @Nullable Resource<Model> unlitRedstoneLamp();

        @Nullable Resource<Model> unlitRedstoneTorch();

        @Nullable Resource<Model> unlitRedstoneTorchWall();

        @Nullable Resource<Model> upperSlab();

        @Nullable Resource<Model> upperSlabAcacia();

        @Nullable Resource<Model> upperSlabBirch();

        @Nullable Resource<Model> upperSlabBrick();

        @Nullable Resource<Model> upperSlabCobblestone();

        @Nullable Resource<Model> upperSlabDarkOak();

        @Nullable Resource<Model> upperSlabJungle();

        @Nullable Resource<Model> upperSlabNetherBrick();

        @Nullable Resource<Model> upperSlabOak();

        @Nullable Resource<Model> upperSlabPurpur();

        @Nullable Resource<Model> upperSlabQuartz();

        @Nullable Resource<Model> upperSlabRedSandstone();

        @Nullable Resource<Model> upperSlabSandstone();

        @Nullable Resource<Model> upperSlabSpruce();

        @Nullable Resource<Model> upperSlabStone();

        @Nullable Resource<Model> upperSlabStoneBrick();

        @Nullable Resource<Model> vine1();

        @Nullable Resource<Model> vine1u();

        @Nullable Resource<Model> vine2();

        @Nullable Resource<Model> vine2Opposite();

        @Nullable Resource<Model> vine2u();

        @Nullable Resource<Model> vine2uOpposite();

        @Nullable Resource<Model> vine3();

        @Nullable Resource<Model> vine3u();

        @Nullable Resource<Model> vine4();

        @Nullable Resource<Model> vine4u();

        @Nullable Resource<Model> vineU();

        @Nullable Resource<Model> wallGateClosed();

        @Nullable Resource<Model> wallGateOpen();

        @Nullable Resource<Model> wallInventory();

        @Nullable Resource<Model> wallPost();

        @Nullable Resource<Model> wallSide();

        @Nullable Resource<Model> waterlily();

        @Nullable Resource<Model> web();

        @Nullable Resource<Model> wheatStage0();

        @Nullable Resource<Model> wheatStage1();

        @Nullable Resource<Model> wheatStage2();

        @Nullable Resource<Model> wheatStage3();

        @Nullable Resource<Model> wheatStage4();

        @Nullable Resource<Model> wheatStage5();

        @Nullable Resource<Model> wheatStage6();

        @Nullable Resource<Model> wheatStage7();

        @Nullable Resource<Model> whiteStainedGlassPaneNoside();

        @Nullable Resource<Model> whiteStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> whiteStainedGlassPanePost();

        @Nullable Resource<Model> whiteStainedGlassPaneSide();

        @Nullable Resource<Model> whiteStainedGlassPaneSideAlt();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodenButton();

        @Nullable Resource<Model> woodenButtonInventory();

        @Nullable Resource<Model> woodenButtonPressed();

        @Nullable Resource<Model> woodenDoorBottom();

        @Nullable Resource<Model> woodenDoorBottomRh();

        @Nullable Resource<Model> woodenDoorTop();

        @Nullable Resource<Model> woodenDoorTopRh();

        @Nullable Resource<Model> woodenPressurePlateDown();

        @Nullable Resource<Model> woodenPressurePlateUp();

        @Nullable Resource<Model> woodenTrapdoorBottom();

        @Nullable Resource<Model> woodenTrapdoorOpen();

        @Nullable Resource<Model> woodenTrapdoorTop();

        @Nullable Resource<Model> yellowStainedGlassPaneNoside();

        @Nullable Resource<Model> yellowStainedGlassPaneNosideAlt();

        @Nullable Resource<Model> yellowStainedGlassPanePost();

        @Nullable Resource<Model> yellowStainedGlassPaneSide();

        @Nullable Resource<Model> yellowStainedGlassPaneSideAlt();

        @Nullable Resource<Model> yellowWool();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem {

        @Nullable Resource<Model> acaciaBoat();

        @Nullable Resource<Model> acaciaDoor();

        @Nullable Resource<Model> acaciaFence();

        @Nullable Resource<Model> acaciaFenceGate();

        @Nullable Resource<Model> acaciaLeaves();

        @Nullable Resource<Model> acaciaLog();

        @Nullable Resource<Model> acaciaPlanks();

        @Nullable Resource<Model> acaciaSapling();

        @Nullable Resource<Model> acaciaSlab();

        @Nullable Resource<Model> acaciaStairs();

        @Nullable Resource<Model> activatorRail();

        @Nullable Resource<Model> allium();

        @Nullable Resource<Model> andesite();

        @Nullable Resource<Model> andesiteSmooth();

        @Nullable Resource<Model> anvilIntact();

        @Nullable Resource<Model> anvilSlightlyDamaged();

        @Nullable Resource<Model> anvilVeryDamaged();

        @Nullable Resource<Model> apple();

        @Nullable Resource<Model> armorStand();

        @Nullable Resource<Model> arrow();

        @Nullable Resource<Model> bakedPotato();

        @Nullable Resource<Model> banner();

        @Nullable Resource<Model> barrier();

        @Nullable Resource<Model> beacon();

        @Nullable Resource<Model> bed();

        @Nullable Resource<Model> bedrock();

        @Nullable Resource<Model> beef();

        @Nullable Resource<Model> beetroot();

        @Nullable Resource<Model> beetrootSeeds();

        @Nullable Resource<Model> beetrootSoup();

        @Nullable Resource<Model> birchBoat();

        @Nullable Resource<Model> birchDoor();

        @Nullable Resource<Model> birchFence();

        @Nullable Resource<Model> birchFenceGate();

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> blackCarpet();

        @Nullable Resource<Model> blackStainedGlass();

        @Nullable Resource<Model> blackStainedGlassPane();

        @Nullable Resource<Model> blackStainedHardenedClay();

        @Nullable Resource<Model> blackWool();

        @Nullable Resource<Model> blazePowder();

        @Nullable Resource<Model> blazeRod();

        @Nullable Resource<Model> blueCarpet();

        @Nullable Resource<Model> blueOrchid();

        @Nullable Resource<Model> blueStainedGlass();

        @Nullable Resource<Model> blueStainedGlassPane();

        @Nullable Resource<Model> blueStainedHardenedClay();

        @Nullable Resource<Model> blueWool();

        @Nullable Resource<Model> bone();

        @Nullable Resource<Model> book();

        @Nullable Resource<Model> bookshelf();

        @Nullable Resource<Model> bottleDrinkable();

        @Nullable Resource<Model> bottleLingering();

        @Nullable Resource<Model> bottleSplash();

        @Nullable Resource<Model> bow();

        @Nullable Resource<Model> bowPulling0();

        @Nullable Resource<Model> bowPulling1();

        @Nullable Resource<Model> bowPulling2();

        @Nullable Resource<Model> bowl();

        @Nullable Resource<Model> bread();

        @Nullable Resource<Model> brewingStand();

        @Nullable Resource<Model> brick();

        @Nullable Resource<Model> brickBlock();

        @Nullable Resource<Model> brickSlab();

        @Nullable Resource<Model> brickStairs();

        @Nullable Resource<Model> brokenElytra();

        @Nullable Resource<Model> brownCarpet();

        @Nullable Resource<Model> brownMushroom();

        @Nullable Resource<Model> brownMushroomBlock();

        @Nullable Resource<Model> brownStainedGlass();

        @Nullable Resource<Model> brownStainedGlassPane();

        @Nullable Resource<Model> brownStainedHardenedClay();

        @Nullable Resource<Model> brownWool();

        @Nullable Resource<Model> bucket();

        @Nullable Resource<Model> cactus();

        @Nullable Resource<Model> cake();

        @Nullable Resource<Model> carrot();

        @Nullable Resource<Model> carrotOnAStick();

        @Nullable Resource<Model> cauldron();

        @Nullable Resource<Model> chainCommandBlock();

        @Nullable Resource<Model> chainmailBoots();

        @Nullable Resource<Model> chainmailChestplate();

        @Nullable Resource<Model> chainmailHelmet();

        @Nullable Resource<Model> chainmailLeggings();

        @Nullable Resource<Model> charcoal();

        @Nullable Resource<Model> chest();

        @Nullable Resource<Model> chestMinecart();

        @Nullable Resource<Model> chicken();

        @Nullable Resource<Model> chiseledBrickMonsterEgg();

        @Nullable Resource<Model> chiseledQuartzBlock();

        @Nullable Resource<Model> chiseledRedSandstone();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> chiseledStonebrick();

        @Nullable Resource<Model> chorusFlower();

        @Nullable Resource<Model> chorusFruit();

        @Nullable Resource<Model> chorusFruitPopped();

        @Nullable Resource<Model> chorusPlant();

        @Nullable Resource<Model> clay();

        @Nullable Resource<Model> clayBall();

        @Nullable Resource<Model> clock();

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

        @Nullable Resource<Model> clownfish();

        @Nullable Resource<Model> coal();

        @Nullable Resource<Model> coalBlock();

        @Nullable Resource<Model> coalOre();

        @Nullable Resource<Model> coarseDirt();

        @Nullable Resource<Model> cobblestone();

        @Nullable Resource<Model> cobblestoneMonsterEgg();

        @Nullable Resource<Model> cobblestoneSlab();

        @Nullable Resource<Model> cobblestoneWall();

        @Nullable Resource<Model> cod();

        @Nullable Resource<Model> commandBlock();

        @Nullable Resource<Model> commandBlockMinecart();

        @Nullable Resource<Model> comparator();

        @Nullable Resource<Model> compass();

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

        @Nullable Resource<Model> cookedBeef();

        @Nullable Resource<Model> cookedChicken();

        @Nullable Resource<Model> cookedCod();

        @Nullable Resource<Model> cookedMutton();

        @Nullable Resource<Model> cookedPorkchop();

        @Nullable Resource<Model> cookedRabbit();

        @Nullable Resource<Model> cookedSalmon();

        @Nullable Resource<Model> cookie();

        @Nullable Resource<Model> crackedBrickMonsterEgg();

        @Nullable Resource<Model> crackedStonebrick();

        @Nullable Resource<Model> craftingTable();

        @Nullable Resource<Model> cyanCarpet();

        @Nullable Resource<Model> cyanStainedGlass();

        @Nullable Resource<Model> cyanStainedGlassPane();

        @Nullable Resource<Model> cyanStainedHardenedClay();

        @Nullable Resource<Model> cyanWool();

        @Nullable Resource<Model> dandelion();

        @Nullable Resource<Model> darkOakBoat();

        @Nullable Resource<Model> darkOakDoor();

        @Nullable Resource<Model> darkOakFence();

        @Nullable Resource<Model> darkOakFenceGate();

        @Nullable Resource<Model> darkOakLeaves();

        @Nullable Resource<Model> darkOakLog();

        @Nullable Resource<Model> darkOakPlanks();

        @Nullable Resource<Model> darkOakSapling();

        @Nullable Resource<Model> darkOakSlab();

        @Nullable Resource<Model> darkOakStairs();

        @Nullable Resource<Model> darkPrismarine();

        @Nullable Resource<Model> daylightDetector();

        @Nullable Resource<Model> deadBush();

        @Nullable Resource<Model> detectorRail();

        @Nullable Resource<Model> diamond();

        @Nullable Resource<Model> diamondAxe();

        @Nullable Resource<Model> diamondBlock();

        @Nullable Resource<Model> diamondBoots();

        @Nullable Resource<Model> diamondChestplate();

        @Nullable Resource<Model> diamondHelmet();

        @Nullable Resource<Model> diamondHoe();

        @Nullable Resource<Model> diamondHorseArmor();

        @Nullable Resource<Model> diamondLeggings();

        @Nullable Resource<Model> diamondOre();

        @Nullable Resource<Model> diamondPickaxe();

        @Nullable Resource<Model> diamondShovel();

        @Nullable Resource<Model> diamondSword();

        @Nullable Resource<Model> diorite();

        @Nullable Resource<Model> dioriteSmooth();

        @Nullable Resource<Model> dirt();

        @Nullable Resource<Model> dispenser();

        @Nullable Resource<Model> doubleFern();

        @Nullable Resource<Model> doubleGrass();

        @Nullable Resource<Model> doubleRose();

        @Nullable Resource<Model> dragonBreath();

        @Nullable Resource<Model> dragonEgg();

        @Nullable Resource<Model> dropper();

        @Nullable Resource<Model> dyeBlack();

        @Nullable Resource<Model> dyeBlue();

        @Nullable Resource<Model> dyeBrown();

        @Nullable Resource<Model> dyeCyan();

        @Nullable Resource<Model> dyeGray();

        @Nullable Resource<Model> dyeGreen();

        @Nullable Resource<Model> dyeLightBlue();

        @Nullable Resource<Model> dyeLime();

        @Nullable Resource<Model> dyeMagenta();

        @Nullable Resource<Model> dyeOrange();

        @Nullable Resource<Model> dyePink();

        @Nullable Resource<Model> dyePurple();

        @Nullable Resource<Model> dyeRed();

        @Nullable Resource<Model> dyeSilver();

        @Nullable Resource<Model> dyeWhite();

        @Nullable Resource<Model> dyeYellow();

        @Nullable Resource<Model> egg();

        @Nullable Resource<Model> elytra();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enchantedBook();

        @Nullable Resource<Model> enchantingTable();

        @Nullable Resource<Model> endBricks();

        @Nullable Resource<Model> endCrystal();

        @Nullable Resource<Model> endPortalFrame();

        @Nullable Resource<Model> endRod();

        @Nullable Resource<Model> endStone();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> enderEye();

        @Nullable Resource<Model> enderPearl();

        @Nullable Resource<Model> experienceBottle();

        @Nullable Resource<Model> farmland();

        @Nullable Resource<Model> feather();

        @Nullable Resource<Model> fermentedSpiderEye();

        @Nullable Resource<Model> fern();

        @Nullable Resource<Model> filledMap();

        @Nullable Resource<Model> fireCharge();

        @Nullable Resource<Model> fireworkCharge();

        @Nullable Resource<Model> fireworks();

        @Nullable Resource<Model> fishingRod();

        @Nullable Resource<Model> fishingRodCast();

        @Nullable Resource<Model> flint();

        @Nullable Resource<Model> flintAndSteel();

        @Nullable Resource<Model> flowerPot();

        @Nullable Resource<Model> furnace();

        @Nullable Resource<Model> furnaceMinecart();

        @Nullable Resource<Model> generated();

        @Nullable Resource<Model> ghastTear();

        @Nullable Resource<Model> glass();

        @Nullable Resource<Model> glassBottle();

        @Nullable Resource<Model> glassPane();

        @Nullable Resource<Model> glowstone();

        @Nullable Resource<Model> glowstoneDust();

        @Nullable Resource<Model> goldBlock();

        @Nullable Resource<Model> goldIngot();

        @Nullable Resource<Model> goldNugget();

        @Nullable Resource<Model> goldOre();

        @Nullable Resource<Model> goldenApple();

        @Nullable Resource<Model> goldenAxe();

        @Nullable Resource<Model> goldenBoots();

        @Nullable Resource<Model> goldenCarrot();

        @Nullable Resource<Model> goldenChestplate();

        @Nullable Resource<Model> goldenHelmet();

        @Nullable Resource<Model> goldenHoe();

        @Nullable Resource<Model> goldenHorseArmor();

        @Nullable Resource<Model> goldenLeggings();

        @Nullable Resource<Model> goldenPickaxe();

        @Nullable Resource<Model> goldenRail();

        @Nullable Resource<Model> goldenShovel();

        @Nullable Resource<Model> goldenSword();

        @Nullable Resource<Model> granite();

        @Nullable Resource<Model> graniteSmooth();

        @Nullable Resource<Model> grass();

        @Nullable Resource<Model> grassPath();

        @Nullable Resource<Model> gravel();

        @Nullable Resource<Model> grayCarpet();

        @Nullable Resource<Model> grayStainedGlass();

        @Nullable Resource<Model> grayStainedGlassPane();

        @Nullable Resource<Model> grayStainedHardenedClay();

        @Nullable Resource<Model> grayWool();

        @Nullable Resource<Model> greenCarpet();

        @Nullable Resource<Model> greenStainedGlass();

        @Nullable Resource<Model> greenStainedGlassPane();

        @Nullable Resource<Model> greenStainedHardenedClay();

        @Nullable Resource<Model> greenWool();

        @Nullable Resource<Model> gunpowder();

        @Nullable Resource<Model> handheld();

        @Nullable Resource<Model> handheldRod();

        @Nullable Resource<Model> hardenedClay();

        @Nullable Resource<Model> hayBlock();

        @Nullable Resource<Model> heavyWeightedPressurePlate();

        @Nullable Resource<Model> hopper();

        @Nullable Resource<Model> hopperMinecart();

        @Nullable Resource<Model> houstonia();

        @Nullable Resource<Model> ice();

        @Nullable Resource<Model> ironAxe();

        @Nullable Resource<Model> ironBars();

        @Nullable Resource<Model> ironBlock();

        @Nullable Resource<Model> ironBoots();

        @Nullable Resource<Model> ironChestplate();

        @Nullable Resource<Model> ironDoor();

        @Nullable Resource<Model> ironHelmet();

        @Nullable Resource<Model> ironHoe();

        @Nullable Resource<Model> ironHorseArmor();

        @Nullable Resource<Model> ironIngot();

        @Nullable Resource<Model> ironLeggings();

        @Nullable Resource<Model> ironOre();

        @Nullable Resource<Model> ironPickaxe();

        @Nullable Resource<Model> ironShovel();

        @Nullable Resource<Model> ironSword();

        @Nullable Resource<Model> ironTrapdoor();

        @Nullable Resource<Model> itemFrame();

        @Nullable Resource<Model> jukebox();

        @Nullable Resource<Model> jungleBoat();

        @Nullable Resource<Model> jungleDoor();

        @Nullable Resource<Model> jungleFence();

        @Nullable Resource<Model> jungleFenceGate();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> ladder();

        @Nullable Resource<Model> lapisBlock();

        @Nullable Resource<Model> lapisOre();

        @Nullable Resource<Model> lavaBucket();

        @Nullable Resource<Model> lead();

        @Nullable Resource<Model> leather();

        @Nullable Resource<Model> leatherBoots();

        @Nullable Resource<Model> leatherChestplate();

        @Nullable Resource<Model> leatherHelmet();

        @Nullable Resource<Model> leatherLeggings();

        @Nullable Resource<Model> lever();

        @Nullable Resource<Model> lightBlueCarpet();

        @Nullable Resource<Model> lightBlueStainedGlass();

        @Nullable Resource<Model> lightBlueStainedGlassPane();

        @Nullable Resource<Model> lightBlueStainedHardenedClay();

        @Nullable Resource<Model> lightBlueWool();

        @Nullable Resource<Model> lightWeightedPressurePlate();

        @Nullable Resource<Model> limeCarpet();

        @Nullable Resource<Model> limeStainedGlass();

        @Nullable Resource<Model> limeStainedGlassPane();

        @Nullable Resource<Model> limeStainedHardenedClay();

        @Nullable Resource<Model> limeWool();

        @Nullable Resource<Model> litFurnace();

        @Nullable Resource<Model> litPumpkin();

        @Nullable Resource<Model> magentaCarpet();

        @Nullable Resource<Model> magentaStainedGlass();

        @Nullable Resource<Model> magentaStainedGlassPane();

        @Nullable Resource<Model> magentaStainedHardenedClay();

        @Nullable Resource<Model> magentaWool();

        @Nullable Resource<Model> magmaCream();

        @Nullable Resource<Model> map();

        @Nullable Resource<Model> melon();

        @Nullable Resource<Model> melonBlock();

        @Nullable Resource<Model> melonSeeds();

        @Nullable Resource<Model> milkBucket();

        @Nullable Resource<Model> minecart();

        @Nullable Resource<Model> mobSpawner();

        @Nullable Resource<Model> mossyBrickMonsterEgg();

        @Nullable Resource<Model> mossyCobblestone();

        @Nullable Resource<Model> mossyCobblestoneWall();

        @Nullable Resource<Model> mossyStonebrick();

        @Nullable Resource<Model> mushroomStew();

        @Nullable Resource<Model> mutton();

        @Nullable Resource<Model> mycelium();

        @Nullable Resource<Model> nameTag();

        @Nullable Resource<Model> netherBrick();

        @Nullable Resource<Model> netherBrickFence();

        @Nullable Resource<Model> netherBrickSlab();

        @Nullable Resource<Model> netherBrickStairs();

        @Nullable Resource<Model> netherStar();

        @Nullable Resource<Model> netherWart();

        @Nullable Resource<Model> netherbrick();

        @Nullable Resource<Model> netherrack();

        @Nullable Resource<Model> noteblock();

        @Nullable Resource<Model> oakBoat();

        @Nullable Resource<Model> oakDoor();

        @Nullable Resource<Model> oakFence();

        @Nullable Resource<Model> oakFenceGate();

        @Nullable Resource<Model> oakLeaves();

        @Nullable Resource<Model> oakLog();

        @Nullable Resource<Model> oakPlanks();

        @Nullable Resource<Model> oakSapling();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> oakStairs();

        @Nullable Resource<Model> obsidian();

        @Nullable Resource<Model> oldWoodSlab();

        @Nullable Resource<Model> orangeCarpet();

        @Nullable Resource<Model> orangeStainedGlass();

        @Nullable Resource<Model> orangeStainedGlassPane();

        @Nullable Resource<Model> orangeStainedHardenedClay();

        @Nullable Resource<Model> orangeTulip();

        @Nullable Resource<Model> orangeWool();

        @Nullable Resource<Model> oxeyeDaisy();

        @Nullable Resource<Model> packedIce();

        @Nullable Resource<Model> paeonia();

        @Nullable Resource<Model> painting();

        @Nullable Resource<Model> paper();

        @Nullable Resource<Model> pinkCarpet();

        @Nullable Resource<Model> pinkStainedGlass();

        @Nullable Resource<Model> pinkStainedGlassPane();

        @Nullable Resource<Model> pinkStainedHardenedClay();

        @Nullable Resource<Model> pinkTulip();

        @Nullable Resource<Model> pinkWool();

        @Nullable Resource<Model> piston();

        @Nullable Resource<Model> podzol();

        @Nullable Resource<Model> poisonousPotato();

        @Nullable Resource<Model> poppy();

        @Nullable Resource<Model> porkchop();

        @Nullable Resource<Model> potato();

        @Nullable Resource<Model> prismarine();

        @Nullable Resource<Model> prismarineBricks();

        @Nullable Resource<Model> prismarineCrystals();

        @Nullable Resource<Model> prismarineShard();

        @Nullable Resource<Model> pufferfish();

        @Nullable Resource<Model> pumpkin();

        @Nullable Resource<Model> pumpkinPie();

        @Nullable Resource<Model> pumpkinSeeds();

        @Nullable Resource<Model> purpleCarpet();

        @Nullable Resource<Model> purpleStainedGlass();

        @Nullable Resource<Model> purpleStainedGlassPane();

        @Nullable Resource<Model> purpleStainedHardenedClay();

        @Nullable Resource<Model> purpleWool();

        @Nullable Resource<Model> purpurBlock();

        @Nullable Resource<Model> purpurPillar();

        @Nullable Resource<Model> purpurSlab();

        @Nullable Resource<Model> purpurStairs();

        @Nullable Resource<Model> quartz();

        @Nullable Resource<Model> quartzBlock();

        @Nullable Resource<Model> quartzColumn();

        @Nullable Resource<Model> quartzOre();

        @Nullable Resource<Model> quartzSlab();

        @Nullable Resource<Model> quartzStairs();

        @Nullable Resource<Model> rabbit();

        @Nullable Resource<Model> rabbitFoot();

        @Nullable Resource<Model> rabbitHide();

        @Nullable Resource<Model> rabbitStew();

        @Nullable Resource<Model> rail();

        @Nullable Resource<Model> record11();

        @Nullable Resource<Model> record13();

        @Nullable Resource<Model> recordBlocks();

        @Nullable Resource<Model> recordCat();

        @Nullable Resource<Model> recordChirp();

        @Nullable Resource<Model> recordFar();

        @Nullable Resource<Model> recordMall();

        @Nullable Resource<Model> recordMellohi();

        @Nullable Resource<Model> recordStal();

        @Nullable Resource<Model> recordStrad();

        @Nullable Resource<Model> recordWait();

        @Nullable Resource<Model> recordWard();

        @Nullable Resource<Model> redCarpet();

        @Nullable Resource<Model> redMushroom();

        @Nullable Resource<Model> redMushroomBlock();

        @Nullable Resource<Model> redSand();

        @Nullable Resource<Model> redSandstone();

        @Nullable Resource<Model> redSandstoneSlab();

        @Nullable Resource<Model> redSandstoneStairs();

        @Nullable Resource<Model> redStainedGlass();

        @Nullable Resource<Model> redStainedGlassPane();

        @Nullable Resource<Model> redStainedHardenedClay();

        @Nullable Resource<Model> redTulip();

        @Nullable Resource<Model> redWool();

        @Nullable Resource<Model> redstone();

        @Nullable Resource<Model> redstoneBlock();

        @Nullable Resource<Model> redstoneLamp();

        @Nullable Resource<Model> redstoneOre();

        @Nullable Resource<Model> redstoneTorch();

        @Nullable Resource<Model> reeds();

        @Nullable Resource<Model> repeater();

        @Nullable Resource<Model> repeatingCommandBlock();

        @Nullable Resource<Model> rottenFlesh();

        @Nullable Resource<Model> saddle();

        @Nullable Resource<Model> salmon();

        @Nullable Resource<Model> sand();

        @Nullable Resource<Model> sandstone();

        @Nullable Resource<Model> sandstoneSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> seaLantern();

        @Nullable Resource<Model> shears();

        @Nullable Resource<Model> shield();

        @Nullable Resource<Model> shieldBlocking();

        @Nullable Resource<Model> sign();

        @Nullable Resource<Model> silverCarpet();

        @Nullable Resource<Model> silverStainedGlass();

        @Nullable Resource<Model> silverStainedGlassPane();

        @Nullable Resource<Model> silverStainedHardenedClay();

        @Nullable Resource<Model> silverWool();

        @Nullable Resource<Model> skull();

        @Nullable Resource<Model> skullChar();

        @Nullable Resource<Model> skullCreeper();

        @Nullable Resource<Model> skullDragon();

        @Nullable Resource<Model> skullSkeleton();

        @Nullable Resource<Model> skullWither();

        @Nullable Resource<Model> skullZombie();

        @Nullable Resource<Model> slime();

        @Nullable Resource<Model> slimeBall();

        @Nullable Resource<Model> smoothRedSandstone();

        @Nullable Resource<Model> smoothSandstone();

        @Nullable Resource<Model> snow();

        @Nullable Resource<Model> snowLayer();

        @Nullable Resource<Model> snowball();

        @Nullable Resource<Model> soulSand();

        @Nullable Resource<Model> spawnEgg();

        @Nullable Resource<Model> speckledMelon();

        @Nullable Resource<Model> spectralArrow();

        @Nullable Resource<Model> spiderEye();

        @Nullable Resource<Model> sponge();

        @Nullable Resource<Model> spongeWet();

        @Nullable Resource<Model> spruceBoat();

        @Nullable Resource<Model> spruceDoor();

        @Nullable Resource<Model> spruceFence();

        @Nullable Resource<Model> spruceFenceGate();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> sprucePlanks();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> stick();

        @Nullable Resource<Model> stickyPiston();

        @Nullable Resource<Model> stone();

        @Nullable Resource<Model> stoneAxe();

        @Nullable Resource<Model> stoneBrickMonsterEgg();

        @Nullable Resource<Model> stoneBrickSlab();

        @Nullable Resource<Model> stoneBrickStairs();

        @Nullable Resource<Model> stoneButton();

        @Nullable Resource<Model> stoneHoe();

        @Nullable Resource<Model> stoneMonsterEgg();

        @Nullable Resource<Model> stonePickaxe();

        @Nullable Resource<Model> stonePressurePlate();

        @Nullable Resource<Model> stoneShovel();

        @Nullable Resource<Model> stoneSlab();

        @Nullable Resource<Model> stoneStairs();

        @Nullable Resource<Model> stoneSword();

        @Nullable Resource<Model> stonebrick();

        @Nullable Resource<Model> string();

        @Nullable Resource<Model> structureBlock();

        @Nullable Resource<Model> sugar();

        @Nullable Resource<Model> sunflower();

        @Nullable Resource<Model> syringa();

        @Nullable Resource<Model> tallGrass();

        @Nullable Resource<Model> tippedArrow();

        @Nullable Resource<Model> tnt();

        @Nullable Resource<Model> tntMinecart();

        @Nullable Resource<Model> torch();

        @Nullable Resource<Model> trapdoor();

        @Nullable Resource<Model> trappedChest();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> vine();

        @Nullable Resource<Model> waterBucket();

        @Nullable Resource<Model> waterlily();

        @Nullable Resource<Model> web();

        @Nullable Resource<Model> wheat();

        @Nullable Resource<Model> wheatSeeds();

        @Nullable Resource<Model> whiteCarpet();

        @Nullable Resource<Model> whiteStainedGlass();

        @Nullable Resource<Model> whiteStainedGlassPane();

        @Nullable Resource<Model> whiteStainedHardenedClay();

        @Nullable Resource<Model> whiteTulip();

        @Nullable Resource<Model> whiteWool();

        @Nullable Resource<Model> woodOldSlab();

        @Nullable Resource<Model> woodenAxe();

        @Nullable Resource<Model> woodenButton();

        @Nullable Resource<Model> woodenHoe();

        @Nullable Resource<Model> woodenPickaxe();

        @Nullable Resource<Model> woodenPressurePlate();

        @Nullable Resource<Model> woodenShovel();

        @Nullable Resource<Model> woodenSword();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

        @Nullable Resource<Model> yellowCarpet();

        @Nullable Resource<Model> yellowStainedGlass();

        @Nullable Resource<Model> yellowStainedGlassPane();

        @Nullable Resource<Model> yellowStainedHardenedClay();

        @Nullable Resource<Model> yellowWool();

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
    interface ColorsMap {

        @Nullable Color adobe();

        @Nullable Color black();

        @Nullable Color blue();

        @Nullable Color brown();

        @Nullable Color clay();

        @Nullable Color cloth();

        @Nullable Color cyan();

        @Nullable Color diamond();

        @Nullable Color dirt();

        @Nullable Color emerald();

        @Nullable Color foliage();

        @Nullable Color gold();

        @Nullable Color grass();

        @Nullable Color gray();

        @Nullable Color green();

        @Nullable Color ice();

        @Nullable Color iron();

        @Nullable Color lapis();

        @Nullable Color lightBlue();

        @Nullable Color lime();

        @Nullable Color magenta();

        @Nullable Color netherrack();

        @Nullable Color obsidian();

        @Nullable Color pink();

        @Nullable Color purple();

        @Nullable Color quartz();

        @Nullable Color red();

        @Nullable Color sand();

        @Nullable Color silver();

        @Nullable Color snow();

        @Nullable Color stone();

        @Nullable Color tnt();

        @Nullable Color water();

        @Nullable Color wood();

        @Nullable Color yellow();

    }

}
