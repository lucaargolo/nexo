package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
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
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ScreenTest {

    private ScreenTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Location tagDataId = NexoTestMod.id("screen_item_tag");
        Feature.Identity<StringData> tagData = nexo.features().register(Feature.Type.DATA, tagDataId, (id, policy) -> new StringData(id, ""));
        Location bagItemId = NexoTestMod.id("screen_test_bag");
        Feature.Identity<SimpleItem> bagItem = nexo.features().register(Feature.Type.ITEM, bagItemId, (id, policy) -> new SimpleItem(id, (Resource<Model>) null, category));

        AtomicInteger dynamicServerOpens = new AtomicInteger();
        AtomicInteger dynamicServerCloses = new AtomicInteger();
        AtomicInteger dynamicClientOpens = new AtomicInteger();
        AtomicInteger dynamicClientCloses = new AtomicInteger();
        AtomicReference<String> dynamicServerLastData = new AtomicReference<>();
        AtomicReference<String> dynamicClientLastData = new AtomicReference<>();
        AtomicReference<Unit<?>> dynamicClientLastOwner = new AtomicReference<>();

        Location dynamicScreenId = NexoTestMod.id("screen_dynamic_test");
        Feature.Identity<ScreenBase<String>> dynamicScreen = nexo.features().register(Feature.Type.<String>screen(), dynamicScreenId, (id, policy) -> new ScreenBase<>(id, () -> new InventoryRole(List.of()), StringData.get(nexo)) {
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
        });

        AtomicInteger clientOpens = new AtomicInteger();
        AtomicInteger clientCloses = new AtomicInteger();
        AtomicReference<String> clientOpenData = new AtomicReference<>();
        AtomicReference<String> clientCloseData = new AtomicReference<>();
        AtomicReference<Unit<?>> clientOpenOwner = new AtomicReference<>();
        AtomicReference<Unit<?>> clientCloseOwner = new AtomicReference<>();

        Location clientScreenId = NexoTestMod.id("screen_client_test");
        Feature.Identity<ScreenBase<String>> clientScreen = nexo.features().register(Feature.Type.<String>screen(), clientScreenId, (id, policy) -> new ScreenBase<>(id, StringData.get(nexo)) {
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
        });

        Location lifecycleTestId = NexoTestMod.id("screen_lifecycle");
        nexo.features().register(Feature.Type.TEST, lifecycleTestId, (id, policy) -> SimpleTest.multiplayer(1)
                .onClient(test -> {
                    test.await("opened_inventory_item");
                    test.waitUntil(() -> {
                        ScreenUnit<?> screen = test.screen();
                        return screen != null && screen.feature().identity().equals(dynamicScreen);
                    });
                    ScreenUnit<?> current = TestAssertions.assertNotNull(test.screen(), "Expected dynamic screen to be open on client");
                    TestAssertions.assertEquals("bag-in-inventory", current.data(), "Dynamic screen data should sync to client ScreenUnit");
                    Unit<?> currentOwnerUnit = current.owner();
                    if (!(currentOwnerUnit instanceof ItemUnit clientOwner)) {
                        throw new AssertionError("Dynamic screen owner should decode as ItemUnit");
                    }
                    TestAssertions.assertEquals(bagItem.get(), clientOwner.feature(), "Decoded ItemUnit owner should have matching item feature");
                    TestAssertions.assertEquals("live-tag", clientOwner.getData(tagData), "Decoded ItemUnit owner should preserve item data");
                    TestAssertions.assertEquals(1, dynamicClientOpens.get(), "Dynamic screen onOpen should fire once on client");
                    TestAssertions.assertEquals("bag-in-inventory", dynamicClientLastData.get(), "Dynamic screen onOpen client data mismatch");
                    TestAssertions.assertTrue(dynamicClientLastOwner.get() instanceof ItemUnit, "Dynamic screen onOpen client owner should be ItemUnit");

                    test.closeScreen();
                    test.waitUntil(() -> dynamicClientCloses.get() == 1);
                    test.signal("closed_inventory_item");

                    test.await("opened_invalidation_block");
                    test.waitUntil(() -> {
                        ScreenUnit<?> screen = test.screen();
                        return screen != null && screen.feature().identity().equals(dynamicScreen) && "block-invalidation".equals(screen.data());
                    });
                    ScreenUnit<?> blockScreen = TestAssertions.assertNotNull(test.screen(), "Expected block screen to be open on client");
                    TestAssertions.assertTrue(blockScreen.owner() instanceof BlockUnit, "Block owner should decode as BlockUnit on client");
                    test.signal("ready_for_invalidation");
                    test.waitUntil(() -> dynamicClientCloses.get() == 2);
                    test.signal("invalidated_block");

                    test.await("opened_detached_item");
                    test.waitUntil(() -> {
                        ScreenUnit<?> screen = test.screen();
                        return screen != null && screen.feature().identity().equals(dynamicScreen) && "bag-detached".equals(screen.data());
                    });
                    ScreenUnit<?> detachedScreen = TestAssertions.assertNotNull(test.screen(), "Expected detached screen to be open on client");
                    Unit<?> detachedOwnerUnit = detachedScreen.owner();
                    if (!(detachedOwnerUnit instanceof ItemUnit detachedOwner)) {
                        throw new AssertionError("Detached ItemUnit owner should decode on client");
                    }
                    TestAssertions.assertEquals(bagItem.get(), detachedOwner.feature(), "Detached ItemUnit owner should have matching item feature");
                    TestAssertions.assertEquals("detached-tag", detachedOwner.getData(tagData), "Detached ItemUnit owner should preserve custom data");
                    TestAssertions.assertEquals(3, dynamicClientOpens.get(), "Dynamic screen onOpen should fire on third open");

                    test.closeScreen();
                    test.waitUntil(() -> dynamicClientCloses.get() == 3);
                    test.signal("closed_detached_item");

                    EntityUnit clientPlayer = TestAssertions.assertNotNull(test.player(), "Expected client player to be present");
                    test.openScreen(Objects.requireNonNull(nexo.units().create(clientScreen)), clientPlayer, "client-only-data");
                    test.waitUntil(() -> {
                        ScreenUnit<?> screen = test.screen();
                        return screen != null && screen.feature().identity().equals(clientScreen);
                    });
                    ScreenUnit<?> local = TestAssertions.assertNotNull(test.screen(), "Expected client-only screen to be open");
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
                    Vault<ItemUnit> inventory = TestAssertions.assertNotNull(player.vault(ItemUnit.class, "inventory"), "Expected player inventory vault");
                    if (!(inventory instanceof Vault.Slotted<ItemUnit> slotted)) {
                        throw new AssertionError("Expected player inventory vault");
                    }

                    ItemUnit bag = Objects.requireNonNull(nexo.units().create(bagItem));
                    bag.setData(tagData, "live-tag");
                    slotted.slot(0).insert(bag, 1, false);
                    ItemUnit liveBag = slotted.slot(0).get();
                    TestAssertions.assertEquals(bagItem.get(), liveBag.feature(), "Expected bag item in slot 0");

                    boolean opened = Objects.requireNonNull(nexo.units().create(dynamicScreen)).open(player, "bag-in-inventory", liveBag);
                    TestAssertions.assertTrue(opened, "Expected dynamic screen to open with inventory ItemUnit owner");
                    TestAssertions.assertEquals(1, dynamicServerOpens.get(), "Dynamic screen onOpen should fire once on server");
                    TestAssertions.assertEquals("bag-in-inventory", dynamicServerLastData.get(), "Dynamic screen onOpen server data mismatch");
                    test.signal("opened_inventory_item");

                    test.await("closed_inventory_item");
                    test.waitUntil(() -> dynamicServerCloses.get() == 1);

                    WorldUnit world = TestAssertions.assertNotNull(test.world(), "Expected server world");
                    Feature.Identity<BlockBase> stone = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> air = nexo.minecraft().v1211().blocks().air();
                    TestAssertions.assertTrue(stone.isPresent(), "Expected vanilla stone block");
                    TestAssertions.assertTrue(air.isPresent(), "Expected vanilla air block");
                    Vector3i blockPos = new Vector3i(0, -63, 2);
                    world.setBlock(blockPos, Objects.requireNonNull(nexo.units().create(stone)));
                    test.waitTicks(2);
                    BlockUnit blockOwner = world.getBlock(blockPos);

                    boolean openedForInvalidation = Objects.requireNonNull(nexo.units().create(dynamicScreen)).open(player, "block-invalidation", blockOwner);
                    TestAssertions.assertTrue(openedForInvalidation, "Expected dynamic screen to open for stillValid test");
                    TestAssertions.assertEquals(2, dynamicServerOpens.get(), "Dynamic screen onOpen should fire on second server open");
                    test.signal("opened_invalidation_block");

                    test.await("ready_for_invalidation");
                    world.setBlock(blockPos, Objects.requireNonNull(nexo.units().create(air)));
                    test.waitUntil(() -> dynamicServerCloses.get() == 2);
                    test.await("invalidated_block");

                    ItemUnit detachedBag = Objects.requireNonNull(nexo.units().create(bagItem));
                    detachedBag.setData(tagData, "detached-tag");
                    boolean openedDetached = Objects.requireNonNull(nexo.units().create(dynamicScreen)).open(player, "bag-detached", detachedBag);
                    TestAssertions.assertTrue(openedDetached, "Expected dynamic screen to open with detached ItemUnit owner");
                    TestAssertions.assertEquals(3, dynamicServerOpens.get(), "Dynamic screen onOpen should fire on third server open");
                    test.signal("opened_detached_item");

                    test.await("closed_detached_item");
                    test.waitUntil(() -> dynamicServerCloses.get() == 3);

                    test.await("client_screen_done");
                })
                .build(id));
    }

}
