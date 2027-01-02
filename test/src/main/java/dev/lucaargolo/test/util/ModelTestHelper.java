package dev.lucaargolo.test.util;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;

import static java.util.Objects.requireNonNull;

public final class ModelTestHelper {

    private ModelTestHelper() {}

    public static @NotNull Resource<Model> model(@NotNull Nexo nexo, @NotNull Location location) {
        return requireNonNull(nexo.resources().get(Resource.Type.MODEL, location, nexo.minecraft().v1211()), "Missing model resource: " + location);
    }

    public static void registerBlock(
            @NotNull Nexo nexo,
            @NotNull Feature.Identity<? extends ItemCategoryBase> category,
            @NotNull Location location,
            @NotNull Resource<Model> model
    ) {
        Feature.Identity<BlockBase> block = nexo.features().register(Feature.Type.BLOCK, location, id -> new SimpleBlock(id, model));
        nexo.features().register(Feature.Type.ITEM, block.location(), id -> new BlockItem(id, block, category));
    }

    public static void registerItem(
            @NotNull Nexo nexo,
            @NotNull Feature.Identity<? extends ItemCategoryBase> category,
            @NotNull Location location,
            @NotNull Resource<Model> model
    ) {
        nexo.features().register(Feature.Type.ITEM, location, id -> new SimpleItem(id, model, category));
    }

    public static @NotNull Feature.Identity<ScreenBase<Text>> registerItemsScreen(@NotNull Nexo nexo, @NotNull Location location, int count) {
        int startX = 88 - (count * 20 - 4) / 2;
        return nexo.features().register(Feature.Type.<Text>screen(), location, id -> new ScreenBase<>(id, () -> new InventoryRole(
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
        ), TextData.get(nexo)) {});
    }

}
