package todo.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import todo.controller.program.Program;
import todo.controller.program.ProgramImpl;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.SuccessfulExecutionEvent;
import todo.events.WrongOutputEvent;
import todo.level.LevelsStorageImpl;
import todo.vm.instructions.Input;
import todo.vm.instructions.Instruction;
import todo.vm.instructions.Jump;
import todo.vm.instructions.Output;

public class SimpleLevelTest {
    private static final String LEVEL_TITLE = "Mail Room";
    private final LevelController controller;
    private final List<String> errorsLog;
    private final List<String> successLog;
    private ExecutionController exec;
    private Program backupProgram;

    public SimpleLevelTest() throws IOException {
        this.errorsLog = new ArrayList<>();
        this.successLog = new ArrayList<>();
        this.controller = new ControllerImpl().loadLevel(LEVEL_TITLE);
        this.controller.getEventManager().listen(ExecutionErrorEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(PathologicalInputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager().listen(WrongOutputEvent.class, e -> this.errorsLog.add(e.getMessage()));
        this.controller.getEventManager()
                       .listen(SuccessfulExecutionEvent.class, e -> this.successLog.add(e.getMessage()));

    }

    @Before
    public void prepareTest() {
        // Any previously existing program is saved so that it is not overwritten during
        // the test
        this.backupProgram = new ProgramImpl(this.controller.getProgram().getInstructions(),
                this.controller.getLevelAllowedInstructions());
        this.errorsLog.clear();
        this.successLog.clear();
    }

    @After
    public void restoreProgram() throws IOException {
        SaveManager.saveProgram(this.backupProgram, new LevelsStorageImpl().getLevel(LEVEL_TITLE));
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
        program.clear();
        for (final Instruction instr : instructions) {
            program.add(program.getInstructions().size(), instr);
        }
    }
}
