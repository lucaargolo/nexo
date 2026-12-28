package dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBiomePrecipitations {

    default @Nullable Key<Key.BiomePrecipitation> none() {
        return null;
    }

    default @Nullable Key<Key.BiomePrecipitation> rain() {
        return null;
    }

    default @Nullable Key<Key.BiomePrecipitation> snow() {
        return null;
    }

}
