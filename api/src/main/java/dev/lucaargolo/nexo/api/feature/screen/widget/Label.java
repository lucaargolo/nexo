package dev.lucaargolo.nexo.api.feature.screen.widget;

import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Text;
import dev.lucaargolo.nexo.api.unit.screen.ScreenUnit;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public class Label extends Widget {

    private @NotNull Color color = Color.WHITE;
    private @NotNull Text text;

    public Label(float x, float y, @NotNull Text text) {
        super(x, y, 0.0F, 0.0F);
        this.text = text;
    }

    public @NotNull Color color() {
        return color;
    }

    public void color(@NotNull Color color) {
        this.color = Objects.requireNonNull(color, "color");
    }

    public @NotNull Text text() {
        return text;
    }

    public void text(@NotNull Text text) {
        this.text = text;
    }

    @Override
    public void render(@NotNull ScreenUnit<?> unit, @NotNull Graphics2D graphics) {
        graphics.pushState();
        graphics.pushMatrix();
        graphics.translate(x(), y());
        graphics.color(color);
        graphics.drawText(text, 0.0F, 0.0F);
        graphics.popMatrix();
        graphics.popState();
    }

    public void color(float r, float g, float b, float a) {
        this.color = Color.of(r, g, b, a);
    }

}
