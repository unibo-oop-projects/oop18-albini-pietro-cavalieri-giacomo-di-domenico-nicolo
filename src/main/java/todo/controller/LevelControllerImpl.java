package todo.controller;

import java.util.List;
import java.util.Set;

import todo.controller.program.ProgramManager;
import todo.level.Level;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelControllerImpl implements LevelController {
    private final Level level;
    // TODO: private final ProgramManager programManager;

    public LevelControllerImpl(final Level level) {
        this.level = level;
        // TODO: this.programManager = new ProgramManagerImpl();
    }

    @Override
    public String getLevelTitle() {
        return this.level.getTitle();
    }

    @Override
    public List<Value> getLevelMemoryAddresses() {
        return this.level.getMemoryAddresses();
    }

    @Override
    public Set<Class<? extends Instruction>> getLevelAllowedInstructions() {
        return this.level.getAllowedInstructions();
    }

    @Override
    public ExecutionController start() {
        throw new UnsupportedOperationException();
        // TODO: return new ExecutionControllerImpl(new VmImpl(this.programManager(),
        // this.level.getInput()));
    }

    @Override
    public ProgramManager getProgramManager() {
        throw new UnsupportedOperationException();
        // TODO: return this.programManager;
    }
}
