package todo.level;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class LevelTest {

    @Test
    public void testBuilderAndGetters() {
        final LevelBuilder builder = new LevelBuilder("Post Office", 1, 2);
        final Level lev = builder.addAllowedInstruction(new Input().getClass())
                .addAllowedInstruction(new Output().getClass()).addToSolution(new Input()).build();
        assertEquals("Post Office", lev.getTitle());
        assertEquals(1, lev.getNumber());
        assertEquals(2, lev.getAllowedInstructions().size());
        assertEquals(1, lev.getSolution().size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnRegister() {
        new LevelBuilder("Post Office", 0, -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testExceptionOnIndex() {
        new LevelBuilder("Post Office", -5, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnAllowed() {
        new LevelBuilder("Post Office", 0, 1).addToSolution(new Input()).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullExceptionOnSolution() {
        new LevelBuilder("Post Office", 0, 1).addAllowedInstruction(new Output().getClass()).build();
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMultipleAllowedInstruction() {
        new LevelBuilder("Post Office", 0, 1).addAllowedInstruction(new Input().getClass())
                .addAllowedInstruction(new Input().getClass()).build();
    }
}
