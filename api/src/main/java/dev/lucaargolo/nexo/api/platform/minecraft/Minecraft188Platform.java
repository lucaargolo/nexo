package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft188Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft180Platform.Blocks blocks();

    @NotNull Minecraft180Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Entities entities();

    @NotNull Minecraft180Platform.Sounds sounds();

    @NotNull Minecraft180Platform.Particles particles();

    @NotNull Minecraft180Platform.Loots loots();

    @NotNull Minecraft180Platform.Biomes biomes();

    @NotNull Decorations decorations();

    @NotNull Minecraft180Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft180Platform.Images images();

    @NotNull Minecraft182Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft180Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft182Platform.Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Entities extends Minecraft182Platform.Entities {

        @NotNull Feature.Identity<EntityBase> fishingBobber();

    }

    @ApiStatus.NonExtendable
    interface Decorations extends Minecraft172Platform.Decorations {

        @NotNull Feature.Identity<DecorationBase> oreAndesiteLower();

        @NotNull Feature.Identity<DecorationBase> oreDioriteLower();

        @NotNull Feature.Identity<DecorationBase> oreGraniteLower();

    }

}
