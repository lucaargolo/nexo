package dev.lucaargolo.nexo.api.resource.audio.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Locale;

public final class WavAudioLoader implements ResourceLoader.Standalone<Audio> {

    private static final int FORMAT_PCM = 1;
    private static final int FORMAT_IEEE_FLOAT = 3;
    private static final int FORMAT_EXTENSIBLE = 0xFFFE;

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".wav");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".wav");
    }

    @Override
    public @NotNull Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception {
        if (data.length < 12) {
            throw new IOException("WAV data too short");
        }
        ByteBuffer buf = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
        if (buf.get(0) != 'R' || buf.get(1) != 'I' || buf.get(2) != 'F' || buf.get(3) != 'F') {
            throw new IOException("Missing RIFF header");
        }
        if (buf.get(8) != 'W' || buf.get(9) != 'A' || buf.get(10) != 'V' || buf.get(11) != 'E') {
            throw new IOException("Missing WAVE identifier");
        }

        int audioFormat = -1;
        int channels = -1;
        int sampleRate = -1;
        int bitsPerSample = -1;
        byte[] rawPcm = null;

        int pos = 12;
        while (pos + 8 <= data.length) {
            int chunkId = buf.getInt(pos);
            int chunkSize = buf.getInt(pos + 4);
            pos += 8;
            if (chunkSize < 0 || pos + chunkSize > data.length) {
                chunkSize = Math.clamp(chunkSize, 0, data.length - pos);
            }

            // "fmt " in little-endian: 0x20746d66
            if (chunkId == 0x20746d66) {
                if (chunkSize < 16) {
                    throw new IOException("Invalid WAV fmt chunk");
                }
                audioFormat = buf.getShort(pos) & 0xFFFF;
                channels = buf.getShort(pos + 2) & 0xFFFF;
                sampleRate = buf.getInt(pos + 4);
                bitsPerSample = buf.getShort(pos + 14) & 0xFFFF;
                if (audioFormat == FORMAT_EXTENSIBLE && chunkSize >= 40) {
                    audioFormat = buf.getShort(pos + 24) & 0xFFFF;
                }
            } else if (chunkId == 0x61746164) { // "data"
                rawPcm = new byte[chunkSize];
                System.arraycopy(data, pos, rawPcm, 0, chunkSize);
            }

            pos += chunkSize + (chunkSize & 1);
        }

        if (channels <= 0 || sampleRate <= 0 || bitsPerSample <= 0 || rawPcm == null) {
            throw new IOException("Incomplete WAV file: missing fmt or data chunk");
        }

        byte[] pcm16 = convertToPcm16(audioFormat, bitsPerSample, rawPcm);
        return new Audio(new Audio.Format(sampleRate, channels, 16), pcm16, data);
    }

    private static byte @NotNull [] convertToPcm16(int audioFormat, int bitsPerSample, byte @NotNull [] raw) throws IOException {
        if (audioFormat == FORMAT_PCM) {
            return switch (bitsPerSample) {
                case 8 -> {
                    byte[] out = new byte[raw.length * 2];
                    for (int i = 0; i < raw.length; i++) {
                        int sample = ((raw[i] & 0xFF) - 128) << 8;
                        out[i * 2] = (byte) (sample & 0xFF);
                        out[i * 2 + 1] = (byte) ((sample >> 8) & 0xFF);
                    }
                    yield out;
                }
                case 16 -> raw;
                case 24 -> {
                    int samples = raw.length / 3;
                    byte[] out = new byte[samples * 2];
                    for (int i = 0; i < samples; i++) {
                        out[i * 2] = raw[i * 3 + 1];
                        out[i * 2 + 1] = raw[i * 3 + 2];
                    }
                    yield out;
                }
                case 32 -> {
                    int samples = raw.length / 4;
                    byte[] out = new byte[samples * 2];
                    for (int i = 0; i < samples; i++) {
                        out[i * 2] = raw[i * 4 + 2];
                        out[i * 2 + 1] = raw[i * 4 + 3];
                    }
                    yield out;
                }
                default -> throw new IOException("Unsupported WAV PCM bit depth: " + bitsPerSample);
            };
        }

        if (audioFormat == FORMAT_IEEE_FLOAT && bitsPerSample == 32) {
            int samples = raw.length / 4;
            ByteBuffer in = ByteBuffer.wrap(raw).order(ByteOrder.LITTLE_ENDIAN);
            byte[] out = new byte[samples * 2];
            for (int i = 0; i < samples; i++) {
                float f = Math.clamp(in.getFloat(i * 4), -1.0F, 1.0F);
                int sample = Math.round(f * 32767.0F);
                out[i * 2] = (byte) (sample & 0xFF);
                out[i * 2 + 1] = (byte) ((sample >> 8) & 0xFF);
            }
            return out;
        }

        throw new IOException("Unsupported WAV audio format " + audioFormat + " (" + bitsPerSample + "-bit)");
    }

}
