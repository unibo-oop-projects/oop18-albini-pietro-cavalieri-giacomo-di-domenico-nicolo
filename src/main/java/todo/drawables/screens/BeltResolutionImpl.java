package todo.drawables.screens;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public final class BeltResolutionImpl implements BeltResolution {
    private final TextureRegion texture;
    private final Vector2 from;
    private final Vector2 to;

    public BeltResolutionImpl(final TextureAtlas atlas, final XPathDocument document, final String beltPath) {
        final String normalizedBeltPath = beltPath.endsWith("/") ? beltPath.substring(0, beltPath.length() - 2)
                : beltPath;
        this.texture = atlas.findRegion(document.getStringFromXPath(normalizedBeltPath + "/@texture"));
        this.from = document.getVector2FromXPath(normalizedBeltPath + "/@x", normalizedBeltPath + "/@fromY");
        this.to = document.getVector2FromXPath(normalizedBeltPath + "/@x", normalizedBeltPath + "/@toY");
    }

    @Override
    public TextureRegion getTexture() {
        return this.texture;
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
        return this.texture.getRegionWidth();
    }

    @Override
    public float getHeight() {
        return this.texture.getRegionHeight();
    }
}
