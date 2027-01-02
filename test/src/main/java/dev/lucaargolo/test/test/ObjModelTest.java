package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ImageAssertions;
import dev.lucaargolo.test.util.ModelTestHelper;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3i;

import java.util.List;
import java.util.Objects;

import static dev.lucaargolo.test.util.ModelTestHelper.model;
import static dev.lucaargolo.test.util.ModelTestHelper.registerBlock;

public final class ObjModelTest {

    // Portable (game-independent) OBJ models (each BlockItem doubles as the item under the same id)
    public static final Location BLOCK_OBJ_TEXTURED = NexoTestMod.id("block_obj_textured");
    public static final Location BLOCK_OBJ_VERTEX_COLORS = NexoTestMod.id("block_obj_vertex_colors");
    public static final Location BLOCK_OBJ_UNTEXTURED_MTL = NexoTestMod.id("block_obj_untextured_mtl");
    public static final Location BLOCK_OBJ_CUSTOM_JPEG = NexoTestMod.id("block_obj_custom_jpeg");

    // Minecraft-specific OBJ models (reference minecraft:* textures in MTL)
    public static final Location BLOCK_OBJ_MINECRAFT_TEXTURES = NexoTestMod.id("block_obj_minecraft_textures");
    public static final Location BLOCK_OBJ_MINECRAFT_MIXED = NexoTestMod.id("block_obj_minecraft_mixed");

    public static final List<Location> PORTABLE_BLOCKS = List.of(BLOCK_OBJ_TEXTURED, BLOCK_OBJ_VERTEX_COLORS, BLOCK_OBJ_UNTEXTURED_MTL, BLOCK_OBJ_CUSTOM_JPEG);

    public static final List<Location> MINECRAFT_BLOCKS = List.of(BLOCK_OBJ_MINECRAFT_TEXTURES, BLOCK_OBJ_MINECRAFT_MIXED);

    private ObjModelTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // Portable OBJ blocks (BlockItem reuses the block model)
        registerBlock(nexo, category, BLOCK_OBJ_TEXTURED, model(nexo, NexoTestMod.id("models/obj/obj_textured.obj")));
        registerBlock(nexo, category, BLOCK_OBJ_VERTEX_COLORS, model(nexo, NexoTestMod.id("models/obj/obj_vertex_colors.obj")));
        registerBlock(nexo, category, BLOCK_OBJ_UNTEXTURED_MTL, model(nexo, NexoTestMod.id("models/obj/obj_untextured_mtl.obj")));
        registerBlock(nexo, category, BLOCK_OBJ_CUSTOM_JPEG, model(nexo, NexoTestMod.id("models/obj/obj_custom_jpeg.obj")));

        if (nexo.platform().is("minecraft")) {
            registerBlock(nexo, category, BLOCK_OBJ_MINECRAFT_TEXTURES, model(nexo, NexoTestMod.id("models/obj/obj_minecraft_textures.obj")));
            registerBlock(nexo, category, BLOCK_OBJ_MINECRAFT_MIXED, model(nexo, NexoTestMod.id("models/obj/obj_minecraft_mixed.obj")));
        }

        Feature.Identity<ScreenBase<Text>> portableItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("obj_items_screen"), 4);

        // Portable OBJ tests
        Location blocksTestId = NexoTestMod.id("obj_model_blocks");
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
                    ImageAssertions.assertNotBlank(shot, "Portable OBJ block models screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "obj_model/blocks", shot);
                })
                .build(id));

        Location itemsUiTestId = NexoTestMod.id("obj_model_items_ui");
        nexo.features().register(Feature.Type.TEST, itemsUiTestId, id -> SimpleTest.client()
                .resolution(192, 64)
                .onClient(ctx -> {
                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                    for (int i = 0; i < PORTABLE_BLOCKS.size(); i++) {
                        ctx.runCommand("item replace entity @p hotbar." + i + " with " + PORTABLE_BLOCKS.get(i));
                    }
                    ctx.waitTicks(2);
                    ctx.openScreen(Objects.requireNonNull(ctx.nexo().units().create(portableItemsScreen)));
                    ctx.waitUntil(() -> ctx.screen() != null);
                    ctx.waitTicks(1);
                    ctx.waitFrames(6);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Portable OBJ item models GUI screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "obj_model/items_ui", shot);
                })
                .build(id));

        // Minecraft-specific OBJ tests
        if (nexo.platform().is("minecraft")) {
            Feature.Identity<ScreenBase<Text>> minecraftItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("obj_minecraft_items_screen"), 2);

            Location mcBlocksTestId = NexoTestMod.id("obj_model_minecraft_blocks");
            nexo.features().register(Feature.Type.TEST, mcBlocksTestId, id -> SimpleTest.client()
                    .resolution(240, 160)
                    .onClient(ctx -> {
                        int[] xs = {-1, 1};
                        for (int i = 0; i < MINECRAFT_BLOCKS.size(); i++) {
                            ctx.runCommand("setblock " + xs[i] + " 64 4 " + MINECRAFT_BLOCKS.get(i));
                        }
                        ctx.setFov(45.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.2, 1.0, 0.0F, 22.0F, 0.0F);
                        ctx.waitUntil(() -> {
                            WorldUnit w = ctx.world();
                            return w != null && w.getBlock(new Vector3i(xs[xs.length - 1], 64, 4)) != null;
                        });
                        ctx.waitTicks(2);
                        ctx.waitFrames(8);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft OBJ block models screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "obj_model/minecraft_blocks", shot);
                    })
                    .build(id));

            Location mcItemsUiTestId = NexoTestMod.id("obj_model_minecraft_items_ui");
            nexo.features().register(Feature.Type.TEST, mcItemsUiTestId, id -> SimpleTest.client()
                    .resolution(128, 64)
                    .onClient(ctx -> {
                        ctx.setFov(70.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                        for (int i = 0; i < MINECRAFT_BLOCKS.size(); i++) {
                            ctx.runCommand("item replace entity @p hotbar." + i + " with " + MINECRAFT_BLOCKS.get(i));
                        }
                        ctx.waitTicks(2);
                        ctx.openScreen(Objects.requireNonNull(ctx.nexo().units().create(minecraftItemsScreen)));
                        ctx.waitUntil(() -> ctx.screen() != null);
                        ctx.waitTicks(1);
                        ctx.waitFrames(6);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft OBJ item models GUI screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "obj_model/minecraft_items_ui", shot);
                    })
                    .build(id));
        }
    }

}
