package dev.lucaargolo.nexo.api.platform.minecraft.key.item;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftItemRarities {

    default @Nullable Key<Key.ItemRarity> common() {
        return null;
    }

    default @Nullable Key<Key.ItemRarity> uncommon() {
        return null;
    }

    default @Nullable Key<Key.ItemRarity> rare() {
        return null;
    }

    default @Nullable Key<Key.ItemRarity> epic() {
        return null;
    }

}
