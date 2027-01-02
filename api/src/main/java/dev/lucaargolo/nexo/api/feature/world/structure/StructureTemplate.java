package dev.lucaargolo.nexo.api.feature.world.structure;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.random.RandomGenerator;

public final class StructureTemplate {

    private final @NotNull Vector3i size;
    private final @NotNull List<@NotNull Entry> entries;

    private StructureTemplate(@NotNull Vector3i size, @NotNull List<@NotNull Entry> entries) {
        if (size.x <= 0 || size.y <= 0 || size.z <= 0) {
            throw new IllegalArgumentException("Template size must be positive");
        }
        this.size = new Vector3i(size);
        this.entries = List.copyOf(entries);
    }

    public @NotNull Vector3i size() {
        return new Vector3i(size);
    }

    public @NotNull List<@NotNull Entry> entries() {
        return entries;
    }

    public boolean place(@NotNull WorldUnit world, @NotNull Vector3i origin, @NotNull Orientation orientation, @NotNull RandomGenerator random) {
        return place(world, origin, orientation, random, null);
    }

    public boolean place(
            @NotNull WorldUnit world,
            @NotNull Vector3i origin,
            @NotNull Orientation orientation,
            @NotNull RandomGenerator random,
            @Nullable BlockCallback callback
    ) {
        boolean placed = false;
        for (Entry entry : entries) {
            BlockUnit unit = world.nexo().units().create(entry.block());
            if (unit == null) {
                continue;
            }
            Vector3i pos = StructureBase.offset(origin, entry.x(), entry.y(), entry.z(), orientation);
            if (world.setBlock(pos, unit)) {
                placed = true;
                if (callback != null) {
                    callback.onPlaced(world, pos, unit.feature(), entry.marker(), random);
                }
            }
        }
        return placed;
    }

    public static @NotNull StructureTemplate fromLayers(
            @NotNull Map<@NotNull Character, Feature.@NotNull Identity<? extends BlockBase>> palette,
            @NotNull List<@NotNull List<@NotNull String>> layers
    ) {
        Objects.requireNonNull(palette, "palette");
        Objects.requireNonNull(layers, "layers");
        if (layers.isEmpty()) {
            throw new IllegalArgumentException("Template must have at least one layer");
        }
        int height = layers.size();
        int maxZ = 0;
        int maxX = 0;
        List<Entry> entries = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            List<String> rows = layers.get(y);
            maxZ = Math.max(maxZ, rows.size());
            for (int z = 0; z < rows.size(); z++) {
                String row = rows.get(z);
                maxX = Math.max(maxX, row.length());
                for (int x = 0; x < row.length(); x++) {
                    char symbol = row.charAt(x);
                    if (symbol == ' ' || symbol == '.') {
                        continue;
                    }
                    Feature.Identity<? extends BlockBase> block = palette.get(symbol);
                    if (block == null) {
                        throw new IllegalArgumentException("Unmapped template symbol '" + symbol + "' at (" + x + ", " + y + ", " + z + ")");
                    }
                    entries.add(new Entry(x, y, z, block, String.valueOf(symbol)));
                }
            }
        }
        return new StructureTemplate(new Vector3i(maxX, height, maxZ), entries);
    }

    public static @NotNull Builder builder(@NotNull Vector3i size) {
        return new Builder(size);
    }

    @FunctionalInterface
    public interface BlockCallback {

        void onPlaced(@NotNull WorldUnit world, @NotNull Vector3i pos, @NotNull BlockBase block, @Nullable String marker, @NotNull RandomGenerator random);

    }

    public record Entry(int x, int y, int z, @NotNull Feature.Identity<? extends BlockBase> block, @Nullable String marker) {

        public Entry {
            Objects.requireNonNull(block, "block");
        }

    }

    public static final class Builder {

        private final @NotNull Vector3i size;
        private final @NotNull List<@NotNull Entry> entries = new ArrayList<>();

        private Builder(@NotNull Vector3i size) {
            this.size = new Vector3i(Objects.requireNonNull(size, "size"));
        }

        public @NotNull Builder set(int x, int y, int z, @NotNull Feature.Identity<? extends BlockBase> block) {
            return set(x, y, z, block, null);
        }

        public @NotNull Builder set(int x, int y, int z, @NotNull Feature.Identity<? extends BlockBase> block, @Nullable String marker) {
            this.entries.add(new Entry(x, y, z, block, marker));
            return this;
        }

        public @NotNull StructureTemplate build() {
            return new StructureTemplate(size, entries);
        }

    }

}
