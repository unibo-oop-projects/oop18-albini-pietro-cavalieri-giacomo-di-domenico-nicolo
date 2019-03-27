package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.util.stream.Collectors;

import org.jooq.lambda.fi.util.function.CheckedFunction;
import org.junit.Before;
import org.junit.Test;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomIntegersGenerator;
import todo.level.parser.BaseParserTest;
import todo.level.parser.LevelParser;
import todo.level.parser.LevelParserImpl;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

/**
 * The basic tests for the getter are already included in the class
 * {@link BaseParserTest}.
 */
public class LevelBuilderTest {
    private static final LevelParser PARSER = new LevelParserImpl();

    private Level level;

    @Before
    public void getLevel() {
        try (final ScanResult levelScan = new ClassGraph().whitelistPackages("levels").scan()) {
            this.level = levelScan.getAllResourcesAsMap()
                                  .get("levels/MailRoom.xml")
                                  .stream()
                                  .map(CheckedFunction.unchecked(r -> r.open()))
                                  .map(PARSER::parseLevel)
                                  .collect(Collectors.toList())
                                  .get(0);
        }
    }

    @Test
    public void testEquals() {
        final Level lev1 = this.level;
        final Level lev2 = this.level;
        final Level lev3 = new LevelBuilder().setTitle("Busy Mail Room")
                                             .setMemoryAddressesCount(3)
                                             .setDescription("Foo")
                                             .setInputGenerator(new RandomIntegersGenerator())
                                             .addAllowedInstruction(Input.class)
                                             .addAllowedInstruction(Output.class)
                                             .addToSolution(new Input())
                                             .build();
        assertEquals(lev1, lev2);
        assertNotEquals(lev1, lev3);

    }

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
        new LevelBuilder().addToSolution(new Input()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testNullExceptionOnSolution() {
        new LevelBuilder().addAllowedInstruction(new Output().getClass()).build();
    }

    @Test(expected = IllegalStateException.class)
    public void testMultipleAllowedInstruction() {
        new LevelBuilder().addAllowedInstruction(Input.class).addAllowedInstruction(Input.class).build();
    }
}
