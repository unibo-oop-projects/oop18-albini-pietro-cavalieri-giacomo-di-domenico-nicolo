package todo;

import java.io.IOException;

import com.badlogic.gdx.Game;

import todo.controller.Controller;
import todo.controller.ControllerImpl;
import todo.controller.clipboard.SystemClipboard;
import todo.menu.MenuObserverImpl;

public class TodoGame extends Game {
    private final Controller controller;

    public TodoGame() throws IOException {
        this.controller = new ControllerImpl(SystemClipboard.getInstance());
    }

    @Override
    public void create() {
        new MenuObserverImpl(this, this.controller).openMenuScreen();
    }
}
