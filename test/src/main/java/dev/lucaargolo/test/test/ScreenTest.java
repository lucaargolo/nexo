package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.role.screen.InventoryRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ScreenTest {

    private ScreenTest() {

    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        DataBase<String> tagData = nexo.registerFeature(new StringData(""), NexoTestMod.id("screen_item_tag"));
        ItemBase bagItem = nexo.registerFeature(new SimpleItem((ModelResource) null, category), NexoTestMod.id("screen_test_bag"));

        AtomicInteger dynamicServerOpens = new AtomicInteger();
        AtomicInteger dynamicServerCloses = new AtomicInteger();
        AtomicInteger dynamicClientOpens = new AtomicInteger();
        AtomicInteger dynamicClientCloses = new AtomicInteger();
        AtomicReference<String> dynamicServerLastData = new AtomicReference<>();
        AtomicReference<String> dynamicClientLastData = new AtomicReference<>();
        AtomicReference<Unit<?>> dynamicClientLastOwner = new AtomicReference<>();

        ScreenBase<String> dynamicScreen = nexo.registerFeature(new ScreenBase<>(() -> new InventoryRole(List.of()), StringData.STRING) {
            @Override
            public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
                return Map.of();
            }

            @Override
            public void onOpen(@NotNull EntityUnit entity, @NotNull String data, @Nullable Unit<?> owner) {
                if (entity.side().isServer()) {
                    dynamicServerOpens.incrementAndGet();
                    dynamicServerLastData.set(data);
                } else {
                    dynamicClientOpens.incrementAndGet();
                    dynamicClientLastData.set(data);
                    dynamicClientLastOwner.set(owner);
                }
            }

            @Override
            public void onClose(@NotNull EntityUnit entity, @NotNull String data, @Nullable Unit<?> owner) {
                if (entity.side().isServer()) {
                    dynamicServerCloses.incrementAndGet();
                } else {
                    dynamicClientCloses.incrementAndGet();
                }
            }
        }, NexoTestMod.id("screen_dynamic_test"));

        AtomicInteger clientOpens = new AtomicInteger();
        AtomicInteger clientCloses = new AtomicInteger();
        AtomicReference<String> clientOpenData = new AtomicReference<>();
        AtomicReference<String> clientCloseData = new AtomicReference<>();
        AtomicReference<Unit<?>> clientOpenOwner = new AtomicReference<>();
        AtomicReference<Unit<?>> clientCloseOwner = new AtomicReference<>();

        ScreenBase<String> clientScreen = nexo.registerFeature(new ScreenBase<>(StringData.STRING) {
            @Override
            public @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
                return Map.of();
            }

            @Override
            public void onOpen(@NotNull EntityUnit entity, @NotNull String data, @Nullable Unit<?> owner) {
                clientOpens.incrementAndGet();
                clientOpenData.set(data);
                clientOpenOwner.set(owner);
            }

            @Override
            public void onClose(@NotNull EntityUnit entity, @NotNull String data, @Nullable Unit<?> owner) {
                clientCloses.incrementAndGet();
                clientCloseData.set(data);
                clientCloseOwner.set(owner);
            }
        }, NexoTestMod.id("screen_client_test"));

        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> {
                    test.await("opened_inventory_item");
                    test.waitUntil(() -> test.screen() != null && test.screen().feature() == dynamicScreen);
                    ScreenUnit<?> current = test.screen();
                    TestAssertions.assertTrue(current != null, "Expected dynamic screen to be open on client");
                    TestAssertions.assertEquals("bag-in-inventory", current.data(), "Dynamic screen data should sync to client ScreenUnit");
                    TestAssertions.assertTrue(current.owner() instanceof ItemUnit, "Dynamic screen owner should decode as ItemUnit");
                    ItemUnit clientOwner = (ItemUnit) current.owner();
                    TestAssertions.assertEquals(bagItem, clientOwner.feature(), "Decoded ItemUnit owner should have matching item feature");
                    TestAssertions.assertEquals("live-tag", clientOwner.getData(tagData), "Decoded ItemUnit owner should preserve item data");
                    TestAssertions.assertEquals(1, dynamicClientOpens.get(), "Dynamic screen onOpen should fire once on client");
                    TestAssertions.assertEquals("bag-in-inventory", dynamicClientLastData.get(), "Dynamic screen onOpen client data mismatch");
                    TestAssertions.assertTrue(dynamicClientLastOwner.get() instanceof ItemUnit, "Dynamic screen onOpen client owner should be ItemUnit");

                    test.closeScreen();
                    test.waitUntil(() -> dynamicClientCloses.get() == 1);
                    test.signal("closed_inventory_item");

                    test.await("opened_invalidation_block");
                    test.waitUntil(() -> test.screen() != null && test.screen().feature() == dynamicScreen && "block-invalidation".equals(test.screen().data()));
                    ScreenUnit<?> blockScreen = test.screen();
                    TestAssertions.assertTrue(blockScreen != null && blockScreen.owner() instanceof BlockUnit, "Block owner should decode as BlockUnit on client");
                    test.signal("ready_for_invalidation");
                    test.waitUntil(() -> dynamicClientCloses.get() == 2);
                    test.signal("invalidated_block");

                    test.await("opened_detached_item");
                    test.waitUntil(() -> test.screen() != null && test.screen().feature() == dynamicScreen && "bag-detached".equals(test.screen().data()));
                    ScreenUnit<?> detachedScreen = test.screen();
                    TestAssertions.assertTrue(detachedScreen != null && detachedScreen.owner() instanceof ItemUnit, "Detached ItemUnit owner should decode on client");
                    ItemUnit detachedOwner = (ItemUnit) detachedScreen.owner();
                    TestAssertions.assertEquals(bagItem, detachedOwner.feature(), "Detached ItemUnit owner should have matching item feature");
                    TestAssertions.assertEquals("detached-tag", detachedOwner.getData(tagData), "Detached ItemUnit owner should preserve custom data");
                    TestAssertions.assertEquals(3, dynamicClientOpens.get(), "Dynamic screen onOpen should fire on third open");

                    test.closeScreen();
                    test.waitUntil(() -> dynamicClientCloses.get() == 3);
                    test.signal("closed_detached_item");

                    EntityUnit clientPlayer = test.player();
                    TestAssertions.assertTrue(clientPlayer != null, "Expected client player to be present");
                    test.openScreen(nexo.unit(clientScreen), clientPlayer, "client-only-data");
                    test.waitUntil(() -> test.screen() != null && test.screen().feature() == clientScreen);
                    ScreenUnit<?> local = test.screen();
                    TestAssertions.assertTrue(local != null, "Expected client-only screen to be open");
                    TestAssertions.assertEquals("client-only-data", local.data(), "Client-only ScreenUnit.data() should match opened data");
                    TestAssertions.assertEquals(clientPlayer, local.owner(), "Client-only ScreenUnit.owner() should match opened owner");
                    TestAssertions.assertEquals(1, clientOpens.get(), "Client-only screen onOpen should fire once");
                    TestAssertions.assertEquals("client-only-data", clientOpenData.get(), "Client-only screen onOpen data mismatch");
                    TestAssertions.assertEquals(clientPlayer, clientOpenOwner.get(), "Client-only screen onOpen owner mismatch");

                    test.closeScreen();
                    test.waitUntil(() -> clientCloses.get() == 1);
                    TestAssertions.assertEquals("client-only-data", clientCloseData.get(), "Client-only screen onClose data mismatch");
                    TestAssertions.assertEquals(clientPlayer, clientCloseOwner.get(), "Client-only screen onClose owner mismatch");
                    test.signal("client_screen_done");
                })
                .onServer(test -> {
                    dynamicServerOpens.set(0);
                    dynamicServerCloses.set(0);
                    dynamicClientOpens.set(0);
                    dynamicClientCloses.set(0);
                    dynamicServerLastData.set(null);
                    dynamicClientLastData.set(null);
                    dynamicClientLastOwner.set(null);
                    clientOpens.set(0);
                    clientCloses.set(0);
                    clientOpenData.set(null);
                    clientCloseData.set(null);
                    clientOpenOwner.set(null);
                    clientCloseOwner.set(null);

                    EntityUnit player = test.player(0);
                    Vault<ItemUnit> inventory = player.vault(ItemUnit.class, "inventory");
                    TestAssertions.assertTrue(inventory instanceof Vault.Slotted<ItemUnit>, "Expected player inventory vault");
                    Vault.Slotted<ItemUnit> slotted = (Vault.Slotted<ItemUnit>) inventory;

                    ItemUnit bag = nexo.unit(bagItem);
                    bag.setData(tagData, "live-tag");
                    slotted.slot(0).insert(bag, 1, false);
                    ItemUnit liveBag = slotted.slot(0).get();
                    TestAssertions.assertEquals(bagItem, liveBag.feature(), "Expected bag item in slot 0");

                    boolean opened = nexo.unit(dynamicScreen).open(player, "bag-in-inventory", liveBag);
                    TestAssertions.assertTrue(opened, "Expected dynamic screen to open with inventory ItemUnit owner");
                    TestAssertions.assertEquals(1, dynamicServerOpens.get(), "Dynamic screen onOpen should fire once on server");
                    TestAssertions.assertEquals("bag-in-inventory", dynamicServerLastData.get(), "Dynamic screen onOpen server data mismatch");
                    test.signal("opened_inventory_item");

                    test.await("closed_inventory_item");
                    test.waitUntil(() -> dynamicServerCloses.get() == 1);

                    WorldUnit world = test.world();
                    TestAssertions.assertNotNull(world, "Expected server world");
                    BlockBase stone = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "stone"));
                    BlockBase air = nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", "air"));
                    TestAssertions.assertNotNull(stone, "Expected vanilla stone block");
                    TestAssertions.assertNotNull(air, "Expected vanilla air block");
                    Vector3i blockPos = new Vector3i(0, -63, 2);
                    world.setBlock(blockPos, nexo.unit(stone));
                    BlockUnit blockOwner = world.getBlock(blockPos);

                    boolean openedForInvalidation = nexo.unit(dynamicScreen).open(player, "block-invalidation", blockOwner);
                    TestAssertions.assertTrue(openedForInvalidation, "Expected dynamic screen to open for stillValid test");
                    TestAssertions.assertEquals(2, dynamicServerOpens.get(), "Dynamic screen onOpen should fire on second server open");
                    test.signal("opened_invalidation_block");

                    test.await("ready_for_invalidation");
                    world.setBlock(blockPos, nexo.unit(air));
                    test.waitUntil(() -> dynamicServerCloses.get() == 2);
                    test.await("invalidated_block");

                    ItemUnit detachedBag = nexo.unit(bagItem);
                    detachedBag.setData(tagData, "detached-tag");
                    boolean openedDetached = nexo.unit(dynamicScreen).open(player, "bag-detached", detachedBag);
                    TestAssertions.assertTrue(openedDetached, "Expected dynamic screen to open with detached ItemUnit owner");
                    TestAssertions.assertEquals(3, dynamicServerOpens.get(), "Dynamic screen onOpen should fire on third server open");
                    test.signal("opened_detached_item");

                    test.await("closed_detached_item");
                    test.waitUntil(() -> dynamicServerCloses.get() == 3);

                    test.await("client_screen_done");
                })
                .build(), NexoTestMod.id("screen_lifecycle"));
    }

}
