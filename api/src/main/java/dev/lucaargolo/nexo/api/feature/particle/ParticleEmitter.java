package dev.lucaargolo.nexo.api.feature.particle;

import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.random.RandomGenerator;

public final class ParticleEmitter {

    private final @NotNull Location particle;
    private final int durationTicks;
    private final boolean looping;
    private final int startDelayTicks;
    private final float rateOverTime;
    private final float rateOverDistance;
    private final @NotNull List<@NotNull Burst> bursts;
    private final @NotNull Shape shape;
    private final ParticleBase.@NotNull Space simulationSpace;
    private final int maxParticles;
    private final @NotNull List<@NotNull ForceField> forceFields;
    private final @NotNull List<@NotNull ParticleEmitter> children;

    private ParticleEmitter(
            @NotNull Location particle,
            int durationTicks,
            boolean looping,
            int startDelayTicks,
            float rateOverTime,
            float rateOverDistance,
            @NotNull List<@NotNull Burst> bursts,
            @NotNull Shape shape,
            ParticleBase.@NotNull Space simulationSpace,
            int maxParticles,
            @NotNull List<@NotNull ForceField> forceFields,
            @NotNull List<@NotNull ParticleEmitter> children
    ) {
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

    public @NotNull Location particle() {
        return particle;
    }

    public int durationTicks() {
        return durationTicks;
    }

    public boolean looping() {
        return looping;
    }

    public int startDelayTicks() {
        return startDelayTicks;
    }

    public float rateOverTime() {
        return rateOverTime;
    }

    public float rateOverDistance() {
        return rateOverDistance;
    }

    public @NotNull List<@NotNull Burst> bursts() {
        return bursts;
    }

    public @NotNull Shape shape() {
        return shape;
    }

    public ParticleBase.@NotNull Space simulationSpace() {
        return simulationSpace;
    }

    public int maxParticles() {
        return maxParticles;
    }

    public @NotNull List<@NotNull ForceField> forceFields() {
        return forceFields;
    }

    public @NotNull List<@NotNull ParticleEmitter> children() {
        return children;
    }

    public static @NotNull Builder builder(@NotNull ParticleBase particle) {
        Objects.requireNonNull(particle, "particle");
        return new Builder(particle.location());
    }

    public static @NotNull Builder builder(@NotNull Location particle) {
        return new Builder(particle);
    }

    public interface Handle {

        @NotNull UUID id();

        boolean isActive();

        void stop();

    }

    public record Burst(
            int delayTicks,
            int minCount,
            int maxCount,
            int cycles,
            int intervalTicks,
            float probability
    ) {

        public Burst {
            if (delayTicks < 0) {
                throw new IllegalArgumentException("delayTicks cannot be negative: " + delayTicks);
            }
            if (minCount < 0 || maxCount < minCount) {
                throw new IllegalArgumentException("Invalid burst count range: [" + minCount + ", " + maxCount + "]");
            }
            if (cycles <= 0) {
                throw new IllegalArgumentException("cycles must be positive: " + cycles);
            }
            if (intervalTicks < 0) {
                throw new IllegalArgumentException("intervalTicks cannot be negative: " + intervalTicks);
            }
            if (probability < 0.0F || probability > 1.0F) {
                throw new IllegalArgumentException("probability must be in [0, 1]: " + probability);
            }
        }

        public static @NotNull Burst of(int count) {
            return new Burst(0, count, count, 1, 0, 1.0F);
        }

        public static @NotNull Burst of(int delayTicks, int count) {
            return new Burst(delayTicks, count, count, 1, 0, 1.0F);
        }

        public static @NotNull Burst of(int delayTicks, int minCount, int maxCount) {
            return new Burst(delayTicks, minCount, maxCount, 1, 0, 1.0F);
        }

    }

    public sealed interface Shape permits
            Shape.Point,
            Shape.Sphere,
            Shape.Hemisphere,
            Shape.Cone,
            Shape.Box,
            Shape.Circle,
            Shape.Line,
            Shape.MeshSurface {

        void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection);

        static Shape.@NotNull Point point() {
            return Shape.Point.INSTANCE;
        }

        static @NotNull Sphere sphere(float radius) {
            return new Sphere(radius, 1.0F);
        }

        static @NotNull Sphere sphere(float radius, float radiusThickness) {
            return new Sphere(radius, radiusThickness);
        }

        static @NotNull Hemisphere hemisphere(float radius) {
            return new Hemisphere(radius, 1.0F);
        }

        static @NotNull Hemisphere hemisphere(float radius, float radiusThickness) {
            return new Hemisphere(radius, radiusThickness);
        }

        static @NotNull Cone cone(float angleDegrees, float radius, float length, boolean emitFromVolume) {
            return new Cone(angleDegrees, radius, length, emitFromVolume);
        }

        static @NotNull Box box(float halfX, float halfY, float halfZ, boolean shellOnly) {
            return new Box(new Vector3f(halfX, halfY, halfZ), shellOnly);
        }

        static @NotNull Circle circle(float radius, float radiusThickness, float arcDegrees) {
            return new Circle(radius, radiusThickness, arcDegrees);
        }

        static @NotNull Line line(@NotNull Vector3f start, @NotNull Vector3f end) {
            return new Line(new Vector3f(start), new Vector3f(end));
        }

        static @NotNull MeshSurface meshSurface(@NotNull Location model) {
            return new MeshSurface(model);
        }

        record Point() implements Shape {

            public static final @NotNull Point INSTANCE = new Point();

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                outOffset.set(0.0, 0.0, 0.0);
                sampleUnitSphere(random, outDirection);
            }

        }

