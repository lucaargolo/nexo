package dev.lucaargolo.nexo.api.resource.image;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Objects;

public final class Image {

    private final byte @NotNull [] data;

    public Image(byte @NotNull [] data) {
        this.data = Objects.requireNonNull(data, "data").clone();
    }

    public byte @NotNull [] data() {
        return data.clone();
    }

    @Override
    public boolean equals(@Nullable Object o) {
        return this == o || (o instanceof Image other && Arrays.equals(data, other.data));
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(data);
    }

    @Override
    public @NotNull String toString() {
        return "Image[bytes=" + data.length + "]";
    }

    public static @Nullable Image load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, Resource.Type.IMAGE, path);
    }

    public static @Nullable Image load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, Resource.Type.IMAGE, path, data);
    }

}
