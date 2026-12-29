package dev.lucaargolo.nexo.api.resource.audio;

import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

public interface AudioStream extends AutoCloseable {

    @Override
    default void close() throws IOException {}

    @NotNull Audio.Format format();

    /**
     * Reads up to {@code maxBytes} of signed 16-bit little-endian PCM data.
     * Returns an empty buffer when the end of the stream has been reached.
     */
    @NotNull ByteBuffer read(int maxBytes) throws IOException;

    static @NotNull AudioStream fromPcm(@NotNull Audio.Format format, byte @NotNull [] pcm) {
        Objects.requireNonNull(format, "format");
        Objects.requireNonNull(pcm, "pcm");
        return new PcmAudioStream(format, pcm);
    }

    final class PcmAudioStream implements AudioStream {

        private final @NotNull Audio.Format format;
        private final byte @NotNull [] pcm;
        private int position = 0;
        private boolean closed = false;

        private PcmAudioStream(@NotNull Audio.Format format, byte @NotNull [] pcm) {
            this.format = format;
            this.pcm = pcm;
        }

        @Override
        public @NotNull Audio.Format format() {
            return format;
        }

        @Override
        public @NotNull ByteBuffer read(int maxBytes) throws IOException {
            if (closed) {
                throw new IOException("AudioStream is closed");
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
