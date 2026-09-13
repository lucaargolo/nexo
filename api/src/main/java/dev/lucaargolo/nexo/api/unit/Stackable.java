package dev.lucaargolo.nexo.api.unit;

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
