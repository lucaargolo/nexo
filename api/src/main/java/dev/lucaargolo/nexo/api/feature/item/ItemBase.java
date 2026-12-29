package dev.lucaargolo.nexo.api.feature.item;

import dev.lucaargolo.nexo.api.feature.*;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Interaction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.List;
import java.util.function.Supplier;

public abstract class ItemBase extends Feature<ItemBase, ItemUnit> implements ItemProvider, VaultFactory<ItemUnit>, RendererProvider<Graphics3D, ItemUnit>, TickerProvider<ItemUnit>, DataInitializer {

    public ItemBase() {}

    public ItemBase(@NotNull Supplier<Role> role) {
        super(role);
    }

    @Override
    public final @NotNull Type<ItemBase, ItemUnit> type() {
        return Type.ITEM;
    }

    @Override
    public @NotNull ItemBase item() {
        return this;
    }

    public @Nullable ItemCategoryBase category() {
        return null;
    }

    public @NotNull Interaction onUse(@NotNull ItemUnit item, @NotNull WorldUnit world, @NotNull EntityUnit entity) {
        return Interaction.PASS;
    }

    public @NotNull Interaction onUseOnBlock(@NotNull ItemUnit item, @NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location) {
        return Interaction.PASS;
    }

    public void appendTooltip(@NotNull ItemUnit item, @NotNull List<@NotNull Text> tooltip) {}

    public float extractability(@NotNull ItemUnit item, @Nullable EntityUnit entity, @NotNull BlockUnit block) {
        return 1.0F;
    }

}
