package dev.lucaargolo.nexo.api.resource.font;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Objects;

public final class Font {

    private final byte @NotNull [] data;
    private final int @NotNull [] supportedGlyphs;
    private final boolean trueTypeOutlines;
    private final boolean linearFiltering;

    public Font(byte @NotNull [] data, int @NotNull [] supportedGlyphs, boolean trueTypeOutlines) {
        this(data, supportedGlyphs, trueTypeOutlines, true);
    }

    public Font(byte @NotNull [] data, int @NotNull [] supportedGlyphs, boolean trueTypeOutlines, boolean linearFiltering) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(supportedGlyphs, "supportedGlyphs");
        if (data.length == 0) {
            throw new IllegalArgumentException("Font data must not be empty");
        }
        this.supportedGlyphs = Arrays.stream(supportedGlyphs)
                .filter(Character::isValidCodePoint)
                .distinct()
                .sorted()
                .toArray();
        this.data = data.clone();
        this.trueTypeOutlines = trueTypeOutlines;
        this.linearFiltering = linearFiltering;
    }

    public Font(byte @NotNull [] data, int @NotNull [] supportedGlyphs) {
        this(data, supportedGlyphs, true);
    }

    public byte @NotNull [] data() {
        return data.clone();
    }

    public int @NotNull [] supportedGlyphs() {
        return supportedGlyphs.clone();
    }

    public boolean trueTypeOutlines() {
        return trueTypeOutlines;
    }

    public boolean linearFiltering() {
        return linearFiltering;
    }

    public static @Nullable Font load(@NotNull Nexo nexo, @NotNull Location path) {
        return ResourceLoader.load(nexo, Resource.Type.FONT, path);
    }

    public static @Nullable Font load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        return ResourceLoader.load(nexo, Resource.Type.FONT, path, data);
    }

}
