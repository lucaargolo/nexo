package dev.lucaargolo.nexo.api.resource.shader;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ShaderResource extends Resource<ShaderResource> {

    protected @Nullable Shader shader;

    private final @NotNull Supplier<@Nullable Shader> supplier;

    @ApiStatus.Internal
    public ShaderResource(@NotNull Location location, @NotNull Supplier<@Nullable Shader> supplier) {
        super(location);
        this.supplier = Objects.requireNonNull(supplier, "supplier");
    }

    public final @NotNull Shader shader() {
        if (shader == null) {
            shader = Objects.requireNonNull(supplier.get());
        }
        return shader;
    }

    @Override
    public final @NotNull Type<ShaderResource> type() {
        return Type.SHADER;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return shader().data();
    }

    public static @NotNull ShaderResource of(@NotNull Location location, @NotNull Shader shader) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(shader, "shader");
        return new ShaderResource(location, () -> shader) {
            @Override
            public boolean resolved() {
                return true;
            }
        };
    }

}
