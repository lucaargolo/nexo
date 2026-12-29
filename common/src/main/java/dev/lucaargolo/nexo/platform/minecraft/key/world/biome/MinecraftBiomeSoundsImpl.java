package dev.lucaargolo.nexo.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomeSounds;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomeSoundsImpl implements MinecraftBiomeSounds {

    private final @NotNull Key<Key.BiomeSound> ambient;
    private final @NotNull Key<Key.BiomeSound> mood;
    private final @NotNull Key<Key.BiomeSound> additions;
    private final @NotNull Key<Key.BiomeSound> music;

    public MinecraftBiomeSoundsImpl(@NotNull NexoMinecraft nexo) {
        this.ambient = nexo.createKey("minecraft", "ambient");
        this.mood = nexo.createKey("minecraft", "mood");
        this.additions = nexo.createKey("minecraft", "additions");
        this.music = nexo.createKey("minecraft", "music");
    }

    @Override
    public @NotNull Key<Key.BiomeSound> ambient() {
        return this.ambient;
    }

    @Override
    public @NotNull Key<Key.BiomeSound> mood() {
        return this.mood;
    }

    @Override
    public @NotNull Key<Key.BiomeSound> additions() {
        return this.additions;
    }

    @Override
    public @NotNull Key<Key.BiomeSound> music() {
        return this.music;
    }

}
