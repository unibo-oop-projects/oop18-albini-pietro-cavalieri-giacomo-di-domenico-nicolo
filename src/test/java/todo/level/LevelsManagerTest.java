package todo.level;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.NoSuchElementException;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.instructions.Input;

public class LevelsManagerTest {

    @Test
    public void testGetLevelFromTitle() {
        final LevelsManager levels = new LevelsListImpl();
        assertEquals(
                new LevelBuilder("Post Office", 0, 2).setAllowedInstructions(Arrays.asList(new Input()))
                        .setSolution(Arrays.asList(new Input())).build().toString(),
                levels.getLevel("Post Office").toString());
        assertEquals(
                new LevelBuilder("Copy Floor", 1, 3).setAllowedInstructions(Arrays.asList(new Input()))
                        .setSolution(Arrays.asList(new Input())).build().toString(),
                levels.getLevel("Copy Floor").toString());
    }

    @Test
    public void testGetTitle() {
        final LevelsManager levels = new LevelsListImpl();
        assertEquals("Post Office", levels.getTitle(0));
        assertEquals("Copy Floor", levels.getTitle(1));
    }

    @Test(expected = NoSuchElementException.class)
    public void testExceptionOnTitle() {
        final LevelsManager levels = new LevelsListImpl();
        levels.getLevel("Bubble Sort");
    }
}
