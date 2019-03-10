package todo.level.parser;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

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
     * @throws IOException                  if filePath doesn't point to any file
     * @throws ParserConfigurationException
     * @throws SAXException
     */
    Level parseLevel(String filePath) throws IOException, ParserConfigurationException, SAXException;
}
