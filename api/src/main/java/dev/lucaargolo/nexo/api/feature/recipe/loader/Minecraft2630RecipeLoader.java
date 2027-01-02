package dev.lucaargolo.nexo.api.feature.recipe.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft2630RecipeLoader extends MinecraftRecipeLoader {

    public Minecraft2630RecipeLoader() {
        super(Format.V26_3);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 5023;
    }

}
