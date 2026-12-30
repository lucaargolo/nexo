package dev.lucaargolo.nexo.unit.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftData;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import dev.lucaargolo.nexo.unit.MinecraftUnit;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

public abstract class MinecraftItemUnit extends ItemUnit implements MinecraftUnit<ItemStack> {

    private static final @NotNull String MODIFIERS_KEY = MinecraftDataModifiers.LOCATION.toString();

    protected final @NotNull NexoMinecraft nexo;

    private final @NotNull ItemStack stack;

    public MinecraftItemUnit(@NotNull NexoMinecraft nexo, @NotNull ItemBase feature, @Nullable Role role, @NotNull ItemStack stack) {
        super(nexo.minecraft(), feature, role);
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
            if (entry != null) {
                if (component.type() == DataComponents.CUSTOM_DATA) {
                    CustomData custom = stack.get(DataComponents.CUSTOM_DATA);
                    if (custom != null) {
                        CompoundTag tag = custom.copyTag();
                        tag.remove(MODIFIERS_KEY);
                        if (tag.isEmpty()) {
                            return;
                        }
                    }
                }
                DataBase<?> data = MinecraftFeature.DATA.convert(nexo, component.type());
                list.add(data);
            }
        });
        return list;
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? stack.get(find(resolved)) : null;
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        D base = this.getBaseData(data);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        return MinecraftDataModifiers.apply(this.stack, store, resolved, base);
    }

    @Override
    public <D> @NotNull ItemUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        DataComponentType<D> component = find(resolved);
        if (value == null) {
            stack.remove(component);
            return this;
        }
        stack.set(component, value);
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? MinecraftDataModifiers.getModifiers(this.stack, this.getModifierStore(), resolved) : List.of();
    }

    @Override
    public <D> @NotNull ItemUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (modifier.persistent()) {
            MinecraftDataModifiers.removeTransient(this.stack, resolved, modifier.id());
            MinecraftDataModifiers.Store next = (store != null ? store : MinecraftDataModifiers.Store.EMPTY).with(resolved.location(), modifier);
            this.setModifierStore(next);
        } else {
            if (store != null) {
                this.setModifierStore(store.without(resolved.location(), modifier.id()));
            }
            MinecraftDataModifiers.addTransient(this.stack, resolved, modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull ItemUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        MinecraftDataModifiers.removeTransient(this.stack, resolved, id);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (store != null) {
            this.setModifierStore(store.without(resolved.location(), id));
        }
        return this;
    }

    @Override
    public <D> @NotNull ItemUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        MinecraftDataModifiers.clearTransient(this.stack, resolved);
        MinecraftDataModifiers.Store store = this.getModifierStore();
        if (store != null) {
            this.setModifierStore(store.withoutAll(resolved.location()));
        }
        return this;
    }

    @Override
    public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
        return this.feature.vaults(type).keySet();
    }

    @Override
    public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
        Function<ItemUnit, ? extends Vault.Slotted<U>> factory = this.feature.vaults(type).get(key);
        if (factory != null) {
            return factory.apply(this);
        }
        return null;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof MinecraftItemUnit unit) {
            return ItemStack.isSameItemSameComponents(this.stack, unit.stack);
        } else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return ItemStack.hashItemAndComponents(this.stack);
    }

    private @Nullable MinecraftDataModifiers.Store getModifierStore() {
        CustomData custom = stack.get(DataComponents.CUSTOM_DATA);
        if (custom == null) {
            return null;
        }
        CompoundTag tag = custom.copyTag();
        Tag stored = tag.get(MODIFIERS_KEY);
        return stored != null ? MinecraftDataModifiers.fromTag(stored) : null;
    }

    private void setModifierStore(@NotNull MinecraftDataModifiers.Store store) {
        if (store.isEmpty()) {
            CustomData custom = stack.get(DataComponents.CUSTOM_DATA);
            if (custom != null) {
                CompoundTag tag = custom.copyTag();
                tag.remove(MODIFIERS_KEY);
                if (tag.isEmpty()) {
                    stack.remove(DataComponents.CUSTOM_DATA);
                } else {
                    stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
                }
            }
        } else {
            CustomData custom = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY);
            CompoundTag tag = custom.copyTag();
            tag.put(MODIFIERS_KEY, MinecraftDataModifiers.toTag(store));
            stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
        }
    }

    private static <D> @NotNull DataComponentType<D> find(@NotNull DataBase<D> data) {
        if (data instanceof MinecraftData<D> minecraftData) {
            return minecraftData.component();
        }
        Class<DataComponentType<D>> clazz = Nexo.type(DataComponentType.class);
        return clazz.cast(MinecraftFeature.DATA.convert(data));
    }

}
