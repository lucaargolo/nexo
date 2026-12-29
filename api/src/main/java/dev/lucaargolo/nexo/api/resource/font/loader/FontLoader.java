package dev.lucaargolo.nexo.api.resource.font.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public interface FontLoader extends ResourceLoader<Font> {

    @Override
    @NotNull Font load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
