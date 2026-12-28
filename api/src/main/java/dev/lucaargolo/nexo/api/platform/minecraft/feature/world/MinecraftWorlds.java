package dev.lucaargolo.nexo.api.platform.minecraft.feature.world;

import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftWorlds {

    default @Nullable WorldBase overworld() {
        return null;
    }

    default @Nullable WorldBase theEnd() {
        return null;
    }

    default @Nullable WorldBase theNether() {
        return null;
    }

}
