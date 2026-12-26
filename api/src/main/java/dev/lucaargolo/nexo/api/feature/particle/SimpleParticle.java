package dev.lucaargolo.nexo.api.feature.particle;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.render.util.CullMode;
import dev.lucaargolo.nexo.api.render.util.LayerMode;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.util.math.FloatRange;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class SimpleParticle extends ParticleBase {

    private final @NotNull FloatRange lifetime;
    private final @NotNull FloatRange speed;
    private final @NotNull FloatRange size;
    private final @NotNull Gradient startColor;
    private final @NotNull FloatRange startRotation;
    private final @NotNull FloatRange angularVelocity;
    private final float gravity;
    private final float drag;
    private final @Nullable Vector3f velocityOverLifetime;
    private final @Nullable Vector3f forceOverLifetime;
    private final @Nullable Vector3f orbitalVelocity;
    private final float radialVelocity;
    private final @Nullable FloatCurve sizeOverLifetime;
    private final @Nullable Gradient colorOverLifetime;
    private final @Nullable FloatCurve rotationOverLifetime;
    private final @NotNull Billboard billboard;
    private final float stretchedSpeedScale;
    private final float stretchedLengthScale;
    private final boolean emissive;
    private final @Nullable Material<?> material;
    private final @Nullable SpriteSheet spriteSheet;
    private final @Nullable Noise noise;
    private final @Nullable Collision collision;
    private final @Nullable Trail trail;
    private final @NotNull List<@NotNull SubEmitter> subEmitters;
    private final @NotNull SortMode sortMode;
    private final @NotNull Space simulationSpace;
    private final @Nullable Renderer<Graphics3D, ParticleUnit> renderer;
    private final @Nullable Ticker<ParticleUnit> ticker;
    private final @NotNull List<@NotNull DataBase<?>> initialData;
    private final @NotNull List<Feature.@NotNull Tag> initialTags;

    protected SimpleParticle(@NotNull Builder builder) {
        super(builder.role);
        this.lifetime = builder.lifetime;
        this.speed = builder.speed;
        this.size = builder.size;
        this.startColor = builder.startColor;
        this.startRotation = builder.startRotation;
        this.angularVelocity = builder.angularVelocity;
        this.gravity = builder.gravity;
        this.drag = builder.drag;
        this.velocityOverLifetime = builder.velocityOverLifetime != null ? new Vector3f(builder.velocityOverLifetime) : null;
        this.forceOverLifetime = builder.forceOverLifetime != null ? new Vector3f(builder.forceOverLifetime) : null;
        this.orbitalVelocity = builder.orbitalVelocity != null ? new Vector3f(builder.orbitalVelocity) : null;
        this.radialVelocity = builder.radialVelocity;
        this.sizeOverLifetime = builder.sizeOverLifetime;
        this.colorOverLifetime = builder.colorOverLifetime;
        this.rotationOverLifetime = builder.rotationOverLifetime;
        this.billboard = builder.billboard;
        this.stretchedSpeedScale = builder.stretchedSpeedScale;
        this.stretchedLengthScale = builder.stretchedLengthScale;
        this.emissive = builder.emissive;
        this.material = builder.material;
        this.spriteSheet = builder.spriteSheet;
        this.noise = builder.noise;
        this.collision = builder.collision;
        this.trail = builder.trail;
        this.subEmitters = List.copyOf(builder.subEmitters);
        this.sortMode = builder.sortMode;
        this.simulationSpace = builder.simulationSpace;
        this.renderer = builder.renderer;
        this.ticker = builder.ticker;
        this.initialData = List.copyOf(builder.initialData);
        this.initialTags = List.copyOf(builder.initialTags);
    }

    @Override
    public @NotNull FloatRange lifetime() {
        return lifetime;
    }

    @Override
    public @NotNull FloatRange speed() {
        return speed;
    }

    @Override
    public @NotNull FloatRange size() {
        return size;
    }

    @Override
    public @NotNull Gradient startColor() {
        return startColor;
    }

    @Override
    public @NotNull FloatRange startRotation() {
        return startRotation;
    }

    @Override
    public @NotNull FloatRange angularVelocity() {
        return angularVelocity;
    }

    @Override
    public float gravity() {
        return gravity;
    }

    @Override
    public float drag() {
        return drag;
    }

    @Override
    public @Nullable Vector3f velocityOverLifetime() {
        return velocityOverLifetime != null ? new Vector3f(velocityOverLifetime) : null;
    }

    @Override
    public @Nullable Vector3f forceOverLifetime() {
        return forceOverLifetime != null ? new Vector3f(forceOverLifetime) : null;
    }

    @Override
    public @Nullable Vector3f orbitalVelocity() {
        return orbitalVelocity != null ? new Vector3f(orbitalVelocity) : null;
    }

    @Override
    public float radialVelocity() {
        return radialVelocity;
    }

    @Override
    public @Nullable FloatCurve sizeOverLifetime() {
        return sizeOverLifetime;
    }

    @Override
    public @Nullable Gradient colorOverLifetime() {
        return colorOverLifetime;
    }

    @Override
    public @Nullable FloatCurve rotationOverLifetime() {
        return rotationOverLifetime;
    }

    @Override
    public @NotNull Billboard billboard() {
        return billboard;
    }

    @Override
    public float stretchedSpeedScale() {
        return stretchedSpeedScale;
    }

    @Override
    public float stretchedLengthScale() {
        return stretchedLengthScale;
    }

    @Override
    public boolean emissive() {
        return emissive;
    }

    @Override
    public @Nullable Material<?> material() {
        return material;
    }

    @Override
    public @Nullable SpriteSheet spriteSheet() {
        return spriteSheet;
    }

    @Override
    public @Nullable Noise noise() {
        return noise;
    }

    @Override
    public @Nullable Collision collision() {
        return collision;
    }

    @Override
    public @Nullable Trail trail() {
        return trail;
    }

    @Override
    public @NotNull List<@NotNull SubEmitter> subEmitters() {
        return subEmitters;
    }

    @Override
    public @NotNull SortMode sortMode() {
        return sortMode;
    }

    @Override
    public @NotNull Space simulationSpace() {
        return simulationSpace;
    }

    @Override
    public @Nullable Renderer<Graphics3D, ParticleUnit> renderer() {
        return renderer;
    }

    @Override
    public @Nullable Ticker<ParticleUnit> ticker() {
        return ticker;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return initialData;
    }

    @Override
    public @NotNull List<Feature.@NotNull Tag> initialTags() {
        return initialTags;
    }

    public static @NotNull Builder builder() {
        return new Builder();
    }

    public static @NotNull SimpleParticle of(@NotNull Location texture, int lifetimeTicks, float size) {
        return builder()
                .texture(texture)
                .lifetime(lifetimeTicks)
                .size(size)
                .build();
    }

    public static final class Builder {

        private @NotNull Supplier<Role> role = () -> null;
        private @NotNull FloatRange lifetime = FloatRange.constant(20.0F);
        private @NotNull FloatRange speed = FloatRange.constant(0.0F);
        private @NotNull FloatRange size = FloatRange.constant(0.2F);
        private @NotNull Gradient startColor = Gradient.constant(0xFFFFFFFF);
        private @NotNull FloatRange startRotation = FloatRange.constant(0.0F);
        private @NotNull FloatRange angularVelocity = FloatRange.constant(0.0F);
        private float gravity = 0.0F;
        private float drag = 0.0F;
        private @Nullable Vector3f velocityOverLifetime;
        private @Nullable Vector3f forceOverLifetime;
        private @Nullable Vector3f orbitalVelocity;
        private float radialVelocity = 0.0F;
        private @Nullable FloatCurve sizeOverLifetime;
        private @Nullable Gradient colorOverLifetime;
        private @Nullable FloatCurve rotationOverLifetime;
        private @NotNull Billboard billboard = Billboard.CAMERA;
        private float stretchedSpeedScale = 1.0F;
        private float stretchedLengthScale = 1.0F;
        private boolean emissive = false;
        private @Nullable Material<?> material;
        private @Nullable SpriteSheet spriteSheet;
        private @Nullable Noise noise;
        private @Nullable Collision collision;
        private @Nullable Trail trail;
        private final List<@NotNull SubEmitter> subEmitters = new ArrayList<>();
        private @NotNull SortMode sortMode = SortMode.NONE;
        private @NotNull Space simulationSpace = Space.WORLD;
        private @Nullable Renderer<Graphics3D, ParticleUnit> renderer;
        private @Nullable Ticker<ParticleUnit> ticker;
        private final List<@NotNull DataBase<?>> initialData = new ArrayList<>();
        private final List<Feature.@NotNull Tag> initialTags = new ArrayList<>();

        public @NotNull Builder role(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
            return this;
        }

        public @NotNull Builder lifetime(float ticks) {
            this.lifetime = FloatRange.constant(ticks);
            return this;
        }

        public @NotNull Builder lifetime(@NotNull FloatRange lifetime) {
            this.lifetime = Objects.requireNonNull(lifetime, "lifetime");
            return this;
        }

        public @NotNull Builder speed(float speed) {
            this.speed = FloatRange.constant(speed);
            return this;
        }

        public @NotNull Builder speed(@NotNull FloatRange speed) {
            this.speed = Objects.requireNonNull(speed, "speed");
            return this;
        }

        public @NotNull Builder size(float size) {
            this.size = FloatRange.constant(size);
            return this;
        }

        public @NotNull Builder size(@NotNull FloatRange size) {
            this.size = Objects.requireNonNull(size, "size");
            return this;
        }

        public @NotNull Builder startColor(@NotNull Gradient startColor) {
            this.startColor = Objects.requireNonNull(startColor, "startColor");
            return this;
        }

        public @NotNull Builder startRotation(float radians) {
            this.startRotation = FloatRange.constant(radians);
            return this;
        }

        public @NotNull Builder startRotation(@NotNull FloatRange startRotation) {
            this.startRotation = Objects.requireNonNull(startRotation, "startRotation");
            return this;
        }

        public @NotNull Builder angularVelocity(float radiansPerTick) {
            this.angularVelocity = FloatRange.constant(radiansPerTick);
            return this;
        }

        public @NotNull Builder angularVelocity(@NotNull FloatRange angularVelocity) {
            this.angularVelocity = Objects.requireNonNull(angularVelocity, "angularVelocity");
            return this;
        }

        public @NotNull Builder gravity(float gravity) {
            this.gravity = gravity;
            return this;
        }

        public @NotNull Builder drag(float drag) {
            this.drag = Math.clamp(drag, 0.0F, 1.0F);
            return this;
        }

        public @NotNull Builder velocityOverLifetime(@NotNull Vector3f velocity) {
            this.velocityOverLifetime = new Vector3f(Objects.requireNonNull(velocity, "velocity"));
            return this;
        }

        public @NotNull Builder forceOverLifetime(@NotNull Vector3f force) {
            this.forceOverLifetime = new Vector3f(Objects.requireNonNull(force, "force"));
            return this;
        }

        public @NotNull Builder orbitalVelocity(@NotNull Vector3f orbitalVelocity) {
            this.orbitalVelocity = new Vector3f(Objects.requireNonNull(orbitalVelocity, "orbitalVelocity"));
            return this;
        }

        public @NotNull Builder radialVelocity(float radialVelocity) {
            this.radialVelocity = radialVelocity;
            return this;
        }

        public @NotNull Builder sizeOverLifetime(@Nullable FloatCurve sizeOverLifetime) {
            this.sizeOverLifetime = sizeOverLifetime;
            return this;
        }

        public @NotNull Builder colorOverLifetime(@Nullable Gradient colorOverLifetime) {
            this.colorOverLifetime = colorOverLifetime;
            return this;
        }

        public @NotNull Builder rotationOverLifetime(@Nullable FloatCurve rotationOverLifetime) {
            this.rotationOverLifetime = rotationOverLifetime;
            return this;
        }

        public @NotNull Builder billboard(@NotNull Billboard billboard) {
            this.billboard = Objects.requireNonNull(billboard, "billboard");
            return this;
        }

        public @NotNull Builder emissive(boolean emissive) {
            this.emissive = emissive;
            return this;
        }

        public @NotNull Builder material(@Nullable Material<?> material) {
            this.material = material;
            return this;
        }

        public @NotNull Builder spriteSheet(@Nullable SpriteSheet spriteSheet) {
            this.spriteSheet = spriteSheet;
            return this;
        }

        public @NotNull Builder noise(@Nullable Noise noise) {
            this.noise = noise;
            return this;
        }

        public @NotNull Builder collision(@Nullable Collision collision) {
            this.collision = collision;
            return this;
        }

        public @NotNull Builder trail(@Nullable Trail trail) {
            this.trail = trail;
            return this;
        }

        public @NotNull Builder sortMode(@NotNull SortMode sortMode) {
            this.sortMode = Objects.requireNonNull(sortMode, "sortMode");
            return this;
        }

        public @NotNull Builder simulationSpace(@NotNull Space simulationSpace) {
            this.simulationSpace = Objects.requireNonNull(simulationSpace, "simulationSpace");
            return this;
        }

        public @NotNull Builder renderer(@Nullable Renderer<Graphics3D, ParticleUnit> renderer) {
            this.renderer = renderer;
            return this;
        }

        public @NotNull Builder ticker(@Nullable Ticker<ParticleUnit> ticker) {
            this.ticker = ticker;
            return this;
        }

        public @NotNull Builder lifetime(float minTicks, float maxTicks) {
            this.lifetime = FloatRange.between(minTicks, maxTicks);
            return this;
        }

        public @NotNull Builder speed(float minSpeed, float maxSpeed) {
            this.speed = FloatRange.between(minSpeed, maxSpeed);
            return this;
        }

        public @NotNull Builder size(float minSize, float maxSize) {
            this.size = FloatRange.between(minSize, maxSize);
            return this;
        }

        public @NotNull Builder color(int argb) {
            this.startColor = Gradient.constant(argb);
            return this;
        }

        public @NotNull Builder startRotation(float minRadians, float maxRadians) {
            this.startRotation = FloatRange.between(minRadians, maxRadians);
            return this;
        }

        public @NotNull Builder angularVelocity(float min, float max) {
            this.angularVelocity = FloatRange.between(min, max);
            return this;
        }

        public @NotNull Builder stretched(float speedScale, float lengthScale) {
            this.billboard = Billboard.VELOCITY;
            this.stretchedSpeedScale = speedScale;
            this.stretchedLengthScale = lengthScale;
            return this;
        }

        public @NotNull Builder texture(@NotNull Location texture) {
            this.material = new Material<>(
                    Objects.requireNonNull(texture, "texture"),
                    texture,
                    new float[]{1.0F, 1.0F, 1.0F, 1.0F},
                    CullMode.DISABLED,
                    BlendMode.ALPHA,
                    LayerMode.TRANSLUCENT
            );
            return this;
        }

        public @NotNull Builder texture(@NotNull Location texture, @NotNull BlendMode blendMode) {
            this.material = new Material<>(
                    Objects.requireNonNull(texture, "texture"),
                    texture,
                    new float[]{1.0F, 1.0F, 1.0F, 1.0F},
                    CullMode.DISABLED,
                    Objects.requireNonNull(blendMode, "blendMode"),
                    blendMode == BlendMode.DISABLED ? LayerMode.CUTOUT : LayerMode.TRANSLUCENT
            );
            return this;
        }

        public @NotNull Builder subEmitter(@NotNull SubEmitter subEmitter) {
            this.subEmitters.add(Objects.requireNonNull(subEmitter, "subEmitter"));
            return this;
        }

        public @NotNull Builder data(@NotNull DataBase<?> data) {
            this.initialData.add(Objects.requireNonNull(data, "data"));
            return this;
        }

        public @NotNull Builder tag(@NotNull Feature.Tag tag) {
            this.initialTags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull SimpleParticle build() {
            return new SimpleParticle(this);
        }

    }

}
