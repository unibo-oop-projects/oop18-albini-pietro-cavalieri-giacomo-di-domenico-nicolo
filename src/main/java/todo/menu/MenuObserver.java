package todo.menu;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Graphics.DisplayMode;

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
     * Change the current {@link DisplayMode}
     *
     * @param mode the new {@link DisplayMode}
     */
    void changeDisplayMode(DisplayMode mode);

    /**
     * Set the game in window mode or fullscreen depending on {@link setWindowMode}
     *
     * @param setFullscreen if true it sets the game in fullscreen mode
     */
    void changeWindowOrFullscreen(boolean setFullscreen);

    /**
     * Close the application
     */
    void close();
}
