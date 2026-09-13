package dev.lucaargolo.nexo.api.unit;

public interface Stackable<S extends Stackable<S>> extends Copyable<S> {

    int maxAmount();

    int amount();

    void increment(int amount, int divisor);

    default void increment(int amount) {
        this.increment(amount, 1);
    }

    void decrement(int amount, int divisor);

    default void decrement(int amount) {
        this.decrement(amount, 1);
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
