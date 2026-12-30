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
 * Loads Minecraft 1.20.5 – 1.21.1 JSON recipes (unifies {@code result} to {@code {"id": ..., "count": ...}} across all types).
 */
public final class Minecraft1205RecipeLoader extends MinecraftRecipeLoader {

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
            return buildShaped(nexo, path, root, policy, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, path, root, policy, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(nexo, path, root, policy, 200, TAG_SMELTING, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(BLASTING)) {
            return buildCooking(nexo, path, root, policy, 100, TAG_BLASTING, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(SMOKING)) {
            return buildCooking(nexo, path, root, policy, 100, TAG_SMOKING, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(CAMPFIRE_COOKING)) {
            return buildCooking(nexo, path, root, policy, 600, TAG_CAMPFIRE_COOKING, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(STONECUTTING)) {
            return buildStonecutting(nexo, path, root, policy, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(SMITHING_TRANSFORM)) {
            return buildSmithingTransform(nexo, path, root, policy, true, ingredients, MinecraftRecipeLoader::parseIdResult);
        }
        if (recipeType.equals(SMITHING_TRIM)) {
            return buildSmithingTrim(nexo, path, root, policy, true, ingredients);
        }
        return null;
    }

}
