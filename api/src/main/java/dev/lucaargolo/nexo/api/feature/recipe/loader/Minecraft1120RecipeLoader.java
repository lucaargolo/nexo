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

public final class Minecraft1120RecipeLoader extends MinecraftRecipeLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 1451;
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
        IngredientParser ingredients = MinecraftRecipeLoader::parseLegacyObjectIngredient;
        ResultParser result = MinecraftRecipeLoader::parseItemResult;
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, platform, path, root, policy, ingredients, result);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, platform, path, root, policy, ingredients, result);
        }
        return null;
    }

}
