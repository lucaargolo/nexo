package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.event.TagLoadEvent;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.block.SimpleBlock;
import dev.lucaargolo.nexo.api.feature.item.BlockItem;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.item.SimpleItem;
import dev.lucaargolo.nexo.api.feature.recipe.Ingredient;
import dev.lucaargolo.nexo.api.feature.recipe.RecipeBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class TagTest {

    public static final Location TAGGED_BLOCK = NexoTestMod.id("tagged_block");
    public static final Location TAGGED_ITEM_A = NexoTestMod.id("tagged_item_a");
    public static final Location TAGGED_ITEM_B = NexoTestMod.id("tagged_item_b");

    public static final Feature.Tag CUSTOM_BLOCKS = Feature.Tag.of(NexoTestMod.id("custom_blocks"));
    public static final Feature.Tag CHILD_ITEMS = Feature.Tag.of(NexoTestMod.id("child_items"));
    public static final Feature.Tag PARENT_ITEMS = Feature.Tag.of(NexoTestMod.id("parent_items"));
    public static final Feature.Tag EVENT_ITEMS = Feature.Tag.of(NexoTestMod.id("event_items"));
    public static final Feature.Tag ALL_COOKING = Feature.Tag.of(NexoTestMod.id("all_cooking"));

    private TagTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        Feature.Tag mineablePickaxe = Objects.requireNonNull(nexo.minecraft().v1211().tags().block().mineablePickaxe());
        Feature.Tag planks = Objects.requireNonNull(nexo.minecraft().v1211().tags().item().planks());
        Feature.Tag blasting = Objects.requireNonNull(nexo.minecraft().v1211().tags().recipe().blasting());

        Resource<Model> blockModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/block_custom.json"));
        Resource<Model> itemModel = ModelTestHelper.model(nexo, NexoTestMod.id("models/item_custom.json"));

        Feature.Identity<BlockBase> taggedBlockRef = nexo.features().register(Feature.Type.BLOCK, TAGGED_BLOCK, (id, policy) -> new SimpleBlock(id, blockModel) {
            @Override
            public @NotNull List<@NotNull Tag> initialTags() {
                return List.of(mineablePickaxe, CUSTOM_BLOCKS);
            }
        });
        nexo.features().register(Feature.Type.ITEM, TAGGED_BLOCK, (id, policy) -> new BlockItem(id, taggedBlockRef, category));

        Feature.Identity<ItemBase> itemARef = nexo.features().register(Feature.Type.ITEM, TAGGED_ITEM_A, (id, policy) -> new SimpleItem(id, itemModel, category) {
            @Override
            public @NotNull List<@NotNull Tag> initialTags() {
                return List.of(CHILD_ITEMS);
            }
        });
        Feature.Identity<ItemBase> itemBRef = nexo.features().register(Feature.Type.ITEM, TAGGED_ITEM_B, (id, policy) -> new SimpleItem(id, itemModel, category));

        // External tag additions (custom + vanilla + optional missing)
        nexo.features().tag(Feature.Type.ITEM, CHILD_ITEMS, tag -> tag
                .add(itemBRef)
                .add(nexo.minecraft().v1211().items().diamond())
                .addOptional(Location.of("nonexistent_mod", "missing_gem"))
        );

        // Nested tags + removal of an element inherited from a nested vanilla tag
        nexo.features().tag(Feature.Type.ITEM, PARENT_ITEMS, tag -> tag
                .addTag(CHILD_ITEMS)
                .addTag(planks)
                .addOptionalTag(Feature.Tag.of("nonexistent_mod", "missing_tag"))
                .remove(nexo.minecraft().v1211().items().oakPlanks())
        );

        // Direct/non-registry nested recipe tag
        nexo.features().tag(Feature.Type.RECIPE, ALL_COOKING, blasting);

        // Dynamic TagLoadEvent mutation
        AtomicBoolean eventFired = new AtomicBoolean(false);
        nexo.events().on(TagLoadEvent.class, event -> {
            if (event.featureType().equals(Feature.Type.ITEM)) {
                eventFired.set(true);
            }
            event.tag(Feature.Type.ITEM, EVENT_ITEMS, tag -> tag
                    .add(itemARef)
                    .add(nexo.minecraft().v1211().items().emerald())
            );
            return true;
        });

        Location tagTestId = NexoTestMod.id("tag_system");
        nexo.features().register(Feature.Type.TEST, tagTestId, (id, policy) -> SimpleTest.server()
                .onServer(unit -> {
                    WorldUnit world = TestAssertions.assertNotNull(unit.world(), "TagTest requires an active world");
                    BlockBase taggedBlock = taggedBlockRef.get();
                    ItemBase itemA = itemARef.get();
                    ItemBase itemB = itemBRef.get();

                    // 1. Custom block initialTags bridged into Minecraft registry tags
                    TestAssertions.assertTrue(taggedBlock.is(mineablePickaxe), "Custom block must be in minecraft:mineable/pickaxe");
                    TestAssertions.assertTrue(taggedBlock.is(CUSTOM_BLOCKS), "Custom block must be in nexo_test:custom_blocks");
                    TestAssertions.assertTrue(taggedBlock.tags().contains(mineablePickaxe), "Block.tags() must contain minecraft:mineable/pickaxe");
                    TestAssertions.assertTrue(nexo.features().all(Feature.Type.BLOCK, CUSTOM_BLOCKS).contains(taggedBlock), "getFeatures(BLOCK, CUSTOM_BLOCKS) must contain taggedBlock");

                    // 2. Vanilla + custom items in child tag
                    Feature.Identity<ItemBase> diamondRef = nexo.minecraft().v1211().items().diamond();
                    Feature.Identity<ItemBase> emeraldRef = nexo.minecraft().v1211().items().emerald();
                    ItemBase diamond = TestAssertions.assertNotNull(diamondRef.orElse(null), "Vanilla items must be indexed: minecraft:diamond");
                    ItemBase oakPlanks = TestAssertions.assertNotNull(nexo.minecraft().v1211().items().oakPlanks().orElse(null), "Vanilla items must be indexed: minecraft:oak_planks");
                    ItemBase sprucePlanks = TestAssertions.assertNotNull(
                            nexo.minecraft().v1211().items().sprucePlanks().orElse(null),
                            "Vanilla items must be indexed: minecraft:spruce_planks"
                    );
                    ItemBase emerald = TestAssertions.assertNotNull(emeraldRef.orElse(null), "Vanilla items must be indexed: minecraft:emerald");

                    TestAssertions.assertTrue(itemA.is(CHILD_ITEMS), "itemA must be in CHILD_ITEMS via initialTags()");
                    TestAssertions.assertTrue(itemB.is(CHILD_ITEMS), "itemB must be in CHILD_ITEMS via nexo.features().tag()");
                    TestAssertions.assertTrue(diamond.is(CHILD_ITEMS), "minecraft:diamond must be in CHILD_ITEMS");

                    // 3. Nested tags + removal from nested vanilla tag
                    TestAssertions.assertTrue(itemA.is(PARENT_ITEMS), "itemA must inherit PARENT_ITEMS through CHILD_ITEMS");
                    TestAssertions.assertTrue(diamond.is(PARENT_ITEMS), "minecraft:diamond must inherit PARENT_ITEMS through CHILD_ITEMS");
                    TestAssertions.assertTrue(sprucePlanks.is(PARENT_ITEMS), "minecraft:spruce_planks must inherit PARENT_ITEMS through minecraft:planks");
                    TestAssertions.assertFalse(oakPlanks.is(PARENT_ITEMS), "minecraft:oak_planks must be removed from PARENT_ITEMS");
                    TestAssertions.assertTrue(oakPlanks.is(planks), "Removing oak_planks from PARENT_ITEMS must not mutate minecraft:planks");

                    Collection<ItemBase> parentMembers = nexo.features().all(Feature.Type.ITEM, PARENT_ITEMS);
                    TestAssertions.assertTrue(parentMembers.contains(itemA), "getFeatures(PARENT_ITEMS) must include itemA");
                    TestAssertions.assertTrue(parentMembers.contains(diamond), "getFeatures(PARENT_ITEMS) must include diamond");
                    TestAssertions.assertTrue(parentMembers.contains(sprucePlanks), "getFeatures(PARENT_ITEMS) must include spruce_planks");
                    TestAssertions.assertFalse(parentMembers.contains(oakPlanks), "getFeatures(PARENT_ITEMS) must exclude removed oak_planks");

                    // 4. TagLoadEvent dynamic entries
                    TestAssertions.assertTrue(eventFired.get(), "TagLoadEvent must have fired for ITEM tags");
                    TestAssertions.assertTrue(itemA.is(EVENT_ITEMS), "itemA must be in EVENT_ITEMS added via TagLoadEvent");
                    TestAssertions.assertTrue(emerald.is(EVENT_ITEMS), "minecraft:emerald must be in EVENT_ITEMS added via TagLoadEvent");

                    // 5. getTags(type) & getFeatures(type)
                    Set<Feature.Tag> allItemTags = nexo.features().tags(Feature.Type.ITEM);
                    TestAssertions.assertTrue(allItemTags.contains(PARENT_ITEMS), "getTags(ITEM) must contain PARENT_ITEMS");
                    TestAssertions.assertTrue(allItemTags.contains(planks), "getTags(ITEM) must contain minecraft:planks");
                    TestAssertions.assertTrue(nexo.features().all(Feature.Type.ITEM).contains(itemA), "getFeatures(ITEM) must contain itemA");

                    // 6. Ingredient.itemTag(nexo, tag) live examples & matching
                    Ingredient<ItemUnit> childIngredient = Ingredient.itemTag(nexo, CHILD_ITEMS);
                    TestAssertions.assertTrue(childIngredient.test(Objects.requireNonNull(nexo.units().create(diamondRef))), "Tag ingredient must match diamond");
                    TestAssertions.assertFalse(childIngredient.test(Objects.requireNonNull(nexo.units().create(emeraldRef))), "Tag ingredient must not match emerald");
                    TestAssertions.assertTrue(childIngredient.examples().size() >= 3, "Tag ingredient examples() must include resolved members");

                    // 7. Direct/non-registry nested recipe tags
                    Collection<RecipeBase> blastingRecipes = world.recipes(blasting);
                    TestAssertions.assertFalse(blastingRecipes.isEmpty(), "World must have blasting recipes");
                    RecipeBase sampleBlasting = blastingRecipes.iterator().next();
                    TestAssertions.assertTrue(sampleBlasting.is(ALL_COOKING), "Blasting recipe must inherit ALL_COOKING nested tag");
                    TestAssertions.assertTrue(world.recipes(ALL_COOKING).contains(sampleBlasting), "world.recipes(ALL_COOKING) must include blasting recipes");
                })
                .build(id));
    }

}
