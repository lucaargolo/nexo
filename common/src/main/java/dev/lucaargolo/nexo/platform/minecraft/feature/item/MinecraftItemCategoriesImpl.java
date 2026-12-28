package dev.lucaargolo.nexo.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItemCategories;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftItemCategoriesImpl implements MinecraftItemCategories {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable ItemCategoryBase buildingBlocks() {
        return get("building_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase coloredBlocks() {
        return get("colored_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase combat() {
        return get("combat");
    }

    @Override
    public @Nullable ItemCategoryBase foodAndDrinks() {
        return get("food_and_drinks");
    }

    @Override
    public @Nullable ItemCategoryBase functionalBlocks() {
        return get("functional_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase hotbar() {
        return get("hotbar");
    }

    @Override
    public @Nullable ItemCategoryBase ingredients() {
        return get("ingredients");
    }

    @Override
    public @Nullable ItemCategoryBase inventory() {
        return get("inventory");
    }

    @Override
    public @Nullable ItemCategoryBase naturalBlocks() {
        return get("natural_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase opBlocks() {
        return get("op_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase redstoneBlocks() {
        return get("redstone_blocks");
    }

    @Override
    public @Nullable ItemCategoryBase search() {
        return get("search");
    }

    @Override
    public @Nullable ItemCategoryBase spawnEggs() {
        return get("spawn_eggs");
    }

    @Override
    public @Nullable ItemCategoryBase toolsAndUtilities() {
        return get("tools_and_utilities");
    }

    private @Nullable ItemCategoryBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", id));
    }

}
