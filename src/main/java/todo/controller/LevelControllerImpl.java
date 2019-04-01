package todo.controller;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import todo.controller.program.ProgramManager;
import todo.controller.program.ProgramManagerImpl;
import todo.events.EventManager;
import todo.events.EventManagerImpl;
import todo.events.ExecutionErrorEvent;
import todo.events.PathologicalInputEvent;
import todo.events.WrongOutputEvent;
import todo.level.Level;
import todo.vm.Value;
import todo.vm.instructions.Instruction;

public class LevelControllerImpl implements LevelController {
    private final ProgramManager programManager;
    private final EventManager eventManager;
    private final Level level;
    private List<Value> currentInput;

    LevelControllerImpl(final Level level) {
        this.eventManager = new EventManagerImpl();
        this.level = Objects.requireNonNull(level);
        this.programManager = new ProgramManagerImpl(this.level.getAllowedInstructions());
        this.currentInput = this.level.getInput();

        this.eventManager.listen(ExecutionErrorEvent.class, e -> this.currentInput = this.level.getInput());
        this.eventManager.listen(WrongOutputEvent.class, e -> this.currentInput = this.level.getInput());
        this.eventManager.listen(PathologicalInputEvent.class, e -> this.currentInput = e.getInput());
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
    public List<Value> getCurrentInput() {
        return Collections.unmodifiableList(this.currentInput);
    }

    @Override
    public ExecutionController start() {
        return new ExecutionControllerImpl(this, this.level);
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
