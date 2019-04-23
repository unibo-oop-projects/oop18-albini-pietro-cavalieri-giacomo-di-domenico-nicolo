package todo.controller;

import java.util.Set;

import todo.model.level.Level;

public interface Controller {
    /**
     * @param levelName the name of the level to be loaded
     * @return a {@link LevelController} of the level identified by the parameter
     *         passed (if any)
     * @throws java.util.NoSuchElementException if there is no level with the
     *             specified name
     */
    LevelController loadLevel(String levelName);

    /**
     * @return a {@link Set} of all available levels
     */
    Set<Level> getAvailableLevels();
}