        record Sphere(float radius, float radiusThickness) implements Shape {

            public Sphere {
                if (radius < 0.0F) {
                    throw new IllegalArgumentException("radius cannot be negative: " + radius);
                }
                if (radiusThickness < 0.0F || radiusThickness > 1.0F) {
                    throw new IllegalArgumentException("radiusThickness must be in [0, 1]: " + radiusThickness);
                }
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                sampleUnitSphere(random, outDirection);
                double minR = radius * (1.0 - radiusThickness);
                double u = random.nextDouble();
                double r = Math.cbrt(minR * minR * minR + u * (radius * radius * radius - minR * minR * minR));
                outOffset.set(outDirection).mul(r);
            }

        }

        record Hemisphere(float radius, float radiusThickness) implements Shape {

            public Hemisphere {
                if (radius < 0.0F) {
                    throw new IllegalArgumentException("radius cannot be negative: " + radius);
                }
                if (radiusThickness < 0.0F || radiusThickness > 1.0F) {
                    throw new IllegalArgumentException("radiusThickness must be in [0, 1]: " + radiusThickness);
                }
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                sampleUnitSphere(random, outDirection);
                outDirection.y = Math.abs(outDirection.y);
                double minR = radius * (1.0 - radiusThickness);
                double u = random.nextDouble();
                double r = Math.cbrt(minR * minR * minR + u * (radius * radius * radius - minR * minR * minR));
                outOffset.set(outDirection).mul(r);
            }

        }

        record Cone(float angleDegrees, float radius, float length, boolean emitFromVolume) implements Shape {

            public Cone {
                if (angleDegrees < 0.0F || angleDegrees > 90.0F) {
                    throw new IllegalArgumentException("angleDegrees must be in [0, 90]: " + angleDegrees);
                }
                if (radius < 0.0F) {
                    throw new IllegalArgumentException("radius cannot be negative: " + radius);
                }
                if (length < 0.0F) {
                    throw new IllegalArgumentException("length cannot be negative: " + length);
                }
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                double theta = random.nextDouble() * Math.PI * 2.0;
                double radFrac = Math.sqrt(random.nextDouble());
                double baseR = radius * radFrac;
                double cosT = Math.cos(theta);
                double sinT = Math.sin(theta);

                double angleRad = Math.toRadians(angleDegrees) * radFrac;
                double sinA = Math.sin(angleRad);
                double cosA = Math.cos(angleRad);
                outDirection.set(cosT * sinA, cosA, sinT * sinA).normalize();

                double y = emitFromVolume ? random.nextDouble() * length : 0.0;
                double spreadAtY = baseR + y * Math.tan(angleRad);
                outOffset.set(cosT * spreadAtY, y, sinT * spreadAtY);
            }

        }

        record Box(@NotNull Vector3f halfExtents, boolean shellOnly) implements Shape {

