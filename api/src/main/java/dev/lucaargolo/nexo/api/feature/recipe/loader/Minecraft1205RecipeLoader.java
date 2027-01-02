package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1205RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft1205RecipeLoader() {
        super(Format.V1_20_5);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3837 && platform.dataVersion() < 4080;
    }

}
