package todo.drawables.screens;

import java.util.Objects;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public class ScaledRoomAspectRatio implements RoomAspectRatio {
    private final RoomAspectRatio originalAspectRatio;
    private final float scale;
    private final BeltResolution scaledInputBeltResolution;
    private final BeltResolution scaledOutputBeltResolution;

    public ScaledRoomAspectRatio(final RoomAspectRatio originalAspectRatio, final float scale) {
        this.scale = scale;
        this.originalAspectRatio = Objects.requireNonNull(originalAspectRatio);
        this.scaledInputBeltResolution = new ScaledBeltResolution(originalAspectRatio.getInputBeltResolution(), scale);
        this.scaledOutputBeltResolution = new ScaledBeltResolution(originalAspectRatio.getOutputBeltResolution(),
                scale);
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
    public float getValueBoxSize() {
        return this.originalAspectRatio.getValueBoxSize() * this.scale;
    }

    @Override
    public BeltResolution getInputBeltResolution() {
        return this.scaledInputBeltResolution;
    }

    @Override
    public BeltResolution getOutputBeltResolution() {
        return this.scaledOutputBeltResolution;
    }

    @Override
    public void dispose() {
        this.originalAspectRatio.dispose();
    }
}
