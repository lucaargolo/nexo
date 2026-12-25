package dev.lucaargolo.nexo.particle;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.event.ParticleSpawnEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.packet.Packet;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleEmitter;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.particle.MinecraftParticleUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SplittableRandom;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;

public class MinecraftParticleHandler {

    private static final double NORMAL_RANGE = 64.0;
    private static final double FORCE_RANGE = 512.0;

    protected final @NotNull NexoMinecraft nexo;
    private final Map<Location, ParticleBase> registeredParticles = new ConcurrentHashMap<>();

    private @Nullable SpawnParticlePacket spawnPacket;
    private @Nullable SpawnEmitterPacket emitterPacket;
    private @Nullable StopEmitterPacket stopEmitterPacket;

    public MinecraftParticleHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public void init() {
        SpawnPayloadData spawnData = nexo.registerFeature(new SpawnPayloadData(), Location.of(NexoMinecraft.MOD_ID, "particle_spawn_data"));
        EmitterPayloadData emitterData = nexo.registerFeature(new EmitterPayloadData(), Location.of(NexoMinecraft.MOD_ID, "particle_emitter_data"));
        StopEmitterPayloadData stopData = nexo.registerFeature(new StopEmitterPayloadData(), Location.of(NexoMinecraft.MOD_ID, "particle_stop_emitter_data"));
        this.spawnPacket = nexo.registerFeature(new SpawnParticlePacket(spawnData), Location.of(NexoMinecraft.MOD_ID, "particle_spawn"));
        this.emitterPacket = nexo.registerFeature(new SpawnEmitterPacket(emitterData), Location.of(NexoMinecraft.MOD_ID, "particle_emitter"));
        this.stopEmitterPacket = nexo.registerFeature(new StopEmitterPacket(stopData), Location.of(NexoMinecraft.MOD_ID, "particle_stop_emitter"));
    }

    public void registerParticle(@NotNull ParticleBase particle) {
        registeredParticles.put(particle.location(), particle);
    }

    public @NotNull Collection<@NotNull ParticleBase> registeredParticles() {
        return Collections.unmodifiableCollection(registeredParticles.values());
    }

    public @NotNull ParticleUnit createUnit(@NotNull ParticleBase particle) {
        return new MinecraftParticleUnit(
                nexo,
                particle,
                particle.role(),
                null,
                new Vector3d(),
                new Vector3d(),
                ThreadLocalRandom.current().nextLong()
        );
    }

    public @Nullable ParticleUnit spawnLocal(
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        Objects.requireNonNull(particle, "particle");
        Objects.requireNonNull(pos, "pos");
        Objects.requireNonNull(velocity, "velocity");
        Objects.requireNonNull(spread, "spread");
        if (count <= 0 || !nexo.getSide().isClient()) {
            return null;
        }
        return spawnClientBatch(null, particle, pos, velocity, count, spread, force, configurator, ThreadLocalRandom.current().nextLong());
    }

    public @Nullable ParticleUnit spawnReceiver(
            @NotNull PacketReceiver receiver,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        Objects.requireNonNull(receiver, "receiver");
        Objects.requireNonNull(particle, "particle");
        Objects.requireNonNull(pos, "pos");
        Objects.requireNonNull(velocity, "velocity");
        Objects.requireNonNull(spread, "spread");
        if (count <= 0) {
            return null;
        }
        if (receiver == PacketReceiver.server()) {
            nexo.getLogger().error("Cannot send particle {} from client to server", particle.location());
            return null;
        }

        long seed = ThreadLocalRandom.current().nextLong();
        MinecraftParticleUnit sampleUnit = buildSampleUnit(null, particle, pos, velocity, seed, configurator);
        ParticleSpawnEvent event = new ParticleSpawnEvent(sampleUnit);
        if (nexo.emit(event) == null) {
            return null;
        }

        if (receiver instanceof MinecraftEntityUnit<?> entityUnit) {
            if (entityUnit.get() instanceof ServerPlayer serverPlayer) {
                if (particle instanceof MinecraftParticle) {
                    sendVanillaToPlayer(serverPlayer, particle, sampleUnit, count, spread, force);
                } else {
                    sendSpawnPacket(entityUnit, SpawnPayload.from(sampleUnit, count, spread, force));
                }
                return sampleUnit;
            }
            if (nexo.getSide().isClient() && entityUnit.get() instanceof Player) {
                return spawnLocal(particle, pos, velocity, count, spread, force, configurator);
            }
            return null;
        }

        if (receiver instanceof MinecraftWorldUnit worldUnit) {
            if (worldUnit.liveLevel() instanceof ServerLevel serverLevel) {
                if (particle instanceof MinecraftParticle) {
                    for (ServerPlayer player : serverLevel.players()) {
                        sendVanillaToPlayer(player, particle, sampleUnit, count, spread, force);
                    }
                } else {
                    sendSpawnPacket(worldUnit, SpawnPayload.from(sampleUnit, count, spread, force));
                }
                return sampleUnit;
            }
            if (nexo.getSide().isClient()) {
                return spawnLocal(particle, pos, velocity, count, spread, force, configurator);
            }
            return null;
        }

        return null;
    }

