package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class Minecraft12111ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".vsh", ".fsh");

    @Override
    public boolean supports(@NotNull Location path) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        return lower.endsWith(".vsh") || lower.endsWith(".fsh");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4671 && platform.dataVersion() < 5136;
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @Nullable Shader load(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location path, byte @NotNull [] data) {
        StagePair pair = loadStagePair(nexo, path, data, List.of("shaders/core/screenquad.vsh", "shaders/core/blit_screen.vsh"));
        if (pair == null) {
            return null;
        }
        String combined = pair.vertexRaw() + "\n" + pair.fragmentRaw();
        if (isFullscreenTriangle(pair, combined)) {
            return null;
        }

        String vertex = resolveIncludes(nexo, pair.vertexPath(), pair.vertexRaw(), true);
        String fragment = resolveIncludes(nexo, pair.fragmentPath(), pair.fragmentRaw(), true);

        vertex = stripSeparateShaderExtension(vertex);
        fragment = stripSeparateShaderExtension(fragment);
        vertex = replaceCodeTokens(vertex, VULKAN_BUILTIN_REWRITES);
        fragment = replaceCodeTokens(fragment, VULKAN_BUILTIN_REWRITES);

        vertex = flattenUbos(vertex);
        fragment = flattenUbos(fragment);

        Map<Integer, String> vertexOutputs = new LinkedHashMap<>();
        vertex = normalizeLocations(vertex, true, vertexOutputs, Map.of());
        Map<Integer, String> fragmentInputs = new LinkedHashMap<>();
        fragment = normalizeLocations(fragment, false, fragmentInputs, vertexOutputs);

        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        List<String> samplers = mergeSamplers(List.of(), vertex, fragment);
        return new Shader(data, vertex, fragment, Map.of(), samplers);
    }

    private static boolean isFullscreenTriangle(@NotNull StagePair pair, @NotNull String combined) {
        if (pair.vertexPath().path().contains("screentriangle") || pair.fragmentPath().path().contains("screentriangle")) {
            return true;
        }
        return matchesCode(FULLSCREEN_TRIANGLE_HINT, combined);
    }

}
