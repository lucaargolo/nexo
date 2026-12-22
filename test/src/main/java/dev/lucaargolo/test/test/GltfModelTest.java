package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.render.image.Image;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.ImageAssertions;
import dev.lucaargolo.test.util.ModelTestHelper;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static dev.lucaargolo.test.util.ModelTestHelper.model;
import static dev.lucaargolo.test.util.ModelTestHelper.registerBlock;
import static dev.lucaargolo.test.util.ModelTestHelper.registerItem;

public final class GltfModelTest {

    // Portable (game-independent) glTF/GLB models
    public static final Location BLOCK_GLTF_EMBEDDED = NexoTestMod.id("block_gltf_embedded");
    public static final Location BLOCK_GLTF_EXTERNAL = NexoTestMod.id("block_gltf_external");
    public static final Location BLOCK_GLTF_VERTEX_COLORS = NexoTestMod.id("block_gltf_vertex_colors");
    public static final Location BLOCK_GLTF_BINARY = NexoTestMod.id("block_gltf_binary");

    public static final Location ITEM_GLTF_EMBEDDED = NexoTestMod.id("item_gltf_embedded");
    public static final Location ITEM_GLTF_EXTERNAL = NexoTestMod.id("item_gltf_external");
    public static final Location ITEM_GLTF_VERTEX_COLORS = NexoTestMod.id("item_gltf_vertex_colors");
    public static final Location ITEM_GLTF_BINARY = NexoTestMod.id("item_gltf_binary");

    // Minecraft-specific glTF models (reference minecraft:* textures)
    public static final Location BLOCK_GLTF_MC_TEXTURE = NexoTestMod.id("block_gltf_mc_texture");
    public static final Location BLOCK_GLTF_MC_MIXED = NexoTestMod.id("block_gltf_mc_mixed");

    public static final Location ITEM_GLTF_MC_TEXTURE = NexoTestMod.id("item_gltf_mc_texture");
    public static final Location ITEM_GLTF_MC_MIXED = NexoTestMod.id("item_gltf_mc_mixed");

    public static final List<Location> PORTABLE_BLOCKS = List.of(
            BLOCK_GLTF_EMBEDDED,
            BLOCK_GLTF_EXTERNAL,
            BLOCK_GLTF_VERTEX_COLORS,
            BLOCK_GLTF_BINARY
    );

    public static final List<Location> PORTABLE_ITEMS = List.of(
            ITEM_GLTF_EMBEDDED,
            ITEM_GLTF_EXTERNAL,
            ITEM_GLTF_VERTEX_COLORS,
            ITEM_GLTF_BINARY
    );

    public static final List<Location> MINECRAFT_BLOCKS = List.of(
            BLOCK_GLTF_MC_TEXTURE,
            BLOCK_GLTF_MC_MIXED
    );

    public static final List<Location> MINECRAFT_ITEMS = List.of(
            ITEM_GLTF_MC_TEXTURE,
            ITEM_GLTF_MC_MIXED
    );

