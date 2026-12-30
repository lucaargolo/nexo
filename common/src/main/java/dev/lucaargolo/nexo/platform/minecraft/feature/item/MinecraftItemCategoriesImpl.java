package dev.lucaargolo.nexo.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItemCategories;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftItemCategoriesImpl implements MinecraftItemCategories {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> buildingBlocks() {
        return get("building_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> coloredBlocks() {
        return get("colored_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> combat() {
        return get("combat");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> foodAndDrinks() {
        return get("food_and_drinks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> functionalBlocks() {
        return get("functional_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> hotbar() {
        return get("hotbar");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> ingredients() {
        return get("ingredients");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> inventory() {
        return get("inventory");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> naturalBlocks() {
        return get("natural_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> opBlocks() {
        return get("op_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> redstoneBlocks() {
        return get("redstone_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> search() {
        return get("search");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> spawnEggs() {
        return get("spawn_eggs");
    }

    @Override
    public @NotNull Feature.Identity<ItemCategoryBase> toolsAndUtilities() {
        return get("tools_and_utilities");
    }

    private @NotNull Feature.Identity<ItemCategoryBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", id));
    }

}
