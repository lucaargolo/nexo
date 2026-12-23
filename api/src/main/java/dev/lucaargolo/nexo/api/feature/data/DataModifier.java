package dev.lucaargolo.nexo.api.feature.data;

import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public sealed interface DataModifier<D> permits DataModifier.Numeric, DataModifier.Replace, DataModifier.Custom {

    @NotNull Location id();

    boolean persistent();

    static <D extends Number> @NotNull Numeric<D> add(@NotNull Location id, double amount) {
        return add(id, amount, false);
    }

    static <D extends Number> @NotNull Numeric<D> add(@NotNull Location id, double amount, boolean persistent) {
        return new Numeric<>(id, amount, Operation.ADD, persistent);
    }

    static <D extends Number> @NotNull Numeric<D> multiplyBase(@NotNull Location id, double amount) {
        return multiplyBase(id, amount, false);
    }

    static <D extends Number> @NotNull Numeric<D> multiplyBase(@NotNull Location id, double amount, boolean persistent) {
        return new Numeric<>(id, amount, Operation.MULTIPLY_BASE, persistent);
    }

    static <D extends Number> @NotNull Numeric<D> multiplyTotal(@NotNull Location id, double amount) {
        return multiplyTotal(id, amount, false);
    }

    static <D extends Number> @NotNull Numeric<D> multiplyTotal(@NotNull Location id, double amount, boolean persistent) {
        return new Numeric<>(id, amount, Operation.MULTIPLY_TOTAL, persistent);
    }

    static <D> @NotNull Replace<D> replace(@NotNull Location id, @Nullable D value) {
        return replace(id, value, false);
    }

    static <D> @NotNull Replace<D> replace(@NotNull Location id, @Nullable D value, boolean persistent) {
        return new Replace<>(id, value, persistent);
    }

    static <D> @NotNull Custom<D> custom(@NotNull Location id, @NotNull UnaryOperator<@Nullable D> operator) {
        Objects.requireNonNull(operator, "operator");
        return new Custom<>(id, (base, current) -> operator.apply(current));
    }

    static <D> @NotNull Custom<D> custom(@NotNull Location id, @NotNull BiFunction<@Nullable D, @Nullable D, @Nullable D> function) {
        return new Custom<>(id, function);
    }

    @SuppressWarnings("unchecked")
    static <D> @Nullable D apply(@Nullable D base, @NotNull Collection<@NotNull DataModifier<D>> modifiers) {
        Objects.requireNonNull(modifiers, "modifiers");
        if (modifiers.isEmpty()) {
            return base;
        }
        D current = base;
        if (base instanceof Number number) {
            boolean hasNumeric = false;
            double added = number.doubleValue();
            for (DataModifier<D> modifier : modifiers) {
                if (modifier instanceof Numeric<?> numeric && numeric.operation() == Operation.ADD) {
                    added += numeric.amount();
                    hasNumeric = true;
                }
            }
            double result = added;
            for (DataModifier<D> modifier : modifiers) {
                if (modifier instanceof Numeric<?> numeric && numeric.operation() == Operation.MULTIPLY_BASE) {
                    result += added * numeric.amount();
                    hasNumeric = true;
                }
            }
            for (DataModifier<D> modifier : modifiers) {
                if (modifier instanceof Numeric<?> numeric && numeric.operation() == Operation.MULTIPLY_TOTAL) {
                    result *= 1.0 + numeric.amount();
                    hasNumeric = true;
                }
            }
            if (hasNumeric) {
                current = (D) convertNumber(number, result);
            }
        }
        for (DataModifier<D> modifier : modifiers) {
            if (modifier instanceof Replace<D> replace) {
                current = replace.value();
            }
        }
        for (DataModifier<D> modifier : modifiers) {
            if (modifier instanceof Custom<D> custom) {
                current = custom.function().apply(base, current);
            }
        }
        return current;
    }

    private static @NotNull Number convertNumber(@NotNull Number template, double value) {
        if (template instanceof Double) {
            return value;
        }
        if (template instanceof Float) {
            return (float) value;
        }
        if (template instanceof Integer) {
            return (int) Math.round(value);
        }
        if (template instanceof Long) {
            return Math.round(value);
        }
        if (template instanceof Short) {
            return (short) Math.round(value);
        }
        if (template instanceof Byte) {
            return (byte) Math.round(value);
        }
        throw new UnsupportedOperationException("Unsupported numeric data type: " + template.getClass().getName());
    }

    enum Operation {
        ADD,
        MULTIPLY_BASE,
        MULTIPLY_TOTAL
    }

    record Numeric<D extends Number>(
            @NotNull Location id,
            double amount,
            @NotNull Operation operation,
            boolean persistent
    ) implements DataModifier<D> {

        public Numeric {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(operation, "operation");
            if (!Double.isFinite(amount)) {
                throw new IllegalArgumentException("Modifier amount must be finite: " + amount);
            }
        }

    }

    record Replace<D>(
            @NotNull Location id,
            @Nullable D value,
            boolean persistent
    ) implements DataModifier<D> {

        public Replace {
            Objects.requireNonNull(id, "id");
        }

    }

    record Custom<D>(
            @NotNull Location id,
            @NotNull BiFunction<@Nullable D, @Nullable D, @Nullable D> function
    ) implements DataModifier<D> {

        public Custom {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(function, "function");
        }

        @Override
        public boolean persistent() {
            return false;
        }

    }

}
