package dev.lucaargolo.nexo.unit.test;

import dev.lucaargolo.nexo.MinecraftTestHandler;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.NexoException;
import dev.lucaargolo.nexo.api.feature.test.TestBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.test.TestUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.util.Side;
import dev.lucaargolo.nexo.api.util.SideExclusive;
import dev.lucaargolo.nexo.feature.screen.MinecraftScreen;
import dev.lucaargolo.nexo.input.GlfwKeyConversions;
import dev.lucaargolo.nexo.mixed.UnitCacheMixed;
import dev.lucaargolo.nexo.unit.screen.MinecraftScreenUnit;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;
import org.lwjgl.glfw.GLFW;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class MinecraftTestUnit extends TestUnit {

    private final @NotNull NexoMinecraft minecraftNexo;
    private final @NotNull Side side;
    private final @Nullable MinecraftServer server;
    private final int clientIndex;
    private final @NotNull MinecraftTestHandler handler;

    public MinecraftTestUnit(@NotNull NexoMinecraft nexo, @NotNull TestBase feature, @NotNull Side side, @NotNull MinecraftTestHandler handler) {
        this(nexo, feature, side, null, -1, handler);
    }

    public MinecraftTestUnit(@NotNull NexoMinecraft nexo, @NotNull TestBase feature, @NotNull MinecraftServer server, @NotNull MinecraftTestHandler handler) {
        this(nexo, feature, Side.SERVER, server, -1, handler);
    }

    public MinecraftTestUnit(@NotNull NexoMinecraft nexo, @NotNull TestBase feature, int clientIndex, @NotNull MinecraftTestHandler handler) {
        this(nexo, feature, Side.CLIENT, null, clientIndex, handler);
    }

    private MinecraftTestUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull TestBase feature,
            @NotNull Side side,
            @Nullable MinecraftServer server,
            int clientIndex,
            @NotNull MinecraftTestHandler handler
    ) {
        super(nexo.minecraft(), feature);
        this.minecraftNexo = nexo;
        this.side = side;
        this.server = server;
        this.clientIndex = clientIndex;
        this.handler = handler;
    }

    @Override
    public @NotNull Side side() {
        return side;
    }

    @Override
    public int clientIndex() {
        return clientIndex;
    }

    @Override
    public void signal(@NotNull String key) {
        handler.sendSignal(location(), Objects.requireNonNull(key, "key"));
    }

    @Override
    public void await(@NotNull String key, @NotNull Duration timeout) {
        handler.awaitSignal(location(), Objects.requireNonNull(key, "key"), Objects.requireNonNull(timeout, "timeout"));
    }

    @Override
    public @Nullable WorldUnit world() {
        if (server != null) {
            return onServerThread(server, () -> minecraftNexo.levelToUnit(server.overworld()));
        }
        if (clientIndex >= 0) {
            return clientWorld();
        }
        return null;
    }

    @Override
    public @Nullable WorldUnit world(@NotNull Location location) {
        if (server == null) {
            WorldUnit current = world();
            return current != null && current.feature().location().equals(location) ? current : null;
        }
        return onServerThread(server, () -> {
            ServerLevel level = server.getLevel(ResourceKey.create(Registries.DIMENSION, NexoMinecraft.rl(location)));
            return level == null ? null : minecraftNexo.levelToUnit(level);
        });
    }

    @Override
    public @NotNull List<@NotNull EntityUnit> players() {
        if (server != null) {
            return onServerThread(server, () -> {
                List<ServerPlayer> serverPlayers = server.getPlayerList().getPlayers();
                List<EntityUnit> units = new ArrayList<>(serverPlayers.size());
                for (ServerPlayer player : serverPlayers) {
                    units.add(minecraftNexo.entityToUnit(player));
                }
                return List.copyOf(units);
            });
        }
        if (clientIndex >= 0) {
            EntityUnit player = clientPlayer();
            return player != null ? List.of(player) : List.of();
        }
        return List.of();
    }

    @Override
    public @Nullable EntityUnit player() {
        if (clientIndex >= 0) {
            return clientPlayer();
        }
        List<EntityUnit> list = players();
        return list.isEmpty() ? null : list.getFirst();
    }

    @Override
    public @Nullable ScreenUnit<?> screen() {
        requireClient("screen");
        return clientScreen();
    }

    @Override
    public <D> void openScreen(@NotNull ScreenUnit<D> screen, @Nullable Unit<?> owner, @Nullable D data) {
        requireClient("openScreen");
        clientOpenScreen(screen, owner, data);
    }

    @Override
    public void closeScreen() {
        requireClient("closeScreen");
        clientCloseScreen();
    }

    @Override
    public void waitTicks(int ticks) {
        if (ticks <= 0) {
            return;
        }
        if (server != null) {
            int target = server.getTickCount() + ticks;
            server.execute(() -> server.tickRateManager().requestGameToSprint(ticks));
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(Math.max(15, ticks / 5L));
            while (server.getTickCount() < target) {
                if (System.nanoTime() > deadline) {
                    server.execute(() -> server.tickRateManager().stopSprinting());
                    throw new AssertionError("Timed out waiting for " + ticks + " server ticks");
                }
                sleepQuietly(2);
            }
            return;
        }
        requireClient("waitTicks");
        long target = handler.clientTickCount() + ticks;
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(Math.max(15, ticks / 5L));
        while (handler.clientTickCount() < target) {
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Timed out waiting for " + ticks + " client ticks");
            }
            sleepQuietly(5);
        }
    }

    @Override
    public void waitFrames(int frames) {
        requireClient("waitFrames");
        clientWaitFrames(frames);
    }

    @Override
    public void waitUntil(@NotNull BooleanSupplier condition, @NotNull Duration timeout) {
        long deadline = System.nanoTime() + timeout.toNanos();
        boolean sprinting = false;
        try {
            while (true) {
                boolean met;
                if (server != null) {
                    met = onServerThread(server, condition::getAsBoolean);
                } else if (clientIndex >= 0) {
                    met = onClientThread(condition::getAsBoolean);
                } else {
                    met = condition.getAsBoolean();
                }
                if (met) {
                    return;
                }
                if (System.nanoTime() > deadline) {
                    throw new AssertionError("Timed out waiting for condition after " + timeout);
                }
                if (server != null) {
                    sprinting = true;
                    server.execute(() -> {
                        if (!server.tickRateManager().isSprinting()) {
                            server.tickRateManager().requestGameToSprint(10);
                        }
                    });
                }
                sleepQuietly(5);
            }
        } finally {
            if (sprinting && server != null) {
                server.execute(() -> server.tickRateManager().stopSprinting());
            }
        }
    }

    @Override
    public void setCamera(double x, double y, double z, float yaw, float pitch, float roll) {
        requireClient("setCamera");
        clientSetCamera(x, y, z, yaw, pitch, roll);
    }

    @Override
    public void setFov(float fov) {
        requireClient("setFov");
        clientSetFov(fov);
    }

    @Override
    public void setPerspective(@NotNull Perspective perspective) {
        requireClient("setPerspective");
        clientSetPerspective(perspective);
    }

    @Override
    public void setRenderHand(boolean renderHand) {
        requireClient("setRenderHand");
        clientSetRenderHand(renderHand);
    }

    @Override
    public void setBackgroundColor(float r, float g, float b) {
        requireClient("setBackgroundColor");
        clientSetBackgroundColor(r, g, b);
    }

    @Override
    public void pressKey(@NotNull Input.Key key) {
        requireClient("pressKey");
        clientPressKey(key);
    }

    @Override
    public void moveMouse(float x, float y) {
        requireClient("moveMouse");
        clientMoveMouse(x, y);
    }

    @Override
    public void click(float x, float y) {
        requireClient("click");
        clientClick(x, y);
    }

    @Override
    public void interactBlock(@NotNull Vector3i position) {
        requireClient("interactBlock");
        clientInteractBlock(position);
    }

    @Override
    public void runCommand(@NotNull String command) {
        String normalized = command.startsWith("/") ? command.substring(1) : command;
        if (server != null) {
            onServerThread(server, () -> {
                try {
                    server.getCommands().getDispatcher().execute(normalized, server.createCommandSourceStack());
                    return null;
                } catch (Exception exception) {
                    throw new NexoException("Server command failed: " + command, exception);
                }
            });
            return;
        }
        requireClient("runCommand");
        clientRunCommand(normalized);
    }

    @Override
    public @NotNull Image screenshot() {
        requireClient("screenshot");
        return clientScreenshot();
    }

    private void requireClient(@NotNull String operation) {
        if (clientIndex < 0) {
            throw new IllegalStateException("TestUnit." + operation + "() is only available in a client test");
        }
    }

    @SideExclusive(Side.CLIENT)
    private @Nullable WorldUnit clientWorld() {
        return onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            return mc.level == null ? null : minecraftNexo.levelToUnit(mc.level);
        });
    }

    @SideExclusive(Side.CLIENT)
    private @Nullable EntityUnit clientPlayer() {
        return onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            return mc.player == null ? null : minecraftNexo.entityToUnit(mc.player);
        });
    }

    @SideExclusive(Side.CLIENT)
    private @Nullable ScreenUnit<?> clientScreen() {
        return onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen == null) {
                return null;
            }
            UnitCacheMixed cache = (UnitCacheMixed) mc.screen;
            return cache.nexo$getUnit() instanceof ScreenUnit<?> unit ? unit : null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private <D> void clientOpenScreen(@NotNull ScreenUnit<D> screen, @Nullable Unit<?> owner, @Nullable D data) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (MinecraftScreen.isDynamicScreen(screen.feature()) && mc.getSingleplayerServer() != null && mc.player != null) {
                MinecraftServer integrated = mc.getSingleplayerServer();
                UUID playerId = mc.player.getUUID();
                integrated.execute(() -> {
                    ServerPlayer serverPlayer = integrated.getPlayerList().getPlayer(playerId);
                    if (serverPlayer != null) {
                        openScreenFor(screen, minecraftNexo.entityToUnit(serverPlayer), owner, data);
                    }
                });
                return null;
            }
            EntityUnit player = mc.player != null ? minecraftNexo.entityToUnit(mc.player) : null;
            if (player != null) {
                openScreenFor(screen, player, owner, data);
            } else if (screen instanceof MinecraftScreenUnit<D> minecraftScreenUnit) {
                MinecraftScreen.ScreenCrafter<D> crafter = minecraftScreenUnit.get();
                if (crafter == null) {
                    throw new IllegalStateException("Cannot open screen " + screen.feature().location() + " without a loaded player or client screen crafter");
                }
                D resolvedData = data != null ? data : screen.feature().data().initial();
                mc.setScreen(crafter.craft(new MinecraftScreen.ScreenParameters<>(null, null, Component.translatable(screen.feature().languageKey()), resolvedData, owner)));
            } else {
                throw new IllegalStateException("Cannot open screen " + screen.feature().location() + " without a loaded player or client screen crafter");
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientCloseScreen() {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null) {
                mc.screen.onClose();
            } else {
                mc.setScreen(null);
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientWaitFrames(int frames) {
        if (frames <= 0) {
            return;
        }
        long target = MinecraftTestHandler.frameCount() + frames;
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(15);
        while (MinecraftTestHandler.frameCount() < target) {
            if (System.nanoTime() > deadline) {
                throw new AssertionError("Timed out waiting for " + frames + " rendered frames");
            }
            sleepQuietly(10);
        }
    }

    @SideExclusive(Side.CLIENT)
    private void clientSetCamera(double x, double y, double z, float yaw, float pitch, float roll) {
        onClientThread(() -> {
            MinecraftTestHandler.setCamera(x, y, z, yaw, pitch, roll);
            LocalPlayer player = Minecraft.getInstance().player;
            if (player != null) {
                double feetY = y - player.getEyeHeight();
                player.setPos(x, feetY, z);
                player.xo = x;
                player.yo = feetY;
                player.zo = z;
                player.setYRot(yaw);
                player.setXRot(pitch);
                player.yRotO = yaw;
                player.xRotO = pitch;
                player.yHeadRot = yaw;
                player.yHeadRotO = yaw;
                player.yBodyRot = yaw;
                player.yBodyRotO = yaw;
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientSetFov(float fov) {
        onClientThread(() -> {
            MinecraftTestHandler.setFov(fov);
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientSetPerspective(@NotNull Perspective perspective) {
        onClientThread(() -> {
            CameraType type = switch (perspective) {
                case FIRST_PERSON -> CameraType.FIRST_PERSON;
                case THIRD_PERSON_BACK -> CameraType.THIRD_PERSON_BACK;
                case THIRD_PERSON_FRONT -> CameraType.THIRD_PERSON_FRONT;
            };
            Minecraft.getInstance().options.setCameraType(type);
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientSetRenderHand(boolean renderHand) {
        onClientThread(() -> {
            MinecraftTestHandler.setRenderHand(renderHand);
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientSetBackgroundColor(float r, float g, float b) {
        onClientThread(() -> {
            MinecraftTestHandler.setBackgroundColor(r, g, b);
            Minecraft.getInstance().getToasts().clear();
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientPressKey(@NotNull Input.Key key) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            int glfwKey = GlfwKeyConversions.code(key);
            if (mc.screen != null && glfwKey != GLFW.GLFW_KEY_UNKNOWN) {
                mc.screen.keyPressed(glfwKey, 0, 0);
                mc.screen.keyReleased(glfwKey, 0, 0);
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientMoveMouse(float x, float y) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null) {
                mc.screen.mouseMoved(x, y);
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientClick(float x, float y) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.screen != null) {
                mc.screen.mouseClicked(x, y, GLFW.GLFW_MOUSE_BUTTON_LEFT);
                mc.screen.mouseReleased(x, y, GLFW.GLFW_MOUSE_BUTTON_LEFT);
            }
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientInteractBlock(@NotNull Vector3i position) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.gameMode == null) {
                throw new IllegalStateException("Cannot interact with block without a loaded client player");
            }
            BlockPos blockPos = new BlockPos(position.x, position.y, position.z);
            mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, new BlockHitResult(Vec3.atCenterOf(blockPos), Direction.UP, blockPos, false));
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private void clientRunCommand(@NotNull String normalized) {
        onClientThread(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) {
                throw new IllegalStateException("Cannot run command without a connected client player");
            }
            mc.player.connection.sendCommand(normalized);
            return null;
        });
    }

    @SideExclusive(Side.CLIENT)
    private @NotNull Image clientScreenshot() {
        waitFrames(2);
        return awaitFuture(MinecraftTestHandler.captureScreenshot(), "screenshot capture");
    }

    private static <T> T onServerThread(@NotNull MinecraftServer server, @NotNull Supplier<T> supplier) {
        if (server.isSameThread()) {
            return supplier.get();
        }
        return awaitFuture(server.submit(supplier), "server thread");
    }

    @SideExclusive(Side.CLIENT)
    private static <T> T onClientThread(@NotNull Supplier<T> supplier) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.isSameThread()) {
            return supplier.get();
        }
        return awaitFuture(mc.submit(supplier), "client thread");
    }

    private static <D> void openScreenFor(@NotNull ScreenUnit<D> screen, @NotNull EntityUnit player, @Nullable Unit<?> owner, @Nullable D data) {
        if (data != null) {
            screen.open(player, data, owner);
        } else if (owner != null) {
            screen.open(player, owner);
        } else {
            screen.open(player);
        }
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new NexoException("Test thread interrupted", exception);
        }
    }

    private static <T> T awaitFuture(@NotNull CompletableFuture<T> future, @NotNull String label) {
        try {
            return future.get(30, TimeUnit.SECONDS);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new NexoException("Interrupted waiting for " + label, exception);
        } catch (TimeoutException exception) {
            throw new NexoException("Timed out waiting for " + label, exception);
        } catch (ExecutionException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof RuntimeException runtime) {
                throw runtime;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw new NexoException("Task failed on " + label, cause);
        }
    }

}
