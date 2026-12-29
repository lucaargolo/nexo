package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class DoubleCurve implements Curve<Double> {

    private final @NotNull List<@NotNull Key> keys;
    private final boolean smooth;

    private DoubleCurve(@NotNull List<@NotNull Key> keys, boolean smooth) {
        if (keys.isEmpty()) {
            throw new IllegalArgumentException("DoubleCurve must have at least one key");
        }
        List<@NotNull Key> sorted = new ArrayList<>(keys);
        sorted.sort(Comparator.comparingDouble(Key::time));
        this.keys = List.copyOf(sorted);
        this.smooth = smooth;
    }

    public @NotNull List<@NotNull Key> keys() {
        return keys;
    }

    @Override
    public boolean smooth() {
        return smooth;
    }

    @Override
    public @NotNull Double evaluate(double t) {
        return sample(t);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleCurve other)) {
            return false;
        }
        return smooth == other.smooth && keys.equals(other.keys);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keys, smooth);
    }

    public double sample(double t) {
        double clamped = Math.clamp(t, 0.0, 1.0);
        int size = keys.size();
        if (size == 1 || clamped <= keys.getFirst().time()) {
            return keys.getFirst().value();
        }
        Key last = keys.getLast();
        if (clamped >= last.time()) {
            return last.value();
        }
        for (int i = 0; i < size - 1; i++) {
            Key a = keys.get(i);
            Key b = keys.get(i + 1);
            if (clamped >= a.time() && clamped <= b.time()) {
                double span = b.time() - a.time();
                if (span <= 0.0) {
                    return b.value();
                }
                double local = (clamped - a.time()) / span;
                if (smooth) {
                    local = local * local * (3.0 - 2.0 * local);
                }
                return a.value() + (b.value() - a.value()) * local;
            }
        }
        return last.value();
    }

    public static @NotNull DoubleCurve constant(double value) {
        return new DoubleCurve(List.of(new Key(0.0, value)), false);
    }

    public static @NotNull DoubleCurve linear(double start, double end) {
        return new DoubleCurve(List.of(new Key(0.0, start), new Key(1.0, end)), false);
    }

    public static @NotNull DoubleCurve ease(double start, double end) {
        return new DoubleCurve(List.of(new Key(0.0, start), new Key(1.0, end)), true);
    }

    public static @NotNull DoubleCurve bell(double peak) {
        return new DoubleCurve(List.of(new Key(0.0, 0.0), new Key(0.5, peak), new Key(1.0, 0.0)), true);
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public record Key(double time, double value) {

        public Key {
            if (Double.isNaN(time) || time < 0.0 || time > 1.0) {
                throw new IllegalArgumentException("Curve key time must be in [0, 1], got: " + time);
            }
            if (Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Curve key value must be finite, got: " + value);
            }
        }

    }

    public static final class Builder {

        private final List<@NotNull Key> keys = new ArrayList<>();
        private boolean smooth = false;

        public @NotNull Builder smooth(boolean smooth) {
            this.smooth = smooth;
            return this;
        }

        public @NotNull Builder key(double time, double value) {
            this.keys.add(new Key(time, value));
            return this;
        }

        public @NotNull DoubleCurve build() {
            return new DoubleCurve(keys, smooth);
        }

    }

}
