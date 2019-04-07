package todo;

import java.io.IOException;

import com.badlogic.gdx.Game;

import todo.controller.ControllerImpl;
import todo.menu.MenuScreen;

public class TodoGame extends Game {
    @Override
    public void create() {
        try {
            setScreen(new MenuScreen(this, new ControllerImpl().getAvailableLevels()));
        } catch (final IOException e) {
            throw new IllegalStateException("An error occurred while creating the levels");
        }
    }
}
