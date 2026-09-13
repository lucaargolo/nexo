package dev.lucaargolo.nexo.api.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class Location {

    @NotNull
    private static final Map<String, Map<String, Location>> CACHE = new ConcurrentHashMap<>();

    @NotNull
    private final String namespace;
    @NotNull
    private final String path;

    private Location(@NotNull String namespace, @NotNull String path) {
        this.namespace = namespace;
        this.path = path;
    }

    public @NotNull String namespace() {
        return namespace;
    }

    public @NotNull String path() {
        return path;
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

    @Override
    public boolean equals(@Nullable Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Location that = (Location) o;
        return namespace.equals(that.namespace) && path.equals(that.path);
    }

    @Override
    public int hashCode() {
        int result = namespace.hashCode();
        result = 31 * result + path.hashCode();
        return result;
    }

    public static @NotNull Location of(@NotNull String namespace, @NotNull String path) {
        Objects.requireNonNull(namespace, "namespace");
        Objects.requireNonNull(path, "path");
        if (!valid(namespace, false) || !valid(path, true)) {
            throw invalid(namespace + ":" + path);
        }
        return CACHE
                .computeIfAbsent(namespace, ns -> new ConcurrentHashMap<>())
                .computeIfAbsent(path, p -> new Location(namespace, path));
    }

    public static @NotNull Location parse(@NotNull String value) {
        Objects.requireNonNull(value, "value");
        int separator = value.indexOf(':');
        if (separator <= 0 || separator == value.length() - 1 || separator != value.lastIndexOf(':')) {
            throw invalid(value);
        }
        return Location.of(value.substring(0, separator), value.substring(separator + 1));
    }

    private static boolean valid(@NotNull String value, boolean path) {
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

    private static @NotNull IllegalArgumentException invalid(@NotNull String value) {
        return new IllegalArgumentException("Invalid location: " + value);
    }

    @Override
    public @NotNull String toString() {
        return this.namespace + ":" + this.path;
    }

}
