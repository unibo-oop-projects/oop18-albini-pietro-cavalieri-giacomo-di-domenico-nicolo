package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.net.URISyntaxException;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.level.inputs.RandomIntegersGenerator;
import todo.level.parser.LevelParserImpl;
import todo.level.parser.LevelParserTest;
import todo.level.parser.LevelParsingException;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

/**
 * The basic tests for the getter are already included in the class
 * {@link LevelParserTest}.
 */
public class LevelTest {
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String FILE_NAME = "MailRoom.xml";
    private Level level;

    private Level getLevel() {
        try {
            final File level = new File(
                    ClassLoader.getSystemResource(SEPARATOR + "levels" + SEPARATOR + FILE_NAME).toURI());
            this.level = new LevelParserImpl().parseLevel(level);
        } catch (final LevelParsingException e) {
            fail("Error while parsing");
            e.printStackTrace();
        } catch (final URISyntaxException e) {
            fail("URI not correctly spelled");
            e.printStackTrace();
        }
        return this.level;
    }

    @Test
    public void testEquals() {
        final Level lev1 = getLevel();
        final Level lev2 = getLevel();
        final Level lev3 = new LevelBuilder().setTitle("Busy Post Office").setMemoryAddressesCount(3)
                .setDescription("Foo").setInputGenerator(new RandomIntegersGenerator())
                .addAllowedInstruction(Input.class).addAllowedInstruction(Output.class).addToSolution(new Input())
                .build();
        assertEquals(lev1, lev2);
        assertNotEquals(lev1, lev3);

    }

    @Test
    public void testEmptyMemoryAddresses() {
        final Level lev = new LevelBuilder().setTitle("Busy Post Office").setMemoryAddressesCount(0)
                .setDescription("Foo").setInputGenerator(new RandomIntegersGenerator())
                .addAllowedInstruction(Input.class).addToSolution(new Input()).build();
        assertTrue(lev.getMemoryAddresses().isEmpty());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testEmptyMemoryAdressesCantAdd() {
        new LevelBuilder().setTitle("Busy Post Office").setMemoryAddressesCount(0)
                .setInputGenerator(new RandomIntegersGenerator()).addAllowedInstruction(Input.class)
                .addToSolution(new Input()).addValueToAddress(Value.number(0), 0).build();
    }

    @Test(expected = UnsupportedOperationException.class)
    public void testDoubleCreationBuilder() {
        final LevelBuilder builder = new LevelBuilder();
        builder.setTitle("Post Office").setInputGenerator(new RandomIntegersGenerator())
                .addAllowedInstruction(Input.class).setDescription("Foo").addAllowedInstruction(Output.class)
                .addToSolution(new Input()).build();
        builder.setTitle("Post Office").setInputGenerator(new RandomIntegersGenerator())
                .addAllowedInstruction(Input.class).setDescription("Foo").addAllowedInstruction(Output.class)
                .addToSolution(new Input()).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelBuilder().setTitle("Busy Post Office").setMemoryAddressesCount(-5)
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
