package dev.lucaargolo.nexo.api.resource.language.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public final class LangLanguageLoader implements ResourceLoader.Platform<Language, MinecraftPlatform.Versioned> {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".lang");
    private static final @NotNull Pattern FORMAT_SPECIFIER = Pattern.compile("%(\\d+\\$)?[\\d.]*[df]");

    @Override
    public @NotNull Class<MinecraftPlatform.Versioned> platform() {
        return MinecraftPlatform.Versioned.class;
    }

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".lang");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 1451;
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @NotNull Language load(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location path, byte @NotNull [] data) {
        String locale = parseLocale(path);
        String content = new String(data, StandardCharsets.UTF_8);
        if (content.startsWith("\uFEFF")) {
            content = content.substring(1);
        }
        List<String> rawLines = content.lines().toList();
        boolean parseEscapes = rawLines.stream().anyMatch(LangLanguageLoader::isParseEscapesMarker);
        List<String> lines = parseEscapes ? joinContinuations(rawLines) : rawLines;
        Map<String, String> entries = new LinkedHashMap<>();
        for (String rawLine : lines) {
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("//")) {
                continue;
            }
            int eq = rawLine.indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String key = rawLine.substring(0, eq).trim();
            String value = rawLine.substring(eq + 1);
            if (parseEscapes) {
                value = decodeEscapes(value);
            }
            value = normalizeFormat(value);
            if (!key.isEmpty()) {
                entries.put(key, value);
            }
        }
        return new Language(locale, entries, data);
    }

    private static boolean isParseEscapesMarker(@NotNull String line) {
        String trimmed = line.trim();
        return trimmed.startsWith("#") && trimmed.substring(1).trim().equals("PARSE_ESCAPES");
    }

    private static @NotNull List<String> joinContinuations(@NotNull List<@NotNull String> lines) {
        List<String> joined = new ArrayList<>(lines.size());
        StringBuilder current = null;
        for (String rawLine : lines) {
            if (current == null) {
                current = new StringBuilder(rawLine);
            } else {
                current.append(rawLine.stripLeading());
            }
            if (hasTrailingUnescapedBackslash(current)) {
                current.setLength(current.length() - 1);
                continue;
            }
            joined.add(current.toString());
            current = null;
        }
        if (current != null) {
            joined.add(current.append('\\').toString());
        }
        return joined;
    }

    private static boolean hasTrailingUnescapedBackslash(@NotNull CharSequence line) {
        int backslashes = 0;
        for (int i = line.length() - 1; i >= 0 && line.charAt(i) == '\\'; i--) {
            backslashes++;
        }
        return (backslashes & 1) == 1;
    }

    private static @NotNull String normalizeFormat(@NotNull String value) {
        return FORMAT_SPECIFIER.matcher(value).replaceAll("%$1s");
    }

    private static @NotNull String parseLocale(@NotNull Location location) {
        String path = location.path();
        int slash = path.lastIndexOf('/');
        String file = slash < 0 ? path : path.substring(slash + 1);
        if (!file.toLowerCase(Locale.ROOT).endsWith(".lang")) {
            throw new IllegalArgumentException("Language resource must be a .lang file: " + location);
        }
        String locale = file.substring(0, file.length() - ".lang".length()).toLowerCase(Locale.ROOT);
        if (!locale.matches("[a-z]{2,4}(?:_[a-z0-9]{2,6})*")) {
            throw new IllegalArgumentException("Invalid language locale in " + location);
        }
        return locale;
    }

    private static @NotNull String decodeEscapes(@NotNull String value) {
        if (value.indexOf('\\') < 0) {
            return value;
        }
        StringBuilder builder = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c != '\\' || i + 1 >= value.length()) {
                builder.append(c);
                continue;
            }
            char next = value.charAt(++i);
            switch (next) {
                case 'b' -> builder.append('\b');
                case 'f' -> builder.append('\f');
                case 'n' -> builder.append('\n');
                case 'r' -> builder.append('\r');
                case 't' -> builder.append('\t');
                case '\\' -> builder.append('\\');
                case '"' -> builder.append('"');
                case '\'' -> builder.append('\'');
                case 'u' -> {
                    if (i + 4 < value.length() && isAsciiHex(value, i + 1, i + 5)) {
                        builder.append((char) Integer.parseInt(value.substring(i + 1, i + 5), 16));
                        i += 4;
                    } else {
                        builder.append('\\').append(next);
                    }
                }
                default -> builder.append(next);
            }
        }
        return builder.toString();
    }

    private static boolean isAsciiHex(@NotNull String value, int start, int end) {
        for (int i = start; i < end; i++) {
            char c = value.charAt(i);
            if ((c < '0' || c > '9') && (c < 'a' || c > 'f') && (c < 'A' || c > 'F')) {
                return false;
            }
        }
        return true;
    }

}
