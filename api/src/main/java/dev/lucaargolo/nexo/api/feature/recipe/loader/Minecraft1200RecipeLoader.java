package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1200RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1200RecipeLoader() {
        super(Format.V1_20);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3463 && platform.dataVersion() < 3837;
    }

}
