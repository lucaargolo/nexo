package dev.lucaargolo.nexo.api.unit.packet;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public abstract class PacketUnit<D, R extends PacketReceiver> extends Unit<PacketBase<D, R>> {

    @ApiStatus.Internal
    protected PacketUnit(@NotNull Nexo.Platform platform, @NotNull PacketBase<D, R> feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @NotNull D value();

    public abstract void send(@NotNull PacketReceiver receiver);

}
