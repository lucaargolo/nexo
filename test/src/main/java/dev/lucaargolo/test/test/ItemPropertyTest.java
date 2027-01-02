package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class ItemPropertyTest {

    private ItemPropertyTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Feature.Identity<ItemBase> netheriteIngotRef = nexo.minecraft().v1211().items().netheriteIngot();
        ItemBase netheriteIngot = netheriteIngotRef.get();
        ItemBase bucket = nexo.minecraft().v1211().items().bucket().get();
        Key<Key.ItemRarity> rare = Objects.requireNonNull(nexo.minecraft().v1211().keys().itemRarity().rare());

        Location copiedItemId = NexoTestMod.id("copied_netherite_item");
        Feature.Identity<ItemBase> copiedItemRef = nexo.features().register(Feature.Type.ITEM, copiedItemId, id -> new SimpleItem(id, (Resource<Model>) null, category, netheriteIngotRef));
        Location customItemId = NexoTestMod.id("custom_property_item");
        Feature.Identity<ItemBase> customItemRef = nexo.features().register(Feature.Type.ITEM, customItemId, id -> new SimpleItem(id, (Resource<Model>) null, category, netheriteIngotRef) {
            @Override
            public int maxAmount() {
                return 1;
            }

            @Override
            public @NotNull Key<Key.ItemRarity> rarity() {
                return rare;
            }

            @Override
            public @NotNull ItemBase remainder() {
                return bucket;
            }
        });
        Location durableItemId = NexoTestMod.id("durable_property_item");
        Feature.Identity<ItemBase> durableItemRef = nexo.features().register(Feature.Type.ITEM, durableItemId, id -> new SimpleItem(id, (Resource<Model>) null, category) {
            @Override
            public int durability() {
                return 250;
            }
        });

        Location testId = NexoTestMod.id("item_property");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.server()
                .onServer(test -> {
                    var items = nexo.minecraft().v1211().items();
                    var rarities = nexo.minecraft().v1211().keys().itemRarity();
                    Key<Key.ItemRarity> common = Objects.requireNonNull(rarities.common());
                    Key<Key.ItemRarity> uncommon = Objects.requireNonNull(rarities.uncommon());
                    Key<Key.ItemRarity> epic = Objects.requireNonNull(rarities.epic());

                    ItemBase enderPearl = items.enderPearl().get();
                    ItemBase diamondPickaxe = items.diamondPickaxe().get();
                    ItemBase netherStar = items.netherStar().get();
                    ItemBase dragonEgg = items.dragonEgg().get();
                    ItemBase waterBucket = items.waterBucket().get();

                    // 1. Vanilla item properties
                    TestAssertions.assertEquals(16, enderPearl.maxAmount(), "ender pearl maxAmount");
                    TestAssertions.assertEquals(0, enderPearl.durability(), "ender pearl durability");
                    TestAssertions.assertEquals(common, enderPearl.rarity(), "ender pearl rarity");
                    TestAssertions.assertTrue(!enderPearl.fireproof(), "ender pearl should not be fireproof");

                    TestAssertions.assertEquals(1, diamondPickaxe.maxAmount(), "diamond pickaxe maxAmount");
                    TestAssertions.assertEquals(1561, diamondPickaxe.durability(), "diamond pickaxe durability");
                    TestAssertions.assertEquals(uncommon, netherStar.rarity(), "nether star rarity");
                    TestAssertions.assertEquals(epic, dragonEgg.rarity(), "dragon egg rarity");
                    TestAssertions.assertTrue(netheriteIngot.fireproof(), "netherite ingot should be fireproof");
                    TestAssertions.assertEquals(bucket, waterBucket.remainder(), "water bucket remainder");

                    // 2. Template copying + overrides
                    ItemBase copiedItem = copiedItemRef.get();
                    ItemBase customItem = customItemRef.get();
                    ItemBase durableItem = durableItemRef.get();
                    TestAssertions.assertTrue(copiedItem.fireproof(), "copied item should inherit fireproof");
                    TestAssertions.assertEquals(64, copiedItem.maxAmount(), "copied item maxAmount");
                    TestAssertions.assertEquals(common, copiedItem.rarity(), "copied item rarity");

                    TestAssertions.assertTrue(customItem.fireproof(), "custom item should inherit fireproof");
                    TestAssertions.assertEquals(1, customItem.maxAmount(), "custom item maxAmount");
                    TestAssertions.assertEquals(rare, customItem.rarity(), "custom item rarity");
                    TestAssertions.assertEquals(bucket, customItem.remainder(), "custom item remainder");
                    ItemUnit customUnit = Objects.requireNonNull(nexo.units().create(customItemRef));
                    TestAssertions.assertEquals(1, customUnit.maxAmount(), "custom item unit maxAmount");

                    TestAssertions.assertEquals(250, durableItem.durability(), "durable item durability");
                    ItemUnit durableUnit = Objects.requireNonNull(nexo.units().create(durableItemRef));
                    TestAssertions.assertEquals(1, durableUnit.maxAmount(), "durable item unit maxAmount");
                })
                .build(id));
    }

}
