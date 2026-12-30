package dev.lucaargolo.nexo.api.unit.particle;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@ApiStatus.NonExtendable
public abstract class EmitterUnit extends Unit<EmitterBase> {

    @ApiStatus.Internal
    protected EmitterUnit(@NotNull Nexo.Platform platform, @NotNull EmitterBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @NotNull UUID id();

    public abstract boolean isActive();

    public abstract void stop();

}
