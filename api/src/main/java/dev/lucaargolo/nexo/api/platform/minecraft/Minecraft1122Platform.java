package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1122Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Minecraft1120Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Minecraft1120Platform.Sounds sounds();

    @NotNull Minecraft1110Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft1120Platform.Decorations decorations();

    @NotNull Minecraft1110Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1120Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1120Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Minecraft1120Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1120Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft1120Platform.Keys keys();

    @NotNull Minecraft1120Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft1110Platform.LootsChest chest();

        @NotNull Minecraft1120Platform.LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1120Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1120Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft1120Platform.ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft1120Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<BlockBase> lightGrayShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft1120Platform.Entities {

        @NotNull Feature.Identity<EntityBase> fishingBobber();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft1120Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> lightGrayGlazedTerracotta();

        @NotNull Feature.Identity<LootBase> lightGrayShulkerBox();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft1120Platform.ImagesGui {

        @Nullable Resource<Image> titleEdition();

    }

}
