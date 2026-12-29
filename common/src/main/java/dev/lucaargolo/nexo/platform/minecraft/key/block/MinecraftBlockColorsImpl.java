package dev.lucaargolo.nexo.platform.minecraft.key.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockColors;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBlockColorsImpl implements MinecraftBlockColors {

    private final @NotNull Key<Key.BlockColor> map;

    public MinecraftBlockColorsImpl(@NotNull NexoMinecraft nexo) {
        this.map = nexo.createKey("minecraft", "map");
    }

    @Override
    public @NotNull Key<Key.BlockColor> map() {
        return this.map;
    }

}
