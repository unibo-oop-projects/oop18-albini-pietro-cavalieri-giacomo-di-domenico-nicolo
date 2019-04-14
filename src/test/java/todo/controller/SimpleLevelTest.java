package todo.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import todo.controller.program.DummyClipboard;
import todo.controller.program.Program;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.SuccessfulExecutionEvent;
import todo.events.WrongOutputEvent;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class SimpleLevelTest extends AbstractFileSavingTest {
    private static final String LEVEL_TITLE = "Mail Room";

    private final LevelController controller;
    private final List<String> errorsLog;
    private final List<String> successLog;
    private ExecutionController exec;

    public SimpleLevelTest() throws IOException {
        super(LEVEL_TITLE);
        this.errorsLog = new ArrayList<>();
        this.successLog = new ArrayList<>();
        this.controller = new ControllerImpl(new DummyClipboard()).loadLevel(LEVEL_TITLE);
        this.controller.getEventManager().listen(ExecutionErrorEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(PathologicalInputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(WrongOutputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager()
                       .listen(SuccessfulExecutionEvent.class, e -> this.successLog.add(e.getMessage()));
    }

    @Override
    protected void onBefore() {
        this.errorsLog.clear();
        this.successLog.clear();
        this.controller.getProgram().clear();
    }

    @Override
    protected void onAfter() {
        assertTrue(this.exec.hasFinished());
    }

    @Test
    public void testCorrectProgram() {
        final Program program = this.controller.getProgram();
        program.add(0, new Jump());
        program.move(0, 1);
        program.add(1, new Input());
        program.add(2, new Output());
        runProgram();
        assertTrue(this.exec.hasReachedMinimumInstructionCount());
        assertTrue(this.exec.hasReachedMinimumStepsCount());
        assertTrue(this.errorsLog.isEmpty());
        assertEquals(1, this.successLog.size());
    }

    @Test
    public void testProgramWithNoInstructionGoal() {
        runProgram(new Input(), new Output(), new Input(), new Output(), new Input(), new Output(), new Input(),
                new Output(), new Input(), new Output(), new Input(), new Output(), new Input(), new Output(),
                new Input(), new Output(), new Input(), new Output(), new Input(), new Output(), new Input(),
                new Output(), new Input(), new Output());
        assertFalse(this.exec.hasReachedMinimumInstructionCount());
        assertTrue(this.exec.hasReachedMinimumStepsCount());
        assertTrue(this.errorsLog.isEmpty());
        assertEquals(1, this.successLog.size());
    }

    @Test
    public void testWrongOutputProgram() {
        runProgram(new Input(), new Output());
        assertEquals(1, this.errorsLog.size());
        assertTrue(this.successLog.isEmpty());
    }

    private void runProgram(final Instruction... instructions) {
        setInstructions(instructions);
        this.exec = this.controller.start();
        while (!this.exec.hasFinished()) {
            this.exec.step();
        }
    }

    private void setInstructions(final Instruction... instructions) {
        final Program program = this.controller.getProgram();
        for (final Instruction instr : instructions) {
            program.add(program.getInstructions().size(), instr);
        }
    }
}
