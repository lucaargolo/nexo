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

public final class Minecraft1170ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");
    private static final @NotNull Pattern MODEL_OFFSET_PATTERN = Pattern.compile("\\bModelOffset\\b");

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 2724 && platform.dataVersion() < 4080;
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
                || MODEL_OFFSET_PATTERN.matcher(masked).find()
                || NAMESPACED_MOJ_IMPORT.matcher(masked).find()
                || HASH_INCLUDE_HINT.matcher(masked).find()) {
            return null;
        }

        String vertex = resolveIncludes(nexo, descriptor.vertexPath(), descriptor.vertexRaw(), false);
        String fragment = resolveIncludes(nexo, descriptor.fragmentPath(), descriptor.fragmentRaw(), false);

        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        List<String> samplers = mergeSamplers(descriptor.samplers(), vertex, fragment);
        return new Shader(data, vertex, fragment, descriptor.defaults(), samplers);
    }

}
