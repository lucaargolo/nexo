package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.Universe;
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

        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onServer(unit -> {
                    WorldUnit world = unit.world();
                    EntityUnit player = unit.player();
                    TestAssertions.assertTrue(world != null, "AttributeModifierTest requires an active world");
                    TestAssertions.assertTrue(player != null, "AttributeModifierTest requires an active player");

                    // 0. Internal modifier storage must never be registered as a public DataBase feature
                    TestAssertions.assertTrue(
                            nexo.getFeature(Feature.Type.data(), Location.of("nexo_minecraft", "data_modifiers")) == null,
                            "nexo_minecraft:data_modifiers must not be exposed as a DataBase feature"
                    );
                    TestAssertions.assertTrue(
                            nexo.getFeature(Feature.Type.data(), Location.of(Nexo.MOD_ID, "data_modifiers")) == null,
                            "nexo:data_modifiers must not be exposed as a DataBase feature"
                    );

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
                    Double originalSpeed = player.getBaseData(movementSpeed);
                    TestAssertions.assertTrue(originalBase != null, "Player max_health base must not be null");
                    TestAssertions.assertTrue(originalSpeed != null, "Player movement_speed base must not be null");
                    Location addId = NexoTestMod.id("health_add");
                    Location mulBaseId = NexoTestMod.id("health_mul_base");
                    Location mulTotalId = NexoTestMod.id("health_mul_total");
                    Location customId = NexoTestMod.id("health_custom");
                    Location replaceId = NexoTestMod.id("health_replace");
                    Location vanillaCmdId = NexoTestMod.id("vanilla_cmd");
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

                        // Replacing same ID (persistent -> transient) must not duplicate
                        player.addModifier(maxHealth, DataModifier.multiplyBase(mulBaseId, 0.5, false));
                        DataModifier<Double> transientMod = player.getModifier(maxHealth, mulBaseId);
                        TestAssertions.assertTrue(transientMod != null && !transientMod.persistent(), "Re-adding same ID as transient must update persistence");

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

                        // 4. Vanilla /attribute command interoperability
                        player.setData(maxHealth, 20.0);
                        unit.runCommand("attribute @p minecraft:generic.max_health modifier add " + vanillaCmdId + " 6 add_value");
                        TestAssertions.assertTrue(player.hasModifier(maxHealth, vanillaCmdId), "Vanilla /attribute add must be visible to Nexo");
                        TestAssertions.assertEquals(26.0, player.getData(maxHealth), "Vanilla /attribute add must update Nexo getData");

                        unit.runCommand("attribute @p minecraft:generic.max_health modifier remove " + vanillaCmdId);
                        TestAssertions.assertTrue(!player.hasModifier(maxHealth, vanillaCmdId), "Vanilla /attribute remove must be visible to Nexo");
                        TestAssertions.assertEquals(20.0, player.getData(maxHealth), "Vanilla /attribute remove must restore Nexo getData");

                        // Add via Nexo, remove via vanilla /attribute command
                        player.addModifier(maxHealth, DataModifier.add(addId, 8.0, false));
                        TestAssertions.assertEquals(28.0, player.getData(maxHealth), "Nexo ADD must yield 28.0");
                        unit.runCommand("attribute @p minecraft:generic.max_health modifier remove " + addId);
                        TestAssertions.assertTrue(!player.hasModifier(maxHealth, addId), "Vanilla /attribute remove must remove Nexo numeric modifier");
                        TestAssertions.assertEquals(20.0, player.getData(maxHealth), "Removing Nexo numeric modifier via vanilla must restore 20.0");

                        // 5. Persistent Replace modifier on vanilla attribute syncs to client and matches AttributeInstance
                        player.addModifier(maxHealth, DataModifier.replace(replaceId, 44.0, true));
                        TestAssertions.assertEquals(44.0, player.getData(maxHealth), "Persistent Replace on max_health must yield 44.0");
                        unit.waitTicks(4);
                        unit.signal("check_client_replace");
                        unit.await("client_replace_ok");
                        player.clearModifiers(maxHealth);

                        // 6. Player death & respawn: persistent modifiers survive, transient modifiers are dropped
                        unit.runCommand("gamerule doImmediateRespawn true");
                        player.setData(maxHealth, 20.0);
                        player.setData(movementSpeed, originalSpeed);
                        player.setData(powerData, 10);
                        player.setData(labelData, "base");

                        Location permHealthId = NexoTestMod.id("respawn_perm_health");
                        Location tempHealthId = NexoTestMod.id("respawn_temp_health");
                        Location permSpeedId = NexoTestMod.id("respawn_perm_speed");
                        Location tempSpeedId = NexoTestMod.id("respawn_temp_speed");
                        Location permPowerId = NexoTestMod.id("respawn_perm_power");
                        Location tempLabelId = NexoTestMod.id("respawn_temp_label");

                        player.addModifier(maxHealth, DataModifier.add(permHealthId, 6.0, true));
                        player.addModifier(maxHealth, DataModifier.add(tempHealthId, 10.0, false));
                        player.addModifier(movementSpeed, DataModifier.replace(permSpeedId, 0.25, true));
                        player.addModifier(movementSpeed, DataModifier.custom(tempSpeedId, (base, current) -> current != null ? current + 0.05 : null));
                        player.addModifier(powerData, DataModifier.replace(permPowerId, 77, true));
                        player.addModifier(labelData, DataModifier.replace(tempLabelId, "temp", false));

                        TestAssertions.assertEquals(36.0, player.getData(maxHealth), "Pre-respawn max_health must be 20 + 6 + 10 = 36");
                        TestAssertions.assertEquals(0.30, Math.round(player.getData(movementSpeed) * 100.0) / 100.0, "Pre-respawn speed must be 0.25 + 0.05 = 0.30");
                        TestAssertions.assertEquals(77, player.getData(powerData), "Pre-respawn powerData must be 77");
                        TestAssertions.assertEquals("temp", player.getData(labelData), "Pre-respawn labelData must be 'temp'");

                        unit.runCommand("kill @p");
                        unit.waitTicks(10);

                        EntityUnit respawned = unit.player();
                        TestAssertions.assertTrue(respawned != null, "Player must be present after immediate respawn");
                        TestAssertions.assertEquals(26.0, respawned.getData(maxHealth), "Post-respawn max_health must keep persistent +6 and drop transient +10");
                        TestAssertions.assertTrue(respawned.hasModifier(maxHealth, permHealthId), "Persistent numeric modifier must survive respawn");
                        TestAssertions.assertTrue(!respawned.hasModifier(maxHealth, tempHealthId), "Transient numeric modifier must not survive respawn");
                        TestAssertions.assertEquals(0.25, respawned.getData(movementSpeed), "Post-respawn speed must keep persistent Replace 0.25 and drop transient custom");
                        TestAssertions.assertTrue(respawned.hasModifier(movementSpeed, permSpeedId), "Persistent Replace on attribute must survive respawn");
                        TestAssertions.assertTrue(!respawned.hasModifier(movementSpeed, tempSpeedId), "Transient custom on attribute must not survive respawn");
                        TestAssertions.assertEquals(77, respawned.getData(powerData), "Persistent Replace on custom EntityUnit data must survive respawn");
                        TestAssertions.assertEquals("base", respawned.getData(labelData), "Transient Replace on custom EntityUnit data must not survive respawn");

                        unit.waitTicks(4);
                        unit.signal("check_client_respawn");
                        unit.await("client_respawn_ok");

                        respawned.clearModifiers(maxHealth);
                        respawned.clearModifiers(movementSpeed);
                        respawned.clearModifiers(powerData);
                        respawned.clearModifiers(labelData);
                        respawned.setData(maxHealth, originalBase);
                        respawned.setData(movementSpeed, originalSpeed);
                        respawned.setData(powerData, null);
                        respawned.setData(labelData, null);
                    } finally {
                        EntityUnit current = unit.player();
                        if (current != null) {
                            current.clearModifiers(maxHealth);
                            current.clearModifiers(movementSpeed);
                            current.setData(maxHealth, originalBase);
                            current.setData(movementSpeed, originalSpeed);
                        }
                    }

                    // 7. Generic modifiers on ItemUnit + WorldUnit + Universe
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

                    // Universe persistent + transient modifiers + client sync
                    Universe universe = world.universe();
                    universe.setData(powerData, 100);
                    universe.addModifier(powerData, DataModifier.add(NexoTestMod.id("univ_add"), 25.0, true));
                    TestAssertions.assertEquals(100, universe.getBaseData(powerData), "Universe base power must stay 100");
                    TestAssertions.assertEquals(125, universe.getData(powerData), "Universe modified power must be 125");
                    TestAssertions.assertTrue(universe.data().contains(powerData), "Universe data() must include powerData");
                    TestAssertions.assertEquals(1, universe.data().size(), "Internal modifier storage must not leak into universe data()");

                    unit.waitTicks(4);
                    unit.signal("check_client_universe");
                    unit.await("client_universe_ok");

                    universe.clearModifiers(powerData);
                    universe.setData(powerData, null);
                })
                .onClient(unit -> {
                    DataBase<Double> maxHealth = (DataBase<Double>) nexo.getFeature(Feature.Type.data(), MAX_HEALTH);
                    DataBase<Double> movementSpeed = (DataBase<Double>) nexo.getFeature(Feature.Type.data(), MOVEMENT_SPEED);
                    TestAssertions.assertTrue(maxHealth != null && movementSpeed != null, "Client must have attributes indexed");

                    unit.await("check_client_replace");
                    EntityUnit clientPlayer = unit.player();
                    TestAssertions.assertTrue(clientPlayer != null, "Client player must exist");
                    TestAssertions.assertEquals(44.0, clientPlayer.getData(maxHealth), "Client must see synced persistent Replace on max_health");
                    unit.signal("client_replace_ok");

                    unit.await("check_client_respawn");
                    EntityUnit respawnedClient = unit.player();
                    TestAssertions.assertTrue(respawnedClient != null, "Client player must exist after respawn");
                    TestAssertions.assertEquals(26.0, respawnedClient.getData(maxHealth), "Client must see post-respawn persistent max_health");
                    TestAssertions.assertEquals(0.25, respawnedClient.getData(movementSpeed), "Client must see post-respawn persistent Replace on movement_speed");
                    TestAssertions.assertEquals(77, respawnedClient.getData(powerData), "Client must see post-respawn persistent Replace on powerData");
                    unit.signal("client_respawn_ok");

                    unit.await("check_client_universe");
                    EntityUnit finalClient = unit.player();
                    TestAssertions.assertTrue(finalClient != null, "Client player must exist for universe check");
                    TestAssertions.assertEquals(125, finalClient.universe().getData(powerData), "Client universe must see synced persistent modifier");
                    unit.signal("client_universe_ok");
                })
                .build(), NexoTestMod.id("attribute_modifiers"));
    }

}
