package com.org.java.misc;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Lets a lambda that throws a checked exception be used where Function, Predicate or Consumer is expected.
 *
 * @author Himansu Nayak
 */
public final class CheckedFunctions {

    @FunctionalInterface
    public interface CheckedConsumer<T> {
        void accept(T input) throws Exception;
    }

    @FunctionalInterface
    public interface CheckedPredicate<T> {
        boolean test(T input) throws Exception;
    }

    @FunctionalInterface
    public interface CheckedFunction<F, T> {
        T apply(F input) throws Exception;
    }

    /**
     * Return a function which wraps checked exceptions in a RuntimeException.
     */
    public static <F, T> Function<F, T> function(CheckedFunction<F, T> function) {
        return input -> {
            try {
                return function.apply(input);
            } catch (RuntimeException e) {
                throw e; // already unchecked: pass it on as it is
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    /**
     * Return a predicate which wraps checked exceptions in a RuntimeException.
     */
    public static <T> Predicate<T> predicate(CheckedPredicate<T> predicate) {
        return input -> {
            try {
                return predicate.test(input);
            } catch (RuntimeException e) {
                throw e; // already unchecked: pass it on as it is
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

    /**
     * Return a consumer which wraps checked exceptions in a RuntimeException.
     */
    public static <T> Consumer<T> consumer(CheckedConsumer<T> consumer) {
        return input -> {
            try {
                consumer.accept(input);
            } catch (RuntimeException e) {
                throw e; // already unchecked: pass it on as it is
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }
}
