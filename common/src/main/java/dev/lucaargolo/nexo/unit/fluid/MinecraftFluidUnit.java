package dev.lucaargolo.nexo.unit.fluid;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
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
        super(nexo.minecraft(), feature, role);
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
    public <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        if (resolved instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(data)) {
            return Nexo.<D>type(constrained.valueClass()).cast(MinecraftUnit.getStateData(this.getState(), constrained));
        } else if (resolved instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to get non-initial constrained data " + resolved + " from MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to get non-constrained data " + resolved + " from MinecraftFluidUnit");
        }
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? MinecraftDataModifiers.apply(this, null, resolved, this.getBaseData(data)) : null;
    }

    @Override
    public <D> @NotNull FluidUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (resolved instanceof DataBase.Constrained<?> constrained && this.feature.initialData().contains(data)) {
            if (value == null) {
                throw new IllegalArgumentException("Constrained state data cannot be null: " + resolved);
            }
            FluidState state = MinecraftUnit.setStateData(this.getState(), constrained, value);
            if (world != null && position != null) {
                world.setFluid(position, state);
            }
            return this.setState(state);
        } else if (resolved instanceof DataBase.Constrained<?>) {
            throw new IllegalArgumentException("Tried to set non-initial constrained data " + resolved + " to MinecraftFluidUnit");
        } else {
            throw new IllegalArgumentException("Tried to set non-constrained data " + resolved + " to MinecraftFluidUnit");
        }
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? MinecraftDataModifiers.getModifiers(this, null, resolved) : List.of();
    }

    @Override
    public <D> @NotNull FluidUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (modifier.persistent()) {
            throw new IllegalArgumentException("Cannot add persistent modifier to MinecraftFluidUnit");
        }
        MinecraftDataModifiers.addTransient(this, resolved, modifier);
        return this;
    }

    @Override
    public <D> @NotNull FluidUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            MinecraftDataModifiers.removeTransient(this, resolved, id);
        }
        return this;
    }

    @Override
    public <D> @NotNull FluidUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            MinecraftDataModifiers.clearTransient(this, resolved);
        }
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
