package todo.controller.program;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import org.junit.Before;
import org.junit.Test;

import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class ProgramTest {
    private Program testProgram;
    private List<Instruction> instructions;

    private Program buildFromInstructions(final List<Instruction> instructions) {
        final Program program = new Program();
        IntStream.range(0, this.instructions.size()).forEach(i -> program.add(i, instructions.get(i)));
        return program;
    }

    @Before
    public void prepareProgram() {
        this.instructions = new ArrayList<>(Arrays.asList(new Input(), new Output(), new Input()));
        this.testProgram = buildFromInstructions(this.instructions);
    }

    @Test
    public void testInsertion() {
        assertEquals(this.instructions, this.testProgram.getInstructions());
        // Testing an "out of bound" insertion that results in appending the element
        this.testProgram.add(this.instructions.size(), new Output());
        this.instructions.add(new Output());
        assertEquals(this.instructions, this.testProgram.getInstructions());
        // Testing an insertion that results in a shift
        this.testProgram.add(1, new Input());
        this.instructions.add(1, new Input());
        assertEquals(this.instructions, this.testProgram.getInstructions());
    }

    @Test
    public void testMove() {
        this.testProgram.move(1, 1);
        assertEquals(this.instructions, this.testProgram.getInstructions());
        this.testProgram.move(0, 2);
        assertEquals(Arrays.asList(new Output(), new Input(), new Input()), this.testProgram.getInstructions());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testOutOfBoundMove() {
        this.testProgram.move(0, -1);
    }

    @Test
    public void testRemove() {
        this.testProgram.remove(0);
        assertEquals(this.instructions.subList(1, this.instructions.size()), this.testProgram.getInstructions());
    }
}