    public @Nullable ParticleUnit spawnWorld(
            @NotNull Level level,
            @Nullable EntityUnit except,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(particle, "particle");
        Objects.requireNonNull(pos, "pos");
        Objects.requireNonNull(velocity, "velocity");
        Objects.requireNonNull(spread, "spread");
        if (count <= 0) {
            return null;
        }

        long seed = level.random.nextLong();
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            MinecraftParticleUnit sampleUnit = buildSampleUnit(level, particle, pos, velocity, seed, configurator);
            ParticleSpawnEvent event = new ParticleSpawnEvent(sampleUnit);
            if (nexo.emit(event) == null) {
                return null;
            }

            Entity excluded = except instanceof MinecraftEntityUnit<?> mcEntity ? mcEntity.get() : null;
            double maxDist = force ? FORCE_RANGE : NORMAL_RANGE;
            double maxDistSq = maxDist * maxDist;

            if (particle instanceof MinecraftParticle) {
                for (ServerPlayer player : serverLevel.players()) {
                    if (player == excluded) {
                        continue;
                    }
                    if (player.distanceToSqr(sampleUnit.position().x, sampleUnit.position().y, sampleUnit.position().z) <= maxDistSq) {
                        sendVanillaToPlayer(player, particle, sampleUnit, count, spread, force);
                    }
                }
            } else {
                SpawnPayload payload = SpawnPayload.from(sampleUnit, count, spread, force);
                for (ServerPlayer player : serverLevel.players()) {
                    if (player == excluded) {
                        continue;
                    }
                    if (player.distanceToSqr(sampleUnit.position().x, sampleUnit.position().y, sampleUnit.position().z) <= maxDistSq) {
                        sendSpawnPacket(nexo.entityToUnit(player), payload);
                    }
                }
            }
            return sampleUnit;
        }

