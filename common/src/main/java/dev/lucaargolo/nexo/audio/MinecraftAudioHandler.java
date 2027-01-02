package dev.lucaargolo.nexo.audio;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.builtin.network.PlaySoundPayload;
import dev.lucaargolo.nexo.builtin.network.StopSoundPayload;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.event.SoundPlayEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.sound.Sounds;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.sound.MinecraftSoundUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

public class MinecraftAudioHandler implements Sounds {

    private static final double DEFAULT_AUDIBLE_RANGE = 16.0;

    protected final @NotNull NexoMinecraft nexo;

    private final Map<Location, SoundBase> registeredSounds = new ConcurrentHashMap<>();
    private final Map<Location, Resource<Audio>> registeredResources = new ConcurrentHashMap<>();

    public MinecraftAudioHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public @NotNull Collection<@NotNull SoundBase> registeredSounds() {
        return Collections.unmodifiableCollection(registeredSounds.values());
    }

    @Override
    public @NotNull Sounds to(@NotNull PacketReceiver receiver) {
        Objects.requireNonNull(receiver, "receiver");
        return new Sounds() {

            @Override
            public @NotNull Sounds to(@NotNull PacketReceiver other) {
                return MinecraftAudioHandler.this.to(other);
            }

            @Override
            public @Nullable SoundUnit play(
                    @NotNull Feature.Identity<? extends SoundBase> sound,
                    @Nullable Key<Key.SoundChannel> channel,
                    float volume,
                    float pitch,
                    boolean looping
            ) {
                SoundBase resolved = sound.orElse(null);
                return resolved != null ? playReceiver(receiver, resolved, channel, volume, pitch, looping) : null;
            }

            @Override
            public void stop(@Nullable Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel) {
                SoundBase resolved = sound != null ? sound.orElse(null) : null;
                if (sound != null && resolved == null) {
                    return;
                }
                stopReceiver(receiver, resolved, channel);
            }

        };
    }

    @Override
    public @Nullable SoundUnit play(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playLocal(resolved, channel, volume, pitch, looping) : null;
    }

    @Override
    public void stop(@Nullable Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel) {
        SoundBase resolved = sound != null ? sound.orElse(null) : null;
        if (sound != null && resolved == null) {
            return;
        }
        stopLocal(resolved, channel);
    }

    public void init() {}

    public void registerSound(@NotNull SoundBase sound) {
        registeredSounds.put(sound.location(), sound);
    }

    public void registerResource(@NotNull Resource<Audio> resource) {
        registeredResources.put(resource.location(), resource);
    }

    public @Nullable Resource<Audio> registeredResource(@NotNull Location location) {
        return registeredResources.get(location);
    }

