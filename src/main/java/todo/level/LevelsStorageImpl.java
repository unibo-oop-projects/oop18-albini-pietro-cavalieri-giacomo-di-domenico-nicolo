package todo.level;

import java.io.IOException;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

import org.jooq.lambda.fi.util.function.CheckedFunction;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import todo.level.parser.LevelParser;
import todo.level.parser.LevelParserImpl;

/**
 * See {@link LevelsStorage}.
 */
public class LevelsStorageImpl implements LevelsStorage {
    private static final LevelParser PARSER = new LevelParserImpl();

    private final Set<Level> levels;

    public LevelsStorageImpl() throws IOException {
        try (final ScanResult levelsScan = new ClassGraph().whitelistPackages("levels").scan()) {
            // Right now it's only the first level, when the parser is completed I will parse every level
            this.levels = levelsScan.getAllResourcesAsMap()
                                    .get("levels/MailRoom.xml")
                                    .stream()
                                    .map(CheckedFunction.unchecked(r -> r.open()))
                                    .map(PARSER::parseLevel)
                                    .collect(Collectors.toSet());
        }
    }

    @Override
    public Set<Level> getAllLevels() {
        return Collections.unmodifiableSet(this.levels);
    }

    @Override
    public Level getLevel(final String title) {
        return this.levels.stream()
                          .filter(lev -> lev.getTitle().equals(title))
                          .findFirst()
                          .orElseThrow(NoSuchElementException::new);
    }
}