            public Box {
                Objects.requireNonNull(halfExtents, "halfExtents");
                halfExtents = new Vector3f(Math.abs(halfExtents.x), Math.abs(halfExtents.y), Math.abs(halfExtents.z));
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                double x = (random.nextDouble() * 2.0 - 1.0) * halfExtents.x;
                double y = (random.nextDouble() * 2.0 - 1.0) * halfExtents.y;
                double z = (random.nextDouble() * 2.0 - 1.0) * halfExtents.z;
                if (shellOnly) {
                    int face = random.nextInt(6);
                    switch (face) {
                        case 0 -> x = halfExtents.x;
                        case 1 -> x = -halfExtents.x;
                        case 2 -> y = halfExtents.y;
                        case 3 -> y = -halfExtents.y;
                        case 4 -> z = halfExtents.z;
                        default -> z = -halfExtents.z;
                    }
                }
                outOffset.set(x, y, z);
                if (outOffset.lengthSquared() > 1.0E-8) {
                    outDirection.set(outOffset).normalize();
                } else {
                    outDirection.set(0.0, 1.0, 0.0);
                }
            }

        }

        record Circle(float radius, float radiusThickness, float arcDegrees) implements Shape {

            public Circle {
                if (radius < 0.0F) {
                    throw new IllegalArgumentException("radius cannot be negative: " + radius);
                }
                if (radiusThickness < 0.0F || radiusThickness > 1.0F) {
                    throw new IllegalArgumentException("radiusThickness must be in [0, 1]: " + radiusThickness);
                }
                if (arcDegrees <= 0.0F || arcDegrees > 360.0F) {
                    throw new IllegalArgumentException("arcDegrees must be in (0, 360]: " + arcDegrees);
                }
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                double theta = Math.toRadians(random.nextDouble() * arcDegrees);
                double minR = radius * (1.0 - radiusThickness);
                double r = Math.sqrt(minR * minR + random.nextDouble() * (radius * radius - minR * minR));
                double cx = Math.cos(theta);
                double cz = Math.sin(theta);
                outOffset.set(cx * r, 0.0, cz * r);
                outDirection.set(cx, 0.0, cz);
            }

        }

        record Line(@NotNull Vector3f start, @NotNull Vector3f end) implements Shape {

            public Line {
                Objects.requireNonNull(start, "start");
                Objects.requireNonNull(end, "end");
                start = new Vector3f(start);
                end = new Vector3f(end);
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                double t = random.nextDouble();
                outOffset.set(
                        start.x + (end.x - start.x) * t,
                        start.y + (end.y - start.y) * t,
                        start.z + (end.z - start.z) * t
                );
                outDirection.set(0.0, 1.0, 0.0);
            }

        }

        record MeshSurface(@NotNull Location model) implements Shape {

            public MeshSurface {
                Objects.requireNonNull(model, "model");
            }

            @Override
            public void sample(@NotNull RandomGenerator random, @NotNull Vector3d outOffset, @NotNull Vector3d outDirection) {
                outOffset.set(0.0, 0.0, 0.0);
                outDirection.set(0.0, 1.0, 0.0);
            }

        }

