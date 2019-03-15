package todo.level;

import java.io.File;
import java.net.URISyntaxException;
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
    private static final String SEPARATOR = System.getProperty("file.separator");

    private final Set<Level> levels;

    public LevelsManagerImpl() {
        this.levels = new HashSet<>();
        try {
            final File levelsFolder = new File(ClassLoader.getSystemResource(SEPARATOR + "levels").toURI());
            if (levelsFolder.isDirectory()) {
                Arrays.asList(levelsFolder.listFiles()).stream().forEach(level -> {
                    try {
                        this.levels.add(new LevelParserImpl().parseLevel(level));
                    } catch (final LevelParsingException e) {
                        e.printStackTrace();
                    }
                });
            }
        } catch (final URISyntaxException exception) {
            exception.printStackTrace();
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
