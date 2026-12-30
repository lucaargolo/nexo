package dev.lucaargolo.nexo.api.unit.world.decoration;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

@ApiStatus.NonExtendable
public abstract class DecorationUnit extends Unit<DecorationBase> {

    @ApiStatus.Internal
    protected DecorationUnit(@NotNull Nexo.Platform platform, @NotNull DecorationBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public abstract @Nullable Vector3i position();

    public abstract @Nullable BlockUnit previous();

    public abstract boolean restore();

}
