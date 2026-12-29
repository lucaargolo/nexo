package dev.lucaargolo.nexo.api.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public sealed class Location permits Key {

    private static final @NotNull Map<String, Map<String, Location>> CACHE = new ConcurrentHashMap<>();

    private final @NotNull String namespace;
    private final @NotNull String path;

    protected Location(@NotNull String namespace, @NotNull String path) {
        this.namespace = namespace;
        this.path = path;
    }

    public @NotNull String namespace() {
        return namespace;
    }

    public @NotNull String path() {
        return path;
    }

    @Override
    public boolean equals(@Nullable Object o) {
        if (!(o instanceof Location that)) {
            return false;
        }
        return namespace.equals(that.namespace) && path.equals(that.path);
    }

    @Override
    public int hashCode() {
        int result = namespace.hashCode();
        result = 31 * result + path.hashCode();
        return result;
    }

    @Override
    public @NotNull String toString() {
        return this.namespace + ":" + this.path;
    }

    public @NotNull Location withPath(@NotNull Function<Location, String> function) {
        return Location.of(namespace, function.apply(this));
    }

    public @NotNull Location withPathPrefix(@NotNull String prefix) {
        return Location.of(namespace, prefix + path);
    }

    public @NotNull Location withPathSuffix(@NotNull String suffix) {
        return Location.of(namespace, path + suffix);
    }

    public @NotNull Location withoutExtension() {
        return withPath(l -> {
            String path = l.path();
            int dot = path.lastIndexOf('.');
            if (dot > -1) {
                path = path.substring(0, dot);
            }
            return path;
        });
    }

    public @NotNull Location resolve(@NotNull String reference) {
        String value = reference.replace('\\', '/');
        int suffix = value.indexOf('?');
        if (suffix >= 0) {
            value = value.substring(0, suffix);
        }
        suffix = value.indexOf('#');
        if (suffix >= 0) {
            value = value.substring(0, suffix);
        }
        value = URLDecoder.decode(value.replace("+", "%2B"), StandardCharsets.UTF_8);

        int colon = value.indexOf(':');
        int firstSlash = value.indexOf('/');
        if (colon > 0 && (firstSlash < 0 || colon < firstSlash)) {
            return Location.of(value.substring(0, colon), normalize(value.substring(colon + 1)));
        }
        if (value.startsWith("/")) {
            return Location.of(this.namespace, normalize(value.substring(1)));
        }
        int slash = this.path.lastIndexOf('/');
        String parent = slash < 0 ? "" : this.path.substring(0, slash + 1);
        return Location.of(this.namespace, normalize(parent + value));
    }

    public static @NotNull Location of(@NotNull String namespace, @NotNull String path) {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(path, "path");
        if (!valid(namespace, false) || !valid(path, true)) {
            throw new IllegalArgumentException("Invalid location: " + namespace + ":" + path);
        }
        return CACHE
                .computeIfAbsent(namespace, ns -> new ConcurrentHashMap<>())
                .computeIfAbsent(path, p -> new Location(namespace, path));
    }

    public static @NotNull Location parse(@NotNull String value) {
        Objects.requireNonNull(value, "value");
        int separator = value.indexOf(':');
        if (separator <= 0 || separator == value.length() - 1 || separator != value.lastIndexOf(':')) {
            throw new IllegalArgumentException("Invalid location: " + value);
        }
        return Location.of(value.substring(0, separator), value.substring(separator + 1));
    }

    public static @NotNull String normalize(@NotNull String path) {
        Deque<String> segments = new ArrayDeque<>();
        StringTokenizer tokenizer = new StringTokenizer(path, "/");
        while (tokenizer.hasMoreTokens()) {
            String segment = tokenizer.nextToken();
            if (segment.isEmpty() || segment.equals(".")) {
                continue;
            }
            if (segment.equals("..")) {
                if (segments.isEmpty()) {
                    throw new IllegalArgumentException("Resource path escapes its namespace: " + path);
                }
                segments.removeLast();
            } else {
                segments.addLast(segment);
            }
        }
        return String.join("/", segments);
    }

    static boolean valid(@NotNull String value, boolean path) {
        if (value.isEmpty()) {
            return false;
        }
        boolean segment = false;
        for (int i = 0; i < value.length(); i++) {
            char character = value.charAt(i);
            if (path && character == '/') {
                if (!segment) {
                    return false;
                }
                segment = false;
                continue;
            }
            if ((character < 'a' || character > 'z')
                    && (!path || character < 'A' || character > 'Z')
                    && (character < '0' || character > '9')
                    && character != '.' && character != '_' && character != '-'
                    && (!path || character != '+')) {
                return false;
            }
            segment = true;
        }
        return segment;
    }

}
