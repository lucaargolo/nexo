package dev.lucaargolo.nexo.api.audio;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.audio.loader.AudioLoader;
import dev.lucaargolo.nexo.api.audio.loader.Mp3AudioLoader;
import dev.lucaargolo.nexo.api.audio.loader.OggAudioLoader;
import dev.lucaargolo.nexo.api.audio.loader.WavAudioLoader;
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

    private static final @NotNull List<AudioLoader> LOADERS = new CopyOnWriteArrayList<>();

    private final @NotNull Format format;
    private final byte @NotNull [] pcm;
    private final byte @NotNull [] sourceData;

    public Audio(@NotNull Format format, byte @NotNull [] pcm, byte @NotNull [] sourceData) {
        this.format = Objects.requireNonNull(format, "format");
        this.pcm = Objects.requireNonNull(pcm, "pcm").clone();
        this.sourceData = Objects.requireNonNull(sourceData, "sourceData").clone();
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

    public byte @NotNull [] sourceData() {
        return sourceData.clone();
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

    public static @Nullable Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        for (AudioLoader loader : LOADERS) {
            if (!loader.supports(path)) {
                continue;
            }
            Audio audio = load(loader, nexo, path, data);
            if (audio != null) {
                return audio;
            }
        }
        for (AudioLoader loader : LOADERS) {
            Audio audio = load(loader, nexo, path, data);
            if (audio != null) {
                return audio;
            }
        }
        return null;
    }

    public static @Nullable Audio load(@NotNull Nexo nexo, @NotNull Location path) {
        Audio audio = loadResource(nexo, path);
        if (audio != null) {
            return audio;
        }

        if (!path.path().contains("sounds/")) {
            audio = loadResource(nexo, path.withPathPrefix("sounds/"));
            if (audio != null) {
                return audio;
            }
        }

        nexo.getLogger().debug("Could not find audio for location {}", path);
        return null;
    }

    private static @Nullable Audio loadResource(@NotNull Nexo nexo, @NotNull Location path) {
        for (AudioLoader loader : LOADERS) {
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = nexo.loadResource(resolvedPath);
                if (data == null) {
                    continue;
                }
                Audio audio = load(loader, nexo, resolvedPath, data);
                if (audio != null) {
                    return audio;
                }
            }
        }
        return null;
    }

    private static @Nullable Audio load(
            @NotNull AudioLoader loader,
            @NotNull Nexo nexo,
            @NotNull Location path,
            byte @NotNull [] data
    ) {
        try {
            return loader.load(nexo, path, data);
        } catch (Exception e) {
            nexo.getLogger().debug("Failed to parse audio {} with {}: {}", path, loader.getClass().getSimpleName(), e.getMessage());
            return null;
        }
    }

    public static void registerLoader(@NotNull AudioLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

    static {
        registerLoader(new OggAudioLoader());
        registerLoader(new WavAudioLoader());
        registerLoader(new Mp3AudioLoader());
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
