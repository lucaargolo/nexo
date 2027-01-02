package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.builtin.network.UniverseSyncPayload;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.world.MinecraftWorld;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@SideExclusive(Side.CLIENT)
public final class ClientMinecraftUniverse implements Universe, DataModifierTargetMixed {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull ClientPacketListener connection;
    private final @NotNull Map<Location, Object> values = new ConcurrentHashMap<>();
    private final @NotNull Map<Location, WorldBase> clientWorlds = new LinkedHashMap<>();
    private @NotNull MinecraftDataModifiers.Store modifiers = MinecraftDataModifiers.Store.EMPTY;
    private @Nullable Map<Location, Map<Location, DataModifier<?>>> transientModifiers;

    public ClientMinecraftUniverse(@NotNull NexoMinecraft nexo, @NotNull ClientPacketListener connection) {
        this.nexo = nexo;
        this.connection = connection;
    }

    public @NotNull ClientPacketListener connection() {
        return this.connection;
    }

    @Override
    public @NotNull Nexo nexo() {
        return this.nexo;
    }

    @Override
    public @NotNull Side side() {
        return Side.CLIENT;
    }

    @Override
    public @NotNull WorldUnit primary() {
        return this.nexo.levelToUnit(Objects.requireNonNull(this.connection.getLevel(), "No active client world"));
    }

    @Override
    public @Nullable WorldUnit world(@NotNull Feature.Identity<? extends WorldBase> world) {
        WorldBase resolved = world.orElse(null);
        if (resolved == null) {
            return null;
        }
        ClientLevel level = this.connection.getLevel();
        WorldUnit active = this.nexo.levelToUnit(level);
        return active.feature().equals(resolved) ? active : null;
    }

    @Override
    public @NotNull Collection<@NotNull WorldUnit> worlds() {
        return List.of(this.nexo.levelToUnit(this.connection.getLevel()));
    }

    @Override
    public @NotNull Collection<@NotNull EntityUnit> players() {
        ClientLevel level = this.connection.getLevel();
        List<@NotNull EntityUnit> result = new ArrayList<>();
        for (AbstractClientPlayer player : level.players()) {
            result.add(this.nexo.entityToUnit(player));
        }
        return Collections.unmodifiableList(result);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        List<@NotNull DataBase<?>> list = new ArrayList<>();
        for (Location location : this.values.keySet()) {
            DataBase<?> data = this.nexo.features().get(Feature.Type.data(), location).orElse(null);
            if (data != null) {
                list.add(data);
            }
        }
        return list;
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        return Nexo.<D>type(Object.class).cast(this.values.get(resolved.location()));
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        return MinecraftDataModifiers.apply(this, this.modifiers, resolved, this.getBaseData(data));
    }

    @Override
    public <D> @NotNull Universe setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (value == null) {
            this.values.remove(resolved.location());
        } else {
            this.values.put(resolved.location(), value);
        }
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return List.of();
        }
        return MinecraftDataModifiers.getModifiers(this, this.modifiers, resolved);
    }

    @Override
    public <D> @NotNull Universe addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (modifier.persistent()) {
            MinecraftDataModifiers.removeTransient(this, resolved, modifier.id());
            this.modifiers = this.modifiers.with(resolved.location(), modifier);
        } else {
            this.modifiers = this.modifiers.without(resolved.location(), modifier.id());
            MinecraftDataModifiers.addTransient(this, resolved, modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull Universe removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        MinecraftDataModifiers.removeTransient(this, resolved, id);
        this.modifiers = this.modifiers.without(resolved.location(), id);
        return this;
    }

    @Override
    public <D> @NotNull Universe clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        MinecraftDataModifiers.clearTransient(this, resolved);
        this.modifiers = this.modifiers.withoutAll(resolved.location());
        return this;
    }

    @Override
    public @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create) {
        if (this.transientModifiers == null && create) {
            this.transientModifiers = new LinkedHashMap<>();
        }
        return this.transientModifiers;
    }

    public void syncWorlds(@NotNull Collection<ResourceKey<Level>> levels) {
        this.clearWorlds();
        for (ResourceKey<Level> key : levels) {
            Location location = NexoMinecraft.id(key.location());
            if (MinecraftFeature.WORLD.lookup(location) == null) {
                WorldBase registered = MinecraftFeature.WORLD.registered(location);
                if (registered != null) {
                    MinecraftFeature.WORLD.index(registered);
                } else {
                    WorldBase world = MinecraftWorld.client(this.nexo, location);
                    if (MinecraftFeature.WORLD.index(world) == world) {
                        this.clientWorlds.put(location, world);
                    }
                }
            }
        }
    }

    public void clearWorlds() {
        this.clientWorlds.forEach(MinecraftFeature.WORLD::unindex);
        this.clientWorlds.clear();
    }

    public void handleSync(@NotNull UniverseSyncPayload payload) {
        if (MinecraftDataModifiers.LOCATION.equals(payload.location())) {
            this.modifiers = payload.encoded() != null
                    ? MinecraftDataModifiers.readStore(ByteBuffer.wrap(payload.encoded()))
                    : MinecraftDataModifiers.Store.EMPTY;
            return;
        }
        DataBase<?> dataBase = this.nexo.features().get(Feature.Type.data(), payload.location()).orElse(null);
        Object decoded = dataBase != null && payload.encoded() != null ? dataBase.read(ByteBuffer.wrap(payload.encoded())) : null;
        if (decoded == null) {
            this.values.remove(payload.location());
        } else {
            this.values.put(payload.location(), decoded);
        }
    }

}
