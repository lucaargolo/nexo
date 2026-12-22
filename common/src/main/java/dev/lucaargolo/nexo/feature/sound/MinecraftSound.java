package dev.lucaargolo.nexo.feature.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.audio.SoundChannel;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class MinecraftSound extends SoundBase {

    private MinecraftSound(@NotNull NexoMinecraft nexo, @NotNull Holder<SoundEvent> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.SOUND, holder));
        MinecraftFeature.SOUND.identifyMinecraft(nexo, this, holder);
    }

    @Override
    public @Nullable Float fixedRange() {
        SoundEvent event = identity(this).value();
        float r1 = event.getRange(1.0F);
        float r2 = event.getRange(2.0F);
        return Float.compare(r1, r2) == 0 ? r1 : null;
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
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

    public static @NotNull SoundSource toMinecraftSource(@NotNull SoundChannel channel) {
        return switch (channel) {
            case MASTER, UI -> SoundSource.MASTER;
            case MUSIC -> SoundSource.MUSIC;
            case AMBIENT -> SoundSource.AMBIENT;
            case WORLD -> SoundSource.BLOCKS;
            case ENTITY -> SoundSource.NEUTRAL;
            case PLAYER -> SoundSource.PLAYERS;
            case WEATHER -> SoundSource.WEATHER;
            case VOICE -> SoundSource.VOICE;
        };
    }

    public static @NotNull SoundChannel fromMinecraftSource(@NotNull SoundSource source) {
        return switch (source) {
            case MASTER -> SoundChannel.MASTER;
            case MUSIC, RECORDS -> SoundChannel.MUSIC;
            case WEATHER -> SoundChannel.WEATHER;
            case BLOCKS -> SoundChannel.WORLD;
            case HOSTILE, NEUTRAL -> SoundChannel.ENTITY;
            case PLAYERS -> SoundChannel.PLAYER;
            case AMBIENT -> SoundChannel.AMBIENT;
            case VOICE -> SoundChannel.VOICE;
        };
    }

    private static @NotNull MinecraftFeature.Identity<SoundEvent> identity(@NotNull SoundBase sound) {
        if (!(sound.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Sound " + sound.location() + " does not have a valid sound identity");
        }
        Class<MinecraftFeature.Identity<SoundEvent>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
