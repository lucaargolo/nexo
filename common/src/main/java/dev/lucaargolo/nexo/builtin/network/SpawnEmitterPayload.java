package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

import java.util.UUID;

public record SpawnEmitterPayload(@NotNull UUID id, @NotNull Location emitter, @NotNull Vector3d pos, int attachedEntityId, boolean force) {

    public static final @NotNull SpawnEmitterPayload INITIAL = new SpawnEmitterPayload(
            new UUID(0L, 0L),
            Location.of(Nexo.MOD_ID, "empty"),
            new Vector3d(),
            -1,
            false
    );

    public static @NotNull DataBase<SpawnEmitterPayload> data(@NotNull Feature.Identity<?> identity) {
        Nexo nexo = identity.nexo();
        return SimpleData.builder(INITIAL)
                .field("id", SimpleData.uuid(nexo), SpawnEmitterPayload::id)
                .field("emitter", SimpleData.location(nexo), SpawnEmitterPayload::emitter)
                .field("pos", SimpleData.vector3d(nexo), SpawnEmitterPayload::pos)
                .field("attachedEntityId", IntegerData.get(nexo), SpawnEmitterPayload::attachedEntityId)
                .field("force", BooleanData.get(nexo), SpawnEmitterPayload::force)
                .apply(SpawnEmitterPayload::new)
                .build(identity);
    }

    public static void handle(@NotNull PacketUnit<SpawnEmitterPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        ((NexoMinecraft) unit.nexo()).getParticleHandler().handleClientSpawnEmitter(unit.value());
    }

}
