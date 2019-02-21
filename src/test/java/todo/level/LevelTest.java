package todo.level;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class LevelTest {

    @Test
    public void testBuilderAndGetters() {
        final List<Instruction> allowed = Arrays.asList(new Input(), new Output());
        final List<Instruction> solution = Arrays.asList(new Input());
        final LevelBuilder builder = new LevelBuilder("Post Office", 1, 2);
        final Level lev = builder.setAllowedInstructions(allowed).setSolution(solution).build();
        assertEquals("Post Office", lev.getTitle());
        assertEquals(1, lev.getNumber());
        assertEquals(2, lev.getMemoryAddressCount());
        assertEquals(allowed, lev.getAllowedInstructions());
        assertEquals(solution, lev.getSolution());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        final LevelBuilder builder = new LevelBuilder("Post Office", 0, -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnIndex() {
        final LevelBuilder builder = new LevelBuilder("Post Office", -5, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnAllowed() {
        final Level lev = new LevelBuilder("Post Office", 0, 1).setAllowedInstructions(null).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnSolution() {
        final Level lev = new LevelBuilder("Post Office", 0, 1).setSolution(null).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMultipleAllowedInstruction() {
        final Level lev = new LevelBuilder("Post Office", 0, 1)
                .setAllowedInstructions(Arrays.asList(new Input(), new Input())).build();
    }
}
