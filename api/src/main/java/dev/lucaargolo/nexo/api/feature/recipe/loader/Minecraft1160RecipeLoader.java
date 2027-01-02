package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1160RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1160RecipeLoader() {
        super(Format.V1_16);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 2566 && platform.dataVersion() < 3463;
    }

}
