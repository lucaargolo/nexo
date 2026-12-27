package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Stream;

public abstract class DataBase<T> extends Feature<DataBase<?>, Unit<DataBase<?>>> {

    public DataBase() {

    }

    public DataBase(@NotNull Supplier<Role> role) {
        super(role);
    }

    @Override
    public final @NotNull Type<DataBase<?>, Unit<DataBase<?>>> type() {
        return Type.data();
    }

    public abstract @NotNull T initial();

    public abstract @NotNull ByteBuffer write(@NotNull T value);

    public abstract @NotNull T read(@NotNull ByteBuffer buffer);

    public abstract @NotNull JsonElement serialize(@NotNull T value);

    public abstract @NotNull T deserialize(@NotNull JsonElement element);

    public @NotNull String toString(@NotNull T value) {
        return serialize(value).toString();
    }

    public @NotNull Optional<T> fromString(@NotNull String string) {
        try {
            return Optional.of(deserialize(JsonParser.parseString(string)));
        } catch (RuntimeException ignored) {
            try {
                return Optional.of(deserialize(new JsonPrimitive(string)));
            } catch (RuntimeException invalid) {
                return Optional.empty();
            }
        }
    }

    public boolean persistent() {
        return true;
    }

    public boolean synced() {
        return true;
    }

    public @NotNull T cast(@NotNull Object value) {
        throw new UnsupportedOperationException("Can't cast value for non-constrained data");
    }

    public <R> @NotNull DataBase<R> map(
            @NotNull Function<@NotNull T, @NotNull R> decode,
            @NotNull Function<@NotNull R, @NotNull T> encode
    ) {
        Objects.requireNonNull(decode, "decode");
        return map(() -> decode.apply(this.initial()), decode, encode);
    }

    public <R> @NotNull DataBase<R> map(
            @NotNull Supplier<@NotNull R> initial,
            @NotNull Function<@NotNull T, @NotNull R> decode,
            @NotNull Function<@NotNull R, @NotNull T> encode
    ) {
        Objects.requireNonNull(initial, "initial");
        Objects.requireNonNull(decode, "decode");
        Objects.requireNonNull(encode, "encode");
        DataBase<T> delegate = this;
        return new DataBase<>() {
            @Override
            public @NotNull R initial() {
                return initial.get();
            }

            @Override
            public @NotNull ByteBuffer write(@NotNull R value) {
                return delegate.write(encode.apply(value));
            }

            @Override
            public @NotNull R read(@NotNull ByteBuffer buffer) {
                return decode.apply(delegate.read(buffer));
            }

            @Override
            public @NotNull JsonElement serialize(@NotNull R value) {
                return delegate.serialize(encode.apply(value));
            }

            @Override
            public @NotNull R deserialize(@NotNull JsonElement element) {
                return decode.apply(delegate.deserialize(element));
            }

            @Override
            public boolean persistent() {
                return delegate.persistent();
            }

            @Override
            public boolean synced() {
                return delegate.synced();
            }
        };
    }

    public static <D> @NotNull ListData<@NotNull D> list(@NotNull DataBase<@NotNull D> data) {
        return new ListData<>(data);
    }

    public static <D> @NotNull SetData<@NotNull D> set(@NotNull DataBase<@NotNull D> data) {
        return new SetData<>(data);
    }

    public static <K, V> @NotNull MapData<@NotNull K, @NotNull V> map(
            @NotNull DataBase<@NotNull K> keyData,
            @NotNull DataBase<@NotNull V> valueData
    ) {
        return new MapData<>(keyData, valueData);
    }

    public static <D> @NotNull ArrayData<@NotNull D> array(
            @NotNull DataBase<@NotNull D> data,
            @NotNull IntFunction<@NotNull D @NotNull []> factory
    ) {
        return new ArrayData<>(data, factory);
    }

    public static <D> @NotNull ArrayData<@NotNull D> array(@NotNull DataBase<@NotNull D> data, @NotNull Class<@NotNull D> componentType) {
        return new ArrayData<>(data, componentType);
    }

    public abstract static class Constrained<T extends Comparable<T>> extends DataBase<T> {

        public Constrained() {
            super();
        }

        @Override
        public abstract @NotNull String toString(@NotNull T value);

        @Override
        public abstract @NotNull Optional<T> fromString(@NotNull String string);

        @Override
        public @NotNull T cast(@NotNull Object value) {
            return valueClass().cast(value);
        }

        public abstract @NotNull Class<T> valueClass();

        public abstract @NotNull Collection<T> values();

        public @NotNull Stream<String> stringValues() {
            return this.values().stream().map(this::toString);
        }

        public @NotNull String name() {
            return location().path();
        }

        public @NotNull T cycle(@NotNull T current) {
            List<T> values = List.copyOf(this.values());
            int index = values.indexOf(current);
            if (index < 0) {
                throw new IllegalArgumentException("Value " + current + " is not valid for data " + this.location());
            }
            return values.get((index + 1) % values.size());
        }

    }

}
