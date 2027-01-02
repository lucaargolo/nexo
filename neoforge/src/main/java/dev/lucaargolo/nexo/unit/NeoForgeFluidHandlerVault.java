package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.unit.fluid.NeoForgeMinecraftFluidUnit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;
import java.util.Objects;
import java.util.stream.IntStream;

public class NeoForgeFluidHandlerVault implements Vault<FluidUnit> {

    protected final @NotNull NexoMinecraft nexo;
    protected final @NotNull IFluidHandler handler;
    protected final @NotNull FluidUnit empty;
    protected final @Nullable ItemStack itemStack;

    public NeoForgeFluidHandlerVault(@NotNull NexoMinecraft nexo, @NotNull IFluidHandler handler) {
        this(nexo, handler, null);
    }

    public NeoForgeFluidHandlerVault(@NotNull NexoMinecraft nexo, @NotNull IFluidHandler handler, @Nullable ItemStack itemStack) {
        this.nexo = nexo;
        this.handler = handler;
        FluidUnit water = Objects.requireNonNull(nexo.units().create(MinecraftFeature.FLUID.convert(nexo, Fluids.WATER).identity()));
        this.empty = water.decrement(water.amount(), water.divisor());
        this.itemStack = itemStack;
    }

    public @NotNull IFluidHandler handler() {
        return this.handler;
    }

    public @Nullable ItemStack itemStack() {
        return this.itemStack;
    }

    @Override
    public @NotNull FluidUnit empty() {
        return this.empty.copy();
    }

    @Override
    public boolean isEmpty() {
        return !this.canExtract();
    }

    @Override
    public boolean canInsert() {
        return this.handler.getTanks() > 0;
    }

    @Override
    public int insert(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Insertion amount cannot be negative");
        }
        if (max == 0 || !this.canInsert()) {
            return 0;
        }
        FluidStack request = this.stack(value, max);
        if (request.isEmpty()) {
            return 0;
        }

        int accepted = this.handler.fill(request, IFluidHandler.FluidAction.SIMULATE);
        int amount = apiAmount(accepted, value.divisor());
        if (amount == 0) {
            return 0;
        }
        if (!simulate) {
            int executed = this.handler.fill(this.stack(value, amount), IFluidHandler.FluidAction.EXECUTE);
            amount = apiAmount(executed, value.divisor());
        }
        return amount;
    }

    @Override
    public boolean canExtract() {
        for (int tank = 0; tank < this.handler.getTanks(); tank++) {
            if (!this.handler.getFluidInTank(tank).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int extract(@NotNull FluidUnit value, int max, boolean simulate) {
        if (max < 0) {
            throw new IllegalArgumentException("Extraction amount cannot be negative");
        }
        if (max == 0 || !this.canExtract()) {
            return 0;
        }
        FluidStack request = this.stack(value, max);
        if (request.isEmpty()) {
            return 0;
        }

        FluidStack drained = this.handler.drain(request, IFluidHandler.FluidAction.SIMULATE);
        int amount = drained.isEmpty() ? 0 : apiAmount(drained.getAmount(), value.divisor());
        if (amount == 0) {
            return 0;
        }
        if (!simulate) {
            FluidStack executed = this.handler.drain(this.stack(value, amount), IFluidHandler.FluidAction.EXECUTE);
            amount = executed.isEmpty() ? 0 : apiAmount(executed.getAmount(), value.divisor());
        }
        return amount;
    }

    @Override
    public void clear() {
        for (int tank = 0; tank < this.handler.getTanks(); tank++) {
            FluidStack stack = this.handler.getFluidInTank(tank).copy();
            if (stack.isEmpty()) {
                continue;
            }
            FluidStack drained = this.handler.drain(stack, IFluidHandler.FluidAction.EXECUTE);
            if (drained.getAmount() != stack.getAmount()) {
                throw new IllegalStateException("Could not clear NeoForge fluid handler tank " + tank);
            }
        }
    }

    @Override
    public int maxStackAmount() {
        return Integer.MAX_VALUE;
    }

    @Override
    public @NotNull Iterator<FluidUnit> iterator() {
        return IntStream.range(0, this.handler.getTanks())
                .mapToObj(tank -> this.unit(this.handler.getFluidInTank(tank)))
                .iterator();
    }

    protected @NotNull FluidUnit unit(@NotNull FluidStack stack) {
        if (stack.isEmpty()) {
            return this.empty();
        }
        if (!stack.isComponentsPatchEmpty()) {
            throw new IllegalArgumentException(this.getClass().getSimpleName() + " does not support fluid components");
        }
        return NeoForgeMinecraftFluidUnit.fromStack(this.nexo, stack);
    }

    protected @NotNull FluidStack stack(@NotNull FluidUnit value, int amount) {
        if (amount == 0) {
            return FluidStack.EMPTY;
        }
        long millibuckets = externalAmount(value.divisor(), amount);
        if (millibuckets < 0) {
            return FluidStack.EMPTY;
        }
        if (value instanceof NeoForgeMinecraftFluidUnit unit) {
            FluidStack stack = unit.get().copy();
            stack.setAmount(Math.toIntExact(millibuckets));
            return stack;
        }
        Fluid fluid = MinecraftFeature.FLUID.convert(value.feature());
        return new FluidStack(fluid, Math.toIntExact(millibuckets));
    }

    public static @Nullable <U extends Unit<?>> Vault<U> create(@NotNull NexoMinecraft nexo, @NotNull Class<U> type, @Nullable IFluidHandler handler) {
        return create(nexo, type, handler, null);
    }

    public static @Nullable <U extends Unit<?>> Vault<U> create(
            @NotNull NexoMinecraft nexo,
            @NotNull Class<U> type,
            @Nullable IFluidHandler handler,
            @Nullable ItemStack itemStack
    ) {
        if (handler == null) {
            return null;
        }
        if (type != FluidUnit.class) {
            throw new IllegalArgumentException("Tried to create non FluidUnit NeoForgeFluidHandlerVault");
        }
        return Nexo.<Vault<U>>type(Vault.class).cast(new NeoForgeFluidHandlerVault(nexo, handler, itemStack));
    }

    protected static long externalAmount(int divisor, long amount) {
        if (divisor <= 0 || amount < 0) {
            throw new IllegalArgumentException("Fluid divisor must be positive and amount cannot be negative");
        }
        long numerator = Math.multiplyExact(amount, FluidType.BUCKET_VOLUME);
        return numerator % divisor == 0 ? numerator / divisor : -1;
    }

    protected static int apiAmount(int externalAmount, int divisor) {
        if (externalAmount < 0 || divisor <= 0) {
            throw new IllegalArgumentException("Fluid external amount must be non-negative and divisor must be positive");
        }
        long numerator = (long) externalAmount * divisor;
        if (numerator % FluidType.BUCKET_VOLUME != 0) {
            return 0;
        }
        return Math.toIntExact(numerator / FluidType.BUCKET_VOLUME);
    }

}
