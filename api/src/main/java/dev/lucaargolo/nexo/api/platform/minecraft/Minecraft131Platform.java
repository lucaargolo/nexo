package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft131Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull ItemCategories itemCategories();

    @NotNull Minecraft121Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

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

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft100Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft100Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft100Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft100Platform.Signals signals();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft124Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> birchLeaves();

        @NotNull Feature.Identity<BlockBase> birchLog();

        @NotNull Feature.Identity<BlockBase> birchSapling();

        @NotNull Feature.Identity<BlockBase> birchSlab();

        @NotNull Feature.Identity<BlockBase> birchStairs();

        @NotNull Feature.Identity<BlockBase> chiseledStoneBricks();

        @NotNull Feature.Identity<BlockBase> cocoa();

        @NotNull Feature.Identity<BlockBase> crackedStoneBricks();

        @NotNull Feature.Identity<BlockBase> emeraldBlock();

        @NotNull Feature.Identity<BlockBase> emeraldOre();

        @NotNull Feature.Identity<BlockBase> endPortal();

        @NotNull Feature.Identity<BlockBase> enderChest();

        @NotNull Feature.Identity<BlockBase> infestedCobblestone();

        @NotNull Feature.Identity<BlockBase> infestedStone();

        @NotNull Feature.Identity<BlockBase> infestedStoneBricks();

        @NotNull Feature.Identity<BlockBase> jungleLeaves();

        @NotNull Feature.Identity<BlockBase> jungleLog();

        @NotNull Feature.Identity<BlockBase> jungleSapling();

        @NotNull Feature.Identity<BlockBase> jungleSlab();

        @NotNull Feature.Identity<BlockBase> jungleStairs();

        @NotNull Feature.Identity<BlockBase> mossyStoneBricks();

        @NotNull Feature.Identity<BlockBase> oakSlab();

        @NotNull Feature.Identity<BlockBase> sandstoneStairs();

        @NotNull Feature.Identity<BlockBase> spruceLeaves();

        @NotNull Feature.Identity<BlockBase> spruceLog();

        @NotNull Feature.Identity<BlockBase> spruceSapling();

        @NotNull Feature.Identity<BlockBase> spruceSlab();

        @NotNull Feature.Identity<BlockBase> spruceStairs();

        @NotNull Feature.Identity<BlockBase> tripwire();

        @NotNull Feature.Identity<BlockBase> tripwireHook();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft124Platform.Items {

        @NotNull Feature.Identity<ItemBase> birchLeaves();

        @NotNull Feature.Identity<ItemBase> birchLog();

        @NotNull Feature.Identity<ItemBase> birchSapling();

        @NotNull Feature.Identity<ItemBase> birchSlab();

        @NotNull Feature.Identity<ItemBase> birchStairs();

        @NotNull Feature.Identity<ItemBase> chiseledStoneBricks();

        @NotNull Feature.Identity<ItemBase> crackedStoneBricks();

        @NotNull Feature.Identity<ItemBase> emerald();

        @NotNull Feature.Identity<ItemBase> emeraldBlock();

        @NotNull Feature.Identity<ItemBase> emeraldOre();

        @NotNull Feature.Identity<ItemBase> enderChest();

        @NotNull Feature.Identity<ItemBase> infestedCobblestone();

        @NotNull Feature.Identity<ItemBase> infestedStone();

        @NotNull Feature.Identity<ItemBase> infestedStoneBricks();

        @NotNull Feature.Identity<ItemBase> jungleLeaves();

        @NotNull Feature.Identity<ItemBase> jungleLog();

        @NotNull Feature.Identity<ItemBase> jungleSapling();

        @NotNull Feature.Identity<ItemBase> jungleSlab();

        @NotNull Feature.Identity<ItemBase> jungleStairs();

        @NotNull Feature.Identity<ItemBase> mossyStoneBricks();

        @NotNull Feature.Identity<ItemBase> oakSlab();

        @NotNull Feature.Identity<ItemBase> sandstoneStairs();

        @NotNull Feature.Identity<ItemBase> spruceLeaves();

        @NotNull Feature.Identity<ItemBase> spruceLog();

        @NotNull Feature.Identity<ItemBase> spruceSapling();

        @NotNull Feature.Identity<ItemBase> spruceSlab();

        @NotNull Feature.Identity<ItemBase> spruceStairs();

        @NotNull Feature.Identity<ItemBase> tripwireHook();

        @NotNull Feature.Identity<ItemBase> writableBook();

        @NotNull Feature.Identity<ItemBase> writtenBook();

    }

    @ApiStatus.NonExtendable
    interface ItemCategories {

        @NotNull Feature.Identity<ItemCategoryBase> buildingBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> combat();

        @NotNull Feature.Identity<ItemCategoryBase> foodAndDrinks();

        @NotNull Feature.Identity<ItemCategoryBase> ingredients();

        @NotNull Feature.Identity<ItemCategoryBase> inventory();

        @NotNull Feature.Identity<ItemCategoryBase> naturalBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> redstoneBlocks();

        @NotNull Feature.Identity<ItemCategoryBase> search();

        @NotNull Feature.Identity<ItemCategoryBase> toolsAndUtilities();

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

        @NotNull Feature.Identity<SoundBase> blockLavaAmbient();

        @NotNull Feature.Identity<SoundBase> blockLavaExtinguish();

        @NotNull Feature.Identity<SoundBase> blockLavaPop();

        @NotNull Feature.Identity<SoundBase> blockPistonContract();

        @NotNull Feature.Identity<SoundBase> blockPistonExtend();

        @NotNull Feature.Identity<SoundBase> blockPortalAmbient();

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

        @NotNull Feature.Identity<SoundBase> entityCatAmbient();

        @NotNull Feature.Identity<SoundBase> entityCatHurt();

        @NotNull Feature.Identity<SoundBase> entityCatPurr();

        @NotNull Feature.Identity<SoundBase> entityCatPurreow();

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

        @NotNull Feature.Identity<SoundBase> entityIronGolemAttack();

        @NotNull Feature.Identity<SoundBase> entityIronGolemDeath();

        @NotNull Feature.Identity<SoundBase> entityIronGolemHurt();

        @NotNull Feature.Identity<SoundBase> entityIronGolemStep();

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

        @NotNull Feature.Identity<SoundBase> entityZombieAttackIronDoor();

        @NotNull Feature.Identity<SoundBase> entityZombieAttackWoodenDoor();

        @NotNull Feature.Identity<SoundBase> entityZombieBreakWoodenDoor();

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
    interface Loots extends Minecraft124Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksBirchLeaves();

        @NotNull Feature.Identity<LootBase> blocksBirchLog();

        @NotNull Feature.Identity<LootBase> blocksBirchSapling();

        @NotNull Feature.Identity<LootBase> blocksBirchSlab();

        @NotNull Feature.Identity<LootBase> blocksBirchStairs();

        @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksCocoa();

        @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksEmeraldBlock();

        @NotNull Feature.Identity<LootBase> blocksEmeraldOre();

        @NotNull Feature.Identity<LootBase> blocksEnderChest();

        @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone();

        @NotNull Feature.Identity<LootBase> blocksInfestedStone();

        @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksJungleLeaves();

        @NotNull Feature.Identity<LootBase> blocksJungleLog();

        @NotNull Feature.Identity<LootBase> blocksJungleSapling();

        @NotNull Feature.Identity<LootBase> blocksJungleSlab();

        @NotNull Feature.Identity<LootBase> blocksJungleStairs();

        @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks();

        @NotNull Feature.Identity<LootBase> blocksOakSlab();

        @NotNull Feature.Identity<LootBase> blocksSandstoneStairs();

        @NotNull Feature.Identity<LootBase> blocksSpruceLeaves();

        @NotNull Feature.Identity<LootBase> blocksSpruceLog();

        @NotNull Feature.Identity<LootBase> blocksSpruceSapling();

        @NotNull Feature.Identity<LootBase> blocksSpruceSlab();

        @NotNull Feature.Identity<LootBase> blocksSpruceStairs();

        @NotNull Feature.Identity<LootBase> blocksTripwire();

        @NotNull Feature.Identity<LootBase> blocksTripwireHook();

        @NotNull Feature.Identity<LootBase> chestsDesertPyramid();

        @NotNull Feature.Identity<LootBase> chestsJungleTemple();

        @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser();

        @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest();

    }

    @ApiStatus.NonExtendable
    interface Structures extends Minecraft100Platform.Structures {

        @NotNull Feature.Identity<StructureBase> desertPyramid();

        @NotNull Feature.Identity<StructureBase> junglePyramid();

    }

    @ApiStatus.NonExtendable
    interface Commands {

        @NotNull Feature.Identity<CommandBase> ban();

        @NotNull Feature.Identity<CommandBase> banIp();

        @NotNull Feature.Identity<CommandBase> banlist();

        @NotNull Feature.Identity<CommandBase> debug();

        @NotNull Feature.Identity<CommandBase> defaultgamemode();

        @NotNull Feature.Identity<CommandBase> deop();

        @NotNull Feature.Identity<CommandBase> gamemode();

        @NotNull Feature.Identity<CommandBase> give();

        @NotNull Feature.Identity<CommandBase> help();

        @NotNull Feature.Identity<CommandBase> kick();

        @NotNull Feature.Identity<CommandBase> kill();

        @NotNull Feature.Identity<CommandBase> list();

        @NotNull Feature.Identity<CommandBase> me();

        @NotNull Feature.Identity<CommandBase> op();

        @NotNull Feature.Identity<CommandBase> pardon();

        @NotNull Feature.Identity<CommandBase> pardonIp();

        @NotNull Feature.Identity<CommandBase> publish();

        @NotNull Feature.Identity<CommandBase> saveAll();

        @NotNull Feature.Identity<CommandBase> saveOff();

        @NotNull Feature.Identity<CommandBase> saveOn();

        @NotNull Feature.Identity<CommandBase> say();

        @NotNull Feature.Identity<CommandBase> seed();

        @NotNull Feature.Identity<CommandBase> stop();

        @NotNull Feature.Identity<CommandBase> time();

        @NotNull Feature.Identity<CommandBase> tp();

        @NotNull Feature.Identity<CommandBase> whitelist();

        @NotNull Feature.Identity<CommandBase> xp();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft121Platform.Images {

        @Nullable Resource<Image> guiBook();

        @Nullable Resource<Image> guiCreativeInvListItems();

        @Nullable Resource<Image> guiCreativeInvSearch();

        @Nullable Resource<Image> guiCreativeInvSurvivalInv();

        @Nullable Resource<Image> guiDemoBg();

        @Nullable Resource<Image> guiTrading();

        @Nullable Resource<Image> itemEnderchest();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft124Platform.Models {

        @Nullable Resource<Model> blockBirchLeaves();

        @Nullable Resource<Model> blockBirchLog();

        @Nullable Resource<Model> blockBirchSapling();

        @Nullable Resource<Model> blockBirchSlab();

        @Nullable Resource<Model> blockBirchStairs();

        @Nullable Resource<Model> blockChiseledStoneBricks();

        @Nullable Resource<Model> blockCocoa();

        @Nullable Resource<Model> blockCrackedStoneBricks();

        @Nullable Resource<Model> blockEmeraldBlock();

        @Nullable Resource<Model> blockEmeraldOre();

        @Nullable Resource<Model> blockEndPortal();

        @Nullable Resource<Model> blockEnderChest();

        @Nullable Resource<Model> blockInfestedCobblestone();

        @Nullable Resource<Model> blockInfestedStone();

        @Nullable Resource<Model> blockInfestedStoneBricks();

        @Nullable Resource<Model> blockJungleLeaves();

        @Nullable Resource<Model> blockJungleLog();

        @Nullable Resource<Model> blockJungleSapling();

        @Nullable Resource<Model> blockJungleSlab();

        @Nullable Resource<Model> blockJungleStairs();

        @Nullable Resource<Model> blockMossyStoneBricks();

        @Nullable Resource<Model> blockOakSlab();

        @Nullable Resource<Model> blockSandstoneStairs();

        @Nullable Resource<Model> blockSpruceLeaves();

        @Nullable Resource<Model> blockSpruceLog();

        @Nullable Resource<Model> blockSpruceSapling();

        @Nullable Resource<Model> blockSpruceSlab();

        @Nullable Resource<Model> blockSpruceStairs();

        @Nullable Resource<Model> blockTripwire();

        @Nullable Resource<Model> blockTripwireHook();

        @Nullable Resource<Model> itemBirchLeaves();

        @Nullable Resource<Model> itemBirchLog();

        @Nullable Resource<Model> itemBirchSapling();

        @Nullable Resource<Model> itemBirchSlab();

        @Nullable Resource<Model> itemBirchStairs();

        @Nullable Resource<Model> itemChiseledStoneBricks();

        @Nullable Resource<Model> itemCrackedStoneBricks();

        @Nullable Resource<Model> itemEmerald();

        @Nullable Resource<Model> itemEmeraldBlock();

        @Nullable Resource<Model> itemEmeraldOre();

        @Nullable Resource<Model> itemEnderChest();

        @Nullable Resource<Model> itemInfestedCobblestone();

        @Nullable Resource<Model> itemInfestedStone();

        @Nullable Resource<Model> itemInfestedStoneBricks();

        @Nullable Resource<Model> itemJungleLeaves();

        @Nullable Resource<Model> itemJungleLog();

        @Nullable Resource<Model> itemJungleSapling();

        @Nullable Resource<Model> itemJungleSlab();

        @Nullable Resource<Model> itemJungleStairs();

        @Nullable Resource<Model> itemMossyStoneBricks();

        @Nullable Resource<Model> itemOakSlab();

        @Nullable Resource<Model> itemSandstoneStairs();

        @Nullable Resource<Model> itemSpruceLeaves();

        @Nullable Resource<Model> itemSpruceLog();

        @Nullable Resource<Model> itemSpruceSapling();

        @Nullable Resource<Model> itemSpruceSlab();

        @Nullable Resource<Model> itemSpruceStairs();

        @Nullable Resource<Model> itemTripwireHook();

        @Nullable Resource<Model> itemWritableBook();

        @Nullable Resource<Model> itemWrittenBook();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft121Platform.Languages {

        @Nullable Resource<Language> enAu();

        @Nullable Resource<Language> gaIe();

        @Nullable Resource<Language> hiIn();

        @Nullable Resource<Language> idId();

        @Nullable Resource<Language> msMy();

    }

}
