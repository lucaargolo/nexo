package dev.lucaargolo.nexo.api.resource.image;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.ImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.JpegImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.PngImageLoader;
import dev.lucaargolo.nexo.api.resource.image.loader.WebpImageLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public final class Image {

    private static final @NotNull List<@NotNull ImageLoader> LOADERS = new CopyOnWriteArrayList<>();

    static {
        registerLoader(new PngImageLoader());
        registerLoader(new JpegImageLoader());
        registerLoader(new WebpImageLoader());
    }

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
        return ResourceLoader.load(nexo, path, "textures/", "image", LOADERS);
    }

    public static @Nullable Image load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, path, data, "image", LOADERS, false);
    }

    public static void registerLoader(@NotNull ImageLoader loader) {
        LOADERS.add(Objects.requireNonNull(loader, "loader"));
    }

}
