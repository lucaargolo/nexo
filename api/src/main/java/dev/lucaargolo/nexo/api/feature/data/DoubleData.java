package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class DoubleData extends DataBase<Double> {

    public static final @NotNull DoubleData DOUBLE = new DoubleData(0.0);

    private final @NotNull Double initial;

    public DoubleData(@NotNull Double initial) {
        this.initial = initial;
    }

    @Override
    public @NotNull Double initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Double data) {
        ByteBuffer buffer = ByteBuffer.allocate(Double.BYTES);
        buffer.putDouble(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Double read(@NotNull ByteBuffer buffer) {
        return buffer.getDouble();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Double data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Double deserialize(@NotNull JsonElement element) {
        return element.getAsDouble();
    }

}
