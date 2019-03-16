package todo.utils;

import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;

public class ChecksTest {
    private final static Collection<Integer> ITERABLE = Arrays.asList(10, 20, 30);

    @Test(expected = IllegalArgumentException.class)
    public void testOnIterable() {
        Checks.requireOnIterable(ITERABLE, i -> i < 15, new IllegalArgumentException());
    }

    @Test
    public void testOnIterableNoException() {
        try {
            Checks.requireOnIterable(ITERABLE, i -> i < 35, new IllegalArgumentException());
        } catch (final Exception e) {
            fail();
        }
    }
}
