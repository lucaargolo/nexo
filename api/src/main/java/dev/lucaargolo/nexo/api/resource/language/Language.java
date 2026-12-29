package dev.lucaargolo.nexo.api.resource.language;

import com.google.gson.Gson;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.language.loader.JsonLanguageLoader;
import dev.lucaargolo.nexo.api.resource.language.loader.LanguageLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public final class Language {

    private static final @NotNull List<@NotNull LanguageLoader> LOADERS = new CopyOnWriteArrayList<>();

    static {
        registerLoader(new JsonLanguageLoader());
    }

    private final @NotNull String locale;
    private final @NotNull Map<@NotNull String, @NotNull String> entries;
    private final byte @NotNull [] data;
    private final @Nullable Function<@NotNull String, @Nullable String> fallback;

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries) {
        this(locale, entries, new Gson().toJson(entries).getBytes(StandardCharsets.UTF_8), null);
    }

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries, byte @NotNull [] data) {
        this(locale, entries, data, null);
    }

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries, @Nullable Function<@NotNull String, @Nullable String> fallback) {
        this(locale, entries, new Gson().toJson(entries).getBytes(StandardCharsets.UTF_8), fallback);
    }

    public Language(
            @NotNull String locale,
            @NotNull Map<@NotNull String, @NotNull String> entries,
            byte @NotNull [] data,
            @Nullable Function<@NotNull String, @Nullable String> fallback
    ) {
        this.locale = Objects.requireNonNull(locale, "locale");
        this.entries = Map.copyOf(Objects.requireNonNull(entries, "entries"));
        this.data = Objects.requireNonNull(data, "data").clone();
        this.fallback = fallback;
    }

    public @NotNull String locale() {
        return this.locale;
    }

    public @NotNull Map<@NotNull String, @NotNull String> entries() {
        return this.entries;
    }

    public byte @NotNull [] data() {
        return this.data.clone();
    }

    public @Nullable String translate(@NotNull String key) {
        String value = this.entries.get(key);
        if (value != null) {
            return value;
        }
        return this.fallback != null ? this.fallback.apply(key) : null;
    }

    public boolean contains(@NotNull String key) {
        return this.translate(key) != null;
    }

    public static @Nullable Language load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, path, "lang/", "language", LOADERS);
    }

    public static @Nullable Language load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, path, data, "language", LOADERS, false);
    }

    public static void registerLoader(@NotNull LanguageLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

}
