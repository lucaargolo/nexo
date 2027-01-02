package dev.lucaargolo.nexo.api.resource.audio.loader;

import com.jcraft.jogg.Packet;
import com.jcraft.jogg.Page;
import com.jcraft.jogg.StreamState;
import com.jcraft.jogg.SyncState;
import com.jcraft.jorbis.Block;
import com.jcraft.jorbis.Comment;
import com.jcraft.jorbis.DspState;
import com.jcraft.jorbis.Info;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public final class OggAudioLoader implements ResourceLoader.Standalone<Audio> {

    private static final int READ_BUFFER_SIZE = 4096;

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".ogg");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return List.of(".ogg");
    }

    @Override
    public @NotNull Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception {
        if (data.length < 4 || data[0] != 'O' || data[1] != 'g' || data[2] != 'g' || data[3] != 'S') {
            throw new IOException("Missing OggS capture pattern");
        }

        ByteArrayInputStream input = new ByteArrayInputStream(data);
        SyncState syncState = new SyncState();
        StreamState streamState = new StreamState();
        Page page = new Page();
        Packet packet = new Packet();
        Info info = new Info();
        Comment comment = new Comment();
        DspState dspState = new DspState();
        Block block = new Block(dspState);

        ByteArrayOutputStream pcmOut = new ByteArrayOutputStream();
        int sampleRate = -1;
        int channels = -1;

        syncState.init();
        try {
            boolean endOfInput = false;
            while (!endOfInput) {
                int index = syncState.buffer(READ_BUFFER_SIZE);
                int bytes = input.read(syncState.data, index, READ_BUFFER_SIZE);
                if (bytes <= 0) {
                    break;
                }
                syncState.wrote(bytes);

                if (syncState.pageout(page) != 1) {
                    if (bytes < READ_BUFFER_SIZE) {
                        break;
                    }
                    throw new IOException("Input does not appear to be an Ogg bitstream");
                }

                streamState.init(page.serialno());
                info.init();
                comment.init();

                if (streamState.pagein(page) < 0) {
                    throw new IOException("Error reading first page of Ogg bitstream");
                }
                if (streamState.packetout(packet) != 1) {
                    throw new IOException("Error reading initial header packet");
                }
                if (info.synthesis_headerin(comment, packet) < 0) {
                    throw new IOException("Ogg bitstream does not contain Vorbis audio data");
                }

                int headerPackets = 0;
                while (headerPackets < 2) {
                    while (headerPackets < 2) {
                        int result = syncState.pageout(page);
                        if (result == 0) {
                            break;
                        }
                        if (result == 1) {
                            streamState.pagein(page);
                            while (headerPackets < 2) {
                                int pktResult = streamState.packetout(packet);
                                if (pktResult == 0) {
                                    break;
                                }
                                if (pktResult == -1) {
                                    throw new IOException("Corrupt secondary Vorbis header");
                                }
                                info.synthesis_headerin(comment, packet);
                                headerPackets++;
                            }
                        }
                    }
                    if (headerPackets < 2) {
                        index = syncState.buffer(READ_BUFFER_SIZE);
                        bytes = input.read(syncState.data, index, READ_BUFFER_SIZE);
                        if (bytes <= 0) {
                            throw new IOException("End of file before finding all Vorbis headers");
                        }
                        syncState.wrote(bytes);
                    }
                }

                sampleRate = info.rate;
                channels = info.channels;
                int convSize = READ_BUFFER_SIZE / Math.max(1, channels);
                byte[] convBuffer = new byte[convSize * 2 * channels];

                dspState.synthesis_init(info);
                block.init(dspState);

                float[][][] pcmFloat = new float[1][][];
                int[] pcmIndex = new int[channels];

                boolean eos = false;
                while (!eos) {
                    while (!eos) {
                        int result = syncState.pageout(page);
                        if (result == 0) {
                            break;
                        }
                        if (result == -1) {
                            continue;
                        }
                        streamState.pagein(page);
                        while (true) {
                            int pktResult = streamState.packetout(packet);
                            if (pktResult == 0) {
                                break;
                            }
                            if (pktResult == -1) {
                                continue;
                            }
                            if (block.synthesis(packet) == 0) {
                                dspState.synthesis_blockin(block);
                            }
                            int samples;
                            while ((samples = dspState.synthesis_pcmout(pcmFloat, pcmIndex)) > 0) {
                                float[][] channelData = pcmFloat[0];
                                int bout = Math.min(samples, convSize);
                                for (int ch = 0; ch < channels; ch++) {
                                    int ptr = ch * 2;
                                    int mono = pcmIndex[ch];
                                    for (int j = 0; j < bout; j++) {
                                        int val = (int) (channelData[ch][mono + j] * 32767.0F);
                                        if (val > 32767) {
                                            val = 32767;
                                        } else if (val < -32768) {
                                            val = -32768;
                                        }
                                        convBuffer[ptr] = (byte) (val & 0xFF);
                                        convBuffer[ptr + 1] = (byte) ((val >> 8) & 0xFF);
                                        ptr += 2 * channels;
                                    }
                                }
                                pcmOut.write(convBuffer, 0, 2 * channels * bout);
                                dspState.synthesis_read(bout);
                            }
                        }
                        if (page.eos() != 0) {
                            eos = true;
                        }
                    }

                    if (!eos) {
                        index = syncState.buffer(READ_BUFFER_SIZE);
                        bytes = input.read(syncState.data, index, READ_BUFFER_SIZE);
                        if (bytes <= 0) {
                            eos = true;
                            endOfInput = true;
                        } else {
                            syncState.wrote(bytes);
                        }
                    }
                }

                streamState.clear();
                block.clear();
                dspState.clear();
                info.clear();
            }
        } finally {
            syncState.clear();
        }

        if (sampleRate <= 0 || channels <= 0) {
            throw new IOException("Failed to decode Ogg Vorbis audio");
        }

        return new Audio(new Audio.Format(sampleRate, channels, 16), pcmOut.toByteArray(), data);
    }

}
