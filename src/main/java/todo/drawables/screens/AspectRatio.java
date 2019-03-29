package todo.drawables.screens;

/**
 * This enum represents a supported aspect ratio.
 */
public enum AspectRatio {
    /**
     * 16:9 aspect ratio
     */
    SIXTEEN_NINTHS("assets/rooms/16-9"),
    /**
     * 16:10 aspect ratio
     */
    SIXTEEN_TENTHS("assets/rooms/16-10"),
    /**
     * 21:9 aspect ratio
     */
    TWENTYONE_NINTHS("assets/rooms/21-9");

    private RoomAspectRatio roomAspectRatio;
    private Textures textures;

    private AspectRatio(final String aspectRatioDirectory) {
        this.roomAspectRatio = new RoomAspectRatioImpl(aspectRatioDirectory);
        this.textures = new TexturesImpl(aspectRatioDirectory);
    }

    /**
     * @return the room aspect ratio for the selected aspect ratio
     */
    public RoomAspectRatio getRoomAspectRatio() {
        return this.roomAspectRatio;
    }

    /**
     * @return the textures for this aspect ratio
     */
    public Textures getTextures() {
        return this.textures;
    }
}
