package dev.lucaargolo.nexo.api.feature.loot;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.Vault;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import dev.lucaargolo.nexo.api.unit.loot.LootUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.random.RandomGenerator;

public interface LootEntry {

    int weight();

    default boolean test(@NotNull LootUnit loot, @Nullable WorldUnit world) {
        return true;
    }

    boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate);

    default @NotNull LootEntry when(@NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition) {
        Objects.requireNonNull(condition, "condition");
        LootEntry delegate = this;
        return new LootEntry() {
            @Override
            public int weight() {
                return delegate.weight();
            }

            @Override
            public boolean test(@NotNull LootUnit loot, @Nullable WorldUnit world) {
                return delegate.test(loot, world) && condition.test(loot, world);
            }

            @Override
            public boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
                return delegate.generate(loot, world, random, simulate);
            }
        };
    }

    static @NotNull LootEntry empty(int weight) {
        validateWeight(weight);
        return custom(weight, (loot, world) -> true, (loot, world, random, simulate) -> false);
    }

    static @NotNull LootEntry loot(@NotNull Feature.Identity<? extends LootBase> nested, int weight) {
        Objects.requireNonNull(nested, "nested");
        validateWeight(weight);
        return custom(weight, (loot, world) -> nested.isPresent(), (loot, world, random, simulate) -> {
            LootBase resolved = nested.orElse(null);
            return resolved != null && resolved.generate(loot, world, random, simulate);
        });
    }

    static @NotNull LootEntry item(@NotNull String vaultKey, @NotNull Feature.Identity<? extends ItemBase> item, int weight) {
        return item(vaultKey, item, weight, 1, 1);
    }

    static @NotNull LootEntry item(@NotNull String vaultKey, @NotNull Feature.Identity<? extends ItemBase> item, int weight, int minCount, int maxCount) {
        Objects.requireNonNull(item, "item");
        return unit(vaultKey, ItemUnit.class, loot -> loot.nexo().units().create(item, 1), weight, minCount, maxCount);
    }

    static @NotNull LootEntry fluid(@NotNull String vaultKey, @NotNull Feature.Identity<? extends FluidBase> fluid, int weight, int minAmount, int maxAmount) {
        Objects.requireNonNull(fluid, "fluid");
        return unit(vaultKey, FluidUnit.class, loot -> loot.nexo().units().create(fluid), weight, minAmount, maxAmount);
    }

    static <U extends Unit<?>> @NotNull LootEntry unit(
            @NotNull String vaultKey,
            @NotNull Class<U> unitType,
            @NotNull Function<@NotNull LootUnit, @Nullable U> factory,
            int weight,
            int minAmount,
            int maxAmount
    ) {
        Objects.requireNonNull(vaultKey, "vaultKey");
        Objects.requireNonNull(unitType, "unitType");
        Objects.requireNonNull(factory, "factory");
        validateWeight(weight);
        validateRange(minAmount, maxAmount);
        return custom(weight, (loot, world) -> true, (loot, world, random, simulate) -> {
            Vault<U> vault = loot.vault(unitType, vaultKey);
            if (vault == null) {
                return false;
            }
            int amount = minAmount == maxAmount ? minAmount : random.nextInt(minAmount, maxAmount + 1);
            if (amount <= 0) {
                return false;
            }
            U unit = factory.apply(loot);
            if (unit == null) {
                return false;
            }
            return vault.insert(unit, amount, simulate) > 0;
        });
    }

    static @NotNull LootEntry custom(int weight, @NotNull BiPredicate<@NotNull LootUnit, @Nullable WorldUnit> condition, @NotNull SimpleLoot.GenerateAction action) {
        validateWeight(weight);
        Objects.requireNonNull(condition, "condition");
        Objects.requireNonNull(action, "action");
        return new LootEntry() {
            @Override
            public int weight() {
                return weight;
            }

            @Override
            public boolean test(@NotNull LootUnit loot, @Nullable WorldUnit world) {
                return condition.test(loot, world);
            }

            @Override
            public boolean generate(@NotNull LootUnit loot, @Nullable WorldUnit world, @NotNull RandomGenerator random, boolean simulate) {
                return action.generate(loot, world, random, simulate);
            }
        };
    }

    private static void validateWeight(int weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Loot entry weight must be positive: " + weight);
        }
    }

    private static void validateRange(int min, int max) {
        if (min < 0 || max < min) {
            throw new IllegalArgumentException("Invalid loot amount range: [" + min + ", " + max + "]");
        }
    }

}
