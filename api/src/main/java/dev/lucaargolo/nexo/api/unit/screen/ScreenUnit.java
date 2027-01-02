package dev.lucaargolo.nexo.api.unit.screen;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.screen.ScreenBase;
import dev.lucaargolo.nexo.api.feature.screen.widget.Widget;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.input.Input;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.sound.SoundUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2f;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApiStatus.NonExtendable
public abstract class ScreenUnit<D> extends Unit<ScreenBase<D>> {

    private final @NotNull CopyOnWriteArrayList<@NotNull Widget> widgets = new CopyOnWriteArrayList<>();

    @ApiStatus.Internal
    protected ScreenUnit(@NotNull Nexo.Platform platform, @NotNull ScreenBase<D> feature, @Nullable Role role) {
        super(platform, feature, role);
    }

    public @NotNull List<@NotNull Widget> widgets() {
        return widgets;
    }

    public abstract @NotNull D data();

    public abstract @Nullable Unit<?> owner();

    public abstract @NotNull Vector2f mouse();

    public abstract int width();

    public abstract int height();

    public abstract boolean open(@NotNull EntityUnit entity, @NotNull D data, @Nullable Unit<?> owner);

    public boolean open(@NotNull EntityUnit entity, @NotNull D data) {
        return open(entity, data, null);
    }

    public boolean open(@NotNull EntityUnit entity, @Nullable Unit<?> owner) {
        return open(entity, feature.data().initial(), owner);
    }

    public boolean open(@NotNull EntityUnit entity) {
        return open(entity, feature.data().initial(), null);
    }

    public void render(@NotNull Graphics2D graphics) {
        feature.render(this, graphics);
        for (Widget widget : widgets) {
            widget.render(this, graphics);
        }
    }

    public void build() {
        widgets.clear();
        feature.build(this);
    }

    public boolean inputPressed(@NotNull Input input) {
        for (int i = widgets.size() - 1; i >= 0; i--) {
            if (widgets.get(i).inputPressed(this, input)) {
                return true;
            }
        }
        return false;
    }

    public boolean inputReleased(@NotNull Input input) {
        for (int i = widgets.size() - 1; i >= 0; i--) {
            if (widgets.get(i).inputReleased(this, input)) {
                return true;
            }
        }
        return false;
    }

    public boolean inputMove(@NotNull Input.Axis axis, float delta) {
        for (int i = widgets.size() - 1; i >= 0; i--) {
            if (widgets.get(i).inputMove(this, axis, delta)) {
                return true;
            }
        }
        return feature.inputMove(this, axis, delta);
    }

    public void addWidget(@NotNull Widget widget) {
        widgets.add(widget);
    }

    public void removeWidget(@NotNull Widget widget) {
        widgets.remove(widget);
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound, float volume, float pitch) {
        SoundBase resolved = sound.orElse(null);
        return resolved != null ? nexo.sounds().play(sound, resolved.channel(), volume, pitch, false) : null;
    }

    public @Nullable SoundUnit playSound(@NotNull Feature.Identity<? extends SoundBase> sound) {
        return playSound(sound, 1.0F, 1.0F);
    }

}
