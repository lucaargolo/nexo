package dev.lucaargolo.nexo.unit;

import dev.lucaargolo.nexo.api.Nexo;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.data.MinecraftAttributeData;
import dev.lucaargolo.nexo.mixed.DataModifierTargetMixed;
import net.minecraft.core.Holder;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class MinecraftDataModifiers {

    private static final int MAX_DATA_SIZE = 1 << 20;

    public static final @NotNull Location LOCATION = Location.of(NexoMinecraft.MOD_ID, "data_modifiers");

    public static final @NotNull Codec<Store> CODEC = ExtraCodecs.JSON.xmap(
            MinecraftDataModifiers::deserializeStore,
            MinecraftDataModifiers::serializeStore
    );

    public static final @NotNull StreamCodec<RegistryFriendlyByteBuf, Store> STREAM_CODEC = new StreamCodec<>() {
        @Override
        public @NotNull Store decode(@NotNull RegistryFriendlyByteBuf buffer) {
            int length = buffer.readVarInt();
            if (length < 0 || length > MAX_DATA_SIZE || length > buffer.readableBytes()) {
                throw new IllegalArgumentException("Invalid data modifiers length: " + length);
            }
            byte[] bytes = new byte[length];
            buffer.readBytes(bytes);
            return readStore(ByteBuffer.wrap(bytes));
        }

        @Override
        public void encode(@NotNull RegistryFriendlyByteBuf buffer, @NotNull Store value) {
            ByteBuffer encoded = writeStore(value);
            byte[] bytes = new byte[encoded.remaining()];
            encoded.get(bytes);
            if (bytes.length > MAX_DATA_SIZE) {
                throw new IllegalArgumentException("Data modifiers exceed " + MAX_DATA_SIZE + " bytes");
            }
            buffer.writeVarInt(bytes.length);
            buffer.writeBytes(bytes);
        }
    };

    private MinecraftDataModifiers() {
    }

    public static @Nullable Double applyAttribute(@NotNull LivingEntity owner, @NotNull Holder<Attribute> attribute, double value) {
        Location dataId = MinecraftAttributeData.location(attribute);
        DataModifierTargetMixed target = (DataModifierTargetMixed) owner;
        Store persistent = target.nexo$persistentModifiers();
        boolean hasPersistent = persistent != null && persistent.entries().containsKey(dataId);
        Map<Location, Map<Location, DataModifier<?>>> byData = target.nexo$transientModifiers(false);
        boolean hasTransient = byData != null && byData.containsKey(dataId);
        if (!hasPersistent && !hasTransient) {
            return null;
        }
        Collection<DataModifier<Double>> modifiers = getModifiersById(target, persistent, dataId);
        return modifiers.isEmpty() ? null : DataModifier.apply(value, modifiers);
    }

    public static <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Object target, @Nullable Store persistent, @NotNull DataBase<D> data) {
        return getModifiersById((DataModifierTargetMixed) target, persistent, data.location());
    }

    public static <D> @Nullable D apply(@NotNull Object target, @Nullable Store persistent, @NotNull DataBase<D> data, @Nullable D base) {
        Collection<DataModifier<D>> modifiers = getModifiers(target, persistent, data);
        return modifiers.isEmpty() ? base : DataModifier.apply(base, modifiers);
    }

    public static void addTransient(@NotNull Object target, @NotNull DataBase<?> data, @NotNull DataModifier<?> modifier) {
        Map<Location, Map<Location, DataModifier<?>>> byData = Objects.requireNonNull(((DataModifierTargetMixed) target).nexo$transientModifiers(true));
        byData.computeIfAbsent(data.location(), ignored -> new LinkedHashMap<>()).put(modifier.id(), modifier);
    }

    public static void removeTransient(@NotNull Object target, @NotNull DataBase<?> data, @NotNull Location modifierId) {
        Map<Location, Map<Location, DataModifier<?>>> byData = ((DataModifierTargetMixed) target).nexo$transientModifiers(false);
        if (byData == null) {
            return;
        }
        Map<Location, DataModifier<?>> mods = byData.get(data.location());
        if (mods != null) {
            mods.remove(modifierId);
            if (mods.isEmpty()) {
                byData.remove(data.location());
            }
        }
    }

    public static void clearTransient(@NotNull Object target, @NotNull DataBase<?> data) {
        Map<Location, Map<Location, DataModifier<?>>> byData = ((DataModifierTargetMixed) target).nexo$transientModifiers(false);
        if (byData != null) {
            byData.remove(data.location());
        }
    }

    public static @NotNull ByteBuffer writeStore(@NotNull Store store) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (DataOutputStream out = new DataOutputStream(baos)) {
            out.writeInt(store.entries().size());
            for (Map.Entry<Location, Map<Location, StoredModifier>> entry : store.entries().entrySet()) {
                Location dataId = entry.getKey();
                DataBase<?> targetData = MinecraftFeature.DATA.lookup(dataId);
                out.writeUTF(dataId.toString());
                List<StoredModifier> mods = new ArrayList<>(entry.getValue().values());
                out.writeInt(mods.size());
                for (StoredModifier mod : mods) {
                    out.writeUTF(mod.id().toString());
                    out.writeByte(mod.kind().ordinal());
                    if (mod.kind() == StoredModifier.Kind.NUMERIC) {
                        out.writeByte(Objects.requireNonNull(mod.operation()).ordinal());
                        out.writeDouble(mod.amount());
                    } else {
                        out.writeBoolean(mod.hasValue());
                        if (mod.hasValue()) {
                            if (targetData == null) {
                                throw new IllegalStateException("Cannot encode override modifier for unknown data " + dataId);
                            }
                            byte[] encoded = encodeValue(targetData, mod.value());
                            out.writeInt(encoded.length);
                            out.write(encoded);
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to write data modifiers", e);
        }
        return ByteBuffer.wrap(baos.toByteArray());
    }

    public static @NotNull Store readStore(@NotNull ByteBuffer buffer) {
        byte[] bytes = new byte[buffer.remaining()];
        buffer.get(bytes);
        Map<Location, Map<Location, StoredModifier>> entries = new LinkedHashMap<>();
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes))) {
            int dataCount = in.readInt();
            for (int i = 0; i < dataCount; i++) {
                Location dataId = Location.parse(in.readUTF());
                DataBase<?> targetData = MinecraftFeature.DATA.lookup(dataId);
                int modCount = in.readInt();
                Map<Location, StoredModifier> mods = new LinkedHashMap<>();
                for (int j = 0; j < modCount; j++) {
                    Location id = Location.parse(in.readUTF());
                    StoredModifier.Kind kind = StoredModifier.Kind.values()[in.readByte()];
                    if (kind == StoredModifier.Kind.NUMERIC) {
                        DataModifier.Operation op = DataModifier.Operation.values()[in.readByte()];
                        double amount = in.readDouble();
                        mods.put(id, new StoredModifier(id, kind, op, amount, false, null));
                    } else {
                        boolean hasValue = in.readBoolean();
                        Object value = null;
                        if (hasValue) {
                            int len = in.readInt();
                            byte[] encoded = new byte[len];
                            in.readFully(encoded);
                            if (targetData != null) {
                                value = targetData.read(ByteBuffer.wrap(encoded));
                            }
                        }
                        if (!hasValue || targetData != null) {
                            mods.put(id, new StoredModifier(id, kind, null, 0.0, hasValue, value));
                        }
                    }
                }
                if (!mods.isEmpty()) {
                    entries.put(dataId, mods);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read data modifiers", e);
        }
        return entries.isEmpty() ? Store.EMPTY : new Store(entries);
    }

    public static @NotNull Tag toTag(@NotNull Store store) {
        return CODEC.encodeStart(NbtOps.INSTANCE, store).getOrThrow();
    }

    public static @NotNull Store fromTag(@NotNull Tag tag) {
        return CODEC.parse(NbtOps.INSTANCE, tag).result().orElse(Store.EMPTY);
    }

    private static <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiersById(
            @NotNull DataModifierTargetMixed target,
            @Nullable Store persistent,
            @NotNull Location dataId
    ) {
        Class<DataModifier<D>> modType = Nexo.type(DataModifier.class);
        Map<Location, DataModifier<D>> combined = new LinkedHashMap<>();
        if (persistent != null) {
            Map<Location, StoredModifier> saved = persistent.entries().get(dataId);
            if (saved != null) {
                for (Map.Entry<Location, StoredModifier> entry : saved.entrySet()) {
                    combined.put(entry.getKey(), modType.cast(entry.getValue().toModifier()));
                }
            }
        }
        Map<Location, Map<Location, DataModifier<?>>> byData = target.nexo$transientModifiers(false);
        if (byData != null) {
            Map<Location, DataModifier<?>> mods = byData.get(dataId);
            if (mods != null) {
                for (Map.Entry<Location, DataModifier<?>> entry : mods.entrySet()) {
                    combined.put(entry.getKey(), modType.cast(entry.getValue()));
                }
            }
        }
        return List.copyOf(combined.values());
    }

    private static @NotNull JsonElement serializeStore(@NotNull Store store) {
        JsonObject root = new JsonObject();
        for (Map.Entry<Location, Map<Location, StoredModifier>> entry : store.entries().entrySet()) {
            Location dataId = entry.getKey();
            DataBase<?> targetData = MinecraftFeature.DATA.lookup(dataId);
            JsonArray array = new JsonArray();
            for (StoredModifier mod : entry.getValue().values()) {
                JsonObject obj = new JsonObject();
                obj.addProperty("id", mod.id().toString());
                obj.addProperty("kind", mod.kind().name());
                if (mod.kind() == StoredModifier.Kind.NUMERIC) {
                    obj.addProperty("operation", Objects.requireNonNull(mod.operation()).name());
                    obj.addProperty("amount", mod.amount());
                } else if (mod.hasValue()) {
                    if (targetData == null) {
                        throw new IllegalStateException("Cannot serialize override modifier for unknown data " + dataId);
                    }
                    obj.add("value", serializeValue(targetData, mod.value()));
                }
                array.add(obj);
            }
            if (!array.isEmpty()) {
                root.add(dataId.toString(), array);
            }
        }
        return root;
    }

    private static @NotNull Store deserializeStore(@NotNull JsonElement element) {
        JsonObject root = element.getAsJsonObject();
        Map<Location, Map<Location, StoredModifier>> entries = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : root.entrySet()) {
            Location dataId = Location.parse(entry.getKey());
            DataBase<?> targetData = MinecraftFeature.DATA.lookup(dataId);
            JsonArray array = entry.getValue().getAsJsonArray();
            Map<Location, StoredModifier> mods = new LinkedHashMap<>();
            for (JsonElement elem : array) {
                JsonObject obj = elem.getAsJsonObject();
                Location id = Location.parse(obj.get("id").getAsString());
                StoredModifier.Kind kind = StoredModifier.Kind.valueOf(obj.get("kind").getAsString());
                if (kind == StoredModifier.Kind.NUMERIC) {
                    DataModifier.Operation op = DataModifier.Operation.valueOf(obj.get("operation").getAsString());
                    double amount = obj.get("amount").getAsDouble();
                    mods.put(id, new StoredModifier(id, kind, op, amount, false, null));
                } else {
                    boolean hasValue = obj.has("value") && !obj.get("value").isJsonNull();
                    Object value = null;
                    if (hasValue && targetData != null) {
                        value = targetData.deserialize(obj.get("value"));
                    }
                    if (!hasValue || targetData != null) {
                        mods.put(id, new StoredModifier(id, kind, null, 0.0, hasValue, value));
                    }
                }
            }
            if (!mods.isEmpty()) {
                entries.put(dataId, mods);
            }
        }
        return entries.isEmpty() ? Store.EMPTY : new Store(entries);
    }

    private static <D> byte @NotNull [] encodeValue(@NotNull DataBase<D> data, @Nullable Object value) {
        ByteBuffer encoded = data.write(Nexo.<D>type(Object.class).cast(Objects.requireNonNull(value)));
        ByteBuffer slice = encoded.slice();
        byte[] bytes = new byte[slice.remaining()];
        slice.get(bytes);
        return bytes;
    }

    private static <D> @NotNull JsonElement serializeValue(@NotNull DataBase<D> data, @Nullable Object value) {
        return data.serialize(Nexo.<D>type(Object.class).cast(Objects.requireNonNull(value)));
    }

    public record Store(@NotNull Map<@NotNull Location, @NotNull Map<@NotNull Location, @NotNull StoredModifier>> entries) {

        public static final @NotNull Store EMPTY = new Store(Map.of());

        public Store {
            Map<Location, Map<Location, StoredModifier>> copy = new LinkedHashMap<>();
            entries.forEach((dataId, mods) -> {
                if (!mods.isEmpty()) {
                    copy.put(dataId, Collections.unmodifiableMap(new LinkedHashMap<>(mods)));
                }
            });
            entries = Collections.unmodifiableMap(copy);
        }

        public boolean isEmpty() {
            return this.entries.isEmpty();
        }

        public @NotNull Store with(@NotNull Location dataId, @NotNull DataModifier<?> modifier) {
            StoredModifier stored = StoredModifier.from(modifier);
            Map<Location, Map<Location, StoredModifier>> next = new LinkedHashMap<>();
            this.entries.forEach((key, value) -> next.put(key, new LinkedHashMap<>(value)));
            next.computeIfAbsent(dataId, ignored -> new LinkedHashMap<>()).put(modifier.id(), stored);
            return new Store(next);
        }

        public @NotNull Store without(@NotNull Location dataId, @NotNull Location modifierId) {
            Map<Location, StoredModifier> existing = this.entries.get(dataId);
            if (existing == null || !existing.containsKey(modifierId)) {
                return this;
            }
            Map<Location, Map<Location, StoredModifier>> next = new LinkedHashMap<>();
            this.entries.forEach((key, value) -> next.put(key, new LinkedHashMap<>(value)));
            Map<Location, StoredModifier> mods = next.get(dataId);
            mods.remove(modifierId);
            if (mods.isEmpty()) {
                next.remove(dataId);
            }
            return next.isEmpty() ? EMPTY : new Store(next);
        }

        public @NotNull Store withoutAll(@NotNull Location dataId) {
            if (!this.entries.containsKey(dataId)) {
                return this;
            }
            Map<Location, Map<Location, StoredModifier>> next = new LinkedHashMap<>();
            this.entries.forEach((key, value) -> {
                if (!key.equals(dataId)) {
                    next.put(key, new LinkedHashMap<>(value));
                }
            });
            return next.isEmpty() ? EMPTY : new Store(next);
        }

    }

    public record StoredModifier(
            @NotNull Location id,
            @NotNull Kind kind,
            @Nullable DataModifier.Operation operation,
            double amount,
            boolean hasValue,
            @Nullable Object value
    ) {

        @SuppressWarnings({"rawtypes"})
        public @NotNull DataModifier<?> toModifier() {
            return switch (this.kind) {
                case NUMERIC -> new DataModifier.Numeric(this.id, this.amount, Objects.requireNonNull(this.operation, "operation"), true);
                case REPLACE -> new DataModifier.Replace<>(this.id, this.hasValue ? this.value : null, true);
            };
        }

        public static @NotNull StoredModifier from(@NotNull DataModifier<?> modifier) {
            if (modifier instanceof DataModifier.Numeric<?> numeric) {
                return new StoredModifier(numeric.id(), Kind.NUMERIC, numeric.operation(), numeric.amount(), false, null);
            }
            if (modifier instanceof DataModifier.Replace<?> replace) {
                return new StoredModifier(replace.id(), Kind.REPLACE, null, 0.0, replace.value() != null, replace.value());
            }
            throw new IllegalArgumentException("Non-serializable modifier cannot be stored persistently: " + modifier);
        }

        public enum Kind {
            NUMERIC,
            REPLACE
        }

    }

}
