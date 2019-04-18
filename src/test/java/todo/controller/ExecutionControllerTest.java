package todo.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import org.junit.Test;

import todo.controller.program.DummyClipboard;
import todo.controller.program.Program;
import todo.events.ExecutionErrorEvent;
import todo.vm.ActionKind;
import todo.vm.instructions.Input;
import todo.vm.instructions.Output;

public class ExecutionControllerTest extends AbstractFileSavingTest {
    private static final String LEVEL_TITLE = "Busy Mail Room";

    private final LevelController levelController;
    private final List<String> errors;
    private ExecutionController executionController;

    public ExecutionControllerTest() throws IOException {
        super(LEVEL_TITLE);
        this.levelController = new ControllerImpl(new DummyClipboard()).loadLevel(LEVEL_TITLE);
        this.errors = new ArrayList<>();
        this.levelController.getEventManager().listen(ExecutionErrorEvent.class, e -> this.errors.add(e.getMessage()));
    }

    @Override
    protected void onBefore() {
        final Program program = this.levelController.getProgram();
        program.add(0, new Input());
        program.add(1, new Output());
        program.add(2, new Input());
        program.add(3, new Output());
        program.add(4, new Output()); // Wrong Instruction to generate an error
        this.executionController = this.levelController.start();
    }

    @Test
    public void testStep() {
        assertFalse(this.executionController.hasFinished());
        assertTrue(this.executionController.getOutput().isEmpty());
        assertEquals(ActionKind.PICK_INPUT, this.executionController.step().getKind());
        assertEquals(ActionKind.DROP_OUTPUT, this.executionController.step().getKind());
        assertEquals(ActionKind.PICK_INPUT, this.executionController.step().getKind());
        assertEquals(ActionKind.DROP_OUTPUT, this.executionController.step().getKind());
        // Executes the wrong instruction
        assertTrue(this.errors.isEmpty());
        assertEquals(ActionKind.NONE, this.executionController.step().getKind());
        assertFalse(this.errors.isEmpty());
        assertTrue(this.executionController.hasFinished());
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongStep() {
        this.executionController.stop();
        this.executionController.step();
    }

    @Test(expected = IllegalStateException.class)
    public void testWrongStepAfterError() {
        IntStream.range(0, 5).forEach(i -> this.executionController.step());
        this.executionController.step();
    }
}
