package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.shader.ShaderSource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface ShaderLoader {

    boolean supports(@NotNull Location path);

    default @NotNull List<@NotNull String> extensions() {
        return List.of();
    }

    default @NotNull List<@NotNull Location> resolve(@NotNull Location path) {
        if (supports(path)) {
            return List.of(path);
        }

        int slash = path.path().lastIndexOf('/');
        if (path.path().indexOf('.', slash + 1) >= 0) {
            return List.of();
        }
        return extensions().stream().map(path::withPathSuffix).toList();
    }

    @Nullable ShaderSource load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
