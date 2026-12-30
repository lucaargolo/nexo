package dev.lucaargolo.nexo.api.feature.particle;

import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SimpleEmitter extends EmitterBase {

    private final @NotNull Location particle;
    private final int durationTicks;
    private final boolean looping;
    private final int startDelayTicks;
    private final float rateOverTime;
    private final float rateOverDistance;
    private final @NotNull List<@NotNull Burst> bursts;
    private final @NotNull Shape shape;
    private final @NotNull ParticleBase.Space simulationSpace;
    private final int maxParticles;
    private final @NotNull List<@NotNull ForceField> forceFields;
    private final @NotNull List<@NotNull Identity<? extends EmitterBase>> children;

    private SimpleEmitter(
            @NotNull Identity<?> identity,
            @NotNull Location particle,
            int durationTicks,
            boolean looping,
            int startDelayTicks,
            float rateOverTime,
            float rateOverDistance,
            @NotNull List<@NotNull Burst> bursts,
            @NotNull Shape shape,
            @NotNull ParticleBase.Space simulationSpace,
            int maxParticles,
            @NotNull List<@NotNull ForceField> forceFields,
            @NotNull List<@NotNull Identity<? extends EmitterBase>> children
    ) {
        super(identity);
        this.particle = Objects.requireNonNull(particle, "particle");
        if (durationTicks <= 0) {
            throw new IllegalArgumentException("durationTicks must be positive: " + durationTicks);
        }
        if (startDelayTicks < 0) {
            throw new IllegalArgumentException("startDelayTicks cannot be negative: " + startDelayTicks);
        }
        if (rateOverTime < 0.0F) {
            throw new IllegalArgumentException("rateOverTime cannot be negative: " + rateOverTime);
        }
        if (rateOverDistance < 0.0F) {
            throw new IllegalArgumentException("rateOverDistance cannot be negative: " + rateOverDistance);
        }
        if (maxParticles <= 0) {
            throw new IllegalArgumentException("maxParticles must be positive: " + maxParticles);
        }
        this.durationTicks = durationTicks;
        this.looping = looping;
        this.startDelayTicks = startDelayTicks;
        this.rateOverTime = rateOverTime;
        this.rateOverDistance = rateOverDistance;
        this.bursts = List.copyOf(Objects.requireNonNull(bursts, "bursts"));
        this.shape = Objects.requireNonNull(shape, "shape");
        this.simulationSpace = Objects.requireNonNull(simulationSpace, "simulationSpace");
        this.maxParticles = maxParticles;
        this.forceFields = List.copyOf(Objects.requireNonNull(forceFields, "forceFields"));
        this.children = List.copyOf(Objects.requireNonNull(children, "children"));
    }

    @Override
    public @NotNull Location particle() {
        return particle;
    }

    @Override
    public int durationTicks() {
        return durationTicks;
    }

    @Override
    public boolean looping() {
        return looping;
    }

    @Override
    public int startDelayTicks() {
        return startDelayTicks;
    }

    @Override
    public float rateOverTime() {
        return rateOverTime;
    }

    @Override
    public float rateOverDistance() {
        return rateOverDistance;
    }

    @Override
    public @NotNull List<@NotNull Burst> bursts() {
        return bursts;
    }

    @Override
    public @NotNull Shape shape() {
        return shape;
    }

    @Override
    public @NotNull ParticleBase.Space simulationSpace() {
        return simulationSpace;
    }

    @Override
    public int maxParticles() {
        return maxParticles;
    }

    @Override
    public @NotNull List<@NotNull ForceField> forceFields() {
        return forceFields;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends EmitterBase>> children() {
        return children;
    }

    public static @NotNull Builder builder(@NotNull Identity<? extends ParticleBase> particle) {
        Objects.requireNonNull(particle, "particle");
        return new Builder(particle.location());
    }

    public static @NotNull Builder builder(@NotNull Location particle) {
        return new Builder(particle);
    }

    public static final class Builder {

        private final @NotNull Location particle;
        private int durationTicks = 100;
        private boolean looping = false;
        private int startDelayTicks = 0;
        private float rateOverTime = 0.0F;
        private float rateOverDistance = 0.0F;
        private final List<@NotNull Burst> bursts = new ArrayList<>();
        private @NotNull Shape shape = Shape.point();
        private @NotNull ParticleBase.Space simulationSpace = ParticleBase.Space.WORLD;
        private int maxParticles = 1000;
        private final List<@NotNull ForceField> forceFields = new ArrayList<>();
        private final List<@NotNull Identity<? extends EmitterBase>> children = new ArrayList<>();

        private Builder(@NotNull Location particle) {
            this.particle = Objects.requireNonNull(particle, "particle");
        }

        public @NotNull Builder looping(boolean looping) {
            this.looping = looping;
            return this;
        }

        public @NotNull Builder rateOverTime(float particlesPerTick) {
            this.rateOverTime = particlesPerTick;
            return this;
        }

        public @NotNull Builder rateOverDistance(float particlesPerBlock) {
            this.rateOverDistance = particlesPerBlock;
            return this;
        }

        public @NotNull Builder shape(@NotNull Shape shape) {
            this.shape = Objects.requireNonNull(shape, "shape");
            return this;
        }

        public @NotNull Builder simulationSpace(@NotNull ParticleBase.Space simulationSpace) {
            this.simulationSpace = Objects.requireNonNull(simulationSpace, "simulationSpace");
            return this;
        }

        public @NotNull Builder maxParticles(int maxParticles) {
            this.maxParticles = maxParticles;
            return this;
        }

        public @NotNull Builder duration(int durationTicks) {
            this.durationTicks = durationTicks;
            return this;
        }

        public @NotNull Builder startDelay(int startDelayTicks) {
            this.startDelayTicks = startDelayTicks;
            return this;
        }

        public @NotNull Builder burst(@NotNull Burst burst) {
            this.bursts.add(Objects.requireNonNull(burst, "burst"));
            return this;
        }

        public @NotNull Builder burst(int count) {
            return burst(Burst.of(count));
        }

        public @NotNull Builder forceField(@NotNull ForceField forceField) {
            this.forceFields.add(Objects.requireNonNull(forceField, "forceField"));
            return this;
        }

        public @NotNull Builder child(@NotNull Identity<? extends EmitterBase> child) {
            this.children.add(Objects.requireNonNull(child, "child"));
            return this;
        }

        public @NotNull SimpleEmitter build(@NotNull Identity<?> identity) {
            return new SimpleEmitter(
                    identity,
                    particle,
                    durationTicks,
                    looping,
                    startDelayTicks,
                    rateOverTime,
                    rateOverDistance,
                    bursts,
                    shape,
                    simulationSpace,
                    maxParticles,
                    forceFields,
                    children
            );
        }

    }

}