    private GltfModelTest() {
    }

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        // Portable glTF/GLB blocks & items
        registerBlock(nexo, category, BLOCK_GLTF_EMBEDDED, model(nexo, NexoTestMod.id("models/gltf/gltf_embedded_texture.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_EXTERNAL, model(nexo, NexoTestMod.id("models/gltf/gltf_external_refs.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_VERTEX_COLORS, model(nexo, NexoTestMod.id("models/gltf/gltf_vertex_colors.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_BINARY, model(nexo, NexoTestMod.id("models/gltf/gltf_binary.glb")));

        registerItem(nexo, category, ITEM_GLTF_EMBEDDED, model(nexo, NexoTestMod.id("models/gltf/gltf_embedded_texture.gltf")));
        registerItem(nexo, category, ITEM_GLTF_EXTERNAL, model(nexo, NexoTestMod.id("models/gltf/gltf_external_refs.gltf")));
        registerItem(nexo, category, ITEM_GLTF_VERTEX_COLORS, model(nexo, NexoTestMod.id("models/gltf/gltf_vertex_colors.gltf")));
        registerItem(nexo, category, ITEM_GLTF_BINARY, model(nexo, NexoTestMod.id("models/gltf/gltf_binary.glb")));

        if (nexo.getPlatform().is("minecraft")) {
            registerBlock(nexo, category, BLOCK_GLTF_MC_TEXTURE, model(nexo, NexoTestMod.id("models/gltf/gltf_mc_texture.gltf")));
            registerBlock(nexo, category, BLOCK_GLTF_MC_MIXED, model(nexo, NexoTestMod.id("models/gltf/gltf_mc_mixed.gltf")));

            registerItem(nexo, category, ITEM_GLTF_MC_TEXTURE, model(nexo, NexoTestMod.id("models/gltf/gltf_mc_texture.gltf")));
            registerItem(nexo, category, ITEM_GLTF_MC_MIXED, model(nexo, NexoTestMod.id("models/gltf/gltf_mc_mixed.gltf")));
        }

        ScreenBase<Text> portableItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("gltf_items_screen"), 4);

        // Portable glTF/GLB tests
        nexo.registerFeature(SimpleTest.client()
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
                    ctx.waitTicks(15);
                    ctx.waitFrames(10);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Portable glTF block models screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/blocks", shot);
                })
                .build(), NexoTestMod.id("gltf_model_blocks"));

        nexo.registerFeature(SimpleTest.client()
                .resolution(192, 64)
                .onClient(ctx -> {
                    ctx.setFov(70.0F);
                    ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                    ctx.setRenderHand(false);
                    ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                    ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                    for (int i = 0; i < PORTABLE_ITEMS.size(); i++) {
                        ctx.runCommand("item replace entity @p hotbar." + i + " with " + PORTABLE_ITEMS.get(i));
                    }
                    ctx.waitTicks(10);
                    ctx.openScreen(ctx.nexo().unit(portableItemsScreen));
                    ctx.waitTicks(10);
                    ctx.waitFrames(8);

                    Image shot = ctx.screenshot();
                    ImageAssertions.assertNotBlank(shot, "Portable glTF item models GUI screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/items_ui", shot);
                })
                .build(), NexoTestMod.id("gltf_model_items_ui"));

        // Minecraft-specific glTF tests
        if (nexo.getPlatform().is("minecraft")) {
            ScreenBase<Text> mcItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("gltf_mc_items_screen"), 2);

            nexo.registerFeature(SimpleTest.client()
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
                        ctx.waitTicks(15);
                        ctx.waitFrames(10);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft glTF block models screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/minecraft_blocks", shot);
                    })
                    .build(), NexoTestMod.id("gltf_model_vanilla_blocks"));

            nexo.registerFeature(SimpleTest.client()
                    .resolution(128, 64)
                    .onClient(ctx -> {
                        ctx.setFov(70.0F);
                        ctx.setPerspective(TestUnit.Perspective.FIRST_PERSON);
                        ctx.setRenderHand(false);
                        ctx.setBackgroundColor(0.0F, 0.0F, 0.0F);
                        ctx.setCamera(0.5, 66.62, 0.5, 0.0F, 0.0F, 0.0F);
                        for (int i = 0; i < MINECRAFT_ITEMS.size(); i++) {
                            ctx.runCommand("item replace entity @p hotbar." + i + " with " + MINECRAFT_ITEMS.get(i));
                        }
                        ctx.waitTicks(10);
                        ctx.openScreen(ctx.nexo().unit(mcItemsScreen));
                        ctx.waitTicks(10);
                        ctx.waitFrames(8);

                        Image shot = ctx.screenshot();
                        ImageAssertions.assertNotBlank(shot, "Minecraft glTF item models GUI screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/minecraft_items_ui", shot);
                    })
                    .build(), NexoTestMod.id("gltf_model_vanilla_items_ui"));
        }
    }

}
