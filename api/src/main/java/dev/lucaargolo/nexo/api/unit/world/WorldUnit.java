package dev.lucaargolo.nexo.api.unit.world;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public abstract class WorldUnit extends Unit<WorldBase> implements SideProvider, DataProvider<WorldUnit> {

    protected WorldUnit(@NotNull Nexo nexo, @NotNull WorldBase feature, @Nullable Role role) {
        super(nexo, feature, role);
    }

    public abstract @Nullable BlockUnit getBlock(@NotNull Vector3i pos);

    public abstract boolean setBlock(@NotNull Vector3i pos, @NotNull BlockUnit block);

    public abstract @Nullable FluidUnit getFluid(@NotNull Vector3i pos);

    public abstract boolean setFluid(@NotNull Vector3i pos, @NotNull FluidUnit fluid);

}
