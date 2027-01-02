package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.Transform;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ImageAssertions;
import dev.lucaargolo.test.util.ModelTestHelper;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3i;

import java.util.List;
import java.util.Objects;

import static dev.lucaargolo.test.util.ModelTestHelper.model;
import static dev.lucaargolo.test.util.ModelTestHelper.registerBlock;
import static dev.lucaargolo.test.util.ModelTestHelper.registerItem;

public final class MinecraftModelTest {

    // Portable (game-independent) block models: only custom textures and custom parent models
    public static final Location BLOCK_CUSTOM = NexoTestMod.id("block_custom");
    public static final Location BLOCK_CUSTOM_ROTATED = NexoTestMod.id("block_custom_rotated");
    public static final Location BLOCK_CUSTOM_PARENT_CUSTOM = NexoTestMod.id("block_custom_parent_custom");
    public static final Location BLOCK_CUSTOM_PARENT_CHAIN = NexoTestMod.id("block_custom_parent_chain");

    // Portable (game-independent) item models: only custom textures and custom parent models
    public static final Location ITEM_CUSTOM = NexoTestMod.id("item_custom");
    public static final Location ITEM_CUSTOM_ROTATED = NexoTestMod.id("item_custom_rotated");
    public static final Location ITEM_CUSTOM_PARENT_CUSTOM = NexoTestMod.id("item_custom_parent_custom");
    public static final Location ITEM_CUSTOM_PARENT_CHAIN = NexoTestMod.id("item_custom_parent_chain");

    // Minecraft-specific block models: reference Minecraft textures or Minecraft parent models
    public static final Location BLOCK_MINECRAFT_PARENT = NexoTestMod.id("block_minecraft_parent");
    public static final Location BLOCK_MINECRAFT_PARENT_CHAIN = NexoTestMod.id("block_minecraft_parent_chain");
    public static final Location BLOCK_MINECRAFT_BUILTIN = NexoTestMod.id("block_minecraft_builtin");
    public static final Location BLOCK_MINECRAFT_BUILTIN_CHAIN = NexoTestMod.id("block_minecraft_builtin_chain");

    // Minecraft-specific item models: reference Minecraft textures or Minecraft parent models
    public static final Location ITEM_MINECRAFT_PARENT = NexoTestMod.id("item_minecraft_parent");
    public static final Location ITEM_MINECRAFT_PARENT_CHAIN = NexoTestMod.id("item_minecraft_parent_chain");
    public static final Location ITEM_MINECRAFT_BUILTIN = NexoTestMod.id("item_minecraft_builtin");
    public static final Location ITEM_MINECRAFT_BUILTIN_CHAIN = NexoTestMod.id("item_minecraft_builtin_chain");

    public static final List<Location> PORTABLE_BLOCKS = List.of(BLOCK_CUSTOM, BLOCK_CUSTOM_ROTATED, BLOCK_CUSTOM_PARENT_CUSTOM, BLOCK_CUSTOM_PARENT_CHAIN);

    public static final List<Location> PORTABLE_ITEMS = List.of(ITEM_CUSTOM, ITEM_CUSTOM_ROTATED, ITEM_CUSTOM_PARENT_CUSTOM, ITEM_CUSTOM_PARENT_CHAIN);

    public static final List<Location> MINECRAFT_BLOCKS = List.of(
            BLOCK_MINECRAFT_PARENT,
            BLOCK_MINECRAFT_PARENT_CHAIN,
            BLOCK_MINECRAFT_BUILTIN,
            BLOCK_MINECRAFT_BUILTIN_CHAIN
    );

    public static final List<Location> MINECRAFT_ITEMS = List.of(
            ITEM_MINECRAFT_PARENT,
            ITEM_MINECRAFT_PARENT_CHAIN,
            ITEM_MINECRAFT_BUILTIN,
            ITEM_MINECRAFT_BUILTIN_CHAIN
    );

