package dev.lucaargolo.nexo.api.platform.minecraft.key.block;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBlockMobilities {

    default @Nullable Key<Key.BlockMobility> normal() {
        return null;
    }

    default @Nullable Key<Key.BlockMobility> destroy() {
        return null;
    }

    default @Nullable Key<Key.BlockMobility> block() {
        return null;
    }

    default @Nullable Key<Key.BlockMobility> ignore() {
        return null;
    }

    default @Nullable Key<Key.BlockMobility> pushOnly() {
        return null;
    }

}
