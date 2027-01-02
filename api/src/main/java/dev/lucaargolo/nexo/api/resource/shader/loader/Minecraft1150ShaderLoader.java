package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public final class Minecraft1150ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");
    private static final @NotNull Pattern LEGACY_SAMPLER_HINT = Pattern.compile("\\b(?:DiffuseSampler|InSize|OutSize)\\b");
    private static final @NotNull Pattern MODEL_OFFSET_PATTERN = Pattern.compile("\\bModelOffset\\b");

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 2225 && platform.dataVersion() < 2724;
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
        String combined = descriptor.vertexRaw() + "\n" + descriptor.fragmentRaw();
        String masked = maskComments(combined);
        if (!descriptor.defines().isEmpty()
                || MOJ_IMPORT_HINT.matcher(masked).find()
                || HASH_INCLUDE_HINT.matcher(masked).find()
                || MODEL_OFFSET_PATTERN.matcher(masked).find()
                || !LEGACY_SAMPLER_HINT.matcher(masked).find()) {
            return null;
        }

        String vertex = descriptor.vertexRaw();
        String fragment = descriptor.fragmentRaw();
        if (isLegacyGlsl(vertex, fragment)) {
            vertex = Minecraft172ShaderLoader.upgradeGlsl120(vertex, true);
            fragment = Minecraft172ShaderLoader.upgradeGlsl120(fragment, false);
        }
        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        List<String> samplers = mergeSamplers(descriptor.samplers(), vertex, fragment);
        return new Shader(data, vertex, fragment, descriptor.defaults(), samplers);
    }

}
