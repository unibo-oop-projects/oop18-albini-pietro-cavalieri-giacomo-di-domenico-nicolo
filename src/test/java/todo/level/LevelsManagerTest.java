package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class LevelsManagerTest {

    private Level getFirstLevel() {
        final RandomNaturalsGenerator generator = new RandomNaturalsGenerator();
        generator.setMin(1);
        generator.setMax(20);
        generator.setSize(12);
        final Jump jump = new Jump();
        return new LevelBuilder().setTitle("Post Office").setDescription("Bring every box from input to output")
                .setInputGenerator(generator).addAllowedInstruction(Output.class).addAllowedInstruction(Input.class)
                .addAllowedInstruction(Jump.class).addAllowedInstruction(new Jump().getTarget().getClass())
                .addToSolution(jump.getTarget()).addToSolution(new Input()).addToSolution(new Output())
                .addToSolution(jump).setMemoryAddressesCount(0).build();
    }

    @Test
    public void testAllLevels() {
        assertThat(new LevelsManagerImpl().getAllLevels(), hasItems(getFirstLevel()));
    }

    @Test
    public void testGetLevel() {
        final LevelsManager levels = new LevelsManagerImpl();
        assertEquals(getFirstLevel(), levels.getLevel("Post Office"));
    }
}
