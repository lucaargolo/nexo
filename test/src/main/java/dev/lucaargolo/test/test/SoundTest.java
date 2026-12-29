package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.resource.audio.AudioStream;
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
import dev.lucaargolo.nexo.api.util.Key;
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

    private SoundTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        Key<Key.SoundChannel> BLOCKS_CHANNEL = TestAssertions.assertNotNull(nexo.minecraft().soundChannels().blocks(), "Missing blocks channel");
        Key<Key.SoundChannel> NEUTRAL_CHANNEL = TestAssertions.assertNotNull(nexo.minecraft().soundChannels().neutral(), "Missing neutral channel");
        Key<Key.SoundChannel> MASTER_CHANNEL = TestAssertions.assertNotNull(nexo.minecraft().soundChannels().master(), "Missing master channel");
        Key<Key.SoundChannel> MUSIC_CHANNEL = TestAssertions.assertNotNull(nexo.minecraft().soundChannels().music(), "Missing music channel");

        Key<Key.BlockSound> BREAK_SOUND = TestAssertions.assertNotNull(nexo.minecraft().blockSounds().breakSound(), "Missing break sound key");
        Key<Key.BlockSound> PLACE_SOUND = TestAssertions.assertNotNull(nexo.minecraft().blockSounds().place(), "Missing place sound key");
        Key<Key.BlockSound> HIT_SOUND = TestAssertions.assertNotNull(nexo.minecraft().blockSounds().hit(), "Missing hit sound key");
        Key<Key.BlockSound> STEP_SOUND = TestAssertions.assertNotNull(nexo.minecraft().blockSounds().step(), "Missing step sound key");
        Key<Key.BlockSound> FALL_SOUND = TestAssertions.assertNotNull(nexo.minecraft().blockSounds().fall(), "Missing fall sound key");
        AudioResource wavResource = nexo.registerResource(Resource.Type.AUDIO, WAV_AUDIO);
        AudioResource oggResource = nexo.registerResource(Resource.Type.AUDIO, OGG_AUDIO);
        AudioResource mp3Resource = nexo.registerResource(Resource.Type.AUDIO, MP3_AUDIO);

        SoundBase wavSound = nexo.registerFeature(SimpleSound.of(WAV_AUDIO, BLOCKS_CHANNEL), WAV_SOUND);
        SoundBase oggSound = nexo.registerFeature(SimpleSound.of(OGG_AUDIO, NEUTRAL_CHANNEL), OGG_SOUND);
        SoundBase mp3Sound = nexo.registerFeature(SimpleSound.builder()
                .clip(MP3_AUDIO, 0.8F, 1.2F, 2)
                .clip(WAV_AUDIO, 1.0F, 1.0F, 1)
                .channel(MASTER_CHANNEL)
                .subtitle(Text.translatable("subtitle.nexo_test.mp3"))
                .fixedRange(24.0F)
                .tag(CUSTOM_SOUND_TAG)
                .build(), MP3_SOUND);

        ModelResource blockModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));
        BlockBase soundBlock = nexo.registerFeature(new SimpleBlock(blockModel) {
            @Override
            public @Nullable SoundUnit sound(@NotNull Key<Key.BlockSound> type, @NotNull BlockUnit block) {
                if (type.equals(BREAK_SOUND) || type.equals(STEP_SOUND)) {
                    return nexo.unit(wavSound, 0.75F, 1.25F);
                }
                if (type.equals(PLACE_SOUND) || type.equals(FALL_SOUND)) {
                    return nexo.unit(oggSound, 0.75F, 1.25F);
                }
                if (type.equals(HIT_SOUND)) {
                    return nexo.unit(mp3Sound, 0.75F, 1.25F);
                }
                return null;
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
                    TestAssertions.assertEquals(MASTER_CHANNEL, mp3Sound.channel(), "MP3 sound must preserve channel");
                    TestAssertions.assertEquals(24.0F, mp3Sound.fixedRange(), "MP3 sound must preserve fixedRange");
                    TestAssertions.assertTrue(mp3Sound.is(CUSTOM_SOUND_TAG), "MP3 sound must preserve custom tag");

                    SoundUnit volUnit = nexo.unit(wavSound, 0.6F);
                    TestAssertions.assertEquals(0.6F, volUnit.volume(), "Nexo.unit(sound, volume) must set volume");
                    TestAssertions.assertEquals(1.0F, volUnit.pitch(), "Nexo.unit(sound, volume) must default pitch to 1.0");
                    SoundUnit volPitchUnit = nexo.unit(wavSound, 0.6F, 1.4F);
                    TestAssertions.assertEquals(0.6F, volPitchUnit.volume(), "Nexo.unit(sound, volume, pitch) must set volume");
                    TestAssertions.assertEquals(1.4F, volPitchUnit.pitch(), "Nexo.unit(sound, volume, pitch) must set pitch");

                    SoundBase vanillaBreak = TestAssertions.assertNotNull(
                            nexo.minecraft().sounds().blockStoneBreak(),
                            "Vanilla SoundEvent must be indexed as SoundBase"
                    );

                    // Custom block default sounds
                    BlockUnit customBlockUnit = nexo.unit(soundBlock);
                    SoundUnit customBreak = TestAssertions.assertNotNull(soundBlock.sound(BREAK_SOUND, customBlockUnit), "Custom block break sound");
                    SoundUnit customPlace = TestAssertions.assertNotNull(soundBlock.sound(PLACE_SOUND, customBlockUnit), "Custom block place sound");
                    SoundUnit customHit = TestAssertions.assertNotNull(soundBlock.sound(HIT_SOUND, customBlockUnit), "Custom block hit sound");
                    SoundUnit customStep = TestAssertions.assertNotNull(soundBlock.sound(STEP_SOUND, customBlockUnit), "Custom block step sound");
                    SoundUnit customFall = TestAssertions.assertNotNull(soundBlock.sound(FALL_SOUND, customBlockUnit), "Custom block fall sound");
                    TestAssertions.assertEquals(wavSound, customBreak.feature(), "Custom block break sound feature");
                    TestAssertions.assertEquals(oggSound, customPlace.feature(), "Custom block place sound feature");
                    TestAssertions.assertEquals(mp3Sound, customHit.feature(), "Custom block hit sound feature");
                    TestAssertions.assertEquals(wavSound, customStep.feature(), "Custom block step sound feature");
                    TestAssertions.assertEquals(oggSound, customFall.feature(), "Custom block fall sound feature");
                    TestAssertions.assertEquals(0.75F, customBreak.volume(), "Custom block break sound volume");
                    TestAssertions.assertEquals(1.25F, customBreak.pitch(), "Custom block break sound pitch");

                    // Wrapped vanilla block default sounds
                    BlockBase stone = TestAssertions.assertNotNull(nexo.minecraft().blocks().stone(), "Vanilla stone block must exist");
                    BlockUnit stoneUnit = nexo.unit(stone);
                    SoundUnit stoneBreak = TestAssertions.assertNotNull(stone.sound(BREAK_SOUND, stoneUnit), "Vanilla stone break sound must be wrapped");
                    TestAssertions.assertEquals(vanillaBreak, stoneBreak.feature(), "Vanilla stone break sound must match minecraft:block.stone.break");
                    TestAssertions.assertNotNull(stone.sound(PLACE_SOUND, stoneUnit), "Vanilla stone place sound must be wrapped");
                })
                .build(), NexoTestMod.id("sound_loading"));

        // 2. Playback APIs (World, Entity, Server -> Client, SoundPlayEvent cancellation & modification, SoundUnit.stop)
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onServer(ctx -> {
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Multiplayer test must provide world");
                    EntityUnit player = TestAssertions.assertNotNull(ctx.player(), "Multiplayer test must provide connected player");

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
                        SoundUnit worldSound = TestAssertions.assertNotNull(
                                world.playSound(wavSound, new Vector3i(0, 64, 0), 1.0F, 1.0F),
                                "WorldUnit.playSound must return SoundUnit"
                        );
                        TestAssertions.assertEquals(0.5F, worldSound.volume(), "SoundPlayEvent volume modification must apply");
                        worldSound.pitch(1.5F);
                        TestAssertions.assertEquals(1.5F, worldSound.pitch(), "SoundUnit.pitch mutation must apply");
                        worldSound.stop();

                        SoundUnit entitySound = TestAssertions.assertNotNull(
                                player.playSound(oggSound, NEUTRAL_CHANNEL, 1.0F, 1.0F, true),
                                "EntityUnit.playSound must return SoundUnit"
                        );
                        TestAssertions.assertTrue(entitySound.looping(), "EntityUnit looping flag must be preserved");
                        entitySound.stop();

                        SoundUnit privateSound = TestAssertions.assertNotNull(player.sendSound(mp3Sound, 1.0F, 1.0F), "EntityUnit.sendSound must return SoundUnit");
                        privateSound.stop();

                        TestAssertions.assertNotNull(
                                nexo.playSound(world, mp3Sound, MUSIC_CHANNEL, 0.8F, 1.0F, false),
                                "Nexo.playSound(WorldUnit, ...) must return SoundUnit"
                        );
                        nexo.stopSound(world, mp3Sound, MUSIC_CHANNEL);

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
                    SoundUnit localUiSound = TestAssertions.assertNotNull(
                            nexo.playSound(mp3Sound, MASTER_CHANNEL, 0.9F, 1.1F, false),
                            "Client local UI playSound must return SoundUnit"
                    );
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
