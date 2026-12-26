package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.random.RandomGenerator;

public final class DoubleRange implements Range<Double> {

    private final double min;
    private final double max;
    private final @Nullable DoubleCurve minCurve;
    private final @Nullable DoubleCurve maxCurve;

    private DoubleRange(double min, double max, @Nullable DoubleCurve minCurve, @Nullable DoubleCurve maxCurve) {
        this.min = min;
        this.max = max;
        this.minCurve = minCurve;
        this.maxCurve = maxCurve;
    }

    public double min() {
        return min;
    }

    public double max() {
        return max;
    }

    @Override
    public @Nullable DoubleCurve minCurve() {
        return minCurve;
    }

    @Override
    public @Nullable DoubleCurve maxCurve() {
        return maxCurve;
    }

    @Override
    public @NotNull Double minimum() {
        return min;
    }

    @Override
    public @NotNull Double maximum() {
        return max;
    }

    @Override
    public @NotNull Double evaluate(double t, double random01) {
        return sample(t, random01);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleRange other)) {
            return false;
        }
        return Double.compare(min, other.min) == 0
                && Double.compare(max, other.max) == 0
                && Objects.equals(minCurve, other.minCurve)
                && Objects.equals(maxCurve, other.maxCurve);
    }

    @Override
    public int hashCode() {
        return Objects.hash(min, max, minCurve, maxCurve);
    }

    public double sample(double t, double random01) {
        double r = Math.clamp(random01, 0.0, 1.0);
        if (minCurve != null && maxCurve != null) {
            double a = minCurve.sample(t);
            double b = maxCurve.sample(t);
            return a + (b - a) * r;
        }
        if (minCurve != null) {
            return minCurve.sample(t);
        }
        return min + (max - min) * r;
    }

    public double sample(@NotNull RandomGenerator random) {
        return sample(0.0, random.nextDouble());
    }

    public double sample(double t, @NotNull RandomGenerator random) {
        return sample(t, random.nextDouble());
    }

    public static @NotNull DoubleRange constant(double value) {
        return new DoubleRange(value, value, null, null);
    }

    public static @NotNull DoubleRange between(double min, double max) {
        return new DoubleRange(Math.min(min, max), Math.max(min, max), null, null);
    }

    public static @NotNull DoubleRange curve(@NotNull DoubleCurve curve) {
        Objects.requireNonNull(curve, "curve");
        return new DoubleRange(0.0, 0.0, curve, null);
    }

    public static @NotNull DoubleRange betweenCurves(@NotNull DoubleCurve minCurve, @NotNull DoubleCurve maxCurve) {
        Objects.requireNonNull(minCurve, "minCurve");
        Objects.requireNonNull(maxCurve, "maxCurve");
        return new DoubleRange(0.0, 0.0, minCurve, maxCurve);
    }

}
