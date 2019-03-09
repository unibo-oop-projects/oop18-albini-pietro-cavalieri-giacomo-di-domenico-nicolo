package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

import org.junit.Test;

import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.instructions.Input;

public class LevelsManagerTest {
    private static final int RANGE = 10;
    private static final String LEVEL_1_TITLE = "Post Office";
    private static final String LEVEL_2_TITLE = "Busy Post Office";

    @Test
    public void testAllLevels() {
        assertThat(new LevelsManagerImpl().getAllLevels(),
                hasItems(
                        new LevelBuilderImpl().setTitle(LEVEL_1_TITLE).setMemoryAddressesCount(2)
                                .setInputGenerator(new RandomNaturalsGenerator(RANGE))
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                        new LevelBuilderImpl().setTitle(LEVEL_2_TITLE).setMemoryAddressesCount(3)
                                .setInputGenerator(new RandomNaturalsGenerator(RANGE))
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build()));
    }

    @Test
    public void testGetLevel() {
        final LevelsManager levels = new LevelsManagerImpl();
        assertEquals(new LevelBuilderImpl().setTitle(LEVEL_1_TITLE).setMemoryAddressesCount(2)
                .setInputGenerator(new RandomNaturalsGenerator(RANGE)).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build(), levels.getLevel(LEVEL_1_TITLE));
        assertEquals(new LevelBuilderImpl().setTitle(LEVEL_2_TITLE).setMemoryAddressesCount(3)
                .setInputGenerator(new RandomNaturalsGenerator(RANGE)).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build(), levels.getLevel(LEVEL_2_TITLE));
    }
}
