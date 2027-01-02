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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Minecraft172ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");
    private static final @NotNull Pattern ATTRIBUTE_KEYWORD = Pattern.compile("\\battribute\\b");
    private static final @NotNull Pattern VARYING_KEYWORD = Pattern.compile("\\bvarying\\b");
    private static final @NotNull Pattern GL_FRAG_COLOR = Pattern.compile("\\bgl_FragColor\\b");
    private static final @NotNull Pattern GL_FRAG_DATA_ZERO = Pattern.compile("\\bgl_FragData\\s*\\[\\s*0\\s*]");
    private static final @NotNull Pattern FRAGMENT_OUTPUT_DECL = Pattern.compile("\\bout\\b[^;{}]*\\bfragColor\\b\\s*;");
    private static final @NotNull Pattern FRAGMENT_COLOR_NAME = Pattern.compile("\\bfragColor\\b");
    private static final @NotNull Map<@NotNull String, @NotNull String> LEGACY_TEXTURE_FUNCTIONS = createLegacyTextureFunctions();

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 2225;
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @Nullable Shader load(@NotNull Nexo nexo, @NotNull MinecraftPlatform.Versioned platform, @NotNull Location path, byte @NotNull [] data) {
        if (!supports(path)) {
            return null;
        }
        JsonShaderDescriptor descriptor = parseJsonDescriptor(nexo, path, data);
        if (descriptor == null) {
            return null;
        }
        if (!descriptor.defines().isEmpty()
                || matchesCode(MOJ_IMPORT_HINT, descriptor.vertexRaw())
                || matchesCode(MOJ_IMPORT_HINT, descriptor.fragmentRaw())
                || matchesCode(HASH_INCLUDE_HINT, descriptor.vertexRaw())
                || matchesCode(HASH_INCLUDE_HINT, descriptor.fragmentRaw())
                || !isLegacyGlsl(descriptor.vertexRaw(), descriptor.fragmentRaw())) {
            return null;
        }

        String vertex = upgradeGlsl120(descriptor.vertexRaw(), true);
        String fragment = upgradeGlsl120(descriptor.fragmentRaw(), false);

        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        List<String> samplers = mergeSamplers(descriptor.samplers(), vertex, fragment);
        return new Shader(data, vertex, fragment, descriptor.defaults(), samplers);
    }

    static @NotNull String upgradeGlsl120(@NotNull String source, boolean isVertex) {
        String upgraded = rewriteLegacyVersion(source);
        upgraded = rewriteLegacyDeclarations(upgraded, isVertex);
        upgraded = replaceCodeTokens(upgraded, LEGACY_TEXTURE_FUNCTIONS);
        if (!isVertex) {
            upgraded = rewriteLegacyFragmentOutputs(upgraded);
        }
        return upgraded;
    }

    private static @NotNull String rewriteLegacyVersion(@NotNull String source) {
        String masked = maskCode(source);
        Matcher matcher = VERSION_DIRECTIVE.matcher(masked);
        if (matcher.find()) {
            return source.substring(0, matcher.start()) + "#version 150" + source.substring(matcher.end());
        }
        return "#version 150\n" + source;
    }

    private static @NotNull String rewriteLegacyDeclarations(@NotNull String source, boolean isVertex) {
        String rewritten = replaceCode(source, ATTRIBUTE_KEYWORD, matcher -> "in");
        String varyingKeyword = isVertex ? "out" : "in";
        return replaceCode(rewritten, VARYING_KEYWORD, matcher -> varyingKeyword);
    }

    private static @NotNull String rewriteLegacyFragmentOutputs(@NotNull String source) {
        String masked = maskCode(source);
        boolean usesLegacyOutput = GL_FRAG_COLOR.matcher(masked).find() || GL_FRAG_DATA_ZERO.matcher(masked).find();
        if (!usesLegacyOutput) {
            return source;
        }
        boolean declaresOut = FRAGMENT_OUTPUT_DECL.matcher(masked).find();
        String target = !declaresOut && FRAGMENT_COLOR_NAME.matcher(masked).find() ? "nexoFragColor" : "fragColor";
        String result = replaceCode(source, GL_FRAG_DATA_ZERO, matcher -> target);
        result = replaceCode(result, GL_FRAG_COLOR, matcher -> target);
        if (!declaresOut) {
            result = insertAfterVersion(result, "out vec4 " + target + ";");
        }
        return result;
    }

    private static @NotNull Map<@NotNull String, @NotNull String> createLegacyTextureFunctions() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("texture2DProjLod", "textureProjLod");
        map.put("texture2DProjGrad", "textureProjGrad");
        map.put("texture2DProj", "textureProj");
        map.put("texture2DLod", "textureLod");
        map.put("texture2DGrad", "textureGrad");
        map.put("texture2D", "texture");
        return Map.copyOf(map);
    }

}
