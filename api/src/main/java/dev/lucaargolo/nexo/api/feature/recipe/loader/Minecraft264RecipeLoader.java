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
 * Loads Minecraft 26.3 – 26.4.1 JSON recipes (adds data-driven {@code minecraft:brewing} recipes).
 */
public final class Minecraft264RecipeLoader extends MinecraftRecipeLoader {

    @Override
    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    ) {
        if (recipeType.equals(BREWING)) {
            return buildBrewing(nexo, path, root, policy);
        }
        if (policy == Resource.Policy.STRICT
                && "minecraft".equals(recipeType.namespace())
                && !recipeType.equals(CRAFTING_SHAPED)
                && !recipeType.equals(CRAFTING_SHAPELESS)
                && !recipeType.equals(CRAFTING_TRANSMUTE)
                && !recipeType.equals(CRAFTING_DYE)
                && !recipeType.equals(CRAFTING_IMBUE)
                && !recipeType.equals(SMELTING)
                && !recipeType.equals(BLASTING)
                && !recipeType.equals(SMOKING)
                && !recipeType.equals(CAMPFIRE_COOKING)
                && !recipeType.equals(STONECUTTING)
                && !recipeType.equals(SMITHING)
                && !recipeType.equals(SMITHING_TRANSFORM)
                && !recipeType.equals(SMITHING_TRIM)
                && !recipeType.equals(BREWING)) {
            throw new IllegalArgumentException("Unsupported Minecraft recipe type '" + recipeType + "' in " + path);
        }
        return null;
    }

}
