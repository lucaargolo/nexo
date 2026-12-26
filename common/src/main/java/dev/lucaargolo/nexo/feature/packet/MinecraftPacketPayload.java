package dev.lucaargolo.nexo.feature.packet;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.util.Location;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public record MinecraftPacketPayload(@NotNull PacketBase<?, ?> packet, byte @NotNull [] data) implements CustomPacketPayload {

    private static final int MAX_DATA_SIZE = 1 << 20;

    public static final Type<MinecraftPacketPayload> TYPE = new Type<>(NexoMinecraft.rl(Location.of(Nexo.MOD_ID, "packet")));

    public static final StreamCodec<RegistryFriendlyByteBuf, MinecraftPacketPayload> CODEC = CustomPacketPayload.codec(
            MinecraftPacketPayload::encode,
            MinecraftPacketPayload::decode
    );

    @Override
    public @NotNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void encode(@NotNull RegistryFriendlyByteBuf buffer) {
        buffer.writeResourceLocation(NexoMinecraft.rl(packet.location()));
        if (data.length > MAX_DATA_SIZE) {
            throw new IllegalArgumentException("Packet data exceeds " + MAX_DATA_SIZE + " bytes: " + packet.location());
        }
        buffer.writeVarInt(data.length);
        buffer.writeBytes(data);
    }

    public static <D> @NotNull MinecraftPacketPayload of(@NotNull PacketBase<D, ?> packet, @NotNull D value) {
        return new MinecraftPacketPayload(packet, encode(packet, value));
    }

    private static @NotNull MinecraftPacketPayload decode(@NotNull RegistryFriendlyByteBuf buffer) {
        ResourceLocation id = buffer.readResourceLocation();
        Location location = NexoMinecraft.id(id);
        PacketBase<?, ?> packet = buffer.registryAccess().registryOrThrow(MinecraftPacket.REGISTRY).get(id);
        if (packet == null) {
            throw new IllegalArgumentException("Received unregistered packet: " + location);
        }
        int length = buffer.readVarInt();
        if (length < 0 || length > MAX_DATA_SIZE || length > buffer.readableBytes()) {
            throw new IllegalArgumentException("Invalid data length " + length + " for packet " + location);
        }
        byte[] data = new byte[length];
        buffer.readBytes(data);
        return new MinecraftPacketPayload(packet, data);
    }

    private static <D> byte @NotNull [] encode(@NotNull PacketBase<D, ?> packet, @NotNull D value) {
        ByteBuffer encoded = packet.encode(value);
        byte[] data = new byte[encoded.remaining()];
        encoded.get(data);
        return data;
    }

}
