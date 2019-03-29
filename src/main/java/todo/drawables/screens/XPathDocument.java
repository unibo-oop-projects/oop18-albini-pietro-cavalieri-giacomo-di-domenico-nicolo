package todo.drawables.screens;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;

import com.badlogic.gdx.math.Vector2;

class XPathDocument {
    private final Document document;
    private final String rootName;

    public XPathDocument(final Document document, final String rootName) {
        this.document = document;
        this.rootName = rootName;
    }

    public String getStringFromXPath(final String xpath) {
        final XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            return (String) xPath.compile(this.rootName + xpath).evaluate(this.document, XPathConstants.STRING);
        } catch (final XPathExpressionException e) {
            throw new IllegalStateException(
                    "An error occurred when parsing the XPath. Is the syntax correct and is the XML correctly formed?",
                    e);
        }
    }

    public int getIntegerFromXPath(final String xpath) {
        return Integer.parseInt(getStringFromXPath(xpath));
    }

    public Vector2 getVector2FromXPath(final String xpathX, final String xpathY) {
        final float x = Float.parseFloat(getStringFromXPath(xpathX));
        final float y = Float.parseFloat(getStringFromXPath(xpathY));
        return new Vector2(x, y);
    }
}
