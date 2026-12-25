package dev.lucaargolo.nexo.audio;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.SoundAttenuation;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.event.SoundPlayEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.packet.Packet;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.util.Location;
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

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

public class MinecraftAudioHandler {

    private static final double DEFAULT_AUDIBLE_RANGE = 16.0;

    protected final @NotNull NexoMinecraft nexo;
    private final Map<Location, SoundBase> registeredSounds = new ConcurrentHashMap<>();
    private final Map<Location, AudioResource> registeredResources = new ConcurrentHashMap<>();

    private @Nullable PlaySoundPacket playPacket;
    private @Nullable StopSoundPacket stopPacket;

    public MinecraftAudioHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public void init() {
        PlayPayloadData playData = nexo.registerFeature(new PlayPayloadData(), Location.of(NexoMinecraft.MOD_ID, "sound_play_data"));
        StopPayloadData stopData = nexo.registerFeature(new StopPayloadData(), Location.of(NexoMinecraft.MOD_ID, "sound_stop_data"));
        this.playPacket = nexo.registerFeature(new PlaySoundPacket(playData), Location.of(NexoMinecraft.MOD_ID, "sound_play"));
        this.stopPacket = nexo.registerFeature(new StopSoundPacket(stopData), Location.of(NexoMinecraft.MOD_ID, "sound_stop"));
    }

    public void registerSound(@NotNull SoundBase sound) {
        registeredSounds.put(sound.location(), sound);
    }

    public void registerResource(@NotNull AudioResource resource) {
        registeredResources.put(resource.location(), resource);
    }

    public @NotNull Collection<@NotNull SoundBase> registeredSounds() {
        return Collections.unmodifiableCollection(registeredSounds.values());
    }

    public @Nullable AudioResource registeredResource(@NotNull Location location) {
        return registeredResources.get(location);
    }

