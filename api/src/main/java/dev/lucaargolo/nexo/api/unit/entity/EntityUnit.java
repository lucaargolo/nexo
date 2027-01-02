package dev.lucaargolo.nexo.api.unit.entity;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Raycast;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

@ApiStatus.NonExtendable
public abstract class EntityUnit extends Unit<EntityBase> implements SideProvider, DataProvider<EntityUnit>, VaultProvider, PacketReceiver {

    @ApiStatus.Internal
    protected EntityUnit(@NotNull Nexo.Platform platform, @NotNull EntityBase feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public @Nullable Universe universe() {
        WorldUnit world = this.world();
        return world != null ? world.universe() : null;
    }

    public abstract @NotNull Vector3d position();

    public abstract @NotNull Vector3d eye();

    public abstract @NotNull Vector3d look();

    public abstract double range(@NotNull Feature.Type<?, ?> type);

    public @Nullable Raycast.Hit raycast(double distance, @NotNull Predicate<@NotNull Unit<?>> filter, @NotNull Feature.Type<?, ?> @NotNull ... types) {
        WorldUnit world = this.world();
        if (world == null || distance <= 0.0) {
            return null;
        }
        Vector3d start = new Vector3d(this.position()).add(this.eye());
        Vector3d end = new Vector3d(start).add(new Vector3d(this.look()).mul(distance));
        Predicate<Unit<?>> effectiveFilter = unit -> !this.equals(unit) && filter.test(unit);
        return world.raycast(start, end, effectiveFilter, types);
    }

    public @Nullable Raycast.Hit raycast(double distance, @NotNull Feature.Type<?, ?> @NotNull ... types) {
        return raycast(distance, unit -> true, types);
    }

    public @Nullable Raycast.Hit raycast(@NotNull Predicate<@NotNull Unit<?>> filter, @NotNull Feature.Type<?, ?> @NotNull ... types) {
        WorldUnit world = this.world();
        if (world == null) {
            return null;
        }
        Feature.Type<?, ?>[] effectiveTypes = types.length == 0 ? new Feature.Type<?, ?>[]{Feature.Type.BLOCK} : types;
        Map<Double, List<Feature.Type<?, ?>>> grouped = new LinkedHashMap<>();
        for (Feature.Type<?, ?> type : effectiveTypes) {
            double r = this.range(type);
            if (r > 0.0) {
                grouped.computeIfAbsent(r, ignored -> new ArrayList<>()).add(type);
            }
        }
        Vector3d start = new Vector3d(this.position()).add(this.eye());
        Raycast.Hit closest = null;
        double closestDistSq = Double.POSITIVE_INFINITY;
        for (Map.Entry<Double, List<Feature.Type<?, ?>>> entry : grouped.entrySet()) {
            Feature.Type<?, ?>[] groupTypes = entry.getValue().toArray(new Feature.Type<?, ?>[0]);
            Raycast.Hit hit = raycast(entry.getKey(), filter, groupTypes);
            if (hit != null) {
                double distSq = start.distanceSquared(hit.location());
                if (distSq < closestDistSq) {
                    closest = hit;
                    closestDistSq = distSq;
                }
            }
        }
        return closest;
    }

    public @Nullable Raycast.Hit raycast(@NotNull Feature.Type<?, ?> @NotNull ... types) {
        return raycast(unit -> true, types);
    }

    public abstract <U extends Unit<?>> boolean interact(@NotNull Vault<U> vault, @NotNull Vault<U> other);

    public abstract boolean crouching();

    public abstract boolean infiniteResources();

    public abstract void sendMessage(@NotNull Text message, boolean overlay);

    public void sendMessage(@NotNull Text message) {
        this.sendMessage(message, false);
    }

    public abstract boolean teleport(@NotNull WorldUnit world, @NotNull Vector3d position);

    public abstract @Nullable SoundUnit playSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    );

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, @Nullable Key<Key.SoundChannel> channel, float volume, float pitch) {
        return playSound(sound, channel, volume, pitch, false);
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, resolved.channel(), volume, pitch, false) : null;
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? playSound(sound, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    public @Nullable SoundUnit sendSound(
            @NotNull Feature.Identity<? extends SoundBase> sound,
            @Nullable Key<Key.SoundChannel> channel,
            float volume,
            float pitch,
            boolean looping
    ) {
        return nexo.sounds().to(this).play(sound, channel, volume, pitch, looping);
    }

    public @Nullable SoundUnit sendSound(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? sendSound(sound, resolved.channel(), volume, pitch, false) : null;
    }

    public @Nullable SoundUnit sendSound(@NotNull Feature.Identity<? extends SoundBase> sound) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? sendSound(sound, resolved.channel(), 1.0F, 1.0F, false) : null;
    }

    public abstract @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, boolean force);

    public @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter) {
        return spawnEmitter(emitter, false);
    }

}
