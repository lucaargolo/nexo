package dev.lucaargolo.nexo.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.StaticRenderer;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;

import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.feature.data.MinecraftData;
import dev.lucaargolo.nexo.role.MinecraftRoleType;
import dev.lucaargolo.nexo.util.Utils;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class MinecraftItem extends ItemBase {

    private final @NotNull NexoMinecraft nexo;

    private boolean computedCategory;
    private @Nullable ItemCategoryBase category;

    private final @NotNull List<@NotNull DataBase<?>> initialData;

    private MinecraftItem(@NotNull NexoMinecraft nexo, @NotNull Holder<Item> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.ITEM, holder));
        this.identify(nexo, new MinecraftFeature.Identity<>(nexo.getRegistryHandler(), holder));
        this.nexo = nexo;
        Item item = holder.value();
        List<@NotNull DataBase<?>> initialData = new ArrayList<>();
        for (TypedDataComponent<?> component : item.components()) {
            DataBase<?> data = componentData(component);
            if (data != null) {
                initialData.add(data);
            }
        }
        this.initialData = List.copyOf(initialData);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return this.initialData;
    }

    @Override
    public @Nullable ItemCategoryBase category() {
        if (!this.computedCategory) {
            this.computedCategory = true;
            Item item = identity(this).value();
            for (CreativeModeTab tab : BuiltInRegistries.CREATIVE_MODE_TAB) {
                for (ItemStack stack : tab.getDisplayItems()) {
                    if (stack.getItem() == item) {
                        this.category = MinecraftFeature.ITEM_CATEGORY.convert(this.nexo, tab);
                        return this.category;
                    }
                }
            }
        }
        return this.category;
    }

    private <D> @Nullable DataBase<?> componentData(@NotNull TypedDataComponent<D> component) {
        ResourceLocation id = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(component.type());
        if (id == null) {
            return null;
        }
        Holder<DataComponentType<?>> holder = BuiltInRegistries.DATA_COMPONENT_TYPE.getHolderOrThrow(ResourceKey.create(Registries.DATA_COMPONENT_TYPE, id));
        return new MinecraftData.Initial<>(this.nexo, holder, component.value());
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
    }

    @Override
    public @Nullable StaticRenderer<Graphics3D, ItemUnit> renderer() {
        // Minecraft-backed features are created from vanilla holders and carry no user-supplied renderer.
        return null;
    }

    public static ItemBase register(NexoMinecraft nexo, ItemBase item) {
        ResourceLocation id = NexoMinecraft.rl(item.location());
        if (item.category() != null) {
            MinecraftItemCategory.add(item.category(), item);
        }
        Holder<Item> itemHolder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.ITEM, id, MinecraftFeature.ITEM.craft(nexo, item));
        identity(item).bind(itemHolder);
        nexo.getRegistryHandler().registerVaults(MinecraftFeature.ITEM, item, itemHolder::value);
        return item;
    }

    public static ItemBase index(NexoMinecraft nexo, Holder<Item> holder) {
        return new MinecraftItem(nexo, holder);
    }

    public static <M extends Item> Item craft(NexoMinecraft nexo, @NotNull Utils.Extender<M> extender, @Nullable Function<Item.Properties, M> factory, ItemBase item) {
        extender.override("inventoryTick", void.class, ItemStack.class, Level.class, Entity.class, int.class, boolean.class, (feature, superCall, stack, level, entity, slotId, selected) -> {
            superCall.apply(feature, stack, level, entity, slotId, selected);
            Ticker<ItemUnit> ticker = item.ticker();
            if (ticker != null) {
                ticker.tick(nexo.stackToUnit(stack));
            }
            return null;
        });

        Item.Properties properties = new Item.Properties();
        for (DataBase<?> data : item.initialData()) {
            properties = setInitialComponent(properties, data);
        }
        if (factory != null) {
            return factory.apply(properties);
        }
        return extender.instantiate(properties);
    }

    private static @NotNull <D> Item.Properties setInitialComponent(Item.Properties properties, DataBase<D> data) {
        if (data instanceof MinecraftData<?>) {
            return properties;
        }
        Class<DataComponentType<D>> type = Nexo.type(DataComponentType.class);
        return properties.component(type.cast(MinecraftFeature.DATA.convert(data)), data.initial());
    }

    private static @NotNull MinecraftFeature.Identity<Item> identity(@NotNull ItemBase item) {
        if (!(item.identity() instanceof MinecraftFeature.Identity<?> identity)) {
            throw new IllegalStateException("Item " + item.location() + " does not have a Minecraft item identity");
        }
        Class<MinecraftFeature.Identity<Item>> identityType = Nexo.type(MinecraftFeature.Identity.class);
        return identityType.cast(identity);
    }

}