    public @NotNull SoundUnit createUnit(@NotNull SoundBase sound) {
        return new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                UUID.randomUUID(),
                sound.channel(),
                1.0F,
                1.0F,
                false,
                0,
                SoundAttenuation.NONE,
                null,
                null,
                ThreadLocalRandom.current().nextLong(),
                false
        );
    }

    public @Nullable SoundUnit playLocal(
            @NotNull SoundBase sound,
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(channel, "channel");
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
                SoundAttenuation.NONE,
                null,
                null,
                seed,
                false
        );
        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());
        return playLocalClient(soundUnit, event.channel());
    }

    public @Nullable SoundUnit playReceiver(
            @NotNull PacketReceiver receiver,
            @NotNull SoundBase sound,
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(receiver, "receiver");
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(channel, "channel");

        if (receiver == PacketReceiver.server()) {
            nexo.getLogger().error("Cannot send sound {} from client to server", sound.location());
            return null;
        }

        UUID playbackId = UUID.randomUUID();
        long seed = ThreadLocalRandom.current().nextLong();

        if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer) {
                MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                        nexo, sound, sound.role(), playbackId, channel, volume, pitch, looping,
                        0, SoundAttenuation.NONE, null, null, seed, true
                );
                SoundPlayEvent event = new SoundPlayEvent(soundUnit);
                if (nexo.emit(event) == null) {
                    return null;
                }
                soundUnit.volume(event.volume());
                soundUnit.pitch(event.pitch());
                sendPlayPacket(unit, PlayPayload.global(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, seed));
                soundUnit.markPlaying(true);
                return soundUnit;
            }
            if (nexo.getSide().isClient() && unit.get() instanceof Player) {
                return playLocal(sound, channel, volume, pitch, looping);
            }
            nexo.getLogger().error("Cannot send sound {} to non-player entity {}", sound.location(), unit.feature().location());
            return null;
        }

        if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel) {
                MinecraftSoundUnit soundUnit = new MinecraftSoundUnit(
                        nexo, sound, sound.role(), playbackId, channel, volume, pitch, looping,
                        0, SoundAttenuation.NONE, null, null, seed, true
                );
                SoundPlayEvent event = new SoundPlayEvent(soundUnit);
                if (nexo.emit(event) == null) {
                    return null;
                }
                soundUnit.volume(event.volume());
                soundUnit.pitch(event.pitch());
                sendPlayPacket(world, PlayPayload.global(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, seed));
                soundUnit.markPlaying(true);
                return soundUnit;
            }
            if (nexo.getSide().isClient()) {
                return playLocal(sound, channel, volume, pitch, looping);
            }
            nexo.getLogger().error("Cannot send sound {} to world {}", sound.location(), world.feature().location());
            return null;
        }

        nexo.getLogger().error("Cannot send sound {} to unsupported receiver {}", sound.location(), receiver);
        return null;
    }

    public @Nullable SoundUnit playWorld(
            @NotNull Level level,
            @Nullable EntityUnit except,
            @NotNull SoundBase sound,
            @NotNull Vector3d pos,
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(pos, "pos");
        Objects.requireNonNull(channel, "channel");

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
                SoundAttenuation.LINEAR,
                pos,
                null,
                seed,
                serverSide
        );

        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());

        if (serverSide && level instanceof ServerLevel serverLevel) {
            double range = computeAudibleRange(sound, event.volume());
            double rangeSq = range * range;
            Entity excluded = except instanceof MinecraftEntityUnit<?> excludedUnit ? excludedUnit.get() : null;
            PlayPayload payload = PlayPayload.positional(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, pos.x, pos.y, pos.z, seed);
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
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        Objects.requireNonNull(entity, "entity");
        Objects.requireNonNull(sound, "sound");
        Objects.requireNonNull(channel, "channel");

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
                SoundAttenuation.LINEAR,
                pos,
                entityUnit,
                seed,
                serverSide
        );

        SoundPlayEvent event = new SoundPlayEvent(soundUnit);
        if (nexo.emit(event) == null) {
            return null;
        }
        soundUnit.volume(event.volume());
        soundUnit.pitch(event.pitch());

        if (serverSide && level instanceof ServerLevel serverLevel) {
            double range = computeAudibleRange(sound, event.volume());
            double rangeSq = range * range;
            PlayPayload payload = PlayPayload.entity(playbackId, sound.location(), event.channel(), event.volume(), event.pitch(), looping, entity.getId(), seed);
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

    public void stopLocal(@Nullable SoundBase sound, @Nullable SoundChannel channel) {
        stopClient(sound != null ? sound.location() : null, channel);
    }

    public void stopReceiver(@NotNull PacketReceiver receiver, @Nullable SoundBase sound, @Nullable SoundChannel channel) {
        Objects.requireNonNull(receiver, "receiver");
        Location soundLocation = sound != null ? sound.location() : null;

        if (receiver == PacketReceiver.server()) {
            nexo.getLogger().error("Cannot stop sound on server from client");
            return;
        }

        if (receiver instanceof MinecraftEntityUnit<?> unit) {
            if (unit.get() instanceof ServerPlayer) {
                sendStopPacket(unit, new StopPayload(null, soundLocation, channel));
            } else if (nexo.getSide().isClient() && unit.get() instanceof Player) {
                stopLocal(sound, channel);
            } else {
                nexo.getLogger().error("Cannot stop sound on non-player entity {}", unit.feature().location());
            }
            return;
        }

        if (receiver instanceof MinecraftWorldUnit world) {
            if (world.get() instanceof ServerLevel) {
                sendStopPacket(world, new StopPayload(null, soundLocation, channel));
            } else if (nexo.getSide().isClient()) {
                stopLocal(sound, channel);
            } else {
                nexo.getLogger().error("Cannot stop sound on world {}", world.feature().location());
            }
            return;
        }

        nexo.getLogger().error("Cannot stop sound on unsupported receiver {}", receiver);
    }

    public void stopUnit(@NotNull MinecraftSoundUnit unit, boolean serverOwned) {
        if (serverOwned) {
            MinecraftServer server = nexo.getServer();
            if (server != null) {
                StopPayload payload = new StopPayload(unit.playbackId(), null, null);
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

    protected void playClient(@NotNull MinecraftSoundUnit unit) {

    }

    protected void stopClient(@NotNull UUID playbackId) {

    }

    protected void stopClient(@Nullable Location soundLocation, @Nullable SoundChannel channel) {

    }

    protected @Nullable EntityUnit resolveClientEntity(int entityId) {
        return null;
    }

    private @NotNull SoundUnit playLocalClient(@NotNull MinecraftSoundUnit soundUnit, @NotNull SoundChannel effectiveChannel) {
        MinecraftSoundUnit toPlay = effectiveChannel == soundUnit.channel() ? soundUnit : new MinecraftSoundUnit(
                nexo,
                soundUnit.feature(),
                soundUnit.role(),
                soundUnit.playbackId(),
                effectiveChannel,
                soundUnit.volume(),
                soundUnit.pitch(),
                soundUnit.looping(),
                soundUnit.repeatDelay(),
                soundUnit.attenuation(),
                soundUnit.position(),
                soundUnit.entity(),
                soundUnit.seed(),
                false
        );
        playClient(toPlay);
        toPlay.markPlaying(true);
        return toPlay;
    }

    private static double computeAudibleRange(@NotNull SoundBase sound, float volume) {
        Float fixed = sound.fixedRange();
        if (fixed != null) {
            return fixed;
        }
        return volume > 1.0F ? DEFAULT_AUDIBLE_RANGE * volume : DEFAULT_AUDIBLE_RANGE;
    }

    private void sendPlayPacket(@NotNull PacketReceiver receiver, @NotNull PlayPayload payload) {
        if (playPacket == null) {
            return;
        }
        playPacket.send(nexo, receiver, payload);
    }

    private void sendStopPacket(@NotNull PacketReceiver receiver, @NotNull StopPayload payload) {
        if (stopPacket == null) {
            return;
        }
        stopPacket.send(nexo, receiver, payload);
    }

    private void handleClientPlay(@NotNull PlayPayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        SoundBase sound = nexo.getFeature(Feature.Type.SOUND, payload.sound());
        if (sound == null) {
            nexo.getLogger().debug("Received play packet for unknown sound {}", payload.sound());
            return;
        }
        EntityUnit entityUnit = payload.entityId() >= 0 ? resolveClientEntity(payload.entityId()) : null;
        Vector3d pos = payload.hasPosition() ? new Vector3d(payload.x(), payload.y(), payload.z()) : null;
        SoundAttenuation attenuation = (payload.hasPosition() || payload.entityId() >= 0) ? SoundAttenuation.LINEAR : SoundAttenuation.NONE;

        MinecraftSoundUnit unit = new MinecraftSoundUnit(
                nexo,
                sound,
                sound.role(),
                payload.playbackId(),
                payload.channel(),
                payload.volume(),
                payload.pitch(),
                payload.looping(),
                0,
                attenuation,
                pos,
                entityUnit,
                payload.seed(),
                false
        );
        SoundPlayEvent event = new SoundPlayEvent(unit);
        if (nexo.emit(event) == null) {
            return;
        }
        unit.volume(event.volume());
        unit.pitch(event.pitch());
        playLocalClient(unit, event.channel());
    }

    private void handleClientStop(@NotNull StopPayload payload) {
        if (!nexo.getSide().isClient()) {
            return;
        }
        if (payload.playbackId() != null) {
            stopClient(payload.playbackId());
        } else {
            stopClient(payload.sound(), payload.channel());
        }
    }

    public record PlayPayload(
            @NotNull UUID playbackId,
            @NotNull Location sound,
            @NotNull SoundChannel channel,
            float volume,
            float pitch,
            boolean looping,
            boolean hasPosition,
            double x,
            double y,
            double z,
            int entityId,
            long seed
    ) {
        static @NotNull PlayPayload global(@NotNull UUID id, @NotNull Location sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping, long seed) {
            return new PlayPayload(id, sound, channel, volume, pitch, looping, false, 0.0, 0.0, 0.0, -1, seed);
        }

        static @NotNull PlayPayload positional(@NotNull UUID id, @NotNull Location sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping, double x, double y, double z, long seed) {
            return new PlayPayload(id, sound, channel, volume, pitch, looping, true, x, y, z, -1, seed);
        }

        static @NotNull PlayPayload entity(@NotNull UUID id, @NotNull Location sound, @NotNull SoundChannel channel, float volume, float pitch, boolean looping, int entityId, long seed) {
            return new PlayPayload(id, sound, channel, volume, pitch, looping, false, 0.0, 0.0, 0.0, entityId, seed);
        }
    }

    public record StopPayload(
            @Nullable UUID playbackId,
            @Nullable Location sound,
            @Nullable SoundChannel channel
    ) {
    }

    private final class PlaySoundPacket extends Packet<PlayPayload, EntityUnit> {

        private final @NotNull PlayPayloadData payloadData;

        private PlaySoundPacket(@NotNull PlayPayloadData data) {
            super(data, EntityUnit.class);
            this.payloadData = data;
        }

        void send(@NotNull NexoMinecraft nexo, @NotNull PacketReceiver receiver, @NotNull PlayPayload payload) {
            payloadData.setOutgoing(payload);
            try {
                nexo.sendPacket(receiver, this);
            } finally {
                payloadData.clearOutgoing();
            }
        }

        @Override
        public void handle(@NotNull EntityUnit receiver) {
            handleClientPlay(value());
        }

    }

    private final class StopSoundPacket extends Packet<StopPayload, EntityUnit> {

        private final @NotNull StopPayloadData payloadData;

        private StopSoundPacket(@NotNull StopPayloadData data) {
            super(data, EntityUnit.class);
            this.payloadData = data;
        }

        void send(@NotNull NexoMinecraft nexo, @NotNull PacketReceiver receiver, @NotNull StopPayload payload) {
            payloadData.setOutgoing(payload);
            try {
                nexo.sendPacket(receiver, this);
            } finally {
                payloadData.clearOutgoing();
            }
        }

        @Override
        public void handle(@NotNull EntityUnit receiver) {
            handleClientStop(value());
        }

    }

    private static final class PlayPayloadData extends DataBase<PlayPayload> {

        private static final PlayPayload INITIAL = PlayPayload.global(
                new UUID(0L, 0L),
                Location.of(NexoMinecraft.MOD_ID, "empty"),
                SoundChannel.MASTER,
                1.0F,
                1.0F,
                false,
                0L
        );

        private final ThreadLocal<PlayPayload> outgoing = new ThreadLocal<>();

        void setOutgoing(@NotNull PlayPayload payload) {
            outgoing.set(payload);
        }

        void clearOutgoing() {
            outgoing.remove();
        }

        @Override
        public @NotNull PlayPayload initial() {
            PlayPayload pending = outgoing.get();
            return pending != null ? pending : INITIAL;
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull PlayPayload v) {
            byte[] soundBytes = v.sound().toString().getBytes(StandardCharsets.UTF_8);
            ByteBuffer buf = ByteBuffer.allocate(16 + 4 + soundBytes.length + 1 + 4 + 4 + 1 + 1 + 24 + 4 + 8);
            buf.putLong(v.playbackId().getMostSignificantBits());
            buf.putLong(v.playbackId().getLeastSignificantBits());
            buf.putInt(soundBytes.length);
            buf.put(soundBytes);
            buf.put((byte) v.channel().ordinal());
            buf.putFloat(v.volume());
            buf.putFloat(v.pitch());
            buf.put((byte) (v.looping() ? 1 : 0));
            buf.put((byte) (v.hasPosition() ? 1 : 0));
            buf.putDouble(v.x());
            buf.putDouble(v.y());
            buf.putDouble(v.z());
            buf.putInt(v.entityId());
            buf.putLong(v.seed());
            buf.flip();
            return buf;
        }

        @Override
        public @NotNull PlayPayload read(@NotNull ByteBuffer buf) {
            UUID id = new UUID(buf.getLong(), buf.getLong());
            int len = buf.getInt();
            byte[] bytes = new byte[len];
            buf.get(bytes);
            Location sound = Location.parse(new String(bytes, StandardCharsets.UTF_8));
            SoundChannel channel = SoundChannel.values()[buf.get() & 0xFF];
            float volume = buf.getFloat();
            float pitch = buf.getFloat();
            boolean looping = buf.get() != 0;
            boolean hasPosition = buf.get() != 0;
            double x = buf.getDouble();
            double y = buf.getDouble();
            double z = buf.getDouble();
            int entityId = buf.getInt();
            long seed = buf.getLong();
            return new PlayPayload(id, sound, channel, volume, pitch, looping, hasPosition, x, y, z, entityId, seed);
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull PlayPayload value) {
            JsonObject obj = new JsonObject();
            obj.addProperty("id", value.playbackId().toString());
            obj.addProperty("sound", value.sound().toString());
            obj.addProperty("channel", value.channel().name());
            obj.addProperty("volume", value.volume());
            obj.addProperty("pitch", value.pitch());
            obj.addProperty("looping", value.looping());
            obj.addProperty("hasPosition", value.hasPosition());
            obj.addProperty("x", value.x());
            obj.addProperty("y", value.y());
            obj.addProperty("z", value.z());
            obj.addProperty("entityId", value.entityId());
            obj.addProperty("seed", value.seed());
            return obj;
        }

        @Override
        public @NotNull PlayPayload deserialize(@NotNull JsonElement element) {
            JsonObject obj = element.getAsJsonObject();
            return new PlayPayload(
                    UUID.fromString(obj.get("id").getAsString()),
                    Location.parse(obj.get("sound").getAsString()),
                    SoundChannel.valueOf(obj.get("channel").getAsString()),
                    obj.get("volume").getAsFloat(),
                    obj.get("pitch").getAsFloat(),
                    obj.get("looping").getAsBoolean(),
                    obj.get("hasPosition").getAsBoolean(),
                    obj.get("x").getAsDouble(),
                    obj.get("y").getAsDouble(),
                    obj.get("z").getAsDouble(),
                    obj.get("entityId").getAsInt(),
                    obj.get("seed").getAsLong()
            );
        }

    }

    private static final class StopPayloadData extends DataBase<StopPayload> {

        private static final StopPayload INITIAL = new StopPayload(null, null, null);

        private final ThreadLocal<StopPayload> outgoing = new ThreadLocal<>();

        void setOutgoing(@NotNull StopPayload payload) {
            outgoing.set(payload);
        }

        void clearOutgoing() {
            outgoing.remove();
        }

        @Override
        public @NotNull StopPayload initial() {
            StopPayload pending = outgoing.get();
            return pending != null ? pending : INITIAL;
        }

        @Override
        public @NotNull ByteBuffer write(@NotNull StopPayload v) {
            byte[] soundBytes = v.sound() != null ? v.sound().toString().getBytes(StandardCharsets.UTF_8) : new byte[0];
            ByteBuffer buf = ByteBuffer.allocate(3 + 16 + 4 + soundBytes.length + 1);
            buf.put((byte) (v.playbackId() != null ? 1 : 0));
            if (v.playbackId() != null) {
                buf.putLong(v.playbackId().getMostSignificantBits());
                buf.putLong(v.playbackId().getLeastSignificantBits());
            }
            buf.put((byte) (v.sound() != null ? 1 : 0));
            if (v.sound() != null) {
                buf.putInt(soundBytes.length);
                buf.put(soundBytes);
            }
            buf.put((byte) (v.channel() != null ? 1 : 0));
            if (v.channel() != null) {
                buf.put((byte) v.channel().ordinal());
            }
            buf.flip();
            return buf;
        }

        @Override
        public @NotNull StopPayload read(@NotNull ByteBuffer buf) {
            UUID id = buf.get() != 0 ? new UUID(buf.getLong(), buf.getLong()) : null;
            Location sound = null;
            if (buf.get() != 0) {
                int len = buf.getInt();
                byte[] bytes = new byte[len];
                buf.get(bytes);
                sound = Location.parse(new String(bytes, StandardCharsets.UTF_8));
            }
            SoundChannel channel = buf.get() != 0 ? SoundChannel.values()[buf.get() & 0xFF] : null;
            return new StopPayload(id, sound, channel);
        }

        @Override
        public @NotNull JsonElement serialize(@NotNull StopPayload value) {
            JsonObject obj = new JsonObject();
            if (value.playbackId() != null) {
                obj.addProperty("id", value.playbackId().toString());
            }
            if (value.sound() != null) {
                obj.addProperty("sound", value.sound().toString());
            }
            if (value.channel() != null) {
                obj.addProperty("channel", value.channel().name());
            }
            return obj;
        }

        @Override
        public @NotNull StopPayload deserialize(@NotNull JsonElement element) {
            JsonObject obj = element.getAsJsonObject();
            UUID id = obj.has("id") ? UUID.fromString(obj.get("id").getAsString()) : null;
            Location sound = obj.has("sound") ? Location.parse(obj.get("sound").getAsString()) : null;
            SoundChannel channel = obj.has("channel") ? SoundChannel.valueOf(obj.get("channel").getAsString()) : null;
            return new StopPayload(id, sound, channel);
        }

    }

}
