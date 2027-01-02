package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.ParticleSpawnEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.feature.particle.EmitterBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.particle.SimpleEmitter;
import dev.lucaargolo.nexo.api.feature.particle.SimpleParticle;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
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

    private ParticleTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Feature.Identity<IntegerData> chargeData = nexo.features().register(Feature.Type.data(), PARTICLE_CHARGE_DATA, id -> new IntegerData(id, 1));

        Feature.Identity<SimpleParticle> sparkParticle = nexo.features().register(Feature.Type.PARTICLE, SPARK_PARTICLE, id -> SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ADD)
                .lifetime(10, 20)
                .speed(0.1F, 0.3F)
                .size(0.15F, 0.3F)
                .color(Color.ofArgb(0xFFFFAA00))
                .gravity(0.02F)
                .drag(0.05F)
                .emissive(true)
                .billboard(ParticleBase.Billboard.VELOCITY)
                .stretched(2.0F, 1.0F)
                .sizeOverLifetime(FloatCurve.linear(1.0F, 0.0F))
                .colorOverLifetime(Gradient.fadeOut(Color.WHITE))
                .noise(ParticleBase.Noise.of(0.02F, 1.5F, 0.1F, 2))
                .collision(ParticleBase.Collision.bounce(0.6F, 0.2F))
                .sortMode(ParticleBase.SortMode.DISTANCE)
                .data(chargeData)
                .tag(VFX_TAG)
                .build(id));

        Feature.Identity<SimpleParticle> trailParticle = nexo.features().register(Feature.Type.PARTICLE, TRAIL_PARTICLE, id -> SimpleParticle.builder()
                .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                .lifetime(30)
                .size(0.25F)
                .color(Color.ofArgb(0xFF44CCFF))
                .spriteSheet(ParticleBase.SpriteSheet.grid(2, 2))
                .trail(ParticleBase.Trail.builder()
                        .maxPoints(12)
                        .minVertexDistance(0.1F)
                        .widthOverTrail(FloatCurve.linear(1.0F, 0.0F))
                        .colorOverTrail(Gradient.fadeOut(Color.WHITE))
                        .build())
                .subEmitter(ParticleBase.SubEmitter.of(ParticleBase.SubEmitter.Trigger.DEATH, SPARK_PARTICLE, 3))
                .build(id));

        Feature.Identity<SimpleParticle> customRenderParticle = nexo.features().register(Feature.Type.PARTICLE, CUSTOM_RENDER_PARTICLE, id -> SimpleParticle.builder()
                        .lifetime(200)
                        .size(0.55F)
                        .emissive(true)
                        .renderer((unit, g) -> {
                            g.rotate(25.0F, 1.0F, 0.0F, 0.0F);
                            g.rotate(35.0F, 0.0F, 1.0F, 0.0F);
                            g.color(1.0F, 0.2F, 0.8F, 1.0F);
                            g.drawCube(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F);
                        })
                        .build(id));

        Feature.Identity<SimpleParticle> visualUntextured = nexo.features().register(Feature.Type.PARTICLE, VISUAL_UNTEXTURED_PARTICLE, id -> SimpleParticle.builder()
                        .lifetime(200)
                        .size(0.65F)
                        .color(Color.ofArgb(0xFF00DDFF))
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.CAMERA)
                        .build(id));

        Feature.Identity<SimpleParticle> visualAlpha = nexo.features().register(Feature.Type.PARTICLE, VISUAL_ALPHA_PARTICLE, id -> SimpleParticle.builder()
                        .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                        .lifetime(200)
                        .size(0.65F)
                        .color(Color.WHITE)
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.CAMERA)
                        .build(id));

        Feature.Identity<SimpleParticle> visualAdditive = nexo.features().register(Feature.Type.PARTICLE, VISUAL_ADDITIVE_PARTICLE, id -> SimpleParticle.builder()
                        .texture(NexoTestMod.id("custom_png"), BlendMode.ADD)
                        .lifetime(200)
                        .size(0.7F)
                        .color(Color.ofArgb(0xFFFF8800))
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.CAMERA)
                        .build(id));

        Feature.Identity<SimpleParticle> visualSpriteSheet = nexo.features().register(Feature.Type.PARTICLE, VISUAL_SPRITESHEET_PARTICLE, id -> SimpleParticle.builder()
                        .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                        .lifetime(200)
                        .size(0.65F)
                        .color(Color.WHITE)
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.CAMERA)
                        .spriteSheet(ParticleBase.SpriteSheet.grid(2, 2))
                        .build(id));

        Feature.Identity<SimpleParticle> visualRibbon = nexo.features().register(Feature.Type.PARTICLE, VISUAL_RIBBON_PARTICLE, id -> SimpleParticle.builder()
                        .lifetime(200)
                        .size(0.4F)
                        .color(Color.ofArgb(0xFF44CCFF))
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.VELOCITY)
                        .stretched(1.5F, 1.0F)
                        .trail(ParticleBase.Trail.builder()
                                .maxPoints(24)
                                .minVertexDistance(0.08F)
                                .widthMultiplier(1.0F)
                                .widthOverTrail(FloatCurve.linear(1.0F, 0.1F))
                                .colorOverTrail(Gradient.fadeOut(Color.WHITE))
                                .build())
                        .build(id));

        Feature.Identity<SimpleParticle> visualWorldDecal = nexo.features().register(Feature.Type.PARTICLE, VISUAL_WORLD_DECAL_PARTICLE, id -> SimpleParticle.builder()
                        .texture(NexoTestMod.id("custom_png"), BlendMode.ALPHA)
                        .lifetime(200)
                        .size(1.1F)
                        .color(Color.ofArgb(0xFF66FF88))
                        .emissive(true)
                        .billboard(ParticleBase.Billboard.WORLD)
                        .build(id));

        // 1. Loading & pure math/module verification
        Location loadingTestId = NexoTestMod.id("particle_loading");
        nexo.features().register(Feature.Type.TEST, loadingTestId, id -> SimpleTest.loading()
                .onLoad(ctx -> {
                    TestAssertions.assertEquals(sparkParticle.get(), nexo.features().get(Feature.Type.PARTICLE, SPARK_PARTICLE).get(), "Spark particle must be registered");
                    TestAssertions.assertEquals(trailParticle.get(), nexo.features().get(Feature.Type.PARTICLE, TRAIL_PARTICLE).get(), "Trail particle must be registered");
                    TestAssertions.assertEquals(
                            customRenderParticle.get(),
                            nexo.features().get(Feature.Type.PARTICLE, CUSTOM_RENDER_PARTICLE).get(),
                            "Custom render particle must be registered"
                    );
                    TestAssertions.assertTrue(sparkParticle.get().is(VFX_TAG), "Spark particle must carry VFX_TAG");

                    ParticleBase vanillaFlame = nexo.minecraft().v1211().particles().flame().orElse(null);
                    ParticleBase vanillaDust = nexo.minecraft().v1211().particles().dust().orElse(null);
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
                    Gradient fade = Gradient.fadeOut(Color.RED);
                    TestAssertions.assertEquals(Color.RED, fade.sample(0.0F), "FadeOut start");
                    TestAssertions.assertEquals(Color.RED.withAlpha(0.0F), fade.sample(1.0F), "FadeOut end");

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
                    EmitterBase.Shape.sphere(2.0F, 0.0F).sample(rng, offset, dir);
                    TestAssertions.assertTrue(Math.abs(offset.length() - 2.0) < 0.01, "Sphere shell offset must lie on radius");
                    EmitterBase.Shape.hemisphere(1.0F).sample(rng, offset, dir);
                    TestAssertions.assertTrue(offset.y >= 0.0 && dir.y >= 0.0, "Hemisphere must emit in +Y");

                    Vector3d accel = new Vector3d();
                    EmitterBase.ForceField.point(new Vector3d(0, 0, 0), 1.0F, 5.0F).apply(new Vector3d(2, 0, 0), new Vector3d(0, 0, 0), accel);
                    TestAssertions.assertTrue(accel.x < 0.0, "Positive point force must attract toward origin");

                    // ParticleUnit data
                    ParticleUnit unit = TestAssertions.assertNotNull(nexo.units().create(sparkParticle), "spark particle unit");
                    TestAssertions.assertEquals(1, unit.getData(chargeData), "Initial particle data value");
                    unit.setData(chargeData, 7);
                    TestAssertions.assertEquals(7, unit.getData(chargeData), "Updated particle data value");
                })
                .build(id));

        Location childEmitterId = NexoTestMod.id("test_child_emitter");
        Feature.Identity<SimpleEmitter> childEmitter = nexo.features().register(Feature.Type.EMITTER, childEmitterId, id -> SimpleEmitter.builder(trailParticle.location())
                        .duration(20)
                        .burst(2)
                        .shape(EmitterBase.Shape.sphere(0.5F))
                        .build(id));

        Location compoundEmitterId = NexoTestMod.id("test_compound_emitter");
        Feature.Identity<SimpleEmitter> compoundEmitter = nexo.features().register(Feature.Type.EMITTER, compoundEmitterId, id -> SimpleEmitter.builder(sparkParticle.location())
                        .duration(40)
                        .looping(false)
                        .rateOverTime(2.0F)
                        .burst(EmitterBase.Burst.of(0, 5))
                        .shape(EmitterBase.Shape.cone(25.0F, 0.2F, 0.5F, true))
                        .simulationSpace(ParticleBase.Space.WORLD)
                        .forceField(EmitterBase.ForceField.vortex(new Vector3d(), new Vector3f(0, 1, 0), 0.05F, 4.0F))
                        .child(childEmitter)
                        .build(id));

        Location localEmitterId = NexoTestMod.id("test_local_emitter");
        Feature.Identity<SimpleEmitter> localEmitter = nexo.features().register(Feature.Type.EMITTER, localEmitterId, id -> SimpleEmitter.builder(trailParticle.location())
                        .duration(10)
                        .burst(2)
                        .shape(EmitterBase.Shape.circle(1.0F, 0.2F, 360.0F))
                        .build(id));

        // 2. Runtime spawning, events, vanilla interop, and Shuriken emitters
        Location runtimeTestId = NexoTestMod.id("particle_runtime");
        nexo.features().register(Feature.Type.TEST, runtimeTestId, id -> SimpleTest.multiplayer(1)
                .onServer(ctx -> {
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "Multiplayer test must provide world");
                    EntityUnit player = TestAssertions.assertNotNull(ctx.player(), "Multiplayer test must provide player");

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

                    nexo.events().on(ParticleSpawnEvent.class, listener);
                    try {
                        Vector3d pos = player.position().add(0.0, 1.5, 0.0);
                        ParticleUnit spawned = TestAssertions.assertNotNull(
                                world.spawnParticle(sparkParticle, pos, new Vector3d(0.0, 0.1, 0.0), 4, new Vector3d(0.2, 0.2, 0.2)),
                                "WorldUnit.spawnParticle must return ParticleUnit"
                        );
                        TestAssertions.assertEquals(0.5F, spawned.size(), "ParticleSpawnEvent size override must apply");
                        TestAssertions.assertEquals(25, spawned.lifetime(), "ParticleSpawnEvent lifetime override must apply");

                        TestAssertions.assertNotNull(nexo.particles().to(player).spawn(trailParticle, pos), "Nexo.particles().to(player).spawn(...) must return ParticleUnit");

                        TestAssertions.assertNotNull(
                                nexo.particles().to(world).spawn(customRenderParticle, pos),
                                "Nexo.particles().to(world).spawn(...) must return ParticleUnit"
                        );

                        // Vanilla particle bridge (simple + parameterized + emitter)
                        Feature.Identity<ParticleBase> vanillaFlame = nexo.minecraft().v1211().particles().flame();
                        Feature.Identity<ParticleBase> vanillaDust = nexo.minecraft().v1211().particles().dust();
                        Feature.Identity<ParticleBase> vanillaEffect = nexo.minecraft().v1211().particles().entityEffect();
                        Feature.Identity<ParticleBase> vanillaBlock = nexo.minecraft().v1211().particles().block();
                        TestAssertions.assertTrue(vanillaFlame.isPresent(), "minecraft:flame must exist");
                        TestAssertions.assertTrue(vanillaDust.isPresent(), "minecraft:dust must exist");
                        TestAssertions.assertTrue(vanillaEffect.isPresent(), "minecraft:entity_effect must exist");
                        TestAssertions.assertTrue(vanillaBlock.isPresent(), "minecraft:block must exist");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaFlame, pos, new Vector3d(0.0, 0.05, 0.0)), "Spawning vanilla flame with directional velocity must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaDust, pos), "Spawning vanilla dust must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaEffect, pos), "Spawning vanilla entity_effect must succeed");
                        TestAssertions.assertNotNull(world.spawnParticle(vanillaBlock, pos), "Spawning vanilla block must succeed");

                        // Reject client->server
                        TestAssertions.assertTrue(nexo.particles().to(PacketReceiver.server()).spawn(sparkParticle, pos) == null, "spawnParticle to server must return null");

                        // Cancellation
                        cancelNext.set(true);
                        TestAssertions.assertTrue(world.spawnParticle(sparkParticle, pos) == null, "Cancelled ParticleSpawnEvent must return null");
                        TestAssertions.assertEquals(8, seen.get(), "All 8 valid particle spawns must emit ParticleSpawnEvent");

                        // Shuriken emitter (world + entity-attached + child + force field)
                        EmitterUnit worldEmitter = TestAssertions.assertNotNull(
                                world.spawnEmitter(compoundEmitter, pos),
                                "WorldUnit.spawnEmitter must return EmitterUnit"
                        );
                        TestAssertions.assertTrue(worldEmitter.isActive(), "Emitter unit must start active");
                        worldEmitter.stop();
                        TestAssertions.assertTrue(!worldEmitter.isActive(), "Stopped emitter unit must be inactive");

                        EmitterUnit entityEmitter = TestAssertions.assertNotNull(
                                player.spawnEmitter(compoundEmitter),
                                "EntityUnit.spawnEmitter must return EmitterUnit"
                        );
                        entityEmitter.stop();
                    } finally {
                        nexo.events().off(ParticleSpawnEvent.class, listener);
                    }
                })
                .onClient(ctx -> {
                    TestAssertions.assertNotNull(
                            nexo.particles().spawn(sparkParticle, new Vector3d(0.0, 65.0, 0.0), new Vector3d(0.0, 0.1, 0.0)),
                            "Client local spawnParticle must return ParticleUnit"
                    );
                    EmitterUnit emitterUnit = TestAssertions.assertNotNull(
                            nexo.particles().spawnEmitter(localEmitter, new Vector3d(0.0, 65.0, 0.0)),
                            "Client local spawnEmitter must return EmitterUnit"
                    );
                    TestAssertions.assertTrue(emitterUnit.isActive(), "Client emitter unit must be active");
                    emitterUnit.stop();
                    TestAssertions.assertTrue(!emitterUnit.isActive(), "Stopped client emitter unit must be inactive");
                    nexo.particles().clear();
                })
                .build(id));

        // 3. Visual test: Billboards (untextured, alpha sprite, additive sprite, flipbook, custom 3D mesh)
        Location billboardsTestId = NexoTestMod.id("particle_visual_billboards");
        nexo.features().register(Feature.Type.TEST, billboardsTestId, id -> SimpleTest.client()
                .resolution(400, 160)
                .onClient(ctx -> {
                    ctx.nexo().particles().clear();
                    ctx.setFov(45.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 65.5, 0.0, 0.0F, 0.0F, 0.0F);

                    ctx.nexo().particles().spawn(visualUntextured, new Vector3d(-1.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(visualAlpha, new Vector3d(-0.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(visualAdditive, new Vector3d(0.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(visualAdditive, new Vector3d(0.65, 65.65, 3.9), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(visualSpriteSheet, new Vector3d(1.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(customRenderParticle, new Vector3d(2.5, 65.5, 4.0), new Vector3d(), 1, new Vector3d(), true, null);

                    ctx.waitTicks(2);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Particle billboards screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "particle/billboards", shot);
                    ctx.nexo().particles().clear();
                })
                .build(id));

        // 4. Visual test: Ribbon trail + stretched velocity billboard + WORLD ground decal
        Location trailsTestId = NexoTestMod.id("particle_visual_trails");
        nexo.features().register(Feature.Type.TEST, trailsTestId, id -> SimpleTest.client()
                .resolution(400, 160)
                .onClient(ctx -> {
                    ctx.nexo().particles().clear();
                    ctx.setFov(45.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.6, 0.0, 0.0F, 18.0F, 0.0F);

                    ctx.nexo().particles().spawn(visualRibbon, new Vector3d(-1.5, 65.8, 4.0), new Vector3d(0.18, 0.0, 0.0), 1, new Vector3d(), true, null);
                    ctx.nexo().particles().spawn(visualWorldDecal, new Vector3d(0.5, 64.6, 4.0), new Vector3d(), 1, new Vector3d(), true, null);

                    ctx.waitTicks(16);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Particle trails screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "particle/trails", shot);
                    ctx.nexo().particles().clear();
                })
                .build(id));

        // 5. Visual test: Spawning a Nexo particle via Minecraft's /particle command
        if (nexo.platform().is("minecraft")) {
            Location commandTestId = NexoTestMod.id("particle_visual_command");
            nexo.features().register(Feature.Type.TEST, commandTestId, id -> SimpleTest.client()
                    .resolution(200, 160)
                    .onClient(ctx -> {
                        ctx.nexo().particles().clear();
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
                        ctx.nexo().particles().clear();
                    })
                    .build(id));
        }
    }

}
