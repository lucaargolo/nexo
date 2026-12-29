package dev.lucaargolo.nexo.api.resource.shader;

import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

@ApiStatus.NonExtendable
public abstract class ShaderResource extends Resource<Shader> {

    @ApiStatus.Internal
    public ShaderResource(@NotNull Location location, @NotNull Shader shader) {
        super(location, shader);
    }

    @ApiStatus.Internal
    public ShaderResource(@NotNull Location location, @NotNull Supplier<@Nullable Shader> supplier) {
        super(location, supplier);
    }

    @Override
    public final @NotNull Type<ShaderResource, Shader> type() {
        return Type.SHADER;
    }

    @Override
    public byte @Nullable [] data() {
        if (!resolved()) {
            return null;
        }
        return shader().data();
    }

    public final @NotNull Shader shader() {
        return value();
    }

}
