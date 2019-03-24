package todo.controller.program;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.Before;
import org.junit.Test;

import todo.vm.instructions.Add;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Output;

public class ProgramManagerTest {
    private final static List<Instruction> BASE_INSTRUCTIONS = Arrays.asList(new Input(), new Output());
    private ProgramManager manager;

    @Before
    public void prepareManager() {
        this.manager = new ProgramManagerImpl(
                BASE_INSTRUCTIONS.stream().map(instr -> instr.getClass()).collect(Collectors.toSet()));
        addFromList(BASE_INSTRUCTIONS, this.manager);
    }

    private void addFromList(final List<Instruction> instructions, final ProgramManager manager) {
        instructions.forEach(instr -> manager.add(manager.getInstructions().size(), instr));
    }

    @Test
    public void testInsertion() {
        assertEquals(BASE_INSTRUCTIONS, this.manager.getInstructions());
        this.manager.add(1, new Input());
        assertEquals(Arrays.asList(new Input(), new Input(), new Output()), this.manager.getInstructions());
    }

    @Test
    public void testRemoval() {
        this.manager.remove(1);
        assertEquals(Arrays.asList(new Input()), this.manager.getInstructions());
        this.manager.remove(0);
        assertTrue(this.manager.getInstructions().isEmpty());
    }

    @Test
    public void testMove() {
        this.manager.move(0, 1);
        assertEquals(Arrays.asList(new Output(), new Input()), this.manager.getInstructions());
    }

    @Test
    public void testHistoryNavigation() {
        this.manager.undo();
        this.manager.redo();
        assertEquals(BASE_INSTRUCTIONS, this.manager.getInstructions());
        this.manager.add(0, new Input());
        this.manager.move(0, 2);
        this.manager.remove(0);
        assertEquals(Arrays.asList(new Output(), new Input()), this.manager.getInstructions());
        // Start undoing the changes
        this.manager.undo();
        assertEquals(Arrays.asList(new Input(), new Output(), new Input()), this.manager.getInstructions());
        this.manager.undo();
        assertEquals(Arrays.asList(new Input(), new Input(), new Output()), this.manager.getInstructions());
        this.manager.undo();
        assertEquals(BASE_INSTRUCTIONS, this.manager.getInstructions());
        this.manager.undo();
        this.manager.undo();
        assertTrue(this.manager.getInstructions().isEmpty());
        this.manager.redo();
        this.manager.redo();
        assertEquals(BASE_INSTRUCTIONS, this.manager.getInstructions());
    }

    @Test
    public void testWrongInsertion() {
        this.manager.add(0, new Add(0));
        assertEquals(BASE_INSTRUCTIONS, this.manager.getInstructions());
    }

    @Test(expected = IllegalStateException.class)
    public void testChangeHistory() {
        this.manager.undo();
        this.manager.add(1, new Input());
        assertEquals(Arrays.asList(new Input(), new Input()), this.manager.getInstructions());
        this.manager.redo();
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongUndo() {
        IntStream.range(0, 3).forEach(i -> this.manager.undo());
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongRedo() {
        this.manager.redo();
    }
}
