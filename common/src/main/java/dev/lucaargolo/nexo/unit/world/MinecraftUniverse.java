package dev.lucaargolo.nexo.unit.world;

import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.builtin.network.UniverseSyncPayload;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import dev.lucaargolo.nexo.unit.MinecraftDataModifiers;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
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
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class MinecraftUniverse implements Universe {

    private static final String STORAGE_NAME = "nexo_universe";

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull MinecraftServer server;

    public MinecraftUniverse(@NotNull NexoMinecraft nexo, @NotNull MinecraftServer server) {
        this.nexo = nexo;
        this.server = server;
    }

    public @NotNull MinecraftServer server() {
        return this.server;
    }

    @Override
    public @NotNull Nexo nexo() {
        return this.nexo;
    }

    @Override
    public @NotNull Side side() {
        return Side.SERVER;
    }

    @Override
    public @NotNull WorldUnit primary() {
        return this.nexo.levelToUnit(this.server.overworld());
    }

    @Override
    public @Nullable WorldUnit world(@NotNull Feature.Identity<? extends WorldBase> world) {
        WorldBase resolved = world.orElse(null);
        if (resolved == null) {
            return null;
        }
        ResourceKey<Level> key = ResourceKey.create(Registries.DIMENSION, NexoMinecraft.rl(resolved.location()));
        ServerLevel level = this.server.getLevel(key);
        return level != null ? this.nexo.levelToUnit(level) : null;
    }

    @Override
    public @NotNull Collection<@NotNull WorldUnit> worlds() {
        List<@NotNull WorldUnit> result = new ArrayList<>();
        for (ServerLevel level : this.server.getAllLevels()) {
            result.add(this.nexo.levelToUnit(level));
        }
        return Collections.unmodifiableList(result);
    }

    @Override
    public @NotNull Collection<@NotNull EntityUnit> players() {
        List<@NotNull EntityUnit> result = new ArrayList<>();
        for (ServerPlayer player : this.server.getPlayerList().getPlayers()) {
            result.add(this.nexo.entityToUnit(player));
        }
        return Collections.unmodifiableList(result);
    }

    @Override
    public @Nullable EntityUnit player(@NotNull UUID uuid) {
        ServerPlayer player = this.server.getPlayerList().getPlayer(Objects.requireNonNull(uuid, "uuid"));
        return player != null ? this.nexo.entityToUnit(player) : null;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        List<@NotNull DataBase<?>> list = new ArrayList<>();
        for (Location location : this.storage().values.keySet()) {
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
        return Nexo.<D>type(Object.class).cast(this.storage().values.get(resolved.location()));
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return null;
        }
        Storage storage = this.storage();
        return MinecraftDataModifiers.apply(storage, storage.modifiers, resolved, this.getBaseData(data));
    }

    @Override
    public <D> @NotNull Universe setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        Storage storage = this.storage();
        if (value == null) {
            storage.values.remove(resolved.location());
        } else {
            storage.values.put(resolved.location(), value);
        }
        if (resolved.persistent()) {
            storage.setDirty();
        }
        if (resolved.synced()) {
            this.syncData(this, resolved, value);
        }
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return List.of();
        }
        Storage storage = this.storage();
        return MinecraftDataModifiers.getModifiers(storage, storage.modifiers, resolved);
    }

    @Override
    public <D> @NotNull Universe addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        Storage storage = this.storage();
        if (modifier.persistent()) {
            MinecraftDataModifiers.removeTransient(storage, resolved, modifier.id());
            this.setModifiers(storage, storage.modifiers.with(resolved.location(), modifier));
        } else {
            this.setModifiers(storage, storage.modifiers.without(resolved.location(), modifier.id()));
            MinecraftDataModifiers.addTransient(storage, resolved, modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull Universe removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        Storage storage = this.storage();
        MinecraftDataModifiers.removeTransient(storage, resolved, id);
        this.setModifiers(storage, storage.modifiers.without(resolved.location(), id));
        return this;
    }

    @Override
    public <D> @NotNull Universe clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        Storage storage = this.storage();
        MinecraftDataModifiers.clearTransient(storage, resolved);
        this.setModifiers(storage, storage.modifiers.withoutAll(resolved.location()));
        return this;
    }

    public void sync(@NotNull ServerPlayer player) {
        EntityUnit target = this.nexo.entityToUnit(player);
        Storage storage = this.storage();
        for (Map.Entry<Location, Object> entry : storage.values.entrySet()) {
            DataBase<?> data = this.nexo.features().get(Feature.Type.data(), entry.getKey()).orElse(null);
            if (data != null && data.synced()) {
                this.syncData(target, data, entry.getValue());
            }
        }
        if (!storage.modifiers.isEmpty()) {
            this.syncModifiers(target, storage.modifiers);
        }
    }

    private void setModifiers(@NotNull Storage storage, @NotNull MinecraftDataModifiers.Store next) {
        if (storage.modifiers.equals(next)) {
            return;
        }
        storage.modifiers = next;
        storage.setDirty();
        this.syncModifiers(this, next);
    }

    private void syncData(@NotNull PacketReceiver receiver, @NotNull DataBase<?> data, @Nullable Object value) {
        PacketBase<UniverseSyncPayload, EntityUnit> packet = this.nexo.getBuiltinHandler().universeSync();
        if (packet != null) {
            var unit = this.nexo.units().create(packet.identity(), UniverseSyncPayload.of(data, value));
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private void syncModifiers(@NotNull PacketReceiver receiver, @NotNull MinecraftDataModifiers.Store store) {
        PacketBase<UniverseSyncPayload, EntityUnit> packet = this.nexo.getBuiltinHandler().universeSync();
        if (packet != null) {
            byte[] encoded = null;
            if (!store.isEmpty()) {
                ByteBuffer buffer = MinecraftDataModifiers.writeStore(store);
                encoded = new byte[buffer.remaining()];
                buffer.get(encoded);
            }
            var unit = this.nexo.units().create(packet.identity(), new UniverseSyncPayload(MinecraftDataModifiers.LOCATION, encoded));
            if (unit != null) {
                unit.send(receiver);
            }
        }
    }

    private @NotNull Storage storage() {
        return this.server.overworld().getDataStorage().computeIfAbsent(Storage.factory(this.nexo), STORAGE_NAME);
    }

    private static final class Storage extends SavedData implements DataModifierTargetMixed {

        private static final @NotNull String MODIFIERS_KEY = MinecraftDataModifiers.LOCATION.toString();

        private final @NotNull NexoMinecraft nexo;
        private final @NotNull Map<Location, Object> values = new ConcurrentHashMap<>();
        private @NotNull MinecraftDataModifiers.Store modifiers = MinecraftDataModifiers.Store.EMPTY;
        private @Nullable Map<Location, Map<Location, DataModifier<?>>> transientModifiers;

        private Storage(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Map<Location, Map<Location, DataModifier<?>>> nexo$transientModifiers(boolean create) {
            if (this.transientModifiers == null && create) {
                this.transientModifiers = new LinkedHashMap<>();
            }
            return this.transientModifiers;
        }

        @Override
        public @NotNull CompoundTag save(@NotNull CompoundTag tag, @NotNull HolderLookup.Provider lookup) {
            RegistryOps<Tag> ops = lookup.createSerializationContext(NbtOps.INSTANCE);
            for (Map.Entry<Location, Object> entry : this.values.entrySet()) {
                DataBase<?> data = this.nexo.features().get(Feature.Type.data(), entry.getKey()).orElse(null);
                if (data != null && data.persistent()) {
                    encode(tag, entry.getKey(), data, entry.getValue(), ops);
                }
            }
            if (!this.modifiers.isEmpty()) {
                tag.put(MODIFIERS_KEY, MinecraftDataModifiers.toTag(this.modifiers));
            }
            return tag;
        }

        private static @NotNull Factory<Storage> factory(@NotNull NexoMinecraft nexo) {
            return new Factory<>(() -> new Storage(nexo), (tag, lookup) -> load(nexo, tag, lookup), DataFixTypes.LEVEL);
        }

        private static @NotNull Storage load(@NotNull NexoMinecraft nexo, @NotNull CompoundTag tag, @NotNull HolderLookup.Provider lookup) {
            Storage storage = new Storage(nexo);
            RegistryOps<Tag> ops = lookup.createSerializationContext(NbtOps.INSTANCE);
            for (String key : tag.getAllKeys()) {
                Tag element = tag.get(key);
                if (element == null) {
                    continue;
                }
                if (MODIFIERS_KEY.equals(key)) {
                    storage.modifiers = MinecraftDataModifiers.fromTag(element);
                    continue;
                }
                Location location;
                try {
                    location = Location.parse(key);
                } catch (RuntimeException exception) {
                    NexoMinecraft.LOGGER.error("Ignoring malformed universe data key '{}'", key, exception);
                    continue;
                }
                DataBase<?> data = nexo.features().get(Feature.Type.data(), location).orElse(null);
                if (data != null && data.persistent()) {
                    decode(storage, location, data, ops, element);
                }
            }
            return storage;
        }

        private static <D> void decode(
                @NotNull Storage storage,
                @NotNull Location location,
                @NotNull DataBase<D> data,
                @NotNull RegistryOps<Tag> ops,
                @NotNull Tag element
        ) {
            Codec<D> codec = NexoMinecraft.codec(data);
            codec.parse(ops, element)
                    .resultOrPartial(err -> NexoMinecraft.LOGGER.error("Failed to decode universe data {}: {}", location, err))
                    .ifPresent(value -> storage.values.put(location, value));
        }

        private static <D> void encode(
                @NotNull CompoundTag tag,
                @NotNull Location location,
                @NotNull DataBase<D> data,
                @NotNull Object value,
                @NotNull RegistryOps<Tag> ops
        ) {
            Codec<D> codec = NexoMinecraft.codec(data);
            codec.encodeStart(ops, Nexo.<D>type(Object.class).cast(value))
                    .resultOrPartial(err -> NexoMinecraft.LOGGER.error("Failed to encode universe data {}: {}", location, err))
                    .ifPresent(encoded -> tag.put(location.toString(), encoded));
        }

    }

}
