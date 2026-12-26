package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class ByteData extends DataBase<Byte> {

    public static final @NotNull ByteData BYTE = new ByteData((byte) 0);

    private final @NotNull Byte initial;

    public ByteData(@NotNull Byte initial) {
        this.initial = initial;
    }

    @Override
    public @NotNull Byte initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Byte data) {
        ByteBuffer buffer = ByteBuffer.allocate(Byte.BYTES);
        buffer.put(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Byte read(@NotNull ByteBuffer buffer) {
        return buffer.get();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Byte data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Byte deserialize(@NotNull JsonElement element) {
        return element.getAsByte();
    }

}
