package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Base64;
import java.util.function.IntFunction;

public final class ArrayData<D> extends DataBase<@NotNull D @NotNull []> {

    public static final @NotNull Location BOOLEAN_LOCATION = Location.of(Nexo.MOD_ID, "boolean_array");
    public static final @NotNull Location BYTES_LOCATION = Location.of(Nexo.MOD_ID, "byte_array");
    public static final @NotNull Location SHORT_LOCATION = Location.of(Nexo.MOD_ID, "short_array");
    public static final @NotNull Location INT_LOCATION = Location.of(Nexo.MOD_ID, "int_array");
    public static final @NotNull Location LONG_LOCATION = Location.of(Nexo.MOD_ID, "long_array");
    public static final @NotNull Location FLOAT_LOCATION = Location.of(Nexo.MOD_ID, "float_array");
    public static final @NotNull Location DOUBLE_LOCATION = Location.of(Nexo.MOD_ID, "double_array");
    public static final @NotNull Location CHAR_LOCATION = Location.of(Nexo.MOD_ID, "char_array");
    public static final @NotNull Location STRING_LOCATION = Location.of(Nexo.MOD_ID, "string_array");
    public static final @NotNull Location TEXT_LOCATION = Location.of(Nexo.MOD_ID, "text_array");

    private final @NotNull Identity<? extends DataBase<@NotNull D>> data;
    private final @NotNull IntFunction<@NotNull D @NotNull []> factory;

    public ArrayData(@NotNull Identity<?> identity, @NotNull Identity<? extends DataBase<@NotNull D>> data, @NotNull IntFunction<@NotNull D @NotNull []> factory) {
        super(identity);
        this.data = data;
        this.factory = factory;
    }

    public ArrayData(@NotNull Identity<?> identity, @NotNull Identity<? extends DataBase<@NotNull D>> data, @NotNull Class<@NotNull D> componentType) {
        this(identity, data, size -> createArray(componentType, size));
    }

    public @NotNull DataBase<@NotNull D> data() {
        return this.data.get();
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
            ByteBuffer buffer = this.data().write(value[index]);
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
            result[index] = this.data().read(buffer);
        }
        return result;
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull D @NotNull [] value) {
        JsonArray array = new JsonArray(value.length);
        for (@NotNull D element : value) {
            array.add(this.data().serialize(element));
        }
        return array;
    }

    @Override
    public @NotNull D @NotNull [] deserialize(@NotNull JsonElement element) {
        JsonArray array = element.getAsJsonArray();
        @NotNull D @NotNull [] result = this.factory.apply(array.size());
        for (int index = 0; index < array.size(); index++) {
            result[index] = this.data().deserialize(array.get(index));
        }
        return result;
    }

    public static @NotNull DataBase<byte @NotNull []> createBytes(@NotNull Identity<?> identity) {
        return new DataBase<>(identity) {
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
    }

    public static @NotNull Identity<ArrayData<Boolean>> booleans(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Boolean>>>type(Identity.class).cast(nexo.features().get(Type.data(), BOOLEAN_LOCATION));
    }

    public static @NotNull Identity<DataBase<byte @NotNull []>> bytes(@NotNull Nexo nexo) {
        return Nexo.<Identity<DataBase<byte @NotNull []>>>type(Identity.class).cast(nexo.features().get(Type.data(), BYTES_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Short>> shorts(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Short>>>type(Identity.class).cast(nexo.features().get(Type.data(), SHORT_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Integer>> ints(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Integer>>>type(Identity.class).cast(nexo.features().get(Type.data(), INT_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Long>> longs(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Long>>>type(Identity.class).cast(nexo.features().get(Type.data(), LONG_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Float>> floats(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Float>>>type(Identity.class).cast(nexo.features().get(Type.data(), FLOAT_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Double>> doubles(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Double>>>type(Identity.class).cast(nexo.features().get(Type.data(), DOUBLE_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Character>> chars(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Character>>>type(Identity.class).cast(nexo.features().get(Type.data(), CHAR_LOCATION));
    }

    public static @NotNull Identity<ArrayData<String>> strings(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<String>>>type(Identity.class).cast(nexo.features().get(Type.data(), STRING_LOCATION));
    }

    public static @NotNull Identity<ArrayData<Text>> texts(@NotNull Nexo nexo) {
        return Nexo.<Identity<ArrayData<Text>>>type(Identity.class).cast(nexo.features().get(Type.data(), TEXT_LOCATION));
    }

    private static <D> @NotNull D @NotNull [] createArray(@NotNull Class<@NotNull D> componentType, int size) {
        Object array = Array.newInstance(componentType, size);
        return Nexo.<@NotNull D @NotNull []>type(array.getClass()).cast(array);
    }

}
