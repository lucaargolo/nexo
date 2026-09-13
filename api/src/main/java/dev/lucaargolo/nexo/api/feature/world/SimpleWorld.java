package dev.lucaargolo.nexo.api.feature.world;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SimpleWorld extends WorldBase {

    public SimpleWorld() {

    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

}
