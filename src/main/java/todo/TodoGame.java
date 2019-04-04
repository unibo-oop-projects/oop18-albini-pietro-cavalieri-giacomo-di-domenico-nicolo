package todo;

import com.badlogic.gdx.Game;

import todo.rooms.RoomControllerImpl;
import todo.screens.LevelScreen;

public class TodoGame extends Game {
    @Override
    public void create() {
        setScreen(new LevelScreen(new RoomControllerImpl()));
    }
}
