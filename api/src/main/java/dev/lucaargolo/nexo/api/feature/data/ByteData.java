package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class ByteData extends DataBase<Byte> {

    public static final @NotNull Location LOCATION = Location.of(Nexo.MOD_ID, "byte");

    private final @NotNull Byte initial;

    public ByteData(@NotNull Identity<?> identity, @NotNull Byte initial) {
        super(identity);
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

    public static @NotNull Identity<ByteData> get(@NotNull Nexo nexo) {
        return Nexo.<Identity<ByteData>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION));
    }

}
