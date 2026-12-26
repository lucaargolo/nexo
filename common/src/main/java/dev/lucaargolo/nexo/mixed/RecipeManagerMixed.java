package dev.lucaargolo.nexo.mixed;

import dev.lucaargolo.nexo.feature.recipe.MinecraftRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public interface RecipeManagerMixed {

    @NotNull Map<RecipeHolder<?>, MinecraftRecipe> nexo$wrappedRecipes();

}
