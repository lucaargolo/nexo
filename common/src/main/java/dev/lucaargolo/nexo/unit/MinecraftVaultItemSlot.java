package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftVaultItemSlot extends Slot implements MinecraftVaultSlot {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull MinecraftVaultContainer container;
    private final @NotNull InventoryRole.Target target;
    private final int vaultSlot;
    private final int width;
    private final int height;
    private final @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer;

    public MinecraftVaultItemSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftVaultContainer container,
            @NotNull InventoryRole.Target target,
            int slot,
            int x,
            int y,
            int width,
            int height,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) {
        super(container, slot, x, y);
        this.nexo = nexo;
        this.container = container;
        this.target = target;
        this.vaultSlot = slot;
        this.width = width;
        this.height = height;
        this.slotRenderer = slotRenderer;
    }

    public MinecraftVaultItemSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull MinecraftVaultContainer container,
            @NotNull InventoryRole.Target target,
            int slot,
            int x,
            int y
    ) {
        this(nexo, container, target, slot, x, y, 18, 18, null);
    }

    public @NotNull InventoryRole.Target target() {
        return this.target;
    }

    @Override
    public @NotNull Vault.Slot<ItemUnit> vaultSlot() {
        return this.container.vault().slot(this.vaultSlot);
    }

    @Override
    public int width() {
        return this.width;
    }

    @Override
    public int height() {
        return this.height;
    }

    @Override
    public @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer() {
        return this.slotRenderer;
    }

    @Override
    public int renderX() {
        return this.x - 1;
    }

    @Override
    public int renderY() {
        return this.y - 1;
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return !stack.isEmpty() && this.container.vault().canInsert(this.vaultSlot, this.nexo.stackToUnit(stack.copy()));
    }

    @Override
    public boolean mayPickup(@NotNull Player player) {
        return this.container.vault().canExtract(this.vaultSlot);
    }
}