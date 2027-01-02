package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class NexoShaderLoader implements ResourceLoader.Standalone<Shader> {

    private static final @NotNull List<@NotNull String> EXTENSIONS = List.of(".vsh");

    @Override
    public boolean supports(@NotNull Location path) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        return lower.endsWith(".vsh") || lower.endsWith(".fsh");
    }

    @Override
    public @NotNull List<@NotNull String> extensions() {
        return EXTENSIONS;
    }

    @Override
    public @Nullable Shader load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) {
        String lower = path.path().toLowerCase(Locale.ROOT);
        boolean isVertex = lower.endsWith(".vsh");
        boolean isFragment = lower.endsWith(".fsh");
        if (!isVertex && !isFragment) {
            return null;
        }

        Location base = path.withoutExtension();
        Location siblingPath = base.withPathSuffix(isVertex ? ".fsh" : ".vsh");
        byte[] siblingData = nexo.resources().read(siblingPath);
        if (siblingData == null) {
            throw new IllegalArgumentException("Missing sibling shader stage " + siblingPath + " for " + path);
        }

        String primary = new String(data, StandardCharsets.UTF_8);
        String sibling = new String(siblingData, StandardCharsets.UTF_8);
        String vertexSource = isVertex ? primary : sibling;
        String fragmentSource = isVertex ? sibling : primary;
        return new Shader(data, vertexSource, fragmentSource, Map.of(), List.of());
    }

}
