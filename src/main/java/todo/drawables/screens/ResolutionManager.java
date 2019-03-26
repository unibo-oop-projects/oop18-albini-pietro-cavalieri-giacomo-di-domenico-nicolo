package todo.drawables.screens;

import java.util.List;

import com.badlogic.gdx.Graphics.DisplayMode;

/**
 * This interface models a resolution manager. There can be only one instance at
 * a time through the entire game. Its task is to manage the current display
 * mode and apply any modifications. Any changes will not take effect until the
 * {@link #apply()} method has been called. Attempting to call any getter with
 * unapplied changes will result in an exception.
 */
public interface ResolutionManager {
    /**
     * @return a list of all the supported display modes
     */
    List<DisplayMode> getSupportedDisplayModes();

    /**
     * @return the current display mode
     */
    DisplayMode getCurrentDisplayMode();

    /**
     * @return the current aspect ratio
     */
    AspectRatio getCurrentAspectRatio();

    /**
     * @return a scaled (to the display size) room aspect ratio
     */
    RoomAspectRatio getScaledRoomAspectRatio();

    /**
     * Set the display mode to the specified one. The display mode must be present
     * in {@link #getSupportedDisplayModes()}.
     *
     * @param mode is the display mode to use
     */
    void setDisplayMode(DisplayMode mode);

    /**
     * @return true if the display mode is fullscreen
     */
    boolean isFullscreen();

    /**
     * Set the fullscreen flag to the specified value
     *
     * @param active is true if the display mode should be fullscreen
     */
    void setFullscreen(boolean active);

    /**
     * Apply the changes to the resolution/aspect ratio.
     */
    void apply();

    /**
     * Get the scale factor for the {@link RoomAspectRatio}. It's the ratio between
     * the current display size and the original size of the room according to the
     * selected aspect ratio.
     *
     * @return the scale factor
     */
    float getScaleFactor();
}
