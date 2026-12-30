package dev.lucaargolo.nexo.feature.screen;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.input.GlfwKeyConversions;
import dev.lucaargolo.nexo.mixin.render.AbstractContainerScreenAccessor;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.unit.item.MinecraftItemUnit;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;

public final class MinecraftScreen extends ScreenBase<Text> {

    @SideExclusive(Side.CLIENT)
    private final @NotNull Screen screen;

    @SideExclusive(Side.CLIENT)
    public MinecraftScreen(@NotNull NexoMinecraft nexo, @NotNull Screen screen) {
        super(MinecraftFeature.SCREEN.createIdentity(nexo, location(nexo, screen), true), MinecraftRoleType.uncraft(nexo, Type.SCREEN, screen), TextData.get(nexo));
        this.screen = screen;
    }

    @SideExclusive(Side.CLIENT)
    public @NotNull Screen screen() {
        return this.screen;
    }

    @Override
    public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
        // Vanilla screen wrappers delegate rendering to Minecraft and own no Nexo materials.
        return Map.of();
    }

    public static <D> @NotNull ScreenBase<D> register(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> screen) {
        if (nexo.getSide().isClient()) {
            identity(screen).bindCrafter(MinecraftFeature.SCREEN.craft(nexo, screen).get());
        }
        if (MinecraftScreen.isDynamicScreen(screen)) {
            Class<MenuCrafter<D>> menuCrafterType = Nexo.type(MenuCrafter.class);
            MenuCrafter<?> menuCrafter = MinecraftFeature.SCREEN.craft(nexo, MenuCrafter.class, screen).get();
            MenuType<?> menuType = nexo.getRegistryHandler().craftMenuType(screen, menuCrafterType.cast(menuCrafter)).type();
            Holder<MenuType<?>> menuHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.MENU, NexoMinecraft.rl(screen.location()), () -> menuType);
            identity(screen).bindMenu(menuHolder);
        }
        return screen;
    }

    public static @NotNull <M extends ExtendedMenu<?>> MinecraftScreen.MenuCrafter<?> craftMenu(
            @NotNull NexoMinecraft nexo,
            @NotNull Utils.Extender<M> extender,
            @Nullable Function<MenuParameters<?>, M> factory,
            @NotNull ScreenBase<?> feature
    ) {
        // Supply defaults only for abstract menus; concrete roles retain their transfer and validity rules.
        if (extender.isAbstract("quickMoveStack", ItemStack.class, Player.class, int.class)) {
            extender.override("quickMoveStack", ItemStack.class, Player.class, int.class, (menu, superCall, player, slot) -> ItemStack.EMPTY);
        }
        if (extender.isAbstract("stillValid", boolean.class, Player.class)) {
            extender.override("stillValid", boolean.class, Player.class, (menu, superCall, player) -> true);
        }
        Class<ScreenBase<Object>> screenType = Nexo.type(ScreenBase.class);
        ScreenBase<Object> typedFeature = screenType.cast(feature);
        extender.override("removed", void.class, Player.class, (@NotNull var menu, @NotNull var superCall, @NotNull var player) -> {
            superCall.apply(menu, player);
            typedFeature.onClose(nexo.entityToUnit(player), menu.data(), menu.owner());
            return null;
        });
        Function<MenuParameters<?>, M> baseFactory = factory != null ? factory : extender::instantiate;
        Function<MenuParameters<?>, M> menuFactory = parameters -> {
            M menu = baseFactory.apply(parameters);
            typedFeature.onOpen(nexo.entityToUnit(parameters.inventory().player), parameters.data(), parameters.owner());
            return menu;
        };
        return menuCrafter(menuFactory);
    }

    @SideExclusive(Side.CLIENT)
    public static @NotNull <M extends Screen> MinecraftScreen.ScreenCrafter<?> craftScreen(
            @NotNull NexoMinecraft nexo,
            @NotNull Utils.Extender<M> extender,
            @Nullable Function<ScreenParameters<?>, M> factory,
            @NotNull ScreenBase<?> feature
    ) {
        extender.override("init", void.class, (screen, superCall) -> {
            superCall.apply(screen);
            nexo.screenToUnit(screen, feature).build();
            return null;
        });
        extender.override("render", void.class, GuiGraphics.class, int.class, int.class, float.class, (@NotNull var screen, @NotNull var superCall, @NotNull var graphics, @NotNull var mouseX, @NotNull var mouseY, @NotNull var partialTick) -> {
            superCall.apply(screen, graphics, mouseX, mouseY, partialTick);
            if (screen instanceof AbstractContainerScreen<?> containerScreen) {
                ((AbstractContainerScreenAccessor) containerScreen).nexo$renderTooltip(graphics, mouseX, mouseY);
            } else if (nexo.getRenderingHandler() != null) {
                nexo.getRenderingHandler().renderScreen(screen, feature, graphics, mouseX, mouseY);
            }
            return null;
        });
        extender.override("keyPressed", boolean.class, int.class, int.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var keyCode, @NotNull var scanCode, @NotNull var modifiers) -> {
            boolean handled = superCall.apply(screen, keyCode, scanCode, modifiers);
            return nexo.screenToUnit(screen, feature).inputPressed(Input.keyboard(GlfwKeyConversions.key(keyCode))) || handled;
        });
        extender.override("keyReleased", boolean.class, int.class, int.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var keyCode, @NotNull var scanCode, @NotNull var modifiers) -> {
            boolean handled = superCall.apply(screen, keyCode, scanCode, modifiers);
            return nexo.screenToUnit(screen, feature).inputReleased(Input.keyboard(GlfwKeyConversions.key(keyCode))) || handled;
        });
        extender.override("mouseClicked", boolean.class, double.class, double.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var mouseX, @NotNull var mouseY, @NotNull var button) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button);
            return nexo.screenToUnit(screen, feature).inputPressed(Input.mouse(GlfwKeyConversions.mouse(button))) || handled;
        });
        extender.override("mouseReleased", boolean.class, double.class, double.class, int.class, (@NotNull var screen, @NotNull var superCall, @NotNull var mouseX, @NotNull var mouseY, @NotNull var button) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button);
            return nexo.screenToUnit(screen, feature).inputReleased(Input.mouse(GlfwKeyConversions.mouse(button))) || handled;
        });
        extender.override("mouseDragged", boolean.class, double.class, double.class, int.class, double.class, double.class, (@NotNull var screen, @NotNull var superCall, @NotNull var mouseX, @NotNull var mouseY, @NotNull var button, @NotNull var dragX, @NotNull var dragY) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button, dragX, dragY);
            return nexo.screenToUnit(screen, feature).handleMouseDragged(mouseX, mouseY, dragX, dragY) || handled;
        });
        extender.override("mouseScrolled", boolean.class, double.class, double.class, double.class, double.class, (@NotNull var screen, @NotNull var superCall, @NotNull var mouseX, @NotNull var mouseY, @NotNull var horizontalAmount, @NotNull var verticalAmount) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, horizontalAmount, verticalAmount);
            return nexo.screenToUnit(screen, feature).inputMove(Input.Axis.SCROLL, verticalAmount.floatValue()) || handled;
        });
        extender.override("mouseMoved", void.class, double.class, double.class, (@NotNull var screen, @NotNull var superCall, @NotNull var mouseX, @NotNull var mouseY) -> {
            superCall.apply(screen, mouseX, mouseY);
            nexo.screenToUnit(screen, feature).handleMouseMoved(mouseX, mouseY);
            return null;
        });
        if (!MinecraftScreen.isDynamicScreen(feature)) {
            Class<ScreenBase<Object>> screenType = Nexo.type(ScreenBase.class);
            ScreenBase<Object> typedFeature = screenType.cast(feature);
            extender.override("removed", void.class, (screen, superCall) -> {
                superCall.apply(screen);
                LocalPlayer player = Minecraft.getInstance().player;
                if (player != null) {
                    MinecraftScreenUnit<?> unit = nexo.screenToUnit(screen, feature);
                    typedFeature.onClose(nexo.entityToUnit(player), unit.data(), unit.owner());
                }
                return null;
            });
        }
        Function<ScreenParameters<?>, M> screenFactory = factory != null ? factory : parameters -> extender.instantiate(parameters.title());
        return screenFactory::apply;
    }

    public static boolean isDynamicScreen(@NotNull ScreenBase<?> base) {
        return base.role() != null;
    }

    public static <D> @NotNull ScreenCrafter<D> crafter(@NotNull ScreenBase<D> screen) {
        Class<ScreenCrafter<D>> type = Nexo.type(ScreenCrafter.class);
        return type.cast(identity(screen).crafter());
    }

    public static @NotNull Holder<MenuType<?>> menuHolder(@NotNull ScreenBase<?> screen) {
        return identity(screen).menuHolder();
    }

    private static <M extends ExtendedMenu<?>> MinecraftScreen.MenuCrafter<?> menuCrafter(@NotNull Function<MenuParameters<?>, M> menuFactory) {
        return parameters -> Nexo.<ExtendedMenu<Object>>type(ExtendedMenu.class).cast(menuFactory.apply(parameters));
    }

    @SideExclusive(Side.CLIENT)
    private static @NotNull Location location(@NotNull NexoMinecraft nexo, @NotNull Screen screen) {
        if (screen instanceof AbstractContainerScreen<?> container) {
            return NexoMinecraft.id(BuiltInRegistries.MENU.getKey(container.getMenu().getType()));
        }
        Class<?> screenType = screen.getClass();
        String name = screenType.getSimpleName()
                .replaceAll("([a-z])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        if (screenType.getName().startsWith("net.minecraft.")) {
            return Location.of("minecraft", name);
        }
        String className = screenType.getName()
                .replace('$', '/')
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        return Location.of(namespace(nexo, screenType), "screens/" + className);
    }

    private static @NotNull String namespace(@NotNull NexoMinecraft nexo, @NotNull Class<?> screenType) {
        try {
            var protectionDomain = screenType.getProtectionDomain();
            var codeSource = protectionDomain == null ? null : protectionDomain.getCodeSource();
            if (codeSource != null) {
                Path source = Path.of(codeSource.getLocation().toURI()).toAbsolutePath().normalize();
                for (Nexo.Mod mod : nexo.getDiscoveryHandler().getMods()) {
                    Path modPath = mod.path().toAbsolutePath().normalize();
                    if (source.equals(modPath)) {
                        return mod.value();
                    }
                }
            }
        } catch (URISyntaxException | IllegalArgumentException | SecurityException ignored) {
            // Fall back to the class package when discovery metadata is unavailable.
        }
        String packageName = screenType.getPackageName();
        if (!packageName.isEmpty()) {
            return packageName.toLowerCase(Locale.ROOT);
        }
        return screenType.getName()
                .replaceAll("[^a-zA-Z0-9_.-]", "_")
                .toLowerCase(Locale.ROOT);
    }

    private static @NotNull Identity identity(@NotNull ScreenBase<?> screen) {
        if (!(screen.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Screen " + screen.location() + " does not have a valid screen identity");
        }
        return identity;
    }

    public interface ScreenCrafter<D> {
        @NotNull Screen craft(ScreenParameters<D> parameters);
    }

    public interface MenuCrafter<D> {

        @NotNull ExtendedMenu<D> craft(MenuParameters<D> parameters);

    }

    public interface ExtendedMenuType<D> {

        @NotNull MenuType<?> type();

        @NotNull ExtendedMenu<D> craft(int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner);

    }

    public record ScreenParameters<D>(
            @Nullable AbstractContainerMenu menu,
            @Nullable Inventory inventory,
            @NotNull Component title,
            @NotNull D data,
            @Nullable Unit<?> owner
    ) {}

    public record MenuParameters<D>(@NotNull MenuType<?> type, int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner) {}

    public static final class Identity extends MinecraftFeature.Identity<ScreenBase<?>, ScreenCrafter<?>> {

        private @Nullable ScreenCrafter<?> crafter;
        private @Nullable Holder<MenuType<?>> menuHolder;

        public Identity(@NotNull NexoMinecraft nexo, @NotNull Feature.Type<ScreenBase<?>, ?> type, @NotNull Location location) {
            super(nexo, type, location);
        }

        private @NotNull ScreenCrafter<?> crafter() {
            if (this.crafter == null) {
                throw new IllegalStateException("Screen " + location() + " has no Minecraft screen crafter");
            }
            return this.crafter;
        }

        private @NotNull Holder<MenuType<?>> menuHolder() {
            if (this.menuHolder == null) {
                throw new IllegalStateException("Screen " + location() + " has no Minecraft menu holder");
            }
            return this.menuHolder;
        }

        private void bindCrafter(@NotNull ScreenCrafter<?> crafter) {
            this.crafter = crafter;
        }

        private void bindMenu(@NotNull Holder<MenuType<?>> menuHolder) {
            this.menuHolder = menuHolder;
        }

    }

    public abstract static class ExtendedMenu<D> extends AbstractContainerMenu {

        private final @NotNull Inventory inventory;
        private final @NotNull D data;
        private final @Nullable Unit<?> owner;
        private final boolean ownerInInventory;

        protected ExtendedMenu(@NotNull MenuType<?> type, int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner) {
            super(type, id);
            this.inventory = inventory;
            this.owner = owner;
            this.data = data;
            this.ownerInInventory = owner instanceof MinecraftItemUnit item && containsStack(inventory, item.get());
        }

        protected ExtendedMenu(@NotNull MenuParameters<D> parameters) {
            this(parameters.type, parameters.id, parameters.inventory, parameters.data, parameters.owner);
        }

        public @NotNull Inventory inventory() {
            return inventory;
        }

        public @NotNull D data() {
            return data;
        }

        public @Nullable Unit<?> owner() {
            return owner;
        }

        public boolean ownerInInventory() {
            return ownerInInventory;
        }

        public static boolean containsStack(@NotNull Inventory inventory, @NotNull ItemStack stack) {
            for (int i = 0; i < inventory.getContainerSize(); i++) {
                if (inventory.getItem(i) == stack) {
                    return true;
                }
            }
            return false;
        }

    }

}
