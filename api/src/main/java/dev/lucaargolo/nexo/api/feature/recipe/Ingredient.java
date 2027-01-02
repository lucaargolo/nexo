package dev.lucaargolo.nexo.api.feature.recipe;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.unit.Stackable;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.fluid.FluidUnit;
import dev.lucaargolo.nexo.api.unit.item.ItemUnit;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;

public interface Ingredient<U extends Unit<?>> extends Predicate<U> {

    @Override
    boolean test(@NotNull U unit);

    @NotNull Class<U> unitType();

    int amount();

    default boolean consumed() {
        return true;
    }

    default @NotNull List<@NotNull U> examples() {
        return List.of();
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> of(@NotNull U unit) {
        Objects.requireNonNull(unit, "unit");
        int amount = unit instanceof Stackable<?> stack ? stack.amount() : 1;
        return of(unit, amount);
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> of(@NotNull U unit, int amount) {
        Objects.requireNonNull(unit, "unit");
        validateAmount(amount);
        Class<U> unitType = Nexo.type(unit.getClass());
        return custom(unitType, amount, true, candidate -> Objects.equals(candidate, unit) && hasEnough(candidate, amount), () -> List.of(unit));
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> feature(@NotNull Class<U> unitType, @NotNull Feature.Identity<? extends Feature<?, U>> feature, int amount) {
        Objects.requireNonNull(unitType, "unitType");
        Objects.requireNonNull(feature, "feature");
        validateAmount(amount);
        return custom(unitType, amount, true, candidate -> {
            Feature<?, U> resolved = feature.orElse(null);
            return resolved != null && Objects.equals(candidate.feature(), resolved) && hasEnough(candidate, amount);
        }, List::of);
    }

    static @NotNull Ingredient<ItemUnit> item(@NotNull Feature.Identity<? extends ItemBase> item) {
        return item(item, 1);
    }

    static @NotNull Ingredient<ItemUnit> item(@NotNull Feature.Identity<? extends ItemBase> item, int amount) {
        return feature(ItemUnit.class, item, amount);
    }

    static @NotNull Ingredient<FluidUnit> fluid(@NotNull Feature.Identity<? extends FluidBase> fluid, int amount) {
        return feature(FluidUnit.class, fluid, amount);
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> tag(@NotNull Class<U> unitType, @NotNull Feature.Tag tag, int amount) {
        Objects.requireNonNull(unitType, "unitType");
        Objects.requireNonNull(tag, "tag");
        validateAmount(amount);
        return custom(unitType, amount, true, candidate -> candidate.feature().is(tag) && hasEnough(candidate, amount), List::of);
    }

    static @NotNull Ingredient<ItemUnit> itemTag(@NotNull Feature.Tag tag) {
        return tag(ItemUnit.class, tag, 1);
    }

    static @NotNull Ingredient<ItemUnit> itemTag(@NotNull Feature.Tag tag, int amount) {
        return tag(ItemUnit.class, tag, amount);
    }

    static @NotNull Ingredient<ItemUnit> itemTag(@NotNull Nexo nexo, @NotNull Feature.Tag tag) {
        return itemTag(nexo, tag, 1);
    }

    static @NotNull Ingredient<ItemUnit> itemTag(@NotNull Nexo nexo, @NotNull Feature.Tag tag, int amount) {
        Objects.requireNonNull(nexo, "nexo");
        Objects.requireNonNull(tag, "tag");
        validateAmount(amount);
        return custom(
                ItemUnit.class,
                amount,
                true,
                candidate -> candidate.feature().is(tag) && hasEnough(candidate, amount),
                () -> nexo.features().all(Feature.Type.ITEM, tag).stream()
                        .map(item -> nexo.units().create(item.identity(), amount))
                        .filter(Objects::nonNull)
                        .toList()
        );
    }

    static @NotNull Ingredient<FluidUnit> fluidTag(@NotNull Feature.Tag tag, int amount) {
        return tag(FluidUnit.class, tag, amount);
    }

    static @NotNull Ingredient<FluidUnit> fluidTag(@NotNull Nexo nexo, @NotNull Feature.Tag tag, int amount) {
        Objects.requireNonNull(nexo, "nexo");
        Objects.requireNonNull(tag, "tag");
        validateAmount(amount);
        return custom(
                FluidUnit.class,
                amount,
                true,
                candidate -> candidate.feature().is(tag) && hasEnough(candidate, amount),
                () -> nexo.features().all(Feature.Type.FLUID, tag).stream()
                        .map(fluid -> {
                            FluidUnit unit = nexo.units().create(fluid.identity());
                            if (unit == null) {
                                return null;
                            }
                            int diff = amount - unit.amount();
                            if (diff > 0) {
                                return unit.increment(diff, unit.divisor());
                            } else if (diff < 0) {
                                return unit.decrement(-diff, unit.divisor());
                            }
                            return unit;
                        })
                        .filter(Objects::nonNull)
                        .toList()
        );
    }

    @SafeVarargs
    static <U extends Unit<?>> @NotNull Ingredient<U> anyOf(@NotNull Class<U> unitType, int amount, @NotNull Ingredient<U>... ingredients) {
        return anyOf(unitType, amount, Arrays.asList(ingredients));
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> anyOf(@NotNull Class<U> unitType, int amount, @NotNull List<@NotNull Ingredient<U>> ingredients) {
        Objects.requireNonNull(unitType, "unitType");
        Objects.requireNonNull(ingredients, "ingredients");
        validateAmount(amount);
        List<Ingredient<U>> copy = List.copyOf(ingredients);
        return custom(
                unitType,
                amount,
                true,
                candidate -> {
                    if (!hasEnough(candidate, amount)) {
                        return false;
                    }
                    for (Ingredient<U> ingredient : copy) {
                        if (ingredient.test(candidate)) {
                            return true;
                        }
                    }
                    return false;
                },
                () -> copy.stream().flatMap(ingredient -> ingredient.examples().stream()).toList()
        );
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> catalyst(@NotNull Ingredient<U> ingredient) {
        Objects.requireNonNull(ingredient, "ingredient");
        return new Ingredient<>() {
            @Override
            public @NotNull Class<U> unitType() {
                return ingredient.unitType();
            }

            @Override
            public int amount() {
                return ingredient.amount();
            }

            @Override
            public boolean consumed() {
                return false;
            }

            @Override
            public boolean test(@NotNull U unit) {
                return ingredient.test(unit);
            }

            @Override
            public @NotNull List<@NotNull U> examples() {
                return ingredient.examples();
            }
        };
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> empty(@NotNull Class<U> unitType) {
        Objects.requireNonNull(unitType, "unitType");
        return custom(unitType, 0, false, candidate -> candidate instanceof Stackable<?> stack && stack.amount() == 0, List::of);
    }

    static <U extends Unit<?>> @NotNull Ingredient<U> custom(
            @NotNull Class<U> unitType,
            int amount,
            boolean consumed,
            @NotNull Predicate<@NotNull U> predicate,
            @NotNull Supplier<@NotNull List<@NotNull U>> examples
    ) {
        Objects.requireNonNull(unitType, "unitType");
        Objects.requireNonNull(predicate, "predicate");
        Objects.requireNonNull(examples, "examples");
        if (amount < 0) {
            throw new IllegalArgumentException("Ingredient amount must not be negative: " + amount);
        }
        return new Ingredient<>() {
            @Override
            public @NotNull Class<U> unitType() {
                return unitType;
            }

            @Override
            public int amount() {
                return amount;
            }

            @Override
            public boolean consumed() {
                return consumed;
            }

            @Override
            public boolean test(@NotNull U unit) {
                return predicate.test(unit);
            }

            @Override
            public @NotNull List<@NotNull U> examples() {
                return List.copyOf(examples.get());
            }
        };
    }

    private static boolean hasEnough(@NotNull Unit<?> candidate, int amount) {
        return !(candidate instanceof Stackable<?> stack) || stack.amount() >= amount;
    }

    private static void validateAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Ingredient amount must be positive: " + amount);
        }
    }

}
