package dev.lucaargolo.nexo.api.util.math;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class Gradient {

    private final @NotNull List<@NotNull Stop> stops;

    private Gradient(@NotNull List<@NotNull Stop> stops) {
        if (stops.isEmpty()) {
            throw new IllegalArgumentException("Gradient must have at least one stop");
        }
        List<@NotNull Stop> sorted = new ArrayList<>(stops);
        sorted.sort(Comparator.comparingDouble(Stop::time));
        this.stops = List.copyOf(sorted);
    }

    public @NotNull List<@NotNull Stop> stops() {
        return stops;
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gradient other)) {
            return false;
        }
        return stops.equals(other.stops);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stops);
    }

    public int sample(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
        int size = stops.size();
        if (size == 1 || clamped <= stops.get(0).time()) {
            return stops.get(0).argb();
        }
        Stop last = stops.get(size - 1);
        if (clamped >= last.time()) {
            return last.argb();
        }
        for (int i = 0; i < size - 1; i++) {
            Stop a = stops.get(i);
            Stop b = stops.get(i + 1);
            if (clamped >= a.time() && clamped <= b.time()) {
                float span = b.time() - a.time();
                if (span <= 0.0F) {
                    return b.argb();
                }
                float f = (clamped - a.time()) / span;
                return lerp(a.argb(), b.argb(), f);
            }
        }
        return last.argb();
    }

    public static int lerp(int a, int b, float t) {
        float f = Math.clamp(t, 0.0F, 1.0F);
        int aa = (a >>> 24) & 0xFF;
        int ar = (a >>> 16) & 0xFF;
        int ag = (a >>> 8) & 0xFF;
        int ab = a & 0xFF;
        int ba = (b >>> 24) & 0xFF;
        int br = (b >>> 16) & 0xFF;
        int bg = (b >>> 8) & 0xFF;
        int bb = b & 0xFF;
        int ca = Math.round(aa + (ba - aa) * f);
        int cr = Math.round(ar + (br - ar) * f);
        int cg = Math.round(ag + (bg - ag) * f);
        int cb = Math.round(ab + (bb - ab) * f);
        return (ca << 24) | (cr << 16) | (cg << 8) | cb;
    }

    public static int multiply(int a, int b) {
        int aa = ((a >>> 24) & 0xFF) * ((b >>> 24) & 0xFF) / 255;
        int ar = ((a >>> 16) & 0xFF) * ((b >>> 16) & 0xFF) / 255;
        int ag = ((a >>> 8) & 0xFF) * ((b >>> 8) & 0xFF) / 255;
        int ab = (a & 0xFF) * (b & 0xFF) / 255;
        return (aa << 24) | (ar << 16) | (ag << 8) | ab;
    }

    public static @NotNull Gradient constant(int argb) {
        return new Gradient(List.of(new Stop(0.0F, argb)));
    }

    public static @NotNull Gradient between(int startArgb, int endArgb) {
        return new Gradient(List.of(new Stop(0.0F, startArgb), new Stop(1.0F, endArgb)));
    }

    public static @NotNull Gradient fadeOut(int argb) {
        return new Gradient(List.of(new Stop(0.0F, argb), new Stop(1.0F, argb & 0x00FFFFFF)));
    }

    public static @NotNull Gradient fadeInOut(int argb) {
        int transparent = argb & 0x00FFFFFF;
        return new Gradient(List.of(
                new Stop(0.0F, transparent),
                new Stop(0.2F, argb),
                new Stop(0.8F, argb),
                new Stop(1.0F, transparent)
        ));
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public record Stop(float time, int argb) {

        public Stop {
            if (Float.isNaN(time) || time < 0.0F || time > 1.0F) {
                throw new IllegalArgumentException("Gradient stop time must be in [0, 1], got: " + time);
            }
        }

    }

    public static final class Builder {

        private final List<@NotNull Stop> stops = new ArrayList<>();

        public @NotNull Builder stop(float time, int argb) {
            this.stops.add(new Stop(time, argb));
            return this;
        }

        public @NotNull Gradient build() {
            return new Gradient(stops);
        }

    }

}
