package todo.controller.program;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class ProgramTest {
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

    @Test
    public void testAdd() {
        assertEquals(BASE_INSTRUCTIONS, this.testProgram.getInstructions());
        // Testing an "out of bound" insertion that results in appending the element
        this.testProgram.add(this.testProgram.getInstructions().size(), new Output());
        // Testing an insertion that results in a shift
        this.testProgram.add(2, new Input());
        assertEquals(Arrays.asList(new Input(), new Output(), new Input(), new Output()),
                this.testProgram.getInstructions());
    }

    @Test
    public void testMove() {
        this.testProgram.move(1, 1);
        assertEquals(BASE_INSTRUCTIONS, this.testProgram.getInstructions());
        this.testProgram.move(0, 1);
        assertEquals(Arrays.asList(new Output(), new Input()), this.testProgram.getInstructions());
        this.testProgram.move(1, 0);
        assertEquals(BASE_INSTRUCTIONS, this.testProgram.getInstructions());
    }

    @Test
    public void testRemove() {
        this.testProgram.remove(0);
        assertEquals(Arrays.asList(new Output()), this.testProgram.getInstructions());
    }

    @Test(expected = NullPointerException.class)
    public void testNullAdd() {
        this.testProgram.add(0, null);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testOutOfBoundMove() {
        this.testProgram.move(0, -1);
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testOutOfBoundAdd() {
        this.testProgram.add(-1, new Input());
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testOutOfBoundRemove() {
        this.testProgram.remove(-1);
    }
}
