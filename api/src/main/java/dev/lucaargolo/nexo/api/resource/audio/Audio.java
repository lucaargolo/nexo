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

import java.io.IOException;
import java.nio.ByteBuffer;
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

    public @NotNull Stream openStream() {
        return Stream.fromPCM(format, pcm);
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

    public interface Stream extends AutoCloseable {

        @Override
        default void close() throws IOException {}

        @NotNull Format format();

        /**
         * Reads up to {@code maxBytes} of signed 16-bit little-endian PCM data.
         * Returns an empty buffer when the end of the stream has been reached.
         */
        @NotNull ByteBuffer read(int maxBytes) throws IOException;

        static @NotNull Stream fromPCM(@NotNull Format format, byte @NotNull [] pcm) {
            Objects.requireNonNull(format, "format");
            Objects.requireNonNull(pcm, "pcm");
            return new PCM(format, pcm);
        }

        final class PCM implements Stream {

            private final @NotNull Format format;
            private final byte @NotNull [] pcm;
            private int position = 0;
            private boolean closed = false;

            private PCM(@NotNull Format format, byte @NotNull [] pcm) {
                this.format = format;
                this.pcm = pcm;
            }

            @Override
            public @NotNull Format format() {
                return format;
            }

            @Override
            public @NotNull ByteBuffer read(int maxBytes) throws IOException {
                if (closed) {
                    throw new IOException("Audio.Stream is closed");
                }
                if (maxBytes <= 0 || position >= pcm.length) {
                    return ByteBuffer.allocateDirect(0);
                }
                int frameSize = format.bytesPerFrame();
                int remaining = pcm.length - position;
                int toRead = Math.min(maxBytes, remaining);
                if (frameSize > 1 && toRead >= frameSize) {
                    toRead -= toRead % frameSize;
                }
                ByteBuffer buffer = ByteBuffer.allocateDirect(toRead);
                buffer.put(pcm, position, toRead);
                buffer.flip();
                position += toRead;
                return buffer;
            }

            @Override
            public void close() {
                closed = true;
            }

        }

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
