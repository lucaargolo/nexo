package dev.lucaargolo.nexo.api.platform.minecraft.feature.world;

import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftWorlds {

    default @NotNull Feature.Identity<WorldBase> overworld() {
        return Feature.Identity.unbound(Feature.Type.WORLD, Location.of("minecraft", "overworld"));
    }

    default @NotNull Feature.Identity<WorldBase> theEnd() {
        return Feature.Identity.unbound(Feature.Type.WORLD, Location.of("minecraft", "the_end"));
    }

    default @NotNull Feature.Identity<WorldBase> theNether() {
        return Feature.Identity.unbound(Feature.Type.WORLD, Location.of("minecraft", "the_nether"));
    }

}