        if (nexo.getSide().isClient()) {
            return spawnClientBatch(level, particle, pos, velocity, count, spread, force, configurator, seed);
        }
        return null;
    }

    public @Nullable ParticleEmitter.Handle spawnEmitterLocal(@NotNull ParticleEmitter emitter, @NotNull Vector3d pos) {
        Objects.requireNonNull(emitter, "emitter");
        Objects.requireNonNull(pos, "pos");
        if (!nexo.getSide().isClient()) {
            return null;
        }
        UUID id = UUID.randomUUID();
        addClientEmitter(id, emitter, pos, -1, false);
        return new ClientEmitterHandle(id);
    }

    public @Nullable ParticleEmitter.Handle spawnEmitterWorld(
            @NotNull Level level,
            @Nullable EntityUnit except,
            @NotNull ParticleEmitter emitter,
            @NotNull Vector3d pos,
            boolean force
    ) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(emitter, "emitter");
        Objects.requireNonNull(pos, "pos");
        UUID id = UUID.randomUUID();
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            Entity excluded = except instanceof MinecraftEntityUnit<?> mcEntity ? mcEntity.get() : null;
            double maxDist = force ? FORCE_RANGE : NORMAL_RANGE;
            double maxDistSq = maxDist * maxDist;
            EmitterPayload payload = new EmitterPayload(id, emitter, new Vector3d(pos), -1, force);
            List<PacketReceiver> recipients = new ArrayList<>();
            for (ServerPlayer player : serverLevel.players()) {
                if (player == excluded) {
                    continue;
                }
                if (player.distanceToSqr(pos.x, pos.y, pos.z) <= maxDistSq) {
                    EntityUnit playerUnit = nexo.entityToUnit(player);
                    sendEmitterPacket(playerUnit, payload);
                    recipients.add(playerUnit);
                }
            }
            return new ServerEmitterHandle(id, recipients);
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, -1, force);
            return new ClientEmitterHandle(id);
        }
        return null;
    }

    public @Nullable ParticleEmitter.Handle spawnEmitterEntity(
            @NotNull Entity entity,
            @NotNull ParticleEmitter emitter,
            boolean force
    ) {
        Objects.requireNonNull(entity, "entity");
        Objects.requireNonNull(emitter, "emitter");
        UUID id = UUID.randomUUID();
        Vector3d pos = new Vector3d(entity.getX(), entity.getY(), entity.getZ());
        Level level = entity.level();
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            double maxDist = force ? FORCE_RANGE : NORMAL_RANGE;
            double maxDistSq = maxDist * maxDist;
            EmitterPayload payload = new EmitterPayload(id, emitter, pos, entity.getId(), force);
            List<PacketReceiver> recipients = new ArrayList<>();
            for (ServerPlayer player : serverLevel.players()) {
                if (player.distanceToSqr(pos.x, pos.y, pos.z) <= maxDistSq) {
                    EntityUnit playerUnit = nexo.entityToUnit(player);
                    sendEmitterPacket(playerUnit, payload);
                    recipients.add(playerUnit);
                }
            }
            return new ServerEmitterHandle(id, recipients);
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, entity.getId(), force);
            return new ClientEmitterHandle(id);
        }
        return null;
    }

    public @Nullable ParticleEmitter.Handle spawnEmitterReceiver(
            @NotNull PacketReceiver receiver,
            @NotNull ParticleEmitter emitter,
            @NotNull Vector3d pos,
            boolean force
    ) {
        Objects.requireNonNull(receiver, "receiver");
        Objects.requireNonNull(emitter, "emitter");
        Objects.requireNonNull(pos, "pos");
        if (receiver == PacketReceiver.server()) {
            nexo.getLogger().error("Cannot send particle emitter from client to server");
            return null;
        }
        UUID id = UUID.randomUUID();
        if (receiver instanceof MinecraftEntityUnit<?> entityUnit && entityUnit.get() instanceof ServerPlayer) {
            sendEmitterPacket(entityUnit, new EmitterPayload(id, emitter, new Vector3d(pos), -1, force));
            return new ServerEmitterHandle(id, List.of(entityUnit));
        }
        if (receiver instanceof MinecraftWorldUnit worldUnit && worldUnit.liveLevel() instanceof ServerLevel) {
            sendEmitterPacket(worldUnit, new EmitterPayload(id, emitter, new Vector3d(pos), -1, force));
            return new ServerEmitterHandle(id, List.of(worldUnit));
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, -1, force);
            return new ClientEmitterHandle(id);
        }
        return null;
    }

    public void clearLocal() {
        clearClientParticles();
    }

    protected void addClientParticle(@NotNull MinecraftParticleUnit unit, boolean force) {

    }

    protected void spawnClientVanillaParticle(@Nullable Level level, @NotNull ParticleBase particle, @NotNull MinecraftParticleUnit unit, boolean force) {

    }

    protected void addClientEmitter(
            @NotNull UUID id,
            @NotNull ParticleEmitter emitter,
            @NotNull Vector3d pos,
            int attachedEntityId,
            boolean force
    ) {

    }

    protected void stopClientEmitter(@NotNull UUID id) {

    }

    protected boolean isClientEmitterActive(@NotNull UUID id) {
        return false;
    }

    protected void clearClientParticles() {

    }

    private @NotNull MinecraftParticleUnit buildSampleUnit(
            @Nullable Level level,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            long seed,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        MinecraftParticleUnit unit = new MinecraftParticleUnit(
                nexo,
                particle,
                particle.role(),
                level != null ? nexo.levelToUnit(level) : null,
                pos,
                velocity,
                seed
        );
        if (configurator != null) {
            configurator.accept(unit);
        }
        return unit;
    }

    private @Nullable ParticleUnit spawnClientBatch(
            @Nullable Level level,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator,
            long seed
    ) {
        SplittableRandom random = new SplittableRandom(seed);
        ParticleUnit first = null;
        for (int i = 0; i < count; i++) {
            Vector3d spawnPos = count == 1 && spread.lengthSquared() == 0.0
                    ? new Vector3d(pos)
                    : new Vector3d(
                            pos.x + (random.nextDouble() * 2.0 - 1.0) * spread.x,
                            pos.y + (random.nextDouble() * 2.0 - 1.0) * spread.y,
                            pos.z + (random.nextDouble() * 2.0 - 1.0) * spread.z
                    );
            MinecraftParticleUnit unit = buildSampleUnit(level, particle, spawnPos, velocity, random.nextLong(), configurator);
            ParticleSpawnEvent event = new ParticleSpawnEvent(unit);
            if (nexo.emit(event) == null) {
                continue;
            }
            if (particle instanceof MinecraftParticle) {
                spawnClientVanillaParticle(level, particle, unit, force);
            } else {
                addClientParticle(unit, force);
            }
            if (first == null) {
                first = unit;
            }
        }
        return first;
    }

    private void sendVanillaToPlayer(
            @NotNull ServerPlayer player,
            @NotNull ParticleBase particle,
            @NotNull MinecraftParticleUnit unit,
            int count,
            @NotNull Vector3d spread,
            boolean force
    ) {
        ParticleOptions options = MinecraftParticle.toMinecraftOptions(particle, unit);
        if (options != null) {
            Vector3d pos = unit.position();
            Vector3d vel = unit.velocity();
            if (count == 1 && spread.lengthSquared() == 0.0 && vel.lengthSquared() > 0.0) {
                player.serverLevel().sendParticles(player, options, force, pos.x, pos.y, pos.z, 0, vel.x, vel.y, vel.z, 1.0);
            } else {
                player.serverLevel().sendParticles(player, options, force, pos.x, pos.y, pos.z, count, spread.x, spread.y, spread.z, vel.length());
            }
        }
    }

    private void sendSpawnPacket(@NotNull PacketReceiver receiver, @NotNull SpawnPayload payload) {
        if (this.spawnPacket != null) {
            this.spawnPacket.send(this.nexo, receiver, payload);
        }
    }

    private void sendEmitterPacket(@NotNull PacketReceiver receiver, @NotNull EmitterPayload payload) {
        if (this.emitterPacket != null) {
            this.emitterPacket.send(this.nexo, receiver, payload);
        }
    }

    private void sendStopEmitterPacket(@NotNull PacketReceiver receiver, @NotNull UUID id) {
        if (this.stopEmitterPacket != null) {
            this.stopEmitterPacket.send(this.nexo, receiver, id);
        }
    }

    private final class ClientEmitterHandle implements ParticleEmitter.Handle {

        private final @NotNull UUID id;

        private ClientEmitterHandle(@NotNull UUID id) {
            this.id = id;
        }

        @Override
        public @NotNull UUID id() {
            return id;
        }

        @Override
        public boolean isActive() {
            return isClientEmitterActive(id);
        }

        @Override
        public void stop() {
            stopClientEmitter(id);
        }

    }

    private final class ServerEmitterHandle implements ParticleEmitter.Handle {

        private final @NotNull UUID id;
        private final @NotNull List<@NotNull PacketReceiver> recipients;
        private boolean active = true;

        private ServerEmitterHandle(@NotNull UUID id, @NotNull List<@NotNull PacketReceiver> recipients) {
            this.id = id;
            this.recipients = List.copyOf(recipients);
        }

        @Override
        public @NotNull UUID id() {
            return id;
        }

        @Override
        public boolean isActive() {
            return active;
        }

        @Override
        public void stop() {
            if (!active) {
                return;
            }
            active = false;
            for (PacketReceiver receiver : recipients) {
                sendStopEmitterPacket(receiver, id);
            }
        }

    }

    private record SpawnPayload(
            @NotNull Location particle,
            double x,
            double y,
            double z,
            double vx,
            double vy,
            double vz,
            int count,
            double sx,
            double sy,
            double sz,
            boolean force,
            int color,
            float sizeX,
            float sizeY,
            float sizeZ,
            int lifetime,
            long seed
    ) {

        private static @NotNull SpawnPayload from(@NotNull MinecraftParticleUnit unit, int count, @NotNull Vector3d spread, boolean force) {
            Vector3d pos = unit.position();
            Vector3d vel = unit.velocity();
            Vector3f scale = unit.scale();
            return new SpawnPayload(
                    unit.feature().location(),
                    pos.x, pos.y, pos.z,
                    vel.x, vel.y, vel.z,
                    count,
                    spread.x, spread.y, spread.z,
                    force,
                    unit.color(),
                    scale.x, scale.y, scale.z,
                    unit.lifetime(),
                    unit.seed()
            );
        }

    }

    private record EmitterPayload(
            @NotNull UUID id,
            @NotNull ParticleEmitter emitter,
            @NotNull Vector3d pos,
            int attachedEntityId,
            boolean force
    ) {

    }

    private final class SpawnParticlePacket extends Packet<SpawnPayload, EntityUnit> {

        private final @NotNull SpawnPayloadData payloadData;

        private SpawnParticlePacket(@NotNull SpawnPayloadData data) {
            super(data, EntityUnit.class);
            this.payloadData = data;
        }

        void send(@NotNull NexoMinecraft nexo, @NotNull PacketReceiver receiver, @NotNull SpawnPayload payload) {
            payloadData.setOutgoing(payload);
            try {
                nexo.sendPacket(receiver, this);
            } finally {
                payloadData.clearOutgoing();
            }
        }

        @Override
        public void handle(@NotNull EntityUnit receiver) {
            if (!nexo.getSide().isClient()) {
                return;
            }
            SpawnPayload payload = value();
            ParticleBase particle = nexo.getFeature(Feature.Type.PARTICLE, payload.particle());
            if (particle == null) {
                return;
            }
            spawnClientBatch(
                    null,
                    particle,
                    new Vector3d(payload.x(), payload.y(), payload.z()),
                    new Vector3d(payload.vx(), payload.vy(), payload.vz()),
                    payload.count(),
                    new Vector3d(payload.sx(), payload.sy(), payload.sz()),
                    payload.force(),
                    unit -> {
                        unit.color(payload.color());
                        unit.scale(new Vector3f(payload.sizeX(), payload.sizeY(), payload.sizeZ()));
                        unit.lifetime(payload.lifetime());
                    },
                    payload.seed()
            );
        }

    }

    private final class SpawnEmitterPacket extends Packet<EmitterPayload, EntityUnit> {

        private final @NotNull EmitterPayloadData payloadData;

        private SpawnEmitterPacket(@NotNull EmitterPayloadData data) {
            super(data, EntityUnit.class);
            this.payloadData = data;
        }

        void send(@NotNull NexoMinecraft nexo, @NotNull PacketReceiver receiver, @NotNull EmitterPayload payload) {
            payloadData.setOutgoing(payload);
            try {
                nexo.sendPacket(receiver, this);
            } finally {
                payloadData.clearOutgoing();
            }
        }

        @Override
        public void handle(@NotNull EntityUnit receiver) {
            if (!nexo.getSide().isClient()) {
                return;
            }
            EmitterPayload payload = value();
            addClientEmitter(
                    payload.id(),
                    payload.emitter(),
                    payload.pos(),
                    payload.attachedEntityId(),
                    payload.force()
            );
        }

    }

    private final class StopEmitterPacket extends Packet<UUID, EntityUnit> {

        private final @NotNull StopEmitterPayloadData payloadData;

        private StopEmitterPacket(@NotNull StopEmitterPayloadData data) {
            super(data, EntityUnit.class);
            this.payloadData = data;
        }

        void send(@NotNull NexoMinecraft nexo, @NotNull PacketReceiver receiver, @NotNull UUID id) {
            payloadData.setOutgoing(id);
            try {
                nexo.sendPacket(receiver, this);
            } finally {
                payloadData.clearOutgoing();
            }
        }

        @Override
        public void handle(@NotNull EntityUnit receiver) {
            if (!nexo.getSide().isClient()) {
                return;
            }
            stopClientEmitter(value());
        }

    }

    private static final class SpawnPayloadData extends DataBase<SpawnPayload> {

        private static final SpawnPayload EMPTY = new SpawnPayload(
                Location.of(NexoMinecraft.MOD_ID, "empty"),
                0, 0, 0, 0, 0, 0, 1, 0, 0, 0, false, 0xFFFFFFFF, 0.2F, 0.2F, 0.2F, 20, 0L
        );

        private final ThreadLocal<SpawnPayload> outgoing = new ThreadLocal<>();

        void setOutgoing(@NotNull SpawnPayload payload) {
            outgoing.set(payload);
        }

        void clearOutgoing() {
            outgoing.remove();
        }

        @Override
        public @NotNull SpawnPayload initial() {
            SpawnPayload pending = outgoing.get();
            return pending != null ? pending : EMPTY;
        }

        @Override
        public @NotNull SpawnPayload read(@NotNull ByteBuffer buffer) {
            Location particle = readLocation(buffer);
            double x = buffer.getDouble();
            double y = buffer.getDouble();
            double z = buffer.getDouble();
            double vx = buffer.getDouble();
            double vy = buffer.getDouble();
            double vz = buffer.getDouble();
            int count = buffer.getInt();
            double sx = buffer.getDouble();
            double sy = buffer.getDouble();
            double sz = buffer.getDouble();
            boolean force = buffer.get() != 0;
            int color = buffer.getInt();
            float sizeX = buffer.getFloat();
            float sizeY = buffer.getFloat();
            float sizeZ = buffer.getFloat();
            int lifetime = buffer.getInt();
            long seed = buffer.getLong();
            return new SpawnPayload(particle, x, y, z, vx, vy, vz, count, sx, sy, sz, force, color, sizeX, sizeY, sizeZ, lifetime, seed);
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull SpawnPayload value) {
            byte[] locBytes = value.particle().toString().getBytes(StandardCharsets.UTF_8);
            ByteBuffer buffer = ByteBuffer.allocate(4 + locBytes.length + 72 + 4 + 1 + 4 + 12 + 4 + 8);
            buffer.putInt(locBytes.length).put(locBytes);
            buffer.putDouble(value.x()).putDouble(value.y()).putDouble(value.z());
            buffer.putDouble(value.vx()).putDouble(value.vy()).putDouble(value.vz());
            buffer.putInt(value.count());
            buffer.putDouble(value.sx()).putDouble(value.sy()).putDouble(value.sz());
            buffer.put((byte) (value.force() ? 1 : 0));
            buffer.putInt(value.color());
            buffer.putFloat(value.sizeX()).putFloat(value.sizeY()).putFloat(value.sizeZ());
            buffer.putInt(value.lifetime());
            buffer.putLong(value.seed());
            buffer.flip();
            return buffer;
        }

        @Override
        public @NotNull SpawnPayload deserialize(@NotNull JsonElement element) {
            return EMPTY;
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull SpawnPayload value) {
            return new JsonObject();
        }

    }

    private static final class EmitterPayloadData extends DataBase<EmitterPayload> {

        private static final EmitterPayload EMPTY = new EmitterPayload(
                new UUID(0L, 0L),
                ParticleEmitter.builder(Location.of(NexoMinecraft.MOD_ID, "empty")).build(),
                new Vector3d(),
                -1,
                false
        );

        private final ThreadLocal<EmitterPayload> outgoing = new ThreadLocal<>();

        void setOutgoing(@NotNull EmitterPayload payload) {
            outgoing.set(payload);
        }

        void clearOutgoing() {
            outgoing.remove();
        }

        @Override
        public @NotNull EmitterPayload initial() {
            EmitterPayload pending = outgoing.get();
            return pending != null ? pending : EMPTY;
        }

        @Override
        public @NotNull EmitterPayload read(@NotNull ByteBuffer buffer) {
            UUID id = new UUID(buffer.getLong(), buffer.getLong());
            ParticleEmitter emitter = readEmitter(buffer);
            Vector3d pos = new Vector3d(buffer.getDouble(), buffer.getDouble(), buffer.getDouble());
            int entityId = buffer.getInt();
            boolean force = buffer.get() != 0;
            return new EmitterPayload(id, emitter, pos, entityId, force);
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull EmitterPayload value) {
            ByteBuffer buffer = ByteBuffer.allocate(65536);
            buffer.putLong(value.id().getMostSignificantBits()).putLong(value.id().getLeastSignificantBits());
            writeEmitter(buffer, value.emitter());
            buffer.putDouble(value.pos().x).putDouble(value.pos().y).putDouble(value.pos().z);
            buffer.putInt(value.attachedEntityId());
            buffer.put((byte) (value.force() ? 1 : 0));
            buffer.flip();
            return buffer;
        }

        @Override
        public @NotNull EmitterPayload deserialize(@NotNull JsonElement element) {
            return EMPTY;
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull EmitterPayload value) {
            return new JsonObject();
        }

    }

    private static final class StopEmitterPayloadData extends DataBase<UUID> {

        private static final UUID EMPTY = new UUID(0L, 0L);

        private final ThreadLocal<UUID> outgoing = new ThreadLocal<>();

        void setOutgoing(@NotNull UUID id) {
            outgoing.set(id);
        }

        void clearOutgoing() {
            outgoing.remove();
        }

        @Override
        public @NotNull UUID initial() {
            UUID pending = outgoing.get();
            return pending != null ? pending : EMPTY;
        }

        @Override
        public @NotNull UUID read(@NotNull ByteBuffer buffer) {
            return new UUID(buffer.getLong(), buffer.getLong());
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull UUID value) {
            ByteBuffer buffer = ByteBuffer.allocate(16);
            buffer.putLong(value.getMostSignificantBits()).putLong(value.getLeastSignificantBits());
            buffer.flip();
            return buffer;
        }

        @Override
        public @NotNull UUID deserialize(@NotNull JsonElement element) {
            return EMPTY;
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull UUID value) {
            return new JsonObject();
        }

    }

    private static void writeEmitter(@NotNull ByteBuffer buffer, @NotNull ParticleEmitter emitter) {
        writeLocation(buffer, emitter.particle());
        buffer.putInt(emitter.durationTicks());
        buffer.put((byte) (emitter.looping() ? 1 : 0));
        buffer.putInt(emitter.startDelayTicks());
        buffer.putFloat(emitter.rateOverTime());
        buffer.putFloat(emitter.rateOverDistance());
        buffer.putInt(emitter.bursts().size());
        for (ParticleEmitter.Burst burst : emitter.bursts()) {
            buffer.putInt(burst.delayTicks());
            buffer.putInt(burst.minCount());
            buffer.putInt(burst.maxCount());
            buffer.putInt(burst.cycles());
            buffer.putInt(burst.intervalTicks());
            buffer.putFloat(burst.probability());
        }
        writeShape(buffer, emitter.shape());
        buffer.put((byte) emitter.simulationSpace().ordinal());
        buffer.putInt(emitter.maxParticles());
        buffer.putInt(emitter.forceFields().size());
        for (ParticleEmitter.ForceField field : emitter.forceFields()) {
            writeForceField(buffer, field);
        }
        buffer.putInt(emitter.children().size());
        for (ParticleEmitter child : emitter.children()) {
            writeEmitter(buffer, child);
        }
    }

    private static @NotNull ParticleEmitter readEmitter(@NotNull ByteBuffer buffer) {
        Location particle = readLocation(buffer);
        ParticleEmitter.Builder builder = ParticleEmitter.builder(particle)
                .duration(buffer.getInt())
                .looping(buffer.get() != 0)
                .startDelay(buffer.getInt())
                .rateOverTime(buffer.getFloat())
                .rateOverDistance(buffer.getFloat());
        int burstCount = buffer.getInt();
        for (int i = 0; i < burstCount; i++) {
            builder.burst(new ParticleEmitter.Burst(
                    buffer.getInt(),
                    buffer.getInt(),
                    buffer.getInt(),
                    buffer.getInt(),
                    buffer.getInt(),
                    buffer.getFloat()
            ));
        }
        builder.shape(readShape(buffer));
        ParticleBase.Space[] spaces = ParticleBase.Space.values();
        int spaceOrd = buffer.get() & 0xFF;
        builder.simulationSpace(spaceOrd < spaces.length ? spaces[spaceOrd] : ParticleBase.Space.WORLD);
        builder.maxParticles(buffer.getInt());
        int forceCount = buffer.getInt();
        for (int i = 0; i < forceCount; i++) {
            builder.forceField(readForceField(buffer));
        }
        int childCount = buffer.getInt();
        for (int i = 0; i < childCount; i++) {
            builder.child(readEmitter(buffer));
        }
        return builder.build();
    }

    private static void writeShape(@NotNull ByteBuffer buffer, ParticleEmitter.@NotNull Shape shape) {
        switch (shape) {
            case ParticleEmitter.Shape.Point ignored -> buffer.put((byte) 0);
            case ParticleEmitter.Shape.Sphere s -> {
                buffer.put((byte) 1);
                buffer.putFloat(s.radius()).putFloat(s.radiusThickness());
            }
            case ParticleEmitter.Shape.Hemisphere h -> {
                buffer.put((byte) 2);
                buffer.putFloat(h.radius()).putFloat(h.radiusThickness());
            }
            case ParticleEmitter.Shape.Cone c -> {
                buffer.put((byte) 3);
                buffer.putFloat(c.angleDegrees()).putFloat(c.radius()).putFloat(c.length());
                buffer.put((byte) (c.emitFromVolume() ? 1 : 0));
            }
            case ParticleEmitter.Shape.Box b -> {
                buffer.put((byte) 4);
                buffer.putFloat(b.halfExtents().x).putFloat(b.halfExtents().y).putFloat(b.halfExtents().z);
                buffer.put((byte) (b.shellOnly() ? 1 : 0));
            }
            case ParticleEmitter.Shape.Circle c -> {
                buffer.put((byte) 5);
                buffer.putFloat(c.radius()).putFloat(c.radiusThickness()).putFloat(c.arcDegrees());
            }
            case ParticleEmitter.Shape.Line l -> {
                buffer.put((byte) 6);
                buffer.putFloat(l.start().x).putFloat(l.start().y).putFloat(l.start().z);
                buffer.putFloat(l.end().x).putFloat(l.end().y).putFloat(l.end().z);
            }
            case ParticleEmitter.Shape.MeshSurface m -> {
                buffer.put((byte) 7);
                writeLocation(buffer, m.model());
            }
        }
    }

    private static ParticleEmitter.@NotNull Shape readShape(@NotNull ByteBuffer buffer) {
        int kind = buffer.get() & 0xFF;
        return switch (kind) {
            case 1 -> new ParticleEmitter.Shape.Sphere(buffer.getFloat(), buffer.getFloat());
            case 2 -> new ParticleEmitter.Shape.Hemisphere(buffer.getFloat(), buffer.getFloat());
            case 3 -> new ParticleEmitter.Shape.Cone(buffer.getFloat(), buffer.getFloat(), buffer.getFloat(), buffer.get() != 0);
            case 4 -> new ParticleEmitter.Shape.Box(new Vector3f(buffer.getFloat(), buffer.getFloat(), buffer.getFloat()), buffer.get() != 0);
            case 5 -> new ParticleEmitter.Shape.Circle(buffer.getFloat(), buffer.getFloat(), buffer.getFloat());
            case 6 -> new ParticleEmitter.Shape.Line(
                    new Vector3f(buffer.getFloat(), buffer.getFloat(), buffer.getFloat()),
                    new Vector3f(buffer.getFloat(), buffer.getFloat(), buffer.getFloat())
            );
            case 7 -> new ParticleEmitter.Shape.MeshSurface(readLocation(buffer));
            default -> ParticleEmitter.Shape.point();
        };
    }

    private static void writeForceField(@NotNull ByteBuffer buffer, ParticleEmitter.@NotNull ForceField field) {
        switch (field) {
            case ParticleEmitter.ForceField.Directional d -> {
                buffer.put((byte) 0);
                buffer.putFloat(d.force().x).putFloat(d.force().y).putFloat(d.force().z);
            }
            case ParticleEmitter.ForceField.Point p -> {
                buffer.put((byte) 1);
                buffer.putDouble(p.offset().x).putDouble(p.offset().y).putDouble(p.offset().z);
                buffer.putFloat(p.strength()).putFloat(p.radius());
            }
            case ParticleEmitter.ForceField.Vortex v -> {
                buffer.put((byte) 2);
                buffer.putDouble(v.offset().x).putDouble(v.offset().y).putDouble(v.offset().z);
                buffer.putFloat(v.axis().x).putFloat(v.axis().y).putFloat(v.axis().z);
                buffer.putFloat(v.strength()).putFloat(v.radius());
            }
        }
    }

    private static ParticleEmitter.@NotNull ForceField readForceField(@NotNull ByteBuffer buffer) {
        int kind = buffer.get() & 0xFF;
        return switch (kind) {
            case 1 -> new ParticleEmitter.ForceField.Point(new Vector3d(buffer.getDouble(), buffer.getDouble(), buffer.getDouble()), buffer.getFloat(), buffer.getFloat());
            case 2 -> new ParticleEmitter.ForceField.Vortex(
                    new Vector3d(buffer.getDouble(), buffer.getDouble(), buffer.getDouble()),
                    new Vector3f(buffer.getFloat(), buffer.getFloat(), buffer.getFloat()),
                    buffer.getFloat(),
                    buffer.getFloat()
            );
            default -> new ParticleEmitter.ForceField.Directional(new Vector3f(buffer.getFloat(), buffer.getFloat(), buffer.getFloat()));
        };
    }

    private static void writeLocation(@NotNull ByteBuffer buffer, @NotNull Location location) {
        byte[] bytes = location.toString().getBytes(StandardCharsets.UTF_8);
        buffer.putInt(bytes.length);
        buffer.put(bytes);
    }

    private static @NotNull Location readLocation(@NotNull ByteBuffer buffer) {
        int len = buffer.getInt();
        byte[] bytes = new byte[len];
        buffer.get(bytes);
        return Location.parse(new String(bytes, StandardCharsets.UTF_8));
    }

}
