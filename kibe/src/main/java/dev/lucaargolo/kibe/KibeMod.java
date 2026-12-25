package dev.lucaargolo.kibe;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public class KibeMod {

    public static final String MOD_ID = "kibe";

    public KibeMod(@NotNull Nexo nexo) {
    }

    public static @NotNull Location id(@NotNull String path) {
        return Location.of(MOD_ID, path);
    }

}
