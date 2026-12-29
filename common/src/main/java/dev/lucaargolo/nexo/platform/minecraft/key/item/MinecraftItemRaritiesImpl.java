package dev.lucaargolo.nexo.platform.minecraft.key.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.item.MinecraftItemRarities;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftItemRaritiesImpl implements MinecraftItemRarities {

    private final @NotNull Key<Key.ItemRarity> common;
    private final @NotNull Key<Key.ItemRarity> uncommon;
    private final @NotNull Key<Key.ItemRarity> rare;
    private final @NotNull Key<Key.ItemRarity> epic;

    public MinecraftItemRaritiesImpl(@NotNull NexoMinecraft nexo) {
        this.common = nexo.createKey("minecraft", "common");
        this.uncommon = nexo.createKey("minecraft", "uncommon");
        this.rare = nexo.createKey("minecraft", "rare");
        this.epic = nexo.createKey("minecraft", "epic");
    }

    @Override
    public @NotNull Key<Key.ItemRarity> common() {
        return this.common;
    }

    @Override
    public @NotNull Key<Key.ItemRarity> uncommon() {
        return this.uncommon;
    }

    @Override
    public @NotNull Key<Key.ItemRarity> rare() {
        return this.rare;
    }

    @Override
    public @NotNull Key<Key.ItemRarity> epic() {
        return this.epic;
    }

}
