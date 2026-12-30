package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Function;

/**
 * Loads Minecraft 1.13 – 1.13.2 JSON recipes (adds {@code {"tag": ...}} ingredients and {@code minecraft:smelting}).
 */
public final class Minecraft113RecipeLoader extends MinecraftRecipeLoader {

    @Override
    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    ) {
        IngredientParser ingredients = (n, e, p, pol) -> parseObjectIngredient(n, e, p, pol, true);
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(nexo, path, root, policy, 200, TAG_SMELTING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        return null;
    }

}
