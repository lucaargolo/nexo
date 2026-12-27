package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Shape {

    private static final double EPSILON = 1.0e-7;

    public static final @NotNull Shape EMPTY = new Shape(List.of());
    public static final @NotNull Shape FULL = new Shape(List.of(new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)));

    private final @NotNull List<@NotNull Box> boxes;

    private Shape(@NotNull List<@NotNull Box> boxes) {
        this.boxes = List.copyOf(boxes);
    }

    public @NotNull List<@NotNull Box> boxes() {
        return this.boxes;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shape other)) {
            return false;
        }
        return this.boxes.equals(other.boxes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.boxes);
    }

    @Override
    public @NotNull String toString() {
        return "Shape" + this.boxes;
    }

    public boolean isEmpty() {
        return this.boxes.isEmpty();
    }

    public boolean isFull() {
        if (this.boxes.size() != 1) {
            return false;
        }
        Box box = this.boxes.getFirst();
        return Math.abs(box.minX()) <= EPSILON
                && Math.abs(box.minY()) <= EPSILON
                && Math.abs(box.minZ()) <= EPSILON
                && Math.abs(box.maxX() - 1.0) <= EPSILON
                && Math.abs(box.maxY() - 1.0) <= EPSILON
                && Math.abs(box.maxZ() - 1.0) <= EPSILON;
    }

    public @NotNull Shape union(@NotNull Shape other) {
        if (this.isEmpty()) {
            return other;
        }
        if (other.isEmpty()) {
            return this;
        }
        List<@NotNull Box> combined = new ArrayList<>(this.boxes.size() + other.boxes.size());
        combined.addAll(this.boxes);
        combined.addAll(other.boxes);
        return new Shape(combined);
    }

    public @NotNull Shape offset(double x, double y, double z) {
        if (this.isEmpty() || (x == 0.0 && y == 0.0 && z == 0.0)) {
            return this;
        }
        List<@NotNull Box> shifted = new ArrayList<>(this.boxes.size());
        for (Box box : this.boxes) {
            shifted.add(box.offset(x, y, z));
        }
        return new Shape(shifted);
    }

    public static @NotNull Shape box(
            double minX,
            double minY,
            double minZ,
            double maxX,
            double maxY,
            double maxZ
    ) {
        Box box = new Box(minX, minY, minZ, maxX, maxY, maxZ);
        if (box.isEmpty()) {
            return EMPTY;
        }
        return new Shape(List.of(box));
    }

    public static @NotNull Shape box(
            double minX,
            double minY,
            double minZ,
            double maxX,
            double maxY,
            double maxZ,
            double scale
    ) {
        if (scale <= 0.0 || !Double.isFinite(scale)) {
            throw new IllegalArgumentException("Scale must be positive and finite: " + scale);
        }
        return box(minX / scale, minY / scale, minZ / scale, maxX / scale, maxY / scale, maxZ / scale);
    }

    public static @NotNull Shape of(@NotNull Box @NotNull ... boxes) {
        return of(List.of(boxes));
    }

    public static @NotNull Shape of(@NotNull List<@NotNull Box> boxes) {
        if (boxes.isEmpty()) {
            return EMPTY;
        }
        List<@NotNull Box> nonEmpty = new ArrayList<>(boxes.size());
        for (Box box : boxes) {
            if (!box.isEmpty()) {
                nonEmpty.add(box);
            }
        }
        return nonEmpty.isEmpty() ? EMPTY : new Shape(nonEmpty);
    }

    public static @NotNull Shape union(@NotNull Shape @NotNull ... shapes) {
        Shape result = EMPTY;
        for (Shape shape : shapes) {
            result = result.union(shape);
        }
        return result;
    }

}
