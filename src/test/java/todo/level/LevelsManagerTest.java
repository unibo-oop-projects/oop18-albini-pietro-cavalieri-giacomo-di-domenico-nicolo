package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertThat;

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
//  I am going to add Identifiable to Level after Jump PR and then change these tests for the better
//    @Test
//    public void testGetLevel() {
//        final LevelsManager levels = new LevelsManagerImpl();
//        final UniqueIdGenerator idGen = UniqueIdGenerator.getInstance();
//        assertEquals(
//                new LevelBuilderImpl("Mail Room", 2, new RandomNaturalsGenerator(SIZE, RANGE))
//                        .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
//                levels.getLevel(idGen.next()));
//        assertEquals(
//                new LevelBuilderImpl("Busy Mail Room", 3, new RandomNaturalsGenerator(SIZE, RANGE))
//                        .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
//                levels.getLevel(idGen.next()));
//    }
}
