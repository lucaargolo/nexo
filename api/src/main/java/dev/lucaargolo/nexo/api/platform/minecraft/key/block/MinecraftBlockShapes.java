package dev.lucaargolo.nexo.api.platform.minecraft.key.block;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBlockShapes {

    default @Nullable Key<Key.BlockShape> outline() {
        return null;
    }

    default @Nullable Key<Key.BlockShape> collision() {
        return null;
    }

    default @Nullable Key<Key.BlockShape> occlusion() {
        return null;
    }

    default @Nullable Key<Key.BlockShape> support() {
        return null;
    }

    default @Nullable Key<Key.BlockShape> visual() {
        return null;
    }

    default @Nullable Key<Key.BlockShape> interaction() {
        return null;
    }

}
