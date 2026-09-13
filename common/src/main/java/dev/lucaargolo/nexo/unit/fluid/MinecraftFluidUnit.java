package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeatureType;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.List;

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
    public @NotNull FluidUnit increment(int amount, int divisor) {
        return this.change(amount, divisor, true);
    }

    @Override
    public @NotNull FluidUnit decrement(int amount, int divisor) {
        return this.change(amount, divisor, false);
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

    private @NotNull FluidUnit change(int amount, int divisor, boolean increment) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("Fluid divisor must be positive");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Fluid amount cannot be negative");
        }
        long numerator = (long) amount * this.divisor();
        if (numerator % divisor != 0) {
            throw new IllegalArgumentException("Fluid amount cannot be represented by FluidState");
        }
        long changedAmount = numerator / divisor;
        long result = increment ? (long) this.amount() + changedAmount : this.amount() - changedAmount;
        if (result < 0) {
            throw new IllegalArgumentException("Fluid amount cannot be negative");
        }
        if (result > this.maxAmount()) {
            throw new IllegalArgumentException("Fluid amount exceeds FluidState range");
        }
        if (result == this.amount()) {
            return this;
        }
        return new MinecraftFluidUnit(this.nexo, this.feature, this.role, this.level, this.position, this.state((int) result));
    }

    private @NotNull FluidState state(int amount) {
        if (amount == 0) {
            return Fluids.EMPTY.defaultFluidState();
        }
        Fluid fluid = this.state.isEmpty() ? MinecraftFeatureType.FLUID.convert(this.feature) : this.state.getType();
        if (!(fluid instanceof FlowingFluid flowing)) {
            throw new IllegalArgumentException("Fluid " + this.feature.location() + " does not support state mutations");
        }
        boolean falling = this.state.hasProperty(FlowingFluid.FALLING) && this.state.getValue(FlowingFluid.FALLING);
        return amount == FluidState.AMOUNT_FULL ? flowing.getSource(falling) : flowing.getFlowing(amount, falling);
    }

}
