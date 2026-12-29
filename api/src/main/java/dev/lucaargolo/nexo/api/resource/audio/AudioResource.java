package dev.lucaargolo.nexo.api.resource.audio;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class AudioResource extends Resource<AudioResource> {

    protected @Nullable Audio audio;

    private final @NotNull Supplier<@Nullable Audio> supplier;

    @ApiStatus.Internal
    public AudioResource(@NotNull Location location, @NotNull Supplier<@Nullable Audio> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull Audio audio() {
        if (audio == null) {
            audio = Objects.requireNonNull(supplier.get());
        }
        return audio;
    }

    @Override
    public final @NotNull Type<AudioResource> type() {
        return Type.AUDIO;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return audio().data();
    }

}
