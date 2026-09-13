package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import dev.lucaargolo.nexo.unit.MinecraftCauldronFluidVault;
import dev.lucaargolo.nexo.unit.MinecraftContainerVault;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.*;

public final class MinecraftFluidUnit extends FluidUnit implements MinecraftUnit<FluidState> {

    private final @NotNull NexoMinecraft nexo;

    private final @Nullable Level level;
    private final @Nullable BlockPos position;

    private final @NotNull FluidState state;

    public MinecraftFluidUnit(@NotNull NexoMinecraft nexo, @NotNull FluidBase feature, @Nullable Role role, @Nullable Level level, @Nullable BlockPos position, @NotNull FluidState state) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.level = level;
        this.position = position;
        this.state = state;
    }

    public @NotNull FluidState get() {
        return this.state;
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.level != null ? this.nexo.levelToUnit(this.level) : null;
    }

    @Override
    public @Nullable Vector3i position() {
        return this.position != null ? new Vector3i(this.position.getX(), this.position.getY(), this.position.getZ()) : null;
    }

    @Override
    public int maxAmount() {
        return FluidState.AMOUNT_FULL;
    }

    @Override
    public int amount() {
        return this.state.getAmount();
    }

    @Override
    public void increment(int amount, int divisor) {
        //TODO: Make it so increment and decrement return a mutated unit instead of modifying the unit directly
    }

    @Override
    public void decrement(int amount, int divisor) {
        //TODO: Make it so increment and decrement return a mutated unit instead of modifying the unit directly
    }

    @Override
    public int divisor() {
        return FluidState.AMOUNT_FULL;
    }

    @Override
    public @NotNull FluidUnit copy() {
        return this;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        return List.of();
    }

    @Override
    public <D> D getData(@NotNull DataBase<D> data) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            return data.cast(MinecraftUnit.getStateData(this.state, constrained));
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to get non-initial constrained data " + data + " from MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to get non-constrained data " + data + " from MinecraftFluidUnit");
        }
    }

    @NotNull
    @Override
    public <D> FluidUnit setData(@NotNull DataBase<D> data, @Nullable D d) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            FluidState state = MinecraftUnit.setStateData(this.state, constrained, d);
            if (this.level != null && this.position != null) {
                MinecraftWorldUnit.setFluid(this.level, this.position, state);
            }
            return this.nexo.stateToUnit(state);
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to set non-initial constrained data " + data + " to MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to set non-constrained data " + data + " to MinecraftFluidUnit");
        }
    }

}
