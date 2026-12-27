package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FabricMinecraftFluidUnit extends MinecraftFluidUnit implements MinecraftUnit<FluidVariant> {

    public static final int DIVISOR = Math.toIntExact(FluidConstants.BUCKET);

    private final @NotNull FluidVariant variant;
    private final int amount;

    public FabricMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidState state
    ) {
        this(nexo, feature, role, world, position, variant(state), amount(state), state.isSource());
    }

    public FabricMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidVariant variant,
            long amount
    ) {
        this(nexo, feature, role, world, position, variant, amount, !variant.isBlank() && amount >= DIVISOR);
    }

    public FabricMinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            @NotNull FluidVariant variant,
            long amount,
            boolean source
    ) {
        super(nexo, feature, role, world, position, source);
        if (amount < 0 || amount > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Fluid amount exceeds Fabric droplet range");
        }
        if (variant.isBlank() && amount != 0) {
            throw new IllegalArgumentException("A blank FluidVariant cannot carry fluid");
        }
        this.variant = amount == 0 ? FluidVariant.blank() : variant;
        this.amount = Math.toIntExact(amount);
    }

    @Override
    public int amount() {
        return this.amount;
    }

    @Override
    public @NotNull FluidVariant get() {
        return this.variant;
    }

    @Override
    public int maxAmount() {
        return Integer.MAX_VALUE;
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
        return new FabricMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, this.variant, this.amount, this.source());
    }

    @Override
    public @NotNull FluidState getState() {
        if (this.variant.isBlank()) {
            return Fluids.EMPTY.defaultFluidState();
        }
        Fluid fluid = this.variant.getFluid();
        if (!(fluid instanceof FlowingFluid flowing)) {
            throw new IllegalArgumentException("Fluid " + this.feature.location() + " does not support state mutations");
        }
        long numerator = (long) this.amount * FluidState.AMOUNT_FULL;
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
        return this == object || object instanceof FabricMinecraftFluidUnit unit && this.variant.equals(unit.variant);
    }

    @Override
    public int hashCode() {
        return this.variant.hashCode();
    }

    @Override
    protected @NotNull MinecraftFluidUnit setState(@NotNull FluidState state) {
        return new FabricMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, state);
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
            throw new IllegalArgumentException("Fluid amount cannot be represented by Fabric droplets");
        }
        long changedAmount = numerator / divisor;
        long result = increment ? (long) this.amount + changedAmount : this.amount - changedAmount;
        if (result < 0) {
            throw new IllegalArgumentException("Fluid amount cannot be negative");
        }
        if (result > this.maxAmount()) {
            throw new IllegalArgumentException("Fluid amount exceeds Fabric droplet range");
        }
        if (result == this.amount) {
            return this;
        }
        return new FabricMinecraftFluidUnit(this.nexo, this.feature, this.role, this.world, this.position, this.variant, result);
    }

    public static @NotNull FabricMinecraftFluidUnit fromVariant(@NotNull NexoMinecraft nexo, @NotNull FluidVariant variant, long amount) {
        FluidBase feature = MinecraftFeature.FLUID.convert(nexo, variant.isBlank() ? Fluids.WATER : variant.getFluid());
        return new FabricMinecraftFluidUnit(nexo, feature, feature.role(), null, null, variant, amount);
    }

    private static @NotNull FluidVariant variant(@NotNull FluidState state) {
        if (state.isEmpty()) {
            return FluidVariant.blank();
        }
        Fluid fluid = state.getType() instanceof FlowingFluid flowing ? flowing.getSource() : state.getType();
        return FluidVariant.of(fluid);
    }

    private static int amount(@NotNull FluidState state) {
        if (state.isEmpty()) {
            return 0;
        }
        long numerator = (long) state.getAmount() * FluidConstants.BUCKET;
        if (numerator % FluidState.AMOUNT_FULL != 0) {
            throw new IllegalArgumentException("FluidState amount cannot be represented by Fabric droplets");
        }
        return Math.toIntExact(numerator / FluidState.AMOUNT_FULL);
    }

}
