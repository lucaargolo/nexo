package dev.lucaargolo.nexo.api.platform.minecraft.key.block;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBlockSounds {

    default @Nullable Key<Key.BlockSound> breakSound() {
        return null;
    }

    default @Nullable Key<Key.BlockSound> step() {
        return null;
    }

    default @Nullable Key<Key.BlockSound> place() {
        return null;
    }

    default @Nullable Key<Key.BlockSound> hit() {
        return null;
    }

    default @Nullable Key<Key.BlockSound> fall() {
        return null;
    }

}
