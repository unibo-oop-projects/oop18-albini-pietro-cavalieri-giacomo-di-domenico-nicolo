package todo.drawables.screens;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class RoomAspectRatioImpl implements RoomAspectRatio {
    private final Document document;
    private final TextureAtlas atlas;
    private final int aspectRatioWidth;
    private final int aspectRatioHeight;
    private final int originalWidth;
    private final int originalHeight;
    private final TextureRegion wallsTexture;
    private final TextureRegion floorTexture;
    private final Vector2 floorPosition;
    private final int floorTileSize;
    private final TextureRegion inputBeltTexture;
    private final Vector2 inputBeltFrom;
    private final Vector2 inputBeltTo;
    private final TextureRegion outputBeltTexture;
    private final Vector2 outputBeltFrom;
    private final Vector2 outputBeltTo;

    public RoomAspectRatioImpl(final String aspectRatioDirectory) {
        // Try and load the manifest: the exceptions are unchecked because they should
        // never happen as the stream is opened from an internal file and it's not
        // user-operated
        try (final InputStream manifestStream = Gdx.files.internal(aspectRatioDirectory + "manifest.xml").read()) {
            try {
                this.document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(manifestStream);
            } catch (final SAXException e) {
                throw new IllegalStateException("The XML parser has encountered a SAX exception", e);
            } catch (final IOException e) {
                throw new IllegalArgumentException("The provided manifest file has encountered an IO error", e);
            } catch (final ParserConfigurationException e) {
                throw new IllegalStateException("The XML parser has been improperly configured", e);
            }
        } catch (final IOException e) {
            throw new IllegalStateException("Reading the manifest file has triggered an IO exception", e);
        }

        // Populate the fields of the class here, so they can be immutable
        this.aspectRatioWidth = getIntegerFromXPath("/@widthRatio");
        this.aspectRatioHeight = getIntegerFromXPath("/@heightRatio");
        this.originalWidth = getIntegerFromXPath("/@originalWidth");
        this.originalHeight = getIntegerFromXPath("/@originalHeight");
        this.floorPosition = getVector2FromXPath("/floor/@x", "/floor/@y");
        this.floorTileSize = getIntegerFromXPath("/floor/@tileSize");
        this.inputBeltFrom = getVector2FromXPath("/belts/input/@x", "/belts/input/@fromY");
        this.inputBeltTo = getVector2FromXPath("/belts/input/@x", "/belts/input/@toY");
        this.outputBeltFrom = getVector2FromXPath("/belts/output/@x", "/belts/output/@fromY");
        this.outputBeltTo = getVector2FromXPath("/belts/output/@x", "/belts/output/@toY");
        // Load the atlas and the corresponding regions
        this.atlas = new TextureAtlas(aspectRatioDirectory + getStringFromXPath("/@atlas"));
        this.wallsTexture = this.atlas.findRegion(getStringFromXPath("/walls/@texture"));
        this.floorTexture = this.atlas.findRegion(getStringFromXPath("/floor/@texture"));
        this.inputBeltTexture = this.atlas.findRegion(getStringFromXPath("/belts/input/@texture"));
        this.outputBeltTexture = this.atlas.findRegion(getStringFromXPath("/belts/output/@texture"));
    }

    @Override
    public int getAspectRatioWidth() {
        return this.aspectRatioWidth;
    }

    @Override
    public int getAspectRatioHeight() {
        return this.aspectRatioHeight;
    }

    @Override
    public int getOriginalWidth() {
        return this.originalWidth;
    }

    @Override
    public int getOriginalHeight() {
        return this.originalHeight;
    }

    @Override
    public TextureRegion getWallsTexture() {
        return this.wallsTexture;
    }

    @Override
    public TextureRegion getFloorTexture() {
        return this.floorTexture;
    }

    @Override
    public Vector2 getFloorPosition() {
        return this.floorPosition.cpy();
    }

    @Override
    public float getFloorWidth() {
        return this.floorTexture.getRegionWidth();
    }

    @Override
    public float getFloorHeight() {
        return this.floorTexture.getRegionHeight();
    }

    @Override
    public float getFloorTileSize() {
        return this.floorTileSize;
    }

    @Override
    public TextureRegion getInputBeltTexture() {
        return this.inputBeltTexture;
    }

    @Override
    public Vector2 getInputBeltFrom() {
        return this.inputBeltFrom.cpy();
    }

    @Override
    public Vector2 getInputBeltTo() {
        return this.inputBeltTo.cpy();
    }

    @Override
    public TextureRegion getOutputBeltTexture() {
        return this.outputBeltTexture;
    }

    @Override
    public Vector2 getOutputBeltFrom() {
        return this.outputBeltFrom.cpy();
    }

    @Override
    public Vector2 getOutputBeltTo() {
        return this.outputBeltTo.cpy();
    }

    @Override
    public void dispose() {
        this.atlas.dispose();
    }

    private String getStringFromXPath(final String xpath) {
        final XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            return (String) xPath.compile("/roomAspectRatio" + xpath).evaluate(this.document, XPathConstants.STRING);
        } catch (final XPathExpressionException e) {
            throw new IllegalStateException(
                    "An error occurred when parsing the XPath. Is the syntax correct and is the XML correctly formed?",
                    e);
        }
    }

    private int getIntegerFromXPath(final String xpath) {
        return Integer.parseInt(getStringFromXPath(xpath));
    }

    private Vector2 getVector2FromXPath(final String xpathX, final String xpathY) {
        final float x = Float.parseFloat(getStringFromXPath(xpathX));
        final float y = Float.parseFloat(getStringFromXPath(xpathY));
        return new Vector2(x, y);
    }
}
