package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.Objects;

public final class WorldFluidTest {

    private WorldFluidTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Location propertiesId = NexoTestMod.id("fluid_property_aliases");
        nexo.features().register(Feature.Type.TEST, propertiesId, (id, policy) -> SimpleTest.loading()
                .server(true)
                .clients(0)
                .onLoad(test -> verifyProperties(nexo))
                .build(id));

        Location testId = NexoTestMod.id("world_fluid_interactions");
        nexo.features().register(Feature.Type.TEST, testId, (id, policy) -> SimpleTest.server()
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    WorldUnit nether = Objects.requireNonNull(test.world(nexo.minecraft().v1211().worlds().theNether().location()));
                    Feature.Identity<FluidBase> water = nexo.minecraft().v1211().fluids().water();
                    Feature.Identity<FluidBase> lava = nexo.minecraft().v1211().fluids().lava();
                    Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> grassBlock = nexo.minecraft().v1211().blocks().grassBlock();
                    Feature.Identity<BlockBase> shortGrass = nexo.minecraft().v1211().blocks().shortGrass();
                    Feature.Identity<BlockBase> oakStairs = nexo.minecraft().v1211().blocks().oakStairs();

                    // 1. FluidBase sound(Key, FluidUnit)
                    Key<Key.FluidSound> fillKey = Objects.requireNonNull(nexo.minecraft().v1211().keys().fluidSound().fill());
                    Key<Key.FluidSound> emptyKey = Objects.requireNonNull(nexo.minecraft().v1211().keys().fluidSound().empty());
                    SoundUnit waterFill = TestAssertions.assertNotNull(water.get().sound(fillKey, Objects.requireNonNull(nexo.units().create(water))), "Water fill sound should not be null");
                    SoundUnit waterEmpty = TestAssertions.assertNotNull(water.get().sound(emptyKey, Objects.requireNonNull(nexo.units().create(water))), "Water empty sound should not be null");
                    SoundUnit lavaFill = TestAssertions.assertNotNull(lava.get().sound(fillKey, Objects.requireNonNull(nexo.units().create(lava))), "Lava fill sound should not be null");
                    SoundUnit lavaEmpty = TestAssertions.assertNotNull(lava.get().sound(emptyKey, Objects.requireNonNull(nexo.units().create(lava))), "Lava empty sound should not be null");
                    TestAssertions.assertTrue(!waterFill.feature().equals(lavaFill.feature()), "Water and lava fill sounds should differ");
                    TestAssertions.assertTrue(!waterEmpty.feature().equals(lavaEmpty.feature()), "Water and lava empty sounds should differ");

                    // 2. FluidBase.evaporates(WorldUnit)
                    TestAssertions.assertTrue(!water.get().evaporates(overworld), "Water should not evaporate in overworld");
                    TestAssertions.assertTrue(water.get().evaporates(nether), "Water should evaporate in the nether");
                    TestAssertions.assertTrue(!lava.get().evaporates(nether), "Lava should not evaporate in the nether");

                    Vector3i basePos = new Vector3i(2, 65, 2);
                    Vector3i flowPos = new Vector3i(3, 65, 2);
                    Vector3i stairsPos = new Vector3i(6, 65, 2);
                    Vector3i grassPos = new Vector3i(8, 65, 2);
                    Vector3i grassFloor = new Vector3i(8, 64, 2);
                    try {
                        // Build a small contained stone floor so flowing water is deterministic
                        for (int dx = -1; dx <= 2; dx++) {
                            for (int dz = -1; dz <= 1; dz++) {
                                overworld.setBlock(new Vector3i(basePos.x + dx, basePos.y - 1, basePos.z + dz), Objects.requireNonNull(nexo.units().create(stone)));
                            }
                        }
                        overworld.setBlock(basePos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(flowPos, Objects.requireNonNull(nexo.units().create(air)));

                        // 3. Place & drain source water on air via setFluid(..., water) / setFluid(..., null)
                        TestAssertions.assertTrue(overworld.setFluid(basePos, Objects.requireNonNull(nexo.units().create(water))), "Should place water source in air");
                        FluidUnit placed = TestAssertions.assertNotNull(overworld.getFluid(basePos), "Water should exist at basePos");
                        TestAssertions.assertEquals(water.get(), placed.feature(), "Placed fluid should be water");
                        TestAssertions.assertTrue(placed.source(), "Placed water should be a source block");

                        // 4. Flowing water should have source() == false
                        FluidUnit halfWater = Objects.requireNonNull(nexo.units().create(water));
                        halfWater = halfWater.decrement(halfWater.amount() / 2, halfWater.divisor());
                        TestAssertions.assertTrue(overworld.setFluid(flowPos, halfWater), "Should place flowing water");
                        FluidUnit flowing = TestAssertions.assertNotNull(overworld.getFluid(flowPos), "Flowing water should exist at flowPos");
                        TestAssertions.assertEquals(water.get(), flowing.feature(), "Flowing fluid should be water");
                        TestAssertions.assertTrue(!flowing.source(), "Flowing water should report source() == false");

                        // Drain the source block via setFluid(pos, null)
                        TestAssertions.assertTrue(overworld.setFluid(basePos, null), "setFluid(pos, null) should remove liquid block");
                        TestAssertions.assertTrue(overworld.getFluid(basePos) == null, "Fluid at basePos should be cleared");

                        // 5. Waterlogging oak_stairs via setFluid(..., water) and draining via setFluid(..., null)
                        TestAssertions.assertTrue(overworld.setBlock(stairsPos, Objects.requireNonNull(nexo.units().create(oakStairs))), "Should place oak stairs");
                        TestAssertions.assertTrue(overworld.setFluid(stairsPos, Objects.requireNonNull(nexo.units().create(water))), "Should waterlog oak stairs");
                        FluidUnit loggedFluid = TestAssertions.assertNotNull(overworld.getFluid(stairsPos), "Waterlogged stairs should have water");
                        TestAssertions.assertEquals(water.get(), loggedFluid.feature(), "Waterlogged fluid should be water");
                        TestAssertions.assertTrue(loggedFluid.source(), "Waterlogged fluid should be a source");
                        BlockUnit stairsAfterFill = TestAssertions.assertNotNull(overworld.getBlock(stairsPos), "Stairs block should still exist");
                        TestAssertions.assertEquals(oakStairs.get(), stairsAfterFill.feature(), "Block should remain oak stairs");

                        TestAssertions.assertTrue(overworld.setFluid(stairsPos, null), "setFluid(pos, null) should drain waterlogged stairs");
                        TestAssertions.assertTrue(overworld.getFluid(stairsPos) == null, "Waterlogged stairs should be dry after drain");
                        BlockUnit stairsAfterDrain = TestAssertions.assertNotNull(overworld.getBlock(stairsPos), "Stairs should remain after draining");
                        TestAssertions.assertEquals(oakStairs.get(), stairsAfterDrain.feature(), "Block should still be oak stairs");

                        // 6. Placing fluid over a replaceable non-air block (short_grass)
                        overworld.setBlock(grassFloor, Objects.requireNonNull(nexo.units().create(grassBlock)));
                        overworld.setBlock(grassPos, Objects.requireNonNull(nexo.units().create(shortGrass)));
                        TestAssertions.assertTrue(overworld.setFluid(grassPos, Objects.requireNonNull(nexo.units().create(water))), "Should replace short_grass with water");
                        FluidUnit grassFluid = TestAssertions.assertNotNull(overworld.getFluid(grassPos), "Water should exist where short_grass was");
                        TestAssertions.assertTrue(grassFluid.source(), "Water replacing short_grass should be a source");
                    } finally {
                        overworld.setFluid(basePos, null);
                        overworld.setFluid(flowPos, null);
                        overworld.setBlock(stairsPos, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setFluid(grassPos, null);
                    }
                })
                .build(id));
    }

    private static void verifyProperties(@NotNull Nexo nexo) {
        Location canonicalId = Location.of("minecraft", "fluid/flowing_water/level");
        Location legacyId = Location.of("minecraft", "flowing_water/level");
        Feature.Identity<DataBase<?>> canonical = nexo.features().get(Feature.Type.data(), canonicalId);
        TestAssertions.assertTrue(canonical.get() instanceof DataBase.Constrained<?> data && data.values().size() == 8,
                "The canonical flowing water level should expose the eight fluid levels");
        TestAssertions.assertEquals(canonical, nexo.features().get(Feature.Type.data(), legacyId), "The old ID should alias the same registered data");
        TestAssertions.assertEquals(canonical, nexo.minecraft().v1212().feature(Feature.Type.data(), legacyId),
                "Versioned lookup should resolve the unambiguous fluid alias");
        TestAssertions.assertEquals(canonical, nexo.minecraft().v1212().properties().block().flowingWaterLevel(),
                "The historical accessor should resolve through the fluid owner");
        TestAssertions.assertEquals(canonical, nexo.minecraft().v1212().properties().fluid().flowingWaterLevel(),
                "The fluid-qualified accessor should resolve the same property");

        Location missingId = NexoTestMod.id("Native-incompatible/value");
        TestAssertions.assertEquals(missingId, nexo.features().get(Feature.Type.data(), missingId).location(),
                "A Nexo-only location should remain available for normal data lookup");

        Location blockId = Location.of("minecraft", "water/level");
        var blockProperty = nexo.minecraft().v2640().properties().block().waterLevel();
        TestAssertions.assertEquals(blockId, blockProperty.location(), "The shared historical ID should belong to the block");
        TestAssertions.assertEquals(16, blockProperty.get().values().size(), "The block should retain its sixteen levels");
        TestAssertions.assertEquals(null, nexo.minecraft().v2640().properties().fluid().waterLevel().orNull(),
                "The unified fluid level should not resolve to the unrelated block property");
    }

}
