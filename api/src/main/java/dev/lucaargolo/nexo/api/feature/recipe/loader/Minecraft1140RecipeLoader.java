package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1140RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1140RecipeLoader() {
        super(Format.V1_14);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 1952 && platform.dataVersion() < 2566;
    }

}
