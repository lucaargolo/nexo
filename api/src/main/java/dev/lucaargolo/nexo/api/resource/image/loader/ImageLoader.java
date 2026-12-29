package dev.lucaargolo.nexo.api.resource.image.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public interface ImageLoader extends ResourceLoader<Image> {

    @Override
    @NotNull Image load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
