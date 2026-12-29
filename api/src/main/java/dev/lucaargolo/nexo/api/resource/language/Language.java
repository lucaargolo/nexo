package dev.lucaargolo.nexo.api.resource.language;

import com.google.gson.Gson;
import dev.lucaargolo.nexo.api.Nexo;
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
    private final byte @NotNull [] sourceData;
    private final @Nullable Function<@NotNull String, @Nullable String> fallback;

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries) {
        this(locale, entries, new Gson().toJson(entries).getBytes(StandardCharsets.UTF_8), null);
    }

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries, byte @NotNull [] sourceData) {
        this(locale, entries, sourceData, null);
    }

    public Language(@NotNull String locale, @NotNull Map<@NotNull String, @NotNull String> entries, @Nullable Function<@NotNull String, @Nullable String> fallback) {
        this(locale, entries, new Gson().toJson(entries).getBytes(StandardCharsets.UTF_8), fallback);
    }

    public Language(
            @NotNull String locale,
            @NotNull Map<@NotNull String, @NotNull String> entries,
            byte @NotNull [] sourceData,
            @Nullable Function<@NotNull String, @Nullable String> fallback
    ) {
        this.locale = Objects.requireNonNull(locale, "locale");
        this.entries = Map.copyOf(Objects.requireNonNull(entries, "entries"));
        this.sourceData = Objects.requireNonNull(sourceData, "sourceData").clone();
        this.fallback = fallback;
    }

    public @NotNull String locale() {
        return this.locale;
    }

    public @NotNull Map<@NotNull String, @NotNull String> entries() {
        return this.entries;
    }

    public byte @NotNull [] sourceData() {
        return this.sourceData.clone();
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

    public static @Nullable Language load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        for (LanguageLoader loader : LOADERS) {
            if (!loader.supports(path)) {
                continue;
            }
            Language language = load(loader, nexo, path, data);
            if (language != null) {
                return language;
            }
        }
        return null;
    }

    public static @Nullable Language load(@NotNull Nexo nexo, @NotNull Location path) {
        Language language = loadResource(nexo, path);
        if (language != null) {
            return language;
        }
        if (!path.path().contains("lang/")) {
            language = loadResource(nexo, path.withPathPrefix("lang/"));
            if (language != null) {
                return language;
            }
        }
        nexo.getLogger().debug("Could not find language for location {}", path);
        return null;
    }

    public static void registerLoader(@NotNull LanguageLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

    private static @Nullable Language loadResource(@NotNull Nexo nexo, @NotNull Location path) {
        for (LanguageLoader loader : LOADERS) {
            for (Location resolvedPath : loader.resolve(path)) {
                byte[] data = nexo.loadResource(resolvedPath);
                if (data == null) {
                    continue;
                }
                Language language = load(loader, nexo, resolvedPath, data);
                if (language != null) {
                    return language;
                }
            }
        }
        return null;
    }

    private static @Nullable Language load(@NotNull LanguageLoader loader, @NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        try {
            return loader.load(nexo, path, data);
        } catch (Exception e) {
            nexo.getLogger().error("Failed to parse language {} with {}", path, loader.getClass().getSimpleName(), e);
            return null;
        }
    }

}
