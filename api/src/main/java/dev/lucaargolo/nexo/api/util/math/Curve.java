package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;

public sealed interface Curve<T extends Number> permits FloatCurve, DoubleCurve {

    boolean smooth();

    @NotNull T evaluate(double t);

    static @NotNull FloatCurve constant(float value) {
        return FloatCurve.constant(value);
    }

    static @NotNull DoubleCurve constant(double value) {
        return DoubleCurve.constant(value);
    }

    static @NotNull FloatCurve linear(float start, float end) {
        return FloatCurve.linear(start, end);
    }

    static @NotNull DoubleCurve linear(double start, double end) {
        return DoubleCurve.linear(start, end);
    }

    static @NotNull FloatCurve ease(float start, float end) {
        return FloatCurve.ease(start, end);
    }

    static @NotNull DoubleCurve ease(double start, double end) {
        return DoubleCurve.ease(start, end);
    }

    static @NotNull FloatCurve bell(float peak) {
        return FloatCurve.bell(peak);
    }

    static @NotNull DoubleCurve bell(double peak) {
        return DoubleCurve.bell(peak);
    }

}
