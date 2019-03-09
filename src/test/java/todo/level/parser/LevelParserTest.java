package todo.level.parser;

import java.io.IOException;

import todo.level.parser.LevelParser;
import todo.level.parser.LevelParserImpl;

public class LevelParserTest {

    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String FILE_NAME = "PostOffice.xml";

    public static void main(final String... strings) {
        final LevelParser parser = new LevelParserImpl();
        try {
            parser.parseLevel(HOME + SEPARATOR + "eclipse-workspace" + SEPARATOR + "todo" + SEPARATOR + "levels"
                    + SEPARATOR + FILE_NAME);
        } catch (final IOException e) {
            e.printStackTrace();
        }

    }

}
