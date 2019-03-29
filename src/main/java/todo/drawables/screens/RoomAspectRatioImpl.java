package todo.drawables.screens;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import com.badlogic.gdx.Gdx;

public class RoomAspectRatioImpl implements RoomAspectRatio {
    private static final float VALUEBOX_TO_TILE_RATIO = 0.75f;
    private final XPathDocument document;
    private final int aspectRatioWidth;
    private final int aspectRatioHeight;
    private final int originalWidth;
    private final int originalHeight;
    private final int floorTileSize;

    public RoomAspectRatioImpl(final String aspectRatioDirectory) {
        // Try and load the manifest: the exceptions are unchecked because they should
        // never happen as the stream is opened from an internal file and it's not
        // user-operated
        try (final InputStream manifestStream = Gdx.files.internal(aspectRatioDirectory + "/manifest.xml").read()) {
            try {
                this.document = new XPathDocument(
                        DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(manifestStream),
                        "/roomAspectRatio");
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
        this.aspectRatioWidth = this.document.getIntegerFromXPath("/@widthRatio");
        this.aspectRatioHeight = this.document.getIntegerFromXPath("/@heightRatio");
        this.originalWidth = this.document.getIntegerFromXPath("/@originalWidth");
        this.originalHeight = this.document.getIntegerFromXPath("/@originalHeight");
        this.floorTileSize = this.document.getIntegerFromXPath("/@floorTileSize");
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
    public float getFloorTileSize() {
        return this.floorTileSize;
    }

    @Override
    public float getValueBoxSize() {
        return this.floorTileSize * VALUEBOX_TO_TILE_RATIO;
    }
}
