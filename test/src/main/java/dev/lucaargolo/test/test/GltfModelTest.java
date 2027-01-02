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

public final class GltfModelTest {

    // Portable (game-independent) glTF/GLB models (each BlockItem doubles as the item under the same id)
    public static final Location BLOCK_GLTF_EMBEDDED = NexoTestMod.id("block_gltf_embedded");
    public static final Location BLOCK_GLTF_EXTERNAL = NexoTestMod.id("block_gltf_external");
    public static final Location BLOCK_GLTF_VERTEX_COLORS = NexoTestMod.id("block_gltf_vertex_colors");
    public static final Location BLOCK_GLTF_BINARY = NexoTestMod.id("block_gltf_binary");

    // Minecraft-specific glTF models (reference minecraft:* textures)
    public static final Location BLOCK_GLTF_MINECRAFT_TEXTURE = NexoTestMod.id("block_gltf_minecraft_texture");
    public static final Location BLOCK_GLTF_MINECRAFT_MIXED = NexoTestMod.id("block_gltf_minecraft_mixed");

    public static final List<Location> PORTABLE_BLOCKS = List.of(BLOCK_GLTF_EMBEDDED, BLOCK_GLTF_EXTERNAL, BLOCK_GLTF_VERTEX_COLORS, BLOCK_GLTF_BINARY);

    public static final List<Location> MINECRAFT_BLOCKS = List.of(BLOCK_GLTF_MINECRAFT_TEXTURE, BLOCK_GLTF_MINECRAFT_MIXED);

    private GltfModelTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        // Portable glTF/GLB blocks (BlockItem reuses the block model)
        registerBlock(nexo, category, BLOCK_GLTF_EMBEDDED, model(nexo, NexoTestMod.id("models/gltf/gltf_embedded_texture.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_EXTERNAL, model(nexo, NexoTestMod.id("models/gltf/gltf_external_refs.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_VERTEX_COLORS, model(nexo, NexoTestMod.id("models/gltf/gltf_vertex_colors.gltf")));
        registerBlock(nexo, category, BLOCK_GLTF_BINARY, model(nexo, NexoTestMod.id("models/gltf/gltf_binary.glb")));

        if (nexo.platform().is("minecraft")) {
            registerBlock(nexo, category, BLOCK_GLTF_MINECRAFT_TEXTURE, model(nexo, NexoTestMod.id("models/gltf/gltf_minecraft_texture.gltf")));
            registerBlock(nexo, category, BLOCK_GLTF_MINECRAFT_MIXED, model(nexo, NexoTestMod.id("models/gltf/gltf_minecraft_mixed.gltf")));
        }

        Feature.Identity<ScreenBase<Text>> portableItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("gltf_items_screen"), 4);

        // Portable glTF/GLB tests
        Location blocksTestId = NexoTestMod.id("gltf_model_blocks");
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
                    ImageAssertions.assertNotBlank(shot, "Portable glTF block models screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/blocks", shot);
                })
                .build(id));

        Location itemsUiTestId = NexoTestMod.id("gltf_model_items_ui");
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
                    ImageAssertions.assertNotBlank(shot, "Portable glTF item models GUI screenshot must not be blank");
                    ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/items_ui", shot);
                })
                .build(id));

        // Minecraft-specific glTF tests
        if (nexo.platform().is("minecraft")) {
            Feature.Identity<ScreenBase<Text>> minecraftItemsScreen = ModelTestHelper.registerItemsScreen(nexo, NexoTestMod.id("gltf_minecraft_items_screen"), 2);

            Location mcBlocksTestId = NexoTestMod.id("gltf_model_minecraft_blocks");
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
                        ImageAssertions.assertNotBlank(shot, "Minecraft glTF block models screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/minecraft_blocks", shot);
                    })
                    .build(id));

            Location mcItemsUiTestId = NexoTestMod.id("gltf_model_minecraft_items_ui");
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
                        ImageAssertions.assertNotBlank(shot, "Minecraft glTF item models GUI screenshot must not be blank");
                        ImageAssertions.assertMatchesGolden(ctx.nexo(), "gltf_model/minecraft_items_ui", shot);
                    })
                    .build(id));
        }
    }

}
