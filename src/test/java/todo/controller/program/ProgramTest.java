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

public class ProgramTest {
    private Program program;
    private List<Instruction> instructions;

    private Program buildFromInstructions(final List<Instruction> instructions) {
        final Program program = new Program();
        instructions.forEach(program::add);
        return program;
    }

    @Before
    public void prepareProgram() {
        this.instructions = new ArrayList<>(Arrays.asList(new Input(), new Output(), new Input()));
        this.program = buildFromInstructions(this.instructions);
    }

    @Test
    public void testInsertion() {
        assertEquals(this.instructions, this.program.getInstructions());
        this.program.add(new Output());
        assertEquals(this.instructions.size() + 1, this.program.getInstructions().size());
    }

    @Test
    public void testMove() {
        this.program.move(1, 1);
        assertEquals(this.instructions, this.program.getInstructions());
        this.program.move(0, 2);
        assertEquals(Arrays.asList(new Output(), new Input(), new Input()), this.program.getInstructions());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testOutOfBoundMove() {
        this.program.move(0, -1);
    }

    @Test
    public void testRemove() {
        this.program.remove(0);
        assertEquals(this.instructions.subList(1, this.instructions.size()), this.program.getInstructions());
    }

}
