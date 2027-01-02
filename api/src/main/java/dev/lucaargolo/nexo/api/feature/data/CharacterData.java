package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class CharacterData extends DataBase<Character> {

    public static final @NotNull Location LOCATION = Location.of(Nexo.MOD_ID, "char");

    private final @NotNull Character initial;

    public CharacterData(@NotNull Identity<?> identity, @NotNull Character initial) {
        super(identity);
        this.initial = initial;
    }

    @Override
    public @NotNull Character initial() {
        return initial;
    }

    @Override
    public @NotNull ByteBuffer write(@NotNull Character data) {
        ByteBuffer buffer = ByteBuffer.allocate(Character.BYTES);
        buffer.putChar(data);
        buffer.flip();
        return buffer;
    }

    @Override
    public @NotNull Character read(@NotNull ByteBuffer buffer) {
        return buffer.getChar();
    }

    @Override
    public @NotNull JsonElement serialize(@NotNull Character data) {
        return new JsonPrimitive(data);
    }

    @Override
    public @NotNull Character deserialize(@NotNull JsonElement element) {
        String value = element.getAsString();
        if (value.length() != 1) {
            throw new IllegalArgumentException("Cannot deserialize '" + value + "' into a Character");
        }
        return value.charAt(0);
    }

    public static @NotNull Identity<CharacterData> get(@NotNull Nexo nexo) {
        return Nexo.<Identity<CharacterData>>type(Identity.class).cast(nexo.features().get(Type.data(), LOCATION));
    }

}
