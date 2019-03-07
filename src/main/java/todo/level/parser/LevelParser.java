package todo.level.parser;

import todo.level.Level;

/**
 * This interface represents a parser to create instances of {@link Level} from
 * XML files.
 */
public interface LevelParser {
    /**
     * @param filePath the XML file to parse from
     * @return a new {@link Level} with the characteristics specified by the XML
     *         file
     */
    Level parseLevel(String filePath);
}
