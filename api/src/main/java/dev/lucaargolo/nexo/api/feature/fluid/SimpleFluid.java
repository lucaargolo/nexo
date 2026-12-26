package dev.lucaargolo.nexo.api.feature.fluid;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SimpleFluid extends FluidBase {

    private final @NotNull Location sprite;
    private final int color;

    public SimpleFluid(@NotNull Location sprite, int color) {
        this.sprite = sprite;
        this.color = color;
    }

    @Override
    public @NotNull Location sprite() {
        return this.sprite;
    }

    @Override
    public int color(@NotNull FluidUnit unit) {
        return this.color;
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return List.of();
    }
}
