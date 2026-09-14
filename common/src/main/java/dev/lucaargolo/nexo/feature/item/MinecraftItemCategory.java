package dev.lucaargolo.nexo.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.MinecraftRegistryHandler;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;

import dev.lucaargolo.nexo.role.MinecraftRoleType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import org.jetbrains.annotations.NotNull;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MinecraftItemCategory extends ItemCategoryBase {

    private MinecraftItemCategory(@NotNull NexoMinecraft nexo, @NotNull Holder<CreativeModeTab> holder) {
        super(MinecraftRoleType.uncraft(nexo, Type.ITEM_CATEGORY, holder));
        this.identify(nexo, new Identity(nexo.getRegistryHandler(), holder));
    }

    @Override
    public @NotNull List<@NotNull Tag> tags() {
        return identity(this).holder().tags().map(key -> new Tag(NexoMinecraft.id(key.location()))).toList();
    }

    public static ItemCategoryBase register(NexoMinecraft nexo, ItemCategoryBase category) {
        ResourceLocation id = NexoMinecraft.rl(category.location());
        Holder<CreativeModeTab> holder = nexo.getRegistryHandler().registerBuiltinFeature(BuiltInRegistries.CREATIVE_MODE_TAB, id, MinecraftFeature.ITEM_CATEGORY.craft(nexo, category));
        identity(category).bind(holder);
        return category;
    }

    public static ItemCategoryBase index(NexoMinecraft nexo, Holder<CreativeModeTab> holder) {
        return new MinecraftItemCategory(nexo, holder);
    }

    public static CreativeModeTab craft(NexoMinecraft nexo, ItemCategoryBase category) {
        return nexo.getRegistryHandler().craftCreativeTab(category);
    }

    public static void add(@NotNull ItemCategoryBase category, @NotNull ItemBase item) {
        identity(category).items.add(item);
    }

    public static @NotNull Iterable<@NotNull ItemBase> items(@NotNull ItemCategoryBase category) {
        return identity(category).items;
    }

    private static @NotNull Identity identity(@NotNull ItemCategoryBase category) {
        if (!(category.identity() instanceof Identity identity)) {
            throw new IllegalStateException("Item category " + category.location() + " does not have a Minecraft item-category identity");
        }
        return identity;
    }

    public static final class Identity extends MinecraftFeature.Identity<CreativeModeTab> {

        private final @NotNull List<@NotNull ItemBase> items = new CopyOnWriteArrayList<>();

        public Identity(@NotNull MinecraftRegistryHandler authority, @NotNull Location location) {
            super(authority, location);
        }

        private Identity(@NotNull MinecraftRegistryHandler authority, @NotNull Holder<CreativeModeTab> holder) {
            super(authority, holder);
        }

    }

}
