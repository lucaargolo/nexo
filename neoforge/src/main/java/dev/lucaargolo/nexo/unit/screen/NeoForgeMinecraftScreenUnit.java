package dev.lucaargolo.nexo.unit.screen;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NeoForgeMinecraftScreenUnit<D> extends MinecraftScreenUnit<D> {

    public NeoForgeMinecraftScreenUnit(@NotNull NexoMinecraft nexo, @NotNull ScreenBase<D> feature, @Nullable Role role) {
        super(nexo, feature, role);
    }

    public NeoForgeMinecraftScreenUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<D> feature,
            @Nullable Role role,
            @Nullable MinecraftScreen.ScreenCrafter<D> crafter
    ) {
        super(nexo, feature, role);
    }

    public NeoForgeMinecraftScreenUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull ScreenBase<D> feature,
            @Nullable Role role,
            @NotNull Object screen
    ) {
        super(nexo, feature, role);
    }

    @Override
    public boolean open(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner) {
        if (!MinecraftScreen.isDynamicScreen(feature)) {
            return super.open(entity, data, owner);
        }
        if (entity.side().isClient()) {
            return true;
        }
        if (!(entity instanceof MinecraftEntityUnit<?> minecraftEntity) || !(minecraftEntity.get() instanceof ServerPlayer player)) {
            throw new IllegalArgumentException("Minecraft dynamic screens can only be opened by minecraft server players");
        }
        if (!player.server.isSameThread()) {
            return player.server.submit(() -> this.open(entity, data, owner)).join();
        }
        this.setContext(data, owner);
        Class<MinecraftScreen.ExtendedMenuType<D>> type = Nexo.type(MinecraftScreen.ExtendedMenuType.class);
        MinecraftScreen.ExtendedMenuType<D> menuType = type.cast(MinecraftScreen.menuHolder(feature).value());
        return player.openMenu(new MenuProvider() {
            @Override
            public @NotNull AbstractContainerMenu createMenu(int id, @NotNull Inventory inventory, @NotNull Player player) {
                return menuType.craft(id, inventory, data, owner);
            }

            @Override
            public @NotNull Component getDisplayName() {
                return Component.translatable(feature.languageKey());
            }
        }, buf -> {
            NexoMinecraft.packetCodec(feature.data()).encode(buf, data);
            MinecraftScreenUnit.encodeOwner(buf, player, owner);
        }).isPresent();
    }

}
