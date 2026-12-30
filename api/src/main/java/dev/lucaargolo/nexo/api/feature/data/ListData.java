package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public final class ListData<D> extends DataBase<@NotNull List<@NotNull D>> {

    private final @NotNull Identity<? extends DataBase<@NotNull D>> data;

    public ListData(@NotNull Identity<?> identity, @NotNull Identity<? extends DataBase<@NotNull D>> data) {
        super(identity);
        this.data = data;
    }

    public @NotNull DataBase<@NotNull D> data() {
        return this.data.get();
    }

    @Override
    public @NotNull List<@NotNull D> initial() {
        return List.of();
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull List<@NotNull D> value) {
        ByteBuffer[] buffers = new ByteBuffer[value.size()];
        int bytes = Integer.BYTES;
        for (int index = 0; index < value.size(); index++) {
            ByteBuffer buffer = this.data().write(value.get(index));
            buffers[index] = buffer;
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
    public @NotNull List<@NotNull D> read(@NotNull ByteBuffer buffer) {
        int size = buffer.getInt();
        List<@NotNull D> result = new ArrayList<>(size);
        for (int index = 0; index < size; index++) {
            result.add(this.data().read(buffer));
        }
        return List.copyOf(result);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull List<@NotNull D> value) {
        JsonArray array = new JsonArray(value.size());
        for (@NotNull D element : value) {
            array.add(this.data().serialize(element));
        }
        return array;
    }

    @Override
    public @NotNull List<@NotNull D> deserialize(@NotNull JsonElement element) {
        JsonArray array = element.getAsJsonArray();
        List<@NotNull D> result = new ArrayList<>(array.size());
        for (JsonElement item : array) {
            result.add(this.data().deserialize(item));
        }
        return List.copyOf(result);
    }

}
