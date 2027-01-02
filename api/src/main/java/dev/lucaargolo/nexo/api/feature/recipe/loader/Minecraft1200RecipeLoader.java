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

public final class Minecraft1200RecipeLoader extends MinecraftRecipeLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3463 && platform.dataVersion() < 3837;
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
        if (recipeType.equals(SMITHING_TRANSFORM)) {
            return buildSmithingTransform(nexo, platform, path, root, policy, true, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(SMITHING_TRIM)) {
            return buildSmithingTrim(nexo, platform, path, root, policy, true, ingredients);
        }
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, platform, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, platform, path, root, policy, ingredients, MinecraftRecipeLoader::parseItemResult);
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(nexo, platform, path, root, policy, 200, TAG_SMELTING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        if (recipeType.equals(BLASTING)) {
            return buildCooking(nexo, platform, path, root, policy, 100, TAG_BLASTING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        if (recipeType.equals(SMOKING)) {
            return buildCooking(nexo, platform, path, root, policy, 100, TAG_SMOKING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        if (recipeType.equals(CAMPFIRE_COOKING)) {
            return buildCooking(nexo, platform, path, root, policy, 600, TAG_CAMPFIRE_COOKING, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        if (recipeType.equals(STONECUTTING)) {
            return buildStonecutting(nexo, platform, path, root, policy, ingredients, MinecraftRecipeLoader::parseStringResult);
        }
        return null;
    }

}
