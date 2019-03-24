package todo.drawables.screens;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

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
     * @return the texture region representing the walls
     */
    TextureRegion getWallsTexture();

    /**
     * @return the texture region representing the floor
     */
    TextureRegion getFloorTexture();

    /**
     * @return the position of the floor
     */
    Vector2 getFloorPosition();

    /**
     * @return the width of the floor
     */
    float getFloorWidth();

    /**
     * @return the height of the floor
     */
    float getFloorHeight();

    /**
     * @return the size of a single square tile of the floor
     */
    float getFloorTileSize();

    /**
     * @return the texture region representing the input belt
     */
    TextureRegion getInputBeltTexture();

    /**
     * @return the starting position of the input belt
     */
    Vector2 getInputBeltFrom();

    /**
     * @return the end position of the input belt, used to know where to stop the
     *         value boxes
     */
    Vector2 getInputBeltTo();

    /**
     * @return the texture region representing the output belt
     */
    TextureRegion getOutputBeltTexture();

    /**
     * @return the starting position of the output belt
     */
    Vector2 getOutputBeltFrom();

    /**
     * @return the end position of the output belt, used to know where to stop the
     *         value boxes
     */
    Vector2 getOutputBeltTo();

    /**
     * Dispose of the loaded textures.
     */
    void dispose();
}
