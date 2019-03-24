package todo.drawables.screens;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class ScaledRoomAspectRatio implements RoomAspectRatio {
    private final RoomAspectRatio originalAspectRatio;
    private final float scale;

    public ScaledRoomAspectRatio(final RoomAspectRatio originalAspectRatio, final float scale) {
        this.scale = scale;
        this.originalAspectRatio = originalAspectRatio;
    }

    @Override
    public int getAspectRatioWidth() {
        return this.originalAspectRatio.getAspectRatioWidth();
    }

    @Override
    public int getAspectRatioHeight() {
        return this.originalAspectRatio.getAspectRatioHeight();
    }

    @Override
    public int getOriginalWidth() {
        return this.originalAspectRatio.getOriginalWidth();
    }

    @Override
    public int getOriginalHeight() {
        return this.originalAspectRatio.getAspectRatioHeight();
    }

    @Override
    public TextureRegion getWallsTexture() {
        return this.originalAspectRatio.getWallsTexture();
    }

    @Override
    public TextureRegion getFloorTexture() {
        return this.originalAspectRatio.getFloorTexture();
    }

    @Override
    public Vector2 getFloorPosition() {
        return this.originalAspectRatio.getFloorPosition().scl(this.scale);
    }

    @Override
    public float getFloorWidth() {
        return this.originalAspectRatio.getFloorWidth() * this.scale;
    }

    @Override
    public float getFloorHeight() {
        return this.originalAspectRatio.getFloorHeight() * this.scale;
    }

    @Override
    public float getFloorTileSize() {
        return this.originalAspectRatio.getFloorTileSize() * this.scale;
    }

    @Override
    public TextureRegion getInputBeltTexture() {
        return this.originalAspectRatio.getInputBeltTexture();
    }

    @Override
    public Vector2 getInputBeltFrom() {
        return this.originalAspectRatio.getInputBeltFrom().scl(this.scale);
    }

    @Override
    public Vector2 getInputBeltTo() {
        return this.originalAspectRatio.getInputBeltTo().scl(this.scale);
    }

    @Override
    public TextureRegion getOutputBeltTexture() {
        return this.originalAspectRatio.getOutputBeltTexture();
    }

    @Override
    public Vector2 getOutputBeltFrom() {
        return this.originalAspectRatio.getOutputBeltFrom().scl(this.scale);
    }

    @Override
    public Vector2 getOutputBeltTo() {
        return this.originalAspectRatio.getOutputBeltTo().scl(this.scale);
    }

    @Override
    public void dispose() {
        this.originalAspectRatio.dispose();
    }
}
