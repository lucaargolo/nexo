package dev.lucaargolo.nexo.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomeColors;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBiomeColorsImpl implements MinecraftBiomeColors {

    private final @NotNull Key<Key.BiomeColor> fog;
    private final @NotNull Key<Key.BiomeColor> water;
    private final @NotNull Key<Key.BiomeColor> waterFog;
    private final @NotNull Key<Key.BiomeColor> sky;
    private final @NotNull Key<Key.BiomeColor> foliage;
    private final @NotNull Key<Key.BiomeColor> grass;

    public MinecraftBiomeColorsImpl(@NotNull NexoMinecraft nexo) {
        this.fog = nexo.createKey("minecraft", "fog");
        this.water = nexo.createKey("minecraft", "water");
        this.waterFog = nexo.createKey("minecraft", "water_fog");
        this.sky = nexo.createKey("minecraft", "sky");
        this.foliage = nexo.createKey("minecraft", "foliage");
        this.grass = nexo.createKey("minecraft", "grass");
    }

    @Override
    public @NotNull Key<Key.BiomeColor> fog() {
        return this.fog;
    }

    @Override
    public @NotNull Key<Key.BiomeColor> water() {
        return this.water;
    }

    @Override
    public @NotNull Key<Key.BiomeColor> waterFog() {
        return this.waterFog;
    }

    @Override
    public @NotNull Key<Key.BiomeColor> sky() {
        return this.sky;
    }

    @Override
    public @NotNull Key<Key.BiomeColor> foliage() {
        return this.foliage;
    }

    @Override
    public @NotNull Key<Key.BiomeColor> grass() {
        return this.grass;
    }

}
