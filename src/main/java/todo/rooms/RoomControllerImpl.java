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
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;
import todo.utils.Checks;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private final LoopableTaskManager taskManager;
    private final LevelController levelController;
    private final RoomScreen roomScreen;
    private final Room room;
    private Optional<ExecutionController> execution;
    private boolean isPlaying;

    public RoomControllerImpl(final LevelController levelController) {
        this.levelController = Objects.requireNonNull(levelController);
        this.taskManager = new QueuedLoopableTaskManager();
        this.execution = Optional.empty();
        this.isPlaying = false;
        final List<ValueBox> initialInput = this.levelController.getCurrentInput()
                                                                .stream()
                                                                .filter(val -> val.isPresent())
                                                                .map(val -> new ValueBoxImpl.Builder().value(val)
                                                                                                      .build())
                                                                .collect(Collectors.toList());
        this.room = new RoomImpl.Builder().initialInput(initialInput).memoryArea(1, 1).build();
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

    private void startExecution() {
        if (!this.execution.isPresent() || this.execution.get().hasFinished()) {
            this.execution = Optional.of(this.levelController.start());
        }
    }

    @Override
    public void onPlay() {
        Checks.require(!isPlaying(), IllegalStateException.class, "The game is already playing.");
        startExecution();
        this.isPlaying = true;
        this.taskManager.add(null); // Aggiungo il VmTask che non si interrompe fino alla fine
        refreshScreen();
    }

    @Override
    public void onStep() {
        Checks.require(canStep(), IllegalStateException.class, "The game can not be stepped.");
        startExecution();
        this.taskManager.add(null); // Aggiungo lo stepTask che dopo uno step si interrompe
        refreshScreen();
    }

    @Override
    public void onStop() {
        if (this.execution.isPresent()) {
            this.execution.get().stop();
        }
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
        // TODO Auto-generated method stub
        refreshScreen();
    }

    @Override
    public void onPaste() {
        // TODO Auto-generated method stub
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

    private void refreshScreen() {
        this.roomScreen.getProgramUI().refresh(this.levelController.getProgram().getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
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
        return false;
    }

    @Override
    public boolean canStep() {
        return false;
    }

    @Override
    public int getPosition(final Instruction instruction) {
        return this.levelController.getProgram().getInstructionIndex(instruction);
    }

    @Override
    public int getInstructionsCount() {
        return this.levelController.getProgram().getInstructions().size();
    }

    /*
     * Non dovrebbe essere il metodo di una qualche interfaccia se chiamato
     * internamente dallo screen?
     */
    @Override
    public void onUpdate(final float deltaTime) {
        this.taskManager.tick(deltaTime);
    }
}
