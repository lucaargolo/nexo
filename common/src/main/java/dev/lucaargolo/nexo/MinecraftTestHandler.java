package dev.lucaargolo.nexo;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.Window;
import dev.lucaargolo.nexo.api.NexoException;
import dev.lucaargolo.nexo.api.feature.test.TestBase;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.unit.test.MinecraftTestUnit;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.WorldDataConfiguration;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.WorldDimensions;
import net.minecraft.world.level.levelgen.WorldOptions;
import net.minecraft.world.level.levelgen.flat.FlatLevelGeneratorSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.management.ManagementFactory;
import java.net.ServerSocket;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public abstract class MinecraftTestHandler {

    private static final String IPC_PREFIX = "@@NEXO_TEST_IPC@@";
    private static final Gson GSON = new Gson();
    private static final PrintStream RAW_STDOUT = new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8);
    private static final InputStream RAW_STDIN = System.in;
    private static final Object STDOUT_LOCK = new Object();
    private static final BlockPos SPAWN_POS = new BlockPos(0, 64, 0);
    private static final long FIXED_TIME = 6000L;

    public static final String PROPERTY = "nexo.test";
    public static final String ROLE_PROPERTY = "nexo.test.role";
    public static final String TARGET_PROPERTY = "nexo.test.target";
    public static final String LOAD_TARGETS_PROPERTY = "nexo.test.loadTargets";
    public static final String CLIENT_INDEX_PROPERTY = "nexo.test.clientIndex";
    public static final String SERVER_PORT_PROPERTY = "nexo.test.serverPort";
    public static final String WIDTH_PROPERTY = "nexo.test.width";
    public static final String HEIGHT_PROPERTY = "nexo.test.height";

    protected final @NotNull NexoMinecraft nexo;

    private final @NotNull Map<Location, TestBase> tests = new LinkedHashMap<>();
    private final @NotNull Map<String, CompletableFuture<Void>> signalWaiters = new ConcurrentHashMap<>();
    private final @NotNull Set<String> receivedSignals = ConcurrentHashMap.newKeySet();
    private final @NotNull AtomicLong clientTicks = new AtomicLong();
    private final @NotNull AtomicBoolean workerConnected = new AtomicBoolean();
    private final @NotNull AtomicBoolean stdinStarted = new AtomicBoolean();
    private final @NotNull CompletableFuture<Void> orchestratorClientReady = new CompletableFuture<>();

    private final @NotNull ExecutorService workerExecutor = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "nexo-test-worker");
        thread.setDaemon(true);
        return thread;
    });

    private volatile @Nullable MinecraftServer activeServer;
    private volatile @Nullable OrchestratorState activeOrchestrator;
    private volatile @Nullable String activeTempClientWorld;
    private volatile int connectedServerPort = -1;

    protected MinecraftTestHandler(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    public final void register(@NotNull Location location, @NotNull TestBase test) {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(test, "test");
        if (tests.putIfAbsent(location, test) != null) {
            throw new IllegalStateException("Duplicate Nexo test registered at " + location);
        }
    }

    public final void runOrchestratorIfActive() {
        if (!isOrchestrator()) {
            return;
        }
        List<Map.Entry<Location, TestBase>> selected = tests.entrySet().stream()
                .filter(e -> matchesFilter(e.getKey()))
                .toList();

        NexoMinecraft.LOGGER.info("========================================");
        NexoMinecraft.LOGGER.info("Nexo Test Suite: running {} test(s) on {}", selected.size(), nexo.getPlatform());
        NexoMinecraft.LOGGER.info("========================================");

        if (selected.isEmpty()) {
            NexoMinecraft.LOGGER.warn("No Nexo tests matched filter '{}'", filter());
            Runtime.getRuntime().halt(0);
            return;
        }

        List<Map.Entry<Location, TestBase>> clientLoading = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() == TestBase.Phase.LOADING)
                .filter(e -> !(e.getValue().hasServer() && e.getValue().clients() == 0))
                .toList();
        List<Map.Entry<Location, TestBase>> clientOnly = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() != TestBase.Phase.LOADING)
                .filter(e -> !e.getValue().hasServer() && e.getValue().clients() >= 1)
                .toList();
        List<Map.Entry<Location, TestBase>> multiplayer = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() != TestBase.Phase.LOADING)
                .filter(e -> e.getValue().hasServer() && e.getValue().clients() >= 1)
                .toList();

        List<TestOutcome> preOutcomes = new ArrayList<>();
        for (Map.Entry<Location, TestBase> entry : clientLoading) {
            preOutcomes.add(runInProcessLoadingTest(entry.getKey(), entry.getValue()));
        }

        boolean needClient = nexo.getSide().isClient() && (!clientOnly.isEmpty() || !multiplayer.isEmpty());
        if (!needClient) {
            int exitCode = 1;
            try {
                exitCode = executeOrchestrator(selected, preOutcomes, false);
            } catch (Throwable throwable) {
                NexoMinecraft.LOGGER.error("Nexo test orchestrator failed", throwable);
            } finally {
                Runtime.getRuntime().halt(exitCode);
            }
            return;
        }

        Thread orchestratorThread = new Thread(() -> {
            int exitCode = 1;
            try {
                exitCode = executeOrchestrator(selected, preOutcomes, true);
            } catch (Throwable throwable) {
                NexoMinecraft.LOGGER.error("Nexo test orchestrator failed", throwable);
            } finally {
                Runtime.getRuntime().halt(exitCode);
            }
        }, "nexo-test-orchestrator");
        orchestratorThread.setDaemon(true);
        orchestratorThread.start();
    }

    public final void onLoadingComplete() {
        if (!isWorker()) {
            return;
        }
        startWorkerStdinReader();
        List<Location> loadTargets = loadTargets();
        for (Location loadId : loadTargets) {
            TestBase test = tests.get(loadId);
            if (test == null || test.phase() != TestBase.Phase.LOADING) {
                sendResult(loadId, false, "Loading test not found in worker: " + loadId, 0);
                continue;
            }
            TestOutcome outcome = runInProcessLoadingTest(loadId, test);
            sendResult(loadId, outcome.passed(), outcome.error(), outcome.durationMs());
        }
        Location target = target();
        if (target == null) {
            return;
        }
        TestBase test = tests.get(target);
        if (test == null || test.phase() != TestBase.Phase.LOADING) {
            return;
        }
        TestOutcome outcome = runInProcessLoadingTest(target, test);
        sendResult(target, outcome.passed(), outcome.error(), outcome.durationMs());
        Runtime.getRuntime().halt(0);
    }

    public final void onServerStarted(@NotNull MinecraftServer server) {
        this.activeServer = server;
        if (!isWorker() || role() != Role.SERVER) {
            return;
        }
        configureDeterministic(server);
        if (target() == null) {
            sendHello("server", -1);
        }
    }

    @SideExclusive(Side.CLIENT)
    public final void onClientTick() {
        clientTicks.incrementAndGet();
        if (isOrchestrator()) {
            if (!orchestratorClientReady.isDone() && isOnTitleScreen()) {
                orchestratorClientReady.complete(null);
            }
            return;
        }
        if (!isWorker() || role() != Role.CLIENT || target() != null) {
            return;
        }
        if (!workerConnected.get() && isOnTitleScreen() && workerConnected.compareAndSet(false, true)) {
            sendHello("client", clientIndex());
        }
    }

    public final long clientTickCount() {
        return clientTicks.get();
    }

    public final void sendSignal(@NotNull Location test, @NotNull String key) {
        String fullKey = test + "#" + key;
        markSignalReceived(fullKey);
        JsonObject msg = ipcMessage("signal");
        msg.addProperty("test", test.toString());
        msg.addProperty("key", key);
        OrchestratorState orchestrator = this.activeOrchestrator;
        if (isOrchestrator() && orchestrator != null) {
            orchestrator.broadcastSignal(null, msg);
        } else {
            emitWorkerIpc(msg);
        }
    }

    public final void awaitSignal(@NotNull Location test, @NotNull String key, @NotNull Duration timeout) {
        String fullKey = test + "#" + key;
        if (receivedSignals.contains(fullKey)) {
            return;
        }
        CompletableFuture<Void> waiter = signalWaiters.computeIfAbsent(fullKey, ignored -> new CompletableFuture<>());
        if (receivedSignals.contains(fullKey)) {
            waiter.complete(null);
            return;
        }
        try {
            waiter.get(timeout.toMillis(), TimeUnit.MILLISECONDS);
        } catch (TimeoutException exception) {
            throw new AssertionError("Timed out awaiting signal '" + key + "' in test " + test + " after " + timeout);
        } catch (Exception exception) {
            throw new NexoException("Interrupted awaiting signal '" + key + "' in test " + test, exception);
        }
    }

    protected abstract @NotNull ProcessBuilder createWorkerProcess(
            @NotNull Side side,
            @NotNull Path runDir,
            @NotNull Map<String, String> properties,
            int clientIndex
    );

    private @NotNull TestOutcome runInProcessLoadingTest(@NotNull Location id, @NotNull TestBase test) {
        long start = System.nanoTime();
        try {
            Consumer<TestUnit> action = test.loadAction();
            if (action != null) {
                action.accept(new MinecraftTestUnit(nexo, test, nexo.getSide(), this));
            }
            return new TestOutcome(id, true, null, Duration.ofNanos(System.nanoTime() - start).toMillis());
        } catch (Throwable throwable) {
            return new TestOutcome(id, false, stackTrace(throwable), Duration.ofNanos(System.nanoTime() - start).toMillis());
        }
    }

    private void markSignalReceived(@NotNull String fullKey) {
        receivedSignals.add(fullKey);
        CompletableFuture<Void> waiter = signalWaiters.get(fullKey);
        if (waiter != null) {
            waiter.complete(null);
        }
    }

    private void startWorkerStdinReader() {
        if (!stdinStarted.compareAndSet(false, true)) {
            return;
        }
        System.setIn(InputStream.nullInputStream());
        Thread thread = new Thread(() -> {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(RAW_STDIN, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (!line.isBlank()) {
                        handleWorkerMessage(JsonParser.parseString(line).getAsJsonObject());
                    }
                }
            } catch (IOException ignored) {}
        }, "nexo-test-ipc-in");
        thread.setDaemon(true);
        thread.start();
    }

    private void sendHello(@NotNull String role, int clientIndex) {
        startWorkerStdinReader();
        JsonObject msg = ipcMessage("hello");
        msg.addProperty("role", role);
        msg.addProperty("clientIndex", clientIndex);
        emitWorkerIpc(msg);
    }

    private void sendResult(@NotNull Location test, boolean passed, @Nullable String error, long durationMs) {
        JsonObject msg = ipcMessage("result");
        msg.addProperty("test", test.toString());
        msg.addProperty("passed", passed);
        msg.addProperty("durationMs", durationMs);
        if (error != null) {
            msg.addProperty("error", error);
        }
        emitWorkerIpc(msg);
    }

    private void handleWorkerMessage(@NotNull JsonObject message) {
        switch (message.get("type").getAsString()) {
            case "signal" -> markSignalReceived(message.get("test").getAsString() + "#" + message.get("key").getAsString());
            case "run" -> {
                Location testId = Location.parse(message.get("test").getAsString());
                int serverPort = message.has("serverPort") ? message.get("serverPort").getAsInt() : -1;
                boolean keepAlive = !message.has("keepAlive") || message.get("keepAlive").getAsBoolean();
                workerExecutor.submit(() -> executeWorkerTest(testId, serverPort, keepAlive));
            }
            case "disconnect" -> {
                if (role() == Role.CLIENT) {
                    workerExecutor.submit(this::cleanupLocalClient);
                }
            }
            case "shutdown" -> Runtime.getRuntime().halt(0);
            default -> {}
        }
    }

    private void executeWorkerTest(@NotNull Location testId, int serverPort, boolean keepAlive) {
        TestBase test = tests.get(testId);
        if (test == null) {
            sendResult(testId, false, "Test not found in worker: " + testId, 0);
            return;
        }

        long start = System.nanoTime();
        boolean passed = true;
        String error = null;
        try {
            if (role() == Role.SERVER) {
                MinecraftServer server = Objects.requireNonNull(activeServer, "No active server in server test worker");
                if (test.clients() > 0) {
                    waitForServerPlayers(server, test.clients(), Duration.ofSeconds(45));
                    for (int i = 0; i < test.clients(); i++) {
                        awaitSignal(testId, "__nexo_client_ready_" + i, Duration.ofSeconds(45));
                    }
                }
                server.submit(() -> resetVoidWorld(server)).get(30, TimeUnit.SECONDS);
                if (test.clients() > 0) {
                    sendSignal(testId, "__nexo_server_ready");
                }
                Consumer<TestUnit> action = test.serverAction();
                if (action != null) {
                    action.accept(new MinecraftTestUnit(nexo, test, server, this));
                }
            } else if (role() == Role.CLIENT) {
                runClientTest(testId, test, clientIndex(), serverPort);
            }
        } catch (Throwable throwable) {
            passed = false;
            error = stackTrace(throwable);
        } finally {
            clearSignalsForTest(testId);
            MinecraftServer server = activeServer;
            if (role() == Role.CLIENT && (!keepAlive || !passed)) {
                cleanupLocalClient();
            } else if (role() == Role.SERVER && test.clients() > 0 && server != null && (!keepAlive || !passed)) {
                waitForServerDisconnect(server, Duration.ofSeconds(10));
            }
        }
        sendResult(testId, passed, error, Duration.ofNanos(System.nanoTime() - start).toMillis());
    }

    @SideExclusive(Side.CLIENT)
    private @NotNull WorkerResult executeLocalClientTest(@NotNull Location testId, @NotNull TestBase test, int serverPort, boolean keepAlive) {
        long start = System.nanoTime();
        boolean passed = true;
        String error = null;
        try {
            runClientTest(testId, test, 0, serverPort);
        } catch (Throwable throwable) {
            passed = false;
            error = stackTrace(throwable);
        } finally {
            clearSignalsForTest(testId);
            if (!keepAlive || !passed) {
                cleanupLocalClient();
            }
        }
        return new WorkerResult(passed, error, Duration.ofNanos(System.nanoTime() - start).toMillis());
    }

    private void clearSignalsForTest(@NotNull Location testId) {
        String prefix = testId + "#";
        receivedSignals.removeIf(key -> key.startsWith(prefix));
        signalWaiters.keySet().removeIf(key -> key.startsWith(prefix));
    }

    @SideExclusive(Side.CLIENT)
    private void cleanupLocalClient() {
        String tempWorld = this.activeTempClientWorld;
        this.activeTempClientWorld = null;
        this.connectedServerPort = -1;
        cleanupClientAfterTest(tempWorld);
    }

    @SideExclusive(Side.CLIENT)
    private void runClientTest(@NotNull Location testId, @NotNull TestBase test, int clientIndex, int serverPort) throws Exception {
        prepareClientForTest(test.width(), test.height(), this.nexo);
        if (test.phase() == TestBase.Phase.WORLD) {
            if (serverPort > 0) {
                if (this.connectedServerPort != serverPort || !isClientInWorld()) {
                    if (this.activeTempClientWorld != null || isClientInWorld()) {
                        cleanupLocalClient();
                    }
                    connectClientToServer(serverPort);
                    this.connectedServerPort = serverPort;
                }
                sendSignal(testId, "__nexo_client_ready_" + clientIndex);
                awaitSignal(testId, "__nexo_server_ready", Duration.ofSeconds(30));
            } else {
                if (this.connectedServerPort > 0) {
                    cleanupLocalClient();
                }
                if (this.activeTempClientWorld == null || !isClientInSingleplayerWorld()) {
                    this.activeTempClientWorld = startClientTempVoidWorld();
                } else {
                    resetIntegratedServerWorld();
                }
            }
        } else if (test.phase() == TestBase.Phase.SCREEN) {
            if (this.activeTempClientWorld != null || isClientInWorld()) {
                cleanupLocalClient();
            }
            showTitleScreen();
        }
        Consumer<TestUnit> action = test.clientAction(clientIndex);
        if (action != null) {
            action.accept(new MinecraftTestUnit(nexo, test, clientIndex, this));
        }
    }

    private int executeOrchestrator(@NotNull List<Map.Entry<Location, TestBase>> selected, @NotNull List<TestOutcome> preOutcomes, boolean useLocalClient) {
        List<TestOutcome> outcomes = new ArrayList<>(preOutcomes);
        OrchestratorState state = new OrchestratorState(this::markSignalReceived);
        this.activeOrchestrator = state;

        List<Map.Entry<Location, TestBase>> freshTests = selected.stream()
                .filter(e -> e.getValue().freshProcess())
                .toList();
        List<Map.Entry<Location, TestBase>> serverLoading = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() == TestBase.Phase.LOADING)
                .filter(e -> e.getValue().hasServer() && e.getValue().clients() == 0)
                .toList();
        List<Map.Entry<Location, TestBase>> serverOnly = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() != TestBase.Phase.LOADING)
                .filter(e -> e.getValue().hasServer() && e.getValue().clients() == 0)
                .toList();
        List<Map.Entry<Location, TestBase>> clientOnly = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() != TestBase.Phase.LOADING)
                .filter(e -> !e.getValue().hasServer() && e.getValue().clients() >= 1)
                .toList();
        List<Map.Entry<Location, TestBase>> multiplayer = selected.stream()
                .filter(e -> !e.getValue().freshProcess() && e.getValue().phase() != TestBase.Phase.LOADING)
                .filter(e -> e.getValue().hasServer() && e.getValue().clients() >= 1)
                .toList();

        boolean needServer = !serverLoading.isEmpty() || !serverOnly.isEmpty() || !multiplayer.isEmpty();
        int maxClients = Math.max(
                clientOnly.stream().mapToInt(e -> e.getValue().clients()).max().orElse(0),
                multiplayer.stream().mapToInt(e -> e.getValue().clients()).max().orElse(0)
        );
        int extraClients = useLocalClient ? Math.max(0, maxClients - 1) : maxClients;

        List<Path> tempDirs = new ArrayList<>();
        List<WorkerProcess> workers = new ArrayList<>();
        int serverPort = -1;

        try {
            CompletableFuture<WorkerProcess> serverReady = null;
            List<CompletableFuture<WorkerResult>> serverLoadFutures = new ArrayList<>();
            List<CompletableFuture<WorkerProcess>> extraClientReadies = new ArrayList<>();

            if (needServer) {
                serverPort = findFreePort();
                Path serverDir = Files.createTempDirectory("nexo-test-server-");
                tempDirs.add(serverDir);
                prepareDedicatedServerDir(serverDir, serverPort);
                serverReady = state.expectWorker("server");
                for (Map.Entry<Location, TestBase> entry : serverLoading) {
                    serverLoadFutures.add(state.expectResult(entry.getKey(), "server"));
                }

                Map<String, String> props = new LinkedHashMap<>();
                props.put(PROPERTY, "true");
                props.put(ROLE_PROPERTY, "server");
                props.put(SERVER_PORT_PROPERTY, Integer.toString(serverPort));
                if (!serverLoading.isEmpty()) {
                    String targets = String.join(",", serverLoading.stream().map(e -> e.getKey().toString()).toList());
                    props.put(LOAD_TARGETS_PROPERTY, targets);
                }
                CompletableFuture<WorkerProcess> serverFuture = serverReady;
                workers.add(startWorker(createWorkerProcess(Side.SERVER, serverDir, props, -1), "server", state, () -> {
                    if (!serverFuture.isDone()) {
                        serverFuture.completeExceptionally(new IllegalStateException("Test server worker exited before connecting"));
                    }
                    for (CompletableFuture<WorkerResult> loadFuture : serverLoadFutures) {
                        if (!loadFuture.isDone()) {
                            loadFuture.complete(new WorkerResult(false, "Test server worker exited before reporting loading test result", 0));
                        }
                    }
                }));
            }

            int startClientIdx = useLocalClient ? 1 : 0;
            for (int i = startClientIdx; i < startClientIdx + extraClients; i++) {
                Path clientDir = Files.createTempDirectory("nexo-test-client-" + i + "-");
                tempDirs.add(clientDir);
                String label = "client-" + i;
                CompletableFuture<WorkerProcess> clientFuture = state.expectWorker(label);
                extraClientReadies.add(clientFuture);

                Map<String, String> props = new LinkedHashMap<>();
                props.put(PROPERTY, "true");
                props.put(ROLE_PROPERTY, "client");
                props.put(CLIENT_INDEX_PROPERTY, Integer.toString(i));
                if (serverPort > 0) {
                    props.put(SERVER_PORT_PROPERTY, Integer.toString(serverPort));
                }
                workers.add(startWorker(createWorkerProcess(Side.CLIENT, clientDir, props, i), label, state, () -> {
                    if (!clientFuture.isDone()) {
                        clientFuture.completeExceptionally(new IllegalStateException("Test " + label + " worker exited before connecting"));
                    }
                }));
            }

            // 1. Collect server LOADING results and run server-only tests concurrently with client boot & client-only tests
            CompletableFuture<WorkerProcess> serverWorkFuture = CompletableFuture.completedFuture(null);
            List<TestOutcome> serverOutcomes = Collections.synchronizedList(new ArrayList<>());
            if (needServer && serverReady != null) {
                CompletableFuture<WorkerProcess> finalServerReady = serverReady;
                serverWorkFuture = CompletableFuture.supplyAsync(() -> {
                    for (int i = 0; i < serverLoading.size(); i++) {
                        Map.Entry<Location, TestBase> entry = serverLoading.get(i);
                        try {
                            WorkerResult result = serverLoadFutures.get(i).get(entry.getValue().timeout().toMillis(), TimeUnit.MILLISECONDS);
                            serverOutcomes.add(new TestOutcome(entry.getKey(), result.passed(), result.error(), result.durationMs()));
                        } catch (Throwable throwable) {
                            serverOutcomes.add(new TestOutcome(entry.getKey(), false, stackTrace(throwable), 0));
                        }
                    }
                    if (serverOnly.isEmpty() && multiplayer.isEmpty()) {
                        return null;
                    }
                    try {
                        WorkerProcess readyServer = finalServerReady.get(120, TimeUnit.SECONDS);
                        for (Map.Entry<Location, TestBase> entry : serverOnly) {
                            serverOutcomes.add(runSingleTest(state, entry.getKey(), entry.getValue(), readyServer, -1, false, List.of(), true));
                        }
                        return readyServer;
                    } catch (Throwable throwable) {
                        throw new NexoException("Server worker batch failed", throwable);
                    }
                });
            }

            // 2. Wait for orchestrator client (client-0) and any extra clients
            if (useLocalClient) {
                orchestratorClientReady.get(120, TimeUnit.SECONDS);
            }
            List<WorkerProcess> extraClientWorkers = new ArrayList<>();
            for (CompletableFuture<WorkerProcess> future : extraClientReadies) {
                extraClientWorkers.add(future.get(120, TimeUnit.SECONDS));
            }

            // 3. Run client-only tests in parallel with server boot/server-only tests, reusing a single void world
            List<TestOutcome> clientOutcomes = new ArrayList<>();
            if (!clientOnly.isEmpty()) {
                for (int i = 0; i < clientOnly.size(); i++) {
                    Map.Entry<Location, TestBase> entry = clientOnly.get(i);
                    boolean keepAlive = i + 1 < clientOnly.size();
                    clientOutcomes.add(runSingleTest(state, entry.getKey(), entry.getValue(), null, -1, useLocalClient, extraClientWorkers, keepAlive));
                }
                if (useLocalClient) {
                    cleanupLocalClient();
                }
            }

            WorkerProcess server = serverWorkFuture.get(180, TimeUnit.SECONDS);
            outcomes.addAll(serverOutcomes);
            outcomes.addAll(clientOutcomes);

            // 4. Run multiplayer tests reusing the persistent connection to the shared server
            if (!multiplayer.isEmpty() && server != null) {
                for (int i = 0; i < multiplayer.size(); i++) {
                    Map.Entry<Location, TestBase> entry = multiplayer.get(i);
                    boolean nextSameClients = i + 1 < multiplayer.size()
                            && multiplayer.get(i + 1).getValue().clients() == entry.getValue().clients();
                    TestOutcome outcome = runSingleTest(state, entry.getKey(), entry.getValue(), server, serverPort, useLocalClient, extraClientWorkers, nextSameClients);
                    outcomes.add(outcome);
                    if (!outcome.passed()) {
                        if (useLocalClient) {
                            cleanupLocalClient();
                        }
                        JsonObject disconnectMsg = ipcMessage("disconnect");
                        for (WorkerProcess clientWorker : extraClientWorkers) {
                            clientWorker.send(disconnectMsg);
                        }
                    }
                }
                if (useLocalClient) {
                    cleanupLocalClient();
                }
            }

            // 5. Run any explicit freshProcess tests
            for (Map.Entry<Location, TestBase> entry : freshTests) {
                TestBase test = entry.getValue();
                if (test.phase() == TestBase.Phase.LOADING) {
                    outcomes.add(runFreshProcessTest(state, entry.getKey(), test));
                } else {
                    outcomes.addAll(runPooledTests(state, test.hasServer(), test.clients(), List.of(entry)));
                }
            }

            JsonObject shutdown = ipcMessage("shutdown");
            for (WorkerProcess worker : workers) {
                worker.send(shutdown);
            }
        } catch (Throwable throwable) {
            NexoMinecraft.LOGGER.error("Nexo test batch failed", throwable);
            for (Map.Entry<Location, TestBase> entry : selected) {
                if (outcomes.stream().noneMatch(o -> o.location().equals(entry.getKey()))) {
                    outcomes.add(new TestOutcome(entry.getKey(), false, stackTrace(throwable), 0));
                }
            }
        } finally {
            this.activeOrchestrator = null;
            for (WorkerProcess worker : workers) {
                worker.stop();
            }
            for (Path dir : tempDirs) {
                deleteDirectory(dir);
            }
        }

        int passed = 0;
        int failed = 0;
        NexoMinecraft.LOGGER.info("========================================");
        NexoMinecraft.LOGGER.info("Nexo Test Results ({}):", nexo.getPlatform());
        for (TestOutcome outcome : outcomes) {
            if (outcome.passed()) {
                passed++;
                NexoMinecraft.LOGGER.info("  [PASS] {} ({} ms)", outcome.location(), outcome.durationMs());
            } else {
                failed++;
                NexoMinecraft.LOGGER.error("  [FAIL] {} ({} ms)\n{}", outcome.location(), outcome.durationMs(), outcome.error());
            }
        }
        NexoMinecraft.LOGGER.info("Summary: {} passed, {} failed, {} total", passed, failed, outcomes.size());
        NexoMinecraft.LOGGER.info("========================================");
        return failed == 0 ? 0 : 1;
    }

    private @NotNull TestOutcome runSingleTest(
            @NotNull OrchestratorState state,
            @NotNull Location id,
            @NotNull TestBase test,
            @Nullable WorkerProcess server,
            int serverPort,
            boolean useLocalClient,
            @NotNull List<WorkerProcess> extraClientWorkers,
            boolean keepAlive
    ) {
        long start = System.nanoTime();
        try {
            List<CompletableFuture<WorkerResult>> results = new ArrayList<>();
            JsonObject runMsg = ipcMessage("run");
            runMsg.addProperty("test", id.toString());
            runMsg.addProperty("serverPort", serverPort);
            runMsg.addProperty("keepAlive", keepAlive);

            if (server != null) {
                results.add(state.expectResult(id, "server"));
                server.send(runMsg);
            }
            int workerStartIndex = 0;
            if (test.clients() > 0 && useLocalClient) {
                workerStartIndex = 1;
                results.add(CompletableFuture.supplyAsync(() -> executeLocalClientTest(id, test, serverPort, keepAlive), workerExecutor));
            }
            for (int i = workerStartIndex; i < test.clients(); i++) {
                int workerIdx = useLocalClient ? i - 1 : i;
                results.add(state.expectResult(id, "client-" + i));
                extraClientWorkers.get(workerIdx).send(runMsg);
            }

            boolean allPassed = true;
            StringBuilder errors = new StringBuilder();
            long maxDuration = 0;
            for (CompletableFuture<WorkerResult> future : results) {
                WorkerResult result = future.get(test.timeout().toMillis(), TimeUnit.MILLISECONDS);
                maxDuration = Math.max(maxDuration, result.durationMs());
                if (!result.passed()) {
                    allPassed = false;
                    if (!errors.isEmpty()) {
                        errors.append("\n---\n");
                    }
                    errors.append(result.error());
                }
            }
            return new TestOutcome(id, allPassed, allPassed ? null : errors.toString(), maxDuration);
        } catch (Throwable throwable) {
            return new TestOutcome(id, false, stackTrace(throwable), Duration.ofNanos(System.nanoTime() - start).toMillis());
        }
    }

    private @NotNull TestOutcome runFreshProcessTest(@NotNull OrchestratorState state, @NotNull Location id, @NotNull TestBase test) {
        long start = System.nanoTime();
        Path tempDir = null;
        WorkerProcess worker = null;
        try {
            Side side = test.hasServer() && test.clients() == 0 ? Side.SERVER : Side.CLIENT;
            String label = side == Side.SERVER ? "server" : "client-0";
            tempDir = Files.createTempDirectory("nexo-test-load-");
            if (side == Side.SERVER) {
                prepareDedicatedServerDir(tempDir, findFreePort());
            }
            CompletableFuture<WorkerResult> resultFuture = state.expectResult(id, label);

            Map<String, String> props = new LinkedHashMap<>();
            props.put(PROPERTY, "true");
            props.put(ROLE_PROPERTY, side == Side.SERVER ? "server" : "client");
            props.put(TARGET_PROPERTY, id.toString());
            props.put(WIDTH_PROPERTY, Integer.toString(test.width()));
            props.put(HEIGHT_PROPERTY, Integer.toString(test.height()));

            worker = startWorker(createWorkerProcess(side, tempDir, props, 0), label, state, () -> {
                if (!resultFuture.isDone()) {
                    resultFuture.complete(new WorkerResult(false, "Worker process exited before reporting test result for " + id, Duration.ofNanos(System.nanoTime() - start).toMillis()));
                }
            });
            WorkerResult result = resultFuture.get(test.timeout().toMillis(), TimeUnit.MILLISECONDS);
            return new TestOutcome(id, result.passed(), result.error(), result.durationMs());
        } catch (Throwable throwable) {
            return new TestOutcome(id, false, stackTrace(throwable), Duration.ofNanos(System.nanoTime() - start).toMillis());
        } finally {
            if (worker != null) {
                worker.stop();
            }
            if (tempDir != null) {
                deleteDirectory(tempDir);
            }
        }
    }

    private @NotNull List<TestOutcome> runPooledTests(
            @NotNull OrchestratorState state,
            boolean needServer,
            int clientCount,
            @NotNull List<Map.Entry<Location, TestBase>> batch
    ) {
        List<TestOutcome> outcomes = new ArrayList<>();
        List<Path> tempDirs = new ArrayList<>();
        List<WorkerProcess> workers = new ArrayList<>();
        int serverPort = -1;

        try {
            state.reset();
            CompletableFuture<WorkerProcess> serverReady = null;
            List<CompletableFuture<WorkerProcess>> clientReadies = new ArrayList<>();

            if (needServer) {
                serverPort = findFreePort();
                Path serverDir = Files.createTempDirectory("nexo-test-server-");
                tempDirs.add(serverDir);
                prepareDedicatedServerDir(serverDir, serverPort);
                serverReady = state.expectWorker("server");

                Map<String, String> props = new LinkedHashMap<>();
                props.put(PROPERTY, "true");
                props.put(ROLE_PROPERTY, "server");
                props.put(SERVER_PORT_PROPERTY, Integer.toString(serverPort));
                CompletableFuture<WorkerProcess> serverFuture = serverReady;
                workers.add(startWorker(createWorkerProcess(Side.SERVER, serverDir, props, -1), "server", state, () -> {
                    if (!serverFuture.isDone()) {
                        serverFuture.completeExceptionally(new IllegalStateException("Test server worker exited before connecting"));
                    }
                }));
            }

            for (int i = 0; i < clientCount; i++) {
                Path clientDir = Files.createTempDirectory("nexo-test-client-" + i + "-");
                tempDirs.add(clientDir);
                String label = "client-" + i;
                CompletableFuture<WorkerProcess> clientFuture = state.expectWorker(label);
                clientReadies.add(clientFuture);

                Map<String, String> props = new LinkedHashMap<>();
                props.put(PROPERTY, "true");
                props.put(ROLE_PROPERTY, "client");
                props.put(CLIENT_INDEX_PROPERTY, Integer.toString(i));
                if (serverPort > 0) {
                    props.put(SERVER_PORT_PROPERTY, Integer.toString(serverPort));
                }
                workers.add(startWorker(createWorkerProcess(Side.CLIENT, clientDir, props, i), label, state, () -> {
                    if (!clientFuture.isDone()) {
                        clientFuture.completeExceptionally(new IllegalStateException("Test " + label + " worker exited before connecting"));
                    }
                }));
            }

            WorkerProcess server = serverReady != null ? serverReady.get(120, TimeUnit.SECONDS) : null;
            List<WorkerProcess> clients = new ArrayList<>();
            for (CompletableFuture<WorkerProcess> future : clientReadies) {
                clients.add(future.get(120, TimeUnit.SECONDS));
            }

            for (Map.Entry<Location, TestBase> entry : batch) {
                Location id = entry.getKey();
                TestBase test = entry.getValue();
                long start = System.nanoTime();
                try {
                    List<CompletableFuture<WorkerResult>> results = new ArrayList<>();
                    JsonObject runMsg = ipcMessage("run");
                    runMsg.addProperty("test", id.toString());
                    runMsg.addProperty("serverPort", serverPort);

                    if (server != null) {
                        results.add(state.expectResult(id, "server"));
                        server.send(runMsg);
                    }
                    for (int i = 0; i < test.clients(); i++) {
                        results.add(state.expectResult(id, "client-" + i));
                        clients.get(i).send(runMsg);
                    }

                    boolean allPassed = true;
                    StringBuilder errors = new StringBuilder();
                    long maxDuration = 0;
                    for (CompletableFuture<WorkerResult> future : results) {
                        WorkerResult result = future.get(test.timeout().toMillis(), TimeUnit.MILLISECONDS);
                        maxDuration = Math.max(maxDuration, result.durationMs());
                        if (!result.passed()) {
                            allPassed = false;
                            if (!errors.isEmpty()) {
                                errors.append("\n---\n");
                            }
                            errors.append(result.error());
                        }
                    }
                    outcomes.add(new TestOutcome(id, allPassed, allPassed ? null : errors.toString(), maxDuration));
                } catch (Throwable throwable) {
                    outcomes.add(new TestOutcome(id, false, stackTrace(throwable), Duration.ofNanos(System.nanoTime() - start).toMillis()));
                }
            }

            JsonObject shutdown = ipcMessage("shutdown");
            for (WorkerProcess worker : workers) {
                worker.send(shutdown);
            }
        } catch (Throwable throwable) {
            for (Map.Entry<Location, TestBase> entry : batch) {
                if (outcomes.stream().noneMatch(o -> o.location().equals(entry.getKey()))) {
                    outcomes.add(new TestOutcome(entry.getKey(), false, stackTrace(throwable), 0));
                }
            }
        } finally {
            for (WorkerProcess worker : workers) {
                worker.stop();
            }
            for (Path dir : tempDirs) {
                deleteDirectory(dir);
            }
        }
        return outcomes;
    }

    private @NotNull WorkerProcess startWorker(
            @NotNull ProcessBuilder builder,
            @NotNull String label,
            @NotNull OrchestratorState state,
            @Nullable Runnable onExit
    ) throws IOException {
        builder.redirectErrorStream(true);
        Process process = builder.start();
        WorkerProcess worker = new WorkerProcess(label, process);
        state.registerWorker(worker);
        if (onExit != null) {
            process.onExit().thenRun(onExit);
        }
        Thread logThread = new Thread(() -> {
            try (BufferedReader reader = process.inputReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    int ipcIndex = line.indexOf(IPC_PREFIX);
                    if (ipcIndex >= 0) {
                        JsonObject msg = JsonParser.parseString(line.substring(ipcIndex + IPC_PREFIX.length())).getAsJsonObject();
                        state.onMessage(worker, msg);
                    } else {
                        NexoMinecraft.LOGGER.info("[test:{}] {}", label, line);
                    }
                }
            } catch (IOException ignored) {}
        }, "nexo-test-log-" + label);
        logThread.setDaemon(true);
        logThread.start();
        return worker;
    }

    public static boolean isEnabled() {
        String value = System.getProperty(PROPERTY);
        return value != null && !value.isBlank() && !"false".equalsIgnoreCase(value.trim());
    }

    public static @Nullable String filter() {
        String value = System.getProperty(PROPERTY);
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return (trimmed.isEmpty() || "true".equalsIgnoreCase(trimmed) || "false".equalsIgnoreCase(trimmed)) ? null : trimmed;
    }

    public static boolean matchesFilter(@NotNull Location location) {
        String filter = filter();
        if (filter == null) {
            return true;
        }
        String full = location.toString();
        return filter.endsWith("*") ? full.startsWith(filter.substring(0, filter.length() - 1)) : full.equals(filter);
    }

    public static @NotNull Role role() {
        String value = System.getProperty(ROLE_PROPERTY);
        if (value == null || value.isBlank()) {
            return Role.ORCHESTRATOR;
        }
        return switch (value.trim().toLowerCase()) {
            case "server" -> Role.SERVER;
            case "client" -> Role.CLIENT;
            default -> Role.ORCHESTRATOR;
        };
    }

    public static boolean isOrchestrator() {
        return isEnabled() && role() == Role.ORCHESTRATOR;
    }

    public static boolean isWorker() {
        return isEnabled() && role() != Role.ORCHESTRATOR;
    }

    public static @Nullable Location target() {
        String value = System.getProperty(TARGET_PROPERTY);
        return (value == null || value.isBlank()) ? null : Location.parse(value.trim());
    }

    public static @NotNull List<Location> loadTargets() {
        String value = System.getProperty(LOAD_TARGETS_PROPERTY);
        if (value == null || value.isBlank()) {
            return List.of();
        }
        List<Location> result = new ArrayList<>();
        for (String token : value.split(",")) {
            String trimmed = token.trim();
            if (!trimmed.isEmpty()) {
                result.add(Location.parse(trimmed));
            }
        }
        return result;
    }

    public static int clientIndex() {
        return Integer.getInteger(CLIENT_INDEX_PROPERTY, 0);
    }

    public static int configuredWidth() {
        return Integer.getInteger(WIDTH_PROPERTY, TestBase.DEFAULT_WIDTH);
    }

    public static int configuredHeight() {
        return Integer.getInteger(HEIGHT_PROPERTY, TestBase.DEFAULT_HEIGHT);
    }

    @SideExclusive(Side.CLIENT)
    public static void resetClientState(int width, int height) {
        ClientState.STATE.set(RenderState.defaults(width, height));
    }

    @SideExclusive(Side.CLIENT)
    public static void applyResolution(@NotNull Minecraft minecraft, int width, int height) {
        ClientState.STATE.updateAndGet(state -> state.withResolution(width, height));
        Window window = minecraft.getWindow();
        if (window.getWindow() != 0L) {
            GLFW.glfwSetWindowSize(window.getWindow(), width, height);
        }
        window.setWidth(width);
        window.setHeight(height);
        RenderTarget mainTarget = minecraft.getMainRenderTarget();
        if (mainTarget.width != width || mainTarget.height != height) {
            mainTarget.resize(width, height, Minecraft.ON_OSX);
        }
        minecraft.resizeDisplay();
    }

    @SideExclusive(Side.CLIENT)
    public static void setCamera(double x, double y, double z, float yaw, float pitch, float roll) {
        ClientState.STATE.updateAndGet(state -> state.withCamera(x, y, z, yaw, pitch, roll));
    }

    @SideExclusive(Side.CLIENT)
    public static void setFov(float value) {
        ClientState.STATE.updateAndGet(state -> state.withFov(value));
    }

    @SideExclusive(Side.CLIENT)
    public static void setRenderHand(boolean value) {
        ClientState.STATE.updateAndGet(state -> state.withRenderHand(value));
    }

    @SideExclusive(Side.CLIENT)
    public static void setBackgroundColor(float r, float g, float b) {
        ClientState.STATE.updateAndGet(state -> state.withBackground(r, g, b));
    }

    @SideExclusive(Side.CLIENT)
    public static int targetWidth() {
        return ClientState.STATE.get().targetWidth();
    }

    @SideExclusive(Side.CLIENT)
    public static int targetHeight() {
        return ClientState.STATE.get().targetHeight();
    }

    @SideExclusive(Side.CLIENT)
    public static boolean hasCameraOverride() {
        return ClientState.STATE.get().cameraOverride();
    }

    @SideExclusive(Side.CLIENT)
    public static double cameraX() {
        return ClientState.STATE.get().cameraX();
    }

    @SideExclusive(Side.CLIENT)
    public static double cameraY() {
        return ClientState.STATE.get().cameraY();
    }

    @SideExclusive(Side.CLIENT)
    public static double cameraZ() {
        return ClientState.STATE.get().cameraZ();
    }

    @SideExclusive(Side.CLIENT)
    public static float cameraYaw() {
        return ClientState.STATE.get().cameraYaw();
    }

    @SideExclusive(Side.CLIENT)
    public static float cameraPitch() {
        return ClientState.STATE.get().cameraPitch();
    }

    @SideExclusive(Side.CLIENT)
    public static float cameraRoll() {
        return ClientState.STATE.get().cameraRoll();
    }

    @SideExclusive(Side.CLIENT)
    public static float fov() {
        return ClientState.STATE.get().fov();
    }

    @SideExclusive(Side.CLIENT)
    public static boolean renderHand() {
        return ClientState.STATE.get().renderHand();
    }

    @SideExclusive(Side.CLIENT)
    public static float backgroundRed() {
        return ClientState.STATE.get().backgroundRed();
    }

    @SideExclusive(Side.CLIENT)
    public static float backgroundGreen() {
        return ClientState.STATE.get().backgroundGreen();
    }

    @SideExclusive(Side.CLIENT)
    public static float backgroundBlue() {
        return ClientState.STATE.get().backgroundBlue();
    }

    @SideExclusive(Side.CLIENT)
    public static void onFrameRendered(@NotNull Minecraft minecraft) {
        ClientState.FRAME_COUNT.incrementAndGet();
        Consumer<Minecraft> task;
        while ((task = ClientState.RENDER_TASKS.poll()) != null) {
            task.accept(minecraft);
        }
    }

    @SideExclusive(Side.CLIENT)
    public static long frameCount() {
        return ClientState.FRAME_COUNT.get();
    }

    @SideExclusive(Side.CLIENT)
    public static @NotNull CompletableFuture<Image> captureScreenshot() {
        CompletableFuture<Image> future = new CompletableFuture<>();
        ClientState.RENDER_TASKS.add(minecraft -> {
            try {
                RenderTarget target = minecraft.getMainRenderTarget();
                RenderState state = ClientState.STATE.get();
                if (target.width != state.targetWidth() || target.height != state.targetHeight()) {
                    applyResolution(minecraft, state.targetWidth(), state.targetHeight());
                }
                try (NativeImage nativeImage = Screenshot.takeScreenshot(minecraft.getMainRenderTarget())) {
                    future.complete(new Image(nativeImage.asByteArray()));
                }
            } catch (IOException | RuntimeException exception) {
                future.completeExceptionally(new NexoException("Failed to capture headless client screenshot", exception));
            }
        });
        return future;
    }

    protected static @NotNull List<String> buildBaseWorkerCommand(
            @NotNull Side side,
            @NotNull Map<String, String> properties,
            @Nullable UnaryOperator<String> jvmArgMapper
    ) {
        String javaBin = ProcessHandle.current().info().command()
                .orElse(Path.of(System.getProperty("java.home"), "bin", "java").toString());

        List<String> command = new ArrayList<>();
        command.add(javaBin);

        boolean isMac = System.getProperty("os.name", "").toLowerCase().contains("mac");
        boolean hasFirstThread = false;
        for (String arg : ManagementFactory.getRuntimeMXBean().getInputArguments()) {
            if (arg.startsWith("-Dnexo.test") || arg.startsWith("-agentlib:jdwp") || arg.startsWith("-Xrunjdwp")) {
                continue;
            }
            if (arg.equals("-XstartOnFirstThread")) {
                if (side == Side.CLIENT) {
                    hasFirstThread = true;
                    command.add(arg);
                }
                continue;
            }
            String mapped = jvmArgMapper != null ? jvmArgMapper.apply(arg) : arg;
            if (mapped != null) {
                command.add(mapped);
            }
        }

        if (isMac && side == Side.CLIENT && !hasFirstThread) {
            command.add("-XstartOnFirstThread");
        }
        if (side == Side.SERVER) {
            command.add("-Djava.awt.headless=true");
        }
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            command.add("-D" + entry.getKey() + "=" + entry.getValue());
        }
        String classpath = System.getProperty("java.class.path");
        if (classpath != null && !classpath.isBlank()) {
            command.add("-cp");
            command.add(classpath);
        }
        return command;
    }

    private static void emitWorkerIpc(@NotNull JsonObject msg) {
        synchronized (STDOUT_LOCK) {
            RAW_STDOUT.println(IPC_PREFIX + GSON.toJson(msg));
            RAW_STDOUT.flush();
        }
    }

    private static @NotNull JsonObject ipcMessage(@NotNull String type) {
        JsonObject object = new JsonObject();
        object.addProperty("type", type);
        return object;
    }

    private static void waitForServerDisconnect(@NotNull MinecraftServer server, @NotNull Duration timeout) {
        long deadline = System.nanoTime() + timeout.toNanos();
        while (!server.getPlayerList().getPlayers().isEmpty() && System.nanoTime() < deadline) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(25));
            if (Thread.interrupted()) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    private static void waitForServerPlayers(@NotNull MinecraftServer server, int expectedClients, @NotNull Duration timeout) throws InterruptedException {
        long deadline = System.nanoTime() + timeout.toNanos();
        while (server.getPlayerList().getPlayers().size() < expectedClients) {
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Timed out waiting for " + expectedClients + " test client(s) to join server");
            }
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(50));
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }
    }

    private static void prepareDedicatedServerDir(@NotNull Path runDir, int port) throws IOException {
        Files.createDirectories(runDir);
        Files.writeString(runDir.resolve("eula.txt"), "eula=true\n", StandardCharsets.UTF_8);
        String properties = String.join("\n",
                "online-mode=false",
                "server-port=" + port,
                "level-name=world",
                "level-seed=0",
                "level-type=minecraft\\:flat",
                "generator-settings={\"biome\"\\:\"minecraft\\:the_void\",\"layers\"\\:[],\"features\"\\:false,\"lakes\"\\:false}",
                "gamemode=creative",
                "difficulty=peaceful",
                "spawn-protection=0",
                "spawn-animals=false",
                "spawn-monsters=false",
                "spawn-npcs=false",
                "generate-structures=true",
                "enable-command-block=true",
                "view-distance=8",
                "simulation-distance=8",
                "max-players=16",
                "enforce-secure-profile=false",
                "motd=Nexo Headless Test Server"
        ) + "\n";
        Files.writeString(runDir.resolve("server.properties"), properties, StandardCharsets.UTF_8);
    }

    private static void configureDeterministic(@NotNull MinecraftServer server) {
        applyDeterministicGameRules(server.getGameRules(), server);
        server.setDifficulty(Difficulty.PEACEFUL, true);
        server.setDifficultyLocked(true);

        ServerLevel overworld = server.overworld();
        overworld.setDayTime(FIXED_TIME);
        overworld.setWeatherParameters(1_000_000, 0, false, false);
        overworld.setDefaultSpawnPos(SPAWN_POS, 0.0F);
    }

    @SideExclusive(Side.CLIENT)
    private static void createClientVoidWorld(@NotNull Minecraft minecraft, @NotNull String levelId) {
        GameRules rules = new GameRules();
        applyDeterministicGameRules(rules, null);
        LevelSettings settings = new LevelSettings(levelId, GameType.CREATIVE, false, Difficulty.PEACEFUL, true, rules, WorldDataConfiguration.DEFAULT);
        WorldOptions options = new WorldOptions(0L, false, false);

        minecraft.createWorldOpenFlows().createFreshLevel(
                levelId,
                settings,
                options,
                registryAccess -> {
                    Registry<Biome> biomes = registryAccess.registryOrThrow(Registries.BIOME);
                    Holder.Reference<Biome> voidBiome = biomes.getHolderOrThrow(Biomes.THE_VOID);
                    FlatLevelSource chunkGenerator = new FlatLevelSource(new FlatLevelGeneratorSettings(Optional.empty(), voidBiome, List.of()));
                    Registry<DimensionType> dimTypes = registryAccess.registryOrThrow(Registries.DIMENSION_TYPE);
                    LevelStem overworldStem = new LevelStem(dimTypes.getHolderOrThrow(BuiltinDimensionTypes.OVERWORLD), chunkGenerator);
                    return new WorldDimensions(Map.of(LevelStem.OVERWORLD, overworldStem));
                },
                new TitleScreen()
        );
    }

    private static void resetVoidWorld(@NotNull MinecraftServer server) {
        configureDeterministic(server);
        ServerLevel overworld = server.overworld();
        for (Entity entity : overworld.getAllEntities()) {
            if (!(entity instanceof ServerPlayer)) {
                entity.discard();
            }
        }
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();
        for (int cx = -6; cx <= 6; cx++) {
            for (int cz = -6; cz <= 6; cz++) {
                if (!overworld.hasChunk(cx, cz)) {
                    continue;
                }
                LevelChunk chunk = overworld.getChunk(cx, cz);
                LevelChunkSection[] sections = chunk.getSections();
                for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
                    LevelChunkSection section = sections[sectionIndex];
                    if (section.hasOnlyAir()) {
                        continue;
                    }
                    int baseY = chunk.getSectionYFromSectionIndex(sectionIndex) << 4;
                    ChunkPos chunkPos = chunk.getPos();
                    for (int lx = 0; lx < 16; lx++) {
                        for (int ly = 0; ly < 16; ly++) {
                            for (int lz = 0; lz < 16; lz++) {
                                if (!section.getBlockState(lx, ly, lz).isAir()) {
                                    mutable.set(chunkPos.getMinBlockX() + lx, baseY + ly, chunkPos.getMinBlockZ() + lz);
                                    overworld.removeBlockEntity(mutable);
                                    overworld.setBlock(mutable, Blocks.AIR.defaultBlockState(), 3);
                                }
                            }
                        }
                    }
                }
            }
        }
        List<ServerPlayer> players = server.getPlayerList().getPlayers();
        for (int i = 0; i < players.size(); i++) {
            ServerPlayer player = players.get(i);
            player.setGameMode(GameType.CREATIVE);
            player.getInventory().clearContent();
            player.getInventory().selected = 0;
            player.removeAllEffects();
            player.setHealth(player.getMaxHealth());
            player.getFoodData().setFoodLevel(20);
            player.closeContainer();
            player.getAbilities().mayfly = true;
            player.getAbilities().flying = true;
            player.onUpdateAbilities();
            player.teleportTo(overworld, SPAWN_POS.getX() + 0.5 + (i * 3.0), SPAWN_POS.getY(), SPAWN_POS.getZ() + 0.5, 0.0F, 0.0F);
            player.setDeltaMovement(0.0, 0.0, 0.0);
            player.hurtMarked = true;
        }
    }

    private static void applyDeterministicGameRules(@NotNull GameRules rules, @Nullable MinecraftServer server) {
        rules.getRule(GameRules.RULE_DAYLIGHT).set(false, server);
        rules.getRule(GameRules.RULE_WEATHER_CYCLE).set(false, server);
        rules.getRule(GameRules.RULE_DOMOBSPAWNING).set(false, server);
        rules.getRule(GameRules.RULE_RANDOMTICKING).set(0, server);
        rules.getRule(GameRules.RULE_DOFIRETICK).set(false, server);
        rules.getRule(GameRules.RULE_DOINSOMNIA).set(false, server);
        rules.getRule(GameRules.RULE_DO_PATROL_SPAWNING).set(false, server);
        rules.getRule(GameRules.RULE_DO_TRADER_SPAWNING).set(false, server);
        rules.getRule(GameRules.RULE_MOBGRIEFING).set(false, server);
        rules.getRule(GameRules.RULE_KEEPINVENTORY).set(true, server);
        rules.getRule(GameRules.RULE_SENDCOMMANDFEEDBACK).set(false, server);
        rules.getRule(GameRules.RULE_DO_IMMEDIATE_RESPAWN).set(false, server);
    }

    private static void deleteDirectory(@NotNull Path path) {
        if (!Files.exists(path)) {
            return;
        }
        try (Stream<Path> walk = Files.walk(path)) {
            walk.sorted(Comparator.reverseOrder()).forEach(entry -> {
                try {
                    Files.deleteIfExists(entry);
                } catch (IOException ignored) {}
            });
        } catch (IOException ignored) {}
    }

    @SideExclusive(Side.CLIENT)
    private static boolean isOnTitleScreen() {
        Minecraft mc = Minecraft.getInstance();
        return mc.getOverlay() == null && mc.screen instanceof TitleScreen;
    }

    @SideExclusive(Side.CLIENT)
    private static void showTitleScreen() throws Exception {
        Minecraft mc = Minecraft.getInstance();
        mc.submit(() -> mc.setScreen(new TitleScreen())).get(15, TimeUnit.SECONDS);
    }

    @SideExclusive(Side.CLIENT)
    private static boolean isClientInWorld() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level != null && mc.player != null;
    }

    @SideExclusive(Side.CLIENT)
    private static boolean isClientInSingleplayerWorld() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level != null && mc.player != null && mc.getSingleplayerServer() != null;
    }

    @SideExclusive(Side.CLIENT)
    private static void resetIntegratedServerWorld() throws Exception {
        Minecraft mc = Minecraft.getInstance();
        MinecraftServer integrated = mc.getSingleplayerServer();
        if (integrated != null) {
            integrated.submit(() -> resetVoidWorld(integrated)).get(15, TimeUnit.SECONDS);
        }
    }

    @SideExclusive(Side.CLIENT)
    private static void prepareClientForTest(int width, int height, @NotNull NexoMinecraft nexo) throws Exception {
        Minecraft mc = Minecraft.getInstance();
        mc.submit(() -> {
            resetClientState(width, height);
            applyResolution(mc, width, height);
            mc.options.setCameraType(CameraType.FIRST_PERSON);
            mc.getToasts().clear();
            if (mc.level != null) {
                mc.setScreen(null);
                mc.particleEngine.setLevel(mc.level);
                nexo.clearParticles();
                mc.gui.getChat().clearMessages(true);
                if (mc.player != null) {
                    mc.player.tickCount = 0;
                    mc.player.getInventory().selected = 0;
                    mc.player.setYRot(0.0F);
                    mc.player.setXRot(0.0F);
                    mc.player.yRotO = 0.0F;
                    mc.player.xRotO = 0.0F;
                }
            }
        }).get(15, TimeUnit.SECONDS);
    }

    @SideExclusive(Side.CLIENT)
    private static void connectClientToServer(int serverPort) throws Exception {
        Minecraft mc = Minecraft.getInstance();
        mc.submit(() -> {
            if (mc.level != null) {
                mc.disconnect();
            }
            ConnectScreen.startConnecting(new TitleScreen(), mc, new ServerAddress("127.0.0.1", serverPort), new ServerData("Nexo Test Server", "127.0.0.1:" + serverPort, ServerData.Type.OTHER), false, null);
        }).get(15, TimeUnit.SECONDS);

        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(45);
        while (mc.level == null || mc.player == null) {
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Timed out connecting headless client to test server on port " + serverPort);
            }
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(50));
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }
    }

    @SideExclusive(Side.CLIENT)
    private static @NotNull String startClientTempVoidWorld() throws Exception {
        Minecraft mc = Minecraft.getInstance();
        String levelId = "nexo_test_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        mc.execute(() -> createClientVoidWorld(mc, levelId));
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(45);
        while (mc.level == null || mc.player == null || mc.getSingleplayerServer() == null) {
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Timed out creating temporary void world '" + levelId + "'");
            }
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(50));
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }
        MinecraftServer integrated = mc.getSingleplayerServer();
        if (integrated != null) {
            integrated.submit(() -> resetVoidWorld(integrated)).get(15, TimeUnit.SECONDS);
        }
        return levelId;
    }

    @SideExclusive(Side.CLIENT)
    private static void cleanupClientAfterTest(@Nullable String tempClientWorld) {
        try {
            Minecraft mc = Minecraft.getInstance();
            mc.execute(() -> {
                resetClientState(configuredWidth(), configuredHeight());
                mc.options.setCameraType(CameraType.FIRST_PERSON);
                if (mc.level != null) {
                    mc.level.disconnect();
                    mc.disconnect();
                }
                mc.setScreen(new TitleScreen());
            });
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(30);
            while (mc.level != null || mc.getSingleplayerServer() != null) {
                if (System.nanoTime() > deadline) {
                    break;
                }
                LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(50));
                if (Thread.interrupted()) {
                    throw new InterruptedException();
                }
            }
            if (tempClientWorld != null) {
                deleteDirectory(mc.getLevelSource().getBaseDir().resolve(tempClientWorld));
            }
        } catch (Exception exception) {
            NexoMinecraft.LOGGER.debug("Failed to clean up client after test", exception);
        }
    }

    private static int findFreePort() throws IOException {
        try (ServerSocket socket = new ServerSocket(0)) {
            return socket.getLocalPort();
        }
    }

    private static @NotNull String stackTrace(@NotNull Throwable throwable) {
        StringWriter writer = new StringWriter();
        throwable.printStackTrace(new PrintWriter(writer));
        return writer.toString();
    }

    public enum Role {
        ORCHESTRATOR,
        SERVER,
        CLIENT
    }

    @SideExclusive(Side.CLIENT)
    private record RenderState(
            int targetWidth, int targetHeight,
            boolean cameraOverride,
            double cameraX, double cameraY, double cameraZ,
            float cameraYaw, float cameraPitch, float cameraRoll,
            float fov,
            boolean renderHand,
            float backgroundRed, float backgroundGreen, float backgroundBlue
    ) {

        private @NotNull RenderState withResolution(int width, int height) {
            return new RenderState(width, height, this.cameraOverride, this.cameraX, this.cameraY, this.cameraZ, this.cameraYaw, this.cameraPitch, this.cameraRoll, this.fov, this.renderHand, this.backgroundRed, this.backgroundGreen, this.backgroundBlue);
        }

        private @NotNull RenderState withCamera(double x, double y, double z, float yaw, float pitch, float roll) {
            return new RenderState(this.targetWidth, this.targetHeight, true, x, y, z, yaw, pitch, roll, this.fov, this.renderHand, this.backgroundRed, this.backgroundGreen, this.backgroundBlue);
        }

        private @NotNull RenderState withFov(float value) {
            return new RenderState(this.targetWidth, this.targetHeight, this.cameraOverride, this.cameraX, this.cameraY, this.cameraZ, this.cameraYaw, this.cameraPitch, this.cameraRoll, value, this.renderHand, this.backgroundRed, this.backgroundGreen, this.backgroundBlue);
        }

        private @NotNull RenderState withRenderHand(boolean value) {
            return new RenderState(this.targetWidth, this.targetHeight, this.cameraOverride, this.cameraX, this.cameraY, this.cameraZ, this.cameraYaw, this.cameraPitch, this.cameraRoll, this.fov, value, this.backgroundRed, this.backgroundGreen, this.backgroundBlue);
        }

        private @NotNull RenderState withBackground(float r, float g, float b) {
            return new RenderState(this.targetWidth, this.targetHeight, this.cameraOverride, this.cameraX, this.cameraY, this.cameraZ, this.cameraYaw, this.cameraPitch, this.cameraRoll, this.fov, this.renderHand, r, g, b);
        }

        private static @NotNull RenderState defaults(int width, int height) {
            return new RenderState(width, height, false, 0.0, 64.0, 0.0, 0.0F, 0.0F, 0.0F, 70.0F, false, 0.0F, 0.0F, 0.0F);
        }

    }

    private record WorkerResult(boolean passed, @Nullable String error, long durationMs) {}

    private record TestOutcome(@NotNull Location location, boolean passed, @Nullable String error, long durationMs) {}

    @SideExclusive(Side.CLIENT)
    private static final class ClientState {

        private static final AtomicLong FRAME_COUNT = new AtomicLong();
        private static final Queue<Consumer<Minecraft>> RENDER_TASKS = new ConcurrentLinkedQueue<>();
        private static final AtomicReference<RenderState> STATE = new AtomicReference<>(RenderState.defaults(configuredWidth(), configuredHeight()));

    }

    private static final class WorkerProcess {

        private final @NotNull String label;
        private final @NotNull Process process;
        private final @NotNull BufferedWriter writer;

        WorkerProcess(@NotNull String label, @NotNull Process process) {
            this.label = label;
            this.process = process;
            this.writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8));
        }

        synchronized void send(@NotNull JsonObject msg) {
            if (!process.isAlive()) {
                return;
            }
            try {
                writer.write(GSON.toJson(msg));
                writer.newLine();
                writer.flush();
            } catch (IOException exception) {
                NexoMinecraft.LOGGER.debug("Failed to write IPC message to {}: {}", label, exception.getMessage());
            }
        }

        void stop() {
            if (!process.isAlive()) {
                return;
            }
            process.destroy();
            try {
                if (!process.waitFor(5, TimeUnit.SECONDS)) {
                    process.destroyForcibly();
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                process.destroyForcibly();
            }
        }

    }

    private static final class OrchestratorState {

        private final @NotNull Consumer<String> localSignalReceiver;
        private final @NotNull Map<String, CompletableFuture<WorkerProcess>> workerFutures = new ConcurrentHashMap<>();
        private final @NotNull Map<String, CompletableFuture<WorkerResult>> resultFutures = new ConcurrentHashMap<>();
        private final @NotNull List<WorkerProcess> allWorkers = new CopyOnWriteArrayList<>();

        OrchestratorState(@NotNull Consumer<String> localSignalReceiver) {
            this.localSignalReceiver = localSignalReceiver;
        }

        void reset() {
            workerFutures.clear();
            resultFutures.clear();
            allWorkers.clear();
        }

        void registerWorker(@NotNull WorkerProcess worker) {
            allWorkers.add(worker);
        }

        void broadcastSignal(@Nullable WorkerProcess exclude, @NotNull JsonObject message) {
            for (WorkerProcess peer : allWorkers) {
                if (peer != exclude) {
                    peer.send(message);
                }
            }
        }

        @NotNull CompletableFuture<WorkerProcess> expectWorker(@NotNull String label) {
            return workerFutures.computeIfAbsent(label, ignored -> new CompletableFuture<>());
        }

        @NotNull CompletableFuture<WorkerResult> expectResult(@NotNull Location test, @NotNull String label) {
            return resultFutures.computeIfAbsent(test + "@" + label, ignored -> new CompletableFuture<>());
        }

        void onMessage(@NotNull WorkerProcess worker, @NotNull JsonObject message) {
            switch (message.get("type").getAsString()) {
                case "hello" -> {
                    String role = message.get("role").getAsString();
                    int clientIndex = message.has("clientIndex") ? message.get("clientIndex").getAsInt() : -1;
                    String label = "server".equals(role) ? "server" : "client-" + clientIndex;
                    workerFutures.computeIfAbsent(label, ignored -> new CompletableFuture<>()).complete(worker);
                }
                case "result" -> {
                    Location test = Location.parse(message.get("test").getAsString());
                    boolean passed = message.get("passed").getAsBoolean();
                    String error = message.has("error") && !message.get("error").isJsonNull() ? message.get("error").getAsString() : null;
                    long durationMs = message.has("durationMs") ? message.get("durationMs").getAsLong() : 0L;
                    CompletableFuture<WorkerResult> future = resultFutures.remove(test + "@" + worker.label);
                    if (future == null) {
                        for (String key : resultFutures.keySet()) {
                            if (key.startsWith(test + "@")) {
                                future = resultFutures.remove(key);
                                break;
                            }
                        }
                    }
                    if (future != null) {
                        future.complete(new WorkerResult(passed, error, durationMs));
                    }
                }
                case "signal" -> {
                    this.localSignalReceiver.accept(message.get("test").getAsString() + "#" + message.get("key").getAsString());
                    broadcastSignal(worker, message);
                }
                default -> {}
            }
        }

    }

}
