package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.fluid.SimpleFluid;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Light;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.math.FloatCurve;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3i;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public final class BlockLightTest {

    private BlockLightTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Key<Key.LightLayer> blockLight = Objects.requireNonNull(nexo.minecraft().v1211().keys().lightLayer().block());
        Location dynamicLevelId = NexoTestMod.id("dynamic_lamp_level");
        Feature.Identity<IntegerData> dynamicLevel = nexo.features().register(Feature.Type.data(), dynamicLevelId, id -> new IntegerData(id, 0));

        Location staticLampId = NexoTestMod.id("static_lamp");
        Feature.Identity<BlockBase> staticLamp = nexo.features().register(Feature.Type.BLOCK, staticLampId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull Light light(@NotNull BlockUnit block) {
                return Light.minecraft(12);
            }
        });

        Location dynamicLampId = NexoTestMod.id("dynamic_lamp");
        Feature.Identity<BlockBase> dynamicLamp = nexo.features().register(Feature.Type.BLOCK, dynamicLampId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull List<Identity<? extends DataBase<?>>> initialData() {
                return List.of(dynamicLevel);
            }

            @Override
            public @NotNull Light light(@NotNull BlockUnit block) {
                Integer level = block.getData(dynamicLevel);
                return level != null ? Light.minecraft(level) : Light.NONE;
            }
        });

        Location luminousFluidId = NexoTestMod.id("luminous_fluid");
        Feature.Identity<FluidBase> luminousFluid = nexo.features().register(Feature.Type.FLUID, luminousFluidId, id -> new SimpleFluid(
                id,
                nexo.minecraft().v1211().fluids().lava().get().sprite(),
                Color.ofArgb(0xFFFF4400)
        ) {
            @Override
            public @NotNull Light light(@NotNull FluidUnit unit) {
                return Light.simple(Color.ofRgb(0xFF4400), 1.0F);
            }
        });

        Location blockLightTestId = NexoTestMod.id("block_light");
        nexo.features().register(Feature.Type.TEST, blockLightTestId, id -> SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> glowstone = nexo.minecraft().v1211().blocks().glowstone();
                    Feature.Identity<FluidBase> water = nexo.minecraft().v1211().fluids().water();
                    Feature.Identity<FluidBase> lava = nexo.minecraft().v1211().fluids().lava();

                    Vector3i staticPos = new Vector3i(20, 70, 20);
                    Vector3i staticAdjacent = new Vector3i(21, 70, 20);
                    Vector3i dynamicPos = new Vector3i(40, 70, 20);
                    Vector3i dynamicAdjacent = new Vector3i(41, 70, 20);
                    Vector3i fluidPos = new Vector3i(60, 70, 20);

                    try {
                        // 1. Light record helpers, equality, and hashing
                        TestAssertions.assertTrue(Light.NONE.isEmpty(), "Light.NONE should be empty");
                        TestAssertions.assertEquals(Light.NONE, Light.minecraft(0), "Light.minecraft(0) should be NONE");
                        TestAssertions.assertEquals(Light.NONE, Light.minecraft(-5), "Negative Light.minecraft should clamp to NONE");
                        TestAssertions.assertEquals(Light.simple(1.0F), Light.minecraft(15), "Light.minecraft(15) should equal Light.simple(1.0F)");
                        TestAssertions.assertEquals(Light.minecraft(15), Light.minecraft(99), "Light.minecraft(>15) should clamp to 15");

                        Light a = Light.point(Color.ofRgb(0xFF8800), 0.8F, 12.0F, FloatCurve.ease(1.0F, 0.0F));
                        Light b = Light.point(Color.ofArgb(0x80FF8800), 0.8F, 12.0F, FloatCurve.ease(1.0F, 0.0F));
                        TestAssertions.assertEquals(a, b, "Light should normalize alpha channel deterministically");
                        TestAssertions.assertEquals(a.hashCode(), b.hashCode(), "Equal lights must have equal hashCodes");

                        Light spot = Light.spot(Color.ofRgb(0x00FFAA), 1.0F, 16.0F, new Vector3f(0.0F, -2.0F, 0.0F), 0.2F, 0.5F);
                        TestAssertions.assertNotNull(spot.cone(), "Spot light should have a cone");
                        TestAssertions.assertEquals(-1.0F, Objects.requireNonNull(spot.cone()).dirY(), "Spot cone direction should be normalized");

                        Light area = Light.area(Color.WHITE, 1.0F, 10.0F, 2.0F, 1.0F, 0.5F);
                        TestAssertions.assertNotNull(area.area(), "Area light should have an area");

                        Light directional = Light.directional(Color.ofRgb(0xFFF4D6), 1.0F, new Vector3f(0.0F, -1.0F, 0.0F));
                        TestAssertions.assertEquals(FloatCurve.constant(1.0F), directional.falloff(), "Directional light should have constant falloff");
                        TestAssertions.assertTrue(Float.isInfinite(directional.radius()), "Directional light should have infinite radius");

                        // 2. Vanilla block and fluid light queries
                        TestAssertions.assertEquals(Light.minecraft(15), glowstone.get().light(Objects.requireNonNull(nexo.units().create(glowstone))), "Glowstone should emit light 15");
                        TestAssertions.assertEquals(Light.NONE, stone.get().light(Objects.requireNonNull(nexo.units().create(stone))), "Stone should emit no light");
                        TestAssertions.assertEquals(Light.minecraft(15), lava.get().light(Objects.requireNonNull(nexo.units().create(lava))), "Lava should emit light 15");
                        TestAssertions.assertEquals(Light.NONE, water.get().light(Objects.requireNonNull(nexo.units().create(water))), "Water should emit no light");

                        // 3. Static custom luminous block
                        overworld.setBlock(staticPos, Objects.requireNonNull(nexo.units().create(staticLamp)));
                        overworld.setBlock(staticAdjacent, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitTicks(5);

                        TestAssertions.assertEquals(Light.minecraft(12), overworld.light(blockLight, staticPos), "Static lamp should emit block light 12");
                        TestAssertions.assertEquals(Light.minecraft(11), overworld.light(blockLight, staticAdjacent), "Adjacent air to static lamp should have block light 11");

                        overworld.setBlock(staticPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitTicks(5);
                        TestAssertions.assertEquals(Light.NONE, overworld.light(blockLight, staticPos), "Removing static lamp should clear block light");

                        // 4. Dynamic custom luminous block (automatic tick-based light update)
                        overworld.setBlock(dynamicPos, Objects.requireNonNull(nexo.units().create(dynamicLamp)));
                        overworld.setBlock(dynamicAdjacent, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitTicks(5);

                        TestAssertions.assertEquals(Light.NONE, overworld.light(blockLight, dynamicPos), "Dynamic lamp at level 0 should emit no light");

                        BlockUnit dynamicUnit = TestAssertions.assertNotNull(overworld.getBlock(dynamicPos), "Dynamic lamp should exist");
                        dynamicUnit.setData(dynamicLevel, 14);
                        test.waitTicks(5);

                        TestAssertions.assertEquals(Light.minecraft(14), overworld.light(blockLight, dynamicPos), "Dynamic lamp at level 14 should emit block light 14");
                        TestAssertions.assertEquals(Light.minecraft(13), overworld.light(blockLight, dynamicAdjacent), "Adjacent air to dynamic lamp should have block light 13");

                        BlockUnit updatedUnit = TestAssertions.assertNotNull(overworld.getBlock(dynamicPos), "Dynamic lamp should still exist");
                        updatedUnit.setData(dynamicLevel, 0);
                        test.waitTicks(5);

                        TestAssertions.assertEquals(Light.NONE, overworld.light(blockLight, dynamicPos), "Dynamic lamp reset to 0 should clear block light");

                        // 5. Custom luminous fluid placed in world
                        TestAssertions.assertEquals(
                                Light.simple(Color.ofRgb(0xFF4400), 1.0F),
                                luminousFluid.get().light(Objects.requireNonNull(nexo.units().create(luminousFluid))),
                                "Luminous fluid should report its Light"
                        );
                        overworld.setFluid(fluidPos, Objects.requireNonNull(nexo.units().create(luminousFluid)));
                        test.waitTicks(5);

                        TestAssertions.assertEquals(Light.minecraft(15), overworld.light(blockLight, fluidPos), "Placed luminous fluid should emit block light 15");
                    } finally {
                        overworld.setBlock(staticPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(dynamicPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setFluid(fluidPos, null);
                        overworld.setBlock(fluidPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.signal("done");
                    }
                })
                .build(id));

        Location farLampId = NexoTestMod.id("far_lamp");
        Feature.Identity<BlockBase> farLamp = nexo.features().register(Feature.Type.BLOCK, farLampId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull Light light(@NotNull BlockUnit block) {
                return Light.point(Color.WHITE, 0.5F, 24.0F, FloatCurve.constant(1.0F));
            }
        });

        Location spotLampId = NexoTestMod.id("spot_lamp");
        Feature.Identity<BlockBase> spotLamp = nexo.features().register(Feature.Type.BLOCK, spotLampId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull Light light(@NotNull BlockUnit block) {
                return Light.spot(Color.WHITE, 1.0F, 16.0F, new Vector3f(1.0F, 0.0F, 0.0F), 0.25F, 0.45F);
            }
        });

        Location xrayLampId = NexoTestMod.id("xray_lamp");
        Feature.Identity<BlockBase> xrayLamp = nexo.features().register(Feature.Type.BLOCK, xrayLampId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull Light light(@NotNull BlockUnit block) {
                return Light.point(Color.WHITE, 1.0F, 12.0F, FloatCurve.constant(1.0F)).withShadows(false);
            }
        });

        Location extendedLightTestId = NexoTestMod.id("extended_light");
        nexo.features().register(Feature.Type.TEST, extendedLightTestId, id -> SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> piston = nexo.minecraft().v1211().blocks().piston();
                    Feature.Identity<BlockBase> stickyPiston = nexo.minecraft().v1211().blocks().stickyPiston();
                    Feature.Identity<BlockBase> redstoneBlock = nexo.minecraft().v1211().blocks().redstoneBlock();

                    Vector3i farPos = new Vector3i(20, 80, 20);
                    Vector3i farSample = new Vector3i(38, 80, 20);
                    Vector3i farOverlap = new Vector3i(24, 80, 20);
                    Vector3i spotPos = new Vector3i(20, 80, 70);
                    Vector3i spotFront = new Vector3i(32, 80, 70);
                    Vector3i spotBack = new Vector3i(8, 80, 70);
                    Vector3i xrayPos = new Vector3i(70, 80, 70);
                    Vector3i xrayFar = new Vector3i(74, 80, 70);
                    Vector3i pistonSourcePos = new Vector3i(70, 80, 20);
                    Vector3i pistonMovedPos = new Vector3i(71, 80, 20);

                    try {
                        Duration lightTimeout = Duration.ofSeconds(5);

                        // 1. Large radius (>15) with decoupled intensity (0.5 -> level 8, radius 24)
                        overworld.setBlock(farPos, Objects.requireNonNull(nexo.units().create(farLamp)));
                        test.waitUntil(() -> !overworld.light(blockLight, farSample).isEmpty(), lightTimeout);

                        Light farLight = overworld.light(blockLight, farSample);
                        TestAssertions.assertTrue(!farLight.isEmpty(), "Far lamp should illuminate 18 blocks away");
                        TestAssertions.assertTrue(farLight.intensity() <= 8.0F / 15.0F + 1.0e-4F,
                                "Decoupled intensity 0.5 should not exceed level 8, got " + farLight);
                        TestAssertions.assertTrue(overworld.getBlock(farSample) == null,
                                "Helper light block should appear as air to WorldUnit.getBlock");

                        // 2. Placing a solid block over a helper light node and breaking it restores the light
                        Vector3i replacePos = new Vector3i(22, 80, 20);
                        overworld.setBlock(replacePos, Objects.requireNonNull(nexo.units().create(stone)));
                        test.waitTicks(2);
                        BlockUnit placedStone = TestAssertions.assertNotNull(overworld.getBlock(replacePos), "Stone should replace helper light");
                        TestAssertions.assertEquals(stone.get(), placedStone.feature(), "Placed block should be stone");

                        overworld.setBlock(replacePos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitUntil(() -> !overworld.light(blockLight, replacePos).isEmpty(), lightTimeout);

                        // 3. Overlapping extended lights: breaking one keeps shared area lit, breaking both clears it
                        overworld.setBlock(farOverlap, Objects.requireNonNull(nexo.units().create(farLamp)));
                        test.waitTicks(3);
                        overworld.setBlock(farPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitTicks(5);
                        TestAssertions.assertTrue(!overworld.light(blockLight, farSample).isEmpty(),
                                "Second overlapping far lamp should keep shared area lit");

                        overworld.setBlock(farOverlap, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitUntil(() -> overworld.light(blockLight, farSample).isEmpty(), lightTimeout);

                        // 4. Spotlight cone directionality + occlusion/unocclusion
                        overworld.setBlock(spotPos, Objects.requireNonNull(nexo.units().create(spotLamp)));
                        test.waitUntil(() -> !overworld.light(blockLight, spotFront).isEmpty(), lightTimeout);
                        TestAssertions.assertEquals(Light.NONE, overworld.light(blockLight, spotBack),
                                "Spotlight should not illuminate 10 blocks behind its cone (-X)");

                        // Place a 5x5 stone wall at x = spotPos.x + 2 to occlude the cone
                        for (int dy = -2; dy <= 2; dy++) {
                            for (int dz = -2; dz <= 2; dz++) {
                                overworld.setBlock(new Vector3i(spotPos.x + 2, spotPos.y + dy, spotPos.z + dz), Objects.requireNonNull(nexo.units().create(stone)));
                            }
                        }
                        test.waitUntil(() -> overworld.light(blockLight, spotFront).isEmpty(), lightTimeout);

                        // Remove wall -> cone should restore
                        for (int dy = -2; dy <= 2; dy++) {
                            for (int dz = -2; dz <= 2; dz++) {
                                overworld.setBlock(new Vector3i(spotPos.x + 2, spotPos.y + dy, spotPos.z + dz), Objects.requireNonNull(nexo.units().create(air)));
                            }
                        }
                        test.waitUntil(() -> !overworld.light(blockLight, spotFront).isEmpty(), lightTimeout);

                        // 5. Sticky piston pushing a block into the spotlight beam and retracting it
                        Vector3i stickyPos = new Vector3i(spotPos.x + 2, spotPos.y, spotPos.z + 2);
                        Vector3i stickyStone = new Vector3i(spotPos.x + 2, spotPos.y, spotPos.z + 1);
                        Vector3i stickyTarget = new Vector3i(spotPos.x + 2, spotPos.y, spotPos.z);
                        Vector3i stickyPower = new Vector3i(spotPos.x + 2, spotPos.y, spotPos.z + 3);
                        overworld.setBlock(stickyPos, withFacing(Objects.requireNonNull(nexo.units().create(stickyPiston)), "north"));
                        overworld.setBlock(stickyStone, Objects.requireNonNull(nexo.units().create(stone)));
                        overworld.setBlock(stickyPower, Objects.requireNonNull(nexo.units().create(redstoneBlock)));
                        test.waitUntil(() -> {
                            BlockUnit b = overworld.getBlock(stickyTarget);
                            return b != null && b.feature().identity().equals(stone);
                        }, lightTimeout);

                        overworld.setBlock(stickyPower, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitUntil(() -> overworld.getBlock(stickyTarget) == null
                                && !overworld.light(blockLight, stickyTarget).isEmpty(), lightTimeout);

                        overworld.setBlock(stickyPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(stickyStone, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(spotPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitUntil(() -> overworld.light(blockLight, spotFront).isEmpty(), lightTimeout);

                        // 6. Shadowless light passes through a solid wall
                        for (int dy = -2; dy <= 2; dy++) {
                            for (int dz = -2; dz <= 2; dz++) {
                                overworld.setBlock(new Vector3i(xrayPos.x + 2, xrayPos.y + dy, xrayPos.z + dz), Objects.requireNonNull(nexo.units().create(stone)));
                            }
                        }
                        overworld.setBlock(xrayPos, Objects.requireNonNull(nexo.units().create(xrayLamp)));
                        test.waitUntil(() -> !overworld.light(blockLight, xrayFar).isEmpty(), lightTimeout);

                        overworld.setBlock(xrayPos, Objects.requireNonNull(nexo.units().create(air)));
                        for (int dy = -2; dy <= 2; dy++) {
                            for (int dz = -2; dz <= 2; dz++) {
                                overworld.setBlock(new Vector3i(xrayPos.x + 2, xrayPos.y + dy, xrayPos.z + dz), Objects.requireNonNull(nexo.units().create(air)));
                            }
                        }
                        test.waitUntil(() -> overworld.light(blockLight, xrayFar).isEmpty(), lightTimeout);

                        // 7. Piston pushing the extended light source block itself
                        Vector3i pusherPos = new Vector3i(pistonSourcePos.x - 1, pistonSourcePos.y, pistonSourcePos.z);
                        Vector3i pusherPower = new Vector3i(pistonSourcePos.x - 2, pistonSourcePos.y, pistonSourcePos.z);
                        Vector3i pistonFarSample = new Vector3i(pistonMovedPos.x + 18, pistonMovedPos.y, pistonMovedPos.z);
                        overworld.setBlock(pistonSourcePos, Objects.requireNonNull(nexo.units().create(farLamp)));
                        overworld.setBlock(pusherPos, withFacing(Objects.requireNonNull(nexo.units().create(piston)), "east"));
                        test.waitTicks(3);
                        overworld.setBlock(pusherPower, Objects.requireNonNull(nexo.units().create(redstoneBlock)));
                        test.waitUntil(() -> {
                            BlockUnit b = overworld.getBlock(pistonMovedPos);
                            return b != null && b.feature().identity().equals(farLamp)
                                    && !overworld.light(blockLight, pistonFarSample).isEmpty();
                        }, lightTimeout);

                        overworld.setBlock(pusherPower, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(pusherPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(pistonMovedPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitUntil(() -> overworld.light(blockLight, pistonFarSample).isEmpty(), lightTimeout);
                    } finally {
                        overworld.setBlock(farPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(farOverlap, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(spotPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(xrayPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(pistonSourcePos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(pistonMovedPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.signal("done");
                    }
                })
                .build(id));
    }

    private static @NotNull BlockUnit withFacing(@NotNull BlockUnit unit, @NotNull String facing) {
        for (Feature.Identity<? extends DataBase<?>> dataIdentity : unit.feature().initialData()) {
            DataBase<?> data = dataIdentity.orElse(null);
            if (data != null && data.location().path().endsWith("/facing") && data instanceof DataBase.Constrained<?> constrained) {
                return setMatchingValue(unit, constrained, facing);
            }
        }
        throw new AssertionError("Missing facing data on " + unit.feature().location());
    }

    private static <T extends Comparable<T>> @NotNull BlockUnit setMatchingValue(
            @NotNull BlockUnit unit,
            @NotNull DataBase.Constrained<T> data,
            @NotNull String name
    ) {
        Feature.Identity<DataBase<T>> dataIdentity = Nexo.<Feature.Identity<DataBase<T>>>type(Feature.Identity.class).cast(data.identity());
        for (T value : data.values()) {
            if (value.toString().equalsIgnoreCase(name)) {
                return unit.setData(dataIdentity, value);
            }
        }
        throw new AssertionError("No facing value '" + name + "' in " + data.location());
    }

}
