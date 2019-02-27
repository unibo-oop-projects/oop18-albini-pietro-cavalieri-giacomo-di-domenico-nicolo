package todo.controller.program;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class CommandTest {
    private final static List<Instruction> BASE_INSTRUCTIONS = Arrays.asList(new Input(), new Output());

    private Program testProgram;

    @Before
    public void prepareProgram() {
        this.testProgram = new Program();
        appendToProgram(BASE_INSTRUCTIONS, this.testProgram);
    }

    private void appendToProgram(final List<Instruction> instructions, final Program program) {
        instructions.forEach(instr -> program.add(program.getInstructions().size(), instr));
    }

    private void testCommandUndoRedo(final ProgramCommand command, final Program program) {
        final List<Instruction> originalInstructions = new ArrayList<>(program.getInstructions());
        command.execute();
        command.unexecute();
        assertEquals(originalInstructions, program.getInstructions());
    }

    private void testSingleCommand(final ProgramCommand command, final List<Instruction> expected) {
        testCommandUndoRedo(command, this.testProgram);
        command.execute();
        assertEquals(expected, this.testProgram.getInstructions());
    }

    @Test
    public void testAdd() {
        testSingleCommand(new AddCommand(this.testProgram, 1, new Input()),
                Arrays.asList(new Input(), new Input(), new Output()));
    }

    @Test
    public void testRemove() {
        testSingleCommand(new RemoveCommand(this.testProgram, 0), Arrays.asList(new Output()));
    }

    @Test
    public void testMove() {
        testSingleCommand(new MoveCommand(this.testProgram, 0, 1), Arrays.asList(new Output(), new Input()));
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongExecute() {
        final ProgramCommand add = new AddCommand(this.testProgram, 0, new Input());
        add.execute();
        add.execute();
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongUnexecute() {
        final ProgramCommand add = new AddCommand(this.testProgram, 0, new Input());
        add.unexecute();
    }

    @Test(expected = NullPointerException.class)
    public void testNullReceiver() {
        new AddCommand(null, 0, new Input());
    }

    @Test(expected = NullPointerException.class)
    public void testAddNullInstruction() {
        new AddCommand(this.testProgram, 0, null);
    }
}
