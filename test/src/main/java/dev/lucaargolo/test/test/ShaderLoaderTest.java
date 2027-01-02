package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.StringData;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Program;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.shader.*;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static dev.lucaargolo.nexo.api.resource.Resource.Type.SHADER;

public final class ShaderLoaderTest {

    private ShaderLoaderTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        AtomicBoolean rendered = new AtomicBoolean();
        AtomicReference<Throwable> renderError = new AtomicReference<>();

        Location shaderScreenId = NexoTestMod.id("shader_loader_test_screen");
        Feature.Identity<ScreenBase<String>> shaderScreen = nexo.features().register(Feature.Type.<String>screen(), shaderScreenId, id -> new ScreenBase<>(id, StringData.get(nexo)) {
            @Override
            public void render(@NotNull ScreenUnit<String> unit, @NotNull Graphics2D graphics) {
                if (rendered.get() || renderError.get() != null) {
                    return;
                }
                try {
                    var nexoResource = TestAssertions.assertNotNull(
                            nexo.resources().get(SHADER, NexoTestMod.id("shaders/nexo_tint")),
                            "Expected nexo_tint shader resource"
                    );
                    var mcFormat1 = TestAssertions.assertNotNull(
                            nexo.resources().get(SHADER, NexoTestMod.id("shaders/mc_format1"), nexo.minecraft().v1211()),
                            "Expected mc_format1 shader resource"
                    );
                    var mcFormat2 = TestAssertions.assertNotNull(
                            nexo.resources().get(SHADER, NexoTestMod.id("shaders/mc_format2"), nexo.minecraft().v1212()),
                            "Expected mc_format2 shader resource"
                    );
                    var mcFormat4 = TestAssertions.assertNotNull(
                            nexo.resources().get(SHADER, NexoTestMod.id("shaders/mc_format4"), nexo.minecraft().v1216()),
                            "Expected mc_format4 shader resource"
                    );
                    var mcFormat5 = TestAssertions.assertNotNull(
                            nexo.resources().get(SHADER, NexoTestMod.id("shaders/mc_format5"), nexo.minecraft().v12111()),
                            "Expected mc_format5 shader resource"
                    );
                    var vanillaPortal = TestAssertions.assertNotNull(
                            nexo.minecraft().v1211().shaders().rendertypeEndPortal(),
                            "Expected vanilla end portal shader resource"
                    );
                    var endSky = TestAssertions.assertNotNull(nexo.minecraft().v1211().images().environment().endSky(), "Expected end_sky image resource");
                    var endPortal = TestAssertions.assertNotNull(nexo.minecraft().v1211().images().entity().endPortal(), "Expected end_portal image resource");

                    TestAssertions.assertTrue(nexoResource.resolved(), "Expected nexo_tint shader to resolve");
                    TestAssertions.assertTrue(mcFormat1.resolved(), "Expected mc_format1 shader to resolve");
                    TestAssertions.assertTrue(mcFormat2.resolved(), "Expected mc_format2 shader to resolve");
                    TestAssertions.assertTrue(mcFormat4.resolved(), "Expected mc_format4 shader to resolve");
                    TestAssertions.assertTrue(mcFormat5.resolved(), "Expected mc_format5 shader to resolve");
                    TestAssertions.assertTrue(vanillaPortal.resolved(), "Expected vanilla end portal shader to resolve");

                    try (Program nexoShader = graphics.createProgram(nexoResource);
                         Program format1Shader = graphics.createProgram(mcFormat1);
                         Program format2Shader = graphics.createProgram(mcFormat2);
                         Program format4Shader = graphics.createProgram(mcFormat4);
                         Program format5Shader = graphics.createProgram(mcFormat5);
                         Program portalShader = graphics.createProgram(vanillaPortal)) {
                        nexoShader.uniform("uTint", 1.0F, 0.5F, 0.25F, 1.0F);
                        format1Shader.uniform(Shader.CHANNEL_0, endSky.location());
                        portalShader.uniform(Shader.CHANNEL_0, endSky.location());
                        portalShader.uniform(Shader.CHANNEL_1, endPortal.location());

                        graphics.bindMaterial(Material.untextured().withProgram(nexoShader));
                        graphics.fillRect(4, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withProgram(format1Shader));
                        graphics.fillRect(16, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withProgram(format2Shader));
                        graphics.fillRect(28, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withProgram(format4Shader));
                        graphics.fillRect(40, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withProgram(format5Shader));
                        graphics.fillRect(52, 4, 8, 8);
                        graphics.bindMaterial(Material.untextured().withProgram(portalShader));
                        graphics.fillRect(64, 4, 8, 8);
                    }
                    rendered.set(true);
                } catch (Throwable throwable) {
                    renderError.set(throwable);
                }
            }
        });

