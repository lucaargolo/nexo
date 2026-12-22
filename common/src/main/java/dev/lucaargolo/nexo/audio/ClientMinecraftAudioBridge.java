package dev.lucaargolo.nexo.audio;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.Audio;
import dev.lucaargolo.nexo.api.audio.AudioStream;
import dev.lucaargolo.nexo.api.audio.SoundAttenuation;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
import dev.lucaargolo.nexo.resource.audio.MinecraftAudioResource;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.sound.MinecraftSoundUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.WeighedSoundEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantFloat;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import javax.sound.sampled.AudioFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@SideExclusive(Side.CLIENT)
public final class ClientMinecraftAudioBridge {

    private static final Map<UUID, NexoSoundInstance> ACTIVE_SOUNDS = new ConcurrentHashMap<>();
    private static final Map<ResourceLocation, Location> VIRTUAL_PATH_TO_RESOURCE = new ConcurrentHashMap<>();

    private ClientMinecraftAudioBridge() {
    }

    public static void play(@NotNull MinecraftSoundUnit unit) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        NexoSoundInstance instance = new NexoSoundInstance(unit);
        ACTIVE_SOUNDS.put(unit.playbackId(), instance);
        minecraft.execute(() -> {
            SoundManager manager = minecraft.getSoundManager();
            if (manager != null) {
                manager.play(instance);
            }
        });
    }

    public static void stop(@NotNull UUID playbackId) {
        NexoSoundInstance instance = ACTIVE_SOUNDS.remove(playbackId);
        if (instance == null) {
            return;
        }
        instance.stopNow();
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(() -> {
                SoundManager manager = minecraft.getSoundManager();
                if (manager != null) {
                    manager.stop(instance);
                }
            });
        }
    }

    public static void stop(@Nullable Location soundLocation, @Nullable SoundChannel channel) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        ResourceLocation mcSound = soundLocation != null ? NexoMinecraft.rl(soundLocation) : null;
        SoundSource mcSource = channel != null ? MinecraftSound.toMinecraftSource(channel) : null;

        ACTIVE_SOUNDS.entrySet().removeIf(entry -> {
            NexoSoundInstance inst = entry.getValue();
            boolean matchesSound = mcSound == null || inst.getLocation().equals(mcSound);
            boolean matchesChannel = channel == null || inst.unit.channel() == channel;
            if (matchesSound && matchesChannel) {
                inst.stopNow();
                return true;
            }
            return false;
        });

        minecraft.execute(() -> {
            SoundManager manager = minecraft.getSoundManager();
            if (manager != null) {
                manager.stop(mcSound, mcSource);
            }
        });
    }

    public static boolean isPlaying(@NotNull UUID playbackId) {
        NexoSoundInstance instance = ACTIVE_SOUNDS.get(playbackId);
        if (instance == null) {
            return false;
        }
        if (instance.isStopped()) {
            ACTIVE_SOUNDS.remove(playbackId, instance);
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.getSoundManager() == null) {
            return false;
        }
        return minecraft.getSoundManager().isActive(instance);
    }

    public static @Nullable EntityUnit resolveEntity(@NotNull NexoMinecraft nexo, int entityId) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return null;
        }
        Entity entity = minecraft.level.getEntity(entityId);
        return entity != null ? nexo.entityToUnit(entity) : null;
    }

    public static void injectSounds(@NotNull Map<ResourceLocation, WeighedSoundEvents> registry, @NotNull SoundEngine soundEngine) {
        VIRTUAL_PATH_TO_RESOURCE.clear();

        for (AudioResource resource : MinecraftAudioResource.all()) {
            ResourceLocation id = NexoMinecraft.rl(resource.location());
            VIRTUAL_PATH_TO_RESOURCE.put(Sound.SOUND_LISTER.idToFile(id), resource.location());
            VIRTUAL_PATH_TO_RESOURCE.put(id, resource.location());
        }

        for (SoundBase sound : dev.lucaargolo.nexo.feature.MinecraftFeature.SOUND.values()) {
            if (sound instanceof MinecraftSound) {
                continue;
            }
            ResourceLocation eventId = NexoMinecraft.rl(sound.location());
            Text subtitle = sound.subtitle();
            String subtitleKey = subtitle != null
                    ? (subtitle.isTranslatable() ? subtitle.translation().key() : subtitle.plainText())
                    : null;
            WeighedSoundEvents weighed = new WeighedSoundEvents(eventId, subtitleKey);

            for (SoundBase.Clip clip : sound.clips()) {
                ResourceLocation clipId = NexoMinecraft.rl(clip.audio());
                VIRTUAL_PATH_TO_RESOURCE.put(Sound.SOUND_LISTER.idToFile(clipId), clip.audio());
                VIRTUAL_PATH_TO_RESOURCE.put(clipId, clip.audio());

                Sound mcSound = new Sound(
                        clipId,
                        ConstantFloat.of(clip.volume()),
                        ConstantFloat.of(clip.pitch()),
                        clip.weight(),
                        Sound.Type.FILE,
                        clip.stream(),
                        clip.preload(),
                        clip.attenuationDistance()
                );
                weighed.addSound(mcSound);
            }

            registry.put(eventId, weighed);
            weighed.preloadIfRequired(soundEngine);
        }
    }

    public static @Nullable CompletableFuture<SoundBuffer> resolveCompleteBuffer(@NotNull ResourceLocation path) {
        AudioResource resource = resolveAudioResource(path);
        if (resource == null) {
            return null;
        }
        return CompletableFuture.supplyAsync(() -> {
            Audio audio = resource.audio();
            byte[] pcm = audio.pcm();
            ByteBuffer direct = ByteBuffer.allocateDirect(pcm.length);
            direct.put(pcm);
            direct.flip();
            return new SoundBuffer(direct, toJavaAudioFormat(audio.format()));
        });
    }

    public static @Nullable CompletableFuture<net.minecraft.client.sounds.AudioStream> resolveAudioStream(@NotNull ResourceLocation path, boolean loop) {
        AudioResource resource = resolveAudioResource(path);
        if (resource == null) {
            return null;
        }
        return CompletableFuture.supplyAsync(() -> {
            Audio audio = resource.audio();
            return new MinecraftAudioStream(audio, loop);
        });
    }

    private static @Nullable AudioResource resolveAudioResource(@NotNull ResourceLocation path) {
        Location mapped = VIRTUAL_PATH_TO_RESOURCE.get(path);
        if (mapped != null) {
            AudioResource registered = MinecraftAudioResource.getRegistered(mapped);
            if (registered != null) {
                return registered;
            }
        }
        Location direct = NexoMinecraft.id(path);
        return MinecraftAudioResource.getRegistered(direct);
    }

    private static @NotNull AudioFormat toJavaAudioFormat(@NotNull Audio.Format format) {
        return new AudioFormat(format.sampleRate(), format.bitsPerSample(), format.channels(), true, false);
    }

    private static final class MinecraftAudioStream implements net.minecraft.client.sounds.AudioStream {

        private final @NotNull Audio audio;
        private final boolean loop;
        private final @NotNull AudioFormat javaFormat;
        private @NotNull AudioStream delegate;

        private MinecraftAudioStream(@NotNull Audio audio, boolean loop) {
            this.audio = audio;
            this.loop = loop;
            this.javaFormat = toJavaAudioFormat(audio.format());
            this.delegate = audio.openStream();
        }

        @Override
        public @NotNull AudioFormat getFormat() {
            return javaFormat;
        }

        @Override
        public @NotNull ByteBuffer read(int size) throws IOException {
            ByteBuffer chunk = delegate.read(size);
            if (!chunk.hasRemaining() && loop) {
                delegate.close();
                delegate = audio.openStream();
                chunk = delegate.read(size);
            }
            return chunk;
        }

        @Override
        public void close() throws IOException {
            delegate.close();
        }

    }

    private static final class NexoSoundInstance extends AbstractTickableSoundInstance {

        private final @NotNull MinecraftSoundUnit unit;
        private final @Nullable Entity entity;

        private NexoSoundInstance(@NotNull MinecraftSoundUnit unit) {
            super(
                    MinecraftSound.event(unit.feature()),
                    MinecraftSound.toMinecraftSource(unit.channel()),
                    RandomSource.create(unit.seed())
            );
            this.unit = unit;
            this.entity = unit.entity() instanceof MinecraftEntityUnit<?> entityUnit ? entityUnit.get() : null;
            this.looping = unit.looping();
            this.delay = unit.repeatDelay();
            this.attenuation = unit.attenuation() == SoundAttenuation.NONE
                    ? SoundInstance.Attenuation.NONE
                    : SoundInstance.Attenuation.LINEAR;
            this.relative = unit.attenuation() == SoundAttenuation.NONE;
            syncFromUnit();
        }

        private void syncFromUnit() {
            this.volume = unit.isPaused() ? 0.0F : unit.volume();
            this.pitch = unit.pitch();
            this.looping = unit.looping();
            if (entity != null) {
                this.x = entity.getX();
                this.y = entity.getY();
                this.z = entity.getZ();
            } else {
                Vector3d pos = unit.position();
                if (pos != null) {
                    this.x = pos.x;
                    this.y = pos.y;
                    this.z = pos.z;
                }
            }
        }

        @Override
        public boolean canStartSilent() {
            return true;
        }

        @Override
        public void tick() {
            if (entity != null && entity.isRemoved()) {
                stopNow();
                return;
            }
            syncFromUnit();
        }

        void stopNow() {
            this.stop();
            unit.markPlaying(false);
            ACTIVE_SOUNDS.remove(unit.playbackId(), this);
        }

    }

}
