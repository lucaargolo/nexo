package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft124Platform extends MinecraftPlatform.Versioned {

    @NotNull Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft100Platform.ItemCategories itemCategories();

    @NotNull Minecraft121Platform.Entities entities();

    @NotNull Minecraft121Platform.Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft100Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft100Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Minecraft121Platform.Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft121Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft100Platform.Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull LootsBlock block();

        @NotNull Minecraft110Platform.LootsChest chest();

        @NotNull Minecraft121Platform.LootsEntity entity();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Blocks extends Minecraft121Platform.Blocks {

        @NotNull Feature.Identity<BlockBase> birchPlanks();

        @NotNull Feature.Identity<BlockBase> chiseledSandstone();

        @NotNull Feature.Identity<BlockBase> cutSandstone();

        @NotNull Feature.Identity<BlockBase> junglePlanks();

        @NotNull Feature.Identity<BlockBase> sprucePlanks();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft121Platform.Items {

        @NotNull Feature.Identity<ItemBase> birchPlanks();

        @NotNull Feature.Identity<ItemBase> chiseledSandstone();

        @NotNull Feature.Identity<ItemBase> cutSandstone();

        @NotNull Feature.Identity<ItemBase> junglePlanks();

        @NotNull Feature.Identity<ItemBase> sprucePlanks();

    }

    @ApiStatus.NonExtendable
    interface LootsBlock extends Minecraft121Platform.LootsBlock {

        @NotNull Feature.Identity<LootBase> birchPlanks();

        @NotNull Feature.Identity<LootBase> chiseledSandstone();

        @NotNull Feature.Identity<LootBase> cutSandstone();

        @NotNull Feature.Identity<LootBase> junglePlanks();

        @NotNull Feature.Identity<LootBase> sprucePlanks();

    }

    @ApiStatus.NonExtendable
    interface ModelsBlock extends Minecraft121Platform.ModelsBlock {

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> sprucePlanks();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft121Platform.ModelsItem {

        @Nullable Resource<Model> birchPlanks();

        @Nullable Resource<Model> chiseledSandstone();

        @Nullable Resource<Model> cutSandstone();

        @Nullable Resource<Model> junglePlanks();

        @Nullable Resource<Model> sprucePlanks();

    }

}
