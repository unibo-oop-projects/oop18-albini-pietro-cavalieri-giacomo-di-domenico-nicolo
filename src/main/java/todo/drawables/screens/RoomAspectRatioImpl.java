package todo.drawables.screens;

import java.io.IOException;
import java.io.InputStream;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class RoomAspectRatioImpl implements RoomAspectRatio {
    private static final float VALUEBOX_TO_TILE_RATIO = 0.75f;
    private final XPathDocument document;
    private final TextureAtlas atlas;
    private final int aspectRatioWidth;
    private final int aspectRatioHeight;
    private final int originalWidth;
    private final int originalHeight;
    private final TextureRegion wallsTexture;
    private final TextureRegion floorTexture;
    private final Vector2 floorPosition;
    private final int floorTileSize;
    private final BeltResolution inputBeltResolution;
    private final BeltResolution outputBeltResolution;

    public RoomAspectRatioImpl(final String aspectRatioDirectory) {
        // Try and load the manifest: the exceptions are unchecked because they should
        // never happen as the stream is opened from an internal file and it's not
        // user-operated
        try (final InputStream manifestStream = Gdx.files.internal(aspectRatioDirectory + "manifest.xml").read()) {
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
        this.floorPosition = this.document.getVector2FromXPath("/floor/@x", "/floor/@y");
        this.floorTileSize = this.document.getIntegerFromXPath("/floor/@tileSize");
        // Load the atlas and the corresponding regions
        this.atlas = new TextureAtlas(aspectRatioDirectory + this.document.getStringFromXPath("/@atlas"));
        this.wallsTexture = this.atlas.findRegion(this.document.getStringFromXPath("/walls/@texture"));
        this.floorTexture = this.atlas.findRegion(this.document.getStringFromXPath("/floor/@texture"));
        // Load the belts
        this.inputBeltResolution = new BeltResolutionImpl(this.atlas, this.document, "/belts/input");
        this.outputBeltResolution = new BeltResolutionImpl(this.atlas, this.document, "/belts/output");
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
    public float getValueBoxSize() {
        return this.floorTileSize * VALUEBOX_TO_TILE_RATIO;
    }

    @Override
    public BeltResolution getInputBeltResolution() {
        return this.inputBeltResolution;
    }

    @Override
    public BeltResolution getOutputBeltResolution() {
        return this.outputBeltResolution;
    }

    @Override
    public void dispose() {
        this.atlas.dispose();
    }
}
