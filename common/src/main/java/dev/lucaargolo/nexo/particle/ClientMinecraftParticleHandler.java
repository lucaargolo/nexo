package dev.lucaargolo.nexo.particle;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.model.Mesh;
import dev.lucaargolo.nexo.api.render.model.Model;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.render.util.CullMode;
import dev.lucaargolo.nexo.api.render.util.DepthMode;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import dev.lucaargolo.nexo.mixed.ParticleTypeMixed;
import dev.lucaargolo.nexo.mixin.particle.ParticleEngineAccessor;
import dev.lucaargolo.nexo.render.DynamicMinecraftGraphics3D;
import dev.lucaargolo.nexo.unit.particle.MinecraftParticleUnit;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.SplittableRandom;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;

@SideExclusive(Side.CLIENT)
public class ClientMinecraftParticleHandler extends MinecraftParticleHandler {

    private static final int GLOBAL_PARTICLE_CAP = 16384;

    private final List<@NotNull MinecraftParticleUnit> activeParticles = new CopyOnWriteArrayList<>();
    private final Map<@NotNull UUID, @NotNull ClientEmitterInstance> activeEmitters = new ConcurrentHashMap<>();

    public ClientMinecraftParticleHandler(@NotNull NexoMinecraft nexo) {
        super(nexo);
    }

    @Override
    public @Nullable Raycast.ParticleHit raycastParticles(
            @NotNull WorldUnit world,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter
    ) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        AABB rayBox = new AABB(from, to).inflate(1.0);
        Raycast.ParticleHit closest = null;
        double closestDistSq = Double.POSITIVE_INFINITY;

        for (MinecraftParticleUnit unit : this.activeParticles) {
            if (!unit.alive()) {
                continue;
            }
            Vector3d pos = unit.position();
            double half = Math.max(0.05, unit.size() * 0.5);
            if (pos.x + half < rayBox.minX || pos.x - half > rayBox.maxX
                    || pos.y + half < rayBox.minY || pos.y - half > rayBox.maxY
                    || pos.z + half < rayBox.minZ || pos.z - half > rayBox.maxZ) {
                continue;
            }
            AABB bb = new AABB(pos.x - half, pos.y - half, pos.z - half, pos.x + half, pos.y + half, pos.z + half);
            Optional<Vec3> hit = bb.contains(from) ? Optional.of(from) : bb.clip(from, to);
            if (hit.isPresent()) {
                Vec3 loc = hit.get();
                double distSq = from.distanceToSqr(loc);
                if (distSq < closestDistSq && filter.test(unit)) {
                    closestDistSq = distSq;
                    closest = new Raycast.ParticleHit(world, unit, new Vector3d(loc.x, loc.y, loc.z));
                }
            }
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null && minecraft.particleEngine != null) {
            Map<ParticleRenderType, Queue<Particle>> vanilla = ((ParticleEngineAccessor) minecraft.particleEngine).nexo$getParticles();
            for (Queue<Particle> queue : vanilla.values()) {
                for (Particle particle : queue) {
                    if (!particle.isAlive()) {
                        continue;
                    }
                    ParticleType<?> type = ((ParticleTypeMixed) particle).nexo$getParticleType();
                    if (type == null) {
                        continue;
                    }
                    AABB bb = particle.getBoundingBox();
                    if (!rayBox.intersects(bb)) {
                        continue;
                    }
                    Optional<Vec3> hit = bb.contains(from) ? Optional.of(from) : bb.clip(from, to);
                    if (hit.isPresent()) {
                        Vec3 loc = hit.get();
                        double distSq = from.distanceToSqr(loc);
                        if (distSq < closestDistSq) {
                            ParticleBase feature = MinecraftFeature.PARTICLE.index(this.nexo, BuiltInRegistries.PARTICLE_TYPE.wrapAsHolder(type));
                            Vec3 center = bb.getCenter();
                            MinecraftParticleUnit unit = new MinecraftParticleUnit(
                                    this.nexo,
                                    feature,
                                    feature.role(),
                                    world,
                                    new Vector3d(center.x, center.y, center.z),
                                    new Vector3d(),
                                    0L
                            );
                            float size = (float) Math.max(0.05, Math.max(bb.getXsize(), Math.max(bb.getYsize(), bb.getZsize())));
                            unit.size(size);
                            if (filter.test(unit)) {
                                closestDistSq = distSq;
                                closest = new Raycast.ParticleHit(world, unit, new Vector3d(loc.x, loc.y, loc.z));
                            }
                        }
                    }
                }
            }
        }

