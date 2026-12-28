package dev.lucaargolo.nexo.api.feature.block;

import dev.lucaargolo.nexo.api.feature.*;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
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

    public BlockBase() {

    }

    public BlockBase(@NotNull Supplier<Role> role) {
        super(role);
    }

    @Override
    public final @NotNull Type<BlockBase, BlockUnit> type() {
        return Type.BLOCK;
    }

    public @NotNull Interaction onInteract(
            @NotNull BlockUnit block,
            @NotNull EntityUnit entity,
            @NotNull Vector3d location,
            @NotNull ItemUnit item
    ) {
        return Interaction.PASS;
    }

    public void onPlace(@NotNull BlockUnit block, @Nullable EntityUnit entity, @NotNull ItemUnit item) {
    }

    public void onBreak(@NotNull BlockUnit block) {
    }

    public void onNeighborChange(@NotNull BlockUnit block, @NotNull Vector3i neighborPos) {
    }

    public @NotNull Shape shape(@NotNull Key<Key.BlockShape> type, @NotNull BlockUnit block, @Nullable EntityUnit entity) {
        return Shape.FULL;
    }

    public @NotNull Shape shape(@NotNull Key<Key.BlockShape> type, @NotNull BlockUnit block) {
        return this.shape(type, block, null);
    }

    public @Nullable SoundUnit sound(@NotNull Key<Key.BlockSound> type, @NotNull BlockUnit block) {
        return null;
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

}
