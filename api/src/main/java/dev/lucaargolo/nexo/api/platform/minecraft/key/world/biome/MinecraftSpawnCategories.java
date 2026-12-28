package dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftSpawnCategories {

    default @Nullable Key<Key.SpawnCategory> monster() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> creature() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> ambient() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> axolotls() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> undergroundWaterCreature() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> waterCreature() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> waterAmbient() {
        return null;
    }

    default @Nullable Key<Key.SpawnCategory> misc() {
        return null;
    }

}
