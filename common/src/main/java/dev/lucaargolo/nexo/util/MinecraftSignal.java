package dev.lucaargolo.nexo.util;

import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Orientation;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.NotNull;

public final class MinecraftSignal {


    //TODO: Replace these with proper api provided keys when those are available
    public static final @NotNull Key<Key.Signal> REDSTONE_WEAK = Key.create("minecraft", "redstone_weak");
    public static final @NotNull Key<Key.Signal> REDSTONE_STRONG = Key.create("minecraft", "redstone_strong");
    public static final @NotNull Key<Key.Signal> ANALOG = Key.create("minecraft", "analog");

    private MinecraftSignal() {

    }

    public static int toRedstone(float value) {
        if (Float.isNaN(value) || value <= 0.0F) {
            return 0;
        }
        return Math.clamp(Math.round(Math.clamp(value, 0.0F, 1.0F) * 15.0F), 0, 15);
    }

    public static float fromRedstone(int level) {
        return Math.clamp(level, 0, 15) / 15.0F;
    }

    public static @NotNull Direction toDirection(@NotNull Orientation orientation) {
        return switch (orientation) {
            case UP -> Direction.UP;
            case DOWN -> Direction.DOWN;
            case NORTH -> Direction.NORTH;
            case SOUTH -> Direction.SOUTH;
            case EAST -> Direction.EAST;
            case WEST -> Direction.WEST;
        };
    }

    public static @NotNull Orientation fromDirection(@NotNull Direction direction) {
        return switch (direction) {
            case UP -> Orientation.UP;
            case DOWN -> Orientation.DOWN;
            case NORTH -> Orientation.NORTH;
            case SOUTH -> Orientation.SOUTH;
            case EAST -> Orientation.EAST;
            case WEST -> Orientation.WEST;
        };
    }

}
