package dev.lucaargolo.nexo.api.role.screen;

import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.render.Graphics2D;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.render.Renderer;
import dev.lucaargolo.nexo.api.render.util.BlendMode;
import dev.lucaargolo.nexo.api.render.util.CullMode;
import dev.lucaargolo.nexo.api.render.util.PrimitiveType;
import dev.lucaargolo.nexo.api.render.util.VertexLayout;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.util.Location;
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

    public sealed interface Inventory permits ItemInventory, FluidInventory {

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

    public record ItemInventory(
            @NotNull Target target,
            @NotNull String key,
            @NotNull SlotDistribution distribution,
            int slotWidth,
            int slotHeight,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) implements Inventory {

        public static final @NotNull Renderer<Graphics2D, Vault.Slot<?>> DEFAULT_RENDERER = defaultRenderer(18, 18);

        public ItemInventory {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(distribution, "distribution");
            if (slotWidth <= 0 || slotHeight <= 0) {
                throw new IllegalArgumentException("Slot dimensions must be positive");
            }
            if (slotRenderer == null) {
                slotRenderer = defaultRenderer(slotWidth, slotHeight);
            }
        }

        public ItemInventory(
                @NotNull Target target,
                @NotNull String key,
                @NotNull SlotDistribution distribution,
                int slotWidth,
                int slotHeight
        ) {
            this(target, key, distribution, slotWidth, slotHeight, defaultRenderer(slotWidth, slotHeight));
        }

        public ItemInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution) {
            this(target, key, distribution, 18, 18, DEFAULT_RENDERER);
        }

        public static @NotNull Renderer<Graphics2D, Vault.Slot<?>> defaultRenderer(int width, int height) {
            return (slot, graphics) -> {
                graphics.pushState();
                try {
                    graphics.bindMaterial(Material.untextured().withCullMode(CullMode.DISABLED));
                    graphics.color(0x37 / 255.0F, 0x37 / 255.0F, 0x37 / 255.0F, 1.0F);
                    graphics.fillRect(0, 0, width, 1);
                    graphics.fillRect(0, 0, 1, height);
                    graphics.color(1.0F, 1.0F, 1.0F, 1.0F);
                    graphics.fillRect(width - 1, 1, 1, height - 1);
                    graphics.fillRect(1, height - 1, width - 1, 1);
                    graphics.color(0x8B / 255.0F, 0x8B / 255.0F, 0x8B / 255.0F, 1.0F);
                    graphics.fillRect(1, 1, width - 2, height - 2);
                } finally {
                    graphics.popState();
                }
            };
        }

    }

    public record FluidInventory(
            @NotNull Target target,
            @NotNull String key,
            @NotNull SlotDistribution distribution,
            int slotWidth,
            int slotHeight,
            @Nullable Renderer<Graphics2D, Vault.Slot<?>> slotRenderer
    ) implements Inventory {

        public static final @NotNull Renderer<Graphics2D, Vault.Slot<?>> DEFAULT_RENDERER = defaultRenderer(18, 62);

        public FluidInventory {
            Objects.requireNonNull(target, "target");
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(distribution, "distribution");
            if (slotWidth <= 0 || slotHeight <= 0) {
                throw new IllegalArgumentException("Slot dimensions must be positive");
            }
            if (slotRenderer == null) {
                slotRenderer = defaultRenderer(slotWidth, slotHeight);
            }
        }

        public FluidInventory(
                @NotNull Target target,
                @NotNull String key,
                @NotNull SlotDistribution distribution,
                int slotWidth,
                int slotHeight
        ) {
            this(target, key, distribution, slotWidth, slotHeight, defaultRenderer(slotWidth, slotHeight));
        }

        public FluidInventory(@NotNull Target target, @NotNull String key, @NotNull SlotDistribution distribution) {
            this(target, key, distribution, 18, 62, DEFAULT_RENDERER);
        }

        public static @NotNull Renderer<Graphics2D, Vault.Slot<?>> defaultRenderer(int width, int height) {
            return (slot, graphics) -> {
                graphics.pushState();
                try {
                    graphics.bindMaterial(Material.untextured().withCullMode(CullMode.DISABLED));
                    graphics.color(0x37 / 255.0F, 0x37 / 255.0F, 0x37 / 255.0F, 1.0F);
                    graphics.fillRect(0, 0, width - 1, 1);
                    graphics.fillRect(0, 0, 1, height - 1);
                    graphics.color(1.0F, 1.0F, 1.0F, 1.0F);
                    graphics.fillRect(width - 1, 0, 1, height);
                    graphics.fillRect(0, height - 1, width, 1);
                    graphics.color(0x8B / 255.0F, 0x8B / 255.0F, 0x8B / 255.0F, 1.0F);
                    graphics.fillRect(1, 1, width - 2, height - 2);

                    int innerX = 1;
                    int innerY = 1;
                    int innerW = width - 2;
                    int innerH = height - 2;

                    if (slot.get() instanceof FluidUnit unit && unit.amount() > 0) {
                        @SuppressWarnings("unchecked")
                        Vault.Slot<FluidUnit> fluidSlot = (Vault.Slot<FluidUnit>) slot;
                        int capacity = fluidSlot.maxStackAmount(unit);
                        if (capacity <= 0) {
                            capacity = unit.divisor();
                        }
                        if (capacity > 0) {
                            int fluidH = (int) Math.round(Math.min(1.0, (double) unit.amount() / capacity) * innerH);
                            if (fluidH > 0) {
                                int fluidY = innerY + innerH - fluidH;
                                FluidBase fluid = unit.feature();
                                Location sprite = fluid.sprite();
                                int color = fluid.color(unit);
                                float a = ((color >> 24) & 0xFF) / 255.0F;
                                if (a == 0.0F) {
                                    a = 1.0F;
                                }
                                float r = ((color >> 16) & 0xFF) / 255.0F;
                                float g = ((color >> 8) & 0xFF) / 255.0F;
                                float b = (color & 0xFF) / 255.0F;

                                Material<Location> material = new Material<>(sprite, sprite, new float[]{r, g, b, a}, CullMode.DISABLED, BlendMode.ALPHA);
                                graphics.bindMaterial(material);

                                for (int tx = innerX; tx < innerX + innerW; tx += 16) {
                                    int drawW = Math.min(16, innerX + innerW - tx);
                                    float u0 = 0.0F;
                                    float u1 = drawW / 16.0F;
                                    int curY = innerY + innerH;
                                    while (curY > fluidY) {
                                        int drawH = Math.min(16, curY - fluidY);
                                        int y = curY - drawH;
                                        float v0 = (16.0F - drawH) / 16.0F;
                                        float v1 = 1.0F;
                                        graphics.begin(PrimitiveType.QUADS, VertexLayout.POSITION_TEX);
                                        graphics.vertex(tx, y + drawH, 0.0F, u0, v1);
                                        graphics.vertex(tx + drawW, y + drawH, 0.0F, u1, v1);
                                        graphics.vertex(tx + drawW, y, 0.0F, u1, v0);
                                        graphics.vertex(tx, y, 0.0F, u0, v0);
                                        graphics.end();
                                        curY -= drawH;
                                    }
                                }
                            }
                        }
                    }

                    graphics.bindMaterial(Material.untextured().withCullMode(CullMode.DISABLED));
                    graphics.color(0x80 / 255.0F, 0.0F, 0.0F, 1.0F);
                    for (int i = 1; i <= 9; i++) {
                        int tickY = innerY + innerH - (int) Math.round(i * innerH / 10.0);
                        int tickW = (i == 5) ? innerW : Math.min(7, innerW);
                        graphics.fillRect(innerX, tickY, tickW, 1);
                    }
                } finally {
                    graphics.popState();
                }
            };
        }

    }

}
