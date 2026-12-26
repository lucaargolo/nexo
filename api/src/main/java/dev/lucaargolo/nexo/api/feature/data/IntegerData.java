package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class IntegerData extends DataBase<Integer> {

    public static final @NotNull IntegerData INT = new IntegerData(0);

    private final @NotNull Integer initial;

    public IntegerData(@NotNull Integer initial) {
        this.initial = initial;
    }

    @Override
    public @NotNull Integer initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Integer data) {
        ByteBuffer buffer = ByteBuffer.allocate(Integer.BYTES);
        buffer.putInt(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Integer read(@NotNull ByteBuffer buffer) {
        return buffer.getInt();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Integer data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Integer deserialize(@NotNull JsonElement element) {
        return element.getAsInt();
    }

}
