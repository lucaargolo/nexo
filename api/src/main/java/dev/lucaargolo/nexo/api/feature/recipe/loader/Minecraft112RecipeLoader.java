package dev.lucaargolo.nexo.api.feature.recipe.loader;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.function.Function;

/**
 * Loads Minecraft 1.12 – 1.12.2 JSON recipes ({@code crafting_shaped}, {@code crafting_shapeless};
 * item-only object ingredients without tags, and {@code result.item}).
 */
public final class Minecraft112RecipeLoader extends MinecraftRecipeLoader {

    @Override
    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    ) {
        boolean legacyMetadata = containsDataField(root);
        IngredientParser ingredients = (n, element, p, pol) -> parseLegacyObjectIngredient(n, element, p, pol, legacyMetadata);
        ResultParser result = (n, resultRoot, p, pol) -> parseLegacyItemResult(n, resultRoot, p, pol, legacyMetadata);
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, path, root, policy, ingredients, result);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, path, root, policy, ingredients, result);
        }
        return null;
    }

    private static boolean containsDataField(@NotNull JsonElement element) {
        if (element.isJsonObject()) {
            JsonObject object = element.getAsJsonObject();
            if (object.has("data")) {
                return true;
            }
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                if (containsDataField(entry.getValue())) {
                    return true;
                }
            }
            return false;
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            for (JsonElement entry : array) {
                if (containsDataField(entry)) {
                    return true;
                }
            }
        }
        return false;
    }

}
