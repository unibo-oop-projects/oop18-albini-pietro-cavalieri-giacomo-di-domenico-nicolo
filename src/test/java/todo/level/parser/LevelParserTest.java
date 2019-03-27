package todo.level.parser;

import static org.hamcrest.CoreMatchers.hasItems;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.jooq.lambda.fi.util.function.CheckedFunction;
import org.junit.Before;
import org.junit.Test;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import todo.level.Level;
import todo.vm.Value;
import todo.vm.instructions.Add;
import todo.vm.instructions.CopyFrom;
import todo.vm.instructions.CopyTo;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.JumpInstruction;
import todo.vm.instructions.JumpZero;
import todo.vm.instructions.Output;
import todo.vm.instructions.Sub;

public class LevelParserTest {
    private static final String FILE_NAME = "LevelParserTester.xml";
    private static final LevelParser PARSER = new LevelParserImpl();

    private Level level;

    @Before
    private final void populateLevel() {
        try (final ScanResult levelScan = new ClassGraph().scan()) {
            this.level = levelScan.getResourcesWithPath(FILE_NAME)
                                  .stream()
                                  .map(CheckedFunction.unchecked(r -> r.open()))
                                  .map(PARSER::parseLevel)
                                  .collect(Collectors.toList())
                                  .get(0);
        }
    }

    @Test
    public void testTitle() {
        assertEquals("Tester", this.level.getTitle());
    }

    @Test
    public void testDescription() {
        assertEquals("This XML is a tester for parser", this.level.getDescription());
    }

    @Test
    public void testAllowedInstruction() {
        final Set<Class<? extends Instruction>> expected = new HashSet<>();
        expected.add(Input.class);
        expected.add(Output.class);
        expected.add(Jump.class);
        expected.add(new Jump().getTarget().getClass());
        expected.add(Add.class);
        expected.add(Sub.class);
        expected.add(CopyTo.class);
        expected.add(CopyFrom.class);
        expected.add(JumpZero.class);
        assertEquals(expected, this.level.getAllowedInstructions());
    }

    @Test
    public void testSolution() {
        final List<Instruction> expected = new ArrayList<>();
        final JumpInstruction ifZero = new JumpZero();
        final JumpInstruction mainLoop = new Jump();
        expected.add(mainLoop.getTarget());
        expected.add(new Input());
        expected.add(ifZero.getTarget());
        expected.add(new CopyTo(0));
        expected.add(new Add(0));
        expected.add(new Sub(0));
        expected.add(new Output());
        expected.add(mainLoop);
        expected.add(ifZero);
        assertEquals(expected, this.level.getSolution());
    }

    @Test
    public void testInput() {
        this.level.getInput().stream().map(Value::asNumber).forEach(nat -> {
            assertTrue(nat >= -10 && nat <= 10);
        });
        assertTrue(this.level.getInput().stream().count() == 10);
    }

    @Test
    public void testMemoryAddresses() {
        assertTrue(this.level.getMemoryAddresses().size() == 1);
        assertThat(this.level.getMemoryAddresses(), hasItems(Value.number(0)));
    }

}
