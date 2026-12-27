package dev.lucaargolo.nexo.unit.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.unit.FabricItemStorageVault;
import dev.lucaargolo.nexo.unit.FabricFluidStorageVault;
import net.fabricmc.fabric.api.transfer.v1.context.ContainerItemContext;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

public class FabricMinecraftItemUnit extends MinecraftItemUnit {

    public FabricMinecraftItemUnit(@NotNull NexoMinecraft nexo, @NotNull ItemBase feature, @Nullable Role role, @NotNull ItemStack stack) {
        super(nexo, feature, role, stack);
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        Set<String> base = super.vaults(type);
        if (!base.isEmpty()) {
            return base;
        }
        if (type == ItemUnit.class) {
            if (this.itemStorage() != null) {
                return Set.of("inventory");
            }
        }
        if (type == FluidUnit.class) {
            if (this.fluidStorage() != null) {
                return Set.of("fluid");
            }
        }
        return base;
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        Vault<U> base = super.vault(type, key);
        if (base != null) {
            return base;
        }
        if (type == ItemUnit.class) {
            if (key.equals("inventory")) {
                return FabricItemStorageVault.create(this.nexo, type, this.itemStorage());
            }
        }
        if (type == FluidUnit.class && key.equals("fluid")) {
            return FabricFluidStorageVault.create(this.nexo, type, this.fluidStorage(), this.get());
        }
        return null;
    }

    private @Nullable Storage<ItemVariant> itemStorage() {
        return ItemStorage.ITEM.find(this.get(), ContainerItemContext.withConstant(this.get()));
    }

    private @Nullable Storage<FluidVariant> fluidStorage() {
        return FluidStorage.ITEM.find(this.get(), ContainerItemContext.withConstant(this.get()));
    }
}