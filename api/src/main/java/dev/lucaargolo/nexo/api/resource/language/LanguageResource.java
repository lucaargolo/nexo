package dev.lucaargolo.nexo.api.resource.language;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class LanguageResource extends Resource<LanguageResource> {

    protected @Nullable Language language;

    private final @NotNull Supplier<@Nullable Language> supplier;

    @ApiStatus.Internal
    public LanguageResource(@NotNull Location location, @NotNull Supplier<@Nullable Language> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull Language language() {
        if (language == null) {
            language = Objects.requireNonNull(supplier.get());
        }
        return language;
    }

    @Override
    public final @NotNull Type<LanguageResource> type() {
        return Type.LANGUAGE;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return language().data();
    }

}
