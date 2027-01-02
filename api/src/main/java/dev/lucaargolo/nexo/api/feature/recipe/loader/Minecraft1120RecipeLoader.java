package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1120RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1120RecipeLoader() {
        super(Format.V1_12);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 1451;
    }

}
