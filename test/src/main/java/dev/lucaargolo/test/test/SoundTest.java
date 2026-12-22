package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.audio.Audio;
import dev.lucaargolo.nexo.api.audio.AudioStream;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.event.SoundPlayEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SimpleSound;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.audio.AudioResource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public final class SoundTest {

    public static final Location WAV_AUDIO = NexoTestMod.id("test_wav");
    public static final Location OGG_AUDIO = NexoTestMod.id("test_ogg");
    public static final Location MP3_AUDIO = NexoTestMod.id("test_mp3");

    public static final Location WAV_SOUND = NexoTestMod.id("sound_wav");
    public static final Location OGG_SOUND = NexoTestMod.id("sound_ogg");
    public static final Location MP3_SOUND = NexoTestMod.id("sound_mp3");
    public static final Location SOUND_BLOCK = NexoTestMod.id("sound_test_block");

    public static final Feature.Tag CUSTOM_SOUND_TAG = new Feature.Tag(NexoTestMod.id("custom_sound"));

    private SoundTest() {
    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        AudioResource wavResource = nexo.registerResource(Resource.Type.AUDIO, WAV_AUDIO);
        AudioResource oggResource = nexo.registerResource(Resource.Type.AUDIO, OGG_AUDIO);
        AudioResource mp3Resource = nexo.registerResource(Resource.Type.AUDIO, MP3_AUDIO);

        SoundBase wavSound = nexo.registerFeature(SimpleSound.of(WAV_AUDIO, SoundChannel.WORLD), WAV_SOUND);
        SoundBase oggSound = nexo.registerFeature(SimpleSound.of(OGG_AUDIO, SoundChannel.ENTITY), OGG_SOUND);
        SoundBase mp3Sound = nexo.registerFeature(SimpleSound.builder()
                .clip(MP3_AUDIO, 0.8F, 1.2F, 2)
                .clip(WAV_AUDIO, 1.0F, 1.0F, 1)
                .channel(SoundChannel.UI)
                .subtitle(Text.translatable("subtitle.nexo_test.mp3"))
                .fixedRange(24.0F)
                .tag(CUSTOM_SOUND_TAG)
                .build(), MP3_SOUND);

        ModelResource blockModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));
        BlockBase soundBlock = nexo.registerFeature(new SimpleBlock(blockModel) {
            @Override
            public @Nullable SoundBase breakSound(@NotNull BlockUnit block) {
                return wavSound;
            }

            @Override
            public @Nullable SoundBase placeSound(@NotNull BlockUnit block) {
                return oggSound;
            }

            @Override
            public @Nullable SoundBase hitSound(@NotNull BlockUnit block) {
                return mp3Sound;
            }

            @Override
            public @Nullable SoundBase stepSound(@NotNull BlockUnit block) {
                return wavSound;
            }

            @Override
            public @Nullable SoundBase fallSound(@NotNull BlockUnit block) {
                return oggSound;
            }

            @Override
            public float soundVolume(@NotNull BlockUnit block) {
                return 0.75F;
            }

            @Override
            public float soundPitch(@NotNull BlockUnit block) {
                return 1.25F;
            }
        }, SOUND_BLOCK);
        nexo.registerFeature(new BlockItem(soundBlock, category), SOUND_BLOCK);

        // 1. Audio decoding (WAV, OGG, MP3) & SoundBase / BlockBase metadata
        nexo.registerFeature(SimpleTest.loading()
                .onLoad(ctx -> {
                    assertValidAudio("WAV", wavResource);
                    assertValidAudio("OGG", oggResource);
                    assertValidAudio("MP3", mp3Resource);

                    TestAssertions.assertEquals(wavSound, nexo.getFeature(Feature.Type.SOUND, WAV_SOUND), "WAV sound must be registered");
                    TestAssertions.assertEquals(2, mp3Sound.clips().size(), "MP3 sound must keep both weighted clips");
                    TestAssertions.assertEquals(SoundChannel.UI, mp3Sound.channel(), "MP3 sound must preserve channel");
                    TestAssertions.assertEquals(24.0F, mp3Sound.fixedRange(), "MP3 sound must preserve fixedRange");
                    TestAssertions.assertTrue(mp3Sound.is(CUSTOM_SOUND_TAG), "MP3 sound must preserve custom tag");

                    SoundBase vanillaBreak = nexo.getFeature(Feature.Type.SOUND, Location.of("minecraft", "block.stone.break"));
                    TestAssertions.assertNotNull(vanillaBreak, "Vanilla SoundEvent must be indexed as SoundBase");

                    // Custom block default sounds
                    BlockUnit customBlockUnit = nexo.unit(soundBlock);
                    TestAssertions.assertEquals(wavSound, soundBlock.breakSound(customBlockUnit), "Custom block breakSound");
                    TestAssertions.assertEquals(oggSound, soundBlock.placeSound(customBlockUnit), "Custom block placeSound");
                    TestAssertions.assertEquals(mp3Sound, soundBlock.hitSound(customBlockUnit), "Custom block hitSound");
                    TestAssertions.assertEquals(wavSound, soundBlock.stepSound(customBlockUnit), "Custom block stepSound");
                    TestAssertions.assertEquals(oggSound, soundBlock.fallSound(customBlockUnit), "Custom block fallSound");
                    TestAssertions.assertEquals(0.75F, soundBlock.soundVolume(customBlockUnit), "Custom block soundVolume");
                    TestAssertions.assertEquals(1.25F, soundBlock.soundPitch(customBlockUnit), "Custom block soundPitch");

                    // Wrapped vanilla block default sounds
                    BlockBase stone = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone"));
                    TestAssertions.assertNotNull(stone, "Vanilla stone block must exist");
                    BlockUnit stoneUnit = nexo.unit(stone);
                    TestAssertions.assertEquals(vanillaBreak, stone.breakSound(stoneUnit), "Vanilla stone breakSound must match minecraft:block.stone.break");
                    TestAssertions.assertNotNull(stone.placeSound(stoneUnit), "Vanilla stone placeSound must be wrapped");
                })
                .build(), NexoTestMod.id("sound_loading"));

        // 2. Playback APIs (World, Entity, Server -> Client, SoundPlayEvent cancellation & modification, SoundUnit.stop)
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onServer(ctx -> {
                    WorldUnit world = ctx.world();
                    EntityUnit player = ctx.player();
                    TestAssertions.assertNotNull(player, "Multiplayer test must provide connected player");

                    AtomicInteger eventsSeen = new AtomicInteger();
                    AtomicBoolean cancelNext = new AtomicBoolean(false);
                    Predicate<SoundPlayEvent> listener = event -> {
                        eventsSeen.incrementAndGet();
                        if (cancelNext.get()) {
                            return false;
                        }
                        event.volume(0.5F);
                        return true;
                    };

                    nexo.on(SoundPlayEvent.class, listener);
                    try {
                        SoundUnit worldSound = world.playSound(wavSound, new Vector3i(0, 64, 0), 1.0F, 1.0F);
                        TestAssertions.assertNotNull(worldSound, "WorldUnit.playSound must return SoundUnit");
                        TestAssertions.assertEquals(0.5F, worldSound.volume(), "SoundPlayEvent volume modification must apply");
                        worldSound.pitch(1.5F);
                        TestAssertions.assertEquals(1.5F, worldSound.pitch(), "SoundUnit.pitch mutation must apply");
                        worldSound.stop();

                        SoundUnit entitySound = player.playSound(oggSound, SoundChannel.ENTITY, 1.0F, 1.0F, true);
                        TestAssertions.assertNotNull(entitySound, "EntityUnit.playSound must return SoundUnit");
                        TestAssertions.assertTrue(entitySound.looping(), "EntityUnit looping flag must be preserved");
                        entitySound.stop();

                        SoundUnit privateSound = player.sendSound(mp3Sound, 1.0F, 1.0F);
                        TestAssertions.assertNotNull(privateSound, "EntityUnit.sendSound must return SoundUnit");
                        privateSound.stop();

                        SoundUnit worldBroadcast = nexo.playSound(world, mp3Sound, SoundChannel.MUSIC, 0.8F, 1.0F, false);
                        TestAssertions.assertNotNull(worldBroadcast, "Nexo.playSound(WorldUnit, ...) must return SoundUnit");
                        nexo.stopSound(world, mp3Sound, SoundChannel.MUSIC);

                        // Cannot send sound to server
                        TestAssertions.assertTrue(nexo.playSound(PacketReceiver.server(), wavSound) == null, "playSound(PacketReceiver.server(), ...) must return null");

                        // Cancellation test
                        cancelNext.set(true);
                        SoundUnit cancelled = world.playSound(wavSound, new Vector3i(0, 64, 0));
                        TestAssertions.assertTrue(cancelled == null, "Cancelled SoundPlayEvent must return null");
                        TestAssertions.assertEquals(5, eventsSeen.get(), "All 5 valid sound play attempts must emit SoundPlayEvent");
                    } finally {
                        nexo.off(SoundPlayEvent.class, listener);
                    }
                })
                .onClient(ctx -> {
                    SoundUnit localUiSound = nexo.playSound(mp3Sound, SoundChannel.UI, 0.9F, 1.1F, false);
                    TestAssertions.assertNotNull(localUiSound, "Client local UI playSound must return SoundUnit");
                    TestAssertions.assertEquals(0.9F, localUiSound.volume(), "Client UI sound volume");
                    TestAssertions.assertEquals(1.1F, localUiSound.pitch(), "Client UI sound pitch");
                    localUiSound.stop();
                    TestAssertions.assertTrue(nexo.playSound(PacketReceiver.server(), wavSound) == null, "Client cannot send sound to server");
                })
                .build(), NexoTestMod.id("sound_playback"));
    }

    private static void assertValidAudio(@NotNull String label, @NotNull AudioResource resource) {
        TestAssertions.assertTrue(resource.resolved(), label + " resource must be resolved");
        Audio audio = resource.audio();
        TestAssertions.assertEquals(44100, audio.format().sampleRate(), label + " sampleRate must be 44100");
        TestAssertions.assertEquals(1, audio.format().channels(), label + " channels must be 1");
        TestAssertions.assertEquals(16, audio.format().bitsPerSample(), label + " bitsPerSample must be 16");
        TestAssertions.assertTrue(audio.pcmLength() > 4000, label + " decoded PCM must be non-empty");
        TestAssertions.assertTrue(audio.durationSeconds() > 0.1F, label + " duration must be > 0.1s");

        // Verify AudioStream reads the full PCM cleanly
        int totalRead = 0;
        try (AudioStream stream = audio.openStream()) {
            while (true) {
                ByteBuffer chunk = stream.read(4096);
                if (!chunk.hasRemaining()) {
                    break;
                }
                totalRead += chunk.remaining();
            }
        } catch (Exception e) {
            throw new AssertionError(label + " AudioStream failed", e);
        }
        TestAssertions.assertEquals(audio.pcmLength(), totalRead, label + " AudioStream must read exact PCM length");
    }

}
