package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.util.DynamicRegistryView;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

public class DynamicRegistrySetupEvent extends Event {

    private final @NotNull DynamicRegistryView view;

    public DynamicRegistrySetupEvent(@NotNull DynamicRegistryView view) {
        this.view = view;
    }

    public @NotNull DynamicRegistryView view() {
        return view;
    }

}
