package todo.menu;

import com.badlogic.gdx.Game;

import todo.level.Level;
import todo.screens.LevelScreen;

public interface MenuObserver {
    /**
     * Set the {@link LevelScreen}
     *
     * @param level the level to be uploaded
     * @param game this game
     */
    void openLevelScreen(Game game, Level level);

    /**
     * Set the {@link SettingsScreen}
     */
    void openSettingsScreen();

    /**
     * Set the {@link MenuScreen}
     */
    void openMenuScreen();

    /**
     * Close the application
     */
    void close();
}