    private MinecraftModelTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // Portable blocks & items
        registerBlock(nexo, category, BLOCK_CUSTOM, model(nexo, NexoTestMod.id("models/block_custom.json")));
        registerBlock(nexo, category, BLOCK_CUSTOM_ROTATED, model(nexo, NexoTestMod.id("models/block_custom_rotated.json")));
        registerBlock(nexo, category, BLOCK_CUSTOM_PARENT_CUSTOM, model(nexo, NexoTestMod.id("models/block_custom_parent_custom.json")));
        registerBlock(nexo, category, BLOCK_CUSTOM_PARENT_CHAIN, model(nexo, NexoTestMod.id("models/block_custom_parent_chain.json")));

        registerItem(nexo, category, ITEM_CUSTOM, model(nexo, NexoTestMod.id("models/item_custom.json")));
        registerItem(nexo, category, ITEM_CUSTOM_ROTATED, model(nexo, NexoTestMod.id("models/item_custom_rotated.json")));
        registerItem(nexo, category, ITEM_CUSTOM_PARENT_CUSTOM, model(nexo, NexoTestMod.id("models/item_custom_parent_custom.json")));
        registerItem(nexo, category, ITEM_CUSTOM_PARENT_CHAIN, model(nexo, NexoTestMod.id("models/item_custom_parent_chain.json")));

        // Minecraft-specific blocks & items
        if (nexo.platform().is("minecraft")) {
            registerBlock(nexo, category, BLOCK_MINECRAFT_PARENT, model(nexo, NexoTestMod.id("models/block_custom_parent_minecraft.json")));
            registerBlock(nexo, category, BLOCK_MINECRAFT_PARENT_CHAIN, model(nexo, NexoTestMod.id("models/block_custom_parent_minecraft_chain.json")));
            registerBlock(nexo, category, BLOCK_MINECRAFT_BUILTIN, TestAssertions.assertNotNull(nexo.minecraft().v1211().models().block().heavyCore(), "Missing block/heavy_core model"));
            registerBlock(nexo, category, BLOCK_MINECRAFT_BUILTIN_CHAIN, TestAssertions.assertNotNull(nexo.minecraft().v1211().models().block().diamondBlock(), "Missing block/diamond_block model"));

            registerItem(nexo, category, ITEM_MINECRAFT_PARENT, model(nexo, NexoTestMod.id("models/item_custom_parent_minecraft.json")));
            registerItem(nexo, category, ITEM_MINECRAFT_PARENT_CHAIN, model(nexo, NexoTestMod.id("models/item_custom_parent_minecraft_chain.json")));
            registerItem(nexo, category, ITEM_MINECRAFT_BUILTIN, TestAssertions.assertNotNull(nexo.minecraft().v1211().models().item().spyglassInHand(), "Missing item/spyglass_in_hand model"));
            registerItem(nexo, category, ITEM_MINECRAFT_BUILTIN_CHAIN, TestAssertions.assertNotNull(nexo.minecraft().v1211().models().item().diamondSword(), "Missing item/diamond_sword model"));
        }

