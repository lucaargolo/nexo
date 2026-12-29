package dev.lucaargolo.nexo.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomePrecipitations;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomePrecipitationsImpl implements MinecraftBiomePrecipitations {

    private final @NotNull Key<Key.BiomePrecipitation> none;
    private final @NotNull Key<Key.BiomePrecipitation> rain;
    private final @NotNull Key<Key.BiomePrecipitation> snow;

    public MinecraftBiomePrecipitationsImpl(@NotNull NexoMinecraft nexo) {
        this.none = nexo.createKey("minecraft", "none");
        this.rain = nexo.createKey("minecraft", "rain");
        this.snow = nexo.createKey("minecraft", "snow");
    }

    @Override
    public @NotNull Key<Key.BiomePrecipitation> none() {
        return this.none;
    }

    @Override
    public @NotNull Key<Key.BiomePrecipitation> rain() {
        return this.rain;
    }

    @Override
    public @NotNull Key<Key.BiomePrecipitation> snow() {
        return this.snow;
    }

}
