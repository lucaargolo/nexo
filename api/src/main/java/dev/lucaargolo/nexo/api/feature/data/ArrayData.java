package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Text;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.function.IntFunction;

public final class ArrayData<D> extends DataBase<@NotNull D @NotNull []> {

    public static final @NotNull ArrayData<Boolean> BOOLEAN = new ArrayData<>(BooleanData.BOOLEAN, Boolean[]::new);
    public static final @NotNull DataBase<byte @NotNull []> BYTES = new DataBase<>() {
        @Override
        public byte @NotNull [] initial() {
            return new byte[0];
        }

        @Override
        public @NotNull ByteBuffer write(byte @NotNull [] value) {
            ByteBuffer buffer = ByteBuffer.allocate(Integer.BYTES + value.length);
            buffer.putInt(value.length);
            buffer.put(value);
            buffer.flip();
            return buffer;
        }

        @Override
        public byte @NotNull [] read(@NotNull ByteBuffer buffer) {
            int length = buffer.getInt();
            if (length < 0 || length > buffer.remaining()) {
                throw new IllegalArgumentException("Invalid byte array length: " + length);
            }
            byte[] bytes = new byte[length];
            buffer.get(bytes);
            return bytes;
        }

        @Override
        public @NotNull JsonElement serialize(byte @NotNull [] value) {
            return new JsonPrimitive(Base64.getEncoder().encodeToString(value));
        }

        @Override
        public byte @NotNull [] deserialize(@NotNull JsonElement element) {
            return Base64.getDecoder().decode(element.getAsString());
        }
    };
    public static final @NotNull ArrayData<Short> SHORT = new ArrayData<>(ShortData.SHORT, Short[]::new);
    public static final @NotNull ArrayData<Integer> INT = new ArrayData<>(IntegerData.INT, Integer[]::new);
    public static final @NotNull ArrayData<Long> LONG = new ArrayData<>(LongData.LONG, Long[]::new);
    public static final @NotNull ArrayData<Float> FLOAT = new ArrayData<>(FloatData.FLOAT, Float[]::new);
    public static final @NotNull ArrayData<Double> DOUBLE = new ArrayData<>(DoubleData.DOUBLE, Double[]::new);
    public static final @NotNull ArrayData<Character> CHAR = new ArrayData<>(CharacterData.CHAR, Character[]::new);
    public static final @NotNull ArrayData<String> STRING = new ArrayData<>(StringData.STRING, String[]::new);
    public static final @NotNull ArrayData<Text> TEXT = new ArrayData<>(TextData.TEXT, Text[]::new);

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
