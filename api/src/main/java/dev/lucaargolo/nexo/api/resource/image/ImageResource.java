package dev.lucaargolo.nexo.api.resource.image;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ImageResource extends Resource<Image> {

    @ApiStatus.Internal
    public ImageResource(@NotNull Location location, @NotNull Image image) {
        super(location, image);
    }

    @ApiStatus.Internal
    public ImageResource(@NotNull Location location, @NotNull Supplier<@Nullable Image> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<ImageResource, Image> type() {
        return Type.IMAGE;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return image().data();
    }

    public final @NotNull Image image() {
        return value();
    }

}
