package dev.lucaargolo.nexo.role.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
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
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;

import java.util.List;

public class MinecraftInventoryRole {

    @SideExclusive(Side.CLIENT)
    public static @Nullable MinecraftRoleType.Info<Screen, MinecraftScreen.ScreenParameters<?>> craftScreen(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<?> base) {
        if (base.role() instanceof InventoryRole) {
            Utils.Extender<Screen> extender = Utils.extend(nexo, AbstractContainerScreen.class);
            extender.override("renderBg", void.class, GuiGraphics.class, float.class, int.class, int.class, (screen, superCall, graphics, partial, mouseX, mouseY) -> {
                AbstractContainerScreen<?> containerScreen = (AbstractContainerScreen<?>) screen;
                int leftPos = containerScreen.leftPos;
                int topPos = containerScreen.topPos;

                DynamicMinecraftGraphics2D g = new DynamicMinecraftGraphics2D(nexo, graphics.pose(), graphics.bufferSource(), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
                try {
                    for (Slot slot : containerScreen.getMenu().slots) {
                        if (slot instanceof MinecraftVaultSlot vaultSlot && vaultSlot.slotRenderer() != null) {
                            g.pushMatrix();
                            g.translate(leftPos + vaultSlot.renderX(), topPos + vaultSlot.renderY());
                            vaultSlot.slotRenderer().render(vaultSlot.vaultSlot(), g);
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
            extender.override("renderLabels", void.class, GuiGraphics.class, int.class, int.class, (screen, superCall, graphics, mouseX, mouseY) -> null);
            extender.override("renderSlot", void.class, GuiGraphics.class, Slot.class, (screen, superCall, graphics, slot) -> {
                if (slot instanceof MinecraftVaultFluidSlot) {
                    return null;
                }
                return superCall.apply(screen, graphics, slot);
            });
            extender.override("isHovering", boolean.class, Slot.class, double.class, double.class, (screen, superCall, slot, mouseX, mouseY) -> {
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

    public static @Nullable MinecraftRoleType.Info<MinecraftScreen.ExtendedMenu<?>, MinecraftScreen.MenuParameters<?>> craftMenu(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<?> base) {
        if (base.role() instanceof InventoryRole(@NotNull List<InventoryRole.Inventory> inventories)) {
            Utils.Extender<MinecraftScreen.ExtendedMenu<?>> extender = Utils.extend(nexo, Nexo.type(MinecraftScreen.ExtendedMenu.class));
            extender.initialize(menu -> {
                addSlots(nexo, menu, inventories);
                return null;
            });
            extender.override("clicked", void.class, int.class, int.class, ClickType.class, Player.class, (menu, superCall, slotId, button, clickType, player) -> {
                if (slotId >= 0 && slotId < menu.slots.size() && menu.getSlot(slotId) instanceof MinecraftVaultFluidSlot fluidSlot) {
                    if (fluidSlot.interact(player, menu)) {
                        menu.broadcastChanges();
                    }
                    return null;
                }
                return superCall.apply(menu, slotId, button, clickType, player);
            });
            return new MinecraftRoleType.Info<>(extender, extender::instantiate);
        }
        return null;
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
                        menu.addSlot(Utils.loadPlatformClass(nexo, MinecraftVaultFluidSlot.class, nexo, slotted, index, position.x(), position.y(), fluidInventory.slotWidth(), fluidInventory.slotHeight(), fluidInventory.slotRenderer()));
                    }
                }
            } else if (inventory instanceof InventoryRole.ItemInventory itemInventory) {
                Vault<ItemUnit> vault = target.vault(ItemUnit.class, itemInventory.key());
                if (vault instanceof Vault.Slotted<ItemUnit> slotted) {
                    MinecraftVaultContainer container = new MinecraftVaultContainer(nexo, slotted);
                    int slotCount = container.getContainerSize();
                    for (int index = 0; index < slotCount; index++) {
                        Vector2i position = itemInventory.position(index, slotCount);
                        menu.addSlot(new MinecraftVaultItemSlot(nexo, container, index, position.x(), position.y(), itemInventory.slotWidth(), itemInventory.slotHeight(), itemInventory.slotRenderer()));
                    }
                }
            }
        }
    }

}
