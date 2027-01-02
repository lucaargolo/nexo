package dev.lucaargolo.nexo.unit.particle;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import dev.lucaargolo.nexo.api.util.math.Noise;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SplittableRandom;
import java.util.function.Consumer;

public final class MinecraftParticleUnit extends ParticleUnit {

    private final @Nullable WorldUnit world;
    private final @NotNull Vector3d position;
    private final @NotNull Vector3d prevPosition;
    private final @NotNull Vector3d velocity;
    private final @NotNull Vector3f rotation;
    private final @NotNull Vector3f prevRotation;
    private final @NotNull Vector3f angularVelocity;
    private final @NotNull Vector3f baseScale;
    private final @NotNull Vector3f scale;
    private final @NotNull Vector3d emitterOrigin;
    private final @NotNull List<EmitterBase.@NotNull ForceField> forceFields;
    private final @NotNull Deque<@NotNull TrailPoint> trailPoints = new ArrayDeque<>();
    private final @NotNull Map<@NotNull DataBase<?>, @Nullable Object> dataValues = new LinkedHashMap<>();
    private final @NotNull Map<@NotNull DataBase<?>, Map<@NotNull Location, @NotNull DataModifier<?>>> dataModifiers = new LinkedHashMap<>();
    private @NotNull Color baseColor;
    private @NotNull Color color;
    private int age;
    private int lifetime;
    private float partialTick;
    private final long seed;
    private final float random01;
    private boolean alive = true;
    private boolean collided = false;
    private @Nullable Noise noiseSampler;

