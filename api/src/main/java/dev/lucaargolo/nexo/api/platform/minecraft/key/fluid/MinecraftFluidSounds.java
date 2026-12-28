package dev.lucaargolo.nexo.api.platform.minecraft.key.fluid;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftFluidSounds {

    default @Nullable Key<Key.FluidSound> fill() {
        return null;
    }

    default @Nullable Key<Key.FluidSound> empty() {
        return null;
    }

    default @Nullable Key<Key.FluidSound> vaporize() {
        return null;
    }

}
