package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.random.RandomGenerator;

public final class FloatRange implements Range<Float> {

    private final float min;
    private final float max;
    private final @Nullable FloatCurve minCurve;
    private final @Nullable FloatCurve maxCurve;

    private FloatRange(float min, float max, @Nullable FloatCurve minCurve, @Nullable FloatCurve maxCurve) {
        this.min = min;
        this.max = max;
        this.minCurve = minCurve;
        this.maxCurve = maxCurve;
    }

    public float min() {
        return min;
    }

    public float max() {
        return max;
    }

    @Override
    public @NotNull Float minimum() {
        return min;
    }

    @Override
    public @NotNull Float maximum() {
        return max;
    }

    @Override
    public @Nullable FloatCurve minCurve() {
        return minCurve;
    }

    @Override
    public @Nullable FloatCurve maxCurve() {
        return maxCurve;
    }

    @Override
    public @NotNull Float evaluate(double t, double random01) {
        return sample((float) t, (float) random01);
    }

    public float sample(float t, float random01) {
        float r = Math.clamp(random01, 0.0F, 1.0F);
        if (minCurve != null && maxCurve != null) {
            float a = minCurve.sample(t);
            float b = maxCurve.sample(t);
            return a + (b - a) * r;
        }
        if (minCurve != null) {
            return minCurve.sample(t);
        }
        return min + (max - min) * r;
    }

    public float sample(@NotNull RandomGenerator random) {
        return sample(0.0F, random.nextFloat());
    }

    public float sample(float t, @NotNull RandomGenerator random) {
        return sample(t, random.nextFloat());
    }

    public static @NotNull FloatRange constant(float value) {
        return new FloatRange(value, value, null, null);
    }

    public static @NotNull FloatRange between(float min, float max) {
        return new FloatRange(Math.min(min, max), Math.max(min, max), null, null);
    }

    public static @NotNull FloatRange curve(@NotNull FloatCurve curve) {
        Objects.requireNonNull(curve, "curve");
        return new FloatRange(0.0F, 0.0F, curve, null);
    }

    public static @NotNull FloatRange betweenCurves(@NotNull FloatCurve minCurve, @NotNull FloatCurve maxCurve) {
        Objects.requireNonNull(minCurve, "minCurve");
        Objects.requireNonNull(maxCurve, "maxCurve");
        return new FloatRange(0.0F, 0.0F, minCurve, maxCurve);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatRange other)) {
            return false;
        }
        return Float.compare(min, other.min) == 0
                && Float.compare(max, other.max) == 0
                && Objects.equals(minCurve, other.minCurve)
                && Objects.equals(maxCurve, other.maxCurve);
    }

    @Override
    public int hashCode() {
        return Objects.hash(min, max, minCurve, maxCurve);
    }

}