    public MinecraftParticleUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull ParticleBase feature,
            @Nullable Role role,
            @Nullable WorldUnit world,
            @NotNull Vector3d position,
            @NotNull Vector3d velocity,
            long seed
    ) {
        super(nexo.minecraft(), feature, role);
        this.world = world;
        this.seed = seed;
        SplittableRandom random = new SplittableRandom(seed);
        this.random01 = random.nextFloat();
        this.position = new Vector3d(position);
        this.prevPosition = new Vector3d(position);
        this.emitterOrigin = new Vector3d(position);
        this.velocity = new Vector3d(velocity);
        float startRot = feature.startRotation().sample(0.0F, random.nextFloat());
        this.rotation = new Vector3f(0.0F, 0.0F, startRot);
        this.prevRotation = new Vector3f(this.rotation);
        float angVel = feature.angularVelocity().sample(0.0F, random.nextFloat());
        this.angularVelocity = new Vector3f(0.0F, 0.0F, angVel);
        float startSize = Math.max(0.001F, feature.size().sample(0.0F, random.nextFloat()));
        this.baseScale = new Vector3f(startSize, startSize, startSize);
        this.scale = new Vector3f(this.baseScale);
        this.baseColor = feature.startColor().sample(random.nextFloat());
        this.color = this.baseColor;
        this.lifetime = Math.max(1, Math.round(feature.lifetime().sample(0.0F, random.nextFloat())));
        this.forceFields = new ArrayList<>();
        for (Feature.Identity<? extends DataBase<?>> dataIdentity : feature.initialData()) {
            DataBase<?> data = dataIdentity.orElse(null);
            if (data != null) {
                this.dataValues.put(data, data.initial());
            }
        }
        ParticleBase.Noise noise = feature.noise();
        if (noise != null) {
            this.noiseSampler = Noise.fbm(Noise.simplex(seed), noise.octaves(), 2.0, 0.5);
        }
    }

    public @NotNull Vector3d emitterOrigin() {
        return emitterOrigin;
    }

    public void setEmitterOrigin(@NotNull Vector3d origin) {
        this.emitterOrigin.set(origin);
    }

    public void setPartialTick(float partialTick) {
        this.partialTick = partialTick;
    }

    public float random01() {
        return random01;
    }

    @Override
    public @Nullable WorldUnit world() {
        return world;
    }

    @Override
    public @NotNull Vector3d position() {
        return new Vector3d(position);
    }

    @Override
    public void position(@NotNull Vector3d position) {
        this.position.set(Objects.requireNonNull(position, "position"));
    }

    @Override
    public @NotNull Vector3d prevPosition() {
        return new Vector3d(prevPosition);
    }

    @Override
    public @NotNull Vector3d velocity() {
        return new Vector3d(velocity);
    }

    @Override
    public void velocity(@NotNull Vector3d velocity) {
        this.velocity.set(Objects.requireNonNull(velocity, "velocity"));
    }

    @Override
    public @NotNull Vector3f rotation() {
        return new Vector3f(rotation);
    }

    @Override
    public void rotation(@NotNull Vector3f rotation) {
        this.rotation.set(Objects.requireNonNull(rotation, "rotation"));
    }

    @Override
    public @NotNull Vector3f angularVelocity() {
        return new Vector3f(angularVelocity);
    }

    @Override
    public void angularVelocity(@NotNull Vector3f angularVelocity) {
        this.angularVelocity.set(Objects.requireNonNull(angularVelocity, "angularVelocity"));
    }

    @Override
    public @NotNull Vector3f scale() {
        return new Vector3f(scale);
    }

    @Override
    public void scale(@NotNull Vector3f scale) {
        Objects.requireNonNull(scale, "scale");
        this.baseScale.set(scale);
        this.scale.set(scale);
    }

    @Override
    public @NotNull Color color() {
        return color;
    }

    @Override
    public void color(@NotNull Color color) {
        Objects.requireNonNull(color, "color");
        this.baseColor = color;
        this.color = color;
    }

    @Override
    public int age() {
        return age;
    }

    @Override
    public int lifetime() {
        return lifetime;
    }

    @Override
    public void lifetime(int lifetime) {
        this.lifetime = Math.max(1, lifetime);
    }

    @Override
    public float partialTick() {
        return partialTick;
    }

    @Override
    public long seed() {
        return seed;
    }

    @Override
    public boolean alive() {
        return alive;
    }

    @Override
    public boolean collided() {
        return collided;
    }

    @Override
    public void remove() {
        this.alive = false;
    }

    @Override
    public @NotNull List<@NotNull TrailPoint> trail() {
        return List.copyOf(trailPoints);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> data() {
        return List.copyOf(dataValues.keySet());
    }

    @Override
    public <D> @Nullable D getData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        D base = getBaseData(data);
        Collection<DataModifier<D>> modifiers = getModifiers(data);
        if (modifiers.isEmpty()) {
            return base;
        }
        return DataModifier.apply(base, modifiers);
    }

    @Override
    public <D> @Nullable D getBaseData(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        return resolved != null ? Nexo.<D>type(Object.class).cast(dataValues.get(resolved)) : null;
    }

    @Override
    public <D> @NotNull ParticleUnit setData(@NotNull Feature.Identity<? extends DataBase<D>> data, @Nullable D value) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return this;
        }
        if (value == null) {
            dataValues.remove(resolved);
        } else {
            dataValues.put(resolved, value);
        }
        return this;
    }

    @Override
    public <D> @NotNull Collection<@NotNull DataModifier<D>> getModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        DataBase<D> resolved = data.orElse(null);
        if (resolved == null) {
            return List.of();
        }
        Map<Location, DataModifier<?>> map = dataModifiers.get(resolved);
        if (map == null || map.isEmpty()) {
            return List.of();
        }
        Class<DataModifier<D>> modType = Nexo.type(DataModifier.class);
        List<@NotNull DataModifier<D>> list = new ArrayList<>(map.size());
        for (DataModifier<?> mod : map.values()) {
            list.add(modType.cast(mod));
        }
        return List.copyOf(list);
    }

    @Override
    public <D> @NotNull ParticleUnit addModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull DataModifier<D> modifier) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(modifier, "modifier");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            dataModifiers.computeIfAbsent(resolved, ignored -> new LinkedHashMap<>()).put(modifier.id(), modifier);
        }
        return this;
    }

    @Override
    public <D> @NotNull ParticleUnit removeModifier(@NotNull Feature.Identity<? extends DataBase<D>> data, @NotNull Location id) {
        Objects.requireNonNull(data, "data");
        Objects.requireNonNull(id, "id");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            Map<Location, DataModifier<?>> map = dataModifiers.get(resolved);
            if (map != null) {
                map.remove(id);
            }
        }
        return this;
    }

    @Override
    public <D> @NotNull ParticleUnit clearModifiers(@NotNull Feature.Identity<? extends DataBase<D>> data) {
        Objects.requireNonNull(data, "data");
        DataBase<D> resolved = data.orElse(null);
        if (resolved != null) {
            dataModifiers.remove(resolved);
        }
        return this;
    }

    public void addForceFields(@NotNull List<EmitterBase.@NotNull ForceField> fields) {
        this.forceFields.addAll(fields);
    }

    public @NotNull Vector3f renderRotation(float partialTick) {
        return new Vector3f(
                prevRotation.x + (rotation.x - prevRotation.x) * partialTick,
                prevRotation.y + (rotation.y - prevRotation.y) * partialTick,
                prevRotation.z + (rotation.z - prevRotation.z) * partialTick
        );
    }

    public void applyOffset(@NotNull Vector3d delta) {
        this.position.add(delta);
        this.prevPosition.add(delta);
        this.emitterOrigin.add(delta);
    }

    public void triggerSubEmitters(@NotNull ParticleBase.SubEmitter.Trigger trigger, @NotNull Consumer<@NotNull MinecraftParticleUnit> spawner) {
        List<ParticleBase.@NotNull SubEmitter> subEmitters = feature.subEmitters();
        if (subEmitters.isEmpty()) {
            return;
        }
        SplittableRandom random = new SplittableRandom(seed ^ ((long) age * 0x9E3779B97F4A7C15L) ^ trigger.ordinal());
        for (ParticleBase.SubEmitter sub : subEmitters) {
            if (sub.trigger() != trigger) {
                continue;
            }
            if (sub.probability() < 1.0F && random.nextFloat() > sub.probability()) {
                continue;
            }
            ParticleBase childFeature = nexo.features().get(Feature.Type.PARTICLE, sub.particle()).orElse(null);
            if (childFeature == null) {
                continue;
            }
            for (int i = 0; i < sub.count(); i++) {
                Vector3d childVel = new Vector3d();
                if (sub.inheritVelocity()) {
                    childVel.set(this.velocity).mul(sub.velocityScale());
                }
                double speed = childFeature.speed().sample(0.0F, random.nextFloat());
                if (speed != 0.0) {
                    double u = random.nextDouble() * 2.0 - 1.0;
                    double theta = random.nextDouble() * Math.PI * 2.0;
                    double s = Math.sqrt(Math.max(0.0, 1.0 - u * u));
                    childVel.add(s * Math.cos(theta) * speed, u * speed, s * Math.sin(theta) * speed);
                }
                MinecraftParticleUnit child = new MinecraftParticleUnit(
                        (NexoMinecraft) nexo,
                        childFeature,
                        childFeature.role(),
                        this.world,
                        new Vector3d(this.position),
                        childVel,
                        random.nextLong()
                );
                if (sub.inheritColor()) {
                    child.color(this.color);
                }
                if (sub.inheritSize()) {
                    child.scale(new Vector3f(this.scale));
                }
                spawner.accept(child);
            }
        }
    }

    public void tick(@Nullable Level level, @NotNull Consumer<@NotNull MinecraftParticleUnit> subSpawner) {
        if (!alive) {
            return;
        }
        this.prevPosition.set(this.position);
        this.prevRotation.set(this.rotation);

        this.age++;
        if (this.age > this.lifetime) {
            triggerSubEmitters(ParticleBase.SubEmitter.Trigger.DEATH, subSpawner);
            this.alive = false;
            return;
        }

        float t = Math.clamp((float) this.age / (float) Math.max(1, this.lifetime), 0.0F, 1.0F);

        // Gravity & force over lifetime
        this.velocity.y -= feature.gravity();
        Vector3f force = feature.forceOverLifetime();
        if (force != null) {
            this.velocity.add(force.x, force.y, force.z);
        }

        // External force fields
        if (!this.forceFields.isEmpty()) {
            Vector3d accel = new Vector3d();
            for (EmitterBase.ForceField field : this.forceFields) {
                field.apply(this.position, this.emitterOrigin, accel);
            }
            this.velocity.add(accel);
        }

        // Drag / damping
        float drag = feature.drag();
        if (drag > 0.0F) {
            double keep = Math.clamp(1.0 - drag, 0.0, 1.0);
            this.velocity.mul(keep);
        }

        // Frame displacement = velocity + velocityOverLifetime + orbital + radial + noise
        Vector3d step = new Vector3d(this.velocity);
        Vector3f velOverLife = feature.velocityOverLifetime();
        if (velOverLife != null) {
            step.add(velOverLife.x, velOverLife.y, velOverLife.z);
        }

        Vector3f orbital = feature.orbitalVelocity();
        if (orbital != null) {
            double rx = this.position.x - this.emitterOrigin.x;
            double ry = this.position.y - this.emitterOrigin.y;
            double rz = this.position.z - this.emitterOrigin.z;
            step.add(orbital.y * rz - orbital.z * ry, orbital.z * rx - orbital.x * rz, orbital.x * ry - orbital.y * rx);
        }

        float radial = feature.radialVelocity();
        if (radial != 0.0F) {
            double rx = this.position.x - this.emitterOrigin.x;
            double ry = this.position.y - this.emitterOrigin.y;
            double rz = this.position.z - this.emitterOrigin.z;
            double len = Math.sqrt(rx * rx + ry * ry + rz * rz);
            if (len > 1.0E-6) {
                step.add((rx / len) * radial, (ry / len) * radial, (rz / len) * radial);
            }
        }

        float noiseSizeMult = 1.0F;
        ParticleBase.Noise noise = feature.noise();
        if (noise != null && this.noiseSampler != null) {
            double freq = noise.frequency();
            double scroll = this.age * noise.scrollSpeed();
            double nx = this.noiseSampler.sample(this.position.x * freq + scroll, this.position.y * freq, this.position.z * freq);
            double ny = this.noiseSampler.sample(this.position.x * freq + 31.7, this.position.y * freq + scroll, this.position.z * freq + 17.3);
            double nz = this.noiseSampler.sample(this.position.x * freq + 63.1, this.position.y * freq + 47.9, this.position.z * freq + scroll);
            if (noise.positionAmount() != 0.0F) {
                double s = noise.strength() * noise.positionAmount();
                step.add(nx * s, ny * s, nz * s);
            }
            if (noise.rotationAmount() != 0.0F) {
                this.rotation.z += (float) (nx * noise.strength() * noise.rotationAmount());
            }
            if (noise.sizeAmount() != 0.0F) {
                noiseSizeMult = Math.max(0.05F, 1.0F + (float) (ny * noise.strength() * noise.sizeAmount()));
            }
        }

        // Move with optional world block collision
        ParticleBase.Collision collision = feature.collision();
        if (collision != null && level != null) {
            boolean hit = moveWithCollision(level, step, collision);
            if (hit) {
                this.collided = true;
                triggerSubEmitters(ParticleBase.SubEmitter.Trigger.COLLISION, subSpawner);
                if (collision.killOnCollide()) {
                    triggerSubEmitters(ParticleBase.SubEmitter.Trigger.DEATH, subSpawner);
                    this.alive = false;
                    return;
                }
                if (collision.lifetimeLoss() > 0.0F) {
                    this.age += Math.max(1, Math.round(this.lifetime * collision.lifetimeLoss()));
                    if (this.age >= this.lifetime) {
                        triggerSubEmitters(ParticleBase.SubEmitter.Trigger.DEATH, subSpawner);
                        this.alive = false;
                        return;
                    }
                }
            }
        } else {
            this.position.add(step);
        }

        // Rotation
        this.rotation.add(this.angularVelocity);
        FloatCurve rotCurve = feature.rotationOverLifetime();
        if (rotCurve != null) {
            this.rotation.z += rotCurve.sample(t);
        }

        // Size over lifetime
        FloatCurve sizeCurve = feature.sizeOverLifetime();
        float sizeMult = (sizeCurve != null ? Math.max(0.0F, sizeCurve.sample(t)) : 1.0F) * noiseSizeMult;
        this.scale.set(this.baseScale).mul(sizeMult);

        // Color over lifetime
        Gradient colorCurve = feature.colorOverLifetime();
        if (colorCurve != null) {
            this.color = this.baseColor.multiply(colorCurve.sample(t));
        }

        // Trail recording
        ParticleBase.Trail trail = feature.trail();
        if (trail != null) {
            recordTrailPoint(trail);
        }

        // Custom ticker
        Ticker<ParticleUnit> ticker = feature.ticker();
        if (ticker != null) {
            ticker.tick(this);
        }
    }

    public @NotNull Map<@NotNull DataBase<?>, @Nullable Object> snapshotData() {
        return Map.copyOf(dataValues);
    }

    private boolean moveWithCollision(@NotNull Level level, @NotNull Vector3d step, @NotNull ParticleBase.Collision collision) {
        boolean hit = false;
        double bounce = collision.bounce();
        double dampen = 1.0 - collision.dampen();

        if (step.x != 0.0) {
            double nextX = this.position.x + step.x;
            if (isSolid(level, nextX, this.position.y, this.position.z)) {
                this.velocity.x = -this.velocity.x * bounce;
                this.velocity.y *= dampen;
                this.velocity.z *= dampen;
                hit = true;
            } else {
                this.position.x = nextX;
            }
        }
        if (step.y != 0.0) {
            double nextY = this.position.y + step.y;
            if (isSolid(level, this.position.x, nextY, this.position.z)) {
                this.velocity.y = -this.velocity.y * bounce;
                this.velocity.x *= dampen;
                this.velocity.z *= dampen;
                hit = true;
            } else {
                this.position.y = nextY;
            }
        }
        if (step.z != 0.0) {
            double nextZ = this.position.z + step.z;
            if (isSolid(level, this.position.x, this.position.y, nextZ)) {
                this.velocity.z = -this.velocity.z * bounce;
                this.velocity.x *= dampen;
                this.velocity.y *= dampen;
                hit = true;
            } else {
                this.position.z = nextZ;
            }
        }
        return hit;
    }

    private void recordTrailPoint(@NotNull ParticleBase.Trail trail) {
        TrailPoint last = this.trailPoints.peekLast();
        double minDistSq = (double) trail.minVertexDistance() * trail.minVertexDistance();
        if (last == null || last.position().distanceSquared(this.position) >= minDistSq) {
            this.trailPoints.addLast(new TrailPoint(new Vector3d(this.position), this.scale.x * trail.widthMultiplier(), this.color, this.age));
            while (this.trailPoints.size() > trail.maxPoints()) {
                this.trailPoints.removeFirst();
            }
        }
    }

    public static @Nullable Level levelOf(@Nullable WorldUnit world) {
        if (world instanceof MinecraftWorldUnit mcWorld) {
            return mcWorld.liveLevel();
        }
        return null;
    }

    private static boolean isSolid(@NotNull Level level, double x, double y, double z) {
        BlockPos blockPos = BlockPos.containing(x, y, z);
        BlockState state = level.getBlockState(blockPos);
        return !state.getCollisionShape(level, blockPos).isEmpty();
    }

}
