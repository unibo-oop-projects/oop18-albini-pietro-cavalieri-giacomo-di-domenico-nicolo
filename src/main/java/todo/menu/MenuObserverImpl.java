package todo.menu;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;

import todo.level.Level;
import todo.rooms.RoomControllerImpl;
import todo.screens.LevelScreen;

public class MenuObserverImpl implements MenuObserver {

    @Override
    public void openLevelScreen(final Game game, final Level level) {
        game.setScreen(new LevelScreen(new RoomControllerImpl()));
    }

    @Override
    public void openSettingsScreen(final Game game) {
        game.setScreen(new SettingsScreen());
    }

    @Override
    public void close() {
        Gdx.app.exit();
    }
}
