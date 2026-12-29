package dev.lucaargolo.nexo.api.resource.font;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class FontResource extends Resource<Font> {

    @ApiStatus.Internal
    public FontResource(@NotNull Location location, @NotNull Font font) {
        super(location, font);
    }

    @ApiStatus.Internal
    public FontResource(@NotNull Location location, @NotNull Supplier<@Nullable Font> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<FontResource, Font> type() {
        return Type.FONT;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return font().data();
    }

    public final @NotNull Font font() {
        return value();
    }

}
