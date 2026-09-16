package dev.lucaargolo.nexo.api.role.screen;

import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.role.Role;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector2i;

import java.util.List;
import java.util.Objects;

public record InventoryRole(@NotNull List<@NotNull Inventory> inventories) implements Role {

    public InventoryRole {
        inventories = List.copyOf(Objects.requireNonNull(inventories, "inventories"));
    }

    public InventoryRole(@NotNull Inventory... inventories) {
        this(List.of(inventories));
    }

    public enum Target {
        ENTITY,
        OWNER
    }

    public interface Inventory {

        @NotNull Target target();

        @NotNull String key();

        @NotNull SlotDistribution distribution();

        int slotWidth();

        int slotHeight();

        default @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer() {
            return null;
        }

        default @NotNull Vector2i position(int index, int slotCount) {
            if (slotCount < 0) {
                throw new IllegalArgumentException("Slot count must not be negative");
            }
            if (index < 0 || index >= slotCount) {
                throw new IndexOutOfBoundsException("Slot index " + index + " outside slot count " + slotCount);
            }
            return Objects.requireNonNull(distribution().position(index, slotCount, slotWidth(), slotHeight()), "Slot distribution returned null");
        }

    }

    public record ItemInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution, int slotWidth, int slotHeight, @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer) implements Inventory {

        public ItemInventory {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(distribution, "distribution");
            if (slotWidth <= 0 || slotHeight <= 0) {
                throw new IllegalArgumentException("Slot dimensions must be positive");
            }
        }

        public ItemInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution, int slotWidth, int slotHeight) {
            this(target, key, distribution, slotWidth, slotHeight, null);
        }

        public ItemInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution) {
            this(target, key, distribution, 18, 18, null);
        }

    }

    public record FluidInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution, int slotWidth, int slotHeight, @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer) implements Inventory {

        public FluidInventory {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(distribution, "distribution");
            if (slotWidth <= 0 || slotHeight <= 0) {
                throw new IllegalArgumentException("Slot dimensions must be positive");
            }
        }

        public FluidInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution, int slotWidth, int slotHeight) {
            this(target, key, distribution, slotWidth, slotHeight, null);
        }

        public FluidInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution) {
            this(target, key, distribution, 18, 62, null);
        }

    }

    @FunctionalInterface
    public interface SlotDistribution {

        @NotNull Vector2i position(int index, int slotCount, int slotWidth, int slotHeight);

        default @NotNull SlotDistribution margin(int x, int y) {
            return (index, slotCount, width, height) -> {
                Vector2i position = position(index, slotCount, width, height);
                return new Vector2i(position.x() + x, position.y() + y);
            };
        }

        static @NotNull SlotDistribution row() {
            return row(0);
        }

        static @NotNull SlotDistribution row(int padding) {
            if (padding < 0) {
                throw new IllegalArgumentException("Padding must not be negative");
            }
            return (index, slotCount, slotWidth, slotHeight) -> new Vector2i(index * (slotWidth + padding), 0);
        }

        static @NotNull SlotDistribution column() {
            return column(0);
        }

        static @NotNull SlotDistribution column(int padding) {
            if (padding < 0) {
                throw new IllegalArgumentException("Padding must not be negative");
            }
            return (index, slotCount, slotWidth, slotHeight) -> new Vector2i(0, index * (slotHeight + padding));
        }

        static @NotNull SlotDistribution grid(int columns) {
            return grid(columns, 0, 0);
        }

        static @NotNull SlotDistribution grid(int columns, int horizontalPadding, int verticalPadding) {
            if (columns <= 0) {
                throw new IllegalArgumentException("Grid columns must be positive");
            }
            if (horizontalPadding < 0 || verticalPadding < 0) {
                throw new IllegalArgumentException("Padding must not be negative");
            }
            return (index, slotCount, slotWidth, slotHeight) -> {
                int column = index % columns;
                int row = index / columns;
                return new Vector2i(
                        column * (slotWidth + horizontalPadding),
                        row * (slotHeight + verticalPadding)
                );
            };
        }

    }

}
