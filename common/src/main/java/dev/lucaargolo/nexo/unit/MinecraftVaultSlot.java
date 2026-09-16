package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface MinecraftVaultSlot {

    @NotNull Vault.Slot<?> vaultSlot();

    @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer();

    int renderX();

    int renderY();

    int width();

    int height();

}
