package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1131Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1130Platform.Entities entities();

    @NotNull Minecraft1130Platform.Sounds sounds();

    @NotNull Minecraft1130Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft1130Platform.Biomes biomes();

    @NotNull Minecraft1120Platform.Decorations decorations();

    @NotNull Minecraft1130Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1120Platform.Attributes attributes();

    @NotNull Minecraft1130Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull BlockTags blockTags();

    @NotNull Minecraft1130Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft1130Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft142Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1130Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1130Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> deadBrainCoral();

        @NotNull Feature.Identity<BlockBase> deadBubbleCoral();

        @NotNull Feature.Identity<BlockBase> deadFireCoral();

        @NotNull Feature.Identity<BlockBase> deadHornCoral();

        @NotNull Feature.Identity<BlockBase> deadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1130Platform.Items {

        @NotNull Feature.Identity<ItemBase> deadBrainCoral();

        @NotNull Feature.Identity<ItemBase> deadBubbleCoral();

        @NotNull Feature.Identity<ItemBase> deadFireCoral();

        @NotNull Feature.Identity<ItemBase> deadHornCoral();

        @NotNull Feature.Identity<ItemBase> deadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Loots extends Minecraft1130Platform.Loots {

        @NotNull Feature.Identity<LootBase> blocksDeadBrainCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadFireCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadHornCoral();

        @NotNull Feature.Identity<LootBase> blocksDeadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1130Platform.Commands {

        @NotNull Feature.Identity<CommandBase> forceload();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft1130Platform.Images {

        @Nullable Resource<Image> blockDeadBrainCoral();

        @Nullable Resource<Image> blockDeadBubbleCoral();

        @Nullable Resource<Image> blockDeadFireCoral();

        @Nullable Resource<Image> blockDeadHornCoral();

        @Nullable Resource<Image> blockDeadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1130Platform.Models {

        @Nullable Resource<Model> blockDeadBrainCoral();

        @Nullable Resource<Model> blockDeadBubbleCoral();

        @Nullable Resource<Model> blockDeadFireCoral();

        @Nullable Resource<Model> blockDeadHornCoral();

        @Nullable Resource<Model> blockDeadTubeCoral();

        @Nullable Resource<Model> itemDeadBrainCoral();

        @Nullable Resource<Model> itemDeadBubbleCoral();

        @Nullable Resource<Model> itemDeadFireCoral();

        @Nullable Resource<Model> itemDeadHornCoral();

        @Nullable Resource<Model> itemDeadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft1130Platform.Languages {

        @Nullable Resource<Language> bar();

        @Nullable Resource<Language> fraDe();

        @Nullable Resource<Language> kkKz();

        @Nullable Resource<Language> mohCa();

        @Nullable Resource<Language> ttRu();

    }

    @ApiStatus.NonExtendable
    interface BlockTags extends Minecraft1130Platform.BlockTags {

        @NotNull Feature.Tag coralPlants();

        @NotNull Feature.Tag underwaterBonemeals();

    }

}