        Location testId = NexoTestMod.id("shader_loader");
        nexo.features().register(Feature.Type.TEST, testId, id -> SimpleTest.multiplayer(1)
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
                    test.openScreen(Objects.requireNonNull(nexo.units().create(shaderScreen)), player, "shader-test");
                    test.waitUntil(() -> rendered.get() || renderError.get() != null);
                    test.closeScreen();
                    if (renderError.get() != null) {
                        throw new AssertionError("Shader compilation/render failed", renderError.get());
                    }
                    TestAssertions.assertTrue(rendered.get(), "Expected shader screen to render all shaders");
                    test.signal("shaders_verified");
                })
                .onServer(test -> test.await("shaders_verified"))
                .build(id));
    }

    private static void verifyNexoShader(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/nexo_tint")),
                "Expected nexo_tint shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "NexoShaderLoader should resolve .vsh/.fsh pair");
        Shader source = resource.value();
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.POSITION), "Nexo vertex shader should preserve aPosition");
        TestAssertions.assertTrue(source.fragmentSource().contains("uniform vec4 uTint;"), "Nexo fragment shader should preserve custom uniforms");
        TestAssertions.assertTrue(source.data().length > 0, "Shader.data() should be non-empty");
    }

    private static void verifyFormat1(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format1"), nexo.minecraft().v1211()),
                "Expected mc_format1 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Minecraft1211ShaderLoader should resolve Format 1 .json shader");
        Shader source = resource.value();
        TestAssertions.assertTrue(source.vertexSource().contains("projection_from_position"), "Format 1 should inline #moj_import <projection.glsl>");
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.POSITION), "Format 1 should rewrite Position -> aPosition");
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.MODEL_VIEW), "Format 1 should rewrite ModelViewMat -> iModelView");
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.PROJECTION), "Format 1 should rewrite ProjMat -> iProjection");
        TestAssertions.assertTrue(source.fragmentSource().contains(Shader.CHANNEL_0), "Format 1 should rewrite Sampler0 -> iChannel0");
        TestAssertions.assertTrue(source.fragmentSource().contains("(" + Shader.TIME + " / 1200.0)"), "Format 1 should rewrite GameTime -> (iTime / 1200.0)");
        Shader.UniformDefault layersDefault = source.defaults().get("CustomLayers");
        TestAssertions.assertTrue(layersDefault instanceof Shader.Ints ints && ints.values().length == 1 && ints.values()[0] == 7,
                "Format 1 should parse CustomLayers default = 7");
        TestAssertions.assertTrue(source.samplers().contains(Shader.CHANNEL_0), "Format 1 should record iChannel0 sampler");
    }

    private static void verifyFormat2(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format2"), nexo.minecraft().v1212()),
                "Expected mc_format2 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Minecraft1211ShaderLoader should resolve Format 2 .json shader");
        Shader source = resource.value();
        TestAssertions.assertTrue(source.fragmentSource().contains("#define USE_TINT"), "Format 2 should inject flag defines");
        TestAssertions.assertTrue(source.fragmentSource().contains("#define TINT_SCALE 0.5"), "Format 2 should inject value defines");
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.MODEL_OFFSET), "Format 2 should rewrite ModelOffset -> iModelOffset");
        TestAssertions.assertTrue(source.fragmentSource().contains("mat2_rotate_z"), "Format 2 should inline #moj_import <minecraft:matrix.glsl>");
    }

    private static void verifyFormat3(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format3"), nexo.minecraft().v1215()),
                "Expected mc_format3 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Minecraft1216ShaderLoader should resolve Format 3 .vsh/.fsh pair");
        Shader source = resource.value();
        TestAssertions.assertTrue(source.vertexSource().contains("projection_from_position"), "Format 3 should inline #moj_import");
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.MODEL_OFFSET), "Format 3 should rewrite ModelOffset -> iModelOffset");
    }

    private static void verifyFormat4(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format4"), nexo.minecraft().v1216()),
                "Expected mc_format4 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Minecraft1216ShaderLoader should resolve Format 4 UBO shader");
        Shader source = resource.value();
        TestAssertions.assertTrue(!source.vertexSource().contains("std140"), "Format 4 should flatten std140 UBOs in vertex shader");
        TestAssertions.assertTrue(!source.fragmentSource().contains("std140"), "Format 4 should flatten std140 UBOs in fragment shader");
        TestAssertions.assertEquals(1, countOccurrences(source.vertexSource(), "#version"), "Format 4 should strip #version from included files");
        TestAssertions.assertEquals(1, countOccurrences(source.fragmentSource(), "uniform float " + Shader.FOG_START + ";"),
                "Format 4 should deduplicate mapped iFogStart uniform declarations");
        TestAssertions.assertTrue(source.fragmentSource().contains("uniform vec3 " + Shader.RESOLUTION + ";"),
                "Format 4 should rewrite ScreenSize declaration to iResolution");
        TestAssertions.assertTrue(source.fragmentSource().contains(Shader.RESOLUTION + ".xy"),
                "Format 4 should rewrite ScreenSize usage to iResolution.xy");
    }

    private static void verifyFormat5(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format5"), nexo.minecraft().v12111()),
                "Expected mc_format5 shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Minecraft1216ShaderLoader should resolve Format 5 #include + layout shader");
        Shader source = resource.value();
        TestAssertions.assertTrue(!source.vertexSource().contains("GL_ARB_separate_shader_objects"), "Format 5 should strip separate_shader_objects extension");
        TestAssertions.assertTrue(!source.vertexSource().contains("layout(location"), "Format 5 should strip layout(location) from vertex shader");
        TestAssertions.assertTrue(!source.fragmentSource().contains("layout(location"), "Format 5 should strip layout(location) from fragment shader");
        TestAssertions.assertTrue(source.fragmentSource().contains("in vec4 vColor;"), "Format 5 should rename mismatched fragment input fColor -> vColor");
        TestAssertions.assertTrue(!source.fragmentSource().contains("fColor"), "Format 5 should replace all fColor references with vColor");
    }

    private static void verifyVanillaEndPortal(@NotNull Nexo nexo) {
        Resource<Shader> resource = TestAssertions.assertNotNull(
                nexo.minecraft().v1211().shaders().rendertypeEndPortal(),
                "Expected vanilla rendertype_end_portal shader resource"
        );
        TestAssertions.assertTrue(resource.resolved(), "Expected vanilla rendertype_end_portal shader to resolve");
        Shader source = resource.value();
        TestAssertions.assertTrue(source.vertexSource().contains(Shader.MODEL_VIEW), "Vanilla end portal should normalize ModelViewMat");
        TestAssertions.assertTrue(source.fragmentSource().contains(Shader.CHANNEL_0), "Vanilla end portal should normalize Sampler0");
        TestAssertions.assertTrue(source.fragmentSource().contains(Shader.CHANNEL_1), "Vanilla end portal should normalize Sampler1");
        Shader.UniformDefault layers = source.defaults().get("EndPortalLayers");
        TestAssertions.assertTrue(layers instanceof Shader.Ints ints && ints.values().length == 1 && ints.values()[0] == 15,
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
