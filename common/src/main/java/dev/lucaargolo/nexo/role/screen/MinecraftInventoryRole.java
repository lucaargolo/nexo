package dev.lucaargolo.nexo.role.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.render.DynamicMinecraftGraphics2D;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.MinecraftVaultContainer;
import dev.lucaargolo.nexo.unit.MinecraftVaultFluidSlot;
import dev.lucaargolo.nexo.unit.MinecraftVaultItemSlot;
import dev.lucaargolo.nexo.unit.MinecraftVaultSlot;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;

import java.util.List;

public class MinecraftInventoryRole {

    public static @Nullable MinecraftRoleType.Info<Screen, MinecraftScreen.ScreenParameters<?>> craftScreen(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<?> base) {
        if (base.role() instanceof InventoryRole(@NotNull List<InventoryRole.Inventory> inventories)) {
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
                return null;
            });
            extender.override("renderSlot", void.class, GuiGraphics.class, Slot.class, (screen, superCall, graphics, slot) -> {
                if (slot instanceof MinecraftVaultFluidSlot) {
                    return null;
                }
                return superCall.apply(screen, graphics, slot);
            });
            extender.override("isHovering", boolean.class, int.class, int.class, int.class, int.class, double.class, double.class, (screen, superCall, x, y, width, height, mouseX, mouseY) -> {
                AbstractContainerScreen<?> containerScreen = (AbstractContainerScreen<?>) screen;
                for (Slot slot : containerScreen.getMenu().slots) {
                    if (slot instanceof MinecraftVaultFluidSlot fluidSlot && fluidSlot.x == x && fluidSlot.y == y) {
                        int leftPos = containerScreen.leftPos;
                        int topPos = containerScreen.topPos;
                        double relX = mouseX - leftPos;
                        double relY = mouseY - topPos;
                        return relX >= fluidSlot.x && relX < fluidSlot.x + fluidSlot.width()
                                && relY >= fluidSlot.y && relY < fluidSlot.y + fluidSlot.height();
                    }
                }
                return superCall.apply(screen, x, y, width, height, mouseX, mouseY);
            });
            extender.override("renderTooltip", void.class, GuiGraphics.class, int.class, int.class, (screen, superCall, graphics, mouseX, mouseY) -> {
                superCall.apply(screen, graphics, mouseX, mouseY);
                AbstractContainerScreen<?> containerScreen = (AbstractContainerScreen<?>) screen;
                int leftPos = containerScreen.leftPos;
                int topPos = containerScreen.topPos;
                for (Slot slot : containerScreen.getMenu().slots) {
                    if (slot instanceof MinecraftVaultFluidSlot fluidSlot) {
                        double relX = mouseX - leftPos;
                        double relY = mouseY - topPos;
                        if (relX >= fluidSlot.x && relX < fluidSlot.x + fluidSlot.width()
                                && relY >= fluidSlot.y && relY < fluidSlot.y + fluidSlot.height()) {
                            AbstractContainerMenu menu = containerScreen.getMenu();
                            if (menu.getCarried().isEmpty()) {
                                FluidUnit unit = fluidSlot.vaultSlot().get();
                                int capacity = fluidSlot.vaultSlot().maxStackAmount(unit);
                                if (capacity <= 0) {
                                    capacity = unit.divisor();
                                }
                                if (unit.amount() > 0 && capacity > 0) {
                                    Fluid fluid = MinecraftFeature.FLUID.convert(unit.feature());
                                    Component name = fluid.defaultFluidState().createLegacyBlock().getBlock().getName();
                                    Component amount = Component.literal(unit.amount() + " / " + capacity + " mB").withStyle(ChatFormatting.GRAY);
                                    graphics.renderComponentTooltip(Minecraft.getInstance().font, List.of(name, amount), mouseX, mouseY);
                                } else {
                                    Component empty = Component.literal("Empty").withStyle(ChatFormatting.GRAY);
                                    graphics.renderTooltip(Minecraft.getInstance().font, empty, mouseX, mouseY);
                                }
                            }
                            break;
                        }
                    }
                }
                return null;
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

