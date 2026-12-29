package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public abstract class MinecraftFluidUnit extends FluidUnit implements DataModifierTargetMixed {

    protected final @NotNull NexoMinecraft nexo;
    protected final @Nullable MinecraftWorldUnit world;
    protected final @Nullable BlockPos position;

    private final boolean source;
    private @Nullable Map<Location, Map<Location, DataModifier<?>>> transientModifiers;

    protected MinecraftFluidUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull FluidBase feature,
            @Nullable Role role,
            @Nullable MinecraftWorldUnit world,
            @Nullable BlockPos position,
            boolean source
    ) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.world = world;
        this.position = position;
        this.source = source;
    }

    @Override
    public @Nullable MinecraftWorldUnit world() {
        return world;
    }

    @Override
    public @Nullable Vector3i position() {
        return this.position != null ? new Vector3i(this.position.getX(), this.position.getY(), this.position.getZ()) : null;
    }

    @Override
    public boolean source() {
        return this.source;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        return List.of();
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull DataBase<D> data) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            return Nexo.<D>type(constrained.valueClass()).cast(MinecraftUnit.getStateData(this.getState(), constrained));
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to get non-initial constrained data " + data + " from MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to get non-constrained data " + data + " from MinecraftFluidUnit");
        }
    }

    @Override
    public <D> @Nullable D getData(@NotNull DataBase<D> data) {
        return MinecraftDataModifiers.apply(this, null, data, this.getBaseData(data));
    }

    @Override
    public <D> @NotNull FluidUnit setData(@NotNull DataBase<D> data, @Nullable D value) {
        if (data instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(constrained)) {
            if (value == null) {
                throw new IllegalArgumentException("Constrained state data cannot be null: " + data);
            }
            FluidState state = MinecraftUnit.setStateData(this.getState(), constrained, value);
            if (world != null && position != null) {
                world.setFluid(position, state);
            }
            return this.setState(state);
        } else if (data instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to set non-initial constrained data " + data + " to MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to set non-constrained data " + data + " to MinecraftFluidUnit");
        }
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull DataBase<D> data) {
        return MinecraftDataModifiers.getModifiers(this, null, data);
    }

    @Override
    public <D> @NotNull FluidUnit addModifier(@NotNull DataBase<D> data, @NotNull DataModifier<D> modifier) {
        if (modifier.persistent()) {
            throw new IllegalArgumentException("Cannot add persistent modifier to MinecraftFluidUnit");
        }
        MinecraftDataModifiers.addTransient(this, data, modifier);
        return this;
    }

    @Override
    public <D> @NotNull FluidUnit removeModifier(@NotNull DataBase<D> data, @NotNull Location id) {
        MinecraftDataModifiers.removeTransient(this, data, id);
        return this;
    }

    @Override
    public <D> @NotNull FluidUnit clearModifiers(@NotNull DataBase<D> data) {
        MinecraftDataModifiers.clearTransient(this, data);
        return this;
    }

    @Override
    public @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create) {
        if (this.transientModifiers == null && create) {
            this.transientModifiers = new LinkedHashMap<>();
        }
        return this.transientModifiers;
    }

    public abstract @NotNull FluidState getState();

    public @Nullable Level level() {
        return world != null ? world.liveLevel() : null;
    }

    public @Nullable BlockPos blockPos() {
        return this.position;
    }

    protected abstract @NotNull MinecraftFluidUnit setState(@NotNull FluidState state);

}
