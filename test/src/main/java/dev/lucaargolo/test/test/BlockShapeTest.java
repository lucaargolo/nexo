package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Raycast;
import dev.lucaargolo.nexo.api.util.math.Box;
import dev.lucaargolo.nexo.api.util.math.Shape;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3i;

import java.util.Objects;

public final class BlockShapeTest {

    private static final @NotNull Shape BASE_SHAPE = Shape.box(1.0, 0.0, 1.0, 15.0, 15.0, 15.0, 16.0);
    private static final @NotNull Shape RUNE_CAP = Shape.box(6.0, 15.0, 6.0, 10.0, 16.0, 10.0, 16.0);
    private static final @NotNull Shape EXPANDED_SHAPE = BASE_SHAPE.union(RUNE_CAP);
    private static final @NotNull Shape SUPPORT_SHAPE = Shape.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0, 16.0);

    private BlockShapeTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Key<Key.BlockShape> OUTLINE = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockShape().outline());
        Key<Key.BlockShape> COLLISION = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockShape().collision());
        Key<Key.BlockShape> OCCLUSION = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockShape().occlusion());
        Key<Key.BlockShape> SUPPORT = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockShape().support());
        Key<Key.BlockShape> INTERACTION = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockShape().interaction());
        Location shapedBlockId = NexoTestMod.id("shaped_block");
        Feature.Identity<BlockBase> shapedBlockRef = nexo.features().register(Feature.Type.BLOCK, shapedBlockId, id -> new SimpleBlock(id, null) {
            @Override
            public @NotNull Shape shape(@NotNull Key<Key.BlockShape> layer, @NotNull BlockUnit block, @Nullable EntityUnit entity) {
                if (layer.equals(OCCLUSION)) {
                    return Shape.EMPTY;
                }
                if (layer.equals(SUPPORT)) {
                    return SUPPORT_SHAPE;
                }
                if (layer.equals(OUTLINE) && isHoldingDiamond(nexo, entity)) {
                    return EXPANDED_SHAPE;
                }
                return BASE_SHAPE;
            }
        });

        Location testId = NexoTestMod.id("block_shapes");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.multiplayer(1)
                .onClient(test -> test.await("done"))
                .onServer(test -> {
                    WorldUnit overworld = Objects.requireNonNull(test.world());
                    Feature.Identity<BlockBase> airRef = nexo.minecraft().v1211().blocks().air();
                    Feature.Identity<BlockBase> stoneRef = nexo.minecraft().v1211().blocks().stone();
                    Feature.Identity<BlockBase> oakSlabRef = nexo.minecraft().v1211().blocks().oakSlab();
                    Feature.Identity<ItemBase> diamondRef = nexo.minecraft().v1211().items().diamond();
                    BlockBase shapedBlock = shapedBlockRef.get();
                    BlockBase air = airRef.get();
                    BlockBase stone = stoneRef.get();
                    BlockBase oakSlab = oakSlabRef.get();
                    EntityUnit player = test.player(0);

                    Vector3i shapedPos = new Vector3i(4, 65, 4);
                    Vector3i stonePos = new Vector3i(6, 65, 4);
                    Vector3i slabPos = new Vector3i(8, 65, 4);
                    Vector3i airPos = new Vector3i(10, 65, 4);

                    try {
                        overworld.setBlock(shapedPos, Objects.requireNonNull(nexo.units().create(shapedBlockRef)));
                        overworld.setBlock(stonePos, Objects.requireNonNull(nexo.units().create(stoneRef)));
                        overworld.setBlock(slabPos, Objects.requireNonNull(nexo.units().create(oakSlabRef)));
                        overworld.setBlock(airPos, Objects.requireNonNull(nexo.units().create(airRef)));

                        // 1. Custom Nexo block layers without entity
                        BlockUnit shapedUnit = TestAssertions.assertNotNull(overworld.getBlock(shapedPos), "Shaped block should exist");
                        TestAssertions.assertEquals(BASE_SHAPE, shapedBlock.shape(OUTLINE, shapedUnit), "Outline shape without entity should be BASE_SHAPE");
                        TestAssertions.assertEquals(BASE_SHAPE, shapedBlock.shape(COLLISION, shapedUnit), "Collision shape should be BASE_SHAPE");
                        TestAssertions.assertTrue(shapedBlock.shape(OCCLUSION, shapedUnit).isEmpty(), "Occlusion shape should be empty");
                        TestAssertions.assertEquals(SUPPORT_SHAPE, shapedBlock.shape(SUPPORT, shapedUnit), "Support shape should be SUPPORT_SHAPE");

                        // 2. Context-sensitive outline shape when holding a diamond
                        Vault.Slotted<ItemUnit> inventory = Objects.requireNonNull(player.slottedVault(ItemUnit.class, "inventory"));
                        inventory.clear();
                        TestAssertions.assertEquals(BASE_SHAPE, shapedBlock.shape(OUTLINE, shapedUnit, player), "Outline shape with empty hand should be BASE_SHAPE");

                        inventory.set(0, Objects.requireNonNull(nexo.units().create(diamondRef)));
                        TestAssertions.assertEquals(EXPANDED_SHAPE, shapedBlock.shape(OUTLINE, shapedUnit, player), "Outline shape while holding diamond should be EXPANDED_SHAPE");
                        TestAssertions.assertEquals(BASE_SHAPE, shapedBlock.shape(COLLISION, shapedUnit, player), "Collision shape while holding diamond should remain BASE_SHAPE");
                        inventory.clear();

                        // 3. Raycast respects the custom outline shape (misses outer margin, hits center)
                        Raycast.Hit marginHit = overworld.raycast(
                                new Vector3d(shapedPos.x + 0.03, shapedPos.y + 0.5, shapedPos.z - 1.0),
                                new Vector3d(shapedPos.x + 0.03, shapedPos.y + 0.5, shapedPos.z + 2.0),
                                Feature.Type.BLOCK
                        );
                        TestAssertions.assertTrue(marginHit == null, "Raycast through empty 1px margin of shaped_block should miss");

                        Raycast.Hit centerHit = overworld.raycast(
                                new Vector3d(shapedPos.x + 0.5, shapedPos.y + 0.5, shapedPos.z - 1.0),
                                new Vector3d(shapedPos.x + 0.5, shapedPos.y + 0.5, shapedPos.z + 2.0),
                                Feature.Type.BLOCK
                        );
                        TestAssertions.assertTrue(centerHit instanceof Raycast.BlockHit blockHit && blockHit.block().feature().equals(shapedBlock),
                                "Raycast through center of shaped_block should hit shaped_block");

                        // 4. Vanilla MinecraftBlock shapes across layers
                        BlockUnit stoneUnit = TestAssertions.assertNotNull(overworld.getBlock(stonePos), "Stone block should exist");
                        TestAssertions.assertTrue(stone.shape(OUTLINE, stoneUnit).isFull(), "Stone outline should be full");
                        TestAssertions.assertTrue(stone.shape(COLLISION, stoneUnit).isFull(), "Stone collision should be full");
                        TestAssertions.assertTrue(stone.shape(OCCLUSION, stoneUnit).isFull(), "Stone occlusion should be full");
                        TestAssertions.assertTrue(stone.shape(INTERACTION, stoneUnit).isEmpty(), "Stone interaction shape should be empty");

                        BlockUnit airUnit = Objects.requireNonNull(nexo.units().create(airRef));
                        TestAssertions.assertTrue(air.shape(OUTLINE, airUnit).isEmpty(), "Air outline should be empty");
                        TestAssertions.assertTrue(air.shape(COLLISION, airUnit).isEmpty(), "Air collision should be empty");

                        BlockUnit slabUnit = TestAssertions.assertNotNull(overworld.getBlock(slabPos), "Oak slab should exist");
                        Shape slabOutline = oakSlab.shape(OUTLINE, slabUnit);
                        TestAssertions.assertTrue(!slabOutline.isEmpty() && !slabOutline.isFull(), "Oak slab outline should be non-empty and non-full");
                        TestAssertions.assertEquals(1, slabOutline.boxes().size(), "Oak slab should have 1 box");
                        TestAssertions.assertEquals(0.5, slabOutline.boxes().getFirst().maxY(), "Bottom oak slab maxY should be 0.5");

                        // 5. WorldUnit.collides(Box) against full block, partial slab, and empty air
                        Box fullBox = new Box(0.1, 0.1, 0.1, 0.9, 0.9, 0.9);
                        Box bottomQuarter = new Box(0.1, 0.01, 0.1, 0.9, 0.25, 0.9);
                        Box topQuarter = new Box(0.1, 0.6, 0.1, 0.9, 0.9, 0.9);
                        TestAssertions.assertTrue(overworld.collides(fullBox.offset(stonePos.x, stonePos.y, stonePos.z)), "Stone should collide");
                        TestAssertions.assertTrue(overworld.collides(bottomQuarter.offset(slabPos.x, slabPos.y, slabPos.z)), "Bottom oak slab should collide in bottom quarter");
                        TestAssertions.assertTrue(!overworld.collides(topQuarter.offset(slabPos.x, slabPos.y, slabPos.z)), "Bottom oak slab should not collide in top quarter");
                        TestAssertions.assertTrue(!overworld.collides(fullBox.offset(stonePos.x, stonePos.y + 2, stonePos.z)), "Air should not collide");
                    } finally {
                        overworld.setBlock(shapedPos, Objects.requireNonNull(nexo.units().create(airRef)));
                        overworld.setBlock(stonePos, Objects.requireNonNull(nexo.units().create(airRef)));
                        overworld.setBlock(slabPos, Objects.requireNonNull(nexo.units().create(airRef)));
                        test.signal("done");
                    }
                })
                .build(id));
    }

    private static boolean isHoldingDiamond(@NotNull Nexo nexo, @Nullable EntityUnit entity) {
        if (entity == null) {
            return false;
        }
        Vault<ItemUnit> vault = entity.vault(ItemUnit.class, "inventory");
        if (!(vault instanceof Vault.Slotted<ItemUnit> inventory)) {
            return false;
        }
        ItemBase diamond = nexo.minecraft().v1211().items().diamond().orElse(null);
        if (diamond == null) {
            return false;
        }
        ItemUnit held = inventory.get(0);
        return held.amount() > 0 && held.feature().equals(diamond);
    }

}
