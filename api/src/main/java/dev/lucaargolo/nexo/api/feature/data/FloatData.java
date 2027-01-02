package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class FloatData extends DataBase<Float> {

    public static final @NotNull Location LOCATION = Location.of(Nexo.MOD_ID, "float");

    private final @NotNull Float initial;

    public FloatData(@NotNull Identity<?> identity, @NotNull Float initial) {
        super(identity);
        this.initial = initial;
    }

    @Override
    public @NotNull Float initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Float data) {
        ByteBuffer buffer = ByteBuffer.allocate(Float.BYTES);
        buffer.putFloat(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Float read(@NotNull ByteBuffer buffer) {
        return buffer.getFloat();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Float data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Float deserialize(@NotNull JsonElement element) {
        return element.getAsFloat();
    }

    public static @NotNull Identity<FloatData> get(@NotNull Nexo nexo) {
        return Nexo.<Identity<FloatData>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION));
    }

}
