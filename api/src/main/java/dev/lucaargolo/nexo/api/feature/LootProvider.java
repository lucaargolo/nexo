package dev.lucaargolo.nexo.api.feature;

import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import org.jetbrains.annotations.Nullable;

public interface LootProvider {

    default @Nullable LootBase loot() {
        return null;
    }

}
