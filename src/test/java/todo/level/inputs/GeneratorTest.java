package todo.level.inputs;

import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import todo.level.Level;
import todo.level.LevelBuilderImpl;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class GeneratorTest {
    private static final int RANGE = 10;
    private static final int NATURAL_MIN = 0;

    @Test
    public void testNaturalGenerator() {
        final Level lev = new LevelBuilderImpl().setTitle("Post Office").setMemoryAddressesCount(0)
                .setInputGenerator(new RandomNaturalsGenerator(RANGE)).addAllowedInstruction(Input.class)
                .addAllowedInstruction(Output.class).addToSolution(new Input()).addToSolution(new Output())
                .addValueToAddress(Value.number(0), 0).build();
        lev.getInput(50).stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= NATURAL_MIN && nat <= RANGE);
        });
    }

    @Test
    public void testZeroTerminatedStrings() {
        final Level lev = new LevelBuilderImpl().setTitle("Post Office").setMemoryAddressesCount(2)
                .setInputGenerator(new ZeroTerminatedStringsGenerator(RANGE)).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build();
        final List<Value> input = lev.getInput(3);
        System.out.println(input);
        assertTrue(input.size() == 12);
        assertTrue(input.stream().filter(val -> val.equals(Value.number(0))).count() == 3);
    }
}
