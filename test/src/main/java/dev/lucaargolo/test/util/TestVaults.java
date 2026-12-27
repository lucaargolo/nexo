package dev.lucaargolo.test.util;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.VaultProvider;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.role.recipe.ShapedCraftingRole;
import dev.lucaargolo.nexo.api.role.recipe.ShapelessCraftingRole;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public final class TestVaults {

    private TestVaults() {
    }

    public static @NotNull ItemUnit emptyItem(@NotNull Nexo nexo) {
        ItemBase air = Objects.requireNonNull(nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", "air")), "Missing air item");
        return nexo.unit(air, 0);
    }

    public static @NotNull FluidUnit emptyFluid(@NotNull Nexo nexo) {
        FluidBase empty = Objects.requireNonNull(nexo.getFeature(Feature.Type.FLUID, Location.of("minecraft", "empty")), "Missing empty fluid");
        return nexo.unit(empty);
    }

    public static final class DataItemGridVault implements Vault.Grid<ItemUnit> {

        private final @NotNull DataProvider<?> provider;
        private final @NotNull DataBase<List<ItemUnit>> data;
        private final @NotNull ItemUnit empty;
        private final int width;
        private final int height;
        private final boolean allowInsert;
        private final boolean allowExtract;

        public DataItemGridVault(
                @NotNull Nexo nexo,
                @NotNull DataProvider<?> provider,
                @NotNull DataBase<List<ItemUnit>> data,
                int width,
                int height
        ) {
            this(nexo, provider, data, width, height, true, true);
        }

        public DataItemGridVault(
                @NotNull Nexo nexo,
                @NotNull DataProvider<?> provider,
                @NotNull DataBase<List<ItemUnit>> data,
                int width,
                int height,
                boolean allowInsert,
                boolean allowExtract
        ) {
            this.provider = provider;
            this.data = data;
            this.empty = emptyItem(nexo);
            this.width = width;
            this.height = height;
            this.allowInsert = allowInsert;
            this.allowExtract = allowExtract;
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty;
        }

        @Override
        public int width() {
            return this.width;
        }

        @Override
        public int height() {
            return this.height;
        }

        @Override
        public boolean canInsert() {
            return this.allowInsert;
        }

        @Override
        public boolean canExtract() {
            return this.allowExtract;
        }

        @Override
        public int maxStackAmount() {
            return 64;
        }

        @Override
        public @NotNull ItemUnit get(int slot) {
            Objects.checkIndex(slot, this.slots());
            return this.backingList().get(slot);
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, this.slots());
            List<ItemUnit> list = this.backingList();
            ItemUnit previous = list.set(slot, value);
            this.provider.setData(this.data, list);
            return previous;
        }

        private @NotNull List<ItemUnit> backingList() {
            List<ItemUnit> stored = this.provider.getData(this.data);
            int size = this.slots();
            List<ItemUnit> list = new ArrayList<>(size);
            if (stored != null) {
                for (int i = 0; i < Math.min(size, stored.size()); i++) {
                    ItemUnit item = stored.get(i);
                    list.add(item != null ? item : this.empty);
                }
            }
            while (list.size() < size) {
                list.add(this.empty);
            }
            return list;
        }

    }

    public static final class MemoryItemGridVault implements Vault.Grid<ItemUnit> {

        private final @NotNull ItemUnit empty;
        private final @NotNull ItemUnit[] slots;
        private final int width;
        private final int height;
        private final boolean allowInsert;
        private final boolean allowExtract;
        private final int maxStack;

        public MemoryItemGridVault(@NotNull Nexo nexo, int width, int height) {
            this(nexo, width, height, true, true, 64);
        }

        public MemoryItemGridVault(
                @NotNull Nexo nexo,
                int width,
                int height,
                boolean allowInsert,
                boolean allowExtract,
                int maxStack
        ) {
            this.empty = emptyItem(nexo);
            this.width = width;
            this.height = height;
            this.allowInsert = allowInsert;
            this.allowExtract = allowExtract;
            this.maxStack = maxStack;
            this.slots = new ItemUnit[width * height];
            for (int i = 0; i < this.slots.length; i++) {
                this.slots[i] = this.empty;
            }
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty;
        }

        @Override
        public int width() {
            return this.width;
        }

        @Override
        public int height() {
            return this.height;
        }

        @Override
        public boolean canInsert() {
            return this.allowInsert;
        }

        @Override
        public boolean canExtract() {
            return this.allowExtract;
        }

        @Override
        public int maxStackAmount() {
            return this.maxStack;
        }

        @Override
        public @NotNull ItemUnit get(int slot) {
            Objects.checkIndex(slot, this.slots.length);
            return this.slots[slot];
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, this.slots.length);
            ItemUnit previous = this.slots[slot];
            this.slots[slot] = value;
            return previous;
        }

    }

    public static final class MemoryFluidVault implements Vault.Slotted<FluidUnit> {

        private final @NotNull FluidUnit empty;
        private final @NotNull FluidUnit[] slots;
        private final int capacity;

        public MemoryFluidVault(@NotNull Nexo nexo, int slotCount, int capacity) {
            this.empty = emptyFluid(nexo);
            this.capacity = capacity;
            this.slots = new FluidUnit[slotCount];
            for (int i = 0; i < slotCount; i++) {
                this.slots[i] = this.empty;
            }
        }

        @Override
        public @NotNull FluidUnit empty() {
            return this.empty;
        }

        @Override
        public int slots() {
            return this.slots.length;
        }

        @Override
        public int maxStackAmount() {
            return this.capacity;
        }

        @Override
        public @NotNull FluidUnit get(int slot) {
            Objects.checkIndex(slot, this.slots.length);
            return this.slots[slot];
        }

        @Override
        public @NotNull FluidUnit set(int slot, @NotNull FluidUnit value) {
            Objects.checkIndex(slot, this.slots.length);
            FluidUnit previous = this.slots[slot];
            this.slots[slot] = value;
            return previous;
        }

    }

    public static final class CraftingResultVault implements Vault.Slotted<ItemUnit> {

        private final @NotNull Nexo nexo;
        private final @NotNull BlockUnit block;
        private final @NotNull Vault.Grid<ItemUnit> grid;
        private final @NotNull ItemUnit empty;

        public CraftingResultVault(@NotNull Nexo nexo, @NotNull BlockUnit block, @NotNull Vault.Grid<ItemUnit> grid) {
            this.nexo = nexo;
            this.block = block;
            this.grid = grid;
            this.empty = emptyItem(nexo);
        }

        @Override
        public @NotNull ItemUnit empty() {
            return this.empty;
        }

        @Override
        public int slots() {
            return 1;
        }

        @Override
        public int maxStackAmount() {
            return 64;
        }

        @Override
        public boolean canInsert() {
            return false;
        }

        @Override
        public boolean canInsert(int slot, @NotNull ItemUnit resource) {
            return false;
        }

        @Override
        public boolean canExtract() {
            return !this.isEmpty(0);
        }

        @Override
        public boolean canExtract(int slot) {
            Objects.checkIndex(slot, 1);
            return !this.isEmpty(0);
        }

        @Override
        public @NotNull ItemUnit get(int slot) {
            Objects.checkIndex(slot, 1);
            WorldUnit world = this.block.world();
            if (world == null) {
                return this.empty;
            }
            MemoryItemGridVault gridCopy = new MemoryItemGridVault(this.nexo, this.grid.width(), this.grid.height());
            for (int i = 0; i < this.grid.slots(); i++) {
                if (!this.grid.isEmpty(i)) {
                    gridCopy.set(i, this.grid.get(i).copy());
                }
            }
            MemoryItemGridVault previewOut = new MemoryItemGridVault(this.nexo, 1, 1);
            MapVaultProvider provider = new MapVaultProvider()
                    .put(ItemUnit.class, "grid", gridCopy)
                    .put(ItemUnit.class, "output", previewOut);
            Optional<RecipeUnit> match = findMatch(world, provider);
            if (match.isPresent() && match.get().craft(false)) {
                return previewOut.get(0);
            }
            return this.empty;
        }

        @Override
        public @NotNull ItemUnit set(int slot, @NotNull ItemUnit value) {
            Objects.checkIndex(slot, 1);
            return this.empty;
        }

        @Override
        public @NotNull ItemUnit clear(int slot) {
            Objects.checkIndex(slot, 1);
            return this.empty;
        }

        @Override
        public @NotNull ItemUnit remove(int slot) {
            return this.remove(slot, Integer.MAX_VALUE);
        }

        @Override
        public @NotNull ItemUnit remove(int slot, int amount) {
            Objects.checkIndex(slot, 1);
            if (amount <= 0) {
                return this.empty;
            }
            WorldUnit world = this.block.world();
            if (world == null) {
                return this.empty;
            }
            MemoryItemGridVault craftOut = new MemoryItemGridVault(this.nexo, 1, 1);
            MapVaultProvider provider = new MapVaultProvider()
                    .put(ItemUnit.class, "grid", this.grid)
                    .put(ItemUnit.class, "output", craftOut);
            Optional<RecipeUnit> match = findMatch(world, provider);
            if (match.isPresent() && match.get().craft(false)) {
                return craftOut.get(0);
            }
            return this.empty;
        }

        @Override
        public int extract(int slot, @NotNull ItemUnit value, int max, boolean simulate) {
            Objects.checkIndex(slot, 1);
            if (max <= 0 || Objects.equals(value, this.empty)) {
                return 0;
            }
            ItemUnit preview = this.get(0);
            if (Objects.equals(preview, this.empty) || !Objects.equals(preview, value)) {
                return 0;
            }
            if (simulate) {
                return Math.min(max, preview.amount());
            }
            ItemUnit crafted = this.remove(0, max);
            return Objects.equals(crafted, this.empty) ? 0 : crafted.amount();
        }

        private static @NotNull Optional<RecipeUnit> findMatch(@NotNull WorldUnit world, @NotNull VaultProvider provider) {
            Optional<RecipeUnit> shaped = world.findRecipe(ShapedCraftingRole.class, provider);
            return shaped.isPresent() ? shaped : world.findRecipe(ShapelessCraftingRole.class, provider);
        }

    }

    public static final class MapVaultProvider implements VaultProvider {

        private final @NotNull Map<@NotNull Class<?>, @NotNull Map<@NotNull String, Vault<?>>> map = new LinkedHashMap<>();

        @Override
        public @NotNull <U extends Unit<?>> Set<String> vaults(@NotNull Class<U> type) {
            Map<String, Vault<?>> typed = this.map.get(type);
            return typed != null ? Collections.unmodifiableSet(typed.keySet()) : Set.of();
        }

        @Override
        @SuppressWarnings("unchecked")
        public @Nullable <U extends Unit<?>> Vault<U> vault(@NotNull Class<U> type, @NotNull String key) {
            Map<String, Vault<?>> typed = this.map.get(type);
            return typed != null ? (Vault<U>) typed.get(key) : null;
        }

        public <U extends Unit<?>> @NotNull MapVaultProvider put(@NotNull Class<U> type, @NotNull String key, @NotNull Vault<U> vault) {
            this.map.computeIfAbsent(type, ignored -> new LinkedHashMap<>()).put(key, vault);
            return this;
        }

    }

}
