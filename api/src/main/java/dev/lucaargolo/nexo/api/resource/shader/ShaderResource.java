package dev.lucaargolo.nexo.api.resource.shader;

import dev.lucaargolo.nexo.api.render.shader.ShaderSource;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ShaderResource extends Resource<ShaderResource> {

    protected @Nullable ShaderSource source;

    private final @NotNull Supplier<ShaderSource> supplier;

    @ApiStatus.Internal
    public ShaderResource(@NotNull Location location, @NotNull Supplier<ShaderSource> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull ShaderSource source() {
        if (source == null) {
            source = Objects.requireNonNull(supplier.get());
        }
        return source;
    }

    @Override
    public final @NotNull Type<ShaderResource> type() {
        return Type.SHADER;
    }

    @Override
    public byte @Nullable [] data() {
        return this.source().data();
    }

    public static @NotNull ShaderResource of(@NotNull Location location, @NotNull ShaderSource source) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(source, "source");
        return new ShaderResource(location, () -> source) {
            @Override
            public boolean resolved() {
                return true;
            }
        };
    }

}
