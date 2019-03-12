package todo.level.parser;

public class LevelParserTest {

    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String FILE_NAME = "PostOffice.xml";

    public static void main(final String... strings) {
        final LevelParser parser = new LevelParserImpl();
        try {
            parser.parseLevel(HOME + SEPARATOR + "eclipse-workspace" + SEPARATOR + "todo" + SEPARATOR + "assets"
                    + SEPARATOR + "levels" + SEPARATOR + FILE_NAME);
        } catch (final LevelParsingException exception) {
            exception.printStackTrace();
        }
    }

}
