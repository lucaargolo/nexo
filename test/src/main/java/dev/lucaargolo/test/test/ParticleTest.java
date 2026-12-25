package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.ParticleSpawnEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleEmitter;
import dev.lucaargolo.nexo.api.feature.particle.SimpleParticle;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.image.Image;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.Curve;
import dev.lucaargolo.nexo.api.util.math.DoubleCurve;
import dev.lucaargolo.nexo.api.util.math.DoubleRange;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.nexo.api.util.math.FloatRange;
import dev.lucaargolo.nexo.api.util.math.Gradient;
import dev.lucaargolo.nexo.api.util.math.Range;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ImageAssertions;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.SplittableRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public final class ParticleTest {

    public static final Location SPARK_PARTICLE = NexoTestMod.id("spark_particle");
    public static final Location TRAIL_PARTICLE = NexoTestMod.id("trail_particle");
    public static final Location CUSTOM_RENDER_PARTICLE = NexoTestMod.id("custom_render_particle");
    public static final Location VISUAL_UNTEXTURED_PARTICLE = NexoTestMod.id("visual_untextured_particle");
    public static final Location VISUAL_ALPHA_PARTICLE = NexoTestMod.id("visual_alpha_particle");
    public static final Location VISUAL_ADDITIVE_PARTICLE = NexoTestMod.id("visual_additive_particle");
    public static final Location VISUAL_SPRITESHEET_PARTICLE = NexoTestMod.id("visual_spritesheet_particle");
    public static final Location VISUAL_RIBBON_PARTICLE = NexoTestMod.id("visual_ribbon_particle");
    public static final Location VISUAL_WORLD_DECAL_PARTICLE = NexoTestMod.id("visual_world_decal_particle");
    public static final Location PARTICLE_CHARGE_DATA = NexoTestMod.id("particle_charge");
    public static final Feature.Tag VFX_TAG = Feature.Tag.of(NexoTestMod.id("vfx_particle"));

    private ParticleTest() {

    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        IntegerData chargeData = nexo.registerFeature(new IntegerData(1), PARTICLE_CHARGE_DATA);

        ParticleBase sparkParticle = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ADD)
                .lifetime(10, 20)
                .speed(0.1F, 0.3F)
                .size(0.15F, 0.3F)
                .color(0xFFFFAA00)
                .gravity(0.02F)
                .drag(0.05F)
                .emissive(true)
                .billboard(ParticleBase.Billboard.VELOCITY)
                .stretched(2.0F, 1.0F)
                .sizeOverLifetime(FloatCurve.linear(1.0F, 0.0F))
                .colorOverLifetime(Gradient.fadeOut(0xFFFFFFFF))
                .noise(ParticleBase.Noise.of(0.02F, 1.5F, 0.1F, 2))
                .collision(ParticleBase.Collision.bounce(0.6F, 0.2F))
                .sortMode(ParticleBase.SortMode.DISTANCE)
                .data(chargeData)
                .tag(VFX_TAG)
                .build(), SPARK_PARTICLE);

        ParticleBase trailParticle = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                .lifetime(30)
                .size(0.25F)
                .color(0xFF44CCFF)
                .spriteSheet(ParticleBase.SpriteSheet.grid(2, 2))
                .trail(ParticleBase.Trail.builder()
                        .maxPoints(12)
                        .minVertexDistance(0.1F)
                        .widthOverTrail(FloatCurve.linear(1.0F, 0.0F))
                        .colorOverTrail(Gradient.fadeOut(0xFFFFFFFF))
                        .build())
                .subEmitter(ParticleBase.SubEmitter.of(ParticleBase.SubEmitter.Trigger.DEATH, SPARK_PARTICLE, 3))
                .build(), TRAIL_PARTICLE);

        ParticleBase customRenderParticle = nexo.registerFeature(SimpleParticle.builder()
                .lifetime(200)
                .size(0.55F)
                .emissive(true)
                .renderer((unit, g) -> {
                    g.rotate(25.0F, 1.0F, 0.0F, 0.0F);
                    g.rotate(35.0F, 0.0F, 1.0F, 0.0F);
                    g.color(1.0F, 0.2F, 0.8F, 1.0F);
                    g.drawCube(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F);
                })
                .build(), CUSTOM_RENDER_PARTICLE);

        ParticleBase visualUntextured = nexo.registerFeature(SimpleParticle.builder()
                .lifetime(200)
                .size(0.65F)
                .color(0xFF00DDFF)
                .emissive(true)
                .billboard(ParticleBase.Billboard.CAMERA)
                .build(), VISUAL_UNTEXTURED_PARTICLE);

        ParticleBase visualAlpha = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                .lifetime(200)
                .size(0.65F)
                .color(0xFFFFFFFF)
                .emissive(true)
                .billboard(ParticleBase.Billboard.CAMERA)
                .build(), VISUAL_ALPHA_PARTICLE);

        ParticleBase visualAdditive = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ADD)
                .lifetime(200)
                .size(0.7F)
                .color(0xFFFF8800)
                .emissive(true)
                .billboard(ParticleBase.Billboard.CAMERA)
                .build(), VISUAL_ADDITIVE_PARTICLE);

        ParticleBase visualSpriteSheet = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                .lifetime(200)
                .size(0.65F)
                .color(0xFFFFFFFF)
                .emissive(true)
                .billboard(ParticleBase.Billboard.CAMERA)
                .spriteSheet(ParticleBase.SpriteSheet.grid(2, 2))
                .build(), VISUAL_SPRITESHEET_PARTICLE);

        ParticleBase visualRibbon = nexo.registerFeature(SimpleParticle.builder()
                .lifetime(200)
                .size(0.4F)
                .color(0xFF44CCFF)
                .emissive(true)
                .billboard(ParticleBase.Billboard.VELOCITY)
                .stretched(1.5F, 1.0F)
                .trail(ParticleBase.Trail.builder()
                        .maxPoints(24)
                        .minVertexDistance(0.08F)
                        .widthMultiplier(1.0F)
                        .widthOverTrail(FloatCurve.linear(1.0F, 0.1F))
                        .colorOverTrail(Gradient.fadeOut(0xFFFFFFFF))
                        .build())
                .build(), VISUAL_RIBBON_PARTICLE);

        ParticleBase visualWorldDecal = nexo.registerFeature(SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                .lifetime(200)
                .size(1.1F)
                .color(0xFF66FF88)
                .emissive(true)
                .billboard(ParticleBase.Billboard.WORLD)
                .build(), VISUAL_WORLD_DECAL_PARTICLE);

        // 1. Loading & pure math/module verification
        nexo.registerFeature(SimpleTest.loading()
                .onLoad(ctx -> {
                    TestAssertions.assertEquals(sparkParticle, nexo.getFeature(Feature.Type.PARTICLE, SPARK_PARTICLE), "Spark particle must be registered");
                    TestAssertions.assertEquals(trailParticle, nexo.getFeature(Feature.Type.PARTICLE, TRAIL_PARTICLE), "Trail particle must be registered");
                    TestAssertions.assertEquals(customRenderParticle, nexo.getFeature(Feature.Type.PARTICLE, CUSTOM_RENDER_PARTICLE), "Custom render particle must be registered");
                    TestAssertions.assertTrue(sparkParticle.is(VFX_TAG), "Spark particle must carry VFX_TAG");

                    ParticleBase vanillaFlame = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "flame"));
                    ParticleBase vanillaDust = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "dust"));
                    TestAssertions.assertNotNull(vanillaFlame, "Vanilla minecraft:flame particle must be indexed");
                    TestAssertions.assertNotNull(vanillaDust, "Vanilla minecraft:dust particle must be indexed");

                    // Curves & ranges
                    FloatCurve linear = Curve.linear(0.0F, 10.0F);
                    TestAssertions.assertEquals(5.0F, linear.sample(0.5F), "Linear curve midpoint");
                    FloatCurve bell = Curve.bell(2.0F);
                    TestAssertions.assertEquals(2.0F, bell.sample(0.5F), "Bell curve peak");
                    FloatRange range = Range.between(2.0F, 6.0F);
                    TestAssertions.assertEquals(4.0F, range.sample(0.0F, 0.5F), "FloatRange midpoint");
                    DoubleCurve doubleLinear = Curve.linear(0.0, 20.0);
                    TestAssertions.assertEquals(10.0, doubleLinear.sample(0.5), "DoubleCurve midpoint");
                    DoubleRange doubleRange = Range.between(4.0, 12.0);
                    TestAssertions.assertEquals(8.0, doubleRange.sample(0.0, 0.5), "DoubleRange midpoint");

                    // Gradient
                    Gradient fade = Gradient.fadeOut(0xFFFF0000);
                    TestAssertions.assertEquals(0xFFFF0000, fade.sample(0.0F), "FadeOut start");
                    TestAssertions.assertEquals(0x00FF0000, fade.sample(1.0F), "FadeOut end");

                    // SpriteSheet UVs
                    ParticleBase.SpriteSheet sheet = ParticleBase.SpriteSheet.grid(2, 2);
                    float[] uv = new float[4];
                    sheet.uv(3, uv);
                    TestAssertions.assertEquals(0.5F, uv[0], "SpriteSheet col 1 u0");
                    TestAssertions.assertEquals(0.5F, uv[1], "SpriteSheet row 1 v0");
                    TestAssertions.assertEquals(1.0F, uv[2], "SpriteSheet col 1 u1");
                    TestAssertions.assertEquals(1.0F, uv[3], "SpriteSheet row 1 v1");

                    // Shapes & force fields
                    SplittableRandom rng = new SplittableRandom(42L);
                    Vector3d offset = new Vector3d();
                    Vector3d dir = new Vector3d();
                    ParticleEmitter.Shape.sphere(2.0F, 0.0F).sample(rng, offset, dir);
                    TestAssertions.assertTrue(Math.abs(offset.length() - 2.0) < 0.01, "Sphere shell offset must lie on radius");
                    ParticleEmitter.Shape.hemisphere(1.0F).sample(rng, offset, dir);
                    TestAssertions.assertTrue(offset.y >= 0.0 && dir.y >= 0.0, "Hemisphere must emit in +Y");

                    Vector3d accel = new Vector3d();
                    ParticleEmitter.ForceField.point(new Vector3d(0, 0, 0), 1.0F, 5.0F).apply(new Vector3d(2, 0, 0), new Vector3d(0, 0, 0), accel);
                    TestAssertions.assertTrue(accel.x < 0.0, "Positive point force must attract toward origin");

                    // ParticleUnit data
                    ParticleUnit unit = nexo.unit(sparkParticle);
                    TestAssertions.assertEquals(1, unit.getData(chargeData), "Initial particle data value");
                    unit.setData(chargeData, 7);
                    TestAssertions.assertEquals(7, unit.getData(chargeData), "Updated particle data value");
                })
                .build(), NexoTestMod.id("particle_loading"));

        // 2. Runtime spawning, events, vanilla interop, and Shuriken emitters
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onServer(ctx -> {
                    WorldUnit world = ctx.world();
                    EntityUnit player = ctx.player();
                    TestAssertions.assertNotNull(player, "Multiplayer test must provide player");

                    AtomicInteger seen = new AtomicInteger();
                    AtomicBoolean cancelNext = new AtomicBoolean(false);
                    Predicate<ParticleSpawnEvent> listener = event -> {
                        seen.incrementAndGet();
                        if (cancelNext.get()) {
                            return false;
                        }
                        event.size(0.5F);
                        event.lifetime(25);
                        return true;
                    };

                    nexo.on(ParticleSpawnEvent.class, listener);
                    try {
                        Vector3d pos = player.position().add(0.0, 1.5, 0.0);
                        ParticleUnit spawned = world.spawnParticle(sparkParticle, pos, new Vector3d(0.0, 0.1, 0.0), 4, new Vector3d(0.2, 0.2, 0.2));
                        TestAssertions.assertNotNull(spawned, "WorldUnit.spawnParticle must return ParticleUnit");
                        TestAssertions.assertEquals(0.5F, spawned.size(), "ParticleSpawnEvent size override must apply");
                        TestAssertions.assertEquals(25, spawned.lifetime(), "ParticleSpawnEvent lifetime override must apply");

                        ParticleUnit trailSpawned = nexo.spawnParticle(player, trailParticle, pos);
                        TestAssertions.assertNotNull(trailSpawned, "Nexo.spawnParticle(player, ...) must return ParticleUnit");

                        ParticleUnit customSpawned = nexo.spawnParticle(world, customRenderParticle, pos);
                        TestAssertions.assertNotNull(customSpawned, "Nexo.spawnParticle(world, ...) must return ParticleUnit");

                        // Vanilla particle bridge (simple + parameterized + emitter)
                        ParticleBase vanillaFlame = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "flame"));
                        ParticleBase vanillaDust = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "dust"));
                        ParticleBase vanillaEffect = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "entity_effect"));
                        ParticleBase vanillaBlock = nexo.getFeature(Feature.Type.PARTICLE, Location.of("minecraft", "block"));
                        TestAssertions.assertNotNull(vanillaFlame, "minecraft:flame must exist");
                        TestAssertions.assertNotNull(vanillaDust, "minecraft:dust must exist");
                        TestAssertions.assertNotNull(vanillaEffect, "minecraft:entity_effect must exist");
                        TestAssertions.assertNotNull(vanillaBlock, "minecraft:block must exist");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaFlame, pos, new Vector3d(0.0, 0.05, 0.0)), "Spawning vanilla flame with directional velocity must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaDust, pos), "Spawning vanilla dust must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaEffect, pos), "Spawning vanilla entity_effect must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaBlock, pos), "Spawning vanilla block must succeed");

                        // Reject client->server
                        TestAssertions.assertTrue(nexo.spawnParticle(PacketReceiver.server(), sparkParticle, pos) == null, "spawnParticle to server must return null");

                        // Cancellation
                        cancelNext.set(true);
                        TestAssertions.assertTrue(world.spawnParticle(sparkParticle, pos) == null, "Cancelled ParticleSpawnEvent must return null");
                        TestAssertions.assertEquals(8, seen.get(), "All 8 valid particle spawns must emit ParticleSpawnEvent");

                        // Shuriken emitter (world + entity-attached + child + force field)
                        ParticleEmitter compoundEmitter = ParticleEmitter.builder(sparkParticle)
                                .duration(40)
                                .looping(false)
                                .rateOverTime(2.0F)
                                .burst(ParticleEmitter.Burst.of(0, 5))
                                .shape(ParticleEmitter.Shape.cone(25.0F, 0.2F, 0.5F, true))
                                .simulationSpace(ParticleBase.Space.WORLD)
                                .forceField(ParticleEmitter.ForceField.vortex(new Vector3d(), new Vector3f(0, 1, 0), 0.05F, 4.0F))
                                .child(ParticleEmitter.builder(trailParticle)
                                        .duration(20)
                                        .burst(2)
                                        .shape(ParticleEmitter.Shape.sphere(0.5F))
                                        .build())
                                .build();

                        ParticleEmitter.Handle worldHandle = world.spawnEmitter(compoundEmitter, pos);
                        TestAssertions.assertNotNull(worldHandle, "WorldUnit.spawnEmitter must return Handle");
                        TestAssertions.assertTrue(worldHandle.isActive(), "Emitter handle must start active");
                        worldHandle.stop();
                        TestAssertions.assertTrue(!worldHandle.isActive(), "Stopped emitter handle must be inactive");

                        ParticleEmitter.Handle entityHandle = player.spawnEmitter(compoundEmitter);
                        TestAssertions.assertNotNull(entityHandle, "EntityUnit.spawnEmitter must return Handle");
                        entityHandle.stop();
                    } finally {
                        nexo.off(ParticleSpawnEvent.class, listener);
                    }
                })
                .onClient(ctx -> {
                    ParticleUnit local = nexo.spawnParticle(sparkParticle, new Vector3d(0.0, 65.0, 0.0), new Vector3d(0.0, 0.1, 0.0));
                    TestAssertions.assertNotNull(local, "Client local spawnParticle must return ParticleUnit");
                    ParticleEmitter localEmitter = ParticleEmitter.builder(trailParticle)
                            .duration(10)
                            .burst(2)
                            .shape(ParticleEmitter.Shape.circle(1.0F, 0.2F, 360.0F))
                            .build();
                    ParticleEmitter.Handle handle = nexo.spawnEmitter(localEmitter, new Vector3d(0.0, 65.0, 0.0));
                    TestAssertions.assertNotNull(handle, "Client local spawnEmitter must return Handle");
                    TestAssertions.assertTrue(handle.isActive(), "Client emitter handle must be active");
                    handle.stop();
                    TestAssertions.assertTrue(!handle.isActive(), "Stopped client emitter handle must be inactive");
                    nexo.clearParticles();
                })
                .build(), NexoTestMod.id("particle_runtime"));

        // 3. Visual test: Billboards (untextured, alpha sprite, additive sprite, flipbook, custom 3D mesh)
        nexo.registerFeature(SimpleTest.client()
                .resolution(400, 160)
                .onClient(ctx -> {
                    ctx.nexo().clearParticles();
                    ctx.setFov(45.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 65.5, 0.0, 0.0F, 0.0F, 0.0F);

                    ctx.nexo().spawnParticle(visualUntextured, new Vector3d(-1.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(visualAlpha, new Vector3d(-0.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(visualAdditive, new Vector3d(0.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(visualAdditive, new Vector3d(0.65, 65.65, 3.9), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(visualSpriteSheet, new Vector3d(1.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(customRenderParticle, new Vector3d(2.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);

                    ctx.waitTicks(2);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Particle billboards screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "particle/billboards", shot);
                    ctx.nexo().clearParticles();
                })
                .build(), NexoTestMod.id("particle_visual_billboards"));

        // 4. Visual test: Ribbon trail + stretched velocity billboard + WORLD ground decal
        nexo.registerFeature(SimpleTest.client()
                .resolution(400, 160)
                .onClient(ctx -> {
                    ctx.nexo().clearParticles();
                    ctx.setFov(45.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.6, 0.0, 0.0F, 18.0F, 0.0F);

                    ctx.nexo().spawnParticle(visualRibbon, new Vector3d(-1.5, 65.8, 4.0), new Vector3d(0.18, 0.0, 0.0), 1, new Vector3d(), true, null);
                    ctx.nexo().spawnParticle(visualWorldDecal, new Vector3d(0.5, 64.6, 4.0), new Vector3d(), 1, new Vector3d(), true, null);

                    ctx.waitTicks(16);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Particle trails screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "particle/trails", shot);
                    ctx.nexo().clearParticles();
                })
                .build(), NexoTestMod.id("particle_visual_trails"));

        // 5. Visual test: Spawning a Nexo particle via Minecraft's /particle command
        if (nexo.getPlatform().is("minecraft")) {
            nexo.registerFeature(SimpleTest.client()
                    .resolution(200, 160)
                    .onClient(ctx -> {
                        ctx.nexo().clearParticles();
                        ctx.setFov(45.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 65.5, 0.0, 0.0F, 0.0F, 0.0F);

                        ctx.runCommand("particle " + VISUAL_UNTEXTURED_PARTICLE + " 0.5 65.5 4.0 0 0 0 0 1 force");
                        ctx.waitTicks(5);
                        ctx.waitFrames(6);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Particle spawned via /particle command must render visibly");
                        ctx.nexo().clearParticles();
                    })
                    .build(), NexoTestMod.id("particle_visual_command"));
        }
    }

}
