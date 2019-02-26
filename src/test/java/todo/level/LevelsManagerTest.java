package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

import org.junit.Test;

import todo.level.inputs.InputType;
import todo.utils.UniqueIdGenerator;
import todo.vm.instructions.Input;

public class LevelsManagerTest {

    @Test
    public void testAllLevels() {
        assertThat(new LevelsMapImpl().getAllLevels(),
                hasItems(
                        new LevelFactoryImpl("Mail Room", 2, InputType.RANDOM_NATURALS)
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                        new LevelFactoryImpl("Busy Mail Room", 3, InputType.RANDOM_NATURALS)
                                .addAllowedInstruction(Input.class).addToSolution(new Input()).build()));
    }

    @Test
    public void testGetLevel() {
        final LevelsManager levels = new LevelsMapImpl();
        final UniqueIdGenerator idGenerator = UniqueIdGenerator.getInstance();
        assertEquals(new LevelFactoryImpl("Mail Room", 2, InputType.RANDOM_NATURALS).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build(), levels.getLevel(idGenerator.next()));
        assertEquals(new LevelFactoryImpl("Busy Mail Room", 3, InputType.RANDOM_NATURALS)
                .addAllowedInstruction(Input.class).addToSolution(new Input()).build(),
                levels.getLevel(idGenerator.next()));
    }
}
