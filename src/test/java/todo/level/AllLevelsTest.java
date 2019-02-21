package todo.level;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;

import org.junit.Test;

import todo.level.LevelImpl.LevelBuilder;
import todo.vm.MicrocodeBuilder;
import todo.vm.instructions.Instruction;

public class AllLevelsTest {

    @Test
    public void testGetLevelFromTitle() {
        final AllLevels levels = new LevelsListImpl();
        final Instruction instr = new Instruction() {

            @Override
            public void buildMicrocode(final MicrocodeBuilder builder) {
            }
        };
        assertEquals(
                new LevelBuilder("Post Office", 1, 2).addAllowedInstructions(Arrays.asList(instr))
                        .addSolution(Arrays.asList(instr)).build().toString(),
                levels.getLevel("Post Office").toString());
        assertEquals(
                new LevelBuilder("Copy Floor", 2, 3).addAllowedInstructions(Arrays.asList(instr))
                        .addSolution(Arrays.asList(instr)).build().toString(),
                levels.getLevel("Copy Floor").toString());
    }

    @Test
    public void testGetTitle() {
        final AllLevels levels = new LevelsListImpl();
        assertEquals("Post Office", levels.getTitle(1));
        assertEquals("Copy Floor", levels.getTitle(2));
    }
}
