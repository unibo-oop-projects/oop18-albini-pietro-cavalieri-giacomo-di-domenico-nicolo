package todo.level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Simple implementation of the LevelsList interface.
 */
public class LevelsListImpl implements AllLevels {

    private final List<Level> levels;

    /**
     * TODO When LevelsListImpl is created it has to load all the levels from the
     * XML files. Still working on it.
     */
    public LevelsListImpl() {
        this.levels = new ArrayList<>();
    }

    @Override
    public List<Level> getAllLevels() {
        return Collections.unmodifiableList(this.levels);
    }

    @Override
    public Level getLevel(final String levelTitle) {
        return this.levels.stream().filter(lev -> lev.getTitle().equals(levelTitle)).findFirst()
                .orElseThrow(IllegalArgumentException::new);
    }

    @Override
    public String getTitle(final int number) {
        return this.levels.get(number).getTitle();
    }

}
