package dev.lucaargolo.nexo.api.resource.audio;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.AudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.Mp3AudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.OggAudioLoader;
import dev.lucaargolo.nexo.api.resource.audio.loader.WavAudioLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Decoded audio data normalized to signed 16-bit little-endian PCM.
 */
public final class Audio {

    private static final @NotNull List<@NotNull AudioLoader> LOADERS = new CopyOnWriteArrayList<>();

    static {
        registerLoader(new OggAudioLoader());
        registerLoader(new WavAudioLoader());
        registerLoader(new Mp3AudioLoader());
    }

    private final @NotNull Format format;
    private final byte @NotNull [] pcm;
    private final byte @NotNull [] data;

    public Audio(@NotNull Format format, byte @NotNull [] pcm, byte @NotNull [] data) {
        this.format = Objects.requireNonNull(format, "format");
        this.pcm = Objects.requireNonNull(pcm, "pcm").clone();
        this.data = Objects.requireNonNull(data, "data").clone();
    }

    public Audio(@NotNull Format format, byte @NotNull [] pcm) {
        this(format, pcm, pcm);
    }

    public @NotNull Format format() {
        return format;
    }

    public byte @NotNull [] pcm() {
        return pcm.clone();
    }

    public byte @NotNull [] data() {
        return data.clone();
    }

    public int pcmLength() {
        return pcm.length;
    }

    public float durationSeconds() {
        int bytesPerSecond = format.bytesPerSecond();
        return bytesPerSecond > 0 ? (float) pcm.length / (float) bytesPerSecond : 0.0F;
    }

    public @NotNull AudioStream openStream() {
        return AudioStream.fromPcm(format, pcm);
    }

    public static @Nullable Audio load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, path, "sounds/", "audio", LOADERS);
    }

    public static @Nullable Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, path, data, "audio", LOADERS, true);
    }

    public static void registerLoader(@NotNull AudioLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

    public record Format(int sampleRate, int channels, int bitsPerSample) {

        public Format {
            if (sampleRate <= 0) {
                throw new IllegalArgumentException("sampleRate must be positive: " + sampleRate);
            }
            if (channels <= 0) {
                throw new IllegalArgumentException("channels must be positive: " + channels);
            }
            if (bitsPerSample != 8 && bitsPerSample != 16) {
                throw new IllegalArgumentException("bitsPerSample must be 8 or 16: " + bitsPerSample);
            }
        }

        public int bytesPerSample() {
            return bitsPerSample / 8;
        }

        public int bytesPerFrame() {
            return channels * bytesPerSample();
        }

        public int bytesPerSecond() {
            return sampleRate * bytesPerFrame();
        }

    }

}
