package dev.lucaargolo.nexo.api.resource.language;

import com.google.gson.Gson;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

@ApiStatus.NonExtendable
public abstract class LanguageResource extends Resource<LanguageResource> {

    private final @NotNull String locale;
    private final @NotNull Map<String, String> entries;

    @ApiStatus.Internal
    protected LanguageResource(
            @NotNull Location location,
            @NotNull String locale,
            @NotNull Map<String, String> entries
    ) {
        super(location);
        this.locale = Objects.requireNonNull(locale, "locale");
        this.entries = new LinkedHashMap<>(Objects.requireNonNull(entries, "entries"));
        for (Map.Entry<String, String> entry : this.entries.entrySet()) {
            validateKey(entry.getKey(), location);
            Objects.requireNonNull(entry.getValue(), "value");
        }
    }

    @Override
    public final @NotNull Type<LanguageResource> type() {
        return Type.LANGUAGE;
    }

    public final @NotNull String locale() {
        return locale;
    }

    public final @NotNull Map<String, String> entries() {
        return Collections.unmodifiableMap(entries);
    }

    public final @Nullable String entry(@NotNull String key) {
        Objects.requireNonNull(key, "key");
        return entries.get(key);
    }

    public final void entry(@NotNull String key, @NotNull String value) {
        Objects.requireNonNull(key, "key");
        validateKey(key, location());
        entries.put(key, Objects.requireNonNull(value, "value"));
    }

    private static void validateKey(@NotNull String key, @NotNull Location location) {
        Objects.requireNonNull(key, "key");
        String[] parts = key.split("\\.", -1);
        if (parts.length < 3 || !parts[1].equals(location.namespace())) {
            throw new IllegalArgumentException("Invalid Nexo translation key: " + key);
        }
        for (String part : parts) {
            if (!part.matches("[a-z0-9_-]+")) {
                throw new IllegalArgumentException("Invalid Nexo translation key: " + key);
            }
        }
    }

    public final void removeEntry(@NotNull String key) {
        Objects.requireNonNull(key, "key");
        entries.remove(key);
    }

    @Override
    public byte @NotNull [] data() {
        return new Gson().toJson(entries).getBytes(StandardCharsets.UTF_8);
    }

    @Override
    public boolean resolved() {
        return true;
    }

}
