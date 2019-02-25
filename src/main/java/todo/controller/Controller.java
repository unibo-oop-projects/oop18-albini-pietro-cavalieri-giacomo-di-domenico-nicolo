package todo.controller;

import java.util.Set;

import com.badlogic.gdx.Screen;

import todo.level.Level;

public interface Controller {
    /**
     * @param levelName the name of the level to be loaded
     * @return a {@link LevelController} of the level identified by the parameter
     *         passed (if any)
     * @throws java.util.NoSuchElementException if there is no level with the
     *         specified name
     */
    LevelController loadLevel(String levelName);

    /**
     * @return a {@link Set} of all available levels
     */
    Set<Level> getAvailableLevels();

    /**
     * @param gameSpeed a float (between 0 and 1) which represents the speed of
     *                  execution of the game (1 being the quickest)
     * @throws java.util.IllegalArgumentException if the value passed is above 1 or
     *         below 0
     */
    void setGameSpeed(float gameSpeed);

    /**
     * @return the current gameSpeed
     */
    float getGameSpeed();

    /**
     * @return the {@link Screen} corresponding to the game's main menu
     */
    Screen getMainMenuScreen();
}
