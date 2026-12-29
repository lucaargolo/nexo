package dev.lucaargolo.nexo.api.resource.language;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class LanguageResource extends Resource<Language> {

    @ApiStatus.Internal
    public LanguageResource(@NotNull Location location, @NotNull Language language) {
        super(location, language);
    }

    @ApiStatus.Internal
    public LanguageResource(@NotNull Location location, @NotNull Supplier<@Nullable Language> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<LanguageResource, Language> type() {
        return Type.LANGUAGE;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return language().data();
    }

    public final @NotNull Language language() {
        return value();
    }

}
