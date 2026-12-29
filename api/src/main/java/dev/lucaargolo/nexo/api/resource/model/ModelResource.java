package dev.lucaargolo.nexo.api.resource.model;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ModelResource extends Resource<ModelResource> {

    protected @Nullable Model model;

    private final @NotNull Supplier<@Nullable Model> supplier;

    @ApiStatus.Internal
    public ModelResource(@NotNull Location location, @NotNull Supplier<@Nullable Model> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull Model model() {
        if (model == null) {
            model = Objects.requireNonNull(supplier.get());
        }
        return model;
    }

    @Override
    public final @NotNull Type<ModelResource> type() {
        return Type.MODEL;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return model().data();
    }

}
