package todo.level.parser;

import java.io.IOException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import todo.level.Level;
import todo.level.LevelBuilder;
import todo.level.LevelBuilderImpl;

public class LevelParserImpl implements LevelParser {

    private Document document;
    private LevelBuilder builder;

    @Override
    public Level parseLevel(final String filePath) throws IOException, ParserConfigurationException, SAXException {
        this.builder = new LevelBuilderImpl();
        this.document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(filePath);
        final Element level = this.document.getDocumentElement();

        this.builder.setTitle(level.getElementsByTagName("title").item(0).getTextContent());
        this.builder.setMemoryAddressesCount(
                Integer.parseInt(level.getElementsByTagName("memoryAddresses").item(0).getTextContent()));

        return this.builder.build();
    }

}