        private static void sampleUnitSphere(@NotNull RandomGenerator random, @NotNull Vector3d out) {
            double u = random.nextDouble() * 2.0 - 1.0;
            double theta = random.nextDouble() * Math.PI * 2.0;
            double s = Math.sqrt(Math.max(0.0, 1.0 - u * u));
            out.set(s * Math.cos(theta), u, s * Math.sin(theta));
        }

    }

    public sealed interface ForceField permits
            ForceField.Directional,
            ForceField.Point,
            ForceField.Vortex {

        void apply(@NotNull Vector3d position, @NotNull Vector3d origin, @NotNull Vector3d outAcceleration);

        static @NotNull Directional directional(float x, float y, float z) {
            return new Directional(new Vector3f(x, y, z));
        }

        static ForceField.@NotNull Point point(@NotNull Vector3d offset, float strength, float radius) {
            return new ForceField.Point(new Vector3d(offset), strength, radius);
        }

        static @NotNull Vortex vortex(@NotNull Vector3d offset, @NotNull Vector3f axis, float strength, float radius) {
            return new Vortex(new Vector3d(offset), new Vector3f(axis), strength, radius);
        }

        record Directional(@NotNull Vector3f force) implements ForceField {

            public Directional {
                Objects.requireNonNull(force, "force");
                force = new Vector3f(force);
            }

            @Override
            public void apply(@NotNull Vector3d position, @NotNull Vector3d origin, @NotNull Vector3d outAcceleration) {
                outAcceleration.add(force.x, force.y, force.z);
            }

        }

        record Point(@NotNull Vector3d offset, float strength, float radius) implements ForceField {

            public Point {
                Objects.requireNonNull(offset, "offset");
                if (radius <= 0.0F) {
                    throw new IllegalArgumentException("radius must be positive: " + radius);
                }
                offset = new Vector3d(offset);
            }

            @Override
            public void apply(@NotNull Vector3d position, @NotNull Vector3d origin, @NotNull Vector3d outAcceleration) {
                double dx = (origin.x + offset.x) - position.x;
                double dy = (origin.y + offset.y) - position.y;
                double dz = (origin.z + offset.z) - position.z;
                double distSq = dx * dx + dy * dy + dz * dz;
                double maxDistSq = (double) radius * radius;
                if (distSq > 1.0E-8 && distSq < maxDistSq) {
                    double dist = Math.sqrt(distSq);
                    double falloff = 1.0 - (dist / radius);
                    double factor = (strength * falloff) / dist;
                    outAcceleration.add(dx * factor, dy * factor, dz * factor);
                }
            }

        }

        record Vortex(@NotNull Vector3d offset, @NotNull Vector3f axis, float strength, float radius) implements ForceField {

            public Vortex {
                Objects.requireNonNull(offset, "offset");
                Objects.requireNonNull(axis, "axis");
                if (radius <= 0.0F) {
                    throw new IllegalArgumentException("radius must be positive: " + radius);
                }
                offset = new Vector3d(offset);
                axis = new Vector3f(axis).normalize();
            }

            @Override
            public void apply(@NotNull Vector3d position, @NotNull Vector3d origin, @NotNull Vector3d outAcceleration) {
                double rx = position.x - (origin.x + offset.x);
                double ry = position.y - (origin.y + offset.y);
                double rz = position.z - (origin.z + offset.z);
                double distSq = rx * rx + ry * ry + rz * rz;
                double maxDistSq = (double) radius * radius;
                if (distSq > 1.0E-8 && distSq < maxDistSq) {
                    double dist = Math.sqrt(distSq);
                    double falloff = 1.0 - (dist / radius);
                    double tx = axis.y * rz - axis.z * ry;
                    double ty = axis.z * rx - axis.x * rz;
                    double tz = axis.x * ry - axis.y * rx;
                    double tLen = Math.sqrt(tx * tx + ty * ty + tz * tz);
                    if (tLen > 1.0E-8) {
                        double factor = (strength * falloff) / tLen;
                        outAcceleration.add(tx * factor, ty * factor, tz * factor);
                    }
                }
            }

        }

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
        private ParticleBase.@NotNull Space simulationSpace = ParticleBase.Space.WORLD;
        private int maxParticles = 1000;
        private final List<@NotNull ForceField> forceFields = new ArrayList<>();
        private final List<@NotNull ParticleEmitter> children = new ArrayList<>();

        private Builder(@NotNull Location particle) {
            this.particle = Objects.requireNonNull(particle, "particle");
        }

        public @NotNull Builder duration(int durationTicks) {
            this.durationTicks = durationTicks;
            return this;
        }

        public @NotNull Builder looping(boolean looping) {
            this.looping = looping;
            return this;
        }

        public @NotNull Builder startDelay(int startDelayTicks) {
            this.startDelayTicks = startDelayTicks;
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

        public @NotNull Builder burst(@NotNull Burst burst) {
            this.bursts.add(Objects.requireNonNull(burst, "burst"));
            return this;
        }

        public @NotNull Builder burst(int count) {
            return burst(Burst.of(count));
        }

        public @NotNull Builder shape(@NotNull Shape shape) {
            this.shape = Objects.requireNonNull(shape, "shape");
            return this;
        }

        public @NotNull Builder simulationSpace(ParticleBase.@NotNull Space simulationSpace) {
            this.simulationSpace = Objects.requireNonNull(simulationSpace, "simulationSpace");
            return this;
        }

        public @NotNull Builder maxParticles(int maxParticles) {
            this.maxParticles = maxParticles;
            return this;
        }

        public @NotNull Builder forceField(@NotNull ForceField forceField) {
            this.forceFields.add(Objects.requireNonNull(forceField, "forceField"));
            return this;
        }

        public @NotNull Builder child(@NotNull ParticleEmitter child) {
            this.children.add(Objects.requireNonNull(child, "child"));
            return this;
        }

        public @NotNull ParticleEmitter build() {
            return new ParticleEmitter(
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
