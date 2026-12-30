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
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.List;
import java.util.function.Supplier;

public abstract class ItemBase extends Feature<ItemBase, ItemUnit> implements ItemProvider, VaultFactory<ItemUnit>, RendererProvider<Graphics3D, ItemUnit>, TickerProvider<ItemUnit>, DataInitializer {

    private final @Nullable Identity<? extends ItemBase> template;

    public ItemBase(@NotNull Identity<?> identity) {
        super(identity);
        this.template = null;
    }

    public ItemBase(@NotNull Identity<?> identity, @Nullable Identity<? extends ItemBase> template) {
        super(identity);
        this.template = template;
    }

    public ItemBase(@NotNull Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
        this.template = null;
    }

    public ItemBase(@NotNull Identity<?> identity, @NotNull Supplier<Role> role, @Nullable Identity<? extends ItemBase> template) {
        super(identity, role);
        this.template = template;
    }

    public @Nullable ItemBase template() {
        return this.template != null ? this.template.orElse(null) : null;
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

    public int maxAmount() {
        ItemBase template = template();
        return template != null ? template.maxAmount() : 64;
    }

    public int durability() {
        ItemBase template = template();
        return template != null ? template.durability() : 0;
    }

    public @Nullable Key<Key.ItemRarity> rarity() {
        ItemBase template = template();
        return template != null ? template.rarity() : null;
    }

    public boolean fireproof() {
        ItemBase template = template();
        return template != null && template.fireproof();
    }

    public @Nullable ItemBase remainder() {
        ItemBase template = template();
        return template != null ? template.remainder() : null;
    }

    public float extractability(@NotNull ItemUnit item, @Nullable EntityUnit entity, @NotNull BlockUnit block) {
        ItemBase template = template();
        return template != null ? template.extractability(item, entity, block) : 1.0F;
    }

}
