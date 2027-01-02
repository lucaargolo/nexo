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
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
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
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public final class LootTest {

    public static final Location LOOT_BLOCK = NexoTestMod.id("loot_test_block");
    public static final Location LOOT_GEM = NexoTestMod.id("loot_test_gem");
    public static final Location LOOT_BONUS = NexoTestMod.id("loot_test_bonus");
    public static final Feature.Tag CUSTOM_LOOT_TAG = new Feature.Tag(NexoTestMod.id("custom_loot"));

    private LootTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Resource<Model> itemModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/item_custom.json"));
        Resource<Model> blockModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));

        Feature.Identity<SimpleItem> lootGem = nexo.features().register(Feature.Type.ITEM, LOOT_GEM, (id, policy) -> new SimpleItem(id, itemModel, category));
        Feature.Identity<SimpleItem> lootBonus = nexo.features().register(Feature.Type.ITEM, LOOT_BONUS, (id, policy) -> new SimpleItem(id, itemModel, category));
        Location lootTierId = NexoTestMod.id("loot_tier");
        Feature.Identity<IntegerData> tierData = nexo.features().register(Feature.Type.DATA, lootTierId, (id, policy) -> new IntegerData(id, 1));

        Feature.Identity<SimpleBlock> lootBlock = nexo.features().register(Feature.Type.BLOCK, LOOT_BLOCK, (id, policy) -> new SimpleBlock(id, blockModel));
        nexo.features().register(Feature.Type.ITEM, LOOT_BLOCK, (id, policy) -> new BlockItem(id, lootBlock, category));

        // Nested bonus loot table
        Location nestedBonusId = NexoTestMod.id("loot_nested_bonus");
        Feature.Identity<SimpleLoot> nestedBonus = nexo.features().register(Feature.Type.LOOT, nestedBonusId, (id, policy) -> SimpleLoot.builder()
                .pool(LootPool.builder()
                        .rolls(1)
                        .entry(LootEntry.item("drops", lootBonus, 1, 2, 2))
                        .build())
                .build(id));

        // Block loot registered at the same location as lootBlock (resolved by SimpleBlock.loot())
        Feature.Identity<SimpleLoot> blockLoot = nexo.features().register(Feature.Type.LOOT, LOOT_BLOCK, (id, policy) -> SimpleLoot.builder(BlockLootRole::new)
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
                        .build(id));

        // Multi-vault (item + fluid) loot table
        Feature.Identity<FluidBase> water = nexo.minecraft().v1211().fluids().water();
        Location mixedLootId = NexoTestMod.id("loot_mixed_vault");
        Feature.Identity<SimpleLoot> mixedLoot = nexo.features().register(Feature.Type.LOOT, mixedLootId, (id, policy) -> SimpleLoot.builder()
                .tag(CUSTOM_LOOT_TAG)
                .pool(LootPool.builder()
                        .rolls(1)
                        .entry(LootEntry.item("items", lootGem, 1, 1, 1))
                        .build())
                .generate((unit, world, random, simulate) -> {
                    FluidUnit waterUnit = nexo.units().create(water);
                    if (waterUnit == null) {
                        return false;
                    }
                    Vault<FluidUnit> fluidVault = unit.vault(FluidUnit.class, "fluids");
                    return fluidVault != null && fluidVault.insert(waterUnit, 250, simulate) > 0;
                })
                .build(id));

        // 1. Custom loot pools, nested loot, data conditions, simulation, fluid vaults, and LootGenerateEvent
        Location customVaultsTestId = NexoTestMod.id("loot_custom_vaults");
        nexo.features().register(Feature.Type.TEST, customVaultsTestId, (id, policy) -> SimpleTest.server()
                .onServer(ctx -> {
                    WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "LootTest server test requires an active world");

                    // SimpleBlock.loot() automatically resolves the LootBase at the block's location
                    TestAssertions.assertEquals(blockLoot.get(), lootBlock.get().loot(), "SimpleBlock.loot() must resolve registered LootBase");
                    TestAssertions.assertTrue(blockLoot.get().is(CUSTOM_LOOT_TAG), "Custom loot must preserve tags");
                    TestAssertions.assertTrue(blockLoot.get().has(BlockLootRole.class), "Block loot must report BlockLootRole");

                    // Querying via WorldUnit
                    LootBase lookedUp = TestAssertions.assertNotNull(world.loot(LOOT_BLOCK).orElse(null), "WorldUnit.loot(location) must find registered Nexo loot");
                    TestAssertions.assertEquals(blockLoot.get(), lookedUp, "WorldUnit.loot(location) must return exact registered loot");
                    TestAssertions.assertTrue(world.loots(CUSTOM_LOOT_TAG).contains(blockLoot.get()), "WorldUnit.loots(tag) must include tagged custom loot");

                    // Standalone owned vault + simulation
                    LootUnit standalone = TestAssertions.assertNotNull(nexo.units().create(blockLoot), "standalone loot unit");
                    TestAssertions.assertTrue(standalone.canGenerate(new Random(1234L)), "Simulation must succeed for empty owned vault");
                    Vault<ItemUnit> ownedDrops = TestAssertions.assertNotNull(standalone.vault(ItemUnit.class, "drops"), "Owned drops vault must exist");
                    TestAssertions.assertTrue(ownedDrops.isEmpty(), "Simulation must not mutate owned vault");

                    // Actual generation (tier 1 -> only 3x lootGem, no nested bonus)
                    TestAssertions.assertTrue(standalone.generate(new Random(1234L)), "Generation must succeed");
                    TestAssertions.assertEquals(3, countItem(ownedDrops, lootGem.get()), "Tier 1 must generate 3x lootGem");
                    TestAssertions.assertEquals(0, countItem(ownedDrops, lootBonus.get()), "Tier 1 must not trigger tier-2 nested bonus");

                    // External VaultProvider + tier 2 -> 3x lootGem + 2x lootBonus
                    TestVaults.MemoryItemGridVault externalDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                    TestVaults.MapVaultProvider provider = new TestVaults.MapVaultProvider()
                            .put(ItemUnit.class, "drops", externalDrops);
                    BlockUnit blockUnit = TestAssertions.assertNotNull(nexo.units().create(lootBlock), "lootBlock unit");
                    LootUnit tier2Unit = TestAssertions.assertNotNull(
                            world.loot(blockLoot, provider, new BlockLootRole(blockUnit, new Vector3i(0, 64, 0), null, null)),
                            "tier2 loot unit"
                    );
                    tier2Unit.setData(tierData, 2);
                    TestAssertions.assertTrue(tier2Unit.generate(new Random(5678L)), "Tier 2 generation must succeed");
                    TestAssertions.assertEquals(3, countItem(externalDrops, lootGem.get()), "Tier 2 must generate 3x lootGem");
                    TestAssertions.assertEquals(2, countItem(externalDrops, lootBonus.get()), "Tier 2 must trigger nested 2x lootBonus");

                    // Multi-vault (item + fluid) generation
                    if (water.isPresent()) {
                        TestVaults.MemoryItemGridVault itemVault = new TestVaults.MemoryItemGridVault(nexo, 1, 1);
                        TestVaults.MemoryFluidVault fluidVault = new TestVaults.MemoryFluidVault(nexo, 1, 1000);
                        TestVaults.MapVaultProvider mixedProvider = new TestVaults.MapVaultProvider()
                                .put(ItemUnit.class, "items", itemVault)
                                .put(FluidUnit.class, "fluids", fluidVault);
                        LootUnit mixedUnit = TestAssertions.assertNotNull(world.loot(mixedLoot, mixedProvider), "mixed loot unit");
                        TestAssertions.assertTrue(mixedUnit.generate(new Random(99L)), "Mixed item+fluid loot must succeed");
                        TestAssertions.assertEquals(1, countItem(itemVault, lootGem.get()), "Mixed loot must insert 1x lootGem");
                        TestAssertions.assertEquals(250, fluidVault.get(0).amount(), "Mixed loot must insert 250 fluid units");
                    }

                    // LootGenerateEvent modification + cancellation
                    AtomicInteger eventCount = new AtomicInteger();
                    Predicate<LootGenerateEvent> modifier = event -> {
                        if (event.loot().feature().identity().equals(blockLoot)) {
                            eventCount.incrementAndGet();
                            Vault<ItemUnit> drops = event.loot().vault(ItemUnit.class, "drops");
                            ItemUnit bonusUnit = nexo.units().create(lootBonus, 1);
                            if (drops != null && bonusUnit != null) {
                                drops.insert(bonusUnit, 1, false);
                            }
                        }
                        return true;
                    };
                    nexo.events().on(LootGenerateEvent.class, modifier);
                    try {
                        TestVaults.MemoryItemGridVault modDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit modUnit = TestAssertions.assertNotNull(
                                world.loot(blockLoot, new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", modDrops)),
                                "mod loot unit"
                        );
                        TestAssertions.assertTrue(modUnit.generate(new Random(7L)), "Modified loot generation must succeed");
                        TestAssertions.assertEquals(1, eventCount.get(), "LootGenerateEvent must fire once");
                        TestAssertions.assertEquals(3, countItem(modDrops, lootGem.get()), "Base drops must remain present");
                        TestAssertions.assertEquals(1, countItem(modDrops, lootBonus.get()), "Event listener must be able to inject bonus drops");
                    } finally {
                        nexo.events().off(LootGenerateEvent.class, modifier);
                    }

                    Predicate<LootGenerateEvent> canceller = event -> !event.loot().feature().identity().equals(blockLoot);
                    nexo.events().on(LootGenerateEvent.class, canceller);
                    try {
                        TestVaults.MemoryItemGridVault cancelDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit cancelUnit = TestAssertions.assertNotNull(
                                world.loot(blockLoot, new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", cancelDrops)),
                                "cancel loot unit"
                        );
                        TestAssertions.assertFalse(cancelUnit.generate(new Random(7L)), "Canceled LootGenerateEvent must return false");
                    } finally {
                        nexo.events().off(LootGenerateEvent.class, canceller);
                    }
                })
                .build(id));

        // 2. Vanilla Minecraft loot wrapping (BlockBase.loot(), chest loot, WorldUnit queries)
        if (nexo.platform().is("minecraft")) {
            Location vanillaLootTestId = NexoTestMod.id("loot_minecraft_vanilla");
            nexo.features().register(Feature.Type.TEST, vanillaLootTestId, (id, policy) -> SimpleTest.server()
                    .onServer(ctx -> {
                        WorldUnit world = TestAssertions.assertNotNull(ctx.world(), "LootTest vanilla server test requires an active world");

                        // Vanilla block loot via BlockBase.loot()
                        Feature.Identity<BlockBase> dirtBlockRef = nexo.minecraft().v1211().blocks().dirt();
                        BlockBase dirtBlock = TestAssertions.assertNotNull(dirtBlockRef.orElse(null), "Missing minecraft:dirt block");
                        ItemBase dirtItem = TestAssertions.assertNotNull(nexo.minecraft().v1211().items().dirt().orElse(null), "Missing minecraft:dirt item");
                        LootBase dirtLoot = TestAssertions.assertNotNull(dirtBlock.loot(), "minecraft:dirt must expose a LootBase");
                        TestAssertions.assertTrue(dirtLoot.has(BlockLootRole.class), "Vanilla block loot must carry BlockLootRole");

                        TestVaults.MemoryItemGridVault dirtDrops = new TestVaults.MemoryItemGridVault(nexo, 3, 1);
                        LootUnit dirtUnit = TestAssertions.assertNotNull(world.loot(
                                dirtLoot.identity(),
                                new TestVaults.MapVaultProvider().put(ItemUnit.class, "drops", dirtDrops),
                                new BlockLootRole(Objects.requireNonNull(nexo.units().create(dirtBlockRef)), new Vector3i(0, 64, 0), null, null)
                        ), "dirt loot unit");
                        TestAssertions.assertTrue(dirtUnit.canGenerate(new Random(42L)), "Vanilla dirt loot simulation must succeed");
                        TestAssertions.assertTrue(dirtDrops.isEmpty(), "Vanilla dirt loot simulation must not mutate vault");
                        TestAssertions.assertTrue(dirtUnit.generate(new Random(42L)), "Vanilla dirt loot generation must succeed");
                        TestAssertions.assertEquals(1, countItem(dirtDrops, dirtItem), "Breaking dirt must generate 1x minecraft:dirt");

                        // Vanilla chest loot via MinecraftPlatform.loots()
                        Feature.Identity<LootBase> dungeonChestRef = nexo.minecraft().v1211().loots().chest().simpleDungeon();
                        LootBase dungeonChest = TestAssertions.assertNotNull(
                                dungeonChestRef.orElse(null),
                                "MinecraftPlatform.loots() must expose minecraft:chests/simple_dungeon"
                        );
                        TestAssertions.assertTrue(dungeonChest.has(ContainerLootRole.class), "Vanilla chest loot must carry ContainerLootRole");

                        TestVaults.MemoryItemGridVault chestVault = new TestVaults.MemoryItemGridVault(nexo, 9, 3);
                        LootUnit chestUnit = TestAssertions.assertNotNull(world.loot(
                                dungeonChestRef,
                                new TestVaults.MapVaultProvider().put(ItemUnit.class, "inventory", chestVault),
                                new ContainerLootRole(new Vector3i(0, 64, 0), null)
                        ), "dungeon chest loot unit");
                        TestAssertions.assertTrue(chestUnit.generate(new Random(1337L)), "Vanilla dungeon chest loot must generate items");
                        TestAssertions.assertFalse(chestVault.isEmpty(), "Dungeon chest vault must not be empty after generation");

                        // WorldUnit.loots() discovery
                        Collection<LootBase> allLoots = world.loots();
                        TestAssertions.assertTrue(allLoots.size() > 10, "WorldUnit.loots() must expose vanilla loot tables");
                        TestAssertions.assertFalse(world.loots(BlockLootRole.class).isEmpty(), "WorldUnit.loots(BlockLootRole) must not be empty");
                        TestAssertions.assertFalse(world.loots(ContainerLootRole.class).isEmpty(), "WorldUnit.loots(ContainerLootRole) must not be empty");
                    })
                    .build(id));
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
