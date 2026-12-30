package dev.lucaargolo.nexo.api.unit;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public abstract class Unit<F extends Feature<?, ?>> {

    protected final @NotNull Nexo nexo;
    protected final @NotNull F feature;
    protected final @Nullable Role role;

    @ApiStatus.Internal
    protected Unit(@NotNull Nexo.Platform platform, @NotNull F feature, @Nullable Role role) {
        if (!platform.nexo().validate(platform)) {
            throw new IllegalStateException("Unit " + getClass().getName() + " is not valid for current platform");
        }
        this.nexo = platform.nexo();
        this.feature = feature;
        this.role = role;
    }

    public @NotNull Nexo nexo() {
        return nexo;
    }

    public @NotNull F feature() {
        return feature;
    }

    public @Nullable Role role() {
        return role;
    }

    public <C extends Role> boolean has(@NotNull Class<C> type) {
        return type.isInstance(role());
    }

    public @NotNull <C extends Role> C get(@NotNull Class<C> type) {
        Role role = role();
        if (type.isInstance(role)) {
            return type.cast(role);
        }
        if (role == null) {
            throw new IllegalArgumentException("Unit for feature " + feature.location() + " has no role configured");
        }
        throw new IllegalArgumentException("Unit for feature " + feature.location() + " does not have role type " + type.getName() + ", found " + role.getClass().getName());
    }

}
