package dev.lucaargolo.nexo.unit.packet;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.packet.MinecraftPacketPayload;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class MinecraftPacketUnit<D, R extends PacketReceiver> extends PacketUnit<D, R> {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull D value;

    public MinecraftPacketUnit(@NotNull NexoMinecraft nexo, @NotNull PacketBase<D, R> feature, @Nullable Role role, @NotNull D value) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.value = Objects.requireNonNull(value, "value");
    }

    @Override
    public @NotNull D value() {
        return this.value;
    }

    @Override
    public void send(@NotNull PacketReceiver receiver) {
        Objects.requireNonNull(receiver, "receiver");
        PacketBase<?, ?> registered = MinecraftFeature.PACKET.lookup(this.feature.location());
        if (registered == null) {
            throw new IllegalArgumentException("Cannot send unregistered packet: " + this.feature.location());
        }
        this.nexo.sendMinecraftPacket(receiver, MinecraftPacketPayload.of(this.feature, this.value));
    }

}
