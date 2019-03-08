package todo.level.parser;

import java.io.IOException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import todo.level.Level;

public class LevelParserImpl implements LevelParser {

    private Document document;

    @Override
    public Level parseLevel(final String filePath) throws IOException {
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            final DocumentBuilder builder = factory.newDocumentBuilder();
            this.document = builder.parse(filePath);
        } catch (final SAXException e) {
            System.out.println("An error occured whilst parsing");
            e.printStackTrace();
        } catch (final ParserConfigurationException e) {
            System.out.println("DocumentBuilder cannot be created under these circumstances");
            e.printStackTrace();
        }
        final Element level = this.document.getDocumentElement();
        final NodeList nodes = level.getChildNodes();

        return null;
    }

}
