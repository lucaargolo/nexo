package dev.lucaargolo.nexo.api.platform.minecraft.key.world;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftSignals {

    default @Nullable Key<Key.Signal> redstoneWeak() {
        return null;
    }

    default @Nullable Key<Key.Signal> redstoneStrong() {
        return null;
    }

    default @Nullable Key<Key.Signal> analog() {
        return null;
    }

}
