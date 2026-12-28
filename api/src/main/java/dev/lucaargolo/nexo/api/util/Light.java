package dev.lucaargolo.nexo.api.util;

import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.Objects;

public record Light(
        @NotNull Color color,
        float intensity,
        float radius,
        @NotNull FloatCurve falloff,
        @Nullable Cone cone,
        @Nullable Area area,
        boolean shadows
) {

    private static final @NotNull FloatCurve CONSTANT_FALLOFF = FloatCurve.constant(1.0F);
    private static final @NotNull FloatCurve LINEAR_FALLOFF = FloatCurve.linear(1.0F, 0.0F);
    private static final @NotNull FloatCurve EASE_FALLOFF = FloatCurve.ease(1.0F, 0.0F);

    public static final @NotNull Light NONE = new Light(Color.BLACK, 0.0F, 0.0F, LINEAR_FALLOFF, null, null, false);

    public Light {
        color = Objects.requireNonNull(color, "color").opaque();
        if (Float.isNaN(intensity) || intensity < 0.0F) {
            throw new IllegalArgumentException("Light intensity must be non-negative: " + intensity);
        }
        if (Float.isNaN(radius) || radius < 0.0F) {
            throw new IllegalArgumentException("Light radius must be non-negative: " + radius);
        }
        intensity = normalizeZero(intensity);
        radius = normalizeZero(radius);
        Objects.requireNonNull(falloff, "falloff");
    }

    public boolean isEmpty() {
        return this.intensity <= 0.0F || this.radius <= 0.0F || isDark(this.color);
    }

    public @NotNull Light withColor(@NotNull Color color) {
        return new Light(color, this.intensity, this.radius, this.falloff, this.cone, this.area, this.shadows);
    }

    public @NotNull Light withIntensity(float intensity) {
        return new Light(this.color, intensity, this.radius, this.falloff, this.cone, this.area, this.shadows);
    }

    public @NotNull Light withRadius(float radius) {
        return new Light(this.color, this.intensity, radius, this.falloff, this.cone, this.area, this.shadows);
    }

    public @NotNull Light withFalloff(@NotNull FloatCurve falloff) {
        return new Light(this.color, this.intensity, this.radius, falloff, this.cone, this.area, this.shadows);
    }

    public @NotNull Light withCone(@Nullable Cone cone) {
        return new Light(this.color, this.intensity, this.radius, this.falloff, cone, this.area, this.shadows);
    }

    public @NotNull Light withArea(@Nullable Area area) {
        return new Light(this.color, this.intensity, this.radius, this.falloff, this.cone, area, this.shadows);
    }

    public @NotNull Light withShadows(boolean shadows) {
        return new Light(this.color, this.intensity, this.radius, this.falloff, this.cone, this.area, shadows);
    }

    public static @NotNull Light simple(float intensity) {
        return simple(Color.WHITE, intensity);
    }

    public static @NotNull Light simple(@NotNull Color color, float intensity) {
        if (intensity <= 0.0F || isDark(color)) {
            return NONE;
        }
        return new Light(color, intensity, intensity * 15.0F, LINEAR_FALLOFF, null, null, true);
    }

    public static @NotNull Light minecraft(int level) {
        int clamped = Math.clamp(level, 0, 15);
        if (clamped == 0) {
            return NONE;
        }
        return simple(clamped / 15.0F);
    }

    public static @NotNull Light point(@NotNull Color color, float intensity, float radius, @NotNull FloatCurve falloff) {
        if (intensity <= 0.0F || radius <= 0.0F || isDark(color)) {
            return NONE;
        }
        return new Light(color, intensity, radius, falloff, null, null, true);
    }

    public static @NotNull Light spot(
            @NotNull Color color,
            float intensity,
            float radius,
            @NotNull Vector3fc direction,
            float innerAngle,
            float outerAngle
    ) {
        if (intensity <= 0.0F || radius <= 0.0F || isDark(color)) {
            return NONE;
        }
        Cone cone = new Cone(direction.x(), direction.y(), direction.z(), innerAngle, outerAngle);
        return new Light(color, intensity, radius, EASE_FALLOFF, cone, null, true);
    }

    public static @NotNull Light area(
            @NotNull Color color,
            float intensity,
            float radius,
            float width,
            float height,
            float depth
    ) {
        if (intensity <= 0.0F || radius <= 0.0F || isDark(color)) {
            return NONE;
        }
        Area area = new Area(width, height, depth);
        return new Light(color, intensity, radius, EASE_FALLOFF, null, area, true);
    }

    public static @NotNull Light directional(@NotNull Color color, float intensity, @NotNull Vector3fc direction) {
        if (intensity <= 0.0F || isDark(color)) {
            return NONE;
        }
        Cone cone = new Cone(direction.x(), direction.y(), direction.z(), (float) Math.PI, (float) Math.PI);
        return new Light(color, intensity, Float.POSITIVE_INFINITY, CONSTANT_FALLOFF, cone, null, true);
    }

    private static boolean isDark(@NotNull Color color) {
        return color.r() <= 0.0F && color.g() <= 0.0F && color.b() <= 0.0F;
    }

    private static float normalizeZero(float value) {
        return value == 0.0F ? 0.0F : value;
    }

    public record Cone(float dirX, float dirY, float dirZ, float innerAngle, float outerAngle) {

        public Cone {
            if (!Float.isFinite(dirX) || !Float.isFinite(dirY) || !Float.isFinite(dirZ)) {
                throw new IllegalArgumentException("Light cone direction must be finite");
            }
            float length = (float) Math.sqrt((double) dirX * dirX + (double) dirY * dirY + (double) dirZ * dirZ);
            if (length <= 0.0F) {
                throw new IllegalArgumentException("Light cone direction must be non-zero");
            }
            dirX = normalizeZero(dirX / length);
            dirY = normalizeZero(dirY / length);
            dirZ = normalizeZero(dirZ / length);
            if (!Float.isFinite(innerAngle) || !Float.isFinite(outerAngle)
                    || innerAngle < 0.0F || outerAngle < innerAngle || outerAngle > (float) Math.PI + 1.0e-5F) {
                throw new IllegalArgumentException(
                        "Invalid light cone angles: inner=" + innerAngle + ", outer=" + outerAngle
                );
            }
            innerAngle = normalizeZero(innerAngle);
            outerAngle = normalizeZero(Math.min(outerAngle, (float) Math.PI));
        }

        public @NotNull Vector3f direction() {
            return new Vector3f(this.dirX, this.dirY, this.dirZ);
        }

    }

    public record Area(float width, float height, float depth) {

        public Area {
            if (!Float.isFinite(width) || !Float.isFinite(height) || !Float.isFinite(depth)
                    || width < 0.0F || height < 0.0F || depth < 0.0F) {
                throw new IllegalArgumentException(
                        "Light area dimensions must be finite and non-negative: (" + width + ", " + height + ", " + depth + ")"
                );
            }
            width = normalizeZero(width);
            height = normalizeZero(height);
            depth = normalizeZero(depth);
        }

    }

}
