package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

import todo.level.inputs.InputType;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class LevelTest {

    @Test
    public void testBuilderAndGetters() {
        final Level lev1 = new LevelFactoryImpl("Mail Room", 2, InputType.RANDOM_NATURALS)
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        assertEquals("Mail Room", lev1.getTitle());
        assertTrue(lev1.getAllowedInstructions().contains(Input.class));
        assertEquals(2, lev1.getAllowedInstructions().size());
        assertEquals(new Input(), lev1.getSolution().get(0));
        assertEquals(1, lev1.getSolution().size());
        final Level lev2 = new LevelFactoryImpl("Busy Mail Room", 3, InputType.RANDOM_NATURALS)
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        assertEquals("Busy Mail Room", lev2.getTitle());
        assertNotEquals(lev1, lev2);
    }

    @Test
    public void testMemoryAddresses() {
        final Level lev = new LevelFactoryImpl("Mail Room", 1, InputType.RANDOM_NATURALS).addToSolution(new Input())
                .addAllowedInstruction(Input.class).addValueToAddress(Value.number(0), 0).build();
        assertEquals(Arrays.asList(Value.number(0)), lev.getMemoryAddresses());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelFactoryImpl("Post Office", -5, InputType.RANDOM_NATURALS);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnAllowed() {
        new LevelFactoryImpl("Post Office", 1, InputType.RANDOM_NATURALS).addToSolution(new Input()).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnSolution() {
        new LevelFactoryImpl("Post Office", 1, InputType.RANDOM_NATURALS).addAllowedInstruction(new Output().getClass())
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMultipleAllowedInstruction() {
        new LevelFactoryImpl("Post Office", 1, InputType.RANDOM_NATURALS).addAllowedInstruction(new Input().getClass())
                .addAllowedInstruction(Input.class).build();
    }
}
