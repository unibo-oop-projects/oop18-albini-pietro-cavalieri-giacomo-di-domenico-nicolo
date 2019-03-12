package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.HashSet;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomNaturalsGenerator;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class LevelTest {
    private static final String LEVEL_1_NAME = "Post Office";
    private static final String LEVEL_2_NAME = "Busy Post Office";

    private LevelBuilder genericLevelBuilder() {
        return new LevelBuilder().setTitle(LEVEL_1_NAME).setMemoryAddressesCount(1)
                .setInputGenerator(new RandomNaturalsGenerator());
    }

    @Test
    public void testBuilderAndGetters() {
        final Level lev1 = genericLevelBuilder().addAllowedInstruction(Input.class).addAllowedInstruction(Output.class)
                .addToSolution(new Input()).build();
        assertEquals(LEVEL_1_NAME, lev1.getTitle());
        assertTrue(lev1.getAllowedInstructions().contains(Input.class));
        assertEquals(new HashSet<>(Arrays.asList(Input.class, Output.class)), lev1.getAllowedInstructions());
        assertEquals(new Input(), lev1.getSolution().get(0));
        assertEquals(1, lev1.getSolution().size());
    }

    @Test
    public void testEquals() {
        final Level lev1 = genericLevelBuilder().addAllowedInstruction(Input.class).addAllowedInstruction(Output.class)
                .addToSolution(new Input()).build();
        final Level lev2 = genericLevelBuilder().addAllowedInstruction(Input.class).addAllowedInstruction(Output.class)
                .addToSolution(new Input()).build();
        final Level lev3 = new LevelBuilder().setTitle(LEVEL_2_NAME).setMemoryAddressesCount(3)
                .setInputGenerator(new RandomNaturalsGenerator()).addAllowedInstruction(Input.class)
                .addAllowedInstruction(Output.class).addToSolution(new Input()).build();
        assertEquals(lev1, lev2);
        assertNotEquals(lev1, lev3);

    }

    @Test
    public void testMemoryAddresses() {
        final Level lev = genericLevelBuilder().addToSolution(new Input()).addAllowedInstruction(Input.class)
                .addValueToAddress(Value.number(0), 0).build();
        assertEquals(Arrays.asList(Value.number(0)), lev.getMemoryAddresses());
    }

    @Test
    public void testEmptyMemoryAddresses() {
        final Level lev = new LevelBuilder().setTitle(LEVEL_1_NAME).setMemoryAddressesCount(0)
                .setInputGenerator(new RandomNaturalsGenerator()).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).build();
        assertTrue(lev.getMemoryAddresses().isEmpty());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testEmptyMemoryAdressesCantAdd() {
        new LevelBuilder().setTitle(LEVEL_1_NAME).setMemoryAddressesCount(0)
                .setInputGenerator(new RandomNaturalsGenerator()).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).addValueToAddress(Value.number(0), 0).build();
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testDoubleCreationBuilder() {
        final LevelBuilder builder = genericLevelBuilder();
        builder.addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        builder.addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelBuilder().setTitle(LEVEL_1_NAME).setMemoryAddressesCount(-5)
                .setInputGenerator(new RandomNaturalsGenerator());
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnAllowed() {
        genericLevelBuilder().addToSolution(new Input()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnSolution() {
        genericLevelBuilder().addAllowedInstruction(new Output().getClass()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testMultipleAllowedInstruction() {
        genericLevelBuilder().addAllowedInstruction(new Input().getClass()).addAllowedInstruction(Input.class).build();
    }
}
