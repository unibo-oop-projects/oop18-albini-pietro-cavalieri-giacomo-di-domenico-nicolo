package todo.drawables.screens;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.jooq.lambda.tuple.Tuple2;
import org.xml.sax.SAXException;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class TexturesImpl implements Textures {
    private final Map<String, Texture> texturesCache;
    private final TextureAtlas atlas;
    private final XPathDocument manifest;

    public TexturesImpl(final String texturesDirectory) {
        this.texturesCache = new HashMap<>();
        this.atlas = new TextureAtlas(texturesDirectory + "/textures.atlas");
        // Try and load the manifest: the exceptions are unchecked because they should
        // never happen as the stream is opened from an internal file and it's not
        // user-operated
        try (final InputStream manifestStream = Gdx.files.internal(texturesDirectory + "/manifest.xml").read()) {
            try {
                this.manifest = new XPathDocument(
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
    }

    @Override
    public Texture getTexture(final String name) {
        return this.texturesCache.containsKey(name) ? this.texturesCache.get(name) : loadTexture(name);
    }

    @Override
    public void dispose() {
        this.atlas.dispose();
    }

    private Texture loadTexture(final String name) {
        final TextureRegion region = this.atlas.findRegion(name);
        final Tuple2<Integer, Integer> x = extractAxis(name, 'x');
        final Tuple2<Integer, Integer> y = extractAxis(name, 'y');
        final Texture texture = new TextureImpl(region, new Vector2(x.v1(), y.v1()), new Vector2(x.v2(), y.v2()));
        this.texturesCache.put(name, texture);
        return texture;
    }

    private Tuple2<Integer, Integer> extractAxis(final String name, final char axis) {
        int from, to;
        try {
            from = this.manifest.getIntegerFromXPath("/textures/" + name + "/@from" + Character.toUpperCase(axis));
            to = this.manifest.getIntegerFromXPath("/textures/" + name + "/@to" + Character.toUpperCase(axis));
        } catch (final NoXPathResultsException e) {
            from = this.manifest.getIntegerFromXPath("/textures/" + name + "/@" + axis);
            to = from;
        }
        return new Tuple2<>(from, to);
    }

    private class TextureImpl implements Texture {
        private final TextureRegion region;
        private final Vector2 from;
        private final Vector2 to;

        private TextureImpl(final TextureRegion region, final Vector2 from, final Vector2 to) {
            this.region = region;
            this.from = from;
            this.to = to;
        }

        @Override
        public TextureRegion getRegion() {
            return this.region;
        }

        @Override
        public Vector2 getFrom() {
            return this.from.cpy();
        }

        @Override
        public Vector2 getTo() {
            return this.to.cpy();
        }

        @Override
        public float getWidth() {
            return this.region.getRegionWidth();
        }

        @Override
        public float getHeight() {
            return this.region.getRegionHeight();
        }

        @Override
        public Texture scaled() {
            return new ScaledTextureImpl(this, ResolutionManagerImpl.getInstance().getScaleFactor());
        }
    }

    private class ScaledTextureImpl implements Texture {
        private final Texture texture;
        private final float scale;

        private ScaledTextureImpl(final Texture texture, final float scale) {
            this.texture = texture;
            this.scale = scale;
        }

        @Override
        public TextureRegion getRegion() {
            return this.texture.getRegion();
        }

        @Override
        public Vector2 getFrom() {
            return this.texture.getFrom().scl(this.scale);
        }

        @Override
        public Vector2 getTo() {
            return this.texture.getTo().scl(this.scale);
        }

        @Override
        public float getWidth() {
            return this.texture.getWidth() * this.scale;
        }

        @Override
        public float getHeight() {
            return this.texture.getHeight() * this.scale;
        }

        @Override
        public Texture scaled() {
            throw new UnsupportedOperationException("can't scale a texture multiple times");
        }
    }
}
