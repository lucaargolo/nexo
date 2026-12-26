package dev.lucaargolo.nexo.event;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

public class LootGeneratedEvent extends Event {

    private final @NotNull LootTable table;
    private final @NotNull LootContext context;
    private final @NotNull ObjectArrayList<ItemStack> items;

    public LootGeneratedEvent(@NotNull LootTable table, @NotNull LootContext context, @NotNull ObjectArrayList<ItemStack> items) {
        this.table = table;
        this.context = context;
        this.items = items;
    }

    public @NotNull LootTable table() {
        return this.table;
    }

    public @NotNull LootContext context() {
        return this.context;
    }

    public @NotNull ObjectArrayList<ItemStack> items() {
        return this.items;
    }

}
