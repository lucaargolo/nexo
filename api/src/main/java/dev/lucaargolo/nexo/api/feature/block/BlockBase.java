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

    private final @Nullable Identity<? extends BlockBase> template;

    public BlockBase(@NotNull Identity<?> identity) {
        super(identity);
        this.template = null;
    }

    public BlockBase(@NotNull Identity<?> identity, @Nullable Identity<? extends BlockBase> template) {
        super(identity);
        this.template = template;
    }

    public BlockBase(@NotNull Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
        this.template = null;
    }

    public BlockBase(@NotNull Identity<?> identity, @NotNull Supplier<Role> role, @Nullable Identity<? extends BlockBase> template) {
        super(identity, role);
        this.template = template;
    }

    public @Nullable BlockBase template() {
        return this.template != null ? this.template.orElse(null) : null;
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
        BlockBase template = template();
        return template != null ? template.sound(type, block) : null;
    }

    public @Nullable Color color(@NotNull Key<Key.BlockColor> type, @NotNull BlockUnit block) {
        BlockBase template = template();
        return template != null ? template.color(type, block) : null;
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
        BlockBase template = template();
        return template != null ? template.hardness() : 0.0F;
    }

    public float resistance() {
        BlockBase template = template();
        return template != null ? template.resistance() : 0.0F;
    }

    public float friction() {
        BlockBase template = template();
        return template != null ? template.friction() : 0.4F;
    }

    public float traversability() {
        BlockBase template = template();
        return template != null ? template.traversability() : 1.0F;
    }

    public float stickiness() {
        BlockBase template = template();
        return template != null ? template.stickiness() : 0.0F;
    }

    public boolean replaceable() {
        BlockBase template = template();
        return template != null && template.replaceable();
    }

    public boolean flammable() {
        BlockBase template = template();
        return template != null && template.flammable();
    }

    public @Nullable Key<Key.BlockMobility> mobility() {
        BlockBase template = template();
        return template != null ? template.mobility() : null;
    }

    public float extractability(@NotNull BlockUnit block, @Nullable EntityUnit entity, @Nullable ItemUnit item) {
        BlockBase template = template();
        if (template != null) {
            return template.extractability(block, entity, item);
        }
        return item != null ? item.feature().extractability(item, entity, block) : 1.0F;
    }

}
