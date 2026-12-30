package dev.lucaargolo.nexo.api.unit.fluid;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

@ApiStatus.NonExtendable
public abstract class FluidUnit extends Unit<FluidBase>  implements DataProvider<FluidUnit>, Stackable<FluidUnit> {

    @ApiStatus.Internal
    protected FluidUnit(@NotNull Nexo.Platform platform, @NotNull FluidBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public abstract @Nullable Vector3i position();

    public abstract boolean source();

}
