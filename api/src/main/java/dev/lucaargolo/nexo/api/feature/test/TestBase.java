package dev.lucaargolo.nexo.api.feature.test;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public abstract class TestBase extends Feature<TestBase, TestUnit> {

    public static final int DEFAULT_WIDTH = 854;
    public static final int DEFAULT_HEIGHT = 480;
    public static final @NotNull Duration DEFAULT_TIMEOUT = Duration.ofSeconds(60);

    private final @NotNull Phase phase;
    private final boolean server;
    private final int clients;
    private final boolean freshProcess;
    private final int width;
    private final int height;
    private final @NotNull Duration timeout;
    private final @Nullable Consumer<@NotNull TestUnit> loadAction;
    private final @Nullable Consumer<@NotNull TestUnit> serverAction;
    private final @NotNull Map<@NotNull Integer, @NotNull Consumer<@NotNull TestUnit>> clientActions;

    protected TestBase(
            @NotNull Feature.Identity<?> identity,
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
        super(identity, role);
        this.phase = Objects.requireNonNull(phase, "phase");
        this.server = server;
        this.clients = clients;
        this.freshProcess = freshProcess;
        this.width = width;
        this.height = height;
        this.timeout = Objects.requireNonNull(timeout, "timeout");
        this.loadAction = loadAction;
        this.serverAction = serverAction;
        this.clientActions = Collections.unmodifiableMap(new LinkedHashMap<>(clientActions));
    }

    protected TestBase(
            @NotNull Feature.Identity<?> identity,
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
        this(identity, () -> null, phase, server, clients, freshProcess, width, height, timeout, loadAction, serverAction, clientActions);
    }

    public @NotNull Phase phase() {
        return phase;
    }

    public int clients() {
        return clients;
    }

    public boolean freshProcess() {
        return freshProcess;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    public @NotNull Duration timeout() {
        return timeout;
    }

    public @Nullable Consumer<@NotNull TestUnit> loadAction() {
        return loadAction;
    }

    public @Nullable Consumer<@NotNull TestUnit> serverAction() {
        return serverAction;
    }

    public @NotNull Map<@NotNull Integer, @NotNull Consumer<@NotNull TestUnit>> clientActions() {
        return clientActions;
    }

    @Override
    public final @NotNull Type<TestBase, TestUnit> type() {
        return Type.TEST;
    }

    public boolean hasServer() {
        return server;
    }

    public @Nullable Consumer<@NotNull TestUnit> clientAction(int index) {
        return clientActions.get(index);
    }

    public enum Phase {
        LOADING,
        WORLD,
        SCREEN
    }

}
