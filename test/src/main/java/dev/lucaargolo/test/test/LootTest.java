package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.LootGenerateEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.loot.LootEntry;
import dev.lucaargolo.nexo.api.feature.loot.LootPool;
import dev.lucaargolo.nexo.api.feature.loot.SimpleLoot;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.role.loot.BlockLootRole;
import dev.lucaargolo.nexo.api.role.loot.ContainerLootRole;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.Collection;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public final class LootTest {

    public static final Location LOOT_BLOCK = NexoTestMod.id("loot_test_block");
    public static final Location LOOT_GEM = NexoTestMod.id("loot_test_gem");
    public static final Location LOOT_BONUS = NexoTestMod.id("loot_test_bonus");
    public static final Feature.Tag CUSTOM_LOOT_TAG = new Feature.Tag(NexoTestMod.id("custom_loot"));

    private LootTest() {
    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        ModelResource itemModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/item_custom.json"));
        ModelResource blockModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));

        ItemBase lootGem = nexo.registerFeature(new SimpleItem(itemModel, category), LOOT_GEM);
        ItemBase lootBonus = nexo.registerFeature(new SimpleItem(itemModel, category), LOOT_BONUS);
        IntegerData tierData = nexo.registerFeature(new IntegerData(1), NexoTestMod.id("loot_tier"));

        BlockBase lootBlock = nexo.registerFeature(new SimpleBlock(blockModel), LOOT_BLOCK);
        nexo.registerFeature(new BlockItem(lootBlock, category), LOOT_BLOCK);

        // Nested bonus loot table
        LootBase nestedBonus = nexo.registerFeature(SimpleLoot.builder()
                .pool(LootPool.builder()
                        .rolls(1)
                        .entry(LootEntry.item("drops", lootBonus, 1, 2, 2))
                        .build())
                .build(), NexoTestMod.id("loot_nested_bonus"));

        // Block loot registered at the same location as lootBlock (resolved by SimpleBlock.loot())
        LootBase blockLoot = nexo.registerFeature(SimpleLoot.builder(BlockLootRole::new)
                .tag(CUSTOM_LOOT_TAG)
                .data(tierData)
                .vault(ItemUnit.class, "drops", unit -> new TestVaults.MemoryItemGridVault(nexo, 3, 1))
                .pool(LootPool.builder()
                        .rolls(1)
                        .entry(LootEntry.item("drops", lootGem, 1, 3, 3))
                        .build())
                .pool(LootPool.builder()
                        .rolls(1)
                        .when((unit, world) -> {
                            Integer tier = unit.getData(tierData);
                            return tier != null && tier >= 2;
                        })
                        .entry(LootEntry.loot(nestedBonus, 1))
                        .build())
                .build(), LOOT_BLOCK);

        // Multi-vault (item + fluid) loot table
        FluidBase water = nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "water"));
        LootBase mixedLoot = nexo.registerFeature(SimpleLoot.builder()
                .tag(CUSTOM_LOOT_TAG)
                .pool(LootPool.builder()
                        .rolls(1)
                        .entry(LootEntry.item("items", lootGem, 1, 1, 1))
                        .build())
                .generate((unit, world, random, simulate) -> {
                    if (water == null) {
                        return false;
                    }
                    Vault<FluidUnit> fluidVault = unit.vault(FluidUnit.class, "fluids");
                    return fluidVault != null && fluidVault.insert(nexo.unit(water), 250, simulate) > 0;
                })
                .build(), NexoTestMod.id("loot_mixed_vault"));

        // 1. Custom loot pools, nested loot, data conditions, simulation, fluid vaults, and LootGenerateEvent
        nexo.registerFeature(SimpleTest.server()
                .onServer(ctx -> {
                    WorldUnit world = ctx.world();

                    // SimpleBlock.loot() automatically resolves the LootBase at the block's location
                    TestAssertions.assertEquals(blockLoot, lootBlock.loot(), "SimpleBlock.loot() must resolve registered LootBase");
                    TestAssertions.assertTrue(blockLoot.is(CUSTOM_LOOT_TAG), "Custom loot must preserve tags");
                    TestAssertions.assertTrue(blockLoot.has(BlockLootRole.class), "Block loot must report BlockLootRole");

                    // Querying via WorldUnit
                    Optional<LootBase> lookedUp = world.loot(LOOT_BLOCK);
                    TestAssertions.assertTrue(lookedUp.isPresent(), "WorldUnit.loot(location) must find registered Nexo loot");
                    TestAssertions.assertEquals(blockLoot, lookedUp.get(), "WorldUnit.loot(location) must return exact registered loot");
                    TestAssertions.assertTrue(world.loots(CUSTOM_LOOT_TAG).contains(blockLoot), "WorldUnit.loots(tag) must include tagged custom loot");

                    // Standalone owned vault + simulation
                    LootUnit standalone = nexo.unit(blockLoot);
                    TestAssertions.assertTrue(standalone.canGenerate(new Random(1234L)), "Simulation must succeed for empty owned vault");
                    Vault<ItemUnit> ownedDrops = TestAssertions.assertNotNull(standalone.vault(ItemUnit.class, "drops"), "Owned drops vault must exist");
                    TestAssertions.assertTrue(ownedDrops.isEmpty(), "Simulation must not mutate owned vault");

                    // Actual generation (tier 1 -> only 3x lootGem, no nested bonus)
                    TestAssertions.assertTrue(standalone.generate(new Random(1234L)), "Generation must succeed");
                    TestAssertions.assertEquals(3, countItem(ownedDrops, lootGem), "Tier 1 must generate 3x lootGem");
                    TestAssertions.assertEquals(0, countItem(ownedDrops, lootBonus), "Tier 1 must not trigger tier-2 nested bonus");

                    // External VaultProvider + tier 2 -> 3x lootGem + 2x lootBonus
                    TestVaults.MemoryItemGridVault externalDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    TestVaults.MapVaultProvider provider = new TestVaults.MapVaultProvider()
                            .put(ItemUnit.class, "drops", externalDrops);
                    BlockUnit blockUnit = nexo.unit(lootBlock);
                    LootUnit tier2Unit = world.loot(blockLoot, provider, new BlockLootRole(blockUnit, new Vector3i(0, 64, 0), null, null));
                    tier2Unit.setData(tierData, 2);
                    TestAssertions.assertTrue(tier2Unit.generate(new Random(5678L)), "Tier 2 generation must succeed");
                    TestAssertions.assertEquals(3, countItem(externalDrops, lootGem), "Tier 2 must generate 3x lootGem");
                    TestAssertions.assertEquals(2, countItem(externalDrops, lootBonus), "Tier 2 must trigger nested 2x lootBonus");

                    // Multi-vault (item + fluid) generation
                    if (water != null) {
                        TestVaults.MemoryItemGridVault itemVault = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                        TestVaults.MemoryFluidVault fluidVault = new TestVaults.MemoryFluidVault(nexo, 1, 1000);
                        TestVaults.MapVaultProvider mixedProvider = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "items", itemVault)
                                .put(FluidUnit.class, "fluids", fluidVault);
                        LootUnit mixedUnit = world.loot(mixedLoot, mixedProvider);
                        TestAssertions.assertTrue(mixedUnit.generate(new Random(99L)), "Mixed item+fluid loot must succeed");
                        TestAssertions.assertEquals(1, countItem(itemVault, lootGem), "Mixed loot must insert 1x lootGem");
                        TestAssertions.assertEquals(250, fluidVault.get(0).amount(), "Mixed loot must insert 250 fluid units");
                    }

                    // LootGenerateEvent modification + cancellation
                    AtomicInteger eventCount = new AtomicInteger();
                    Predicate<LootGenerateEvent> modifier = event -> {
                        if (event.loot().feature().equals(blockLoot)) {
                            eventCount.incrementAndGet();
                            Vault<ItemUnit> drops = event.loot().vault(ItemUnit.class, "drops");
                            if (drops != null) {
                                drops.insert(nexo.unit(lootBonus, 1), 1, false);
                            }
                        }
                        return true;
                    };
                    nexo.on(LootGenerateEvent.class, modifier);
                    try {
                        TestVaults.MemoryItemGridVault modDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit modUnit = world.loot(blockLoot, new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", modDrops));
                        TestAssertions.assertTrue(modUnit.generate(new Random(7L)), "Modified loot generation must succeed");
                        TestAssertions.assertEquals(1, eventCount.get(), "LootGenerateEvent must fire once");
                        TestAssertions.assertEquals(3, countItem(modDrops, lootGem), "Base drops must remain present");
                        TestAssertions.assertEquals(1, countItem(modDrops, lootBonus), "Event listener must be able to inject bonus drops");
                    } finally {
                        nexo.off(LootGenerateEvent.class, modifier);
                    }

                    Predicate<LootGenerateEvent> canceller = event -> !event.loot().feature().equals(blockLoot);
                    nexo.on(LootGenerateEvent.class, canceller);
                    try {
                        TestVaults.MemoryItemGridVault cancelDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit cancelUnit = world.loot(blockLoot, new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", cancelDrops));
                        TestAssertions.assertFalse(cancelUnit.generate(new Random(7L)), "Canceled LootGenerateEvent must return false");
                    } finally {
                        nexo.off(LootGenerateEvent.class, canceller);
                    }
                })
                .build(), NexoTestMod.id("loot_custom_vaults"));

        // 2. Vanilla Minecraft loot wrapping (BlockBase.loot(), chest loot, WorldUnit queries)
        if (nexo.getPlatform().is("minecraft")) {
            nexo.registerFeature(SimpleTest.server()
                    .onServer(ctx -> {
                        WorldUnit world = ctx.world();

                        // Vanilla block loot via BlockBase.loot()
                        BlockBase dirtBlock = TestAssertions.assertNotNull(
                                nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "dirt")),
                                "Missing minecraft:dirt block"
                        );
                        ItemBase dirtItem = TestAssertions.assertNotNull(
                                nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "dirt")),
                                "Missing minecraft:dirt item"
                        );
                        LootBase dirtLoot = TestAssertions.assertNotNull(dirtBlock.loot(), "minecraft:dirt must expose a LootBase");
                        TestAssertions.assertTrue(dirtLoot.has(BlockLootRole.class), "Vanilla block loot must carry BlockLootRole");

                        TestVaults.MemoryItemGridVault dirtDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit dirtUnit = world.loot(
                                dirtLoot,
                                new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", dirtDrops),
                                new BlockLootRole(nexo.unit(dirtBlock), new Vector3i(0, 64, 0), null, null)
                        );
                        TestAssertions.assertTrue(dirtUnit.canGenerate(new Random(42L)), "Vanilla dirt loot simulation must succeed");
                        TestAssertions.assertTrue(dirtDrops.isEmpty(), "Vanilla dirt loot simulation must not mutate vault");
                        TestAssertions.assertTrue(dirtUnit.generate(new Random(42L)), "Vanilla dirt loot generation must succeed");
                        TestAssertions.assertEquals(1, countItem(dirtDrops, dirtItem), "Breaking dirt must generate 1x minecraft:dirt");

                        // Vanilla chest loot via WorldUnit.loot(Location)
                        Optional<LootBase> dungeonChest = world.loot(Location.of("minecraft", "chests/simple_dungeon"));
                        TestAssertions.assertTrue(dungeonChest.isPresent(), "WorldUnit.loot must find minecraft:chests/simple_dungeon");
                        TestAssertions.assertTrue(dungeonChest.get().has(ContainerLootRole.class), "Vanilla chest loot must carry ContainerLootRole");

                        TestVaults.MemoryItemGridVault chestVault = new TestVaults.MemoryItemGridVault(nexo, 9, 3);
                        LootUnit chestUnit = world.loot(
                                dungeonChest.get(),
                                new TestVaults.MapVaultProvider().put(ItemUnit.class, "inventory", chestVault),
                                new ContainerLootRole(new Vector3i(0, 64, 0), null)
                        );
                        TestAssertions.assertTrue(chestUnit.generate(new Random(1337L)), "Vanilla dungeon chest loot must generate items");
                        TestAssertions.assertFalse(chestVault.isEmpty(), "Dungeon chest vault must not be empty after generation");

                        // WorldUnit.loots() discovery
                        Collection<LootBase> allLoots = world.loots();
                        TestAssertions.assertTrue(allLoots.size() > 10, "WorldUnit.loots() must expose vanilla loot tables");
                        TestAssertions.assertFalse(world.loots(BlockLootRole.class).isEmpty(), "WorldUnit.loots(BlockLootRole) must not be empty");
                        TestAssertions.assertFalse(world.loots(ContainerLootRole.class).isEmpty(), "WorldUnit.loots(ContainerLootRole) must not be empty");
                    })
                    .build(), NexoTestMod.id("loot_minecraft_vanilla"));
        }
    }

    private static int countItem(@NotNull Vault<ItemUnit> vault, @NotNull ItemBase target) {
        int total = 0;
        for (ItemUnit item : vault) {
            if (!item.equals(vault.empty()) && item.feature().equals(target)) {
                total += item.amount();
            }
        }
        return total;
    }

}
