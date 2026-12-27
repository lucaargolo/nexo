package dev.lucaargolo.nexo.api.unit.test;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.SideProvider;
import dev.lucaargolo.nexo.api.feature.test.TestBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.render.image.Image;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.time.Duration;
import java.util.List;
import java.util.function.BooleanSupplier;

@ApiStatus.NonExtendable
public abstract class TestUnit extends Unit<TestBase> implements SideProvider {

    @ApiStatus.Internal
    protected TestUnit(@NotNull Nexo nexo, @NotNull TestBase feature) {
        super(nexo, feature, feature.role());
    }

    public @NotNull Location location() {
        return feature.location();
    }

    public abstract void signal(@NotNull String key);

    public abstract void await(@NotNull String key, @NotNull Duration timeout);

    public void await(@NotNull String key) {
        await(key, Duration.ofSeconds(15));
    }

    public abstract int clientIndex();

    public abstract @Nullable WorldUnit world();

    public abstract @Nullable WorldUnit world(@NotNull Location location);

    public abstract @NotNull List<@NotNull EntityUnit> players();

    public abstract @Nullable EntityUnit player();

    public @NotNull EntityUnit player(int index) {
        List<EntityUnit> list = players();
        if (index < 0 || index >= list.size()) {
            throw new AssertionError("Expected player at index " + index + ", but only " + list.size() + " player(s) connected");
        }
        return list.get(index);
    }

    public abstract @Nullable ScreenUnit<?> screen();

    public abstract <D> void openScreen(@NotNull ScreenUnit<D> screen, @Nullable Unit<?> owner, @Nullable D data);

    public <D> void openScreen(@NotNull ScreenUnit<D> screen) {
        openScreen(screen, null, null);
    }

    public abstract void closeScreen();

    public abstract void waitTicks(int ticks);

    public abstract void waitFrames(int frames);

    public abstract void waitUntil(@NotNull BooleanSupplier condition, @NotNull Duration timeout);

    public void waitUntil(@NotNull BooleanSupplier condition) {
        waitUntil(condition, Duration.ofSeconds(15));
    }

    public void setCamera(double x, double y, double z, float yaw, float pitch) {
        setCamera(x, y, z, yaw, pitch, 0.0F);
    }

    public abstract void setCamera(
            double x,
            double y,
            double z,
            float yaw,
            float pitch,
            float roll
    );

    public abstract void setFov(float fov);

    public abstract void setPerspective(@NotNull Perspective perspective);

    public abstract void setRenderHand(boolean renderHand);

    public abstract void setBackgroundColor(float r, float g, float b);

    public abstract void pressKey(@NotNull Input.Key key);

    public abstract void moveMouse(float x, float y);

    public abstract void click(float x, float y);

    public abstract void interactBlock(@NotNull Vector3i position);

    public abstract void runCommand(@NotNull String command);

    public abstract @NotNull Image screenshot();

    public enum Perspective {
        FIRST_PERSON,
        THIRD_PERSON_BACK,
        THIRD_PERSON_FRONT
    }

}
