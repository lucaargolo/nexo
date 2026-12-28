package dev.lucaargolo.nexo.api.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftItemCategories {

    default @Nullable ItemCategoryBase buildingBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase coloredBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase combat() {
        return null;
    }

    default @Nullable ItemCategoryBase foodAndDrinks() {
        return null;
    }

    default @Nullable ItemCategoryBase functionalBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase hotbar() {
        return null;
    }

    default @Nullable ItemCategoryBase ingredients() {
        return null;
    }

    default @Nullable ItemCategoryBase inventory() {
        return null;
    }

    default @Nullable ItemCategoryBase naturalBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase opBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase redstoneBlocks() {
        return null;
    }

    default @Nullable ItemCategoryBase search() {
        return null;
    }

    default @Nullable ItemCategoryBase spawnEggs() {
        return null;
    }

    default @Nullable ItemCategoryBase toolsAndUtilities() {
        return null;
    }

}
