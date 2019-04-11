package todo;

import com.badlogic.gdx.Game;

import todo.menu.MenuObserverImpl;

public class TodoGame extends Game {
    @Override
    public void create() {
        new MenuObserverImpl(this).openMenuScreen();
    }
}
