package todo.level;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomIntegersGenerator;
import todo.level.parser.BaseParserTest;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

/**
 * The basic tests for the getter are already included in the class
 * {@link BaseParserTest}.
 */
public class LevelBuilderTest {

    @Test(expected = IndexOutOfBoundsException.class)
    public void testEmptyMemoryAddressesCantAdd() {
        new LevelBuilder().setTitle("Busy Mail Room")
                          .setMemoryAddressesCount(0)
                          .setInputGenerator(new RandomIntegersGenerator())
                          .addAllowedInstruction(Input.class)
                          .addToSolution(new Input())
                          .addValueToAddress(Value.number(0), 0)
                          .build();
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testDoubleCreationBuilder() {
        final LevelBuilder builder = new LevelBuilder();
        builder.setTitle("Mail Room")
               .setInputGenerator(new RandomIntegersGenerator())
               .addAllowedInstruction(Input.class)
               .setDescription("Foo")
               .addAllowedInstruction(Output.class)
               .addToSolution(new Input())
               .build();
        builder.setTitle("Mail Room")
               .setInputGenerator(new RandomIntegersGenerator())
               .addAllowedInstruction(Input.class)
               .setDescription("Foo")
               .addAllowedInstruction(Output.class)
               .addToSolution(new Input())
               .build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelBuilder().setTitle("Busy Mail Room")
                          .setMemoryAddressesCount(-5)
                          .setInputGenerator(new RandomIntegersGenerator());
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnAllowed() {
        new LevelBuilder().setNumber(1).addToSolution(new Input()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnSolution() {
        new LevelBuilder().setNumber(1).addAllowedInstruction(new Output().getClass()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testMultipleAllowedInstruction() {
        new LevelBuilder().setNumber(1)
                          .addToSolution(new Input())
                          .addAllowedInstruction(Input.class)
                          .addAllowedInstruction(Input.class)
                          .build();
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongProgressiveNumber() {
        new LevelBuilder().setNumber(-5);
    }
}
