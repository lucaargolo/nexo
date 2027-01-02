package dev.lucaargolo.nexo.particle;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.builtin.network.SpawnEmitterPayload;
import dev.lucaargolo.nexo.builtin.network.SpawnParticlePayload;
import dev.lucaargolo.nexo.api.event.ParticleSpawnEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.particle.Particles;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.particle.MinecraftEmitterUnit;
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
import java.util.function.Predicate;

public class MinecraftParticleHandler implements Particles {

    private static final double NORMAL_RANGE = 64.0;
    private static final double FORCE_RANGE = 512.0;

    protected final @NotNull NexoMinecraft nexo;

    private final Map<Location, ParticleBase> registeredParticles = new ConcurrentHashMap<>();
    private final Map<Location, EmitterBase> registeredEmitters = new ConcurrentHashMap<>();

    public MinecraftParticleHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @NotNull Collection<@NotNull ParticleBase> registeredParticles() {
        return Collections.unmodifiableCollection(registeredParticles.values());
    }

    public @NotNull Collection<@NotNull EmitterBase> registeredEmitters() {
        return Collections.unmodifiableCollection(registeredEmitters.values());
    }

    @Override
    public @NotNull Particles to(@NotNull PacketReceiver receiver) {
        Objects.requireNonNull(receiver, "receiver");
        return new Particles() {

            @Override
            public @NotNull Particles to(@NotNull PacketReceiver other) {
                return MinecraftParticleHandler.this.to(other);
            }

            @Override
            public @Nullable ParticleUnit spawn(
                    @NotNull Feature.Identity<? extends ParticleBase> particle,
                    @NotNull Vector3d pos,
                    @NotNull Vector3d velocity,
                    int count,
                    @NotNull Vector3d spread,
                    boolean force,
                    @Nullable Consumer<ParticleUnit> configurator
            ) {
                ParticleBase resolved = particle.orElse(null);
                return resolved != null ? spawnReceiver(receiver, resolved, pos, velocity, count, spread, force, configurator) : null;
            }

            @Override
            public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos, boolean force) {
                EmitterBase resolved = emitter.orElse(null);
                return resolved != null ? spawnEmitterReceiver(receiver, resolved, pos, force) : null;
            }

            @Override
            public void clear() {
                clearLocal();
            }

        };
    }

    @Override
    public @Nullable ParticleUnit spawn(
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        ParticleBase resolved = particle.orElse(null);
        return resolved != null ? spawnLocal(resolved, pos, velocity, count, spread, force, configurator) : null;
    }

    @Override
    public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos, boolean force) {
        EmitterBase resolved = emitter.orElse(null);
        return resolved != null ? spawnEmitterLocal(resolved, pos) : null;
    }

    @Override
    public void clear() {
        clearLocal();
    }

    public void init() {}

    public void registerParticle(@NotNull ParticleBase particle) {
        registeredParticles.put(particle.location(), particle);
    }

    public void registerEmitter(@NotNull EmitterBase emitter) {
        registeredEmitters.put(emitter.location(), emitter);
    }

    public @Nullable Raycast.ParticleHit raycastParticles(
            @NotNull WorldUnit world,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter
    ) {
        return null;
    }

    public @Nullable Raycast.EmitterHit raycastEmitters(
            @NotNull WorldUnit world,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter
    ) {
        return null;
    }

    public @NotNull ParticleUnit createUnit(@NotNull ParticleBase particle) {
        return new MinecraftParticleUnit(nexo, particle, particle.role(), null, new Vector3d(), new Vector3d(), ThreadLocalRandom.current().nextLong());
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
            nexo.logger().error("Cannot send particle {} from client to server", particle.location());
            return null;
        }

        long seed = ThreadLocalRandom.current().nextLong();
        MinecraftParticleUnit sampleUnit = buildSampleUnit(null, particle, pos, velocity, seed, configurator);
        ParticleSpawnEvent event = new ParticleSpawnEvent(sampleUnit);
        if (nexo.events().emit(event) == null) {
            return null;
        }

        if (receiver instanceof MinecraftEntityUnit<?> entityUnit) {
            if (entityUnit.get() instanceof ServerPlayer serverPlayer) {
                if (particle instanceof MinecraftParticle) {
                    sendVanillaToPlayer(serverPlayer, particle, sampleUnit, count, spread, force);
                } else {
                    sendSpawnPacket(entityUnit, SpawnParticlePayload.from(sampleUnit, count, spread, force));
                }
                return sampleUnit;
            }
            if (nexo.getSide().isClient() && entityUnit.get() instanceof Player) {
                return spawnLocal(particle, pos, velocity, count, spread, force, configurator);
            }
            return null;
        }

        if (receiver instanceof MinecraftWorldUnit worldUnit) {
            Level liveLevel = worldUnit.liveLevel();
            if (liveLevel instanceof ServerLevel serverLevel) {
                if (particle instanceof MinecraftParticle) {
                    for (ServerPlayer player : serverLevel.players()) {
                        sendVanillaToPlayer(player, particle, sampleUnit, count, spread, force);
                    }
                } else {
                    sendSpawnPacket(worldUnit, SpawnParticlePayload.from(sampleUnit, count, spread, force));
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
            if (nexo.events().emit(event) == null) {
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
                SpawnParticlePayload payload = SpawnParticlePayload.from(sampleUnit, count, spread, force);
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

    public @Nullable EmitterUnit spawnEmitterLocal(@NotNull EmitterBase emitter, @NotNull Vector3d pos) {
        Objects.requireNonNull(emitter, "emitter");
        Objects.requireNonNull(pos, "pos");
        if (!nexo.getSide().isClient()) {
            return null;
        }
        UUID id = UUID.randomUUID();
        addClientEmitter(id, emitter, pos, -1, false);
        return new ClientEmitterUnit(emitter, id);
    }

    public @Nullable EmitterUnit spawnEmitterWorld(
            @NotNull Level level,
            @Nullable EntityUnit except,
            @NotNull EmitterBase emitter,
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
            SpawnEmitterPayload payload = new SpawnEmitterPayload(id, emitter.location(), new Vector3d(pos), -1, force);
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
            return new ServerEmitterUnit(emitter, id, recipients);
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, -1, force);
            return new ClientEmitterUnit(emitter, id);
        }
        return null;
    }

    public @Nullable EmitterUnit spawnEmitterEntity(@NotNull Entity entity, @NotNull EmitterBase emitter, boolean force) {
        Objects.requireNonNull(entity, "entity");
        Objects.requireNonNull(emitter, "emitter");
        UUID id = UUID.randomUUID();
        Vector3d pos = new Vector3d(entity.getX(), entity.getY(), entity.getZ());
        Level level = entity.level();
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            double maxDist = force ? FORCE_RANGE : NORMAL_RANGE;
            double maxDistSq = maxDist * maxDist;
            SpawnEmitterPayload payload = new SpawnEmitterPayload(id, emitter.location(), pos, entity.getId(), force);
            List<PacketReceiver> recipients = new ArrayList<>();
            for (ServerPlayer player : serverLevel.players()) {
                if (player.distanceToSqr(pos.x, pos.y, pos.z) <= maxDistSq) {
                    EntityUnit playerUnit = nexo.entityToUnit(player);
                    sendEmitterPacket(playerUnit, payload);
                    recipients.add(playerUnit);
                }
            }
            return new ServerEmitterUnit(emitter, id, recipients);
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, entity.getId(), force);
            return new ClientEmitterUnit(emitter, id);
        }
        return null;
    }

    public @Nullable EmitterUnit spawnEmitterReceiver(@NotNull PacketReceiver receiver, @NotNull EmitterBase emitter, @NotNull Vector3d pos, boolean force) {
        Objects.requireNonNull(receiver, "receiver");
        Objects.requireNonNull(emitter, "emitter");
        Objects.requireNonNull(pos, "pos");
        if (receiver == PacketReceiver.server()) {
            nexo.logger().error("Cannot send particle emitter from client to server");
            return null;
        }
        UUID id = UUID.randomUUID();
        if (receiver instanceof MinecraftEntityUnit<?> entityUnit && entityUnit.get() instanceof ServerPlayer) {
            sendEmitterPacket(entityUnit, new SpawnEmitterPayload(id, emitter.location(), new Vector3d(pos), -1, force));
            return new ServerEmitterUnit(emitter, id, List.of(entityUnit));
        }
        if (receiver instanceof MinecraftWorldUnit worldUnit) {
            Level liveLevel = worldUnit.liveLevel();
            if (liveLevel instanceof ServerLevel) {
                sendEmitterPacket(worldUnit, new SpawnEmitterPayload(id, emitter.location(), new Vector3d(pos), -1, force));
                return new ServerEmitterUnit(emitter, id, List.of(worldUnit));
            }
        }
        if (nexo.getSide().isClient()) {
            addClientEmitter(id, emitter, pos, -1, force);
            return new ClientEmitterUnit(emitter, id);
        }
        return null;
    }

    public void clearLocal() {
        clearClientParticles();
    }

    public void handleClientSpawnParticle(@NotNull SpawnParticlePayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        ParticleBase particle = nexo.features().get(Feature.Type.PARTICLE, payload.particle()).orElse(null);
        if (particle == null) {
            return;
        }
        spawnClientBatch(
                null,
                particle,
                new Vector3d(payload.pos()),
                new Vector3d(payload.velocity()),
                payload.count(),
                new Vector3d(payload.spread()),
                payload.force(),
                unit -> {
                    unit.color(payload.color());
                    unit.scale(new Vector3f(payload.scale()));
                    unit.lifetime(payload.lifetime());
                },
                payload.seed()
        );
    }

    public void handleClientSpawnEmitter(@NotNull SpawnEmitterPayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        EmitterBase emitter = nexo.features().get(Feature.Type.EMITTER, payload.emitter()).orElse(null);
        if (emitter == null) {
            nexo.logger().warn("Received unknown particle emitter {}", payload.emitter());
            return;
        }
        addClientEmitter(payload.id(), emitter, payload.pos(), payload.attachedEntityId(), payload.force());
    }

    public void handleClientStopEmitter(@NotNull UUID id) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        stopClientEmitter(id);
    }

    protected void addClientParticle(@NotNull MinecraftParticleUnit unit, boolean force) {}

    protected void spawnClientVanillaParticle(@Nullable Level level, @NotNull ParticleBase particle, @NotNull MinecraftParticleUnit unit, boolean force) {}

    protected void addClientEmitter(@NotNull UUID id, @NotNull EmitterBase emitter, @NotNull Vector3d pos, int attachedEntityId, boolean force) {}

    protected void stopClientEmitter(@NotNull UUID id) {}

    protected boolean isClientEmitterActive(@NotNull UUID id) {
        return false;
    }

    protected void clearClientParticles() {}

    protected @NotNull EmitterUnit clientEmitterUnit(@NotNull EmitterBase feature, @NotNull UUID id) {
        return new ClientEmitterUnit(feature, id);
    }

    private @NotNull MinecraftParticleUnit buildSampleUnit(
            @Nullable Level level,
            @NotNull ParticleBase particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            long seed,
            @Nullable Consumer<ParticleUnit> configurator
    ) {
        MinecraftParticleUnit unit = new MinecraftParticleUnit(nexo, particle, particle.role(), level != null ? nexo.levelToUnit(level) : null, pos, velocity, seed);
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
            if (nexo.events().emit(event) == null) {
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
            ServerLevel serverLevel = player.serverLevel();
            if (count == 1 && spread.lengthSquared() == 0.0 && vel.lengthSquared() > 0.0) {
                serverLevel.sendParticles(player, options, force, pos.x, pos.y, pos.z, 0, vel.x, vel.y, vel.z, 1.0);
            } else {
                serverLevel.sendParticles(player, options, force, pos.x, pos.y, pos.z, count, spread.x, spread.y, spread.z, vel.length());
            }
        }
    }

    private void sendSpawnPacket(@NotNull PacketReceiver receiver, @NotNull SpawnParticlePayload payload) {
        PacketBase<SpawnParticlePayload, EntityUnit> packet = this.nexo.getBuiltinHandler().spawnParticle();
        if (packet != null) {
            var unit = this.nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private void sendEmitterPacket(@NotNull PacketReceiver receiver, @NotNull SpawnEmitterPayload payload) {
        PacketBase<SpawnEmitterPayload, EntityUnit> packet = this.nexo.getBuiltinHandler().spawnEmitter();
        if (packet != null) {
            var unit = this.nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private void sendStopEmitterPacket(@NotNull PacketReceiver receiver, @NotNull UUID id) {
        PacketBase<UUID, EntityUnit> packet = this.nexo.getBuiltinHandler().stopEmitter();
        if (packet != null) {
            var unit = this.nexo.units().create(packet.identity(), id);
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private final class ClientEmitterUnit extends MinecraftEmitterUnit {

        private ClientEmitterUnit(@NotNull EmitterBase feature, @NotNull UUID id) {
            super(MinecraftParticleHandler.this.nexo, feature, feature.role(), id);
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

    private final class ServerEmitterUnit extends MinecraftEmitterUnit {

        private final @NotNull List<@NotNull PacketReceiver> recipients;
        private boolean active = true;

        private ServerEmitterUnit(@NotNull EmitterBase feature, @NotNull UUID id, @NotNull List<@NotNull PacketReceiver> recipients) {
            super(MinecraftParticleHandler.this.nexo, feature, feature.role(), id);
            this.recipients = List.copyOf(recipients);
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

}
