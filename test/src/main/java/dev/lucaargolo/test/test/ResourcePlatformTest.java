package dev.lucaargolo.test.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.test.SimpleTest;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.resource.shader.loader.Minecraft1170ShaderLoader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.test.NexoTestMod;
import dev.lucaargolo.test.util.TestAssertions;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;

public final class ResourcePlatformTest {

    private ResourcePlatformTest() {}

    public static void register(@NotNull Nexo nexo, @NotNull Feature.Identity<? extends ItemCategoryBase> category) {
        nexo.features().register(Feature.Type.TEST, NexoTestMod.id("resource_platform"), id -> SimpleTest.server()
                .onServer(test -> {
                    verifyModel(nexo);
                    verifyLanguage(nexo);
                    verifyShader(nexo);
                    verifyColors(nexo);
                })
                .build(id));
    }

    private static void verifyModel(@NotNull Nexo nexo) {
        Location modelPath = NexoTestMod.id("models/block_custom.json");
        Resource<Model> noPlatform = TestAssertions.assertNotNull(nexo.resources().get(Resource.Type.MODEL, modelPath), "No-platform model resource must be returned");
        TestAssertions.assertFalse(noPlatform.resolved(), "No-platform model resource must not use a versioned loader");
        Resource<Model> rootPlatform = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.MODEL, modelPath, nexo.minecraft()),
                "Root-platform model resource must be returned"
        );
        TestAssertions.assertFalse(rootPlatform.resolved(), "Root platform must not select a versioned loader");
        Resource<Model> explicitRuntime = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.MODEL, modelPath, nexo.minecraft().v1211()),
                "Explicit versioned model resource must be returned"
        );
        TestAssertions.assertTrue(explicitRuntime.resolved(), "Explicit versioned model resource must resolve");
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.MODEL, modelPath) == null, "No-platform model load must not use a versioned loader");
        TestAssertions.assertNotNull(nexo.resources().load(Resource.Type.MODEL, modelPath, nexo.minecraft().v1211()), "Explicit 1.21.1 model load must resolve");

        byte[] modernModel = """
                {"textures":{"all":"minecraft:block/stone"},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                """.getBytes(StandardCharsets.UTF_8);
        Location dataPath = NexoTestMod.id("models/runtime_isolation.json");
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.MODEL, dataPath, Resource.Options.of(modernModel)) == null,
                "No-platform model data load must not use a versioned loader");
        TestAssertions.assertNotNull(nexo.resources().load(Resource.Type.MODEL, dataPath, Resource.Options.of(modernModel).platform(nexo.minecraft().v1211())),
                "Explicit 1.21.1 model data load must use the 1.21.1 loader");

        byte[] legacyHandModel = """
                {"textures":{"all":"minecraft:block/stone"},"display":{"thirdperson":{"scale":[1,1,1]}},"elements":[{"from":[0,0,0],"to":[16,16,16],"faces":{"up":{"texture":"#all"}}}]}
                """.getBytes(StandardCharsets.UTF_8);
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.MODEL, dataPath, Resource.Options.of(legacyHandModel).platform(nexo.minecraft().v1211())) == null,
                "Explicit 1.21.1 must reject legacy-only hand display models");
        TestAssertions.assertNotNull(nexo.resources().load(Resource.Type.MODEL, dataPath, Resource.Options.of(legacyHandModel).platform(nexo.minecraft().v188())),
                "Explicit 1.8.8 must select the legacy model loader");
    }

    private static void verifyLanguage(@NotNull Nexo nexo) {
        Location jsonPath = NexoTestMod.id("lang/en_us.json");
        Resource<Language> noPlatform = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.LANGUAGE, jsonPath),
                "No-platform language resource must be returned"
        );
        TestAssertions.assertTrue(noPlatform.resolved(), "No-platform JSON language must resolve through the standalone loader");
        Language direct = TestAssertions.assertNotNull(nexo.resources().load(Resource.Type.LANGUAGE, jsonPath), "No-platform language load must resolve JSON language");
        TestAssertions.assertEquals("Hello", direct.translate("test.platform"), "JSON language entry must be parsed");

        Location legacyPath = NexoTestMod.id("lang/en_us.lang");
        byte[] legacyData = "test.platform=Legacy\n".getBytes(StandardCharsets.UTF_8);
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.LANGUAGE, legacyPath, Resource.Options.of(legacyData)) == null,
                "No-platform language load must not select the legacy .lang loader");
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.LANGUAGE, legacyPath, Resource.Options.of(legacyData).platform(nexo.minecraft().v1211())) == null,
                "Explicit 1.21.1 must not select the legacy .lang loader");
        Language legacy = TestAssertions.assertNotNull(
                nexo.resources().load(Resource.Type.LANGUAGE, legacyPath, Resource.Options.of(legacyData).platform(nexo.minecraft().v1122())),
                "Explicit 1.12.2 must select the legacy .lang loader"
        );
        TestAssertions.assertEquals("Legacy", legacy.translate("test.platform"), "Legacy language entry must be parsed");
    }

    private static void verifyShader(@NotNull Nexo nexo) {
        Location shaderPath = NexoTestMod.id("shaders/mc_format1");
        Resource<Shader> noPlatform = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, shaderPath),
                "No-platform shader resource must be returned"
        );
        TestAssertions.assertFalse(noPlatform.resolved(), "No-platform JSON shader must not use a versioned loader");
        Resource<Shader> rootPlatform = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, shaderPath, nexo.minecraft()),
                "Root-platform shader resource must be returned"
        );
        TestAssertions.assertFalse(rootPlatform.resolved(), "Root platform must not select a versioned loader");
        Resource<Shader> explicitRuntime = TestAssertions.assertNotNull(
                nexo.resources().get(Resource.Type.SHADER, shaderPath, nexo.minecraft().v1211()),
                "Explicit versioned shader resource must be returned"
        );
        TestAssertions.assertTrue(explicitRuntime.resolved(), "Explicit versioned JSON shader must resolve");
        TestAssertions.assertTrue(explicitRuntime.value().vertexSource().contains(Shader.MODEL_VIEW),
                "Explicit versioned shader must be parsed by the 1.21.1 JSON shader loader, not the standalone fallback");
        TestAssertions.assertTrue(nexo.resources().load(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format1.json")) == null,
                "No-platform shader load must not use a versioned loader");
        Shader direct = TestAssertions.assertNotNull(
                nexo.resources().load(Resource.Type.SHADER, NexoTestMod.id("shaders/mc_format1.json"), nexo.minecraft().v1211()),
                "Explicit versioned shader load must resolve JSON shaders"
        );
        TestAssertions.assertTrue(direct.vertexSource().contains(Shader.MODEL_VIEW),
                "Explicit versioned shader load must use " + Minecraft1170ShaderLoader.class.getSimpleName());
    }

    private static void verifyColors(@NotNull Nexo nexo) {
        var v100 = nexo.minecraft().v100().colors();
        var v1122 = nexo.minecraft().v1122().colors();
        var v1211 = nexo.minecraft().v1211().colors();

        Color redText = TestAssertions.assertNotNull(v100.redText(), "v100 redText must resolve");
        TestAssertions.assertEquals(Color.ofRgb(0xFF5555), redText, "redText must match Minecraft red chat color");
        TestAssertions.assertEquals(redText, v1211.redText(), "v100 and v1211 redText must match");

        Color lightGrayDye = TestAssertions.assertNotNull(v1211.lightGrayDye(), "v1211 lightGrayDye must resolve");
        TestAssertions.assertEquals(lightGrayDye, v100.silverDye(), "v100 silverDye must alias to lightGrayDye");
        TestAssertions.assertEquals(lightGrayDye, v1122.silverDye(), "v1122 silverDye must alias to lightGrayDye");

        TestAssertions.assertNotNull(v1211.whiteDye(), "v1211 whiteDye must resolve");
        TestAssertions.assertNotNull(v1211.redFirework(), "v1211 redFirework must resolve");
        TestAssertions.assertNotNull(v1211.redSign(), "v1211 redSign must resolve");
        TestAssertions.assertNotNull(v1211.grassMap(), "v1211 grassMap must resolve");
        TestAssertions.assertNotNull(v1211.colorRedMap(), "v1211 colorRedMap must resolve");
        TestAssertions.assertNotNull(v1211.deepslateMap(), "v1211 deepslateMap must resolve");
        TestAssertions.assertEquals(v1211.grassMap(), v100.grassColorMap(), "v100 grassColorMap must alias to grassMap");
    }

}
