package dev.lucaargolo.nexo.api.platform.minecraft.key.world;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftLightLayers {

    default @Nullable Key<Key.LightLayer> block() {
        return null;
    }

    default @Nullable Key<Key.LightLayer> sky() {
        return null;
    }

}
