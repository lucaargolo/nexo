package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import dev.lucaargolo.nexo.api.Nexo;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.function.IntFunction;

public final class ArrayData<D> extends DataBase<@NotNull D @NotNull []> {

    private final @NotNull DataBase<@NotNull D> data;
    private final @NotNull IntFunction<@NotNull D @NotNull []> factory;

    public ArrayData(@NotNull DataBase<@NotNull D> data, @NotNull IntFunction<@NotNull D @NotNull []> factory) {
        this.data = data;
        this.factory = factory;
    }

    public ArrayData(@NotNull DataBase<@NotNull D> data, @NotNull Class<@NotNull D> componentType) {
        this(data, size -> createArray(componentType, size));
    }

    public @NotNull DataBase<@NotNull D> data() {
        return this.data;
    }

    @Override
    public @NotNull D @NotNull [] initial() {
        return this.factory.apply(0);
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull D @NotNull [] value) {
        ByteBuffer[] buffers = new ByteBuffer[value.length];
        int bytes = Integer.BYTES;
        for (int index = 0; index < value.length; index++) {
            ByteBuffer buffer = this.data.write(value[index]);
            buffers[index] = buffer;
            bytes += buffer.remaining();
        }
        ByteBuffer result = ByteBuffer.allocate(bytes);
        result.putInt(value.length);
        for (ByteBuffer buffer : buffers) {
            result.put(buffer);
        }
        result.flip();
        return result;
    }

    @Override
    public @NotNull D @NotNull [] read(@NotNull ByteBuffer buffer) {
        int size = buffer.getInt();
        @NotNull D @NotNull [] result = this.factory.apply(size);
        for (int index = 0; index < size; index++) {
            result[index] = this.data.read(buffer);
        }
        return result;
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull D @NotNull [] value) {
        JsonArray array = new JsonArray(value.length);
        for (@NotNull D element : value) {
            array.add(this.data.serialize(element));
        }
        return array;
    }

    @Override
    public @NotNull D @NotNull [] deserialize(@NotNull JsonElement element) {
        JsonArray array = element.getAsJsonArray();
        @NotNull D @NotNull [] result = this.factory.apply(array.size());
        for (int index = 0; index < array.size(); index++) {
            result[index] = this.data.deserialize(array.get(index));
        }
        return result;
    }

    private static <D> @NotNull D @NotNull [] createArray(@NotNull Class<@NotNull D> componentType, int size) {
        Object array = Array.newInstance(componentType, size);
        return Nexo.<@NotNull D @NotNull []>type(array.getClass()).cast(array);
    }

}
