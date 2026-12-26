package dev.lucaargolo.nexo.api.feature.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.nio.ByteBuffer;

public final class CharacterData extends DataBase<Character> {

    public static final @NotNull CharacterData CHAR = new CharacterData('\0');

    private final @NotNull Character initial;

    public CharacterData(@NotNull Character initial) {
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

}
