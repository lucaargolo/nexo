package dev.lucaargolo.nexo.api;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.Serial;

public class NexoException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public NexoException(@NotNull String message) {
        super(message);
    }

    public NexoException(@NotNull String message, @Nullable Throwable cause) {
        super(message, cause);
    }

    public NexoException(@Nullable Throwable cause) {
        super(cause != null ? cause.getMessage() : null, cause);
    }
}
