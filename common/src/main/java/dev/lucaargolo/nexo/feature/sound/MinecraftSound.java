package dev.lucaargolo.nexo.feature.sound;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


public final class MinecraftSound extends SoundBase {

    //TODO: Replace these with proper api provided keys when those are available
    public static final @NotNull Key<Key.BlockSound> BLOCK_BREAK = Key.create("minecraft", "break");
    public static final @NotNull Key<Key.BlockSound> BLOCK_STEP = Key.create("minecraft", "step");
    public static final @NotNull Key<Key.BlockSound> BLOCK_PLACE = Key.create("minecraft", "place");
    public static final @NotNull Key<Key.BlockSound> BLOCK_HIT = Key.create("minecraft", "hit");
    public static final @NotNull Key<Key.BlockSound> BLOCK_FALL = Key.create("minecraft", "fall");

    public static final @NotNull Key<Key.FluidSound> FLUID_FILL = Key.create("minecraft", "fill");
    public static final @NotNull Key<Key.FluidSound> FLUID_EMPTY = Key.create("minecraft", "empty");
    public static final @NotNull Key<Key.FluidSound> FLUID_VAPORIZE = Key.create("minecraft", "vaporize");

    public static final @NotNull Key<Key.BiomeSound> BIOME_AMBIENT = Key.create("minecraft", "ambient");
    public static final @NotNull Key<Key.BiomeSound> BIOME_MOOD = Key.create("minecraft", "mood");
    public static final @NotNull Key<Key.BiomeSound> BIOME_ADDITIONS = Key.create("minecraft", "additions");
    public static final @NotNull Key<Key.BiomeSound> BIOME_MUSIC = Key.create("minecraft", "music");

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

    public static @NotNull Key<Key.SoundChannel> fromMinecraftSource(@NotNull SoundSource source) {
        return Key.create("minecraft", source.getName());
    }

    private static @NotNull MinecraftFeature.Identity<SoundEvent> identity(@NotNull SoundBase sound) {
        if (!(sound.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Sound " + sound.location() + " does not have a valid sound identity");
        }
        Class<MinecraftFeature.Identity<SoundEvent>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
