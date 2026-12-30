package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.ColorData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.LongData;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.unit.particle.MinecraftParticleUnit;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3f;

public record SpawnParticlePayload(
        @NotNull Location particle,
        @NotNull Vector3d pos,
        @NotNull Vector3d velocity,
        int count,
        @NotNull Vector3d spread,
        boolean force,
        @NotNull Color color,
        @NotNull Vector3f scale,
        int lifetime,
        long seed
) {

    public static final @NotNull SpawnParticlePayload INITIAL = new SpawnParticlePayload(
            Location.of(Nexo.MOD_ID, "empty"),
            new Vector3d(),
            new Vector3d(),
            1,
            new Vector3d(),
            false,
            Color.WHITE,
            new Vector3f(0.2F, 0.2F, 0.2F),
            20,
            0L
    );

    public static @NotNull DataBase<SpawnParticlePayload> data(@NotNull Feature.Identity<?> identity) {
        Nexo nexo = identity.nexo();
        return SimpleData.builder(INITIAL)
                .field("particle", SimpleData.location(nexo), SpawnParticlePayload::particle)
                .field("pos", SimpleData.vector3d(nexo), SpawnParticlePayload::pos)
                .field("velocity", SimpleData.vector3d(nexo), SpawnParticlePayload::velocity)
                .field("count", IntegerData.get(nexo), SpawnParticlePayload::count)
                .field("spread", SimpleData.vector3d(nexo), SpawnParticlePayload::spread)
                .field("force", BooleanData.get(nexo), SpawnParticlePayload::force)
                .field("color", ColorData.get(nexo), SpawnParticlePayload::color)
                .field("scale", SimpleData.vector3f(nexo), SpawnParticlePayload::scale)
                .field("lifetime", IntegerData.get(nexo), SpawnParticlePayload::lifetime)
                .field("seed", LongData.get(nexo), SpawnParticlePayload::seed)
                .apply(SpawnParticlePayload::new)
                .build(identity);
    }

    public static @NotNull SpawnParticlePayload from(@NotNull MinecraftParticleUnit unit, int count, @NotNull Vector3d spread, boolean force) {
        return new SpawnParticlePayload(
                unit.feature().location(),
                new Vector3d(unit.position()),
                new Vector3d(unit.velocity()),
                count,
                new Vector3d(spread),
                force,
                unit.color(),
                new Vector3f(unit.scale()),
                unit.lifetime(),
                unit.seed()
        );
    }

    public static void handle(@NotNull PacketUnit<SpawnParticlePayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        ((NexoMinecraft) unit.nexo()).getParticleHandler().handleClientSpawnParticle(unit.value());
    }

}
