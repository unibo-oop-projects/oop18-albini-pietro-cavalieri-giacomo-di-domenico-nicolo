package todo.rooms;

import java.io.IOException;

import todo.controller.ControllerImpl;
import todo.controller.LevelController;
import todo.screens.RoomScreen;
import todo.screens.RoomScreenImpl;

public class RoomControllerImpl implements RoomController {
    private LevelController lvl;
    private RoomScreen roomScreen;

    public RoomControllerImpl() {
        try {
            this.lvl = new ControllerImpl().loadLevel("Zero Terminated Sum");
        } catch (final IOException e) {
            return;
        }
        this.roomScreen = new RoomScreenImpl(this);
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
        this.roomScreen.getProgramUI().refresh();
    }

    @Override
    public void onRedo() {
        this.lvl.getProgram().redo();
        this.roomScreen.getProgramUI().refresh();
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
