package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NeoForgeMinecraftFluidUnit extends MinecraftFluidUnit implements MinecraftUnit<FluidStack> {

    public static final int DIVISOR = FluidType.BUCKET_VOLUME;

    private final @NotNull FluidStack stack;

    public NeoForgeMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidState state
    ) {
        this(nexo, feature, role, world, position, stack(state), state.isSource());
    }

    public NeoForgeMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidStack stack
    ) {
        this(nexo, feature, role, world, position, stack, !stack.isEmpty() && stack.getAmount() >= DIVISOR);
    }

    public NeoForgeMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidStack stack,
            boolean source
    ) {
        super(nexo, feature, role, world, position, source);
        this.stack = stack.isEmpty() ? FluidStack.EMPTY : stack.copy();
    }

    @Override
    public @NotNull FluidStack get() {
        return this.stack;
    }

    @Override
    public int maxAmount() {
        return Integer.MAX_VALUE;
    }

    @Override
    public int amount() {
        return this.stack.getAmount();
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
        return DIVISOR;
    }

    @Override
    public @NotNull FluidUnit copy() {
        return new NeoForgeMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, this.stack, this.source());
    }

    @Override
    public @NotNull FluidState getState() {
        if (this.stack.isEmpty()) {
            return Fluids.EMPTY.defaultFluidState();
        }
        Fluid fluid = this.stack.getFluid();
        if (!(fluid instanceof FlowingFluid flowing)) {
            throw new IllegalArgumentException("Fluid " + this.feature.location() + " does not support state mutations");
        }
        long numerator = (long) this.amount() * FluidState.AMOUNT_FULL;
        if (numerator % this.divisor() != 0) {
            throw new IllegalArgumentException("Fluid amount cannot be represented by FluidState");
        }
        int amount = Math.toIntExact(numerator / this.divisor());
        if (amount <= 0 || amount > FluidState.AMOUNT_FULL) {
            throw new IllegalArgumentException("Fluid amount exceeds FluidState range");
        }
        return amount == FluidState.AMOUNT_FULL ? flowing.getSource(false) : flowing.getFlowing(amount, false);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof NeoForgeMinecraftFluidUnit unit)) {
            return false;
        }
        if (this.stack.isEmpty() && unit.stack.isEmpty()) {
            return true;
        }
        return FluidStack.isSameFluidSameComponents(this.stack, unit.stack);
    }

    @Override
    public int hashCode() {
        return this.stack.isEmpty() ? 0 : FluidStack.hashFluidAndComponents(this.stack);
    }

    @Override
    protected @NotNull MinecraftFluidUnit setState(@NotNull FluidState state) {
        return new NeoForgeMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, state);
    }

    private @NotNull FluidUnit change(int amount, int divisor, boolean increment) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("Fluid divisor must be positive");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Fluid amount cannot be negative");
        }
        long numerator = Math.multiplyExact((long) amount, this.divisor());
        if (numerator % divisor != 0) {
            throw new IllegalArgumentException("Fluid amount cannot be represented by NeoForge millibuckets");
        }
        long changedAmount = numerator / divisor;
        long result = increment ? (long) this.amount() + changedAmount : this.amount() - changedAmount;
        if (result < 0) {
            throw new IllegalArgumentException("Fluid amount cannot be negative");
        }
        if (result > this.maxAmount()) {
            throw new IllegalArgumentException("Fluid amount exceeds NeoForge millibucket range");
        }
        if (result == this.amount()) {
            return this;
        }
        FluidStack stack = this.stack.copy();
        stack.setAmount(Math.toIntExact(result));
        return new NeoForgeMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, stack);
    }

    public static @NotNull NeoForgeMinecraftFluidUnit fromStack(@NotNull NexoMinecraft nexo, @NotNull FluidStack stack) {
        FluidBase feature = MinecraftFeature.FLUID.convert(nexo, stack.isEmpty() ? Fluids.WATER : stack.getFluid());
        return new NeoForgeMinecraftFluidUnit(nexo, feature, feature.role(), null, null, stack);
    }

    private static @NotNull FluidStack stack(@NotNull FluidState state) {
        if (state.isEmpty()) {
            return FluidStack.EMPTY;
        }
        long numerator = (long) state.getAmount() * FluidType.BUCKET_VOLUME;
        if (numerator % FluidState.AMOUNT_FULL != 0) {
            throw new IllegalArgumentException("FluidState amount cannot be represented by NeoForge millibuckets");
        }
        Fluid fluid = state.getType() instanceof FlowingFluid flowing ? flowing.getSource() : state.getType();
        return new FluidStack(fluid, Math.toIntExact(numerator / FluidState.AMOUNT_FULL));
    }

}
