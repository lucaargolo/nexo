package dev.lucaargolo.nexo.api.platform.minecraft.key.render;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftModelLights {

    default @Nullable Key<Key.ModelLight> gui() {
        return null;
    }

    default @Nullable Key<Key.ModelLight> block() {
        return null;
    }

}
