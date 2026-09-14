package dev.lucaargolo.nexo.feature.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.TextData;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.input.GlfwKeyConversions;
import dev.lucaargolo.nexo.render.DynamicMinecraftGraphics2D;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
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

    private final @NotNull Screen screen;

    private MinecraftScreen(@NotNull NexoMinecraft nexo, @NotNull Screen screen) {
        super(MinecraftRoleType.uncraft(nexo, Type.SCREEN, screen), TextData.TEXT);
        this.identify(nexo, new Identity(nexo.getRegistryHandler(), location(nexo, screen)));
        this.screen = screen;
    }

    public @NotNull Screen screen() {
        return this.screen;
    }

    @Override
    public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
        // Vanilla screen wrappers delegate rendering to Minecraft and own no Nexo materials.
        return Map.of();
    }

    public static <D> @NotNull ScreenBase<D> register(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> screen) {
        ScreenCrafter<?> screenCrafter = MinecraftFeature.SCREEN.craft(nexo, screen).get();
        Identity identity = identity(screen);
        identity.bindCrafter(screenCrafter);
        if (MinecraftScreen.isDynamicScreen(screen)) {
            Class<ScreenCrafter<D>> screenCrafterType = Nexo.type(ScreenCrafter.class);
            Class<MenuCrafter<D>> menuCrafterType = Nexo.type(MenuCrafter.class);
            MenuCrafter<?> menuCrafter = MinecraftFeature.SCREEN.craft(nexo, MenuCrafter.class, screen).get();
            MenuType<?> menuType = nexo.getRegistryHandler().craftMenuType(screen, menuCrafterType.cast(menuCrafter), screenCrafterType.cast(screenCrafter)).type();
            Holder<MenuType<?>> menuHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.MENU, NexoMinecraft.rl(screen.location()), () -> menuType);
            identity.bindMenu(menuHolder);
        }
        return screen;
    }

    public static @NotNull <M extends ExtendedMenu<?>> MinecraftScreen.MenuCrafter<?> craftMenu(@NotNull NexoMinecraft nexo, @NotNull Utils.Extender<M> extender, @Nullable Function<MenuParameters<?>, M> factory, @NotNull ScreenBase<?> feature) {
        // Supply defaults only for abstract menus; concrete roles retain their transfer and validity rules.
        if (extender.isAbstract("quickMoveStack", ItemStack.class, Player.class, int.class)) {
            extender.override("quickMoveStack", ItemStack.class, Player.class, int.class, (menu, superCall, player, slot) -> ItemStack.EMPTY);
        }
        if (extender.isAbstract("stillValid", boolean.class, Player.class)) {
            extender.override("stillValid", boolean.class, Player.class, (menu, superCall, player) -> true);
        }
        Function<MenuParameters<?>, M> menuFactory = factory != null ? factory : extender::instantiate;
        return menuCrafter(menuFactory);
    }

    private static <M extends ExtendedMenu<?>> MinecraftScreen.MenuCrafter<?> menuCrafter(@NotNull Function<MenuParameters<?>, M> menuFactory) {
        return parameters -> Nexo.<ExtendedMenu<Object>>type(ExtendedMenu.class).cast(menuFactory.apply(parameters));
    }

    public static @NotNull <M extends Screen> MinecraftScreen.ScreenCrafter<?> craftScreen(@NotNull NexoMinecraft nexo, @NotNull Utils.Extender<M> extender, @Nullable Function<ScreenParameters<?>, M> factory, @NotNull ScreenBase<?> feature) {
        extender.override("init", void.class, (screen, superCall) -> {
            superCall.apply(screen);
            nexo.screenToUnit(screen, feature).build();
            return null;
        });
        extender.override("render", void.class, GuiGraphics.class, int.class, int.class, float.class, (screen, superCall, graphics, mouseX, mouseY, partialTick) -> {
            superCall.apply(screen, graphics, mouseX, mouseY, partialTick);
            DynamicMinecraftGraphics2D g = new DynamicMinecraftGraphics2D(nexo, graphics.pose(), graphics.bufferSource(), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);
            try {
                nexo.screenToUnit(screen, feature).mouse().set(mouseX, mouseY);
                nexo.screenToUnit(screen, feature).render(g);
            } catch (Throwable t) {
                NexoMinecraft.LOGGER.error("Failed to render Nexo screen {}", feature.location(), t);
                throw t;
            } finally {
                g.finish();
            }
            return null;
        });
        extender.override("keyPressed", boolean.class, int.class, int.class, int.class, (screen, superCall, keyCode, scanCode, modifiers) -> {
            boolean handled = superCall.apply(screen, keyCode, scanCode, modifiers);
            return nexo.screenToUnit(screen, feature).inputPressed(Input.keyboard(GlfwKeyConversions.key(keyCode))) || handled;
        });
        extender.override("keyReleased", boolean.class, int.class, int.class, int.class, (screen, superCall, keyCode, scanCode, modifiers) -> {
            boolean handled = superCall.apply(screen, keyCode, scanCode, modifiers);
            return nexo.screenToUnit(screen, feature).inputReleased(Input.keyboard(GlfwKeyConversions.key(keyCode))) || handled;
        });
        extender.override("mouseClicked", boolean.class, double.class, double.class, int.class, (screen, superCall, mouseX, mouseY, button) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button);
            return nexo.screenToUnit(screen, feature).inputPressed(Input.mouse(GlfwKeyConversions.mouse(button))) || handled;
        });
        extender.override("mouseReleased", boolean.class, double.class, double.class, int.class, (screen, superCall, mouseX, mouseY, button) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button);
            return nexo.screenToUnit(screen, feature).inputReleased(Input.mouse(GlfwKeyConversions.mouse(button))) || handled;
        });
        extender.override("mouseDragged", boolean.class, double.class, double.class, int.class, double.class, double.class, (screen, superCall, mouseX, mouseY, button, dragX, dragY) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, button, dragX, dragY);
            return nexo.screenToUnit(screen, feature).handleMouseDragged(mouseX, mouseY, dragX, dragY) || handled;
        });
        extender.override("mouseScrolled", boolean.class, double.class, double.class, double.class, double.class, (screen, superCall, mouseX, mouseY, horizontalAmount, verticalAmount) -> {
            boolean handled = superCall.apply(screen, mouseX, mouseY, horizontalAmount, verticalAmount);
            return nexo.screenToUnit(screen, feature).inputMove(Input.Axis.SCROLL, verticalAmount.floatValue()) || handled;
        });
        extender.override("mouseMoved", void.class, double.class, double.class, (screen, superCall, mouseX, mouseY) -> {
            superCall.apply(screen, mouseX, mouseY);
            nexo.screenToUnit(screen, feature).handleMouseMoved(mouseX, mouseY);
            return null;
        });
        Function<ScreenParameters<?>, M> screenFactory = factory != null ? factory : parameters -> extender.instantiate(parameters.title);
        return screenFactory::apply;
    }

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

    public static boolean isDynamicScreen(@NotNull ScreenBase<?> base) {
        return base.role() != null;
    }

    public static @NotNull ScreenCrafter<?> crafter(@NotNull ScreenBase<?> screen) {
        return identity(screen).crafter();
    }

    public static @NotNull Holder<MenuType<?>> menuHolder(@NotNull ScreenBase<?> screen) {
        return identity(screen).menuHolder();
    }

    private static @NotNull Identity identity(@NotNull ScreenBase<?> screen) {
        if (!(screen.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Screen " + screen.location() + " does not have a Minecraft screen identity");
        }
        return identity;
    }

    public static final class Identity extends MinecraftFeature.Identity<ScreenCrafter<?>> {

        private @Nullable ScreenCrafter<?> crafter;
        private @Nullable Holder<MenuType<?>> menuHolder;

        public Identity(@NotNull MinecraftRegistryHandler authority, @NotNull Location location) {
            super(authority, location);
        }

        private void bindCrafter(@NotNull ScreenCrafter<?> crafter) {
            this.crafter = crafter;
        }

        private @NotNull ScreenCrafter<?> crafter() {
            if (this.crafter == null) {
                throw new IllegalStateException("Screen " + location() + " has no Minecraft screen crafter");
            }
            return this.crafter;
        }

        private void bindMenu(@NotNull Holder<MenuType<?>> menuHolder) {
            this.menuHolder = menuHolder;
        }

        private @NotNull Holder<MenuType<?>> menuHolder() {
            if (this.menuHolder == null) {
                throw new IllegalStateException("Screen " + location() + " has no Minecraft menu holder");
            }
            return this.menuHolder;
        }

    }

    public record ScreenParameters<D>(@Nullable AbstractContainerMenu menu, @Nullable Inventory inventory, @NotNull Component title, @NotNull D data) {

    }

    public interface ScreenCrafter<D> {
        @NotNull Screen craft(ScreenParameters<D> parameters);
    }

    public record MenuParameters<D>(@NotNull MenuType<?> type, int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner) {

    }

    public interface MenuCrafter<D> {

        @NotNull ExtendedMenu<D> craft(MenuParameters<D> parameters);

    }

    public interface ExtendedMenuType<D> {

        @NotNull MenuType<?> type();

        @NotNull ExtendedMenu<D> craftMenu(int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner);

        @NotNull AbstractContainerScreen<ExtendedMenu<D>> craftScreen(@NotNull ExtendedMenu<D> menu, @NotNull Inventory inventory, @NotNull Component title);

    }

    public static abstract class ExtendedMenu<D> extends AbstractContainerMenu {

        @NotNull private final Inventory inventory;
        @NotNull private final D data;
        @Nullable private final Unit<?> owner;

        protected ExtendedMenu(@NotNull MenuType<?> type, int id, @NotNull Inventory inventory, @NotNull D data, @Nullable Unit<?> owner) {
            super(type, id);
            this.inventory = inventory;
            this.owner = owner;
            this.data = data;
        }

        protected ExtendedMenu(@NotNull MenuParameters<D> parameters) {
            this(parameters.type, parameters.id, parameters.inventory, parameters.data, parameters.owner);
        }

        public Inventory inventory() {
            return inventory;
        }

        public Unit<?> owner() {
            return owner;
        }

        public D data() {
            return data;
        }
        
    }

}
