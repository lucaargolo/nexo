package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.wrapper.PlayerMainInvWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class NeoForgeMinecraftVaultFluidSlot extends MinecraftVaultFluidSlot {

    public NeoForgeMinecraftVaultFluidSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull Vault.Slotted<FluidUnit> vault,
            int slot,
            int x,
            int y,
            int width,
            int height,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) {
        super(nexo, vault, slot, x, y, width, height, slotRenderer);
    }

    public NeoForgeMinecraftVaultFluidSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull Vault.Slotted<FluidUnit> vault,
            int slot,
            int x,
            int y,
            int width,
            int height
    ) {
        super(nexo, vault, slot, x, y, width, height);
    }

    @Override
    public boolean interact(@NotNull Player player, @NotNull AbstractContainerMenu menu) {
        ItemStack carried = menu.getCarried();
        if (carried.isEmpty()) {
            return false;
        }
        IItemHandler playerInventory = player.getCapability(Capabilities.ItemHandler.ENTITY);
        if (playerInventory == null) {
            playerInventory = new PlayerMainInvWrapper(player.getInventory());
        }
        IFluidHandler handler = new NeoForgeVaultFluidHandler(this.nexo(), List.of(this.vaultSlot()));
        FluidActionResult result = FluidUtil.tryEmptyContainerAndStow(carried, handler, playerInventory, Integer.MAX_VALUE, player, true);
        if (!result.isSuccess()) {
            result = FluidUtil.tryFillContainerAndStow(carried, handler, playerInventory, Integer.MAX_VALUE, player, true);
        }
        if (result.isSuccess()) {
            menu.setCarried(result.getResult());
            return true;
        }
        return false;
    }

}
