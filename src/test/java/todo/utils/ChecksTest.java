package todo.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;

public class ChecksTest {
    private final static Collection<Integer> ITERABLE = Arrays.asList(10, 20, 30);
    private final static String MESSAGE = "correct!";

    @Test(expected = IllegalArgumentException.class)
    public void testRequire() {
        Checks.require(false, IllegalArgumentException.class);
    }

    @Test
    public void testRequireWithMessage() {
        try {
            Checks.require(false, IllegalArgumentException.class, MESSAGE);
        } catch (final IllegalArgumentException e) {
            assertEquals(MESSAGE, e.getMessage());
        } catch (final Exception e1) {
            // Any other exception is not allowed
            fail();
        }
    }

    @Test(expected = IllegalStateException.class)
    public void testOnIterable() {
        Checks.requireOnIterable(ITERABLE, i -> i < 15, IllegalStateException.class);
    }

    @Test
    public void testOnIterableWithMessage() {
        try {
            Checks.requireOnIterable(ITERABLE, i -> i < 15, IllegalStateException.class, MESSAGE);
        } catch (final IllegalStateException e) {
            assertEquals(MESSAGE, e.getMessage());
        } catch (final Exception e1) {
            // Any other exception is not allowed
            fail();
        }
    }

    @Test
    public void testOnIterableNoException() {
        try {
            Checks.requireOnIterable(ITERABLE, i -> i < 35, IllegalArgumentException.class);
        } catch (final Exception e) {
            fail();
        }
    }
}
