package dev.lucaargolo.nexo.api.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftItemCategories {

    default @NotNull Feature.Identity<ItemCategoryBase> buildingBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "building_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> coloredBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "colored_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> combat() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "combat"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> foodAndDrinks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "food_and_drinks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> functionalBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "functional_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> hotbar() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "hotbar"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> ingredients() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "ingredients"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> inventory() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "inventory"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> naturalBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "natural_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> opBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "op_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> redstoneBlocks() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "redstone_blocks"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> search() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "search"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> spawnEggs() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "spawn_eggs"));
    }

    default @NotNull Feature.Identity<ItemCategoryBase> toolsAndUtilities() {
        return Feature.Identity.unbound(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", "tools_and_utilities"));
    }

}
