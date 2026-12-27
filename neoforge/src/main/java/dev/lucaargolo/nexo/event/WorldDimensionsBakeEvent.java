package dev.lucaargolo.nexo.event;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.dimension.LevelStem;
import net.neoforged.bus.api.Event;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class WorldDimensionsBakeEvent extends Event {

    private final @NotNull Registry<@NotNull LevelStem> registry;
    private final @NotNull Map<@NotNull ResourceKey<LevelStem>, @NotNull LevelStem> dimensions;

    public WorldDimensionsBakeEvent(
            @NotNull Registry<@NotNull LevelStem> registry,
            @NotNull Map<@NotNull ResourceKey<LevelStem>, @NotNull LevelStem> dimensions
    ) {
        this.registry = registry;
        this.dimensions = dimensions;
    }

    public @NotNull Registry<@NotNull LevelStem> registry() {
        return registry;
    }

    public @NotNull Map<@NotNull ResourceKey<LevelStem>, @NotNull LevelStem> dimensions() {
        return dimensions;
    }
}
