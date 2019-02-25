package todo.level.inputs;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

import todo.level.Level;
import todo.level.LevelFactoryImpl;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class GeneratorTest {

    private static final int NATURAL_MIN = 0;
    private static final int NATURAL_MAX = 100;

    @Test
    public void testNaturalGenerator() {
        final Level lev = new LevelFactoryImpl("Mail Room", 1, InputType.RANDOM_NATURALS)
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .addToSolution(new Output()).addValueToAddress(Value.number(0), 0).build();
        assertEquals(Arrays.asList(Input.class, Output.class), lev.getAllowedInstructions());
        lev.getInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= NATURAL_MIN && nat <= NATURAL_MAX);
        });
    }
}
