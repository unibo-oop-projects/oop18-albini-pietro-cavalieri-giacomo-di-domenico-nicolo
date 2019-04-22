package todo.rooms;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import todo.controller.ExecutionController;
import todo.controller.LevelController;
import todo.entities.tasks.LoopableTaskManager;
import todo.entities.tasks.QueuedLoopableTaskManager;
import todo.events.EventManager;
import todo.events.ExecutionEndedEvent;
import todo.events.GameStateChangedEvent;
import todo.menu.MenuObserver;
import todo.rooms.tasks.StepTask;
import todo.rooms.tasks.VmTask;
import todo.utils.Checks;
import todo.utils.UIConstants;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private final LoopableTaskManager taskManager;
    private final LevelController levelController;
    private final MenuObserver menuObserver;
    private final RoomEventListener eventListener;
    private final AnimationsSpeed animationsSpeed;
    private final EventManager eventManager;
    private Optional<ExecutionController> execution;
    private PlayState playState;

    public RoomControllerImpl(final LevelController levelController, final MenuObserver menuObserver) {
        this.levelController = Objects.requireNonNull(levelController);
        this.menuObserver = Objects.requireNonNull(menuObserver);
        this.taskManager = new QueuedLoopableTaskManager();
        this.execution = Optional.empty();
        this.eventListener = new RoomEventListenerImpl(this, levelController.getEventManager());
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
        this.taskManager.add(new VmTask(this, this.execution.get(), this.eventListener));
        refreshScreen();
    }

    @Override
    public void onStep() {
        Checks.require(canStep(), IllegalStateException.class, "The game can not be stepped.");
        startExecution();
        this.playState = PlayState.STEP;
        this.taskManager.add(new StepTask(this, this.execution.get(), this.eventListener));
        refreshScreen();
    }

    @Override
    public void onStop() {
        if (this.execution.isPresent()) {
            this.execution.get().stop();
            this.playState = PlayState.NONE;
        }
        this.taskManager.removeAll();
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

    @Override
    public void onUpdate(final float deltaTime) {
        this.taskManager.tick(deltaTime);
    }

    private void startExecution() {
        if (!this.execution.isPresent() || this.execution.get().hasFinished()) {
            this.execution = Optional.of(this.levelController.start());
            this.eventListener.animationsCompleted();
        }
    }

    private void refreshScreen() {
        this.eventManager.dispatch(new GameStateChangedEvent());
    }

    private void refreshRoom() {
        this.eventManager.dispatch(new ExecutionEndedEvent());
    }

    private enum PlayState {
        FULLY, STEP, NONE;
    }
}
