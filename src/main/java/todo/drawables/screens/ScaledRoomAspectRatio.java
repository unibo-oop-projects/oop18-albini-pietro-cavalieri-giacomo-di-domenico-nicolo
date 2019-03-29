package todo.drawables.screens;

import java.util.Objects;

public class ScaledRoomAspectRatio implements RoomAspectRatio {
    private final RoomAspectRatio originalAspectRatio;
    private final float scale;

    public ScaledRoomAspectRatio(final RoomAspectRatio originalAspectRatio, final float scale) {
        this.scale = scale;
        this.originalAspectRatio = Objects.requireNonNull(originalAspectRatio);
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
    public float getFloorTileSize() {
        return this.originalAspectRatio.getFloorTileSize() * this.scale;
    }

    @Override
    public float getValueBoxSize() {
        return this.originalAspectRatio.getValueBoxSize() * this.scale;
    }
}
