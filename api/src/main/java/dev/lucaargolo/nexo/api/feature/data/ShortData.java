package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class ShortData extends DataBase<Short> {

    public static final @NotNull Location LOCATION = Location.of(Nexo.MOD_ID, "short");

    private final @NotNull Short initial;

    public ShortData(@NotNull Identity<?> identity, @NotNull Short initial) {
        super(identity);
        this.initial = initial;
    }

    @Override
    public @NotNull Short initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Short data) {
        ByteBuffer buffer = ByteBuffer.allocate(Short.BYTES);
        buffer.putShort(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Short read(@NotNull ByteBuffer buffer) {
        return buffer.getShort();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Short data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Short deserialize(@NotNull JsonElement element) {
        return element.getAsShort();
    }

    public static @NotNull Identity<ShortData> get(@NotNull Nexo nexo) {
        return Nexo.<Identity<ShortData>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION));
    }

}
