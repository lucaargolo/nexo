package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.resource.shader.ShaderBuiltins;
import dev.lucaargolo.nexo.api.resource.shader.ShaderSource;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.ImageResource;
import dev.lucaargolo.nexo.api.resource.shader.ShaderResource;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ShaderLoaderTest {

    private ShaderLoaderTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull ItemCategoryBase category) {
        AtomicBoolean rendered = new AtomicBoolean();
        AtomicReference<Throwable> renderError = new AtomicReference<>();

        ScreenBase<String> shaderScreen = nexo.registerFeature(new ScreenBase<>(StringData.STRING) {
            @Override
            public void render(@NotNull ScreenUnit<String> unit, @NotNull Graphics2D graphics) {
                if (rendered.get() || renderError.get() != null) {
                    return;
                }
                try {
                    ShaderResource nexoResource = TestAssertions.assertNotNull(
                            nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/nexo_tint")),
                            "Expected nexo_tint shader resource"
                    );
                    ShaderResource mcFormat1 = TestAssertions.assertNotNull(
                            nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format1")),
                            "Expected mc_format1 shader resource"
                    );
                    ShaderResource mcFormat2 = TestAssertions.assertNotNull(
                            nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format2")),
                            "Expected mc_format2 shader resource"
                    );
                    ShaderResource mcFormat4 = TestAssertions.assertNotNull(
                            nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format4")),
                            "Expected mc_format4 shader resource"
                    );
                    ShaderResource mcFormat5 = TestAssertions.assertNotNull(
                            nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format5")),
                            "Expected mc_format5 shader resource"
                    );
                    ShaderResource vanillaPortal = TestAssertions.assertNotNull(
                            nexo.minecraft().shaders().rendertypeEndPortal(),
                            "Expected vanilla end portal shader resource"
                    );
                    ImageResource endSky = TestAssertions.assertNotNull(nexo.minecraft().images().environmentEndSky(), "Expected end_sky image resource");
                    ImageResource endPortal = TestAssertions.assertNotNull(nexo.minecraft().images().entityEndPortal(), "Expected end_portal image resource");

                    TestAssertions.assertTrue(nexoResource.resolved(), "Expected nexo_tint shader to resolve");
                    TestAssertions.assertTrue(mcFormat1.resolved(), "Expected mc_format1 shader to resolve");
                    TestAssertions.assertTrue(mcFormat2.resolved(), "Expected mc_format2 shader to resolve");
                    TestAssertions.assertTrue(mcFormat4.resolved(), "Expected mc_format4 shader to resolve");
                    TestAssertions.assertTrue(mcFormat5.resolved(), "Expected mc_format5 shader to resolve");
                    TestAssertions.assertTrue(vanillaPortal.resolved(), "Expected vanilla end portal shader to resolve");

                    try (Shader nexoShader = graphics.createShader(nexoResource);
                         Shader format1Shader = graphics.createShader(mcFormat1);
                         Shader format2Shader = graphics.createShader(mcFormat2);
                         Shader format4Shader = graphics.createShader(mcFormat4);
                         Shader format5Shader = graphics.createShader(mcFormat5);
                         Shader portalShader = graphics.createShader(vanillaPortal)) {
                        nexoShader.uniform("uTint", 1.0F, 0.5F, 0.25F, 1.0F);
                        format1Shader.uniform(ShaderBuiltins.CHANNEL_0, endSky.location());
                        portalShader.uniform(ShaderBuiltins.CHANNEL_0, endSky.location());
                        portalShader.uniform(ShaderBuiltins.CHANNEL_1, endPortal.location());

                        graphics.bindMaterial(Material.untextured().withShader(nexoShader));
                        graphics.fillRect(4, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withShader(format1Shader));
                        graphics.fillRect(16, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withShader(format2Shader));
                        graphics.fillRect(28, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withShader(format4Shader));
                        graphics.fillRect(40, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withShader(format5Shader));
                        graphics.fillRect(52, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withShader(portalShader));
                        graphics.fillRect(64, 4, 8, 8);
                    }
                    rendered.set(true);
                } catch (Throwable throwable) {
                    renderError.set(throwable);
                }
            }
        }, NexoTestMod.id("shader_loader_test_screen"));

        nexo.registerFeature(SimpleTest.multiplayer(1)
                .onClient(test -> {
                    rendered.set(false);
                    renderError.set(null);

                    verifyNexoShader(nexo);
                    verifyFormat1(nexo);
                    verifyFormat2(nexo);
                    verifyFormat3(nexo);
                    verifyFormat4(nexo);
                    verifyFormat5(nexo);
                    verifyVanillaEndPortal(nexo);

                    EntityUnit player = test.player();
                    TestAssertions.assertNotNull(player, "Expected client player for shader test");
                    test.openScreen(nexo.unit(shaderScreen), player, "shader-test");
                    test.waitUntil(() -> rendered.get() || renderError.get() != null);
                    test.closeScreen();
                    if (renderError.get() != null) {
                        throw new AssertionError("Shader compilation/render failed", renderError.get());
                    }
                    TestAssertions.assertTrue(rendered.get(), "Expected shader screen to render all shaders");
                    test.signal("shaders_verified");
                })
                .onServer(test -> test.await("shaders_verified"))
                .build(), NexoTestMod.id("shader_loader"));
    }

    private static void verifyNexoShader(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/nexo_tint")),
                "Expected nexo_tint shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "NexoShaderLoader should resolve .vsh/.fsh pair");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.POSITION), "Nexo vertex shader should preserve aPosition");
        TestAssertions.assertTrue(source.fragmentSource().contains("uniform vec4 uTint;"), "Nexo fragment shader should preserve custom uniforms");
        TestAssertions.assertTrue(source.data().length > 0, "ShaderSource.data() should be non-empty");
    }

    private static void verifyFormat1(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format1")),
                "Expected mc_format1 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "MinecraftShaderLoader should resolve Format 1 .json shader");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(source.vertexSource().contains("projection_from_position"), "Format 1 should inline #moj_import <projection.glsl>");
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.POSITION), "Format 1 should rewrite Position -> aPosition");
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.MODEL_VIEW), "Format 1 should rewrite ModelViewMat -> iModelView");
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.PROJECTION), "Format 1 should rewrite ProjMat -> iProjection");
        TestAssertions.assertTrue(source.fragmentSource().contains(ShaderBuiltins.CHANNEL_0), "Format 1 should rewrite Sampler0 -> iChannel0");
        TestAssertions.assertTrue(source.fragmentSource().contains("(" + ShaderBuiltins.TIME + " / 1200.0)"), "Format 1 should rewrite GameTime -> (iTime / 1200.0)");
        ShaderSource.UniformDefault layersDefault = source.defaults().get("CustomLayers");
        TestAssertions.assertTrue(layersDefault instanceof ShaderSource.Ints ints && ints.values().length == 1 && ints.values()[0] == 7,
                "Format 1 should parse CustomLayers default = 7");
        TestAssertions.assertTrue(source.samplers().contains(ShaderBuiltins.CHANNEL_0), "Format 1 should record iChannel0 sampler");
    }

    private static void verifyFormat2(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format2")),
                "Expected mc_format2 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "MinecraftShaderLoader should resolve Format 2 .json shader");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(source.fragmentSource().contains("#define USE_TINT"), "Format 2 should inject flag defines");
        TestAssertions.assertTrue(source.fragmentSource().contains("#define TINT_SCALE 0.5"), "Format 2 should inject value defines");
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.MODEL_OFFSET), "Format 2 should rewrite ModelOffset -> iModelOffset");
        TestAssertions.assertTrue(source.fragmentSource().contains("mat2_rotate_z"), "Format 2 should inline #moj_import <minecraft:matrix.glsl>");
    }

    private static void verifyFormat3(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format3")),
                "Expected mc_format3 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "MinecraftShaderLoader should resolve Format 3 .vsh/.fsh pair");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(source.vertexSource().contains("projection_from_position"), "Format 3 should inline #moj_import");
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.MODEL_OFFSET), "Format 3 should rewrite ModelOffset -> iModelOffset");
    }

    private static void verifyFormat4(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format4")),
                "Expected mc_format4 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "MinecraftShaderLoader should resolve Format 4 UBO shader");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(!source.vertexSource().contains("std140"), "Format 4 should flatten std140 UBOs in vertex shader");
        TestAssertions.assertTrue(!source.fragmentSource().contains("std140"), "Format 4 should flatten std140 UBOs in fragment shader");
        TestAssertions.assertEquals(1, countOccurrences(source.vertexSource(), "#version"), "Format 4 should strip #version from included files");
        TestAssertions.assertEquals(1, countOccurrences(source.fragmentSource(), "uniform float " + ShaderBuiltins.FOG_START + ";"),
                "Format 4 should deduplicate mapped iFogStart uniform declarations");
        TestAssertions.assertTrue(source.fragmentSource().contains("uniform vec3 " + ShaderBuiltins.RESOLUTION + ";"),
                "Format 4 should rewrite ScreenSize declaration to iResolution");
        TestAssertions.assertTrue(source.fragmentSource().contains(ShaderBuiltins.RESOLUTION + ".xy"),
                "Format 4 should rewrite ScreenSize usage to iResolution.xy");
    }

    private static void verifyFormat5(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.getResource(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format5")),
                "Expected mc_format5 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "MinecraftShaderLoader should resolve Format 5 #include + layout shader");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(!source.vertexSource().contains("GL_ARB_separate_shader_objects"), "Format 5 should strip separate_shader_objects extension");
        TestAssertions.assertTrue(!source.vertexSource().contains("layout(location"), "Format 5 should strip layout(location) from vertex shader");
        TestAssertions.assertTrue(!source.fragmentSource().contains("layout(location"), "Format 5 should strip layout(location) from fragment shader");
        TestAssertions.assertTrue(source.fragmentSource().contains("in vec4 vColor;"), "Format 5 should rename mismatched fragment input fColor -> vColor");
        TestAssertions.assertTrue(!source.fragmentSource().contains("fColor"), "Format 5 should replace all fColor references with vColor");
    }

    private static void verifyVanillaEndPortal(@NotNull Nexo nexo) {
        ShaderResource resource = TestAssertions.assertNotNull(
                nexo.minecraft().shaders().rendertypeEndPortal(),
                "Expected vanilla rendertype_end_portal shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Expected vanilla rendertype_end_portal shader to resolve");
        ShaderSource source = resource.source();
        TestAssertions.assertTrue(source.vertexSource().contains(ShaderBuiltins.MODEL_VIEW), "Vanilla end portal should normalize ModelViewMat");
        TestAssertions.assertTrue(source.fragmentSource().contains(ShaderBuiltins.CHANNEL_0), "Vanilla end portal should normalize Sampler0");
        TestAssertions.assertTrue(source.fragmentSource().contains(ShaderBuiltins.CHANNEL_1), "Vanilla end portal should normalize Sampler1");
        ShaderSource.UniformDefault layers = source.defaults().get("EndPortalLayers");
        TestAssertions.assertTrue(layers instanceof ShaderSource.Ints ints && ints.values().length == 1 && ints.values()[0] == 15,
                "Vanilla end portal should preserve EndPortalLayers default = 15");
    }

    private static int countOccurrences(@NotNull String text, @NotNull String needle) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(needle, index)) >= 0) {
            count++;
            index += needle.length();
        }
        return count;
    }

}
