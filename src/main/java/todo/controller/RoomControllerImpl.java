package todo.controller;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import todo.events.EventManager;
import todo.events.ExecutionStateChangedEvent;
import todo.events.GameStateChangedEvent;
import todo.menu.MenuObserver;
import todo.rooms.AnimationsSpeed;
import todo.rooms.AnimationsSpeedImpl;
import todo.utils.Checks;
import todo.utils.UIConstants;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private final LevelController levelController;
    private final MenuObserver menuObserver;
    private final AnimationsSpeed animationsSpeed;
    private final EventManager eventManager;
    private Optional<ExecutionController> execution;
    private PlayState playState;

    public RoomControllerImpl(final LevelController levelController, final MenuObserver menuObserver) {
        this.levelController = Objects.requireNonNull(levelController);
        this.menuObserver = Objects.requireNonNull(menuObserver);
        this.execution = Optional.empty();
        this.animationsSpeed = new AnimationsSpeedImpl(UIConstants.ANIMATIONS_BASE_SECONDS,
                UIConstants.ANIMATIONS_INCREMENTS, UIConstants.ANIMATIONS_MIN_INCREMENTS,
                UIConstants.ANIMATIONS_MAX_INCREMENTS);
        this.playState = PlayState.NONE;
        this.eventManager = levelController.getEventManager();
    }

    @Override
    public LevelController getLevelController() {
        return this.levelController;
    }

    @Override
    public Optional<ExecutionController> getExecutionController() {
        return this.execution;
    }

    @Override
    public AnimationsSpeed getAnimationsSpeed() {
        return this.animationsSpeed;
    }

    @Override
    public void onPlay() {
        Checks.require(!isPlaying(), IllegalStateException.class, "The game is already playing.");
        startExecution();
        this.playState = PlayState.FULLY;
        this.eventManager.dispatch(ExecutionStateChangedEvent.PLAY);
        refreshScreen();
    }

    @Override
    public void onStep() {
        Checks.require(canStep(), IllegalStateException.class, "The game can not be stepped.");
        startExecution();
        this.playState = PlayState.STEP;
        this.eventManager.dispatch(ExecutionStateChangedEvent.STEP);
        refreshScreen();
    }

    @Override
    public void onStop() {
        if (this.execution.isPresent()) {
            this.execution.get().stop();
            this.playState = PlayState.NONE;
        }
        refreshRoom();
        refreshScreen();
    }

    @Override
    public void onUndo() {
        this.levelController.getProgram().undo();
        refreshScreen();
    }

    @Override
    public void onRedo() {
        this.levelController.getProgram().redo();
        refreshScreen();
    }

    @Override
    public void onCopy() {
        this.levelController.getProgram().copy();
    }

    @Override
    public void onPaste() {
        this.levelController.getProgram().paste();
        refreshScreen();
    }

    @Override
    public void add(final Instruction instruction, final int to) {
        this.levelController.getProgram().add(to, Objects.requireNonNull(instruction));
        refreshScreen();
    }

    @Override
    public void move(final Instruction instruction, final int to) {
        this.levelController.getProgram().move(getPosition(instruction), to);
        refreshScreen();
    }

    @Override
    public void remove(final Instruction instruction) {
        this.levelController.getProgram().remove(getPosition(instruction));
        refreshScreen();
    }

    @Override
    public void replace(final Instruction oldInstruction, final Instruction newInstruction) {
        this.levelController.getProgram().replace(getPosition(oldInstruction), newInstruction);
        refreshScreen();
    }

    @Override
    public void onExit() {
        this.menuObserver.openMenuScreen();
    }

    @Override
    public void onIncreaseSpeed() {
        this.animationsSpeed.increase();
    }

    @Override
    public boolean canIncreaseSpeed() {
        return this.animationsSpeed.canIncrease();
    }

    @Override
    public void onDecreaseSpeed() {
        this.animationsSpeed.decrease();
    }

    @Override
    public boolean canDecreaseSpeed() {
        return this.animationsSpeed.canDecrease();
    }

    @Override
    public boolean canUndo() {
        return this.levelController.getProgram().canUndo();
    }

    @Override
    public boolean canRedo() {
        return this.levelController.getProgram().canRedo();
    }

    @Override
    public boolean isPlaying() {
        if (this.execution.isPresent() && this.execution.get().hasFinished()) {
            this.playState = PlayState.NONE;
        }
        return this.playState != PlayState.NONE;
    }

    @Override
    public void onClear() {
        this.levelController.getProgram().clear();
        refreshScreen();
    }

    @Override
    public boolean canStep() {
        isPlaying(); // Update the state
        return this.playState != PlayState.FULLY;
    }

    @Override
    public int getPosition(final Instruction instruction) {
        return this.levelController.getProgram().getInstructionIndex(instruction);
    }

    @Override
    public List<Instruction> getInstructions() {
        return this.levelController.getProgram().getInstructions();
    }

    private void startExecution() {
        if (!this.execution.isPresent() || this.execution.get().hasFinished()) {
            this.execution = Optional.of(this.levelController.start());
        }
    }

    private void refreshScreen() {
        this.eventManager.dispatch(new GameStateChangedEvent());
    }

    private void refreshRoom() {
        this.eventManager.dispatch(ExecutionStateChangedEvent.STOP);
    }

    private enum PlayState {
        FULLY, STEP, NONE;
    }
}
