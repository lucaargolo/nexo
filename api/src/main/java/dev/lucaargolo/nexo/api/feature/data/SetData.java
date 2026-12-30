package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.util.LinkedHashSet;
import java.util.Set;

public final class SetData<D> extends DataBase<@NotNull Set<@NotNull D>> {

    private final @NotNull Identity<? extends DataBase<@NotNull D>> data;

    public SetData(@NotNull Identity<?> identity, @NotNull Identity<? extends DataBase<@NotNull D>> data) {
        super(identity);
        this.data = data;
    }

    public @NotNull DataBase<@NotNull D> data() {
        return this.data.get();
    }

    @Override
    public @NotNull Set<@NotNull D> initial() {
        return Set.of();
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Set<@NotNull D> value) {
        ByteBuffer[] buffers = new ByteBuffer[value.size()];
        int bytes = Integer.BYTES;
        int index = 0;
        for (@NotNull D element : value) {
            ByteBuffer buffer = this.data().write(element);
            buffers[index++] = buffer;
            bytes += buffer.remaining();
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
    public @NotNull Set<@NotNull D> read(@NotNull ByteBuffer buffer) {
        int size = buffer.getInt();
        Set<@NotNull D> result = new LinkedHashSet<>(size);
        for (int index = 0; index < size; index++) {
            result.add(this.data().read(buffer));
        }
        return Set.copyOf(result);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Set<@NotNull D> value) {
        JsonArray array = new JsonArray(value.size());
        for (@NotNull D element : value) {
            array.add(this.data().serialize(element));
        }
        return array;
    }

    @Override
    public @NotNull Set<@NotNull D> deserialize(@NotNull JsonElement element) {
        JsonArray array = element.getAsJsonArray();
        Set<@NotNull D> values = new LinkedHashSet<>(array.size());
        for (JsonElement item : array) {
            values.add(this.data().deserialize(item));
        }
        return Set.copyOf(values);
    }

}
