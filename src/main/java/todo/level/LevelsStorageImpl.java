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
 * See {@link LevelsStorage}.
 */
public class LevelsStorageImpl implements LevelsStorage {
    private final Set<Level> levels;

    public LevelsStorageImpl() {
        this.levels = new HashSet<>();
        try {
            final File levelsFolder = new File(ClassLoader.getSystemResource("levels").toURI());
            Arrays.asList(levelsFolder.listFiles()).forEach(level -> {
                try {
                    this.levels.add(new LevelParserImpl().parseLevel(level));
                } catch (final LevelParsingException e) {
                    e.printStackTrace();
                }
            });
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
