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

    @NotNull Tags tags();

    @NotNull Minecraft1130Platform.Keys keys();

    @NotNull Minecraft1130Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft1130Platform.LootsChest chest();

        @NotNull Minecraft1130Platform.LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

        @NotNull Feature.Identity<LootBase> empty();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1130Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1130Platform.ImagesFont font();

        @NotNull Minecraft1130Platform.ImagesGui gui();

        @NotNull Minecraft1130Platform.ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft1130Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Tags {

        @NotNull BlockTags block();

        @NotNull Minecraft1130Platform.ItemTags item();

        @NotNull Minecraft1130Platform.FluidTags fluid();

        @NotNull Minecraft100Platform.EntityTags entity();

        @NotNull Minecraft100Platform.RecipeTags recipe();

        @NotNull Minecraft100Platform.BiomeTags biome();

        @NotNull Minecraft100Platform.StructureTags structure();

    }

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
    interface LootsBlock extends Minecraft1130Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> deadBrainCoral();

        @NotNull Feature.Identity<LootBase> deadBubbleCoral();

        @NotNull Feature.Identity<LootBase> deadFireCoral();

        @NotNull Feature.Identity<LootBase> deadHornCoral();

        @NotNull Feature.Identity<LootBase> deadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft1130Platform.Commands {

        @NotNull Feature.Identity<CommandBase> forceload();

    }

    @ApiStatus.NonExtendable
    interface ImagesBlock extends Minecraft1130Platform.ImagesBlock {

        @Nullable Resource<Image> deadBrainCoral();

        @Nullable Resource<Image> deadBubbleCoral();

        @Nullable Resource<Image> deadFireCoral();

        @Nullable Resource<Image> deadHornCoral();

        @Nullable Resource<Image> deadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft1130Platform.ModelsBlock {

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadTubeCoral();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1130Platform.ModelsItem {

        @Nullable Resource<Model> deadBrainCoral();

        @Nullable Resource<Model> deadBubbleCoral();

        @Nullable Resource<Model> deadFireCoral();

        @Nullable Resource<Model> deadHornCoral();

        @Nullable Resource<Model> deadTubeCoral();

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
