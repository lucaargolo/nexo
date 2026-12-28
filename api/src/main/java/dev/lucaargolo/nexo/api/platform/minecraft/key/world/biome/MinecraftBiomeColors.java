package dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBiomeColors {

    default @Nullable Key<Key.BiomeColor> fog() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> water() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> waterFog() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> sky() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> foliage() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> grass() {
        return null;
    }

    default @Nullable Key<Key.BiomeColor> dryFoliage() {
        return null;
    }

}
