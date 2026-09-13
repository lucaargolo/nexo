package dev.lucaargolo.nexo.api.feature.fluid;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SimpleFluid extends FluidBase {

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }

}
