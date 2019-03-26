package todo.drawables.screens;

/**
 * This enum represents a supported aspect ratio.
 */
public enum AspectRatio {
    /**
     * 16:9 aspect ratio
     */
    SIXTEEN_NINTHS("assets/rooms/16-9/"),
    /**
     * 16:10 aspect ratio
     */
    SIXTEEN_TENTHS("assets/rooms/16-10/"),
    /**
     * 21:9 aspect ratio
     */
    TWENTYONE_NINTHS("assets/rooms/21-9/");

    private RoomAspectRatio roomAspectRatio;

    private AspectRatio(final String aspectRatioDirectory) {
        this.roomAspectRatio = new RoomAspectRatioImpl(aspectRatioDirectory);
    }

    /**
     * @return the room aspect ratio for the selected aspect ratio
     */
    public RoomAspectRatio getRoomAspectRatio() {
        return this.roomAspectRatio;
    }
}
