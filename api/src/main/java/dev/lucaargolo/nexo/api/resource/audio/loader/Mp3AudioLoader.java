package dev.lucaargolo.nexo.api.resource.audio.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.util.Location;
import javazoom.jl.decoder.Bitstream;
import javazoom.jl.decoder.Decoder;
import javazoom.jl.decoder.Header;
import javazoom.jl.decoder.SampleBuffer;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public final class Mp3AudioLoader implements ResourceLoader.Standalone<Audio> {

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".mp3");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".mp3");
    }

    @Override
    public @NotNull Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception {
        if (data.length < 3) {
            throw new IOException("MP3 data too short");
        }

        Bitstream bitstream = new Bitstream(new ByteArrayInputStream(data));
        Decoder decoder = new Decoder();
        ByteArrayOutputStream pcmOut = new ByteArrayOutputStream();
        int sampleRate = -1;
        int channels = -1;

        try {
            Header frameHeader;
            while ((frameHeader = bitstream.readFrame()) != null) {
                SampleBuffer output = (SampleBuffer) decoder.decodeFrame(frameHeader, bitstream);
                if (sampleRate < 0) {
                    sampleRate = output.getSampleFrequency();
                    channels = output.getChannelCount();
                }
                short[] samples = output.getBuffer();
                int length = output.getBufferLength();
                for (int i = 0; i < length; i++) {
                    short sample = samples[i];
                    pcmOut.write(sample & 0xFF);
                    pcmOut.write((sample >> 8) & 0xFF);
                }
                bitstream.closeFrame();
            }
        } finally {
            bitstream.close();
        }

        if (sampleRate <= 0 || channels <= 0) {
            throw new IOException("No valid MP3 frames decoded");
        }

        return new Audio(new Audio.Format(sampleRate, channels, 16), pcmOut.toByteArray(), data);
    }

}
