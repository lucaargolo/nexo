package dev.lucaargolo.test.util;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;

import java.util.Map;

import static java.util.Objects.requireNonNull;

public final class ModelTestHelper {

    private ModelTestHelper() {
    }

    public static @NotNull ModelResource model(@NotNull Nexo nexo, @NotNull Location location) {
        return requireNonNull(nexo.getResource(Resource.Type.MODEL, location), "Missing model resource: " + location);
    }

    public static void registerBlock(
            @NotNull Nexo nexo,
            @NotNull ItemCategoryBase category,
            @NotNull Location location,
            @NotNull ModelResource model
    ) {
        BlockBase block = nexo.registerFeature(new SimpleBlock(model), location);
        nexo.registerFeature(new BlockItem(block, category), block.location());
    }

    public static void registerItem(
            @NotNull Nexo nexo,
            @NotNull ItemCategoryBase category,
            @NotNull Location location,
            @NotNull ModelResource model
    ) {
        ItemBase item = new SimpleItem(model, category);
        nexo.registerFeature(item, location);
    }

    public static @NotNull ScreenBase<Text> registerItemsScreen(@NotNull Nexo nexo, @NotNull Location location, int count) {
        int startX = 88 - (count * 20 - 4) / 2;
        return nexo.registerFeature(new ScreenBase<>(() -> new InventoryRole(
                new InventoryRole.ItemInventory(
                        InventoryRole.Target.ENTITY,
                        "inventory",
                        (index, slotCount, slotWidth, slotHeight) -> index < count
                                ? new Vector2i(startX + index * 20, 75)
                                : new Vector2i(-1000, -1000),
                        18,
                        18,
                        (slot, graphics) -> {}
                )
        ), TextData.TEXT) {
            @Override
            public @NotNull Map<String, Material<?>> materials() {
                return Map.of();
            }
        }, location);
    }

}
