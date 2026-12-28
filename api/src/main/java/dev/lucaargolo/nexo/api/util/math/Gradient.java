package dev.lucaargolo.nexo.api.util.math;

import dev.lucaargolo.nexo.api.util.Color;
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

    public @NotNull Color sample(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
        int size = stops.size();
        if (size == 1 || clamped <= stops.get(0).time()) {
            return stops.get(0).color();
        }
        Stop last = stops.get(size - 1);
        if (clamped >= last.time()) {
            return last.color();
        }
        for (int i = 0; i < size - 1; i++) {
            Stop a = stops.get(i);
            Stop b = stops.get(i + 1);
            if (clamped >= a.time() && clamped <= b.time()) {
                float span = b.time() - a.time();
                if (span <= 0.0F) {
                    return b.color();
                }
                float f = (clamped - a.time()) / span;
                return a.color().lerp(b.color(), f);
            }
        }
        return last.color();
    }

    public @NotNull Color sampleOklab(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
        int size = stops.size();
        if (size == 1 || clamped <= stops.get(0).time()) {
            return stops.get(0).color();
        }
        Stop last = stops.get(size - 1);
        if (clamped >= last.time()) {
            return last.color();
        }
        for (int i = 0; i < size - 1; i++) {
            Stop a = stops.get(i);
            Stop b = stops.get(i + 1);
            if (clamped >= a.time() && clamped <= b.time()) {
                float span = b.time() - a.time();
                if (span <= 0.0F) {
                    return b.color();
                }
                float f = (clamped - a.time()) / span;
                return a.color().lerpOklab(b.color(), f);
            }
        }
        return last.color();
    }

    public static @NotNull Gradient constant(@NotNull Color color) {
        return new Gradient(List.of(new Stop(0.0F, color)));
    }

    public static @NotNull Gradient between(@NotNull Color start, @NotNull Color end) {
        return new Gradient(List.of(new Stop(0.0F, start), new Stop(1.0F, end)));
    }

    public static @NotNull Gradient fadeOut(@NotNull Color color) {
        return new Gradient(List.of(new Stop(0.0F, color), new Stop(1.0F, color.withAlpha(0.0F))));
    }

    public static @NotNull Gradient fadeInOut(@NotNull Color color) {
        Color transparent = color.withAlpha(0.0F);
        return new Gradient(List.of(
                new Stop(0.0F, transparent),
                new Stop(0.2F, color),
                new Stop(0.8F, color),
                new Stop(1.0F, transparent)
        ));
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public record Stop(float time, @NotNull Color color) {

        public Stop {
            if (Float.isNaN(time) || time < 0.0F || time > 1.0F) {
                throw new IllegalArgumentException("Gradient stop time must be in [0, 1], got: " + time);
            }
            Objects.requireNonNull(color, "color");
        }

    }

    public static final class Builder {

        private final List<@NotNull Stop> stops = new ArrayList<>();

        public @NotNull Builder stop(float time, @NotNull Color color) {
            this.stops.add(new Stop(time, color));
            return this;
        }

        public @NotNull Gradient build() {
            return new Gradient(stops);
        }

    }

}
