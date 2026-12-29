package dev.lucaargolo.nexo.api.resource.shader.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ShaderLoader extends ResourceLoader<Shader> {

    @Override
    @Nullable Shader load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
