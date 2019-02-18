/**
 *
 */
package todo.level;

import java.util.List;

/**
 * This interface models all the game's levels. It has a list containing all of
 * the levels and it has methods to get access to all the levels' related
 * informations.
 */
public interface LevelsList {

    /**
     * @return the levels' list
     */
    List<Level> getAllLevels();

    /**
     * @param levelTitle the title of the queried level
     * @return the queried level
     */
    Level getLevel(String levelTitle);

    /**
     * @param number the progressive number of the queried level
     * @return the queried level
     */
    String getTitle(int number);

}
