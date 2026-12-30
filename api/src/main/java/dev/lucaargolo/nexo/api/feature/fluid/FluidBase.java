package dev.lucaargolo.nexo.api.feature.fluid;

import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class FluidBase extends Feature<FluidBase, FluidUnit> implements DataInitializer {

    public FluidBase(@NotNull Feature.Identity<?> identity) {
        super(identity);
    }

    public FluidBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role) {
        super(identity, role);
    }

    @Override
    public final @NotNull Type<FluidBase, FluidUnit> type() {
        return Type.FLUID;
    }

    public abstract @NotNull Location sprite();

    public abstract @NotNull Color color(@NotNull FluidUnit unit);

    public @Nullable SoundUnit sound(@NotNull Key<Key.FluidSound> type, @NotNull FluidUnit unit) {
        return null;
    }

    public boolean evaporates(@NotNull WorldUnit world) {
        return false;
    }

    public @NotNull Light light(@NotNull FluidUnit unit) {
        return Light.NONE;
    }

}
