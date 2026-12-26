package dev.lucaargolo.nexo.event;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import org.jetbrains.annotations.NotNull;

public interface LootGeneratedCallback {

    Event<LootGeneratedCallback> EVENT = EventFactory.createArrayBacked(LootGeneratedCallback.class, callbacks -> (table, context, items) -> {
        for (LootGeneratedCallback callback : callbacks) {
            callback.onGenerated(table, context, items);
        }
    });

    void onGenerated(@NotNull LootTable table, @NotNull LootContext context, @NotNull ObjectArrayList<ItemStack> items);

}
