package todo.rooms;

import todo.controller.LevelController;
import todo.screens.RoomScreen;

public interface RoomController {
    Room getRoom();

    LevelController getLevelController();

    RoomScreen getRoomScreen();

    void onPlay();

    void onStop();

    void onUndo();

    void onRedo();

    void onCopy();

    void onPaste();
}
