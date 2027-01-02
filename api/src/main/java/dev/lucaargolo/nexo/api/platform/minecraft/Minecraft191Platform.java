package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft191Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft190Platform.Blocks blocks();

    @NotNull Minecraft190Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft190Platform.Entities entities();

    @NotNull Minecraft190Platform.Sounds sounds();

    @NotNull Minecraft190Platform.Particles particles();

    @NotNull Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft188Platform.Decorations decorations();

    @NotNull Minecraft190Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft190Platform.Images images();

    @NotNull Minecraft190Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft190Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft190Platform.Keys keys();

    @NotNull Minecraft190Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Loots {

        @NotNull Minecraft190Platform.LootsBlock block();

        @NotNull LootsChest chest();

        @NotNull Minecraft190Platform.LootsEntity entity();

        @NotNull Minecraft172Platform.LootsGameplay gameplay();

    }

    @ApiStatus.NonExtendable
    interface LootsChest extends Minecraft190Platform.LootsChest {

        @NotNull Feature.Identity<LootBase> jungleTempleDispenser();

    }

    @ApiStatus.NonExtendable
    interface Attributes extends Minecraft190Platform.Attributes {

        @NotNull Feature.Identity<DataBase<Double>> genericArmorToughness();

    }

}
