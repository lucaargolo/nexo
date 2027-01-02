package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

public final class Minecraft1212ShaderLoader extends MinecraftShaderLoader {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".json");

    @Override
    public boolean supports(@NotNull Location path) {
        return path.path().toLowerCase(Locale.ROOT).endsWith(".json");
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4080 && platform.dataVersion() < 4325;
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

        String vertex = injectDefines(descriptor.vertexRaw(), descriptor.defines());
        String fragment = injectDefines(descriptor.fragmentRaw(), descriptor.defines());

        vertex = resolveIncludes(nexo, descriptor.vertexPath(), vertex, false);
        fragment = resolveIncludes(nexo, descriptor.fragmentPath(), fragment, false);

        vertex = rewriteVertexAttributes(vertex);
        vertex = rewriteUniforms(vertex);
        fragment = rewriteUniforms(fragment);

        List<String> samplers = mergeSamplers(descriptor.samplers(), vertex, fragment);
        return new Shader(data, vertex, fragment, descriptor.defaults(), samplers);
    }

}
