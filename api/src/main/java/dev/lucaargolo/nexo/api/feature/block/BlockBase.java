package dev.lucaargolo.nexo.api.feature.block;

import dev.lucaargolo.nexo.api.feature.*;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.nexo.api.util.math.Shape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.function.Supplier;

public abstract class BlockBase extends Feature<BlockBase, BlockUnit> implements ItemProvider, LootProvider, VaultFactory<BlockUnit>, RendererProvider<Graphics3D, BlockUnit>, TickerProvider<BlockUnit>, DataInitializer {

    private final @Nullable BlockBase template;

    public BlockBase() {
        this.template = null;
    }

    public BlockBase(@Nullable BlockBase template) {
        this.template = template;
    }

    public BlockBase(@NotNull Supplier<Role> role) {
        super(role);
        this.template = null;
    }

    public BlockBase(@NotNull Supplier<Role> role, @Nullable BlockBase template) {
        super(role);
        this.template = template;
    }

    public @Nullable BlockBase template() {
        return this.template;
    }

    @Override
    public final @NotNull Type<BlockBase, BlockUnit> type() {
        return Type.BLOCK;
    }

    public @NotNull Interaction onInteract(@NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location, @NotNull ItemUnit item) {
        return Interaction.PASS;
    }

    public void onPlace(@NotNull BlockUnit block, @Nullable EntityUnit entity, @NotNull ItemUnit item) {}

    public void onBreak(@NotNull BlockUnit block) {}

    public void onNeighborChange(@NotNull BlockUnit block, @NotNull Vector3i neighborPos) {}

    public @NotNull Shape shape(@NotNull Key<Key.BlockShape> type, @NotNull BlockUnit block, @Nullable EntityUnit entity) {
        return Shape.FULL;
    }

    public @NotNull Shape shape(@NotNull Key<Key.BlockShape> type, @NotNull BlockUnit block) {
        return this.shape(type, block, null);
    }

    public @Nullable SoundUnit sound(@NotNull Key<Key.BlockSound> type, @NotNull BlockUnit block) {
        return this.template != null ? this.template.sound(type, block) : null;
    }

    public @Nullable Color color(@NotNull Key<Key.BlockColor> type, @NotNull BlockUnit block) {
        return this.template != null ? this.template.color(type, block) : null;
    }

    public @NotNull Light light(@NotNull BlockUnit block) {
        return Light.NONE;
    }

    public float signal(@NotNull Key<Key.Signal> type, @NotNull BlockUnit block, @Nullable Orientation side) {
        return 0.0F;
    }

    public float signal(@NotNull Key<Key.Signal> type, @NotNull BlockUnit block) {
        return this.signal(type, block, null);
    }

    public float hardness() {
        return this.template != null ? this.template.hardness() : 0.0F;
    }

    public float resistance() {
        return this.template != null ? this.template.resistance() : 0.0F;
    }

    public float friction() {
        return this.template != null ? this.template.friction() : 0.4F;
    }

    public float traversability() {
        return this.template != null ? this.template.traversability() : 1.0F;
    }

    public float stickiness() {
        return this.template != null ? this.template.stickiness() : 0.0F;
    }

    public boolean replaceable() {
        return this.template != null && this.template.replaceable();
    }

    public boolean flammable() {
        return this.template != null && this.template.flammable();
    }

    public @Nullable Key<Key.BlockMobility> mobility() {
        return this.template != null ? this.template.mobility() : null;
    }

    public float extractability(@NotNull BlockUnit block, @Nullable EntityUnit entity, @Nullable ItemUnit item) {
        if (this.template != null) {
            return this.template.extractability(block, entity, item);
        }
        return item != null ? item.feature().extractability(item, entity, block) : 1.0F;
    }

}
