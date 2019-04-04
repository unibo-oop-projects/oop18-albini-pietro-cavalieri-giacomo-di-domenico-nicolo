package todo.drawables.screens;

import java.util.Objects;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class ScaledBeltResolution implements BeltResolution {
    private final BeltResolution beltResolution;
    private final float scale;

    public ScaledBeltResolution(final BeltResolution beltResolution, final float scale) {
        this.beltResolution = Objects.requireNonNull(beltResolution);
        this.scale = scale;
    }

    @Override
    public TextureRegion getTexture() {
        return this.beltResolution.getTexture();
    }

    @Override
    public Vector2 getFrom() {
        return this.beltResolution.getFrom().scl(this.scale);
    }

    @Override
    public Vector2 getTo() {
        return this.beltResolution.getTo().scl(this.scale);
    }

    @Override
    public float getWidth() {
        return this.beltResolution.getWidth() * this.scale;
    }

    @Override
    public float getHeight() {
        return this.beltResolution.getHeight() * this.scale;
    }

}
