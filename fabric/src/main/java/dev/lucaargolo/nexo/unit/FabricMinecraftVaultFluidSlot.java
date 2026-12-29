package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageUtil;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleSlotStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FabricMinecraftVaultFluidSlot extends MinecraftVaultFluidSlot {

    public FabricMinecraftVaultFluidSlot(
            @NotNull NexoMinecraft nexo,
            @NotNull Vault.Slotted<FluidUnit> vault,
            int slot,
            int x, int y, int width, int height,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) {
        super(nexo, vault, slot, x, y, width, height, slotRenderer);
    }

    public FabricMinecraftVaultFluidSlot(@NotNull NexoMinecraft nexo, @NotNull Vault.Slotted<FluidUnit> vault, int slot, int x, int y, int width, int height) {
        super(nexo, vault, slot, x, y, width, height);
    }

    @Override
    public boolean interact(@NotNull Player player, @NotNull AbstractContainerMenu menu) {
        ContainerItemContext context = ContainerItemContext.ofPlayerCursor(player, menu);
        Storage<FluidVariant> itemStorage = context.find(FluidStorage.ITEM);
        if (itemStorage == null) {
            return false;
        }
        FabricVaultFluidStorage vaultStorage = new FabricVaultFluidStorage(this.nexo(), this.vault());
        SingleSlotStorage<FluidVariant> tankSlot = vaultStorage.getSlot(this.vaultSlotIndex());
        Item item = menu.getCarried().getItem();

        try (Transaction tx = Transaction.openOuter()) {
            FluidVariant fillingVariant = tankSlot.getResource();
            FluidVariant emptyingVariant = StorageUtil.findStoredResource(itemStorage);
            long moved = StorageUtil.move(itemStorage, tankSlot, v -> true, Long.MAX_VALUE, tx);
            boolean emptying = true;
            if (moved == 0) {
                emptying = false;
                moved = StorageUtil.move(tankSlot, itemStorage, v -> true, Long.MAX_VALUE, tx);
            }
            if (moved > 0) {
                tx.commit();
                FluidVariant variant = emptying ? emptyingVariant : fillingVariant;
                SoundEvent sound = null;
                if (variant != null && !variant.isBlank()) {
                    sound = emptying ? FluidVariantAttributes.getEmptySound(variant) : FluidVariantAttributes.getFillSound(variant);
                    if (variant.isOf(Fluids.WATER)) {
                        if (emptying && item == Items.POTION) {
                            sound = SoundEvents.BOTTLE_EMPTY;
                        } else if (!emptying && item == Items.GLASS_BOTTLE) {
                            sound = SoundEvents.BOTTLE_FILL;
                        }
                    }
                }
                if (sound != null) {
                    LevelAccessor level = player.level();
                    level.playSound(null, BlockPos.containing(player.getX(), player.getY() + 0.5, player.getZ()), sound, SoundSource.BLOCKS, 1.0F, 1.0F);
                }
                return true;
            }
        }
        return false;
    }

}
