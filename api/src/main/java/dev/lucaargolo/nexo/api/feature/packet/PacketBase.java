package dev.lucaargolo.nexo.api.feature.packet;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.util.function.Supplier;

public abstract class PacketBase<D, R extends PacketReceiver> extends Feature<PacketBase<D, R>, PacketUnit<D, R>> {

    private final @NotNull DataBase<D> data;
    private final @NotNull Class<R> receiverType;

    protected PacketBase(@NotNull DataBase<D> data, @NotNull Class<R> receiverType) {
        this.data = data;
        this.receiverType = receiverType;
    }

    protected PacketBase(@NotNull Supplier<Role> role, @NotNull DataBase<D> data, @NotNull Class<R> receiverType) {
        super(role);
        this.data = data;
        this.receiverType = receiverType;
    }

    public final @NotNull DataBase<D> data() {
        return data;
    }

    public final @NotNull Class<R> receiverType() {
        return receiverType;
    }

    @Override
    public final @NotNull Type<PacketBase<D, R>, PacketUnit<D, R>> type() {
        return Type.packet();
    }

    public abstract void handle(@NotNull PacketUnit<D, R> unit, @NotNull R receiver);

    @ApiStatus.Internal
    public final @NotNull ByteBuffer encode(@NotNull D value) {
        return data.write(value);
    }

    @ApiStatus.Internal
    public final @NotNull D decode(@NotNull ByteBuffer encoded) {
        return data.read(encoded);
    }

    @ApiStatus.Internal
    public final void dispatch(@NotNull PacketUnit<D, R> unit, @NotNull PacketReceiver receiver) {
        handle(unit, receiverType.cast(receiver));
    }

}
