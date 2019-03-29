package todo.drawables.screens;

public interface Textures {
    public static final String FLOOR = "floor";
    public static final String WALLS = "walls";
    public static final String BELT_INPUT = "beltInput";
    public static final String BELT_OUTPUT = "beltOutput";

    /**
     * Get the texture with the provided name for the current aspect ratio. The
     * texture has to be defined in the manifest.
     *
     * @param name the name of the texture to load
     * @return the texture
     */
    Texture getTexture(String name);

    /**
     * Dispose the loaded textures.
     */
    void dispose();
}
