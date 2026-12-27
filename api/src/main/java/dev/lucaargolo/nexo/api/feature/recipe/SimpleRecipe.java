package dev.lucaargolo.nexo.api.feature.recipe;

import dev.lucaargolo.nexo.api.feature.Ticker;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.recipe.RecipeUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Supplier;

public class SimpleRecipe extends RecipeBase {

    private final @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<RecipeUnit, Vault.Slotted<?>>>> vaults;
    private final @NotNull List<@NotNull Tag> tags;
    private final @NotNull List<@NotNull DataBase<?>> initialData;
    private final @Nullable Ticker<RecipeUnit> ticker;
    private final @NotNull BiPredicate<@NotNull RecipeUnit, @Nullable WorldUnit> matcher;
    private final @NotNull CraftAction crafter;

    protected SimpleRecipe(
            @NotNull Supplier<Role> role,
            @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<RecipeUnit, Vault.Slotted<?>>>> vaults,
            @NotNull List<@NotNull Tag> tags,
            @NotNull List<@NotNull DataBase<?>> initialData,
            @Nullable Ticker<RecipeUnit> ticker,
            @NotNull BiPredicate<@NotNull RecipeUnit, @Nullable WorldUnit> matcher,
            @NotNull CraftAction crafter
    ) {
        super(role);
        this.vaults = vaults;
        this.tags = List.copyOf(tags);
        this.initialData = List.copyOf(initialData);
        this.ticker = ticker;
        this.matcher = Objects.requireNonNull(matcher, "matcher");
        this.crafter = Objects.requireNonNull(crafter, "crafter");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <U extends Unit<?>> @NotNull Map<String, Function<RecipeUnit, Vault.Slotted<U>>> vaults(@NotNull Class<U> type) {
        Map<String, Function<RecipeUnit, Vault.Slotted<?>>> typed = this.vaults.get(type);
        if (typed == null || typed.isEmpty()) {
            return Map.of();
        }
        Map<String, Function<RecipeUnit, Vault.Slotted<U>>> result = new LinkedHashMap<>();
        typed.forEach((key, factory) -> result.put(key, unit -> (Vault.Slotted<U>) factory.apply(unit)));
        return Collections.unmodifiableMap(result);
    }

    @Override
    public @NotNull List<@NotNull DataBase<?>> initialData() {
        return this.initialData;
    }

    @Override
    public @Nullable Ticker<RecipeUnit> ticker() {
        return this.ticker;
    }

    @Override
    public @NotNull List<@NotNull Tag> initialTags() {
        return this.tags;
    }

    @Override
    public boolean matches(@NotNull RecipeUnit recipe, @Nullable WorldUnit world) {
        return this.matcher.test(recipe, world);
    }

    @Override
    public boolean craft(@NotNull RecipeUnit recipe, @Nullable WorldUnit world, boolean simulate) {
        return this.crafter.craft(recipe, world, simulate);
    }

    public static @NotNull Builder builder() {
        return new Builder(() -> null);
    }

    public static @NotNull Builder builder(@NotNull Supplier<Role> role) {
        return new Builder(Objects.requireNonNull(role, "role"));
    }

    @FunctionalInterface
    public interface CraftAction {

        boolean craft(@NotNull RecipeUnit recipe, @Nullable WorldUnit world, boolean simulate);

    }

    public static final class Builder {

        private final @NotNull Supplier<Role> role;
        private final @NotNull Map<@NotNull Class<? extends Unit<?>>, @NotNull Map<@NotNull String, @NotNull Function<RecipeUnit, Vault.Slotted<?>>>> vaults = new LinkedHashMap<>();
        private final @NotNull List<@NotNull Tag> tags = new ArrayList<>();
        private final @NotNull List<@NotNull DataBase<?>> initialData = new ArrayList<>();
        private @Nullable Ticker<RecipeUnit> ticker;
        private @Nullable BiPredicate<@NotNull RecipeUnit, @Nullable WorldUnit> matcher;
        private @Nullable CraftAction crafter;

        private Builder(@NotNull Supplier<Role> role) {
            this.role = role;
        }

        public @NotNull Builder ticker(@Nullable Ticker<RecipeUnit> ticker) {
            this.ticker = ticker;
            return this;
        }

        public <U extends Unit<?>> @NotNull Builder vault(
                @NotNull Class<U> type,
                @NotNull String key,
                @NotNull Function<@NotNull RecipeUnit, Vault.@NotNull Slotted<U>> factory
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

        public @NotNull Builder matches(@NotNull BiPredicate<@NotNull RecipeUnit, @Nullable WorldUnit> matcher) {
            this.matcher = Objects.requireNonNull(matcher, "matcher");
            return this;
        }

        public @NotNull Builder craft(@NotNull CraftAction crafter) {
            this.crafter = Objects.requireNonNull(crafter, "crafter");
            return this;
        }

        public @NotNull SimpleRecipe build() {
            if (this.matcher == null) {
                throw new IllegalStateException("Recipe matcher must be configured");
            }
            if (this.crafter == null) {
                throw new IllegalStateException("Recipe craft action must be configured");
            }
            Map<Class<? extends Unit<?>>, Map<String, Function<RecipeUnit, Vault.Slotted<?>>>> frozenVaults = new LinkedHashMap<>();
            this.vaults.forEach((type, map) -> frozenVaults.put(type, Collections.unmodifiableMap(new LinkedHashMap<>(map))));
            return new SimpleRecipe(
                    this.role,
                    Collections.unmodifiableMap(frozenVaults),
                    this.tags,
                    this.initialData,
                    this.ticker,
                    this.matcher,
                    this.crafter
            );
        }

    }

}
