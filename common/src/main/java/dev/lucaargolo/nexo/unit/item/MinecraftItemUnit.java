package dev.lucaargolo.nexo.unit.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftData;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public abstract class MinecraftItemUnit extends ItemUnit implements MinecraftUnit<ItemStack> {

    protected final @NotNull NexoMinecraft nexo;
    private final @NotNull ItemStack stack;

    public MinecraftItemUnit(@NotNull NexoMinecraft nexo, @NotNull ItemBase feature, @Nullable Role role, @NotNull ItemStack stack) {
        super(nexo, feature, role);
        this.nexo = nexo;
        this.stack = stack;
    }

    @Override
    public @NotNull ItemStack get() {
        return stack;
    }

    @Override
    public int maxAmount() {
        return this.stack.getMaxStackSize();
    }

    @Override
    public int amount() {
        return this.stack.getCount();
    }

    @Override
    public @NotNull ItemUnit increment(int amount, int divisor) {
        if (divisor != 1) {
            throw new IllegalArgumentException("This stackable does not support fractional amounts");
        }
        this.stack.grow(amount);
        return this;
    }

    @Override
    public @NotNull ItemUnit decrement(int amount, int divisor) {
        if (divisor != 1) {
            throw new IllegalArgumentException("This stackable does not support fractional amounts");
        }
        this.stack.shrink(amount);
        return this;
    }

    @Override
    public @NotNull ItemUnit copy() {
        return this.nexo.stackToUnit(stack.copy());
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        List<@NotNull DataBase<?>> list = new ArrayList<>();
        stack.getComponents().forEach(component -> {
            Object entry = stack.getComponentsPatch().get(component.type());
            if(entry != null) {
                DataBase<?> data = MinecraftFeature.DATA.convert(nexo, component.type());
                if (!MinecraftDataModifiers.isInternal(data)) {
                    list.add(data);
                }
            }
        });
        return list;
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull DataBase<D> data) {
        return stack.get(find(data));
    }

    @Override
    public <D> @Nullable D getData(@NotNull DataBase<D> data) {
        D base = this.getBaseData(data);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        return MinecraftDataModifiers.apply(this.stack, store, data, base);
    }

    @NotNull
    @Override
    public <D> ItemUnit setData(@NotNull DataBase<D> data, @Nullable D value) {
        DataComponentType<D> component = find(data);
        if (value == null) {
            stack.remove(component);
            return this;
        }
        stack.set(component, value);
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull DataBase<D> data) {
        return MinecraftDataModifiers.getModifiers(this.stack, this.getModifierStore(), data);
    }

    @Override
    public <D> @NotNull ItemUnit addModifier(@NotNull DataBase<D> data, @NotNull DataModifier<D> modifier) {
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (modifier.persistent()) {
            MinecraftDataModifiers.removeTransient(this.stack, data, modifier.id());
            MinecraftDataModifiers.Store next = (store != null ? store : MinecraftDataModifiers.Store.EMPTY).with(data.location(), modifier);
            this.setModifierStore(next);
        } else {
            if (store != null) {
                this.setModifierStore(store.without(data.location(), modifier.id()));
            }
            MinecraftDataModifiers.addTransient(this.stack, data, modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull ItemUnit removeModifier(@NotNull DataBase<D> data, @NotNull Location id) {
        MinecraftDataModifiers.removeTransient(this.stack, data, id);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (store != null) {
            this.setModifierStore(store.without(data.location(), id));
        }
        return this;
    }

    @Override
    public <D> @NotNull ItemUnit clearModifiers(@NotNull DataBase<D> data) {
        MinecraftDataModifiers.clearTransient(this.stack, data);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (store != null) {
            this.setModifierStore(store.withoutAll(data.location()));
        }
        return this;
    }

    private @Nullable MinecraftDataModifiers.Store getModifierStore() {
        return stack.get(find(MinecraftDataModifiers.DATA));
    }

    private void setModifierStore(@NotNull MinecraftDataModifiers.Store store) {
        DataComponentType<MinecraftDataModifiers.Store> component = find(MinecraftDataModifiers.DATA);
        if (store.isEmpty()) {
            stack.remove(component);
        } else {
            stack.set(component, store);
        }
    }

    @Override
    public boolean equals(Object object) {
        if(object instanceof MinecraftItemUnit unit) {
            return ItemStack.isSameItemSameComponents(this.stack, unit.stack);
        }else{
            return false;
        }
    }

    @Override
    public int hashCode() {
        return ItemStack.hashItemAndComponents(this.stack);
    }

    private static <D> @NotNull DataComponentType<D> find(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftData<D> minecraftData) {
            return minecraftData.component();
        }
        Class<DataComponentType<D>> clazz = Nexo.type(DataComponentType.class);
        return clazz.cast(MinecraftFeature.DATA.convert(data));
    }

}
