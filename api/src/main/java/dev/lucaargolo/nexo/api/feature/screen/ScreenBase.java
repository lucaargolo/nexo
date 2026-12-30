package dev.lucaargolo.nexo.api.feature.screen;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public abstract class ScreenBase<D> extends Feature<ScreenBase<D>, ScreenUnit<D>> implements Renderer<Graphics2D, ScreenUnit<D>> {

    private final @NotNull Feature.Identity<? extends DataBase<D>> data;

    public ScreenBase(@NotNull Feature.Identity<?> identity, @NotNull Feature.Identity<? extends DataBase<D>> data) {
        super(identity);
        this.data = data;
    }

    public ScreenBase(@NotNull Feature.Identity<?> identity, @NotNull Supplier<Role> role, @NotNull Feature.Identity<? extends DataBase<D>> data) {
        super(identity, role);
        this.data = data;
    }

    public final @NotNull DataBase<D> data() {
        return data.get();
    }

    @Override
    public final @NotNull Type<ScreenBase<D>, ScreenUnit<D>> type() {
        return Type.screen();
    }

    @Override
    public void render(@NotNull ScreenUnit<D> unit, @NotNull Graphics2D graphics2D) {}

    public final @NotNull Feature.Identity<? extends DataBase<D>> dataIdentity() {
        return data;
    }

    public void build(@NotNull ScreenUnit<D> unit) {}

    public void onOpen(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner) {}

    public void onClose(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner) {}

    public boolean inputPressed(@NotNull ScreenUnit<D> unit, @NotNull Input input) {
        return false;
    }

    public boolean inputReleased(@NotNull ScreenUnit<D> unit, @NotNull Input input) {
        return false;
    }

    public boolean inputMove(@NotNull ScreenUnit<D> unit, @NotNull Input.Axis axis, float delta) {
        return false;
    }

}
