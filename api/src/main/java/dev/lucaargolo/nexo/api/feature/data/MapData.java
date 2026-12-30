package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public final class MapData<K, V> extends DataBase<@NotNull Map<@NotNull K, @NotNull V>> {

    private final @NotNull Identity<? extends DataBase<@NotNull K>> keyData;
    private final @NotNull Identity<? extends DataBase<@NotNull V>> valueData;

    public MapData(
            @NotNull Identity<?> identity,
            @NotNull Identity<? extends DataBase<@NotNull K>> keyData,
            @NotNull Identity<? extends DataBase<@NotNull V>> valueData
    ) {
        super(identity);
        this.keyData = Objects.requireNonNull(keyData, "keyData");
        this.valueData = Objects.requireNonNull(valueData, "valueData");
    }

    public @NotNull DataBase<@NotNull K> keyData() {
        return this.keyData.get();
    }

    public @NotNull DataBase<@NotNull V> valueData() {
        return this.valueData.get();
    }

    @Override
    public @NotNull Map<@NotNull K, @NotNull V> initial() {
        return Map.of();
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Map<@NotNull K, @NotNull V> value) {
        ByteBuffer[] buffers = new ByteBuffer[value.size() * 2];
        int bytes = Integer.BYTES;
        int index = 0;
        for (Map.Entry<K, V> entry : value.entrySet()) {
            ByteBuffer keyBuffer = this.keyData().write(entry.getKey());
            ByteBuffer valueBuffer = this.valueData().write(entry.getValue());
            buffers[index++] = keyBuffer;
            buffers[index++] = valueBuffer;
            bytes += keyBuffer.remaining() + valueBuffer.remaining();
        }
        ByteBuffer result = ByteBuffer.allocate(bytes);
        result.putInt(value.size());
        for (ByteBuffer buffer : buffers) {
            result.put(buffer);
        }
        result.flip();
        return result;
    }

    @Override
    public @NotNull Map<@NotNull K, @NotNull V> read(@NotNull ByteBuffer buffer) {
        int size = buffer.getInt();
        Map<K, V> result = new LinkedHashMap<>(size);
        for (int index = 0; index < size; index++) {
            K key = this.keyData().read(buffer);
            V val = this.valueData().read(buffer);
            result.put(key, val);
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Map<@NotNull K, @NotNull V> value) {
        JsonArray array = new JsonArray(value.size());
        for (Map.Entry<K, V> entry : value.entrySet()) {
            JsonObject pair = new JsonObject();
            pair.add("key", this.keyData().serialize(entry.getKey()));
            pair.add("value", this.valueData().serialize(entry.getValue()));
            array.add(pair);
        }
        return array;
    }

    @Override
    public @NotNull Map<@NotNull K, @NotNull V> deserialize(@NotNull JsonElement element) {
        JsonArray array = element.getAsJsonArray();
        Map<K, V> result = new LinkedHashMap<>(array.size());
        for (JsonElement item : array) {
            JsonObject pair = item.getAsJsonObject();
            result.put(this.keyData().deserialize(pair.get("key")), this.valueData().deserialize(pair.get("value")));
        }
        return Collections.unmodifiableMap(result);
    }

}
