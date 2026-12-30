package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.ArrayData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.world.ClientMinecraftUniverse;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.ByteBuffer;

public record UniverseSyncPayload(@NotNull Location location, byte @Nullable [] encoded) {

    public static final @NotNull UniverseSyncPayload INITIAL = new UniverseSyncPayload(Location.of(Nexo.MOD_ID, "empty"), null);

    public static @NotNull DataBase<UniverseSyncPayload> data(@NotNull Feature.Identity<?> identity) {
        Nexo nexo = identity.nexo();
        return SimpleData.builder(INITIAL)
                .field("location", SimpleData.location(nexo), UniverseSyncPayload::location)
                .nullableField("encoded", ArrayData.bytes(nexo), UniverseSyncPayload::encoded)
                .apply(UniverseSyncPayload::new)
                .build(identity);
    }

    public static <D> @NotNull UniverseSyncPayload of(@NotNull DataBase<D> dataBase, @Nullable Object value) {
        byte[] encoded = null;
        if (value != null) {
            ByteBuffer buffer = dataBase.write(Nexo.<D>type(Object.class).cast(value));
            encoded = new byte[buffer.remaining()];
            buffer.get(encoded);
        }
        return new UniverseSyncPayload(dataBase.location(), encoded);
    }

    public static void handle(@NotNull PacketUnit<UniverseSyncPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        if (((NexoMinecraft) unit.nexo()).getSide().isClient() && receiver.universe() instanceof ClientMinecraftUniverse universe) {
            universe.handleSync(unit.value());
        }
    }

}
