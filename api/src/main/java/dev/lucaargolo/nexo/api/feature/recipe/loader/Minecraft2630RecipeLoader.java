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

public final class Minecraft2630RecipeLoader extends MinecraftRecipeLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 5023;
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
        if (recipeType.equals(BREWING)) {
            return buildBrewing(nexo, platform, path, root, policy);
        }
        if (recipeType.equals(CRAFTING_SHAPED)) {
            return buildShaped(nexo, platform, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(CRAFTING_SHAPELESS)) {
            return buildShapeless(nexo, platform, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(CRAFTING_TRANSMUTE)) {
            return buildTransmute(
                    nexo,
                    platform,
                    path,
                    root,
                    policy,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleTransmuteResult
            );
        }
        if (recipeType.equals(CRAFTING_DYE)) {
            return buildCraftingDye(
                    nexo,
                    platform,
                    path,
                    root,
                    policy,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleTransmuteResult
            );
        }
        if (recipeType.equals(CRAFTING_IMBUE)) {
            return buildCraftingImbue(
                    nexo,
                    platform,
                    path,
                    root,
                    policy,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleTransmuteResult
            );
        }
        if (recipeType.equals(SMELTING)) {
            return buildCooking(
                    nexo,
                    platform,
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
                    platform,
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
                    platform,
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
                    platform,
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
            return buildStonecutting(nexo, platform, path, root, policy, MinecraftRecipeLoader::parseStringIngredient, MinecraftRecipeLoader::parseFlexibleIdResult);
        }
        if (recipeType.equals(SMITHING_TRANSFORM)) {
            return buildSmithingTransform(
                    nexo,
                    platform,
                    path,
                    root,
                    policy,
                    false,
                    MinecraftRecipeLoader::parseStringIngredient,
                    MinecraftRecipeLoader::parseFlexibleIdResult
            );
        }
        if (recipeType.equals(SMITHING_TRIM)) {
            return buildSmithingTrim(nexo, platform, path, root, policy, false, MinecraftRecipeLoader::parseStringIngredient);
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
