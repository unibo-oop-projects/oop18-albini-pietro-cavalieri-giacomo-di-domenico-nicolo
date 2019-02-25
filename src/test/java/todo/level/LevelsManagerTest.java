package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertThat;

import org.junit.Test;

import todo.vm.instructions.Input;

public class LevelsManagerTest {

    @Test
    public void testAllLevels() {
        assertThat(new LevelsMapImpl().getAllLevels(),
                hasItems(
                        new LevelFactoryImpl("Mail Room", 2).addAllowedInstruction(Input.class)
                                .addToSolution(new Input()).build(),
                        new LevelFactoryImpl("Busy Mail Room", 3).addAllowedInstruction(Input.class)
                                .addToSolution(new Input()).build()));
    }
}
