package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import dev.lucaargolo.test.util.TestVaults;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.NoSuchElementException;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class FeatureDeferredTest {

    private FeatureDeferredTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Location deferredBlockId = NexoTestMod.id("deferred_lifecycle_block");
        Feature.Identity<BlockBase> preLookup = nexo.features().get(Feature.Type.BLOCK, deferredBlockId);
        AtomicReference<BlockBase> boundInCallback = new AtomicReference<>();
        preLookup.onBind(boundInCallback::set);

        Feature.Identity<SimpleBlock> registered = nexo.features().register(Feature.Type.BLOCK, deferredBlockId, id -> new SimpleBlock(id, null));

        Location lenientErrorId = NexoTestMod.id("deferred_lenient_error");
        AtomicReference<Throwable> lenientError = new AtomicReference<>();
        Feature.Identity<BlockBase> lenientHandle = nexo.features().get(Feature.Type.BLOCK, lenientErrorId);
        lenientHandle.onError(lenientError::set);
        nexo.features().register(Feature.Type.BLOCK, lenientErrorId, Resource.Policy.LENIENT, (id, policy) -> {
            throw new IllegalStateException("Expected lenient build failure");
        });

        Location testId = NexoTestMod.id("feature_deferred");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.server()
                .onServer(test -> {
                    // 1. Pre-registration lookup shares the same live Deferred handle and fires onBind
                    TestAssertions.assertEquals(Feature.Status.BOUND, preLookup.status(), "Pre-lookup deferred must be BOUND after registration");
                    TestAssertions.assertTrue(preLookup.isPresent(), "Pre-lookup deferred must be present");
                    TestAssertions.assertEquals(registered.get(), preLookup.get(), "Pre-lookup and registered deferred must resolve to the same instance");
                    TestAssertions.assertEquals(registered.get(), boundInCallback.get(), "onBind callback must fire with registered block");
                    TestAssertions.assertEquals(Feature.Status.BOUND, registered.get().status(), "Feature.status() must report BOUND");

                    // 2. Late onBind listener fires immediately on an already-bound handle
                    AtomicBoolean lateBindFired = new AtomicBoolean(false);
                    registered.onBind(block -> lateBindFired.set(true));
                    TestAssertions.assertTrue(lateBindFired.get(), "onBind must invoke immediately when already BOUND");

                    // 3. Cross-version absent Minecraft feature returns non-null UNBOUND Deferred
                    Feature.Identity<BlockBase> futureBlock = nexo.minecraft().v2641().blocks().acaciaShelf();
                    TestAssertions.assertEquals(Feature.Status.UNBOUND, futureBlock.status(), "Future version block must be UNBOUND on 1.21.1");
                    TestAssertions.assertTrue(futureBlock.isEmpty(), "Future version block must be empty");
                    TestAssertions.assertTrue(futureBlock.asOptional().isEmpty(), "asOptional() must be empty for UNBOUND");
                    TestAssertions.assertEquals(registered.get(), futureBlock.orElse(registered.get()), "orElse() must return fallback for UNBOUND");
                    boolean threw = false;
                    try {
                        futureBlock.get();
                    } catch (NoSuchElementException expected) {
                        threw = true;
                    }
                    TestAssertions.assertTrue(threw, "get() on UNBOUND deferred must throw NoSuchElementException");

                    // 4. LENIENT failure records ERRORED status and fires onError without throwing
                    TestAssertions.assertEquals(Feature.Status.ERRORED, lenientHandle.status(), "Lenient failing feature must be ERRORED");
                    TestAssertions.assertNotNull(lenientError.get(), "onError must fire for lenient failure");

                    // 5. STRICT failure throws immediately and marks handle ERRORED
                    Location strictErrorId = NexoTestMod.id("deferred_strict_error");
                    boolean strictThrew = false;
                    try {
                        nexo.features().register(Feature.Type.BLOCK, strictErrorId, Resource.Policy.STRICT, (blockId, policy) -> {
                            throw new IllegalStateException("Expected strict build failure");
                        });
                    } catch (IllegalStateException expected) {
                        strictThrew = true;
                    }
                    TestAssertions.assertTrue(strictThrew, "STRICT policy must rethrow build failure");
                    TestAssertions.assertEquals(
                            Feature.Status.ERRORED,
                            nexo.features().get(Feature.Type.BLOCK, strictErrorId).status(),
                            "STRICT failing feature must be marked ERRORED"
                    );

                    // 6. Dynamic registries (worlds & biomes) are BOUND while server is running
                    Feature.Identity<WorldBase> overworld = nexo.minecraft().v1211().worlds().overworld();
                    Feature.Identity<BiomeBase> plains = nexo.minecraft().v1211().biomes().plains();
                    TestAssertions.assertEquals(Feature.Status.BOUND, overworld.status(), "Overworld must be BOUND during server test");
                    TestAssertions.assertEquals(Feature.Status.BOUND, plains.status(), "Plains biome must be BOUND during server test");

                    // 7. Unbound Feature.Identity arguments return null/false/empty/no-op without throwing
                    Feature.Identity<ItemBase> missingItem = nexo.features().get(Feature.Type.ITEM, NexoTestMod.id("nonexistent_item"));
                    Feature.Identity<SoundBase> missingSound = nexo.features().get(Feature.Type.SOUND, NexoTestMod.id("nonexistent_sound"));
                    Feature.Identity<ParticleBase> missingParticle = nexo.features().get(Feature.Type.PARTICLE, NexoTestMod.id("nonexistent_particle"));
                    Feature.Identity<BiomeBase> missingBiome = nexo.features().get(Feature.Type.BIOME, NexoTestMod.id("nonexistent_biome"));
                    Feature.Identity<StructureBase> missingStructure = nexo.features().get(Feature.Type.STRUCTURE, NexoTestMod.id("nonexistent_structure"));
                    Feature.Identity<DecorationBase> missingDecoration = nexo.features().get(Feature.Type.DECORATION, NexoTestMod.id("nonexistent_decoration"));
                    Feature.Identity<LootBase> missingLoot = nexo.features().get(Feature.Type.LOOT, NexoTestMod.id("nonexistent_loot"));
                    Feature.Identity<DataBase<Integer>> missingData = Feature.Identity.unbound(Feature.Type.DATA, NexoTestMod.id("nonexistent_data"));

                    TestAssertions.assertTrue(nexo.units().create(futureBlock) == null, "unit(unboundBlock) must return null");
                    TestAssertions.assertTrue(nexo.units().create(missingItem, 1) == null, "unit(unboundItem, amount) must return null");
                    TestAssertions.assertTrue(nexo.features().tags(futureBlock).isEmpty(), "getTags(unbound) must return empty set");
                    TestAssertions.assertFalse(nexo.features().isTagged(futureBlock, Feature.Tag.of(NexoTestMod.id("any"))), "isTagged(unbound) must return false");
                    TestAssertions.assertTrue(nexo.sounds().play(missingSound) == null, "playSound(unbound) must return null");
                    TestAssertions.assertTrue(nexo.particles().spawn(missingParticle, new Vector3d()) == null, "spawnParticle(unbound) must return null");

                    WorldUnit world = TestAssertions.assertNotNull(test.world(), "Expected active world");
                    TestAssertions.assertTrue(world.findBiome(missingBiome, new Vector3i(), 64) == null, "findBiome(unbound) must return null");
                    TestAssertions.assertTrue(world.findStructure(missingStructure, new Vector3i(), 64) == null, "findStructure(unbound) must return null");
                    TestAssertions.assertFalse(world.place(missingDecoration, new Vector3i(), new Random(0L)), "place(unbound) must return false");
                    TestAssertions.assertTrue(world.loot(missingLoot, new TestVaults.MapVaultProvider()) == null, "loot(unbound) must return null");
                    TestAssertions.assertTrue(world.getData(missingData) == null, "getData(unbound) must return null");
                    TestAssertions.assertTrue(world.getBaseData(missingData) == null, "getBaseData(unbound) must return null");
                    world.setData(missingData, 42);
                    TestAssertions.assertTrue(world.getModifiers(missingData).isEmpty(), "getModifiers(unbound) must return empty");
                })
                .build(id));
    }

}
