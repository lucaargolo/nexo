package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Loads Minecraft 1.15 – 1.16.5 GLSL 150 post-program {@code .json} shaders
 * ({@code DiffuseSampler}, {@code InSize}/{@code OutSize}, {@code Time}, without {@code #moj_import} or {@code defines}).
 */
public final class Minecraft115ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");
    private static final @NotNull Pattern LEGACY_SAMPLER_HINT = Pattern.compile("\\b(?:DiffuseSampler|InSize|OutSize)\\b");
    private static final @NotNull Pattern MODEL_OFFSET_PATTERN = Pattern.compile("\\bModelOffset\\b");

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @Nullable Shader load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        if (!supports(path)) {
            return null;
        }
        JsonShaderDescriptor descriptor = parseJsonDescriptor(nexo, path, data);
        if (descriptor == null) {
            return null;
        }
        String combined = descriptor.vertexRaw() + "\n" + descriptor.fragmentRaw();
        String masked = maskComments(combined);
        if (!descriptor.defines().isEmpty()
                || MOJ_IMPORT_HINT.matcher(masked).find()
                || HASH_INCLUDE_HINT.matcher(masked).find()
                || MODEL_OFFSET_PATTERN.matcher(masked).find()
                || isLegacyGlsl(descriptor.vertexRaw(), descriptor.fragmentRaw())
                || !LEGACY_SAMPLER_HINT.matcher(masked).find()) {
            return null;
        }

        String vertex = rewriteVertexAttributes(descriptor.vertexRaw());
        vertex = rewriteUniforms(vertex);
        String fragment = rewriteUniforms(descriptor.fragmentRaw());

        List<String> samplers = mergeSamplers(descriptor.samplers(), vertex, fragment);
        return new Shader(data, vertex, fragment, descriptor.defaults(), samplers);
    }

}
