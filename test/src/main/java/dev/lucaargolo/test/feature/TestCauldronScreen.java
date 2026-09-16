package dev.lucaargolo.test.feature;

import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector2i;

import java.util.List;
import java.util.Map;

public final class TestCauldronScreen extends ScreenBase<Text> {

    public TestCauldronScreen() {
        super(() -> new InventoryRole(List.of(
            new InventoryRole.FluidInventory(
                InventoryRole.Target.OWNER,
                "fluid",
                InventoryRole.SlotDistribution.grid(1).margin(80, 18)
            ),
            new InventoryRole.ItemInventory(
                InventoryRole.Target.ENTITY,
                "inventory",
                ((InventoryRole.SlotDistribution) (index, slotCount, slotWidth, slotHeight) -> {
                    int column = index % 9;
                    if (index < 9) {
                        return new Vector2i(column * slotWidth, 58);
                    }
                    int row = (index - 9) / 9;
                    return new Vector2i(column * slotWidth, row * slotHeight);
                }).margin(8, 84)
            )
        )), TextData.TEXT);
    }

    @Override
    public @NotNull Map<String, Material<?>> materials() {
        return Map.of();
    }

}
