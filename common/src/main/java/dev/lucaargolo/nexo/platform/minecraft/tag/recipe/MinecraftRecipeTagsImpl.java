package dev.lucaargolo.nexo.platform.minecraft.tag.recipe;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.recipe.MinecraftRecipeTags;
import org.jetbrains.annotations.NotNull;

public final class MinecraftRecipeTagsImpl implements MinecraftRecipeTags {

    @Override
    public @NotNull Feature.Tag blasting() {
        return get("blasting");
    }

    @Override
    public @NotNull Feature.Tag campfireCooking() {
        return get("campfire_cooking");
    }

    @Override
    public @NotNull Feature.Tag crafting() {
        return get("crafting");
    }

    @Override
    public @NotNull Feature.Tag smelting() {
        return get("smelting");
    }

    @Override
    public @NotNull Feature.Tag smithing() {
        return get("smithing");
    }

    @Override
    public @NotNull Feature.Tag smoking() {
        return get("smoking");
    }

    @Override
    public @NotNull Feature.Tag stonecutting() {
        return get("stonecutting");
    }

    private static @NotNull Feature.Tag get(@NotNull String id) {
        return Feature.Tag.of("minecraft", id);
    }

}
