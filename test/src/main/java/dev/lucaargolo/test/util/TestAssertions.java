package dev.lucaargolo.test.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class TestAssertions {

    private TestAssertions() {
    }

    public static void fail(@NotNull String message) {
        throw new AssertionError(Objects.requireNonNull(message, "message"));
    }

    public static void assertTrue(boolean condition, @NotNull String message) {
        if (!condition) {
            fail(message);
        }
    }

    public static void assertFalse(boolean condition, @NotNull String message) {
        if (condition) {
            fail(message);
        }
    }

    public static <T> @NotNull T assertNotNull(@Nullable T actual, @NotNull String message) {
        if (actual == null) {
            fail(message);
        }
        return actual;
    }

    public static void assertEquals(@Nullable Object expected, @Nullable Object actual, @NotNull String message) {
        if (!Objects.equals(expected, actual)) {
            fail(message + " (expected: <" + expected + ">, actual: <" + actual + ">)");
        }
    }

    public static void assertEquals(double expected, double actual, double delta, @NotNull String message) {
        if (Math.abs(expected - actual) > delta) {
            fail(message + " (expected: <" + expected + "> +- " + delta + ", actual: <" + actual + ">)");
        }
    }

    public static <T extends Throwable> @NotNull T assertThrows(
            @NotNull Class<T> expectedType,
            @NotNull ThrowingRunnable action,
            @NotNull String message
    ) {
        try {
            action.run();
        } catch (Throwable throwable) {
            if (expectedType.isInstance(throwable)) {
                return expectedType.cast(throwable);
            }
            throw new AssertionError(message + " (expected " + expectedType.getName() + ", threw " + throwable.getClass().getName() + ")", throwable);
        }
        throw new AssertionError(message + " (expected " + expectedType.getName() + ", but nothing was thrown)");
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Throwable;
    }

}
