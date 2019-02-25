package todo.level;

import java.util.NoSuchElementException;
import java.util.Set;

import todo.utils.UniqueId;

/**
 * This interface models all the game's levels. It has a set containing all of
 * the levels and it has methods to get access to all the levels' related
 * informations.
 */
public interface LevelsManager {
    /**
     * @return the levels' set
     */
    Set<Level> getAllLevels();

    /**
     * @param uniqueId the id of the queried level
     * @return the queried level
     * @throws NoSuchElementException if there is no level with that id
     */
    Level getLevel(UniqueId uniqueId);
}
