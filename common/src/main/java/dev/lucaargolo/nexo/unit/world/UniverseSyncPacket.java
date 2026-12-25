package dev.lucaargolo.nexo.unit.world;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.packet.Packet;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public final class UniverseSyncPacket extends Packet<UniverseSyncPacket.Payload, EntityUnit> {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull PayloadData payloadData;

    public UniverseSyncPacket(@NotNull NexoMinecraft nexo, @NotNull PayloadData data) {
        super(data, EntityUnit.class);
        this.nexo = nexo;
        this.payloadData = data;
    }

    @SuppressWarnings("unchecked")
    public <D> void send(@NotNull PacketReceiver receiver, @NotNull DataBase<D> data, @Nullable Object value) {
        byte[] encoded = null;
        if (value != null) {
            ByteBuffer buffer = data.write((D) value);
            encoded = new byte[buffer.remaining()];
            buffer.get(encoded);
        }
        this.payloadData.outgoing.set(new Payload(data.location(), encoded));
        try {
            this.nexo.sendPacket(receiver, this);
        } finally {
            this.payloadData.outgoing.remove();
        }
    }

    @Override
    public void handle(@NotNull EntityUnit receiver) {
        if (!this.nexo.getSide().isClient()) {
            return;
        }
        Payload payload = this.value();
        DataBase<?> data = this.nexo.getFeature(Feature.Type.data(), payload.location());
        Object decoded = data != null && payload.encoded() != null ? data.read(ByteBuffer.wrap(payload.encoded())) : null;
        this.nexo.applyClientUniverseSync(payload.location(), decoded);
    }

    public record Payload(@NotNull Location location, byte @Nullable [] encoded) {

    }

    public static final class PayloadData extends DataBase<Payload> {

        private static final Payload EMPTY = new Payload(Location.of(NexoMinecraft.MOD_ID, "empty"), null);
        private final ThreadLocal<Payload> outgoing = new ThreadLocal<>();

        @Override
        public @NotNull Payload initial() {
            Payload pending = this.outgoing.get();
            return pending != null ? pending : EMPTY;
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull Payload value) {
            byte[] locBytes = value.location().toString().getBytes(StandardCharsets.UTF_8);
            byte[] encoded = value.encoded();
            int len = encoded != null ? encoded.length : -1;
            ByteBuffer buffer = ByteBuffer.allocate(8 + locBytes.length + Math.max(len, 0));
            buffer.putInt(locBytes.length).put(locBytes).putInt(len);
            if (encoded != null) {
                buffer.put(encoded);
            }
            buffer.flip();
            return buffer;
        }

        @Override
        public @NotNull Payload read(@NotNull ByteBuffer buffer) {
            byte[] locBytes = new byte[buffer.getInt()];
            buffer.get(locBytes);
            int len = buffer.getInt();
            byte[] encoded = null;
            if (len >= 0) {
                encoded = new byte[len];
                buffer.get(encoded);
            }
            return new Payload(Location.parse(new String(locBytes, StandardCharsets.UTF_8)), encoded);
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull Payload value) {
            return new JsonObject();
        }

        @Override
        public @NotNull Payload deserialize(@NotNull JsonElement element) {
            return EMPTY;
        }

    }

}
