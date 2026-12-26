package dev.lucaargolo.nexo.event;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.core.RegistryAccess;
import org.jetbrains.annotations.NotNull;

public interface DynamicRegistryLayerCallback {

    Event<DynamicRegistryLayerCallback> EVENT = EventFactory.createArrayBacked(DynamicRegistryLayerCallback.class, callbacks -> (layer, parent) -> {
        for (DynamicRegistryLayerCallback callback : callbacks) {
            callback.onLoad(layer, parent);
        }
    });

    void onLoad(@NotNull RegistryAccess layer, @NotNull RegistryAccess parent);

}
