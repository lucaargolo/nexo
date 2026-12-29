package dev.lucaargolo.nexo.api.resource.model;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ModelResource extends Resource<Model> {

    @ApiStatus.Internal
    public ModelResource(@NotNull Location location, @NotNull Model model) {
        super(location, model);
    }

    @ApiStatus.Internal
    public ModelResource(@NotNull Location location, @NotNull Supplier<@Nullable Model> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<ModelResource, Model> type() {
        return Type.MODEL;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return model().data();
    }

    public final @NotNull Model model() {
        return value();
    }

}
