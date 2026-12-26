package dev.lucaargolo.nexo.event;

import dev.lucaargolo.nexo.util.DynamicRegistryView;
import net.minecraft.core.RegistryAccess;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

public class DynamicRegistrySetupEvent extends Event {

    private final @NotNull DynamicRegistryView view;
    private final @NotNull RegistryAccess parent;

    public DynamicRegistrySetupEvent(@NotNull DynamicRegistryView view, @NotNull RegistryAccess parent) {
        this.view = view;
        this.parent = parent;
    }

    public @NotNull DynamicRegistryView view() {
        return view;
    }

    public @NotNull RegistryAccess parent() {
        return parent;
    }

}
