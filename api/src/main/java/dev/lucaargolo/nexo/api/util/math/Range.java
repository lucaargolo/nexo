package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.random.RandomGenerator;

public sealed interface Range<T extends Number> permits FloatRange, DoubleRange {

    @NotNull T minimum();

    @NotNull T maximum();

    @Nullable Curve<T> minCurve();

    @Nullable Curve<T> maxCurve();

    @NotNull T evaluate(double t, double random01);

    default @NotNull T evaluate(@NotNull RandomGenerator random) {
        return evaluate(0.0, random.nextDouble());
    }

    default @NotNull T evaluate(double t, @NotNull RandomGenerator random) {
        return evaluate(t, random.nextDouble());
    }

    static @NotNull FloatRange constant(float value) {
        return FloatRange.constant(value);
    }

    static @NotNull DoubleRange constant(double value) {
        return DoubleRange.constant(value);
    }

    static @NotNull FloatRange between(float min, float max) {
        return FloatRange.between(min, max);
    }

    static @NotNull DoubleRange between(double min, double max) {
        return DoubleRange.between(min, max);
    }

    static @NotNull FloatRange curve(@NotNull FloatCurve curve) {
        return FloatRange.curve(curve);
    }

    static @NotNull DoubleRange curve(@NotNull DoubleCurve curve) {
        return DoubleRange.curve(curve);
    }

    static @NotNull FloatRange betweenCurves(@NotNull FloatCurve minCurve, @NotNull FloatCurve maxCurve) {
        return FloatRange.betweenCurves(minCurve, maxCurve);
    }

    static @NotNull DoubleRange betweenCurves(@NotNull DoubleCurve minCurve, @NotNull DoubleCurve maxCurve) {
        return DoubleRange.betweenCurves(minCurve, maxCurve);
    }

}
