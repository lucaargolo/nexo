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

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft100Platform.Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft100Platform.SoundsAmbient ambient();

        @NotNull SoundsBlock block();

        @NotNull Minecraft121Platform.SoundsEntity entity();

        @NotNull Minecraft100Platform.SoundsItem item();

        @NotNull Minecraft100Platform.SoundsUi ui();

        @NotNull Minecraft100Platform.SoundsWeather weather();

    }

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull Minecraft121Platform.LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft100Platform.ImagesAchievement achievement();

        @NotNull Minecraft100Platform.ImagesArmor armor();

        @NotNull Minecraft100Platform.ImagesArt art();

        @NotNull Minecraft100Platform.ImagesEnvironment environment();

        @NotNull Minecraft110Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft100Platform.ImagesMisc misc();

        @NotNull Minecraft121Platform.ImagesMob mob();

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
    interface SoundsBlock {

        @NotNull Feature.Identity<SoundBase> chestClose();

        @NotNull Feature.Identity<SoundBase> chestOpen();

        @NotNull Feature.Identity<SoundBase> fireAmbient();

        @NotNull Feature.Identity<SoundBase> glassBreak();

        @NotNull Feature.Identity<SoundBase> grassStep();

        @NotNull Feature.Identity<SoundBase> gravelStep();

        @NotNull Feature.Identity<SoundBase> lavaAmbient();

        @NotNull Feature.Identity<SoundBase> lavaExtinguish();

        @NotNull Feature.Identity<SoundBase> lavaPop();

        @NotNull Feature.Identity<SoundBase> pistonContract();

        @NotNull Feature.Identity<SoundBase> pistonExtend();

        @NotNull Feature.Identity<SoundBase> portalAmbient();

        @NotNull Feature.Identity<SoundBase> portalTrigger();

        @NotNull Feature.Identity<SoundBase> stoneStep();

        @NotNull Feature.Identity<SoundBase> waterAmbient();

        @NotNull Feature.Identity<SoundBase> woodStep();

        @NotNull Feature.Identity<SoundBase> woodenDoorClose();

        @NotNull Feature.Identity<SoundBase> woodenDoorOpen();

        @NotNull Feature.Identity<SoundBase> woolStep();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft124Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> birchLeaves();

        @NotNull Feature.Identity<LootBase> birchLog();

        @NotNull Feature.Identity<LootBase> birchSapling();

        @NotNull Feature.Identity<LootBase> birchSlab();

        @NotNull Feature.Identity<LootBase> birchStairs();

        @NotNull Feature.Identity<LootBase> chiseledStoneBricks();

        @NotNull Feature.Identity<LootBase> cocoa();

        @NotNull Feature.Identity<LootBase> crackedStoneBricks();

        @NotNull Feature.Identity<LootBase> emeraldBlock();

        @NotNull Feature.Identity<LootBase> emeraldOre();

        @NotNull Feature.Identity<LootBase> enderChest();

        @NotNull Feature.Identity<LootBase> infestedCobblestone();

        @NotNull Feature.Identity<LootBase> infestedStone();

        @NotNull Feature.Identity<LootBase> infestedStoneBricks();

        @NotNull Feature.Identity<LootBase> jungleLeaves();

        @NotNull Feature.Identity<LootBase> jungleLog();

        @NotNull Feature.Identity<LootBase> jungleSapling();

        @NotNull Feature.Identity<LootBase> jungleSlab();

        @NotNull Feature.Identity<LootBase> jungleStairs();

        @NotNull Feature.Identity<LootBase> mossyStoneBricks();

        @NotNull Feature.Identity<LootBase> oakSlab();

        @NotNull Feature.Identity<LootBase> sandstoneStairs();

        @NotNull Feature.Identity<LootBase> spruceLeaves();

        @NotNull Feature.Identity<LootBase> spruceLog();

        @NotNull Feature.Identity<LootBase> spruceSapling();

        @NotNull Feature.Identity<LootBase> spruceSlab();

        @NotNull Feature.Identity<LootBase> spruceStairs();

        @NotNull Feature.Identity<LootBase> tripwire();

        @NotNull Feature.Identity<LootBase> tripwireHook();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft110Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> desertPyramid();

        @NotNull Feature.Identity<LootBase> jungleTemple();

        @NotNull Feature.Identity<LootBase> jungleTempleDispenser();

        @NotNull Feature.Identity<LootBase> spawnBonusChest();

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
    interface ImagesGui extends Minecraft100Platform.ImagesGui {

        @Nullable Resource<Image> book();

        @Nullable Resource<Image> creativeInvListItems();

        @Nullable Resource<Image> creativeInvSearch();

        @Nullable Resource<Image> creativeInvSurvivalInv();

        @Nullable Resource<Image> demoBg();

        @Nullable Resource<Image> trading();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft100Platform.ImagesItem {

        @Nullable Resource<Image> enderchest();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft124Platform.ModelsBlock {

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> cocoa();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> endPortal();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> infestedCobblestone();

        @Nullable Resource<Model> infestedStone();

        @Nullable Resource<Model> infestedStoneBricks();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> tripwire();

        @Nullable Resource<Model> tripwireHook();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft124Platform.ModelsItem {

        @Nullable Resource<Model> birchLeaves();

        @Nullable Resource<Model> birchLog();

        @Nullable Resource<Model> birchSapling();

        @Nullable Resource<Model> birchSlab();

        @Nullable Resource<Model> birchStairs();

        @Nullable Resource<Model> chiseledStoneBricks();

        @Nullable Resource<Model> crackedStoneBricks();

        @Nullable Resource<Model> emerald();

        @Nullable Resource<Model> emeraldBlock();

        @Nullable Resource<Model> emeraldOre();

        @Nullable Resource<Model> enderChest();

        @Nullable Resource<Model> infestedCobblestone();

        @Nullable Resource<Model> infestedStone();

        @Nullable Resource<Model> infestedStoneBricks();

        @Nullable Resource<Model> jungleLeaves();

        @Nullable Resource<Model> jungleLog();

        @Nullable Resource<Model> jungleSapling();

        @Nullable Resource<Model> jungleSlab();

        @Nullable Resource<Model> jungleStairs();

        @Nullable Resource<Model> mossyStoneBricks();

        @Nullable Resource<Model> oakSlab();

        @Nullable Resource<Model> sandstoneStairs();

        @Nullable Resource<Model> spruceLeaves();

        @Nullable Resource<Model> spruceLog();

        @Nullable Resource<Model> spruceSapling();

        @Nullable Resource<Model> spruceSlab();

        @Nullable Resource<Model> spruceStairs();

        @Nullable Resource<Model> tripwireHook();

        @Nullable Resource<Model> writableBook();

        @Nullable Resource<Model> writtenBook();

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
