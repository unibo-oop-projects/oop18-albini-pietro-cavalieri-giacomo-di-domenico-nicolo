package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

import java.util.Iterator;

import org.junit.Test;

import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.instructions.Input;

public class LevelsManagerTest {

    private static final int RANGE = 10;

    @Test
    public void testAllLevels() {
        assertThat(new LevelsManagerImpl().getAllLevels(),
                hasItems(
                        new LevelBuilderImpl("Mail Room", 2, new RandomNaturalsGenerator(RANGE))
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                        new LevelBuilderImpl("Busy Mail Room", 3, new RandomNaturalsGenerator(RANGE))
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build()));
    }

    @Test
    public void testGetLevel() {
        final LevelsManager levels = new LevelsManagerImpl();
        final Iterator<Level> iterator = levels.getAllLevels().iterator();
        assertEquals(
                new LevelBuilderImpl("Mail Room", 2, new RandomNaturalsGenerator(RANGE))
                        .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                levels.getLevel(iterator.next().getId()));
        assertEquals(
                new LevelBuilderImpl("Busy Mail Room", 3, new RandomNaturalsGenerator(RANGE))
                        .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                levels.getLevel(iterator.next().getId()));
    }
}
