package todo.rooms;

import java.io.IOException;
import java.util.Objects;

import todo.controller.ControllerImpl;
import todo.controller.LevelController;
import todo.controller.clipboard.SystemClipboard;
import todo.controller.program.Program;
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;
import todo.vm.instructions.Instruction;

public class RoomControllerImpl implements RoomController {
    private LevelController lvl;
    private Program program;
    private RoomScreen roomScreen;
    private boolean isPlaying;

    public RoomControllerImpl() {
        try {
            this.lvl = new ControllerImpl(SystemClipboard.getInstance()).loadLevel("Zero Terminated Sum");
        } catch (final IOException e) {
            return;
        }
        this.roomScreen = new RoomScreenImpl(this);
        this.program = this.lvl.getProgram();
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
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
        this.isPlaying = true;
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public void onStop() {
        this.isPlaying = false;
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public void onStep() {

    }

    @Override
    public void onUndo() {
        if (this.lvl.getProgram().canUndo()) {
            this.lvl.getProgram().undo();
            this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
            this.roomScreen.getPlaybackControls().refresh();
        }
    }

    @Override
    public void onRedo() {
        if (this.lvl.getProgram().canRedo()) {
            this.lvl.getProgram().redo();
            this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
            this.roomScreen.getPlaybackControls().refresh();
        }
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
    public boolean isPlaying() {
        return this.isPlaying;
    }

    @Override
    public boolean canStep() {
        return true;
    }

    @Override
    public boolean canUndo() {
        return this.lvl.getProgram().canUndo();
    }

    @Override
    public boolean canRedo() {
        return this.lvl.getProgram().canRedo();
    }

    @Override
    public void add(final Instruction instruction, final int to) {
        this.program.add(to, Objects.requireNonNull(instruction));
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public void move(final Instruction instruction, final int to) {
        this.program.move(this.program.getInstructionIndex(Objects.requireNonNull(instruction)), to);
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public void remove(final Instruction instruction) {
        this.program.remove(this.program.getInstructionIndex(Objects.requireNonNull(instruction)));
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public void replace(final Instruction oldInstruction, final Instruction newInstruction) {
        this.program.replace(this.program.getInstructionIndex(Objects.requireNonNull(oldInstruction)), newInstruction);
        this.roomScreen.getProgramUI().refresh(this.program.getInstructions());
        this.roomScreen.getPlaybackControls().refresh();
    }

    @Override
    public int getPosition(final Instruction instruction) {
        return this.program.getInstructionIndex(instruction);
    }

    @Override
    public int getInstructionsCount() {
        return this.program.getInstructions().size();
    }
}
