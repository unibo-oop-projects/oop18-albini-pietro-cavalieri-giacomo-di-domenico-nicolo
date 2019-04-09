package todo.rooms;

import java.io.IOException;
import java.util.Objects;

import todo.controller.ControllerImpl;
import todo.controller.LevelController;
import todo.controller.program.Program;
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private LevelController lvl;
    private Program program;
    private RoomScreen roomScreen;

    public RoomControllerImpl() {
        try {
            this.lvl = new ControllerImpl().loadLevel("Zero Terminated Sum");
        } catch (final IOException e) {
            return;
        }
        this.roomScreen = new RoomScreenImpl(this);
        this.program = this.lvl.getProgram();
    }

    @Override
    public Room getRoom() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public LevelController getLevelController() {
        return this.lvl;
    }

    @Override
    public RoomScreen getRoomScreen() {
        return this.roomScreen;
    }

    @Override
    public void onPlay() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onStop() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onUndo() {
        this.lvl.getProgram().undo();
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public void onRedo() {
        this.lvl.getProgram().redo();
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public void add(final Instruction instruction, final int to) {
        this.program.add(to, Objects.requireNonNull(instruction));
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public void move(final Instruction instruction, final int to) {
        this.program.move(this.program.getInstructionIndex(Objects.requireNonNull(instruction)), to);
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public void remove(final Instruction instruction) {
        this.program.remove(this.program.getInstructionIndex(Objects.requireNonNull(instruction)));
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public void replace(final Instruction oldInstruction, final Instruction newInstruction) {
        this.program.replace(this.program.getInstructionIndex(Objects.requireNonNull(oldInstruction)), newInstruction);
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
    }

    @Override
    public int getPosition(final Instruction instruction) {
        return this.program.getInstructionIndex(instruction);
    }

    @Override
    public int getInstructionsCount() {
        return this.program.getInstructions().size();
    }

    @Override
    public void onCopy() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onPaste() {
        // TODO Auto-generated method stub

    }
}
