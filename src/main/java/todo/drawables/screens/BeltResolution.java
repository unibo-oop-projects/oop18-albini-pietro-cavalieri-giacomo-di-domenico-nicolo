package todo.drawables.screens;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;

public interface BeltResolution {
    /**
     * @return the texture region representing the belt
     */
    TextureRegion getTexture();

    /**
     * @return the starting position of the belt
     */
    Vector2 getFrom();

    /**
     * @return the end position of the belt, used to know where to stop the value
     *         boxes
     */
    Vector2 getTo();

    /**
     * @return the width of the belt
     */
    float getWidth();

    /**
     * @return the height of the belt, which includes the last bit of the texture,
     *         not included in the {@link #getTo()} method.
     */
    float getHeight();
}
