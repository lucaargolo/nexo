package dev.lucaargolo.nexo.api;

import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.role.entity.PlayerRole;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.UUID;

@ApiStatus.NonExtendable
public interface Universe extends SideProvider, DataProvider<Universe>, PacketReceiver {

    @NotNull Nexo nexo();

    @NotNull WorldUnit primary();

    @Nullable WorldUnit world(@NotNull WorldBase world);

    default @Nullable WorldUnit world(@NotNull Location location) {
        WorldBase world = this.nexo().getFeature(Feature.Type.WORLD, Objects.requireNonNull(location, "location"));
        return world != null ? this.world(world) : null;
    }

    @NotNull Collection<@NotNull WorldUnit> worlds();

    @NotNull Collection<@NotNull EntityUnit> players();

    default @Nullable EntityUnit player(@NotNull UUID uuid) {
        Objects.requireNonNull(uuid, "uuid");
        for (EntityUnit player : this.players()) {
            if (player.role() instanceof PlayerRole role && role.uuid().equals(uuid)) {
                return player;
            }
        }
        return null;
    }

}
