package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;

public final class VaultTest {

    private VaultTest() {

    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        DataBase<String> storedFluidId = nexo.registerFeature(new StringData(""), NexoTestMod.id("vault_test_fluid_id"));
        DataBase<Integer> storedFluidAmount = nexo.registerFeature(new IntegerData(0), NexoTestMod.id("vault_test_fluid_amount"));
        DataBase<String> storedItemId = nexo.registerFeature(new StringData(""), NexoTestMod.id("vault_test_item_id"));
        DataBase<Integer> storedItemCount = nexo.registerFeature(new IntegerData(0), NexoTestMod.id("vault_test_item_count"));

        ItemBase portableTank = nexo.registerFeature(new SimpleItem((ModelResource) null, category) {
            @Override
            @SuppressWarnings("unchecked")
            public <U extends Unit<?>> @NotNull Map<String, Function<ItemUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                if (type == FluidUnit.class) {
                    return Map.of("tank", unit -> {
                        FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
                        int capacity = nexo.unit(water).divisor() * 4;
                        return (Vault.Slotted<U>) new DataFluidVault(nexo, unit, storedFluidId, storedFluidAmount, capacity);
                    });
                }
                return Map.of();
            }
        }, NexoTestMod.id("portable_tank"));

        ItemBase itemPouch = nexo.registerFeature(new SimpleItem((ModelResource) null, category) {
            @Override
            @SuppressWarnings("unchecked")
            public <U extends Unit<?>> @NotNull Map<String, Function<ItemUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                if (type == ItemUnit.class) {
                    return Map.of("pouch", unit -> (Vault.Slotted<U>) new DataItemVault(nexo, unit, storedItemId, storedItemCount));
                }
                return Map.of();
            }
        }, NexoTestMod.id("item_pouch"));

        BlockBase itemCrate = nexo.registerFeature(new SimpleBlock(null) {
            @Override
            public @NotNull List<@NotNull DataBase<?>> initialData() {
                return List.of(storedItemId, storedItemCount);
            }

            @Override
            @SuppressWarnings("unchecked")
            public <U extends Unit<?>> @NotNull Map<String, Function<BlockUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                if (type == ItemUnit.class) {
                    return Map.of("crate", unit -> (Vault.Slotted<U>) new DataItemVault(nexo, unit, storedItemId, storedItemCount));
                }
                return Map.of();
            }
        }, NexoTestMod.id("item_crate"));

        BlockBase fluidTank = nexo.registerFeature(new SimpleBlock(null) {
            @Override
            public @NotNull List<@NotNull DataBase<?>> initialData() {
                return List.of(storedFluidId, storedFluidAmount);
            }

            @Override
            @SuppressWarnings("unchecked")
            public <U extends Unit<?>> @NotNull Map<String, Function<BlockUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
                if (type == FluidUnit.class) {
                    return Map.of("tank", unit -> {
                        FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
                        int capacity = nexo.unit(water).divisor() * 4;
                        return (Vault.Slotted<U>) new DataFluidVault(nexo, unit, storedFluidId, storedFluidAmount, capacity);
                    });
                }
                return Map.of();
            }
        }, NexoTestMod.id("fluid_tank"));

        registerItemFluidVaults(nexo, portableTank, storedFluidId, storedFluidAmount);
        registerItemItemVaults(nexo, itemPouch, storedItemId, storedItemCount);
        registerBlockItemVaults(nexo, itemCrate, storedItemCount);
        registerBlockFluidVaults(nexo, fluidTank, storedFluidAmount);
    }

    private static void registerItemFluidVaults(
            @NotNull Nexo nexo,
            @NotNull ItemBase portableTank,
            @NotNull DataBase<String> storedFluidId,
            @NotNull DataBase<Integer> storedFluidAmount
    ) {
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    try {
                        EntityUnit player = test.player(0);
                        FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
                    int bucket = nexo.unit(water).divisor();
                    ItemBase emptyBucket = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "bucket")));
                    ItemBase waterBucket = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "water_bucket")));

                    @SuppressWarnings("unchecked")
                    Vault.Slotted<ItemUnit> inventory = (Vault.Slotted<ItemUnit>) Objects.requireNonNull(player.vault(ItemUnit.class, "inventory"));
                    inventory.clear();

                    // 1. Creative mode: water bucket fills tank without consuming the bucket
                    TestVaults.MemoryFluidVault tank = new TestVaults.MemoryFluidVault(nexo, 1, bucket * 4);
                    inventory.set(0, nexo.unit(waterBucket));
                    ItemUnit held = inventory.get(0);
                    TestAssertions.assertTrue(held.vaults(FluidUnit.class).contains("fluid"), "Vanilla water bucket should expose fluid vault");
                    Vault<FluidUnit> bucketVault = Objects.requireNonNull(held.vault(FluidUnit.class, "fluid"));
                    TestAssertions.assertTrue(tank.interact(player, bucketVault), "Creative water bucket should empty into tank");
                    TestAssertions.assertEquals(bucket, tank.get(0).amount(), "Tank should hold 1 bucket after creative water bucket");
                    TestAssertions.assertEquals(waterBucket, inventory.get(0).feature(), "Creative water bucket should not be consumed");

                    test.runCommand("gamemode survival @a");
                    try {
                        // 2. Survival mode: vanilla water bucket -> empty into tank
                        tank.clear();
                        inventory.clear();
                        inventory.set(0, nexo.unit(waterBucket));
                        held = inventory.get(0);
                        bucketVault = Objects.requireNonNull(held.vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(tank.interact(player, bucketVault), "Water bucket should empty into tank");
                        TestAssertions.assertEquals(bucket, tank.get(0).amount(), "Tank should hold 1 bucket after emptying water bucket");
                        TestAssertions.assertEquals(water, tank.get(0).feature(), "Tank fluid should be water");
                        TestAssertions.assertEquals(emptyBucket, inventory.get(0).feature(), "Water bucket should become empty bucket");

                        // 3. Survival mode: vanilla empty bucket -> fill from tank
                        held = inventory.get(0);
                        bucketVault = Objects.requireNonNull(held.vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(tank.interact(player, bucketVault), "Empty bucket should fill from tank");
                        TestAssertions.assertTrue(tank.isEmpty(), "Tank should be empty after filling bucket");
                        TestAssertions.assertEquals(waterBucket, inventory.get(0).feature(), "Empty bucket should become water bucket");

                        // 4. Survival mode: stacked empty buckets -> shrink stack and stow filled bucket
                        inventory.clear();
                        tank.insert(nexo.unit(water), bucket, false);
                        inventory.set(0, nexo.unit(emptyBucket, 4));
                        held = inventory.get(0);
                        bucketVault = Objects.requireNonNull(held.vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(tank.interact(player, bucketVault), "Stacked empty buckets should fill one bucket from tank");
                        TestAssertions.assertTrue(tank.isEmpty(), "Tank should be empty after filling from stacked buckets");
                        TestAssertions.assertEquals(emptyBucket, inventory.get(0).feature(), "Main hand should still hold empty buckets");
                        TestAssertions.assertEquals(3, inventory.get(0).amount(), "Empty bucket stack should shrink from 4 to 3");
                        boolean foundFilled = false;
                        for (int slot = 0; slot < inventory.slots(); slot++) {
                            ItemUnit stack = inventory.get(slot);
                            if (stack.feature() == waterBucket && stack.amount() == 1) {
                                foundFilled = true;
                                break;
                            }
                        }
                        TestAssertions.assertTrue(foundFilled, "Filled water bucket should be stowed in player inventory");
                    } finally {
                        test.runCommand("gamemode creative @a");
                    }

                    // 5. Custom Nexo component-backed fluid item (custom vault key + Vault.interact)
                    ItemUnit portableUnit = nexo.unit(portableTank);
                    TestAssertions.assertEquals(Set.of("tank"), portableUnit.vaults(FluidUnit.class), "Custom Nexo fluid item should expose its VaultFactory key");
                    Vault<FluidUnit> portableVault = Objects.requireNonNull(portableUnit.vault(FluidUnit.class, "tank"));
                    int inserted = portableVault.insert(nexo.unit(water), bucket * 2, false);
                    TestAssertions.assertEquals(bucket * 2, inserted, "Portable tank should accept 2 buckets of water");
                    TestAssertions.assertEquals(bucket * 2, portableUnit.getData(storedFluidAmount), "Portable tank data should persist amount");

                    TestAssertions.assertTrue(tank.interact(player, portableVault), "Portable tank should transfer fluid into block tank");
                    TestAssertions.assertEquals(bucket * 2, tank.get(0).amount(), "Block tank should receive 2 buckets from portable tank");
                    TestAssertions.assertTrue(portableVault.isEmpty(), "Portable tank should be empty after transfer");
                    TestAssertions.assertEquals(0, portableUnit.getData(storedFluidAmount), "Portable tank data should be cleared");

                    TestAssertions.assertTrue(tank.interact(player, portableVault), "Empty portable tank should refill from block tank");
                    TestAssertions.assertTrue(tank.isEmpty(), "Block tank should be empty after refilling portable tank");
                    TestAssertions.assertEquals(bucket * 2, portableUnit.getData(storedFluidAmount), "Portable tank data should persist refilled amount");

                    // 6. Single-vault Vault.interact(EntityUnit) default and override
                    TestAssertions.assertTrue(!tank.interact(player), "Default Vault.interact(EntityUnit) should return false");
                    AtomicInteger customCalls = new AtomicInteger();
                    DataFluidVault drinkable = new DataFluidVault(nexo, portableUnit, storedFluidId, storedFluidAmount, bucket * 4) {
                        @Override
                        public boolean interact(@NotNull EntityUnit entity) {
                            customCalls.incrementAndGet();
                            return true;
                        }
                    };
                    TestAssertions.assertTrue(drinkable.interact(player), "Overridden Vault.interact(EntityUnit) should return true");
                    TestAssertions.assertTrue(drinkable.slot(0).interact(player), "Vault.Slot.interact(EntityUnit) should delegate to parent vault");
                    TestAssertions.assertEquals(2, customCalls.get(), "Custom interact(EntityUnit) should be invoked twice");
                    } finally {
                        test.signal("done");
                    }
                })
                .build(), NexoTestMod.id("item_fluid_vaults"));
    }

    private static void registerItemItemVaults(
            @NotNull Nexo nexo,
            @NotNull ItemBase itemPouch,
            @NotNull DataBase<String> storedItemId,
            @NotNull DataBase<Integer> storedItemCount
    ) {
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    try {
                        EntityUnit player = test.player(0);
                        ItemBase diamond = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "diamond")));
                    ItemBase emerald = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "emerald")));

                    // 1. Custom Nexo component-backed item vault (custom key + insert/extract persistence)
                    ItemUnit pouchUnit = nexo.unit(itemPouch);
                    TestAssertions.assertEquals(Set.of("pouch"), pouchUnit.vaults(ItemUnit.class), "Custom Nexo item container should expose its VaultFactory key");
                    Vault<ItemUnit> pouchVault = Objects.requireNonNull(pouchUnit.vault(ItemUnit.class, "pouch"));
                    TestAssertions.assertTrue(pouchVault.isEmpty(), "Fresh pouch vault should be empty");

                    int inserted = pouchVault.insert(nexo.unit(diamond), 12, false);
                    TestAssertions.assertEquals(12, inserted, "Pouch vault should accept 12 diamonds");
                    TestAssertions.assertEquals("minecraft:diamond", pouchUnit.getData(storedItemId), "Pouch data should persist stored item id");
                    TestAssertions.assertEquals(12, pouchUnit.getData(storedItemCount), "Pouch data should persist stored count");

                    // 2. Vault.interact(EntityUnit, Vault) between item vault and target item vault
                    TestVaults.MemoryItemGridVault bin = new TestVaults.MemoryItemGridVault(nexo, 2, 1);
                    TestAssertions.assertTrue(bin.interact(player, pouchVault), "Pouch should empty into item bin");
                    TestAssertions.assertEquals(diamond, bin.get(0).feature(), "Bin should hold diamonds from pouch");
                    TestAssertions.assertEquals(12, bin.get(0).amount(), "Bin should hold 12 diamonds");
                    TestAssertions.assertTrue(pouchVault.isEmpty(), "Pouch should be empty after emptying into bin");
                    TestAssertions.assertEquals(0, pouchUnit.getData(storedItemCount), "Pouch count data should be 0");

                    TestAssertions.assertTrue(bin.interact(player, pouchVault), "Empty pouch should refill from item bin");
                    TestAssertions.assertTrue(bin.isEmpty(), "Bin should be empty after refilling pouch");
                    TestAssertions.assertEquals(12, pouchUnit.getData(storedItemCount), "Pouch should hold 12 diamonds again");

                    // 3. Vault.interact(EntityUnit, Vault) with player inventory vault
                    @SuppressWarnings("unchecked")
                    Vault.Slotted<ItemUnit> inventory = (Vault.Slotted<ItemUnit>) Objects.requireNonNull(player.vault(ItemUnit.class, "inventory"));
                    inventory.clear();
                    inventory.set(0, nexo.unit(emerald, 5));
                    pouchVault.clear();
                    TestAssertions.assertTrue(pouchVault.interact(player, inventory), "Pouch should pull emeralds from player inventory");
                    TestAssertions.assertEquals("minecraft:emerald", pouchUnit.getData(storedItemId), "Pouch should now store emeralds");
                    TestAssertions.assertEquals(5, pouchUnit.getData(storedItemCount), "Pouch should hold 5 emeralds");
                    TestAssertions.assertTrue(inventory.isEmpty(0), "Player inventory slot 0 should be empty after transfer");
                    } finally {
                        test.signal("done");
                    }
                })
                .build(), NexoTestMod.id("item_item_vaults"));
    }

    private static void registerBlockItemVaults(
            @NotNull Nexo nexo,
            @NotNull BlockBase itemCrate,
            @NotNull DataBase<Integer> storedItemCount
    ) {
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    EntityUnit player = test.player(0);
                    WorldUnit world = Objects.requireNonNull(test.world());
                    BlockBase chest = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "chest")));
                    BlockBase air = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "air")));
                    ItemBase goldIngot = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "gold_ingot")));
                    ItemBase ironIngot = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "iron_ingot")));

                    Vector3i chestPos = new Vector3i(4, 65, 4);
                    Vector3i cratePos = new Vector3i(6, 65, 4);
                    try {
                        // 1. Vanilla chest block item vault
                        TestAssertions.assertTrue(world.setBlock(chestPos, nexo.unit(chest)), "Should place vanilla chest");
                        BlockUnit chestUnit = Objects.requireNonNull(world.getBlock(chestPos));
                        TestAssertions.assertTrue(chestUnit.vaults(ItemUnit.class).contains("inventory"), "Vanilla chest should expose inventory vault");
                        Vault<ItemUnit> chestVault = Objects.requireNonNull(chestUnit.vault(ItemUnit.class, "inventory"));
                        TestAssertions.assertTrue(chestVault.isEmpty(), "Fresh chest should be empty");
                        TestAssertions.assertEquals(16, chestVault.insert(nexo.unit(goldIngot), 16, false), "Chest should accept 16 gold ingots");
                        TestAssertions.assertTrue(!chestVault.isEmpty(), "Chest should no longer be empty");

                        // 2. Custom Nexo block item vault
                        TestAssertions.assertTrue(world.setBlock(cratePos, nexo.unit(itemCrate)), "Should place Nexo item crate");
                        BlockUnit crateUnit = Objects.requireNonNull(world.getBlock(cratePos));
                        TestAssertions.assertEquals(Set.of("crate"), crateUnit.vaults(ItemUnit.class), "Nexo item crate should expose its VaultFactory key");
                        Vault<ItemUnit> crateVault = Objects.requireNonNull(crateUnit.vault(ItemUnit.class, "crate"));
                        TestAssertions.assertTrue(crateVault.isEmpty(), "Fresh crate should be empty");

                        // 3. Vault.interact(EntityUnit, Vault) between Nexo block crate and vanilla chest
                        TestAssertions.assertTrue(crateVault.interact(player, chestVault), "Crate should pull gold ingots from vanilla chest");
                        TestAssertions.assertTrue(chestVault.isEmpty(), "Vanilla chest should be empty after transfer");
                        TestAssertions.assertEquals(16, crateUnit.getData(storedItemCount), "Crate data should persist 16 gold ingots");

                        TestAssertions.assertTrue(crateVault.interact(player, chestVault), "Empty chest should receive gold ingots back from crate");
                        TestAssertions.assertEquals(0, crateUnit.getData(storedItemCount), "Crate should be empty after returning ingots");
                        TestAssertions.assertEquals(16, chestVault.extract(nexo.unit(goldIngot), 64, false), "Chest should extract 16 gold ingots");

                        // 4. Direct insert/extract on Nexo crate persists across fresh BlockUnit lookup
                        TestAssertions.assertEquals(8, crateVault.insert(nexo.unit(ironIngot), 8, false), "Crate should accept 8 iron ingots");
                        BlockUnit reloadedCrate = Objects.requireNonNull(world.getBlock(cratePos));
                        TestAssertions.assertEquals(8, reloadedCrate.getData(storedItemCount), "Reloaded crate BlockUnit should retain persisted count");
                    } finally {
                        world.setBlock(chestPos, nexo.unit(air));
                        world.setBlock(cratePos, nexo.unit(air));
                        test.signal("done");
                    }
                })
                .build(), NexoTestMod.id("block_item_vaults"));
    }

    private static void registerBlockFluidVaults(
            @NotNull Nexo nexo,
            @NotNull BlockBase fluidTank,
            @NotNull DataBase<Integer> storedFluidAmount
    ) {
        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    EntityUnit player = test.player(0);
                    WorldUnit world = Objects.requireNonNull(test.world());
                    BlockBase cauldron = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "cauldron")));
                    BlockBase air = Objects.requireNonNull(nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "air")));
                    FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
                    int bucket = nexo.unit(water).divisor();
                    ItemBase emptyBucket = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "bucket")));
                    ItemBase waterBucket = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "water_bucket")));

                    @SuppressWarnings("unchecked")
                    Vault.Slotted<ItemUnit> inventory = (Vault.Slotted<ItemUnit>) Objects.requireNonNull(player.vault(ItemUnit.class, "inventory"));

                    Vector3i cauldronPos = new Vector3i(8, 65, 4);
                    Vector3i tankPos = new Vector3i(10, 65, 4);
                    test.runCommand("gamemode survival @a");
                    try {
                        // 1. Vanilla cauldron block fluid vault + bucket interaction
                        TestAssertions.assertTrue(world.setBlock(cauldronPos, nexo.unit(cauldron)), "Should place vanilla cauldron");
                        BlockUnit cauldronUnit = Objects.requireNonNull(world.getBlock(cauldronPos));
                        TestAssertions.assertTrue(cauldronUnit.vaults(FluidUnit.class).contains("fluid"), "Vanilla cauldron should expose fluid vault");
                        Vault<FluidUnit> cauldronVault = Objects.requireNonNull(cauldronUnit.vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(cauldronVault.isEmpty(), "Fresh cauldron should be empty");

                        inventory.clear();
                        inventory.set(0, nexo.unit(waterBucket));
                        Vault<FluidUnit> bucketVault = Objects.requireNonNull(inventory.get(0).vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(cauldronVault.interact(player, bucketVault), "Water bucket should fill vanilla cauldron");
                        TestAssertions.assertTrue(!cauldronVault.isEmpty(), "Cauldron should no longer be empty");
                        TestAssertions.assertEquals(emptyBucket, inventory.get(0).feature(), "Water bucket should become empty bucket");

                        // 2. Custom Nexo block fluid vault + bucket interaction
                        TestAssertions.assertTrue(world.setBlock(tankPos, nexo.unit(fluidTank)), "Should place Nexo fluid tank");
                        BlockUnit tankUnit = Objects.requireNonNull(world.getBlock(tankPos));
                        TestAssertions.assertEquals(Set.of("tank"), tankUnit.vaults(FluidUnit.class), "Nexo fluid tank should expose its VaultFactory key");
                        Vault<FluidUnit> tankVault = Objects.requireNonNull(tankUnit.vault(FluidUnit.class, "tank"));
                        TestAssertions.assertTrue(tankVault.isEmpty(), "Fresh Nexo fluid tank should be empty");

                        // 3. Transfer fluid from vanilla cauldron into Nexo fluid tank
                        TestAssertions.assertTrue(tankVault.interact(player, cauldronVault), "Nexo tank should drain water from vanilla cauldron");
                        TestAssertions.assertTrue(cauldronVault.isEmpty(), "Vanilla cauldron should be empty after transfer");
                        TestAssertions.assertEquals(bucket, tankUnit.getData(storedFluidAmount), "Nexo tank should hold 1 bucket of water");

                        // 4. Fill empty bucket from Nexo fluid tank
                        bucketVault = Objects.requireNonNull(inventory.get(0).vault(FluidUnit.class, "fluid"));
                        TestAssertions.assertTrue(tankVault.interact(player, bucketVault), "Empty bucket should fill from Nexo fluid tank");
                        TestAssertions.assertTrue(tankVault.isEmpty(), "Nexo fluid tank should be empty after filling bucket");
                        TestAssertions.assertEquals(0, tankUnit.getData(storedFluidAmount), "Nexo tank data should persist 0");
                        TestAssertions.assertEquals(waterBucket, inventory.get(0).feature(), "Empty bucket should become water bucket");
                    } finally {
                        test.runCommand("gamemode creative @a");
                        world.setBlock(cauldronPos, nexo.unit(air));
                        world.setBlock(tankPos, nexo.unit(air));
                        test.signal("done");
                    }
                })
                .build(), NexoTestMod.id("block_fluid_vaults"));
    }

    private static class DataFluidVault implements Vault.Slotted<FluidUnit> {

        private final @NotNull Nexo nexo;
        private final @NotNull DataProvider<?> holder;
        private final @NotNull DataBase<String> fluidIdData;
        private final @NotNull DataBase<Integer> amountData;
        private final int capacity;
        private final @NotNull FluidUnit empty;

        private DataFluidVault(
                @NotNull Nexo nexo,
                @NotNull DataProvider<?> holder,
                @NotNull DataBase<String> fluidIdData,
                @NotNull DataBase<Integer> amountData,
                int capacity
        ) {
            this.nexo = nexo;
            this.holder = holder;
            this.fluidIdData = fluidIdData;
            this.amountData = amountData;
            this.capacity = capacity;
            FluidBase water = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water")));
            FluidUnit unit = nexo.unit(water);
            this.empty = unit.decrement(unit.amount(), unit.divisor());
        }

        @Override
        public @NotNull FluidUnit empty() {
            return this.empty.copy();
        }

        @Override
        public int maxStackAmount() {
            return this.capacity;
        }

        @Override
        public int slots() {
            return 1;
        }

        @Override
        public @NotNull FluidUnit get(int slot) {
            Objects.checkIndex(slot, 1);
            String id = this.holder.getData(this.fluidIdData);
            Integer amount = this.holder.getData(this.amountData);
            if (id == null || id.isEmpty() || amount == null || amount <= 0) {
                return this.empty();
            }
            FluidBase fluid = this.nexo.getFeature(Feature.Type.FLUID, Location.parse(id));
            if (fluid == null) {
                return this.empty();
            }
            FluidUnit unit = this.nexo.unit(fluid);
            int diff = amount - unit.amount();
            if (diff > 0) {
                unit = unit.increment(diff, unit.divisor());
            } else if (diff < 0) {
                unit = unit.decrement(-diff, unit.divisor());
            }
            return unit;
        }

        @Override
        public @NotNull FluidUnit set(int slot, @NotNull FluidUnit value) {
            Objects.checkIndex(slot, 1);
            FluidUnit previous = this.get(0);
            if (value.amount() <= 0 || Objects.equals(value, this.empty)) {
                this.holder.setData(this.fluidIdData, "");
                this.holder.setData(this.amountData, 0);
            } else {
                this.holder.setData(this.fluidIdData, value.feature().location().toString());
                this.holder.setData(this.amountData, value.amount());
            }
            return previous;
        }

    }

    private static final class DataItemVault implements Vault.Slotted<ItemUnit> {

        private final @NotNull Nexo nexo;
        private final @NotNull DataProvider<?> holder;
        private final @NotNull DataBase<String> itemIdData;
        private final @NotNull DataBase<Integer> countData;
        private final @NotNull ItemUnit empty;

        private DataItemVault(
                @NotNull Nexo nexo,
                @NotNull DataProvider<?> holder,
                @NotNull DataBase<String> itemIdData,
                @NotNull DataBase<Integer> countData
        ) {
            this.nexo = nexo;
            this.holder = holder;
            this.itemIdData = itemIdData;
            this.countData = countData;
            ItemBase air = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "air")));
            this.empty = nexo.unit(air, 0);
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty.copy();
        }

        @Override
        public int maxStackAmount() {
            return 64;
        }

        @Override
        public int slots() {
            return 1;
        }

        @Override
        public @NotNull ItemUnit get(int slot) {
            Objects.checkIndex(slot, 1);
            String id = this.holder.getData(this.itemIdData);
            Integer count = this.holder.getData(this.countData);
            if (id == null || id.isEmpty() || count == null || count <= 0) {
                return this.empty();
            }
            ItemBase item = this.nexo.getFeature(Feature.Type.ITEM, Location.parse(id));
            if (item == null) {
                return this.empty();
            }
            return this.nexo.unit(item, count);
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, 1);
            ItemUnit previous = this.get(0);
            if (value.amount() <= 0 || Objects.equals(value, this.empty)) {
                this.holder.setData(this.itemIdData, "");
                this.holder.setData(this.countData, 0);
            } else {
                this.holder.setData(this.itemIdData, value.feature().location().toString());
                this.holder.setData(this.countData, value.amount());
            }
            return previous;
        }

    }

}
