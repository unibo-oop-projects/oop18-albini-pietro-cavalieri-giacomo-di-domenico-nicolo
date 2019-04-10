package todo.rooms;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import todo.controller.ExecutionController;
import todo.controller.LevelController;
import todo.entities.level.ValueBox;
import todo.entities.level.ValueBoxImpl;
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;
import todo.vm.Action;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {

    private final LevelController levelController;
    private final RoomScreen roomScreen;
    private final Room room;
    private Optional<ExecutionController> execution;

    public RoomControllerImpl(final LevelController levelController) {
        this.levelController = Objects.requireNonNull(levelController);
        this.execution = Optional.empty();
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

    @Override
    public void onPlay() {
        this.execution = Optional.of(this.levelController.start());
        while (!this.execution.get().hasFinished()) {
            final Action performedAction = this.execution.get().step();

        }
    }

    @Override
    public void onStop() {
        if (this.execution.isPresent()) {
            this.execution.get().stop();
        }
        refreshScreen();
    }

    @Override
    public void onStep() {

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
    }

    @Override
    public void onPaste() {
        // TODO Auto-generated method stub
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
        return true;
    }

    @Override
    public int getPosition(final Instruction instruction) {
        return this.levelController.getProgram().getInstructionIndex(instruction);
    }

    @Override
    public int getInstructionsCount() {
        return this.levelController.getProgram().getInstructions().size();
    }
}
