package dev.lucaargolo.nexo.api.feature.test;

import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class SimpleTest extends TestBase {

    private SimpleTest(
            @NotNull Identity<?> identity,
            @NotNull Supplier<Role> role,
            @NotNull Phase phase,
            boolean server,
            int clients,
            boolean freshProcess,
            int width,
            int height,
            @NotNull Duration timeout,
            @Nullable Consumer<@NotNull TestUnit> loadAction,
            @Nullable Consumer<@NotNull TestUnit> serverAction,
            @NotNull Map<@NotNull Integer, @NotNull Consumer<@NotNull TestUnit>> clientActions
    ) {
        super(identity, role, phase, server, clients, freshProcess, width, height, timeout, loadAction, serverAction, clientActions);
    }

    public static @NotNull Builder loading() {
        return new Builder(Phase.LOADING, false, 1, false);
    }

    public static @NotNull Builder server() {
        return new Builder(Phase.WORLD, true, 0, false);
    }

    public static @NotNull Builder client() {
        return new Builder(Phase.WORLD, false, 1, false);
    }

    public static @NotNull Builder screen() {
        return new Builder(Phase.SCREEN, false, 1, false);
    }

    public static @NotNull Builder multiplayer(int clients) {
        if (clients < 1) {
            throw new IllegalArgumentException("Multiplayer test requires at least 1 client: " + clients);
        }
        return new Builder(Phase.WORLD, true, clients, false);
    }

    public static final class Builder {

        private @NotNull Supplier<Role> role = () -> null;
        private @NotNull Phase phase;
        private boolean server;
        private int clients;
        private boolean freshProcess;
        private int width = DEFAULT_WIDTH;
        private int height = DEFAULT_HEIGHT;
        private @NotNull Duration timeout = DEFAULT_TIMEOUT;
        private @Nullable Consumer<@NotNull TestUnit> loadAction;
        private @Nullable Consumer<@NotNull TestUnit> serverAction;
        private final @NotNull Map<@NotNull Integer, @NotNull Consumer<@NotNull TestUnit>> clientActions = new LinkedHashMap<>();

        private Builder(@NotNull Phase phase, boolean server, int clients, boolean freshProcess) {
            this.phase = phase;
            this.server = server;
            this.clients = clients;
            this.freshProcess = freshProcess;
        }

        public @NotNull Builder role(@NotNull Supplier<Role> role) {
            this.role = Objects.requireNonNull(role, "role");
            return this;
        }

        public @NotNull Builder phase(@NotNull Phase phase) {
            this.phase = Objects.requireNonNull(phase, "phase");
            return this;
        }

        public @NotNull Builder server(boolean server) {
            this.server = server;
            return this;
        }

        public @NotNull Builder clients(int clients) {
            if (clients < 0) {
                throw new IllegalArgumentException("Client count cannot be negative: " + clients);
            }
            this.clients = clients;
            return this;
        }

        public @NotNull Builder freshProcess(boolean freshProcess) {
            this.freshProcess = freshProcess;
            return this;
        }

        public @NotNull Builder timeout(@NotNull Duration timeout) {
            Objects.requireNonNull(timeout, "timeout");
            if (timeout.isNegative() || timeout.isZero()) {
                throw new IllegalArgumentException("Timeout must be positive: " + timeout);
            }
            this.timeout = timeout;
            return this;
        }

        public @NotNull Builder resolution(int width, int height) {
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Resolution must be positive: " + width + "x" + height);
            }
            this.width = width;
            this.height = height;
            return this;
        }

        public @NotNull Builder onLoad(@NotNull Consumer<@NotNull TestUnit> action) {
            this.loadAction = Objects.requireNonNull(action, "action");
            return this;
        }

        public @NotNull Builder onServer(@NotNull Consumer<@NotNull TestUnit> action) {
            this.serverAction = Objects.requireNonNull(action, "action");
            this.server = true;
            return this;
        }

        public @NotNull Builder onClient(@NotNull Consumer<@NotNull TestUnit> action) {
            return onClient(0, action);
        }

        public @NotNull Builder onClient(int index, @NotNull Consumer<@NotNull TestUnit> action) {
            if (index < 0) {
                throw new IllegalArgumentException("Client index cannot be negative: " + index);
            }
            this.clientActions.put(index, Objects.requireNonNull(action, "action"));
            if (index + 1 > this.clients) {
                this.clients = index + 1;
            }
            return this;
        }

        public @NotNull SimpleTest build(@NotNull Identity<?> identity) {
            if (!server && clients == 0) {
                throw new IllegalStateException("Test must require a server, at least one client, or both");
            }
            if (phase == Phase.LOADING) {
                if (loadAction == null) {
                    throw new IllegalStateException("LOADING test must define an onLoad action");
                }
            } else {
                if (serverAction == null && clientActions.isEmpty()) {
                    throw new IllegalStateException("Test must define at least one onServer or onClient action");
                }
            }
            return new SimpleTest(identity, role, phase, server, clients, freshProcess, width, height, timeout, loadAction, serverAction, clientActions);
        }

    }

}
