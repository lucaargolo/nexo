package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class MinecraftVaultFluidSlot extends Slot implements MinecraftVaultSlot {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull Vault.Slotted<FluidUnit> vault;
    private final int vaultSlot;
    private final int width;
    private final int height;
    private final @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer;

    public MinecraftVaultFluidSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull Vault.Slotted<FluidUnit> vault,
            int slot,
            int x,
            int y,
            int width,
            int height,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) {
        super(new SimpleContainer(1), 0, x, y);
        this.nexo = nexo;
        this.vault = vault;
        this.vaultSlot = slot;
        this.width = width;
        this.height = height;
        this.slotRenderer = slotRenderer;
    }

    public MinecraftVaultFluidSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull Vault.Slotted<FluidUnit> vault,
            int slot,
            int x,
            int y,
            int width,
            int height
    ) {
        this(nexo, vault, slot, x, y, width, height, null);
    }

    public @NotNull NexoMinecraft nexo() {
        return this.nexo;
    }

    public @NotNull Vault.Slotted<FluidUnit> vault() {
        return this.vault;
    }

    @Override
    public @NotNull Vault.Slot<FluidUnit> vaultSlot() {
        return this.vault.slot(this.vaultSlot);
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
        return this.x;
    }

    @Override
    public int renderY() {
        return this.y;
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return false;
    }

    @Override
    public boolean mayPickup(@NotNull Player player) {
        return false;
    }

    @Override
    public @NotNull ItemStack getItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean hasItem() {
        return false;
    }

    @Override
    public void set(@NotNull ItemStack stack) {
    }

    @Override
    public void setByPlayer(@NotNull ItemStack newStack) {
    }

    @Override
    public void setByPlayer(@NotNull ItemStack newStack, @NotNull ItemStack oldStack) {
    }

    @Override
    public void setChanged() {
    }

    @Override
    public @NotNull ItemStack remove(int amount) {
        return ItemStack.EMPTY;
    }

    @Override
    public int getMaxStackSize() {
        return 0;
    }

    @Override
    public int getMaxStackSize(@NotNull ItemStack stack) {
        return 0;
    }

    @Override
    public boolean allowModification(@NotNull Player player) {
        return false;
    }

    @Override
    public boolean isHighlightable() {
        return false;
    }

    public int vaultSlotIndex() {
        return this.vaultSlot;
    }

    public abstract boolean interact(@NotNull Player player, @NotNull AbstractContainerMenu menu);

}
