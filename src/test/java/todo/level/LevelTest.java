package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Test;

import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class LevelTest {
    private static final String LEVEL_1_NAME = "Post Office";
    private static final String LEVEL_2_NAME = "Busy Post Office";
    private static final int RANGE = 10;

    @Test
    public void testBuilderAndGetters() {
        final Level lev1 = new LevelBuilderImpl(LEVEL_1_NAME, 2, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        assertEquals(LEVEL_1_NAME, lev1.getTitle());
        assertTrue(lev1.getAllowedInstructions().contains(Input.class));
        assertEquals(2, lev1.getAllowedInstructions().size());
        assertEquals(new Input(), lev1.getSolution().get(0));
        assertEquals(1, lev1.getSolution().size());
    }

    @Test
    public void testEquals() {
        final Level lev1 = new LevelBuilderImpl(LEVEL_1_NAME, 2, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        final Level lev2 = new LevelBuilderImpl(LEVEL_1_NAME, 2, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        final Level lev3 = new LevelBuilderImpl(LEVEL_2_NAME, 3, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        assertEquals(lev1, lev2);
        assertNotEquals(lev1, lev3);

    }

    @Test
    public void testMemoryAddresses() {
        final Level lev = new LevelBuilderImpl("Mail Room", 1, new RandomNaturalsGenerator(RANGE))
                .addToSolution(new Input()).addAllowedInstruction(Input.class).addValueToAddress(Value.number(0), 0)
                .build();
        assertEquals(Arrays.asList(Value.number(0)), lev.getMemoryAddresses());
    }

    @Test
    public void testEmptyMemoryAddresses() {
        final Level lev = new LevelBuilderImpl(LEVEL_1_NAME, 0, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(Input.class).addToSolution(new Input()).build();
        assertTrue(lev.getMemoryAddresses().isEmpty());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testEmptyMemoryAdressesCantAdd() {
        new LevelBuilderImpl(LEVEL_1_NAME, 0, new RandomNaturalsGenerator(RANGE)).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).addValueToAddress(Value.number(0), 0).build();
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testDoubleCreationBuilder() {
        final LevelBuilder builder = new LevelBuilderImpl(LEVEL_1_NAME, 1, new RandomNaturalsGenerator(RANGE));
        builder.addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        builder.addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelBuilderImpl("Post Office", -5, new RandomNaturalsGenerator(RANGE));
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnAllowed() {
        new LevelBuilderImpl("Post Office", 1, new RandomNaturalsGenerator(RANGE)).addToSolution(new Input()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnSolution() {
        new LevelBuilderImpl("Post Office", 1, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(new Output().getClass()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testMultipleAllowedInstruction() {
        new LevelBuilderImpl("Post Office", 1, new RandomNaturalsGenerator(RANGE))
                .addAllowedInstruction(new Input().getClass()).addAllowedInstruction(Input.class).build();
    }
}