        return closest;
    }

    @Override
    public @Nullable Raycast.EmitterHit raycastEmitters(
            @NotNull WorldUnit world,
            @NotNull Vector3d start,
            @NotNull Vector3d end,
            @NotNull Predicate<@NotNull Unit<?>> filter
    ) {
        Raycast.EmitterHit closest = null;
        double closestDistSq = Double.POSITIVE_INFINITY;
        for (ClientEmitterInstance instance : this.activeEmitters.values()) {
            if (instance.stopped) {
                continue;
            }
            Vector3d hitLoc = intersectEmitterShape(instance.config.shape(), instance.position, start, end);
            if (hitLoc != null) {
                double distSq = start.distanceSquared(hitLoc);
                if (distSq < closestDistSq) {
                    EmitterUnit unit = clientEmitterUnit(instance.config, instance.id);
                    if (filter.test(unit)) {
                        closestDistSq = distSq;
                        closest = new Raycast.EmitterHit(world, unit, hitLoc);
                    }
                }
            }
        }
        return closest;
    }

    @Override
    protected void addClientParticle(@NotNull MinecraftParticleUnit unit, boolean force) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        if (!force) {
            ParticleStatus status = minecraft.options.particles().get();
            if (status == ParticleStatus.MINIMAL) {
                return;
            }
            if (status == ParticleStatus.DECREASED && (unit.seed() & 1L) != 0L) {
                return;
            }
        }
        if (activeParticles.size() >= GLOBAL_PARTICLE_CAP) {
            activeParticles.remove(0);
        }
        activeParticles.add(unit);
        List<@NotNull MinecraftParticleUnit> spawned = new ArrayList<>();
        unit.triggerSubEmitters(ParticleBase.SubEmitter.Trigger.BIRTH, spawned::add);
        for (MinecraftParticleUnit child : spawned) {
            addClientParticle(child, force);
        }
    }

    @Override
    protected void spawnClientVanillaParticle(
            @Nullable Level level,
            @NotNull ParticleBase particle,
            @NotNull MinecraftParticleUnit unit,
            boolean force
    ) {
        Level effectiveLevel = level;
        if (effectiveLevel == null) {
            Minecraft minecraft = Minecraft.getInstance();
            effectiveLevel = minecraft != null ? minecraft.level : null;
        }
        if (effectiveLevel == null) {
            return;
        }
        ParticleOptions options = MinecraftParticle.toMinecraftOptions(particle, unit);
        if (options != null) {
            Vector3d pos = unit.position();
            Vector3d vel = unit.velocity();
            effectiveLevel.addParticle(options, force, pos.x, pos.y, pos.z, vel.x, vel.y, vel.z);
        }
    }

    @Override
    protected void addClientEmitter(
            @NotNull UUID id,
            @NotNull EmitterBase emitter,
            @NotNull Vector3d pos,
            int attachedEntityId,
            boolean force
    ) {
        ClientEmitterInstance emitterInstance = new ClientEmitterInstance(id, emitter, new Vector3d(pos), attachedEntityId, force);
        activeEmitters.put(id, emitterInstance);
        for (EmitterBase child : emitter.children()) {
            UUID childId = UUID.randomUUID();
            emitterInstance.childIds.add(childId);
            addClientEmitter(childId, child, pos, attachedEntityId, force);
        }
    }

    @Override
    protected void stopClientEmitter(@NotNull UUID id) {
        ClientEmitterInstance emitterInstance = activeEmitters.remove(id);
        if (emitterInstance != null) {
            emitterInstance.stopped = true;
            for (UUID childId : emitterInstance.childIds) {
                stopClientEmitter(childId);
            }
        }
    }

    @Override
    protected boolean isClientEmitterActive(@NotNull UUID id) {
        ClientEmitterInstance emitterInstance = activeEmitters.get(id);
        return emitterInstance != null && !emitterInstance.stopped;
    }

    @Override
    protected void clearClientParticles() {
        activeParticles.clear();
        activeEmitters.clear();
    }

    public void clear() {
        clearClientParticles();
    }

    public int activeParticleCount() {
        return activeParticles.size();
    }

    public int activeEmitterCount() {
        return activeEmitters.size();
    }

    public void spawnFromMinecraft(
            @NotNull ParticleBase particle,
            double x,
            double y,
            double z,
            double vx,
            double vy,
            double vz
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft != null ? minecraft.level : null;
        MinecraftParticleUnit unit = new MinecraftParticleUnit(
                nexo,
                particle,
                particle.role(),
                level != null ? nexo.levelToUnit(level) : null,
                new Vector3d(x, y, z),
                new Vector3d(vx, vy, vz),
                ThreadLocalRandom.current().nextLong()
        );
        addClientParticle(unit, false);
    }

    public void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return;
        }
        ClientLevel level = minecraft.level;

        Iterator<Map.Entry<UUID, ClientEmitterInstance>> emitterIt = activeEmitters.entrySet().iterator();
        while (emitterIt.hasNext()) {
            ClientEmitterInstance emitter = emitterIt.next().getValue();
            if (!emitter.tick(level)) {
                emitterIt.remove();
            }
        }

        List<@NotNull MinecraftParticleUnit> newlySpawned = new ArrayList<>();
        List<@NotNull MinecraftParticleUnit> dead = new ArrayList<>();
        for (MinecraftParticleUnit unit : activeParticles) {
            unit.tick(level, newlySpawned::add);
            if (!unit.alive()) {
                dead.add(unit);
            }
        }
        if (!dead.isEmpty()) {
            activeParticles.removeAll(dead);
        }
        for (MinecraftParticleUnit child : newlySpawned) {
            addClientParticle(child, true);
        }
    }

    public void render(@NotNull Camera camera, float partialTick) {
        if (activeParticles.isEmpty()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return;
        }
        ClientLevel level = minecraft.level;
        Vec3 camPos = camera.getPosition();
        Vector3f camLeft = camera.getLeftVector();
        Vector3f camRight = new Vector3f(-camLeft.x, -camLeft.y, -camLeft.z);
        Vector3f camUp = camera.getUpVector();

        List<@NotNull MinecraftParticleUnit> renderList = new ArrayList<>(activeParticles);
        boolean needsDistanceSort = false;
        for (MinecraftParticleUnit unit : renderList) {
            if (unit.feature().sortMode() == ParticleBase.SortMode.DISTANCE) {
                needsDistanceSort = true;
                break;
            }
        }
        if (needsDistanceSort) {
            renderList.sort(Comparator.comparingDouble((MinecraftParticleUnit u) -> {
                Vector3d p = u.renderPosition(partialTick);
                double dx = p.x - camPos.x;
                double dy = p.y - camPos.y;
                double dz = p.z - camPos.z;
                return -(dx * dx + dy * dy + dz * dz);
            }));
        }

        MultiBufferSource.BufferSource buffers = minecraft.renderBuffers().bufferSource();
        PoseStack poses = new PoseStack();

        for (MinecraftParticleUnit unit : renderList) {
            if (!unit.alive()) {
                continue;
            }
            unit.setPartialTick(partialTick);
            ParticleBase feature = unit.feature();
            Vector3d worldPos = unit.renderPosition(partialTick);
            int packedLight = feature.emissive()
                    ? LightTexture.FULL_BRIGHT
                    : LevelRenderer.getLightColor(level, BlockPos.containing(worldPos.x, worldPos.y, worldPos.z));

            Renderer<Graphics3D, ParticleUnit> customRenderer = feature.renderer();
            if (customRenderer != null) {
                renderCustom(unit, customRenderer, poses, buffers, camPos, worldPos, packedLight, partialTick);
            } else {
                renderBillboard(unit, poses, buffers, camPos, camRight, camUp, worldPos, packedLight, partialTick);
            }

            ParticleBase.Trail trail = feature.trail();
            if (trail != null) {
                renderTrail(unit, trail, poses, buffers, camPos, packedLight);
            }
        }

        buffers.endBatch();
    }

    private void sampleShape(
            @NotNull EmitterBase.Shape shape,
            @NotNull SplittableRandom random,
            @NotNull Vector3d outOffset,
            @NotNull Vector3d outDir
    ) {
        if (shape instanceof EmitterBase.Shape.MeshSurface meshSurface) {
            ModelResource resource = nexo.getResource(Resource.Type.MODEL, meshSurface.model());
            if (resource != null) {
                Model model = resource.model();
                List<Mesh> meshes = model.meshes();
                if (!meshes.isEmpty()) {
                    Mesh mesh = meshes.get(random.nextInt(meshes.size()));
                    float[] verts = mesh.vertices();
                    int vertCount = verts.length / 3;
                    if (vertCount >= 3) {
                        int tri = random.nextInt(vertCount / 3) * 9;
                        double r1 = random.nextDouble();
                        double r2 = random.nextDouble();
                        if (r1 + r2 > 1.0) {
                            r1 = 1.0 - r1;
                            r2 = 1.0 - r2;
                        }
                        double r0 = 1.0 - r1 - r2;
                        outOffset.set(
                                verts[tri] * r0 + verts[tri + 3] * r1 + verts[tri + 6] * r2,
                                verts[tri + 1] * r0 + verts[tri + 4] * r1 + verts[tri + 7] * r2,
                                verts[tri + 2] * r0 + verts[tri + 5] * r1 + verts[tri + 8] * r2
                        );
                        outDir.set(0.0, 1.0, 0.0);
                        return;
                    }
                }
            }
        }
        shape.sample(random, outOffset, outDir);
    }

    private static void renderCustom(
            @NotNull MinecraftParticleUnit unit,
            @NotNull Renderer<Graphics3D, ParticleUnit> renderer,
            @NotNull PoseStack poses,
            @NotNull MultiBufferSource buffers,
            @NotNull Vec3 camPos,
            @NotNull Vector3d worldPos,
            int packedLight,
            float partialTick
    ) {
        DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(
                (NexoMinecraft) unit.nexo(),
                poses,
                buffers,
                packedLight,
                OverlayTexture.NO_OVERLAY
        );
        try {
            graphics.depthMode(DepthMode.ENABLED);
            graphics.pushMatrix();
            graphics.translate(
                    (float) (worldPos.x - camPos.x),
                    (float) (worldPos.y - camPos.y),
                    (float) (worldPos.z - camPos.z)
            );
            Vector3f rot = unit.renderRotation(partialTick);
            if (rot.x != 0.0F) {
                graphics.rotate((float) Math.toDegrees(rot.x), 1.0F, 0.0F, 0.0F);
            }
            if (rot.y != 0.0F) {
                graphics.rotate((float) Math.toDegrees(rot.y), 0.0F, 1.0F, 0.0F);
            }
            if (rot.z != 0.0F) {
                graphics.rotate((float) Math.toDegrees(rot.z), 0.0F, 0.0F, 1.0F);
            }
            Vector3f scale = unit.scale();
            graphics.scale(scale.x, scale.y, scale.z);
            renderer.render(unit, graphics);
            graphics.popMatrix();
        } finally {
            graphics.finish();
        }
    }

    private static void renderBillboard(
            @NotNull MinecraftParticleUnit unit,
            @NotNull PoseStack poses,
            @NotNull MultiBufferSource buffers,
            @NotNull Vec3 camPos,
            @NotNull Vector3f camRight,
            @NotNull Vector3f camUp,
            @NotNull Vector3d worldPos,
            int packedLight,
            float partialTick
    ) {
        ParticleBase feature = unit.feature();
        Vector3f scale = unit.scale();
        float halfW = scale.x * 0.5F;
        float halfH = scale.y * 0.5F;
        if (halfW <= 0.0F || halfH <= 0.0F) {
            return;
        }

        float cx = (float) (worldPos.x - camPos.x);
        float cy = (float) (worldPos.y - camPos.y);
        float cz = (float) (worldPos.z - camPos.z);

        Vector3f right = new Vector3f();
        Vector3f up = new Vector3f();
        computeBasis(feature, unit, camRight, camUp, cx, cy, cz, partialTick, right, up);

        if (feature.billboard() == ParticleBase.Billboard.VELOCITY) {
            float speed = (float) unit.velocity().length();
            halfH *= Math.max(0.1F, feature.stretchedLengthScale() + speed * feature.stretchedSpeedScale());
        }

        float rx = right.x * halfW;
        float ry = right.y * halfW;
        float rz = right.z * halfW;
        float ux = up.x * halfH;
        float uy = up.y * halfH;
        float uz = up.z * halfH;

        float u0 = 0.0F;
        float v0 = 0.0F;
        float u1 = 1.0F;
        float v1 = 1.0F;
        ParticleBase.SpriteSheet sheet = feature.spriteSheet();
        if (sheet != null) {
            float[] uv = new float[4];
            sheet.uv(sheet.frameIndex(unit.progress(), unit.random01()), uv);
            u0 = uv[0];
            v0 = uv[1];
            u1 = uv[2];
            v1 = uv[3];
        }

        Material<?> material = feature.material();
        Key<Key.RenderLayer> translucentLayer = unit.nexo().minecraft().renderLayers().translucent();
        boolean translucent = material == null || material.blendMode() != BlendMode.DISABLED || (translucentLayer != null && translucentLayer.equals(material.layer()));
        boolean textured = material != null && material.location() != null;

        int argb = unit.color();
        float a = ((argb >>> 24) & 0xFF) / 255.0F;
        float r = ((argb >>> 16) & 0xFF) / 255.0F;
        float g = ((argb >>> 8) & 0xFF) / 255.0F;
        float b = (argb & 0xFF) / 255.0F;

        DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(
                (NexoMinecraft) unit.nexo(),
                poses,
                buffers,
                packedLight,
                OverlayTexture.NO_OVERLAY
        );
        try {
            graphics.depthMode(translucent ? DepthMode.READ_ONLY : DepthMode.ENABLED);
            if (material != null) {
                graphics.bindMaterial(material);
            } else {
                graphics.bindMaterial(new Material<>(null, new float[]{1.0F, 1.0F, 1.0F, 1.0F}, CullMode.DISABLED, BlendMode.ALPHA, unit.nexo().minecraft().renderLayers().translucent()));
            }
            graphics.begin(PrimitiveType.QUADS, textured ? VertexLayout.POSITION_COLOR_TEX : VertexLayout.POSITION_COLOR);
            if (textured) {
                graphics.vertex(cx - rx - ux, cy - ry - uy, cz - rz - uz, r, g, b, a, u0, v1);
                graphics.vertex(cx + rx - ux, cy + ry - uy, cz + rz - uz, r, g, b, a, u1, v1);
                graphics.vertex(cx + rx + ux, cy + ry + uy, cz + rz + uz, r, g, b, a, u1, v0);
                graphics.vertex(cx - rx + ux, cy - ry + uy, cz - rz + uz, r, g, b, a, u0, v0);
            } else {
                graphics.vertex(cx - rx - ux, cy - ry - uy, cz - rz - uz, r, g, b, a);
                graphics.vertex(cx + rx - ux, cy + ry - uy, cz + rz - uz, r, g, b, a);
                graphics.vertex(cx + rx + ux, cy + ry + uy, cz + rz + uz, r, g, b, a);
                graphics.vertex(cx - rx + ux, cy - ry + uy, cz - rz + uz, r, g, b, a);
            }
            graphics.end();
        } finally {
            graphics.finish();
        }
    }

    private static void computeBasis(
            @NotNull ParticleBase feature,
            @NotNull MinecraftParticleUnit unit,
            @NotNull Vector3f camRight,
            @NotNull Vector3f camUp,
            float cx,
            float cy,
            float cz,
            float partialTick,
            @NotNull Vector3f outRight,
            @NotNull Vector3f outUp
    ) {
        ParticleBase.Billboard mode = feature.billboard();
        Vector3f toCam = new Vector3f(-cx, -cy, -cz);
        if (toCam.lengthSquared() < 1.0E-6F) {
            toCam.set(0.0F, 0.0F, 1.0F);
        } else {
            toCam.normalize();
        }

        switch (mode) {
            case CAMERA -> {
                outRight.set(camRight);
                outUp.set(camUp);
            }
            case AXIS_Y -> {
                outUp.set(0.0F, 1.0F, 0.0F);
                outRight.set(outUp).cross(toCam);
                if (outRight.lengthSquared() < 1.0E-6F) {
                    outRight.set(1.0F, 0.0F, 0.0F);
                } else {
                    outRight.normalize();
                }
            }
            case AXIS_X -> {
                outUp.set(1.0F, 0.0F, 0.0F);
                outRight.set(outUp).cross(toCam);
                if (outRight.lengthSquared() < 1.0E-6F) {
                    outRight.set(0.0F, 0.0F, 1.0F);
                } else {
                    outRight.normalize();
                }
            }
            case AXIS_Z -> {
                outUp.set(0.0F, 0.0F, 1.0F);
                outRight.set(outUp).cross(toCam);
                if (outRight.lengthSquared() < 1.0E-6F) {
                    outRight.set(1.0F, 0.0F, 0.0F);
                } else {
                    outRight.normalize();
                }
            }
            case VELOCITY -> {
                Vector3d vel = unit.velocity();
                if (vel.lengthSquared() > 1.0E-8) {
                    outUp.set((float) vel.x, (float) vel.y, (float) vel.z).normalize();
                } else {
                    outUp.set(camUp);
                }
                outRight.set(outUp).cross(toCam);
                if (outRight.lengthSquared() < 1.0E-6F) {
                    outRight.set(camRight);
                } else {
                    outRight.normalize();
                }
            }
            case WORLD -> {
                outRight.set(1.0F, 0.0F, 0.0F);
                outUp.set(0.0F, 0.0F, 1.0F);
            }
        }

        float roll = unit.renderRotation(partialTick).z;
        if (roll != 0.0F && mode != ParticleBase.Billboard.VELOCITY) {
            float cos = (float) Math.cos(roll);
            float sin = (float) Math.sin(roll);
            float rX = outRight.x * cos - outUp.x * sin;
            float rY = outRight.y * cos - outUp.y * sin;
            float rZ = outRight.z * cos - outUp.z * sin;
            float uX = outRight.x * sin + outUp.x * cos;
            float uY = outRight.y * sin + outUp.y * cos;
            float uZ = outRight.z * sin + outUp.z * cos;
            outRight.set(rX, rY, rZ);
            outUp.set(uX, uY, uZ);
        }
    }

    private static void renderTrail(
            @NotNull MinecraftParticleUnit unit,
            @NotNull ParticleBase.Trail trail,
            @NotNull PoseStack poses,
            @NotNull MultiBufferSource buffers,
            @NotNull Vec3 camPos,
            int packedLight
    ) {
        List<ParticleUnit.@NotNull TrailPoint> points = unit.trail();
        if (points.size() < 2) {
            return;
        }
        Material<?> material = trail.material() != null ? trail.material() : unit.feature().material();
        boolean textured = material != null && material.location() != null;

        DynamicMinecraftGraphics3D graphics = new DynamicMinecraftGraphics3D(
                (NexoMinecraft) unit.nexo(),
                poses,
                buffers,
                packedLight,
                OverlayTexture.NO_OVERLAY
        );
        try {
            graphics.depthMode(DepthMode.READ_ONLY);
            if (material != null) {
                graphics.bindMaterial(material);
            } else {
                graphics.bindMaterial(new Material<>(null, new float[]{1.0F, 1.0F, 1.0F, 1.0F}, CullMode.DISABLED, BlendMode.ALPHA, unit.nexo().minecraft().renderLayers().translucent()));
            }
            graphics.begin(PrimitiveType.QUADS, textured ? VertexLayout.POSITION_COLOR_TEX : VertexLayout.POSITION_COLOR);
            int count = points.size();
            FloatCurve widthCurve = trail.widthOverTrail();
            Gradient colorGrad = trail.colorOverTrail();

            for (int i = 0; i < count - 1; i++) {
                ParticleUnit.TrailPoint p0 = points.get(i);
                ParticleUnit.TrailPoint p1 = points.get(i + 1);
                float t0 = 1.0F - ((float) i / (float) (count - 1));
                float t1 = 1.0F - ((float) (i + 1) / (float) (count - 1));

                float w0 = p0.width() * 0.5F * (widthCurve != null ? widthCurve.sample(t0) : 1.0F);
                float w1 = p1.width() * 0.5F * (widthCurve != null ? widthCurve.sample(t1) : 1.0F);

                int c0 = trailColor(trail, p0.color(), colorGrad, t0);
                int c1 = trailColor(trail, p1.color(), colorGrad, t1);

                float x0 = (float) (p0.position().x - camPos.x);
                float y0 = (float) (p0.position().y - camPos.y);
                float z0 = (float) (p0.position().z - camPos.z);
                float x1 = (float) (p1.position().x - camPos.x);
                float y1 = (float) (p1.position().y - camPos.y);
                float z1 = (float) (p1.position().z - camPos.z);

                Vector3f tangent = new Vector3f(x1 - x0, y1 - y0, z1 - z0);
                if (tangent.lengthSquared() < 1.0E-6F) {
                    continue;
                }
                tangent.normalize();
                Vector3f toCam = new Vector3f(-x0, -y0, -z0);
                if (toCam.lengthSquared() < 1.0E-6F) {
                    toCam.set(0.0F, 0.0F, 1.0F);
                } else {
                    toCam.normalize();
                }
                Vector3f side = new Vector3f(tangent).cross(toCam);
                if (side.lengthSquared() < 1.0E-6F) {
                    side.set(0.0F, 1.0F, 0.0F);
                } else {
                    side.normalize();
                }

                float r0 = ((c0 >>> 16) & 0xFF) / 255.0F;
                float g0 = ((c0 >>> 8) & 0xFF) / 255.0F;
                float b0 = (c0 & 0xFF) / 255.0F;
                float a0 = ((c0 >>> 24) & 0xFF) / 255.0F;
                float r1 = ((c1 >>> 16) & 0xFF) / 255.0F;
                float g1 = ((c1 >>> 8) & 0xFF) / 255.0F;
                float b1 = (c1 & 0xFF) / 255.0F;
                float a1 = ((c1 >>> 24) & 0xFF) / 255.0F;

                if (textured) {
                    graphics.vertex(x0 - side.x * w0, y0 - side.y * w0, z0 - side.z * w0, r0, g0, b0, a0, t0, 0.0F);
                    graphics.vertex(x0 + side.x * w0, y0 + side.y * w0, z0 + side.z * w0, r0, g0, b0, a0, t0, 1.0F);
                    graphics.vertex(x1 + side.x * w1, y1 + side.y * w1, z1 + side.z * w1, r1, g1, b1, a1, t1, 1.0F);
                    graphics.vertex(x1 - side.x * w1, y1 - side.y * w1, z1 - side.z * w1, r1, g1, b1, a1, t1, 0.0F);
                } else {
                    graphics.vertex(x0 - side.x * w0, y0 - side.y * w0, z0 - side.z * w0, r0, g0, b0, a0);
                    graphics.vertex(x0 + side.x * w0, y0 + side.y * w0, z0 + side.z * w0, r0, g0, b0, a0);
                    graphics.vertex(x1 + side.x * w1, y1 + side.y * w1, z1 + side.z * w1, r1, g1, b1, a1);
                    graphics.vertex(x1 - side.x * w1, y1 - side.y * w1, z1 - side.z * w1, r1, g1, b1, a1);
                }
            }
            graphics.end();
        } finally {
            graphics.finish();
        }
    }

    private static int trailColor(@NotNull ParticleBase.Trail trail, int particleColor, @Nullable Gradient gradient, float t) {
        int base = trail.inheritParticleColor() ? particleColor : 0xFFFFFFFF;
        if (gradient == null) {
            return base;
        }
        return Gradient.multiply(base, gradient.sample(t));
    }

    private static @Nullable Vector3d intersectEmitterShape(
            @NotNull EmitterBase.Shape shape,
            @NotNull Vector3d origin,
            @NotNull Vector3d start,
            @NotNull Vector3d end
    ) {
        return switch (shape) {
            case EmitterBase.Shape.Point ignored -> intersectSphere(origin, 0.15, start, end);
            case EmitterBase.Shape.Sphere sphere -> intersectSphere(origin, Math.max(0.15, sphere.radius()), start, end);
            case EmitterBase.Shape.Hemisphere hemisphere -> {
                double radius = Math.max(0.15, hemisphere.radius());
                Vector3d hit = intersectSphere(origin, radius, start, end);
                if (hit != null && hit.y >= origin.y) {
                    yield hit;
                }
                yield intersectDisk(origin, radius, start, end);
            }
            case EmitterBase.Shape.Box box -> {
                double hx = Math.max(0.05, box.halfExtents().x);
                double hy = Math.max(0.05, box.halfExtents().y);
                double hz = Math.max(0.05, box.halfExtents().z);
                yield intersectAabb(new AABB(origin.x - hx, origin.y - hy, origin.z - hz, origin.x + hx, origin.y + hy, origin.z + hz), start, end);
            }
            case EmitterBase.Shape.Cone cone -> {
                double length = Math.max(0.15, cone.length());
                double topRadius = Math.max(0.15, cone.radius() + length * Math.tan(Math.toRadians(cone.angleDegrees())));
                yield intersectAabb(new AABB(origin.x - topRadius, origin.y, origin.z - topRadius, origin.x + topRadius, origin.y + length, origin.z + topRadius), start, end);
            }
            case EmitterBase.Shape.Circle circle -> intersectDisk(origin, Math.max(0.15, circle.radius()), start, end);
            case EmitterBase.Shape.Line line -> {
                Vector3d a = new Vector3d(origin).add(line.start().x, line.start().y, line.start().z);
                Vector3d b = new Vector3d(origin).add(line.end().x, line.end().y, line.end().z);
                yield intersectCapsule(a, b, 0.15, start, end);
            }
            case EmitterBase.Shape.MeshSurface ignored -> intersectAabb(new AABB(origin.x - 0.5, origin.y - 0.5, origin.z - 0.5, origin.x + 0.5, origin.y + 0.5, origin.z + 0.5), start, end);
        };
    }

    private static @Nullable Vector3d intersectAabb(@NotNull AABB box, @NotNull Vector3d start, @NotNull Vector3d end) {
        Vec3 from = new Vec3(start.x, start.y, start.z);
        Vec3 to = new Vec3(end.x, end.y, end.z);
        Optional<Vec3> hit = box.contains(from) ? Optional.of(from) : box.clip(from, to);
        return hit.map(v -> new Vector3d(v.x, v.y, v.z)).orElse(null);
    }

    private static @Nullable Vector3d intersectSphere(
            @NotNull Vector3d center,
            double radius,
            @NotNull Vector3d start,
            @NotNull Vector3d end
    ) {
        double dx = end.x - start.x;
        double dy = end.y - start.y;
        double dz = end.z - start.z;
        double lenSq = dx * dx + dy * dy + dz * dz;
        double fx = start.x - center.x;
        double fy = start.y - center.y;
        double fz = start.z - center.z;
        double c = fx * fx + fy * fy + fz * fz - radius * radius;
        if (c <= 0.0) {
            return new Vector3d(start);
        }
        if (lenSq <= 1.0E-12) {
            return null;
        }
        double b = 2.0 * (fx * dx + fy * dy + fz * dz);
        double discriminant = b * b - 4.0 * lenSq * c;
        if (discriminant < 0.0) {
            return null;
        }
        double t = (-b - Math.sqrt(discriminant)) / (2.0 * lenSq);
        if (t < 0.0 || t > 1.0) {
            return null;
        }
        return new Vector3d(start.x + dx * t, start.y + dy * t, start.z + dz * t);
    }

    private static @Nullable Vector3d intersectDisk(
            @NotNull Vector3d center,
            double radius,
            @NotNull Vector3d start,
            @NotNull Vector3d end
    ) {
        double dy = end.y - start.y;
        if (Math.abs(dy) < 1.0E-9) {
            if (Math.abs(start.y - center.y) > 0.05) {
                return null;
            }
            return intersectSphere(center, radius, start, end);
        }
        double t = (center.y - start.y) / dy;
        if (t < 0.0 || t > 1.0) {
            return null;
        }
        double hx = start.x + (end.x - start.x) * t;
        double hz = start.z + (end.z - start.z) * t;
        double rx = hx - center.x;
        double rz = hz - center.z;
        if (rx * rx + rz * rz <= radius * radius) {
            return new Vector3d(hx, center.y, hz);
        }
        return null;
    }

    private static @Nullable Vector3d intersectCapsule(
            @NotNull Vector3d a,
            @NotNull Vector3d b,
            double radius,
            @NotNull Vector3d start,
            @NotNull Vector3d end
    ) {
        double bestDistSq = Double.POSITIVE_INFINITY;
        Vector3d bestPoint = null;
        int steps = 16;
        for (int i = 0; i <= steps; i++) {
            double u = i / (double) steps;
            Vector3d sample = new Vector3d(
                    a.x + (b.x - a.x) * u,
                    a.y + (b.y - a.y) * u,
                    a.z + (b.z - a.z) * u
            );
            Vector3d hit = intersectSphere(sample, radius, start, end);
            if (hit != null) {
                double distSq = start.distanceSquared(hit);
                if (distSq < bestDistSq) {
                    bestDistSq = distSq;
                    bestPoint = hit;
                }
            }
        }
        return bestPoint;
    }

    private final class ClientEmitterInstance {

        private final @NotNull UUID id;
        private final @NotNull EmitterBase config;
        private final @NotNull Vector3d position;
        private final @NotNull Vector3d lastPosition;
        private final int attachedEntityId;
        private final boolean force;
        private final @NotNull SplittableRandom random;
        private final @NotNull List<@NotNull UUID> childIds = new ArrayList<>();
        private final @NotNull List<@NotNull MinecraftParticleUnit> ownedParticles = new ArrayList<>();
        private int elapsedTicks = 0;
        private float timeAccumulator = 0.0F;
        private float distanceAccumulator = 0.0F;
        private boolean stopped = false;

        private ClientEmitterInstance(
                @NotNull UUID id,
                @NotNull EmitterBase config,
                @NotNull Vector3d position,
                int attachedEntityId,
                boolean force
        ) {
            this.id = id;
            this.config = config;
            this.position = position;
            this.lastPosition = new Vector3d(position);
            this.attachedEntityId = attachedEntityId;
            this.force = force;
            this.random = new SplittableRandom(id.getMostSignificantBits() ^ id.getLeastSignificantBits());
        }

        private boolean tick(@NotNull ClientLevel level) {
            if (stopped) {
                return false;
            }
            if (attachedEntityId >= 0) {
                Entity entity = level.getEntity(attachedEntityId);
                if (entity == null || !entity.isAlive()) {
                    stopped = true;
                    return false;
                }
                position.set(entity.getX(), entity.getY(), entity.getZ());
            }

            Vector3d delta = new Vector3d(position).sub(lastPosition);
            double moved = delta.length();
            lastPosition.set(position);

            ownedParticles.removeIf(p -> !p.alive());
            if (config.simulationSpace() == ParticleBase.Space.LOCAL && moved > 1.0E-8) {
                for (MinecraftParticleUnit p : ownedParticles) {
                    p.applyOffset(delta);
                }
            }

            if (elapsedTicks < config.startDelayTicks()) {
                elapsedTicks++;
                return true;
            }

            int activeTick = elapsedTicks - config.startDelayTicks();
            int cycleTick = config.looping() ? (activeTick % config.durationTicks()) : activeTick;
            if (!config.looping() && activeTick >= config.durationTicks()) {
                stopped = true;
                return false;
            }

            ParticleBase particleFeature = nexo.getFeature(Feature.Type.PARTICLE, config.particle());
            if (particleFeature != null) {
                int toSpawn = 0;
                if (config.rateOverTime() > 0.0F) {
                    timeAccumulator += config.rateOverTime();
                    int whole = (int) Math.floor(timeAccumulator);
                    timeAccumulator -= whole;
                    toSpawn += whole;
                }
                if (config.rateOverDistance() > 0.0F && moved > 0.0) {
                    distanceAccumulator += (float) (moved * config.rateOverDistance());
                    int whole = (int) Math.floor(distanceAccumulator);
                    distanceAccumulator -= whole;
                    toSpawn += whole;
                }
                for (EmitterBase.Burst burst : config.bursts()) {
                    if (shouldFireBurst(burst, cycleTick)) {
                        if (burst.probability() >= 1.0F || random.nextFloat() <= burst.probability()) {
                            int span = burst.maxCount() - burst.minCount();
                            toSpawn += burst.minCount() + (span > 0 ? random.nextInt(span + 1) : 0);
                        }
                    }
                }
                for (int i = 0; i < toSpawn && ownedParticles.size() < config.maxParticles(); i++) {
                    spawnOne(level, particleFeature);
                }
            }

            elapsedTicks++;
            return true;
        }

        private void spawnOne(@NotNull ClientLevel level, @NotNull ParticleBase feature) {
            Vector3d shapeOffset = new Vector3d();
            Vector3d shapeDir = new Vector3d();
            sampleShape(config.shape(), random, shapeOffset, shapeDir);
            double speed = feature.speed().sample(0.0F, random.nextFloat());
            Vector3d pos = new Vector3d(position).add(shapeOffset);
            Vector3d vel = new Vector3d(shapeDir).mul(speed);
            MinecraftParticleUnit unit = new MinecraftParticleUnit(
                    nexo,
                    feature,
                    feature.role(),
                    nexo.levelToUnit(level),
                    pos,
                    vel,
                    random.nextLong()
            );
            unit.setEmitterOrigin(position);
            if (!config.forceFields().isEmpty()) {
                unit.addForceFields(config.forceFields());
            }
            if (feature instanceof MinecraftParticle) {
                spawnClientVanillaParticle(level, feature, unit, force);
            } else {
                ownedParticles.add(unit);
                addClientParticle(unit, force);
            }
        }

        private static boolean shouldFireBurst(@NotNull EmitterBase.Burst burst, int cycleTick) {
            if (cycleTick < burst.delayTicks()) {
                return false;
            }
            int offset = cycleTick - burst.delayTicks();
            if (burst.cycles() == 1 || burst.intervalTicks() <= 0) {
                return offset == 0;
            }
            if (offset % burst.intervalTicks() != 0) {
                return false;
            }
            int cycleIndex = offset / burst.intervalTicks();
            return cycleIndex < burst.cycles();
        }

    }

}
