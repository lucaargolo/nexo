package dev.lucaargolo.nexo.api.feature.particle;

import dev.lucaargolo.nexo.api.feature.DataInitializer;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.RendererProvider;
import dev.lucaargolo.nexo.api.feature.TickerProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.util.math.FloatRange;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public abstract class ParticleBase extends Feature<ParticleBase, ParticleUnit> implements DataInitializer, RendererProvider<Graphics3D, ParticleUnit>, TickerProvider<ParticleUnit> {

    private static final @NotNull FloatRange DEFAULT_LIFETIME = FloatRange.constant(20.0F);
    private static final @NotNull FloatRange DEFAULT_SPEED = FloatRange.constant(0.0F);
    private static final @NotNull FloatRange DEFAULT_SIZE = FloatRange.constant(0.2F);
    private static final @NotNull FloatRange DEFAULT_ZERO = FloatRange.constant(0.0F);
    private static final @NotNull Gradient DEFAULT_COLOR = Gradient.constant(Color.WHITE);

    public ParticleBase() {

    }

    public ParticleBase(@NotNull Supplier<Role> role) {
        super(role);
    }

    @Override
    public final @NotNull Type<ParticleBase, ParticleUnit> type() {
        return Type.PARTICLE;
    }

    @Override
    public @Nullable Renderer<Graphics3D, ParticleUnit> renderer() {
        return null;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

    public @NotNull FloatRange lifetime() {
        return DEFAULT_LIFETIME;
    }

    public @NotNull FloatRange speed() {
        return DEFAULT_SPEED;
    }

    public @NotNull FloatRange size() {
        return DEFAULT_SIZE;
    }

    public @NotNull Gradient startColor() {
        return DEFAULT_COLOR;
    }

    public @NotNull FloatRange startRotation() {
        return DEFAULT_ZERO;
    }

    public @NotNull FloatRange angularVelocity() {
        return DEFAULT_ZERO;
    }

    public float gravity() {
        return 0.0F;
    }

    public float drag() {
        return 0.0F;
    }

    public @Nullable Vector3f velocityOverLifetime() {
        return null;
    }

    public @Nullable Vector3f forceOverLifetime() {
        return null;
    }

    public @Nullable Vector3f orbitalVelocity() {
        return null;
    }

    public float radialVelocity() {
        return 0.0F;
    }

    public @Nullable FloatCurve sizeOverLifetime() {
        return null;
    }

    public @Nullable Gradient colorOverLifetime() {
        return null;
    }

    public @Nullable FloatCurve rotationOverLifetime() {
        return null;
    }

    public @NotNull Billboard billboard() {
        return Billboard.CAMERA;
    }

    public float stretchedSpeedScale() {
        return 1.0F;
    }

    public float stretchedLengthScale() {
        return 1.0F;
    }

    public boolean emissive() {
        return false;
    }

    public @Nullable Material<?> material() {
        return null;
    }

    public @Nullable SpriteSheet spriteSheet() {
        return null;
    }

    public @Nullable Noise noise() {
        return null;
    }

    public @Nullable Collision collision() {
        return null;
    }

    public @Nullable Trail trail() {
        return null;
    }

    public @NotNull List<@NotNull SubEmitter> subEmitters() {
        return List.of();
    }

    public @NotNull SortMode sortMode() {
        return SortMode.NONE;
    }

    public @NotNull Space simulationSpace() {
        return Space.WORLD;
    }

    public enum Billboard {
        CAMERA,
        AXIS_X,
        AXIS_Y,
        AXIS_Z,
        VELOCITY,
        WORLD
    }

    public enum Space {
        WORLD,
        LOCAL
    }

    public enum SortMode {
        NONE,
        OLDEST_FIRST,
        YOUNGEST_FIRST,
        DISTANCE
    }

    public record SpriteSheet(
            int columns,
            int rows,
            int frameCount,
            float cycles,
            boolean randomStartFrame,
            @Nullable FloatCurve frameOverLifetime
    ) {

        public SpriteSheet {
            if (columns <= 0) {
                throw new IllegalArgumentException("columns must be positive: " + columns);
            }
            if (rows <= 0) {
                throw new IllegalArgumentException("rows must be positive: " + rows);
            }
            int maxFrames = columns * rows;
            if (frameCount <= 0 || frameCount > maxFrames) {
                throw new IllegalArgumentException("frameCount must be in [1, " + maxFrames + "], got: " + frameCount);
            }
            if (cycles <= 0.0F) {
                throw new IllegalArgumentException("cycles must be positive: " + cycles);
            }
        }

        public int frameIndex(float progress, float random01) {
            float normalized;
            if (frameOverLifetime != null) {
                normalized = frameOverLifetime.sample(progress);
            } else {
                normalized = (progress * cycles) % 1.0F;
            }
            if (randomStartFrame) {
                normalized = (normalized + random01) % 1.0F;
            }
            int index = (int) Math.floor(Math.clamp(normalized, 0.0F, 0.999999F) * frameCount);
            return Math.clamp(index, 0, frameCount - 1);
        }

        public void uv(int frameIndex, float @NotNull [] outUv) {
            int clamped = Math.clamp(frameIndex, 0, frameCount - 1);
            int col = clamped % columns;
            int row = clamped / columns;
            float du = 1.0F / columns;
            float dv = 1.0F / rows;
            outUv[0] = col * du;
            outUv[1] = row * dv;
            outUv[2] = (col + 1) * du;
            outUv[3] = (row + 1) * dv;
        }

        public static @NotNull SpriteSheet grid(int columns, int rows) {
            return new SpriteSheet(columns, rows, columns * rows, 1.0F, false, null);
        }

        public static @NotNull SpriteSheet grid(int columns, int rows, int frameCount, float cycles) {
            return new SpriteSheet(columns, rows, frameCount, cycles, false, null);
        }

    }

    public record Noise(
            float strength,
            float frequency,
            float scrollSpeed,
            int octaves,
            float positionAmount,
            float rotationAmount,
            float sizeAmount
    ) {

        public Noise {
            if (frequency <= 0.0F) {
                throw new IllegalArgumentException("frequency must be positive: " + frequency);
            }
            if (octaves <= 0 || octaves > 8) {
                throw new IllegalArgumentException("octaves must be in [1, 8]: " + octaves);
            }
        }

        public static @NotNull Noise of(float strength, float frequency) {
            return new Noise(strength, frequency, 0.05F, 1, 1.0F, 0.0F, 0.0F);
        }

        public static @NotNull Noise of(float strength, float frequency, float scrollSpeed, int octaves) {
            return new Noise(strength, frequency, scrollSpeed, octaves, 1.0F, 0.0F, 0.0F);
        }

    }

    public record Collision(
            float bounce,
            float dampen,
            float lifetimeLoss,
            boolean killOnCollide
    ) {

        public Collision {
            if (bounce < 0.0F) {
                throw new IllegalArgumentException("bounce cannot be negative: " + bounce);
            }
            if (dampen < 0.0F || dampen > 1.0F) {
                throw new IllegalArgumentException("dampen must be in [0, 1]: " + dampen);
            }
            if (lifetimeLoss < 0.0F || lifetimeLoss > 1.0F) {
                throw new IllegalArgumentException("lifetimeLoss must be in [0, 1]: " + lifetimeLoss);
            }
        }

        public static @NotNull Collision bounce(float bounce, float dampen) {
            return new Collision(bounce, dampen, 0.0F, false);
        }

        public static @NotNull Collision killOnHit() {
            return new Collision(0.0F, 0.0F, 1.0F, true);
        }

    }

    public record Trail(
            int maxPoints,
            float minVertexDistance,
            float widthMultiplier,
            @Nullable FloatCurve widthOverTrail,
            @Nullable Gradient colorOverTrail,
            @Nullable Material<?> material,
            boolean inheritParticleColor,
            boolean dieWithParticle
    ) {

        public Trail {
            if (maxPoints < 2) {
                throw new IllegalArgumentException("maxPoints must be at least 2: " + maxPoints);
            }
            if (minVertexDistance <= 0.0F) {
                throw new IllegalArgumentException("minVertexDistance must be positive: " + minVertexDistance);
            }
            if (widthMultiplier <= 0.0F) {
                throw new IllegalArgumentException("widthMultiplier must be positive: " + widthMultiplier);
            }
        }

        public static @NotNull Builder builder() {
            return new Builder();
        }

        public static final class Builder {

            private int maxPoints = 16;
            private float minVertexDistance = 0.1F;
            private float widthMultiplier = 1.0F;
            private @Nullable FloatCurve widthOverTrail = FloatCurve.linear(1.0F, 0.0F);
            private @Nullable Gradient colorOverTrail;
            private @Nullable Material<?> material;
            private boolean inheritParticleColor = true;
            private boolean dieWithParticle = true;

            public @NotNull Builder maxPoints(int maxPoints) {
                this.maxPoints = maxPoints;
                return this;
            }

            public @NotNull Builder minVertexDistance(float minVertexDistance) {
                this.minVertexDistance = minVertexDistance;
                return this;
            }

            public @NotNull Builder widthMultiplier(float widthMultiplier) {
                this.widthMultiplier = widthMultiplier;
                return this;
            }

            public @NotNull Builder widthOverTrail(@Nullable FloatCurve widthOverTrail) {
                this.widthOverTrail = widthOverTrail;
                return this;
            }

            public @NotNull Builder colorOverTrail(@Nullable Gradient colorOverTrail) {
                this.colorOverTrail = colorOverTrail;
                return this;
            }

            public @NotNull Builder material(@Nullable Material<?> material) {
                this.material = material;
                return this;
            }

            public @NotNull Builder inheritParticleColor(boolean inheritParticleColor) {
                this.inheritParticleColor = inheritParticleColor;
                return this;
            }

            public @NotNull Builder dieWithParticle(boolean dieWithParticle) {
                this.dieWithParticle = dieWithParticle;
                return this;
            }

            public @NotNull Trail build() {
                return new Trail(
                        maxPoints,
                        minVertexDistance,
                        widthMultiplier,
                        widthOverTrail,
                        colorOverTrail,
                        material,
                        inheritParticleColor,
                        dieWithParticle
                );
            }

        }

    }

    public record SubEmitter(
            @NotNull Trigger trigger,
            @NotNull Location particle,
            int count,
            float probability,
            boolean inheritVelocity,
            float velocityScale,
            boolean inheritColor,
            boolean inheritSize
    ) {

        public SubEmitter {
            Objects.requireNonNull(trigger, "trigger");
            Objects.requireNonNull(particle, "particle");
            if (count <= 0) {
                throw new IllegalArgumentException("count must be positive: " + count);
            }
            if (probability < 0.0F || probability > 1.0F) {
                throw new IllegalArgumentException("probability must be in [0, 1]: " + probability);
            }
        }

        public static @NotNull SubEmitter of(@NotNull Trigger trigger, @NotNull Location particle, int count) {
            return new SubEmitter(trigger, particle, count, 1.0F, false, 0.5F, false, false);
        }

        public enum Trigger {
            BIRTH,
            COLLISION,
            DEATH
        }

    }

}
