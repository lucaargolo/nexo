package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Objects;

public final class BlockPropertyTest {

    private static final float EPSILON = 0.001F;

    private BlockPropertyTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Key<Key.BlockMobility> blockMobility = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockMobility().block());
        Feature.Identity<BlockBase> obsidianRef = nexo.minecraft().v1211().blocks().obsidian();
        BlockBase obsidian = obsidianRef.get();
        BlockBase stone = nexo.minecraft().v1211().blocks().stone().get();
        Location copiedBlockId = NexoTestMod.id("copied_obsidian_block");
        Feature.Identity<BlockBase> copiedBlockRef = nexo.features().register(Feature.Type.BLOCK, copiedBlockId, id -> new SimpleBlock(id, null, obsidianRef));
        Location customBlockId = NexoTestMod.id("custom_property_block");
        Feature.Identity<BlockBase> customBlockRef = nexo.features().register(Feature.Type.BLOCK, customBlockId, id -> new SimpleBlock(id, null, obsidianRef) {
            @Override
            public float hardness() {
                return 220.0F;
            }

            @Override
            public float resistance() {
                return 6.0F;
            }

            @Override
            public @NotNull Key<Key.BlockMobility> mobility() {
                return blockMobility;
            }

            @Override
            public float extractability(@NotNull BlockUnit block, @Nullable EntityUnit entity, @Nullable ItemUnit item) {
                if (item == null) {
                    return 0.0F;
                }
                String path = item.feature().location().path();
                return switch (path) {
                    case "iron_pickaxe", "diamond_pickaxe", "netherite_pickaxe" -> 6.0F;
                    default -> 0.0F;
                };
            }
        });
        Location superPickaxeId = NexoTestMod.id("super_pickaxe");
        Feature.Identity<ItemBase> superPickaxe = nexo.features().register(Feature.Type.ITEM, superPickaxeId, id -> new SimpleItem(id, (Resource<Model>) null, category) {
            @Override
            public float extractability(@NotNull ItemUnit item, @Nullable EntityUnit entity, @NotNull BlockUnit block) {
                if (block.feature().equals(obsidian) || block.feature().equals(stone)) {
                    return 10.0F;
                }
                return 0.0F;
            }
        });

        Location testId = NexoTestMod.id("block_property");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.server()
                .onServer(test -> {
                    WorldUnit world = TestAssertions.assertNotNull(test.world(), "overworld");
                    var blocks = nexo.minecraft().v1211().blocks();
                    var items = nexo.minecraft().v1211().items();
                    var blockTags = nexo.minecraft().v1211().tags().block();
                    Key<Key.BlockColor> mapColor = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockColor().map());
                    Key<Key.BlockSound> breakSound = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockSound().breakSound());
                    Key<Key.BlockMobility> normalMobility = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockMobility().normal());
                    Key<Key.BlockMobility> destroyMobility = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockMobility().destroy());
                    Key<Key.BlockMobility> pushOnlyMobility = Objects.requireNonNull(nexo.minecraft().v1211().keys().blockMobility().pushOnly());

                    BlockBase bedrock = blocks.bedrock().get();
                    BlockBase dirt = blocks.dirt().get();
                    BlockBase ice = blocks.ice().get();
                    BlockBase soulSand = blocks.soulSand().get();
                    BlockBase honey = blocks.honeyBlock().get();
                    BlockBase planks = blocks.oakPlanks().get();
                    BlockBase shortGrass = blocks.shortGrass().get();
                    BlockBase torch = blocks.torch().get();
                    BlockBase glazedTerracotta = blocks.whiteGlazedTerracotta().get();

                    // 1. Vanilla physical property conversions
                    assertNear(500.0F, obsidian.hardness(), "obsidian hardness (MPa)");
                    assertNear(12.0F, obsidian.resistance(), "obsidian resistance (MPa)");
                    assertNear(0.4F, obsidian.friction(), "obsidian friction");
                    assertNear(1.0F, obsidian.traversability(), "obsidian traversability");
                    assertNear(0.0F, obsidian.stickiness(), "obsidian stickiness");
                    TestAssertions.assertTrue(!obsidian.replaceable(), "obsidian should not be replaceable");
                    TestAssertions.assertTrue(!obsidian.flammable(), "obsidian should not be flammable");
                    TestAssertions.assertEquals(normalMobility, obsidian.mobility(), "obsidian mobility");
                    TestAssertions.assertEquals(destroyMobility, torch.mobility(), "torch mobility");
                    TestAssertions.assertEquals(pushOnlyMobility, glazedTerracotta.mobility(), "glazed terracotta mobility");

                    TestAssertions.assertTrue(Float.isInfinite(bedrock.hardness()), "bedrock hardness should be infinite");
                    TestAssertions.assertTrue(Float.isInfinite(bedrock.resistance()), "bedrock resistance should be infinite");
                    assertNear(0.02F, ice.friction(), "ice friction");
                    assertNear(0.4F, soulSand.traversability(), "soul sand traversability");
                    assertNear(0.5F, honey.stickiness(), "honey stickiness");
                    TestAssertions.assertTrue(planks.flammable(), "oak planks should be flammable");
                    TestAssertions.assertTrue(shortGrass.replaceable(), "short grass should be replaceable");

                    // 2. Vanilla extractability
                    ItemUnit woodenShovel = Objects.requireNonNull(nexo.units().create(items.woodenShovel()));
                    ItemUnit stonePick = Objects.requireNonNull(nexo.units().create(items.stonePickaxe()));
                    ItemUnit ironPick = Objects.requireNonNull(nexo.units().create(items.ironPickaxe()));
                    ItemUnit diamondPick = Objects.requireNonNull(nexo.units().create(items.diamondPickaxe()));
                    ItemUnit ironAxe = Objects.requireNonNull(nexo.units().create(items.ironAxe()));
                    ItemUnit superPickUnit = Objects.requireNonNull(nexo.units().create(superPickaxe));

                    BlockUnit dirtUnit = Objects.requireNonNull(nexo.units().create(dirt.identity()));
                    BlockUnit stoneUnit = Objects.requireNonNull(nexo.units().create(stone.identity()));
                    BlockUnit obsidianUnit = Objects.requireNonNull(nexo.units().create(obsidianRef));
                    BlockUnit planksUnit = Objects.requireNonNull(nexo.units().create(planks.identity()));

                    assertNear(1.0F, dirt.extractability(dirtUnit, null, null), "dirt bare hand extractability");
                    assertNear(2.0F, dirt.extractability(dirtUnit, null, woodenShovel), "dirt wooden shovel extractability");
                    assertNear(0.0F, stone.extractability(stoneUnit, null, null), "stone bare hand extractability");
                    assertNear(6.0F, stone.extractability(stoneUnit, null, ironPick), "stone iron pick extractability");
                    assertNear(0.0F, obsidian.extractability(obsidianUnit, null, ironPick), "obsidian iron pick extractability");
                    assertNear(8.0F, obsidian.extractability(obsidianUnit, null, diamondPick), "obsidian diamond pick extractability");
                    assertNear(1.0F, planks.extractability(planksUnit, null, null), "planks bare hand extractability");
                    assertNear(6.0F, planks.extractability(planksUnit, null, ironAxe), "planks iron axe extractability");

                    // 3. Custom tool extractability on vanilla blocks
                    assertNear(10.0F, obsidian.extractability(obsidianUnit, null, superPickUnit), "obsidian super pickaxe extractability");
                    assertNear(10.0F, stone.extractability(stoneUnit, null, superPickUnit), "stone super pickaxe extractability");

                    // 4. SimpleBlock template copying + custom overrides + auto-injected mineable/needs tags
                    Color obsidianColor = TestAssertions.assertNotNull(obsidian.color(mapColor, obsidianUnit), "obsidian map color");
                    SoundUnit obsidianSound = TestAssertions.assertNotNull(obsidian.sound(breakSound, obsidianUnit), "obsidian break sound");

                    BlockBase copiedBlock = copiedBlockRef.get();
                    BlockBase customBlock = customBlockRef.get();
                    Vector3i copiedPos = new Vector3i(0, 70, 0);
                    Vector3i customPos = new Vector3i(2, 70, 0);
                    world.setBlock(copiedPos, Objects.requireNonNull(nexo.units().create(copiedBlockRef)));
                    world.setBlock(customPos, Objects.requireNonNull(nexo.units().create(customBlockRef)));
                    BlockUnit copiedUnit = TestAssertions.assertNotNull(world.getBlock(copiedPos), "copied block unit");
                    BlockUnit customUnit = TestAssertions.assertNotNull(world.getBlock(customPos), "custom block unit");

                    assertNear(500.0F, copiedBlock.hardness(), "copied hardness");
                    assertNear(12.0F, copiedBlock.resistance(), "copied resistance");
                    TestAssertions.assertEquals(normalMobility, copiedBlock.mobility(), "copied mobility");
                    TestAssertions.assertEquals(obsidianColor, copiedBlock.color(mapColor, copiedUnit), "copied map color");
                    SoundUnit copiedSound = TestAssertions.assertNotNull(copiedBlock.sound(breakSound, copiedUnit), "copied break sound");
                    TestAssertions.assertEquals(obsidianSound.feature(), copiedSound.feature(), "copied break sound feature");
                    assertNear(0.0F, copiedBlock.extractability(copiedUnit, null, ironPick), "copied iron pick extractability");
                    assertNear(8.0F, copiedBlock.extractability(copiedUnit, null, diamondPick), "copied diamond pick extractability");

                    assertNear(220.0F, customBlock.hardness(), "custom hardness");
                    assertNear(6.0F, customBlock.resistance(), "custom resistance");
                    TestAssertions.assertEquals(blockMobility, customBlock.mobility(), "custom mobility");
                    TestAssertions.assertEquals(obsidianColor, customBlock.color(mapColor, customUnit), "custom inherited map color");
                    assertNear(0.0F, customBlock.extractability(customUnit, null, null), "custom bare hand extractability");
                    assertNear(0.0F, customBlock.extractability(customUnit, null, stonePick), "custom stone pick extractability");
                    assertNear(6.0F, customBlock.extractability(customUnit, null, ironPick), "custom iron pick extractability");

                    Feature.Tag mineablePickaxe = Objects.requireNonNull(blockTags.mineablePickaxe());
                    Feature.Tag needsIron = Objects.requireNonNull(blockTags.needsIronTool());
                    Feature.Tag needsDiamond = Objects.requireNonNull(blockTags.needsDiamondTool());
                    TestAssertions.assertTrue(copiedBlock.is(mineablePickaxe), "copied block should have mineable/pickaxe");
                    TestAssertions.assertTrue(copiedBlock.is(needsDiamond), "copied block should have needs_diamond_tool");
                    TestAssertions.assertTrue(customBlock.is(mineablePickaxe), "custom block should have mineable/pickaxe");
                    TestAssertions.assertTrue(customBlock.is(needsIron), "custom block should have needs_iron_tool");
                    TestAssertions.assertTrue(!customBlock.is(needsDiamond), "custom block should not have needs_diamond_tool");
                })
                .build(id));
    }

    private static void assertNear(float expected, float actual, @NotNull String label) {
        if (Math.abs(expected - actual) > EPSILON) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

}
