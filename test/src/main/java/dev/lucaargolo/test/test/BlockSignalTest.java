package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Orientation;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class BlockSignalTest {

    private BlockSignalTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Key<Key.Signal> REDSTONE_WEAK = Objects.requireNonNull(nexo.minecraft().v1211().keys().signal().redstoneWeak());
        Key<Key.Signal> REDSTONE_STRONG = Objects.requireNonNull(nexo.minecraft().v1211().keys().signal().redstoneStrong());
        Key<Key.Signal> ANALOG = Objects.requireNonNull(nexo.minecraft().v1211().keys().signal().analog());
        Location analogLevelId = NexoTestMod.id("analog_emitter_level");
        Feature.Identity<IntegerData> analogLevel = nexo.features().register(Feature.Type.data(), analogLevelId, id -> new IntegerData(id, 0));

        Location analogEmitterId = NexoTestMod.id("analog_emitter");
        Feature.Identity<BlockBase> analogEmitter = nexo.features().register(Feature.Type.BLOCK, analogEmitterId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull List<Identity<? extends DataBase<?>>> initialData() {
                return List.of(analogLevel);
            }

            @Override
            public float signal(@NotNull Key<Key.Signal> type, @NotNull BlockUnit block, @Nullable Orientation side) {
                if (type.equals(ANALOG)) {
                    Integer level = block.getData(analogLevel);
                    return level != null ? Math.clamp(level, 0, 15) / 15.0F : 0.0F;
                }
                return 0.0F;
            }
        });

        Location directionalEmitterId = NexoTestMod.id("directional_emitter");
        Feature.Identity<BlockBase> directionalEmitter = nexo.features().register(Feature.Type.BLOCK, directionalEmitterId, id -> new SimpleBlock(id, null) {
            @Override
            public float signal(@NotNull Key<Key.Signal> type, @NotNull BlockUnit block, @Nullable Orientation side) {
                if (type.equals(REDSTONE_WEAK) && side == Orientation.EAST) {
                    return 1.0F;
                }
                if (type.equals(REDSTONE_STRONG) && side == Orientation.WEST) {
                    return 1.0F;
                }
                return 0.0F;
            }
        });

        AtomicReference<Vector3i> lastNeighbor = new AtomicReference<>();
        Location neighborWatcherId = NexoTestMod.id("neighbor_watcher");
        Feature.Identity<BlockBase> neighborWatcher = nexo.features().register(Feature.Type.BLOCK, neighborWatcherId, id -> new SimpleBlock(id, null) {
            @Override
            public void onNeighborChange(@NotNull BlockUnit block, @NotNull Vector3i neighborPos) {
                lastNeighbor.set(new Vector3i(neighborPos));
            }
        });

        Location testId = NexoTestMod.id("block_signals");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> redstoneBlock = nexo.minecraft().v1211().blocks().redstoneBlock();
                    Feature.Identity<BlockBase> chest = nexo.minecraft().v1211().blocks().chest();
                    Feature.Identity<BlockBase> comparator = nexo.minecraft().v1211().blocks().comparator();
                    Feature.Identity<BlockBase> redstoneWire = nexo.minecraft().v1211().blocks().redstoneWire();
                    Feature.Identity<ItemBase> diamond = nexo.minecraft().v1211().items().diamond();

                    Duration timeout = Duration.ofSeconds(5);
                    Vector3i base = new Vector3i(10, 70, 10);

                    try {
                        // 1. Vanilla signal queries
                        Vector3i rsPos = new Vector3i(base.x, base.y, base.z);
                        Vector3i rsAdj = new Vector3i(base.x + 1, base.y, base.z);
                        Vector3i chestPos = new Vector3i(base.x + 4, base.y, base.z);
                        overworld.setBlock(rsPos, Objects.requireNonNull(nexo.units().create(redstoneBlock)));
                        overworld.setBlock(rsAdj, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(chestPos, Objects.requireNonNull(nexo.units().create(chest)));
                        test.waitTicks(2);

                        BlockUnit rsUnit = TestAssertions.assertNotNull(overworld.getBlock(rsPos), "Redstone block should exist");
                        TestAssertions.assertEquals(1.0F, redstoneBlock.get().signal(REDSTONE_WEAK, rsUnit, Orientation.EAST), "Redstone block should emit weak signal 1.0");
                        TestAssertions.assertEquals(1.0F, overworld.signal(REDSTONE_WEAK, rsAdj, Orientation.WEST), "World should read weak signal 1.0 from west");

                        BlockUnit chestUnit = TestAssertions.assertNotNull(overworld.getBlock(chestPos), "Chest should exist");
                        TestAssertions.assertEquals(0.0F, overworld.signal(ANALOG, chestPos), "Empty chest analog signal should be 0.0");
                        Vault.Slotted<ItemUnit> chestInv = Objects.requireNonNull(chestUnit.slottedVault(ItemUnit.class, "inventory"));
                        chestInv.set(0, Objects.requireNonNull(nexo.units().create(diamond)));
                        TestAssertions.assertTrue(overworld.signal(ANALOG, chestPos) > 0.0F, "Non-empty chest analog signal should be > 0.0");

                        // 2. Dynamic analog emitter read by vanilla comparator (automatic updates)
                        Vector3i analogPos = new Vector3i(base.x, base.y, base.z + 10);
                        Vector3i compPos = new Vector3i(analogPos.x + 1, analogPos.y, analogPos.z);
                        Vector3i wirePos = new Vector3i(analogPos.x + 2, analogPos.y, analogPos.z);
                        overworld.setBlock(new Vector3i(compPos.x, compPos.y - 1, compPos.z), Objects.requireNonNull(nexo.units().create(stone)));
                        overworld.setBlock(new Vector3i(wirePos.x, wirePos.y - 1, wirePos.z), Objects.requireNonNull(nexo.units().create(stone)));
                        overworld.setBlock(analogPos, Objects.requireNonNull(nexo.units().create(analogEmitter)));
                        // Vanilla comparator FACING points toward its input (west = analogPos)
                        overworld.setBlock(compPos, withFacing(Objects.requireNonNull(nexo.units().create(comparator)), "west"));
                        overworld.setBlock(wirePos, Objects.requireNonNull(nexo.units().create(redstoneWire)));
                        test.waitTicks(4);

                        TestAssertions.assertEquals(0.0F, overworld.signal(REDSTONE_WEAK, wirePos), "Initial comparator wire signal should be 0.0");

                        BlockUnit analogUnit = TestAssertions.assertNotNull(overworld.getBlock(analogPos), "Analog emitter should exist");
                        analogUnit.setData(analogLevel, 10);
                        test.waitUntil(() -> Math.abs(overworld.signal(REDSTONE_WEAK, wirePos) - (10.0F / 15.0F)) < 1.0e-4F, timeout);

                        BlockUnit analogUnit2 = TestAssertions.assertNotNull(overworld.getBlock(analogPos), "Analog emitter should still exist");
                        analogUnit2.setData(analogLevel, 0);
                        test.waitUntil(() -> overworld.signal(REDSTONE_WEAK, wirePos) == 0.0F, timeout);

                        // 3. Directional WEAK (EAST) vs STRONG (WEST) emitter
                        Vector3i dirPos = new Vector3i(base.x, base.y, base.z + 20);
                        Vector3i eastStone = new Vector3i(dirPos.x + 1, dirPos.y, dirPos.z);
                        Vector3i eastAfterStone = new Vector3i(dirPos.x + 2, dirPos.y, dirPos.z);
                        Vector3i westStone = new Vector3i(dirPos.x - 1, dirPos.y, dirPos.z);
                        Vector3i westAfterStone = new Vector3i(dirPos.x - 2, dirPos.y, dirPos.z);
                        Vector3i northPos = new Vector3i(dirPos.x, dirPos.y, dirPos.z - 1);

                        overworld.setBlock(dirPos, Objects.requireNonNull(nexo.units().create(directionalEmitter)));
                        overworld.setBlock(eastStone, Objects.requireNonNull(nexo.units().create(stone)));
                        overworld.setBlock(westStone, Objects.requireNonNull(nexo.units().create(stone)));
                        overworld.setBlock(eastAfterStone, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(westAfterStone, Objects.requireNonNull(nexo.units().create(air)));
                        overworld.setBlock(northPos, Objects.requireNonNull(nexo.units().create(air)));
                        test.waitTicks(3);

                        TestAssertions.assertEquals(1.0F, overworld.signal(REDSTONE_WEAK, eastStone, Orientation.WEST),
                                "EAST side should emit WEAK signal");
                        TestAssertions.assertEquals(0.0F, overworld.signal(REDSTONE_WEAK, eastAfterStone, Orientation.WEST),
                                "WEAK signal should not transmit through stone");
                        TestAssertions.assertEquals(1.0F, overworld.signal(REDSTONE_STRONG, westStone, Orientation.EAST),
                                "WEST side should emit STRONG signal");
                        TestAssertions.assertEquals(1.0F, overworld.signal(REDSTONE_WEAK, westAfterStone, Orientation.EAST),
                                "STRONG signal should power stone and transmit to westAfterStone");
                        TestAssertions.assertEquals(0.0F, overworld.signal(REDSTONE_WEAK, northPos, Orientation.SOUTH),
                                "NORTH side should emit no signal");

                        // 4. onNeighborChange callback
                        Vector3i watchPos = new Vector3i(base.x, base.y, base.z + 30);
                        Vector3i watchNeighbor = new Vector3i(watchPos.x + 1, watchPos.y, watchPos.z);
                        lastNeighbor.set(null);
                        overworld.setBlock(watchPos, Objects.requireNonNull(nexo.units().create(neighborWatcher)));
                        overworld.setBlock(watchNeighbor, Objects.requireNonNull(nexo.units().create(stone)));
                        test.waitUntil(() -> watchNeighbor.equals(lastNeighbor.get()), timeout);
                    } finally {
                        for (int dz = 0; dz <= 30; dz += 10) {
                            for (int dx = -2; dx <= 4; dx++) {
                                for (int dy = -1; dy <= 0; dy++) {
                                    overworld.setBlock(new Vector3i(base.x + dx, base.y + dy, base.z + dz), Objects.requireNonNull(nexo.units().create(air)));
                                }
                            }
                        }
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