        Feature.Identity<ScreenBase<Text>> itemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("model_items_screen"), 4);

        Location blocksTestId = NexoTestMod.id("minecraft_model_blocks");
        nexo.features().register(Feature.Type.TEST, blocksTestId, id -> SimpleTest.client()
                .resolution(400, 160)
                .onClient(ctx -> {
                    int[] xs = {-3, -1, 1, 3};
                    for (int i = 0; i < PORTABLE_BLOCKS.size(); i++) {
                        ctx.runCommand("setblock " + xs[i] + " 64 4 " + PORTABLE_BLOCKS.get(i));
                    }
                    ctx.setFov(45.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.4, 0.2, 0.0F, 20.0F, 0.0F);
                    ctx.waitUntil(() -> {
                        WorldUnit w = ctx.world();
                        return w != null && w.getBlock(new Vector3i(xs[xs.length - 1], 64, 4)) != null;
                    });
                    ctx.waitTicks(2);
                    ctx.waitFrames(8);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Portable block models screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/blocks", shot);
                })
                .build(id));

        Location itemsUiTestId = NexoTestMod.id("minecraft_model_items_ui");
        nexo.features().register(Feature.Type.TEST, itemsUiTestId, id -> SimpleTest.client()
                .resolution(192, 64)
                .onClient(ctx -> {
                    assertPortableItemTransforms(ctx.nexo());

                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                    for (int i = 0; i < PORTABLE_ITEMS.size(); i++) {
                        ctx.runCommand("item replace entity @p hotbar." + i + " with " + PORTABLE_ITEMS.get(i));
                    }
                    ctx.waitTicks(2);
                    ctx.openScreen(Objects.requireNonNull(ctx.nexo().units().create(itemsScreen)));
                    ctx.waitUntil(() -> ctx.screen() != null);
                    ctx.waitTicks(1);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Portable item models GUI screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/items_ui", shot);
                })
                .build(id));

        Location fpTestId = NexoTestMod.id("minecraft_model_item_first_person");
        nexo.features().register(Feature.Type.TEST, fpTestId, id -> SimpleTest.client()
                .resolution(320, 180)
                .onClient(ctx -> {
                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(true);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                    ctx.waitTicks(2);

                    ctx.runCommand("item replace entity @p hotbar.0 with " + ITEM_CUSTOM);
                    ctx.waitTicks(10);
                    ctx.waitFrames(6);
                    Image fpCustom = ctx.screenshot();
                    ImageAssertions.assertNotBlank(fpCustom, "First-person custom item screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/item_custom_first_person", fpCustom);

                    ctx.runCommand("item replace entity @p hotbar.0 with " + ITEM_CUSTOM_PARENT_CUSTOM);
                    ctx.waitTicks(10);
                    ctx.waitFrames(6);
                    Image fpParent = ctx.screenshot();
                    ImageAssertions.assertNotBlank(fpParent, "First-person parented item screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/item_parent_first_person", fpParent);
                })
                .build(id));

        Location tpTestId = NexoTestMod.id("minecraft_model_item_third_person");
        nexo.features().register(Feature.Type.TEST, tpTestId, id -> SimpleTest.client()
                .resolution(160, 160)
                .onClient(ctx -> {
                    ctx.setFov(35.0F);
                    ctx.setPerspective(TestUnit.Perspective.THIRD_PERSON_FRONT);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                    ctx.waitTicks(20);

                    ctx.runCommand("item replace entity @p hotbar.0 with " + ITEM_CUSTOM);
                    ctx.waitTicks(10);
                    ctx.waitFrames(6);
                    Image tpCustom = ctx.screenshot();
                    ImageAssertions.assertNotBlank(tpCustom, "Third-person custom item screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/item_custom_third_person", tpCustom);

                    ctx.runCommand("item replace entity @p hotbar.0 with " + ITEM_CUSTOM_PARENT_CUSTOM);
                    ctx.waitTicks(10);
                    ctx.waitFrames(6);
                    Image tpParent = ctx.screenshot();
                    ImageAssertions.assertNotBlank(tpParent, "Third-person parented item screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/item_parent_third_person", tpParent);
                })
                .build(id));

        // Minecraft-specific model tests — rely on vanilla textures & parent models
        if (nexo.platform().is("minecraft")) {
            Location mcBlocksTestId = NexoTestMod.id("minecraft_model_minecraft_blocks");
            nexo.features().register(Feature.Type.TEST, mcBlocksTestId, id -> SimpleTest.client()
                    .resolution(400, 160)
                    .onClient(ctx -> {
                        int[] xs = {-3, -1, 1, 3};
                        for (int i = 0; i < MINECRAFT_BLOCKS.size(); i++) {
                            ctx.runCommand("setblock " + xs[i] + " 64 4 " + MINECRAFT_BLOCKS.get(i));
                        }
                        ctx.setFov(45.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.4, 0.2, 0.0F, 20.0F, 0.0F);
                        ctx.waitUntil(() -> {
                            WorldUnit w = ctx.world();
                            return w != null && w.getBlock(new Vector3i(xs[xs.length - 1], 64, 4)) != null;
                        });
                        ctx.waitTicks(2);
                        ctx.waitFrames(8);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft block models screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/minecraft_blocks", shot);
                    })
                    .build(id));

            Location mcItemsUiTestId = NexoTestMod.id("minecraft_model_minecraft_items_ui");
            nexo.features().register(Feature.Type.TEST, mcItemsUiTestId, id -> SimpleTest.client()
                    .resolution(192, 64)
                    .onClient(ctx -> {
                        assertMinecraftItemTransforms(ctx.nexo());

                        ctx.setFov(70.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                        for (int i = 0; i < MINECRAFT_ITEMS.size(); i++) {
                            ctx.runCommand("item replace entity @p hotbar." + i + " with " + MINECRAFT_ITEMS.get(i));
                        }
                        ctx.waitTicks(2);
                        ctx.openScreen(Objects.requireNonNull(ctx.nexo().units().create(itemsScreen)));
                        ctx.waitUntil(() -> ctx.screen() != null);
                        ctx.waitTicks(1);
                        ctx.waitFrames(6);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft item models GUI screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "minecraft_model/minecraft_items_ui", shot);
                    })
                    .build(id));
        }
    }

    private static void assertPortableItemTransforms(@NotNull Nexo nexo) {
        var transforms = nexo.minecraft().v1211().keys().modelTransform();
        Key<Key.ModelTransform> gui = TestAssertions.assertNotNull(transforms.gui(), "Missing minecraft gui transform key");
        Key<Key.ModelTransform> thirdpersonRighthand = TestAssertions.assertNotNull(transforms.thirdpersonRighthand(), "Missing minecraft thirdperson_righthand transform key");
        Key<Key.ModelTransform> firstpersonRighthand = TestAssertions.assertNotNull(transforms.firstpersonRighthand(), "Missing minecraft firstperson_righthand transform key");
        Key<Key.ModelTransform> ground = TestAssertions.assertNotNull(transforms.ground(), "Missing minecraft ground transform key");
        Key<Key.ModelTransform> fixed = TestAssertions.assertNotNull(transforms.fixed(), "Missing minecraft fixed transform key");

        Model custom = loadModel(nexo, NexoTestMod.id("models/item_custom.json"));
        assertTransform(custom.transform(gui), new Vector3f(25, 35, 0), new Vector3f(0, 1, 0), new Vector3f(0.9F, 0.9F, 0.9F), "item_custom gui");
        assertTransform(custom.transform(thirdpersonRighthand), new Vector3f(0, 90, 20), new Vector3f(0, 3, 1), new Vector3f(0.75F, 0.75F, 0.75F), "item_custom thirdperson_righthand");
        assertTransform(custom.transform(firstpersonRighthand), new Vector3f(10, -45, 15), new Vector3f(1.5F, 2.5F, 0), new Vector3f(0.7F, 0.7F, 0.7F), "item_custom firstperson_righthand");
        assertTransform(custom.transform(ground), new Vector3f(0, 0, 0), new Vector3f(0, 2, 0), new Vector3f(0.5F, 0.5F, 0.5F), "item_custom ground");
        assertTransform(custom.transform(fixed), new Vector3f(0, 180, 0), new Vector3f(0, 0, 0), new Vector3f(1.0F, 1.0F, 1.0F), "item_custom fixed");

        Model parented = loadModel(nexo, NexoTestMod.id("models/item_custom_parent_custom.json"));
        assertTransform(parented.transform(gui), new Vector3f(20, 225, -15), new Vector3f(0, -1, 0), new Vector3f(0.95F, 0.95F, 0.95F), "item_custom_parent_custom overridden gui");
        assertTransform(parented.transform(thirdpersonRighthand), new Vector3f(0, 0, -25), new Vector3f(0, 2, 0), new Vector3f(0.85F, 0.85F, 0.85F), "item_custom_parent_custom inherited thirdperson_righthand");
        assertTransform(parented.transform(firstpersonRighthand), new Vector3f(0, -60, 25), new Vector3f(2, 3, -1), new Vector3f(0.8F, 0.8F, 0.8F), "item_custom_parent_custom inherited firstperson_righthand");

        Model chained = loadModel(nexo, NexoTestMod.id("models/item_custom_parent_chain.json"));
        assertTransform(chained.transform(gui), new Vector3f(35, 135, 10), new Vector3f(0, 0, 0), new Vector3f(0.9F, 0.9F, 0.9F), "item_custom_parent_chain inherited mid gui");
        assertTransform(chained.transform(thirdpersonRighthand), new Vector3f(0, 0, -25), new Vector3f(0, 2, 0), new Vector3f(0.85F, 0.85F, 0.85F), "item_custom_parent_chain inherited root thirdperson_righthand");
        assertTransform(chained.transform(firstpersonRighthand), new Vector3f(0, -60, 25), new Vector3f(2, 3, -1), new Vector3f(0.8F, 0.8F, 0.8F), "item_custom_parent_chain inherited root firstperson_righthand");
    }

    private static void assertMinecraftItemTransforms(@NotNull Nexo nexo) {
        var transforms = nexo.minecraft().v1211().keys().modelTransform();
        Key<Key.ModelTransform> thirdpersonRighthand = TestAssertions.assertNotNull(transforms.thirdpersonRighthand(), "Missing minecraft thirdperson_righthand transform key");
        Key<Key.ModelTransform> firstpersonRighthand = TestAssertions.assertNotNull(transforms.firstpersonRighthand(), "Missing minecraft firstperson_righthand transform key");

        Model minecraftParent = loadModel(nexo, NexoTestMod.id("models/item_custom_parent_minecraft.json"));
        TestAssertions.assertNotNull(minecraftParent.transform(thirdpersonRighthand), "item_custom_parent_minecraft must inherit Minecraft thirdperson_righthand");
        TestAssertions.assertNotNull(minecraftParent.transform(firstpersonRighthand), "item_custom_parent_minecraft must inherit Minecraft firstperson_righthand");

        Model minecraftChain = loadModel(nexo, NexoTestMod.id("models/item_custom_parent_minecraft_chain.json"));
        TestAssertions.assertNotNull(minecraftChain.transform(thirdpersonRighthand), "item_custom_parent_minecraft_chain must inherit handheld thirdperson_righthand");
        TestAssertions.assertNotNull(minecraftChain.transform(firstpersonRighthand), "item_custom_parent_minecraft_chain must inherit handheld firstperson_righthand");
    }

    private static @NotNull Model loadModel(@NotNull Nexo nexo, @NotNull Location location) {
        Resource<Model> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.MODEL, location, nexo.minecraft().v1211()),
                "Missing model resource " + location
        );
        return TestAssertions.assertNotNull(resource.value(), "Model failed to load: " + location);
    }

    private static void assertTransform(
            Transform actual,
            @NotNull Vector3f rotation,
            @NotNull Vector3f translation,
            @NotNull Vector3f scale,
            @NotNull String label
    ) {
        Transform t = TestAssertions.assertNotNull(actual, "Missing transform: " + label);
        TestAssertions.assertEquals(rotation.x, t.rotation().x, 0.001, label + " rotation.x");
        TestAssertions.assertEquals(rotation.y, t.rotation().y, 0.001, label + " rotation.y");
        TestAssertions.assertEquals(rotation.z, t.rotation().z, 0.001, label + " rotation.z");
        TestAssertions.assertEquals(translation.x, t.translation().x, 0.001, label + " translation.x");
        TestAssertions.assertEquals(translation.y, t.translation().y, 0.001, label + " translation.y");
        TestAssertions.assertEquals(translation.z, t.translation().z, 0.001, label + " translation.z");
        TestAssertions.assertEquals(scale.x, t.scale().x, 0.001, label + " scale.x");
        TestAssertions.assertEquals(scale.y, t.scale().y, 0.001, label + " scale.y");
        TestAssertions.assertEquals(scale.z, t.scale().z, 0.001, label + " scale.z");
    }

}
