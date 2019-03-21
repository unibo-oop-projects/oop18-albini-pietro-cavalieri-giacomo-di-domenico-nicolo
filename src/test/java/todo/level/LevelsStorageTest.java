package todo.level;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomIntegersGenerator;
import todo.vm.instructions.Input;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class LevelsStorageTest {

    private Level getFirstLevel() {
        final RandomIntegersGenerator generator = new RandomIntegersGenerator();
        generator.setMin(1);
        generator.setMax(20);
        generator.setSize(12);
        final Jump jump = new Jump();
        return new LevelBuilder().setTitle("Mail Room")
                                 .setDescription("Grab each thing from the INPUT and drop each one into the OUTPUT.")
                                 .setInputGenerator(generator)
                                 .addAllowedInstruction(Output.class)
                                 .addAllowedInstruction(Input.class)
                                 .addAllowedInstruction(Jump.class)
                                 .addAllowedInstruction(new Jump().getTarget().getClass())
                                 .addToSolution(jump.getTarget())
                                 .addToSolution(new Input())
                                 .addToSolution(new Output())
                                 .addToSolution(jump)
                                 .setMemoryAddressesCount(0)
                                 .build();
    }

    @Test
    public void testAllLevels() {
        try {
            assertThat(new LevelsStorageImpl().getAllLevels(), hasItems(getFirstLevel()));
        } catch (IOException e) {
            fail("An error occured while creating a new Levels Storage");
        }
    }

    @Test
    public void testGetLevel() {
        try {
            final LevelsStorage levels = new LevelsStorageImpl();
            assertEquals(getFirstLevel(), levels.getLevel("Mail Room"));
        } catch (IOException e) {
            fail("An error occured while creating a new Levels Storage");
        }
    }
}
