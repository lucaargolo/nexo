package dev.lucaargolo.nexo.api.resource.audio.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.audio.Audio;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public interface AudioLoader extends ResourceLoader<Audio> {

    @Override
    @NotNull Audio load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
