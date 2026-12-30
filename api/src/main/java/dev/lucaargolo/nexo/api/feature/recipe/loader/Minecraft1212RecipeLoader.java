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
 * Loads Minecraft 1.21.2 – 26.2 JSON recipes (plain string & string-array ingredients,
 * {@code minecraft:crafting_transmute}, {@code crafting_dye}, {@code crafting_imbue},
 * optional smithing template/addition, and short-form string or {@code result.id} results).
 */
public final class Minecraft1212RecipeLoader extends MinecraftRecipeLoader {

    @Override
    protected @Nullable Function<Feature.@NotNull Identity<?>, @Nullable RecipeBase> loadRecipe(
            @NotNull Nexo nexo,
            @NotNull Location path,
            @NotNull JsonObject root,
            @NotNull Location recipeType,
            @NotNull Resource.Policy policy
    ) {
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(CRAFTING_TRANSMUTE)) {
            return buildTransmute(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleTransmuteResult);
        }
        if (recipeType.equals(CRAFTING_DYE)) {
            return buildCraftingDye(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleTransmuteResult);
        }
        if (recipeType.equals(CRAFTING_IMBUE)) {
            return buildCraftingImbue(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleTransmuteResult);
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(
                    nexo,
                    path,
                    root,
                    policy,
                    200,
                    TAG_SMELTING,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(BLASTING)) {
            return buildCooking(
                    nexo,
                    path,
                    root,
                    policy,
                    100,
                    TAG_BLASTING,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(SMOKING)) {
            return buildCooking(
                    nexo,
                    path,
                    root,
                    policy,
                    100,
                    TAG_SMOKING,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(CAMPFIRE_COOKING)) {
            return buildCooking(
                    nexo,
                    path,
                    root,
                    policy,
                    600,
                    TAG_CAMPFIRE_COOKING,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(STONECUTTING)) {
            return buildStonecutting(nexo, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(SMITHING_TRANSFORM)) {
            return buildSmithingTransform(
                    nexo,
                    path,
                    root,
                    policy,
                    false,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(SMITHING_TRIM)) {
            return buildSmithingTrim(nexo, path, root, policy, false, MinecraftRecipeLoader::parseStringIngredient);
        }
        return null;
    }

}
