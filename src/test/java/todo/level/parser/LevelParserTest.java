package todo.level.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import todo.level.Level;
import todo.vm.Value;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class LevelParserTest {

    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String FILE_NAME = "PostOffice.xml";
    private static final File FILE_PATH = new File(HOME + SEPARATOR + "eclipse-workspace" + SEPARATOR + "todo"
            + SEPARATOR + "assets" + SEPARATOR + "levels" + SEPARATOR + FILE_NAME);
    private Level level;

    private Level getLevel() {
        try {
            this.level = new LevelParserImpl().parseLevel(FILE_PATH);
        } catch (final LevelParsingException e) {
            e.printStackTrace();
        }
        return this.level;
    }

    @Test
    public void testTitle() {
        assertEquals("Post Office", getLevel().getTitle());
    }

    @Test
    public void testDescription() {
        assertEquals("Bring every box from input to output", getLevel().getDescription());
    }

    @Test
    public void testAllowedInstruction() {
        final Set<Class<? extends Instruction>> expected = new HashSet<>();
        expected.add(Input.class);
        expected.add(Output.class);
        expected.add(Jump.class);
        expected.add(new Jump().getTarget().getClass());
        assertEquals(expected, getLevel().getAllowedInstructions());
    }

    @Test
    public void testSolution() {
        final List<Instruction> expected = new ArrayList<>();
        final Jump jump = new Jump();
        expected.add(jump.getTarget());
        expected.add(new Input());
        expected.add(new Output());
        expected.add(jump);
//        assertEquals(expected, getLevel().getSolution());
    }

    @Test
    public void testInput() {
        getLevel().getInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= 1 && nat <= 20);
        });
    }

    @Test
    public void testMemoryAddresses() {
        assertTrue(getLevel().getMemoryAddresses().isEmpty());
    }

    @Test(expected = LevelParsingException.class)
    public void testException() throws LevelParsingException {
        new LevelParserImpl().parseLevel(new File(FILE_PATH, FILE_NAME));
    }

}
