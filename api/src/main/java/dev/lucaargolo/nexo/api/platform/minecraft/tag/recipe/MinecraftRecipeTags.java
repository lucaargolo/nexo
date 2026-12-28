package dev.lucaargolo.nexo.api.platform.minecraft.tag.recipe;

import dev.lucaargolo.nexo.api.feature.Feature;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftRecipeTags {

    default @Nullable Feature.Tag blasting() {
        return null;
    }

    default @Nullable Feature.Tag brewing() {
        return null;
    }

    default @Nullable Feature.Tag campfireCooking() {
        return null;
    }

    default @Nullable Feature.Tag crafting() {
        return null;
    }

    default @Nullable Feature.Tag smelting() {
        return null;
    }

    default @Nullable Feature.Tag smithing() {
        return null;
    }

    default @Nullable Feature.Tag smoking() {
        return null;
    }

    default @Nullable Feature.Tag stonecutting() {
        return null;
    }

}
