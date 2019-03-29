package todo.drawables.screens;

/**
 * This interface contains methods to properly display a room with a specific
 * aspect ratio. The room is designed with a fixed size (original width and
 * height), then its components are split up in multiple sprites, and scaled
 * down according to the ratio between the actual window size and the original
 * size.
 */
public interface RoomAspectRatio {
    /**
     * @return the aspect ratio width (the X in X:Y)
     */
    int getAspectRatioWidth();

    /**
     * @return the aspect ratio height (the Y in X:Y)
     */
    int getAspectRatioHeight();

    /**
     * Get the original width of the room from which the sprites are created.
     *
     * @return the original width of the room
     */
    int getOriginalWidth();

    /**
     * Get the original height of the room from which the sprites are created
     *
     * @return the original height of the room
     */
    int getOriginalHeight();

    /**
     * @return the size of a single square tile of the floor
     */
    float getFloorTileSize();

    /**
     * @return the size of a value box
     */
    float getValueBoxSize();
}
