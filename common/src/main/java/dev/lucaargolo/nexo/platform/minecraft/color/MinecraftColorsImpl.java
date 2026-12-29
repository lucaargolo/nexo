package dev.lucaargolo.nexo.platform.minecraft.color;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.platform.minecraft.color.MinecraftColor;
import dev.lucaargolo.nexo.api.platform.minecraft.color.MinecraftColors;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItems;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Palette;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class MinecraftColorsImpl implements MinecraftColors {

    private final @NotNull MinecraftColorImpl white;
    private final @NotNull MinecraftColorImpl orange;
    private final @NotNull MinecraftColorImpl magenta;
    private final @NotNull MinecraftColorImpl lightBlue;
    private final @NotNull MinecraftColorImpl yellow;
    private final @NotNull MinecraftColorImpl lime;
    private final @NotNull MinecraftColorImpl pink;
    private final @NotNull MinecraftColorImpl gray;
    private final @NotNull MinecraftColorImpl lightGray;
    private final @NotNull MinecraftColorImpl cyan;
    private final @NotNull MinecraftColorImpl purple;
    private final @NotNull MinecraftColorImpl blue;
    private final @NotNull MinecraftColorImpl brown;
    private final @NotNull MinecraftColorImpl green;
    private final @NotNull MinecraftColorImpl red;
    private final @NotNull MinecraftColorImpl black;
    private final @NotNull List<@NotNull MinecraftColor> all;
    private final @NotNull Palette palette;
    private final @NotNull Map<@NotNull String, @NotNull MinecraftColorImpl> byName;
    private final @NotNull MinecraftColorImpl[] byId;

    public MinecraftColorsImpl(@NotNull NexoMinecraft nexo) {
        this.white = new MinecraftColorImpl(nexo, DyeColor.WHITE, MinecraftItems::whiteDye);
        this.orange = new MinecraftColorImpl(nexo, DyeColor.ORANGE, MinecraftItems::orangeDye);
        this.magenta = new MinecraftColorImpl(nexo, DyeColor.MAGENTA, MinecraftItems::magentaDye);
        this.lightBlue = new MinecraftColorImpl(nexo, DyeColor.LIGHT_BLUE, MinecraftItems::lightBlueDye);
        this.yellow = new MinecraftColorImpl(nexo, DyeColor.YELLOW, MinecraftItems::yellowDye);
        this.lime = new MinecraftColorImpl(nexo, DyeColor.LIME, MinecraftItems::limeDye);
        this.pink = new MinecraftColorImpl(nexo, DyeColor.PINK, MinecraftItems::pinkDye);
        this.gray = new MinecraftColorImpl(nexo, DyeColor.GRAY, MinecraftItems::grayDye);
        this.lightGray = new MinecraftColorImpl(nexo, DyeColor.LIGHT_GRAY, MinecraftItems::lightGrayDye);
        this.cyan = new MinecraftColorImpl(nexo, DyeColor.CYAN, MinecraftItems::cyanDye);
        this.purple = new MinecraftColorImpl(nexo, DyeColor.PURPLE, MinecraftItems::purpleDye);
        this.blue = new MinecraftColorImpl(nexo, DyeColor.BLUE, MinecraftItems::blueDye);
        this.brown = new MinecraftColorImpl(nexo, DyeColor.BROWN, MinecraftItems::brownDye);
        this.green = new MinecraftColorImpl(nexo, DyeColor.GREEN, MinecraftItems::greenDye);
        this.red = new MinecraftColorImpl(nexo, DyeColor.RED, MinecraftItems::redDye);
        this.black = new MinecraftColorImpl(nexo, DyeColor.BLACK, MinecraftItems::blackDye);
        this.all = List.of(
                this.white, this.orange, this.magenta, this.lightBlue,
                this.yellow, this.lime, this.pink, this.gray,
                this.lightGray, this.cyan, this.purple, this.blue,
                this.brown, this.green, this.red, this.black
        );
        this.palette = Palette.of(this.all.stream().map(MinecraftColor::color).toList());
        Map<@NotNull String, @NotNull MinecraftColorImpl> names = new HashMap<>();
        MinecraftColorImpl[] ids = new MinecraftColorImpl[this.all.size()];
        for (MinecraftColor color : this.all) {
            MinecraftColorImpl impl = (MinecraftColorImpl) color;
            names.put(impl.name(), impl);
            if (impl.id() >= 0 && impl.id() < ids.length) {
                ids[impl.id()] = impl;
            }
        }
        this.byName = Map.copyOf(names);
        this.byId = ids;
    }

    @Override
    public @NotNull MinecraftColor white() {
        return this.white;
    }

    @Override
    public @NotNull MinecraftColor orange() {
        return this.orange;
    }

    @Override
    public @NotNull MinecraftColor magenta() {
        return this.magenta;
    }

    @Override
    public @NotNull MinecraftColor lightBlue() {
        return this.lightBlue;
    }

    @Override
    public @NotNull MinecraftColor yellow() {
        return this.yellow;
    }

    @Override
    public @NotNull MinecraftColor lime() {
        return this.lime;
    }

    @Override
    public @NotNull MinecraftColor pink() {
        return this.pink;
    }

    @Override
    public @NotNull MinecraftColor gray() {
        return this.gray;
    }

    @Override
    public @NotNull MinecraftColor lightGray() {
        return this.lightGray;
    }

    @Override
    public @NotNull MinecraftColor cyan() {
        return this.cyan;
    }

    @Override
    public @NotNull MinecraftColor purple() {
        return this.purple;
    }

    @Override
    public @NotNull MinecraftColor blue() {
        return this.blue;
    }

    @Override
    public @NotNull MinecraftColor brown() {
        return this.brown;
    }

    @Override
    public @NotNull MinecraftColor green() {
        return this.green;
    }

    @Override
    public @NotNull MinecraftColor red() {
        return this.red;
    }

    @Override
    public @NotNull MinecraftColor black() {
        return this.black;
    }

    @Override
    public @NotNull List<@NotNull MinecraftColor> all() {
        return this.all;
    }

    @Override
    public @NotNull Palette palette() {
        return this.palette;
    }

    @Override
    public @Nullable MinecraftColor byName(@NotNull String name) {
        return this.byName.get(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public @Nullable MinecraftColor byId(int id) {
        if (id < 0 || id >= this.byId.length) {
            return null;
        }
        return this.byId[id];
    }

    @Override
    public @Nullable MinecraftColor fromDye(@Nullable ItemBase item) {
        if (item == null) {
            return null;
        }
        for (MinecraftColor color : this.all) {
            if (item.equals(color.dye())) {
                return color;
            }
        }
        return null;
    }

    @Override
    public @NotNull MinecraftColor nearest(@NotNull Color target) {
        MinecraftColor best = this.all.getFirst();
        float bestDistance = target.distanceOklab(best.color());
        for (int i = 1; i < this.all.size(); i++) {
            MinecraftColor candidate = this.all.get(i);
            float distance = target.distanceOklab(candidate.color());
            if (distance < bestDistance) {
                bestDistance = distance;
                best = candidate;
            }
        }
        return best;
    }

}
