package dev.lucaargolo.nexo.api.resource.image;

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

}
