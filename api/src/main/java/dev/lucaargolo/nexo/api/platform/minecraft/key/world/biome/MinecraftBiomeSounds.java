package dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBiomeSounds {

    default @Nullable Key<Key.BiomeSound> ambient() {
        return null;
    }

    default @Nullable Key<Key.BiomeSound> mood() {
        return null;
    }

    default @Nullable Key<Key.BiomeSound> additions() {
        return null;
    }

    default @Nullable Key<Key.BiomeSound> music() {
        return null;
    }

}
