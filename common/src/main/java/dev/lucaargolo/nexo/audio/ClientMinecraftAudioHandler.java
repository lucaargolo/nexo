package dev.lucaargolo.nexo.audio;

import com.mojang.blaze3d.audio.SoundBuffer;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.audio.Audio;
import dev.lucaargolo.nexo.api.audio.AudioStream;
import dev.lucaargolo.nexo.api.audio.SoundAttenuation;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.sound.MinecraftSound;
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
public class ClientMinecraftAudioHandler extends MinecraftAudioHandler {

    private static @Nullable ClientMinecraftAudioHandler instance;

    private final Map<UUID, NexoSoundInstance> activeSounds = new ConcurrentHashMap<>();
    private final Map<ResourceLocation, Location> virtualPathToResource = new ConcurrentHashMap<>();

    public ClientMinecraftAudioHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
        instance = this;
    }

    public static @Nullable ClientMinecraftAudioHandler instance() {
        return instance;
    }

    @Override
    protected void playClient(@NotNull MinecraftSoundUnit unit) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        NexoSoundInstance soundInstance = new NexoSoundInstance(unit);
        activeSounds.put(unit.playbackId(), soundInstance);
        minecraft.execute(() -> {
            SoundManager manager = minecraft.getSoundManager();
            if (manager != null) {
                manager.play(soundInstance);
            }
        });
    }

    @Override
    protected void stopClient(@NotNull UUID playbackId) {
        NexoSoundInstance soundInstance = activeSounds.remove(playbackId);
        if (soundInstance == null) {
            return;
        }
        soundInstance.stopNow();
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(() -> {
                SoundManager manager = minecraft.getSoundManager();
                if (manager != null) {
                    manager.stop(soundInstance);
                }
            });
        }
    }

    @Override
    protected void stopClient(@Nullable Location soundLocation, @Nullable SoundChannel channel) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        ResourceLocation mcSound = soundLocation != null ? NexoMinecraft.rl(soundLocation) : null;
        SoundSource mcSource = channel != null ? MinecraftSound.toMinecraftSource(channel) : null;

        activeSounds.entrySet().removeIf(entry -> {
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

    @Override
    public boolean isClientPlaying(@NotNull UUID playbackId) {
        NexoSoundInstance soundInstance = activeSounds.get(playbackId);
        if (soundInstance == null) {
            return false;
        }
        if (soundInstance.isStopped()) {
            activeSounds.remove(playbackId, soundInstance);
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.getSoundManager() == null) {
            return false;
        }
        return minecraft.getSoundManager().isActive(soundInstance);
    }

    @Override
    protected @Nullable EntityUnit resolveClientEntity(int entityId) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return null;
        }
        Entity entity = minecraft.level.getEntity(entityId);
        return entity != null ? nexo.entityToUnit(entity) : null;
    }

    public void injectSounds(@NotNull Map<ResourceLocation, WeighedSoundEvents> registry, @NotNull SoundEngine soundEngine) {
        virtualPathToResource.clear();

        for (AudioResource resource : this.nexo.getResources(Resource.Type.AUDIO).values()) {
            ResourceLocation id = NexoMinecraft.rl(resource.location());
            virtualPathToResource.put(Sound.SOUND_LISTER.idToFile(id), resource.location());
            virtualPathToResource.put(id, resource.location());
        }

        for (SoundBase sound : MinecraftFeature.SOUND.values()) {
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
                virtualPathToResource.put(Sound.SOUND_LISTER.idToFile(clipId), clip.audio());
                virtualPathToResource.put(clipId, clip.audio());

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

    public @Nullable CompletableFuture<SoundBuffer> resolveCompleteBuffer(@NotNull ResourceLocation path) {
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

    @SuppressWarnings("checkstyle:NoFullyQualifiedClassName")
    public @Nullable CompletableFuture<net.minecraft.client.sounds.AudioStream> resolveAudioStream(@NotNull ResourceLocation path, boolean loop) {
        AudioResource resource = resolveAudioResource(path);
        if (resource == null) {
            return null;
        }
        return CompletableFuture.supplyAsync(() -> {
            Audio audio = resource.audio();
            return new MinecraftAudioStream(audio, loop);
        });
    }

    private @Nullable AudioResource resolveAudioResource(@NotNull ResourceLocation path) {
        Map<Location, AudioResource> resources = this.nexo.getResources(Resource.Type.AUDIO);
        Location mapped = virtualPathToResource.get(path);
        if (mapped != null) {
            AudioResource registered = resources.get(mapped);
            if (registered != null) {
                return registered;
            }
        }
        Location direct = NexoMinecraft.id(path);
        return resources.get(direct);
    }

    private static @NotNull AudioFormat toJavaAudioFormat(@NotNull Audio.Format format) {
        return new AudioFormat(format.sampleRate(), format.bitsPerSample(), format.channels(), true, false);
    }

    @SuppressWarnings("checkstyle:NoFullyQualifiedClassName")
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

    private final class NexoSoundInstance extends AbstractTickableSoundInstance {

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
            activeSounds.remove(unit.playbackId(), this);
        }

    }

}
