package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class ColorData extends DataBase<Color> {

    public static final @NotNull Location LOCATION = Location.of(Nexo.MOD_ID, "color");

    private final @NotNull Color initial;

    public ColorData(@NotNull Identity<?> identity, @NotNull Color initial) {
        super(identity);
        this.initial = initial;
    }

    @Override
    public @NotNull Color initial() {
        return this.initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Color value) {
        ByteBuffer buffer = ByteBuffer.allocate(Float.BYTES * 4);
        buffer.putFloat(value.r());
        buffer.putFloat(value.g());
        buffer.putFloat(value.b());
        buffer.putFloat(value.a());
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Color read(@NotNull ByteBuffer buffer) {
        float r = buffer.getFloat();
        float g = buffer.getFloat();
        float b = buffer.getFloat();
        float a = buffer.getFloat();
        return Color.of(r, g, b, a);
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Color value) {
        if (!value.isHdr()) {
            Color roundTrip = value.a() == 1.0F ? Color.ofRgb(value.rgb()) : Color.ofArgb(value.argb());
            if (Math.abs(roundTrip.r() - value.r()) < 1e-6F
                    && Math.abs(roundTrip.g() - value.g()) < 1e-6F
                    && Math.abs(roundTrip.b() - value.b()) < 1e-6F
                    && Math.abs(roundTrip.a() - value.a()) < 1e-6F) {
                return new JsonPrimitive(value.a() == 1.0F ? value.hex() : value.hexArgb());
            }
        }
        JsonArray array = new JsonArray(4);
        array.add(value.r());
        array.add(value.g());
        array.add(value.b());
        array.add(value.a());
        return array;
    }

    @Override
    public @NotNull Color deserialize(@NotNull JsonElement element) {
        if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (primitive.isString()) {
                return Color.parse(primitive.getAsString());
            }
            if (primitive.isNumber()) {
                return Color.ofArgb(primitive.getAsInt());
            }
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.size() == 3) {
                return Color.of(array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat());
            }
            if (array.size() == 4) {
                return Color.of(array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat(), array.get(3).getAsFloat());
            }
        }
        throw new IllegalArgumentException("Cannot deserialize Color from: " + element);
    }

    public static @NotNull Identity<ColorData> get(@NotNull Nexo nexo) {
        return Nexo.<Identity<ColorData>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION));
    }

}
