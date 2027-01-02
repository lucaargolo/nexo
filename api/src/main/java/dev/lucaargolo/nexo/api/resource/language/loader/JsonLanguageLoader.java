package dev.lucaargolo.nexo.api.resource.language.loader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public final class JsonLanguageLoader implements ResourceLoader.Standalone<Language> {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");
    private static final @NotNull Pattern FORMAT_SPECIFIER = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @NotNull Language load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        String locale = parseLocale(path);
        JsonObject object;
        try {
            object = JsonParser.parseString(new String(data, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (RuntimeException exception) {
            throw new IllegalArgumentException("Invalid language resource " + path, exception);
        }

        Map<String, String> entries = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isString()) {
                throw new IllegalArgumentException("Language entry must be a string: " + entry.getKey());
            }
            entries.put(entry.getKey(), normalizeFormat(entry.getValue().getAsString()));
        }
        return new Language(locale, entries, data);
    }

    private static @NotNull String normalizeFormat(@NotNull String value) {
        return FORMAT_SPECIFIER.matcher(value).replaceAll("%$1s");
    }

    private static @NotNull String parseLocale(@NotNull Location location) {
        String path = location.path();
        int slash = path.lastIndexOf('/');
        String file = slash < 0 ? path : path.substring(slash + 1);
        if (!file.toLowerCase(Locale.ROOT).endsWith(".json")) {
            throw new IllegalArgumentException("Language resource must be a JSON file: " + location);
        }
        String locale = file.substring(0, file.length() - ".json".length()).toLowerCase(Locale.ROOT);
        if (!locale.matches("[a-z]{2,4}(?:_[a-z0-9]{2,6})*")) {
            throw new IllegalArgumentException("Invalid language locale in " + location);
        }
        return locale;
    }

}
