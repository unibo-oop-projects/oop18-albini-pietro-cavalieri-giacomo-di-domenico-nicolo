package todo.controller;

import java.util.List;
import java.util.Set;

import todo.controller.program.ProgramManager;
import todo.controller.program.ProgramManagerImpl;
import todo.events.EventManager;
import todo.events.EventManagerImpl;
import todo.level.Level;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelControllerImpl implements LevelController {
    private final ProgramManager programManager;
    private final EventManager eventManager;
    private final Level level;

    public LevelControllerImpl(final Level level) {
        this.programManager = new ProgramManagerImpl();
        this.eventManager = new EventManagerImpl();
        this.level = level;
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
        // TODO: passare l'input alla VM e passare l'eventMAnager al execution
        // controller così che possa usarlo
        throw new UnsupportedOperationException();
        // return new ExecutionControllerImpl(new
        // VmImpl(this.programManager.getInstructions(), null));
    }

    @Override
    public ProgramManager getProgramManager() {
        return this.programManager;
    }

    @Override
    public EventManager getEventManager() {
        return this.eventManager;
    }
}
