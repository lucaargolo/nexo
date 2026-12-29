package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.util.math.Gradient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class Palette implements Iterable<@NotNull Color> {

    private final @NotNull List<@NotNull Color> colors;

    private Palette(@NotNull List<@NotNull Color> colors) {
        if (colors.isEmpty()) {
            throw new IllegalArgumentException("Palette must contain at least one color");
        }
        this.colors = List.copyOf(colors);
    }

    public @NotNull List<@NotNull Color> colors() {
        return this.colors;
    }

    @Override
    public @NotNull Iterator<@NotNull Color> iterator() {
        return this.colors.iterator();
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Palette other)) {
            return false;
        }
        return this.colors.equals(other.colors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.colors);
    }

    @Override
    public @NotNull String toString() {
        return "Palette" + this.colors;
    }

    public int size() {
        return this.colors.size();
    }

    public @NotNull Color get(int index) {
        return this.colors.get(index);
    }

    public @NotNull Color nearest(@NotNull Color target) {
        Color best = this.colors.getFirst();
        float bestDistance = target.distanceOklab(best);
        for (int i = 1; i < this.colors.size(); i++) {
            Color candidate = this.colors.get(i);
            float distance = target.distanceOklab(candidate);
            if (distance < bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }

    public @NotNull Color sample(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
        int size = this.colors.size();
        if (size == 1 || clamped <= 0.0F) {
            return this.colors.getFirst();
        }
        if (clamped >= 1.0F) {
            return this.colors.getLast();
        }
        float scaled = clamped * (size - 1);
        int index = (int) scaled;
        float frac = scaled - index;
        return this.colors.get(index).lerp(this.colors.get(index + 1), frac);
    }

    public @NotNull Color sampleOklab(float t) {
        float clamped = Math.clamp(t, 0.0F, 1.0F);
        int size = this.colors.size();
        if (size == 1 || clamped <= 0.0F) {
            return this.colors.getFirst();
        }
        if (clamped >= 1.0F) {
            return this.colors.getLast();
        }
        float scaled = clamped * (size - 1);
        int index = (int) scaled;
        float frac = scaled - index;
        return this.colors.get(index).lerpOklab(this.colors.get(index + 1), frac);
    }

    public @NotNull Gradient toGradient() {
        Gradient.Builder builder = Gradient.builder();
        int size = this.colors.size();
        if (size == 1) {
            return Gradient.constant(this.colors.getFirst());
        }
        for (int i = 0; i < size; i++) {
            builder.stop((float) i / (size - 1), this.colors.get(i));
        }
        return builder.build();
    }

    public static @NotNull Palette of(@NotNull Color... colors) {
        return new Palette(List.of(colors));
    }

    public static @NotNull Palette of(@NotNull List<@NotNull Color> colors) {
        return new Palette(colors);
    }

    public static @NotNull Palette fromGradient(@NotNull Gradient gradient, int steps) {
        if (steps < 1) {
            throw new IllegalArgumentException("Palette steps must be at least 1, got: " + steps);
        }
        if (steps == 1) {
            return new Palette(List.of(gradient.sample(0.0F)));
        }
        List<@NotNull Color> list = new ArrayList<>(steps);
        for (int i = 0; i < steps; i++) {
            list.add(gradient.sample((float) i / (steps - 1)));
        }
        return new Palette(list);
    }

    public static @NotNull Palette ramp(@NotNull Color base, int steps) {
        if (steps < 2) {
            throw new IllegalArgumentException("Ramp steps must be at least 2, got: " + steps);
        }
        Color.Oklch lch = base.toOklch();
        List<@NotNull Color> list = new ArrayList<>(steps);
        for (int i = 0; i < steps; i++) {
            float l = 0.15F + 0.75F * ((float) i / (steps - 1));
            list.add(Color.ofOklch(l, lch.c(), lch.h(), lch.alpha()));
        }
        return new Palette(list);
    }

    public static @NotNull Palette complementary(@NotNull Color base) {
        Color.Oklch lch = base.toOklch();
        return of(base, Color.ofOklch(lch.l(), lch.c(), (lch.h() + 180.0F) % 360.0F, lch.alpha()));
    }

    public static @NotNull Palette triadic(@NotNull Color base) {
        Color.Oklch lch = base.toOklch();
        return of(
                base,
                Color.ofOklch(lch.l(), lch.c(), (lch.h() + 120.0F) % 360.0F, lch.alpha()),
                Color.ofOklch(lch.l(), lch.c(), (lch.h() + 240.0F) % 360.0F, lch.alpha())
        );
    }

    public static @NotNull Palette analogous(@NotNull Color base, float angleDegrees) {
        Color.Oklch lch = base.toOklch();
        return of(
                Color.ofOklch(lch.l(), lch.c(), ((lch.h() - angleDegrees) % 360.0F + 360.0F) % 360.0F, lch.alpha()),
                base,
                Color.ofOklch(lch.l(), lch.c(), ((lch.h() + angleDegrees) % 360.0F + 360.0F) % 360.0F, lch.alpha())
        );
    }

}
