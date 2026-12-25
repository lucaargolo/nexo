package dev.lucaargolo.nexo.api.unit;

import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import org.jetbrains.annotations.NotNull;

public interface Stackable<S extends Stackable<S>> extends Copyable<S> {

    int maxAmount();

    int amount();

    @NotNull S increment(int amount, int divisor);

    default @NotNull S increment(int amount) {
        return this.increment(amount, 1);
    }

    @NotNull S decrement(int amount, int divisor);

    default @NotNull S decrement(int amount) {
        return this.decrement(amount, 1);
    }

    default boolean consume(@NotNull EntityUnit entity, int amount, int divisor) {
        if (amount < 0) {
            throw new IllegalArgumentException("Consume amount cannot be negative");
        }
        if (divisor <= 0) {
            throw new IllegalArgumentException("Consume divisor must be positive");
        }
        if (entity.infiniteResources()) {
            return true;
        }
        int gcd = greatestCommonDivisor(this.divisor(), divisor);
        long required = (long) amount * (this.divisor() / gcd);
        long available = (long) this.amount() * (divisor / gcd);
        if (available < required) {
            return false;
        }
        this.decrement(amount, divisor);
        return true;
    }

    default boolean consume(@NotNull EntityUnit entity, int amount) {
        return this.consume(entity, amount, 1);
    }

    default boolean consume(@NotNull EntityUnit entity) {
        return this.consume(entity, 1, 1);
    }

    default int divisor() {
        return 1;
    }

    static int greatestCommonDivisor(int first, int second) {
        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }

}
