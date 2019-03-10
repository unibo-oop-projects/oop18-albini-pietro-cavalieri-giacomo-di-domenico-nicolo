package todo.level.parser;

import java.io.IOException;

import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import todo.level.Level;

public class LevelParserTest {

    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String FILE_NAME = "PostOffice.xml";

    public static void main(final String... strings) {
        final LevelParser parser = new LevelParserImpl();
        try {
            System.out.println(InputType.RANDOM_NATURALS);
            final Level lev = parser.parseLevel(HOME + SEPARATOR + "eclipse-workspace" + SEPARATOR + "todo" + SEPARATOR
                    + "levels" + SEPARATOR + FILE_NAME);
            System.out.println(lev);
        } catch (final IOException e) {
            e.printStackTrace();
        } catch (final ParserConfigurationException e) {
            e.printStackTrace();
        } catch (final SAXException e) {
            e.printStackTrace();
        }

    }

}
