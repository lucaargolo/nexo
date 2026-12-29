package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public final class ItemPropertyTest {

    private ItemPropertyTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        ItemBase netheriteIngot = Objects.requireNonNull(nexo.minecraft().items().netheriteIngot());
        ItemBase bucket = Objects.requireNonNull(nexo.minecraft().items().bucket());
        Key<Key.ItemRarity> rare = Objects.requireNonNull(nexo.minecraft().itemRarities().rare());

        ItemBase copiedItem = nexo.registerFeature(new SimpleItem((Resource<Model>) null, category, netheriteIngot), NexoTestMod.id("copied_netherite_item"));
        ItemBase customItem = nexo.registerFeature(new SimpleItem((Resource<Model>) null, category, netheriteIngot) {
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
        }, NexoTestMod.id("custom_property_item"));
        ItemBase durableItem = nexo.registerFeature(new SimpleItem((Resource<Model>) null, category) {
            @Override
            public int durability() {
                return 250;
            }
        }, NexoTestMod.id("durable_property_item"));

        nexo.registerFeature(SimpleTest.server()
                .onServer(test -> {
                    var items = nexo.minecraft().items();
                    var rarities = nexo.minecraft().itemRarities();
                    Key<Key.ItemRarity> common = Objects.requireNonNull(rarities.common());
                    Key<Key.ItemRarity> uncommon = Objects.requireNonNull(rarities.uncommon());
                    Key<Key.ItemRarity> epic = Objects.requireNonNull(rarities.epic());

                    ItemBase enderPearl = Objects.requireNonNull(items.enderPearl());
                    ItemBase diamondPickaxe = Objects.requireNonNull(items.diamondPickaxe());
                    ItemBase netherStar = Objects.requireNonNull(items.netherStar());
                    ItemBase dragonEgg = Objects.requireNonNull(items.dragonEgg());
                    ItemBase waterBucket = Objects.requireNonNull(items.waterBucket());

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
                    TestAssertions.assertTrue(copiedItem.fireproof(), "copied item should inherit fireproof");
                    TestAssertions.assertEquals(64, copiedItem.maxAmount(), "copied item maxAmount");
                    TestAssertions.assertEquals(common, copiedItem.rarity(), "copied item rarity");

                    TestAssertions.assertTrue(customItem.fireproof(), "custom item should inherit fireproof");
                    TestAssertions.assertEquals(1, customItem.maxAmount(), "custom item maxAmount");
                    TestAssertions.assertEquals(rare, customItem.rarity(), "custom item rarity");
                    TestAssertions.assertEquals(bucket, customItem.remainder(), "custom item remainder");
                    ItemUnit customUnit = nexo.unit(customItem);
                    TestAssertions.assertEquals(1, customUnit.maxAmount(), "custom item unit maxAmount");

                    TestAssertions.assertEquals(250, durableItem.durability(), "durable item durability");
                    ItemUnit durableUnit = nexo.unit(durableItem);
                    TestAssertions.assertEquals(1, durableUnit.maxAmount(), "durable item unit maxAmount");
                })
                .build(), NexoTestMod.id("item_property"));
    }

}
