package dev.lucaargolo.nexo.api.resource.language.loader;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.resource.ResourceLoader;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public interface LanguageLoader extends ResourceLoader<Language> {

    @Override
    @NotNull Language load(@NotNull Nexo nexo, @NotNull Location path, byte @NotNull [] data) throws Exception;

}
