package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class FloatCurve implements Curve<Float> {

    private final @NotNull List<@NotNull Key> keys;
    private final boolean smooth;

    private FloatCurve(@NotNull List<@NotNull Key> keys, boolean smooth) {
        if (keys.isEmpty()) {
            throw new IllegalArgumentException("FloatCurve must have at least one key");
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
    public @NotNull Float evaluate(double t) {
        return sample((float) t);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatCurve other)) {
            return false;
        }
        return smooth == other.smooth && keys.equals(other.keys);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keys, smooth);
    }

    public float sample(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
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
                float span = b.time() - a.time();
                if (span <= 0.0F) {
                    return b.value();
                }
                float local = (clamped - a.time()) / span;
                if (smooth) {
                    local = local * local * (3.0F - 2.0F * local);
                }
                return a.value() + (b.value() - a.value()) * local;
            }
        }
        return last.value();
    }

    public static @NotNull FloatCurve constant(float value) {
        return new FloatCurve(List.of(new Key(0.0F, value)), false);
    }

    public static @NotNull FloatCurve linear(float start, float end) {
        return new FloatCurve(List.of(new Key(0.0F, start), new Key(1.0F, end)), false);
    }

    public static @NotNull FloatCurve ease(float start, float end) {
        return new FloatCurve(List.of(new Key(0.0F, start), new Key(1.0F, end)), true);
    }

    public static @NotNull FloatCurve bell(float peak) {
        return new FloatCurve(List.of(new Key(0.0F, 0.0F), new Key(0.5F, peak), new Key(1.0F, 0.0F)), true);
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public record Key(float time, float value) {

        public Key {
            if (Float.isNaN(time) || time < 0.0F || time > 1.0F) {
                throw new IllegalArgumentException("Curve key time must be in [0, 1], got: " + time);
            }
            if (Float.isNaN(value) || Float.isInfinite(value)) {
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

        public @NotNull Builder key(float time, float value) {
            this.keys.add(new Key(time, value));
            return this;
        }

        public @NotNull FloatCurve build() {
            return new FloatCurve(keys, smooth);
        }

    }

}
