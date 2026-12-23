package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.BooleanData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.DataModifier;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

public final class AttributeModifierTest {

    public static final Location MAX_HEALTH = Location.of("minecraft", "generic/max_health");
    public static final Location MOVEMENT_SPEED = Location.of("minecraft", "generic/movement_speed");
    public static final Location INTERACTION_RANGE = Location.of("minecraft", "player/block_interaction_range");

    public static final Location POWER_DATA_ID = NexoTestMod.id("test_power");
    public static final Location LABEL_DATA_ID = NexoTestMod.id("test_label");
    public static final Location FLAG_DATA_ID = NexoTestMod.id("test_flag");

    private AttributeModifierTest() {
    }

    @SuppressWarnings("unchecked")
    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        DataBase<Integer> powerData = nexo.registerFeature(new IntegerData(10), POWER_DATA_ID);
        DataBase<String> labelData = nexo.registerFeature(new StringData("base"), LABEL_DATA_ID);
        DataBase<Boolean> flagData = nexo.registerFeature(new BooleanData(false), FLAG_DATA_ID);

        nexo.registerFeature(SimpleTest.server()
                .onServer(unit -> {
                    WorldUnit world = unit.world();
                    EntityUnit player = unit.player();
                    TestAssertions.assertTrue(world != null, "AttributeModifierTest requires an active world");
                    TestAssertions.assertTrue(player != null, "AttributeModifierTest requires an active player");

                    // 1. Vanilla attributes indexed with '/' instead of '.'
                    DataBase<Double> maxHealth = (DataBase<Double>) nexo.getFeature(Feature.Type.data(), MAX_HEALTH);
                    DataBase<Double> movementSpeed = (DataBase<Double>) nexo.getFeature(Feature.Type.data(), MOVEMENT_SPEED);
                    DataBase<Double> interactionRange = (DataBase<Double>) nexo.getFeature(Feature.Type.data(), INTERACTION_RANGE);
                    TestAssertions.assertTrue(maxHealth != null, "minecraft:generic/max_health must be indexed");
                    TestAssertions.assertTrue(movementSpeed != null, "minecraft:generic/movement_speed must be indexed");
                    TestAssertions.assertTrue(interactionRange != null, "minecraft:player/block_interaction_range must be indexed");

                    // 2. EntityBase.initialData() and EntityUnit.data() expose living entity attributes
                    EntityBase playerType = nexo.getFeature(Feature.Type.ENTITY, Location.of("minecraft", "player"));
                    TestAssertions.assertTrue(playerType != null, "minecraft:player entity must be indexed");
                    TestAssertions.assertTrue(playerType.initialData().contains(maxHealth), "Player initialData() must include max_health");
                    TestAssertions.assertTrue(player.data().contains(maxHealth), "Player unit data() must include max_health");

                    // 3. Attribute base + native numeric modifiers (ADD -> MULTIPLY_BASE -> MULTIPLY_TOTAL)
                    Double originalBase = player.getBaseData(maxHealth);
                    TestAssertions.assertTrue(originalBase != null, "Player max_health base must not be null");
                    Location addId = NexoTestMod.id("health_add");
                    Location mulBaseId = NexoTestMod.id("health_mul_base");
                    Location mulTotalId = NexoTestMod.id("health_mul_total");
                    Location customId = NexoTestMod.id("health_custom");
                    try {
                        player.clearModifiers(maxHealth);
                        player.setData(maxHealth, 20.0);
                        TestAssertions.assertEquals(20.0, player.getBaseData(maxHealth), "Base max_health must be 20.0");
                        TestAssertions.assertEquals(20.0, player.getData(maxHealth), "Unmodified max_health must be 20.0");

                        player.addModifier(maxHealth, DataModifier.add(addId, 10.0, false));
                        TestAssertions.assertEquals(20.0, player.getBaseData(maxHealth), "Transient ADD must not change base");
                        TestAssertions.assertEquals(30.0, player.getData(maxHealth), "20 + 10 = 30");

                        player.addModifier(maxHealth, DataModifier.multiplyBase(mulBaseId, 0.5, true));
                        // (20 + 10) * (1 + 0.5) = 45.0
                        TestAssertions.assertEquals(45.0, player.getData(maxHealth), "(20 + 10) * 1.5 = 45");

                        player.addModifier(maxHealth, DataModifier.multiplyTotal(mulTotalId, 1.0, false));
                        // 45.0 * (1 + 1.0) = 90.0
                        TestAssertions.assertEquals(90.0, player.getData(maxHealth), "45 * 2.0 = 90");

                        TestAssertions.assertTrue(player.hasModifier(maxHealth, addId), "hasModifier must find transient ADD");
                        TestAssertions.assertTrue(player.hasModifier(maxHealth, mulBaseId), "hasModifier must find permanent MULTIPLY_BASE");
                        DataModifier<Double> permMod = player.getModifier(maxHealth, mulBaseId);
                        TestAssertions.assertTrue(permMod != null && permMod.persistent(), "Permanent attribute modifier must report persistent=true");

                        // withData mutates base without baking active modifiers
                        player.withData(maxHealth, base -> base + 4.0);
                        TestAssertions.assertEquals(24.0, player.getBaseData(maxHealth), "withData must update base to 24.0");
                        // (24 + 10) * 1.5 * 2.0 = 102.0
                        TestAssertions.assertEquals(102.0, player.getData(maxHealth), "(24 + 10) * 1.5 * 2.0 = 102");

                        // Custom transient modifier on top of native attribute
                        player.addModifier(maxHealth, DataModifier.custom(customId, (base, current) -> current != null ? current + 2.0 : null));
                        TestAssertions.assertEquals(104.0, player.getData(maxHealth), "Custom modifier must apply on top of attribute value");

                        player.removeModifier(maxHealth, addId);
                        player.removeModifier(maxHealth, customId);
                        // 24 * 1.5 * 2.0 = 72.0
                        TestAssertions.assertEquals(72.0, player.getData(maxHealth), "Removing ADD and custom modifiers must yield 72.0");

                        player.clearModifiers(maxHealth);
                        TestAssertions.assertEquals(24.0, player.getData(maxHealth), "Clearing modifiers must restore base");
                        TestAssertions.assertTrue(player.getModifiers(maxHealth).isEmpty(), "getModifiers must be empty after clear");
                    } finally {
                        player.clearModifiers(maxHealth);
                        player.setData(maxHealth, originalBase);
                    }

                    // 4. Generic modifiers on non-attribute DataBase types (ItemUnit + WorldUnit + EntityUnit)
                    ItemBase diamond = nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "diamond"));
                    TestAssertions.assertTrue(diamond != null, "minecraft:diamond must be indexed");
                    ItemUnit stack = nexo.unit(diamond);
                    stack.setData(powerData, 10);
                    stack.addModifier(powerData, DataModifier.add(NexoTestMod.id("item_add"), 5.0, true));
                    stack.addModifier(powerData, DataModifier.multiplyTotal(NexoTestMod.id("item_mul"), 1.0, false));
                    TestAssertions.assertEquals(10, stack.getBaseData(powerData), "Item base power must remain 10");
                    TestAssertions.assertEquals(30, stack.getData(powerData), "Item modified power must be (10 + 5) * 2 = 30");
                    TestAssertions.assertTrue(stack.data().contains(powerData), "Item data() must include powerData");
                    TestAssertions.assertEquals(1, stack.data().size(), "Internal modifier storage must not leak into item data()");

                    // Copy preserves persistent modifiers, drops transient modifiers
                    ItemUnit copy = stack.copy();
                    TestAssertions.assertEquals(15, copy.getData(powerData), "Copied item must retain persistent +5 modifier only");

                    // Replace + custom modifiers on StringData and BooleanData
                    stack.setData(labelData, "hello");
                    stack.addModifier(labelData, DataModifier.replace(NexoTestMod.id("label_replace"), "world", true));
                    TestAssertions.assertEquals("world", stack.getData(labelData), "Replace modifier must replace StringData");
                    stack.addModifier(labelData, DataModifier.custom(NexoTestMod.id("label_suffix"), s -> s + "!"));
                    TestAssertions.assertEquals("world!", stack.getData(labelData), "Custom modifier must apply after replace");
                    TestAssertions.assertEquals("hello", stack.getBaseData(labelData), "Base StringData must remain untouched");

                    world.setData(flagData, false);
                    world.addModifier(flagData, DataModifier.replace(NexoTestMod.id("flag_on"), true, false));
                    TestAssertions.assertEquals(Boolean.FALSE, world.getBaseData(flagData), "World base flag must stay false");
                    TestAssertions.assertEquals(Boolean.TRUE, world.getData(flagData), "World overridden flag must be true");
                    world.clearModifiers(flagData);
                    world.setData(flagData, null);
                })
                .build(), NexoTestMod.id("attribute_modifiers"));
    }

}
