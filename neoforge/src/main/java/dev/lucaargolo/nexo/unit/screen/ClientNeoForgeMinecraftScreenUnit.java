package dev.lucaargolo.nexo.unit.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.mixed.UnitCacheMixed;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SideExclusive(Side.CLIENT)
public final class ClientNeoForgeMinecraftScreenUnit<D> extends NeoForgeMinecraftScreenUnit<D> {

    private final @Nullable MinecraftScreen.ScreenCrafter<D> crafter;
    private @Nullable Screen screen;

    public ClientNeoForgeMinecraftScreenUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<D> feature,
            @Nullable Role role,
            @Nullable MinecraftScreen.ScreenCrafter<D> crafter
    ) {
        super(nexo, feature, role, crafter);
        this.crafter = crafter;
        this.screen = null;
    }

    public ClientNeoForgeMinecraftScreenUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<D> feature,
            @Nullable Role role,
            @NotNull Screen screen
    ) {
        super(nexo, feature, role, screen);
        this.crafter = null;
        this.screen = screen;
        if (screen instanceof AbstractContainerScreen<?> container && container.getMenu() instanceof MinecraftScreen.ExtendedMenu<?> menu) {
            Class<MinecraftScreen.ExtendedMenu<D>> menuType = Nexo.type(MinecraftScreen.ExtendedMenu.class);
            MinecraftScreen.ExtendedMenu<D> typedMenu = menuType.cast(menu);
            this.setContext(typedMenu.data(), typedMenu.owner());
        }
    }

    @Override
    public @Nullable MinecraftScreen.ScreenCrafter<D> get() {
        return crafter;
    }

    @Override
    public int width() {
        return this.screen == null ? 0 : this.screen.width;
    }

    @Override
    public int height() {
        return this.screen == null ? 0 : this.screen.height;
    }

    @Override
    public boolean open(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner) {
        if (entity.side().isServer()) {
            return super.open(entity, data, owner);
        }
        if (MinecraftScreen.isDynamicScreen(feature)) {
            return true;
        }
        this.setContext(data, owner);
        if (this.screen == null) {
            if (this.crafter == null) {
                throw new IllegalStateException("Screen and ScreenCrafter are both null");
            }
            this.screen = this.crafter.craft(new MinecraftScreen.ScreenParameters<>(null, null, Component.translatable(feature.languageKey()), data, owner));
            ((UnitCacheMixed) this.screen).nexo$setUnit(this);
        }
        feature.onOpen(entity, data, owner);
        Minecraft.getInstance().setScreen(this.screen);
        return true;
    }

}