    public @NotNull SoundUnit createUnit(@NotNull SoundBase sound, float volume, float pitch) {
        return new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                UUID.randomUUID(),
                sound.channel(),
                volume,
                pitch,
                false,
                0,
                FloatCurve.constant(1.0F),
                null,
                null,
                ThreadLocalRandom.current().nextLong(),
                false
        );
    }

    public @Nullable SoundUnit playLocal(@NotNull SoundBase sound, @Nullable Key<Key.SoundChannel> channel, float volume, float pitch, boolean looping) {
        Objects.requireNonNull(sound, "sound");
        if (!nexo.getSide().isClient()) {
            return null;
        }
        UUID playbackId = UUID.randomUUID();
        long seed = ThreadLocalRandom.current().nextLong();
        MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                playbackId,
                channel,
                volume,
                pitch,
                looping,
                0,
                FloatCurve.constant(1.0F),
                null,
                null,
                seed,
                false
        );
        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.events().emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());
        return playLocalClient(soundUnit, event.channel());
    }

    public @Nullable SoundUnit playReceiver(
            @NotNull PacketReceiver receiver,
            @NotNull SoundBase sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(receiver, "receiver");
        Objects.requireNonNull(sound, "sound");

        if (receiver == PacketReceiver.server()) {
            nexo.logger().error("Cannot send sound {} from client to server", sound.location());
            return null;
        }

        UUID playbackId = UUID.randomUUID();
        long seed = ThreadLocalRandom.current().nextLong();

        if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer) {
                MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                        nexo, sound, sound.role(), playbackId, channel, volume, pitch, looping,
                        0, FloatCurve.constant(1.0F), null, null, seed, true
                );
                SoundPlayEvent event = new SoundPlayEvent(soundUnit);
                if (nexo.events().emit(event) == null) {
                    return null;
                }
                soundUnit.volume(event.volume());
                soundUnit.pitch(event.pitch());
                sendPlayPacket(unit, PlaySoundPayload.global(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, seed));
                soundUnit.markPlaying(true);
                return soundUnit;
            }
            if (nexo.getSide().isClient() && unit.get() instanceof Player) {
                return playLocal(sound, channel, volume, pitch, looping);
            }
            nexo.logger().error("Cannot send sound {} to non-player entity {}", sound.location(), unit.feature().location());
            return null;
        }

        if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel) {
                MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                        nexo, sound, sound.role(), playbackId, channel, volume, pitch, looping,
                        0, FloatCurve.constant(1.0F), null, null, seed, true
                );
                SoundPlayEvent event = new SoundPlayEvent(soundUnit);
                if (nexo.events().emit(event) == null) {
                    return null;
                }
                soundUnit.volume(event.volume());
                soundUnit.pitch(event.pitch());
                sendPlayPacket(world, PlaySoundPayload.global(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, seed));
                soundUnit.markPlaying(true);
                return soundUnit;
            }
            if (nexo.getSide().isClient()) {
                return playLocal(sound, channel, volume, pitch, looping);
            }
            nexo.logger().error("Cannot send sound {} to world {}", sound.location(), world.feature().location());
            return null;
        }

        nexo.logger().error("Cannot send sound {} to unsupported receiver {}", sound.location(), receiver);
        return null;
    }

    public @Nullable SoundUnit playWorld(
            @NotNull Level level,
            @Nullable EntityUnit except,
            @NotNull SoundBase sound,
            @NotNull Vector3d pos,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(pos, "pos");

        UUID playbackId = UUID.randomUUID();
        long seed = level.random.nextLong();
        boolean serverSide = !level.isClientSide();

        MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                playbackId,
                channel,
                volume,
                pitch,
                looping,
                0,
                FloatCurve.linear(1.0F, 0.0F),
                pos,
                null,
                seed,
                serverSide
        );

        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.events().emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());

        if (serverSide && level instanceof ServerLevel serverLevel) {
            double range = computeAudibleRange(sound, event.volume());
            double rangeSq = range * range;
            Entity excluded = except instanceof MinecraftEntityUnit<?> excludedUnit ? excludedUnit.get() : null;
            PlaySoundPayload payload = PlaySoundPayload.positional(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, pos.x, pos.y, pos.z, seed);
            for (ServerPlayer player : serverLevel.players()) {
                if (player == excluded) {
                    continue;
                }
                if (player.distanceToSqr(pos.x, pos.y, pos.z) <= rangeSq) {
                    sendPlayPacket(nexo.entityToUnit(player), payload);
                }
            }
            soundUnit.markPlaying(true);
            return soundUnit;
        }

        if (nexo.getSide().isClient()) {
            return playLocalClient(soundUnit, event.channel());
        }

        return null;
    }

    public @Nullable SoundUnit playEntity(
            @NotNull Entity entity,
            @NotNull EntityUnit entityUnit,
            @NotNull SoundBase sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(entity, "entity");
        Objects.requireNonNull(sound, "sound");

        Level level = entity.level();
        UUID playbackId = UUID.randomUUID();
        long seed = level.random.nextLong();
        boolean serverSide = !level.isClientSide();
        Vector3d pos = new Vector3d(entity.getX(), entity.getY(), entity.getZ());

        MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                playbackId,
                channel,
                volume,
                pitch,
                looping,
                0,
                FloatCurve.linear(1.0F, 0.0F),
                pos,
                entityUnit,
                seed,
                serverSide
        );

        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.events().emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());

        if (serverSide && level instanceof ServerLevel serverLevel) {
            double range = computeAudibleRange(sound, event.volume());
            double rangeSq = range * range;
            PlaySoundPayload payload = PlaySoundPayload.entity(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, entity.getId(), seed);
            for (ServerPlayer player : serverLevel.players()) {
                if (player.distanceToSqr(entity.getX(), entity.getY(), entity.getZ()) <= rangeSq) {
                    sendPlayPacket(nexo.entityToUnit(player), payload);
                }
            }
            soundUnit.markPlaying(true);
            return soundUnit;
        }

        if (nexo.getSide().isClient()) {
            return playLocalClient(soundUnit, event.channel());
        }

        return null;
    }

    public void stopLocal(@Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel) {
        stopClient(sound != null ? sound.location() : null, channel);
    }

    public void stopReceiver(@NotNull PacketReceiver receiver, @Nullable SoundBase sound, @Nullable Key<Key.SoundChannel> channel) {
        Objects.requireNonNull(receiver, "receiver");
        Location soundLocation = sound != null ? sound.location() : null;

        if (receiver == PacketReceiver.server()) {
            nexo.logger().error("Cannot stop sound on server from client");
            return;
        }

        if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer) {
                sendStopPacket(unit, new StopSoundPayload(null, soundLocation, channel));
            } else if (nexo.getSide().isClient() && unit.get() instanceof Player) {
                stopLocal(sound, channel);
            } else {
                nexo.logger().error("Cannot stop sound on non-player entity {}", unit.feature().location());
            }
            return;
        }

        if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel) {
                sendStopPacket(world, new StopSoundPayload(null, soundLocation, channel));
            } else if (nexo.getSide().isClient()) {
                stopLocal(sound, channel);
            } else {
                nexo.logger().error("Cannot stop sound on world {}", world.feature().location());
            }
            return;
        }

        nexo.logger().error("Cannot stop sound on unsupported receiver {}", receiver);
    }

    public void stopUnit(@NotNull MinecraftSoundUnit unit, boolean serverOwned) {
        if (serverOwned) {
            MinecraftServer server = nexo.getServer();
            if (server != null) {
                StopSoundPayload payload = new StopSoundPayload(unit.playbackId(), null, null);
                for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                    sendStopPacket(nexo.entityToUnit(player), payload);
                }
            }
        } else if (nexo.getSide().isClient()) {
            stopClient(unit.playbackId());
        }
    }

    public boolean isClientPlaying(@NotNull UUID playbackId) {
        return false;
    }

    public void handleClientPlay(@NotNull PlaySoundPayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        SoundBase sound = nexo.features().get(Feature.Type.SOUND, payload.sound()).orElse(null);
        if (sound == null) {
            nexo.logger().debug("Received play packet for unknown sound {}", payload.sound());
            return;
        }
        EntityUnit entityUnit = payload.entityId() >= 0 ? resolveClientEntity(payload.entityId()) : null;
        Vector3d pos = payload.hasPosition() ? new Vector3d(payload.x(), payload.y(), payload.z()) : null;
        FloatCurve falloff = (payload.hasPosition() || payload.entityId() >= 0)
                ? FloatCurve.linear(1.0F, 0.0F)
                : FloatCurve.constant(1.0F);

        MinecraftSoundUnit unit = new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                payload.playbackId(),
                MinecraftSound.channel(nexo, payload.channel()),
                payload.volume(),
                payload.pitch(),
                payload.looping(),
                0,
                falloff,
                pos,
                entityUnit,
                payload.seed(),
                false
        );
        SoundPlayEvent event = new SoundPlayEvent(unit);
        if (nexo.events().emit(event) == null) {
            return;
        }
        unit.volume(event.volume());
        unit.pitch(event.pitch());
        playLocalClient(unit, event.channel());
    }

    public void handleClientStop(@NotNull StopSoundPayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        if (payload.playbackId() != null) {
            stopClient(payload.playbackId());
        } else {
            stopClient(payload.sound(), MinecraftSound.channel(nexo, payload.channel()));
        }
    }

    protected void playClient(@NotNull MinecraftSoundUnit unit) {}

    protected void stopClient(@NotNull UUID playbackId) {}

    protected void stopClient(@Nullable Location soundLocation, @Nullable Key<Key.SoundChannel> channel) {}

    protected @Nullable EntityUnit resolveClientEntity(int entityId) {
        return null;
    }

    private @NotNull SoundUnit playLocalClient(@NotNull MinecraftSoundUnit soundUnit, @Nullable Key<Key.SoundChannel> effectiveChannel) {
        MinecraftSoundUnit toPlay = Objects.equals(effectiveChannel, soundUnit.channel()) ? soundUnit : new MinecraftSoundUnit(
                nexo,
                soundUnit.feature(),
                soundUnit.role(),
                soundUnit.playbackId(),
                effectiveChannel,
                soundUnit.volume(),
                soundUnit.pitch(),
                soundUnit.looping(),
                soundUnit.repeatDelay(),
                soundUnit.falloff(),
                soundUnit.position(),
                soundUnit.entity(),
                soundUnit.seed(),
                false
        );
        playClient(toPlay);
        toPlay.markPlaying(true);
        return toPlay;
    }

    private void sendPlayPacket(@NotNull PacketReceiver receiver, @NotNull PlaySoundPayload payload) {
        PacketBase<PlaySoundPayload, EntityUnit> packet = nexo.getBuiltinHandler().playSound();
        if (packet != null) {
            var unit = nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private void sendStopPacket(@NotNull PacketReceiver receiver, @NotNull StopSoundPayload payload) {
        PacketBase<StopSoundPayload, EntityUnit> packet = nexo.getBuiltinHandler().stopSound();
        if (packet != null) {
            var unit = nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private static double computeAudibleRange(@NotNull SoundBase sound, float volume) {
        Float fixed = sound.fixedRange();
        if (fixed != null) {
            return fixed;
        }
        return volume > 1.0F ? DEFAULT_AUDIBLE_RANGE * volume : DEFAULT_AUDIBLE_RANGE;
    }

}
