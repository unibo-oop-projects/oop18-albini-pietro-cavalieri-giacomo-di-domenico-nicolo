package todo.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import todo.controller.program.ProgramManager;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.SuccessfullExecutionEvent;
import todo.events.WrongOutputEvent;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class TestSimpleLevel {
    private final LevelController controller;
    private final List<String> errorsLog;
    private final List<String> successLog;
    private ExecutionController exec;

    public TestSimpleLevel() throws IOException {
        this.errorsLog = new ArrayList<>();
        this.successLog = new ArrayList<>();
        this.controller = new ControllerImpl().loadLevel("Mail Room");
        this.controller.getEventManager().listen(ExecutionErrorEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(PathologicalInputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(WrongOutputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager()
                       .listen(SuccessfullExecutionEvent.class, e -> this.successLog.add(e.getMessage()));

    }

    @Before
    public void prepareTest() {
        this.errorsLog.clear();
        this.successLog.clear();
    }

    @Test
    public void testCorrectProgram() {
        final Jump jump = new Jump();
        runProgram(jump.getTarget(), new Input(), new Output(), jump);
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
        System.out.println(this.successLog);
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
        final ProgramManager programManager = this.controller.getProgramManager();
        for (int i = 0; i < programManager.getInstructions().size(); i++) {
            programManager.remove(i);
        }
        for (final Instruction instr : instructions) {
            programManager.add(programManager.getInstructions().size(), instr);
        }
    }
}
