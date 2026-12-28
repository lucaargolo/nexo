package dev.lucaargolo.nexo.api.platform.minecraft.key.render;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftRenderLayers {

    default @Nullable Key<Key.RenderLayer> solid() {
        return null;
    }

    default @Nullable Key<Key.RenderLayer> cutout() {
        return null;
    }

    default @Nullable Key<Key.RenderLayer> cutoutMipped() {
        return null;
    }

    default @Nullable Key<Key.RenderLayer> translucent() {
        return null;
    }

    default @Nullable Key<Key.RenderLayer> tripwire() {
        return null;
    }

}
