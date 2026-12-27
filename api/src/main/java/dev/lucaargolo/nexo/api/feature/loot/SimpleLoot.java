package dev.lucaargolo.nexo.api.feature.loot;

import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;

public class SimpleLoot extends LootBase {

    private final @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<LootUnit, Vault.Slotted<?>>>> vaults;
    private final @NotNull List<@NotNull Tag> tags;
    private final @NotNull List<@NotNull DataBase<?>> initialData;
    private final @NotNull List<@NotNull LootPool> pools;
    private final @Nullable GenerateAction generator;

    protected SimpleLoot(
            @NotNull Supplier<Role> role,
            @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<LootUnit, Vault.Slotted<?>>>> vaults,
            @NotNull List<@NotNull Tag> tags,
            @NotNull List<@NotNull DataBase<?>> initialData,
            @NotNull List<@NotNull LootPool> pools,
            @Nullable GenerateAction generator
    ) {
        super(role);
        this.vaults = vaults;
        this.tags = List.copyOf(tags);
        this.initialData = List.copyOf(initialData);
        this.pools = List.copyOf(pools);
        this.generator = generator;
    }

    public @NotNull List<@NotNull LootPool> pools() {
        return this.pools;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <U extends Unit<?>> @NotNull Map<String, Function<LootUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
        Map<String, Function<LootUnit, Vault.Slotted<?>>> typed = this.vaults.get(type);
        if (typed == null || typed.isEmpty()) {
            return Map.of();
        }
        Map<String, Function<LootUnit, Vault.Slotted<U>>> result = new LinkedHashMap<>();
        typed.forEach((key, factory) -> result.put(key, unit -> (Vault.Slotted<U>) factory.apply(unit)));
        return Collections.unmodifiableMap(result);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return this.initialData;
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    @Override
    public boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
        Objects.requireNonNull(loot, "loot");
        Objects.requireNonNull(random, "random");
        boolean generated = false;
        for (LootPool pool : this.pools) {
            if (pool.generate(loot, world, random, simulate)) {
                generated = true;
            }
        }
        if (this.generator != null && this.generator.generate(loot, world, random, simulate)) {
            generated = true;
        }
        return generated;
    }

    public static @NotNull Builder builder() {
        return new Builder(() -> null);
    }

    public static @NotNull Builder builder(@NotNull Supplier<Role> role) {
        return new Builder(Objects.requireNonNull(role, "role"));
    }

    @FunctionalInterface
    public interface GenerateAction {

        boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate);

    }

    public static final class Builder {

        private final @NotNull Supplier<Role> role;
        private final @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<LootUnit, Vault.Slotted<?>>>> vaults = new LinkedHashMap<>();
        private final @NotNull List<@NotNull Tag> tags = new ArrayList<>();
        private final @NotNull List<@NotNull DataBase<?>> initialData = new ArrayList<>();
        private final @NotNull List<@NotNull LootPool> pools = new ArrayList<>();
        private @Nullable GenerateAction generator;

        private Builder(@NotNull Supplier<Role> role) {
            this.role = role;
        }

        public <U extends Unit<?>> @NotNull Builder vault(
                @NotNull Class<U> type,
                @NotNull String key,
                @NotNull Function<@NotNull LootUnit, Vault.@NotNull Slotted<U>> factory
        ) {
            Objects.requireNonNull(type, "type");
            Objects.requireNonNull(key, "key");
            Objects.requireNonNull(factory, "factory");
            this.vaults.computeIfAbsent(type, ignored -> new LinkedHashMap<>()).put(key, factory::apply);
            return this;
        }

        public @NotNull Builder tag(@NotNull Tag tag) {
            this.tags.add(Objects.requireNonNull(tag, "tag"));
            return this;
        }

        public @NotNull Builder data(@NotNull DataBase<?> data) {
            this.initialData.add(Objects.requireNonNull(data, "data"));
            return this;
        }

        public @NotNull Builder pool(@NotNull LootPool pool) {
            this.pools.add(Objects.requireNonNull(pool, "pool"));
            return this;
        }

        public @NotNull Builder generate(@NotNull GenerateAction generator) {
            this.generator = Objects.requireNonNull(generator, "generator");
            return this;
        }

        public @NotNull SimpleLoot build() {
            if (this.pools.isEmpty() && this.generator == null) {
                throw new IllegalStateException("Loot must configure at least one pool or a generate action");
            }
            Map<Class<? extends Unit<?>>, Map<String, Function<LootUnit, Vault.Slotted<?>>>> frozenVaults = new LinkedHashMap<>();
            this.vaults.forEach((type, map) -> frozenVaults.put(type, Collections.unmodifiableMap(new LinkedHashMap<>(map))));
            return new SimpleLoot(
                    this.role,
                    Collections.unmodifiableMap(frozenVaults),
                    this.tags,
                    this.initialData,
                    this.pools,
                    this.generator
            );
        }

    }

}
