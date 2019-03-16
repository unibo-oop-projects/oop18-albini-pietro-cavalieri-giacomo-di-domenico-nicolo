package todo.utils;

import java.util.function.Predicate;

public class Checks {

    private Checks() {
    }

    /**
     * @param condition the boolean expression determining wether an exception will
     *                  be thrown
     * @param exception the exception to be thrown
     */
    public static void require(final boolean condition, final RuntimeException exception) {
        if (!condition) {
            throw exception;
        }
    }

    /**
     * @param iterable  the {@link Iterable} containing the elements to check
     * @param p         the {@link Predicate} which will determine wether an
     *                  exception will be thrown for each element inspected
     * @param exception the exception to be thrown
     */
    public static <X> void requireOnIterable(final Iterable<X> iterable, final Predicate<X> p,
            final RuntimeException exception) {
        iterable.forEach(elem -> require(p.test(elem), exception));
    }
}
