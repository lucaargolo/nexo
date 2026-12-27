package dev.lucaargolo.nexo.api.feature.block;

import dev.lucaargolo.nexo.api.feature.*;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Interaction;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.Shape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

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

    public @NotNull Interaction onInteract(@NotNull BlockUnit block, @NotNull EntityUnit entity, @NotNull Vector3d location, @NotNull ItemUnit item) {
        return Interaction.PASS;
    }

    public void onPlace(@NotNull BlockUnit block, @Nullable EntityUnit entity, @NotNull ItemUnit item) {
    }

    public void onBreak(@NotNull BlockUnit block) {
    }

    public @NotNull Shape shape(@NotNull Location layer, @NotNull BlockUnit block, @Nullable EntityUnit entity) {
        return Shape.FULL;
    }

    public @NotNull Shape shape(@NotNull Location layer, @NotNull BlockUnit block) {
        return this.shape(layer, block, null);
    }

    public @Nullable SoundBase breakSound(@NotNull BlockUnit block) {
        return null;
    }

    public @Nullable SoundBase placeSound(@NotNull BlockUnit block) {
        return null;
    }

    public @Nullable SoundBase hitSound(@NotNull BlockUnit block) {
        return null;
    }

    public @Nullable SoundBase stepSound(@NotNull BlockUnit block) {
        return null;
    }

    public @Nullable SoundBase fallSound(@NotNull BlockUnit block) {
        return null;
    }

    public float soundVolume(@NotNull BlockUnit block) {
        return 1.0F;
    }

    public float soundPitch(@NotNull BlockUnit block) {
        return 1.0F;
    }

}
