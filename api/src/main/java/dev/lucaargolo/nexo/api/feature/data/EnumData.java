package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class EnumData<E extends Enum<E>> extends DataBase.Constrained<E> {

    private final @NotNull Class<E> enumType;
    private final @NotNull E initial;
    private final @NotNull List<E> values;

    public EnumData(@NotNull Identity<?> identity, @NotNull Class<E> enumType) {
        this(identity, enumType, firstConstant(enumType));
    }

    public EnumData(@NotNull Identity<?> identity, @NotNull Class<E> enumType, @NotNull E initial) {
        super(identity);
        this.enumType = Objects.requireNonNull(enumType, "enumType");
        E[] constants = enumType.getEnumConstants();
        if (constants == null || constants.length == 0) {
            throw new IllegalArgumentException("Enum type has no constants: " + enumType.getName());
        }
        this.initial = Objects.requireNonNull(initial, "initial");
        this.values = List.of(constants);
    }

    @Override
    public @NotNull E initial() {
        return this.initial;
    }

    @Override
    public @NotNull Collection<E> values() {
        return this.values;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull E value) {
        byte[] bytes = value.name().getBytes(StandardCharsets.UTF_8);
        ByteBuffer buffer = ByteBuffer.allocate(Integer.BYTES + bytes.length);
        buffer.putInt(bytes.length);
        buffer.put(bytes);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull E read(@NotNull ByteBuffer buffer) {
        int length = buffer.getInt();
        if (length < 0 || length > buffer.remaining()) {
            throw new IllegalArgumentException("Invalid enum name length: " + length);
        }
        byte[] bytes = new byte[length];
        buffer.get(bytes);
        return Enum.valueOf(this.enumType, new String(bytes, StandardCharsets.UTF_8));
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull E value) {
        return new JsonPrimitive(value.name());
    }

    @Override
    public @NotNull E deserialize(@NotNull JsonElement element) {
        return Enum.valueOf(this.enumType, element.getAsString());
    }

    @Override
    public @NotNull Class<E> valueClass() {
        return this.enumType;
    }

    @Override
    public @NotNull String toString(@NotNull E value) {
        return value.name();
    }

    @Override
    public @NotNull Optional<E> fromString(@NotNull String string) {
        try {
            return Optional.of(Enum.valueOf(this.enumType, string));
        } catch (IllegalArgumentException ignored) {
            return Optional.empty();
        }
    }

    private static <E extends Enum<E>> @NotNull E firstConstant(@NotNull Class<E> enumType) {
        Objects.requireNonNull(enumType, "enumType");
        E[] constants = enumType.getEnumConstants();
        if (constants == null || constants.length == 0) {
            throw new IllegalArgumentException("Enum type has no constants: " + enumType.getName());
        }
        return constants[0];
    }

}
