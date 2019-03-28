package todo.vm.parser;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Test;

import todo.vm.Value;
import todo.vm.Vm;
import todo.vm.VmImpl;
import todo.vm.exceptions.VmRuntimeException;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class ParserTest {
    @Test
    public void testEmptyInput() {
        assertEquals(Collections.emptyList(), parse(""));
    }

    @Test
    public void testEmptyLines() {
        assertEquals(l(new Input(), new Output()), parse("\n\ninput\n\noutput\n\n\n\n\n"));
    }

    @Test
    public void testSimpleProgram() {
        final Jump jump = new Jump();
        assertEquals(Arrays.asList(jump.getTarget(), new Input(), new Output(), jump),
                parse("loop:\ninput\noutput\njump loop"));
    }

    @Test
    public void testUnknownInstruction() {
        assertEquals("unknown instruction: foo", assertParseError("foo").getMessage());
    }

    @Test
    public void testInvalidJumpTargets() {
        assertEquals("duplicate jump target: foo", assertParseError("foo:\njump foo\njumpzero foo").getMessage());
        assertEquals("some jumps point to nothing", assertParseError("jump foo").getMessage());
        assertEquals("unused jump target: foo", assertParseError("foo:\ninput").getMessage());
    }

    @Test
    public void testExecutingParsedProgram() throws VmRuntimeException {
        final List<Instruction> parsed = parse("loop:\ninput\ncopyto 0\ninput\noutput\ncopyfrom 0\noutput\njump loop");
        final List<Value> input = l(Value.number(1), Value.number(2), Value.number(3), Value.number(4));
        final Vm vm = new VmImpl(parsed, input, l(Value.empty()));
        vm.execute();
        assertEquals(l(Value.number(2), Value.number(1), Value.number(4), Value.number(3)), vm.getOutput());
    }

    @SafeVarargs
    final private <T> List<T> l(final T... items) {
        // Just a shorthand to avoid writing Arrays.asList everywhere
        // @SafeVarargs is "safe" because it's also present in Arrays.asList, and this
        // just wraps that method
        return Arrays.asList(items);
    }

    private ParserException assertParseError(final String input) {
        try {
            parse(input);
            fail("parsing did not fail: " + input);
        } catch (final ParserException e) {
            return e;
        } catch (final Exception e) {
            fail("parsing failed with " + e.toString() + ": " + input);
        }
        // Everywhere fail() is called, but Java doesn't detect this is unreachable
        return null;
    }

    private List<Instruction> parse(final String input) {
        return new ParserImpl().parse(input);
    }
}
