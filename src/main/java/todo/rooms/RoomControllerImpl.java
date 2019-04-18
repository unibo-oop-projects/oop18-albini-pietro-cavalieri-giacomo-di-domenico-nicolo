package todo.rooms;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import todo.controller.ExecutionController;
import todo.controller.LevelController;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.entities.tasks.LoopableTaskManager;
import todo.entities.tasks.QueuedLoopableTaskManager;
import todo.menu.MenuObserver;
import todo.rooms.tasks.StepTask;
import todo.rooms.tasks.VmTask;
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;
import todo.utils.Checks;
import todo.utils.UIConstants;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private final LoopableTaskManager taskManager;
    private final LevelController levelController;
    private final MenuObserver menuObserver;
    private final RoomScreen roomScreen;
    private final RoomEventListener eventListener;
    private final AnimationsSpeed animationsSpeed;
    private Room room;
    private Optional<ExecutionController> execution;
    private PlayState playState;
    private boolean uiLocked;

    public RoomControllerImpl(final LevelController levelController, final MenuObserver menuObserver) {
        this.levelController = Objects.requireNonNull(levelController);
        this.menuObserver = Objects.requireNonNull(menuObserver);
        this.taskManager = new QueuedLoopableTaskManager();
        this.execution = Optional.empty();
        this.eventListener = new RoomEventListenerImpl(this, levelController.getEventManager());
        // TODO: move to UIConstants
        this.animationsSpeed = new AnimationsSpeedImpl(UIConstants.ANIMATIONS_BASE_SECONDS,
                UIConstants.ANIMATIONS_INCREMENTS, UIConstants.ANIMATIONS_MIN_INCREMENTS,
                UIConstants.ANIMATIONS_MAX_INCREMENTS);
        this.playState = PlayState.NONE;
        this.uiLocked = false;
        refreshRoom();
        this.roomScreen = new RoomScreenImpl(this);
        refreshScreen();
    }

    @Override
    public Room getRoom() {
        return this.room;
    }

    @Override
    public LevelController getLevelController() {
        return this.levelController;
    }

    @Override
    public RoomScreen getRoomScreen() {
        return this.roomScreen;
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
        this.uiLocked = true;
        this.taskManager.add(new VmTask(this, this.execution.get(), this.eventListener));
        refreshScreen();
    }

    @Override
    public void onStep() {
        Checks.require(canStep(), IllegalStateException.class, "The game can not be stepped.");
        startExecution();
        this.playState = PlayState.STEP;
        this.uiLocked = true;
        this.taskManager.add(new StepTask(this, this.execution.get(), this.eventListener));
        refreshScreen();
    }

    @Override
    public void onStop() {
        if (this.execution.isPresent()) {
            this.execution.get().stop();
            this.playState = PlayState.NONE;
        }
        this.uiLocked = false;
        this.taskManager.removeAll();
        refreshRoom();
        this.roomScreen.reloadRoom();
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
    public void onInfo() {
        this.roomScreen.showLevelDescription();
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
    public boolean isUiLocked() {
        return this.uiLocked;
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
    public int getInstructionsCount() {
        return this.levelController.getProgram().getInstructions().size();
    }

    @Override
    public void onUpdate(final float deltaTime) {
        this.taskManager.tick(deltaTime);
        getRoomScreen().getPlaybackControls().refresh();
    }

    private void refreshRoom() {
        final List<ValueBox> initialInput = this.levelController.getCurrentInput()
                                                                .stream()
                                                                .filter(val -> val.isPresent())
                                                                .map(val -> new ValueBoxImpl.Builder().value(val)
                                                                                                      .build())
                                                                .collect(Collectors.toList());
        final List<Optional<ValueBox>> initialMemory = this.levelController.getLevelMemoryAddresses()
                                                                           .stream()
                                                                           .map(val -> {
                                                                               if (val.isPresent()) {
                                                                                   return new ValueBoxImpl.Builder().value(
                                                                                           val).build();
                                                                               } else {
                                                                                   return null;
                                                                               }
                                                                           })
                                                                           // This is done in two steps otherwise Java's
                                                                           // type inference screws up
                                                                           .map(val -> Optional.ofNullable(val))
                                                                           .collect(Collectors.toList());
        this.room = new RoomImpl.Builder(this.animationsSpeed).initialInput(initialInput)
                                                              .memoryArea(
                                                                      this.levelController.getLevelMemoryAreaWidth(),
                                                                      this.levelController.getLevelMemoryAreaHeight(),
                                                                      initialMemory)
                                                              .build();
    }

    private void refreshScreen() {
        this.roomScreen.getProgramUI().refresh(this.levelController.getProgram().getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
    }

    private void startExecution() {
        if (!this.execution.isPresent() || this.execution.get().hasFinished()) {
            this.execution = Optional.of(this.levelController.start());
            this.eventListener.animationsCompleted();
        }
    }

    private static enum PlayState {
        FULLY, STEP, NONE;
    }
}
