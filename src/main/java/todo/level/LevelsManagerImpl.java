package todo.level;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;

import todo.level.parser.LevelParserImpl;
import todo.level.parser.LevelParsingException;

/**
 * See {@link LevelsManager}.
 */
public class LevelsManagerImpl implements LevelsManager {
    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final File LEVELS_PATH = new File(
            HOME + SEPARATOR + "eclipse-workspace" + SEPARATOR + "todo" + SEPARATOR + "assets" + SEPARATOR + "levels");

    private final Set<Level> levels;

    /**
     * TODO When LevelsListImpl is created it has to load all the levels from the
     * XML files. Still working on it. Right now it creates a default set to run
     * some tests and see if the class works, forgive me the magic numbers. The
     * constructor is also going to check that no two levels have the same id.
     */
    public LevelsManagerImpl() {
        this.levels = new HashSet<>();
        if (LEVELS_PATH.isDirectory()) {
            Arrays.asList(LEVELS_PATH.listFiles()).forEach(level -> {
                try {
                    this.levels.add(new LevelParserImpl().parseLevel(level));
                } catch (final LevelParsingException e) {
                    e.printStackTrace();
                }
            });
        }
    }

    @Override
    public Set<Level> getAllLevels() {
        return Collections.unmodifiableSet(this.levels);
    }

    @Override
    public Level getLevel(final String title) {
        return this.levels.stream().filter(lev -> lev.getTitle().equals(title)).findFirst()
                .orElseThrow(NoSuchElementException::new);
    }
}
