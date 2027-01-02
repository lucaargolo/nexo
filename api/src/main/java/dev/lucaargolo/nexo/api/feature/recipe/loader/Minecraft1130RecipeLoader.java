package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

public final class Minecraft1130RecipeLoader extends MinecraftRecipeLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 1451 && platform.dataVersion() < 1952;
    }

    @Override
    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    ) {
        IngredientParser ingredients = (n, mc, element, p, pol) -> parseObjectIngredient(n, mc, element, p, pol, true);
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, platform, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, platform, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(nexo, platform, path, root, policy, 200, TAG_SMELTING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        return null;
    }

}
