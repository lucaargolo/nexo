package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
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

    private WorldFluidTest() {

    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        nexo.registerFeature(SimpleTest.server()
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    WorldUnit nether = Objects.requireNonNull(test.world(Location.of("minecraft", "the_nether")));
                    FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
                    FluidBase lava = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "lava")));
                    BlockBase air = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "air")));
                    BlockBase stone = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone")));
                    BlockBase grassBlock = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "grass_block")));
                    BlockBase shortGrass = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "short_grass")));
                    BlockBase oakStairs = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "oak_stairs")));

                    // 1. FluidBase sound(Key, FluidUnit)
                    //TODO: Replace these with proper api provided keys when those are available
                    Key<Key.FluidSound> fillKey = Key.create("minecraft", "fill");
                    Key<Key.FluidSound> emptyKey = Key.create("minecraft", "empty");
                    SoundUnit waterFill = TestAssertions.assertNotNull(water.sound(fillKey, nexo.unit(water)), "Water fill sound should not be null");
                    SoundUnit waterEmpty = TestAssertions.assertNotNull(water.sound(emptyKey, nexo.unit(water)), "Water empty sound should not be null");
                    SoundUnit lavaFill = TestAssertions.assertNotNull(lava.sound(fillKey, nexo.unit(lava)), "Lava fill sound should not be null");
                    SoundUnit lavaEmpty = TestAssertions.assertNotNull(lava.sound(emptyKey, nexo.unit(lava)), "Lava empty sound should not be null");
                    TestAssertions.assertTrue(!waterFill.feature().equals(lavaFill.feature()), "Water and lava fill sounds should differ");
                    TestAssertions.assertTrue(!waterEmpty.feature().equals(lavaEmpty.feature()), "Water and lava empty sounds should differ");

                    // 2. FluidBase.evaporates(WorldUnit)
                    TestAssertions.assertTrue(!water.evaporates(overworld), "Water should not evaporate in overworld");
                    TestAssertions.assertTrue(water.evaporates(nether), "Water should evaporate in the nether");
                    TestAssertions.assertTrue(!lava.evaporates(nether), "Lava should not evaporate in the nether");

                    Vector3i basePos = new Vector3i(2, 65, 2);
                    Vector3i flowPos = new Vector3i(3, 65, 2);
                    Vector3i stairsPos = new Vector3i(6, 65, 2);
                    Vector3i grassPos = new Vector3i(8, 65, 2);
                    Vector3i grassFloor = new Vector3i(8, 64, 2);
                    try {
                        // Build a small contained stone floor so flowing water is deterministic
                        for (int dx = -1; dx <= 2; dx++) {
                            for (int dz = -1; dz <= 1; dz++) {
                                overworld.setBlock(new Vector3i(basePos.x + dx, basePos.y - 1, basePos.z + dz), nexo.unit(stone));
                            }
                        }
                        overworld.setBlock(basePos, nexo.unit(air));
                        overworld.setBlock(flowPos, nexo.unit(air));

                        // 3. Place & drain source water on air via setFluid(..., water) / setFluid(..., null)
                        TestAssertions.assertTrue(overworld.setFluid(basePos, nexo.unit(water)), "Should place water source in air");
                        FluidUnit placed = TestAssertions.assertNotNull(overworld.getFluid(basePos), "Water should exist at basePos");
                        TestAssertions.assertEquals(water, placed.feature(), "Placed fluid should be water");
                        TestAssertions.assertTrue(placed.source(), "Placed water should be a source block");

                        // 4. Flowing water should have source() == false
                        FluidUnit halfWater = nexo.unit(water);
                        halfWater = halfWater.decrement(halfWater.amount() / 2, halfWater.divisor());
                        TestAssertions.assertTrue(overworld.setFluid(flowPos, halfWater), "Should place flowing water");
                        FluidUnit flowing = TestAssertions.assertNotNull(overworld.getFluid(flowPos), "Flowing water should exist at flowPos");
                        TestAssertions.assertEquals(water, flowing.feature(), "Flowing fluid should be water");
                        TestAssertions.assertTrue(!flowing.source(), "Flowing water should report source() == false");

                        // Drain the source block via setFluid(pos, null)
                        TestAssertions.assertTrue(overworld.setFluid(basePos, null), "setFluid(pos, null) should remove liquid block");
                        TestAssertions.assertTrue(overworld.getFluid(basePos) == null, "Fluid at basePos should be cleared");

                        // 5. Waterlogging oak_stairs via setFluid(..., water) and draining via setFluid(..., null)
                        TestAssertions.assertTrue(overworld.setBlock(stairsPos, nexo.unit(oakStairs)), "Should place oak stairs");
                        TestAssertions.assertTrue(overworld.setFluid(stairsPos, nexo.unit(water)), "Should waterlog oak stairs");
                        FluidUnit loggedFluid = TestAssertions.assertNotNull(overworld.getFluid(stairsPos), "Waterlogged stairs should have water");
                        TestAssertions.assertEquals(water, loggedFluid.feature(), "Waterlogged fluid should be water");
                        TestAssertions.assertTrue(loggedFluid.source(), "Waterlogged fluid should be a source");
                        BlockUnit stairsAfterFill = TestAssertions.assertNotNull(overworld.getBlock(stairsPos), "Stairs block should still exist");
                        TestAssertions.assertEquals(oakStairs, stairsAfterFill.feature(), "Block should remain oak stairs");

                        TestAssertions.assertTrue(overworld.setFluid(stairsPos, null), "setFluid(pos, null) should drain waterlogged stairs");
                        TestAssertions.assertTrue(overworld.getFluid(stairsPos) == null, "Waterlogged stairs should be dry after drain");
                        BlockUnit stairsAfterDrain = TestAssertions.assertNotNull(overworld.getBlock(stairsPos), "Stairs should remain after draining");
                        TestAssertions.assertEquals(oakStairs, stairsAfterDrain.feature(), "Block should still be oak stairs");

                        // 6. Placing fluid over a replaceable non-air block (short_grass)
                        overworld.setBlock(grassFloor, nexo.unit(grassBlock));
                        overworld.setBlock(grassPos, nexo.unit(shortGrass));
                        TestAssertions.assertTrue(overworld.setFluid(grassPos, nexo.unit(water)), "Should replace short_grass with water");
                        FluidUnit grassFluid = TestAssertions.assertNotNull(overworld.getFluid(grassPos), "Water should exist where short_grass was");
                        TestAssertions.assertTrue(grassFluid.source(), "Water replacing short_grass should be a source");
                    } finally {
                        overworld.setFluid(basePos, null);
                        overworld.setFluid(flowPos, null);
                        overworld.setBlock(stairsPos, nexo.unit(air));
                        overworld.setFluid(grassPos, null);
                    }
                })
                .build(), NexoTestMod.id("world_fluid_interactions"));
    }

}
