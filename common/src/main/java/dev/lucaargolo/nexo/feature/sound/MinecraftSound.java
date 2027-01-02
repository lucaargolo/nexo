package dev.lucaargolo.nexo.feature.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class MinecraftSound extends SoundBase {

    private MinecraftSound(@NotNull NexoMinecraft nexo, @NotNull Holder<SoundEvent> holder) {
        super(MinecraftFeature.SOUND.createMinecraftIdentity(nexo, holder), MinecraftRoleType.uncraft(nexo, Type.SOUND, holder));
    }

    @Override
    public @Nullable Float fixedRange() {
        SoundEvent event = identity(this).value();
        float r1 = event.getRange(1.0F);
        float r2 = event.getRange(2.0F);
        return Float.compare(r1, r2) == 0 ? r1 : null;
    }

    public static SoundBase register(NexoMinecraft nexo, SoundBase sound) {
        ResourceLocation id = NexoMinecraft.rl(sound.location());
        Holder<SoundEvent> holder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.SOUND_EVENT, id, MinecraftFeature.SOUND.craft(nexo, sound));
        identity(sound).bind(holder);
        nexo.getAudioHandler().registerSound(sound);
        return sound;
    }

    public static SoundBase index(NexoMinecraft nexo, Holder<SoundEvent> holder) {
        return new MinecraftSound(nexo, holder);
    }

    public static SoundEvent craft(NexoMinecraft nexo, SoundBase sound) {
        ResourceLocation id = NexoMinecraft.rl(sound.location());
        Float fixedRange = sound.fixedRange();
        return fixedRange != null ? SoundEvent.createFixedRangeEvent(id, fixedRange) : SoundEvent.createVariableRangeEvent(id);
    }

    public static @NotNull SoundEvent event(@NotNull SoundBase sound) {
        return identity(sound).value();
    }

    public static @NotNull Holder<SoundEvent> holder(@NotNull SoundBase sound) {
        return identity(sound).holder();
    }

    public static @NotNull SoundSource toMinecraftSource(@Nullable Key<Key.SoundChannel> channel) {
        if (channel != null && channel.namespace().equals("minecraft")) {
            for (SoundSource source : SoundSource.values()) {
                if (source.getName().equals(channel.path())) {
                    return source;
                }
            }
        }
        return SoundSource.MASTER;
    }

    public static @NotNull Key<Key.SoundChannel> fromMinecraftSource(@NotNull Nexo nexo, @NotNull SoundSource source) {
        var channels = nexo.minecraft().v1211().keys().soundChannel();
        return Objects.requireNonNull(switch (source) {
            case MASTER -> channels.master();
            case MUSIC -> channels.music();
            case RECORDS -> channels.records();
            case WEATHER -> channels.weather();
            case BLOCKS -> channels.blocks();
            case HOSTILE -> channels.hostile();
            case NEUTRAL -> channels.neutral();
            case PLAYERS -> channels.players();
            case AMBIENT -> channels.ambient();
            case VOICE -> channels.voice();
        });
    }

    public static @Nullable Key<Key.SoundChannel> channel(@NotNull Nexo nexo, @Nullable Location location) {
        if (location != null && location.namespace().equals("minecraft")) {
            for (SoundSource source : SoundSource.values()) {
                if (source.getName().equals(location.path())) {
                    return fromMinecraftSource(nexo, source);
                }
            }
        }
        return null;
    }

    private static @NotNull MinecraftFeature.Identity<SoundBase, SoundEvent> identity(@NotNull SoundBase sound) {
        if (!(sound.identity() instanceof MinecraftFeature.Identity<?, ?> identity)) {
            throw new IllegalStateException("Sound " + sound.location() + " does not have a valid sound identity");
        }
        Class<MinecraftFeature.Identity<SoundBase, SoundEvent>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
