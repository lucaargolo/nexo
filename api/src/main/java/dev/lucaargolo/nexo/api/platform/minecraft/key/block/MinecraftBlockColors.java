package dev.lucaargolo.nexo.api.platform.minecraft.key.block;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftBlockColors {

    default @Nullable Key<Key.BlockColor> map() {
        return null;
    }

}
