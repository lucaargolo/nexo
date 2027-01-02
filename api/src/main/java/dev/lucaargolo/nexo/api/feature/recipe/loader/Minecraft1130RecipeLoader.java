package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1130RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1130RecipeLoader() {
        super(Format.V1_13);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 1451 && platform.dataVersion() < 1952;
    }

}
