package dev.lucaargolo.nexo.role.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.render.DynamicMinecraftGraphics2D;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.MinecraftVaultContainer;
import dev.lucaargolo.nexo.unit.MinecraftVaultFluidSlot;
import dev.lucaargolo.nexo.unit.MinecraftVaultItemSlot;
import dev.lucaargolo.nexo.unit.MinecraftVaultSlot;
import dev.lucaargolo.nexo.unit.block.MinecraftBlockUnit;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;
import org.joml.Vector3i;

import java.util.List;

public class MinecraftInventoryRole {

    @SideExclusive(Side.CLIENT)
    public static @Nullable MinecraftRoleType.Info<Screen, MinecraftScreen.ScreenParameters<?>> craftScreen(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<?> base
    ) {
        if (base.role() instanceof InventoryRole) {
            Utils.Extender<Screen> extender = Utils.extend(nexo, AbstractContainerScreen.class);
            extender.override("renderBg", void.class, GuiGraphics.class, float.class, int.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var graphics, @NotNull var partial, @NotNull var mouseX, @NotNull var mouseY) -> {
                AbstractContainerScreen<?> containerScreen = (AbstractContainerScreen<?>) screen;
                int leftPos = containerScreen.leftPos;
                int topPos = containerScreen.topPos;

                if (nexo.getRenderingHandler() != null) {
                    nexo.getRenderingHandler().renderScreen(screen, base, graphics, mouseX, mouseY);
                }

                DynamicMinecraftGraphics2D g = new DynamicMinecraftGraphics2D(nexo, graphics.pose(), graphics.bufferSource(), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                try {
                    for (Slot slot : containerScreen.getMenu().slots) {
                        if (slot instanceof MinecraftVaultSlot vaultSlot) {
                            Renderer<Graphics2D, Vault.Slot<?>> slotRenderer = vaultSlot.slotRenderer();
                            if (slotRenderer == null) {
                                continue;
                            }
                            g.pushMatrix();
                            g.translate(leftPos + vaultSlot.renderX(), topPos + vaultSlot.renderY());
                            slotRenderer.render(vaultSlot.vaultSlot(), g);
                            g.popMatrix();
                        }
                    }
                } finally {
                    g.finish();
                }
                for (Slot slot : containerScreen.getMenu().slots) {
                    if (slot instanceof MinecraftVaultFluidSlot fluidSlot && fluidSlot.isActive()) {
                        int x = leftPos + fluidSlot.renderX() + 1;
                        int y = topPos + fluidSlot.renderY() + 1;
                        int w = fluidSlot.width() - 2;
                        int h = fluidSlot.height() - 2;
                        if (mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h) {
                            graphics.fill(x, y, x + w, y + h, 0x80FFFFFF);
                        }
                    }
                }
                return null;
            });
            extender.override("renderLabels", void.class, GuiGraphics.class, int.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var graphics, @NotNull var mouseX, @NotNull var mouseY) -> null);
            extender.override("renderSlot", void.class, GuiGraphics.class, Slot.class, (@NotNull var screen, @NotNull var superCall, @NotNull var graphics, @NotNull var slot) -> {
                if (slot instanceof MinecraftVaultFluidSlot) {
                    return null;
                }
                return superCall.apply(screen, graphics, slot);
            });
            extender.override("isHovering", boolean.class, Slot.class, double.class, double.class, (@NotNull var screen, @NotNull var superCall, @NotNull var slot, @NotNull var mouseX, @NotNull var mouseY) -> {
                AbstractContainerScreen<?> containerScreen = (AbstractContainerScreen<?>) screen;
                if (slot instanceof MinecraftVaultFluidSlot fluidSlot) {
                    int leftPos = containerScreen.leftPos;
                    int topPos = containerScreen.topPos;
                    double relX = mouseX - leftPos;
                    double relY = mouseY - topPos;
                    return relX >= fluidSlot.x && relX < fluidSlot.x + fluidSlot.width() && relY >= fluidSlot.y && relY < fluidSlot.y + fluidSlot.height();
                }
                return superCall.apply(screen, slot, mouseX, mouseY);
            });
            return new MinecraftRoleType.Info<>(extender, parameters -> extender.instantiate(parameters.menu(), parameters.inventory(), parameters.title()));
        }
        return null;
    }

    public static @Nullable MinecraftRoleType.Info<MinecraftScreen.ExtendedMenu<?>, MinecraftScreen.MenuParameters<?>> craftMenu(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<?> base
    ) {
        if (base.role() instanceof InventoryRole(List<InventoryRole.Inventory> inventories)) {
            Utils.Extender<MinecraftScreen.ExtendedMenu<?>> extender = Utils.extend(nexo, Nexo.type(MinecraftScreen.ExtendedMenu.class));
            extender.initialize(menu -> {
                addSlots(nexo, menu, inventories);
                return null;
            });
            extender.override("clicked", void.class, int.class, int.class, ClickType.class, Player.class, (@NotNull var menu, @NotNull var superCall, @NotNull var slotId, @NotNull var button, @NotNull var clickType, @NotNull var player) -> {
                if (slotId >= 0 && slotId < menu.slots.size() && menu.getSlot(slotId) instanceof MinecraftVaultFluidSlot fluidSlot) {
                    if (fluidSlot.interact(player, menu)) {
                        menu.broadcastChanges();
                    }
                    return null;
                }
                return superCall.apply(menu, slotId, button, clickType, player);
            });
            extender.override("quickMoveStack", ItemStack.class, Player.class, int.class, (@NotNull var menu, @NotNull var superCall, @NotNull var player, @NotNull var slotIndex) -> quickMoveStack(menu, player, slotIndex));
            extender.override("stillValid", boolean.class, Player.class, (@NotNull var menu, @NotNull var superCall, @NotNull var player) -> stillValid(menu, player));
            return new MinecraftRoleType.Info<>(extender, extender::instantiate);
        }
        return null;
    }

    private static @NotNull ItemStack quickMoveStack(@NotNull MinecraftScreen.ExtendedMenu<?> menu, @NotNull Player player, int slotIndex) {
        if (slotIndex < 0 || slotIndex >= menu.slots.size()) {
            return ItemStack.EMPTY;
        }
        Slot slot = menu.slots.get(slotIndex);
        if (!(slot instanceof MinecraftVaultItemSlot sourceSlot) || !sourceSlot.hasItem() || !sourceSlot.mayPickup(player)) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = sourceSlot.getItem();
        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack original = stack.copy();
        InventoryRole.Target destination = sourceSlot.target() == InventoryRole.Target.OWNER
                ? InventoryRole.Target.ENTITY
                : InventoryRole.Target.OWNER;
        if (!moveToTarget(menu, stack, destination)) {
            return ItemStack.EMPTY;
        }
        int moved = original.getCount() - stack.getCount();
        if (moved <= 0) {
            return ItemStack.EMPTY;
        }
        sourceSlot.remove(moved);
        sourceSlot.setChanged();
        sourceSlot.onTake(player, original);
        return original;
    }

    private static boolean moveToTarget(@NotNull MinecraftScreen.ExtendedMenu<?> menu, @NotNull ItemStack stack, @NotNull InventoryRole.Target destination) {
        boolean moved = false;
        if (stack.isStackable()) {
            for (Slot candidate : menu.slots) {
                if (stack.isEmpty()) {
                    break;
                }
                if (candidate instanceof MinecraftVaultItemSlot dest && dest.target() == destination) {
                    ItemStack existing = dest.getItem();
                    if (!existing.isEmpty() && ItemStack.isSameItemSameComponents(stack, existing) && dest.mayPlace(stack)) {
                        int max = Math.min(dest.getMaxStackSize(stack), stack.getMaxStackSize());
                        int transferable = Math.min(stack.getCount(), max - existing.getCount());
                        if (transferable > 0) {
                            dest.set(existing.copyWithCount(existing.getCount() + transferable));
                            dest.setChanged();
                            stack.shrink(transferable);
                            moved = true;
                        }
                    }
                }
            }
        }
        if (!stack.isEmpty()) {
            for (Slot candidate : menu.slots) {
                if (stack.isEmpty()) {
                    break;
                }
                if (candidate instanceof MinecraftVaultItemSlot dest && dest.target() == destination && !dest.hasItem() && dest.mayPlace(stack)) {
                    int max = Math.min(dest.getMaxStackSize(stack), stack.getMaxStackSize());
                    int transferable = Math.min(stack.getCount(), max);
                    if (transferable > 0) {
                        dest.set(stack.split(transferable));
                        dest.setChanged();
                        moved = true;
                    }
                }
            }
        }
        return moved;
    }

    private static boolean stillValid(@NotNull MinecraftScreen.ExtendedMenu<?> menu, @NotNull Player player) {
        Unit<?> owner = menu.owner();
        if (owner == null) {
            return true;
        }
        if (owner instanceof MinecraftBlockUnit block) {
            MinecraftWorldUnit world = block.world();
            Vector3i pos = block.position();
            if (world != null && pos != null) {
                Level level = world.liveLevel();
                if (level == null || player.level() != level) {
                    return false;
                }
                BlockPos blockPos = new BlockPos(pos.x, pos.y, pos.z);
                if (!level.getBlockState(blockPos).is(block.get().getBlock())) {
                    return false;
                }
                return player.distanceToSqr(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5) <= 64.0;
            }
            return true;
        }
        if (owner instanceof MinecraftEntityUnit<?> entityUnit) {
            Entity entity = entityUnit.get();
            return entity.isAlive() && entity.level() == player.level() && player.distanceToSqr(entity) <= 64.0;
        }
        if (owner instanceof MinecraftItemUnit itemUnit) {
            ItemStack stack = itemUnit.get();
            if (stack.isEmpty()) {
                return false;
            }
            return !menu.ownerInInventory() || MinecraftScreen.ExtendedMenu.containsStack(player.getInventory(), stack);
        }
        return true;
    }

    private static void addSlots(@NotNull NexoMinecraft nexo, @NotNull MinecraftScreen.ExtendedMenu<?> menu, @NotNull List<InventoryRole.Inventory> inventories) {
        for (InventoryRole.Inventory inventory : inventories) {
            VaultProvider target = switch (inventory.target()) {
                case ENTITY -> nexo.entityToUnit(menu.inventory().player);
                case OWNER -> menu.owner() instanceof VaultProvider provider ? provider : null;
            };
            if (target == null) {
                continue;
            }
            if (inventory instanceof InventoryRole.FluidInventory fluidInventory) {
                Vault<FluidUnit> vault = target.vault(FluidUnit.class, fluidInventory.key());
                if (vault instanceof Vault.Slotted<FluidUnit> slotted) {
                    int slotCount = slotted.slots();
                    for (int index = 0; index < slotCount; index++) {
                        Vector2i position = fluidInventory.position(index, slotCount);
                        if (position != null) {
                            menu.addSlot(Utils.loadPlatformClass(nexo, MinecraftVaultFluidSlot.class, nexo, slotted, index, position.x(), position.y(), fluidInventory.slotWidth(), fluidInventory.slotHeight(), fluidInventory.slotRenderer()));
                        }
                    }
                }
            } else if (inventory instanceof InventoryRole.ItemInventory itemInventory) {
                Vault<ItemUnit> vault = target.vault(ItemUnit.class, itemInventory.key());
                if (vault instanceof Vault.Slotted<ItemUnit> slotted) {
                    MinecraftVaultContainer container = new MinecraftVaultContainer(nexo, slotted);
                    int slotCount = container.getContainerSize();
                    for (int index = 0; index < slotCount; index++) {
                        Vector2i position = itemInventory.position(index, slotCount);
                        if (position != null) {
                            menu.addSlot(new MinecraftVaultItemSlot(nexo, container, inventory.target(), index, position.x(), position.y(), itemInventory.slotWidth(), itemInventory.slotHeight(), itemInventory.slotRenderer()));
                        }
                    }
                }
            }
        }
    }

}
