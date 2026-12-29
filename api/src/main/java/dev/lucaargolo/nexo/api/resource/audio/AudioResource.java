package dev.lucaargolo.nexo.api.resource.audio;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class AudioResource extends Resource<Audio> {

    @ApiStatus.Internal
    public AudioResource(@NotNull Location location, @NotNull Audio audio) {
        super(location, audio);
    }

    @ApiStatus.Internal
    public AudioResource(@NotNull Location location, @NotNull Supplier<@Nullable Audio> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<AudioResource, Audio> type() {
        return Type.AUDIO;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return audio().data();
    }

    public final @NotNull Audio audio() {
        return value();
    }

}
