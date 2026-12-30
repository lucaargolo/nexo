package dev.lucaargolo.nexo.api.feature.fluid;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SimpleFluid extends FluidBase {

    private final @NotNull Location sprite;
    private final @NotNull Color color;

    public SimpleFluid(@NotNull Identity<?> identity, @NotNull Location sprite, @NotNull Color color) {
        super(identity);
        this.sprite = sprite;
        this.color = color;
    }

    @Override
    public @NotNull Location sprite() {
        return this.sprite;
    }

    @Override
    public @NotNull Color color(@NotNull FluidUnit unit) {
        return this.color;
    }

    @Override
    public @NotNull List<@NotNull Identity<? extends DataBase<?>>> initialData() {
        return List.of();
    }
}
