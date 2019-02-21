package todo.level;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.util.Arrays;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.MicrocodeBuilder;
import todo.vm.instructions.Instruction;

public class LevelTest {

    @Test
    public void testBuilderAndGetters() {
        final LevelBuilder builder = new LevelBuilder("Post Office", 1, 2);
        final Instruction instr = new Instruction() {

            @Override
            public void buildMicrocode(final MicrocodeBuilder builder) {
            }
        };
        final Level lev = builder.addAllowedInstructions(Arrays.asList(instr, instr)).addSolution(Arrays.asList(instr))
                .build();
        assertEquals("Post Office", lev.getTitle());
        assertEquals(1, lev.getNumber());
        assertEquals(2, lev.getRegisterCount());
        assertEquals(Arrays.asList(instr, instr), lev.getAllowedInstructions());
        assertEquals(Arrays.asList(instr), lev.getSolution());
    }

    @SuppressWarnings("unused")
    @Test
    public void testExceptions() {
        final Instruction instr = new Instruction() {

            @Override
            public void buildMicrocode(final MicrocodeBuilder builder) {
            }
        };
        try {
            final LevelBuilder builder = new LevelBuilder("Post Office", 1, -5);
            fail("Number of registers can't be below 1");
        } catch (final IllegalArgumentException e) {
        } catch (final Exception e) {
            fail("Wrong exception thrown");
        }
        try {
            final LevelBuilder builder = new LevelBuilder("Post Office", 0, 2);
            fail("Progressive number for a level can't be below 1");
        } catch (final IllegalArgumentException e) {
        } catch (final Exception e) {
            fail("Wrong exception thrown");
        }
        try {
            final Level lev = new LevelBuilder("Post Office", 1, 1).addAllowedInstructions(null).build();
            fail("List of allowed instructions can't be null");
        } catch (final IllegalArgumentException e) {
        } catch (final Exception e) {
            fail("Wrong exception thrown");
        }
        try {
            final Level lev = new LevelBuilder("Post Office", 1, 1).addSolution(null).build();
            fail("Solution can't be null");
        } catch (final IllegalArgumentException e) {
        } catch (final Exception e) {
            fail("Wrong exception thrown");
        }
        try {
            final Level lev = new LevelBuilder("Post Office", 1, 1).addAllowedInstructions(Arrays.asList(instr, instr))
                    .build();
            fail("List of allowed instructions can't contain multiple elements");
        } catch (final IllegalArgumentException e) {
        } catch (final Exception e) {
            fail("Wrong exception thrown");
        }
    }

}
